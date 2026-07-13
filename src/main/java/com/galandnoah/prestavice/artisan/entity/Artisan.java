package com.galandnoah.prestavice.artisan.entity;

import com.galandnoah.prestavice.auth.entity.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;
import java.util.UUID;

@Table(name = "artisans")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Artisan {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(unique = true, name = "phone_number")
    private String phoneNumber;

    private String city;

    private String service;

    private String bio;

    private Boolean isCertified;

    @CreationTimestamp
    @Column(updatable = false)
    private Timestamp createdAt;

    @UpdateTimestamp
    private Timestamp updatedAt;

}
