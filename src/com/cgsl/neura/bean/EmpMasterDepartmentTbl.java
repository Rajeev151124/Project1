package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterBedTbl  entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class EmpMasterDepartmentTbl extends ActionForm implements java.io.Serializable {

	// Fields
	private Integer empMasterDepartmentId;
	private String empMasterDepartmentDesc;
	private String generatedBy;
	private Date generatedDate;
	
	public Integer getEmpMasterDepartmentId() {
		return empMasterDepartmentId;
	}
	public void setEmpMasterDepartmentId(Integer empMasterDepartmentId) {
		this.empMasterDepartmentId = empMasterDepartmentId;
	}
	public String getEmpMasterDepartmentDesc() {
		return empMasterDepartmentDesc;
	}
	public void setEmpMasterDepartmentDesc(String empMasterDepartmentDesc) {
		this.empMasterDepartmentDesc = empMasterDepartmentDesc;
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
	


}