package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.spying;
import com.example.demo.service.spyingservice;
@RestController
@RequestMapping("/api/v1")
public class spyingcontroller {
	@Autowired
	spyingservice service;
	@PostMapping("/add6")
	public String add6(@RequestBody spying s) {
		return service.add6(s);
	}
	@GetMapping("getall6")
	public List<spying>getall6(){
		return service.getall6();
	}

}
