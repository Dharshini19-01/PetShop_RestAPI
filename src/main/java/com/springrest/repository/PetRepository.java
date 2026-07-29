package com.springrest.repository;

import com.springrest.entity.Owner;
import com.springrest.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetRepository extends JpaRepository<Pet,Integer> {
}
