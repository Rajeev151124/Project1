package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * EpisodeServiceRenderedTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class EpisodeServiceRenderedTbl  extends ActionForm implements java.io.Serializable  {

	// Fields
	private Integer serviceRenderedId;
	private DiscountHeaderTbl discountHeaderTbl;
	//private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private String serviceAlias;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByChangeMaterialServiceSpId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByProcedureId;//For GeneralOrder
	private EpisodeDetailsTbl episodeDetailsTbl;
	private RefundHeaderTbl refundHeaderTbl;
	//private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl;
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	//private MsMaterialPackGroupSpTbl materialPackGroupSpTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private PatientDetailsTbl patientDetailsTbl;
	//private MasterPayerPlanTbl masterPayerPlanTbl;
	private MsCustomerSpTbl msCustomerSpTbl;
    private EmpDetailsTbl empDetailsTblForProcHealthCheck;  
	private MasterRouteTbl masterRouteTbl;
	private MsServicePackRateTbl msServicePackRateTbl;
	private EpisodeDetailsTbl episodeDetailsTblForErEpisodeId;
	private MasterBedTbl masterBedTbl;
	private MasterMedicalDisciplineTbl masterMedicalDisciplineTbl;
	private Byte serviceStatus;
	private Double servicePrice;
	private Double miniAmount;
	private Integer quantity;//used for BloodBank also as Req.Quantity
	private Integer marQuantity;
	private Byte serviceAvail;
	private Byte refundFlag;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String processId;
	private String captureFrom;
	private Byte isCompletelyPaid;
	private Byte priority;
	private String pharmacyDuration;
	private String durationUom;
	private String dosage;
	private Integer confirmedQty;
	private Byte discountFlag;
	private Byte deleteFlag;
	private Byte isPrimaryConsultant;
	private String orderId;
	private Integer bomId;//donot use
	private MsMatServiceHeaderSpTbl matServiceHeaderSpTblForBOM;
	private String status;
	private Byte paymentFlag;
	private String pageId;
	private String remarks;
	private String reasonForProcedures;
	private Byte authorizeFlag;
	private String authorizeBy;
	private Date authorizeDate;
	private Byte marFlag;
	private String dosageQuantity;
	private String marStatus;
	private Date marStartTime;
	private Integer pharmacyConfirmQuantity;//this field is using for returning pharmacy quantity
	private String reasonForChange;//newly added
	private String changeQuantity;//newly added
	private Integer quantityChanged;//newly added
	private Integer balQty;//newly added
//	private Integer balanceQty;//newly added
	private EmpDetailsTbl empDetailsTblOnBehalfOrderBy;
	private MasterStoreTbl masterStoreTbl;
	private Date expiryDate;
	private String batchNo;
	// Bed Components
	private Double roomCharges;
	private Double nursingCare;//treat this name as HOSPITALITY CHARGES for OMEGA
	private Double medicalSupportFacility;//treat this name as MEDICAL UTILITY CHARGES for OMEGA
	private Double addnlNursingCare;
	private Double addnlMedicalSupportFacility;
	private Double luxuryTaxAmount;
	private String updatedBy;
	private Date updatedDate;
	private String ipAddress;
	//For Authorize items cancellation
	private String creditMemoRefNo;
	private String creditMemoNo;
	// invoice reference no
	private String paymentDrRefNo;
	private String paymentDzRefNo;
	private String payerPaymentDrRefNo;
	private String payerPaymentDzRefNo;
	//For print
	private String isDischargePrint;
	private Set patientPaymentApportionmentTbls = new HashSet(0);
	private Set refundServiceDetailsTbls = new HashSet(0);
	private Set radiologyPatientAcknowledgementTbls = new HashSet(0);
	private Set paymentServiceDetailsTbls = new HashSet(0);
	private Set labSampleTbls = new HashSet(0);
	//Used For clinical Record
	private String result;
	private String resultId;
	private String action;
	private String invoiceSpNo="";
	private String billSpNo="";
	private String clearanceSpNo="";
	private String payerInvoiceSpNo="";
	private String payerBillSpNo="";
	private String payerClearanceSpNo="";
	private String serviceCode;
	
	//Used in Financial Discharge
	private double disByService;
	//User for Inpatient Billing
	private double payerAmount;
	private double patientAmount;
	//using generate reports
	private String receiptId;
	private Double price;
	private String receiptDate;
	private String bedName;
	private String nursingStationName;
	private String reasonForServiceCancel;
	private String invoiceNo;
	private String discountInvoiceSpNo;	
	private String discountRefNo;
	//Used for BloodBank
	private Date requiredDate;
	private Date requiredTime;
	private String indication;
	private String previousTransfusion;
	private String transfusionReaction;
	private String pregnant;
	private String miscarriage;
	private String stillBirth;
	private String erythroblastosis;
	private Integer pendingQty;
	//Used For Cancel fractions
	private String cancelledByWhom;
	private Date cancelledDate;
	private String cancelledRemarks;
	private String canelAuthorizedBy;
	//used for Op payer Apportiement
	private Byte partialFlag;
	//For GeneralOrder
	private String orderedRemarks;
	private String uom;
	private String plant;
	private Long returnQty;
	private String returnRemarks;
	private String dsNoteFlag;
	//Added by srikar for in op Prescription note
	private Byte delete;
	private String dosesPeriod;
	private String medInsts;
	// Added by srikar for delete drugs in op Prescription note
    private String wantLinked;
    private String abhaLinked;
	private Byte sampCollect; 
	private String pkgflag;//sampCollect and pkgflag added by saipriya for lab patient status
	private Byte opfollowupflag;
	private Long extLabId;

	public Long getExtLabId() {
		return extLabId;
	}

	public void setExtLabId(Long extLabId) {
		this.extLabId = extLabId;
	}

	public String getDosesPeriod() {
		return dosesPeriod;
	}

	public void setDosesPeriod(String dosesPeriod) {
		this.dosesPeriod = dosesPeriod;
	}

	public String getMedInsts() {
		return medInsts;
	}

	public void setMedInsts(String medInsts) {
		this.medInsts = medInsts;
	}
	// added by anilkumar
	private Integer billDisplay;
	
	/*private double cgstPercentage;
	private double sgstPercentage;
	
	public double getCgstPercentage() {
		return cgstPercentage;
	}

	public void setCgstPercentage(double cgstPercentage) {
		this.cgstPercentage = cgstPercentage;
	}

	public double getSgstPercentage() {
		return sgstPercentage;
	}

	public void setSgstPercentage(double sgstPercentage) {
		this.sgstPercentage = sgstPercentage;
	}*/

	public String getDsNoteFlag() {
		return dsNoteFlag;
	}

	public void setDsNoteFlag(String dsNoteFlag) {
		this.dsNoteFlag = dsNoteFlag;
	}

	private PatientPaymentHeaderTbl patientPaymentHeaderTbl;
	//gst
		
	private PharmacySaleGstTbl pharmacySaleGstTbl;
	
	public Byte getPartialFlag() {
		return partialFlag;
	}

	public void setPartialFlag(Byte partialFlag) {
		this.partialFlag = partialFlag;
	}
	public Double getMiniAmount() {
		return miniAmount;
	}

	public void setMiniAmount(Double miniAmount) {
		this.miniAmount = miniAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	public String getDiscountInvoiceSpNo() {
		return discountInvoiceSpNo;
	}

	public void setDiscountInvoiceSpNo(String discountInvoiceSpNo) {
		this.discountInvoiceSpNo = discountInvoiceSpNo;
	}

	public String getDiscountRefNo() {
		return discountRefNo;
	}

	public void setDiscountRefNo(String discountRefNo) {
		this.discountRefNo = discountRefNo;
	}
	
	// Property accessors
	
	public Integer getServiceRenderedId() {
		return this.serviceRenderedId;
	}

	public void setServiceRenderedId(Integer serviceRenderedId) {
		this.serviceRenderedId = serviceRenderedId;
	}

	public DiscountHeaderTbl getDiscountHeaderTbl() {
		return this.discountHeaderTbl;
	}

	public void setDiscountHeaderTbl(DiscountHeaderTbl discountHeaderTbl) {
		this.discountHeaderTbl = discountHeaderTbl;
	}

	/*public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}*/

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	/*public MasterServiceMaterialGroupTbl getMasterServiceMaterialGroupTbl() {
		return this.masterServiceMaterialGroupTbl;
	}

	public void setMasterServiceMaterialGroupTbl(
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl) {
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
	}
*/
	//added for RefundHeaderTbl
	public RefundHeaderTbl getRefundHeaderTbl() {
		return refundHeaderTbl;
	}

	public void setRefundHeaderTbl(RefundHeaderTbl refundHeaderTbl) {
		this.refundHeaderTbl = refundHeaderTbl;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
/*
	public MasterPayerPlanTbl getMasterPayerPlanTbl() {
		return this.masterPayerPlanTbl;
	}

	public void setMasterPayerPlanTbl(MasterPayerPlanTbl masterPayerPlanTbl) {
		this.masterPayerPlanTbl = masterPayerPlanTbl;
	}
*/
		
	public Double getServicePrice() {
		return this.servicePrice;
	}

	public MasterRouteTbl getMasterRouteTbl() {
		return masterRouteTbl;
	}

	public void setMasterRouteTbl(MasterRouteTbl masterRouteTbl) {
		this.masterRouteTbl = masterRouteTbl;
	}

	public void setServicePrice(Double servicePrice) {
		this.servicePrice = servicePrice;
	}

	/*public Double getMinAmount() {
		return this.minAmount;
	}

	public void setMinAmount(Double minAmount) {
		this.minAmount = minAmount;
	}
*/
	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	
	public Integer getMarQuantity() {
		return marQuantity;
	}

	public void setMarQuantity(Integer marQuantity) {
		this.marQuantity = marQuantity;
	}

	public Byte getServiceAvail() {
		return this.serviceAvail;
	}

	public void setServiceAvail(Byte serviceAvail) {
		this.serviceAvail = serviceAvail;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getProcessId() {
		return this.processId;
	}

	public void setProcessId(String processId) {
		this.processId = processId;
	}

	public String getCaptureFrom() {
		return this.captureFrom;
	}

	public void setCaptureFrom(String captureFrom) {
		this.captureFrom = captureFrom;
	}

	public Byte getIsCompletelyPaid() {
		return this.isCompletelyPaid;
	}

	public void setIsCompletelyPaid(Byte isCompletelyPaid) {
		this.isCompletelyPaid = isCompletelyPaid;
	}

	public Byte getPriority() {
		return this.priority;
	}

	public void setPriority(Byte priority) {
		this.priority = priority;
	}

	public String getPharmacyDuration() {
		return this.pharmacyDuration;
	}

	public void setPharmacyDuration(String pharmacyDuration) {
		this.pharmacyDuration = pharmacyDuration;
	}

	public String getDurationUom() {
		return this.durationUom;
	}

	public void setDurationUom(String durationUom) {
		this.durationUom = durationUom;
	}

	public String getDosage() {
		return this.dosage;
	}

	public void setDosage(String dosage) {
		this.dosage = dosage;
	}

	public Integer getConfirmedQty() {
		return this.confirmedQty;
	}

	public void setConfirmedQty(Integer confirmedQty) {
		this.confirmedQty = confirmedQty;
	}

	public Byte getDiscountFlag() {
		return this.discountFlag;
	}

	public void setDiscountFlag(Byte discountFlag) {
		this.discountFlag = discountFlag;
	}

	public Byte getDeleteFlag() {
		return this.deleteFlag;
	}

	public void setDeleteFlag(Byte deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

	/*public Integer getBomId() {
		return this.bomId;
	}

	public void setBomId(Integer bomId) {
		this.bomId = bomId;
	}
*/
	public Byte getPaymentFlag() {
		return this.paymentFlag;
	}

	public void setPaymentFlag(Byte paymentFlag) {
		this.paymentFlag = paymentFlag;
	}

	public Set getPatientPaymentApportionmentTbls() {
		return this.patientPaymentApportionmentTbls;
	}

	public void setPatientPaymentApportionmentTbls(
			Set patientPaymentApportionmentTbls) {
		this.patientPaymentApportionmentTbls = patientPaymentApportionmentTbls;
	}

	public Set getRefundServiceDetailsTbls() {
		return this.refundServiceDetailsTbls;
	}

	public void setRefundServiceDetailsTbls(Set refundServiceDetailsTbls) {
		this.refundServiceDetailsTbls = refundServiceDetailsTbls;
	}

	public Set getRadiologyPatientAcknowledgementTbls() {
		return this.radiologyPatientAcknowledgementTbls;
	}

	public void setRadiologyPatientAcknowledgementTbls(
			Set radiologyPatientAcknowledgementTbls) {
		this.radiologyPatientAcknowledgementTbls = radiologyPatientAcknowledgementTbls;
	}

	public Set getPaymentServiceDetailsTbls() {
		return this.paymentServiceDetailsTbls;
	}

	public void setPaymentServiceDetailsTbls(Set paymentServiceDetailsTbls) {
		this.paymentServiceDetailsTbls = paymentServiceDetailsTbls;
	}

	public Set getLabSampleTbls() {
		return this.labSampleTbls;
	}

	public void setLabSampleTbls(Set labSampleTbls) {
		this.labSampleTbls = labSampleTbls;
	}

	public String getPageId() {
		return pageId;
	}

	public void setPageId(String pageId) {
		this.pageId = pageId;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String getResultId() {
		return resultId;
	}

	public void setResultId(String resultId) {
		this.resultId = resultId;
	}

	public Byte getServiceStatus() {
		return serviceStatus;
	}

	public void setServiceStatus(Byte serviceStatus) {
		this.serviceStatus = serviceStatus;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public MasterMaterialGroupSpTbl getMasterMaterialGroupSpTbl() {
		return masterMaterialGroupSpTbl;
	}

	public void setMasterMaterialGroupSpTbl(
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl) {
		this.masterMaterialGroupSpTbl = masterMaterialGroupSpTbl;
	}

	public MsCustomerSpTbl getMsCustomerSpTbl() {
		return msCustomerSpTbl;
	}

	public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
		this.msCustomerSpTbl = msCustomerSpTbl;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getReasonForProcedures() {
		return reasonForProcedures;
	}

	public void setReasonForProcedures(String reasonForProcedures) {
		this.reasonForProcedures = reasonForProcedures;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public Byte getAuthorizeFlag() {
		return authorizeFlag;
	}

	public void setAuthorizeFlag(Byte authorizeFlag) {
		this.authorizeFlag = authorizeFlag;
	}

	public String getAuthorizeBy() {
		return authorizeBy;
	}

	public void setAuthorizeBy(String authorizeBy) {
		this.authorizeBy = authorizeBy;
	}

	public Date getAuthorizeDate() {
		return authorizeDate;
	}

	public void setAuthorizeDate(Date authorizeDate) {
		this.authorizeDate = authorizeDate;
	}

	public Byte getMarFlag() {
		return marFlag;
	}

	public void setMarFlag(Byte marFlag) {
		this.marFlag = marFlag;
	}

	public EmpDetailsTbl getEmpDetailsTblOnBehalfOrderBy() {
		return empDetailsTblOnBehalfOrderBy;
	}

	public void setEmpDetailsTblOnBehalfOrderBy(
			EmpDetailsTbl empDetailsTblOnBehalfOrderBy) {
		this.empDetailsTblOnBehalfOrderBy = empDetailsTblOnBehalfOrderBy;
	}

	public String getDosageQuantity() {
		return dosageQuantity;
	}

	public void setDosageQuantity(String dosageQuantity) {
		this.dosageQuantity = dosageQuantity;
	}

	public String getMarStatus() {
		return marStatus;
	}

	public void setMarStatus(String marStatus) {
		this.marStatus = marStatus;
	}

	public MsMatServiceHeaderSpTbl getMatServiceHeaderSpTblForBOM() {
		return matServiceHeaderSpTblForBOM;
	}

	public void setMatServiceHeaderSpTblForBOM(
			MsMatServiceHeaderSpTbl matServiceHeaderSpTblForBOM) {
		this.matServiceHeaderSpTblForBOM = matServiceHeaderSpTblForBOM;
	}

	public Integer getBomId() {
		return bomId;
	}

	public void setBomId(Integer bomId) {
		this.bomId = bomId;
	}

	public Integer getPharmacyConfirmQuantity() {
		return pharmacyConfirmQuantity;
	}

	public void setPharmacyConfirmQuantity(Integer pharmacyConfirmQuantity) {
		this.pharmacyConfirmQuantity = pharmacyConfirmQuantity;
	}

	public Date getMarStartTime() {
		return marStartTime;
	}

	public void setMarStartTime(Date marStartTime) {
		this.marStartTime = marStartTime;
	}

	public EmpDetailsTbl getEmpDetailsTblForProcHealthCheck() {
		return empDetailsTblForProcHealthCheck;
	}

	public void setEmpDetailsTblForProcHealthCheck(
			EmpDetailsTbl empDetailsTblForProcHealthCheck) {
		this.empDetailsTblForProcHealthCheck = empDetailsTblForProcHealthCheck;
	}

	public String getReasonForChange() {
		return reasonForChange;
	}

	public void setReasonForChange(String reasonForChange) {
		this.reasonForChange = reasonForChange;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByChangeMaterialServiceSpId() {
		return msMatServiceHeaderSpTblByChangeMaterialServiceSpId;
	}

	public void setMsMatServiceHeaderSpTblByChangeMaterialServiceSpId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByChangeMaterialServiceSpId) {
		this.msMatServiceHeaderSpTblByChangeMaterialServiceSpId = msMatServiceHeaderSpTblByChangeMaterialServiceSpId;
	}

	public Integer getQuantityChanged() {
		return quantityChanged;
	}

	public void setQuantityChanged(Integer quantityChanged) {
		this.quantityChanged = quantityChanged;
	}

	public Integer getBalQty() {
		return balQty;
	}

	public void setBalQty(Integer balQty) {
		this.balQty = balQty;
	}

	public String getChangeQuantity() {
		return changeQuantity;
	}

	public void setChangeQuantity(String changeQuantity) {
		this.changeQuantity = changeQuantity;
	}

	public String getInvoiceSpNo() {
		return invoiceSpNo;
	}

	public void setInvoiceSpNo(String invoiceSpNo) {
		this.invoiceSpNo = invoiceSpNo;
	}

	public String getBillSpNo() {
		return billSpNo;
	}

	public void setBillSpNo(String billSpNo) {
		this.billSpNo = billSpNo;
	}

	public String getClearanceSpNo() {
		return clearanceSpNo;
	}

	public void setClearanceSpNo(String clearanceSpNo) {
		this.clearanceSpNo = clearanceSpNo;
	}

	public Byte getIsPrimaryConsultant() {
		return isPrimaryConsultant;
	}

	public void setIsPrimaryConsultant(Byte isPrimaryConsultant) {
		this.isPrimaryConsultant = isPrimaryConsultant;
	}

	public String getServiceAlias() {
		return serviceAlias;
	}

	public void setServiceAlias(String serviceAlias) {
		this.serviceAlias = serviceAlias;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public String getOrderId() {
		return orderId;
	}
	public double getDisByService() {
		return disByService;
	}

	public void setDisByService(double disByService) {
		this.disByService = disByService;
	}

	public String getPayerInvoiceSpNo() {
		return payerInvoiceSpNo;
	}

	public void setPayerInvoiceSpNo(String payerInvoiceSpNo) {
		this.payerInvoiceSpNo = payerInvoiceSpNo;
	}

	public String getPayerBillSpNo() {
		return payerBillSpNo;
	}

	public void setPayerBillSpNo(String payerBillSpNo) {
		this.payerBillSpNo = payerBillSpNo;
	}

	public String getPayerClearanceSpNo() {
		return payerClearanceSpNo;
	}

	public void setPayerClearanceSpNo(String payerClearanceSpNo) {
		this.payerClearanceSpNo = payerClearanceSpNo;
	}

/*	public Integer getChangeQuantity() {
		return changeQuantity;
	}*/

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public MsServicePackRateTbl getMsServicePackRateTbl() {
		return msServicePackRateTbl;
	}
	public void setMsServicePackRateTbl(MsServicePackRateTbl msServicePackRateTbl) {
		this.msServicePackRateTbl = msServicePackRateTbl;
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

	public Double getLuxuryTaxAmount() {
		return luxuryTaxAmount;
	}

	public void setLuxuryTaxAmount(Double luxuryTaxAmount) {
		this.luxuryTaxAmount = luxuryTaxAmount;
	}

	public double getPayerAmount() {
		return payerAmount;
	}

	public void setPayerAmount(double payerAmount) {
		this.payerAmount = payerAmount;
	}

	public String getReceiptId() {
		return receiptId;
	}

	public void setReceiptId(String receiptId) {
		this.receiptId = receiptId;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getReceiptDate() {
		return receiptDate;
	}

	public void setReceiptDate(String receiptDate) {
		this.receiptDate = receiptDate;
	}

	public String getIsDischargePrint() {
		return isDischargePrint;
	}

	public void setIsDischargePrint(String isDischargePrint) {
		this.isDischargePrint = isDischargePrint;
	}

	public double getPatientAmount() {
		return patientAmount;
	}

	public void setPatientAmount(double patientAmount) {
		this.patientAmount = patientAmount;
	}


	public String getBedName() {
		return bedName;
	}

	public void setBedName(String bedName) {
		this.bedName = bedName;
	}

	public String getNursingStationName() {
		return nursingStationName;
	}

	public void setNursingStationName(String nursingStationName) {
		this.nursingStationName = nursingStationName;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTblForErEpisodeId() {
		return episodeDetailsTblForErEpisodeId;
	}

	public void setEpisodeDetailsTblForErEpisodeId(
			EpisodeDetailsTbl episodeDetailsTblForErEpisodeId) {
		this.episodeDetailsTblForErEpisodeId = episodeDetailsTblForErEpisodeId;
	}

	public String getReasonForServiceCancel() {
		return reasonForServiceCancel;
	}

	public void setReasonForServiceCancel(String reasonForServiceCancel) {
		this.reasonForServiceCancel = reasonForServiceCancel;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	
	public Date getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public String getBatchNo() {
		return batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public String getCreditMemoRefNo() {
		return creditMemoRefNo;
	}

	public void setCreditMemoRefNo(String creditMemoRefNo) {
		this.creditMemoRefNo = creditMemoRefNo;
	}

	public String getCreditMemoNo() {
		return creditMemoNo;
	}

	public void setCreditMemoNo(String creditMemoNo) {
		this.creditMemoNo = creditMemoNo;
	}

	public String getPaymentDrRefNo() {
		return paymentDrRefNo;
	}

	public void setPaymentDrRefNo(String paymentDrRefNo) {
		this.paymentDrRefNo = paymentDrRefNo;
	}

	public String getPaymentDzRefNo() {
		return paymentDzRefNo;
	}

	public void setPaymentDzRefNo(String paymentDzRefNo) {
		this.paymentDzRefNo = paymentDzRefNo;
	}

	public String getPayerPaymentDrRefNo() {
		return payerPaymentDrRefNo;
	}

	public void setPayerPaymentDrRefNo(String payerPaymentDrRefNo) {
		this.payerPaymentDrRefNo = payerPaymentDrRefNo;
	}

	public String getPayerPaymentDzRefNo() {
		return payerPaymentDzRefNo;
	}

	public void setPayerPaymentDzRefNo(String payerPaymentDzRefNo) {
		this.payerPaymentDzRefNo = payerPaymentDzRefNo;
	}

	public Date getRequiredDate() {
		return requiredDate;
	}

	public void setRequiredDate(Date requiredDate) {
		this.requiredDate = requiredDate;
	}

	public Date getRequiredTime() {
		return requiredTime;
	}

	public void setRequiredTime(Date requiredTime) {
		this.requiredTime = requiredTime;
	}

	public String getIndication() {
		return indication;
	}

	public void setIndication(String indication) {
		this.indication = indication;
	}

	public String getPreviousTransfusion() {
		return previousTransfusion;
	}

	public void setPreviousTransfusion(String previousTransfusion) {
		this.previousTransfusion = previousTransfusion;
	}

	public String getTransfusionReaction() {
		return transfusionReaction;
	}

	public void setTransfusionReaction(String transfusionReaction) {
		this.transfusionReaction = transfusionReaction;
	}

	public String getPregnant() {
		return pregnant;
	}

	public void setPregnant(String pregnant) {
		this.pregnant = pregnant;
	}

	public String getMiscarriage() {
		return miscarriage;
	}

	public void setMiscarriage(String miscarriage) {
		this.miscarriage = miscarriage;
	}

	public String getStillBirth() {
		return stillBirth;
	}

	public void setStillBirth(String stillBirth) {
		this.stillBirth = stillBirth;
	}

	public String getErythroblastosis() {
		return erythroblastosis;
	}

	public void setErythroblastosis(String erythroblastosis) {
		this.erythroblastosis = erythroblastosis;
	}

	public Integer getPendingQty() {
		return pendingQty;
	}

	public void setPendingQty(Integer pendingQty) {
		this.pendingQty = pendingQty;
	}

	public String getCancelledByWhom() {
		return cancelledByWhom;
	}

	public void setCancelledByWhom(String cancelledByWhom) {
		this.cancelledByWhom = cancelledByWhom;
	}

	public Date getCancelledDate() {
		return cancelledDate;
	}

	public void setCancelledDate(Date cancelledDate) {
		this.cancelledDate = cancelledDate;
	}

	public String getCancelledRemarks() {
		return cancelledRemarks;
	}

	public void setCancelledRemarks(String cancelledRemarks) {
		this.cancelledRemarks = cancelledRemarks;
	}

	public String getCanelAuthorizedBy() {
		return canelAuthorizedBy;
	}

	public void setCanelAuthorizedBy(String canelAuthorizedBy) {
		this.canelAuthorizedBy = canelAuthorizedBy;
	}
	
	public Byte getRefundFlag() {
		return refundFlag;
	}

	public void setRefundFlag(Byte refundFlag) {
		this.refundFlag = refundFlag;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTblByProcedureId() {
		return msMatServiceHeaderSpTblByProcedureId;
	}

	public void setMsMatServiceHeaderSpTblByProcedureId(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTblByProcedureId) {
		this.msMatServiceHeaderSpTblByProcedureId = msMatServiceHeaderSpTblByProcedureId;
	}

	public String getOrderedRemarks() {
		return orderedRemarks;
	}

	public void setOrderedRemarks(String orderedRemarks) {
		this.orderedRemarks = orderedRemarks;
	}

	public String getUom() {
		return uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	public String getPlant() {
		return plant;
	}

	public void setPlant(String plant) {
		this.plant = plant;
	}

	public Long getReturnQty() {
		return returnQty;
	}

	public void setReturnQty(Long returnQty) {
		this.returnQty = returnQty;
	}

	public String getReturnRemarks() {
		return returnRemarks;
	}

	public void setReturnRemarks(String returnRemarks) {
		this.returnRemarks = returnRemarks;
	}
	
	public PatientPaymentHeaderTbl getPatientPaymentHeaderTbl() {
		return patientPaymentHeaderTbl;
	}

	public void setPatientPaymentHeaderTbl(
			PatientPaymentHeaderTbl patientPaymentHeaderTbl) {
		this.patientPaymentHeaderTbl = patientPaymentHeaderTbl;
	}

	public MasterBedTbl getMasterBedTbl() {
		return masterBedTbl;
	}

	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
	}
	public PharmacySaleGstTbl getPharmacySaleGstTbl() {
		return pharmacySaleGstTbl;
	}

	public void setPharmacySaleGstTbl(PharmacySaleGstTbl pharmacySaleGstTbl) {
		this.pharmacySaleGstTbl = pharmacySaleGstTbl;
	}

	public Integer getBillDisplay() {
		return billDisplay;
	}

	public void setBillDisplay(Integer billDisplay) {
		this.billDisplay = billDisplay;
	}
	
	public Byte getDelete() {
		return delete;
	}

	public void setDelete(Byte delete) {
		this.delete = delete;
	}
	
	public String getWantLinked() {
		return wantLinked;
	}

	public void setWantLinked(String wantLinked) {
		this.wantLinked = wantLinked;
	}

	public String getAbhaLinked() {
		return abhaLinked;
	}

	public void setAbhaLinked(String abhaLinked) {
		this.abhaLinked = abhaLinked;
	}
	public Byte getSampCollect() {
		return sampCollect;
	}

	public void setSampCollect(Byte sampCollect) {
		this.sampCollect = sampCollect;
	}

	public String getPkgflag() {
		return pkgflag;
	}

	public void setPkgflag(String pkgflag) {
		this.pkgflag = pkgflag;
	}

	public Byte getOpfollowupflag() {
		return opfollowupflag;
	}

	public void setOpfollowupflag(Byte opfollowupflag) {
		this.opfollowupflag = opfollowupflag;
	}
	public MasterMedicalDisciplineTbl getMasterMedicalDisciplineTbl() {
		return masterMedicalDisciplineTbl;
	}

	public void setMasterMedicalDisciplineTbl(
			MasterMedicalDisciplineTbl masterMedicalDisciplineTbl) {
		this.masterMedicalDisciplineTbl = masterMedicalDisciplineTbl;
	}
	
}