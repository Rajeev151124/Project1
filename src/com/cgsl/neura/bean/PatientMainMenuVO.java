package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;

public class PatientMainMenuVO extends ActionForm implements java.io.Serializable  {
		private String receiptNo="";
		private String receiptDate="";
		private long serviceRender;		
		private String patientId="";
		private String episodeId="";
		//private int serviceId=0;
		String serviceId="";
		private	String billno="";
		private String patientName="";
		private String age="";
		private String dateofBirth="";
		private String gender="";
		private String consultingDr="";
		private String refDoctor="";
		private String refHospital="";		
		private String payerName="";		
		private double serprice;		
		private double discAmount;		
		private String houseno="";
		private String street="";
		private String city="";
		private String payerplanid="";
		private String createdDate="";
		private String createdTime="";
		private double amtReceived;		
		private String serviceGroup="";
		private int serviceGroupId=0;	 
		private String departmentName="";
		private String serGroupId="";
	    private int quantity=0;
	    private int status=0;
	    private String episodeType="";		
		private String serName="";
		private String admitDate="";
		private String admitTime="";
		private String dischargeDate="";
		private String dischargeTime="";
		private String dischargeBy="";
		private double billAmount;	
		private double minAmt;	
		private double payer1;	
		private double payer2;	
		private double payer3;	
		private double amtPayable;	
		private double lessRefund;	
		private double balancePayable;	
		private double dietbillAmount;	
		private double dietminAmt;	
		private String discription="";
		private double payerContribution;	
		private double patientContribution;	
		private String genDate="";
		private String selfPayer="";
		private String selfPayerplanId="";
		private double selfPayerAmount;
		private String payerGroupName="";
		private String GroupName="";
		private String custmerId="";
		private double totalBillAmount;	
		private double totalminAmount;
		private String date="";
		private String groupID="";
		private String serviceEntityID="";
		private String locationID="";
		private String gLID="";
		private int patientCategoryID;
		private String transactionTypeID="";
		private String documentTypeID="";
		private int debitGlAccountID;
		private String debitPostingKey="";
		private String creidPostingKey="";
		private int creidGlAccountID;		
		private String createdBy="";
		private String paymentType="";
		private int period;
		private int fyear;
		private String postingPeriodVariantcode="";	
		private Double authAmt;
		private String clearanceNo="";
		private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
		private String invoiceNo="";
		private String serviceCode="";
		private double payerApprovalAmount=0.00;
		private String bedName="";
		private String roomName="";
		//neelima reports purpose 
		private String  maritalStatus     = "";
		private String 	phone		      =	"";
		private String  fatherName        = "";
		private String  spouseName        =	"";
		private String  referrelSource    = "";
		private String  referrelSourceName= "";
		//end neelima purpose
		//added field for BIACH
		//uday
		private double totalPayerAmount = 0.00;
		private double totalPatientAmount=0.00;
		
		//Govind
		private String medicalDischargeDate="";
		private String paymentMode="";
		private byte isOnlyBillDetails;
		private String deathDate="";
		
