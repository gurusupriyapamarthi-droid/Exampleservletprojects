package com.supriya.project1;

public class Student {
	String ename;
	int eid;
	Address address;
	
	Student (){
		System.out.println("Student constructor called");
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}
	

	public void show() {
		System.out.println("Student id   "+eid);
		System.out.println("Student name   "+ename);
		address.show();
		
	}

	

	

}
