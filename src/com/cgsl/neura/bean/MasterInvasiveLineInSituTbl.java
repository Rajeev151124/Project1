package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterInvasiveLineInSituTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterInvasiveLineInSituTbl implements java.io.Serializable {

	// Fields

	private Integer invasiveLineInSituId;
	private String invasiveLineInSituDesc;
	private Set nursingPostOpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterInvasiveLineInSituTbl() {
	}

	/** full constructor */
	public MasterInvasiveLineInSituTbl(String invasiveLineInSituDesc,
			Set nursingPostOpTbls) {
		this.invasiveLineInSituDesc = invasiveLineInSituDesc;
		this.nursingPostOpTbls = nursingPostOpTbls;
	}

	// Property accessors

	public Integer getInvasiveLineInSituId() {
		return this.invasiveLineInSituId;
	}

	public void setInvasiveLineInSituId(Integer invasiveLineInSituId) {
		this.invasiveLineInSituId = invasiveLineInSituId;
	}

	public String getInvasiveLineInSituDesc() {
		return this.invasiveLineInSituDesc;
	}

	public void setInvasiveLineInSituDesc(String invasiveLineInSituDesc) {
		this.invasiveLineInSituDesc = invasiveLineInSituDesc;
	}

	public Set getNursingPostOpTbls() {
		return this.nursingPostOpTbls;
	}

	public void setNursingPostOpTbls(Set nursingPostOpTbls) {
		this.nursingPostOpTbls = nursingPostOpTbls;
	}

}