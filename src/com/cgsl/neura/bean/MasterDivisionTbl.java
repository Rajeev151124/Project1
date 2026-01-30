package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterDivisionTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDivisionTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer divisionId;
	private String divisionDesc;
	private String episodeDesc;
	private Set bedActivityAreaAssignmentTbls = new HashSet(0);
	private Set departmentDivisionAssignmentTbls = new HashSet(0);
	private Set activityAreaWardAssignmentTbls = new HashSet(0);
	private Set divisionLocationAssignmentTbls = new HashSet(0);
	private Set salesorgDivAssgmntTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterDivisionTbl() {
	}

	/** full constructor */
	public MasterDivisionTbl(String divisionDesc, String episodeDesc,
			Set bedActivityAreaAssignmentTbls,
			Set departmentDivisionAssignmentTbls,
			Set activityAreaWardAssignmentTbls,
			Set divisionLocationAssignmentTbls, Set salesorgDivAssgmntTbls) {
		this.divisionDesc = divisionDesc;
		this.episodeDesc = episodeDesc;
		this.bedActivityAreaAssignmentTbls = bedActivityAreaAssignmentTbls;
		this.departmentDivisionAssignmentTbls = departmentDivisionAssignmentTbls;
		this.activityAreaWardAssignmentTbls = activityAreaWardAssignmentTbls;
		this.divisionLocationAssignmentTbls = divisionLocationAssignmentTbls;
		this.salesorgDivAssgmntTbls = salesorgDivAssgmntTbls;
	}

	// Property accessors

	public Integer getDivisionId() {
		return this.divisionId;
	}

	public void setDivisionId(Integer divisionId) {
		this.divisionId = divisionId;
	}

	public String getDivisionDesc() {
		return this.divisionDesc;
	}

	public void setDivisionDesc(String divisionDesc) {
		this.divisionDesc = divisionDesc;
	}

	public String getEpisodeDesc() {
		return this.episodeDesc;
	}

	public void setEpisodeDesc(String episodeDesc) {
		this.episodeDesc = episodeDesc;
	}

	public Set getBedActivityAreaAssignmentTbls() {
		return this.bedActivityAreaAssignmentTbls;
	}

	public void setBedActivityAreaAssignmentTbls(
			Set bedActivityAreaAssignmentTbls) {
		this.bedActivityAreaAssignmentTbls = bedActivityAreaAssignmentTbls;
	}

	public Set getDepartmentDivisionAssignmentTbls() {
		return this.departmentDivisionAssignmentTbls;
	}

	public void setDepartmentDivisionAssignmentTbls(
			Set departmentDivisionAssignmentTbls) {
		this.departmentDivisionAssignmentTbls = departmentDivisionAssignmentTbls;
	}

	public Set getActivityAreaWardAssignmentTbls() {
		return this.activityAreaWardAssignmentTbls;
	}

	public void setActivityAreaWardAssignmentTbls(
			Set activityAreaWardAssignmentTbls) {
		this.activityAreaWardAssignmentTbls = activityAreaWardAssignmentTbls;
	}

	public Set getDivisionLocationAssignmentTbls() {
		return this.divisionLocationAssignmentTbls;
	}

	public void setDivisionLocationAssignmentTbls(
			Set divisionLocationAssignmentTbls) {
		this.divisionLocationAssignmentTbls = divisionLocationAssignmentTbls;
	}

	public Set getSalesorgDivAssgmntTbls() {
		return this.salesorgDivAssgmntTbls;
	}

	public void setSalesorgDivAssgmntTbls(Set salesorgDivAssgmntTbls) {
		this.salesorgDivAssgmntTbls = salesorgDivAssgmntTbls;
	}

}