package com.insurance.policy_managemnet_system.Entity;

import com.insurance.policy_managemnet_system.Enums.MaritalStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

import static jakarta.persistence.GenerationType.SEQUENCE;

@Entity
@Data
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CUST_ID")
    Long id;

    String name;
    Integer age;
    String phoneNumber;
    String email;

    @OneToMany(mappedBy = "customer")
    List<Policy> policy;

    @Enumerated(EnumType.STRING)
    MaritalStatus maritalStatus;
    @Embedded
    Address address;

    @Embeddable
    private static class Address {
        String street;
        String city;
        String state;
        String pincode;
    }

}
