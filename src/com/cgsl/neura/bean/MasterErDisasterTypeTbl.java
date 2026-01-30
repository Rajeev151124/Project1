package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterErDisasterTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterErDisasterTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer erDisasterTypeId;
	private String erDisasterTypeDesc;
	private String erDisasterTypeCode;
	private Set episodeDetailsTbls = new HashSet(0);

	

	// Property accessors

	public Integer getErDisasterTypeId() {
		return erDisasterTypeId;
	}

	public void setErDisasterTypeId(Integer erDisasterTypeId) {
		this.erDisasterTypeId = erDisasterTypeId;
	}

	public String getErDisasterTypeDesc() {
		return this.erDisasterTypeDesc;
	}
	
	public void setErDisasterTypeDesc(String erDisasterTypeDesc) {
		this.erDisasterTypeDesc = erDisasterTypeDesc;
	}

	public Set getEpisodeDetailsTbls() {
		return this.episodeDetailsTbls;
	}

	public void setEpisodeDetailsTbls(Set episodeDetailsTbls) {
		this.episodeDetailsTbls = episodeDetailsTbls;
	}

	public String getErDisasterTypeCode() {
		return erDisasterTypeCode;
	}

	public void setErDisasterTypeCode(String erDisasterTypeCode) {
		this.erDisasterTypeCode = erDisasterTypeCode;
	}
}