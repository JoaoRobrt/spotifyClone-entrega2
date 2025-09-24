package com.joao.minispotifyspring.repositories;

import com.joao.minispotifyspring.entities.Subscription;
import com.joao.minispotifyspring.entities.UserEntity;
import com.joao.minispotifyspring.entities.enums.SubscriptionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    Optional<Subscription> findByUserAndStatus(UserEntity user, SubscriptionStatus status);
}
