package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.helpcenter;
import com.example.demo.repository.helpcenterrepository;
@Service
public class helpcenterservice {
	@Autowired
	helpcenterrepository hrepo;
	public String add5(helpcenter h) {
		hrepo.save(h);
		return "successfully added";
	}
	public List<helpcenter>getall5(){
		return hrepo.findAll();
	}

}
