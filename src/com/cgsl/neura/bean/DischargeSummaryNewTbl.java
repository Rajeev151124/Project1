package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * @author bimalkumar.s
 *
 */

public class DischargeSummaryNewTbl extends ActionForm implements java.io.Serializable {
	private DischSummServListTbl   dischSummServListTbl;
	private DischSumNewMedicaTbl	 dischSumNewMedicaTbl;
	
	private String newDischargeSummaryId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EmpDetailsTbl empDetailsTbl;
	private Date dischargeSumDate;
	private Date generatedTime;
	private String generatedBy;
	private String updatedBy;
	private Date updateDate;
	private String finalDignosisDesc;
	private String icdDesc;
	private String chiefComplaintDesc;
	private String pastHistoryDesc;
	private String hisAllergyDesc;
	private String tempBasedDesc;
	private String procDesc;
	private String operativeNoteDesc;
	private String physicaladmin;
	private String inHospCourse;
	private String refDoctors;
	private String transfusion;
	private String conditionDisc;
	private String dietSpecified;
	private String review;
	private String dischargeDesc;
	private String damaDischarge;
	private String conditionTransfer;
	private String foodDrugInteraction;
	private String vitalsOnAdmission;
	private String timeDateCriticalSituation;
	private String declaredToBeCritical;
	private String furMngtAftDeclCritical;
	private String terminalResuscitation;
	private String caseSummary;
	private String causeOfDeathCertificate;
	private String dischargeType;
	private Byte digitalFlag;
	
