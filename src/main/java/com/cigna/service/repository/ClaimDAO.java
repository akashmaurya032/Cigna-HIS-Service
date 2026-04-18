package com.cigna.service.repository;

import java.util.List;

import com.cigna.service.entity.Claim;

public interface ClaimDAO {

	public boolean createClaim(Claim c, long policyId, long hospitalId);
	
	public boolean updateClaim(Claim c);
	
	public boolean deleteClaim(long cid);
	
	public Claim getClaimbyId(long cid);
	
	public List<Claim> getAllClaim();
	
	public boolean assignPolicyAndHospitalToClaim(long clId,long pid, long hid);
	
	
}
