package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterCardTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCardTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer cardId;
	private String cardDesc;
	private String cardCode;
	private Set masterSchemeDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCardTbl() {
	}

	/** minimal constructor */
	public MasterCardTbl(Integer cardId) {
		this.cardId = cardId;
	}

	/** full constructor */
	public MasterCardTbl(Integer cardId, String cardDesc, String cardCode,
			Set masterSchemeDetailsTbls) {
		this.cardId = cardId;
		this.cardDesc = cardDesc;
		this.cardCode = cardCode;
		this.masterSchemeDetailsTbls = masterSchemeDetailsTbls;
	}

	// Property accessors

	public Integer getCardId() {
		return this.cardId;
	}

	public void setCardId(Integer cardId) {
		this.cardId = cardId;
	}

	public String getCardDesc() {
		return this.cardDesc;
	}

	public void setCardDesc(String cardDesc) {
		this.cardDesc = cardDesc;
	}

	public String getCardCode() {
		return this.cardCode;
	}

	public void setCardCode(String cardCode) {
		this.cardCode = cardCode;
	}

	public Set getMasterSchemeDetailsTbls() {
		return this.masterSchemeDetailsTbls;
	}

	public void setMasterSchemeDetailsTbls(Set masterSchemeDetailsTbls) {
		this.masterSchemeDetailsTbls = masterSchemeDetailsTbls;
	}

}