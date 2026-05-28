package controller;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class MyFamily {
	
	@Column
	private String mf_name;
	@Id
	private int mf_age;
	public String getMf_name() {
		return mf_name;
	}
	public void setMf_name(String mf_name) {
		this.mf_name = mf_name;
	}
	public int getMf_age() {
		return mf_age;
	}
	public void setMf_age(int mf_age) {
		this.mf_age = mf_age;
	}
	
	List<Members> l1=new ArrayList<Members>();
	public List<Members> getL1() {
		return l1;
	}
	public void setL1(List<Members> l1) {
		this.l1 = l1;
	}
	
	

}
