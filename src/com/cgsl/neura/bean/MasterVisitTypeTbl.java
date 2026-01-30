package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterVisitTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterVisitTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer visitTypeId;
	private String visitTypeDesc;
	private Set episodeDetailsTbls = new HashSet(0);

	// Property accessors

	public Integer getVisitTypeId() {
		return this.visitTypeId;
	}

	public void setVisitTypeId(Integer visitTypeId) {
		this.visitTypeId = visitTypeId;
	}

	public String getVisitTypeDesc() {
		return this.visitTypeDesc;
	}

	public void setVisitTypeDesc(String visitTypeDesc) {
		this.visitTypeDesc = visitTypeDesc;
	}

	public Set getEpisodeDetailsTbls() {
		return this.episodeDetailsTbls;
	}

	public void setEpisodeDetailsTbls(Set episodeDetailsTbls) {
		this.episodeDetailsTbls = episodeDetailsTbls;
	}

}