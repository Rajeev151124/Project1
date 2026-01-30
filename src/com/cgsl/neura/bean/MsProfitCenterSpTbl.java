package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.apache.struts.action.ActionForm;
/**
 * MsProfitCenterSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsProfitCenterSpTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String profitCenterSpId;
	private MsProfitCenterGrpSpTbl msProfitCenterGrpSpTbl;
	private String profitCenterSpName;
	private String profitCenterSpDesc;
	private String nameOfIncharge;
	private String segment;
	private String serviceEntityCode;
	private String departmentCategory;
	private Date validityFrom;
	private Date validityTo;
	private Set msMatServiceHeaderSpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MsProfitCenterSpTbl() {
	}

	/** minimal constructor */
	public MsProfitCenterSpTbl(String profitCenterSpId) {
		this.profitCenterSpId = profitCenterSpId;
	}

	/** full constructor */
	public MsProfitCenterSpTbl(String profitCenterSpId,
			MsProfitCenterGrpSpTbl msProfitCenterGrpSpTbl,
			String profitCenterSpName, String profitCenterSpDesc,
			String nameOfIncharge, String segment, String serviceEntityCode,
			String departmentCategory, Date validityFrom, Date validityTo,
			Set msMatServiceHeaderSpTbls) {
		this.profitCenterSpId = profitCenterSpId;
		this.msProfitCenterGrpSpTbl = msProfitCenterGrpSpTbl;
		this.profitCenterSpName = profitCenterSpName;
		this.profitCenterSpDesc = profitCenterSpDesc;
		this.nameOfIncharge = nameOfIncharge;
		this.segment = segment;
		this.serviceEntityCode = serviceEntityCode;
		this.departmentCategory = departmentCategory;
		this.validityFrom = validityFrom;
		this.validityTo = validityTo;
		this.msMatServiceHeaderSpTbls = msMatServiceHeaderSpTbls;
	}

	// Property accessors

	public String getProfitCenterSpId() {
		return this.profitCenterSpId;
	}

	public void setProfitCenterSpId(String profitCenterSpId) {
		this.profitCenterSpId = profitCenterSpId;
	}

	public MsProfitCenterGrpSpTbl getMsProfitCenterGrpSpTbl() {
		return this.msProfitCenterGrpSpTbl;
	}

	public void setMsProfitCenterGrpSpTbl(
			MsProfitCenterGrpSpTbl msProfitCenterGrpSpTbl) {
		this.msProfitCenterGrpSpTbl = msProfitCenterGrpSpTbl;
	}

	public String getProfitCenterSpName() {
		return this.profitCenterSpName;
	}

	public void setProfitCenterSpName(String profitCenterSpName) {
		this.profitCenterSpName = profitCenterSpName;
	}

	public String getProfitCenterSpDesc() {
		return this.profitCenterSpDesc;
	}

	public void setProfitCenterSpDesc(String profitCenterSpDesc) {
		this.profitCenterSpDesc = profitCenterSpDesc;
	}

	public String getNameOfIncharge() {
		return this.nameOfIncharge;
	}

	public void setNameOfIncharge(String nameOfIncharge) {
		this.nameOfIncharge = nameOfIncharge;
	}

	public String getSegment() {
		return this.segment;
	}

	public void setSegment(String segment) {
		this.segment = segment;
	}

	public String getServiceEntityCode() {
		return this.serviceEntityCode;
	}

	public void setServiceEntityCode(String serviceEntityCode) {
		this.serviceEntityCode = serviceEntityCode;
	}

	public String getDepartmentCategory() {
		return this.departmentCategory;
	}

	public void setDepartmentCategory(String departmentCategory) {
		this.departmentCategory = departmentCategory;
	}

	public Date getValidityFrom() {
		return this.validityFrom;
	}

	public void setValidityFrom(Date validityFrom) {
		this.validityFrom = validityFrom;
	}

	public Date getValidityTo() {
		return this.validityTo;
	}

	public void setValidityTo(Date validityTo) {
		this.validityTo = validityTo;
	}

	public Set getMsMatServiceHeaderSpTbls() {
		return this.msMatServiceHeaderSpTbls;
	}

	public void setMsMatServiceHeaderSpTbls(Set msMatServiceHeaderSpTbls) {
		this.msMatServiceHeaderSpTbls = msMatServiceHeaderSpTbls;
	}

}