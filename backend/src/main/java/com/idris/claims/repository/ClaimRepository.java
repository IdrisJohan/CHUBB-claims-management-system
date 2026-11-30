package com.idris.claims.repository;

import java.util.Optional;
import com.idris.claims.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

Optional<Claim> findByClaimNumber(String claimNumber);

@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long> {

    Optional<Claim> findByClaimNumber(String claimNumber);

}