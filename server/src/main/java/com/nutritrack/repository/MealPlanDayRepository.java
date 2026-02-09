package com.nutritrack.repository;

import com.nutritrack.entity.MealPlanDay;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MealPlanDayRepository extends JpaRepository<MealPlanDay, Long> {
    
    @EntityGraph(attributePaths = {"meals"})
    List<MealPlanDay> findByMealPlanId(Long mealPlanId);
    
    @Query("SELECT mpd FROM MealPlanDay mpd WHERE mpd.mealPlan.id = :mealPlanId ORDER BY mpd.dayNumber ASC")
    @EntityGraph(attributePaths = {"meals", "meals.ingredients"})
    List<MealPlanDay> findByMealPlanIdOrderByDayNumberAsc(@Param("mealPlanId") Long mealPlanId);
    
    @Query("SELECT mpd FROM MealPlanDay mpd WHERE mpd.mealPlan.id = :mealPlanId AND mpd.dayNumber = :dayNumber")
    @EntityGraph(attributePaths = {"meals", "meals.ingredients"})
    Optional<MealPlanDay> findByMealPlanIdAndDayNumber(@Param("mealPlanId") Long mealPlanId,
                                                       @Param("dayNumber") Integer dayNumber);
}
