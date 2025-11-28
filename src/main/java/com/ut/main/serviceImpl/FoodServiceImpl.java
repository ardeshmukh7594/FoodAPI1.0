package com.ut.main.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ut.main.entity.Food;
import com.ut.main.repository.FoodRepository;
import com.ut.main.service.FoodService;

@Service
public class FoodServiceImpl implements FoodService 
{

	@Autowired
	private FoodRepository foodRepository;
	
	@Override
	public List<Food> getAllFood() 
	{
		return foodRepository.findAll();
	}

	@Override
	public String addFood(Food food) {
		return foodRepository.save(food).toString();
	}

}
