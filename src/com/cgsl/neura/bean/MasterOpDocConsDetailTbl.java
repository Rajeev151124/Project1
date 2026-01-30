package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class MasterOpDocConsDetailTbl extends ActionForm  implements Serializable{
	
	
	private Long opDoctorConsultationId;
	private EmpDetailsTbl empDetailsTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private MasterMedicalDisciplineTbl masterMedicalDisciplineTbl;
	private Integer discount;
	private Integer validityLimit;
	private Integer noOfConsultationLinit;
	private String visitType;
	private String generatedBy;
	private Date generatedDate;
	private Date generateTime;
	private String lastUpdatedBy;
	private Date lastUpdatedDate;
	private Date lastUpdatedTime;
	
	public MasterOpDocConsDetailTbl( ){
		
	}
	public MasterOpDocConsDetailTbl(EmpDetailsTbl empDetailsTbl,
	
	 MsCustomerSpTbl msCustomerSpTbl,	
	 Integer discount,
	 Integer validityLimit,
	 Integer noOfConsultationLinit,
	 String visitType,
	 String generatedBy,
     Date generatedDate,
	 Date generateTime,
	 String lastUpdatedBy,
	 Date lastUpdatedDate,
	Date lastUpdatedTime){
		this.empDetailsTbl=new EmpDetailsTbl();
		this.msCustomerSpTbl= new MsCustomerSpTbl();
		this.discount=discount;
		this.validityLimit=validityLimit;
		this.generatedBy=generatedBy;
		this.generateTime=generateTime;
		this.generatedDate=generatedDate;
		this.lastUpdatedBy=lastUpdatedBy;
		this.lastUpdatedDate=lastUpdatedDate;
		this.lastUpdatedTime = lastUpdatedTime;
	}
	
	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}
	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}
	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}
	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}
	
	
	public Long getOpDoctorConsultationId() {
		return opDoctorConsultationId;
	}
	public void setOpDoctorConsultationId(Long opDoctorConsultationId) {
		this.opDoctorConsultationId = opDoctorConsultationId;
	}
	public Integer getDiscount() {
		return discount;
	}
	public void setDiscount(Integer discount) {
		this.discount = discount;
	}
	public Integer getValidityLimit() {
		return validityLimit;
	}
	public void setValidityLimit(Integer validityLimit) {
		this.validityLimit = validityLimit;
	}
	public Integer getNoOfConsultationLinit() {
		return noOfConsultationLinit;
	}
	public void setNoOfConsultationLinit(Integer noOfConsultationLinit) {
		this.noOfConsultationLinit = noOfConsultationLinit;
	}
	public String getVisitType() {
		return visitType;
	}
	public void setVisitType(String visitType) {
		this.visitType = visitType;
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
	public Date getGenerateTime() {
		return generateTime;
	}
	public void setGenerateTime(Date generateTime) {
		this.generateTime = generateTime;
	}
	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}
	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}
	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}
	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}
	public Date getLastUpdatedTime() {
		return lastUpdatedTime;
	}
	public void setLastUpdatedTime(Date lastUpdatedTime) {
		this.lastUpdatedTime = lastUpdatedTime;
	}
	public MasterMedicalDisciplineTbl getMasterMedicalDisciplineTbl() {
		return masterMedicalDisciplineTbl;
	}
	public void setMasterMedicalDisciplineTbl(
			MasterMedicalDisciplineTbl masterMedicalDisciplineTbl) {
		this.masterMedicalDisciplineTbl = masterMedicalDisciplineTbl;
	}
	
	
}
