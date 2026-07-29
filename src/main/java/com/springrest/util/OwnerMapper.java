package com.springrest.util;

import com.springrest.dto.DomesticPetDTO;
import com.springrest.dto.OwnerDTO;
import com.springrest.dto.PetDTO;
import com.springrest.dto.WildPetDTO;
import com.springrest.entity.DomesticPet;
import com.springrest.entity.Owner;
import com.springrest.entity.Pet;
import com.springrest.entity.WildPet;
import com.springrest.exception.InternalServiceException;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OwnerMapper {
    @Mapping(source = "petDTO",target = "pet")
    Owner toOwner(OwnerDTO ownerDTO);
    default Pet topet(PetDTO petDTO){
        return switch (petDTO){
            case DomesticPetDTO domesticPetDTO->domesticPetDTOToPet(domesticPetDTO);
            case WildPetDTO wildPetDTO->wildPetDTOToPet(wildPetDTO);
            default ->throw new InternalServiceException("Unknown pet type");
        };
    }
    @Mapping(target = "owner",ignore = true)
    DomesticPet domesticPetDTOToPet(DomesticPetDTO domesticPetDTO);
    @Mapping(target = "owner",ignore = true)
    WildPet wildPetDTOToPet(WildPetDTO wildPetDTO);



    @Mapping(source = "pet",target = "petDTO")
    OwnerDTO toDTO(Owner owner);
    default PetDTO topet(Pet pet){
        return switch (pet){
            case DomesticPet domesticPet->domesticPetToDomesticPetDTO(domesticPet);
            case WildPet wildPet->wildPetToWildPetDTO(wildPet);
            default ->throw new InternalServiceException("Unknown pet type");
        };
    }
    @Mapping(target = "ownerDTO",ignore = true)
    DomesticPetDTO domesticPetToDomesticPetDTO(DomesticPet domesticPet);
    @Mapping(target = "ownerDTO",ignore = true)
    WildPetDTO wildPetToWildPetDTO(WildPet wildPet);



}
