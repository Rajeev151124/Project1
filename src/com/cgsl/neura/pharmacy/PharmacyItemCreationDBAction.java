package com.cgsl.neura.pharmacy;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.Session;

import com.cgsl.neura.bean.ConversionFactorTbl;
import com.cgsl.neura.bean.MasterAeTitleTbl;
import com.cgsl.neura.bean.MasterBaseUnitTbl;
import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.bean.MasterBloodGroupTbl;
import com.cgsl.neura.bean.MasterBuyingGroupTbl;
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
import com.cgsl.neura.bean.StoreRolLocationTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})

public class PharmacyItemCreationDBAction extends DispatchAction {
	
	private static final String NULL = null;
	PharmacyItemCreationDAO dao     				=   new PharmacyItemCreationDAO();
	Utility util					=	 Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(PharmacyItemCreationDBAction.class);
	
	public ActionForward pharmacyItemCreationSave(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		TokenProcessor tp		=	TokenProcessor.getInstance();
		StoreRolLocationTbl  storeRolLocationTbl=null;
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
			MasterHsnGroupTbl mhg				=	null;
			if(request.getParameter("hsnGrpId") != null && !request.getParameter("hsnGrpId").equals("")) {
				mhg	=	new MasterHsnGroupTbl();
				mhg.setHsnGrpId(Integer.parseInt(request.getParameter("hsnGrpId")));
			}
			bean.setMasterHsnGroupTbl(mhg);
			if(request.getParameter("hsnCode") != null && !request.getParameter("hsnCode").equals("")) {
				bean.setHsnCode(request.getParameter("hsnCode"));	
			}
			bean.setMasterHsnGroupTbl(mhg);		
			
			if(request.getParameter("matStatus") != null && request.getParameter("matStatus").equalsIgnoreCase("Active")) {
				bean.setDeleteFlag("0");
			}else{
				bean.setDeleteFlag("1");
			}
			if(request.getParameter("isStockable") != null && !request.getParameter("isStockable").equals("")) {
				bean.setIsStockable(request.getParameter("isStockable"));
			}
			MasterBaseUnitTbl	mbu				=	null;
			int baseId 		= 	0;
			if(request.getParameter("baseUnit") != null && !request.getParameter("baseUnit").equals("")) {
				mbu = new MasterBaseUnitTbl();
				baseId = Integer.parseInt(request.getParameter("baseUnit"));
				mbu.setBaseUnitId(baseId);
			}
			bean.setMasterBaseUnitTbl(mbu);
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
			MasterBuyingGroupTbl	mbg			=	null;
			if(request.getParameter("buyingGroup") != null && !request.getParameter("buyingGroup") .equals("")) {
				mbg = new MasterBuyingGroupTbl();
				mbg.setBuyingGroupId(Integer.parseInt(request.getParameter("buyingGroup")));
			}
			bean.setMasterBuyingGroupTbl(mbg);
			MasterValuationClassTbl	mvt			=	null;
				mvt = new MasterValuationClassTbl();
				mvt.setValuationClassId(1001);
			bean.setMasterValuationClassTbl(mvt);
			MasterProfitCenterTbl mpt			=	null;
			if(request.getParameter("profitCenter") != null && !request.getParameter("profitCenter").equals("")) {
				mpt = new MasterProfitCenterTbl();
				mpt.setProfitCenterId(Integer.parseInt(request.getParameter("profitCenter")));
			}
			bean.setMasterProfitCenterTbl(mpt);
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
				
				bean.setHighlyRiskyDrugs("X");
			}
			if(request.getParameter("laslDrug")!=null && !request.getParameter("laslDrug").equals("")){
				bean.setLaslDrug("X");
			}
			if(request.getParameter("restrictedAntibiotics")!=null && !request.getParameter("restrictedAntibiotics").equals("")){
				bean.setRestrictedAntibiotics("X");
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
			MasterMoleculeTbl molecule = null;
			if(request.getParameter("molecule")!=null && !request.getParameter("molecule").equals("")){
				molecule = new MasterMoleculeTbl();
				molecule.setMoleculeId(Integer.parseInt(request.getParameter("molecule")));
				MasterMoleculeTbl m = (MasterMoleculeTbl)util.getObject("MasterMoleculeTbl", "moleculeId", "", Integer.parseInt(request.getParameter("molecule")), 0l);
				if(m!=null && m.getMoleculeDesc()!=null){
					bean.setBasicMaterialDesc(m.getMoleculeDesc());
				}
			}
			bean.setMasterMoleculeTbl(molecule);
			if(request.getParameter("packQty") != null && !request.getParameter("packQty").equals("")) {
				bean.setPackQty(Integer.parseInt(request.getParameter("packQty")));	
			}
			if(request.getParameter("Schedule") != null && !request.getParameter("Schedule").equals("")) {
				bean.setSchedule(request.getParameter("Schedule"));	
			}
			if(request.getParameter("storageConditions") != null && !request.getParameter("storageConditions").equals("")) {
				bean.setStorageConditions(request.getParameter("storageConditions"));	
			}
			if(request.getParameter("centralStore") != null && !request.getParameter("centralStore").equals("")) {
				bean.setCentralStore(request.getParameter("centralStore"));	
			}
		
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
						if( bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 29 || bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 19 || bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 20  ) { // Laboratory, blood bank,Cardiology(20),Nuclear Medicine
							id =  dao.getCurrentRunningNumberMM(2341,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						}else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 38) { // Radiology(RAD)
							id =  dao.getCurrentRunningNumberMM(2374,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						}else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 166){//Pharmacy(PHR)
							id =  dao.getCurrentRunningNumberMM(2384,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						}else{//for all materials prefix is MAT(transaction_type_id=2385 and document_type_id=2386)
							id =  dao.getCurrentRunningNumberMM(2385,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						}
						String store="";String rol=""; String loc="";
						if(id!=null && !id.equals("")){
							bean.setMaterialServiceSpId(id);
							saveflag	=	dao.save(bean);
							 Integer tblLength=0;
							if(request.getParameter("serviceTblLength") != null && !request.getParameter("serviceTblLength").equals("")) {
									tblLength= Integer.parseInt(request.getParameter("serviceTblLength")) ;	
						        }
						if(tblLength>0){
							for(int i=1;i<=tblLength ;i++){
								storeRolLocationTbl=new StoreRolLocationTbl();
								if(request.getParameter("storeTab"+i)!= null && !request.getParameter("storeTab"+i).equals("")&&  !("select").equals(request.getParameterValues("storeTab"+i))) {
								    store=	request.getParameter("storeTab"+i);
								   storeRolLocationTbl.setStores(store);
								}
								if(request.getParameter("ROL"+i)!= null && !request.getParameter("ROL"+i).equals("")) {
									 rol= request.getParameter("ROL"+i);
									storeRolLocationTbl.setRol(rol);	
								}
								if(request.getParameter("Location"+i)!= null && !request.getParameter("Location"+i).equals("")) {
									 loc= request.getParameter("Location"+i);
									storeRolLocationTbl.setLocation(loc);
								}
								storeRolLocationTbl.setMsMatServiceHeaderSpTbl(bean);
								util.save(storeRolLocationTbl);
						    }
						}
						
							if(saveflag){
								if( bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 29 || bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 19 || bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 20 || bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 216) { // Laboratory, blood bank,Cardiology(20)
									dao.updateCurrentRunningNumberMM(2341,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								}else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 38) { // Radiology--RAD
									dao.updateCurrentRunningNumberMM(2374,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								}else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 166){//Pharmacy--PHR
									dao.updateCurrentRunningNumberMM(2384,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								}else{//for all materials prefix is MAT(transaction_type_id=2385 and document_type_id=2386)
									dao.updateCurrentRunningNumberMM(2385,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								}
								request.setAttribute("status","Successfully Created Material with ID :"+id);
							}else{
								request.setAttribute("status","Failed to create Material ID");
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
				if(request.getParameterValues("subStores") != null && !("select").equals(request.getParameterValues("subStores"))) {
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
				MasterMaterialStoreTbl materialStore = new MasterMaterialStoreTbl();
				materialStore.setMsMatServiceHeaderSpTbl(bean);
				materialStore.setMasterLocationTbl(bean.getMasterLocationTbl());
				materialStore.setMasterStoreTbl(bean.getMasterStoreTbl());//Central Store
				util.save(materialStore);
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
								MsLaboratorySpTbl lab				= 	null;
								if(request.getParameter("labName") != null && !request.getParameter("labName").equals("")) {
									lab				= 	new MsLaboratorySpTbl();
									lab.setLaboratorySpId(Long.parseLong(request.getParameter("labName")));
								}
								test.setMsLaboratorySpTbl(lab);
								MasterSampleTypeTbl sample		= 	null;
								if(request.getParameter("sampleType") != null && !request.getParameter("sampleType").equals("")) {
									sample		= 	new MasterSampleTypeTbl();
									sample.setSampleTypeId(Integer.parseInt(request.getParameter("sampleType")));
								}
								test.setMasterSampleTypeTbl(sample);
								MasterContainerTypeTbl container= 	null;
								if(request.getParameter("containerType") != null && !request.getParameter("containerType").equals("")) {
									container= 	new MasterContainerTypeTbl();
									container.setContainerTypeId(Integer.parseInt(request.getParameter("containerType")));
								}
								test.setMasterContainerTypeTbl(container);
								MasterBloodGroupTbl mbgt= 	null;
								if(request.getParameter("bloodGroup") != null && !request.getParameter("bloodGroup").equals("")) {
									mbgt= 	new MasterBloodGroupTbl();
									mbgt.setBloodGroupId(Integer.parseInt(request.getParameter("bloodGroup")));
								}
								test.setMasterBloodGroupTbl(mbgt);
								if(request.getParameter("volumeRequired") != null && !request.getParameter("volumeRequired").equals("")) {
									test.setVolumeRequired(request.getParameter("volumeRequired"));
								}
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
							} else if(request.getParameter("test").equals("TestGroup")) {
								MasterTestgroupTbl testGroup	= 	new MasterTestgroupTbl();
								testGroup.setMsMatServiceHeaderSpTbl(bean);
								testGroup.setTestGroupDesc(bean.getMaterialDesc());
								MsLaboratorySpTbl lab				= 	new MsLaboratorySpTbl();
								if(request.getParameter("labName") != null && !request.getParameter("labName").equals("")) {
									lab.setLaboratorySpId(Long.parseLong(request.getParameter("labName")));
									testGroup.setMsLaboratorySpTbl(lab);
								}
								MasterSampleTypeTbl sample		= 	new MasterSampleTypeTbl();
								if(request.getParameter("sampleType") != null && !request.getParameter("sampleType").equals("")) {
									sample.setSampleTypeId(Integer.parseInt(request.getParameter("sampleType")));
									testGroup.setMasterSampleTypeTbl(sample);
								}
								MasterContainerTypeTbl container= 	new MasterContainerTypeTbl();
								if(request.getParameter("containerType") != null && !request.getParameter("containerType").equals("")) {
									container.setContainerTypeId(Integer.parseInt(request.getParameter("containerType")));
									testGroup.setMasterContainerTypeTbl(container);
								}
								if(request.getParameter("volumeRequired") != null && !request.getParameter("volumeRequired").equals("")) {
									testGroup.setVolumeRequired(Integer.parseInt(request.getParameter("volumeRequired")));
								}
								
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
					}else if(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() == 166) { // Pharmacy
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
				 request.setAttribute("status","Item name already exists");
				}
			}
			
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}
	
	
	public ActionForward searchPharmacyItem(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		Collection<Object[]> list			=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
	
	public ActionForward displayPharmacyItem(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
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
					MasterTestgroupTbl testGrpBean = (MasterTestgroupTbl)util.getObjectWithTwoConditions("MasterTestgroupTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", materialId, "", "");
					if(testGrpBean!=null){
						request.setAttribute("testGrpBean", testGrpBean);
					}else{
						MasterTestTbl testBean = (MasterTestTbl)util.getObjectWithTwoConditions("MasterTestTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", materialId, "", "");
						if(testBean!=null){
							request.setAttribute("testBean", testBean);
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
	
	
	public ActionForward updatePharmacyItem(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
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
			//location table start here
			Integer tblLength	 =0;
			if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")){
			tblLength	=	Integer.parseInt(request.getParameter("serviceTblLength"));
			
			for(int i=1;i<=tblLength;i++){
				StoreRolLocationTbl rolLoc = null;
				if(request.getParameter("treatmentHistoryId"+i)!=null && !request.getParameter("treatmentHistoryId"+i).equals("")){
					rolLoc = (StoreRolLocationTbl) util.getObjectWithTwoConditions("StoreRolLocationTbl", "storeRolLocationId", request.getParameter("treatmentHistoryId"+i), "", "");
				}
				if(rolLoc==null){
					rolLoc=new StoreRolLocationTbl();
				}
				
				if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
					bean.setMaterialServiceSpId(request.getParameter("materialId"));
					
					rolLoc.setMsMatServiceHeaderSpTbl(bean);
				}
				  if(request.getParameter("storeTab"+i)!=null && !request.getParameter("storeTab"+i).equals("")){
					  rolLoc.setStores(request.getParameter("storeTab"+i));
					}
				  if(request.getParameter("ROL"+i)!=null && !request.getParameter("ROL"+i).equals("")){
					rolLoc.setRol(request.getParameter("ROL"+i));
					}
				  if(request.getParameter("Location"+i)!=null && !request.getParameter("Location"+i).equals("")){
					rolLoc.setLocation(request.getParameter("Location"+i));
					}
				  util.update(rolLoc);
			 }
			}
			//location end here
			
			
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
			MasterBaseUnitTbl	mbu				=	null;
			int baseId 		= 	0;
			if(request.getParameter("baseUnit") != null && !request.getParameter("baseUnit").equals("")) {
				mbu = new MasterBaseUnitTbl();
				baseId = Integer.parseInt(request.getParameter("baseUnit"));
				mbu.setBaseUnitId(baseId);
			}
			bean.setMasterBaseUnitTbl(mbu);
			MasterOrderUnitTbl	mou				=	null;
			int orderId		=	0;
			if(request.getParameter("orderUnit") != null && !request.getParameter("orderUnit").equals("")) {
				mou = new MasterOrderUnitTbl();
				orderId = Integer.parseInt(request.getParameter("orderUnit"));
				mou.setOrderUnitId(orderId);
			}
			bean.setMasterOrderUnitTbl(mou);
			MasterBuyingGroupTbl	mbg			=	null;
			if(request.getParameter("buyingGroup") != null && !request.getParameter("buyingGroup") .equals("")) {
				mbg = new MasterBuyingGroupTbl();
				mbg.setBuyingGroupId(Integer.parseInt(request.getParameter("buyingGroup")));
			}
			bean.setMasterBuyingGroupTbl(mbg);
			MasterValuationClassTbl	mvt			=	null;
				mvt = new MasterValuationClassTbl();
				mvt.setValuationClassId(1001);
			bean.setMasterValuationClassTbl(mvt);
			MasterProfitCenterTbl mpt			=	null;
			if(request.getParameter("profitCenter") != null && !request.getParameter("profitCenter").equals("")) {
				mpt = new MasterProfitCenterTbl();
				mpt.setProfitCenterId(Integer.parseInt(request.getParameter("profitCenter")));
			}
			bean.setMasterProfitCenterTbl(mpt);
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
				bean.setHighlyRiskyDrugs("X");
			}else{
				bean.setHighlyRiskyDrugs(NULL);
			}
			if(request.getParameter("laslDrug")!=null && !request.getParameter("laslDrug").equals("")){
				bean.setLaslDrug("X");
			}else{
				bean.setLaslDrug(NULL);
			}
		
			if(request.getParameter("restrictedAntibiotics")!=null && !request.getParameter("restrictedAntibiotics").equals("")){
				bean.setRestrictedAntibiotics("X");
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
			MasterMoleculeTbl molecule = null;
			if(request.getParameter("molecule")!=null && !request.getParameter("molecule").equals("")){
				molecule = new MasterMoleculeTbl();
				molecule.setMoleculeId(Integer.parseInt(request.getParameter("molecule")));
				MasterMoleculeTbl m = (MasterMoleculeTbl)util.getObject("MasterMoleculeTbl", "moleculeId", "", Integer.parseInt(request.getParameter("molecule")), 0l);
				if(m!=null && m.getMoleculeDesc()!=null){
					bean.setBasicMaterialDesc(m.getMoleculeDesc());
				}
			}
			bean.setMasterMoleculeTbl(molecule);
			
			if(request.getParameter("Schedule")!=null && !request.getParameter("Schedule").equals("")){
				bean.setSchedule(request.getParameter("Schedule"));
			}
			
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
			HttpSession session				=	request.getSession(false);
			UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy					=	util.getDoctorFullName(user.getEmpDetailsTbl());
			bean.setGeneratedBy(genBy);
			
			boolean saveflag	=	false;
			boolean checkFlag = dao.checkAvailableMaterialForUpdate(bean);
			if(checkFlag) {
				synchronized (this) { 
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					bean.setGeneratedDate(resultdate);
					bean.setGeneratedBy(genBy);
					bean.setGeneratedTime(resultdate);
					saveflag	=	util.update(bean);
				}//syncronize.....
				if(saveflag){
					dao.deleteValues("MasterMaterialStoreTbl",materialId);
					if(request.getParameterValues("subStores") != null && !("select").equals(request.getParameterValues("subStores"))) {
						MasterMaterialStoreTbl materialStore = new MasterMaterialStoreTbl();
						materialStore.setMsMatServiceHeaderSpTbl(bean);
						materialStore.setMasterLocationTbl(bean.getMasterLocationTbl());
						MasterStoreTbl store = null;
						String storevalues[] = request.getParameterValues("subStores");
						if(storevalues.length > 0 ) {
						   	for(int i=0;i<storevalues.length;i++) {
						   		if (storevalues[i] != null && !storevalues[i].trim().isEmpty()) {
						            try{
					                 	store = new MasterStoreTbl();
						                store.setStoreId(Integer.parseInt(storevalues[i]));
						                materialStore.setMasterStoreTbl(store); // Sub Store
						                util.save(materialStore);
						            } catch (NumberFormatException e) {
						                System.out.println("Invalid store ID: " + storevalues[i]);
						            }
						        } 
							}
						}
					}
					MasterMaterialStoreTbl materialStore = new MasterMaterialStoreTbl();
					materialStore.setMsMatServiceHeaderSpTbl(bean);
					materialStore.setMasterLocationTbl(bean.getMasterLocationTbl());
					materialStore.setMasterStoreTbl(bean.getMasterStoreTbl());//Central Store
					util.save(materialStore);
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
									if(test!=null){
										
									}else{
										test	=	new MasterTestTbl();
									}
									test.setMsMatServiceHeaderSpTbl(bean);
									test.setTestDesc(bean.getMaterialDesc());
									MsLaboratorySpTbl lab				= 	null;
									if(request.getParameter("labName") != null && !request.getParameter("labName").equals("")) {
										lab				= 	new MsLaboratorySpTbl();
										lab.setLaboratorySpId(Long.parseLong(request.getParameter("labName")));
									}
									test.setMsLaboratorySpTbl(lab);
									MasterSampleTypeTbl sample		= 	null;
									if(request.getParameter("sampleType") != null && !request.getParameter("sampleType").equals("")) {
										sample		= 	new MasterSampleTypeTbl();
										sample.setSampleTypeId(Integer.parseInt(request.getParameter("sampleType")));
									}
									test.setMasterSampleTypeTbl(sample);
									MasterContainerTypeTbl container= 	null;
									if(request.getParameter("containerType") != null && !request.getParameter("containerType").equals("")) {
										container= 	new MasterContainerTypeTbl();
										container.setContainerTypeId(Integer.parseInt(request.getParameter("containerType")));
									}
									test.setMasterContainerTypeTbl(container);
									if(request.getParameter("volumeRequired") != null && !request.getParameter("volumeRequired").equals("")) {
										test.setVolumeRequired(request.getParameter("volumeRequired"));
									}
									MasterMethodologySpTbl testMethod	= 	null;
									if(request.getParameter("testMethod") != null && !request.getParameter("testMethod").equals("")) {
										testMethod	= 	new MasterMethodologySpTbl();
										testMethod.setMethodologySpId(Integer.parseInt(request.getParameter("testMethod")));
									}
									test.setMasterMethodologySpTbl(testMethod);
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
								} else if(request.getParameter("test").equals("TestGroup")) {
									MasterTestgroupTbl testGroup = (MasterTestgroupTbl)util.getObjectWithTwoConditions("MasterTestgroupTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", materialId, "", "");
									if(testGroup !=null){
								    
								    }else{
								    	testGroup = new MasterTestgroupTbl();
								    }
									testGroup.setMsMatServiceHeaderSpTbl(bean);
									testGroup.setTestGroupDesc(bean.getMaterialDesc());
									MsLaboratorySpTbl lab				= 	new MsLaboratorySpTbl();
									if(request.getParameter("labName") != null && !request.getParameter("labName").equals("")) {
										lab.setLaboratorySpId(Long.parseLong(request.getParameter("labName")));
										testGroup.setMsLaboratorySpTbl(lab);
									}
									MasterSampleTypeTbl sample		= 	new MasterSampleTypeTbl();
									if(request.getParameter("sampleType") != null && !request.getParameter("sampleType").equals("")) {
										sample.setSampleTypeId(Integer.parseInt(request.getParameter("sampleType")));
										testGroup.setMasterSampleTypeTbl(sample);
									}
									MasterContainerTypeTbl container= 	new MasterContainerTypeTbl();
									if(request.getParameter("containerType") != null && !request.getParameter("containerType").equals("")) {
										container.setContainerTypeId(Integer.parseInt(request.getParameter("containerType")));
										testGroup.setMasterContainerTypeTbl(container);
									}
									if(request.getParameter("volumeRequired") != null && !request.getParameter("volumeRequired").equals("")) {
										testGroup.setVolumeRequired(Integer.parseInt(request.getParameter("volumeRequired")));
									}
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
							dao.deleteValues("MasterMaterialServiceRadiologyTbl",bean.getMaterialServiceSpId());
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
	
	
	// genral storestart here 
	public ActionForward searchMasterItem(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		Collection<Object[]> list			=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchMasterItem(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
	
	public ActionForward getRackLocation(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			String materialServiceSpId = request.getParameter("materialId");
			JsonArray array 				= 	new JsonArray();
			Session session  				=	HibernateUtil.getSessionFactory().openSession();
			List<StoreRolLocationTbl> vitalsList =	null;	
			JsonObject row = null;
			try{
				session.beginTransaction();
				vitalsList = session.createQuery("from StoreRolLocationTbl where msMatServiceHeaderSpTbl.materialServiceSpId='"+materialServiceSpId+"' order by storeRolLocationId desc").list();
				if(vitalsList!=null && vitalsList.size()>0){
					for (StoreRolLocationTbl pv : vitalsList) {
						row 		= 	new JsonObject();
						if(pv!=null){
							row.addProperty("id",pv.getStoreRolLocationId());
						}else{
							row.addProperty("id","");
						}
						if(pv!=null){
							row.addProperty("stores",pv.getStores());
						}else{
							row.addProperty("stores","");
						}
					
						if(pv!=null){
							row.addProperty("roll",pv.getRol());
						}else{
							row.addProperty("roll","");
						}
						if(pv!=null){
							row.addProperty("location",pv.getLocation());
						}else{
							row.addProperty("location","");
						}
						array.add(row);
					}
				}
				vitalsList.clear();
				session.getTransaction().commit();
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				session.getTransaction().rollback();
			}finally{
				if(session.isOpen()){session.close();}
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"Referral\":"+array.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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