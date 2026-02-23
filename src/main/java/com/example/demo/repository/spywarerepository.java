package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.spyware;
@Repository
public interface spywarerepository extends JpaRepository<spyware, Integer>{

}
