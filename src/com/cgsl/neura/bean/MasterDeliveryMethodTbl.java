package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterDeliveryMethodTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDeliveryMethodTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer deliveryMethodId;
	private String deliveryMethodDesc;

	// Constructors

	/** default constructor */
	public MasterDeliveryMethodTbl() {
	}

	/** full constructor */
	public MasterDeliveryMethodTbl(String deliveryMethodDesc) {
		this.deliveryMethodDesc = deliveryMethodDesc;
	}

	// Property accessors

	public Integer getDeliveryMethodId() {
		return this.deliveryMethodId;
	}

	public void setDeliveryMethodId(Integer deliveryMethodId) {
		this.deliveryMethodId = deliveryMethodId;
	}

	public String getDeliveryMethodDesc() {
		return this.deliveryMethodDesc;
	}

	public void setDeliveryMethodDesc(String deliveryMethodDesc) {
		this.deliveryMethodDesc = deliveryMethodDesc;
	}

}