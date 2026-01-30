package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class MasterFollowupTypeTbl extends ActionForm implements java.io.Serializable {

	private Integer opFollowupTypeId;
	private String followupTypeDesc;

	public Integer getOpFollowupTypeId() {
		return opFollowupTypeId;
	}

	public void setOpFollowupTypeId(Integer opFollowupTypeId) {
		this.opFollowupTypeId = opFollowupTypeId;
	}

	public String getFollowupTypeDesc() {
		return followupTypeDesc;
	}

	public void setFollowupTypeDesc(String followupTypeDesc) {
		this.followupTypeDesc = followupTypeDesc;
	}

}
