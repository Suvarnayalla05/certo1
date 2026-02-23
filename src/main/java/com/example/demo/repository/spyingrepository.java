package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.spying;
@Repository
public interface spyingrepository extends JpaRepository<spying, Integer> {

}
