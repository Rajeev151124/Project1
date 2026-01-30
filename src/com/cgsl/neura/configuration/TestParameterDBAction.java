package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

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
import org.hibernate.Session;

import com.cgsl.neura.bean.AssignParametersTbl;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.DischSumNewMedicaTbl;
import com.cgsl.neura.bean.DischSummServListTbl;
import com.cgsl.neura.bean.DischargeSummaryNewTbl;
import com.cgsl.neura.bean.DischargeSummaryTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IPDWorkListVO;
import com.cgsl.neura.bean.MasterDischargeSummaryTbl;
import com.cgsl.neura.bean.MasterHumanTypeTbl;
import com.cgsl.neura.bean.MasterManufactureTbl;
import com.cgsl.neura.bean.MasterTestParametersTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.MasterUomSpTbl;
import com.cgsl.neura.bean.MedicalDischargeDetailsTbl;
import com.cgsl.neura.bean.ParametersValueTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.TurnAroundDischargeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.clinical.EpisodeDBAction;
import com.cgsl.neura.dao.UtilityDAO;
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

public class TestParameterDBAction extends DispatchAction{
	Utility util=Utility.getInstance();
	TestParameterDAO dao = new TestParameterDAO();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	UtilityDAO utilDao 			= 	UtilityDAO.getInstance();
	//JCOUtility jcoUtil			=	JCOUtility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(EpisodeDBAction.class);
	DateFormat dateFormatter	=	new SimpleDateFormat("yyyy-MM-dd");
	DateFormat timeFormatter	=	new SimpleDateFormat("HH:mm:ss");
	SimpleDateFormat sdfdate	=	new SimpleDateFormat("dd/MM/yyyy");
	
	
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
				bean.setMasterUomSpTbl(uomBean);
				
