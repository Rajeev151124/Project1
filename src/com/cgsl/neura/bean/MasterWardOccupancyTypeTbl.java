package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class MasterWardOccupancyTypeTbl extends ActionForm implements java.io.Serializable {
	
	// Fields
	
	private Integer	wardOccupancyId;
	private MasterCountryTbl masterCountryTbl;
	private String wardOccupancyTypeDesc;
//	private String wardOccupancyTypeCode;
	private String businessTransactionType;
	
	public Integer getWardOccupancyId() {
		return wardOccupancyId;
	}
	public void setWardOccupancyId(Integer wardOccupancyId) {
		this.wardOccupancyId = wardOccupancyId;
	}
	public MasterCountryTbl getMasterCountryTbl() {
		return masterCountryTbl;
	}
	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}
	public String getWardOccupancyTypeDesc() {
		return wardOccupancyTypeDesc;
	}
	public void setWardOccupancyTypeDesc(String wardOccupancyTypeDesc) {
		this.wardOccupancyTypeDesc = wardOccupancyTypeDesc;
	}
//	public String getWardOccupancyTypeCode() {
//		return wardOccupancyTypeCode;
//	}
//	public void setWardOccupancyTypeCode(String wardOccupancyTypeCode) {
//		this.wardOccupancyTypeCode = wardOccupancyTypeCode;
//	}
	public String getBusinessTransactionType() {
		return businessTransactionType;
	}
	public void setBusinessTransactionType(String businessTransactionType) {
		this.businessTransactionType = businessTransactionType;
	}
}

