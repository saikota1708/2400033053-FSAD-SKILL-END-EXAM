package com.klef.fsad.exam;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Transport 
{
	@Id
	private int id;
	@Column(nullable = false , length = 50)
	private String name;
	@Column(nullable = false , length = 50)
	private String date;
	@Column(nullable = false)
	private boolean status;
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
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "Transport [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status + "]";
	}
}
