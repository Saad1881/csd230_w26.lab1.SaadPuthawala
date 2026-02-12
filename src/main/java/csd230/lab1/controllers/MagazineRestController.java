package csd230.lab1.controllers;

import csd230.lab1.entities.MagazineEntity;
import csd230.lab1.repositories.MagazineRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Magazine REST API", description = "JSON API for managing magazines")
@RestController
@RequestMapping("/api/rest/magazines")
@CrossOrigin(origins = "*")
public class MagazineRestController {

    private final MagazineRepository magazineRepository;

    public MagazineRestController(MagazineRepository magazineRepository) {
        this.magazineRepository = magazineRepository;
    }

    @Operation(summary = "Get all magazines")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved all magazines"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping
    public List<MagazineEntity> all() {
        return magazineRepository.findAll();
    }

    @Operation(summary = "Get a single magazine by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved magazine"),
            @ApiResponse(responseCode = "404", description = "Magazine not found")
    })
    @GetMapping("/{id}")
    public MagazineEntity getMagazine(@PathVariable Long id) {
        return magazineRepository.findById(id)
                .orElseThrow(() -> new MagazineNotFoundException(id));
    }

    @Operation(summary = "Create a new magazine")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully created magazine"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public MagazineEntity newMagazine(@RequestBody MagazineEntity newMagazine) {
        return magazineRepository.save(newMagazine);
    }

    @Operation(summary = "Update or Replace a magazine")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully updated magazine"),
            @ApiResponse(responseCode = "404", description = "Magazine not found")
    })
    @PutMapping("/{id}")
    public MagazineEntity replaceMagazine(@RequestBody MagazineEntity updatedMagazine, @PathVariable Long id) {
        return magazineRepository.findById(id)
                .map(magazine -> {
                    magazine.setTitle(updatedMagazine.getTitle());
                    magazine.setPrice(updatedMagazine.getPrice());
                    magazine.setCopies(updatedMagazine.getCopies());
                    magazine.setOrderQty(updatedMagazine.getOrderQty());
                    return magazineRepository.save(magazine);
                })
                .orElseGet(() -> {
                    updatedMagazine.setId(id);
                    return magazineRepository.save(updatedMagazine);
                });
    }

    @Operation(summary = "Delete a magazine")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully deleted magazine"),
            @ApiResponse(responseCode = "404", description = "Magazine not found")
    })
    @DeleteMapping("/{id}")
    public void deleteMagazine(@PathVariable Long id) {
        if (!magazineRepository.existsById(id)) {
            magazineRepository.deleteById(id);
        }

    }
}