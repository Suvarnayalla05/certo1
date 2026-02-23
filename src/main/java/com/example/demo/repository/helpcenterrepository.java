package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.helpcenter;
@Repository
public interface helpcenterrepository extends JpaRepository<helpcenter, Integer>{

}
