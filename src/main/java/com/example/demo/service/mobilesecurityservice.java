package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.mobilesecurity;
import com.example.demo.repository.mobilesecurityrepository;
@Service
public class mobilesecurityservice {
	@Autowired
	mobilesecurityrepository msrepo;
	public String add3(mobilesecurity ms) {
		msrepo.save(ms);
		return "successfully added";
	}
	public List<mobilesecurity> getall3(){
		return msrepo.findAll();
		
	}
	
	

}
