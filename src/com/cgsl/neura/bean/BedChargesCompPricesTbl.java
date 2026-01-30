package com.cgsl.neura.bean;

/**
 * BedChargesCompPricesTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class BedChargesCompPricesTbl implements java.io.Serializable {

	// Fields

	private Integer bedChargesCompPricesId;
	private MsServicePackRateTbl msServicePackRateTbl;
	private Double totalPrice;
	private Double roomCharges;
	private Double nursingCare;
	private Double medicalSupportFacility;
	private Double addnlNursingCare;
	private Double addnlMedicalSupportFacility;

	
	// Property accessors

	public Integer getBedChargesCompPricesId() {
		return this.bedChargesCompPricesId;
	}

	public void setBedChargesCompPricesId(Integer bedChargesCompPricesId) {
		this.bedChargesCompPricesId = bedChargesCompPricesId;
	}

	public MsServicePackRateTbl getMsServicePackRateTbl() {
		return this.msServicePackRateTbl;
	}

	public void setMsServicePackRateTbl(
			MsServicePackRateTbl msServicePackRateTbl) {
		this.msServicePackRateTbl = msServicePackRateTbl;
	}

	public Double getTotalPrice() {
		return this.totalPrice;
	}

	public void setTotalPrice(Double totalPrice) {
		this.totalPrice = totalPrice;
	}

	public Double getRoomCharges() {
		return this.roomCharges;
	}

	public void setRoomCharges(Double roomCharges) {
		this.roomCharges = roomCharges;
	}

	public Double getNursingCare() {
		return this.nursingCare;
	}

	public void setNursingCare(Double nursingCare) {
		this.nursingCare = nursingCare;
	}

	public Double getMedicalSupportFacility() {
		return this.medicalSupportFacility;
	}

	public void setMedicalSupportFacility(Double medicalSupportFacility) {
		this.medicalSupportFacility = medicalSupportFacility;
	}

	public Double getAddnlNursingCare() {
		return this.addnlNursingCare;
	}

	public void setAddnlNursingCare(Double addnlNursingCare) {
		this.addnlNursingCare = addnlNursingCare;
	}

	public Double getAddnlMedicalSupportFacility() {
		return this.addnlMedicalSupportFacility;
	}

	public void setAddnlMedicalSupportFacility(Double addnlMedicalSupportFacility) {
		this.addnlMedicalSupportFacility = addnlMedicalSupportFacility;
	}

}