package com.idris.claims.service;

import com.idris.claims.entity.Claim;
import com.idris.claims.repository.ClaimRepository;
import org.springframework.stereotype.Service;

import com.idris.claims.entity.Staff;
import com.idris.claims.repository.StaffRepository;

import java.util.List;
import java.util.Optional;
import com.idris.claims.dto.request.CreateClaimRequest;
import com.idris.claims.entity.ClaimStatus;

import com.idris.claims.exception.ClaimNotFoundException;
import com.idris.claims.exception.StaffNotFoundException;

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
                .orElseThrow(() -> new ClaimNotFoundException("Claim not found"));

        Staff staff = staffRepository.findById(staffId)
                .orElseThrow(() -> new StaffNotFoundException("Staff not found"));

        claim.setAssignedStaff(staff);
        claim.setStatus(ClaimStatus.UNDER_REVIEW);

        return claimRepository.save(claim);
    }

    public Claim approveClaim(Long claimId) {

            Claim claim = claimRepository.findById(claimId)
                    .orElseThrow(() -> new ClaimNotFoundException("Claim not found"));

            claim.setStatus(ClaimStatus.APPROVED);

            return claimRepository.save(claim);
        }

        public Claim rejectClaim(Long claimId) {

            Claim claim = claimRepository.findById(claimId)
                    .orElseThrow(() -> new ClaimNotFoundException("Claim not found"));

            claim.setStatus(ClaimStatus.REJECTED);

            return claimRepository.save(claim);
        }

        public Claim createClaim(CreateClaimRequest request) {

        Claim claim = new Claim();

        claim.setClaimNumber(request.getClaimNumber());
        claim.setClaimantName(request.getClaimantName());
        claim.setClaimantEmail(request.getClaimantEmail());
        claim.setDescription(request.getDescription());

        claim.setStatus(ClaimStatus.SUBMITTED);

        return claimRepository.save(claim);
    }

}