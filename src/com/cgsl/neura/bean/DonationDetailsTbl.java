package com.cgsl.neura.bean;

import java.util.Date;
import org.apache.struts.action.ActionForm;
/**
 * DonationDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DonationDetailsTbl extends ActionForm {

	// Fields

	private Long donationId;
	private PreDonorDetailsTbl preDonorDetailsTbl;
	private MasterBloodVolTypeTbl masterBloodVolTypeTbl;
	private MasterBloodbagTypeTbl masterBloodbagTypeTbl;
	private MasterBloodReactionTbl masterBloodReactionTbl;
	private MasterBloodGroupTbl masterBloodGroupTbl;
	private EmpDetailsTbl empDetailsTbl;
	private DonorRegTbl donorRegTbl;
	private String reactionNotes;
	private String lotBatchNo;
	private Long tubeNo;
	private Date collectStartDate;
	private Date collectEndDate;
	private String isAnyReactionDurDon;
	private String remarks;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
    private String startTime;
    private String endTime;
	private String status;
	// Property accessors



	public PreDonorDetailsTbl getPreDonorDetailsTbl() {
		return this.preDonorDetailsTbl;
	}

	public Long getDonationId() {
		return donationId;
	}

	public void setDonationId(Long donationId) {
		this.donationId = donationId;
	}

	public void setPreDonorDetailsTbl(PreDonorDetailsTbl preDonorDetailsTbl) {
		this.preDonorDetailsTbl = preDonorDetailsTbl;
	}

	public MasterBloodVolTypeTbl getMasterBloodVolTypeTbl() {
		return this.masterBloodVolTypeTbl;
	}

	public void setMasterBloodVolTypeTbl(
			MasterBloodVolTypeTbl masterBloodVolTypeTbl) {
		this.masterBloodVolTypeTbl = masterBloodVolTypeTbl;
	}

	public MasterBloodbagTypeTbl getMasterBloodbagTypeTbl() {
		return this.masterBloodbagTypeTbl;
	}

	public void setMasterBloodbagTypeTbl(
			MasterBloodbagTypeTbl masterBloodbagTypeTbl) {
		this.masterBloodbagTypeTbl = masterBloodbagTypeTbl;
	}

	public MasterBloodReactionTbl getMasterBloodReactionTbl() {
		return this.masterBloodReactionTbl;
	}

	public void setMasterBloodReactionTbl(
			MasterBloodReactionTbl masterBloodReactionTbl) {
		this.masterBloodReactionTbl = masterBloodReactionTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public DonorRegTbl getDonorRegTbl() {
		return this.donorRegTbl;
	}

	public void setDonorRegTbl(DonorRegTbl donorRegTbl) {
		this.donorRegTbl = donorRegTbl;
	}

	public String getReactionNotes() {
		return this.reactionNotes;
	}

	public void setReactionNotes(String reactionNotes) {
		this.reactionNotes = reactionNotes;
	}


	public String getLotBatchNo() {
		return lotBatchNo;
	}

	public void setLotBatchNo(String lotBatchNo) {
		this.lotBatchNo = lotBatchNo;
	}

	public Long getTubeNo() {
		return this.tubeNo;
	}

	public void setTubeNo(Long tubeNo) {
		this.tubeNo = tubeNo;
	}

	public Date getCollectStartDate() {
		return this.collectStartDate;
	}

	public void setCollectStartDate(Date collectStartDate) {
		this.collectStartDate = collectStartDate;
	}

	public Date getCollectEndDate() {
		return this.collectEndDate;
	}

	public void setCollectEndDate(Date collectEndDate) {
		this.collectEndDate = collectEndDate;
	}

	public String getIsAnyReactionDurDon() {
		return this.isAnyReactionDurDon;
	}

	public void setIsAnyReactionDurDon(String isAnyReactionDurDon) {
		this.isAnyReactionDurDon = isAnyReactionDurDon;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedTime() {
		return this.updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}

	public String getStartTime() {
		return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getEndTime() {
		return endTime;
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

	public MasterBloodGroupTbl getMasterBloodGroupTbl() {
		return masterBloodGroupTbl;
	}

	public void setMasterBloodGroupTbl(MasterBloodGroupTbl masterBloodGroupTbl) {
		this.masterBloodGroupTbl = masterBloodGroupTbl;
	}

}