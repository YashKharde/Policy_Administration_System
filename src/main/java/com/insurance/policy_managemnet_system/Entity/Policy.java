package com.insurance.policy_managemnet_system.Entity;

import com.insurance.policy_managemnet_system.Enums.PolicyStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "POLICY_ID")
    Long id;

    String policyNumber;

    BigDecimal sumInsured;
    BigDecimal premiumAmount;
    LocalDate startDate;
    LocalDate endDate;

    @Enumerated(EnumType.STRING)
    PolicyStatus policyStatus;

    @ManyToOne
    @JoinColumn(name = "CUST_ID")
    Customer customer;

    @ManyToOne
    @JoinColumn(name = "POLICY_TYPE_ID")
    PolicyType policyType;

    @OneToMany(mappedBy = "policy")
    Claim claims;

}
