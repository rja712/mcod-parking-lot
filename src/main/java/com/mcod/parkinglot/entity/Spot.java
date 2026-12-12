package com.mcod.parkinglot.entity;

import com.mcod.parkinglot.model.enums.SpotDimension;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "spot")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Spot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String label;

    @Enumerated(EnumType.STRING)
    private SpotDimension dimension;

    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "floor_id")
    private Floor floor;

    private boolean active;
}
