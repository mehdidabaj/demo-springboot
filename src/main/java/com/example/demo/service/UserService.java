package com.example.demo.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
@Service
public class UserService
{
	private final UserRepository repo;
	public UserService(UserRepository repo) 
	{
		this.repo = repo;
	}
	public List<User> findAll() 
	{
		return repo.findAll();
	}
	public User create(String nom, String email) 
	{
		if (email == null || !email.contains("@")) {
			throw new IllegalArgumentException("Email invalide : " + email);
		}
		if (repo.existsByEmail(email)) 
		{
			throw new IllegalArgumentException("Email déjà utilisé : " + email);
		}
		return repo.save(new User(nom, email));
	}
	public void delete(Long id) {
		repo.deleteById(id);
	}
}