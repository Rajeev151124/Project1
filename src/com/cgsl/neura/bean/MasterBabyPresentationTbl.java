package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterBabyPresentationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterBabyPresentationTbl extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer babyPresentationId;
	private String babyPresentationDesc;
	private Set stage2MaternalDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterBabyPresentationTbl() {
	}

	/** full constructor */
	public MasterBabyPresentationTbl(String babyPresentationDesc,
			Set stage2MaternalDetailsTbls) {
		this.babyPresentationDesc = babyPresentationDesc;
		this.stage2MaternalDetailsTbls = stage2MaternalDetailsTbls;
	}

	// Property accessors

	public Integer getBabyPresentationId() {
		return this.babyPresentationId;
	}

	public void setBabyPresentationId(Integer babyPresentationId) {
		this.babyPresentationId = babyPresentationId;
	}

	public String getBabyPresentationDesc() {
		return this.babyPresentationDesc;
	}

	public void setBabyPresentationDesc(String babyPresentationDesc) {
		this.babyPresentationDesc = babyPresentationDesc;
	}

	public Set getStage2MaternalDetailsTbls() {
		return this.stage2MaternalDetailsTbls;
	}

	public void setStage2MaternalDetailsTbls(Set stage2MaternalDetailsTbls) {
		this.stage2MaternalDetailsTbls = stage2MaternalDetailsTbls;
	}

}