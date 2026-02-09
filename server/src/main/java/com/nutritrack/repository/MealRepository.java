package com.nutritrack.repository;

import com.nutritrack.entity.Meal;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MealRepository extends JpaRepository<Meal, Long> {
    
    @EntityGraph(attributePaths = {"ingredients"})
    List<Meal> findByMealPlanDayId(Long dayId);
    
    @EntityGraph(attributePaths = {"ingredients"})
    List<Meal> findByMealType(Meal.MealType mealType);
    
    @Query("SELECT m FROM Meal m WHERE m.mealPlanDay.id = :dayId AND m.mealType = :mealType")
    @EntityGraph(attributePaths = {"ingredients"})
    List<Meal> findByMealPlanDayIdAndMealType(@Param("dayId") Long dayId,
                                              @Param("mealType") Meal.MealType mealType);
    
    @Query("SELECT m FROM Meal m WHERE m.mealPlanDay.mealPlan.id = :mealPlanId")
    @EntityGraph(attributePaths = {"ingredients"})
    List<Meal> findByMealPlanId(@Param("mealPlanId") Long mealPlanId);
}
