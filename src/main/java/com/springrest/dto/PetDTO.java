package com.springrest.dto;



import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonSubTypes.Type;
import com.springrest.enums.Gender;
import com.springrest.enums.PetType;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@JsonTypeInfo(use= JsonTypeInfo.Id.NAME,include = JsonTypeInfo.As.PROPERTY,property = "category")
@JsonSubTypes({
        @Type(value=DomesticPetDTO.class, name="Domestic"),
        @Type(value=WildPetDTO.class, name="wild")
})
@Getter
@Setter
@ToString
public class PetDTO {
    private int id;
    private String name;
    private Gender gender;
    private PetType type;
    private OwnerDTO ownerDTO;


}