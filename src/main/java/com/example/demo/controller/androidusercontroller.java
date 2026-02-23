package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.anroiduser;
import com.example.demo.service.androiduserservice;
@RestController
@RequestMapping("/api/v1")
public class androidusercontroller {
	@Autowired
	androiduserservice aservice;
	@PostMapping("/add2")
	public String add2(@RequestBody anroiduser a) {
		return aservice.add2(a);
	}
	@GetMapping("/getall2")
	public List<anroiduser> getall2(){
		return aservice.getall2();
	}

}
