package com.example.kpritcurd.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table(name="college")
@Entity
public class College {
	
	@Id
	public long id;
	public String clgadmin;
	public String clgname;
	public String location;
	
	public long id() {
		return id;
	}
	public void id(long id) {
		this.id = id;
	}
	public long getid() {
		return id;
	}
	public void setid(long id) {
		this.id = id;
	}
	public String getclgadmin() {
		return clgadmin;
	}
	public void setclgadmin(String clgadmin) {
		this.clgadmin = clgadmin;
	}
	public String getclgname() {
		return clgname;
	}
	public void setclgname(String clgname) {
		this.clgname = clgname;
	}
	public String getlocation() {
		return location;
	}
	public void setlocation(String location) {
		this.location = location;
	}
	

}
