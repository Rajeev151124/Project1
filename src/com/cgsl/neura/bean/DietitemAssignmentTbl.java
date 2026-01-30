package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * PatientDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings({"rawtypes","unchecked"})
public class DietitemAssignmentTbl extends ActionForm implements java.io.Serializable {
	
	private Integer departmentDivisionAssignmentId;
	private MasterItemDietTbl masterItemDietTbl;
	private MasterDietGrpTbl masterDietGrpTbl;
	private Date generatedDate;
	private String generatedBy;
	private String updatedBy;
	private Date updatedDate;

	
	public Integer getDepartmentDivisionAssignmentId() {
		return departmentDivisionAssignmentId;
	}

	public void setDepartmentDivisionAssignmentId(Integer departmentDivisionAssignmentId) {
		this.departmentDivisionAssignmentId = departmentDivisionAssignmentId;
	}
	
	public MasterItemDietTbl getMasterItemDietTbl() {
		return masterItemDietTbl;
	}

	public void setMasterItemDietTbl(MasterItemDietTbl masterItemDietTbl) {
		this.masterItemDietTbl = masterItemDietTbl;
	}

	public MasterDietGrpTbl getMasterDietGrpTbl() {
		return masterDietGrpTbl;
	}

	public void setMasterDietGrpTbl(MasterDietGrpTbl masterDietGrpTbl) {
		this.masterDietGrpTbl = masterDietGrpTbl;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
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

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
}