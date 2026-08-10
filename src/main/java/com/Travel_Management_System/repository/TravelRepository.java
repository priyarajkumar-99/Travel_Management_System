package com.Travel_Management_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Travel_Management_System.entity.Travel;

public interface TravelRepository extends JpaRepository<Travel, Integer>{

}