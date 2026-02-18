package com.example.demo.controller;

import com.example.demo.model.Visit;
import com.example.demo.repository.PetRepository;
import com.example.demo.repository.VisitRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/visits")
public class VisitController {

	private final VisitRepository visitRepository;
	private final PetRepository petRepository;

	public VisitController(VisitRepository visitRepository, PetRepository petRepository) {
		this.visitRepository = visitRepository;
		this.petRepository = petRepository;
	}

	@GetMapping
	public String list(Model model) {
		model.addAttribute("visits", visitRepository.findAll());
		return "visits/list";
	}

	@GetMapping("/new")
	public String formNew(Model model) {
		model.addAttribute("visit", new Visit());
		model.addAttribute("pets", petRepository.findAll());
		return "visits/form";
	}

	@GetMapping("/{id}/edit")
	public String formEdit(@PathVariable Long id, Model model) {
		Visit visit = visitRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Визит не найден: " + id));
		model.addAttribute("visit", visit);
		model.addAttribute("pets", petRepository.findAll());
		return "visits/form";
	}

	@PostMapping
	public String save(@ModelAttribute Visit visit, @RequestParam Long petId, RedirectAttributes redirectAttributes) {
		visit.setPet(petRepository.findById(petId)
				.orElseThrow(() -> new IllegalArgumentException("Питомец не найден: " + petId)));
		visitRepository.save(visit);
		redirectAttributes.addFlashAttribute("message", "Визит сохранён.");
		return "redirect:/visits";
	}

	@PostMapping("/{id}/delete")
	public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		visitRepository.deleteById(id);
		redirectAttributes.addFlashAttribute("message", "Визит удалён.");
		return "redirect:/visits";
	}
}
