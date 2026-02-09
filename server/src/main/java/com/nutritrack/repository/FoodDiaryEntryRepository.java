package com.nutritrack.repository;

import com.nutritrack.entity.FoodDiaryEntry;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface FoodDiaryEntryRepository extends JpaRepository<FoodDiaryEntry, Long> {
    
    Page<FoodDiaryEntry> findByUserIdAndLoggedAtBetween(Long userId, 
                                                         LocalDateTime start, 
                                                         LocalDateTime end, 
                                                         Pageable pageable);
    
    List<FoodDiaryEntry> findByUserIdAndLoggedAtBetween(Long userId, 
                                                        LocalDateTime start, 
                                                        LocalDateTime end);
    
    @Query(value = "SELECT * FROM food_diary_entries " +
           "WHERE user_id = :userId AND DATE(logged_at) = DATE(:date)",
           nativeQuery = true)
    List<FoodDiaryEntry> findByUserIdAndDate(@Param("userId") Long userId,
                                             @Param("date") LocalDateTime date);
    
    @Query(value = "SELECT " +
           "COALESCE(SUM(calories), 0) as total_calories, " +
           "COALESCE(SUM(protein), 0) as total_protein, " +
           "COALESCE(SUM(carbs), 0) as total_carbs, " +
           "COALESCE(SUM(fats), 0) as total_fats, " +
           "COALESCE(SUM(fiber), 0) as total_fiber, " +
           "COALESCE(SUM(sugar), 0) as total_sugar " +
           "FROM food_diary_entries " +
           "WHERE user_id = :userId AND DATE(logged_at) = DATE(:date)", nativeQuery = true)
    Map<String, Object> calculateDailyTotals(@Param("userId") Long userId,
                                             @Param("date") LocalDateTime date);
    
    @Query(value = "SELECT meal_type, " +
           "COALESCE(SUM(calories), 0) as total_calories, " +
           "COALESCE(SUM(protein), 0) as total_protein, " +
           "COALESCE(SUM(carbs), 0) as total_carbs, " +
           "COALESCE(SUM(fats), 0) as total_fats " +
           "FROM food_diary_entries " +
           "WHERE user_id = :userId AND DATE(logged_at) = DATE(:date) " +
           "GROUP BY meal_type", nativeQuery = true)
    List<Map<String, Object>> getEntriesGroupedByMealType(@Param("userId") Long userId,
                                                          @Param("date") LocalDateTime date);
    
    @Query("SELECT fde FROM FoodDiaryEntry fde WHERE fde.user.id = :userId " +
           "ORDER BY fde.loggedAt DESC")
    Page<FoodDiaryEntry> findByUserIdOrderByLoggedAtDesc(@Param("userId") Long userId,
                                                         Pageable pageable);
    
    @Query(value = "SELECT * FROM food_diary_entries " +
           "WHERE user_id = :userId AND meal_type = :mealType AND DATE(logged_at) = DATE(:date)",
           nativeQuery = true)
    List<FoodDiaryEntry> findByUserIdAndMealTypeAndDate(@Param("userId") Long userId,
                                                        @Param("mealType") String mealType,
                                                        @Param("date") LocalDateTime date);
}
