package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * PayerTariffAssgnTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PayerTariffAssgnTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long payerTariffAssgnId;
	private MsCustomerSpTbl msCustomerSpTblByCustomerSpCode;
	private MasterPayerInsuranceTbl masterPayerInsuranceTbl;
	private MsCustomerSpTbl msCustomerSpTblByCustTariffSpCode;

	// Constructors

	/** default constructor */
	public PayerTariffAssgnTbl() {
	}

	/** full constructor */
	public PayerTariffAssgnTbl(MsCustomerSpTbl msCustomerSpTblByCustomerSpCode,
			MasterPayerInsuranceTbl masterPayerInsuranceTbl,
			MsCustomerSpTbl msCustomerSpTblByCustTariffSpCode) {
		this.msCustomerSpTblByCustomerSpCode = msCustomerSpTblByCustomerSpCode;
		this.masterPayerInsuranceTbl = masterPayerInsuranceTbl;
		this.msCustomerSpTblByCustTariffSpCode = msCustomerSpTblByCustTariffSpCode;
	}

	// Property accessors

	public Long getPayerTariffAssgnId() {
		return this.payerTariffAssgnId;
	}

	public void setPayerTariffAssgnId(Long payerTariffAssgnId) {
		this.payerTariffAssgnId = payerTariffAssgnId;
	}

	public MsCustomerSpTbl getMsCustomerSpTblByCustomerSpCode() {
		return this.msCustomerSpTblByCustomerSpCode;
	}

	public void setMsCustomerSpTblByCustomerSpCode(
			MsCustomerSpTbl msCustomerSpTblByCustomerSpCode) {
		this.msCustomerSpTblByCustomerSpCode = msCustomerSpTblByCustomerSpCode;
	}

	public MasterPayerInsuranceTbl getMasterPayerInsuranceTbl() {
		return this.masterPayerInsuranceTbl;
	}

	public void setMasterPayerInsuranceTbl(
			MasterPayerInsuranceTbl masterPayerInsuranceTbl) {
		this.masterPayerInsuranceTbl = masterPayerInsuranceTbl;
	}

	public MsCustomerSpTbl getMsCustomerSpTblByCustTariffSpCode() {
		return this.msCustomerSpTblByCustTariffSpCode;
	}

	public void setMsCustomerSpTblByCustTariffSpCode(
			MsCustomerSpTbl msCustomerSpTblByCustTariffSpCode) {
		this.msCustomerSpTblByCustTariffSpCode = msCustomerSpTblByCustTariffSpCode;
	}

}