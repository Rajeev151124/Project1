package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;
import java.util.Date;

/**
 * SeGroupAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class SeGroupAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer seGroupAssignmentId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterGroupTbl masterGroupTbl;
	
	private Date generatedDate;
	private String generatedBy;
	private Date updatedDate;
	private String updatedBy;

	// Constructors

	/** default constructor */
	public SeGroupAssignmentTbl() {
	}

	/** full constructor */
	public SeGroupAssignmentTbl(MasterServiceEntityTbl masterServiceEntityTbl,
			MasterGroupTbl masterGroupTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterGroupTbl = masterGroupTbl;
	}

	// Property accessors

	public Integer getSeGroupAssignmentId() {
		return this.seGroupAssignmentId;
	}

	public void setSeGroupAssignmentId(Integer seGroupAssignmentId) {
		this.seGroupAssignmentId = seGroupAssignmentId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterGroupTbl getMasterGroupTbl() {
		return this.masterGroupTbl;
	}

	public void setMasterGroupTbl(MasterGroupTbl masterGroupTbl) {
		this.masterGroupTbl = masterGroupTbl;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

}