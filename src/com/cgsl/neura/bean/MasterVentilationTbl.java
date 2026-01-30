package com.cgsl.neura.bean;

/**
 * MasterVentilationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterVentilationTbl implements java.io.Serializable {

	// Fields

	private Integer ventilationId;
	private String ventilationDesc;

	// Constructors

	/** default constructor */
	public MasterVentilationTbl() {
	}

	/** full constructor */
	public MasterVentilationTbl(String ventilationDesc) {
		this.ventilationDesc = ventilationDesc;
	}

	// Property accessors

	public Integer getVentilationId() {
		return this.ventilationId;
	}

	public void setVentilationId(Integer ventilationId) {
		this.ventilationId = ventilationId;
	}

	public String getVentilationDesc() {
		return this.ventilationDesc;
	}

	public void setVentilationDesc(String ventilationDesc) {
		this.ventilationDesc = ventilationDesc;
	}

}