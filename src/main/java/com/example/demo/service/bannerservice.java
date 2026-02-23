package com.example.demo.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.models.banner;
import com.example.demo.repository.bannerrepository;
@Service
public class bannerservice {
		@Autowired
		bannerrepository brepo;
		public String add1(banner b) {
			brepo.save(b);
			return "Successfully Added";
		}
		public List<banner> getall1(){
			return brepo.findAll();
			
		}

}
