package com.cgsl.neura.bean;

import java.sql.Timestamp;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterRefridgeratorTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterRefridgeratorTbl extends ActionForm {

	// Fields

	private Long fridgeId;
	private String fridgeDesc;
	private String generatedBy;
	private Date generatedDate;
	private Timestamp generatedTime;
	private Set bbComponentSplittingTbls = new HashSet(0);

	

	// Property accessors

	public Long getFridgeId() {
		return this.fridgeId;
	}

	public void setFridgeId(Long fridgeId) {
		this.fridgeId = fridgeId;
	}

	public String getFridgeDesc() {
		return this.fridgeDesc;
	}

	public void setFridgeDesc(String fridgeDesc) {
		this.fridgeDesc = fridgeDesc;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Timestamp getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Timestamp generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Set getBbComponentSplittingTbls() {
		return this.bbComponentSplittingTbls;
	}

	public void setBbComponentSplittingTbls(Set bbComponentSplittingTbls) {
		this.bbComponentSplittingTbls = bbComponentSplittingTbls;
	}

}