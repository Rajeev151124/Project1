package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class MasterOrganisumTbl extends ActionForm {
	
private Integer  organisumId;
private String organisumDesc;

public Integer getOrganisumId() {
	return organisumId;
}
public void setOrganisumId(Integer organisumId) {
	this.organisumId = organisumId;
}
public String getOrganisumDesc() {
	return organisumDesc;
}
public void setOrganisumDesc(String organisumDesc) {
	this.organisumDesc = organisumDesc;
}

}
