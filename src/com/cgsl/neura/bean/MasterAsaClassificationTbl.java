package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterAsaClassificationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterAsaClassificationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer asaClassificationId;
	private String asaClassificationDesc;
	private Set preAnesthesiaCheckupTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterAsaClassificationTbl() {
	}

	/** full constructor */
	public MasterAsaClassificationTbl(String asaClassificationDesc,
			Set preAnesthesiaCheckupTbls) {
		this.asaClassificationDesc = asaClassificationDesc;
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

	// Property accessors

	public Integer getAsaClassificationId() {
		return this.asaClassificationId;
	}

	public void setAsaClassificationId(Integer asaClassificationId) {
		this.asaClassificationId = asaClassificationId;
	}

	public String getAsaClassificationDesc() {
		return this.asaClassificationDesc;
	}

	public void setAsaClassificationDesc(String asaClassificationDesc) {
		this.asaClassificationDesc = asaClassificationDesc;
	}

	public Set getPreAnesthesiaCheckupTbls() {
		return this.preAnesthesiaCheckupTbls;
	}

	public void setPreAnesthesiaCheckupTbls(Set preAnesthesiaCheckupTbls) {
		this.preAnesthesiaCheckupTbls = preAnesthesiaCheckupTbls;
	}

}