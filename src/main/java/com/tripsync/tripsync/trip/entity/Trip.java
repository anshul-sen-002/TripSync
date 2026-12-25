package com.tripsync.tripsync.trip.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.tripsync.tripsync.common.entity.BaseEntity;
import com.tripsync.tripsync.user.entity.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Getter 
@Setter 
@NoArgsConstructor 
@Table(name = "trips") 
public class Trip  extends BaseEntity{

    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150) 
    private String title;

    @Column(nullable = false, length = 150)
    private String destination;

    @Column( length = 1000)
    private String description;

    @Column(name = "start_date", nullable = false) 
    private LocalDateTime startDate;

     @Column(name = "end_date", nullable = false) 
    private LocalDateTime endDate;

    @Column(precision = 12, scale = 2) 
    private BigDecimal budget;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)  
    private TripStatus status = TripStatus.PLANNED;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false)  
    private User owner;


}
