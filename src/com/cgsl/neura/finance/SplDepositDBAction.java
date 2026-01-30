package com.cgsl.neura.finance;
import java.io.IOException;
import java.io.PrintWriter;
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
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DepositRefundDetailsTbl;
import com.cgsl.neura.bean.DepositRefundTbl;
import com.cgsl.neura.bean.MasterBankTbl;
import com.cgsl.neura.bean.MasterCurrencyTbl;
import com.cgsl.neura.bean.MasterPaymentModeTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PaymentDetailsTbl;
import com.cgsl.neura.bean.SplDepHeaderTbl;
import com.cgsl.neura.bean.SplDepModeTbl;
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
/**
 * @author Govindaraju v
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})
public class SplDepositDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(SplDepositDBAction.class);
	Utility util				=	Utility.getInstance();
	SplDopositDAO dao			=	new SplDopositDAO();
	SimpleDateFormat sdf 		=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfP 		=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
		public ActionForward save(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			
			try{
				TokenProcessor tp		=	TokenProcessor.getInstance();
				if(tp.isTokenValid(request,true)) {
					HttpSession session			=	request.getSession(false);
					UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
					SplDepHeaderTbl bean		=	(SplDepHeaderTbl)form;
					PatientDetailsTbl pat		=	null;
					MasterCurrencyTbl currency	=	null;
					SplDepModeTbl payMode		= 	null;
					String patientId			=	"";
					Double amount				=	0.0;
					String	genBy				=	"";
					String s 					= 	"";
					String TransactonType    =  "";
					double  amountcount     			= 0.0;
					
					if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
						pat		=	new PatientDetailsTbl();
						patientId = request.getParameter("patientId");
						pat.setPatientId(patientId);
					}
					bean.setPatientDetailsTbl(pat);
					if(request.getParameter("currencyID")!=null && !request.getParameter("currencyID").equals("")){
						currency	=	new MasterCurrencyTbl();
						currency.setCurrencyId(Integer.parseInt(request.getParameter("currencyID")));
					}
					bean.setMasterCurrencyTbl(currency);
					if(request.getParameter("transactonType")!=null && !request.getParameter("transactonType").equals("")){
						payMode			=	new  SplDepModeTbl();
						TransactonType  =  request.getParameter("transactonType");
						bean.setTransactonType(TransactonType);
					}
					payMode.setSplDepHeaderTbl(bean);
					if(request.getParameter("depositedAmount")!=null && !request.getParameter("depositedAmount").equals("")){
						amount	=	Double.parseDouble(request.getParameter("depositedAmount"));
					}
					int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
			    	String depositId 		= 	dao.getDepositId(patientId);
			    	boolean saveFlag  		= 	false;
			    	boolean updatesaveFlag  = 	false;
			    	String id 				=	"";
			    	if(depositId==null){
			    		bean.setAvailableAmount(amount);
						bean.setUsedAmount(0.00);
						bean.setRefundedAmount(0.00);
			    		bean.setGeneratedDate(new Date(System.currentTimeMillis()));
			    		bean.setGeneratedBy(user.getUserName()+"-"+util.getDoctorFullName(user.getEmpDetailsTbl()));
			    		synchronized (this) {
				    		id 				= 	dao.getCurrentRunningNumberDonorReg(2416,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				    		bean.setSplDepHeaderId(id);
				    		if(id!=null && !id.equals("")){
				    			saveFlag	=	dao.save(bean);
				    			if(saveFlag) {
				    				request.setAttribute("status","Successfully Special Deposit Saved with ID  : "+id);
				    				dao.updateCurrentRunningNumberDonorReg(2416,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
				    			}
				    		}else{
				    			request.setAttribute("status","Failed To Generate Specail Deposit");
				    			return mapping.findForward("success");	
				    		}
				    	}
			    	}else{
			    		
			    		if(depositId!=null && !depositId.equals("")){
			    			SplDepHeaderTbl deposit  = (SplDepHeaderTbl)util.getObjectWithTwoConditions("SplDepHeaderTbl", "splDepHeaderId", depositId, "", "");
			    			bean.setSplDepHeaderId(depositId);
			    			bean.setDepositedAmount(deposit.getDepositedAmount()+amount);
				    		bean.setAvailableAmount(deposit.getAvailableAmount()+amount);
				    		if(deposit.getRefundedAmount()!=null){
				    			bean.setRefundedAmount(deposit.getRefundedAmount());
				    		}else{
				    			bean.setRefundedAmount(0.00);
				    		}
				    		bean.setUsedAmount(deposit.getUsedAmount());
				    		bean.setGeneratedDate(deposit.getGeneratedDate());
				    		bean.setGeneratedBy(deposit.getGeneratedBy());
				    		bean.setUpdatedBy(user.getUserName()+"-"+util.getDoctorFullName(user.getEmpDetailsTbl()));
				    		bean.setUpdatedTime(new Date(System.currentTimeMillis()));
				    		updatesaveFlag	= util.update(bean);
			    		}
			    		if(updatesaveFlag) {
		    				request.setAttribute("status","Successfully Special Deposit Saved with ID  : "+depositId);
		    			}
			    		else{
			    			request.setAttribute("status","Failed To Generate Specail Deposit");
			    			return mapping.findForward("success");	
			    		}
		    		}
			    	ArrayList<SplDepModeTbl>	payModeList		=	new		ArrayList<SplDepModeTbl>();
			    	if(saveFlag){
						Integer payModeTblLength		=	0;
						if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
							payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
						}
						MasterPaymentModeTbl mode =	null;
						for(int i=2; i<=payModeTblLength;i++){
							payMode			=	new  SplDepModeTbl();
							payMode.setSplDepHeaderTbl(bean);
							if(request.getParameter("paymentMode"+i)!=null &&  !request.getParameter("paymentMode"+i).equals("")){
								mode = new MasterPaymentModeTbl();
								mode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
								payMode.setMasterPaymentModeTbl(mode);
								if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001") || request.getParameter("paymentMode"+i).equalsIgnoreCase("1007") ){//cash and deposit mode
									if(request.getParameter("amt"+i)!=null && !request.getParameter("amt"+i).equalsIgnoreCase("")){
										amountcount  = Double.parseDouble(request.getParameter("amt"+i));
										payMode.setAmount(Double.parseDouble(request.getParameter("amt"+i)));
									}
								}else{
									MasterBankTbl bank = null;
									if(request.getParameter("amt"+i)!=null && !request.getParameter("amt"+i).equalsIgnoreCase("")){
										amountcount = Double.parseDouble(request.getParameter("amt"+i));
										}
									if(request.getParameter("holderName"+i)!=null && !request.getParameter("holderName"+i).equals("")){
										payMode.setCardHolderName(request.getParameter("holderName"+i).toString());
									}
									if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
										payMode.setCardNum(Long.parseLong(request.getParameter("cardNumber"+i)));
									}
									if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
										bank	=	new MasterBankTbl();
										bank.setBankId(Integer.parseInt(request.getParameter("bank"+i).toString()));
									}
									payMode.setMasterBankTbl(bank);
									if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
										payMode.setBatchNum(request.getParameter("batchNo"+i).toString());
									}
									if(request.getParameter("tid"+i)!=null && !request.getParameter("tid"+i).equals("")){
										payMode.setTid(request.getParameter("tid"+i));
									}
									if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
										Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
										payMode.setChequeDate(converteddate);
									}
									if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
										payMode.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));	
									}
									if(request.getParameter("holderName"+i)!= null && ! request.getParameter("holderName"+i).equals("")){
										payMode.setCardHolderName(request.getParameter("holderName"+i));
									}
									if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
										payMode.setCardType(request.getParameter("cardType"+i));
									}
									if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
										payMode.setApprovalNo(request.getParameter("approvalNo"+i));
									}
								}
								if(amountcount!=0.0){
									payMode.setAmount(amountcount);
								}
								java.util.Date resultdate 			=	new java.util.Date(System.currentTimeMillis());
								payMode.setGeneratedDate(resultdate);
								payMode.setGeneratedTime(resultdate);
								if(user.getEmpDetailsTbl()!=null ){
									genBy =	user.getUserName()+"-"+util.getDoctorFullName(user.getEmpDetailsTbl());
								}
								if(updatesaveFlag){
									payMode.setGeneratedBy(genBy);
									payMode.setUpdatedBy(genBy);
								}else{
									payMode.setGeneratedBy(genBy);
								}
							}
							payModeList.add(payMode);
						}
					}else if(updatesaveFlag){
						Integer payModeTblLength		=	0;
						if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
							payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
						}
						MasterPaymentModeTbl mode =	null;
						for(int i=2; i<=payModeTblLength;i++){
							payMode			=	new  SplDepModeTbl();
							payMode.setSplDepHeaderTbl(bean);
							if(request.getParameter("paymentMode"+i)!=null &&  !request.getParameter("paymentMode"+i).equals("")){
								mode = new MasterPaymentModeTbl();
								mode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
								payMode.setMasterPaymentModeTbl(mode);
								if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001") || request.getParameter("paymentMode"+i).equalsIgnoreCase("1007") ){//cash and deposit mode
									if(request.getParameter("amt"+i)!=null && !request.getParameter("amt"+i).equalsIgnoreCase("")){
										amountcount = Double.parseDouble(request.getParameter("amt"+i));
									}
								}else{
									MasterBankTbl bank = null;
									if(request.getParameter("amt"+i)!=null && !request.getParameter("amt"+i).equalsIgnoreCase("")){
										amountcount  = Double.parseDouble(request.getParameter("amt"+i));
									}
									if(request.getParameter("holderName"+i)!=null && !request.getParameter("holderName"+i).equals("")){
										payMode.setCardHolderName(request.getParameter("holderName"+i).toString());
									}
									if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
										payMode.setCardNum(Long.parseLong(request.getParameter("cardNumber"+i)));
									}
									if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
										bank	=	new MasterBankTbl();
										bank.setBankId(Integer.parseInt(request.getParameter("bank"+i).toString()));
									}
									payMode.setMasterBankTbl(bank);
									if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
										payMode.setBatchNum(request.getParameter("batchNo"+i).toString());
									}
									if(request.getParameter("tid"+i)!=null && !request.getParameter("tid"+i).equals("")){
										payMode.setTid(request.getParameter("tid"+i));
									}
									if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
										Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
										payMode.setChequeDate(converteddate);
									}
									if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
										payMode.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));	
									}
									if(request.getParameter("holderName"+i)!= null && ! request.getParameter("holderName"+i).equals("")){
										payMode.setCardHolderName(request.getParameter("holderName"+i));
									}
									if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
										payMode.setCardType(request.getParameter("cardType"+i));
									}
									if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
										payMode.setApprovalNo(request.getParameter("approvalNo"+i));
									}
								}
								if(amountcount!=0.0){
									payMode.setAmount(amountcount);
								}
								
								java.util.Date resultdate 			=	new java.util.Date(System.currentTimeMillis());
								payMode.setGeneratedDate(resultdate);
								payMode.setGeneratedTime(resultdate);
								if(user.getEmpDetailsTbl()!=null ){
									genBy =	user.getUserName()+"-"+util.getDoctorFullName(user.getEmpDetailsTbl());
								}
								if(updatesaveFlag){
									payMode.setGeneratedBy(genBy);
									payMode.setUpdatedBy(genBy);
								}else{
									payMode.setGeneratedBy(genBy);
								}
							}
							payModeList.add(payMode);
						}
					}
			    	if(payModeList.size()>0){
			    		SplDepModeTbl	beanM	=	null;
						Iterator<SplDepModeTbl> payModeIt	=	payModeList.iterator();
						while(payModeIt.hasNext()){
							beanM	=	payModeIt.next();
							util.save(beanM);
						}
						s = dao.printDepositReceipt(payMode, payModeList,bean,request);
					}	
					request.setAttribute("receiptId", s);
		    	}else{
		    		request.setAttribute("status","resubmit");
		    		return mapping.findForward("reSubmit");
		    	}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}	
		return mapping.findForward("success");
	}	
public ActionForward reprint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
	
	
	try {
		
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			String s 					= 	"";
			List<Object> depositList= null;
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				String pid=request.getParameter("patientId").toString();
				Session hsession  			=	HibernateUtil.getSessionFactory().openSession();
				try {
					hsession.beginTransaction();
					StringBuffer queryBuf  		= 	new StringBuffer("from SplDepModeTbl sdmt where sdmt.splDepModeId=(select max(sdmt1.splDepModeId) from SplDepModeTbl sdmt1 where sdmt1.splDepHeaderTbl.splDepHeaderId in(select sdht.splDepHeaderId from SplDepHeaderTbl sdht where sdht.patientDetailsTbl.patientId='"+pid+"')) ");
					String query			=	queryBuf.toString();
					Query qry = hsession.createQuery(query);							
					depositList = (List<Object>)qry.list();					
					hsession.getTransaction().commit();
					
				} catch (Exception e) {
					hsession.getTransaction().rollback();
					log.error(e);
				}
				
			}
			if(depositList!=null){
				Iterator it = depositList.iterator();
				while(it.hasNext()){
					SplDepModeTbl	beanM	=	null;
					beanM	=	(SplDepModeTbl)it.next();
					s = dao.rePrintDepositReceipt(beanM,request);
					
				}
			}
			request.setAttribute("receiptId", s);
		}else{
    		request.setAttribute("status","resubmit");
    		return mapping.findForward("reSubmit");
    	}
	} catch (Exception e) {
		
	}
	return mapping.findForward("success");
		}
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				SplDepHeaderTbl bean		=	(SplDepHeaderTbl)form;
				PatientDetailsTbl pat		=	new PatientDetailsTbl();
				MasterCurrencyTbl currency	=	null;
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat.setPatientId(request.getParameter("patientId"));
				}
				bean.setPatientDetailsTbl(pat);
				if(request.getParameter("currencyID")!=null && !request.getParameter("currencyID").equals("")){
					currency	=	new MasterCurrencyTbl();
					currency.setCurrencyId(Integer.parseInt(request.getParameter("currencyID")));
				}
				bean.setMasterCurrencyTbl(currency);
				if(request.getParameter("genDate") != null && !request.getParameter("genDate").equals("")) {
					bean.setGeneratedDate(sdfP.parse(request.getParameter("genDate")));
				}
				if(request.getParameter("splDepHeaderId") != null && !request.getParameter("splDepHeaderId").equals("")) {
					bean.setSplDepHeaderId(request.getParameter("splDepHeaderId"));
				}
				if(request.getParameter("transactonType")!=null && request.getParameter("transactonType").equalsIgnoreCase("AdjustmentOfSplDeposit")){
					bean.setAdjustPayAmount(bean.getDepositedAmount());
				}
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					bean.setGeneratedBy(request.getParameter("genBy"));
				}
				HttpSession userSession	=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
				bean.setUpdatedBy(util.getDoctorFullName(user.getEmpDetailsTbl()));
				Date date				=	new Date();
				bean.setUpdatedTime(date);
		    	boolean updateFlag  		= 	false;
		    	updateFlag		=	util.update(bean);
		    	
		    	if(updateFlag) {
		    		request.setAttribute("status","Successfully Special Deposit Updated with ID  : "+bean.getSplDepHeaderId());
					SplDepModeTbl payMode			= null;
					Integer payModeTblLength		=	0;
					if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
								payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
					}
					for(int i=1; i<=payModeTblLength;i++){
						payMode			=	new  SplDepModeTbl();
						payMode.setSplDepHeaderTbl(bean);
						MasterPaymentModeTbl mode = new MasterPaymentModeTbl();
						MasterBankTbl mbank = null;
						if(request.getParameter("paymentMode"+i)!=null && !request.getParameter("paymentMode"+i).equalsIgnoreCase("")){
							mode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
						}
						payMode.setMasterPaymentModeTbl(mode);
						if(request.getParameter("amt"+i)!=null && !request.getParameter("amt"+i).equalsIgnoreCase("")){
							payMode.setAmount(Double.parseDouble(request.getParameter("amt"+i)));
						}
						if(request.getParameter("holderName"+i)!=null && !request.getParameter("holderName"+i).equalsIgnoreCase("")){
							payMode.setCardHolderName(request.getParameter("holderName"+i));
						}
						if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equalsIgnoreCase("")){
							payMode.setCardNum(Long.parseLong(request.getParameter("cardNumber"+i)));
						}
						if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equalsIgnoreCase("")){
						    mbank = new MasterBankTbl();
							mbank.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
						}
						payMode.setMasterBankTbl(mbank);
						if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equalsIgnoreCase("")){
							payMode.setCardType(request.getParameter("cardType"+i));
						}
						if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equalsIgnoreCase("")){
							payMode.setBatchNum(request.getParameter("batchNo"+i));
						}
						if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equalsIgnoreCase("")){
							payMode.setApprovalNo(request.getParameter("approvalNo"+i));
						}
						if(request.getParameter("tid"+i)!=null && !request.getParameter("tid"+i).equalsIgnoreCase("")){
							payMode.setTid(request.getParameter("tid"+i));
						}
						if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equalsIgnoreCase("")){
							payMode.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));
						}
						if(request.getParameter("splDepModeId"+i)!=null && !request.getParameter("splDepModeId"+i).equalsIgnoreCase("")){
							payMode.setSplDepModeId(Long.parseLong(request.getParameter("splDepModeId"+i)));
						}
						util.update(payMode);
						
					}
		    	}			
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}	

	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			
			Collection<Object[]> list	=	new ArrayList<Object[]>();
			String fromDate1=request.getParameter("fromDate");
			String toDate1=request.getParameter("toDate");
			Date fromDate=null;
			Date toDate=null;
			if(fromDate1!=null && !fromDate1.equals("")){
				fromDate=util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1!=null && !toDate1.equals("")){
				toDate=util.convertStringToDateFormat(toDate1);
			}
			JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
			String sEcho 			= 	param.sEcho;
			long pageNo				=	0;
			if(param.iDisplayStart==0){
				pageNo				=	1;
			}else{
				pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
			}
			EntityWithPageCount ep	=	dao.search(fromDate, toDate, pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat());
			list					=	ep.getObjects();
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
					//splDepHeaderId
					if(ed[0]!=null && !ed[0].equals("")){
						row.add(new JsonPrimitive(ed[0].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//pat Id
					if(ed[1]!=null && !ed[1].equals("")){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//pat name
					String patname="";
					if(ed[2]!=null){
						patname =ed[2].toString();
					}
					if(ed[3]!=null){
						patname= patname +""+ed[3].toString();
					}
					row.add(new JsonPrimitive(patname));
					//transctn type
					if(ed[4] !=null && !ed[4].equals("")){
						row.add(new JsonPrimitive(ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					// deposite amount
					if(ed[5]!=null && !ed[5].equals("")){
						row.add(new JsonPrimitive(ed[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//adj paymnt
					if(ed[6] !=null && !ed[6].equals("")){
						row.add(new JsonPrimitive(ed[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//generated by
					if(ed[7]!= null && !ed[7].equals("")){
						row.add(new JsonPrimitive(ed[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//generated date
					if(ed[8]!= null) {
						row.add(new JsonPrimitive(sdf1.format((Date)ed[8])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//updated by
					if(ed[9]!= null && !ed[9].equals("")){
						row.add(new JsonPrimitive(ed[9].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					//remarks
					if(ed[10] !=null && !ed[10].equals("")){
						row.add(new JsonPrimitive(ed[10].toString()));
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
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
	

	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return patient bean
	 * @throws Exception
	 */
	
	public ActionForward display(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{
		    String spdId			=	"";
		    if(request.getParameter("splDepHeaderId")!=null && !request.getParameter("splDepHeaderId").equals("")){
		    	spdId	=	request.getParameter("splDepHeaderId");
		    }
		    SplDepHeaderTbl bean		=	(SplDepHeaderTbl)util.getObject("SplDepHeaderTbl","splDepHeaderId",spdId,0,0);
			ArrayList<SplDepModeTbl>   childBeanList	=	util.tableDetailsList("SplDepModeTbl", "splDepHeaderTbl.splDepHeaderId", spdId, "", "", "", "");	
			request.setAttribute("childList",childBeanList);
			
			request.setAttribute("splBean",bean);
			request.setAttribute("buttonText","update");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
   //move the code from indo america by varshini
	public ActionForward refundSearch(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		ArrayList<PaymentDetailsTbl>   receipList = new ArrayList<PaymentDetailsTbl>();
		Double totPayAmount=0.0;
		Double DepositAmount=0.0;
		try{
		    String patientId			=	"";
		    if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
		    	patientId	=	request.getParameter("patientId");
		    }
		    receipList 				= dao.getReceiptList(patientId);
		    totPayAmount		    = dao.gettotPayAmount(patientId);
		    DepositAmount		    = dao.getDepAmount(patientId);
		    
			request.setAttribute("receipList",receipList);
			request.setAttribute("totPayAmount",totPayAmount);
			request.setAttribute("DepositAmount",DepositAmount);
			
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward DepositRefund(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		PatientDetailsTbl pat		=	new PatientDetailsTbl();
		String s                    =   "";
		try{
		    String patientId			=	"";
		    if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
		    	patientId	=	request.getParameter("patientId");
		    	pat.setPatientId(request.getParameter("patientId"));
		    }
		    HttpSession userSession	=	request.getSession(false);
		    UserProfilesTbl user	=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
			int year 				= 	Calendar.getInstance().get(Calendar.YEAR);
			Calendar cal 			= 	Calendar.getInstance();
			long serverTime 		=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 	=	new java.util.Date(serverTime);
		 	String	holderName	=	"";
			String	cardNumber	=	"";
			String	cardType	=	"";
			String	batchNo		=	"";
			Long    tidNo		=	0l;
			String  approvalNo	=	"";
			SplDepHeaderTbl sph =	null;
			DepositRefundTbl bean		=	new DepositRefundTbl();
			Integer payModeTblLength	=	0;
			DepositRefundDetailsTbl payMode			= null;
			boolean saveFlag;
			bean.setPatientDetailsTbl(pat);
			bean.setGeneratedBy(user.getUserName()+"-"+util.getDoctorFullName(user.getEmpDetailsTbl()));
			bean.setGeneratedDate(resultdate);
			bean.setGeneratedTime(cal.getTime());
			String depId			=dao.getDepId(patientId);
			if(depId!=null && !depId.equals("")){
				sph = new SplDepHeaderTbl();
				sph.setSplDepHeaderId(depId);
			}
			bean.setSplDepHeaderTbl(sph);
			Double refundamount=0.0;
	    	if(request.getParameter("rAmount")!=null && !request.getParameter("rAmount").equals("")){
	    		refundamount=Double.parseDouble(request.getParameter("rAmount").toString());
		    }
			String id 				=	"";
	    	synchronized (this) {
			    id 					= 	dao.getCurrentRunningNumberDonorReg(2481,year,user.getMasterServiceEntityTbl().getServiceEntityId());
			    bean.setRefundId(id);
			    if(id!=null && !id.equals("")){
			    	bean.setTotalRefundAmount(refundamount);
			    	saveFlag		=	dao.save(bean);
			    	
			    	if(saveFlag) {
			    		request.setAttribute("status","Successfully  Deposit Refundend Saved with ID  : "+id);
			    		request.setAttribute("receiptId", id);
			    		dao.updateCurrentRunningNumberDonorReg(2481,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
			    	}
			    }else{
			    	request.setAttribute("status","Failed To Generate Deposit Refundend");
			    	return mapping.findForward("success");	
			    }
		    }
	    	if(saveFlag){
	    		SplDepHeaderTbl sphq = new SplDepHeaderTbl();
	    		sphq                 = (SplDepHeaderTbl)util.getObjectWithTwoConditions("SplDepHeaderTbl", "splDepHeaderId", depId, "", "");
	    		if(sphq!=null && !sphq.equals("")){
	    			Double availAmount = sphq.getAvailableAmount();
	    			Double newAmount = availAmount-refundamount; 
	    			sphq.setAvailableAmount(newAmount); // available amnt --> (depositedamt-refundamt)
	    			if(sphq.getRefundedAmount()!=null){
	    				sphq.setRefundedAmount(sphq.getRefundedAmount()+refundamount);
	    			}
	    			util.update(sphq);
	    		}
	    		
	    	}
			ArrayList<DepositRefundDetailsTbl>	payModeList		=	new		ArrayList<DepositRefundDetailsTbl>();
			if(request.getParameter("paymentTblLength")!=null && !request.getParameter("paymentTblLength").equals("")){
				payModeTblLength			=	Integer.parseInt(request.getParameter("paymentTblLength"));
			}
			if(saveFlag){
				for(int i=2; i<=payModeTblLength;i++){
					payMode			=	new  DepositRefundDetailsTbl();
					payMode.setDepositRefundTbl(bean);
					MasterPaymentModeTbl mode = new MasterPaymentModeTbl();
					if(request.getParameter("paymentMode"+i)!=null && !request.getParameter("paymentMode"+i).equalsIgnoreCase("")){
						mode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
					}
					payMode.setMasterPaymentModeTbl(mode);
					if(request.getParameter("paymentMode"+i)!=null &&  !request.getParameter("paymentMode"+i).equals("")){
						if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1001") || request.getParameter("paymentMode"+i).equalsIgnoreCase("1007") ){//cash
							if(request.getParameter("amt"+i)!=null && !request.getParameter("amt"+i).equalsIgnoreCase("")){
								payMode.setAmount(Double.parseDouble(request.getParameter("amt"+i)));
							}
							if(request.getParameter("paymentMode"+i)!=null && !request.getParameter("paymentMode"+i).equalsIgnoreCase("")){
								mode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
							}
						}
						else if(request.getParameter("paymentMode"+i).equalsIgnoreCase("1002")||request.getParameter("paymentMode"+i).equalsIgnoreCase("1003")){
							if(request.getParameter("amt"+i)!=null && !request.getParameter("amt"+i).equalsIgnoreCase("")){
								payMode.setAmount(Double.parseDouble(request.getParameter("amt"+i)));
							}
							if(request.getParameter("paymentMode"+i)!=null && !request.getParameter("paymentMode"+i).equalsIgnoreCase("")){
								mode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
								payMode.setMasterPaymentModeTbl(mode);
							}
							if(request.getParameter("holderName"+i)!=null && !request.getParameter("holderName"+i).equals("")){
								holderName		=	request.getParameter("holderName"+i);
								payMode.setCardHolderName(holderName);
							}
							if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
								cardNumber		=	request.getParameter("cardNumber"+i);
								payMode.setCardNo(cardNumber);
							}
							if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
								cardType		=	request.getParameter("cardType"+i);
								payMode.setCardType(cardType);
							}
							if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
								batchNo			=	request.getParameter("batchNo"+i);
								payMode.setBatchNo(batchNo);
							}
							if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
								approvalNo		=	request.getParameter("approvalNo"+i);
								payMode.setApprovalNo(approvalNo);
							}
							if(request.getParameter("tid"+i)!=null && !request.getParameter("tid"+i).equals("")){
								tidNo			=	Long.parseLong(request.getParameter("tid"+i));
								payMode.setTidNo(tidNo);
							}
							
							if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
								
								Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
								
								payMode.setChequeDate(converteddate);
							}else{
								payMode.setChequeDate(null);
							}
							if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
								payMode.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));	
							}
							else{
								payMode.setChequeNeftRno(null);
							}
							MasterBankTbl bank1	= new MasterBankTbl();
							if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
								bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
								payMode.setMasterBankTbl(bank1);
							}
							else{
								payMode.setMasterBankTbl(null);
							}
						}
					else{
						if(request.getParameter("amt"+i)!=null && !request.getParameter("amt"+i).equalsIgnoreCase("")){
							payMode.setAmount(Double.parseDouble(request.getParameter("amt"+i)));
						}
						if(request.getParameter("paymentMode"+i)!=null && !request.getParameter("paymentMode"+i).equalsIgnoreCase("")){
							mode.setPaymentModeId(Integer.parseInt(request.getParameter("paymentMode"+i)));
							payMode.setMasterPaymentModeTbl(mode);
						}
						if(request.getParameter("holderName"+i)!=null && !request.getParameter("holderName"+i).equals("")){
							holderName		=	request.getParameter("holderName"+i);
							payMode.setCardHolderName(holderName);
						}
						if(request.getParameter("cardNumber"+i)!=null && !request.getParameter("cardNumber"+i).equals("")){
							cardNumber		=	request.getParameter("cardNumber"+i);
							payMode.setCardNo(cardNumber);
						}
						if(request.getParameter("cardType"+i)!=null && !request.getParameter("cardType"+i).equals("")){
							cardType		=	request.getParameter("cardType"+i);
							payMode.setCardType(cardType);
						}
						if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
							batchNo			=	request.getParameter("batchNo"+i);
							payMode.setBatchNo(batchNo);
						}
						if(request.getParameter("approvalNo"+i)!=null && !request.getParameter("approvalNo"+i).equals("")){
							approvalNo		=	request.getParameter("approvalNo"+i);
							payMode.setApprovalNo(approvalNo);
						}
						if(request.getParameter("tid"+i)!=null && !request.getParameter("tid"+i).equals("")){
							tidNo			=	Long.parseLong(request.getParameter("tid"+i));
							payMode.setTidNo(tidNo);
						}
						
						if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
							
							Date converteddate=util.convertStringToDateFormat(request.getParameter("chequeDate"+i));
							
							payMode.setChequeDate(converteddate);
						}else{
							payMode.setChequeDate(null);
						}
						if(request.getParameter("chequeNeftRno"+i)!=null && !request.getParameter("chequeNeftRno"+i).equals("")){
							payMode.setChequeNeftRno(request.getParameter("chequeNeftRno"+i));	
						}
						else{
							payMode.setChequeNeftRno(null);
						}
						MasterBankTbl bank1	= new MasterBankTbl();
						if(request.getParameter("bank"+i)!=null && !request.getParameter("bank"+i).equals("")){
							bank1.setBankId(Integer.parseInt(request.getParameter("bank"+i)));
							payMode.setMasterBankTbl(bank1);
						}
						else{
							payMode.setMasterBankTbl(null);
						}
						}
					}
					payModeList.add(payMode);
				}
			}
			if(payModeList.size()>0){
				DepositRefundDetailsTbl	beanM	=	new DepositRefundDetailsTbl();
				Iterator<DepositRefundDetailsTbl> payModeIt	=	payModeList.iterator();
				while(payModeIt.hasNext()){
					beanM	=	payModeIt.next();
					util.save(beanM);
				}
				s = dao.printRefundDepositReceipt(payMode, payModeList,beanM,request);
			}
               request.setAttribute("receiptId", s);		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	//added by varshini 21-07-2023
	
		public ActionForward depositBillReprint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			
			try{
				String patientId	=	"";
				String depositId	=	"";
				String depositModeId	=	"";
				Integer printCount	=	0;
				String rectId		=	"";
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					patientId		=	request.getParameter("patientId");
				}
				if(request.getParameter("depositId")!=null && !request.getParameter("depositId").equals("")){
					depositId		=	request.getParameter("depositId");
				}
				if(request.getParameter("depositModeId")!=null && !request.getParameter("depositModeId").equals("")){
					depositModeId		=	request.getParameter("depositModeId");
				}
				if(request.getParameter("printCount")!=null && !request.getParameter("printCount").equals("")){
					printCount		=	Integer.parseInt(request.getParameter("printCount"));
				}
				
					rectId	=	dao.depositBillReprint(patientId,depositId,printCount+1,depositModeId,request);
					if(rectId!=null && !rectId.equals("")){
						dao.updatePrintCount(depositId,printCount+1);
						request.setAttribute("receiptId", rectId);
					}
				
			
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("success");
		}
		
		//Added by srikar for deposite re-prints
		public ActionForward billReprint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
			
			try{
				String receiptId	=	"";
				
				String rectId		=	"";
				Integer printCount	=	0;
				
				if(request.getParameter("receiptId")!=null && !request.getParameter("receiptId").equals("")){
					receiptId		=	request.getParameter("receiptId");
				}
				if(request.getParameter("printCount")!=null && !request.getParameter("printCount").equals("")){
					printCount		=	Integer.parseInt(request.getParameter("printCount"));
				}
			//SplDepModeTbl bean		=	(SplDepModeTbl)util.getObjectWithTwoConditions("SplDepModeTbl", "splDepModeId", receiptId,"", "");
				SplDepHeaderTbl bean1		=	(SplDepHeaderTbl)util.getObjectWithTwoConditions("SplDepHeaderTbl", "splDepHeaderId", receiptId,"", "");
				rectId = dao.OtherReprint(bean1,printCount+1,request);
				if(rectId!=null && !rectId.equals("")){
				dao.updatePrintCountfordepositreprint(receiptId,bean1,printCount+1);
				request.setAttribute("receiptId", rectId);
				}
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("success");
		}
		
		     //Added by srikar for Refun deposite re-prints
	public ActionForward DepositerefundbillReprint(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
					
					try{
						String receiptId	=	"";
						String rectId		=	"";
						Integer printCount	=	0;
						
						if(request.getParameter("receiptId")!=null && !request.getParameter("receiptId").equals("")){
							receiptId		=	request.getParameter("receiptId");
						}
						if(request.getParameter("printCount")!=null && !request.getParameter("printCount").equals("")){
							printCount		=	Integer.parseInt(request.getParameter("printCount"));
						}
						DepositRefundDetailsTbl  beanM		=	(DepositRefundDetailsTbl)util.getObjectWithTwoConditions("DepositRefundDetailsTbl", "multiModeRefundId", receiptId,"", "");
						rectId = dao.DepositerefundReprint(beanM,printCount+1,request);
						request.setAttribute("receiptId", rectId);
					}catch(Exception e){
						util.printStackTraceMessage(e);
						log.error(e);
					}
					return mapping.findForward("success");
				}
				
		
}