package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MsLanguageSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsLanguageSpTbl implements java.io.Serializable {

	// Fields

	private String languageSpCode;
	private String langaugeSpDesc;
	private Set msTitleSpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MsLanguageSpTbl() {
	}

	/** minimal constructor */
	public MsLanguageSpTbl(String languageSpCode) {
		this.languageSpCode = languageSpCode;
	}

	/** full constructor */
	public MsLanguageSpTbl(String languageSpCode, String langaugeSpDesc,
			Set msTitleSpTbls) {
		this.languageSpCode = languageSpCode;
		this.langaugeSpDesc = langaugeSpDesc;
		this.msTitleSpTbls = msTitleSpTbls;
	}

	// Property accessors

	public String getLanguageSpCode() {
		return this.languageSpCode;
	}

	public void setLanguageSpCode(String languageSpCode) {
		this.languageSpCode = languageSpCode;
	}

	public String getLangaugeSpDesc() {
		return this.langaugeSpDesc;
	}

	public void setLangaugeSpDesc(String langaugeSpDesc) {
		this.langaugeSpDesc = langaugeSpDesc;
	}

	public Set getMsTitleSpTbls() {
		return this.msTitleSpTbls;
	}

	public void setMsTitleSpTbls(Set msTitleSpTbls) {
		this.msTitleSpTbls = msTitleSpTbls;
	}

}