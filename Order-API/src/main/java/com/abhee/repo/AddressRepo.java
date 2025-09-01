package com.abhee.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhee.entity.Address;

public interface AddressRepo extends JpaRepository<Address, Integer> {

}
