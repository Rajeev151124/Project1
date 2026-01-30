package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * UserProfilesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class UserProfilesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer userId;
	private EmpDetailsTbl empDetailsTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterStoreTbl masterStoreTbl;
	private MasterThemeTbl masterThemeTbl;
	private MasterSecurityQuestionTbl masterSecurityQuestionTbl;
	private MasterFileLocationTbl masterFileLocationTbl;
	private String biometricId;
	private String userName;
	private String intialPassword;
	private String repeatPassword;
	private String status;
	private Date generatedDate;
	private String generatedBy;
	private Date updatedDate;
	private String updatedBy;
	private Integer invalidAttempts;
	private Byte assignFlag;
	private String answer;
	private Byte expiry;
	private String otpLoginId;
	private Date otpLoginTime;
	private Set auditHeaderAssignmentTbls = new HashSet(0);
	private Set userProfileRolesTbls = new HashSet(0);
	private Set passwordHistoryTblsForUserId = new HashSet(0);
	private Set auditHeaderConfigTbls = new HashSet(0);
	private Set auditDetailConfigTbls = new HashSet(0);
	private Set passwordHistoryTblsForUpdatedBy = new HashSet(0);
	private String hrEmpId;
	// Constructors

	/** default constructor */
	public UserProfilesTbl() {
	}

	/** minimal constructor */
	public UserProfilesTbl(MasterThemeTbl masterThemeTbl,
			MasterSecurityQuestionTbl masterSecurityQuestionTbl,
			String userName, String updatedBy, String answer, Byte expiry) {
		this.masterThemeTbl = masterThemeTbl;
		this.masterSecurityQuestionTbl = masterSecurityQuestionTbl;
		this.userName = userName;
		this.updatedBy = updatedBy;
		this.answer = answer;
		this.expiry = expiry;
	}

	/** full constructor */
	public UserProfilesTbl(EmpDetailsTbl empDetailsTbl,
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl, MasterStoreTbl masterStoreTbl,
			MasterThemeTbl masterThemeTbl,
			MasterSecurityQuestionTbl masterSecurityQuestionTbl,
			String biometricId, String userName, String intialPassword,
			String repeatPassword, String status, Date generatedDate,
			String generatedBy, Date updatedDate, String updatedBy,
			Integer invalidAttempts, Byte assignFlag, String answer,
			Byte expiry, Set auditHeaderAssignmentTbls,
			Set userProfileRolesTbls, Set passwordHistoryTblsForUserId,
			Set auditHeaderConfigTbls, Set auditDetailConfigTbls,
			Set passwordHistoryTblsForUpdatedBy) {
		this.empDetailsTbl = empDetailsTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
		this.masterStoreTbl = masterStoreTbl;
		this.masterThemeTbl = masterThemeTbl;
		this.masterSecurityQuestionTbl = masterSecurityQuestionTbl;
		this.biometricId = biometricId;
		this.userName = userName;
		this.intialPassword = intialPassword;
		this.repeatPassword = repeatPassword;
		this.status = status;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.updatedDate = updatedDate;
		this.updatedBy = updatedBy;
		this.invalidAttempts = invalidAttempts;
		this.assignFlag = assignFlag;
		this.answer = answer;
		this.expiry = expiry;
		this.auditHeaderAssignmentTbls = auditHeaderAssignmentTbls;
		this.userProfileRolesTbls = userProfileRolesTbls;
		this.passwordHistoryTblsForUserId = passwordHistoryTblsForUserId;
		this.auditHeaderConfigTbls = auditHeaderConfigTbls;
		this.auditDetailConfigTbls = auditDetailConfigTbls;
		this.passwordHistoryTblsForUpdatedBy = passwordHistoryTblsForUpdatedBy;
	}

	// Property accessors

	public Integer getUserId() {
		return this.userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	public MasterThemeTbl getMasterThemeTbl() {
		return this.masterThemeTbl;
	}

	public void setMasterThemeTbl(MasterThemeTbl masterThemeTbl) {
		this.masterThemeTbl = masterThemeTbl;
	}

	public MasterSecurityQuestionTbl getMasterSecurityQuestionTbl() {
		return this.masterSecurityQuestionTbl;
	}

	public void setMasterSecurityQuestionTbl(
			MasterSecurityQuestionTbl masterSecurityQuestionTbl) {
		this.masterSecurityQuestionTbl = masterSecurityQuestionTbl;
	}

	public String getBiometricId() {
		return this.biometricId;
	}

	public void setBiometricId(String biometricId) {
		this.biometricId = biometricId;
	}

	public String getUserName() {
		return this.userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getIntialPassword() {
		return this.intialPassword;
	}

	public void setIntialPassword(String intialPassword) {
		this.intialPassword = intialPassword;
	}

	public String getRepeatPassword() {
		return this.repeatPassword;
	}

	public void setRepeatPassword(String repeatPassword) {
		this.repeatPassword = repeatPassword;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Integer getInvalidAttempts() {
		return this.invalidAttempts;
	}

	public void setInvalidAttempts(Integer invalidAttempts) {
		this.invalidAttempts = invalidAttempts;
	}

	public Byte getAssignFlag() {
		return this.assignFlag;
	}

	public void setAssignFlag(Byte assignFlag) {
		this.assignFlag = assignFlag;
	}

	public String getAnswer() {
		return this.answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}

	public Byte getExpiry() {
		return this.expiry;
	}

	public void setExpiry(Byte expiry) {
		this.expiry = expiry;
	}

	public Set getAuditHeaderAssignmentTbls() {
		return this.auditHeaderAssignmentTbls;
	}

	public void setAuditHeaderAssignmentTbls(Set auditHeaderAssignmentTbls) {
		this.auditHeaderAssignmentTbls = auditHeaderAssignmentTbls;
	}

	public Set getUserProfileRolesTbls() {
		return this.userProfileRolesTbls;
	}

	public void setUserProfileRolesTbls(Set userProfileRolesTbls) {
		this.userProfileRolesTbls = userProfileRolesTbls;
	}

	public Set getPasswordHistoryTblsForUserId() {
		return this.passwordHistoryTblsForUserId;
	}

	public void setPasswordHistoryTblsForUserId(Set passwordHistoryTblsForUserId) {
		this.passwordHistoryTblsForUserId = passwordHistoryTblsForUserId;
	}

	public Set getAuditHeaderConfigTbls() {
		return this.auditHeaderConfigTbls;
	}

	public void setAuditHeaderConfigTbls(Set auditHeaderConfigTbls) {
		this.auditHeaderConfigTbls = auditHeaderConfigTbls;
	}

	public Set getAuditDetailConfigTbls() {
		return this.auditDetailConfigTbls;
	}

	public void setAuditDetailConfigTbls(Set auditDetailConfigTbls) {
		this.auditDetailConfigTbls = auditDetailConfigTbls;
	}

	public Set getPasswordHistoryTblsForUpdatedBy() {
		return this.passwordHistoryTblsForUpdatedBy;
	}

	public void setPasswordHistoryTblsForUpdatedBy(
			Set passwordHistoryTblsForUpdatedBy) {
		this.passwordHistoryTblsForUpdatedBy = passwordHistoryTblsForUpdatedBy;
	}

	public String getOtpLoginId() {
		return otpLoginId;
	}

	public void setOtpLoginId(String otpLoginId) {
		this.otpLoginId = otpLoginId;
	}

	public Date getOtpLoginTime() {
		return otpLoginTime;
	}

	public void setOtpLoginTime(Date otpLoginTime) {
		this.otpLoginTime = otpLoginTime;
	}
	public MasterFileLocationTbl getMasterFileLocationTbl() {
		return masterFileLocationTbl;
	}

	public void setMasterFileLocationTbl(MasterFileLocationTbl masterFileLocationTbl) {
		this.masterFileLocationTbl = masterFileLocationTbl;
	}

	public String getHrEmpId() {
		return hrEmpId;
	}

	public void setHrEmpId(String hrEmpId) {
		this.hrEmpId = hrEmpId;
	}

}