package com.cgsl.neura.bean;

/**
 * MasterPostProcedureComplicationsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPostProcedureComplicationsTbl implements
		java.io.Serializable {

	// Fields

	private Integer complicationId;
	private String complicationDesc;

	// Constructors

	/** default constructor */
	public MasterPostProcedureComplicationsTbl() {
	}

	/** full constructor */
	public MasterPostProcedureComplicationsTbl(String complicationDesc) {
		this.complicationDesc = complicationDesc;
	}

	// Property accessors

	public Integer getComplicationId() {
		return this.complicationId;
	}

	public void setComplicationId(Integer complicationId) {
		this.complicationId = complicationId;
	}

	public String getComplicationDesc() {
		return this.complicationDesc;
	}

	public void setComplicationDesc(String complicationDesc) {
		this.complicationDesc = complicationDesc;
	}

}