package com.cgsl.neura.bean;

/**
 * MasterMuscleRelaxantTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMuscleRelaxantTbl implements java.io.Serializable {

	// Fields

	private Integer muscleRelaxantId;
	private String muscleRelaxantDesc;

	// Constructors

	/** default constructor */
	public MasterMuscleRelaxantTbl() {
	}

	/** full constructor */
	public MasterMuscleRelaxantTbl(String muscleRelaxantDesc) {
		this.muscleRelaxantDesc = muscleRelaxantDesc;
	}

	// Property accessors

	public Integer getMuscleRelaxantId() {
		return this.muscleRelaxantId;
	}

	public void setMuscleRelaxantId(Integer muscleRelaxantId) {
		this.muscleRelaxantId = muscleRelaxantId;
	}

	public String getMuscleRelaxantDesc() {
		return this.muscleRelaxantDesc;
	}

	public void setMuscleRelaxantDesc(String muscleRelaxantDesc) {
		this.muscleRelaxantDesc = muscleRelaxantDesc;
	}

}