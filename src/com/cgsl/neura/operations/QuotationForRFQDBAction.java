package com.cgsl.neura.operations;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterUomTbl;
import com.cgsl.neura.bean.RequestForQuotationItemTbl;
import com.cgsl.neura.bean.RequestForQuotationTbl;
import com.cgsl.neura.bean.RfqQuotationConditionTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings("rawtypes")
public class QuotationForRFQDBAction  extends DispatchAction  {
	org.apache.log4j.Logger log				=	Logger.getLogger(QuotationForRFQDBAction.class);
	QuotationDAO  dao                       =   new QuotationDAO();
	Utility util 							= 	Utility.getInstance();
	
	public ActionForward fetchQuotation(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			  	String rfqId				 =	"";
				RequestForQuotationTbl pbean =  new RequestForQuotationTbl(); 
				@SuppressWarnings("unused")
				ArrayList headList 			 =	new ArrayList();
				ArrayList itemList 			 =	new ArrayList();
				if(request.getParameter("rfqId")!=null && !request.getParameter("rfqId").equalsIgnoreCase("")){
					 rfqId 					 =	request.getParameter("rfqId");
					 pbean.setRfqId(request.getParameter("rfqId"));
					 pbean                    = dao. getRequestForQuotaionTbl(rfqId);
					 request.setAttribute("pbean",pbean);
				}
				if(!rfqId.equalsIgnoreCase("")){
					itemList                 = dao.rfqForDisplay(rfqId);
				}
				if(itemList.size()>0){
					request.setAttribute("itemList", itemList);
				}else{
					request.setAttribute("Message","Record Not Found");
				}
		  }catch (Exception e) {
			  util.printStackTraceMessage(e);
			  log.error(e);
		  }	
		    request.setAttribute("abc","abc");
			return mapping.findForward("success");
		}
	

	//To save the Quotation details....
	public ActionForward saveQuotation(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session 					= 	request.getSession(false);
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
					 int length					=	0;
					 RequestForQuotationTbl bean=   new RequestForQuotationTbl(); 
					 MasterStoreTbl    mst      =   new MasterStoreTbl();
					 if(request.getParameter("listSize")!=null){
						  length				 =	Integer.parseInt(request.getParameter("listSize"));
					 }
					 for(int i=1;i<=length;i++){
						 	RequestForQuotationItemTbl reqBean	=	new RequestForQuotationItemTbl();
							if(request.getParameter("line"+i)!=null){
									if(request.getParameter("rfqId")!=null && !request.getParameter("rfqId").equalsIgnoreCase("")){
										bean.setRfqId(request.getParameter("rfqId"));
										reqBean.setRequestForQuotationTbl(bean);
									}
									if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equalsIgnoreCase("")){
										reqBean.setQuantity(Integer.parseInt(request.getParameter("quantity"+i)));
									}
									if(request.getParameter("delDate"+i)!=null && !request.getParameter("delDate"+i).equalsIgnoreCase("")){
										reqBean.setDeliveryDate(util.convertStringToDateFormat(request.getParameter("delDate"+i).trim()));
									}
									if(request.getParameter("price"+i)!=null && !request.getParameter("price"+i).equalsIgnoreCase("")){
										reqBean.setPrice(Double.parseDouble(request.getParameter("price"+i)));
									}
									if(request.getParameter("lineNo"+i)!=null && !request.getParameter("lineNo"+i).equalsIgnoreCase("")){
										reqBean.setLineItemNo(Integer.parseInt(request.getParameter("lineNo"+i)));
									}
									if(request.getParameter("store"+i)!=null && !request.getParameter("store"+i).equalsIgnoreCase("")){
										mst.setStoreId(Integer.parseInt(request.getParameter("store"+i)));
										reqBean.setMasterStoreTbl(mst);
									}
									dao.updateQuotaiton(reqBean);
									
							}	
							int totRows 						=	0;
							if(request.getParameter("tablelength"+i)!=null &&   !request.getParameter("tablelength"+i).equals("")){
								totRows							=	Integer.parseInt(request.getParameter("tablelength"+i));
							}
							RequestForQuotationTbl rfqh		    =	new RequestForQuotationTbl();	
							MasterUomTbl              mut       =	new MasterUomTbl();
							for (int j = 1; j<=totRows; j++) {
								if(request.getParameter("txtRow1"+i+j)!=null){
									if(!request.getParameter("condQuantity"+i+j).equals("") && !request.getParameter("amount"+i+j).equals("") ){
								    RfqQuotationConditionTbl rfc =	new RfqQuotationConditionTbl();
								    if(request.getParameter("rfqId")!=null && !request.getParameter("rfqId").equalsIgnoreCase("")){
								    	rfqh.setRfqId(request.getParameter("rfqId"));
								    	rfc.setRequestForQuotationTbl(rfqh);
									}
								    if(request.getParameter("lineNo"+i)!=null && !request.getParameter("lineNo"+i).equalsIgnoreCase("")){
										rfc.setLineItemNo(Integer.parseInt(request.getParameter("lineNo"+i)));
									}
								    if(request.getParameter("condQuantity"+i+j)!=null && !request.getParameter("condQuantity"+i+j).equalsIgnoreCase("")){
										rfc.setQuantity(Integer.parseInt(request.getParameter("condQuantity"+i+j)));
									}
								    if(request.getParameter("hcondUnitOfMeasID"+i+1)!=null && !request.getParameter("hcondUnitOfMeasID"+i+1).equalsIgnoreCase("")){
										mut.setUomId(Integer.parseInt(request.getParameter("hcondUnitOfMeasID"+i+1)));
										rfc.setMasterUomTblByUomId(mut);
								    }
								    if(request.getParameter("amount"+i+j)!=null && !request.getParameter("amount"+i+j).equalsIgnoreCase("")){
										rfc.setAmount(Double.parseDouble(request.getParameter("amount"+i+j)));
									}
								    rfc.setUnit("INR");
								    rfc.setPer("1");
								    rfc.setIsUpdate(true);
								    if(request.getParameter("valFromDate"+i+1)!=null && !request.getParameter("valFromDate"+i+1).equalsIgnoreCase("")){
								    	rfc.setValidFromDate(util.convertStringToDateFormat (request.getParameter("valFromDate"+i+1)));
									}
								    if(request.getParameter("valToDate"+i+1)!=null && !request.getParameter("valToDate"+i+1).equalsIgnoreCase("")){
								    	rfc.setValidToDate(util.convertStringToDateFormat (request.getParameter("valToDate"+i+1)));
									}
								    if(request.getParameter("hcondUnitOfMeasID"+i+j)!=null && !request.getParameter("hcondUnitOfMeasID"+i+j).equalsIgnoreCase("")){
									    mut.setUomId(Integer.parseInt(request.getParameter("hcondUnitOfMeasID"+i+j)));
									    rfc.setMasterUomTblByUomId1(mut);
									}
								    if(request.getParameter("rfqId")!=null && !request.getParameter("rfqId").equalsIgnoreCase("")){
								    	rfc.setGeneratedBy(genBy);
								    	util.save(rfc);
								     }
									}
								}
							}		
					 }
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			} 
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		request.setAttribute("Message","Condition for RFQ ID "+request.getParameter("rfqId")+" Successfully Saved");
		return mapping.findForward("success");
	}
	
	public ActionForward displayQuotation(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			try{
				ArrayList itemList 			=	new ArrayList();
				ArrayList condList			=	new ArrayList();
				ArrayList list 				=	new ArrayList();
				String rfqId				=	"";
				RequestForQuotationTbl pbean =  new RequestForQuotationTbl(); 
				if(request.getParameter("rfqId")!=null && !request.getParameter("rfqId").equalsIgnoreCase("")){
					 rfqId 					=	request.getParameter("rfqId");
					 pbean.setRfqId(request.getParameter("rfqId"));
				}
				list						=	dao.validRFQ(rfqId);
				 if(list.size() > 0){
					pbean                  =	 dao. getRequestForQuotaionTbl(rfqId);
					request.setAttribute("pbean",pbean);
					itemList                 = dao.rfqForDisplay(rfqId);
					condList				 = dao.quotationDisplayCondition(rfqId);
					if(itemList.size()>0){
						request.setAttribute("itemList", itemList);
						request.setAttribute("condList", condList);
						request.setAttribute("abc","abc");	
					} else {
						request.setAttribute("Message","Record Not Found");
					}
				} else {
					 request.setAttribute("Message","RFQ Number is Not Valid");
				}								
			}catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return mapping.findForward("success");
	 }
	
  public ActionForward updateQuotation(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	  try{
		  TokenProcessor tp		=	TokenProcessor.getInstance();
		  if(tp.isTokenValid(request,true)) {
			  HttpSession session 					= 	request.getSession(false);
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
			  	int length									=	0;
			  	RequestForQuotationTbl bean 				=	new RequestForQuotationTbl();
			  	MasterStoreTbl   mst    					=	new MasterStoreTbl();
			  	MasterUomTbl mut        					=	new MasterUomTbl();
			  	if(request.getParameter("listSize")!=null){
					  length								=	Integer.parseInt(request.getParameter("listSize"));
				}
			  	for(int i=1;i<=length;i++)
			  	{
			  		RequestForQuotationItemTbl reqBean		=	new RequestForQuotationItemTbl();
			  		if(request.getParameter("line"+i)!=null){
						if(request.getParameter("rfq")!=null && !request.getParameter("rfq").equalsIgnoreCase("")){
						    bean.setRfqId(request.getParameter("rfq"));
						    reqBean.setRequestForQuotationTbl(bean);
						 }
						 if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equalsIgnoreCase("")){
						    reqBean.setQuantity(Integer.parseInt(request.getParameter("quantity"+i)));
						 }
						 if(request.getParameter("delDate"+i)!=null && !request.getParameter("delDate"+i).equalsIgnoreCase("")){
						    reqBean.setDeliveryDate(util.convertStringToDateFormat(request.getParameter("delDate"+i)));
						 }
						 if(request.getParameter("price"+i)!=null && !request.getParameter("price"+i).equalsIgnoreCase("")){
						   	reqBean.setPrice(Double.parseDouble(request.getParameter("price"+i)));
						 }
						 if(request.getParameter("lineNo"+i)!=null && !request.getParameter("lineNo"+i).equalsIgnoreCase("")){
						    reqBean.setLineItemNo(Integer.parseInt(request.getParameter("lineNo"+i)));
						 }
						 if(request.getParameter("store"+i)!=null && !request.getParameter("store"+i).equalsIgnoreCase("")){
						    mst.setStoreId(Integer.parseInt(request.getParameter("store"+i)));
						    reqBean.setMasterStoreTbl(mst);
						 }
						 dao.upateQuotationItem(reqBean);
					  }
					  int totRows 	 	 =	0;
					  if(!request.getParameter("tablelength"+i).equals("")){
						  totRows	  	  =	Integer.parseInt(request.getParameter("tablelength"+i));
						  System.out.print("Conditon leng "+i+"is  "+totRows);
					  }
					  for (int j = 1; j<=totRows; j++) {
						  if(request.getParameter("condline"+i+j)!=null){
							  if(!request.getParameter("condQuantity"+i+j).equals("") && !request.getParameter("amount"+i+j).equals("") ){
										  RfqQuotationConditionTbl rfq=new RfqQuotationConditionTbl();
										  if(request.getParameter("rfq")!=null && !request.getParameter("rfq").equals("")){
											  bean.setRfqId(request.getParameter("rfq"));
											  rfq.setRequestForQuotationTbl(bean);
										  }
										  if(request.getParameter("lineNo"+i)!=null && !request.getParameter("lineNo"+i).equals("")){
											  rfq.setLineItemNo(Integer.parseInt(request.getParameter("lineNo"+i)));
										  }
										  if(request.getParameter("rfqConditionId"+i+j)!=null && !request.getParameter("rfqConditionId"+i+j).equals("")){
											  rfq.setRfqCondId(Integer.parseInt(request.getParameter("rfqConditionId"+i+j)));
										  }
										  if(request.getParameter("condQuantity"+i+j)!=null && !request.getParameter("condQuantity"+i+j).equals("")){
											  rfq.setQuantity(Integer.parseInt(request.getParameter("condQuantity"+i+j)));
										  }
										  if(request.getParameter("condUnitOfMeas"+i+1)!=null && !request.getParameter("condUnitOfMeas"+i+1).equals("")){
											  mut.setUomId(Integer.parseInt(request.getParameter("condUnitOfMeas"+i+1)));
											  rfq.setMasterUomTblByUomId(mut);
											  rfq.setMasterUomTblByUomId1(mut);
										  }
										  if(request.getParameter("amount"+i+j)!=null && !request.getParameter("amount"+i+j).equals("")){
											  rfq.setAmount(Double.parseDouble(request.getParameter("amount"+i+j)));
										  }
										  if(request.getParameter("valFromDate"+i+1)!=null && !request.getParameter("valFromDate"+i+1).equals("")){
											  rfq.setValidFromDate(util.convertStringToDateFormat(request.getParameter("valFromDate"+i+1).trim()));
										  }
										  if(request.getParameter("valToDate"+i+1)!=null && !request.getParameter("valToDate"+i+1).equals("")){
											  rfq.setValidToDate(util.convertStringToDateFormat(request.getParameter("valToDate"+i+1).trim()));
										  }
										  rfq.setIsUpdate(true);
										  rfq.setGeneratedBy(genBy);
										  if(rfq.getRfqCondId()==null){
											  rfq.setIsUpdate(false);
											  rfq.setPer("1");
											  rfq.setUnit("INR");
											  util.save(rfq);
										  }else{
											  dao.updateQuotationCondition(rfq);
										  }
							  		}else{
										  RfqQuotationConditionTbl rfq=new RfqQuotationConditionTbl();
										  if(request.getParameter("rfq")!=null && !request.getParameter("rfq").equals("")){
											  bean.setRfqId(request.getParameter("rfq"));
											  rfq.setRequestForQuotationTbl(bean);
										  }
										  if(request.getParameter("lineNo"+i)!=null && !request.getParameter("lineNo"+i).equals("")){
											  rfq.setLineItemNo(Integer.parseInt(request.getParameter("lineNo"+i)));
										  }
										  if(request.getParameter("rfqConditionId"+i+j)!=null && !request.getParameter("rfqConditionId"+i+j).equals("")){
											  rfq.setRfqCondId(Integer.parseInt(request.getParameter("rfqConditionId"+i+j)));
										  }
										  if(request.getParameter("condQuantity"+i+j)!=null && !request.getParameter("condQuantity"+i+j).equals("")){
											  rfq.setQuantity(Integer.parseInt(request.getParameter("condQuantity"+i+j)));
										  }
										  if(request.getParameter("condUnitOfMeas"+i+1)!=null && !request.getParameter("condUnitOfMeas"+i+1).equals("")){
											  mut.setUomId(Integer.parseInt(request.getParameter("condUnitOfMeas"+i+1)));
											  rfq.setMasterUomTblByUomId(mut);
											  rfq.setMasterUomTblByUomId1(mut);
										  }
										  if(request.getParameter("amount"+i+j)!=null && !request.getParameter("amount"+i+j).equals("")){
											  rfq.setAmount(Double.parseDouble(request.getParameter("amount"+i+j)));
										  }
										  if(request.getParameter("amount"+i+j)!=null && !request.getParameter("amount"+i+j).equals("")){
											  rfq.setAmount(Double.parseDouble(request.getParameter("amount"+i+j)));
										  }
										  if(request.getParameter("valFromDate"+i+1)!=null && !request.getParameter("valFromDate"+i+1).equals("")){
											  rfq.setValidFromDate(util.convertStringToDateFormat(request.getParameter("valFromDate"+i+1).trim()));
										  }
										  if(request.getParameter("valToDate"+i+1)!=null && !request.getParameter("valToDate"+i+1).equals("")){
											  rfq.setValidToDate(util.convertStringToDateFormat(request.getParameter("valToDate"+i+1).trim()));
										  }
										  rfq.setIsUpdate(false);
										  if(rfq.getRfqCondId()==null){
											  rfq.setIsUpdate(false);
											  rfq.setPer("1");
											  rfq.setUnit("INR");
											  util.save(rfq);
										  }else{
											  dao.updateQuotationCondition(rfq);
										  }
							  	 	   }
						  	 }else{
									RfqQuotationConditionTbl rfq=new RfqQuotationConditionTbl();
									if(request.getParameter("rfq")!=null && !request.getParameter("rfq").equals("")){
										  bean.setRfqId(request.getParameter("rfq"));
										  rfq.setRequestForQuotationTbl(bean);
									}
									if(request.getParameter("lineNo"+i)!=null && !request.getParameter("lineNo"+i).equals("")){
										  rfq.setLineItemNo(Integer.parseInt(request.getParameter("lineNo"+i)));
									}
									if(request.getParameter("rfqConditionId"+i+j)!=null && !request.getParameter("rfqConditionId"+i+j).equals("")){
										  rfq.setRfqCondId(Integer.parseInt(request.getParameter("rfqConditionId"+i+j)));
									}
									if(request.getParameter("condUnitOfMeas"+i+1)!=null && !request.getParameter("condUnitOfMeas"+i+1).equals("")){
										  mut.setUomId(Integer.parseInt(request.getParameter("condUnitOfMeas"+i+1)));
										  rfq.setMasterUomTblByUomId(mut);
										  rfq.setMasterUomTblByUomId1(mut);
									}
									if(request.getParameter("amount"+i+j)!=null && !request.getParameter("amount"+i+j).equals("")){
										  rfq.setAmount(Double.parseDouble(request.getParameter("amount"+i+j)));
									}
									if(request.getParameter("valFromDate"+i+1)!=null && !request.getParameter("valFromDate"+i+1).equals("")){
										  rfq.setValidFromDate(util.convertStringToDateFormat(request.getParameter("valFromDate"+i+1).trim()));
									}
									if(request.getParameter("valToDate"+i+1)!=null && !request.getParameter("valToDate"+i+1).equals("")){
										  rfq.setValidToDate(util.convertStringToDateFormat(request.getParameter("valToDate"+i+1).trim()));
									}
									rfq.setIsUpdate(false);
									 if(rfq.getRfqCondId()==null){
										  rfq.setIsUpdate(false);
										  rfq.setPer("1");
										  rfq.setUnit("INR");
										  if(request.getParameter("condline"+i+j)!=null){
											  util.save(rfq);
										  }
									  }else{
										  if(request.getParameter("condline"+i+j)!=null){
											  dao.updateQuotationCondition(rfq);
										  }
									  }
						  	 }
					  }
			  	}   
		  }else{
			  request.setAttribute("status","resubmit");
			  return mapping.findForward("reSubmit");
		  }
	  }catch (Exception e) {
		  util.printStackTraceMessage(e);
			log.error(e);
	  }
	  request.setAttribute("Message","Condition for RFQ ID "+request.getParameter("rfqId")+" Successfully updated");
	  return mapping.findForward("success");
  }	 
}				    
