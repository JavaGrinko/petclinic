package com.example.demo.controller;

import com.example.demo.model.Owner;
import com.example.demo.repository.OwnerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/owners")
public class OwnerController {

	private final OwnerRepository ownerRepository;

	public OwnerController(OwnerRepository ownerRepository) {
		this.ownerRepository = ownerRepository;
	}

	@GetMapping
	public String list(Model model) {
		model.addAttribute("owners", ownerRepository.findAll());
		return "owners/list";
	}

	@GetMapping("/new")
	public String formNew(Model model) {
		model.addAttribute("owner", new Owner());
		return "owners/form";
	}

	@GetMapping("/{id}/edit")
	public String formEdit(@PathVariable Long id, Model model) {
		Owner owner = ownerRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Владелец не найден: " + id));
		model.addAttribute("owner", owner);
		return "owners/form";
	}

	@PostMapping
	public String save(@ModelAttribute Owner owner, RedirectAttributes redirectAttributes) {
		ownerRepository.save(owner);
		redirectAttributes.addFlashAttribute("message", "Владелец сохранён.");
		return "redirect:/owners";
	}

	@PostMapping("/{id}/delete")
	public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		ownerRepository.deleteById(id);
		redirectAttributes.addFlashAttribute("message", "Владелец удалён.");
		return "redirect:/owners";
	}
}
