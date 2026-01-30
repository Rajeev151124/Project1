package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.MasterBuyingGroupTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
/**
 * @author Jayasree.Y
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class BuyingGroupDBAction extends DispatchAction{
	org.apache.log4j.Logger log	=	Logger.getLogger(BuyingGroupDBAction.class);
	BuyingGroupDAO dao		=	new BuyingGroupDAO();
	Utility util 			= 	Utility.getInstance();
	/**
     * @param Insert values into Buying Group Table .
     * @return None.
     */
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{		
			MasterBuyingGroupTbl bean	=	(MasterBuyingGroupTbl)form;		
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				ArrayList<MasterBuyingGroupTbl> list	=	dao.checkGroupAvailability(bean);	
				if(list.size() == 0) {
					bean.setBuyingGroupCode(bean.getBuyingGroupCode().toUpperCase());
					bean.setBuyingGroupDesc(bean.getBuyingGroupDesc().toUpperCase());
					boolean insert       	= 	util.save(bean);
					if(insert) {
						request.setAttribute("status","Buying Group Created Succesfully with Code : "+bean.getBuyingGroupCode().toUpperCase());
					}
				}else {
					request.setAttribute("status","Buying Group Code/Description Already Exist");
					request.setAttribute("formBean",bean);
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
     * @param Reset values into Buying Group Table .
     * @return None.
     */
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
				
		return mapping.findForward("success");
	}
	/**
     * @param Search values into Group Table .
     * @return None.
     */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterBuyingGroupTbl> list			=	new ArrayList<MasterBuyingGroupTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchBG(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
			
			for(MasterBuyingGroupTbl c : list){				
				
				JsonArray row = new JsonArray();
				if(c.getBuyingGroupId()!=null){
					row.add(new JsonPrimitive(c.getBuyingGroupId()));
				}else{
					row.add(new JsonPrimitive(0));
				}
				if(c.getBuyingGroupCode()!=null && !c.getBuyingGroupCode().equals("")){
					row.add(new JsonPrimitive(c.getBuyingGroupCode().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(c.getBuyingGroupDesc()!=null && !c.getBuyingGroupDesc().equals("")){
					row.add(new JsonPrimitive(c.getBuyingGroupDesc().toUpperCase().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getTelephoneNo()!=null){
					row.add(new JsonPrimitive(c.getTelephoneNo()));
				}else{
					row.add(new JsonPrimitive(0));
				}
				if(c.getExtension()!=null){
					row.add(new JsonPrimitive(c.getExtension()));
				}else{
					row.add(new JsonPrimitive(0));
				}
				if(c.getFaxNo()!=null){
					row.add(new JsonPrimitive(c.getFaxNo()));
				}else{
					row.add(new JsonPrimitive(0));
				}
				if(c.getEmailId()!=null && !c.getEmailId().equals("")){
					row.add(new JsonPrimitive(c.getEmailId().toUpperCase()));	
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	/**
     * @param Display values into Group Table .
     * @return None.
     */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		MasterBuyingGroupTbl vo					=	new MasterBuyingGroupTbl();
		String id								=	request.getParameter("buyingGroupId");
		vo										=	dao.getBuyingDetails(id);		
		request.setAttribute("formBean", vo);
		request.setAttribute("buttonText","update");
		return mapping.findForward("display");
	}
	/**
     * @param Update values into Buying Group Table .
     * @return None.
     */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception {
		
		MasterBuyingGroupTbl bean			=	(MasterBuyingGroupTbl) form;
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			ArrayList<MasterBuyingGroupTbl> list	=  	dao.checkGroupAvailability(bean);
			ArrayList oldList					=	new ArrayList();
			
			HttpSession	session					=	request.getSession(false);
			UserProfilesTbl user=	null;
			if(session.getAttribute("LoginUser") != null) {
				user							=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			}
			String genBy						=	util.getDoctorFullName(user.getEmpDetailsTbl());
			long serverTime 					= 	System.currentTimeMillis(); // Get current server time.
			Date resultDate 					= 	new Date(serverTime);
			bean.setUpdatedBy(genBy);
			bean.setUpdatedDate(resultDate);
			
			ArrayList newList					=	new ArrayList();
			String documentId					=	bean.getBuyingGroupCode();	
			if(list.size() == 0) {
				Object[] obj					=	dao.getBuyingGroupDetailsAudit(documentId);
				ClassMetadata hibernateMetadata	= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterBuyingGroupTbl.class);
				oldList 						= 	util.getValuesByTableName("MasterBuyingGroupTbl",obj,hibernateMetadata);		
				boolean isUpdate       			= 	util.update(bean);
				if(isUpdate) {
			    	Object[] obj1				=	dao.getBuyingGroupDetailsAudit(documentId);
			    	newList 					= 	util.getValuesByTableName("MasterBuyingGroupTbl",obj1,hibernateMetadata);
			    	ArrayList updateList		=	new ArrayList();			
					int length					=	0;
					if(oldList.size() >= newList.size()) {
						length					=	oldList.size();
					} if(oldList.size() < newList.size()) {
						length					=	newList.size();
					}
					AuditHeaderConfigTbl audit 	=	new AuditHeaderConfigTbl();
					for(int j=0;j<length;j++) {
						ArrayList oldtableList	=	(ArrayList) oldList.get(j);
						ArrayList newtableList	=	(ArrayList) newList.get(j);
						for(int k=0;k<newtableList.size();k++) {					
						    audit.setDocumentId(documentId);
							audit.setUserProfilesTbl(user);
							audit.setGeneratedDate(resultDate);	
							if(oldtableList.get(0).equals(newtableList.get(0))) {						
								if(!oldtableList.get(k).equals(newtableList.get(k))) {							
									String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
									String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentId+"#Update";	 
									updateList.add(detailDesc);
								}
							} else {						
								String detailDesc		=	(oldtableList.get(k)).toString()+"#delete#";	 
								updateList.add(detailDesc);
							}
						}
					}
					if(updateList.size() > 0) {
						util.updateAudit(audit,updateList,request,"master_buying_group_tbl");
					}
					request.setAttribute("status","Buying Group Updated succesfully with Code : "+bean.getBuyingGroupCode());	
				}
			} else {
		    	request.setAttribute("status","Buying Group Description Already Exist");
				request.setAttribute("formBean",bean);
				request.setAttribute("buttonText","update");
				return mapping.findForward("failure");
		    }
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}
	
}