package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterLocationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class FABIssueToLocationTbl extends ActionForm implements java.io.Serializable {

	// Fields

    private Integer fabIssueLocationId;
	private FABLocationTbl fabNo;
    private Date receivedDate;
    private String receivedBy;
    private Date issuedDate;
    private String issuedBy;
    private String fabLocation;
    
    
	public String getFabLocation() {
		return fabLocation;
	}
	public void setFabLocation(String fabLocation) {
		this.fabLocation = fabLocation;
	}
	
	public Integer getFabIssueLocationId() {
		return fabIssueLocationId;
	}
	public void setFabIssueLocationId(Integer fabIssueLocationId) {
		this.fabIssueLocationId = fabIssueLocationId;
	}
	public FABLocationTbl getFabNo() {
		return fabNo;
	}
	public void setFabNo(FABLocationTbl fabNo) {
		this.fabNo = fabNo;
	}
	public Date getReceivedDate() {
		return receivedDate;
	}
	public void setReceivedDate(Date receivedDate) {
		this.receivedDate = receivedDate;
	}
	public String getReceivedBy() {
		return receivedBy;
	}
	public void setReceivedBy(String receivedBy) {
		this.receivedBy = receivedBy;
	}
	public Date getIssuedDate() {
		return issuedDate;
	}
	public void setIssuedDate(Date issuedDate) {
		this.issuedDate = issuedDate;
	}
	public String getIssuedBy() {
		return issuedBy;
	}
	public void setIssuedBy(String issuedBy) {
		this.issuedBy = issuedBy;
	} 
	
   
}