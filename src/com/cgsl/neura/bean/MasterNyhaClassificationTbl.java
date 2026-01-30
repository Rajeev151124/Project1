package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterNyhaClassificationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterNyhaClassificationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer nyhaClassificationId;
	private String nyhaClassificationShortDesc;
	private String nyhaClassificationLongDesc;
	private Set preAnesthesiaCheckupTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterNyhaClassificationTbl() {
	}

	/** full constructor */
	public MasterNyhaClassificationTbl(String nyhaClassificationShortDesc,
			String nyhaClassificationLongDesc, Set preAnesthesiaCheckupTbls) {
		this.nyhaClassificationShortDesc = nyhaClassificationShortDesc;
		this.nyhaClassificationLongDesc = nyhaClassificationLongDesc;
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

	// Property accessors

	public Integer getNyhaClassificationId() {
		return this.nyhaClassificationId;
	}

	public void setNyhaClassificationId(Integer nyhaClassificationId) {
		this.nyhaClassificationId = nyhaClassificationId;
	}

	public String getNyhaClassificationShortDesc() {
		return this.nyhaClassificationShortDesc;
	}

	public void setNyhaClassificationShortDesc(
			String nyhaClassificationShortDesc) {
		this.nyhaClassificationShortDesc = nyhaClassificationShortDesc;
	}

	public String getNyhaClassificationLongDesc() {
		return this.nyhaClassificationLongDesc;
	}

	public void setNyhaClassificationLongDesc(String nyhaClassificationLongDesc) {
		this.nyhaClassificationLongDesc = nyhaClassificationLongDesc;
	}

	public Set getPreAnesthesiaCheckupTbls() {
		return this.preAnesthesiaCheckupTbls;
	}

	public void setPreAnesthesiaCheckupTbls(Set preAnesthesiaCheckupTbls) {
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

}