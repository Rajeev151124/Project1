package com.cgsl.neura.bean;

public class PackageGroupTestTbl implements java.io.Serializable {

	

	// Fields
	private Integer packageGroupTestId;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMsGroupId; //not found
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMsTestId; //not found
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMsPanelId;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterContainerTypeTbl masterContainerTypeTbl;
	private String orderId;
	private String volumeRequired;
	private String smpBarcodeId; 
	private MasterSampleTypeTbl masterSampleTypeTbl;
	private MsLaboratorySpTbl msLaboratorySpTbl;
	private String rank;
	//private msMatServiceHea
	//derSpTblByMsGroupId msMatServiceHeaderSpTblByMsGroupId ;
	//msMatServiceHeaderSpTblByMsTestId
	
	// Property accessors

	public Integer getPackageGroupTestId() {
		return this.packageGroupTestId;
	}

	public void setPackageGroupTestId(Integer packageGroupTestId) {
		this.packageGroupTestId = packageGroupTestId;
	}
	
	public String getVolumeRequired() {
		return volumeRequired;
	}

	public void setVolumeRequired(String volumeRequired) {
		this.volumeRequired = volumeRequired;
	}

	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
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

	public MasterContainerTypeTbl getMasterContainerTypeTbl() {
		return masterContainerTypeTbl;
	}

	public void setMasterContainerTypeTbl(
			MasterContainerTypeTbl masterContainerTypeTbl) {
		this.masterContainerTypeTbl = masterContainerTypeTbl;
	}

	public String getOrderId() {
		return this.orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getSmpBarcodeId() {
		return smpBarcodeId;
	}

	public void setSmpBarcodeId(String smpBarcodeId) {
		this.smpBarcodeId = smpBarcodeId;
	}


	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMsPanelId() {
		return msMatServiceHeaderSpTblByMsPanelId;
	}

	public void setMsMatServiceHeaderSpTblByMsPanelId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMsPanelId) {
		this.msMatServiceHeaderSpTblByMsPanelId = msMatServiceHeaderSpTblByMsPanelId;
	}

	public MasterSampleTypeTbl getMasterSampleTypeTbl() {
		return masterSampleTypeTbl;
	}

	public void setMasterSampleTypeTbl(MasterSampleTypeTbl masterSampleTypeTbl) {
		this.masterSampleTypeTbl = masterSampleTypeTbl;
	}

	

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMsGroupId() {
		return msMatServiceHeaderSpTblByMsGroupId;
	}

	public void setMsMatServiceHeaderSpTblByMsGroupId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMsGroupId) {
		this.msMatServiceHeaderSpTblByMsGroupId = msMatServiceHeaderSpTblByMsGroupId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMsTestId() {
		return msMatServiceHeaderSpTblByMsTestId;
	}

	public void setMsMatServiceHeaderSpTblByMsTestId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMsTestId) {
		this.msMatServiceHeaderSpTblByMsTestId = msMatServiceHeaderSpTblByMsTestId;
	}

	public MsLaboratorySpTbl getMsLaboratorySpTbl() {
		return msLaboratorySpTbl;
	}

	public void setMsLaboratorySpTbl(MsLaboratorySpTbl msLaboratorySpTbl) {
		this.msLaboratorySpTbl = msLaboratorySpTbl;
	}

	public String getRank() {
		return rank;
	}

	public void setRank(String rank) {
		this.rank = rank;
	}


}
