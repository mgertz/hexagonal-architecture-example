package dk.sdu.dao.example.domain.service;

import dk.sdu.dao.example.domain.model.Pet;
import dk.sdu.dao.example.inbound.rest.dto.PetDTO;
import dk.sdu.dao.example.port.inbound.rest.PetService;
import dk.sdu.dao.example.port.outbound.persistent.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PetServiceImpl implements PetService {

	private PetRepository petRepository;

	@Override
	public PetDTO getPetById(Long petId) {

		Optional<Pet> pet = this.petRepository.findById(petId);
		PetDTO petDTO = new PetDTO();

		// Some mapper which converts a Pet to a PetDTO

		return petDTO;

	}

	@Override
	public PetDTO updatePet(Pet pet) {
		return null;
	}

	@Override
	public PetDTO createPet(Pet pet) {
		return null;
	}
}
