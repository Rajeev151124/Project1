package com.cgsl.neura.bean;

import java.util.Date;

/**
 * GeneralOrderConsumptionTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class GeneralOrderConsumptionTbl implements java.io.Serializable {

	// Fields

	private Long orderId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByProcedureId;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private MasterStoreTbl masterStoreTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialServiceSpId;
	private String procedureName;
	private String uom;
	private String batchNo;
	private String plant;
	private Long qtyOnHand;
	private Date mfgDate;
	private Date expDate;
	private Float mrp;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Long requiredQty;
	private Long returnQty;
	private String returnedBy;
	private Date returnedDate;
	private String setCaptureFrom;
	private String orderedRemarks;
	private String returnRemarks;
	private String movtype;
	private MasterGstTaxTbl cgstTaxId;
	private MasterGstTaxTbl sgstTaxId;
	private MasterGstTaxTbl igstTaxId;
	private Double cgstItemAmt;
	private Double sgstItemAmt;
	private Double igstItemAmt;
	private Double rateWiseAmt;

	// Property accessors

	public Long getOrderId() {
		return this.orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByProcedureId() {
		return this.msMatServiceHeaderSpTblByProcedureId;
	}

	public void setMsMatServiceHeaderSpTblByProcedureId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByProcedureId) {
		this.msMatServiceHeaderSpTblByProcedureId = msMatServiceHeaderSpTblByProcedureId;
	}
	
	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}
	
	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}
	
	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}
	
	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMaterialServiceSpId() {
		return this.msMatServiceHeaderSpTblByMaterialServiceSpId;
	}

	public void setMsMatServiceHeaderSpTblByMaterialServiceSpId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMaterialServiceSpId) {
		this.msMatServiceHeaderSpTblByMaterialServiceSpId = msMatServiceHeaderSpTblByMaterialServiceSpId;
	}

	public String getProcedureName() {
		return this.procedureName;
	}

	public void setProcedureName(String procedureName) {
		this.procedureName = procedureName;
	}

	public String getUom() {
		return this.uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public String getPlant() {
		return this.plant;
	}

	public void setPlant(String plant) {
		this.plant = plant;
	}

	public Long getQtyOnHand() {
		return this.qtyOnHand;
	}

	public void setQtyOnHand(Long qtyOnHand) {
		this.qtyOnHand = qtyOnHand;
	}

	public Date getMfgDate() {
		return this.mfgDate;
	}

	public void setMfgDate(Date mfgDate) {
		this.mfgDate = mfgDate;
	}

	public Date getExpDate() {
		return this.expDate;
	}

	public void setExpDate(Date expDate) {
		this.expDate = expDate;
	}

	public Float getMrp() {
		return this.mrp;
	}

	public void setMrp(Float mrp) {
		this.mrp = mrp;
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

	public Long getRequiredQty() {
		return this.requiredQty;
	}

	public void setRequiredQty(Long requiredQty) {
		this.requiredQty = requiredQty;
	}

	public Long getReturnQty() {
		return this.returnQty;
	}

	public void setReturnQty(Long returnQty) {
		this.returnQty = returnQty;
	}

	public String getSetCaptureFrom() {
		return this.setCaptureFrom;
	}

	public void setSetCaptureFrom(String setCaptureFrom) {
		this.setCaptureFrom = setCaptureFrom;
	}
	public String getOrderedRemarks() {
		return this.orderedRemarks;
	}

	public void setOrderedRemarks(String orderedRemarks) {
		this.orderedRemarks = orderedRemarks;
	}

	public String getReturnRemarks() {
		return this.returnRemarks;
	}

	public void setReturnRemarks(String returnRemarks) {
		this.returnRemarks = returnRemarks;
	}

	public String getMovtype() {
		return this.movtype;
	}

	public void setMovtype(String movtype) {
		this.movtype = movtype;
	}

	public String getReturnedBy() {
		return returnedBy;
	}

	public void setReturnedBy(String returnedBy) {
		this.returnedBy = returnedBy;
	}

	public Date getReturnedDate() {
		return returnedDate;
	}

	public void setReturnedDate(Date returnedDate) {
		this.returnedDate = returnedDate;
	}

	public MasterGstTaxTbl getCgstTaxId() {
		return cgstTaxId;
	}

	public void setCgstTaxId(MasterGstTaxTbl cgstTaxId) {
		this.cgstTaxId = cgstTaxId;
	}

	public MasterGstTaxTbl getSgstTaxId() {
		return sgstTaxId;
	}

	public void setSgstTaxId(MasterGstTaxTbl sgstTaxId) {
		this.sgstTaxId = sgstTaxId;
	}

	public MasterGstTaxTbl getIgstTaxId() {
		return igstTaxId;
	}

	public void setIgstTaxId(MasterGstTaxTbl igstTaxId) {
		this.igstTaxId = igstTaxId;
	}

	public Double getCgstItemAmt() {
		return cgstItemAmt;
	}

	public void setCgstItemAmt(Double cgstItemAmt) {
		this.cgstItemAmt = cgstItemAmt;
	}

	public Double getSgstItemAmt() {
		return sgstItemAmt;
	}

	public void setSgstItemAmt(Double sgstItemAmt) {
		this.sgstItemAmt = sgstItemAmt;
	}

	public Double getIgstItemAmt() {
		return igstItemAmt;
	}

	public void setIgstItemAmt(Double igstItemAmt) {
		this.igstItemAmt = igstItemAmt;
	}

	public Double getRateWiseAmt() {
		return rateWiseAmt;
	}

	public void setRateWiseAmt(Double rateWiseAmt) {
		this.rateWiseAmt = rateWiseAmt;
	}
	
}