package com.cigna.service.repository;

import java.util.List;


import com.cigna.service.entity.FeeSchecule;

public interface FeeScheduleDAO {

public boolean createFeeSchecule(FeeSchecule fs);
	
	public boolean updateFeeSchecule(FeeSchecule fs);
	
	public boolean deleteFeeSchecule(long fid);
	
	public FeeSchecule getFeeScheculebyId(long fid);
	
	public List<FeeSchecule> getAllFeeSchecule();
}
