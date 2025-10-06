package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class student {
	@GeneratedValue(strategy = GenerationType.IDENTITY)
     @Id
	private Long sid;
     
	private String name;
	private String addr;
	private Long phone;
	public Long getSid() {
		return sid;
	}
	public void setSid(Long sid) {
		this.sid = sid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddr() {
		return addr;
	}
	public void setAddr(String addr) {
		this.addr = addr;
	}
	public Long getPhone() {
		return phone;
	}
	public void setPhone(Long phone) {
		this.phone = phone;
	}

	public void display() {
		System.out.println(" Student Id         =   "+sid);
		System.out.println(" Student Name       =   "+name);
		System.out.println(" Student Address    =   "+addr);
		System.out.println(" Student Phone      =   "+phone);
	}
	@Override
	public String toString() {
		return "student [sid=" + sid + ", name=" + name + ", addr=" + addr + ", phone=" + phone + "]";
	}
	
	
	
}
