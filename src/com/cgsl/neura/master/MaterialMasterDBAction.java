package com.cgsl.neura.master;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.ConversionFactorTbl;
import com.cgsl.neura.bean.MasterCssdsetTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterMaterialGeneralTbl;
import com.cgsl.neura.bean.MasterMaterialMrpTbl;
import com.cgsl.neura.bean.MasterMaterialPharmacyTbl;
import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;
import com.cgsl.neura.bean.MasterMaterialServiceRadiologyTbl;
import com.cgsl.neura.bean.MasterMaterialStoreTbl;
import com.cgsl.neura.bean.MasterSubPanelTbl;
import com.cgsl.neura.bean.MasterTestPanelTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.MasterTestgroupTbl;
import com.cgsl.neura.bean.MasterTestgroupTestTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

/**
 * @author phanikumar.p
 *
 */
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class MaterialMasterDBAction extends DispatchAction {	
	MaterialMasterDAO dao     				=   new MaterialMasterDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(MaterialMasterDBAction.class);
	SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	/**
	 * To Search Material Master.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward searchMaterialMaster(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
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
		
		HttpSession userSession = request.getSession(true);
		String materialId										=	 request.getParameter("materialId");
		if(materialId != null && materialId != "") {
			ArrayList<MasterMaterialServiceHeaderTbl> headerList=	dao.displayMaterialMaster(materialId);
			Iterator<MasterMaterialServiceHeaderTbl> headItr	=	headerList.iterator();
			while(headItr.hasNext()) {
				MasterMaterialServiceHeaderTbl headerTbl		=	(MasterMaterialServiceHeaderTbl) headItr.next();
				int groupId										=	headerTbl.getMasterServiceMaterialGroupTbl().getServiceMaterialGroupId();
				
				if(groupId == 1003 || groupId == 1005 || groupId == 1006 || groupId == 1008 || groupId == 1009) { // Banking services, consumables, CSSD,Dietary,House Keeping
					ArrayList<MasterMaterialGeneralTbl> generalList =	dao.displayGeneralDetails(materialId);
					Iterator<MasterMaterialGeneralTbl> genItr	=	generalList.iterator();
					while(genItr.hasNext()) {
						MasterMaterialGeneralTbl generalTbl		=	(MasterMaterialGeneralTbl) genItr.next();
						request.setAttribute("generalBean", generalTbl); 	// General Details
					}
					ArrayList<MasterMaterialMrpTbl> mrpList 	=	dao.displayMRPDetails(materialId);
					Iterator<MasterMaterialMrpTbl> mrpItr		=	mrpList.iterator();
					while(mrpItr.hasNext()) {
						MasterMaterialMrpTbl mrpTbl				=	(MasterMaterialMrpTbl) mrpItr.next();
						request.setAttribute("mrpBean", mrpTbl); 			// MRP Details
					}
					ArrayList<ConversionFactorTbl> conList 		=	dao.displayConversionFactorDetails(materialId);
					Iterator<ConversionFactorTbl> conItr		=	conList.iterator();
					while(conItr.hasNext()) {
						ConversionFactorTbl conTbl				=	(ConversionFactorTbl) conItr.next();
						request.setAttribute("conBean", conTbl); 			// Conversion Factor Details
					}
					if(groupId == 1006 ) {  // CSSD 
						ArrayList<MasterCssdsetTbl> cssdList 	=	dao.displayCSSDDetails(materialId);
						userSession.setAttribute("ListOfCssdItems",null);
						userSession.setAttribute("ListOfCssdItems",cssdList);	// CSSD Details
					}
					if(groupId == 1003) {  // Banking Services
						ArrayList<MasterMaterialPharmacyTbl> pharamcyList 		=	dao.displayPharmacyDetails(materialId);
						Iterator<MasterMaterialPharmacyTbl> pharmacyItr			=	pharamcyList.iterator();
						while(pharmacyItr.hasNext()) {
							MasterMaterialPharmacyTbl pharmacyTbl				=	(MasterMaterialPharmacyTbl) pharmacyItr.next();
							request.setAttribute("pharmacyBean", pharmacyTbl); 			// Pharmacy Details
						}
						String moleculeList	 									=	dao.displayMoleculeDetails(materialId);
						request.setAttribute("listOfMolecules", moleculeList);      // Pharmacy Molecule Details	
					}
					String listOfSubStores										=	dao.displaySubStoreDetails(materialId);
					request.setAttribute("listOfSubStores", listOfSubStores);   // Store Details
					ArrayList<MasterMaterialStoreTbl> storeList 				=	dao.displayStoreDetails(materialId);
					request.setAttribute("storeList", storeList); 
				}
				if(groupId == 1011 || groupId == 1012 || groupId == 1013) { 	// Procedures / Surgical Procedures / Package
					ArrayList<MasterCssdsetTbl> cssdList 						=	dao.displayCSSDDetails(materialId);
					userSession.setAttribute("ListOfBOMItems",null);
					userSession.setAttribute("ListOfBOMItems",cssdList);		// BOM Details
				}
				if(groupId == 1002 ) { 	// Radiology
					ArrayList<MasterMaterialServiceRadiologyTbl> radiologyList 	=	dao.displayRadiologyDetails(materialId);
					Iterator<MasterMaterialServiceRadiologyTbl> radItr			=	radiologyList.iterator();
					while(radItr.hasNext()) {
						MasterMaterialServiceRadiologyTbl radTbl				=	(MasterMaterialServiceRadiologyTbl) radItr.next();
						request.setAttribute("radBean", radTbl); 				// Radiology Details
					} 
					String filmTypeList											=	dao.displayFilmTypes(materialId);
					request.setAttribute("filmTypeList", filmTypeList);
				}
				if(groupId == 1004 || groupId == 1007 ) { 	// laboratory / Blood Bank
					ArrayList<MasterTestTbl> labTestList 						=	dao.displayLabTestDetails(materialId);
					if(labTestList.size() != 0) {
						Iterator<MasterTestTbl> labTestItr						=	labTestList.iterator();
						while(labTestItr.hasNext()) {
							MasterTestTbl labTestTbl							=	(MasterTestTbl) labTestItr.next();
							request.setAttribute("labTestBean", labTestTbl); 			// Laboratory Test Details
						}
					} else {
						ArrayList<MasterTestgroupTbl> labTestGrpList			=	dao.displayLabTestGroupDetails(materialId);
						Iterator<MasterTestgroupTbl> labTestGrpItr				=	labTestGrpList.iterator();
						while(labTestGrpItr.hasNext()) {
							MasterTestgroupTbl labTestGroupTbl					=	(MasterTestgroupTbl) labTestGrpItr.next();
							request.setAttribute("labTestGroupBean", labTestGroupTbl); 			// Laboratory Test Group Details
							String testList										=	dao.displayTestGroupTests(labTestGroupTbl.getTestgroupId());
							request.setAttribute("listOfTests", testList);
						}
					}
				}
				request.setAttribute("formBean", headerTbl);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	
	/**
	 * To Reset the Material Master Details.
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		HttpSession userSession		=	request.getSession(false);
		userSession.setAttribute("ListOfBOMItems",null);
		userSession.setAttribute("ListOfCssdItems",null);
		return mapping.findForward("success");
	}
	
	//Govind 
	//Health Package Creation(BOM) :-
	
	public ActionForward saveBOM(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterCssdsetTbl cssdbean	=	 new MasterCssdsetTbl();
		try{
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
			long serverTime 			=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 	=	new java.util.Date(serverTime);
			cssdbean.setGeneratedDate(resultdate);
			cssdbean.setGeneratedBy(genBy);
			cssdbean.setGeneratedTime(resultdate);
			cssdbean.setUpdatedBy(null);
			cssdbean.setUpdatedDatetime(null);
			MsMatServiceHeaderSpTbl packMat	=	null;
			if(request.getParameter("packServiceId")!=null && !request.getParameter("packServiceId").equals("")){
				packMat			=	new MsMatServiceHeaderSpTbl();
				packMat.setMaterialServiceSpId(request.getParameter("packServiceId"));
				}
			cssdbean.setMatServiceHeaderSpTblByPackage(packMat);
			boolean checkFlag 	=	dao.bomCheckAvailable(cssdbean);
			if(checkFlag){
				request.setAttribute("status","Package Already Created");
			}else{
				int lengthMat	=	0;
				if(request.getParameter("bomLength")!=null && !request.getParameter("bomLength").equals("")){
					lengthMat	=	Integer.parseInt(request.getParameter("bomLength"));
				}
				boolean saveFlag  = false;
				for (int i = 1; i <= lengthMat; i++) {
					MsMatServiceHeaderSpTbl cssdMat	=	new MsMatServiceHeaderSpTbl();
					if(request.getParameter("matId"+i)!=null && !request.getParameter("matId"+i).equals("")){
						cssdMat		=	new MsMatServiceHeaderSpTbl();
						cssdMat.setMaterialServiceSpId(request.getParameter("matId"+i));
					}
					cssdbean.setMatServiceHeaderSpTblByCssdMaterialId(cssdMat);
					MasterDepartmentTbl dept	=	null;
					if(request.getParameter("deptId"+i)!=null && !request.getParameter("deptId"+i).equals("")){
						dept	=	new MasterDepartmentTbl();
						dept.setDeptId(Integer.parseInt(request.getParameter("deptId"+i)));
					}
					cssdbean.setMasterDepartmentTbl(dept);
					if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
						cssdbean.setQuantity(Integer.parseInt(request.getParameter("quantity"+i)));
					}
					if(request.getParameter("actFlag"+i)!=null && !request.getParameter("actFlag"+i).equals("")){
						cssdbean.setActiveFlag(Integer.parseInt(request.getParameter("actFlag"+i)));
					}
					saveFlag 	=	util.save(cssdbean);
				}
				
				if(saveFlag){
					request.setAttribute("status","Package Created Successfully");
				}else{
					request.setAttribute("status","Failed To Create Package");
				}
				
			}
		}catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward updateBOM(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		MasterCssdsetTbl cssdbean	=	null;
		try{
			HttpSession userSession		=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);
			Date generatedDate			=	null;
			Date generatedTime			=	null;
			String genertedBy			=	"";
			if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
				generatedDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(request.getParameter("genDate"));
			}
			if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
				generatedTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(request.getParameter("genTime"));
			}
			if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
				genertedBy = request.getParameter("genBy");
			}
			int lengthMat	=	0;
			if(request.getParameter("bomLength")!=null && !request.getParameter("bomLength").equals("")){
				lengthMat	=	Integer.parseInt(request.getParameter("bomLength"));
			}
			MsMatServiceHeaderSpTbl packMat	=	null;
			if(request.getParameter("packServiceId")!=null && !request.getParameter("packServiceId").equals("")){
				packMat			=	new MsMatServiceHeaderSpTbl();
				packMat.setMaterialServiceSpId(request.getParameter("packServiceId"));
			}
			
			boolean updateFlag  = false;
			for (int i = 1; i <= lengthMat; i++) {
				cssdbean	=	new MasterCssdsetTbl();
				cssdbean.setGeneratedDate(generatedDate);
				cssdbean.setGeneratedTime(generatedTime);
				cssdbean.setGeneratedBy(genertedBy);
				cssdbean.setUpdatedBy(genBy);
				cssdbean.setUpdatedDatetime(resultdate);
				cssdbean.setMatServiceHeaderSpTblByPackage(packMat);
				MsMatServiceHeaderSpTbl cssdMat	=	new MsMatServiceHeaderSpTbl();
				if(request.getParameter("matId"+i)!=null && !request.getParameter("matId"+i).equals("")){
					cssdMat		=	new MsMatServiceHeaderSpTbl();
					cssdMat.setMaterialServiceSpId(request.getParameter("matId"+i));
				}
				cssdbean.setMatServiceHeaderSpTblByCssdMaterialId(cssdMat);
				MasterDepartmentTbl dept	=	null;
				if(request.getParameter("deptId"+i)!=null && !request.getParameter("deptId"+i).equals("")){
					dept	=	new MasterDepartmentTbl();
					dept.setDeptId(Integer.parseInt(request.getParameter("deptId"+i)));
				}
				cssdbean.setMasterDepartmentTbl(dept);
				if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
					cssdbean.setQuantity(Integer.parseInt(request.getParameter("quantity"+i)));
				}
				if(request.getParameter("actFlag"+i)!=null && !request.getParameter("actFlag"+i).equals("")){
					cssdbean.setActiveFlag(Integer.parseInt(request.getParameter("actFlag"+i)));
				}
				if(request.getParameter("bomid"+i)!=null && !request.getParameter("bomid"+i).equals("")){
					cssdbean.setId(Integer.parseInt(request.getParameter("bomid"+i)));
				}
				cssdbean.setQuantity(1);
				if(cssdbean.getId()!=null && !cssdbean.getId().equals("")){
					updateFlag	=	util.update(cssdbean);
				}else{
					updateFlag	=	util.save(cssdbean);
				}
			}
			if(updateFlag){
				request.setAttribute("status","Package Updated Successfully");
			}else{
				request.setAttribute("status","Failed To Update Package");
			}
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward displayBOM(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		String materialServiceSpId							=	request.getParameter("materialServiceSpId");
		ArrayList arrayList =util.tableDetails("MasterCssdsetTbl", "matServiceHeaderSpTblByPackage.materialServiceSpId",materialServiceSpId );
		request.setAttribute("bomList", arrayList);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}

	public ActionForward searchBOM(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<Object[]> cssdList		=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchBOM(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		cssdList				=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
				JsonObject jsonResponse = new JsonObject();			
				jsonResponse.addProperty("sEcho", sEcho);
				jsonResponse.addProperty("iTotalRecords", iTotalRecords);
				jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
				for(Object[] c : cssdList){
					JsonArray row = new JsonArray();
					if(c.length>0 && c[0]!=null && !c[0].toString().equals("")){
						row.add(new JsonPrimitive(c[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.length>1 && c[1]!=null && !c[1].toString().equals("")){
						row.add(new JsonPrimitive(c[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
				jsonResponse.add("aaData", data);
				response.getWriter().print(jsonResponse.toString());
				response.setContentType("text/html");
			    PrintWriter out = response.getWriter();
			    out.flush();
			    if(!response.isCommitted())
			    	return mapping.findForward("success");
			    else
			    	return null;
		 } catch (JsonIOException e) {
			 util.printStackTraceMessage(e);
			 log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	} 
	
	//Test Group Creation :-
	
		public ActionForward saveTestPanel(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
			
			MasterTestgroupTestTbl cssdbean	=	 new MasterTestgroupTestTbl();
			try{
				HttpSession session			=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
				cssdbean.setGeneratedDate(resultdate);
				cssdbean.setGeneratedBy(genBy);
				cssdbean.setGeneratedTime(resultdate);
				cssdbean.setUpdatedBy(null);
				cssdbean.setUpdatedDateTime(null);
				MasterTestgroupTbl packMat	=	null;
				if(request.getParameter("packServiceId")!=null && !request.getParameter("packServiceId").equals("")){
					packMat			=	new MasterTestgroupTbl();
					packMat.setTestgroupId(Integer.parseInt(request.getParameter("packServiceId")));
				}
				
				cssdbean.setMasterTestgroupTbl(packMat);
				boolean checkFlag 	=	dao.testPanelCheckAvailable(cssdbean);
				if(checkFlag){
					request.setAttribute("status","Test Group Already Created");
				}else{
					int lengthMat	=	0;
					if(request.getParameter("testPanelLength")!=null && !request.getParameter("testPanelLength").equals("")){
						lengthMat	=	Integer.parseInt(request.getParameter("testPanelLength"));
					}
					boolean saveFlag  = false;
					for (int i = 1; i <= lengthMat; i++) {
						MasterTestTbl cssdMat	=	null;
						if(request.getParameter("matId"+i)!=null && !request.getParameter("matId"+i).equals("")){
							cssdMat		=	new MasterTestTbl();
							cssdMat.setTestId(Integer.parseInt(request.getParameter("matId"+i)));
						}
						
						if(request.getParameter("rank"+i)!=null && !request.getParameter("rank"+i).equals("")){
							cssdbean.setRank(Integer.parseInt(request.getParameter("rank"+i)));
						}
						cssdbean.setMasterTestTbl(cssdMat);
						MasterSubPanelTbl msp	=	null;
						
						if(request.getParameter("subHeadDesc"+i)!=null && !request.getParameter("subHeadDesc"+i).equals("")){
							msp	=	new MasterSubPanelTbl();
							msp.setSubPanelId(Integer.parseInt(request.getParameter("subHeadDesc"+i)));
							
						}
						cssdbean.setMasterSubPanelTbl(msp);
						if(request.getParameter("actFlag"+i)!=null && !request.getParameter("actFlag"+i).equals("")){
							cssdbean.setActiveFlag(Integer.parseInt(request.getParameter("actFlag"+i)));
						}
						saveFlag 	=	util.save(cssdbean);
					}
					if(saveFlag){
						
						request.setAttribute("status","Test Group Created Successfully");
					}else{
						request.setAttribute("status","Failed To Create Test Group");
					}
					
				}
			}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);

			}
			return mapping.findForward("success");
		}
		
		public ActionForward updateTestPanel(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
			
			MasterTestgroupTestTbl cssdbean	=	null;
			try{
				HttpSession userSession		=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				Date generatedDate			=	null;
				Date generatedTime			=	null;
				String genertedBy			=	"";
				if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
					generatedDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(request.getParameter("genDate"));
				}
				if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
					generatedTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(request.getParameter("genTime"));
				}
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					genertedBy = request.getParameter("genBy");
				}
				int lengthMat	=	0;
				if(request.getParameter("testPanelLength")!=null && !request.getParameter("testPanelLength").equals("")){
					lengthMat	=	Integer.parseInt(request.getParameter("testPanelLength"));
				}
				MasterTestgroupTbl packMat	=	null;
				if(request.getParameter("packServiceId")!=null && !request.getParameter("packServiceId").equals("")){
					packMat			=	new MasterTestgroupTbl();
					packMat.setTestgroupId(Integer.parseInt(request.getParameter("packServiceId")));
				}
				boolean updateFlag  = false;
				for (int i = 1; i <= lengthMat; i++) {
					cssdbean	=	new MasterTestgroupTestTbl();
					cssdbean.setMasterTestgroupTbl(packMat);
					cssdbean.setGeneratedDate(generatedDate);
					cssdbean.setGeneratedTime(generatedTime);
					cssdbean.setGeneratedBy(genertedBy);
					cssdbean.setUpdatedBy(genBy);
					cssdbean.setUpdatedDateTime(resultdate);
					MasterTestTbl cssdMat	=	null;
					if(request.getParameter("testgroupTestId"+i)!=null){
						cssdbean.setTestgroupTestId(Integer.parseInt(request.getParameter("testgroupTestId"+i)));
					}
					if(request.getParameter("matId"+i)!=null && !request.getParameter("matId"+i).equals("")){
						cssdMat		=	new MasterTestTbl();
						cssdMat.setTestId(Integer.parseInt(request.getParameter("matId"+i)));
					}
					cssdbean.setMasterTestTbl(cssdMat);
					if(request.getParameter("bomid"+i)!=null && !request.getParameter("bomid"+i).equals("")){
						cssdbean.setTestgroupTestId(Integer.parseInt(request.getParameter("bomid"+i)));
					}
					MasterSubPanelTbl msp	=	null;
					
					if(request.getParameter("subHeadDesc"+i)!=null && !request.getParameter("subHeadDesc"+i).equals("")){
						msp	=	new MasterSubPanelTbl();
						msp.setSubPanelId(Integer.parseInt(request.getParameter("subHeadDesc"+i)));
						
					}
					cssdbean.setMasterSubPanelTbl(msp);
					if(request.getParameter("rank"+i)!=null && !request.getParameter("rank"+i).equals("")){
						cssdbean.setRank(Integer.parseInt(request.getParameter("rank"+i)));
					}
					//varshini
					if(request.getParameter("actFlag"+i)!=null && !request.getParameter("actFlag"+i).equals("")){
						cssdbean.setActiveFlag(Integer.parseInt(request.getParameter("actFlag"+i)));
					}
					if(cssdbean.getTestgroupTestId()!=null && !cssdbean.getTestgroupTestId().equals("")){
						updateFlag	=	util.update(cssdbean);
					}else{
						updateFlag	=	util.save(cssdbean);
					}
					
				}
				if(updateFlag){
					request.setAttribute("status","Test Group Updated Successfully");
				}else{
					request.setAttribute("status","Failed To Update Test Group");
				}
			}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				
			}
			return mapping.findForward("success");
		}
		
		public ActionForward displayTestPanel(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			
			String materialServiceSpId							=	request.getParameter("materialServiceSpId");
			ArrayList arrayList =util.getTableDetailsOrderBy("MasterTestgroupTestTbl", "masterTestgroupTbl.testgroupId",materialServiceSpId,"rank" );
			request.setAttribute("bomList", arrayList);
			request.setAttribute("buttonText",new String("update"));						
			return mapping.findForward("display");
		}

		public ActionForward searchTestPanel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
			Collection<Object[]> cssdList		=	new ArrayList<Object[]>();
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			EntityWithPageCount ep	=	dao.searchTestPanel(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
			cssdList				=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
			int iTotalRecords; // total number of records (unfiltered)
			int iTotalDisplayRecords; //value will be set when code filters patient by keyword
			JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
			iTotalRecords 			= 	ep.getPageCount();//list.size();
			iTotalDisplayRecords 	= 	ep.getPageCount();
			try {
					JsonObject jsonResponse = new JsonObject();			
					jsonResponse.addProperty("sEcho", sEcho);
					jsonResponse.addProperty("iTotalRecords", iTotalRecords);
					jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
					
					for(Object[] c : cssdList){
						JsonArray row = new JsonArray();
						if(c!=null){
							if(c.length>0 && c[0]!=null){
								row.add(new JsonPrimitive(Integer.parseInt(c[0].toString())));
							}else{
								row.add(new JsonPrimitive(""));
							}
							if(c.length>1 && c[1]!=null && !c[1].toString().equals("")){
								row.add(new JsonPrimitive(c[1].toString()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							if(c.length>2 && c[2]!=null && !c[2].toString().equals("")){
								row.add(new JsonPrimitive(c[2].toString()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							if(c.length>3 && c[3]!=null && !c[3].toString().equals("")){
								row.add(new JsonPrimitive(sdft.format((Date)c[3])));
							}else{
								row.add(new JsonPrimitive(""));
							}
							if(c.length>4 && c[4]!=null && !c[4].toString().equals("")){
								row.add(new JsonPrimitive(c[4].toString()));
							}else{
								row.add(new JsonPrimitive(""));
							}
							if(c.length>5 && c[5]!=null && !c[5].toString().equals("")){
								row.add(new JsonPrimitive(sdft.format((Date)c[5])));
							}else{
								row.add(new JsonPrimitive(""));
							}
						}
						else{
							row.add(new JsonPrimitive(""));
							row.add(new JsonPrimitive(""));
							row.add(new JsonPrimitive(""));
							row.add(new JsonPrimitive(""));
							row.add(new JsonPrimitive(""));
							row.add(new JsonPrimitive(""));
						}
						data.add(row);
				}
					jsonResponse.add("aaData", data);
					response.getWriter().print(jsonResponse.toString());
					response.setContentType("text/html");
				    PrintWriter out = response.getWriter();
				    out.flush();
				    if(!response.isCommitted())
				    	return mapping.findForward("success");
				    else
				    	return null;
			 } catch (JsonIOException e) {
				 util.printStackTraceMessage(e);
				 log.error(e);
				 response.setContentType("text/html");
					response.getWriter().print(e.getMessage());
					return mapping.findForward("failure");
			}
		} 
		public ActionForward saveHeaderData(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			try{
				MasterSubPanelTbl mspt	=	null;
				String subHead			=	"";
				Boolean flag	=	false;
				Boolean flag1	=	false;
				response.setContentType("text/html");
				PrintWriter out 	= 	response.getWriter();
				out.flush();
				
				if(request.getParameter("subHeader") !=null && !request.getParameter("subHeader").equals("")){
					mspt	=	new MasterSubPanelTbl();
					mspt.setDescription(request.getParameter("subHeader"));
					subHead	=	request.getParameter("subHeader");
					flag1	=	dao.getSubHeadingduplicate(subHead);
					
					if(!flag1){
						
						flag	=	util.save(mspt);
					}
					
				}
				
				if(flag){
					response.getWriter().print("success");
				}else{
					response.getWriter().print("failure");
				}
				if(!response.isCommitted()) {
					return mapping.findForward("success");
				} else {
					return null;
				}
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
				
		}	
	//Panel Creation 	
		
		public ActionForward savePanel(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
			
			MasterTestPanelTbl cssdbean	=	 new MasterTestPanelTbl();
			try{
				HttpSession session			=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	=	new java.util.Date(serverTime);
				cssdbean.setGeneratedDate(resultdate);
				cssdbean.setGeneratedBy(genBy);
				cssdbean.setGeneratedTime(resultdate);
				cssdbean.setUpdatedBy(null);
				cssdbean.setUpdatedDatetime(null);
				MsMatServiceHeaderSpTbl packMat	=	null;
				if(request.getParameter("packServiceId")!=null && !request.getParameter("packServiceId").equals("")){
					packMat			=	new MsMatServiceHeaderSpTbl();
					packMat.setMaterialServiceSpId(request.getParameter("packServiceId"));
					
				}
				cssdbean.setMsMatServiceHeaderSpTblByMaterialServicePanel(packMat);
				boolean checkFlag 	=	dao.panelCheckAvailable(cssdbean);
				if(checkFlag){
					request.setAttribute("status","Panel Already Created");
				}else{
					int lengthMat	=	0;
					if(request.getParameter("bomLength")!=null && !request.getParameter("bomLength").equals("")){
						lengthMat	=	Integer.parseInt(request.getParameter("bomLength"));
					}
					boolean saveFlag  = false;
					for (int i = 1; i <= lengthMat; i++) {
						MsMatServiceHeaderSpTbl cssdMat	=	new MsMatServiceHeaderSpTbl();
						if(request.getParameter("matId"+i)!=null && !request.getParameter("matId"+i).equals("")){
							cssdMat		=	new MsMatServiceHeaderSpTbl();
							cssdMat.setMaterialServiceSpId(request.getParameter("matId"+i));
						}
						if(request.getParameter("rank"+i)!=null && !request.getParameter("rank"+i).equals("")){
							cssdbean.setRank(Integer.parseInt(request.getParameter("rank"+i)));
						}
						if(request.getParameter("actFlag"+i)!=null && !request.getParameter("actFlag"+i).equals("")){
							cssdbean.setActiveFlag(Integer.parseInt(request.getParameter("actFlag"+i)));
						}
						cssdbean.setMsMatServiceHeaderSpTblByMaterialServiceTest(cssdMat);
						saveFlag	=	util.save(cssdbean);
					}
				
				     if(saveFlag){
						request.setAttribute("status","Panel Created Successfully");
						}else{
						request.setAttribute("status","Failed To Create Panel");
					}
				}
				
			}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("success");
		}
	
		public ActionForward updatePanel(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
			
			MasterTestPanelTbl cssdbean	=	null;
			
			try{
				
				HttpSession userSession		=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				Date generatedDate			=	null;
				Date generatedTime			=	null;
				String genertedBy			=	"";
				boolean updateFlag 			= 	false;
				if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
					generatedDate = new SimpleDateFormat("yyyy-MM-dd").parse(request.getParameter("genDate"));
				}
				if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
					generatedTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(request.getParameter("genTime"));
				}
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					genertedBy = request.getParameter("genBy");
				}
				int lengthMat	=	0;
				if(request.getParameter("bomLength")!=null && !request.getParameter("bomLength").equals("")){
					lengthMat	=	Integer.parseInt(request.getParameter("bomLength"));
				}
				MsMatServiceHeaderSpTbl packMat	=	null;
				if(request.getParameter("packServiceId")!=null && !request.getParameter("packServiceId").equals("")){
					packMat			=	new MsMatServiceHeaderSpTbl();
					packMat.setMaterialServiceSpId(request.getParameter("packServiceId"));
				}
				for (int i = 1; i <= lengthMat; i++) {
					cssdbean	=	new MasterTestPanelTbl();
					cssdbean.setMsMatServiceHeaderSpTblByMaterialServicePanel(packMat);
					cssdbean.setGeneratedDate(generatedDate);
					cssdbean.setGeneratedTime(generatedTime);
					cssdbean.setGeneratedBy(genertedBy);
					cssdbean.setUpdatedBy(genBy);
					cssdbean.setUpdatedDatetime(resultdate);
					
					MsMatServiceHeaderSpTbl cssdMat	=	new MsMatServiceHeaderSpTbl();
					if(request.getParameter("matId"+i)!=null && !request.getParameter("matId"+i).equals("")){
						cssdMat		=	new MsMatServiceHeaderSpTbl();
						cssdMat.setMaterialServiceSpId(request.getParameter("matId"+i));
					}
					cssdbean.setMsMatServiceHeaderSpTblByMaterialServiceTest(cssdMat);
					
					if(request.getParameter("bomid"+i)!=null && !request.getParameter("bomid"+i).equals("")){
						cssdbean.setTestPanelId(Integer.parseInt(request.getParameter("bomid"+i)));
					}
					if(request.getParameter("rank"+i)!=null && !request.getParameter("rank"+i).equals("")){
						cssdbean.setRank(Integer.parseInt(request.getParameter("rank"+i)));
					}
					if(request.getParameter("actFlag"+i)!=null && !request.getParameter("actFlag"+i).equals("")){
						cssdbean.setActiveFlag(Integer.parseInt(request.getParameter("actFlag"+i)));
					}
					
					if(cssdbean.getTestPanelId()!=null && !cssdbean.getTestPanelId().equals("")){
						updateFlag	=	util.update(cssdbean);
					}else{
						updateFlag	=	util.save(cssdbean);
					}
					
				}
				if(updateFlag){
					request.setAttribute("status","Test Panel Updated Successfully");
				}else{
					request.setAttribute("status","Failed To Update Test Panel");
				}
			}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
				
			}
			return mapping.findForward("success");
		}
		
		public ActionForward displayPanel(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			
			String materialServiceSpId							=	request.getParameter("materialServiceSpId");
			ArrayList arrayList =util.getTableDetailsOrderBy("MasterTestPanelTbl", "msMatServiceHeaderSpTblByMaterialServicePanel.materialServiceSpId",materialServiceSpId,"rank" );
			request.setAttribute("bomList", arrayList);
			request.setAttribute("buttonText",new String("update"));						
			return mapping.findForward("display");
		}

		public ActionForward searchPanel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
			Collection<MasterTestPanelTbl> cssdList		=	new ArrayList<MasterTestPanelTbl>();
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			EntityWithPageCount ep	=	dao.searchPanel(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
			cssdList			=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
			int iTotalRecords; // total number of records (unfiltered)
			int iTotalDisplayRecords; //value will be set when code filters patient by keyword
			JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
			iTotalRecords 			= 	ep.getPageCount();//list.size();
			iTotalDisplayRecords 	= 	ep.getPageCount();
			try {
					JsonObject jsonResponse = new JsonObject();			
					jsonResponse.addProperty("sEcho", sEcho);
					jsonResponse.addProperty("iTotalRecords", iTotalRecords);
					jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
					
					for(MasterTestPanelTbl c : cssdList){
						JsonArray row = new JsonArray();
						if(c.getMsMatServiceHeaderSpTblByMaterialServicePanel()!=null ){
							row.add(new JsonPrimitive(c.getMsMatServiceHeaderSpTblByMaterialServicePanel().getMaterialServiceSpId()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//row.add(new JsonPrimitive(c.getId()));
						if(c.getMsMatServiceHeaderSpTblByMaterialServicePanel()!=null ){
							row.add(new JsonPrimitive(c.getMsMatServiceHeaderSpTblByMaterialServicePanel().getMaterialDesc()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						// added new columns
						if(c.getGeneratedBy()!=null && !c.getGeneratedBy().equals("")){
							row.add(new JsonPrimitive(c.getGeneratedBy()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(c.getGeneratedTime()!=null){
							row.add(new JsonPrimitive(sdft.format((Date)c.getGeneratedTime())));
						}else{
							row.add(new JsonPrimitive(""));
						}if(c.getUpdatedBy()!=null && !c.getUpdatedBy().equals("")){
							row.add(new JsonPrimitive(c.getUpdatedBy()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						if(c.getUpdatedDatetime()!=null){
							row.add(new JsonPrimitive(sdft.format((Date)c.getUpdatedDatetime())));
						}else{
							row.add(new JsonPrimitive(""));
						}
						data.add(row);
					}
					jsonResponse.add("aaData", data);
					response.getWriter().print(jsonResponse.toString());
					response.setContentType("text/html");
				    PrintWriter out = response.getWriter();
				    out.flush();
				    if(!response.isCommitted())
				    	return mapping.findForward("success");
				    else
				    	return null;
			 } catch (JsonIOException e) {
				 util.printStackTraceMessage(e);
				 log.error(e);
					response.setContentType("text/html");
					response.getWriter().print(e.getMessage());
					return mapping.findForward("failure");
			}
		}
				
}