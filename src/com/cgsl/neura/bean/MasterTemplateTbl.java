package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterTemplateTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterTemplateTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer templateId;
	private String templateDesc;
	private String templateType;
	private Date generatedDate;
	private String generatedBy;
	private Date updatedDate;
	private String updatedBy;
	private String direction;
	private Set masterTemplateDetailsTbls = new HashSet(0);
	private Set masterDataTbls = new HashSet(0);
	private MasterDepartmentTbl	masterDepartmentTbl;
	private Set	assgnTemplateEmptypeTbl	=	new HashSet(0);
	private Byte active;

	// Property accessors

	public Integer getTemplateId() {
		return this.templateId;
	}

	public void setTemplateId(Integer templateId) {
		this.templateId = templateId;
	}

	public String getTemplateDesc() {
		return this.templateDesc;
	}

	public void setTemplateDesc(String templateDesc) {
		this.templateDesc = templateDesc;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getTemplateType() {
		return templateType;
	}

	public void setTemplateType(String templateType) {
		this.templateType = templateType;
	}

	public Set getMasterTemplateDetailsTbls() {
		return this.masterTemplateDetailsTbls;
	}

	public void setMasterTemplateDetailsTbls(Set masterTemplateDetailsTbls) {
		this.masterTemplateDetailsTbls = masterTemplateDetailsTbls;
	}

	public Set getMasterDataTbls() {
		return this.masterDataTbls;
	}

	public void setMasterDataTbls(Set masterDataTbls) {
		this.masterDataTbls = masterDataTbls;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public String getDirection() {
		return direction;
	}

	public void setDirection(String direction) {
		this.direction = direction;
	}

	public Set getAssgnTemplateEmptypeTbl() {
		return assgnTemplateEmptypeTbl;
	}

	public void setAssgnTemplateEmptypeTbl(Set assgnTemplateEmptypeTbl) {
		this.assgnTemplateEmptypeTbl = assgnTemplateEmptypeTbl;
	}

	public Byte getActive() {
		return active;
	}

	public void setActive(Byte active) {
		this.active = active;
	}

}