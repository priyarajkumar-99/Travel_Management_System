package com.Travel_Management_System.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Travel_Management_System.entity.Travel;
import com.Travel_Management_System.repository.TravelRepository;

@Service
public class TravelService {
@Autowired
TravelRepository travelRepository;

public String insertData(Travel travel) {
	travelRepository.save(travel);
	return "data inserted";
}
public Object fetchById(int id) {
	Optional<Travel> ot=travelRepository.findById(id);
	if(ot.isPresent()) {
		return ot.get();
	}
	else {
		return "no data at this id";
	}
}
public Object fetchAll() {
	List<Travel> l=travelRepository.findAll();
	if(l.isEmpty()) {
		return "no data to fetch";
	}
	else {
		return l;
	}
}
public String patchUpdate(Travel travel) {
	travelRepository.save(travel);
	return "data updated";
}
public String putUpdate(Travel travel) {
	travelRepository.save(travel);
	return "data updated";
}
public String deleteById(int id) {
	Optional<Travel> ot=travelRepository.findById(id);
    if(ot.isPresent()) {
    	travelRepository.deleteById(id);
    	return "data deleted";
    }
    else{
    	return "no data present at that id";
    }
}
public String deleteAll() {
	List<Travel> l=travelRepository.findAll();
	if(l.isEmpty()) {
		return "no data present to delete";
	}
	else {
		travelRepository.deleteAll();
		return "all data deleted";
	}
}
public String insertAll(List<Travel> travel) {
	travelRepository.saveAll(travel);
	return "all data inserted";
	
}
}
