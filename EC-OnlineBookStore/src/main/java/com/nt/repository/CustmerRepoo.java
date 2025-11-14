package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nt.entity.Custmer;

@Repository  // its a optional
public interface CustmerRepoo  extends JpaRepository<Custmer, Long>{

}
