package com.cgsl.neura.master;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.ConversionFactorTbl;
import com.cgsl.neura.bean.HsnGstMappingTbl;
import com.cgsl.neura.bean.MasterAeTitleTbl;
import com.cgsl.neura.bean.MasterBaseUnitTbl;
import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.bean.MasterBloodGroupTbl;
import com.cgsl.neura.bean.MasterBuyingGroupTbl;
import com.cgsl.neura.bean.MasterCardiologyTestTypeTbl;
import com.cgsl.neura.bean.MasterContainerTypeTbl;
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDrugCategoryTbl;
import com.cgsl.neura.bean.MasterFilmSizeTbl;
import com.cgsl.neura.bean.MasterFilmTypeTbl;
import com.cgsl.neura.bean.MasterHsnGroupTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterManufactureTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterMaterialServiceCardiologyTbl;
import com.cgsl.neura.bean.MasterMaterialServiceRadiologyTbl;
import com.cgsl.neura.bean.MasterMaterialStoreTbl;
import com.cgsl.neura.bean.MasterMethodologySpTbl;
import com.cgsl.neura.bean.MasterModalityTbl;
import com.cgsl.neura.bean.MasterMoleculeTbl;
import com.cgsl.neura.bean.MasterOrderUnitTbl;
//import com.cgsl.neura.bean.MasterPhysicalLocationTbl;
import com.cgsl.neura.bean.MasterProfitCenterTbl;
import com.cgsl.neura.bean.MasterRadiologyTestTypeTbl;
import com.cgsl.neura.bean.MasterRouteTbl;
import com.cgsl.neura.bean.MasterSampleTypeTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.MasterTestgroupTbl;
import com.cgsl.neura.bean.MasterUomSpTbl;
import com.cgsl.neura.bean.MasterValuationClassTbl;
import com.cgsl.neura.bean.MatRouteAssgnTbl;
import com.cgsl.neura.bean.MsFormOfDosageSpTbl;
import com.cgsl.neura.bean.MsLaboratorySpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsMaterialPackGroupSpTbl;
import com.cgsl.neura.bean.MsMaterialTypeSpTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * @author phanikumar.p
 *
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class MMDBAction extends DispatchAction {
	
	MMDAO dao     				=   new MMDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(MaterialMasterDBAction.class);
	
	/**
	 * To create Material Master
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward saveMM(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			HttpSession userSession				=	request.getSession(false);
			MsMatServiceHeaderSpTbl bean	=  	(MsMatServiceHeaderSpTbl) form;
			if(request.getParameter("materialDesc")!=null && !request.getParameter("materialDesc").equals("")){
				bean.setMaterialDesc(request.getParameter("materialDesc").toUpperCase());
			}
			MsMaterialTypeSpTbl mmt	=	null;
			if(request.getParameter("materialType") != null && !request.getParameter("materialType").equals("")) {
				mmt	=	new MsMaterialTypeSpTbl();
				mmt.setMaterialTypeSpId(Integer.parseInt(request.getParameter("materialType")));
			}
			bean.setMsMaterialTypeSpTbl(mmt);
			MasterServiceEntityTbl mse			=	null;
			if(request.getParameter("serviceEntity") != null && !request.getParameter("serviceEntity").equals("")) {
				mse = new MasterServiceEntityTbl();
				mse.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
			}
			bean.setMasterServiceEntityTbl(mse);
			MasterLocationTbl mlt				=	null;
			if(request.getParameter("locationId") != null && !request.getParameter("locationId").equals("")) {
				mlt = new MasterLocationTbl();
				mlt.setLocationId(Integer.parseInt(request.getParameter("locationId")));
			}
			bean.setMasterLocationTbl(mlt);
			MasterMaterialGroupSpTbl mgt	=	null;
			if(request.getParameter("materialGroup") != null && !request.getParameter("materialGroup").equals("")) {
				mgt = new MasterMaterialGroupSpTbl();
				mgt.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroup")));
			}
			bean.setMasterMaterialGroupSpTbl(mgt);
			MasterDepartmentTbl	mdt				=	null;
			if(request.getParameter("deptId") != null && !request.getParameter("deptId").equals("")) {
				mdt = new MasterDepartmentTbl();
				mdt.setDeptId(Integer.parseInt(request.getParameter("deptId")));
			}
			 bean.setMasterDepartmentTbl(mdt);
			MasterStoreTbl storeTbl				=	null;
			if(request.getParameter("centralStoreId") != null && !request.getParameter("centralStoreId").equals("")) {
				storeTbl = new MasterStoreTbl();
				storeTbl.setStoreId(Integer.parseInt(request.getParameter("centralStoreId")));
			}
			bean.setMasterStoreTbl(storeTbl);
			//for HSN Group				
			MasterHsnGroupTbl mhg				=	null;		
			if(request.getParameter("hsnGrpId") != null && !request.getParameter("hsnGrpId").equals("")) {		
				mhg	=	new MasterHsnGroupTbl();		
				mhg.setHsnGrpId(Integer.parseInt(request.getParameter("hsnGrpId")));		
			}		
			bean.setMasterHsnGroupTbl(mhg);		
			if(request.getParameter("hsnCode") != null && !request.getParameter("hsnCode").equals("")) {		
				bean.setHsnCode(request.getParameter("hsnCode"));			
			}		
				
			if(request.getParameter("matStatus") != null && request.getParameter("matStatus").equalsIgnoreCase("Active")) {
				bean.setDeleteFlag("0");
			}else{
				bean.setDeleteFlag("1");
			}
			if(request.getParameter("isStockable") != null && !request.getParameter("isStockable").equals("")) {
				bean.setIsStockable(request.getParameter("isStockable"));
			}
			//Base unit
			MasterBaseUnitTbl	mbu				=	null;
			int baseId 		= 	0;
			if(request.getParameter("baseUnit") != null && !request.getParameter("baseUnit").equals("")) {
				mbu = new MasterBaseUnitTbl();
				baseId = Integer.parseInt(request.getParameter("baseUnit"));
				mbu.setBaseUnitId(baseId);
			}
			bean.setMasterBaseUnitTbl(mbu);
			// order unit
			MasterOrderUnitTbl	mou				=	null;
			int orderId		=	0;
			if(request.getParameter("orderUnit") != null && !request.getParameter("orderUnit").equals("")) {
				mou = new MasterOrderUnitTbl();
				orderId = Integer.parseInt(request.getParameter("orderUnit"));
				mou.setOrderUnitId(orderId);
			}
			bean.setMasterOrderUnitTbl(mou);
			
			MsLaboratorySpTbl msLab = null;
			if(request.getParameter("labName") != null && !request.getParameter("labName").equals("")) {
				msLab = new MsLaboratorySpTbl();
				msLab.setLaboratorySpId(Long.parseLong(request.getParameter("labName")));
			}
			bean.setMsLaboratorySpTbl(msLab);
			//Buying group / Purchasing group MasterBuyingGroupTbl
			MasterBuyingGroupTbl	mbg			=	null;
			if(request.getParameter("buyingGroup") != null && !request.getParameter("buyingGroup") .equals("")) {
				mbg = new MasterBuyingGroupTbl();
				mbg.setBuyingGroupId(Integer.parseInt(request.getParameter("buyingGroup")));
			}
			bean.setMasterBuyingGroupTbl(mbg);
			//Accounting Data
			MasterValuationClassTbl	mvt			=	null;
			if(request.getParameter("valuationClass") != null && !request.getParameter("valuationClass") .equals("")) {
				mvt = new MasterValuationClassTbl();
				mvt.setValuationClassId(Integer.parseInt(request.getParameter("valuationClass")));
			}
			bean.setMasterValuationClassTbl(mvt);
			MasterProfitCenterTbl mpt			=	null;
			if(request.getParameter("profitCenter") != null && !request.getParameter("profitCenter").equals("")) {
				mpt = new MasterProfitCenterTbl();
				mpt.setProfitCenterId(Integer.parseInt(request.getParameter("profitCenter")));
			}
			bean.setMasterProfitCenterTbl(mpt);
			//Cost Center
			MasterCostCenterTbl mct = null;
			if(request.getParameter("costCenterId") != null && !request.getParameter("costCenterId").equals("")) {
				mct = new MasterCostCenterTbl();
				mct.setCostCenterId(Integer.parseInt(request.getParameter("costCenterId")));
			}
			bean.setMasterCostCenterTbl(mct);
			
			if(request.getParameter("priceControl")!=null && !request.getParameter("priceControl").equals("")){
				bean.setPriceControl(request.getParameter("priceControl"));
			}
			if(request.getParameter("standardPrice") != null && !request.getParameter("standardPrice").equals("")) {
				bean.setStandaredPrice(Double.parseDouble(request.getParameter("standardPrice")));
			} else {
				bean.setStandaredPrice(0.00);
			}
			if(request.getParameter("interpretation")!=null && !request.getParameter("interpretation").equals("")){
				bean.setInterpretation(request.getParameter("interpretation"));
			}
			if(request.getParameter("movingPrice") != null && !request.getParameter("movingPrice").equals("")) {
				bean.setMovingPrice(Double.parseDouble(request.getParameter("movingPrice")));
			} else {
				bean.setMovingPrice(0.00);
			}
			MasterBillHeadsTbl billHead		=	null;
			if(request.getParameter("billHead") != null && !request.getParameter("billHead").equals("")) {
				billHead = new MasterBillHeadsTbl();
				billHead.setBillHeadsId(Long.parseLong(request.getParameter("billHead")));
			}
			bean.setMasterBillHeadsTbl(billHead);
			
			if(request.getParameter("grade")!=null && !request.getParameter("grade").equals("")){
				bean.setGrade(request.getParameter("grade"));
			}
			if(request.getParameter("mtposMaraAll")!=null && !request.getParameter("mtposMaraAll").equals("")){
				bean.setMtposMara(request.getParameter("mtposMaraAll"));
			}
			
			MsMaterialPackGroupSpTbl packgp		=	null;
			if(request.getParameter("packGrpCode") != null && !request.getParameter("packGrpCode").equals("")) {
				packgp = new MsMaterialPackGroupSpTbl();
				packgp.setMaterialPackGroupSpCode(request.getParameter("packGrpCode"));
			}
			bean.setMsMaterialPackGroupSpTbl(packgp);
			if(request.getParameter("highlyRiskyDrugs")!=null && !request.getParameter("highlyRiskyDrugs").equals("")){
				if(request.getParameter("highlyRiskyDrugs").equals("on"))
				bean.setHighlyRiskyDrugs("X");
				else
					bean.setHighlyRiskyDrugs(null);
			}else
				bean.setHighlyRiskyDrugs(null);
			if(request.getParameter("laslDrug")!=null && !request.getParameter("laslDrug").equals("")){
				if(request.getParameter("laslDrug").equals("on"))
				bean.setLaslDrug("X");
				else
					bean.setLaslDrug(null);
			}else
				bean.setLaslDrug(null);
			if(request.getParameter("restrictedAntibiotics")!=null && !request.getParameter("restrictedAntibiotics").equals("")){
				if(request.getParameter("restrictedAntibiotics").equals("on"))
				bean.setRestrictedAntibiotics("X");
				else
					bean.setRestrictedAntibiotics(null);
			}else
				bean.setRestrictedAntibiotics(null);
			if(request.getParameter("chemo")!=null && !request.getParameter("chemo").equals("")){
				bean.setChemo("1");
			}else{
				bean.setChemo("0");
			}
			if(request.getParameter("formulary")!=null && !request.getParameter("formulary").equals("")){
				bean.setFormulary("1");
			}else{
				bean.setFormulary("0");
			}
			if(request.getParameter("scheduleH1")!=null && !request.getParameter("scheduleH1").equals("")){
				bean.setScheduleH1("1");
			}else{
				bean.setScheduleH1("0");
			}
			if(request.getParameter("itemstrength")!=null && !request.getParameter("itemstrength").equals("")){
				bean.setItemstrength("1");
			}else{
				bean.setItemstrength("0");
			}
			if(request.getParameter("narcoticsDrugs")!=null && !request.getParameter("narcoticsDrugs").equals("")){
				bean.setNarcoticsDrugs(request.getParameter("narcoticsDrugs"));
			}
			MsFormOfDosageSpTbl formOfDosage = null;
			if(request.getParameter("formOfDosage")!=null && !request.getParameter("formOfDosage").equals("")){
				formOfDosage = new MsFormOfDosageSpTbl();
				formOfDosage.setFormOfDosageSpId(request.getParameter("formOfDosage"));
			}else{		
				formOfDosage = new MsFormOfDosageSpTbl();		
				formOfDosage.setFormOfDosageSpId("NA");		
			}
			bean.setMsFormOfDosageSpTbl(formOfDosage);
			//For Drug Category
			MasterDrugCategoryTbl drugCategory = null;
			if(request.getParameter("drugCategory")!=null && !request.getParameter("drugCategory").equals("")){
				drugCategory = new MasterDrugCategoryTbl();
				drugCategory.setDrugCategoryId(Integer.parseInt(request.getParameter("drugCategory")));
			}
			bean.setMasterDrugCategoryTbl(drugCategory);
			MasterModalityTbl modality = null;
			if(request.getParameter("modalityTestType")!=null && !request.getParameter("modalityTestType").equals("")){
				modality = new MasterModalityTbl();	
				modality.setModalityId(Integer.parseInt(request.getParameter("modalityTestType")));
			}
			bean.setMasterModalityTbl(modality);			
			MasterAeTitleTbl ae = null;
			if(request.getParameter("aeTestType")!=null && !request.getParameter("aeTestType").equals("")){
				ae = new MasterAeTitleTbl();	
				ae.setAeId(Integer.parseInt(request.getParameter("aeTestType")));
			}
			bean.setMasterAeTitleTbl(ae);
			//For physical Location by varshini
			
			MasterManufactureTbl manfacture = null;
			if(request.getParameter("manufacture")!=null && !request.getParameter("manufacture").equals("")){
				manfacture = new MasterManufactureTbl();
				manfacture.setManufactureId(Integer.parseInt(request.getParameter("manufacture")));
			}
			bean.setMasterManufactureTbl(manfacture);
			if(request.getParameter("batchMgmt")!=null && !request.getParameter("batchMgmt").equals("")){
				bean.setIsBatchMgmt((byte)1);
			}else{
				bean.setIsBatchMgmt((byte)0);
			}
			//molecule is nothing but Generic Name
			MasterMoleculeTbl molecule = null;
			if(request.getParameter("molecule")!=null && !request.getParameter("molecule").equals("")){
				molecule = new MasterMoleculeTbl();
				molecule.setMoleculeId(Integer.parseInt(request.getParameter("molecule")));
			}
			bean.setMasterMoleculeTbl(molecule);
			if(request.getParameter("moleculeDesc")!=null && !request.getParameter("moleculeDesc").equals("")){
				bean.setBasicMaterialDesc(request.getParameter("moleculeDesc"));
			}
			if(request.getParameter("Openmm") != null && request.getParameter("Openmm").equalsIgnoreCase("Yes")) {
				bean.setIsOpenMateral("1");
			}else{
				bean.setIsOpenMateral("0");
			}
			//machine codes are putting as null
			bean.setMachineID(null);
			bean.setMachineServiceCode("");
			bean.setMachineServiceName("");
			HttpSession session				=	request.getSession(false);
			UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy					=	util.getDoctorFullName(user.getEmpDetailsTbl());
			bean.setGeneratedBy(genBy);
			boolean checkFlag	=	false;
			boolean saveflag	=	false;
			String id 			=	"";
			synchronized (this) { 
				int year = Calendar.getInstance().get(Calendar.YEAR);
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(resultdate);
				checkFlag	=	dao.checkAvailableMM(bean);
				if(checkFlag){
					if( bean.getMasterMaterialGroupSpTbl()!=null){
						if( bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 29 || bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 19) { // Laboratory, blood bank,Cardiology(20),Nuclear Medicine
							id =  dao.getCurrentRunningNumberMM(2341,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						}else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 38) { // Radiology(RAD)
							id =  dao.getCurrentRunningNumberMM(2374,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						}else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 166){//Pharmacy(PHR)
							id =  dao.getCurrentRunningNumberMM(2384,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						}else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 20){//Cardiology(CARD)
							id =  dao.getCurrentRunningNumberMM(2669,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						}else{//for all materials prefix is MAT(transaction_type_id=2385 and document_type_id=2386)
							id =  dao.getCurrentRunningNumberMM(2385,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						}
						if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 29) {
							if(request.getParameter("laboratoryMaterialId")!=null && !request.getParameter("laboratoryMaterialId").equals("")) {
								bean.setLaboratoryMaterialId(request.getParameter("laboratoryMaterialId").toUpperCase());}
							else {
								bean.setLaboratoryMaterialId("");}
						}else {
							bean.setLaboratoryMaterialId("");}
						
						if(id!=null && !id.equals("")){
							bean.setMaterialServiceSpId(id);
							saveflag	=	dao.save(bean);
							if(saveflag){
								if( bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 29 || bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 19 || bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 216) { // Laboratory, blood bank,Cardiology(20)
									dao.updateCurrentRunningNumberMM(2341,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								}else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 38) { // Radiology--RAD
									dao.updateCurrentRunningNumberMM(2374,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								}else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 166){//Pharmacy--PHR
									dao.updateCurrentRunningNumberMM(2384,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								}else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 20){//Cardiology(CARD)
									dao.updateCurrentRunningNumberMM(2669,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								}else{//for all materials prefix is MAT(transaction_type_id=2385 and document_type_id=2386)
									dao.updateCurrentRunningNumberMM(2385,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								}
								request.setAttribute("status","Successfully Created Material with ID :"+id);
							}else{
								request.setAttribute("status","Failed to Create Material");
							}
						}else{
							request.setAttribute("status","Failed to generate Material ID");
						}
					}
				}else{
					request.setAttribute("status","Material already exists with this record");
				}
			}//syncronize.....
			if(saveflag){
				//Adding multiple stores into MasterMaterialStoreTbl with this material id,Location and Stores
				if(request.getParameterValues("subStores") != null) {
					MasterMaterialStoreTbl materialStore = new MasterMaterialStoreTbl();
					materialStore.setMsMatServiceHeaderSpTbl(bean);
					materialStore.setMasterLocationTbl(bean.getMasterLocationTbl());
					String storevalues[] = request.getParameterValues("subStores");
					if(storevalues.length > 0 ) {
					   	for(int i=0;i<storevalues.length;i++) {
					   		MasterStoreTbl store = null; 
					   		if(storevalues[i]!=null && !storevalues[i].toString().equals("")){
					   			store = new MasterStoreTbl();
					   			store.setStoreId(Integer.parseInt(storevalues[i]));
					   		}
					   		materialStore.setMasterStoreTbl(store);//Sub Store
							util.save(materialStore);
						}
					}
				}
				//Saving another entry in MasterMaterialStoreTbl For central store
				MasterMaterialStoreTbl materialStore = new MasterMaterialStoreTbl();
				materialStore.setMsMatServiceHeaderSpTbl(bean);
				materialStore.setMasterLocationTbl(bean.getMasterLocationTbl());
				materialStore.setMasterStoreTbl(bean.getMasterStoreTbl());//Central Store
				util.save(materialStore);
				// Save Conversion Factor values
				if(request.getParameter("baseUnitQty") != null && !request.getParameter("baseUnitQty").equals("") && request.getParameter("orderUnitQty") != null && !request.getParameter("orderUnitQty").equals("")) {
					if(orderId > 0 && baseId > 0 && baseId != orderId) {
						
						ConversionFactorTbl conVO 	= 	new ConversionFactorTbl();
						conVO.setMsMatServiceHeaderSpTbl(bean);
						conVO.setMasterLocationTbl(bean.getMasterLocationTbl());
						conVO.setMasterBaseUnitTbl(bean.getMasterBaseUnitTbl());
						conVO.setMasterOrderUnitTbl(bean.getMasterOrderUnitTbl());
						conVO.setBaseUnitQuantity(request.getParameter("baseUnitQty"));
						conVO.setOrderUnitQuantity(request.getParameter("orderUnitQty"));
						util.save(conVO); // saving conversion Factor
					}
				}
				if( bean.getMasterMaterialGroupSpTbl()!=null){
					if( bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 29  || bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 19) { // Laboratory ,Cardiology(20) 
						if(request.getParameter("test") != null && !request.getParameter("test").equals("") ) {
							if(request.getParameter("test").equals("Test")) {
								MasterTestTbl test				= 	new MasterTestTbl();
								test.setMsMatServiceHeaderSpTbl(bean);
								test.setTestDesc(bean.getMaterialDesc());
								// Lab Name
								MsLaboratorySpTbl lab				= 	null;
								if(request.getParameter("labName") != null && !request.getParameter("labName").equals("")) {
									lab				= 	new MsLaboratorySpTbl();
									lab.setLaboratorySpId(Long.parseLong(request.getParameter("labName")));
								}
								test.setMsLaboratorySpTbl(lab);
								// Sample Type
								MasterSampleTypeTbl sample		= 	null;
								if(request.getParameter("sampleType") != null && !request.getParameter("sampleType").equals("")) {
									sample		= 	new MasterSampleTypeTbl();
									sample.setSampleTypeId(Integer.parseInt(request.getParameter("sampleType")));
								}
								test.setMasterSampleTypeTbl(sample);
								// Container Type
								MasterContainerTypeTbl container= 	null;
								if(request.getParameter("containerType") != null && !request.getParameter("containerType").equals("")) {
									container= 	new MasterContainerTypeTbl();
									container.setContainerTypeId(Integer.parseInt(request.getParameter("containerType")));
								}
								test.setMasterContainerTypeTbl(container);
								//BloodGroupId
								MasterBloodGroupTbl mbgt= 	null;
								if(request.getParameter("bloodGroup") != null && !request.getParameter("bloodGroup").equals("")) {
									mbgt= 	new MasterBloodGroupTbl();
									mbgt.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGroup")));
								}
								test.setMasterBloodGroupTbl(mbgt);
								if(request.getParameter("volumeRequired") != null && !request.getParameter("volumeRequired").equals("")) {
									test.setVolumeRequired(request.getParameter("volumeRequired"));
								}
								// Test Method
								MasterMethodologySpTbl testMethod	= 	null;
								if(request.getParameter("testMethod") != null && !request.getParameter("testMethod").equals("")) {
									testMethod	= 	new MasterMethodologySpTbl();
									testMethod.setMethodologySpId(Integer.parseInt(request.getParameter("testMethod")));
								}
								test.setMasterMethodologySpTbl(testMethod);
								if(request.getParameter("expectedTime") != null && !request.getParameter("expectedTime").equals("")) {
									test.setExpectedTimeDays(Integer.parseInt(request.getParameter("expectedTime")));
								}
								MasterUomSpTbl uom	= 	null;
								if(request.getParameter("uomId") != null && !request.getParameter("uomId").equals("")) {
									uom	= 	new MasterUomSpTbl();
									uom.setUomSpId(Integer.parseInt(request.getParameter("uomId")));
								}
								test.setMasterUomSpTbl(uom);
								test.setMasterLocationTbl(bean.getMasterLocationTbl());
								if(request.getParameter("outSourceSampled")!=null && !request.getParameter("outSourceSampled").equals("")){
									test.setOutSourceSampled(Boolean.valueOf(request.getParameter("outSourceSampled")));
								}
								if(request.getParameter("sampleCollection")!=null && !request.getParameter("sampleCollection").equals("")){
									test.setSampleCollectionRequried(Boolean.valueOf(request.getParameter("sampleCollection")));
								}
								if(request.getParameter("sensitiveResult")!=null && !request.getParameter("sensitiveResult").equals("")){
									test.setSensitiveResult(Boolean.valueOf(request.getParameter("sensitiveResult")));
								}
								util.save(test); // saving Test Data
								
							} else if(request.getParameter("test").equals("Test Group")) {
								
								
								// Test Group
								MasterTestgroupTbl testGroup	= 	new MasterTestgroupTbl();
								testGroup.setMsMatServiceHeaderSpTbl(bean);
								testGroup.setTestGroupDesc(bean.getMaterialDesc());
								// Lab Name
								MsLaboratorySpTbl lab				= 	new MsLaboratorySpTbl();
								if(request.getParameter("labName") != null && !request.getParameter("labName").equals("")) {
									lab.setLaboratorySpId(Long.parseLong(request.getParameter("labName")));
									testGroup.setMsLaboratorySpTbl(lab);
								}
								// Sample Type
								MasterSampleTypeTbl sample		= 	new MasterSampleTypeTbl();
								if(request.getParameter("sampleType") != null && !request.getParameter("sampleType").equals("")) {
									sample.setSampleTypeId(Integer.parseInt(request.getParameter("sampleType")));
									testGroup.setMasterSampleTypeTbl(sample);
								}
								// Container Type
								MasterContainerTypeTbl container= 	new MasterContainerTypeTbl();
								if(request.getParameter("containerType") != null && !request.getParameter("containerType").equals("")) {
									container.setContainerTypeId(Integer.parseInt(request.getParameter("containerType")));
									testGroup.setMasterContainerTypeTbl(container);
								}
								if(request.getParameter("volumeRequired") != null && !request.getParameter("volumeRequired").equals("")) {
									testGroup.setVolumeRequired(Integer.parseInt(request.getParameter("volumeRequired")));
								}
								// Test Method
								MasterMethodologySpTbl testMethod	= 	null;
								if(request.getParameter("testMethod") != null && !request.getParameter("testMethod").equals("")) {
									testMethod	= 	new MasterMethodologySpTbl();
									testMethod.setMethodologySpId(Integer.parseInt(request.getParameter("testMethod")));
								}
								testGroup.setMasterMethodologySpTbl(testMethod);
								if(request.getParameter("expectedTime") != null && !request.getParameter("expectedTime").equals("")) {
									testGroup.setExceptedTimeDays(Integer.parseInt(request.getParameter("expectedTime")));
								}
								if(request.getParameter("outSourceSampled")!=null && !request.getParameter("outSourceSampled").equals("")){
									testGroup.setOutSourceSampled(Boolean.valueOf(request.getParameter("outSourceSampled")));
								}
								if(request.getParameter("sampleCollection")!=null && !request.getParameter("sampleCollection").equals("")){
									testGroup.setSampleCollectionRequired(Boolean.valueOf(request.getParameter("sampleCollection")));
								}
								if(request.getParameter("sensitiveResult")!=null && !request.getParameter("sensitiveResult").equals("")){
									testGroup.setSensitiveResult(Boolean.valueOf(request.getParameter("sensitiveResult")));
								}
								
								testGroup.setMasterLocationTbl(bean.getMasterLocationTbl());
								dao.save(testGroup);							
							}else{
								
							}
						}
					}else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 38 || bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 20 ) { // Radiology
						dao.deleteValues("MasterMaterialServiceRadiologyTbl",bean.getMaterialServiceSpId());
						// 	Radiology DATA
						
						ArrayList fsizeList	=	new ArrayList();
						ArrayList filmsList =	new ArrayList(); 
						ArrayList filmsType =	new ArrayList();
						MasterMaterialServiceRadiologyTbl radVO = 	new MasterMaterialServiceRadiologyTbl();
						fsizeList			=	(ArrayList)userSession.getAttribute("filmsizelist");
						filmsList			=	(ArrayList)userSession.getAttribute("filmsList");
						filmsType			=	(ArrayList)userSession.getAttribute("filmstypes");
						if(fsizeList != null&&fsizeList.size()!=0) {
							for(int i=0; i<fsizeList.size(); i++) {
								MasterFilmSizeTbl filmSize = 	new MasterFilmSizeTbl();
								filmSize.setFilmSizeId(Integer.parseInt(fsizeList.get(i).toString()));
								radVO.setMasterFilmSizeTbl(filmSize);
								radVO.setNoOfFilms(Integer.parseInt(filmsList.get(i).toString()));
								MasterFilmTypeTbl filmType =	new MasterFilmTypeTbl();
								filmType.setFilmTypeId(Integer.parseInt(filmsType.get(i).toString()));
								radVO.setMasterFilmTypeTbl(filmType);
								radVO.setMsMatServiceHeaderSpTbl(bean);
								if(request.getParameter("radioInstructions") != null && !request.getParameter("radioInstructions").equals("")) {
									radVO.setInstructions(request.getParameter("radioInstructions"));
								}
								MasterRadiologyTestTypeTbl testType = new MasterRadiologyTestTypeTbl();
								if(request.getParameter("radiologyTestType") != null && !request.getParameter("radiologyTestType").equals("")) {
									testType.setTestTypeId(Integer.parseInt(request.getParameter("radiologyTestType")));
									radVO.setMasterRadiologyTestTypeTbl(testType);
								}
								radVO.setMasterLocationTbl(bean.getMasterLocationTbl());
								util.save(radVO); // Updating Radiology Data
								
								
							}
						}else{
							radVO.setMsMatServiceHeaderSpTbl(bean);
							if(request.getParameter("radioInstructions") != null && !request.getParameter("radioInstructions").equals("")) {
								radVO.setInstructions(request.getParameter("radioInstructions"));
							}
							MasterRadiologyTestTypeTbl testType = new MasterRadiologyTestTypeTbl();
							if(request.getParameter("radiologyTestType") != null && !request.getParameter("radiologyTestType").equals("")) {
								testType.setTestTypeId(Integer.parseInt(request.getParameter("radiologyTestType")));
								radVO.setMasterRadiologyTestTypeTbl(testType);
							}
							radVO.setMasterLocationTbl(bean.getMasterLocationTbl());
							util.save(radVO); // Updating Radiology Data
							
							
						}
					}
					//Saving Cardiology
					
					else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 20 ) { // Cardiology
						dao.deleteValues("MasterMaterialServiceCardiologyTbl",bean.getMaterialServiceSpId());
						// 	Radiology DATA
						ArrayList fsizeList	=	new ArrayList();
						ArrayList filmsList =	new ArrayList(); 
						ArrayList filmsType =	new ArrayList();
						MasterMaterialServiceCardiologyTbl radVO = 	new MasterMaterialServiceCardiologyTbl();
						fsizeList			=	(ArrayList)userSession.getAttribute("filmsizelist");
						filmsList			=	(ArrayList)userSession.getAttribute("filmsList");
						filmsType			=	(ArrayList)userSession.getAttribute("filmstypes");
						if(fsizeList != null&&fsizeList.size()!=0) {
							for(int i=0; i<fsizeList.size(); i++) {
								MasterFilmSizeTbl filmSize = 	new MasterFilmSizeTbl();
								filmSize.setFilmSizeId(Integer.parseInt(fsizeList.get(i).toString()));
								radVO.setMasterFilmSizeTbl(filmSize);
								radVO.setNoOfFilms(Integer.parseInt(filmsList.get(i).toString()));
								MasterFilmTypeTbl filmType =	new MasterFilmTypeTbl();
								filmType.setFilmTypeId(Integer.parseInt(filmsType.get(i).toString()));
								radVO.setMasterFilmTypeTbl(filmType);
								radVO.setMsMatServiceHeaderSpTbl(bean);
								if(request.getParameter("radioInstructions") != null && !request.getParameter("radioInstructions").equals("")) {
									radVO.setInstructions(request.getParameter("radioInstructions"));
								}
								MasterCardiologyTestTypeTbl testType = new MasterCardiologyTestTypeTbl();
								if(request.getParameter("radiologyTestType") != null && !request.getParameter("radiologyTestType").equals("")) {
									testType.setTestTypeId(Integer.parseInt(request.getParameter("radiologyTestType")));
									radVO.setMasterRadiologyTestTypeTbl(testType);
								}
								radVO.setMasterLocationTbl(bean.getMasterLocationTbl());
								util.save(radVO); // Updating Cardiology Data
								
							}
						}else{
							radVO.setMsMatServiceHeaderSpTbl(bean);
							if(request.getParameter("radioInstructions") != null && !request.getParameter("radioInstructions").equals("")) {
								radVO.setInstructions(request.getParameter("radioInstructions"));
							}
							MasterCardiologyTestTypeTbl testType = new MasterCardiologyTestTypeTbl();
							if(request.getParameter("radiologyTestType") != null && !request.getParameter("radiologyTestType").equals("")) {
								testType.setTestTypeId(Integer.parseInt(request.getParameter("radiologyTestType")));
								radVO.setMasterRadiologyTestTypeTbl(testType);
							}
							radVO.setMasterLocationTbl(bean.getMasterLocationTbl());
							util.save(radVO); // Updating Radiology Data
							
							
						}
					}
					//End of Cardiology
					
					else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 166) { // Pharmacy
						if(request.getParameterValues("route") != null) {
							
							MatRouteAssgnTbl routeAssign = new MatRouteAssgnTbl();
							routeAssign.setMsMatServiceHeaderSpTbl(bean);
							MasterRouteTbl route = null;
							String values[] = request.getParameterValues("route");
							if(values.length > 0 ) {
							   	for(int i=0;i<values.length;i++) {
							   		route = new MasterRouteTbl(); 
							   		route.setRouteCode(values[i]);
							   		routeAssign.setMasterRouteTbl(route);
									util.save(routeAssign);
								}
							}	
						}
					}
						
				}
			}else{
				if(request.getAttribute("status")==null && request.getAttribute("status").equals("") ){
					request.setAttribute("status","Material already exists with this record");
				}
				
			}
			
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}
	
	public ActionForward searchMaterialMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<Object[]> list			=	new ArrayList<Object[]>();
		list			= dao.stockLevelDiscardReportsearch();
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		try {
			JsonObject jsonResponse 							= 	new JsonObject();			
			for(Object[] l : list) {
				JsonArray row 									= 	new JsonArray();
				if(l[0]!=null){
					row.add(new JsonPrimitive(l[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[1]!=null){
					row.add(new JsonPrimitive(l[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[2]!=null){
					row.add(new JsonPrimitive(l[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[3]!=null){
					row.add(new JsonPrimitive(l[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l[4]!=null){
					row.add(new JsonPrimitive(l[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l[5]!=null && !l[5].equals("") && l[5].toString().equals("1")){
					row.add(new JsonPrimitive("InActive"));
				}else if(l[5]!=null && !l[5].equals("") && l[5].toString().equals("0")){
					row.add(new JsonPrimitive("Active"));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 									= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchMaterialMasterSFS(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<Object[]> list			=	null;
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		String sfsType="";
		if(request.getParameter("sfsType")!=null && !request.getParameter("sfsType").equals("")){
			sfsType=request.getParameter("sfsType");
		}
		String genericId="";
		
		if(request.getParameter("generic")!=null && !request.getParameter("generic").equals("")){
			genericId=request.getParameter("generic");
		}
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchSFS(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,sfsType, genericId);
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 							= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			if(list!=null && list.size()>0){
				for(Object[] l : list) {
					JsonArray row 									= 	new JsonArray();
					if(l[0]!=null){ //mat id
						row.add(new JsonPrimitive(l[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l[1]!=null){ //mat name
						row.add(new JsonPrimitive(l[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Divya		
					if(l[11]!=null){//hsncode-2		
						row.add(new JsonPrimitive(l[11].toString()));		
					}else{		
						row.add(new JsonPrimitive(""));		
					}
					if(l[2]!=null){//type
						row.add(new JsonPrimitive(l[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l[3]!=null){//Service entity
						row.add(new JsonPrimitive(l[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l[4]!=null){//loc
						row.add(new JsonPrimitive(l[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l[5]!=null){//Grp
						row.add(new JsonPrimitive(l[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l[6]!=null){//Dept
						row.add(new JsonPrimitive(l[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l[7]!=null){//cost center
						row.add(new JsonPrimitive(l[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l[8]!=null){//profit center
						row.add(new JsonPrimitive(l[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l[9]!=null){//cost amount
						row.add(new JsonPrimitive(l[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(l[10]!=null){//Quantity
						row.add(new JsonPrimitive(l[10].toString()));
					}else{
						row.add(new JsonPrimitive("0"));
					}
					//Divya		
							
					HsnGstMappingTbl hsnGst=null;		
					if(l[12]!=null){//hsnGrpId		
						row.add(new JsonPrimitive(l[12].toString()));		
						int hsnGpId= Integer.parseInt(l[12].toString());		
						hsnGst= (HsnGstMappingTbl)util.getObject("HsnGstMappingTbl", "masterHsnGroupTbl.hsnGrpId", "", hsnGpId, 0l);		
					}else{		
						row.add(new JsonPrimitive(""));		
					}		
					if(hsnGst!=null && hsnGst.getMasterSgstTaxTbl()!=null){//Sgst-13		
						row.add(new JsonPrimitive(hsnGst.getMasterSgstTaxTbl().getGstTaxId().toString()));		
					}else{		
						row.add(new JsonPrimitive(""));		
					}		
					if(hsnGst!=null && hsnGst.getMasterCgstTaxTbl()!=null){//Cgst-14		
						row.add(new JsonPrimitive(hsnGst.getMasterCgstTaxTbl().getGstTaxId().toString()));		
					}else{		
						row.add(new JsonPrimitive(""));		
					}		
					if(hsnGst!=null && hsnGst.getMasterIgstTaxTbl()!=null){//Igst-15		
						row.add(new JsonPrimitive(hsnGst.getMasterIgstTaxTbl().getGstTaxId().toString()));		
					}else{		
						row.add(new JsonPrimitive(""));		
					}
					
					data.add(row);
				}
				list.clear();
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * To Display Material Master Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward displayMaterialMaster(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String materialId = "";
		if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
			materialId = request.getParameter("materialId");
			
			MsMatServiceHeaderSpTbl msMaterialBean= (MsMatServiceHeaderSpTbl)util.getObjectWithTwoConditions("MsMatServiceHeaderSpTbl", "materialServiceSpId", materialId, "", "");
			if(msMaterialBean!=null){
				long groupId = msMaterialBean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId();
				String listOfSubStores = dao.displaySubStoreDetails(materialId);
				request.setAttribute("listOfSubStores", listOfSubStores);   // Store Details
				ArrayList<MasterMaterialStoreTbl> storeList = dao.displayStoreDetails(materialId);
				request.setAttribute("storeList", storeList); 
				ConversionFactorTbl conversionBean = (ConversionFactorTbl)util.getObjectWithTwoConditions("ConversionFactorTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", materialId, "", "");
				request.setAttribute("conversionBean", conversionBean);
				if(groupId == 29 || groupId==19 || groupId==20){
					//Lab Process
					MasterTestgroupTbl testGrpBean = (MasterTestgroupTbl)util.getObjectWithTwoConditions("MasterTestgroupTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", materialId, "", "");
					if(testGrpBean!=null){
						
						request.setAttribute("testGrpBean", testGrpBean);
					}else{
						MasterTestTbl testBean = (MasterTestTbl)util.getObjectWithTwoConditions("MasterTestTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", materialId, "", "");
						if(testBean!=null){
							
							request.setAttribute("testBean", testBean);
						}
					}
					if(groupId == 20) {
						ArrayList<MasterMaterialServiceRadiologyTbl> radiologyList 	=	dao.displayRadiologyDetails(materialId);
						Iterator<MasterMaterialServiceRadiologyTbl> radItr			=	radiologyList.iterator();
						while(radItr.hasNext()) {
							MasterMaterialServiceRadiologyTbl radTbl				=	(MasterMaterialServiceRadiologyTbl) radItr.next();
							request.setAttribute("radBean", radTbl); 				// Cardiology Details
						}
					}
					
				}else if(groupId==38){//Radiology
					ArrayList<MasterMaterialServiceRadiologyTbl> radiologyList 	=	dao.displayRadiologyDetails(materialId);
					Iterator<MasterMaterialServiceRadiologyTbl> radItr			=	radiologyList.iterator();
					while(radItr.hasNext()) {
						MasterMaterialServiceRadiologyTbl radTbl				=	(MasterMaterialServiceRadiologyTbl) radItr.next();
						request.setAttribute("radBean", radTbl); 				// Radiology Details
					} 
					String filmTypeList											=	dao.displayFilmTypes(materialId);
					request.setAttribute("filmTypeList", filmTypeList);
				}else if(groupId==166){
					
					String listOfRoutes = dao.displayRoutesDetails(materialId);
					request.setAttribute("listOfRoutes", listOfRoutes); 
				}
			}
			request.setAttribute("formBean", msMaterialBean);
			request.setAttribute("buttonText","update");
		}
		
		return mapping.findForward("display");
	}
	
	/**
	 * To create Material Master
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward updateMaterialMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			HttpSession userSession				=	request.getSession(false);
			MsMatServiceHeaderSpTbl bean	=  	(MsMatServiceHeaderSpTbl) form;
			String materialId = "";
			if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
				materialId = request.getParameter("materialId");
				bean.setMaterialServiceSpId(materialId);
			}
			if(request.getParameter("materialDesc")!=null && !request.getParameter("materialDesc").equals("")){
				bean.setMaterialDesc(request.getParameter("materialDesc").toUpperCase());
			}
			MsMaterialTypeSpTbl mmt	=	null;
			if(request.getParameter("materialType") != null && !request.getParameter("materialType").equals("")) {
				mmt	=	new MsMaterialTypeSpTbl();
				mmt.setMaterialTypeSpId(Integer.parseInt(request.getParameter("materialType")));
			}
			bean.setMsMaterialTypeSpTbl(mmt);
			MasterServiceEntityTbl mse			=	null;
			if(request.getParameter("serviceEntity") != null && !request.getParameter("serviceEntity").equals("")) {
				mse = new MasterServiceEntityTbl();
				mse.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
				//bean.setms
			}
			bean.setMasterServiceEntityTbl(mse);
			MasterLocationTbl mlt				=	null;
			if(request.getParameter("locationId") != null && !request.getParameter("locationId").equals("")) {
				mlt = new MasterLocationTbl();
				mlt.setLocationId(Integer.parseInt(request.getParameter("locationId")));
			}
			bean.setMasterLocationTbl(mlt);
			MasterMaterialGroupSpTbl mgt	=	null;
			if(request.getParameter("materialGroup") != null && !request.getParameter("materialGroup").equals("")) {
				mgt = new MasterMaterialGroupSpTbl();
				mgt.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroup")));
			}
			bean.setMasterMaterialGroupSpTbl(mgt);
			MasterDepartmentTbl	mdt				=	null;
			if(request.getParameter("deptId") != null && !request.getParameter("deptId").equals("")) {
				mdt = new MasterDepartmentTbl();
				mdt.setDeptId(Integer.parseInt(request.getParameter("deptId")));
			}
			 bean.setMasterDepartmentTbl(mdt);
			MasterStoreTbl storeTbl				=	null;
			if(request.getParameter("centralStoreId") != null && !request.getParameter("centralStoreId").equals("")) {
				storeTbl = new MasterStoreTbl();
				storeTbl.setStoreId(Integer.parseInt(request.getParameter("centralStoreId")));
			}
			bean.setMasterStoreTbl(storeTbl);
			//for HSN Group				
			MasterHsnGroupTbl mhg				=	null;		
			if(request.getParameter("hsnGrpId") != null && !request.getParameter("hsnGrpId").equals("")) {		
				mhg	=	new MasterHsnGroupTbl();		
				mhg.setHsnGrpId(Integer.parseInt(request.getParameter("hsnGrpId")));		
			}		
			bean.setMasterHsnGroupTbl(mhg);		
			if(request.getParameter("hsnCode") != null && !request.getParameter("hsnCode").equals("")) {		
				bean.setHsnCode(request.getParameter("hsnCode"));			
			}
			if(request.getParameter("matStatus") != null && request.getParameter("matStatus").equalsIgnoreCase("Active")) {
				bean.setDeleteFlag("0");
			}else{
				bean.setDeleteFlag("1");
			}
			if(request.getParameter("isStockable") != null && !request.getParameter("isStockable").equals("")) {
				bean.setIsStockable(request.getParameter("isStockable"));
			}
			//Base unit
			MasterBaseUnitTbl	mbu				=	null;
			int baseId 		= 	0;
			if(request.getParameter("baseUnit") != null && !request.getParameter("baseUnit").equals("")) {
				mbu = new MasterBaseUnitTbl();
				baseId = Integer.parseInt(request.getParameter("baseUnit"));
				mbu.setBaseUnitId(baseId);
			}
			bean.setMasterBaseUnitTbl(mbu);
			// order unit
			MasterOrderUnitTbl	mou				=	null;
			int orderId		=	0;
			if(request.getParameter("orderUnit") != null && !request.getParameter("orderUnit").equals("")) {
				mou = new MasterOrderUnitTbl();
				orderId = Integer.parseInt(request.getParameter("orderUnit"));
				mou.setOrderUnitId(orderId);
			}
			bean.setMasterOrderUnitTbl(mou);
			//Buying group / Purchasing group MasterBuyingGroupTbl
			MasterBuyingGroupTbl	mbg			=	null;
			if(request.getParameter("buyingGroup") != null && !request.getParameter("buyingGroup") .equals("")) {
				mbg = new MasterBuyingGroupTbl();
				mbg.setBuyingGroupId(Integer.parseInt(request.getParameter("buyingGroup")));
			}
			bean.setMasterBuyingGroupTbl(mbg);
			//Accounting Data
			MasterValuationClassTbl	mvt			=	null;
			if(request.getParameter("valuationClass") != null && !request.getParameter("valuationClass") .equals("")) {
				mvt = new MasterValuationClassTbl();
				mvt.setValuationClassId(Integer.parseInt(request.getParameter("valuationClass")));
			}
			bean.setMasterValuationClassTbl(mvt);
			MasterProfitCenterTbl mpt			=	null;
			if(request.getParameter("profitCenter") != null && !request.getParameter("profitCenter").equals("")) {
				mpt = new MasterProfitCenterTbl();
				mpt.setProfitCenterId(Integer.parseInt(request.getParameter("profitCenter")));
			}
			bean.setMasterProfitCenterTbl(mpt);
			//Cost Center
			MasterCostCenterTbl mct = null;
			if(request.getParameter("costCenterId") != null && !request.getParameter("costCenterId").equals("")) {
				mct = new MasterCostCenterTbl();
				mct.setCostCenterId(Integer.parseInt(request.getParameter("costCenterId")));
			}
			bean.setMasterCostCenterTbl(mct);
			
			if(request.getParameter("priceControl")!=null && !request.getParameter("priceControl").equals("")){
				bean.setPriceControl(request.getParameter("priceControl"));
			}
			if(request.getParameter("interpretation")!=null && !request.getParameter("interpretation").equals("")){
				bean.setInterpretation(request.getParameter("interpretation"));
			}
			if(request.getParameter("standardPrice") != null && !request.getParameter("standardPrice").equals("")) {
				bean.setStandaredPrice(Double.parseDouble(request.getParameter("standardPrice")));
			} else {
				bean.setStandaredPrice(0.00);
			}
			if(request.getParameter("movingPrice") != null && !request.getParameter("movingPrice").equals("")) {
				bean.setMovingPrice(Double.parseDouble(request.getParameter("movingPrice")));
			} else {
				bean.setMovingPrice(0.00);
			}
			MasterBillHeadsTbl billHead		=	null;
			if(request.getParameter("billHead") != null && !request.getParameter("billHead").equals("")) {
				billHead = new MasterBillHeadsTbl();
				billHead.setBillHeadsId(Long.parseLong(request.getParameter("billHead")));
			}
			bean.setMasterBillHeadsTbl(billHead);
			if(request.getParameter("grade")!=null && !request.getParameter("grade").equals("")){
				bean.setGrade(request.getParameter("grade"));
			}
			if(request.getParameter("mtposMaraAll")!=null && !request.getParameter("mtposMaraAll").equals("")){
				bean.setMtposMara(request.getParameter("mtposMaraAll"));
			}
			MsMaterialPackGroupSpTbl packgp		=	null;
			if(request.getParameter("packGrpCode") != null && !request.getParameter("packGrpCode").equals("")) {
				packgp = new MsMaterialPackGroupSpTbl();
				packgp.setMaterialPackGroupSpCode(request.getParameter("packGrpCode"));
			}
			bean.setMsMaterialPackGroupSpTbl(packgp);
			
			if(request.getParameter("highlyRiskyDrugs")!=null && !request.getParameter("highlyRiskyDrugs").equals("")
					&& request.getParameter("highlyRiskyDrugs").equals("on")){
				bean.setHighlyRiskyDrugs("X");
			}else {
				bean.setHighlyRiskyDrugs(null);	
			}
			if(request.getParameter("laslDrug")!=null && !request.getParameter("laslDrug").equals("")
					&& request.getParameter("laslDrug").equals("on")){
				bean.setLaslDrug("X");
			}else {
				bean.setLaslDrug(null);	
			}
	
			if(request.getParameter("restrictedAntibiotics")!=null && !request.getParameter("restrictedAntibiotics").equals("")
					&& request.getParameter("restrictedAntibiotics").equals("on")){
				bean.setRestrictedAntibiotics("X");
			}else {
				bean.setRestrictedAntibiotics(null);	
			}
			if(request.getParameter("chemo")!=null && !request.getParameter("chemo").equals("")){
			bean.setChemo("1");
			}else{
				bean.setChemo("0");
			}
		
			if(request.getParameter("formulary")!=null && !request.getParameter("formulary").equals("")){
				bean.setFormulary("1");
			}else{
				bean.setFormulary("0");
			}
			if(request.getParameter("scheduleH1")!=null && !request.getParameter("scheduleH1").equals("")){
			bean.setScheduleH1("1");
			}else{
				bean.setScheduleH1("0");
			}		
			if(request.getParameter("itemstrength")!=null && !request.getParameter("itemstrength").equals("")){
			bean.setItemstrength("1");
			}else{
				bean.setItemstrength("0");
			}		
			if(request.getParameter("narcoticsDrugs")!=null && !request.getParameter("narcoticsDrugs").equals("")){
				bean.setNarcoticsDrugs(request.getParameter("narcoticsDrugs"));
			}
			MsFormOfDosageSpTbl formOfDosage = null;
			if(request.getParameter("formOfDosage")!=null && !request.getParameter("formOfDosage").equals("")){
				formOfDosage = new MsFormOfDosageSpTbl();
				formOfDosage.setFormOfDosageSpId(request.getParameter("formOfDosage"));
			}else{		
					formOfDosage = new MsFormOfDosageSpTbl();		
					formOfDosage.setFormOfDosageSpId("NA");		
			}
			bean.setMsFormOfDosageSpTbl(formOfDosage);
			//For Drug Category
			MasterDrugCategoryTbl drugCategory = null;
			if(request.getParameter("drugCategory")!=null && !request.getParameter("drugCategory").equals("")){
				drugCategory = new MasterDrugCategoryTbl();
				drugCategory.setDrugCategoryId(Integer.parseInt(request.getParameter("drugCategory")));
			}
			bean.setMasterDrugCategoryTbl(drugCategory);
			MasterModalityTbl modality = null;
			if(request.getParameter("modalityTestType")!=null && !request.getParameter("modalityTestType").equals("")){
				modality = new MasterModalityTbl();
				modality.setModalityId(Integer.parseInt(request.getParameter("modalityTestType")));
			}
			bean.setMasterModalityTbl(modality);	
			MasterAeTitleTbl ae = null;
			if(request.getParameter("aeTestType")!=null && !request.getParameter("aeTestType").equals("")){
				ae = new MasterAeTitleTbl();	
				ae.setAeId(Integer.parseInt(request.getParameter("aeTestType")));
			}
			bean.setMasterAeTitleTbl(ae);
			//For physical Location by varshini
			
			MasterManufactureTbl manfacture = null;
			if(request.getParameter("manufacture")!=null && !request.getParameter("manufacture").equals("")){
				manfacture = new MasterManufactureTbl();
				manfacture.setManufactureId(Integer.parseInt(request.getParameter("manufacture")));
			}
			bean.setMasterManufactureTbl(manfacture);
			if(request.getParameter("batchMgmt")!=null && !request.getParameter("batchMgmt").equals("")){
				bean.setIsBatchMgmt((byte)1);
			}else{
				bean.setIsBatchMgmt((byte)0);
			}
			//molecule is nothing but Generic Name
			MasterMoleculeTbl molecule = null;
			if(request.getParameter("molecule")!=null && !request.getParameter("molecule").equals("")){
				molecule = new MasterMoleculeTbl();
				molecule.setMoleculeId(Integer.parseInt(request.getParameter("molecule")));
			}
			bean.setMasterMoleculeTbl(molecule);
			if(request.getParameter("moleculeDesc")!=null && !request.getParameter("moleculeDesc").equals("")){
				bean.setBasicMaterialDesc(request.getParameter("moleculeDesc"));
			}
			//for bar code
			if(request.getParameter("machineID")!=null && !request.getParameter("machineID").equals("")){
				bean.setMachineID(request.getParameter("machineID"));
			}else{
				bean.setMachineID(null);
			}
			if(request.getParameter("machineServiceCode")!=null && !request.getParameter("machineServiceCode").equals("")){
				bean.setMachineServiceCode(request.getParameter("machineServiceCode"));
			}else{
				bean.setMachineServiceCode("");
			}
			if(request.getParameter("machineServiceName")!=null && !request.getParameter("machineServiceName").equals("")){
				bean.setMachineServiceName(request.getParameter("machineServiceName"));
			}else{
				bean.setMachineServiceName("");
			}
			//added by sagar
			if(request.getParameter("Openmm") != null && request.getParameter("Openmm").equalsIgnoreCase("Yes")) {
				bean.setIsOpenMateral("1");
			}else{
				bean.setIsOpenMateral("0");
			}
			if(bean.getMasterMaterialGroupSpTbl()!=null && bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null 
					&& bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 29) {
				if(request.getParameter("laboratoryMaterialId")!=null && !request.getParameter("laboratoryMaterialId").equals("")) {
					bean.setLaboratoryMaterialId(request.getParameter("laboratoryMaterialId").toUpperCase());}
				else {
					bean.setLaboratoryMaterialId("");}
			}else {
				bean.setLaboratoryMaterialId("");}
			HttpSession session				=	request.getSession(false);
			UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy					=	util.getDoctorFullName(user.getEmpDetailsTbl());
			bean.setGeneratedBy(genBy);
			
			boolean saveflag	=	false;
			boolean checkFlag = dao.checkAvailableMaterialForUpdate(bean);
			if(checkFlag) {
				synchronized (this) { 
					int year = Calendar.getInstance().get(Calendar.YEAR);
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					bean.setGeneratedDate(resultdate);
					bean.setGeneratedBy(genBy);
					bean.setGeneratedTime(resultdate);
					saveflag	=	util.update(bean);
				}//syncronize.....
				if(saveflag){
					//Adding multiple stores into MasterMaterialStoreTbl with this material id,Location and Stores
					dao.deleteValues("MasterMaterialStoreTbl",materialId);
					if(request.getParameterValues("subStores") != null) {
						MasterMaterialStoreTbl materialStore = new MasterMaterialStoreTbl();
						materialStore.setMsMatServiceHeaderSpTbl(bean);
						materialStore.setMasterLocationTbl(bean.getMasterLocationTbl());
						MasterStoreTbl store = null;
						String storevalues[] = request.getParameterValues("subStores");
						if(storevalues.length > 0 ) {
						   	for(int i=0;i<storevalues.length;i++) {
						   		store = new MasterStoreTbl(); 
						   		store.setStoreId(Integer.parseInt(storevalues[i]));
						   		materialStore.setMasterStoreTbl(store);//Sub Store
								util.save(materialStore);
							}
						}
					}
					//Saving another entry in MasterMaterialStoreTbl For central store
					MasterMaterialStoreTbl materialStore = new MasterMaterialStoreTbl();
					materialStore.setMsMatServiceHeaderSpTbl(bean);
					materialStore.setMasterLocationTbl(bean.getMasterLocationTbl());
					materialStore.setMasterStoreTbl(bean.getMasterStoreTbl());//Central Store
					util.save(materialStore);
					// update Conversion Factor values
					if(request.getParameter("baseUnitQty") != null && !request.getParameter("baseUnitQty").equals("") && request.getParameter("orderUnitQty") != null && !request.getParameter("orderUnitQty").equals("")) {
						if(orderId > 0 && baseId > 0 && baseId != orderId) {
							
							dao.deleteValues("ConversionFactorTbl",materialId);
							ConversionFactorTbl conVO 	= 	new ConversionFactorTbl();
							conVO.setMsMatServiceHeaderSpTbl(bean);
							conVO.setMasterLocationTbl(bean.getMasterLocationTbl());
							conVO.setMasterBaseUnitTbl(bean.getMasterBaseUnitTbl());
							conVO.setMasterOrderUnitTbl(bean.getMasterOrderUnitTbl());
							conVO.setBaseUnitQuantity(request.getParameter("baseUnitQty"));
							conVO.setOrderUnitQuantity(request.getParameter("orderUnitQty"));
							util.save(conVO); // saving conversion Factor
						}
					}
					if( bean.getMasterMaterialGroupSpTbl()!=null){
						if( bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 29  || bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 19) { // Laboratory ,Cardiology(20) 
							
							if(request.getParameter("test") != null && !request.getParameter("test").equals("") ) {
								if(request.getParameter("test").equals("Test")) {
									
									MasterTestTbl test = (MasterTestTbl)util.getObjectWithTwoConditions("MasterTestTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", materialId, "", "");
									//convertion time issue purpose this condition added here
									if(test!=null){
										
									}else{
										test	=	new MasterTestTbl();
									}
									test.setMsMatServiceHeaderSpTbl(bean);
									test.setTestDesc(bean.getMaterialDesc());
									// Lab Name
									MsLaboratorySpTbl lab				= 	null;
									if(request.getParameter("labName") != null && !request.getParameter("labName").equals("")) {
										lab				= 	new MsLaboratorySpTbl();
										lab.setLaboratorySpId(Long.parseLong(request.getParameter("labName")));
									}
									test.setMsLaboratorySpTbl(lab);
									// Sample Type
									MasterSampleTypeTbl sample		= 	null;
									if(request.getParameter("sampleType") != null && !request.getParameter("sampleType").equals("")) {
										sample		= 	new MasterSampleTypeTbl();
										sample.setSampleTypeId(Integer.parseInt(request.getParameter("sampleType")));
									}
									test.setMasterSampleTypeTbl(sample);
									// Container Type
									MasterContainerTypeTbl container= 	null;
									if(request.getParameter("containerType") != null && !request.getParameter("containerType").equals("")) {
										container= 	new MasterContainerTypeTbl();
										container.setContainerTypeId(Integer.parseInt(request.getParameter("containerType")));
									}
									test.setMasterContainerTypeTbl(container);
									if(request.getParameter("volumeRequired") != null && !request.getParameter("volumeRequired").equals("")) {
										test.setVolumeRequired(request.getParameter("volumeRequired"));
									}
									// Test Method
									MasterMethodologySpTbl testMethod	= 	null;
									if(request.getParameter("testMethod") != null && !request.getParameter("testMethod").equals("")) {
										testMethod	= 	new MasterMethodologySpTbl();
										testMethod.setMethodologySpId(Integer.parseInt(request.getParameter("testMethod")));
									}
									test.setMasterMethodologySpTbl(testMethod);
									//BloodGroupId
									MasterBloodGroupTbl mbgt= 	null;
									
									if(request.getParameter("bloodGroup") != null && !request.getParameter("bloodGroup").equals("")) {
										mbgt= 	new MasterBloodGroupTbl();
										mbgt.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGroup")));
									}
									test.setMasterBloodGroupTbl(mbgt);
									if(request.getParameter("expectedTime") != null && !request.getParameter("expectedTime").equals("")) {
										test.setExpectedTimeDays(Integer.parseInt(request.getParameter("expectedTime")));
									}
									MasterUomSpTbl uom	= 	null;
									if(request.getParameter("uomId") != null && !request.getParameter("uomId").equals("")) {
										uom	= 	new MasterUomSpTbl();
										uom.setUomSpId(Integer.parseInt(request.getParameter("uomId")));
									}
									test.setMasterUomSpTbl(uom);
									test.setMasterLocationTbl(bean.getMasterLocationTbl());
									
									if(request.getParameter("outSourceSampled")!=null && !request.getParameter("outSourceSampled").equals("")){
										test.setOutSourceSampled(Boolean.valueOf(request.getParameter("outSourceSampled")));
									}
									if(request.getParameter("sampleCollection")!=null && !request.getParameter("sampleCollection").equals("")){
										test.setSampleCollectionRequried(Boolean.valueOf(request.getParameter("sampleCollection")));
									}
									if(request.getParameter("sensitiveResult")!=null && !request.getParameter("sensitiveResult").equals("")){
										test.setSensitiveResult(Boolean.valueOf(request.getParameter("sensitiveResult")));
									}
									boolean isTestSave				= 	util.update(test); // saving Test Data
									if(isTestSave){
										dao.deleteValues("MasterTestgroupTbl",materialId);
									}
									
								} else if(request.getParameter("test").equals("Test Group")) {
									// Test Group
									
									MasterTestgroupTbl testGroup = (MasterTestgroupTbl)util.getObjectWithTwoConditions("MasterTestgroupTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", materialId, "", "");
									//in Updation senario from test or panel to Group converted recored condition
									if(testGroup !=null){
								    
								    }else{
								    	testGroup = new MasterTestgroupTbl();
								    }
									testGroup.setMsMatServiceHeaderSpTbl(bean);
									testGroup.setTestGroupDesc(bean.getMaterialDesc());
									// Lab Name
									MsLaboratorySpTbl lab				= 	new MsLaboratorySpTbl();
									if(request.getParameter("labName") != null && !request.getParameter("labName").equals("")) {
										lab.setLaboratorySpId(Long.parseLong(request.getParameter("labName")));
										testGroup.setMsLaboratorySpTbl(lab);
									}
									// Sample Type
									MasterSampleTypeTbl sample		= 	new MasterSampleTypeTbl();
									if(request.getParameter("sampleType") != null && !request.getParameter("sampleType").equals("")) {
										sample.setSampleTypeId(Integer.parseInt(request.getParameter("sampleType")));
										testGroup.setMasterSampleTypeTbl(sample);
									}
									// Container Type
									MasterContainerTypeTbl container= 	new MasterContainerTypeTbl();
									if(request.getParameter("containerType") != null && !request.getParameter("containerType").equals("")) {
										container.setContainerTypeId(Integer.parseInt(request.getParameter("containerType")));
										testGroup.setMasterContainerTypeTbl(container);
									}
									if(request.getParameter("volumeRequired") != null && !request.getParameter("volumeRequired").equals("")) {
										testGroup.setVolumeRequired(Integer.parseInt(request.getParameter("volumeRequired")));
									}
									// Test Method
									
									MasterMethodologySpTbl testMethod	= 	null;
									if(request.getParameter("testMethod") != null && !request.getParameter("testMethod").equals("")) {
										testMethod	= 	new MasterMethodologySpTbl();
										testMethod.setMethodologySpId(Integer.parseInt(request.getParameter("testMethod")));
									}
									testGroup.setMasterMethodologySpTbl(testMethod);
									
									if(request.getParameter("expectedTime") != null && !request.getParameter("expectedTime").equals("")) {
										testGroup.setExceptedTimeDays(Integer.parseInt(request.getParameter("expectedTime")));
									}
									
									if(request.getParameter("outSourceSampled")!=null && !request.getParameter("outSourceSampled").equals("")){
										testGroup.setOutSourceSampled(Boolean.valueOf(request.getParameter("outSourceSampled")));
									}else{
										testGroup.setOutSourceSampled(false);
									}
									if(request.getParameter("sampleCollection")!=null && !request.getParameter("sampleCollection").equals("")){
										testGroup.setSampleCollectionRequired(Boolean.valueOf(request.getParameter("sampleCollection")));
									}else{
										testGroup.setSampleCollectionRequired(false);
									}
									if(request.getParameter("sensitiveResult")!=null && !request.getParameter("sensitiveResult").equals("")){
										testGroup.setSensitiveResult(Boolean.valueOf(request.getParameter("sensitiveResult")));
									}
									testGroup.setMasterLocationTbl(bean.getMasterLocationTbl());
									boolean testGroupSaveFlag = util.update(testGroup);	
									if(testGroupSaveFlag){
										dao.deleteGrpTestAssignValues("MasterTestgroupTestTbl",materialId);
										dao.deleteValues("MasterTestTbl",materialId);
									}
								}else{
									
									dao.deleteGrpTestAssignValues("MasterTestgroupTestTbl",materialId);
									 dao.deleteValues("MasterTestgroupTbl",materialId);
									dao.deleteValues("MasterTestTbl",materialId);
								}
								
							}
						}else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 38 || bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 20) { // Radiology
							// deleting tables for update
							dao.deleteValues("MasterMaterialServiceRadiologyTbl",bean.getMaterialServiceSpId());
							// 	Radiology DATA
							
							ArrayList fsizeList	=	new ArrayList();
							ArrayList filmsList =	new ArrayList(); 
							ArrayList filmsType =	new ArrayList();
							MasterMaterialServiceRadiologyTbl radVO = 	new MasterMaterialServiceRadiologyTbl();
							fsizeList			=	(ArrayList)userSession.getAttribute("filmsizelist");
							filmsList			=	(ArrayList)userSession.getAttribute("filmsList");
							filmsType			=	(ArrayList)userSession.getAttribute("filmstypes");
							if(fsizeList != null && fsizeList.size()!=0) {
								for(int i=0; i<fsizeList.size(); i++) {
									MasterFilmSizeTbl filmSize = 	new MasterFilmSizeTbl();
									filmSize.setFilmSizeId(Integer.parseInt(fsizeList.get(i).toString()));
									radVO.setMasterFilmSizeTbl(filmSize);
									radVO.setNoOfFilms(Integer.parseInt(filmsList.get(i).toString()));
									MasterFilmTypeTbl filmType =	new MasterFilmTypeTbl();
									filmType.setFilmTypeId(Integer.parseInt(filmsType.get(i).toString()));
									radVO.setMasterFilmTypeTbl(filmType);
									radVO.setMsMatServiceHeaderSpTbl(bean);
									if(request.getParameter("radioInstructions") != null && !request.getParameter("radioInstructions").equals("")) {
										radVO.setInstructions(request.getParameter("radioInstructions"));
									}
									MasterRadiologyTestTypeTbl testType = new MasterRadiologyTestTypeTbl();
									if(request.getParameter("radiologyTestType") != null && !request.getParameter("radiologyTestType").equals("")) {
										testType.setTestTypeId(Integer.parseInt(request.getParameter("radiologyTestType")));
										radVO.setMasterRadiologyTestTypeTbl(testType);
									}
									radVO.setMasterLocationTbl(bean.getMasterLocationTbl());
									util.save(radVO); // Updating Radiology Data
									
									
								}
							}else{
								radVO.setMsMatServiceHeaderSpTbl(bean);
								if(request.getParameter("radioInstructions") != null && !request.getParameter("radioInstructions").equals("")) {
									radVO.setInstructions(request.getParameter("radioInstructions"));
								}
								MasterRadiologyTestTypeTbl testType = new MasterRadiologyTestTypeTbl();
								if(request.getParameter("radiologyTestType") != null && !request.getParameter("radiologyTestType").equals("")) {
									testType.setTestTypeId(Integer.parseInt(request.getParameter("radiologyTestType")));
									radVO.setMasterRadiologyTestTypeTbl(testType);
								}
								radVO.setMasterLocationTbl(bean.getMasterLocationTbl());
								util.save(radVO); // Updating Radiology Data
								
								
							}
						}else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 166) { // Pharmacy
							if(request.getParameterValues("route") != null) {
								
								dao.deleteValues("MatRouteAssgnTbl",bean.getMaterialServiceSpId());
								MatRouteAssgnTbl routeAssign = new MatRouteAssgnTbl();
								routeAssign.setMsMatServiceHeaderSpTbl(bean);
								MasterRouteTbl route = null;
								String values[] = request.getParameterValues("route");
								if(values.length > 0 ) {
								   	for(int i=0;i<values.length;i++) {
								   		route = new MasterRouteTbl(); 
								   		route.setRouteCode(values[i]);
								   		routeAssign.setMasterRouteTbl(route);
										util.save(routeAssign);
									}
								}	
							}
						}
							
					}
					request.setAttribute("status","Material Updated Successfully..");
				}else{
					request.setAttribute("status","Failed to Update Material");
				}
			}else{
				request.setAttribute("status","Material Description Already Exist");
			}
			
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}
	// added by anilkumar for the alleri
	
	public ActionForward searchMaterialSfsDrugs(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
			Collection<MasterMoleculeTbl> list			=	new ArrayList<MasterMoleculeTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		String sfsType="";
		String storeId="";
		String locId="";
		UserProfilesTbl user=null;
		HttpSession userSession	=	request.getSession(false);
		user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		if(user!=null && user.getMasterStoreTbl()!=null){
			storeId=user.getMasterStoreTbl().getStoreId().toString();
		}else{
			if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationCode()!=null 
				&& user.getMasterLocationTbl().getLocationCode().equalsIgnoreCase("TROM")){
				storeId="1048";
			}else{
				storeId="1047";
			}
		}
		locId=user.getMasterLocationTbl().getLocationId().toString();
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		if(request.getParameter("sfsType")!=null && !request.getParameter("sfsType").equals("")){
			sfsType=request.getParameter("sfsType");
		}
		String genericId="";
		if(request.getParameter("generic")!=null && !request.getParameter("generic").equals("")){
			genericId=request.getParameter("generic");
		}
		EntityWithPageCount ep	=	dao.searchMaterialSfsDrugs(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,sfsType,storeId,locId,genericId);
		list					=	ep.getObjects();
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 							= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			Integer i=1;
			if(list!=null && list.size()>0){{
                for (MasterMoleculeTbl l : list) {
                    JsonArray row = new JsonArray();
                    //row.add((JsonElement)new JsonPrimitive(i.toString()));
                    if (l.getMoleculeId() != null) {
                        row.add((JsonElement)new JsonPrimitive(l.getMoleculeId()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    if (l.getMoleculeDesc()!= null) {
                        row.add((JsonElement)new JsonPrimitive(l.getMoleculeDesc()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                   /* if (l[11] != null) {
                        row.add((JsonElement)new JsonPrimitive(l[11].toString()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    if (l[2] != null) {
                        row.add((JsonElement)new JsonPrimitive(l[2].toString()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    if (l[3] != null) {
                        row.add((JsonElement)new JsonPrimitive(l[3].toString()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    if (l[4] != null) {
                        row.add((JsonElement)new JsonPrimitive(l[4].toString()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    if (l[5] != null) {
                        row.add((JsonElement)new JsonPrimitive(l[5].toString()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    if (l[6] != null) {
                        row.add((JsonElement)new JsonPrimitive(l[6].toString()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    if (l[7] != null) {
                        row.add((JsonElement)new JsonPrimitive(l[7].toString()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    if (l[8] != null) {
                        row.add((JsonElement)new JsonPrimitive(l[8].toString()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    if (l[9] != null) {
                        row.add((JsonElement)new JsonPrimitive(l[9].toString()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    if (l[10] != null) {
                        row.add((JsonElement)new JsonPrimitive(l[10].toString()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    HsnGstMappingTbl hsnGst = null;
                    if (l[12] != null) {
                        row.add((JsonElement)new JsonPrimitive(l[12].toString()));
                        final int hsnGpId = Integer.parseInt(l[12].toString());
                        hsnGst = (HsnGstMappingTbl)this.util.getObject("HsnGstMappingTbl", "masterHsnGroupTbl.hsnGrpId", "", hsnGpId, 0L);
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    if (hsnGst != null && hsnGst.getMasterSgstTaxTbl() != null) {
                        row.add((JsonElement)new JsonPrimitive(hsnGst.getMasterSgstTaxTbl().getGstTaxId().toString()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    if (hsnGst != null && hsnGst.getMasterCgstTaxTbl() != null) {
                        row.add((JsonElement)new JsonPrimitive(hsnGst.getMasterCgstTaxTbl().getGstTaxId().toString()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }
                    if (hsnGst != null && hsnGst.getMasterIgstTaxTbl() != null) {
                        row.add((JsonElement)new JsonPrimitive(hsnGst.getMasterIgstTaxTbl().getGstTaxId().toString()));
                    }
                    else {
                        row.add((JsonElement)new JsonPrimitive(""));
                    }*/
                    data.add((JsonElement)row);
                    i++;
                }
                list.clear();
            }}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	
}

