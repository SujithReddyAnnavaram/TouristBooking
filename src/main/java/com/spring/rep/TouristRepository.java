package com.spring.rep;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.spring.entity.TouristData;

@Repository
public interface TouristRepository extends JpaRepository<TouristData, Integer> {

}
