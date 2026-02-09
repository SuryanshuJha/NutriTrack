package com.nutritrack.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "food_diary_entries", indexes = {
    @Index(name = "idx_user_id", columnList = "user_id"),
    @Index(name = "idx_logged_at", columnList = "logged_at"),
    @Index(name = "idx_user_logged_at", columnList = "user_id, logged_at")
})
public class FoodDiaryEntry {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(name = "food_name", nullable = false)
    private String foodName;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "meal_type", nullable = false)
    private MealType mealType;
    
    @Column(name = "portion_size", nullable = false)
    private Double portionSize;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Unit unit;
    
    private Double calories;
    
    private Double protein;
    
    private Double carbs;
    
    private Double fats;
    
    private Double fiber;
    
    private Double sugar;
    
    @Column(name = "logged_at", nullable = false)
    private LocalDateTime loggedAt;
    
    @Column(name = "image_url")
    private String imageUrl;
    
    @Column(name = "recognition_confidence")
    private Double recognitionConfidence;
    
    @Column(name = "is_photo_recognized")
    private Boolean isPhotoRecognized;
    
    public enum MealType {
        BREAKFAST, LUNCH, DINNER, SNACK
    }
    
    public enum Unit {
        GRAMS("g"),
        KILOGRAMS("kg"),
        CUPS("cups"),
        TABLESPOONS("tbsp"),
        TEASPOONS("tsp"),
        OUNCES("oz"),
        POUNDS("lb"),
        MILLILITERS("ml"),
        LITERS("l"),
        PIECES("pieces"),
        SLICES("slices");
        
        private final String abbreviation;
        
        Unit(String abbreviation) {
            this.abbreviation = abbreviation;
        }
        
        public String getAbbreviation() {
            return abbreviation;
        }
    }
}
