package com.tripsync.tripsync.user.entity;

import com.tripsync.tripsync.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@Entity 
@Table( name = "users_table" , uniqueConstraints = {
    @UniqueConstraint( name = "uk_users_email" , columnNames = "email") 
}) 
public class User  extends  BaseEntity{

    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long Id;

    @Column (nullable = false, length = 100)
    private String fullName;

    @Column (nullable = false, length = 150)
    private String email;

    @Column(nullable = false, length = 100, name = "password_hash")
    private String passwordHash;

    @Enumerated(EnumType.STRING) 
    @Column(nullable = false, length = 20) 
    private Role role = Role.USER;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20) 
    private AccountStatus accountStatus = AccountStatus.ACTIVE;

}
