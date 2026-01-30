package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterHumanTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterHumanTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer humanTypeId;
	private String humanTypeDesc;
	private Set parametersValueTbls = new HashSet(0);

	public String getHumanTypeDesc() {
		return this.humanTypeDesc;
	}

	public Integer getHumanTypeId() {
		return humanTypeId;
	}

	public void setHumanTypeId(Integer humanTypeId) {
		this.humanTypeId = humanTypeId;
	}

	public void setHumanTypeDesc(String humanTypeDesc) {
		this.humanTypeDesc = humanTypeDesc;
	}

	public Set getParametersValueTbls() {
		return this.parametersValueTbls;
	}

	public void setParametersValueTbls(Set parametersValueTbls) {
		this.parametersValueTbls = parametersValueTbls;
	}

}