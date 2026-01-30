package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * LabSampleTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class LabSampleMcTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long sampleId;
	private DonorDetailsTbl donorDetailsTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private MsLaboratorySpTbl msLaboratorySpTbl;//no
	private EmpDetailsTbl empDetailsTbl;
	private EmpDetailsTbl empDetailsTblForPStaus;
	private MasterCollectionRouteTbl masterCollectionRouteTbl;
	private MasterContainerTypeTbl masterContainerTypeTbl;
	private MasterTestTbl masterTestTbl;
	private MasterCollectionMethodTbl masterCollectionMethodTbl;//no
	private MasterCollectionSiteTbl masterCollectionSiteTbl;
	private MasterSpecimenSpTbl masterSpecimenSpTbl;//no
	//private MasterTestgroupTbl masterTestgroupTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterVendorTbl masterVendorTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterTestParametersTbl masterTestParametersTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblGroup;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblPanel;
	private String orderID	;
	private String barcodeID;
	private Date dateOfCollection;
	private Date timeOfCollection;
	private String volumeRequried;
	private String priority;
	private boolean consentTaken;
	private String remarks;
	private boolean fasting;
	private Integer fastingHours;
	private String volumeCollected;
	private boolean isAcknowledged;
	private boolean isOutsource;
	private boolean isRejected;
	private String reasonForRejection;
	private Set labResultTbls = new HashSet(0);
	private Set labTestTbls = new HashSet(0);
	private Set labUploadImagesTbls = new HashSet(0);
	private byte[] barcodeImage;
	private Date dateOfAck;
	private Date dateOfRej;
	private String sampleCollectedBy;
	private String acknowledgedBy;
	private String sampleCollectRemarks;
	private String rejectedBy;
	private String pstatus;
	
	//extra fields added for lab save
	private String test_group_ID="";
	private String testID = "";
	private String labUniqueVal;
	// Added by Sunayana Mehar
	private LabSampleRejReasonTbl labSampleRejReasonTbl;
	
	
	
	public String getTest_group_ID() {
		return test_group_ID;
	}
	private Double rank;
	public Double getRank() {
		return rank;
	}

	public void setRank(Double rank) {
		this.rank = rank;
	}
	public void setTest_group_ID(String test_group_ID) {
		this.test_group_ID = test_group_ID;
	}

	public String getTestID() {
		return testID;
	}

	public void setTestID(String testID) {
		this.testID = testID;
	}

	private String uniqueID="";

	// Constructors

	public String getUniqueID() {
		return uniqueID;
	}

	public void setUniqueID(String uniqueID) {
		this.uniqueID = uniqueID;
	}        

	public Long getSampleId() {
		return sampleId;
	}

	public void setSampleId(Long sampleId) {
		this.sampleId = sampleId;
	}

	public DonorDetailsTbl getDonorDetailsTbl() {
		return this.donorDetailsTbl;
	}

	public void setDonorDetailsTbl(DonorDetailsTbl donorDetailsTbl) {
		this.donorDetailsTbl = donorDetailsTbl;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

	public MsLaboratorySpTbl getMsLaboratorySpTbl() {
		return this.msLaboratorySpTbl;
	}

	public void setMsLaboratorySpTbl(MsLaboratorySpTbl msLaboratorySpTbl) {
		this.msLaboratorySpTbl = msLaboratorySpTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public MasterCollectionRouteTbl getMasterCollectionRouteTbl() {
		return this.masterCollectionRouteTbl;
	}

	public void setMasterCollectionRouteTbl(
			MasterCollectionRouteTbl masterCollectionRouteTbl) {
		this.masterCollectionRouteTbl = masterCollectionRouteTbl;
	}

	public MasterContainerTypeTbl getMasterContainerTypeTbl() {
		return this.masterContainerTypeTbl;
	}

	public void setMasterContainerTypeTbl(
			MasterContainerTypeTbl masterContainerTypeTbl) {
		this.masterContainerTypeTbl = masterContainerTypeTbl;
	}

	public MasterTestTbl getMasterTestTbl() {
		return this.masterTestTbl;
	}

	public void setMasterTestTbl(MasterTestTbl masterTestTbl) {
		this.masterTestTbl = masterTestTbl;
	}

	public MasterCollectionMethodTbl getMasterCollectionMethodTbl() {
		return this.masterCollectionMethodTbl;
	}

	public void setMasterCollectionMethodTbl(
			MasterCollectionMethodTbl masterCollectionMethodTbl) {
		this.masterCollectionMethodTbl = masterCollectionMethodTbl;
	}

	public MasterCollectionSiteTbl getMasterCollectionSiteTbl() {
		return this.masterCollectionSiteTbl;
	}

	public void setMasterCollectionSiteTbl(
			MasterCollectionSiteTbl masterCollectionSiteTbl) {
		this.masterCollectionSiteTbl = masterCollectionSiteTbl;
	}

	public MasterSpecimenSpTbl getMasterSpecimenSpTbl() {
		return this.masterSpecimenSpTbl;
	}

	public void setMasterSpecimenSpTbl(MasterSpecimenSpTbl masterSpecimenSpTbl) {
		this.masterSpecimenSpTbl = masterSpecimenSpTbl;
	}

	/*public MasterTestgroupTbl getMasterTestgroupTbl() {
		return this.masterTestgroupTbl;
	}

	public void setMasterTestgroupTbl(MasterTestgroupTbl masterTestgroupTbl) {
		this.masterTestgroupTbl = masterTestgroupTbl;
	}*/

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterVendorTbl getMasterVendorTbl() {
		return this.masterVendorTbl;
	}

	public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
		this.masterVendorTbl = masterVendorTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public Date getDateOfCollection() {
		return this.dateOfCollection;
	}

	public void setDateOfCollection(Date dateOfCollection) {
		this.dateOfCollection = dateOfCollection;
	}

	public Date getTimeOfCollection() {
		return this.timeOfCollection;
	}

	public void setTimeOfCollection(Date timeOfCollection) {
		this.timeOfCollection = timeOfCollection;
	}

	public String getVolumeRequried() {
		return this.volumeRequried;
	}

	public void setVolumeRequried(String volumeRequried) {
		this.volumeRequried = volumeRequried;
	}

	public String getPriority() {
		return this.priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public boolean getConsentTaken() {
		return this.consentTaken;
	}

	public void setConsentTaken(boolean consentTaken) {
		this.consentTaken = consentTaken;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public boolean getFasting() {
		return this.fasting;
	}

	public void setFasting(boolean fasting) {
		this.fasting = fasting;
	}

	public Integer getFastingHours() {
		return this.fastingHours;
	}

	public void setFastingHours(Integer fastingHours) {
		this.fastingHours = fastingHours;
	}

	public String getVolumeCollected() {
		return this.volumeCollected;
	}

	public void setVolumeCollected(String volumeCollected) {
		this.volumeCollected = volumeCollected;
	}

	public boolean getIsAcknowledged() {
		return this.isAcknowledged;
	}

	public void setIsAcknowledged(boolean isAcknowledged) {
		this.isAcknowledged = isAcknowledged;
	}

	public boolean getIsOutsource() {
		return this.isOutsource;
	}

	public void setIsOutsource(boolean isOutsource) {
		this.isOutsource = isOutsource;
	}

	public boolean getIsRejected() {
		return this.isRejected;
	}

	public void setIsRejected(boolean isRejected) {
		this.isRejected = isRejected;
	}
	public String getReasonForRejection() {
		return this.reasonForRejection;
	}

	public void setReasonForRejection(String reasonForRejection) {
		this.reasonForRejection = reasonForRejection;
	}

	public Set getLabResultTbls() {
		return this.labResultTbls;
	}

	public void setLabResultTbls(Set labResultTbls) {
		this.labResultTbls = labResultTbls;
	}

	public Set getLabTestTbls() {
		return this.labTestTbls;
	}

	public void setLabTestTbls(Set labTestTbls) {
		this.labTestTbls = labTestTbls;
	}

	public Set getLabUploadImagesTbls() {
		return this.labUploadImagesTbls;
	}

	public void setLabUploadImagesTbls(Set labUploadImagesTbls) {
		this.labUploadImagesTbls = labUploadImagesTbls;
	}

	public byte[] getBarcodeImage() {
		return barcodeImage;
	}

	public void setBarcodeImage(byte[] barcodeImage) {
		this.barcodeImage = barcodeImage;
	}

	public Date getDateOfAck() {
		return dateOfAck;
	}

	public void setDateOfAck(Date dateOfAck) {
		this.dateOfAck = dateOfAck;
	}

	public Date getDateOfRej() {
		return dateOfRej;
	}

	public void setDateOfRej(Date dateOfRej) {
		this.dateOfRej = dateOfRej;
	}

	public MasterTestParametersTbl getMasterTestParametersTbl() {
		return masterTestParametersTbl;
	}

	public void setMasterTestParametersTbl(
			MasterTestParametersTbl masterTestParametersTbl) {
		this.masterTestParametersTbl = masterTestParametersTbl;
	}

	
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblGroup() {
		return msMatServiceHeaderSpTblGroup;
	}

	public void setMsMatServiceHeaderSpTblGroup(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblGroup) {
		this.msMatServiceHeaderSpTblGroup = msMatServiceHeaderSpTblGroup;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblPanel() {
		return msMatServiceHeaderSpTblPanel;
	}

	public void setMsMatServiceHeaderSpTblPanel(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblPanel) {
		this.msMatServiceHeaderSpTblPanel = msMatServiceHeaderSpTblPanel;
	}

	public String getOrderID() {
		return orderID;
	}

	public void setOrderID(String orderID) {
		this.orderID = orderID;
	}

	public String getBarcodeID() {
		return barcodeID;
	}

	public void setBarcodeID(String barcodeID) {
		this.barcodeID = barcodeID;
	}

	public String getSampleCollectedBy() {
		return sampleCollectedBy;
	}

	public void setSampleCollectedBy(String sampleCollectedBy) {
		this.sampleCollectedBy = sampleCollectedBy;
	}

	public String getAcknowledgedBy() {
		return acknowledgedBy;
	}

	public void setAcknowledgedBy(String acknowledgedBy) {
		this.acknowledgedBy = acknowledgedBy;
	}
	
	public String getSampleCollectRemarks() {
		return this.sampleCollectRemarks;
	}
	public void setSampleCollectRemarks(String sampleCollectRemarks) {
		this.sampleCollectRemarks = sampleCollectRemarks;
	}

	public String getRejectedBy() {
		return rejectedBy;
	}

	public void setRejectedBy(String rejectedBy) {
		this.rejectedBy = rejectedBy;
	}

	public EmpDetailsTbl getEmpDetailsTblForPStaus() {
		return empDetailsTblForPStaus;
	}

	public void setEmpDetailsTblForPStaus(EmpDetailsTbl empDetailsTblForPStaus) {
		this.empDetailsTblForPStaus = empDetailsTblForPStaus;
	}

	public String getPstatus() {
		return pstatus;
	}

	public void setPstatus(String pstatus) {
		this.pstatus = pstatus;
	}

	public LabSampleRejReasonTbl getLabSampleRejReasonTbl() {
		return labSampleRejReasonTbl;
	}

	public void setLabSampleRejReasonTbl(LabSampleRejReasonTbl labSampleRejReasonTbl) {
		this.labSampleRejReasonTbl = labSampleRejReasonTbl;
	}

	public String getLabUniqueVal() {
		return labUniqueVal;
	}

	public void setLabUniqueVal(String labUniqueVal) {
		this.labUniqueVal = labUniqueVal;
	}
}