package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterHistoryChiefComplaintsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterHistoryChiefComplaintsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer historyChiefComplaintId;
	private MasterCheifComplaintsTbl masterCheifComplaintsTbl;
	private String historyChiefComplaintDesc;

	// Constructors

	/** default constructor */
	public MasterHistoryChiefComplaintsTbl() {
	}

	/** full constructor */
	public MasterHistoryChiefComplaintsTbl(
			MasterCheifComplaintsTbl masterCheifComplaintsTbl,
			String historyChiefComplaintDesc) {
		this.masterCheifComplaintsTbl = masterCheifComplaintsTbl;
		this.historyChiefComplaintDesc = historyChiefComplaintDesc;
	}

	// Property accessors

	public Integer getHistoryChiefComplaintId() {
		return this.historyChiefComplaintId;
	}

	public void setHistoryChiefComplaintId(Integer historyChiefComplaintId) {
		this.historyChiefComplaintId = historyChiefComplaintId;
	}

	public MasterCheifComplaintsTbl getMasterCheifComplaintsTbl() {
		return this.masterCheifComplaintsTbl;
	}

	public void setMasterCheifComplaintsTbl(
			MasterCheifComplaintsTbl masterCheifComplaintsTbl) {
		this.masterCheifComplaintsTbl = masterCheifComplaintsTbl;
	}

	public String getHistoryChiefComplaintDesc() {
		return this.historyChiefComplaintDesc;
	}

	public void setHistoryChiefComplaintDesc(String historyChiefComplaintDesc) {
		this.historyChiefComplaintDesc = historyChiefComplaintDesc;
	}

}