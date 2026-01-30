package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MsFormOfDosageSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsFormOfDosageSpTbl implements java.io.Serializable {

	// Fields

	private String formOfDosageSpId;
	private String formOfDosageSpDesc;
	private Set msMatServiceHeaderSpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MsFormOfDosageSpTbl() {
	}

	/** minimal constructor */
	public MsFormOfDosageSpTbl(String formOfDosageSpId) {
		this.formOfDosageSpId = formOfDosageSpId;
	}

	/** full constructor */
	public MsFormOfDosageSpTbl(String formOfDosageSpId,
			String formOfDosageSpDesc, Set msMatServiceHeaderSpTbls) {
		this.formOfDosageSpId = formOfDosageSpId;
		this.formOfDosageSpDesc = formOfDosageSpDesc;
		this.msMatServiceHeaderSpTbls = msMatServiceHeaderSpTbls;
	}

	// Property accessors

	public String getFormOfDosageSpId() {
		return this.formOfDosageSpId;
	}

	public void setFormOfDosageSpId(String formOfDosageSpId) {
		this.formOfDosageSpId = formOfDosageSpId;
	}

	public String getFormOfDosageSpDesc() {
		return this.formOfDosageSpDesc;
	}

	public void setFormOfDosageSpDesc(String formOfDosageSpDesc) {
		this.formOfDosageSpDesc = formOfDosageSpDesc;
	}

	public Set getMsMatServiceHeaderSpTbls() {
		return this.msMatServiceHeaderSpTbls;
	}

	public void setMsMatServiceHeaderSpTbls(Set msMatServiceHeaderSpTbls) {
		this.msMatServiceHeaderSpTbls = msMatServiceHeaderSpTbls;
	}

}