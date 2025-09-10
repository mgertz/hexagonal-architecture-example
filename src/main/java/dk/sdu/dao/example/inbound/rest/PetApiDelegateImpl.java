package dk.sdu.dao.example.inbound.rest;

import dk.sdu.dao.example.domain.model.Pet;
import dk.sdu.dao.example.inbound.rest.dto.PetDTO;
import dk.sdu.dao.example.port.inbound.rest.PetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PetApiDelegateImpl implements PetApiDelegate {

	private PetService petService;

	@Override
	public ResponseEntity<PetDTO> getPetById(Long petId) {
		PetDTO pet = this.petService.getPetById(petId);
		return ResponseEntity.ok(pet);
	}

	@Override
	public ResponseEntity<PetDTO> updatePet(PetDTO pet) {
		return PetApiDelegate.super.updatePet(pet);
	}
}
