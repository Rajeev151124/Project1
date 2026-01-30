package com.cgsl.neura.bean;

/**
 * MasterMedicalDisciplineTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMedicalDisciplineTbl implements java.io.Serializable {

	// Fields

	private Integer medicalDisciplineId;
	private String medicalDisciplineDesc;
	private Double amount;
	

	// Constructors

	

	/** default constructor */
	
	public MasterMedicalDisciplineTbl() {
	}

	
	// Property accessors

	public Double getAmount() {
		return amount;
	}


	public void setAmount(Double amount) {
		this.amount = amount;
	}


	public Integer getMedicalDisciplineId() {
		return this.medicalDisciplineId;
	}

	public void setMedicalDisciplineId(Integer medicalDisciplineId) {
		this.medicalDisciplineId = medicalDisciplineId;
	}


	public String getMedicalDisciplineDesc() {
		return medicalDisciplineDesc;
	}


	public void setMedicalDisciplineDesc(String medicalDisciplineDesc) {
		this.medicalDisciplineDesc = medicalDisciplineDesc;
	}

	

}