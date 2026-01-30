package com.cgsl.neura.master;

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

import com.cgsl.neura.bean.CssdSendSetDetailsTbl;
import com.cgsl.neura.bean.MasterPackagingTbl;
import com.cgsl.neura.bean.MasterSetTbl;
import com.cgsl.neura.bean.MasterSterilizationTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked"})
public class CssdMiscellaneousDBAction extends DispatchAction{
	CssdMiscellaneousDAO dao     			=   new CssdMiscellaneousDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(CssdMiscellaneousDBAction.class);
	SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdf1					=	new SimpleDateFormat("dd/MM/yyyy");
	
	public ActionForward saveMiscellaneous(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
			CssdSendSetDetailsTbl cssdmisc				=	new CssdSendSetDetailsTbl() ;
			MasterPackagingTbl		mspack				=	new MasterPackagingTbl();
			MasterSetTbl			msset				=	new MasterSetTbl();
			MasterSterilizationTbl	mssteril			=	new MasterSterilizationTbl();
			HttpSession session							=	request.getSession(false);
			UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+user.getEmpDetailsTbl();
			}
			if(request.getParameter("odate")!=null && !request.getParameter("odate").equals("")){
				cssdmisc.setDateOfRequest(sdf.parse(request.getParameter("odate")));
			}
			if(request.getParameter("expDate")!=null && !request.getParameter("expDate").equals("")){
				cssdmisc.setExpiryDate(sdf1.parse(request.getParameter("expDate")));
			}
			if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
				cssdmisc.setSetName(request.getParameter("setName"));
			}
			if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
				msset.setSetId(Long.parseLong(request.getParameter("setId")));
				cssdmisc.setMasterSetTbl(msset);
			}
			if(request.getParameter("typeSterilization")!=null && !request.getParameter("typeSterilization").equals("")){
				mssteril.setSterlId(Long.parseLong(request.getParameter("typeSterilization")));
				cssdmisc.setMasterSterilizationTbl(mssteril);
			}
			if(request.getParameter("packageType")!=null && !request.getParameter("packageType").equals("")){
				mspack.setPackId(Long.parseLong(request.getParameter("packageType")));
				cssdmisc.setMasterPackagingTbl(mspack);
			}
			if(request.getParameter("batchno")!=null && !request.getParameter("batchno").equals("")){
				cssdmisc.setBatchNo((request.getParameter("batchno")));
			}
			if(request.getParameter("quantity")!=null && !request.getParameter("quantity").equals("")){
				cssdmisc.setRequestQty(Long.parseLong(request.getParameter("quantity")));
			}
			if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
				String comments = request.getParameter("comments");    //sohaib
				String newcomm=comments.replaceAll("\\s+", " ");
				cssdmisc.setComments(newcomm);
			}
			if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
				cssdmisc.setSentBy(request.getParameter("loginBy"));
			}
			cssdmisc.setStatus("Miscllaneous");
			cssdmisc.setCaptureFrom("CssdMiscellaneous");
			cssdmisc.setIsExpired((byte)0);
			cssdmisc.setGeneratedBy(genBy);
			cssdmisc.setGeneratedDate(new Date(System.currentTimeMillis()));
			 boolean update = util.save(cssdmisc);
			 if(update) {
	        request.setAttribute("status","Successfully Miscllaneous Details Saved ");
					return mapping.findForward("success");
				}
			 else {
				request.setAttribute("status","Transaction Failed");
			}
			return mapping.findForward("failure");
		}catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
		}
	 public ActionForward searchCssdMaterials(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		 
         Collection<Object[]> list	=	new ArrayList<Object[]>();
         String setId		=	request.getParameter("setId");
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
					pageNo				=	1;
				}else{
					pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
				}
				EntityWithPageCount ep	=	dao.searchCssdMaterilas(setId, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
						// reference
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
				} catch (JsonIOException e) {
					log.error(e);
					response.setContentType("text/html");
					response.getWriter().print(e.getMessage());
					return mapping.findForward("failure");
				}
      }

}
