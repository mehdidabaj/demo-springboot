/**
* Utilisateur de l'application : un nom et un email unique.
*/
package com.example.demo.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "users") // "user" est un mot réservé en SQL
public class User 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false)
	private String nom;
	@Column(nullable = false, unique = true)
	private String email;
	public User() { }
	public User(String nom, String email) 
	{
		this.nom = nom;
		this.email = email;
	}
	public Long getId() { return id; }
	public String getNom() { return nom; }
	public void setNom(String nom) { this.nom = nom; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	@Override
	 public String toString() {
	 return "User{id=" + id + ", nom='" + nom + "', email='" + email + "'}";
	 }

}

