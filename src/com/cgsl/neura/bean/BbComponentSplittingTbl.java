package com.cgsl.neura.bean;

import java.sql.Timestamp;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * BbComponentSplittingTbl entity. @author MyEclipse Persistence Tools
 */

public class BbComponentSplittingTbl extends ActionForm {

	// Fields

	private Long compSplitId;
	private MasterReactionTypeTbl masterReactionTypeTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterRefridgeratorTbl masterRefridgeratorTbl;
	private MasterShelfTbl masterShelfTbl;
	private DonationDetailsTbl donationDetailsTbl;
	//private String donationId;
	private String shelf;
	private Date dateOfCollection;
	private Date dateOfExpiry;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Timestamp updatedDatetime;
	private Timestamp generatedTime;
	private Long quantity;
	private Long volume;
	private String status;
	private String discardReason;
	private String comments;
	private String reportedBy;
	private Date genDateForStkDiscard;
	private String discardedBy;
	private Set bloodBankCrossMatchTbls = new HashSet(0);
	private Set bloodBankIssueTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public BbComponentSplittingTbl() {
	}


	// Property accessors

	public Long getCompSplitId() {
		return this.compSplitId;
	}

	public void setCompSplitId(Long compSplitId) {
		this.compSplitId = compSplitId;
	}

	public MasterReactionTypeTbl getMasterReactionTypeTbl() {
		return this.masterReactionTypeTbl;
	}

	public void setMasterReactionTypeTbl(
			MasterReactionTypeTbl masterReactionTypeTbl) {
		this.masterReactionTypeTbl = masterReactionTypeTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public MasterRefridgeratorTbl getMasterRefridgeratorTbl() {
		return this.masterRefridgeratorTbl;
	}

	public void setMasterRefridgeratorTbl(
			MasterRefridgeratorTbl masterRefridgeratorTbl) {
		this.masterRefridgeratorTbl = masterRefridgeratorTbl;
	}

	public MasterShelfTbl getMasterShelfTbl() {
		return this.masterShelfTbl;
	}

	public void setMasterShelfTbl(MasterShelfTbl masterShelfTbl) {
		this.masterShelfTbl = masterShelfTbl;
	}


	public DonationDetailsTbl getDonationDetailsTbl() {
		return donationDetailsTbl;
	}


	public void setDonationDetailsTbl(DonationDetailsTbl donationDetailsTbl) {
		this.donationDetailsTbl = donationDetailsTbl;
	}


	public String getShelf() {
		return this.shelf;
	}

	public void setShelf(String shelf) {
		this.shelf = shelf;
	}

	public Date getDateOfCollection() {
		return this.dateOfCollection;
	}

	public void setDateOfCollection(Date dateOfCollection) {
		this.dateOfCollection = dateOfCollection;
	}

	public Date getDateOfExpiry() {
		return this.dateOfExpiry;
	}

	public void setDateOfExpiry(Date dateOfExpiry) {
		this.dateOfExpiry = dateOfExpiry;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Timestamp getUpdatedDatetime() {
		return this.updatedDatetime;
	}

	public void setUpdatedDatetime(Timestamp updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}

	public Timestamp getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Timestamp generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Long getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}

	/*public String getVolume() {
		return this.volume;
	}

	public void setVolume(String volume) {
		this.volume = volume;
	}*/
	
	public Long getVolume() {
		return volume;
	}


	public void setVolume(Long volume) {
		this.volume = volume;
	}

	public String getStatus() {
		return this.status;
	}


	public void setStatus(String status) {
		this.status = status;
	}

	public String getDiscardReason() {
		return this.discardReason;
	}

	public void setDiscardReason(String discardReason) {
		this.discardReason = discardReason;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getReportedBy() {
		return this.reportedBy;
	}

	public void setReportedBy(String reportedBy) {
		this.reportedBy = reportedBy;
	}

	public Set getBloodBankCrossMatchTbls() {
		return this.bloodBankCrossMatchTbls;
	}

	public void setBloodBankCrossMatchTbls(Set bloodBankCrossMatchTbls) {
		this.bloodBankCrossMatchTbls = bloodBankCrossMatchTbls;
	}

	public Set getBloodBankIssueTbls() {
		return this.bloodBankIssueTbls;
	}

	public void setBloodBankIssueTbls(Set bloodBankIssueTbls) {
		this.bloodBankIssueTbls = bloodBankIssueTbls;
	}


	public Date getGenDateForStkDiscard() {
		return genDateForStkDiscard;
	}

	public void setGenDateForStkDiscard(Date genDateForStkDiscard) {
		this.genDateForStkDiscard = genDateForStkDiscard;
	}

	public String getDiscardedBy() {
		return discardedBy;
	}

	public void setDiscardedBy(String discardedBy) {
		this.discardedBy = discardedBy;
	}

	
}