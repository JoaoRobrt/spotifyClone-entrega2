package com.joao.minispotifyspring.services;

import com.joao.minispotifyspring.entities.Subscription;
import com.joao.minispotifyspring.entities.UserEntity;
import com.joao.minispotifyspring.entities.enums.SubscriptionPlan;
import com.joao.minispotifyspring.entities.enums.SubscriptionStatus;
import com.joao.minispotifyspring.repositories.SubscriptionRepository;
import com.joao.minispotifyspring.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final UserRepository userRepository;
    private final SubscriptionRepository subscriptionRepository;

    public Subscription createSubscription(Long userID, String plan) {
        UserEntity user = userRepository.findById(userID).orElse(null);

        if (user == null) return null;

        Subscription newSubscription = new Subscription();
        newSubscription.setUser(user);
        newSubscription.setSignupDate(LocalDate.now());
        newSubscription.setPlan(SubscriptionPlan.valueOf(plan));
        newSubscription.setStatus(SubscriptionStatus.ACTIVE);
        newSubscription.setExpirationDate(LocalDate.now().plusMonths(1));
        return  subscriptionRepository.save(newSubscription);
    }

    public Subscription findByUserId(Long userId) {
        UserEntity user = new UserEntity();
        user.setId(userId);
        return subscriptionRepository.findByUserAndStatus(user, SubscriptionStatus.ACTIVE)
                .orElse(null);
    }

    public List<Subscription> list() {
        return subscriptionRepository.findAll();
    }
}
