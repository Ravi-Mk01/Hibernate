package com.Library_Member_Management_System;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Members {
    @Id
	private int memberId;
	private String name;
	private String email;
	private String phoneNumber;
	private String memberShipType;
	private String JoinDate;
	public int getMemberId() {
		return memberId;
	}
	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getMemberShipType() {
		return memberShipType;
	}
	public void setMemberShipType(String memberShipType) {
		this.memberShipType = memberShipType;
	}
	public String getJoinDate() {
		return JoinDate;
	}
	public void setJoinDate(String joinDate) {
		JoinDate = joinDate;
	}
	public Members() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Members(int memberId, String name, String email, String phoneNumber, String memberShipType,
			String joinDate) {
		super();
		this.memberId = memberId;
		this.name = name;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.memberShipType = memberShipType;
		JoinDate = joinDate;
	}
	@Override
	public String toString() {
		return "Members [memberId=" + memberId + ", name=" + name + ", email=" + email + ", phoneNumber=" + phoneNumber
				+ ", memberShipType=" + memberShipType + ", JoinDate=" + JoinDate + "]";
	}
	
	
}
