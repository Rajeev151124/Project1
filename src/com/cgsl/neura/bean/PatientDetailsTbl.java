package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * PatientDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings({"rawtypes","unchecked"})
public class PatientDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String patientId;
	private MasterBloodGroupTbl masterBloodGroupTbl;
	private MasterPatientcategoryTbl masterPatientcategoryTbl;
	private MasterNationalityTbl masterNationalityTbl;
	private EmpDetailsTbl empDetailsTbl;
	private MasterStateTbl masterStateTbl;
	private MasterRelationTbl masterRelationTblByEmployeeRelationId;
	private MasterReligionTbl masterReligionTbl;
	private MasterPatientTypeTbl masterPatientTypeTbl;
	private MasterGenderTbl masterGenderTbl;
	private MasterCountryTbl masterCountryTbl;
	private MasterTitleTbl masterTitleTbl;
	private MasterRelationTbl masterRelationTblByNextkinRelationId;
	private MasterLanguageTbl masterLanguageTbl;
	private MasterInsuranceCompanyTbl masterInsuranceCompanyTbl;
	private MasterPatientSourceTbl masterPatientSourceTbl;
	private MasterPaymentModeTbl masterPaymentModeTbl;
	private MasterRelationTbl masterRelationTbl;
	private TemporaryPatientTbl temporaryPatientTbl;
	private MasterDistrictTbl masterDistrictTbl;
	private MasterCardTbl masterCardTbl;
	private MasterInterPatCategoryTbl masterInterPatCategoryTbl;
	private MsCustomerSpTbl msCustomerSpTbl; 
	private MasterDepartmentTbl masterDepartmentTbl;// Added for to fetch Speciality 
	private String rtNo;
	private EmpMasterDepartmentTbl empMasterDepartmentTbl;	
	private String firstName;
	private String middleName;
	private String lastName;
	private String alias;
	private Date dob;
	private Integer height;
	private Integer weight;
	private String spouseName;
	private String maritalStatus;
	private String fatherName;
	private String motherName;
	private String mobile;
	private String email;
	private String corrHsno;
	private String corrStreet;
	private String corrCity;
	private String corrPincode;
	private String corrPhone;
	private String nextkinName;
	private String employeeStatus;
	private Double registrationFee;
	private String cardHolderName;
	private Long cradNo;
	private Integer cashReceiptNo;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String mothersMedian;
	private Byte isKinAddress;
	private Byte isTemporaryAddress;
	private Byte isPermanentAddress;
	private String patientImagePath;
	private Byte editFlag;
	private Byte convertedFlag;
	private String editingBy;
	private Long approvalNo;
	private String patientCategoryDesc;
	private String emergencyNo;
	private String emergencyRelDesc;
	private String secContactNo;
	private String occupationDesc;
	private String ambulanceDetails;
	private String chosenFor;
	private String otherAmbulanceDesc;
	private Byte estimatedAge;
	private String updatedBy;
	private Date updatedDate;
	private Byte dueFlag;
	private Date startTime;
	private String authenticatedBy;
	private String whiteCardNumber;
	private String ehsEmployeeId;
	private byte[] barcode;
	private byte[] qrcode;
	private byte[] photoIdCard;
	private UserProfilesTbl userProfilesTbl;
	private String patientSourceName;
	private String patientSourceEmail;
	private String patientSourceAddress;
	private String patientSourceSontactno;
	private String bankName;
	private String batchNo;
	private String cardType;
	private String expiryDate;
	private String invoiceNo;
	private String paymentNo;
	private String clearanceNo;
	private String ipAddress;
	private String patientRefNo;
	private String invoiceRefNo;
	private String paymentRefNo;
	private String empDesignation;
	/*Newly Added*/
	private String patientStatus;
	private String remarks;
	private String extPatientId;
	private String discountRemarks;
	private Set kinAddressTbls = new HashSet(0);
	private Set episodeTagTbls = new HashSet(0);	
	private Set temporaryAddressTbls = new HashSet(0);
	private Set donorDetailsTbls = new HashSet(0);
	private Set episodePayerPlanTbls = new HashSet(0);
	private Set episodeDetailsTbls = new HashSet(0);
	private Set episodeServiceRenderedTbls = new HashSet(0);
	private Set permanentAddressTbls = new HashSet(0);
	
	private FormFile file;
	
	//add by sagar
	private Byte isMigreated;
	// Constructors
	//Added by venky Discount
	private Double  discAmount;
	private Double disPerce;
	private Double netAmount;
	private Date cardValidUpto;

	//Addedd By Aswini
	private String babyBirthTime;
	private String motherId;
	private String aadharCard;
	private String categoryPat;
	
	// added Anil kumar for ABDM 
	private String abhaNumber;
	private String abhaAddress;
	private String depEmpId;
	private String userName;
	private String immunizationLinked;
	private EmpPatientCategoryTbl empPatientCategoryTbl;
	
	public String getCategoryPat() {
		return categoryPat;
	}


	public void setCategoryPat(String categoryPat) {
		this.categoryPat = categoryPat;
	}


	public String getAadharCard() {
		return aadharCard;
	}


	public void setAadharCard(String aadharCard) {
		this.aadharCard = aadharCard;
	}


	/** default constructor */
	
	
	public PatientDetailsTbl() {
	}

	
	public String getWhiteCardNumber() {
		return whiteCardNumber;
	}

	public void setWhiteCardNumber(String whiteCardNumber) {
		this.whiteCardNumber = whiteCardNumber;
	}

	public String getEhsEmployeeId() {
		return ehsEmployeeId;
	}

	public void setEhsEmployeeId(String ehsEmployeeId) {
		this.ehsEmployeeId = ehsEmployeeId;
	}

	public FormFile getFile() {
		return file;
	}

	public void setFile(FormFile file) {
		this.file = file;
	}

	/** minimal constructor */
	public PatientDetailsTbl(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	//For documents upload
	private List<FormFile> formFiles = new ArrayList<>();

	//private List formFiles = new ArrayList();

	public List getUploads() {
		return this.formFiles; 
	}

	public void setUploads(int iIndex, FormFile formFile){
	   this.formFiles.add(formFile);
	}
	// Property accessors

	public String getPatientId() {
		return this.patientId;
	}

	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public MasterBloodGroupTbl getMasterBloodGroupTbl() {
		return this.masterBloodGroupTbl;
	}

	public void setMasterBloodGroupTbl(MasterBloodGroupTbl masterBloodGroupTbl) {
		this.masterBloodGroupTbl = masterBloodGroupTbl;
	}

	public MasterPatientcategoryTbl getMasterPatientcategoryTbl() {
		return this.masterPatientcategoryTbl;
	}

	public void setMasterPatientcategoryTbl(
			MasterPatientcategoryTbl masterPatientcategoryTbl) {
		this.masterPatientcategoryTbl = masterPatientcategoryTbl;
	}

	public MasterNationalityTbl getMasterNationalityTbl() {
		return this.masterNationalityTbl;
	}

	public void setMasterNationalityTbl(
			MasterNationalityTbl masterNationalityTbl) {
		this.masterNationalityTbl = masterNationalityTbl;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public MasterRelationTbl getMasterRelationTblByEmployeeRelationId() {
		return this.masterRelationTblByEmployeeRelationId;
	}

	public void setMasterRelationTblByEmployeeRelationId(
			MasterRelationTbl masterRelationTblByEmployeeRelationId) {
		this.masterRelationTblByEmployeeRelationId = masterRelationTblByEmployeeRelationId;
	}

	public MasterReligionTbl getMasterReligionTbl() {
		return this.masterReligionTbl;
	}

	public void setMasterReligionTbl(MasterReligionTbl masterReligionTbl) {
		this.masterReligionTbl = masterReligionTbl;
	}

	public MasterPatientTypeTbl getMasterPatientTypeTbl() {
		return this.masterPatientTypeTbl;
	}

	public void setMasterPatientTypeTbl(
			MasterPatientTypeTbl masterPatientTypeTbl) {
		this.masterPatientTypeTbl = masterPatientTypeTbl;
	}

	public MasterGenderTbl getMasterGenderTbl() {
		return this.masterGenderTbl;
	}
	public void setMasterGenderTbl(MasterGenderTbl masterGenderTbl) {
		this.masterGenderTbl = masterGenderTbl;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return this.masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}

	public MasterTitleTbl getMasterTitleTbl() {
		return this.masterTitleTbl;
	}

	public void setMasterTitleTbl(MasterTitleTbl masterTitleTbl) {
		this.masterTitleTbl = masterTitleTbl;
	}

	public MasterRelationTbl getMasterRelationTblByNextkinRelationId() {
		return this.masterRelationTblByNextkinRelationId;
	}

	public void setMasterRelationTblByNextkinRelationId(
			MasterRelationTbl masterRelationTblByNextkinRelationId) {
		this.masterRelationTblByNextkinRelationId = masterRelationTblByNextkinRelationId;
	}

	public MasterLanguageTbl getMasterLanguageTbl() {
		return this.masterLanguageTbl;
	}

	public void setMasterLanguageTbl(MasterLanguageTbl masterLanguageTbl) {
		this.masterLanguageTbl = masterLanguageTbl;
	}

	public MasterInsuranceCompanyTbl getMasterInsuranceCompanyTbl() {
		return masterInsuranceCompanyTbl;
	}

	public void setMasterInsuranceCompanyTbl(
			MasterInsuranceCompanyTbl masterInsuranceCompanyTbl) {
		this.masterInsuranceCompanyTbl = masterInsuranceCompanyTbl;
	}

	public MasterPatientSourceTbl getMasterPatientSourceTbl() {
		return masterPatientSourceTbl;
	}

	public void setMasterPatientSourceTbl(
			MasterPatientSourceTbl masterPatientSourceTbl) {
		this.masterPatientSourceTbl = masterPatientSourceTbl;
	}

	public MasterPaymentModeTbl getMasterPaymentModeTbl() {
		return masterPaymentModeTbl;
	}

	public void setMasterPaymentModeTbl(MasterPaymentModeTbl masterPaymentModeTbl) {
		this.masterPaymentModeTbl = masterPaymentModeTbl;
	}

	public MasterCardTbl getMasterCardTbl() {
		return masterCardTbl;
	}

	public void setMasterCardTbl(MasterCardTbl masterCardTbl) {
		this.masterCardTbl = masterCardTbl;
	}

	public String getFirstName() {
		if(firstName!=null){
			return this.firstName.toUpperCase();
		}else{
			return this.firstName;
		}
	}

	public void setFirstName(String firstName) {
		if(lastName!=null){
			this.firstName =	firstName.toUpperCase();
		}else{
			this.firstName =	firstName;
		}
	}

	public String getMiddleName() {
		if(middleName!=null){
			return this.middleName.toUpperCase();
		}else{
			return this.middleName;
		}
	}

	public void setMiddleName(String middleName) {
		if(middleName!=null){
			this.middleName =	middleName.toUpperCase();
		}else{
			this.middleName =	middleName;
		}
	}

	public String getLastName() {
		if(lastName!=null){
			return this.lastName.toUpperCase();
		}else{
			return this.lastName;
		}
	}

	public void setLastName(String lastName) {
		if(lastName!=null){
			this.lastName =	lastName.toUpperCase();
		}else{
			this.lastName =	lastName;
		}
	}

	public String getAlias() {
		return this.alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}

	public Date getDob() {
		return this.dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public Integer getHeight() {
		return this.height;
	}

	public void setHeight(Integer height) {
		this.height = height;
	}

	public Integer getWeight() {
		return this.weight;
	}

	public void setWeight(Integer weight) {
		this.weight = weight;
	}

	public String getSpouseName() {
		return this.spouseName;
	}

	public void setSpouseName(String spouseName) {
		this.spouseName = spouseName;
	}

	public String getMaritalStatus() {
		return this.maritalStatus;
	}

	public void setMaritalStatus(String maritalStatus) {
		this.maritalStatus = maritalStatus;
	}

	public String getFatherName() {
		return this.fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}
	
	

	public String getMotherName() {
		return motherName;
	}

	public void setMotherName(String motherName) {
		this.motherName = motherName;
	}

	public String getMobile() {
		return this.mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCorrHsno() {
		return this.corrHsno;
	}

	public void setCorrHsno(String corrHsno) {
		this.corrHsno = corrHsno;
	}

	public String getCorrStreet() {
		return this.corrStreet;
	}

	public void setCorrStreet(String corrStreet) {
		this.corrStreet = corrStreet;
	}

	public String getCorrCity() {
		return this.corrCity;
	}

	public void setCorrCity(String corrCity) {
		this.corrCity = corrCity;
	}

	public String getCorrPincode() {
		return this.corrPincode;
	}

	public void setCorrPincode(String corrPincode) {
		this.corrPincode = corrPincode;
	}

	public String getCorrPhone() {
		return this.corrPhone;
	}

	public void setCorrPhone(String corrPhone) {
		this.corrPhone = corrPhone;
	}

	public String getNextkinName() {
		return this.nextkinName;
	}

	public void setNextkinName(String nextkinName) {
		this.nextkinName = nextkinName;
	}

	public String getEmployeeStatus() {
		return this.employeeStatus;
	}

	public void setEmployeeStatus(String employeeStatus) {
		this.employeeStatus = employeeStatus;
	}

	public Double getRegistrationFee() {
		return this.registrationFee;
	}

	public void setRegistrationFee(Double registrationFee) {
		this.registrationFee = registrationFee;
	}

	public String getCardHolderName() {
		return this.cardHolderName;
	}

	public void setCardHolderName(String cardHolderName) {
		this.cardHolderName = cardHolderName;
	}

	public Long getCradNo() {
		return this.cradNo;
	}

	public void setCradNo(Long cradNo) {
		this.cradNo = cradNo;
	}

	public Integer getCashReceiptNo() {
		return this.cashReceiptNo;
	}

	public void setCashReceiptNo(Integer cashReceiptNo) {
		this.cashReceiptNo = cashReceiptNo;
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

	public String getMothersMedian() {
		return this.mothersMedian;
	}

	public void setMothersMedian(String mothersMedian) {
		this.mothersMedian = mothersMedian;
	}

	public Byte getIsKinAddress() {
		return this.isKinAddress;
	}

	public void setIsKinAddress(Byte isKinAddress) {
		this.isKinAddress = isKinAddress;
	}

	public Byte getIsTemporaryAddress() {
		return this.isTemporaryAddress;
	}

	public void setIsTemporaryAddress(Byte isTemporaryAddress) {
		this.isTemporaryAddress = isTemporaryAddress;
	}

	public Byte getIsPermanentAddress() {
		return this.isPermanentAddress;
	}

	public void setIsPermanentAddress(Byte isPermanentAddress) {
		this.isPermanentAddress = isPermanentAddress;
	}

	public String getPatientImagePath() {
		return this.patientImagePath;
	}

	public void setPatientImagePath(String patientImagePath) {
		this.patientImagePath = patientImagePath;
	}

	public Long getApprovalNo() {
		return this.approvalNo;
	}

	public void setApprovalNo(Long approvalNo) {
		this.approvalNo = approvalNo;
	}

	public Byte getEditFlag() {
		return editFlag;
	}

	public void setEditFlag(Byte editFlag) {
		this.editFlag = editFlag;
	}
	
	public Byte getConvertedFlag() {
		return convertedFlag;
	}

	public void setConvertedFlag(Byte convertedFlag) {
		this.convertedFlag = convertedFlag;
	}

	public String getEditingBy() {
		return editingBy;
	}

	public void setEditingBy(String editingBy) {
		this.editingBy = editingBy;
	}

	public Set getKinAddressTbls() {
		return this.kinAddressTbls;
	}

	public void setKinAddressTbls(Set kinAddressTbls) {
		this.kinAddressTbls = kinAddressTbls;
	}

	public String getPatientCategoryDesc() {
		return patientCategoryDesc;
	}

	public void setPatientCategoryDesc(String patientCategoryDesc) {
		this.patientCategoryDesc = patientCategoryDesc;
	}

	public String getEmergencyNo() {
		return emergencyNo;
	}

	public void setEmergencyNo(String emergencyNo) {
		this.emergencyNo = emergencyNo;
	}

	public String getEmergencyRelDesc() {
		return emergencyRelDesc;
	}

	public void setEmergencyRelDesc(String emergencyRelDesc) {
		this.emergencyRelDesc = emergencyRelDesc;
	}

	public String getSecContactNo() {
		return secContactNo;
	}

	public void setSecContactNo(String secContactNo) {
		this.secContactNo = secContactNo;
	}

	public String getOccupationDesc() {
		return occupationDesc;
	}

	public void setOccupationDesc(String occupationDesc) {
		this.occupationDesc = occupationDesc;
	}

	public String getAmbulanceDetails() {
		return ambulanceDetails;
	}

	public void setAmbulanceDetails(String ambulanceDetails) {
		this.ambulanceDetails = ambulanceDetails;
	}
	
	public String getChosenFor() {
		return chosenFor;
	}

	public void setChosenFor(String chosenFor) {
		this.chosenFor = chosenFor;
	}

	public String getOtherAmbulanceDesc() {
		return otherAmbulanceDesc;
	}

	public void setOtherAmbulanceDesc(String otherAmbulanceDesc) {
		this.otherAmbulanceDesc = otherAmbulanceDesc;
	}

	public Byte getEstimatedAge() {
		return estimatedAge;
	}

	public void setEstimatedAge(Byte estimatedAge) {
		this.estimatedAge = estimatedAge;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public Byte getDueFlag() {
		return dueFlag;
	}

	public void setDueFlag(Byte dueFlag) {
		this.dueFlag = dueFlag;
	}

	public String getAuthenticatedBy() {
		return authenticatedBy;
	}

	public void setAuthenticatedBy(String authenticatedBy) {
		this.authenticatedBy = authenticatedBy;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public byte[] getBarcode() {
		return barcode;
	}

	public void setBarcode(byte[] barcode) {
		this.barcode = barcode;
	}

	public byte[] getQrcode() {
		return qrcode;
	}

	public void setQrcode(byte[] qrcode) {
		this.qrcode = qrcode;
	}

	public byte[] getPhotoIdCard() {
		return photoIdCard;
	}

	public void setPhotoIdCard(byte[] photoIdCard) {
		this.photoIdCard = photoIdCard;
	}

	public MasterRelationTbl getMasterRelationTbl() {
		return masterRelationTbl;
	}

	public void setMasterRelationTbl(MasterRelationTbl masterRelationTbl) {
		this.masterRelationTbl = masterRelationTbl;
	}

	public TemporaryPatientTbl getTemporaryPatientTbl() {
		return temporaryPatientTbl;
	}

	public void setTemporaryPatientTbl(TemporaryPatientTbl temporaryPatientTbl) {
		this.temporaryPatientTbl = temporaryPatientTbl;
	}

	public MasterDistrictTbl getMasterDistrictTbl() {
		return masterDistrictTbl;
	}

	public void setMasterDistrictTbl(MasterDistrictTbl masterDistrictTbl) {
		this.masterDistrictTbl = masterDistrictTbl;
	}

	public String getPatientSourceName() {
		return patientSourceName;
	}

	public void setPatientSourceName(String patientSourceName) {
		this.patientSourceName = patientSourceName;
	}

	public String getPatientSourceEmail() {
		return patientSourceEmail;
	}

	public void setPatientSourceEmail(String patientSourceEmail) {
		this.patientSourceEmail = patientSourceEmail;
	}

	public String getPatientSourceAddress() {
		return patientSourceAddress;
	}

	public void setPatientSourceAddress(String patientSourceAddress) {
		this.patientSourceAddress = patientSourceAddress;
	}

	public String getPatientSourceSontactno() {
		return patientSourceSontactno;
	}

	public void setPatientSourceSontactno(String patientSourceSontactno) {
		this.patientSourceSontactno = patientSourceSontactno;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getBatchNo() {
		return batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public String getCardType() {
		return cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	public String getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(String expiryDate) {
		this.expiryDate = expiryDate;
	}

	public Set getEpisodeTagTbls() {
		return this.episodeTagTbls;
	}

	public void setEpisodeTagTbls(Set episodeTagTbls) {
		this.episodeTagTbls = episodeTagTbls;
	}

	public Set getTemporaryAddressTbls() {
		return this.temporaryAddressTbls;
	}

	public void setTemporaryAddressTbls(Set temporaryAddressTbls) {
		this.temporaryAddressTbls = temporaryAddressTbls;
	}

	public Set getDonorDetailsTbls() {
		return this.donorDetailsTbls;
	}

	public void setDonorDetailsTbls(Set donorDetailsTbls) {
		this.donorDetailsTbls = donorDetailsTbls;
	}

	public Set getEpisodePayerPlanTbls() {
		return this.episodePayerPlanTbls;
	}

	public void setEpisodePayerPlanTbls(Set episodePayerPlanTbls) {
		this.episodePayerPlanTbls = episodePayerPlanTbls;
	}

	public Set getEpisodeDetailsTbls() {
		return this.episodeDetailsTbls;
	}

	public void setEpisodeDetailsTbls(Set episodeDetailsTbls) {
		this.episodeDetailsTbls = episodeDetailsTbls;
	}

	public Set getEpisodeServiceRenderedTbls() {
		return this.episodeServiceRenderedTbls;
	}

	public void setEpisodeServiceRenderedTbls(Set episodeServiceRenderedTbls) {
		this.episodeServiceRenderedTbls = episodeServiceRenderedTbls;
	}

	public Set getPermanentAddressTbls() {
		return this.permanentAddressTbls;
	}

	public void setPermanentAddressTbls(Set permanentAddressTbls) {
		this.permanentAddressTbls = permanentAddressTbls;
	}

	public MasterInterPatCategoryTbl getMasterInterPatCategoryTbl() {
		return masterInterPatCategoryTbl;
	}

	public void setMasterInterPatCategoryTbl(
			MasterInterPatCategoryTbl masterInterPatCategoryTbl) {
		this.masterInterPatCategoryTbl = masterInterPatCategoryTbl;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getPaymentNo() {
		return paymentNo;
	}

	public void setPaymentNo(String paymentNo) {
		this.paymentNo = paymentNo;
	}

	public String getClearanceNo() {
		return clearanceNo;
	}

	public void setClearanceNo(String clearanceNo) {
		this.clearanceNo = clearanceNo;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getPatientRefNo() {
		return patientRefNo;
	}

	public void setPatientRefNo(String patientRefNo) {
		this.patientRefNo = patientRefNo;
	}

	public String getInvoiceRefNo() {
		return invoiceRefNo;
	}

	public void setInvoiceRefNo(String invoiceRefNo) {
		this.invoiceRefNo = invoiceRefNo;
	}

	public String getPaymentRefNo() {
		return paymentRefNo;
	}

	public void setPaymentRefNo(String paymentRefNo) {
		this.paymentRefNo = paymentRefNo;
	}

	public String getRtNo() {
		return rtNo;
	}

	public void setRtNo(String rtNo) {
		this.rtNo = rtNo;
	}
	//Newly Added
	public String getPatientStatus() {
		return patientStatus;
	}

	public void setPatientStatus(String patientStatus) {
		this.patientStatus = patientStatus;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Double getDiscAmount() {
		return discAmount;
	}

	public void setDiscAmount(Double discAmount) {
		this.discAmount = discAmount;
	}

	public Double getDisPerce() {
		return disPerce;
	}

	public void setDisPerce(Double disPerce) {
		this.disPerce = disPerce;
	}

	public Double getNetAmount() {
		return netAmount;
	}

	public void setNetAmount(Double netAmount) {
		this.netAmount = netAmount;
	}

	public String getExtPatientId() {
		return extPatientId;
	}

	public void setExtPatientId(String extPatientId) {
		this.extPatientId = extPatientId;
	}

	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}

	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}

	public String getDiscountRemarks() {
		return discountRemarks;
	}

	public void setDiscountRemarks(String discountRemarks) {
		this.discountRemarks = discountRemarks;
	}
	public Byte getIsMigreated() {
		return isMigreated;
	}

	public void setIsMigreated(Byte isMigreated) {
		this.isMigreated = isMigreated;
	}

	public Date getCardValidUpto() {
		return cardValidUpto;
	}

	public void setCardValidUpto(Date cardValidUpto) {
		this.cardValidUpto = cardValidUpto;
	}


	public String getBabyBirthTime() {
		return babyBirthTime;
	}


	public void setBabyBirthTime(String babyBirthTime) {
		this.babyBirthTime = babyBirthTime;
	}


	public String getMotherId() {
		return motherId;
	}

	public void setMotherId(String motherId) {
		this.motherId = motherId;
	}


	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}


	public String getAbhaNumber() {
		return abhaNumber;
	}


	public void setAbhaNumber(String abhaNumber) {
		this.abhaNumber = abhaNumber;
	}


	public String getAbhaAddress() {
		return abhaAddress;
	}


	public void setAbhaAddress(String abhaAddress) {
		this.abhaAddress = abhaAddress;
	}


	public String getUserName() {
		return userName;
	}


	public void setUserName(String userName) {
		this.userName = userName;
	}


	public String getDepEmpId() {
		return depEmpId;
	}


	public void setDepEmpId(String depEmpId) {
		this.depEmpId = depEmpId;
	}


	public EmpPatientCategoryTbl getEmpPatientCategoryTbl() {
		return empPatientCategoryTbl;
	}


	public void setEmpPatientCategoryTbl(EmpPatientCategoryTbl empPatientCategoryTbl) {
		this.empPatientCategoryTbl = empPatientCategoryTbl;
	}


	public String getImmunizationLinked() {
		return immunizationLinked;
	}


	public void setImmunizationLinked(String immunizationLinked) {
		this.immunizationLinked = immunizationLinked;
	}
	
	public EmpMasterDepartmentTbl getEmpMasterDepartmentTbl() {
		return empMasterDepartmentTbl;
	}

	public void setEmpMasterDepartmentTbl(
			EmpMasterDepartmentTbl empMasterDepartmentTbl) {
		this.empMasterDepartmentTbl = empMasterDepartmentTbl;
	}
	public String getEmpDesignation() {
		return empDesignation;
	}

	public void setEmpDesignation(String empDesignation) {
		this.empDesignation = empDesignation;
	}


	public UserProfilesTbl getUserProfilesTbl() {
		return userProfilesTbl;
	}


	public void setUserProfilesTbl(UserProfilesTbl userProfilesTbl) {
		this.userProfilesTbl = userProfilesTbl;
	}
	
}