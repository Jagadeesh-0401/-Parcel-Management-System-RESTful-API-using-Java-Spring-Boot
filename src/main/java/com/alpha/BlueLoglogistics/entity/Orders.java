package com.alpha.BlueLoglogistics.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

@Entity
public class Orders {
	@Id
	@Positive
	@NotNull
	private int id;
	@NotNull
	private String orderdate;
	@NotBlank
	private String status;
	@NotNull
	@Positive
	private int cost;

	@ManyToOne
	private Carrier carrier;

	@ManyToOne
	private Cargo cargo;

	@ManyToOne
	private Loading loading;

	@ManyToOne
	private UnLoading unloading;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getOrderdate() {
		return orderdate;
	}

	public void setOrderdate(String orderdate) {
		this.orderdate = orderdate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getCost() {
		return cost;
	}

	public void setCost(int cost) {
		this.cost = cost;
	}

	public Carrier getCarrier() {
		return carrier;
	}

	public void setCarrier(Carrier carrier) {
		this.carrier = carrier;
	}

	public Cargo getCargo() {
		return cargo;
	}

	public void setCargo(Cargo cargo) {
		this.cargo = cargo;
	}

	public Loading getLoading() {
		return loading;
	}

	public void setLoading(Loading loading) {
		this.loading = loading;
	}

	public UnLoading getUnloading() {
		return unloading;
	}

	public void setUnloading(UnLoading unloading) {
		this.unloading = unloading;
	}

	public Orders(int id, String orderdate, String status, int cost, Carrier carrier, Cargo cargo, Loading loading,
			UnLoading unloading) {
		super();
		this.id = id;
		this.orderdate = orderdate;
		this.status = status;
		this.cost = cost;
		this.carrier = carrier;
		this.cargo = cargo;
		this.loading = loading;
		this.unloading = unloading;
	}

	public Orders() {
		super();
	}

	@Override
	public String toString() {
		return "Orders [id=" + id + ", orderdate=" + orderdate + ", status=" + status + ", cost=" + cost + ", carrier="
				+ carrier + ", cargo=" + cargo + ", loading=" + loading + ", unloading=" + unloading + "]";
	}

}
