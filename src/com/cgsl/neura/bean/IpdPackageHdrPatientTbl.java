package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * IpdPackageHdrPatientTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IpdPackageHdrPatientTbl extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer ipdPackageHdrPatientId;
	private MsCustomerSpTbl msCustomerSpTbl;
	//private IpdPackageHdrTbl ipdPackageHdrTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private IpdPackageHdrCustTbl ipdPackageHdrCustTbl;
	private MasterRateTypeTbl masterRateTypeTbl;
	private Double packageAmount;
	private Date validityFrom;
	private Date validityTo;
	private Integer noOfDaysStay;
	private Byte  cancelPackageFlag;                 
	private Set ipdPacServicePackPatTbls = new HashSet(0);
	private Set ipdPacBedTypePatTbls = new HashSet(0);
	private Set ipdPacBillHeadsPatTbls = new HashSet(0);

	
	// Property accessors

	public Integer getIpdPackageHdrPatientId() {
		return this.ipdPackageHdrPatientId;
	}

	public void setIpdPackageHdrPatientId(Integer ipdPackageHdrPatientId) {
		this.ipdPackageHdrPatientId = ipdPackageHdrPatientId;
	}

	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return this.msCustomerSpTbl;
	}

	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}

	/*public IpdPackageHdrTbl getIpdPackageHdrTbl() {
		return this.ipdPackageHdrTbl;
	}

	public void setIpdPackageHdrTbl(IpdPackageHdrTbl ipdPackageHdrTbl) {
		this.ipdPackageHdrTbl = ipdPackageHdrTbl;
	}*/

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public IpdPackageHdrCustTbl getIpdPackageHdrCustTbl() {
		return ipdPackageHdrCustTbl;
	}

	public void setIpdPackageHdrCustTbl(IpdPackageHdrCustTbl ipdPackageHdrCustTbl) {
		this.ipdPackageHdrCustTbl = ipdPackageHdrCustTbl;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return masterRateTypeTbl;
	}

	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
	}

	public Double getPackageAmount() {
		return this.packageAmount;
	}

	public void setPackageAmount(Double packageAmount) {
		this.packageAmount = packageAmount;
	}

	public Date getValidityFrom() {
		return this.validityFrom;
	}

	public void setValidityFrom(Date validityFrom) {
		this.validityFrom = validityFrom;
	}

	public Date getValidityTo() {
		return this.validityTo;
	}

	public void setValidityTo(Date validityTo) {
		this.validityTo = validityTo;
	}

	public Integer getNoOfDaysStay() {
		return this.noOfDaysStay;
	}

	public void setNoOfDaysStay(Integer noOfDaysStay) {
		this.noOfDaysStay = noOfDaysStay;
	}

	public Set getIpdPacServicePackPatTbls() {
		return this.ipdPacServicePackPatTbls;
	}

	public void setIpdPacServicePackPatTbls(Set ipdPacServicePackPatTbls) {
		this.ipdPacServicePackPatTbls = ipdPacServicePackPatTbls;
	}

	public Set getIpdPacBedTypePatTbls() {
		return this.ipdPacBedTypePatTbls;
	}

	public void setIpdPacBedTypePatTbls(Set ipdPacBedTypePatTbls) {
		this.ipdPacBedTypePatTbls = ipdPacBedTypePatTbls;
	}

	public Set getIpdPacBillHeadsPatTbls() {
		return this.ipdPacBillHeadsPatTbls;
	}

	public void setIpdPacBillHeadsPatTbls(Set ipdPacBillHeadsPatTbls) {
		this.ipdPacBillHeadsPatTbls = ipdPacBillHeadsPatTbls;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public Byte getCancelPackageFlag() {
		return cancelPackageFlag;
	}

	public void setCancelPackageFlag(Byte cancelPackageFlag) {
		this.cancelPackageFlag = cancelPackageFlag;
	}

}