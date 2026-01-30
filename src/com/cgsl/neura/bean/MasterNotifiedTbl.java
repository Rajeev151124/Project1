package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterNotifiedTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterNotifiedTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer notifiedId;
	private String notifiedBy;
	private Set birthRegistrationTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterNotifiedTbl() {
	}

	/** full constructor */
	public MasterNotifiedTbl(String notifiedBy, Set birthRegistrationTbls) {
		this.notifiedBy = notifiedBy;
		this.birthRegistrationTbls = birthRegistrationTbls;
	}

	// Property accessors

	public Integer getNotifiedId() {
		return this.notifiedId;
	}

	public void setNotifiedId(Integer notifiedId) {
		this.notifiedId = notifiedId;
	}

	public String getNotifiedBy() {
		return this.notifiedBy;
	}

	public void setNotifiedBy(String notifiedBy) {
		this.notifiedBy = notifiedBy;
	}

	public Set getBirthRegistrationTbls() {
		return this.birthRegistrationTbls;
	}

	public void setBirthRegistrationTbls(Set birthRegistrationTbls) {
		this.birthRegistrationTbls = birthRegistrationTbls;
	}

}