package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterFinding4Tbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterFinding4Tbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer findingId4;
	private MasterFinding3Tbl masterFinding3Tbl;
	private String findingDesc4;

	// Constructors

	/** default constructor */
	public MasterFinding4Tbl() {
	}

	/** full constructor */
	public MasterFinding4Tbl(MasterFinding3Tbl masterFinding3Tbl,
			String findingDesc4) {
		this.masterFinding3Tbl = masterFinding3Tbl;
		this.findingDesc4 = findingDesc4;
	}

	// Property accessors

	public Integer getFindingId4() {
		return this.findingId4;
	}

	public void setFindingId4(Integer findingId4) {
		this.findingId4 = findingId4;
	}

	public MasterFinding3Tbl getMasterFinding3Tbl() {
		return this.masterFinding3Tbl;
	}

	public void setMasterFinding3Tbl(MasterFinding3Tbl masterFinding3Tbl) {
		this.masterFinding3Tbl = masterFinding3Tbl;
	}

	public String getFindingDesc4() {
		return this.findingDesc4;
	}

	public void setFindingDesc4(String findingDesc4) {
		this.findingDesc4 = findingDesc4;
	}

}