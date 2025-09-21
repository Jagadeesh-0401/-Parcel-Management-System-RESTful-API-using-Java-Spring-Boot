package com.alpha.BlueLoglogistics.Dto;

import java.sql.Date;
import java.sql.Time;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class ToUpdateUnLoading {

	 @NotNull
	private String date;
	@NotNull
	private String time;
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	public ToUpdateUnLoading(String date, String time) {
		super();
		this.date = date;
		this.time = time;
	}
	public ToUpdateUnLoading() {
		super();
	}
	@Override
	public String toString() {
		return "ToUplaodingUnLoading [date=" + date + ", time=" + time + "]";
	}
	
	
	
}
