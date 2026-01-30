package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * RadiologyPatResTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class RadiologyPatResTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String patientResultId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private String patientAcknowledgementId;
	private Long contrastUsed;
	private Long amountContrastUsedId;
	private Long anesthesistId;
	private Long technicianId;
	private Long isVoiceRecorded;
	private String result;
	private Long sensitiveResult;
	private String status;
	private String generatedBy;
	private Date generatedDate;
	private String procedural;
	private Long postProceduralId;
	private String comments;
	private Long isImageLoaded;
	private Long contrastTypeId;
	private Long filmTypeId;
	private Long filmSizeId;
	private Date generatedTime;
	private Long isAuthorised;

	

	// Property accessors

	public String getPatientResultId() {
		return this.patientResultId;
	}

	public void setPatientResultId(String patientResultId) {
		this.patientResultId = patientResultId;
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

	public String getPatientAcknowledgementId() {
		return this.patientAcknowledgementId;
	}

	public void setPatientAcknowledgementId(String patientAcknowledgementId) {
		this.patientAcknowledgementId = patientAcknowledgementId;
	}

	public Long getContrastUsed() {
		return this.contrastUsed;
	}

	public void setContrastUsed(Long contrastUsed) {
		this.contrastUsed = contrastUsed;
	}

	public Long getAmountContrastUsedId() {
		return this.amountContrastUsedId;
	}

	public void setAmountContrastUsedId(Long amountContrastUsedId) {
		this.amountContrastUsedId = amountContrastUsedId;
	}

	public Long getAnesthesistId() {
		return this.anesthesistId;
	}

	public void setAnesthesistId(Long anesthesistId) {
		this.anesthesistId = anesthesistId;
	}

	public Long getTechnicianId() {
		return this.technicianId;
	}

	public void setTechnicianId(Long technicianId) {
		this.technicianId = technicianId;
	}

	public Long getIsVoiceRecorded() {
		return this.isVoiceRecorded;
	}

	public void setIsVoiceRecorded(Long isVoiceRecorded) {
		this.isVoiceRecorded = isVoiceRecorded;
	}

	public String getResult() {
		return this.result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public Long getSensitiveResult() {
		return this.sensitiveResult;
	}

	public void setSensitiveResult(Long sensitiveResult) {
		this.sensitiveResult = sensitiveResult;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	public String getProcedural() {
		return this.procedural;
	}

	public void setProcedural(String procedural) {
		this.procedural = procedural;
	}

	public Long getPostProceduralId() {
		return this.postProceduralId;
	}

	public void setPostProceduralId(Long postProceduralId) {
		this.postProceduralId = postProceduralId;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public Long getIsImageLoaded() {
		return this.isImageLoaded;
	}

	public void setIsImageLoaded(Long isImageLoaded) {
		this.isImageLoaded = isImageLoaded;
	}

	public Long getContrastTypeId() {
		return this.contrastTypeId;
	}

	public void setContrastTypeId(Long contrastTypeId) {
		this.contrastTypeId = contrastTypeId;
	}

	public Long getFilmTypeId() {
		return this.filmTypeId;
	}

	public void setFilmTypeId(Long filmTypeId) {
		this.filmTypeId = filmTypeId;
	}

	public Long getFilmSizeId() {
		return this.filmSizeId;
	}

	public void setFilmSizeId(Long filmSizeId) {
		this.filmSizeId = filmSizeId;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Long getIsAuthorised() {
		return this.isAuthorised;
	}

	public void setIsAuthorised(Long isAuthorised) {
		this.isAuthorised = isAuthorised;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}
	
	

}