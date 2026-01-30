package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MmfiTransHeaderPostTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MmfiTransHeaderPostTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer postingHeaderId;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private String documentId;
	private Integer fiscalYear;
	private Date documentDate;
	private Date postingDate;
	private Integer period;
	private Set mmfiTransItemPostTbls = new HashSet(0);
	private String generatedBy;
	private Date generatedDate;

	// Constructors

	/** default constructor */
	public MmfiTransHeaderPostTbl() {
	}

	/** full constructor */
	public MmfiTransHeaderPostTbl(MasterCurrencyTbl masterCurrencyTbl,
			MasterServiceEntityTbl masterServiceEntityTbl, String documentId,
			Integer fiscalYear, Date documentDate, Date postingDate,
			Integer period, Set mmfiTransItemPostTbls) {
		this.masterCurrencyTbl = masterCurrencyTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.documentId = documentId;
		this.fiscalYear = fiscalYear;
		this.documentDate = documentDate;
		this.postingDate = postingDate;
		this.period = period;
		this.mmfiTransItemPostTbls = mmfiTransItemPostTbls;
	}

	// Property accessors
	
	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Integer getPostingHeaderId() {
		return this.postingHeaderId;
	}

	public void setPostingHeaderId(Integer postingHeaderId) {
		this.postingHeaderId = postingHeaderId;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return this.masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public String getDocumentId() {
		return this.documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public Integer getFiscalYear() {
		return this.fiscalYear;
	}

	public void setFiscalYear(Integer fiscalYear) {
		this.fiscalYear = fiscalYear;
	}

	public Date getDocumentDate() {
		return this.documentDate;
	}

	public void setDocumentDate(Date documentDate) {
		this.documentDate = documentDate;
	}

	public Date getPostingDate() {
		return this.postingDate;
	}

	public void setPostingDate(Date postingDate) {
		this.postingDate = postingDate;
	}

	public Integer getPeriod() {
		return this.period;
	}

	public void setPeriod(Integer period) {
		this.period = period;
	}

	public Set getMmfiTransItemPostTbls() {
		return this.mmfiTransItemPostTbls;
	}

	public void setMmfiTransItemPostTbls(Set mmfiTransItemPostTbls) {
		this.mmfiTransItemPostTbls = mmfiTransItemPostTbls;
	}

}