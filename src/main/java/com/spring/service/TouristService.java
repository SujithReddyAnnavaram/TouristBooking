package com.spring.service;

import java.util.List;

import com.spring.entity.TouristData;

public interface TouristService {
	
	String registration(TouristData td);
    TouristData fetchTouristById(Integer id);
    List<TouristData> fetchAllTourists();
    String updateTourist(TouristData data);
    String updateTouristBudget(Integer id,Double data);
    String delete(Integer id);
}
