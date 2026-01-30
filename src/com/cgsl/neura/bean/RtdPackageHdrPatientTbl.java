package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * RtdPackageHdrPatientTbl entity. @author MyEclipse Persistence Tools
 */

public class RtdPackageHdrPatientTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long rtdPackageHdrPatientId;
	private PatientDetailsTbl patientDetailsTbl;
	private RtdPackageHdrTbl rtdPackageHdrTbl;
	private RtdPackageHdrCustTbl rtdPackageHdrCustTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterRateTypeTbl masterRateTypeTbl;
	private Double packageAmount;
	private Date validityFrom;
	private Date validityTo;
	private Long noOfDaysStay;
	private String cancelPackageFlag;
	private Set rtdPacBillHeadsPatTbls = new HashSet(0);
	private Set rtdPacServicePackPatTbls = new HashSet(0);
	private Set rtdPacBedTypePatTbls = new HashSet(0);

	
	// Property accessors

	public Long getRtdPackageHdrPatientId() {
		return this.rtdPackageHdrPatientId;
	}

	public void setRtdPackageHdrPatientId(Long rtdPackageHdrPatientId) {
		this.rtdPackageHdrPatientId = rtdPackageHdrPatientId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public RtdPackageHdrTbl getRtdPackageHdrTbl() {
		return this.rtdPackageHdrTbl;
	}

	public void setRtdPackageHdrTbl(RtdPackageHdrTbl rtdPackageHdrTbl) {
		this.rtdPackageHdrTbl = rtdPackageHdrTbl;
	}

	public RtdPackageHdrCustTbl getRtdPackageHdrCustTbl() {
		return this.rtdPackageHdrCustTbl;
	}

	public void setRtdPackageHdrCustTbl(
			RtdPackageHdrCustTbl rtdPackageHdrCustTbl) {
		this.rtdPackageHdrCustTbl = rtdPackageHdrCustTbl;
	}

	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return this.msCustomerSpTbl;
	}

	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return this.masterRateTypeTbl;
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

	public Long getNoOfDaysStay() {
		return this.noOfDaysStay;
	}

	public void setNoOfDaysStay(Long noOfDaysStay) {
		this.noOfDaysStay = noOfDaysStay;
	}

	public String getCancelPackageFlag() {
		return this.cancelPackageFlag;
	}

	public void setCancelPackageFlag(String cancelPackageFlag) {
		this.cancelPackageFlag = cancelPackageFlag;
	}

	public Set getRtdPacBillHeadsPatTbls() {
		return this.rtdPacBillHeadsPatTbls;
	}

	public void setRtdPacBillHeadsPatTbls(Set rtdPacBillHeadsPatTbls) {
		this.rtdPacBillHeadsPatTbls = rtdPacBillHeadsPatTbls;
	}

	public Set getRtdPacServicePackPatTbls() {
		return this.rtdPacServicePackPatTbls;
	}

	public void setRtdPacServicePackPatTbls(Set rtdPacServicePackPatTbls) {
		this.rtdPacServicePackPatTbls = rtdPacServicePackPatTbls;
	}

	public Set getRtdPacBedTypePatTbls() {
		return this.rtdPacBedTypePatTbls;
	}

	public void setRtdPacBedTypePatTbls(Set rtdPacBedTypePatTbls) {
		this.rtdPacBedTypePatTbls = rtdPacBedTypePatTbls;
	}

}