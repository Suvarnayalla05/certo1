package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.anroiduser;
import com.example.demo.repository.androiduserrepository;
@Service
public class androiduserservice {
	@Autowired
	androiduserrepository arepo;
	public String add2(anroiduser a) {
		arepo.save(a);
		return"successfully added";
	}
	public List<anroiduser> getall2(){
		return arepo.findAll();
	}
	

}
