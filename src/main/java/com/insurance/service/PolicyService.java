package com.insurance.service;

import java.util.List;

import com.insurance.dao.PolicyDAO;
import com.insurance.entity.Policy;

public class PolicyService {

    private PolicyDAO policyDAO = new PolicyDAO();

    public void addPolicy(Policy policy) {
        policyDAO.savePolicy(policy);
    }

    public List<Policy> getAllPolicies() {
        return policyDAO.getAllPolicies();
    }

    public Policy getPolicy(Long id) {
        return policyDAO.getPolicyById(id);
    }

	public PolicyDAO getPolicyDAO() {
		return policyDAO;
	}

	public void setPolicyDAO(PolicyDAO policyDAO) {
		this.policyDAO = policyDAO;
	}
    
}