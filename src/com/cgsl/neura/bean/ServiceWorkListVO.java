package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class ServiceWorkListVO extends ActionForm {
	
	private static final long serialVersionUID = -4936578741000537239L;
	private String patientId="";
	private String episodeId="";
	private String bedName="";
	private String serviceGroup="";
	private String department="";
	private String location="";
	private String wardNo="";
	private String episodeType="";
	private String nurseId="";
	private String consultation="";
	private String serviceId="";
	private String dietPlan="";
	private String nurseActivity;
	private String fromDate="";
	private String toDate="";
	private String date="";
	private String unitOfMeasure;
	private String interval;
	private String noOfTimes;
	private String serviceRenderedId="";
	private String serviceStatus;
	private int quantity=0;;
	private int confirmedQuantity=0;
	private double servicePrice=0;
	private double minAmount=0;
	private double amountPaid=0;
    private double authorizationAmount=0;
    private String description="";
    private double creditLimit=0;
	private double totalRefundAmount=0;
	private double serviceRefundAmount=0;
	private double totalDiscountAmount=0;
	private double serviceDiscountAmount=0;
	private double balance=0;
	private double totalPaidAmount=0;
	private long serviceDiscountId;
	private int multipleDiscount;
	private int multipleRefund;
	private String stockType="";
	private Byte stockable; 
	private String serviceAvail="";
	private String careDesc="";
	private double totalAmount;
	private int usedQuantity=0;
	private String sourceDepartment="";
	private String sourceLocation="";
	private String sourceRoomType="";
	private String sourceBed="";
	private String sourceWard="";
	private String changeDoctor="";	
	private String patientName="";
	private String gender="";
	
	private String nursingStation="";
	private String floor="";
	private String room="";
	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getBedName() {
		return bedName;
	}

	/**
	 * @return
	 */
	public int getConfirmedQuantity() {
		return confirmedQuantity;
	}

	/**
	 * @return
	 */
	public String getConsultation() {
		return consultation;
	}

	/**
	 * @return
	 */
	public String getDate() {
		return date;
	}

	/**
	 * @return
	 */
	public String getDepartment() {
		return department;
	}

	/**
	 * @return
	 */
	public String getDietPlan() {
		return dietPlan;
	}

	/**
	 * @return
	 */
	public String getEpisodeId() {
		return episodeId;
	}

	/**
	 * @return
	 */
	public String getEpisodeType() {
		return episodeType;
	}

	/**
	 * @return
	 */
	public String getFromDate() {
		return fromDate;
	}

	/**
	 * @return
	 */
	public String getInterval() {
		return interval;
	}

	/**
	 * @return
	 */
	public String getLocation() {
		return location;
	}

	/**
	 * @return
	 */
	public String getNoOfTimes() {
		return noOfTimes;
	}

	/**
	 * @return
	 */
	public String getNurseActivity() {
		return nurseActivity;
	}

	/**
	 * @return
	 */
	public String getNurseId() {
		return nurseId;
	}

	/**
	 * @return
	 */
	public String getPatientId() {
		return patientId;
	}

	/**
	 * @return
	 */
	public int getQuantity() {
		return quantity;
	}

	/**
	 * @return
	 */
	public String getServiceGroup() {
		return serviceGroup;
	}

	/**
	 * @return
	 */
	public String getServiceId() {
		return serviceId;
	}

	/**
	 * @return
	 */
	public String getServiceRenderedId() {
		return serviceRenderedId;
	}

	/**
	 * @return
	 */
	public String getServiceStatus() {
		return serviceStatus;
	}

	/**
	 * @return
	 */
	public String getToDate() {
		return toDate;
	}

	/**
	 * @return
	 */
	public String getUnitOfMeasure() {
		return unitOfMeasure;
	}

	/**
	 * @return
	 */
	public String getWardNo() {
		return wardNo;
	}

	/**
	 * @param string
	 */
	public void setBedName(String string) {
		bedName = string;
	}

	/**
	 * @param i
	 */
	public void setConfirmedQuantity(int i) {
		confirmedQuantity = i;
	}

	/**
	 * @param string
	 */
	public void setConsultation(String string) {
		consultation = string;
	}

	/**
	 * @param string
	 */
	public void setDate(String string) {
		date = string;
	}

	/**
	 * @param string
	 */
	public void setDepartment(String string) {
		department = string;
	}

	/**
	 * @param string
	 */
	public void setDietPlan(String string) {
		dietPlan = string;
	}

	/**
	 * @param string
	 */
	public void setEpisodeId(String string) {
		episodeId = string;
	}

	/**
	 * @param string
	 */
	public void setEpisodeType(String string) {
		episodeType = string;
	}

	/**
	 * @param string
	 */
	public void setFromDate(String string) {
		fromDate = string;
	}

	/**
	 * @param string
	 */
	public void setInterval(String string) {
		interval = string;
	}

	/**
	 * @param string
	 */
	public void setLocation(String string) {
		location = string;
	}

	/**
	 * @param string
	 */
	public void setNoOfTimes(String string) {
		noOfTimes = string;
	}

	/**
	 * @param string
	 */
	public void setNurseActivity(String string) {
		nurseActivity = string;
	}

	/**
	 * @param string
	 */
	public void setNurseId(String string) {
		nurseId = string;
	}

	/**
	 * @param string
	 */
	public void setPatientId(String string) {
		patientId = string;
	}

	/**
	 * @param i
	 */
	public void setQuantity(int i) {
		quantity = i;
	}

	/**
	 * @param string
	 */
	public void setServiceGroup(String string) {
		serviceGroup = string;
	}

	/**
	 * @param string
	 */
	public void setServiceId(String string) {
		serviceId = string;
	}

	/**
	 * @param string
	 */
	public void setServiceRenderedId(String string) {
		serviceRenderedId = string;
	}

	/**
	 * @param string
	 */
	public void setServiceStatus(String string) {
		serviceStatus = string;
	}

	/**
	 * @param string
	 */
	public void setToDate(String string) {
		toDate = string;
	}

	/**
	 * @param string
	 */
	public void setUnitOfMeasure(String string) {
		unitOfMeasure = string;
	}

	/**
	 * @param string
	 */
	public void setWardNo(String string) {
		wardNo = string;
	}

	/**
	 * @return
	 */
	public double getAmountPaid() {
		return amountPaid;
	}

	/**
	 * @return
	 */
	public double getMinAmount() {
		return minAmount;
	}

	/**
	 * @return
	 */
	public double getServicePrice() {
		return servicePrice;
	}

	/**
	 * @param d
	 */
	public void setAmountPaid(double d) {
		amountPaid = d;
	}

	/**
	 * @param d
	 */
	public void setMinAmount(double d) {
		minAmount = d;
	}

	/**
	 * @param d
	 */
	public void setServicePrice(double d) {
		servicePrice = d;
	}

	/**
	 * @return
	 */
	public double getAuthorizationAmount() {
		return authorizationAmount;
	}

	/**
	 * @param d
	 */
	public void setAuthorizationAmount(double d) {
		authorizationAmount = d;
	}

	/**
	 * @return
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param string
	 */
	public void setDescription(String string) {
		description = string;
	}

	/**
	 * @return
	 */
	public double getCreditLimit() {
		return creditLimit;
	}

	/**
	 * @param d
	 */
	public void setCreditLimit(double d) {
		creditLimit = d;
	}

	/**
	 * @return
	 */
	public double getBalance() {
		return balance;
	}

	/**
	 * @return
	 */
	public int getMultipleDiscount() {
		return multipleDiscount;
	}

	/**
	 * @return
	 */
	public int getMultipleRefund() {
		return multipleRefund;
	}

	/**
	 * @return
	 */
	public double getServiceDiscountAmount() {
		return serviceDiscountAmount;
	}

	/**
	 * @return
	 */
	public long getServiceDiscountId() {
		return serviceDiscountId;
	}

	/**
	 * @return
	 */
	public double getServiceRefundAmount() {
		return serviceRefundAmount;
	}

	/**
	 * @return
	 */
	public double getTotalDiscountAmount() {
		return totalDiscountAmount;
	}

	/**
	 * @return
	 */
	public double getTotalPaidAmount() {
		return totalPaidAmount;
	}

	/**
	 * @return
	 */
	public double getTotalRefundAmount() {
		return totalRefundAmount;
	}

	/**
	 * @param d
	 */
	public void setBalance(double d) {
		balance = d;
	}

	/**
	 * @param i
	 */
	public void setMultipleDiscount(int i) {
		multipleDiscount = i;
	}

	/**
	 * @param i
	 */
	public void setMultipleRefund(int i) {
		multipleRefund = i;
	}

	/**
	 * @param d
	 */
	public void setServiceDiscountAmount(double d) {
		serviceDiscountAmount = d;
	}

	/**
	 * @param l
	 */
	public void setServiceDiscountId(long l) {
		serviceDiscountId = l;
	}

	/**
	 * @param d
	 */
	public void setServiceRefundAmount(double d) {
		serviceRefundAmount = d;
	}

	/**
	 * @param d
	 */
	public void setTotalDiscountAmount(double d) {
		totalDiscountAmount = d;
	}

	/**
	 * @param d
	 */
	public void setTotalPaidAmount(double d) {
		totalPaidAmount = d;
	}

	/**
	 * @param d
	 */
	public void setTotalRefundAmount(double d) {
		totalRefundAmount = d;
	}

	/**
	 * @return
	 */
	public String getStockType() {
		return stockType;
	}

	/**
	 * @param string
	 */
	public void setStockType(String string) {
		stockType = string;
	}

	/**
	 * @return
	 */
	public String getServiceAvail() {
		return serviceAvail;
	}

	/**
	 * @param string
	 */
	public void setServiceAvail(String string) {
		serviceAvail = string;
	}

	/**
	 * @return
	 */
	public String getCareDesc() {
		return careDesc;
	}

	/**
	 * @param string
	 */
	public void setCareDesc(String string) {
		careDesc = string;
	}

	/**
	 * @return
	 */
	public double getTotalAmount() {
		return totalAmount;
	}

	/**
	 * @param d
	 */
	public void setTotalAmount(double d) {
		totalAmount = d;
	}



	/**
	 * @return
	 */
	public int getUsedQuantity() {
		return usedQuantity;
	}

	/**
	 * @param i
	 */
	public void setUsedQuantity(int i) {
		usedQuantity = i;
	}

	/**
	 * @return
	 */
	public String getSourceBed() {
		return sourceBed;
	}

	/**
	 * @return
	 */
	public String getSourceDepartment() {
		return sourceDepartment;
	}

	/**
	 * @return
	 */
	public String getSourceLocation() {
		return sourceLocation;
	}

	/**
	 * @return
	 */
	public String getSourceRoomType() {
		return sourceRoomType;
	}

	/**
	 * @return
	 */
	public String getSourceWard() {
		return sourceWard;
	}

	/**
	 * @param string
	 */
	public void setSourceBed(String string) {
		sourceBed = string;
	}

	/**
	 * @param string
	 */
	public void setSourceDepartment(String string) {
		sourceDepartment = string;
	}

	/**
	 * @param string
	 */
	public void setSourceLocation(String string) {
		sourceLocation = string;
	}

	/**
	 * @param string
	 */
	public void setSourceRoomType(String string) {
		sourceRoomType = string;
	}

	/**
	 * @param string
	 */
	public void setSourceWard(String string) {
		sourceWard = string;
	}

	/**
	 * @return
	 */
	public String getChangeDoctor() {
		return changeDoctor;
	}

	/**
	 * @param string
	 */
	public void setChangeDoctor(String string) {
		changeDoctor = string;
	}

	public Byte getStockable() {
		return stockable;
	}

	public void setStockable(Byte stockable) {
		this.stockable = stockable;
	}

	public String getNursingStation() {
		return nursingStation;
	}

	public void setNursingStation(String nursingStation) {
		this.nursingStation = nursingStation;
	}

	public String getFloor() {
		return floor;
	}

	public void setFloor(String floor) {
		this.floor = floor;
	}

	public String getRoom() {
		return room;
	}

	public void setRoom(String room) {
		this.room = room;
	}
	
}
