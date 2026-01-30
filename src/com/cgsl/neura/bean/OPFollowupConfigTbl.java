package com.cgsl.neura.bean;

import java.util.Date;
import org.apache.struts.action.ActionForm;

/**
 * AccoutPaybleTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OPFollowupConfigTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer opFollowupId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private EmpDetailsTbl empDetailsTbl;
	private MasterFollowupTypeTbl masterFollowupTypeTbl;

	private Integer discountPercentage;
	private Integer validity;
	private Integer numberOfVisits;

	private String generatedBy;
	private Date generatedDateTime;
	private Date updatedDateTime;
	private String updatedBy;
	//private boolean status;
	private Byte status;

	public Integer getOpFollowupId() {
		return opFollowupId;
	}

	public void setOpFollowupId(Integer opFollowupId) {
		this.opFollowupId = opFollowupId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}
	

	public MasterFollowupTypeTbl getMasterFollowupTypeTbl() {
		return masterFollowupTypeTbl;
	}

	public void setMasterFollowupTypeTbl(MasterFollowupTypeTbl masterFollowupTypeTbl) {
		this.masterFollowupTypeTbl = masterFollowupTypeTbl;
	}

	public Integer getDiscountPercentage() {
		return discountPercentage;
	}

	public void setDiscountPercentage(Integer discountPercentage) {
		this.discountPercentage = discountPercentage;
	}

	public Integer getValidity() {
		return validity;
	}

	public void setValidity(Integer validity) {
		this.validity = validity;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDateTime() {
		return generatedDateTime;
	}

	public void setGeneratedDateTime(Date generatedDateTime) {
		this.generatedDateTime = generatedDateTime;
	}

	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}

	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Byte getStatus() {
		return status;
	}

	public void setStatus(Byte status) {
		this.status = status;
	}

	public Integer getNumberOfVisits() {
		return numberOfVisits;
	}

	public void setNumberOfVisits(Integer numberOfVisits) {
		this.numberOfVisits = numberOfVisits;
	}
	
}