package com.insurance.policy_managemnet_system.Service;

import com.insurance.policy_managemnet_system.Entity.Policy;
import com.insurance.policy_managemnet_system.Repository.PolicyRepository;
import org.springframework.stereotype.Service;

@Service
public class PolicyService {

    final PolicyRepository policyRepository;

    public PolicyService(PolicyRepository policyRepository) {
        this.policyRepository = policyRepository;
    }

    public Policy getPolicyById(Long id) {
        return policyRepository.findById(id).orElseThrow(()->new RuntimeException("Policy Not Found "+id));
    }
}
