package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterCollectionRouteTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCollectionRouteTbl  extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer collectionRouteId;
	private String collectionRouteDesc;
	private Set labSampleTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCollectionRouteTbl() {
	}

	/** full constructor */
	public MasterCollectionRouteTbl(String collectionRouteDesc,
			Set labSampleTbls) {
		this.collectionRouteDesc = collectionRouteDesc;
		this.labSampleTbls = labSampleTbls;
	}

	// Property accessors

	public Integer getCollectionRouteId() {
		return this.collectionRouteId;
	}

	public void setCollectionRouteId(Integer collectionRouteId) {
		this.collectionRouteId = collectionRouteId;
	}

	public String getCollectionRouteDesc() {
		return this.collectionRouteDesc;
	}

	public void setCollectionRouteDesc(String collectionRouteDesc) {
		this.collectionRouteDesc = collectionRouteDesc;
	}

	public Set getLabSampleTbls() {
		return this.labSampleTbls;
	}

	public void setLabSampleTbls(Set labSampleTbls) {
		this.labSampleTbls = labSampleTbls;
	}

}