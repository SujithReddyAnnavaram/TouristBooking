package com.spring.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.entity.TouristData;
import com.spring.exception.TouristDataError;
import com.spring.rep.TouristRepository;
import com.spring.rep.TouristRepository;

@Service
public class TouristServiceImpl implements TouristService {
	
	private TouristRepository repo;
	
	@Autowired
	public void setRepo(TouristRepository rip) {
		this.repo=rip;
	}

	@Override
	public String registration(TouristData data) {
		TouristData info=repo.save(data);
		return "Registered succefull with id : "+info.getId();
	}

	@Override
	public TouristData fetchTouristById(Integer id) {

		return 
	    repo.findById(id).orElseThrow(()->new TouristDataError("Tourist doesn't exists with the id : "+id));
	}

	@Override
	public List<TouristData> fetchAllTourists() {
		
		return repo.findAll();
	}

	@Override
	public String updateTourist(TouristData data) {
		Optional<TouristData> optional=repo.findById(data.getId());
		
		
		if(optional.isPresent()) {
		repo.save(data);
		return "Tourist info updated with id : "+data.getId();
		}
		throw new TouristDataError("Tourist Not Found Error");
	}

	@Override
	public String updateTouristBudget(Integer id, Double cost) {
		Optional<TouristData> opt=repo.findById(id);
		if(opt.isPresent()) {
			TouristData info=opt.get();
			info.setCost(cost);
			repo.save(info);
			return "Budget changed of the tourist with id : "+id+" & "+cost;
		}else {
		throw new TouristDataError("Tourist Not Found");
		}
	}

	@Override
	public String delete(Integer id) {
		Optional<TouristData> opt=repo.findById(id);
			if(opt.isPresent()) {
				repo.deleteById(id);
				return "Deleted the Tourist Data with id : "+id;
			}else {
				throw new TouristDataError("Tourist Not Found");
			}
	}

}
