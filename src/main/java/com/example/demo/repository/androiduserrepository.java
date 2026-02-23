package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.anroiduser;
@Repository
public interface androiduserrepository extends JpaRepository<anroiduser, Integer>{

}
