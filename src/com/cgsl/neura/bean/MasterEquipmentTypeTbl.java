package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterEquipmentTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterEquipmentTypeTbl extends ActionForm implements java.io.Serializable {
	// Fields

	private Integer equipmentTypeId;
	private String equipmentTypeDesc;
	private Set equipmentDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterEquipmentTypeTbl() {
	}

	/** full constructor */
	public MasterEquipmentTypeTbl(String equipmentTypeDesc,
			Set equipmentDetailsTbls) {
		this.equipmentTypeDesc = equipmentTypeDesc;
		this.equipmentDetailsTbls = equipmentDetailsTbls;
	}

	// Property accessors

	public Integer getEquipmentTypeId() {
		return this.equipmentTypeId;
	}

	public void setEquipmentTypeId(Integer equipmentTypeId) {
		this.equipmentTypeId = equipmentTypeId;
	}

	public String getEquipmentTypeDesc() {
		return this.equipmentTypeDesc;
	}

	public void setEquipmentTypeDesc(String equipmentTypeDesc) {
		this.equipmentTypeDesc = equipmentTypeDesc;
	}

	public Set getEquipmentDetailsTbls() {
		return this.equipmentDetailsTbls;
	}

	public void setEquipmentDetailsTbls(Set equipmentDetailsTbls) {
		this.equipmentDetailsTbls = equipmentDetailsTbls;
	}

}