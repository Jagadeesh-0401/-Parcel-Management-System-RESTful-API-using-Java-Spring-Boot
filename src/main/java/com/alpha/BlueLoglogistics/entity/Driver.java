package com.alpha.BlueLoglogistics.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

@Entity
public class Driver {
	@Id
	@Positive
	@NotNull
	private int id;
	@NotNull
	private String name;
    @NotNull(message = "Phone is required")
    @Digits(integer = 10,fraction = 0)
	@Min(value = 1000000000)
	private long contact;
	@OneToOne
	private Truck truck;
	@OneToOne
	private Carrier carrier;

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

	public long getContact() {
		return contact;
	}

	public void setContact(long contact) {
		this.contact = contact;
	}

	public Truck getTruck() {
		return truck;
	}

	public void setTruck(Truck truck) {
		this.truck = truck;
	}

	public Carrier getCarrier() {
		return carrier;
	}

	public void setCarrier(Carrier carrier) {
		this.carrier = carrier;
	}

	public Driver(int id,String name, long contact, Truck truck, Carrier carrier) {
		super();
		this.id=id;
		this.name = name;
		this.contact = contact;
		this.truck = truck;
		this.carrier = carrier;
	}

	public Driver() {
		super();
	}

	@Override
	public String toString() {
		return "Driver [id=" + id + ", name=" + name + ", contact=" + contact + ", truck=" + truck + ", carrier="
				+ carrier + "]";
	}
	
	
}
