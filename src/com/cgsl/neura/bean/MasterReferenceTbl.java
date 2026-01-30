package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterReferenceTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterReferenceTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String referenceId;
	private String referenceDesc;
	private Set masterVendorTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterReferenceTbl() {
	}

	/** full constructor */
	public MasterReferenceTbl(String referenceDesc, Set masterVendorTbls) {
		this.referenceDesc = referenceDesc;
		this.masterVendorTbls = masterVendorTbls;
	}

	// Property accessors

	public String getReferenceId() {
		return this.referenceId;
	}

	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}

	public String getReferenceDesc() {
		return this.referenceDesc;
	}

	public void setReferenceDesc(String referenceDesc) {
		this.referenceDesc = referenceDesc;
	}

	public Set getMasterVendorTbls() {
		return this.masterVendorTbls;
	}

	public void setMasterVendorTbls(Set masterVendorTbls) {
		this.masterVendorTbls = masterVendorTbls;
	}

}