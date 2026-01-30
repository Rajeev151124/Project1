package com.cgsl.neura.bioMedicalWasteManagement;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
import org.apache.struts.util.TokenProcessor;
import org.hibernate.Session;

import com.cgsl.neura.bean.BMWDispensingTbl;
import com.cgsl.neura.bean.BMWFloorwiseHeaderTbl;
import com.cgsl.neura.bean.BMWFloorwiseItemTbl;
import com.cgsl.neura.bean.MasterFloorTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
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

public class RequestForCollectionDBAction extends DispatchAction{
	
	RequestForCollectionDAO dao     				=   new RequestForCollectionDAO();
	Utility	util							=	new Utility();
	org.apache.log4j.Logger log				=	Logger.getLogger(RequestForCollectionDBAction.class);

	public ActionForward save(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		MasterFloorTbl floor	=	null;
		MasterNursingStationTbl mnst = null;
		BMWFloorwiseItemTbl item = null;
		BMWFloorwiseHeaderTbl header =null;
		TokenProcessor tp					=	TokenProcessor.getInstance();
		boolean saveFlag					=	false;
		try{
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			
			if(tp.isTokenValid(request,true)) {
				header = new BMWFloorwiseHeaderTbl();
				Date date				=	new Date();
				header.setGeneratedDateTime(date);
				header.setGeneratedBy(genBy);
				if (request.getParameter("floorValue0") != null && !request.getParameter("floorValue0").equals("")) {
				    floor = new MasterFloorTbl();
				    floor.setFloorId(Integer.parseInt(request.getParameter("floorValue0")));
				    header.setMasterFloorTbl(floor);
				} 
				if (request.getParameter("WardValue0") != null && !request.getParameter("WardValue0").equals("")) {
				    mnst = new MasterNursingStationTbl();
				    mnst.setNursingStationId(Integer.parseInt(request.getParameter("WardValue0")));
				    header.setMasterNursingStationTbl(mnst);
				} 
				header.setCancelFlag((byte)0);
				header.setAcknowledgedFlag((byte)0);
			boolean str	= util.save(header);
			if(str){
				int tokenTblLength	=	Integer.parseInt(request.getParameter("tokenTblLength"));
				for(int i=0;i<tokenTblLength;i++){
				item = new BMWFloorwiseItemTbl();
					if(request.getParameter("bccName"+i)!=null && !request.getParameter("bccName"+i).equals("")){
						
						item	=	new BMWFloorwiseItemTbl();
						item.setColor(request.getParameter("bccName"+i));
					}
					if(request.getParameter("QtyName"+i)!=null && !request.getParameter("QtyName"+i).equals("")){
					 item.setQuantity(Integer.parseInt(request.getParameter("QtyName"+i)));
					}
					if(request.getParameter("wht"+i)!=null && !request.getParameter("wht"+i).equals("")){
						 item.setWeight((request.getParameter("wht"+i)));
						}
					item.setBmwFloorwiseHeaderTbl(header);
					item.setDeleteFlag((byte)0);
					saveFlag			=	util.save(item);
			}
			if(str && saveFlag){
				request.setAttribute("status","Request is Created Successfully With Id:"+header.getBmwId());
			}else{
				request.setAttribute("status","Failed to Save");	
			}
				
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
			}
		}
		catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	public ActionForward update(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		
		BMWFloorwiseHeaderTbl bean =null;
		 
		TokenProcessor tp					=	TokenProcessor.getInstance();
		boolean saveFlag					=	false;
		try{
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(tp.isTokenValid(request,true)) {
				bean = new BMWFloorwiseHeaderTbl();
				if(request.getParameter("headerId")!= null && !request.getParameter("headerId").equals("")) {
					bean 	= (BMWFloorwiseHeaderTbl)util.getObjectWithTwoConditions("BMWFloorwiseHeaderTbl", "bmwId", request.getParameter("headerId"), "", "");
			}
				int tokenTblLength	=	Integer.parseInt(request.getParameter("tokenTblLength"));
				for(int i=0;i<tokenTblLength;i++){
					BMWFloorwiseItemTbl item = null;
					if(request.getParameter("bmwItemId"+i)!=null && !request.getParameter("bmwItemId"+i).equals("")){
						item 	= (BMWFloorwiseItemTbl)util.getObjectWithTwoConditions("BMWFloorwiseItemTbl", "bmwItemId", request.getParameter("bmwItemId"+i), "bmwFloorwiseHeaderTbl.bmwId", request.getParameter("headerId"));
					}
					if(item!=null && !item.equals("")){
						if(request.getParameter("bccName"+i)!=null && !request.getParameter("bccName"+i).equals("")){
							item.setColor(request.getParameter("bccName"+i));
					}
					if(request.getParameter("QtyName"+i)!=null && !request.getParameter("QtyName"+i).equals("")){
							item.setQuantity(Integer.parseInt(request.getParameter("QtyName"+i)));
					}
					if(request.getParameter("wht"+i)!=null && !request.getParameter("wht"+i).equals("")){
						 item.setWeight((request.getParameter("wht"+i)));
						}
						saveFlag			=	util.update(item);
					}else{
						item= new BMWFloorwiseItemTbl();
							if(request.getParameter("bccName"+i)!=null && !request.getParameter("bccName"+i).equals("")){
								item.setColor(request.getParameter("bccName"+i));
							}
							if(request.getParameter("QtyName"+i)!=null && !request.getParameter("QtyName"+i).equals("")){
								item.setQuantity(Integer.parseInt(request.getParameter("QtyName"+i)));
							}
							if(request.getParameter("wht"+i)!=null && !request.getParameter("wht"+i).equals("")){
								 item.setWeight((request.getParameter("wht"+i)));
								}
							item.setBmwFloorwiseHeaderTbl(bean);
							saveFlag			=	util.save(item);
					}
				}
			if(saveFlag){
				request.setAttribute("status","Request is Updated Successfully With Id:"+bean.getBmwId());
			}else{
				request.setAttribute("status","Failed to Update");	
			}
			}
			
		
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	public ActionForward cancelUpdate(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	    BMWFloorwiseHeaderTbl bean = null;
	    TokenProcessor tp = TokenProcessor.getInstance();
	    boolean cancelFlag = false;

	    try {
	        HttpSession userSession = request.getSession(false);
	        UserProfilesTbl user = (UserProfilesTbl) userSession.getAttribute("LoginDetails");
	        String genBy = user.getUserName() + "-";
	        if (user.getEmpDetailsTbl() != null) {
	            genBy = genBy + util.getDoctorFullName(user.getEmpDetailsTbl());
	        }

	        if (tp.isTokenValid(request, true)) {
	            bean = new BMWFloorwiseHeaderTbl();

	            if (request.getParameter("headerId") != null && !request.getParameter("headerId").equals("")) {
	                bean = (BMWFloorwiseHeaderTbl) util.getObjectWithTwoConditions("BMWFloorwiseHeaderTbl", "bmwId", request.getParameter("headerId"), "", "");
	            }

	          
	            if (bean != null) {
	                bean.setCancelFlag((byte) 1);  
	                cancelFlag = util.update(bean);  
	            }

	            int tokenTblLength = Integer.parseInt(request.getParameter("tokenTblLength"));
	            for (int i = 0; i < tokenTblLength; i++) {
	                BMWFloorwiseItemTbl item = null;
	                if (request.getParameter("bmwItemId" + i) != null && !request.getParameter("bmwItemId" + i).equals("")) {	                   
	                    item = (BMWFloorwiseItemTbl) util.getObjectWithTwoConditions("BMWFloorwiseItemTbl", "bmwItemId", request.getParameter("bmwItemId" + i), "bmwFloorwiseHeaderTbl.bmwId", request.getParameter("headerId"));
	                }
	                if (item != null && !item.equals("")) {
	                    /*item.setColor(null);
	                    item.setQuantity(0);
	                    item.setWeight(null);*/
	                    cancelFlag = util.update(item);  // Update the item with the new cancelFlag.
	                }
	            }
	            if (cancelFlag) {
	                request.setAttribute("status", "Request is Canceled Successfully With Id: " + bean.getBmwId());
	            } else {
	                request.setAttribute("status", "Failed to Cancel");
	            }
	        }
	    } catch (Exception e) {
	        util.printStackTraceMessage(e);
	        log.error(e);
	    }

	    return mapping.findForward("failure");
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		Collection<BMWFloorwiseHeaderTbl> list			=	new ArrayList<BMWFloorwiseHeaderTbl>();
		JQueryDataTableParamModel param 				= 	DataTablesParamUtility.getParam(request);
		String sEcho 									= 	param.sEcho;
		SimpleDateFormat sdf	                =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		long pageNo										=	0;
		if(param.iDisplayStart==0){
			pageNo										=	1;
		}else{
			pageNo										=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();
		int iTotalRecords; 
		int iTotalDisplayRecords; 
		JsonArray data 			= 	new JsonArray(); 
		iTotalRecords 			= 	ep.getPageCount();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(BMWFloorwiseHeaderTbl l : list) {
				JsonArray row = new JsonArray();
				String st ="";
				if(l.getMasterFloorTbl()!=null && l.getMasterFloorTbl().getFloorDesc()!=null && l.getMasterNursingStationTbl()!=null && l.getMasterNursingStationTbl().getNursingStationDesc()!=null){
					 st = l.getMasterFloorTbl().getFloorDesc() + "/" + l.getMasterNursingStationTbl().getNursingStationDesc();	
				}
				
				if(l.getBmwId()!=null){
					row.add(new JsonPrimitive(l.getBmwId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(st!=null && !st.equals("")){
					row.add(new JsonPrimitive(st));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(l.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getGeneratedDateTime()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDateTime())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				String status = (l.getCancelFlag() != null   && l.getCancelFlag() == 1) ? "Cancelled" :(l.getAcknowledgedFlag() != null   && l.getAcknowledgedFlag() == 1) ? "Acknowledged": (l.getCancelFlag() != null   && l.getCancelFlag() == 0 && l.getAcknowledgedFlag() != null   && l.getAcknowledgedFlag() == 0) ? "Pending" : "";
				byte cancelFlag = l.getCancelFlag();
				row.add(new JsonPrimitive(status));
				request.setAttribute("cancelFlag", cancelFlag);
				data.add(row);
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		String bmwId					=	 request.getParameter("bmwId");
		if(bmwId != null && bmwId != "") {
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
           if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId()==1288){
				request.setAttribute("buttontext","cancel");
				}else{
				request.setAttribute("buttontext","update");
			}
           
			ArrayList<BMWFloorwiseItemTbl> list	=	dao.display(Integer.parseInt(bmwId));
			if(list!=null && list.size()>0){
				request.setAttribute("list", list);
			}
		}
		return mapping.findForward("display");
	}

	public ActionForward cancel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			Integer headerId= null;
			Date date= new Date();
			String remarks="";
			if(request.getParameter("headerId")!=null && !request.getParameter("headerId").equals("")){
				headerId = Integer.parseInt(request.getParameter("headerId"));
			}
			
			if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
				remarks = request.getParameter("remarks");
			}
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			BMWFloorwiseHeaderTbl hd = (BMWFloorwiseHeaderTbl)util.getObject("BMWFloorwiseHeaderTbl", "bmwId", headerId.toString(), 0, 0);
			if(hd!=null){
				hd.setCancelBy(genBy);
				hd.setCancelDateTime(date);
				hd.setCancelFlag((byte)1);
				hd.setRemarks(remarks);
			}
			boolean falg = util.update(hd);
			if(falg){
				request.setAttribute("status","Cancelled Successfully");
			}else{
				request.setAttribute("status","Failed to Cancel");	
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("successcancel");
    }
	

	
	public ActionForward acknowledged(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			Integer headerId= null;
			Date date= new Date();
			String remarks="";
			if(request.getParameter("headerId")!=null && !request.getParameter("headerId").equals("")){
				headerId = Integer.parseInt(request.getParameter("headerId"));
			}
			
			if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
				remarks = request.getParameter("remarks");
			}
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			BMWFloorwiseHeaderTbl hd = (BMWFloorwiseHeaderTbl)util.getObject("BMWFloorwiseHeaderTbl", "bmwId", headerId.toString(), 0, 0);
			if(hd!=null){
				hd.setAcknowledgedBy(genBy);
				hd.setAcknowledgedFlag((byte)1);
				hd.setAcknowledgedDateTime(date);
				hd.setRemarks(remarks);
			}
			boolean falg = util.update(hd);
			if(falg){
				request.setAttribute("status"," Acknowleged Succesfully");
			}else{
				request.setAttribute("status","Failed to Cancel");	
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("successcancel");
  }
	
	public ActionForward saveDispensing(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		BMWDispensingTbl dispen  = new BMWDispensingTbl();
		TokenProcessor tp					=	TokenProcessor.getInstance();
		boolean saveFlag					=	false;
		Session session				=	null;
		Integer bmwCode 	= null;
		try{
			
			HttpSession userSession	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null ){
				genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			
			if(tp.isTokenValid(request,true)) {
				Date date				=	new Date();
				 session  	=	HibernateUtil.getSessionFactory().openSession();
				 session.beginTransaction();
				 bmwCode =	 (Integer) session.createQuery("select max(b.dispencePick) from BMWDispensingTbl b").uniqueResult();
				 if(bmwCode==null){
					 bmwCode=1;
				 }else{
					 bmwCode=bmwCode+1;
				 }
				 session.close();
				for(int i=0;i<4;i++){
					if(request.getParameter("Quantity"+i)!=null && !request.getParameter("Quantity"+i).equals("") &&  request.getParameter("weightinkgs"+i)!=null && !request.getParameter("weightinkgs"+i).equals("") ){
						dispen.setCollectedDateTime(date);
						//dispen.setCollectedBy(genBy);
						dispen.setDispencePick(bmwCode);
						if(request.getParameter("wasteSegregated")!=null && !request.getParameter("wasteSegregated").equals("Yes")){
							dispen.setWasteSegregatedFlag((byte)1);	//yes
						}else{
							dispen.setWasteSegregatedFlag((byte)0);	//no
						}
						if(request.getParameter("bagsProperlyLabeled")!=null && !request.getParameter("bagsProperlyLabeled").equals("Yes")){
							dispen.setProperlyLabeledFlag((byte)1);	//yes
						}else{
							dispen.setProperlyLabeledFlag((byte)0);	//no
						}
						if(request.getParameter("tiedProperly")!=null && !request.getParameter("tiedProperly").equals("Yes")){
							dispen.setTiedProperlyFlag((byte)1);	//yes
						}else{
							dispen.setTiedProperlyFlag((byte)0);	//no
						}
						if(request.getParameter("collectedFrom")!=null && !request.getParameter("collectedFrom").equals("") ){
							dispen.setCollectedFrom(request.getParameter("collectedFrom"));
						}
						if(request.getParameter("collectedBy")!=null && !request.getParameter("collectedBy").equals("") ){
							dispen.setCollectedBy(request.getParameter("collectedBy"));
						}
						if(request.getParameter("collectfromDate")!=null && !request.getParameter("collectfromDate").equals("")){
							java.util.Date converteddate=util.convertStringToDateFormat(request.getParameter("collectfromDate"));
							dispen.setDispenceDate(converteddate);
						}
						dispen.setQuantity(Integer.parseInt(request.getParameter("Quantity"+i)));
						if(i==0){
							dispen.setColor("Red");
						}else if(i==1){
							dispen.setColor("Yellow");
						}else if(i==2){
							dispen.setColor("Blue");
						}else{
							dispen.setColor("White");
						}
						dispen.setWeight(Integer.parseInt(request.getParameter("weightinkgs"+i)));
						
					}
					saveFlag					=	util.save(dispen);
				}
				
			if(saveFlag){
				request.setAttribute("status","Saved Successfully");
				request.setAttribute("Id",bmwCode);
				request.setAttribute("disbean", dispen);
			}else{
				request.setAttribute("status","Failed to Save");	
			}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}
		catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("saveDispensing");
	}
	public ActionForward deleteBMWItems(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response){  	
		Session		session  		=	HibernateUtil.getSessionFactory().openSession();
		try{
			String msg = "failure";
			Integer bmwItemId=0;
			if(util.isNotEmpty(request.getParameter("bmwItemId")))
				bmwItemId = Integer.parseInt(request.getParameter("bmwItemId"));
			
			session.beginTransaction();
			session.createQuery("update BMWFloorwiseItemTbl e set e.deleteFlag='1' where e.bmwItemId='"+bmwItemId+"' ").executeUpdate(); 
			session.getTransaction().commit();
			
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return mapping.findForward("success");
	}
}
   