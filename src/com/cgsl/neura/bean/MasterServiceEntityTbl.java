package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * MasterServiceEntityTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterServiceEntityTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer serviceEntityId;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterStateTbl masterStateTbl;
	private MasterCountryTbl masterCountryTbl;
	private MasterLanguageTbl masterLanguageTbl;
	private String serviceEntityCode;
	private String serviceEntityDesc;
	private String hsno;
	private String street;
	private String city;
	private String pincode;
	private String phone;
	private String fax;
	private String email;
	private Set masterProfitCenterTbls = new HashSet(0);
	private Set userProfilesTbls = new HashSet(0);
	private Set masterControlAssgnmtTbls = new HashSet(0);
	private Set bedActivityAreaAssignmentTbls = new HashSet(0);
	private Set masterMmfiIntegrationTbls = new HashSet(0);
	private Set masterDocumentTypeTbls = new HashSet(0);
	private Set masterCompanyFyAssgnmtTbls = new HashSet(0);
	private Set masterCustomerFinTbls = new HashSet(0);
	private Set costCenterAssignmentTbls = new HashSet(0);
	private Set masterCoaSeAssignmentTbls = new HashSet(0);
	private Set masterVendorTbls = new HashSet(0);
	private Set seSalesorgAssgmntTbls = new HashSet(0);
	private Set purchaseUnitAssignmentTbls = new HashSet(0);
	private Set transactionHeaderTbls = new HashSet(0);
	private Set masterControlAreaTbls = new HashSet(0);
	private Set locationSeAssignmentTbls = new HashSet(0);
	private Set activityAreaWardAssignmentTbls = new HashSet(0);
	private Set masterAccountDeterminationTbls = new HashSet(0);
	private Set masterGlAccountTbls = new HashSet(0);
	private Set profitCenterAssignmentTbls = new HashSet(0);
	private Set seGroupAssignmentTbls = new HashSet(0);
	private Set departmentDivisionAssignmentTbls = new HashSet(0);
	private Set masterMaterialServiceHeaderTbls = new HashSet(0);
	private Set ccGlAccountAssignmentTbls = new HashSet(0);
	private Set movementTypeAssignmentTbls = new HashSet(0);
	private Set documentTransactionTbls = new HashSet(0);
	private Set masterDocumentTypeTbls_1 = new HashSet(0);
	private Set roleAssignmentHeaderTbls = new HashSet(0);
	private Set masterPayerPlanTbls = new HashSet(0);
	private FormFile theFile;

	// Constructors

	/** default constructor */
	public MasterServiceEntityTbl() {
	}

	/** full constructor */
	public MasterServiceEntityTbl(MasterCurrencyTbl masterCurrencyTbl,
			MasterStateTbl masterStateTbl, MasterCountryTbl masterCountryTbl,
			MasterLanguageTbl masterLanguageTbl, String serviceEntityCode,
			String serviceEntityDesc, String hsno, String street, String city,
			String pincode, String phone, String fax, String email,
			Set masterProfitCenterTbls, Set userProfilesTbls,
			Set masterControlAssgnmtTbls, Set bedActivityAreaAssignmentTbls,
			Set masterMmfiIntegrationTbls, Set masterDocumentTypeTbls,
			Set masterCompanyFyAssgnmtTbls, Set masterCustomerFinTbls,
			Set costCenterAssignmentTbls, Set masterCoaSeAssignmentTbls,
			Set masterVendorTbls, Set seSalesorgAssgmntTbls,
			Set purchaseUnitAssignmentTbls, Set transactionHeaderTbls,
			Set masterControlAreaTbls, Set locationSeAssignmentTbls,
			Set activityAreaWardAssignmentTbls,
			Set masterAccountDeterminationTbls, Set masterGlAccountTbls,
			Set profitCenterAssignmentTbls, Set seGroupAssignmentTbls,
			Set departmentDivisionAssignmentTbls,
			Set masterMaterialServiceHeaderTbls, Set ccGlAccountAssignmentTbls,
			Set movementTypeAssignmentTbls, Set documentTransactionTbls,
			 Set masterDocumentTypeTbls_1,
			Set roleAssignmentHeaderTbls, Set masterPayerPlanTbls) {
		this.masterCurrencyTbl = masterCurrencyTbl;
		this.masterStateTbl = masterStateTbl;
		this.masterCountryTbl = masterCountryTbl;
		this.masterLanguageTbl = masterLanguageTbl;
		this.serviceEntityCode = serviceEntityCode;
		this.serviceEntityDesc = serviceEntityDesc;
		this.hsno = hsno;
		this.street = street;
		this.city = city;
		this.pincode = pincode;
		this.phone = phone;
		this.fax = fax;
		this.email = email;
		this.masterProfitCenterTbls = masterProfitCenterTbls;
		this.userProfilesTbls = userProfilesTbls;
		this.masterControlAssgnmtTbls = masterControlAssgnmtTbls;
		this.bedActivityAreaAssignmentTbls = bedActivityAreaAssignmentTbls;
		this.masterMmfiIntegrationTbls = masterMmfiIntegrationTbls;
		this.masterDocumentTypeTbls = masterDocumentTypeTbls;
		this.masterCompanyFyAssgnmtTbls = masterCompanyFyAssgnmtTbls;
		this.masterCustomerFinTbls = masterCustomerFinTbls;
		this.costCenterAssignmentTbls = costCenterAssignmentTbls;
		this.masterCoaSeAssignmentTbls = masterCoaSeAssignmentTbls;
		this.masterVendorTbls = masterVendorTbls;
		this.seSalesorgAssgmntTbls = seSalesorgAssgmntTbls;
		this.purchaseUnitAssignmentTbls = purchaseUnitAssignmentTbls;
		this.transactionHeaderTbls = transactionHeaderTbls;
		this.masterControlAreaTbls = masterControlAreaTbls;
		this.locationSeAssignmentTbls = locationSeAssignmentTbls;
		this.activityAreaWardAssignmentTbls = activityAreaWardAssignmentTbls;
		this.masterAccountDeterminationTbls = masterAccountDeterminationTbls;
		this.masterGlAccountTbls = masterGlAccountTbls;
		this.profitCenterAssignmentTbls = profitCenterAssignmentTbls;
		this.seGroupAssignmentTbls = seGroupAssignmentTbls;
		this.departmentDivisionAssignmentTbls = departmentDivisionAssignmentTbls;
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
		this.ccGlAccountAssignmentTbls = ccGlAccountAssignmentTbls;
		this.movementTypeAssignmentTbls = movementTypeAssignmentTbls;
		this.documentTransactionTbls = documentTransactionTbls;
		this.masterDocumentTypeTbls_1 = masterDocumentTypeTbls_1;
		this.roleAssignmentHeaderTbls = roleAssignmentHeaderTbls;
		this.masterPayerPlanTbls = masterPayerPlanTbls;
	}

	// Property accessors

	public Integer getServiceEntityId() {
		return this.serviceEntityId;
	}

	public void setServiceEntityId(Integer serviceEntityId) {
		this.serviceEntityId = serviceEntityId;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return this.masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

	public MasterStateTbl getMasterStateTbl() {
		return this.masterStateTbl;
	}

	public void setMasterStateTbl(MasterStateTbl masterStateTbl) {
		this.masterStateTbl = masterStateTbl;
	}

	public MasterCountryTbl getMasterCountryTbl() {
		return this.masterCountryTbl;
	}

	public void setMasterCountryTbl(MasterCountryTbl masterCountryTbl) {
		this.masterCountryTbl = masterCountryTbl;
	}

	public MasterLanguageTbl getMasterLanguageTbl() {
		return this.masterLanguageTbl;
	}

	public void setMasterLanguageTbl(MasterLanguageTbl masterLanguageTbl) {
		this.masterLanguageTbl = masterLanguageTbl;
	}

	public String getServiceEntityCode() {
		return this.serviceEntityCode;
	}

	public void setServiceEntityCode(String serviceEntityCode) {
		this.serviceEntityCode = serviceEntityCode;
	}

	public String getServiceEntityDesc() {
		return this.serviceEntityDesc;
	}

	public void setServiceEntityDesc(String serviceEntityDesc) {
		this.serviceEntityDesc = serviceEntityDesc;
	}

	public String getHsno() {
		return this.hsno;
	}

	public void setHsno(String hsno) {
		this.hsno = hsno;
	}

	public String getStreet() {
		return this.street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getCity() {
		return this.city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getPincode() {
		return this.pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getPhone() {
		return this.phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getFax() {
		return this.fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Set getMasterProfitCenterTbls() {
		return this.masterProfitCenterTbls;
	}

	public void setMasterProfitCenterTbls(Set masterProfitCenterTbls) {
		this.masterProfitCenterTbls = masterProfitCenterTbls;
	}

	public Set getUserProfilesTbls() {
		return this.userProfilesTbls;
	}

	public void setUserProfilesTbls(Set userProfilesTbls) {
		this.userProfilesTbls = userProfilesTbls;
	}

	public Set getMasterControlAssgnmtTbls() {
		return this.masterControlAssgnmtTbls;
	}

	public void setMasterControlAssgnmtTbls(Set masterControlAssgnmtTbls) {
		this.masterControlAssgnmtTbls = masterControlAssgnmtTbls;
	}

	public Set getBedActivityAreaAssignmentTbls() {
		return this.bedActivityAreaAssignmentTbls;
	}

	public void setBedActivityAreaAssignmentTbls(
			Set bedActivityAreaAssignmentTbls) {
		this.bedActivityAreaAssignmentTbls = bedActivityAreaAssignmentTbls;
	}

	public Set getMasterMmfiIntegrationTbls() {
		return this.masterMmfiIntegrationTbls;
	}

	public void setMasterMmfiIntegrationTbls(Set masterMmfiIntegrationTbls) {
		this.masterMmfiIntegrationTbls = masterMmfiIntegrationTbls;
	}

	public Set getMasterDocumentTypeTbls() {
		return this.masterDocumentTypeTbls;
	}

	public void setMasterDocumentTypeTbls(Set masterDocumentTypeTbls) {
		this.masterDocumentTypeTbls = masterDocumentTypeTbls;
	}

	public Set getMasterCompanyFyAssgnmtTbls() {
		return this.masterCompanyFyAssgnmtTbls;
	}

	public void setMasterCompanyFyAssgnmtTbls(Set masterCompanyFyAssgnmtTbls) {
		this.masterCompanyFyAssgnmtTbls = masterCompanyFyAssgnmtTbls;
	}

	public Set getMasterCustomerFinTbls() {
		return this.masterCustomerFinTbls;
	}

	public void setMasterCustomerFinTbls(Set masterCustomerFinTbls) {
		this.masterCustomerFinTbls = masterCustomerFinTbls;
	}

	public Set getCostCenterAssignmentTbls() {
		return this.costCenterAssignmentTbls;
	}

	public void setCostCenterAssignmentTbls(Set costCenterAssignmentTbls) {
		this.costCenterAssignmentTbls = costCenterAssignmentTbls;
	}

	public Set getMasterCoaSeAssignmentTbls() {
		return this.masterCoaSeAssignmentTbls;
	}

	public void setMasterCoaSeAssignmentTbls(Set masterCoaSeAssignmentTbls) {
		this.masterCoaSeAssignmentTbls = masterCoaSeAssignmentTbls;
	}

	public Set getMasterVendorTbls() {
		return this.masterVendorTbls;
	}

	public void setMasterVendorTbls(Set masterVendorTbls) {
		this.masterVendorTbls = masterVendorTbls;
	}

	public Set getSeSalesorgAssgmntTbls() {
		return this.seSalesorgAssgmntTbls;
	}

	public void setSeSalesorgAssgmntTbls(Set seSalesorgAssgmntTbls) {
		this.seSalesorgAssgmntTbls = seSalesorgAssgmntTbls;
	}

	public Set getPurchaseUnitAssignmentTbls() {
		return this.purchaseUnitAssignmentTbls;
	}

	public void setPurchaseUnitAssignmentTbls(Set purchaseUnitAssignmentTbls) {
		this.purchaseUnitAssignmentTbls = purchaseUnitAssignmentTbls;
	}

	public Set getTransactionHeaderTbls() {
		return this.transactionHeaderTbls;
	}

	public void setTransactionHeaderTbls(Set transactionHeaderTbls) {
		this.transactionHeaderTbls = transactionHeaderTbls;
	}

	public Set getMasterControlAreaTbls() {
		return this.masterControlAreaTbls;
	}

	public void setMasterControlAreaTbls(Set masterControlAreaTbls) {
		this.masterControlAreaTbls = masterControlAreaTbls;
	}

	public Set getLocationSeAssignmentTbls() {
		return this.locationSeAssignmentTbls;
	}

	public void setLocationSeAssignmentTbls(Set locationSeAssignmentTbls) {
		this.locationSeAssignmentTbls = locationSeAssignmentTbls;
	}

	public Set getActivityAreaWardAssignmentTbls() {
		return this.activityAreaWardAssignmentTbls;
	}

	public void setActivityAreaWardAssignmentTbls(
			Set activityAreaWardAssignmentTbls) {
		this.activityAreaWardAssignmentTbls = activityAreaWardAssignmentTbls;
	}

	public Set getMasterAccountDeterminationTbls() {
		return this.masterAccountDeterminationTbls;
	}

	public void setMasterAccountDeterminationTbls(
			Set masterAccountDeterminationTbls) {
		this.masterAccountDeterminationTbls = masterAccountDeterminationTbls;
	}

	public Set getMasterGlAccountTbls() {
		return this.masterGlAccountTbls;
	}

	public void setMasterGlAccountTbls(Set masterGlAccountTbls) {
		this.masterGlAccountTbls = masterGlAccountTbls;
	}

	public Set getProfitCenterAssignmentTbls() {
		return this.profitCenterAssignmentTbls;
	}

	public void setProfitCenterAssignmentTbls(Set profitCenterAssignmentTbls) {
		this.profitCenterAssignmentTbls = profitCenterAssignmentTbls;
	}

	public Set getSeGroupAssignmentTbls() {
		return this.seGroupAssignmentTbls;
	}

	public void setSeGroupAssignmentTbls(Set seGroupAssignmentTbls) {
		this.seGroupAssignmentTbls = seGroupAssignmentTbls;
	}

	public Set getDepartmentDivisionAssignmentTbls() {
		return this.departmentDivisionAssignmentTbls;
	}

	public void setDepartmentDivisionAssignmentTbls(
			Set departmentDivisionAssignmentTbls) {
		this.departmentDivisionAssignmentTbls = departmentDivisionAssignmentTbls;
	}

	public Set getMasterMaterialServiceHeaderTbls() {
		return this.masterMaterialServiceHeaderTbls;
	}

	public void setMasterMaterialServiceHeaderTbls(
			Set masterMaterialServiceHeaderTbls) {
		this.masterMaterialServiceHeaderTbls = masterMaterialServiceHeaderTbls;
	}

	public Set getCcGlAccountAssignmentTbls() {
		return this.ccGlAccountAssignmentTbls;
	}

	public void setCcGlAccountAssignmentTbls(Set ccGlAccountAssignmentTbls) {
		this.ccGlAccountAssignmentTbls = ccGlAccountAssignmentTbls;
	}

	public Set getMovementTypeAssignmentTbls() {
		return this.movementTypeAssignmentTbls;
	}

	public void setMovementTypeAssignmentTbls(Set movementTypeAssignmentTbls) {
		this.movementTypeAssignmentTbls = movementTypeAssignmentTbls;
	}

	public Set getDocumentTransactionTbls() {
		return this.documentTransactionTbls;
	}

	public void setDocumentTransactionTbls(Set documentTransactionTbls) {
		this.documentTransactionTbls = documentTransactionTbls;
	}

	public Set getMasterDocumentTypeTbls_1() {
		return this.masterDocumentTypeTbls_1;
	}

	public void setMasterDocumentTypeTbls_1(Set masterDocumentTypeTbls_1) {
		this.masterDocumentTypeTbls_1 = masterDocumentTypeTbls_1;
	}

	public Set getRoleAssignmentHeaderTbls() {
		return this.roleAssignmentHeaderTbls;
	}

	public void setRoleAssignmentHeaderTbls(Set roleAssignmentHeaderTbls) {
		this.roleAssignmentHeaderTbls = roleAssignmentHeaderTbls;
	}

	public Set getMasterPayerPlanTbls() {
		return this.masterPayerPlanTbls;
	}

	public void setMasterPayerPlanTbls(Set masterPayerPlanTbls) {
		this.masterPayerPlanTbls = masterPayerPlanTbls;
	}
	public FormFile getTheFile() {
		return theFile;
	}
	public void setTheFile(FormFile theFile) {
		this.theFile = theFile;
	}
	
	
	

}