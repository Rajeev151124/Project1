package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * DischargeSummaryTbl entity. @author MyEclipse Persistence Tools
 */

public class DischargeSummaryTbl extends ActionForm {

	// Fields

	private Integer disSummaryId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private ShedulingDetailsTbl shedulingDetailsTbl;
	private MasterDepartmentTbl masterDepartmentTbl;// Attending Doctor dept
	private EmpDetailsTbl empDetailsTbl;//Attending Doctor
	
	private MasterDepartmentTbl masterDepartmentTbl1;// primary Docotr dept
	private EmpDetailsTbl empDetailsTbl1;//primary Docotr dept
	
	private MasterDepartmentTbl masterDepartmentTbl2;//Admiting Doctor dept
	private EmpDetailsTbl empDetailsTbl2;//Admiting Doctor
	
	private String discdesc;
	private Date generatedDate;
	private String editorData;
	private String generatedBy;
	private String updatedBy;
	private Date updateDate;
	private String followupAdvice;
	private Byte flag;
	// Constructors

	/** default constructor */
	public DischargeSummaryTbl() {
	}

	

	// Property accessors

	

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public Integer getDisSummaryId() {
		return disSummaryId;
	}



	public void setDisSummaryId(Integer disSummaryId) {
		this.disSummaryId = disSummaryId;
	}



	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
    
	

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}



	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}



	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}



	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}



	


	public MasterDepartmentTbl getMasterDepartmentTbl1() {
		return masterDepartmentTbl1;
	}



	public void setMasterDepartmentTbl1(MasterDepartmentTbl masterDepartmentTbl1) {
		this.masterDepartmentTbl1 = masterDepartmentTbl1;
	}



	public EmpDetailsTbl getEmpDetailsTbl1() {
		return empDetailsTbl1;
	}



	public void setEmpDetailsTbl1(EmpDetailsTbl empDetailsTbl1) {
		this.empDetailsTbl1 = empDetailsTbl1;
	}



	public MasterDepartmentTbl getMasterDepartmentTbl2() {
		return masterDepartmentTbl2;
	}



	public void setMasterDepartmentTbl2(MasterDepartmentTbl masterDepartmentTbl2) {
		this.masterDepartmentTbl2 = masterDepartmentTbl2;
	}



	public EmpDetailsTbl getEmpDetailsTbl2() {
		return empDetailsTbl2;
	}



	public void setEmpDetailsTbl2(EmpDetailsTbl empDetailsTbl2) {
		this.empDetailsTbl2 = empDetailsTbl2;
	}



	public String getDiscdesc() {
		return discdesc;
	}



	public void setDiscdesc(String discdesc) {
		this.discdesc = discdesc;
	}

    

	public ShedulingDetailsTbl getShedulingDetailsTbl() {
		return shedulingDetailsTbl;
	}



	public void setShedulingDetailsTbl(ShedulingDetailsTbl shedulingDetailsTbl) {
		this.shedulingDetailsTbl = shedulingDetailsTbl;
	}



	public String getFollowupAdvice() {
		return followupAdvice;
	}



	public void setFollowupAdvice(String followupAdvice) {
		this.followupAdvice = followupAdvice;
	}



	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getEditorData() {
		return this.editorData;
	}

	public void setEditorData(String editorData) {
		this.editorData = editorData;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdateDate() {
		return this.updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}



	public Byte getFlag() {
		return flag;
	}



	public void setFlag(Byte flag) {
		this.flag = flag;
	}
	
	
}