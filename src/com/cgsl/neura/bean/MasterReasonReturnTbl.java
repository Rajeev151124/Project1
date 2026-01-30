package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterReasonReturnTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterReasonReturnTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer reasonId;
	private String reasonDesc;
	private String reasonFlag;
	private Set returnedServiceDrugsItemTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterReasonReturnTbl() {
	}

	/** full constructor */
	public MasterReasonReturnTbl(String reasonDesc, String reasonFlag,
			Set returnedServiceDrugsItemTbls) {
		this.reasonDesc = reasonDesc;
		this.reasonFlag = reasonFlag;
		this.returnedServiceDrugsItemTbls = returnedServiceDrugsItemTbls;
	}

	// Property accessors

	public Integer getReasonId() {
		return this.reasonId;
	}

	public void setReasonId(Integer reasonId) {
		this.reasonId = reasonId;
	}

	public String getReasonDesc() {
		return this.reasonDesc;
	}

	public void setReasonDesc(String reasonDesc) {
		this.reasonDesc = reasonDesc;
	}

	public String getReasonFlag() {
		return this.reasonFlag;
	}

	public void setReasonFlag(String reasonFlag) {
		this.reasonFlag = reasonFlag;
	}

	public Set getReturnedServiceDrugsItemTbls() {
		return this.returnedServiceDrugsItemTbls;
	}

	public void setReturnedServiceDrugsItemTbls(Set returnedServiceDrugsItemTbls) {
		this.returnedServiceDrugsItemTbls = returnedServiceDrugsItemTbls;
	}

}