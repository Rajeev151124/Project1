package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class MasterHeadNeckSubsiteTbl implements java.io.Serializable{
	private Integer headneckSubId;
	private String headneckSubDesc;
	private MasterHeadNeckSiteTbl masterHeadNeckSiteTbl;
	public Integer getHeadneckSubId() {
		return headneckSubId;
	}
	public void setHeadneckSubId(Integer headneckSubId) {
		this.headneckSubId = headneckSubId;
	}
	public String getHeadneckSubDesc() {
		return headneckSubDesc;
	}
	public void setHeadneckSubDesc(String headneckSubDesc) {
		this.headneckSubDesc = headneckSubDesc;
	}
	public MasterHeadNeckSiteTbl getMasterHeadNeckSiteTbl() {
		return masterHeadNeckSiteTbl;
	}
	public void setMasterHeadNeckSiteTbl(MasterHeadNeckSiteTbl masterHeadNeckSiteTbl) {
		this.masterHeadNeckSiteTbl = masterHeadNeckSiteTbl;
	}
	
}
