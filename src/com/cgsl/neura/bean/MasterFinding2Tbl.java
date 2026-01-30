package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterFinding2Tbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterFinding2Tbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer findingId2;
	private MasterFinding1Tbl masterFinding1Tbl;
	private String findingDesc2;
	private Set masterFinding3Tbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterFinding2Tbl() {
	}

	/** full constructor */
	public MasterFinding2Tbl(MasterFinding1Tbl masterFinding1Tbl,
			String findingDesc2, Set masterFinding3Tbls) {
		this.masterFinding1Tbl = masterFinding1Tbl;
		this.findingDesc2 = findingDesc2;
		this.masterFinding3Tbls = masterFinding3Tbls;
	}

	// Property accessors

	public Integer getFindingId2() {
		return this.findingId2;
	}

	public void setFindingId2(Integer findingId2) {
		this.findingId2 = findingId2;
	}

	public MasterFinding1Tbl getMasterFinding1Tbl() {
		return this.masterFinding1Tbl;
	}

	public void setMasterFinding1Tbl(MasterFinding1Tbl masterFinding1Tbl) {
		this.masterFinding1Tbl = masterFinding1Tbl;
	}

	public String getFindingDesc2() {
		return this.findingDesc2;
	}

	public void setFindingDesc2(String findingDesc2) {
		this.findingDesc2 = findingDesc2;
	}

	public Set getMasterFinding3Tbls() {
		return this.masterFinding3Tbls;
	}

	public void setMasterFinding3Tbls(Set masterFinding3Tbls) {
		this.masterFinding3Tbls = masterFinding3Tbls;
	}

}