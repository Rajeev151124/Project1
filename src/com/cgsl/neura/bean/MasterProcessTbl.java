package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterProcessTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterProcessTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer processId;
	private String processName;
	private Set episodeServiceRenderedTbls = new HashSet(0);
	private Set processTablesTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterProcessTbl() {
	}

	/** full constructor */
	public MasterProcessTbl(String processName, Set episodeServiceRenderedTbls,
			Set processTablesTbls) {
		this.processName = processName;
		this.episodeServiceRenderedTbls = episodeServiceRenderedTbls;
		this.processTablesTbls = processTablesTbls;
	}

	// Property accessors

	public Integer getProcessId() {
		return this.processId;
	}

	public void setProcessId(Integer processId) {
		this.processId = processId;
	}

	public String getProcessName() {
		return this.processName;
	}

	public void setProcessName(String processName) {
		this.processName = processName;
	}

	public Set getEpisodeServiceRenderedTbls() {
		return this.episodeServiceRenderedTbls;
	}

	public void setEpisodeServiceRenderedTbls(Set episodeServiceRenderedTbls) {
		this.episodeServiceRenderedTbls = episodeServiceRenderedTbls;
	}

	public Set getProcessTablesTbls() {
		return this.processTablesTbls;
	}

	public void setProcessTablesTbls(Set processTablesTbls) {
		this.processTablesTbls = processTablesTbls;
	}

}