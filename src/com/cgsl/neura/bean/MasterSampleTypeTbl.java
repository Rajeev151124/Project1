package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterSampleTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterSampleTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer sampleTypeId;
	private String sampleTypeDesc;
	private Set masterTestTbls = new HashSet(0);
	private Set masterTestgroupTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterSampleTypeTbl() {
	}

	/** full constructor */
	public MasterSampleTypeTbl(String sampleTypeDesc, Set masterTestTbls,
			Set masterTestgroupTbls) {
		this.sampleTypeDesc = sampleTypeDesc;
		this.masterTestTbls = masterTestTbls;
		this.masterTestgroupTbls = masterTestgroupTbls;
	}

	// Property accessors

	public Integer getSampleTypeId() {
		return this.sampleTypeId;
	}

	public void setSampleTypeId(Integer sampleTypeId) {
		this.sampleTypeId = sampleTypeId;
	}

	public String getSampleTypeDesc() {
		return this.sampleTypeDesc;
	}

	public void setSampleTypeDesc(String sampleTypeDesc) {
		this.sampleTypeDesc = sampleTypeDesc;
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