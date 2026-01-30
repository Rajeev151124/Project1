package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * OpFollowupNoteTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ReferralConsultantsTbl extends ActionForm {

	// Fields

	private Integer referralConsultantsId;
	private OpFollowupNoteTbl OpFollowupNoteTbl;
	private String drName;
	private Date informedTime;
	private Date reviewedTime;
	private String department;
	private String adviseGiven;
	public Integer getReferralConsultantsId() {
		return referralConsultantsId;
	}
	public void setReferralConsultantsId(Integer referralConsultantsId) {
		this.referralConsultantsId = referralConsultantsId;
	}
	
	
	public OpFollowupNoteTbl getOpFollowupNoteTbl() {
		return OpFollowupNoteTbl;
	}
	public void setOpFollowupNoteTbl(OpFollowupNoteTbl opFollowupNoteTbl) {
		OpFollowupNoteTbl = opFollowupNoteTbl;
	}
	public String getDrName() {
		return drName;
	}
	public void setDrName(String drName) {
		this.drName = drName;
	}
	
	public Date getInformedTime() {
		return informedTime;
	}
	public void setInformedTime(Date informedTime) {
		this.informedTime = informedTime;
	}
	public Date getReviewedTime() {
		return reviewedTime;
	}
	public void setReviewedTime(Date reviewedTime) {
		this.reviewedTime = reviewedTime;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getAdviseGiven() {
		return adviseGiven;
	}
	public void setAdviseGiven(String adviseGiven) {
		this.adviseGiven = adviseGiven;
	}
	
	
	
	
	// Property accessors

	
	

}