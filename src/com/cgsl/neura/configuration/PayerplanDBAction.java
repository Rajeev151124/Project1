package com.cgsl.neura.configuration;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterCustomerGroupTbl;
import com.cgsl.neura.bean.MasterCustomerTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterPayerPlanTbl;
import com.cgsl.neura.bean.MasterPricingTypeTbl;
import com.cgsl.neura.bean.MasterPurchaseUnitTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterVendorTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})
public class PayerplanDBAction  extends DispatchAction {
	PayerPlanDAO 	dao		= 	new PayerPlanDAO();
	Utility 		util	= 	Utility.getInstance();
		
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException{
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterPayerPlanTbl bean = (MasterPayerPlanTbl)form;
				MasterPricingTypeTbl pType =new MasterPricingTypeTbl();
				MasterPurchaseUnitTbl PchgUnit= new MasterPurchaseUnitTbl();
				MasterServiceEntityTbl service = new MasterServiceEntityTbl();
				MasterLocationTbl  loc= new MasterLocationTbl();
				MasterCustomerGroupTbl cusGp=new MasterCustomerGroupTbl();
				MasterVendorTbl ven=new MasterVendorTbl();
				MasterCustomerTbl customer=new MasterCustomerTbl();
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				if(request.getParameter("serviceEntityId")!=null && !request.getParameter("serviceEntityId").equals("")){
					service.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(service);
				}
				if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				}
				if(request.getParameter("pricingType").equalsIgnoreCase("1001") && request.getParameter("pricingType")!=null && !request.getParameter("pricingType").equals("")){
					pType.setPricingTypeId(Integer.parseInt(request.getParameter("pricingType")));
					bean.setMasterPricingTypeTbl(pType);

					if(request.getParameter("customerGroup")!=null && !request.getParameter("customerGroup").equals("")){
						cusGp.setCustomerGroupId(Integer.parseInt(request.getParameter("customerGroup")));
						bean.setMasterCustomerGroupTbl(cusGp);
						if(request.getParameter("customerGroup").equals("1001") || request.getParameter("customerGroup").equals("1002")){
							
						  }else{
							  if(request.getParameter("customer")!=null && !request.getParameter("customer").equals("")){
									customer.setCustomerId(request.getParameter("customer"));
									bean.setMasterCustomerTbl(customer);
								}
						  }
					}
					if(request.getParameter("payerPlan")!=null && !request.getParameter("payerPlan").equals("")){
						bean.setPayerPlan(request.getParameter("payerPlan"));
					}
					
					if(request.getParameter("fromDate1")!=null && !request.getParameter("fromDate1").equals("")){
						Date converteddate=util.convertStringToDateFormat(request.getParameter("fromDate1"));
						bean.setValidFrom(converteddate);
					}
					if(request.getParameter("toDate1")!=null && !request.getParameter("toDate1").equals("")){
						Date converteddate=util.convertStringToDateFormat(request.getParameter("toDate1"));
						bean.setValidTo(converteddate);
					}
					
					boolean flag	=	dao.checkRecordAvailabilityCTR(bean);
					
					if(flag==false){
							bean.setGeneratedBy(genBy);
							boolean saveflag=util.save(bean);
							if(saveflag){
								request.setAttribute("status"," Payer Plan Successfully saved");
							}else{
								request.setAttribute("FormBean",bean);
								request.setAttribute("status","Failed to create Payer Plan");
							}
					 }else{
							request.setAttribute("FormBean",bean);
							request.setAttribute("status","Payer Plan already exists with this record");
						}
				}else{
					if(request.getParameter("pricingType")!=null && !request.getParameter("pricingType").equals("")){
						pType.setPricingTypeId(Integer.parseInt(request.getParameter("pricingType")));
						bean.setMasterPricingTypeTbl(pType);
					}
					if(request.getParameter("purchaseUnit")!=null && !request.getParameter("purchaseUnit").equals("")){
						PchgUnit.setPurchaseUnitId(Integer.parseInt(request.getParameter("purchaseUnit")));
						bean.setMasterPurchaseUnitTbl(PchgUnit);
					}
					
					if(request.getParameter("vendor")!=null && !request.getParameter("vendor").equals("")){
						ven.setVendorId(request.getParameter("vendor"));
						bean.setMasterVendorTbl(ven);
					}
					if(request.getParameter("pricingProcedure")!=null && !request.getParameter("pricingProcedure").equals("")){
						bean.setPayerPlan(request.getParameter("pricingProcedure"));
					}
					
					boolean flag	=	dao.checkRecordAvailability(bean);
					if(flag==false){
							boolean saveflag=util.save(bean);
							if(saveflag){
								request.setAttribute("status"," Payer Plan Successfully saved");
							}else{
								request.setAttribute("FormBean",bean);
								request.setAttribute("status","Failed to create Payer Plan");
						 	 }
					 }else{
							request.setAttribute("FormBean",bean);
							request.setAttribute("status","Payer Plan already exists with this record");
						  }
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException{
		
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterPayerPlanTbl bean = (MasterPayerPlanTbl)form;
				MasterPricingTypeTbl pType =new MasterPricingTypeTbl();
				MasterPurchaseUnitTbl PchgUnit= new MasterPurchaseUnitTbl();
				MasterServiceEntityTbl service = new MasterServiceEntityTbl();
				MasterLocationTbl  loc= new MasterLocationTbl();
				MasterCustomerGroupTbl cusGp=new MasterCustomerGroupTbl();
				MasterVendorTbl ven=new MasterVendorTbl();
				MasterCustomerTbl customer=new MasterCustomerTbl();
				HttpSession session				=	request.getSession(false);
				UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				if(request.getParameter("payerPlanId")!=null && !request.getParameter("payerPlanId").equals("")){
					bean.setPayerPlanId(Integer.parseInt(request.getParameter("payerPlanId")));
				}
				if(request.getParameter("serviceEntityId")!=null && !request.getParameter("serviceEntityId").equals("")){
					service.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));
					bean.setMasterServiceEntityTbl(service);
				}
				if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
					loc.setLocationId(Integer.parseInt(request.getParameter("locationId")));
					bean.setMasterLocationTbl(loc);
				}
				if(request.getParameter("pricingType").equalsIgnoreCase("1001") && request.getParameter("pricingType")!=null && !request.getParameter("pricingType").equals("")){
					pType.setPricingTypeId(Integer.parseInt(request.getParameter("pricingType")));
					bean.setMasterPricingTypeTbl(pType);
	
					if(request.getParameter("customerGroup")!=null && !request.getParameter("customerGroup").equals("")){
						cusGp.setCustomerGroupId(Integer.parseInt(request.getParameter("customerGroup")));
						bean.setMasterCustomerGroupTbl(cusGp);
						if(request.getParameter("customerGroup").equals("1001") || request.getParameter("customerGroup").equals("1002")){
							
						  }else{
							  if(request.getParameter("customer")!=null && !request.getParameter("customer").equals("")){
									customer.setCustomerId(request.getParameter("customer"));
									bean.setMasterCustomerTbl(customer);
								}
						  }
					}
					if(request.getParameter("payerPlan")!=null && !request.getParameter("payerPlan").equals("")){
						bean.setPayerPlan(request.getParameter("payerPlan"));
					}
					
					if(request.getParameter("fromDate1")!=null && !request.getParameter("fromDate1").equals("")){
						Date converteddate=util.convertStringToDateFormat(request.getParameter("fromDate1"));
						bean.setValidFrom(converteddate);
					}
					if(request.getParameter("toDate1")!=null && !request.getParameter("toDate1").equals("")){
						Date converteddate=util.convertStringToDateFormat(request.getParameter("toDate1"));
						bean.setValidTo(converteddate);
					}
					
					boolean flag	=	dao.checkRecordAvailabilityCTR(bean);
					
					if(flag==false){
						bean.setGeneratedBy(genBy);
						boolean saveflag=util.update(bean);
						if(saveflag){
							request.setAttribute("status"," Payer Plan Successfully Updated");
						}else{
							request.setAttribute("FormBean",bean);
							request.setAttribute("status","Failed to Update Payer Plan");
						}
					}else{
						request.setAttribute("FormBean",bean);
						request.setAttribute("status","Payer Plan already exists with this record");
					}
				}else{
					if(request.getParameter("pricingType")!=null && !request.getParameter("pricingType").equals("")){
						pType.setPricingTypeId(Integer.parseInt(request.getParameter("pricingType")));
						bean.setMasterPricingTypeTbl(pType);
					}
					if(request.getParameter("purchaseUnit")!=null && !request.getParameter("purchaseUnit").equals("")){
						PchgUnit.setPurchaseUnitId(Integer.parseInt(request.getParameter("purchaseUnit")));
						bean.setMasterPurchaseUnitTbl(PchgUnit);
					}
					
					if(request.getParameter("vendor")!=null && !request.getParameter("vendor").equals("")){
						ven.setVendorId(request.getParameter("vendor"));
						bean.setMasterVendorTbl(ven);
					}
					if(request.getParameter("pricingProcedure")!=null && !request.getParameter("pricingProcedure").equals("")){
						bean.setPayerPlan(request.getParameter("pricingProcedure"));
					}
					
					boolean flag	=	dao.checkRecordAvailability(bean);
					if(flag==false){
							boolean saveflag=util.update(bean);
							if(saveflag){
								request.setAttribute("status"," Payer Plan Successfully Updated");
							}else{
								request.setAttribute("FormBean",bean);
								request.setAttribute("status","Failed To Update Payer Plan");
						 	 }
					 }else{
							request.setAttribute("FormBean",bean);
							request.setAttribute("status","Payer Plan already exists with this record");
						  }
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<MasterPayerPlanTbl> list	=	new ArrayList<MasterPayerPlanTbl>();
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
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			
			for(MasterPayerPlanTbl l : list) {
				JsonArray row 				= 	new JsonArray();
				row.add(new JsonPrimitive(l.getPayerPlanId()));
				
				if(l.getPayerPlan()!=null && !l.getPayerPlan().equals("")){
					row.add(new JsonPrimitive(l.getPayerPlan()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				
				if(l.getMasterCustomerTbl()!=null ) {
					row.add(new JsonPrimitive(l.getMasterCustomerTbl().getCustomerDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterCustomerGroupTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterCustomerGroupTbl().getCustomerGroupDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getValidFrom()!=null){
					String date=util.convertDateFormat(l.getValidFrom());
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getValidTo()!=null){
					row.add(new JsonPrimitive(util.convertDateFormat(l.getValidTo())));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterServiceEntityTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterServiceEntityTbl().getServiceEntityDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterLocationTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterLocationTbl().getLocationDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterPricingTypeTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterPricingTypeTbl().getPricingTypeDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		MasterPayerPlanTbl dvo				=	(MasterPayerPlanTbl)form;
		String plan_id							=	request.getParameter("payerPlanId");
		ArrayList arrayList =util.tableDetails("MasterPayerPlanTbl", "payerPlanId",plan_id );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			dvo				=	(MasterPayerPlanTbl)it.next();
		}
		request.setAttribute("FormBean", dvo);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	
}
