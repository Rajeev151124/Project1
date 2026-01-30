package com.cgsl.neura.utility;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.Format;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.metadata.ClassMetadata;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.cgsl.neura.bean.ABDMVitalsTbl;
import com.cgsl.neura.bean.AllergyDetailsTbl;
import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.BedChargesVO;
import com.cgsl.neura.bean.CssdStoreTbl;
import com.cgsl.neura.bean.DieticianWorklistTbl;
import com.cgsl.neura.bean.DischargeSummaryNewTbl;
import com.cgsl.neura.bean.DocCrossReferralTbl;
import com.cgsl.neura.bean.DrugsVo;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.FavouriteDrugsTbl;
import com.cgsl.neura.bean.FavouriteServicesTbl;
import com.cgsl.neura.bean.GoodsReceiveItemTbl;
import com.cgsl.neura.bean.IcdFavoritesTbl;
import com.cgsl.neura.bean.IndentIssueItemTbl;
import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.bean.IpdPackageHdrCustTbl;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.LabResultMcTbl;
import com.cgsl.neura.bean.LabSampleMcTbl;
import com.cgsl.neura.bean.MasterAccountDeterminationTbl;
import com.cgsl.neura.bean.MasterAllergenTbl;
import com.cgsl.neura.bean.MasterAllergyCategoryTbl;
import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.bean.MasterCareTypeTbl;
import com.cgsl.neura.bean.MasterContainerTypeTbl;
import com.cgsl.neura.bean.MasterDataTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDietTypeTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterMmfiIntegrationTbl;
import com.cgsl.neura.bean.MasterMoleculeTbl;
import com.cgsl.neura.bean.MasterPaymentTermsLineitemTbl;
import com.cgsl.neura.bean.MasterSpecimenSpTbl;
import com.cgsl.neura.bean.MasterSpecimenVolSpTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.MasterTestgroupTbl;
import com.cgsl.neura.bean.MasterUomTbl;
import com.cgsl.neura.bean.MaterialTransferIssueItemTbl;
import com.cgsl.neura.bean.MaterialTransferItemTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsFormOfDosageSpTbl;
import com.cgsl.neura.bean.MsLaboratorySpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsMaterialPackGroupSpTbl;
import com.cgsl.neura.bean.MsMaterialTypeSpTbl;
import com.cgsl.neura.bean.MsPcPlantAssgnSpTbl;
import com.cgsl.neura.bean.MsPriceControlTbl;
import com.cgsl.neura.bean.MsProfitCenterSpTbl;
import com.cgsl.neura.bean.MsStorageLocAssgnSpTbl;
import com.cgsl.neura.bean.MsValuationClassSpTbl;
import com.cgsl.neura.bean.NurseIpInstructionTbl;
import com.cgsl.neura.bean.OPFollowupConfigTbl;
import com.cgsl.neura.bean.PackageGroupTestTbl;
import com.cgsl.neura.bean.ParametersValueTbl;
import com.cgsl.neura.bean.PatientCheifComplaintsTbl;
import com.cgsl.neura.bean.PatientClinicalImagesTbl;
import com.cgsl.neura.bean.PatientClinicalRecordTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientFollowupAdviseTbl;
import com.cgsl.neura.bean.PatientGeneralExaminationTbl;
import com.cgsl.neura.bean.PatientMainMenuVO;
import com.cgsl.neura.bean.PatientPrescribeDrugsTbl;
import com.cgsl.neura.bean.PatientVitalsTbl;
import com.cgsl.neura.bean.PediatricImmunizationItemTbl;
import com.cgsl.neura.bean.PharStockIssueHeaderTbl;
import com.cgsl.neura.bean.PharmacyVO;
import com.cgsl.neura.bean.PricingComparisionVO;
import com.cgsl.neura.bean.PrintVO;
import com.cgsl.neura.bean.RadiologyPatientAcknowledgementTbl;
import com.cgsl.neura.bean.RadiologyPatientResultTbl;
import com.cgsl.neura.bean.RtdPackageHdrCustTbl;
import com.cgsl.neura.bean.RtdPackageHdrPatientTbl;
import com.cgsl.neura.bean.SapLogsTbl;
import com.cgsl.neura.bean.ShedulingDetailsTbl;
import com.cgsl.neura.bean.StockReturnItemTbl;
import com.cgsl.neura.bean.TeleConsultationTbl;
import com.cgsl.neura.bean.TurnAroundConsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.clinical.LabDAO;
import com.cgsl.neura.dao.UtilityDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.login.HibernateUtilReports;
import com.google.gson.JsonIOException;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.oned.Code128Writer;
/**
 * @author govindaraju.v
 *
 */
@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})

  public class Utility {
	org.apache.log4j.Logger log				=	Logger.getLogger(Utility.class);
	private static Utility instance = null;	
	private static final UtilityDAO dao;
	Hashtable ht = null;
	public static Utility getInstance() {
		if (instance == null) {
			instance = new Utility();
		}
		return instance;
	}
	static {
		dao=UtilityDAO.getInstance();
	}
	
	
	/**
     * @param Update object into table .
     * @return boolean.
     */
	
	public boolean updateValue(Object bean) {
	    boolean flag = false; 
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    try {
	        session.beginTransaction();
	        session.update(bean);  // Use update instead of merge
	        session.getTransaction().commit();
	        flag = true;
	    } catch(Exception e) {
	        printStackTraceMessage(e);
	        log.error(e);
	        session.getTransaction().rollback();
	    } finally {
	        if (session.isOpen()) {
	            session.close();
	        }
	    }
	    return flag;
	}
	
	public boolean update(Object bean) {
		boolean flag 		= 	false; 
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.merge(bean);
			session.getTransaction().commit();
			flag 				= 	true;
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return flag;
	}
	public boolean updateWithOutCommit(Object bean,Session currentSession) {
		boolean flag = false;
		try {
			currentSession.merge(bean);
			flag = true;
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			flag = false;
			currentSession.getTransaction().rollback();
		}
		return flag;
	}
	/**
     * @param Get values form table for View change history .
     * @return ArrayList.
     * @author Jayasree.Y
     */	
	public ArrayList getValuesByTableName(String tableName,Object[] bean,ClassMetadata hibernateMetadata) {
		ArrayList tableList		=	new ArrayList();	
		try{
			tableList 			= 	dao.getTableDetails(tableName,bean,hibernateMetadata);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return tableList;
	}
	
	
	/**
     * @return getting Country id and desc in HashTable .
     */
	public Hashtable getCountriesList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("countryId","countryDesc","MasterCountryTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @return getting insurance id and desc in HashTable .
     */
	public Hashtable getPayerInsuranceCompanyList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNameStr("payerInsuranceCode","payerInsuranceDesc","MasterPayerInsuranceTbl","","","",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getInsuranceCompanyListByPayer(String payerId) {
		try {
			ht 					=	dao.getMasterTableIdsAndNameStrGroupBy("masterPayerInsuranceTbl.payerInsuranceCode","masterPayerInsuranceTbl.payerInsuranceDesc","PayerTariffAssgnTbl","msCustomerSpTblByCustomerSpCode.customerSpCode",payerId,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	
	public Hashtable getCountriesListForPatReg() {
		try {
			ht 					=	dao.getCountriesListForPatReg();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getStatesListForPatReg(String cntryID) {
		try {
			ht 					=	dao.getStatesListForPatReg(cntryID);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc of states using HashTable by passing country id .
     * @return getting State id and desc in HashTable by using CountryId.
     */
	public Hashtable getStatesListByCountry(Integer countryId) {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("stateId","stateDesc","MasterStateTbl","masterCountryTbl.countryId",countryId,"",0);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/*New Code added*/
	public Hashtable getDepartmentListfromGroup(Integer materialGroupSpId) {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("deptId","departmentDesc","MasterDepartmentTbl","masterMaterialGroupSpTbl.materialGroupSpId",materialGroupSpId,"",0);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public Hashtable getSurgeonListByDept(Integer deptId) {
		try {
			ht 					=	dao.getSurgeonListByDept(deptId);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getAnesthesiologistListByDept(Integer deptId) {
		try {
			ht 					=	dao.getAnesthesiologistListByDept(deptId);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	//vijay kuamr M
	public Hashtable getEmployeListByDept(Integer deptId) {
		try {
			ht 					=	dao.getAllEmployeeList(deptId);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	//vijay kuamr M
	public Hashtable getAllLabParamList(Integer testId) {
		try {
			ht 					=	dao.getLabParamList(testId);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getSurgeonListForOT() {
		
		try {
			ht 					=	dao.getSurgeonListForOT();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getAnesthesiologistListForOT() {
		try {
			ht 					=	dao.getAnesthesiologistListForOT();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc of states using HashTable by passing serviceEntity id .
     * @return getting glAccount id and glAccount in HashTable by using CountryId.
     */
	public Hashtable getGlAccountListByServiceEntity(Integer serviceEntityId) {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("glAccountId","glAccountLongDesc","MasterGlAccountTbl","masterServiceEntityTbl.serviceEntityId",serviceEntityId,"",0);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     */
	public Hashtable getLanguageList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("languageId","languageDesc","MasterLanguageTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     */
	public Hashtable getCurrencyList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("currencyId","currencyDesc","MasterCurrencyTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @return getting Country id and desc in HashTable .
     * Author--Jayasree.Y
     * Modified by Vijaya Kumar
     */
	//Method Arguments changed as follows serviceMaterialTypeId-materialTypeSpId,serviceMaterialTypeDesc-materialTypeSpDesc,MasterServiceMaterialTypeTbl-MsMaterialTypeSpTbl
	public Hashtable getServiceMaterialTypeList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("materialTypeSpId","materialTypeSpDesc","MsMaterialTypeSpTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @return getting Country id and desc in HashTable .
     * Author--Jayasree.Y
     */
	public Hashtable getServiceMaterialGroupList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("serviceMaterialGroupId","serviceMaterialGroupDesc","MasterServiceMaterialGroupTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @return getting Country id and desc in HashTable .
     * Author--Jayasree.Y
     * Modified by Akshat
     */
	public Hashtable getServiceMaterialGroupListForOT() {
		try {
			ht 						=	dao.getMasterTableIdsAndNamesForOT("billHeadsId","billHeadsDesc","MasterBillHeadsTbl");
			
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}	
	
	//newly added by ramu
	public Hashtable getServiceMaterialGroupListForOT1() {
		try {
			ht 						=	dao.getMasterTableIdsAndNamesForOT1("billHeadsCode","billHeadsDesc","MasterBillHeadsTbl");
			
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @return getting Country id and desc in HashTable .
     * Author--Jayasree.Y
     */
	public Hashtable getVolumeUnitList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("volumeUnitId","volumeUnitDesc","MasterVolumeUnitTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @return getting Country id and desc in HashTable .
     * Author--Jayasree.Y
     */
	public Hashtable getWeightUnitList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("weightUnitId","weightUnitDesc","MasterWeightUnitTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}	
	/**
     * @param getting id and desc using HashTable method .
     *  Author--Jayasree.Y
     * @return List.
     */
	public Hashtable getPostingPeriodVariantList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("postingPeriodVariantId","postingPeriodVariantCodeDesc","MasterPostingPeriodVariantTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}	
	/**
     * @param Get values form table for Assignment view change history .
     * @return List.Jayasree.Y
     */	
	public ArrayList getValuesByTableNameForAssignment(String tableName,ArrayList objectList,ClassMetadata hibernateMetadata){
		ArrayList tableList		=	new ArrayList();	
		try{
			tableList 			= 	dao.getTableDetailsForAssignment(tableName,objectList,hibernateMetadata);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return tableList;
	} 
	
	//added method for PayerType
	//author: uday shankar
	//Dt: 28-09-2015
	
	public String getPatientPayerType(String patientId, String episodeId){
		String payer= "";
		try{
			payer = dao.getPatientPayerType(patientId, episodeId);
			
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return payer;
	}
	
	
	/**
     * @param getting desc from Id .
     * @return String.
     */
	public String getQuestionFromID(Integer questionId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("questionId","questionDesc","MasterSecurityQuestionTbl",questionId);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}

	public String getStateDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("stateId","stateDesc","MasterStateTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getCountryDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("countryId","countryDesc","MasterCountryTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getLanguageDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("languageId","languageDesc","MasterLanguageTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getCurrencyDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("currencyId","currencyDesc","MasterCurrencyTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getTitleDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("titleId","titleDesc","MasterTitleTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getGLAccountDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("glAccountId","glAccountLongDesc","MasterGlAccountTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getCostCenterHierarchyDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("costCenterHierarchyId","costCenterHierarchyDesc","MasterCostCenterHierarchyTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getProfitCenterDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("profitCenterId","profitCenterShortDesc","MasterProfitCenterTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getPurchaseUnitDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("purchaseUnitId","purchaseUnitDesc","MasterPurchaseUnitTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getBankDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("bankId","bankName","MasterBankTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getPaymentTermsDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("masterPaymentTermsHeaderTbl.paymentTermsId","paymentTermsDesc","MasterPaymentTermsLineitemTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getBuyingGroupDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("buyingGroupId","buyingGroupDesc","MasterBuyingGroupTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getCustomerGroupDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("customerGroupId","customerGroupDesc","MasterCustomerGroupTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getEquipmentTypeDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("equipmentTypeId","equipmentTypeDesc","MasterEquipmentTypeTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getABCIndicatorDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("abcIndicatorId","abcIndicatorDesc","MasterAbcIndicatorTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getCostComponentStuctureDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("costComponentStructureId","costComponentStructureDesc","MasterCostComponentStructureTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	public String getAccountTypeDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("accountTypeId","accountTypeDesc","MasterAccountTypeTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	/**
     * @param getting desc from Id .
     * @return String.
     */
	public String getEmpNameFromEmpId(Integer empId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("employeeId","firstName","EmpDetailsTbl",empId);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	/**
     * @param getting desc from Id .
     * @return String.
     */
	public String getDivisionNameFromDivisionId(Integer divId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("divisionId","divisionDesc","MasterDivisionTbl",divId);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	/**
     * @param getting desc from Id .
     * @return String.
     */
	public String getDocumentTypeNameFromId(Integer docId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("documentTypeId","documentTypeDesc","MasterDocumentTypeTbl",docId);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	/**
     * @param getting desc from Id .
     * @return String.
     */
	public String getTransactionTypeNameFromId(Integer tranId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("transactionTypeId","transactionTypeDesc","MasterTransactionTypesTbl",tranId);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	/**
     * @param getting desc from Id .
     * @return String.
     */
	public String getDepartmentNameFromDepartmentId(Integer depId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("deptId","departmentDesc","MasterDepartmentTbl",depId);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	/**
     * @param getting desc from Id .
     * @return String.
     */
	public String getLocationNameFromLocationId(Integer locId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("locationId","locationDesc","MasterLocationTbl",locId);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     */
	public Hashtable getSecurityQuestionList(){
		Integer emptyIntegerValue		=	0;
		String emptyStringValue			=	"";
		Hashtable ht=null;
		try{
			ht 							=	dao.getMasterTableIdsAndNames("questionId","questionDesc","MasterSecurityQuestionTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     */
	public Hashtable getEmployeeList() {
		Hashtable ht 					= 	null;
		try {
			ht = dao.getEmployeeIdsAndFullName();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Anil Kumar.T
     */
	public Hashtable getUOMList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("uomId","uomDesc","MasterUomTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Anil Kumar.T
     */
	public Hashtable getSubHeadingList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("subPanelId","description","MasterSubPanelTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Anil Kumar.T
     */
	public Hashtable getMaterialSPList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue			=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNameStr("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl","deleteFlag","0",emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * @param patientId
	 * @return episode Details
	 */
	public EpisodeDetailsTbl getEpisodeDetailsByPatientId(String patientId,String episodeId){
		EpisodeDetailsTbl epd			=	new EpisodeDetailsTbl();
		try{
			epd							=	dao.getEpisodeDetailsByPatientId(patientId,episodeId);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return epd;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Anil Kumar.T
     */
	public Hashtable getMaterialSPListForIPDPackageOnly() {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByStringAndThreeStringCriteria("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl","","","masterBillHeadsTbl","5","deleteFlag","0");
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public Hashtable getMaterialSPListForRTDPackageOnly() {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByStringAndStringCriteria("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl","","","masterBillHeadsTbl.billHeadsId","13");
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Anil Kumar.T
     */
	public Hashtable getMaterialSPListForInvestAndOthersOnly() {
		Hashtable ht 					= 	null;
		try {
			//ht 							=	dao.getMasterTableIdsAndNameStrAndInFun("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl","mtposMara","LEIS' ,'ZER1','ZERL','ZLEI");//'LEIS' ,'ZER1','ZERL','ZLEI'
			ht 							=	dao.getMasterTableIdsAndNameByTwoStrAndInFun("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl","mtposMara","LEIS' ,'ZER1','ZERL','ZLEI","deleteFlag","0");//'LEIS' ,'ZER1','ZERL','ZLEI'
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public Hashtable getMaterialSPListForInvestAndPharmacyOnly() {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNameByTwoStrAndInFun("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl","mtposMara","LEIS' ,'NORM','ZER1','ZERL','ZLEI","deleteFlag","0");//'LEIS' ,'ZER1','ZERL','ZLEI'
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Anil Kumar.T
     */
	public Hashtable getMasterCategoryList() {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("categoryId","categoryDesc","MasterCategoryTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Anil Kumar.T
     */
	public Hashtable getLabUOMList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("uomId","uomDesc","MasterUomLabTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Govindaraju V
     */
	public Hashtable getMasterSpUOMList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("uomSpId","uomSpDesc","MasterUomSpTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Anil Kumar.T
     */
	public Hashtable getPurchaseUnitList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("purchaseUnitId","purchaseUnitDesc","MasterPurchaseUnitTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Anil Kumar.T
     */
	public Hashtable getGLAccountList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("glAccountId","glAccountLongDesc","MasterGlAccountTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Akshat Agrawal
     */
	public Hashtable getGlAccountSp() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("glAccountSpId","glAccountSpDesc","MsGlAccountSpTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Anil Kumar.T
     */
	public Hashtable getCostComponentList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("costComponentId","costComponentDesc","MasterCostComponentTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Anil Kumar.T
     */
	public Hashtable getCostComponentStructureList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("costComponentStructureId","costComponentStructureDesc","MasterCostComponentStructureTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
    */
	public Hashtable getDepartmentList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("deptId","departmentDesc","MasterDepartmentTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
    */
	public Hashtable getDepartmentListByCondition() {
		Hashtable ht 					= 	null;
		try {
			ht = dao.getDepartmentListByCondition();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public Hashtable getDepartmentListForRoster() {
		Hashtable ht 					= 	null;
		try {
			ht = dao.getDepartmentListForRoster();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
    */
	public ArrayList getGenericNameFromMaterials() {
		ArrayList list 	= 	null;
		try {
			list = dao.getGenericNameFromMaterials();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return list;
	}
	/**
     * @param getting id and desc of states using HashTable by passing country id .
     * @return List.
     */
	public Hashtable getLocationsListByServiceEntity(Integer serviceEntityId) {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("masterLocationTbl.locationId","masterLocationTbl.locationDesc","LocationSeAssignmentTbl","masterServiceEntityTbl.serviceEntityId",serviceEntityId,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc of states using HashTable by passing country id .
     * @return List.
     */
	public Hashtable getcustomerGpTOcustomer(String cGp) {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNameStr("customerId","customerDesc","MasterCustomerTbl","masterCustomerGroupTbl.customerGroupId",cGp,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc of states using HashTable by passing country id .
     * @return List.
     */
	public Hashtable getServiceToPurchase(Integer serEty) {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("masterPurchaseUnitTbl.purchaseUnitId","masterPurchaseUnitTbl.purchaseUnitDesc","PurchaseUnitAssignmentTbl","masterServiceEntityTbl.serviceEntityId",serEty,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc of states using HashTable by passing location id .
     * @return List.
     */
	public Hashtable getDivisionsListByLocation(String locationId) {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Integer id =0;
		if(locationId!=null && !locationId.equals("") && !locationId.equals("Select"))
			id = Integer.parseInt(locationId);

		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("masterDivisionTbl.divisionId","masterDivisionTbl.divisionDesc","DivisionLocationAssignmentTbl","masterLocationTbl.locationId",id,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     */
	public Hashtable getBedList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("bedId","bedName","MasterBedTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     */
	public Hashtable getBedCodeList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("bedId","bedCode","MasterBedTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc of states using HashTable by passing country id .
     * @return List.
     */
	public Hashtable getTitleListForWard(Integer titleId) {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("titleId","titleDesc","MasterTitleTbl","isForStore",titleId,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
     * @param sending mail method .
     * @return void.
     */
	public  void sendMail(String email,String msg){
		/*Properties mailproperties  = new Properties(); 
		InputStream inStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("MailProperties.properties");
		try {     
				mailproperties.load(inStream);   
		} catch (IOException e) {    
			printStackTraceMessage(e);
			log.error(e);     
		} 
		//NumberFormat nformatter = new DecimalFormat("#0.00");
		Transport transport = null;
	    String to = email; 					// Recipient's email ID needs to be mentioned.
	    String from   = mailproperties.getProperty("from");
	    String host	  = mailproperties.getProperty("host");	    // Assuming you are sending email from host
	    Properties properties = System.getProperties();	// Get system properties
	    int portNumber=25;
	    
	    
	    
	    
	    
	    properties.put("mail.smtp.host", mailproperties.getProperty("serverhost"));
	    properties.put("mail.smtp.auth", mailproperties.getProperty("serverauth"));
	    properties.put("mail.server.port", mailproperties.getProperty("serverport"));
	    properties.put("username",mailproperties.getProperty("serverusername"));
	    properties.put("password",mailproperties.getProperty("serverpassword"));
	    javax.mail.Session session1 = javax.mail.Session.getDefaultInstance(properties, null); 	    // Get the default Session object.
	    try {
	    	transport = session1.getTransport("smtp");
			String username = "neura@cgslimited.com";
		    String password = "neura@2";
		    transport.connect(host,portNumber,username,password);
		}catch (Exception e1) {
			e1.printStackTrace();
		}
	    try{
	        MimeMessage message = new MimeMessage(session1);  // Create a default MimeMessage object.
	        message.setFrom(new InternetAddress(from));  // Set From: header field of the header.
	        message.addRecipient(Message.RecipientType.TO, new InternetAddress(to));  // Set To: header field of the header.
	        message.setSubject("Details");  // Set Subject: header field
	        message.setSentDate(new Date());   // Now set the actual message
	        MimeBodyPart messagePart = new MimeBodyPart();  
	        Multipart multipart = new MimeMultipart();
	     	multipart.addBodyPart(messagePart);
	     	message.setContent(multipart);
	        messagePart.setContent(msg,"text/html"); 
	        transport.sendMessage(message, message.getAllRecipients());
	       	
	    }catch (Exception mex) {
	    	printStackTraceMessage(mex);
			log.error(mex);
	    }*/
	}
	/**
     * @param sending sms method .
     * @return void.
     */
	public void smsMethod(String mobile,String msg) {
		try {
			String urlMsg = "";
			String mobileno = "";
	    	if(mobile != null) {
	    		mobileno	 =  	mobile;
		        urlMsg =msg.replaceAll(" ","%20");
	    	}
	    	
	    	Properties mailproperties  = new Properties(); 
	    	InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");
	    	try {     
	    		mailproperties.load(inStream);   
	    	} catch (IOException e) {    
	    		printStackTraceMessage(e);
				log.error(e);
			} 
			String smsUrl   = mailproperties.getProperty("url");
		    try { 	
		    //	URL u = new URL(smsUrl+mobileno+"&message=" +urlMsg+"&entityId=1701159827736754941&templateId=");
		    	URL u 	=	new URL(smsUrl+"&msg="+urlMsg+"&send_to="+mobileno);
		    	u.openStream(); 
		    }catch (MalformedURLException mue) {
			      log.error(mue);
		    } catch (IOException ioe) {
		    	log.error(ioe);
		    } finally { } // end of 'finally' clause	       			       
	    } catch (Exception e) {
	    	printStackTraceMessage(e);
			log.error(e);
	    }
   }
	
	/** ramesh
     * @param saving object into table .
     * @return boolean.
     */
	public boolean save(Object bean) {
		boolean flag 					= 	false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.save(bean);
			session.getTransaction().commit();
			flag 						= 	true;
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
            session.getTransaction().rollback();			
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	/** Rama krishna
     * @param saving object into table .
     * @return boolean.
     */
	public boolean saveMM(MsMatServiceHeaderSpTbl bean) throws SQLException {
		SapLogsTbl s = null;
		boolean flag 					= 	false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
	
			session.beginTransaction();	
			session.merge(bean);
			session.getTransaction().commit();
			
			flag 						= 	true;
		} catch (Exception ex) {  
			printStackTraceMessage(ex);
			log.error(ex);
                 try { 
                	 
                     if (session.getTransaction().isActive()) {  
                         log.debug("Trying to rollback database transaction after exception");  
                         session.getTransaction().rollback();  
                         if(!flag){
                        	 s = new SapLogsTbl();
                        	 s.setUniqueId(bean.getMaterialServiceSpId());
                        	 s.setMessage(ex.getMessage());
                        	 session.save(s);
                        	 
             			}
                         
                     }  
                 } catch (Exception rbEx) {  
                     log.error("Could not rollback transaction after exception!", rbEx);  
                 }  
             }
    	finally{
			 if(session.isOpen()){session.close();}
		}
		return flag;
	}
	public boolean saveWithOutCommit(Object bean,Session currentSession) {
		boolean flag = 	false;
		try {
			currentSession.save(bean);
			flag = true;
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			flag = false;
			currentSession.getTransaction().rollback();	
		}
		return flag;
	}
	/** Akshat
     * @param delete records from table .
     * @return boolean.
     */
	public boolean deleteTable(String table) {
	
		boolean flag 					= 	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.createQuery("delete from "+table).executeUpdate();
			session.getTransaction().commit();
			flag 						= 	true;
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	/**
	 * getting user id and Name in Hashtable
     * @return 
     */
	public ArrayList<String> getUsersListWhileLogin() {
		ArrayList<String> list	= 	null;
		try {
			list	 			=	dao.getUsersListWhileLogin();
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return list; 
	}
	
	/** Akshat
     * @param delete records from table .
     * @return boolean.
     */
	public boolean deleteFromTable(String table,String column1,String ids,Integer id) {
	
		boolean flag 					= 	false;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			StringBuffer query			=	new StringBuffer("delete from "+table);
			if(column1!=null && !column1.equals("") && ids!=null && !ids.equals("")){
				query.append(" where "+column1+"='"+ids+"'" );
			}
			if(id!=null && id!=0){
				query.append(" where "+column1+"="+id+" " );
			}
			session.createQuery(query.toString()).executeUpdate();
			session.getTransaction().commit();
			flag 						= 	true;
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	public Integer saveForID(Object bean) {
		Integer id = null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			id = (Integer)session.save(bean);
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return id;
	}
	public Integer updateForID(Object bean) {
		Integer id = null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			id = (Integer)session.save(bean);
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return id;
	}	
	
	/**
     * @param Insert Updated values into Audit Table object into table .
     * @return ArrayList.
     *  @ Author Jayasree.Y
     */
	public void updateAudit(AuditHeaderConfigTbl audit,ArrayList auditList,HttpServletRequest request, String tbl){
		try{			
			dao.getupdateAudit(audit,auditList,request,tbl);
		}catch(Exception e){
			log.error(e);
		}
	}	

	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	
	public ArrayList search(String tableName) {
		ArrayList list						=	 null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" from  "+tableName ).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	
	public ArrayList searchOpenOPDEpisode(String term) {
		ArrayList list						=	 null;		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" from  EpisodeDetailsTbl e where e.episodeType in ('opd','hlck','proc')  and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.episodeId) like '%"+term+"%')) " ).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	
	public ArrayList searchEpisodeForClosureOrReopen(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" select e.episodeId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.patientId,e.status,e.generatedDate,(select concat(' ',concat(emp.firstName,concat(' ',emp.lastName))) from EmpDetailsTbl emp where emp.employeeId=e.empDetailsTbl.employeeId) from  EpisodeDetailsTbl e where e.episodeType in ('opd','hlck','proc','diag','tc')  and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.episodeId) like '%"+term+"%')) order by e.episodeId desc" ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	
	public ArrayList searchAllEpisodesForPatient(String term,String PatientId) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
		    list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.episodeId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.patientId,e.status from  EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"+PatientId+"'  and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.episodeId) like '%"+term+"%')) " ).setMaxResults(40).list();
	        session.getTransaction().commit();
	   }catch(Exception e){
		   printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	
	public ArrayList searchPatientNoEncounter(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			
			session.beginTransaction();	
			String qry = "select e.patientId,concat(' ',e.firstName,concat(' ',e.lastName)),e.masterGenderTbl.genderDesc," +
					 " e.masterGenderTbl.genderId,e.dob,e.mobile,e.masterPatientcategoryTbl.patientCategoryDesc,e.masterInterPatCategoryTbl.interPatCategoryPer," +
					 " e.patientCategoryDesc, e.patientStatus, e.remarks,e.isMigreated,(select p.masterPatientSourceTbl.patientSourceDesc from PatientDetailsTbl p " +
					 " where p.patientId=e.patientId),concat(' ',concat(e.corrHsno,concat(' , ',e.corrStreet),concat(' , ',e.corrCity))),e.fatherName,e.motherName,e.spouseName from  PatientDetailsTbl e where" +
					 " ((UPPER(e.patientId) like '%"+term+"%') or (UPPER(e.firstName) like '%"+term+"%') or (UPPER(e.lastName) like '%"+term+"%')   or (UPPER(e.mobile) like '%"+term+"%')) " ;
			list 						=    (ArrayList)session.createQuery(qry).setMaxResults(50).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	
	public ArrayList searchPatient(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select  e.patientId,concat(' ',concat(e.firstName,concat(' ',e.lastName))),e.masterGenderTbl.genderDesc,e.masterGenderTbl.genderId,e.dob,e.mobile,(select p.masterPatientSourceTbl.patientSourceDesc from PatientDetailsTbl p where p.patientId=e.patientId),e.masterInterPatCategoryTbl.interPatCategoryPer from  PatientDetailsTbl e where ((UPPER(e.patientId) like '%"+term+"%') or (UPPER(e.firstName) like '%"+term+"%') or (UPPER(e.lastName) like '%"+term+"%')   or (UPPER(e.mobile) like '%"+term+"%')) " ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	
	public ArrayList searchPatientForGeneralSchedule(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.patientId,concat(' ',concat(e.firstName,concat(' ',e.lastName))),e.masterGenderTbl.genderDesc,e.masterGenderTbl.genderId,e.dob,e.mobile,(select p.masterPatientSourceTbl.patientSourceDesc from PatientDetailsTbl p where p.patientId=e.patientId),e.masterInterPatCategoryTbl.interPatCategoryPer from  PatientDetailsTbl e where e.patientId not like 'XT%' and (UPPER(e.patientId) like '%"+term+"%') or (UPPER(e.firstName) like '%"+term+"%') or (UPPER(e.lastName) like '%"+term+"%')  or (UPPER(e.mobile) like '%"+term+"%') " ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	//used for 2 methods(searchPatientFromRegisteration and searchPatientForRetailPharmacy)
	public ArrayList searchPatientFromRegisteration(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.patientId,concat(' ',concat(e.firstName,concat(' ',e.lastName))),e.masterGenderTbl.genderDesc,e.masterGenderTbl.genderId,e.dob,e.mobile,(select p.masterPatientSourceTbl.patientSourceDesc from PatientDetailsTbl p where p.patientId=e.patientId),e.masterInterPatCategoryTbl.interPatCategoryPer from  PatientDetailsTbl e where (UPPER(e.patientId) like '%"+term+"%') or (UPPER(e.firstName) like '%"+term+"%') or (UPPER(e.lastName) like '%"+term+"%')  or (UPPER(e.mobile) like '%"+term+"%') " ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	//Added for omega
	public ArrayList searchPatientFromRegisterationWithFullName(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.patientId,e.firstName,e.lastName,e.masterGenderTbl.genderDesc,e.masterGenderTbl.genderId,e.dob,e.mobile,(select p.masterPatientSourceTbl.patientSourceDesc from PatientDetailsTbl p where p.patientId=e.patientId),e.masterInterPatCategoryTbl.interPatCategoryPer from  PatientDetailsTbl e where (UPPER(e.patientId) like '%"+term+"%') or (UPPER(e.firstName) like '%"+term+"%') or (UPPER(e.lastName) like '%"+term+"%')  or (UPPER(e.mobile) like '%"+term+"%') " ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	
	//Rahiman IP Pharmacy billing start here 
	
	public ArrayList searchPatientForIpPharmacyWithDetails(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,e.episodeId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.episodeType in ('ipd','dac','emg') and e.status='open'),(select ep.masterPatientSourceTbl.patientSourceDesc from PatientDetailsTbl ep where ep.patientId=e.patientDetailsTbl.patientId and e.episodeType in ('ipd','dac','emg') and e.status='open'),e.patientDetailsTbl.masterInterPatCategoryTbl.interPatCategoryPer,e.empDetailsTbl.employeeId,e.empDetailsTbl.firstName,e.empDetailsTbl.middleName,e.empDetailsTbl.lastName, e.masterDepartmentTbl.departmentDesc from  EpisodeDetailsTbl e where e.episodeType in ('ipd','dac','emg') and e.status='open' and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.episodeId) like '%"+term+"%')) " ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//Rahiman IP pharmacy billing end here
	
	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	
	public ArrayList searchPatientForDischargeChecklist(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.episodeId,e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.episodeType in ('ipd','dac') and e.status='close') from EpisodeDetailsTbl e where e.episodeType in ('ipd','dac') and e.status='close' and e.episodeId not in (select d.episodeDetailsTbl.episodeId from DischargeCheckListTbl d) and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.episodeId) like '%"+term+"%')) " ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	
	public ArrayList searchPatientWithIPDTypeOpenEncounters(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,e.episodeId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.episodeType in ('ipd','dac') and e.status='open'),(select ep.masterPatientSourceTbl.patientSourceDesc from PatientDetailsTbl ep where ep.patientId=e.patientDetailsTbl.patientId and e.episodeType in ('ipd','dac') and e.status='open'),e.patientDetailsTbl.masterInterPatCategoryTbl.interPatCategoryPer  from  EpisodeDetailsTbl e where e.episodeType in ('ipd','dac') and e.status='open' and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.episodeId) like '%"+term+"%')) " ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	//for autocomplete manager
	public ArrayList searchPatientsByNursingId(String term ,int nursingId) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" select b.patientDetailsTbl.patientId,concat(' ',b.patientDetailsTbl.firstName,concat(' ',b.patientDetailsTbl.lastName)),b.masterRateTypeTbl.rateTypeDesc,b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,b.episodeDetailsTbl.episodeId from "
					+ " BookBedTbl b where b.masterBedTbl.nursingCategoryTbl.nursingCategoryAssgnId='"+nursingId+"' and"
							+ "((b.patientDetailsTbl.patientId  like '%"+term+"%') or"
									+ " (UPPER(b.patientDetailsTbl.firstName ) like '%"+term+"%') or"
					+ " (UPPER(b.patientDetailsTbl.lastName ) like '%"+term+"%')   or"
					+ " (UPPER(b.masterBedTbl.bedName ) like '%"+term+"%')"
							+ ")" ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	/**
     * @param Search object into table .
     * @return Drugs from MsMatServiceHeaderSpTbl.
     */
	public ArrayList searchDrugs() {
		ArrayList list						=	 null;		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" from MsMatServiceHeaderSpTbl e where e.masterBillHeadsTbl.billHeadsCode='Z5' and e.deleteFlag='0' " ).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//for IPD and OPD drugs search with generic Name
	public ArrayList searchIpdOpdDrugs(String genericName,String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.materialServiceSpId,e.materialDesc,e.basicMaterialDesc from MsMatServiceHeaderSpTbl e where e.masterBillHeadsTbl.billHeadsCode='Z5' and e.deleteFlag='0' and e.basicMaterialDesc='"+genericName+"' and ((UPPER(e.materialDesc) like '%"+term+"%') or (UPPER(e.basicMaterialDesc) like '"+term+"%'))").list();
			session.getTransaction().commit();
		   }catch(Exception e){
			   printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				 if(session.isOpen()){session.close();}
			}
		return list;
	}
	
	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	//for autocomplete manager
	public ArrayList searchStatusOpen(String term) {
		ArrayList list						=	 null;		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" select e.patientDetailsTbl.patientId,e.episodeId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId) from  EpisodeDetailsTbl e where ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%')) " ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//for autocomplete manager
	public ArrayList searchPatientForRetailPharmacy(String term) {
		ArrayList list					=	 null;		
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" from  EpisodeDetailsTbl e where NVL(e.status,'open')='open' and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+term+"%')  or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%')) " ).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	//for autocomplete manager
	public ArrayList searchStatusOpen1(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.status='open'),e.episodeId,e.episodeType,e.status,e.generatedDate,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc from  EpisodeDetailsTbl e where ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%'))  and  e.episodeType in ('hlck','opd','proc','ipd','dac','tc') and status='open' order by e.generatedDate" ).setMaxResults(40).list();  
			
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	//added for omega
	//for autocomplete manager
		public ArrayList searchStatusOpenForMD(String term) {
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.status='open'),e.episodeId,e.episodeType,e.status,e.generatedDate,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc from  EpisodeDetailsTbl e where ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%')) and e.episodeType in ('ipd','dac') and status='open' order by e.generatedDate" ).setMaxResults(40).list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return list;
		}
	public ArrayList searchStatusOpen1Rt(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.status='open'),e.episodeId,e.episodeType,e.status,e.generatedDate,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc from  EpisodeDetailsTbl e where ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%')) and e.episodeType='rtd' and status='open' order by e.generatedDate" ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	//added method for RT
	//uday
	public ArrayList searchStatusOpenRt(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.status='open'),e.episodeId,e.episodeType,e.status,e.generatedDate,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc from  EpisodeDetailsTbl e where ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%')) and e.episodeType='rtd' and status='open' order by e.generatedDate" ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//for fecthing closed methods
	public ArrayList searchStatusClosed(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.status='close'),e.episodeId,e.episodeType,e.status,e.generatedDate from  EpisodeDetailsTbl e where ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%'))) and status='close' order by e.generatedDate" ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	//yamini
	public ArrayList<Object[]> searchRadiotheraphyNoForAutoComplete(String term) {
	    ArrayList<Object[]> list = new ArrayList<>();
	    Session session = HibernateUtil.getSessionFactory().openSession();

	    try {
	        session.beginTransaction();
	        list = (ArrayList<Object[]>) session.createQuery(
	            "SELECT e.patientDetailsTbl.rtNo, " +
	            "CONCAT(e.patientDetailsTbl.firstName, ' ', e.patientDetailsTbl.lastName), " +
	            "e.episodeDetailsTbl.episodeId, " +
	            "e.orderId " +
	            "FROM EpisodeServiceRenderedTbl e " +
	            "WHERE (UPPER(e.patientDetailsTbl.rtNo) LIKE :term OR " +
	            "UPPER(e.patientDetailsTbl.firstName) LIKE :term OR " +
	            "UPPER(e.patientDetailsTbl.lastName) LIKE :term OR " +
	            "UPPER(e.episodeDetailsTbl.episodeId) LIKE :term) " +
	            "AND e.episodeDetailsTbl.status = 'open' " +
	            "ORDER BY e.episodeDetailsTbl.generatedDate"
	        )
	        .setParameter("term", "%" + term.toUpperCase() + "%")
	        .setMaxResults(40)  
	        .list();

	        session.getTransaction().commit();
	    } catch (Exception e) {
	        e.printStackTrace();
	        session.getTransaction().rollback();
	    } finally {
	        if (session.isOpen()) {
	            session.close();
	        }
	    }

	    return list;
	}

	//for Autocomplete radiotheraphyNo
	
	public ArrayList searchRadiotheraphyId(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list						=(ArrayList)session.createQuery("select e.patientDetailsTbl.rtNo,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.episodeDetailsTbl.status='open'),e.episodeDetailsTbl.episodeId,e.episodeDetailsTbl.episodeType,e.episodeDetailsTbl.status,e.episodeDetailsTbl.generatedDate,e.orderId from  EpisodeServiceRenderedTbl e where ((UPPER(e.patientDetailsTbl.rtNo) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+term+"%'))) and status='open' order by e.episodeDetailsTbl.generatedDate" ).setMaxResults(40).list();				
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	

	public ArrayList searchOpenEpisodeForModifyScreen(String term) {
		
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
		//	list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select ep.mobile from PatientDetailsTbl ep where ep.patientId=e.patientDetailsTbl.patientId and e.status='open'),e.episodeId,e.episodeType,e.status,e.generatedDate from  EpisodeDetailsTbl e where ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%')  or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%')) and status='open' and e.episodeType in ('ipd','dac','emg','opd')  " ).setMaxResults(40).list();
			list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select ep.mobile from PatientDetailsTbl ep where ep.patientId=e.patientDetailsTbl.patientId and e.status='open'),e.episodeId,e.episodeType,e.status,e.generatedDate from  EpisodeDetailsTbl e where ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%')  or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%')) and status='open' and e.episodeType in ('ipd','dac')  " ).setMaxResults(40).list();

			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList<Object[]> searchPatientWiseReceipts(String term) {
		ArrayList<Object[]> list = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			list = new ArrayList();
			session.beginTransaction();
			
					list 						= 	(ArrayList<Object[]>)session.createQuery("select p.patientDetailsTbl.patientId,"
							+ "concat(' ',concat(p.patientDetailsTbl.firstName,concat(' ',p.patientDetailsTbl.lastName))),"
							+ "p.episodeDetailsTbl.episodeId,"					//4
							+ "p.episodeDetailsTbl.episodeType,"				//5
							+ "p.receiptId,"
							+ "p.printCount,"
							+ "p.invoiceSpNo,"
							+ "p.generatedDate,"
							+ "p.patientPaymentHeaderTbl.billNo from  PaymentDetailsTbl p"
							+ " where  SUBSTR (p.receiptId,1,4) IN ('IPAR','IPRC','OPCR','OPCS','RTRC','RTAR') and( (UPPER(p.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(p.patientDetailsTbl.firstName) like '%"+term+"%')or (UPPER(p.patientDetailsTbl.lastName) like '%"+term+"%') or  (UPPER(p.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(p.episodeDetailsTbl.episodeId) like '%"+term+"%')  or (UPPER(p.receiptId) like '%"+term+"%') and p.generatedDate > today - 100) order by generatedDate desc").setMaxResults(40).list();
			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return list;
	}
	
	public ArrayList searchOpenIpdEpisode(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery(" from  EpisodeDetailsTbl e where ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+term+"%')   or (UPPER(e.patientDetailsTbl.dob) like '%"+term+"%')   or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%')) and status='open' and e.episodeType in ('ipd','dac') " ).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchOpenAndClosedIpdEpisode(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.episodeType in ('ipd','dac')),e.episodeId,e.episodeType,e.status,e.generatedDate from  EpisodeDetailsTbl e where e.episodeType in ('ipd','dac') and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%')) or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+term+"%') or ((e.patientDetailsTbl.mobile) like '%"+term+"%'))" ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	public ArrayList searchOpenEpisodeExceptOPD(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.episodeId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.patientId,e.status,e.episodeType,e.generatedDate from  EpisodeDetailsTbl e where ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%')   or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%')) and e.status='open' " ).setMaxResults(40).list();
			session.getTransaction().commit();
		   }catch(Exception e){
			   printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally{
				 if(session.isOpen()){session.close();}
			}
		return list;
	}
	

	public ArrayList searchPayerOFPatient(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" select e.patientDetailsTbl.patientId,e.episodeDetailsTbl.episodeId,e.msCustomerSpTbl.customerSpCode,e.msCustomerSpTblByTariff.customerSpCode,e.msCustomerSpTbl.msCustAcctGrpSpTbl.custAcctGrpSpCode,e.masterRateTypeTbl.rateTypeDesc,e.masterRateTypeTbl.rateTypeId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterInterPatCategoryTbl.interPatCategoryPer,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId ) from  EpisodePayerPlanTbl e where e.activePayer='1'  and e.episodeDetailsTbl.episodeType in ('ipd','dac') and  e.episodeDetailsTbl.status='open'  and ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+term+"%') and  e.episodeDetailsTbl.generatedDate > today - 180 )" ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	public ArrayList searchEpisodeList(String term) {
		ArrayList list						=	 null;
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,e.patientPaymentHeaderTbl.billNo,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.episodeType not in ('ipd','dac')),e.episodeId,e.episodeType,e.status,e.generatedDate from  EpisodeDetailsTbl e where e.episodeType not in ('ipd','dac') and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')   or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%')) order by e.generatedDate desc" ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	public ArrayList searchBillNosEpisodesByPatient(String term,String authType) {
		ArrayList list						=	 null;
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			if(authType!=null && !authType.equals("") && authType.equals("OPPharmacyAuth")){
				list 						= (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.episodeDetailsTbl.episodeType not in ('ipd','dac')),e.episodeDetailsTbl.episodeId,e.episodeDetailsTbl.episodeType,e.episodeDetailsTbl.status,e.episodeDetailsTbl.generatedTime,e.patientPaymentHeaderTbl.billNo,e.authorizeAmount from  AuthorizeHeaderTbl e where e.authorizeHeaderId like 'AUPH%' and e.episodeDetailsTbl.episodeType not in ('ipd','dac') and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')   or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+term+"%')) and e.authorizeAmount>0 order by e.authorizeDate desc" ).setMaxResults(40).list();
			}else{
				list 						= (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.episodeDetailsTbl.episodeType not in ('ipd','dac')),e.episodeDetailsTbl.episodeId,e.episodeDetailsTbl.episodeType,e.episodeDetailsTbl.status,e.episodeDetailsTbl.generatedTime,e.patientPaymentHeaderTbl.billNo,e.authorizeAmount from  AuthorizeHeaderTbl e where e.authorizeHeaderId like 'AU2%' and e.episodeDetailsTbl.episodeType not in ('ipd','dac') and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')   or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+term+"%')) and e.authorizeAmount>0 order by e.authorizeDate desc" ).setMaxResults(40).list();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchEpisodesByPatientForIP(String term) {
		ArrayList list						=	 null;
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,e.patientDetailsTbl.mobile,e.episodeId,e.episodeType,e.status,e.generatedTime from  EpisodeDetailsTbl e,AuthorizeHeaderTbl aht where e.episodeType in ('ipd','dac') and e.episodeId=aht.episodeDetailsTbl.episodeId and aht.authorizeAmount>0 and aht.authorizeHeaderId like 'AU2%'and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%')) order by e.generatedDate desc" ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	//added method for RT patient search
	public ArrayList searchEpisodesByPatientForRT(String term) {
		ArrayList list						=	 null;
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,e.patientDetailsTbl.mobile,e.episodeId,e.episodeType,e.status,e.generatedDate from  EpisodeDetailsTbl e where e.episodeType in ('rtd') and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%')) order by e.generatedDate desc" ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	public ArrayList searchUserNames(String term) {
		ArrayList list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select e.empDetailsTbl.employeeId,e.userName,concat(e.empDetailsTbl.masterTitleTbl.titleDesc,concat(' ',concat(e.empDetailsTbl.firstName,concat(' ',e.empDetailsTbl.lastName)))) from  UserProfilesTbl e where ((UPPER(e.userName) like '%"+term+"%') or (UPPER(e.empDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.empDetailsTbl.lastName) like '%"+term+"%') ) " ).setMaxResults(40).list();
				session.getTransaction().commit();
		   }catch(Exception e){
			   printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally{
				 if(session.isOpen()){session.close();}
			}
		return list;
	}
	 
	/** 
     * @param getting GroupList.
     * @return Hashtable.
     * @author ramesh.sp*/
	
	public Hashtable getGroupList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("groupId","groupDesc","MasterGroupTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}	
	
	/**
     * @param getting servicedesc from Id .
     * @return String(servicedesc).
     * @author ramesh.sp*/
	public String getServiceDescFromID(Integer serviceEntityId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("serviceEntityId","serviceEntityDesc","MasterServiceEntityTbl",serviceEntityId);
		}catch (Exception e) {
			log.error(e);
		}
		return desc;
	}
	/**
     * @param getting servicedesc from Id .
     * @return String(servicedesc).
     * @author Jayasree.Y*/
	
	public String getServiceGroupDescFromID(Integer serviceEntityId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("serviceMaterialGroupId","serviceMaterialGroupDesc","MasterServiceMaterialGroupTbl",serviceEntityId);
		}catch (Exception e) {
			log.error(e);
		}
		return desc;
	}
	/** 
     * @param getting Groupdesc from Id .
     * @return String(GroupDesc).
     * @author ramesh.sp*/
	public String getGroupDescFromID(Integer groupId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("groupId","groupDesc","MasterGroupTbl",groupId);
		}catch (Exception e) {
			log.error(e);
		}
		return desc;
	}
	/** Anil Kumar T
     * @param getting desc from Id .
     * @return String.
     */
	public String getStoreDescFromStoreId(Integer storeId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("storeId","storeDesc","MasterStoreTbl",storeId);
		} catch (Exception e) {
			log.error(e);
		}
		return desc;
	}
	/** Anil Kumar T
     * @param getting desc from Id .
     * @return String.
     */
	public String getWardDescFromWardId(Integer wardId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("wardId","wardName","MasterWardTbl",wardId);
		} catch (Exception e) {
			log.error(e);
		}
		return desc;
	}
	/** Anil Kumar T
     * @param getting desc from Id .
     * @return String.
     */
	public String getFyNameFromFyId(Integer fyId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("fyVariantId","fyVariantDesc","MasterFyVariantTbl",fyId);
		} catch (Exception e) {
			log.error(e);
		}
		return desc;
	}
	/** Jayasree.Y
     * @param getting desc from Id .
     * @return String.
     */
	public String getPpvNameFromppvId(Integer ppId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("postingPeriodVariantId","postingPeriodVariantCodeDesc","MasterPostingPeriodVariantTbl",ppId);
		} catch (Exception e) {
			log.error(e);
		}
		return desc;
	}
	/** Anil Kumar T
     * @param getting desc from Id .
     * @return String.
     */
	public String getTestDescFromTestId(Integer testId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("testId","testDesc","MasterTestTbl",testId);
		} catch (Exception e) {
			log.error(e);
		}
		return desc;
	}
	/*Anil start*/
	public EpisodePayerPlanTbl getActivePayerPlanForPatient(String patientId,String episodeId){
		EpisodePayerPlanTbl epd=null;
		try{
			epd=dao.getActivePayerPlanForPatient(patientId,episodeId);
		}catch(Exception e){
			log.error(e);
		}
		return epd;
	}
	
	/**
	 * @return
	 */
	public Hashtable getIdCardDetails() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("idCardId","idCardDesc","MasterIdCardTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * @return
	 */
	public Hashtable getDistrictList() {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("districtId","districtDesc","MasterDistrictTbl","",0,"",0);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * @param stateId
	 * @return
	 */
	public Hashtable getDistrictListByState(int stateId) {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("districtId","districtDesc","MasterDistrictTbl","masterStateTbl.stateId",stateId,"",0);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * @return
	 */
	public Hashtable getImmunizations() {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("immunizationsId","immunizationsDesc","MasterImmunizationsTbl","",0,"",0);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * GovindaRaju V
	 * @return
	 */
	public ArrayList getReviewOfSystemsForClinicalRecordList(int deptId) {
		ArrayList ht 					= 	null;
		try {
			ht 							=	dao.getReviewOfSystemsForClinicalRecordList(deptId);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	/**
	 * GovindaRaju V
	 * @return
	 */
	public ArrayList getGeneralInstructionsForClinicalRecordList(int deptId) {
		ArrayList ht 					= 	null;
		try {
			ht 							=	dao.getGeneralInstructionsForClinicalRecordList(deptId);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/*Anil End*/
	/** Anil Kumar T
     * @param getting desc from Id .
     * @return String.
     */
	public String getTestGroupNameFromTestGroupId(Integer testId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("testgroupId","testGroupDesc","MasterTestgroupTbl",testId);
		} catch (Exception e) {
			log.error(e);
		}
		return desc;
	}
	/**
	 * Govind
     * @param getting object from table .
     * @return ArrayList.
     */
	public ArrayList tableDetails(String tableName, String columName, String columValue) {
		ArrayList list	=	   null;
		try {
			list		=	dao.tableDetails(tableName, columName, columValue);
		}catch(Exception e){
			log.error(e);
		}		
		return list;		
	}
	
	/**
	 * Govind
     * @param getting object from table .
     * @return ArrayList.
     */
	public ArrayList getTableDetailsOrderBy(String tableName, String columName, String columValue,String orderByColumn) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery("from "+tableName+" where "+columName+" ='"+columValue+"' order by "+orderByColumn+" asc " ).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
	//for autocomplete manager
	public ArrayList searchProcedureServicesForAutoComplete(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();
			list 						  =    (ArrayList)session.createQuery("from MsMatServiceHeaderSpTbl m where m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and m.deleteFlag='0' and  (m.masterBillHeadsTbl.billHeadsCode='Z4') and ((UPPER(m.materialDesc) like '%"+term+"%') or  (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%') or (UPPER(m.masterDepartmentTbl.departmentDesc) like '%"+term+"%') ) ").list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
	public ArrayList getAllMaterials(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();
			list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,(select mm.masterMaterialGroupSpTbl.materialGroupSpDesc from MsMatServiceHeaderSpTbl mm where mm.materialServiceSpId=m.materialServiceSpId),m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and m.deleteFlag='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%') or (UPPER(m.masterDepartmentTbl.departmentDesc) like '%"+term+"%') )").setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
	
	public ArrayList procedureServicesOnlyEpisode(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();
			list 						  =    (ArrayList)session.createQuery("from MsMatServiceHeaderSpTbl m where m.deleteFlag='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.masterDepartmentTbl.departmentDesc) like '%"+term+"%') or  (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%') )").list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
	
	public ArrayList getTestParametersList(String matId) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();
			list 						  =    (ArrayList)session.createQuery("from AssignParametersTbl m where m.masterTestTbl.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"'").list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}			
		return list;		
	}
	/**Akshat
	 * @param episodeId
	 * @return
	 */
	public ArrayList getAllergies(String patientId) {
		ArrayList list						=   null;
		ArrayList finalList					=	new ArrayList();
		SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy"); 
		Session session 		 =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list					 =	   new ArrayList();
			session.beginTransaction();	
			String query			 =	"select e.masterAllergyCategoryTbl.allergyCategoryId," +
					"e.masterAllergenTbl.allergenId,e.status,e.recordedDate,e.recordedTime,e.allergyCategoryRemarks,e.allergenRemarks,e.msMatServiceHeaderSpTbl.materialServiceSpId,e.masterMoleculeTbl.moleculeId" +
					" from AllergyDetailsTbl e where e.patientDetailsTbl.patientId='"+patientId+"' " +
					"group by e.masterAllergyCategoryTbl.allergyCategoryId,e.allergyCategoryRemarks,e.masterAllergenTbl.allergenId,e.allergenRemarks,e.status,e.recordedDate,e.recordedTime,e.msMatServiceHeaderSpTbl.materialServiceSpId,e.masterMoleculeTbl.moleculeId";
			list 						  =    (ArrayList)session.createQuery(query).list();
			session.getTransaction().commit();
			if(list!=null && list.size()>0){
				AllergyDetailsTbl ald			=	null;
				MasterAllergyCategoryTbl alCat	=	null;
				MasterAllergenTbl allergen		=	null;
				MsMatServiceHeaderSpTbl msSpHeadTbl = null;
				MasterMoleculeTbl mmtbl				=	null;
				
				for (int i = 0; i < list.size(); i++) {
					Object[] obj	=	(Object[])list.get(i);
					if(obj!=null && obj.length >0){
						ald			=	new AllergyDetailsTbl();
						alCat		=	new MasterAllergyCategoryTbl();
						allergen	=	new MasterAllergenTbl();
						msSpHeadTbl	=	new MsMatServiceHeaderSpTbl();
						mmtbl		=	new MasterMoleculeTbl();
						if(obj[0]!=null){
							alCat.setAllergyCategoryId(Integer.parseInt(obj[0].toString()));
							String desc	=	getDescFromId("allergyCategoryId", "allergyCategoryDesc", "MasterAllergyCategoryTbl", alCat.getAllergyCategoryId());
							alCat.setAllergyCategoryDesc(desc);
							ald.setMasterAllergyCategoryTbl(alCat);
						}
						if(obj[1]!=null){
							allergen.setAllergenId(Integer.parseInt(obj[1].toString()));
							String desc	=	getDescFromId("allergenId", "allergenDesc", "MasterAllergenTbl", allergen.getAllergenId());
							allergen.setAllergenDesc(desc);
							ald.setMasterAllergenTbl(allergen);
						}
						if(obj[2]!=null){
							ald.setStatus(obj[2].toString());
						}
						if(obj[3]!=null){
							ald.setRecordedDate(sdf.parse(sdf.format((Date)obj[3])));
						}
						if(obj[4]!=null){
							ald.setRecordedTime(obj[4].toString());
						}
						if(obj[5]!=null){
							ald.setAllergyCategoryRemarks(obj[5].toString());
						}
						if(obj[6]!=null){
							ald.setAllergenRemarks(obj[6].toString());
						}
						if(obj[7]!=null){
							msSpHeadTbl.setMaterialServiceSpId(obj[7].toString());
							String desc	=	getDescFromStringId("materialServiceSpId", "materialDesc", "MsMatServiceHeaderSpTbl",obj[7].toString());
							msSpHeadTbl.setMaterialDesc(desc);
							ald.setMsMatServiceHeaderSpTbl(msSpHeadTbl);
						}
						if(obj[1]==null && obj[8]!=null){
							mmtbl.setMoleculeId(Integer.parseInt(obj[8].toString()));
							String desc	=	getDescFromId("moleculeId", "moleculeDesc", "MasterMoleculeTbl", Integer.parseInt(obj[8].toString()));
							mmtbl.setMoleculeDesc(desc);
							ald.setMasterMoleculeTbl(mmtbl);
						}
						finalList.add(ald);
					}
				}
			}
			
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return finalList;		
	}
	public String getDescFromStringId(String id,String columnDesc,String tableName,String criteriaId) {		
		String desc         				=   "";
		try {
				desc=dao.getDescFromStringId(id, columnDesc, tableName, criteriaId);
		}catch (Exception e) {	
			 
			log.error(e);
	    }		
		return desc;
	}
	/* ***** Methods Start For Clinical Print Preview ****** */
	/**Akshat
	 * @param episodeId
	 * @return
	 */
	public ArrayList episodeRndrdTblDetailsForServices(String episodeId,String purpose,String docId,Date signOffTime) {
		ArrayList list						=   null;
		ArrayList finalList					=	new ArrayList();	
		Session session 					=	HibernateUtil.getSessionFactory().openSession();
		try {
			String query = "";
			list					 =	   new ArrayList();
			session.beginTransaction();	
			if(purpose!=null && !purpose.equals("")){
				 query			 =	"select e.msMatServiceHeaderSpTbl.materialDesc,e.masterMaterialGroupSpTbl.materialGroupSpDesc,e.masterDepartmentTbl.departmentDesc," +
						"e.msCustomerSpTbl.name1,e.servicePrice,e.dosage,e.durationUom,e.pharmacyDuration,e.reasonForProcedures,e.remarks,e.priority,e.generatedBy,e.serviceRenderedId,e.isDischargePrint,e.masterMaterialGroupSpTbl.materialGroupSpId,e.captureFrom  " +
						" from EpisodeServiceRenderedTbl e where NVL(e.deleteFlag,'1')='1' and e.delete='0' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.msMatServiceHeaderSpTbl.mtposMara!='NORM' and e.masterMaterialGroupSpTbl.materialGroupSpId!='116' and e.isDischargePrint='Y' and e.msMatServiceHeaderSpTbl.materialServiceSpId!='DROP000021' " +
						"group by e.serviceRenderedId,e.msMatServiceHeaderSpTbl.materialDesc,e.masterMaterialGroupSpTbl.materialGroupSpDesc,e.masterDepartmentTbl.departmentDesc,e.msCustomerSpTbl.name1,e.servicePrice,e.dosage,e.durationUom,e.pharmacyDuration,e.reasonForProcedures,e.remarks,e.priority,e.generatedBy,e.serviceRenderedId,e.isDischargePrint,e.masterMaterialGroupSpTbl.materialGroupSpId,e.captureFrom ";
			}else if(signOffTime!=null){
				Calendar cal1  	=   Calendar.getInstance();
                cal1.setTime(signOffTime);
                cal1.add(Calendar.DAY_OF_YEAR, 1);
                query			=	"select e.msMatServiceHeaderSpTbl.materialDesc,e.masterMaterialGroupSpTbl.materialGroupSpDesc,e.masterDepartmentTbl.departmentDesc," +
						"e.msCustomerSpTbl.name1,e.servicePrice,e.dosage,e.durationUom,e.pharmacyDuration,e.reasonForProcedures,e.remarks,e.priority,e.generatedBy,e.serviceRenderedId,e.isDischargePrint,e.masterMaterialGroupSpTbl.materialGroupSpId,e.captureFrom  " +
						" from EpisodeServiceRenderedTbl e where NVL(e.deleteFlag,'1')='1' and e.delete='0' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.msMatServiceHeaderSpTbl.mtposMara!='NORM' and e.masterMaterialGroupSpTbl.materialGroupSpId!='116' and e.empDetailsTblOnBehalfOrderBy.employeeId="+docId +"  and e.msMatServiceHeaderSpTbl.materialServiceSpId!='DROP000021' and e.captureFrom!='ClinicalDashboard'" +
						//" and e.generatedDate < '"+sdf.format(tDate)+"' and "+getTimeFunction()+" (e.generatedTime,'"+getTimeFormat()+"') <= '"+sdf1.format(signOffTime)+"' " +
						"group by e.serviceRenderedId,e.msMatServiceHeaderSpTbl.materialDesc,e.masterMaterialGroupSpTbl.materialGroupSpDesc,e.masterDepartmentTbl.departmentDesc,e.msCustomerSpTbl.name1,e.servicePrice,e.dosage,e.durationUom,e.pharmacyDuration,e.reasonForProcedures,e.remarks,e.priority,e.generatedBy,e.serviceRenderedId,e.isDischargePrint,e.masterMaterialGroupSpTbl.materialGroupSpId,e.captureFrom ";
			}else if(docId!=null && !docId.equals("")){
				query			 =	"select e.msMatServiceHeaderSpTbl.materialDesc,e.masterMaterialGroupSpTbl.materialGroupSpDesc,e.masterDepartmentTbl.departmentDesc," +
						"e.msCustomerSpTbl.name1,e.servicePrice,e.dosage,e.durationUom,e.pharmacyDuration,e.reasonForProcedures,e.remarks,e.priority,e.generatedBy,e.serviceRenderedId,e.isDischargePrint,e.masterMaterialGroupSpTbl.materialGroupSpId,e.captureFrom  " +
						" from EpisodeServiceRenderedTbl e where NVL(e.deleteFlag,'1')='1' and e.delete='0'  and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.msMatServiceHeaderSpTbl.mtposMara!='NORM' and e.masterMaterialGroupSpTbl.materialGroupSpId!='116'   and e.msMatServiceHeaderSpTbl.materialServiceSpId!='DROP000021' and e.delete ='0'  and e.captureFrom!='ClinicalDashboard'" +
						"group by e.serviceRenderedId,e.msMatServiceHeaderSpTbl.materialDesc,e.masterMaterialGroupSpTbl.materialGroupSpDesc,e.masterDepartmentTbl.departmentDesc,e.msCustomerSpTbl.name1,e.servicePrice,e.dosage,e.durationUom,e.pharmacyDuration,e.reasonForProcedures,e.remarks,e.priority,e.generatedBy,e.serviceRenderedId,e.isDischargePrint,e.masterMaterialGroupSpTbl.materialGroupSpId,e.captureFrom ";
			
			}else{
				 query			 =	"select e.msMatServiceHeaderSpTbl.materialDesc,e.masterMaterialGroupSpTbl.materialGroupSpDesc,e.masterDepartmentTbl.departmentDesc," +
						"e.msCustomerSpTbl.name1,e.servicePrice,e.dosage,e.durationUom,e.pharmacyDuration,e.reasonForProcedures,e.remarks,e.priority,e.generatedBy,e.serviceRenderedId,e.isDischargePrint,e.masterMaterialGroupSpTbl.materialGroupSpId,e.captureFrom " +
						" from EpisodeServiceRenderedTbl e where NVL(e.deleteFlag,'1')='1' and e.delete='0' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.msMatServiceHeaderSpTbl.mtposMara!='NORM' and e.masterMaterialGroupSpTbl.materialGroupSpId!='116' and e.msMatServiceHeaderSpTbl.materialServiceSpId!='DROP000021' and e.captureFrom!='ClinicalDashboard' " +
						"group by e.serviceRenderedId,e.msMatServiceHeaderSpTbl.materialDesc,e.masterMaterialGroupSpTbl.materialGroupSpDesc,e.masterDepartmentTbl.departmentDesc,e.msCustomerSpTbl.name1,e.servicePrice,e.dosage,e.durationUom,e.pharmacyDuration,e.reasonForProcedures,e.remarks,e.priority,e.generatedBy,e.serviceRenderedId,e.isDischargePrint,e.masterMaterialGroupSpTbl.materialGroupSpId,e.captureFrom ";
			}
			list 						  =    (ArrayList)session.createQuery(query).list();
			session.getTransaction().commit();
			
			if(list!=null && list.size()>0){
				EpisodeServiceRenderedTbl ep			=	null;
				MsMatServiceHeaderSpTbl hdr			=	null;
				MasterMaterialGroupSpTbl matGrp		=	null;
				MsCustomerSpTbl cust					=	null;
				MasterDepartmentTbl dept				=	null;
				for (int i = 0; i < list.size(); i++) {
					Object[] obj	=	(Object[])list.get(i);
					if(obj!=null && obj.length >0){
						ep			=	new EpisodeServiceRenderedTbl();
						hdr			=	new MsMatServiceHeaderSpTbl();
						matGrp		=	new MasterMaterialGroupSpTbl();
						cust		=	new MsCustomerSpTbl();
						dept		=	new MasterDepartmentTbl();
						if(obj[0]!=null){
							hdr.setMaterialDesc(obj[0].toString());
							ep.setMsMatServiceHeaderSpTbl(hdr);
						}
						if(obj[14]!=null){
							matGrp.setMaterialGroupSpId(Long.parseLong(obj[14].toString()));
						}
						if(obj[1]!=null){
							matGrp.setMaterialGroupSpDesc(obj[1].toString());
							ep.setMasterMaterialGroupSpTbl(matGrp);
						}
						if(obj[2]!=null){
							dept.setDepartmentDesc(obj[2].toString());
							ep.setMasterDepartmentTbl(dept);
						}
						if(obj[3]!=null){
							cust.setName1(obj[3].toString());
							ep.setMsCustomerSpTbl(cust);
						}
						if(obj[4]!=null){
							ep.setServicePrice(Double.parseDouble(obj[4].toString()));
						}
						if(obj[5]!=null){
							ep.setDosage(obj[5].toString());
						}
						if(obj[6]!=null){
							ep.setDurationUom(obj[6].toString());
						}
						if(obj[7]!=null){
							ep.setPharmacyDuration(obj[7].toString());
						}
						if(obj[8]!=null){
							ep.setReasonForProcedures(obj[8].toString());
						}
						if(obj[9]!=null){
							ep.setRemarks(obj[9].toString());
						}
						if(obj[10]!=null){
							ep.setPriority(Byte.parseByte(obj[10].toString()));
						}
						if(obj[11]!=null){
							ep.setGeneratedBy(obj[11].toString());
						}
						if(obj[12]!=null){
							ep.setServiceRenderedId(Integer.parseInt(obj[12].toString()));
						}
						if(obj[13]!=null){
							ep.setIsDischargePrint(obj[13].toString());
						}
						if(obj[15]!=null){
							ep.setCaptureFrom(obj[15].toString());
						}
						finalList.add(ep);
					}
				}
			}
			
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return finalList;		
	}
	
	/**Akshat
	 * @param episodeId
	 * @return
	 */
	public ArrayList episodeRndrdTblDetailsForDrugs(String episodeId,String purpose,String signOffTime) {
		ArrayList list						=   null;
		Session session 		 =	   HibernateUtil.getSessionFactory().openSession();
		String query = "";
		try {
			list					 =	   new ArrayList();
			session.beginTransaction();	
			if(purpose!=null && !purpose.equals("")){
				query			 =	" from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.isDischargePrint='Y' ";
			}else if(signOffTime!=null && !signOffTime.equals("")){
				query			 =	" from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.captureFrom='ClinicalRecord' and e.generatedTime >= '"+signOffTime+"' ";
			}else{
				query			 =	" from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.msMatServiceHeaderSpTbl.mtposMara='NORM' and e.captureFrom='ClinicalRecord' and e.deleteFlag= 1";// so as to bring drugs ordered from admission note only
			}
			list 					 =    (ArrayList)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	
	/**Akshat
	 * @param episodeId
	 * @return
	 */
	public ArrayList dietitianWorklistDetailsForPrintPreview(String episodeId) {
		ArrayList list						=   null;
		ArrayList finalList					=	new ArrayList();
		Session session 		 =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list					 =	   new ArrayList();
			session.beginTransaction();	
			String query			 =	"select e.masterDietTypeTbl.dietTypeDesc,e.mealType ,e.generatedBy"  +
			  						" from DieticianWorklistTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' " +
			  						"group by e.mealType,e.masterDietTypeTbl.dietTypeDesc,e.generatedBy";
			list 					=    (ArrayList)session.createQuery(query).list();
			if(list!=null && list.size()>0){
				DieticianWorklistTbl ep				=	null;
				MasterDietTypeTbl dietTyp				=	null;
				for (int i = 0; i < list.size(); i++) {
					Object[] obj	=	(Object[])list.get(i);
					if(obj!=null && obj.length >0){
						ep			=	new DieticianWorklistTbl();
						dietTyp		=	new MasterDietTypeTbl();
						if(obj[0]!=null){
							dietTyp.setDietTypeDesc(obj[0].toString());
							ep.setMasterDietTypeTbl(dietTyp);
						}
						if(obj[1]!=null){
							ep.setMealType(obj[1].toString());
						}if(obj[2]!=null){
							ep.setGeneratedBy(obj[2].toString());
						}
						finalList.add(ep);
					}
				}
			}
			session.getTransaction().commit();  
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return finalList;		
	}
	
	/**Akshat
	 * @param episodeId
	 * @return
	 */
	public ArrayList getGeneralInstructionForPrintPreview(String episodeId,String purpose) {
		ArrayList list						=   null;
		ArrayList finalList					=	new ArrayList();
		SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy"); 
		Session session 		 =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list					 =	   new ArrayList();
			session.beginTransaction();	
			String query="";
			if(purpose!=null && !purpose.equals("")){
				query			 =	"select DISTINCT e.masterCareTypeTbl.careDesc,e.masterUomTbl.uomDesc,e.intervals, " +
						getDateFunction()+"(e.startDate),"+getDateFunction()+"(e.endDate),e.description,e.userProfilesTbl.empDetailsTbl.masterTitleTbl.titleDesc,e.userProfilesTbl.empDetailsTbl.firstName,e.userProfilesTbl.empDetailsTbl.lastName,e.isDischargePrint"+
						" from NurseIpInstructionTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.isDischargePrint='Y' and e.isDeleted='0' " +
						"group by e.masterCareTypeTbl.careDesc,e.masterUomTbl.uomDesc,e.intervals,"+getDateFunction()+"(e.startDate),"+getDateFunction()+"(e.endDate),e.description,e.userProfilesTbl.empDetailsTbl.masterTitleTbl.titleDesc,e.userProfilesTbl.empDetailsTbl.firstName,e.userProfilesTbl.empDetailsTbl.lastName,e.id,e.isDischargePrint";
				   //e.id removed
			}else{
				query			 =	"select DISTINCT e.masterCareTypeTbl.careDesc,e.masterUomTbl.uomDesc,e.intervals, " +
						getDateFunction()+"(e.startDate),"+getDateFunction()+"(e.endDate),e.description,e.userProfilesTbl.empDetailsTbl.masterTitleTbl.titleDesc,e.userProfilesTbl.empDetailsTbl.firstName,e.userProfilesTbl.empDetailsTbl.lastName,e.isDischargePrint"+
						" from NurseIpInstructionTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.isDeleted='0' " +
						"group by e.masterCareTypeTbl.careDesc,e.masterUomTbl.uomDesc,e.intervals,"+getDateFunction()+"(e.startDate),"+getDateFunction()+"(e.endDate),e.description,e.userProfilesTbl.empDetailsTbl.masterTitleTbl.titleDesc,e.userProfilesTbl.empDetailsTbl.firstName,e.userProfilesTbl.empDetailsTbl.lastName,e.isDischargePrint";
			}
			list 					=    (ArrayList)session.createQuery(query).list();
			session.getTransaction().commit();
			if(list!=null && list.size()>0){
				NurseIpInstructionTbl ep				=	null;
				  MasterCareTypeTbl careTyp				=	null;
				  MasterUomTbl uom						=	null;
				  UserProfilesTbl user					=	null;
				  for (int i = 0; i < list.size(); i++) {
					Object[] obj	=	(Object[])list.get(i);
					if(obj!=null && obj.length >0){
						ep			=	new NurseIpInstructionTbl();
						careTyp		=	new MasterCareTypeTbl();
						uom			=	new MasterUomTbl();
						user		=	new UserProfilesTbl();
						if(obj[0]!=null){
							careTyp.setCareDesc(obj[0].toString());
							ep.setMasterCareTypeTbl(careTyp);
						}
						if(obj[1]!=null){
							uom.setUomDesc(obj[1].toString());
							ep.setMasterUomTbl(uom);
						}
						if(obj[2]!=null){
							ep.setIntervals(Integer.parseInt(obj[2].toString()));
						}
						if(obj[3]!=null){
							ep.setStartDate(sdf.parse(sdf.format((Date)obj[3])));
						}
						if(obj[4]!=null){
							ep.setEndDate(sdf.parse(sdf.format((Date)obj[4])));
						}
						if(obj[5]!=null){
							ep.setDescription(obj[5].toString());
						}
						String username="";
						if(obj[6]!=null){
							username=obj[6].toString();
						}
						if(obj[7]!=null){
							username=username+" "+obj[7].toString();
						}
						if(obj[8]!=null){
							username=username+" "+obj[8].toString();
							user.setUserName(username);
							ep.setUserProfilesTbl(user);
						}
						/*if(obj[7]!=null){
							ep.setId(Long.parseLong(obj[7].toString()));
						}*/
						if(obj[9]!=null){
							ep.setIsDischargePrint(obj[9].toString());
						}
						finalList.add(ep);
					}
				  }
			}
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return finalList;		
	}
	/* ***** Methods End For Clinical Print Preview ****** */
	/**Akshat
	 * @param Search String
	 * @return
	 */
	public ArrayList getICDCodeFromAjax(String searchStr,int deptId) {
		ArrayList list				=   null;
		Session session 		 =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list					 =	   new ArrayList();
			session.beginTransaction();	
			StringBuffer queryBuf	 =	new StringBuffer(" from IcdDeptAssgnTbl c where c.masterDepartmentTbl.deptId="+deptId+" ");
			if(searchStr!=null && !searchStr.equals("")){
				queryBuf.append(" and ((UPPER(c.masterIcdCodesDllTbl.icdCodeShortDesc) like '%"+searchStr+"%' )or (UPPER(c.masterIcdCodesDllTbl.icdCodeLongDesc) like '%"+searchStr+"%' ))");
			}
			queryBuf.append(" order by c.masterIcdCodesDllTbl.icdCodeId asc");
			list 					 =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	
	public ArrayList getTnmSearchFromAjax() {
		ArrayList list				=   null;
		Session session 		 =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list					 =	   new ArrayList();
			session.beginTransaction();	
			StringBuffer queryBuf	 =	new StringBuffer(" from MasterCancerTypesTbl c ");
			queryBuf.append(" order by c.snoCanId asc");
			list 					 =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	/**
	 * Akshat
     * @param getting object from table .
     * @return ArrayList.
     */
	public ArrayList tableDetailsForInt(String tableName, String columName, int columValue,String columName2,int columValue2,String columName3, String columValue3) {
		ArrayList list						  =	   null;
		boolean firstClause 		= 	true;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
			if(columName!=null && !columName.equals("") && columValue !=0){
				queryBuf.append(" where c."+columName+"="+columValue+"");
				firstClause 		= 	false;
			}if(columName2!=null && !columName2.equals("") && columValue2 !=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName2+"="+columValue2+"");
				firstClause 		= 	false;
			}
			if(columName3!=null && !columName3.equals("") &&  columName3!=null  && !columValue3.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName3+"='"+columValue3+"'");
				firstClause 		= 	false;
			}
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
	
	/**Akshat
	 * @param episodeId
	 * @return
	 */
	public boolean checkDietOrderFromClinical(String patientId,String episodeId,String mealTimings) {
		ArrayList list						=   null;
		boolean flag						=	false;
		  Session session 		 =	   HibernateUtil.getSessionFactory().openSession();
		try {
			  list					 =	   new ArrayList();
			  session.beginTransaction();	
			  String query			 =	" from DieticianWorklistTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.patientDetailsTbl.patientId='"+patientId+"' and e.mealType='"+mealTimings+"' ";
			  list 					 =    (ArrayList)session.createQuery(query).list();
			  if(list!=null && list.size()>0){
				  flag	=	true;
			  }
			  session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return flag;		
	}
	/**Akshat
	 * @param idocFile
	 * @return
	 */
	public boolean updateMaterialMasterFromIDOC() {
		boolean flag						=	false;
		try {
			String target_dir = getPropertyValueByPropertyFileAndPropertyName("mirthProperties.properties", "idocPath");
			File dir = new File(target_dir);
			File[] files = dir.listFiles();
			if(files!=null){
				for (File f : files) {
					if(f.isFile()) {
						MsMatServiceHeaderSpTbl	msMat	=	null;
						MsMaterialTypeSpTbl matType		=	null;
						MasterDepartmentTbl dept		=	null;
						MasterMaterialGroupSpTbl group	=	null;
						MsLaboratorySpTbl lab			=	null;
						MasterBillHeadsTbl billHd		=	null;
						MasterSpecimenSpTbl specimen	=	null;
			            MsMaterialPackGroupSpTbl mspgrp	=	null;
			            MsFormOfDosageSpTbl msfod 		=	null;
			            MasterTestTbl testBean			=	null;
			            MasterTestgroupTbl testGrpBean	=	null;
			            MasterSpecimenVolSpTbl specVol	=	null;
			            MasterContainerTypeTbl contType	=	null;
			            
			            MsPcPlantAssgnSpTbl	assignBean	=	null;
			            MsProfitCenterSpTbl profit		=	null;
			            MasterLocationTbl	loc			=	null;
			            
			            MsStorageLocAssgnSpTbl	stoBean	=	null;
			            MasterStoreTbl			store	=	null;
			            
			            MsPriceControlTbl	priceBean	=	null;
			            MsValuationClassSpTbl val		=	null;
						
						DocumentBuilderFactory documentFactory = DocumentBuilderFactory.newInstance();  
						DocumentBuilder documentBuilder = documentFactory.newDocumentBuilder();  
						Document doc = documentBuilder.parse(f.getAbsoluteFile());  
						
						doc.getDocumentElement().normalize();  
						NodeList nodeList = doc.getElementsByTagName("IDOC");  
						for (int temp = 0; temp < nodeList.getLength(); temp++) {  
							Node node = nodeList.item(temp);  
			    			if (node.getNodeType() == Node.ELEMENT_NODE) {  
			    				Element idoc = (Element) node;  
			    				if(idoc.getElementsByTagName("LVORM")!=null && idoc.getElementsByTagName("LVORM").item(0)!=null){
			    					if(idoc.getElementsByTagName("LVORM").item(0).getTextContent().equals("X")){
				    					if(idoc.getElementsByTagName("MATNR")!=null && idoc.getElementsByTagName("MATNR").item(0)!=null){
					    					String matId	=	idoc.getElementsByTagName("MATNR").item(0).getTextContent();
					    					msMat	=	(MsMatServiceHeaderSpTbl)getObject("MsMatServiceHeaderSpTbl", "materialServiceSpId", matId, 0, 0);
					    					if(msMat!=null){
					    						msMat.setDeleteFlag("1");
					    						update(msMat);
					    					}
				    					}
			    					}
			    				}else{
			    					if(idoc.getElementsByTagName("MATNR")!=null && idoc.getElementsByTagName("MATNR").item(0)!=null){
				    					String matId	=	idoc.getElementsByTagName("MATNR").item(0).getTextContent();
				    					msMat	=	(MsMatServiceHeaderSpTbl)getObject("MsMatServiceHeaderSpTbl", "materialServiceSpId", matId, 0, 0);
				    					if(msMat==null){
				    						msMat	=	new MsMatServiceHeaderSpTbl();
				    						msMat.setMaterialServiceSpId(matId);
				    					}
				    					msMat.setDeleteFlag("0");
			    					}
				    				if(idoc.getElementsByTagName("MAKTX")!=null && idoc.getElementsByTagName("MAKTX").item(0)!=null){
			    						msMat.setMaterialDesc(idoc.getElementsByTagName("MAKTX").item(0).getTextContent());
			    					}
				    				if(idoc.getElementsByTagName("MTART")!=null && idoc.getElementsByTagName("MTART").item(0)!=null){
				    					matType	=	new  MsMaterialTypeSpTbl();
				                        matType.setMaterialTypeSpCode(idoc.getElementsByTagName("MTART").item(0).getTextContent());
				                        msMat.setMsMaterialTypeSpTbl(matType);
			    					}
				    				String superSpec	=	"";
				    				if(idoc.getElementsByTagName("MATKL")!=null && idoc.getElementsByTagName("MATKL").item(0)!=null){
				    					String deptId	=	getIDFromDesc("departmentCode", "deptId", "MasterDepartmentTbl", idoc.getElementsByTagName("MATKL").item(0).getTextContent()) ;
				                    	dept			=	new MasterDepartmentTbl(); 
				                    	dept.setDeptId(Integer.parseInt(deptId));
				                    	msMat.setMasterDepartmentTbl(dept);
			    					}
				    				if(superSpec!=null && !superSpec.equals("")){
				    					group			=	new MasterMaterialGroupSpTbl();
				    					msMat.setMasterMaterialGroupSpTbl(group);
			    					}
			    					}
			    					if(idoc.getElementsByTagName("WRKST")!=null && idoc.getElementsByTagName("WRKST").item(0)!=null){
				    					msMat.setBasicMaterialDesc(idoc.getElementsByTagName("WRKST").item(0).getTextContent());
			    					}
				    				if(idoc.getElementsByTagName("LABOR")!=null && idoc.getElementsByTagName("LABOR").item(0)!=null){
				    					lab		=	new MsLaboratorySpTbl();
				    					lab.setLaboratorySpId(Long.parseLong(idoc.getElementsByTagName("LABOR").item(0).getTextContent()));
				    					msMat.setMsLaboratorySpTbl(lab);
			    					}
				    				if(idoc.getElementsByTagName("SPART")!=null && idoc.getElementsByTagName("SPART").item(0)!=null){
				    					billHd	=	new MasterBillHeadsTbl();
				    					billHd.setBillHeadsCode(idoc.getElementsByTagName("SPART").item(0).getTextContent());
				    					msMat.setMasterBillHeadsTbl(billHd); 
			    					}
				    				if(idoc.getElementsByTagName("ETIFO")!=null && idoc.getElementsByTagName("ETIFO").item(0)!=null){
				    					specimen	=	new MasterSpecimenSpTbl();
				                    	msMat.setMasterSpecimenSpTbl(specimen);
			    					}
				    				if(idoc.getElementsByTagName("PRDHA")!=null && idoc.getElementsByTagName("PRDHA").item(0)!=null){
				    					msMat.setProductHierarchy(idoc.getElementsByTagName("PRDHA").item(0).getTextContent());
			    					}
				    				if(idoc.getElementsByTagName("MAGRV")!=null && idoc.getElementsByTagName("MAGRV").item(0)!=null){
				    					mspgrp	=	new MsMaterialPackGroupSpTbl();
				    					mspgrp.setMaterialPackGroupSpCode(idoc.getElementsByTagName("MAGRV").item(0).getTextContent());
				    					msMat.setMsMaterialPackGroupSpTbl(mspgrp);
			    					}
				    				if(idoc.getElementsByTagName("EXTWG")!=null && idoc.getElementsByTagName("EXTWG").item(0)!=null){
				    					msfod 	=	new  MsFormOfDosageSpTbl();
				                    	msfod.setFormOfDosageSpId(idoc.getElementsByTagName("EXTWG").item(0).getTextContent());
				                    	msMat.setMsFormOfDosageSpTbl(msfod);
			    					}
				    				if(idoc.getElementsByTagName("PROFL")!=null && idoc.getElementsByTagName("PROFL").item(0)!=null){
				    					 msMat.setNarcoticsDrugs(idoc.getElementsByTagName("PROFL").item(0).getTextContent());
			    					}
				    				if(idoc.getElementsByTagName("KZUMW")!=null && idoc.getElementsByTagName("KZUMW").item(0)!=null){
				    					msMat.setLaslDrug(idoc.getElementsByTagName("KZUMW").item(0).getTextContent());
			    					}
				    				if(idoc.getElementsByTagName("IHIVI")!=null && idoc.getElementsByTagName("IHIVI").item(0)!=null){
				    					msMat.setHighlyRiskyDrugs(idoc.getElementsByTagName("IHIVI").item(0).getTextContent());
			    					}
				    				if(idoc.getElementsByTagName("ILOOS")!=null && idoc.getElementsByTagName("ILOOS").item(0)!=null){
				    					msMat.setRestrictedAntibiotics(idoc.getElementsByTagName("ILOOS").item(0).getTextContent());
			    					}
				    				if(idoc.getElementsByTagName("MTPOS_MARA")!=null && idoc.getElementsByTagName("MTPOS_MARA").item(0)!=null){
				    					msMat.setMtposMara(idoc.getElementsByTagName("MTPOS_MARA").item(0).getTextContent());
			    					}
				    				update(msMat);
				    				
				    				if( msMat.getMasterMaterialGroupSpTbl()!=null && msMat.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && (msMat.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()==29 || msMat.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().equals("20")) && msMat.getMtposMara()!=null && msMat.getMtposMara().equals("LEIS") ){
				    					testBean	=	(MasterTestTbl)getObject("MasterTestTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", msMat.getMaterialServiceSpId(), 0, 0);  
				                    	if(testBean==null){
				                    		testBean	=	new MasterTestTbl();
				                    	}
				                    	testBean.setTestDesc(msMat.getMaterialDesc());
				                      	testBean.setMsMatServiceHeaderSpTbl(msMat);
				                      	if(idoc.getElementsByTagName("TEMPB")!=null && idoc.getElementsByTagName("TEMPB").item(0)!=null){
					    					specVol	=	new MasterSpecimenVolSpTbl();
					                      	specVol.setSpecimenVolSpId(Long.parseLong(idoc.getElementsByTagName("TEMPB").item(0).getTextContent()));
					                      	testBean.setMasterSpecimenVolSpTbl(specVol);
				    					}
					    				if(idoc.getElementsByTagName("BEHVO")!=null && idoc.getElementsByTagName("BEHVO").item(0)!=null){
					    					contType	=	new MasterContainerTypeTbl();
					                      	contType.setContainerTypeId(Integer.parseInt(idoc.getElementsByTagName("BEHVO").item(0).getTextContent()));
					                      	testBean.setMasterContainerTypeTbl(contType);
				    					}
					    				update(testBean);
				    				}else if(msMat.getMtposMara()!=null && msMat.getMtposMara().equals("ZER1")){
				                    	testGrpBean	=	(MasterTestgroupTbl)getObject("MasterTestgroupTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", msMat.getMaterialServiceSpId(), 0, 0);  
				                    	if(testGrpBean==null){
				                    		testGrpBean	=	new MasterTestgroupTbl();
				                    	}
				                    	testGrpBean.setTestGroupDesc(msMat.getMaterialDesc());
				                    	testGrpBean.setMsMatServiceHeaderSpTbl(msMat);
				                    	if(idoc.getElementsByTagName("TEMPB")!=null && idoc.getElementsByTagName("TEMPB").item(0)!=null){
					    					specVol	=	new MasterSpecimenVolSpTbl();
					                      	specVol.setSpecimenVolSpId(Long.parseLong(idoc.getElementsByTagName("TEMPB").item(0).getTextContent()));
					                      	testGrpBean.setMasterSpecimenVolSpTbl(specVol);
				    					}
					    				if(idoc.getElementsByTagName("BEHVO")!=null && idoc.getElementsByTagName("BEHVO").item(0)!=null){
					    					contType	=	new MasterContainerTypeTbl();
					                      	contType.setContainerTypeId(Integer.parseInt(idoc.getElementsByTagName("BEHVO").item(0).getTextContent()));
					                      	testGrpBean.setMasterContainerTypeTbl(contType);
				    					}
					    				update(testGrpBean);
				    				}	
				    				
				    				/* ========getProfitCenter=========== */
			    					String location	= "", profitCenter = "";
			    					
			    					if(idoc.getElementsByTagName("WERKS")!=null && idoc.getElementsByTagName("WERKS").item(0)!=null){
			    						location	=	idoc.getElementsByTagName("WERKS").item(0).getTextContent();
			    					}
		    						if(idoc.getElementsByTagName("PRCTR")!=null && idoc.getElementsByTagName("PRCTR").item(0)!=null){
			    						profitCenter	=	idoc.getElementsByTagName("PRCTR").item(0).getTextContent();	
			    					}
		    						
		    						if(location!=null && profitCenter!=null && !location.equals("") && !profitCenter.equals("")){
		    							assignBean	=	(MsPcPlantAssgnSpTbl)dao.checkPcPlantAssgnSpTbl(msMat.getMaterialServiceSpId(),location,profitCenter);
		    							String id =	getIDFromDesc("locationCode", "locationId", "MasterLocationTbl", location);
	    			                	if(assignBean==null){
		    								assignBean	=	new MsPcPlantAssgnSpTbl();
		    								assignBean.setMsMatServiceHeaderSpTbl(msMat);
		    								
		    								loc	=	new MasterLocationTbl();
		    								loc.setLocationId(Integer.parseInt(id));
		    			                	assignBean.setMasterLocationTbl(loc);
		    			                	
		    			                	profit	=	new  MsProfitCenterSpTbl();
		    			                	profit.setProfitCenterSpId(profitCenter);
		    			                	assignBean.setMsProfitCenterSpTbl(profit);
		    			                	
		    			                	save(assignBean);
		    							}else{
		    								dao.updateStringColumn("MsPcPlantAssgnSpTbl", "msMatServiceHeaderSpTbl.materialServiceSpId",msMat.getMaterialServiceSpId() , "msProfitCenterSpTbl.profitCenterSpId",profitCenter );
		    								dao.updateStringColumn("MsPcPlantAssgnSpTbl", "msMatServiceHeaderSpTbl.materialServiceSpId",msMat.getMaterialServiceSpId() , "masterLocationTbl.locationId",id );
		    							}
		    						}
		    						
		    						/* ========getStorageLocation=========== */
			    					String storeCode =	"";
		    						if(idoc.getElementsByTagName("LGORT")!=null && idoc.getElementsByTagName("LGORT").item(0)!=null){
				    					storeCode	=	idoc.getElementsByTagName("LGORT").item(0).getTextContent();
				    					stoBean		=	(MsStorageLocAssgnSpTbl)getObjectWithTwoConditions("MsStorageLocAssgnSpTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", msMat.getMaterialServiceSpId(), "masterStoreTbl.storeCode", storeCode);
				    					if(stoBean==null){
				    						stoBean	=	new MsStorageLocAssgnSpTbl();
				    						
				    						stoBean.setMsMatServiceHeaderSpTbl(msMat);
				    						store	=	new MasterStoreTbl();
				    	                	String id =	getIDFromDesc("storeCode", "storeId", "MasterStoreTbl", storeCode);
				    	                	store.setStoreId(Integer.parseInt(id));
				    	                	stoBean.setMasterStoreTbl(store);
				    	                	
				    	                	save(stoBean);
				    					}
			    					}
		    						
			    					/* ========getPriceControl=========== */
		    						String vprsv="",verpr="",stprs="",peinh="",bklas="";
		    						if(idoc.getElementsByTagName("VPRSV")!=null && idoc.getElementsByTagName("VPRSV").item(0)!=null){
				    					vprsv	=	idoc.getElementsByTagName("VPRSV").item(0).getTextContent();
			    					}
			    					if(idoc.getElementsByTagName("VERPR")!=null && idoc.getElementsByTagName("VERPR").item(0)!=null){
				    					verpr	=	idoc.getElementsByTagName("VERPR").item(0).getTextContent();
			    					}
									if(idoc.getElementsByTagName("STPRS")!=null && idoc.getElementsByTagName("STPRS").item(0)!=null){
										stprs	=	idoc.getElementsByTagName("STPRS").item(0).getTextContent();
									}
									if(idoc.getElementsByTagName("PEINH")!=null && idoc.getElementsByTagName("PEINH").item(0)!=null){
										peinh	=	idoc.getElementsByTagName("PEINH").item(0).getTextContent();
									}
									if(idoc.getElementsByTagName("BKLAS")!=null && idoc.getElementsByTagName("BKLAS").item(0)!=null){
										bklas	=	idoc.getElementsByTagName("BKLAS").item(0).getTextContent();
									}
									
									if(!vprsv.equals("") || !verpr.equals("") || !stprs.equals("") || !peinh.equals("") || !bklas.equals("") ){
										priceBean	=	(MsPriceControlTbl)getObject("MsPriceControlTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", msMat.getMaterialServiceSpId(), 0, 0);
										if(priceBean==null){
											priceBean	=	new MsPriceControlTbl();
											priceBean.setPriceControl(vprsv);
							                priceBean.setMovingPrice(Double.parseDouble(verpr));
							                priceBean.setStandardPrice(Double.parseDouble(stprs));
							                priceBean.setPriceUnit(peinh);
							                priceBean.setMsMatServiceHeaderSpTbl(msMat);
							                if(!bklas.equals("")){
							                	val	=	new  MsValuationClassSpTbl();
							                	val.setValuationClassSpId(bklas);
							                	priceBean.setMsValuationClassSpTbl(val);
							                }
							                save(priceBean);
										}else{
											if(!vprsv.equals("")){
												priceBean.setPriceControl(vprsv);
											}
											if(!verpr.equals("")){
												priceBean.setMovingPrice(Double.parseDouble(verpr));
											}
											if(!stprs.equals("")){
												priceBean.setStandardPrice(Double.parseDouble(stprs));
											}
											if(!peinh.equals("")){
												priceBean.setPriceUnit(peinh);
											}
											if(!bklas.equals("")){
							                	val	=	new  MsValuationClassSpTbl();
							                	val.setValuationClassSpId(bklas);
							                	priceBean.setMsValuationClassSpTbl(val);
							                }
											priceBean.setMsMatServiceHeaderSpTbl(msMat);
											update(priceBean);
										}
									}
				    			}
			    			}  
						} 
						
						File del	=	new File(f.getAbsolutePath());
	                	boolean delFlag	=	del.delete();
	                	if(delFlag){
	                		
	                	}else{
	                		
	                	}
					}
				}
			 
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return flag;
		}		
				
	
	/**
	 * GovindaRaju
     * @param getting object from table .
     * @return ArrayList.
     */
	public ArrayList tableDetailsList(String tableName, String columName, String columValue,String columName2,String columValue2,String columName3, String columValue3) {
		ArrayList list				=	   null;
		boolean firstClause 		= 	   true;
		Session session 		    =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
			if(columName!=null && !columName.equals("") && columValue!=null && !columValue.equals("")){
				queryBuf.append(" where c."+columName+"='"+columValue+"'");
				firstClause 		= 	false;
			}if(columName2!=null && !columName2.equals("") && columValue2!=null && !columValue2.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName2+"='"+columValue2+"'");
				firstClause 		= 	false;
			}
			if(columName3!=null && !columName3.equals("") &&  columName3!=null  && !columValue3.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName3+"='"+columValue3+"'");
				firstClause 		= 	false;
			}
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
	//for autocomplate manager
	public ArrayList searchHealthCheckServicesForAutoComplete(String term) {
		ArrayList list				=	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 	= 	(ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,(select ms.masterMaterialGroupSpTbl.materialGroupSpDesc from MsMatServiceHeaderSpTbl ms where ms.materialServiceSpId=m.materialServiceSpId), m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and m.deleteFlag='0' and  (m.masterBillHeadsTbl.billHeadsCode='Z3' and m.mtposMara='ERLA') and ((UPPER(m.materialDesc) like '%"+term+"%') or  (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%') or (UPPER(m.masterDepartmentTbl.departmentDesc) like '%"+term+"%') ) ").setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
	
	/**
	 * GovindaRaju
     * @param getting object from table .
     * @return ArrayList.
     * auto Complete
     */
	public ArrayList searchPanelServices(String term) {
		ArrayList list				=	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 	= 	(ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,(select ms.masterMaterialGroupSpTbl.materialGroupSpDesc from MsMatServiceHeaderSpTbl ms where ms.materialServiceSpId=m.materialServiceSpId),m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where (m.mtposMara='ZLEI') and m.deleteFlag='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or  (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%') or (UPPER(m.masterDepartmentTbl.departmentDesc) like '%"+term+"%') ) ").setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	/**
	 * GovindaRaju
     * @param getting object from table .
     * @return ArrayList.
     */
	public ArrayList allInvestigationServices(String term){
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();
			
			list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,m.masterMaterialGroupSpTbl.materialGroupSpDesc,m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc,isOpenMateral from MsMatServiceHeaderSpTbl m where (m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and m.deleteFlag='0' and m.mtposMara not in ('ERLA','NORM')) and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%') or (UPPER(m.masterDepartmentTbl.departmentDesc) like '%"+term+"%'))").setMaxResults(40).list();
			session.getTransaction().commit();
			
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;
	}
	
	/**
	 * GovindaRaju
     * @param getting object from table .
     * @return ArrayList.
     */
	public ArrayList allInvestigationServicesForClinicalRecord() {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery("from MsMatServiceHeaderSpTbl m where (m.masterBillHeadsTbl.billHeadsCode='Z3' and m.deleteFlag='0' and m.mtposMara='LEIS' and m.masterMaterialGroupSpTbl.materialGroupSpId in(29,38)) or ( m.mtposMara='ZER1')  or (m.masterBillHeadsTbl.billHeadsCode='Z4')").list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	
	
	/**
	 * GovindaRaju
     * @param getting object from table .
     * @return ArrayList.
     */
	public ArrayList allInvestigationServicesForClinicalRecordAutoComplte(String term, String screenName) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			if(screenName!=null && !screenName.equals("") && screenName.equals("lab"))
			list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,(select ms.masterMaterialGroupSpTbl.materialGroupSpDesc from MsMatServiceHeaderSpTbl ms where ms.materialServiceSpId=m.materialServiceSpId), m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where (m.mtposMara in ('LEIS' ,'ZER1','ZERL','ZLEI','ZSUR') and m.masterDepartmentTbl.deptId='1046' and m.deleteFlag='0' and m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%'))) or m.materialServiceSpId='CHHC0000059' ").list();
			else
				list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,(select ms.masterMaterialGroupSpTbl.materialGroupSpDesc from MsMatServiceHeaderSpTbl ms where ms.materialServiceSpId=m.materialServiceSpId), m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where (m.mtposMara in ('LEIS' ,'ZER1','ZERL','ZLEI','ZSUR') and m.deleteFlag='0' and m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%'))) or m.materialServiceSpId='CHHC0000059' ").list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	//For BloodBank
	public ArrayList searchServicesForBloodBank(String term) {
		ArrayList list  =  null;
		Session session  = HibernateUtil.getSessionFactory().openSession();
		try {
			list = new ArrayList();
			session.beginTransaction();	
			list = (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc from MsMatServiceHeaderSpTbl m where m.masterMaterialGroupSpTbl.materialGroupSpId='19' and m.deleteFlag='0'  and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  )  ").list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	
	/*Uday Shankar .S
	 * added method for getting all available servies based on PatientId and episodeId
	 * getAllAvailableSerices 
	 * */
	public ArrayList getAllAvailableSerices(String patientId, String episodeId, String serName){
		ArrayList list		=	   null;
		Session session 	=	   HibernateUtil.getSessionFactory().openSession();
		
		try{
			list			=	   new ArrayList(); //((UPPER(m.materialDesc) like '%"+term+"%')
			list = (ArrayList)session.createQuery("select e.serviceAlias,e.serviceRenderedId,e.servicePrice,e.quantity,e.masterMaterialGroupSpTbl.materialGroupSpId, e.masterMaterialGroupSpTbl.materialGroupSpDesc, e.msMatServiceHeaderSpTbl.materialServiceSpId from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"'and e.episodeDetailsTbl.episodeId='"+episodeId+"' and (UPPER(e.serviceAlias) like '%"+serName+"%') and e.deleteFlag=1 and e.paymentFlag=0").setMaxResults(40).list();
			session.beginTransaction();	
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		
		return list;
		
	}
	
	
	/**
	 * GovindaRaju
     * @param getting object from table .
     * @return ArrayList.
     */
	public ArrayList allInvestigationServicesForModifyPriceAutoComplte(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,(select ms.masterMaterialGroupSpTbl.materialGroupSpDesc from MsMatServiceHeaderSpTbl ms where ms.materialServiceSpId=m.materialServiceSpId), m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where m.masterBillHeadsTbl.billHeadsCode not in ('ZC','Z5') and m.deleteFlag='0'  and m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%'))").setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	
	/**
	 * Anil Kumar
     * @param getting object from table .
     * @return ArrayList.
     */
	public ArrayList searchRTDPackageServices(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,(select mm.masterMaterialGroupSpTbl.materialGroupSpDesc from MsMatServiceHeaderSpTbl mm where mm.materialServiceSpId=m.materialServiceSpId),m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where  m.deleteFlag='0' and m.masterBillHeadsTbl.billHeadsCode='Z10' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%'))").setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
////Addad by spandana for external referral screen to get latest inserted id
public long maxExternalReferralID(){
		
		Session session  					=	HibernateUtil.getSessionFactory().openSession();
		long i = 0;
		ArrayList list = new ArrayList();
		try {						
			session.beginTransaction();
			String qry 	 	= 	"select max(e.externalReferralId) from ExternalReferralHeaderTbl e";
			Query objqry 	= 	session.createQuery(qry);
			list 		 	=	(ArrayList) objqry.list();
			i  	= 	Integer.parseInt(list.get(0).toString());	
			i = i+1;
			session.getTransaction().commit();
		  }catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}
			finally {
				if(session.isOpen()){
					session.close();
				}
			}
		  return i;
		  
		  
		  
	}
	
	public ArrayList searchIPDPackageServices(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,m.masterMaterialGroupSpTbl.materialGroupSpDesc,m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where  m.deleteFlag='0' and m.masterBillHeadsTbl.billHeadsCode='Z0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%'))").setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	/**
	 * Anil Kumar
     * @param getting object from table .
     * @return ArrayList.
     */
	public ArrayList searchIPDPackages(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery("select m.msMatServiceHeaderSpTbl.materialServiceSpId,m.msMatServiceHeaderSpTbl.materialDesc,m.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId,(select max(mm.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpDesc) from IpdPackageHdrTbl mm where mm.msMatServiceHeaderSpTbl.materialServiceSpId=m.msMatServiceHeaderSpTbl.materialServiceSpId),m.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId,m.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc,m.validityFrom,m.validityTo,m.ipdPackageHdrId from IpdPackageHdrTbl m where m.msMatServiceHeaderSpTbl.deleteFlag='0' and ((UPPER(m.msMatServiceHeaderSpTbl.materialDesc) like '%"+term+"%') or (UPPER(m.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+term+"%') or (UPPER(m.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc) like '%"+term+"%'))").setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	/**
	 * GovindaRaju
     * @param getting object from table .
     * @return ArrayList.
     */
	public ArrayList searchSpecialities(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list						  = 	(ArrayList)session .createQuery("select deptId,departmentDesc,departmentCode from MasterDepartmentTbl where departmentCode like 'SPE%' and (UPPER(departmentDesc) like '%"+term+"%')").setMaxResults(40).list();
			//(departmentCode like 'S%' or departmentCode like 'L%') 
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	
	/**
     * @return getting Service Entity id and description in HashTable .
     * @author Govindaraju
     */
	public Hashtable getDivisionEntityList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("divisionId","divisionDesc","MasterDivisionTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	public Hashtable getRefMedEntityList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("referenceId","referenceName","MasterReferenceMediumTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	
	// Start of Phani Methods

	/**
	 * object to be deleted 
	 * @param bean
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public boolean delete(Object bean) {
		boolean flag 	= 	false;
		Session session = 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.delete(bean);
			session.getTransaction().commit();
			flag 		= 	true;
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	/**
	 * getting Service Entity id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla
     */
	public Hashtable getServiceEntityList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("serviceEntityId","serviceEntityDesc","MasterServiceEntityTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}

	/**
	 * getting Location id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla
     */
	public Hashtable getLocationList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("locationId","locationDesc","MasterLocationTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	/*public Hashtable getFollowupTypeList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("opFollowupTypeId","followupTypeDesc","MasterFollowupTypeTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}*/
	/**
	 * getting Report code and description in Hashtable
     * @return 
     */
	public Hashtable getReportsList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameStr("reportsCode","reportsDesc","MasterReportsTbl","","","",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	public Hashtable getReportsListBasedOnUser(int userId,String reportFlag ) {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterReportsIdsAndDesc(userId,reportFlag);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getBuildingList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("buildingId","buildingDesc","MasterBuildingTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getFloorList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames11("floorId","floorDesc","MasterFloorTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	public Hashtable getNursingStationList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("nursingStationId","nursingStationDesc","MasterNursingStationTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * getting Division id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla
     */
	public Hashtable getDivisionList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("divisionId","divisionDesc","MasterDivisionTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * getting Profit Center Hierarchy id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla
     */
	public Hashtable getPchList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("profitCenterHierarchyId","profitCenterHierarchyDesc","MasterProfitCenterHierarchyTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}	
	
	/**
	 * getting Profit Center Group id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla
     */
	public Hashtable getPcgList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("profitCenterGroupId","profitCenterGroupDesc","MasterProfitCenterGroupTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * getting Cost Center Hierarchy id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla
     */
	public Hashtable getCchList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("costCenterHierarchyId","costCenterHierarchyDesc","MasterCostCenterHierarchyTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}	
	
	/**
	 * getting Cost Center Group id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla
     */
	public Hashtable getCcgList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("costCenterGroupId","costCenterGroupDesc","MasterCostCenterGroupTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * getting Episode Description and Division Description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla
     */
	public Hashtable getEpisodeType() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames1("episodeDesc","divisionDesc","MasterDivisionTbl","",0,"",0);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting payer plan id and description in Hashtable
     * @return  
     * author Phanikumar Pullabhatla
     */
	public Hashtable getPayerPlanList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("payerPlanId","payerPlan","MasterPayerPlanTbl","",0,"",0);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Reference Doctor id and Name in Hashtable
     * @return 
     * author Phanikumar Pullabhatla
     */
	public Hashtable getRefDoctorList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameAndInFun("employeeId","firstName","EmpDetailsTbl","masterEmpTypeTbl.empTypeId","1086,1106","",0,"employementStatus");
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Emergency nurse id and Name in Hashtable 
     * @return 
     * author Phanikumar Pullabhatla
     */
	public Hashtable getEmergencyNurseList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNamesByString("employeeId","firstName","EmpDetailsTbl","masterEmpTypeTbl.empDesc","Emergency Nurse");
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/** 
	 * getting payerPlan id's based on customerGroup
	 * @param customerGroupId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getPayerPlansByCustomerGroup(Integer customerGroupId) {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("payerPlanId","payerPlan","MasterPayerPlanTbl","masterCustomerGroupTbl.customerGroupId",customerGroupId,"",0);
		} catch(Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting PayerPlans id and desciption using pricingTypeId
	 * @param pricingTypeId
	 * @return
	 */
	public Hashtable getPayerPlansByPricingType(Integer pricingTypeId) {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("payerPlanId","payerPlan","MasterPayerPlanTbl","masterPricingTypeTbl.pricingTypeId",pricingTypeId,"",0);
		} catch(Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/** 
	 * getting Test id's based on SampleType
	 * @param sampleTypeId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getTestListFromSampleType(Integer sampleTypeId) {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("testId","testDesc","MasterTestTbl","masterSampleTypeTbl.sampleTypeId",sampleTypeId,"",0);
		} catch(Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Base Unit id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla
     */
	public Hashtable getBaseUnitList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("baseUnitId","baseUnitDesc","MasterBaseUnitTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * getting Profit Center id and description in Hashtable
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getProfitCenterList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("profitCenterId","profitCenterLongDesc","MasterProfitCenterTbl","",0,"",0);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	/**
	 * getting Profit Center id and description in Hashtable
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getProfitCenterGroupList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("profitCenterGroupId","profitCenterGroupDesc","MasterProfitCenterGroupTbl","",0,"",0);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting radiology test type in Hashtable
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getTestTypeList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("testTypeId","testTypeDesc","MasterRadiologyTestTypeTbl","",0,"",0);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Drug Categories in Hashtable
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getDrugCategoryList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("drugCategoryId","drugCategoryDesc","MasterDrugCategoryTbl","",0,"",0);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/** 
	 * getting sub stores from Location
	 * @param locationId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getSubStoresFromLocation(Integer locationId) {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getSubStoresFromLocation("masterStoreTbl.storeId","masterStoreTbl.storeDesc","StoreAssignmentTbl","masterLocationTbl.locationId",locationId);
		} catch(Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/** 
	 * getting Central store from Location
	 * @param locationId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getCentralStoreFromLocation(Integer locationId) {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getCentralStoreFromLocation("masterStoreTbl.storeId","masterStoreTbl.storeDesc","StoreAssignmentTbl","masterLocationTbl.locationId",locationId);
		} catch(Exception e) {
			log.error(e);
		}
		return ht;
	}

	/**
	 * getting Service Prices from Payer
	 * @param serviceId
	 * @param payerId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String getServicePriceFromPayer(String serviceId, String payerId) {
		String serPrice = 	"";
		try {
			serPrice 	=	dao.getServicePriceFromPayer1(payerId,serviceId);
		} catch (Exception e) {
			log.error(e);
		}
		return serPrice;
	}
	
	/**
	 * getting Service Prices from Payer
	 * @param serviceId
	 * @param payerId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	/**
	 * getting Service r
	 * @param serviceId
	 * @param payerId
	 * @return
	 */
	public String getProcedureService(String serviceId) {
		String serPrice = 	"";
		try {
			serPrice 	=	dao.getProcedureService(serviceId);
		} catch (Exception e) {
			log.error(e);
		}
		return serPrice;
	}
	
	/**
	 * getting Service Prices from Payer
	 * @param serviceId
	 * @param payerId
	 * @return
	 * author Govindaraju V
	 */
	/**
	 * getting service pricing type in Hashtable
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getServicesPricingTypeList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("pricingTypeId","pricingTypeDesc","MasterPricingTypeTbl","pricingTypeId",1001,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * getting Pricing Procedure(payerplan) using pricing type id
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getPricingProcedure(Integer pricingTypeId) {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("payerPlanId","payerPlan","MasterPayerPlanTbl","masterPricingTypeTbl.pricingTypeId",pricingTypeId,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}

	/**
	 * getting Departments having beds using ServiceGroup(1014/Room Rent)
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getDepartmentsHavingBeds(int serviceGroup) {
		Hashtable ht 	= 	new Hashtable();
		try {			
			ht 			=	dao.getDepartmentsHavingBeds(serviceGroup);
		} catch(Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting ConditionType id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla
     */
	public Hashtable getConditionTypeList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("conditionTypesId","conditionTypesName","MasterConditionTypesTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * getting Condition Types id and desciption using pricingTypeId
	 * @param pricingTypeId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getConditionTypesByPricingType(Integer pricingTypeId) {
		
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("conditionTypesId","conditionTypesName","MasterConditionTypesTbl","masterPricingTypeTbl.pricingTypeId",pricingTypeId,"",0);
		} catch(Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting bed Details using patientId
	 * @param patientId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String getBedDetails(String patientId,String payer,String payerTarrif,String customerGrp,Double interPatCat) {
		String bedValue = 	"";
		try {
			bedValue 	=	dao.getBedDetails(patientId,payer,payerTarrif,customerGrp,interPatCat);
		} catch (Exception e) {
			log.error(e);
		}
		return bedValue;
	}
	
	/**
	 * getting bed Details using patientId
	 * @param patientId
	 * @return
	 * author Govindaraju
	 */
	public String getEmgBedDetails(String patientId,String payer,String customerGrp,Double interPatCat) {
		String bedValue = 	"";
		try {
			bedValue 	=	dao.getEmgBedDetails(patientId,payer,customerGrp,interPatCat);
		} catch (Exception e) {
			log.error(e);
		}
		return bedValue;
	}
	
	/**
	 * getting service Details through AJAX(Episode)
	 * @param serviceId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String getServiceListAjax(String serviceId,String username) {
		String service 	= 	"";
		try {
			service 	=	dao.getServiceListAjax(serviceId,username);
		} catch (Exception e) {
			log.error(e);
		}
		return service;
	}
	
	/**
	 * getting Periphral Pulses id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getPeriphralPulsesList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("periphralPulsesId","periphralPulsesDesc","MasterPeriphralPulsesTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Oral Cavity id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getOralCavityList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("oralCavityId","oralCavityDesc","MasterOralCavityTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Neck Exam id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getNeckExamList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("neckExamId","neckExamDesc","MasterNeckExamTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Anesthesia Plan id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getAnesthesiaPlanList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("anesthesiaPlanId","anesthesiaPlanDesc","MasterAnesthesiaPlanTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting ASA Classification id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getASAClassificationList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("asaClassificationId","asaClassificationDesc","MasterAsaClassificationTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting MallumPatti Classes id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getMallumPattiClassesList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("mallumpattiClassessId","mallumPattiClassessShortDesc","MasterMallumpattiClassessTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}

	/**
	 * getting MallumPatti Classes Long Description from id
	 * @param Id
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String getMallumpattiLongDesc(Integer Id) {
		
		String desc 	= "";
		try {
			desc 		=	dao.getDescFromId("mallumpattiClassessId","mallumpattiClassessLongDesc","MasterMallumpattiClassessTbl",Id);
		} catch (Exception e) {
			log.error(e);
		}
		return desc;
	}	
	
	/**
	 * getting NYHA Classification id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getNYHAClassificationList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("nyhaClassificationId","nyhaClassificationShortDesc","MasterNyhaClassificationTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}

	/**
	 * getting NYHA Classification Long Description from id
	 * @param Id
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String getNYHALongDesc(Integer Id) {
		
		String desc 	= "";
		try {
			desc 		=	dao.getDescFromId("nyhaClassificationId","nyhaClassificationLongDesc","MasterNyhaClassificationTbl",Id);
		} catch (Exception e) {
			log.error(e);
		}
		return desc;
	}
	
	/**
	 * getting ROS Examination Description from id
	 * @param Id
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String getRosExaminationDescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("examinationId","examinationDesc","MasterRosExaminationTbl",Id);
		} catch (Exception e) {
			log.error(e);
		}
		return desc;
	}
	
	/**
	 * getting Anesthesia Type id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getAnesthesiaTypeList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("anesthesiaTypeId","anesthesiaTypeDesc","MasterAnesthesiaTypeTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Antisialogogue id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getAntisialogogueList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("antisialogogueId","antisialogogueDesc","MasterAntisialogogueTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Ett Size id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getEttSizeList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("ettSizeId","ettSizeDesc","MasterEttSizeTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Induction Agent id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getInductionAgentList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("inductionAgentId","inductionAgentDesc","MasterInductionAgentTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Inhalation Agent id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getInhalationAgentList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("inhalationAgentId","inhalationAgentDesc","MasterInhalationAgentTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting IV Cath id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getIvCathList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("ivcathId","ivcathDesc","MasterIvcathTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Muscle Relaxant id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getMuscleRelaxantList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("muscleRelaxantId","muscleRelaxantDesc","MasterMuscleRelaxantTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Narcotics id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getNarcoticsList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("narcoticsId","narcoticsDesc","MasterNarcoticsTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Ventilation id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getVentilationList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("ventilationId","ventilationDesc","MasterVentilationTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Patient Position id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getPatientPositionList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("patientPositionId","patientPositionDesc","MasterPatientPositionTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting IntraOp Complications id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getIntraOpComplicationsList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("intraOpComplicationsId","intraOpComplicationsDesc","MasterIntraOpComplicationsTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}

	/**
	 * getting Employees id and name in Hashtable by Emp Type 
	 * @param empType
	 * @return
	 * author Phanikumar Pullabhatla 
	 */
	public Hashtable getEmpListByEmpType(String empType) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getEmpListByEmpType(empType);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Services id and name in Hashtable For OT
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getServiceListForOT() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getServiceListForOT();
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting equipment id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getEquipmentDetailsList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames1("equipmentId","equipmentDesc","EquipmentDetailsTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Invasive LineIn Situ id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getInvasiveLineInSituList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("invasiveLineInSituId","invasiveLineInSituDesc","MasterInvasiveLineInSituTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht;
	}

	/**
	 * getting Drug Details from DrugId
	 * @param drugId
	 * @param locationId
	 * @param storeId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String getDrugDetails(Integer drugId,int locationId,int storeId) {
		
		String drug		= 	"";
		try {
			drug 		=	dao.getDrugDetails(drugId,locationId,storeId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return drug;
	}
	
	/**
	 * checking Drug Valid or Not
	 * @param drugId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public boolean drugValid(Integer drugId) {
		
		boolean flag	= 	false;
		try {
			flag 		=	dao.drugValid(drugId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return flag;
	}
	
	/** 
	 * getting Department from Employee
	 * @param employeeId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getDepartmentFromEmployee(int employeeId) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("masterDepartmentTblByDeptId.deptId","masterDepartmentTblByDeptId.departmentDesc","EmpDetailsTbl","employeeId",employeeId,"",0);
		} catch(Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/** 
	 * getting Department from Employee
	 * @param employeeId
	 * @return
	 * author Akshat
	 */
	public Integer getDepartmentIdFromEmpId(int employeeId) {
		
		Integer ht	= 	0;
		try {
			ht 			=	dao.getDeptFromEmpId(employeeId);
		} catch(Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Return reason id and description in Hashtable
     * @return 
     * author Phanikumar Pullabhatla 
     */
	public Hashtable getReturnReasonList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("reasonId","reasonDesc","MasterReasonReturnTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht;
	}

	/**
	 * getting Vendor Account Group Current Running Number
	 * @param vagId
	 * @return
	 * author Phanikumar Pullabhatla 
	 */
	public String getVendorAGCurrentRunningNumber(int vagId){
		String nextNumber	=	null;
		try {
			nextNumber 	= 	dao.getVendorAGCurrentRunningNumber(vagId);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return nextNumber;
	}

	/**
	 * updating Vendor Account Group Current Running Number
	 * @param vagId
	 * @param currentNumber
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public boolean updateVendorAGCurrentRunningNumber(int vagId,String currentNumber){
		boolean isUpdate=	true;
		try {
			isUpdate 	= 	dao.updateVendorAGCurrentRunningNumber(vagId,currentNumber);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return isUpdate;
	}
	
	/**
	 * getting Customer Account Group Current Running Number
	 * @param cagId
	 * @return
	 * author Phanikumar Pullabhatla 
	 */
	public String getCustomerAGCurrentRunningNumber(int cagId){
		String nextNumber	=	null;
		try {
			nextNumber 	= 	dao.getCustomerAGCurrentRunningNumber(cagId);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return nextNumber;
	}

	/**
	 * updating Customer Account Group Current Running Number
	 * @param cagId
	 * @param currentNumber
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public boolean updateCustomerAGCurrentRunningNumber(int cagId,String currentNumber){
		boolean isUpdate=	true;
		try {
			isUpdate 	= 	dao.updateCustomerAGCurrentRunningNumber(cagId,currentNumber);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return isUpdate;
	}

	/**
	 * getting CustomerMaster AccountGroup List.
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getCustomerAccountGroupList(){
		Hashtable ht	= 	new Hashtable();;
		try{
			ht 			=	dao.getMasterTableIdsAndNames("cagId","cagDesc","MasterCustomerAccountGroupTbl","",0,"",0);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/** 
	 * getting Currency from Service Entity
	 * @param serviceEntityId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getCurrencyFromServiceEntity(int serviceEntityId) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("masterCurrencyTbl.currencyId","masterCurrencyTbl.currencyDesc","MasterServiceEntityTbl","serviceEntityId",serviceEntityId,"",0);
		} catch(Exception e) {
			 
			log.error(e);
		}
		return ht;
	}

	/** 
	 * getting Document Type from Service Entity
	 * @param serviceEntityId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getDocTypeFromServiceEntity(int serviceEntityId) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("masterDocumentTypeTbl.documentTypeId","masterDocumentTypeTbl.documentTypeDesc","DocumentTransactionTbl","masterServiceEntityTbl.serviceEntityId",serviceEntityId,"",0);
		} catch(Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/** 
	 * getting Document Number from Document Type
	 * @param docType
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String getDocNumberFromDocType(int docType) {
		
		String desc	 	= "";
		try {
			desc 		=	dao.getDocNumberFromDocType("masterDocumentTypeTbl.documentTypeId","externalNoRange","NumberRangesTbl",docType);
		} catch(Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	/** 
	 * getting Posting Period from Posting Date
	 * @param docType
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String getPostingPeriodFromDate(int docType) {
		
		String desc	 	= "";
		try {
			desc 		=	dao.getDescFromId("masterDocumentTypeTbl.documentTypeId","externalNoRange","NumberRangesTbl",docType);
		} catch(Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	/** 
	 * getting Cost Center from Service Entity
	 * @param serviceEntityId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getCostCenterFromServiceEntity(int serviceEntityId) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("masterCostCenterTbl.costCenterId","masterCostCenterTbl.costCenterShortDesc","CostCenterAssignmentTbl","masterServiceEntityTbl.serviceEntityId",serviceEntityId,"",0);
		} catch(Exception e) {
			 
			log.error(e);
		}
		return ht;
	}

	/**
	 * getting Group from Service Entity
	 * @param id
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getGroupFromServiceEntity(int seId) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("masterGroupTbl.groupId","masterGroupTbl.groupDesc","SeGroupAssignmentTbl","masterServiceEntityTbl.serviceEntityId",seId,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * getting Wards from Department
	 * @param deptId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getWardsByDepartmentId(Integer deptId) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNamesForDistinct("masterWardTbl.wardId","masterWardTbl.wardName","WardDeptAssignmentTbl","masterDepartmentTbl.deptId",deptId,"",0);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	// End of Phani Methods
	// material master methods
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getMoleculeDetailList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("moleculeId","moleculeDesc","MasterMoleculeTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getDrugCategorieList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("drugCategoryId","drugCategoryDesc","MasterDrugCategoryTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getRadiologyTestTypeList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("testTypeId","testTypeDesc","MasterRadiologyTestTypeTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getFilmTypeList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("filmTypeId","filmTypeDesc","MasterFilmTypeTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     * Updated by vijaya kumar
     */
	public Hashtable getLabsList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("laboratorySpId","laboratorySpDesc","MsLaboratorySpTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getSampleTypeList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("sampleTypeId","sampleTypeDesc","MasterSampleTypeTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getContainerTypeList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("containerTypeId","containerTypeDesc","MasterContainerTypeTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getTestMethodList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("testMethodId","testMethodDesc","MasterTestMethodTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getBuyingGroupList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("buyingGroupId","buyingGroupDesc","MasterBuyingGroupTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getOrderUnitList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("orderUnitId","orderUnitDesc","MasterOrderUnitTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getABCIndicatorList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("abcIndicatorId","abcIndicatorDesc","MasterAbcIndicatorTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getMrpTypeList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("mrpTypeId","mrpTypeDesc","MasterMrpTypeTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getLotSizeList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("lotSizeId","lotSizeDesc","MasterLotsizeTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getValuationClassList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("valuationClassId","valuationClassDesc","MasterValuationClassTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getFormOfDosageList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameStrAndInFun("formOfDosageSpId","formOfDosageSpDesc","MsFormOfDosageSpTbl","","");
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getRouteList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameStrAndInFun("routeCode","routeLongDesc","MasterRouteTbl","","");
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getLocationsNotinMaterial(int materialId,int serviceEntityId) {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getLocationsNotinMaterialId(materialId,serviceEntityId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getTestListFromSampleId(String sampleType) {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getTestListFromSampleId(sampleType);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getExternalMaterialGroupList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("externalMaterialGroupId","externalMaterialGroupDesc","MasterExternalMaterialGroupTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     * @Jayasree.Y
     */
	public Hashtable getMaterialGroupPackingList() {
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("materialGroupPackingId","materialGroupPackingDesc","MasterMaterialGroupPackingTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	// end of material master methods
	
	
	
	/**
     * @return getting FiscalYearVariant id and description in HashTable .
     * @author Anil Kumar T
     */
	public Hashtable getFiscalYearVarientList(){
		Hashtable ht				= 	new Hashtable();
		try{
			ht 						=	dao.getMasterTableIdsAndNamesForCodeandDescDisplay("fyVariantId","fyVariantCode","fyVariantDesc","MasterFyVariantTbl","",0,"",0);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting Posting Period Variant id and description in HashTable .
     * @author Jayasree.Y
     */
	public Hashtable getPostingPeriodVarientList(){
		Hashtable ht				= 	new Hashtable();
		try{
			ht 						=	dao.getMasterTableIdsAndNames("postingPeriodVariantId","postingPeriodVariantCodeDesc","MasterPostingPeriodVariantTbl","",0,"",0);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting Sales Organization id and description in HashTable .
     * @author Jayasree.Y
     */
	public Hashtable getSalesOrgList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("salesOrganizationId","salesOrganizationDesc","SalesOrganizationTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting Posting Period Variant id and description in HashTable .
     * @author Jayasree.Y
     */
	public Hashtable getAccountTypeList(){
		Hashtable ht				= 	new Hashtable();
		try{
			ht 						=	dao.getMasterTableIdsAndNames("accountTypeId","accountTypeDesc","MasterAccountTypeTbl","",0,"",0);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting Store id and desc in HashTable .
     * @ Author Anil Kumar T
     */
	public Hashtable getStoresList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("storeId","storeDesc","MasterStoreTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting test id and desc in HashTable .
     * @ Author Anil Kumar.T
     */
	public Hashtable getTestList(){
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNamesByString("testId","testDesc","MasterTestTbl","msMatServiceHeaderSpTbl.deleteFlag","0");
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting testparameter id and desc in HashTable .
     * @ Author Anil Kumar.T
     */
	public Hashtable getTestParametersList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("testParamId","parameterLongDesc","MasterTestParametersTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting Ward id and Ward in HashTable .
     * @ Author Anil Kumar T
     */
	public Hashtable getWardsList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("wardId","wardName","MasterWardTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting document type id and desc in HashTable .
     * @ Author Anil Kumar T
     */
	public Hashtable getDocumentTypesList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("documentTypeId","documentTypeDesc","MasterDocumentTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting transaction type id and desc in HashTable .
     * @ Author Anil Kumar T
     */
	public Hashtable getTransactionTypeList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("transactionTypeId","transactionTypeDesc","MasterTransactionTypesTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
     * @return getting transaction type id and desc in HashTable .
     * @ Author Govindaraju V
     */
	public Hashtable getTransactionTypeListFromMasterRoleAssign(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{// 
			ht 						=	dao.getMasterTableIds("masterTransactionTypesTbl.transactionTypeId","masterTransactionTypesTbl.transactionTypeDesc","MasterRoleAssignmentTbl","isScreenDisplay",1,emptyStringValue,emptyIntegerValue);
			//ht 						=	dao.getMasterTableIdsAndNames("masterTransactionTypesTbl.transactionTypeId","masterTransactionTypesTbl.transactionTypeDesc","MasterRoleAssignmentTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting transaction type id and desc in HashTable .
     * @ Author Anil Kumar T
     */
	public Hashtable getTransactionTypeListForInvoice(){
		Hashtable ht				= 	null;
		String condition			=	"1067"+","+"1068";
		try{
			ht 						=	dao.getMasterTableIdsAndNamesWithInCondition("transactionTypeId","transactionTypeDesc","MasterTransactionTypesTbl","transactionTypeId",condition);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
	 *  @ Author Anil Kumar T
	 * @return HashTable
	 */
	public Hashtable getPayTerms(){
	   Hashtable ht= null;
		 try{
		   ht= dao.getMasterTableIdsAndNames("termsLineitemId","paymentTermsDesc","MasterPaymentTermsLineitemTbl","",0,"",0);
		 }
		 catch(Exception e){
		 
		   log.error(e);
		 }
	   return ht; 
	}
	/**
	 *  @ Author Anil Kumar T
	 * @return HashTable
	 */
	public MasterPaymentTermsLineitemTbl getPayTermsDetails(int id){
		MasterPaymentTermsLineitemTbl line= new MasterPaymentTermsLineitemTbl();;
		 try{
			 line= dao.getPayTermsDetails(id);
		 }
		 catch(Exception e){
		 
		   log.error(e);
		 }
	   return line; 
	}
	/**
     * @return getting Store id and desc in HashTable .
     * @ Author Anil Kumar T
     */
	public ArrayList getStoresListByLocationId(Integer criteria){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		ArrayList ht				= 	null;
		try{
			ht 						=	dao.getMasterListById("StoreAssignmentTbl","masterLocationTbl.locationId",criteria,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting MasterTestgroupTestTbl list by passing test group id .
     * @ Author Anil Kumar T
     */
	public ArrayList getTestGroupAssinmrntListByTestGroupId(Integer criteria){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		ArrayList ht				= 	null;
		try{
			ht 						=	dao.getMasterListById("MasterTestgroupTestTbl","masterTestgroupTbl.testgroupId",criteria,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting Store id and desc in HashTable .
     * @ Author Anil Kumar T
     */
	public ArrayList getWardsListByDepartmentId(Integer criteria){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		ArrayList ht				= 	null;
		try{
			ht 						=	dao.getMasterListById("WardDeptAssignmentTbl","masterDepartmentTbl.deptId",criteria,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting gl_ id and gl desc in HashTable .
     * @ Author Govind
     */
	public Hashtable getCOAList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("chartOfAccountsId","chartOfAccountsDesc","ChartOfAccountsTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	public Hashtable getDivList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("salesOrganizationId","salesOrganizationDesc","SalesOrganizationTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public String getCOANameFromId(Integer accountsId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("chartOfAccountsId","chartOfAccountsDesc","ChartOfAccountsTbl",accountsId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getSalesNameFromId(Integer accountsId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("salesOrganizationId","salesOrganizationDesc","SalesOrganizationTbl",accountsId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getCANameFromId(Integer accountsId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("controlAreaId","controlAreaDesc","MasterControlAreaTbl",accountsId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	/**
     * @return getting controlAreaId and controlAreaDesc in HashTable .
     * @ Author susheel
     */
	public Hashtable getContAreaList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("controlAreaId","controlAreaDesc","MasterControlAreaTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);		
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public String getControlAreaNameFromId(Integer controlAreaId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("controlAreaId","controlAreaDesc","MasterControlAreaTbl",controlAreaId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	/**
     * @param getting Change Detail List .
     * @return ArrayList.
     * @ Author Jayasree.Y
     */
	public ArrayList getChangeDetails(String id,String tableName){
		ArrayList tableList		=	new ArrayList();	
		try{
			tableList 			= 	dao.getChangeDetail(id,tableName);
		}catch(Exception e){ log.error(e);
		}
		return tableList;
	}
	/**
     * @param getting Change Assign Detail List .
     * @return ArrayList.
     * @ Author Jayasree.Y
     */
	public ArrayList getChangeAssignDetails(String id,String columnName){
		ArrayList tableList		=	new ArrayList();	
		try{
			tableList 			= 	dao.getChangeAssignDetail(id,columnName);
		}catch(Exception e){ log.error(e);
		}
		return tableList;
	}
	/**
     * @param getting id From description .
     * @return String.
     *  @ Author Jayasree.Y
     */
	public String getIDFromDesc(String desc,String id,String tableName,String value) {		
		String description		=	"";
		try {
			description 		=	dao.getIDFromDesc(desc,id,tableName,value);
		}catch(Exception e){
			 
			log.error(e);
		}
		return description;
	}
	
	/**
     * @return getting accountGp id and desc in HashTable .
     * @ Author Govindaraju 
     */
	public Hashtable getAccountGroupMasterList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("accountGroupId","accountGroupDesc","MasterAccountGroupTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting serviceEntity desc  .
     * @ Author Govindaraju 
     */
	public String getServiceEntityNameFromServiceEntityId(Integer serviceEntity) {
		String sEntity = "";
		try {
			sEntity =dao.getDescFromId("serviceEntityId", "serviceEntityDesc", "MasterServiceEntityTbl", serviceEntity);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return sEntity;
	}
	/**
     * @return getting accountGp id and desc in HashTable .
     * @ Author Govindaraju 
     */
	public String getAccountGroupNameFromId(Integer accountGroupId) {
		String sEntity = "";
		try {
			sEntity =dao.getDescFromId("accountGroupId", "accountGroupDesc", "MasterAccountGroupTbl", accountGroupId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return sEntity;
	}
	/**
     * @return getting AccountGroup list.
     * @return Hashtable.
     * @author ramesh.sp
     */
	public Hashtable getAccountGroupList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("accountGroupId","accountGroupDesc","MasterAccountGroupTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
     * @return getting VendorMasterAccountGroup list.
     * @return Hashtable.
     * @author Govindaraju
     */
	public Hashtable getVendorAccountGroupList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("vagId","vagDesc","MasterVendorAccountGroupTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/** 
     * @param getting General Ledger  desc from Id .
     * @return String (GL desc).
     * @author ramesh.sp*/
	public String getChartOfAccountDescFromID(Integer glID) {
		String desc = "";
		try {
			desc =dao.getDescFromId("chartOfAccountsId","chartOfAccountsDesc","ChartOfAccountsTbl",glID);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	/** 
     * @param getting ward desc from Id .
     * @return String (ward desc).
     * @author ramesh.sp*/ 
	public String getWardNameFromWardId(Integer wardId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("wardId","wardName","MasterWardTbl",wardId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}	
	
	/** 
     * @param getting ActivityAreadesc from  ward Id.
     * @return String.
     * @author ramesh.sp*/
	public String getActivityAreaNameFromActivityAreaId(Integer wardId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("activityAreaId","activityAreaDesc","MasterActivityAreaTbl",wardId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	/**
	 * Converting Date tO Age for ID Card
	 * @param dobDate
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String convertDatetoAgeForIDCard(String dobDate) {
		int year[] = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 30 };
		int leapYear[] = { 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 30 };
		int age_day = 0;
		int age_mon = 0;
		int age_year = 0;
		String age = "";
		SimpleDateFormat df = 	new SimpleDateFormat(getDateFormat());
		String convertedDate	=	convertDateFormat1(dobDate,getDateFormat(),"dd/MM/yyyy");
		Date dob;
		try {
			dob 			= 	df.parse(convertedDate);
			if(dob!=null)   {
				if (dob.after(new Date(System.currentTimeMillis()))) {
					
				} else {
					Calendar c = Calendar.getInstance();
					Date currDate = new java.sql.Date(c.getTimeInMillis());
					if(dob!=null){
						if (currDate.getDate() >= dob.getDate()) {
							if (currDate.getMonth() >= dob.getMonth()) {
								age_mon = ((currDate.getMonth() + 1) - (dob.getMonth() + 1));
								age_year = currDate.getYear() - dob.getYear();
							} else {
								age_mon =((currDate.getMonth() + 1 + 12) - (dob.getMonth() + 1));
								age_year = ((currDate.getYear() - 1) - dob.getYear());
							}
							age_day = currDate.getDate() - dob.getDate();
						} else {
							if (new GregorianCalendar().isLeapYear(currDate.getYear())) {
								age_day =	((currDate.getDate() + leapYear[currDate.getMonth()])- dob.getDate());
							} else {
								age_day =	((currDate.getDate() + year[currDate.getMonth()])- dob.getDate());
							}
							if (currDate.getMonth() > dob.getMonth()) {
								age_mon = (currDate.getMonth() - (dob.getMonth() + 1));
								age_year = currDate.getYear() - dob.getYear();
							} else {
								age_mon = ((currDate.getMonth() + 12) - (dob.getMonth() + 1));
								age_year = ((currDate.getYear() - 1) - dob.getYear());
							}
						}
					}
				}
				if(age_year != 0) {
					if(age_year == 1) {
						age		=	age_year+ " Yr  "; 
					} else {
						age	=	age_year+" Yrs ";
					} 
				} else if(age_mon != 0) {
					if(age_mon == 1) {
						age		=	age+age_mon+ " Mon "; 
					} else {
						age	=	age+age_mon+" Mons ";
					}
				} else if(age_day != 0) {
					if(age_day == 1) {
						age		=	age+age_day+" Day ";
					} else {
						age	=	age+age_day+" Days ";
					}
				}
				
			}
		} catch (Exception e) {
			 
			log.error(e);
		}
		return age;
	}
	
	/**
	 *Method for Convert DateFormat.
	 * @param d
	 * @return
	 */
	public String convertDateFormat(Date d) {		
		Format formatter 	=	 new SimpleDateFormat("dd/MM/yyyy");
		String	   s 		= 	formatter.format(d);		
		return s;
	}	
	public String convertDateTimeFormat(Date d) {		
		Format formatter 	=	 new SimpleDateFormat("dd/MM/yyyy HH:mm");
		String	   s 		= 	formatter.format(d);		
		return s;
	}	
	/**
	 *Method for Convert DateFormat.
	 * @param d
	 * @return
	 */
	public String sapDateFormat(Date d) {		
		Format formatter 	=	 new SimpleDateFormat("dd.MM.yyyy");
		String	   s 		= 	formatter.format(d);		
		return s;
	}
	/** 
     * @param getting ActivityArea from Id.
     * @return Hashtable.
     * @author ramesh.sp*/
	public Hashtable getActivityAreaFromWardId(Integer id){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("accountGroupId","accountGroupDesc","MasterAccountGroupTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/** 
     * @param getting ward list from  dept Id.
     * @return Hashtable.
     * @author ramesh.sp*/
	public Hashtable getWardlistFromWardId(String deptId) {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Integer id = 0 ;
		if(deptId!=null && !deptId.equals("") && !deptId.equals("Select"))
			id=Integer.parseInt(deptId);
		
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("masterWardTbl.wardId","masterWardTbl.wardName","WardDeptAssignmentTbl","masterDepartmentTbl.deptId",id,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
		}
		return ht;
	}
	/** 
     * @param getting getActivityArea List from  dept Id.
     * @return Hashtable.
     * @author ramesh.sp*/
	public Hashtable getActivityIdsListFromWard(Integer deptId) {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("masterActivityAreaTbl.activityAreaId","masterActivityAreaTbl.activityAreaDesc","ActivityAreaWardAssignmentTbl","masterWardTbl.wardId",deptId,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	/** 
     * @param getting getActivityArea List.
     * @return Hashtable.
     * @author ramesh.sp*/
	public Hashtable getActivityAreaList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("activityAreaId","activityAreaDesc","MasterActivityAreaTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}	
	/** 
     * @param getting getActivityArea List.
     * @return Hashtable.
     * @author ramesh.sp*/
	public Hashtable getActivityAreaListForOT(){
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getActivityAreaListForOT();
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
		/**
     * @param getting Bed desc from Id .
     * @return String(bedName).
     * @author ramesh.sp*/
	public String getBedDescFromID(Integer bedId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("bedId","bedName","MasterBedTbl",bedId);
		}catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}

	public Hashtable getCurrenceTypeMasterList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("currencyId","currencyDesc","MasterCurrencyTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/** 
     * @param getting GL from Id .
     * @return String(GLDesc).
     * @author Govindaraju*/
	public String getGLDescFromID(Integer glId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("glId","glDesc","MasterGeneralLedgerTbl",glId);
		}catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	/**
     * @return getting Account Key id and desc in HashTable .
     * @ Ramesh
     */
	public Hashtable getAccountKeyList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("accountKeyId","accountKeyDesc","MasterAccountKeyTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
    * @return getting getMovementTypeList id and desc in HashTable .
    * @ Ramesh
    */
	public Hashtable getMovementTypeList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("movementTypeId","movementTypeDesc","MasterMovementTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public String getAccountKeyDescFromAccountKeyId(Integer accountKeyID) {
		String desc = "";
		try {
			desc =dao.getDescFromId("accountKeyId","accountKeyDesc","MasterAccountKeyTbl",accountKeyID);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}	
	
	public String getMovementTypeDescFromID(Integer movementID) {
		String desc = "";
		try {
			desc =dao.getDescFromId("movementTypeId","movementTypeDesc","MasterMovementTypeTbl",movementID);
		}catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}

	/**
     * @param getting id and desc   From master masterMaterialgroupTypeTbl; .
     * @return Hashtable.
     */
	public Hashtable getMaterialGroupTypeList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("masterMaterialgroupTypeId","masterMaterialgroupDesc","MasterMaterialgroupTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
     * @return getting master Service Material  Group id and desc in HashTable .
     * @ Author Ramesh
     * Modified by Vijaya Kumar
     */
	//Method arguments changed as follows serviceMaterialGroupId-materialGroupSpId,serviceMaterialGroupDesc-materialGroupSpDesc,MasterServiceMaterialGroupTbl-MasterMaterialGroupSpTbl
	public Hashtable getMasterServiceMaterialGroupList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("materialGroupSpId","materialGroupSpDesc","MasterMaterialGroupSpTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting Master Material GroupSpTbl id and desc in HashTable .
     * @ Author Sandeep
     */
	public Hashtable getMasterMaterialGroupList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("materialGroupSpId","materialGroupSpDesc","MasterMaterialGroupSpTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
     * @return getting master Service Material  Group id and desc in HashTable .
     * @ Author Govindaraju
     */
	public Hashtable getMasterServiceMaterialGroupListStock(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("serviceMaterialGroupId","serviceMaterialGroupDesc","MasterServiceMaterialGroupTbl","isStockable",1,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
     * @param getting Material Group desc from Id .
     * @return String(Material Group desc).
     * @author ramesh.sp*/
	public String getServiceMaterialDescFromID(Integer materialGroupId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("serviceMaterialGroupId","serviceMaterialGroupDesc","MasterServiceMaterialGroupTbl",materialGroupId);
		}catch (Exception e) {
			 
			log.error(e);
		}
		return desc;

	} 
	
	//------------------- start pricing Condition Methods -------------------------------------------------
	/** 
     * @param getting PricingType List.
     * @return Hashtable.
     * @author ramesh.sp*/
	public Hashtable getPricingTypeList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("pricingTypeId","pricingTypeDesc","MasterPricingTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}	
	

	
	
	/** 
     * @param getting CustomerGroup List.
     * @return Hashtable.
     * @author ramesh.sp*/
	public Hashtable getCustomerGroupList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("customerGroupId","customerGroupDesc","MasterCustomerGroupTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/** 
     * @param getting Vender List.
     * @return Hashtable.
     * @author ramesh.sp*/
	public Hashtable getVenderList(){
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNameStr("vendorId","vendorDesc","MasterVendorTbl","","","",0);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	
		
	/**
	-------------  Stating  Account Determination Methods-------------
	 */
	
	
	/**
     * @param getting id and desc of ServiceEntity using HashTable by passing group .
     * @return Hashtable.
     */
	public Hashtable getServiceEntityListByGroup(Integer serviceEntityId) {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("masterServiceEntityTbl.serviceEntityId","masterServiceEntityTbl.serviceEntityDesc","SeGroupAssignmentTbl","masterGroupTbl.groupId",serviceEntityId,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	/** 
     * @param getting PatientCategory List.
     * @return Hashtable.
     */
	public Hashtable getPatientCategoryList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("patientCategoryId","patientCategoryDesc","MasterPatientcategoryTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/** 
     * @param getting TransactionType List.
     * @return Hashtable.
     */
	public Hashtable getTransactionType(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("transactionTypeId","transactionTypeDesc","MasterTransactionTypesTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/** 
     * @param getting DocumentType List.
     * @return Hashtable.
     */
	public Hashtable getDocumentType(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("documentTypeId","documentTypeDesc","MasterDocumentTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/** 
     * @param getting GLAccount List.
     * @return Hashtable.
     */
	public Hashtable getGlAccountList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("glAccountId","glAccountShortDesc","MasterGlAccountTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
     * @param getting id and desc of Assign LocationToSE using HashTable by passing ServiceEntity .
     * @return Hashtable.
     */
	public Hashtable getAssignLocationListByServiceEntity(Integer serviceEntityId) {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue			=	"";
		Hashtable ht 					=	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("masterLocationTbl.locationId","masterLocationTbl.locationDesc","LocationSeAssignmentTbl","masterServiceEntityTbl.serviceEntityId",serviceEntityId,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc of Assign ChartOfAcc using HashTable by passing ServiceEntity .
     * @return Hashtable.
     */
	public Hashtable getAssignChartOfAccByServiceEntity(Integer serviceEntityId) {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue			=	"";
		Hashtable ht 					=	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("chartOfAccountsTbl.chartOfAccountsId","chartOfAccountsTbl.chartOfAccountsDesc","MasterCoaSeAssignmentTbl","masterServiceEntityTbl.serviceEntityId",serviceEntityId,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc of  GLAccount using HashTable by passing ServiceEntity .
     * @return Hashtable.
     */
	public Hashtable getGlAccountByServiceEntity(Integer serviceEntityId) {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue			=	"";
		Hashtable ht 					=	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("glAccountId","glAccountShortDesc","MasterGlAccountTbl","masterServiceEntityTbl.serviceEntityId",serviceEntityId,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc of Document Type using HashTable by passing TranctionID .
     * @return Hashtable.
     */
	public Hashtable getDocumentTypeFromTranctionID(Integer tranctionID) {
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht 				= 	null;
		try {
			ht 						=	dao.getMasterTableIdsAndNames("masterDocumentTypeTbl.documentTypeId","masterDocumentTypeTbl.documentTypeDesc","DocumentTransactionTbl","masterTransactionTypesTbl.transactionTypeId",tranctionID,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
	
	-------------  Ending   Account Determination Methods-------------
	 */
	
	// ---------------------------- Roaster methods starting---------------------------------------------
	/**  this method is used for ajax funcationality for creating Roaster Screen
	 * @param deptId
	 * @return  Hashtable
	 */
	public Hashtable getEmpTypesListByDept(Integer deptId) {
		
		try {
				if(deptId==1024){
					ht 					=	dao.getMasterTableIdsAndNamesForDistinct("masterEmpTypeTbl.empTypeId","masterEmpTypeTbl.empDesc","EmpDetailsTbl","masterEmpTypeTbl.isOt",1,"",0);
				}else{
					ht 					=	dao.getMasterTableIdsAndNamesForDistinct("masterEmpTypeTbl.empTypeId","masterEmpTypeTbl.empDesc","EmpDetailsTbl","masterDepartmentTblByDeptId.deptId",deptId,"",0);
				}
			}catch(Exception e){
				log.error(e);
				 
		}
		return ht;
	}
	public Hashtable getDoctorListForDept(Integer deptId) {
		
		try {
			if(deptId!=0){
				ht 					=	dao.getMasterTableIdsAndNameAndInFun("employeeId","firstName","EmpDetailsTbl","masterEmpTypeTbl.empTypeId","1086,1106","masterDepartmentTblByDeptId.deptId",deptId,"employementStatus");
			}
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	//new method
	public Hashtable getDoctorListForDept1(Integer deptId,String s) {
		
		try {
			if(deptId!=0){
				//String s ="active";
				ht 					=	dao.getMasterTableIdsAndNameAndInFun1("employeeId","firstName","EmpDetailsTbl","masterEmpTypeTbl.empTypeId","1086,1087","masterDepartmentTblByDeptId.deptId",deptId,"employementStatus",s);
			}
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	/**
     * @return getting donor id and desc in HashTable .
     * Author--Govindaraju
     */
	public Hashtable getDonorTypeList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("donorTypeId","donorTypeDesc","MasterDonorTypeTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}

	/**  this method is used for ajax funcationality for creating Roaster Screen
	 * @param deptId
	 * @return  Hashtable
	 */
	public Hashtable getRoaster(Integer deptId,Integer resouceTypeId) {
		
		try {
			if(deptId==1024){
				ht 						=	dao.getMasterTableIdsAndNamesForDistinct("employeeId","firstName","EmpDetailsTbl","masterEmpTypeTbl.empTypeId",resouceTypeId,"",0);
			}else{
				ht 						=	dao.getMasterTableIdsAndNamesForDistinct("employeeId","firstName","EmpDetailsTbl","masterEmpTypeTbl.empTypeId",resouceTypeId,"masterDepartmentTblByDeptId.deptId",deptId);
			}
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	

	
	/**  this method is used for ajax funcationality for creating Roaster Screen
	 * @param deptId
	 * @return  Hashtable
	 */
	public Hashtable getRoasterWithoutDept(Integer resouceTypeId) {
		
		try {
				ht 						=	dao.getMasterTableIdsAndNamesForDistinct("employeeId","firstName","EmpDetailsTbl","masterEmpTypeTbl.empTypeId",resouceTypeId,"",0);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	/**  this method is used for ajax funcationality for creating Roaster Screen
	 * @param deptId
	 * @param doctorId
	 * @return hashtable
	 */
	public Hashtable getWardListByEmployee(Integer doctorId,Integer deptId) {
		try {
			if(deptId==1024){
				ht 						=	dao.getMasterTableIdsAndNamesForDistinct("masterWardTbl.wardId","masterWardTbl.wardName","MasterDeptDocWardTbl","masterDepartmentTbl.deptId",deptId,"",0);
			}else{
				ht 						=	dao.getMasterTableIdsAndNamesForDistinct("masterWardTbl.wardId","masterWardTbl.wardName","MasterDeptDocWardTbl","empDetailsTbl.employeeId",doctorId,"",0);
			}
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	/**
     * @return getting donor id and desc in HashTable .
     * Author--Govindaraju
     */
	public Hashtable getOrganTypeList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("organTypeId","organTypeDesc","MasterOrganTypeTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * @return list of patient type ID and Desc
	 */
	public Hashtable getPatientTypeList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue			=	"";
		Hashtable ht 					=	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesOrderById("patientTypeId","patientTypeDesc","MasterPatientTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}

	
	/**
	 * @return list of Titles ID and Desc
	 */
	public Hashtable getTitleList() {
	
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("titleId","titleDesc","MasterTitleTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * @param patientCategoryId
	 * @return amount
	 */
	public Double getRegistrationAmount(Integer patientCategoryId) {
		Double val 			= 	0.00;
		try {
			val 					=	dao.getDoubleValueFromIntegerId("patientCategoryId","amount","MasterPatientcategoryTbl",patientCategoryId);
		}catch(Exception e){
			 
			log.error(e);
		}
		return val;
	}
	/**
	 * @return list of Religions ID and Desc
	 */
	public Hashtable getReligionList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("religionId","religionDesc","MasterReligionTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * @return list of Nationalities ID and Desc
	 */
	public Hashtable getNationalityList() {
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNamesForOrderByColumnDesc("nationalityId","nationalityDesc","MasterNationalityTbl","nationalityDesc","Indian");
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * @return lsit of insurance details
	 */
	public Hashtable getInsuranceDetailsList() {
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("insuranceCompanyId","insuranceCompanyType","MasterInsuranceCompanyTbl","",0,"",0);	
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getPatientInterCategoryType() {
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("interPatCategoryId","interPatCategoryDesc","MasterInterPatCategoryTbl","",0,"",0);	
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getPatientSourceList() {
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("patientSourceId","patientSourceDesc","MasterPatientSourceTbl","",0,"",0);	
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * @param nationalityId
	 * @return nationality flag
	 */
	public Byte getNationalityFlag(Integer nationalityId) {
		Byte val 			= 	0;
		try {
			val 					=	dao.getByteValueFromIntegerId("nationalityId","nationalityFlag","MasterNationalityTbl",nationalityId);
		}catch(Exception e){
			 
			log.error(e);
		}
		return val;
	}
	/**
	 * @param languageId
	 * @return language flag
	 */
	public Byte getLanguageFlag(Integer languageId) {
		Byte val 			= 	0;
		try {
			val 					=	dao.getByteValueFromIntegerId("languageId","languageFlag","MasterLanguageTbl",languageId);
		}catch(Exception e){
			 
			log.error(e);
		}
		return val;
	}
	

	public String  getEmpTypesByDept(Integer dept) {
		String desc = "";
		try {
			desc =dao.getEmpTypeFromDept(dept);			
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	

	/**
	 * @return list of gender ID and Desc
	 */
	public Hashtable getGenderList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("genderId","genderDesc","MasterGenderTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}

	/**
	 * @return list of HumanType ID and Desc
	 */
	public Hashtable getHumanTypeList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("humanTypeId","humanTypeDesc","MasterHumanTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}


	/** 
	 * this method is used for ajax funcationality for creating Roaster Screen
	 * @param countryId
	 * @return hashtable
	 */
	public Hashtable getEmpTypeIdsFromDepartment(Integer deptId) {
		
		try {
			ht 								=	dao.getEmpTypeNameFromDept(deptId);
		}catch(Exception e){
			log.error(e);
			 
		}
		
		return ht;
	}
	/** this method is used for ajax funcationality for creating Roaster Screen
	 * @param roomTypeId
	 * @return hashtable
	 */
	public Hashtable getActivityListByRoomType(Integer roomTypeId) {
		
		try {
				ht 						=	dao.getMasterTableIdsAndNamesForDistinct("masterActivityAreaTbl.activityAreaId","masterActivityAreaTbl.activityAreaDesc","ActivityAreaWardAssignmentTbl","masterWardTbl.wardId",roomTypeId,"",0);
		}catch(Exception e){
			log.error(e);
			 
		}
		
		return ht;
	}

	/**
	 * @return list of relation ID and Desc
	 */
	public Hashtable getRelationList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("relationId","relationDesc","MasterRelationTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * @return list of Blood group ID and Desc
	 */
	public Hashtable getBloodGroupList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("bloodGroupId","bloodGroupDesc","MasterBloodGroupTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
		
	/**
     * @param getting desc from Id .
     * @return String.
     */
	public String getResourceTypeNameFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("empTypeId","empDesc","MasterEmpTypeTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	/**
     * @param getting desc from Id .
     * @return String.
     */
	public String getRoomTypeDescFromRoomid(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("wardId","wardName","MasterWardTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	/**
     * @param getting desc from Id .
     * @return String.
     */
	public String getEmpNameFromEmpId(Long empId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("employeeId","firstName","EmpDetailsTbl",empId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	
	
	
	// ---------------------------- Roaster methods Ending ----------------------------------
	
	
	
	

	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return document wise id
	 */
	public String getCurrentRunningNumber(int transactionId, int year, int serviceEntity){
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumber(transactionId, year, serviceEntity);
			
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	/**
	 * @author venkateswararao.k
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return
	 */
	public String getCurrentRunningNumberForSheduling(int transactionId, int year, int serviceEntity){
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumberForSheduling(transactionId, year, serviceEntity);
			
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	public String getCurrentRunningNumberForNuclear(int transactionId, int year, int serviceEntity){
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumberForNulear(transactionId, year, serviceEntity);
			
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	
	
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return document wise id
	 */
	public String getCurrentRunningNumberForRetailPatient(int transactionId, int year, int serviceEntity){
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumberForRetailPatient(transactionId, year, serviceEntity);
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	
	public String getCurrentRunningNumberAndUpdateForRetailPatient(int transactionId, int year, int serviceEntity){
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumberAndUpdateForRetailPatient(transactionId, year, serviceEntity);
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return document wise id
	 */

	public String getCurrentRunningNumberForExternalPatRegistration(int transactionId, int year, int serviceEntity) {
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumberForExternalPatRegistration(transactionId, year, serviceEntity);
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	//pallavi
	public String getCurrentRunningNumberForCleftPatRegistration(int transactionId, int year, int serviceEntity) {
		
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumberForCleftPatRegistration(transactionId, year, serviceEntity);
				
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	//sireesha
	public String getCurrentRunningNumberForForeignNationalPatRegistration(int transactionId, int year, int serviceEntity) {
		
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumberForForeignNationalPatRegistration(transactionId, year, serviceEntity);
				
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	
	public String getCurrentRunningNumberForTemporaryPatRegistration(int transactionId, int year, int serviceEntity) {
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumberForTemporaryPatRegistration(transactionId, year, serviceEntity);
				
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	// ended by pallavi
	
	public String getCurrentRunningNumberForNormalPatRegistration(int transactionId, int year, int serviceEntity) {
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumberForPatientRegistration(transactionId, year, serviceEntity);
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	
	public String getCurrentRunningNumberForEpisodeCreation(int transactionId, int year, int serviceEntity) {
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumberForEpisodeCreation(transactionId, year, serviceEntity);
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	//added by venky for Temporary patient
		public String getCurrentRunningNumberForTempPatRegistration(int transactionId, int year, int serviceEntity) {
			String nextNumber=null;
			try{
				nextNumber = dao.getCurrentRunningNumberForTempPatRegistration(transactionId, year, serviceEntity);
	 		}catch(Exception e){ log.error(e);
			}
			return nextNumber;
		}
	//added for temp patient
		public boolean updateCurrentRunningNumberForTempPatient(int transactionId, int year, int serviceEntity,String currentNumber){
			boolean isUpdate=true;
			try{
				isUpdate = dao.updateCurrentRunningNumberForTempPatient(transactionId, year, serviceEntity, currentNumber);
			}catch(Exception e){ log.error(e);
			}
			return isUpdate;
		 }
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return update flag
	 */
	public boolean updateCurrentRunningNumberForExternalPatient(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberForExternalPatient(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return update flag
	 */
	public boolean updateCurrentRunningNumberForTemporaryPatRegistration(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberForTemporaryPatRegistration(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return update flag
	 */
	public boolean updateCurrentRunningNumberForCleftPatRegistration(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberForCleftPatRegistration(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	//sireesha
	public boolean updateCurrentRunningNumberForForeignNationalPatRegistration(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberForForeignNationalPatRegistration(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return update flag
	 */
	public boolean updateCurrentRunningNumber(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumber(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	//added for service wise discount
	public boolean updateCurrentRunningNumberForServiceWiseDiscount(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberForServiceWiseDiscount(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	/**
	 * @author venkateswararao.k
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return
	 */
	public boolean updateCurrentRunningNumberForSheduling(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberForSheduling(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	//For Roaster
	public boolean updateCurrentRunningNumberForRoaster(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberForRoaster(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	//For discount
	public boolean updateCurrentRunningNumberForDiscount(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberForDiscount(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	
	public boolean updateCurrentRunningNumberForRefund(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberForRefund(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	
	
	public boolean updateCurrentRunningNumberForNuclear(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberForNuclear(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	
	
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return update flag
	 */
	public boolean updateCurrentRunningNumberForEpisode(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberForEpisode(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return update flag
	 */
	public boolean updateCurrentRunningNumberForRetailPatient(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberForRetailPatient(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	
	/**
	 * @return ht of departments
	 */
	public Hashtable getDepartmentForBedList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("deptId","departmentDesc","MasterDepartmentTbl","isBedAvaliable",1,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			 log.error(e);
		}
		return ht;
	}
	public Hashtable getWardListByDeptandEmployee(Integer deptId,long doctorId) {
		try {
				ht 						=	dao.getMasterTableIdsAndNamesForDistinct("masterWardTbl.wardId","masterWardTbl.wardName","MasterDeptDocWardTbl","masterDepartmentTbl.deptId",deptId,"empDetailsTbl.employeeId",doctorId);
		}catch(Exception e){
			 log.error(e);
		}
		return ht;
	}
	/**
	 * @param deptId
	 * @return ht of employee list
	 */
	public Hashtable getEmpListByDept(Integer deptId) {
		
		try {
					ht 					=	dao.getMasterTableIdsAndNamesForDistinct("empDetailsTbl.employeeId","empDetailsTbl.firstName","MasterDeptDocWardTbl","masterDepartmentTbl.deptId",deptId,"",0);
			}catch(Exception e){
				log.error(e);
				 log.error(e);
		}
		return ht;
	}
	/**
	 * @param deptId
	 * @return ht of employee list
	 */
	public Hashtable getEmpListByDeptFromEmpDetailsTbl(Integer deptId) {
		
		try {
					ht 					=	dao.getMasterTableIdsAndNamesForDistinct("empDetailsTbl.employeeId","empDetailsTbl.firstName","MasterDeptDocWardTbl","masterDepartmentTbl.deptId",deptId,"",0);
			}catch(Exception e){
				log.error(e);
				 
		}
		return ht;
	}
	/**
	 * @param depId
	 * @return flag
	 */
	public String getDepartmentFlagFromDepartmentId(Integer depId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("deptId","flag","MasterDepartmentTbl",depId);
		} catch (Exception e) {
			 log.error(e);
		}
		return desc;
	}
	/**
	 * @return ht of priority list
	 */
	public Hashtable getPriorityList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("priorityId","priorityDesc","MasterPriorityTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 log.error(e);
		}
		return ht; 
	}


	// ----------------------------   Patient Allergy  methods  in clinical module  ----------------------------------

	/**
	 * @return list of Equipment ID and Desc
	 */
	public Hashtable getEquipmentList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("materialServiceId","materialServiceDesc","MasterMaterialServiceHeaderTbl","masterServiceMaterialTypeTbl",1002,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 log.error(e);
		}
		return ht;
	}		
	
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
    */
	public Hashtable getCostCenterList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("costCenterId","costCenterShortDesc","MasterCostCenterTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			 log.error(e);
		}
		return ht;
	}
	
	
	
	public Hashtable getMasterAllergenList(Integer allergyCategoryID) {
		
		try {
				ht 						=	dao.getMasterTableIdsAndNames("allergenId","allergenDesc","MasterAllergenTbl","masterAllergyCategoryTbl.allergyCategoryId",allergyCategoryID,"",0);
		}catch(Exception e){
			log.error(e);
			 
		}
		
		return ht;
	}
	public Hashtable getAllergyCategoryList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("allergyCategoryId","allergyCategoryDesc","MasterAllergyCategoryTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 log.error(e);
		}
		return ht;
	}
	
	public Hashtable getReactionListWithoutAssignment() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("reactionId","reactionDesc","MasterAllergyReactionsTbl","",0,"",0);
		} catch (Exception e) {
		 log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getReactionsList(Integer allergyCategoryID, Integer allergenID) {
		
		try {
				ht 						=	dao.getMasterTableIdsAndNames("reactionId","reactionDesc","MasterAllergyReactionsTbl","masterAllergyCategoryTbl.allergyCategoryId",allergyCategoryID,"masterAllergenTbl.allergenId",allergenID);
		}catch(Exception e){
			log.error(e);
			 
		}
		
		return ht;
	}
	
	public String getAllergyCategoryNameFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("allergyCategoryId","allergyCategoryDesc","MasterAllergyCategoryTbl",Id);
		} catch (Exception e) {
			 log.error(e);
		}
		return desc;
	}
	
	public String getAllergyNameFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("allergenId","allergenDesc","MasterAllergenTbl",Id);
		} catch (Exception e) {
			 log.error(e);
		}
		return desc;
	}
	public String getReactionDescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("reactionId","reactionDesc","MasterAllergyReactionsTbl",Id);
		} catch (Exception e) {
			 log.error(e);
		}
		return desc;
	}
	public long getDateDiffInDays(long from, long to) {
		long diff = to - from;
		long diffdays = diff / (1000L * 60 * 60 * 24);
		return diffdays;
	}
	
	/**
     * @return getting pricingTypeId and pricingTypeDesc in HashTable .
     * @author Govindaraju
     */
	public Hashtable getPricinTypeList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("pricingTypeId","pricingTypeDesc","MasterPricingTypeTbl","",0,"",0);
		} catch (Exception e) {
		 log.error(e);
		}
		return ht; 
	}
	/** MasterCustomertbl changed to MsCustomerSpTbl
     * @return getting pricingTypeId and pricingTypeDesc in HashTable .
     * @author Govindaraju
     */
	public Hashtable getCustomerList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameStr("customerSpCode","name1","MsCustomerSpTbl","msCustAcctGrpSpTbl.custAcctGrpSpCode","Z004","",0);
		} catch (Exception e) {
		 log.error(e);
		}
		return ht; 
	}
	
	
	public Hashtable getCustomerListforAllTypes() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameStr("customerSpCode","name1","MsCustomerSpTbl","","","",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getCustomerListforAllTypesExceptGipsaPayer(String custGroup) {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getCustomerListforAllTypesExceptGipsaPayer(custGroup);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getCustomerListforCGHSPayer(String custGroup) {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getCustomerListforCGHSPayer(custGroup);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting tpaCorporateId and tpaCorporateDesc in HashTable .
     * @author Govindaraju
     */
	public Hashtable getTPACorporateList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameStr("customerSpCode","name1","MsCustomerSpTbl","msCustAcctGrpSpTbl.custAcctGrpSpCode","Z003","",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting rateId and rateDesc in HashTable .
     * @author Govindaraju
     */
	public Hashtable getRateList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameStr("customerSpCode","name1","MsCustomerSpTbl","msCustAcctGrpSpTbl.custAcctGrpSpCode","Z010","",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting rateId and rateDesc in HashTable .
     * @author Govindaraju
     */
	public Hashtable getPayerList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameStr1("customerSpCode","name1","MsCustomerSpTbl","msCustAcctGrpSpTbl.custAcctGrpSpCode","Z004","",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @return getting pricingTypeId and pricingTypeDesc in HashTable .
     * @author Govindaraju
     */
	public Hashtable getBankList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("bankId","bankName","MasterBankTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	public Hashtable getReconAccount(){
		   Hashtable ht= null;
			 try{
			   ht=dao.getMasterTableIdsAndNamesByString("glAccountId","glAccountLongDesc","MasterGlAccountTbl","masterAccountTypeTbl.accountTypeDesc","Vendors");
			 }
			 catch(Exception e){
			 
			   log.error(e);
			 }
		   return ht; 
		}
	public Hashtable getPayTermsLineItems(){
		   Hashtable ht= null;
			 try{
			   ht= dao.getMasterTableIdsAndNames("masterPaymentTermsHeaderTbl.paymentTermsId","paymentTermsDesc","MasterPaymentTermsLineitemTbl","",0,"",0);
			 }
			 catch(Exception e){
			 
			   log.error(e);
			 }
		   return ht; 
		}
	public Hashtable getRefereceList(){
		   Hashtable ht= null;
			 try{
			   ht= dao.getMasterTableIdsAndNameStr("referenceId","referenceDesc","MasterReferenceTbl","","","",0);
			 }
			 catch(Exception e){
			 
			   log.error(e);
			 }
		   return ht; 
		}

	/**
	 * @param Id
	 * @return desc
	 */
	public String getBedCurrentStatus(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("bedId","currentStatus","MasterBedTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	/**
	 * @return ht of reasons list for cancel bed
	 */
	public Hashtable getReasonForCancelList() {
		
		try {
				ht 						=	dao.getMasterTableIdsAndNamesByString("reasonId","reasonDesc","MasterBedManagementReasonTbl","process","Cancel");
		}catch(Exception e){
			log.error(e);
			 
		}
		
		return ht;
	}

	
	/**********   CLINICAL RECORD     ********************/
	/********  PATIENT HISTORY Tab methods   ***************/
	
	public Hashtable getChiefComplaintsList() {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("chiefComplaintId","chiefComplaintDesc","MasterCheifComplaintsTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public Hashtable getChiefComplaintsSubHdrList() {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("subcomplaintsid","subcomplaintsdesc","MasterCheifComplaintsSubhdrTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public Hashtable getChiefComplaintsSubHdrAssignList(int id) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("chiefComplaintId","chiefComplaintDesc","MasterCheifComplaintsTbl","masterCheifComplaintsSubhdrTbl.subcomplaintsid",id,emptyStringValue,emptyIntegerValue);
	
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	public Hashtable getICDCodesListByDept(int deptId) {
		
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getICDCodesListByDept(deptId);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public Hashtable getFavICDCodesListByUserId(int userId) {
		
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getFavICDCodesListByUser(userId);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public Hashtable getSurgicalHistoryList() {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("pastMedicalSurgicalHistoryId","pastMedicalSurgicalHistoryDesc","MasterPastMedicalSurgicalHistoryTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public String getCcNameFromCcId(Integer Id) {
		
		String desc = "";
		try {
			desc =dao.getDescFromId("chiefComplaintId","chiefComplaintDesc","MasterCheifComplaintsTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getHccNameFromHccId(Integer Id) {
		
		String desc = "";
		try {
			desc =dao.getDescFromId("historyChiefComplaintId","historyChiefComplaintDesc","MasterHistoryChiefComplaintsTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public Hashtable getMedicalHistoryList() {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("pastMedicalSurgicalHistoryId","pastMedicalSurgicalHistoryDesc","MasterPastMedicalSurgicalHistoryTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public String getMedicalDescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("pastMedicalSurgicalHistoryId","pastMedicalSurgicalHistoryDesc","MasterPastMedicalSurgicalHistoryTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getICDDescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("icdCodeId","icdCodeShortDesc","masterIcdCodesDllTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	
	
	
	public Hashtable getPersonalHistoryList() {
		
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getPersonalHistoryList();
		}catch(Exception e){
			log.error(e);
			 
			
		}
		return ht;
	}
	
	
	public Hashtable getOccupationalHistoryList() {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("occupationalHistoryId","occupationalHistoryDesc","MasterOccupationalHistoryTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public String getOccuHistoryDescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("occupationalHistoryId","occupationalHistoryDesc","MasterOccupationalHistoryTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getPersonalHistoryDescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("personalHistoryId","personalHistoryDesc","MasterPersonalHistoryTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	public Hashtable getMenstrualHistoryList() {
		
		Hashtable ht 			= 	null;
		try {
			ht = dao.getMasterTableIdsAndNamesForOrderByColumnDesc("menstrualHistoryId", "menstrualHistoryDesc", "MasterMenstrualHistoryTbl", "rank", "");
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public String getMenstrualDescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("menstrualHistoryId","menstrualHistoryDesc","MasterMenstrualHistoryTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	
	public Hashtable getGeneralExaminationList() {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("generalExaminationId","generalExaminationDesc","MasterGeneralExaminationTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public String getGeneralExamDescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("generalExaminationId","generalExaminationDesc","MasterGeneralExaminationTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public Hashtable getRosList() {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("reviewSystemsId","reviewSystemsDesc","MasterReviewSystemsTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public String getRosDescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("reviewSystemsId","reviewSystemsDesc","MasterReviewSystemsTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getAssessmentDescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("assesssmentId","assesssmentDesc","MasterAssessmentTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	public String getFinding1DescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("findingId1","findingDesc1","MasterFinding1Tbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	public String getFinding2DescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("findingId2","findingDesc2","MasterFinding2Tbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getFinding3DescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("findingId3","findingDesc3","MasterFinding3Tbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getFinding4DescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("findingId4","findingDesc4","MasterFinding4Tbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public Hashtable getIpInstructionList() {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("careId","careDesc","MasterCareTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	
	public String getServiceGroupDescFromId(Integer Id) {
		
		String desc = "";
		try {
			desc =dao.getDescFromId("serviceMaterialGroupId","serviceMaterialGroupDesc","MasterServiceMaterialGroupTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	
	
	
	/*public Hashtable getServiceGroupDescFromId(Integer id ) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("serviceMaterialGroupId","serviceMaterialGroupDesc","MasterServiceMaterialGroupTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}*/
	
	
	
	
	
	public String getIPInstDescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("careId","careDesc","MasterCareTypeTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getDrugNameFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("materialPharmacyId","drugName","MasterMaterialPharmacyTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getDosageFromDrugId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("materialPharmacyId","dosage","MasterMaterialPharmacyTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	public Hashtable getServiceMaterialList() {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("materialServiceId","materialServiceDesc","MasterMaterialServiceHeaderTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	public Hashtable getServiceMaterialListForOT() {
		try {
			ht 					=	dao.getMasterTableIdsAndNamesForServiceOT("materialServiceId","materialServiceDesc","MasterMaterialServiceHeaderTbl");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}	
	public Hashtable getServiceGroupList() {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("serviceMaterialGroupId","serviceMaterialGroupDesc","MasterServiceMaterialGroupTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public Hashtable getHistoryOfCCByCC(Integer id) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("historyChiefComplaintId","historyChiefComplaintDesc","MasterHistoryChiefComplaintsTbl","masterCheifComplaintsTbl.chiefComplaintId",id,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public Hashtable getExaminationByRosList(Integer id) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("examinationId","examinationDesc","MasterRosExaminationTbl","masterReviewSystemsTbl.reviewSystemsId",id,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	
	public Hashtable getAssessmentByExamination(Integer id) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("assesssmentId","assesssmentDesc","MasterAssessmentTbl","masterRosExaminationTbl.examinationId",id,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public Hashtable getFinding1ByAssessment(Integer id) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("findingId1","findingDesc1","MasterFinding1Tbl","masterAssessmentTbl.assesssmentId",id,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	public Hashtable getFinding2ByFinding1(Integer id) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("findingId2","findingDesc2","MasterFinding2Tbl","masterFinding1Tbl.findingId1",id,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public Hashtable getFinding3ByFinding2(Integer id) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("findingId3","findingDesc3","MasterFinding3Tbl","masterFinding2Tbl.findingId2",id,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public Hashtable getFinding4ByFinding3(Integer id) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("findingId4","findingDesc4","MasterFinding4Tbl","masterFinding3Tbl.findingId3",id,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	

	/********** END   CLINICAL RECORD     ********************/
	
	
	/*Start of Sudhakar methods*/
	
	public Hashtable getTemplateList(Integer departId) {
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session  				=	HibernateUtil.getSessionFactory().openSession();		
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.templateId,c.templateDesc from MasterTemplateTbl c where (dept_id in("+departId+") or dept_id is null)");	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public Hashtable getTemplatesListByEmpType(Integer empTYpeId) {
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session 	session  		=	HibernateUtil.getSessionFactory().openSession();		
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.masterTemplateTbl.templateId,c.masterTemplateTbl.templateDesc from AssgnTemplateEmptypeTbl c where c.masterTemplateTbl.active=1 and c.masterEmpTypeTbl.empTypeId="+empTYpeId+" order by c.masterTemplateTbl.templateDesc");	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public Hashtable getTemplatesListByTemplateType(String tempType,String episodeId) {
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.masterTemplateTbl.templateId,c.masterTemplateTbl.templateDesc from MasterDataTbl c where c.episodeDetailsTbl.episodeId='"+episodeId+"' and c.masterTemplateTbl.templateType='"+tempType+"' group by c.masterTemplateTbl.templateId,c.masterTemplateTbl.templateDesc");	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public Hashtable getTemplatesListByTemplateTypeWithRecordTemplate(String tempType,String episodeId,String recordTemplate) {
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.masterTemplateTbl.templateId,c.masterTemplateTbl.templateDesc from MasterDataTbl c where c.episodeDetailsTbl.episodeId='"+episodeId+"' and c.masterTemplateTbl.templateType='"+tempType+"' and c.drafted=1  group by c.masterTemplateTbl.templateId,c.masterTemplateTbl.templateDesc");	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public Hashtable getTemplatesListForPatient(String episodeId) {
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.masterTemplateTbl.templateId,c.masterTemplateTbl.templateDesc from MasterDataTbl c where c.episodeDetailsTbl.episodeId='"+episodeId+"' group by c.masterTemplateTbl.templateId,c.masterTemplateTbl.templateDesc");	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public Hashtable getTemplatesListForPatientWithRecordTemplate(String episodeId) {
		
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer("select c.masterTemplateTbl.templateId,c.masterTemplateTbl.templateDesc from MasterDataTbl c where c.episodeDetailsTbl.episodeId='"+episodeId+"' and c.drafted=1  group by c.masterTemplateTbl.templateId,c.masterTemplateTbl.templateDesc");	
			String hqlQuery 		= 	queryBuf.toString();
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);		
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return ht;
	}
	
	public ArrayList tableDetailsOrderById(String tableName, String columName, String columValue,String columname1) {
		ArrayList list						  =	   null;
		Session session  			=	HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();
			StringBuffer queryBuf  	= 	new StringBuffer( "from "+tableName+" where "+columName+" ='"+columValue+"'");
			if(columname1 !=null && !columname1.equals("")){
				queryBuf.append(" order by "+columname1);
			}	
			String hqlQuery 		= 	queryBuf.toString();  
			list 						  =    (ArrayList)session.createQuery(hqlQuery).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
	
	public Integer getPatientTemplateCount(String patientId , Integer templateId,String episodeId) {
		Session	 session  				=	HibernateUtil.getSessionFactory().openSession();
		int count =0;
		MasterDataTbl	bean		=	null;	
		try {
			session.beginTransaction();
			
			Query query  = session.createQuery("from MasterDataTbl t where t.patientDetailsTbl.patientId='"+patientId+"' and t.episodeDetailsTbl.episodeId='"+episodeId+"' and t.masterTemplateTbl.templateId='"+templateId+"'");
			ArrayList list = (ArrayList)query.list();
			Iterator it = list.iterator();
			while(it.hasNext()){
				bean	= (MasterDataTbl) it.next();
				if(count < bean.getTemplateCount()){
					count	=	bean.getTemplateCount();
				}
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		
		return count; 
	}
	
	public ArrayList getPatientTemplateCountWithSearchCriteria(String patientId , Integer templateId,String fromDate,String toDate,String user,String episodeId) {
		Session	 session  				=	HibernateUtil.getSessionFactory().openSession();
		MasterDataTbl	bean		=	null;
		SimpleDateFormat sdf		=	new SimpleDateFormat(getDateFormat());
		SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
		ArrayList	finalList		=	new ArrayList();
		try {
			session.beginTransaction();
			
			StringBuffer sql		=	new StringBuffer("from MasterDataTbl t where t.patientDetailsTbl.patientId='"+patientId+"' and t.masterTemplateTbl.templateId='"+templateId+"' and t.episodeDetailsTbl.episodeId='"+episodeId+"' ");
			if(fromDate!=null && !fromDate.equals("") && toDate!=null && !toDate.equals("")){
				sql.append(" and ("+getDateFunction()+"(t.generatedDate) between '"+sdf.format(sdf1.parse(fromDate))+"' and '"+sdf.format(sdf1.parse(toDate))+"')");
			}
			if(user!=null && !user.equals("")){
				sql.append(" and t.generatedBy='"+user+"'");
			}
			sql.append(" order by t.dataId desc ");
			Query query  = session.createQuery(sql.toString());
			ArrayList list = (ArrayList)query.list();
			Iterator it = list.iterator();
			while(it.hasNext()){
				bean	= (MasterDataTbl) it.next();
				if(finalList.size()==0){
					finalList.add(bean.getTemplateCount());
					
				}else{
					if(finalList.contains(bean.getTemplateCount())){
						
					}else{
						finalList.add(bean.getTemplateCount());
						
					}
				}
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		
		return finalList; 
	}
	
	public Integer getTemplateIdByPatient(String patientId, Integer count) {
		Session	 session  			=	HibernateUtil.getSessionFactory().openSession();	
		MasterDataTbl	bean		=	null;
		int tempId	=	0;
		try {
			session.beginTransaction();
			Query query  = session.createQuery("from MasterDataTbl t where t.patientDetailsTbl.patientId='"+patientId+"' and t.templateCount='"+count+"'");
			ArrayList list = (ArrayList)query.list();
			Iterator it = list.iterator();
			while(it.hasNext()){
				bean	=	(MasterDataTbl)it.next();
				tempId	=	bean.getMasterTemplateTbl().getTemplateId();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return tempId; 
	}
					
	public ArrayList tableDetailsOrderById1(String tableName, String columName, int columValue,String columName2,int columValue2,String columName3, String columValue3,String columName4) {
		ArrayList list				  =	   null;
		boolean firstClause 		  = 	true;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
			if(columName!=null && !columName.equals("") && columValue !=0){
				queryBuf.append(" where c."+columName+"="+columValue+"");
				firstClause 		= 	false;
			}if(columName2!=null && !columName2.equals("") && columValue2 !=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName2+"="+columValue2+"");
				firstClause 		= 	false;
			}
			if(columName3!=null && !columName3.equals("") &&  columName3!=null  && !columValue3.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName3+"='"+columValue3+"'");
				firstClause 		= 	false;
			}
			if(columName4 !=null && !columName4.equals("")){
				queryBuf.append(" order by "+columName4);
			}	
			
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	
	public ArrayList tableDetailsOrderById7(String tableName, String columName, int columValue,String columName2,int columValue2,String columName3, String columValue3,Integer draft,String columName4) {
		ArrayList list				  =	   null;
		boolean firstClause 		  = 	true;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
			if(columName!=null && !columName.equals("") && columValue !=0){
				queryBuf.append(" where c."+columName+"="+columValue+"");
				firstClause 		= 	false;
			}if(columName2!=null && !columName2.equals("") && columValue2 !=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName2+"="+columValue2+"");
				firstClause 		= 	false;
			}
			if(columName3!=null && !columName3.equals("") &&  columValue3!=null  && !columValue3.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName3+"='"+columValue3+"'");
				firstClause 		= 	false;
			}
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append("  c.drafted='"+draft+"'");
			if(columName4 !=null && !columName4.equals("")){
				queryBuf.append(" order by "+columName4);
			}	
			
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}

	public ArrayList tableDetailsOrderById6(String tableName, String columName, int columValue,String columName2,int columValue2,String columName3, String columValue3,String columName4,String columName5, String columValue5) {
		ArrayList list				  =	   null;
		boolean firstClause 		  = 	true;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
			if(columName!=null && !columName.equals("") && columValue !=0){
				queryBuf.append(" where c."+columName+"="+columValue+"");
				firstClause 		= 	false;
			}if(columName2!=null && !columName2.equals("") && columValue2 !=0){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName2+"="+columValue2+"");
				firstClause 		= 	false;
			}
			if(columName3!=null && !columName3.equals("") &&  columValue3!=null  && !columValue3.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName3+"='"+columValue3+"'");
				firstClause 		= 	false;
			}
			if(columName5!=null && !columName5.equals("") &&  columValue5!=null  && !columValue5.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName5+"='"+columValue5+"'");
				firstClause 		= 	false;
			}
			if(columName4 !=null && !columName4.equals("")){
				queryBuf.append(" order by "+columName4);
			}	
			
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	
	public ArrayList tableDetailsOrderById3(String tableName, String columName, int columValue,String columName3, String columValue3,String columName4,String columName5, String columValue5) {
		
		ArrayList list				  =	   null;
		boolean firstClause 		  = 	true;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
			if(columName!=null && !columName.equals("") && columValue !=0){
				queryBuf.append(" where c."+columName+"="+columValue+"");
				firstClause 		= 	false;
			}
			if(columName3!=null && !columName3.equals("") &&  columValue3!=null  && !columValue3.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName3+"='"+columValue3+"'");
				firstClause 		= 	false;
			}
			if(columName5!=null && !columName5.equals("") &&  columValue5!=null  && !columValue5.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName5+"='"+columValue5+"'");
				firstClause 		= 	false;
			}
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append("  c.drafted=1 ");
			if(columName4 !=null && !columName4.equals("")){
				queryBuf.append(" order by "+columName4);
			}	
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	
	public List tableDetailsOrderById2(String tableName, String columName, int columValue,String columName2,int columValue2,String columName3, String columValue3,String columName4) {
		List list						  =	   null;
		boolean firstClause 		= 	true;
		Session session 			  =	   HibernateUtil.getSessionFactory().getCurrentSession();
		try {
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
			if(columName!=null && !columName.equals("") && columValue !=0){
				queryBuf.append(" where c."+columName+"="+columValue+"");
				firstClause 		= 	false;
			}if(columName2!=null && !columName2.equals("") ){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName2+"="+columValue2+"");
				firstClause 		= 	false;
			}
			if(columName3!=null && !columName3.equals("") &&  columName3!=null  && !columValue3.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName3+"='"+columValue3+"'");
				firstClause 		= 	false;
			}
			if(columName4 !=null && !columName4.equals("")){
				queryBuf.append(" order by "+columName4);
			}	
			
			
			session.beginTransaction();	
			 list = session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
			 }catch(Exception e){
			 printStackTraceMessage(e);
			 log.error(e);
			session.getTransaction().rollback();
				}
			finally {
			if(session.isOpen()){session.close();}
			}		
		return list;		
	}
	
	public ArrayList tableDetailsOrderById4(String tableName, String columName, int columValue,String columName2,int columValue2,String columName3, String columValue3,String columName4,String columName5, String columValue5) {
		ArrayList list						  =	   null;
		boolean firstClause 		= 	true;
		try {
			list						  =	   new ArrayList();
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
			if(columName!=null && !columName.equals("") && columValue !=0){
				queryBuf.append(" where c."+columName+"="+columValue+"");
				firstClause 		= 	false;
			}if(columName2!=null && !columName2.equals("") ){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName2+"="+columValue2+"");
				firstClause 		= 	false;
			}
			if(columName3!=null && !columName3.equals("") &&  columName3!=null  && !columValue3.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName3+"='"+columValue3+"'");
				firstClause 		= 	false;
			}
			if(columName5!=null && !columName5.equals("") &&  columValue5!=null  && !columValue5.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName5+"='"+columValue5+"'");
				firstClause 		= 	false;
			}
			queryBuf.append(firstClause ? " where " : " and ");
			queryBuf.append("  c.drafted=1 ");
			if(columName4 !=null && !columName4.equals("")){
				queryBuf.append(" order by "+columName4);
			}	
			
			Session session 			  =	   HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		    }catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}		
		return list;		
	}
	

	/*End of sudhakar methods*/
	public ArrayList tableDetailsOrderByIdForString(String tableName, String columName, String columValue,String columName2,String columValue2,String columName3, String columValue3,String columName4,String orderDir) {
		ArrayList list						  =	   null;
		boolean firstClause 		= 	true;
		Session session 			=	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
			if(columName!=null && !columName.equals("") && columValue!=null &&  !columValue.equals("")){
				queryBuf.append(" where c."+columName+"='"+columValue+"'");
				firstClause 		= 	false;
			}if(columName2!=null && !columName2.equals("") && columValue2!=null &&  !columValue2.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName2+"='"+columValue2+"'");
				firstClause 		= 	false;
			}
			if(columName3!=null && !columName3.equals("") &&  columName3!=null  && !columValue3.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName3+"='"+columValue3+"'");
				firstClause 		= 	false;
				}
			if(columName4 !=null && !columName4.equals("")){
				queryBuf.append(" order by "+columName4+" "+orderDir+"");
			}	
			
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	

	public ArrayList tableDetailsOrderByIdForString2(String tableName, String columName, String columValue,String columName2,String columValue2,String columName3, String columValue3,String columName4,String columValue4) {
		ArrayList list						  =	   null;
		boolean firstClause 		= 	true;
		try {
			list						  =	   new ArrayList();
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
			if(columName!=null && !columName.equals("") && columValue!=null &&  !columValue.equals("")){
				queryBuf.append(" where c."+columName+"='"+columValue+"'");
				firstClause 		= 	false;
				
			}if(columName2!=null && !columName2.equals("") && columValue2!=null &&  !columValue2.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName2+"='"+columValue2+"'");
				firstClause 		= 	false;
				
			}
			if(columName3!=null && !columName3.equals("") &&  columValue3!=null  && !columValue3.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName3+"="+columValue3+"");
				firstClause 		= 	false;
				
				
			}
			if(columName4 !=null && !columName4.equals("") && columValue4!=null  && !columValue4.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName4+"='"+columValue4+"'");
				firstClause 		= 	false;
			}	
			
			Session session 			  =	   HibernateUtil.getSessionFactory().getCurrentSession();
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		    }catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}		
		return list;		
	}
	
	/**
	 * @return ht of reasons list for transfer bed
	 */
	public Hashtable getReasonForTransferList() {
		
		try {
				ht 						=	dao.getMasterTableIdsAndNamesByString("reasonId","reasonDesc","MasterBedManagementReasonTbl","process","Transfer");
		}catch(Exception e){
			log.error(e);
		}
		
		return ht;
	}

	
	
	
	
	public Hashtable getDepartmentBySerGroup(Integer id) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNamesForDistinct("masterDepartmentTbl.deptId","masterDepartmentTbl.departmentDesc","MasterMaterialServiceHeaderTbl","masterServiceMaterialGroupTbl.serviceMaterialGroupId",id,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public Hashtable getServiceByDepartment(Integer id) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("materialServiceId","materialServiceDesc","MasterMaterialServiceHeaderTbl","masterDepartmentTbl.deptId",id,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	/**
	 * @author anil.kumar
	 * @param id
	 * @return
	 */
	public Hashtable getServicesFromMaterialServiceGroup(Integer id) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("materialServiceId","materialServiceDesc","MasterMaterialServiceHeaderTbl","masterServiceMaterialGroupTbl.serviceMaterialGroupId",id,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	public Hashtable getProcedureFromDepartment(Integer deptId,String sgId) {
		
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getProcedureFromDepartment(deptId,sgId);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public Hashtable getOTProcedure() {
		
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNamesByStringAndStringCriteria("materialServiceSpId","materialDesc", "MsMatServiceHeaderSpTbl","masterBillHeadsTbl.billHeadsCode", "Z4","deleteFlag","0"); 
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	
	public String getScheduleDetailsFromPatId(String id ) {
		
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat dat	=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sd	=	new SimpleDateFormat("HH:mm");
		ArrayList list						=	new ArrayList();
		Session	session  					=	HibernateUtil.getSessionFactory().openSession();	
		ShedulingDetailsTbl 	sc	        =   null;
		String desc                         =   "";
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		try{
			Long 	cTime 	 =  	sd.parse(sd.format(resultdate)).getTime();
			int	date	 =	    dat.parse(dat.format(resultdate)).getDate();
			session.beginTransaction();	
			list							= 	(ArrayList) session.createQuery("from ShedulingDetailsTbl a where  a.patientDetailsTbl.patientId='"+id+"' and shedulingDate >= current_date").list();
			session.getTransaction().commit();
			if(list.size() != 0){
				Iterator itr				=	list.iterator();
				int i						=	1;
				while(itr.hasNext()){
					sc						=	(ShedulingDetailsTbl)itr.next();
					if(dat.parse(dat.format(sc.getShedulingDate())).getDate()==  date && sd.parse(sc.getFromTime()).getTime()>cTime || dat.parse(dat.format(sc.getShedulingDate())).getDate()>date){
						if(i == 1){
							desc 				=  	sc.getEmpDetailsTbl().getFirstName()+","+sc.getFromTime()+","+sc.getToTime()+","+sdf.format(sc.getShedulingDate());
						} else {
							desc				=	desc + "@"+sc.getEmpDetailsTbl().getFirstName()+","+sc.getFromTime()+","+sc.getToTime()+","+sdf.format(sc.getShedulingDate());
						}
						i++;
					}
				}
			}
		}catch (ParseException e1) {
			log.error(e1);
		}catch(Exception e){
			log.error(e);
			
		}		
	 return desc;		
	}

	/**
	 * @param patientId
	 * @return banner details
	 * @ Author Anil Kumar.T
	 */
	public ArrayList getBannerDetails(String patientId,String episodeId) {
		ArrayList list = null;
		try {
             
			list = dao.getBannerDetails(patientId,episodeId,getCurrentServerDate());
		} catch (Exception e) {
			 
			log.error(e);
		}
		return list;
	}
	/**
	 * @param patId
	 * @return banner risks list
	 */
	public ArrayList getBannerRisks(String patId) {
		ArrayList list = null;
		try {

			list = dao.getBannerRisks(patId);
		} catch (Exception e) {
			log.error(e);
		}
		return list;
	}
	/**
	 * @param patientID
	 * @param episodeID
	 * @return tpa list
	 */
	public Hashtable getTPAListpayer(String patientID,String episodeID){
		Hashtable ht= null;
		try{
			ht= dao.getMasterTableIdsAndNamesByStringAndStringCriteria("msCustomerSpTbl.customerSpCode","msCustomerSpTbl.name1","EpisodePayerPlanTbl","patientDetailsTbl.patientId",patientID,"episodeDetailsTbl.episodeId",episodeID);	
		}catch(Exception e){ log.error(e); }
		return ht; 
	}
	public Hashtable getTPAListpayer1(String patientID,String episodeID){
		Hashtable ht= null;
		try{
			ht= dao.getMasterTableIdsAndNamesByStringAndStringCriteria1("msCustomerSpTbl.customerSpCode","msCustomerSpTbl.name1","EpisodePayerPlanTbl","patientDetailsTbl.patientId",patientID,"episodeDetailsTbl.episodeId",episodeID);	
		}catch(Exception e){ log.error(e);}
		return ht; 
	}
	/**
	 * @param patientID
	 * @param episodeID
	 * @return tpa list
	 */
	public Hashtable getTPAListpayerForFinancialDischarge(String patientID,String episodeID){
		Hashtable ht= null;
		try{
			ht= dao.getTPAListpayerForFinancialDischarge(patientID,episodeID);	
		}catch(Exception e){ }
		return ht; 
	}
	//Jayasree.Y
	public String isSlotsAvailableforGeneralSchedule(String slotDate,Long resourceid,Integer activityid,String rosterID){
		String status="";
		try{
			if(slotDate!= null)
				status = dao.isSlotsAvailableforGeneralSchedule(slotDate,resourceid,activityid,rosterID);
		}
		catch(Exception e){
			 
			log.error(e);
		}
		return status; 
	}
	//Jayasree.Y
	public String isSlotsAvailable(String slotDate){
		String status="";
		try {
			if(!slotDate.equalsIgnoreCase(""))
				status = dao.isSlotsAvailable(slotDate);
		}
		catch(Exception e){
			 
			log.error(e);
		}
		return status; 
	}
	
	//Akshat
		public String isSlotsAvailableWith24HrsFormat(String slotDate){
			String status="";
			try {
				if(!slotDate.equalsIgnoreCase(""))
					status = dao.isSlotsAvailable(slotDate);
			}
			catch(Exception e){
				 
				log.error(e);
			}
			return status; 
		}
	public String getPatientNameFromId(String patId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("patientId","firstName","PatientDetailsTbl",patId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	public String getPatientDOBFromId(String patId) {
		String desc = "";
		try {
			desc =dao.getDescFromIdDate("patientId","dob","PatientDetailsTbl",patId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	public String getPatientGenderFromPatientId(String patId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("patientId","masterGenderTbl.genderDesc","PatientDetailsTbl",patId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	public String getPatientMobileFromPatientId(String patId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("patientId","mobile","PatientDetailsTbl",patId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	
	
	/**
	 * @return ht of reasons list for transfer bed
	 */
	public Hashtable getAllTests() {
		
		Session session 			=	HibernateUtil.getSessionFactory().openSession();
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		ArrayList it=null;
		ArrayList it1=null; 
		try {
			session.beginTransaction();
			String qry	="select t.testId,t.testDesc from MasterTestTbl t order by t.testDesc asc"	;
			Query queryobj 			= 	session.createQuery(qry);			
			it				=	(ArrayList)queryobj.list();
			for (int i = 0; i < it.size(); i++) {
			Object[] bean		=	(Object[])it.get(i);
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			String qry1	="select p.testgroupId,p.testGroupDesc from MasterTestgroupTbl p  order by p.testGroupDesc asc"	;
			Query queryobj1 			= 	session.createQuery(qry1);			
			it1				=	(ArrayList)queryobj1.list();
			for (int i = 0; i < it1.size(); i++) {
			Object[] bean		=	(Object[])it1.get(i);
				listOfIds.add(String.valueOf(bean[0]));
				ht.put(String.valueOf(bean[0]), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		
		return ht;
	}
	public Hashtable getMasterTest(String cGp) {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("testId","testDesc","MasterTestTbl","msLaboratorySpTbl.laboratorySpId",Integer.parseInt(cGp),emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
			
		}
		return ht;
	}
	public Hashtable getDepartmentFromServiceGroup(int serviceGroup) {
		int emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 				= 	null;
		try {			
			ht 						=	dao.getMasterTableIdsAndNamesForDistinct("masterDepartmentTbl.deptId","masterDepartmentTbl.departmentDesc","MasterMaterialServiceHeaderTbl","masterServiceMaterialGroupTbl.serviceMaterialGroupId",serviceGroup,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	public Hashtable getDepartmentFromSpServiceGroup(String serviceGroup) {//To be used in OT
		int emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 				= 	null;
		try {			
			ht 						=	dao.getMasterTableIdsAndNamesForDistinctString("masterDepartmentTbl.deptId","masterDepartmentTbl.departmentDesc","MsMatServiceHeaderSpTbl","masterBillHeadsTbl.billHeadsCode",serviceGroup,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * @param patientID
	 * @param episodeID
	 * @return service list
	 * @ Author Anil Kumar.T
	 */
	public ArrayList getServiceList(String patientID, String episodeID){
		ArrayList serList = new ArrayList();
		try{
			serList = dao.getServiceList(patientID,episodeID);
		}catch(Exception e){
			 
			log.error(e);
		}
		return serList;
	}
	
	public Integer getDiscountIsMultiple(String patientID, String episodeID){
		Integer isMultiple	=	null;
		try{
			isMultiple = dao.getDiscountIsMultiple(patientID,episodeID);
		}catch(Exception e){
			 
			log.error(e);
		}
		return isMultiple;
	}
	
	public String getDiscountIDByPatientId(String patientID, String episodeID){
		String  serviceID = "";
		try{
			serviceID = dao.getDiscountIDByPatientId(patientID,episodeID);
		}catch(Exception e){
			 
			log.error(e);
		}
		return serviceID;
	}
	/**
	 * @param serID
	 * @return service id
	 * @ Author Anil Kumar.T
	 */
	public String getDiscountID(int serID){
		String  serviceID = "";
		try{
			serviceID = dao.getDiscountIDBySerRendID(serID);
		}catch(Exception e){
			 
			log.error(e);
		}
		return serviceID;
	}
	/**
	 * @param patid
	 * @param epiid
	 * @param billno
	 * @return paid amount
	 * @ Author Anil Kumar.T
	 */
	public String getPaidAmtByPatidEpidBillNo(String patid,String epiid,String billno){
		String paidamt = "";
		try{
			paidamt = dao.getPaidAmtByPatidEpidBillNo(patid,epiid,billno);
		}catch(Exception e){
			 
			log.error(e);
		}
		return paidamt;					
	}
	public String getPaidAmtByPatidEpidReceiptNo(String patid,String epiid,String billno){
		String paidamt = "";
		try{
			paidamt = dao.getPaidAmtByPatidEpidReceiptNo(patid,epiid,billno);
		}catch(Exception e){
			 
			log.error(e);
		}
		return paidamt;					
	}
	/**
	 * @param patid
	 * @param epiid
	 * @param billno
	 * @return discount amount
	 * @ Author Anil Kumar.T
	 */
	public String getDiscountAmtByPatidEpidBillNo(String patid,String epiid,String billno){
		String disctamt = "";
		try{
			disctamt = dao.getDiscountAmtByPatidEpidBillNo(patid,epiid,billno);
		}catch(Exception e){
			 
			log.error(e);
		}
		return disctamt;					
	}
	
	public String getDiscountAmountByReceiptNo(String patid,String epiid,String receiptno){
		String disctamt = "";
		try{
			disctamt = dao.getDiscountAmountByReceiptNo(patid,epiid,receiptno);
		}catch(Exception e){
			 
			log.error(e);
		}
		return disctamt;					
	}
	public String getDiscountAmountByAuthNo(String patid,String epiid,String id){
		String disctamt = "";
		try{
			disctamt = dao.getDiscountAmountByAuthNo(patid,epiid,id);
		}catch(Exception e){
			 
			log.error(e);
		}
		return disctamt;					
	}
	
	
	/**
	 * @param patid
	 * @param epiid
	 * @param billno
	 * @return total amount
	 * @ Author Anil Kumar.T
	 */
	public String getTotalAmtByPatidEpidBillNo(String patid,String epiid,String billno){
		String totamt = "";
		try{
			totamt = dao.getTotalAmtByPatidEpidBillNo(patid,epiid,billno);
		}catch(Exception e){
			 
			log.error(e);
		}
		return totamt;					
	}
	/**
	 * @ Author Anil Kumar.T
	 * @param patid
	 * @param epiid
	 * @param billNo
	 * @param sgid
	 * @return amount
	 */
	public double getSGAmt(String patid,String epiid,String billNo,int sgid){
		double amt = 0.00;
		try{
			amt = dao.getSGAmt(patid,epiid,billNo,sgid);
		}catch(Exception e){
			 
			log.error(e);
		}
		return amt;
	}
	/**
	 * @ Author Anil Kumar.T
	 * @param patid
	 * @param epiid
	 * @param billNo
	 * @param sgid
	 * @param deptid
	 * @return amt
	 */
	public double getSGDeptAmt(String patid,String epiid,String billNo,int sgid,int deptid){
		double amt = 0.00;
		try{
			amt = dao.getSGDeptAmt(patid,epiid,billNo,sgid,deptid);
		}catch(Exception e){
			 
			log.error(e);
		}
		return amt;
	}
	/**
	 * @ Author Anil Kumar.T
	 * @param patid
	 * @param epiid
	 * @param billNo
	 * @param sgid
	 * @param deptid
	 * @param serID
	 * @return amt
	 */
	public double getSGDeptServiceAmt(String patid,String epiid,String billNo,int sgid,int deptid,int serID){
		double amt = 0.00;
		try{
			amt = dao.getSGDeptServiceAmt(patid,epiid,billNo,sgid,deptid,serID);
		}catch(Exception e){
			 
			log.error(e);
		}
		return amt;
	}
	/**
	 * @ Author Anil Kumar.T
	 * @param patid
	 * @param epiid
	 * @param billid
	 * @return total Amount
	 */
	public double getTBAAmount(String patid,String epiid,String billid){
		double amt = 0.00;
		try{
			amt = dao.getTBAAmount(patid,epiid,billid);
		}catch(Exception e){
			 
			log.error(e);
		}
		 return amt;
	}
	/**
     * @param getting id From description .
     * @return String.
     *  @ Author Jayasree.Y
     */
	public String getDeptIdFromDeptName(String desc) {		
		String description		=	"";
		try {
			description 		=	dao.getIDFromDesc("departmentDesc","deptId","MasterDepartmentTbl",desc);			
		}catch(Exception e){
			 
			log.error(e);
		}
		return description;
	}

	
	public String getServiceDescFromId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("materialServiceId","materialServiceDesc","MasterMaterialServiceHeaderTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getServiceSpDescFromId(String Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	/**
	 * author Anil Kumar.T
	 * @return list of collection sites
	 */
	public Hashtable getCollectionSite() {
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("collectionSiteId","collectionSiteDesc","MasterCollectionSiteTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Anil Kumar.T
	 * @return list of collection routes
	 */
	public Hashtable getCollectionRoute() {
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("collectionRouteId","collectionRouteDesc","MasterCollectionRouteTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Anil Kumar.T
	 * @return list of collection methods
	 */
	public Hashtable getCollectionMethod() {
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("collectionMethodId","collectionMethodDesc","MasterCollectionMethodTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Anil Kumar.T
	 * @param sampleID
	 * @return list
	 */
	public ArrayList getSampleViewDetails(String sampleID) {
		ArrayList list = null;
		try {
			LabDAO labdao = new LabDAO();
			list = labdao.getSampleViewDetails(sampleID);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return list;
	}
	/**
	 * author Anil Kumar.T
	 * @param lab
	 * @return DEPT iD
	 * 
	 */
	public int getDepartment(String lab) {
		int dept = 0;
		try {
			dept = dao.getDepartment(lab);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return dept;
	}

	/**
     * @return getting  discountTypeId and discountTypeDesc in HashTable .
     * @author Govindaraju
     */
	public Hashtable getDiscTypeList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 					=	dao.getMasterTableIdsAndNames("discountTypeId","discountTypeDesc","MasterDiscountTypeTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
     * @return getting   HashTable .
     * @author Govindaraju
     */
	public Hashtable getDiscountServiceGroupList(String pat_id,String epi_id) {
		Hashtable 	ht				= 	new Hashtable();
		ArrayList 	listOfIds 		= 	new ArrayList();
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String hqlQuery 		=   "select r.masterMaterialGroupSpTbl.materialGroupSpId,r.masterMaterialGroupSpTbl.materialGroupSpDesc from EpisodeServiceRenderedTbl r where  r.serviceRenderedId not in (select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p  where p.patientDetailsTbl.patientId='"+pat_id+"' and p.episodeDetailsTbl.episodeId= '"+epi_id+"') and r.deleteFlag=1 and r.patientDetailsTbl.patientId = '"+pat_id+"' and r.episodeDetailsTbl.episodeId = '"+epi_id+"' group by r.masterMaterialGroupSpTbl.materialGroupSpId,r.masterMaterialGroupSpTbl.materialGroupSpDesc";
			Query queryobj 			= 	session.createQuery(hqlQuery);	
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return ht; 
	}
	public Hashtable getDiscountDeptList(String pat_id,String epi_id) {
		Hashtable 	ht				= 	new Hashtable();
		ArrayList 	listOfIds 		= 	new ArrayList();
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String hqlQuery = "select r.masterDepartmentTbl.deptId,r.masterDepartmentTbl.departmentDesc from EpisodeServiceRenderedTbl r where r.patientDetailsTbl.patientId = '"+pat_id+"' and r.episodeDetailsTbl.episodeId = '"+epi_id +"' and r.masterDepartmentTbl.flag=1 and r.servicePrice!=0 group by r.masterDepartmentTbl.deptId,r.masterDepartmentTbl.departmentDesc" ;
			Query queryobj 			= 	session.createQuery(hqlQuery);
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return ht; 
	}
	public Hashtable getDiscountServiceList(String pat_id,String epi_id) {
		Hashtable 	ht				= 	new Hashtable();
		ArrayList 	listOfIds 		= 	new ArrayList();
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();	
		try {
			session.beginTransaction();
			String hqlQuery = "select distinct r.masterMaterialServiceHeaderTbl.materialServiceId,r.masterMaterialServiceHeaderTbl.materialServiceDesc from EpisodeServiceRenderedTbl r where   r.patientDetailsTbl.patientId = '"+pat_id+"' and r.episodeDetailsTbl.episodeId = '"+epi_id +"' order by r.masterMaterialServiceHeaderTbl.materialServiceDesc" ;
			Query queryobj 			= 	session.createQuery(hqlQuery);			
			Iterator it				=	queryobj.iterate();
			while (it.hasNext()){
				Object[] bean		=	(Object[])it.next();
				listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
				ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
			}
			ht.put("Ids", listOfIds);			
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return ht; 
	}
	
	/**
	 * @param patId
	 * @return desc
	 */
	public String getEpisodeTypeFromEpisodeID(String patId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("episodeId","episodeType","EpisodeDetailsTbl",patId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
  /***    
   *     ----------------- Radiology Methods Started -------------------------------
   * 
   * ----------------------Radiology New methods by vijay kumar----------------------   
   */
	
	public Hashtable getTestType() {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("testTypeId","testTypeDesc","MasterRadiologyTestTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public Hashtable getHistoryType() {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("cancerId","cancerDesc","MasterCancerHistoryTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public Hashtable getRadiologyTestName() {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getRadMasterTableIdsAndNamesForGroupBy("msMatServiceHeaderSpTbl.materialServiceSpId","msMatServiceHeaderSpTbl.materialDesc","MasterMaterialServiceRadiologyTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue,"msMatServiceHeaderSpTbl.materialServiceSpId");
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public byte[] getRadBarcode(String orderID) {
		byte[] barCodeInByte=null;
		try{
			if(orderID != null && !orderID.equalsIgnoreCase("")){
				BitMatrix bitMatrix = new Code128Writer().encode(orderID, BarcodeFormat.CODE_128, 300, 30, null);
			    if(bitMatrix != null){
			    	MatrixToImageWriter.toBufferedImage(bitMatrix);
			        ByteArrayOutputStream barCodeS = new ByteArrayOutputStream();
					ImageIO.write(  MatrixToImageWriter.toBufferedImage(bitMatrix), "png", barCodeS );
					barCodeS.flush();
					barCodeInByte = barCodeS.toByteArray();
					barCodeS.close();
			    }
			}
			
        
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		
		return barCodeInByte;
	} 
	
	
	//--------------End of Radiology New methods by vijay kumar------------------------
	
//Radiotheraphy Bar Code	puspita
	
public byte[] getRadiotheraphyBarCode(String  rtNo){
	byte[] barCodeInByte=null;
	try{
	BitMatrix bitMatrix;
    bitMatrix = new Code128Writer().encode(rtNo, BarcodeFormat.CODE_128, 300, 30, null);
    MatrixToImageWriter.toBufferedImage(bitMatrix);
    ByteArrayOutputStream barCodeS = new ByteArrayOutputStream();
	ImageIO.write(  MatrixToImageWriter.toBufferedImage(bitMatrix), "png", barCodeS );
	barCodeS.flush();
	barCodeInByte = barCodeS.toByteArray();
	barCodeS.close();
	}catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
	}
	
	return barCodeInByte;
		
	}

public byte[] getInspectionBarCode(String  setCode){
	byte[] barCodeInByte=null;
	try{
	BitMatrix bitMatrix;
    bitMatrix = new Code128Writer().encode(setCode, BarcodeFormat.CODE_128, 300, 30, null);
    MatrixToImageWriter.toBufferedImage(bitMatrix);
    ByteArrayOutputStream barCodeS = new ByteArrayOutputStream();
	ImageIO.write(  MatrixToImageWriter.toBufferedImage(bitMatrix), "png", barCodeS );
	barCodeS.flush();
	barCodeInByte = barCodeS.toByteArray();
	barCodeS.close();
	}catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
	}
	
	return barCodeInByte;
		
	}



	
	public Hashtable getVendorListForRadiology() {
		
		try {
			ht 					=	dao.getMasterTableIdsAndNameStr("vendorId","vendorDesc","MasterVendorTbl","vendorFlag","R","",0);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getVendorListForLaboratory() {
		
		try {
			ht 					=	dao.getMasterTableIdsAndNameStr("vendorId","vendorDesc","MasterVendorTbl","vendorFlag","L","",0);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getVendorListForOthers() {
		
		try {
			ht 					=	dao.getMasterTableIdsAndNameStr("vendorId","vendorDesc","MasterVendorTbl","vendorFlag","O","",0);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getTestNameFromType(Integer  id) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNamesForDistinct("masterMaterialServiceHeaderTbl.materialServiceId","masterMaterialServiceHeaderTbl.materialServiceDesc","MasterMaterialServiceRadiologyTbl","masterRadiologyTestTypeTbl.testTypeId",id,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getActivityArea(Integer  id) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("roomId","roomDesc","MasterRadiologyLabTbl","masterRadiologyTestTypeTbl.testTypeId",id,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	public String getTestNameFromTestID(Integer testId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("materialServiceId","materialServiceDesc","MasterMaterialServiceHeaderTbl",testId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	/**
	 * author Anil Kumar.T
	 * @return list of film types list
	 */
	public Hashtable getFilmTypes(String id) {
		
		String serId=null;
		Hashtable ht 			= 	null;
		try {
			if(id!=null && !id.equals("")){
				serId=id;
			}
			ht 					=	dao.getMasterTableIdsAndNamesForFilmTypes("masterFilmTypeTbl.filmTypeId","masterFilmTypeTbl.filmTypeDesc","MasterMaterialServiceRadiologyTbl","msMatServiceHeaderSpTbl.materialServiceSpId",serId,"",0,"masterFilmTypeTbl.filmTypeId");
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	/**
	 * author Anil Kumar.T
	 * @param id
	 * @param fid
	 * @return list of film sizes
	 */
	public Hashtable getFilmSizes(String id,int fid) {
		
		Hashtable ht 			= 	null;
		String  serId=null;
		try {
			if(id!=null && !id.equals("")){
				serId=id;
			}
			ht 					=	dao.getMasterTableIdsAndNamesForFilmSizes("masterFilmSizeTbl.filmSizeId","masterFilmSizeTbl.filmSizeDesc","MasterMaterialServiceRadiologyTbl","msMatServiceHeaderSpTbl.materialServiceSpId",serId,"masterFilmTypeTbl.filmTypeId",fid);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	/**
	 * author Anil Kumar.T
	 * @return amounts of contrast
	 */
	public Hashtable getAmountContrast() {
		
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("id","amount","MasterAmtContrastTbl","",0,"",0);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	/**
	 * author Anil Kumar.T
	 * @return contrast types
	 */
	public Hashtable getContrastType() {
		
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("contrastId","contrastDesc","MasterContrastTypeTbl","",0,"",0);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	/**
	 * author Anil Kumar.T
	 * @return radiology technitions name
	 */
	public Hashtable getRadiologyTechName() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByString("employeeId","firstName","EmpDetailsTbl","masterEmpTypeTbl.empFlag","Radiology Technician");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Anil Kumar.T
	 * @return anastetions name
	 */
	public Hashtable getAnastheticName() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByString("employeeId","firstName","EmpDetailsTbl","masterEmpTypeTbl.empFlag","Anesthetist");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Anil Kumar.T
	 * @return complaints
	 */
	public Hashtable getPostProceduralComplaints() {
		
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("complicationId","complicationDesc","MasterPostProcedureComplicationsTbl","",0,"",0);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	/**
	 * author Anil Kumar.T
	 * @param id
	 * @return no of images
	 */
	public ArrayList getNoImages(String id) {
		
		ArrayList list			=	new ArrayList();
		try {
			list 					=	dao.getNoImages(id);
		}catch(Exception e){
			log.error(e);
			 
		}
		return list;
	}
	
	/**
	 * author ramesh
	 * @return string
	 */
	public String getVendorNameFromVendorID(String venderID) {
		String desc = "";
		try {
			desc =dao.getIDFromDesc("vendorId","vendorDesc","MasterVendorTbl",venderID);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	/**
	 * author ramesh
	 * @return string
	 */
	public String getRadiologyInstruction(String  serviceid) {
		
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNamesByString("materialServiceRadiologyId", "instructions", "MasterMaterialServiceRadiologyTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", serviceid);
		}catch(Exception e){
			 
		}
		String  radioName ="";
		ArrayList listOfIds =	(ArrayList) ht.get("Ids");
		if(listOfIds.size()!=0){
			
			Integer id 			= 	Integer.parseInt(listOfIds.get(0).toString());
			if(ht!=null && ht.size()!=0 ){
				if(ht.get(id) != null && ht.get(id) != "null")
					radioName        =  ht.get(id).toString();			
			}
		}
		
		return radioName;
	}
	
	public String getCardiologyInstruction(String  serviceid) {
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNamesByString("materialServiceRadiologyId", "instructions", "MasterMaterialServiceCardiologyTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", serviceid);
		}catch(Exception e){
			 
		}
		String  radioName ="";
		ArrayList listOfIds =	(ArrayList) ht.get("Ids");
		if(listOfIds.size()!=0){
			
			Integer id 			= 	Integer.parseInt(listOfIds.get(0).toString());		
			if(ht!=null && ht.size()!=0 ){			
					radioName        =  ht.get(id).toString();			
			}
		}
		
		return radioName;
	}
	/**
	 * author ramesh
	 * @return string
	 */
	public String getMasterRadiologyRoomdesc(Integer id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("roomId","roomDesc","MasterRadiologyLabTbl",id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	
	
	
	/**
	 * author Anil Kumar.T
	 * @param pid
	 * @param eid
	 * @param uid
	 * @param tid
	 * @param testid
	 * @return list
	 */
	public ArrayList getImage(String pid, String eid, String uid,String tid,String testid){
		ArrayList list= null;
		try{   
			list= dao.getImage(pid, eid, uid,tid,testid);	
		}
		catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
	/*
	 * Govind diet plan methods
	 * */
	/**
	 * author anil Kumar T 
	 * @return hastable
	 */
	public Hashtable getServiceTimes() {
		
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("serviceTimeId","serviceTimeDesc","MasterDietServiceTimeTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author anil Kumar T 
	 * @return hastable
	 */
	public Hashtable getMaterialListForDiet() {
		
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("materialServiceId","materialServiceDesc","MasterMaterialServiceHeaderTbl","masterServiceMaterialGroupTbl.serviceMaterialGroupId",1008,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Govindaraju 
	 * @return hastable
	 */
	public Hashtable getAMSnacksDetails() {
		
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("dietItemId","serviceMaterialDesc","MasterDietItemTbl","masterDietServiceTimeTbl.serviceTimeId",1004,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Govindaraju 
	 * @return hastable
	 */
	public Hashtable getBreakFastDetails() {
		
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("dietItemId","serviceMaterialDesc","MasterDietItemTbl","masterDietServiceTimeTbl.serviceTimeId",1001,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Govindaraju 
	 * @return hastable
	 */
	public Hashtable getAfterNoonSnacksDetails() {
		
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("dietItemId","serviceMaterialDesc","MasterDietItemTbl","masterDietServiceTimeTbl.serviceTimeId",1006,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Govindaraju 
	 * @return hastable
	 */
	public Hashtable getLunchFoodDetails() {
		
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("dietItemId","serviceMaterialDesc","MasterDietItemTbl","masterDietServiceTimeTbl.serviceTimeId",1002,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Govindaraju 
	 * @return hastable
	 */
	public Hashtable getEveningSnacksDetails() {
		
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("dietItemId","serviceMaterialDesc","MasterDietItemTbl","masterDietServiceTimeTbl.serviceTimeId",1005,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Govindaraju 
	 * @return hastable
	 */
	public Hashtable getDinnerFoodDetails() {
		
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("dietItemId","serviceMaterialDesc","MasterDietItemTbl","masterDietServiceTimeTbl.serviceTimeId",1003,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Govindaraju 
	 * @return hastable
	 */
	public Hashtable getNightSnacksDetails() {
		
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("dietItemId","serviceMaterialDesc","MasterDietItemTbl","masterDietServiceTimeTbl.serviceTimeId",1007,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Govindaraju 
	 * @return hastable
	 */
	public Hashtable getDietProfile() {
		
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("dietProfileId","dietProfileDesc","MasterDietProfileTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Govindaraju 
	 * @return hastable
	 */
	public Hashtable getDietType() {
		
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("dietTypeId","dietTypeDesc","MasterDietTypeTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Govindaraju 
	 * @return hastable
	 */
	public Hashtable getDietPreference() {
		
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("dietPreferenceId","dietPreferenceDesc","MasterDietPreferenceTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * author Govindaraju 
	 * @return hastable
	 */
	
	public Hashtable getDietModifier() {
		
		Hashtable ht = null;
		try {
			ht 			=	dao.getMasterTableIdsAndNames("dietModifierId","dietModifierDesc","MasterDietModifierTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Govindaraju 
	 * @return String
	 */
	
	public String getServiceTimeFromItemId(Integer Id) {
		
		String desc = "";
		try {
			desc =dao.getServiceTimeFromItemId(Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	/**
	 * author Govindaraju 
	 * @return boolean
	 */
	
	public boolean getEpisodeStatus(String patientId) {
		
		boolean isOpen = false;
		try {
			isOpen = dao.getEpisodeStatus(patientId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return isOpen;
	}
	
	/**
	 * author Govindaraju 
	 * @return boolean
	 */
	
	public boolean patientStatus(String patientID) {
		
		boolean flag = true;
		flag = dao.getPatientStatus(patientID);
		return flag;
	}
	
	/**
	 * author Govindaraju 
	 * @return String
	 */
	
	public String getEpisodeIDFromPid(String patId) {
		
		String desc = "";
		try {
			desc =dao.getDescFromId("patientDetailsTbl.patientId","episodeId","EpisodeDetailsTbl",patId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	/**
	 * author Govindaraju 
	 * @return ArrayList
	 */
	
	public ArrayList getDiagnosisFromPatientID(String patId) {
		
		ArrayList al = null;
		try {
			al =dao.getDiagnosisFromPatientIDD(patId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return al;
	}
	
	/**
	 * author Govindaraju 
	 * @return int
	 */
	
	public int  getCalFromDietItem(String dietid) {
		
		int ss		=	0;
		try {
				ss		=	dao.getCalFromDietItem1(dietid);
		}catch(Exception e){
			 
			log.error(e);
			
		}
		return ss;
	}
	
	/**
	 * author Anil Kumar.T
	 * @return
	 */
	
	public Hashtable getThemeList() {
		try {
			ht 			=	dao.getMasterTableIdsAndNames("themeId","themeDesc","MasterThemeTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Jayasree.Y
	 * @return
	 */
	public String getPaymentMode(String patientID, String epiid, String billno){
		String pm = "";
		try{
			pm = dao.getPaymentMode(patientID, epiid, billno);
		}catch(Exception e){
			 
			log.error(e);
		}
		return pm;
	}
	/**
	 * author Govindaraju 
	 * @return boolean
	 */
	
	public ArrayList getEpisodeTypeAndId(String patientId) {
		
		ArrayList  list= null;
		try {
			list = dao.getEpisodeTypeAndId(patientId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return list;
	}
	
	/**
	 * author Govindaraju
	 * @return
	 */
	
	public List getBedDetailsWithDoctor(String patientId, String episodeId, String todayDate) {
		
		List list =null;
			try{
					list = dao.getBedDetailsWithDoctor(patientId,episodeId,todayDate);
			   }catch(Exception e){ log.error(e);
		     	}
		return list; 
	}

	
	public boolean getFemaleStatus(String patientId) {
		boolean isFemale = true;
		try {
			isFemale = dao.getPatientGender(patientId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return isFemale;
	}
	
	

	/** 
	 * this method is used for ajax funcationality for creating Roaster Screen
	 * @param countryId
	 * @return hashtable
	 */
	public Hashtable getDoctorsListByWard(Integer wardid) {
		
		try {
			ht 								=	dao.getDoctorsListByWard(wardid);
		}catch(Exception e){
			log.error(e);
			 
		}
		
		return ht;
	}
	
	/***
	 *  -------------------- Nursing Assesment methods starts------------------------------------------------
	 */
	
	public Hashtable getModeList() {
		
		try {
			ht 					=	dao.getMasterTableIdsAndNames("modeId","modeDesc","MasterModeAdmissionTbl","",0,"",0); 
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	public String getEpisodeTypeFromPatientID(String patId,String epiId) {
		
		String desc = "";
		try {
			desc =dao.getEpisodeTypeFromId(patId,epiId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public Hashtable getInductionMethod() {
		
		try {
			ht 					=	dao.getMasterTableIdsAndNames("inductionMethodId","inductionMethodDesc","MasterInductionMethodTbl","",0,"",0); 
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	public String getGender(String patId) {
		
		String desc = "";
		try {
			desc =dao.getDescFromId("patientId","masterGenderTbl.genderDesc","PatientDetailsTbl",patId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	

	/**
	 * author Govindaraju 
	 * @return String
	 */
	
	public String getDoseOrdered(String sugar, String insulin) {
		
		String desc = "";
		try {
			desc =dao.getDoseOrdered(sugar,insulin);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	/**
	 * author Anil Kumar.T
	 * @param patId
	 * @return list of allergens
	 */
	public String getListOfAllergens(String patId) {
		
		String str = "";
		try{
			str = dao.getListOfAllergens(patId);
		}catch(Exception e){
			 
			log.error(e);
		}
		return str;
	}
	
	/**
	 * author Anil Kumar.T
	 * @param matSerId
	 * @return
	 */
	public long getGenericIdFromMaterialId(int matSerId){
		
		long genericId = 0;
		try{
			genericId = dao.getGenericIdFromMaterialId(matSerId);
		}catch(Exception e){
			 
			log.error(e);
		}
		return genericId;
	}

	/***
	 *   ------------------methods for Nursing IO chart ---------------------------
	 */
	
	public Hashtable getInfusionList() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByStringCriteria("ioItemId","ioItemDesc","MasterIoItemsTbl","ioProductType","Infusions","","");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}	
	
	public Hashtable getFeedList() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByStringCriteria("ioItemId","ioItemDesc","MasterIoItemsTbl","ioProductType","Feed","","");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}	
	
	
	public Hashtable getMaintainList() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByStringCriteria("ioItemId","ioItemDesc","MasterIoItemsTbl","ioProductType","Maintenance","","");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}	
	
	public Hashtable getOralIntakeList() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByStringCriteria("ioItemId","ioItemDesc","MasterIoItemsTbl","ioProductType","Oral intake","","");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}	
	
	public Hashtable getBloodProdList() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByStringCriteria("ioItemId","ioItemDesc","MasterIoItemsTbl","ioProductType","Blood Products","","");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
		
	}	
	
	public Hashtable getOthersList() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByStringCriteria("ioItemId","ioItemDesc","MasterIoItemsTbl","ioProductType","others Input","","");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}	
	
	public Hashtable getDrainsList() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByStringCriteria("ioItemId","ioItemDesc","MasterIoItemsTbl","ioProductType","Drain","","");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}	
	
	public Hashtable getUrineOutputList() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByStringCriteria("ioItemId","ioItemDesc","MasterIoItemsTbl","ioProductType","Urine","","");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}	
	
	public Hashtable getRtAspirateList() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByStringCriteria("ioItemId","ioItemDesc","MasterIoItemsTbl","ioProductType","RT Aspirants","","");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}	
	
	
	public Hashtable getVomitsList() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByStringCriteria("ioItemId","ioItemDesc","MasterIoItemsTbl","ioProductType","Vomits","","");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}	
	
	public Hashtable getLooseToolsList() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByStringCriteria("ioItemId","ioItemDesc","MasterIoItemsTbl","ioProductType","Loose stools","","");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}	
	
	public Hashtable getOothersList() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNamesByStringCriteria("ioItemId","ioItemDesc","MasterIoItemsTbl","ioProductType","others Output","","");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}	
	
	public Hashtable getOtSchSurgeonList(String aID,String date,String ft,String tt) {
		Hashtable ht = null;
		try {	
			SimpleDateFormat  formatter         =   new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat  sdf         		=   new SimpleDateFormat(getDateFormat());				
			String date1                        =   sdf.format(formatter.parse(date));
			ht = dao.getOtSchSurgeonList(aID,date1,ft,tt);
			
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	public Hashtable getOtSchNurseList(String aID,String date,String ft,String tt) {
		Hashtable ht = null;
		try {
			SimpleDateFormat  formatter         =   new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat  sdf         		=   new SimpleDateFormat(getDateFormat());				
			String date1                        =   sdf.format(formatter.parse(date));
			ht = dao.getOtSchNurseList(aID,date1,ft,tt);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	public Hashtable getOtSchTechnicianList(String aID,String date,String ft,String tt) {
		Hashtable ht = null;
		try {
			SimpleDateFormat  formatter         =   new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat  sdf         		=   new SimpleDateFormat(getDateFormat());				
			String date1                        =   sdf.format(formatter.parse(date));
			ht = dao.getOtSchTechnicianList(aID,date1,ft,tt);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	public Hashtable getOtSchAnesthetisticList(String aID,String date,String ft,String tt) {
		Hashtable ht = null;
		try {
			SimpleDateFormat  formatter         =   new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat  sdf         		=   new SimpleDateFormat(getDateFormat());				
			String date1                        =   sdf.format(formatter.parse(date));
			ht = dao.getOtSchAnesthetisticList(aID,date1,ft,tt);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	public Hashtable getAnesthesiaMethodList() {
		
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("anesthesiaMethodId","anesthesiaMethodDesc","MasterAnesthesiaMethodsTbl","",0,"",0);											
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	public String getAnesthesiaMethodDescFromID(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("anesthesiaMethodId","anesthesiaMethodDesc","MasterAnesthesiaMethodsTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	/**
	 * author Govindaraju 
	 * @return String
	 */
	
	public String getAntiDoseOrdered(String inr, String drug) {
		
		String desc = "";
		try {
			desc =dao.getAntiDoseOrdered(inr,drug);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;

	}
	/** Anil Kumar T
     * @param getting Service Entity Desc from Id .
     * @return HashTable.
     */
	public Hashtable getServiceEntityFromControllingArea(int id){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("masterServiceEntityTbl.serviceEntityId","masterServiceEntityTbl.serviceEntityDesc","MasterControlAreaTbl","controlAreaId",id,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * author Akshat 
	 * @return hastable
	 * Removed Breakfast south indian and north indian
	 */
	public Hashtable getDietTypeByFlag(String flag) {
		
		Hashtable ht = null;
		byte status=1;
		try {
			ht 			=	dao.getDietTypeByFlag("dietTypeId","dietTypeDesc","MasterDietTypeTbl","isBreakFast",flag,"activeStatus",status);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	public Hashtable getDietTypeByFlagForDite() {
		
		Hashtable ht = null;
		try {
			ht 			=	dao.getDietTypeByFlagForDite("dietTypeId","dietTypeDesc","MasterDietTypeTbl","isBreakFast");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * author Akshat 
	 * @return integer
	 */
	public Integer getClosureHour() {
		
		Integer hours		=	0;
		try {
			Session session  	=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String qry       	=   "select episodeHours from MasterEpisodeTimingsTbl where episodeTypeId=1002";
			Query query         =  	session.createQuery(qry);
			hours				=	(Integer)query.uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			 
			log.error(e);
		}
		return hours;
	}
	
	/**Akshat
	 * getting bed Details using patientId
	 * @param patientId
	 * @return
	 * 
	 */
	public String getBedDetailsForDietitianWL(String patientId,String episodeId) {
		
		String bedValue = 	"";
		try {
			bedValue 	=	dao.getBedDetailsForDietitianWL(patientId,episodeId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return bedValue;
	}
	
	/**Akshat
	 * 
	 * @param patientId
	 * @return
	 * 
	 */
	public ArrayList searchMaterialsForSale(String patientId,String fdate,String tdate,String matId) {
		
		ArrayList list	=	new ArrayList();
		try {
			list 	=	dao.searchMaterialsForSale(patientId,fdate,tdate,matId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return list;
	}
	/** Anil Kumar T
     * @param getting profit Center Hierarchy Desc and Id  .
     * @return HashTable.
     */
	public Hashtable getProfitCenterHierarchyList() {
		
		Hashtable ht = null;
		try {
			ht 						=dao.getMasterTableIdsAndNames("profitCenterHierarchyId","profitCenterHierarchyDesc","MasterProfitCenterHierarchyTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/** Anil Kumar T
     * @param getting profit Center Hierarchy Desc and Id  .
     * @return HashTable.
     */
	public Hashtable getPaymentModeList() {
		
		Hashtable ht = null;
		try {
			ht 						=dao.getMasterTableIdsAndNamesOrderById("paymentModeId","paymentModeDesc","MasterPaymentModeTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/** Anil Kumar T
     * @param getting profit Center Group Desc and Id by Profit Center Hierarchy id .
     * @return HashTable.
     */
	public Hashtable profitCenterGroupByHierarchy(int id) {
		
		Hashtable ht = null;
		try {
			ht 						=dao.getMasterTableIdsAndNames("masterProfitCenterGroupTbl.profitCenterGroupId","masterProfitCenterGroupTbl.profitCenterGroupDesc","ProfitCenterGroupAssignmentTbl","masterProfitCenterHierarchyTbl.profitCenterHierarchyId",id,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/** Anil Kumar T
     * @param getting profit Center Group Desc from Id .
     * @return String.
     */
	public String getProfitCenterGroupNameFromprofitCenterGroupId(Integer profitGroupId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("profitCenterGroupId","profitCenterGroupDesc","MasterProfitCenterGroupTbl",profitGroupId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	/** Anil Kumar T
     * @param getting Service Entity Desc from Id .
     * @return HashTable.
     */
	public Hashtable getServiceEntityByProfitHierarchy(int id) {
		
		Hashtable ht = null;
		try {
			ht 						=dao.getServiceEntityByProfitHierarchy(id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/** Anil Kumar T
     * @param getting Cost Center Hierarchy Desc and Id by Controlling area id .
     * @return HashTable.
     */
	public Hashtable getccHierarchyControlAreaId(int id) {
		
		Hashtable ht = null;
		try {
			ht 						=dao.getccHierarchyControlAreaId(id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/** Anil Kumar T
     * @param getting profit Center  Desc and Id by Controlling area id .
     * @return HashTable.
     */
	public Hashtable getprofitCenterControlAreaId(int id) {
		
		Hashtable ht = null;
		try {
			ht 						=dao.getprofitCenterControlAreaId(id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/** Anil Kumar T
     * @param getting cost Center Group Desc and Id by Cost Center Hierarchy id .
     * @return HashTable.
     */
	public Hashtable getCostCenterGroupsByCostHierarchy(int id) {
		
		Hashtable ht = null;
		try {
			ht 						=dao.getMasterTableIdsAndNames("masterCostCenterGroupTbl.costCenterGroupId","masterCostCenterGroupTbl.costCenterGroupDesc","CcGroupHierarchyAssignmentTbl","masterCostCenterHierarchyTbl.costCenterHierarchyId",id,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/** Anil Kumar T
     * @param getting Service Entity Desc from Id .
     * @return HashTable.
     */
	public Hashtable getServiceEntityByCostHierarchy(int id) {
		
		Hashtable ht = null;
		try {
			ht 						=dao.getServiceEntityByCostHierarchy(id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/** Anil Kumar T
     * @param getting cost Center Group Desc from Id .
     * @return String.
     */
	public String getCostCenterGroupNameFromCostCenterGroupId(Integer costGroupId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("costCenterGroupId","costCenterGroupDesc","MasterCostCenterGroupTbl",costGroupId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	/** Anil Kumar T
     * @param getting cost Center  Desc from Id .
     * @return HashTable.
     */
	public Hashtable getCostCenterFromControlAreaId(int id) {
		
		Hashtable ht = null;
		try {
			ht 						=dao.getCostCenterFromControlAreaId(id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getCareTypes() {
		
		try {
			ht 					=	dao.getMasterTableIdsAndNames("careId","careDesc","MasterCareTypeTbl","",0,"",0); 
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	public String getCurrentOTID(String patID) {
		String otID="";
		try{
			otID = dao.getCurrentOTID(patID);
		}catch(Exception e){ log.error(e);}
		return otID; 
	}
	/** Anil Kumar T
     * @param getting cost Element Category  Desc from Id .
     * @return HashTable.
     */
	public Hashtable getCostElementCategoryList(String id) {
		
		try {
			ht 					=	dao.getMasterTableIdsAndNameStr("categoryId","categoryDesc","MasterCostEltCategoryTbl","CFlag",id,"",0); 
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/** Anil Kumar T
     * @param getting cost Element Category  Desc from Id .
     * @return HashTable.
     */
	public ArrayList getPrimaryCostElementDesc(String glCode,int coAreaid) {
		
		ArrayList list			=	new ArrayList();
		try {
			list 					=	dao.getPrimaryCostElementDesc(glCode,coAreaid); 
		} catch (Exception e) {
			 
			log.error(e);
		}
		return list;
	}
	/**
	 * author Anil Kumar.T
	 * @param id
	 * @return list
	 */
	public ArrayList getSecondaryCostElementDesc(long id) {
		
		ArrayList list			=	new ArrayList();
		try {
			list 					=	dao.getPrimaryCostElementDesc(id); 
		} catch (Exception e) {
			 
			log.error(e);
		}
		return list;
	}


   // ==================================   method for Purchase Requisiton  start=========================
	public Hashtable getAccountAssgmntCatgList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("accountAssignmentId","accountAssignmentDesc","MasterAccountAssignmentTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getItemCatgList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("itemCategoryId","itemCategoryDesc","MasterItemCategoryTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getMaterialGroups() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("serviceMaterialGroupId","serviceMaterialGroupDesc","MasterServiceMaterialGroupTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getStoreList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("storeId","storeDesc","MasterStoreTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	
	
	public Hashtable getMRPList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("employeeId","firstName","EmpDetailsTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}

	/**
	 * getting Role id and description in Hashtable
     * @return 
     * author Kiran G
     */
	public Hashtable getRolesList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("roleId","roleDesc","MasterRoleTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
	 * getting user id and Name in Hashtable
     * @return 
     */
	//Moved from Biach by venky
	public Hashtable getUserList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("userId","userName","UserProfilesTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getUsersList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getUserIdAndFullName();//dao.getMasterTableIdsAndNames("userId","userName","UserProfilesTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
	 * author Anil Kumar.T
	 * @param id
	 * @return Hash Table
	 */
	public Hashtable getFiscalVariantServiceEntity(int id) {
		
		try {
			ht 					=	dao.getMasterTableIdsAndNamesForCodeandDescDisplay("masterFyVariantTbl.fyVariantId","masterFyVariantTbl.fyVariantCode","masterFyVariantTbl.fyVariantDesc","MasterCompanyFyAssgnmtTbl","masterServiceEntityTbl.serviceEntityId",id,"",0); 
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * author Govindaraju V
	 * @return
	 */
	
	public Hashtable getPatientStatusList() {
		try {
			ht 			=	dao.getMasterTableIdsAndNames("patientStatusId","patientStatusDesc","MasterPatientStatusTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	
	/**
	 * author Govindaraju V
	 * @return
	 */
	
	public Hashtable getDrugsMaterialPhrcy() {
		try {
			ht 			=	dao.getMasterTableIdsAndNames("msMatServiceHeaderSpTbl.materialServiceSpId","drugName","MasterMaterialPharmacyTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	

	/**
	 * author Govindaraju V
	 * @return
	 */
	
	public Hashtable getProcedureList() {
		try {
			ht 			=	dao.getMasterTableIdsAndNames("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl","masterMaterialGroupSpTbl.materialGroupSpId",1011,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * author Govindaraju V
	 * @return
	 */
	
	public Hashtable getActiveProblemList() {
		try {
			ht 			=	dao.getMasterTableIdsAndNames("activeProblemId","activeProblemDesc","MasterActiveProblemsTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	public String getDrugNameFromIdMser(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("masterMaterialServiceHeaderTbl.materialServiceId","drugName","MasterMaterialPharmacyTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getDosageFromDrugIdMser(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("masterMaterialServiceHeaderTbl.materialServiceId","dosage","MasterMaterialPharmacyTbl",Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}

	
	public String getMaterialNameFromMaterialId(String materialId) {
		
		String desc = "";
		try {
			desc =dao.getDescFromId("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl",materialId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}


	/**
	 * author 
	 * @param materialId
	 * @return materailGrpName and materailGrpId
	 */
	
	public String getMaterialGroupFromMaterialID(String materialId) {
		
		String desc = "";
		try {
		    desc = dao.getMaterialGroupFromMaterialList(materialId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	public String getLocationsFromMaterialId(String materialId) {
		
		String desc = "";
		try {
			 desc = dao.getLocationsFromMaterialId(materialId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public double getPriceFromMaterialId(String materialId) {
		
		double amount=0;
		try {
			amount=dao.getPriceFromMaterialId(materialId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return amount;
	}
	
	public String getUomFromMaterialId(String materialId) {
		
		String desc = "";
		try {
			 desc = dao.getUomFromMaterialId(materialId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public Hashtable getStroesByLocation(Integer locationID) {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("masterStoreTbl.storeId","masterStoreTbl.storeDesc","StoreAssignmentTbl","masterLocationTbl.locationId",locationID,"",0);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getMaterialLocation(String materialId) {
		try {
			ht 					=	dao.getMasterTableIdsAndNamesWithString("masterLocationTbl.locationId","masterLocationTbl.locationDesc","MsMatServiceHeaderSpTbl","materialServiceSpId",materialId,"",0);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	public int checkMaterialRecordExist(Integer storeid,String materialid,Integer locid) {
		
		int count =0;
		try {
	         count              = dao.getcheckMaterialRecordExist(storeid,materialid,locid);
		}catch(Exception e){
			 
			log.error(e);
		}
		return count;
	}
	
	public Integer checkMaterialRecordExistWithoutLoc(Integer storeid,String materialid) {
		
		Integer quantity=0;
		try {
			quantity              = dao.checkMaterialRecordExistWithoutLoc(storeid,materialid);
		}catch(Exception e){
			 
			log.error(e);
		}
		return quantity;
	}
	public Double checkMaterialRecordExistPRMRP(Integer storeid,String materialid) {
		
		Double mrp=0.0;
		try {
			mrp              = dao.checkMaterialRecordExistPRMRP(storeid,materialid);
		}catch(Exception e){
			 
			log.error(e);
		}
		return mrp;
	}public String checkMaterialRecordExistPRVendor(Integer storeid,String materialid) {
		
		String vendorDesc="";
		try {
			vendorDesc              = dao.checkMaterialRecordExistPRVendor(storeid,materialid);
		}catch(Exception e){
			 
			log.error(e);
		}
		return vendorDesc;
	}
	public int checkPurchaseUnitAssignment(Integer purchaseID,Integer locid) {
		
		int count =0;
		try {
		//	ht 					=	dao.getMasterTableIdsAndNames("masterStoreTbl.storeId","masterStoreTbl.storeDesc","StoreAssignmentTbl","masterLocationTbl.locationId",locationID,"",0);
	         count              = dao.getcheckPurchaseUnitRecordExist(purchaseID,locid);
		}catch(Exception e){
			 
			log.error(e);
		}
		return count;
	}
		
	public String getNameFromPurchaseRequistion(String prid) {
		
		String desc = "";
		try {
			desc =dao.getDescFromId("prId","requisitionerName","PurchaseRequistionTbl",prid);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public Hashtable getUOMListFromMaterialId(String materialID) {
		
		Hashtable ht 					= 	null;
		try {
		//	ht 							=	dao.getMasterTableIdsAndNames("masterServiceEntityTbl.serviceEntityId","masterServiceEntityTbl.serviceEntityDesc","SeGroupAssignmentTbl","masterGroupTbl.groupId",serviceEntityId,emptyStringValue,emptyIntegerValue);
		    ht                          =   dao.getUOMListFromMaterialId (materialID); 
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getLocationsListFromMaterialId(String matID) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNamesByString("masterLocationTbl.locationId","masterLocationTbl.locationDesc","MsMatServiceHeaderSpTbl","materialServiceSpId",matID);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getMaterialGroupsListFromMaterialId(String matID) { 
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNamesByString("masterMaterialGroupSpTbl.materialGroupSpId","masterMaterialGroupSpTbl.materialGroupSpDesc","MsMatServiceHeaderSpTbl","materialServiceSpId",matID);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getStoreListFromLocationId(int matID) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("masterStoreTbl.storeId","masterStoreTbl.storeDesc","StoreAssignmentTbl","masterLocationTbl.locationId",matID,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	// ==================================   method for Purchase Requisiton  END=========================
	
	


	/**
	 * author Anil Kumar.T
	 * @param id
	 * @return Hash Table
	 */
	public Hashtable getCreditGlAccountByServiceEntity(int id) {
		
		try {
			ht 					=	dao.getMasterTableIdsAndNamesForCodeandDescDisplay("glAccountId","glAccountCode","glAccountShortDesc","MasterGlAccountTbl","masterServiceEntityTbl.serviceEntityId",id,"",0); 
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	public Hashtable getPatientTransferList() {
		
		Hashtable ht = null;
		try {
			ht 						=dao.getMasterTableIdsAndNames("transferId","transferDesc","MasterTransferTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}  
	
	/**
	 * author Anil Kumar.T
	 * @param id
	 * @return HashTable
	 */
	public Hashtable getGeneralLedgerDesc(int id) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("chartOfAccountsTbl.chartOfAccountsId","chartOfAccountsTbl.chartOfAccountsDesc","MasterCoaSeAssignmentTbl","masterServiceEntityTbl.serviceEntityId",id,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	public ArrayList getOTDiagnosisInOTProcess(String patientId) {
		ArrayList list = null;
		try {
			  list = dao.getOTDiagnosisInOTProcess(patientId);
		} catch (Exception e) {
			   
			  log.error(e);
		}
		return list;
	}
	//Anil Methods
	/**
	 * author Anil Kumar.T
	 * @return HashTable
	 */
	public Hashtable getServiceEntityFromVendor(String id) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNamesByString("masterServiceEntityTbl.serviceEntityId","masterServiceEntityTbl.serviceEntityDesc","MasterVendorTbl","vendorId",id);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
	 * author Anil Kumar.T
	 * @return HashTable
	 */
	public Hashtable getDoctorListByDept(long empId) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			EmpDetailsTbl emp=(EmpDetailsTbl)dao.getObject("EmpDetailsTbl", "employeeId", "", 0, empId);
			ht 			=	getDoctorListForDept(emp.getMasterDepartmentTblByDeptId().getDeptId());
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * author Anil Kumar.T
	 * @return HashTable
	 */
	public Hashtable getPaymentTermsFromVendor(String id) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getPaymentTermsFromVendor(id);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
	 * author Anil Kumar.T
	 * @return HashTable
	 */
	public Hashtable getPurchaseUnitFromVendor(String id) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNamesByString("masterPurchaseUnitTbl.purchaseUnitId","masterPurchaseUnitTbl.purchaseUnitDesc","MasterVendorTbl","vendorId",id);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
	 * author Anil Kumar.T
	 * @return HashTable
	 */
	public ArrayList getLocFromPUandSE(int serId,int purId) {
		
		ArrayList list	= 	new ArrayList();
		try {
			list 			=	dao.getMasterListById("PurchaseUnitAssignmentTbl","masterServiceEntityTbl.serviceEntityId",serId,"masterPurchaseUnitTbl.purchaseUnitId",purId);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return list; 
	}
	/**
	 * author Anil Kumar.T
	 * @return HashTable
	 */
	public ArrayList getSerEntityFromPUandSE(int locId,int purId) {
		
		ArrayList list	= 	new ArrayList();
		try {
			list 			=	dao.getMasterListById("PurchaseUnitAssignmentTbl","masterLocationTbl.locationId",locId,"masterPurchaseUnitTbl.purchaseUnitId",purId);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return list; 
	}
	/**
	 * author Anil Kumar.T
	 * @return HashTable
	 */
	public ArrayList getLocationListByServiceEntity(int serId) {
		
		ArrayList list	= 	new ArrayList();
		try {
			list 			=	dao.getMasterListById("LocationSeAssignmentTbl","masterServiceEntityTbl.serviceEntityId",serId,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return list; 
	}
	/**
	 * author Anil Kumar.T
	 * @return HashTable
	 */
	public ArrayList getServiceEntityFromLocation(int loc) {
		
		ArrayList list	= 	new ArrayList();
		try {
			list 			=	dao.getMasterListById("LocationSeAssignmentTbl","masterLocationTbl.locationId",loc,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return list; 
	}
	/**
	 * author Anil Kumar.T
	 * @return HashTable
	 */
	public String getUOMListByMaterialId(String matId) {
		
		String str		=	"";
		try {
			str 			=	dao.getUomFromMaterialId(matId);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return str; 
	}
	/**
	 * author Anil Kumar.T
	 * @return HashTable
	 */
	public ArrayList getMaterialGroupListByMatId(int matId) {
		
		ArrayList list	= 	new ArrayList();
		try {
			list 			=	dao.getMaterialGroupListByMatId(matId);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return list; 
	}
	/**
	 * @param matId
	 * @return list
	 */
	public ArrayList getLocAndStoreFromMaterial(String matId){
		ArrayList list=new ArrayList();
		try{
			list=dao.getLocAndStoreFromMaterial(matId);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
	//Start of Purchase order
	/**
	 * @return
	 */
	public Hashtable getServiceMaterialForExternal() {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("materialServiceId","materialServiceDesc","MasterMaterialServiceHeaderTbl","masterServiceMaterialTypeTbl.serviceMaterialTypeId",1004,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	/**
	 * @return
	 */
	public Hashtable getConditionTypePurchaseList() {
		
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("conditionTypesId","conditionTypesName","MasterConditionTypesTbl","masterPricingTypeTbl.pricingTypeId",1002,"",0);
		} catch(Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	//End of Purchase Order
	/**
	 * author Anil Kumar.T
	 * @return HashTable
	 */
	public Hashtable getValuationGlAccount() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsCodeAndNamesForDistinct("masterGlAccountTblByDebitGlAccountId.glAccountId","masterGlAccountTblByDebitGlAccountId.glAccountCode","masterGlAccountTblByDebitGlAccountId.glAccountShortDesc","MasterMmfiIntegrationTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * author Phanikumar Pullabhatla
	 * @return HashTable
	 */
	public Hashtable getCostComponentCreditGlAccount() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsCodeAndNamesForDistinct("masterGlAccountTblByCreditGlAccountId.glAccountId","masterGlAccountTblByCreditGlAccountId.glAccountCode","masterGlAccountTblByCreditGlAccountId.glAccountShortDesc","MasterMmfiIntegrationTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
	 * @param serEntityId
	 * @return tax
	 */
	public Hashtable getTaxMasterFromServiceEntity(int serEntityId) {
		
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("taxId","taxName","MasterTaxTbl","masterServiceEntityTbl.serviceEntityId",serEntityId,"",0);
		} catch(Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * author Anil Kumar.T
	 * @return HashTable
	 */
	public Hashtable getCostComponentGlAccount() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsCodeAndNamesForDistinct("masterGlAccountTbl.glAccountId","masterGlAccountTbl.glAccountCode","masterGlAccountTbl.glAccountShortDesc","CcGlAccountAssignmentTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * author Anil Kumar.T
	 * @return HashTable
	 */
	public Hashtable getPurchasesPricingTypeList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("pricingTypeId","pricingTypeDesc","MasterPricingTypeTbl","pricingTypeId",1002,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
	 * author Anil Kumar.T
	 * @return HashTable
	 */
	public Hashtable getAccountAssingmentList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("accountAssignmentId","accountAssignmentDesc","MasterAccountAssignmentTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
	 * author Anil Kumar.T
	 * @param id
	 * @return HashTable
	 */
	public Hashtable getGlAccountsFromCostComponent(int id) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsCodeAndNamesForDistinct("masterGlAccountTbl.glAccountId","masterGlAccountTbl.glAccountCode","masterGlAccountTbl.glAccountShortDesc","CcGlAccountAssignmentTbl","masterCostComponentTbl.costComponentId",id,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
	 * @param userId
	 * @return
	 */
	public Hashtable getCostCenterFromUser(int userId) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getCostCenterFromUser(userId);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	public ArrayList getProcessItems(String vendorId,String from,String to,String details) {
		
		ArrayList list	= 	new ArrayList();
		try {
			list 			=	dao.getProcessItems(vendorId,from,to,details);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return list; 
	}
	public Object getObject(String tblName,String columnName,String id,int ids,long lId) {
		
		Object list	= 	new Object();
		try {
			list 			=	dao.getObject(tblName,columnName,id,ids,lId);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return list; 
	}
	//maxResultOne
	public Object getObjectWithOneResult(String tblName,String columnName,String id,int ids,long lId) {
		
		Object list	= 	new Object();
		try {
			list 			=	dao.getObjectWithOneResult(tblName,columnName,id,ids,lId);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return list; 
	}
	
	public Object getObjectWithTwoConditions(String tblName,String columnName,String id,String columnTwo,String lId) {
		
		Object list	= 	new Object();
		try {
			list 			=	dao.getObjectWithTwoConditions(tblName,columnName,id,columnTwo,lId);
			
		} catch (Exception e) {
		   log.error(e);
		}
		return list; 
	}
	public Object getObjectWithTwoConditionsGRN(String tblName,String columnName,String id,String columnTwo,String lId) {
		
		Object list	= 	new Object();
		try {
			list 			=	dao.getObjectWithTwoConditionsGRN(tblName,columnName,id,columnTwo,lId);
			
		} catch (Exception e) {
		   log.error(e);
		}
		return list; 
	}
	
	
	public String getRTNo(String patientId) {
		
			String rt = 	"";
			try {
				rt 	=	dao.getRTNo(patientId);
			} catch (Exception e) {
				log.error(e);
			}
			return rt;
		}
	/**
	 * @author venkateswararao.k
	 * @param MId
	 * @return
	 */
	public Hashtable getAvailableMatrix(String MId,String componentName) {
		
		Hashtable ht=new Hashtable();
		String bgid=null;
		String bgDesc=null;
		ArrayList list=new ArrayList();
		ArrayList list2=new ArrayList();
		if(componentName.toLowerCase().contains(("PC").toLowerCase()) || componentName.toLowerCase().contains(("Whole").toLowerCase()) ){
		try {
			
			list 			=	dao.getAvailableMatrix(MId);
			for(int i=0;i<list.size();i++){
				
				bgid=list.get(i).toString();
				list2.addAll(dao.getBloodGroupDescBasedMatrix(bgid));
				for(int j=0;j<list2.size();j++){
					bgDesc=list2.get(j).toString();
					
					ht.put(bgid, bgDesc);
				}
			
			}
			ht.put("Ids", list);
		} catch (Exception e) {
		   log.error(e);
		}
		}
		else if(componentName.toLowerCase().contains(("FFP").toLowerCase())){
			
			Object obj=dao.getBloodGroupDesc(MId);
			bgDesc=obj.toString();
			ht.put(MId, bgDesc);
			ht.put("Ids", MId);
		}
		return ht; 
	}
	
	
	/*author
	 * Govindaraju V
	 */
	public String getIDfromERtoIP(String patID,String erID,String orderID){
		
		String id		=	"";
		try {
			id 			=	dao.getIDfromERtoIP(patID, erID, orderID);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return id; 
	}
	
	public Object getObjectWithDate(String tblName,String columnName,String id,String dateColumn,String dateVal) {
		
		Object list	= 	new Object();
		try {
			list 			=	dao.getObjectWithDate(tblName,columnName,id,dateColumn,dateVal);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return list; 
	}
	
	public Object getObjectWithDateAndString(String tblName,String columnName,String id,String dateColumn,String dateVal,String column2,String value2) {
		
		Object list	= 	new Object();
		try {
			list 			=	dao.getObjectWithDateAndString(tblName,columnName,id,dateColumn,dateVal,column2,value2);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return list; 
	}
	
	public String getRoasterDetailsByDoctor(Long id,String dateColumn) {
		
		String roasterId	=	"";
		try {
			roasterId		=	dao.getRoasterDetailsByDoctor(id,dateColumn);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return roasterId; 
	}
	public boolean updateEditFlag(String tblName,String columnName,String id,int ids,long lId,int updateValue,String editBy) {
		
		boolean flag=false;
		try {
			flag 			=	dao.updateEditFlag(tblName,columnName,id,ids,lId,updateValue,editBy);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return flag; 
	}
	/**
	 * author Anil Kumar.T
	 * @param user
	 * @return list
	 */
	public ArrayList getOpenClosePeriodStatus(UserProfilesTbl user,int accountType,String date){
		ArrayList list=new ArrayList();;
		try{
			list=dao.getOpenClosePeriodStatus(user,accountType,date);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
	/**
	 * author Anil Kumar.T
	 * @param user
	 * @return list
	 */
	public ArrayList getOpenClosePeriodStatusForVendor(String date,int serId){
		ArrayList list=new ArrayList();
		try{
			list=dao.getOpenClosePeriodStatusForVendor(date,serId);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
	/**
	 * author Anil Kumar.T
	 * @param user
	 * @param patCatId
	 * @param transactionCode
	 * @return MasterAccountDeterminationTbl object
	 */
	public MasterAccountDeterminationTbl getTransactionDetails(UserProfilesTbl user,int patCatId,String transactionCode){
		MasterAccountDeterminationTbl acc=new MasterAccountDeterminationTbl();
		try{
			acc=dao.getTransactionDetails(user,patCatId,transactionCode);
		}catch(Exception e){
			 
			log.error(e);
		}
		return acc;
	}
	/**
	 * author Anil Kumar.T
	 * @param user
	 * @param patId
	 * @param transactionCode
	 * @return MasterAccountDeterminationTbl object
	 */
	public MasterAccountDeterminationTbl getTransactionDetailsForPayment(UserProfilesTbl user,String patId,String transactionCode){
		MasterAccountDeterminationTbl acc=new MasterAccountDeterminationTbl();
		try{
			acc=dao.getTransactionDetailsForPayment(user,patId,transactionCode);
		}catch(Exception e){
			 
			log.error(e);
		}
		return acc;
	}
	/**
	 * @param matId
	 * @param poID
	 * @return Quantity
	 */
	public int getGRQuantityByPOID(int matId,String poID){
		int s=0;
		try{
			s = dao.getGRQuantityByPOID(matId,poID);
		}catch(Exception e){ log.error(e);}
		return s; 
	}
	
	public ArrayList getMedicalDeathList() {
		ArrayList list = null;
		try {
			  list = dao.getMedicalDeathList();
		} catch (Exception e) {
			   
			  log.error(e);
		}
		return list;
	}
	
	/** Govindaraju V
     * @param getting PatientId .
     * @return String.
     */
	public String getMedicalDischargedPatientId(String pid,String epiId) {
		String desc = "";
		try {
			desc =dao.getMedicalDischargedPatientId(pid,epiId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	/** Govindaraju V
     * @param getting EpisodeId status open.
     * @return String.
     */
	public String getEpisodeId(String pid,String epiId) {
		String desc = "";
		try {
			desc =dao.getEpisodeId(pid,epiId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	public String getEpisodeId1(String pid) {
		String desc = "";
		try {
			desc =dao.getEpisodeId1(pid);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}

	/** Govindaraju V
     * @param getting EpisodeId status open.
     * @return String.
     */
	
	public String getMovementNameFromMovementId(String movetype) {
		String desc = "";
		try {
			desc =dao.getDescFromId("movementTypeCode","movementTypeDesc","MasterMovementTypeTbl",movetype);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	/** Govindaraju V
     * @param getting EpisodeId status open.
     * @return String.
     */
	
	public String getUomNameFromUomId(String uomid) {
		String desc = "";
		try {
			desc =dao.getDescFromId("uomId","uomDesc","MasterUomLabTbl",uomid);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	/**
	 * author Govindaraju
	 * @return HashTable
	 */
	//based on Transfer posting and Goods  issue
	
	public Hashtable getMovementTypeListTrsGods(){
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMovementTypeListTrsGods();
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}

	/****  ------------------------------ Goods Receive Methods starting------------------------
	 */
	
	public Hashtable getMasterStokeTypeList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("stockTypeId","stockTypeDesc","MasterStockTypeTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht;
	}

	/****  ------------------------------ Goods Receive Methods Ending------------------------
	 */
	/**
	 * author Govindaraju V
	 * @param user
	 * @param transactionCode
	 * @return MasterMmfiIntegrationTbl object
	 */
	public MasterMmfiIntegrationTbl getTransactionDetailsMMFI(UserProfilesTbl user,String transactionCode, int id){
		MasterMmfiIntegrationTbl acc=new MasterMmfiIntegrationTbl();
		try{
			acc=dao.getTransactionDetailsMMFI(user,transactionCode,id);
		}catch(Exception e){
			 
			log.error(e);
		}
		return acc;
	}
	
	/**
	 * author Govindaraju
	 * @return HashTable for EquipmentTypeList
	 */
	
	public Hashtable getEquipTypeList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("equipmentTypeId","equipmentTypeDesc","MasterEquipmentTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	/** Govindaraju V
	 * @param materialid,vendorid,fromfq,fromrfq,torfq.
	 * @return String.
	 */
	
	 public String getPrice(String MaterialID, String VendorID,String fromrfq, String torfq){
		 
		    String price = "";
			try {
				price =dao.getPrice(MaterialID,VendorID,fromrfq,torfq);
			} catch (Exception e) {
				 
				log.error(e);
			}
			return price;
	    }
	 
	 /** Govindaraju V
	  * @param materialid,vendorid,fromfq,fromrfq,torfq.
	  * @return String.
	  */
	 
	 public String getDeliveryDate(String MaterialID, String VendorID,String fromrfq, String torfq ){
		 	
		 	String deliverydate="";
	    	try {
	    		deliverydate =dao.getDeliveryDate(MaterialID,VendorID,fromrfq,torfq);
			} catch (Exception e) {
				 
				log.error(e);
			}
	    	return deliverydate;
	    }
	 
	 /** Govindaraju V
	  * @param materialid,vendorid,fromfq,fromrfq,torfq.
	  * @return Object.
	  */
	 
	 public PricingComparisionVO getPriceandDeliveryDate(String MaterialID, String VendorID,String fromrfq, String torfq){
		 	
		 	PricingComparisionVO prvo = new PricingComparisionVO();
			try {
				prvo =dao.getPriceandDeliveryDate(MaterialID,VendorID,fromrfq,torfq);
			} catch (Exception e) {
				 
				log.error(e);
			}
	    	return prvo;
	 }
	 
	public int getSerGroupFromSerId(Integer materialId) {
		
		int  serviceMaterialGroupId = 0;
		try {
			serviceMaterialGroupId  = dao.getserviceMaterialgroupServiceId(materialId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return serviceMaterialGroupId;
	}
	public int getDeptIdFromMaterialID(Integer materialId) {
		
		int  deptId = 0;
		try {
			deptId  = dao.getDeptFromServiceId(materialId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return deptId;
	}
	public Long getPrintCountInLabResultMcTbl(String patientId, String serviceRenderedId, String orderId) {
		
		Long  printCount = 0l;
		try {
			printCount  = dao.getPrintCountInLabResultMcTbl(patientId, serviceRenderedId, orderId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return printCount;
	}
	public double getMinAmtFromSerId(Integer materialId,String patientId,String episodeId) {
		
		double  ammount = 0;
		try {
			ammount  = dao.getMinAmtFromSerId(materialId,patientId,episodeId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ammount;
	}
	public double getSerPriceFromSerId(Integer materialId,String patientId,String episodeId) {
		
		//String desc = "";
		double  ammount = 0;
		try {
			ammount  = dao.getSerPriceFromSerId(materialId,patientId,episodeId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ammount;
	}
	
	public String getAccountTypeFromGroup(Integer groupID){
		
		String str="";
		try{
			str	= dao.getAccountTypeFromGroup(groupID);
		}catch (Exception e) {
			 
			log.error(e);
		}	
		return str;
	}

	/**
	 * Author Govindaraju
     * @param getting id and desc of states using HashTable by passing loc id .
     * @return getting material id and desc in HashTable by using loc.
     */
	public Hashtable getMaterialListByLocation(Integer locid) {
		try {
			ht 					=	dao.getMaterialListByLocation(locid);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * Author Govindaraju
     * @param matTypeId .
     * @return matTypeIdDesc.
     */
	
	public String getMaterialTypeFromID(Integer materialId) {
		
		String desc = "";
		try {
			desc =dao.getDescFromId("serviceMaterialTypeId","serviceMaterialTypeDesc","MasterServiceMaterialTypeTbl",materialId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	/**
	 * Author Govindaraju
     * @param matServiceId .
     * @return matTypeId.
     */
	
	public String getMaterialTypeFromMatID(Integer materialId) {
		
		String desc = "";
		try {
			desc =dao.getDescFromId1("materialServiceId","masterServiceMaterialTypeTbl.serviceMaterialTypeId","MasterMaterialServiceHeaderTbl",materialId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getExaminationDescFromId(Integer examId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("examinationId","examinationDesc","MasterRosExaminationTbl",examId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getMasterPharmacyMedical(String Id) {
		String desc = "";
		try {
			desc =dao.getMasterPharmacyMedical(Id);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	} 
	public Integer getDietItemID(Integer mID,Integer sID ) {
		Integer desc = 0;
		try {
			desc =dao.getDietItemID(mID,sID );
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	public Integer getPayerPlanID(String patId) {
		Integer desc = null;
		try {
			desc =dao.getPayerPlanID("patientDetailsTbl.patientId","masterPayerPlanTbl.payerPlanId","EpisodePayerPlanTbl",patId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	
	public String getSerPriceMinPriceFromSerId(Integer materialId,String patientId,String episodeId) {
		
		String  ammount = "";
		try {
			ammount  = dao.getSerPriceMinPriceFromSerId(materialId,patientId,episodeId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ammount;
	}
	
	public String getClinicalIDFromPatID(String patientId) {
		String desc = "";
		try {
			desc =dao.getClinicalIDFromPatID(patientId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	public ArrayList<PatientGeneralExaminationTbl> getPatientGenExamCidPid(String patientId,String clinicalId) {
		ArrayList<PatientGeneralExaminationTbl>   list	=	null;
		try {
			list =dao.getPatientGenExamCidPid(patientId,clinicalId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return list;
	}
	
	// AGE/DOB Calculation Methods
	
	/**
	 * calculating Age from DOB
	 * @param dob
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String findAgeFromDOB(Date dob)  {
		int year[] = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
		int leapYear[] = { 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
		int age_day = 0;
		int age_mon = 0;
		int age_year = 0;
		String age = "";
		
		if(dob!=null)   {
			if (dob.after(new Date(System.currentTimeMillis()))) {
				
			}else{
				Calendar c = Calendar.getInstance();
				Date currDate = new java.sql.Date(c.getTimeInMillis());
				if(dob!=null){
					if (currDate.getDate() >= dob.getDate()) {
						if (currDate.getMonth() >= dob.getMonth()) {
							age_mon = ((currDate.getMonth() + 1) - (dob.getMonth() + 1));
							age_year = currDate.getYear() - dob.getYear();
						} else {
							age_mon =((currDate.getMonth() + 1 + 12) - (dob.getMonth() + 1));
							age_year = ((currDate.getYear() - 1) - dob.getYear());
						}
						age_day = currDate.getDate() - dob.getDate();
					} else {
						if (new GregorianCalendar().isLeapYear(currDate.getYear())) {
							age_day =	((currDate.getDate() + leapYear[currDate.getMonth()])- dob.getDate());
						} else {
							age_day =	((currDate.getDate() + year[currDate.getMonth()])- dob.getDate());
						}
						if (currDate.getMonth() > dob.getMonth()) {
							age_mon = (currDate.getMonth() - (dob.getMonth() + 1));
							age_year = currDate.getYear() - dob.getYear();
						} else {
							age_mon = ((currDate.getMonth() + 12) - (dob.getMonth() + 1));
							age_year = ((currDate.getYear() - 1) - dob.getYear());
						}
					}
				}
			}
			if(age_day==31 && age_mon==11){
				age_mon =0;
				age_day=0;
				age_year =age_year+1;
			}
			else if(age_day==31){
				age_day=0;
				age_mon =age_mon+1;
				
			}
			
			age = age_year+","+age_mon+","+age_day;
			
		}
		return age;
	}

	/**
	 * calculating DOB from Age
	 * @param age_yr
	 * @param age_mon
	 * @param age_day
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Date findDOBFromAge(int age_yr,int age_mon,int age_day )  {
		int year[] = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
		int leapYear[] = { 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
		
		int yr = 0;
		int mon = 0;
		int day = 0;
		
		Calendar c = Calendar.getInstance();
		Date curr_Date = new java.sql.Date(c.getTimeInMillis());
		int curr_day = curr_Date.getDate();
		int curr_mon = curr_Date.getMonth();
		int curr_yr = curr_Date.getYear();
		
		boolean leap = false;
		if(curr_yr % 4 == 0)
			leap = true;
		//	For day
		if(curr_day < age_day){
			if(leap)
				curr_day = curr_day + leapYear[curr_mon];  // curr_day = curr_day + leapYear[curr_mon - 1];
			else
				curr_day = curr_day + year[curr_mon];      // curr_day = curr_day + year[curr_mon - 1]; 
			
			day = curr_day - age_day;
			curr_mon--;
		}else {
			day = curr_day - age_day;
		}
		//	For Month
		 if(curr_mon < age_mon){
			 curr_mon =  curr_mon + 12;
			 mon = curr_mon - age_mon;
			 curr_yr = curr_yr - 1;
		 }else{
			 mon = curr_mon - age_mon;
		 }		 
//		 For Year
		 yr = curr_yr - age_yr;
		 Date dob = new Date(yr,mon,day);
		 
		 return dob;
	}

	/**
	 * getting Current Date
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String getCurrentDate() {
		java.util.Date d 		= 	new java.util.Date();
		java.sql.Date sqlDate 	= 	new java.sql.Date(d.getTime());
		return sqlDate.toString();
	}
	
	/**
	 * getting Current Time
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String getCurrentTime() {
		java.util.Date d 		=	new java.util.Date();
		int hours 				= 	d.getHours();
		int min 				= 	d.getMinutes();
		int sec 				= 	d.getSeconds();
		return hours + ":" + min + ":" + sec;
	}
	
	/**
	 * Converting Date From DB Format to Java Format and Vice Versa
	 * @param dt
	 * @param sourceFormat
	 * @param targetFormat
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String convertDateFormat1(String dt,String sourceFormat,String targetFormat) {
		String tDAte = "";
		try {
			if (sourceFormat.equalsIgnoreCase("dd-MM-yyyy")) {
				String tempStr[] = dt.trim().split("-");
				tDAte = tempStr[2] + "-" + tempStr[1] + "-" + tempStr[0];
			} else {
				if (sourceFormat.equalsIgnoreCase(getDateFormat())) {
					String tempStr[] = dt.split("-");
					tDAte = tempStr[0] + "-" + tempStr[1] + "-" + tempStr[2];
					
				}
			}
		} catch (Exception e) {
			 
			log.error(e);
		}
		return tDAte;
	}
	//For TimeStamp Format...
	public String convertDateFormat2(String dt,String sourceFormat,String targetFormat) {
		String tDAte = "";
		try {
			if (sourceFormat.equalsIgnoreCase("dd-MM-yyyy")) {
				
				String tempStr[] = dt.trim().split("-");
				tDAte = tempStr[2] + "-" + tempStr[1] + "-" + tempStr[0];
			} else {
				if (sourceFormat.equalsIgnoreCase(getDateFormat())) {
					String tempStr[] = dt.split("-");
					
					tDAte = tempStr[0] + "-" + tempStr[1] + "-" + tempStr[2];
					
				}
			}
		} catch (Exception e) {
			 
			log.error(e);
		}
		return tDAte;
	}
	
	/**
	 * Converting String to Date Format
	 * @param s
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Date convertStringToDateFormat(String s) {
		
		Date convertedDate=null;
		try{
			
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			if(s.length()>=8){
				
				convertedDate = dateFormat.parse(s);
			}else{
				
			}
		    
		}catch(Exception e){
			log.error(e);
		}
		return convertedDate;
	}
	
	/**
	 * Converting String to Date Format
	 * @param s
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Date convertStringToDateAndTimeFormat(String s) {
		Date convertedDate=null;
		try{
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		    convertedDate = dateFormat.parse(s);
		}catch(Exception e){
			 
			log.error(e);
		}
		return convertedDate;
	}
	
	 /**
	  * Converting Date tO Age
	 * @param dobDate
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public String convertDatetoAge(String dobDate) {
		
		int year[] = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
		int age_day = 0;
		int age_mon = 0;
		int age_year = 0;
		String age = "";
		
		SimpleDateFormat df = 	new SimpleDateFormat(getDateFormat());
		String convertedDate	=	convertDateFormat2(dobDate,getDateFormat(),"dd/MM/yyyy");
		Date dob;
		try {
			dob 			= 	df.parse(convertedDate);
			if(dob!=null)   {
				if (dob.after(new Date(System.currentTimeMillis()))) {
					
				} else {
					Calendar c = Calendar.getInstance();
					Date currDate = new java.sql.Date(c.getTimeInMillis());
					
					if(dob!=null){
						if (currDate.getDate() >= dob.getDate()) {
							if (currDate.getMonth() >= dob.getMonth()) {
								age_mon = ((currDate.getMonth() + 1) - (dob.getMonth() + 1));
								age_year = currDate.getYear() - dob.getYear();
							} else {
								age_mon =((currDate.getMonth() + 1 + 12) - (dob.getMonth() + 1));
								age_year = ((currDate.getYear() - 1) - dob.getYear());
							}
							age_day = currDate.getDate() - dob.getDate();
						} else {
							if (new GregorianCalendar().isLeapYear(currDate.getYear())) {
								age_day =	((currDate.getDate() + year[currDate.getMonth()])- dob.getDate());
							} else {
								age_day =	((currDate.getDate() + year[currDate.getMonth()])- dob.getDate());
							}
							if (currDate.getMonth() > dob.getMonth()) {
								age_mon = (currDate.getMonth() - (dob.getMonth() + 1));
								age_year = currDate.getYear() - dob.getYear();
							} else {
								age_mon = ((currDate.getMonth() + 12) - (dob.getMonth() + 1));
								age_year = ((currDate.getYear() - 1) - dob.getYear());
							}
						}
					}
				}
				if(age_day==31 && age_mon==11){
					age_mon =0;
					age_day=0;
					age_year =age_year+1;
				}
				else if(age_day==31){
					age_day=0;
					age_mon =age_mon+1;
					
				}
				if(age_year != 0) {
					if(age_year == 1) {
						age		=	age_year+ " Yr  "; 
					} else {
						age	=	age_year+" Yrs ";
					} 
				} if(age_mon != 0) {
					if(age_mon == 1) {
						age		=	age+age_mon+ " Month "; 
					} else {
						age	=	age+age_mon+" Months ";
					}
				} if(age_day != 0) {
					if(age_day == 1) {
						age		=	age+age_day+" Day ";
					} else {
						age	=	age+age_day+" Days ";
					}
				}if(age_day==0){
					age	=	age+age_day+" Days ";
				}
				
			}
		} catch (Exception e) {
			 
			log.error(e);
		}
		return age;
	}
	//For TimeStamp format..
	public String convertDatetoAge2(String dobDate) {
		
		int year[] = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 30 };
		int leapYear[] = { 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 30 };
		int age_day = 0;
		int age_mon = 0;
		int age_year = 0;
		String age = "";
		SimpleDateFormat df = 	new SimpleDateFormat(getDateFormat());
		String convertedDate	=	convertDateFormat2(dobDate,getDateFormat(),"dd/MM/yyyy HH:mm a");
		Date dob;
		try {
			dob 			= 	df.parse(convertedDate);
			if(dob!=null)   {
				if (dob.after(new Date(System.currentTimeMillis()))) {
					
				} else {
					Calendar c = Calendar.getInstance();
					Date currDate = new java.sql.Date(c.getTimeInMillis());
					if(dob!=null){
						if (currDate.getDate() >= dob.getDate()) {
							if (currDate.getMonth() >= dob.getMonth()) {
								age_mon = ((currDate.getMonth() + 1) - (dob.getMonth() + 1));
								age_year = currDate.getYear() - dob.getYear();
							} else {
								age_mon =((currDate.getMonth() + 1 + 12) - (dob.getMonth() + 1));
								age_year = ((currDate.getYear() - 1) - dob.getYear());
							}
							age_day = currDate.getDate() - dob.getDate();
						} else {
							if (new GregorianCalendar().isLeapYear(currDate.getYear())) {
								age_day =	((currDate.getDate() + leapYear[currDate.getMonth()])- dob.getDate());
							} else {
								age_day =	((currDate.getDate() + year[currDate.getMonth()])- dob.getDate());
							}
							if (currDate.getMonth() > dob.getMonth()) {
								age_mon = (currDate.getMonth() - (dob.getMonth() + 1));
								age_year = currDate.getYear() - dob.getYear();
							} else {
								age_mon = ((currDate.getMonth() + 12) - (dob.getMonth() + 1));
								age_year = ((currDate.getYear() - 1) - dob.getYear());
							}
						}
					}
				}
				if(age_year != 0) {
					if(age_year == 1) {
						age		=	age_year+ " Yr  "; 
					} else {
						age	=	age_year+" Yrs ";
					} 
				} if(age_mon != 0) {
					if(age_mon == 1) {
						age		=	age+age_mon+ " Mon "; 
					} else {
						age	=	age+age_mon+" Mons ";
					}
				} if(age_day != 0) {
					if(age_day == 1) {
						age		=	age+age_day+" Day ";
					} else {
						age	=	age+age_day+" Days ";
					}
				}
				
			}
		} catch (Exception e) {
			 
			log.error(e);
		}
		return age;
	}
	 /**
	  * Converting Date tO Age
	 * @param dobDate
	 * @return
	 * author Govindaraju V
	 */
	public String convertDatetoAgeWithSingleLetter(String dobDate) {
		
		int year[] = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 30 };
		int leapYear[] = { 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 30 };
		int age_day = 0;
		int age_mon = 0;
		int age_year = 0;
		String age = "";
		SimpleDateFormat df = 	new SimpleDateFormat(getDateFormat());
		String convertedDate	=	convertDateFormat1(dobDate,getDateFormat(),"dd/MM/yyyy");
		Date dob;
		try {
			dob 			= 	df.parse(convertedDate);
			if(dob!=null)   {
				if (dob.after(new Date(System.currentTimeMillis()))) {
					
				} else {
					Calendar c = Calendar.getInstance();
					Date currDate = new java.sql.Date(c.getTimeInMillis());
					if(dob!=null){
						if (currDate.getDate() >= dob.getDate()) {
							if (currDate.getMonth() >= dob.getMonth()) {
								age_mon = ((currDate.getMonth() + 1) - (dob.getMonth() + 1));
								age_year = currDate.getYear() - dob.getYear();
							} else {
								age_mon =((currDate.getMonth() + 1 + 12) - (dob.getMonth() + 1));
								age_year = ((currDate.getYear() - 1) - dob.getYear());
							}
							age_day = currDate.getDate() - dob.getDate();
						} else {
							if (new GregorianCalendar().isLeapYear(currDate.getYear())) {
								age_day =	((currDate.getDate() + leapYear[currDate.getMonth()])- dob.getDate());
							} else {
								age_day =	((currDate.getDate() + year[currDate.getMonth()])- dob.getDate());
							}
							if (currDate.getMonth() > dob.getMonth()) {
								age_mon = (currDate.getMonth() - (dob.getMonth() + 1));
								age_year = currDate.getYear() - dob.getYear();
							} else {
								age_mon = ((currDate.getMonth() + 12) - (dob.getMonth() + 1));
								age_year = ((currDate.getYear() - 1) - dob.getYear());
							}
						}
					}
				}
				if(age_year != 0) {
					if(age_year == 1) {
						age		=	age_year+ "Y "; 
					} else {
						age	=	age_year+"Y ";
					} 
				} if(age_mon != 0) {
					if(age_mon == 1) {
						age		=	age+age_mon+ "M "; 
					} else {
						age	=	age+age_mon+"M ";
					}
				} if(age_day != 0) {
					if(age_day == 1) {
						age		=	age+age_day+"D ";
					} else {
						age	=	age+age_day+"D ";
					}
				}
				
			}
		} catch (Exception e) {
			 
			log.error(e);
		}
		return age;
	}
	
	/**
	 * Converting Date to age in months
	 * @param birthDate
	 * @return calculated age in months
	 * author Priyanka
	 */	
	 public String calculateAgeInMonths(Date birthDate,Date generatedDate)
	   {
	      int years = 0;
	      int months = 0;
	      int days = 0;
	      Calendar birthDay = Calendar.getInstance();
	      birthDay.setTimeInMillis(birthDate.getTime());
	      
	      Calendar generatedDay = Calendar.getInstance();
	      generatedDay.setTimeInMillis(generatedDate.getTime());
	      
	      years = generatedDay.get(Calendar.YEAR) - birthDay.get(Calendar.YEAR);
	      int currMonth = generatedDay.get(Calendar.MONTH) + 1;
	      int birthMonth = birthDay.get(Calendar.MONTH) + 1;
	      
	      months = birthMonth - currMonth;
	      if (months < 0)
	      {
	         years--;
	         months = 12 - birthMonth + currMonth;
	         if (generatedDay.get(Calendar.DATE) < birthDay.get(Calendar.DATE))
	            months--;
	      } else if (months == 0 && generatedDay.get(Calendar.DATE) < birthDay.get(Calendar.DATE))
	      {
	         years--;
	         months = 11;
	      }
	      //Calculate the days
	      if (generatedDay.get(Calendar.DATE) > birthDay.get(Calendar.DATE))
	         days = generatedDay.get(Calendar.DATE) - birthDay.get(Calendar.DATE);
	      else if (generatedDay.get(Calendar.DATE) < birthDay.get(Calendar.DATE))
	      {
	         int today = generatedDay.get(Calendar.DAY_OF_MONTH);
	         generatedDay.add(Calendar.MONTH, -1);
	         days = generatedDay.getActualMaximum(Calendar.DAY_OF_MONTH) - birthDay.get(Calendar.DAY_OF_MONTH) + today;
	      } else
	      {
	         days = 0;
	         if (months == 12)
	         {
	            years++;
	            months = 0;
	         }
	      }
	      
	      
	      return years+"."+months;
	   }
	public String convertDatetoAgeForClosedEncounters(String dobDate,Date episodeGenDate) {
		
		int year[] = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 30 };
		int leapYear[] = { 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 30 };
		int age_day = 0;
		int age_mon = 0;
		int age_year = 0;
		String age = "";
		SimpleDateFormat df = 	new SimpleDateFormat(getDateFormat());
		String convertedDate	=	convertDateFormat1(dobDate,getDateFormat(),"dd/MM/yyyy");
		Date dob;
		try {
			dob 			= 	df.parse(convertedDate);
			if(dob!=null)   {
				if (dob.after(new Date(System.currentTimeMillis()))) {
					
				} else {
					//Calendar c = Calendar.getInstance();
					//Date currDate = new java.sql.Date(episodeGenDate);
					if(dob!=null && episodeGenDate!=null){
						if (episodeGenDate.getDate() >= dob.getDate()) {
							if (episodeGenDate.getMonth() >= dob.getMonth()) {
								age_mon = ((episodeGenDate.getMonth() + 1) - (dob.getMonth() + 1));
								age_year = episodeGenDate.getYear() - dob.getYear();
							} else {
								age_mon =((episodeGenDate.getMonth() + 1 + 12) - (dob.getMonth() + 1));
								age_year = ((episodeGenDate.getYear() - 1) - dob.getYear());
							}
							age_day = episodeGenDate.getDate() - dob.getDate();
						} else {
							if (new GregorianCalendar().isLeapYear(episodeGenDate.getYear())) {
								age_day =	((episodeGenDate.getDate() + leapYear[episodeGenDate.getMonth()])- dob.getDate());
							} else {
								age_day =	((episodeGenDate.getDate() + year[episodeGenDate.getMonth()])- dob.getDate());
							}
							if (episodeGenDate.getMonth() > dob.getMonth()) {
								age_mon = (episodeGenDate.getMonth() - (dob.getMonth() + 1));
								age_year = episodeGenDate.getYear() - dob.getYear();
							} else {
								age_mon = ((episodeGenDate.getMonth() + 12) - (dob.getMonth() + 1));
								age_year = ((episodeGenDate.getYear() - 1) - dob.getYear());
							}
						}
					}
				}
				if(age_year != 0) {
					if(age_year == 1) {
						age		=	age_year+ " Yr  "; 
					} else {
						age	=	age_year+" Yrs ";
					} 
				} if(age_mon != 0) {
					if(age_mon == 1) {
						age		=	age+age_mon+ " Mon "; 
					} else {
						age	=	age+age_mon+" Mons ";
					}
				} if(age_day != 0) {
					if(age_day == 1) {
						age		=	age+age_day+" Day ";
					} else {
						age	=	age+age_day+" Days ";
					}
				}
				
			}
		} catch (Exception e) {
			 
			log.error(e);
		}
		return age;
	}
	public String getTransactionValues(String roleid,String loc,String serviceEntity) {
		String desc = "";
		try {
			desc =dao.getTransactionValues(roleid,loc,serviceEntity);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	/**
     * @return getting empType id and desc in HashTable .
     * @ Author Govindaraju V
     */
	public Hashtable getEmpTypeList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("empTypeId","empDesc","MasterEmpTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
     * @return getting empType id and desc in HashTable For Consultaion Roster.
     * @ Author Akshat
     */
	public Hashtable getEmpTypeListWithoutOT(int deptId){
		
		Hashtable ht			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNamesForDistinct("masterEmpTypeTbl.empTypeId","masterEmpTypeTbl.empDesc","EmpDetailsTbl","masterDepartmentTblByDeptId.deptId",deptId,"",0);
		}catch(Exception e){
			log.error(e);
		}
		return ht;
	}
	/**
     * @return getting empType id and desc in HashTable for OT Roster.
     * @ Author Akshat
     */
	public Hashtable getEmpTypeListWithOT(int deptId){
		
		Hashtable ht			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNamesForDistinct("masterEmpTypeTbl.empTypeId","masterEmpTypeTbl.empDesc","EmpDetailsTbl","masterDepartmentTblByDeptId.deptId",deptId,"masterEmpTypeTbl.isOt",1);
		}catch(Exception e){
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @return getting reason for blocking in rostering Leave in HashTable .
     * @ Author Akshat
     */
	public Hashtable getReasonForBlockingRosterList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("rsnCancelSchDocId","rsnCancelSchDocDesc","RsnCancelSchDocTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
     * @return getting reason for booking in scheduling in HashTable .
     * @ Author Akshat
     */
	public Hashtable getReasonForBookingSlotsList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("reasonAppointmentBookingId","raBookingDesc","ReasonAppointmentBookingTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
     * @return getting reason for resheduling in sheduling in HashTable .
     * @ Author Akshat
     */
	public Hashtable getReasonForReschedulingSlotList(){
		Integer emptyIntegerValue	=	0;
		String emptyStringValue		=	"";
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNames("rsnReschAppointId","rsnReschAppointDesc","RsnReschAppointTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
	 * @author anil.kumar
	 * @param id
	 * @return list
	 */
	public ArrayList getChangeHistory(String id,String tableName){
		ArrayList list				=	new ArrayList();
		try{
			list					=	dao.getChangeHistory(id,tableName);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
	/**
	 * getting current Running Number Based on Prefix
	 * @param prefix
	 * @param year
	 * @param serviceEntity
	 * @return
	 */
	public String getCurrentRunningNumber(String prefix, int year, int serviceEntity){
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumber(prefix, year, serviceEntity);
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	/**
	 * updating current Running Number Based on Prefix
	 * @param prefix
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return
	 */
	public boolean updateCurrentRunningNumber(String prefix, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumber(prefix, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	/**
	 * getting PayerPlan for Patient
	 * @param deptId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getPayerPlanForPatient(String patId,String epiId) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht				=	dao.getEpisodePayerPlanTableIdsAndNames(patId,epiId);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht;
	}
	/**
	 * getting Current PayerPlan for Patient
	 * @param deptId
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public Hashtable getCurrentPayerPlanForPatient(String patId,String epiId) {
		
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNamesByStringAndStringCriteria("msCustomerSpTbl.customerSpCode","msCustomerSpTbl.name1","EpisodeServiceRenderedTbl","patientDetailsTbl.patientId",patId,"episodeDetailsTbl.episodeId",epiId);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting Services to order in clincial record
	 * @return
	 * author Phanikumar Pullabhatla
	 */
	public ArrayList searchClinicalServices(){
		ArrayList list				=	new ArrayList();
		try{
			list					=	dao.searchClinicalServices();
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
    */
	public Hashtable getDeliveryMethods() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("deliveryMethodId","deliveryMethodDesc","MasterDeliveryMethodTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
    */
	public Hashtable getEpisotomy() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("episiotomyTypeId","episiotomyTypeDesc","MasterEpisiotomyTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
    */
	public Hashtable getDegreeofTear() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("degreeTearId","degreeTearDesc","MasterDegreeTearTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}

	/**
	 * Checking drug is favorite for Doctor or Not
	 * @param userId
	 * @param drugId
	 * @return
	 */
	public boolean checkDrugFavourite(Integer userId,String drugId) {
		ArrayList list		 		= 	new ArrayList();
		Session	 session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean flag 				=	false;
		try {
			session.beginTransaction();
			String hqlQuery 		= 	" from FavouriteDrugsTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+drugId+"' and msMatServiceHeaderSpTbl.deleteFlag='0' and userProfilesTbl.userId="+userId+"" ;
			list 					=    (ArrayList)session.createQuery(hqlQuery).list();
			if(list.size() > 0){
				flag				=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag; 
	}
	
	public boolean checkServiceFavourite(Integer userId,String serviceId) {
		ArrayList list		 		= 	new ArrayList();
		Session	 session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean flag 				=	false;
		try {
			session.beginTransaction();
			String hqlQuery 		= 	" from FavouriteServicesTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and msMatServiceHeaderSpTbl.deleteFlag='0' and userProfilesTbl.userId="+userId+"" ;
			list 					=    (ArrayList)session.createQuery(hqlQuery).list();
			if(list.size() > 0){
				flag				=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag; 
	}
	
	/**
	 * Checking drug is favorite for Doctor or Not
	 * @param userId
	 * @param drugId
	 * @return
	 */
	public boolean checkFavDrug(Integer userId,String drugId) {
		ArrayList list		 		= 	new ArrayList();
		Session	 session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean flag 				=	false;
		try {
			session.beginTransaction();
			String hqlQuery 		= 	" from FavouriteDrugsTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+drugId+"' and msMatServiceHeaderSpTbl.deleteFlag='0' and userProfilesTbl.userId="+userId+"" ;
			list 					=    (ArrayList)session.createQuery(hqlQuery).list();
			if(list.size() > 0){
				flag				=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag; 
	}
	
	
	public boolean checkFavService(Integer userId,String serviceId) {
		ArrayList list		 		= 	new ArrayList();
		Session	 session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean flag 				=	false;
		try {
			session.beginTransaction();
			String hqlQuery 		= 	" from FavouriteServicesTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+serviceId+"' and msMatServiceHeaderSpTbl.deleteFlag='0' and userProfilesTbl.userId="+userId+"" ;
			list 					=    (ArrayList)session.createQuery(hqlQuery).list();
			if(list.size() > 0){
				flag				=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag; 
	}
	/**
	 * Checking Icd is favorite for Doctor or Not
	 * @param userId
	 * @param drugId
	 * @return
	 */
	public boolean checkFavICDCode(Integer userId,Integer icdID) {
		ArrayList list		 		= 	new ArrayList();
		Session	 session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean flag 				=	false;
		try {
			session.beginTransaction();
			String hqlQuery 		= 	" from IcdFavoritesTbl where masterIcdCodesDllTbl.icdCodeId="+icdID+" and userProfilesTbl.userId="+userId+"" ;
			list 					=    (ArrayList)session.createQuery(hqlQuery).list();
			if(list.size() > 0){
				flag				=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag; 
	}	
	
	/**
	 * Deleting drug as favourite
	 * @param userId
	 * @param drugId
	 * @return
	 */
	public boolean deleteFromFavICDCode(IcdFavoritesTbl fd) {
		Session	 session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean flag 				=	false;
		try {
			session.beginTransaction();
			String hqlQuery 		= 	"delete from IcdFavoritesTbl where masterIcdCodesDllTbl.icdCodeId="+fd.getMasterIcdCodesDllTbl().getIcdCodeId()+" and userProfilesTbl.userId="+fd.getUserProfilesTbl().getUserId()+"" ;
			Query qry 				= 	session.createQuery(hqlQuery);
			int i 					=	qry.executeUpdate();
			if(i > 0){
				flag				=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag; 
	}	
	////Addad by spandana for external referral screen to delete data
	public boolean deleteExternalReferral(String externalReferralId) {
		Session	 session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean flag 				=	false;
		try {
			session.beginTransaction();
			String hqlQuery 		= 	"delete from ExternalReferralHeaderTbl where externalReferralId="+externalReferralId+"" ;
			Query qry 				= 	session.createQuery(hqlQuery);
			int i 					=	qry.executeUpdate();
			if(i > 0){
				flag				=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag; 
	}
	
	/**
	 * Checking drug is favorite for Doctor or Not
	 * @param userId
	 * @param drugId
	 * @return
	 */
	public boolean deleteFromFavDrugs(FavouriteDrugsTbl fd) {
		Session	 session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean flag 				=	false;
		try {
			session.beginTransaction();
			String hqlQuery 		= 	"delete from FavouriteDrugsTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+fd.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and userProfilesTbl.userId="+fd.getUserProfilesTbl().getUserId()+"" ;
			Query qry 				= 	session.createQuery(hqlQuery);
			int i 					=	qry.executeUpdate();
			if(i > 0){
				flag				=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag; 
	}
	
	
	public boolean deleteFromFavServices(FavouriteServicesTbl fd) {
		Session	 session  			=	HibernateUtil.getSessionFactory().openSession();
		boolean flag 				=	false;
		try {
			session.beginTransaction();
			String hqlQuery 		= 	"delete from FavouriteServicesTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+fd.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and userProfilesTbl.userId="+fd.getUserProfilesTbl().getUserId()+"" ;
			Query qry 				= 	session.createQuery(hqlQuery);
			int i 					=	qry.executeUpdate();
			if(i > 0){
				flag				=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return flag; 
	}
	
	public Hashtable getPlaceOfDeath() {
		Hashtable ht = null;
		try {
			ht =	dao.getMasterTableIdsAndNames( "deathPlaceId", "deathPlaceDesc", "MasterDeathPlaceTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getNotifiedDetails() {
		Hashtable ht = null;
		try {
			ht =	dao.getMasterTableIdsAndNames( "notifiedId", "notifiedBy", "MasterNotifiedTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
    */
	public Hashtable getBabyPresentationList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("babyPresentationId","babyPresentationDesc","MasterBabyPresentationTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
    */
	public Hashtable getBabyPositionList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("babyPositionId","babyPositionDesc","MasterBabyPositionTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	public ArrayList getBirthRegistrationDetails(String plurality,String patientId,String episodeId){
		ArrayList list	=	null;
		try{
			list	=	dao.getBirthRegDetails(plurality,patientId,episodeId);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
	/**
	 * @return String
	 */
	public String getDateFormat(){
		String dateFormat = "";
		try {     
			dateFormat	=	dao.getDateFormat();  
		} catch (Exception e) {    
			log.error(e);
		}
		return dateFormat;
	}
	
	/**
	 * @author Priyanka
	 * @purpose For getting Hospital Name from Mail Properties File.
	 * @return String
	 */
	public String getHospitals(){
		String hospitalName = "";
		try {     
			hospitalName	=	dao.getHospitalName();  
		} catch (Exception e) {    
			log.error(e);
		}
		return hospitalName;
	}
	
	/**
	 * @author Priyanka
	 * @purpose For getting Hospital Full Name from Mail Properties File.
	 * @return String
	 */
	public String getHospitalFullName(){
		String hospitalName = "";
		try {     
			hospitalName	=	dao.getHospitalFullName();  
		} catch (Exception e) {    
			log.error(e);
		}
		return hospitalName;
	}
	
	public String getHospitalFooter(){
		String hospitalName = "";
		try {     
			hospitalName	=	dao.getHospitalFooter();  
		} catch (Exception e) {    
			log.error(e);
		}
		return hospitalName;
	}
	//pharmacy GLAccounts Properties
	public String getPharmacyGLAccount(){
		String pharmacyGlAccount = "";
		try {     
			pharmacyGlAccount	=	dao.getPharmacyGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return pharmacyGlAccount;
	}
	
	public String getOpPharmacyGLAccount(){
		String opPharmacyGlAccount = "";
		try {     
			opPharmacyGlAccount	=	dao.getOpPharmacyGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return opPharmacyGlAccount;
	}
	
	public String getPharmacyDiscGLAccount(){
		String pharmacyDiscGlAccount = "";
		try {     
			pharmacyDiscGlAccount	=	dao.getPharmacyDiscGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return pharmacyDiscGlAccount;
	}
	
	public String getPharmacyVATGLAccount(){
		String pharmacyVATGlAccount = "";
		try {     
			pharmacyVATGlAccount	=	dao.getPharmacyVATGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return pharmacyVATGlAccount;
	}
	//end pharmacy GLAccounts Properties
	
	
	public String getIpdCashGlAccount(){
		String opdGlAccount = "";
		try {     
			opdGlAccount	=	dao.getIpdCashGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return opdGlAccount;
	}
	
	public String getIpdCreditGlAccount(){
		String opdGlAccount = "";
		try {     
			opdGlAccount	=	dao.getIpdCreditGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return opdGlAccount;
	}
	
	public String getIpdAdvancePaymentGlAccount(){
		String opdGlAccount = "";
		try {     
			opdGlAccount	=	dao.getIpdAdvancePaymentGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return opdGlAccount;
	}
	
	public String getIpdAdvanceRefundGlAccount(){
		String opdGlAccount = "";
		try {     
			opdGlAccount	=	dao.getIpdAdvanceRefundGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return opdGlAccount;
	}
	
	public String getIpdDiscountGlAccount(){
		String opdGlAccount = "";
		try {     
			opdGlAccount	=	dao.getIpdDiscountGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return opdGlAccount;
	}
	
	public String getLuxuryGlAccount(){
		String luxuryGlAccount = "";
		try {     
			luxuryGlAccount	=	dao.getLuxuryGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return luxuryGlAccount;
	}
	
	public String getDmoChargesGlAccount(){
		String luxuryGlAccount = "";
		try {     
			luxuryGlAccount	=	dao.getDmoChargesGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return luxuryGlAccount;
	}
	
	public String getAdmissionChargesGlAccount(){
		String luxuryGlAccount = "";
		try {     
			luxuryGlAccount	=	dao.getAdmissionChargesGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return luxuryGlAccount;
	}
	
	public String getEmrChargesGlAccount(){
		String luxuryGlAccount = "";
		try {     
			luxuryGlAccount	=	dao.getEmrChargesGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return luxuryGlAccount;
	}
	
	public String getIpdPharmacyGlAccount(){
		String luxuryGlAccount = "";
		try {     
			luxuryGlAccount	=	dao.getIpdPharmacyGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return luxuryGlAccount;
	}
	
	public String getOpCashGlAccount(){
		String luxuryGlAccount = "";
		try {     
			luxuryGlAccount	=	dao.getOpCashGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return luxuryGlAccount;
	}
	
	public String getOpCreditGlAccount(){
		String luxuryGlAccount = "";
		try {     
			luxuryGlAccount	=	dao.getOpCreditGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return luxuryGlAccount;
	}
	
	public String getVatGlAccount(){
		String luxuryGlAccount = "";
		try {     
			luxuryGlAccount	=	dao.getVatGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return luxuryGlAccount;
	}
	
	public String getOpDiscountGlAccount(){
		String luxuryGlAccount = "";
		try {     
			luxuryGlAccount	=	dao.getOpDiscountGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return luxuryGlAccount;
	}
	
	public String getTdsGlAccount(){
		String luxuryGlAccount = "";
		try {     
			luxuryGlAccount	=	dao.getTdsGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return luxuryGlAccount;
	}
	
	public String getDudGlAccount(){
		String luxuryGlAccount = "";
		try {     
			luxuryGlAccount	=	dao.getDudGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return luxuryGlAccount;
	}
	
	public String getCorporateDisGlAccount(){
		String luxuryGlAccount = "";
		try {     
			luxuryGlAccount	=	dao.getCorporateDisGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return luxuryGlAccount;
	}
	
	public String getDisAllowanceGlAccount(){
		String luxuryGlAccount = "";
		try {     
			luxuryGlAccount	=	dao.getDisAllowanceGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return luxuryGlAccount;
	}

	public String getProfitCenter(){
		String profitCenter = "";
		try {     
			profitCenter	=	dao.getProfitCenter();  
		} catch (Exception e) {    
			log.error(e);
		}
		return profitCenter;
	}
	
	public String getNetBankOrChequeGlAccount(){
		String chequeGlAccount = "";
		try {     
			chequeGlAccount	=	dao.getNetBankOrChequeGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return chequeGlAccount;
	}
	
	public String getNeftGlAccount(){
		String neftGlAccount = "";
		try {     
			neftGlAccount	=	dao.getNeftGlAccount();  
		} catch (Exception e) {    
			log.error(e);
		}
		return neftGlAccount;
	}
	
	public String getCostCenter(){
		String costCenter = "";
		try {     
			costCenter	=	dao.getCostCenter();  
		} catch (Exception e) {    
			log.error(e);
		}
		return costCenter;
	}

	/**
	 * @return today server date.
	 */
	public String getCurrentServerDate(){
		String today="";
		try{
			today=dao.getCurrentServerDate();	
		}catch(Exception e){
			 
			log.equals(e);
		}
		return today;
	}
	
	/**
	 * @return today server date.
	 */
	public String getCurrentServerTime(){
		String today="";
		try{
			today=dao.getCurrentServerTime();	
		}catch(Exception e){
			 
			log.equals(e);
		}
		return today;
	}
	
	/**
	 * @return String
	 */
	public String getTimeFunction(){
		String dateTime = "";
		try {     
			dateTime	=	dao.getTimeFunction();  
		} catch (Exception e) {    
			log.error(e);
		}
		return dateTime;
	}
	/**
	 * @return String
	 */
	public String getTimeFormat(){
		String dateTimeFor = "";
		try {     
			dateTimeFor	=	dao.getTimeFormat();  
		} catch (Exception e) {    
			log.error(e);
		}
		return dateTimeFor;
	}
	/**
	 * @return String
	 */
	public String getDateFunction(){
		String dateFun = "";
		try {     
			dateFun	=	dao.getDateFunction();  
		} catch (Exception e) {    
			log.error(e);
		}
		return dateFun;
	}
	
	/**
	 * @return String
	 */
	public String getNumberFunction(){
		String dateTime = "";
		try {     
			dateTime	=	dao.getNumberFunction();  
		} catch (Exception e) {    
			log.error(e);
		}
		return dateTime;
	}
	
	/**
	 * @return String
	 */
	public String getHourFormat(){
		String dateTime = "";
		try {     
			dateTime	=	dao.getHourFormat();  
		} catch (Exception e) {    
			log.error(e);
		}
		return dateTime;
	}
	
	/**
	 * getting scheme in Hashtable
	 * @param schemeId
	 * @return
	 */
	public Hashtable getSchemeList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("schemeId","schemeDesc","MasterSchemeTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * getting ApplicabilityList in Hashtable
	 * @param ApplicabilityId
	 * @return
	 */
	public Hashtable getApplicabilityList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("applicabilityId","applicabilityDesc","MasterApplicabilityTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
	 * getting CardList in Hashtable
	 * @param CardList
	 * @return
	 */
	public Hashtable getCardList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("cardId","cardDesc","MasterCardTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * @return id card list
	 */
	public Hashtable getIdCardList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("idCardId","idCardDesc","MasterIdCardTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
	 * getting RateType in Hashtable
	 * @param RateType
	 * @return
	 */
	public Hashtable getRateTypeList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("rateTypeId","rateTypeDesc","MasterRateTypeTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getRateTypeListForEncBedBook() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameForBedBook("rateTypeId","rateTypeDesc","MasterRateTypeTbl","episodeType","ipd#dac#emg");
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getRateTypeListForIpd() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNamesForIpd("rateTypeId","rateTypeDesc","MasterRateTypeTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * getting referralSourceID and desc in Hashtable
     * @return 
     * author Govindaraju V
     */
	public Hashtable getReferralSourceList(){
		
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("referralSourceId","referralSourceDesc","MasterReferralSourceTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	//Added Aswini
	public List<UserProfilesTbl> getStoreUserList(){
		
		List<UserProfilesTbl> list 	= 	new ArrayList<UserProfilesTbl>();
		try {
			//list 			=	dao.getStoreUserTableIdsAndDesc("userId","UserProfilesTbl","UserProfilesTbl");
			list 			=	dao.getStoreUserTableIdsAndDesc("userId","UserProfilesTbl","UserProfilesTbl","status","Active");

			
		} catch (Exception e) {
			 
			log.error(e);
		}
		return list;
	}
	public Hashtable getMasterStoreList(){
		
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterStoreTableIdsAndDesc("storeId","storeDesc","MasterStoreTbl");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	public Hashtable getReferralSourceDoctorList(){
		
		Hashtable ht 	= 	new Hashtable();
		try {
			ht = dao.getDoctorsIdsAndFullName("referralSource");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	public String getDescFromId(String id,String columnDesc,String tableName,Integer criteriaId) {		
		String desc         				=   "";
		try {
				desc=dao.getDescFromId(id, columnDesc, tableName, criteriaId);
		}catch (Exception e) {	
			 
			log.error(e);
	    }		
		return desc;
	}
	
	public Integer getIdFromDescForInt(String id,String columnDesc,String tableName,Integer criteriaId) {		
		Integer desc         				=   null;
		try {
				desc=dao.getIdFromDescForInt(id, columnDesc, tableName, criteriaId);
		}catch (Exception e) {	
			 
			log.error(e);
	    }		
		return desc;
	}
	
	/**
	 * getting foodGroupID and desc in Hashtable
     * @return 
     * author Akshat Agrawal
     */
	public Hashtable getFoodGroup(){
		
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNamesD("dietGrpId","dietGrpDesc","MasterDietGrpTbl","",0,"",0);  //create a new method of name getMasterTableIdsAndNamesD by sohaib
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting foodGroupID and desc in Hashtable
     * @return 
     * author 
     */
	public Hashtable getMasterDietItemsTbl(){
		
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTable("itemDietId","itemDesc","MasterItemDietTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * checking that day boocked or blocked slots for OT Request Form
     * @return 
     * author Akshat Agrawal
     */
	public boolean checkPreviousOTBlockedSlots(int activityArea,String date,String frmTime, String toTime,String patId){
		
		boolean flag	=	false;
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		try {
			Date reqDate	=	sdf.parse(date);
			flag 			=	dao.getPreviousOTSlots(activityArea,reqDate,frmTime,toTime,patId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return flag;
	}
	
	/**
	 * getting store code and desc in Hashtable
     * @return 
     * author Akshat Agrawal
     */
	public Hashtable getStoreFromSAP(){
		
		//JCOUtility jcoUtil	=	JCOUtility.getInstance();
		Hashtable ht 		= 	new Hashtable();
		try {
			//ht 				=	jcoUtil.getStores();
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting store code and desc in Hashtable
     * @return 
     * author Akshat Agrawal
     */
	public Hashtable getIndentIssuingStoreFromSAP(){
		
		//JCOUtility jcoUtil	=	JCOUtility.getInstance();
		Hashtable ht 		= 	new Hashtable();
		try {
			//ht 				=	jcoUtil.getIndentIssuingStore();
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	
	public ArrayList getMaterialsForIndent() {
		ArrayList list				=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery(" from  MsMatServiceHeaderSpTbl e where (e.msMaterialTypeSpTbl.materialTypeSpId='ZCON' or e.msMaterialTypeSpTbl.materialTypeSpId='ZPHA') and e.deleteFlag='0' ").list();
		        session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	
	public ArrayList getMaterialsForIndentGeneralOrder() {
		ArrayList list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery(" from  MsMatServiceHeaderSpTbl e where e.msMaterialTypeSpTbl.materialTypeSpId='ZCON' and e.deleteFlag='0' ").list();
		        session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	/**
	 * getting dietItems and desc in Hashtable
     * @return 
     * author Akshat Agrawal
     */
	public Hashtable getDietItems(){
		
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNamesDiet("itemDietId","itemDesc","MasterItemDietTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * getting dietItems and desc in Hashtable
     * @return 
     * author Akshat Agrawal
     */
	public Hashtable getDietItemsByDietGrp(Long grpId){
		
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("itemDietId","itemDesc","MasterItemDietTbl","masterDietGroupTbl.dietGrpId",grpId,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable updateColumn(String tblName,String columnName,int id,String updatedColumn,String updateString){
		
		try {
			dao.updateColumn(tblName, columnName, id, updatedColumn, updateString);
			
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable updateIntColumn(String tblName,String columnName,int id,String updatedColumn,int updateValue){
		
		try {
			dao.updateIntColumn(tblName, columnName, id, updatedColumn, updateValue);
			
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable updateStringColumn(String tblName,String columnName,String updatedId,String updatedColumn,String updateValue){
		
		try {
				dao.updateStringColumn(tblName, columnName, updatedId, updatedColumn, updateValue);
			
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
    */
	public Hashtable getRoundingTypeList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue			=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("roundingTypeId","roundingTypeDesc","MasterRoundingTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
    */
	public Hashtable getBillHeadList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue			=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNameStrLike("billHeadsId","billHeadsDesc","MasterBillHeadsTbl","billHeadsCode","Z",emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
    */
	public Hashtable getBillHeadSubList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue			=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNameStrLike("billHeadsId","billHeadsDesc","MasterBillHeadsTbl","billHeadsCode","Y",emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getSchemeRateStructureList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterSchemeStructureTableIdsAndNames();
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
    */
	public Hashtable getAllBillHeads() {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsLongAndNames("billHeadsId","billHeadsDesc","MasterBillHeadsTbl", "", 0, "", 0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * getting PayerCategoryList in Hashtable
	 * @param PayerCategoryList
	 * @return
	 */
	public Hashtable getPayerCategoryList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("payerCategoryId","payerCategoryDesc","MasterPayerCategoryTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getWardOccupancyList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("wardOccupancyId","wardOccupancyTypeDesc","MasterWardOccupancyTypeTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getServicePackageList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameStr("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl","deleteFlag","0","",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getClinicTypeList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("clinicTypeId","clinicTypeDesc","MasterClinicTypeTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getServicePackRateList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("servicePackRateId","msMatServiceHeaderSpTbl.materialDesc","MsServicePackRateTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getIpdPackageHdrList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getIpdPackageHdrTableIdsAndNames();
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht; 
	}
	
	public Hashtable getIpdPackagesByPayerandRateType(String payer,String payerTarrif,int ratetype) {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getIpdPackagesByPayerandRateType(payer,payerTarrif,ratetype);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht; 
	}
	
	public ArrayList<IpdPackageHdrCustTbl> getIpdPackagesByPayerandRateTypeForAssign(String payer,String payerTarrif,String ratetype,String term) {
		ArrayList ht	= 	new ArrayList();
		try {
			ht 			=	dao.getIpdPackagesByPayerandRateTypeForAssign(payer,payerTarrif,ratetype,term);
		} catch (Exception e) {
			log.error(e);
		}
		return ht; 
	}
	
	/*
	 * New Methods For Episode
	 */

	/** 
     * @param getting MsCutAccCustomerGroup List.
     * @return Hashtable.
     * @author GovindaRaju V*/
	public Hashtable getMsCustomerAccGroupList(){
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNameStr("custAcctGrpSpCode","custAcctGrpSpDesc","MsCustAcctGrpSpTbl","", "","",0);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
	
	/** 
	 * getting payer(Customer) code's based on customerAcctGroup
	 * @param customerGroupId
	 * @return
	 * author Govindaraju V
	 */
	public Hashtable getPayerByCustomerGroup(String customerGroupCode) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameStr("customerSpCode","name1","MsCustomerSpTbl","msCustAcctGrpSpTbl.custAcctGrpSpCode", customerGroupCode,"",0);
		} catch(Exception e) {
			 
			log.error(e);
		}
		return ht;
	}

	
	public Hashtable getBuildingListByLocation(Integer locationId) {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("buildingId","buildingDesc","MasterBuildingTbl","masterLocationTbl.locationId",locationId,"",0);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getFloorListByBuilding(Integer buildingId) {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("floorId","floorDesc","MasterFloorTbl","masterBuildingTbl.buildingId",buildingId,"",0);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getNursingListByFloor(Integer floorId) {
		try {
			ht 					=	dao.getMasterTableIdsAndNames11("nursingStationId","nursingStationDesc","MasterNursingStationTbl","masterFloorTbl.floorId",floorId,"",0);  
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}

	
	public Hashtable getNursingStationCategoryList() {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndDecs("nursingCategoryAssgnId","NursingCategoryAssgnTbl","masterFloorTbl.floorDesc","masterNursingStationTbl.nursingStationDesc","masterRateTypeTbl.rateTypeDesc","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	public Hashtable getNursingStationCategoryListForEvalu(Integer locId) {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndDecsForEvalu("nursingCategoryAssgnId","NursingCategoryAssgnTbl","masterFloorTbl.floorDesc","masterNursingStationTbl.nursingStationDesc","masterRateTypeTbl.rateTypeDesc","",0,"",0,locId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}

	public ArrayList searchPharRetailPatients() {
		ArrayList list						=	 null;		
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select patientDetailsTbl.patientId from PharStockIssueHeaderTbl" ).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	public ArrayList searchPharBillNo(String term) {
		ArrayList list					=	 null;		
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" select p.patientDetailsTbl.patientId,p.patientDetailsTbl.firstName,p.paymentDetailsTbl.receiptId,p.authorizeHeaderTbl.authorizeHeaderId,p.stockReductionRefNo, p.patientDetailsTbl.middleName, p.patientDetailsTbl.lastName  from PharStockIssueHeaderTbl p where p.customerType in ('retail','opd') and  ((UPPER(NVL(p.paymentDetailsTbl.receiptId,'a')) like '%"+term+"%') or (UPPER(p.authorizeHeaderTbl.authorizeHeaderId) like '%"+term+"%') or (UPPER(p.stockReductionRefNo) like '%"+term+"%') or (UPPER(p.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(p.patientDetailsTbl.firstName) like '%"+term+"%')) and p.generatedDate > today - 180" ).setMaxResults(40).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}

	
	/**
     * @param getting id and desc of states using HashTable by passing country id .
     * @return List.
     */
	public Hashtable getVisitTypeList() {
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("visitTypeId","visitTypeDesc","MasterVisitTypeTbl","",0,"",0);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc of states using HashTable by passing country id .
     * @return List.
     */
	public Hashtable getReasonForVisitList() {
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("reasonForVisitId","reasonForVisitDesc","MasterReasonForVisitTbl","",0,"",0);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	
	/** ramesh
     * @param saving object into table .
     * @return boolean.
     */
	public void saveListOfObjects(ArrayList list) {
		try {
			dao.saveListOfObjects(list);
		}catch(Exception e){
			 
			log.error(e);
		}
	}	
	
	/**
	 * @author Govindaraju
	 * @param id
	 * @return list
	 */
	public ArrayList roasteredAvailableDoctorsList(Integer id){
		ArrayList list				=	new ArrayList();
		try{
			list					=	dao.roasteredAvailableDoctorsList(id);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
	public ArrayList roasteredAvailableDoctorsListForIPD(Integer id){
		ArrayList list				=	new ArrayList();
		try{
			list					=	dao.roasteredAvailableDoctorsListForIPD(id);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
	/**
	 * @author Aswini
	 * @param id
	 * @return String
	 */
	public String getStoreDetails(Integer id){
		//ArrayList list				=	new ArrayList();
		String StoreName="";
		try{
			StoreName					=	dao.getAssignedStoreDetails(id);
		}catch(Exception e){
			 
			log.error(e);
		}
		return StoreName;
	}
	//Aswini
	public ArrayList searchDoctorsForOrderingInClinicalRecord(Integer id){
		ArrayList list				=	new ArrayList();
		try{
			list					=	dao.searchDoctorsForOrderingInClinicalRecord(id);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
	//For RadioTheraphy
	public ArrayList searchRadiotheraphyForClinicalRecordAutoComplete(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,m.masterMaterialGroupSpTbl.materialGroupSpDesc, m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where  m.masterMaterialGroupSpTbl.materialGroupSpId='17' and m.deleteFlag='0' and m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%')))  ").list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	
	//For Radiology Services (Vijay M)
		public ArrayList searchRadiologyServicesForAutoComplete(String term) {
			ArrayList list						  =	   null;
			Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
			try {
				list						  =	   new ArrayList();
				session.beginTransaction();	
				list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,m.masterMaterialGroupSpTbl.materialGroupSpDesc, m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where  m.masterMaterialGroupSpTbl.materialGroupSpId in ('38','228','229','223','224','230') and m.deleteFlag='0' and m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%')))  ").list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}	
			return list;		
		}
		//Gopi
		public ArrayList searchCardiologyServicesForAutoComplete(String term) {
			ArrayList list						  =	   null;
			Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
			try {
				list						  =	   new ArrayList();
				session.beginTransaction();	
				list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,m.masterMaterialGroupSpTbl.materialGroupSpDesc, m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where  m.masterMaterialGroupSpTbl.materialGroupSpId='20' and m.deleteFlag='0' and m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%')))  ").list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}	
			return list;		
		}

		//For Nuclear Medicine Services (Vijay M)
		public ArrayList searchNuclearMedicineForAutoComplete(String term) {
			ArrayList list						  =	   null;
			Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
			try {
				list						  =	   new ArrayList();
				session.beginTransaction();	
				list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,m.masterMaterialGroupSpTbl.materialGroupSpDesc, m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where  m.masterMaterialGroupSpTbl.materialGroupSpId='216' and m.deleteFlag='0' and m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%')))  ").list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}	
			return list;		
		}
		
	/**
	 * @author Govindaraju
	 * @param id
	 * @return list
	 */
	public ArrayList getRateTypeForEpisodeType(String episodeType){
		ArrayList list				=	new ArrayList();
		try{
			list					=	dao.getRateTypeForEpisodeType(episodeType);
		}catch(Exception e){
			log.error(e);
		}
		return list;
	}
	/**
     * @return 
     * author Govindaraju
     */
	public ArrayList getPriceForService(String custActGroup, String serviceId,String customerId,String payerTarrif,String doctorId,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj){
		
		ArrayList al	= 	new ArrayList();
		try {
			al 			=	dao.getPriceForService(custActGroup, serviceId, customerId,payerTarrif,doctorId,rateType,interPatCat,custObj);
		} catch (Exception e) {
		   log.error(e);
		}
		return al; 
	}
	/**
     * @return 
     * author Govindaraju
     */
	public ArrayList getPriceForDoctorService(String custActGroup,String customerId,String payerTarrif,Long doctorId,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj){
		
		ArrayList al	= 	new ArrayList();
		try {
			al 			=	dao.getPriceForDoctorService(custActGroup,customerId,payerTarrif,doctorId,rateType,interPatCat,custObj);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return al; 
	}
	/**
	 * @author Sandeep
	 * @param priority
	 * @return list
	 */
	public ArrayList emergencyRatetypeList(String priority){
		ArrayList list				=	new ArrayList();
		try{
			list					=	dao.emergencyRatetypeList(priority);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
	
	public ArrayList episodeTypePatientList(String priority){
		ArrayList list				=	new ArrayList();
		try{
			list					=	dao.episodeTypePatientList(priority);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
	/**
	 * @return list of erAccompany ID and Desc
	 */
	public Hashtable getAccompanyList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("erAccompanyId","erAccompanyDesc","MasterErAccompanyTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * @return list of erDisasterType ID and Desc
	 */
	public Hashtable getDisasterTypeList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("erDisasterTypeId","erDisasterTypeDesc","MasterErDisasterTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	

	/**
	 * @return list of mechanismOfInj ID and Desc
	 */
	public Hashtable getMechanismInjuryList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("mechanismOfInjId","mechanismOfInjDesc","MsMechanismOfInjTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * @return list of mlcType ID and Desc
	 */
	public Hashtable getMlcTypeList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("mlcTypeId","mlcTypeDesc","MasterMlcTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	/**
	 * @return list of checkoutType ID and Desc
	 */
	public Hashtable getCheckOutTypeList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNames("checkoutTypeId","checkoutTypeDesc","MasterCheckoutTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
	

	/**
     * @param Search object into table .
     * @return ArrayList.
     */
	
	public ArrayList procedureServiceRendered() {
		ArrayList list						=	 null;		
		try {
			    list						=	 new ArrayList();
				Session session 			=	 HibernateUtil.getSessionFactory().openSession();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery(" from EpisodeDetailsTbl e where e.status='open'" ).list();
		        session.getTransaction().commit();
		   }catch (Exception e) {
				 
				log.error(e);
		   }
		return list;
	}
	public ArrayList searchIpdStatusOpen(String term) {
		
		ArrayList list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery(" select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.episodeType in ('ipd','dac','emg')),e.episodeId,e.episodeType,e.status,e.generatedTime from  EpisodeDetailsTbl e where e.episodeType in ('ipd','dac','emg') and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.episodeId) like '%"+term+"%')) order by e.generatedTime desc" ).setMaxResults(40).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	public ArrayList searchRTDStatusOpen(String term) {
		
		ArrayList list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery(" select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.episodeType in ('rtd')),e.episodeId,e.episodeType,e.status,e.generatedDate from  EpisodeDetailsTbl e where e.episodeType in ('rtd') and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.episodeId) like '%"+term+"%')) order by e.generatedDate desc" ).setMaxResults(40).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	public ArrayList searchIpdOPD(String term) {
		
		ArrayList list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
			    session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery(" select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,e.patientDetailsTbl.mobile,e.episodeId,e.episodeType,e.status,e.generatedDate, p.billNo from  EpisodeDetailsTbl e,PatientPaymentHeaderTbl p where p.episodeDetailsTbl.episodeId=e.episodeId and e.status='close' and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.episodeId) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%') or (UPPER(p.billNo) like '%"+term+"%')) order by e.generatedDate desc" ).setMaxResults(40).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	//for auto complete manager
	public ArrayList searchTemporayPatient(String term) {
		ArrayList list						=	 null;
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select t.tempPatientId,t.tempPatientName,t.masterGenderTbl.genderDesc,t.masterGenderTbl.genderId,t.tempDob,t.tempMobileNo from TemporaryPatientTbl t where  ((UPPER(t.tempPatientId) like '%"+term+"%') or (UPPER(t.tempPatientName) like '%"+term+"%')  or (UPPER(t.tempMobileNo) like '%"+term+"%')) " ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	
	//for autocomplete manager
	public ArrayList searchBookBedPatientDetails(String term) {
		ArrayList list						=	 null;
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
		    list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery(" select b.bookingId,b.episodeDetailsTbl.episodeId,b.patientDetailsTbl.patientId,concat(' ',b.patientDetailsTbl.firstName,concat(' ',b.patientDetailsTbl.lastName)),b.patientDetailsTbl.masterGenderTbl.genderDesc,b.patientDetailsTbl.masterGenderTbl.genderId,b.patientDetailsTbl.dob,b.masterBedTbl.bedName,b.masterRateTypeTbl.rateTypeDesc from  BookBedTbl b where b.episodeDetailsTbl.status='open' and  b.episodeDetailsTbl.episodeId not in (select episodeDetailsTbl.episodeId from MedicalDischargeDetailsTbl where cancelFlag=0) and ((UPPER(b.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(b.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(b.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(b.masterBedTbl.bedName) like '%"+term+"%'))  or (UPPER(b.masterRateTypeTbl.rateTypeDesc) like '%"+term+"%') " ).setMaxResults(40).list();
	        session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	//for autocomplete manager
	public ArrayList searchMaterialsForIndentGeneralOrder(String term) {
		ArrayList list				=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
		    list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.materialServiceSpId,e.materialDesc,e.masterMaterialGroupSpTbl.materialGroupSpId,e.masterDepartmentTbl.deptId from  MsMatServiceHeaderSpTbl e where (e.mtposMara in ('LEIS','NORM','ZER1','ZLEI','ZCON','ZACO','ZAPH','ZLBI','ZLGN','ZLHE','ZLHI','ZLMI','ZLPL','ZPHA','ZGEN','ZLBB','ZDSP') and e.deleteFlag='0' and e.isStockable='1')  and ((UPPER(e.materialDesc) like '%"+term+"%') or (UPPER(e.materialServiceSpId) like '%"+term+"%') or (UPPER(e.basicMaterialDesc) like '%"+term+"%'))").setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	//for autocomplete manager
	public ArrayList searchDrugs1(String term,HttpServletRequest request, HttpServletResponse response,String deductedStore) {
		
		ArrayList list		=	 null;	
		Session session 	=	 HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			HttpSession session1=request.getSession(false);
			UserProfilesTbl user=(UserProfilesTbl)session1.getAttribute("LoginDetails");
			if(user!=null && user.getMasterLocationTbl()!=null){
				deductedStore 			= 	user.getMasterStoreTbl().getStoreId().toString();
			}
			list 						=    (ArrayList)session.createQuery("select e.materialServiceSpId,e.materialDesc,e.basicMaterialDesc,(select sum(i.quantity) from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId=e.materialServiceSpId and (i.expDate) >='"+getCurrentServerDate()+"' and i.masterStoreTbl.storeId='"+deductedStore+"') from MsMatServiceHeaderSpTbl e where e.masterBillHeadsTbl.billHeadsCode in ('ZC','Z5') and e.deleteFlag='0' and ((UPPER(e.materialDesc) like '%"+term+"%') or (UPPER(e.basicMaterialDesc) like '"+term+"%') or (UPPER(e.materialServiceSpId) like '"+term+"%'))" ).setMaxResults(40).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	//for autocomplete manager
	public ArrayList searchTestGroups(String term) {
		ArrayList list				=	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 	= 	(ArrayList)session.createQuery("select m.testgroupId,m.testGroupDesc from MasterTestgroupTbl m where ((UPPER(m.testGroupDesc) like '%"+term+"%')) and m.msMatServiceHeaderSpTbl.deleteFlag='0'").setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	//for autocomplete manager
	public ArrayList searchTableDetailsList(String term) {
		ArrayList list				=	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 	= 	(ArrayList)session.createQuery("select m.testId,m.testDesc from MasterTestTbl m where m.msMatServiceHeaderSpTbl.deleteFlag='0' and ((UPPER(m.testDesc) like '%"+term+"%'))").setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	//for autocomplete manager
	public ArrayList searchTestServices(String term) {
		
		ArrayList list				=	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 	= 	(ArrayList)session.createQuery("from MsMatServiceHeaderSpTbl m where  m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and m.deleteFlag='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.msMaterialTypeSpTbl.materialTypeSpDesc) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%'))").list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	//for autocomplete manager
	public ArrayList searchServicesForBOM(String term) {
		
		ArrayList list				=	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 	= 	(ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,(select ms.masterMaterialGroupSpTbl.materialGroupSpDesc from MsMatServiceHeaderSpTbl ms where ms.materialServiceSpId=m.materialServiceSpId) from MsMatServiceHeaderSpTbl m where m.deleteFlag='0' and m.isStockable='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.msMaterialTypeSpTbl.materialTypeSpDesc) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%'))").setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	//for autocomplete manager
	public ArrayList searchServicesForIPDPackage(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			  list						  =	   new ArrayList();
			  session.beginTransaction();
			  list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.cardiacIn from MsMatServiceHeaderSpTbl m where m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and m.deleteFlag='0'  and ((UPPER(m.materialDesc) like '%"+term+"%') or  (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.cardiacIn) like '%"+term+"%') ) ").setMaxResults(40).list();
			  session.getTransaction().commit();	
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
	//autocomplete manager for getting OT Services
	public ArrayList searchOTServicesForIPDPackage(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			  list						  =	   new ArrayList();
			  session.beginTransaction();
			  session.getTransaction().commit();	
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
	//for autocomplete manager
	public ArrayList searchPaymentDetails(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
		 list						  =	   new ArrayList();
		 session.beginTransaction();
		 //list 						  =    (ArrayList)session.createQuery("select p.patientDetailsTbl.patientId,p.receiptId,concat(' ',p.patientDetailsTbl.firstName,concat(' ',p.patientDetailsTbl.lastName)),p.episodeDetailsTbl.episodeId from PaymentDetailsTbl p where ((UPPER(p.patientDetailsTbl.patientId) like '%"+term+"%') or  (UPPER(p.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(p.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(p.episodeDetailsTbl.episodeId) like '%"+term+"%') or (UPPER(p.receiptId) like '%"+term+"%') ) ").setMaxResults(40).list();
		 list 						  =    (ArrayList)session.createQuery("select distinct p.patientPaymentHeaderTbl.billNo, p.patientDetailsTbl.patientId,concat(' ',p.patientDetailsTbl.firstName,concat(' ',p.patientDetailsTbl.lastName)),p.episodeDetailsTbl.episodeId from PaymentDetailsTbl p, EpisodeServiceRenderedTbl esrt , PatientPaymentHeaderTbl ppht  where esrt.patientDetailsTbl.patientId =  p.patientDetailsTbl.patientId and esrt.patientPaymentHeaderTbl.billNo =ppht.billNo and ppht.billNo = p.patientPaymentHeaderTbl.billNo and esrt.deleteFlag='0' and   ((UPPER(p.patientDetailsTbl.patientId) like '%"+term+"%') or  (UPPER(p.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(p.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(p.episodeDetailsTbl.episodeId) like '%"+term+"%') or (UPPER(p.patientPaymentHeaderTbl.billNo) like '%"+term+"%'))").setMaxResults(40).list();
		 session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}

	//for vatdesc in pharmacy retail 
	public String getVatDescFromId(String vatPerc) {
		String Desc						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Desc 						  =    (String)session.createQuery("select vatDesc from MasterVatTbl where vatCode='"+vatPerc+"'").uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return Desc;		
	}

	
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
    */
	public Hashtable getLabDepartmentList() {
		Hashtable ht 					= 	null;
		try {
			ht = dao.getMasterTableIdsAndNameForLab();
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	
	
	
	/**
	 * Govind
     * @param getting object from table .
     * @return ArrayList.
     */
	public ArrayList<ShedulingDetailsTbl> getAppointmentDetails(String patientId,String purpose) {
		ArrayList<ShedulingDetailsTbl> list		=	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			if(purpose!=null && !purpose.equals("")){
				list 						  =    (ArrayList<ShedulingDetailsTbl>)session.createQuery("from ShedulingDetailsTbl s where s.patientDetailsTbl.patientId ='"+patientId+"' and "+getDateFunction()+"(s.shedulingDate)>='"+getCurrentServerDate()+"' and s.isDischargePrint='Y'" ).list();
			}else{
				list 						  =    (ArrayList<ShedulingDetailsTbl>)session.createQuery("from ShedulingDetailsTbl s where s.patientDetailsTbl.patientId ='"+patientId+"' and "+getDateFunction()+"(s.shedulingDate)>='"+getCurrentServerDate()+"' and s.shedulingStatus!='Cancel' " ).list();
			}
			session.getTransaction().commit();
			
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return update flag
	 */
	public String getCurrentRunningOrderNumberAndUpdate(int transactionId, int year, int serviceEntity,String currentNumber){
		String orderId=null;
		try{
			orderId = dao.getCurrentRunningOrderNumberAndUpdate(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return orderId;
	 }
	
	public String getCurrentRunningHistoBarCodeNumberAndUpdate(int transactionId, int year, int serviceEntity,String currentNumber){
		String histoBarCode = null;
		try{
			histoBarCode = dao.getCurrentRunningHistoBarNumberAndUpdate(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return histoBarCode;
	 }
	
	public String getCurrentRunningNumberAndUpdateWithYear(int transactionId, int year, int serviceEntity,String emptyString){
		String recieptId=null;
		try{
			recieptId = dao.getCurrentRunningNumberAndUpdateWithYear(transactionId, year, serviceEntity,emptyString);
		}catch(Exception e){ log.error(e);
		}
		return recieptId;
	}
	
	public String getCurrentRunningNumberAndUpdateWithYearForERP(int transactionId, int year, int serviceEntity,String emptyString){
		String recieptId=null;
		try{
			recieptId = dao.getCurrentRunningNumberAndUpdateWithYearForERP(transactionId, year, serviceEntity,emptyString);
		}catch(Exception e){ log.error(e);
		}
		return recieptId;
	}
	
	public ArrayList searchTestAndGrpServices(String term) {
		
		ArrayList list				=	   null;
		Session session 			=	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 	= 	(ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,(select ms.msMaterialTypeSpTbl.materialTypeSpDesc from MsMatServiceHeaderSpTbl ms where ms.materialServiceSpId=m.materialServiceSpId),(select msd.masterMaterialGroupSpTbl.materialGroupSpDesc from MsMatServiceHeaderSpTbl msd where msd.materialServiceSpId=m.materialServiceSpId) from MsMatServiceHeaderSpTbl m where m.mtposMara in ('ZER1','LEIS') and m.deleteFlag='0' and m.masterMaterialGroupSpTbl.materialGroupSpId='29' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.msMaterialTypeSpTbl.materialTypeSpDesc) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%'))").setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	
	public Document parseXmlFile(String in) {
		
	    try {
	        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
	        DocumentBuilder db = dbf.newDocumentBuilder();
	        InputSource is = new InputSource(new StringReader(in));
	        return db.parse(is);
	    } catch (ParserConfigurationException e) {
	        throw new RuntimeException(e);
	    } catch (SAXException e) {
	        throw new RuntimeException(e);
	    } catch (IOException e) {
	        throw new RuntimeException(e);
	    }
	}
	/**
     * @return 
     * author SANDEEP
     */
	public ArrayList getPriceForBedService(String custActGroup, String serviceId,String customerId,String payerTarrif,String doctorId,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj){
		
		ArrayList al	= 	new ArrayList();
		try {
			al 			=	dao.getBedPriceForService(custActGroup, serviceId, customerId,payerTarrif, doctorId,rateType,interPatCat,custObj);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return al; 
	}
	//only for doctor list
	public Hashtable getDoctorList() {
		Hashtable ht 					= 	null;
		try {
			ht								=	dao.getDoctorsIdsAndFullName("");
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	public ArrayList getLocationsCodesList(String term) {
		ArrayList list				 =	   null;
		Session session 			 =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list					 =	   new ArrayList();
			session.beginTransaction();	
			String query				  =		"from MasterLocationTbl m";
			if(term!=null && !term.equalsIgnoreCase("")){
				query					  =		query+" where ((UPPER(m.locationCode) like '%"+term+"%') or (UPPER(m.locationDesc) like '%"+term+"%'))";
			}
			list 						  =    (ArrayList)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
	
	public ArrayList getStoreCodesList(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			if(term!=null && !term.equalsIgnoreCase("")){
				list 						  =    (ArrayList)session.createQuery("select m.storeCode,m.storeDesc from MasterStoreTbl m where ((UPPER(m.storeCode) like '%"+term+"%') or (UPPER(m.storeDesc) like '%"+term+"%'))").setMaxResults(40).list();
			}
			session.getTransaction().commit();
		 }catch(Exception e){
			 printStackTraceMessage(e);
			 log.error(e);
			 session.getTransaction().rollback();
		 }finally{
			  if(session.isOpen()){session.close();}
		 }	
		return list;		
	}
	
	public ArrayList getStoresCodesListByLocationCode(String term,String locationCode) {
		ArrayList list						  =	   null;
		boolean firstClause 		= 	true;
		Session session 			=	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	   new ArrayList();
			session.beginTransaction();	
			StringBuffer queryBuf  	= 	new StringBuffer("select m.masterStoreTbl.storeCode,m.masterStoreTbl.storeDesc from  StoreAssignmentTbl  m ");
			if(term!=null && !term.equalsIgnoreCase("")){
				queryBuf.append(" where ((UPPER(m.masterStoreTbl.storeCode) like '%"+term+"%') or (UPPER(m.masterStoreTbl.storeDesc) like '%"+term+"%'))");
			    firstClause 		= 	false;
			}
			if(locationCode!=null && !locationCode.equalsIgnoreCase("") && !locationCode.equalsIgnoreCase("undefined")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" m.masterLocationTbl.locationCode='"+locationCode+"'");
				firstClause 		= 	false;
			}
			list 						 =    (ArrayList)session.createQuery(queryBuf.toString()).setMaxResults(40).list();
			session.getTransaction().commit();
		    }catch(Exception e){
		    	log.error(e);
		    }finally{
		    	 if(session.isOpen()){session.close();}
		    }
		return list;		
	}
	
	public ArrayList getMaterialsByGeneric(String term,String genericName,String isStockable) {
		ArrayList list				=	  	null;
		//boolean firstClause 		= 		true;
		Session session 			=	  	HibernateUtil.getSessionFactory().openSession();
		try {
			list					=	   new ArrayList();
			session.beginTransaction();	
			StringBuffer queryBuf  	= 	new StringBuffer("select m.materialServiceSpId,m.materialDesc from  MsMatServiceHeaderSpTbl  m where m.deleteFlag='0' ");
			if(isStockable!=null && !isStockable.equals("")){
				queryBuf.append(" and m.isStockable='1' ");
			}
			if(term!=null && !term.equalsIgnoreCase("")){
				queryBuf.append(" and ((UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.materialDesc) like '%"+term+"%')) ");
			}
			
			if(genericName!=null && !genericName.equalsIgnoreCase("") && !genericName.equalsIgnoreCase("undefined")){
				queryBuf.append(" and m.basicMaterialDesc='"+genericName+"'");
			}
			list 						 =    (ArrayList)session.createQuery(queryBuf.toString()).setMaxResults(40).list();
			session.getTransaction().commit();
		    }catch(Exception e){
		    	log.error(e);
		    }finally{
		    	 if(session.isOpen()){session.close();}
		    }
		return list;		
	}
	
	/**
     * @return 
     * author Govindaraju V
     */
	public ArrayList<EpisodeServiceRenderedTbl> getTotalIpdPackageService(ArrayList<IpdPackageHdrPatientTbl> ipdPack){
		
		ArrayList<EpisodeServiceRenderedTbl> al	= 	new ArrayList<EpisodeServiceRenderedTbl>();
		try {
			al 			=	dao.getTotalIpdPackageService(ipdPack);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return al; 
	}
	
	public ArrayList<EpisodeServiceRenderedTbl> getTotalRtdPackageService(RtdPackageHdrPatientTbl rtdPack){
		
		ArrayList<EpisodeServiceRenderedTbl> al	= 	new ArrayList<EpisodeServiceRenderedTbl>();
		try {
			al 			=	dao.getTotalRtdPackageService(rtdPack);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return al; 
	}
	
	public ArrayList<PrintVO> getTotalIpdPackageGroupWise(ArrayList<EpisodeServiceRenderedTbl> ipdPackServiceList){
		ArrayList<PrintVO> finalList=null;
		try{
			Hashtable<String,PrintVO> ht=new Hashtable<String, PrintVO>();
			for(EpisodeServiceRenderedTbl ep:ipdPackServiceList){
				if(!(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null && "Z4".equalsIgnoreCase(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode()) && ep.getServicePrice()==0)){
					PrintVO p=ht.get(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
					if(p!=null){
						//seting group wise amount
						PrintVO np=new PrintVO();
						double totAMt=ep.getConfirmedQty()*ep.getServicePrice();
						
						np.setServiceGroupName(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
						np.setServiceGroupId(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
						np.setAmount(p.getAmount()+totAMt);
						ArrayList serList=p.getItemDetailList();
						serList.add(ep);
						np.setItemDetailList(serList);
						ht.put(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc(),np);
					}else{
						PrintVO np=new PrintVO();
						np.setServiceGroupName(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
						np.setServiceGroupId(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
						np.setAmount(ep.getConfirmedQty()*ep.getServicePrice());
						ArrayList lineItems=new ArrayList();
						lineItems.add(ep);
						np.setItemDetailList(lineItems);
						
						ht.put(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc(),np);
					}
				}
			}
			finalList=new ArrayList<PrintVO>(ht.values());
		}catch(Exception e){
			log.error(e);
		}
		return finalList;
	}
	

	//added method
	public ArrayList<PrintVO> getTotalRtdPackageGroupWise(ArrayList<EpisodeServiceRenderedTbl> rtPackSerList){
		
		ArrayList<PrintVO> finalList=null;
		try{
			Hashtable<String,PrintVO> ht=new Hashtable<String, PrintVO>();
			for(EpisodeServiceRenderedTbl ep:rtPackSerList){
				if(!(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl()!=null && "Z10".equalsIgnoreCase(ep.getMsMatServiceHeaderSpTbl().getMasterBillHeadsTbl().getBillHeadsCode()) && ep.getServicePrice()==0)){
					PrintVO p=ht.get(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
					if(p!=null){
						
						//seting group wise amount
						PrintVO np=new PrintVO();
						double totAMt=ep.getConfirmedQty()*ep.getServicePrice();
						
						
						np.setServiceGroupName(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
						np.setServiceGroupId(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
						np.setAmount(p.getAmount()+totAMt);
						ArrayList serList=p.getItemDetailList();
						serList.add(ep);
						np.setItemDetailList(serList);
						ht.put(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc(),np);
					}else{
						
						PrintVO np=new PrintVO();
						np.setServiceGroupName(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
						np.setServiceGroupId(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
						np.setAmount(ep.getConfirmedQty()*ep.getServicePrice());
						ArrayList lineItems=new ArrayList();
						lineItems.add(ep);
						np.setItemDetailList(lineItems);
						
						
						ht.put(ep.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc(),np);
					}
				}
			}
			finalList=new ArrayList<PrintVO>(ht.values());
		}catch(Exception e){
			log.error(e);
		}
		
		return finalList;
	}
	//end of the method
	
	public String getPropertyValueByPropertyFileAndPropertyName(String filename,String propertyName){
		String propertyVaue = "";
		try {     
			propertyVaue	=	dao.getPropertyValueByPropertyFileAndPropertyName(filename,propertyName);  
		} catch (Exception e) {    
			log.error(e);
		}
		return propertyVaue;
	}
	
	//@ramu
	//web service call for doctor avilability

	public String doctorStatuswithdate(String empCode,String fromTime,String toTime) {
		String desc = "";
		try {
			desc =dao.getDoctorStatuswithdate(empCode,fromTime,toTime);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
	public String getPatientFullName(PatientDetailsTbl patBean){
		String patientFullName = "";
		try{
			if(patBean!=null){
				if(patBean.getMasterTitleTbl()!=null && patBean.getMasterTitleTbl().getTitleDesc()!=null && !patBean.getMasterTitleTbl().getTitleDesc().equals("")){
					patientFullName = patBean.getMasterTitleTbl().getTitleDesc();
				}
				if(patBean.getFirstName()!=null && !patBean.getFirstName().equals("")){
					patientFullName = patientFullName+" "+patBean.getFirstName();
				}
				if(patBean.getMiddleName()!=null && !patBean.getMiddleName().equals("")){
					patientFullName = patientFullName+" "+patBean.getMiddleName();
				}
				if(patBean.getLastName()!=null && !patBean.getLastName().equals("")){
					patientFullName = patientFullName+" "+patBean.getLastName();
				}
			}
		}catch(Exception e){
			log.error(e);
			 
		}
		return patientFullName;
	}
	
	//ip label print
	public String getPatientFullName1(PatientDetailsTbl patBean){
		String patientFullName = "";
		try{
			if(patBean!=null){
				if(patBean.getFirstName()!=null && !patBean.getFirstName().equals("")){
					patientFullName = patientFullName+" "+patBean.getFirstName();
				}
				if(patBean.getMiddleName()!=null && !patBean.getMiddleName().equals("")){
					patientFullName = patientFullName+" "+patBean.getMiddleName();
				}
				if(patBean.getLastName()!=null && !patBean.getLastName().equals("")){
					patientFullName = patientFullName+" "+patBean.getLastName();
				}
			}
		}catch(Exception e){
			log.error(e);
			 
		}
		return patientFullName;
	}
	
public String getDoctorFullName(EmpDetailsTbl empBean){
		
		String empFullName = "";
		try{
			if(empBean!=null){
				if(empBean.getMasterTitleTbl()!=null && !empBean.getMasterTitleTbl().getTitleDesc().equals("")){
					empFullName = empBean.getMasterTitleTbl().getTitleDesc();
				}
				if(empBean.getFirstName()!=null && !empBean.getFirstName().equals("")){
					empFullName = empFullName+" "+empBean.getFirstName();
				}
				if(empBean.getMiddleName()!=null && !empBean.getMiddleName().equals("")){
					empFullName = empFullName+" "+empBean.getMiddleName();
				}
				if(empBean.getLastName()!=null && !empBean.getLastName().equals("")){
					empFullName = empFullName+" "+empBean.getLastName();
				}
				if(empBean.getQualification()!=null && !empBean.getQualification().equals("")){
					empFullName = empFullName+" "+empBean.getQualification();
				}
			}
		}catch(Exception e){
			log.error(e);
		}
		return empFullName;
	}
	//doctor name without qualification
	public String getDoctorFullNameWithoutQualification(EmpDetailsTbl empBean){
		
		String empFullName = "";
		try{
			if(empBean!=null){
				if(empBean.getMasterTitleTbl()!=null && !empBean.getMasterTitleTbl().getTitleDesc().equals("")){
					empFullName = empBean.getMasterTitleTbl().getTitleDesc();
				}
				if(empBean.getFirstName()!=null && !empBean.getFirstName().equals("")){
					empFullName = empFullName+" "+empBean.getFirstName();
				}
				if(empBean.getMiddleName()!=null && !empBean.getMiddleName().equals("")){
					empFullName = empFullName+" "+empBean.getMiddleName();
				}
				if(empBean.getLastName()!=null && !empBean.getLastName().equals("")){
					empFullName = empFullName+" "+empBean.getLastName();
				}
				
			}
		}catch(Exception e){
			log.error(e);
		}
		return empFullName;
	}
	public void printStackTraceMessage(Exception e){
		dao.printStackTraceMessage(e);
	}

	public int updateByQuery(Object obj){
		int i = 0;
		try{
			i = dao.updateByQuery(obj);
		}catch(Exception e){
			log.error(e);
			printStackTraceMessage(e);
		}
		
		return i;
	}
	public int updateByQueryForNotesSignOff(Object obj){
		int i = 0;
		try{
			i = dao.updateByQueryForNotesSignOff(obj);
		}catch(Exception e){
			log.error(e);
			printStackTraceMessage(e);
		}
		
		return i;
	}


	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     */
	public Hashtable getOrganismList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("organismId","organismDesc","MasterOrganismTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     */
	public Hashtable getOrganismCodeList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames1("organismCode","organismDesc","MasterOrganismTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     */
	public Hashtable getAntibioticList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("antibioticsId","antibioticsDesc","MasterAntibioticsTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	/**
     * @param getting id and desc using HashTable method .
     * @return List.
     */
	public Hashtable getAntibioticCodeList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames1("antibioticsCode","antibioticsDesc","MasterAntibioticsTbl","",0,"",0);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}
	private static final String[] HEADERS_TO_TRY = { 
	    "X-Forwarded-For",
	    "Proxy-Client-IP",
	    "WL-Proxy-Client-IP",
	    "HTTP_X_FORWARDED_FOR",
	    "HTTP_X_FORWARDED",
	    "HTTP_X_CLUSTER_CLIENT_IP",
	    "HTTP_CLIENT_IP",
	    "HTTP_FORWARDED_FOR",
	    "HTTP_FORWARDED",
	    "HTTP_VIA",
	    "REMOTE_ADDR" };
	
	public static String getClientIpAddress(HttpServletRequest request) {
		try{
			 for (String header : HEADERS_TO_TRY) {
			        String ip = request.getHeader(header);
			        if (ip != null && ip.length() != 0 && !"unknown".equalsIgnoreCase(ip)) {
			            return ip;
			        }
			    }
		}catch(Exception e){
			 
		}
	    return request.getRemoteAddr();
	}
	
	public LinkedHashMap<String ,ArrayList> getDetailsForIPPrint(String episodeId){
		LinkedHashMap<String ,ArrayList> ht	=	null;
		try{
			ht	=	dao.getDetailsForIPPrint(episodeId);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}


	public LinkedHashMap<String ,ArrayList> getDetailsForRTPrint(String episodeId){
		LinkedHashMap<String ,ArrayList> ht	=	null;
		try{
			ht	=	dao.getDetailsForRTPrint(episodeId);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public LinkedHashMap<String ,ArrayList> getDetailsForIPPharmacyPrint(String episodeId){
		LinkedHashMap<String ,ArrayList> ht	=	null;
		try{
			ht	=	dao.getDetailsForIPPharmacyPrint(episodeId);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public LinkedHashMap<String ,ArrayList> getDetailsForRTPharmacyPrint(String episodeId){
		LinkedHashMap<String ,ArrayList> ht	=	null;
		try{
			ht	=	dao.getDetailsForIPPharmacyPrint(episodeId);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public LinkedHashMap<String ,ArrayList> getDetailsForIPPharmacyPackagePrint(ArrayList<EpisodeServiceRenderedTbl> list){
		LinkedHashMap<String ,ArrayList> ht	=	null;
		try{
			ht	=	dao.getDetailsForIPPharmacyPackagePrint(list);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public LinkedHashMap<String ,ArrayList> getDetailsForRTPharmacyPackagePrint(ArrayList<EpisodeServiceRenderedTbl> list){
		LinkedHashMap<String ,ArrayList> ht	=	null;
		try{
			ht	=	dao.getDetailsForRTPharmacyPackagePrint(list);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public LinkedHashMap<String ,ArrayList> getDetailsForIPPackagePrint(ArrayList<EpisodeServiceRenderedTbl> list,ArrayList<IpdPackageHdrPatientTbl> ipPackHdrList){
		LinkedHashMap<String ,ArrayList> ht	=	null;
		try{
			ht	=	dao.getDetailsForIPPackagePrint(list,ipPackHdrList);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public LinkedHashMap<String ,ArrayList> getDetailsForRTPackagePrint(ArrayList<EpisodeServiceRenderedTbl> list){
		LinkedHashMap<String ,ArrayList> ht	=	null;
		try{
			ht	=	dao.getDetailsForRTPackagePrint(list);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public LinkedHashMap<String ,ArrayList> getDetailsForPatientApportion(String episodeId){
		LinkedHashMap<String ,ArrayList> ht	=	null;
		try{
			ht	=	dao.getDetailsForPatientApportion(episodeId);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	public LinkedHashMap<String ,ArrayList> getDetailsForIPPackagePatientApportion(String episodeId){
		LinkedHashMap<String ,ArrayList> ht	=	null;
		try{
			ht	=	dao.getDetailsForIPPackagePatientApportion(episodeId);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public LinkedHashMap<String ,ArrayList> getDetailsForRTPackagePatientApportion(String episodeId){
		LinkedHashMap<String ,ArrayList> ht	=	null;
		try{
			ht	=	dao.getDetailsForRTPackagePatientApportion(episodeId);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public Hashtable<String ,ArrayList<BedChargesVO>> getRateTypeWiseBedChargesForSelf(ArrayList list){
		Hashtable<String ,ArrayList<BedChargesVO>> ht	=	null;
		try{
			ht	=	dao.getRateTypeWiseBedChargesForSelf(list);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable<String ,ArrayList<BedChargesVO>> getRateTypeWiseBedChargesForPayer(ArrayList list){
		Hashtable<String ,ArrayList<BedChargesVO>> ht	=	null;
		try{
			ht	=	dao.getRateTypeWiseBedChargesForPayer(list);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	public LinkedHashMap<String ,PatientMainMenuVO> getSummaryDetailsForIPPrint(ArrayList list){
		LinkedHashMap<String ,PatientMainMenuVO> ht	=	null;
		try{
			ht	=	dao.getSummaryDetailsForIPPrint(list);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public LinkedHashMap<String ,PatientMainMenuVO> getSummaryDetailsForRTPrint(ArrayList list){
		LinkedHashMap<String ,PatientMainMenuVO> ht	=	null;
		try{
			ht	=	dao.getSummaryDetailsForRTPrint(list);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public String getLastUpdatedBy(String episodeId){
		String prepareBy	=	"";
		try{
			prepareBy=dao.getLastUpdatedBy(episodeId);
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return prepareBy;
	}
	
	public long IsDoctorIdentifiedReferalPatient(String tatId){
		
		long count	=	0;
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			Long list=(Long)session.createQuery("select count(patientAccessId) from PatientAccessTbl where turnAroundConsTbl.tatId='"+tatId+"'").uniqueResult();
			if(list!=null && list>0){
				count	=	list;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
         if(session.isOpen()){session.close();}
		}
		return count;
	} 

	public boolean getregularExpression(String s) {
		boolean flag = false;
		Pattern regex = Pattern.compile("[$&+,:;=?@#|']");
		Matcher matcher = regex.matcher(s);		
		if (matcher.find()){
			flag = true;
			
		}
		return flag;
	}
	public PatientMainMenuVO getCorporatePaymentDetailsByEpisode(String episodeId){
		PatientMainMenuVO bean=new PatientMainMenuVO();
		try{
			bean=dao.getCorporatePaymentDetailsByEpisode(episodeId);
		}catch(Exception e){
			dao.printStackTraceMessage(e);
			log.info(e);
		}
		return bean;
		
	}
	
	public String getInvoiceNo(String episodeId,String condition){
		String invoice="";
		try{
			invoice=dao.getInvoiceNo(episodeId,condition);
		}catch(Exception e){
			dao.printStackTraceMessage(e);
			log.info(e);
		}
		return invoice;
	}
	//sreevidya-Modifications of Sundeep
		public Integer checkIsAdmissionNote(String episodeId, String tatId) {
			
			Integer count = 0;
			BigDecimal result = null; 
			try{ 
				Session session = HibernateUtil.getSessionFactory().openSession(); 
				try{
				  session.beginTransaction(); 
				  String query1 = "";
				  if(tatId!=null && !tatId.equals("")){ 
					  query1 = "select COUNT(*) from informix.systables where EXISTS (select Episode_id from patient_cheif_complaints_tbl where tat_id = '"+tatId+ "') OR	EXISTS (select Episode_id from patient_cheif_complaints_level_tbl where tat_id = '"+tatId+"') OR	EXISTS (select Episode_id from pat_hist_present_illness_tbl where tat_id = '"+tatId+"') OR	EXISTS (select Episode_id from patient_examination_level_tbl where tat_id = '"+tatId+"' )  OR	EXISTS (select Episode_id from patient_surgical_history_tbl where tat_id = '" +tatId+"') OR	EXISTS (select Episode_id from patient_immunizations_tbl where tat_id = '"+tatId+"') OR	EXISTS (select Episode_id from patient_family_history_tbl where tat_id = '"+tatId+"') OR EXISTS (select Episode_id from patient_personal_history_tbl where tat_id = '"+tatId+"') OR	EXISTS (select Episode_id from patient_social_history_tbl where tat_id = '"+tatId+  "') OR	EXISTS (select Episode_id from patient_medication_history_tbl where tat_id = '" +tatId+"') OR	EXISTS (select Episode_id from patient_occupational_hist_tbl where tat_id = '"+tatId+"') OR	EXISTS (select Episode_id from patient_menstrual_history_tbl where tat_id = '"+tatId+"') OR	EXISTS (select Episode_id from patient_obstetric_history_tbl where tat_id = '"+tatId+"') OR	EXISTS (select Episode_id from patient_child_birth_dtls_tbl where tat_id = '"+tatId+"') OR	EXISTS (select Episode_id from patient_review_of_systems_tbl where tat_id = '" +tatId+"') OR	EXISTS (select Episode_id from patient_diagnosis_tbl where tat_id = '"+tatId+"') OR	EXISTS (select Episode_id from patient_review_of_systems_tbl where tat_id = '"+tatId+"') OR EXISTS (select Episode_id from patient_general_exam_tbl where tat_id = '"+tatId+"') OR EXISTS (select Episode_id from patient_physician_advice_tbl where tat_id = '"+tatId+"')";
					  result = (BigDecimal)session.createSQLQuery(query1).uniqueResult(); 
					  count = result.intValue();
				  }else{ 
					  query1 = "select COUNT(*) from informix.systables where EXISTS (select Episode_id from patient_cheif_complaints_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from patient_cheif_complaints_level_tbl where Episode_id = '"+episodeId+"' ) OR	EXISTS (select Episode_id from pat_hist_present_illness_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from patient_examination_level_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from allergy_details_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from patient_surgical_history_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from patient_immunizations_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from patient_family_history_tbl where Episode_id = '"+episodeId+"') OR EXISTS (select Episode_id from patient_personal_history_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from patient_social_history_tbl where Episode_id = '"+episodeId+"') OR EXISTS (select Episode_id from patient_medication_history_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from patient_occupational_hist_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from patient_menstrual_history_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from patient_obstetric_history_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from patient_child_birth_dtls_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from patient_review_of_systems_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from patient_diagnosis_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from patient_review_of_systems_tbl where Episode_id = '"+episodeId+"') OR	EXISTS (select Episode_id from patient_prescribe_drugs_tbl where Episode_id = '"+episodeId+"') OR EXISTS (select Episode_id from patient_general_exam_tbl where Episode_id = '"+episodeId+"')";
					  result = (BigDecimal)session.createSQLQuery(query1).uniqueResult(); 
					  count = result.intValue(); 
				  } 
				  session.getTransaction().commit(); 
				}catch(Exception e) { 
					printStackTraceMessage(e); 
					log.error(e);
					session.getTransaction().rollback();
				}finally{
				  if(session.isOpen()){session.close();}
				} 
			} catch (JsonIOException e) { 
				printStackTraceMessage(e); log.error(e);
			}
			return count;
		}
	public String getSingleColumnFromTblWithTwoConditions(String column,String tblName,String condition1,String conditionValue1,String condition2,String conditionValue2) {
		
		String primaryKey = "";
		try {
			primaryKey = dao.getIdFromTbltWithTwoConditions(column,tblName,condition1,conditionValue1,condition2,conditionValue2);
		}catch (Exception e) {
		   log.error(e);
		}
		return primaryKey; 
	}
	public String getTwoColumnsFromTblWithTwoConditions(String column1,String column2,String tblName,String condition1,String conditionValue1,String condition2,String conditionValue2) {
		
		String columns = "";
		try {
			columns = dao.getTwoColumnsFromTbltWithTwoConditions(column1,column2,tblName,condition1,conditionValue1,condition2,conditionValue2);
		}catch (Exception e) {
		   log.error(e);
		}
		return columns; 
	}
	public String getThreeColumnsFromTblWithTwoConditions(String column1,String column2,String column3,String tblName,String condition1,String conditionValue1,String condition2,String conditionValue2) {
		
		String threeColumns = "";
		try {
			threeColumns = dao.getThreeColumnsFromTblWithTwoConditions(column1,column2,column3,tblName,condition1,conditionValue1,condition2,conditionValue2);
		}catch (Exception e) {
		   log.error(e);
		}
		return threeColumns; 
	}
	
	public boolean checkNextAppointmentDate(String episodeId,String tatId) {
		
		boolean availFlag				=	 false;	
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			Long size					=    (Long)session.createQuery("select count(patientFollowupId) from  PatientFollowupAdviseTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.turnAroundConsTbl.tatId='"+tatId+"' and e.nextAppointmentDate is not null ").uniqueResult() ;
			if(size.intValue()>0){
				availFlag				=	true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return availFlag;
	}
	
	public String getLatestVitalTime(String episodeId) {
		
		String vitTime					=	 null;
		SimpleDateFormat sdf			=	 new SimpleDateFormat("HH:mm");
		Session session 				= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			Date time					=    (Date)session.createQuery("select generatedTime from  PatientVitalsTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' order by id asc ").setMaxResults(1).uniqueResult();
			if(time!=null){
				vitTime					=	sdf.format(time);
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return vitTime;
	}
	public String getActivePayerPlanForPatientRank(String patientId,String episodeId){
		
		String epd	=	"";
		try{
			epd=dao.getActivePayerPlanForPatientRank(patientId,episodeId);
		}catch(Exception e){
			log.error(e);
		}
		return epd;
	}
	/**
	 * shravani
     * @param getting Id and desc .
     * @return hashtable.
     */
	public Hashtable getTypeofBloodBagList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("bagTypeId","bagTypeDesc","MasterBloodbagTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
	 * shravani
     * @param getting Id and desc .
     * @return hashtable.
     */
	public Hashtable getTypeofBloodVolList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("volTypeId","volTypeDesc","MasterBloodVolTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/**
	 * shravani
     * @param getting Id and desc .
     * @return hashtable.
     */
	public Hashtable getReactionNoteList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("reactionId","reactionDesc","MasterBloodReactionTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	/** MasterCustomertbl changed to MsCustomerSpTbl
     * @return getting pricingTypeId and pricingTypeDesc in HashTable .
     * @author Govindaraju
     */
	public Hashtable getAllCustomerList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameStr("customerSpCode","name1","MsCustomerSpTbl","","","",0);
		} catch (Exception e) {
		 log.error(e);
		}
		return ht; 
	}
	/**Govind
     * @param Search object into table .
     * @return ArrayList.
     */
	public ArrayList<Object[]> searchPatientStatusOpenPrint(String term) {
		ArrayList<Object[]> list						=	 null;		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			//list 						=    (ArrayList<Object[]>)session.createQuery("select distinct e.patientDetailsTbl.patientId,e.patientDetailsTbl.firstName,e.patientDetailsTbl.lastName,e.patientDetailsTbl.dob,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.patientDetailsTbl.middleName from  EpisodeDetailsTbl e where e.patientDetailsTbl.patientId not like 'XT%' and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')) " ).setMaxResults(40).list();
			list 						=    (ArrayList<Object[]>)session.createQuery("select distinct e.patientId,e.firstName,e.lastName,e.dob,(select m.genderDesc from MasterGenderTbl m where m.genderId=e.masterGenderTbl.genderId),e.patientStatus,e.remarks,e.middleName from  PatientDetailsTbl e where e.patientId not like 'XT%' and ((UPPER(e.patientId) like '%"+term+"%') or (UPPER(e.firstName) like '%"+term+"%') or (UPPER(e.lastName) like '%"+term+"%')) " ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	public boolean genericUpdate(String tableName ,String updateCol1,String val1,String updateCol2,String val2,String colWhere,String valWhere)throws Exception {
		
		boolean flag 	= false;
		try{
			flag = dao.genericUpdate(tableName , updateCol1,val1, updateCol2,val2,colWhere, valWhere);
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return flag;
	}
	
	public long getReconIdFromVendorId(String venId) {
		
		long id = 0;
		try {
			id =dao.getglIdfromvenId("vendorId","masterGlAccountTbl.glAccountId","MasterVendorTbl",venId);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return id;
	}
	public long getReconIdFromCustomerId(String custId) {
		
		long id = 0;
		try {
			id =dao.getglIdfromvenId("customerId","masterGlAccountTbl.glAccountId","MasterCustomerTbl",custId);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return id;
	}
	public boolean getFlagfromTable(String colName, String col2, String TableName, String value){
		
		boolean flag 	= false;
		try{
			flag = dao.getBooleanFromId(colName, col2, TableName, value);
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return flag;
	}
	public long getReconIdFromGLAccId(String glAccId) {
		
		long id = 0;
		try {
			id =dao.getglIdfromvenId("glAccountId","glAccountId","MasterGlAccountTbl",glAccId);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return id;
	}
	public String getCustDownPayRecon(String reconGlAccId) {
		String desc = "";
		try {
			desc =dao.getDownPayAdv("masterGlAccountTblByReconGlAccountId.glAccountId","masterGlAccountTblByAdvanceGlAccountId.glAccountLongDesc","CustomerDownPaymentTbl",reconGlAccId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return desc;
	}
	public List getListObjectWithTwoConditions(String tblName,String columnName,String id,String columnTwo,String lId) {
		
		List list	= 	new ArrayList();
		try {
			list 			=	dao.getListObjectWithTwoConditions(tblName,columnName,id,columnTwo,lId);
			
		} catch (Exception e) {
		   log.error(e);
		}
		return list; 
	}
	public Hashtable getGlAccountByAccountType(Integer accId) {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue			=	"";
		Hashtable ht 					=	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("glAccountId","glAccountLongDesc","MasterGlAccountTbl","masterAccountTypeTbl.accountTypeId",accId,emptyStringValue,emptyIntegerValue);
		}catch(Exception e){
			e.printStackTrace();
		}
		return ht;
	}
	
	public Hashtable getMasterReverReasonList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("reversibleReasonId","reversibleReason","MasterReversibleReasonTbl","",0,"",0);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ht;
	}
	
	public Hashtable getAccountTypeListFromCode(String str){
		Hashtable ht				= 	new Hashtable();
		try{
			ht 						=	dao.getMasterTableIdsAndNamesByString("accountTypeId","accountTypeDesc","MasterAccountTypeTbl","accountTypeCode",str);
		} catch(Exception e){
		   e.printStackTrace();
		}
		return ht; 
	}
	public Hashtable getAsserstList(){
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNameStr("equipmentId","equipmentDesc","EquipmentDetailsTbl","","","",0);
		} catch(Exception e){
		   e.printStackTrace();
		}
		return ht; 
	}
	
	public Hashtable getGLAccountsList(){
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNameStr("glAccountId","glAccountShortDesc","MasterGlAccountTbl","","","",0);
		} catch(Exception e){
		   e.printStackTrace();
		}
		return ht; 
	}
	
	public String getVendDownPayRecon(String reconGlAccId) {
		String desc = "";
		try {
			desc =dao.getDownPayAdv("masterGlAccountTblByReconGlAccountId.glAccountId","masterGlAccountTblByAdvanceGlAccountId.glAccountLongDesc","VendorDownPaymentTbl",reconGlAccId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return desc;
	}
	
	
	public double getMovingPrice(int matId) {
		double movingPrice = 0.00;
		try {     
			movingPrice	=	dao.getMovingPrice(matId);  
		} catch (Exception e) {    
			log.error(e);
		}
		return movingPrice;
	}  
	
	public Hashtable getStockTypeList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("stockId","stockTypeDesc","MasterStockTbl","",0,"",0);
		} catch (Exception e) {
		   e.printStackTrace();
		   log.error(e);
		}
		return ht; 
	}
	
	/**
	 * getting Profit Center id and description in Hashtable
	 * @return
	 * Latest
	 * author Govindaraju V
	 */
	public Hashtable getProfitCenterListLatest() {
		
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameStr("profitCenterSpId","profitCenterSpName","MsProfitCenterSpTbl","","","",0);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}

	/**
	 * getting Profit Center id and description in Hashtable
	 * @return
	 * Latest
	 * author Govindaraju V
	 */
	public Hashtable getMsMatPackGrpCodesList() {
		
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameStr("materialPackGroupSpCode","materialPackGroupSpDesc","MsMaterialPackGroupSpTbl","","","",0);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	/**
	 * shravani
     * @param getting Id and desc .
     * @return hashtable.
     */
	public Hashtable getMethodologyList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("methodologySpId","methodologySpDesc","MasterMethodologySpTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}

	
	public String getGst() {
		
		String gstno = "";
		Properties mailproperties  = new Properties(); 
    	InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");
    	try {     
    		mailproperties.load(inStream);   
    	} catch (IOException e) {    
			log.error(e);
		} 
    	gstno = mailproperties.getProperty("gstno");
		return gstno;
	}
//CGSL requirement for showing the molecule name in the add rowd. Added by Gopi.Ch
	 public Hashtable getActiveRouteList() {
			log.info("-----: getRateTypeList Method :-----");
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNameStrAndInFun("routeCode","routeShortDesc","MasterRouteTbl","activeStatus","1");
			} catch (Exception e) {
			 
			   log.error(e);
			}
			return ht; 
		}

	public boolean updateCurrentRunningNumberforvendor(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberforvendor(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
	
	public String getCurrentRunningNumberforcustadvance(int transactionId, int year, int serviceEntity){
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumber(transactionId, year, serviceEntity);
			
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	
	public boolean updateCurrentRunningNumberforcustadvance(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumber(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ 
			log.error(e);
		}
		return isUpdate;
	 }
	
	public Hashtable getManufactureList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("manufactureId","manufactureDesc","MasterManufactureTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public Hashtable getTaxList(){
        Hashtable ht=             null;
        try{
            ht=dao.getMasterTableIdsAndNamesByString("taxId","taxRate","MasterTaxTbl","taxType","Input");
        } catch(Exception e){
           e.printStackTrace();
        }
       return ht; 
   }
	//added by varshini for omega
	public Hashtable getServiceTaxList(){
        Hashtable ht=             null;
        try{
            ht=dao.getMasterTableIdsAndNamesByString("serviceTaxId","serviceTaxRate","MasterServiceTaxTbl","serviceTaxType","Input");
        } catch(Exception e){
           e.printStackTrace();
        }
       return ht; 
   }
	public double getPercetagefromTaxId(Integer id){
		double desc	=	0.00;
		try{
			desc	=	dao.getTaxPercent(id);
		}catch(Exception e){
			e.printStackTrace();
		}
		return desc;
	}
	//Added by Sandy For getting Material with stock and expdate and MRP
	public ArrayList<DrugsVo> getDrugsMaster(String id, String locationCode,String storeCode) {
		ArrayList<DrugsVo> drugsList = new ArrayList<DrugsVo>();
		ArrayList<InventoryBatchTbl> inventoryBatchList = null;
		DrugsVo vo = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			inventoryBatchList = (ArrayList<InventoryBatchTbl>)session.createQuery("from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+id+"' and inv.masterLocationTbl.locationCode='"+locationCode+"' and inv.masterStoreTbl.storeCode='"+storeCode+"' and inv.expDate >='"+getCurrentServerDate()+"' and inv.quantity > 0 order by  expDate" ).list();
			if (inventoryBatchList != null && inventoryBatchList.size() > 0) {
				for (InventoryBatchTbl inventoryBatchTbl : inventoryBatchList) {
					GoodsReceiveItemTbl goodsReceive = (GoodsReceiveItemTbl) session.createQuery("from GoodsReceiveItemTbl gr where gr.batchNo='"+ inventoryBatchTbl.getBatchNo()+ "' and gr.msMatServiceHeaderSpTbl.materialServiceSpId='"+ id+ "' order by gr.goodsReceiveHeaderTbl.generatedTime desc ").setMaxResults(1).uniqueResult();
					if (goodsReceive != null) {
						vo = new DrugsVo();
						if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl() != null) {
							vo.setMaterialNo(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
						}
						if (goodsReceive.getGoodsReceiveHeaderTbl().getMasterMovementTypeTbl() != null) {
							vo.setMovementType(goodsReceive.getGoodsReceiveHeaderTbl().getMasterMovementTypeTbl().getMovementTypeDesc());
						}
						vo.setBatchNo(inventoryBatchTbl.getBatchNo());
						vo.setPrice(String.valueOf(goodsReceive.getMrp()));
						vo.setQuantity(Double.valueOf(inventoryBatchTbl.getQuantity()));
						vo.setMaterialDocumentId(inventoryBatchTbl.getMaterialDocumentId());
						vo.setPlant(inventoryBatchTbl.getMasterLocationTbl().getLocationId().toString());
						vo.setLocation(inventoryBatchTbl.getMasterLocationTbl().getLocationDesc().toString());
						vo.setStorageLoc(inventoryBatchTbl.getMasterStoreTbl().getStoreId().toString());
						vo.setExpDate(new SimpleDateFormat("dd/MM/yyyy").format(inventoryBatchTbl.getExpDate()));
						vo.setMfgDate(new SimpleDateFormat("dd/MM/yyyy").format(goodsReceive.getDateOfProduction()));
						if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl() != null) {
							vo.setGenericName(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
						}
						if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMasterBaseUnitTbl() != null) {
							vo.setUom(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMasterBaseUnitTbl().getBaseUnitDesc());
						}
						vo.setStorageLoc(inventoryBatchTbl.getMasterStoreTbl().getStoreId().toString());
						if(goodsReceive.getVatPercentage()!=null){
							vo.setVatPer(goodsReceive.getVatPercentage().toString());
						}
						//cgst
						//Double cgstAmt = 0.00;
						if(goodsReceive.getCgstpercentage()!=null){
							vo.setCgstId(goodsReceive.getCgstpercentage().getGstTaxId());
							vo.setCgstPer(goodsReceive.getCgstpercentage().getTaxRate());
						}
						//sgst
						if(goodsReceive.getSgstpercentage()!=null){
							vo.setSgstId(goodsReceive.getSgstpercentage().getGstTaxId());
							vo.setSgstPer(goodsReceive.getSgstpercentage().getTaxRate());
						}
						//Igst
						if(goodsReceive.getIgstpercentage()!=null){
							vo.setIgstId(goodsReceive.getIgstpercentage().getGstTaxId());
							vo.setIgstPer(goodsReceive.getIgstpercentage().getTaxRate());
						}
						
						if(goodsReceive!=null && goodsReceive.getMsMatServiceHeaderSpTbl()!=null && goodsReceive.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !goodsReceive.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
							vo.setHsnCode(goodsReceive.getMsMatServiceHeaderSpTbl().getHsnCode());
						}
						drugsList.add(vo);
					}
				}
			}
			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return drugsList;
	}
		/**
		 * @param matId
		 * @param poID
		 * @return Quantity
		 */
		public int getGRQuantityByPOID(String matId,String poID){
			int s=0;
			try{
				s = dao.getGRQuantityByPOID(matId,poID);
			}catch(Exception e){ log.error(e);}
			return s; 
		}
		//Radiotheraphy Number generation
		public String getCurrentRunningNumberForRadiotheraphyPatRegistration(int transactionId, int year, int serviceEntity,String currentNumber) {
			
			
			String nextNumber=null;
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
				session.beginTransaction();
				Object[] nrange=(Object[])session.createQuery("select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")").uniqueResult();	
				if(nrange!=null){
					if(String.valueOf(nrange[0]).equals("1000000")){
						nextNumber=nrange[1].toString()+nrange[2].toString();
						
					}else if(Long.parseLong(nrange[0].toString())<Long.parseLong(nrange[3].toString())){
						nextNumber=nrange[1].toString()+String.valueOf(Long.parseLong(nrange[0].toString())+1).substring(1);
						
					}
				}
				
				currentNumber	=	nextNumber;
				String currentRunNo=currentNumber.substring(2);
				currentRunNo=1+currentRunNo;
				
				if(nextNumber!=null && !nextNumber.equals("")){
					Query qry = session.createQuery("update NumberRangesTbl n set n.currentNo='"+currentRunNo+"' where n.masterServiceEntityTbl.serviceEntityId="+serviceEntity+" and year="+year+" and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="+transactionId+")");
						qry.executeUpdate();
					
				}
				session.getTransaction().commit();
				
			} catch (Exception e) {
				e.printStackTrace();
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return nextNumber;
		}	
		
	
		public ArrayList autoCssdWL(String term) {
			ArrayList list = null;
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				list = new ArrayList();
				session.beginTransaction();
				list = (ArrayList) session
						.createQuery(
								"select e.setDesc,e.setId,e.setCode from  MasterSetTbl e where  ((UPPER(e.setCode) like '%"
										+ term
										+ "%') or (UPPER(e.setDesc) like '%"
										+ term + "%')) ").setMaxResults(40).list();
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return list;
		}
		public String getCssdBatchNo(Long setId, Long qty) {
			String batchNo = "";
			int tempQty = qty.intValue();
			int totalStoreQty = 0;
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				ArrayList<CssdStoreTbl> storeList = (ArrayList<CssdStoreTbl>)session.createQuery("from CssdStoreTbl e where e.masterSetTbl.setId="+ setId + " and  e.quantity>0 and e.expiryDate>'"+getCurrentServerDate()+"' order by e.generatedDate").list();
				if(storeList!=null && storeList.size()>0){
					
					for (CssdStoreTbl store : storeList) {
						totalStoreQty = totalStoreQty+store.getQuantity().intValue();
						if(tempQty>0){
							
							if(batchNo.equals("")){
								
								if(store.getQuantity()>tempQty){
									
									batchNo = store.getBatchNo()+"-"+tempQty;
									
								}else{
									batchNo = store.getBatchNo()+"-"+store.getQuantity();
									
								}
							}else{
								if(store.getQuantity()>tempQty){
									
									batchNo = batchNo+"\n"+store.getBatchNo()+"-"+tempQty;
									
								}else{
									batchNo = batchNo+"\n"+store.getBatchNo()+"-"+store.getQuantity();
									
								}
							}
							tempQty = tempQty-store.getQuantity().intValue();
							
						}
					}
					
					if(totalStoreQty<qty){
						batchNo = "Available Stock for this Set is "+totalStoreQty;
					}
				}
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return batchNo;
		}
		
		public Hashtable getSetList() {
			Integer emptyIntegerValue = 0;
			String emptyStringValue = "";
			Hashtable ht = null;
			try {
				ht = dao.getMasterTableIdsAndNames("setId", "setDesc",
						"MasterSetTbl", emptyStringValue, emptyIntegerValue,
						emptyStringValue, emptyIntegerValue);
			} catch (Exception e) {
				log.error(e);
			}
			return ht;
		
		}
		public ArrayList searchMaterialsForCssd(String term) {
			ArrayList list = null;
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				list = new ArrayList();
				session.beginTransaction();
				list = (ArrayList) session
						.createQuery(
								"select e.setId,e.setCode,e.setDesc,e.masterSterilizationTbl.sterlId,e.masterSterilizationTbl.sterlDesc from  MasterSetTbl e " +
								"where  ((UPPER(e.setDesc) like '%"	+ term
										+ "%') or (UPPER(e.setCode) like '%"
										+ term + "%')) ").setMaxResults(40).list();
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return list;
		}
		public ArrayList searchSendMaterials(String term) {
			ArrayList list = null;
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				list = new ArrayList();
				session.beginTransaction();
				// list =
				// (ArrayList)session.createQuery("select e.masterSetTbl.setId,e.masterSetTbl.setDesc,e.masterSetTbl.setCode,e.issuedQty,e.masterSterilizationTbl.sterlId,e.masterSterilizationTbl.sterlDesc,e.batchNo from  CssdRequestDetailsTbl e where e.status='Accepted' and ( (UPPER(e.masterSetTbl.setCode) like '%"+term+"%') or (UPPER(e.masterSetTbl.setDesc) like '%"+term+"%') ) ").setMaxResults(40).list();
				list = (ArrayList) session
						.createQuery(
								"select e.setId,e.setDesc,e.setCode,e.masterSterilizationTbl.sterlId,e.masterSterilizationTbl.sterlDesc from  MasterSetTbl e where ( (UPPER(e.setCode) like '%"
										+ term
										+ "%') or (UPPER(e.setDesc) like '%"
										+ term + "%') ) ").setMaxResults(40).list();
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return list;
		}
		//pallavi
		public Hashtable getMasterCleaning() {
			
			Hashtable ht = new Hashtable();
			try {
				ht = dao.getMasterTableIdsAndNameStr("cleaningId", "cleaningDesc","MasterCleaningTbl", "", "", "", 0);
			} catch (Exception e) {
				log.error(e);
			}
			return ht;
		}
		//pallavi
		public Hashtable getMasterIndicator() {
			
			Hashtable ht = new Hashtable();
			try {
				ht = dao.getMasterTableIdsAndNameStr("indicatorId",
						"indicatorDesc", "MasterIndicatorsTbl", "", "", "", 0);
			} catch (Exception e) {
				log.error(e);
			}
			return ht;
		}	
		public Hashtable getMasterPackaging() {
			
			Hashtable ht = new Hashtable();
			try {
				ht = dao.getMasterTableIdsAndNameStr("packId", "packDesc",
						"MasterPackagingTbl", "", "", "", 0);
			} catch (Exception e) {
				log.error(e);
			}
			return ht;
		}
		public Hashtable getMasterSterilization() {
			Integer emptyIntegerValue = 0;
			String emptyStringValue = "";
			Hashtable ht = null;
			try {
				ht = dao.getMasterTableIdsAndNames("sterlId", "sterlDesc",
						"MasterSterilizationTbl", emptyStringValue,
						emptyIntegerValue, emptyStringValue, emptyIntegerValue);
			} catch (Exception e) {

				log.error(e);
			}
			return ht;
		}
		public Long saveForLongID(Object bean) {
			Long id = null;
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				id = (Long)session.save(bean);
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				 if(session.isOpen()){session.close();}
			}
			return id;
		}

public String getCurrentRunningNumbeOfOpInvoice(int transactionId, int year, int serviceEntity,String emptyString){
		String opIvId=null;
		try{
			
			opIvId = dao.getCurrentRunningNumbeOfOpInvoice(transactionId, year, serviceEntity,emptyString);
		}catch(Exception e){ log.error(e);
		}
		return opIvId;
	}

		//Added By Divya.CH
		public Hashtable getMasterReactionType() {
			Integer emptyIntegerValue = 0;
			String emptyStringValue = "";
			Hashtable ht = null;
			try {
				ht = dao.getMasterTableIdsAndNames("reactionId", "reactionDesc",
						"MasterReactionTypeTbl", emptyStringValue,
						emptyIntegerValue, emptyStringValue, emptyIntegerValue);
			} catch (Exception e) {
				log.error(e);
			}
			return ht;
		}
		//added by DivyaCh
		public ArrayList searchComponent(String term,String componentType) {
			
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select  b.bbId,b.bbDesc from  BbComponentTbl b where (UPPER(b.bbDesc) like '%"+term+"%') " ).setMaxResults(40).list();
				
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				 if(session.isOpen()){session.close();}
			}
			return list;
		}
		public Hashtable getShelfList() {
			Integer emptyIntegerValue		=	0;
			String emptyStringValue		=	"";
			Hashtable ht 			= 	null;
			try {
				ht 					=	dao.getMasterTableIdsAndNames("shelfId","shelfDesc","MasterShelfTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
			}catch(Exception e){
				 
				log.error(e);
			}
			return ht;
		}
		public Hashtable getRefrigeratorList() {
			Integer emptyIntegerValue		=	0;
			String emptyStringValue		=	"";
			Hashtable ht 			= 	null;
			try {
				ht 					=	dao.getMasterTableIdsAndNames("fridgeId","fridgeDesc","MasterRefridgeratorTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
			}catch(Exception e){
				 
				log.error(e);
			}
			return ht;
		}
		//end Of DivyaCh
		public ArrayList searchIpdAndOpdStatusOpen(String term) {
			
			ArrayList list						=	 null;	
			Session session 			=	 HibernateUtil.getSessionFactory().openSession();
			try {
				    list						=	 new ArrayList();
					session.beginTransaction();	
					list 						=    (ArrayList)session.createQuery(" select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.episodeType in ('ipd','dac','emg','opd','proc','hlck','diag','rtd')),e.episodeId,e.episodeType,e.status,e.generatedDate from  EpisodeDetailsTbl e where e.episodeType in ('ipd','dac','emg','opd','proc','hlck','diag','rtd') and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.episodeId) like '%"+term+"%') and  e.generatedDate > today - 180 ) order by e.generatedDate desc" ).setMaxResults(40).list();
					session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		public Hashtable getEcogList() {
			
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNames("ecogId","ecogShortDesc","MasterEcogTbl","",0,"",0);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}
		public ArrayList getRoomPriceForAtidhi(Integer rateType , String serviceId){
			
			ArrayList al	= 	new ArrayList();
			try {
				al 			=	dao.getRoomPriceForAtidhi("Z010", serviceId, "", "", "", rateType, 0.0, null);
			} catch (Exception e) {
			 
			   log.error(e);
			}
			return al; 
		}
		public ArrayList searchPatientForAtidhi(String term) {
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery(" select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))," +
						" e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob," +
						" (select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId)," +
						" concat(' ',(select a.firstName from EmpDetailsTbl a where a.employeeId=e.empDetailsTbl.employeeId),concat(' ',(select b.lastName from EmpDetailsTbl b where b.employeeId=e.empDetailsTbl.employeeId)))," +
						" e.episodeId,e.episodeType,(select c.employeeId from EmpDetailsTbl c where c.employeeId=e.empDetailsTbl.employeeId) from" +
						" EpisodeDetailsTbl e where " +
						" e.patientDetailsTbl.patientId not in (select at.patientDetailsTbl.patientId from AtidhiDetailsTbl at where at.status='Open' ) and" +
						" ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')   or" +
						" (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') ) " ).setMaxResults(50).list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				 if(session.isOpen()){session.close();}
			}
			return list;
		}
		public ArrayList searchPatientForAtidhiCancel(String term,String date,String datePast) {
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery(" select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.attendName,e.totalAmt,e.atidhiBookRoomTbl.bookingId,e.atidhiBookRoomTbl.masterBedTbl.bedName,e.roomCharge,e.advancePaid,e.noDaysStay,e.generatedTime,e.atidhiBookRoomTbl.masterBedTbl.bedId,e.atidhiBookedId from AtidhiDetailsTbl e where e. generatedTime <='"+date+"'and e. generatedTime >='"+datePast+"' and  e.status='Open' and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.attendName) like '%"+term+"%')) " ).setMaxResults(40).list();	
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				 if(session.isOpen()){session.close();}
			}
			return list;
		}	
		public ArrayList searchPatientForAtidhiTransfer(String term) {
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery(" from AtidhiDetailsTbl e where e.status='Open' and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.atidhiBookRoomTbl.bookingId) like '%"+term+"%') or (UPPER(e.episodeDetailsTbl.episodeId) like '%"+term+"%') or (UPPER(e.attendName) like '%"+term+"%')) " ).setMaxResults(40).list();	
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				 if(session.isOpen()){session.close();}
			}
			return list;
		}	
	/**
	 * @author rajababu
	 * @param id
	 * @return list
	 */
	public ArrayList atidhiAvailableFloorsList(Integer id){
		ArrayList list				=	new ArrayList();
		try{
			list					=	dao.atidhiAvailableFloorsList(id);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}	
	public String getRoomDetails(String patientId,String payer,String payerTarrif,String customerGrp,Double interPatCat) {
	
		String bedValue = 	"";
		try {
			bedValue 	=	dao.getRoomDetails(patientId);
		} catch (Exception e) {
			log.error(e);
		}
		return bedValue;
	}
//Starts for Laundry
		
		public Hashtable getLaundrySetList() {
			Integer emptyIntegerValue = 0;
			String emptyStringValue = "";
			Hashtable ht = null;
			try {
				ht = dao.getMasterTableIdsAndNames("setId", "setDesc",
						"MasterLaundrySetTbl", emptyStringValue, emptyIntegerValue,
						emptyStringValue, emptyIntegerValue);
			} catch (Exception e) {
				log.error(e);
			}
			return ht;
		
		}
		
		
		public Hashtable getDischargeDescList() {
			Integer emptyIntegerValue = 0;
			String emptyStringValue = "";
			Hashtable ht = null;
			try {
				ht = dao.getMasterTableIdsAndNames("disSummaryId", "discDesc",
						"MasterDischargeSummaryTbl", emptyStringValue, emptyIntegerValue,
						emptyStringValue, emptyIntegerValue);
			} catch (Exception e) {
				log.error(e);
			}
			return ht;
		
		}
		public String getmedStatus(String patientId,String episodeId) {
			
				String medStatus = 	"";
				try {
					medStatus 	=	dao.getmedStatus(patientId,episodeId);
				} catch (Exception e) {
					log.error(e);
				}
				return medStatus;
			}	
	
		
//For LaundryMaterials Autocomplete itemsDesc
		
		public ArrayList searchMaterialsForLaundry(String term,Integer storeId) {
			
			ArrayList list = null;
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				list = new ArrayList();
				session.beginTransaction();
				
				list = (ArrayList) session
						.createQuery(
								"select e.masterLaundryItemTbl.itemId,e.masterLaundryItemTbl.itemCode,e.masterLaundryItemTbl.itemDesc,e.masterLaundrySetTbl.setDesc,e.masterLaundrySetTbl.setCode,e.quantity,e.masterLaundrySetTbl.setId from LaundryInventoryTbl  e " +
								"where  ((UPPER(e.masterLaundryItemTbl.itemDesc) like '%"	+ term
										+ "%') or (UPPER(e.masterLaundryItemTbl.itemCode) like '%"
										+ term + "%')) and e.quantity>0 and e.masterStoreTbl.storeId="+storeId ).setMaxResults(40).list();
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return list;
		}
//For LaundryMaterials Autocomplete setsDesc
		
		public ArrayList searchMaterialsForLaundrySet(String term) {
			ArrayList list = null;
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				list = new ArrayList();
				session.beginTransaction();
				list = (ArrayList) session
						.createQuery(
								"select e.setDesc,e.setCode,e.setId from  MasterLaundrySetTbl e " +
								"where  ((UPPER(e.setDesc) like '%"	+ term
										+ "%') or (UPPER(e.setCode) like '%"
										+ term + "%')) ").setMaxResults(40).list();
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return list;
		}
		
		
	//For Fetch Laundry Item	
		public ArrayList getLaundryMaterialForRequest(Long id,Integer storeId) {
			ArrayList list = null;
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				list = new ArrayList();
				session.beginTransaction();
				
				list = (ArrayList) session
						.createQuery(
								"select e.masterLaundryItemTbl.itemId,e.masterLaundryItemTbl.itemCode,e.masterLaundryItemTbl.itemDesc,e.masterLaundrySetTbl.setDesc,e.masterLaundrySetTbl.setCode,e.quantity,e.masterLaundrySetTbl.setId from  LaundryInventoryTbl e " +
										"where e.quantity>0 and e.masterLaundryItemTbl.itemId="+id+"and e.masterStoreTbl.storeId="+storeId ).setMaxResults(1).list();
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return list;
		}
		
	//For Fetch Laundry Set
		public ArrayList searchLaundryMaterialsForSet(Long setId,String setCode ){
			ArrayList list=null;
			Session session=HibernateUtil.getSessionFactory().openSession();
			try{
				list=new ArrayList();
				session.beginTransaction();
				StringBuffer query=new StringBuffer("select e.itemId,e.itemCode,e.itemDesc,e.masterLaundrySetTbl.setDesc,e.masterLaundrySetTbl.setCode,e.quantity,e.masterLaundrySetTbl.setId from  MasterLaundryItemTbl e "+
						"where e.masterLaundrySetTbl.setId="+setId +" or e.masterLaundrySetTbl.setCode="+ setCode );
				list=(ArrayList)session.createQuery(query.toString()).list();
				session.beginTransaction().commit();
				
			}catch(Exception e){
				
			}
			return list;
		}
	/*
	 Nuclear Medicine Started
	 
	 */
		
	public Hashtable getNuclearMedicineTestName(){
		
		
		Integer emptyIntegerValue=0;
		String emptyStringValue="";
		Hashtable ht			=null;
		try{
			ht=dao.getNMMasterTableIdsAndNamesForGroupBy("materialServiceSpId","materialDesc" ,"MsMatServiceHeaderSpTbl", "masterMaterialGroupSpTbl.materialGroupSpId", 216, emptyStringValue, emptyIntegerValue);
		}catch(Exception e){
			log.error(e);
		}
		
		return ht;
		
		
	}
	
	public Hashtable getNMDepartmentList() {
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNameStrLike("deptId","departmentDesc","MasterDepartmentTbl","departmentCode", "SS0056",emptyStringValue,emptyIntegerValue);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}

	//Added for Company details dropdown in registrtn.
	public Hashtable getMsCustomerSpTblList() {
		Hashtable ht 			= 	null;
		try {
				ht 					=	dao.getMsCustomerSpTblList("customerSpCode","name1","MsCustomerSpTbl","",0,"",0);	
		}catch(Exception e){
				log.error(e);
		}
		return ht;
		}
	
	//Added By Dharani CH
	public ArrayList searchServicesForBloodBankForComponents(String term,String bloodGroupId) {
		ArrayList list  =  null;
		Session session  = HibernateUtil.getSessionFactory().openSession();
		try {
			list = new ArrayList();
			session.beginTransaction();	
			list = (ArrayList)session.createQuery("select m.msMatServiceHeaderSpTbl.materialServiceSpId,m.msMatServiceHeaderSpTbl.materialDesc from MasterTestTbl m where m.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId='19' and m.msMatServiceHeaderSpTbl.deleteFlag='0' and m.masterBloodGroupTbl.bloodGroupId='"+bloodGroupId+"'  and ((UPPER(m.msMatServiceHeaderSpTbl.materialDesc) like '%"+term+"%') or (UPPER(m.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+term+"%') or (UPPER(m.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  )  ").list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	//Added By Pallavi
	public ArrayList searchRTDPackages(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			  list 						  =    (ArrayList)session.createQuery("select m.msMatServiceHeaderSpTbl.materialServiceSpId,m.msMatServiceHeaderSpTbl.materialDesc,m.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpId,(select max(mm.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpDesc) from RtdPackageHdrTbl mm where mm.msMatServiceHeaderSpTbl.materialServiceSpId=m.msMatServiceHeaderSpTbl.materialServiceSpId),m.msMatServiceHeaderSpTbl.masterDepartmentTbl.deptId,m.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc,m.validityFrom,m.validityTo,m.rtdPackageHdrId from RtdPackageHdrTbl m where m.msMatServiceHeaderSpTbl.deleteFlag='0' and ((UPPER(m.msMatServiceHeaderSpTbl.materialDesc) like '%"+term+"%') or (UPPER(m.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+term+"%') or (UPPER(m.msMatServiceHeaderSpTbl.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m.msMatServiceHeaderSpTbl.masterDepartmentTbl.departmentDesc) like '%"+term+"%'))").setMaxResults(40).list();
			session.getTransaction().commit();
			
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
	public ArrayList searchPayerOFPatientForRtd(String term) {
		
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			//list 						=    (ArrayList)session.createQuery(" from  EpisodePayerPlanTbl e where e.activePayer='1'  and e.episodeDetailsTbl.episodeType in ('ipd','dac') and  e.episodeDetailsTbl.status='open'  and ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+term+"%')   or (UPPER(e.patientDetailsTbl.dob) like '%"+term+"%')   or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%')) " ).setMaxResults(40).list();
			list 						=    (ArrayList)session.createQuery(" select e.patientDetailsTbl.patientId,e.episodeDetailsTbl.episodeId,e.msCustomerSpTbl.customerSpCode,e.msCustomerSpTblByTariff.customerSpCode,e.msCustomerSpTbl.msCustAcctGrpSpTbl.custAcctGrpSpCode,e.masterRateTypeTbl.rateTypeDesc,e.masterRateTypeTbl.rateTypeId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterInterPatCategoryTbl.interPatCategoryPer,e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId ) from  EpisodePayerPlanTbl e where e.activePayer='1'  and e.episodeDetailsTbl.episodeType in ('rtd') and  e.episodeDetailsTbl.status='open'  and ((UPPER(e.episodeDetailsTbl.episodeId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+term+"%')  ) " ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	public ArrayList<RtdPackageHdrCustTbl> getRtdPackagesByPayerandRateTypeForAssign(String payer,String payerTarrif,String ratetype,String term) {
		ArrayList ht	= 	new ArrayList();
		try {
			ht 			=	dao.getRtdPackagesByPayerandRateTypeForAssign(payer,payerTarrif,ratetype,term);
		} catch (Exception e) {
			log.error(e);
		}
		return ht; 
	}
	
public ArrayList searchOTServicesForRTDPackage(String term) {
	ArrayList list						  =	   null;
	Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
	try {
		  list						  =	   new ArrayList();
		  session.beginTransaction();
		  list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc from MsMatServiceHeaderSpTbl m where m.masterBillHeadsTbl.billHeadsCode='Z4' and m.deleteFlag='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or  (UPPER(m.materialServiceSpId) like '%"+term+"%') ) ").setMaxResults(40).list();
		  session.getTransaction().commit();	
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
		if(session.isOpen()){session.close();}
	}		
	return list;		
}
	//for athidhi by suresh
	public Hashtable getFloorListwithoutAthidi() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNamesWithNotInConditon("floorId","floorDesc","MasterFloorTbl","masterBuildingTbl.buildingId","1006","",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
   
	//Added By Dharani
	
	public Hashtable getMaterialSPListForRTSOnly() {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNameStr("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl","mtposMara","LEIS","masterMaterialGroupSpTbl.materialGroupSpId",17);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public Hashtable getRateTypeListForRtd() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNamesForRtd("rateTypeId","rateTypeDesc","MasterRateTypeTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	// ***added by Sunayana Mehar ***
	public Hashtable getRejectedId() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNameStr("rejectionId","rejectionReason","LabSampleRejReasonTbl","","","",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	// ***added by Venky ***
		public Hashtable getNMRejectionId() {
			
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNameStr("rejectionId","rejectionReason","NuclearMedRejReasonTble","","","",0);
			} catch (Exception e) {
			 
			   log.error(e);
			}
			return ht; 
		}
	public ArrayList searchOpenAndClosedRtdEpisode(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId),e.episodeId,e.episodeType,e.status,e.generatedDate from  EpisodeDetailsTbl e where (UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"+term+"%') or ((e.patientDetailsTbl.mobile) like '%"+term+"%')) and  e.episodeType in ('rtd') " ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	//Start Of Indent
		public ArrayList searchMaterialsForIndent(String term) {
			ArrayList list				=	 null;	
			Session session 			=	 HibernateUtil.getSessionFactory().openSession();
			try {
				    list						=	 new ArrayList();
					session.beginTransaction();	
					list 						=    (ArrayList)session.createQuery("select e.materialServiceSpId,e.materialDesc,e.msMaterialTypeSpTbl.materialTypeSpId from  MsMatServiceHeaderSpTbl e where (e.mtposMara in ('LEIS','NORM','ZER1','ZLEI','ZCON','ZACO','ZAPH','ZLBI','ZLGN','ZLHE','ZLHI','ZLMI','ZLPL','ZPHA','ZGEN','ZLBB','ZDSP') and e.deleteFlag='0' and e.isStockable='1') and ((UPPER(e.materialDesc) like '%"+term+"%') or (UPPER(e.materialServiceSpId) like '%"+term+"%') or (UPPER(e.basicMaterialDesc) like '%"+term+"%')) ").setMaxResults(40).list();
			        session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		//added by sagar for indent store
		public ArrayList searchMaterialsForStoreToStore(String storeId,String term) {
			ArrayList list				=	 null;	
			Session session 			=	 HibernateUtil.getSessionFactory().openSession();
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			Utility 	util					=	Utility.getInstance();
			SimpleDateFormat sdf	            =	new SimpleDateFormat(util.getDateFormat());
			 
			try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select e.materialServiceSpId,e.materialDesc,e.msMaterialTypeSpTbl.materialTypeSpId,(select sum(inv.quantity) from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId=e.materialServiceSpId and inv.masterStoreTbl.storeId="+storeId+" and inv.expDate >= '"+sdf.format(resultdate)+"') from  MsMatServiceHeaderSpTbl e where (e.mtposMara in ('LEIS','NORM','ZER1','ZLEI','ZCON','ZACO','ZAPH','ZLBI','ZLGN','ZLHE','ZLHI','ZLMI','ZLPL','ZPHA','ZGEN','ZLBB','ZDSP') and e.deleteFlag='0' and e.isStockable='1')  and ((UPPER(e.materialDesc) like '%"+term+"%') or (UPPER(e.materialServiceSpId) like '%"+term+"%') or (UPPER(e.basicMaterialDesc) like '%"+term+"%')) order by col_3_0_ desc").setMaxResults(40).list();
		        session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		public Hashtable getFromStores() {
			
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNameStr("fromStoreId","storeDesc","MasterFromStoreTbl","","","",0);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}
		
		public Integer getTotalQty(String matId,String batchNo,String storeId){
			
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			int ihbean	=	0;
			try {
				session.beginTransaction();
				Object obj								=	(Object)session.createQuery("select inv.quantity from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and inv.batchNo='"+batchNo+"' and inv.masterStoreTbl.storeId='"+storeId+"'").uniqueResult();
				if(obj!=null && !obj.toString().equals("")){
					ihbean	=	Integer.parseInt(obj.toString());
				}
				session.getTransaction().commit();
			}catch (Exception e) {	
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
		    }
			return ihbean;
		}
		
		//for autocomplete manager
		public ArrayList searchStatusOpenForIp(String term) {
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.status='open'),e.episodeId,e.episodeType,e.status,e.generatedDate,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc from  EpisodeDetailsTbl e where ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%')) and status='open' and e.episodeType in ('ipd','dac') order by e.generatedDate" ).setMaxResults(40).list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		//added by rajababu
		public Hashtable getFloorWithOutAtidhiList() {
			
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNamesWithOutAtidhi("floorId","floorDesc","MasterFloorTbl","",0,"",0);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}
		//Added by Vittal
public Hashtable getFloorWithOutAtidhiList(Integer locId) {
			
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNamesWithOutAtidhi("floorId","floorDesc","MasterFloorTbl","masterLoctionTbl.locationId",locId,"",0);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}
		public ArrayList searchOpenEpisodeNotInRtdForPayment(String term) {
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.status='open'),e.episodeId,e.episodeType,e.status,e.generatedDate,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc from  EpisodeDetailsTbl e where ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%')) and status='open' and e.episodeType NOT IN ('rtd') and e.generatedDate > today - 200 order by e.generatedDate" ).setMaxResults(40).list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		public String searchExistedBed(String patientId) {
			
			String bedName = 	"";
			try {
				bedName 	=	dao.getRoomName(patientId);
			} catch (Exception e) {
				log.error(e);
			}
			return bedName;
		}
		
		//Start Of Indent and General Order Methods after fixing all issues from Ikrish--Added by Sandeep
		/**
		 * @param patientId
		 * @return List
		 * @ Author Dharani.CH
		 */
		public ArrayList searchMaterialsForConsumption(String patientId,String storeId,String frmDate,String toDate,String matId,String checkValue) {
			
			ArrayList list	=	new ArrayList();
			try {
				list 	=	dao.searchMaterialsForConsumption(patientId,storeId,frmDate,toDate,matId,checkValue);
			} catch (Exception e) {
				log.error(e);
			}
			return list;
		}
		//Added For GeneralOrder
		/**
		 * @param term
		 * @return List
		 * @ Author Dharani.CH
		 */
		public ArrayList searchProceduresForIndentGeneralOrder(String term) {
			ArrayList list				=	 null;	
			Session session 			=	 HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select e.materialServiceSpId,e.materialDesc,e.msMaterialTypeSpTbl.materialTypeSpId from  MsMatServiceHeaderSpTbl e where e.masterBillHeadsTbl.billHeadsId=9 and e.deleteFlag='0' and ((UPPER(e.materialDesc) like '%"+term+"%') or (UPPER(e.materialServiceSpId) like '%"+term+"%') or (UPPER(e.basicMaterialDesc) like '%"+term+"%')) ").setMaxResults(40).list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		/**
		 * @param patientId
		 * @return List
		 * @ Author Dharani.CH
		 */
		public ArrayList searchMaterialsForSaleForGOReturn(String patientId,String fdate,String tdate,String id,String matId,String checkValue) {
			
			ArrayList list	=	new ArrayList();
			try {
				list 	=	dao.searchMaterialsForSaleForGOReturn(patientId,fdate,tdate,id,matId,checkValue);
			} catch (Exception e) {
				 
				log.error(e);
			}
			return list;
		}
		//start divya
		public ArrayList getIndentMaterialDetailsForStoS(String materialId,String storeId) {
			ArrayList list = null;
			Session session = HibernateUtil.getSessionFactory().openSession(); 
			
			SimpleDateFormat sdf 	= 	new SimpleDateFormat("yyyy-MM-dd");
			Date date = new Date();
			try {
				list = new ArrayList();
				session.beginTransaction();
				
				list = (ArrayList) session.createQuery(" select i.msMatServiceHeaderSpTbl.materialServiceSpId,"
						+ "i.msMatServiceHeaderSpTbl.materialDesc,"
						+ "i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc,"
						+ "i.masterLocationTbl.locationId,"
						+ "sum(i.quantity)"
						+ "from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.masterStoreTbl.storeId='"+storeId+"' and i.expDate >'"+sdf.format(date) +"' and i.quantity>0  "
						+ "group by i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitDesc,i.masterLocationTbl.locationId ").list();
				
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return list;
		}
		public Hashtable getFromStore() {
			
			Hashtable ht	= 	new Hashtable();
			try {
				Byte cStore =0;
				ht 			=	dao.getFromStore("storeId","storeDesc","MasterStoreTbl","centeralStore",cStore);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}
		
			public Hashtable getFromStoreBasedOnLoc(Integer locId) {
			
			Hashtable ht	= 	new Hashtable();
			try {
				//ht 			=	dao.getMasterTableIdsAndNameStr("storeId","storeDesc","MasterStoreTbl","","","",0);
				Byte cStore =0;
				ht 			=	dao.getFromStoreBasedOnLoc("storeId","storeDesc","MasterStoreTbl","centeralStore",cStore,locId);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}
		public ArrayList<DrugsVo> getDrugsMasterForBatchNumbers(String id, String locationCode,String storeId) {
			ArrayList<DrugsVo> drugsList = new ArrayList<DrugsVo>();
			ArrayList<InventoryBatchTbl> inventoryBatchList = null;
			DrugsVo vo = null;
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				inventoryBatchList = (ArrayList<InventoryBatchTbl>) session.createQuery("from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+ id+ "' and inv.masterLocationTbl.locationCode='"+ locationCode+ "' and inv.masterStoreTbl.storeId='"+ storeId+ "' and inv.expDate >='"+ getCurrentServerDate()+ "' and inv.quantity > 0 order by  expDate").list();
				
				if (inventoryBatchList != null && inventoryBatchList.size() > 0) {
					for (InventoryBatchTbl inventoryBatchTbl : inventoryBatchList) {
						GoodsReceiveItemTbl goodsReceive = (GoodsReceiveItemTbl) session.createQuery("from GoodsReceiveItemTbl gr where gr.batchNo='"+ inventoryBatchTbl.getBatchNo()+ "' and gr.msMatServiceHeaderSpTbl.materialServiceSpId='"+ id+ "' order by gr.goodsReceiveHeaderTbl.generatedTime desc ").setMaxResults(1).uniqueResult();
							vo = new DrugsVo();
							if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl() != null) {
								vo.setMaterialNo(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
							}
							if(inventoryBatchTbl.getBatchNo()!=null){
								vo.setBatchNo(inventoryBatchTbl.getBatchNo());
							}
							if(inventoryBatchTbl.getMrp()!=null){
								vo.setPrice(String.valueOf(inventoryBatchTbl.getMrp()));
							}
							if(inventoryBatchTbl.getQuantity()!=null){
								
								vo.setQuantity(Double.valueOf(inventoryBatchTbl.getQuantity()));
							}
							if(inventoryBatchTbl.getMaterialDocumentId()!=null){
								vo.setMaterialDocumentId(inventoryBatchTbl.getMaterialDocumentId());
							}
							if(inventoryBatchTbl.getMasterLocationTbl()!=null){
								vo.setPlant(inventoryBatchTbl.getMasterLocationTbl().getLocationId().toString());
							}
							if(inventoryBatchTbl.getMasterStoreTbl()!=null){
								vo.setStorageLoc(inventoryBatchTbl.getMasterStoreTbl().getStoreId().toString());
							}
							if(inventoryBatchTbl.getExpDate()!=null){
								vo.setExpDate(new SimpleDateFormat("dd/MM/yyyy").format(inventoryBatchTbl.getExpDate()));
							}
							if(inventoryBatchTbl.getProductionDate()!=null){
								vo.setMfgDate(new SimpleDateFormat("dd/MM/yyyy").format(inventoryBatchTbl.getProductionDate()));
							}
							if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl() != null) {
								vo.setGenericName(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
							}
							if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMasterBaseUnitTbl() != null) {
								vo.setUom(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMasterBaseUnitTbl().getBaseUnitDesc());
							}
							vo.setVatPer("");
							//cgst
							if(goodsReceive!=null && goodsReceive.getCgstpercentage()!=null && !goodsReceive.getCgstpercentage().equals("")){
								vo.setCgstId(goodsReceive.getCgstpercentage().getGstTaxId());
								vo.setCgstPer(goodsReceive.getCgstpercentage().getTaxRate());
							}
							//sgst
							if(goodsReceive!=null && goodsReceive.getSgstpercentage()!=null && !goodsReceive.getSgstpercentage().equals("")){
								vo.setSgstId(goodsReceive.getSgstpercentage().getGstTaxId());
								vo.setSgstPer(goodsReceive.getSgstpercentage().getTaxRate());
							}
							//igst
							if(goodsReceive!=null && goodsReceive.getIgstpercentage()!=null && !goodsReceive.getIgstpercentage().equals("")){
								vo.setIgstId(goodsReceive.getIgstpercentage().getGstTaxId());
								vo.setIgstPer(goodsReceive.getIgstpercentage().getTaxRate());
							}
							drugsList.add(vo);
					}
				}
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return drugsList;
		}
		//end divya
		
		
		
		//Added For Indent
		
		public ArrayList searchMaterialId(String term) {
				ArrayList list = null;
				Session session = HibernateUtil.getSessionFactory().openSession();
				try {
					list = new ArrayList();
					session.beginTransaction();
					list = (ArrayList) session.createQuery(" select e.materialServiceSpId from MsMatServiceHeaderSpTbl e ").setMaxResults(40).list();
				} catch (Exception e) {
					printStackTraceMessage(e);
					log.error(e);
					session.getTransaction().rollback();
				} finally {
					if (session.isOpen()) {
						session.close();
					}
				}
				return list;
			}
			
		
		// Auto Complete manager For Return ID by Pallavi
		public ArrayList searchReturnId(String term) {
			ArrayList list = null;
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				list = new ArrayList();
				session.beginTransaction();
				list = (ArrayList) session.createQuery(" select i.returnHeaderId from StockReturnHeaderTbl i ").setMaxResults(40).list();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return list;
		}
		// Auto Complete manager For Indent ID by Pallavi
		public ArrayList searchIndentId(String term) {
			ArrayList list = null;
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				list = new ArrayList();
				session.beginTransaction();
				list = (ArrayList) session.createQuery(" select i.indentHeaderId from IndentHeaderTbl i where (UPPER(i.indentHeaderId) like '%"+ term + "%')").setMaxResults(40).list();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return list;
		}
		public Object getObjectForIndent(String tblName, String columnName,
			String id, int ids, long lId) {
			
			Object list = new Object();
			try {
				list = dao.getObjectForIndent(tblName, columnName, id, ids, lId);
			} catch (Exception e) {
		
				log.error(e);
			}
			return list;
		}
		public ArrayList getIndentMaterialDetails(String materialId,String storeId) {
			ArrayList list = null;
			Session session = HibernateUtil.getSessionFactory().openSession(); 
			try {
				list = new ArrayList();
				session.beginTransaction();
				list = (ArrayList) session.createQuery(" select i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,i.batchNo,i.masterUomTbl.uomId,i.masterLocationTbl.locationId,i.quantity from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.masterStoreTbl.storeId="+storeId ).list();
				
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return list;
		}
		
		public Hashtable getToStore() {
			
			Hashtable ht	= 	new Hashtable();
			try {
				Byte cStore =1;
				ht 			=	dao.getToStore("storeId","storeDesc","MasterStoreTbl","centeralStore",cStore);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}
		
		public String approveStockReturn(ArrayList list,String storeId){
			
			boolean save	=	false;
			int totalOrderQty	=	0;
			String indentClearenceNo =	"";
			try{
		        for(int i=0;i<list.size();i++){
		        	
		        	StockReturnItemTbl	bean	=	(StockReturnItemTbl)list.get(i);
		        	totalOrderQty		=	getTotalQty(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNo(),bean.getExpiryDate(),bean.getMrp(),storeId);
		        	long updatedQty		=	totalOrderQty-(bean.getReturnQuantity());
		        	if(i<=list.size()){
		        		save	=	dao.stockIssue(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNo(),bean.getReturnQuantity(),storeId,updatedQty,bean.getExpiryDate());
		        		
		        	}
		        }
		        
		        if(save==true){
		        	 
		        	 indentClearenceNo	=	"Success";
		        }else{
		        	indentClearenceNo	=	"Failure";
		        }
		    }catch(Exception e){
		    	printStackTraceMessage(e);
				log.error(e);
			}
			return indentClearenceNo;
		}
		public String approveIndent(ArrayList list,String storeId,String genBy,String date,String dateTime,int serviceEntityId){
			
			boolean save					=	false;
			int QuantityOnHand				=	0;
			String indentClearenceNo		=	"";
			boolean checkBatchAvailable		=	false;
			InventoryBatchTbl invBatchTbl	=	null;
			MasterLocationTbl locationTbl	=	null;
			MasterStoreTbl	storeTbl		=	null;
			MsMatServiceHeaderSpTbl	msmatTbl=   null;
			MasterUomTbl	uomTbl			=	null;
			SimpleDateFormat sd				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sd1			=	new SimpleDateFormat("dd/MM/yyyy");
			boolean	invBatchTblFlag			=	false;
			String id 						=	null;
			int year 						=	Calendar.getInstance().get(Calendar.YEAR);
			try{
		        for(int i=0;i<list.size();i++){
		        	IndentIssueItemTbl	bean	=	(IndentIssueItemTbl)list.get(i);
		        	QuantityOnHand		=	getTotalQty(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNum(),bean.getExpiryDate(),bean.getMrp(),storeId);
		        	
		        	long updatedQty		=	QuantityOnHand+(bean.getTotalissueQty());
		        	
		        	if(i<=list.size()){
		        		checkBatchAvailable				=	dao.checkAKBatchAvailability(bean,storeId);
		        		
		        		if(!checkBatchAvailable){
		        			id 							=	dao.getCurrentRunningAndUpdateNumberGrnOthers(2532,year,serviceEntityId,"");
		        			
		        			invBatchTbl	= 	new InventoryBatchTbl();
		        			invBatchTbl.setMaterialDocumentId(id);
		        			invBatchTbl.setBatchNo(bean.getBatchNum());
		        			invBatchTbl.setProductionDate(bean.getMfgDate());
		        			
		        			invBatchTbl.setQuantity(Integer.parseInt(bean.getIssueQty().toString()));
		        			invBatchTbl.setExpDate(bean.getExpiryDate());
		        			invBatchTbl.setIssueQuantity(0);
		        			locationTbl	=	new MasterLocationTbl();
		        			
		        			if(bean.getMsMatServiceHeaderSpTbl()!=null){
		        				msmatTbl	=	new MsMatServiceHeaderSpTbl();
			        			msmatTbl.setMaterialServiceSpId(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
		        				
		        			}
		        			invBatchTbl.setMsMatServiceHeaderSpTbl(msmatTbl);
		        			locationTbl.setLocationId(Integer.parseInt(bean.getPlant().toString().trim()));
		        			invBatchTbl.setMasterLocationTbl(locationTbl);
		        			storeTbl	=	new MasterStoreTbl();
		        			storeTbl.setStoreId(Integer.parseInt(storeId));
		        			invBatchTbl.setMasterStoreTbl(storeTbl);
		        			invBatchTbl.setMrp(bean.getMrp());
		        			uomTbl	=	new MasterUomTbl();
		        			uomTbl.setUomId(Integer.parseInt(bean.getUom().toString().trim()));
		        			invBatchTbl.setMasterUomTbl(uomTbl);
		        			invBatchTbl.setGeneratedBy(genBy);
		        			invBatchTbl.setGeneratedDate(sd1.parse(date));
		        			invBatchTbl.setProductionDate(sd1.parse(date));
		        			invBatchTbl.setGeneratedTime(sd.parse(dateTime));
		        			invBatchTbl.setIsSale((byte)0);
		        			if(bean.getExpiryDate()!=null){
		        				invBatchTbl.setExpDate(bean.getExpiryDate());
		        				
		        			}
		        			invBatchTblFlag =		save(invBatchTbl);
		        			
		        			
		        			if(invBatchTblFlag){
		        				indentClearenceNo	=	"Success";
		        			}
		        		}else{
		        			save	=	dao.stockIssue(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNum(),bean.getIssueQty(),storeId,updatedQty,bean.getExpiryDate());
		        			
		        			if(save){
			        			indentClearenceNo	=	"Success";
			        		}
		        		}
		        	}
			        
		        }
		    }catch(Exception e){
		    	printStackTraceMessage(e);
				log.error(e);
			}
			return indentClearenceNo;
		}
		//
		public String disApproveIndent(ArrayList list,String storeId){
			
			boolean save		=	false;
			int QuantityOnHand	=	0;
			String indentClearenceNo =	"";
			try{
		        for(int i=0;i<list.size();i++){
		        	IndentIssueItemTbl	bean	=	(IndentIssueItemTbl)list.get(i);
		        	QuantityOnHand		=	getTotalQty(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNum(),bean.getExpiryDate(),bean.getMrp(),storeId);
		        	
		        	long updatedQty		=	QuantityOnHand+(bean.getTotalissueQty());
		        	
		        	if(i<=list.size()){
		        		save	=	dao.stockIssue(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNum(),bean.getTotalissueQty(),storeId,updatedQty,bean.getExpiryDate());
		        		
		        	}
			        
		        }
		        if(save==true){
		        	 
		        	 indentClearenceNo	=	"Success";
		        }else{
		        	indentClearenceNo	=	"Failure";
		        }
		    }catch(Exception e){
		    	printStackTraceMessage(e);
				log.error(e);
			}
			return indentClearenceNo;
		}
		//IssueIndent
		public String issueIndent(ArrayList list,String storeId,String genBy,String date,String dateTime,int serviceEntityId){
			boolean save						=	false;
			boolean checkAvailable				=	false;
			int totalOrderQty					=	0;
			long totalIssuedQty					=	0;
			long pendingQty						=	0;
			String indentClearenceNo 			=	"Failure";
			try{
		        for(int i=0;i<list.size();i++){
		        	IndentIssueItemTbl	bean	=	(IndentIssueItemTbl)list.get(i);
		        	checkAvailable				=	checkAKAvailability(bean,storeId);
		        	if(checkAvailable){
		        		totalIssuedQty			=	getIssuedQty(bean.getIndentItemTbl().getIndentItemId(),bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNum());
		        		
		        		pendingQty	=	bean.getRequestQty()-totalIssuedQty;
		        		
		        		if(totalIssuedQty==bean.getRequestQty()){
		        			indentClearenceNo	=	"Failure Because of Already Quantity Issued";
		        		}else if(totalIssuedQty<bean.getRequestQty()){
		        			
		        			if(bean.getIssueQty()<=pendingQty){
		        				totalOrderQty		=	getTotalQty(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNum(),bean.getExpiryDate(),bean.getMrp(),storeId);
					        	
					        	long updatedQty		=	totalOrderQty-(bean.getIssueQty());
					        	
					        	if(i<=list.size()){
					        		save	=	dao.stockIssue(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNum(),bean.getIssueQty(),storeId,updatedQty,bean.getExpiryDate());
					        		
					        	}
						        
		        			}else{
		        				indentClearenceNo	=	"Fail Due To Issued Qty Should Be Less Than Reqested Qty";
		        			}
		        		}
		        	}else{
			        	totalOrderQty		=	getTotalQty(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNum(),bean.getExpiryDate(),bean.getMrp(),storeId);
			        	
			        	long updatedQty		=	totalOrderQty-(bean.getIssueQty());
			        	
			        	if(i<=list.size()){
			        		save	=	dao.stockIssue(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNum(),bean.getIssueQty(),storeId,updatedQty,bean.getExpiryDate());
			        		
			        	}
		        	}
		        }
		        if(save==true){
		        	 
		        	 indentClearenceNo	=	"Success";
		        }
		    }catch(Exception e){
		    	printStackTraceMessage(e);
				log.error(e);
			}
			return indentClearenceNo;
		}
		public String updateReturnsReceive(ArrayList list,String storeId){
			
			boolean save		=	false;
			int QuantityOnHand	=	0;
			String indentClearenceNo =	"";
			try{
				
		        for(int i=0;i<list.size();i++){
		        	
		        	StockReturnItemTbl	bean	=	(StockReturnItemTbl)list.get(i);
		        	QuantityOnHand		=	getTotalQty(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNo(),bean.getExpiryDate(),bean.getMrp(),storeId);
		        	
		        	long updatedQty		=	QuantityOnHand+(bean.getRecievedQty());
		        	
		        	if(i<=list.size()){
		        		save	=	dao.stockIssue(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNo(),bean.getRecievedQty(),storeId,updatedQty,bean.getExpiryDate());
		        		
		        	}
		        	
		        }
		        
		        if(save==true){
		        	 
		        	 indentClearenceNo	=	"Success";
		        }else{
		        	indentClearenceNo	=	"Failure";
		        }
		    }catch(Exception e){
		    	printStackTraceMessage(e);
				log.error(e);
			}
			return indentClearenceNo;
		}
		
		public String issueIndentForStoreTransfer(ArrayList list,String storeId){
			
			boolean save	=	false;
			int totalOrderQty	=	0;
			String indentClearenceNo =	"";
			try{
		        
		        for(int i=0;i<list.size();i++){
		        	
		        	MaterialTransferIssueItemTbl	bean	=	(MaterialTransferIssueItemTbl)list.get(i);
		        	totalOrderQty		=	getTotalQty(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNo(),bean.getExpiryDate(),bean.getMrp(),storeId);
		        	
		        	long updatedQty		=	totalOrderQty-(bean.getIssuedQty());
		        	
		        	if(i<=list.size()){
		        		save	=	dao.stockIssue(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNo(),bean.getIssuedQty(),storeId,updatedQty,bean.getExpiryDate());
		        		
		        	}
			        
		        }
		        if(save==true){
		        	 indentClearenceNo	=	"Success";
		        }else{
		        	indentClearenceNo	=	"Failure";
		        }
		    }catch(Exception e){
		    	printStackTraceMessage(e);
				log.error(e);
			}
			return indentClearenceNo;
		}
		public String ackIndentForStoreTransfer(ArrayList list,String storeId,String genBy,String date,String dateTime,int serviceEntityId){
			
			boolean save					=	false;
			int totalOrderQty				=	0;
			String indentClearenceNo		=	"Failure";
			boolean checkBatchAvailable		=	false;
			InventoryBatchTbl invBatchTbl	=	null;
			MasterLocationTbl locationTbl	=	null;
			MasterStoreTbl	storeTbl		=	null;
			MsMatServiceHeaderSpTbl	msmatTbl=   null;
			MasterUomTbl	uomTbl			=	null;
			SimpleDateFormat sd				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sd1			=	new SimpleDateFormat("dd/MM/yyyy");
			boolean	invBatchTblFlag			=	false;
			String id 						=	null;
			int year 						=	Calendar.getInstance().get(Calendar.YEAR);
			try{
		        for(int i=0;i<list.size();i++){
		        	
		        	MaterialTransferIssueItemTbl	bean	=	(MaterialTransferIssueItemTbl)list.get(i);
		        	totalOrderQty		=	getTotalQty(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNo(),bean.getExpiryDate(),bean.getMrp(),storeId);
		        	
		        	long updatedQty		=	totalOrderQty+(bean.getIssuedQty());
		        	
		        	if(i<=list.size()){
		        		checkBatchAvailable				=	dao.checkAKBatchAvailabilityForStoreToStore(bean,storeId);
		        		if(!checkBatchAvailable){
		        			id = dao.getCurrentRunningAndUpdateNumberGrnOthers(2532,year,serviceEntityId,""); //2532 -- GDIN
		        			
		        			invBatchTbl	= 	new InventoryBatchTbl();
		        			invBatchTbl.setMaterialDocumentId(id);
		        			invBatchTbl.setBatchNo(bean.getBatchNo());
		        			invBatchTbl.setProductionDate(bean.getMfgDate());
		        			
		        			invBatchTbl.setQuantity(Integer.parseInt(bean.getIssuedQty().toString()));
		        			invBatchTbl.setExpDate(bean.getExpiryDate());
		        			invBatchTbl.setIssueQuantity(0);
		        			locationTbl	=	new MasterLocationTbl();
		        			locationTbl.setLocationId(Integer.parseInt(bean.getPlant().toString().trim()));
		        			invBatchTbl.setMasterLocationTbl(locationTbl);
		        			storeTbl	=	new MasterStoreTbl();
		        			storeTbl.setStoreId(Integer.parseInt(storeId));
		        			invBatchTbl.setMasterStoreTbl(storeTbl);
		        			if(bean.getMsMatServiceHeaderSpTbl()!=null){
			        			msmatTbl	=	new MsMatServiceHeaderSpTbl();
			        			msmatTbl.setMaterialServiceSpId(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
			        			
		        			}
		        			invBatchTbl.setMsMatServiceHeaderSpTbl(msmatTbl);
		        			invBatchTbl.setMrp(bean.getMrp());
		        			uomTbl	=	new MasterUomTbl();
		        			uomTbl.setUomId(Integer.parseInt(bean.getMasterUomTbl().getUomId().toString().trim()));
		        			invBatchTbl.setMasterUomTbl(uomTbl);
		        			//invBatchTbl.setVatPrice(0.00);
		        			invBatchTbl.setGeneratedBy(genBy);
		        			invBatchTbl.setGeneratedDate(sd1.parse(date));
		        			invBatchTbl.setProductionDate(sd1.parse(date));
		        			invBatchTbl.setGeneratedTime(sd.parse(dateTime));
		        			invBatchTbl.setIsSale((byte)0);
		        			if(bean.getExpiryDate()!=null){
		        				invBatchTbl.setExpDate(bean.getExpiryDate());
		        			}
		        			invBatchTblFlag =		save(invBatchTbl);
		        			if(invBatchTblFlag){
		        				indentClearenceNo	=	"Success";
		        			}
		        		}else{
		        			save	=	dao.stockIssue(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNo(),bean.getIssuedQty(),storeId,updatedQty,bean.getExpiryDate());
			        		
			        		if(save){
			        			indentClearenceNo	=	"Success";
			        		}
		        		}
		        	}
			        
		        }
		        
		    }catch(Exception e){
		    	printStackTraceMessage(e);
				log.error(e);
			}
			return indentClearenceNo;
		}
		public Integer getTotalQty(String matId,String batchNo,Date expiryDate,Double mrp,String storeId){
			
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			int ihbean=0;
			Long qty = 0l;
			SimpleDateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
			try {
				session.beginTransaction();
				qty								=	(Long)session.createQuery("select sum(quantity) from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and inv.batchNo='"+batchNo+"' and inv.masterStoreTbl.storeId='"+storeId+"' and date(inv.expDate)='"+dateFormatter.format(expiryDate)+"' ").uniqueResult();
				if(qty!=null){
					ihbean = qty.intValue();
				}
				session.getTransaction().commit();
			}catch (Exception e) {	
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
		    }
			return ihbean;
		}
		public Long getIssuedQty(long itemId,String matId,String batchNo){
			
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			long ihbean=0;
			try {
				session.beginTransaction();
				ihbean								=	(Long)session.createQuery("select sum(issueQty) from IndentIssueItemTbl i where i.indentItemTbl.indentItemId='"+itemId+"' and i.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and i.batchNum='"+batchNo+"'").uniqueResult();
				session.getTransaction().commit();
			}catch (Exception e) {	
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
		    }
			return ihbean;
		}
		public boolean checkAKAvailability(IndentIssueItemTbl bean,String storeId) {
			
			Session session 			= 	null;
			Long count					=	0l;
			boolean checkBatchAvailable =   false;
			try {
				session  						=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				count						= 	(Long)session.createQuery("select count(i.indentIssueItemId)  from IndentIssueItemTbl i where i.indentItemTbl.indentItemId='"+bean.getIndentItemTbl().getIndentItemId()+"' and i.msMatServiceHeaderSpTbl.materialServiceSpId='"+bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"' and i.batchNum='"+bean.getBatchNum()+"'").uniqueResult();			
				if(count!=null && count>0){
					checkBatchAvailable= true;
				}
				session.getTransaction().commit();
			}catch (Exception e) {	
				session.getTransaction().rollback();
				log.error(e);
		    }finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return checkBatchAvailable;
		}
		//End Of Indent
		public String disApproveIndentTransfer(ArrayList list,String storeId){
			
			boolean save		=	false;
			int QuantityOnHand	=	0;
			String transferStr =	"";
			try{
		        for(int i=0;i<list.size();i++){
		        	MaterialTransferItemTbl	bean	=	(MaterialTransferItemTbl)list.get(i);
		        	QuantityOnHand		=	getTotalQty(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNo(),bean.getExpiryDate(),bean.getMrp(),storeId);
		        	
		        	long updatedQty		=	QuantityOnHand+(bean.getIssueQty());
		        	
		        	if(i<=list.size()){
		        		save	=	dao.stockIssue(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),bean.getBatchNo(),bean.getIssueQty(),storeId,updatedQty,bean.getExpiryDate());
		        	}
			        
			        
		        }
		        if(save==true){
		        	 transferStr	=	"Success";
		        }else{
		        	transferStr	=	"Failure";
		        }
		    }catch(Exception e){
		    	printStackTraceMessage(e);
				log.error(e);
			}
			return transferStr;
		}
		//added by venky from BIACH
		public Hashtable getWardNames() {
			
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNameStr("nursingStationId","nursingStationDesc","MasterNursingStationTbl","","","",0);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}
		//sreevidya
		public Hashtable getAllDepartmentsList() {
			Hashtable ht 					= 	null;
			try {
				ht = dao.getAllDepartmentsList();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
			}
			return ht;
		}
	
		
		public Object getObject1(String tblName,String columnName,int id,int ids,long lId) {
			
			Object list	= 	new Object();
			try {
				list 			=	dao.getObject1(tblName,columnName,id,ids,lId);
			} catch (Exception e) {
			 
			   log.error(e);
			}
			return list; 
		}	
		
		//added by vijaykumar.t
		public ArrayList<Object[]> searchPatientWiseReceipts1(String term) {
			ArrayList<Object[]> list	=	 null;		
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				    list						=	 new ArrayList();
					session.beginTransaction();	
					list 						=    (ArrayList<Object[]>)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.episodeId,e.episodeType from  EpisodeDetailsTbl e where e.status='close' and e.episodeType in ('ipd','dac') and e.episodeId in (select ep.episodeDetailsTbl.episodeId from EpisodePayerPlanTbl ep where ep.activePayer='1' and ep.msCustomerSpTbl.customerSpCode!='0110000006') and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%'))").setMaxResults(40).list();
					session.getTransaction().commit();
			   }catch(Exception e){
				   printStackTraceMessage(e);
					log.error(e);
					session.getTransaction().rollback();
				}
				finally{
					 if(session.isOpen()){session.close();}
				}
			return list;
		}
		public Hashtable getChiefComplaintsBasedOnSpeciality(String deptId) {
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getChiefComplaintsBasedOnSpeciality(deptId);
			} catch (Exception e) {
				log.error(e);
			}
			return ht; 
		}
		/*Newly Added for Customer Master*/ 

		public Hashtable getMsCustomerGroupList(){
			String emptyStringValue		=	"";
			Hashtable ht				= 	null;
			try{
				ht 						=	dao.getMasterTableIdsAndNamesByStringAndStringCriteria("custAcctGrpSpCode","custAcctGrpSpDesc","MsCustAcctGrpSpTbl",emptyStringValue,emptyStringValue,emptyStringValue,emptyStringValue);
			} catch(Exception e){
			 
			   log.error(e);
			}
			return ht; 
		}
		
		//for autocomplete manager
		public ArrayList searchOpenEncountersForgeneralOrder(String term) {
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.status='open'),e.episodeId from  EpisodeDetailsTbl e where e.status='open' and e.episodeId not in (select episodeDetailsTbl.episodeId from MedicalDischargeDetailsTbl where cancelFlag=0) and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%')) order by e.generatedDate" ).setMaxResults(40).list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		public Hashtable getModalityTestTypeList() {
			
			Hashtable ht 	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNames("modalityId","modalityDesc","MasterModalityTbl","",0,"",0);
			} catch (Exception e) {
				log.error(e);
			}
			return ht;
		}
		public Hashtable getAETestTypeList() {
			
			Hashtable ht 	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNames("aeId","aeDesc","MasterAeTitleTbl","",0,"",0);
			} catch (Exception e) {
				log.error(e);
			}
			return ht;
		}
		
		public Hashtable getExaminationBasedOnSpeciality(String deptId) {
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getExaminationBasedOnSpeciality(deptId);
			} catch (Exception e) {
				log.error(e);
			}
			return ht; 
		}
		public LinkedHashMap<String ,ArrayList> getDetailsForIPPrintCoBill(String episodeId){
			LinkedHashMap<String ,ArrayList> ht	=	null;
			try{
				ht	=	dao.getDetailsForIPPrintCoBill(episodeId);
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
			}
			return ht;
		}
		public ArrayList searchOpenEpisodeForIPPharReturn(String term) {
			
			ArrayList list						=	 null;	
			Session session 			=	 HibernateUtil.getSessionFactory().openSession();
			try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery(" select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.episodeType in ('ipd','dac')),e.episodeId,e.episodeType,e.status,e.generatedDate from  EpisodeDetailsTbl e where e.episodeType in ('ipd','dac') and e.episodeId not in (select episodeDetailsTbl.episodeId from MedicalDischargeDetailsTbl where cancelFlag=0) and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.episodeId) like '%"+term+"%')) order by e.generatedDate desc" ).setMaxResults(40).list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		//added by varshini
		public Hashtable getAttributeList() {
			
			Hashtable ht 	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNames("attrId","attrDesc","MasterAttributeTbl","",0,"",0);
			} catch (Exception e) {
				log.error(e);
			}
			return ht;
		}
		public Hashtable getTemplateListForAttributes() {
			
			Hashtable ht 				= 	new Hashtable();
			ArrayList listOfIds 		= 	new ArrayList();
			Session session  				=	HibernateUtil.getSessionFactory().openSession();		
			try {
				session.beginTransaction();
				StringBuffer queryBuf  	= 	new StringBuffer("select c.templateId,c.templateDesc from MasterTemplateTbl c where c.active='1')");	
				String hqlQuery 		= 	queryBuf.toString();
				Query queryobj 			= 	session.createQuery(hqlQuery);			
				Iterator it				=	queryobj.iterate();
				while (it.hasNext()){
					Object[] bean		=	(Object[])it.next();
					listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
					ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
				}
				ht.put("Ids", listOfIds);		
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return ht;
		}
		public String getAttributeDescFromAttributeId(Integer testId) {
			String desc = "";
			try {
				desc =dao.getDescFromId("attrId","attrDesc","MasterAttributeTbl",testId);
			} catch (Exception e) {
				log.error(e);
			}
			return desc;
		}
		public Hashtable<String ,ArrayList<PharmacyVO>> getStoreWisePharmacy(ArrayList list){
			
			Hashtable<String ,ArrayList<PharmacyVO>> ht	=	null;
			try{
				ht	=	dao.getStoreWisePharmacy(list);
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
			}
			return ht;
		}
		public Hashtable<String ,ArrayList<PharmacyVO>> getStoreWisePharmacyForPatientApportion(ArrayList list){
			
			Hashtable<String ,ArrayList<PharmacyVO>> ht	=	null;
			try{
				ht	=	dao.getStoreWisePharmacyForPatientApportion(list);
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
			}
			return ht;
		}
		// added by sagar for  employee full name withoutid
		public Hashtable getEmployeeNameList() {
			Hashtable ht 					= 	null;
			try {
				ht = dao.getEmployeeFullName();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
			}
			return ht;
		}
		public ArrayList searchReferalDoctors(String term) {
			ArrayList list						  =	   null;
			Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
			try {
				list						  =	   new ArrayList();
				session.beginTransaction();	
				list 						  =   (ArrayList)session.createQuery("select e.employeeId,concat(' ',concat(e.firstName,concat(' ',e.lastName))),e.masterDepartmentTblByDeptId.departmentDesc  from EmpDetailsTbl e where e.masterEmpTypeTbl.empTypeId in(1086,1091,1094,1106) and e.employementStatus='active'  and (UPPER(e.firstName) like '%"+term+"%' or UPPER(e.lastName) like '%"+term+"%')").list();
				
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);  
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}	
			return list;		
		}
		
		//added by chandu
		public ArrayList searchReferalDoctorsReports(String term) {
			ArrayList list						  =	   null;
			Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
			try {
				list						  =	   new ArrayList();
				session.beginTransaction();	
				list 						  =   (ArrayList)session.createQuery("select distinct e.employeeId,concat(' ',concat(e.firstName,concat(' ',e.lastName))),e.masterDepartmentTblByDeptId.departmentDesc  from EmpDetailsTbl e,DocCrossReferralTbl d where e.masterEmpTypeTbl.empTypeId in(1086,1091,1094,1106) and e.employementStatus='active' and e.employeeId = d.empDetailsTblByToDoctor and (UPPER(e.firstName) like '%"+term+"%' or UPPER(e.lastName) like '%"+term+"%')").list();
				
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);  
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}	
			return list;		
		}
		//added by sagar
		public ArrayList<Object[]> searchPatientWiseReceipts2(String term) {
			ArrayList<Object[]> list	=	 null;		
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				    list						=	 new ArrayList();
					session.beginTransaction();	
					list 						=    (ArrayList<Object[]>)session.createQuery("select p.patientDetailsTbl.patientId,concat(' ',concat(p.patientDetailsTbl.firstName,concat(' ',p.patientDetailsTbl.lastName))),p.patientDetailsTbl.masterGenderTbl.genderDesc,p.patientDetailsTbl.masterGenderTbl.genderId,p.patientDetailsTbl.dob,(select pp.mobile from PatientDetailsTbl pp where pp.patientId=p.patientDetailsTbl.patientId),p.episodeDetailsTbl.episodeId,p.episodeDetailsTbl.episodeType,p.receiptId,p.printCount,p.invoiceSpNo,p.generatedDate,p.totalAmount from  PaymentDetailsTbl p where (p.episodeDetailsTbl.episodeType is not null and p.episodeDetailsTbl.episodeType not in ('retail')) and ((UPPER(p.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(p.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(p.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(p.patientDetailsTbl.mobile) like '%"+term+"%')) or (UPPER(p.episodeDetailsTbl.episodeId) like '%"+term+"%') or (UPPER(p.receiptId) like '%"+term+"%') order by generatedDate desc").setMaxResults(40).list();
					

					session.getTransaction().commit();
			   }catch(Exception e){
				   printStackTraceMessage(e);
					log.error(e);
					session.getTransaction().rollback();
				}
				finally{
					 if(session.isOpen()){session.close();}
				}
			return list;
		}
		//added by sagar
		public int getPaymodeSearch(String patientId,String episodeId, String billNo) {
			///ArrayList list	=	 null;		
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			int count                   =  1;
			try {
					session.beginTransaction();	
					String hql					=    "select count(multiModePaymentId) from MultiModePaymentDetailsTbl mm  where mm.paymentDetailsTbl.patientDetailsTbl.patientId='"+patientId+"' and mm.paymentDetailsTbl.episodeDetailsTbl.episodeId='"+episodeId+"' and mm.paymentDetailsTbl.episodeDetailsTbl.status='open' and  mm.paymentDetailsTbl.receiptId='"+billNo+"'   ";
					
					Long listSize	=	(Long)session.createQuery(hql.toString()).uniqueResult();
					session.getTransaction().commit();
					
					if(listSize!=null && listSize>1 ){
						count=listSize.intValue();
					}

			   }catch(Exception e){
				   printStackTraceMessage(e);
					log.error(e);
					session.getTransaction().rollback();
				}
				finally{
					 if(session.isOpen()){session.close();}
				}
			return count;
		}
		
		public String getPaymentdesc(String rectId) {
			
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			String desc="";
			try {
				session.beginTransaction();
				//roomName 	=	(String)session.createQuery(" select b.masterBedTbl.bedName from  BookBedTbl b where b.patientDetailsTbl.patientId='"+patientId+"' and b.episodeDetailsTbl.status='open' ").uniqueResult();
				String hql					= ("select mpmt.paymentModeDesc from MasterPaymentModeTbl mpmt,MultiModePaymentDetailsTbl mmpdt where mpmt.paymentModeId=mmpdt.masterPaymentModeTbl.paymentModeId and mmpdt.paymentDetailsTbl.receiptId='"+rectId+"'");
				desc = (String)session.createQuery(hql).uniqueResult();
				
				session.getTransaction().commit();
			}  catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return desc;
		}
//added by sagar for changepaymode getting multimodepaymentId	
public Integer getMultiModeId(String patientId,String episodeId, String billNo) {		
	Session session 						= 	HibernateUtil.getSessionFactory().openSession();
	Integer id1         					=   0;
	try {
		session.beginTransaction();
		id1							=	(Integer)session.createQuery("select mmpd.multiModePaymentId from MultiModePaymentDetailsTbl mmpd where mmpd.paymentDetailsTbl.patientDetailsTbl.patientId='"+patientId+"' and mmpd.paymentDetailsTbl.episodeDetailsTbl.episodeId='"+episodeId+"' and mmpd.paymentDetailsTbl.episodeDetailsTbl.status='open' and  mmpd.paymentDetailsTbl.receiptId='"+billNo+"' ").uniqueResult();	
		session.getTransaction().commit();
	}catch (Exception e) {	
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
    }finally{
		if(session.isOpen()){session.close();}
	}		
	return id1;
}

//added by sagar for services wise payer alias
public ArrayList allInvestigationServicesForClinicalRecordAutoComplteAlias(String term,String billheadId,String customerGroup1,String payerplan1) {
	ArrayList list						  =	   null;
	Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
	try {
		list						  =	   new ArrayList();
		session.beginTransaction();	
		list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,m.masterMaterialGroupSpTbl.materialGroupSpDesc, m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where ( m.deleteFlag='0' and m.masterBillHeadsTbl.billHeadsId='"+billheadId+"' and m.materialServiceSpId not in (select msMatServiceHeaderSpTbl.materialServiceSpId from PayerWiseServicesTbl where msCustomerSpTbl.customerSpCode='"+payerplan1+"' and msCustAcctGrpSpTbl.custAcctGrpSpCode='"+customerGroup1+"') and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%'))) ").list();
		session.getTransaction().commit();
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
		if(session.isOpen()){session.close();}
	}	
	return list;		
}


public ArrayList getPriceForDoctorService1(String custActGroup,String customerId,String payerTarrif,Long doctorId,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj){
	
	ArrayList al	= 	new ArrayList();
	try {
		al 			=	dao.getPriceForDoctorService1(custActGroup,customerId,payerTarrif,doctorId,rateType,interPatCat,custObj);
	} catch (Exception e) {
	 
	   log.error(e);
	}
	return al; 
}



//added by sagar for getting CIN  mobile fax from mmail properties.
public String getCinNo(){
	String CINNO = "";
	try {     
		CINNO	=	dao.getCinNo();  
	} catch (Exception e) {    
		log.error(e);
	}
	return CINNO;
}
//added by Aswini for getting streetAddress  mobile fax from mmail properties.
public String getStreetAddress(){
	String street = "";
	try {     
		street	=	dao.getStreetAddress();  
	} catch (Exception e) {    
		log.error(e);
	}
	return street;
}
//added by Aswini for getting mainAddress  mobile fax from mmail properties.
public String getMainAddress(){
	String mainAdd = "";
	try {     
		mainAdd	=	dao.getMainAddress();  
	} catch (Exception e) {    
		log.error(e);
	}
	return mainAdd;
}

//added by sagar for getting CIN  mobile fax from mmail properties.
public String getPhoneNo(){
	String PhNO = "";
	try {     
		PhNO	=	dao.getPhoneNo();  
	} catch (Exception e) {    
		log.error(e);
	}
	return PhNO;
}
//added by sagar for getting CIN  mobile fax from mmail properties.
public String getFaxNo(){
	String FaxNo = "";
	try {     
		FaxNo	=	dao.getFaxNo();  
	} catch (Exception e) {    
		log.error(e);
	}
	return FaxNo;
}

//newly added for opd refund
public ArrayList<Object[]> searchOPRefundReceipts(String term) {
	ArrayList<Object[]> list	=	 null;		
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try {
		    list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList<Object[]>)session.createQuery("select r.patientDetailsTbl.patientId,concat(' ',concat(r.patientDetailsTbl.firstName,concat(' ',r.patientDetailsTbl.lastName))),r.episodeDetailsTbl.episodeId,r.patientDetailsTbl.mobile,r.refundId,r.patientPaymentHeaderTbl.billNo from  RefundHeaderTbl r where (UPPER(r.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(r.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(r.patientDetailsTbl.lastName) like '%"+term+"%') or  (UPPER(r.episodeDetailsTbl.episodeId) like '%"+term+"%') order by generatedDate desc").setMaxResults(40).list();
			session.getTransaction().commit();
	   }catch(Exception e){
		   printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
	return list;
}	
//added for full out standing 
public ArrayList<Object[]> searchPatientWiseOutStandingReceipts(String term) {
	ArrayList<Object[]> list	=	 null;		
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try {
		    list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList<Object[]>)session.createQuery("select a.patientDetailsTbl.patientId,concat(' ',concat(a.patientDetailsTbl.firstName,concat(' ',a.patientDetailsTbl.lastName))),a.episodeDetailsTbl.episodeId,a.paymentDetailsTbl.receiptId,a.patientDetailsTbl.mobile,a.authorizeDate,a.authorizeHeaderId,a.patientPaymentHeaderTbl.billNo from  AuthorizeHeaderTbl a where a.episodeDetailsTbl.episodeType in ('opd','diag','hlck')  and a.patientPaymentHeaderTbl.amountReceived=0.0 and( (UPPER(a.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(a.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(a.patientDetailsTbl.lastName) like '%"+term+"%') or  (UPPER(a.episodeDetailsTbl.episodeId) like '%"+term+"%') or (UPPER(a.paymentDetailsTbl.receiptId) like '%"+term+"%') ) order by authorizeDate desc").setMaxResults(40).list();
			session.getTransaction().commit();
	   }catch(Exception e){
		   printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
	return list;
}

public Hashtable getLabConsultant() {
	Hashtable ht 				= 	new Hashtable();
	ArrayList listOfIds 		= 	new ArrayList();
	Session session  				=	HibernateUtil.getSessionFactory().openSession();		
	try {
		session.beginTransaction();
		StringBuffer queryBuf  	= 	new StringBuffer("select e.employeeId,concat(e.masterTitleTbl.titleDesc,concat(' ',concat(e.firstName,concat(' ',e.lastName,concat(' ',e.qualification)))))" +
				" from EmpDetailsTbl e where e.employementStatus='active' and e.masterEmpTypeTbl.empTypeId = '1206') ");	
		String hqlQuery 		= 	queryBuf.toString();
		Query queryobj 			= 	session.createQuery(hqlQuery);			
		Iterator it				=	queryobj.iterate();
		while (it.hasNext()){
			Object[] bean		=	(Object[])it.next();
			listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
			ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
		}
		ht.put("Ids", listOfIds);		
		session.getTransaction().commit();
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
		if(session.isOpen()){session.close();}
	}
	return ht ;
}
//added by sagar for update service alias
	public ArrayList searchUpdateserviceAliasName(String term) {
		
		ArrayList list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				//list 						=    (ArrayList)session.createQuery(" select e.patientDetailsTbl.patientId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.msCustomerSpTbl.name1 from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId),(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.episodeType in ('ipd','dac')),e.episodeId,e.episodeType,e.status,e.generatedDate from  EpisodeDetailsTbl e where e.episodeType in ('ipd','dac') and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.episodeId) like '%"+term+"%')) order by e.generatedDate desc" ).setMaxResults(40).list();
				list 						=(ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,e.episodeDetailsTbl.episodeId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.msCustomerSpTbl.name1,e.msCustomerSpTbl.customerSpCode from EpisodePayerPlanTbl e where e.episodeDetailsTbl .episodeType='ipd' and e.activePayer=1 and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.episodeDetailsTbl .episodeId) like '%"+term+"%'))") .setMaxResults(40).list();
	
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	public ArrayList allServicesForNonMedicalAutoComplte(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,(select ms.masterMaterialGroupSpTbl.materialGroupSpDesc from MsMatServiceHeaderSpTbl ms where ms.materialServiceSpId=m.materialServiceSpId), m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where (m.mtposMara in ('LEIS' ,'ZER1','ZERL','ZLEI','ZSUR','NORM') and m.deleteFlag='0' and m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%'))) ").list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}

	//added by Aswini for get referral doctor Name
		public ArrayList getGpReferaalEmployeeName(String term) {
			
			ArrayList list						=	 null;	
			Session session 			=	 HibernateUtil.getSessionFactory().openSession();
			try {
				    list						=	 new ArrayList();
					session.beginTransaction();	
					
					//list 						=(ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,e.episodeDetailsTbl.episodeId,concat(' ',e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName)),e.msCustomerSpTbl.name1,e.msCustomerSpTbl.customerSpCode from EpisodePayerPlanTbl e where e.episodeDetailsTbl .episodeType='ipd' and e.activePayer=1 and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.episodeDetailsTbl .episodeId) like '%"+term+"%'))") .setMaxResults(40).list();
					list 						=(ArrayList)session.createQuery("select e.employeeId, e.empCode, concat(' ', e.firstName, concat(' ',e.lastName)), e.emergencyNo from EmpDetailsTbl e where e.isGPReferal=1 and ((UPPER(e.empCode) like '%"+term+"%') or (UPPER(e.firstName) like '%"+term+"%') or (UPPER(e.lastName) like '%"+term+"%') ))") .setMaxResults(40).list();
		
					session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		//added by Aswini for get new born mother's List
				public ArrayList getNewBornBabyMothersList(String term) {
					
					ArrayList list						=	 null;	
					Session session 			=	 HibernateUtil.getSessionFactory().openSession();
					try {
						    list						=	 new ArrayList();
							session.beginTransaction();	
							
						
							list 						=(ArrayList)session.createQuery("select e.patientDetailsTbl.patientId, concat(' ', e.patientDetailsTbl.firstName, concat(' ',e.patientDetailsTbl.lastName)), e.patientDetailsTbl.mobile, e.patientDetailsTbl.masterGenderTbl.genderDesc from EpisodeDetailsTbl e where e.episodeType='ipd' and e.status='open' and e.patientDetailsTbl.masterGenderTbl.genderId=1002 and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')   or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%')))") .setMaxResults(40).list();
				
							session.getTransaction().commit();
					}catch(Exception e){
						printStackTraceMessage(e);
						log.error(e);
						session.getTransaction().rollback();
					}
					finally {
						if(session.isOpen()){session.close();}
					}
					return list;
				}
				//added by Aswini for get new born mother's List
				public ArrayList getBuddyEmployeeList(String term) {
					
					ArrayList list						=	 null;	
					Session session 			=	 HibernateUtil.getSessionFactory().openSession();
					try {
						    list						=	 new ArrayList();
							session.beginTransaction();	
							
						
							list 						=(ArrayList)session.createQuery("select e.empCode, concat(' ', e.firstName, concat(' ',e.lastName)), e.masterEmpTypeTbl.empDesc ,e.emergencyNo from EmpDetailsTbl e where e.employementStatus='active' and e.masterEmpTypeTbl.empTypeId not in (1086,1106)   and ((UPPER(e.empCode) like '%"+term+"%') or (UPPER(e.firstName) like '%"+term+"%') or (UPPER(e.lastName) like '%"+term+"%')  or (UPPER(e.empCode) like '%"+term+"%')))") .setMaxResults(40).list();
				
							session.getTransaction().commit();
					}catch(Exception e){
						printStackTraceMessage(e);
						log.error(e);
						session.getTransaction().rollback();
					}
					finally {
						if(session.isOpen()){session.close();}
					}
					return list;
				}
				/**
	 * getting HSN id and description in Hashtable
	 * @return
	 * author 
	 */
	public Hashtable getHsnGroupList() {
		
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("hsnGrpId","hsnGrpDesc","MasterHsnGroupTbl","",0,"",0);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
	
	//gst
	public Hashtable getGstTaxList(String gstFlag ) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterReportsIdsAndDesc(gstFlag);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	
	//Added for vendor type in vendor master by amulya
	public Hashtable getVendorTypeList() {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("vendorTypeId","vendorTypeDesc","MasterVendorTypeTbl","",0,"",0);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
	

	//Modified for  new method of clinical record ordrer print
	public String convertDatetoAgeNew(String dobDate) {
		int year[] = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
		int leapYear[] = { 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
		int age_day = 0;
		int age_mon = 0;
		int age_year = 0;
		String age = "";
		SimpleDateFormat df = 	new SimpleDateFormat(getDateFormat());
		String convertedDate	=	convertDateFormat2(dobDate,getDateFormat(),"dd/MM/yyyy");
		Date dob;
		try {
			dob 			= 	df.parse(convertedDate);
			if(dob!=null)   {
				if (dob.after(new Date(System.currentTimeMillis()))) {
				} else {
					Calendar c = Calendar.getInstance();
					Date currDate = new java.sql.Date(c.getTimeInMillis());
					if(dob!=null){
						if (currDate.getDate() >= dob.getDate()) {
							if (currDate.getMonth() >= dob.getMonth()) {
								age_mon = ((currDate.getMonth() + 1) - (dob.getMonth() + 1));
								age_year = currDate.getYear() - dob.getYear();
							} else {
								age_mon =((currDate.getMonth() + 1 + 12) - (dob.getMonth() + 1));
								age_year = ((currDate.getYear() - 1) - dob.getYear());
							}
							age_day = currDate.getDate() - dob.getDate();
						} else {
							if (new GregorianCalendar().isLeapYear(currDate.getYear())) {
								age_day =	((currDate.getDate() + leapYear[currDate.getMonth()])- dob.getDate());
							} else {
								age_day =	((currDate.getDate() + year[currDate.getMonth()])- dob.getDate());
							}
							if (currDate.getMonth() > dob.getMonth()) {
								age_mon = (currDate.getMonth() - (dob.getMonth() + 1));
								age_year = currDate.getYear() - dob.getYear();
							} else {
								age_mon = ((currDate.getMonth() + 12) - (dob.getMonth() + 1));
								age_year = ((currDate.getYear() - 1) - dob.getYear());
							}
						}
					}
				}
				if(age_year != 0) {
					if(age_year == 1) {
						age		=	age_year+ " Yr  "; 
					} else {
						age	=	age_year+" Yrs ";
					}
				}else{
					if(age_mon != 0) {
						if(age_mon == 1) {
							age		=	age+age_mon+ " M "; 
						} else {
							age	=	age+age_mon+" M ";
						}
						if(age_day != 0) {
							if(age_day == 1) {
								age		=	age+age_day+" D ";
							} else {
								age	=	age+age_day+" D ";
							}
						}
					}else{
						if(age_day != 0) {
							if(age_day == 1) {
								age		=	age+age_day+" D ";
							} else {
								age	=	age+age_day+" D ";
							}
						}
					}
				}
				
			}
		} catch (Exception e) {
			 
			log.error(e);
		}
		return age;
	}
	public ArrayList getOpenEpisodeIdList(String term) {
		
		ArrayList list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
		    list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=(ArrayList)session.createQuery("select e.episodeId, concat(' ', e.patientDetailsTbl.firstName, concat(' ',e.patientDetailsTbl.lastName)), e.patientDetailsTbl.patientId ,e.patientDetailsTbl.mobile from EpisodeDetailsTbl e where ((UPPER(e.episodeId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')  or (UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%')))") .setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchMaterialsForReturnStoreToStore(String storeId,String loginStoreId,String term) {
		ArrayList list = null;	
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			list = (ArrayList)session.createQuery("select e.msMatServiceHeaderSpTbl.materialServiceSpId,e.msMatServiceHeaderSpTbl.materialDesc,e.issuedQty,e.batchNo,e.transferIssueItemId,e.issuedBy,e.issueDate,e.expiryDate," +
					"(select sum(quantity) from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId=e.msMatServiceHeaderSpTbl.materialServiceSpId and e.batchNo=inv.batchNo and e.expiryDate=inv.expDate and inv.masterStoreTbl.storeId="+loginStoreId+" and (inv.quantity is not null and inv.quantity > 0 ) ), "
							+ "(select sum(returnRequestQty) from MaterialTransferReturnItemTbl mtri where mtri.materialTransferIssueItemTbl.transferIssueItemId = e.transferIssueItemId ) from  MaterialTransferIssueItemTbl e where e.materialTransferIssueHeaderTbl.masterStoreTblByToStoreId.storeId='"+storeId+"' and e.aknowledgeFlag='1' and ((UPPER(e.msMatServiceHeaderSpTbl.materialDesc) like '%"+term+"%') or (UPPER(e.msMatServiceHeaderSpTbl.materialServiceSpId) like '%"+term+"%')) "
							+ "and (select sum(quantity) from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId=e.msMatServiceHeaderSpTbl.materialServiceSpId and e.batchNo=inv.batchNo and e.expiryDate=inv.expDate and inv.masterStoreTbl.storeId="+loginStoreId+" and (inv.quantity is not null and inv.quantity > 0 )) is not null) order by transferIssueItemId desc ").setMaxResults(40).list();
	        session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList searchDoctorsForRecordFeeAtNotesIcon(String term){
		ArrayList list = new ArrayList();
		try{
			list = dao.searchDoctorsForRecordFeeAtNotesIcon(term);
		}catch(Exception e){
			log.error(e);
		}
		return list;
	}
	public Hashtable getMastersForOTResources(String empTypeFlag) {
		Hashtable ht 					= 	null;
		try {
			ht = dao.getMastersForOTResources(empTypeFlag);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	
	public Hashtable getMastersForOTResourcess(String empTypeFlag) {
		Hashtable ht 					= 	null;
		try {
			ht = dao.getMastersForOTResourcess(empTypeFlag);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
	public Hashtable getDoctorsAlongWithAnaesthetistAndLabConsultantByDept(Integer deptId ,Integer medicalDisciplineID ) {
		
		try {
			if(deptId!=0 && medicalDisciplineID!=0){
				
				//ht = dao.getMasterTableIdsAndNameAndInFun("employeeId","firstName","EmpDetailsTbl","masterEmpTypeTbl.empTypeId","1086,1106,1001,1033","masterDepartmentTblByDeptId.deptId",deptId,"employementStatus");
				ht = dao.getMasterTableIdsAndNameAndInFunWithmedicalDiscipline("employeeId","firstName","EmpDetailsTbl","masterEmpTypeTbl.empTypeId","1086,1106,1001,1033","masterDepartmentTblByDeptId.deptId",deptId,"masterMedicalDisciplineTbl.medicalDisciplineId",medicalDisciplineID,"employementStatus");

			}
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
	
	public ArrayList getIndentMaterialDetailsForScreen(String materialId,String storeId,String discardItems,String batchNo,String discardId,String locationId,String stockRecon,String discardMeth) {
		ArrayList list = null;
		Session session = HibernateUtil.getSessionFactory().openSession(); 
		try {
			list = new ArrayList();
			session.beginTransaction();
			if(materialId!=null && !materialId.equalsIgnoreCase("") && discardItems==null ){
				if(stockRecon!=null && stockRecon.equalsIgnoreCase("stockRecon")){
					if(storeId!=null && !storeId.equalsIgnoreCase("")){
						list = (ArrayList) session.createQuery(" select i.msMatServiceHeaderSpTbl.materialServiceSpId,"
								+ "i.msMatServiceHeaderSpTbl.materialDesc,"
								+ "i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitId,"
								+ "i.masterLocationTbl.locationId,"
								+ "i.quantity,"
								+ "i.batchNo,"
								+ "i.materialDocumentId,"
								+ "i.expDate,"
								+ "i.quantity,"
								+ "i.mrp,"
								+ "i.masterStoreTbl.storeDesc,"
								+ "i.masterStoreTbl.storeId from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.masterStoreTbl.storeId='"+storeId+"' and i.expDate >=today ").list();
					}else{
						list = (ArrayList) session.createQuery(" select i.msMatServiceHeaderSpTbl.materialServiceSpId,"
							+ "i.msMatServiceHeaderSpTbl.materialDesc,"
							+ "i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitId,"
							+ "i.masterLocationTbl.locationId,"
							+ "i.masterLocationTbl.locationId,"
							+ "i.batchNo,"
							+ "i.masterLocationTbl.locationId,"
							+ "i.expDate,"
							+ "i.masterLocationTbl.locationId,"
							+ "i.mrp,"
							+ "i.masterLocationTbl.locationId,"
							+ "i.masterLocationTbl.locationId from InventoryBatchTbl i where i.masterLocationTbl.locationId ='"+locationId+"' and i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.expDate >=today "
									+ " group by i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitId,"
									+ "i.masterLocationTbl.locationId,i.batchNo,i.expDate,i.mrp").list();
					}
				}else{
					if(storeId!=null && !storeId.equalsIgnoreCase("")){
						list = (ArrayList) session.createQuery(" select i.msMatServiceHeaderSpTbl.materialServiceSpId,"
								+ "i.msMatServiceHeaderSpTbl.materialDesc,"
								+ "i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitId,"
								+ "i.masterLocationTbl.locationId,"
								+ "i.quantity,"
								+ "i.batchNo,"
								+ "i.materialDocumentId,"
								+ "i.expDate,"
								+ "i.quantity from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.masterStoreTbl.storeId='"+storeId+"' and i.quantity>0 and i.expDate >=today ").list();
					}else{	
						list = (ArrayList) session.createQuery(" select i.msMatServiceHeaderSpTbl.materialServiceSpId,"
								+ "i.msMatServiceHeaderSpTbl.materialDesc,"
								+ "i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitId,"
								+ "i.masterLocationTbl.locationId,"
								+ "i.quantity,"
								+ "i.batchNo,"
								+ "i.materialDocumentId,"
								+ "i.expDate,"
								+ "i.quantity from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.quantity>0 and i.expDate >=today ").list();
					}
						
				}
			}else{
				if(discardItems!=null && discardItems.equalsIgnoreCase("discardItem")){
					if(materialId!=null && !materialId.equalsIgnoreCase("") && discardId!=null && !discardId.equalsIgnoreCase("") && !discardId.equalsIgnoreCase("undefined") && discardMeth.equalsIgnoreCase("Expired") ){
						list = (ArrayList) session.createQuery(" select i.materialServiceSpId,"
								+ "i.materialDesc,"
								+ "i.batchNo,"
								+ "i.masterLocationTbl.locationId,"
								+ "i.discardedQty,"
								+ "i.batchNo,"
								+ "i.materialDocId,"
								+ "i.expiryDate,"
								+ "i.existingQty from DiscardItemsTbl i where i.discardId='"+Integer.parseInt(discardId)+"'   and i.storeId='"+Integer.parseInt(storeId)+"' and i.masterLocationTbl.locationId ='"+Integer.parseInt(locationId)+"' and i.expiryDate <=today and i.aprrovalFlag=0 ").list();
					}else if(materialId!=null && !materialId.equalsIgnoreCase("") && discardId!=null && !discardId.equalsIgnoreCase("") && !discardId.equalsIgnoreCase("undefined") && discardMeth.equalsIgnoreCase("Damaged") ){
						list = (ArrayList) session.createQuery(" select i.materialServiceSpId,"
								+ "i.materialDesc,"
								+ "i.batchNo,"
								+ "i.masterLocationTbl.locationId,"
								+ "i.discardedQty,"
								+ "i.batchNo,"
								+ "i.materialDocId,"
								+ "i.expiryDate,"
								+ "i.existingQty from DiscardItemsTbl i where i.discardId='"+Integer.parseInt(discardId)+"'   and i.storeId='"+Integer.parseInt(storeId)+"' and i.masterLocationTbl.locationId ='"+Integer.parseInt(locationId)+"' and i.expiryDate >=today and i.aprrovalFlag=0 ").list();
					}else{
						if(materialId!=null && !materialId.equalsIgnoreCase("") && discardMeth.equalsIgnoreCase("Expired")){
								list = (ArrayList) session.createQuery(" select i.msMatServiceHeaderSpTbl.materialServiceSpId,"
									+ "i.msMatServiceHeaderSpTbl.materialDesc,"
									+ "i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitId,"
									+ "i.masterLocationTbl.locationId,"
									+ "i.quantity,"
									+ "i.batchNo,"
									+ "i.materialDocumentId,"
									+ "i.expDate,"
									+ "i.quantity from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.quantity>0 and i.masterStoreTbl.storeId='"+storeId+"' and i.masterLocationTbl.locationId ='"+locationId+"' and i.expDate <=today ").list();
						}else if(materialId!=null && !materialId.equalsIgnoreCase("") && discardMeth.equalsIgnoreCase("Damaged")){
							list = (ArrayList) session.createQuery(" select i.msMatServiceHeaderSpTbl.materialServiceSpId,"
									+ "i.msMatServiceHeaderSpTbl.materialDesc,"
									+ "i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitId,"
									+ "i.masterLocationTbl.locationId,"
									+ "i.quantity,"
									+ "i.batchNo,"
									+ "i.materialDocumentId,"
									+ "i.expDate,"
									+ "i.quantity from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.quantity>0 and i.masterStoreTbl.storeId='"+storeId+"' and i.masterLocationTbl.locationId ='"+locationId+"' and i.expDate >=today ").list();
						}else{
							list = (ArrayList) session.createQuery(" select i.msMatServiceHeaderSpTbl.materialServiceSpId,"
							+ "i.msMatServiceHeaderSpTbl.materialDesc,"
							+ "i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitId,"
							+ "i.masterLocationTbl.locationId,"
							+ "i.quantity,"
							+ "i.batchNo,"
							+ "i.materialDocumentId,"
							+ "i.expDate,"
							+ "i.quantity from InventoryBatchTbl i where i.masterStoreTbl.storeId='"+storeId+"' and i.masterLocationTbl.locationId ='"+locationId+"' and i.quantity>0 and i.expDate <=today ").list();
					}
					}
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return list;
	}
	public byte[] getEmpClobObject(String empCode) {
		
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		byte[] obj= null;
		empCode="CHPL221";
		try {			
			session.beginTransaction();
			String hqlQuery 				= 	"select digitalSignature  from EmpDetailsTbl empClob  where empClob.empCode='"+empCode+"' ";
			
			obj 					=	(byte[]) session.createQuery(hqlQuery).uniqueResult();
			session.getTransaction().commit();
			
		} catch(Exception e){
			session.getTransaction().rollback();
			printStackTraceMessage(e);
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.clear();session.close();
		         }
		}
		return obj;
	}
	//Added By Bimal
	public ArrayList<Object[]> searchDischargeSummaryPatientWiseReceipts(String term) {
		ArrayList<Object[]> list = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			list = new ArrayList();
			session.beginTransaction();
			list 		=    (ArrayList<Object[]>)session.createQuery("select pat.patientId,"
					+ "concat(' ',concat(pat.firstName,concat(' ',pat.lastName))), "
					+ "(case when pat.masterGenderTbl.genderId=1001 then 'Male' else 'Female' end) as malefemale,"
					+ "pat.masterGenderTbl.genderId,"
					+ "episode.episodeId,"
					+ "ds.dischargeSumDate,"
					+ "ds.newDischargeSummaryId,"
				//	+ "ds.dischargeType,"
					+ "ds.dischargeDesc "
					+ "from DischargeSummaryNewTbl ds "
					+ "JOIN ds.patientDetailsTbl pat "
					+ "JOIN ds.episodeDetailsTbl episode "
					+ " where (UPPER(ds.dischargeDesc) like '%"+term+"%') or "
					+ "((UPPER(pat.patientId) like '%"+term+"%') or (UPPER(pat.firstName) like '%"+term+"%') or (UPPER(pat.lastName) like '%"+term+"%') or "
					+ "(UPPER(episode.episodeId) like '%"+term+"%')) "
					+ "order by ds.dischargeSumDate desc").setMaxResults(40).list();
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return list;
	}
	
	
	//added by balu 10/09/2020
		public ArrayList searchIpdOpdDrugsOne(String basicMaterialDesc,String term) {
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select e.materialServiceSpId,e.materialDesc,e.basicMaterialDesc from MsMatServiceHeaderSpTbl e where e.masterBillHeadsTbl.billHeadsCode='Z5' and e.deleteFlag='0' and e.basicMaterialDesc='"+basicMaterialDesc+"' and ((UPPER(e.basicMaterialDesc) like '%"+term+"%') or (UPPER(e.materialDesc) like '"+term+"%'))").list();
				session.getTransaction().commit();
			   }catch(Exception e){
				   printStackTraceMessage(e);
					log.error(e);
					session.getTransaction().rollback();
				}
				finally {
					 if(session.isOpen()){session.close();}
				}
			return list;
		}
		
		
		
		public ArrayList searchIpdOpdDrugsTwo(String term) {
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				//added by balu for consumables 01-10-2020 
				list 						=    (ArrayList)session.createQuery("select e.materialServiceSpId,e.materialDesc,e.masterDepartmentTbl.deptId,e.masterMaterialGroupSpTbl.materialGroupSpId from MsMatServiceHeaderSpTbl e where e.mtposMara='NORM' and e.deleteFlag='0' and e.msMaterialTypeSpTbl.materialTypeSpId=1002 and(  (UPPER(e.materialDesc) like '%"+term+"%')  or (UPPER(e.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(e.materialServiceSpId) like '%"+term+"%'))").list();
				session.getTransaction().commit();
			   }catch(Exception e){
				   printStackTraceMessage(e);
					log.error(e);
					session.getTransaction().rollback();
				}
				finally {
					 if(session.isOpen()){session.close();}
				}
			return list;
		}
//Added By Hari
		public ArrayList dietSearchAutoComplete(String term) {
			
			ArrayList list						  =	   null;
			Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
			try {
				list						  =	   new ArrayList();
				session.beginTransaction();	
				list 						  =    (ArrayList)session.createQuery("select m.dietTypeId,m.dietTypeDesc,m.isBreakFast from MasterDietTypeTbl m where  (UPPER(m.dietTypeDesc) like '%"+term+"%') and activeStatus='1'").list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}	
			return list;		
		}

		//Asset Mgmt 
		public Hashtable getAssetClass() {
			
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNameStr("assetClassId","assetClassDesc","MasterAssetClassTbl","","","",0);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}

		public Hashtable getCompayCode() {
			
			Hashtable ht	= 	new Hashtable();
			try {
				//ht 			=	dao.getMasterTableIdsAndNameStr("storeId","storeDesc","MasterStoreTbl","","","",0);
				ht 			=	dao.getMasterTableIdsAndNameStr("assetCompanyCodeId","assetCompanyCodeDesc","MasterAssetCompanyCodeTbl","","","",0);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}

		public Hashtable getassetdepreciation() {
			
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNameStr("depreciationid","depreciationdesc","MasterDepreciationTbl","","","",0);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}	
		public Hashtable getLocation() {
			
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNameStr("assetLocationId","assetLocationDesc","MasterAssetLocationTbl","","","",0);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}	
		public Hashtable getAssetIdAndDesc(Integer compayCodeId) {
			
			try {
					if(compayCodeId >0){
					
						ht 					=	dao.getMasterTableIdsAndNamesForDistinct("assetManagementId","assetManagementDesc","AssetManagementTbl","masterAssetCompanyCodeTbl",compayCodeId,"",0);
					}else{
						ht 					=	dao.getMasterTableIdsAndNamesForDistinct("assetManagementId","assetManagementDesc","AssetManagementTbl","",0,"",0);
					}
				}catch(Exception e){
					log.error(e);
					 
			}
			return ht;
		}
		
		
		public Hashtable getSubAssetIdAndDesc(Integer compayCodeId,Integer assetDesc ) {
			
			try {
					if(compayCodeId >0){
					
						ht 					=	dao.getMasterTableIdsAndNamesForDistinct("subAssetManagementId ","subAssetManagementDesc ","SubAssetManagementTbl","masterAssetCompanyCodeTbl",compayCodeId,"assetManagementDesc",assetDesc);
					}else{
						ht 					=	dao.getMasterTableIdsAndNamesForDistinct("subAssetManagementId ","subAssetManagementDesc","SubAssetManagementTbl ","",0,"",0);
					}
				}catch(Exception e){
					log.error(e);
					 
			}
			return ht;
		}
		
		
		public Hashtable getPartyNAme() {
			
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNameStr("assetPartyId","assetPartyDesc","MasterAssetPartyNameTbl","","","",0);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}
		public ArrayList displayDailyDietSheetPrint(String floorId,String NurStatId){
		ArrayList list =null;
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try{
			session.beginTransaction();
				list	=	 (ArrayList) session.createSQLQuery("select * from table(fun_pat_diet_rpt("+floorId+","+NurStatId+"))").list();
				session.getTransaction().commit(); 
			
			}catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				
		    }finally{
				if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		//gopi
		
		 public boolean isNumber(String s) 
		 { 
		     for (int i = 0; i < s.length(); i++) 
		     if (Character.isDigit(s.charAt(i))== false) 
		         return false; 

		     return true; 
		 }	
		
		//Gopi
			public Object getObjectWithFourConditions(String tblName,String columnName,String id,String columnTwo,String lId,String columnThree,String llId,String columnFour,String lllId) {
				
				Object list	= 	new Object();
				try {
					list 			=	dao.getObjectWithFourConditions(tblName,columnName,id,columnTwo,lId,columnThree,llId,columnFour,lllId);
					
				} catch (Exception e) {
				   log.error(e);
				}
				return list; 
			}	

			public void smsMethod2(String mobile,String msg,String tempId) {
				try {
					String urlMsg = "";
					String mobileno = "";
			    	if(mobile != null) {
			    		
			    		mobileno	 =  	mobile;
				        urlMsg =msg.replaceAll(" ","%20");
			    	}
			    	Properties mailproperties  = new Properties(); 
			    	InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");
			    	try {     
			    		mailproperties.load(inStream);   
			    	} catch (IOException e) {    
			    		printStackTraceMessage(e);
						log.error(e);
					} 
					String smsUrl   = mailproperties.getProperty("url");
				    try { 	
				    	URL u = new URL(smsUrl+mobileno+"&message=" +urlMsg+"&entityId=1701159827736754941&templateId="+tempId);
				    	
				    	u.openStream(); 
				    }catch (MalformedURLException mue) {
					      log.error(mue);
				    } catch (IOException ioe) {
				    	log.error(ioe);
				    } finally { } // end of 'finally' clause	       			       
			    } catch (Exception e) {
			    	printStackTraceMessage(e);
					log.error(e);
			    }
		   }
			
			
			public void smsMethod3(String mobile,String msg,String tempId) {
				try {
					String urlMsg = "";
					String mobileno = "";
			    	if(mobile != null) {
			    		
			    		mobileno	 =  	mobile;
				        urlMsg =msg.replaceAll(" ","%20");
			    	}
			    	Properties mailproperties  = new Properties(); 
			    	InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");
			    	try {     
			    		mailproperties.load(inStream);   
			    	} catch (IOException e) {    
			    		printStackTraceMessage(e);
						log.error(e);
					} 
					String smsUrl   = mailproperties.getProperty("url");
				    try { 	
				    	URL u = new URL(smsUrl+mobileno+"&message=" +urlMsg+"&entityId=1701159827736754941&templateId="+tempId);
				    	
				    	u.openStream(); 
				    }catch (MalformedURLException mue) {
					      log.error(mue);
				    } catch (IOException ioe) {
				    	log.error(ioe);
				    } finally { } // end of 'finally' clause	       			       
			    } catch (Exception e) {
			    	printStackTraceMessage(e);
					log.error(e);
			    }
		   }
			
			
			public void smsMethod4(String mobile,String msg,String tempId) {
				try {
					String urlMsg = "";
					String mobileno = "";
			    	if(mobile != null) {
			    		
			    		mobileno	 =  	mobile;
				        urlMsg =msg.replaceAll(" ","%20");
			    	}
			    	Properties mailproperties  = new Properties(); 
			    	InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");
			    	try {     
			    		mailproperties.load(inStream);   
			    	} catch (IOException e) {    
			    		printStackTraceMessage(e);
						log.error(e);
					} 
					String smsUrl   = mailproperties.getProperty("url");
				    try { 	
				    	URL u = new URL(smsUrl+mobileno+"&message=" +urlMsg+"&entityId=1701159827736754941&templateId="+tempId);
				    	
				    	 u.openStream(); 
				    }catch (MalformedURLException mue) {
					      log.error(mue);
				    } catch (IOException ioe) {
				    	log.error(ioe);
				    } finally { } // end of 'finally' clause	       			       
			    } catch (Exception e) {
			    	printStackTraceMessage(e);
					log.error(e);
			    }
		   }

			 public ArrayList getInventoryBatchDataCheck(String matId,String storeId,String locId,String discardItem,String discardMeth) {

					ArrayList list						=   null;
					Session session 		 =	   HibernateUtil.getSessionFactory().openSession();
					try {
						list					 =	   new ArrayList();
						String query			 =	"";
						session.beginTransaction();
						if(discardItem!=null && discardItem.equalsIgnoreCase("discardItem")){
							if(matId!=null && !matId.equalsIgnoreCase("") && discardMeth.equalsIgnoreCase("Expired") ){
								query			 =	"select inv.materialDocumentId from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and inv.masterStoreTbl.storeId='"+Integer.parseInt(storeId)+"' and masterLocationTbl.locationId='"+Integer.parseInt(locId)+"'"
										+ " and inv.expDate <='"+ getCurrentServerDate()+ "' ";    
							}else if(matId!=null && !matId.equalsIgnoreCase("") && discardMeth.equalsIgnoreCase("Damaged") ){
								query			 =	"select inv.materialDocumentId from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and inv.masterStoreTbl.storeId='"+Integer.parseInt(storeId)+"' and masterLocationTbl.locationId='"+Integer.parseInt(locId)+"'"
										+ " and inv.expDate >='"+ getCurrentServerDate()+ "' ";   //Naveen
							}else{
								query			 =	"select inv.materialDocumentId from InventoryBatchTbl inv where inv.masterStoreTbl.storeId='"+Integer.parseInt(storeId)+"' and masterLocationTbl.locationId='"+Integer.parseInt(locId)+"' "
										+ " and trunc(inv.expDate) <='"+ getCurrentServerDate()+ "' ";	
							}
						}else{
							if(storeId!=null && !storeId.equalsIgnoreCase(""))
								query			 =	"select inv.materialDocumentId from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and inv.masterStoreTbl.storeId='"+Integer.parseInt(storeId)+"' and masterLocationTbl.locationId='"+Integer.parseInt(locId)+"' ";
							else
								query			 =	"select inv.materialDocumentId from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and masterLocationTbl.locationId='"+Integer.parseInt(locId)+"' ";
							
						}
						
						list 						  =    (ArrayList)session.createQuery(query).list();
						session.getTransaction().commit();
					}catch(Exception e){
						printStackTraceMessage(e);
						log.error(e);
						session.getTransaction().rollback();
					}
					finally {
						if(session.isOpen()){session.close();}
					}		
					return list;		
				
			 }
			 
			 public Date convertStringToDateFormat1(String s) {
					Date convertedDate=null;
					try{
						SimpleDateFormat dateFormat = new SimpleDateFormat("MM/yyyy");
					    convertedDate = dateFormat.parse(s);
					}catch(Exception e){
						printStackTraceMessage(e);
						log.error(e);
					}
					return convertedDate;
				}
			 public ArrayList getTableDetailsOrderByFourConditions(String tableName, String columName, String columValue , String columName1, String columValue1, String columName2, String columValue2, String columName3, String columValue3,String orderByColumn) {
					ArrayList list						  =	   null;
					Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
					try {
						list						  =	   new ArrayList();
						session.beginTransaction();
						if(columName3!=null && !columName3.equals("") && columValue3!=null && !columValue3.equals("")){
							list 						  =    (ArrayList)session.createQuery("from "+tableName+" where "+columName+" ='"+columValue+"' and "+columName1+" ='"+columValue1+"' and "+columName2+" ='"+columValue2+"' and "+columName3+" ='"+columValue3+"' order by "+orderByColumn+" asc " ).list();
						}else if(columName2!=null && !columName2.equals("") && columValue2!=null && !columValue2.equals("")){
							list 						  =    (ArrayList)session.createQuery("from "+tableName+" where "+columName+" ='"+columValue+"' and "+columName1+" ='"+columValue1+"' and "+columName2+" ='"+columValue2+"'  order by "+orderByColumn+" asc " ).list();
						}else{
							//Gopi Changed the condition for Reuse
							list 						  =    (ArrayList)session.createQuery("from "+tableName+" where "+columName+" ='"+columValue+"' and "+columName1+" ='"+columValue1+"' order by "+orderByColumn+" asc " ).list();
						}
						session.getTransaction().commit();
					}catch(Exception e){
						printStackTraceMessage(e);
						log.error(e);
						session.getTransaction().rollback();
					}
					finally {
						if(session.isOpen()){session.close();}
					}		
					return list;		
				}
			 public String getMaterialLastPurchaseOnLastFiancialYear(Integer storeid,String materialid) {
					
					String lastYearRcApprovedPrice="";
					try {
						lastYearRcApprovedPrice              = dao.getMaterialLastPurchaseOnLastFiancialYear(storeid,materialid);
					}catch(Exception e){
						 
						log.error(e);
					}
					return lastYearRcApprovedPrice;
				}
			 public String getMaterialTotalSoldQtyLastFiancialYear(Integer storeid,String materialid) {
					
					String lastYearSoldQty="";
					try {
						lastYearSoldQty              = dao.getMaterialTotalSoldQtyLastFiancialYear(storeid,materialid);
					}catch(Exception e){
						 
						log.error(e);
					}
					return lastYearSoldQty;
				}
			 public List getListObjectWithThreeConditions(String tblName,String columnName,String id,String columnTwo,String lId,String columnThree,String llId) {
					
					List list	= 	new ArrayList();
					try {
						list 			=	dao.getListObjectWithThreeConditions(tblName,columnName,id,columnTwo,lId,columnThree,llId);
						
					} catch (Exception e) {
					   log.error(e);
					}
					return list; 
				}
			//Rahiman added for auto complete start here
			 
			 public ArrayList searchOpenEpisodeInIpdForPayment(String term) {
					ArrayList list						=	 null;	
					Session session 	= 	HibernateUtil.getSessionFactory().openSession();
					try {
						list						=	 new ArrayList();
						session.beginTransaction();	
						list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,"
								+ "e.patientDetailsTbl.firstName,"
								+ "e.episodeId,"
								+ "e.episodeType,"
								+ "e.generatedDate from  EpisodeDetailsTbl e where ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%')  or (UPPER(e.episodeId) like '%"+term+"%')) and status='open' and e.episodeType IN ('ipd') order by e.generatedDate" ).setMaxResults(40).list();
						session.getTransaction().commit();
					}catch(Exception e){
						printStackTraceMessage(e);
						log.error(e);
						session.getTransaction().rollback();
					}
					finally {
						if(session.isOpen()){session.close();}
					}
					return list;
				}
			 
			 public boolean updateCurrentRunningNumberForPatient(int transactionId, int year, int serviceEntity,String currentNumber){
					boolean isUpdate=true;
					try{
						isUpdate = dao.updateCurrentRunningNumberForPatient(transactionId, year, serviceEntity, currentNumber);
					}catch(Exception e){ log.error(e);
					}
					return isUpdate;
				 }
			//Rahiman added for auto complete end here
			 
			//Added by srikar
			 
			 public Object getObjectWithTwoConditions(String tblName,String columnName,String id,String columnTwo,String lId,String columnThree) {
					
					Object list	= 	new Object();
					try {
						list 			=	dao.getObjectWithTwoConditions1(tblName,columnName,id,columnTwo,lId,columnThree);
					} catch (Exception e) {
					   log.error(e);
					}
					return list; 
				}
			 
			 public ArrayList tableDetailsListOfIpSerBilling(String tableName, String columName, String columValue,String columName2,String columValue2,String columName3, String columValue3,String columValue4) {
					ArrayList list				=	   null;
					boolean firstClause 		= 	   true;
					Session session 		    =	   HibernateUtil.getSessionFactory().openSession();
					try {
						list						  =	   new ArrayList();
						StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
						if(columName!=null && !columName.equals("") && columValue!=null && !columValue.equals("")){
							queryBuf.append(" where c."+columName+"='"+columValue+"'");
							firstClause 		= 	false;
						}if(columName2!=null && !columName2.equals("") && columValue2!=null && !columValue2.equals("")){
							queryBuf.append(firstClause ? " where " : " and ");
							queryBuf.append("  c."+columName2+"='"+columValue2+"'");
							firstClause 		= 	false;
						}
						if(columName3!=null && !columName3.equals("") &&  columName3!=null  && !columValue3.equals("")){
							queryBuf.append(firstClause ? " where " : " and ");
							queryBuf.append("  c."+columName3+" not in ('"+columValue3+"','"+columValue4+"')");
							firstClause 		= 	false;
						}
						session.beginTransaction();	
						list 						  =    (ArrayList)session.createQuery(queryBuf.toString()).list();
						session.getTransaction().commit();
					}catch(Exception e){
						printStackTraceMessage(e);
						log.error(e);
						session.getTransaction().rollback();
					}
					finally {
						if(session.isOpen()){session.close();}
					}		
					return list;
				}
			 public Hashtable getDischargeDescList(Integer id) {
					Hashtable ht = null;
					try {
						ht = getIdDescFromTbl(id);
					} catch (Exception e) {
						log.error(e);
					}
					return ht;
				
				}
				public Hashtable getIdDescFromTbl(Integer id){
					Hashtable ht 				= 	new Hashtable();
					ArrayList listOfIds 		= 	new ArrayList();
					Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			    try{
			    	session.beginTransaction();
			    	Query queryobj 			= 	session.createQuery("select m.disSummaryId,m.discDesc from MasterDischargeSummaryTbl m where m.flag='"+id+"' ");			
					Iterator it				=	queryobj.iterate();
			    	while (it.hasNext()){
						Object[] bean		=	(Object[])it.next();
						listOfIds.add(Integer.parseInt(String.valueOf(bean[0])));
						ht.put(Integer.parseInt(String.valueOf(bean[0])), String.valueOf(bean[1]));
						}
						ht.put("Ids", listOfIds);
						session.getTransaction().commit();
		             }
			    	catch(Exception e){
			    		e.printStackTrace();
			    		log.error(e);
			    		session.getTransaction().rollback();
			    	}finally{
						if(session.isOpen()){session.close();}
					}
					return ht;
				}
				public ArrayList searchOpenEpisodeOPPatients(String term) {
					ArrayList list						=	 null;	
					Session session 	= 	HibernateUtil.getSessionFactory().openSession();
					try {
						list						=	 new ArrayList();
						session.beginTransaction();	
						list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),"
								+ "e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,"
								+ "(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.status='open'),"
								+ "e.episodeId,e.episodeType,e.status,e.generatedDate,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc "
								+ "from  EpisodeDetailsTbl e where  ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%')) and status='open' and  e.episodeType in ('opd') and e.generatedDate > today - 200 order by e.generatedDate" ).setMaxResults(40).list();
						session.getTransaction().commit();
					}catch(Exception e){
						printStackTraceMessage(e);
						log.error(e);
						session.getTransaction().rollback();
					}
					finally {
						if(session.isOpen()){session.close();}
					}
					return list;
				}
				
			//Added for DR.Fullname 	
	public ArrayList searchDoctorsWithFullName(String term) {
	                ArrayList list                                                =         null;        
	                Session session         =         HibernateUtil.getSessionFactory().openSession();
	                try {
	                        list                                                =         new ArrayList();
	                        session.beginTransaction();        
	                        list = (ArrayList)session.createQuery("select e.employeeId,e.firstName,e.lastName,e.middleName,e.masterTitleTbl.titleDesc from EmpDetailsTbl e where" +
	                                        " e.masterEmpTypeTbl.empTypeId in ('1086','1106') and e.employementStatus = 'active' and ((UPPER(e.empCode) like '%"+term+"%') or (UPPER(e.firstName) like '%"+term+"%') or (UPPER(e.lastName) like '%"+term+"%') or (UPPER(e.middleName) like '%"+term+"%') ) ").setMaxResults(10).list();
	                        session.getTransaction().commit();
	                }catch(Exception e){
	                        printStackTraceMessage(e);
	                        log.error(e);
	                        session.getTransaction().rollback();
	                }
	                finally {
	                         if(session.isOpen()){session.close();}
	                }
	                return list;
	        }

	//added by varshini 21-07-2023
	public ArrayList<Object[]> searchPatientDepositReceipts(String term) {
		ArrayList<Object[]> list	=	 null;		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList<Object[]>)session.createQuery("select max(s.patientDetailsTbl.patientId),"
						+ "max(concat(' ',concat(s.patientDetailsTbl.firstName,concat(' ',s.patientDetailsTbl.lastName)))),"
						+ "max(s.splDepHeaderId),max(sm.generatedDate),max(s.printCount), max(sm.splDepModeId) from SplDepHeaderTbl s, SplDepModeTbl sm "
						+ " where s.splDepHeaderId =  sm.splDepHeaderTbl.splDepHeaderId and (UPPER(s.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(s.patientDetailsTbl.firstName) like '%"+term+"%') "
						+ "or (UPPER(s.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(s.splDepHeaderId) like '%"+term+"%')  and s.generatedDate > today - 200 group by sm.generatedTime ) order by sm.generatedTime desc").setMaxResults(40).list();

				session.getTransaction().commit();
		   }catch(Exception e){
			   printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally{
				 if(session.isOpen()){session.close();}
			}
		return list;

	}
	
	//Added for visittype
	public String getEpisodeType(String patientId){
		String payer= "";
		try{
			payer = dao.getEpisodeType(patientId);
			
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
		}
		return payer;
	}
	
	// added for fetching the multi batches in indent.....
	
	public ArrayList<DrugsVo> getDrugsInStoreForBatchNumbers(String id, String locationCode,String storeId,String discardItem,Long transefrItemId,Long qty) {
		ArrayList<DrugsVo> drugsList = new ArrayList<DrugsVo>();
		ArrayList<InventoryBatchTbl> inventoryBatchList = null;
		DrugsVo vo = null;
		Map<String,List<DrugsVo>> drugMap = new HashMap<>();
		ArrayList<DrugsVo> result = new ArrayList<DrugsVo>();
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			inventoryBatchList = (ArrayList<InventoryBatchTbl>) session.createQuery("from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+ id+ "' and inv.masterLocationTbl.locationCode='"+ locationCode+ "' and inv.masterStoreTbl.storeId='"+ storeId+ "' and inv.expDate>='"+ getCurrentServerDate()+ "' and inv.quantity >=0  order by  expDate").list();
			if (inventoryBatchList != null && inventoryBatchList.size() > 0) {
				String batchExpMrp="";
				Integer stock=0,pendingQty=0,issueStock=0;boolean flag=true;
				for (InventoryBatchTbl inventoryBatchTbl : inventoryBatchList) {
					
					vo = new DrugsVo();
						if(flag){
						if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl() != null && inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null) {
							vo.setMaterialNo(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
						}
						if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl() != null && inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null) {
							vo.setMaterialName(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMaterialDesc());
						}
						if(inventoryBatchTbl.getBatchNo()!=null){
							batchExpMrp = inventoryBatchTbl.getBatchNo();
							vo.setBatchNo(inventoryBatchTbl.getBatchNo());
						}
						if(inventoryBatchTbl.getExpDate()!=null){
							batchExpMrp = batchExpMrp+","+new SimpleDateFormat("dd/MM/yyyy").format(inventoryBatchTbl.getExpDate());
							vo.setExpDate(new SimpleDateFormat("dd/MM/yyyy").format(inventoryBatchTbl.getExpDate()));
						}
						if(qty!=null && qty!=0){
							vo.setApproveQuantity(qty);
						}
						if(inventoryBatchTbl.getQuantity()!=null){
							batchExpMrp = batchExpMrp+","+inventoryBatchTbl.getQuantity();
							stock=inventoryBatchTbl.getQuantity();
							if(pendingQty!=0){
							 if(stock>=pendingQty){
								 if(issueStock!=0){
								      vo.setIssueQuantity(Long.valueOf(pendingQty));
									}else{
									  vo.setIssueQuantity(Long.valueOf(qty));
									}
								 pendingQty= (int) (qty-qty);
								 vo.setPendingQuantity(pendingQty);
								 if(pendingQty!=0){
									 flag=true;
								 }else{
									 flag=false;
								 } 
							 }else{//batch
								 vo.setIssueQuantity(Long.valueOf(inventoryBatchTbl.getQuantity()));
								 if(pendingQty!=0){
									 pendingQty = (int) (pendingQty-inventoryBatchTbl.getQuantity());
								 }else{
								 pendingQty = (int) (qty-inventoryBatchTbl.getQuantity());}
								 vo.setPendingQuantity(pendingQty);
								 issueStock = inventoryBatchTbl.getQuantity();
								 if(pendingQty!=0){
									 flag=true;
								 }else{
									 flag=false;
								 }
								}
						  }else{
							  if(stock>=qty){//not batch
									if(issueStock!=0){
								      vo.setIssueQuantity(Long.valueOf(qty-issueStock));
									}else{
									  vo.setIssueQuantity((qty));
									}
								 pendingQty= (int) (qty-qty);
								 vo.setPendingQuantity(pendingQty);
								 if(pendingQty!=0){
									 flag=true;
								 }else{
									 flag=false;
								 }
								}else{//batch
								 vo.setIssueQuantity(Long.valueOf(inventoryBatchTbl.getQuantity()));
								 if(pendingQty!=0){
									 pendingQty = (int) (pendingQty-inventoryBatchTbl.getQuantity());
								 }else{
								 pendingQty = (int) (qty-inventoryBatchTbl.getQuantity());}
								 vo.setPendingQuantity(pendingQty);
								 issueStock = inventoryBatchTbl.getQuantity();
								 if(pendingQty!=0){
									 flag=true;
								 }else{
									 flag=false;
								 }
								}
						  }
						}
						if(inventoryBatchTbl.getMrp()!=null){
							batchExpMrp = batchExpMrp+","+String.valueOf(inventoryBatchTbl.getMrp());
							vo.setPrice(String.valueOf(inventoryBatchTbl.getMrp()));
						}
						if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMasterBaseUnitTbl() != null) {
							vo.setUomId(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMasterBaseUnitTbl().getBaseUnitId());
						}
						if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMasterBaseUnitTbl() != null) {
							vo.setUom(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMasterBaseUnitTbl().getBaseUnitDesc());
						}
						if(batchExpMrp!=null && !batchExpMrp.equals("")){
							vo.setBatchExpMrp(batchExpMrp);
						}
						if(transefrItemId!=null && transefrItemId!=0l){
						  vo.setTransferItemId(transefrItemId);
						}if(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc()!=null  && !inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc().equals("")){
						  vo.setGenerics(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
						}
						
						drugsList.add(vo);
					}
				}
			}
			//added by varshini for removing more than one records having zero qty 
			
			for(DrugsVo drug:drugsList) {
				if(drugMap.containsKey(drug.getMaterialNo())) {
					drugMap.get(drug.getMaterialNo()).add(drug);
				}else {
					List<DrugsVo> newList = new ArrayList<>();
					newList.add(drug);
					drugMap.put(drug.getMaterialNo(), newList);
				}
			}
			
			//process each grp of drugs
			for(Map.Entry<String, List<DrugsVo>> entry: drugMap.entrySet()) {
				List<DrugsVo> drugList = entry.getValue();
				List<DrugsVo> nonZeroDrugs = new ArrayList<>();
				DrugsVo zeroDrug = null;
				//seperate non-zero and zero drugs
				for(DrugsVo drug:drugsList) {
					if(drug.getIssueQuantity() == 0) {
						zeroDrug =drug;
					}else {
						nonZeroDrugs.add(drug);
					}
				}
				//add all non-zero drugs to the result
				result.addAll(nonZeroDrugs);
				//if no non-zero drugs,add the zero batch
				if(nonZeroDrugs.isEmpty() && zeroDrug!=null ) {
					result.add(zeroDrug);
				}
			}
			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		//return drugsList;
		return result;
	}

	public ArrayList searchMaterialsForIndentGeneralOrder1(String term) {
		ArrayList list				=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
		    list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.materialServiceSpId,e.materialDesc,e.masterMaterialGroupSpTbl.materialGroupSpId,e.masterDepartmentTbl.deptId from  MsMatServiceHeaderSpTbl e where (e.mtposMara in ('LEIS','NORM','ZER1','ZLEI','ZCON','ZACO','ZAPH','ZLBI','ZLGN','ZLHE','ZLHI','ZLMI','ZLPL','ZPHA','ZGEN','ZLBB','ZDSP') and e.deleteFlag='0' and e.isStockable='1')  and ((UPPER(e.materialDesc) like '%"+term+"%') or (UPPER(e.materialServiceSpId) like '%"+term+"%') or (UPPER(e.basicMaterialDesc) like '%"+term+"%'))").setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	 public ArrayList getInventoryBatchDataCheck1(String matId,String storeId,String locId,String discardItem,String discardMeth) {
			ArrayList list						=   null;
			Session session 		 =	   HibernateUtil.getSessionFactory().openSession();
			try {
				list					 =	   new ArrayList();
				String query			 =	"";
				session.beginTransaction();
				if(discardItem!=null && discardItem.equalsIgnoreCase("discardItem")){
					if(matId!=null && !matId.equalsIgnoreCase("") && discardMeth.equalsIgnoreCase("Expired") ){
						query			 =	"select inv.materialDocumentId from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and inv.masterStoreTbl.storeId='"+Integer.parseInt(storeId)+"' and masterLocationTbl.locationId='"+Integer.parseInt(locId)+"'"
								+ " and trunc(inv.expDate) <='"+ getCurrentServerDate()+ "' ";
					}else if(matId!=null && !matId.equalsIgnoreCase("") && discardMeth.equalsIgnoreCase("Damaged") ){
						query			 =	"select inv.materialDocumentId from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and inv.masterStoreTbl.storeId='"+Integer.parseInt(storeId)+"' and masterLocationTbl.locationId='"+Integer.parseInt(locId)+"'"
								+ " and trunc(inv.expDate) >='"+ getCurrentServerDate()+ "' ";
					}else{
						query			 =	"select inv.materialDocumentId from InventoryBatchTbl inv where inv.masterStoreTbl.storeId='"+Integer.parseInt(storeId)+"' and masterLocationTbl.locationId='"+Integer.parseInt(locId)+"' "
								+ " and trunc(inv.expDate) <='"+ getCurrentServerDate()+ "' ";	
					}
				}else{
					if(storeId!=null && !storeId.equalsIgnoreCase(""))
						query			 =	"select inv.materialDocumentId from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and inv.masterStoreTbl.storeId='"+Integer.parseInt(storeId)+"' and masterLocationTbl.locationId='"+Integer.parseInt(locId)+"' ";
					else
						query			 =	"select inv.materialDocumentId from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and masterLocationTbl.locationId='"+Integer.parseInt(locId)+"' ";
					
				}
				
				list 						  =    (ArrayList)session.createQuery(query).list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.close();}
			}		 
			return list;		
		}
	
		public ArrayList getIndentMaterialDetailsForScreen1(String materialId,String storeId,String discardItems,String batchNo,String discardId,String locationId,String stockRecon,String discardMeth) {
			ArrayList list = null;
			Session session = HibernateUtil.getSessionFactory().openSession(); 
			try {
				list = new ArrayList();
				session.beginTransaction();
				if(materialId!=null && !materialId.equalsIgnoreCase("") && discardItems==null ){
					if(stockRecon!=null && stockRecon.equalsIgnoreCase("stockRecon")){
						if(storeId!=null && !storeId.equalsIgnoreCase("")){
							list = (ArrayList) session.createQuery(" select i.msMatServiceHeaderSpTbl.materialServiceSpId,"
									+ "i.msMatServiceHeaderSpTbl.materialDesc,"
									+ "i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitId,"
									+ "i.masterLocationTbl.locationId,"
									+ "i.quantity,"
									+ "i.batchNo,"
									+ "i.materialDocumentId,"
									+ "i.expDate,"
									+ "i.quantity,"
									+ "i.mrp,"
									+ "i.masterStoreTbl.storeDesc,"
									+ "i.masterStoreTbl.storeId from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.masterStoreTbl.storeId='"+storeId+"' and i.expDate >='"+getCurrentServerDate()+"' ").list();
						}else{
							list = (ArrayList) session.createQuery(" select i.msMatServiceHeaderSpTbl.materialServiceSpId,"+ "i.msMatServiceHeaderSpTbl.materialDesc,"+ "i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitId,"
								+ "i.masterLocationTbl.locationId,"
								+ "i.masterLocationTbl.locationId,"
								+ "i.batchNo,"
								+ "i.masterLocationTbl.locationId,"
								+ "i.expDate,"
								+ "i.masterLocationTbl.locationId,"
								+ "i.mrp,"
								+ "i.masterLocationTbl.locationId,"
								+ "i.masterLocationTbl.locationId from InventoryBatchTbl i where i.masterLocationTbl.locationId ='"+locationId+"' and i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.expDate >='"+getCurrentServerDate()+"'"
										+ " group by i.msMatServiceHeaderSpTbl.materialServiceSpId,i.msMatServiceHeaderSpTbl.materialDesc,i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitId,"
										+ "i.masterLocationTbl.locationId,i.batchNo,i.expDate,i.mrp").list();
						}
					}else{
						if(storeId!=null && !storeId.equalsIgnoreCase("")){
							list = (ArrayList) session.createQuery(" select i.msMatServiceHeaderSpTbl.materialServiceSpId,"
									+ "i.msMatServiceHeaderSpTbl.materialDesc,"
									+ "i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitId,"
									+ "i.masterLocationTbl.locationId,"
									+ "i.quantity,"
									+ "i.batchNo,"
									+ "i.materialDocumentId,"
									+ "i.expDate,"
									+ "i.quantity from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.masterStoreTbl.storeId='"+storeId+"' and i.quantity>0 and i.expDate >='"+getCurrentServerDate()+"' ").list();
						}else{	
							list = (ArrayList) session.createQuery(" select i.msMatServiceHeaderSpTbl.materialServiceSpId,"
									+ "i.msMatServiceHeaderSpTbl.materialDesc,"
									+ "i.msMatServiceHeaderSpTbl.masterBaseUnitTbl.baseUnitId,"
									+ "i.masterLocationTbl.locationId,"
									+ "i.quantity,"
									+ "i.batchNo,"
									+ "i.materialDocumentId,"
									+ "i.expDate,"
									+ "i.quantity from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId='"+materialId+"' and i.quantity>0 and i.expDate >='"+getCurrentServerDate()+"' ").list();
						}
							
					}
				}else{}
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return list;
		}
		
		public ArrayList<DrugsVo> getDrugsMasterForBatchNumbers1(String id, String locationCode,String storeId,String discardItem) {
			ArrayList<DrugsVo> drugsList = new ArrayList<DrugsVo>();
			ArrayList<InventoryBatchTbl> inventoryBatchList = null;
			DrugsVo vo = null;
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				if(discardItem!=null && discardItem.equalsIgnoreCase("discardItem")){
						if(id!=null && !id.equalsIgnoreCase("")){
							inventoryBatchList = (ArrayList<InventoryBatchTbl>) session.createQuery("from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+ id+ "' and inv.masterLocationTbl.locationCode='"+ locationCode+ "' and inv.masterStoreTbl.storeId='"+ storeId+ "' and trunc(inv.expDate) <='"+ getCurrentServerDate()+ "' and inv.quantity > 0 order by  expDate").list();
						}else{
							inventoryBatchList = (ArrayList<InventoryBatchTbl>) session.createQuery("from InventoryBatchTbl inv where  inv.masterLocationTbl.locationCode='"+ locationCode+ "' and inv.masterStoreTbl.storeId='"+ storeId+ "' and trunc(inv.expDate) <='"+ getCurrentServerDate()+ "' and inv.quantity > 0 order by  expDate").list();
						}
				}else{
					inventoryBatchList = (ArrayList<InventoryBatchTbl>) session.createQuery("from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+ id+ "' and inv.masterLocationTbl.locationCode='"+ locationCode+ "' and inv.masterStoreTbl.storeId='"+ storeId+ "' and trunc(inv.expDate) >='"+ getCurrentServerDate()+ "' and inv.quantity > 0 order by  expDate").list();
				}	
				
				if (inventoryBatchList != null && inventoryBatchList.size() > 0) {
					for (InventoryBatchTbl inventoryBatchTbl : inventoryBatchList) {
						GoodsReceiveItemTbl goodsReceive = (GoodsReceiveItemTbl) session.createQuery("from GoodsReceiveItemTbl gr where gr.batchNo='"+ inventoryBatchTbl.getBatchNo()+ "' and gr.msMatServiceHeaderSpTbl.materialServiceSpId='"+ id+ "' order by gr.goodsReceiveHeaderTbl.generatedTime desc ").setMaxResults(1).uniqueResult();
						
							vo = new DrugsVo();
							if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl() != null) {
								vo.setMaterialNo(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
							}
							if(inventoryBatchTbl.getBatchNo()!=null){
								vo.setBatchNo(inventoryBatchTbl.getBatchNo());
							}
							if(inventoryBatchTbl.getMrp()!=null){
								vo.setPrice(String.valueOf(inventoryBatchTbl.getMrp()));
							}
							if(inventoryBatchTbl.getQuantity()!=null){
								vo.setQuantity(Double.valueOf(inventoryBatchTbl.getQuantity()));
							}
							if(inventoryBatchTbl.getMaterialDocumentId()!=null){
								vo.setMaterialDocumentId(inventoryBatchTbl.getMaterialDocumentId());
							}
							if(inventoryBatchTbl.getMasterLocationTbl()!=null){
								vo.setPlant(inventoryBatchTbl.getMasterLocationTbl().getLocationId().toString());
							}
							if(inventoryBatchTbl.getMasterStoreTbl()!=null){
								vo.setStorageLoc(inventoryBatchTbl.getMasterStoreTbl().getStoreId().toString());
							}
							if(inventoryBatchTbl.getExpDate()!=null){
								vo.setExpDate(new SimpleDateFormat("dd/MM/yyyy").format(inventoryBatchTbl.getExpDate()));
							}
							if(inventoryBatchTbl.getProductionDate()!=null){
								vo.setMfgDate(new SimpleDateFormat("dd/MM/yyyy").format(inventoryBatchTbl.getProductionDate()));
							}
							if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl() != null) {
								vo.setGenericName(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
							}
							if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMasterBaseUnitTbl() != null) {
								vo.setUom(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMasterBaseUnitTbl().getBaseUnitDesc());
							}
							vo.setVatPer("");
							//cgst
							if(goodsReceive!=null && goodsReceive.getCgstpercentage()!=null && !goodsReceive.getCgstpercentage().equals("")){
								vo.setCgstId(goodsReceive.getCgstpercentage().getGstTaxId());
								vo.setCgstPer(goodsReceive.getCgstpercentage().getTaxRate());
							}
							//sgst
							if(goodsReceive!=null && goodsReceive.getSgstpercentage()!=null && !goodsReceive.getSgstpercentage().equals("")){
								vo.setSgstId(goodsReceive.getSgstpercentage().getGstTaxId());
								vo.setSgstPer(goodsReceive.getSgstpercentage().getTaxRate());
							}
							//igst
							if(goodsReceive!=null && goodsReceive.getIgstpercentage()!=null && !goodsReceive.getIgstpercentage().equals("")){
								vo.setIgstId(goodsReceive.getIgstpercentage().getGstTaxId());
								vo.setIgstPer(goodsReceive.getIgstpercentage().getTaxRate());
							}
							drugsList.add(vo);
						//}
					}
				}
				session.getTransaction().commit();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			return drugsList;
		}
		
		public Hashtable getFromStoreBasedOnLoc1(Integer locId) {
			
			Hashtable ht	= 	new Hashtable();
			try {
				Byte cStore =0;
				ht 			=	dao.getFromStoreBasedOnLoc2("storeId","storeDesc","MasterStoreTbl","centeralStore",cStore,locId);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}

		
		//Added by srikar for save opd registraion screen
		
		public Hashtable getEmployeeListForEncounter() {
			Hashtable ht 					= 	null;
			try {
				ht = dao.getEmployeeIdsAndFullNameForEncounter();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
			}
			return ht;
		}
		
		public Hashtable getNursingStationListForOp() {
			Hashtable ht 					= 	null;
			try {
				ht = dao.getNursingStationList();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
			}
			return ht;
		}
		public Hashtable getBedListForOp() {
			Hashtable ht 					= 	null;
			try {
				ht = dao.getBedListHt();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
			}
			return ht;
		}
		
		public Hashtable getUnitsList() {
			Hashtable ht 					= 	null;
			try {
				ht = dao.getUnitsIdsAndFullName();
			} catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
			}
			return ht;
		}
		
		public Object getObjectWithThreeConditions(String tblName,String columnName,String id,String columnTwo,String lId,String columnThree,String llId) {
			
			Object list	= 	new Object();
			try {
				list 			=	dao.getObjectWithThreeConditions(tblName,columnName,id,columnTwo,lId,columnThree,llId);
				
			} catch (Exception e) {
			   log.error(e);
			}
			return list; 
		}
		
		public Hashtable getPatientPrisTemplateData(String header) {
			Hashtable ht 			= 	null;
			try {
				ht 					=	dao.getMasterTableIdsAndNames1("Id","templeteName","OpPrescriptionTemplateTbl","",0,"Header",header,"","");	
			}catch(Exception e){
				 
				log.error(e);
			}
			return ht;
		}

		
		public Hashtable getConditionTypeList2() {
			
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNames2("masterStoreTbl.storeId","masterStoreTbl.storeDesc","StoreAssignmentTbl","",0,"",0);
			} catch (Exception e) {
			   log.error(e);
			}
			return ht; 
		}
		
		//Added by srikar for delete a service 
		public List getObjectListWithTwoConditions(String tblName,String columnName,String id,String columnTwo,String lId) {
			
			List list	= 	new ArrayList();
			try {
				list 			=	dao.getObjectListWithTwoConditions(tblName,columnName,id,columnTwo,lId);
				
			} catch (Exception e) {
			   log.error(e);
			}
			return list; 
		}
		public List getObjectListWithThreeConditions(String tblName,String columnName,String id,String columnTwo,String lId,String columnThree,String llId) {
			
			List list	= 	new ArrayList();
			try {
				list 			=	dao.getObjectListWithThreeConditions(tblName,columnName,id,columnTwo,lId,columnThree,llId);
				
			} catch (Exception e) {
			   log.error(e);
			}
			return list; 
		}
		//Added by srikar for OP Prescription note
		public boolean updateDS(Object bean) {
			boolean flag 		= 	false;
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				session.update(bean);
				session.getTransaction().commit();
				flag 				= 	true;
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally{
				 if(session.isOpen()){session.close();}
			}
			return flag;
		}

		public ArrayList checkAdmissionDetails(String episodeId){
			
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			ArrayList list = null;
			try {
				list						=	 new ArrayList();
				session.beginTransaction();
				list							=	 (ArrayList)session.createQuery("select p.admissionDetails,(select m.genderDesc from MasterGenderTbl m where m.genderId=p.masterGenderTbl.genderId) from PatientPhysicianAdviceTbl p where p.episodeDetailsTbl.episodeId='"+episodeId+"' order by p.patientPhysicianAdviceId desc").setMaxResults(1).list();	
				session.getTransaction().commit();
			}  catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return list;
		}
		
		public String getCurrentRunningNumberForEpisodeCreationMAMS(int id,int year) {
			String nextNumber=null;
			try{
				nextNumber = dao.getCurrentRunningNumberForEpisodeCreationMAMS(id,year);
	 		}catch(Exception e){ log.error(e);
			}
			return nextNumber;
		}
		
		public boolean updateCurrentRunningNumberForEpisodeMAMS(int id,String currentNumber){
			boolean isUpdate=true;
			try{
				isUpdate = dao.updateCurrentRunningNumberForEpisodeMAMS(id,currentNumber);
			}catch(Exception e){ log.error(e);
			}
			return isUpdate;
		 }
		
		public ArrayList searchPatientOPWiseEncounter(String term) {
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	

				list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.mobile,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,e.patientDetailsTbl.dob,e.patientDetailsTbl.masterGenderTbl.genderDesc,concat(' ',concat(e.patientDetailsTbl.corrHsno,concat(' , ',e.patientDetailsTbl.corrStreet),concat(' , ',e.patientDetailsTbl.corrCity))),e.episodeId,e.patientDetailsTbl.fatherName,e.patientDetailsTbl.motherName,e.patientDetailsTbl.spouseName from  EpisodeDetailsTbl e where e.episodeType='opd' and e.opId is null and " +
						 " ((UPPER(e.episodeId) like '%"+term+"%') or UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')   or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%')) " ).setMaxResults(50).list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				 if(session.isOpen()){session.close();}
			}
			return list;
		}
		
		public Hashtable getBedListByNursingStation(Integer nursingStationId) {
			try {
				ht 					=	dao.getMasterTableIdsAndNames2("bedId","bedName","MasterBedTbl","nursingCategoryTbl.masterNursingStationTbl.nursingStationId",nursingStationId,"bedStatus","Active","currentStatus","A");
			}catch(Exception e){
				 
				log.error(e);
			}
			return ht;
		}
		public Object getObjectWithTwoConditionsUniqueResult(String tblName,String columnName,String id,String columnTwo,String lId) {
			
			Object list	= 	new Object();
			try {
				list 			=	dao.getObjectWithTwoConditionsUniqueResult(tblName,columnName,id,columnTwo,lId);
				
			} catch (Exception e) {
			   log.error(e);
			}
			return list; 
		}

		
		public Hashtable getTransaction(){
			Integer emptyIntegerValue	=	0;
			String emptyStringValue		=	"";
			Hashtable ht				= 	null;
			try{
				ht 						=	dao.getMasterTableIds("masterTransactionTypesTbl.transactionTypeId","masterTransactionTypesTbl.transactionTypeDesc","MasterRoleAssignmentTbl","isScreenDisplay",1,emptyStringValue,emptyIntegerValue);
			} catch(Exception e){
			 
			   log.error(e);
			}
			return ht; 
		}
		
		public ArrayList searchRtOpenEpisodeForModifyScreen(String term) {
			
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select ep.mobile from PatientDetailsTbl ep where ep.patientId=e.patientDetailsTbl.patientId and e.status='open'),e.episodeId,e.episodeType,e.status,e.generatedDate from  EpisodeDetailsTbl e where  e.status='open' and e.episodeType in ('rtd') and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%'))  " ).setMaxResults(40).list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.clear();session.close();}
			}
			return list;
		}
		public ArrayList searchEpisodeRtIp(String term) {
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId ),e.episodeId,e.episodeType,e.status,e.generatedDate,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc from  EpisodeDetailsTbl e where  e.episodeType IN ('rtd','ipd') and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%'))  order by e.generatedDate" ).setMaxResults(40).list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.clear();session.close();}
			}
			return list;
		}	
		
		public ArrayList searchStatusOpen1RtFor(String term) {
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.status='open'),e.episodeId,e.episodeType,e.status,e.generatedDate,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc from  EpisodeDetailsTbl e where  e.status='open' and e.episodeType='rtd' and  ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%'))  order by e.generatedDate" ).setMaxResults(40).list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				if(session.isOpen()){session.clear();session.close();}
			}
			return list;
		}
		
		public ArrayList<EpisodeServiceRenderedTbl> getRtTotalRtdPackageService(RtdPackageHdrPatientTbl rtdPack){
			
			ArrayList<EpisodeServiceRenderedTbl> al	= 	new ArrayList<EpisodeServiceRenderedTbl>();
			try {
				al 			=	dao.getRtTotalRtdPackageService(rtdPack);
			} catch (Exception e) {
			 
			   log.error(e);
			}
			return al; 
		}
		public String getCurrentRunningNumberForCertificate(int transactionId, int year, int serviceEntity) {
			String nextNumber=null;
			try{
				nextNumber = dao.getCurrentRunningNumberForCertificate(transactionId, year, serviceEntity);
	 		}catch(Exception e){ log.error(e);
			}
			return nextNumber;
		}
		public long getDaysCount(long fromDate, long toDate) {
			long diff = toDate - fromDate;
			long diffdays = diff / (1000L * 60 * 60 * 24);
			return diffdays;
		}
		public boolean updateCurrentRunningNumberForCertificate(int transactionId, int year, int serviceEntity,String currentNumber){
			boolean isUpdate=true;
			try{
				isUpdate = dao.updateCurrentRunningNumberForCertificate(transactionId, year, serviceEntity, currentNumber);
			}catch(Exception e){ log.error(e);
			}
			return isUpdate;
		}
		public String convertDatetoAgeEpi(String dobDate) {
			
			int age_mon = 0;
			int age_year = 0;
			String age = "";
			
			SimpleDateFormat df = 	new SimpleDateFormat(getDateFormat());
			String convertedDate	=	convertDateFormat1(dobDate,getDateFormat(),"dd/MM/yyyy");
			Date dob;
			try {
				dob 			= 	df.parse(convertedDate);
				if(dob!=null)   {
					if (dob.after(new Date(System.currentTimeMillis()))) {
						
					} else {
						Calendar c = Calendar.getInstance();
						Date currDate = new java.sql.Date(c.getTimeInMillis());
						if(dob!=null){
							if (currDate.getDate() >= dob.getDate()) {
								if (currDate.getMonth() >= dob.getMonth()) {
									age_mon = ((currDate.getMonth() + 1) - (dob.getMonth() + 1));
									age_year = currDate.getYear() - dob.getYear();
								} else {
									age_mon =((currDate.getMonth() + 1 + 12) - (dob.getMonth() + 1));
									age_year = ((currDate.getYear() - 1) - dob.getYear());
								}
							} else {
								if (new GregorianCalendar().isLeapYear(currDate.getYear())) {
								} else {
								}
								if (currDate.getMonth() > dob.getMonth()) {
									age_mon = (currDate.getMonth() - (dob.getMonth() + 1));
									age_year = currDate.getYear() - dob.getYear();
								} else {
									age_mon = ((currDate.getMonth() + 12) - (dob.getMonth() + 1));
									age_year = ((currDate.getYear() - 1) - dob.getYear());
								}
							}
						}
					}
					if(age_year != 0) {
						if(age_year == 1) {
							age		=	age_year+ " Y "; 
						} else {
							age	=	age_year+" Y ";
						} 
					} if(age_mon != 0) {
						if(age_mon == 1) {
							age		=	age+age_mon+ " M "; 
						} else {
							age	=	age+age_mon+" M ";
						}
					}
					
				}
			} catch (Exception e) {
				 printStackTraceMessage(e);
				log.error(e);
			}
			return age;
		}
		public String getCurrentRunningNumberAndUpdateWithYearForERP1(int transactionId, int year, int serviceEntity,String emptyString){
			String recieptId=null;
			try{
				recieptId = dao.getCurrentRunningNumberAndUpdateWithYearForERP1(transactionId, year, serviceEntity,emptyString);
			}catch(Exception e){ log.error(e);
			}
			return recieptId;
		}
		public Hashtable getVenderListForPharmacy(Integer userLocId){
			Hashtable ht				= 	null;
			try{
				ht 						=	dao.getVenderListForPharmacy("masterVendorTbl.vendorId","masterVendorTbl.vendorDesc","VendorValidityDetailsTbl","masterVendorTbl.msVendorTypeTbl.vendorTypeId","1014","masterVendorTbl.vendorStatus","Active","status","1","fromValidity","toValidity","masterVendorTbl.masterLocationTbl.locationId",userLocId);
			} catch(Exception e){
			 
			   log.error(e);
			}
			return ht; 
		}
		
		//Added for deposite bill re-print by srikar
		public ArrayList<Object[]> searchDepositPatientWiseReceipts(String term) {
			ArrayList<Object[]> list	=	 null;		
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				    list						=	 new ArrayList();
					session.beginTransaction();	
					list 						=    (ArrayList<Object[]>)session.createQuery("select p.splDepHeaderTbl.patientDetailsTbl.patientId,concat(' ',concat(p.splDepHeaderTbl.patientDetailsTbl.firstName,concat(' ',p.splDepHeaderTbl.patientDetailsTbl.lastName))),p.splDepHeaderTbl.patientDetailsTbl.masterGenderTbl.genderDesc,(select pp.mobile from PatientDetailsTbl pp where pp.patientId=p.splDepHeaderTbl.patientDetailsTbl.patientId),p.splDepModeId,p.splDepHeaderTbl.splDepHeaderId,p.generatedDate,p.amount from  SplDepModeTbl p where   (p.splDepHeaderTbl.depositedAmount>0) and ((UPPER(p.splDepHeaderTbl.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(p.splDepHeaderTbl.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(p.splDepHeaderTbl.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(p.splDepHeaderTbl.patientDetailsTbl.mobile) like '%"+term+"%'))  order by generatedDate desc").setMaxResults(40).list();
					session.getTransaction().commit();
			   }catch(Exception e){
				   printStackTraceMessage(e);
					log.error(e);
					session.getTransaction().rollback();
				}
				finally{
					 if(session.isOpen()){session.clear();session.close();}
				}
			return list;
		}
		
		//Added by srikar for deposite re-prints
		public String getGSTIN(){
			String hospitalName = "";
			try {     
				hospitalName	=	dao.getGSTIN();  
			} catch (Exception e) {    
				log.error(e);
			}
			return hospitalName;
		}
		
		
		    //Added for deposite refund bill re-print by srikar
				public ArrayList<Object[]> searchDepositrefundPatientWiseReceipts(String term) {
					ArrayList<Object[]> list	=	 null;		
					Session session 	= 	HibernateUtil.getSessionFactory().openSession();
					try {
						    list						=	 new ArrayList();
							session.beginTransaction();	
							list 						=    (ArrayList<Object[]>)session.createQuery("select p.depositRefundTbl.patientDetailsTbl.patientId,concat(' ',concat(p.depositRefundTbl.patientDetailsTbl.firstName,concat(' ',p.depositRefundTbl.patientDetailsTbl.lastName))),p.depositRefundTbl.patientDetailsTbl.masterGenderTbl.genderDesc,(select pp.mobile from PatientDetailsTbl pp where pp.patientId=p.depositRefundTbl.patientDetailsTbl.patientId),p.multiModeRefundId,p.depositRefundTbl.refundId,p.generatedDate,p.depositRefundTbl.totalRefundAmount from  DepositRefundDetailsTbl p where   (p.depositRefundTbl.totalRefundAmount>0) and ((UPPER(p.depositRefundTbl.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(p.depositRefundTbl.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(p.depositRefundTbl.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(p.depositRefundTbl.patientDetailsTbl.mobile) like '%"+term+"%'))  order by generatedDate desc").setMaxResults(40).list();
							session.getTransaction().commit();
					   }catch(Exception e){
						   printStackTraceMessage(e);
							log.error(e);
							session.getTransaction().rollback();
						}
						finally{
							 if(session.isOpen()){session.clear();session.close();}
						}
					return list;
				}

		// added by anilkumar for the Physical Examination.
		
public boolean deleteFromTableInt(String table,String column1,String ids,String id) {
			
			boolean flag 					= 	false;
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();	
				StringBuffer query			=	new StringBuffer("delete from "+table);
				if(column1!=null && !column1.equals("") && ids!=null && !ids.equals("")){
					query.append(" where "+column1+"='"+ids+"'" );
				}
				if(id!=null && id!=""){
					query.append(" where "+column1+"='"+id+"' " );
				}
				session.createQuery(query.toString()).executeUpdate();
				session.getTransaction().commit();
				flag 						= 	true;
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				 if(session.isOpen()){session.close();}
			}
			return flag;
		}
			
		
   public Hashtable getMovementTypeListUpdate(){
					Integer emptyIntegerValue	=	0;
					String emptyStringValue		=	"";
					Hashtable ht				= 	null;
					try{
						ht 						=	dao.getMasterTableIdsAndNamesUpdate("movementTypeId","movementTypeDesc","MasterMovementTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
					} catch(Exception e){
					 
					   log.error(e);
					}
					return ht; 
				}
   
 //Added by srikar for IP Investigation Bill reprint 
   public ArrayList<Object[]> searchIpPatientWiseReceipts(String term) {
		ArrayList<Object[]> list = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			list = new ArrayList();
			session.beginTransaction();
					
					list 						= 	(ArrayList<Object[]>)session.createQuery("select p.patientDetailsTbl.patientId,"
							+ "concat(' ',concat(p.patientDetailsTbl.firstName,concat(' ',p.patientDetailsTbl.lastName))),"
							+ "p.episodeDetailsTbl.episodeId,"					//4
							+ "p.receiptId,"
							+ "p.printCount,"
							+ "p.generatedDate,"
							+ "p.patientPaymentHeaderTbl.billNo from  PaymentDetailsTbl p"
							+ " where  SUBSTR (p.receiptId,1,4) IN ('IPAR','') and( (UPPER(p.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(p.patientDetailsTbl.firstName) like '%"+term+"%')or (UPPER(p.patientDetailsTbl.lastName) like '%"+term+"%') or  (UPPER(p.episodeDetailsTbl.episodeId) like '%"+term+"%')  or (UPPER(p.receiptId) like '%"+term+"%') and p.generatedDate > today - 100) order by generatedDate desc").setMaxResults(40).list();
			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return list;
	}
   //End here
  // added by varshini for OT
   public ArrayList searchPatientsForOT(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			  list 						=    (ArrayList)session.createQuery("select  e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,e.patientDetailsTbl.mobile,(select p.masterPatientSourceTbl.patientSourceDesc from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId),e.patientDetailsTbl.masterInterPatCategoryTbl.interPatCategoryPer "
					+ "                             from  EpisodeDetailsTbl e where e.episodeType in ('ipd','dac','emg') and e.status='open' and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%')   or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%')) " ).setMaxResults(40).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
  
   
 //Added by srikar for ActiveDietTypes
   public Hashtable getDietTypeByActiveStatus() {
		Hashtable ht 					= 	null;
		try {
			ht = dao.getActiveDietType();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
   
   // added by anilkumar
   public ArrayList<EpisodeServiceRenderedTbl> getHlckEpiosdeServiceRenderedList(String patId, String episodeId){
		
		ArrayList<EpisodeServiceRenderedTbl>	list	=	new ArrayList<EpisodeServiceRenderedTbl>();
		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
		try{	  
			 session.beginTransaction();
			
			String  sql 	=	"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"'"+
					" and e.episodeDetailsTbl.status='open' and e.deleteFlag=1 and e.authorizeFlag=0  "+
					"and e.serviceRenderedId not in(select p.episodeServiceRenderedTbl.serviceRenderedId from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"+patId+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"')";

			list= (ArrayList)session.createQuery(sql).list();
			 session.getTransaction().commit();
	     }catch(Exception e) {
			session.getTransaction().rollback();
			log.error(e);
	     }finally{
		     if(session.isOpen()){
		    	 session.close();
		     }
		 }
		return list;
	}

// Sets form file data to uploads, when struts predefined library fails to set upload data.
   public void setUploadFilesWhenDataNotFilledWithPredefinedLibrary(ActionForm form, PatientDetailsTbl bean, List myFiles) {
		  if (myFiles.isEmpty() && !form.getMultipartRequestHandler().getFileElements().isEmpty()) {
		      Hashtable<String, FormFile> filesTable = form.getMultipartRequestHandler().getFileElements();
		      
		      // Check if the Hashtable contains any keys
		      if (!filesTable.isEmpty()) {
		          Iterator<String> iterator = filesTable.keySet().iterator();
		          int index = 0;
		          while (iterator.hasNext()) {
		              String key = iterator.next();
		              FormFile file = filesTable.get(key);
		              bean.setUploads(index++, file);
		          }
		      } else {
		          // Hashtable is empty
		          System.out.println("Hashtable is empty.");
		      }
		  }
		 if (myFiles.isEmpty() && !form.getMultipartRequestHandler().getFileElements().isEmpty()) {
	           Hashtable<String, FormFile> filesTable = form.getMultipartRequestHandler().getFileElements();
			   // Check if the Hashtable contains any keys
	            if (!filesTable.isEmpty()) {
	               Iterator<String> iterator = filesTable.keySet().iterator();
	               int index = 0;
	               while (iterator.hasNext()) {
	                   String key = iterator.next();
	                   FormFile file = filesTable.get(key);
	                   if(file != null && (file.getFileName() != null && !"".equalsIgnoreCase(file.getFileName()))) {
	                	   bean.setUploads(index++, file);
	                   }
	                  
	               }
	           } else {
	              System.out.println("Hashtable is empty."); // Hashtable is empty
	           }
	       }
		}

   public void setUploadFilesWhenDataNotFilledWithPredefined(ActionForm form, PatientClinicalRecordTbl bean, List myFiles) {
		if(myFiles.isEmpty() && !form.getMultipartRequestHandler().getFileElements().isEmpty()) {
			Hashtable filesTable = form.getMultipartRequestHandler().getFileElements();
				filesTable.size();
			Iterator iterator = filesTable.keySet().iterator();
			int index = 0; //bean.getAadharCard();
			while (iterator.hasNext()) {
			    String key = (String) iterator.next();
			   if(key!=null) {
			   
			   }
			    FormFile file = (FormFile) filesTable.get(key);
			  //!file.getFileName().isEmpty() &&
			     bean.setUploads(index++, file);
			    
			}
		}
	}

   
   

   //added by varshini
   public ArrayList<DrugsVo> getDrugsForOutPatient(String id) {
		ArrayList<DrugsVo> drugsList = new ArrayList<DrugsVo>();
		DrugsVo vo = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
					GoodsReceiveItemTbl goodsReceive = (GoodsReceiveItemTbl) session.createQuery("from GoodsReceiveItemTbl gr where  gr.msMatServiceHeaderSpTbl.materialServiceSpId='"+ id+ "' order by gr.goodsReceiveHeaderTbl.generatedTime desc ").setMaxResults(1).uniqueResult();
					if (goodsReceive != null) {
						vo = new DrugsVo();
						if (goodsReceive.getMsMatServiceHeaderSpTbl() != null) {
							vo.setMaterialNo(goodsReceive.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
						}
						if (goodsReceive.getGoodsReceiveHeaderTbl().getMasterMovementTypeTbl() != null) {
							vo.setMovementType(goodsReceive.getGoodsReceiveHeaderTbl().getMasterMovementTypeTbl().getMovementTypeDesc());
						}
						String s1 = new String("B0001");
						vo.setBatchNo(s1);
						vo.setPrice(String.valueOf("0.0"));
						vo.setQuantity(Double.valueOf(goodsReceive.getQtyReceived()));
						vo.setMaterialDocumentId(goodsReceive.getGoodsReceiveHeaderTbl().getMaterialDocumentId());
						vo.setPlant(goodsReceive.getMasterLocationTbl().getLocationId().toString());
						vo.setLocation(goodsReceive.getMasterLocationTbl().getLocationDesc().toString());
						String s2 = new String("1003");
						vo.setStorageLoc(s2);
						 String s3 = new String("31/12/2060");
						vo.setExpDate(s3);
						vo.setMfgDate(new SimpleDateFormat("dd/MM/yyyy").format(goodsReceive.getDateOfProduction()));
						if (goodsReceive.getMsMatServiceHeaderSpTbl() != null) {
							vo.setGenericName(goodsReceive.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
						}
						if (goodsReceive.getMsMatServiceHeaderSpTbl().getMasterBaseUnitTbl() != null) {
							vo.setUom(goodsReceive.getMsMatServiceHeaderSpTbl().getMasterBaseUnitTbl().getBaseUnitDesc());
						}
						if(goodsReceive.getVatPercentage()!=null){
							vo.setVatPer(goodsReceive.getVatPercentage().toString());
						}
						//cgst
						if(goodsReceive.getCgstpercentage()!=null){
							vo.setCgstId(goodsReceive.getCgstpercentage().getGstTaxId());
							vo.setCgstPer(goodsReceive.getCgstpercentage().getTaxRate());
						}
						//sgst
						if(goodsReceive.getSgstpercentage()!=null){
							vo.setSgstId(goodsReceive.getSgstpercentage().getGstTaxId());
							vo.setSgstPer(goodsReceive.getSgstpercentage().getTaxRate());
						}
						
						//Igst
						if(goodsReceive.getIgstpercentage()!=null){
							vo.setIgstId(goodsReceive.getIgstpercentage().getGstTaxId());
							vo.setIgstPer(goodsReceive.getIgstpercentage().getTaxRate());
						}
						if(goodsReceive!=null && goodsReceive.getMsMatServiceHeaderSpTbl()!=null && goodsReceive.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !goodsReceive.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
							vo.setHsnCode(goodsReceive.getMsMatServiceHeaderSpTbl().getHsnCode());
						}
						drugsList.add(vo);
					}
			
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return drugsList;
	}

   public String getPrefix() {
		
		String prefix = "";
		Properties mailproperties  = new Properties(); 
   	InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");
   	try {     
   		mailproperties.load(inStream);   
   	} catch (IOException e) {    
			log.error(e);
		} 
   	prefix = mailproperties.getProperty("prefix");
		return prefix;
	}
   //varshini

   public Hashtable getPatUploadDocIdAndName(String patId) {
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNamesForDistinctString("patientUploadRptId","patientUploadRptId","PatientUploadReportTbl","patientDetailsTbl.patientId",patId,"",0);	
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
   public void smsOTPMethod(String mobile,String msg) {
		try {
			String urlMsg = "";
			String mobileno = "";
	    	if(mobile != null) {
	    		mobileno	 =  	mobile;
		        urlMsg =msg.replaceAll(" ","%20");
	    	}
	    	Properties mailproperties  = new Properties(); 
	    	InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");
	    	try {     
	    		mailproperties.load(inStream);   
	    	} catch (IOException e) {    
	    		printStackTraceMessage(e);
				log.error(e);
			} 
			String smsUrl   = mailproperties.getProperty("otpurl");
		    try { 	
		    	URL u 	=	new URL(smsUrl+""+mobileno+"&message="+urlMsg+"&service=T&sender=RCFHMS");
		    	u.openStream(); 
		    }catch (MalformedURLException mue) {
			      log.error(mue);
		    } catch (IOException ioe) {
		    	log.error(ioe);
		    } finally { } // end of 'finally' clause	       			       
	    } catch (Exception e) {
	    	printStackTraceMessage(e);
			log.error(e);
	    }
  }
   public String getAmbulanceNo(){
		String PhNO = "";
		try {     
			PhNO	=	dao.getAmbulanceNo();  
		} catch (Exception e) {    
			log.error(e);
		}
		return PhNO;
	}
   
   public List getObjectListWithTwoConditionsForPhyDoctorNotes(String tblName,String columnName,String id,String columnTwo,String lId) {
		log.info("-----: getObjectWithTwoConditions Method :-----");
		List list	= 	new ArrayList();
		try {
			list 			=	dao.getObjectListWithTwoConditionsForPhyDoctorNotes(tblName,columnName,id,columnTwo,lId);
			
		} catch (Exception e) {
		   log.error(e);
		}
		return list; 
	}
   //varshini-- getPatOldRecordsPath
   public String getPatOldRecordsPath(){
		String patientoldRecordPath = "";
		try {     
			patientoldRecordPath	=	dao.getPatOldRecordsPath();  
		} catch (Exception e) {    
			log.error(e);
		}
		return patientoldRecordPath;
	}

   public String getTempPatientMobileFromPatientId(String patId) {
		String desc = "";
		try {
			desc =dao.getDescFromId("tempPatientId","tempMobileNo","TemporaryPatientTbl",patId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return desc;
	}
   public String encryptAESECB256Data(String data, String key) {
       try {
           byte[] keyBytes = key.getBytes(StandardCharsets.UTF_8);
           SecretKeySpec secretKeySpec = new SecretKeySpec(keyBytes, "AES");
           Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
           cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec);

           // Add padding to the data
           int blockSize = cipher.getBlockSize();
           int paddingLength = blockSize - (data.length() % blockSize);
           StringBuilder paddedData = new StringBuilder(data);
           for (int i = 0; i < paddingLength; i++) {
               paddedData.append((char) paddingLength);
           }
           byte[] paddedBytes = paddedData.toString().getBytes(StandardCharsets.UTF_8);

           // Encrypt the data
           byte[] encryptedBytes = cipher.doFinal(paddedBytes);

           // Convert encrypted bytes to hexadecimal string
           StringBuilder hexString = new StringBuilder();
           for (byte b : encryptedBytes) {
               hexString.append(String.format("%02x", b));
           }
           return hexString.toString();
       } catch (Exception e) {
           e.printStackTrace();
           return null;
       }
   }
   public Date convertStringToDateFormatYYYYMMDD(String s) {
	    Date convertedDate = null;
	    try {
	        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
	        convertedDate = dateFormat.parse(s);
	    } catch (ParseException e) {
	        log.error("Error parsing date: " + s, e);
	    }
	    return convertedDate;
	}
   public String getSchedulingDetails(String id,String dateColumn) {
		
		String scheduleID	=	"";
		try {
			scheduleID		=	dao.getSchedulingDetails(id,dateColumn);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return scheduleID; 
	}
   public ArrayList roasteredAvailableDoctorsListforSechduling(Integer id){
		ArrayList list				=	new ArrayList();
		try{
			list					=	dao.roasteredAvailableDoctorsListforSechduling(id);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
   //addded by vittal
   public Hashtable getRoaster1(Integer deptId,Integer resouceTypeId) {
		
		try {
			if(deptId==1024){
				ht 						=	dao.getMasterTableIdsAndNamesForDistinct1("employeeId","firstName","employementStatus","EmpDetailsTbl","masterEmpTypeTbl.empTypeId",resouceTypeId,"",0);
			}else{
				ht 						=	dao.getMasterTableIdsAndNamesForDistinct1("employeeId","firstName","employementStatus","EmpDetailsTbl","masterEmpTypeTbl.empTypeId",resouceTypeId,"masterDepartmentTblByDeptId.deptId",deptId);
			}
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
   public Hashtable getRoasterWithoutDept1(Integer resouceTypeId) {
		
		try {
				ht 						=	dao.getMasterTableIdsAndNamesForDistinct1("employeeId","firstName","employementStatus","EmpDetailsTbl","masterEmpTypeTbl.empTypeId",resouceTypeId,"",0);
		}catch(Exception e){
			 
			log.error(e);
		}
		return ht;
	}
   public ArrayList getPricingMatrixList(Integer patCatId,Integer rateTypeId,Integer deptId,Long matGrpId) {
		ArrayList list						=	 null;		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			if(deptId!=null && !deptId.equals("") && deptId!=0){
			    list 						=    (ArrayList)session.createQuery(" from  MasterPricingMatrixItemTbl m where m.masterPricingMatrixHeaderTbl.masterPatientcategoryTbl.patientCategoryId='"+patCatId+"' and m.masterPricingMatrixHeaderTbl.masterRateTypeTbl.rateTypeId='"+rateTypeId+"' and m.masterMaterialGroupSpTbl.materialGroupSpId='"+matGrpId+"' and m.masterDepartmentTbl.deptId='"+deptId+"' and m.billingType='Free of Cost'" ).list();
			}else{
				list 						=    (ArrayList)session.createQuery(" from  MasterPricingMatrixItemTbl m where m.masterPricingMatrixHeaderTbl.masterPatientcategoryTbl.patientCategoryId='"+patCatId+"' and m.masterPricingMatrixHeaderTbl.masterRateTypeTbl.rateTypeId='"+rateTypeId+"' and m.masterMaterialGroupSpTbl.materialGroupSpId='"+matGrpId+"' and m.billingType='Free of Cost'" ).list();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
   public ArrayList getPricingMatrixListinRx(Integer patCatId,Integer rateTypeId,Integer deptId,Long matGrpId) {
		ArrayList list						=	 null;		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			if(deptId!=null && !deptId.equals("") && deptId!=0){
			    list 						=    (ArrayList)session.createQuery(" from  MasterPricingMatrixItemTbl m where m.masterPricingMatrixHeaderTbl.masterPatientcategoryTbl.patientCategoryId='"+patCatId+"' and m.masterPricingMatrixHeaderTbl.masterRateTypeTbl.rateTypeId='"+rateTypeId+"' and m.masterMaterialGroupSpTbl.materialGroupSpId='"+matGrpId+"' and m.masterDepartmentTbl.deptId='"+deptId+"' and m.billingType='Free of Cost'" ).list();
			}
			if(list.size()==0){
			    list 						=    (ArrayList)session.createQuery(" from  MasterPricingMatrixItemTbl m where m.masterPricingMatrixHeaderTbl.masterPatientcategoryTbl.patientCategoryId='"+patCatId+"' and m.masterPricingMatrixHeaderTbl.masterRateTypeTbl.rateTypeId='"+rateTypeId+"' and m.masterMaterialGroupSpTbl.materialGroupSpId='"+matGrpId+"' and m.masterDepartmentTbl.deptId is null and m.billingType='Free of Cost'" ).list();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}  
   //varshini
   public void setUploadFilesWhenDataNotFilledWithPredefinedLibraryForEncounter(ActionForm form, EpisodeDetailsTbl bean, List myFiles) {
		 if (myFiles.isEmpty() && !form.getMultipartRequestHandler().getFileElements().isEmpty()) {
	           Hashtable<String, FormFile> filesTable = form.getMultipartRequestHandler().getFileElements();
			   // Check if the Hashtable contains any keys
	            if (!filesTable.isEmpty()) {
	               Iterator<String> iterator = filesTable.keySet().iterator();
	               int index = 0;
	               while (iterator.hasNext()) {
	                   String key = iterator.next();
	                   FormFile file = filesTable.get(key);
	                   if(file != null && (file.getFileName() != null && !"".equalsIgnoreCase(file.getFileName()))) {
	                	   bean.setUploads(index++, file);
	                   }
	                  
	               }
	           } else {
	              System.out.println("Hashtable is empty."); // Hashtable is empty
	           }
	       }
		}
   
   //Added by srikar for Vaccination Chart
   public Integer getMaxId(String table,String column){
		
		int maxId=0;
		try{
			maxId=dao.getMaxId(table,column);
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
	}
		return maxId;
	}
   
   public ArrayList<PediatricImmunizationItemTbl> getVaccineImmunizationValues(String patientId){
       
       Session session                   =      HibernateUtil.getSessionFactory().openSession();
       ArrayList<PediatricImmunizationItemTbl> immunizationBeanList = new ArrayList<PediatricImmunizationItemTbl>();
       try{
          session.beginTransaction();
          immunizationBeanList       =(ArrayList<PediatricImmunizationItemTbl>)tableDetailsListForVac("PediatricImmunizationItemTbl", "patientDetailsTbl.patientId", patientId, "", "", "", "");
       
          //request.setAttribute("immunizationBeanList", immunizationBeanList);
          session.getTransaction().commit();
       }catch(Exception e){
              printStackTraceMessage(e);
              log.error(e);
              session.getTransaction().rollback();
       }finally {
          if(session.isOpen()){
                session.close();
          }
       }
       return immunizationBeanList;
 }
   public ArrayList tableDetailsListForVac(String tableName, String columName, String columValue,String columName2,String columValue2,String columName3, String columValue3) {
		ArrayList list				=	   null;
		boolean firstClause 		= 	   true;
		Session session 		    =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
			if(columName!=null && !columName.equals("") && columValue!=null && !columValue.equals("")){
				queryBuf.append(" where c."+columName+"='"+columValue+"'");
				firstClause 		= 	false;
			}
			if(tableName=="AllergyDetailsTbl"){
				String columValue2d="Reopen";
				if(columName2!=null && !columName2.equals("") && columValue2!=null && !columValue2.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append("  c."+columName2+" in ('"+columValue2+"','"+columValue2d+"')");
					firstClause 		= 	false;
				}
			}else{
				if(columName2!=null && !columName2.equals("") && columValue2!=null && !columValue2.equals("")){
					queryBuf.append(firstClause ? " where " : " and ");
					queryBuf.append("  c."+columName2+"='"+columValue2+"'");
					firstClause 		= 	false;
				}
			}
			if(columName3!=null && !columName3.equals("") &&  columName3!=null  && !columValue3.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName3+"='"+columValue3+"'");
				firstClause 		= 	false;
			}
			queryBuf.append(" order by c.itemId asc");
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
   
   public ArrayList<PediatricImmunizationItemTbl> getVaccineImmunizationNewRowValues(String patientId) {
		ArrayList vaccineNewRowslist						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			vaccineNewRowslist						=	 new ArrayList();
			session.beginTransaction();	
			
			vaccineNewRowslist 						=    (ArrayList<PediatricImmunizationItemTbl>)tableDetailsListForVac("PediatricImmunizationItemTbl", "patientDetailsTbl.patientId", patientId, "newRowFlag", "1", "", "");
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally{
			if(session.isOpen()){session.close();}
		}
		return vaccineNewRowslist;
	}
   //End
 //added by vittal for save roaster
   public ArrayList getChangeHistorySaveRoaster(String id,String id2,String tableName,String tableName1){
		ArrayList list				=	new ArrayList();
		try{
			list					=	dao.getChangeHistorySaveRoaster(id,id2,tableName,tableName1);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
   public ArrayList<DrugsVo> getDrugsMasterFromOpdDbClick(String id, String locationCode,String storeId,String epiType,int qty,Integer locId) {
		ArrayList<DrugsVo> drugsList = new ArrayList<DrugsVo>();
		ArrayList<InventoryBatchTbl> inventoryBatchList = null;
		DrugsVo vo = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			//and inv.masterLocationTbl.locationCode='"+locationCode+"'
			inventoryBatchList = (ArrayList<InventoryBatchTbl>)session.createQuery("from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+id+"'  and inv.masterStoreTbl.storeId='"+storeId+"' and trunc(inv.expDate) >='"+getCurrentServerDate()+"' and inv.quantity > 0 order by  expDate asc" ).list();
			if (inventoryBatchList != null && inventoryBatchList.size() > 0) {
				for (InventoryBatchTbl inventoryBatchTbl : inventoryBatchList) {
					GoodsReceiveItemTbl goodsReceive = (GoodsReceiveItemTbl) session.createQuery("from GoodsReceiveItemTbl gr where gr.batchNo='"+ inventoryBatchTbl.getBatchNo()+ "' and gr.msMatServiceHeaderSpTbl.materialServiceSpId='"+ id+ "' and gr.masterLocationTbl.locationId='"+locId+"' and gr.isApproved=1 order by gr.expiryDate asc ").setMaxResults(1).uniqueResult();
					if (goodsReceive != null) {
						vo = new DrugsVo();
						if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl() != null) {
							vo.setMaterialNo(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
						}
						if (goodsReceive.getGoodsReceiveHeaderTbl().getMasterMovementTypeTbl() != null) {
							vo.setMovementType(goodsReceive.getGoodsReceiveHeaderTbl().getMasterMovementTypeTbl().getMovementTypeDesc());
						}
						vo.setBatchNo(inventoryBatchTbl.getBatchNo());
						
						vo.setQuantity(Double.valueOf(inventoryBatchTbl.getQuantity()));
						vo.setMaterialDocumentId(inventoryBatchTbl.getMaterialDocumentId());
						vo.setPlant(inventoryBatchTbl.getMasterLocationTbl().getLocationId().toString());
						if(inventoryBatchTbl!=null && inventoryBatchTbl.getExpDate()!=null && !inventoryBatchTbl.getExpDate().equals(""))
							vo.setExpDate(new SimpleDateFormat("dd/MM/yyyy").format(inventoryBatchTbl.getExpDate()));
						if(goodsReceive!=null && goodsReceive.getDateOfProduction()!=null && !goodsReceive.getDateOfProduction().equals("") )
							vo.setMfgDate(new SimpleDateFormat("dd/MM/yyyy").format(goodsReceive.getDateOfProduction()));
						if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl() != null) {
							vo.setGenericName(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getBasicMaterialDesc());
						}
						if (inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMasterBaseUnitTbl() != null) {
							vo.setUom(inventoryBatchTbl.getMsMatServiceHeaderSpTbl().getMasterBaseUnitTbl().getBaseUnitDesc());
						}
						if(goodsReceive.getVatPercentage()!=null){
							vo.setVatPer(goodsReceive.getVatPercentage().toString());
						}
						vo.setStorageLoc(inventoryBatchTbl.getMasterStoreTbl().getStoreId().toString());
						if(epiType!=null && epiType.equalsIgnoreCase("opd")){
							//calculation for netAmount
							Double totalCgstSgst=0.00;
							Double netAmount=0.00;
							if(goodsReceive.getCgstpercentage()!=null && goodsReceive.getSgstpercentage()!=null ){
								totalCgstSgst=(100+goodsReceive.getCgstpercentage().getTaxRate()+goodsReceive.getSgstpercentage().getTaxRate());
								netAmount=(goodsReceive.getMrp()/totalCgstSgst)*100;
							}
							//cgst
							Double cgstAmt = 0.00;
							if(goodsReceive.getCgstpercentage()!=null){
								vo.setCgstId(goodsReceive.getCgstpercentage().getGstTaxId());
								cgstAmt = goodsReceive.getCgstpercentage().getTaxRate();
								vo.setCgstPer(cgstAmt);
								cgstAmt	=	(((netAmount*qty)*(goodsReceive.getCgstpercentage().getTaxRate()))/100D);
							}
							if(cgstAmt!=null){
								vo.setCgstAmt(cgstAmt);
								// cgstAmt = goodsReceive.getCgstamount();
							}
							//sgst
							Double sgstAmt=0.00;
							if(goodsReceive.getSgstpercentage()!=null){
								vo.setSgstId(goodsReceive.getSgstpercentage().getGstTaxId());
								sgstAmt = goodsReceive.getSgstpercentage().getTaxRate();
								vo.setSgstPer(sgstAmt);
								sgstAmt	=	(((netAmount*qty)*(goodsReceive.getSgstpercentage().getTaxRate()))/100D);
							}
							if(sgstAmt!=null){
								vo.setSgstAmt(sgstAmt);
							  	//sgstAmt	=	goodsReceive.getSgstamount();
							}
							//Igst
							Double igstAmt =0.00;
							if(goodsReceive.getIgstpercentage()!=null){
								vo.setIgstId(goodsReceive.getIgstpercentage().getGstTaxId());
								igstAmt = goodsReceive.getIgstpercentage().getTaxRate();
								vo.setIgstPer(igstAmt);
								igstAmt	=	(((netAmount*qty)*(goodsReceive.getIgstpercentage().getTaxRate()))/100D);
							}
							if(igstAmt!=null){
								vo.setIgstAmt(igstAmt);
							}
							//rate
							Double matRate=0.00;
							if(sgstAmt!=null || igstAmt!=null){
								matRate = ((netAmount*100)/(sgstAmt+igstAmt+cgstAmt+100));
							}
						}
					
							vo.setPrice(String.valueOf(goodsReceive.getMrp()));
						 	
						}
						if(goodsReceive!=null && goodsReceive.getMsMatServiceHeaderSpTbl()!=null && goodsReceive.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !goodsReceive.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
							vo.setHsnCode(goodsReceive.getMsMatServiceHeaderSpTbl().getHsnCode());
						}
						drugsList.add(vo);
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return drugsList;
	}
   //Addede by vittal
   public String getTestDescFromdietGrp(Integer dietGrp) {
		String desc = "";
		try {
			desc =dao.getTestDescFromdietGrp("dietGrpId","dietGrpDesc","MasterDietGrpTbl",dietGrp);
		} catch (Exception e) {
			log.error(e);
		}
		return desc;
	}
   public ArrayList getTableDetailsOrderBy(String tableName, String columName, String columValue,String orderByColumn,Integer locId) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
			if(columValue!=null && !columValue.equals("")){
				if(orderByColumn!=null && !orderByColumn.equalsIgnoreCase("") && orderByColumn!=null && orderByColumn.length()>4 && orderByColumn.substring(0, 5).equalsIgnoreCase("entOr") && tableName.equalsIgnoreCase("EntitleCatServiceMapTbl")){
					list 						  =    (ArrayList)session.createQuery("from "+tableName+" where "+columName+" ='"+columValue+"' and entitleCatServiceMapCode='"+orderByColumn.substring(5)+"' and entitleCatServiceMapStatus='A' and masterLoctionTbl.locationId ='"+locId+"' " ).list();
				}else{
					list 						  =    (ArrayList)session.createQuery("from "+tableName+" where "+columName+" ='"+columValue+"' order by "+orderByColumn+" asc " ).list();
				}
			}else{
				list 						  =    (ArrayList)session.createQuery("from "+tableName+" ").list();
			}
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}		
		return list;		
	}
   //end vittal

   public String getPatientFullName2(PatientDetailsTbl patBean){
		String patientFullName = "";
		try{
			if(patBean!=null){
				if(patBean.getMasterTitleTbl()!=null && patBean.getMasterTitleTbl().getTitleDesc()!=null && !patBean.getMasterTitleTbl().getTitleDesc().equals("")){
					patientFullName = patBean.getMasterTitleTbl().getTitleDesc();
				}
				if(patBean.getFirstName()!=null && !patBean.getFirstName().equals("")){
					patientFullName = patientFullName+" "+patBean.getFirstName();
				}
				if(patBean.getMiddleName()!=null && !patBean.getMiddleName().equals("")){
					patientFullName = patientFullName+" "+patBean.getMiddleName();
				}
				if(patBean.getLastName()!=null && !patBean.getLastName().equals("")){
					if(patBean.getLastName().equals(".")) {
						//do nothing
					}else {
					   patientFullName = patientFullName+" "+patBean.getLastName();
					}
				}
			}
		}catch(Exception e){
			log.error(e);
			 
		}
		return patientFullName;
	}
 public String getPatientName2(PatientDetailsTbl patBean){
		String patientFullName = "";
		try{
			if(patBean!=null){
				if(patBean.getFirstName()!=null && !patBean.getFirstName().equals("")){
					patientFullName = patientFullName+" "+patBean.getFirstName();
				}
				if(patBean.getLastName()!=null && !patBean.getLastName().equals("")){
					if(patBean.getLastName().equals(".")) {
						//do nothing
					}else {
					   patientFullName = patientFullName+" "+patBean.getLastName();
					}
				}
			}
		}catch(Exception e){
			log.error(e);
			 
		}
		return patientFullName;
	}
   public String getPatientSourceId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("patientSourceId","patientSourceDesc","MasterPatientSourceTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
  public String getGenderId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("genderId","genderDesc","MasterGenderTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
  public String getBloodGroupId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("bloodGroupId","bloodGroupDesc","MasterBloodGroupTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
  public String getLanguageId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("languageId","languageDesc","MasterLanguageTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
  public String getRelationId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("relationId","relationDesc","MasterRelationTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
  public String getInsuranceCompanyId(Integer Id) {
		String desc = "";
		try {
			desc =dao.getDescFromId("insuranceCompanyId","insuranceCompanyCode","MasterInsuranceCompanyTbl",Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
  public Hashtable getMedicalInstructionList(){
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getMasterTableIdsAndNameMedInst("medicalInstructionId","medicalInstructionDesc","MasterMedicalInstructionTbl","","","",0);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}

  public Object getObjectforVilats(String tblName,String columnName,String id,int ids,long lId) {
		
		Object list	= 	new Object();
		try {
			list 			=	dao.getObjectforVilats(tblName,columnName,id,ids,lId);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return list; 
	}

  //added by varshini
  public ArrayList<Object> getRoasterSlotDetailsByDoctor(Long id,String dateColumn) {
		
		ArrayList<Object> roasterId	=	null;
		try {
			roasterId		=	dao.getRoasterSlotDetailsByDoctor(id,dateColumn);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return roasterId; 
	}

//CGSL Requisition reprint autocomplete data. Added by Gopi.Ch
  public ArrayList<Object[]> searchRequisitionBillInput(String term,String searchType) {
		ArrayList<Object[]> list	=	 null;		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list						=	 new ArrayList<Object[]>();
			if(searchType!=null && !searchType.isEmpty() && searchType.equalsIgnoreCase("orderId")) {
			   list = (ArrayList<Object[]>) session.createSQLQuery(
					   			"SELECT rpd.patient_id AS patientId, rpd.first_name AS firstName, rpd.last_name AS lastName, ed.episode_id AS episodeId, r.order_id AS orderId " +
							    "FROM patient_prescribe_drugs_tbl r " +
							    "JOIN patient_details_tbl rpd ON r.patient_id = rpd.patient_id " +
							    "JOIN episode_details_tbl ed ON r.episode_id = ed.episode_id " +
							    "WHERE r.isDeleted = 0 AND " +
							    "(UPPER(rpd.patient_id) LIKE :term OR " +
							    "UPPER(rpd.first_name) LIKE :term OR " +
							    "UPPER(rpd.last_name) LIKE :term OR " +
							    "UPPER(r.order_id) LIKE :term OR " +
							    "UPPER(ed.episode_id) LIKE :term) " +
							    "GROUP BY rpd.patient_id, ed.episode_id, r.order_id, rpd.first_name, rpd.last_name " +
							    "UNION ALL " +
							    "SELECT esrpd.patient_id AS patientId, esrpd.first_name AS firstName, esrpd.last_name AS lastName, esred.episode_id AS episodeId, esr.order_id AS orderId " +
							    "FROM episode_service_rendered_tbl esr " +
							    "JOIN patient_details_tbl esrpd ON esr.patient_id = esrpd.patient_id " +
							    "JOIN episode_details_tbl esred ON esr.episode_id = esred.episode_id " +
							    "WHERE esr.delete_flag = 1 AND " +
							    "(UPPER(esrpd.patient_id) LIKE :term OR " +
							    "UPPER(esrpd.first_name) LIKE :term OR " +
							    "UPPER(esrpd.last_name) LIKE :term OR " +
							    "UPPER(esr.order_id) LIKE :term OR " +
							    "UPPER(esred.episode_id) LIKE :term) " +
							    "GROUP BY esrpd.patient_id, esred.episode_id, esr.order_id, esrpd.first_name, esrpd.last_name " +
							    "ORDER BY orderId DESC"
							)
							.setParameter("term", "%" + term.toUpperCase() + "%")
							.setMaxResults(40)
							.list();


			}else{
				list = (ArrayList<Object[]>) session.createSQLQuery(
						"SELECT rpd.patient_id AS col_0_0, rpd.first_name AS col_1_0, rpd.last_name AS col_2_0, ed.episode_id AS col_3_0 " +
							    "FROM patient_prescribe_drugs_tbl r " +
							    "JOIN patient_details_tbl rpd ON r.patient_id = rpd.patient_id " +
							    "JOIN episode_details_tbl ed ON r.episode_id = ed.episode_id " +
							    "WHERE r.isDeleted = 0 AND " +
							    "(UPPER(rpd.patient_id) LIKE :term OR " +
							    "UPPER(rpd.first_name) LIKE :term OR " +
							    "UPPER(rpd.last_name) LIKE :term OR " +
							    "UPPER(r.order_id) LIKE :term OR " +
							    "UPPER(ed.episode_id) LIKE :term) " +
							    "GROUP BY rpd.patient_id, ed.episode_id, r.order_id, rpd.first_name, rpd.last_name " +
							    "UNION " +
							    "SELECT esrpd.patient_id AS col_0_0, esrpd.first_name AS col_1_0, esrpd.last_name AS col_2_0, esred.episode_id AS col_3_0 " +
							    "FROM episode_service_rendered_tbl esr " +
							    "JOIN patient_details_tbl esrpd ON esr.patient_id = esrpd.patient_id " +
							    "JOIN episode_details_tbl esred ON esr.episode_id = esred.episode_id " +
							    "WHERE esr.delete_flag = 1 AND " +
							    "(UPPER(esrpd.patient_id) LIKE :term OR " +
							    "UPPER(esrpd.first_name) LIKE :term OR " +
							    "UPPER(esrpd.last_name) LIKE :term OR " +
							    "UPPER(esr.order_id) LIKE :term OR " +
							    "UPPER(esred.episode_id) LIKE :term) " +
							    "GROUP BY esrpd.patient_id, esred.episode_id, esr.order_id, esrpd.first_name, esrpd.last_name " +
							    "ORDER BY col_3_0 DESC"
							)
							.setParameter("term", "%" + term.toUpperCase() + "%")
							.setMaxResults(40)
							.list();

			}
				session.getTransaction().commit();
		   }catch(Exception e){
			   printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally{
				 if(session.isOpen()){session.close();}
			}
		return list;
	}
  public static Date addDays(Date date, int days)
  {
      Calendar cal = Calendar.getInstance();
      cal.setTime(date);
      cal.add(Calendar.DATE, days); //minus number would decrement the days
      return cal.getTime();
  }
  public boolean getMedicalAdmissionServiceRenderedId(Integer Id) {
	  boolean medAdminSerRenId = false;
		try {
			medAdminSerRenId =dao.getMedicalAdmissionServiceRenderedId(Id);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return medAdminSerRenId;
  }
  public boolean isRecordPresentInPackageGroupTestTbl(PackageGroupTestTbl packageGroupTestTbl) {
	  boolean medAdminSerRenId = false;
		try {
			medAdminSerRenId =dao.isRecordPresentInPackageGroupTestTbl(packageGroupTestTbl);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return medAdminSerRenId;
  }
  public boolean isRecordPresentInLabResultMcTbl(LabSampleMcTbl labSampleMcTbl) {
	  boolean medAdminSerRenId = false;
		try {
			medAdminSerRenId =dao.isRecordPresentInLabResultMcTbl(labSampleMcTbl);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return medAdminSerRenId;
  }
  public boolean isRecordPresentInLabSampleMcTbl(LabSampleMcTbl labSampleMcTbl) {
	  boolean medAdminSerRenId = false;
		try {
			medAdminSerRenId =dao.isRecordPresentInLabSampleMcTbl(labSampleMcTbl);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return medAdminSerRenId;
  }
  public boolean isRecordPresentInRadiologyPatientAcknowledgementTbl(RadiologyPatientAcknowledgementTbl radiologyPatientAcknowledgementTbl) {
	  boolean medAdminSerRenId = false;
		try {
			medAdminSerRenId =dao.isRecordPresentInRadiologyPatientAcknowledgementTbl(radiologyPatientAcknowledgementTbl);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return medAdminSerRenId;
  }
  public boolean isRecordPresentInRadiologyPatientResultTbl(RadiologyPatientResultTbl radiologyPatientResultTbl) {
	  boolean medAdminSerRenId = false;
		try {
			medAdminSerRenId =dao.isRecordPresentInRadiologyPatientResultTbl(radiologyPatientResultTbl);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return medAdminSerRenId;
  }
  //added by varshini
//added by varshini
  public ArrayList<Object> getRosterDetailsList(Date frmDte,Date toDte,long s1) {
		ArrayList<Object> list			=	new ArrayList<Object>();
		Session session 				= 	null;
		SimpleDateFormat sdf 			= 	new SimpleDateFormat(getDateFormat());
		try {
			session  					=	HibernateUtil.getSessionFactory().openSession();	
			session.beginTransaction();
			if(toDte!=null){
				Calendar cal			=	Calendar.getInstance();
				cal.setTime(toDte);
				cal.add(Calendar.DAY_OF_YEAR, 1);
				Date tDate	=	cal.getTime();
				 // Get the current time 
				LocalTime currentTime = LocalTime.now();
		        // Define the format for time
		        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
		         // Convert to string
		        String timeStr = currentTime.format(formatter);
	            DateFormat timeFormatter =	new SimpleDateFormat("HH:mm:ss");
	            DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            //get the current date
	            long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				
				/*String qry	=	"select fromTime,toTime,rosterHeaderTbl.rosterId from RosterDetailedTbl r where r.rosterHeaderTbl.empDetailsTbl.employeeId="+s1+" and r.date >= '"+sdf.format(frmDte)+"' and r.date < '"+sdf.format(tDate)+"' "
						+ " and r.toTime > '"+dateFormatter.format(timeFormatter.parse(timeStr))+"' order by r.fromTime";
				*/
	            String qry = "select fromTime, toTime, rosterHeaderTbl.rosterId from RosterDetailedTbl r "
	                    + "where r.rosterHeaderTbl.empDetailsTbl.employeeId = " + s1 + " "
	                    + "and r.date >= '" + sdf.format(frmDte) + "' "
	                    + "and r.date < '" + sdf.format(tDate) + "' "
	                    + "and (r.date != '" + sdf.format(resultdate) + "' or r.toTime > '" + dateFormatter.format(timeFormatter.parse(timeStr)) + "') "
	                    + "order by r.fromTime";
	            list		=	(ArrayList<Object>)session.createQuery(qry).list();
			}
			session.getTransaction().commit();		
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;

	}
   //added by varshini
  public ArrayList tableDetails1(String tableName, String columName, String columValue,String columName1) {
		ArrayList list	=	   null;
		try {
			list		=	dao.tableDetails1(tableName, columName, columValue,columName1);
		}catch(Exception e){
			log.error(e);
		}		
		return list;		
	}
      public ArrayList<PatientClinicalImagesTbl> getClinicalImageData(String patientId, String episodeId) {
          ArrayList<PatientClinicalImagesTbl> list = new ArrayList<>();
          Session session = HibernateUtil.getSessionFactory().openSession();

          try {
              session.beginTransaction();

              String hql = "SELECT e FROM PatientClinicalImagesTbl e " +
                           "WHERE e.patientDetailsTbl.patientId = :patientId " +
                           "AND e.episodeDetailsTbl.episodeId = :episodeId";

              Query query = session.createQuery(hql);
              query.setParameter("patientId", patientId);
              query.setParameter("episodeId", episodeId);
              list = (ArrayList<PatientClinicalImagesTbl>) query.list();
              session.getTransaction().commit();

          } catch (Exception e) {
              e.printStackTrace();
              if (session.getTransaction().isActive()) {
                  session.getTransaction().rollback();
              }
          } finally {
              if (session != null && session.isOpen()) {
                  session.close();
              }
          }

          return list;
      }
      public String getPathForPatientImages(){
  		String patientoldRecordPath = "";
  		try {     
  			patientoldRecordPath	=	dao.getPathForPatientImages();  
  		} catch (Exception e) {    
  			log.error(e);
  		}
  		return patientoldRecordPath;
  	}
    
   // added by anilkumar for check the condition medical leave.
      public int getLatestNumberOfDays(String patientId ,String episodeId) throws Exception {
    	    Session session = HibernateUtil.getSessionFactory().openSession();
    	    int latestNumberOfDays = 0; 
    	    try {
    	        session.beginTransaction();

    	        String query = "select e.numberOfDays " +
    	                       "from PatientPhysicianAdviceTbl e " +
    	                       "where e.patientDetailsTbl.patientId='" + patientId+ "' and e.episodeDetailsTbl.episodeId='" + episodeId+ "' "+
    	                       "order by e.patientPhysicianAdviceId desc"; // Order by patientPhysicianAdviceId in descending order
    	        List<?> list = session.createQuery(query).setMaxResults(1) .list();  // Execute query
    	        if (list != null && !list.isEmpty()) {
    	            Object item = list.get(0);
    	            if (item instanceof Integer) {
    	                latestNumberOfDays = (Integer) item;
    	                if(latestNumberOfDays==0) {
    	                	latestNumberOfDays=-2;
    	                }
    	            } else if (item instanceof Number) {
    	                latestNumberOfDays = ((Number) item).intValue();
    	            }
    	        }else {
    	        	latestNumberOfDays=-3;
    	        }
    	        session.getTransaction().commit();

    	    } catch (Exception e) {
    	        e.printStackTrace();
    	        throw e;
    	    } finally {
    	        if (session != null) {
    	            session.close();
    	        }
    	    }

    	    return latestNumberOfDays;
    	}
      // added by anilkumar for delete the path file for the images....
      
      public ArrayList checkImageList(String imageName, String episodeId){
  		ArrayList list				=	new ArrayList();
  		try{
  			list					=	dao.checkImageList(imageName, episodeId);
  		}catch(Exception e){
  			 
  			log.error(e);
  		}
  		return list;
  	}
//added by vrshini
      public LinkedHashMap<String ,ArrayList> getDetailsForIPPayerPrint(String episodeId){
  		LinkedHashMap<String ,ArrayList> ht	=	null;
  		try{
  			ht	=	dao.getDetailsForIPPayerPrint(episodeId);
  		}catch(Exception e){
  			printStackTraceMessage(e);
  			log.error(e);
  		}
  		return ht;
  	}
      public String isRecordPresentInPatientCheifComplaintsTbl(PatientCheifComplaintsTbl patientCheifComplaintsTbl) {
    	  java.util.Date d 		= 	new java.util.Date();
    	  String isRecordPresent = "";
    		try {
    			isRecordPresent =dao.isRecordPresentInPatientCheifComplaintsTbl(patientCheifComplaintsTbl);
    		} catch (Exception e) {
    			printStackTraceMessage(e);
    			log.error(e);
    		}
    		return isRecordPresent;
      }
      public ArrayList<PatientGeneralExaminationTbl> isRecordPresentInPatientGeneralExaminationTbl(String episodeId) {
    	  ArrayList<PatientGeneralExaminationTbl> isRecordPresent = new ArrayList();
    		try {
    			isRecordPresent =dao.isRecordPresentInPatientGeneralExaminationTbl(episodeId);
    		} catch (Exception e) {
    			printStackTraceMessage(e);
    			log.error(e);
    		}
    		return isRecordPresent;
      }
      public long getTokenNum() {		
    		Session session 					= 	HibernateUtil.getSessionFactory().openSession();
    		long tokenNo         				=   0l;
    		UtilityDAO utilityDao= UtilityDAO.getInstance();
    		String currentDate= utilityDao.getCurrentServerDate();
    		try {
    			session.beginTransaction();
    			tokenNo							=	(Long)session.createQuery("SELECT COUNT(*) FROM ABDMSharedProfileDetailsTbl where generatedDate='"+currentDate+"' ").uniqueResult();	
    			tokenNo= 100+tokenNo;
    			session.getTransaction().commit();
    		}catch (Exception e) {	
    			printStackTraceMessage(e);
    			log.error(e);
    			session.getTransaction().rollback();
    	    }finally{
    			if(session.isOpen()){session.close();}
    		}		
    		return tokenNo;
    	}
      public ArrayList<PatientDetailsTbl> getPatientData(String mobile, String name, String gender, Integer birthYear) {
  		
  		ArrayList<PatientDetailsTbl> list						=	 null;	
  		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
  		try {
  				session.beginTransaction();	
  				list 						=    (ArrayList<PatientDetailsTbl>)session.createQuery(" from  PatientDetailsTbl p where p.mobile = '"+mobile+"' and concat(p.firstName,' ',p.lastName) ='"+name+"' and p.masterGenderTbl.genderDesc = '"+gender+"' and SUBSTR(p.dob, 1, 4)='"+birthYear+"'order by p.generatedTime desc" ).setMaxResults(1).list();
  				session.getTransaction().commit();
  		}catch(Exception e){
  			printStackTraceMessage(e);
  			log.error(e);
  			session.getTransaction().rollback();
  		}
  		finally {
  			if(session.isOpen()){session.close();}
  		}
  		return list;
  	}
      public ArrayList<EpisodeServiceRenderedTbl> getLabData(String patId) {
    		
    		ArrayList<EpisodeServiceRenderedTbl> list						=	 null;	
    		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
    		try {
    			    list						=	 new ArrayList();
    				session.beginTransaction();	
    				list 						=    (ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(" from  EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId ='"+patId+"' and e.masterMaterialGroupSpTbl.materialGroupSpId='29' and e.deleteFlag='1' " ).list();
    				session.getTransaction().commit();
    		}catch(Exception e){
    			printStackTraceMessage(e);
    			log.error(e);
    			session.getTransaction().rollback();
    		}
    		finally {
    			if(session.isOpen()){session.close();}
    		}
    		return list;
    	}
   
      public boolean smsMethodABDM(String mobile,String msg,String id) {
    	  boolean flag=false;
  		try {
  			String urlMsg = "";
  			String mobileno = "";
  			String templateId = "";
  			
  	    	if(mobile != null) {
  	    		mobileno	 =  	mobile;
  		        urlMsg =msg.replaceAll(" ","%20");
  				templateId	 =  	id;
  	    	}
  	    	
  	    	Properties mailproperties  = new Properties(); 
  	    	InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");
  	    	try {     
  	    		mailproperties.load(inStream);   
  	    	} catch (IOException e) {    
  	    		printStackTraceMessage(e);
  				log.error(e);
  			} 
  			String smsUrl   = mailproperties.getProperty("url");
  		    try { 	
  		    	URL u 	=	new URL(smsUrl+"&mobile="+mobileno+"&message="+urlMsg+"&route=TRANS&TemplateID="+templateId+"&format=JSON");
  		    	u.openStream(); 
  		    	flag=true;
  		    }catch (MalformedURLException mue) {
  			      log.error(mue);
  		    } catch (IOException ioe) {
  		    	log.error(ioe);
  		    } finally { } // end of 'finally' clause	       			       
  	    } catch (Exception e) {
  	    	printStackTraceMessage(e);
  			log.error(e);
  	    }
  		 return flag;
     }
      
      public boolean updateServiceRecord(String patientId, String recordId){  	
  		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
  		boolean flag            = 	false;    
  		try{
  			session.beginTransaction();
  			session.createQuery("update EpisodeServiceRenderedTbl e set e.abhaLinked='true' where e.patientDetailsTbl.patientId='"+patientId+"' and e.serviceRenderedId='"+recordId+"' ").executeUpdate(); 
  			session.getTransaction().commit();
  			flag=true;
  		}catch(Exception e){
  			session.getTransaction().rollback();
  			log.error(e);
  		}finally{
  			if(session.isOpen()){
  				session.close();
  			}
  	    }
  		
  		return flag;
  	}
      public String getABDMHFRId(){
  		String hfrId = "";
  		try {     
  			hfrId	=	dao.getABDMHFRId();  
  		} catch (Exception e) {    
  			log.error(e);
  		}
  		return hfrId;
  	}
      public String getClientNo(){
    		String clientNo = "";
    		try {     
    			clientNo	=	dao.getClientNo();  
    		} catch (Exception e) {    
    			log.error(e);
    		}
    		return clientNo;
    	}
      public ArrayList<LabResultMcTbl> getDoctorData(String patId,String recId) {
  		
  		ArrayList<LabResultMcTbl> list						=	 null;	
  		ArrayList<LabResultMcTbl> list1						=	 null;	
  		ArrayList<LabResultMcTbl> finalList						=	 null;
  		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
  		try {
  			    list						=	 new ArrayList();
  			    list1						=	 new ArrayList();
  			    finalList						=	 new ArrayList();
  				session.beginTransaction();	
  				list 						=    (ArrayList<LabResultMcTbl>)session.createQuery(" from LabResultMcTbl l where l.patientDetailsTbl.patientId ='"+patId+"' and l.episodeServiceRenderedTbl.serviceRenderedId = '"+recId+"' and l.msMatServiceHeaderSpTblByMatTestGroupSpId.materialServiceSpId is null " ).list();
				list1 						=    (ArrayList<LabResultMcTbl>)session.createQuery(" from LabResultMcTbl l where l.patientDetailsTbl.patientId ='"+patId+"' and l.episodeServiceRenderedTbl.serviceRenderedId = '"+recId+"' and l.msMatServiceHeaderSpTblByMatTestGroupSpId.materialServiceSpId is not null " ).setMaxResults(1).list();
			    if(list!=null && list.size()>0)
				finalList.addAll(list);
			    if(list1!=null && list1.size()>0)
				finalList.addAll(list1);
  				session.getTransaction().commit();
  		}catch(Exception e){
  			printStackTraceMessage(e);
  			log.error(e);
  			session.getTransaction().rollback();
  		}
  		finally {
  			if(session.isOpen()){session.close();}
  		}
  		return finalList;
  	}
      public String getLatestAdviceAdmission(String patId) {
			
			String remarks = "";
			try {
				remarks = dao.getLatestAdviceAdmission(patId);
			}catch (Exception e) {
			   log.error(e);
			}
			return remarks; 
		}

      //added by sai priya
      public Hashtable getProdutCategoryList() {
			log.info("-----: getProdutCategoryList Method :-----");
			Hashtable ht 	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNames("productCategoryId","productCategoryDesc","MasterProductCategoryTbl","",0,"",0);
			} catch (Exception e) {
				log.error(e);
			}
			return ht;
		}
      public Hashtable getUnitList() {
			log.info("-----: getUnitList Method :-----");
			Hashtable ht 	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNames("unitId","unitDesc","MasterUnitTbl","",0,"",0);
			} catch (Exception e) {
				log.error(e);
			}
			return ht;
		}

      //added by sai priya
     
      public Hashtable getFavItemsForCanteen(String productCategoryId) {
    		try {
    			ht 					=	dao.getFavItemsForCanteen(productCategoryId);
    		} catch (Exception e) {
    			printStackTraceMessage(e);
    			log.error(e);
    		}
    		return ht;
    	}
      
  	public Hashtable getSubStoresFromMultipleLocation(Integer locationId1,Integer locationId2) {
		
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getSubStoresFromMultipleLocation("masterStoreTbl.storeId","masterStoreTbl.storeDesc","StoreAssignmentTbl","masterLocationTbl.locationId",locationId1,locationId2);
		} catch(Exception e) {
			log.error(e);
		}
		return ht;
	}
  	public ArrayList searchAllCanteenItemsList(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select mic.itemId,mic.itemDesc,mic.price,mic.cgstAmt,mic.sgstAmt,mic.itemCode from MasterItemCreationTbl mic where mic.isActive=1 and " +
											 " (  ("+getTimeFunction()+"(mic.itemCode) like '%"+term+"%') or (UPPER(mic.itemDesc) like '%"+term+"%') )" ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
  	public ArrayList<Object[]> searchAdvanceReceipts(String term) {
  		ArrayList<Object[]> list	=	 null;		
  		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
  		try {
  			    list						=	 new ArrayList();
  				session.beginTransaction();	
  				list 						=    (ArrayList<Object[]>)session.createQuery("select p.patientDetailsTbl.patientId,concat(' ',concat(p.patientDetailsTbl.firstName,concat(' ',p.patientDetailsTbl.lastName))),p.receiptId,p.episodeDetailsTbl.episodeId,p.generatedDate,p.totalAmount,p.episodeDetailsTbl.episodeType from  PaymentDetailsTbl p where  p.episodeDetailsTbl.episodeType in ('ipd','rtd','dac')  and p.episodeDetailsTbl.status in ('open') and ((p.cancelflag=null) or (p.cancelflag=1)) and ((UPPER(p.patientDetailsTbl.patientId) like '%"+term+"%') or  (UPPER(p.receiptId) like '%"+term+"%') )  order by generatedDate desc").setMaxResults(40).list();

  				session.getTransaction().commit();
  		   }catch(Exception e){
  			   printStackTraceMessage(e);
  				log.error(e);
  				session.getTransaction().rollback();
  			}
  			finally{
  				 if(session.isOpen()){session.clear();session.close();}
  			}
  		return list;
  	}
  	public Hashtable getUsersListLoc(int locIdd){//added for loc base user by saipriya
		Hashtable ht				= 	null;
		try{
			ht 						=	dao.getUserIdAndFullNameLoc(locIdd);
		} catch(Exception e){
		 
		   log.error(e);
		}
		return ht; 
	}
  	public ArrayList getInvAutoStock(String storeId){//added for auto po by saipriya
        final Session session = (Session)HibernateUtil.getSessionFactory().getCurrentSession();
        ArrayList list = new ArrayList();
        try {
            session.beginTransaction();
            if (storeId != null && !storeId.equals("")) {
                final Query query = (Query)session.createSQLQuery("select * from table(stock_auto_post('"+storeId+"'))");
                list = (ArrayList)query.list();
            }
        }catch (Exception e) {
            this.printStackTraceMessage(e);
            this.log.error((Object)e);
        }
        finally {
            if (session.isOpen()) {
                session.close();
            }
        }
        return list;
	}


  	public Hashtable getEpisodeTypeForClinicalIcons() {
		
		Hashtable ht 	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("divisionId","divisionDesc","MasterDivisionTbl","",0,"",0);
		} catch (Exception e) {
			log.error(e);
		}
		return ht;
	}
  	
public Object getObjectWithThreeConditionsforroleId(String tblName,String columnName,String id,String columnTwo,int lId,String columnThree,String llId) {
		
		Object list	= 	new Object();
		try {
			list 			=	dao.getObjectWithThreeConditions(tblName,columnName,id,columnTwo,lId,columnThree,llId);
			System.out.println("=roleid=="+list);
		} catch (Exception e) {
		   log.error(e);
		}
		return list; 
	}


  	public Hashtable getIpInstructionListBasedOnEpdType(String epdType) {
		
		Integer emptyIntegerValue		=	0;
		String emptyStringValue		=	"";
		Hashtable ht 			= 	null;
		try {
			ht 					=	dao.getMasterTableIdsAndNamesBasedOnEpdType("careId","careDesc","MasterCareTypeTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue,epdType);
		}catch(Exception e){
			log.error(e);
			 
		}
		return ht;
	}
  	public Hashtable getPharmacyListBasedOnFormOfDosage() {
		Hashtable ht 					= 	null;
		try {
			ht = dao.getPharmacyListBasedOnFormOfDosage();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}

  	public Long getMaxIdForIndent(String table,String column){
  		
  		long maxId=0l;
  		try{
  			maxId=dao.getMaxIdForIndent(table,column);
  	} catch (Exception e) {
  		printStackTraceMessage(e);
  		log.error(e);
  	}
  		return maxId;
  	}
	
	 public String getLocationListSize() {
			Session	 session  				=	HibernateUtil.getSessionFactory().openSession();
			Integer count =0;
			String size="";
				try {
						session.beginTransaction();
						Query query  = session.createQuery("from MasterLocationTbl t ");
						ArrayList list = (ArrayList)query.list();
						if(list!=null && list.size()>0){
							count = list.size();
							size  = count.toString();
						}
						session.getTransaction().commit();
					}catch(Exception e){
						printStackTraceMessage(e);
						log.error(e);
					    session.getTransaction().rollback();
				  }
				finally {
						if(session.isOpen()){session.close();}
					}
		    	return size; 
			}
		public boolean checkPreviousEndoBlockedSlots(int activityArea,String date,String frmTime, String toTime,String patId){
			
			boolean flag	=	false;
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
			try {
				Date reqDate	=	sdf.parse(date);
				flag 			=	dao.getPreviousEndoSlots(activityArea,reqDate,frmTime,toTime,patId);
			} catch (Exception e) {
				 
				log.error(e);
			}
			return flag;
		} 
  	//Added by Vittal
  	public Hashtable getMasterIncidentList() {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("incidentTypeId","incidentTypeDesc","MasterIncidentTypeTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
  	public Hashtable getIncidentList() {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("incidentTypeCatagoryId","incidentTypeCatagoryDesc","IncidentTypeCatagoryTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
  	public Hashtable getMasterOrganisumTbl() {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("organisumId","organisumDesc","MasterOrganisumTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
  	public ArrayList AvailableIncidentList(Integer id){
		ArrayList list				=	new ArrayList();
		try{
			list					=	dao.getList(id);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
  	//sohaib
  	public int checkShiftType(String shiftType,String shiftDate) {
		log.info("--------- start  checkMaterialRecordExist -----------");
		int count =0;
		try {
		//	ht 					=	dao.getMasterTableIdsAndNames("masterStoreTbl.storeId","masterStoreTbl.storeDesc","StoreAssignmentTbl","masterLocationTbl.locationId",locationID,"",0);
	         count              = dao.getcheckShiftTypeExist(shiftType,shiftDate);
		}catch(Exception e){
			 
			log.error(e);
		}
		return count;
	}
  	//sohaib
  	public ArrayList tableDetailsForPatientOrgan(String tableName, String columName, int columValue,String columName3, String columValue3,String columName4,String columName5, String columValue5) {
		log.info("-------------------tableDetailsOrderById3:------------------");
		ArrayList list				  =	   null;
		boolean firstClause 		  = 	true;
		Session session 			  =	   HibernateUtilReports.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			StringBuffer queryBuf  	= 	new StringBuffer("from "+tableName+" c");
			if(columName!=null && !columName.equals("") && columValue !=0){
				queryBuf.append(" where c."+columName+"="+columValue+"");
				firstClause 		= 	false;
			}
			if(columName3!=null && !columName3.equals("") &&  columValue3!=null  && !columValue3.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName3+"='"+columValue3+"'");
				firstClause 		= 	false;
			}
			if(columName5!=null && !columName5.equals("") &&  columValue5!=null  && !columValue5.equals("")){
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("  c."+columName5+"='"+columValue5+"'");
				firstClause 		= 	false;
			}
			if(columName4 !=null && !columName4.equals("")){
				queryBuf.append(" order by "+columName4);
			}	
			session.beginTransaction();	
			list 						  =    (ArrayList)session.createQuery(queryBuf.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.clear();session.close();}
		}	
		return list;		
	
}
  
	public Hashtable getOrganList() {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("organId","organDesc","MasterOrganTbl","",0,"",0);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
	public Hashtable searchOutSourceServices() {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.outSourceServiceDropdown();
		} catch (Exception e) {
			 
			log.error(e);
		}
		return ht;
	}

  	//Added by Vittal
  	public Hashtable getRateTypeWithPrice(String custGroup) {
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getRateTypeWithPrice(custGroup);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return ht; 
	}
  	public ArrayList searchOTProceduresAutoComplte(String term) {
		ArrayList list						  =	   null;
		Session session 			  =	   HibernateUtil.getSessionFactory().openSession();
		try {
			list						  =	   new ArrayList();
			session.beginTransaction();	
		   //list 						  =    (ArrayList)session.createQuery("from MsMatServiceHeaderSpTbl m where (m.mtposMara in ('LEIS' ,'ZER1','ZERL','ZLEI','ZSUR') and m.deleteFlag='0' and m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%'))) or m.materialServiceSpId='CHHC0000059' ").list();
		 //  list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc,m.masterMaterialGroupSpTbl.materialGroupSpId,(select ms.masterMaterialGroupSpTbl.materialGroupSpDesc from MsMatServiceHeaderSpTbl ms where ms.materialServiceSpId=m.materialServiceSpId), m.masterDepartmentTbl.deptId,m.masterDepartmentTbl.departmentDesc from MsMatServiceHeaderSpTbl m where (m.mtposMara in ('LEIS' ,'ZER1','ZERL','ZLEI','ZSUR') and m.deleteFlag='0' and m.msMaterialPackGroupSpTbl.materialPackGroupSpCode='0' and ((UPPER(m.materialDesc) like '%"+term+"%') or (UPPER(m.materialServiceSpId) like '%"+term+"%') or (UPPER(m.masterMaterialGroupSpTbl.materialGroupSpDesc) like '%"+term+"%')  or (UPPER(m. masterDepartmentTbl.departmentDesc) like '%"+term+"%'))) or m.materialServiceSpId='CHHC0000059' ").list();
		   //list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc from MsMatServiceHeaderSpTbl m where m.masterMaterialGroupSpTbl.materialGroupSpId='118' and ((UPPER(m.materialDesc) like '%"+term+"%') or  (UPPER(m.materialServiceSpId) like '%"+term+"%') ) ").setMaxResults(40).list();
			 list 						  =    (ArrayList)session.createQuery("select m.materialServiceSpId,m.materialDesc from MsMatServiceHeaderSpTbl m where m.masterBillHeadsTbl.billHeadsId in(9,10) and ((UPPER(m.materialDesc) like '%"+term+"%') or  (UPPER(m.materialServiceSpId) like '%"+term+"%') ) ").setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}	
		return list;		
	}
  	public Hashtable getMasterCompanyList() {
		log.info("-----: geFromStore Method :-----");
		Hashtable ht	= 	new Hashtable();
		try {
			//ht 			=	dao.getMasterTableIdsAndNameStr("storeId","storeDesc","MasterStoreTbl","","","",0);
			ht 			=	dao.getMasterTableIdsAndNames("companyId","companyDesc","MasterCompanyTbl","",0,"",0);
					//dao.getMasterTableIdsAndNameStr("companyId","companyDesc","MasterCompanyTbl","","","",0);
			//
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 
	}
  	public Hashtable getMasterStatusList() {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNames("masterStatusId","masterStatusDesc","MasterStatusTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}

  	public ArrayList getNurseIpInstructionTblList(String patientId, String careId){
		ArrayList list				=	new ArrayList();
		try{
			list					=	dao.getNurseIpInstructionTblList(patientId, careId);
		}catch(Exception e){
			 
			log.error(e);
		}
		return list;
	}
 // Addded For Get Drugs Based on Generic
	public Hashtable getDrugsListBasedOnGeneric(Integer allergyCategoryID) {
		
		try {
				ht 						=	dao.getMasterTableIdsAndNameStr("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl","masterMoleculeTbl.moleculeId",allergyCategoryID.toString(),"",0);
		}catch(Exception e){
			log.error(e);
			 
		}
		
		return ht;
	}

  	//added by sai priya for death certificates
  	public ArrayList searchPatientNoCertificates(String term,Integer locId) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.patientId,concat(' ',concat(e.masterTitleTbl.titleDesc,concat(' ',e.firstName),concat(' ',e.middleName),concat(' ',e.lastName))),e.dob,e.masterGenderTbl.genderDesc,e.categoryPat,concat(' ',concat(e.corrHsno,concat(',',e.corrStreet,concat(',',e.corrCity,concat(',',e.masterStateTbl.stateDesc,concat(',',e.masterCountryTbl.countryDesc,concat(',',e.corrPincode))))))) from  PatientDetailsTbl e where " +
					                          " ((UPPER(e.patientId) like '%"+term+"%') or (UPPER(e.firstName) like '%"+term+"%') or (UPPER(e.lastName) like '%"+term+"%')   or (UPPER(e.mobile) like '%"+term+"%'))   " ).setMaxResults(50).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
  	public String getLatestEpisodeIdForDiagnosis(String patientId) {
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String desc="";
		try {
			session.beginTransaction();
			Query hql					= session.createQuery("select max(edt.episodeDetailsTbl.episodeId) from PatientDiagnosisTbl edt where edt.patientDetailsTbl.patientId='"+patientId+"' order by edt.generatedTime desc");
			hql.setMaxResults(1);
			desc = (String)hql.uniqueResult();
			session.getTransaction().commit();
		}  catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return desc;
	}

public List getListObjectWithTwoConditionsLogin(String tblName,String columnName,String id,String columnTwo,String lId) {
		
		List list	= 	new ArrayList();
		try {
			list 			=	dao.getListObjectWithTwoConditionsLogin(tblName,columnName,id,columnTwo,lId);
			
		} catch (Exception e) {
		   log.error(e);
		}
		return list; 
	}
public Hashtable getFollowupTypeList() {
	Hashtable ht	= 	new Hashtable();
	try {
		ht 			=	dao.getMasterTableIdsAndNames("opFollowupTypeId","followupTypeDesc","MasterFollowupTypeTbl","",0,"",0);
	} catch (Exception e) {
	   log.error(e);
	}
	return ht; 
}

// get the values .

public ArrayList<OPFollowupConfigTbl> getOPFollowupConfigList(Integer deptId, Long speciality) {
    ArrayList<OPFollowupConfigTbl> list = new ArrayList<>();
    Session session = HibernateUtil.getSessionFactory().openSession();
    try {
        session.beginTransaction();

        StringBuilder queryBuilder = new StringBuilder("from OPFollowupConfigTbl o where o.status=1 ");
        boolean conditionAdded = false;
        if (deptId != null && deptId != 0) {
            queryBuilder.append(" and o.masterDepartmentTbl.deptId = :deptId ");
            conditionAdded = true;
        }
        if (speciality != null) {
            if (conditionAdded) {
                queryBuilder.append(" and ");
            }
            queryBuilder.append(" o.empDetailsTbl.employeeId = :speciality ");
            conditionAdded = true;
        }
        if (!conditionAdded) {
            queryBuilder.append(" o.masterFollowupTypeTbl.opFollowupTypeId = 1001 and o.status=1 ");
        }
        Query query = session.createQuery(queryBuilder.toString());
        if (deptId != null && deptId != 0) {
            query.setParameter("deptId", deptId);
        }
        if (speciality != null) {
            query.setParameter("speciality", speciality);
        }
        list = (ArrayList<OPFollowupConfigTbl>) query.list();
        if (list.isEmpty() && deptId != null && deptId != 0) {
            Query deptOnlyQuery = session.createQuery(
                "from OPFollowupConfigTbl o where o.status=1 and o.masterDepartmentTbl.deptId = :deptId  and o.empDetailsTbl.employeeId is null ");
            deptOnlyQuery.setParameter("deptId", deptId);
            list = (ArrayList<OPFollowupConfigTbl>) deptOnlyQuery.list();
        }
        if (list.isEmpty()) {
            Query fallbackQuery = session.createQuery(
                "from OPFollowupConfigTbl o where o.masterFollowupTypeTbl.opFollowupTypeId = 1001 and o.status=1 "
            );
            list = (ArrayList<OPFollowupConfigTbl>) fallbackQuery.list();
        }
        session.getTransaction().commit();
    } catch (Exception e) {
        e.printStackTrace();
        if (session.getTransaction().isActive()) {
            session.getTransaction().rollback();
        }
    } finally {
        if (session != null && session.isOpen()) {
            session.close();
        }
    }
    return list;
}
/*public ArrayList<OPFollowupConfigTbl> getOPFollowupConfigList(Integer deptId, Long speciality) {
    ArrayList<OPFollowupConfigTbl> list = new ArrayList<>();
    Session session = HibernateUtil.getSessionFactory().openSession();
    try {
        session.beginTransaction();
        StringBuilder queryBuilder = new StringBuilder("from OPFollowupConfigTbl o where ");
        boolean conditionAdded = false;

        // Add condition for department ID (assuming 'masterDepartmentTbl.deptId' is correct)
        if (deptId != null && deptId != 0) {
            queryBuilder.append(" o.masterDepartmentTbl.deptId = :deptId ");
            conditionAdded = true;
        }


        if (speciality != null) {
            if (conditionAdded) {
                queryBuilder.append(" and ");
            }
            queryBuilder.append(" o.empDetailsTbl.employeeId = :speciality ");
            conditionAdded = true;
        }

        if (!conditionAdded) {
            queryBuilder.append(" o.masterFollowupTypeTbl.opFollowupTypeId = 1001 ");
        }

        Query query = session.createQuery(queryBuilder.toString());

        if (deptId != null && deptId != 0) {
            query.setParameter("deptId", deptId);
        }
        if (speciality != null) {
            query.setParameter("speciality", speciality);
        }

        // Execute query and fetch results
        list = (ArrayList<OPFollowupConfigTbl>) query.list();

        if (list.isEmpty()) {
            Query fallbackQuery = session.createQuery("from OPFollowupConfigTbl o where o.masterFollowupTypeTbl.opFollowupTypeId = 1001");
            list = (ArrayList<OPFollowupConfigTbl>) fallbackQuery.list();
        }

        session.getTransaction().commit();
    } catch (Exception e) {
        e.printStackTrace();
        if (session.getTransaction().isActive()) {
            session.getTransaction().rollback();
        }
    } finally {
        if (session != null && session.isOpen()) {
            session.close();
        }
    }
    return list;
}*/
public List getObjectListWithThreeConditionsAnc(String tblName,String columnName,String id,String columnTwo,String lId,String columnThree,String llId) {
	log.info("-----: getObjectListWithThreeConditionsAnc Method :-----");
	List list	= 	new ArrayList();
	try {
		list 			=	dao.getObjectListWithThreeConditionsAnc(tblName,columnName,id,columnTwo,lId,columnThree,llId);
		
	} catch (Exception e) {
	   log.error(e);
	}
	return list; 
}
public Integer getLatestAncNote(String id,String str){
	Integer ancNoteId=0;
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	try {
		session.beginTransaction();
		if(str.equals("episodeId")){
		    ancNoteId 	=	(Integer)session.createQuery(" select max(ancNoteItemId) from  AncNoteItemTbl p where episodeDetailsTbl.episodeId='"+id+"' ").uniqueResult();
		}else if(str.equals("patientId")){
			ancNoteId 	=	(Integer)session.createQuery(" select max(ancNoteItemId) from  AncNoteItemTbl p where ancNoteHeaderTbl.patientDetailsTbl.patientId='"+id+"' ").uniqueResult();
		}
		session.getTransaction().commit();
	}  catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.clear();session.close();
		}
	}
	return ancNoteId;
}
public ArrayList tableDetailsOrderBy(String tableName, String columName,String columValue,String columName1, String columValue1,String column2) {
	ArrayList list	=	   null;
	try {
		list		=	dao.tableDetailsOrderBy(tableName, columName, columValue,columName1, columValue1,column2);
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
	}		
	return list;		
}

public void smsMethodWithTemplateId1(String mobile,String msg,String tempId) {
	try {
		String urlMsg = "";
		String mobileno = "";
    	if(mobile != null) {
    		
    		log.info("mobile in sms---"+mobile+"SMS---->"+msg);
            System.out.println("mobile in sms---"+mobile+"SMS---->"+msg);

    		mobileno	 =  	mobile;
	       urlMsg =msg.replaceAll(" ","%20");
    	}
    	Properties mailproperties  = new Properties(); 
    	InputStream inStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("MailProperties.properties");
    	try {     
    		mailproperties.load(inStream);   
    	} catch (IOException e) {    
    		printStackTraceMessage(e);
			log.error(e);
		} 
		String smsUrl   = mailproperties.getProperty("url");
	    InputStream is = null;
	    try { 	
	    	URL u 	=	new URL(smsUrl+mobileno+"&message="+urlMsg+"&template_id="+tempId);
	    	log.info("-------------URL----------------------------"+u);
	    	System.out.println("mobile in sms---"+mobile+"SMS---->"+urlMsg);

	    	is = u.openStream(); 
	    }catch (MalformedURLException mue) {
		      log.error(mue);
	    } catch (IOException ioe) {
	    	log.error(ioe);
	    } finally { } // end of 'finally' clause	       			       
    } catch (Exception e) {
    	printStackTraceMessage(e);
		log.error(e);
    }
}

public Hashtable getFromComplaintDepartmentList() {
	Integer emptyIntegerValue		=	0;
	String emptyStringValue		=	"";
	Hashtable ht 					= 	null;
	try {
		ht 							=	dao.getFromComplaintDepartmentList("deptId","departmentDesc","MasterDepartmentTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
	}
	return ht;
}
public ArrayList searchEquipmentName(String term) {
	ArrayList list						=	 null;	
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try {
		list						=	 new ArrayList();
		session.beginTransaction();	
		
		list                        =     (ArrayList)session.createQuery("select m.equipmentId,m.equipmentDesc,m.ceId,m.serialNo from MasterComplaintTbl m where m.status='Active' and ((UPPER(m.equipmentDesc) like '%"+term+"%') or (TO_CHAR(m.equipmentId) like '%"+term+"%')) ").setMaxResults(50).list();
		session.getTransaction().commit();
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
		 if(session.isOpen()){session.clear();session.close();}
	}
	return list;
}
public ArrayList searchManufacturer(String term) {
	ArrayList<Object[]> list	=	new ArrayList<Object[]>();	
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try {
		
		session.beginTransaction();	
		
		list                        =     (ArrayList<Object[]>)session.createQuery("select m.equipmentCode,m.equipmentDesc,m.manufacturer,m.model,m.serialNo from MasterComplaintTbl m where (UPPER(m.manufacturer) like '%"+term+"%') ").setMaxResults(1).list();
		
		
		session.getTransaction().commit();
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
		 if(session.isOpen()){session.clear();session.close();}
	}
	return list;
}
public ArrayList searchEquipmentCode(String term) {
	//Integer id=Integer.parseInt(term);
	ArrayList list						=	 null;	
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try {
		list						=	 new ArrayList();
		session.beginTransaction();	
		list                        =     (ArrayList)session.createQuery("select m.equipmentId,m.equipmentDesc,m.manufacturer,m.model,m.serialNo,m.maintainBy,m.deptId.departmentDesc from MasterComplaintTbl m where m.status='Active' and ((TO_CHAR(m.equipmentId) like '%"+term+"%')  or (LOWER(m.equipmentDesc) like '%"+term+"%') or (UPPER(m.equipmentDesc) like '%"+term+"%')) ").setMaxResults(40).list();
		session.getTransaction().commit();
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
		 if(session.isOpen()){session.clear();session.close();}
	}
	return list; 
}
public Object getObjectWithTwoConditions(String tblName,String columnName,Long id,String columnTwo,String lId) {
	log.info("-----: getObjectWithTwoConditions Method :-----");
	Object list	= 	new Object();
	try {
		list 			=	dao.getObjectWithTwoConditions1(tblName,columnName,id,columnTwo,lId);
	} catch (Exception e) {
	   log.error(e);
	}
	return list; 
}
//The End  - GOPI

//Added by Srikar for SignOffUser and DateTime
public String getSignOffUserAndTime(String patientid,String episodeId) {
	  String isRecordPresent = "";
		try {
			isRecordPresent =dao.getSignOffUserAndTime(patientid, episodeId);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return isRecordPresent;
}
//End here

  	//added by varshini
	public Hashtable getFromFileLocation(String locationId) {
		log.info("-----: getMasterFileLocationsList Method :-----");
		Hashtable ht	= 	new Hashtable();
		Integer id =	Integer.valueOf(locationId);
		try {
			ht 			=	dao.getFromStoreUser("fileLocationId","locationDesc","MasterFileLocationTbl","fileLocationId",id);
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 

	}
	//added methods for MRD
	public Hashtable getMasterFileLocationsList() {
		log.info("-----: getMasterFileLocationsList Method :-----");
		Hashtable ht	= 	new Hashtable();
		try {
			ht 			=	dao.getMasterTableIdsAndNames("fileLocationId","locationDesc","MasterFileLocationTbl","",0,"",0);
			
		} catch (Exception e) {
		   log.error(e);
		}
		return ht; 

	}
	//For Files autofetch
	public ArrayList searchPatientForFilesTrack(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
				//list 						=    (ArrayList)session.createQuery("select f.patientDetailsTbl.patientId,concat(' ',concat(f.patientDetailsTbl.firstName,concat(' ',f.patientDetailsTbl.lastName))),f.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,f.masterFileLocationTblToLocation.locationDesc,f.masterFileLocationTblToLocation.fileLocationId from  FileTrackingTbl f where ((UPPER(f.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(f.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(f.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(f.patientDetailsTbl.mobile) like '%"+term+"%')) and f.status='issued' and f.fileTrackingId in (select max(fileTrackingId) from FileTrackingTbl ft where ft.patientDetailsTbl.patientId like '%"+term+"%' and and ft.status='issued')  order by f.fromGeneratedDate" ).setMaxResults(40).list();
			//list 						=    (ArrayList)session.createQuery("select DISTINCT(f.patientDetailsTbl.patientId),concat(' ',concat(f.patientDetailsTbl.firstName,concat(' ',f.patientDetailsTbl.lastName))),f.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,f.masterFileLocationTblToLocation.locationDesc,f.masterFileLocationTblToLocation.fileLocationId from  FileTrackingTbl f where ((UPPER(f.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(f.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(f.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(f.patientDetailsTbl.mobile) like '%"+term+"%')) and (f.status='issued')" ).setMaxResults(40).list();
				//list 						=    (ArrayList)session.createQuery("select f.patientDetailsTbl.patientId,concat(' ',concat(f.patientDetailsTbl.firstName,concat(' ',f.patientDetailsTbl.lastName))),f.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,f.masterFileLocationTblToLocation.locationDesc,f.masterFileLocationTblToLocation.fileLocationId from  FileTrackingTbl f where ((UPPER(f.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(f.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(f.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(f.patientDetailsTbl.mobile) like '%"+term+"%')) and f.status='issued'  order by f.fromGeneratedDate" ).setMaxResults(40).list();
			list 						=    (ArrayList)session.createQuery("select f.patientDetailsTbl.patientId,concat(' ',concat(f.patientDetailsTbl.firstName,concat(' ',f.patientDetailsTbl.lastName))),f.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc,f.masterFileLocationTbl.locationDesc,f.masterFileLocationTbl.fileLocationId from  FileAvailableLocationTbl f where ((UPPER(f.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(f.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(f.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(f.patientDetailsTbl.mobile) like '%"+term+"%'))" ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.clear();session.close();}
		}
		return list;
	}
	 public Hashtable getActivityAreaListForCATH(){
	  		Hashtable ht				= 	null;
	  		try{
	  			ht 						=	dao.getActivityAreaListForCATH();
	  		} catch(Exception e){
	  		 
	  		   log.error(e);
	  		}
	  		return ht; 
	  	}
	    //For endoscopy and cathlab
	  	public Hashtable getActivityAreaListForED(){
	  		Hashtable ht				= 	null;
	  		try{
	  			ht 						=	dao.getActivityAreaListForED();
	  		} catch(Exception e){
	  		   log.error(e);
	      	}
	  		return ht; 
       }

	  	public String getDesignation(String employeeId) {
			
			String rtNO="";
			Session session 			= 	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				rtNO 	=	(String)session.createQuery(" select p.desigation from  EmpDetailsTbl p where p.employeeId='"+employeeId+"' ").uniqueResult();
				session.getTransaction().commit();
			}  catch (Exception e) {
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.clear();session.close();
				}
			}
			return rtNO;
		}
	  	public String  getTotalSalesAmtAndCountForCanteen() {//added by saipriya
			String desc = "";
			try {
				desc =dao.getTotalSalesAmtAndCountForCanteen();
				log.info("---------------- desc -------"+desc);
			} catch (Exception e) {
				log.error(e);
			}
			return desc;
		}
	  	public String  getTotalDiscountAmtAndCountForCanteen() {
			String desc = "";
			try {
				desc =dao.getTotalDiscountAmtAndCountForCanteen();
				log.info("---------------- desc -------"+desc);
			} catch (Exception e) {
				log.error(e);
			}
			return desc;
		}
	  	public String  getTotalRefundAmtAndCountForCanteen() {//added by saipriya
			String desc = "";
			try {
				desc =dao.getTotalRefundAmtAndCountForCanteen();
				log.info("---------------- desc -------"+desc);
			} catch (Exception e) {
				log.error(e);
			}
			return desc;
		}
	  	public String  getTotalcreditAmtAndCountForCanteen() {//added by saipriya
			String desc = "";
			try {
				desc =dao.getTotalcreditAmtAndCountForCanteen();
				log.info("---------------- desc -------"+desc);
			} catch (Exception e) {
				log.error(e);
			}
			return desc;
		}
	  	public Hashtable getCustmorList() {//added by saipriya
			log.info("-----: getUnitList Method :-----");
			Hashtable ht 	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNames("customerId","custmorName","MasterCanteenCustomerTbl","isActive",1,"",0);
			} catch (Exception e) {
				log.error(e);
			}
			return ht;
		}
	  	public Hashtable getCategoryList() {//added by saipriya
			log.info("-----: getCategoryList Method :-----");
			Hashtable ht 	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNames("productCategoryId","productCategoryDesc","MasterProductCategoryTbl","",0,"",0);
			} catch (Exception e) {
				log.error(e);
			}
			return ht;
		}
	  	public ArrayList searchPatientForHealthCheckCancellation(String term) {
			ArrayList list						=	 null;	
			Session session 	= 	HibernateUtil.getSessionFactory().openSession();
			try {
				list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select  e.patientDetailsTbl.patientId,concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.middleName,concat(' ',e.patientDetailsTbl.lastName))),e.episodeId from  EpisodeDetailsTbl e where e.episodeType in ('hlck') and e.status='open' and ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') ) " ).setMaxResults(40).list();
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}
			finally {
				 if(session.isOpen()){session.close();}
			}
			return list;
		}
	public Hashtable getEmpEndoCathLab() {
		log.info("----getEmpEndoCathLab------");
		try {
			ht = dao.getEmpEndoCathLab();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}

	public boolean isUserLoggedIn(HttpServletRequest request) {

		boolean isUserLoggedIn = false;
		try {
			HttpSession session1 = request.getSession(false);
			UserProfilesTbl user = (UserProfilesTbl) session1.getAttribute("LoginDetails");
			if (user != null && user.getEmpDetailsTbl()!=null) {
				isUserLoggedIn = true;
			}

		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}

		return isUserLoggedIn;
	}
	public Hashtable getEmployeeListForOPConfiguration() {
		Hashtable ht 					= 	null;
		try {
			ht = dao.getEmployeeIdsAndFullName();
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}

// Added By Anilkumar for get notes 
	  	public String getHistoReqSpecimenVal(String episodeId ) {
	  		log.info("--------getHistoReqSpecimenVal------------------");
	  		String specimenVal = "";
	  		Integer dataId	=	0;
	  		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	  		try {
	  			session.beginTransaction();
	  			dataId  =	(Integer)session.createQuery("select max(dataId) from MasterDataTbl e where e.fieldName='Specimens' and e.masterTemplateTbl.templateDesc='HISTOPATHOLOGY REQUISITION FORM' and e.drafted=0 and e.episodeDetailsTbl.episodeId='"+episodeId+"' ").setMaxResults(1).uniqueResult();
	  			if(dataId!=null && dataId>0){
	  				specimenVal	=	(String)session.createQuery("select fieldValue from MasterDataTbl e where e.dataId='"+dataId+"' ").setMaxResults(1).uniqueResult();
	  			}
	  			session.getTransaction().commit();
	  		}catch(Exception e){
	  			printStackTraceMessage(e);
	  			log.error(e);
	  			session.getTransaction().rollback();
	  		}
	  		finally{
	  			 if(session.isOpen()){session.clear();session.close();}
	  		}
	  		return specimenVal;
	  	}
	  
	  	//added by varshini
public boolean checkPreviousEndoBlockedSlotsWithSameDay(int activityArea,String date,String frmTime, String toTime,String patId){
			
			boolean flag	=	false;
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
			try {
				Date reqDate	=	sdf.parse(date);
				flag 			=	dao.getPreviousEndoSlotsWithSameDay(activityArea,reqDate,frmTime,toTime,patId);
			} catch (Exception e) {
				 
				log.error(e);
			}
			return flag;
		} 
	  	public Hashtable getHeadNeckSiteList() {
			log.info("-----: getRateTypeList Method :-----");
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNames("headneckId","headneckDesc","MasterHeadNeckSiteTbl","",0,"",0);
			} catch (Exception e) {
			 
			   log.error(e);
			}
			return ht; 
		}
	  	public Hashtable getHeadNeckSubSiteList() {
			log.info("-----: getRateTypeList Method :-----");
			Hashtable ht	= 	new Hashtable();
			try {
				ht 			=	dao.getMasterTableIdsAndNames("headneckSubId","headneckSubDesc","MasterHeadNeckSubsiteTbl","",0,"",0);
			} catch (Exception e) {
			 
			   log.error(e);
			}
			return ht; 
		}

	  	public boolean searchTemporayPatientInPatTbl(String tempPatientId){
			boolean flag			=	true;
			Session session 		= 	null;
			ArrayList list			=	new ArrayList();
			try{
				session  			=	HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				String qry			=	"";
				if(tempPatientId!=null && !tempPatientId.equals("")){
					qry				=	"select p.temporaryPatientTbl from PatientDetailsTbl p where p.temporaryPatientTbl='"+tempPatientId+"') ";	
				}
				list				=	(ArrayList)session.createQuery(qry).list();
				if(list.size()>0) {
			  		flag			=	false;
			  	}
				session.getTransaction().commit();
			}catch(Exception e){
				printStackTraceMessage(e);
				log.error(e);
				flag				=	false;
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return flag;
		}

	  	 public ArrayList<PatientClinicalImagesTbl> getHealthRecordData(String patId,String recId) {
	   		
	   		ArrayList<PatientClinicalImagesTbl> list						=	 null;	
	   		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
	   		try {
	   			    list						=	 new ArrayList();
	   				session.beginTransaction();	
	 				list 						=    (ArrayList<PatientClinicalImagesTbl>)session.createQuery(" from PatientClinicalImagesTbl l where l.episodeDetailsTbl.episodeId ='"+recId+"' " ).list();
	   				session.getTransaction().commit();
	   		}catch(Exception e){
	   			printStackTraceMessage(e);
	   			log.error(e);
	   			session.getTransaction().rollback();
	   		}
	   		finally {
	   			if(session.isOpen()){session.close();}
	   		}
	   		return list;
	   	}
public ArrayList<EpisodeDetailsTbl> getImagesData(String patId) {
    		
    		ArrayList<EpisodeDetailsTbl> list						=	 null;	
    		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
    		try {
    			    list						=	 new ArrayList();
    				session.beginTransaction();	
    				list 						=    (ArrayList<EpisodeDetailsTbl>)session.createQuery(" from  EpisodeDetailsTbl e where e.patientDetailsTbl.patientId ='"+patId+"'" ).list();
    				session.getTransaction().commit();
    		}catch(Exception e){
    			printStackTraceMessage(e);
    			log.error(e);
    			session.getTransaction().rollback();
    		}
    		finally {
    			if(session.isOpen()){session.close();}
    		}
    		return list;
    	}
public boolean updateEpisodeRecord(String patientId, String recordId){  	
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
		boolean flag            = 	false;    
		try{
			session.beginTransaction();
			session.createQuery("update EpisodeDetailsTbl e set e.imageLinked='true' where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeId='"+recordId+"' ").executeUpdate(); 
			session.getTransaction().commit();
			flag=true;
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return flag;
	}

public String getPatientClinicalImagesFilePath(){
	String filePath = "";
	try {     
		filePath	=	dao.getPatientClinicalImagesFilePath();  
	} catch (Exception e) {    
		log.error(e);
	}
	return filePath;
}
public ArrayList<Object[]> followupAdviseAndAppoinmentData(String episodeId,String tatId) {
		ArrayList<Object[]> list						=	 null;		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList<Object[]>)session.createQuery("select * from  PatientFollowupAdviseTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.turnAroundConsTbl.tatId='"+tatId+"' and e.nextAppointmentDate is not null')) " ).setMaxResults(40).list();
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
  // test ....
  public Object getObjectWithTwoConditionsTen(String tblName,String columnName,String id,String columnTwo,String lId) {
		
		Object list	= 	new Object();
		try {
			list 			=	dao.getObjectWithTwoConditionsTen(tblName,columnName,id,columnTwo,lId);
			
		} catch (Exception e) {
		   log.error(e);
		}
		return list; 
	}
  public ArrayList<PediatricImmunizationItemTbl> getLatestImmunizationRecordData(String patId) {
 		
 		ArrayList<PediatricImmunizationItemTbl> list						=	 null;	
 		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
 		try {
 			    list						=	 new ArrayList();
 				session.beginTransaction();	
				list 						=    (ArrayList<PediatricImmunizationItemTbl>)session.createQuery(" from PediatricImmunizationItemTbl l where l.patientDetailsTbl.patientId ='"+patId+"' order by givenOn desc" ).setMaxResults(1).list();
 				session.getTransaction().commit();
 		}catch(Exception e){
 			printStackTraceMessage(e);
 			log.error(e);
 			session.getTransaction().rollback();
 		}
 		finally {
 			if(session.isOpen()){session.close();}
 		}
 		return list;
 	}
  
  public boolean updateImmunizationRecord(String patientId, String recordId){  	
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
		boolean flag            = 	false;    
		try{
			session.beginTransaction();
			session.createQuery("update PatientDetailsTbl e set e.immunizationLinked='true' where e.patientId='"+patientId+"' ").executeUpdate(); 
			session.getTransaction().commit();
			flag=true;
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return flag;
	}

  public ArrayList tableDetailsWithTwoColumns(String tableName, String columName, String columValue,String columName1, String columValue1) {
		ArrayList list	=	   null;
		try {
			list		=	dao.tableDetailsWithTwoColumns(tableName, columName, columValue,columName1,columValue1);
		}catch(Exception e){
			log.error(e);
		}		
		return list;		
	}
  public ArrayList<Object[]> getChiefCompDistinctData(String recId ,String tatIdFromTable) {
		
		ArrayList<Object[]> list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList<Object[]>)session.createQuery(" select distinct(l. masterCheifComplaintsNewTbl.chiefComplaintDesc), l.episodeDetailsTbl.episodeId from PatientCheifComplaintsLevelTbl l where l.episodeDetailsTbl.episodeId ='"+recId+"' and l.isLevel1Check='1' and l.turnAroundConsTbl.tatId  ='"+tatIdFromTable+"'  " ).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
  public ArrayList<PatientVitalsTbl> getLatestVitalsRecordData(String recId) {
		
		ArrayList<PatientVitalsTbl> list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList<PatientVitalsTbl>)session.createQuery(" from PatientVitalsTbl l where l.episodeDetailsTbl.episodeId ='"+recId+"' order by generatedTime desc" ).setMaxResults(1).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
  public ArrayList<DischargeSummaryNewTbl> getLatestDSRecordData(String recId) {
		
		ArrayList<DischargeSummaryNewTbl> list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList<DischargeSummaryNewTbl>)session.createQuery(" from DischargeSummaryNewTbl l where l.episodeDetailsTbl.episodeId ='"+recId+"' order by generatedTime desc" ).setMaxResults(1).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
  public ArrayList<EpisodeDetailsTbl> getLatestEpiPSRecordData(String recId) {
		
		ArrayList<EpisodeDetailsTbl> list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList<EpisodeDetailsTbl>)session.createQuery(" from EpisodeDetailsTbl l where l.episodeId ='"+recId+"' order by generatedTime desc" ).setMaxResults(1).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
  public ArrayList<EpisodeServiceRenderedTbl> getEpiMedListByMatGrp(String recId) {
		
		ArrayList<EpisodeServiceRenderedTbl> list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(" from EpisodeServiceRenderedTbl l where l.episodeDetailsTbl.episodeId ='"+recId+"' and masterMaterialGroupSpTbl.materialGroupSpId='166' and deleteFlag='1' " ).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
  public boolean checkPreviousCathBlockedSlots(int activityArea,String date,String frmTime, String toTime,String patId){
		
		boolean flag	=	false;
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		try {
			Date reqDate	=	sdf.parse(date);
			flag 			=	dao.getPreviousCathSlots(activityArea,reqDate,frmTime,toTime,patId);
		} catch (Exception e) {
			 
			log.error(e);
		}
		return flag;
	}
  public Long getEmployeeId(String column){
		
	  Long empId=0L;
		try{
			empId=dao.getEmployeeId(column);
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
	}
		return empId;
	}
  public ArrayList<PharStockIssueHeaderTbl> getLatestInvoiceMedRecordData(String recId) {
		
		ArrayList<PharStockIssueHeaderTbl> list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList<PharStockIssueHeaderTbl>)session.createQuery(" from PharStockIssueHeaderTbl l where l.episodeDetailsTbl.episodeId ='"+recId+"' order by generatedTime desc" ).setMaxResults(1).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
  public ArrayList<ABDMVitalsTbl> getVitals(String recId) {
		
		ArrayList<ABDMVitalsTbl> list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList<ABDMVitalsTbl>)session.createQuery(" from ABDMVitalsTbl l where l.episodeDetailsTbl.episodeId ='"+recId+"' order by generatedTime desc" ).setMaxResults(1).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
  public ArrayList<EpisodeServiceRenderedTbl> getEpiMedListByMatGrpPatId(String patId) {
		
		ArrayList<EpisodeServiceRenderedTbl> list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(" from EpisodeServiceRenderedTbl l where l.patientDetailsTbl.patientId ='"+patId+"' and masterMaterialGroupSpTbl.materialGroupSpId='166' and deleteFlag='1' " ).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}

  public boolean getFontForManualResult(ParametersValueTbl paramObj, String patientId, String genderSingleL, String manualResult){
		
	  boolean ManualResultBoldOrNormal = true;
		Double fromAge = 0.0d;
		Double toAge = 0.0d;
		String ageOperator1 = "";
		String ageOperator2 = "";
		String ageOperator3 = "";
		String ageOperator4 = "";
		Double value1 = 0.0d;
		Double value2 = 0.0d;
		Double fromAgeInDouble = 0d;
		Double toAgeInDouble = 0d;
		String humanTypeId = "";
		try {
			String dob 			= getPatientDOBFromId(patientId);
			String toDate 		=	getCurrentDate();
			 String arrFrom[] =dob.split("-");
			 String arrTo[] = toDate.split("-");
			 Calendar from = Calendar.getInstance();
			 Calendar to = Calendar.getInstance();
			 from.set(Integer.parseInt(arrFrom[0]),Integer.parseInt(arrFrom[1])-1,Integer.parseInt(arrFrom[2]));
			 to.set(Integer.parseInt(arrTo[0]),Integer.parseInt(arrTo[1])-1,Integer.parseInt(arrTo[2]));			
			 long ageAtDays = getDateDiffInDays(from.getTimeInMillis(),to.getTimeInMillis());
			if(paramObj.getFromAge() != null && !paramObj.getFromAge().equals("")) {
				fromAge = Double.parseDouble(paramObj.getFromAge().toString());
			}if(paramObj.getToAge() != null && !paramObj.getToAge().equals("")) {
				toAge = Double.parseDouble(paramObj.getToAge().toString());
			}if(paramObj.getOperator1() != null && !paramObj.getOperator1().equals("")) {
				ageOperator1 = paramObj.getOperator1().toString();
			}if(paramObj.getOperator2() != null && !paramObj.getOperator2().equals("")) {
				ageOperator2 = paramObj.getOperator2().toString();
			}if(paramObj.getOperator3() != null && !paramObj.getOperator3().equals("")) {
				ageOperator3 = paramObj.getOperator3().toString();
			}if(paramObj.getOperator4() != null && !paramObj.getOperator4().equals("")) {
				ageOperator4 = paramObj.getOperator4().toString();
			}if(paramObj.getUnitFromAge() != null && !paramObj.getUnitFromAge().equals("")) {
				if(paramObj.getUnitFromAge().equals("year(s)")) {
					if(ageAtDays > 0) 
						fromAgeInDouble = (double) (ageAtDays/365);
				}else if(paramObj.getUnitFromAge().equals("month(s)")) {
					if(ageAtDays > 0) 
						fromAgeInDouble = (double) (ageAtDays/30);
				}else if(paramObj.getUnitFromAge().equals("week(s)")) {
					if(ageAtDays > 0) {
						fromAgeInDouble = (double) (ageAtDays/7);
					}
				}else if(paramObj.getUnitFromAge().equals("day(s)")) {
					if(ageAtDays > 0) {
						fromAgeInDouble = (double) ageAtDays;
					}
				}
			}if(paramObj.getUnitToAge() != null && !paramObj.getUnitToAge().equals("")) {
				if(paramObj.getUnitToAge().equals("year(s)")) {
					if(ageAtDays > 0) 
						toAgeInDouble = (double) (ageAtDays/365);
				}else if(paramObj.getUnitToAge().equals("month(s)")) {
					if(ageAtDays > 0) 
						toAgeInDouble = (double) (ageAtDays/30);
				}else if(paramObj.getUnitToAge().equals("week(s)")) {
					if(ageAtDays > 0) 
						toAgeInDouble = (double) (ageAtDays/7);
				}else if(paramObj.getUnitToAge().equals("day(s)")) {
					if(ageAtDays > 0) 
						toAgeInDouble = (double) ageAtDays;
				}
			}if(paramObj.getMasterHumanTypeTbl() != null && paramObj.getMasterHumanTypeTbl().getHumanTypeId() != null && !paramObj.getMasterHumanTypeTbl().getHumanTypeId().equals("")) {
				humanTypeId = paramObj.getMasterHumanTypeTbl().getHumanTypeDesc().toString();
			}if(paramObj.getValue1() != null && !paramObj.getValue1().equals("")) {
				value1 = paramObj.getValue1();
			}if(paramObj.getValue2() != null && !paramObj.getValue2().equals("")) {
				value2 = paramObj.getValue2();
			}
			
							if(ageOperator1 != null && !ageOperator1.equals("")) {
					if(ManualResultBoldOrNormal && ageOperator1.equals(">")) {
						if(fromAgeInDouble > fromAge) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator1.equals("<")) {
						if(fromAgeInDouble < fromAge) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator1.equals("=")) {
						if(fromAgeInDouble == fromAge) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator1.equals(">=")) {
						if(fromAgeInDouble >= fromAge) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator1.equals("<=")) {
						if(fromAgeInDouble <= fromAge) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}
				}
				if(ageOperator2 != null && !ageOperator2.equals("")) {
					if(ManualResultBoldOrNormal && ageOperator2.equals(">")) {
						if(toAgeInDouble > toAge) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator2.equals("<")) {
						if(toAgeInDouble < toAge) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator2.equals("=")) {
						if(toAgeInDouble == toAge) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator2.equals(">=")) {
						if(toAgeInDouble >= toAge) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator2.equals("<=")) {
						if(toAgeInDouble <= toAge) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}
				}
				Double manualRes = Double.parseDouble(manualResult);
				if(ageOperator3 != null && !ageOperator3.equals("")) {
					if(ManualResultBoldOrNormal && ageOperator3.equals(">")) {
						if(manualRes > value1) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator3.equals("<")) {
						if(manualRes < value1) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator3.equals("=")) {
						if(manualRes == value1) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator3.equals(">=")) {
						if(manualRes >= value1) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator3.equals("<=")) {
						if(manualRes <= value1) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}
				}
				if(ageOperator4 != null && !ageOperator4.equals("")) {
					if(ManualResultBoldOrNormal && ageOperator4.equals(">")) {
						if(manualRes > value2) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator4.equals("<")) {
						if(manualRes < value2) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator4.equals("=")) {
						if(manualRes == value2) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator4.equals(">=")) {
						if(manualRes >= value2) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}else if(ManualResultBoldOrNormal && ageOperator4.equals("<=")) {
						if(manualRes <= value2) {
							ManualResultBoldOrNormal = true;
						}else {
							ManualResultBoldOrNormal = false;
						}
					}
				}
				if(value1 == 0 && value2 == 0)
					ManualResultBoldOrNormal = true;
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ManualResultBoldOrNormal;
	}
   
  public boolean checkAgeFormTestParameters(ParametersValueTbl paramObj, Double ageAtDays, String gender){
		
	  boolean ManualResultBoldOrNormal = true;
	  Double fromAge = 0.0d;
	  Double toAge = 0.0d;
	  String ageOperator1 = "";
	  String ageOperator2 = "";
	  Double fromAgeInDouble = 0d;
	  Double toAgeInDouble = 0d;
	  try {
		  if(paramObj.getFromAge() != null && !paramObj.getFromAge().equals("")) 
			  fromAge = Double.parseDouble(paramObj.getFromAge().toString());
		  if(paramObj.getToAge() != null && !paramObj.getToAge().equals("")) 
			  toAge = Double.parseDouble(paramObj.getToAge().toString());
		  if(paramObj.getOperator1() != null && !paramObj.getOperator1().equals("")) 
			  ageOperator1 = paramObj.getOperator1().toString();
		  if(paramObj.getOperator2() != null && !paramObj.getOperator2().equals("")) 
			  ageOperator2 = paramObj.getOperator2().toString();
		  if(paramObj.getUnitFromAge() != null && !paramObj.getUnitFromAge().equals("") && ageAtDays > 0) {
				if(paramObj.getUnitFromAge().equals("year(s)"))
					fromAgeInDouble = (double) (ageAtDays/365);
				else if(paramObj.getUnitFromAge().equals("month(s)"))
					fromAgeInDouble = (double) (ageAtDays/30);
				else if(paramObj.getUnitFromAge().equals("week(s)")) 
					fromAgeInDouble = (double) (ageAtDays/7);
				else if(paramObj.getUnitFromAge().equals("day(s)")) 
					fromAgeInDouble = (double) ageAtDays;
			}if(paramObj.getUnitToAge() != null && !paramObj.getUnitToAge().equals("") && ageAtDays > 0) {
				if(paramObj.getUnitToAge().equals("year(s)")) 
					toAgeInDouble = (double) (ageAtDays/365);
				else if(paramObj.getUnitToAge().equals("month(s)")) 
					toAgeInDouble = (double) (ageAtDays/30);
				else if(paramObj.getUnitToAge().equals("week(s)")) 
					toAgeInDouble = (double) (ageAtDays/7);
				else if(paramObj.getUnitToAge().equals("day(s)")) 
					toAgeInDouble = (double) ageAtDays;
			}
			if(paramObj!=null && paramObj.getMasterHumanTypeTbl()!=null && (paramObj.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Female")
					|| paramObj.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase("Male")) && gender!=null && !gender.equals("")) {
				System.out.println("paramObj.getMasterHumanTypeTbl().getHumanTypeDesc()---#############30--->:"+paramObj.getMasterHumanTypeTbl().getHumanTypeDesc());
				if(paramObj!=null && paramObj.getMasterHumanTypeTbl()!=null && paramObj.getMasterHumanTypeTbl().getHumanTypeDesc().equalsIgnoreCase(gender)) {
					ManualResultBoldOrNormal = true;
				}
				else 
					ManualResultBoldOrNormal = false;
			}
		  if(ManualResultBoldOrNormal && ageOperator1 != null && !ageOperator1.equals("")) {
			  if(ManualResultBoldOrNormal && ageOperator1.equals(">")) {
				  if(fromAgeInDouble > fromAge) 
					  ManualResultBoldOrNormal = true;
				  else 
					  ManualResultBoldOrNormal = false;
			  }else if(ManualResultBoldOrNormal && ageOperator1.equals("<")) {
				  if(fromAgeInDouble < fromAge) 
					  ManualResultBoldOrNormal = true;
				  else 
					  ManualResultBoldOrNormal = false;
			  }else if(ManualResultBoldOrNormal && ageOperator1.equals("=")) {
				  if(fromAgeInDouble == fromAge) 
					  ManualResultBoldOrNormal = true;
				  else 
					  ManualResultBoldOrNormal = false;
			  }else if(ManualResultBoldOrNormal && ageOperator1.equals(">=")) {
				  if(fromAgeInDouble >= fromAge) 
					  ManualResultBoldOrNormal = true;
				  else 
					  ManualResultBoldOrNormal = false;
			  }else if(ManualResultBoldOrNormal && ageOperator1.equals("<=")) {
				  if(fromAgeInDouble <= fromAge) 
					  ManualResultBoldOrNormal = true;
				  else 
					  ManualResultBoldOrNormal = false;
			  }
		  }
		  if(ManualResultBoldOrNormal && ageOperator2 != null && !ageOperator2.equals("")) {
			  if(ManualResultBoldOrNormal && ageOperator2.equals(">")) {
				  if(toAgeInDouble > toAge) 
					  ManualResultBoldOrNormal = true;
				  else 
					  ManualResultBoldOrNormal = false;
			  }else if(ManualResultBoldOrNormal && ageOperator2.equals("<")) {
				  if(toAgeInDouble < toAge) 
					  ManualResultBoldOrNormal = true;
				  else 
					  ManualResultBoldOrNormal = false;
			  }else if(ManualResultBoldOrNormal && ageOperator2.equals("=")) {
				  if(toAgeInDouble == toAge) 
					  ManualResultBoldOrNormal = true;
				  else 
					  ManualResultBoldOrNormal = false;
			  }else if(ManualResultBoldOrNormal && ageOperator2.equals(">=")) {
				  if(toAgeInDouble >= toAge) 
					  ManualResultBoldOrNormal = true;
				  else 
					  ManualResultBoldOrNormal = false;
			  }else if(ManualResultBoldOrNormal && ageOperator2.equals("<=")) {
				  if(toAgeInDouble <= toAge) 
					  ManualResultBoldOrNormal = true;
				  else 
					  ManualResultBoldOrNormal = false;
			  }
		  }
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ManualResultBoldOrNormal;
	}

  // health document 
  public ArrayList<PatientClinicalImagesTbl> getHealthDocumentList(String episodeId) {
      ArrayList<PatientClinicalImagesTbl> list = null;
      Session session = HibernateUtil.getSessionFactory().openSession();
      try {
          session.beginTransaction();
          if (episodeId != null && !episodeId.isEmpty()) {
              list = (ArrayList<PatientClinicalImagesTbl>) session.createQuery(
                      "FROM PatientClinicalImagesTbl m WHERE m.episodeDetailsTbl.episodeId = :episodeId").setParameter("episodeId", episodeId).list();
          }
          session.getTransaction().commit();
      } catch (Exception e) {
          printStackTraceMessage(e);
          log.error("Error fetching health document list: ", e);
          if (session.getTransaction().isActive()) {
              session.getTransaction().rollback();
          }
      } finally {
          if (session.isOpen()) {
              session.close();
          }
      }
      return list;
  }
  // patientVitals  based on the episodeId
  public ArrayList<PatientVitalsTbl> getPatientAbdmVitals(String recId) {
		
		ArrayList<PatientVitalsTbl> list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList<PatientVitalsTbl>)session.createQuery(" from PatientVitalsTbl l where l.episodeDetailsTbl.episodeId ='"+recId+"' order by generatedTime desc" ).setMaxResults(1).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
  
  public ArrayList<Object[]> searchCanteeninvoiceprint(String term) {
		ArrayList<Object[]> list						=	 null;		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList<Object[]>)session.createQuery("select e.canteenMgmtHdrId,e.payMode,e.grandTotalAmt  from  CanteenMgmtHeaderTbl e where e.isHold=0 and e.paymentFlag=1 and ((UPPER(e.canteenMgmtHdrId) like '%"+term+"%') or (UPPER(e.payMode) like '%"+term+"%'))order by canteenMgmtHdrId desc").list();
			log.info("----------searchCanteen--------"+list.size()); 
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}

  // string 
  public String patientDob(String Patientid) {
		String patientDateOfBirth = "";
		
		try {
		 PatientDetailsTbl patdetails= (PatientDetailsTbl)getObject("PatientDetailsTbl","patientId" ,Patientid, 0, 0l);
			 if (patdetails != null) {
		            Date dob = patdetails.getDob(); // Assuming getDob() returns a Date object
		            if (dob != null) {
		                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		                patientDateOfBirth = sdf.format(dob); // Format the Date object
		            }
		        }
			
		} catch (Exception e) {
			 
			log.error(e);
		}
		return patientDateOfBirth;
	}
  public Object getObjectWithOrderBy(String tblName,String columnName,String id,String orderByColumn) {
		
		Object list	= 	new Object();
		try {
			list 			=	dao.getObjectWithOrderBy(tblName,columnName,id,orderByColumn);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return list; 
	}
  public ArrayList<ShedulingDetailsTbl> getLatestFollowUpDt(String patId) {
		
		ArrayList<ShedulingDetailsTbl> list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList<ShedulingDetailsTbl>)session.createQuery(" from ShedulingDetailsTbl l where l.patientDetailsTbl.patientId ='"+patId+"' order by generatedTime desc" ).setMaxResults(1).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
  public ArrayList<PatientFollowupAdviseTbl> getLatestFollowUpMsg(String patId) {
		
		ArrayList<PatientFollowupAdviseTbl> list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList<PatientFollowupAdviseTbl>)session.createQuery(" from PatientFollowupAdviseTbl l where l.patientDetailsTbl.patientId ='"+patId+"' order by generatedDate desc" ).setMaxResults(1).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
  public ArrayList<PatientPrescribeDrugsTbl> getMedications(String epiId) {
		
		ArrayList<PatientPrescribeDrugsTbl> list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList<PatientPrescribeDrugsTbl>)session.createQuery(" from PatientPrescribeDrugsTbl l where l.episodeDetailsTbl.episodeId ='"+epiId+"' and l.isDeleted ='0' order by generatedDate desc" ).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
  public Hashtable getMaterialsListForPharmacyOnly(String matId) {
		Hashtable ht 					= 	null;
		try {
			ht 							=	dao.getMasterTableIdsAndNameByTwoStrAndInFun("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl","mtposMara","LEIS' ,'NORM','ZER1','ZERL','ZLEI","materialServiceSpId",matId);//'LEIS' ,'ZER1','ZERL','ZLEI'
		}catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}

  public ArrayList<EpisodeServiceRenderedTbl> getRadData(String patId) {
		
		ArrayList<EpisodeServiceRenderedTbl> list						=	 null;	
		Session session 			=	 HibernateUtil.getSessionFactory().openSession();
		try {
			    list						=	 new ArrayList();
				session.beginTransaction();	
				list 						=    (ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(" from  EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId ='"+patId+"' and e.masterMaterialGroupSpTbl.materialGroupSpId='38' and e.deleteFlag='1' " ).list();
				session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
  public boolean updateWellnessRecord(String patientId, String recordId){  	
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
		boolean flag            = 	false;    
		try{
			session.beginTransaction();
			session.createQuery("update EpisodeDetailsTbl e set e.wellnessLinked='true' where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeId='"+recordId+"' ").executeUpdate(); 
			session.getTransaction().commit();
			flag=true;
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return flag;
	}
  public boolean updateOPConsultNoteRecord(String patientId, String recordId){  	
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
		boolean flag            = 	false;    
		try{
			session.beginTransaction();
			session.createQuery("update EpisodeDetailsTbl e set e.opConsultLinked='true' where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeId='"+recordId+"' ").executeUpdate(); 
			session.getTransaction().commit();
			flag=true;
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return flag;
	}
  public boolean updateDSRecord(String patientId, String recordId){  	
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
		boolean flag            = 	false;    
		try{
			session.beginTransaction();
			session.createQuery("update EpisodeDetailsTbl e set e.dischargeSummaryLinked='true' where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeId='"+recordId+"' ").executeUpdate(); 
			session.getTransaction().commit();
			flag=true;
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return flag;
	}
  public boolean updatePrescriptionRecord(String patientId, String recordId){  	
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
		boolean flag            = 	false;    
		try{
			session.beginTransaction();
			session.createQuery("update EpisodeDetailsTbl e set e.prescriptionLinked='true' where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeId='"+recordId+"' ").executeUpdate(); 
			session.getTransaction().commit();
			flag=true;
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return flag;
	}
  public boolean updateInvoiceRecord(String patientId, String recordId){  	
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
		boolean flag            = 	false;    
		try{
			session.beginTransaction();
			session.createQuery("update EpisodeDetailsTbl e set e.invoicelinked='true' where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeId='"+recordId+"' ").executeUpdate(); 
			session.getTransaction().commit();
			flag=true;
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		
		return flag;
	}
    public static boolean isNotEmpty(String str) {
	    return str != null && !str.isEmpty();
	}
    
    //Added by Srikar for Active Allergen
    public Hashtable getDrugsListBasedOnActiveGeneric(Integer allergyCategoryID) {
		try {
				ht 						=	dao.getMasterTableActiveIdsAndNameStr("materialServiceSpId","materialDesc","MsMatServiceHeaderSpTbl","masterMoleculeTbl.moleculeId",allergyCategoryID.toString(),"",0,"deleteFlag","0");
		}catch(Exception e){
			log.error(e);
		}
		
		return ht;
	}
    public Hashtable getAssetList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("assetManagementId","assetManagementDesc","AssetManagementTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
    public Hashtable getSubAssetList() {
		try {
			ht 					=	dao.getMasterTableIdsAndNames("subAssetManagementId","subAssetManagementDesc","SubAssetManagementTbl","",0,"",0);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return ht;
	}
    // added by anilkumar 
    public DocCrossReferralTbl getLatestRecordByEpisodeId(String patientId) {
    	Session		session  		=	HibernateUtil.getSessionFactory().openSession();
        DocCrossReferralTbl latestRecord = null;
        try {
        	session.beginTransaction();
            String hql = "FROM DocCrossReferralTbl d WHERE d.patientDetailsTbl.patientId = :patientId ORDER BY d.generatedDate DESC";
            Query query = session.createQuery(hql);
            query.setParameter("patientId", patientId);
            query.setMaxResults(1); 

            latestRecord = (DocCrossReferralTbl) query.uniqueResult();
        } catch (Exception e) {
            log.error("Error fetching latest record for patientId: " + patientId, e);
        } finally {
            if (session != null && session.isOpen()) {
                session.close(); 
            }
        }

        return latestRecord;
    }

// Added by Anil Kumar for the employee's full name
     public String getEmpNameFromEmpIdUsingTable(String referalDoctorName) {
		String desc = "";
		try {
			desc =dao.getDescFromId("employeeId","firstName","EmpDetailsTbl",referalDoctorName);
		} catch (Exception e) {
			printStackTraceMessage(e);
			log.error(e);
		}
		return desc;
	}
    // added bby Anil kumar .s for the referal doctor
    public String getPatientReferalDoctorPath(){
    	String filePath = "";
    	try {     
    		filePath	=	dao.getPatientReferalDoctorPath();  
    	} catch (Exception e) {    
    		log.error(e);
    	}
    	return filePath;
    }

    public List<TurnAroundConsTbl> getRecordsByPatientId(String patientId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<TurnAroundConsTbl> records = new ArrayList<>();
        
        try {
            session.beginTransaction();
            String hql = "FROM TurnAroundConsTbl d WHERE d.patientDetailsTbl.patientId = :patientId ORDER BY d.tatId ASC";
            Query query = session.createQuery(hql);
            query.setParameter("patientId", patientId);
            records = query.list(); // Retrieve list of records
        } catch (Exception e) {
            log.error("Error fetching records for patientId: " + patientId, e);
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
        return records;
    }

    
    public Object getObjectWithThreeConditionsUniqueResult(String tblName,String columnName,String id,String columnTwo,String lId , String columnThree ,String llId) {
		
		Object list	= 	new Object();
		try {
			list 			=	dao.getObjectWithThreeConditionsUniqueResult(tblName,columnName,id,columnTwo,lId, columnThree,llId);
			
		} catch (Exception e) {
		   log.error(e);
		}
		return list; 
	}
    
public List getObjectWithThreeConditionsUniqueResult1(String tblName,String columnName,String id,String columnTwo,String lId , String columnThree ,String llId) {
		
	 List list	= 	new ArrayList();
		try {
			list 			=	dao.getObjectWithThreeConditionsUniqueResult1(tblName,columnName,id,columnTwo,lId, columnThree,llId);
			
		} catch (Exception e) {
		   log.error(e);
		}
		return list; 
	}


public Hashtable getMedicalDisiciplineList() {
    Hashtable ht = null;
    try {
        ht = Utility.dao.getMasterTableIdsAndNamess("medicalDisciplineId", "medicalDisciplineDesc", "MasterMedicalDisciplineTbl", "", Integer.valueOf(0), "", 0L);
    }
    catch (Exception e) {
        e.printStackTrace();
    }
    return ht;
}
  

public Hashtable getDepartmentListFromMedicalDiscipline(int id) {
    Hashtable ht = null;

    try {
        ht = Utility.dao.getRadMasterTableIdsAndNamesForGroupByForMedical("masterDepartmentTblByDeptId.deptId", "masterDepartmentTblByDeptId.departmentDesc", "EmpDetailsTbl", "masterMedicalDisciplineTbl.medicalDisciplineId", Integer.valueOf(id), "employementStatus", "active", "masterDepartmentTblByDeptId.deptId","masterDepartmentTblByDeptId.departmentCode");
    }
    catch (Exception e) {
        e.printStackTrace();
    }
    return ht;
}  
//added for employees
public Hashtable getEmployeeLists() {
	Hashtable ht 					= 	null;
	try {
		ht = dao.getEmployeeIdsAndFullNames();
		//ht 							=	dao.getMasterTableIdsAndNames("employeeId","firstName","EmpDetailsTbl",emptyStringValue,emptyIntegerValue,emptyStringValue,emptyIntegerValue);
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
	}
	return ht;
}
public ArrayList getPriceForDoctorServiceMedicalDiscipline(String custActGroup,String customerId,String payerTarrif,Long doctorId,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj,Integer medicalDispId,Integer docDeptId,String patCatogory){
	log.info("-----: getPriceForDoctorService Method :-----");
	ArrayList al	= 	new ArrayList();
	try {
		al 			=	dao.getPriceForDoctorServiceMedicalDiscipline(custActGroup,customerId,payerTarrif,doctorId,rateType,interPatCat,custObj,medicalDispId,docDeptId,patCatogory);
	} catch (Exception e) {
	 
	   log.error(e);
	}
	return al; 
}

public String getCurrentRunningNumberepisode(int transactionId, int year, int serviceEntity) {
	String nextNumber=null;
	try{
		nextNumber = dao.getCurrentRunningNumberForEpisodeRegistration(transactionId, year, serviceEntity);
		}catch(Exception e){ log.error(e);
	}
	return nextNumber;
}

public Hashtable getMasterTableIdsAndNamesForDeptAndMedDescId(Integer deptId,Integer medDiscId) {
    this.log.info((Object)":--------------------- started  getMasterTableIdsAndNamesForDeptAndMedDescId method Execution in utility----------------------- ");
    System.out.println(":--------------------- started  getMasterTableIdsAndNamesForDeptAndMedDescId method Execution in utility ----------------------- ");
    try {
        this.ht = Utility.dao.getMasterTableIdsAndNamesForDeptAndMedDescId("employeeId", "firstName", "EmpDetailsTbl", "masterDepartmentTblByDeptId.deptId", deptId, "masterMedicalDisciplineTbl.medicalDisciplineId", medDiscId, "employementStatus", "active","masterEmpTypeTbl.empTypeId");
    }
    catch (Exception e) {
        this.log.error((Object)e);
        e.printStackTrace();
    }
    return this.ht;
}

public String getPatientId(String id) {
	String patId="";
	ArrayList list						=	 null;	
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try {
		list						=	 new ArrayList();
		session.beginTransaction();	
	    list			    =   (ArrayList)session.createQuery("select patientDetailsTbl.patientId from EpisodeDetailsTbl c where c.patientDetailsTbl.patientId='"+id+"' and c.episodeType='opd' order by c.generatedTime DESC ").setMaxResults(1).list();
      if(list!=null && list.size()>0 && list.get(0)!=null){
    	 patId=(String) list.get(0);
      }
	    session.getTransaction().commit();
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
		 if(session.isOpen()){session.close();}
	}
	return patId;
}
public String getVisitType(String id) {
	String visitId="";
	ArrayList list						=	 null;	
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try {
		list						=	 new ArrayList();
		session.beginTransaction();	
	    list			    =   (ArrayList)session.createQuery("select episodeType from EpisodeDetailsTbl c where c.patientDetailsTbl.patientId='"+id+"' and c.episodeType='opd' order by c.generatedTime DESC ").setMaxResults(1).list();
      if(list!=null && list.size()>0 && list.get(0)!=null){
    	  visitId=(String) list.get(0);
      }
	    session.getTransaction().commit();
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
		 if(session.isOpen()){session.close();}
	}
	return visitId;
}
public Integer getMedicalDisciplineId(String id) {
	Integer mediclId=0;
	ArrayList list						=	 null;	
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try {
		list						=	 new ArrayList();
		session.beginTransaction();	
	    list			    =   (ArrayList)session.createQuery("select masterMedicalDisciplineTbl.medicalDisciplineId from EpisodeDetailsTbl c where c.patientDetailsTbl.patientId='"+id+"' and c.episodeType='opd' order by c.generatedTime DESC ").setMaxResults(1).list();
      if(list!=null && list.size()>0 && list.get(0)!=null){
    	  mediclId=(Integer)list.get(0);
      }
	    session.getTransaction().commit();
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
		 if(session.isOpen()){session.close();}
	}
	return mediclId;
}
public Integer getMedicalDeptId(String id) {
	Integer deptId=0;
	ArrayList list						=	 null;	
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try {
		list						=	 new ArrayList();
		session.beginTransaction();	
	    list			    =   (ArrayList)session.createQuery("select masterDepartmentTblForPrimaryDoctor.deptId from EpisodeDetailsTbl c where c.patientDetailsTbl.patientId='"+id+"' and c.episodeType='opd' order by c.generatedTime DESC ").setMaxResults(1).list();
      if(list!=null && list.size()>0 && list.get(0)!=null){
    	  deptId=(Integer)list.get(0);
      }
	    session.getTransaction().commit();
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
		 if(session.isOpen()){session.close();}
	}
	return deptId;
}
public Long getMedicalDocId(String id) {
	Long deptId=0l;
	ArrayList list						=	 null;	
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try {
		list						=	 new ArrayList();
		session.beginTransaction();	
	    list			    =   (ArrayList)session.createQuery("select empDetailsTbl.employeeId from EpisodeDetailsTbl c where c.patientDetailsTbl.patientId='"+id+"' and c.episodeType='opd' order by c.generatedTime DESC ").setMaxResults(1).list();
      if(list!=null && list.size()>0 && list.get(0)!=null){
    	  deptId=(Long)list.get(0);
      }
	    session.getTransaction().commit();
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
		 if(session.isOpen()){session.close();}
	}
	return deptId;
}
public ArrayList getPatientFiles(String patientId) {
	ArrayList list = null;
	Session session = HibernateUtil.getSessionFactory().openSession();
	try {
		list = new ArrayList();
		session.beginTransaction();
		Query query = session.createSQLQuery("SELECT Y.patient_id,(select first_name||' '||last_name from patient_details_tbl where patient_id = edt1.patient_id)as Patient_Name,edt1.episode_id,Y.gen_date as Generated_Date FROM (Select distinct X.patient_id,X.gen_date From episode_details_tbl edt,(SELECT patient_id,max(generated_date) as gen_date FROM episode_details_tbl GROUP BY patient_id )X Where X.patient_id = '"+patientId+"' and X.patient_id = edt.patient_id)Y,episode_details_tbl edt1 WHERE edt1.patient_id = Y.patient_id and edt1.generated_date = Y.gen_date");
		list=(ArrayList)query.setMaxResults(1).list();
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	} finally {
		if (session.isOpen()) {
			session.close();
		}
	}
	return list;
}
public Hashtable getMasterCampLocationsList() {
	log.info("-----: getMasterCampLocationsList Method :-----");
	Hashtable ht	= 	new Hashtable();
	try {
		ht 			=	dao.getMasterTableIdsAndNames("campId","campDescription","MasterCampLocationTbl","",0,"",0);
		
	} catch (Exception e) {
	   log.error(e);
	}
	return ht; 
}
public Hashtable getEmployeeListActive() {
	Hashtable ht 					= 	null;
	try {
		ht = dao.getEmployeeIdsAndFullNameActive();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
	}
	return ht;
}

public boolean updateCurrentRunningNumberEpisodeOPd(int transactionId, int year, int serviceEntity,String currentNumber){
	boolean isUpdate=true;
	try{
		//isUpdate = dao.updateCurrentRunningNumber(transactionId, year, serviceEntity, currentNumber);
		isUpdate = dao.updateCurrentRunningNumberEpisodeOped(transactionId, year, serviceEntity, currentNumber);
	}catch(Exception e){ log.error(e);
	}
	return isUpdate;
 }
public ArrayList getCorporateDetailsTbl(String episodeId) {
	ArrayList list				=   null;
	Session session 		 =	   HibernateUtil.getSessionFactory().openSession();
	try {
		list					 =	   new ArrayList();
		session.beginTransaction();	
		StringBuffer queryBuf	 =	new StringBuffer(" from CorporateCoverLetterTbl c where c.episodeDetailsTbl.episodeId='"+episodeId+"'");
		//queryBuf.append(" order by c.letterId asc");
		list 					 =    (ArrayList)session.createQuery(queryBuf.toString()).list();
		log.info("------------------list in tnm ---------------------------------------------"+list.size());
		session.getTransaction().commit();
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
		if(session.isOpen()){session.close();}
	}	
	return list;		
}
public ArrayList searchPatientFile(String term) {//added by saipriya for file tracking
	ArrayList list = null;
	Session session = HibernateUtil.getSessionFactory().openSession();
	try {
		list = new ArrayList();
		session.beginTransaction();
		Query query = session.createSQLQuery("SELECT A.* FROM (SELECT X.PATIENT_ID,(SELECT FIRST_NAME || ' ' || LAST_NAME FROM PATIENT_DETAILS_TBL WHERE PATIENT_ID = X.PATIENT_ID ) AS PATIENT_NAME, X.GEN_DATE, EDT.EPISODE_ID FROM EPISODE_DETAILS_TBL EDT,(SELECT PATIENT_ID, MAX(GENERATED_DATE) AS GEN_DATE FROM EPISODE_DETAILS_TBL GROUP BY PATIENT_ID) X WHERE X.PATIENT_ID = EDT.PATIENT_ID AND EDT.GENERATED_DATE = X.GEN_DATE) A WHERE "
				+ "(UPPER(A.PATIENT_NAME) LIKE '%"+term+"%' OR  UPPER(A.PATIENT_ID) LIKE '%"+term+"%' OR UPPER(A.EPISODE_ID)  LIKE '%"+term+"%')");
		list=(ArrayList)query.setMaxResults(20).list();
		
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	} finally {
		if (session.isOpen()) {
			session.close();
		}
	}
	return list;
}
public ArrayList searchFileCreation(String term) {
	ArrayList list = null;
	Session session = HibernateUtil.getSessionFactory().openSession();
	try {
		list = new ArrayList();
		session.beginTransaction();
		Query query = session.createQuery("SELECT f.patientDetailsTbl.patientId,f.patientName,f.episodeDetailsTbl.episodeId,f.lastEpisodeDate,f.caseSheetId,f.locationId from FileCreationTbl f where f.fileStatus='1' and "
				+ "(UPPER(f.patientDetailsTbl.patientId) like '%"+term+"%' "
				+ " or UPPER(f.patientName) like '%"+term+"%'"
				+ " or UPPER(f.episodeDetailsTbl.episodeId) like '%"+term+"%'"
				+ " or UPPER(f.caseSheetId) like '%"+term+"%')");
		list=(ArrayList)query.setMaxResults(20).list();	
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	} finally {
		if (session.isOpen()) {
			session.close();
		}
	}
	return list;
}

//sohaib
public String getMasterpatcatDescFromId(Integer patientCategoryId) {
	String desc = "";
	try {
		desc =dao.getDescFromId2("patientCategoryId","patientCategoryDesc","MasterPatientcategoryTbl",patientCategoryId);
	} catch (Exception e) {
		 
		log.error(e);
	}
	return desc;
}
public Hashtable getDepartmentFromEmployeeConsultant() {
	Hashtable ht 					= 	null;
	try {
		ht = dao.getDepartmentFromEmployeeConsultant();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
	}
	return ht;
}
public ArrayList searchInActiveFileCreation(String term) {
	ArrayList list = null;
	Session session = HibernateUtil.getSessionFactory().openSession();
	try {
		list = new ArrayList();
		session.beginTransaction();
		Query query = session.createQuery("SELECT f.patientDetailsTbl.patientId,f.patientName,f.episodeDetailsTbl.episodeId,f.lastEpisodeDate,f.caseSheetId,f.locationId from FileCreationTbl f where f.fileStatus='0' and "
		+ "(UPPER(f.patientDetailsTbl.patientId) like '%"+term+"%' "
		+ " or UPPER(f.patientName) like '%"+term+"%'"
		+ " or UPPER(f.episodeDetailsTbl.episodeId) like '%"+term+"%'"
		+ " or UPPER(f.caseSheetId) like '%"+term+"%')");
		list=(ArrayList)query.setMaxResults(20).list();	
		session.getTransaction().commit();
	} catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	} finally {
		if (session.isOpen()) {
			session.close();
		}
	}
	return list;
}
public ArrayList fetch(String id) {
    this.log.info((Object)" -- start getHistoryOfCCByCC method Excution -- ");
    String str="false";
    Session session = HibernateUtil.getSessionFactory().openSession();
	int listSize						=	0;
	ArrayList list=null;
    try {
    	list = new ArrayList();
    	session.beginTransaction();
		Query query = session.createQuery("from FileCreationTbl where caseSheetId='"+id+"' ");
		list=(ArrayList)query.list();
		session.getTransaction().commit();
	} 
    catch(Exception e) {
    	printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	} finally {
		if (session.isOpen()) {
			session.close();
		}
	}
	return list;
}
public ArrayList gitch(String id) {
    Session session = HibernateUtil.getSessionFactory().openSession();
	int listSize						=	0;
	ArrayList list=null;
    try {
    	list = new ArrayList();
    	session.beginTransaction();
		Query query = session.createSQLQuery(" select case_sheet_id from file_creation_tbl  where gen_date_time in"
				+ "(SELECT max(gen_date_time)  FROM file_creation_tbl where (UPPER(case_sheet_id) like '"+id+"%' or LOWER(case_sheet_id) like '"+id+"%')) order by file_creation_id desc");
		list=(ArrayList)query.setMaxResults(1).list();
		session.getTransaction().commit();
	} 
    catch(Exception e) {
    	printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	} finally {
		if (session.isOpen()) {
			session.close();
		}
	}
	return list;
}
public ArrayList<Object[]> teleConsultationList(String userId){
	
	Session session 			= 	HibernateUtil.getSessionFactory().openSession();
	ArrayList<Object[]> list = null;
	try {
		list						=	 new ArrayList<>();
		session.beginTransaction();
		list							=	 (ArrayList<Object[]>)session.createQuery("select t.teleConsultationId,t.empDetailsTbl.employeeId,t.userProfilesTbl.userId,t.patientDetailsTbl.patientId,t.episodeDetailsTbl.episodeId,t.teleFlag,concat(t.patientDetailsTbl.firstName,' ',t.patientDetailsTbl.lastName),concat(t.empDetailsTbl.firstName,' ',t.empDetailsTbl.lastName),t.status,t.generatedDateTime from TeleConsultationTbl t where t.userProfilesTbl.userId='"+userId+"' and t.episodeDetailsTbl.status='open' and t.teleFlag='1' and t.generatedDate = today ORDER BY t.teleConsultationId DESC").list();	
		session.getTransaction().commit();
	}  catch (Exception e) {
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return list;
}
//added by spandana  for bill reprint serach screen
public ArrayList searchPatientForEncounterFromMaster(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
				list 						=    (ArrayList)session.createQuery("select e.patientId,concat(' ',e.firstName,concat(' ',e.lastName)),e.masterGenderTbl.genderDesc," +
											 " e.masterGenderTbl.genderId,e.dob,e.mobile,e.masterPatientcategoryTbl.patientCategoryDesc,e.masterInterPatCategoryTbl.interPatCategoryPer," +
											 " e.patientCategoryDesc, e.patientStatus, e.remarks, (select p.masterPatientSourceTbl.patientSourceDesc from MasterPatientDetailsTbl p " +
											 " where p.patientId=e.patientId)  from  MasterPatientDetailsTbl e where" +
											 " (e.patientId like '"+getPrefix()+"' or e.patientId like 'EXT%' or e.patientId like 'CL%' or e.patientId like 'MR%' or e.patientId like 'TM%'  or e.patientId like 'FN%') and " +
											 " ((UPPER(e.patientId) like '%"+term+"%') or (UPPER(e.firstName) like '%"+term+"%') or (UPPER(e.lastName) like '%"+term+"%')   ) " ).setMaxResults(100).list();
			
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.clear();session.close();}
		}
		return list;
}
public Hashtable getLocationsListByServiceEntityForLoc(String serviceEntityId) {
	Integer emptyIntegerValue		=	0;
	String emptyStringValue		=	"";
	int id=0;
	if(serviceEntityId!=null && !serviceEntityId.equals(""))
	id = Integer.parseInt(serviceEntityId);
	
	Hashtable ht 			= 	null;
	try {
		ht 					=	dao.getMasterTableIdsAndNames("masterLocationTbl.locationId","masterLocationTbl.locationDesc","LocationSeAssignmentTbl","masterServiceEntityTbl.serviceEntityId",id,emptyStringValue,emptyIntegerValue);
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
	}
	return ht;
}
//added by yamini 
public ArrayList<Object[]> getThreeColumnsFromLabSampleMcTbl(String episodeId, String OrderId, String serviceName) {
	ArrayList<Object[]> list						=	 null;		
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try {
		list						=	 new ArrayList();
		session.beginTransaction();	
		list 						=    (ArrayList<Object[]>)session.createQuery("select e.sampleId, e.barcodeID, e.pstatus from  LabSampleMcTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.orderID='"+OrderId+"' and e.episodeServiceRenderedTbl.serviceAlias='"+serviceName+"' order by e.episodeServiceRenderedTbl.generatedTime" ).list();
		session.getTransaction().commit();
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
		 if(session.isOpen()){session.close();}
	}
	return list;
}
//varshini
public ArrayList deptwiseDoctorListBasedOnMedicalDescipline(Integer deptId,Integer medicalDesId){
	ArrayList list				=	new ArrayList();
	try{
		list					=	dao.deptwiseDoctorListBasedOnMedicalDescipline(deptId,medicalDesId);
	}catch(Exception e){
		 
		log.error(e);
	}
	return list;
}
public Hashtable getDeptListByDivision(String division,String serviceEntity,String locationId) {
	
	Integer id =0,divisonId=0,serviceEntityId=0;
	if(locationId!=null && !locationId.equals("") && !locationId.equals("Select"))
		id = Integer.parseInt(locationId);
	if(division!=null && !division.equals("") && !division.equals("Select"))
		divisonId = Integer.parseInt(division);
	if(serviceEntity!=null && !serviceEntity.equals("") && !serviceEntity.equals("Select"))
		serviceEntityId = Integer.parseInt(serviceEntity);
	Hashtable ht 			= 	null;
	try {
		ht 					=	dao.getMasterTableIdsAndNamesForThreeIntegers("masterDepartmentTbl.deptId","masterDepartmentTbl.departmentDesc","DepartmentDivisionAssignmentTbl","masterLocationTbl.locationId",id,"masterDivisionTbl.divisionId",divisonId,"masterServiceEntityTbl.serviceEntityId",serviceEntityId);
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
	}
	return ht;
}
public Hashtable getLabAmendmentReasonList() {
	Hashtable ht 					= 	null;
	try {
		ht = dao.getLabAmendmentReasonList();
	} catch (Exception e) {
		 
		log.error(e);
	}
	return ht;
}
// added by anilkumar
public Object getObjectIgnoreCase(String className, String columnName, String value, int someInt, long someLong) {
    Session session = HibernateUtil.getSessionFactory().openSession();
    Object result = null;

    try {
        session.beginTransaction();  

        String hql = "FROM " + className + " WHERE LOWER(" + columnName + ") = :value";
        Query query = session.createQuery(hql);
        query.setParameter("value", value.toLowerCase());

        result = query.uniqueResult();

        session.getTransaction().commit();  
    } catch (Exception e) {
        if (session.getTransaction().isActive()) {
            session.getTransaction().rollback(); 
        }
        e.printStackTrace();
    } finally {
        session.close(); 
    }

    return result;
}


public List getObjectListWithFourConditions(String tblName,String columnName,String id,String columnTwo,String lId,String columnThree,String llId,String columnFour,String fourVal) {
	
	List list	= 	new ArrayList();
	try {
		list 			=	dao.getObjectListWithThreeConditions(tblName,columnName,id,columnTwo,lId,columnThree,llId,columnFour,fourVal);
		
	} catch (Exception e) {
	   log.error(e);
	}
	return list; 
}

public ArrayList getChangeHistoryCOA(String id,String tableName){
	ArrayList list				=	new ArrayList();
	try{
		list					=	dao.getChangeHistoryCOA(id,tableName);
	}catch(Exception e){
		 
		log.error(e);
	}
	return list;
}
public ArrayList updateTeleConsultation(String episodeId,String flag) {
	ArrayList list						=	 null;	
	Session session 	= 	HibernateUtil.getSessionFactory().openSession();
	try {
		list						=	 new ArrayList();
		session.beginTransaction();	
		Integer teleConsultationId = 0;
			list 						=    (ArrayList)session.createQuery("select teleConsultationId,teleFlag from TeleConsultationTbl where episodeDetailsTbl.episodeId='"+episodeId+"' and episodeDetailsTbl.status='open' " ).list();
		if(list!=null && list.size()>0) {
			for (int i = 0; i < list.size(); i++) {
				Object[] obj	=	(Object[])list.get(i);
				if(obj!=null && obj.length >0){
					if(obj[0]!=null){
						teleConsultationId = Integer.parseInt(obj[0].toString());
						TeleConsultationTbl  t = (TeleConsultationTbl)getObject("TeleConsultationTbl", "teleConsultationId", "", teleConsultationId, 0l);
						if(t!=null) {
							
							if(flag!=null && !flag.equals("") && flag.equals("1")) {
								t.setStatus("Missed");
							}else if(flag!=null && !flag.equals("") && flag.equals("0")) {
								t.setStatus("Close");
								t.setTeleFlag((byte)0);
							}
					    	update(t);
						}
					}
				}
			}
		}
		session.getTransaction().commit();
	}catch(Exception e){
		printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}
	finally {
		 if(session.isOpen()){session.clear();session.close();}
	}
	return list;
}
//for autocomplete manager
	public ArrayList searchStatusOpen1Discont(String term) {
		ArrayList list						=	 null;	
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("select e.patientDetailsTbl.patientId,concat(' ',concat(e.patientDetailsTbl.firstName,concat(' ',e.patientDetailsTbl.lastName))),e.patientDetailsTbl.masterGenderTbl.genderDesc,e.patientDetailsTbl.masterGenderTbl.genderId,e.patientDetailsTbl.dob,(select p.mobile from PatientDetailsTbl p where p.patientId=e.patientDetailsTbl.patientId and e.status='open'),e.episodeId,e.episodeType,e.status,e.generatedDate,e.patientDetailsTbl.patientStatus,e.patientDetailsTbl.remarks,e.patientDetailsTbl.masterPatientcategoryTbl.patientCategoryDesc from  EpisodeDetailsTbl e where ((UPPER(e.patientDetailsTbl.patientId) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.firstName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+term+"%') or (UPPER(e.patientDetailsTbl.mobile) like '%"+term+"%') or (UPPER(e.episodeId) like '%"+term+"%'))  and  e.episodeType in ('hlck','opd','proc','ipd','dac','tc','diag','emg') and status='open' order by e.generatedDate" ).setMaxResults(40).list();  
			
			session.getTransaction().commit();
		}catch(Exception e){
			printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	public ArrayList getPriceForCrossReferal(String custActGroup,String customerId,String payerTarrif,Long doctorId,Integer rateType,Double interPatCat,MsCustomerSpTbl custObj,Integer medicalDispId,Integer docDeptId,String patCatogory){
		log.info("-----: getPriceForDoctorService Method :-----");
		ArrayList al	= 	new ArrayList();
		try {
			al 			=	dao.getPriceForCrossReferal(custActGroup,customerId,payerTarrif,doctorId,rateType,interPatCat,custObj,medicalDispId,docDeptId,patCatogory);
		} catch (Exception e) {
		 
		   log.error(e);
		}
		return al; 
	}

}



