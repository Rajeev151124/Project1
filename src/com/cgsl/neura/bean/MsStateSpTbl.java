package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MsStateSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsStateSpTbl implements java.io.Serializable {

	// Fields

	private String stateSpCode;
	private MsCountrySpTbl msCountrySpTbl;
	private String stateSpDesc;
	private Set msCustomerSpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MsStateSpTbl() {
	}

	/** minimal constructor */
	public MsStateSpTbl(String stateSpCode) {
		this.stateSpCode = stateSpCode;
	}

	/** full constructor */
	public MsStateSpTbl(String stateSpCode, MsCountrySpTbl msCountrySpTbl,
			String stateSpDesc, Set msCustomerSpTbls) {
		this.stateSpCode = stateSpCode;
		this.msCountrySpTbl = msCountrySpTbl;
		this.stateSpDesc = stateSpDesc;
		this.msCustomerSpTbls = msCustomerSpTbls;
	}

	// Property accessors

	public String getStateSpCode() {
		return this.stateSpCode;
	}

	public void setStateSpCode(String stateSpCode) {
		this.stateSpCode = stateSpCode;
	}

	public MsCountrySpTbl getMsCountrySpTbl() {
		return this.msCountrySpTbl;
	}

	public void setMsCountrySpTbl(MsCountrySpTbl msCountrySpTbl) {
		this.msCountrySpTbl = msCountrySpTbl;
	}

	public String getStateSpDesc() {
		return this.stateSpDesc;
	}

	public void setStateSpDesc(String stateSpDesc) {
		this.stateSpDesc = stateSpDesc;
	}

	public Set getMsCustomerSpTbls() {
		return this.msCustomerSpTbls;
	}

	public void setMsCustomerSpTbls(Set msCustomerSpTbls) {
		this.msCustomerSpTbls = msCustomerSpTbls;
	}

}