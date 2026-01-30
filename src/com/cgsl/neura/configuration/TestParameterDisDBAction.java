package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Session;

import com.cgsl.neura.bean.AssignParametersTbl;
import com.cgsl.neura.bean.DischargeSummaryTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterDischargeSummaryTbl;
import com.cgsl.neura.bean.MasterHumanTypeTbl;
import com.cgsl.neura.bean.MasterTestParametersTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.MasterUomSpTbl;
import com.cgsl.neura.bean.ParametersValueTbl;
import com.cgsl.neura.bean.PatientAutoFollowUpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.ShedulingDetailsTbl;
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
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})

public class TestParameterDisDBAction extends DispatchAction{
	Utility util=Utility.getInstance();
	TestParameterDisDAO dao = new TestParameterDisDAO();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
	/**
	 * To save test parameter details 
     * @param code object .
     * @return string.
     */
	public ActionForward saveTestParameter(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{  
			MasterTestParametersTbl bean = (MasterTestParametersTbl)form;
		MasterUomSpTbl uomBean	=	null;  
			boolean flag = false;
			HttpSession userSession		=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
			bean.setGeneratedBy(genBy);
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);
			bean.setGeneratedDate(resultdate);
			bean.setGeneratedTime(resultdate);
			bean.setUpdatedBy(null);
			bean.setUpdatedDatetime(null);	
			
			
			
			if(request.getParameter("resultType")!=null && !request.getParameter("resultType").equals("")){
				if(request.getParameter("resultType").equalsIgnoreCase("Value")){
					flag	=	 true;
					bean.setResultType(request.getParameter("resultType"));
					if(request.getParameter("uom")!=null && !request.getParameter("uom").equals("")){
						uomBean	=	new MasterUomSpTbl();
						uomBean.setUomSpId(Integer.parseInt(request.getParameter("uom")));
					}
				}else if(request.getParameter("resultType").equalsIgnoreCase("Fixed")){
					bean.setResultType(request.getParameter("resultType"));
					if(request.getParameter("qualitativeResult")!=null && !request.getParameter("qualitativeResult").equals("")){
						bean.setQualitativeResult(request.getParameter("qualitativeResult"));
					}
				}else if(request.getParameter("resultType").equalsIgnoreCase("Template")|| request.getParameter("resultType").equalsIgnoreCase("Editor")){
					bean.setResultType(request.getParameter("resultType"));
					if(request.getParameter("templeteData")!=null && !request.getParameter("templeteData").equals("")){
						bean.setQualitativeResult(request.getParameter("templeteData"));
					}
					if(request.getParameter("editorData")!=null && !request.getParameter("editorData").equals("")){
						bean.setQualitativeResult(request.getParameter("editorData"));
					}
				}
				if(bean.getParamShortDesc()!=null && !bean.getParamShortDesc().equals("")){
				}
				if(request.getParameter("testComments")!=null && !request.getParameter("testComments").equals("")){
				}
				bean.setMasterUomSpTbl(uomBean);
				Byte b = Byte.parseByte(request.getParameter("nablValue"));
				if(b==0){
				    bean.setNablValue(b);
				}else{
					bean.setNablValue((byte)1);
				}
			}
			boolean checkFlag = true;
			checkFlag = dao.checkRecordAvailability(bean);
			
			if(checkFlag){
				boolean saveFlag = util.save(bean);
			 
				if(saveFlag){
					request.setAttribute("status","Successfully created the Test Parameter: "+bean.getParameterLongDesc());
					
					if(flag){
						int tableLength	=	0;
						if(request.getParameter("tablelength")!=null && !request.getParameter("tablelength").equals("")){
							tableLength	=	Integer.parseInt(request.getParameter("tablelength"));
						}
						
						ParametersValueTbl param	=	null;
						MasterHumanTypeTbl hum	    =	null;
						for (int i = 1; i <= tableLength; i++) {
							param	=	new ParametersValueTbl();
							if(request.getParameter("prefix"+i)!=null && !request.getParameter("prefix"+i).equals("")){
								param.setPrefix(request.getParameter("prefix"+i));
							}
							//for param description
							if(request.getParameter("prefixdesc"+i)!=null && !request.getParameter("prefixdesc"+i).equals("")){
								
								param.setPrefixDesc(request.getParameter("prefixdesc"+i));
							}
							if(request.getParameter("humType"+i)!=null && !request.getParameter("humType"+i).equals("")){
								hum	=	new MasterHumanTypeTbl();
								hum.setHumanTypeId(Integer.parseInt(request.getParameter("humType"+i)));
								param.setMasterHumanTypeTbl(hum);
							}
							if(request.getParameter("oper1"+i)!=null && !request.getParameter("oper1"+i).equals("")){
								param.setOperator1(request.getParameter("oper1"+i));
							}
							if(request.getParameter("fromAge"+i)!=null && !request.getParameter("fromAge"+i).equals("")){
								param.setFromAge(Long.parseLong(request.getParameter("fromAge"+i)));
							}
							if(request.getParameter("fromUnit"+i)!=null && !request.getParameter("fromUnit"+i).equals("")){
								param.setUnitFromAge(request.getParameter("fromUnit"+i));
							}
							if(request.getParameter("oper2"+i)!=null && !request.getParameter("oper2"+i).equals("")){
								param.setOperator2(request.getParameter("oper2"+i));
							}
							if(request.getParameter("toAge"+i)!=null && !request.getParameter("toAge"+i).equals("")){
								param.setToAge(Long.parseLong(request.getParameter("toAge"+i)));
							}
							if(request.getParameter("toUnit"+i)!=null && !request.getParameter("toUnit"+i).equals("")){
								param.setUnitToAge(request.getParameter("toUnit"+i));
							}
							if(request.getParameter("oper3"+i)!=null && !request.getParameter("oper3"+i).equals("")){
								param.setOperator3(request.getParameter("oper3"+i));
							}
							if(request.getParameter("value1"+i)!=null && !request.getParameter("value1"+i).equals("")){
								param.setValue1(Double.parseDouble(request.getParameter("value1"+i)));
							}
							if(request.getParameter("oper4"+i)!=null && !request.getParameter("oper4"+i).equals("")){
								param.setOperator4(request.getParameter("oper4"+i));
							}
							if(request.getParameter("value2"+i)!=null && !request.getParameter("value2"+i).equals("")){
								param.setValue2(Double.parseDouble(request.getParameter("value2"+i)));
							}
							if(request.getParameter("suffix"+i)!=null && !request.getParameter("suffix"+i).equals("")){
								param.setSuffix(request.getParameter("suffix"+i));
							}
							param.setMasterTestParametersTbl(bean);
							 util.save(param);
						}
					}
				} else {
					request.setAttribute("status","Fail to Create Test Parameter: "+bean.getParameterLongDesc());
				}
			}else{
				request.setAttribute("status","Test Parameter already exists with this Code/Description");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	/**
	 * To save Discharge Summary details 
     * @param code object .
     * @return string.
     */
	
	
	
	public ActionForward saveDischargeSummary(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{  
			MasterDischargeSummaryTbl bean = (MasterDischargeSummaryTbl)form;
			HttpSession userSession		=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
			bean.setGeneratedBy(genBy);
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);
			bean.setGeneratedDate(resultdate);
			bean.setUpdatedBy(null);
			bean.setUpdateDate(null);
			bean.setFlag((byte)1);
			boolean saveFlag = false;
			if(request.getParameter("discDesc")!=null && !request.getParameter("discDesc").equals("")){
				bean.setDiscDesc(request.getParameter("discDesc").toUpperCase());
			}
			if(request.getParameter("editorData")!=null && !request.getParameter("editorData").equals("")){
				bean.setEditorData(request.getParameter("editorData"));
			}
			boolean checkFlag = true;
			checkFlag = dao.checkRecordAvailability1(bean);
			
			
			if(checkFlag){
				saveFlag=util.save(bean);	
				if(saveFlag){
					request.setAttribute("status","Successfully created the Discharge Summary: "+bean.getDiscDesc());
					
				} else {
					request.setAttribute("status","Fail to Create Discharge Summary: "+bean.getDiscDesc());
				}
			}else{
				request.setAttribute("status","Discharge Summary already exists with this Code/Description");
			}
		}catch(Exception e){
			e.printStackTrace();
		}	
			return mapping.findForward("success");
	}
	/**
	 * To search test parameter details 
     * @return list.
     */
	public ActionForward searchTestParameter(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterTestParametersTbl> list		=	new ArrayList<MasterTestParametersTbl>();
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
			
			for(MasterTestParametersTbl c : list){
				boolean cFlag=false;
				boolean iFlag=false;
			
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(c.getTestParamId()));
				row.add(new JsonPrimitive(c.getParameterLongDesc()));
				if(c.getParamShortDesc() != null && !c.getParamShortDesc().equals("")){
					row.add(new JsonPrimitive(c.getParamShortDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				row.add(new JsonPrimitive(cFlag));
				row.add(new JsonPrimitive(iFlag));
				if(c.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(c.getGeneratedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(c.getUpdatedBy()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(c.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getUpdatedDatetime()!=null){
					row.add(new JsonPrimitive(sdf.format(c.getUpdatedDatetime())));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	/**
	 * To search Discharge Summary details 
     * @return list.
     */
	public ActionForward searchDischargeSummary(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		Collection<MasterDischargeSummaryTbl> list		=	new ArrayList<MasterDischargeSummaryTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchDischarge(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(MasterDischargeSummaryTbl c : list){
				
				JsonArray row = new JsonArray();
				row.add(new JsonPrimitive(c.getDisSummaryId()));
				
				row.add(new JsonPrimitive(c.getDiscDesc().toUpperCase()));
				
				if(c.getGeneratedBy()!=null){
					row.add(new JsonPrimitive(c.getGeneratedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(c.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(c.getUpdatedBy().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(c.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(c.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(c.getUpdateDate()!=null){
					row.add(new JsonPrimitive(sdf.format(c.getUpdateDate())));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

	/**
	 * To display test parameter details by sending test parameter id
     * @param code integer .
     * @return string.
     */
	public ActionForward displayTestParameter(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		ArrayList list	=	null;
		try{  
			MasterTestParametersTbl bean = (MasterTestParametersTbl)form;
			bean = dao.display(bean);
			if(bean!=null && bean.getTestParamId()!=null){
				list	=	util.tableDetails("ParametersValueTbl", "masterTestParametersTbl.testParamId",bean.getTestParamId().toString());
			}
			request.setAttribute("testParamBean",bean);
			request.setAttribute("parameterValList",list);
			request.setAttribute("update","update");
		}catch(Exception e){e.printStackTrace();
		}
		return mapping.findForward("displayPage");
	}
	
	/**
	 * To display Discharge summary details by sending discharge summary id
     * @param code integer .
     * @return string.
     */
	public ActionForward displayDischargeSummary(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{  
			MasterDischargeSummaryTbl bean = (MasterDischargeSummaryTbl)form;
			bean = dao.display(bean);
			
			request.setAttribute("dischSummBean",bean);
			request.setAttribute("update","update");
		}catch(Exception e){e.printStackTrace();
		}
		return mapping.findForward("displayPage");
	}
	
	public ActionForward updateTestParameter(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{  
 			MasterTestParametersTbl bean = (MasterTestParametersTbl)form;
		MasterUomSpTbl uomBean	=	null;  
			boolean flag = false;
			if(request.getParameter("resultType")!=null && !request.getParameter("resultType").equals("")){
				if(request.getParameter("resultType").equalsIgnoreCase("Value")){
					flag	=	 true;
					bean.setResultType(request.getParameter("resultType"));
					if(request.getParameter("uom")!=null && !request.getParameter("uom").equals("")){
						uomBean	=	new MasterUomSpTbl();
						uomBean.setUomSpId(Integer.parseInt(request.getParameter("uom")));
					}
					
				}else if(request.getParameter("resultType").equalsIgnoreCase("Fixed")){
					bean.setResultType(request.getParameter("resultType"));
					if(request.getParameter("qualitativeResult")!=null && !request.getParameter("qualitativeResult").equals("")){
						bean.setQualitativeResult(request.getParameter("qualitativeResult"));
						if(bean.getTestParamId()!=null && !bean.getTestParamId().equals("")){
							dao.deleteParamsValues(bean.getTestParamId());
						}
						bean.setMasterUomSpTbl(null);
					}
				}else if(request.getParameter("resultType").equalsIgnoreCase("Template")){
					bean.setResultType(request.getParameter("resultType"));
					if(request.getParameter("templeteData")!=null && !request.getParameter("templeteData").equals("")){
						bean.setQualitativeResult(request.getParameter("templeteData"));
						
						if(bean.getTestParamId()!=null && !bean.getTestParamId().equals("")){
							dao.deleteParamsValues(bean.getTestParamId());
						}
					}
				}else if(request.getParameter("resultType").equalsIgnoreCase("Editor")){
					bean.setResultType(request.getParameter("resultType"));
					if(request.getParameter("editorData")!=null && !request.getParameter("editorData").equals("")){
						bean.setQualitativeResult(request.getParameter("editorData"));
						
						if(bean.getTestParamId()!=null && !bean.getTestParamId().equals("")){
							dao.deleteParamsValues(bean.getTestParamId());
						}
					}
				}
				
			
				bean.setMasterUomSpTbl(uomBean);
				Byte b = Byte.parseByte(request.getParameter("nablValue"));
				if(b==0){
				    bean.setNablValue(b);
				}else{
					bean.setNablValue((byte)1);
				}
			}
			boolean checkFlag = dao.checkRecordAvailability(bean);
			if(checkFlag){
				boolean updateFlag = util.update(bean);
				HttpSession userSession					=	request.getSession(false);
				UserProfilesTbl user						=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy							=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setUpdatedBy(genBy);
				bean.setUpdatedDatetime(resultdate);
				if(updateFlag){
					request.setAttribute("status","Successfully Updated the Test Parameter: "+bean.getParameterLongDesc());
					if(flag){
						int tableLength	=	1;
						if(request.getParameter("tablelength")!=null && !request.getParameter("tablelength").equals("")){
							tableLength	=	Integer.parseInt(request.getParameter("tablelength"));
						}
						ParametersValueTbl param	=	null;
						MasterHumanTypeTbl hum	    =	null;
						for (int i = 1; i <= tableLength; i++) {
							param	=	new ParametersValueTbl();
							
							if(request.getParameter("parametersVauleId"+i)!=null && !request.getParameter("parametersVauleId"+i).equals("")){
								param.setParametersValueId(Long.parseLong(request.getParameter("parametersVauleId"+i)));
							}
							if(request.getParameter("prefix"+i)!=null && !request.getParameter("prefix"+i).equals("")){
								param.setPrefix(request.getParameter("prefix"+i));
							}
							//for param description
							if(request.getParameter("prefixdesc"+i)!=null && !request.getParameter("prefixdesc"+i).equals("")){
								
								param.setPrefixDesc(request.getParameter("prefixdesc"+i));
							}
							if(request.getParameter("humType"+i)!=null && !request.getParameter("humType"+i).equals("")){
								hum	=	new MasterHumanTypeTbl();
								hum.setHumanTypeId(Integer.parseInt(request.getParameter("humType"+i)));
								param.setMasterHumanTypeTbl(hum);
							}
							if(request.getParameter("oper1"+i)!=null && !request.getParameter("oper1"+i).equals("")){
								param.setOperator1(request.getParameter("oper1"+i));
							}
							if(request.getParameter("fromAge"+i)!=null && !request.getParameter("fromAge"+i).equals("")){
								param.setFromAge(Long.parseLong(request.getParameter("fromAge"+i)));
							}
							if(request.getParameter("fromUnit"+i)!=null && !request.getParameter("fromUnit"+i).equals("")){
								param.setUnitFromAge(request.getParameter("fromUnit"+i));
							}
							if(request.getParameter("oper2"+i)!=null && !request.getParameter("oper2"+i).equals("")){
								param.setOperator2(request.getParameter("oper2"+i));
							}
							if(request.getParameter("toAge"+i)!=null && !request.getParameter("toAge"+i).equals("")){
								param.setToAge(Long.parseLong(request.getParameter("toAge"+i)));
							}
							if(request.getParameter("toUnit"+i)!=null && !request.getParameter("toUnit"+i).equals("")){
								param.setUnitToAge(request.getParameter("toUnit"+i));
							}
							if(request.getParameter("oper3"+i)!=null && !request.getParameter("oper3"+i).equals("")){
								param.setOperator3(request.getParameter("oper3"+i));
							}
							if(request.getParameter("value1"+i)!=null && !request.getParameter("value1"+i).equals("")){
								param.setValue1(Double.parseDouble(request.getParameter("value1"+i)));
							}
							if(request.getParameter("oper4"+i)!=null && !request.getParameter("oper4"+i).equals("")){
								param.setOperator4(request.getParameter("oper4"+i));
							}
							if(request.getParameter("value2"+i)!=null && !request.getParameter("value2"+i).equals("")){
								param.setValue2(Double.parseDouble(request.getParameter("value2"+i)));
							}
							if(request.getParameter("suffix"+i)!=null && !request.getParameter("suffix"+i).equals("")){
								param.setSuffix(request.getParameter("suffix"+i));
							}
							if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
								bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
							}
							if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
								bean.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
							}
							if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
								bean.setGeneratedBy(request.getParameter("genBy"));
							}
							param.setMasterTestParametersTbl(bean);
							
							if(param.getParametersValueId()!=null && !param.getParametersValueId().equals("")){
								util.update(param);
							}else{
								util.save(param);
							}
						}
					}
				} else {
					request.setAttribute("status","Fail to Update Test Parameter: "+bean.getParameterLongDesc());
				}
			}else{
				request.setAttribute("status","Test Parameter already exists with desc: "+bean.getParameterLongDesc());
				//request.setAttribute("TestParamID",bean.getParameterLongDesc());
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	
	
	
	
	/**
	 * To update Discharge Summary details  
     * @param code object .
     * @return string.
     */
	public ActionForward updateDischargeSummary(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			String fromDate1="";
			java.util.Date fromDate=null;
			MasterDischargeSummaryTbl bean = (MasterDischargeSummaryTbl)form;		
			boolean updateFlag = false;
			if(request.getParameter("discDesc")!=null && !request.getParameter("discDesc").equals("")){
				bean.setDiscDesc(request.getParameter("discDesc").toUpperCase());
			}
			if(request.getParameter("editorData")!=null && !request.getParameter("editorData").equals("")){
				bean.setEditorData(request.getParameter("editorData"));
			}
			if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
				bean.setGeneratedBy(request.getParameter("genBy"));
			}
			
			if(request.getParameter("genDate")!=null){
				fromDate1		=	request.getParameter("genDate");
			}
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
				bean.setGeneratedDate(fromDate);
			}
			boolean checkFlag = true;
			checkFlag = dao.checkRecordAvailability1(bean);
			
			if(checkFlag){
				
				HttpSession userSession					=	request.getSession(false);
				UserProfilesTbl user						=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy							=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setUpdatedBy(genBy);
				bean.setFlag((byte)1);
				bean.setUpdateDate(resultdate);
				updateFlag=util.update(bean);
				if(updateFlag){
					request.setAttribute("status","Successfully updated the Discharge Summary: "+bean.getDiscDesc());
							
				} else {
					request.setAttribute("status","Fail to update Discharge Summary: "+bean.getDiscDesc());
				}
			}else{
				request.setAttribute("status","Discharge Summary already exists with this Code/Description");
			}
		}catch(Exception e){
			e.printStackTrace();
		}	
		return mapping.findForward("success");
	}
	
	/*Assignment of test to test parameter*/
	/**
	 * To save test parameter and test 
     * @param code object .
     * @return string.
     */
	public ActionForward save(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
		   	AssignParametersTbl bean 					= 	(AssignParametersTbl)form;
		   	MasterTestTbl test							= 	new MasterTestTbl();
		   	MasterTestParametersTbl testparam			= 	new MasterTestParametersTbl();
		   	String desc									=	"";
		   	if(request.getParameter("testID")!=null && !request.getParameter("testID").equals("")){
		   		test.setTestId(Integer.parseInt(request.getParameter("testID")));
		   		bean.setMasterTestTbl(test);
		   	}
		   	boolean flag 								= 	dao.checkAssignRecordAvailability(bean);
		   	HttpSession session			=	request.getSession(false);
		   	UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");	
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
		    if(!flag){
				String values[] 						=	request.getParameterValues("testParameters");
				if(values.length>0){
			    	for(int i=0;i<values.length;i++){
			    		testparam.setTestParamId(Integer.parseInt(values[i]));
			    		bean.setMasterTestParametersTbl(testparam);
			    		bean.setGeneratedBy(genBy);
						util.save(bean);
					}
			    	desc 								= 	util.getTestDescFromTestId(test.getTestId());
					request.setAttribute("Success","Successfully assigned test parameters to test :"+desc);
					request.setAttribute("TestParamAssignBean",null);	 
				}
		   	}else{
				request.setAttribute("Success","Tests already assigned for test :"+desc);
				request.setAttribute("TestParamAssignBean",null);	 
		   	}
		   }catch(Exception e){request.setAttribute("Success","FCR");}
	    return mapping.findForward("success");
	}
	/**
	 * To reset 
     * @param code object .
     * @return 
     */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			request.setAttribute("TestParamAssignBean",null);
		}catch(Exception e){}
		return mapping.findForward("success");
	}
	/**
	 * To get test parameter list by test 
     * @param code object .
     * @return .
     */
	public ActionForward search(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{
			AssignParametersTbl bean 					= 	(AssignParametersTbl)form;
			MasterTestTbl test							= 	new MasterTestTbl();
			if(request.getParameter("testID")!=null && !request.getParameter("testID").equals("")){
		   		test.setTestId(Integer.parseInt(request.getParameter("testID")));
		   		bean.setMasterTestTbl(test);
		   	}
			String listOfParameters 					= 	dao.search(bean);
			String desc = util.getTestDescFromTestId(bean.getMasterTestTbl().getTestId());
			if(!listOfParameters.equals("")){
				request.setAttribute("ListOfParameters",listOfParameters);
				request.setAttribute("update","update");
			}else{
				request.setAttribute("Success","There are no Testparameters for this Test :"+desc);
			}
			request.setAttribute("TestParamAssignBean",bean);
		}catch(Exception e){}
		return mapping.findForward("success");
	}
	/**
	 * To update test parameter and test 
     * @param code object .
     * @return string.
     */
	public ActionForward update(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		String desc					="";
		try{
			AssignParametersTbl bean 					= 	(AssignParametersTbl)form;
			MasterTestTbl test							= 	new MasterTestTbl();
			MasterTestParametersTbl testparam			=	new MasterTestParametersTbl();
			if(request.getParameter("testID")!=null && !request.getParameter("testID").equals("")){
				test.setTestId(Integer.parseInt(request.getParameter("testID")));
				bean.setMasterTestTbl(test);
			}
			desc										=	util.getTestDescFromTestId(bean.getMasterTestTbl().getTestId());
			dao.delete(bean);
			HttpSession session			=	request.getSession(false);
		   	UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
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
			String values[] 							=	request.getParameterValues("testParameters");
			if(values.length>0){
				for(int i=0;i<values.length;i++){
					testparam.setTestParamId(Integer.parseInt(values[i]));
		    		bean.setMasterTestParametersTbl(testparam);
		    		bean.setGeneratedBy(genBy);
					util.save(bean);
				}
				request.setAttribute("Success","Successfully update the Test Parameter for Test: "+desc);
			}
			request.setAttribute("TestParamAssignBean",null);
		}catch(Exception e){
			request.setAttribute("Success","Fail to update the Test Parameter for Test: "+desc);
		}
		return mapping.findForward("success");
	}
	public DischargeSummaryTbl getObjectWithThreeConditions(String val1,String val2,Integer val3){
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		DischargeSummaryTbl obj = null;
		try{
			session.beginTransaction();
			 obj 			= 	(DischargeSummaryTbl) session.createQuery(" from DischargeSummaryTbl m where m.flag='"+val3+"' and m.patientDetailsTbl.patientId='"+val1+"' and m.episodeDetailsTbl.episodeId='"+val2+"' ").uniqueResult();
			 session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
    	}finally{
			if(session.isOpen()){session.close();}
		}
		return obj;
	}
	public ActionForward fetch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		try{  
			String pat = "";
			String epi = "";
			if(request.getParameter("patientId")!=null)
			{
				pat=request.getParameter("patientId");
			}
			if(request.getParameter("episodeId")!=null)
			{
				epi=request.getParameter("episodeId");
			}
			MasterDischargeSummaryTbl bean = null;
			DischargeSummaryTbl savebean = null;
			PatientAutoFollowUpTbl appointDateBean	=	null;
			if(request.getParameter("disSummaryId")!=null && !request.getParameter("disSummaryId").equals("")){
				savebean = (DischargeSummaryTbl)getObjectWithThreeConditions(pat,epi,1);
				if(savebean!=null){
					appointDateBean = (PatientAutoFollowUpTbl)util.getObjectWithTwoConditions("PatientAutoFollowUpTbl", "patientDetailsTbl.patientId", pat, "episodeDetailsTbl.episodeId", epi);
					if(appointDateBean!=null && appointDateBean.getAutofollowupdate()!=null){
						request.setAttribute("appointmentDate",sdf.format(appointDateBean.getAutofollowupdate()));
					}
				}else{
					bean = (MasterDischargeSummaryTbl)util.getObject("MasterDischargeSummaryTbl", "disSummaryId", "", Integer.parseInt(request.getParameter("disSummaryId")), 0l);
				}
			}else{
				//on clicking on DS tab this condition executed
				savebean = (DischargeSummaryTbl)getObjectWithThreeConditions(pat,epi,1);
				if(savebean==null){
					//this is for default empty  templete selection
					bean = (MasterDischargeSummaryTbl)util.getObject("MasterDischargeSummaryTbl", "disSummaryId", "",13, 0l);
				}
				if(savebean!=null){
					appointDateBean = (PatientAutoFollowUpTbl)util.getObjectWithTwoConditions("PatientAutoFollowUpTbl", "patientDetailsTbl.patientId", pat, "episodeDetailsTbl.episodeId", epi);
					if(appointDateBean!=null && appointDateBean.getAutofollowupdate()!=null){
						request.setAttribute("appointmentDate",sdf.format(appointDateBean.getAutofollowupdate()));
					}
				}
				
			}
			
			request.setAttribute("dischSummBean",bean);
			request.setAttribute("patientId1", pat);
			request.setAttribute("episodeId1", epi);
			request.setAttribute("savedDSBean",savebean);
			//request.setAttribute("update","update");
		}catch(Exception e){
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	
	public ActionForward save1(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		
		try{  
			DischargeSummaryTbl bean = (DischargeSummaryTbl)form;
			PatientDetailsTbl pat   = null;
			EpisodeDetailsTbl epi	= null;
			ShedulingDetailsTbl sd = null;
			
			MasterDepartmentTbl deptAdmiting	= 	null;
			MasterDepartmentTbl deptAttending	= 	null;
			MasterDepartmentTbl deptPrimary		= 	null;
			EmpDetailsTbl empAdmiting 			=	null;
			EmpDetailsTbl empAttending 			=	null;
			EmpDetailsTbl empPrimary 			=	null;
			String followupAdvice = "";
			HttpSession userSession		=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
			bean.setGeneratedBy(genBy);
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);
			bean.setGeneratedDate(resultdate);	
			bean.setUpdatedBy(null);
			bean.setUpdateDate(null);
			bean.setFlag((byte)1);
			boolean saveFlag = false;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals(""))
			{
				pat = new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
			}
			bean.setPatientDetailsTbl(pat);	
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals(""))
			{
				epi = new EpisodeDetailsTbl();
				epi.setEpisodeId(request.getParameter("episodeId"));
			}
			bean.setEpisodeDetailsTbl(epi);	
			if(request.getParameter("scheduleId")!=null && !request.getParameter("scheduleId").equals(""))
			{
				sd = new ShedulingDetailsTbl();
				sd.setShedulingId(request.getParameter("scheduleId"));
			}
			
			bean.setShedulingDetailsTbl(sd);	
			
			if(request.getParameter("followupAdvice")!=null && !request.getParameter("followupAdvice").equals(""))
			{
				followupAdvice=request.getParameter("followupAdvice");
			}
			bean.setFollowupAdvice(followupAdvice);
			
			
			if(request.getParameter("consultingDoctor") != null && !request.getParameter("consultingDoctor").equals("")) {
				empAttending 		=	 new EmpDetailsTbl();
				empAttending.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor")));
			}
			if(request.getParameter("deptId") != null && !request.getParameter("deptId").equals("")) {
				deptAttending 	=	new MasterDepartmentTbl();
				deptAttending.setDeptId(Integer.parseInt(request.getParameter("deptId") ));	
			}
			bean.setEmpDetailsTbl(empAttending);
			bean.setMasterDepartmentTbl(deptAttending);

			//Admiting Doctor
			if(request.getParameter("deptId1") != null && !request.getParameter("deptId1").equals("")) {
				deptAdmiting 	=	new MasterDepartmentTbl();
				deptAdmiting.setDeptId(Integer.parseInt(request.getParameter("deptId1") ));		
			}
			bean.setMasterDepartmentTbl1(deptAdmiting);
			if(request.getParameter("consultingDoctor1") != null && !request.getParameter("consultingDoctor1").equals("")) {
				empAdmiting 		=	 new EmpDetailsTbl();
				empAdmiting.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor1")));
			}
			bean.setEmpDetailsTbl1(empAdmiting);
			if(request.getParameter("deptId2") != null && !request.getParameter("deptId2").equals("")) {
				deptPrimary 	=	new MasterDepartmentTbl();
				deptPrimary.setDeptId(Integer.parseInt(request.getParameter("deptId2") ));
			}
			bean.setMasterDepartmentTbl2(deptPrimary);
			if(request.getParameter("consultingDoctor2") != null && !request.getParameter("consultingDoctor2").equals("")) {
				empPrimary 		=	 new EmpDetailsTbl();
				empPrimary.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor2")));
			}
			bean.setEmpDetailsTbl2(empPrimary);
			
			if(request.getParameter("editorData")!=null && !request.getParameter("editorData").equals("")){
				bean.setEditorData(request.getParameter("editorData"));
			}
			
			boolean checkFlag = true;
						
			if(checkFlag){
				saveFlag=util.save(bean);	
				if(saveFlag){
					request.setAttribute("status","Successfully created the Discharge Summary");
					
					request.setAttribute("dischargeSummaryId",bean.getDisSummaryId());
					
					
				} else {
					request.setAttribute("status","Fail to Create Discharge Summary");
				}
				
				if(saveFlag){
					if(request.getParameter("appointmentDate")!=null && !request.getParameter("appointmentDate").equals("")){
						PatientAutoFollowUpTbl  patAutoTbl = new PatientAutoFollowUpTbl();
						patAutoTbl.setPatientDetailsTbl(pat);
						patAutoTbl.setEpisodeDetailsTbl(epi);
						patAutoTbl.setAutofollowupdate(sdf.parse(request.getParameter("appointmentDate")));
						patAutoTbl.setGeneratedBy(genBy);	
						patAutoTbl.setGeneratedTime(resultdate);
						String dt = sdf.format(sdf.parse(request.getParameter("appointmentDate")));  // Start date
						Calendar c = Calendar.getInstance();
						c.setTime(sdf.parse(dt));
						c.add(Calendar.DATE, -1);  
						dt = sdf.format(c.getTime());  
						patAutoTbl.setBatchdate(sdf.parse(dt));
						patAutoTbl.setFlag(0);
						util.save(patAutoTbl);	
					}
				}
			}else{
				request.setAttribute("status","Discharge Summary already exists with this Code/Description");
			}
			
			
		}catch(Exception e){
			e.printStackTrace();
		}	
		return mapping.findForward("displayPage");
	}
	
	public ActionForward update1(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{  
			DischargeSummaryTbl bean = (DischargeSummaryTbl)form;
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			PatientDetailsTbl pat = null;
			EpisodeDetailsTbl epi = null;
			MasterDepartmentTbl deptAdmiting	= 	null;
			MasterDepartmentTbl deptAttending	= 	null;
			MasterDepartmentTbl deptPrimary		= 	null;
			EmpDetailsTbl empAdmiting 			=	null;
			EmpDetailsTbl empAttending 			=	null;
			EmpDetailsTbl empPrimary 			=	null;
			String episodeId="";
			HttpSession userSession					=	request.getSession(false);
			UserProfilesTbl user						=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy							=	util.getDoctorFullName(user.getEmpDetailsTbl());
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);
			bean.setUpdatedBy(genBy);
			bean.setUpdateDate(resultdate);	
		
			boolean updateFlag = false;
			if(request.getParameter("disSummaryId")!=null && !request.getParameter("disSummaryId").equals("")){
				bean.setDisSummaryId(Integer.parseInt(request.getParameter("disSummaryId")));
			}
			
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals(""))
			{
				pat = new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
			}
			bean.setPatientDetailsTbl(pat);	
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals(""))
			{
				epi = new EpisodeDetailsTbl();
				epi.setEpisodeId(request.getParameter("episodeId"));
				 episodeId=request.getParameter("episodeId");
			}
			bean.setEpisodeDetailsTbl(epi);
			if(request.getParameter("consultingDoctor") != null && !request.getParameter("consultingDoctor").equals("")) {
				empAttending 		=	 new EmpDetailsTbl();
				empAttending.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor")));
			}
			if(request.getParameter("deptId") != null && !request.getParameter("deptId").equals("")) {
				deptAttending 	=	new MasterDepartmentTbl();
				deptAttending.setDeptId(Integer.parseInt(request.getParameter("deptId") ));	
			}
			bean.setEmpDetailsTbl(empAttending);
			bean.setMasterDepartmentTbl(deptAttending);

			//Admiting Doctor
			if(request.getParameter("deptId1") != null && !request.getParameter("deptId1").equals("")) {
				deptAdmiting 	=	new MasterDepartmentTbl();
				deptAdmiting.setDeptId(Integer.parseInt(request.getParameter("deptId1") ));		
			}
			bean.setMasterDepartmentTbl1(deptAdmiting);
			if(request.getParameter("consultingDoctor1") != null && !request.getParameter("consultingDoctor1").equals("")) {
				empAdmiting 		=	 new EmpDetailsTbl();
				empAdmiting.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor1")));
			}
			bean.setEmpDetailsTbl1(empAdmiting);
			if(request.getParameter("deptId2") != null && !request.getParameter("deptId2").equals("")) {
				deptPrimary 	=	new MasterDepartmentTbl();
				deptPrimary.setDeptId(Integer.parseInt(request.getParameter("deptId2") ));
			}
			bean.setMasterDepartmentTbl2(deptPrimary);
			if(request.getParameter("consultingDoctor2") != null && !request.getParameter("consultingDoctor2").equals("")) {
				empPrimary 		=	 new EmpDetailsTbl();
				empPrimary.setEmployeeId(Long.parseLong(request.getParameter("consultingDoctor2")));
			}
			bean.setEmpDetailsTbl2(empPrimary);
			
			if(request.getParameter("editorData")!=null && !request.getParameter("editorData").equals("")){
				bean.setEditorData(request.getParameter("editorData"));
			}
			if(request.getParameter("genDate")!=null && !request.getParameter("genDate").equals("")){
				bean.setGeneratedDate(sdft.parse(request.getParameter("genDate")));
			}
			if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
				bean.setGeneratedBy(request.getParameter("genBy"));
			}
			bean.setFlag((byte)1);
			boolean checkFlag = true;
			checkFlag = dao.checkRecordAvailability2(bean);
			
			
			if(checkFlag){
				updateFlag=util.update(bean);
				if(updateFlag){
					request.setAttribute("status","Successfully updated the Discharge Summary");
						
					request.setAttribute("dischargeSummaryId",bean.getDisSummaryId());
				} else {
					request.setAttribute("status","Fail to update Discharge Summary");
				}
			}else{
				request.setAttribute("status","Discharge Summary already exists with this Code/Description");
			}
			if(checkFlag){
				if(request.getParameter("appointmentDate")!=null && !request.getParameter("appointmentDate").equals("")){
					//PatientAutoFollowUpTbl  patAutoTbl = new PatientAutoFollowUpTbl();
					PatientAutoFollowUpTbl paf		=	(PatientAutoFollowUpTbl)util.getObjectWithTwoConditions("PatientAutoFollowUpTbl", "episodeDetailsTbl.episodeId", episodeId,"", "");
				
					if(paf!=null){
					if(paf.getAutofollowupdate()!=null && !paf.getAutofollowupdate().equals("") ){
						
						paf.setAutofollowupdate(sdf.parse(request.getParameter("appointmentDate")));
						util.update(paf);	
					}
					}else{
						if(request.getParameter("appointmentDate")!=null && !request.getParameter("appointmentDate").equals("")){
							PatientAutoFollowUpTbl  patAutoTbl = new PatientAutoFollowUpTbl();
							patAutoTbl.setPatientDetailsTbl(pat);
							patAutoTbl.setEpisodeDetailsTbl(epi);
							patAutoTbl.setAutofollowupdate(sdf.parse(request.getParameter("appointmentDate")));
							patAutoTbl.setGeneratedBy(genBy);	
							patAutoTbl.setGeneratedTime(resultdate);
							String dt = sdf.format(sdf.parse(request.getParameter("appointmentDate")));  // Start date
							Calendar c = Calendar.getInstance();
							c.setTime(sdf.parse(dt));
							c.add(Calendar.DATE, -1);  
							dt = sdf.format(c.getTime());  
							patAutoTbl.setBatchdate(sdf.parse(dt));
							patAutoTbl.setFlag(0);
							util.save(patAutoTbl);	
						}
					}
					
				}
			}

		}catch(Exception e){
			e.printStackTrace();
		}	
		return mapping.findForward("success");
	}
	//added by shravani
		public ActionForward fetchPreviousData(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
			Session session 				= 	HibernateUtil.getSessionFactory().openSession();
			try{  
				session.beginTransaction();  
				String pat = "";
				String epi = "";
				if(request.getParameter("patientId")!=null)
				{
					pat=request.getParameter("patientId");
				}
				if(request.getParameter("episodeId")!=null)
				{
					epi=request.getParameter("episodeId");
				}
				DischargeSummaryTbl previoussavebean = null;
				previoussavebean = (DischargeSummaryTbl)session.createQuery("from DischargeSummaryTbl d where d.patientDetailsTbl.patientId='"+pat+"' order by d.generatedDate desc ").setMaxResults(1).uniqueResult();
				
				request.setAttribute("savedPreviousDSBean",previoussavebean);
				request.setAttribute("patientId1", pat);
				request.setAttribute("episodeId1", epi);
				 session.getTransaction().commit();
			}catch(Exception e){
				util.printStackTraceMessage(e); 
				log.error(e);
				session.getTransaction().rollback();
			}
			return mapping.findForward("success");
		}
	
}