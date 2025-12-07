package com.training.userservice.model;

public class User {

	private Integer uid;
	private String uname;
	private String address;
	
	public User() {
		// TODO Auto-generated constructor stub
	}

	public User(Integer uid, String uname, String address) {

		this.uid = uid;
		this.uname = uname;
		this.address = address;
	}

	public Integer getUid() {
		return uid;
	}

	public void setUid(Integer uid) {
		this.uid = uid;
	}

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "User [uid=" + uid + ", uname=" + uname + ", address=" + address + "]";
	}

}
