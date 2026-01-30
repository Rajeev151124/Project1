package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;


public class  MasterReferralSourceTbl extends ActionForm implements java.io.Serializable {
	
	// Fields
	private Integer referralSourceId;
	private String referralSourceCode;
	private String referralSourceDesc;
	
	public Integer getReferralSourceId() {
		return referralSourceId;
	}
	public void setReferralSourceId(Integer referralSourceId) {
		this.referralSourceId = referralSourceId;
	}
	public String getReferralSourceCode() {
		return referralSourceCode;
	}
	public void setReferralSourceCode(String referralSourceCode) {
		this.referralSourceCode = referralSourceCode;
	}
	public String getReferralSourceDesc() {
		return referralSourceDesc;
	}
	public void setReferralSourceDesc(String referralSourceDesc) {
		this.referralSourceDesc = referralSourceDesc;
	}
	
}