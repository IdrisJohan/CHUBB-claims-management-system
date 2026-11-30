package com.idris.claims.controller;

import com.idris.claims.entity.Claim;
import com.idris.claims.service.ClaimService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;
import com.idris.claims.dto.request.CreateClaimRequest;

@RestController
@RequestMapping("/api/claims")
@CrossOrigin(origins = "http://localhost:4200")
public class ClaimController {

    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    @GetMapping
    public List<Claim> getAllClaims() {
        return claimService.getAllClaims();
    }

    @GetMapping("/{id}")
    public Optional<Claim> getClaimById(@PathVariable Long id) {
        return claimService.getClaimById(id);
    }

   @PostMapping
    public Claim createClaim(
            @Valid
            @RequestBody CreateClaimRequest request) {

        return claimService.createClaim(request);
    }

    @PutMapping("/{claimId}/assign/{staffId}")
    public Claim assignClaim(
            @PathVariable Long claimId,
            @PathVariable Long staffId) {

        return claimService.assignClaim(claimId, staffId);
    }

    @PutMapping("/{id}/approve")
    public Claim approveClaim(@PathVariable Long id) {
        return claimService.approveClaim(id);
    }

    @PutMapping("/{id}/reject")
    public Claim rejectClaim(@PathVariable Long id) {
        return claimService.rejectClaim(id);
    }


}