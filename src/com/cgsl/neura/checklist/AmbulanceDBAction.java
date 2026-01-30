package com.cgsl.neura.checklist;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.AmbulanceConditionTbl;
//import com.cgsl.neura.bean.LinenChangingRegisterTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;




public class AmbulanceDBAction  extends DispatchAction {
	
	//org.apache.log4j.Logger log = Logger.getLogger(LinenDBAction.class);
	AmbulanceDAO fdao			=	 new AmbulanceDAO();
	Utility util			= 	 Utility.getInstance();
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy");

	

	public ActionForward saveAmbulance1 (ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-------: saveAmbulance method :---------"+LoginUserInfo.getUserInfo(request));
		AmbulanceConditionTbl bean		=   new AmbulanceConditionTbl();
		try{
				TokenProcessor tp					=	TokenProcessor.getInstance();
				if(tp.isTokenValid(request,true)) {
				HttpSession session				    =	request.getSession(false);
				boolean saveflag	               =	 false;
				int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
				long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 	    =	new java.util.Date(serverTime);
				
				UserProfilesTbl user	   		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				Date date		 				=	new Date(serverTime);
				// String fromDate1=request.getParameter("dateBox");
               //  java.util.Date dateBox=null;
				String genBy					=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				
				 if(request.getParameter("ambulanceId")!=null && !request.getParameter("ambulanceId").equals("")){
                     bean.setAmbulanceId((Integer.parseInt(request.getParameter("ambulanceId"))));
                     }
				 
				 
				 if(request.getParameter("dateBox")!=null && !request.getParameter("dateBox").equals("")){
					 Date ajay = sdf.parse(request.getParameter("dateBox"));
					 bean.setAmbulanceDate(ajay);
						//bean.setLinenDate((Date) sdf.parse(request.getParameter("dateBox")));
					}
				 
				/* if(request.getParameter("dateBox")!=null && !request.getParameter("dateBox").equals("")){
						bean.setAmbulanceDate((Date) sdf.parse(request.getParameter("dateBox")));
					}*/
				 /*if(fromDate1!=null && !fromDate1.equals("")){
					 dateBox=util.convertStringToDateFormat(fromDate1);
             }*/
				 if(request.getParameter("okLT1")!=null && !request.getParameter("okLT1").equalsIgnoreCase("on")) {
	                 bean.setConditionOfBreak(request.getParameter("okLT1"));
	           }      
	                 
	                  if(request.getParameter("okLT2")!=null && !request.getParameter("okLT2").equalsIgnoreCase("on")) {
	                             bean.setConditionOfEmergency(request.getParameter("okLT2"));
	                 }

	      
	                   if(request.getParameter("okLT4")!=null && !request.getParameter("okLT4").equalsIgnoreCase("on")) {
	                              bean.setConditionOfBattery(request.getParameter("okLT4"));
	      }
	      
	                               if(request.getParameter("okLT5")!=null && !request.getParameter("okLT5").equalsIgnoreCase("on")) {
	                                          bean.setConditionOfHeadLights(request.getParameter("okLT5"));
	                              }
	                              
	                              
	                            if(request.getParameter("okLT5")!=null && !request.getParameter("okLT5").equalsIgnoreCase("on")) {
	                                              bean.setConditionOfAirpressure(request.getParameter("okLT5"));
	                      
	                      }

	                          if(request.getParameter("okLT7")!=null && !request.getParameter("okLT7").equalsIgnoreCase("on")) {
	                                                  bean.setConditionOfSpareTyre(request.getParameter("okLT7"));
	              
	              }

	              
	                  if(request.getParameter("okLT8")!=null && !request.getParameter("okLT8").equalsIgnoreCase("on")) {
	                                                      bean.setConditionOfWipers(request.getParameter("okLT8"));
	              }
	                                                      
	                                                      
	                                                      
	                                                      
	                      if(request.getParameter("okLT9")!=null && !request.getParameter("okLT9").equalsIgnoreCase("on")) {
	                                                          bean.setDieselInTankFull(request.getParameter("okLT9"));
	                                                      }
	                                                      
	                                                      
	                          if(request.getParameter("okLT10")!=null && !request.getParameter("okLT10").equalsIgnoreCase("on")) {
	                                                              bean.setEngineOilLevel(request.getParameter("okLT10"));
	                                                      }
	                                                              
	                              if(request.getParameter("okLT11")!=null && !request.getParameter("okLT11").equalsIgnoreCase("on")) {
	                                                                  bean.setWaterCoolantLevel(request.getParameter("okLT11"));
	                                                              }
	                                                              
	                              if(request.getParameter("okLT12")!=null && !request.getParameter("okLT12").equalsIgnoreCase("on")) {
	                                                                  bean.setAC(request.getParameter("okLT12"));
	                                                              }
	                                                              
	                      if(request.getParameter("okLTR19")!=null && !request.getParameter("okLTR19").equalsIgnoreCase("on")) {
	                                                              bean.setRemarks(request.getParameter("okLTR19"));
	                                                          }
                                                          
                          if(request.getParameter("temBox")!=null && !request.getParameter("temBox").equalsIgnoreCase("on")) {
                                                                      bean.setAmbulanceDriver(request.getParameter("temBox"));
                                                                      
                                                                      }
                                                                      
                  if(request.getParameter("temBox1")!=null && !request.getParameter("temBox1").equalsIgnoreCase("on")) {
                                                                          bean.setMedicalOfficer(request.getParameter("temBox1"));
																			}
                  
                  //for checkbox
                  if(request.getParameter("field1")!=null && !request.getParameter("field1").equals("")){
                	  bean.setActFlagOne(request.getParameter("field1"));
					}else{
						bean.setActFlagOne("");
					}
					if(request.getParameter("field2")!=null && !request.getParameter("field2").equals("")){
						bean.setActFlagTwo(request.getParameter("field2"));
					}else{
						bean.setActFlagTwo("");
					}
					if(request.getParameter("field4")!=null && !request.getParameter("field4").equals("")){
						bean.setActFlagThre(request.getParameter("field4"));
					}else{
						bean.setActFlagThre("");
					}
					if(request.getParameter("field5")!=null && !request.getParameter("field5").equals("")){
						bean.setActFlagFour(request.getParameter("field5"));
					}else{
						bean.setActFlagFour("");
					}
					if(request.getParameter("field6")!=null && !request.getParameter("field6").equals("")){
						bean.setActFlagFive(request.getParameter("field6"));
					}else{
						bean.setActFlagFive("");
					}
					if(request.getParameter("field7")!=null && !request.getParameter("field7").equals("")){
						bean.setActFlagSix(request.getParameter("field7"));
					}else{
						bean.setActFlagSix("");
					}
					if(request.getParameter("field8")!=null && !request.getParameter("field8").equals("")){
						bean.setActFlagSev(request.getParameter("field8"));
					}else{
						bean.setActFlagSev("");
					}
					if(request.getParameter("field9")!=null && !request.getParameter("field9").equals("")){
						bean.setActFlagEigh(request.getParameter("field9"));
					}else{
						bean.setActFlagEigh("");
					}
					if(request.getParameter("field10")!=null && !request.getParameter("field10").equals("")){
						bean.setActFlagNine(request.getParameter("field10"));
					}else{
						bean.setActFlagNine("");
					}
                  
					if(request.getParameter("field11")!=null && !request.getParameter("field11").equals("")){
						bean.setActFlagTen(request.getParameter("field11"));
					}else{
						bean.setActFlagTen("");
					}
					
					if(request.getParameter("field12")!=null && !request.getParameter("field12").equals("")){
						bean.setActFlagElev(request.getParameter("field12"));
					}else{
						bean.setActFlagElev("");
					}
					
					if(request.getParameter("field13")!=null && !request.getParameter("field13").equals("")){
						bean.setActFlagTwe(request.getParameter("field13"));
					}else{
						bean.setActFlagTwe("");
					}
                  
                  
					bean.setGeneratedBy(genBy);
					bean.setGeneratedDate(date);
				
				Calendar cal = Calendar.getInstance();
				Long yer =	(long) cal.get(Calendar.YEAR);
				
				
				 saveflag	=	util.save(bean);
				 if(saveflag) {
                     request.setAttribute("status","Ambulance details saved successfully  : "+bean.getAmbulanceId());
             }else{
                     request.setAttribute("status","Failed to create Ambulance details ");
             }
				}
				}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			bean = null;
		}
		return mapping.findForward("success");
	}
	
	
	
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("------------search call---------------"+LoginUserInfo.getUserInfo(request));
		Collection<AmbulanceConditionTbl> list	 =	new ArrayList<AmbulanceConditionTbl>();
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	fdao.search111(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(AmbulanceConditionTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getAmbulanceId()));
				
				if(l.getAmbulanceDate()!=null && !l.getAmbulanceDate().equals("")){
					row.add(new JsonPrimitive(sdf.format(l.getAmbulanceDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if (l.getConditionOfBreak() != null && !l.getConditionOfBreak().equals("")) {
				    String condition = l.getConditionOfBreak().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				if (l.getConditionOfEmergency() != null && !l.getConditionOfEmergency().equals("")) {
				    String condition = l.getConditionOfEmergency().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				if (l.getConditionOfBattery() != null && !l.getConditionOfBattery().equals("")) {
				    String condition = l.getConditionOfBattery().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				
				
				if (l.getConditionOfHeadLights() != null && !l.getConditionOfHeadLights().equals("")) {
				    String condition = l.getConditionOfHeadLights().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				if (l.getConditionOfAirpressure() != null && !l.getConditionOfAirpressure().equals("")) {
				    String condition = l.getConditionOfAirpressure().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				if (l.getConditionOfSpareTyre() != null && !l.getConditionOfSpareTyre().equals("")) {
				    String condition = l.getConditionOfSpareTyre().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				if (l.getConditionOfWipers() != null && !l.getConditionOfWipers().equals("")) {
				    String condition = l.getConditionOfWipers().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				if (l.getDieselInTankFull() != null && !l.getDieselInTankFull().equals("")) {
				    String condition = l.getDieselInTankFull().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}
				if (l.getEngineOilLevel() != null && !l.getEngineOilLevel().equals("")) {
				    String condition = l.getEngineOilLevel().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				if (l.getWaterCoolantLevel() != null && !l.getWaterCoolantLevel().equals("")) {
				    String condition = l.getWaterCoolantLevel().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				if (l.getAC() != null && !l.getAC().equals("")) {
				    String condition = l.getAC().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				if (l.getRemarks() != null && !l.getRemarks().equals("")) {
				    String condition = l.getRemarks().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				
				if (l.getAmbulanceDriver() != null && !l.getAmbulanceDriver().equals("")) {
				    String condition = l.getAmbulanceDriver().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				
				
				if (l.getMedicalOfficer() != null && !l.getMedicalOfficer().equals("")) {
				    String condition = l.getMedicalOfficer().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				if (l.getGeneratedBy() != null && !l.getGeneratedBy().equals("")) {
				    String condition = l.getGeneratedBy().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				if (l.getUpdatedBy() != null && !l.getUpdatedBy().equals("")) {
				    String condition = l.getUpdatedBy().replaceAll("\\r\\n|\\r|\\n", " ");
				    int chunkSize = 30;
				    int length = condition.length();
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < length; i += chunkSize) {
				        result.append(condition, i, Math.min(i + chunkSize, length));
				        if (i + chunkSize < length) {
				            result.append("\n");
				        }
				    }
				    row.add(new JsonPrimitive(result.toString()));
				} else {
				    row.add(new JsonPrimitive(""));
				}

				if(l.getGeneratedDate()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getGeneratedDate())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getUpdatedBy()!=null){
					row.add(new JsonPrimitive(sdf.format(l.getUpdatedDate())));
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
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	public ActionForward searchForMwia(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("------------search call---------------"+LoginUserInfo.getUserInfo(request));
		Collection<Object[]>list	 =	new ArrayList<Object[]>();
		String fromDate1		=	request.getParameter("fromDate");
		String toDate1			=	request.getParameter("toDate");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		Date fromDate			=	null;
		Date toDate				=	null;
                   HttpSession session=request.getSession();
	         UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
	          Integer locId=0;
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(user!=null && user.getMasterLocationTbl() !=null && user.getMasterLocationTbl().getLocationId()!=null){
			locId=user.getMasterLocationTbl().getLocationId();
		}
		JQueryDataTableParamModel param 	     = 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	fdao.searchMwia(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,locId);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 	= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(Object[] l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.length>=1 && l[0]!=null){
					row.add(new JsonPrimitive(l[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//medical ware date
				if(l.length>=2 && l[1]!=null){
					row.add(new JsonPrimitive(l[1].toString().substring(0,10)));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//oxygen cylinder
				if(l.length>=3 && l[2]!=null){
				//	if(((String) l[2]).equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(l[2].toString()));
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				//ambaubag
				if(l.length>=4 && l[3]!=null){
				//	if(((String) l[3]).equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(l[3].toString()));
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Suction Apparatus
				if(l.length>=5 && l[4]!=null){
					//if(((String) l[4]).equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(l[4].toString()));
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Dressing Materials
				if(l.length>=6 && l[5]!=null){
				//	if(((String) l[5]).equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(l[5].toString()));
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Water gel Blanket
				if(l.length>=7 && l[6]!=null){
					//if(((String) l[6]).equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(l[6].toString()));
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Stretcher(2)
				if(l.length>=8 && l[7]!=null){
				//	if(((String) l[7]).equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(l[7].toString()));
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Crape Bandage / Splint
				if(l.length>=9 && l[8]!=null){
				//	if(((String) l[8]).equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(l[8].toString()));
					
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Spine Board / Cervical Collar
				if(l.length>=10 && l[9]!=null){
				//	if(((String) l[9]).equalsIgnoreCase("ok")){
					row.add(new JsonPrimitive(l[9].toString()));
				
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Torch
				/*if(l.length>=11 && l[10]!=null){
					row.add(new JsonPrimitive(l[10].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				//Drinking water 5 liters
				/*if(l.length>=12 && l[11]!=null){
					row.add(new JsonPrimitive(l[11].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				//Blanket, Sheets, Pillow, Towel
				/*if(l.length>=13 && l[12]!=null){
					row.add(new JsonPrimitive(l[12].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				//Steel basin, Urinals, Bed pan
				/*if(l.length>=14 && l[13]!=null){
					row.add(new JsonPrimitive(l[13].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				//Nursing Officer
				if(l.length>=15 && l[14]!=null){
					row.add(new JsonPrimitive(l[14].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Medical Officer
				if(l.length>=16 && l[15]!=null){
					row.add(new JsonPrimitive(l[15].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Generated By
				if(l.length>=17 && l[16]!=null){
					row.add(new JsonPrimitive(l[16].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.length>=18 && l[17]!=null){  
				 Date date = (Date) l[17];
		        SimpleDateFormat dateFormat	=	new SimpleDateFormat("dd/MM/yyyy");
		        String formattedDate = dateFormat.format(date);
		        row.add(new JsonPrimitive(formattedDate));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.length>=19 && l[20]!=null){
					MasterLocationTbl fd=(MasterLocationTbl)util.getObject("MasterLocationTbl", "locationId", l[20].toString(), 0, 0);
					row.add(new JsonPrimitive(fd.getLocationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				/*if(l.length>=19 && l[18]!=null){
					row.add(new JsonPrimitive(l[18].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.length>=20 && l[19]!=null){
					row.add(new JsonPrimitive(l[19].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}*/
				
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
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	
	
	
	public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		log.info("-----------di1spaly call---------------"+LoginUserInfo.getUserInfo(request));
		AmbulanceConditionTbl bean		=   new AmbulanceConditionTbl();
		String ambulanceId			=	request.getParameter("linenId");
		ArrayList arrayList 	=	util.tableDetails("AmbulanceConditionTbl", "ambulanceId",ambulanceId );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			bean				=	(AmbulanceConditionTbl)it.next();
		}
		request.setAttribute("floorCodeFormBean", bean);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	
		
	
	public ActionForward update(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		log.info("-----: Iten Creation update :-----"+LoginUserInfo.getUserInfo(request));
		TokenProcessor tp				   =	TokenProcessor.getInstance();
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		boolean flag = false ;
		SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy");
		long serverTime 			= 	System.currentTimeMillis(); // Get current server time.
		Date resultdate 			= 	new Date(serverTime);
		
		
		try{
			if(tp.isTokenValid(request,true)) {

				AmbulanceConditionTbl bean   	   = new AmbulanceConditionTbl() ;
				 String fromDate1=request.getParameter("dateBox");
                 java.util.Date dateBox=null;
			
				boolean saveFlag = false;
				
				if(request.getParameter("ambulanceId") != null && !request.getParameter("ambulanceId").equals("")) {
					bean 	= (AmbulanceConditionTbl)util.getObjectWithTwoConditions("AmbulanceConditionTbl", "ambulanceId", request.getParameter("ambulanceId"), "", "");   
					 }
				
				Date date		 				=	new Date(serverTime);
				// String fromDate1=request.getParameter("dateBox");
               //  java.util.Date dateBox=null;
				String genBy					=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				
				 if(request.getParameter("ambulanceId")!=null && !request.getParameter("ambulanceId").equals("")){
                     bean.setAmbulanceId((Integer.parseInt(request.getParameter("ambulanceId"))));
                     }
				 
				 
				 if(request.getParameter("dateBox")!=null && !request.getParameter("dateBox").equals("")){
					 Date ajay = sdf.parse(request.getParameter("dateBox"));
					 bean.setAmbulanceDate(ajay);
						//bean.setLinenDate((Date) sdf.parse(request.getParameter("dateBox")));
					}
				 
				/* if(request.getParameter("dateBox")!=null && !request.getParameter("dateBox").equals("")){
						bean.setAmbulanceDate((Date) sdf.parse(request.getParameter("dateBox")));
					}*/
				 /*if(fromDate1!=null && !fromDate1.equals("")){
					 dateBox=util.convertStringToDateFormat(fromDate1);
             }*/
				 if(request.getParameter("okLT1")!=null && !request.getParameter("okLT1").equalsIgnoreCase("on")) {
	                 bean.setConditionOfBreak(request.getParameter("okLT1"));
	           }      
	                 
	                  if(request.getParameter("okLT2")!=null && !request.getParameter("okLT2").equalsIgnoreCase("on")) {
	                             bean.setConditionOfEmergency(request.getParameter("okLT2"));
	                 }

	      
	                   if(request.getParameter("okLT4")!=null && !request.getParameter("okLT4").equalsIgnoreCase("on")) {
	                              bean.setConditionOfBattery(request.getParameter("okLT4"));
	      }
	      
	                               if(request.getParameter("okLT5")!=null && !request.getParameter("okLT5").equalsIgnoreCase("on")) {
	                                          bean.setConditionOfHeadLights(request.getParameter("okLT5"));
	                              }
	                              
	                              
	                            if(request.getParameter("okLT5")!=null && !request.getParameter("okLT5").equalsIgnoreCase("on")) {
	                                              bean.setConditionOfAirpressure(request.getParameter("okLT5"));
	                      
	                      }

	                          if(request.getParameter("okLT7")!=null && !request.getParameter("okLT7").equalsIgnoreCase("on")) {
	                                                  bean.setConditionOfSpareTyre(request.getParameter("okLT7"));
	              
	              }

	              
	                  if(request.getParameter("okLT8")!=null && !request.getParameter("okLT8").equalsIgnoreCase("on")) {
	                                                      bean.setConditionOfWipers(request.getParameter("okLT8"));
	              }
	                                                      
	                                                      
	                                                      
	                                                      
	                      if(request.getParameter("okLT9")!=null && !request.getParameter("okLT9").equalsIgnoreCase("on")) {
	                                                          bean.setDieselInTankFull(request.getParameter("okLT9"));
	                                                      }
	                                                      
	                                                      
	                          if(request.getParameter("okLT10")!=null && !request.getParameter("okLT10").equalsIgnoreCase("on")) {
	                                                              bean.setEngineOilLevel(request.getParameter("okLT10"));
	                                                      }
	                                                              
	                              if(request.getParameter("okLT11")!=null && !request.getParameter("okLT11").equalsIgnoreCase("on")) {
	                                                                  bean.setWaterCoolantLevel(request.getParameter("okLT11"));
	                                                              }
	                                                              
	                              if(request.getParameter("okLT12")!=null && !request.getParameter("okLT12").equalsIgnoreCase("on")) {
	                                                                  bean.setAC(request.getParameter("okLT12"));
	                                                              }
	                                                              
	                      if(request.getParameter("okLTR19")!=null && !request.getParameter("okLTR19").equalsIgnoreCase("on")) {
	                                                              bean.setRemarks(request.getParameter("okLTR19"));
	                                                          }
                                                          
                          if(request.getParameter("temBox")!=null && !request.getParameter("temBox").equalsIgnoreCase("on")) {
                                                                      bean.setAmbulanceDriver(request.getParameter("temBox"));
                                                                      
                                                                      }
                                                                      
                  if(request.getParameter("temBox1")!=null && !request.getParameter("temBox1").equalsIgnoreCase("on")) {
                                                                          bean.setMedicalOfficer(request.getParameter("temBox1"));
																			}
                  
                  //for checkbox
                  if(request.getParameter("field1")!=null && !request.getParameter("field1").equals("")){
                	  bean.setActFlagOne(request.getParameter("field1"));
					}else{
						bean.setActFlagOne("");
					}
					if(request.getParameter("field2")!=null && !request.getParameter("field2").equals("")){
						bean.setActFlagTwo(request.getParameter("field2"));
					}else{
						bean.setActFlagTwo("");
					}
					if(request.getParameter("field4")!=null && !request.getParameter("field4").equals("")){
						bean.setActFlagThre(request.getParameter("field4"));
					}else{
						bean.setActFlagThre("");
					}
					if(request.getParameter("field5")!=null && !request.getParameter("field5").equals("")){
						bean.setActFlagFour(request.getParameter("field5"));
					}else{
						bean.setActFlagFour("");
					}
					if(request.getParameter("field6")!=null && !request.getParameter("field6").equals("")){
						bean.setActFlagFive(request.getParameter("field6"));
					}else{
						bean.setActFlagFive("");
					}
					if(request.getParameter("field7")!=null && !request.getParameter("field7").equals("")){
						bean.setActFlagSix(request.getParameter("field7"));
					}else{
						bean.setActFlagSix("");
					}
					if(request.getParameter("field8")!=null && !request.getParameter("field8").equals("")){
						bean.setActFlagSev(request.getParameter("field8"));
					}else{
						bean.setActFlagSev("");
					}
					if(request.getParameter("field9")!=null && !request.getParameter("field9").equals("")){
						bean.setActFlagEigh(request.getParameter("field9"));
					}else{
						bean.setActFlagEigh("");
					}
					if(request.getParameter("field10")!=null && !request.getParameter("field10").equals("")){
						bean.setActFlagNine(request.getParameter("field10"));
					}else{
						bean.setActFlagNine("");
					}
                  
					if(request.getParameter("field11")!=null && !request.getParameter("field11").equals("")){
						bean.setActFlagTen(request.getParameter("field11"));
					}else{
						bean.setActFlagTen("");
					}
					
					if(request.getParameter("field12")!=null && !request.getParameter("field12").equals("")){
						bean.setActFlagElev(request.getParameter("field12"));
					}else{
						bean.setActFlagElev("");
					}
					
					if(request.getParameter("field13")!=null && !request.getParameter("field13").equals("")){
						bean.setActFlagTwe(request.getParameter("field13"));
					}else{
						bean.setActFlagTwe("");
					}
                  
                  
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDate(date);
				
			
				
				Calendar cal = Calendar.getInstance();
				Long yer =	(long) cal.get(Calendar.YEAR);
				
				
				 saveFlag			=	util.update(bean);
				log.info("item Mapping Update Flag "+saveFlag);
				if(saveFlag) {
					request.setAttribute("status","  Ambulance Updated Successfully  : "+bean.getAmbulanceId());
				}else{
					request.setAttribute("status","Ambulance Failed TO Update");
				}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		 }
	   
	   }catch(Exception e){		
		util.printStackTraceMessage(e);
		log.error(e);
		return mapping.findForward("failure");
	}
		return mapping.findForward("success");
	}
	
	public ActionForward saveMedicalWareInAmbulance (ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		log.info("-------: saveAmbulance method :---------"+LoginUserInfo.getUserInfo(request));
		AmbulanceConditionTbl bean		=   new AmbulanceConditionTbl();
		try{
				TokenProcessor tp					=	TokenProcessor.getInstance();
				Integer   locID                     = 0;
				if(tp.isTokenValid(request,true)) {
				HttpSession session				    =	request.getSession(false);
				boolean saveflag	               =	 false;
				long serverTime 			    =	System.currentTimeMillis(); // Get current server time.
				
				UserProfilesTbl user	   		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				Date date		 				=	new Date(serverTime);
				String genBy					=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				boolean SaveUpdateflag=false;
				if(request.getParameter("ambulanceId") != null && !request.getParameter("ambulanceId").equals("")) {
					bean 	= (AmbulanceConditionTbl)util.getObjectWithTwoConditions("AmbulanceConditionTbl", "ambulanceId", request.getParameter("ambulanceId"), "", "");   
					if(bean!=null && !bean.equals("") && bean.getAmbulanceId()!=null){
						SaveUpdateflag=true;
					}
				}
				if(user!=null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
					locID=user.getMasterLocationTbl().getLocationId();
					bean.setLocationId(locID);
				}
				if(request.getParameter("nOfficer")!=null && !request.getParameter("nOfficer").equals("")){
                     bean.setmOffier(request.getParameter("nOfficer"));
                 }
				 bean.setNoteType(request.getParameter("noteType"));
				 if(request.getParameter("mOfficer")!=null && !request.getParameter("mOfficer").equals("")){
                     bean.setMedicalOfficer(request.getParameter("mOfficer"));
                 }
				 if(request.getParameter("mwaDate")!=null && !request.getParameter("mwaDate").equals("")){
					 Date mDate = sdf.parse(request.getParameter("mwaDate"));
					 bean.setMwaDate(mDate);
				 }
				 if(request.getParameter("okLT1")!=null && !request.getParameter("okLT1").equalsIgnoreCase("")) {
					 bean.setOxyCyl(request.getParameter("okLT1"));
				 }      
                  if(request.getParameter("okLT2")!=null && !request.getParameter("okLT2").equalsIgnoreCase("")) {
                     bean.setAmbuBa(request.getParameter("okLT2"));
                  }
                   if(request.getParameter("okLT4")!=null && !request.getParameter("okLT4").equalsIgnoreCase("")) {
                	 bean.setSucApp(request.getParameter("okLT4"));
                   }
                  if(request.getParameter("okLT5")!=null && !request.getParameter("okLT5").equalsIgnoreCase("")) {
                      bean.setDreMat(request.getParameter("okLT5"));
                  }
                  if(request.getParameter("okLT6")!=null && !request.getParameter("okLT6").equalsIgnoreCase("")) {
                      bean.setWatBla(request.getParameter("okLT6"));
                  }
                  if(request.getParameter("okLT7")!=null && !request.getParameter("okLT7").equalsIgnoreCase("")) {
                      bean.setStrTwo(request.getParameter("okLT7"));
                  }
                  if(request.getParameter("okLT8")!=null && !request.getParameter("okLT8").equalsIgnoreCase("")) {
                      bean.setCraBan(request.getParameter("okLT8"));
                  }
                  if(request.getParameter("okLT9")!=null && !request.getParameter("okLT9").equalsIgnoreCase("")) {
                	  bean.setSpiBoa(request.getParameter("okLT9"));
                  }
                  if(request.getParameter("okLT10")!=null && !request.getParameter("okLT10").equalsIgnoreCase("")) {
	                  bean.setTorchL(request.getParameter("okLT10"));
	              }
                  if(request.getParameter("okLT11")!=null && !request.getParameter("okLT11").equalsIgnoreCase("")) {
                      bean.setDrinkW(request.getParameter("okLT11"));
                  }
                  if(request.getParameter("okLT12")!=null && !request.getParameter("okLT12").equalsIgnoreCase("")) {
                      bean.setBlaPil(request.getParameter("okLT12"));
                  }
                  if(request.getParameter("okLTR19")!=null && !request.getParameter("okLTR19").equalsIgnoreCase("")) {
                      bean.setRemarks(request.getParameter("okLTR19"));
                  }
                  if(request.getParameter("okLT13")!=null && !request.getParameter("okLT13").equalsIgnoreCase("")) {
                      bean.setSteBas(request.getParameter("okLT13"));
                  }
                  if(request.getParameter("okLT14")!=null && !request.getParameter("okLT14").equalsIgnoreCase("")) {
                      bean.setFirstA(request.getParameter("okLT14"));
                  }
                  if(request.getParameter("okLT15")!=null && !request.getParameter("okLT15").equalsIgnoreCase("")) {
                      bean.setBpAppa(request.getParameter("okLT15"));
                  }
                  if(request.getParameter("okLT16")!=null && !request.getParameter("okLT16").equalsIgnoreCase("")) {
                      bean.setInjHyd(request.getParameter("okLT16"));
                  }
                  if(request.getParameter("okLT17")!=null && !request.getParameter("okLT17").equalsIgnoreCase("")) {
                      bean.setInjAvi(request.getParameter("okLT17"));
                  }
                  if(request.getParameter("okLT18")!=null && !request.getParameter("okLT18").equalsIgnoreCase("")) {
                      bean.setInjAdr(request.getParameter("okLT18"));
                  }
                  if(request.getParameter("okLT19")!=null && !request.getParameter("okLT19").equalsIgnoreCase("")) {
                      bean.setInjAtr(request.getParameter("okLT19"));
                  }
                  if(request.getParameter("okLT20")!=null && !request.getParameter("okLT20").equalsIgnoreCase("")) {
                      bean.setInjDex(request.getParameter("okLT20"));
                  }
                  if(request.getParameter("okLT21")!=null && !request.getParameter("okLT21").equalsIgnoreCase("")) {
                      bean.setInjEme(request.getParameter("okLT21"));
                  }
                  if(request.getParameter("okLT22")!=null && !request.getParameter("okLT22").equalsIgnoreCase("")) {
                      bean.setInjDia(request.getParameter("okLT22"));
                  }
                  if(request.getParameter("okLT23")!=null && !request.getParameter("okLT23").equalsIgnoreCase("")) {
                      bean.setInjFor(request.getParameter("okLT23"));
                  }
                  if(request.getParameter("okLT24")!=null && !request.getParameter("okLT24").equalsIgnoreCase("")) {
                      bean.setIvFlui(request.getParameter("okLT24"));
                  }
                  if(request.getParameter("okLT25")!=null && !request.getParameter("okLT25").equalsIgnoreCase("")) {
                      bean.setIvCann(request.getParameter("okLT25"));
				  }
                  
                  //for checkbox
                  if(request.getParameter("field1")!=null && !request.getParameter("field1").equals("")){
                	  bean.setActFlagOne(request.getParameter("field1"));
					}else{
						bean.setActFlagOne("");
					}
					if(request.getParameter("field2")!=null && !request.getParameter("field2").equals("")){
						bean.setActFlagTwo(request.getParameter("field2"));
					}else{
						bean.setActFlagTwo("");
					}
					if(request.getParameter("field4")!=null && !request.getParameter("field4").equals("")){
						bean.setActFlagThre(request.getParameter("field4"));
					}else{
						bean.setActFlagThre("");
					}
					if(request.getParameter("field5")!=null && !request.getParameter("field5").equals("")){
						bean.setActFlagFour(request.getParameter("field5"));
					}else{
						bean.setActFlagFour("");
					}
					if(request.getParameter("field6")!=null && !request.getParameter("field6").equals("")){
						bean.setActFlagFive(request.getParameter("field6"));
					}else{
						bean.setActFlagFive("");
					}
					if(request.getParameter("field7")!=null && !request.getParameter("field7").equals("")){
						bean.setActFlagSix(request.getParameter("field7"));
					}else{
						bean.setActFlagSix("");
					}
					if(request.getParameter("field8")!=null && !request.getParameter("field8").equals("")){
						bean.setActFlagSev(request.getParameter("field8"));
					}else{
						bean.setActFlagSev("");
					}
					if(request.getParameter("field9")!=null && !request.getParameter("field9").equals("")){
						bean.setActFlagEigh(request.getParameter("field9"));
					}else{
						bean.setActFlagEigh("");
					}
					if(request.getParameter("field10")!=null && !request.getParameter("field10").equals("")){
						bean.setActFlagNine(request.getParameter("field10"));
					}else{
						bean.setActFlagNine("");
					}
                  
					if(request.getParameter("field11")!=null && !request.getParameter("field11").equals("")){
						bean.setActFlagTen(request.getParameter("field11"));
					}else{
						bean.setActFlagTen("");
					}
					
					if(request.getParameter("field12")!=null && !request.getParameter("field12").equals("")){
						bean.setActFlagElev(request.getParameter("field12"));
					}else{
						bean.setActFlagElev("");
					}
					
					if(request.getParameter("field13")!=null && !request.getParameter("field13").equals("")){
						bean.setMwaFlagA(request.getParameter("field13"));
					}else{
						bean.setMwaFlagA("");
					}
					if(request.getParameter("field14")!=null && !request.getParameter("field14").equals("")){
						bean.setMwaFlagB(request.getParameter("field14"));
					}else{
						bean.setMwaFlagB("");
					}
					if(request.getParameter("field15")!=null && !request.getParameter("field15").equals("")){
						bean.setMwaFlagC(request.getParameter("field15"));
					}else{
						bean.setMwaFlagC("");
					}
					if(request.getParameter("field16")!=null && !request.getParameter("field16").equals("")){
						bean.setMwaFlagD(request.getParameter("field16"));
					}else{
						bean.setMwaFlagD("");
					}
					if(request.getParameter("field17")!=null && !request.getParameter("field17").equals("")){
						bean.setMwaFlagE(request.getParameter("field17"));
					}else{
						bean.setMwaFlagE("");
					}
					if(request.getParameter("field18")!=null && !request.getParameter("field18").equals("")){
						bean.setMwaFlagF(request.getParameter("field18"));
					}else{
						bean.setMwaFlagF("");
					}
					if(request.getParameter("field19")!=null && !request.getParameter("field19").equals("")){
						bean.setMwaFlagG(request.getParameter("field19"));
					}else{
						bean.setMwaFlagG("");
					}
					if(request.getParameter("field20")!=null && !request.getParameter("field20").equals("")){
						bean.setMwaFlagH(request.getParameter("field20"));
					}else{
						bean.setMwaFlagH("");
					}
					if(request.getParameter("field21")!=null && !request.getParameter("field21").equals("")){
						bean.setMwaFlagI(request.getParameter("field21"));
					}else{
						bean.setMwaFlagI("");
					}
					if(request.getParameter("field22")!=null && !request.getParameter("field22").equals("")){
						bean.setMwaFlagJ(request.getParameter("field22"));
					}else{
						bean.setMwaFlagJ("");
					}
					if(request.getParameter("field23")!=null && !request.getParameter("field23").equals("")){
						bean.setMwaFlagK(request.getParameter("field23"));
					}else{
						bean.setMwaFlagK("");
					}
					if(request.getParameter("field24")!=null && !request.getParameter("field24").equals("")){
						bean.setMwaFlagL(request.getParameter("field24"));
					}else{
						bean.setMwaFlagL("");
					}
					if(request.getParameter("field25")!=null && !request.getParameter("field25").equals("")){
						bean.setMwaFlagM(request.getParameter("field25"));
					}else{
						bean.setMwaFlagM("");
					}
					if(request.getParameter("field26")!=null && !request.getParameter("field26").equals("")){
						bean.setMwaFlagN(request.getParameter("field26"));
					}else{
						bean.setMwaFlagN("");
					}
					if(request.getParameter("field27")!=null && !request.getParameter("field27").equals("")){
						bean.setMwaFlagO(request.getParameter("field27"));
					}else{
						bean.setMwaFlagO("");
					}
					
				if(SaveUpdateflag){
					bean.setUpdatedBy(genBy);
					bean.setUpdatedDate(date);
					
					util.update(bean);
				}else{
					bean.setGeneratedBy(genBy);
					bean.setGeneratedDate(date);
					
					saveflag	=	util.save(bean);
				}
				 if(saveflag) {
                     request.setAttribute("status","Medical Ware In Ambulance Saved Successfully  : "+bean.getAmbulanceId());
				 }else if(SaveUpdateflag){
					 request.setAttribute("status","Medical Ware In Ambulance Updated Successfully  : "+bean.getAmbulanceId());
				 }else{
                     request.setAttribute("status","Failed To Save/Update Medical Ware In Ambulance ");
				 }
				}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			bean = null;
		}
		return mapping.findForward("success");
	}	
}
