package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;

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
import com.cgsl.neura.bean.MasterTestgroupTbl;
import com.cgsl.neura.bean.MasterTestgroupTestTbl;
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
public class TestGroupDBAction extends DispatchAction {
	TestGroupDAO dao									=	new TestGroupDAO();
	Utility util										=	Utility.getInstance();
	/**
	 * To save testgroup details 
     * @param code object .
     * @return string.
     */
	public ActionForward saveTestGroup(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterTestgroupTbl bean						=	(MasterTestgroupTbl)form;
				MasterTestTbl test							=	new MasterTestTbl();
				boolean flag								=	false;
				boolean testFlag							=	dao.checkRecordAvailability(bean);
		        if(testFlag==false){
		        	Integer testGroupId 					=	dao.saveTestGroup(bean);
		        	int i=0;
		        	String check[]							=	request.getParameterValues("checkbox");
		        	if(check.length!=0){
		        		MasterTestgroupTestTbl testVo=null;
		        		while(i<check.length){
		        			testVo							=	new MasterTestgroupTestTbl();
			        		test.setTestId(Integer.parseInt(check[i]));
			        		testVo.setMasterTestTbl(test);
			        		bean.setTestgroupId(testGroupId);
			        		testVo.setMasterTestgroupTbl(bean);
			        		flag							=	util.save(testVo);
			        		i++;
		        		}
		        	}
		        }
		        if(testFlag){
		        	String msg								=	"Duplicate blood group name";
					request.setAttribute("Message",msg);
		        }else{
		        	if(flag){
						String msg							=	"Successfully saved";
						request.setAttribute("Message",msg); 
			        }else{
			        	String msg							=	"Test Group not saved ";
						request.setAttribute("Message",msg);
			        }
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
	 * To search testgroup details 
     * @return list.
     */
	public ActionForward searchTestGroup(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterTestgroupTbl> testList			=	new ArrayList<MasterTestgroupTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		testList				=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 					= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterTestgroupTbl c : testList){
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(c.getTestgroupId()));
				row.add(new JsonPrimitive(c.getTestGroupDesc()));
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 							= 	response.getWriter();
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
	 * To display testgroup details by sending test 
     * @param code integer .
     * @return string.
     */
	public ActionForward displayTestGroup(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			MasterTestgroupTbl bean						=	(MasterTestgroupTbl)form;
			MasterTestgroupTbl vo						=	new MasterTestgroupTbl();
			vo=dao.getTestGroupDetails(bean);
			ArrayList list 								= 	util.getTestGroupAssinmrntListByTestGroupId(bean.getTestgroupId());
			request.setAttribute("testGroupBean",vo);
			request.setAttribute("testList",list);
		}catch(Exception e){
			e.printStackTrace();
		}
	 return mapping.findForward("display");	
	}
	/**
	 * To update testgroup details  
     * @param code object .
     * @return string.
     */
	public ActionForward updateTestGroup(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				
				MasterTestgroupTbl bean=(MasterTestgroupTbl)form;
				ArrayList oldList							=	new ArrayList();
				HttpSession	session							=	request.getSession(false);
				ArrayList newList							=	new ArrayList();
				MasterTestTbl test							=	new MasterTestTbl();
				boolean flag								=	false;
				int i										=	0;
				boolean testFlag							=	dao.checkRecordAvailabilityForUpdate(bean);
				if(testFlag==false){
					MasterTestgroupTbl vo					= 	new MasterTestgroupTbl();
					vo=dao.getTestGroupDetails(bean);
					vo.setTestGroupDesc(bean.getTestGroupDesc());
					Integer documentID											=	vo.getTestgroupId();
					Object[] obj							=	dao.getTestGroupDetailsAudit(documentID);
				    ClassMetadata hibernateMetadata			= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterTestgroupTbl.class);
				    oldList 								= 	util.getValuesByTableName("MasterTestgroupTbl",obj,hibernateMetadata);
					boolean updateflag=util.update(bean);
					if(updateflag){
						Object[] obj1						=	dao.getTestGroupDetailsAudit(documentID);
				    	newList 							= 	util.getValuesByTableName("MasterTestgroupTbl",obj1,hibernateMetadata);
				    	ArrayList updateList				=	new ArrayList();			
						int length							=	0;
						if(oldList.size()>=newList.size()) {
							length							=	oldList.size();
						}if(oldList.size()<newList.size()) {
							length							=	newList.size();
						}
						AuditHeaderConfigTbl audit 			=	new AuditHeaderConfigTbl();
						for(int j=0;j<length;j++) {
							ArrayList oldtableList			=	(ArrayList)oldList.get(j);
							ArrayList newtableList			=	(ArrayList)newList.get(j);
							for(int k=0;k<newtableList.size();k++) {					
							    audit.setDocumentId(documentID.toString());
								UserProfilesTbl user		=	null;
								if(session.getAttribute("LoginUser")!=null){
									user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
								}
								audit.setUserProfilesTbl(user);
								long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
								Date resultdate 			= 	new Date(serverTime);
								audit.setGeneratedDate(resultdate);	
								if(!oldtableList.get(k).equals(newtableList.get(k))) {							
									String spliting[]		=	String.valueOf(newtableList.get(k)).split("#");
									String detailDesc		=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentID+"#Update";	 
									updateList.add(detailDesc);
								}
							}
						}
						if(updateList.size()>0) {
							util.updateAudit(audit,updateList,request,"master_testgroup_tbl");
						}
						dao.delete(vo);
						String check[]						=	request.getParameterValues("checkbox");
			        	if(check.length!=0){
			        		MasterTestgroupTestTbl testVo=null;
				        	while(i<check.length){
				        		testVo						=	new MasterTestgroupTestTbl();
				        		test.setTestId(Integer.parseInt(check[i]));
				        		testVo.setMasterTestTbl(test);
				        		testVo.setMasterTestgroupTbl(vo);
				        		flag						=	util.save(testVo);
				        		i++;
				        	}
				        }
			        	if(flag){
			        		String msg						=	"Test Group updated successfully";
							request.setAttribute("Message",msg);
			        	}else{
			        		String msg						=	"Test Group updation failed";
							request.setAttribute("Message",msg);
			        	}
						
					}
				}else{
					String msg								=	"Test Group already exists";
					request.setAttribute("Message",msg);  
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
}