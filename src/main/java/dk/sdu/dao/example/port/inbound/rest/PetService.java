package dk.sdu.dao.example.port.inbound.rest;

import dk.sdu.dao.example.domain.model.Pet;
import dk.sdu.dao.example.inbound.rest.dto.PetDTO;

public interface PetService {

	PetDTO getPetById(Long petId);

	PetDTO updatePet(Pet pet);

	PetDTO createPet(Pet pet);
}
