package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientPrescribeDrugsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientPrescribeDrugsTbl extends ActionForm implements java.io.Serializable  {

	// Fields

	private Long id;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByChangeMaterialServiceSpId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private EmpDetailsTbl empDetailsTblOnBehalfOrderBy;
	private MasterRouteTbl masterRouteTbl;
	private Integer digServiceMaterialId;
	private String digServiceMaterialDesc;
	private String digDurationUom;
	private String digDuration;
	private String durationUom;
	private String duration;
	private String dosage;
	private String dosageQuantity;
	private String processId;
	private String captureFrom;
	private String description;
	private Integer quantity;
	private Byte paymentFlag;
	private String comments;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;//newly added
	private Integer changeQuantity;//newly added
	private String pageId;
	private String reasonForChange;
	private String orderId;
	private String isDischargePrint;
	private String dosesPeriod;
	private String medInsts;
	// Added by srikar for delete drugs in op Prescription note
	private Byte isDeleted;


	public String getDosesPeriod() {
		return dosesPeriod;
	}

	public void setDosesPeriod(String dosesPeriod) {
		this.dosesPeriod = dosesPeriod;
	}

	public String getMedInsts() {
		return medInsts;
	}

	public void setMedInsts(String medInsts) {
		this.medInsts = medInsts;
	}

	//Used for pharmacy worklist
	private String drugName;
	

	// Constructors

	/** default constructor */
	public PatientPrescribeDrugsTbl() {
	}

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	
	public MasterRouteTbl getMasterRouteTbl() {
		return masterRouteTbl;
	}

	public void setMasterRouteTbl(MasterRouteTbl masterRouteTbl) {
		this.masterRouteTbl = masterRouteTbl;
	}

	public String getDuration() {
		return this.duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public String getProcessId() {
		return this.processId;
	}

	public void setProcessId(String processId) {
		this.processId = processId;
	}

	public String getCaptureFrom() {
		return this.captureFrom;
	}

	public void setCaptureFrom(String captureFrom) {
		this.captureFrom = captureFrom;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDurationUom() {
		return durationUom;
	}

	public void setDurationUom(String durationUom) {
		this.durationUom = durationUom;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Byte getPaymentFlag() {
		return paymentFlag;
	}

	public void setPaymentFlag(Byte paymentFlag) {
		this.paymentFlag = paymentFlag;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getDrugName() {
		return drugName;
	}

	public void setDrugName(String drugName) {
		this.drugName = drugName;
	}

	public Integer getDigServiceMaterialId() {
		return digServiceMaterialId;
	}

	public void setDigServiceMaterialId(Integer digServiceMaterialId) {
		this.digServiceMaterialId = digServiceMaterialId;
	}

	public String getDigServiceMaterialDesc() {
		return digServiceMaterialDesc;
	}

	public void setDigServiceMaterialDesc(String digServiceMaterialDesc) {
		this.digServiceMaterialDesc = digServiceMaterialDesc;
	}

	public String getDigDurationUom() {
		return digDurationUom;
	}

	public void setDigDurationUom(String digDurationUom) {
		this.digDurationUom = digDurationUom;
	}

	public String getDigDuration() {
		return digDuration;
	}

	public void setDigDuration(String digDuration) {
		this.digDuration = digDuration;
	}

	public String getPageId() {
		return pageId;
	}

	public void setPageId(String pageId) {
		this.pageId = pageId;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId() {
		return msMatServiceHeaderSpTblByChangeMaterialServiceSpId;
	}

	public void setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByChangeMaterialServiceSpId) {
		this.msMatServiceHeaderSpTblByChangeMaterialServiceSpId = msMatServiceHeaderSpTblByChangeMaterialServiceSpId;
	}

	public Integer getChangeQuantity() {
		return changeQuantity;
	}

	public void setChangeQuantity(Integer changeQuantity) {
		this.changeQuantity = changeQuantity;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblOnBehalfOrderBy() {
		return empDetailsTblOnBehalfOrderBy;
	}

	public void setEmpDetailsTblOnBehalfOrderBy(
			EmpDetailsTbl empDetailsTblOnBehalfOrderBy) {
		this.empDetailsTblOnBehalfOrderBy = empDetailsTblOnBehalfOrderBy;
	}

	public String getDosage() {
		return dosage;
	}

	public void setDosage(String dosage) {
		this.dosage = dosage;
	}

	public String getDosageQuantity() {
		return dosageQuantity;
	}

	public void setDosageQuantity(String dosageQuantity) {
		this.dosageQuantity = dosageQuantity;
	}

	public String getReasonForChange() {
		return reasonForChange;
	}

	public void setReasonForChange(String reasonForChange) {
		this.reasonForChange = reasonForChange;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getIsDischargePrint() {
		return isDischargePrint;
	}

	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}

	public Byte getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Byte isDeleted) {
		this.isDeleted = isDeleted;
	}
	
    
	
}