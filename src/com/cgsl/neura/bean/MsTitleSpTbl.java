package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MsTitleSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsTitleSpTbl implements java.io.Serializable {

	// Fields

	private String titleSpCode;
	private MsLanguageSpTbl msLanguageSpTbl;
	private String titleDesc;
	private Set msCustomerSpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MsTitleSpTbl() {
	}

	/** minimal constructor */
	public MsTitleSpTbl(String titleSpCode) {
		this.titleSpCode = titleSpCode;
	}

	/** full constructor */
	public MsTitleSpTbl(String titleSpCode, MsLanguageSpTbl msLanguageSpTbl,
			String titleDesc, Set msCustomerSpTbls) {
		this.titleSpCode = titleSpCode;
		this.msLanguageSpTbl = msLanguageSpTbl;
		this.titleDesc = titleDesc;
		this.msCustomerSpTbls = msCustomerSpTbls;
	}

	// Property accessors

	public String getTitleSpCode() {
		return this.titleSpCode;
	}

	public void setTitleSpCode(String titleSpCode) {
		this.titleSpCode = titleSpCode;
	}

	public MsLanguageSpTbl getMsLanguageSpTbl() {
		return this.msLanguageSpTbl;
	}

	public void setMsLanguageSpTbl(MsLanguageSpTbl msLanguageSpTbl) {
		this.msLanguageSpTbl = msLanguageSpTbl;
	}

	public String getTitleDesc() {
		return this.titleDesc;
	}

	public void setTitleDesc(String titleDesc) {
		this.titleDesc = titleDesc;
	}

	public Set getMsCustomerSpTbls() {
		return this.msCustomerSpTbls;
	}

	public void setMsCustomerSpTbls(Set msCustomerSpTbls) {
		this.msCustomerSpTbls = msCustomerSpTbls;
	}

}