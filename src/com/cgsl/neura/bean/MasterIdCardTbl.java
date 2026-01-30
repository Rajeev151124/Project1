package com.cgsl.neura.bean;

import java.util.Date;

/**
 * MasterIdCardTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterIdCardTbl implements java.io.Serializable {

	// Fields

	private Integer idCardId;
	private String idCardDesc;
	private String generatedBy;
	private Date generatedDate;
	private Date udpatedDate;
	private String updatedBy;

	// Constructors

	/** default constructor */
	public MasterIdCardTbl() {
	}

	/** minimal constructor */
	public MasterIdCardTbl(Integer idCardId) {
		this.idCardId = idCardId;
	}

	/** full constructor */
	public MasterIdCardTbl(Integer idCardId, String idCardDesc,
			String generatedBy, Date generatedDate, Date udpatedDate,
			String updatedBy) {
		this.idCardId = idCardId;
		this.idCardDesc = idCardDesc;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.udpatedDate = udpatedDate;
		this.updatedBy = updatedBy;
	}

	// Property accessors

	public Integer getIdCardId() {
		return this.idCardId;
	}

	public void setIdCardId(Integer idCardId) {
		this.idCardId = idCardId;
	}

	public String getIdCardDesc() {
		return this.idCardDesc;
	}

	public void setIdCardDesc(String idCardDesc) {
		this.idCardDesc = idCardDesc;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getUdpatedDate() {
		return this.udpatedDate;
	}

	public void setUdpatedDate(Date udpatedDate) {
		this.udpatedDate = udpatedDate;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

}