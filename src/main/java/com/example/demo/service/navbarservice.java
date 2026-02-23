package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.navbar;
import com.example.demo.repository.navbarrepository;

@Service
public class navbarservice {
	@Autowired
	navbarrepository repo;
	public String add(navbar n) {
		repo.save(n);
		return "Successfully Added";
	}
	public List<navbar> getall(){
		return repo.findAll();
		
	}

}
