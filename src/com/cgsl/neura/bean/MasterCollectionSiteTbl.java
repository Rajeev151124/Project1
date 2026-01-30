package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterCollectionSiteTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCollectionSiteTbl  extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer collectionSiteId;
	private String collectionSiteDesc;
	private Set labSampleTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCollectionSiteTbl() {
	}

	/** full constructor */
	public MasterCollectionSiteTbl(String collectionSiteDesc, Set labSampleTbls) {
		this.collectionSiteDesc = collectionSiteDesc;
		this.labSampleTbls = labSampleTbls;
	}

	// Property accessors

	public Integer getCollectionSiteId() {
		return this.collectionSiteId;
	}

	public void setCollectionSiteId(Integer collectionSiteId) {
		this.collectionSiteId = collectionSiteId;
	}

	public String getCollectionSiteDesc() {
		return this.collectionSiteDesc;
	}

	public void setCollectionSiteDesc(String collectionSiteDesc) {
		this.collectionSiteDesc = collectionSiteDesc;
	}

	public Set getLabSampleTbls() {
		return this.labSampleTbls;
	}

	public void setLabSampleTbls(Set labSampleTbls) {
		this.labSampleTbls = labSampleTbls;
	}

}