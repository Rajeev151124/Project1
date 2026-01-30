package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * DonorDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DonorDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String donarId;
	private MasterBloodGroupTbl masterBloodGroupTbl;
	private MasterDonorTypeTbl masterDonorTypeTbl;
	private MasterStateTbl masterStateTbl;
	private MasterCountryTbl masterCountryTbl;
	private MasterDiseasesTbl masterDiseasesTbl;
	private MasterNationalityTbl masterNationalityTbl;
	private MasterReligionTbl masterReligionTbl;
	private MasterOrganTypeTbl masterOrganTypeTbl;
	private MasterGenderTbl masterGenderTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private MasterRelationTbl masterRelationTbl;
	private MasterTitleTbl masterTitleTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterLanguageTbl masterLanguageTbl;
	private String donarDetails;
	private String firstName;
	private String middleName;
	private String lastName;
	private Date dob;
	private String maritalStatus;
	private String spouseName;
	private String fatherName;
	private String donorHistory;
	private String hsno;
	private String street;
	private String city;
	private Integer pincode;
	private Long phone;
	private String email;
	private String donorImagePath;
	private Integer drugsId;
	private String pastSurgery;
	private Byte donatedBloodBefore;
	private Date dateLastDonation;
	private Byte willingDonate;
	private String isShePregnant;
	private String abortion;
	private String smallChild;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private FormFile file;
	
	public FormFile getFile() {
		return file;
	}

	public void setFile(FormFile file) {
		this.file = file;
	}

	

	
	// Constructors

	/** default constructor */
	public DonorDetailsTbl() {
	}

	/** full constructor */
	

	// Property accessors

	public String getDonarId() {
		return this.donarId;
	}

	public void setDonarId(String donarId) {
		this.donarId = donarId;
	}

	public MasterBloodGroupTbl getMasterBloodGroupTbl() {
		return this.masterBloodGroupTbl;
	}

	public void setMasterBloodGroupTbl(MasterBloodGroupTbl masterBloodGroupTbl) {
		this.masterBloodGroupTbl = masterBloodGroupTbl;
	}

	public MasterDonorTypeTbl getMasterDonorTypeTbl() {
		return this.masterDonorTypeTbl;
	}

	public void setMasterDonorTypeTbl(MasterDonorTypeTbl masterDonorTypeTbl) {
		this.masterDonorTypeTbl = masterDonorTypeTbl;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return this.masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}

	public MasterDiseasesTbl getMasterDiseasesTbl() {
		return this.masterDiseasesTbl;
	}

	public void setMasterDiseasesTbl(MasterDiseasesTbl masterDiseasesTbl) {
		this.masterDiseasesTbl = masterDiseasesTbl;
	}

	public MasterNationalityTbl getMasterNationalityTbl() {
		return this.masterNationalityTbl;
	}

	public void setMasterNationalityTbl(
			MasterNationalityTbl masterNationalityTbl) {
		this.masterNationalityTbl = masterNationalityTbl;
	}

	public MasterReligionTbl getMasterReligionTbl() {
		return this.masterReligionTbl;
	}

	public void setMasterReligionTbl(MasterReligionTbl masterReligionTbl) {
		this.masterReligionTbl = masterReligionTbl;
	}

	public MasterOrganTypeTbl getMasterOrganTypeTbl() {
		return this.masterOrganTypeTbl;
	}

	public void setMasterOrganTypeTbl(MasterOrganTypeTbl masterOrganTypeTbl) {
		this.masterOrganTypeTbl = masterOrganTypeTbl;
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

	public MasterRelationTbl getMasterRelationTbl() {
		return this.masterRelationTbl;
	}

	public void setMasterRelationTbl(MasterRelationTbl masterRelationTbl) {
		this.masterRelationTbl = masterRelationTbl;
	}

	public MasterTitleTbl getMasterTitleTbl() {
		return this.masterTitleTbl;
	}

	public void setMasterTitleTbl(MasterTitleTbl masterTitleTbl) {
		this.masterTitleTbl = masterTitleTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MasterLanguageTbl getMasterLanguageTbl() {
		return this.masterLanguageTbl;
	}

	public void setMasterLanguageTbl(MasterLanguageTbl masterLanguageTbl) {
		this.masterLanguageTbl = masterLanguageTbl;
	}

	public String getDonarDetails() {
		return this.donarDetails;
	}

	public void setDonarDetails(String donarDetails) {
		this.donarDetails = donarDetails;
	}

	public String getFirstName() {
		return this.firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return this.middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Date getDob() {
		return this.dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getMaritalStatus() {
		return this.maritalStatus;
	}

	public void setMaritalStatus(String maritalStatus) {
		this.maritalStatus = maritalStatus;
	}

	public String getSpouseName() {
		return this.spouseName;
	}

	public void setSpouseName(String spouseName) {
		this.spouseName = spouseName;
	}

	public String getFatherName() {
		return this.fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public String getDonorHistory() {
		return this.donorHistory;
	}

	public void setDonorHistory(String donorHistory) {
		this.donorHistory = donorHistory;
	}

	public String getHsno() {
		return this.hsno;
	}

	public void setHsno(String hsno) {
		this.hsno = hsno;
	}

	public String getStreet() {
		return this.street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getCity() {
		return this.city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Integer getPincode() {
		return this.pincode;
	}

	public void setPincode(Integer pincode) {
		this.pincode = pincode;
	}

	public Long getPhone() {
		return this.phone;
	}

	public void setPhone(Long phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDonorImagePath() {
		return this.donorImagePath;
	}

	public void setDonorImagePath(String donorImagePath) {
		this.donorImagePath = donorImagePath;
	}

	public Integer getDrugsId() {
		return this.drugsId;
	}

	public void setDrugsId(Integer drugsId) {
		this.drugsId = drugsId;
	}

	public String getPastSurgery() {
		return this.pastSurgery;
	}

	public void setPastSurgery(String pastSurgery) {
		this.pastSurgery = pastSurgery;
	}

	public Byte getDonatedBloodBefore() {
		return this.donatedBloodBefore;
	}

	public void setDonatedBloodBefore(Byte donatedBloodBefore) {
		this.donatedBloodBefore = donatedBloodBefore;
	}

	public Date getDateLastDonation() {
		return this.dateLastDonation;
	}

	public void setDateLastDonation(Date dateLastDonation) {
		this.dateLastDonation = dateLastDonation;
	}

	public Byte getWillingDonate() {
		return this.willingDonate;
	}

	public void setWillingDonate(Byte willingDonate) {
		this.willingDonate = willingDonate;
	}

	public String getIsShePregnant() {
		return this.isShePregnant;
	}

	public void setIsShePregnant(String isShePregnant) {
		this.isShePregnant = isShePregnant;
	}

	public String getAbortion() {
		return this.abortion;
	}

	public void setAbortion(String abortion) {
		this.abortion = abortion;
	}

	public String getSmallChild() {
		return this.smallChild;
	}

	public void setSmallChild(String smallChild) {
		this.smallChild = smallChild;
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

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

}