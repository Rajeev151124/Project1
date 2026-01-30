package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.util.ArrayList;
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
import com.cgsl.neura.bean.MasterDocumentTypeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
/**
 * @author 
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked",	"rawtypes","unlikely-arg-type"})
public class DocumentTypeDBAction extends DispatchAction {
	DocumentTypeDao dDao=new DocumentTypeDao();
	Utility util=Utility.getInstance();
	/**
	 * save the details of document type
     * @param code Object .
     * @return String.
     */
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session										=	request.getSession(false);
				int count=0;
				String msg="";
				int flag3=0;
				boolean flag=false;
				int flag4=0;
				MasterDocumentTypeTbl dVO								=	(MasterDocumentTypeTbl)form;
				MasterDocumentTypeTbl mdvo								=	new MasterDocumentTypeTbl();
				Integer documentId=0;
				if(request.getParameter("reverseType")!=null && !request.getParameter("reverseType").equals("")){
					documentId											=	Integer.parseInt(request.getParameter("reverseType"));
					mdvo.setDocumentTypeId(documentId);
					dVO.setMasterDocumentTypeTbl(mdvo);
				}
				
				if(request.getParameter("block")!=null){
					dVO.setIsBlock((byte)1);
				}else{
					dVO.setIsBlock((byte)0);
				}
				UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
				dVO.setMasterServiceEntityTbl(user.getMasterServiceEntityTbl());
				dVO.setMasterLocationTbl(user.getMasterLocationTbl());
				count													= 	dDao.checkDetails(dVO);
				if(count>0){
					msg													=	"Already exixts with this code";
					request.setAttribute("status",msg);
					request.setAttribute("dvo",dVO);
					request.setAttribute("msg","msg");
				}else{//start1
					if(dVO.getMasterDocumentTypeTbl()!=null){
						if(!dVO.getMasterDocumentTypeTbl().equals("") ){//START2
							flag3										=	dDao.isitReversDocument(dVO);
							if(flag3>0){
							   flag4									=	2;
							}else{
								flag									=	util.save(dVO);
							}
						}//START2
					}
					
					else{
						flag											=	util.save(dVO);
					}
					if(flag==true && flag4==0){
						msg												=	"Successfully Created with Code ";
						request.setAttribute("status",msg);
						request.setAttribute("statusId",dVO.getDocumentTypeCode());
					}else if(flag==false && flag4==0){
						msg												=	"Failed to create";
						request.setAttribute("status",msg);
						request.setAttribute("statusId",dVO.getDocumentTypeCode());
					}else if(flag4==2&& flag==false){
						msg												=	"This Document type already a Reverse Document type to another Document type.So please choose another Document type";
						request.setAttribute("status",msg);
						request.setAttribute("dvo",dVO);
						request.setAttribute("statusId",dVO.getDocumentTypeCode());
					}
					
				}//start1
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
	 * search the document types
     * @param code .
     * @return list.
     */
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		ArrayList<MasterDocumentTypeTbl> list	 =	new ArrayList<MasterDocumentTypeTbl>();
		list							 =	util.search("MasterDocumentTypeTbl");	
		JQueryDataTableParamModel param  =	DataTablesParamUtility.getParam(request);
		String sEcho					 =	param.sEcho;
		int iTotalRecords; 
		int iTotalDisplayRecords; 
		JsonArray data 					 =	new JsonArray(); 
		iTotalRecords 					 =	list.size();
		List<MasterDocumentTypeTbl> docList 	 =	new LinkedList<MasterDocumentTypeTbl>();
		for(MasterDocumentTypeTbl c : list){
			if(	c.getDocumentTypeCode().toLowerCase().contains(param.sSearch.toLowerCase())
			||
			(c.getDocumentTypeDesc()!=null && c.getDocumentTypeDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
			||
			(c.getMasterDocumentTypeTbl()!=null && c.getMasterDocumentTypeTbl().getDocumentTypeDesc().toLowerCase().contains(param.sSearch.toLowerCase()))
			)
			{
				docList.add(c); 
			}
		}
		iTotalDisplayRecords 			 =	docList.size(); 
		final int sortColumnIndex 		 =	param.iSortColumnIndex;
		final int sortDirection 		 =	param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(docList, new Comparator<MasterDocumentTypeTbl>(){
			public int compare(MasterDocumentTypeTbl c1, MasterDocumentTypeTbl c2) {	
				switch(sortColumnIndex){
					case 0:
						return c1.getDocumentTypeId().compareTo(c2.getDocumentTypeId()) * sortDirection;
					case 1:
						return c1.getDocumentTypeCode().compareTo(c2.getDocumentTypeCode()) * sortDirection;
					case 2:
						return c1.getDocumentTypeDesc().compareTo(c2.getDocumentTypeDesc()) * sortDirection;
					case 3:
						if(c1.getMasterDocumentTypeTbl()!=null){
							return c1.getMasterDocumentTypeTbl().getDocumentTypeDesc().compareTo(c2.getMasterDocumentTypeTbl().getDocumentTypeDesc()) * sortDirection;
						}else{
							return 0;
						}
				}
				return 0;
			}
		});
		if(docList.size()< param.iDisplayStart + param.iDisplayLength) {
				docList 				 =	docList.subList(param.iDisplayStart, docList.size());
		}else {
				docList 				 =	docList.subList(param.iDisplayStart, param.iDisplayStart + param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse      =	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			for(MasterDocumentTypeTbl c : docList){
				String rdoc="";
				if(c.getMasterDocumentTypeTbl()!=null){
					rdoc=c.getMasterDocumentTypeTbl().getDocumentTypeDesc();
				}
				JsonArray row  =  new JsonArray();
				row.add(new JsonPrimitive(c.getDocumentTypeId()));
				row.add(new JsonPrimitive(c.getDocumentTypeCode().toUpperCase()));
				row.add(new JsonPrimitive(c.getDocumentTypeDesc().toUpperCase()));
				row.add(new JsonPrimitive(rdoc));
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out   =	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    }else{
		    	return null;
		    }
		}catch (JsonIOException e) {
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	/**
	 * display the details of document type
     * @param code Object .
     * @return String.
     */
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			MasterDocumentTypeTbl bean								=	(MasterDocumentTypeTbl)form;
			bean													=	dDao.searchDocumentTypeDetails(bean);
			request.setAttribute("dvo",bean);
			request.setAttribute("buttonText","update");	
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("display");
	}
	/**
	 * update the details of document type
     * @param code Object .
     * @return String.
     */
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			HttpSession session											=	request.getSession(false);
			int count													=	0;
			String msg													=	"";
			int flag3													=	0;
			boolean flag1												=	false;
			int flag5													=	0;
			MasterDocumentTypeTbl dvo									=	(MasterDocumentTypeTbl)form;
			MasterDocumentTypeTbl mdvo									=	new MasterDocumentTypeTbl();
			Integer documentId											=	0;
			if(request.getParameter("reverseType")!=null && !request.getParameter("reverseType").equals("")){
				documentId=Integer.parseInt(request.getParameter("reverseType"));
				mdvo.setDocumentTypeId(documentId);
				dvo.setMasterDocumentTypeTbl(mdvo);
			} else {
				dvo.setMasterDocumentTypeTbl(null);
			}
			if(request.getParameter("block")!=null){
				dvo.setIsBlock((byte)1);
			}else{
				dvo.setIsBlock((byte)0);
			}
			UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
			dvo.setMasterServiceEntityTbl(user.getMasterServiceEntityTbl());
			dvo.setMasterLocationTbl(user.getMasterLocationTbl());
			count														=	dDao.checkDetails(dvo);
	//		Start Before Update
			ArrayList oldList											=	new ArrayList();
			ArrayList newList											=	new ArrayList();
			String documentID											=	dvo.getDocumentTypeCode();
			if(count>0){
				msg														=	"Already exixts with this code";
				request.setAttribute("status",msg);
				request.setAttribute("dvo",dvo);
				request.setAttribute("buttonText",new String("update"));
			}else{//start 1
					//start view change history
				Object[] obj											=	dDao.getDocumentTypeDetailsAudit(documentID);
			    ClassMetadata hibernateMetadata							= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterDocumentTypeTbl.class);
			    oldList 												= 	util.getValuesByTableName("MasterDocumentTypeTbl",obj,hibernateMetadata);
	//				 End Before Update	---  	Calling update method Start
			    if(dvo.getMasterDocumentTypeTbl()!=null){
					if(!dvo.getMasterDocumentTypeTbl().equals("") ){
						flag3											=	dDao.isitReversDocument(dvo);
						if(flag3>0){
							flag5										=	2;
						}else{
							// flag4=true;
							 flag1										=	util.update(dvo);//dao.updateDocumentAccDetails(dvo);
						}
					}
			    }else{
			    	flag1												=	util.update(dvo);
			    }
			    if(flag1==true && flag5==0){
	//			Ending update method   ---  	 Start After Update			
			    	Object[] obj1										=	dDao.getDocumentTypeDetailsAudit(documentID);
			    	newList 											= 	util.getValuesByTableName("MasterDocumentTypeTbl",obj1,hibernateMetadata);
			    	ArrayList updateList								=	new ArrayList();			
					int length											=	0;
					if(oldList.size()>=newList.size()) {
						length											=	oldList.size();
					}if(oldList.size()<newList.size()) {
						length											=	newList.size();
					}
					AuditHeaderConfigTbl audit 							=	new AuditHeaderConfigTbl();
					for(int j=0;j<length;j++) {
						ArrayList oldtableList							=	(ArrayList)oldList.get(j);
						ArrayList newtableList							=	(ArrayList)newList.get(j);
						for(int k=0;k<newtableList.size();k++) {					
						    audit.setDocumentId(documentID);
							audit.setUserProfilesTbl(user);
							long serverTime 							= 	System.currentTimeMillis(); // Get current server time.
							Date resultdate 							= 	new Date(serverTime);
							audit.setGeneratedDate(resultdate);	
							if(oldtableList.get(4).equals(newtableList.get(4))) {						
								if(!oldtableList.get(k).equals(newtableList.get(k))) {							
									String spliting[]					=	String.valueOf(newtableList.get(k)).split("#");
									String detailDesc					=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentID+"#Update";
									updateList.add(detailDesc);
								}
							}else {
								if(!oldtableList.get(k).equals(newtableList.get(k))) {
									String spliting[]					=	String.valueOf(newtableList.get(k)).split("#");
									String detailDesc						=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentID+"#delete#";
									updateList.add(detailDesc);
								}
							}
						}
					}
					if(updateList.size()>0) {
						util.updateAudit(audit,updateList,request,"master_document_type_tbl");
					}
	//							End After Update	
					msg													=	"Record is upadated successfully";
					request.setAttribute("status",msg);
			    }else if(flag1==false && flag5==0){
			    	msg													=	"Failed to update";
			    	request.setAttribute("status",msg);
			    }else if(flag1==false && flag5==2){
			    	msg													=	"This Document type already a Reverse Document type to another Document type.So please choose another Document type";
			    	request.setAttribute("status",msg);
			    	request.setAttribute("dvo",dvo);
			    	request.setAttribute("buttonText",new String("update"));
			    }
			} 	//start1
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}		
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		request.setAttribute("documentList",null);
		request.setAttribute("dvo", null);
		return mapping.findForward("success");
	}			 
}