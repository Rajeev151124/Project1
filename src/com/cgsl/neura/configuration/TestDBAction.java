package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
/**
 * @author Anil Kumar.T
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class TestDBAction  extends DispatchAction {
	TestDAO dao=new TestDAO();
	Utility util = Utility.getInstance();
	/**
	 * To save test details 
     * @param code object .
     * @return string.
     */
	public ActionForward saveTest(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException, SQLException {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				boolean flag							=	false;
				MasterTestTbl bean						=	(MasterTestTbl)form;	
				flag									=	dao.checkRecordAvailability(bean);
				if(flag){
					request.setAttribute("Message","Test Desc Already Exists");
					request.setAttribute("formBean",bean);
				}else{
					if(request.getParameter("sampleCollectionRequried")!=null){
						bean.setSampleCollectionRequried(true);
					}else{
						bean.setSampleCollectionRequried(false);
					}	
					if(request.getParameter("outSourceSampled")!=null){
						bean.setOutSourceSampled(true);
					}else{
						bean.setOutSourceSampled(false);
					}	
					util.save(bean);
					request.setAttribute("Message","Test save successfully with Desc  "+bean.getTestDesc());
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	/**
	 * To search test details 
     * @return list.
     */
	public ActionForward searchTest(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterTestTbl> testList			=	new ArrayList<MasterTestTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		testList					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		List<MasterTestTbl> test 					= 	new LinkedList<MasterTestTbl>();
		for(MasterTestTbl c : testList){
			if(	c.getTestDesc().toLowerCase().contains(param.sSearch.toLowerCase())
				||	c.getExpectedTimeDays().toString().toLowerCase().contains(param.sSearch.toLowerCase())) {
					test.add(c); // add company that matches given search criterion
			}
		}
		iTotalDisplayRecords 						= 	test.size(); // number of companies that match search criterion should be returned
		
		final int sortColumnIndex 					= 	param.iSortColumnIndex;
		final int sortDirection 					= 	param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(test, new Comparator<MasterTestTbl>(){
			//@Override
			public int compare(MasterTestTbl c1, MasterTestTbl c2) {	
				switch(sortColumnIndex){
					case 1:
						return c1.getTestDesc().compareTo(c2.getTestDesc()) * sortDirection;
					case 2:
						return c1.getExpectedTimeDays().compareTo(c2.getExpectedTimeDays()) * sortDirection;					
				}
				return 0;
			}
		});
		if(test.size()< param.iDisplayStart + param.iDisplayLength) {
			test 									= 	test.subList(param.iDisplayStart, test.size());
		} else {
			test 									= 	test.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse 				= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterTestTbl c : testList){
				boolean cFlag						=	false;
				boolean iFlag						=	false;
				if(c.getSampleCollectionRequried()!=null){
					cFlag							=	true;
				}
				if(c.getOutSourceSampled()!=null){
					iFlag							=	true;
				}
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(c.getTestId()));
				row.add(new JsonPrimitive(c.getTestDesc()));
				if(c.getExpectedTimeDays()!=null){
					row.add(new JsonPrimitive(c.getExpectedTimeDays()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(cFlag));
				row.add(new JsonPrimitive(iFlag));				
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 						= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted())
		    	return mapping.findForward("success");
		    else
		    	return null;
		} catch (JsonIOException e) {
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	/**
	 * To display test details by sending test 
     * @param code integer .
     * @return string.
     */
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			MasterTestTbl bean						=	(MasterTestTbl)form;
			bean									=	dao.getTestDetails(bean);
			request.setAttribute("buttonText",new String("update"));
			request.setAttribute("formBean",bean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("display");
	}
	/**
	 * To update test details  
     * @param code object .
     * @return string.
     */
	public ActionForward updateTest(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				boolean flag=false;
				String s="";
				ArrayList oldList						=	new ArrayList();
				HttpSession	session						=	request.getSession(false);
				ArrayList newList						=	new ArrayList();
				MasterTestTbl updateBean				=	(MasterTestTbl)form;
				MasterTestTbl bean						=	dao.getTestDetails(updateBean);
				Integer documentID						=	bean.getTestId();
				flag									=	dao.checkUpdateRecordAvailability(updateBean);
				if(flag){
					 s									=	"Record already exist";
					 request.setAttribute("Message",s);
					 return mapping.findForward("failure");
				}else{
					if(request.getParameter("sampleCollectionRequried")!=null){
						bean.setSampleCollectionRequried(true);
					}else{
						bean.setSampleCollectionRequried(false);
					}	
					if(request.getParameter("outSourceSampled")!=null){
						bean.setOutSourceSampled(true);
					}else{
						bean.setOutSourceSampled(false);
					}
					bean.setTestDesc(updateBean.getTestDesc());
					bean.setExpectedTimeDays(updateBean.getExpectedTimeDays());
					Object[] obj						=	dao.getTestDetailsAudit(documentID);
				    ClassMetadata hibernateMetadata		= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterTestTbl.class);
				    oldList 							= 	util.getValuesByTableName("MasterTestTbl",obj,hibernateMetadata);		
				    boolean updateFlag					=	 util.update(bean);
					if(updateFlag==true){
						Object[] obj1					=	dao.getTestDetailsAudit(documentID);
				    	newList 						= 	util.getValuesByTableName("MasterTestTbl",obj1,hibernateMetadata);
				    	ArrayList updateList			=	new ArrayList();			
						int length						=	0;
						if(oldList.size()>=newList.size()) {
							length						=	oldList.size();
						}if(oldList.size()<newList.size()) {
							length						=	newList.size();
						}
						AuditHeaderConfigTbl audit 		=	new AuditHeaderConfigTbl();
						for(int j=0;j<length;j++) {
							ArrayList oldtableList		=	(ArrayList)oldList.get(j);
							ArrayList newtableList		=	(ArrayList)newList.get(j);
							for(int k=0;k<newtableList.size();k++) {					
							    audit.setDocumentId(documentID.toString());
								UserProfilesTbl user	=	null;
								if(session.getAttribute("LoginUser")!=null){
									user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
								}
								audit.setUserProfilesTbl(user);
								long serverTime 		= 	System.currentTimeMillis(); // Get current server time.
								Date resultdate 		= 	new Date(serverTime);
								audit.setGeneratedDate(resultdate);	
								if(!oldtableList.get(k).equals(newtableList.get(k))) {							
									String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
									String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentID+"#Update";	 
									updateList.add(detailDesc);
								}
							}
						}
						if(updateList.size()>0) {
							util.updateAudit(audit,updateList,request,"master_test_tbl");
						}
						
						 s								=	bean.getTestDesc() + " has been Successfully updated";
						 request.setAttribute("Message",s);
						 return mapping.findForward("success");
					}else{
						s=bean.getTestDesc() + " updation failed";
						 request.setAttribute("Message",s);
						 return mapping.findForward("success");
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			e.printStackTrace();
			request.setAttribute("Message","updation failed");
			return mapping.findForward("success");
		}
		
	}
}