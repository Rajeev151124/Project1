package com.cgsl.neura.bean;

/**
 * MasterAntisialogogueTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAntisialogogueTbl implements java.io.Serializable {

	// Fields

	private Integer antisialogogueId;
	private MasterAnesthesiaTypeTbl masterAnesthesiaTypeTbl;
	private String antisialogogueDesc;

	// Constructors

	/** default constructor */
	public MasterAntisialogogueTbl() {
	}

	/** full constructor */
	public MasterAntisialogogueTbl(
			MasterAnesthesiaTypeTbl masterAnesthesiaTypeTbl,
			String antisialogogueDesc) {
		this.masterAnesthesiaTypeTbl = masterAnesthesiaTypeTbl;
		this.antisialogogueDesc = antisialogogueDesc;
	}

	// Property accessors

	public Integer getAntisialogogueId() {
		return this.antisialogogueId;
	}

	public void setAntisialogogueId(Integer antisialogogueId) {
		this.antisialogogueId = antisialogogueId;
	}

	public MasterAnesthesiaTypeTbl getMasterAnesthesiaTypeTbl() {
		return this.masterAnesthesiaTypeTbl;
	}

	public void setMasterAnesthesiaTypeTbl(
			MasterAnesthesiaTypeTbl masterAnesthesiaTypeTbl) {
		this.masterAnesthesiaTypeTbl = masterAnesthesiaTypeTbl;
	}

	public String getAntisialogogueDesc() {
		return this.antisialogogueDesc;
	}

	public void setAntisialogogueDesc(String antisialogogueDesc) {
		this.antisialogogueDesc = antisialogogueDesc;
	}

}