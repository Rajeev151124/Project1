package com.cgsl.neura.bean;

/**
 * MasterEttSizeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterEttSizeTbl implements java.io.Serializable {

	// Fields

	private Integer ettSizeId;
	private MasterAnesthesiaTypeTbl masterAnesthesiaTypeTbl;
	private String ettSizeDesc;

	// Constructors

	/** default constructor */
	public MasterEttSizeTbl() {
	}

	/** full constructor */
	public MasterEttSizeTbl(MasterAnesthesiaTypeTbl masterAnesthesiaTypeTbl,
			String ettSizeDesc) {
		this.masterAnesthesiaTypeTbl = masterAnesthesiaTypeTbl;
		this.ettSizeDesc = ettSizeDesc;
	}

	// Property accessors

	public Integer getEttSizeId() {
		return this.ettSizeId;
	}

	public void setEttSizeId(Integer ettSizeId) {
		this.ettSizeId = ettSizeId;
	}

	public MasterAnesthesiaTypeTbl getMasterAnesthesiaTypeTbl() {
		return this.masterAnesthesiaTypeTbl;
	}

	public void setMasterAnesthesiaTypeTbl(
			MasterAnesthesiaTypeTbl masterAnesthesiaTypeTbl) {
		this.masterAnesthesiaTypeTbl = masterAnesthesiaTypeTbl;
	}

	public String getEttSizeDesc() {
		return this.ettSizeDesc;
	}

	public void setEttSizeDesc(String ettSizeDesc) {
		this.ettSizeDesc = ettSizeDesc;
	}

}