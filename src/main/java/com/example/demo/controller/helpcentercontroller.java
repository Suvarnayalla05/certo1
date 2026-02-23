package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.helpcenter;
import com.example.demo.service.helpcenterservice;
@RestController
@RequestMapping("/api/v1")
public class helpcentercontroller {
	@Autowired
	helpcenterservice hservice;
	@PostMapping("/add5")
	public String add5(@RequestBody helpcenter h) {
		return hservice.add5(h);	
	}
	@GetMapping("/getall5")
	public List<helpcenter>getall5(){
		return hservice.getall5();
	}

}
