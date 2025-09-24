package com.joao.minispotifyspring.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.joao.minispotifyspring.entities.enums.SubscriptionPlan;
import com.joao.minispotifyspring.entities.enums.SubscriptionStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "subscriptions")
@Getter @Setter @NoArgsConstructor
public class Subscription {


    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private LocalDate signupDate;
    private LocalDate expirationDate;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private SubscriptionStatus status;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private SubscriptionPlan plan;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    @JsonBackReference("user-subscription")
    private UserEntity user;

    public Subscription(UserEntity user, SubscriptionPlan plan) {
        this.user = user;
        this.plan = plan;
        this.status = SubscriptionStatus.ACTIVE;
        this.signupDate = LocalDate.now();
    }
}