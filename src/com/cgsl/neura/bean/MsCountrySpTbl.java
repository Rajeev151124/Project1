package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MsCountrySpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsCountrySpTbl implements java.io.Serializable {

	// Fields

	private String countrySpCode;
	private String countrySpDesc;
	private String countrySpLongDesc;
	private Set msStateSpTbls = new HashSet(0);
	private Set msCustomerSpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MsCountrySpTbl() {
	}

	/** minimal constructor */
	public MsCountrySpTbl(String countrySpCode) {
		this.countrySpCode = countrySpCode;
	}

	/** full constructor */
	public MsCountrySpTbl(String countrySpCode, String countrySpDesc,
			String countrySpLongDesc, Set msStateSpTbls, Set msCustomerSpTbls) {
		this.countrySpCode = countrySpCode;
		this.countrySpDesc = countrySpDesc;
		this.countrySpLongDesc = countrySpLongDesc;
		this.msStateSpTbls = msStateSpTbls;
		this.msCustomerSpTbls = msCustomerSpTbls;
	}

	// Property accessors

	public String getCountrySpCode() {
		return this.countrySpCode;
	}

	public void setCountrySpCode(String countrySpCode) {
		this.countrySpCode = countrySpCode;
	}

	public String getCountrySpDesc() {
		return this.countrySpDesc;
	}

	public void setCountrySpDesc(String countrySpDesc) {
		this.countrySpDesc = countrySpDesc;
	}

	public String getCountrySpLongDesc() {
		return this.countrySpLongDesc;
	}

	public void setCountrySpLongDesc(String countrySpLongDesc) {
		this.countrySpLongDesc = countrySpLongDesc;
	}

	public Set getMsStateSpTbls() {
		return this.msStateSpTbls;
	}

	public void setMsStateSpTbls(Set msStateSpTbls) {
		this.msStateSpTbls = msStateSpTbls;
	}

	public Set getMsCustomerSpTbls() {
		return this.msCustomerSpTbls;
	}

	public void setMsCustomerSpTbls(Set msCustomerSpTbls) {
		this.msCustomerSpTbls = msCustomerSpTbls;
	}

}