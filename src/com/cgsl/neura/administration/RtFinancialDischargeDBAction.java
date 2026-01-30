package com.cgsl.neura.administration;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;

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
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AuthorizeHeaderTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.FinancialDischargeOutputVO;
import com.cgsl.neura.bean.FinancialDischargeTbl;
import com.cgsl.neura.bean.FinancialDischargeWorkListVO;
import com.cgsl.neura.bean.MedicalDischargeDetailsTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.bean.RtdPackageHdrPatientTbl;
import com.cgsl.neura.bean.TurnArndPayrBillSubmitTbl;
import com.cgsl.neura.bean.TurnAroundDischargeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.finance.PaymentDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.TimeDiff;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
// Ramakrishna
@SuppressWarnings({"rawtypes","unchecked"})
public class RtFinancialDischargeDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(RtFinancialDischargeDBAction.class);
	RtFinancialDischargeDAO dao = new RtFinancialDischargeDAO();
	PaymentDAO			payDao	=	new PaymentDAO();
	Utility util = Utility.getInstance();
	// To fetch services details
	public ActionForward fetchServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			FinancialDischargeOutputVO vo = (FinancialDischargeOutputVO)form;
			String patientId	=	"";
			String medPatientId =	"";
			String episodeId	=	"";
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("") && request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
				patientId = dao.getFinancialDischargedPatientId(request.getParameter("patientID"),request.getParameter("episodeID"));
			}if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
				episodeId		=	request.getParameter("episodeID");
			}
			if(patientId!=null && !patientId.equals("")){
				request.setAttribute("status","Financial Discharge Already Done");
			}else{
				if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
					medPatientId = request.getParameter("patientID");
				}
				
					ArrayList servicesList =	null;
					
					RtdPackageHdrPatientTbl rtdPack=(RtdPackageHdrPatientTbl)util.getObjectWithTwoConditions("RtdPackageHdrPatientTbl", "episodeDetailsTbl.episodeId", episodeId, "cancelPackageFlag","0");
					
					//getTotalRtdPackageService
					ArrayList<EpisodeServiceRenderedTbl> rtdPackServiceList=new ArrayList<EpisodeServiceRenderedTbl>();
					if(rtdPack!=null){
						rtdPackServiceList	=	util.getTotalRtdPackageService(rtdPack);
						request.setAttribute("rtdPack", rtdPack);
					}
					servicesList = dao.search(vo,rtdPackServiceList);
					request.setAttribute("servicesList",servicesList);
					ArrayList list = new ArrayList();
					ArrayList serList = new ArrayList();
					serList		=	dao.selectFromDbForEpisodeRender(medPatientId,episodeId,rtdPackServiceList);
					list 		= 	dao.materialGroupAmount(medPatientId, episodeId,rtdPackServiceList);
					if(list != null && list.size()> 0) {
						request.setAttribute("totalAmount", list);
					}
					if(serList!=null && serList.size()>0){
						request.setAttribute("serList", serList);
					}
			}
			request.setAttribute("servicesListBean",vo);
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}

	// To save RT financial discharge details
	public ActionForward confirmDischarge(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		ArrayList<EpisodeServiceRenderedTbl> rtdPackServiceList=new ArrayList<EpisodeServiceRenderedTbl>();
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				FinancialDischargeOutputVO vo = (FinancialDischargeOutputVO)form;
				FinancialDischargeTbl bean = new FinancialDischargeTbl();
				PatientDetailsTbl pat	=	new PatientDetailsTbl();
				EpisodeDetailsTbl episode 	=	new EpisodeDetailsTbl();
				PatientPaymentHeaderTbl payBean =  	null;
				String patientId			=	"";
				String episodeId			=	"";
				int paymentfull 				= 	0;
				String payerType				= 	"";
				String invoice					= 	"";
				if(vo.getPatientID()!=null && !vo.getPatientID().equals("")){
					pat.setPatientId(vo.getPatientID());
					bean.setPatientDetailsTbl(pat);
					patientId	=	vo.getPatientID();
				}
				if(vo.getEpisodeID()!=null && !vo.getEpisodeID().equals("")){
					episode.setEpisodeId(vo.getEpisodeID());
					bean.setEpisodeDetailsTbl(episode);
					episodeId	=	vo.getEpisodeID();
				}
				bean.setIsFinancialDischarge(true);
				
				HttpSession session			=	request.getSession(false);
			 	int year = Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
			 	bean.setGeneratedBy(genBy);
			 	bean.setGeneratedDate(date);
			 	bean.setGeneratedTime(cal.getTime());
			 	//sudhakar
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultDate 			=	new java.util.Date(serverTime);
				
				//need to change w.r.t RT packages
				RtdPackageHdrPatientTbl rtdPack	=	(RtdPackageHdrPatientTbl)util.getObjectWithTwoConditions("RtdPackageHdrPatientTbl", "episodeDetailsTbl.episodeId", episodeId, "cancelPackageFlag","0");
				EpisodePayerPlanTbl payer		=	util.getActivePayerPlanForPatient(patientId, episodeId);
				
				ArrayList<PatientPaymentApportionmentTbl> paylist		=	dao.getTPAWiseAmount(vo);
				Double dueAmt = 0.00;
				if(request.getParameter("totalDueAmt")!=null && !request.getParameter("totalDueAmt").equals("")){
					dueAmt	=	Double.parseDouble(request.getParameter("totalDueAmt"));
				}
				boolean flag	=	false;
				String id		=	"";
				synchronized (this) {
					String patId= dao.getFinancialDischargedPatientId(request.getParameter("patientID"),request.getParameter("episodeID"));
					if(patId==null || patId.equals("")){
						id = util.getCurrentRunningNumber(2445,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					 	if(id!=null && id!="") {
					 		bean.setFinancialDischargeId(id);
					 	}
					 	flag = dao.save(bean);
					 	if(flag){
					 		dao.closeEpisode(vo.getPatientID(),vo.getEpisodeID());
					 	}
					}
				}
				//if patient is self
				if(payer!=null && payer.getMsCustomerSpTbl()!=null && payer.getMsCustomerSpTbl().getCustomerSpCode().equalsIgnoreCase("0110000006") || (paylist.size()==0)){
					String invoiceNo	=	"";
					Double totalAmount	=	0.00;
					Double totalDisAmt	=	0.00;
					if(rtdPack!=null){
						rtdPackServiceList		=	util.getTotalRtdPackageService(rtdPack);
					}
					ArrayList<EpisodeServiceRenderedTbl> serviceList 	= 	dao.selectFromDbForEpisodeRender(patientId,episodeId,rtdPackServiceList);
				 	if(flag){
						util.updateCurrentRunningNumber(2445,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						for(EpisodeServiceRenderedTbl ep:serviceList){
							ep.setPaymentDrRefNo(id+"DR");
							totalAmount	=	totalAmount	+ (ep.getServicePrice()*ep.getConfirmedQty());
							totalDisAmt	=	totalDisAmt	+ ep.getDisByService();
							if(dueAmt>0){
								ep.setAuthorizeFlag((byte)1);
								ep.setAuthorizeDate(resultDate);
								ep.setAuthorizeBy(request.getParameter("authenticatedBy"));
							}
							util.update(ep);
						}
						if(request.getParameter("totalDueAmt")!=null && !request.getParameter("totalDueAmt").equals("")){
							if(dueAmt>0){
								PaymentDAO	dao	=	 new PaymentDAO();
								String authId		=	dao.insertIntoDb1(user);
								if(authId!=null && !authId.equals("")){
									AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
									authHeader.setAuthorizeHeaderId(authId);
									authHeader.setPatientDetailsTbl(pat);
									authHeader.setEpisodeDetailsTbl(episode);
									authHeader.setAuthorizeAmount(dueAmt);
									authHeader.setAuthorizeDate(resultDate);
									authHeader.setAuthorizeTime(resultDate);
									if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
										authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
									}
									if(request.getParameter("dueRemark")!=null && !request.getParameter("dueRemark").equals("")){
										authHeader.setRemark(request.getParameter("dueRemark"));
									}
									util.update(authHeader);
								}
							}
						}
						for(EpisodeServiceRenderedTbl ep:serviceList){
							if(invoiceNo!=null && !invoiceNo.equals("") && invoiceNo.length()>=10){
								ep.setPaymentDrRefNo(id+"DR");
								ep.setInvoiceSpNo(year+"_"+id);
								if(dueAmt>0){
									ep.setAuthorizeFlag((byte)1);
									ep.setAuthorizeDate(resultDate);
									ep.setAuthorizeBy(request.getParameter("authenticatedBy"));
								}
								util.update(ep);
							}
						}
						request.setAttribute("status","RadioTherapy Financial Discharge Done Successfully");
						request.setAttribute("patId",patientId); 
                        request.setAttribute("epId", episodeId);
                      //for bill generation code
				 	if(flag){
    					paymentfull		=	dao.checkfullpayment(bean);
    					if(paymentfull == 0)
    					{
    						payBean = new PatientPaymentHeaderTbl();
    						payBean.setPatientDetailsTbl(pat);
    						payBean.setEpisodeDetailsTbl(episode);
    						if(request.getParameter("billAmount")!= null && !request.getParameter("billAmount").equals("")){
    							payBean.setTotalBillAmount(Double.parseDouble(request.getParameter("billAmount")));
    						}else{
    							payBean.setTotalBillAmount(0.00);
    						}
    						payBean.setAmountReceived(0.00);
    						payBean.setGeneratedBy(genBy);
    						payBean.setGeneratedDate(date);
    						payBean.setGenerateTime(cal.getTime());
    						
    						if(request.getParameter("patPaidAmt")!= null && !request.getParameter("patPaidAmt").equals("")){
    							payBean.setAmountReceived(Double.parseDouble(request.getParameter("patPaidAmt")));
    						}else{
    							payBean.setAmountReceived(0.00);
    						}
    						
    						if(request.getParameter("tpa1uAmt1")!= null && !request.getParameter("tpa1uAmt1").equals("")){
    							payBean.setTotalPatientAmount(Double.parseDouble(request.getParameter("tpa1uAmt1")));
    						}else{
    							payBean.setTotalPatientAmount(0.00);
    						}
    						
    						if(request.getParameter("tpa1uAmt2")!= null && !request.getParameter("tpa1uAmt2").equals("")){
    							payBean.setTotalPayerAmount(Double.parseDouble(request.getParameter("tpa1uAmt2")));
    						}else{
    							payBean.setTotalPayerAmount(0.00);
    						}
    						
    						payerType =  util.getPatientPayerType(patientId, episodeId);
    						invoice = dao.insertBill( payBean, user, payerType);
    						if(dueAmt>0){
    						Session session1 							= 	HibernateUtil.getSessionFactory().openSession();	
    						session1.beginTransaction();
    						String qry = "update AuthorizeHeaderTbl a set a.patientPaymentHeaderTbl.billNo='"+invoice+"' where a.patientDetailsTbl.patientId='"+patientId+ "' and a.episodeDetailsTbl.episodeId='"+episodeId+"'";
    						Query queryobj = session1.createQuery(qry);
    						queryobj.executeUpdate();
    						session1.getTransaction().commit();
    						session1.close();
    						}
    					}
    					}
				 	 if(flag){
                     	return mapping.findForward("rtPatBilling");
                     }
				}else{
						request.setAttribute("status","Radiotherapy Financial Discharge Failed");
					}
				}else{//tpa patients
					
					if(flag){
						util.updateCurrentRunningNumber(2445,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						for(PatientPaymentApportionmentTbl pay:paylist){
							if(pay.getEpisodeServiceRenderedTbl()!=null){
								EpisodeServiceRenderedTbl ep	=	 pay.getEpisodeServiceRenderedTbl();
								ep.setPaymentDrRefNo(id+"DR");
								ep.setPayerPaymentDrRefNo(id+"PayerDR");
								if(dueAmt>0){
									ep.setAuthorizeFlag((byte)1);
									ep.setAuthorizeDate(resultDate);
									ep.setAuthorizeBy(request.getParameter("authenticatedBy"));
								}
								util.update(ep);
							}
						}
						if(request.getParameter("totalDueAmt")!=null && !request.getParameter("totalDueAmt").equals("")){
							dueAmt	=	Double.parseDouble(request.getParameter("totalDueAmt"));
							if(dueAmt>0){
								PaymentDAO	dao	=	 new PaymentDAO();
								String authId		=	dao.insertIntoDb1(user);
								if(authId!=null && !authId.equals("")){
									AuthorizeHeaderTbl authHeader	=	new AuthorizeHeaderTbl();
									authHeader.setAuthorizeHeaderId(authId);
									authHeader.setPatientDetailsTbl(pat);
									authHeader.setEpisodeDetailsTbl(episode);
									authHeader.setAuthorizeAmount(dueAmt);
									authHeader.setAuthorizeDate(resultDate);
									authHeader.setAuthorizeTime(resultDate);
									if(request.getParameter("authenticatedBy")!=null && !request.getParameter("authenticatedBy").equals("")){
										authHeader.setAuthorizeBy(request.getParameter("authenticatedBy"));
									}
									util.update(authHeader);
								}
							}
						}
						request.setAttribute("status","Radiotherapy Financial Discharge Done Successfully");
						
						Double payerContribution	=	0.00;
						if(flag){
					 		TurnArndPayrBillSubmitTbl turnSubmission	=	new TurnArndPayrBillSubmitTbl();
					 		MsCustomerSpTbl	msCustSp	=	null;
					 		if(payer.getMsCustomerSpTbl()!=null){
					 			msCustSp	=	new MsCustomerSpTbl();
					 			msCustSp.setCustomerSpCode(payer.getMsCustomerSpTbl().getCustomerSpCode());
					 			turnSubmission.setMsCustomerSpTbl(msCustSp);
					 		}
					 		turnSubmission.setEpisodeDetailsTbl(episode);
					 		turnSubmission.setPatientDetailsTbl(pat);
					 		turnSubmission.setFinancialDischargeTbl(bean);
					 		turnSubmission.setStatus("not submitted");
					 		turnSubmission.setAmount(payerContribution);
					 		util.save(turnSubmission);
						}
						
						String patienInvoiceNo="";
						String payerInvoiceNo="";

						for(PatientPaymentApportionmentTbl pay:paylist){
							if(pay.getEpisodeServiceRenderedTbl()!=null){
								EpisodeServiceRenderedTbl ep	=	pay.getEpisodeServiceRenderedTbl();
								ep.setPaymentDrRefNo(id+"DR");
								ep.setPayerPaymentDrRefNo(id+"PayerDR");
								if(patienInvoiceNo!=null && patienInvoiceNo.length()>=10){
									ep.setInvoiceSpNo(year+"_"+id);
								}
								if(payerInvoiceNo!=null && payerInvoiceNo.length()>=10){
									ep.setPayerInvoiceSpNo(year+"_"+id);
								}
								if(dueAmt>0){
									ep.setAuthorizeFlag((byte)1);
									ep.setAuthorizeDate(resultDate);
									ep.setAuthorizeBy(request.getParameter("authenticatedBy"));
								}
								util.update(ep);
							}
						}
						request.setAttribute("patId",patientId); 
                        request.setAttribute("epId", episodeId);
					if(flag){
    					paymentfull		=	dao.checkfullpayment(bean);
    					if(paymentfull == 0)
    					{
    						payBean = new PatientPaymentHeaderTbl();
    						payBean.setPatientDetailsTbl(pat);
    						payBean.setEpisodeDetailsTbl(episode);
    						if(request.getParameter("billAmount")!= null && !request.getParameter("billAmount").equals("")){
    							payBean.setTotalBillAmount(Double.parseDouble(request.getParameter("billAmount")));
    						}else{
    							payBean.setTotalBillAmount(0.00);
    						}
    						payBean.setAmountReceived(0.00);
    						payBean.setGeneratedBy(genBy);
    						payBean.setGeneratedDate(date);
    						payBean.setGenerateTime(cal.getTime());
    						
    						if(request.getParameter("patPaidAmt")!= null && !request.getParameter("patPaidAmt").equals("")){
    							payBean.setAmountReceived(Double.parseDouble(request.getParameter("patPaidAmt")));
    						}else{
    							payBean.setAmountReceived(0.00);
    						}
    						
    						if(request.getParameter("tpa1uAmt1")!= null && !request.getParameter("tpa1uAmt1").equals("")){
    							payBean.setTotalPatientAmount(Double.parseDouble(request.getParameter("tpa1uAmt1")));
    						}else{
    							payBean.setTotalPatientAmount(0.00);
    						}
    						
    						if(request.getParameter("tpa1uAmt2")!= null && !request.getParameter("tpa1uAmt2").equals("")){
    							payBean.setTotalPayerAmount(Double.parseDouble(request.getParameter("tpa1uAmt2")));
    						}else{
    							payBean.setTotalPayerAmount(0.00);
    						}
    						
    						payerType =  util.getPatientPayerType(patientId, episodeId);
    						invoice = dao.insertBill( payBean, user, payerType);
    						if(dueAmt>0){
        						Session session1 							= 	HibernateUtil.getSessionFactory().openSession();	
        						session1.beginTransaction();
        						String qry = "update AuthorizeHeaderTbl a set a.patientPaymentHeaderTbl.billNo='"+invoice+"' where a.patientDetailsTbl.patientId='"+patientId+ "' and a.episodeDetailsTbl.episodeId='"+episodeId+"'";
        						Query queryobj = session1.createQuery(qry);
        						queryobj.executeUpdate();
        						session1.getTransaction().commit();
        						session1.close();
        						}
    					}
    				}
					}
					if(flag){
                     	return mapping.findForward("rtPatBilling");
                     }
					else{
						request.setAttribute("status","Radiotherapy Financial Discharge Failed");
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
	
	
	// Financial Discharge WorkList
	
	/**
	 * Search Financial Discharge WorkList Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */	
	public ActionForward searchFinancialDischargeWorkList(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		String fromDate1="";
		String toDate1="";
		Date fromDate	=	 null;
		Date toDate		=	null;
		
		if(request.getParameter("fromDate")!=null){
			fromDate1	=	request.getParameter("fromDate");
		}
		if(request.getParameter("toDate")!=null){
			toDate1	=	request.getParameter("toDate");
		}
		if(fromDate1 != null && !fromDate1.equals("")) {
    		fromDate			=	util.convertStringToDateFormat(fromDate1);
    	}
    	if(toDate1 != null && !toDate1.equals("")) {
    		toDate				=	util.convertStringToDateFormat(toDate1);
    	}
		Collection<FinancialDischargeWorkListVO> list	=	new ArrayList<FinancialDischargeWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchFinancialDischargeWorkList(fromDate,toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(FinancialDischargeWorkListVO ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getMedicalDischargeId()));	
				row.add(new JsonPrimitive(ed.getPatientId()));
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				row.add(new JsonPrimitive(ed.getEpisodeType()));
				row.add(new JsonPrimitive(ed.getPatientName()));
				row.add(new JsonPrimitive(sdf.format(ed.getAdmissionDate())));
				row.add(new JsonPrimitive(sdf.format(ed.getDischargeDate())));
				row.add(new JsonPrimitive(ed.getNursingStation()+"/"+ed.getRateType()+"/"+ed.getBedNumber()));
				row.add(new JsonPrimitive(ed.getPayerName()));
				row.add(new JsonPrimitive(ed.getGeneratedBy()));
				row.add(new JsonPrimitive(TimeDiff.getTime(new Date(System.currentTimeMillis()), ed.getDischargeDate())));
				row.add(new JsonPrimitive(ed.getStatus()));
				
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}

		
	}
	
	/**
	 * Search Financial Discharge WorkList Details
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */	
	public ActionForward searchFinancialDischargeWorkListForCashier(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		String fromDate1="";
		String toDate1="";
		Date fromDate	=	 null;
		Date toDate		=	null;
		
		if(request.getParameter("fromDate")!=null){
			fromDate1	=	request.getParameter("fromDate");
		}
		if(request.getParameter("toDate")!=null){
			toDate1	=	request.getParameter("toDate");
		}
		if(fromDate1 != null && !fromDate1.equals("")) {
    		fromDate			=	util.convertStringToDateFormat(fromDate1);
    	}
    	if(toDate1 != null && !toDate1.equals("")) {
    		toDate				=	util.convertStringToDateFormat(toDate1);
    	}
		Collection<FinancialDischargeWorkListVO> list	=	new ArrayList<FinancialDischargeWorkListVO>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchFinancialDischargeWorkListForCashier(fromDate,toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(FinancialDischargeWorkListVO ed : list) {
				JsonArray row 	= 	new JsonArray();
				row.add(new JsonPrimitive(ed.getMedicalDischargeId()));	
				row.add(new JsonPrimitive(ed.getPatientId()));
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				row.add(new JsonPrimitive(ed.getEpisodeType()));
				row.add(new JsonPrimitive(ed.getPatientName()));
				row.add(new JsonPrimitive(sdf.format(ed.getAdmissionDate())));
				row.add(new JsonPrimitive(sdf.format(ed.getDischargeDate())));
				row.add(new JsonPrimitive(ed.getNursingStation()+"/"+ed.getRateType()+"/"+ed.getBedNumber()));
				row.add(new JsonPrimitive(ed.getPayerName()));
				row.add(new JsonPrimitive(ed.getGeneratedBy()));
				row.add(new JsonPrimitive(TimeDiff.getTime(new Date(System.currentTimeMillis()), ed.getDischargeDate())));
				row.add(new JsonPrimitive(ed.getStatus()));
				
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
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		request.setAttribute("servicesListBean",null);
		request.setAttribute("servicesList",null);
		return mapping.findForward("success");
	}
	
	public ActionForward financeRedirect(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		String success								=	"success";
		try{
			
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				String patientId					=	request.getParameter("patientId");
				request.setAttribute("patientId",patientId);
				request.setAttribute("episodeId",request.getParameter("episodeId"));
				success								= 	"finRedirect";
			}else{
				request.setAttribute("Message","Please select patientId for Financial discharge");
				success								=	"success";
			}
		}catch(Exception e){
			log.error(e);
		}	
		return mapping.findForward(success);
	}
	
	public ActionForward updateStatus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String id = request.getParameter("id");
			String value = request.getParameter("value");
			HttpSession session=request.getSession(false);
			UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
			MedicalDischargeDetailsTbl med=new MedicalDischargeDetailsTbl();
			med.setDischargeId(id);
			TurnAroundDischargeTbl turn				=	new TurnAroundDischargeTbl();
			turn.setStatus(value);
			turn.setGeneratedDate(new Date(System.currentTimeMillis()));
			turn.setMedicalDischargeDetailsTbl(med);
			turn.setGeneratedTime(new Date(System.currentTimeMillis()));
			turn.setUserProfilesTbl(user);
			util.save(turn);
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
			dao.updateStatus(id,value,genBy);
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			response.getWriter().print(value);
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
}