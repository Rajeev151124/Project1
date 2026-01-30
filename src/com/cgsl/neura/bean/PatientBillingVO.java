package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;
public class PatientBillingVO extends ActionForm{
			 private double servicePriceTotal;
			 private double amountPaidTotal;
			 private double minAmtTotal;
			 private double dueAmtTotal;				
			 private long serviceRender;
			 private String patientId="";
			 private String episodeId="";
			 private String billNo="";
			 private String invoiceNo="";
			 private String patientName="";
			 private String age="";
			 private String dateofBirth="";
			 private String gender="";
			 private String consultingDr="";
			 private String refDoctor="";
			 private String refHospital="";
			 private String payer="";
			 private String plan="";			
			 private String serviceGroup="";
			 private String department="";
			 private String serName="";
			 private double serprice;
			 private double minAmt;
			 private double amtPaid;
			 private double TotalamtPaid;
			 private double amtDue;
			 private long serviceid;
			 private long serviceGroupid;
			 private String departmentID="";
			 private String firstName="";
			 private String middleName="";
			 private String lastName="";
			 private double amount;
			 private double totalDiscount;
			 private long payerplanID;
			 private String houseno="";
			 private String street="";
			 private String city="";
			 private String address="";
			 private boolean markforDelete=false;
			 private String reasonfordelete="";
			 private int quantity;
			 private String episodeType="";			 
			 private String discountID="";
			 private String refAmt = "";
			 private String status = "";
			 /**
			 * @return
			 */
			public String getAddress() {
				return address;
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
			public double getAmountPaidTotal() {
				return amountPaidTotal;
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
			
			public double getDueAmtTotal() {
				return dueAmtTotal;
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
			public boolean isMarkforDelete() {
				return markforDelete;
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
			public double getMinAmtTotal() {
				return minAmtTotal;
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
			public long getPayerplanID() {
				return payerplanID;
			}

			/**
			 * @return
			 */
			public String getPlan() {
				return plan;
			}

			/**
			 * @return
			 */
			public String getReasonfordelete() {
				return reasonfordelete;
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
			
			
			public double getServicePriceTotal() {
				return servicePriceTotal;
			}

			/**
			 * @return
			 */
			public long getServiceRender() {
				return serviceRender;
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
			public void setAmountPaidTotal(double d) {
				amountPaidTotal = d;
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
			
			public void setDueAmtTotal(double d) {
				dueAmtTotal = d;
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
			 * @param b
			 */
			public void setMarkforDelete(boolean b) {
				markforDelete = b;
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
			 * @param d
			 */
			public void setMinAmtTotal(double d) {
				minAmtTotal = d;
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
			 * @param l
			 */
			public void setPayerplanID(long l) {
				payerplanID = l;
			}

			/**
			 * @param string
			 */
			public void setPlan(String string) {
				plan = string;
			}

			/**
			 * @param string
			 */
			public void setReasonfordelete(String string) {
				reasonfordelete = string;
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
			 * @param i
			 */
			
			
			public void setServicePriceTotal(double d) {
				servicePriceTotal = d;
			}

			/**
			 * @param l
			 */
			public void setServiceRender(long l) {
				serviceRender = l;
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
			public String getSerName() {
				return serName;
			}

			/**
			 * @param string
			 */
			public void setSerName(String string) {
				serName = string;
			}

			/**
			 * @return
			 */
			public int getQuantity() {
				return quantity;
			}

			/**
			 * @param i
			 */
			public void setQuantity(int i) {
				quantity = i;
			}

			/**
			 * @return
			 */
			public double getTotalamtPaid() {
				return TotalamtPaid;
			}

			/**
			 * @param d
			 */
			public void setTotalamtPaid(double d) {
				TotalamtPaid = d;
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
			public String getEpisodeType() {
				return episodeType;
			}

			/**
			 * @param string
			 */
			public void setEpisodeType(String string) {
				episodeType = string;
			}

			/**
			 * @return
			 */
			public String getDepartmentID() {
				return departmentID;
			}

			/**
			 * @return
			 */
			public long getServiceGroupid() {
				return serviceGroupid;
			}

			/**
			 * @return
			 */
			public long getServiceid() {
				return serviceid;
			}

			/**
			 * @param string
			 */
			public void setDepartmentID(String string) {
				departmentID = string;
			}

			/**
			 * @param l
			 */
			public void setServiceGroupid(long l) {
				serviceGroupid = l;
			}

			/**
			 * @param l
			 */
			public void setServiceid(long l) {
				serviceid = l;
			}

			/**
			 * @return
			 */
			public String getBillNo() {
				return billNo;
			}

			/**
			 * @param string
			 */
			public void setBillNo(String string) {
				billNo = string;
			}

			/**
			 * @return
			 */
			public String getDiscountID() {
				return discountID;
			}

			/**
			 * @return
			 */
			public double getTotalDiscount() {
				return totalDiscount;
			}

			/**
			 * @param string
			 */
			public void setDiscountID(String string) {
				discountID = string;
			}

			/**
			 * @param d
			 */
			public void setTotalDiscount(double d) {
				totalDiscount = d;
			}

			/**
			 * @return
			 */
			public String getRefAmt() {
				return refAmt;
			}

			/**
			 * @param string
			 */
			public void setRefAmt(String string) {
				refAmt = string;
			}

			public String getInvoiceNo() {
				return invoiceNo;
			}

			public void setInvoiceNo(String invoiceNo) {
				this.invoiceNo = invoiceNo;
			}

			public String getStatus() {
				return status;
			}

			public void setStatus(String status) {
				this.status = status;
			}

}