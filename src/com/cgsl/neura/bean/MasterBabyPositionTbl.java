package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterBabyPositionTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterBabyPositionTbl extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer babyPositionId;
	private String babyPositionDesc;
	private Set stage2MaternalDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterBabyPositionTbl() {
	}

	/** full constructor */
	public MasterBabyPositionTbl(String babyPositionDesc,
			Set stage2MaternalDetailsTbls) {
		this.babyPositionDesc = babyPositionDesc;
		this.stage2MaternalDetailsTbls = stage2MaternalDetailsTbls;
	}

	// Property accessors

	public Integer getBabyPositionId() {
		return this.babyPositionId;
	}

	public void setBabyPositionId(Integer babyPositionId) {
		this.babyPositionId = babyPositionId;
	}

	public String getBabyPositionDesc() {
		return this.babyPositionDesc;
	}

	public void setBabyPositionDesc(String babyPositionDesc) {
		this.babyPositionDesc = babyPositionDesc;
	}

	public Set getStage2MaternalDetailsTbls() {
		return this.stage2MaternalDetailsTbls;
	}

	public void setStage2MaternalDetailsTbls(Set stage2MaternalDetailsTbls) {
		this.stage2MaternalDetailsTbls = stage2MaternalDetailsTbls;
	}

}