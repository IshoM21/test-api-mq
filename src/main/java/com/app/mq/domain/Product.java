package com.app.mq.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sku;

    @Column(nullable=false, length=180)
    private String nombre;

    @Column(nullable=false, precision=14, scale=2)
    private BigDecimal precioUnit;

    private String unidad; // pza, kg, hr

    @Column(nullable=false) @Builder.Default
    private Instant createdAt = Instant.now();

    @Column(nullable=false) @Builder.Default
    private Instant updatedAt = Instant.now();

    @PreUpdate void onUpdate(){ this.updatedAt = Instant.now(); }

}
