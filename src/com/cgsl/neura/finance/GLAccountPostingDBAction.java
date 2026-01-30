
package com.cgsl.neura.finance;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Hashtable;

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
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterDocumentTypeTbl;
import com.cgsl.neura.bean.MasterGlAccountTbl;
import com.cgsl.neura.bean.MasterGroupTbl;
import com.cgsl.neura.bean.MasterTransactionTypesTbl;
import com.cgsl.neura.bean.TransactionHeaderTbl;
import com.cgsl.neura.bean.TransactionItemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes"})

public class GLAccountPostingDBAction extends DispatchAction {
	GLAccountPostingDAO dao     			=   new GLAccountPostingDAO();
	Utility	util							=	Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(GLAccountPostingDBAction.class);
	
	/**
	 * To Save GL Account Posting
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward saveGLAccountPosting(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		
		try {
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				TransactionHeaderTbl bean		=	(TransactionHeaderTbl)form;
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
				SimpleDateFormat sdf			=	new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat sdfDB			=	new SimpleDateFormat("yyyy-MMM-dd");
				if(request.getParameter("postDate") != null && request.getParameter("postDate") != "") {
					bean.setPostingDate(sdf.parse(request.getParameter("postDate")));
				}
				// for checking OPEN/CLOSE POsting periods
				int totRows						=	0;
				if(!request.getParameter("glTblLength").equals("")) {
					totRows						=	Integer.parseInt(request.getParameter("glTblLength"));
				}
				int size						=	0;
				for(int j=1;j<=totRows;j++) {
					if(request.getParameter("glAccount"+j) != null && request.getParameter("glAccount"+j) != "") {
						MasterGlAccountTbl	gl	= 	new MasterGlAccountTbl();
						gl						=	(MasterGlAccountTbl)util.getObject("MasterGlAccountTbl", "glAccountId",  "",0, Long.parseLong(request.getParameter("glAccount"+j)));
						ArrayList fiscalList	=	util.getOpenClosePeriodStatus(user,gl.getMasterAccountTypeTbl().getAccountTypeId(),sdfDB.format(sdf.parse(request.getParameter("postDate"))));
						if(fiscalList != null && fiscalList.size()>0) {
							size				=	size+1;
						} else {
							request.setAttribute("status", "Posting Period Closed for "+gl.getMasterAccountTypeTbl().getAccountTypeDesc());
							break;
						}
					}
				}
				if(totRows == size) {
					MasterGroupTbl grp				=	new MasterGroupTbl();
					Hashtable ht1					= 	util.getGroupFromServiceEntity(user.getMasterServiceEntityTbl().getServiceEntityId());
					ArrayList listOfIds1 			=	(ArrayList)ht1.get("Ids");
					Integer gid						=	0; 
					for(int i=0;i<listOfIds1.size();i++) {
						gid 						= 	Integer.parseInt(listOfIds1.get(i).toString());
					}
					grp.setGroupId(gid);
					bean.setMasterGroupTbl(grp);
					ChartOfAccountsTbl chart		=	new ChartOfAccountsTbl();
					Hashtable ht					= 	util.getGeneralLedgerDesc(user.getMasterServiceEntityTbl().getServiceEntityId());
					ArrayList listOfIds 			=	(ArrayList)ht.get("Ids");
					Integer cid						=	0; 
					for(int i=0;i<listOfIds.size();i++) {
						cid 						= 	Integer.parseInt(listOfIds.get(i).toString());
					}
					chart.setChartOfAccountsId(cid);
					bean.setChartOfAccountsTbl(chart);
					bean.setMasterServiceEntityTbl(user.getMasterServiceEntityTbl());
					bean.setMasterLocationTbl(user.getMasterLocationTbl());
					MasterDocumentTypeTbl docType	=	new MasterDocumentTypeTbl();
					MasterTransactionTypesTbl transType	=	new MasterTransactionTypesTbl();
					if(request.getParameter("docType") != null && !request.getParameter("docType").equals("")) {
						docType.setDocumentTypeId(Integer.parseInt(request.getParameter("docType")));
						bean.setMasterDocumentTypeTbl(docType);
						transType.setTransactionTypeId(docType.getDocumentTypeId());
						bean.setMasterTransactionTypesTbl(transType);
					}
					if(request.getParameter("docDate") != null && request.getParameter("docDate") != "") {
						bean.setDocumentDate(sdf.parse(request.getParameter("docDate")));
					}
					if(request.getParameter("fiscalYear") != null && request.getParameter("fiscalYear") != "") {
						bean.setFiscalYear(Integer.parseInt(request.getParameter("fiscalYear")));
					}
					bean.setCaptureFrom(request.getParameter("captureFrom"));
					bean.setMasterCurrencyTbl(user.getMasterServiceEntityTbl().getMasterCurrencyTbl());
					bean.setGeneratedDate(new Date());
					bean.setGeneratedBy(genBy);
					bean.setGeneratedTime(new Date());
					int year 						= 	Calendar.getInstance().get(Calendar.YEAR);
					String id						= 	util.getCurrentRunningNumber(1074,year,user.getMasterServiceEntityTbl().getServiceEntityId());
					if(id != null && !id.equals("")) {
						bean.setDocumentNo(id);
						util.save(bean);
						// Item table
						for(int i=1;i<=totRows;i++) {
							TransactionItemTbl itemBean	=	new TransactionItemTbl();
							itemBean.setLineItemNo(i);
							if(request.getParameter("postingKey"+i) != null && request.getParameter("postingKey"+i) != "") {
								if(request.getParameter("glAccount"+i) != null && request.getParameter("glAccount"+i) != "") {
									if(request.getParameter("amount"+i) != null && request.getParameter("amount"+i) != "") {
										if(request.getParameter("postingKey"+i).equalsIgnoreCase("debit")) {
											itemBean.setDebitPostingKey(request.getParameter("postingKey"+i));
											itemBean.setCreditPostingKey(null);
											MasterGlAccountTbl	debitGL		= 	new MasterGlAccountTbl();
											debitGL.setGlAccountId(Long.parseLong(request.getParameter("glAccount"+i)));
											itemBean.setMasterGlAccountTblByDebitGlAccountId(debitGL);
											itemBean.setMasterGlAccountTblByCreditGlAccountId(null);
											itemBean.setDebitAmount(Double.parseDouble(request.getParameter("amount"+i)));
											itemBean.setCreditAmount(0.00);
										} else {
											itemBean.setDebitPostingKey(null);
											itemBean.setCreditPostingKey(request.getParameter("postingKey"+i));
											MasterGlAccountTbl	creditGL	= 	new MasterGlAccountTbl();
											creditGL.setGlAccountId(Long.parseLong(request.getParameter("glAccount"+i)));
											itemBean.setMasterGlAccountTblByDebitGlAccountId(null);
											itemBean.setMasterGlAccountTblByCreditGlAccountId(creditGL);
											itemBean.setDebitAmount(0.00);
											itemBean.setCreditAmount(Double.parseDouble(request.getParameter("amount"+i)));
										}
									}	
								}
							}
							if(request.getParameter("costCenter"+i) != null && request.getParameter("costCenter"+i) != "") {
								MasterCostCenterTbl cost				=	new MasterCostCenterTbl();
								cost.setCostCenterId(Integer.parseInt(request.getParameter("costCenter"+i)));
								itemBean.setMasterCostCenterTbl(cost);
							}
							itemBean.setTransactionHeaderTbl(bean);	
							itemBean.setMasterProfitCenterTbl(null);
							util.save(itemBean);
						}
						request.setAttribute("status","Document No Successfully Generated with Id : "+id);
						util.updateCurrentRunningNumber(1074,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
					} else {
						request.setAttribute("status","Number Range Not Defined For GlAccountPosting");
					}
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}

}