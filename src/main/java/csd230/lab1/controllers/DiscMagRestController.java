package csd230.lab1.controllers;

import csd230.lab1.entities.DiscMagEntity;
import csd230.lab1.repositories.DiscMagRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "DiscMag REST API", description = "JSON API for managing disc magazines")
@RestController
@RequestMapping("/api/rest/disc-mags")
@CrossOrigin(origins = "*")
public class DiscMagRestController {

    private final DiscMagRepository discMagRepository;

    public DiscMagRestController(DiscMagRepository discMagRepository) {
        this.discMagRepository = discMagRepository;
    }

    @Operation(summary = "Get all disc magazines")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved all disc magazines"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping
    public List<DiscMagEntity> all() {
        return discMagRepository.findAll();
    }

    @Operation(summary = "Get a single disc magazine by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved disc magazine"),
            @ApiResponse(responseCode = "404", description = "Disc magazine not found")
    })
    @GetMapping("/{id}")
    public DiscMagEntity getDiscMag(@PathVariable Long id) {
        return discMagRepository.findById(id)
                .orElseThrow(() -> new DiscMagNotFoundException(id));
    }

    @Operation(summary = "Create a new disc magazine")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully created disc magazine"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public DiscMagEntity newDiscMag(@RequestBody DiscMagEntity newDiscMag) {
        return discMagRepository.save(newDiscMag);
    }

    @Operation(summary = "Update or Replace a disc magazine")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully updated disc magazine"),
            @ApiResponse(responseCode = "404", description = "Disc magazine not found")
    })
    @PutMapping("/{id}")
    public DiscMagEntity replaceDiscMag(@RequestBody DiscMagEntity updatedDiscMag, @PathVariable Long id) {
        return discMagRepository.findById(id)
                .map(discMag -> {
                    discMag.setTitle(updatedDiscMag.getTitle());
                    discMag.setPrice(updatedDiscMag.getPrice());
                    discMag.setCopies(updatedDiscMag.getCopies());
                    discMag.setOrderQty(updatedDiscMag.getOrderQty());
                    return discMagRepository.save(discMag);
                })
                .orElseGet(() -> {
                    updatedDiscMag.setId(id);
                    return discMagRepository.save(updatedDiscMag);
                });
    }

    @Operation(summary = "Delete a disc magazine")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully deleted disc magazine"),
            @ApiResponse(responseCode = "404", description = "Disc magazine not found")
    })
    @DeleteMapping("/{id}")
    public void deleteDiscMag(@PathVariable Long id) {
        if (!discMagRepository.existsById(id)) {
            discMagRepository.deleteById(id);
        }

    }
}