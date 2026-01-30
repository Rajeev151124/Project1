
package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.ArrayList;

public class DoctorWiseDailyRevenueVO implements Serializable{
	private String doctorName="";
	private String doctorId="";
	private String speciality="";
	private String specialityCode="";
	private String patientId="";
	private String patName="";
	private String billNo="";
	private String billDate="";
	private Double billAmnt;
	private Double discAmnt;
	private Double cancAmnt;
	private Double netAmnt;
	private String episodeId="";
	private String discAuthby;
	private String remarks;
	private ArrayList receiptIdList;
	private Integer	receiptCount;
	private Double authAmt;
	private String episodeType;
	
	
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}
	public String getSpeciality() {
		return speciality;
	}
	public void setSpeciality(String speciality) {
		this.speciality = speciality;
	}
	public String getSpecialityCode() {
		return specialityCode;
	}
	public void setSpecialityCode(String specialityCode) {
		this.specialityCode = specialityCode;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getPatName() {
		return patName;
	}
	public void setPatName(String patName) {
		this.patName = patName;
	}
	public String getBillNo() {
		return billNo;
	}
	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}
	public String getBillDate() {
		return billDate;
	}
	public void setBillDate(String billDate) {
		this.billDate = billDate;
	}
	public Double getBillAmnt() {
		return billAmnt;
	}
	public void setBillAmnt(Double billAmnt) {
		this.billAmnt = billAmnt;
	}
	public Double getDiscAmnt() {
		return discAmnt;
	}
	public void setDiscAmnt(Double discAmnt) {
		this.discAmnt = discAmnt;
	}
	public Double getCancAmnt() {
		return cancAmnt;
	}
	public void setCancAmnt(Double cancAmnt) {
		this.cancAmnt = cancAmnt;
	}
	public Double getNetAmnt() {
		return netAmnt;
	}
	public void setNetAmnt(Double netAmnt) {
		this.netAmnt = netAmnt;
	}
	public String getEpisodeId() {
		return episodeId;
	}
	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	public String getDiscAuthby() {
		return discAuthby;
	}
	public void setDiscAuthby(String discAuthby) {
		this.discAuthby = discAuthby;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public Integer getReceiptCount() {
		return receiptCount;
	}
	public void setReceiptCount(Integer receiptCount) {
		this.receiptCount = receiptCount;
	}
	public Double getAuthAmt() {
		return authAmt;
	}
	public void setAuthAmt(Double authAmt) {
		this.authAmt = authAmt;
	}
	public ArrayList getReceiptIdList() {
		return receiptIdList;
	}
	public void setReceiptIdList(ArrayList receiptIdList) {
		this.receiptIdList = receiptIdList;
	}
	public String getEpisodeType() {
		return episodeType;
	}
	public void setEpisodeType(String episodeType) {
		this.episodeType = episodeType;
	}
	
}
