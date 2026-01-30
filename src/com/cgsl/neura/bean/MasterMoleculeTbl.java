package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterMoleculeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMoleculeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer moleculeId;
	private String moleculeDesc;
	private String generatedBy;
	private String updatedBy;
	private Date generatedTime;
	private Date updatedTime;
	
	
	private Set masterMaterialPharmacyMoleculeTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterMoleculeTbl() {
	}

	/** full constructor */
	public MasterMoleculeTbl(String moleculeDesc,
			Set masterMaterialPharmacyMoleculeTbls) {
		this.moleculeDesc = moleculeDesc;
		this.masterMaterialPharmacyMoleculeTbls = masterMaterialPharmacyMoleculeTbls;
	}

	// Property accessors

	public Integer getMoleculeId() {
		return this.moleculeId;
	}

	public void setMoleculeId(Integer moleculeId) {
		this.moleculeId = moleculeId;
	}

	public String getMoleculeDesc() {
		return this.moleculeDesc;
	}

	public void setMoleculeDesc(String moleculeDesc) {
		this.moleculeDesc = moleculeDesc;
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

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getUpdatedTime() {
		return updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}

	public Set getMasterMaterialPharmacyMoleculeTbls() {
		return this.masterMaterialPharmacyMoleculeTbls;
	}

	public void setMasterMaterialPharmacyMoleculeTbls(
			Set masterMaterialPharmacyMoleculeTbls) {
		this.masterMaterialPharmacyMoleculeTbls = masterMaterialPharmacyMoleculeTbls;
	}

}