package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterOtProcedureFeesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterOtProcedureFeesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer otProcedureFeesId;
	private Double firstProcPer;
	private Double secondProcPer;
	private Double thirdProcPer;

	// Constructors

	/** default constructor */
	public MasterOtProcedureFeesTbl() {
	}

	/** full constructor */
	public MasterOtProcedureFeesTbl(Double firstProcPer, Double secondProcPer,
			Double thirdProcPer) {
		this.firstProcPer = firstProcPer;
		this.secondProcPer = secondProcPer;
		this.thirdProcPer = thirdProcPer;
	}

	// Property accessors

	public Integer getOtProcedureFeesId() {
		return this.otProcedureFeesId;
	}

	public void setOtProcedureFeesId(Integer otProcedureFeesId) {
		this.otProcedureFeesId = otProcedureFeesId;
	}

	public Double getFirstProcPer() {
		return this.firstProcPer;
	}

	public void setFirstProcPer(Double firstProcPer) {
		this.firstProcPer = firstProcPer;
	}

	public Double getSecondProcPer() {
		return this.secondProcPer;
	}

	public void setSecondProcPer(Double secondProcPer) {
		this.secondProcPer = secondProcPer;
	}

	public Double getThirdProcPer() {
		return this.thirdProcPer;
	}

	public void setThirdProcPer(Double thirdProcPer) {
		this.thirdProcPer = thirdProcPer;
	}

}