package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterRadiologyLabTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterRadiologyLabTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer roomId;
	private MasterRadiologyTestTypeTbl masterRadiologyTestTypeTbl;
	private String roomDesc;

	// Constructors

	/** default constructor */
	public MasterRadiologyLabTbl() {
	}

	/** full constructor */
	public MasterRadiologyLabTbl(
			MasterRadiologyTestTypeTbl masterRadiologyTestTypeTbl,
			String roomDesc) {
		this.masterRadiologyTestTypeTbl = masterRadiologyTestTypeTbl;
		this.roomDesc = roomDesc;
	}

	// Property accessors

	public Integer getRoomId() {
		return this.roomId;
	}

	public void setRoomId(Integer roomId) {
		this.roomId = roomId;
	}

	public MasterRadiologyTestTypeTbl getMasterRadiologyTestTypeTbl() {
		return this.masterRadiologyTestTypeTbl;
	}

	public void setMasterRadiologyTestTypeTbl(
			MasterRadiologyTestTypeTbl masterRadiologyTestTypeTbl) {
		this.masterRadiologyTestTypeTbl = masterRadiologyTestTypeTbl;
	}

	public String getRoomDesc() {
		return this.roomDesc;
	}

	public void setRoomDesc(String roomDesc) {
		this.roomDesc = roomDesc;
	}

}