package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterBedTbl  entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class EmpPatientCategoryTbl extends ActionForm implements java.io.Serializable {

	// Fields
	private Integer empPatCatId;
	private String empPatCatCode;
	private String empPatCatDesc;
	private String generatedBy;
	private String autoCpyCode;
	private Date generatedDate;
	private MasterLocationTbl masterLocationTbl;
	
	public String getEmpPatCatCode() {
		return empPatCatCode;
	}
	public void setEmpPatCatCode(String empPatCatCode) {
		this.empPatCatCode = empPatCatCode;
	}
	
	public Integer getEmpPatCatId() {
		return empPatCatId;
	}
	public void setEmpPatCatId(Integer empPatCatId) {
		this.empPatCatId = empPatCatId;
	}
	public String getEmpPatCatDesc() {
		return empPatCatDesc;
	}
	public void setEmpPatCatDesc(String empPatCatDesc) {
		this.empPatCatDesc = empPatCatDesc;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	public String getAutoCpyCode() {
		return autoCpyCode;
	}
	public void setAutoCpyCode(String autoCpyCode) {
		this.autoCpyCode = autoCpyCode;
	}
	
}