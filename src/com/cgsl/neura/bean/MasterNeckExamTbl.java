package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterNeckExamTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterNeckExamTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer neckExamId;
	private String neckExamDesc;
	private Set preAnesthesiaCheckupTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterNeckExamTbl() {
	}

	/** full constructor */
	public MasterNeckExamTbl(String neckExamDesc, Set preAnesthesiaCheckupTbls) {
		this.neckExamDesc = neckExamDesc;
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

	// Property accessors

	public Integer getNeckExamId() {
		return this.neckExamId;
	}

	public void setNeckExamId(Integer neckExamId) {
		this.neckExamId = neckExamId;
	}

	public String getNeckExamDesc() {
		return this.neckExamDesc;
	}

	public void setNeckExamDesc(String neckExamDesc) {
		this.neckExamDesc = neckExamDesc;
	}

	public Set getPreAnesthesiaCheckupTbls() {
		return this.preAnesthesiaCheckupTbls;
	}

	public void setPreAnesthesiaCheckupTbls(Set preAnesthesiaCheckupTbls) {
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

}