package com.cgsl.neura.bean;

/**
 * MasterSchemeSpDtlsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterSchemeSpDtlsTbl implements java.io.Serializable {

	// Fields

	private Integer schemeSpDtlsId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterSchemeServicePackTbl masterSchemeServicePackTbl;
	private Double incrementPer;
	//private String incrRoundingType;
	//private Integer incrRoundedTo;
	private Double discountPer;
	//private String discRoundingType;
	//private Integer discRoundedTo;

	// Constructors

	/** default constructor */
	public MasterSchemeSpDtlsTbl() {
	}

	
	// Property accessors

	public Integer getSchemeSpDtlsId() {
		return this.schemeSpDtlsId;
	}

	public void setSchemeSpDtlsId(Integer schemeSpDtlsId) {
		this.schemeSpDtlsId = schemeSpDtlsId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public MasterSchemeServicePackTbl getMasterSchemeServicePackTbl() {
		return this.masterSchemeServicePackTbl;
	}

	public void setMasterSchemeServicePackTbl(
			MasterSchemeServicePackTbl masterSchemeServicePackTbl) {
		this.masterSchemeServicePackTbl = masterSchemeServicePackTbl;
	}

	/*public String getIncrRoundingType() {
		return this.incrRoundingType;
	}

	public void setIncrRoundingType(String incrRoundingType) {
		this.incrRoundingType = incrRoundingType;
	}

	public String getDiscRoundingType() {
		return this.discRoundingType;
	}

	public void setDiscRoundingType(String discRoundingType) {
		this.discRoundingType = discRoundingType;
	}*/

	public Double getIncrementPer() {
		return incrementPer;
	}

	public void setIncrementPer(Double incrementPer) {
		this.incrementPer = incrementPer;
	}

	/*public Integer getIncrRoundedTo() {
		return incrRoundedTo;
	}

	public void setIncrRoundedTo(Integer incrRoundedTo) {
		this.incrRoundedTo = incrRoundedTo;
	}*/

	public Double getDiscountPer() {
		return discountPer;
	}

	public void setDiscountPer(Double discountPer) {
		this.discountPer = discountPer;
	}

	/*public Integer getDiscRoundedTo() {
		return discRoundedTo;
	}

	public void setDiscRoundedTo(Integer discRoundedTo) {
		this.discRoundedTo = discRoundedTo;
	}*/
	

}