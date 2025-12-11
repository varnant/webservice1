package com.comet.test;

public class Career {
	
	private String careerName;
	private String Technology;
	private String type;
	public Career(String careerName, String technology, String type) {
		super();
		this.careerName = careerName;
		this.Technology = technology;
		this.type = type;
	}

	public Career() {
		
	}
	
	public String getCareerName() {
		return careerName;
	}
	public void setCareerName(String careerName) {
		this.careerName = careerName;
	}
	public String getTechnology() {
		return Technology;
	}
	public void setTechnology(String technology) {
		Technology = technology;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	

}
