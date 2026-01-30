package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class CashierWorkListVO extends ActionForm {
	private String patientID="";
	private String patName="";
	private String episodeID="";
	private String episodeType="";
	private String serviceGroup="";
	private String serviceGroupId="";
	private String department="";
	private String deptId="";
	private String serviceID="";
	private String serviceName="";
	private String serviceRenderId="";
	private double minAmount;
	private double dueAmount;
	private double amountPaid;
	private double servicePrice;
	private String firstName="";
	private String LastName="";
	private String middleName="";
	private String  date;
	private String  fromDate="";
	private String  toDate="";
	private double authorizationAmount=0;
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
	private String description;
	private double totalAmount;
	private String serviceAvail="";
	private int ConfirmedQty=0;
	
	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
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
	public String getEpisodeID() {
		return episodeID;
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
	public String getFirstName() {
		return firstName;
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
	public String getLastName() {
		return LastName;
	}

	public String getDeptId() {
		return deptId;
	}

	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}

	/**
	 * @return
	 */
	public String getMiddleName() {
		return middleName;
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

	public String getServiceGroupId() {
		return serviceGroupId;
	}

	public void setServiceGroupId(String serviceGroupId) {
		this.serviceGroupId = serviceGroupId;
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
	public String getServiceID() {
		return serviceID;
	}

	/**
	 * @return
	 */
	public double getServicePrice() {
		return servicePrice;
	}

	/**
	 * @return
	 */
	public String getToDate() {
		return toDate;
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
	public void setEpisodeID(String string) {
		episodeID = string;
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
	public void setFirstName(String string) {
		firstName = string;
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
	public void setLastName(String string) {
		LastName = string;
	}

	/**
	 * @param string
	 */
	public void setMiddleName(String string) {
		middleName = string;
	}

	/**
	 * @param d
	 */
	public void setMinAmount(double d) {
		minAmount = d;
	}

	/**
	 * @param i
	 */

	/**
	 * @param string
	 */
	public void setServiceGroup(String string) {
		serviceGroup = string;
	}

	/**
	 * @param string
	 */
	public void setServiceID(String string) {
		serviceID = string;
	}

	/**
	 * @param d
	 */
	public void setServicePrice(double d) {
		servicePrice = d;
	}

	/**
	 * @param string
	 */
	public void setToDate(String string) {
		toDate = string;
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
	public double getDueAmount() {
		return dueAmount;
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
	public void setDueAmount(double d) {
		dueAmount = d;
	}

	/**
	 * @return
	 */
	public String getServiceRenderId() {
		return serviceRenderId;
	}

	/**
	 * @param string
	 */
	public void setServiceRenderId(String string) {
		serviceRenderId = string;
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
	public double getServiceDiscountAmount() {
		return serviceDiscountAmount;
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
	public double getTotalRefundAmount() {
		return totalRefundAmount;
	}

	/**
	 * @param d
	 */
	public void setServiceDiscountAmount(double d) {
		serviceDiscountAmount = d;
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
	public void setTotalRefundAmount(double d) {
		totalRefundAmount = d;
	}

	/**
	 * @return
	 */
	public double getBalance() {
		return balance;
	}

	/**
	 * @param d
	 */
	public void setBalance(double d) {
		balance = d;
	}

	/**
	 * @return
	 */
	public double getTotalPaidAmount() {
		return totalPaidAmount;
	}

	/**
	 * @param d
	 */
	public void setTotalPaidAmount(double d) {
		totalPaidAmount = d;
	}

	/**
	 * @return
	 */
	public long getServiceDiscountId() {
		return serviceDiscountId;
	}

	/**
	 * @param l
	 */
	public void setServiceDiscountId(long l) {
		serviceDiscountId = l;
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
	public String getPatientID() {
		return patientID;
	}

	/**
	 * @param string
	 */
	public void setPatientID(String string) {
		patientID = string;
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
	public int getConfirmedQty() {
		return ConfirmedQty;
	}

	/**
	 * @param i
	 */
	public void setConfirmedQty(int i) {
		ConfirmedQty = i;
	}

	public String getPatName() {
		return patName;
	}

	public void setPatName(String patName) {
		this.patName = patName;
	}
	

}
