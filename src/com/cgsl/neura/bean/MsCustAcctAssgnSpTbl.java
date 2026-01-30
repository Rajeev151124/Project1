package com.cgsl.neura.bean;

/**
 * MsCustAcctAssgnSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsCustAcctAssgnSpTbl implements java.io.Serializable {

	// Fields

	private MsCustomerSpTbl msCustomerSpTbl;
	private MsGlAccountSpTbl msGlAccountSpTbl;
	private String companyCode;
	
	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}
	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}
	public MsGlAccountSpTbl getMsGlAccountSpTbl() {
		return msGlAccountSpTbl;
	}
	public void setMsGlAccountSpTbl(MsGlAccountSpTbl msGlAccountSpTbl) {
		this.msGlAccountSpTbl = msGlAccountSpTbl;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	
}