package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;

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
import com.cgsl.neura.bean.MasterAccountGroupTbl;
import com.cgsl.neura.bean.MasterAccountTypeTbl;
import com.cgsl.neura.bean.MasterGlAccountTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterTaxTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

@SuppressWarnings({"unchecked",	"rawtypes"})
public class GLAccountDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(GLAccountDBAction.class);
	Utility util = Utility.getInstance();
	GLAccountDao dao = new GLAccountDao();
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterGlAccountTbl glvo					=	 (MasterGlAccountTbl)form;
			MasterServiceEntityTbl msetbl 			=    new MasterServiceEntityTbl();
			MasterAccountGroupTbl magtbl		    =    new MasterAccountGroupTbl();
			int serviceEntityId 					=    Integer.parseInt(request.getParameter("serviceEntity"));
			int accountGroupId 						=    Integer.parseInt(request.getParameter("accountGroup"));
			MasterTaxTbl tax						=	 new MasterTaxTbl();
			if(request.getParameter("taxCode")!=null && !request.getParameter("taxCode").equals("")){
				tax.setTaxId(Integer.parseInt(request.getParameter("taxCode")));
				glvo.setMasterTaxTbl(tax);
			}
			String accType = request.getParameter("accountType");
			glvo.setAccountType(accType);
			if(request.getParameter("relevantCashflow")!=null){
				glvo.setRelevantCashflow((byte)1);
			}else{
				glvo.setRelevantCashflow((byte)0);
			}
			MasterAccountTypeTbl acType			=	 new MasterAccountTypeTbl();
			if(request.getParameter("reconciliationAccount")!=null && !request.getParameter("reconciliationAccount").equals("")){
				acType.setAccountTypeId(Integer.parseInt(request.getParameter("reconciliationAccount")));
				glvo.setMasterAccountTypeTbl(acType);
			}
			msetbl.setServiceEntityId(serviceEntityId);
			glvo.setMasterServiceEntityTbl(msetbl);
			magtbl.setAccountGroupId(accountGroupId);
			glvo.setMasterAccountGroupTbl(magtbl);
			boolean isGLtoAG						=	dao.checkGLCodeinAG(glvo);
			if(isGLtoAG){
				boolean isGLAvail 					= 	dao.checkGLCodeAvailability(glvo);
				if(!isGLAvail){
					boolean insert 		 			= 	util.save(glvo);
					if(insert){
						request.setAttribute("status","G/L Account created succesfully with code : "+glvo.getGlAccountCode());
					}else{
						request.setAttribute("status","Failed to Create G/L Account");
					}
				}else{
					request.setAttribute("status","G/L Account Code Already Exist");
				}
			}else{
				request.setAttribute("status","Gl Account Code is out of Account Group Range");
				request.setAttribute("glBean",glvo);
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");	
		}
		return mapping.findForward("success");	
	}
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		request.setAttribute("glAccountList",null);
		request.setAttribute("glform",null);
		return mapping.findForward("success");
	}
	
	/*search page methods*/
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		Collection<MasterGlAccountTbl> list			=	new ArrayList<MasterGlAccountTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(MasterGlAccountTbl c : list){
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(c.getGlAccountId()));
				row.add(new JsonPrimitive(c.getGlAccountCode().toUpperCase()));
				row.add(new JsonPrimitive(c.getGlAccountLongDesc()));
				row.add(new JsonPrimitive(c.getMasterAccountGroupTbl().getAccountGroupDesc().toUpperCase()));
				row.add(new JsonPrimitive(c.getMasterServiceEntityTbl().getServiceEntityDesc().toUpperCase()));
				row.add(new JsonPrimitive(c.getMasterAccountTypeTbl().getAccountTypeDesc().toUpperCase()));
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
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		MasterGlAccountTbl glvo					=	(MasterGlAccountTbl)form;
		String glAccountId							=	request.getParameter("glAccountId");
		glvo									    =	dao.getGLDetails(glvo,glAccountId);
		request.setAttribute("glform", glvo);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
		
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			MasterGlAccountTbl gvo			  	 =	(MasterGlAccountTbl)form;
			int company							 =	Integer.parseInt(request.getParameter("company"));
			int acctGrp							 =	Integer.parseInt(request.getParameter("acctGrp"));
			String accType 						 = 	request.getParameter("accountType");
			gvo.setAccountType(accType);
			long gl_id= Long.parseLong(request.getParameter("glAccountID"));
			gvo.setGlAccountId(gl_id);
			MasterServiceEntityTbl msetbl        =    new MasterServiceEntityTbl();
			msetbl.setServiceEntityId(company);
			gvo.setMasterServiceEntityTbl(msetbl);
			MasterAccountGroupTbl magtbl = new MasterAccountGroupTbl();
			magtbl.setAccountGroupId(acctGrp);
			gvo.setMasterAccountGroupTbl(magtbl);
			if(request.getParameter("relevantCashflow")!=null){
				gvo.setRelevantCashflow((byte)1);
			}else{
				gvo.setRelevantCashflow((byte)0);
			}
			MasterAccountTypeTbl acType			=	 new MasterAccountTypeTbl();
			if(request.getParameter("reconciliationAccount")!=null && !request.getParameter("reconciliationAccount").equals("")){
				acType.setAccountTypeId(Integer.parseInt(request.getParameter("reconciliationAccount")));
				gvo.setMasterAccountTypeTbl(acType);
			}
			MasterTaxTbl tax						=	 new MasterTaxTbl();
			if(request.getParameter("taxCode")!=null && !request.getParameter("taxCode").equals("")){
				tax.setTaxId(Integer.parseInt(request.getParameter("taxCode")));
				gvo.setMasterTaxTbl(tax);
			}
			ArrayList oldList						=	new ArrayList();
			ArrayList newList						=	new ArrayList();
			String documentID					    =	gvo.getGlAccountCode();
			Object[] bean							=	dao.getMasterGLAccountTblDetailsAudit(documentID,company);
			ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterGlAccountTbl.class);
			oldList 								= 	util.getValuesByTableName("MasterGlAccountTbl",bean,hibernateMetadata);	
			boolean isUpdate 						=	util.update(gvo);
			if(isUpdate) {
				Object[] bean1						=	dao.getMasterGLAccountTblDetailsAudit(documentID,company);
				newList 							= 	util.getValuesByTableName("MasterGlAccountTbl",bean1,hibernateMetadata);
				ArrayList updateList				=	new ArrayList();			
				int length							=	0;
				if(oldList.size()>=newList.size()) {
					length							=	oldList.size();
				}if(oldList.size()<newList.size()) {
					length							=	newList.size();
				}
				AuditHeaderConfigTbl  audit =  new AuditHeaderConfigTbl();
				for(int j=0;j<length;j++) {
					ArrayList oldtableList			=	(ArrayList)oldList.get(j);
					ArrayList newtableList			=	(ArrayList)newList.get(j);
					for(int k=0;k<newtableList.size();k++) {					
					    audit.setDocumentId(documentID);
						UserProfilesTbl user=null;
						HttpSession userSession							=	request.getSession(false);
						if(userSession.getAttribute("LoginUser")!=null){
							user									=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
						}
						audit.setUserProfilesTbl(user);
						long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
						Date resultdate 			= 	new Date(serverTime);
						audit.setGeneratedDate(resultdate);	
						if(oldtableList.get(3).equals(newtableList.get(3))) {						
							if(!oldtableList.get(k).equals(newtableList.get(k))) {							
								String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
								String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentID+"#Update";	 
								updateList.add(detailDesc);
							}
						}else {						
							String detailDesc		=	(oldtableList.get(k)).toString()+"#delete#";	 
							updateList.add(detailDesc);
						}
					}
				}					
				if(updateList.size()>0) {
					util.updateAudit(audit,updateList,request,"master_gl_account_tbl");
				}
				request.setAttribute("status","Updated successfully with ID : "+gvo.getGlAccountId());
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}	
	
}