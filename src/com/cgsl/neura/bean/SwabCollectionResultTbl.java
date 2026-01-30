package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class SwabCollectionResultTbl  extends ActionForm {
	
	private Integer swabCollectionResultId;
	private SwabCollectionHeaderTbl swabCollectionHeaderTbl;
	private String investArea;
	private Date investDate;
	private String investDoneBy;
	private MasterOrganisumTbl  masterOrganisumTbl ;
	private String description;
	private String recomendAction;
	private String actionTakenBy;
	private Date  actionTakeDate; 
	private String resultRemarks;
	private Byte approvedFlag;
	private  String approvedBy;
	private Date approvedDateTime;
	private String disapprovedBy; 
	private Date disapprovedDateTime;
	public Integer getSwabCollectionResultId() {
		return swabCollectionResultId;
	}
	public void setSwabCollectionResultId(Integer swabCollectionResultId) {
		this.swabCollectionResultId = swabCollectionResultId;
	}
	public SwabCollectionHeaderTbl getSwabCollectionHeaderTbl() {
		return swabCollectionHeaderTbl;
	}
	public void setSwabCollectionHeaderTbl(
			SwabCollectionHeaderTbl swabCollectionHeaderTbl) {
		this.swabCollectionHeaderTbl = swabCollectionHeaderTbl;
	}
	public String getInvestArea() {
		return investArea;
	}
	public void setInvestArea(String investArea) {
		this.investArea = investArea;
	}
	public Date getInvestDate() {
		return investDate;
	}
	public void setInvestDate(Date investDate) {
		this.investDate = investDate;
	}
	public String getInvestDoneBy() {
		return investDoneBy;
	}
	public void setInvestDoneBy(String investDoneBy) {
		this.investDoneBy = investDoneBy;
	}
	public MasterOrganisumTbl getMasterOrganisumTbl() {
		return masterOrganisumTbl;
	}
	public void setMasterOrganisumTbl(MasterOrganisumTbl masterOrganisumTbl) {
		this.masterOrganisumTbl = masterOrganisumTbl;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getRecomendAction() {
		return recomendAction;
	}
	public void setRecomendAction(String recomendAction) {
		this.recomendAction = recomendAction;
	}
	public String getActionTakenBy() {
		return actionTakenBy;
	}
	public void setActionTakenBy(String actionTakenBy) {
		this.actionTakenBy = actionTakenBy;
	}
	public Date getActionTakeDate() {
		return actionTakeDate;
	}
	public void setActionTakeDate(Date actionTakeDate) {
		this.actionTakeDate = actionTakeDate;
	}
	public String getResultRemarks() {
		return resultRemarks;
	}
	public void setResultRemarks(String resultRemarks) {
		this.resultRemarks = resultRemarks;
	}
	public Byte getApprovedFlag() {
		return approvedFlag;
	}
	public void setApprovedFlag(Byte approvedFlag) {
		this.approvedFlag = approvedFlag;
	}
	public String getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	public Date getApprovedDateTime() {
		return approvedDateTime;
	}
	public void setApprovedDateTime(Date approvedDateTime) {
		this.approvedDateTime = approvedDateTime;
	}
	public String getDisapprovedBy() {
		return disapprovedBy;
	}
	public void setDisapprovedBy(String disapprovedBy) {
		this.disapprovedBy = disapprovedBy;
	}
	public Date getDisapprovedDateTime() {
		return disapprovedDateTime;
	}
	public void setDisapprovedDateTime(Date disapprovedDateTime) {
		this.disapprovedDateTime = disapprovedDateTime;
	}
	
	

}
