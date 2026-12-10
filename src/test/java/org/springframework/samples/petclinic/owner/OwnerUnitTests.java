package org.springframework.samples.petclinic.owner;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class OwnerUnitTests {

	@Test
	void shouldFindPetAddedToOwner() {
		Owner owner = new Owner();
		Pet pet = new Pet();
		pet.setName("Rex");
		owner.addPet(pet);

		assertThat(owner.getPet("Rex")).isNotNull();
		assertThat(owner.getPet("Inconnu")).isNull();
	}

}
