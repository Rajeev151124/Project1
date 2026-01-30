package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * OpenClosePostingPeriodsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OpenClosePostingPeriodsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer openClosePostingPeriodsId;
	private MasterPostingPeriodVariantTbl masterPostingPeriodVariantTbl;
	private MasterAccountTypeTbl masterAccountTypeTbl;
	private Integer fromAccountNo;
	private Integer toAccountNo;
	private Integer fromPeriod;
	private Integer fromFiscalYear;
	private Integer toPeriod;
	private Integer toFiscalYear;
	private Integer fromPeriod1;
	private Integer fromFiscalYear1;
	private Integer toPeriod1;
	private Integer toFiscalYear1;
	private String generatedBy;

	// Constructors

	/** default constructor */
	public OpenClosePostingPeriodsTbl() {
	}

	/** minimal constructor */
	public OpenClosePostingPeriodsTbl(MasterAccountTypeTbl masterAccountTypeTbl) {
		this.masterAccountTypeTbl = masterAccountTypeTbl;
	}

	/** full constructor */
	public OpenClosePostingPeriodsTbl(
			MasterPostingPeriodVariantTbl masterPostingPeriodVariantTbl,
			MasterAccountTypeTbl masterAccountTypeTbl, Integer fromAccountNo,
			Integer toAccountNo, Integer fromPeriod, Integer fromFiscalYear,
			Integer toPeriod, Integer toFiscalYear, Integer fromPeriod1,
			Integer fromFiscalYear1, Integer toPeriod1, Integer toFiscalYear1) {
		this.masterPostingPeriodVariantTbl = masterPostingPeriodVariantTbl;
		this.masterAccountTypeTbl = masterAccountTypeTbl;
		this.fromAccountNo = fromAccountNo;
		this.toAccountNo = toAccountNo;
		this.fromPeriod = fromPeriod;
		this.fromFiscalYear = fromFiscalYear;
		this.toPeriod = toPeriod;
		this.toFiscalYear = toFiscalYear;
		this.fromPeriod1 = fromPeriod1;
		this.fromFiscalYear1 = fromFiscalYear1;
		this.toPeriod1 = toPeriod1;
		this.toFiscalYear1 = toFiscalYear1;
	}

	// Property accessors

	public Integer getOpenClosePostingPeriodsId() {
		return this.openClosePostingPeriodsId;
	}

	public void setOpenClosePostingPeriodsId(Integer openClosePostingPeriodsId) {
		this.openClosePostingPeriodsId = openClosePostingPeriodsId;
	}

	public MasterPostingPeriodVariantTbl getMasterPostingPeriodVariantTbl() {
		return this.masterPostingPeriodVariantTbl;
	}

	public void setMasterPostingPeriodVariantTbl(
			MasterPostingPeriodVariantTbl masterPostingPeriodVariantTbl) {
		this.masterPostingPeriodVariantTbl = masterPostingPeriodVariantTbl;
	}

	public MasterAccountTypeTbl getMasterAccountTypeTbl() {
		return this.masterAccountTypeTbl;
	}

	public void setMasterAccountTypeTbl(
			MasterAccountTypeTbl masterAccountTypeTbl) {
		this.masterAccountTypeTbl = masterAccountTypeTbl;
	}

	public Integer getFromAccountNo() {
		return this.fromAccountNo;
	}

	public void setFromAccountNo(Integer fromAccountNo) {
		this.fromAccountNo = fromAccountNo;
	}

	public Integer getToAccountNo() {
		return this.toAccountNo;
	}

	public void setToAccountNo(Integer toAccountNo) {
		this.toAccountNo = toAccountNo;
	}

	public Integer getFromPeriod() {
		return this.fromPeriod;
	}

	public void setFromPeriod(Integer fromPeriod) {
		this.fromPeriod = fromPeriod;
	}

	public Integer getFromFiscalYear() {
		return this.fromFiscalYear;
	}

	public void setFromFiscalYear(Integer fromFiscalYear) {
		this.fromFiscalYear = fromFiscalYear;
	}

	public Integer getToPeriod() {
		return this.toPeriod;
	}

	public void setToPeriod(Integer toPeriod) {
		this.toPeriod = toPeriod;
	}

	public Integer getToFiscalYear() {
		return this.toFiscalYear;
	}

	public void setToFiscalYear(Integer toFiscalYear) {
		this.toFiscalYear = toFiscalYear;
	}

	public Integer getFromPeriod1() {
		return this.fromPeriod1;
	}

	public void setFromPeriod1(Integer fromPeriod1) {
		this.fromPeriod1 = fromPeriod1;
	}

	public Integer getFromFiscalYear1() {
		return this.fromFiscalYear1;
	}

	public void setFromFiscalYear1(Integer fromFiscalYear1) {
		this.fromFiscalYear1 = fromFiscalYear1;
	}

	public Integer getToPeriod1() {
		return this.toPeriod1;
	}

	public void setToPeriod1(Integer toPeriod1) {
		this.toPeriod1 = toPeriod1;
	}

	public Integer getToFiscalYear1() {
		return this.toFiscalYear1;
	}

	public void setToFiscalYear1(Integer toFiscalYear1) {
		this.toFiscalYear1 = toFiscalYear1;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

}