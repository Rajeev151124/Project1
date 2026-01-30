package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterCareTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class MasterCareTypeTbl  extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer careId;
	private String careDesc;
	private String episodeType;

	// Constructors

	/** default constructor */
	public MasterCareTypeTbl() {
	}

	/** full constructor */
	public MasterCareTypeTbl(String careDesc) {
		this.careDesc = careDesc;
	}

	// Property accessors

	public Integer getCareId() {
		return this.careId;
	}

	public void setCareId(Integer careId) {
		this.careId = careId;
	}

	public String getCareDesc() {
		return this.careDesc;
	}

	public void setCareDesc(String careDesc) {
		this.careDesc = careDesc;
	}

	public String getEpisodeType() {
		return episodeType;
	}

	public void setEpisodeType(String episodeType) {
		this.episodeType = episodeType;
	}
	
}