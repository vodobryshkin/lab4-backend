package com.vdska.lab4backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Сущность "Попадание на координатную плоскость"
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "hits")
public class Hit {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "x")
    private BigDecimal x;

    @Column(name = "y")
    private BigDecimal y;

    @Column(name = "r")
    private BigDecimal r;

    @Column(name = "status")
    private boolean status;

    @Column(name = "date_of_creation")
    private LocalDateTime dateTime;
}
