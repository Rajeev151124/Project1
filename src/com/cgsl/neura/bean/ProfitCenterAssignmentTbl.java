package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;
import java.util.Date;


/**
 * ProfitCenterAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ProfitCenterAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer profitCenterAssignmentId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterProfitCenterGroupTbl masterProfitCenterGroupTbl;
	private MasterProfitCenterHierarchyTbl masterProfitCenterHierarchyTbl;
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private String generatedBy;
	private String updatedBy;
    private Date updatedTime;
    private Date generatedTime;

	// Constructors

	/** default constructor */
	public ProfitCenterAssignmentTbl() {
	}

	/** minimal constructor */
	public ProfitCenterAssignmentTbl(MasterLocationTbl masterLocationTbl,
			MasterProfitCenterGroupTbl masterProfitCenterGroupTbl,
			MasterProfitCenterHierarchyTbl masterProfitCenterHierarchyTbl) {
		this.masterLocationTbl = masterLocationTbl;
		this.masterProfitCenterGroupTbl = masterProfitCenterGroupTbl;
		this.masterProfitCenterHierarchyTbl = masterProfitCenterHierarchyTbl;
		
	}

	/** full constructor */
	public ProfitCenterAssignmentTbl(
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl,
			MasterProfitCenterGroupTbl masterProfitCenterGroupTbl,
			MasterProfitCenterHierarchyTbl masterProfitCenterHierarchyTbl,
			Integer profitCenterId) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterProfitCenterGroupTbl = masterProfitCenterGroupTbl;
		this.masterProfitCenterHierarchyTbl = masterProfitCenterHierarchyTbl;
		
	}

	// Property accessors

	public Integer getProfitCenterAssignmentId() {
		return this.profitCenterAssignmentId;
	}

	public void setProfitCenterAssignmentId(Integer profitCenterAssignmentId) {
		this.profitCenterAssignmentId = profitCenterAssignmentId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterProfitCenterGroupTbl getMasterProfitCenterGroupTbl() {
		return this.masterProfitCenterGroupTbl;
	}

	public void setMasterProfitCenterGroupTbl(
			MasterProfitCenterGroupTbl masterProfitCenterGroupTbl) {
		this.masterProfitCenterGroupTbl = masterProfitCenterGroupTbl;
	}

	public MasterProfitCenterHierarchyTbl getMasterProfitCenterHierarchyTbl() {
		return this.masterProfitCenterHierarchyTbl;
	}

	public void setMasterProfitCenterHierarchyTbl(
			MasterProfitCenterHierarchyTbl masterProfitCenterHierarchyTbl) {
		this.masterProfitCenterHierarchyTbl = masterProfitCenterHierarchyTbl;
	}

	public MasterProfitCenterTbl getMasterProfitCenterTbl() {
		return masterProfitCenterTbl;
	}

	public void setMasterProfitCenterTbl(MasterProfitCenterTbl masterProfitCenterTbl) {
		this.masterProfitCenterTbl = masterProfitCenterTbl;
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

    public Date getUpdatedTime() {
        return updatedTime;
    }

    public void setUpdatedTime(Date updatedTime) {
        this.updatedTime = updatedTime;
    }
    public Date getGeneratedTime() {
        return generatedTime;
    }

    public void setGeneratedTime(Date generatedTime) {
        this.generatedTime = generatedTime;
    }
}