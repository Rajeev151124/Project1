package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterSecurityQuestionTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterSecurityQuestionTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer questionId;
	private String questionDesc;
	private Set userProfilesTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterSecurityQuestionTbl() {
	}

	/** minimal constructor */
	public MasterSecurityQuestionTbl(String questionDesc) {
		this.questionDesc = questionDesc;
	}

	/** full constructor */
	public MasterSecurityQuestionTbl(String questionDesc, Set userProfilesTbls) {
		this.questionDesc = questionDesc;
		this.userProfilesTbls = userProfilesTbls;
	}

	// Property accessors

	public Integer getQuestionId() {
		return this.questionId;
	}

	public void setQuestionId(Integer questionId) {
		this.questionId = questionId;
	}

	public String getQuestionDesc() {
		return this.questionDesc;
	}

	public void setQuestionDesc(String questionDesc) {
		this.questionDesc = questionDesc;
	}

	public Set getUserProfilesTbls() {
		return this.userProfilesTbls;
	}

	public void setUserProfilesTbls(Set userProfilesTbls) {
		this.userProfilesTbls = userProfilesTbls;
	}

}