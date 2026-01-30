package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterReasonForVisitTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterReasonForVisitTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer reasonForVisitId;
	private String reasonForVisitDesc;
	private Set episodeDetailsTbls = new HashSet(0);

	// Property accessors

	public Integer getReasonForVisitId() {
		return this.reasonForVisitId;
	}

	public void setReasonForVisitId(Integer reasonForVisitId) {
		this.reasonForVisitId = reasonForVisitId;
	}

	public String getReasonForVisitDesc() {
		return this.reasonForVisitDesc;
	}

	public void setReasonForVisitDesc(String reasonForVisitDesc) {
		this.reasonForVisitDesc = reasonForVisitDesc;
	}

	public Set getEpisodeDetailsTbls() {
		return this.episodeDetailsTbls;
	}

	public void setEpisodeDetailsTbls(Set episodeDetailsTbls) {
		this.episodeDetailsTbls = episodeDetailsTbls;
	}

}