package com.harsh.campuslostfound.repository;

import com.harsh.campuslostfound.entity.Claim;
import com.harsh.campuslostfound.entity.ClaimStatus;
import com.harsh.campuslostfound.entity.Item;
import com.harsh.campuslostfound.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
    long countByClaimant(User claimant);
    long countByClaimantAndStatus(User claimant, ClaimStatus status);
    long countByStatus(ClaimStatus status);
    List<Claim> findByClaimantOrItemOwnerOrderByCreatedAtDesc(User claimant, User owner);
    List<Claim> findByClaimantOrderByCreatedAtDesc(User claimant);
    List<Claim> findByItemOwnerOrderByCreatedAtDesc(User owner);
    List<Claim> findByItemAndStatusAndIdNot(Item item, ClaimStatus status, Long id);
    boolean existsByItemAndClaimant(Item item, User claimant);
    boolean existsByItemAndClaimantAndStatus(Item item, User claimant, ClaimStatus status);
}
