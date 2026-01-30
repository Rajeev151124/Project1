package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class EpisodeIdGenerationTbl extends ActionForm {

	// Fields

	private Integer episodeGenerateId;
	private String prefix;
	private String yearName;
	private String monthName;
	private Date dateName;
	private String currentNo;
	public Integer getEpisodeGenerateId() {
		return episodeGenerateId;
	}
	public void setEpisodeGenerateId(Integer episodeGenerateId) {
		this.episodeGenerateId = episodeGenerateId;
	}
	public String getPrefix() {
		return prefix;
	}
	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}
	public String getYearName() {
		return yearName;
	}
	public void setYearName(String yearName) {
		this.yearName = yearName;
	}
	public String getMonthName() {
		return monthName;
	}
	public void setMonthName(String monthName) {
		this.monthName = monthName;
	}
	public Date getDateName() {
		return dateName;
	}
	public void setDateName(Date dateName) {
		this.dateName = dateName;
	}
	public String getCurrentNo() {
		return currentNo;
	}
	public void setCurrentNo(String currentNo) {
		this.currentNo = currentNo;
	}
	

}

