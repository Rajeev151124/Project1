package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterEligibilityPlanTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterEligibilityPlanTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer eligibilityPlanId;
	private String eligibilityPlanDesc;
	private Set episodePayerPlanTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterEligibilityPlanTbl() {
	}

	/** full constructor */
	public MasterEligibilityPlanTbl(String eligibilityPlanDesc,
			Set episodePayerPlanTbls) {
		this.eligibilityPlanDesc = eligibilityPlanDesc;
		this.episodePayerPlanTbls = episodePayerPlanTbls;
	}

	// Property accessors

	public Integer getEligibilityPlanId() {
		return this.eligibilityPlanId;
	}

	public void setEligibilityPlanId(Integer eligibilityPlanId) {
		this.eligibilityPlanId = eligibilityPlanId;
	}

	public String getEligibilityPlanDesc() {
		return this.eligibilityPlanDesc;
	}

	public void setEligibilityPlanDesc(String eligibilityPlanDesc) {
		this.eligibilityPlanDesc = eligibilityPlanDesc;
	}

	public Set getEpisodePayerPlanTbls() {
		return this.episodePayerPlanTbls;
	}

	public void setEpisodePayerPlanTbls(Set episodePayerPlanTbls) {
		this.episodePayerPlanTbls = episodePayerPlanTbls;
	}

}