package com.cgsl.neura.administration;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterPricingMatrixItemTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.PackageGroupTestTbl;
import com.cgsl.neura.clinical.LabRadiologyXmlCreator;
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
public class LaboratoryWorkListDBAction extends DispatchAction {
	org.apache.log4j.Logger log		=	Logger.getLogger(LaboratoryWorkListDBAction.class);
	LaboratoryWorkListDAO  dao  	= 	new LaboratoryWorkListDAO();
	Utility	util					=	Utility.getInstance();
	SimpleDateFormat sdf 			= 	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdf2 			= 	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfT			=	new SimpleDateFormat("dd/MM/yyyy hh:mma");
	LabRadiologyXmlCreator   xdao	=	new LabRadiologyXmlCreator();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */

	public ActionForward collectSample(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		ArrayList<PackageGroupTestTbl> list	=	null;
		Hashtable	ht		=	new Hashtable();
		String redirect		=	"";
		String msg		=	"";
		String msg1 = "";
		try{
			ArrayList<PackageGroupTestTbl> labList	=	null;	
			String episodeId	=	request.getParameter("episodeId");
			String patientId	=	request.getParameter("patientId");
			String orderId		=	request.getParameter("orderId");
			try{ //here we need try dont delete 
				ArrayList<EpisodeServiceRenderedTbl> detailedList	= getDetailedList(episodeId,orderId);
				request.setAttribute("detailedList", detailedList);
				for (EpisodeServiceRenderedTbl ep : detailedList) {
					String paramTestCheck = xdao.getLabTestParamAssignList(ep.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
					if(paramTestCheck!=null && !paramTestCheck.equalsIgnoreCase("DONE")){
						if(msg.equals("")){
							msg = paramTestCheck;
						}else{
							msg = msg+"</br> "+paramTestCheck;
						}
					}
				}
				if(!msg.equals("")){
					msg1 = "Test and Parameter Assignment Not Done for following Service(s) :</br>"+msg; 
					request.setAttribute("status",msg1);
					return mapping.findForward("failure");
				}
			}catch(Exception e){
				e.printStackTrace();
				log.error(e);
			}
			
			list	=	dao.getPendingOrderList(episodeId,patientId,orderId);
			if(list!=null && list.size()>0){
				for (PackageGroupTestTbl pgtt : list) {
					if(pgtt.getMasterContainerTypeTbl()!=null){
						if(ht.containsKey(pgtt.getMasterContainerTypeTbl().getContainerTypeId())){
						} else {
							ht.put(pgtt.getMasterContainerTypeTbl().getContainerTypeId(),pgtt);
						}
					}else {
						ArrayList<MasterTestTbl> grpList2	=	(ArrayList<MasterTestTbl>)util.tableDetailsList("MasterTestTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", pgtt.getMsMatServiceHeaderSpTblByMsTestId().getMaterialServiceSpId(),"","","","");
						if(grpList2!=null && grpList2.size()>0){
							Iterator<MasterTestTbl> iii	=	grpList2.iterator();
							while(iii.hasNext()){
								MasterTestTbl	mtt=	(MasterTestTbl)iii.next();
								if(mtt.getMasterContainerTypeTbl()!=null){
									boolean  packGrpTestFlag	=	dao.updateContainerInPackGrpTestTbl(pgtt.getPackageGroupTestId(), mtt.getMasterContainerTypeTbl().getContainerTypeId());
									if(packGrpTestFlag){
										if(ht.containsKey(mtt.getMasterContainerTypeTbl().getContainerTypeId())){
										} else {
											pgtt.setMasterContainerTypeTbl(mtt.getMasterContainerTypeTbl());
											ht.put(pgtt.getMasterContainerTypeTbl().getContainerTypeId(),pgtt);
										}
									}
								}else{
									if(pgtt.getMsMatServiceHeaderSpTblByMsGroupId()!=null)
										request.setAttribute("status","Container details not mapped to below service: "+pgtt.getMsMatServiceHeaderSpTblByMsGroupId().getMaterialDesc());
									else if(pgtt.getMsMatServiceHeaderSpTblByMsTestId()!=null)
										request.setAttribute("status","Container details not mapped to below service: "+pgtt.getMsMatServiceHeaderSpTblByMsTestId().getMaterialDesc());
									else if(pgtt.getMsMatServiceHeaderSpTblByMsPanelId()!=null)
										request.setAttribute("status","Container details not mapped to below service: "+pgtt.getMsMatServiceHeaderSpTblByMsPanelId().getMaterialDesc());
									else
										request.setAttribute("status","Container details not mapped to service");
									return mapping.findForward("failure");
								}
							}
						}else{
							request.setAttribute("status",pgtt.getMsMatServiceHeaderSpTblByMsTestId().getMaterialDesc()+" Configuration Not Clear ");
							return mapping.findForward("failure");
						}
					}
				}
			
			}else {
				request.setAttribute("status","Container Details Not Mapped,Transaction Failed");
				return mapping.findForward("failure");
			}
			if(ht!=null && ht.size()>0){
					labList		= new ArrayList<PackageGroupTestTbl>(ht.values());		
			}
			
			request.setAttribute("labList", labList);
			if(patientId!=null && !patientId.equalsIgnoreCase("")){
				redirect		=	"sampleCollect";
			}else{
				redirect		=	"failure";
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward(redirect);
	}
	
	private ArrayList<EpisodeServiceRenderedTbl> getDetailedList(String episodeId, String orderId) {
		
		ArrayList<EpisodeServiceRenderedTbl> list	=	new ArrayList<EpisodeServiceRenderedTbl>();
		Session session  	=	HibernateUtil.getSessionFactory().openSession();	
		try{
			session.beginTransaction();
			StringBuffer qry	=	new StringBuffer("from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.masterMaterialGroupSpTbl.materialGroupSpId='29' and e.orderId='"+orderId+"' and e.deleteFlag='1' ");
			list				=	(ArrayList<EpisodeServiceRenderedTbl>)session.createQuery(qry.toString()).list();
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		return list;
	}
	
	/**
	 * To Search opd
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward searchOpd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchOpd(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		  final String sortDirec = param.sSortDirection;
		    final int sorIndex =  param.iSortColumnIndex;
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			int k=1;
			for(Object[] ed : list) {
				//type of the test
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(k));
				//patient Id
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				String patName="";
				if(ed[1]!=null){
					patName=ed[1].toString();
				}
				if(ed[12]!=null){
					if(patName.equalsIgnoreCase("")){
						patName=ed[12].toString();
					}else{
						patName=patName+" "+ed[12].toString();
					}
				}
				if(ed[2]!=null){
					if(patName.equalsIgnoreCase("")){
						patName=ed[2].toString();
					}else{
						patName=patName+" "+ed[2].toString();
					}
				}
				row.add(new JsonPrimitive(patName));
				//patient gender
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient age
				if(ed[4]!=null){
					String age = util.convertDatetoAge(sdf2.format(ed[4]));
					int age3=0;
					int age4=0;
					int age5=0;
					if(age.contains("Yrs")){
						String age2[]= age.split("Yrs");
						age3=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age3+"Yrs"));
					}else if(age.contains("Yr")){
						String age2[]= age.split("Yr");
						age3=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age3+"Yr"));
				    }else if(age.contains("Mons")){
						String age2[]= age.split("Mons");
						age4=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age4+"Mons"));
					}else if(age.contains("Mon")){
						String age2[]= age.split("Mon");
						age4=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age4+"Mon"));
					}else if(age.contains("Days")){
						String age2[]= age.split("Days");
						age5=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age5+"Days"));
					}else if(age.contains("Day")){
						String age2[]= age.split("Day");
						age5=Integer.parseInt(age2[0].trim());
						row.add(new JsonPrimitive(age5+"Day"));
					}else{
						row.add(new JsonPrimitive(""));
					}
				}else{
					row.add(new JsonPrimitive(""));
				}
				//episode id
				String episodeId="";
				if(ed[5] !=null){
					episodeId = ed[5].toString();
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//order id
				if(ed[6] !=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed[10] != null) {
					row.add(new JsonPrimitive(ed[10].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Type
				if(ed[7] != null) {
					EpisodeDetailsTbl episode = (EpisodeDetailsTbl) util.getObject("EpisodeDetailsTbl", "episodeId", episodeId, 0, 0);
					String doctorName = "";
					if(episode != null && episode.getEmpDetailsTbl()!=null){
						if(episode.getEmpDetailsTbl().getMasterTitleTbl()!=null && episode.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
							doctorName = episode.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
						}if(episode.getEmpDetailsTbl().getFirstName()!=null){
							doctorName = doctorName+" "+episode.getEmpDetailsTbl().getFirstName();
						}if(episode.getEmpDetailsTbl().getMiddleName()!=null){
							doctorName = doctorName+" "+episode.getEmpDetailsTbl().getMiddleName();
						}if(episode.getEmpDetailsTbl().getLastName()!=null){
							doctorName = doctorName+" "+episode.getEmpDetailsTbl().getLastName();
						}
					}
					row.add(new JsonPrimitive(doctorName));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode generated Time
				if(ed[8] != null) {
					row.add(new JsonPrimitive(sdfT.format((Date)ed[8])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed[9]!=null && !ed[9].toString().equalsIgnoreCase("")){
						row.add(new JsonPrimitive(ed[9].toString()));
				}else{
					row.add(new JsonPrimitive("0"));
				}
				String patCategoryId="",billingType="";
				Integer rateTypeId=0;
				EpisodePayerPlanTbl eppt = (EpisodePayerPlanTbl)util.getObjectWithTwoConditions("EpisodePayerPlanTbl", "episodeDetailsTbl.episodeId",episodeId, "activePayer", "1");
				if(eppt!=null && eppt.getMasterRateTypeTbl()!=null &&eppt.getMasterRateTypeTbl().getRateTypeId()!=null) {
					rateTypeId = eppt.getMasterRateTypeTbl().getRateTypeId();
				}
				if(ed[11]!=null && !ed[11].toString().equalsIgnoreCase("")){
					patCategoryId = ed[11].toString();
					MasterPricingMatrixItemTbl mpmi =(MasterPricingMatrixItemTbl)util.getObjectWithThreeConditions("MasterPricingMatrixItemTbl", "masterMaterialGroupSpTbl.materialGroupSpId", "29", "masterPricingMatrixHeaderTbl.masterPatientcategoryTbl.patientCategoryId", patCategoryId, "masterPricingMatrixHeaderTbl.masterRateTypeTbl.rateTypeId",rateTypeId.toString());
			        if(mpmi!=null && mpmi.getBillingType()!=null) {
			        	billingType = mpmi.getBillingType();
			        }
				}
				if(billingType!=null && !billingType.equals("") && billingType.equals("On Payment")) {
					row.add(new JsonPrimitive("1"));
				}else if(billingType!=null && !billingType.equals("") && billingType.equals("Free of Cost")){
					row.add(new JsonPrimitive("0"));
				}else{
					row.add(new JsonPrimitive("1"));
				}
				/*if(ed[12]!=null && !ed[12].toString().equalsIgnoreCase("")){
					row.add(new JsonPrimitive(ed[12].toString()));
				}else{
					row.add(new JsonPrimitive("0"));
				}*/
				data.add(row);
				k++;
			}
			if (sorIndex == 0){
				List<JsonArray> jsonObjects = new ArrayList<JsonArray>();
				
				for(int inc=0;inc<data.size();inc++){
					JsonArray data1 = data.getAsJsonArray().get(inc).getAsJsonArray();
					jsonObjects.add(data1);	
				}
				Collections.sort(jsonObjects, new Comparator<JsonArray>(){
					
					public int compare(JsonArray a,  JsonArray b){	
						Integer parseInAt = Integer.parseInt(a.getAsJsonArray().get(0).toString());
						Integer parseIntB = Integer.parseInt(b.getAsJsonArray().get(0).toString());
						
						if(sortDirec.equals("asc")){
							
							return parseInAt.compareTo(parseIntB);	
						}
						if(sortDirec.equals("desc")){
							return parseIntB.compareTo(parseInAt);
						}
						return 0;
					}
				});
				JsonArray sortedData = new JsonArray();		
				for(JsonArray sortedEl:jsonObjects){
					sortedData.add(sortedEl);
				}
				jsonResponse.add("aaData", sortedData);
			}else{
				jsonResponse.add("aaData", data);
			}
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * To Search Episode
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward searchIpdEmgDac(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchIpdEmgDac(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		 final String sortDirec = param.sSortDirection;
		 final int sorIndex =  param.iSortColumnIndex;

		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			int k=1;
			for(Object[] ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(k));//sno
				//patient Id
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				String patName="";
				if(ed[1]!=null){
					patName=ed[1].toString();
				}
				if(ed[12]!=null){
					if(patName.equalsIgnoreCase("")){
						patName=ed[12].toString();
					}else{
						patName=patName+" "+ed[12].toString();
					}
				}
				if(ed[2]!=null){
					if(patName.equalsIgnoreCase("")){
						patName=ed[2].toString();
					}else{
						patName=patName+" "+ed[2].toString();
					}
				}
				row.add(new JsonPrimitive(patName));
				//patient gender
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient age
				if(ed[4]!=null){
					String str = util.convertDatetoAge(sdf2.format((Date)ed[4]));
					if(str!=null && !str.equals("") && str.contains("Yr")){
						String[] splited = str.split("Yr");//Split the string by spaces
						if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
							row.add(new JsonPrimitive(splited[0]+" Yrs"));
						}else {
							row.add(new JsonPrimitive("0 yrs"));
						}
					}else {
						row.add(new JsonPrimitive("0 yrs"));
					}
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				//episode id
				String episodeId="";
				if(ed[5] !=null){
					episodeId = ed[5].toString();
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//order id
				if(ed[6] !=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed[10] != null) {
					row.add(new JsonPrimitive(ed[10].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode Type
				if(ed[7] != null) {
					EpisodeDetailsTbl episode = (EpisodeDetailsTbl) util.getObject("EpisodeDetailsTbl", "episodeId", episodeId, 0, 0);
					String doctorName = "";
					if(episode != null && episode.getEmpDetailsTbl()!=null){
						if(episode.getEmpDetailsTbl().getMasterTitleTbl()!=null && episode.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
							doctorName = episode.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
						}if(episode.getEmpDetailsTbl().getFirstName()!=null){
							doctorName = doctorName+" "+episode.getEmpDetailsTbl().getFirstName();
						}if(episode.getEmpDetailsTbl().getMiddleName()!=null){
							doctorName = doctorName+" "+episode.getEmpDetailsTbl().getMiddleName();
						}if(episode.getEmpDetailsTbl().getLastName()!=null){
							doctorName = doctorName+" "+episode.getEmpDetailsTbl().getLastName();
						}
					}
					row.add(new JsonPrimitive(doctorName));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Episode generated Time
				if(ed[8] != null) {
					row.add(new JsonPrimitive(sdfT.format((Date)ed[8])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed[9]!=null && !ed[9].equals("")){
					row.add(new JsonPrimitive(ed[9].toString()));
				}else{
					row.add(new JsonPrimitive("0"));
				}
				String patCategoryId="",billingType="";
				Integer rateTypeId=0;
				EpisodePayerPlanTbl eppt = (EpisodePayerPlanTbl)util.getObjectWithTwoConditions("EpisodePayerPlanTbl", "episodeDetailsTbl.episodeId",episodeId, "activePayer", "1");
				if(eppt!=null && eppt.getMasterRateTypeTbl()!=null &&eppt.getMasterRateTypeTbl().getRateTypeId()!=null) {
					rateTypeId = eppt.getMasterRateTypeTbl().getRateTypeId();
				}
				if(ed[11]!=null && !ed[11].toString().equalsIgnoreCase("")){
					patCategoryId = ed[11].toString();
					MasterPricingMatrixItemTbl mpmi =(MasterPricingMatrixItemTbl)util.getObjectWithThreeConditions("MasterPricingMatrixItemTbl", "masterMaterialGroupSpTbl.materialGroupSpId", "29", "masterPricingMatrixHeaderTbl.masterPatientcategoryTbl.patientCategoryId", patCategoryId, "masterPricingMatrixHeaderTbl.masterRateTypeTbl.rateTypeId",rateTypeId.toString());
			        if(mpmi!=null && mpmi.getBillingType()!=null) {
			        	billingType = mpmi.getBillingType();
			        }
				}
				if(billingType!=null && !billingType.equals("") && billingType.equals("On Payment")) {
					row.add(new JsonPrimitive("1"));
				}else if(billingType!=null && !billingType.equals("") && billingType.equals("Free of Cost")){
					row.add(new JsonPrimitive("0"));
				}else{
					row.add(new JsonPrimitive("1"));
				}
				/*if(ed[12]!=null && !ed[12].toString().equalsIgnoreCase("")){
					row.add(new JsonPrimitive(ed[12].toString()));
				}else{
					row.add(new JsonPrimitive("0"));
				}*/
				data.add(row);
				k++;
			}
			
			if (sorIndex == 0){
				List<JsonArray> jsonObjects = new ArrayList<JsonArray>();
				
				for(int inc=0;inc<data.size();inc++){
					JsonArray data1 = data.getAsJsonArray().get(inc).getAsJsonArray();
					jsonObjects.add(data1);	
				}
				Collections.sort(jsonObjects, new Comparator<JsonArray>(){
					
					public int compare(JsonArray a,  JsonArray b){	
						Integer parseInAt = Integer.parseInt(a.getAsJsonArray().get(0).toString());
						Integer parseIntB = Integer.parseInt(b.getAsJsonArray().get(0).toString());
						
						if(sortDirec.equals("asc")){
							
							return parseInAt.compareTo(parseIntB);	
						}
						if(sortDirec.equals("desc")){
							return parseIntB.compareTo(parseInAt);
						}
						return 0;
					}
				});
				JsonArray sortedData = new JsonArray();		
				for(JsonArray sortedEl:jsonObjects){
					sortedData.add(sortedEl);
				}
				jsonResponse.add("aaData", sortedData);
			}else{
				jsonResponse.add("aaData", data);
			}
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	
	public ActionForward getLabStatusValues(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			return mapping.findForward("success");
		}catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
		
	}
	/**
	 * To Search Sample Collection
	 * @param mapping ActionMapping
	 * @param form ActionForm
	 * @param request HttpServletRequest
	 * @param response HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward searchSampleCollected(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchSampleCollected(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			int k=1;
			for(Object[] ed : list) {
				//type of the test
				JsonArray row 	= 	new JsonArray();
				//patient Id
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				String patName="";
				if(ed[1]!=null){
					patName=ed[1].toString();
				}
				if(ed[2]!=null){
					if(patName.equalsIgnoreCase("")){
						patName=ed[2].toString();
					}else{
						patName=patName+" "+ed[2].toString();
					}
				}
				row.add(new JsonPrimitive(patName));
				//patient gender
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient age
				if(ed[4]!=null){
					String str = util.convertDatetoAge(sdf2.format((Date)ed[4]));
					if(str!=null && !str.equals("") && str.contains("Yr")){
						String[] splited = str.split("Yr");//Split the string by spaces
						if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
							row.add(new JsonPrimitive(splited[0]+" Yrs"));
						}else {
							row.add(new JsonPrimitive("0 yrs"));
						}
					}else {
						row.add(new JsonPrimitive("0 yrs"));
					}
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				//episode id
				String episodeId="";
				if(ed[5] !=null){
					episodeId =  ed[5].toString();
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//order id
				if(ed[6] !=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//pat category
				if(ed[9]!=null && !ed[9].toString().equalsIgnoreCase("")){
					row.add(new JsonPrimitive(ed[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Sample collected time
				if(ed[7] != null) {
					row.add(new JsonPrimitive(sdfT.format((Date)ed[7])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed[8]!=null && !ed[8].toString().equalsIgnoreCase("")){
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				String patCategoryId="",billingType="";
				Integer rateTypeId=0;
				EpisodePayerPlanTbl eppt = (EpisodePayerPlanTbl)util.getObjectWithTwoConditions("EpisodePayerPlanTbl", "episodeDetailsTbl.episodeId",episodeId, "activePayer", "1");
				if(eppt!=null && eppt.getMasterRateTypeTbl()!=null &&eppt.getMasterRateTypeTbl().getRateTypeId()!=null) {
					rateTypeId = eppt.getMasterRateTypeTbl().getRateTypeId();
				}
				if(ed[10]!=null && !ed[10].toString().equalsIgnoreCase("")){
					patCategoryId = ed[10].toString();
					MasterPricingMatrixItemTbl mpmi =(MasterPricingMatrixItemTbl)util.getObjectWithThreeConditions("MasterPricingMatrixItemTbl", "masterMaterialGroupSpTbl.materialGroupSpId", "29", "masterPricingMatrixHeaderTbl.masterPatientcategoryTbl.patientCategoryId", patCategoryId,"masterPricingMatrixHeaderTbl.masterRateTypeTbl.rateTypeId",rateTypeId.toString());
			        if(mpmi!=null && mpmi.getBillingType()!=null) {
			        	billingType = mpmi.getBillingType();
			        }
				}
				if(billingType!=null && !billingType.equals("") && billingType.equals("On Payment")) {
					row.add(new JsonPrimitive("1"));
				}else if(billingType!=null && !billingType.equals("") && billingType.equals("Free of Cost")){
					row.add(new JsonPrimitive("0"));
				}else{
					row.add(new JsonPrimitive("1"));
				}
				data.add(row);
				k++;
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	//Newly added for Lab HistopathologyWL
	public ActionForward searchLabHistoWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchHistoWL(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			int k=1;
			for(Object[] ed : list) {
				//type of the test
				JsonArray row 	= 	new JsonArray();

				ArrayList<Object[]> threeColumns			=	new ArrayList<Object[]>();
				threeColumns          =   util.getThreeColumnsFromLabSampleMcTbl(ed[3].toString(), ed[4].toString(), ed[5].toString());
				String sampleId = "";
				String barCodeId = "";
				String status = "";
				for(Object[] ed1 : threeColumns) {
					if(ed1[0]!=null)
						sampleId = ed1[0].toString();
					if(ed1[1]!=null)
						barCodeId = ed1[1].toString();
					if(ed1[2]!=null)
						status = ed1[2].toString();
				}
				//sampleID
				if(sampleId!=null){
					row.add(new JsonPrimitive(sampleId));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Id
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				String patName="";
				if(ed[1]!=null){
					patName=ed[1].toString();
				}
				if(ed[8]!=null){
					if(patName.equalsIgnoreCase("")){
						patName=ed[8].toString();
					}else{
						patName=patName+" "+ed[8].toString();
					}
				}
				if(ed[2]!=null){
					if(patName.equalsIgnoreCase("")){
						patName=ed[2].toString();
					}else{
						patName=patName+" "+ed[2].toString();
					}
				}
				row.add(new JsonPrimitive(patName));
				//episode id
				if(ed[3] !=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//order id
				if(ed[4] !=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// barcode id
				if(barCodeId != null) {
					row.add(new JsonPrimitive(barCodeId));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//service name
				if(ed[5] != null) {
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Generated Date
				if(ed[6] != null) {
					row.add(new JsonPrimitive(sdfT.format((Date)ed[6])));
				}else{
					row.add(new JsonPrimitive(""));
				}
			     row.add(new JsonPrimitive("Acknowledged"));
			    // PStatus
			    if(status != null) {
					row.add(new JsonPrimitive(status));
				}else{
					row.add(new JsonPrimitive(""));
				}
			    //service id
			    if(ed[7] != null) {
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
			     
				data.add(row);
				k++;
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchSampleAck(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		//EntityWithPageCount ep	=	dao.searchSampleCollected(patientID, episodeID, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		EntityWithPageCount ep	=	dao.searchSampleAck(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse = 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			int k=1;
			for(Object[] ed : list) {
				//type of the test
				JsonArray row 	= 	new JsonArray();
				//patient Id
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient Name
				String patName="";
				if(ed[1]!=null){
					patName=ed[1].toString();
				}
				if(ed[2]!=null){
					if(patName.equalsIgnoreCase("")){
						patName=ed[2].toString();
					}else{
						patName=patName+" "+ed[2].toString();
					}
				}
				row.add(new JsonPrimitive(patName));
				//patient gender
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//patient age
				if(ed[4]!=null){
					String str = util.convertDatetoAge(sdf2.format((Date)ed[4]));
					if(str!=null && !str.equals("") && str.contains("Yr")){
						String[] splited = str.split("Yr");//Split the string by spaces
						if(splited.length>0 &&  splited[0].trim()!=null && !splited[0].trim().equals("") ){
							row.add(new JsonPrimitive(splited[0]+" Yrs"));
						}else {
							row.add(new JsonPrimitive("0 yrs"));
						}
					}else {
						row.add(new JsonPrimitive("0 yrs"));
					}
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				//episode id
				String episodeId="";
				if(ed[5] !=null){
					episodeId = ed[5].toString();
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//order id
				if(ed[6] !=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//pat category
				
				if(ed[9]!=null && !ed[9].toString().equalsIgnoreCase("")){
					row.add(new JsonPrimitive(ed[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				// Sample collected time
				if(ed[7] != null) {
					row.add(new JsonPrimitive(sdfT.format((Date)ed[7])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed[8]!=null && !ed[8].toString().equalsIgnoreCase("")){
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				String patCategoryId="",billingType="";
				Integer rateTypeId=0;
				EpisodePayerPlanTbl eppt = (EpisodePayerPlanTbl)util.getObjectWithTwoConditions("EpisodePayerPlanTbl", "episodeDetailsTbl.episodeId",episodeId, "activePayer", "1");
				if(eppt!=null && eppt.getMasterRateTypeTbl()!=null &&eppt.getMasterRateTypeTbl().getRateTypeId()!=null) {
					rateTypeId = eppt.getMasterRateTypeTbl().getRateTypeId();
				}
				if(ed[10]!=null && !ed[10].toString().equalsIgnoreCase("")){
					patCategoryId = ed[10].toString();
					MasterPricingMatrixItemTbl mpmi =(MasterPricingMatrixItemTbl)util.getObjectWithThreeConditions("MasterPricingMatrixItemTbl", "masterMaterialGroupSpTbl.materialGroupSpId", "29", "masterPricingMatrixHeaderTbl.masterPatientcategoryTbl.patientCategoryId", patCategoryId, "masterPricingMatrixHeaderTbl.masterRateTypeTbl.rateTypeId",rateTypeId.toString());
			        if(mpmi!=null && mpmi.getBillingType()!=null) {
			        	billingType = mpmi.getBillingType();
			        }
				}
				if(billingType!=null && !billingType.equals("") && billingType.equals("On Payment")) {
					row.add(new JsonPrimitive("1"));
				}else if(billingType!=null && !billingType.equals("") && billingType.equals("Free of Cost")){
					row.add(new JsonPrimitive("0"));
				}else{
					row.add(new JsonPrimitive("1"));
				}
				data.add(row);
				k++;
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 	= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()) {
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		} catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
}