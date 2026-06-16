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
import com.spring.service.TouristService;


@RestController
public class TouristController {
	
	@Autowired
    private TouristService service;
	
	@PostMapping("/tourists")
	public ResponseEntity<String> registration(@RequestBody TouristData data){
		String sucess=service.registration(data);	
		return new ResponseEntity<String>(sucess,HttpStatus.CREATED);
	}
	@GetMapping("/tourists/{id}")
	public ResponseEntity<?> fetchTourist(@PathVariable("id") Integer Id){
		
		
			TouristData info=service.fetchTouristById(Id);
			return new ResponseEntity<TouristData>(info,HttpStatus.OK);
		
	}
	
	@GetMapping("/tourists")
	public ResponseEntity<List<TouristData>> list(){
		List<TouristData> lis=service.fetchAllTourists();
		return new ResponseEntity<List<TouristData>>(lis,HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<String> updateTourist(@PathVariable("id") Integer id,@RequestBody TouristData data){
		         data.setId(id);
			String success=service.updateTourist(data);
			return new ResponseEntity<String>(success,HttpStatus.OK);
		
	}
	
	@PatchMapping("/{id}/budget")
	public ResponseEntity<String> updateBudget(@PathVariable("id")Integer id,@RequestParam("cost")Double budget){
		
			String success=service.updateTouristBudget(id, budget);
			return new ResponseEntity<String>(success,HttpStatus.OK);
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable("id")Integer id){
		
			String deleted=service.delete(id);
			return new ResponseEntity<String>(deleted,HttpStatus.NO_CONTENT);

	}
	
}
