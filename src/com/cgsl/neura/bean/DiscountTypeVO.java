/*
 * Created on Sep 22, 2008
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
public class DiscountTypeVO extends ActionForm {
	private String patientId="";
	private String episodeId="";
	private String billNo="";	
	private String patientName="";
	private String address="";
	private String age="";
	private String gender="";
	private String refDoctor="";
	private String refHospital="";
	private String admnDate="";
	private String consultingDr="";
	private String payer="";
	private String Plan="";
	private int discType;
	private long payerpalnId;
	private long ServiceId;
	private String serviceName="";
	private double amount;
	private double pdisc;
	private String remarks="";
	private String authorizedby="";
	private String firstName="";
    private String middleName="";
    private String lastName="";
	private String houseno="";
	private String street="";
	private String city="";
	private String dateofBirth="";
	private String serviceGroup="";
	private String department="";
	private String serName="";
	private double serprice;
	private double minAmt;
	private double amtPaid;
	private double amtDue;
	private double discAmt=0;
	private long serviceGroupId;
	private String departmentId="";
	private long id;
	private long discId;
	private String allow="";
	private double dietbillAmount; 
	private int isMultiple; 
	private String discountID = "";
	private String discountOn = "";
	private String totalAmt = "";
	private String disOn = "";
	
	
	/**
	 * @return
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * @return
	 */
	public String getAdmnDate() {
		return admnDate;
	}

	/**
	 * @return
	 */
	public String getAge() {
		return age;
	}

	/**
	 * @return
	 */
	public double getAmount() {
		return amount;
	}

	/**
	 * @return
	 */
	public double getAmtDue() {
		return amtDue;
	}

	/**
	 * @return
	 */
	public double getAmtPaid() {
		return amtPaid;
	}

	/**
	 * @return
	 */
	public String getAuthorizedby() {
		return authorizedby;
	}

	/**
	 * @return
	 */
	
	public String getCity() {
		return city;
	}

	/**
	 * @return
	 */
	public String getConsultingDr() {
		return consultingDr;
	}

	/**
	 * @return
	 */
	public String getDateofBirth() {
		return dateofBirth;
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
	
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @return
	 */
	public String getGender() {
		return gender;
	}

	/**
	 * @return
	 */
	public String getHouseno() {
		return houseno;
	}

	/**
	 * @return
	 */
	public String getLastName() {
		return lastName;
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
	public double getMinAmt() {
		return minAmt;
	}

	/**
	 * @return
	 */
	
	public String getPatientName() {
		return patientName;
	}

	/**
	 * @return
	 */
	public String getPayer() {
		return payer;
	}

	/**
	 * @return
	 */
	public String getPlan() {
		return Plan;
	}

	/**
	 * @return
	 */
	public String getRefDoctor() {
		return refDoctor;
	}

	/**
	 * @return
	 */
	public String getRefHospital() {
		return refHospital;
	}

	/**
	 * @return
	 */
	public String getRemarks() {
		return remarks;
	}

	/**
	 * @return
	 */
	public String getSerName() {
		return serName;
	}

	/**
	 * @return
	 */
	public double getSerprice() {
		return serprice;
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
	public String getServiceName() {
		return serviceName;
	}

	/**
	 * @return
	 */
	
	public String getStreet() {
		return street;
	}

	/**
	 * @param string
	 */
	public void setAddress(String string) {
		address = string;
	}

	/**
	 * @param string
	 */
	public void setAdmnDate(String string) {
		admnDate = string;
	}

	/**
	 * @param string
	 */
	public void setAge(String string) {
		age = string;
	}

	/**
	 * @param d
	 */
	public void setAmount(double d) {
		amount = d;
	}

	/**
	 * @param d
	 */
	public void setAmtDue(double d) {
		amtDue = d;
	}

	/**
	 * @param d
	 */
	public void setAmtPaid(double d) {
		amtPaid = d;
	}

	/**
	 * @param string
	 */
	public void setAuthorizedby(String string) {
		authorizedby = string;
	}

	/**
	 * @param l
	 */
	
	public void setCity(String string) {
		city = string;
	}

	/**
	 * @param string
	 */
	public void setConsultingDr(String string) {
		consultingDr = string;
	}

	/**
	 * @param string
	 */
	public void setDateofBirth(String string) {
		dateofBirth = string;
	}

	/**
	 * @param string
	 */
	public void setDepartment(String string) {
		department = string;
	}

	/**
	 * @param l
	 */
	
	public void setFirstName(String string) {
		firstName = string;
	}

	/**
	 * @param string
	 */
	public void setGender(String string) {
		gender = string;
	}

	/**
	 * @param string
	 */
	public void setHouseno(String string) {
		houseno = string;
	}

	/**
	 * @param string
	 */
	public void setLastName(String string) {
		lastName = string;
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
	public void setMinAmt(double d) {
		minAmt = d;
	}

	/**
	 * @param l
	 */
	
	public void setPatientName(String string) {
		patientName = string;
	}

	/**
	 * @param string
	 */
	public void setPayer(String string) {
		payer = string;
	}

	/**
	 * @param string
	 */
	public void setPlan(String string) {
		Plan = string;
	}

	/**
	 * @param string
	 */
	public void setRefDoctor(String string) {
		refDoctor = string;
	}

	/**
	 * @param string
	 */
	public void setRefHospital(String string) {
		refHospital = string;
	}

	/**
	 * @param string
	 */
	public void setRemarks(String string) {
		remarks = string;
	}

	/**
	 * @param string
	 */
	public void setSerName(String string) {
		serName = string;
	}

	/**
	 * @param d
	 */
	public void setSerprice(double d) {
		serprice = d;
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
	public void setServiceName(String string) {
		serviceName = string;
	}

	/**
	 * @param l
	 */
	
	public void setStreet(String string) {
		street = string;
	}

	/**
	 * @return
	 */
	public long getServiceId() {
		return ServiceId;
	}

	/**
	 * @param l
	 */
	public void setServiceId(long l) {
		ServiceId = l;
	}

	/**
	 * @return
	 */
	public int getDiscType() {
		return discType;
	}

	/**
	 * @param i
	 */
	public void setDiscType(int i) {
		discType = i;
	}

	/**
	 * @return
	 */
	

	/**
	 * @return
	 */
	public long getDiscId() {
		return discId;
	}

	/**
	 * @param l
	 */
	public void setDiscId(long l) {
		discId = l;
	}

	/**
	 * @return
	 */
	public String getAllow() {
		return allow;
	}

	/**
	 * @param string
	 */
	public void setAllow(String string) {
		allow = string;
	}

	/**
	 * @return
	 */
	public long getId() {
		return id;
	}

	/**
	 * @param l
	 */
	public void setId(long l) {
		id = l;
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
	public String getPatientId() {
		return patientId;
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
	public void setPatientId(String string) {
		patientId = string;
	}

	/**
	 * @return
	 */
	public double getDiscAmt() {
		return discAmt;
	}

	/**
	 * @param d
	 */
	public void setDiscAmt(double d) {
		discAmt = d;
	}

	/**
	 * @return
	 */
	public double getPdisc() {
		return pdisc;
	}

	/**
	 * @param d
	 */
	public void setPdisc(double d) {
		pdisc = d;
	}

	/**
	 * @return
	 */
	public String getBillNo() {
		return billNo;
	}

	/**
	 * @return
	 */
	public String getDepartmentId() {
		return departmentId;
	}

	/**
	 * @return
	 */
	public long getPayerpalnId() {
		return payerpalnId;
	}

	/**
	 * @return
	 */
	public long getServiceGroupId() {
		return serviceGroupId;
	}

	/**
	 * @param string
	 */
	public void setBillNo(String string) {
		billNo = string;
	}

	/**
	 * @param string
	 */
	public void setDepartmentId(String string) {
		departmentId = string;
	}

	/**
	 * @param l
	 */
	public void setPayerpalnId(long l) {
		payerpalnId = l;
	}

	/**
	 * @param l
	 */
	public void setServiceGroupId(long l) {
		serviceGroupId = l;
	}

	/**
	 * @return
	 */
	public double getDietbillAmount() {
		return dietbillAmount;
	}

	/**
	 * @param d
	 */
	public void setDietbillAmount(double d) {
		dietbillAmount = d;
	}

	/**
	 * @return
	 */
	public int getIsMultiple() {
		return isMultiple;
	}

	/**
	 * @param i
	 */
	public void setIsMultiple(int i) {
		isMultiple = i;
	}

	/**
	 * @return
	 */
	public String getDiscountID() {
		return discountID;
	}

	/**
	 * @param string
	 */
	public void setDiscountID(String string) {
		discountID = string;
	}

	/**
	 * @return
	 */
	public String getDiscountOn() {
		return discountOn;
	}

	/**
	 * @return
	 */
	public String getTotalAmt() {
		return totalAmt;
	}

	/**
	 * @param string
	 */
	public void setDiscountOn(String string) {
		discountOn = string;
	}

	/**
	 * @param string
	 */
	public void setTotalAmt(String string) {
		totalAmt = string;
	}

	/**
	 * @return
	 */
	public String getDisOn() {
		return disOn;
	}

	/**
	 * @param string
	 */
	public void setDisOn(String string) {
		disOn = string;
	}

	}