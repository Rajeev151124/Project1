package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterOccupationalHistoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterOccupationalHistoryTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer occupationalHistoryId;
	private String occupationalHistoryDesc;

	// Constructors

	/** default constructor */
	public MasterOccupationalHistoryTbl() {
	}

	/** full constructor */
	public MasterOccupationalHistoryTbl(String occupationalHistoryDesc) {
		this.occupationalHistoryDesc = occupationalHistoryDesc;
	}

	// Property accessors

	public Integer getOccupationalHistoryId() {
		return this.occupationalHistoryId;
	}

	public void setOccupationalHistoryId(Integer occupationalHistoryId) {
		this.occupationalHistoryId = occupationalHistoryId;
	}

	public String getOccupationalHistoryDesc() {
		return this.occupationalHistoryDesc;
	}

	public void setOccupationalHistoryDesc(String occupationalHistoryDesc) {
		this.occupationalHistoryDesc = occupationalHistoryDesc;
	}

}