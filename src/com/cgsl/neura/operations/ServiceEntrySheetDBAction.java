package com.cgsl.neura.operations;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;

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

import com.cgsl.neura.bean.ChartOfAccountsTbl;
import com.cgsl.neura.bean.MasterAccountKeyTbl;
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterGlAccountTbl;
import com.cgsl.neura.bean.MasterGroupTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMmfiIntegrationTbl;
import com.cgsl.neura.bean.MasterMovementTypeTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterTransactionTypesTbl;
import com.cgsl.neura.bean.MasterValuationClassTbl;
import com.cgsl.neura.bean.MmfiTransactionPostingTbl;
import com.cgsl.neura.bean.PurchaseOrderTbl;
import com.cgsl.neura.bean.ServiceEntrySheetHeaderTbl;
import com.cgsl.neura.bean.ServiceEntrySheetItemTbl;
import com.cgsl.neura.bean.ServiceEntrySheetVO;
import com.cgsl.neura.bean.ServiceSearchVO;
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
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class ServiceEntrySheetDBAction extends  DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(ServiceEntrySheetDBAction.class);
	ServiceEntrySheetDAO servicedao=new ServiceEntrySheetDAO();
	Utility util  = Utility.getInstance();
	public ActionForward fetchService(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {	
		try{
			ServiceEntrySheetVO serviceVO =(ServiceEntrySheetVO)form;
			ArrayList servicefetchedlist=new ArrayList();
			String poid = "";
			if(request.getParameter("po_id")!=null && !request.getParameter("po_id").equals("")){
				poid = request.getParameter("po_id");
			}
			servicefetchedlist=servicedao.ServiceSearch(poid);
			servicedao.getListItems(request);
			HttpSession session2=request.getSession(false);
			request.setAttribute("ServiceSearchForm",serviceVO);
			session2.setAttribute("servicefetchedlist",servicefetchedlist);
			session2.removeAttribute("servicesheetfetchedlist");
			request.setAttribute("poId", poid);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	   
	public ActionForward fetchSheetService(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {	
		try{
			HttpSession session2=request.getSession(false);
			ArrayList servicefetchedlist=new ArrayList();
			String entryNo = "";
			if(request.getParameter("entrysheetno")!=null && !request.getParameter("entrysheetno").equals("")){
				entryNo = request.getParameter("entrysheetno");
			}
			servicefetchedlist=servicedao.serviceSheetSearch(entryNo,request);
			servicedao.getListItems(request);
			session2.setAttribute("servicesheetfetchedlist",servicefetchedlist);
			session2.removeAttribute("servicefetchedlist");
			request.setAttribute("entryNo", entryNo);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<ServiceEntrySheetItemTbl> list	=	new ArrayList<ServiceEntrySheetItemTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	servicedao.search(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		
		try {
			JsonObject jsonResponse 				= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			@SuppressWarnings("unused")
			DateFormat timeFormatter				=	new SimpleDateFormat("hh:mm:ss");
			for(ServiceEntrySheetItemTbl l : list) {
				JsonArray row 						= 	new JsonArray();
				row.add(new JsonPrimitive(l.getServiceEntrySheetHeaderTbl().getEntrySheetNo()));
				if(l.getPurchaseOrderTbl()!=null && l.getPurchaseOrderTbl().getPoId()!=null){
					row.add(new JsonPrimitive(l.getPurchaseOrderTbl().getPoId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getPoQuantity() !=null){
					row.add(new JsonPrimitive(l.getPoQuantity()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getServiceEntrySheetHeaderTbl()!=null){
					String date						=	util.convertDateFormat(l.getServiceEntrySheetHeaderTbl().getGeneratedDate());
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 						= 	response.getWriter();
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
	
	public ActionForward saveService(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		HttpSession session2=request.getSession(false);
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PurchaseOrderTbl porder = new PurchaseOrderTbl();
				ServiceEntrySheetHeaderTbl header = new ServiceEntrySheetHeaderTbl();
				if(request.getParameter("po_id")!=null && !request.getParameter("po_id").equals("")){
					porder.setPoId(request.getParameter("po_id"));
					header.setPurchaseOrderTbl(porder);
				}
				header.setApproval((byte) 0);
				HttpSession session			=	request.getSession(false);
				int year = Calendar.getInstance().get(Calendar.YEAR);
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
				Date date=new Date();
				Calendar cal = Calendar.getInstance();
				cal.getTime();
				header.setGeneratedBy(genBy);
				header.setGeneratedDate(date);
				header.setGeneratedTime(cal.getTime());
				String postDate="";
				MasterMmfiIntegrationTbl mmfi = util.getTransactionDetailsMMFI(user,"SRES",0);
				if(mmfi!=null){
					ArrayList fiscalList=util.getOpenClosePeriodStatus(user,mmfi.getMasterGlAccountTblByCreditGlAccountId().getMasterAccountTypeTbl().getAccountTypeId(),postDate);
					if(fiscalList!=null && fiscalList.size()>0){
						int period=0;
						int pyear=0;
						Iterator itf=fiscalList.iterator();
						while(itf.hasNext()){
							Object[] obj	=	(Object[])itf.next();
							period			=	Integer.parseInt(obj[0].toString());
							pyear			=	Integer.parseInt(obj[1].toString());
						}
						String id = util.getCurrentRunningNumber(1066,year,user.getMasterServiceEntityTbl().getServiceEntityId());
						if(id!=null && id!="") {
							header.setEntrySheetNo(id);
							boolean headerflag = util.save(header);
							if(headerflag){
								util.updateCurrentRunningNumber(1066,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
								request.setAttribute("status", " Service Entry Sheet Saved Successfully With Id :"+id);
								ArrayList al11=new ArrayList();
								if(session2.getAttribute("servicefetchedlist")!=null) {
									al11=(ArrayList)session2.getAttribute("servicefetchedlist");         
									if(al11.size()>0 && al11!=null){
										int ss=1;
										Iterator it = al11.iterator();
										while(it.hasNext()){
											ServiceSearchVO viVO1=(ServiceSearchVO)it.next(); 
											ServiceEntrySheetItemTbl item  		 = new ServiceEntrySheetItemTbl();
											MasterGlAccountTbl act 		=   new MasterGlAccountTbl();
											PurchaseOrderTbl order 		=	new PurchaseOrderTbl();
											MasterCostCenterTbl cost 	= 	new MasterCostCenterTbl();
											ServiceEntrySheetHeaderTbl sesHeader	= new ServiceEntrySheetHeaderTbl();
											sesHeader.setEntrySheetNo(header.getEntrySheetNo());
											item.setServiceEntrySheetHeaderTbl(sesHeader);
											item.setLineItemNo(viVO1.getLineItemNo());
											order.setPoId(viVO1.getPo_id());
											item.setPurchaseOrderTbl(order);
											act.setGlAccountId(null);
											if(request.getParameter("costcenterId"+ss)!=null && !request.getParameter("costcenterId"+ss).equals("")){
												cost.setCostCenterId(Integer.parseInt(request.getParameter("costcenterId"+ss)));
												item.setMasterCostCenterTbl(cost);
											}
											if(request.getParameter("quantity"+ss)!=null && !request.getParameter("quantity"+ss).equals("")){
												item.setPoQuantity(Integer.parseInt(request.getParameter("quantity"+ss)));
											}//item values complete
											util.save(item);
											Session session1 = HibernateUtil.getSessionFactory().getCurrentSession();
											session1.beginTransaction();
											String qry	=	"select m.masterValuationClassTbl.valuationClassId from MasterMaterialServiceHeaderTbl m where m.materialServiceId="+viVO1.getMaterialid();
											Integer valuationId =(Integer)session1.createQuery(qry).uniqueResult();
											if(valuationId!=null && !valuationId.equals("")){
												MmfiTransactionPostingTbl mmfiPosting = new MmfiTransactionPostingTbl();
												MasterCostCenterTbl		  mcc  = 	new MasterCostCenterTbl();
												MasterTransactionTypesTbl mtt  =	new MasterTransactionTypesTbl();
												MasterAccountKeyTbl		  mak  =	new MasterAccountKeyTbl();
												MasterMovementTypeTbl	  mmt  =	new MasterMovementTypeTbl();
												ChartOfAccountsTbl		  coa  =	new ChartOfAccountsTbl();      //no
												MasterServiceEntityTbl	  mse  =	new MasterServiceEntityTbl();
												MasterValuationClassTbl	  mvc  =	new MasterValuationClassTbl();
												MasterLocationTbl		  ml   =	new MasterLocationTbl();
												MasterGroupTbl			  mg   =	new MasterGroupTbl();
												MasterGlAccountTbl	byDebitGlAccountId =	new MasterGlAccountTbl();
												MasterGlAccountTbl	byCreditGlAccountId =	new MasterGlAccountTbl();
												if(request.getParameter("costcenterId"+ss)!=null && !request.getParameter("costcenterId"+ss).equals("")){
													mcc.setCostCenterId(Integer.parseInt(request.getParameter("costcenterId"+ss)));
													mmfiPosting.setMasterCostCenterTbl(cost);
												}
												mtt.setTransactionTypeId(mmfi.getMasterTransactionTypesTbl().getTransactionTypeId());
												mmfiPosting.setMasterTransactionTypesTbl(mtt);
												mak.setAccountKeyId(mmfi.getMasterAccountKeyTbl().getAccountKeyId());
												mmfiPosting.setMasterAccountKeyTbl(mak);
												mmt.setMovementTypeId(mmfi.getMasterMovementTypeTbl().getMovementTypeId());
												mmfiPosting.setMasterMovementTypeTbl(mmt);
												mse.setServiceEntityId(mmfi.getMasterServiceEntityTbl().getServiceEntityId());
												mmfiPosting.setMasterServiceEntityTbl(mmfi.getMasterServiceEntityTbl());
												mvc.setValuationClassId(valuationId.intValue());
												mmfiPosting.setMasterValuationClassTbl(mvc);
												ml.setLocationId(mmfi.getMasterLocationTbl().getLocationId());
												mmfiPosting.setMasterLocationTbl(ml);
												mg.setGroupId(mmfi.getMasterGroupTbl().getGroupId());
												mmfiPosting.setMasterGroupTbl(mg);
												mmfiPosting.setFiscalYear(pyear);
												byCreditGlAccountId.setGlAccountId(mmfi.getMasterGlAccountTblByCreditGlAccountId().getGlAccountId());
												mmfiPosting.setMasterGlAccountTblByCreditGlAccountId(byCreditGlAccountId);
												byDebitGlAccountId.setGlAccountId(mmfi.getMasterGlAccountTblByDebitGlAccountId().getGlAccountId());
												mmfiPosting.setMasterGlAccountTblByDebitGlAccountId(byDebitGlAccountId);
												mmfiPosting.setDocumentId(id);
												mmfiPosting.setDebitPostingKey("debit");
												mmfiPosting.setCreditPostingKey("credit");
												Hashtable ht	= 	util.getGeneralLedgerDesc(mmfiPosting.getMasterServiceEntityTbl().getServiceEntityId());
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												Integer cid		=	0; 
												for(int i=0;i<listOfIds.size();i++) {
													cid 			= 	Integer.parseInt(listOfIds.get(i).toString());
												}
												coa.setChartOfAccountsId(cid);
												mmfiPosting.setChartOfAccountsTbl(coa);
												mmfiPosting.setDebitAmount(viVO1.getQuantity()*viVO1.getGrossprice());
												mmfiPosting.setCreditAmount(viVO1.getQuantity()*viVO1.getGrossprice());
												mmfiPosting.setGeneratedBy(genBy);
												mmfiPosting.setGeneratedDate(date);
												mmfiPosting.setDocumentDate(date);
												mmfiPosting.setPostingDate(date);
												mmfiPosting.setPeriod(period);
												if(mmfi.getMasterGroupTbl()!=null){
													if(mmfi.getMasterGroupTbl().getMasterCurrencyTbl()!=null){
														mmfiPosting.setMasterCurrencyTbl(mmfi.getMasterGroupTbl().getMasterCurrencyTbl());
													}
												}
												util.save(mmfiPosting);
												ss++;			
											}
										}
									}
								} 
							}else{
								request.setAttribute("status", " Service Entry Sheet Failed To Create");
							}
						}else{
							request.setAttribute("status", "Failed to generate Id for Service Entry");
						}	
					}else{
						request.setAttribute("status","Posting Period closed");
					}
				}else{
					request.setAttribute("status", "MMFI Integration  is not Created");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		session2.removeAttribute("servicefetchedlist"); 
		return mapping.findForward("success");
	}
	
	public ActionForward updateService(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		HttpSession session2=request.getSession(false);
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				PurchaseOrderTbl porder = new PurchaseOrderTbl();
				ServiceEntrySheetHeaderTbl header = new ServiceEntrySheetHeaderTbl();
				if(request.getParameter("po_id")!=null && !request.getParameter("po_id").equals("")){
					porder.setPoId(request.getParameter("po_id"));
					header.setPurchaseOrderTbl(porder);
				}	
				if(request.getParameter("entrysheetno")!=null && !request.getParameter("entrysheetno").equals("")){
					header.setEntrySheetNo(request.getParameter("entrysheetno")); 
				}	
				header.setApproval((byte) 0);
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
				Date date=new Date();
				Calendar cal = Calendar.getInstance();
				cal.getTime();
				header.setGeneratedBy(genBy);
				header.setGeneratedDate(date);
				header.setGeneratedTime(cal.getTime());
				boolean headerflag = util.update(header);
				if(headerflag){
					request.setAttribute("status", " Service Entry Sheet Updated Successfully With ID :"+header.getEntrySheetNo());
					ArrayList al11=new ArrayList();
					if(session2.getAttribute("servicesheetfetchedlist")!=null) {
						al11=(ArrayList)session2.getAttribute("servicesheetfetchedlist");         
						if(al11.size()>0 && al11!=null){
							int ss=1;
							Iterator it = al11.iterator();
							while(it.hasNext()){
								ServiceEntrySheetVO viVO1=(ServiceEntrySheetVO)it.next(); 
								ServiceEntrySheetItemTbl item  		 = new ServiceEntrySheetItemTbl();
								MasterGlAccountTbl act 		=   new MasterGlAccountTbl();
								PurchaseOrderTbl order 		=	new PurchaseOrderTbl();
								MasterCostCenterTbl cost 	= 	new MasterCostCenterTbl();
								ServiceEntrySheetHeaderTbl sesHeader	= new ServiceEntrySheetHeaderTbl();
								sesHeader.setEntrySheetNo(header.getEntrySheetNo());
								item.setServiceEntrySheetHeaderTbl(sesHeader);
								item.setLineItemNo(viVO1.getLineItemNo());
								order.setPoId(viVO1.getPo_id());
								item.setPurchaseOrderTbl(order);
								act.setGlAccountId(null);
								if(request.getParameter("costcenterId"+ss)!=null && !request.getParameter("costcenterId"+ss).equals("")){
									cost.setCostCenterId(Integer.parseInt(request.getParameter("costcenterId"+ss)));
									item.setMasterCostCenterTbl(cost);
								}
								if(request.getParameter("quantity"+ss)!=null && !request.getParameter("quantity"+ss).equals("")){
									item.setPoQuantity(Integer.parseInt(request.getParameter("quantity"+ss)));
								}//item values complete
								util.update(item);
								ss++;	
							}
						}
					}   
				}else{
					request.setAttribute("status", " Service Entry Sheet Failed To Update");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		session2.removeAttribute("servicesheetfetchedlist"); 
		return mapping.findForward("success");
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		HttpSession session=request.getSession(false);
		request.setAttribute("ServiceSearchForm",null);
		session.setAttribute("servicefetchedlist",null);
		session.setAttribute("servicesheetfetchedlist",null);
		request.setAttribute("entryNo", "");
		return mapping.findForward("success");
	 }
}
