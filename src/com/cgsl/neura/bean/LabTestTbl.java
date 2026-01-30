package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * LabTestTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class LabTestTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String testRenderedId;
	private MsLaboratorySpTbl msLaboratorySpTbl;
	private MasterTestParametersTbl masterTestParametersTbl;
	private MasterTestgroupTbl masterTestgroupTbl;
	private MasterTestTbl masterTestTbl;
	private LabSampleTbl labSampleTbl;
	private MasterVendorTbl masterVendorTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private boolean acknowledgement;
	private String reasonForRejection;
	private boolean outsourcing;
	private boolean rejection;
	private boolean resultFlag;
	private Set labResultTbls = new HashSet(0);
	private Set labUploadImagesTbls = new HashSet(0);
        //extra fields added
	private String uniqueID="";
	private String testID = "";

	// Constructors

	public String getTestID() {
		return testID;
	}

	public void setTestID(String testID) {
		this.testID = testID;
	}

	public String getUniqueID() {
		return uniqueID;
	}

	public void setUniqueID(String uniqueID) {
		this.uniqueID = uniqueID;
	}

	// Constructors

	/** default constructor */
	public LabTestTbl() {
	}

	// Property accessors

	public String getTestRenderedId() {
		return this.testRenderedId;
	}

	public void setTestRenderedId(String testRenderedId) {
		this.testRenderedId = testRenderedId;
	}

	public MsLaboratorySpTbl getMsLaboratorySpTbl() {
		return this.msLaboratorySpTbl;
	}

	public void setMsLaboratorySpTbl(MsLaboratorySpTbl msLaboratorySpTbl) {
		this.msLaboratorySpTbl = msLaboratorySpTbl;
	}

	public MasterTestParametersTbl getMasterTestParametersTbl() {
		return this.masterTestParametersTbl;
	}

	public void setMasterTestParametersTbl(
			MasterTestParametersTbl masterTestParametersTbl) {
		this.masterTestParametersTbl = masterTestParametersTbl;
	}

	public MasterTestgroupTbl getMasterTestgroupTbl() {
		return this.masterTestgroupTbl;
	}

	public void setMasterTestgroupTbl(MasterTestgroupTbl masterTestgroupTbl) {
		this.masterTestgroupTbl = masterTestgroupTbl;
	}

	public MasterTestTbl getMasterTestTbl() {
		return this.masterTestTbl;
	}

	public void setMasterTestTbl(MasterTestTbl masterTestTbl) {
		this.masterTestTbl = masterTestTbl;
	}

	public LabSampleTbl getLabSampleTbl() {
		return this.labSampleTbl;
	}

	public void setLabSampleTbl(LabSampleTbl labSampleTbl) {
		this.labSampleTbl = labSampleTbl;
	}

	public MasterVendorTbl getMasterVendorTbl() {
		return this.masterVendorTbl;
	}

	public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
		this.masterVendorTbl = masterVendorTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public boolean getAcknowledgement() {
		return this.acknowledgement;
	}

	public void setAcknowledgement(boolean acknowledgement) {
		this.acknowledgement = acknowledgement;
	}

	public String getReasonForRejection() {
		return this.reasonForRejection;
	}

	public void setReasonForRejection(String reasonForRejection) {
		this.reasonForRejection = reasonForRejection;
	}

	public boolean getOutsourcing() {
		return this.outsourcing;
	}

	public void setOutsourcing(boolean outsourcing) {
		this.outsourcing = outsourcing;
	}

	public boolean getRejection() {
		return this.rejection;
	}

	public void setRejection(boolean rejection) {
		this.rejection = rejection;
	}

	public boolean getResultFlag() {
		return this.resultFlag;
	}

	public void setResultFlag(boolean resultFlag) {
		this.resultFlag = resultFlag;
	}

	public Set getLabResultTbls() {
		return this.labResultTbls;
	}

	public void setLabResultTbls(Set labResultTbls) {
		this.labResultTbls = labResultTbls;
	}

	public Set getLabUploadImagesTbls() {
		return this.labUploadImagesTbls;
	}

	public void setLabUploadImagesTbls(Set labUploadImagesTbls) {
		this.labUploadImagesTbls = labUploadImagesTbls;
	}

}