package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * MasterDepartmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterDepartmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer deptId;
	private EmpDetailsTbl empDetailsTbl;
	private String departmentCode;
	private String departmentDesc;
	private Byte isBedAvaliable;
	private String flag;
	private Set episodeServiceRenderedTbls = new HashSet(0);
	private Set masterDeptDocWardTbls = new HashSet(0);
	private Set departmentDivisionAssignmentTbls = new HashSet(0);
	private Set wardDeptAssignmentTbls = new HashSet(0);
	private Set masterMaterialServiceHeaderTbls = new HashSet(0);
	private Set empDetailsTblsForTranceferredDeptId = new HashSet(0);
	private Set rosterHeaderTbls = new HashSet(0);
	private Set masterLabTbls = new HashSet(0);
	private Set conditionRecordsServiceTbls = new HashSet(0);
	private Set empDetailsTblsForDeptId = new HashSet(0);
	private Set bedActivityAreaAssignmentTbls = new HashSet(0);
	private Set activityAreaWardAssignmentTbls = new HashSet(0);
	private Set dietPlanTbls = new HashSet(0);
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Date generatedTime;
	private Integer isClinicalFlag;
	private byte[] empImage;
	private FormFile file1;
	private String mobileNumber;
	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	
	public FormFile getFile1() {
		return file1;
	}
	public void setFile1(FormFile file1) {
		this.file1 = file1;
	}
	public byte[] getEmpImage() {
		return empImage;
	}
	public void setEmpImage(byte[] empImage) {
		this.empImage = empImage;
	}

	// Constructors

	/** default constructor */
	public MasterDepartmentTbl() {
	}

	/** minimal constructor */
	public MasterDepartmentTbl(Byte isBedAvaliable) {
		this.isBedAvaliable = isBedAvaliable;
	}

	/** full constructor */
	
	// Property accessors

	public Integer getDeptId() {
		return this.deptId;
	}

	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}

	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public String getDepartmentCode() {
		return this.departmentCode;
	}

	public void setDepartmentCode(String departmentCode) {
		this.departmentCode = departmentCode;
	}

	public String getDepartmentDesc() {
		return this.departmentDesc;
	}

	public void setDepartmentDesc(String departmentDesc) {
		this.departmentDesc = departmentDesc;
	}

	public Byte getIsBedAvaliable() {
		return this.isBedAvaliable;
	}

	public void setIsBedAvaliable(Byte isBedAvaliable) {
		this.isBedAvaliable = isBedAvaliable;
	}

	public String getFlag() {
		return this.flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public Set getEpisodeServiceRenderedTbls() {
		return this.episodeServiceRenderedTbls;
	}

	public void setEpisodeServiceRenderedTbls(Set episodeServiceRenderedTbls) {
		this.episodeServiceRenderedTbls = episodeServiceRenderedTbls;
	}

	public Set getMasterDeptDocWardTbls() {
		return this.masterDeptDocWardTbls;
	}

	public void setMasterDeptDocWardTbls(Set masterDeptDocWardTbls) {
		this.masterDeptDocWardTbls = masterDeptDocWardTbls;
	}

	public Set getDepartmentDivisionAssignmentTbls() {
		return this.departmentDivisionAssignmentTbls;
	}

	public void setDepartmentDivisionAssignmentTbls(
			Set departmentDivisionAssignmentTbls) {
		this.departmentDivisionAssignmentTbls = departmentDivisionAssignmentTbls;
	}

	public Set getWardDeptAssignmentTbls() {
		return this.wardDeptAssignmentTbls;
	}

	public void setWardDeptAssignmentTbls(Set wardDeptAssignmentTbls) {
		this.wardDeptAssignmentTbls = wardDeptAssignmentTbls;
	}

	public Set getMasterMaterialServiceHeaderTbls() {
		return this.masterMaterialServiceHeaderTbls;
	}

	public void setMasterMaterialServiceHeaderTbls(
			Set masterMaterialServiceHeaderTbls) {
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
	}

	public Set getEmpDetailsTblsForTranceferredDeptId() {
		return this.empDetailsTblsForTranceferredDeptId;
	}

	public void setEmpDetailsTblsForTranceferredDeptId(
			Set empDetailsTblsForTranceferredDeptId) {
		this.empDetailsTblsForTranceferredDeptId = empDetailsTblsForTranceferredDeptId;
	}

	public Set getRosterHeaderTbls() {
		return this.rosterHeaderTbls;
	}

	public void setRosterHeaderTbls(Set rosterHeaderTbls) {
		this.rosterHeaderTbls = rosterHeaderTbls;
	}

	public Set getMasterLabTbls() {
		return this.masterLabTbls;
	}

	public void setMasterLabTbls(Set masterLabTbls) {
		this.masterLabTbls = masterLabTbls;
	}

	public Set getConditionRecordsServiceTbls() {
		return this.conditionRecordsServiceTbls;
	}

	public void setConditionRecordsServiceTbls(Set conditionRecordsServiceTbls) {
		this.conditionRecordsServiceTbls = conditionRecordsServiceTbls;
	}

	public Set getEmpDetailsTblsForDeptId() {
		return this.empDetailsTblsForDeptId;
	}

	public void setEmpDetailsTblsForDeptId(Set empDetailsTblsForDeptId) {
		this.empDetailsTblsForDeptId = empDetailsTblsForDeptId;
	}

	public Set getBedActivityAreaAssignmentTbls() {
		return this.bedActivityAreaAssignmentTbls;
	}

	public void setBedActivityAreaAssignmentTbls(
			Set bedActivityAreaAssignmentTbls) {
		this.bedActivityAreaAssignmentTbls = bedActivityAreaAssignmentTbls;
	}

	public Set getActivityAreaWardAssignmentTbls() {
		return this.activityAreaWardAssignmentTbls;
	}

	public void setActivityAreaWardAssignmentTbls(
			Set activityAreaWardAssignmentTbls) {
		this.activityAreaWardAssignmentTbls = activityAreaWardAssignmentTbls;
	}

	public Set getDietPlanTbls() {
		return dietPlanTbls;
	}

	public void setDietPlanTbls(Set dietPlanTbls) {
		this.dietPlanTbls = dietPlanTbls;
	}

	public MasterMaterialGroupSpTbl getMasterMaterialGroupSpTbl() {
		return masterMaterialGroupSpTbl;
	}

	public void setMasterMaterialGroupSpTbl(
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl) {
		this.masterMaterialGroupSpTbl = masterMaterialGroupSpTbl;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}

	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Integer getIsClinicalFlag() {
		return isClinicalFlag;
	}

	public void setIsClinicalFlag(Integer isClinicalFlag) {
		this.isClinicalFlag = isClinicalFlag;
	}
	

}