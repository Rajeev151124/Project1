package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterSetTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterSetTbl extends ActionForm {

	// Fields

	private Long setId;
	private String setCode;
	private String setDesc;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Date GeneratedTime;
	private MasterSterilizationTbl masterSterilizationTbl;
	private Set processingAutoclaveTbls = new HashSet(0);
	private Set inspectionAssemblyZoneTbls = new HashSet(0);
	private Set etoProcessingZoneTbls = new HashSet(0);
	private Set cssdRequestDetailsTbls = new HashSet(0);
	private Set cssdSendSetDetailsTbls = new HashSet(0);
	private Set decontaminationZoneTbls = new HashSet(0);
	private Set cssdStoreTbls = new HashSet(0);
	private Set masterItemTbls = new HashSet(0);
	private Set cssdMiscellaneousTbls = new HashSet(0);

	
	// Property accessors

	public Long getSetId() {
		return this.setId;
	}

	public void setSetId(Long setId) {
		this.setId = setId;
	}
	public String getSetCode() {
		return this.setCode;
	}

	public void setSetCode(String setCode) {
		this.setCode = setCode;
	}

	public String getSetDesc() {
		return this.setDesc;
	}

	public void setSetDesc(String setDesc) {
		this.setDesc = setDesc;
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
    
	public Date getGeneratedTime() {
		return GeneratedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		GeneratedTime = generatedTime;
	}

	public MasterSterilizationTbl getMasterSterilizationTbl() {
		return this.masterSterilizationTbl;
	}

	public void setMasterSterilizationTbl(
			MasterSterilizationTbl masterSterilizationTbl) {
		this.masterSterilizationTbl = masterSterilizationTbl;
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

	public Set getEtoProcessingZoneTbls() {
		return this.etoProcessingZoneTbls;
	}

	public void setEtoProcessingZoneTbls(Set etoProcessingZoneTbls) {
		this.etoProcessingZoneTbls = etoProcessingZoneTbls;
	}

	public Set getCssdRequestDetailsTbls() {
		return this.cssdRequestDetailsTbls;
	}

	public void setCssdRequestDetailsTbls(Set cssdRequestDetailsTbls) {
		this.cssdRequestDetailsTbls = cssdRequestDetailsTbls;
	}

	public Set getCssdSendSetDetailsTbls() {
		return this.cssdSendSetDetailsTbls;
	}

	public void setCssdSendSetDetailsTbls(Set cssdSendSetDetailsTbls) {
		this.cssdSendSetDetailsTbls = cssdSendSetDetailsTbls;
	}

	public Set getDecontaminationZoneTbls() {
		return this.decontaminationZoneTbls;
	}

	public void setDecontaminationZoneTbls(Set decontaminationZoneTbls) {
		this.decontaminationZoneTbls = decontaminationZoneTbls;
	}

	public Set getCssdStoreTbls() {
		return this.cssdStoreTbls;
	}

	public void setCssdStoreTbls(Set cssdStoreTbls) {
		this.cssdStoreTbls = cssdStoreTbls;
	}

	public Set getMasterItemTbls() {
		return this.masterItemTbls;
	}

	public void setMasterItemTbls(Set masterItemTbls) {
		this.masterItemTbls = masterItemTbls;
	}

	public Set getCssdMiscellaneousTbls() {
		return this.cssdMiscellaneousTbls;
	}

	public void setCssdMiscellaneousTbls(Set cssdMiscellaneousTbls) {
		this.cssdMiscellaneousTbls = cssdMiscellaneousTbls;
	}

}