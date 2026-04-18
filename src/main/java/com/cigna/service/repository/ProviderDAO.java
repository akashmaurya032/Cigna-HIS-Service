package com.cigna.service.repository;

import java.util.List;

import com.cigna.service.entity.Provider;

public interface ProviderDAO {

	public boolean addProvider(Provider p);

	public boolean updateProvider(Provider p);

	public boolean deleteProvider(long pid);

	public Provider getProviderbyId(long pid);

	public List<Provider> getAllProvider();
}
