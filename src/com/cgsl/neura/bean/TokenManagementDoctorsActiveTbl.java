package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class TokenManagementDoctorsActiveTbl extends ActionForm {

	private int tokenDrId;
	private EmpDetailsTbl empDetailsTbl;
	private String viewInformation;
	private String generatedBy;
	private Date generatedDate;
	
	
	public int getTokenDrId() {
		return tokenDrId;
	}
	public void setTokenDrId(int tokenDrId) {
		this.tokenDrId = tokenDrId;
	}
	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}
	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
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
	public String getViewInformation() {
		return viewInformation;
	}
	public void setViewInformation(String viewInformation) {
		this.viewInformation = viewInformation;
	}
	
}
