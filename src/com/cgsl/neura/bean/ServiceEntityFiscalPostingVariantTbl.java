package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * ServiceEntityFiscalPostingVariantTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ServiceEntityFiscalPostingVariantTbl extends ActionForm implements
		java.io.Serializable {

	// Fields

	private Integer serviceEntityFiscalPostingVariantId;
	private MasterPostingPeriodVariantTbl masterPostingPeriodVariantTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterFyVariantTbl masterFyVariantTbl;

	// Constructors

	/** default constructor */
	public ServiceEntityFiscalPostingVariantTbl() {
	}

	/** full constructor */
	public ServiceEntityFiscalPostingVariantTbl(
			MasterPostingPeriodVariantTbl masterPostingPeriodVariantTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl,
			MasterFyVariantTbl masterFyVariantTbl) {
		this.masterPostingPeriodVariantTbl = masterPostingPeriodVariantTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterFyVariantTbl = masterFyVariantTbl;
	}

	// Property accessors

	public Integer getServiceEntityFiscalPostingVariantId() {
		return this.serviceEntityFiscalPostingVariantId;
	}

	public void setServiceEntityFiscalPostingVariantId(
			Integer serviceEntityFiscalPostingVariantId) {
		this.serviceEntityFiscalPostingVariantId = serviceEntityFiscalPostingVariantId;
	}

	public MasterPostingPeriodVariantTbl getMasterPostingPeriodVariantTbl() {
		return this.masterPostingPeriodVariantTbl;
	}

	public void setMasterPostingPeriodVariantTbl(
			MasterPostingPeriodVariantTbl masterPostingPeriodVariantTbl) {
		this.masterPostingPeriodVariantTbl = masterPostingPeriodVariantTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterFyVariantTbl getMasterFyVariantTbl() {
		return this.masterFyVariantTbl;
	}

	public void setMasterFyVariantTbl(MasterFyVariantTbl masterFyVariantTbl) {
		this.masterFyVariantTbl = masterFyVariantTbl;
	}

}