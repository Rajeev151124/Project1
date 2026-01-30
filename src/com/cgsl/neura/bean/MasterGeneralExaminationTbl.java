package com.cgsl.neura.bean;

import java.util.ArrayList;

import org.apache.struts.action.ActionForm;

/**
 * MasterGeneralExaminationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterGeneralExaminationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer generalExaminationId;
	private String generalExaminationDesc;
	private String prepopulatedText;
	private Integer rank;
	//Extra parameters
	private ArrayList<MasterGeneralExamItemsTbl> masterGeneralExamItemsTbl	=	new ArrayList<MasterGeneralExamItemsTbl>() ;
	private boolean flag;
	// Property accessors

	public Integer getGeneralExaminationId() {
		return this.generalExaminationId;
	}

	public void setGeneralExaminationId(Integer generalExaminationId) {
		this.generalExaminationId = generalExaminationId;
	}

	public String getGeneralExaminationDesc() {
		return this.generalExaminationDesc;
	}

	public void setGeneralExaminationDesc(String generalExaminationDesc) {
		this.generalExaminationDesc = generalExaminationDesc;
	}

	public String getPrepopulatedText() {
		return prepopulatedText;
	}

	public void setPrepopulatedText(String prepopulatedText) {
		this.prepopulatedText = prepopulatedText;
	}

	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}

	public ArrayList<MasterGeneralExamItemsTbl> getMasterGeneralExamItemsTbl() {
		return masterGeneralExamItemsTbl;
	}

	public void setMasterGeneralExamItemsTbl(
			ArrayList<MasterGeneralExamItemsTbl> masterGeneralExamItemsTbl) {
		this.masterGeneralExamItemsTbl = masterGeneralExamItemsTbl;
	}

	public boolean getFlag() {
		return flag;
	}

	public void setFlag(boolean flag) {
		this.flag = flag;
	}

	
	
}