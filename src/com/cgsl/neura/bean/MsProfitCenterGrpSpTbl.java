package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MsProfitCenterGrpSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsProfitCenterGrpSpTbl implements java.io.Serializable {

	// Fields

	private String profitCenterGrpSpId;
	private String profitCenterGrpSpDesc;
	private Set msProfitCenterSpTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MsProfitCenterGrpSpTbl() {
	}

	/** minimal constructor */
	public MsProfitCenterGrpSpTbl(String profitCenterGrpSpId) {
		this.profitCenterGrpSpId = profitCenterGrpSpId;
	}

	/** full constructor */
	public MsProfitCenterGrpSpTbl(String profitCenterGrpSpId,
			String profitCenterGrpSpDesc, Set msProfitCenterSpTbls) {
		this.profitCenterGrpSpId = profitCenterGrpSpId;
		this.profitCenterGrpSpDesc = profitCenterGrpSpDesc;
		this.msProfitCenterSpTbls = msProfitCenterSpTbls;
	}

	// Property accessors

	public String getProfitCenterGrpSpId() {
		return this.profitCenterGrpSpId;
	}

	public void setProfitCenterGrpSpId(String profitCenterGrpSpId) {
		this.profitCenterGrpSpId = profitCenterGrpSpId;
	}

	public String getProfitCenterGrpSpDesc() {
		return this.profitCenterGrpSpDesc;
	}

	public void setProfitCenterGrpSpDesc(String profitCenterGrpSpDesc) {
		this.profitCenterGrpSpDesc = profitCenterGrpSpDesc;
	}

	public Set getMsProfitCenterSpTbls() {
		return this.msProfitCenterSpTbls;
	}

	public void setMsProfitCenterSpTbls(Set msProfitCenterSpTbls) {
		this.msProfitCenterSpTbls = msProfitCenterSpTbls;
	}

}