package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MsServicePackRateTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsServicePackRateTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer servicePackRateId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private String servicePackageAlias;
	//private MasterRateTbl masterRateTbl;
	private EmpDetailsTbl empDetailsTbl;
	private MasterRateTypeTbl masterRateTypeTbl;
	private MasterWardOccupancyTypeTbl masterWardOccupancyTypeTbl;
	private MasterClinicTypeTbl masterClinicTypeTbl;
	//private MasterTpaCorporateTbl masterTpaCorporateTbl;
	private MasterCategoryTbl masterCategoryTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
	private Double charge;
	//private Double drFees;
	private Long points;
	private String timeSlot;
	private Date validFrom;
	private Date validTo;
	private String serviceCode;
	//Below columns for Bed components
	private Double roomCharges;
	private Double nursingCare;//changed the name as HOSPITALITY CHARGES for OMEGA
	private Double medicalSupportFacility;//changed the name as MEDICAL UTILITY CHARGES for OMEGA
	private Double addnlNursingCare;
	private Double addnlMedicalSupportFacility;
	private Double luxuryTaxPercentage;
	//Extra variable for amount calculated on luxury tax
	private Double luxuryTaxAmount;
	// Property accessors

	private MasterMedicalDisciplineTbl medicalDisciplineId;

	public Integer getServicePackRateId() {
		return this.servicePackRateId;
	}

	public void setServicePackRateId(Integer servicePackRateId) {
		this.servicePackRateId = servicePackRateId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
	
	public String getServicePackageAlias() {
		return servicePackageAlias;
	}

	public void setServicePackageAlias(String servicePackageAlias) {
		this.servicePackageAlias = servicePackageAlias;
	}
	
	/*public MasterRateTbl getMasterRateTbl() {
		return this.masterRateTbl;
	}

	public void setMasterRateTbl(MasterRateTbl masterRateTbl) {
		this.masterRateTbl = masterRateTbl;
	}
*/
	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return this.masterRateTypeTbl;
	}

	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
	}

	public MasterWardOccupancyTypeTbl getMasterWardOccupancyTypeTbl() {
		return this.masterWardOccupancyTypeTbl;
	}

	public void setMasterWardOccupancyTypeTbl(
			MasterWardOccupancyTypeTbl masterWardOccupancyTypeTbl) {
		this.masterWardOccupancyTypeTbl = masterWardOccupancyTypeTbl;
	}

	public MasterClinicTypeTbl getMasterClinicTypeTbl() {
		return this.masterClinicTypeTbl;
	}

	public void setMasterClinicTypeTbl(MasterClinicTypeTbl masterClinicTypeTbl) {
		this.masterClinicTypeTbl = masterClinicTypeTbl;
	}

	/*public MasterTpaCorporateTbl getMasterTpaCorporateTbl() {
		return this.masterTpaCorporateTbl;
	}

	public void setMasterTpaCorporateTbl(
			MasterTpaCorporateTbl masterTpaCorporateTbl) {
		this.masterTpaCorporateTbl = masterTpaCorporateTbl;
	}*/

	public MasterCategoryTbl getMasterCategoryTbl() {
		return this.masterCategoryTbl;
	}

	public void setMasterCategoryTbl(MasterCategoryTbl masterCategoryTbl) {
		this.masterCategoryTbl = masterCategoryTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}

	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}
	
	public Double getCharge() {
		return this.charge;
	}

	public void setCharge(Double charge) {
		this.charge = charge;
	}

	/*public Double getDrFees() {
		return this.drFees;
	}

	public void setDrFees(Double drFees) {
		this.drFees = drFees;
	}
*/
	public Long getPoints() {
		return this.points;
	}

	public void setPoints(Long points) {
		this.points = points;
	}

	public String getTimeSlot() {
		return this.timeSlot;
	}

	public void setTimeSlot(String timeSlot) {
		this.timeSlot = timeSlot;
	}

	public Date getValidFrom() {
		return this.validFrom;
	}

	public void setValidFrom(Date validFrom) {
		this.validFrom = validFrom;
	}

	public Date getValidTo() {
		return this.validTo;
	}

	public void setValidTo(Date validTo) {
		this.validTo = validTo;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public Double getRoomCharges() {
		return roomCharges;
	}

	public void setRoomCharges(Double roomCharges) {
		this.roomCharges = roomCharges;
	}

	public Double getNursingCare() {
		return nursingCare;
	}

	public void setNursingCare(Double nursingCare) {
		this.nursingCare = nursingCare;
	}

	public Double getMedicalSupportFacility() {
		return medicalSupportFacility;
	}

	public void setMedicalSupportFacility(Double medicalSupportFacility) {
		this.medicalSupportFacility = medicalSupportFacility;
	}

	public Double getAddnlNursingCare() {
		return addnlNursingCare;
	}

	public void setAddnlNursingCare(Double addnlNursingCare) {
		this.addnlNursingCare = addnlNursingCare;
	}

	public Double getAddnlMedicalSupportFacility() {
		return addnlMedicalSupportFacility;
	}

	public void setAddnlMedicalSupportFacility(Double addnlMedicalSupportFacility) {
		this.addnlMedicalSupportFacility = addnlMedicalSupportFacility;
	}

	public Double getLuxuryTaxPercentage() {
		return luxuryTaxPercentage;
	}

	public void setLuxuryTaxPercentage(Double luxuryTaxPercentage) {
		this.luxuryTaxPercentage = luxuryTaxPercentage;
	}

	public Double getLuxuryTaxAmount() {
		return luxuryTaxAmount;
	}

	public void setLuxuryTaxAmount(Double luxuryTaxAmount) {
		this.luxuryTaxAmount = luxuryTaxAmount;
	}

	public MasterMedicalDisciplineTbl getMedicalDisciplineId() {
		return medicalDisciplineId;
	}

	public void setMedicalDisciplineId(MasterMedicalDisciplineTbl medicalDisciplineId) {
		this.medicalDisciplineId = medicalDisciplineId;
	}
	
}