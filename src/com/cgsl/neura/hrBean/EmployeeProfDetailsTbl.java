package com.cgsl.neura.hrBean;

import java.util.Date;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

import com.cgsl.neura.bean.MasterTitleTbl;

/**
 * EmployeeProfDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class EmployeeProfDetailsTbl extends ActionForm implements java.io.Serializable{

	// Fields

	private String  employeeId;
	private MasterHrDepartmentTbl masterHrDepartmentTbl;
	private MasterDesignationTbl masterDesignationTbl;
	private MasterHrTitleTbl masterHrTitleTbl;
	private MasterHrEmpTypeTbl masterHrEmpTypeTbl;
	private MasterPositionTbl masterPositionTbl;
	private MasterHrEmpStatusTbl masterHrEmpStatusTbl;
	private MasterHrCompanyTbl masterHrCompanyTbl;
	private EmployeeActionTypeTbl employeeActionTypeTbl;
	private EmployeeProfDetailsTbl employeeProfDetailsTblByRM;
	//private String reportManager;
	private String photoImagePath;
	private byte[] photoIdCard;
	private Date startDate;
	private Date endDate;
	private String pfNo;
	private String esiNo;
	private String firstName;
	private String panNo;
	private String lastName;
	private String middleName;
	private Long bankAc;
	private String bankBranch;
	private String ifscCode;
	private Date dateOfJoining;
	private Date dateOfConfirmation;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	private String mailId;
	private FormFile file;
	private Date dor;
	private String rm; 		// report manager
	private Date incrementDt ;   // date of Increment
	private String uan;    // UAN no 
	
	
	
	public String getRm() {
		return rm;
	}

	public void setRm(String rm) {
		this.rm = rm;
	}

	public Date getDor() {
		return dor;
	}

	

	public EmployeeProfDetailsTbl getEmployeeProfDetailsTblByRM() {
		return employeeProfDetailsTblByRM;
	}

	public void setEmployeeProfDetailsTblByRM(
			EmployeeProfDetailsTbl employeeProfDetailsTblByRM) {
		this.employeeProfDetailsTblByRM = employeeProfDetailsTblByRM;
	}

	public void setDor(Date dor) {
		this.dor = dor;
	}

	public MasterHrCompanyTbl getMasterHrCompanyTbl() {
		return masterHrCompanyTbl;
	}

	public void setMasterHrCompanyTbl(MasterHrCompanyTbl masterHrCompanyTbl) {
		this.masterHrCompanyTbl = masterHrCompanyTbl;
	}

	public FormFile getFile() {
		return file;
	}

	public void setFile(FormFile file) {
		this.file = file;
	}
	public String getMailId() {
		return mailId;
	}
	public void setMailId(String mailId) {
		this.mailId = mailId;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	// Constructors

	/** default constructor */
	public EmployeeProfDetailsTbl() {
	}
	

	// Property accessors
	public MasterHrTitleTbl getMasterHrTitleTbl() {
		return masterHrTitleTbl;
	}
	public void setMasterHrTitleTbl(MasterHrTitleTbl masterHrTitleTbl) {
		this.masterHrTitleTbl = masterHrTitleTbl;
	}
	public String getMiddleName() {
		return middleName;
	}
	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}
	public String getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	public EmployeeActionTypeTbl getEmployeeActionTypeTbl() {
		return employeeActionTypeTbl;
	}
	public void setEmployeeActionTypeTbl(EmployeeActionTypeTbl employeeActionTypeTbl) {
		this.employeeActionTypeTbl = employeeActionTypeTbl;
	}
	public MasterHrDepartmentTbl getMasterHrDepartmentTbl() {
		return this.masterHrDepartmentTbl;
	}

	public void setMasterHrDepartmentTbl(
			MasterHrDepartmentTbl masterHrDepartmentTbl) {
		this.masterHrDepartmentTbl = masterHrDepartmentTbl;
	}

	public MasterDesignationTbl getMasterDesignationTbl() {
		return this.masterDesignationTbl;
	}

	public void setMasterDesignationTbl(
			MasterDesignationTbl masterDesignationTbl) {
		this.masterDesignationTbl = masterDesignationTbl;
	}

	public MasterHrEmpTypeTbl getMasterHrEmpTypeTbl() {
		return this.masterHrEmpTypeTbl;
	}

	public void setMasterHrEmpTypeTbl(MasterHrEmpTypeTbl masterHrEmpTypeTbl) {
		this.masterHrEmpTypeTbl = masterHrEmpTypeTbl;
	}

	public MasterPositionTbl getMasterPositionTbl() {
		return this.masterPositionTbl;
	}

	public void setMasterPositionTbl(MasterPositionTbl masterPositionTbl) {
		this.masterPositionTbl = masterPositionTbl;
	}

	public MasterHrEmpStatusTbl getMasterHrEmpStatusTbl() {
		return this.masterHrEmpStatusTbl;
	}

	public void setMasterHrEmpStatusTbl(
			MasterHrEmpStatusTbl masterHrEmpStatusTbl) {
		this.masterHrEmpStatusTbl = masterHrEmpStatusTbl;
	}

	public Date getStartDate() {
		return this.startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return this.endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getPfNo() {
		return this.pfNo;
	}

	public void setPfNo(String pfNo) {
		this.pfNo = pfNo;
	}

	public String getEsiNo() {
		return this.esiNo;
	}

	public void setEsiNo(String esiNo) {
		this.esiNo = esiNo;
	}

	public String getFirstName() {
		return this.firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getPanNo() {
		return this.panNo;
	}

	public void setPanNo(String panNo) {
		this.panNo = panNo;
	}

	public String getLastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Long getBankAc() {
		return this.bankAc;
	}

	public void setBankAc(Long bankAc) {
		this.bankAc = bankAc;
	}
	public String getBankBranch() {
		return this.bankBranch;
	}

	public void setBankBranch(String bankBranch) {
		this.bankBranch = bankBranch;
	}

	public String getIfscCode() {
		return this.ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public Date getDateOfJoining() {
		return this.dateOfJoining;
	}

	public void setDateOfJoining(Date dateOfJoining) {
		this.dateOfJoining = dateOfJoining;
	}

	public Date getDateOfConfirmation() {
		return this.dateOfConfirmation;
	}

	public void setDateOfConfirmation(Date dateOfConfirmation) {
		this.dateOfConfirmation = dateOfConfirmation;
	}
	
	public byte[] getPhotoIdCard() {
		return photoIdCard;
	}

	public void setPhotoIdCard(byte[] photoIdCard) {
		this.photoIdCard = photoIdCard;
	}
	
	public String getPhotoImagePath() {
		return this.photoImagePath;
	}

	public void setPhotoImagePath(String photoImagePath) {
		this.photoImagePath = photoImagePath;
	}

	public String getUan() {
		return uan;
	}

	public void setUan(String uan) {
		this.uan = uan;
	}

	public Date getIncrementDt() {
		return incrementDt;
	}

	public void setIncrementDt(Date incrementDt) {
		this.incrementDt = incrementDt;
	}
}