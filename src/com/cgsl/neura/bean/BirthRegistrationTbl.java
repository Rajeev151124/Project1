package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * BirthRegistrationTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class BirthRegistrationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String birthRegistrationId;
	private MasterNotifiedTbl masterNotifiedTbl;
	private MasterGenderTbl masterGenderTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterDeathPlaceTbl masterDeathPlaceTbl;
	private MasterDeliveryMethodTbl masterDeliveryMethodTbl;
	private String plurality;
	private Short recordNo;
	private Byte isStillBirth;
	private Date dateBirthDeath;
	private String timeBirthDeath;
	private Byte isEstimation;
	private String reasonEstimation;
	//private Integer placeDeathId;
	private Date notifiedDate;
	private String notifiedTime;
	private Byte isResidenceAddress;
	private Byte isReligion;
	private Byte isContactDetails;
	private Byte isTransferDetails;
	private String comments;
	private String babyWeight;
	private String reasonEstimationDeath;
	private Date dateOfBirth;
	private Date timeOfBirth;
	
	/*reason_estimation_death varchar(40)
	date_of_birth date
	time_of_birth time*/
	// Constructors

	/** default constructor */
	public BirthRegistrationTbl() {
	}

	
	// Property accessors

	public String getBirthRegistrationId() {
		return this.birthRegistrationId;
	}

	public void setBirthRegistrationId(String birthRegistrationId) {
		this.birthRegistrationId = birthRegistrationId;
	}

	public MasterDeathPlaceTbl getMasterDeathPlaceTbl() {
		return masterDeathPlaceTbl;
	}
	public void setMasterDeathPlaceTbl(MasterDeathPlaceTbl masterDeathPlaceTbl) {
		this.masterDeathPlaceTbl = masterDeathPlaceTbl;
	}
	
	public MasterNotifiedTbl getMasterNotifiedTbl() {
		return this.masterNotifiedTbl;
	}

	public void setMasterNotifiedTbl(MasterNotifiedTbl masterNotifiedTbl) {
		this.masterNotifiedTbl = masterNotifiedTbl;
	}

	public MasterGenderTbl getMasterGenderTbl() {
		return this.masterGenderTbl;
	}

	public void setMasterGenderTbl(MasterGenderTbl masterGenderTbl) {
		this.masterGenderTbl = masterGenderTbl;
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

	public String getPlurality() {
		return this.plurality;
	}

	public void setPlurality(String plurality) {
		this.plurality = plurality;
	}

	public Short getRecordNo() {
		return this.recordNo;
	}

	public void setRecordNo(Short recordNo) {
		this.recordNo = recordNo;
	}

	public Byte getIsStillBirth() {
		return this.isStillBirth;
	}

	public void setIsStillBirth(Byte isStillBirth) {
		this.isStillBirth = isStillBirth;
	}

	public Date getDateBirthDeath() {
		return this.dateBirthDeath;
	}

	public void setDateBirthDeath(Date dateBirthDeath) {
		this.dateBirthDeath = dateBirthDeath;
	}

	public String getTimeBirthDeath() {
		return this.timeBirthDeath;
	}

	public void setTimeBirthDeath(String timeBirthDeath) {
		this.timeBirthDeath = timeBirthDeath;
	}

	public Byte getIsEstimation() {
		return this.isEstimation;
	}

	public void setIsEstimation(Byte isEstimation) {
		this.isEstimation = isEstimation;
	}

	public String getReasonEstimation() {
		return this.reasonEstimation;
	}

	public void setReasonEstimation(String reasonEstimation) {
		this.reasonEstimation = reasonEstimation;
	}
	public Date getNotifiedDate() {
		return this.notifiedDate;
	}

	public void setNotifiedDate(Date notifiedDate) {
		this.notifiedDate = notifiedDate;
	}

	public String getNotifiedTime() {
		return this.notifiedTime;
	}

	public void setNotifiedTime(String notifiedTime) {
		this.notifiedTime = notifiedTime;
	}

	public Byte getIsResidenceAddress() {
		return this.isResidenceAddress;
	}

	public void setIsResidenceAddress(Byte isResidenceAddress) {
		this.isResidenceAddress = isResidenceAddress;
	}

	public Byte getIsReligion() {
		return this.isReligion;
	}

	public void setIsReligion(Byte isReligion) {
		this.isReligion = isReligion;
	}

	public Byte getIsContactDetails() {
		return this.isContactDetails;
	}

	public void setIsContactDetails(Byte isContactDetails) {
		this.isContactDetails = isContactDetails;
	}

	public Byte getIsTransferDetails() {
		return this.isTransferDetails;
	}

	public void setIsTransferDetails(Byte isTransferDetails) {
		this.isTransferDetails = isTransferDetails;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getBabyWeight() {
		return this.babyWeight;
	}

	public void setBabyWeight(String babyWeight) {
		this.babyWeight = babyWeight;
	}
	public String getReasonEstimationDeath() {
		return reasonEstimationDeath;
	}


	public void setReasonEstimationDeath(String reasonEstimationDeath) {
		this.reasonEstimationDeath = reasonEstimationDeath;
	}


	public Date getDateOfBirth() {
		return dateOfBirth;
	}


	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}


	public Date getTimeOfBirth() {
		return timeOfBirth;
	}

	public void setTimeOfBirth(Date timeOfBirth) {
		this.timeOfBirth = timeOfBirth;
	}


	public MasterDeliveryMethodTbl getMasterDeliveryMethodTbl() {
		return masterDeliveryMethodTbl;
	}


	public void setMasterDeliveryMethodTbl(
			MasterDeliveryMethodTbl masterDeliveryMethodTbl) {
		this.masterDeliveryMethodTbl = masterDeliveryMethodTbl;
	}

}