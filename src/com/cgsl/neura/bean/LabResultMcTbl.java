package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.Vector;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * LabResultMcTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class LabResultMcTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long resultId;
	private LabTestTbl labTestTbl;
	private MsLaboratorySpTbl msLaboratorySpTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private MasterTestParametersTbl masterTestParametersTbl;
	// private MasterTestgroupTbl masterTestgroupTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMatTestGroupSpId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterTestTbl masterTestTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialPanelSpId;
	private LabSampleMcTbl labSampleMcTbl;
	private MasterMethodologySpTbl masterMethodologySpTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String result;
	private String comments;
	private String remarks;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String authorizedBy;
	private Date authorizedDate;
	private Long authorization;
	private Long onHold;
	private String finalComments;
	private String finalRemarks;
	private String status;
	private Long deAuthorization;
	private Long reVerification;
	private Long isImageLoaded;
	private Long isSensitiveResult;
	private Long printCount;
	private String prefixType;
	private String orderId;
	private String barcodeId;
	private String manualResult;
	private String machineName;
	private String resultStatus;
	private String sampleStatus;
	private UserProfilesTbl userProfilesTblByUserAuthorizedBy;
	private UserProfilesTbl userProfilesTblByUserGeneratedBy;
	private byte[] image1;
	private byte[] image2;
	private Vector formFiles = new Vector();
	private Vector formFiles2 = new Vector();
	//imageUploads
    private Byte microcheck ;
	// Extra
	private String previousResult;
	private String previousDate ;
	private String preResultId;
	private Byte preResultMicroCheck;
	private ArrayList<ParametersValueTbl> paramValuesList = null;
	private ArrayList<LabOrganResultTbl> organAntiResultList = null;
	private ArrayList<MasterDepartmentTbl> deptList;
	// Property accessors
	private Double rank;
	private String resultType;
	//Second level auth
	private UserProfilesTbl userProfilesTblByUserSecondAuthBy;
	private String secondAuthBy;
	private Date secondAuthDate;
	private Date secondAuthTime;
	//ammendum
	private String ammendumResult;
	private UserProfilesTbl userProfilesTblByUserAmmendumBy;
	private String ammendumBy;
	private Date ammendumTime;
	//Extra for report
	private String mtposmara;
	private Integer deptIDprint;
	//Pstatus
	private String pstatus;
	private String employeeName;
	private String printIssuedTo;
	private String specimen;
	private String impression;
	private String isRecord;
	private String recordedBy;
	private String isVerified;
	private String cancelResult;
	private String cancelBy;
	private Long isOutsourcedReport;
	private Date authTime;
	private Date emerDateTime;
	private String sampleType;
	private Long critical;
	private Byte secLevAuthCheck;
	private String interpretation;
	public String getInterpretation() {
		return interpretation;
	}

	public void setInterpretation(String interpretation) {
		this.interpretation = interpretation;
	}
	
	public String getIsVerified() {
		return isVerified;
	}

	public void setIsVerified(String isVerified) {
		this.isVerified = isVerified;
	}

	//histo status
	private String histoPStatus;

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getPstatus() {
		return pstatus;
	}

	public void setPstatus(String pstatus) {
		this.pstatus = pstatus;
	}

	public Double getRank() {
		return rank;
	}

	public void setRank(Double rank) {
		this.rank = rank;
	}

	public byte[] getImage1() {
		return image1;
	}

	public void setImage1(byte[] image1) {
		this.image1 = image1;
	}

	public byte[] getImage2() {
		return image2;
	}

	public void setImage2(byte[] image2) {
		this.image2 = image2;
	}

	public Vector getUploads() {
		return this.formFiles;
	}

	public void setUploads(int iIndex, FormFile formFile) {
		this.formFiles.add(formFile);
	}
   
	public Vector getImageUploads() {
		return this.formFiles2;
	}

	public void setImageUploads(int iIndex, FormFile formFile) {
		this.formFiles2.add(formFile);
	}
	public LabTestTbl getLabTestTbl() {
		return this.labTestTbl;
	}

	public Long getResultId() {
		return resultId;
	}

	public void setResultId(Long resultId) {
		this.resultId = resultId;
	}

	public void setLabTestTbl(LabTestTbl labTestTbl) {
		this.labTestTbl = labTestTbl;
	}

	public MsLaboratorySpTbl getMsLaboratorySpTbl() {
		return this.msLaboratorySpTbl;
	}

	public void setMsLaboratorySpTbl(MsLaboratorySpTbl msLaboratorySpTbl) {
		this.msLaboratorySpTbl = msLaboratorySpTbl;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public MasterTestParametersTbl getMasterTestParametersTbl() {
		return this.masterTestParametersTbl;
	}

	public void setMasterTestParametersTbl(
			MasterTestParametersTbl masterTestParametersTbl) {
		this.masterTestParametersTbl = masterTestParametersTbl;
	}

	/*
	 * public MasterTestgroupTbl getMasterTestgroupTbl() { return
	 * this.masterTestgroupTbl; }
	 * 
	 * public void setMasterTestgroupTbl(MasterTestgroupTbl masterTestgroupTbl)
	 * { this.masterTestgroupTbl = masterTestgroupTbl; }
	 */
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMatTestGroupSpId() {
		return this.msMatServiceHeaderSpTblByMatTestGroupSpId;
	}

	public void setMsMatServiceHeaderSpTblByMatTestGroupSpId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMatTestGroupSpId) {
		this.msMatServiceHeaderSpTblByMatTestGroupSpId = msMatServiceHeaderSpTblByMatTestGroupSpId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterTestTbl getMasterTestTbl() {
		return this.masterTestTbl;
	}

	public void setMasterTestTbl(MasterTestTbl masterTestTbl) {
		this.masterTestTbl = masterTestTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMaterialPanelSpId() {
		return this.msMatServiceHeaderSpTblByMaterialPanelSpId;
	}

	public void setMsMatServiceHeaderSpTblByMaterialPanelSpId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialPanelSpId) {
		this.msMatServiceHeaderSpTblByMaterialPanelSpId = msMatServiceHeaderSpTblByMaterialPanelSpId;
	}

	public MasterMethodologySpTbl getMasterMethodologySpTbl() {
		return this.masterMethodologySpTbl;
	}

	public void setMasterMethodologySpTbl(
			MasterMethodologySpTbl masterMethodologySpTbl) {
		this.masterMethodologySpTbl = masterMethodologySpTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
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

	public String getAuthorizedBy() {
		return this.authorizedBy;
	}

	public void setAuthorizedBy(String authorizedBy) {
		this.authorizedBy = authorizedBy;
	}

	public Long getAuthorization() {
		return this.authorization;
	}

	public void setAuthorization(Long authorization) {
		this.authorization = authorization;
	}

	public Long getOnHold() {
		return this.onHold;
	}

	public void setOnHold(Long onHold) {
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

	public Long getDeAuthorization() {
		return this.deAuthorization;
	}

	public void setDeAuthorization(Long deAuthorization) {
		this.deAuthorization = deAuthorization;
	}

	public Long getReVerification() {
		return this.reVerification;
	}

	public void setReVerification(Long reVerification) {
		this.reVerification = reVerification;
	}

	public Long getIsImageLoaded() {
		return this.isImageLoaded;
	}

	public void setIsImageLoaded(Long isImageLoaded) {
		this.isImageLoaded = isImageLoaded;
	}

	public Long getIsSensitiveResult() {
		return this.isSensitiveResult;
	}

	public void setIsSensitiveResult(Long isSensitiveResult) {
		this.isSensitiveResult = isSensitiveResult;
	}

	public Long getPrintCount() {
		return this.printCount;
	}

	public void setPrintCount(Long printCount) {
		this.printCount = printCount;
	}

	public String getPrefixType() {
		return this.prefixType;
	}

	public void setPrefixType(String prefixType) {
		this.prefixType = prefixType;
	}

	public String getOrderId() {
		return this.orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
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

	public ArrayList<ParametersValueTbl> getParamValuesList() {
		return paramValuesList;
	}

	public void setParamValuesList(ArrayList<ParametersValueTbl> paramValuesList) {
		this.paramValuesList = paramValuesList;
	}

	public LabSampleMcTbl getLabSampleMcTbl() {
		return labSampleMcTbl;
	}

	public void setLabSampleMcTbl(LabSampleMcTbl labSampleMcTbl) {
		this.labSampleMcTbl = labSampleMcTbl;
	}

	public String getPreviousResult() {
		return previousResult;
	}

	public void setPreviousResult(String previousResult) {
		this.previousResult = previousResult;
	}

	public UserProfilesTbl getUserProfilesTblByUserAuthorizedBy() {
		return userProfilesTblByUserAuthorizedBy;
	}

	public void setUserProfilesTblByUserAuthorizedBy(
			UserProfilesTbl userProfilesTblByUserAuthorizedBy) {
		this.userProfilesTblByUserAuthorizedBy = userProfilesTblByUserAuthorizedBy;
	}

	public UserProfilesTbl getUserProfilesTblByUserGeneratedBy() {
		return userProfilesTblByUserGeneratedBy;
	}


	public void setUserProfilesTblByUserGeneratedBy(
			UserProfilesTbl userProfilesTblByUserGeneratedBy) {
		this.userProfilesTblByUserGeneratedBy = userProfilesTblByUserGeneratedBy;
	}

	public ArrayList<MasterDepartmentTbl> getDeptList() {
		return deptList;
	}

	public void setDeptList(ArrayList<MasterDepartmentTbl> deptList) {
		this.deptList = deptList;
	}

	public String getPreviousDate() {
		return previousDate;
	}

	public void setPreviousDate(String previousDate) {
		this.previousDate = previousDate;
	}

	public Byte getMicrocheck() {
		return microcheck;
	}

	public void setMicrocheck(Byte microcheck) {
		this.microcheck = microcheck;
	}

	public ArrayList<LabOrganResultTbl> getOrganAntiResultList() {
		return organAntiResultList;
	}

	public void setOrganAntiResultList(
			ArrayList<LabOrganResultTbl> organAntiResultList) {
		this.organAntiResultList = organAntiResultList;
	}

	public String getResultType() {
		return resultType;
	}

	public void setResultType(String resultType) {
		this.resultType = resultType;
	}

	public UserProfilesTbl getUserProfilesTblByUserSecondAuthBy() {
		return userProfilesTblByUserSecondAuthBy;
	}

	public void setUserProfilesTblByUserSecondAuthBy(
			UserProfilesTbl userProfilesTblByUserSecondAuthBy) {
		this.userProfilesTblByUserSecondAuthBy = userProfilesTblByUserSecondAuthBy;
	}

	public String getSecondAuthBy() {
		return secondAuthBy;
	}

	public void setSecondAuthBy(String secondAuthBy) {
		this.secondAuthBy = secondAuthBy;
	}

	public Date getSecondAuthDate() {
		return secondAuthDate;
	}

	public void setSecondAuthDate(Date secondAuthDate) {
		this.secondAuthDate = secondAuthDate;
	}

	public Date getSecondAuthTime() {
		return secondAuthTime;
	}

	public void setSecondAuthTime(Date secondAuthTime) {
		this.secondAuthTime = secondAuthTime;
	}

	public String getMtposmara() {
		return mtposmara;
	}

	public void setMtposmara(String mtposmara) {
		this.mtposmara = mtposmara;
	}

	public Integer getDeptIDprint() {
		return deptIDprint;
	}

	public void setDeptIDprint(Integer deptIDprint) {
		this.deptIDprint = deptIDprint;
	}

	public String getAmmendumResult() {
		return ammendumResult;
	}

	public void setAmmendumResult(String ammendumResult) {
		this.ammendumResult = ammendumResult;
	}

	public UserProfilesTbl getUserProfilesTblByUserAmmendumBy() {
		return userProfilesTblByUserAmmendumBy;
	}

	public void setUserProfilesTblByUserAmmendumBy(
			UserProfilesTbl userProfilesTblByUserAmmendumBy) {
		this.userProfilesTblByUserAmmendumBy = userProfilesTblByUserAmmendumBy;
	}

	public String getAmmendumBy() {
		return ammendumBy;
	}

	public void setAmmendumBy(String ammendumBy) {
		this.ammendumBy = ammendumBy;
	}

	public Date getAmmendumTime() {
		return ammendumTime;
	}

	public void setAmmendumTime(Date ammendumTime) {
		this.ammendumTime = ammendumTime;
	}

	public String getSampleStatus() {
		return sampleStatus;
	}

	public void setSampleStatus(String sampleStatus) {
		this.sampleStatus = sampleStatus;
	}

	public String getPrintIssuedTo() {
		return printIssuedTo;
	}

	public void setPrintIssuedTo(String printIssuedTo) {
		this.printIssuedTo = printIssuedTo;
	}

	public String getPreResultId() {
		return preResultId;
	}

	public void setPreResultId(String preResultId) {
		this.preResultId = preResultId;
	}

	public Byte getPreResultMicroCheck() {
		return preResultMicroCheck;
	}

	public void setPreResultMicroCheck(Byte preResultMicroCheck) {
		this.preResultMicroCheck = preResultMicroCheck;
	}

	public String getHistoPStatus() {
		return histoPStatus;
	}

	public void setHistoPStatus(String histoPStatus) {
		this.histoPStatus = histoPStatus;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getFinalRemarks() {
		return finalRemarks;
	}

	public void setFinalRemarks(String finalRemarks) {
		this.finalRemarks = finalRemarks;
	}

	public String getSpecimen() {
		return specimen;
	}

	public void setSpecimen(String specimen) {
		this.specimen = specimen;
	}

	public String getImpression() {
		return impression;
	}

	public void setImpression(String impression) {
		this.impression = impression;
	}

	public String getIsRecord() {
		return isRecord;
	}

	public void setIsRecord(String isRecord) {
		this.isRecord = isRecord;
	}

	public String getRecordedBy() {
		return recordedBy;
	}

	public void setRecordedBy(String recordedBy) {
		this.recordedBy = recordedBy;
	}

	public String getCancelResult() {
		return cancelResult;
	}
	public void setCancelResult(String cancelResult) {
		this.cancelResult = cancelResult;
	}

	public String getCancelBy() {
		return cancelBy;
	}

	public void setCancelBy(String cancelBy) {
		this.cancelBy = cancelBy;
	}

	public Date getAuthorizedDate() {
		return authorizedDate;
	}

	public void setAuthorizedDate(Date authorizedDate) {
		this.authorizedDate = authorizedDate;
	}

	public Long getIsOutsourcedReport() {
		return isOutsourcedReport;
	}

	public void setIsOutsourcedReport(Long isOutsourcedReport) {
		this.isOutsourcedReport = isOutsourcedReport;
	}

	public Date getAuthTime() {
		return authTime;
	}

	public void setAuthTime(Date authTime) {
		this.authTime = authTime;
	}

	public Date getEmerDateTime() {
		return emerDateTime;
	}

	public void setEmerDateTime(Date emerDateTime) {
		this.emerDateTime = emerDateTime;
	}

	public String getSampleType() {
		return sampleType;
	}

	public void setSampleType(String sampleType) {
		this.sampleType = sampleType;
	}

	public Long getCritical() {
		return critical;
	}

	public void setCritical(Long critical) {
		this.critical = critical;
	}

	public Byte getSecLevAuthCheck() {
		return secLevAuthCheck;
	}

	public void setSecLevAuthCheck(Byte secLevAuthCheck) {
		this.secLevAuthCheck = secLevAuthCheck;
	}
	
	
	/*public String getCancelSuccess() {
		return cancelSuccess;
	}

	public void setCancelSuccess(String cancelSuccess) {
		this.cancelSuccess = cancelSuccess;
	}*/

}