package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class RoleBasedDiscountTbl extends ActionForm implements java.io.Serializable{
	
	
private Integer rolebaseddiscuntid;
private MasterRoleTbl masterRoleTbl;
private MasterBillHeadsTbl masterBillHeadsTbl;
private Integer discount;



public Integer getRolebaseddiscuntid() {
	return rolebaseddiscuntid;
}
public void setRolebaseddiscuntid(Integer rolebaseddiscuntid) {
	this.rolebaseddiscuntid = rolebaseddiscuntid;
}
public MasterRoleTbl getMasterRoleTbl() {
	return masterRoleTbl;
}
public void setMasterRoleTbl(MasterRoleTbl masterRoleTbl) {
	this.masterRoleTbl = masterRoleTbl;
}
public MasterBillHeadsTbl getMasterBillHeadsTbl() {
	return masterBillHeadsTbl;
}
public void setMasterBillHeadsTbl(MasterBillHeadsTbl masterBillHeadsTbl) {
	this.masterBillHeadsTbl = masterBillHeadsTbl;
}
public Integer getDiscount() {
	return discount;
}
public void setDiscount(Integer discount) {
	this.discount = discount;
}

}
