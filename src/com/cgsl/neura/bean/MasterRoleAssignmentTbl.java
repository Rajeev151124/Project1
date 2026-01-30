package com.cgsl.neura.bean;

import java.util.Vector;

import org.apache.struts.action.ActionForm;

/**
 * MasterRoleAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterRoleAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long id;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private Integer priority;
	private Integer subPriority;
	private Integer subPriorityInner;
	private String moduleDescription;
	private String processDescription;
	private String createDesc;
	private String createUrl;
	private String displayDesc;
	private String displayUrl;
	private String updateDesc;
	private String updateUrl;
	
	// Extra Fields
	Vector<MasterRoleAssignmentTbl> role;
	
	// added by Anil kumar.
	private Byte isScreenDisplay;
	// ended ANIL
	// Constructors

	/** default constructor */
	public MasterRoleAssignmentTbl() {
	}

	/** full constructor */
	public MasterRoleAssignmentTbl(
			MasterTransactionTypesTbl masterTransactionTypesTbl,
			Integer priority, Integer subPriority, Integer subPriorityInner,
			String moduleDescription, String processDescription,
			String createDesc, String createUrl, String displayDesc,
			String displayUrl, String updateDesc, String updateUrl) {
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
		this.priority = priority;
		this.subPriority = subPriority;
		this.subPriorityInner = subPriorityInner;
		this.moduleDescription = moduleDescription;
		this.processDescription = processDescription;
		this.createDesc = createDesc;
		this.createUrl = createUrl;
		this.displayDesc = displayDesc;
		this.displayUrl = displayUrl;
		this.updateDesc = updateDesc;
		this.updateUrl = updateUrl;
	}

	// Property accessors

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public MasterTransactionTypesTbl getMasterTransactionTypesTbl() {
		return this.masterTransactionTypesTbl;
	}

	public void setMasterTransactionTypesTbl(
			MasterTransactionTypesTbl masterTransactionTypesTbl) {
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
	}

	public Integer getPriority() {
		return this.priority;
	}

	public void setPriority(Integer priority) {
		this.priority = priority;
	}

	public Integer getSubPriority() {
		return this.subPriority;
	}

	public void setSubPriority(Integer subPriority) {
		this.subPriority = subPriority;
	}

	public Integer getSubPriorityInner() {
		return this.subPriorityInner;
	}

	public void setSubPriorityInner(Integer subPriorityInner) {
		this.subPriorityInner = subPriorityInner;
	}

	public String getModuleDescription() {
		return this.moduleDescription;
	}

	public void setModuleDescription(String moduleDescription) {
		this.moduleDescription = moduleDescription;
	}

	public String getProcessDescription() {
		return this.processDescription;
	}

	public void setProcessDescription(String processDescription) {
		this.processDescription = processDescription;
	}

	public String getCreateDesc() {
		return this.createDesc;
	}

	public void setCreateDesc(String createDesc) {
		this.createDesc = createDesc;
	}

	public String getCreateUrl() {
		return this.createUrl;
	}

	public void setCreateUrl(String createUrl) {
		this.createUrl = createUrl;
	}

	public String getDisplayDesc() {
		return this.displayDesc;
	}

	public void setDisplayDesc(String displayDesc) {
		this.displayDesc = displayDesc;
	}

	public String getDisplayUrl() {
		return this.displayUrl;
	}

	public void setDisplayUrl(String displayUrl) {
		this.displayUrl = displayUrl;
	}

	public String getUpdateDesc() {
		return this.updateDesc;
	}

	public void setUpdateDesc(String updateDesc) {
		this.updateDesc = updateDesc;
	}

	public String getUpdateUrl() {
		return this.updateUrl;
	}

	public void setUpdateUrl(String updateUrl) {
		this.updateUrl = updateUrl;
	}

	public Vector<MasterRoleAssignmentTbl> getRole() {
		return role;
	}

	public void setRole(Vector<MasterRoleAssignmentTbl> role) {
		this.role = role;
	}

	public Byte getIsScreenDisplay() {
		return isScreenDisplay;
	}

	public void setIsScreenDisplay(Byte isScreenDisplay) {
		this.isScreenDisplay = isScreenDisplay;
	}


}