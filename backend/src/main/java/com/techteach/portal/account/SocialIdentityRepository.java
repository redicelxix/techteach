package com.techteach.portal.account;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SocialIdentityRepository extends JpaRepository<SocialIdentity, Long> {
    Optional<SocialIdentity> findByProviderAndProviderUserId(SocialProvider provider, String providerUserId);
    boolean existsByUser_IdAndProvider(Long userId, SocialProvider provider);
}
