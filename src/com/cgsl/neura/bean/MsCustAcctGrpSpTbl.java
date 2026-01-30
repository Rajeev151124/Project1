package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MsCustAcctGrpSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsCustAcctGrpSpTbl extends ActionForm {

	// Fields

	private String custAcctGrpSpCode;
	private String custAcctGrpSpDesc;
	private Set msCustomerSpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MsCustAcctGrpSpTbl() {
	}

	/** minimal constructor */
	public MsCustAcctGrpSpTbl(String custAcctGrpSpCode) {
		this.custAcctGrpSpCode = custAcctGrpSpCode;
	}

	/** full constructor */
	public MsCustAcctGrpSpTbl(String custAcctGrpSpCode,
			String custAcctGrpSpDesc, Set msCustomerSpTbls) {
		this.custAcctGrpSpCode = custAcctGrpSpCode;
		this.custAcctGrpSpDesc = custAcctGrpSpDesc;
		this.msCustomerSpTbls = msCustomerSpTbls;
	}

	// Property accessors

	public String getCustAcctGrpSpCode() {
		return this.custAcctGrpSpCode;
	}

	public void setCustAcctGrpSpCode(String custAcctGrpSpCode) {
		this.custAcctGrpSpCode = custAcctGrpSpCode;
	}

	public String getCustAcctGrpSpDesc() {
		return this.custAcctGrpSpDesc;
	}

	public void setCustAcctGrpSpDesc(String custAcctGrpSpDesc) {
		this.custAcctGrpSpDesc = custAcctGrpSpDesc;
	}

	public Set getMsCustomerSpTbls() {
		return this.msCustomerSpTbls;
	}

	public void setMsCustomerSpTbls(Set msCustomerSpTbls) {
		this.msCustomerSpTbls = msCustomerSpTbls;
	}

}