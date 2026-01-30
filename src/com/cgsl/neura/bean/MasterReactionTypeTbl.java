package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterReactionTypeTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterReactionTypeTbl extends ActionForm {

	// Fields

	private Long reactionId;
	private String reactionDesc;
	private Set bbComponentSplittingTbls = new HashSet(0);


	// Property accessors

	public Long getReactionId() {
		return this.reactionId;
	}

	public void setReactionId(Long reactionId) {
		this.reactionId = reactionId;
	}

	public String getReactionDesc() {
		return this.reactionDesc;
	}

	public void setReactionDesc(String reactionDesc) {
		this.reactionDesc = reactionDesc;
	}

	public Set getBbComponentSplittingTbls() {
		return this.bbComponentSplittingTbls;
	}

	public void setBbComponentSplittingTbls(Set bbComponentSplittingTbls) {
		this.bbComponentSplittingTbls = bbComponentSplittingTbls;
	}

}