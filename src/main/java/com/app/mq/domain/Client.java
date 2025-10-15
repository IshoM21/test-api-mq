package com.app.mq.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 180)
    private String name;
    private String phone;
    @Column(nullable = false, length = 80)
    private String email;
    @Column(length = 13)
    private String rfc;
    @Lob
    private String address;
    @Builder.Default
    private Boolean verified = false;

    @Column(nullable=false) @Builder.Default
    private Instant createdAt = Instant.now();

    @Column(nullable=false) @Builder.Default
    private Instant updatedAt = Instant.now();

    @PreUpdate void onUpdate(){ this.updatedAt = Instant.now(); }

}
