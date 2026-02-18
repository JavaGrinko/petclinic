package com.example.demo.data;

import com.example.demo.model.Owner;
import com.example.demo.model.Pet;
import com.example.demo.model.Visit;
import com.example.demo.repository.OwnerRepository;
import com.example.demo.repository.PetRepository;
import com.example.demo.repository.VisitRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataInitializer {

	@Bean
	public ApplicationRunner init(OwnerRepository ownerRepository,
								 PetRepository petRepository,
								 VisitRepository visitRepository) {
		return args -> {
			Owner ivanov = new Owner();
			ivanov.setFirstName("Иван");
			ivanov.setLastName("Иванов");
			ivanov.setAddress("ул. Ленина, 1");
			ivanov.setCity("Москва");
			ivanov.setTelephone("+7 (495) 123-45-67");
			ownerRepository.save(ivanov);

			Owner petrova = new Owner();
			petrova.setFirstName("Мария");
			petrova.setLastName("Петрова");
			petrova.setAddress("пр. Мира, 10");
			petrova.setCity("Москва");
			petrova.setTelephone("+7 (495) 765-43-21");
			ownerRepository.save(petrova);

			Pet murzik = new Pet();
			murzik.setName("Мурзик");
			murzik.setType("Кошка");
			murzik.setBirthDate(LocalDate.of(2020, 3, 15));
			murzik.setOwner(ivanov);
			petRepository.save(murzik);

			Pet sharik = new Pet();
			sharik.setName("Шарик");
			sharik.setType("Собака");
			sharik.setBirthDate(LocalDate.of(2019, 7, 20));
			sharik.setOwner(petrova);
			petRepository.save(sharik);

			Visit visit1 = new Visit();
			visit1.setDate(LocalDate.now().minusDays(5));
			visit1.setDescription("Ежегодный осмотр, прививки");
			visit1.setPet(murzik);
			visitRepository.save(visit1);
		};
	}
}
