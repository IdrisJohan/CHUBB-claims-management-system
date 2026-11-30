package com.idris.claims.service;

import com.idris.claims.dto.DashboardStatsResponse;
import com.idris.claims.entity.ClaimStatus;
import com.idris.claims.repository.ClaimRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final ClaimRepository claimRepository;

    public DashboardService(ClaimRepository claimRepository) {
        this.claimRepository = claimRepository;
    }

    public DashboardStatsResponse getStats() {

        return new DashboardStatsResponse(
                claimRepository.countByStatus(ClaimStatus.SUBMITTED),
                claimRepository.countByStatus(ClaimStatus.UNDER_REVIEW),
                claimRepository.countByStatus(ClaimStatus.APPROVED),
                claimRepository.countByStatus(ClaimStatus.REJECTED)
        );
    }
}