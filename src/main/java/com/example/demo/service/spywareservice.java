package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.spyware;
import com.example.demo.repository.spywarerepository;
@Service
public class spywareservice {
@Autowired
	spywarerepository srepo;
	public String add4(spyware s){
		srepo.save(s);
		return "successfully added";
	}
	public List<spyware> getall4(){
		return srepo.findAll();
	}
	

}
