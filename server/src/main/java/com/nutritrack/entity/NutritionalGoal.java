package com.nutritrack.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "nutritional_goals", indexes = {
    @Index(name = "idx_nutritional_goal_user_id", columnList = "user_id")
})
public class NutritionalGoal {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "goal_type", nullable = false)
    private GoalType goalType;
    
    @Column(name = "target_value", nullable = false)
    private Double targetValue;
    
    @Column(name = "current_value")
    private Double currentValue;
    
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;
    
    @Column(name = "target_date", nullable = false)
    private LocalDate targetDate;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GoalStatus status;
    
    @Transient
    public Double getProgressPercentage() {
        if (targetValue == null || targetValue == 0 || currentValue == null) {
            return 0.0;
        }
        double progress = (currentValue / targetValue) * 100;
        return Math.min(progress, 100.0); // Cap at 100%
    }
    
    public enum GoalType {
        WEIGHT_LOSS,
        WEIGHT_GAIN,
        MUSCLE_GAIN,
        FAT_LOSS,
        CALORIE_DEFICIT,
        CALORIE_SURPLUS,
        PROTEIN_TARGET,
        CARB_TARGET,
        FAT_TARGET,
        CUSTOM
    }
    
    public enum GoalStatus {
        ACTIVE, COMPLETED, PAUSED, CANCELLED
    }
}
