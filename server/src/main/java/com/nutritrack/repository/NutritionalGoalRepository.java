package com.nutritrack.repository;

import com.nutritrack.entity.NutritionalGoal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface NutritionalGoalRepository extends JpaRepository<NutritionalGoal, Long> {
    
    List<NutritionalGoal> findByUserIdAndStatus(Long userId, NutritionalGoal.GoalStatus status);
    
    @Query("SELECT ng FROM NutritionalGoal ng WHERE ng.user.id = :userId AND ng.status = 'ACTIVE'")
    List<NutritionalGoal> findActiveGoalsByUserId(@Param("userId") Long userId);
    
    @Query("SELECT ng FROM NutritionalGoal ng WHERE ng.user.id = :userId AND " +
           "ng.status = 'ACTIVE' AND ng.goalType = :goalType")
    List<NutritionalGoal> findActiveGoalsByUserIdAndGoalType(@Param("userId") Long userId,
                                                             @Param("goalType") NutritionalGoal.GoalType goalType);
    
    List<NutritionalGoal> findByUserId(Long userId);
}
