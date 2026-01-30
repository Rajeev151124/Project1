package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * CreatePostingPeriodTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CreatePostingPeriodTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer id;
	private MasterLanguageTbl masterLanguageTbl;
	private String fiscalYearVariantCode;
	private String fiscalMonth;
	private String fiscalDay;
	private Integer period;
	private String description;
	private String yearShift;

	// Constructors

	/** default constructor */
	public CreatePostingPeriodTbl() {
	}

	/** full constructor */
	public CreatePostingPeriodTbl(MasterLanguageTbl masterLanguageTbl,
			String fiscalYearVariantCode, String fiscalMonth, String fiscalDay,
			Integer period, String description, String yearShift) {
		this.masterLanguageTbl = masterLanguageTbl;
		this.fiscalYearVariantCode = fiscalYearVariantCode;
		this.fiscalMonth = fiscalMonth;
		this.fiscalDay = fiscalDay;
		this.period = period;
		this.description = description;
		this.yearShift = yearShift;
	}

	// Property accessors

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public MasterLanguageTbl getMasterLanguageTbl() {
		return this.masterLanguageTbl;
	}

	public void setMasterLanguageTbl(MasterLanguageTbl masterLanguageTbl) {
		this.masterLanguageTbl = masterLanguageTbl;
	}

	public String getFiscalYearVariantCode() {
		return this.fiscalYearVariantCode;
	}

	public void setFiscalYearVariantCode(String fiscalYearVariantCode) {
		this.fiscalYearVariantCode = fiscalYearVariantCode;
	}

	public String getFiscalMonth() {
		return this.fiscalMonth;
	}

	public void setFiscalMonth(String fiscalMonth) {
		this.fiscalMonth = fiscalMonth;
	}

	public String getFiscalDay() {
		return this.fiscalDay;
	}

	public void setFiscalDay(String fiscalDay) {
		this.fiscalDay = fiscalDay;
	}

	public Integer getPeriod() {
		return this.period;
	}

	public void setPeriod(Integer period) {
		this.period = period;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getYearShift() {
		return this.yearShift;
	}

	public void setYearShift(String yearShift) {
		this.yearShift = yearShift;
	}

}