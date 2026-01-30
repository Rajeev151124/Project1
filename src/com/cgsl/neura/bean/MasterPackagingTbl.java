package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * MasterPackagingTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPackagingTbl extends ActionForm {

	// Fields

	private Long packId;
	private String packCode;
	private String packDesc;
	private String validTo;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private String ipAddress;
	private Set cssdSendSetDetailsTbls = new HashSet(0);
	private Set etoProcessingZoneTbls = new HashSet(0);
	private Set processingAutoclaveTbls = new HashSet(0);
	private Set inspectionAssemblyZoneTbls = new HashSet(0);
	private Set cssdMiscellaneousTbls = new HashSet(0);

	


	// Property accessors

	public Long getPackId() {
		return this.packId;
	}

	public void setPackId(Long packId) {
		this.packId = packId;
	}

	public String getPackCode() {
		return this.packCode;
	}

	public void setPackCode(String packCode) {
		this.packCode = packCode;
	}

	public String getPackDesc() {
		return this.packDesc;
	}

	public void setPackDesc(String packDesc) {
		this.packDesc = packDesc;
	}

	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}
	
	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}

	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public Set getCssdSendSetDetailsTbls() {
		return this.cssdSendSetDetailsTbls;
	}

	public void setCssdSendSetDetailsTbls(Set cssdSendSetDetailsTbls) {
		this.cssdSendSetDetailsTbls = cssdSendSetDetailsTbls;
	}

	public Set getEtoProcessingZoneTbls() {
		return this.etoProcessingZoneTbls;
	}

	public void setEtoProcessingZoneTbls(Set etoProcessingZoneTbls) {
		this.etoProcessingZoneTbls = etoProcessingZoneTbls;
	}

	public Set getProcessingAutoclaveTbls() {
		return this.processingAutoclaveTbls;
	}

	public void setProcessingAutoclaveTbls(Set processingAutoclaveTbls) {
		this.processingAutoclaveTbls = processingAutoclaveTbls;
	}

	public Set getInspectionAssemblyZoneTbls() {
		return this.inspectionAssemblyZoneTbls;
	}

	public void setInspectionAssemblyZoneTbls(Set inspectionAssemblyZoneTbls) {
		this.inspectionAssemblyZoneTbls = inspectionAssemblyZoneTbls;
	}

	public Set getCssdMiscellaneousTbls() {
		return this.cssdMiscellaneousTbls;
	}

	public void setCssdMiscellaneousTbls(Set cssdMiscellaneousTbls) {
		this.cssdMiscellaneousTbls = cssdMiscellaneousTbls;
	}

}