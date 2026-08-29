package com.insurance.policy_managemnet_system;

import com.insurance.policy_managemnet_system.Entity.Policy;
import com.insurance.policy_managemnet_system.Repository.PolicyRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PolicyService {

    @Autowired
    final PolicyRepository policyRepository;

    public PolicyService(PolicyRepository policyRepository) {
        this.policyRepository = policyRepository;
    }

    public Policy getPolicyById(Long id) {
        return policyRepository.findById(id).orElseThrow(NullPointerException::new);
    }
}
