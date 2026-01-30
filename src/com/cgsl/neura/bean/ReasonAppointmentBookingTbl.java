package com.cgsl.neura.bean;

/**
 * ReasonAppointmentBookingTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ReasonAppointmentBookingTbl implements java.io.Serializable {

	// Fields

	private Integer reasonAppointmentBookingId;
	private String raBookingDesc;

	// Property accessors

	public Integer getReasonAppointmentBookingId() {
		return this.reasonAppointmentBookingId;
	}

	public void setReasonAppointmentBookingId(Integer reasonAppointmentBookingId) {
		this.reasonAppointmentBookingId = reasonAppointmentBookingId;
	}

	public String getRaBookingDesc() {
		return this.raBookingDesc;
	}

	public void setRaBookingDesc(String raBookingDesc) {
		this.raBookingDesc = raBookingDesc;
	}

}