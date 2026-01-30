package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

public class FabIssueReportVO implements Serializable{
	
	String fabNo;
	String fabLocation;
	String receivedBy;
	String receivedDateTime;
	String issuedBy;
	String issuedDateTime;
	String location;
	
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getFabNo() {
		return fabNo;
	}
	public void setFabNo(String fabNo) {
		this.fabNo = fabNo;
	}
	public String getFabLocation() {
		return fabLocation;
	}
	public void setFabLocation(String fabLocation) {
		this.fabLocation = fabLocation;
	}
	public String getReceivedBy() {
		return receivedBy;
	}
	public void setReceivedBy(String receivedBy) {
		this.receivedBy = receivedBy;
	}
	
	public String getIssuedBy() {
		return issuedBy;
	}
	public void setIssuedBy(String issuedBy) {
		this.issuedBy = issuedBy;
	}
	
	public String getIssuedDateTime() {
		return issuedDateTime;
	}
	public void setIssuedDateTime(String issuedDateTime) {
		this.issuedDateTime = issuedDateTime;
	}
	public String getReceivedDateTime() {
		return receivedDateTime;
	}
	public void setReceivedDateTime(String receivedDateTime) {
		this.receivedDateTime = receivedDateTime;
	}
	

	
}