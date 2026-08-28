package com.insurance.policy_managemnet_system.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CLAIM_ID")
    Long id;
    String claimNumber;
    LocalDate claimIssued;
    LocalDate claimSettled;

    @ManyToOne
    @JoinColumn(name = "POLICY_ID")
    Policy policy;
}
