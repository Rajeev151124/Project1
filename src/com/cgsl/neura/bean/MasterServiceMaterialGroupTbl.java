package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterServiceMaterialGroupTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterServiceMaterialGroupTbl extends ActionForm  implements java.io.Serializable {

	// Fields

	private Integer serviceMaterialGroupId;
	private String serviceMaterialGroupCode;
	private String serviceMaterialGroupDesc;
	private Byte isStockable;
	private Set sgLocationAssignmentTbls = new HashSet(0);
	private Set conditionRecordsServiceTbls = new HashSet(0);
	private Set discountServiceDetailsTbls = new HashSet(0);
	private Set episodeServiceRenderedTbls = new HashSet(0);
	private Set masterMaterialServiceHeaderTbls = new HashSet(0);
	private Set departmentDivisionAssignmentTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterServiceMaterialGroupTbl() {
	}

	/** full constructor */
	public MasterServiceMaterialGroupTbl(String serviceMaterialGroupCode,
			String serviceMaterialGroupDesc, Byte isStockable,
			Set bloodBagTestTbls, Set sgLocationAssignmentTbls,
			Set conditionRecordsServiceTbls, Set discountServiceDetailsTbls,
			Set episodeServiceRenderedTbls,
			Set masterMaterialServiceHeaderTbls,
			Set departmentDivisionAssignmentTbls) {
		this.serviceMaterialGroupCode = serviceMaterialGroupCode;
		this.serviceMaterialGroupDesc = serviceMaterialGroupDesc;
		this.isStockable = isStockable;
		this.sgLocationAssignmentTbls = sgLocationAssignmentTbls;
		this.conditionRecordsServiceTbls = conditionRecordsServiceTbls;
		this.discountServiceDetailsTbls = discountServiceDetailsTbls;
		this.episodeServiceRenderedTbls = episodeServiceRenderedTbls;
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
		this.departmentDivisionAssignmentTbls = departmentDivisionAssignmentTbls;
	}

	// Property accessors

	public Integer getServiceMaterialGroupId() {
		return this.serviceMaterialGroupId;
	}

	public void setServiceMaterialGroupId(Integer serviceMaterialGroupId) {
		this.serviceMaterialGroupId = serviceMaterialGroupId;
	}

	public String getServiceMaterialGroupCode() {
		return this.serviceMaterialGroupCode;
	}

	public void setServiceMaterialGroupCode(String serviceMaterialGroupCode) {
		this.serviceMaterialGroupCode = serviceMaterialGroupCode;
	}

	public String getServiceMaterialGroupDesc() {
		return this.serviceMaterialGroupDesc;
	}

	public void setServiceMaterialGroupDesc(String serviceMaterialGroupDesc) {
		this.serviceMaterialGroupDesc = serviceMaterialGroupDesc;
	}

	public Byte getIsStockable() {
		return this.isStockable;
	}

	public void setIsStockable(Byte isStockable) {
		this.isStockable = isStockable;
	}

	public Set getSgLocationAssignmentTbls() {
		return this.sgLocationAssignmentTbls;
	}

	public void setSgLocationAssignmentTbls(Set sgLocationAssignmentTbls) {
		this.sgLocationAssignmentTbls = sgLocationAssignmentTbls;
	}

	public Set getConditionRecordsServiceTbls() {
		return this.conditionRecordsServiceTbls;
	}

	public void setConditionRecordsServiceTbls(Set conditionRecordsServiceTbls) {
		this.conditionRecordsServiceTbls = conditionRecordsServiceTbls;
	}

	public Set getDiscountServiceDetailsTbls() {
		return this.discountServiceDetailsTbls;
	}

	public void setDiscountServiceDetailsTbls(Set discountServiceDetailsTbls) {
		this.discountServiceDetailsTbls = discountServiceDetailsTbls;
	}

	public Set getEpisodeServiceRenderedTbls() {
		return this.episodeServiceRenderedTbls;
	}

	public void setEpisodeServiceRenderedTbls(Set episodeServiceRenderedTbls) {
		this.episodeServiceRenderedTbls = episodeServiceRenderedTbls;
	}

	public Set getMasterMaterialServiceHeaderTbls() {
		return this.masterMaterialServiceHeaderTbls;
	}

	public void setMasterMaterialServiceHeaderTbls(
			Set masterMaterialServiceHeaderTbls) {
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
	}

	public Set getDepartmentDivisionAssignmentTbls() {
		return this.departmentDivisionAssignmentTbls;
	}

	public void setDepartmentDivisionAssignmentTbls(
			Set departmentDivisionAssignmentTbls) {
		this.departmentDivisionAssignmentTbls = departmentDivisionAssignmentTbls;
	}

}