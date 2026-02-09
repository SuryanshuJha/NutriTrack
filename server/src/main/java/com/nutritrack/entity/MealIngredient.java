package com.nutritrack.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "meal_ingredients")
public class MealIngredient {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "meal_id", nullable = false)
    private Meal meal;
    
    @Column(name = "ingredient_name", nullable = false)
    private String ingredientName;
    
    @Column(nullable = false)
    private Double quantity;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Unit unit;
    
    private Double calories;
    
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
