package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * OpFollowupNoteTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class TreatmentHistoryTbl extends ActionForm {

	// Fields
	private Integer treatmentHistoryId;
	private OpFollowupNoteTbl OpFollowupNoteTbl;
	private String drug;
	private String frequency;
	private String lastDoseTaken;
   
   
	public Integer getTreatmentHistoryId() {
		return treatmentHistoryId;
	}
	public void setTreatmentHistoryId(Integer treatmentHistoryId) {
		this.treatmentHistoryId = treatmentHistoryId;
	}
	public OpFollowupNoteTbl getOpFollowupNoteTbl() {
		return OpFollowupNoteTbl;
	}
	public void setOpFollowupNoteTbl(OpFollowupNoteTbl opFollowupNoteTbl) {
		OpFollowupNoteTbl = opFollowupNoteTbl;
	}
	public String getDrug() {
		return drug;
	}
	public void setDrug(String drug) {
		this.drug = drug;
	}
	public String getFrequency() {
		return frequency;
	}
	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}
	public String getLastDoseTaken() {
		return lastDoseTaken;
	}
	public void setLastDoseTaken(String lastDoseTaken) {
		this.lastDoseTaken = lastDoseTaken;
	}
	
	
	// Property accessors

	
	

}