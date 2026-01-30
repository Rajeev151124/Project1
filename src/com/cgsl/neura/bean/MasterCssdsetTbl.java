package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterCssdsetTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCssdsetTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer id;
	private MsMatServiceHeaderSpTbl matServiceHeaderSpTblByPackage; 
	private MsMatServiceHeaderSpTbl matServiceHeaderSpTblByCssdMaterialId;
	private MasterLocationTbl masterLocationTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private Integer quantity;
	//added newly
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDatetime;
	private Date generatedTime;
	private Integer activeFlag;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public MsMatServiceHeaderSpTbl getMatServiceHeaderSpTblByPackage() {
		return matServiceHeaderSpTblByPackage;
	}
	public void setMatServiceHeaderSpTblByPackage(
			MsMatServiceHeaderSpTbl matServiceHeaderSpTblByPackage) {
		this.matServiceHeaderSpTblByPackage = matServiceHeaderSpTblByPackage;
	}
	public MsMatServiceHeaderSpTbl getMatServiceHeaderSpTblByCssdMaterialId() {
		return matServiceHeaderSpTblByCssdMaterialId;
	}
	public void setMatServiceHeaderSpTblByCssdMaterialId(
			MsMatServiceHeaderSpTbl matServiceHeaderSpTblByCssdMaterialId) {
		this.matServiceHeaderSpTblByCssdMaterialId = matServiceHeaderSpTblByCssdMaterialId;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}
	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Date getUpdatedDatetime() {
		return updatedDatetime;
	}
	public void setUpdatedDatetime(Date updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public Integer getActiveFlag() {
		return activeFlag;
	}
	public void setActiveFlag(Integer activeFlag) {
		this.activeFlag = activeFlag;
	}

}