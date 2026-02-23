package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.spying;
import com.example.demo.repository.spyingrepository;
@Service
public class spyingservice {
	@Autowired
	spyingrepository repo;
	public String add6(spying s) {
		repo.save(s);
		return "successfully added";
	}
	public List<spying>getall6(){
		return repo.findAll();
	}

}
