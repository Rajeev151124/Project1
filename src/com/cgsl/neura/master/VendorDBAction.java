package com.cgsl.neura.master;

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
import org.hibernate.metadata.ClassMetadata;

import com.cgsl.neura.bean.AuditHeaderConfigTbl;
import com.cgsl.neura.bean.MasterBankTbl;
import com.cgsl.neura.bean.MasterBuyingGroupTbl;
import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterCurrencyTbl;
import com.cgsl.neura.bean.MasterGlAccountTbl;
import com.cgsl.neura.bean.MasterPaymentTermsHeaderTbl;
import com.cgsl.neura.bean.MasterPurchaseUnitTbl;
import com.cgsl.neura.bean.MasterReferenceTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterStateTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterVendorAccountGroupTbl;
import com.cgsl.neura.bean.MasterVendorTbl;
import com.cgsl.neura.bean.MasterVendorTypeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
@SuppressWarnings({"unchecked","rawtypes"})
public class VendorDBAction extends DispatchAction{
	VendorMasterDAO dao	=	new VendorMasterDAO();
	Utility util	=	Utility.getInstance();
	
	public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try {  
			TokenProcessor tp		    =	TokenProcessor.getInstance();
			long serverTime 		    =	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 	=	new java.util.Date(serverTime);
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		
			if(tp.isTokenValid(request,true)) {
				MasterVendorTbl bean 			=   (MasterVendorTbl)form;
				MasterStateTbl state			=	new MasterStateTbl();
				MasterCountryTbl contact		=	new MasterCountryTbl();
				MasterCountryTbl payment		=	new MasterCountryTbl();
				MasterServiceEntityTbl service	=	new MasterServiceEntityTbl();
				MasterPurchaseUnitTbl purchase	=	new MasterPurchaseUnitTbl();
				MasterVendorAccountGroupTbl group= new MasterVendorAccountGroupTbl();
				MasterReferenceTbl ref			=	new MasterReferenceTbl();
				MasterBankTbl bank				= 	new MasterBankTbl();
				MasterGlAccountTbl recon 		=	new MasterGlAccountTbl();
				MasterCurrencyTbl currency		= 	new MasterCurrencyTbl();
				MasterPaymentTermsHeaderTbl payHeader	=	new MasterPaymentTermsHeaderTbl();
				MasterBuyingGroupTbl buy		=	new MasterBuyingGroupTbl();
				MasterVendorTypeTbl   vendor = null;
				MasterStoreTbl store			=	null;
				//added by varshini
				String genBy				    =	user.getUserName()+"-";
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
				if(request.getParameter("serviceEntityID")!=null && !request.getParameter("serviceEntityID").equals("")){
					service.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityID")));
				} 
				bean.setMasterServiceEntityTbl(service);
				if(request.getParameter("purchaseUnit")!=null && !request.getParameter("purchaseUnit").equals("")){
					purchase.setPurchaseUnitId(Integer.parseInt(request.getParameter("purchaseUnit")));
				} 
				bean.setMasterPurchaseUnitTbl(purchase);
				if(request.getParameter("accountgroupID")!=null && !request.getParameter("accountgroupID").equals("")){
					group.setVagId(Integer.parseInt(request.getParameter("accountgroupID")));
				}
				bean.setMasterVendorAccountGroupTbl(group);
				if(request.getParameter("reference")!=null && !request.getParameter("reference").equals("")){
					ref.setReferenceId(request.getParameter("reference"));
				} 
				bean.setMasterReferenceTbl(ref);
				if(request.getParameter("correspondenceCountry")!=null && !request.getParameter("correspondenceCountry").equals("")){
					contact.setCountryId(Integer.parseInt(request.getParameter("correspondenceCountry")));
				}
				bean.setMasterCountryTblByCountryId(contact);
				if(request.getParameter("correspondenceState")!=null && !request.getParameter("correspondenceState").equals("")){
					state.setStateId(Integer.parseInt(request.getParameter("correspondenceState")));
				}
				bean.setMasterStateTbl(state);
				if(request.getParameter("countrynew")!=null && !request.getParameter("countrynew").equals("")){
					payment.setCountryId(Integer.parseInt(request.getParameter("countrynew")));
					bean.setMasterCountryTblByBankCountryId(payment);
				} if(request.getParameter("bank")!=null && !request.getParameter("bank").equals("")){
					bank.setBankId(Integer.parseInt(request.getParameter("bank")));
				} 
				bean.setMasterBankTbl(bank);
				if(request.getParameter("recacc")!=null && !request.getParameter("recacc").equals("")){
					recon.setGlAccountId(Long.parseLong(request.getParameter("recacc")));
				} 
				bean.setMasterGlAccountTbl(recon);
				if(request.getParameter("curr")!=null && !request.getParameter("curr").equals("")){
					currency.setCurrencyId(Integer.parseInt(request.getParameter("curr")));
				}
				bean.setMasterCurrencyTbl(currency);
				if(request.getParameter("top")!=null && !request.getParameter("top").equals("")){
					payHeader.setPaymentTermsId(Integer.parseInt(request.getParameter("top")));
				} 
				bean.setMasterPaymentTermsHeaderTbl(payHeader);
				if(request.getParameter("buy")!=null && !request.getParameter("buy").equals("")){
					buy.setBuyingGroupId(Integer.parseInt(request.getParameter("buy")));
				}
				bean.setMasterBuyingGroupTbl(buy);
				if(request.getParameter("storeId")!=null && !request.getParameter("storeId").equals("")){
					store	=	new MasterStoreTbl();
					store.setStoreId(Integer.parseInt(request.getParameter("storeId")));
				}
				if(request.getParameter("panno")!=null && !request.getParameter("panno").equals("")){
					bean.setPanNo(request.getParameter("panno"));
				}
				if(request.getParameter("tinno")!=null && !request.getParameter("tinno").equals("")){
					bean.setTinNo(request.getParameter("tinno"));
				}
				if(request.getParameter("vendorType")!=null && !request.getParameter("vendorType").equals("")){
                    vendor = new MasterVendorTypeTbl();
                    vendor.setVendorTypeId(Integer.parseInt((request.getParameter("vendorType"))));
                    bean.setMasterVendorTypeTbl(vendor);
                }
				if(request.getParameter("vendorStatus")!=null && !request.getParameter("vendorStatus").equals("")){
					bean.setVendorStatus(request.getParameter("vendorStatus"));
				}
				bean.setMasterStoreTbl(store);
				bean.setGeneratedBy(genBy);
				bean.setGeneratedDateTime(resultdate);
				boolean flag	=	dao.checkVendorAvailability(bean);
				if(flag==false){
					bean.setVendorDesc(bean.getVendorDesc().toUpperCase());
					String id = util.getVendorAGCurrentRunningNumber(bean.getMasterVendorAccountGroupTbl().getVagId());
					if(id!=null && id!=""){
						bean.setVendorId(id);
						boolean saveflag=util.save(bean);
						if(saveflag){
							util.updateVendorAGCurrentRunningNumber(bean.getMasterVendorAccountGroupTbl().getVagId(),id);
							request.setAttribute("status","Vendor Master Successfully Saved with id : "+id);
						}else{
							request.setAttribute("vendorBean",bean);
							request.setAttribute("status","Failed to Create Vendor Master");
						}
					}
				}else{
					request.setAttribute("vendorBean",bean);
					request.setAttribute("status","Vendor Master already exists with this record");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}	
	
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				MasterVendorTbl bean 			=   (MasterVendorTbl)form;
				MasterStateTbl state			=	new MasterStateTbl();
				MasterCountryTbl contact		=	new MasterCountryTbl();
				MasterCountryTbl payment		=	new MasterCountryTbl();
				MasterServiceEntityTbl service	=	new MasterServiceEntityTbl();
				MasterPurchaseUnitTbl purchase	=	new MasterPurchaseUnitTbl();
				MasterVendorAccountGroupTbl group= new MasterVendorAccountGroupTbl();
				MasterReferenceTbl ref			=	new MasterReferenceTbl();
				MasterBankTbl bank				= 	new MasterBankTbl();
				MasterGlAccountTbl recon 		=	new MasterGlAccountTbl();
				MasterCurrencyTbl currency		= 	new MasterCurrencyTbl();
				MasterPaymentTermsHeaderTbl payHeader	=	new MasterPaymentTermsHeaderTbl();
				MasterBuyingGroupTbl buy		=	new MasterBuyingGroupTbl();
				MasterVendorTypeTbl   vendor = null;
				MasterStoreTbl	store			=	null;
				String venId					=	""; 
				ArrayList oldList				=	new ArrayList();
				HttpSession	session				=	request.getSession(false);
				UserProfilesTbl user1	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user1.getUserName();
				if(user1.getEmpDetailsTbl()!=null ){
					genBy =	genBy+"-"+util.getDoctorFullName(user1.getEmpDetailsTbl());
				}
				if(genBy != null && genBy != "") {
					bean.setUpdatedBy(genBy);
				}
				java.util.Date resultdate1 			=	new java.util.Date(System.currentTimeMillis());
				bean.setUpdatedTime(resultdate1);
				ArrayList newList				=	new ArrayList();
				String documentId				=	bean.getVendorId();	
				if(request.getParameter("vendorId")!=null && request.getParameter("vendorId")!=""){
					venId=request.getParameter("vendorId");
					bean.setVendorId(venId);
				} if(request.getParameter("serviceEntityID")!=null && !request.getParameter("serviceEntityID").equals("")){
					service.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityID")));
					bean.setMasterServiceEntityTbl(service);
				} if(request.getParameter("purchaseUnit")!=null && !request.getParameter("purchaseUnit").equals("")){
					purchase.setPurchaseUnitId(Integer.parseInt(request.getParameter("purchaseUnit")));
					bean.setMasterPurchaseUnitTbl(purchase);
				} if(request.getParameter("accountgroupID")!=null && !request.getParameter("accountgroupID").equals("")){
					group.setVagId(Integer.parseInt(request.getParameter("accountgroupID")));
					bean.setMasterVendorAccountGroupTbl(group);
				} if(request.getParameter("reference")!=null && !request.getParameter("reference").equals("")){
					ref.setReferenceId(request.getParameter("reference"));
					bean.setMasterReferenceTbl(ref);
				} if(request.getParameter("correspondenceCountry")!=null && !request.getParameter("correspondenceCountry").equals("")){
					contact.setCountryId(Integer.parseInt(request.getParameter("correspondenceCountry")));
					bean.setMasterCountryTblByCountryId(contact);
				} if(request.getParameter("correspondenceState")!=null && !request.getParameter("correspondenceState").equals("")){
					state.setStateId(Integer.parseInt(request.getParameter("correspondenceState")));
					bean.setMasterStateTbl(state);
				} if(request.getParameter("countrynew")!=null && !request.getParameter("countrynew").equals("")){
					payment.setCountryId(Integer.parseInt(request.getParameter("countrynew")));
					bean.setMasterCountryTblByBankCountryId(payment);
				} if(request.getParameter("bank")!=null && !request.getParameter("bank").equals("")){
					bank.setBankId(Integer.parseInt(request.getParameter("bank")));
					bean.setMasterBankTbl(bank);
				} if(request.getParameter("recacc")!=null && !request.getParameter("recacc").equals("")){
					recon.setGlAccountId(Long.parseLong(request.getParameter("recacc")));
					bean.setMasterGlAccountTbl(recon);
				} if(request.getParameter("curr")!=null && !request.getParameter("curr").equals("")){
					currency.setCurrencyId(Integer.parseInt(request.getParameter("curr")));
					bean.setMasterCurrencyTbl(currency);
				} if(request.getParameter("top")!=null && !request.getParameter("top").equals("")){
					payHeader.setPaymentTermsId(Integer.parseInt(request.getParameter("top")));
					bean.setMasterPaymentTermsHeaderTbl(payHeader);
				} if(request.getParameter("buy")!=null && !request.getParameter("buy").equals("")){
					buy.setBuyingGroupId(Integer.parseInt(request.getParameter("buy")));
					bean.setMasterBuyingGroupTbl(buy);
				}
				if(request.getParameter("storeId")!=null && !request.getParameter("storeId").equals("")){
					store	=	new MasterStoreTbl();
					store.setStoreId(Integer.parseInt(request.getParameter("storeId")));
					bean.setMasterStoreTbl(store);
				}
				if(request.getParameter("panno")!=null && !request.getParameter("panno").equals("")){
					bean.setPanNo(request.getParameter("panno"));
				}
				if(request.getParameter("tinno")!=null && !request.getParameter("tinno").equals("")){
					bean.setTinNo(request.getParameter("tinno"));
				}
				if(request.getParameter("vendorType")!=null && !request.getParameter("vendorType").equals("")){
                    vendor = new MasterVendorTypeTbl();
                    vendor.setVendorTypeId(Integer.parseInt((request.getParameter("vendorType"))));
                    bean.setMasterVendorTypeTbl(vendor);
                }
				boolean flag=dao.checkVendorAvailability(bean);
				if(!flag) {
					bean.setVendorDesc(bean.getVendorDesc().toUpperCase());
				    Object[] obj					=	dao.getVendorDetailsAudit(documentId);
				    ClassMetadata hibernateMetadata	= 	HibernateUtil.getSessionFactory().getClassMetadata(MasterVendorTbl.class);
				    oldList 						= 	util.getValuesByTableName("MasterVendorTbl",obj,hibernateMetadata);		
				    boolean isUpdate       			= 	util.update(bean);
				    if(isUpdate) {
				    	Object[] obj1				=	dao.getVendorDetailsAudit(documentId);
				    	newList 					= 	util.getValuesByTableName("MasterVendorTbl",obj1,hibernateMetadata);
				    	ArrayList updateList		=	new ArrayList();			
						int length					=	0;
						if(oldList.size() >= newList.size()) {
							length					=	oldList.size();
						} if(oldList.size() < newList.size()) {
							length					=	newList.size();
						}
						AuditHeaderConfigTbl audit 	=	new AuditHeaderConfigTbl();
						for(int j=0;j<length;j++) {
							ArrayList oldtableList	=	(ArrayList)oldList.get(j);
							ArrayList newtableList	=	(ArrayList)newList.get(j);
							for(int k=0;k<newtableList.size();k++) {					
							    audit.setDocumentId(documentId);
								UserProfilesTbl user=	null;
								if(session.getAttribute("LoginUser") != null) {
									user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
								}
								audit.setUserProfilesTbl(user);
								long serverTime 	= 	System.currentTimeMillis(); // Get current server time.
								Date resultDate 	= 	new Date(serverTime);
								audit.setGeneratedDate(resultDate);	
								if(oldtableList.get(4).equals(newtableList.get(4))) {						
									if(!oldtableList.get(k).equals(newtableList.get(k))) {							
										String spliting[]	=	String.valueOf(newtableList.get(k)).split("#");
										String detailDesc	=	(oldtableList.get(k)).toString()+"#"+spliting[2]+"#"+documentId+"#Update";	 
										updateList.add(detailDesc);
									}
								} else {						
									String detailDesc		=	(oldtableList.get(k)).toString()+"#delete#";	 
									updateList.add(detailDesc);
								}
							}
						}
						if(updateList.size() > 0) {
							util.updateAudit(audit,updateList,request,"master_vendor_tbl");
						}
						request.setAttribute("status","Vendor Updated succesfully with Code : "+bean.getVendorId());	
					}
				} else {
			    	request.setAttribute("status","Vendor Description Already Exist");
			    	request.setAttribute("vendorBean",bean);
					request.setAttribute("buttonText","update");
					return mapping.findForward("failure");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchVM(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			
			for(Object[] l : list) {
				JsonArray row 				= 	new JsonArray();
				if(l.length>0 && l[0]!=null && !l[0].toString().equals("")){
					row.add(new JsonPrimitive(l[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.length>1 && l[1]!=null && !l[1].toString().equals("")){
					row.add(new JsonPrimitive(l[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.length>2 && l[2]!=null && !l[2].toString().equals("")){
					row.add(new JsonPrimitive(l[2].toString().toUpperCase()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.length>3 && l[3]!=null && !l[3].toString().equals("")){
					if(l[3].toString().equalsIgnoreCase("L")) {
						row.add(new JsonPrimitive("Laboratory"));
					} else if(l[3].toString().equalsIgnoreCase("R")) {
						row.add(new JsonPrimitive("Radiology"));
					} else if(l[3].toString().equalsIgnoreCase("O")) {
						row.add(new JsonPrimitive("Others"));
					}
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
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		MasterVendorTbl dvo				=	(MasterVendorTbl)form;
		String vendor_id							=	request.getParameter("vendorId");
		ArrayList arrayList =util.tableDetails("MasterVendorTbl", "vendorId",vendor_id );
		Iterator it				=	arrayList.iterator();
		while(it.hasNext()) {
			dvo				=	(MasterVendorTbl)it.next();
		}
		request.setAttribute("vendorBean", dvo);
		request.setAttribute("buttonText",new String("update"));						
		return mapping.findForward("display");
	}
	
}
