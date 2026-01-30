package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;


public class MasterPaymentModeTbl extends ActionForm implements java.io.Serializable {
	
	// Fields
	private Integer paymentModeId;
	private String paymentModeDesc;
	private String paymentModeCode;
	private MsGlAccountSpTbl msGlAccountSpTbl;
	public Integer getPaymentModeId() {
		return paymentModeId;
	}
	public void setPaymentModeId(Integer paymentModeId) {
		this.paymentModeId = paymentModeId;
	}
	public String getPaymentModeDesc() {
		return paymentModeDesc;
	}
	public void setPaymentModeDesc(String paymentModeDesc) {
		this.paymentModeDesc = paymentModeDesc;
	}
	public String getPaymentModeCode() {
		return paymentModeCode;
	}
	public void setPaymentModeCode(String paymentModeCode) {
		this.paymentModeCode = paymentModeCode;
	}
	public MsGlAccountSpTbl getMsGlAccountSpTbl() {
		return msGlAccountSpTbl;
	}
	public void setMsGlAccountSpTbl(MsGlAccountSpTbl msGlAccountSpTbl) {
		this.msGlAccountSpTbl = msGlAccountSpTbl;
	}
	
	
}