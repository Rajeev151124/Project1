package com.cgsl.neura.bean;

/**
 * MasterInhalationAgentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterInhalationAgentTbl implements java.io.Serializable {

	// Fields

	private Integer inhalationAgentId;
	private MasterAnesthesiaTypeTbl masterAnesthesiaTypeTbl;
	private String inhalationAgentDesc;

	// Constructors

	/** default constructor */
	public MasterInhalationAgentTbl() {
	}

	/** full constructor */
	public MasterInhalationAgentTbl(
			MasterAnesthesiaTypeTbl masterAnesthesiaTypeTbl,
			String inhalationAgentDesc) {
		this.masterAnesthesiaTypeTbl = masterAnesthesiaTypeTbl;
		this.inhalationAgentDesc = inhalationAgentDesc;
	}

	// Property accessors

	public Integer getInhalationAgentId() {
		return this.inhalationAgentId;
	}

	public void setInhalationAgentId(Integer inhalationAgentId) {
		this.inhalationAgentId = inhalationAgentId;
	}

	public MasterAnesthesiaTypeTbl getMasterAnesthesiaTypeTbl() {
		return this.masterAnesthesiaTypeTbl;
	}

	public void setMasterAnesthesiaTypeTbl(
			MasterAnesthesiaTypeTbl masterAnesthesiaTypeTbl) {
		this.masterAnesthesiaTypeTbl = masterAnesthesiaTypeTbl;
	}

	public String getInhalationAgentDesc() {
		return this.inhalationAgentDesc;
	}

	public void setInhalationAgentDesc(String inhalationAgentDesc) {
		this.inhalationAgentDesc = inhalationAgentDesc;
	}

}