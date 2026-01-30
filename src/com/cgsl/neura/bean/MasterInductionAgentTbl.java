package com.cgsl.neura.bean;

/**
 * MasterInductionAgentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterInductionAgentTbl implements java.io.Serializable {

	// Fields

	private Integer inductionAgentId;
	private String inductionAgentDesc;
	private Integer ettSizeId;

	// Constructors

	/** default constructor */
	public MasterInductionAgentTbl() {
	}

	/** full constructor */
	public MasterInductionAgentTbl(String inductionAgentDesc, Integer ettSizeId) {
		this.inductionAgentDesc = inductionAgentDesc;
		this.ettSizeId = ettSizeId;
	}

	// Property accessors

	public Integer getInductionAgentId() {
		return this.inductionAgentId;
	}

	public void setInductionAgentId(Integer inductionAgentId) {
		this.inductionAgentId = inductionAgentId;
	}

	public String getInductionAgentDesc() {
		return this.inductionAgentDesc;
	}

	public void setInductionAgentDesc(String inductionAgentDesc) {
		this.inductionAgentDesc = inductionAgentDesc;
	}

	public Integer getEttSizeId() {
		return this.ettSizeId;
	}

	public void setEttSizeId(Integer ettSizeId) {
		this.ettSizeId = ettSizeId;
	}

}