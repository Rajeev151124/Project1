package com.cgsl.neura.bean;

import java.util.Date;
import org.apache.struts.action.ActionForm;
/**
 * AccoutPaybleTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientFinalDignosisTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer finaldignosisid;
	private PatientDetailsTbl patientDetailsTbl;
	private DiagnosisIcdCodesTbl diagnosisIcdCodesTbl;
	private String majorcode;
	private String majordescription;
	private String minorcode;
	private String minordescription;
	private String tnmstage;
	private Date generatedTime;
	private String generatedBy;
	
	
	
	public Integer getFinaldignosisid() {
		return finaldignosisid;
	}
	public void setFinaldignosisid(Integer finaldignosisid) {
		this.finaldignosisid = finaldignosisid;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public DiagnosisIcdCodesTbl getDiagnosisIcdCodesTbl() {
		return diagnosisIcdCodesTbl;
	}
	public void setDiagnosisIcdCodesTbl(DiagnosisIcdCodesTbl diagnosisIcdCodesTbl) {
		this.diagnosisIcdCodesTbl = diagnosisIcdCodesTbl;
	}
	public String getMajorcode() {
		return majorcode;
	}
	public void setMajorcode(String majorcode) {
		this.majorcode = majorcode;
	}
	public String getMajordescription() {
		return majordescription;
	}
	public void setMajordescription(String majordescription) {
		this.majordescription = majordescription;
	}
	public String getMinorcode() {
		return minorcode;
	}
	public void setMinorcode(String minorcode) {
		this.minorcode = minorcode;
	}
	public String getMinordescription() {
		return minordescription;
	}
	public void setMinordescription(String minordescription) {
		this.minordescription = minordescription;
	}
	public String getTnmstage() {
		return tnmstage;
	}
	public void setTnmstage(String tnmstage) {
		this.tnmstage = tnmstage;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	
	
	
	


	

}