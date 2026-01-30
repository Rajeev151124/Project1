package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterRelationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterRelationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer relationId;
	private String relationDesc;
	private Set donorDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterRelationTbl() {
	}

	/** full constructor */
	public MasterRelationTbl(String relationDesc, Set donorDetailsTbls) {
		this.relationDesc = relationDesc;
		this.donorDetailsTbls = donorDetailsTbls;
	}

	// Property accessors

	public Integer getRelationId() {
		return this.relationId;
	}

	public void setRelationId(Integer relationId) {
		this.relationId = relationId;
	}

	public String getRelationDesc() {
		return this.relationDesc;
	}

	public void setRelationDesc(String relationDesc) {
		this.relationDesc = relationDesc;
	}

	public Set getDonorDetailsTbls() {
		return this.donorDetailsTbls;
	}

	public void setDonorDetailsTbls(Set donorDetailsTbls) {
		this.donorDetailsTbls = donorDetailsTbls;
	}

}