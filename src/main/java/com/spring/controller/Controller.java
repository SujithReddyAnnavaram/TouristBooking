package com.spring.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.spring.entity.TouristData;
import com.spring.exception.TouristDataError;
import com.spring.service.ITourist;


@RestController
public class Controller {
	
	@Autowired
    private ITourist service;
	
	@PostMapping("/Tourist_Reg")
	public ResponseEntity<String> registration(@RequestBody TouristData data){
		String sucess=service.registration(data);	
		return new ResponseEntity<String>(sucess,HttpStatus.CREATED);
	}
	@GetMapping("/findTourist/{id}")
	public ResponseEntity<?> fetchTourist(@PathVariable("id") Integer Id){
		
		
			TouristData info=service.fetchTouristById(Id);
			return new ResponseEntity<TouristData>(info,HttpStatus.OK);
		
	}
	
	@GetMapping("/Tourist_List")
	public ResponseEntity<List<TouristData>> list(){
		List<TouristData> lis=service.fetchAllTourists();
		return new ResponseEntity<List<TouristData>>(lis,HttpStatus.OK);
	}
	
	@PutMapping("/update_Tourist")
	public ResponseEntity<String> updateTourist(@RequestBody TouristData data){
		
			String success=service.updateTourist(data);
			return new ResponseEntity<String>(success,HttpStatus.ACCEPTED);
		
	}
	
	@PatchMapping("/update_Budget")
	public ResponseEntity<String> updateBudget(@RequestParam("id")Integer id,@RequestParam("cost")Double budget){
		
			String success=service.updateTouristBudget(id, budget);
			return new ResponseEntity<String>(success,HttpStatus.CREATED);
		
	}
	
	@DeleteMapping("delete_Tourist/{id}")
	public ResponseEntity<String> delete(@PathVariable("id")Integer id){
		
			String deleted=service.delete(id);
			return new ResponseEntity<String>(deleted,HttpStatus.GONE);

	}
	
}
