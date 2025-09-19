package com.springcore.lang;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Demo {
	@Value("#{11+22}")
	private int x;
	@Value("#{5*2}")
	private int y;
	@Value("#{T(java.lang.Math).PI}")
	private double z;
	@Value("#{T(java.lang.Math).sqrt(25)}")
	private double p;
	@Value("#{new java.lang.String('Shubham is a genius')}")
	private String name;
	@Value("#{8>3}")
	private boolean isActive;
	public Demo() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Demo(int x, int y, double z, double p, String name, boolean isActive) {
		super();
		this.x = x;
		this.y = y;
		this.z = z;
		this.p = p;
		this.name = name;
		this.isActive = isActive;
	}
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	public double getZ() {
		return z;
	}
	public void setZ(double z) {
		this.z = z;
	}
	public double getP() {
		return p;
	}
	public void setP(double p) {
		this.p = p;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public boolean isActive() {
		return isActive;
	}
	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}
	@Override
	public String toString() {
		return "Demo [x=" + x + ", y=" + y + ", z=" + z + ", p=" + p + ", name=" + name + ", isActive=" + isActive
				+ "]";
	}
	

}
