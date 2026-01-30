package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterLaundrySetTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterLaundrySetTbl extends ActionForm {

	// Fields

	private Long setId;
	private String setDesc;
	private String setCode;
	private Set masterLaundryItemTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterLaundrySetTbl() {
	}

	/** minimal constructor */
	public MasterLaundrySetTbl(Long setId) {
		this.setId = setId;
	}

	/** full constructor */
	public MasterLaundrySetTbl(Long setId, String setDesc, String setCode,
			Set masterLaundryItemTbls) {
		this.setId = setId;
		this.setDesc = setDesc;
		this.setCode = setCode;
		this.masterLaundryItemTbls = masterLaundryItemTbls;
	}

	// Property accessors

	public Long getSetId() {
		return this.setId;
	}

	public void setSetId(Long setId) {
		this.setId = setId;
	}

	public String getSetDesc() {
		return this.setDesc;
	}

	public void setSetDesc(String setDesc) {
		this.setDesc = setDesc;
	}

	public String getSetCode() {
		return this.setCode;
	}

	public void setSetCode(String setCode) {
		this.setCode = setCode;
	}

	public Set getMasterLaundryItemTbls() {
		return this.masterLaundryItemTbls;
	}

	public void setMasterLaundryItemTbls(Set masterLaundryItemTbls) {
		this.masterLaundryItemTbls = masterLaundryItemTbls;
	}

}