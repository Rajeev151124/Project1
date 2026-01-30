package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterReviewSystemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterReviewSystemsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer reviewSystemsId;
	private String reviewSystemsDesc;
	private Integer rank;
	private String  cantext;
	private Set masterRosExaminationTbls = new HashSet(0);
	//Extra 
	private ArrayList<ReviewOfSystemsItemsTbl> reviewOfSystemsItemsTbl = new ArrayList<ReviewOfSystemsItemsTbl>();
	private boolean flag;
	private MasterDepartmentTbl masterDepartmentTbl;
	// Property accessors

	public Integer getReviewSystemsId() {
		return this.reviewSystemsId;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public void setReviewSystemsId(Integer reviewSystemsId) {
		this.reviewSystemsId = reviewSystemsId;
	}

	public String getReviewSystemsDesc() {
		return this.reviewSystemsDesc;
	}

	public void setReviewSystemsDesc(String reviewSystemsDesc) {
		this.reviewSystemsDesc = reviewSystemsDesc;
	}

	public Set getMasterRosExaminationTbls() {
		return this.masterRosExaminationTbls;
	}

	public void setMasterRosExaminationTbls(Set masterRosExaminationTbls) {
		this.masterRosExaminationTbls = masterRosExaminationTbls;
	}

	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}

	public String getCantext() {
		return cantext;
	}

	public void setCantext(String cantext) {
		this.cantext = cantext;
	}

	public ArrayList<ReviewOfSystemsItemsTbl> getReviewOfSystemsItemsTbl() {
		return reviewOfSystemsItemsTbl;
	}

	public void setReviewOfSystemsItemsTbl(
			ArrayList<ReviewOfSystemsItemsTbl> reviewOfSystemsItemsTbl) {
		this.reviewOfSystemsItemsTbl = reviewOfSystemsItemsTbl;
	}

	public boolean getFlag() {
		return flag;
	}

	public void setFlag(boolean flag) {
		this.flag = flag;
	}

}