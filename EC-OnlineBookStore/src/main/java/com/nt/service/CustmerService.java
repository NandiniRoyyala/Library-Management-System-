package com.nt.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.nt.entity.Custmer;

public interface CustmerService {

	public Custmer insertCustmers(Custmer custmer);

	public Custmer UpdatessCustmers(Custmer custmer);

	public Custmer createdOrUpdatessCustmers(Custmer custmer);

	public Custmer getByCustmersId(Long id);

	public List<Custmer> getByAllCustm();

	public Page<Custmer> getByAllCustmersWithPaginations(int page, int size, String sortField, String pageDir);

}
