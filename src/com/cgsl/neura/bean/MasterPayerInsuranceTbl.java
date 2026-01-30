package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterPayerInsuranceTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPayerInsuranceTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String payerInsuranceCode;
	private String payerInsuranceDesc;
	private String address;

	private Set payerTariffAssgnTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterPayerInsuranceTbl() {
	}

	/** full constructor */
	public MasterPayerInsuranceTbl(String payerInsuranceDesc,
			Set payerTariffAssgnTbls) {
		this.payerInsuranceDesc = payerInsuranceDesc;
		this.payerTariffAssgnTbls = payerTariffAssgnTbls;
	}

	// Property accessors

	public String getPayerInsuranceCode() {
		return this.payerInsuranceCode;
	}

	public void setPayerInsuranceCode(String payerInsuranceCode) {
		this.payerInsuranceCode = payerInsuranceCode;
	}

	public String getPayerInsuranceDesc() {
		return this.payerInsuranceDesc;
	}

	public void setPayerInsuranceDesc(String payerInsuranceDesc) {
		this.payerInsuranceDesc = payerInsuranceDesc;
	}
	
	public String getaddress() {
		return address;
	}
	public void setaddress(String address) {
		this.address = address;
	}

	public Set getPayerTariffAssgnTbls() {
		return this.payerTariffAssgnTbls;
	}

	public void setPayerTariffAssgnTbls(Set payerTariffAssgnTbls) {
		this.payerTariffAssgnTbls = payerTariffAssgnTbls;
	}

}