package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterMallumpattiClassessTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMallumpattiClassessTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer mallumpattiClassessId;
	private String mallumPattiClassessShortDesc;
	private String mallumpattiClassessLongDesc;
	private Set preAnesthesiaCheckupTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterMallumpattiClassessTbl() {
	}

	/** full constructor */
	public MasterMallumpattiClassessTbl(String mallumPattiClassessShortDesc,
			String mallumpattiClassessLongDesc, Set preAnesthesiaCheckupTbls) {
		this.mallumPattiClassessShortDesc = mallumPattiClassessShortDesc;
		this.mallumpattiClassessLongDesc = mallumpattiClassessLongDesc;
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

	// Property accessors

	public Integer getMallumpattiClassessId() {
		return this.mallumpattiClassessId;
	}

	public void setMallumpattiClassessId(Integer mallumpattiClassessId) {
		this.mallumpattiClassessId = mallumpattiClassessId;
	}

	public String getMallumPattiClassessShortDesc() {
		return this.mallumPattiClassessShortDesc;
	}

	public void setMallumPattiClassessShortDesc(
			String mallumPattiClassessShortDesc) {
		this.mallumPattiClassessShortDesc = mallumPattiClassessShortDesc;
	}

	public String getMallumpattiClassessLongDesc() {
		return this.mallumpattiClassessLongDesc;
	}

	public void setMallumpattiClassessLongDesc(
			String mallumpattiClassessLongDesc) {
		this.mallumpattiClassessLongDesc = mallumpattiClassessLongDesc;
	}

	public Set getPreAnesthesiaCheckupTbls() {
		return this.preAnesthesiaCheckupTbls;
	}

	public void setPreAnesthesiaCheckupTbls(Set preAnesthesiaCheckupTbls) {
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

}