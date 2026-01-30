package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterErAccompanyTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterErAccompanyTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer erAccompanyId;
	private String erAccompanyCode;
	private String erAccompanyDesc;
	private Set patientDetailsTbls = new HashSet(0);
	private Set episodeDetailsTbls = new HashSet(0);


	// Property accessors

	public Integer getErAccompanyId() {
		return erAccompanyId;
	}

	public void setErAccompanyId(Integer erAccompanyId) {
		this.erAccompanyId = erAccompanyId;
	}

	public String getErAccompanyCode() {
		return erAccompanyCode;
	}

	public void setErAccompanyCode(String erAccompanyCode) {
		this.erAccompanyCode = erAccompanyCode;
	}

	public String getErAccompanyDesc() {
		return this.erAccompanyDesc;
	}

	public void setErAccompanyDesc(String erAccompanyDesc) {
		this.erAccompanyDesc = erAccompanyDesc;
	}

	public Set getPatientDetailsTbls() {
		return this.patientDetailsTbls;
	}

	public void setPatientDetailsTbls(Set patientDetailsTbls) {
		this.patientDetailsTbls = patientDetailsTbls;
	}

	public Set getEpisodeDetailsTbls() {
		return this.episodeDetailsTbls;
	}

	public void setEpisodeDetailsTbls(Set episodeDetailsTbls) {
		this.episodeDetailsTbls = episodeDetailsTbls;
	}

}