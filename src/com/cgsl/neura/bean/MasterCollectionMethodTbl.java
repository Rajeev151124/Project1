package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterCollectionMethodTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCollectionMethodTbl  extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer collectionMethodId;
	private String collectionMethodDesc;
	private Set labSampleTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCollectionMethodTbl() {
	}

	/** full constructor */
	public MasterCollectionMethodTbl(String collectionMethodDesc,
			Set labSampleTbls) {
		this.collectionMethodDesc = collectionMethodDesc;
		this.labSampleTbls = labSampleTbls;
	}

	// Property accessors

	public Integer getCollectionMethodId() {
		return this.collectionMethodId;
	}

	public void setCollectionMethodId(Integer collectionMethodId) {
		this.collectionMethodId = collectionMethodId;
	}

	public String getCollectionMethodDesc() {
		return this.collectionMethodDesc;
	}

	public void setCollectionMethodDesc(String collectionMethodDesc) {
		this.collectionMethodDesc = collectionMethodDesc;
	}

	public Set getLabSampleTbls() {
		return this.labSampleTbls;
	}

	public void setLabSampleTbls(Set labSampleTbls) {
		this.labSampleTbls = labSampleTbls;
	}

}