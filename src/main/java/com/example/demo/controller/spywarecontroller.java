package com.example.demo.controller;

	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.PostMapping;
	import org.springframework.web.bind.annotation.RequestBody;
	import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.bind.annotation.RestController;

	import com.example.demo.models.spyware;
	import com.example.demo.service.spywareservice;
	@RestController
	@RequestMapping("/api/v1")
	public class spywarecontroller {
		@Autowired
		spywareservice service;
		@PostMapping("/add4")
		public String add4(@RequestBody spyware s) {
			return service.add4(s);
		}
		@GetMapping("/getall4")
		public List<spyware>getall4(){
			return service.getall4();
			
		}
}
