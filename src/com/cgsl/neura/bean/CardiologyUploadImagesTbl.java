package com.cgsl.neura.bean;

/**
 * RadiologyUploadImagesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CardiologyUploadImagesTbl implements java.io.Serializable {

	// Fields

	private Integer id;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private Integer imageId;
	private String path;
	private String patientAcknowledgementId;

	// Constructors

	/** default constructor */
	public CardiologyUploadImagesTbl() {
	}

	/** full constructor */
	public CardiologyUploadImagesTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			PatientDetailsTbl patientDetailsTbl, Integer imageId, String path) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.imageId = imageId;
		this.path = path;
	}

	// Property accessors

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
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

	public Integer getImageId() {
		return this.imageId;
	}

	public void setImageId(Integer imageId) {
		this.imageId = imageId;
	}

	public String getPath() {
		return this.path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getPatientAcknowledgementId() {
		return patientAcknowledgementId;
	}

	public void setPatientAcknowledgementId(String patientAcknowledgementId) {
		this.patientAcknowledgementId = patientAcknowledgementId;
	}

}