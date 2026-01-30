package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterReportsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterReportsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String reportsCode;
	private String reportsDesc;
	private String reportsFlag;
	private Set reportsUserAssgnTbls = new HashSet(0);


	// Property accessors

	public String getReportsCode() {
		return this.reportsCode;
	}

	public void setReportsCode(String reportsCode) {
		this.reportsCode = reportsCode;
	}

	public String getReportsDesc() {
		return this.reportsDesc;
	}

	public void setReportsDesc(String reportsDesc) {
		this.reportsDesc = reportsDesc;
	}

	public String getReportsFlag() {
		return this.reportsFlag;
	}

	public void setReportsFlag(String reportsFlag) {
		this.reportsFlag = reportsFlag;
	}

	public Set getReportsUserAssgnTbls() {
		return this.reportsUserAssgnTbls;
	}

	public void setReportsUserAssgnTbls(Set reportsUserAssgnTbls) {
		this.reportsUserAssgnTbls = reportsUserAssgnTbls;
	}

}