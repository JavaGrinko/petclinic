package com.example.demo.controller;

import com.example.demo.model.Pet;
import com.example.demo.repository.OwnerRepository;
import com.example.demo.repository.PetRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/pets")
public class PetController {

	private final PetRepository petRepository;
	private final OwnerRepository ownerRepository;

	public PetController(PetRepository petRepository, OwnerRepository ownerRepository) {
		this.petRepository = petRepository;
		this.ownerRepository = ownerRepository;
	}

	@GetMapping
	public String list(Model model) {
		model.addAttribute("pets", petRepository.findAll());
		return "pets/list";
	}

	@GetMapping("/new")
	public String formNew(Model model) {
		model.addAttribute("pet", new Pet());
		model.addAttribute("owners", ownerRepository.findAll());
		return "pets/form";
	}

	@GetMapping("/{id}/edit")
	public String formEdit(@PathVariable Long id, Model model) {
		Pet pet = petRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Питомец не найден: " + id));
		model.addAttribute("pet", pet);
		model.addAttribute("owners", ownerRepository.findAll());
		return "pets/form";
	}

	@PostMapping
	public String save(@ModelAttribute Pet pet, @RequestParam Long ownerId, RedirectAttributes redirectAttributes) {
		pet.setOwner(ownerRepository.findById(ownerId)
				.orElseThrow(() -> new IllegalArgumentException("Владелец не найден: " + ownerId)));
		petRepository.save(pet);
		redirectAttributes.addFlashAttribute("message", "Питомец сохранён.");
		return "redirect:/pets";
	}

	@PostMapping("/{id}/delete")
	public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		petRepository.deleteById(id);
		redirectAttributes.addFlashAttribute("message", "Питомец удалён.");
		return "redirect:/pets";
	}
}
