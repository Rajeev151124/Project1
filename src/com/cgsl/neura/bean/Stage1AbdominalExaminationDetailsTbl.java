package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * Stage1AbdominalExaminationDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class Stage1AbdominalExaminationDetailsTbl extends ActionForm implements	java.io.Serializable {

	// Fields

	private Long abdExaminationId;
	private Stage1HeaderTbl stage1HeaderTbl;
	private Integer uterineContractionNumber;
	private Integer uterineContractionDuration;
	private String fundalGrip;
	private String umbilicalLateralGrip;
	private String head;
	private String attitude;
	private Byte engaged;
	private Byte foetalPartPalpable;
	private String foetalMovement;
	//Extra property 
	private boolean abdominal;

	// Constructors

	public boolean isAbdominal() {
		return abdominal;
	}

	public void setAbdominal(boolean abdominal) {
		this.abdominal = abdominal;
	}

	/** default constructor */
	public Stage1AbdominalExaminationDetailsTbl() {
	}
	
	// Property accessors

	public Long getAbdExaminationId() {
		return this.abdExaminationId;
	}

	public void setAbdExaminationId(Long abdExaminationId) {
		this.abdExaminationId = abdExaminationId;
	}

	public Stage1HeaderTbl getStage1HeaderTbl() {
		return this.stage1HeaderTbl;
	}

	public void setStage1HeaderTbl(Stage1HeaderTbl stage1HeaderTbl) {
		this.stage1HeaderTbl = stage1HeaderTbl;
	}

	public Integer getUterineContractionNumber() {
		return this.uterineContractionNumber;
	}

	public void setUterineContractionNumber(Integer uterineContractionNumber) {
		this.uterineContractionNumber = uterineContractionNumber;
	}

	public Integer getUterineContractionDuration() {
		return this.uterineContractionDuration;
	}

	public void setUterineContractionDuration(Integer uterineContractionDuration) {
		this.uterineContractionDuration = uterineContractionDuration;
	}

	public String getFundalGrip() {
		return this.fundalGrip;
	}

	public void setFundalGrip(String fundalGrip) {
		this.fundalGrip = fundalGrip;
	}

	public String getUmbilicalLateralGrip() {
		return this.umbilicalLateralGrip;
	}

	public void setUmbilicalLateralGrip(String umbilicalLateralGrip) {
		this.umbilicalLateralGrip = umbilicalLateralGrip;
	}

	public String getHead() {
		return this.head;
	}

	public void setHead(String head) {
		this.head = head;
	}

	public String getAttitude() {
		return this.attitude;
	}

	public void setAttitude(String attitude) {
		this.attitude = attitude;
	}

	public Byte getEngaged() {
		return this.engaged;
	}

	public void setEngaged(Byte engaged) {
		this.engaged = engaged;
	}

	public Byte getFoetalPartPalpable() {
		return this.foetalPartPalpable;
	}

	public void setFoetalPartPalpable(Byte foetalPartPalpable) {
		this.foetalPartPalpable = foetalPartPalpable;
	}

	public String getFoetalMovement() {
		return this.foetalMovement;
	}

	public void setFoetalMovement(String foetalMovement) {
		this.foetalMovement = foetalMovement;
	}

}