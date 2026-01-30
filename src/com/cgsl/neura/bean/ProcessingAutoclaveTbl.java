package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;

import java.sql.Timestamp;
import java.util.Date;

/**
 * ProcessingAutoclaveTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ProcessingAutoclaveTbl extends ActionForm {

	// Fields

	private Long autoId;
	private MasterSetTbl masterSetTbl;
	private MasterPackagingTbl masterPackagingTbl;
	private CssdSendSetDetailsTbl cssdSendSetDetailsTbl;
	private MasterIndicatorsTbl masterIndicatorsTbl;
	private CssdRequestDetailsTbl cssdRequestDetailsTbl;
	private Long qty;
	private String comments;
	private String sentBy;
	private String performedBy;
	private Date operatedDate;
	private String note;
	private String batchNo;
	private String bowieTickTest;
	private String machineNo;
	private String cycleNo;
	private String temperature;
	private String sterileHoldTime;
	private String dryingTime;
	private String startTime;
	private String endTime;
	private String status;
	private Date expiryDate;
	private Date generatedDate;
	private String generatedBy;
	private String multipleButtonComments;
	private String failComments;
	private Integer cycleFlag;
	private Byte isPass1;
	private Byte isPass2;
	private Byte isPass3;
	private Date pass1Time;
	private Date pass2Time;
	private Date pass3Time;
	private Byte isExpired;
	private Timestamp generatedTime;
	private String biIndicator;
	private String bmsPcd;
	private String biComments;
	private String bmsComments;
	private String machineName;
	private String plasmaSterilization;
	private String autoClave;
	private String typeOfCycle;
	private String loadNo;
	
	
	

	// Property accessors

	public Long getAutoId() {
		return this.autoId;
	}

	public void setAutoId(Long autoId) {
		this.autoId = autoId;
	}

	public MasterSetTbl getMasterSetTbl() {
		return this.masterSetTbl;
	}

	public void setMasterSetTbl(MasterSetTbl masterSetTbl) {
		this.masterSetTbl = masterSetTbl;
	}

	public MasterPackagingTbl getMasterPackagingTbl() {
		return this.masterPackagingTbl;
	}

	public void setMasterPackagingTbl(MasterPackagingTbl masterPackagingTbl) {
		this.masterPackagingTbl = masterPackagingTbl;
	}

	public CssdSendSetDetailsTbl getCssdSendSetDetailsTbl() {
		return this.cssdSendSetDetailsTbl;
	}

	public void setCssdSendSetDetailsTbl(
			CssdSendSetDetailsTbl cssdSendSetDetailsTbl) {
		this.cssdSendSetDetailsTbl = cssdSendSetDetailsTbl;
	}

	public MasterIndicatorsTbl getMasterIndicatorsTbl() {
		return this.masterIndicatorsTbl;
	}

	public void setMasterIndicatorsTbl(MasterIndicatorsTbl masterIndicatorsTbl) {
		this.masterIndicatorsTbl = masterIndicatorsTbl;
	}

	public CssdRequestDetailsTbl getCssdRequestDetailsTbl() {
		return this.cssdRequestDetailsTbl;
	}

	public void setCssdRequestDetailsTbl(
			CssdRequestDetailsTbl cssdRequestDetailsTbl) {
		this.cssdRequestDetailsTbl = cssdRequestDetailsTbl;
	}

	public Long getQty() {
		return this.qty;
	}

	public void setQty(Long qty) {
		this.qty = qty;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getSentBy() {
		return this.sentBy;
	}

	public void setSentBy(String sentBy) {
		this.sentBy = sentBy;
	}

	public String getPerformedBy() {
		return this.performedBy;
	}

	public void setPerformedBy(String performedBy) {
		this.performedBy = performedBy;
	}

	public Date getOperatedDate() {
		return this.operatedDate;
	}

	public void setOperatedDate(Date operatedDate) {
		this.operatedDate = operatedDate;
	}

	public String getNote() {
		return this.note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public String getBowieTickTest() {
		return bowieTickTest;
	}

	public void setBowieTickTest(String bowieTickTest) {
		this.bowieTickTest = bowieTickTest;
	}

	public String getMachineNo() {
		return this.machineNo;
	}

	public void setMachineNo(String machineNo) {
		this.machineNo = machineNo;
	}

	public String getCycleNo() {
		return this.cycleNo;
	}

	public void setCycleNo(String cycleNo) {
		this.cycleNo = cycleNo;
	}

	public String getTemperature() {
		return this.temperature;
	}

	public void setTemperature(String temperature) {
		this.temperature = temperature;
	}

	public String getSterileHoldTime() {
		return this.sterileHoldTime;
	}

	public void setSterileHoldTime(String sterileHoldTime) {
		this.sterileHoldTime = sterileHoldTime;
	}

	public String getDryingTime() {
		return this.dryingTime;
	}

	public void setDryingTime(String dryingTime) {
		this.dryingTime = dryingTime;
	}

	public String getStartTime() {
		return this.startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getEndTime() {
		return this.endTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getExpiryDate() {
		return this.expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getMultipleButtonComments() {
		return this.multipleButtonComments;
	}

	public void setMultipleButtonComments(String multipleButtonComments) {
		this.multipleButtonComments = multipleButtonComments;
	}

	public String getFailComments() {
		return this.failComments;
	}

	public void setFailComments(String failComments) {
		this.failComments = failComments;
	}

	public Integer getCycleFlag() {
		return cycleFlag;
	}

	public void setCycleFlag(Integer cycleFlag) {
		this.cycleFlag = cycleFlag;
	}
	
	public Byte getIsPass1() {
		return isPass1;
	}

	public void setIsPass1(Byte isPass1) {
		this.isPass1 = isPass1;
	}

	public Byte getIsPass2() {
		return isPass2;
	}

	public void setIsPass2(Byte isPass2) {
		this.isPass2 = isPass2;
	}

	public Byte getIsPass3() {
		return isPass3;
	}

	public void setIsPass3(Byte isPass3) {
		this.isPass3 = isPass3;
	}

	public Date getPass1Time() {
		return pass1Time;
	}

	public void setPass1Time(Date pass1Time) {
		this.pass1Time = pass1Time;
	}

	public Date getPass2Time() {
		return pass2Time;
	}

	public void setPass2Time(Date pass2Time) {
		this.pass2Time = pass2Time;
	}

	public Date getPass3Time() {
		return pass3Time;
	}

	public void setPass3Time(Date pass3Time) {
		this.pass3Time = pass3Time;
	}

	public Byte getIsExpired() {
		return isExpired;
	}

	public void setIsExpired(Byte isExpired) {
		this.isExpired = isExpired;
	}

	public Timestamp getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Timestamp generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getBiIndicator() {
		return biIndicator;
	}

	public void setBiIndicator(String biIndicator) {
		this.biIndicator = biIndicator;
	}

	public String getBmsPcd() {
		return bmsPcd;
	}

	public void setBmsPcd(String bmsPcd) {
		this.bmsPcd = bmsPcd;
	}

	public String getBiComments() {
		return biComments;
	}

	public void setBiComments(String biComments) {
		this.biComments = biComments;
	}

	public String getBmsComments() {
		return bmsComments;
	}

	public void setBmsComments(String bmsComments) {
		this.bmsComments = bmsComments;
	}

	

	public String getMachineName() {
		return machineName;
	}

	public void setMachineName(String machineName) {
		this.machineName = machineName;
	}

	public String getPlasmaSterilization() {
		return plasmaSterilization;
	}

	public void setPlasmaSterilization(String plasmaSterilization) {
		this.plasmaSterilization = plasmaSterilization;
	}

	public String getAutoClave() {
		return autoClave;
	}

	public void setAutoClave(String autoClave) {
		this.autoClave = autoClave;
	}

	public String getTypeOfCycle() {
		return typeOfCycle;
	}

	public void setTypeOfCycle(String typeOfCycle) {
		this.typeOfCycle = typeOfCycle;
	}

	public String getLoadNo() {
		return this.loadNo;
	}

	public void setLoadNo(String loadNo) {
		this.loadNo = loadNo;
	}
	
	
	
}