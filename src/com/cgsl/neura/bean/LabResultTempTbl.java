package com.cgsl.neura.bean;

import java.util.Date;

/**
 * LabResultTempTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class LabResultTempTbl implements java.io.Serializable {

	// Fields

	private Integer resultTempId;
	private String patientId;
	private String episodeId;
	private String orderId;
	private Integer serviceRenderedId;
	private String materialPanelSpId;
	private Integer testId;
	private Integer testParamId;
	private String matTestGroupSpId;
	private String result;
	private String comments;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String testRenderedId;
	private String authorizedBy;
	private Integer authorization;
	private Integer onHold;
	private String finalComments;
	private String status;
	private Integer deAuthorization;
	private Integer reVerification;
	private Integer isImageLoaded;
	private Integer isSensitiveResult;
	private Integer sampleId;
	private Integer printCount;
	private String laboratorySpId;
	private String prefixType;
	private String methodologySpId;
	private String barcodeId;
	private String manualResult;
	
	private String machineName;
	private String machineID;
	private String machineCode;
	private String machineName2;
	private String machineID2;
	private String machineCode2;
	private Character vitrousFlagStatus;
	
	private String resultStatus;
	//Newly added
	private String organismCode;
	//private String organismDesc;
	private String antibioticCode;
	//private String antibioticDesc;
	private String micResult;
	

	// Property accessors
	private Integer rank;
	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}
	public Integer getResultTempId() {
		return this.resultTempId;
	}

	public void setResultTempId(Integer resultTempId) {
		this.resultTempId = resultTempId;
	}

	public String getPatientId() {
		return this.patientId;
	}

	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getEpisodeId() {
		return this.episodeId;
	}

	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}

	public String getOrderId() {
		return this.orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public Integer getServiceRenderedId() {
		return this.serviceRenderedId;
	}

	public void setServiceRenderedId(Integer serviceRenderedId) {
		this.serviceRenderedId = serviceRenderedId;
	}

	public String getMaterialPanelSpId() {
		return this.materialPanelSpId;
	}

	public void setMaterialPanelSpId(String materialPanelSpId) {
		this.materialPanelSpId = materialPanelSpId;
	}

	public Integer getTestId() {
		return this.testId;
	}

	public void setTestId(Integer testId) {
		this.testId = testId;
	}

	public Integer getTestParamId() {
		return this.testParamId;
	}

	public void setTestParamId(Integer testParamId) {
		this.testParamId = testParamId;
	}

	public String getMatTestGroupSpId() {
		return this.matTestGroupSpId;
	}

	public void setMatTestGroupSpId(String matTestGroupSpId) {
		this.matTestGroupSpId = matTestGroupSpId;
	}

	public String getResult() {
		return this.result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getTestRenderedId() {
		return this.testRenderedId;
	}

	public void setTestRenderedId(String testRenderedId) {
		this.testRenderedId = testRenderedId;
	}

	public String getAuthorizedBy() {
		return this.authorizedBy;
	}

	public void setAuthorizedBy(String authorizedBy) {
		this.authorizedBy = authorizedBy;
	}

	public Integer getAuthorization() {
		return this.authorization;
	}

	public void setAuthorization(Integer authorization) {
		this.authorization = authorization;
	}

	public Integer getOnHold() {
		return this.onHold;
	}

	public void setOnHold(Integer onHold) {
		this.onHold = onHold;
	}

	public String getFinalComments() {
		return this.finalComments;
	}

	public void setFinalComments(String finalComments) {
		this.finalComments = finalComments;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Integer getDeAuthorization() {
		return this.deAuthorization;
	}

	public void setDeAuthorization(Integer deAuthorization) {
		this.deAuthorization = deAuthorization;
	}

	public Integer getReVerification() {
		return this.reVerification;
	}

	public void setReVerification(Integer reVerification) {
		this.reVerification = reVerification;
	}

	public Integer getIsImageLoaded() {
		return this.isImageLoaded;
	}

	public void setIsImageLoaded(Integer isImageLoaded) {
		this.isImageLoaded = isImageLoaded;
	}

	public Integer getIsSensitiveResult() {
		return this.isSensitiveResult;
	}

	public void setIsSensitiveResult(Integer isSensitiveResult) {
		this.isSensitiveResult = isSensitiveResult;
	}

	public Integer getSampleId() {
		return this.sampleId;
	}

	public void setSampleId(Integer sampleId) {
		this.sampleId = sampleId;
	}

	public Integer getPrintCount() {
		return this.printCount;
	}

	public void setPrintCount(Integer printCount) {
		this.printCount = printCount;
	}

	public String getLaboratorySpId() {
		return this.laboratorySpId;
	}

	public void setLaboratorySpId(String laboratorySpId) {
		this.laboratorySpId = laboratorySpId;
	}

	public String getPrefixType() {
		return this.prefixType;
	}

	public void setPrefixType(String prefixType) {
		this.prefixType = prefixType;
	}

	public String getMethodologySpId() {
		return this.methodologySpId;
	}

	public void setMethodologySpId(String methodologySpId) {
		this.methodologySpId = methodologySpId;
	}

	public String getBarcodeId() {
		return this.barcodeId;
	}

	public void setBarcodeId(String barcodeId) {
		this.barcodeId = barcodeId;
	}

	public String getManualResult() {
		return this.manualResult;
	}

	public void setManualResult(String manualResult) {
		this.manualResult = manualResult;
	}

	public String getMachineName() {
		return this.machineName;
	}

	public void setMachineName(String machineName) {
		this.machineName = machineName;
	}

	public String getResultStatus() {
		return this.resultStatus;
	}

	public void setResultStatus(String resultStatus) {
		this.resultStatus = resultStatus;
	}

	public String getOrganismCode() {
		return organismCode;
	}

	public void setOrganismCode(String organismCode) {
		this.organismCode = organismCode;
	}

	public String getAntibioticCode() {
		return antibioticCode;
	}

	public void setAntibioticCode(String antibioticCode) {
		this.antibioticCode = antibioticCode;
	}

	public String getMicResult() {
		return micResult;
	}

	public void setMicResult(String micResult) {
		this.micResult = micResult;
	}

	public String getMachineID() {
		return machineID;
	}

	public void setMachineID(String machineID) {
		this.machineID = machineID;
	}

	public String getMachineCode() {
		return machineCode;
	}

	public void setMachineCode(String machineCode) {
		this.machineCode = machineCode;
	}

	public String getMachineName2() {
		return machineName2;
	}

	public void setMachineName2(String machineName2) {
		this.machineName2 = machineName2;
	}

	public String getMachineID2() {
		return machineID2;
	}

	public void setMachineID2(String machineID2) {
		this.machineID2 = machineID2;
	}

	public String getMachineCode2() {
		return machineCode2;
	}

	public void setMachineCode2(String machineCode2) {
		this.machineCode2 = machineCode2;
	}

	public Character getVitrousFlagStatus() {
		return vitrousFlagStatus;
	}

	public void setVitrousFlagStatus(Character vitrousFlagStatus) {
		this.vitrousFlagStatus = vitrousFlagStatus;
	}

	
}