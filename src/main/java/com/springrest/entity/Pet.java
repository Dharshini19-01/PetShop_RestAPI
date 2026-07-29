package com.springrest.entity;

import com.springrest.enums.Gender;
import com.springrest.enums.PetType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Inheritance(strategy = InheritanceType.JOINED)
@Entity
@Table(name = "pet_table")
public class Pet extends Base{

    @Column(nullable = false)
    private String name;
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private PetType type;
    @OneToOne(mappedBy = "pet")
    private Owner owner;


}