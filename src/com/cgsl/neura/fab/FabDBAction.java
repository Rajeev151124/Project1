package com.cgsl.neura.fab;

import java.io.PrintWriter;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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

import com.cgsl.neura.bean.FABIssueToLocationTbl;
import com.cgsl.neura.bean.FABLocationTbl;
import com.cgsl.neura.bean.FABRefillingTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

import org.hibernate.Session;

import com.cgsl.neura.login.HibernateUtil;

import org.hibernate.Query;

public class FabDBAction extends DispatchAction {	
	FabDAO dao     					=   new FabDAO();
	Utility	util							=	new Utility();
	org.apache.log4j.Logger log				=	Logger.getLogger(FabDBAction.class);
	SimpleDateFormat dateFormatter	=	new SimpleDateFormat("dd-MMM-yy");

	public ActionForward saveFAB(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: saveFAB Method :-----"+LoginUserInfo.getUserInfo(request));
		try {
			TokenProcessor tp					=	TokenProcessor.getInstance(); 
			MasterLocationTbl mlt =null;
			if(tp.isTokenValid(request,true)) {
				FABLocationTbl bean			=  	new FABLocationTbl();
				String fabNo="";
				if(request.getParameter("fabNo")!=null && !request.getParameter("fabNo").equals("")){
					fabNo=request.getParameter("fabNo");
				}
				String fabLocation="";
				if(request.getParameter("fabLocation")!=null && !request.getParameter("fabLocation").equals("")){
					fabLocation = request.getParameter("fabLocation");
				}
				if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
					mlt=new MasterLocationTbl();
					mlt.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(mlt);
				}
				boolean flag	=  	dao.checkAvailableFab(fabNo,fabLocation);
			
				HttpSession userSession		=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null ){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				bean.setGeneratedBy(genBy);
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setFabNo(fabNo);
				bean.setFabLocation(fabLocation.toUpperCase());
				bean.setGeneratedDate(resultdate);
				bean.setGeneratedBy(genBy);	
				
				if(flag) {
					boolean saveflag       	= 	util.save(bean);
					log.info("Location  Save Flag"+saveflag);
					if(saveflag) {
						request.setAttribute("status","FAB details saved successfully with FAB No : "+bean.getFabNo());
					}else{
						request.setAttribute("status","Failed to create FAB details ");
					}
				 }else{
					request.setAttribute("status","FAB No/FAB location already exist");
				 }	
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");	
	}
	public ActionForward searchFAB(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: searchFAB Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<FABLocationTbl> list		=	new ArrayList<FABLocationTbl>();
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		MasterLocationTbl mlt =null;
						Integer locId=0;
						if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locId=user.getMasterLocationTbl().getLocationId();
						}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(FABLocationTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				int i=1;
				row.add(new JsonPrimitive(i));
				if(l.getFabNo() != null && !l.getFabNo().equals("")) {
					row.add(new JsonPrimitive(l.getFabNo()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getFabLocation() != null && !l.getFabLocation().equals("")) {
					row.add(new JsonPrimitive(l.getFabLocation()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDate() != null) {
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy() != null && !l.getGeneratedBy().equals("")) {
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedDate() != null) {
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDate())));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy() != null && !l.getUpdatedBy().equals("")) {
					row.add(new JsonPrimitive(l.getUpdatedBy()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterLocationTbl()!=null ) {
					if(l.getMasterLocationTbl().getLocationId()!=null && !l.getMasterLocationTbl().getLocationId().equals("")){
					row.add(new JsonPrimitive(l.getMasterLocationTbl().getLocationDesc()));
					}else{
						row.add(new JsonPrimitive(""));
					}
				} else {
					row.add(new JsonPrimitive(""));
				}
				
				data.add(row);
				i++;
			}	
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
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
	public ActionForward displayFAB(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: displayFAB Method :-----"+LoginUserInfo.getUserInfo(request));
		String fabNo					=	 request.getParameter("fabNo");
		if(fabNo != null && fabNo != "") {
			ArrayList<FABLocationTbl> locList=	dao.displayFAB(fabNo);
			Iterator<FABLocationTbl> it	=	locList.iterator();
			while(it.hasNext()) {
				FABLocationTbl vo		=	(FABLocationTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","update");
			}
		}
		return mapping.findForward("display");
	}
	public ActionForward updateFAB(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: updateFAB Method :-----"+LoginUserInfo.getUserInfo(request));
		try{
			FABLocationTbl bean			   =  	new FABLocationTbl();
			String fabLocation="";
			String fabNo      ="";
			 TokenProcessor tp				   =	TokenProcessor.getInstance();
			 MasterLocationTbl mlt=null;
			 if(tp.isTokenValid(request,true)) {
				if(request.getParameter("fabLocation") != null && !request.getParameter("fabLocation").equals("")) {
					//bean.setFabLocation(request.getParameter("fabLocation").toUpperCase());
					fabLocation=request.getParameter("fabLocation");
				}
				if(request.getParameter("fabNo")!=null && !request.getParameter("fabLocation").equals("")){
					fabNo=request.getParameter("fabNo");
				}
				if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
					mlt=new MasterLocationTbl();
					mlt.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(mlt);
				}
				boolean flag	=  	dao.checkAvailableFabLoc(fabLocation);
				if(flag) {
					HttpSession userSession		=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy				=	user.getUserName()+"-";
					if(user.getEmpDetailsTbl()!=null ){
						genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
					}
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setFabNo(fabNo);
				    bean.setUpdatedBy(genBy);
				    bean.setUpdatedDate(resultdate);
				    FABLocationTbl f=(FABLocationTbl)util.getObject("FABLocationTbl", "fabNo", fabNo, 0, 0l);
				    if(f!=null){
				    bean.setGeneratedBy(f.getGeneratedBy());
				    bean.setGeneratedDate(f.getGeneratedDate());
				    }
				    String loc=fabLocation.toUpperCase();
				    bean.setFabLocation(loc);
			//		boolean saveFlag			=	dao.updateFabLocation(fabNo,fabLocation);
				    boolean saveFlag = util.update(bean);
					log.info("FAB Update Flag "+saveFlag);
					if(saveFlag) {
						request.setAttribute("status","FAB updated succesfully with FAB No : "+fabNo);
					}else{
						request.setAttribute("status","Failed to update FAB");
					}
				} else {
					//System.out.println("flag false block");
					request.setAttribute("status","FAB No/FAB location already exists");
				} 
				return mapping.findForward("failure");
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			     }
		}catch(Exception e){
             util.printStackTraceMessage(e);
             log.error(e);
		}
		return mapping.findForward("success");
	}

	public ActionForward saveFABIssueToLocation(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: saveFABIssueToLocation Method :-----"+LoginUserInfo.getUserInfo(request));
		try {
			TokenProcessor tp					=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
				FABIssueToLocationTbl bean			=  	new FABIssueToLocationTbl();
				FABLocationTbl f                    =   null;
				String fabNo="";
				String fabLocation="";
				String issuedBy="";
				Date issuedDateTime=null;
				String receivedBy="";
				Date receivedDateTime=null;
				if(request.getParameter("fabNo")!=null && !request.getParameter("fabNo").equals("")){
					fabNo=request.getParameter("fabNo");
					f    = new FABLocationTbl();
					f.setFabNo(fabNo);
					bean.setFabNo(f);
				}
				if(request.getParameter("fabLocation")!=null && !request.getParameter("fabLocation").equals("")){
					fabLocation = request.getParameter("fabLocation");
					bean.setFabLocation(fabLocation);
				}
				if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
					issuedBy = request.getParameter("loginBy");
					bean.setIssuedBy(issuedBy);
				}
				if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
					 issuedDateTime=(Date) util.convertStringToDateAndTimeFormat( request.getParameter("date"));
					 bean.setIssuedDate(issuedDateTime);
				}
				if(request.getParameter("receivedBy")!=null && !request.getParameter("receivedBy").equals("")){
					receivedBy = request.getParameter("receivedBy");
					bean.setReceivedBy(receivedBy);
				}
				if(request.getParameter("receiveddDate")!=null && !request.getParameter("receiveddDate").equals("")){
					receivedDateTime=(Date) util.convertStringToDateAndTimeFormat( request.getParameter("date"));
					bean.setReceivedDate(receivedDateTime);
				}
				if(bean!=null) {
					boolean saveflag       	= 	util.save(bean);
					log.info("Location  Save Flag"+saveflag);
					if(saveflag) {
						request.setAttribute("status","FAB issued successfully ");
					}else{
						request.setAttribute("status","Failed to issue FAB");
					}
				 }
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");	
	}
	
	public ActionForward fabRefilling(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info(	"-----: fabRefilling Method :-----");
		try{
			TokenProcessor tp					=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
			FABRefillingTbl sr                  = new FABRefillingTbl();
			int countrows							=	0;
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);

			FABLocationTbl fab=new FABLocationTbl();
			MsMatServiceHeaderSpTbl m=new MsMatServiceHeaderSpTbl();
			MasterStoreTbl ms=new MasterStoreTbl();
		    //Integer storeId                   = user.getMasterStoreTbl().getStoreId();
			Integer storeId                   = 0;
		    if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("") ){
		    	storeId	=	Integer.parseInt(request.getParameter("fromStore"));
		    }
		  
		    MasterLocationTbl mlt =null;
		    				Integer locId=0;
		    				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
		    				locId=user.getMasterLocationTbl().getLocationId();
		    				}
			SimpleDateFormat expiryDate				=	new SimpleDateFormat("dd-MM-yyyy");
				if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
					countrows	=	Integer.parseInt(request.getParameter("matTblLength"));
					String materialId="";
					String batchNo="";
					String expdate="";
					String matDesc=" ";
					for(int i=1;i<=countrows;i++){
						if(request.getParameter("check"+i)!=null && !request.getParameter("check"+i).equals("")){
							if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("") && request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("") && request.getParameter("materialName"+i)!=null && !request.getParameter("materialName"+i).equals("") && request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
								materialId=request.getParameter("materialName"+i);
								batchNo=request.getParameter("UOM"+i);
								 expdate=request.getParameter("expDate"+i);
								 matDesc=request.getParameter("materialDesc"+i);
								try{
								    m.setMaterialServiceSpId(materialId);
								    sr.setMaterialId(m);
								    if(matDesc!=null && !matDesc.equals("")){
								    sr.setMaterialDesc(matDesc);
								    }else{
								    	sr.setMaterialDesc(" ");
								    }
								    String fabNo=request.getParameter("fabNo");
								    fab.setFabNo(request.getParameter("fabNo"));
								    sr.setFabNo(fab);
								    ms.setStoreId(storeId);
								    sr.setFromStore(ms);
								    sr.setFabLocation(request.getParameter("fabLocation"));
				    				sr.setBatchNo(batchNo);
				    			    Date date1=expiryDate.parse(expdate);  
				    				sr.setExpiryDate(date1);
				    				sr.setRequiredQty(Integer.parseInt(request.getParameter("reqdQuant"+i)));
				    				sr.setGenDate(resultdate);
				    				sr.setGenBy(genBy);	
				    				if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null && user.getMasterLocationTbl()!=null && user!=null ){
										mlt=new MasterLocationTbl();
										mlt.setLocationId(locId);
										sr.setMasterLocationTbl(mlt);
									}
				    			    
				    				sr.setApproveFlag("0");
				    				sr.setDisApproveFlag("0");
				    			  // 	boolean f=false;
				    			//   f=	util.getFABList(fabNo);
				    			  // 	if(f){
				    			  // }else{
					    				boolean flag = util.save(sr);
					    				if(flag){
					    					 request.setAttribute("status","FAB refilling saved sucessfully");
					    				}else{
							    				   request.setAttribute("status","FAB refilling saved failed");

					    				}
				    			 //  }
								}catch(Exception e){
	                    			util.printStackTraceMessage(e);
	                    			log.error(e);
	                            }
							}
						}
					}
				}
			}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed to FAB refilling");
				log.error(e);
			}
		return mapping.findForward("success");
	}
	public Integer getTotalQty(String matId,String batchNo,Integer storeId,String expdate){
		log.info("-----: getTotalQty :-----");
		 
		
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		int ihbean	=	0;
		try {
			session.beginTransaction();
			Object obj								=	(Object)session.createQuery("select inv.quantity from InventoryBatchTbl inv where inv.msMatServiceHeaderSpTbl.materialServiceSpId='"+matId+"' and inv.batchNo='"+batchNo+"' and inv.masterStoreTbl.storeId='"+storeId+"' and trunc(inv.expDate)='"+expdate+"'").uniqueResult();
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
	public ActionForward searchFABRefilling(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		log.info("-----: searchFABRefilling Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		HttpSession session				=	request.getSession(false);
		UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		MasterLocationTbl mlt =null;
						Integer locId=0;
						if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
						locId=user.getMasterLocationTbl().getLocationId();
						}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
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
		EntityWithPageCount ep	=	dao.searchFABRefilling(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(Object[] ed : list) {
				JsonArray row 				= 	new JsonArray();
				int i=1;
				row.add(new JsonPrimitive(i));
				if(ed.length>0 && ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>1 && ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>2 && ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>3 && ed[3]!=null){
					row.add(new JsonPrimitive(sdf.format((Date)ed[3])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>4 && ed[4]!=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed.length>5 && ed[5]!=null){
					row.add(new JsonPrimitive(sdf.format((Date)ed[5])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
				i++;
			}	
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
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
	public ActionForward displayFABRefilling(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: displayFABRefilling Method :-----"+LoginUserInfo.getUserInfo(request));
		String fabNo					=	 request.getParameter("fabNo");

		if(fabNo != null && fabNo != "") {
			ArrayList<FABRefillingTbl> locList=	dao.displayFABRefilling(fabNo);
			Iterator<FABRefillingTbl> it	=	locList.iterator();
			while(it.hasNext()) {
				FABRefillingTbl vo		=	(FABRefillingTbl) it.next();
				request.setAttribute("formBean", vo);
				request.setAttribute("buttonText","Approve");
				request.setAttribute("locList",locList);

			}
		}
		return mapping.findForward("display");
	}
	public ActionForward updateFABRefilling(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info(	"-----: updateFABRefilling Method :-----");
		try{
			TokenProcessor tp					=	TokenProcessor.getInstance(); 
			if(tp.isTokenValid(request,true)) {
			FABRefillingTbl sr                  = new FABRefillingTbl();
			int countrows							=	0;
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);
            boolean flag=false;
			FABLocationTbl fab=new FABLocationTbl();
			MsMatServiceHeaderSpTbl m=new MsMatServiceHeaderSpTbl();
			MasterStoreTbl ms=new MasterStoreTbl();
		    //Integer storeId                   = user.getMasterStoreTbl().getStoreId();
			Integer storeId                   = 0;
		    if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("") ){
		    	storeId	=	Integer.parseInt(request.getParameter("fromStore"));
		    }
			SimpleDateFormat expiryDate				=	new SimpleDateFormat("dd-MMM-yyyy");
				if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
					countrows	=	Integer.parseInt(request.getParameter("matTblLength"));
				}
					String materialId="";
					String batchNo="";
					String expdate="";
					boolean flag1=false;
					Integer totalOrderQty=0;
					for(int i=1;i<=countrows;i++){
						if(request.getParameter("check"+i)!=null && !request.getParameter("check"+i).equals("")){
							if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("") && request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("") && request.getParameter("materialName"+i)!=null && !request.getParameter("materialName"+i).equals("") && request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
								materialId=request.getParameter("materialName"+i);
								batchNo=request.getParameter("UOM"+i);
								//expdate=dateFormatter.format(request.getParameter("expDate"+i).toString());
								SimpleDateFormat  sdf1  = new SimpleDateFormat("dd-MMM-yyyy"); 
								SimpleDateFormat  sdf2  = new SimpleDateFormat("dd-MMM-yyyy");
								SimpleDateFormat  sdf3  = new SimpleDateFormat("dd-MM-yyyy");
								if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
									//expdate                 =  bean.getExpDate();
									Date dateInti = sdf3.parse(request.getParameter("expDate"+i));
									String dateInti1 = sdf2.format(dateInti);
									Date expDate1            =  sdf2.parse(dateInti1);
									expdate            =  sdf1.format(expDate1);									         										          
								}
								
								Session session1			= 	HibernateUtil.getSessionFactory().openSession();
								try{
								session1.beginTransaction();
							  	 Query query =null;
							   	 if(materialId!=null && batchNo!=null && storeId!=null && expdate!=null){
				                  totalOrderQty		=	getTotalQty(materialId,batchNo,storeId,expdate);
							   	 }
				    			 if(totalOrderQty!=null){
				    				 totalOrderQty=totalOrderQty-Integer.parseInt(request.getParameter("reqdQuant"+i));
				    			  }
								    if(totalOrderQty!=null && totalOrderQty>=0){
				    				  query = session1.createSQLQuery("update inventory_batch_tbl set quantity='"+totalOrderQty+"' where material_service_sp_id ='"+request.getParameter("materialName"+i)+"' and batch_no='"+request.getParameter("UOM"+i)+"' and store_id='"+storeId+"' and trunc(exp_date)='"+expdate+"'");
				    				  query.executeUpdate();
					    				 session1.getTransaction().commit();
					    				 request.setAttribute("status","Quantity updated sucessfully");
					    				 flag=true;
								    }
								    if(flag){
								    m.setMaterialServiceSpId(materialId);
								    sr.setMaterialId(m);
								    sr.setMaterialDesc(request.getParameter("materialDesc"+i));
								    fab.setFabNo(request.getParameter("fabNo"));
								    sr.setFabNo(fab);
								    ms.setStoreId(storeId);
								    sr.setFromStore(ms);
								    sr.setFabLocation(request.getParameter("fabLocation"));
				    				sr.setBatchNo(batchNo);
				    			    Date date1=expiryDate.parse(expdate);  
				    				sr.setExpiryDate(date1);
				    				sr.setRequiredQty(Integer.parseInt(request.getParameter("reqdQuant"+i)));
				    				sr.setGenDate(resultdate);
				    				sr.setGenBy(genBy);	
				    				sr.setApproveFlag("1");
				    				sr.setDisApproveFlag("0");
				    				FABRefillingTbl r=(FABRefillingTbl)util.getObject("FABRefillingTbl", "fabRefillingId",request.getParameter("refillingId"+i), 0, 0l);
				    				if(r!=null){
				    				  sr.setFabRefillingId(Integer.parseInt(request.getParameter("refillingId"+i)));
				    				  sr.setUpdateBy(genBy);
				    				  sr.setUpdatedDate(resultdate);
				    			     	 flag1 = util.update(sr);
				    				}else{
					    				 flag1 = util.save(sr);
				    				}
				    				if(flag1){
				    					 request.setAttribute("status","FAB refilling approved sucessfully");
				    				}
								    }else{
								    	request.setAttribute("status","FAB refilling approve failed");
								    }
								}catch(Exception e){
	                    			util.printStackTraceMessage(e);
	                    			log.error(e);
	                    			session1.getTransaction().rollback();
	                            }
			                    finally{
			                    	if(session1.isOpen())
			                    	{
			            				session1.close();
			            			}
			                    }
							}
						} else {
		    				FABRefillingTbl r=(FABRefillingTbl)util.getObject("FABRefillingTbl", "fabRefillingId",request.getParameter("refillingId"+i), 0, 0l);
		    				if(r!=null){
			    				    sr.setFabRefillingId(Integer.parseInt(request.getParameter("refillingId"+i)));
				    				sr.setApproveFlag("1");
				    				sr.setDisApproveFlag("1");
			    				  sr.setUpdateBy(genBy);
			    				  sr.setUpdatedDate(resultdate);
			    			     	 flag1 = util.update(sr);
			    				}
						}
					}
			}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed to approve");
				log.error(e);
			}
		return mapping.findForward("success");
	}
}
