package com.springrest.service;

import com.springrest.dto.OwnerDTO;
import com.springrest.exception.OwnerNotFoundException;

import java.util.List;

public interface OwnerService {
    Integer save(OwnerDTO ownerDTO);
    OwnerDTO find(Integer ownerId);
    void delete(Integer ownerId);
}
