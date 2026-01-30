package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MsValuationClassSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsValuationClassSpTbl implements java.io.Serializable {

	// Fields

	private String valuationClassSpId;
	private String valuationClassSpDesc;
	private Set msMatServiceHeaderSpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MsValuationClassSpTbl() {
	}

	/** minimal constructor */
	public MsValuationClassSpTbl(String valuationClassSpId) {
		this.valuationClassSpId = valuationClassSpId;
	}

	/** full constructor */
	public MsValuationClassSpTbl(String valuationClassSpId,
			String valuationClassSpDesc, Set msMatServiceHeaderSpTbls) {
		this.valuationClassSpId = valuationClassSpId;
		this.valuationClassSpDesc = valuationClassSpDesc;
		this.msMatServiceHeaderSpTbls = msMatServiceHeaderSpTbls;
	}

	// Property accessors

	public String getValuationClassSpId() {
		return this.valuationClassSpId;
	}

	public void setValuationClassSpId(String valuationClassSpId) {
		this.valuationClassSpId = valuationClassSpId;
	}

	public String getValuationClassSpDesc() {
		return this.valuationClassSpDesc;
	}

	public void setValuationClassSpDesc(String valuationClassSpDesc) {
		this.valuationClassSpDesc = valuationClassSpDesc;
	}

	public Set getMsMatServiceHeaderSpTbls() {
		return this.msMatServiceHeaderSpTbls;
	}

	public void setMsMatServiceHeaderSpTbls(Set msMatServiceHeaderSpTbls) {
		this.msMatServiceHeaderSpTbls = msMatServiceHeaderSpTbls;
	}

}