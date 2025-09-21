package com.alpha.BlueLoglogistics.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
public class Cargo {

	@Id
	@Positive
	private int id;
	@NotNull(message="Name is not blank")
	private String name;
	@NotNull(message="Description is Required")
	private String description;
	@Positive
	@NotNull(message="Weight is Required")
	private int weight;
	@Positive
	@NotNull(message="Count is required")
	private int count;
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
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getWeight() {
		return weight;
	}
	public void setWeight(int weight) {
		this.weight = weight;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	public Cargo(int id, String name, String description, int weight, int count) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.weight = weight;
		this.count = count;
	}
	public Cargo() {
		super();
	}
	@Override
	public String toString() {
		return "Cargo [id=" + id + ", name=" + name + ", description=" + description + ", weight=" + weight + ", count="
				+ count + "]";
	}
	
	
}
