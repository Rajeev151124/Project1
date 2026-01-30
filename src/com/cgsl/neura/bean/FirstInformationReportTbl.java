package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;



@SuppressWarnings("serial")
public class FirstInformationReportTbl extends ActionForm implements java.io.Serializable {

	
	private Integer firId;
	private String head;
	public String getHead() {
		return head;
	}
	public void setHead(String head) {
		this.head = head;
	}
	private String patientId;
	private String patientName;
	private Date printDate;
	private String desg;
	private String empCode;
	private String contrName;
	public String getContrName() {
		return contrName;
	}
	public void setContrName(String contrName) {
		this.contrName = contrName;
	}
	private Date reportTimeOhc;
	public Date getReportTimeOhc() {
		return reportTimeOhc;
	}
	public void setReportTimeOhc(Date reportTimeOhc) {
		this.reportTimeOhc = reportTimeOhc;
	}
	private String department;
	private String section;
	private Date hospArrivalTime;
	private String age;
	private String gender;
	private String address;
	private String how;
	private String where;
	private String when;
	private String identificationMarks1;
	private String identificationMarks2;
	private String byStander;
	private String caseDetails;
	private String status;
	private String advisedRest;
	private String provisionalDiagnosis;
	private String givenTreatment;
	private String referTo;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String other;
	private String others1;
	private Integer locationId;
	
	
	
	
	
	public Integer getLocationId() {
		return locationId;
	}
	public void setLocationId(Integer locationId) {
		this.locationId = locationId;
	}
	public String getOther() {
		return other;
	}
	public void setOther(String other) {
		this.other = other;
	}
	public String getOthers1() {
		return others1;
	}
	public void setOthers1(String others1) {
		this.others1 = others1;
	}
	public Integer getFirId() {
		return firId;
	}
	public void setFirId(Integer firId) {
		this.firId = firId;
	}
	public String getIdentificationMarks1() {
		return identificationMarks1;
	}
	public void setIdentificationMarks1(String identificationMarks1) {
		this.identificationMarks1 = identificationMarks1;
	}
	public String getIdentificationMarks2() {
		return identificationMarks2;
	}
	public void setIdentificationMarks2(String identificationMarks2) {
		this.identificationMarks2 = identificationMarks2;
	}
	
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getDesg() {
		return desg;
	}
	public void setDesg(String desg) {
		this.desg = desg;
	}
	
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public Date getPrintDate() {
		return printDate;
	}
	public void setPrintDate(Date printDate) {
		this.printDate = printDate;
	}
	public String getEmpCode() {
		return empCode;
	}
	public void setEmpCode(String empCode) {
		this.empCode = empCode;
	}
	
	
	public String getSection() {
		return section;
	}
	public void setSection(String section) {
		this.section = section;
	}
	
	public String getAge() {
		return age;
	}
	
	public Date getHospArrivalTime() {
		return hospArrivalTime;
	}
	public void setHospArrivalTime(Date hospArrivalTime) {
		this.hospArrivalTime = hospArrivalTime;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getHow() {
		return how;
	}
	public void setHow(String how) {
		this.how = how;
	}
	public String getWhere() {
		return where;
	}
	public void setWhere(String where) {
		this.where = where;
	}
	public String getWhen() {
		return when;
	}
	public void setWhen(String when) {
		this.when = when;
	}
	
	public String getByStander() {
		return byStander;
	}
	public void setByStander(String byStander) {
		this.byStander = byStander;
	}
	public String getCaseDetails() {
		return caseDetails;
	}
	public void setCaseDetails(String caseDetails) {
		this.caseDetails = caseDetails;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getAdvisedRest() {
		return advisedRest;
	}
	public void setAdvisedRest(String advisedRest) {
		this.advisedRest = advisedRest;
	}
	public String getProvisionalDiagnosis() {
		return provisionalDiagnosis;
	}
	public void setProvisionalDiagnosis(String provisionalDiagnosis) {
		this.provisionalDiagnosis = provisionalDiagnosis;
	}
	public String getGivenTreatment() {
		return givenTreatment;
	}
	public void setGivenTreatment(String givenTreatment) {
		this.givenTreatment = givenTreatment;
	}
	public String getReferTo() {
		return referTo;
	}
	public void setReferTo(String referTo) {
		this.referTo = referTo;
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
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	


}