package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterEcogTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterEcogTbl extends ActionForm {

	// Fields

	private Long ecogId;
	private String ecogShortDesc;
	private String ecogLongDesc;
	private Set patientEcogTbls = new HashSet(0);
	//sohaib
	private String ecogno;

	// Constructors

	/** default constructor */
	public MasterEcogTbl() {
	}

	/** full constructor */
	public MasterEcogTbl(String ecogShortDesc, String ecogLongDesc,
			Set patientEcogTbls) {
		this.ecogShortDesc = ecogShortDesc;
		this.ecogLongDesc = ecogLongDesc;
		this.patientEcogTbls = patientEcogTbls;
	}

	// Property accessors

	public Long getEcogId() {
		return this.ecogId;
	}

	public void setEcogId(Long ecogId) {
		this.ecogId = ecogId;
	}

	public String getEcogShortDesc() {
		return this.ecogShortDesc;
	}

	public void setEcogShortDesc(String ecogShortDesc) {
		this.ecogShortDesc = ecogShortDesc;
	}

	public String getEcogLongDesc() {
		return this.ecogLongDesc;
	}

	public void setEcogLongDesc(String ecogLongDesc) {
		this.ecogLongDesc = ecogLongDesc;
	}

	public Set getPatientEcogTbls() {
		return this.patientEcogTbls;
	}

	public void setPatientEcogTbls(Set patientEcogTbls) {
		this.patientEcogTbls = patientEcogTbls;
	}
	public String getEcogno() {
		return ecogno;
	}

	public void setEcogno(String ecogno) {
		this.ecogno = ecogno;
	}


}