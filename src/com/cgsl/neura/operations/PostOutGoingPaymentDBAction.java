
package com.cgsl.neura.operations;


import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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

import com.cgsl.neura.bean.ChartOfAccountsTbl;
import com.cgsl.neura.bean.IncomingInvoiceHeaderTbl;
import com.cgsl.neura.bean.InvoicePaymentDetailTbl;
import com.cgsl.neura.bean.InvoicePaymentHeaderTbl;
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterCurrencyTbl;
import com.cgsl.neura.bean.MasterGlAccountTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterTransactionTypesTbl;
import com.cgsl.neura.bean.MmfiTransactionPostingTbl;
import com.cgsl.neura.bean.SeGroupAssignmentTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings("rawtypes")
public class PostOutGoingPaymentDBAction extends DispatchAction{	
	org.apache.log4j.Logger log						=	Logger.getLogger(PostOutGoingPaymentDBAction.class);
	Utility util									=	Utility.getInstance();
	PostOutGoingPaymentDAO dao						=	new PostOutGoingPaymentDAO();
	public ActionForward post(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session						=	request.getSession(false);
				SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat tsdf					=	new SimpleDateFormat("yyyy-MM-dd");
				InvoicePaymentHeaderTbl bean			=	(InvoicePaymentHeaderTbl)form;
				MasterCostCenterTbl cost				=	new MasterCostCenterTbl();
				MasterCurrencyTbl curr					=	new MasterCurrencyTbl();
				MasterServiceEntityTbl ser				=	new MasterServiceEntityTbl();
				MasterGlAccountTbl crGl					=	new MasterGlAccountTbl();
				MasterGlAccountTbl drGl					=	new MasterGlAccountTbl();
				UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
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
				if(request.getParameter("costCenter")!=null && !request.getParameter("costCenter").equals("")){
					String costCenter[]					=	request.getParameter("costCenter").split("@");
					cost.setCostCenterId(Integer.parseInt(costCenter[0]));
					bean.setMasterCostCenterTbl(cost);
				}
				if(request.getParameter("currencyID")!=null && !request.getParameter("currencyID").equals("")){
					curr.setCurrencyId(Integer.parseInt(request.getParameter("currencyID")));
					bean.setMasterCurrencyTbl(curr);
				}
				
				if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					bean.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("postGLAccountCrID")!=null && !request.getParameter("postGLAccountCrID").equals("")){
					crGl.setGlAccountId(Long.parseLong(request.getParameter("postGLAccountCrID")));
					bean.setMasterGlAccountTblByCrGlAccountId(crGl);
				}
				if(request.getParameter("postGLAccountDrID")!=null && !request.getParameter("postGLAccountDrID").equals("")){
					drGl.setGlAccountId(Long.parseLong(request.getParameter("postGLAccountDrID")));
					bean.setMasterGlAccountTblByDrGlAccountId(drGl);
				}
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
				bean.setTransactionType(request.getParameter("transactionTypeID"));
				bean.setGeneratedDate(new Date());
				bean.setGeneratedBy(genBy);
				bean.setGeneratedTime(new Date());
				boolean saveFlag						=	false;
				boolean saveLineFlag					=	false;
				boolean updateInvoiceFlag				=	false;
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
						id								=	util.getCurrentRunningNumber(1072, year, user.getMasterServiceEntityTbl().getServiceEntityId());
						if(id!=null && !id.equals("")){
							bean.setPeriod(period);
							bean.setFiscalYear(pyear);
							bean.setInvoicePaymentId(id);
							saveFlag					=	util.save(bean);
							if(saveFlag){
								util.updateCurrentRunningNumber(1072, year, user.getMasterServiceEntityTbl().getServiceEntityId(), id);
								for(int loop=1;loop<=length;loop++){
									if(request.getParameter("check"+loop)!=null){
										InvoicePaymentDetailTbl line		=	new InvoicePaymentDetailTbl();
										IncomingInvoiceHeaderTbl invHead	=	new IncomingInvoiceHeaderTbl();
										line.setInvoicePaymentHeaderTbl(bean);
										invHead.setIncomingInvoiceId(request.getParameter("invoiceID"+loop));
										line.setIncomingInvoiceHeaderTbl(invHead);
										line.setAmount(Double.parseDouble(request.getParameter("payAmount"+loop)));
										line.setGeneratedDate(new Date());
										line.setGeneratedTime(new Date());
										line.setGeneratedBy(genBy);
										saveLineFlag	=	util.save(line);
										if(saveLineFlag){
											updateInvoiceFlag	=	dao.updateInvoiceHeaderAmountline(line);
										}
									}
								}
								// 	Saving in MMFI Transaction table
								ChartOfAccountsTbl chart		=	new ChartOfAccountsTbl();
								MmfiTransactionPostingTbl post	=	new MmfiTransactionPostingTbl();
								MasterTransactionTypesTbl tran	=	new MasterTransactionTypesTbl();
								SeGroupAssignmentTbl seGroupBean=	new SeGroupAssignmentTbl();
								seGroupBean						=	(SeGroupAssignmentTbl)util.getObject("SeGroupAssignmentTbl","masterServiceEntityTbl.serviceEntityId","",user.getMasterServiceEntityTbl().getServiceEntityId(),0);
								post.setMasterServiceEntityTbl(user.getMasterServiceEntityTbl());
								post.setMasterLocationTbl(user.getMasterLocationTbl());
								tran.setTransactionTypeId(1072);
								post.setMasterTransactionTypesTbl(tran);
								Hashtable ht					= 	util.getGeneralLedgerDesc(post.getMasterServiceEntityTbl().getServiceEntityId());
								ArrayList listOfIds 			=	(ArrayList)ht.get("Ids");
								Integer cid						=	0; 
								for(int i=0;i<listOfIds.size();i++) {
									cid 						= 	Integer.parseInt(listOfIds.get(i).toString());
								}
								chart.setChartOfAccountsId(cid);
								post.setMasterGroupTbl(seGroupBean.getMasterGroupTbl());
								post.setChartOfAccountsTbl(chart);
								post.setMasterGlAccountTblByCreditGlAccountId(bean.getMasterGlAccountTblByCrGlAccountId());
								post.setMasterGlAccountTblByDebitGlAccountId(bean.getMasterGlAccountTblByDrGlAccountId());
								post.setDocumentId(bean.getInvoicePaymentId());
								post.setCreditPostingKey("credit");
								post.setCreditAmount(bean.getCrAmount());
								post.setDebitPostingKey("debit");
								post.setDebitAmount(bean.getDrAmount());
								post.setGeneratedDate(new Date());
								post.setGeneratedBy(genBy);
								post.setPostingDate(bean.getPostingDate());
								post.setDocumentDate(bean.getDocumentDate());
								post.setPeriod(period);
								post.setFiscalYear(pyear);
								post.setMasterCurrencyTbl(bean.getMasterCurrencyTbl());
								util.save(post);
							}
							if(saveFlag && saveLineFlag && updateInvoiceFlag){
								request.setAttribute("status","Document ID "+bean.getInvoicePaymentId()+" Succesfully Saved!");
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
			log.error(e);
			request.setAttribute("status","Transaction Failed");
		}
		return mapping.findForward("success");
	}
}