package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterMovementTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMovementTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer movementTypeId;
	private String movementTypeCode;
	private String movementTypeDesc;
	private Byte blocked;
	private Set masterMmfiIntegrationTbls = new HashSet(0);
	private Set movementTypeAssignmentTbls = new HashSet(0);
	
	//new code
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDatetime;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public MasterMovementTypeTbl() {
	}

	/** minimal constructor */
	public MasterMovementTypeTbl(String movementTypeCode) {
		this.movementTypeCode = movementTypeCode;
	}

	/** full constructor */
	public MasterMovementTypeTbl(String movementTypeCode,
			String movementTypeDesc, Byte blocked,
			Set masterMmfiIntegrationTbls, Set movementTypeAssignmentTbls) {
		this.movementTypeCode = movementTypeCode;
		this.movementTypeDesc = movementTypeDesc;
		this.blocked = blocked;
		this.masterMmfiIntegrationTbls = masterMmfiIntegrationTbls;
		this.movementTypeAssignmentTbls = movementTypeAssignmentTbls;
	}

	// Property accessors

	public Integer getMovementTypeId() {
		return this.movementTypeId;
	}

	public void setMovementTypeId(Integer movementTypeId) {
		this.movementTypeId = movementTypeId;
	}

	public String getMovementTypeCode() {
		return this.movementTypeCode;
	}

	public void setMovementTypeCode(String movementTypeCode) {
		this.movementTypeCode = movementTypeCode;
	}

	public String getMovementTypeDesc() {
		return this.movementTypeDesc;
	}

	public void setMovementTypeDesc(String movementTypeDesc) {
		this.movementTypeDesc = movementTypeDesc;
	}

	public Byte getBlocked() {
		return this.blocked;
	}

	public void setBlocked(Byte blocked) {
		this.blocked = blocked;
	}

	public Set getMasterMmfiIntegrationTbls() {
		return this.masterMmfiIntegrationTbls;
	}

	public void setMasterMmfiIntegrationTbls(Set masterMmfiIntegrationTbls) {
		this.masterMmfiIntegrationTbls = masterMmfiIntegrationTbls;
	}

	public Set getMovementTypeAssignmentTbls() {
		return this.movementTypeAssignmentTbls;
	}

	public void setMovementTypeAssignmentTbls(Set movementTypeAssignmentTbls) {
		this.movementTypeAssignmentTbls = movementTypeAssignmentTbls;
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

	public Date getUpdatedDatetime() {
		return updatedDatetime;
	}

	public void setUpdatedDatetime(Date updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

}