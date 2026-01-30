package com.cgsl.neura.configuration;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.AssgnTemplateEmptypeTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterEmpTypeTbl;
import com.cgsl.neura.bean.MasterTemplateDetailsTbl;
import com.cgsl.neura.bean.MasterTemplateTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","unlikely-arg-type"})
	public class TemplateDBAction extends DispatchAction {
		org.apache.log4j.Logger log	= Logger.getLogger(TemplateDBAction.class);
		Utility util			= 	 Utility.getInstance();
		TemplateDAO tdao			=	new TemplateDAO();
		public ActionForward saveTemplate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
			MasterTemplateTbl bean 		=	(MasterTemplateTbl)form;
			MasterDepartmentTbl	dept	=	null;
			int lno=0;
			boolean flag = false;
			try{
				//String	displayType	=	"";
				MasterTemplateDetailsTbl beanDetail = null;
				if(request.getParameter("tbllength")!= null && !request.getParameter("tbllength").equalsIgnoreCase("")){
					lno=Integer.parseInt(request.getParameter("tbllength"));
				}
				if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equalsIgnoreCase("")){
					dept	=	new MasterDepartmentTbl();
					dept.setDeptId(Integer.parseInt(request.getParameter("deptId")));
				}
				if(request.getParameter("templateType")!=null && !request.getParameter("templateType").equalsIgnoreCase("")){
					bean.setTemplateType(request.getParameter("templateType"));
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
				bean.setGeneratedBy(genBy);
				bean.setUpdatedBy(genBy);
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setUpdatedDate(resultdate);
				bean.setMasterDepartmentTbl(dept);
				bean.setTemplateDesc(bean.getTemplateDesc().toUpperCase());
				bean.setActive((byte)1);
				if(bean != null){
					
					flag	= tdao.getSaveValidation(bean);
					if(flag){   
						util.save(bean);
						AssgnTemplateEmptypeTbl assign=null;
						MasterEmpTypeTbl empType=null;
						if(request.getParameterValues("empTypeId")!=null && !request.getParameterValues("empTypeId").equals("")){
							String[] empTyp=request.getParameterValues("empTypeId");
							for(int i=0;i<empTyp.length;i++){
								assign=new AssgnTemplateEmptypeTbl();
								assign.setMasterTemplateTbl(bean);
								empType=new MasterEmpTypeTbl();
								empType.setEmpTypeId(Integer.parseInt(empTyp[i]));
								assign.setMasterEmpTypeTbl(empType);
								util.save(assign);
							}
						}
						for(int i=1;i<=lno;i++){
							
							beanDetail = new MasterTemplateDetailsTbl();
							beanDetail.setMasterTemplateTbl(bean);
							if(request.getParameter("textType"+i)!= null && !request.getParameter("textType"+i).equals("")){
								beanDetail.setTextType(request.getParameter("textType"+i));
							}else{
								beanDetail.setTextType("");
							}
							if(request.getParameter("name"+i)!= null && !request.getParameter("name"+i).equals("")){
								beanDetail.setTextFieldName(request.getParameter("name"+i));
							}else{
								beanDetail.setTextFieldName("");
							}
							if(request.getParameter("field"+i)!= null && !request.getParameter("field"+i).equals("") ){
								beanDetail.setTextFieldValue(request.getParameter("field"+i));
							}else{
								beanDetail.setTextFieldValue("");
							}
							if(request.getParameter("size"+i)!= null && !request.getParameter("size"+i).equals("")){
								beanDetail.setTextSize(Integer.parseInt(request.getParameter("size"+i)));
							}else{
								beanDetail.setTextSize(0);
							}
							if(request.getParameter("opt"+i)!= null && !request.getParameter("opt"+i).equals("")){
								beanDetail.setTextOption(request.getParameter("opt"+i));
							}else{
								beanDetail.setTextOption("");
							}if(request.getParameter("disDir"+i)!= null && !request.getParameter("disDir"+i).equals("")){
								beanDetail.setDirection(request.getParameter("disDir"+i));
							}else{
								beanDetail.setDirection("");
							}
							if(request.getParameter("row"+i)!= null && !request.getParameter("row"+i).equals("")){
								beanDetail.setRowCount(Integer.parseInt(request.getParameter("row"+i)));
							}else{
								beanDetail.setRowCount(0);
							}
							if(request.getParameter("column"+i)!= null && !request.getParameter("column"+i).equals("")){
								beanDetail.setColumnCount(Integer.parseInt(request.getParameter("column"+i)));
							}else{
								beanDetail.setColumnCount(0);
							}
							beanDetail.setGeneratedBy(genBy);
							beanDetail.setUpdatedBy(genBy);
							beanDetail.setGeneratedDate(resultdate);
							beanDetail.setUpdatedDate(resultdate);
							if(beanDetail != null){
								util.save(beanDetail);
							}
						}
						request.setAttribute("status","Template created successfully "+ bean.getTemplateDesc());
													    	    
					}else{
						request.setAttribute("status","Template already exist");	
					}
				}
			}catch(Exception e){
				e.printStackTrace();
				log.error(e);
			}
			return mapping.findForward("success");
		}
		
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterTemplateTbl> templateList		=	new ArrayList<MasterTemplateTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	tdao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		templateList			=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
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
				
				for(MasterTemplateTbl c : templateList){
					JsonArray row = new JsonArray();
						row.add(new JsonPrimitive(c.getTemplateId()));
					if(c.getTemplateDesc() !=null ){
						row.add(new JsonPrimitive(c.getTemplateDesc().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getMasterDepartmentTbl()!=null && c.getMasterDepartmentTbl().getDepartmentDesc()!=null ){
						row.add(new JsonPrimitive(c.getMasterDepartmentTbl().getDepartmentDesc().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getTemplateType()!=null && !c.getTemplateType().equals("") ){
						row.add(new JsonPrimitive(c.getTemplateType().toUpperCase()));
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
	
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		return mapping.findForward("success");
	
}
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		String	templateId	=	"";//integer value
		MasterTemplateTbl	template		=	new MasterTemplateTbl();
		MasterDepartmentTbl	dept			=	new MasterDepartmentTbl();
		if(request.getParameter("templateId")!=null && !request.getParameter("templateId").equals("")){
			templateId	=	request.getParameter("templateId");
		}
		ArrayList<MasterTemplateDetailsTbl> list		= 	util.tableDetailsOrderById("MasterTemplateDetailsTbl", "masterTemplateTbl.templateId", templateId,"templateDetailsId");
		if(list.size()>0){
			MasterTemplateDetailsTbl	bean	=(MasterTemplateDetailsTbl)list.get(0);	
			if(bean.getMasterTemplateTbl()!=null){
				template.setTemplateId(bean.getMasterTemplateTbl().getTemplateId());
				template.setTemplateDesc(bean.getMasterTemplateTbl().getTemplateDesc());
				if(bean.getMasterTemplateTbl().getTemplateType()!=null && !bean.getMasterTemplateTbl().getTemplateType().equals("")){
					template.setTemplateType(bean.getMasterTemplateTbl().getTemplateType());
				}
				if(bean.getMasterTemplateTbl().getMasterDepartmentTbl()!=null){
					dept.setDeptId(bean.getMasterTemplateTbl().getMasterDepartmentTbl().getDeptId());
					if(bean.getMasterTemplateTbl().getMasterDepartmentTbl().getDepartmentDesc()!=null && !bean.getMasterTemplateTbl().getMasterDepartmentTbl().getDepartmentDesc().equals("")){
						dept.setDepartmentDesc(bean.getMasterTemplateTbl().getMasterDepartmentTbl().getDepartmentDesc());
					}
					template.setMasterDepartmentTbl(dept);
				}
				Set<Integer>	s	=	tdao.getEmployeesList(templateId);
				template.setAssgnTemplateEmptypeTbl(s);
				request.setAttribute("template", template);
			}
			request.setAttribute("templateDetails", list);
		}
		return mapping.findForward("display");
	}
	
	public ActionForward updateTemplate(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		MasterTemplateTbl bean 		=	(MasterTemplateTbl)form;
		MasterDepartmentTbl	dept	=	null;
		int lno=0;
		boolean flag = false;
		try{
			MasterTemplateDetailsTbl beanDetail = null;
			if(request.getParameter("tbllength")!= null && !request.getParameter("tbllength").equalsIgnoreCase("")){
				lno=Integer.parseInt(request.getParameter("tbllength"));
			}
			if(request.getParameter("deptId")!=null && !request.getParameter("deptId").equalsIgnoreCase("")){
				dept	=	new MasterDepartmentTbl();
				dept.setDeptId(Integer.parseInt(request.getParameter("deptId")));
			}
			if(request.getParameter("templateType")!=null && !request.getParameter("templateType").equalsIgnoreCase("")){
				bean.setTemplateType(request.getParameter("templateType"));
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
			bean.setGeneratedBy(genBy);
			bean.setUpdatedBy(genBy);
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 			=	new java.util.Date(serverTime);
			bean.setGeneratedDate(resultdate);
			bean.setUpdatedDate(resultdate);
			bean.setMasterDepartmentTbl(dept);
			bean.setTemplateType(bean.getTemplateType());
			bean.setActive((byte)1);
			if(bean != null){
				
				flag	=	tdao.getUpdateActiveValue(bean);
				if(flag){   
					util.save(bean);
					AssgnTemplateEmptypeTbl assign=null;
					MasterEmpTypeTbl empType=null;
					if(request.getParameterValues("empTypeId")!=null && !request.getParameterValues("empTypeId").equals("")){
						String[] empTyp=request.getParameterValues("empTypeId");
						for(int i=0;i<empTyp.length;i++){
							assign=new AssgnTemplateEmptypeTbl();
							assign.setMasterTemplateTbl(bean);
							empType=new MasterEmpTypeTbl();
							empType.setEmpTypeId(Integer.parseInt(empTyp[i]));
							assign.setMasterEmpTypeTbl(empType);
							util.save(assign);
						}
					}
					for(int i=1;i<=lno;i++){
						
						beanDetail = new MasterTemplateDetailsTbl();
						beanDetail.setMasterTemplateTbl(bean);
						if(request.getParameter("textType"+i)!= null && !request.getParameter("textType"+i).equals("")){
							beanDetail.setTextType(request.getParameter("textType"+i));
						}else{
							beanDetail.setTextType("");
						}
						if(request.getParameter("name"+i)!= null && !request.getParameter("name"+i).equals("")){
							beanDetail.setTextFieldName(request.getParameter("name"+i));
						}else{
							beanDetail.setTextFieldName("");
						}
						if(request.getParameter("field"+i)!= null && !request.getParameter("field"+i).equals("") ){
							beanDetail.setTextFieldValue(request.getParameter("field"+i));
						}else{
							beanDetail.setTextFieldValue("");
						}
						if(request.getParameter("size"+i)!= null && !request.getParameter("size"+i).equals("")){
							beanDetail.setTextSize(Integer.parseInt(request.getParameter("size"+i)));
						}else{
							beanDetail.setTextSize(0);
						}
						if(request.getParameter("opt"+i)!= null && !request.getParameter("opt"+i).equals("")){
							beanDetail.setTextOption(request.getParameter("opt"+i));
						}else{
							beanDetail.setTextOption("");
						}if(request.getParameter("disDir"+i)!= null && !request.getParameter("disDir"+i).equals("")){
							beanDetail.setDirection(request.getParameter("disDir"+i));
						}else{
							beanDetail.setDirection("");
						}
						if(request.getParameter("row"+i)!= null && !request.getParameter("row"+i).equals("")){
							beanDetail.setRowCount(Integer.parseInt(request.getParameter("row"+i)));
						}else{
							beanDetail.setRowCount(0);
						}
						if(request.getParameter("column"+i)!= null && !request.getParameter("column"+i).equals("")){
							beanDetail.setColumnCount(Integer.parseInt(request.getParameter("column"+i)));
						}else{
							beanDetail.setColumnCount(0);
						}
						beanDetail.setGeneratedBy(genBy);
						beanDetail.setUpdatedBy(genBy);
						beanDetail.setGeneratedDate(resultdate);
						beanDetail.setUpdatedDate(resultdate);
						if(beanDetail != null){
							util.save(beanDetail);
						}
					}
					request.setAttribute("status","Template Updated successfully "+ bean.getTemplateDesc());
				}else{
					request.setAttribute("status","Template Updation Failed");	
				}
			}
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}
}