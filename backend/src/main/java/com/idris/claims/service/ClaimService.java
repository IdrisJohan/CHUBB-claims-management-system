package com.idris.claims.service;

import com.idris.claims.entity.Claim;
import com.idris.claims.repository.ClaimRepository;
import org.springframework.stereotype.Service;

import com.idris.claims.entity.Staff;
import com.idris.claims.repository.StaffRepository;

import java.util.List;
import java.util.Optional;

import com.idris.claims.entity.ClaimStatus;

@Service
public class ClaimService {

    private final ClaimRepository claimRepository;
    private final StaffRepository staffRepository;

    public ClaimService(
            ClaimRepository claimRepository,
            StaffRepository staffRepository) {

        this.claimRepository = claimRepository;
        this.staffRepository = staffRepository;
    }

    public List<Claim> getAllClaims() {
        return claimRepository.findAll();
    }

    public Optional<Claim> getClaimById(Long id) {
        return claimRepository.findById(id);
    }

    public Claim createClaim(Claim claim) {
        return claimRepository.save(claim);
    }

    public Claim assignClaim(Long claimId, Long staffId) {

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new RuntimeException("Claim not found"));

        Staff staff = staffRepository.findById(staffId)
                .orElseThrow(() -> new RuntimeException("Staff not found"));

        claim.setAssignedStaff(staff);
        claim.setStatus(ClaimStatus.UNDER_REVIEW);

        return claimRepository.save(claim);
    }

}