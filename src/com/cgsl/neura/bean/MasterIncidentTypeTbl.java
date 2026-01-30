package com.cgsl.neura.bean;


/**
 * MasterDepartmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterIncidentTypeTbl  implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// Fields

	private Integer incidentTypeId;
	private String incidentTypeDesc;
	
	
	public Integer getIncidentTypeId() {
		return incidentTypeId;
	}
	public void setIncidentTypeId(Integer incidentTypeId) {
		this.incidentTypeId = incidentTypeId;
	}
	public String getIncidentTypeDesc() {
		return incidentTypeDesc;
	}
	public void setIncidentTypeDesc(String incidentTypeDesc) {
		this.incidentTypeDesc = incidentTypeDesc;
	}
	
	

}