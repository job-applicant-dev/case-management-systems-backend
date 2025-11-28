package com.main.controller;

import com.main.entity.CaseDetails;
import com.main.service.CaseDetailsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cases")
@RequiredArgsConstructor
public class CaseDetailsController {

    private final CaseDetailsService caseDetailsService;

    @Operation(summary = "This operation is used to create case details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Case details is created successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "500", description = "Exception occurred while serving the request")})
    @PostMapping(value = "/case-details-create", produces = {"application/json"},
            consumes = {"application/json"})
    public ResponseEntity<CaseDetails> createCaseDetails(@Valid @RequestBody
                                                      CaseDetails details) {
        CaseDetails created = caseDetailsService.createCaseDetails(details);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
