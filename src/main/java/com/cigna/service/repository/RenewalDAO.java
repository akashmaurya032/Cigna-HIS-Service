package com.cigna.service.repository;

import java.util.List;


import com.cigna.service.entity.Renewal;

public interface RenewalDAO {

	public boolean createRenewal(Renewal r, long pid);

	public boolean updateRenewal(Renewal r);

	public boolean deleteRenewal(long rid);

	public Renewal getRenewalbyId(long rid);

	public List<Renewal> getAllRenewal();
}
