package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterMenstrualHistoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMenstrualHistoryTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer menstrualHistoryId;
	private String menstrualHistoryDesc;
	private Integer rank;

	// Property accessors

	public Integer getMenstrualHistoryId() {
		return this.menstrualHistoryId;
	}

	public void setMenstrualHistoryId(Integer menstrualHistoryId) {
		this.menstrualHistoryId = menstrualHistoryId;
	}

	public String getMenstrualHistoryDesc() {
		return this.menstrualHistoryDesc;
	}

	public void setMenstrualHistoryDesc(String menstrualHistoryDesc) {
		this.menstrualHistoryDesc = menstrualHistoryDesc;
	}

	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}
	
	

}