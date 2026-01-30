package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterDegreeTearTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDegreeTearTbl extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer degreeTearId;
	private String degreeTearDesc;
	private Set stage2MaternalDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterDegreeTearTbl() {
	}

	/** full constructor */
	public MasterDegreeTearTbl(String degreeTearDesc,
			Set stage2MaternalDetailsTbls) {
		this.degreeTearDesc = degreeTearDesc;
		this.stage2MaternalDetailsTbls = stage2MaternalDetailsTbls;
	}

	// Property accessors

	public Integer getDegreeTearId() {
		return this.degreeTearId;
	}

	public void setDegreeTearId(Integer degreeTearId) {
		this.degreeTearId = degreeTearId;
	}

	public String getDegreeTearDesc() {
		return this.degreeTearDesc;
	}

	public void setDegreeTearDesc(String degreeTearDesc) {
		this.degreeTearDesc = degreeTearDesc;
	}

	public Set getStage2MaternalDetailsTbls() {
		return this.stage2MaternalDetailsTbls;
	}

	public void setStage2MaternalDetailsTbls(Set stage2MaternalDetailsTbls) {
		this.stage2MaternalDetailsTbls = stage2MaternalDetailsTbls;
	}

}