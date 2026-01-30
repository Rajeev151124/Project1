package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterServiceMaterialTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterServiceMaterialTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer serviceMaterialTypeId;
	private String serviceMaterialTypeCode;
	private String serviceMaterialTypeDesc;
	private Set masterMaterialServiceHeaderTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterServiceMaterialTypeTbl() {
	}

	/** full constructor */
	public MasterServiceMaterialTypeTbl(String serviceMaterialTypeCode,
			String serviceMaterialTypeDesc, Set masterMaterialServiceHeaderTbls) {
		this.serviceMaterialTypeCode = serviceMaterialTypeCode;
		this.serviceMaterialTypeDesc = serviceMaterialTypeDesc;
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
	}

	// Property accessors

	public Integer getServiceMaterialTypeId() {
		return this.serviceMaterialTypeId;
	}

	public void setServiceMaterialTypeId(Integer serviceMaterialTypeId) {
		this.serviceMaterialTypeId = serviceMaterialTypeId;
	}

	public String getServiceMaterialTypeCode() {
		return this.serviceMaterialTypeCode;
	}

	public void setServiceMaterialTypeCode(String serviceMaterialTypeCode) {
		this.serviceMaterialTypeCode = serviceMaterialTypeCode;
	}

	public String getServiceMaterialTypeDesc() {
		return this.serviceMaterialTypeDesc;
	}

	public void setServiceMaterialTypeDesc(String serviceMaterialTypeDesc) {
		this.serviceMaterialTypeDesc = serviceMaterialTypeDesc;
	}

	public Set getMasterMaterialServiceHeaderTbls() {
		return this.masterMaterialServiceHeaderTbls;
	}

	public void setMasterMaterialServiceHeaderTbls(
			Set masterMaterialServiceHeaderTbls) {
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
	}

}