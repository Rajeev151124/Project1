package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * NumberRangesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class NumberRangesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer numberRangesId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterDocumentTypeTbl masterDocumentTypeTbl;
	private Integer year;
	private String prefix;
	private String fromNo;
	private String toNo;
	private String currentNo;
	private Byte externalNoRange;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public NumberRangesTbl() {
	}

	/** minimal constructor */
	public NumberRangesTbl(MasterServiceEntityTbl masterServiceEntityTbl,
			MasterDocumentTypeTbl masterDocumentTypeTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterDocumentTypeTbl = masterDocumentTypeTbl;
	}

	// Property accessors

	public Integer getNumberRangesId() {
		return this.numberRangesId;
	}

	public void setNumberRangesId(Integer numberRangesId) {
		this.numberRangesId = numberRangesId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterDocumentTypeTbl getMasterDocumentTypeTbl() {
		return this.masterDocumentTypeTbl;
	}

	public void setMasterDocumentTypeTbl(
			MasterDocumentTypeTbl masterDocumentTypeTbl) {
		this.masterDocumentTypeTbl = masterDocumentTypeTbl;
	}

	public Integer getYear() {
		return this.year;
	}

	public void setYear(Integer year) {
		this.year = year;
	}

	public String getPrefix() {
		return this.prefix;
	}

	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}

	public String getFromNo() {
		return fromNo;
	}

	public void setFromNo(String fromNo) {
		this.fromNo = fromNo;
	}

	public String getToNo() {
		return toNo;
	}

	public void setToNo(String toNo) {
		this.toNo = toNo;
	}

	public String getCurrentNo() {
		return this.currentNo;
	}

	public void setCurrentNo(String currentNo) {
		this.currentNo = currentNo;
	}

	public Byte getExternalNoRange() {
		return this.externalNoRange;
	}

	public void setExternalNoRange(Byte externalNoRange) {
		this.externalNoRange = externalNoRange;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

}