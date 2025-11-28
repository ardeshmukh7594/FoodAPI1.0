package com.ut.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ut.main.entity.Food;

public interface FoodRepository extends JpaRepository<Food, Integer>
{

}
