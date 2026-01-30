package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterUomTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterUomTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer uomId;
	private String uomDesc;
	private Set masterTestTbls = new HashSet(0);
	private Set masterTestParametersTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterUomTbl() {
	}

	/** full constructor */
	public MasterUomTbl(String uomDesc, Set masterTestTbls,
			Set masterTestParametersTbls) {
		this.uomDesc = uomDesc;
		this.masterTestTbls = masterTestTbls;
		this.masterTestParametersTbls = masterTestParametersTbls;
	}

	// Property accessors

	public Integer getUomId() {
		return this.uomId;
	}

	public void setUomId(Integer uomId) {
		this.uomId = uomId;
	}

	public String getUomDesc() {
		return this.uomDesc;
	}

	public void setUomDesc(String uomDesc) {
		this.uomDesc = uomDesc;
	}

	public Set getMasterTestTbls() {
		return this.masterTestTbls;
	}

	public void setMasterTestTbls(Set masterTestTbls) {
		this.masterTestTbls = masterTestTbls;
	}

	public Set getMasterTestParametersTbls() {
		return this.masterTestParametersTbls;
	}

	public void setMasterTestParametersTbls(Set masterTestParametersTbls) {
		this.masterTestParametersTbls = masterTestParametersTbls;
	}

}