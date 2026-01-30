package com.cgsl.neura.bean;

import java.util.Date;

/**
 * CancerDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class CancerDetailsTbl implements java.io.Serializable {

	// Fields

	private Long cancerDetailId;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterCancerPrefixTbl masterCancerPrefixTbl;
	private MasterCancerStagingTbl masterCancerStagingTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterCancerTypesTbl masterCancerTypesTbl;
	private String cancerDesc;
	private String prefixDesc;
	private String prefixCode;
	private String TDesc;
	private String NDesc;
	private String MDesc;
	private String stagingDesc;
	private String status;
	private String generatedBy;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public CancerDetailsTbl() {
	}

	/** minimal constructor */
	public CancerDetailsTbl(Long cancerDetailId) {
		this.cancerDetailId = cancerDetailId;
	}

	/** full constructor */
	public CancerDetailsTbl(Long cancerDetailId,
			PatientDetailsTbl patientDetailsTbl,
			MasterCancerPrefixTbl masterCancerPrefixTbl,
			MasterCancerStagingTbl masterCancerStagingTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			MasterCancerTypesTbl masterCancerTypesTbl, String cancerDesc,
			String prefixDesc, String prefixCode, String TDesc, String NDesc,
			String MDesc, String stagingDesc, String status,
			String generatedBy, Date generatedTime) {
		this.cancerDetailId = cancerDetailId;
		this.patientDetailsTbl = patientDetailsTbl;
		this.masterCancerPrefixTbl = masterCancerPrefixTbl;
		this.masterCancerStagingTbl = masterCancerStagingTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.masterCancerTypesTbl = masterCancerTypesTbl;
		this.cancerDesc = cancerDesc;
		this.prefixDesc = prefixDesc;
		this.prefixCode = prefixCode;
		this.TDesc = TDesc;
		this.NDesc = NDesc;
		this.MDesc = MDesc;
		this.stagingDesc = stagingDesc;
		this.status = status;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public Long getCancerDetailId() {
		return this.cancerDetailId;
	}

	public void setCancerDetailId(Long cancerDetailId) {
		this.cancerDetailId = cancerDetailId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterCancerPrefixTbl getMasterCancerPrefixTbl() {
		return this.masterCancerPrefixTbl;
	}

	public void setMasterCancerPrefixTbl(
			MasterCancerPrefixTbl masterCancerPrefixTbl) {
		this.masterCancerPrefixTbl = masterCancerPrefixTbl;
	}

	public MasterCancerStagingTbl getMasterCancerStagingTbl() {
		return this.masterCancerStagingTbl;
	}

	public void setMasterCancerStagingTbl(
			MasterCancerStagingTbl masterCancerStagingTbl) {
		this.masterCancerStagingTbl = masterCancerStagingTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public MasterCancerTypesTbl getMasterCancerTypesTbl() {
		return this.masterCancerTypesTbl;
	}

	public void setMasterCancerTypesTbl(
			MasterCancerTypesTbl masterCancerTypesTbl) {
		this.masterCancerTypesTbl = masterCancerTypesTbl;
	}

	public String getCancerDesc() {
		return this.cancerDesc;
	}

	public void setCancerDesc(String cancerDesc) {
		this.cancerDesc = cancerDesc;
	}

	public String getPrefixDesc() {
		return this.prefixDesc;
	}

	public void setPrefixDesc(String prefixDesc) {
		this.prefixDesc = prefixDesc;
	}

	public String getPrefixCode() {
		return this.prefixCode;
	}

	public void setPrefixCode(String prefixCode) {
		this.prefixCode = prefixCode;
	}

	public String getTDesc() {
		return this.TDesc;
	}

	public void setTDesc(String TDesc) {
		this.TDesc = TDesc;
	}

	public String getNDesc() {
		return this.NDesc;
	}

	public void setNDesc(String NDesc) {
		this.NDesc = NDesc;
	}

	public String getMDesc() {
		return this.MDesc;
	}

	public void setMDesc(String MDesc) {
		this.MDesc = MDesc;
	}

	public String getStagingDesc() {
		return this.stagingDesc;
	}

	public void setStagingDesc(String stagingDesc) {
		this.stagingDesc = stagingDesc;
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

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

}