package dk.sdu.dao.example.port.outbound.persistent;

import dk.sdu.dao.example.domain.model.Pet;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PetRepository extends JpaRepository<Pet, Long> {

	Pet findById(long id);
	Void save(Pet pet);


}
