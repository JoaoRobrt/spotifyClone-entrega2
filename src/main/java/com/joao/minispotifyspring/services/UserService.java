package com.joao.minispotifyspring.services;

import com.joao.minispotifyspring.entities.Subscription;
import com.joao.minispotifyspring.entities.UserEntity;
import com.joao.minispotifyspring.entities.enums.SubscriptionPlan;
import com.joao.minispotifyspring.entities.enums.SubscriptionStatus;
import com.joao.minispotifyspring.repositories.SubscriptionRepository;
import com.joao.minispotifyspring.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final SubscriptionService subscriptionService;
    private final SubscriptionRepository subscriptionRepository;

    public UserEntity findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Transactional
    public UserEntity createUser(UserEntity user, String plan) {

        Subscription newSubscription = subscriptionService.createSubscription(user.getId(), plan);
        UserEntity savedUser = userRepository.save(user);

        Subscription savedSubscription = subscriptionRepository.save(newSubscription);

        savedUser.setSubscription(savedSubscription);

        return savedUser;
    }

    public List<UserEntity> findAll() {
        return userRepository.findAll();
    }

}
