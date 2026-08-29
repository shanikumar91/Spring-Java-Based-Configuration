package com.spring.model;

public class Address  {
	private String city;
	private String state;
	
	public Address() {
		System.out.println("address default constructor");
	}
	public Address(String city, String state) {
		this.city = city;
		this.state = state;
		System.out.println("address parameter constructor");
	}
	public void setCity(String city) {
		this.city = city;
		System.out.println("address set city");
	}
	public String getCity() {
		return city;
	}
	public void setState(String state) {
		this.state = state;
		System.out.println("address set state");
	}
	public String getState() {
		return state;
	}
	public String toString() {
		return "Address [ city = "+city+" , state ="+state+" ]";
	}
	
}
