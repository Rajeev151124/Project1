package com.cgsl.neura.master;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.HousekeepingProcessTbl;
import com.cgsl.neura.bean.LaundryInventoryTbl;
import com.cgsl.neura.bean.LaundryRequestItemTbl;
import com.cgsl.neura.bean.LaundryRequestTbl;
import com.cgsl.neura.bean.MasterBedTbl;
import com.cgsl.neura.bean.MasterHousekeepingMaintanceItemTbl;
import com.cgsl.neura.bean.MasterLaundryItemTbl;
import com.cgsl.neura.bean.MasterLaundrySetTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","unlikely-arg-type"})
public class HouseKeepingWorkListDBAction extends DispatchAction {
	org.apache.log4j.Logger log		=	Logger.getLogger(HouseKeepingWorkListDBAction.class);
	Utility	util					=	Utility.getInstance();
	SimpleDateFormat sdf 			= 	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdf2 			= 	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfT			=	new SimpleDateFormat("dd/MM/yyyy hh:mm");
	SimpleDateFormat sdf1 			= 	new SimpleDateFormat("dd-MM-yyyy");
	HouseKeepingWorkListDAO dao		=new HouseKeepingWorkListDAO();
	
	
	public ActionForward searchHouseKeepingWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		String floorId1			=  request.getParameter("floorId"); 
		
		
		Date fromDate			=	null;
		Date toDate				=	null;
		String floorId          =   null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(floorId1 != null && !floorId1.equals("")) {
			floorId				=	floorId1;
		}
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		EntityWithPageCount ep	=	dao.searchBedMaintenenceDetails1(fromDate, toDate, floorId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
				row.add(new JsonPrimitive(k));
				//Bed Id
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Bed Name
				if(ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Room
				if(ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Nursing Station
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Floor
				if(ed[4]!=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Status
				if(ed[5]!=null){
					row.add(new JsonPrimitive(ed[5].toString()));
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
	
	public ActionForward searchLaundryWlForRequestItem(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		Date fromDate			=	null;
		Date toDate				=	null;
		String fromStore		=	"";
		String toStore			=	"";
		Long requestId			=   0l;
		String status			=	"";
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
			fromStore = request.getParameter("fromStore");
			
		}
		if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
			toStore = request.getParameter("toStore");
			
		}
		if(request.getParameter("requestId1")!=null && !request.getParameter("requestId1").equals("")){
			
			requestId = Long.parseLong(request.getParameter("requestId1"));
		}
		if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
			status = request.getParameter("status");
			
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		EntityWithPageCount ep	=	dao.searchLaundryRequestItems(fromDate,toDate,fromStore,toStore,requestId,status,pageNo,param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
				//Dept Name
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Nursing Sation
				if(ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Date of Request Item
				if(ed[4]!=null){
					
					row.add(new JsonPrimitive(sdf.format((Date)ed[4])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//date if issue
				if(ed[5]!=null){
					row.add(new JsonPrimitive(sdf1.format((Date)ed[5])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Status
				if(ed[6]!=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Requested Id
				if(ed[7]!=null){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//bed Id
				if(ed[8]!=null){
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(ed[9]!=null){
					row.add(new JsonPrimitive(ed[9].toString()));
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
	
	
	
	//Request For Item
	
	public ActionForward displayIssueItem(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		String laundryRequestItemId	=	"";
		String buttonText			=	"";
		ArrayList<LaundryRequestItemTbl> laundryRequestItemBean=new ArrayList<LaundryRequestItemTbl>();
		
		if(request.getParameter("laundryRequestItemId")!=null && !request.getParameter("laundryRequestItemId").equalsIgnoreCase("")){
			
			laundryRequestItemId=request.getParameter("laundryRequestItemId");
		}
		laundryRequestItemBean=(ArrayList<LaundryRequestItemTbl>)dao.fetchLaundryRequestItem(laundryRequestItemId);
		for(LaundryRequestItemTbl laundryRequestItembean:laundryRequestItemBean ){
			
			if(laundryRequestItembean.getLaundryRequestTbl().getStatus()!=null){
				buttonText = laundryRequestItembean.getLaundryRequestTbl().getStatus();
			}
		}
		request.setAttribute("buttonText",buttonText);
		request.setAttribute("laundryRequestItemBean", laundryRequestItemBean);
		return mapping.findForward("displayIssueItem");
	}
	
	public ActionForward displayRequestItem(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Integer bedId=0;
		if(request.getParameter("bedId")!=null && !request.getParameter("bedId").equalsIgnoreCase("")){
			
			bedId=Integer.parseInt(request.getParameter("bedId"));
			}
		MasterBedTbl masterBed=(MasterBedTbl)util.getObject("MasterBedTbl","bedId","", bedId, 0);
		request.setAttribute("masterBedBean",masterBed );
		return mapping.findForward("displayRequestItem");
	}
	
	
	public ActionForward saveLaundryRequest(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		
		
		try{
			LaundryRequestItemTbl laundryRequestItem	= 	null;
			LaundryRequestTbl laundryRequest			=	new LaundryRequestTbl();
			MasterStoreTbl mfTbl                        =   new MasterStoreTbl();
			MasterStoreTbl mfTbl1                        =   new MasterStoreTbl();
	        MasterLaundryItemTbl mlItem                 = new MasterLaundryItemTbl();
	  		MasterLaundrySetTbl msTbl					=	new MasterLaundrySetTbl();	
	  		long itemId									= 	0l;
			Integer floorId								= 0;
			Integer floorId1								= 0;
			Long requestItemId							=	0l;
			Long laundryRequestId						=	0l;
			Date date                                   =	new Date();
			SimpleDateFormat sdf	                    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String currentDate                          = 	sdf.format(date);
			HttpSession session							=	request.getSession(false);
			UserProfilesTbl user						= 	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(currentDate!=null && currentDate!=""){
				laundryRequest.setGeneratedDate((sdf.parse(currentDate)));	
			}
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				floorId=Integer.parseInt(request.getParameter("fromStore"));
				
				mfTbl.setStoreId(floorId);	
			}
			laundryRequest.setMasterStoreTblByStoreId(mfTbl);
			if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
				floorId1=Integer.parseInt(request.getParameter("toStore"));
				
				mfTbl1.setStoreId(floorId1);	
			}
			laundryRequest.setMasterStoreTblByForToStoreId(mfTbl1);
			if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
	  			laundryRequest.setComments(request.getParameter("comments"));
	  		}
			laundryRequest.setStatus("Pending");
			laundryRequest.setGeneratedBy(genBy);
			laundryRequest.setGeneratedDate(new Date(System.currentTimeMillis()));		
			laundryRequestId=util.saveForLongID(laundryRequest);
			
			laundryRequest.setLaundryRequestId(laundryRequestId);
			int laundryRequestItemRow=0;
			if(request.getParameter("laundryMaterialTblLength")!=null && !request.getParameter("laundryMaterialTblLength").equals("")){
				laundryRequestItemRow=Integer.parseInt(request.getParameter("laundryMaterialTblLength"));
	  		}
			
			
			for(int i=1;i<=laundryRequestItemRow;i++){
				
				laundryRequestItem = new LaundryRequestItemTbl();
				laundryRequestItem.setLaundryRequestTbl(laundryRequest);
				if(request.getParameter("itemIdh"+i)!=null && !request.getParameter("itemIdh"+i).equals("")){
					itemId = Long.parseLong(request.getParameter("itemIdh"+i));
					mlItem.setItemId(itemId);
				}
				laundryRequestItem.setMasterLaundryItemTbl(mlItem);
				if(request.getParameter("setIdh"+i)!=null && !request.getParameter("setIdh"+i).equals("")){
					msTbl.setSetId(Long.parseLong(request.getParameter("setIdh"+i)));
				}
				laundryRequestItem.setMasterLaundrySetTbl(msTbl);
				if(request.getParameter("quantOnHand"+i)!=null && !request.getParameter("quantOnHand"+i).equals("")){
		  			laundryRequestItem.setStockQuantity(Long.parseLong(request.getParameter("quantOnHand"+i)));
		  		}
				if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("")){
		  			laundryRequestItem.setRequestedQuantity(Long.parseLong(request.getParameter("reqdQuant"+i)));
		  		}
				if(request.getParameter("discQuant"+i)!=null && !request.getParameter("discQuant"+i).equals("")){
		  			laundryRequestItem.setReqddiscardQuantity(Long.parseLong(request.getParameter("discQuant"+i)));
		  		}else {
		  			laundryRequestItem.setReqddiscardQuantity(0l);
		  		}
				laundryRequestItem.setGeneratedDate(new Date(System.currentTimeMillis()));
				laundryRequestItem.setGeneratedBy(genBy);
				laundryRequestItem.setStatus("Pending");
				
				
				boolean updateFlag = util.save(laundryRequestItem);
				requestItemId=laundryRequestItem.getLaundryRequestItemId();
				 if(updateFlag){
					 request.setAttribute("status","Successfully Request Details Saved");
				 }else{
					 request.setAttribute("status","Transaction Failed");
				}
			}
			response.getWriter().print(String.valueOf(requestItemId));
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("displayRequestItem");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		} 	
	
    }
	
	//Added by vijaykumar.t
	public boolean stockIssue(long itemId,long setId,long discQuant)
	{
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			
			String hqlQuery 				= 	"update MasterLaundryItemTbl mli set quantity ='"+discQuant+"' where mli.itemId='"+itemId+"' and mli.masterLaundrySetTbl.setId='"+setId+"'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			int i 							=	queryobj.executeUpdate();
			session.getTransaction().commit();
			if(i>0) {
				flag 						=	true;
			}
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
		
	}
	
	
	public ActionForward issueRequestLaundry(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	    
	    try{
	  		long qty								    = 		0l;
	  		Long laundryRequestItemId 					=		0l;
	  		LaundryRequestItemTbl laundryRequestItem    =		new LaundryRequestItemTbl();
	  		Integer qtys								=		0;
	  		int laundryRequestItemRow					=		0;
	  		long discQuant   							=		0l;
			if(request.getParameter("laundryMaterialTblLength")!=null && !request.getParameter("laundryMaterialTblLength").equals("")){
				
				laundryRequestItemRow=Integer.parseInt(request.getParameter("laundryMaterialTblLength"));
	  		}
			for(int i=1;i<=laundryRequestItemRow;i++){
				if(request.getParameter("laundryrequestItemIdh"+i)!=null && !request.getParameter("laundryrequestItemIdh"+i).equalsIgnoreCase("")){
					
					laundryRequestItemId=Long.parseLong(request.getParameter("laundryrequestItemIdh"+i));
					laundryRequestItem=(LaundryRequestItemTbl)util.getObject("LaundryRequestItemTbl","laundryRequestItemId" ,"",0,laundryRequestItemId );
				}	
				
				if(request.getParameter("issuedQunatity"+i)!=null && !request.getParameter("issuedQunatity"+i).equals("")
						&& request.getParameter("issuedRemarks"+i)!=null && !request.getParameter("issuedRemarks"+i).equals("")){
					
					qty = Long.parseLong(request.getParameter("issuedQunatity"+i));
					laundryRequestItem.setIssuedQuantity(qty);		  			
		  			laundryRequestItem.setIssueComments(request.getParameter("issuedRemarks"+i)); 			
					String status="Issued";
					laundryRequestItem.setStatus(status);		  		
			  		laundryRequestItem.setItemIssueDate(new Date(System.currentTimeMillis())); 
				}
				
				if(request.getParameter("discardQunatity"+i)!=null && !request.getParameter("discardQunatity"+i).equals("")){
					
		  			qtys = Integer.parseInt(request.getParameter("discardQunatity"+i));
		  			laundryRequestItem.setDiscardQuantity(qtys);		  			
		  			laundryRequestItem.setDiscardComments(request.getParameter("discardRemarks"+i)); 			
			  		laundryRequestItem.setDicardDate(new Date(System.currentTimeMillis())); 
				}
			 MasterLaundryItemTbl mat = (MasterLaundryItemTbl)util.getObject("MasterLaundryItemTbl", "itemDesc", request.getParameter("itemIdh"+i), 0, 0l);
			 discQuant    =  (mat.getQuantity()-(laundryRequestItem.getDiscardQuantity()));
			 
			 
			 if(discQuant> 0){
				 
			       stockIssue(mat.getItemId(),Long.parseLong(request.getParameter("setIdh"+i)),discQuant);
			 }
		} // FOR LOOP 	 
			
	  		util.update(laundryRequestItem);
	  		request.setAttribute("status", "Issused successfully");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping .findForward("displayList");
	}
	
	public ActionForward disacrdRequestLaundry(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	    
	    
	  	try{
	  		Integer qtys								=	0;
	  		Long laundryRequestItemId 					=	0l;
	  		LaundryRequestItemTbl laundryRequestItem   	=	new LaundryRequestItemTbl();
	  		int laundryRequestItemRow					=	0;
			
			if(request.getParameter("laundryMaterialTblLength")!=null && !request.getParameter("laundryMaterialTblLength").equals("")){
				
				laundryRequestItemRow=Integer.parseInt(request.getParameter("laundryMaterialTblLength"));
	  		}
			for(int i=1;i<=laundryRequestItemRow;i++){
				
				if(request.getParameter("laundryrequestItemIdh"+i)!=null && !request.getParameter("laundryrequestItemIdh"+i).equalsIgnoreCase("")){
					
					laundryRequestItemId=Long.parseLong(request.getParameter("laundryrequestItemIdh"+i));
					laundryRequestItem=(LaundryRequestItemTbl)util.getObject("LaundryRequestItemTbl","laundryRequestItemId" ,"",0,laundryRequestItemId );
				}			
		  		if(request.getParameter("discardQunatity"+i)!=null && !request.getParameter("discardQunatity"+i).equals("")){
		  			
		  			qtys = Integer.parseInt(request.getParameter("discardQunatity"+i));
		  			laundryRequestItem.setDiscardQuantity(qtys);
		  		}
		  		if(request.getParameter("discardRemarks"+i)!=null && !request.getParameter("discardRemarks"+i).equals("")){
		  			laundryRequestItem.setDiscardComments(request.getParameter("discardRemarks"+i));
		  		}	 		
				String status="Discarded";
				laundryRequestItem.setStatus(status);
		  		laundryRequestItem.setItemIssueDate(new Date(System.currentTimeMillis()));	
				
		  		util.update(laundryRequestItem);
		  		
			}
	  		request.setAttribute("status", "Disacred successfully");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping .findForward("displayList");
	}

	public ActionForward searchLaundryMaterials(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
	    Collection<Object[]> list	=	new ArrayList<Object[]>();
	    String itemId		=	request.getParameter("itemId");
	    String itemCode		=	request.getParameter("itemCode");
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
			if(param.iDisplayStart==0){
					pageNo				=	1;
				}else{
					pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
				}
				EntityWithPageCount ep	=	dao.searchLaundryMaterilas(itemId,itemCode,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
				list					=	ep.getObjects();
				int iTotalRecords; 
				int iTotalDisplayRecords;
				JsonArray data 			= 	new JsonArray(); 
				iTotalRecords 			= 	ep.getPageCount();
				iTotalDisplayRecords 	= 	ep.getPageCount();
				try {
					JsonObject jsonResponse = 	new JsonObject();			
					jsonResponse.addProperty("sEcho", sEcho);
					jsonResponse.addProperty("iTotalRecords", iTotalRecords);
					jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
					int k=1;
					for(Object[] ed : list) {
						JsonArray row 	= 	new JsonArray();
						//sno
						row.add(new JsonPrimitive(k));
						//item desc
						if(ed[0]!=null && !ed[0].equals("")){
							row.add(new JsonPrimitive(ed[0].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						// item id
						if(ed[1]!=null && !ed[1].equals("")){
							row.add(new JsonPrimitive(ed[1].toString()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						//quality
						if(ed[2]!=null){
							row.add(new JsonPrimitive(ed[2].toString()));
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
				}catch (JsonIOException e) {
					log.error(e);
					response.setContentType("text/html");
					response.getWriter().print(e.getMessage());
					return mapping.findForward("failure");
				}
    }

	public ActionForward getRoomCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList<MasterHousekeepingMaintanceItemTbl> hmtList = new ArrayList<MasterHousekeepingMaintanceItemTbl>();
		hmtList=dao.searchCheckListItems();
		
		if(request.getParameter("bedId")!=null && !request.getParameter("bedId").equals("")){
			
		}
		request.setAttribute("houseKeepingCheckList", hmtList);
		request.setAttribute("bedId",request.getParameter("bedId") );
		return mapping.findForward("checkList");
	}
	
	public ActionForward saveHouseKeepingCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{		
		
		
		boolean saveAckflag	=	false;
		int       j         =   0;
		try{
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			
			
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					HousekeepingProcessTbl hpTbl=new HousekeepingProcessTbl();
					MasterHousekeepingMaintanceItemTbl hmiTbl=null;
					
					if(request.getParameter("itemIdh"+i)!=null && !request.getParameter("itemIdh"+i).equals("")){
						
						hmiTbl		=	new MasterHousekeepingMaintanceItemTbl();
						hmiTbl.setMasterTransactionItemId(Long.parseLong(request.getParameter("itemIdh"+i)));
					}
					hpTbl.setMasterHousekeepingMaintanceItemTbl(hmiTbl);	
					
					if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
						
						hpTbl.setRemarks(request.getParameter("remarks"+i));
					}
					MasterBedTbl mbt=null;
					if(request.getParameter("bedId")!=null && !request.getParameter("bedId").equals("")){
							mbt=new MasterBedTbl();
							mbt.setBedId(Integer.parseInt(request.getParameter("bedId")));
							
					}
					mbt.setGeneratedDate(new Date(System.currentTimeMillis()));
					hpTbl.setMasterBedTbl(mbt);
					int bedId=mbt.getBedId();
					dao.updateBedStatus(bedId, "M");
					if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
						
						hpTbl.setQuantity(Long.parseLong(request.getParameter("quantity"+i)));
					}
					hpTbl.setCheckFlag((short)0);
					hpTbl.setCheckStatus("checked");
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					hpTbl.setGeneratedDate(resultdate);
					hpTbl.setGeneratedBy(genBy);
					int year = Calendar.getInstance().get(Calendar.YEAR);
			    	synchronized (this) {
			    		String id = util.getCurrentRunningNumber(2431,year,user.getMasterServiceEntityTbl().getServiceEntityId());
			    		
						if(id!=null && !id.equals("")){
							hpTbl.setMaintainceProcessId(id);
							saveAckflag=util.save(hpTbl);
							if(saveAckflag){
								util.updateCurrentRunningNumber(2431, year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								request.setAttribute("SRID"+i, request.getParameter("serviceRenderedID"+i));
							}
						}
			    	}
			    	j=i;
				}else{
					MasterBedTbl mbt=null;
					HousekeepingProcessTbl hpTbl=new HousekeepingProcessTbl();;
					boolean saveFlag  = false;
					if(request.getParameter("bedId")!=null && !request.getParameter("bedId").equals("")){
						mbt = (MasterBedTbl)util.getObject("MasterBedTbl", "bedId", "", Integer.parseInt(request.getParameter("bedId")), 0l);
						
						mbt.setSaveFlag((byte)1);
					}	
					hpTbl.setMasterBedTbl(mbt);
					int year = Calendar.getInstance().get(Calendar.YEAR);
					String id = util.getCurrentRunningNumber(2431,year,user.getMasterServiceEntityTbl().getServiceEntityId());
		    		
		    		if(id!=null && !id.equals("")){
						hpTbl.setMaintainceProcessId(id);
						long serverTime 					=	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 			=	new java.util.Date(serverTime);
						hpTbl.setGeneratedDate(resultdate);
						saveFlag=util.save(hpTbl);
						if(saveFlag){
							
							util.updateCurrentRunningNumber(2431, year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							request.setAttribute("SRID"+i, request.getParameter("serviceRenderedID"+i));
						}
					}
					util.update(mbt);
					
				}
			}
							
			if(saveAckflag){
				request.setAttribute("status","HouseKeeping Transaction  Done Successfully");
				request.setAttribute("size",j);
			}else{
				request.setAttribute("status","No Problems Found");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Transaction Failed");
			log.error(e);
		}
		return mapping.findForward("checkList");
	}
	
	public ActionForward searchPendingServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-----: searchPendingServices Method :-----"+LoginUserInfo.getUserInfo(request));
		Collection<Object[]> list			=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String fromDate1					=	request.getParameter("fromDate");
		String toDate1						=	request.getParameter("toDate");
		String floorId1						=   request.getParameter("floorId");
		Date fromDate						=	null;
		Date toDate							=	null;
		String floorId						=   "";
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate	=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate	=	util.convertStringToDateFormat(toDate1);
		}
		if(floorId1 != null && !floorId1.equals("")) {
			floorId				=	floorId1;
		}
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchPendingServices(fromDate, toDate, floorId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
			JsonArray row 		=	null;
			for(Object[] ed : list) {
				row 			= 	new JsonArray();
				if(ed!=null){
					//bedId
					if(ed.length>0 && ed[0]!=null){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//bedName
					if(ed.length>1 && ed[1]!=null && !ed[1].toString().equals("")){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Room
					if(ed.length>2 && ed[2]!=null && !ed[2].toString().equals("")){
						row.add(new JsonPrimitive(ed[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Nursing Station
					if(ed.length>3 && ed[3]!=null && !ed[3].toString().equals("")){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Floor
					if(ed.length>4 && ed[4]!=null && !ed[4].toString().equals("")){
						row.add(new JsonPrimitive(ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//ItemDesc
					if(ed.length>5 && ed[5]!=null && !ed[5].toString().equals("")){
						row.add(new JsonPrimitive(ed[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Remarks
					if(ed.length>6 && ed[6]!=null && !ed[6].toString().equals("")){
						row.add(new JsonPrimitive(ed[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Quantity
					if(ed.length>7 && ed[7]!=null && !ed[7].toString().equals("")){
						row.add(new JsonPrimitive(ed[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					row.add(new JsonPrimitive(""));
					//maintainProcessId
					if(ed.length>8 && ed[8]!=null && !ed[8].toString().equals("")){
						row.add(new JsonPrimitive(ed[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}	
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward confirmService(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
				
		request.setAttribute("maintainceProcessId",request.getParameter("maintainceProcessId"));
		
		return mapping.findForward("confirmList");
	}
	
	public ActionForward searchHKConfirmServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<Object[]> list			=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String fromDate1					=	request.getParameter("fromDate");
		String toDate1						=	request.getParameter("toDate");
		Date fromDate						=	null;
		Date toDate							=	null;
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate	=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate		=	util.convertStringToDateFormat(toDate1);
		}
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchHKConfirmServices(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
			JsonArray row 		=	null;
			for(Object[] ed : list) {
				row 			= 	new JsonArray();
				if(ed!=null){
					//bedId
					if(ed.length>0 && ed[0]!=null){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//bedName
					if(ed.length>1 && ed[1]!=null && !ed[1].toString().equals("")){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Room
					if(ed.length>2 && ed[2]!=null && !ed[2].toString().equals("")){
						row.add(new JsonPrimitive(ed[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Nursing Station
					if(ed.length>3 && ed[3]!=null && !ed[3].toString().equals("")){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Floor
					if(ed.length>4 && ed[4]!=null && !ed[4].toString().equals("")){
						row.add(new JsonPrimitive(ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//ItemDesc
					if(ed.length>5 && ed[5]!=null && !ed[5].toString().equals("")){
						row.add(new JsonPrimitive(ed[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Remarks
					if(ed.length>6 && ed[6]!=null && !ed[6].toString().equals("")){
						row.add(new JsonPrimitive(ed[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Quantity
					if(ed.length>7 && ed[7]!=null && !ed[7].toString().equals("")){
						row.add(new JsonPrimitive(ed[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					row.add(new JsonPrimitive(""));
					//maintainProcessId
					if(ed.length>8 && ed[8]!=null && !ed[8].toString().equals("")){
						row.add(new JsonPrimitive(ed[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					//checkedStatus
					if(ed.length>9 && ed[9]!=null && !ed[9].toString().equals("")){
						
						row.add(new JsonPrimitive(ed[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//checkFlag
					if(ed.length>10 && ed[10]!=null && !ed[10].toString().equals("")){
						
						row.add(new JsonPrimitive(ed[10].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}	
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward authorizationService(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
		
		try{
			int bedId=0;
			if(request.getParameter("bedId")!=null && !request.getParameter("bedId").equals("")){
				bedId=Integer.parseInt(request.getParameter("bedId"));
			}
			
			dao.updateBedStatus(bedId,"A",(byte)0);		
			
			String success="Authorization Done Sucessfully";
		    response.getWriter().print(success);
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("hodList");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("hodList");
		}	
	}
	
	public ActionForward saveConfirmService(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		
		try{
		boolean saveAckFlag			=false;
		HousekeepingProcessTbl hpTbl=null;
		String tbl = "";
		Integer emptyIntegerValue   =0;
		Long   emptyLongValue			=0l;
		if(request.getParameter("maintainceProcessId")!=null && !request.getParameter("maintainceProcessId").equals("")){
			
			hpTbl=(HousekeepingProcessTbl)util.getObject("HousekeepingProcessTbl","maintainceProcessId", request.getParameter("maintainceProcessId"), emptyIntegerValue, emptyLongValue);
			
		}
		
		if(request.getParameter("maintenanceDoneRemarks")!=null && !request.getParameter("maintenanceDoneRemarks").equals("")){
			
			tbl = request.getParameter("maintenanceDoneRemarks");
			hpTbl.setMaintenanceDoneRemarks(tbl);
			
		}
		
		if(request.getParameter("estimatedCost")!=null && !request.getParameter("estimatedCost").equals("")){
			
			hpTbl.setAmount(Double.parseDouble(request.getParameter("estimatedCost")));
		}
		if(request.getParameter("noOfPersons")!=null && !request.getParameter("noOfPersons").equals("")){
			
			hpTbl.setNoOfPersons(Integer.parseInt(request.getParameter("noOfPersons")));
		}
		hpTbl.setCheckFlag((short)1);
		hpTbl.setConfirmFlag((short)0);
		hpTbl.setCheckStatus("unChecked");
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		hpTbl.setMaintenanceDoneDate(resultdate);
		saveAckFlag=util.update(hpTbl);
		if(hpTbl.getMasterBedTbl().getBedId()!=null && !hpTbl.getMasterBedTbl().getBedId().equals("") )
		{
			
		}
		if(saveAckFlag){
			request.setAttribute("status","Maintenance  Done Successfully");
		}else{
			request.setAttribute("status","Waiting State");
		}
	}catch(Exception e){
		util.printStackTraceMessage(e);
		request.setAttribute("status","Transaction Failed");
		log.error(e);
	}
		
		return mapping.findForward("confirmList");
	}
	
	public ActionForward hodCconfirmServiceForChecked(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
		
		ArrayList<HousekeepingProcessTbl> list=null;
		String maintainceProcessId="";
		if(request.getParameter("maintainceProcessId")!=null && !request.getParameter("maintainceProcessId").equals("")){
			
			maintainceProcessId=request.getParameter("maintainceProcessId");
		}
		list=dao.getHouseKeepingProcessList(maintainceProcessId);
		request.setAttribute("houseKeepingList",list );		
		return mapping.findForward("confirmList");
	}
	
	public ActionForward hodCconfirmServiceForUnChecked(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
		
		HousekeepingProcessTbl hpTbl	=	null;
		Integer emptyIntegerValue   	=	0;
		int bedId						=	0;
		Long   emptyLongValue			=	0l;
		String maintenanceRemarks		=	"";
		if(request.getParameter("maintainceProcessId")!=null && !request.getParameter("maintainceProcessId").equals("")){
			
			hpTbl=(HousekeepingProcessTbl)util.getObject("HousekeepingProcessTbl","maintainceProcessId", request.getParameter("maintainceProcessId"), emptyIntegerValue, emptyLongValue);
		}
		if(request.getParameter("maintenanceDoneRemarks")!=null && !request.getParameter("maintenanceDoneRemarks").equals("")){
			
			maintenanceRemarks = request.getParameter("maintenanceDoneRemarks");
			hpTbl.setMaintenanceDoneRemarks(maintenanceRemarks);
			
		}
		
		if(request.getParameter("estimatedCost")!=null && !request.getParameter("estimatedCost").equals("")){
			
			hpTbl.setAmount(Double.parseDouble(request.getParameter("estimatedCost")));
		}
		if(request.getParameter("noOfPersons")!=null && !request.getParameter("noOfPersons").equals("")){
			
			hpTbl.setNoOfPersons(Integer.parseInt(request.getParameter("noOfPersons")));
		}
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		hpTbl.setAuthorizationDate(resultdate);
		hpTbl.setConfirmFlag((short)1);
		util.update(hpTbl);
		if(request.getParameter("bedId")!=null && !request.getParameter("bedId").equals("")){
			
			bedId=Integer.parseInt(request.getParameter("bedId"));
			
		}
		dao.updateBedStatus(bedId,"A");
		
		request.setAttribute("status","Service confirmed");
		return mapping.findForward("hodList");
	}
	
	public ActionForward saveItem(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		
		try{
		boolean saveFlag	=	false;
		MasterHousekeepingMaintanceItemTbl hmTbl=new MasterHousekeepingMaintanceItemTbl();
		if(request.getParameter("rItemName")!=null && !request.getParameter("rItemName").equals("")){
			
			hmTbl.setItemDesc(request.getParameter("rItemName"));
		}
		if(request.getParameter("rItemcode")!=null && !request.getParameter("rItemcode").equals("")){
			
			hmTbl.setItemCode(request.getParameter("rItemcode"));
		}
		saveFlag	=	util.save(hmTbl);
		
		if(saveFlag){
			request.setAttribute("status1"," Saved Sucessfully" );
		}else{
			request.setAttribute("status1","Waiting State" );
		}
	}catch(Exception e){
		util.printStackTraceMessage(e);
		request.setAttribute("status1"," Failed To Create");
		log.error(e);
	}
		return mapping.findForward("checkList");
	}
	
	public ActionForward getHKHODAuthorizeCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
				
		Integer bedId=0;
		request.setAttribute("bedId",request.getParameter("bedId") );
		ArrayList<HousekeepingProcessTbl> hkBean=new ArrayList<HousekeepingProcessTbl>();
		if(request.getParameter("bedId")!=null && !request.getParameter("bedId").equalsIgnoreCase("")){
			
			bedId=Integer.parseInt(request.getParameter("bedId"));		}
		MasterBedTbl masterBed=(MasterBedTbl)util.getObject("MasterBedTbl","bedId","", bedId, 0);
		request.setAttribute("masterBedBean",masterBed );
		
		hkBean=(ArrayList<HousekeepingProcessTbl>)dao.fetchAuthorizationCheckList(bedId);
		
		request.setAttribute("hkHodbean", hkBean);
	
		return mapping.findForward("checkList");
	}
	
	
	public ActionForward updateHODAuthorizationCheckList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{		
		
		
		boolean saveAckflag	=	false;
		int       j         =   0;
		try{
			int tableLength	=	0;
			if(request.getParameter("containerDetailsTblLength")!=null && !request.getParameter("containerDetailsTblLength").equals("")){
				tableLength	=	Integer.parseInt(request.getParameter("containerDetailsTblLength"));
			}
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			
			for (int i = 1; i <= tableLength; i++) {
				if(request.getParameter("labcheckID"+i)!=null && request.getParameter("labcheckID"+i).equalsIgnoreCase("on")){
					HousekeepingProcessTbl hpTbl=new HousekeepingProcessTbl();
					MasterHousekeepingMaintanceItemTbl hmiTbl=null;
					
					if(request.getParameter("itemIdh"+i)!=null && !request.getParameter("itemIdh"+i).equals("")){
						
						hmiTbl		=	new MasterHousekeepingMaintanceItemTbl();
						hmiTbl.setMasterTransactionItemId(Long.parseLong(request.getParameter("itemIdh"+i)));
					}
					hpTbl.setMasterHousekeepingMaintanceItemTbl(hmiTbl);	
					
					if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
						
						hpTbl.setRemarks(request.getParameter("remarks"+i));
					}
					MasterBedTbl mbt=null;
					if(request.getParameter("bedId")!=null && !request.getParameter("bedId").equals("")){
							mbt=new MasterBedTbl();
							mbt.setBedId(Integer.parseInt(request.getParameter("bedId")));
					}
					hpTbl.setMasterBedTbl(mbt);
					if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
						
						hpTbl.setQuantity(Long.parseLong(request.getParameter("quantity"+i)));
					}
					hpTbl.setCheckFlag((short)0);
					hpTbl.setCheckStatus("checked");
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					hpTbl.setGeneratedDate(resultdate);
					hpTbl.setGeneratedBy(genBy);
					int year = Calendar.getInstance().get(Calendar.YEAR);
			    	synchronized (this) {
			    		String id = util.getCurrentRunningNumber(2431,year,user.getMasterServiceEntityTbl().getServiceEntityId());
			    		
						if(id!=null && !id.equals("")){
							hpTbl.setMaintainceProcessId(id);
							saveAckflag=util.save(hpTbl);
							if(saveAckflag){ 
								
								util.updateCurrentRunningNumber(2431, year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								request.setAttribute("SRID"+i, request.getParameter("serviceRenderedID"+i));
								
							}
						}
			    	}
			    	j=i;
				}
		}
							
			if(saveAckflag){
				request.setAttribute("status","HouseKeeping Transaction  Done Successfully");
				request.setAttribute("size",j);
			}else{
				request.setAttribute("status","Waiting State");
			}
			
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Transaction Failed");
			log.error(e);
		}
		return mapping.findForward("checkList");
	}

	//added by vijaykumar.t
	
	public ActionForward searchHouseKeepingHODWL(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		String floorId1			=  request.getParameter("floorId"); 
		
		
		Date fromDate			=	null;
		Date toDate				=	null;
		String floorId          =   null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(floorId1 != null && !floorId1.equals("")) {
			floorId				=	floorId1;
		}
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		EntityWithPageCount ep	=	dao.searchBedMaintenenceDetails2(fromDate, toDate, floorId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
				row.add(new JsonPrimitive(k));
				//Bed Id
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Bed Name
				if(ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Room
				if(ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Nursing Station
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Floor
				if(ed[4]!=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Status
				if(ed[5]!=null){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//quantity
				if(ed[6]!=null){
					row.add(new JsonPrimitive(""));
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
	
	public ActionForward ConfirmHouseKeepng(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
				
		HousekeepingProcessTbl hpTbl	=	null;
		Integer emptyIntegerValue   	=	0;
		Long   emptyLongValue			=	0l;
		if(request.getParameter("maintainceProcessId")!=null && !request.getParameter("maintainceProcessId").equals("")){
			hpTbl=(HousekeepingProcessTbl)util.getObject("HousekeepingProcessTbl","maintainceProcessId",request.getParameter("maintainceProcessId"), emptyIntegerValue, emptyLongValue);
		}
		hpTbl.setConfirmFlag((short)1);
		util.update(hpTbl);
		
		return mapping.findForward("success");
	}
	
	public ActionForward searchMaintainanceWl(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		String floorId1			=  request.getParameter("floorId"); 
		Date fromDate			=	null;
		Date toDate				=	null;
		String floorId          =   null;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(floorId1 != null && !floorId1.equals("")) {
			floorId				=	floorId1;
		}
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		EntityWithPageCount ep	=	dao.searchMaintenenceDetails1(fromDate, toDate, floorId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
				row.add(new JsonPrimitive(k));
				//Bed Id
				if(ed[0]!=null){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Bed Name
				if(ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Room
				if(ed[2]!=null){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Nursing Station
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Floor
				if(ed[4]!=null){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Status
				if(ed[5]!=null){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				
				//MaintainanceId
				if(ed[6]!=null){
					row.add(new JsonPrimitive(ed[6].toString()));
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
	//Added by vijaykumar.t
	public boolean updateStock(long requestedQty,long itemId,int storeId,long requestedId,String pstatus )
	{
		MasterLaundryItemTbl mlit=new MasterLaundryItemTbl();
		LaundryInventoryTbl  lit =new LaundryInventoryTbl();
		MasterStoreTbl mat =null;
		String storeDesc="";
		Long lquntity=0l;
		mlit =(MasterLaundryItemTbl)util.getObject("MasterLaundryItemTbl","itemId","",0,itemId);
		Long quantity=(mlit.getQuantity()+requestedQty);
		
		mat  =(MasterStoreTbl)util.getObject("MasterStoreTbl", "storeId", "", storeId, 0l);
		if(mat!=null && mat.getStoreId()!=null)
		{
			storeDesc = mat.getStoreDesc();
		}
		
		lit =(LaundryInventoryTbl)util.getObjectWithTwoConditions("LaundryInventoryTbl", "masterLaundryItemTbl.itemDesc", mlit.getItemDesc(), "masterStoreTbl.storeDesc", storeDesc);
		if(lit!=null)
		{
			lquntity =(lit.getQuantity()-requestedQty);
		}
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			
			String hqlQuery 				= 	"update MasterLaundryItemTbl mli set quantity ='"+quantity+"' where mli.itemId='"+itemId+"'";
			
			String hqlQuery1 				= 	"update LaundryInventoryTbl mli1 set quantity ='"+lquntity+"' where mli1.masterLaundryItemTbl.itemId='"+itemId+"' and mli1.masterStoreTbl.storeId='"+storeId+"'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			String hqlQuery2				= 	"update LaundryRequestItemTbl mli2 set status ='"+pstatus+"' where mli2.laundryRequestItemId='"+requestedId+"'";
			Query queryobj1 					=	session.createQuery(hqlQuery1);
			Query queryobj2 					=	session.createQuery(hqlQuery2);
			int i 							=	queryobj.executeUpdate();
			int j 							=	queryobj1.executeUpdate();
			int z 							=	queryobj2.executeUpdate();
			session.getTransaction().commit();
			//session.beginTransaction().commit();
			if(i>0 && j>0 && z>0) {
				flag 						=	true;
			}
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
		
	}
	
	public ActionForward updateStatus(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		
		try{
			boolean saveflag	=	false;
			String pstatus      =   "";
			Long requestedQty   =  0l; 
			Long itemId         =  0l;
			Long requestedId         =  0l;
			int storeId         = 0;
			String StoreDesc  = "";
			MasterStoreTbl mat  = null;
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				pstatus = request.getParameter("status");
				
			}
			if(request.getParameter("requestedQty")!=null && !request.getParameter("requestedQty").equals("")){
				requestedQty = Long.parseLong(request.getParameter("requestedQty"));
			}
			
			if(request.getParameter("itemId")!=null && !request.getParameter("itemId").equals("")){
				itemId = Long.parseLong(request.getParameter("itemId"));
				
			}
			if(request.getParameter("requestedId")!=null && !request.getParameter("requestedId").equals("")){
				requestedId = Long.parseLong(request.getParameter("requestedId"));
				
			}
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				StoreDesc = request.getParameter("fromStore");
			}
			
			mat  =(MasterStoreTbl)util.getObject("MasterStoreTbl", "storeDesc", StoreDesc, 0, 0l);
			if(mat!=null && mat.getStoreId()!=null)
			{
				storeId = mat.getStoreId();
			}
			
			saveflag	=	updateStock(requestedQty,itemId,storeId,requestedId,pstatus);
			if(saveflag){
				if(requestedQty==0){
					response.setContentType("text/html");
					PrintWriter out 	= 	response.getWriter();
					out.flush();
					response.getWriter().print("success");
					if(!response.isCommitted()) {
						return mapping.findForward("success");
					} else {
						return null;
					}
				}
			}
	    }catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status", "Failed to updated");
			return mapping.findForward("failure");
		}
		request.setAttribute("status", "Successfully updated");
		return mapping.findForward("success");
	}
	
	
	public ActionForward getLaundryIssueDetails(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			LaundryRequestItemTbl ihbean             	=	new LaundryRequestItemTbl();
			ArrayList<LaundryRequestItemTbl> indenListBean		=	new ArrayList<LaundryRequestItemTbl>();
			String indentHeaderId = "";
			String fromStore = "";
			String toStore = "";
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				fromStore = request.getParameter("fromStore");
			}
			if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
				toStore = request.getParameter("toStore");
			}
			if(request.getParameter("laundryHeaderId")!=null && !request.getParameter("laundryHeaderId").equals("")){
				indentHeaderId = request.getParameter("laundryHeaderId");
				
				indenListBean = util.tableDetails("LaundryRequestItemTbl", "laundryRequestTbl.laundryRequestId", indentHeaderId);
			}
			request.setAttribute("issuelaundryBean", ihbean);
			request.setAttribute("issueBeanList", indenListBean);
			request.setAttribute("fromStoreDesc",fromStore);
			request.setAttribute("toStoreDesc",toStore);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("authIndent");
	}
	
	
	public ActionForward issueLaundryRequest(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		
		
		try{
			LaundryRequestItemTbl laundryRequestItem	= 	null;
			LaundryRequestTbl laundryRequest			=	new LaundryRequestTbl();
			MasterStoreTbl mfTbl                        =   new MasterStoreTbl();
			MasterStoreTbl mfTbl1                        =   new MasterStoreTbl();
	        MasterLaundryItemTbl mlItem                 = new MasterLaundryItemTbl();
	  		MasterLaundrySetTbl msTbl					=	new MasterLaundrySetTbl();	
	  		long itemId									= 	0l;
			Integer floorId								= 0;
			Integer floorId1								= 0;
			Long requestItemId							=	0l;
			Long laundryRequestId						=	0l;
			Date date                                   =	new Date();
			SimpleDateFormat sdf	                    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String currentDate                          = 	sdf.format(date);
			HttpSession session							=	request.getSession(false);
			UserProfilesTbl user						= 	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(currentDate!=null && currentDate!=""){
				laundryRequest.setGeneratedDate((sdf.parse(currentDate)));	
			}
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				floorId=Integer.parseInt(request.getParameter("fromStore"));
				
				mfTbl.setStoreId(floorId);	
			}
			laundryRequest.setMasterStoreTblByStoreId(mfTbl);
			if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
				floorId1=Integer.parseInt(request.getParameter("toStore"));
				
				mfTbl1.setStoreId(floorId1);	
			}
			laundryRequest.setMasterStoreTblByForToStoreId(mfTbl1);
			if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
	  			laundryRequest.setComments(request.getParameter("comments"));
	  		}
			laundryRequest.setStatus("Pending");
			laundryRequest.setGeneratedBy(genBy);
			laundryRequest.setGeneratedDate(new Date(System.currentTimeMillis()));		
			laundryRequestId=util.saveForLongID(laundryRequest);
			laundryRequest.setLaundryRequestId(laundryRequestId);
			int laundryRequestItemRow=0;
			if(request.getParameter("laundryMaterialTblLength")!=null && !request.getParameter("laundryMaterialTblLength").equals("")){
				laundryRequestItemRow=Integer.parseInt(request.getParameter("laundryMaterialTblLength"));
	  		}
			
			for(int i=1;i<=laundryRequestItemRow;i++){
				laundryRequestItem = new LaundryRequestItemTbl();
				laundryRequestItem.setLaundryRequestTbl(laundryRequest);
				if(request.getParameter("itemName"+i)!=null && !request.getParameter("itemName"+i).equals("")){
					itemId = Long.parseLong(request.getParameter("itemName"+i));
					mlItem.setItemId(itemId);
				}
				laundryRequestItem.setMasterLaundryItemTbl(mlItem);
				if(request.getParameter("setDesc"+i)!=null && !request.getParameter("setDesc"+i).equals("")){
					msTbl.setSetId(Long.parseLong(request.getParameter("setDesc"+i)));
				}
				laundryRequestItem.setMasterLaundrySetTbl(msTbl);
				if(request.getParameter("quantOnHand"+i)!=null && !request.getParameter("quantOnHand"+i).equals("")){
		  			laundryRequestItem.setStockQuantity(Long.parseLong(request.getParameter("quantOnHand"+i)));
		  		}
				if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("")){
		  			laundryRequestItem.setRequestedQuantity(Long.parseLong(request.getParameter("reqdQuant"+i)));
		  		}
				if(request.getParameter("issuedQunatity"+i)!=null && !request.getParameter("issuedQunatity"+i).equals("")){
		  			laundryRequestItem.setIssuedQuantity(Long.parseLong(request.getParameter("issuedQunatity"+i)));
		  		}
				if(request.getParameter("discQuant"+i)!=null && !request.getParameter("discQuant"+i).equals("")){
		  			laundryRequestItem.setReqddiscardQuantity(Long.parseLong(request.getParameter("discQuant"+i)));
		  		}
				laundryRequestItem.setGeneratedDate(new Date(System.currentTimeMillis()));
				laundryRequestItem.setGeneratedBy(genBy);
				laundryRequestItem.setStatus("Pending");
				
				
				boolean updateFlag = util.save(laundryRequestItem);
				requestItemId=laundryRequestItem.getLaundryRequestItemId();
				 if(updateFlag){
					 request.setAttribute("status","Successfully Request Details Saved");
				 }else{
					 request.setAttribute("status","Transaction Failed");
				}
			}
			response.getWriter().print(String.valueOf(requestItemId));
			response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("displayRequestItem");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		} 	
	
    }
	
	// by suresh floor work list
	public ActionForward searchLaundryWlForRequestItemToStore(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		
		
		Date fromDate			=	null;
		Date toDate				=	null;
		String fromStore		=	"";
		String toStore			=	"";
		Long requestId		    =  0l;
		String status			=	"";
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
			fromStore = request.getParameter("fromStore");
			
		}
		if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
			toStore = request.getParameter("toStore");
			
		}
		if(request.getParameter("requestId1")!=null && !request.getParameter("requestId1").equals("")){
			
			requestId = Long.parseLong(request.getParameter("requestId1"));
		}
		if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
 			status = request.getParameter("status");
			
		}
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		EntityWithPageCount ep	=	dao.searchLaundryRequestItemsForAccept(fromDate,toDate,fromStore,toStore,requestId,status,pageNo,param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
				// laundary item tbl id
				if(ed[0]!=null){
					
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// from store
				if(ed[1]!=null){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				} 
				// to store
				if(ed[2]!=null){ 
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// generated by 
				if(ed[3]!=null){
					row.add(new JsonPrimitive(ed[3].toString()));
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Date of Request Item
				if(ed[4]!=null){
					
					row.add(new JsonPrimitive(sdf1.format((Date)ed[4])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Status
				if(ed[5]!=null){
					row.add(new JsonPrimitive(ed[5].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//Requested qty
				if(ed[6]!=null){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				//discard qty
				if(ed[7]!=null){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
			
			// item name
				if(ed[8]!=null){
					row.add(new JsonPrimitive(ed[8].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				
				//issue qty
				if(ed[9]!=null){
				row.add(new JsonPrimitive(ed[9].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				// reason for issue  
				if(ed[10]!=null){
				row.add(new JsonPrimitive(ed[10].toString()));
				}else{
				row.add(new JsonPrimitive(""));
				}
				
				//  issue date
				if(ed[11]!=null){
					
					row.add(new JsonPrimitive(sdf1.format((Date)ed[11])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// itemId
				if(ed[12]!=null){
					row.add(new JsonPrimitive(ed[12].toString()));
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
	
	public ActionForward displayIssueItemForAccept(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		String laundryRequestItemId	=	"";
		String buttonText			=	"";
		ArrayList<LaundryRequestItemTbl> laundryRequestItemBeanAccept=new ArrayList<LaundryRequestItemTbl>();
		if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equalsIgnoreCase("")){
		}
		if(request.getParameter("laundryRequestItemId")!=null && !request.getParameter("laundryRequestItemId").equalsIgnoreCase("")){
			
			laundryRequestItemId=request.getParameter("laundryRequestItemId");
		}
		laundryRequestItemBeanAccept=(ArrayList<LaundryRequestItemTbl>)dao.fetchLaundryRequestItemToAccept(laundryRequestItemId);
		for(LaundryRequestItemTbl laundryRequestItembean:laundryRequestItemBeanAccept ){
			
			if(laundryRequestItembean.getLaundryRequestTbl().getStatus()!=null){
				buttonText = laundryRequestItembean.getLaundryRequestTbl().getStatus();
			}
		}
		request.setAttribute("buttonText",buttonText);
		request.setAttribute("laundryRequestItemBean", laundryRequestItemBeanAccept);
		return mapping.findForward("displayIssueItem");
	}

	
	
	public ActionForward updateStatusToStore(ActionMapping mapping,ActionForm form,HttpServletRequest request,	HttpServletResponse response)throws Exception {
		
		try{
			boolean saveflag	=	false;
			String pstatus      =   "";
			Long requestedQty   =  0l; 
			Long itemId         =  0l;
			Long requestedId         =  0l;
			int storeId         = 0;
			String StoreDesc  = "";
			MasterStoreTbl mat  = null;
			if(request.getParameter("status")!=null && !request.getParameter("status").equals("")){
				pstatus = request.getParameter("status");
				
			}
			if(request.getParameter("requestedQty")!=null && !request.getParameter("requestedQty").equals("")){
				requestedQty = Long.parseLong(request.getParameter("requestedQty"));
			}
			
			if(request.getParameter("itemId")!=null && !request.getParameter("itemId").equals("")){
				itemId = Long.parseLong(request.getParameter("itemId"));
				
			}
			if(request.getParameter("requestedId")!=null && !request.getParameter("requestedId").equals("")){
				requestedId = Long.parseLong(request.getParameter("requestedId"));
				
			}
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				StoreDesc = request.getParameter("fromStore");
			}
			
			mat  =(MasterStoreTbl)util.getObject("MasterStoreTbl", "storeDesc", StoreDesc, 0, 0l);
			if(mat!=null && mat.getStoreId()!=null)
			{
				storeId = mat.getStoreId();
			}
			
			saveflag	=	updateStockToStore(requestedQty,itemId,storeId,requestedId,pstatus);
			if(saveflag){
				if(requestedQty==0){
					response.setContentType("text/html");
					PrintWriter out 	= 	response.getWriter();
					out.flush();
					response.getWriter().print("success");
					if(!response.isCommitted()) {
						return mapping.findForward("success");
					} else {
						return null;
					}
				}
			}
	    }catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			request.setAttribute("status", "Failed to updated");
			return mapping.findForward("failure");
		}
		request.setAttribute("status", "Successfully updated");
		return mapping.findForward("success");
	}
// by suresh to update the stock of laundry 	
	public boolean updateStockToStore(long issuedQty,long itemId,int storeId,long requestedId,String pstatus )
	{
		MasterLaundryItemTbl mlit=new MasterLaundryItemTbl();
		LaundryInventoryTbl  lit =new LaundryInventoryTbl();
		MasterStoreTbl mat =null;
		String storeDesc="";
		Long lquntity=0l;
		mlit =(MasterLaundryItemTbl)util.getObject("MasterLaundryItemTbl","itemId","",0,itemId);
		Long quantity=(mlit.getQuantity()-issuedQty);
	
		
		mat  =(MasterStoreTbl)util.getObject1("MasterStoreTbl", "storeId", storeId, 0, 0l);
		if(mat!=null && mat.getStoreId()!=null)
		{
			storeDesc = mat.getStoreDesc();
			
		}
		lit =(LaundryInventoryTbl)util.getObjectWithTwoConditions("LaundryInventoryTbl", "masterLaundryItemTbl.itemDesc", mlit.getItemDesc(), "masterStoreTbl.storeDesc", storeDesc);
		if(lit!=null)
		{
			lquntity =(lit.getQuantity()+issuedQty);
		}
		
		boolean flag 						= 	false;
		Session session					= 	HibernateUtil.getSessionFactory().openSession();
		try {			
			session.beginTransaction();
			
			String hqlQuery 				= 	"update MasterLaundryItemTbl mli set quantity ='"+quantity+"' where mli.itemId='"+itemId+"'";
			
			String hqlQuery1 				= 	"update LaundryInventoryTbl mli1 set quantity ='"+lquntity+"' where mli1.masterLaundryItemTbl.itemId='"+itemId+"' and mli1.masterStoreTbl.storeId='"+storeId+"'";
			Query queryobj 					=	session.createQuery(hqlQuery);
			String hqlQuery2				= 	"update LaundryRequestItemTbl mli2 set status ='"+pstatus+"' where mli2.laundryRequestItemId='"+requestedId+"'";
			Query queryobj1 					=	session.createQuery(hqlQuery1);
			Query queryobj2 					=	session.createQuery(hqlQuery2);
			int i 							=	queryobj.executeUpdate();
			int j 							=	queryobj1.executeUpdate();
			int z 							=	queryobj2.executeUpdate();
			session.getTransaction().commit();
			if(i>0 && j>0 && z>0) {
				flag 						=	true;
			}
			
		} catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}
		finally {
		         if(session.isOpen()){
			session.close();
		         }
		}
		return flag;
		
	}
	
	
}