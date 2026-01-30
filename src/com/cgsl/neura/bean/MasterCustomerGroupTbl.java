package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterCustomerGroupTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCustomerGroupTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer customerGroupId;
	private String customerGroupDesc;
	private Set masterPayerPlanTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterCustomerGroupTbl() {
	}

	/** full constructor */
	public MasterCustomerGroupTbl(String customerGroupDesc,
			Set masterPayerPlanTbls) {
		this.customerGroupDesc = customerGroupDesc;
		this.masterPayerPlanTbls = masterPayerPlanTbls;
	}

	// Property accessors

	public Integer getCustomerGroupId() {
		return this.customerGroupId;
	}

	public void setCustomerGroupId(Integer customerGroupId) {
		this.customerGroupId = customerGroupId;
	}

	public String getCustomerGroupDesc() {
		return this.customerGroupDesc;
	}

	public void setCustomerGroupDesc(String customerGroupDesc) {
		this.customerGroupDesc = customerGroupDesc;
	}

	public Set getMasterPayerPlanTbls() {
		return this.masterPayerPlanTbls;
	}

	public void setMasterPayerPlanTbls(Set masterPayerPlanTbls) {
		this.masterPayerPlanTbls = masterPayerPlanTbls;
	}

}