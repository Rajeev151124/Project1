package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterTestMethodTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterTestMethodTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer testMethodId;
	private String testMethodDesc;
	private Set masterTestTbls = new HashSet(0);
	private Set masterTestgroupTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterTestMethodTbl() {
	}

	/** full constructor */
	public MasterTestMethodTbl(String testMethodDesc, Set masterTestTbls,
			Set masterTestgroupTbls) {
		this.testMethodDesc = testMethodDesc;
		this.masterTestTbls = masterTestTbls;
		this.masterTestgroupTbls = masterTestgroupTbls;
	}

	// Property accessors

	public Integer getTestMethodId() {
		return this.testMethodId;
	}

	public void setTestMethodId(Integer testMethodId) {
		this.testMethodId = testMethodId;
	}

	public String getTestMethodDesc() {
		return this.testMethodDesc;
	}

	public void setTestMethodDesc(String testMethodDesc) {
		this.testMethodDesc = testMethodDesc;
	}

	public Set getMasterTestTbls() {
		return this.masterTestTbls;
	}

	public void setMasterTestTbls(Set masterTestTbls) {
		this.masterTestTbls = masterTestTbls;
	}

	public Set getMasterTestgroupTbls() {
		return this.masterTestgroupTbls;
	}

	public void setMasterTestgroupTbls(Set masterTestgroupTbls) {
		this.masterTestgroupTbls = masterTestgroupTbls;
	}

}