				if(request.getParameter("resultType").equalsIgnoreCase("Editor") || request.getParameter("resultType").equalsIgnoreCase("Template") || request.getParameter("resultType").equalsIgnoreCase("Fixed") || request.getParameter("resultType").equalsIgnoreCase("Value")){
				Byte b = Byte.parseByte(request.getParameter("nablValue"));
				if(b==0){
				    bean.setNablValue(b);
				}else{
					bean.setNablValue((byte)1);
				}
				}
			}
			if(util.isNotEmpty(bean.getParamShortDesc()))
				bean.setParamShortDesc(bean.getParamShortDesc().toUpperCase());
			if(util.isNotEmpty(bean.getParameterLongDesc()))
				bean.setParameterLongDesc(bean.getParameterLongDesc().toUpperCase());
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
					request.setAttribute("status","Successfully created the Diet Summary: "+bean.getDiscDesc());
					
				} else {
					request.setAttribute("status","Fail to Create Diet Summary: "+bean.getDiscDesc());
				}
			}else{
				request.setAttribute("status","Diet Summary already exists with this Code/Description");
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
				row.add(new JsonPrimitive(c.getParameterLongDesc().toUpperCase()));
				if(c.getParamShortDesc() != null && !c.getParamShortDesc().equals("")){
					row.add(new JsonPrimitive(c.getParamShortDesc().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(c.getQualitativeResult() != null && !c.getQualitativeResult().trim().equals(""))
					iFlag = true;
				row.add(new JsonPrimitive(cFlag));
				row.add(new JsonPrimitive(iFlag));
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
			MasterTestParametersTbl existingRecord = null;
			boolean flag = false;
			
			if (bean.getTestParamId() != null) {
	            existingRecord = dao.getTestParameterById(bean.getTestParamId());
	        }

	        // Preserve generatedBy and generatedDate if not provided in the update form
	        if (existingRecord != null) {
	            if (bean.getGeneratedBy() == null || bean.getGeneratedBy().trim().isEmpty()) {
	                bean.setGeneratedBy(existingRecord.getGeneratedBy());
	            }
	            if (bean.getGeneratedDate() == null) {
	                bean.setGeneratedDate(existingRecord.getGeneratedDate());
	            }
	            if (bean.getGeneratedTime() == null) {
	                bean.setGeneratedTime(existingRecord.getGeneratedTime());
	            }
	        }
			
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
			if(request.getParameter("resultType").equalsIgnoreCase("Editor") || request.getParameter("resultType").equalsIgnoreCase("Template") || request.getParameter("resultType").equalsIgnoreCase("Fixed") || request.getParameter("resultType").equalsIgnoreCase("Value")){
				Byte b = Byte.parseByte(request.getParameter("nablValue"));
				if(b==0){
				    bean.setNablValue(b);
				}else{
					bean.setNablValue((byte)1);
				}
			}
			}
			if(util.isNotEmpty(bean.getParamShortDesc()))
				bean.setParamShortDesc(bean.getParamShortDesc().toUpperCase());
			if(util.isNotEmpty(bean.getParameterLongDesc()))
				bean.setParameterLongDesc(bean.getParameterLongDesc().toUpperCase());
			boolean checkFlag = true;
			if(checkFlag){
				
				HttpSession userSession					=	request.getSession(false);
				UserProfilesTbl user						=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy							=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setUpdatedBy(genBy);
				bean.setUpdatedDatetime(resultdate);
				boolean updateFlag = util.update(bean);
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
							/*if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
								bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
							}
							if(request.getParameter("genTime") != null && !request.getParameter("genTime").equals("")) {
								bean.setGeneratedTime(sdft.parse(request.getParameter("genTime")));
							}
							if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
								bean.setGeneratedBy(request.getParameter("genBy"));
							}*/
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
			MasterDischargeSummaryTbl bean = (MasterDischargeSummaryTbl)form;		
			boolean updateFlag = false;
			if(request.getParameter("discDesc")!=null && !request.getParameter("discDesc").equals("")){
				bean.setDiscDesc(request.getParameter("discDesc").toUpperCase());
			}
			if(request.getParameter("editorData")!=null && !request.getParameter("editorData").equals("")){
				bean.setEditorData(request.getParameter("editorData"));
			}
			boolean checkFlag = true;
			checkFlag = dao.checkRecordAvailability1(bean);
			
			
			if(checkFlag){
				updateFlag=util.update(bean);
				HttpSession userSession					=	request.getSession(false);
				UserProfilesTbl user						=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy							=	util.getDoctorFullName(user.getEmpDetailsTbl());
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setUpdatedBy(genBy);
				bean.setUpdateDate(resultdate);		
				if(updateFlag){
					request.setAttribute("status","Successfully updated the Diet Summary: "+bean.getDiscDesc());
							
				} else {
					request.setAttribute("status","Fail to update Diet Summary: "+bean.getDiscDesc());
				}
			}else{
				request.setAttribute("status","Diet Summary already exists with this Code/Description");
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
			desc 								= 	util.getTestDescFromTestId(test.getTestId());
		    if(!flag){
				String values[] 						=	request.getParameterValues("testParameters");
				if(values.length>0){
			    	for(int i=0;i<values.length;i++){
			    		testparam.setTestParamId(Integer.parseInt(values[i]));
			    		bean.setMasterTestParametersTbl(testparam);
			    		bean.setGeneratedBy(genBy);
						util.save(bean);
					}
			    	
					request.setAttribute("Success","Successfully assigned test parameters to test :"+desc);
					request.setAttribute("TestParamAssignBean",null);	 
				}
		   	}else{
				request.setAttribute("Success","Test Parmaters already assigned for test :"+desc);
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
			if(request.getParameter("disSummaryId")!=null && !request.getParameter("disSummaryId").equals("")){
				savebean = (DischargeSummaryTbl)util.getObjectWithTwoConditions("DischargeSummaryTbl", "patientDetailsTbl.patientId", pat, "episodeDetailsTbl.episodeId", epi);
				if(savebean!=null){
				}else{
					bean = (MasterDischargeSummaryTbl)util.getObject("MasterDischargeSummaryTbl", "disSummaryId", "", Integer.parseInt(request.getParameter("disSummaryId")), 0l);
				}
			}
			request.setAttribute("dischSummBean",bean);
			request.setAttribute("patientId1", pat);
			request.setAttribute("episodeId1", epi);
			request.setAttribute("savedDSBean",savebean);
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

			HttpSession userSession		=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
			bean.setGeneratedBy(genBy);
			long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
			Date resultdate 			= 	new Date(serverTime);
			bean.setGeneratedDate(resultdate);	
			bean.setUpdatedBy(null);
			bean.setUpdateDate(null);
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
			
			if(request.getParameter("editorData")!=null && !request.getParameter("editorData").equals("")){
				bean.setEditorData(request.getParameter("editorData"));
			}
			

			boolean checkFlag = true;

						
			if(checkFlag){
				saveFlag=util.save(bean);	
				if(saveFlag){
					request.setAttribute("status","Successfully created the Diet Summary: "+bean.getDiscdesc());
					
					request.setAttribute("dischargeSummaryId",bean.getDisSummaryId());
					
					
				} else {
					request.setAttribute("status","Fail to Create Diet Summary: "+bean.getDiscdesc());
				}
			}else{
				request.setAttribute("status","Diet Summary already exists with this Code/Description");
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
			}
			bean.setEpisodeDetailsTbl(epi);
			
			if(request.getParameter("editorData")!=null && !request.getParameter("editorData").equals("")){
				bean.setEditorData(request.getParameter("editorData"));
			}
			if(request.getParameter("genDate")!=null && !request.getParameter("genDate").equals("")){
				bean.setGeneratedDate(sdft.parse(request.getParameter("genDate")));
			}
			if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
				bean.setGeneratedBy(request.getParameter("genBy"));
			}
			
			boolean checkFlag = true;
			checkFlag = dao.checkRecordAvailability3(bean);
			
			
			if(checkFlag){
				updateFlag=util.update(bean);
				if(updateFlag){
					request.setAttribute("status","Successfully updated the Diet Summary: "+bean.getDiscdesc());
						
					request.setAttribute("dischargeSummaryId",bean.getDisSummaryId());
				} else {
					request.setAttribute("status","Fail to update Diet Summary: "+bean.getDiscdesc());
				}
			}else{
				request.setAttribute("status","Diet Summary already exists with this Code/Description");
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
		
		//Added by vijaykumar
		public ActionForward saveManufactureName(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
			
			try{  
				MasterManufactureTbl bean = (MasterManufactureTbl)form;
				HttpSession userSession		=	request.getSession(false);
				UserProfilesTbl user		=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				String genBy				=	util.getDoctorFullName(user.getEmpDetailsTbl());
				bean.setGeneratedBy(genBy);
				long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
				Date resultdate 			= 	new Date(serverTime);
				bean.setGeneratedDate(resultdate);
				bean.setUpdatedBy(null);
				bean.setUpdatedDate(null);
				boolean saveFlag = false;
				if(request.getParameter("ManufacturerCode")!=null && !request.getParameter("ManufacturerCode").equals("")){
					bean.setManufactureCode(request.getParameter("ManufacturerCode"));
				}
				if(request.getParameter("ManufacturerDescription")!=null && !request.getParameter("ManufacturerDescription").equals("")){
					bean.setManufactureDesc(request.getParameter("ManufacturerDescription"));
				}
				boolean checkFlag = true;
				checkFlag = dao.checkRecordAvailability2(bean);
				bean.setManufactureCode(bean.getManufactureCode().toUpperCase());
				bean.setManufactureDesc(bean.getManufactureDesc().toUpperCase());
				
				
				if(checkFlag){
					saveFlag=util.save(bean);	
					if(saveFlag){
						request.setAttribute("status","Successfully created the Manufacturer Name: "+bean.getManufactureDesc());
						
					} else {
						request.setAttribute("status","Fail to Create Manufacturer Name: "+bean.getManufactureDesc());
					}
				}else{
					request.setAttribute("status","Manufacturer Name already exists with this Code/Description");
				}
			}catch(Exception e){
				e.printStackTrace();
			}	
				return mapping.findForward("success");
		}
		
		
		/**
		 * To ManufacturerName 
	     * @param code integer .
	     * @return string.
	     */
		public ActionForward display(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
			
			try{  
				MasterManufactureTbl bean = (MasterManufactureTbl)form;
				bean = dao.displayManufacturerName(bean);
				
				request.setAttribute("dischSummBean",bean);
				request.setAttribute("buttonText","update");
			}catch(Exception e){e.printStackTrace();
			}
			return mapping.findForward("displayPage");
		}
		
		
		/**
		 * To  searchManufacturerName details 
	     * @return list.
	     */
		public ActionForward searchManufacturerName(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
			Collection<MasterManufactureTbl> list		=	new ArrayList<MasterManufactureTbl>();
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			EntityWithPageCount ep	=	dao.searchManufacturerName(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
				
				for(MasterManufactureTbl c : list){
				
					JsonArray row = new JsonArray();
					if(c.getManufactureId()!=null){
						row.add(new JsonPrimitive(c.getManufactureId()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getManufactureCode()!=null){
						row.add(new JsonPrimitive(c.getManufactureCode().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getManufactureDesc()!=null){
						row.add(new JsonPrimitive(c.getManufactureDesc().toUpperCase()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					
					if(c.getGeneratedBy()!=null){
						row.add(new JsonPrimitive(c.getGeneratedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getGeneratedDate()!=null){
						row.add(new JsonPrimitive(sdf.format(c.getGeneratedDate())));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getUpdatedBy()!=null){
						row.add(new JsonPrimitive(c.getUpdatedBy()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(c.getUpdatedDate()!=null){
						row.add(new JsonPrimitive(sdf.format(c.getUpdatedDate())));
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
		 * To updateManufactureName details  
	     * @param code object .
	     * @return string.
	     */
		public ActionForward updateManufactureName(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
			
			try{  
				MasterManufactureTbl bean = (MasterManufactureTbl)form;		
				boolean updateFlag = false;
				if(request.getParameter("ManufacturerCode")!=null && !request.getParameter("ManufacturerCode").equals("")){
					bean.setManufactureCode(request.getParameter("ManufacturerCode"));
				}
				if(request.getParameter("ManufacturerDescription")!=null && !request.getParameter("ManufacturerDescription").equals("")){
					bean.setManufactureDesc(request.getParameter("ManufacturerDescription"));
				}
				if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
					bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
				}
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					bean.setGeneratedBy(request.getParameter("genBy"));
				}
				boolean checkFlag = true;
				checkFlag = dao.checkRecordAvailability2(bean);
				bean.setManufactureCode(bean.getManufactureCode().toUpperCase());
				bean.setManufactureDesc(bean.getManufactureDesc().toUpperCase());
				
				if(checkFlag){
					HttpSession userSession					=	request.getSession(false);
					UserProfilesTbl user						=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					String genBy							=	util.getDoctorFullName(user.getEmpDetailsTbl());
					long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
					Date resultdate 			= 	new Date(serverTime);
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDate(resultdate);
					updateFlag=util.update(bean);		
					if(updateFlag){
						request.setAttribute("status","Successfully updated the Manufacture Name: "+bean.getManufactureDesc());
								
					} else {
						request.setAttribute("status","Fail to update Manufacture Name: "+bean.getManufactureDesc());
					}
				}else{
					request.setAttribute("status","Manufacture Name already exists with this Code/Description");
				}
			}catch(Exception e){
				e.printStackTrace();
			}	
			return mapping.findForward("success");
		}
	
		public ActionForward searchInitiateDischargeDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			
			String success="";
			try{
				MedicalDischargeDetailsTbl bean=new MedicalDischargeDetailsTbl();
				bean						=	dao.getMedicalDischareDetails(request.getParameter("dischargeId"));
				EpisodeDetailsTbl epd=bean.getEpisodeDetailsTbl();
				BookBedTbl book=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", epd.getEpisodeId(),"episodeDetailsTbl.status","open");
				if(book!=null){
					epd.setNursingStationName(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc());
					epd.setBedName(book.getMasterBedTbl().getBedName());
				}
				bean.setEpisodeDetailsTbl(epd);
				request.setAttribute("buttonText","update");
				request.setAttribute("searchmedicalbean", bean);	
				success="success";
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);

				success="failure";
			}
			return mapping.findForward(success);
		}
		//discharge summary screen for click the patient 
		//Added by Bimal
		public ActionForward searchDischargeDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			
			String success="";
			try{
				ArrayList list=new ArrayList();
				MedicalDischargeDetailsTbl bean=(MedicalDischargeDetailsTbl)form;
				
				PatientDetailsTbl pat = new PatientDetailsTbl();
				String pid="";
				String episode= "";
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
					pid=request.getParameter("patientId");
					pat.setPatientId("pid");
					if(bean !=null)
					bean.setPatientDetailsTbl(pat);
				}
				PatientDetailsTbl oatTbl =(PatientDetailsTbl)util.getObjectWithOneResult("PatientDetailsTbl", "patientId", pid, 0, 0l);
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")) {
					episode=request.getParameter("episodeId");
				}
				EpisodeDetailsTbl eptbl = new EpisodeDetailsTbl();
				DischargeSummaryNewTbl dsntbl = new DischargeSummaryNewTbl();
				eptbl=(EpisodeDetailsTbl)util.getObjectWithOneResult("EpisodeDetailsTbl", "episodeId", episode, 0, 0l);
				
				dsntbl= new DischargeSummaryNewTbl();
				dsntbl.setPatientDetailsTbl(pat);
				dsntbl.setEpisodeDetailsTbl(eptbl);
				
				String medicaldischarge	=	request.getParameter("medicaldischarge");
				EpisodeDetailsTbl epd = dao.getEpisodeIdForMd(pid,episode);
				BookBedTbl book=null;
				if(epd!=null){
					 book=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", epd.getEpisodeId(),"episodeDetailsTbl.status","open");
				}if(book!=null){
					epd.setNursingStationName(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc());
					epd.setBedName(book.getMasterBedTbl().getBedName());
					epd.setMasterBedTbl(book.getMasterBedTbl());
				}
				String epid ="";
				if(epd!=null)
					epid=epd.getEpisodeId();
				if(epid==null || epid.equalsIgnoreCase("") || epid.equals("")){
					epid=episode;
				}
						ArrayList unConfirmedList = dao.checkAndGetUnConfirmedServices(pid,epid);
					list=dao.selectFromDb1(pid,epid);
					request.setAttribute("FormBean",list);
					if(list.size()>0){
						Iterator iterator = list.iterator();
						while (iterator.hasNext()) {
							MedicalDischargeDetailsTbl bean1 = (MedicalDischargeDetailsTbl)iterator.next();
							
							if(epd!=null){
								bean1.setEpisodeDetailsTbl(epd);
								if(oatTbl!=null){
									bean1.setPatientDetailsTbl(oatTbl);
								}
							}
							bean1.setMedicaldischarge(medicaldischarge);
							request.setAttribute("searchmedicalbean", bean1);
							request.setAttribute("dischargeSummaryDisplay", dsntbl);
							success="success";
						}
				}else{
					System.out.println("Final else");
					request.setAttribute("ServiceNotConfirmed","service");
					request.setAttribute("patientID", pid);
					request.setAttribute("episodeID", epid);
					request.setAttribute("unConfirmedServicesList", unConfirmedList);
					success="pending";
				}
					//added by Ashok
					//fetch services
				ArrayList<EpisodeServiceRenderedTbl>	tmpList				=	dao.getDischargeServiceList(pid,epid);
				if(tmpList!=null && tmpList.size()>0){
					request.setAttribute("tmpList", tmpList);
				}
				ArrayList<EpisodeServiceRenderedTbl>	tmpList1				=	dao.getDischargeServiceList1(pid,epid);
				if(tmpList1!=null && tmpList1.size()>0){
					request.setAttribute("tmpList1", tmpList1);
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);

				success="failure";
			}
			return mapping.findForward(success);
		}
		//After clicking the Grid menu for Discharge Summary Screen & Search text area
		public ActionForward searchInitiatePatientsDischargeSummary(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			
			HttpSession session		=	request.getSession(false);
			String patientID	=	"";
			String fromDate1			=	request.getParameter("fromDate");
			String toDate1				=	request.getParameter("toDate");
			Date fromDate				=	null;
			Date toDate					=	null;
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			Collection<IPDWorkListVO> list	=	new ArrayList<IPDWorkListVO>();
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			
               //hari 
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
				patientID = request.getParameter("patientID");
			}else{
				patientID="";
			}
			
			EntityWithPageCount ep	=	dao.searchInitiatePatientsDischargeSummary(user, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,fromDate,toDate,patientID);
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
				if(list!=null && list.size()>0){
					//Sl.No
					int i=1;
					for(IPDWorkListVO ed : list) {
						JsonArray row 	= 	new JsonArray();
						row.add(new JsonPrimitive(i+""));
						//patientId
						row.add(new JsonPrimitive(ed.getPatientId()));
						//EpisodeId
						row.add(new JsonPrimitive(ed.getEpisodeId()));
						//patientName
						String patName="";
						if(ed.getFirstName()!=null && !ed.getFirstName().equalsIgnoreCase("")){
							patName=ed.getFirstName();
						}
						if(ed.getLastName()!=null && !ed.getLastName().equalsIgnoreCase("")){
							if(patName.equalsIgnoreCase("")){
								patName=ed.getLastName();
							}else{
								patName = patName+" "+ed.getLastName();
							}
						}
						row.add(new JsonPrimitive(patName));
						//Gender
						row.add(new JsonPrimitive(ed.getGender()));
						//Doc Name
						String docName="";
						if(ed.getDoctorFirstName()!=null && !ed.getDoctorFirstName().equalsIgnoreCase("")){
							docName=ed.getDoctorFirstName();
						}
						if(ed.getDoctorLastName()!=null && !ed.getDoctorLastName().equalsIgnoreCase("")){
							if(docName.equalsIgnoreCase("")){
								docName=ed.getDoctorLastName();
							}else{
								docName=docName+" "+ed.getDoctorLastName();
							}
						}
						row.add(new JsonPrimitive(docName));
						//Department
						row.add(new JsonPrimitive(ed.getDepartmentDesc()));
						//Nursing Station
						row.add(new JsonPrimitive(ed.getNursinStationName()));
						//Room
						row.add(new JsonPrimitive(ed.getRoomName()));
						//Bed
						row.add(new JsonPrimitive(ed.getBedName()));
						//MedicalDischarge
						if(ed.getMedicalDischargeId()!=null && !ed.getMedicalDischargeId().equalsIgnoreCase("")){
							row.add(new JsonPrimitive(ed.getMedicalDischargeId()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//date was comes from medicalDischargeDetailsTbl
						if(ed.getDischargeDate()!=null){
							row.add(new JsonPrimitive(sdf.format(ed.getDischargeDate())));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//DischargeId 
						if(ed.getNewDischargeSummaryId()!=null && !ed.getNewDischargeSummaryId().equalsIgnoreCase("")){
							row.add(new JsonPrimitive(ed.getNewDischargeSummaryId()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						//DischargeDate of DischargeSummaryTbl
						if(ed.getDischargeSumDate()!=null){
							row.add(new JsonPrimitive(sdf.format(ed.getDischargeSumDate())));
						}
						else{
							row.add(new JsonPrimitive(""));
						}
						//PatientCondition
						if(ed.getDischargeType()!=null && !ed.getDischargeType().equalsIgnoreCase("")){
							row.add(new JsonPrimitive(ed.getDischargeType()));
						}else{
							row.add(new JsonPrimitive(""));
						}
						
						data.add(row);
						i++;
					}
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
				util.printStackTraceMessage(e);
				log.error(e);

				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
		
			//Searching on date Wise				 
		public ActionForward dischargeSummarySearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			
			Collection<Object[]> list	=	new ArrayList<Object[]>();
			String fromDate1		=	request.getParameter("fromDate");
			String toDate2		=	request.getParameter("toDate");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
			Date fromDate			=	null;
			Date toDate				=	null;
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	 util.convertStringToDateFormat(fromDate1);
			}
			if(toDate2 != null && !toDate2.equals("")) {
				toDate				=	 util.convertStringToDateFormat(toDate2);
			}
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			EntityWithPageCount ep	=	dao.dischargeSummarySearch(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
				for(Object[] ed : list) {
					
					JsonArray row 	= 	new JsonArray();
					//patient Id
					row.add(new JsonPrimitive(""));
					if(ed.length>0 && ed[0]!=null){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// Episode Id
					if(ed.length>1 && ed[1]!=null){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//P name
					if(ed.length>2 && ed[2]!=null && !ed[2].toString().equals("")){
						row.add(new JsonPrimitive(ed[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Gender
					if(ed.length>3 && ed[3]!=null && !ed[3].toString().equals("")){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Attending Doctor
					if(ed.length>4 && ed[4]!=null && !ed[4].toString().equals("")){
						row.add(new JsonPrimitive(ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Speciality
					if(ed.length>5 && ed[5]!=null && !ed[5].toString().equals("")){
						row.add(new JsonPrimitive(ed[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Nurshing Station
					if(ed.length>6 && ed[6]!=null && !ed[6].toString().equals("")){
						row.add(new JsonPrimitive(ed[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Room
					if(ed.length>7 && ed[7]!=null && !ed[7].toString().equals("")){
						row.add(new JsonPrimitive(ed[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Bed
					if(ed.length>8 && ed[8]!=null && !ed[8].toString().equals("")){
						row.add(new JsonPrimitive(ed[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Medical dischargeId
					if(ed.length>9 && ed[9]!=null){
						row.add(new JsonPrimitive(ed[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// MedicalDischarge  date
					if(ed.length>10 && ed[10]!=null){
						row.add(new JsonPrimitive(sdf.format(ed[10])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// DischargeSummaryId
					if(ed.length>11 && ed[11]!=null){
						row.add(new JsonPrimitive(ed[11].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//Discharge Summary Date
					if(ed.length>12 && ed[12]!=null){
						row.add(new JsonPrimitive(sdf.format( ed[12])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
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
				util.printStackTraceMessage(e);
				log.error(e);
				e.printStackTrace();
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
public ActionForward saveCompleteDischarge(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	
	try{
		
		TokenProcessor				 tp    		= TokenProcessor.getInstance();
		if(tp.isTokenValid(request, true)){
			DischargeSummaryNewTbl 	bean 		= null;
			bean=new DischargeSummaryNewTbl();
			DischSummServListTbl bean1=null;
			bean1 = new DischSummServListTbl();
			SimpleDateFormat 		sdf			= new SimpleDateFormat("dd/MM/yyyy");
			HttpSession             session     = request.getSession(false);
			UserProfilesTbl         user		= (UserProfilesTbl) session.getAttribute("LoginDetails");
			String  				genBy		= user.getUserName()+"_";Long empId=0l;
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy							= genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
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
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmployeeId()!=null){
				empId				=	user.getEmpDetailsTbl().getEmployeeId();
			}
			PatientDetailsTbl pat				=null;
			EpisodeDetailsTbl episode			=null;
			String patientId 					="";
			String episodeId 					="";
			int bedId 							= 0;
			EmpDetailsTbl emp			=null;
			//why we have to added ?
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			bean.setPatientDetailsTbl(pat);
			if(empId!=null && empId!=0l) {
				emp = new EmpDetailsTbl();
				emp.setEmployeeId(empId);
			}
			bean.setEmpDetailsTbl(emp);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode 	= 	new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			bean.setEpisodeDetailsTbl(episode);
			
				if (request.getParameter("finaldig") != null
						&& !request.getParameter("finaldig").equals("")) {
					bean.setFinalDignosisDesc(request.getParameter("finaldig"));
				}
				if (request.getParameter("icsdesc") != null
						&& !request.getParameter("icsdesc").equals("")) {
					
					bean.setIcdDesc(request.getParameter("icsdesc"));
				}
				if (request.getParameter("complaintadmin") != null
						&& !request.getParameter("complaintadmin").equals("")) {
					bean.setChiefComplaintDesc(request
							.getParameter("complaintadmin"));
				}
				if (request.getParameter("pastHistory") != null
						&& !request.getParameter("pastHistory").equals("")) {
					bean.setPastHistoryDesc(request.getParameter("pastHistory"));
				}
				if (request.getParameter("historyOfAllergy") != null
						&& !request.getParameter("historyOfAllergy").equals("")) {
					bean.setHisAllergyDesc(request
							.getParameter("historyOfAllergy"));
				}
				if (request.getParameter("physicaladmin") != null
						&& !request.getParameter("physicaladmin").equals("")) {
					bean.setPhysicaladmin(request.getParameter("physicaladmin"));
				}
				if (request.getParameter("tempbaseresult") != null
						&& !request.getParameter("tempbaseresult").equals("")) {
					bean.setTempBasedDesc(request
							.getParameter("tempbaseresult"));
				}
				if (request.getParameter("transfusion") != null
						&& !request.getParameter("transfusion").equals("")) {
					bean.setTransfusion(request
							.getParameter("transfusion"));
				}
				if (request.getParameter("inHospCourse") != null
						&& !request.getParameter("inHospCourse").equals("")) {
					bean.setInHospCourse(request.getParameter("inHospCourse"));
				}
				if (request.getParameter("procudure") != null
						&& !request.getParameter("procudure").equals("")) {
					bean.setProcDesc(request.getParameter("procudure"));
				}
				if (request.getParameter("refDoctors") != null
						&& !request.getParameter("refDoctors").equals("")) {
					bean.setRefDoctors(request.getParameter("refDoctors"));
				}
				if (request.getParameter("transfusion") != null
						&& !request.getParameter("transfusion").equals("")) {
					bean.setTransfusion(request.getParameter("transfusion"));
				}
				if (request.getParameter("operativeNotedetailImpl") != null
						&& !request.getParameter("operativeNotedetailImpl")
								.equals("")) {
					bean.setOperativeNoteDesc(request
							.getParameter("operativeNotedetailImpl"));
				}
				if (request.getParameter("conditionDisc") != null
						&& !request.getParameter("conditionDisc").equals("")) {
					bean.setConditionDisc(request.getParameter("conditionDisc"));
				}
				if (request.getParameter("dietSpecified") != null
						&& !request.getParameter("dietSpecified").equals("")) {
					bean.setDietSpecified(request.getParameter("dietSpecified"));
				}
				if (request.getParameter("review") != null
						&& !request.getParameter("review").equals("")) {
					bean.setReview(request.getParameter("review"));
				}
				if (request.getParameter("dischargeType") != null
						&& !request.getParameter("dischargeType").equals("")) {
					bean.setDischargeDesc(request.getParameter("dischargeType"));
				}
				if (request.getParameter("damaDischarge") != null
						&& !request.getParameter("damaDischarge").equals("")) {
					bean.setDamaDischarge(request.getParameter("damaDischarge"));

				}
				if (request.getParameter("conditionTransfer") != null
						&& !request.getParameter("conditionTransfer").equals("")) {
					bean.setConditionTransfer(request.getParameter("conditionTransfer"));
				}
				if(request.getParameter("foodDrugInteraction")!=null
						&& !request.getParameter("foodDrugInteraction").equals("")){
					bean.setFoodDrugInteraction(request.getParameter("foodDrugInteraction"));
				}
				if(request.getParameter("vitalsOnAdmission") !=null
						&& ! request.getParameter("vitalsOnAdmission").equals("")){
					bean.setVitalsOnAdmission(request.getParameter("vitalsOnAdmission"));
				}
				
				if(request.getParameter("timeDateCriticalSituation") !=null
						&& ! request.getParameter("timeDateCriticalSituation").equals("")){
					bean.setTimeDateCriticalSituation(request.getParameter("timeDateCriticalSituation"));
				}
				if(request.getParameter("declaredToBeCritical") !=null
						&& ! request.getParameter("declaredToBeCritical").equals("")){
					bean.setDeclaredToBeCritical(request.getParameter("declaredToBeCritical"));
				}
				if(request.getParameter("furMngtAftDeclCritical") !=null
						&& ! request.getParameter("furMngtAftDeclCritical").equals("")){
					bean.setFurMngtAftDeclCritical(request.getParameter("furMngtAftDeclCritical"));
				}
				if(request.getParameter("terminalResuscitation") !=null
						&& ! request.getParameter("terminalResuscitation").equals("")){
					bean.setTerminalResuscitation(request.getParameter("terminalResuscitation"));
				}
				if(request.getParameter("caseSummary") !=null
						&& ! request.getParameter("caseSummary").equals("")){
					bean.setCaseSummary(request.getParameter("caseSummary"));
				}
				if(request.getParameter("causeOfDeathCertificate") !=null
						&& ! request.getParameter("causeOfDeathCertificate").equals("")){
					bean.setCauseOfDeathCertificate(request.getParameter("causeOfDeathCertificate"));
				}
				
				
				//added digital signature
				if((request.getParameter("digitalFlag") != null && request.getParameter("digitalFlag").equalsIgnoreCase("on"))||(request.getParameter("digitalFlag") != null && request.getParameter("digitalFlag").equalsIgnoreCase("on"))) {
					bean.setDigitalFlag((byte)1);
				} else {
					bean.setDigitalFlag((byte)0);
				}
				
				//remove fn for service and medi
				int serList=0;
				int medList=0;
				if(request.getParameter("noofServices")!=null && !request.getParameter("noofServices").equalsIgnoreCase("")){
					serList = Integer.parseInt(request.getParameter("noofServices"));
				}
				if(request.getParameter("noofMedications")!=null && !request.getParameter("noofMedications").equalsIgnoreCase("")){
					medList = Integer.parseInt(request.getParameter("noofMedications"));
				}
				EpisodeServiceRenderedTbl esrt=null;
				if(serList!=0){
					for(int i=1;i<=serList;i++){
						if(request.getParameter("deleteService"+i)!=null && request.getParameter("deleteService"+i).equalsIgnoreCase("on")){
							if(request.getParameter("serviceRenderId"+i)!=null && !request.getParameter("serviceRenderId"+i).equals("")){
								esrt=(EpisodeServiceRenderedTbl) util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", request.getParameter("serviceRenderId"+i), 0, 0);
							}
							if(esrt!=null && !esrt.equals("")){
								esrt.setMiniAmount(1.00);
								util.update(esrt);
							}
						}
					}
				}
				EpisodeServiceRenderedTbl esrt1=null;
				if(medList!=0){
					for(int i=1;i<=medList;i++){
						if(request.getParameter("deleteMedication2"+i)!=null && request.getParameter("deleteMedication2"+i).equalsIgnoreCase("on")){
							if(request.getParameter("serviceRenderId2"+i)!=null && !request.getParameter("serviceRenderId2"+i).equals("")){
								esrt1=(EpisodeServiceRenderedTbl) util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", request.getParameter("serviceRenderId2"+i), 0, 0);
							}
							if(esrt1!=null && !esrt1.equals("")){
								esrt1.setMiniAmount(1.00);
								util.update(esrt1);
							}
						}
					}
				}
				Date date				=	new Date();
				int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
				bean.setDischargeSumDate(date);
		    	bean.setGeneratedBy(genBy);
		    	bean.setUpdatedBy(genBy);
		    	bean.setUpdateDate(date);
		    	
		    	long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate1 			=	new java.util.Date(serverTime);
				bean.setGeneratedTime(resultdate1);
		    	bean1.setGeneratedDate(date);
					synchronized (this) {
						boolean checkFlag = dao.checkDischargeSummary(request.getParameter("patientId"),request.getParameter("episodeId"));
						if (checkFlag) {
							String id = util.getCurrentRunningNumber(2612,year, user.getMasterServiceEntityTbl().getServiceEntityId());
							if (id != null && id != "") {
								bean.setNewDischargeSummaryId(id);
							}
							boolean saveflag = util.save(bean);
							if(saveflag){
								DischSummServListTbl bean2 = null;
								bean2=new DischSummServListTbl();
								String serviceTableLength ="";
								Integer len=0;
								if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")){
									serviceTableLength =request.getParameter("serviceTblLength");
									len=Integer.parseInt(serviceTableLength);
								}
								for(int i=1;i<=len;i++){
									
									DischargeSummaryNewTbl dis=new DischargeSummaryNewTbl();
									dis.setNewDischargeSummaryId(id);
									bean2.setDischargeSummaryNewTbl(dis);
										if (request.getParameter("serviceGroup"+i) != null && !request.getParameter("serviceGroup"+i).equals("")) {
											bean2.setServiceGroup(request.getParameter("serviceGroup"+i));
										}
										if (request.getParameter("serviceAlias"+i) != null && !request.getParameter("serviceAlias"+i).equals("")) {
											bean2.setServiceName(request.getParameter("serviceAlias"+i));
										}
										if (request.getParameter("modifySerCode"+i) != null && !request.getParameter("modifySerCode"+i).equals("")) {
											bean2.setDosageDays(request.getParameter("modifySerCode"+i));
										}
										if (request.getParameter("quantity"+i) != null && !request.getParameter("quantity"+i).equals("")) {
											bean2.setQuantity( Integer.parseInt(request.getParameter("quantity"+i)));
										}
										if (request.getParameter("generatedBy"+i) != null && !request.getParameter("generatedBy"+i).equals("")) {
											bean2.setGeneratedBy(request.getParameter("generatedBy"+i));
										}
										if (request.getParameter("generatedDate"+i) != null && !request.getParameter("generatedDate"+i).equals("")) {
											bean2.setGeneratedDate(sdf.parse(request.getParameter("generatedDate"+i)));
										}else{
											bean2.setGeneratedDate(new Date(System.currentTimeMillis()));
										}
										
										if((request.getParameter("invServicesOne"+i) != null && request.getParameter("invServicesOne"+i).equalsIgnoreCase("on"))||(request.getParameter("invServices"+i) != null && request.getParameter("invServices"+i).equalsIgnoreCase("on"))) {
											bean2.setDeleteFlag((byte)1);
										} else {
											bean2.setDeleteFlag((byte)0);
										}
										
									util.save(bean2);
								}
								if(request.getParameter("othersSuggServices")!=null && !request.getParameter("othersSuggServices").equals("")){
									DischargeSummaryNewTbl dis=new DischargeSummaryNewTbl();
									DischSummServListTbl bean2o = new DischSummServListTbl();
									dis.setNewDischargeSummaryId(id);
									bean2o.setDischargeSummaryNewTbl(dis);
									bean2o.setOthers(request.getParameter("othersSuggServices"));
									util.save(bean2o);
								}
								
								
								Integer drugstablelength=0;
								Integer lenth=0;
								if(request.getParameter("drugstablelength")!=null && !request.getParameter("drugstablelength").equals("") && request.getParameter("drugstablelength").length()>0){
									drugstablelength =Integer.parseInt(request.getParameter("drugstablelength"));
									lenth=drugstablelength;
								}
								DischSumNewMedicaTbl bean3 = null;
								for(int i = 1; i<=lenth; i++){
									
									bean3 = new DischSumNewMedicaTbl();
									if(request.getParameter("serviceRenderId"+i)!=null && !request.getParameter("serviceRenderId"+i).equals("")){
										
									}
									DischargeSummaryNewTbl dis=new DischargeSummaryNewTbl();
									dis.setNewDischargeSummaryId(id);
									bean3.setDischargeSummaryNewTbl(dis);
									if(request.getParameter("hdrugss"+i)!=null && !request.getParameter("hdrugss"+i).equals("")){
										bean3.setDrugs(request.getParameter("hdrugss"+i));
									}
									if(request.getParameter("molecules"+i)!=null && !request.getParameter("molecules"+i).equals("")){
									bean3.setGeneric(request.getParameter("molecules"+i));
									}
									if(request.getParameter("laboratory"+i)!=null && !request.getParameter("laboratory"+i).equals("")){
									bean3.setCategory(request.getParameter("laboratory"+i));
									}
									if(request.getParameter("route"+i)!=null && !request.getParameter("route"+i).equals("")){
									bean3.setRoute(request.getParameter("route"+i));
									}
									if(request.getParameter("duration"+i)!=null && !request.getParameter("duration"+i).equals("")){
										bean3.setFrequency(request.getParameter("duration"+i));
									}
								
									if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equalsIgnoreCase("")){
										bean3.setDosageQuantity( Integer.parseInt(request.getParameter("quantity"+i)));
									}
									
									if(request.getParameter("duration"+i)!=null && !request.getParameter("duration"+i).equalsIgnoreCase("")){
										String dosages=request.getParameter("duration"+i);
										Integer calDosage=0;
										if(dosages.equals("OD") || dosages.equals("HS") || dosages.equals("SOS") || dosages.equals("STAT")){
											calDosage 	= 	1;
										} else if(dosages.equals("BD")){
											calDosage 	= 	2;
										} else if(dosages.equals("TD")){
											calDosage 	= 	3;
										} else if(dosages.equals("QD")){
											calDosage 	= 	4;
										} else if(dosages.equals("HS")){
											calDosage 	= 	5;
										} else if(dosages.equals("SOS")){
											calDosage 	= 	6;
										} else if(dosages.equals("STAT")){
											calDosage 	= 	7;
										} 
										bean3.setDuration(calDosage);
									}
									if(request.getParameter("durationUom"+i)!=null && !request.getParameter("durationUom"+i).equalsIgnoreCase("")){
										bean3.setDurationUom(request.getParameter("durationUom"+i));
									}
									if(request.getParameter("hQuantity"+i)!=null && !request.getParameter("hQuantity"+i).equalsIgnoreCase("")){
										bean3.setQuantity( Integer.parseInt(request.getParameter("hQuantity"+i)));
									}
									if(request.getParameter("date"+i)!=null && !request.getParameter("date"+i).equalsIgnoreCase("")){
										bean3.setOrderDate(sdf.parse(request.getParameter("date"+i)));
										System.out.println("--date---"+request.getParameter("date"+i));
									}
									if(request.getParameter("doctor"+i)!=null && !request.getParameter("doctor"+i).equals("")){
										bean3.setOrderBy(request.getParameter("doctor"+i));
									}
									if((request.getParameter("medSuggestion"+i) != null && request.getParameter("medSuggestion"+i).equalsIgnoreCase("on")) ||((request.getParameter("medSuggestionOne"+i) != null && request.getParameter("medSuggestionOne"+i).equalsIgnoreCase("on")))) {
										bean3.setDeleteFlag((byte)1);
									} else {
										bean3.setDeleteFlag((byte)0);
									}
									synchronized (this) {
										 dao.save(bean3);
									}
								}
								if(request.getParameter("othersSuggMedis")!=null && !request.getParameter("othersSuggMedis").equals("")){
									DischargeSummaryNewTbl dis=new DischargeSummaryNewTbl();
									DischSumNewMedicaTbl bean3o =  new DischSumNewMedicaTbl();
									dis.setNewDischargeSummaryId(id);
									bean3o.setDischargeSummaryNewTbl(dis);
									bean3o.setOthers(request.getParameter("othersSuggMedis"));
									util.save(bean3o);
								}
		 		  	 			TurnAroundDischargeTbl discharge=new TurnAroundDischargeTbl();
		 		  	 			discharge.setGeneratedDate(new Date(System.currentTimeMillis()));
		 		  	 			discharge.setGeneratedTime(new Date(System.currentTimeMillis()));
		 		  	 			discharge.setUserProfilesTbl(user);
		 		  	 			dao.save(discharge);
		 		  	 		    
		 		  	 			util.updateCurrentRunningNumber(2612,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
		 		  	 			
		 		  	 		 dao.updateBedStatus(bedId,"MD");//Change Bed status to MD it  means completed Medical Discharge
		 		  	 	String newDischargeSummaryIdOne =   "";
		 		  	 	String newDischargeSummaryId ="";
		 		  	 	if(bean!=null && bean.getNewDischargeSummaryId()!=null){
		 		  	 	 newDischargeSummaryId 	=   bean.getNewDischargeSummaryId();
		 		  	 	}
		 		  		String dischSumNewMedicaId 		=   "";
		 		  		String dischSummServListId      =   "";
		 		  		String dischargeDesc            =   "dischargeSummary";
		 		  		String logoStatus 				=   "";
		 		  		
		 		  			newDischargeSummaryIdOne = dao.dischargeSummaryPrint(patientId, episodeId, newDischargeSummaryId, dischargeDesc,request,logoStatus,dischSummServListId,dischSumNewMedicaId);
		 		  			if(newDischargeSummaryIdOne!=null && !newDischargeSummaryIdOne.equalsIgnoreCase("")){
		 		  				request.setAttribute("newDisId", newDischargeSummaryIdOne);
		 		  		      }
	 		  	 			 request.setAttribute("status"," Discharge Succesfully with Id:"+id);
							} else {
								request.setAttribute("status","Failed to  Discharge Summary for patient");
							}
						} else {
							request.setAttribute("status","DischargeSummary is already Initiated for this patient");
									
						}
					}
			
			} else {
				request.setAttribute("status", "resubmit");
				return mapping.findForward("reSubmit");
			}
		}
		catch (Exception e) {
			log.error(e);
			util.printStackTraceMessage(e);
		}
		return mapping.findForward("success");
	}
//dischargeSearch
public  ActionForward dischargeSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws Exception {
	
	ArrayList<EpisodeServiceRenderedTbl>	list	=	null;

	try{
		String patientId	=	request.getParameter("patientId");
		String episodeId	=	request.getParameter("episodeId");
		list				=	dao.getDischargeServiceList(patientId,episodeId);
		if(list!=null && list.size()>0){
			request.setAttribute("list", list);
		}else{
			request.setAttribute("status", "There is No Record With This Search Criteria");
		}
		
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	return mapping.findForward("success");
}

public ActionForward dischargeSumPrint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	
	
	String patientId				=	"";
	String episodeId				=	"";
	String newDischargeSummaryId 	=   "";
	String dischSumNewMedicaId 		=   "";
	String dischSummServListId      =   "";
	String dischargeDesc            =   "";
	String logoStatus 				=   "";
	String newDischargeSummaryIdOne =   "";
	if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
		patientId = request.getParameter("patientId");
	}
	if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
		episodeId = request.getParameter("episodeId");
	}
	if(request.getParameter("newDischargeSummaryId")!=null && !request.getParameter("newDischargeSummaryId").equals("")){
		newDischargeSummaryId =request.getParameter("newDischargeSummaryId");
	}
	if(request.getParameter("dischargeDesc")!=null && !request.getParameter("dischargeDesc").equals("")){
		dischargeDesc =request.getParameter("dischargeDesc");
	}
	if(request.getParameter("dischSumNewMedicaId")!=null &&!request.getParameter("dischSumNewMedicaId").equals("")){
		dischSumNewMedicaId =request.getParameter("dischSumNewMedicaId");
	}
	if(request.getParameter("dischSummServListId")!=null && !request.getParameter("dischSummServListId").equals("")){
		dischSummServListId=request.getParameter("dischSummServListId");
	}
	
	if("dischargeSummary".contains(dischargeDesc)){
		newDischargeSummaryIdOne = dao.dischargeSummaryPrint(patientId, episodeId, newDischargeSummaryId, dischargeDesc,request,logoStatus,dischSummServListId,dischSumNewMedicaId);
		if(newDischargeSummaryIdOne!=null && !newDischargeSummaryIdOne.equalsIgnoreCase("")){
			request.setAttribute("newDisId", newDischargeSummaryIdOne);
	}
	}
	else if("tNote".contains(dischargeDesc)){
		newDischargeSummaryIdOne = dao.transferNotePrint(patientId, episodeId, newDischargeSummaryId, dischargeDesc,request,logoStatus,dischSummServListId,dischSumNewMedicaId);
			if(newDischargeSummaryIdOne!=null && !newDischargeSummaryIdOne.equalsIgnoreCase("")){
		request.setAttribute("newDisId", newDischargeSummaryIdOne);
	}
	}
	else if("doma".contains(dischargeDesc)){
		newDischargeSummaryIdOne = dao.dischargeOnMedicalPrint(patientId, episodeId, newDischargeSummaryId, dischargeDesc,request,logoStatus,dischSummServListId,dischSumNewMedicaId);
			if(newDischargeSummaryIdOne!=null && !newDischargeSummaryIdOne.equalsIgnoreCase("")){
		request.setAttribute("newDisId", newDischargeSummaryIdOne);
	}
	}
	else{
		"ds".contains(dischargeDesc);
		newDischargeSummaryIdOne = dao.deathSummaryPrint(patientId, episodeId, newDischargeSummaryId, dischargeDesc,request,logoStatus,dischSummServListId,dischSumNewMedicaId);
		if(newDischargeSummaryIdOne!=null && !newDischargeSummaryIdOne.equalsIgnoreCase(""))
			request.setAttribute("newDisId", newDischargeSummaryIdOne);
		}
	
	
	
	return mapping.findForward("success");
}

	
//hari


public ActionForward dischargeSummarySearch1(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	
	Collection<Object[]> list	=	new ArrayList<Object[]>();
	String fromDate1		=	request.getParameter("fromDate");
	String toDate2		=	request.getParameter("toDate");
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	Date fromDate			=	null;
	Date toDate				=	null;
	if(fromDate1 != null && !fromDate1.equals("")) {
		fromDate			=	 util.convertStringToDateFormat(fromDate1);
	}
	if(toDate2 != null && !toDate2.equals("")) {
		toDate				=	 util.convertStringToDateFormat(toDate2);
	}
	JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
	String sEcho 			= 	param.sEcho;
	long pageNo				=	0;
	if(param.iDisplayStart==0){
		pageNo				=	1;
	}else{
		pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
	}
	EntityWithPageCount ep	=	dao.dischargeSummarySearch1(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
		for(Object[] ed : list) {
			
			JsonArray row 	= 	new JsonArray();
			//patient Id
			row.add(new JsonPrimitive(""));
			if(ed.length>0 && ed[0]!=null){
				row.add(new JsonPrimitive(ed[0].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			// Episode Id
			if(ed.length>1 && ed[1]!=null){
				row.add(new JsonPrimitive(ed[1].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//P name
			if(ed.length>2 && ed[2]!=null && !ed[2].toString().equals("")){
				row.add(new JsonPrimitive(ed[2].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Gender
			if(ed.length>3 && ed[3]!=null && !ed[3].toString().equals("")){
				row.add(new JsonPrimitive(ed[3].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Attending Doctor
			if(ed.length>4 && ed[4]!=null && !ed[4].toString().equals("")){
				row.add(new JsonPrimitive(ed[4].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Speciality
			if(ed.length>5 && ed[5]!=null && !ed[5].toString().equals("")){
				row.add(new JsonPrimitive(ed[5].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Nurshing Station
			if(ed.length>6 && ed[6]!=null && !ed[6].toString().equals("")){
				row.add(new JsonPrimitive(ed[6].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Room
			if(ed.length>7 && ed[7]!=null && !ed[7].toString().equals("")){
				row.add(new JsonPrimitive(ed[7].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Bed
			if(ed.length>8 && ed[8]!=null && !ed[8].toString().equals("")){
				row.add(new JsonPrimitive(ed[8].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Medical dischargeId
			if(ed.length>9 && ed[9]!=null){
				row.add(new JsonPrimitive(ed[9].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			// MedicalDischarge  date
			if(ed.length>10 && ed[10]!=null){
				row.add(new JsonPrimitive(sdf.format(ed[10])));
				//row.add(new JsonPrimitive(sdf.format((Date)ed[10])));
			}else{
				row.add(new JsonPrimitive(""));
			}
			// DischargeSummaryId
			if(ed.length>11 && ed[11]!=null){
				row.add(new JsonPrimitive(ed[11].toString()));
			}else{
				row.add(new JsonPrimitive(""));
			}
			//Discharge Summary Date
			if(ed.length>12 && ed[12]!=null){
				row.add(new JsonPrimitive(sdf.format( ed[12])));
			}else{
				row.add(new JsonPrimitive(""));
			}
			data.add(row);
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
		util.printStackTraceMessage(e);
		log.error(e);
		e.printStackTrace();
		response.setContentType("text/html");
		response.getWriter().print(e.getMessage());
		return mapping.findForward("failure");
	}
}


public ActionForward searchDischargeDetails1(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	
	String success="";
	try{
		ArrayList list=new ArrayList();
		MedicalDischargeDetailsTbl bean=(MedicalDischargeDetailsTbl)form;
		
		PatientDetailsTbl pat = new PatientDetailsTbl();
		String pid="";
		String episode= "";
		if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
			pid=request.getParameter("patientId");
			pat.setPatientId("pid");
			if(bean !=null)
			bean.setPatientDetailsTbl(pat);
		}
		if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")) {
			episode=request.getParameter("episodeId");
		}
		String medicaldischarge	=	request.getParameter("medicaldischarge");
		EpisodeDetailsTbl epd = dao.getEpisodeIdForMd1(pid,episode);
		BookBedTbl book=null;
		if(epd!=null){
			 book=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", epd.getEpisodeId(),"episodeDetailsTbl.status","open");
		}
		if(book!=null){
			epd.setNursingStationName(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc());
			epd.setBedName(book.getMasterBedTbl().getBedName());
			epd.setMasterBedTbl(book.getMasterBedTbl());
		}
		String epid = epd.getEpisodeId();
		ArrayList unConfirmedList = dao.checkAndGetUnConfirmedServices(pid,epid);
			list=dao.selectFromDb1(pid,epid);
			request.setAttribute("FormBean",list);
			if(list.size()>0){
				Iterator iterator = list.iterator();
				while (iterator.hasNext()) {
					MedicalDischargeDetailsTbl bean1 = (MedicalDischargeDetailsTbl)iterator.next();
					bean1.setEpisodeDetailsTbl(epd);
					bean1.setPatientDetailsTbl(epd.getPatientDetailsTbl());
					bean1.setMedicaldischarge(medicaldischarge);
					request.setAttribute("searchmedicalbean", bean1);
					success="success";
				}
		}else{
			request.setAttribute("ServiceNotConfirmed","service");
			request.setAttribute("patientID", pid);
			request.setAttribute("episodeID", epid);
			request.setAttribute("unConfirmedServicesList", unConfirmedList);
			success="pending";
		}
			//added by Ashok
			//fetch services
		ArrayList<EpisodeServiceRenderedTbl>	tmpList				=	dao.getDischargeServiceList(pid,epid);
		if(tmpList!=null && tmpList.size()>0){
			request.setAttribute("tmpList", tmpList);
		}
		ArrayList<EpisodeServiceRenderedTbl>	tmpList1				=	dao.getDischargeServiceList1(pid,epid);
		if(tmpList1!=null && tmpList1.size()>0){
			request.setAttribute("tmpList1", tmpList1);
		}
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);

		success="failure";
	}
	return mapping.findForward(success);
}




public ActionForward updateCompleteDischarge(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	
	try{
		
		TokenProcessor				 tp    		= TokenProcessor.getInstance();
		if(tp.isTokenValid(request, true)){
			DischargeSummaryNewTbl 	bean 		= null;
			bean=new DischargeSummaryNewTbl();
			DischSummServListTbl bean1=null;
			bean1 = new DischSummServListTbl();
			EmpDetailsTbl emp			=null;
			SimpleDateFormat 		sdf			= new SimpleDateFormat("dd/MM/yyyy");
			HttpSession             session     = request.getSession(false);
			UserProfilesTbl         user		= (UserProfilesTbl) session.getAttribute("LoginDetails");
			String  				genBy		= user.getUserName()+"_";Long empId=0l;
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy							= genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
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
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmployeeId()!=null){
				empId				=	user.getEmpDetailsTbl().getEmployeeId();
			}
			PatientDetailsTbl pat				=null;
			EpisodeDetailsTbl episode			=null;
			String patientId 					="";
			String episodeId 					="";
			int bedId 							= 0;
			//why we have to added ?
			 if(request.getParameter("newDischargeSummaryId") != null && !request.getParameter("newDischargeSummaryId").equals("")) {
					bean.setNewDischargeSummaryId(request.getParameter("newDischargeSummaryId"));
				}
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")) {
				patientId = request.getParameter("patientId");
				pat = new PatientDetailsTbl();
				pat.setPatientId(patientId);
			}
			bean.setPatientDetailsTbl(pat);
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
				episode 	= 	new EpisodeDetailsTbl();
				episode.setEpisodeId(episodeId);
			}
			if(empId!=null && empId!=0l) {
				emp = new EmpDetailsTbl();
				emp.setEmployeeId(empId);
			}
			bean.setEmpDetailsTbl(emp);
			bean.setEpisodeDetailsTbl(episode);
			long serverTime 					=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate1 			=	new java.util.Date(serverTime);
			bean.setGeneratedTime(resultdate1);
			//added digital signature
			if((request.getParameter("digitalFlag") != null && request.getParameter("digitalFlag").equalsIgnoreCase("on"))||(request.getParameter("digitalFlag") != null && request.getParameter("digitalFlag").equalsIgnoreCase("on"))) {
				bean.setDigitalFlag((byte)1);
			} else {
				bean.setDigitalFlag((byte)0);
			}
				if (request.getParameter("finaldig") != null
						&& !request.getParameter("finaldig").equals("")) {
					bean.setFinalDignosisDesc(request.getParameter("finaldig"));
				}
				if (request.getParameter("icsdesc") != null
						&& !request.getParameter("icsdesc").equals("")) {
					bean.setIcdDesc(request.getParameter("icsdesc"));
				}
				if (request.getParameter("complaintadmin") != null
						&& !request.getParameter("complaintadmin").equals("")) {
					bean.setChiefComplaintDesc(request
							.getParameter("complaintadmin"));
				}
				if (request.getParameter("pastHistory") != null
						&& !request.getParameter("pastHistory").equals("")) {
					bean.setPastHistoryDesc(request.getParameter("pastHistory"));
				}
				if (request.getParameter("historyOfAllergy") != null
						&& !request.getParameter("historyOfAllergy").equals("")) {
					bean.setHisAllergyDesc(request
							.getParameter("historyOfAllergy"));
				}
				if (request.getParameter("physicaladmin") != null
						&& !request.getParameter("physicaladmin").equals("")) {
					bean.setPhysicaladmin(request.getParameter("physicaladmin"));
				}
				if (request.getParameter("tempbaseresult") != null
						&& !request.getParameter("tempbaseresult").equals("")) {
					bean.setTempBasedDesc(request
							.getParameter("tempbaseresult"));
				}
				if (request.getParameter("inHospCourse") != null
						&& !request.getParameter("inHospCourse").equals("")) {
					bean.setInHospCourse(request.getParameter("inHospCourse"));
				}
				if (request.getParameter("procudure") != null
						&& !request.getParameter("procudure").equals("")) {
					bean.setProcDesc(request.getParameter("procudure"));
				}
				if (request.getParameter("refDoctors") != null
						&& !request.getParameter("refDoctors").equals("")) {
					bean.setRefDoctors(request.getParameter("refDoctors"));
				}
				if (request.getParameter("transfusion") != null
						&& !request.getParameter("transfusion").equals("")) {
					bean.setTransfusion(request.getParameter("transfusion"));
				}
				if (request.getParameter("operativeNotedetailImpl") != null
						&& !request.getParameter("operativeNotedetailImpl")
								.equals("")) {
					bean.setOperativeNoteDesc(request
							.getParameter("operativeNotedetailImpl"));
				}
				if (request.getParameter("conditionDisc") != null
						&& !request.getParameter("conditionDisc").equals("")) {
					bean.setConditionDisc(request.getParameter("conditionDisc"));
				}
				if (request.getParameter("dietSpecified") != null
						&& !request.getParameter("dietSpecified").equals("")) {
					bean.setDietSpecified(request.getParameter("dietSpecified"));
				}
				if (request.getParameter("review") != null
						&& !request.getParameter("review").equals("")) {
					bean.setReview(request.getParameter("review"));
				}
				if (request.getParameter("dischargeType") != null
						&& !request.getParameter("dischargeType").equals("")) {
					bean.setDischargeDesc(request.getParameter("dischargeType"));
				}
				if (request.getParameter("damaDischarge") != null
						&& !request.getParameter("damaDischarge").equals("")) {
					bean.setDamaDischarge(request.getParameter("damaDischarge"));

				}
				if (request.getParameter("conditionTransfer") != null
						&& !request.getParameter("conditionTransfer").equals("")) {
					bean.setConditionTransfer(request.getParameter("conditionTransfer"));
				}
				if(request.getParameter("foodDrugInteraction")!=null
						&& !request.getParameter("foodDrugInteraction").equals("")){
					bean.setFoodDrugInteraction(request.getParameter("foodDrugInteraction"));
				}
				if(request.getParameter("vitalsOnAdmission") !=null
						&& ! request.getParameter("vitalsOnAdmission").equals("")){
					bean.setVitalsOnAdmission(request.getParameter("vitalsOnAdmission"));
				}
				
				if(request.getParameter("timeDateCriticalSituation") !=null
						&& ! request.getParameter("timeDateCriticalSituation").equals("")){
					bean.setTimeDateCriticalSituation(request.getParameter("timeDateCriticalSituation"));
				}
				if(request.getParameter("declaredToBeCritical") !=null
						&& ! request.getParameter("declaredToBeCritical").equals("")){
					bean.setDeclaredToBeCritical(request.getParameter("declaredToBeCritical"));
				}
				if(request.getParameter("furMngtAftDeclCritical") !=null
						&& ! request.getParameter("furMngtAftDeclCritical").equals("")){
					bean.setFurMngtAftDeclCritical(request.getParameter("furMngtAftDeclCritical"));
				}
				if(request.getParameter("terminalResuscitation") !=null
						&& ! request.getParameter("terminalResuscitation").equals("")){
					bean.setTerminalResuscitation(request.getParameter("terminalResuscitation"));
				}
				if(request.getParameter("caseSummary") !=null
						&& ! request.getParameter("caseSummary").equals("")){
					bean.setCaseSummary(request.getParameter("caseSummary"));
				}
				if(request.getParameter("causeOfDeathCertificate") !=null
						&& ! request.getParameter("causeOfDeathCertificate").equals("")){
					bean.setCauseOfDeathCertificate(request.getParameter("causeOfDeathCertificate"));
				}
				Integer	noServices	=	0;
				if(request.getParameter("serviceTblLength")!=null && !request.getParameter("serviceTblLength").equals("")){
					noServices	=	Integer.parseInt(request.getParameter("serviceTblLength"));
				}
				
				int drugTblLen = 0;
				if(request.getParameter("drugstablelength")!=null && !request.getParameter("drugstablelength").equalsIgnoreCase("")){
					drugTblLen = Integer.parseInt(request.getParameter("drugstablelength"));
				}
				Date date				=	new Date();
				bean.setDischargeSumDate(date);
		    	bean.setGeneratedBy(genBy);
		    	bean.setUpdatedBy(genBy);
		    	bean.setUpdateDate(date);
		    	bean1.setGeneratedDate(date);
		    	
				
					synchronized (this) {
						boolean checkFlag = dao.checkDischargeSummary1(request.getParameter("patientId"),request.getParameter("episodeId"));
						if (checkFlag) {
							
							boolean saveflag = util.update(bean);
							if(saveflag){
								
								if(noServices!=0){
									util.deleteFromTable("DischSummServListTbl", "dischargeSummaryNewTbl.newDischargeSummaryId", bean.getNewDischargeSummaryId(), 0);
								}
								for(int i=1;i<=noServices;i++){
									DischargeSummaryNewTbl dis=new DischargeSummaryNewTbl();
									DischSummServListTbl bean2 = new DischSummServListTbl();;
									
										if(request.getParameter("dischSummServListId"+i)!=null && !request.getParameter("dischSummServListId"+i).equals("")){
											bean2 = (DischSummServListTbl)util.getObjectWithTwoConditions("DischSummServListTbl", "dischSummServListId", request.getParameter("dischSummServListId"+i), "", "");
										}else{
											dis.setNewDischargeSummaryId(request.getParameter("newDischargeSummaryId"));
											bean2.setDischargeSummaryNewTbl(dis);
										}
										if(bean2==null){
											bean2=new DischSummServListTbl();
											dis.setNewDischargeSummaryId(request.getParameter("newDischargeSummaryId"));
											bean2.setDischargeSummaryNewTbl(dis);
										}
										if (request.getParameter("serviceGroup"+i) != null && !request.getParameter("serviceGroup"+i).equals("")) {
												bean2.setServiceGroup(request.getParameter("serviceGroup"+i).toString());
										}
										if (request.getParameter("ServiceName"+i) != null && !request.getParameter("ServiceName"+i).equals("")) {
											bean2.setServiceName(request.getParameter("ServiceName"+i));
										}
										if (request.getParameter("serviceAlias"+i) != null && !request.getParameter("serviceAlias"+i).equals("")) {
											bean2.setServiceName(request.getParameter("serviceAlias"+i));
										}
										if (request.getParameter("modifySerCode"+i) != null && !request.getParameter("modifySerCode"+i).equals("")) {
											bean2.setDosageDays(request.getParameter("modifySerCode"+i));
										}
										if (request.getParameter("quantity"+i) != null && !request.getParameter("quantity"+i).equals("")) {
											bean2.setQuantity( Integer.parseInt(request.getParameter("quantity"+i)));
										}
										if (request.getParameter("generatedBy"+i) != null && !request.getParameter("generatedBy"+i).equals("")) {
											bean2.setGeneratedBy(request.getParameter("generatedBy"+i));
										}
										if (request.getParameter("generatedDate"+i) != null && !request.getParameter("generatedDate"+i).equals("")) {
											bean2.setGeneratedDate(sdf.parse(request.getParameter("generatedDate"+i)));
										}else{
											bean2.setGeneratedDate(new Date(System.currentTimeMillis()));
										}
										
										if((request.getParameter("invServicesOne"+i) != null && request.getParameter("invServicesOne"+i).equalsIgnoreCase("on"))||(request.getParameter("invServices"+i) != null && request.getParameter("invServices"+i).equalsIgnoreCase("on"))) {
											bean2.setDeleteFlag((byte)1);
										} else {
											bean2.setDeleteFlag((byte)0);
										}
									util.update(bean2);
								}
								if(drugTblLen!=0){
									util.deleteFromTable("DischSumNewMedicaTbl", "dischargeSummaryNewTbl.newDischargeSummaryId", bean.getNewDischargeSummaryId(), 0);
								}
								for(int i = 1; i<=drugTblLen; i++){
									DischargeSummaryNewTbl dis=new DischargeSummaryNewTbl();
									DischSumNewMedicaTbl bean3 = new DischSumNewMedicaTbl();
									
									if(request.getParameter("dischSumNewMedicaId"+i)!=null && !request.getParameter("dischSumNewMedicaId"+i).equals("")){
										bean3 = (DischSumNewMedicaTbl)util.getObjectWithTwoConditions("DischSumNewMedicaTbl", "dischSumNewMedicaId", request.getParameter("dischSumNewMedicaId"+i), "", "");
									}else{
											dis.setNewDischargeSummaryId(request.getParameter("newDischargeSummaryId"));
											bean3.setDischargeSummaryNewTbl(dis);
									}
									if(bean3==null){
										bean3=new DischSumNewMedicaTbl();
										dis.setNewDischargeSummaryId(request.getParameter("newDischargeSummaryId"));
										bean3.setDischargeSummaryNewTbl(dis);
									}
									if(request.getParameter("hdrugss"+i)!=null && !request.getParameter("hdrugss"+i).equals("")){
									bean3.setDrugs(request.getParameter("hdrugss"+i));
									}
									if(request.getParameter("molecules"+i)!=null && !request.getParameter("molecules"+i).equals("")){
									bean3.setGeneric(request.getParameter("molecules"+i));
									}
									if(request.getParameter("laboratory"+i)!=null && !request.getParameter("laboratory"+i).equals("")){
									bean3.setCategory(request.getParameter("laboratory"+i));
									}
									if(request.getParameter("route"+i)!=null && !request.getParameter("route"+i).equals("")){
									bean3.setRoute(request.getParameter("route"+i));
									}
									if(request.getParameter("duration"+i)!=null && !request.getParameter("duration"+i).equals("")){
										bean3.setFrequency(request.getParameter("duration"+i));
									}
								
									if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equalsIgnoreCase("")){
										bean3.setDosageQuantity( Integer.parseInt(request.getParameter("quantity"+i)));
									}
									
									if(request.getParameter("duration"+i)!=null && !request.getParameter("duration"+i).equalsIgnoreCase("")){
										String dosages=request.getParameter("duration"+i);
										Integer calDosage=0;
										if(dosages.equals("OD") || dosages.equals("HS") || dosages.equals("SOS") || dosages.equals("STAT")){
											calDosage 	= 	1;
										} else if(dosages.equals("BD")){
											calDosage 	= 	2;
										} else if(dosages.equals("TD")){
											calDosage 	= 	3;
										} else if(dosages.equals("QD")){
											calDosage 	= 	4;
										} else if(dosages.equals("HS")){
											calDosage 	= 	5;
										} else if(dosages.equals("SOS")){
											calDosage 	= 	6;
										} else if(dosages.equals("STAT")){
											calDosage 	= 	7;
										} 
										bean3.setDuration(calDosage);
									}
									
									if(request.getParameter("hQuantity"+i)!=null && !request.getParameter("hQuantity"+i).equalsIgnoreCase("")){
										bean3.setQuantity( Integer.parseInt(request.getParameter("hQuantity"+i)));
										System.out.println("--hQuantity---4-"+request.getParameter("hQuantity"+i)+"--hDeptId---"+request.getParameter("hDeptId"+i));
									}
									
									if(request.getParameter("durationUom"+i)!=null && !request.getParameter("durationUom"+i).equalsIgnoreCase("")){
										bean3.setDurationUom(request.getParameter("durationUom"+i));
										System.out.println("--durationUom-Day(s)--"+request.getParameter("durationUom"+i));
									}
									
									if(request.getParameter("date"+i)!=null && !request.getParameter("date"+i).equalsIgnoreCase("")){
										bean3.setOrderDate(sdf.parse(request.getParameter("date"+i)));
										System.out.println("--date---"+request.getParameter("date"+i));
									}
									if(request.getParameter("doctor"+i)!=null && !request.getParameter("doctor"+i).equals("")){
										bean3.setOrderBy(request.getParameter("doctor"+i));
									}
									if((request.getParameter("medSuggestion"+i) != null && request.getParameter("medSuggestion"+i).equalsIgnoreCase("on")) ||((request.getParameter("medSuggestionOne"+i) != null && request.getParameter("medSuggestionOne"+i).equalsIgnoreCase("on")))) {
										bean3.setDeleteFlag((byte)1);
									} else {
										bean3.setDeleteFlag((byte)0);
									}
									synchronized (this) {
										 dao.update(bean3);
									}
								}
								Session session1 				= 	HibernateUtil.getSessionFactory().openSession();
								DischSummServListTbl      objSer=(DischSummServListTbl)session1.createQuery("from DischSummServListTbl dissl where dissl.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"' and dissl.others!='' and dissl.others!=null ").setMaxResults(1).uniqueResult();
								if(request.getParameter("othersSuggServices")!=null && !request.getParameter("othersSuggServices").equals("")){
									if(objSer==null){
										objSer = new DischSummServListTbl();
										objSer.setDischargeSummaryNewTbl(bean);
									}
									objSer.setOthers(request.getParameter("othersSuggServices"));
									util.update(objSer);
								}
								DischSumNewMedicaTbl      objMed=(DischSumNewMedicaTbl)session1.createQuery("from DischSumNewMedicaTbl dissl where dissl.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"' and dissl.others!='' and dissl.others!=null ").setMaxResults(1).uniqueResult();
								if(request.getParameter("othersSuggMedis")!=null && !request.getParameter("othersSuggMedis").equals("")){
									
									if(objMed==null){
										objMed = new DischSumNewMedicaTbl();
										objMed.setDischargeSummaryNewTbl(bean);
									}
									objMed.setOthers(request.getParameter("othersSuggMedis"));
									util.update(objMed);
								}
		 		  	 			TurnAroundDischargeTbl discharge=new TurnAroundDischargeTbl();
		 		  	 			discharge.setGeneratedDate(new Date(System.currentTimeMillis()));
		 		  	 			discharge.setGeneratedTime(new Date(System.currentTimeMillis()));
		 		  	 			discharge.setUserProfilesTbl(user);
		 		  	 			dao.update(discharge);
		 		  	 			
		 		  	 		 dao.updateBedStatus(bedId,"MD");//Change Bed status to MD it  means completed Medical Discharge
	 		  	 			 request.setAttribute("status"," Details updated Succesfully with Id:"+request.getParameter("newDischargeSummaryId"));
	 		  	 			dao.dischargeSummaryPrint(patientId, episodeId, request.getParameter("newDischargeSummaryId"), "dischargeDesc",request,"logoStatus","dischSummServListId","dischSumNewMedicaId");
	 		  	 			request.setAttribute("newDisId", request.getParameter("newDischargeSummaryId"));
							} else {
								request.setAttribute("status","Failed to  Discharge Summary for patient");
							}
						} else {
							request.setAttribute("status","DischargeSummary is already Initiated for this patient");
									
						}
					}
				
			} else {
				request.setAttribute("status", "resubmit");
				return mapping.findForward("reSubmit");
			}
		}
		catch (Exception e) {
			log.error(e);
			util.printStackTraceMessage(e);
		}
		return mapping.findForward("success");
	}

public ActionForward searchDischargeSummaryDisplay(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	
	String success="";
	try{
		
			MedicalDischargeDetailsTbl bean1=new MedicalDischargeDetailsTbl();
			ArrayList<DischSummServListTbl> bean2= new ArrayList<DischSummServListTbl>();
			ArrayList<DischSumNewMedicaTbl> bean3= new ArrayList<DischSumNewMedicaTbl>();
			String medicaldischargeId	=	request.getParameter("dischargeId");
			String medicaldischargeId1	=	request.getParameter("medicalDischargeId");
			DischargeSummaryNewTbl dsntbl=null;
			EpisodeDetailsTbl epd1=null;
			if(medicaldischargeId!=null){
				dsntbl =(DischargeSummaryNewTbl)util.getObject("DischargeSummaryNewTbl", "newDischargeSummaryId", medicaldischargeId, 0, 0);
			}
			if(dsntbl!=null && !dsntbl.equals("")){
				if(medicaldischargeId1!=null)
					bean1						=	dao.getMedicalDischareDetails(medicaldischargeId1);
				bean2						=	dao.getDischareDetailsService(dsntbl.getEpisodeDetailsTbl().getEpisodeId());
				bean3						=	dao.getMedicalTwoDischareDetails(dsntbl.getEpisodeDetailsTbl().getEpisodeId());
				epd1=dsntbl.getEpisodeDetailsTbl();
			}
			
			BookBedTbl book1=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", epd1.getEpisodeId(),"episodeDetailsTbl.status","open");
			if(book1!=null){
				epd1.setNursingStationName(book1.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc());
				epd1.setBedName(book1.getMasterBedTbl().getBedName());
			}
			
		DischargeSummaryNewTbl  bean = new DischargeSummaryNewTbl();
		String newDischargeSummaryId	=	request.getParameter("dischargeId");
		bean						=	dao.getSearchDischargeSummaryDisplay(newDischargeSummaryId);
		EpisodeDetailsTbl epd=bean.getEpisodeDetailsTbl();
		BookBedTbl book=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", epd.getEpisodeId(),"episodeDetailsTbl.status","open");
		if(book!=null){
			epd.setNursingStationName(book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc());
			epd.setBedName(book.getMasterBedTbl().getBedName());
		}
		if(dsntbl!=null && !dsntbl.equals("")){
			ArrayList<EpisodeServiceRenderedTbl>	tmpList				=	dao.getDischargeServiceList(dsntbl.getPatientDetailsTbl().getPatientId(),dsntbl.getEpisodeDetailsTbl().getEpisodeId());
			if(tmpList!=null && tmpList.size()>0){
				request.setAttribute("tmpList", tmpList);
			}
			ArrayList<EpisodeServiceRenderedTbl>	tmpList1				=	dao.getDischargeServiceList1(dsntbl.getPatientDetailsTbl().getPatientId(),dsntbl.getEpisodeDetailsTbl().getEpisodeId());
			if(tmpList1!=null && tmpList1.size()>0){
				request.setAttribute("tmpList1", tmpList1);
			}
		}
		if(dsntbl.getEpisodeDetailsTbl().getEpisodeId()!=null){
			bean1 =(MedicalDischargeDetailsTbl)util.getObjectWithOneResult("MedicalDischargeDetailsTbl", "episodeDetailsTbl.episodeId", dsntbl.getEpisodeDetailsTbl().getEpisodeId(), 0, 0);
		}
		bean.setEpisodeDetailsTbl(epd);
		Session session 	       =	HibernateUtil.getSessionFactory().openSession();
		List<DischSumNewMedicaTbl>       listOfSuggMediOthers=session.createQuery("from DischSumNewMedicaTbl disNMId where disNMId.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"' and disNMId.others!='' and disNMId.others!=null ").list();
		List<DischSummServListTbl>       listOfSuggServicOtherts=session.createQuery("from DischSummServListTbl dissl where dissl.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"' and dissl.others!='' and dissl.others!=null ").list();
		String medOth="";
		for(DischSumNewMedicaTbl dischSumNewMedicaTbl:listOfSuggMediOthers){
			if(dischSumNewMedicaTbl!=null && !dischSumNewMedicaTbl.equals("")){
				medOth=dischSumNewMedicaTbl.getOthers();
			}
		}
		String serOth="";
		for(DischSummServListTbl dischSummServListTbl:listOfSuggServicOtherts){
			if(dischSummServListTbl!=null && !dischSummServListTbl.equals("")){
				serOth=dischSummServListTbl.getOthers();
			}
		}
		
		request.setAttribute("buttonText","update");
		request.setAttribute("dischargeSummaryDisplay", bean);	
		if(bean1!=null && bean1.equals(""))
			bean1.setEpisodeDetailsTbl(epd1);
		request.setAttribute("buttonText","update");
		request.setAttribute("searchmedicalbean", bean1);
		request.setAttribute("serviceDetails", bean2);
		request.setAttribute("Medicinedetails",bean3);
		request.setAttribute("medOth", medOth);
		request.setAttribute("serOth",serOth);

		success="success";
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);

		success="failure";
	}
	return mapping.findForward(success);
}

	// end of class
}
