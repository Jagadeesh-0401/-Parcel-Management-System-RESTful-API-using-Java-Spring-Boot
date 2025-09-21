package com.alpha.BlueLoglogistics.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

@Entity
public class Carrier {

	@Positive
	@NotNull
	@Id
	private int id;
	@NotNull
	private String name;
	@NotNull
	@Email
	private String mail;
	@Digits(integer = 10,fraction = 0)
	@Min(value = 1000000000)
	@NotNull
	private long contact;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public long getContact() {
		return contact;
	}
	public void setContact(long contact) {
		this.contact = contact;
	}
	public Carrier(int id, String name, String mail, long contact) {
		super();
		this.id=id;
		this.name = name;
		this.mail = mail;
		this.contact = contact;
	}
	public Carrier() {
		super();
	}
	@Override
	public String toString() {
		return "Carrier [id=" + id + ", name=" + name + ", mail=" + mail + ", contact=" + contact + "]";
	}
	
	
	
}
