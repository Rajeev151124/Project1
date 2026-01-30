package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterFinding3Tbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterFinding3Tbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer findingId3;
	private MasterFinding2Tbl masterFinding2Tbl;
	private String findingDesc3;
	private Set masterFinding4Tbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterFinding3Tbl() {
	}

	/** full constructor */
	public MasterFinding3Tbl(MasterFinding2Tbl masterFinding2Tbl,
			String findingDesc3, Set masterFinding4Tbls) {
		this.masterFinding2Tbl = masterFinding2Tbl;
		this.findingDesc3 = findingDesc3;
		this.masterFinding4Tbls = masterFinding4Tbls;
	}

	// Property accessors

	public Integer getFindingId3() {
		return this.findingId3;
	}

	public void setFindingId3(Integer findingId3) {
		this.findingId3 = findingId3;
	}

	public MasterFinding2Tbl getMasterFinding2Tbl() {
		return this.masterFinding2Tbl;
	}

	public void setMasterFinding2Tbl(MasterFinding2Tbl masterFinding2Tbl) {
		this.masterFinding2Tbl = masterFinding2Tbl;
	}

	public String getFindingDesc3() {
		return this.findingDesc3;
	}

	public void setFindingDesc3(String findingDesc3) {
		this.findingDesc3 = findingDesc3;
	}

	public Set getMasterFinding4Tbls() {
		return this.masterFinding4Tbls;
	}

	public void setMasterFinding4Tbls(Set masterFinding4Tbls) {
		this.masterFinding4Tbls = masterFinding4Tbls;
	}

}