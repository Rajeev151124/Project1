package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * Stage1VaginalExaminationDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class Stage1VaginalExaminationDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long vaginalExaminationId;
	private Stage1HeaderTbl stage1HeaderTbl;
	private Integer dilationOfCervix;
	private Integer headStation;
	private Integer degreeOfEffOfCervix;
	private String statusOfMembrance;
	private String colourOfLiquor;
	//Extra properties
	private boolean vaginal;

	// Constructors

	public boolean isVaginal() {
		return vaginal;
	}

	public void setVaginal(boolean vaginal) {
		this.vaginal = vaginal;
	}

	/** default constructor */
	public Stage1VaginalExaminationDetailsTbl() {
	}

	/** full constructor */
	public Stage1VaginalExaminationDetailsTbl(Stage1HeaderTbl stage1HeaderTbl,
			Integer dilationOfCervix, Integer headStation,
			Integer degreeOfEffOfCervix, String statusOfMembrance,
			String colourOfLiquor) {
		this.stage1HeaderTbl = stage1HeaderTbl;
		this.dilationOfCervix = dilationOfCervix;
		this.headStation = headStation;
		this.degreeOfEffOfCervix = degreeOfEffOfCervix;
		this.statusOfMembrance = statusOfMembrance;
		this.colourOfLiquor = colourOfLiquor;
	}

	// Property accessors

	public Long getVaginalExaminationId() {
		return this.vaginalExaminationId;
	}

	public void setVaginalExaminationId(Long vaginalExaminationId) {
		this.vaginalExaminationId = vaginalExaminationId;
	}

	public Stage1HeaderTbl getStage1HeaderTbl() {
		return this.stage1HeaderTbl;
	}

	public void setStage1HeaderTbl(Stage1HeaderTbl stage1HeaderTbl) {
		this.stage1HeaderTbl = stage1HeaderTbl;
	}

	public Integer getDilationOfCervix() {
		return this.dilationOfCervix;
	}

	public void setDilationOfCervix(Integer dilationOfCervix) {
		this.dilationOfCervix = dilationOfCervix;
	}

	public Integer getHeadStation() {
		return this.headStation;
	}

	public void setHeadStation(Integer headStation) {
		this.headStation = headStation;
	}

	public Integer getDegreeOfEffOfCervix() {
		return this.degreeOfEffOfCervix;
	}

	public void setDegreeOfEffOfCervix(Integer degreeOfEffOfCervix) {
		this.degreeOfEffOfCervix = degreeOfEffOfCervix;
	}

	public String getStatusOfMembrance() {
		return this.statusOfMembrance;
	}

	public void setStatusOfMembrance(String statusOfMembrance) {
		this.statusOfMembrance = statusOfMembrance;
	}

	public String getColourOfLiquor() {
		return this.colourOfLiquor;
	}

	public void setColourOfLiquor(String colourOfLiquor) {
		this.colourOfLiquor = colourOfLiquor;
	}

}