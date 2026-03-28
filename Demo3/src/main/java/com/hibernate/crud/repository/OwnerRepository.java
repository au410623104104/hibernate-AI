package com.hibernate.crud.repository;
import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.Owner;


import java.util.List;

public interface OwnerRepository {

    static void saveOwner(OwnerDTO ownerDTO) {

    }

    Owner findOwner(int ownerId) ;

    void updatePetDetails(int ownerId,String petName);

    void deleteOwner(int ownerId) ;

    List<Owner> findAllOwner();

    void saveOwner(Owner owner);

    List<Owner> findAllOwners();
}