	public Byte getDigitalFlag() {
		return digitalFlag;
	}
	public void setDigitalFlag(Byte digitalFlag) {
		this.digitalFlag = digitalFlag;
	}
	public String getDischargeType() {
		return dischargeType;
	}
	public void setDischargeType(String dischargeType) {
		this.dischargeType = dischargeType;
	}
	public String getNewDischargeSummaryId() {
		return newDischargeSummaryId;
	}
	public void setNewDischargeSummaryId(String newDischargeSummaryId) {
		this.newDischargeSummaryId = newDischargeSummaryId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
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
	public Date getUpdateDate() {
		return updateDate;
	}
	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}
	public String getFinalDignosisDesc() {
		return finalDignosisDesc;
	}
	public void setFinalDignosisDesc(String finalDignosisDesc) {
		this.finalDignosisDesc = finalDignosisDesc;
	}
	public String getIcdDesc() {
		return icdDesc;
	}
	public void setIcdDesc(String icdDesc) {
		this.icdDesc = icdDesc;
	}
	public String getChiefComplaintDesc() {
		return chiefComplaintDesc;
	}
	public void setChiefComplaintDesc(String chiefComplaintDesc) {
		this.chiefComplaintDesc = chiefComplaintDesc;
	}
	public String getPastHistoryDesc() {
		return pastHistoryDesc;
	}
	public void setPastHistoryDesc(String pastHistoryDesc) {
		this.pastHistoryDesc = pastHistoryDesc;
	}
	public String getHisAllergyDesc() {
		return hisAllergyDesc;
	}
	public void setHisAllergyDesc(String hisAllergyDesc) {
		this.hisAllergyDesc = hisAllergyDesc;
	}
	public String getTempBasedDesc() {
		return tempBasedDesc;
	}
	public void setTempBasedDesc(String tempBasedDesc) {
		this.tempBasedDesc = tempBasedDesc;
	}
	public String getProcDesc() {
		return procDesc;
	}
	public void setProcDesc(String procDesc) {
		this.procDesc = procDesc;
	}
	public String getOperativeNoteDesc() {
		return operativeNoteDesc;
	}
	public void setOperativeNoteDesc(String operativeNoteDesc) {
		this.operativeNoteDesc = operativeNoteDesc;
	}
	public String getPhysicaladmin() {
		return physicaladmin;
	}
	public void setPhysicaladmin(String physicaladmin) {
		this.physicaladmin = physicaladmin;
	}
	public String getInHospCourse() {
		return inHospCourse;
	}
	public void setInHospCourse(String inHospCourse) {
		this.inHospCourse = inHospCourse;
	}
	public String getRefDoctors() {
		return refDoctors;
	}
	public void setRefDoctors(String refDoctors) {
		this.refDoctors = refDoctors;
	}
	public String getTransfusion() {
		return transfusion;
	}
	public void setTransfusion(String transfusion) {
		this.transfusion = transfusion;
	}
	public String getConditionDisc() {
		return conditionDisc;
	}
	public void setConditionDisc(String conditionDisc) {
		this.conditionDisc = conditionDisc;
	}
	public String getDietSpecified() {
		return dietSpecified;
	}
	public void setDietSpecified(String dietSpecified) {
		this.dietSpecified = dietSpecified;
	}
	public String getReview() {
		return review;
	}
	public void setReview(String review) {
		this.review = review;
	}
	public String getDischargeDesc() {
		return dischargeDesc;
	}
	public void setDischargeDesc(String dischargeDesc) {
		this.dischargeDesc = dischargeDesc;
	}
	public String getDamaDischarge() {
		return damaDischarge;
	}
	public void setDamaDischarge(String damaDischarge) {
		this.damaDischarge = damaDischarge;
	}
	public String getConditionTransfer() {
		return conditionTransfer;
	}
	public void setConditionTransfer(String conditionTransfer) {
		this.conditionTransfer = conditionTransfer;
	}
	public String getFoodDrugInteraction() {
		return foodDrugInteraction;
	}
	public void setFoodDrugInteraction(String foodDrugInteraction) {
		this.foodDrugInteraction = foodDrugInteraction;
	}
	public String getVitalsOnAdmission() {
		return vitalsOnAdmission;
	}
	public void setVitalsOnAdmission(String vitalsOnAdmission) {
		this.vitalsOnAdmission = vitalsOnAdmission;
	}
	public String getTimeDateCriticalSituation() {
		return timeDateCriticalSituation;
	}
	public void setTimeDateCriticalSituation(String timeDateCriticalSituation) {
		this.timeDateCriticalSituation = timeDateCriticalSituation;
	}
	public String getDeclaredToBeCritical() {
		return declaredToBeCritical;
	}
	public void setDeclaredToBeCritical(String declaredToBeCritical) {
		this.declaredToBeCritical = declaredToBeCritical;
	}
	public String getFurMngtAftDeclCritical() {
		return furMngtAftDeclCritical;
	}
	public void setFurMngtAftDeclCritical(String furMngtAftDeclCritical) {
		this.furMngtAftDeclCritical = furMngtAftDeclCritical;
	}
	public String getTerminalResuscitation() {
		return terminalResuscitation;
	}
	public void setTerminalResuscitation(String terminalResuscitation) {
		this.terminalResuscitation = terminalResuscitation;
	}
	public String getCaseSummary() {
		return caseSummary;
	}
	public void setCaseSummary(String caseSummary) {
		this.caseSummary = caseSummary;
	}
	public String getCauseOfDeathCertificate() {
		return causeOfDeathCertificate;
	}
	public void setCauseOfDeathCertificate(String causeOfDeathCertificate) {
		this.causeOfDeathCertificate = causeOfDeathCertificate;
	}
	public Date getDischargeSumDate() {
		return dischargeSumDate;
	}
	public void setDischargeSumDate(Date dischargeSumDate) {
		this.dischargeSumDate = dischargeSumDate;
	}
	public DischSummServListTbl getDischSummServListTbl() {
		return dischSummServListTbl;
	}
	public void setDischSummServListTbl(DischSummServListTbl dischSummServListTbl) {
		this.dischSummServListTbl = dischSummServListTbl;
	}
	public DischSumNewMedicaTbl getDischSumNewMedicaTbl() {
		return dischSumNewMedicaTbl;
	}
	public void setDischSumNewMedicaTbl(DischSumNewMedicaTbl dischSumNewMedicaTbl) {
		this.dischSumNewMedicaTbl = dischSumNewMedicaTbl;
	}
	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}
	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

}
