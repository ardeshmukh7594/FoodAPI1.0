package com.ut.main.service;

import java.util.List;

import com.ut.main.entity.Food;

public interface FoodService
{
	public List<Food> getAllFood();
	public String addFood(Food food);
}
