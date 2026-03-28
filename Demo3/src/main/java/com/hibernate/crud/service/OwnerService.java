package com.hibernate.crud.service;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.exception.DuplicateOwnerException;
import com.hibernate.crud.exception.OwnerNotFoundException;

import java.util.List;


public interface OwnerService {
    void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerException;

    OwnerDTO findOwner(int OwnerID) throws DuplicateOwnerException;

    void updatePetDetails(int ownerID,String petName);

    void deleteOwner(int ownerID) throws OwnerNotFoundException;

    List<OwnerDTO> findAllOwners();
}