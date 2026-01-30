package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterOralCavityTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterOralCavityTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer oralCavityId;
	private String oralCavityDesc;
	private Set preAnesthesiaCheckupTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterOralCavityTbl() {
	}

	/** full constructor */
	public MasterOralCavityTbl(String oralCavityDesc,
			Set preAnesthesiaCheckupTbls) {
		this.oralCavityDesc = oralCavityDesc;
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

	// Property accessors

	public Integer getOralCavityId() {
		return this.oralCavityId;
	}

	public void setOralCavityId(Integer oralCavityId) {
		this.oralCavityId = oralCavityId;
	}

	public String getOralCavityDesc() {
		return this.oralCavityDesc;
	}

	public void setOralCavityDesc(String oralCavityDesc) {
		this.oralCavityDesc = oralCavityDesc;
	}

	public Set getPreAnesthesiaCheckupTbls() {
		return this.preAnesthesiaCheckupTbls;
	}

	public void setPreAnesthesiaCheckupTbls(Set preAnesthesiaCheckupTbls) {
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

}