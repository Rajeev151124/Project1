package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * Stage1HeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class Stage1HeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String stage1Id;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private Date date;
	private String time;
	private Byte isAbdExamination;
	private Byte isVegExamination;
	private Byte isFhr;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Byte isFoetalSigns;
	private Byte isMaternalSigns;
	private Set stage1AbdominalExaminationDetailsTbls = new HashSet(0);
	private Set stage1FhrDetailsTbls = new HashSet(0);
	private Set stage1VaginalExaminationDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public Stage1HeaderTbl() {
	}

	/** full constructor */
	public Stage1HeaderTbl(EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, Date date, String time,
			Byte isAbdExamination, Byte isVegExamination, Byte isFhr,
			String generatedBy, Date generatedDate, Date generatedTime,
			Byte isFoetalSigns, Byte isMaternalSigns,
			Set stage1AbdominalExaminationDetailsTbls,
			Set stage1FhrDetailsTbls, Set stage1VaginalExaminationDetailsTbls) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.date = date;
		this.time = time;
		this.isAbdExamination = isAbdExamination;
		this.isVegExamination = isVegExamination;
		this.isFhr = isFhr;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.isFoetalSigns = isFoetalSigns;
		this.isMaternalSigns = isMaternalSigns;
		this.stage1AbdominalExaminationDetailsTbls = stage1AbdominalExaminationDetailsTbls;
		this.stage1FhrDetailsTbls = stage1FhrDetailsTbls;
		this.stage1VaginalExaminationDetailsTbls = stage1VaginalExaminationDetailsTbls;
	}

	// Property accessors

	public String getStage1Id() {
		return this.stage1Id;
	}

	public void setStage1Id(String stage1Id) {
		this.stage1Id = stage1Id;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public Date getDate() {
		return this.date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getTime() {
		return this.time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public Byte getIsAbdExamination() {
		return this.isAbdExamination;
	}

	public void setIsAbdExamination(Byte isAbdExamination) {
		this.isAbdExamination = isAbdExamination;
	}

	public Byte getIsVegExamination() {
		return this.isVegExamination;
	}

	public void setIsVegExamination(Byte isVegExamination) {
		this.isVegExamination = isVegExamination;
	}

	public Byte getIsFhr() {
		return this.isFhr;
	}

	public void setIsFhr(Byte isFhr) {
		this.isFhr = isFhr;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Byte getIsFoetalSigns() {
		return this.isFoetalSigns;
	}

	public void setIsFoetalSigns(Byte isFoetalSigns) {
		this.isFoetalSigns = isFoetalSigns;
	}

	public Byte getIsMaternalSigns() {
		return this.isMaternalSigns;
	}

	public void setIsMaternalSigns(Byte isMaternalSigns) {
		this.isMaternalSigns = isMaternalSigns;
	}

	public Set getStage1AbdominalExaminationDetailsTbls() {
		return this.stage1AbdominalExaminationDetailsTbls;
	}

	public void setStage1AbdominalExaminationDetailsTbls(
			Set stage1AbdominalExaminationDetailsTbls) {
		this.stage1AbdominalExaminationDetailsTbls = stage1AbdominalExaminationDetailsTbls;
	}

	public Set getStage1FhrDetailsTbls() {
		return this.stage1FhrDetailsTbls;
	}

	public void setStage1FhrDetailsTbls(Set stage1FhrDetailsTbls) {
		this.stage1FhrDetailsTbls = stage1FhrDetailsTbls;
	}

	public Set getStage1VaginalExaminationDetailsTbls() {
		return this.stage1VaginalExaminationDetailsTbls;
	}

	public void setStage1VaginalExaminationDetailsTbls(
			Set stage1VaginalExaminationDetailsTbls) {
		this.stage1VaginalExaminationDetailsTbls = stage1VaginalExaminationDetailsTbls;
	}

}