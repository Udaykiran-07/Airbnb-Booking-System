package com.uday.airbnbbookingsystem.controller;

import com.uday.airbnbbookingsystem.dto.request.CreatePropertyRequest;
import com.uday.airbnbbookingsystem.dto.response.PropertyResponse;
import com.uday.airbnbbookingsystem.dto.response.PropertyStatsResponse;
import com.uday.airbnbbookingsystem.service.PropertyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/properties")
@RequiredArgsConstructor
public class PropertyController {

    private final PropertyService propertyService;

    @PostMapping
    public ResponseEntity<PropertyResponse> createProperty(
            @Valid @RequestBody CreatePropertyRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(propertyService.createProperty(request));
    }

    @GetMapping
    public ResponseEntity<List<PropertyResponse>> getAllProperties() {

        return ResponseEntity.ok(
                propertyService.getAllProperties()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<PropertyResponse> getPropertyById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                propertyService.getPropertyById(id)
        );
    }
    @GetMapping("/search")
    public ResponseEntity<List<PropertyResponse>>
    searchProperties(
            @RequestParam String location) {

        return ResponseEntity.ok(
                propertyService.searchProperties(location)
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<PropertyResponse>
    updateProperty(
            @PathVariable Long id,
            @RequestBody CreatePropertyRequest request) {

        return ResponseEntity.ok(
                propertyService.updateProperty(
                        id,
                        request));
    }
    @GetMapping("/popular")
    public ResponseEntity<List<PropertyResponse>>
    getPopularProperties() {

        return ResponseEntity.ok(
                propertyService.getPopularProperties()
        );
    }
    @GetMapping("/{id}/stats")
    public ResponseEntity<PropertyStatsResponse>
    getPropertyStats(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                propertyService
                        .getPropertyStatistics(id));
    }
}