package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class MasterHeadNeckSiteTbl implements java.io.Serializable{
	private Integer headneckId;
	private String headneckDesc;
	public Integer getHeadneckId() {
		return headneckId;
	}
	public void setHeadneckId(Integer headneckId) {
		this.headneckId = headneckId;
	}
	public String getHeadneckDesc() {
		return headneckDesc;
	}
	public void setHeadneckDesc(String headneckDesc) {
		this.headneckDesc = headneckDesc;
	}
}
