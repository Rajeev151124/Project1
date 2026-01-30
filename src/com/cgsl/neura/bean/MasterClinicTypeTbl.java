package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterClinicTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterClinicTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer clinicTypeId;
	private String clinicTypeDesc;
	private String clinicTypeCode;
	private Set msServicePackRateTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterClinicTypeTbl() {
	}

	/** minimal constructor */
	public MasterClinicTypeTbl(Integer clinicTypeId) {
		this.clinicTypeId = clinicTypeId;
	}

	/** full constructor */
	public MasterClinicTypeTbl(Integer clinicTypeId, String clinicTypeDesc,
			String clinicTypeCode, Set msServicePackRateTbls) {
		this.clinicTypeId = clinicTypeId;
		this.clinicTypeDesc = clinicTypeDesc;
		this.clinicTypeCode = clinicTypeCode;
		this.msServicePackRateTbls = msServicePackRateTbls;
	}

	// Property accessors

	public Integer getClinicTypeId() {
		return this.clinicTypeId;
	}

	public void setClinicTypeId(Integer clinicTypeId) {
		this.clinicTypeId = clinicTypeId;
	}

	public String getClinicTypeDesc() {
		return this.clinicTypeDesc;
	}

	public void setClinicTypeDesc(String clinicTypeDesc) {
		this.clinicTypeDesc = clinicTypeDesc;
	}

	public String getClinicTypeCode() {
		return this.clinicTypeCode;
	}

	public void setClinicTypeCode(String clinicTypeCode) {
		this.clinicTypeCode = clinicTypeCode;
	}

	public Set getMsServicePackRateTbls() {
		return this.msServicePackRateTbls;
	}

	public void setMsServicePackRateTbls(Set msServicePackRateTbls) {
		this.msServicePackRateTbls = msServicePackRateTbls;
	}

}