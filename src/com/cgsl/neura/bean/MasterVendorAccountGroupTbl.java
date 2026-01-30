package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterVendorAccountGroupTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterVendorAccountGroupTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer vagId;
	private String vagCode;
	private String vagDesc;
	private String prefix;
	private Long fromNo;
	private Long toNo;
	private Long currentNo;
	private Set masterVendorTbls = new HashSet(0);
	//new code
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public MasterVendorAccountGroupTbl() {
	}

	/** minimal constructor */
	public MasterVendorAccountGroupTbl(String vagCode, String vagDesc,
			String prefix,Long fromNo,
			Long toNo, Long currentNo) {
		this.vagCode = vagCode;
		this.vagDesc = vagDesc;
		this.prefix	= prefix;
		this.fromNo = fromNo;
		this.toNo = toNo;
		this.currentNo = currentNo;
	}

	/** full constructor */
	

	// Property accessors

	public Integer getVagId() {
		return this.vagId;
	}

	public void setVagId(Integer vagId) {
		this.vagId = vagId;
	}

	public String getVagCode() {
		return vagCode;
	}

	public void setVagCode(String vagCode) {
		this.vagCode = vagCode;
	}

	public String getVagDesc() {
		return this.vagDesc;
	}

	public void setVagDesc(String vagDesc) {
		this.vagDesc = vagDesc;
	}

	public String getPrefix() {
		return prefix;
	}

	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}

	public Long getFromNo() {
		return this.fromNo;
	}

	public void setFromNo(Long fromNo) {
		this.fromNo = fromNo;
	}

	public Long getToNo() {
		return this.toNo;
	}

	public void setToNo(Long toNo) {
		this.toNo = toNo;
	}

	public Long getCurrentNo() {
		return this.currentNo;
	}

	public void setCurrentNo(Long currentNo) {
		this.currentNo = currentNo;
	}

	public Set getMasterVendorTbls() {
		return this.masterVendorTbls;
	}

	public void setMasterVendorTbls(Set masterVendorTbls) {
		this.masterVendorTbls = masterVendorTbls;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}

	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

}