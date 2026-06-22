package com.example.notification.repository;

import com.example.notification.domain.RateLimitConfig;
import com.example.notification.domain.enums.Channel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RateLimitConfigRepository extends JpaRepository<RateLimitConfig, UUID> {
    List<RateLimitConfig> findAllByTenantId(UUID tenantId);
    Optional<RateLimitConfig> findByTenantIdAndChannel(UUID tenantId, Channel channel);
}
