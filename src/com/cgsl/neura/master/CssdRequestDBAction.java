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

import com.cgsl.neura.bean.CssdRequestDetailsTbl;
import com.cgsl.neura.bean.CssdStoreTbl;
import com.cgsl.neura.bean.MasterNursingStationTbl;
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
public class CssdRequestDBAction extends DispatchAction {	
	 Utility	util				=	Utility.getInstance();
	 CssdRequestDAO  dao 		 	= new CssdRequestDAO();
	 org.apache.log4j.Logger log	=	Logger.getLogger(CssdRequestDBAction.class);
	 SimpleDateFormat sdf			=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	 //rajababu
  public ActionForward searchCssdMaterials(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
	  
	    Collection<Object[]> list	=	new ArrayList<Object[]>();
	    String setId		=	request.getParameter("setId");
	    String setCode		=	request.getParameter("setCode");
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
			if(param.iDisplayStart==0){
					pageNo				=	1;
				}else{
					pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
				}
				EntityWithPageCount ep	=	dao.searchCssdMaterilas(setId,setCode,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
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
  //rajababu
  public ActionForward saveCssdRequest(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	  
	  	try{
	  		CssdRequestDetailsTbl cssdsend				=	new CssdRequestDetailsTbl() ;
	  		MasterSetTbl msset                          =   new MasterSetTbl();
	  		MasterNursingStationTbl	fromstore			=	new MasterNursingStationTbl();
	  		MasterSterilizationTbl msster				=	new MasterSterilizationTbl();
			String setId								= 	"";
			String setCode								=	"";
			int deptId								= 	0;
			String typeSterilization					=	"";
			String quantity								=	"";
			String comments								=	"";
			String sentBy								=	"";
			String batchno								= "";
			Date date                                   = new Date();
			SimpleDateFormat sdf	                    =	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String currentDate                          = sdf.format(date);
			HttpSession session							=	request.getSession(false);
			UserProfilesTbl user						= (UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(currentDate!=null && currentDate!=""){
				cssdsend.setDateOfRequest(sdf.parse(currentDate));	
			}
			if(request.getParameter("setName")!=null && !request.getParameter("setName").equals("")){
				cssdsend.setSetName(request.getParameter("setName"));
			}
			if(request.getParameter("setId")!=null && !request.getParameter("setId").equals("")){
				setId=request.getParameter("setId");
				msset.setSetId(Long.parseLong( setId));
				cssdsend.setMasterSetTbl(msset);
			}
			if(request.getParameter("setCode")!=null && !request.getParameter("setCode").equals("")){
				setCode=request.getParameter("setCode");
				msset.setSetCode( setCode);
				cssdsend.setMasterSetTbl(msset);
			}
			if(request.getParameter("departmentName")!=null && !request.getParameter("departmentName").equals("")){
				deptId = Integer.parseInt(request.getParameter("departmentName"));
				fromstore.setNursingStationId(deptId);
				cssdsend.setMasterNursingStationTbl(fromstore);
			}
			if(request.getParameter("typeSterilization")!=null && !request.getParameter("typeSterilization").equals("")){
				typeSterilization = request.getParameter("typeSterilization");
				msster.setSterlId(Long.parseLong(typeSterilization));
				cssdsend.setMasterSterilizationTbl(msster);
			}
			if(request.getParameter("quantity")!=null && !request.getParameter("quantity").equals("")){
				quantity = request.getParameter("quantity");
				cssdsend.setRequestQty(Long.parseLong(quantity));
			}
			if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
				comments = request.getParameter("comments");    //sohaib
				String newcomm=comments.replaceAll("\\s+", " ");
				cssdsend.setComments(newcomm);
			}
			if(request.getParameter("batchno")!=null && !request.getParameter("batchno").equals("")){
				batchno = request.getParameter("batchno");
				cssdsend.setBatchNo(batchno);
			}
			if(request.getParameter("requestedBy")!=null && !request.getParameter("requestedBy").equals("")){
				sentBy = request.getParameter("requestedBy");
				cssdsend.setRequestBy(sentBy);
			}
			if(request.getParameter("check")!=null && !request.getParameter("check").equals("")){
				cssdsend.setCheckFlag("1");
			}else{
				cssdsend.setCheckFlag("0");
			}
							

			 cssdsend.setStatus("Pending");
			 cssdsend.setIsExpired((byte)0);
			 cssdsend.setGeneratedBy(genBy);
			 cssdsend.setGeneratedDate(new Date(System.currentTimeMillis()));
			 boolean update = util.save(cssdsend);
				Long requestId = cssdsend.getRequestId();
			 if(update){
				 request.setAttribute("status","Successfully send Set Details Saved");
			 }else{
				 request.setAttribute("status","Transaction Failed");
				}
				response.getWriter().print(String.valueOf(requestId));
				response.setContentType("text/html");
			    PrintWriter out = response.getWriter();
			    out.flush();
			    if(!response.isCommitted()){
			    	return mapping.findForward("success");
			    } else {
			    	return null;
			    }
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
				e.printStackTrace();
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			} 	
	
     }
    //Added by rajababu for issue update
	public ActionForward issueRequestCssd(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		    
		  	try{
		  		String batchNo                            = "";
		  		String batchWiseQty = "";
		  		CssdRequestDetailsTbl cssdsend				=	new CssdRequestDetailsTbl() ;
		  		if(request.getParameter("requestId")!=null && !request.getParameter("requestId").equals("")){
		  			cssdsend		= (CssdRequestDetailsTbl) util.getObject("CssdRequestDetailsTbl", "requestId", "", 0, Long.parseLong(request.getParameter("requestId")));
		  		}
		  		if(request.getParameter("issuedqty")!=null && !request.getParameter("issuedqty").equals("")){
		  			cssdsend.setIssuedQty(Long.parseLong(request.getParameter("issuedqty")));
		  		}
		  		if(request.getParameter("IssuedBy")!=null && !request.getParameter("IssuedBy").equals("")){
		  			cssdsend.setIssuedBy(request.getParameter("IssuedBy"));
		  		}
		  		if(request.getParameter("comments")!=null && !request.getParameter("comments").equals("")){
		  			String comments = request.getParameter("comments");    //sohaib
					String newcomm=comments.replaceAll("\\s+", " ");
		  			cssdsend.setIssueComments(newcomm);
		  		}
		  		
		  		if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
		  			batchNo = request.getParameter("batchNo");
		  			cssdsend.setBatchNo(batchNo);
		  		}
		  		cssdsend.setItemIssueDate(new Date(System.currentTimeMillis()));	                        
				cssdsend.setStatus("Issued");
		  		if(cssdsend!=null && cssdsend.getMasterSetTbl()!=null){
		  			util.update(cssdsend);
		  			if(!batchNo.equals("")){
		  				String lines[] = batchNo.split("\\r?\\n");
		  				for (int i = 0; i < lines.length; i++) {
		  					String spaces[] = lines[i].split("-");
		  					batchNo = spaces[0].toString();
		  					
		  					batchWiseQty = spaces[1].toString();
		  					
		  					CssdStoreTbl store = dao.getStoreByBatchNoAndQty(cssdsend.getMasterSetTbl().getSetId().toString(),batchNo,batchWiseQty);
		  					if(store!=null){
		  						store.setQuantity(store.getQuantity()-Long.parseLong(batchWiseQty));//reducing qty in Store
		  						util.update(store);
		  						request.setAttribute("status", "Issused successfully");
		  					}
						}
		  			}
		  		}
				response.setContentType("text/html");
			    PrintWriter out = response.getWriter();
			    out.flush();
			    if(!response.isCommitted()){
			    	return mapping.findForward("success");
			    } else {
			    	return mapping.findForward("display");
			    }
			}catch(Exception e){
				util.printStackTraceMessage(e);
				request.setAttribute("status","Failed To Update");
				log.error(e);
			}
			return mapping.findForward("success");
		} 	
	//end by rajababu
   }


