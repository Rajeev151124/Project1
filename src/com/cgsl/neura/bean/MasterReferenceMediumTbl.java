package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterReferenceMediumTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterReferenceMediumTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer referenceId;
	private String referenceName;
	private Set salesorgRefmediumAssgmntTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterReferenceMediumTbl() {
	}

	/** full constructor */
	public MasterReferenceMediumTbl(String referenceName,
			Set salesorgRefmediumAssgmntTbls) {
		this.referenceName = referenceName;
		this.salesorgRefmediumAssgmntTbls = salesorgRefmediumAssgmntTbls;
	}

	// Property accessors

	public Integer getReferenceId() {
		return this.referenceId;
	}

	public void setReferenceId(Integer referenceId) {
		this.referenceId = referenceId;
	}

	public String getReferenceName() {
		return this.referenceName;
	}

	public void setReferenceName(String referenceName) {
		this.referenceName = referenceName;
	}

	public Set getSalesorgRefmediumAssgmntTbls() {
		return this.salesorgRefmediumAssgmntTbls;
	}

	public void setSalesorgRefmediumAssgmntTbls(Set salesorgRefmediumAssgmntTbls) {
		this.salesorgRefmediumAssgmntTbls = salesorgRefmediumAssgmntTbls;
	}

}