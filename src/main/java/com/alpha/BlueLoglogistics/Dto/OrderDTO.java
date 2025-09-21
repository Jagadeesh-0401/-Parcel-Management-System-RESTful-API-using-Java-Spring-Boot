package com.alpha.BlueLoglogistics.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class OrderDTO {
	@NotNull
	@Positive
	private int id;
	@NotNull
	private String orderdate;
	@Positive
	@NotNull
	private int cargoid;
	@NotNull
	private String cargoname;
	@NotNull
	private String cargodescription;
	@Positive
	@NotNull
	private int cargoweight;
	@Positive
	@NotNull
	private int cargocount;
	@NotNull
	private int loadingaddid;
	@NotNull
	private int unloadingaddid;
	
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
	public int getCargoid() {
		return cargoid;
	}
	public void setCargoid(int cargoid) {
		this.cargoid = cargoid;
	}
	public String getCargoname() {
		return cargoname;
	}
	public void setCargoname(String cargoname) {
		this.cargoname = cargoname;
	}
	public String getCargodescription() {
		return cargodescription;
	}
	public void setCargodescription(String cargodescription) {
		this.cargodescription = cargodescription;
	}
	public int getCargoweight() {
		return cargoweight;
	}
	public void setCargoweight(int cragoweight) {
		this.cargoweight = cragoweight;
	}
	public int getCargocount() {
		return cargocount;
	}
	public void setCargocount(int cargocount) {
		this.cargocount = cargocount;
	}
	public int getLoadingaddid() {
		return loadingaddid;
	}
	public void setLoadingaddid(int loadingaddid) {
		this.loadingaddid = loadingaddid;
	}
	public int getUnloadingaddid() {
		return unloadingaddid;
	}
	public void setUnloadingaddid(int unloadingaddid) {
		this.unloadingaddid = unloadingaddid;
	}
	
	
}
