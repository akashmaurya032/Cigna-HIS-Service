package com.cigna.service.repository;

import java.util.List;

import com.cigna.service.entity.Hospital;

public interface HospitalDAO {

	public boolean addHospital(Hospital h);

	public boolean updateHospital(Hospital h);

	public boolean deleteHospital(long hid);

	public Hospital getHospitalbyId(long hid);

	public List<Hospital> getAllHospital();
}
