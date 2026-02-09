package com.nutritrack.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "meal_plan_days", indexes = {
    @Index(name = "idx_meal_plan_id", columnList = "meal_plan_id")
})
public class MealPlanDay {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "meal_plan_id", nullable = false)
    private MealPlan mealPlan;
    
    @Column(name = "day_number", nullable = false)
    private Integer dayNumber;
    
    @Column(nullable = false)
    private LocalDate date;
    
    @Column(name = "total_calories")
    private Double totalCalories;
    
    @Column(name = "total_protein")
    private Double totalProtein;
    
    @Column(name = "total_carbs")
    private Double totalCarbs;
    
    @Column(name = "total_fats")
    private Double totalFats;
    
    @OneToMany(mappedBy = "mealPlanDay", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Meal> meals;
    
    @PrePersist
    @PreUpdate
    private void calculateNutrition() {
        if (meals != null && !meals.isEmpty()) {
            totalCalories = meals.stream()
                    .mapToDouble(meal -> meal.getCalories() != null ? meal.getCalories() : 0.0)
                    .sum();
            totalProtein = meals.stream()
                    .mapToDouble(meal -> meal.getProtein() != null ? meal.getProtein() : 0.0)
                    .sum();
            totalCarbs = meals.stream()
                    .mapToDouble(meal -> meal.getCarbs() != null ? meal.getCarbs() : 0.0)
                    .sum();
            totalFats = meals.stream()
                    .mapToDouble(meal -> meal.getFats() != null ? meal.getFats() : 0.0)
                    .sum();
        }
    }
}
