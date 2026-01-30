package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterPersonalHistoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPersonalHistoryTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer personalHistoryId;
	private String personalHistoryDesc;
	private Integer rank;

	// Constructors

	/** default constructor */
	public MasterPersonalHistoryTbl() {
	}

	/** full constructor */
	public MasterPersonalHistoryTbl(String personalHistoryDesc) {
		this.personalHistoryDesc = personalHistoryDesc;
	}

	// Property accessors

	public Integer getPersonalHistoryId() {
		return this.personalHistoryId;
	}

	public void setPersonalHistoryId(Integer personalHistoryId) {
		this.personalHistoryId = personalHistoryId;
	}

	public String getPersonalHistoryDesc() {
		return this.personalHistoryDesc;
	}

	public void setPersonalHistoryDesc(String personalHistoryDesc) {
		this.personalHistoryDesc = personalHistoryDesc;
	}

	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}

}