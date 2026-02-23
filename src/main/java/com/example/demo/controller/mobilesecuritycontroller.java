package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.mobilesecurity;
import com.example.demo.service.mobilesecurityservice;
@RestController
@RequestMapping("/api/v1")
public class mobilesecuritycontroller {
	@Autowired
	mobilesecurityservice msservice;
	@PostMapping("/add3")
	public String add3(@RequestBody mobilesecurity ms) {
		return msservice.add3(ms);
	}
	@GetMapping("/getall3")
	public List<mobilesecurity> getall3(){
		return msservice.getall3();
	}
	

}
