package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MsGlAccountSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsGlAccountSpTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer glAccountSpId;
	private String coaId;
	private String companyCode;
	private String glAccountSpDesc;
	private Integer glAccountNo;
	private Set masterPatientcategoryTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MsGlAccountSpTbl() {
	}

	/** minimal constructor */
	public MsGlAccountSpTbl(Integer glAccountSpId) {
		this.glAccountSpId = glAccountSpId;
	}

	/** full constructor */
	public MsGlAccountSpTbl(Integer glAccountSpId, String coaId,
			String companyCode, String glAccountSpDesc,
			Set masterPatientcategoryTbls) {
		this.glAccountSpId = glAccountSpId;
		this.coaId = coaId;
		this.companyCode = companyCode;
		this.glAccountSpDesc = glAccountSpDesc;
		this.masterPatientcategoryTbls = masterPatientcategoryTbls;
	}

	// Property accessors

	public Integer getGlAccountSpId() {
		return this.glAccountSpId;
	}

	public void setGlAccountSpId(Integer glAccountSpId) {
		this.glAccountSpId = glAccountSpId;
	}

	public String getCoaId() {
		return this.coaId;
	}

	public void setCoaId(String coaId) {
		this.coaId = coaId;
	}

	public String getCompanyCode() {
		return this.companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getGlAccountSpDesc() {
		return this.glAccountSpDesc;
	}

	public void setGlAccountSpDesc(String glAccountSpDesc) {
		this.glAccountSpDesc = glAccountSpDesc;
	}

	
	public Integer getGlAccountNo() {
		return glAccountNo;
	}

	public void setGlAccountNo(Integer glAccountNo) {
		this.glAccountNo = glAccountNo;
	}

	public Set getMasterPatientcategoryTbls() {
		return this.masterPatientcategoryTbls;
	}

	public void setMasterPatientcategoryTbls(Set masterPatientcategoryTbls) {
		this.masterPatientcategoryTbls = masterPatientcategoryTbls;
	}

}