		//
		public String getInvoiceNo() {
			return invoiceNo;
		}
		public void setInvoiceNo(String invoiceNo) {
			this.invoiceNo = invoiceNo;
		}
		public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
			return episodeServiceRenderedTbl;
		}
		public void setEpisodeServiceRenderedTbl(
				EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
			this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
		}
		/**
		 * @return
		 */
		public String getAdmitDate() {
			return admitDate;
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
		public double getAmtPayable() {
			return amtPayable;
		}

		/**
		 * @return
		 */
		public double getAmtReceived() {
			return amtReceived;
		}

		/**
		 * @return
		 */
		public double getBalancePayable() {
			return balancePayable;
		}

		/**
		 * @return
		 */
		public double getBillAmount() {
			return billAmount;
		}

		/**
		 * @return
		 */
		public String getBillno() {
			return billno;
		}

		/**
		 * @return
		 */
		public String getCity() {
			return city;
		}
		
		//added
		public double getTotalPayerAmount() {
			return totalPayerAmount;
		}
		public void setTotalPayerAmount(double totalPayerAmount) {
			this.totalPayerAmount = totalPayerAmount;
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
		public String getCreatedDate() {
			return createdDate;
		}

		/**
		 * @return
		 */
		public String getCreatedTime() {
			return createdTime;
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
		public double getDietbillAmount() {
			return dietbillAmount;
		}

		/**
		 * @return
		 */
		public double getDietminAmt() {
			return dietminAmt;
		}

		/**
		 * @return
		 */
		public double getDiscAmount() {
			return discAmount;
		}

		/**
		 * @return
		 */
		public String getDischargeDate() {
			return dischargeDate;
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
		public double getLessRefund() {
			return lessRefund;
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
		public String getPatientId() {
			return patientId;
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
		
		public double getPayer1() {
			return payer1;
		}

		/**
		 * @return
		 */
		public double getPayer2() {
			return payer2;
		}

		/**
		 * @return
		 */
		public double getPayer3() {
			return payer3;
		}

		/**
		 * @return
		 */
		public String getPayerName() {
			return payerName;
		}

		/**
		 * @return
		 */
		public String getPayerplanid() {
			return payerplanid;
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
		public int getServiceGroupId() {
			return serviceGroupId;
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
		public long getServiceRender() {
			return serviceRender;
		}

		/**
		 * @return
		 */
		public int getStatus() {
			return status;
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
		public void setAdmitDate(String string) {
			admitDate = string;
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
		public void setAmtPayable(double d) {
			amtPayable = d;
		}

		/**
		 * @param d
		 */
		public void setAmtReceived(double d) {
			amtReceived = d;
		}

		/**
		 * @param d
		 */
		public void setBalancePayable(double d) {
			balancePayable = d;
		}

		/**
		 * @param d
		 */
		public void setBillAmount(double d) {
			billAmount = d;
		}

		/**
		 * @param string
		 */
		public void setBillno(String string) {
			billno = string;
		}

		/**
		 * @param string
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
		public void setCreatedDate(String string) {
			createdDate = string;
		}

		/**
		 * @param string
		 */
		public void setCreatedTime(String string) {
			createdTime = string;
		}

		/**
		 * @param string
		 */
		
		public void setDateofBirth(String string) {
			dateofBirth = string;
		}

		/**
		 * @param d
		 */
		public void setDietbillAmount(double d) {
			dietbillAmount = d;
		}

		/**
		 * @param d
		 */
		public void setDietminAmt(double d) {
			dietminAmt = d;
		}

		/**
		 * @param d
		 */
		public void setDiscAmount(double d) {
			discAmount = d;
		}

		/**
		 * @param string
		 */
		public void setDischargeDate(String string) {
			dischargeDate = string;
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
		 * @param d
		 */
		public void setLessRefund(double d) {
			lessRefund = d;
		}

		/**
		 * @param d
		 */
		public void setMinAmt(double d) {
			minAmt = d;
		}

		/**
		 * @param string
		 */
		public void setPatientId(String string) {
			patientId = string;
		}

		/**
		 * @param string
		 */
		public void setPatientName(String string) {
			patientName = string;
		}

		/**
		 * @param string
		 */
		
		public void setPayer1(double d) {
			payer1 = d;
		}

		/**
		 * @param d
		 */
		public void setPayer2(double d) {
			payer2 = d;
		}

		/**
		 * @param d
		 */
		public void setPayer3(double d) {
			payer3 = d;
		}

		/**
		 * @param string
		 */
		public void setPayerName(String string) {
			payerName = string;
		}

		/**
		 * @param string
		 */
		public void setPayerplanid(String string) {
			payerplanid = string;
		}

		/**
		 * @param string
		 */
		
		public void setQuantity(int i) {
			quantity = i;
		}

		/**
		 * @param l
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
		 * @param i
		 */
		public void setServiceGroupId(int i) {
			serviceGroupId = i;
		}

		/**
		 * @param i
		 */
		public void setServiceId(String i) {
			serviceId = i;
		}

		/**
		 * @param l
		 */
		public void setServiceRender(long l) {
			serviceRender = l;
		}

		/**
		 * @param i
		 */
		public void setStatus(int i) {
			status = i;
		}

		/**
		 * @param string
		 */
		public void setStreet(String string) {
			street = string;
		}

		/**
		 * @return
		 */
		public String getDiscription() {
			return discription;
		}

		/**
		 * @param string
		 */
		public void setDiscription(String string) {
			discription = string;
		}

		/**
		 * @return
		 */
		public double getPatientContribution() {
			return patientContribution;
		}

		/**
		 * @return
		 */
		public double getPayerContribution() {
			return payerContribution;
		}

		/**
		 * @param d
		 */
		public void setPatientContribution(double d) {
			patientContribution = d;
		}

		/**
		 * @param d
		 */
		public void setPayerContribution(double d) {
			payerContribution = d;
		}

		/**
		 * @return
		 */
		public String getGenDate() {
			return genDate;
		}

		/**
		 * @param string
		 */
		public void setGenDate(String string) {
			genDate = string;
		}

		/**
		 * @param d
		 */
		public void setConsultationTotal(double d) {
			// TODO Auto-generated method stub
			
		}

		/**
		 * @return
		 */
		public String getSelfPayer() {
			return selfPayer;
		}

		/**
		 * @return
		 */
		public String getSelfPayerplanId() {
			return selfPayerplanId;
		}

		/**
		 * @param string
		 */
		public void setSelfPayer(String string) {
			selfPayer = string;
		}

		/**
		 * @param string
		 */
		public void setSelfPayerplanId(String string) {
			selfPayerplanId = string;
		}

		/**
		 * @return
		 */
		public double getSelfPayerAmount() {
			return selfPayerAmount;
		}

		/**
		 * @param d
		 */
		public void setSelfPayerAmount(double d) {
			selfPayerAmount = d;
		}

		/**
		 * @return
		 */
		public String getPayerGroupName() {
			return payerGroupName;
		}

		/**
		 * @param string
		 */
		public void setPayerGroupName(String string) {
			payerGroupName = string;
		}

		/**
		 * @return
		 */
		public String getGroupName() {
			return GroupName;
		}

		/**
		 * @param string
		 */
		public void setGroupName(String string) {
			GroupName = string;
		}

		/**
		 * @return
		 */
		public String getCustmerId() {
			return custmerId;
		}

		/**
		 * @param string
		 */
		public void setCustmerId(String string) {
			custmerId = string;
		}

		/**
		 * @return
		 */
		public double getTotalBillAmount() {
			return totalBillAmount;
		}

		/**
		 * @return
		 */
		public double getTotalminAmount() {
			return totalminAmount;
		}

		/**
		 * @param d
		 */
		public void setTotalBillAmount(double d) {
			totalBillAmount = d;
		}

		/**
		 * @param d
		 */
		public void setTotalminAmount(double d) {
			totalminAmount = d;
		}

		/**
		 * @return
		 */
		public String getCreatedBy() {
			return createdBy;
		}

		/**
		 * @return
		 */
		public int getCreidGlAccountID() {
			return creidGlAccountID;
		}

		/**
		 * @return
		 */
		public String getCreidPostingKey() {
			return creidPostingKey;
		}

		/**
		 * @return
		 */
		public int getDebitGlAccountID() {
			return debitGlAccountID;
		}

		/**
		 * @return
		 */
		public String getDebitPostingKey() {
			return debitPostingKey;
		}

		/**
		 * @return
		 */
		public String getDocumentTypeID() {
			return documentTypeID;
		}

		/**
		 * @return
		 */
		public String getGLID() {
			return gLID;
		}

		/**
		 * @return
		 */
		public String getGroupID() {
			return groupID;
		}

		/**
		 * @return
		 */
		public String getLocationID() {
			return locationID;
		}

		/**
		 * @return
		 */
		public int getPatientCategoryID() {
			return patientCategoryID;
		}

		/**
		 * @return
		 */
		public String getServiceEntityID() {
			return serviceEntityID;
		}

		/**
		 * @return
		 */
		public String getTransactionTypeID() {
			return transactionTypeID;
		}

		/**
		 * @param string
		 */
		public void setCreatedBy(String string) {
			createdBy = string;
		}

		/**
		 * @param i
		 */
		public void setCreidGlAccountID(int i) {
			creidGlAccountID = i;
		}

		/**
		 * @param string
		 */
		public void setCreidPostingKey(String string) {
			creidPostingKey = string;
		}

		/**
		 * @param i
		 */
		public void setDebitGlAccountID(int i) {
			debitGlAccountID = i;
		}

		/**
		 * @param string
		 */
		public void setDebitPostingKey(String string) {
			debitPostingKey = string;
		}

		/**
		 * @param string
		 */
		public void setDocumentTypeID(String string) {
			documentTypeID = string;
		}

		/**
		 * @param string
		 */
		public void setGLID(String string) {
			gLID = string;
		}

		/**
		 * @param string
		 */
		public void setGroupID(String string) {
			groupID = string;
		}

		/**
		 * @param string
		 */
		public void setLocationID(String string) {
			locationID = string;
		}

		/**
		 * @param i
		 */
		public void setPatientCategoryID(int i) {
			patientCategoryID = i;
		}

		/**
		 * @param string
		 */
		public void setServiceEntityID(String string) {
			serviceEntityID = string;
		}

		/**
		 * @param string
		 */
		public void setTransactionTypeID(String string) {
			transactionTypeID = string;
		}

		/**
		 * @return
		 */
		public String getPaymentType() {
			return paymentType;
		}

		/**
		 * @param string
		 */
		public void setPaymentType(String string) {
			paymentType = string;
		}

		/**
		 * @return
		 */
		public String getDate() {
			return date;
		}

		/**
		 * @param string
		 */
		public void setDate(String string) {
			date = string;
		}

		/**
		 * @return
		 */
		public String getAdmitTime() {
			return admitTime;
		}

		/**
		 * @param string
		 */
		public void setAdmitTime(String string) {
			admitTime = string;
		}

		/**
		 * @return
		 */
		public String getDischargeTime() {
			return dischargeTime;
		}

		/**
		 * @param string
		 */
		public void setDischargeTime(String string) {
			dischargeTime = string;
		}

		/**
		 * @return
		 */
		public int getFyear() {
			return fyear;
		}

		/**
		 * @return
		 */
		public int getPeriod() {
			return period;
		}

		/**
		 * @return
		 */
		public String getPostingPeriodVariantcode() {
			return postingPeriodVariantcode;
		}

		/**
		 * @param i
		 */
		public void setFyear(int i) {
			fyear = i;
		}

		/**
		 * @param i
		 */
		public void setPeriod(int i) {
			period = i;
		}

		/**
		 * @param string
		 */
		public void setPostingPeriodVariantcode(String string) {
			postingPeriodVariantcode = string;
		}

		/**
		 * @return
		 */
		public String getReceiptNo() {
			return receiptNo;
		}

		/**
		 * @param string
		 */
		public void setReceiptNo(String string) {
			receiptNo = string;
		}

		public Double getAuthAmt() {
			return authAmt;
		}

		public void setAuthAmt(Double authAmt) {
			this.authAmt = authAmt;
		}

		public String getClearanceNo() {
			return clearanceNo;
		}

		public void setClearanceNo(String clearanceNo) {
			this.clearanceNo = clearanceNo;
		}
		public String getSerGroupId() {
			return serGroupId;
		}
		public void setSerGroupId(String serGroupId) {
			this.serGroupId = serGroupId;
		}
		public String getServiceCode() {
			return serviceCode;
		}
		public void setServiceCode(String serviceCode) {
			this.serviceCode = serviceCode;
		}
		public double getPayerApprovalAmount() {
			return payerApprovalAmount;
		}
		public void setPayerApprovalAmount(double payerApprovalAmount) {
			this.payerApprovalAmount = payerApprovalAmount;
		}
		public String getDischargeBy() {
			return dischargeBy;
		}
		public void setDischargeBy(String dischargeBy) {
			this.dischargeBy = dischargeBy;
		}
		public String getReceiptDate() {
			return receiptDate;
		}
		public void setReceiptDate(String receiptDate) {
			this.receiptDate = receiptDate;
		}
		public String getDepartmentName() {
			return departmentName;
		}
		public void setDepartmentName(String departmentName) {
			this.departmentName = departmentName;
		}
		public String getBedName() {
			return bedName;
		}
		public void setBedName(String bedName) {
			this.bedName = bedName;
		}
		public String getRoomName() {
			return roomName;
		}
		public void setRoomName(String roomName) {
			this.roomName = roomName;
		}
		public String getMedicalDischargeDate() {
			return medicalDischargeDate;
		}
		public void setMedicalDischargeDate(String medicalDischargeDate) {
			this.medicalDischargeDate = medicalDischargeDate;
		}
		public String getMaritalStatus() {
			return maritalStatus;
		}
		public void setMaritalStatus(String maritalStatus) {
			this.maritalStatus = maritalStatus;
		}
		public String getPhone() {
			return phone;
		}
		public void setPhone(String phone) {
			this.phone = phone;
		}
		public String getFatherName() {
			return fatherName;
		}
		public void setFatherName(String fatherName) {
			this.fatherName = fatherName;
		}
		public String getSpouseName() {
			return spouseName;
		}
		public void setSpouseName(String spouseName) {
			this.spouseName = spouseName;
		}
		public String getReferrelSource() {
			return referrelSource;
		}
		public void setReferrelSource(String referrelSource) {
			this.referrelSource = referrelSource;
		}
		public String getReferrelSourceName() {
			return referrelSourceName;
		}
		public void setReferrelSourceName(String referrelSourceName) {
			this.referrelSourceName = referrelSourceName;
		}
		public double getTotalPatientAmount() {
			return totalPatientAmount;
		}
		public void setTotalPatientAmount(double totalPatientAmount) {
			this.totalPatientAmount = totalPatientAmount;
		}
		public String getPaymentMode() {
			return paymentMode;
		}
		public void setPaymentMode(String paymentMode) {
			this.paymentMode = paymentMode;
		}
		public byte getIsOnlyBillDetails() {
			return isOnlyBillDetails;
		}
		public void setIsOnlyBillDetails(byte isOnlyBillDetails) {
			this.isOnlyBillDetails = isOnlyBillDetails;
		}
		public String getDeathDate() {
			return deathDate;
		}
		public void setDeathDate(String deathDate) {
			this.deathDate = deathDate;
		}
		
		
}