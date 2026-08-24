package com.soohyun.nutrition_api.controller;

import com.soohyun.nutrition_api.exception.MealNotFoundException;
import com.soohyun.nutrition_api.model.Meal;
import com.soohyun.nutrition_api.model.User;
import com.soohyun.nutrition_api.service.MealService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@RestController
@RequestMapping("/api/meals")
@SecurityRequirement(name = "bearerAuth")
public class MealController {
    private final MealService mealService;

    @Autowired
    public MealController(MealService mealService) {
        this.mealService = mealService;
    }

    @GetMapping
    Page<Meal> all(@AuthenticationPrincipal User currentUser, Pageable pageable) {
        return mealService.getAllMeals(currentUser, pageable);
    }

    @GetMapping("/{id}")
    Meal one(@PathVariable UUID id, @AuthenticationPrincipal User currentUser) {
        Meal existingMeal = mealService.getMealById(id)
                .orElseThrow(() -> new MealNotFoundException(id));

        if (!existingMeal.getUser().getId().equals(currentUser.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not authorized to perform this action");
        }

        return existingMeal;
    }

    @PostMapping
    Meal newMeal(@Valid @RequestBody Meal newMeal, @AuthenticationPrincipal User currentUser) {
        newMeal.setUser(currentUser);
        return mealService.createMeal(newMeal);
    }

    @PatchMapping("/{id}")
    Meal updateMeal(@PathVariable UUID id, @Valid @RequestBody Meal updatedMeal, @AuthenticationPrincipal User currentUser) {
        Meal existingMeal = mealService.getMealById(id).
                orElseThrow(() -> new MealNotFoundException(id));

        if (!existingMeal.getUser().getId().equals(currentUser.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not authorized to perform this action");
        }

        return mealService.updateMeal(id, updatedMeal);
    }

    @DeleteMapping("/{id}")
    void deleteMeal(@PathVariable UUID id, @AuthenticationPrincipal User currentUser) {
        Meal existingMeal = mealService.getMealById(id)
                .orElseThrow(() -> new MealNotFoundException(id));

        if (!existingMeal.getUser().getId().equals(currentUser.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not authorized to perform this action");
        }

        mealService.deleteMeal(id);
    }
}
