package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterAbcIndicatorTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAbcIndicatorTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer abcIndicatorId;
	private String abcIndicatorDesc;
	private Set masterMaterialMrpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterAbcIndicatorTbl() {
	}

	/** full constructor */
	public MasterAbcIndicatorTbl(String abcIndicatorDesc,
			Set masterMaterialMrpTbls) {
		this.abcIndicatorDesc = abcIndicatorDesc;
		this.masterMaterialMrpTbls = masterMaterialMrpTbls;
	}

	// Property accessors

	public Integer getAbcIndicatorId() {
		return this.abcIndicatorId;
	}

	public void setAbcIndicatorId(Integer abcIndicatorId) {
		this.abcIndicatorId = abcIndicatorId;
	}

	public String getAbcIndicatorDesc() {
		return this.abcIndicatorDesc;
	}

	public void setAbcIndicatorDesc(String abcIndicatorDesc) {
		this.abcIndicatorDesc = abcIndicatorDesc;
	}

	public Set getMasterMaterialMrpTbls() {
		return this.masterMaterialMrpTbls;
	}

	public void setMasterMaterialMrpTbls(Set masterMaterialMrpTbls) {
		this.masterMaterialMrpTbls = masterMaterialMrpTbls;
	}

}