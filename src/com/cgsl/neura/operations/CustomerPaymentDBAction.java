
package com.cgsl.neura.operations;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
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

import com.cgsl.neura.bean.CustomerPaymentDetailTbl;
import com.cgsl.neura.bean.CustomerPaymentHeaderTbl;
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterCurrencyTbl;
import com.cgsl.neura.bean.MasterGlAccountTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterTransactionTypesTbl;
import com.cgsl.neura.bean.MmfiTransHeaderPostTbl;
import com.cgsl.neura.bean.MmfiTransItemPostTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings("rawtypes")
public class CustomerPaymentDBAction extends DispatchAction  {	
	org.apache.log4j.Logger log		=	Logger.getLogger(PostOutGoingPaymentDBAction.class);
	Utility util					=	Utility.getInstance();
	CustomerPaymentDAO dao			=	new CustomerPaymentDAO();
	public ActionForward post(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session						=	request.getSession(false);
				SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat tsdf					=	new SimpleDateFormat("yyyy-MM-dd");
				UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				CustomerPaymentHeaderTbl bean			=	(CustomerPaymentHeaderTbl)form;
				MasterCostCenterTbl cost				=	null;
				MasterCurrencyTbl curr					=   null;
				MasterServiceEntityTbl ser				=	null;
				MasterGlAccountTbl crGl					=	null;
				MasterGlAccountTbl drGl					=	null;
				if(request.getParameter("costCenter")!=null && !request.getParameter("costCenter").equals("")){
					cost				=	new MasterCostCenterTbl();
					String costCenter[]					=	request.getParameter("costCenter").split("@");
					cost.setCostCenterId(Integer.parseInt(costCenter[0]));					
				}
				bean.setMasterCostCenterTbl(cost);
				if(request.getParameter("currencyId")!=null && !request.getParameter("currencyId").equals("")){
					curr   =	new MasterCurrencyTbl();
					curr.setCurrencyId(Integer.parseInt(request.getParameter("currencyId")));					
				}
				bean.setMasterCurrencyTbl(curr);
				if(request.getParameter("serviceEntityId")!=null && !request.getParameter("serviceEntityId").equals("")){
					ser				=	new MasterServiceEntityTbl();
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntityId")));					
				}
				bean.setMasterServiceEntityTbl(ser);				
				if(request.getParameter("postGLAccountCrID")!=null && !request.getParameter("postGLAccountCrID").equals("")){
					crGl					=	new MasterGlAccountTbl();
					crGl.setGlAccountId(Long.parseLong(request.getParameter("postGLAccountCrID")));					
				}
				bean.setMasterGlAccountTblByCrGlAccountId(crGl);
				if(request.getParameter("postGLAccountDrID")!=null && !request.getParameter("postGLAccountDrID").equals("")){
					drGl					=	new MasterGlAccountTbl();
					drGl.setGlAccountId(Long.parseLong(request.getParameter("postGLAccountDrID")));	
				}
				bean.setMasterGlAccountTblByDrGlAccountId(drGl);
				if(request.getParameter("docDate")!=null && !request.getParameter("docDate").equals("")){
					bean.setDocumentDate(sdf.parse(request.getParameter("docDate")));
				}
				if(request.getParameter("valDate")!=null && !request.getParameter("valDate").equals("")){
					bean.setValueDate(sdf.parse(request.getParameter("valDate")));
				}
				if(request.getParameter("postDate")!=null && !request.getParameter("postDate").equals("")){
					bean.setPostingDate(sdf.parse(request.getParameter("postDate")));
				}
				if(request.getParameter("postAmountDr")!=null && !request.getParameter("postAmountDr").equals("")){
					bean.setDrAmount(Double.parseDouble(request.getParameter("postAmountDr")));
				}
				if(request.getParameter("postTaxDr")!=null && !request.getParameter("postTaxDr").equals("")){
					bean.setDrTax(Double.parseDouble(request.getParameter("postTaxDr")));
				}
				if(request.getParameter("postTextDr")!=null && !request.getParameter("postTextDr").equals("")){
					bean.setDrText(request.getParameter("postTextDr"));
				}
				if(request.getParameter("postAmountCr")!=null && !request.getParameter("postAmountCr").equals("")){
					bean.setCrAmount(Double.parseDouble(request.getParameter("postAmountCr")));
				}
				if(request.getParameter("postTaxCr")!=null && !request.getParameter("postTaxCr").equals("")){
					bean.setCrTax(Double.parseDouble(request.getParameter("postTaxCr")));
				}
				if(request.getParameter("postTextCr")!=null && !request.getParameter("postTextCr").equals("")){
					bean.setCrText(request.getParameter("postTextCr"));
				}
				if(request.getParameter("totalPay")!=null && !request.getParameter("totalPay").equals("")){
					bean.setCrAmount(Double.parseDouble(request.getParameter("totalPay")));
				}
				MasterTransactionTypesTbl trType	=	null;
				if(request.getParameter("transactionTypeID")!=null && !request.getParameter("transactionTypeID").equals("")){
					trType	=	new MasterTransactionTypesTbl();
					trType.setTransactionTypeId(Integer.parseInt(request.getParameter("transactionTypeID")));
				}
				bean.setMasterTransactionTypesTbl(trType);
				bean.setGeneratedDate(new Date());
				bean.setGeneratedBy(user.getUserName());
				bean.setGeneratedTime(new Date());
				boolean saveFlag						=	false;
				boolean saveLineFlag					=	false;
				MasterGlAccountTbl glAc					=	new MasterGlAccountTbl();
				glAc									=	(MasterGlAccountTbl)util.getObject("MasterGlAccountTbl", "glAccountId","",0,drGl.getGlAccountId());
				ArrayList fiscalList					=	util.getOpenClosePeriodStatus(user,glAc.getMasterAccountTypeTbl().getAccountTypeId(),tsdf.format(bean.getPostingDate()));
				if(fiscalList!=null && fiscalList.size()>0){
			 		int period							=	0;
					int pyear							=	0;
					Iterator itf						=	fiscalList.iterator();
					while(itf.hasNext()){
						Object[] obj					=	(Object[])itf.next();
						period							=	Integer.parseInt(obj[0].toString());
						pyear							=	Integer.parseInt(obj[1].toString());
					}
					String id							=	"";
					int year 							= 	Calendar.getInstance().get(Calendar.YEAR);
					int length							=	0;
					if(request.getParameter("postDetailTableLen")!=null){
						length							=	Integer.parseInt(request.getParameter("postDetailTableLen"));
					}
					if(length!=0){
						id								=	util.getCurrentRunningNumber(2177, year, user.getMasterServiceEntityTbl().getServiceEntityId());
						if(id!=null && !id.equals("")){
							bean.setPeriod(period);
							bean.setFiscalYear(pyear);
							bean.setCustomerPaymentId(id);
							saveFlag					=	util.save(bean);
							if(saveFlag){
								util.updateCurrentRunningNumber(2177, year, user.getMasterServiceEntityTbl().getServiceEntityId(), id);
								MmfiTransHeaderPostTbl  mtp    =   new MmfiTransHeaderPostTbl();
								mtp.setDocumentId(id);														
								mtp.setDocumentDate(bean.getDocumentDate());
								mtp.setPostingDate(bean.getPostingDate());
								mtp.setPeriod(bean.getPeriod());
								mtp.setFiscalYear(bean.getFiscalYear());									
								mtp.setMasterCurrencyTbl(curr);									
								mtp.setMasterServiceEntityTbl(ser);														
								mtp.setGeneratedBy(user.getUserName());
								mtp.setGeneratedDate(new Date());
								util.save(mtp);	
								for(int loop=1;loop<=length;loop++){
									if(request.getParameter("check"+loop)!=null){
										CustomerPaymentDetailTbl line		=	new CustomerPaymentDetailTbl();
										line.setCustomerPaymentHeaderTbl(bean);
										if(request.getParameter("invoiceID"+loop)!=null && !request.getParameter("invoiceID"+loop).equals("")){
											line.setDocumentId(request.getParameter("invoiceID"+loop));
										}
										if(request.getParameter("payAmount"+loop)!=null && !request.getParameter("payAmount"+loop).equals("")){
											line.setAmount(Double.parseDouble(request.getParameter("payAmount"+loop)));
										}
										line.setGeneratedDate(new Date());
										line.setGeneratedTime(new Date());
										line.setGeneratedBy(user.getUserName());
										saveLineFlag	=	util.save(line);
										MmfiTransItemPostTbl  mItem    =   new MmfiTransItemPostTbl();
										/*** -------------- setting values to mmfiTransaction posting table -------------- */											
																																	
										mItem.setMmfiTransHeaderPostTbl(mtp);
										mItem.setPostingKey(request.getParameter("postingKey"+loop));
										MasterGlAccountTbl  glacc = null;
										mItem.setMasterGlAccountTbl(glacc);												
										mItem.setAmount(Double.parseDouble(request.getParameter("payAmount"+loop)));
										mItem.setGeneratedBy(user.getUserName());
										mItem.setGeneratedDate(new Date());
										mItem.setMasterServiceEntityTbl(ser);
										mItem.setMasterCurrencyTbl(curr);
										mItem.setMasterCostCenterTbl(cost);																								
										util.save(mItem);
										if(saveLineFlag){
											 util.genericUpdate("AccountReceivableTbl", "clearanceFlag", "1", "", "", "documentNo", line.getDocumentId());
										}
									}
								}
							}
							if(saveFlag && saveLineFlag){
								request.setAttribute("status","Document ID "+bean.getCustomerPaymentId()+" Succesfully Saved!");
							}else{
								request.setAttribute("status","Vendor Payment Failed");
							}
						}else{
							request.setAttribute("status","Failed to generate ID for Vendor Payment");
						}
					}else{
						request.setAttribute("status","Please Check the line items to save");
					}
				}else{
					request.setAttribute("status","Posting period closed");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}
}