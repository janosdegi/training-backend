package com.training.training_backend.controller;

import com.training.training_backend.dto.CreateVisitorRequest;
import com.training.training_backend.service.VisitorService;
import com.training.training_backend.dto.CreateVisitorResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/visitors")
@RequiredArgsConstructor
public class VisitorController {

    private final VisitorService visitorService;

    @PostMapping
    public ResponseEntity<CreateVisitorResponse> createVisitor(
            @Valid @RequestBody CreateVisitorRequest createVisitorRequest) {

        CreateVisitorResponse response = visitorService.createVisitor(createVisitorRequest);

        /*
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{visitorNumber}")
                .buildAndExpand(response.visitorNumber())
                .toUri();

        return ResponseEntity.created(location).body(response);
        */

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(visitorService.createVisitor(createVisitorRequest));
    }

    @GetMapping("/{visitorNumber}")
    public ResponseEntity<CreateVisitorResponse> getVisitor(@PathVariable String visitorNumber) {
        return ResponseEntity.ok(visitorService.getVisitor(visitorNumber));
    }

}
