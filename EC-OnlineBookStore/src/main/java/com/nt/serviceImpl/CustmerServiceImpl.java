package com.nt.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.nt.entity.Custmer;
import com.nt.exceptions.CustmerIDNotFoundException;
import com.nt.repository.CustmerRepoo;
import com.nt.service.CustmerService;

@Service
public class CustmerServiceImpl implements CustmerService {

	@Autowired
	CustmerRepoo custmerRepoo;

	@Override
	public Custmer insertCustmers(Custmer custmer) {

		Custmer cus = custmerRepoo.save(custmer);

		return cus;
	}

	@Override
	public Custmer UpdatessCustmers(Custmer custmer) {

		Custmer cus = custmerRepoo.save(custmer);

		return cus;
	}

	@Override
	public Custmer createdOrUpdatessCustmers(Custmer custmer) {

		if (custmer.getId() == null) {

			custmerRepoo.save(custmer);

		} else {

			Optional<Custmer> byId = custmerRepoo.findById(custmer.getId());
			if (byId.isPresent()) {
				Custmer existData = byId.get();
				existData.setName(custmer.getName());
				existData.setEmail(custmer.getEmail());
				custmerRepoo.save(existData);

			} else {

				throw new RuntimeException("Custmer Not Found");
			}
		}
		return custmer;
	}

	@Override
	public Custmer getByCustmersId(Long id) {
		Optional<Custmer> byId = custmerRepoo.findById(id);
		if(!byId.isPresent()) {
			
			throw new CustmerIDNotFoundException("Custmer Id Not Found");
		}
		return byId.get();
	}

	@Override
	public List<Custmer> getByAllCustm() {
		List<Custmer> list = custmerRepoo.findAll();
		
		return list;
	}


	
	@Override
	public Page<Custmer> getByAllCustmersWithPaginations(int page, int size, String sortField, String pageDir) {
		
	Sort sort = pageDir.equalsIgnoreCase("asc") ? Sort.by(sortField).ascending() : Sort.by(sortField).descending();
		
		PageRequest request = PageRequest.of(page, size, sort);
		
		return custmerRepoo.findAll(request);
	}

}
