package com.soohyun.nutrition_api.repository;

import com.soohyun.nutrition_api.model.Meal;
import com.soohyun.nutrition_api.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MealRepository extends JpaRepository<Meal, UUID> {
    Page<Meal> findByUser(User currentUser, Pageable pageable);
}
