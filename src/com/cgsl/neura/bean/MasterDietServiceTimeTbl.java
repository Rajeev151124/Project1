package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterDietServiceTimeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDietServiceTimeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer serviceTimeId;
	private String serviceTimeDesc;
	private Set dietServicePlanMaterialTbls = new HashSet(0);
	private Set masterDietItemTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterDietServiceTimeTbl() {
	}

	/** full constructor */
	public MasterDietServiceTimeTbl(String serviceTimeDesc,
			Set dietServicePlanMaterialTbls, Set masterDietItemTbls) {
		this.serviceTimeDesc = serviceTimeDesc;
		this.dietServicePlanMaterialTbls = dietServicePlanMaterialTbls;
		this.masterDietItemTbls = masterDietItemTbls;
	}

	// Property accessors

	public Integer getServiceTimeId() {
		return this.serviceTimeId;
	}

	public void setServiceTimeId(Integer serviceTimeId) {
		this.serviceTimeId = serviceTimeId;
	}

	public String getServiceTimeDesc() {
		return this.serviceTimeDesc;
	}

	public void setServiceTimeDesc(String serviceTimeDesc) {
		this.serviceTimeDesc = serviceTimeDesc;
	}

	public Set getDietServicePlanMaterialTbls() {
		return this.dietServicePlanMaterialTbls;
	}

	public void setDietServicePlanMaterialTbls(Set dietServicePlanMaterialTbls) {
		this.dietServicePlanMaterialTbls = dietServicePlanMaterialTbls;
	}

	public Set getMasterDietItemTbls() {
		return this.masterDietItemTbls;
	}

	public void setMasterDietItemTbls(Set masterDietItemTbls) {
		this.masterDietItemTbls = masterDietItemTbls;
	}

}