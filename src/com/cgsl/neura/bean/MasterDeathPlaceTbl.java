package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterDeathPlaceTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDeathPlaceTbl extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer deathPlaceId;
	private String deathPlaceDesc;

	// Constructors

	/** default constructor */
	public MasterDeathPlaceTbl() {
	}

	/** full constructor */
	public MasterDeathPlaceTbl(String deathPlaceDesc) {
		this.deathPlaceDesc = deathPlaceDesc;
	}

	// Property accessors

	public Integer getDeathPlaceId() {
		return this.deathPlaceId;
	}

	public void setDeathPlaceId(Integer deathPlaceId) {
		this.deathPlaceId = deathPlaceId;
	}

	public String getDeathPlaceDesc() {
		return this.deathPlaceDesc;
	}

	public void setDeathPlaceDesc(String deathPlaceDesc) {
		this.deathPlaceDesc = deathPlaceDesc;
	}

}