package com.springrest.service.Impl;

import com.springrest.dto.OwnerDTO;
import com.springrest.entity.Owner;
import com.springrest.exception.OwnerNotFoundException;
import com.springrest.repository.OwnerRepository;
import com.springrest.service.OwnerService;
import com.springrest.util.OwnerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@RequiredArgsConstructor
@Service
public class OwnerServiceImpl implements OwnerService {

    @Value("${owner.not.found")
    private String OWNER_NOT_FOUND;

    private final OwnerMapper ownerMapper;
    private final OwnerRepository ownerRepository;

    @Override
    public Integer save(OwnerDTO ownerDTO) {
         Owner owner=ownerMapper.toOwner(ownerDTO);
         ownerRepository.save(owner);
         return owner.getId();
    }

    @Override
    public OwnerDTO find(Integer ownerId) {
        Owner owner= ownerRepository.findById(ownerId).orElseThrow(()->new  OwnerNotFoundException(String.format(OWNER_NOT_FOUND,ownerId)));
        return ownerMapper.toDTO(owner);
    }

    @Override
    public void delete(Integer ownerId) {
       boolean exists=ownerRepository.existsById(ownerId);
       if(!exists){
           throw new OwnerNotFoundException(String.format(OWNER_NOT_FOUND,ownerId));
       }else{
           ownerRepository.deleteById(ownerId);
       }
    }
}

