package com.example.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.demo.service.UserService;
@Controller
@RequestMapping("/users")
public class UserController {
	private final UserService service;
	public UserController(UserService service) {
		this.service = service;
	}
	@GetMapping
	public String list(Model model) {
		model.addAttribute("users", service.findAll());
		return "users/list";
	}
	@PostMapping
	public String create(@RequestParam String nom, @RequestParam String email,
			RedirectAttributes ra) {
		try {
			service.create(nom, email);
		} catch (IllegalArgumentException e) {
			ra.addFlashAttribute("erreur", e.getMessage());
		}
		return "redirect:/users";
	}
	@PostMapping("/{id}/delete")
	public String delete(@PathVariable Long id) {
		service.delete(id);
		return "redirect:/users";
	}
}
