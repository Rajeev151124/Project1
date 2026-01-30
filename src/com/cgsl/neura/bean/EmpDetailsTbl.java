package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

import com.cgsl.neura.hrBean.EmployeeProfDetailsTbl;
import com.sun.enterprise.util.StringUtils;
import com.cgsl.neura.bean.MasterMedicalDisciplineTbl;
/**
 * EmpDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class EmpDetailsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Long employeeId;
	private MasterCountryTbl masterCountryTblByPerCountryId;
	private MasterStateTbl masterStateTblByTempStateId;
	private MasterBloodGroupTbl masterBloodGroupTbl;
	private MasterCountryTbl masterCountryTblByRelCountryId;
	private MasterStateTbl masterStateTblByPerStateId;
	private MasterDepartmentTbl masterDepartmentTblByDeptId;
	private MasterStateTbl masterStateTblByRelStateId;
	private MasterCountryTbl masterCountryTblByTempCountryId;
	private MasterReligionTbl masterReligionTbl;
	private MasterRoleTbl masterRoleTbl;
	private MasterGenderTbl masterGenderTbl;
	private MasterDepartmentTbl masterDepartmentTblByTranceferredDeptId;
	private MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl;
	private MasterTitleTbl masterTitleTbl;
	private MasterEmpTypeTbl masterEmpTypeTbl;
	private MasterLocationTbl masterLocationTblByTransferredLocationId;
	private MasterLanguageTbl masterLanguageTbl;
	private MasterLocationTbl masterLocationTblByRelLocationId;
	private EmployeeProfDetailsTbl employeeProfDetailsTbl;
	private MasterMedicalDisciplineTbl masterMedicalDisciplineTbl;
	private String empCode;
	private String firstName;
	private String middleName;
	private String lastName;
	private Date dob;
	private Date doj;
	private byte[] empImage;
	private String maritalStatus;
	private String fatherName;
	private String spouseName;
	private String mothersMaidenName;
	private Integer height;
	private Integer weight;
	private String idMarks;
	private String emergencyNo;
	private String empRegNum;
	private String emergencyContactPerson;
	private String tempHsno;
	private String tempStreet;
	private String tempCity;
	private Integer tempPincode;
	private String perHsno;
	private String perStreet;
	private String perCity;
	private String perPincode;
	private String grade;
	private String desigation;
	private String baseLocation;
	private String currentLocation;
	private String nextToKinname;
	private String nextKinel;
	private String relHsno;
	private String relCity;
	private String relPincode;
	private String relPhone;
	private String rmanager;
	private Integer fax;
	private String qualification;
	private String yearexp;
	private String modeOfEmployeement;
	private String shiftTimings;
	private String panNumber;
	private Date dateOfLeaving;
	private String unit;
	private String doc;
	private String modeOfPayment;
	private String employementStatus;
	private Date transferDate;
	private String designationAfterTransfer;
	private Date promationDate;
	private String designationAfterPromotion;
	private String email;
	private String noOfChilds;
	private Integer bankKey;
	private String epfNo;
	private Date pfEligibilityDate;
	private String personFundApplicationSchema;
	private String esicNo;
	private Date esicAdmissionDate;
	private String healthInsNo;
	private String nominee;
	private String roomNumber;
	private String tokenPrefix;
	private Set userProfilesTbls = new HashSet(0);
	private Set masterDepartmentTbls = new HashSet(0);
	private Set patientDetailsTbls = new HashSet(0);
	private byte[] digitalSignature;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedDate;
	private Date updatedTime;
	private String doctordetails;
	private FormFile file;
	
	private FormFile file1;
    private Integer isAdmin;
	
	public Integer getIsAdmin() {
		return isAdmin;
	}
	public void setIsAdmin(Integer isAdmin) {
		this.isAdmin = isAdmin;
	}
	public FormFile getFile1() {
		return file1;
	}
	public void setFile1(FormFile file1) {
		this.file1 = file1;
	}


	public String getDoctordetails() {
		return doctordetails;
	}

	public void setDoctordetails(String doctordetails) {
		this.doctordetails = doctordetails;
	}

	// Constructors
	private Integer isGPReferal;
	
	public FormFile getFile() {
		return file;
	}

	public void setFile(FormFile file) {
		this.file = file;
	}
	
	/** default constructor */
	public EmpDetailsTbl() {
	}

	/** minimal constructor */
	public EmpDetailsTbl(String empCode) {
		this.empCode = empCode;
	}

	/** full constructor */
	public EmpDetailsTbl(MasterCountryTbl masterCountryTblByPerCountryId,
			MasterStateTbl masterStateTblByTempStateId,
			MasterBloodGroupTbl masterBloodGroupTbl,
			MasterCountryTbl masterCountryTblByRelCountryId,
			MasterStateTbl masterStateTblByPerStateId,
			MasterDepartmentTbl masterDepartmentTblByDeptId,
			MasterStateTbl masterStateTblByRelStateId,
			MasterCountryTbl masterCountryTblByTempCountryId,
			MasterReligionTbl masterReligionTbl, MasterRoleTbl masterRoleTbl,
			MasterGenderTbl masterGenderTbl,
			MasterDepartmentTbl masterDepartmentTblByTranceferredDeptId,
			MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl,
			MasterTitleTbl masterTitleTbl, MasterEmpTypeTbl masterEmpTypeTbl,
			MasterLocationTbl masterLocationTblByTransferredLocationId,
			MasterLanguageTbl masterLanguageTbl,
			MasterLocationTbl masterLocationTblByRelLocationId, String empCode,
			String firstName, String middleName, String lastName, Date dob,
			Date doj,String maritalStatus, String fatherName,
			String spouseName, String mothersMaidenName, Integer height,
			Integer weight, String idMarks, String emergencyNo,
			String emergencyContactPerson, String tempHsno, String tempStreet,
			String tempCity, Integer tempPincode, String perHsno,
			String perStreet, String perCity, String perPincode, String grade,
			String desigation, String baseLocation, String currentLocation,
			String nextToKinname, String nextKinel, String relHsno,
			String relCity, String relPincode, String relPhone,
			String rmanager, Integer fax, String qualification, String yearexp,
			String modeOfEmployeement, String shiftTimings, String panNumber,
			Date dateOfLeaving, String unit, String doc, String modeOfPayment,
			String employementStatus, Date transferDate,
			String designationAfterTransfer, Date promationDate,
			String designationAfterPromotion, String email, String noOfChilds,
			Integer bankKey, String epfNo, Date pfEligibilityDate,
			String personFundApplicationSchema, String esicNo,
			Date esicAdmissionDate, String healthInsNo, String nominee,
			Set userProfilesTbls, Set masterDepartmentTbls,
			Set patientDetailsTbls,String generatedBy,Date generatedDate, Date generatedTime,String updatedBy,Date updatedDate,Date updatedTime) {
		this.masterCountryTblByPerCountryId = masterCountryTblByPerCountryId;
		this.masterStateTblByTempStateId = masterStateTblByTempStateId;
		this.masterBloodGroupTbl = masterBloodGroupTbl;
		this.masterCountryTblByRelCountryId = masterCountryTblByRelCountryId;
		this.masterStateTblByPerStateId = masterStateTblByPerStateId;
		this.masterDepartmentTblByDeptId = masterDepartmentTblByDeptId;
		this.masterStateTblByRelStateId = masterStateTblByRelStateId;
		this.masterCountryTblByTempCountryId = masterCountryTblByTempCountryId;
		this.masterReligionTbl = masterReligionTbl;
		this.masterRoleTbl = masterRoleTbl;
		this.masterGenderTbl = masterGenderTbl;
		this.masterDepartmentTblByTranceferredDeptId = masterDepartmentTblByTranceferredDeptId;
		this.masterCostCenterHierarchyTbl = masterCostCenterHierarchyTbl;
		this.masterTitleTbl = masterTitleTbl;
		this.masterEmpTypeTbl = masterEmpTypeTbl;
		this.masterLocationTblByTransferredLocationId = masterLocationTblByTransferredLocationId;
		this.masterLanguageTbl = masterLanguageTbl;
		this.masterLocationTblByRelLocationId = masterLocationTblByRelLocationId;
		this.empCode = empCode;
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.dob = dob;
		this.doj = doj;
		this.maritalStatus = maritalStatus;
		this.fatherName = fatherName;
		this.spouseName = spouseName;
		this.mothersMaidenName = mothersMaidenName;
		this.height = height;
		this.weight = weight;
		this.idMarks = idMarks;
		this.emergencyNo = emergencyNo;
		this.emergencyContactPerson = emergencyContactPerson;
		this.tempHsno = tempHsno;
		this.tempStreet = tempStreet;
		this.tempCity = tempCity;
		this.tempPincode = tempPincode;
		this.perHsno = perHsno;
		this.perStreet = perStreet;
		this.perCity = perCity;
		this.perPincode = perPincode;
		this.grade = grade;
		this.desigation = desigation;
		this.baseLocation = baseLocation;
		this.currentLocation = currentLocation;
		this.nextToKinname = nextToKinname;
		this.nextKinel = nextKinel;
		this.relHsno = relHsno;
		this.relCity = relCity;
		this.relPincode = relPincode;
		this.relPhone = relPhone;
		this.rmanager = rmanager;
		this.fax = fax;
		this.qualification = qualification;
		this.yearexp = yearexp;
		this.modeOfEmployeement = modeOfEmployeement;
		this.shiftTimings = shiftTimings;
		this.panNumber = panNumber;
		this.dateOfLeaving = dateOfLeaving;
		this.unit = unit;
		this.doc = doc;
		this.modeOfPayment = modeOfPayment;
		this.employementStatus = employementStatus;
		this.transferDate = transferDate;
		this.designationAfterTransfer = designationAfterTransfer;
		this.promationDate = promationDate;
		this.designationAfterPromotion = designationAfterPromotion;
		this.email = email;
		this.noOfChilds = noOfChilds;
		this.bankKey = bankKey;
		this.epfNo = epfNo;
		this.pfEligibilityDate = pfEligibilityDate;
		this.personFundApplicationSchema = personFundApplicationSchema;
		this.esicNo = esicNo;
		this.esicAdmissionDate = esicAdmissionDate;
		this.healthInsNo = healthInsNo;
		this.nominee = nominee;
		this.userProfilesTbls = userProfilesTbls;
		this.masterDepartmentTbls = masterDepartmentTbls;
		this.patientDetailsTbls = patientDetailsTbls;
		this.generatedBy=generatedBy;
		this.generatedDate=generatedDate;
		this.generatedTime= generatedTime;
		this.updatedBy=updatedBy;
		this.updatedDate=updatedDate;
		this.updatedTime=updatedTime;
	}

	// Property accessors

	public Long getEmployeeId() {
		return this.employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public MasterCountryTbl getMasterCountryTblByPerCountryId() {
		return this.masterCountryTblByPerCountryId;
	}

	public void setMasterCountryTblByPerCountryId(
			MasterCountryTbl masterCountryTblByPerCountryId) {
		this.masterCountryTblByPerCountryId = masterCountryTblByPerCountryId;
	}

	public MasterStateTbl getMasterStateTblByTempStateId() {
		return this.masterStateTblByTempStateId;
	}

	public void setMasterStateTblByTempStateId(
			MasterStateTbl masterStateTblByTempStateId) {
		this.masterStateTblByTempStateId = masterStateTblByTempStateId;
	}

	public MasterBloodGroupTbl getMasterBloodGroupTbl() {
		return this.masterBloodGroupTbl;
	}

	public void setMasterBloodGroupTbl(MasterBloodGroupTbl masterBloodGroupTbl) {
		this.masterBloodGroupTbl = masterBloodGroupTbl;
	}

	public MasterCountryTbl getMasterCountryTblByRelCountryId() {
		return this.masterCountryTblByRelCountryId;
	}

	public void setMasterCountryTblByRelCountryId(
			MasterCountryTbl masterCountryTblByRelCountryId) {
		this.masterCountryTblByRelCountryId = masterCountryTblByRelCountryId;
	}

	public MasterStateTbl getMasterStateTblByPerStateId() {
		return this.masterStateTblByPerStateId;
	}

	public void setMasterStateTblByPerStateId(
			MasterStateTbl masterStateTblByPerStateId) {
		this.masterStateTblByPerStateId = masterStateTblByPerStateId;
	}

	public MasterDepartmentTbl getMasterDepartmentTblByDeptId() {
		return this.masterDepartmentTblByDeptId;
	}

	public void setMasterDepartmentTblByDeptId(
			MasterDepartmentTbl masterDepartmentTblByDeptId) {
		this.masterDepartmentTblByDeptId = masterDepartmentTblByDeptId;
	}

	public MasterStateTbl getMasterStateTblByRelStateId() {
		return this.masterStateTblByRelStateId;
	}

	public void setMasterStateTblByRelStateId(
			MasterStateTbl masterStateTblByRelStateId) {
		this.masterStateTblByRelStateId = masterStateTblByRelStateId;
	}

	public MasterCountryTbl getMasterCountryTblByTempCountryId() {
		return this.masterCountryTblByTempCountryId;
	}

	public void setMasterCountryTblByTempCountryId(
			MasterCountryTbl masterCountryTblByTempCountryId) {
		this.masterCountryTblByTempCountryId = masterCountryTblByTempCountryId;
	}

	public MasterReligionTbl getMasterReligionTbl() {
		return this.masterReligionTbl;
	}

	public void setMasterReligionTbl(MasterReligionTbl masterReligionTbl) {
		this.masterReligionTbl = masterReligionTbl;
	}

	public MasterRoleTbl getMasterRoleTbl() {
		return this.masterRoleTbl;
	}

	public void setMasterRoleTbl(MasterRoleTbl masterRoleTbl) {
		this.masterRoleTbl = masterRoleTbl;
	}

	public MasterGenderTbl getMasterGenderTbl() {
		return this.masterGenderTbl;
	}

	public void setMasterGenderTbl(MasterGenderTbl masterGenderTbl) {
		this.masterGenderTbl = masterGenderTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTblByTranceferredDeptId() {
		return this.masterDepartmentTblByTranceferredDeptId;
	}

	public void setMasterDepartmentTblByTranceferredDeptId(
			MasterDepartmentTbl masterDepartmentTblByTranceferredDeptId) {
		this.masterDepartmentTblByTranceferredDeptId = masterDepartmentTblByTranceferredDeptId;
	}

	public MasterCostCenterHierarchyTbl getMasterCostCenterHierarchyTbl() {
		return this.masterCostCenterHierarchyTbl;
	}

	public void setMasterCostCenterHierarchyTbl(
			MasterCostCenterHierarchyTbl masterCostCenterHierarchyTbl) {
		this.masterCostCenterHierarchyTbl = masterCostCenterHierarchyTbl;
	}

	public MasterTitleTbl getMasterTitleTbl() {
		return this.masterTitleTbl;
	}

	public void setMasterTitleTbl(MasterTitleTbl masterTitleTbl) {
		this.masterTitleTbl = masterTitleTbl;
	}

	public MasterEmpTypeTbl getMasterEmpTypeTbl() {
		return this.masterEmpTypeTbl;
	}

	public void setMasterEmpTypeTbl(MasterEmpTypeTbl masterEmpTypeTbl) {
		this.masterEmpTypeTbl = masterEmpTypeTbl;
	}

	public MasterLocationTbl getMasterLocationTblByTransferredLocationId() {
		return this.masterLocationTblByTransferredLocationId;
	}

	public void setMasterLocationTblByTransferredLocationId(
			MasterLocationTbl masterLocationTblByTransferredLocationId) {
		this.masterLocationTblByTransferredLocationId = masterLocationTblByTransferredLocationId;
	}

	public MasterLanguageTbl getMasterLanguageTbl() {
		return this.masterLanguageTbl;
	}

	public void setMasterLanguageTbl(MasterLanguageTbl masterLanguageTbl) {
		this.masterLanguageTbl = masterLanguageTbl;
	}

	public MasterLocationTbl getMasterLocationTblByRelLocationId() {
		return this.masterLocationTblByRelLocationId;
	}

	public void setMasterLocationTblByRelLocationId(
			MasterLocationTbl masterLocationTblByRelLocationId) {
		this.masterLocationTblByRelLocationId = masterLocationTblByRelLocationId;
	}

	public String getEmpCode() {
		return this.empCode;
	}

	public void setEmpCode(String empCode) {
		this.empCode = empCode;
	}

	public String getFirstName() {
		return this.firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName =	StringUtils.UpperCaseFirstLetter(firstName);
	}

	public String getMiddleName() {
		return this.middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName =	StringUtils.UpperCaseFirstLetter(middleName);
	}

	public String getLastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName =	StringUtils.UpperCaseFirstLetter(lastName);
	}

	public Date getDob() {
		return this.dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public Date getDoj() {
		return this.doj;
	}

	public void setDoj(Date doj) {
		this.doj = doj;
	}

	public byte[] getEmpImage() {
		return empImage;
	}

	public void setEmpImage(byte[] empImage) {
		this.empImage = empImage;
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

	public String getSpouseName() {
		return this.spouseName;
	}

	public void setSpouseName(String spouseName) {
		this.spouseName = spouseName;
	}

	public String getMothersMaidenName() {
		return this.mothersMaidenName;
	}

	public void setMothersMaidenName(String mothersMaidenName) {
		this.mothersMaidenName = mothersMaidenName;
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

	public String getIdMarks() {
		return this.idMarks;
	}

	public void setIdMarks(String idMarks) {
		this.idMarks = idMarks;
	}

	

	public String getEmpRegNum() {
		return empRegNum;
	}

	public void setEmpRegNum(String empRegNum) {
		this.empRegNum = empRegNum;
	}

	public String getEmergencyContactPerson() {
		return this.emergencyContactPerson;
	}

	public void setEmergencyContactPerson(String emergencyContactPerson) {
		this.emergencyContactPerson = emergencyContactPerson;
	}

	public String getTempHsno() {
		return this.tempHsno;
	}

	public void setTempHsno(String tempHsno) {
		this.tempHsno = tempHsno;
	}

	public String getTempStreet() {
		return this.tempStreet;
	}

	public void setTempStreet(String tempStreet) {
		this.tempStreet = tempStreet;
	}

	public String getTempCity() {
		return this.tempCity;
	}

	public void setTempCity(String tempCity) {
		this.tempCity = tempCity;
	}

	public Integer getTempPincode() {
		return this.tempPincode;
	}

	public void setTempPincode(Integer tempPincode) {
		this.tempPincode = tempPincode;
	}

	public String getPerHsno() {
		return this.perHsno;
	}

	public void setPerHsno(String perHsno) {
		this.perHsno = perHsno;
	}

	public String getPerStreet() {
		return this.perStreet;
	}

	public void setPerStreet(String perStreet) {
		this.perStreet = perStreet;
	}

	public String getPerCity() {
		return this.perCity;
	}

	public void setPerCity(String perCity) {
		this.perCity = perCity;
	}

	public String getPerPincode() {
		return this.perPincode;
	}

	public void setPerPincode(String perPincode) {
		this.perPincode = perPincode;
	}

	public String getGrade() {
		return this.grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public String getDesigation() {
		return this.desigation;
	}

	public void setDesigation(String desigation) {
		this.desigation = desigation;
	}

	public String getBaseLocation() {
		return this.baseLocation;
	}

	public void setBaseLocation(String baseLocation) {
		this.baseLocation = baseLocation;
	}

	public String getCurrentLocation() {
		return this.currentLocation;
	}

	public void setCurrentLocation(String currentLocation) {
		this.currentLocation = currentLocation;
	}

	public String getNextToKinname() {
		return this.nextToKinname;
	}

	public void setNextToKinname(String nextToKinname) {
		this.nextToKinname = nextToKinname;
	}

	public String getNextKinel() {
		return this.nextKinel;
	}

	public void setNextKinel(String nextKinel) {
		this.nextKinel = nextKinel;
	}

	public String getRelHsno() {
		return this.relHsno;
	}

	public void setRelHsno(String relHsno) {
		this.relHsno = relHsno;
	}

	public String getRelCity() {
		return this.relCity;
	}

	public void setRelCity(String relCity) {
		this.relCity = relCity;
	}

	public String getRelPincode() {
		return this.relPincode;
	}

	public void setRelPincode(String relPincode) {
		this.relPincode = relPincode;
	}

	

	public String getRelPhone() {
		return relPhone;
	}
	public void setRelPhone(String relPhone) {
		this.relPhone = relPhone;
	}
	public String getRmanager() {
		return this.rmanager;
	}

	public void setRmanager(String rmanager) {
		this.rmanager = rmanager;
	}

	public Integer getFax() {
		return this.fax;
	}

	public void setFax(Integer fax) {
		this.fax = fax;
	}

	public String getQualification() {
		return this.qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public String getYearexp() {
		return this.yearexp;
	}

	public void setYearexp(String yearexp) {
		this.yearexp = yearexp;
	}

	public String getModeOfEmployeement() {
		return this.modeOfEmployeement;
	}

	public void setModeOfEmployeement(String modeOfEmployeement) {
		this.modeOfEmployeement = modeOfEmployeement;
	}

	public String getShiftTimings() {
		return this.shiftTimings;
	}

	public void setShiftTimings(String shiftTimings) {
		this.shiftTimings = shiftTimings;
	}

	public String getPanNumber() {
		return this.panNumber;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public Date getDateOfLeaving() {
		return this.dateOfLeaving;
	}

	public void setDateOfLeaving(Date dateOfLeaving) {
		this.dateOfLeaving = dateOfLeaving;
	}

	public String getUnit() {
		return this.unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}

	public String getDoc() {
		return this.doc;
	}

	public void setDoc(String doc) {
		this.doc = doc;
	}

	public String getModeOfPayment() {
		return this.modeOfPayment;
	}

	public void setModeOfPayment(String modeOfPayment) {
		this.modeOfPayment = modeOfPayment;
	}

	public String getEmployementStatus() {
		return this.employementStatus;
	}

	public void setEmployementStatus(String employementStatus) {
		this.employementStatus = employementStatus;
	}

	public Date getTransferDate() {
		return this.transferDate;
	}

	public void setTransferDate(Date transferDate) {
		this.transferDate = transferDate;
	}

	public String getDesignationAfterTransfer() {
		return this.designationAfterTransfer;
	}

	public void setDesignationAfterTransfer(String designationAfterTransfer) {
		this.designationAfterTransfer = designationAfterTransfer;
	}

	public Date getPromationDate() {
		return this.promationDate;
	}

	public void setPromationDate(Date promationDate) {
		this.promationDate = promationDate;
	}

	public String getDesignationAfterPromotion() {
		return this.designationAfterPromotion;
	}

	public void setDesignationAfterPromotion(String designationAfterPromotion) {
		this.designationAfterPromotion = designationAfterPromotion;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getNoOfChilds() {
		return this.noOfChilds;
	}

	public void setNoOfChilds(String noOfChilds) {
		this.noOfChilds = noOfChilds;
	}

	public Integer getBankKey() {
		return this.bankKey;
	}

	public void setBankKey(Integer bankKey) {
		this.bankKey = bankKey;
	}

	public String getEpfNo() {
		return this.epfNo;
	}

	public void setEpfNo(String epfNo) {
		this.epfNo = epfNo;
	}

	public Date getPfEligibilityDate() {
		return this.pfEligibilityDate;
	}

	public void setPfEligibilityDate(Date pfEligibilityDate) {
		this.pfEligibilityDate = pfEligibilityDate;
	}

	public String getPersonFundApplicationSchema() {
		return this.personFundApplicationSchema;
	}

	public void setPersonFundApplicationSchema(
			String personFundApplicationSchema) {
		this.personFundApplicationSchema = personFundApplicationSchema;
	}

	public String getEsicNo() {
		return this.esicNo;
	}

	public void setEsicNo(String esicNo) {
		this.esicNo = esicNo;
	}

	public Date getEsicAdmissionDate() {
		return this.esicAdmissionDate;
	}

	public void setEsicAdmissionDate(Date esicAdmissionDate) {
		this.esicAdmissionDate = esicAdmissionDate;
	}

	public String getHealthInsNo() {
		return this.healthInsNo;
	}

	public void setHealthInsNo(String healthInsNo) {
		this.healthInsNo = healthInsNo;
	}

	public String getNominee() {
		return this.nominee;
	}

	public void setNominee(String nominee) {
		this.nominee = nominee;
	}

	public Set getUserProfilesTbls() {
		return this.userProfilesTbls;
	}

	public void setUserProfilesTbls(Set userProfilesTbls) {
		this.userProfilesTbls = userProfilesTbls;
	}

	public Set getMasterDepartmentTbls() {
		return this.masterDepartmentTbls;
	}

	public void setMasterDepartmentTbls(Set masterDepartmentTbls) {
		this.masterDepartmentTbls = masterDepartmentTbls;
	}

	public Set getPatientDetailsTbls() {
		return this.patientDetailsTbls;
	}

	public void setPatientDetailsTbls(Set patientDetailsTbls) {
		this.patientDetailsTbls = patientDetailsTbls;
	}

	public byte[] getDigitalSignature() {
		return digitalSignature;
	}

	public void setDigitalSignature(byte[] digitalSignature) {
		this.digitalSignature = digitalSignature;
	}

	public String getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(String roomNumber) {
		this.roomNumber = roomNumber;
	}

	public String getTokenPrefix() {
		return tokenPrefix;
	}

	public void setTokenPrefix(String tokenPrefix) {
		this.tokenPrefix = tokenPrefix;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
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

	public Date getUpdatedTime() {
		return updatedTime;
	}

	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}
	
	

	public String getEmergencyNo() {
		return emergencyNo;
	}
	public void setEmergencyNo(String emergencyNo) {
		this.emergencyNo = emergencyNo;
	}
	/**
	 * @return the isGPReferal
	 */
	public Integer getIsGPReferal() {
		return isGPReferal;
	}

	/**
	 * @param isGPReferal the isGPReferal to set
	 */
	public void setIsGPReferal(Integer isGPReferal) {
		this.isGPReferal = isGPReferal;
	}
	public EmployeeProfDetailsTbl getEmployeeProfDetailsTbl() {
		return employeeProfDetailsTbl;
	}
	public void setEmployeeProfDetailsTbl(EmployeeProfDetailsTbl employeeProfDetailsTbl) {
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
	}
	public MasterMedicalDisciplineTbl getMasterMedicalDisciplineTbl() {
		return masterMedicalDisciplineTbl;
	}
	public void setMasterMedicalDisciplineTbl(final MasterMedicalDisciplineTbl masterMedicalDisciplineTbl) {
		this.masterMedicalDisciplineTbl = masterMedicalDisciplineTbl;
	}
}