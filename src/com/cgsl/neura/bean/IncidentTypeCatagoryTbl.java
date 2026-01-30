package com.cgsl.neura.bean;


/**
 * MasterDepartmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IncidentTypeCatagoryTbl  implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// Fields

	private Integer incidentTypeCatagoryId;
	private String incidentTypeCatagoryDesc;
	
	private MasterIncidentTypeTbl masterIncidentTypeTbl;

	public Integer getIncidentTypeCatagoryId() {
		return incidentTypeCatagoryId;
	}

	public void setIncidentTypeCatagoryId(Integer incidentTypeCatagoryId) {
		this.incidentTypeCatagoryId = incidentTypeCatagoryId;
	}

	public String getIncidentTypeCatagoryDesc() {
		return incidentTypeCatagoryDesc;
	}

	public void setIncidentTypeCatagoryDesc(String incidentTypeCatagoryDesc) {
		this.incidentTypeCatagoryDesc = incidentTypeCatagoryDesc;
	}

	public MasterIncidentTypeTbl getMasterIncidentTypeTbl() {
		return masterIncidentTypeTbl;
	}

	public void setMasterIncidentTypeTbl(MasterIncidentTypeTbl masterIncidentTypeTbl) {
		this.masterIncidentTypeTbl = masterIncidentTypeTbl;
	}
	
	
	

}