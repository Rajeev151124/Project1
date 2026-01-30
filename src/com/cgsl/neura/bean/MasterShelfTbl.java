package com.cgsl.neura.bean;

import java.sql.Timestamp;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterShelfTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterShelfTbl extends ActionForm {

	// Fields

	private Long shelfId;
	private String shelfDesc;
	private String generatedBy;
	private Date generatedDate;
	private Timestamp generatedTime;
	private Set bbComponentSplittingTbls = new HashSet(0);

	

	// Property accessors

	public Long getShelfId() {
		return this.shelfId;
	}

	public void setShelfId(Long shelfId) {
		this.shelfId = shelfId;
	}

	public String getShelfDesc() {
		return this.shelfDesc;
	}

	public void setShelfDesc(String shelfDesc) {
		this.shelfDesc = shelfDesc;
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