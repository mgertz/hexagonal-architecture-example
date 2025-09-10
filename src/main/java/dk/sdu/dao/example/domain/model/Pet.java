package dk.sdu.dao.example.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "pets")
@Getter
@Setter
public class Pet {

	@Id
	@Column(name = "pet_id")
	@GeneratedValue
	private Long id;

	private String name;


}
