package com.nutritrack.repository;

import com.nutritrack.entity.MealPlan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface MealPlanRepository extends JpaRepository<MealPlan, Long> {
    
    @EntityGraph(attributePaths = {"user", "mealPlanDays"})
    Page<MealPlan> findByUserId(Long userId, Pageable pageable);
    
    @EntityGraph(attributePaths = {"user"})
    List<MealPlan> findByUserIdAndStatus(Long userId, MealPlan.PlanStatus status);
    
    @Query("SELECT mp FROM MealPlan mp WHERE mp.user.id = :userId AND mp.status = 'ACTIVE'")
    @EntityGraph(attributePaths = {"user", "mealPlanDays"})
    List<MealPlan> findActiveMealPlansByUserId(@Param("userId") Long userId);
    
    @Query("SELECT mp FROM MealPlan mp WHERE mp.user.id = :userId AND " +
           "mp.startDate <= :endDate AND mp.endDate >= :startDate")
    @EntityGraph(attributePaths = {"user"})
    List<MealPlan> findByUserIdAndDateRange(@Param("userId") Long userId,
                                            @Param("startDate") LocalDate startDate,
                                            @Param("endDate") LocalDate endDate);
    
    @Query("SELECT mp FROM MealPlan mp WHERE mp.user.id = :userId AND " +
           "mp.startDate <= :date AND mp.endDate >= :date")
    @EntityGraph(attributePaths = {"user"})
    List<MealPlan> findActiveMealPlansByUserIdAndDate(@Param("userId") Long userId,
                                                      @Param("date") LocalDate date);
}
