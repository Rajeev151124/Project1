package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterAnesthesiaPlanTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAnesthesiaPlanTbl extends ActionForm implements java.io.Serializable {

	private static final long serialVersionUID = 5624414341584591206L;
	private Integer anesthesiaPlanId;
	private String anesthesiaPlanDesc;
	private Set preAnesthesiaCheckupTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterAnesthesiaPlanTbl() {
	}

	/** full constructor */
	public MasterAnesthesiaPlanTbl(String anesthesiaPlanDesc
			,Set preAnesthesiaCheckupTbls
			) {
		this.anesthesiaPlanDesc = anesthesiaPlanDesc;
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

	// Property accessors

	public Integer getAnesthesiaPlanId() {
		return this.anesthesiaPlanId;
	}

	public void setAnesthesiaPlanId(Integer anesthesiaPlanId) {
		this.anesthesiaPlanId = anesthesiaPlanId;
	}

	public String getAnesthesiaPlanDesc() {
		return this.anesthesiaPlanDesc;
	}

	public void setAnesthesiaPlanDesc(String anesthesiaPlanDesc) {
		this.anesthesiaPlanDesc = anesthesiaPlanDesc;
	}

	public Set getPreAnesthesiaCheckupTbls() {
		return this.preAnesthesiaCheckupTbls;
	}

	public void setPreAnesthesiaCheckupTbls(Set preAnesthesiaCheckupTbls) {
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

}