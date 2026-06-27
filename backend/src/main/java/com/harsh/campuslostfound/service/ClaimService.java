package com.harsh.campuslostfound.service;

import com.harsh.campuslostfound.dto.WorkflowDtos.ClaimRequest;
import com.harsh.campuslostfound.dto.WorkflowDtos.ClaimResponse;
import com.harsh.campuslostfound.entity.Claim;
import com.harsh.campuslostfound.entity.ClaimStatus;
import com.harsh.campuslostfound.entity.Item;
import com.harsh.campuslostfound.entity.ItemStatus;
import com.harsh.campuslostfound.entity.User;
import com.harsh.campuslostfound.exception.BadRequestException;
import com.harsh.campuslostfound.exception.ResourceNotFoundException;
import com.harsh.campuslostfound.repository.ClaimRepository;
import com.harsh.campuslostfound.repository.ItemRepository;
import com.harsh.campuslostfound.repository.UserRepository;
import com.harsh.campuslostfound.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClaimService {
    private final ClaimRepository claimRepository;
    private final ItemRepository itemRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;
    private final ActivityService activityService;

    public ClaimResponse submit(ClaimRequest request) {
        User user = currentUser();
        Item item = itemRepository.findById(request.itemId()).orElseThrow(() -> new ResourceNotFoundException("Item not found."));
        if (item.getOwner().getId().equals(user.getId())) throw new BadRequestException("You cannot claim your own item.");
        if (claimRepository.existsByItemAndClaimant(item, user)) throw new BadRequestException("You have already claimed this item.");
        Claim claim = new Claim();
        claim.setItem(item);
        claim.setClaimant(user);
        claim.setProofDescription(request.message());
        claim.setProofImageUrl(request.proofImageUrl());
        notificationService.send(item.getOwner(), "New claim", user.getName() + " submitted a claim for " + item.getTitle());
        activityService.log(user, "CLAIM_SUBMITTED", item.getTitle());
        return toResponse(claimRepository.save(claim));
    }

    public List<ClaimResponse> myClaims() {
        User user = currentUser();
        return claimRepository.findByClaimantOrderByCreatedAtDesc(user).stream().map(this::toResponse).toList();
    }

    public List<ClaimResponse> receivedClaims() {
        User user = currentUser();
        return claimRepository.findByItemOwnerOrderByCreatedAtDesc(user).stream().map(this::toResponse).toList();
    }

    public List<ClaimResponse> allRelatedClaims() {
        User user = currentUser();
        return claimRepository.findByClaimantOrItemOwnerOrderByCreatedAtDesc(user, user).stream().map(this::toResponse).toList();
    }

    @Transactional
    public ClaimResponse approve(Long id) {
        Claim claim = claimRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Claim not found."));
        checkItemOwner(claim);
        claim.setStatus(ClaimStatus.APPROVED);
        claim.getItem().setStatus(ItemStatus.RETURNED);
        itemRepository.save(claim.getItem());
        for (Claim otherClaim : claimRepository.findByItemAndStatusAndIdNot(claim.getItem(), ClaimStatus.PENDING, claim.getId())) {
            otherClaim.setStatus(ClaimStatus.REJECTED);
            claimRepository.save(otherClaim);
        }
        notificationService.send(claim.getClaimant(), "Claim approved", claim.getItem().getTitle());
        activityService.log(currentUser(), "CLAIM_REVIEWED", claim.getItem().getTitle() + " " + claim.getStatus());
        return toResponse(claimRepository.save(claim));
    }

    @Transactional
    public ClaimResponse reject(Long id) {
        Claim claim = claimRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Claim not found."));
        checkItemOwner(claim);
        claim.setStatus(ClaimStatus.REJECTED);
        notificationService.send(claim.getClaimant(), "Claim rejected", claim.getItem().getTitle());
        activityService.log(currentUser(), "CLAIM_REVIEWED", claim.getItem().getTitle() + " " + claim.getStatus());
        return toResponse(claimRepository.save(claim));
    }

    @Transactional
    public ClaimResponse decide(Long id, ClaimStatus status) {
        if (status == ClaimStatus.APPROVED) return approve(id);
        if (status == ClaimStatus.REJECTED) return reject(id);
        throw new BadRequestException("Claim can only be approved or rejected.");
    }

    private void checkItemOwner(Claim claim) {
        if (!claim.getItem().getOwner().getId().equals(currentUser().getId())) throw new AccessDeniedException("Only item owner can review claims.");
    }

    private User currentUser() {
        CustomUserDetails details = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userRepository.findById(details.user().getId()).orElseThrow();
    }

    private ClaimResponse toResponse(Claim claim) {
        return new ClaimResponse(claim.getId(), claim.getItem().getId(), claim.getItem().getTitle(), claim.getClaimant().getName(), claim.getItem().getOwner().getName(), claim.getProofDescription(), claim.getStatus(), claim.getCreatedAt());
    }
}
