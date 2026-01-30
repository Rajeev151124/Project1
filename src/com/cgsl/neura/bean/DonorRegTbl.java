package com.cgsl.neura.bean;

import java.util.Date;
import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;
/**
 * DonorRegTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DonorRegTbl  extends ActionForm  implements java.io.Serializable {

	// Fields

	private String donorId;
	private MasterReligionTbl masterReligionTbl;
	private MasterBloodGroupTbl masterBloodGroupTbl;
	private MasterGenderTbl masterGenderTbl;
	private MasterStateTbl masterStateTbl;
	private MasterTitleTbl masterTitleTbl;
	private MasterCountryTbl masterCountryTbl;
	private MasterNationalityTbl masterNationalityTbl;
	private String firstName;
	private String middleName;
	private String lastName;
	private Date dob;
	private String fatherName;
	private String address1;
	private String address2;
	private String pincode;
	private String telephoneNo;
	private String phoneNo;
	private String email;
	private byte[] donorImage;
	private String occupationDesc;
	private String organizationDesc;
	private String isNeedBlood;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
	private FormFile file;
	//extra fields
	private String isDonatedPreviously;
	private Integer numOfOccations;
	private Date lastDonatedDate;
	private String lastFieldTime;
	private String isDiscomfortDonate;
	private Long fax;
	//Added for Image Path:Venky
	private String donorImagePath;
	//Added for Remarks: yamini
	private String remarks;
	
	public FormFile getFile() {
		return file;
	}
	public void setFile(FormFile file) {
		this.file = file;
	}
	public String getDonorId() {
		return this.donorId;
	}

	public void setDonorId(String donorId) {
		this.donorId = donorId;
	}

	public MasterReligionTbl getMasterReligionTbl() {
		return this.masterReligionTbl;
	}

	public void setMasterReligionTbl(MasterReligionTbl masterReligionTbl) {
		this.masterReligionTbl = masterReligionTbl;
	}

	public MasterBloodGroupTbl getMasterBloodGroupTbl() {
		return this.masterBloodGroupTbl;
	}

	public void setMasterBloodGroupTbl(MasterBloodGroupTbl masterBloodGroupTbl) {
		this.masterBloodGroupTbl = masterBloodGroupTbl;
	}

	public MasterGenderTbl getMasterGenderTbl() {
		return this.masterGenderTbl;
	}

	public void setMasterGenderTbl(MasterGenderTbl masterGenderTbl) {
		this.masterGenderTbl = masterGenderTbl;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public MasterTitleTbl getMasterTitleTbl() {
		return this.masterTitleTbl;
	}

	public void setMasterTitleTbl(MasterTitleTbl masterTitleTbl) {
		this.masterTitleTbl = masterTitleTbl;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return this.masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}

	public MasterNationalityTbl getMasterNationalityTbl() {
		return this.masterNationalityTbl;
	}

	public void setMasterNationalityTbl(
			MasterNationalityTbl masterNationalityTbl) {
		this.masterNationalityTbl = masterNationalityTbl;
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

	public String getFatherName() {
		return this.fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public String getAddress1() {
		return this.address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return this.address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getPincode() {
		return this.pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getTelephoneNo() {
		return this.telephoneNo;
	}

	public void setTelephoneNo(String telephoneNo) {
		this.telephoneNo = telephoneNo;
	}

	public String getPhoneNo() {
		return this.phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	
	public byte[] getDonorImage() {
		return donorImage;
	}

	public void setDonorImage(byte[] donorImage) {
		this.donorImage = donorImage;
	}

	public String getOccupationDesc() {
		return this.occupationDesc;
	}

	public void setOccupationDesc(String occupationDesc) {
		this.occupationDesc = occupationDesc;
	}

	public String getOrganizationDesc() {
		return this.organizationDesc;
	}

	public void setOrganizationDesc(String organizationDesc) {
		this.organizationDesc = organizationDesc;
	}

	public String getIsNeedBlood() {
		return this.isNeedBlood;
	}

	public void setIsNeedBlood(String isNeedBlood) {
		this.isNeedBlood = isNeedBlood;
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

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedTime() {
		return this.updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}

	public String getIsDonatedPreviously() {
		return isDonatedPreviously;
	}

	public void setIsDonatedPreviously(String isDonatedPreviously) {
		this.isDonatedPreviously = isDonatedPreviously;
	}

	

	public Date getLastDonatedDate() {
		return lastDonatedDate;
	}

	public void setLastDonatedDate(Date lastDonatedDate) {
		this.lastDonatedDate = lastDonatedDate;
	}

	public String getLastFieldTime() {
		return lastFieldTime;
	}

	public void setLastFieldTime(String lastFieldTime) {
		this.lastFieldTime = lastFieldTime;
	}

	public String getIsDiscomfortDonate() {
		return isDiscomfortDonate;
	}

	public void setIsDiscomfortDonate(String isDiscomfortDonate) {
		this.isDiscomfortDonate = isDiscomfortDonate;
	}

	public Integer getNumOfOccations() {
		return numOfOccations;
	}

	public void setNumOfOccations(Integer numOfOccations) {
		this.numOfOccations = numOfOccations;
	}

	public Long getFax() {
		return fax;
	}

	public void setFax(Long fax) {
		this.fax = fax;
	}
	public String getDonorImagePath() {
		return donorImagePath;
	}
	public void setDonorImagePath(String donorImagePath) {
		this.donorImagePath = donorImagePath;
	}
	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	

}