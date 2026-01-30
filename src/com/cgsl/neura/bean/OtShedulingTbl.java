package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * OtShedulingTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OtShedulingTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String otShedulingId;
	private MasterDepartmentTbl masterDepartmentTbl;
	private OtRequestDetailsTbl otRequestDetailsTbl;
	private EmpDetailsTbl empDetailsTblBySurgeonId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EmpDetailsTbl empDetailsTblByAnesthetisticId;
	private EmpDetailsTbl empDetailsTblByNurseId;
	private PatientDetailsTbl patientDetailsTbl;
	private MsMatServiceHeaderSpTbl	msMatServiceHeaderSpTbl;
	private EmpDetailsTbl empDetailsTblByTechnicianId;
	private MasterActivityAreaTbl masterActivityAreaTbl;
	private Date operationDate;
	private String startTime;
	private String endTime;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private String status;
	//added for ordering procedure from OT Nurse Worklist
	private EmpDetailsTbl empDetailsTblBySurgeonTwo;
	private EmpDetailsTbl empDetailsTblBySurgeonThree;
	private EmpDetailsTbl empDetailsTblBySurgeonFour;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMatSurgeonTwoId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMatSurgeonThreeId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMatSurgeonFourId;
	private Integer procedureCount;
	
	private Set otEquipmentDetailsTbls = new HashSet(0);
	//Used in OTBookingStatusDAO
	private String slotTime;
	//New Columns 
	private EmpDetailsTbl empDetailsTblByAdditionalSurgeonId2;
	private EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId2;
	
	private EmpDetailsTbl empDetailsTblByAdditionalSurgeonId3;
	private EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId3;
	private EmpDetailsTbl empDetailsTblByAdditionalSurgeonId4;
	private EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId4;
	private EmpDetailsTbl empDetailsTblByAdditionalSurgeonId5;
	private EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId5;
	private EmpDetailsTbl empDetailsTblByAdditionalSurgeonId6;
	private EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId6;
	
	
	public EmpDetailsTbl getEmpDetailsTblByAdditionalSurgeonId3() {
		return empDetailsTblByAdditionalSurgeonId3;
	}

	public void setEmpDetailsTblByAdditionalSurgeonId3(
			EmpDetailsTbl empDetailsTblByAdditionalSurgeonId3) {
		this.empDetailsTblByAdditionalSurgeonId3 = empDetailsTblByAdditionalSurgeonId3;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalAnesthetisticId3() {
		return empDetailsTblByAdditionalAnesthetisticId3;
	}

	public void setEmpDetailsTblByAdditionalAnesthetisticId3(
			EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId3) {
		this.empDetailsTblByAdditionalAnesthetisticId3 = empDetailsTblByAdditionalAnesthetisticId3;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalSurgeonId4() {
		return empDetailsTblByAdditionalSurgeonId4;
	}

	public void setEmpDetailsTblByAdditionalSurgeonId4(
			EmpDetailsTbl empDetailsTblByAdditionalSurgeonId4) {
		this.empDetailsTblByAdditionalSurgeonId4 = empDetailsTblByAdditionalSurgeonId4;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalAnesthetisticId4() {
		return empDetailsTblByAdditionalAnesthetisticId4;
	}

	public void setEmpDetailsTblByAdditionalAnesthetisticId4(
			EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId4) {
		this.empDetailsTblByAdditionalAnesthetisticId4 = empDetailsTblByAdditionalAnesthetisticId4;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalSurgeonId5() {
		return empDetailsTblByAdditionalSurgeonId5;
	}

	public void setEmpDetailsTblByAdditionalSurgeonId5(
			EmpDetailsTbl empDetailsTblByAdditionalSurgeonId5) {
		this.empDetailsTblByAdditionalSurgeonId5 = empDetailsTblByAdditionalSurgeonId5;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalAnesthetisticId5() {
		return empDetailsTblByAdditionalAnesthetisticId5;
	}

	public void setEmpDetailsTblByAdditionalAnesthetisticId5(
			EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId5) {
		this.empDetailsTblByAdditionalAnesthetisticId5 = empDetailsTblByAdditionalAnesthetisticId5;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalSurgeonId6() {
		return empDetailsTblByAdditionalSurgeonId6;
	}

	public void setEmpDetailsTblByAdditionalSurgeonId6(
			EmpDetailsTbl empDetailsTblByAdditionalSurgeonId6) {
		this.empDetailsTblByAdditionalSurgeonId6 = empDetailsTblByAdditionalSurgeonId6;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalAnesthetisticId6() {
		return empDetailsTblByAdditionalAnesthetisticId6;
	}

	public void setEmpDetailsTblByAdditionalAnesthetisticId6(
			EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId6) {
		this.empDetailsTblByAdditionalAnesthetisticId6 = empDetailsTblByAdditionalAnesthetisticId6;
	}
	// Property accessors

	public String getOtShedulingId() {
		return this.otShedulingId;
	}

	public void setOtShedulingId(String otShedulingId) {
		this.otShedulingId = otShedulingId;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public OtRequestDetailsTbl getOtRequestDetailsTbl() {
		return this.otRequestDetailsTbl;
	}

	public void setOtRequestDetailsTbl(OtRequestDetailsTbl otRequestDetailsTbl) {
		this.otRequestDetailsTbl = otRequestDetailsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblBySurgeonId() {
		return this.empDetailsTblBySurgeonId;
	}

	public void setEmpDetailsTblBySurgeonId(
			EmpDetailsTbl empDetailsTblBySurgeonId) {
		this.empDetailsTblBySurgeonId = empDetailsTblBySurgeonId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByAnesthetisticId() {
		return this.empDetailsTblByAnesthetisticId;
	}

	public void setEmpDetailsTblByAnesthetisticId(
			EmpDetailsTbl empDetailsTblByAnesthetisticId) {
		this.empDetailsTblByAnesthetisticId = empDetailsTblByAnesthetisticId;
	}

	public EmpDetailsTbl getEmpDetailsTblByNurseId() {
		return this.empDetailsTblByNurseId;
	}

	public void setEmpDetailsTblByNurseId(EmpDetailsTbl empDetailsTblByNurseId) {
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByTechnicianId() {
		return this.empDetailsTblByTechnicianId;
	}

	public void setEmpDetailsTblByTechnicianId(
			EmpDetailsTbl empDetailsTblByTechnicianId) {
		this.empDetailsTblByTechnicianId = empDetailsTblByTechnicianId;
	}

	public MasterActivityAreaTbl getMasterActivityAreaTbl() {
		return this.masterActivityAreaTbl;
	}

	public void setMasterActivityAreaTbl(
			MasterActivityAreaTbl masterActivityAreaTbl) {
		this.masterActivityAreaTbl = masterActivityAreaTbl;
	}

	public Date getOperationDate() {
		return this.operationDate;
	}

	public void setOperationDate(Date operationDate) {
		this.operationDate = operationDate;
	}

	public String getStartTime() {
		return this.startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getEndTime() {
		return this.endTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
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

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Set getOtEquipmentDetailsTbls() {
		return this.otEquipmentDetailsTbls;
	}

	public void setOtEquipmentDetailsTbls(Set otEquipmentDetailsTbls) {
		this.otEquipmentDetailsTbls = otEquipmentDetailsTbls;
	}

	public String getSlotTime() {
		return slotTime;
	}

	public void setSlotTime(String slotTime) {
		this.slotTime = slotTime;
	}

	public EmpDetailsTbl getEmpDetailsTblBySurgeonTwo() {
		return empDetailsTblBySurgeonTwo;
	}

	public void setEmpDetailsTblBySurgeonTwo(EmpDetailsTbl empDetailsTblBySurgeonTwo) {
		this.empDetailsTblBySurgeonTwo = empDetailsTblBySurgeonTwo;
	}

	public EmpDetailsTbl getEmpDetailsTblBySurgeonThree() {
		return empDetailsTblBySurgeonThree;
	}

	public void setEmpDetailsTblBySurgeonThree(
			EmpDetailsTbl empDetailsTblBySurgeonThree) {
		this.empDetailsTblBySurgeonThree = empDetailsTblBySurgeonThree;
	}

	public EmpDetailsTbl getEmpDetailsTblBySurgeonFour() {
		return empDetailsTblBySurgeonFour;
	}

	public void setEmpDetailsTblBySurgeonFour(
			EmpDetailsTbl empDetailsTblBySurgeonFour) {
		this.empDetailsTblBySurgeonFour = empDetailsTblBySurgeonFour;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMatSurgeonTwoId() {
		return msMatServiceHeaderSpTblByMatSurgeonTwoId;
	}

	public void setMsMatServiceHeaderSpTblByMatSurgeonTwoId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMatSurgeonTwoId) {
		this.msMatServiceHeaderSpTblByMatSurgeonTwoId = msMatServiceHeaderSpTblByMatSurgeonTwoId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMatSurgeonThreeId() {
		return msMatServiceHeaderSpTblByMatSurgeonThreeId;
	}

	public void setMsMatServiceHeaderSpTblByMatSurgeonThreeId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMatSurgeonThreeId) {
		this.msMatServiceHeaderSpTblByMatSurgeonThreeId = msMatServiceHeaderSpTblByMatSurgeonThreeId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByMatSurgeonFourId() {
		return msMatServiceHeaderSpTblByMatSurgeonFourId;
	}

	public void setMsMatServiceHeaderSpTblByMatSurgeonFourId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByMatSurgeonFourId) {
		this.msMatServiceHeaderSpTblByMatSurgeonFourId = msMatServiceHeaderSpTblByMatSurgeonFourId;
	}

	public Integer getProcedureCount() {
		return procedureCount;
	}

	public void setProcedureCount(Integer procedureCount) {
		this.procedureCount = procedureCount;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalSurgeonId2() {
		return empDetailsTblByAdditionalSurgeonId2;
	}

	public void setEmpDetailsTblByAdditionalSurgeonId2(
			EmpDetailsTbl empDetailsTblByAdditionalSurgeonId2) {
		this.empDetailsTblByAdditionalSurgeonId2 = empDetailsTblByAdditionalSurgeonId2;
	}

	public EmpDetailsTbl getEmpDetailsTblByAdditionalAnesthetisticId2() {
		return empDetailsTblByAdditionalAnesthetisticId2;
	}

	public void setEmpDetailsTblByAdditionalAnesthetisticId2(
			EmpDetailsTbl empDetailsTblByAdditionalAnesthetisticId2) {
		this.empDetailsTblByAdditionalAnesthetisticId2 = empDetailsTblByAdditionalAnesthetisticId2;
	}

}