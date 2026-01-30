package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * StoreAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class StoreAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer storeAssignmentId;
	private MasterLocationTbl masterLocationTbl;
	private MasterStoreTbl masterStoreTbl;

	// Constructors

	/** default constructor */
	public StoreAssignmentTbl() {
	}

	/** full constructor */
	public StoreAssignmentTbl(MasterLocationTbl masterLocationTbl,
			MasterStoreTbl masterStoreTbl) {
		this.masterLocationTbl = masterLocationTbl;
		this.masterStoreTbl = masterStoreTbl;
	}

	// Property accessors

	public Integer getStoreAssignmentId() {
		return this.storeAssignmentId;
	}

	public void setStoreAssignmentId(Integer storeAssignmentId) {
		this.storeAssignmentId = storeAssignmentId;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

}