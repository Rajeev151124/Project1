package com.cgsl.neura.inventory;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Session;

import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.StockReturnHeaderTbl;
import com.cgsl.neura.bean.StockReturnItemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked"})
public class StockReturnDBAction extends DispatchAction {
	StockReturnDAO  dao  		= 	new  StockReturnDAO();
	Utility	util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(StockReturnDBAction.class);
	DateFormat timeFormatter	=	new SimpleDateFormat("hh:mm:ss");
	SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

	
	//added by rajababu for return indent
	public ActionForward returnIndent(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		try{
		    StockReturnHeaderTbl  returnheader			= new StockReturnHeaderTbl();
		    MasterStoreTbl masterfrom           		=  null;
		    MasterStoreTbl masterto               		=  null;
			StockReturnItemTbl returnItem           	=  null;
			MsMatServiceHeaderSpTbl msserviceheadersp	= null;
			int countrows=Integer.parseInt(request.getParameter("matTblLength"));
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				 masterfrom = new MasterStoreTbl();
				 masterfrom.setStoreId(Integer.parseInt(request.getParameter("fromStore")));
				 returnheader.setMasterStoreTblforfromstore(masterfrom);
			}
			if(request.getParameter("date")!=null && !request.getParameter("date").equals("") && request.getParameter("time")!=null ){
				String dateTime = request.getParameter("date")+" "+ request.getParameter("time");
				returnheader.setGeneratedTime(sdf.parse(dateTime));
				Date date1=new Date();
				returnheader.setGeneratedDate(date1);
			}
			if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
				  masterto=new MasterStoreTbl();
				  masterto.setStoreId(Integer.parseInt(request.getParameter("toStore")));
				  returnheader.setMasterStoreTblfortostore(masterto);
			}
			if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
				returnheader.setLoginBy(request.getParameter("loginBy"));
			}
			if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
				returnheader.setReturnBy(request.getParameter("loginBy"));
			}
			if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
				returnheader.setApprovedBy(request.getParameter("loginBy"));
			}
			if(request.getParameter("returnRemarks")!=null && !request.getParameter("returnRemarks").equals("")){
				returnheader.setRemarks(request.getParameter("returnRemarks"));
			}
			returnheader.setCancelFlag("0");
			returnheader.setStatus("Pending");
			util.save(returnheader);
			Long returnHeaderId=returnheader.getReturnHeaderId();
			for(int i=1;i<=countrows;i++){
				returnItem					=	new StockReturnItemTbl();
				String batchWithexpDate 	=	"";
				String batchWithExpDate[]	=	new String[10];
			    String batchNo 				=	"";
			    String expDate 				= 	"";
			    String quantity 			= 	"";
			    String mrp 					= 	"";
				if(request.getParameter("checkbox"+i)!=null && !request.getParameter("checkbox"+i).equals("")){
					if(request.getParameter("materialName"+i)!=null && !request.getParameter("materialName"+i).equals("")){
						msserviceheadersp	= new MsMatServiceHeaderSpTbl();
						msserviceheadersp.setMaterialServiceSpId(request.getParameter("materialName"+i));
						returnItem.setMsMatServiceHeaderSpTbl(msserviceheadersp);
					}
					if(request.getParameter("materialDesc"+i)!=null && !request.getParameter("materialDesc"+i).equals("")){
						returnItem.setDescription(request.getParameter("materialDesc"+i));
					}
					if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
						returnItem.setUom(request.getParameter("UOM"+i));
					}
					if(request.getParameter("quantOnHand"+i)!=null && !request.getParameter("quantOnHand"+i).equals("")){
						returnItem.setQuantityOnHand(Long.parseLong(request.getParameter("quantOnHand"+i)));
					}
					if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
						returnItem.setRemarks(request.getParameter("remarks"+i));
					}
					if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("")){
						returnItem.setReturnQuantity(Long.parseLong(request.getParameter("reqdQuant"+i)));
					}
					if(request.getParameter("matPlant"+i)!=null && !request.getParameter("matPlant"+i).equals("")){
						returnItem.setPlant(request.getParameter("matPlant"+i));
					}
					if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
						SimpleDateFormat expiryDate				=	new SimpleDateFormat("dd/MM/yyyy");
					    batchWithexpDate = request.getParameter("batchNo"+i);
					    batchWithExpDate = batchWithexpDate.split(",");
					    batchNo 		 = batchWithExpDate[0].toString();
					    expDate 		 = batchWithExpDate[1].toString();
					    quantity 		 = batchWithExpDate[2].toString();
					    mrp 			 = batchWithExpDate[3].toString();
					    returnItem.setQuantityOnHand(Long.parseLong(quantity));
					    returnItem.setBatchNo(batchNo);
					    returnItem.setExpiryDate(expiryDate.parse(expDate));
					    returnItem.setMrp(Double.parseDouble(mrp));
					}
				    returnItem.setStatus("Pending");
				    returnItem.setAcceptFlag("0");
				    returnItem.setApproveFlag("0");
				    returnItem.setDeleteFlag("0");
					if(returnHeaderId!=0){
						returnheader.setReturnHeaderId(returnHeaderId);
						returnItem.setStockReturnHeaderTbl(returnheader);
						
					}
					returnItem.setStore(request.getParameter("fromStore"));
					util.save(returnItem);
			 }
		}
        response.getWriter().print(String.valueOf(returnHeaderId));
        response.setContentType("text/html");
        PrintWriter out 				= 	response.getWriter();
        out.flush();
        if(!response.isCommitted()){
        	return mapping.findForward("success");
        }else{
        	return null;
        }
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}
	return mapping.findForward("failure");
}
	//end by rajababu
	
	//Add approveStockReturn(Calling RFC 303) by Pallavi
	public ActionForward approveStockReturn(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		try{
			ArrayList<StockReturnItemTbl> list			=	new ArrayList<StockReturnItemTbl>();
			StockReturnHeaderTbl indentStockbean		=   null;
			StockReturnItemTbl returnItem          		=  	null;
			MsMatServiceHeaderSpTbl msserviceheadersp	= 	null;
			boolean update 								=   false;
			String 	returnStr							=	"";
			String fromStoreId							=	"";
			String returnItemId							=	"";
			int countrows								=	0;
			int checkCount								=	0;
			boolean qtyHandExceds = false;
			if(request.getParameter("returnHeaderId")!=null && !request.getParameter("returnHeaderId").equals("")){
				indentStockbean		= (StockReturnHeaderTbl) util.getObject("StockReturnHeaderTbl", "returnHeaderId", "", 0, Long.parseLong(request.getParameter("returnHeaderId")));
				if(request.getParameter("loginUserBy")!=null && !request.getParameter("loginUserBy").equals("")){
					indentStockbean.setApprovedBy(request.getParameter("loginUserBy"));
				}
				if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
					indentStockbean.setReturnBy(request.getParameter("loginBy"));
				}
				
				if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
					countrows=Integer.parseInt(request.getParameter("matTblLength"));
					
					for(int i=1;i<=countrows;i++){
						if(request.getParameter("checkbox"+i)!=null && !request.getParameter("checkbox"+i).equals("")){
							checkCount++;
							if(request.getParameter("returnItemId"+i)!=null && !request.getParameter("returnItemId"+i).equals("")){
								returnItemId=request.getParameter("returnItemId"+i);
							}
							returnItem = (StockReturnItemTbl)util.getObjectWithTwoConditions("StockReturnItemTbl", "returnItemId", request.getParameter("returnItemId"+i), "", "");
							if(request.getParameter("materialID"+i)!=null && !request.getParameter("materialID"+i).equals("")){
								msserviceheadersp	= 	new MsMatServiceHeaderSpTbl();
								msserviceheadersp.setMaterialServiceSpId(request.getParameter("materialID"+i));
								returnItem.setMsMatServiceHeaderSpTbl(msserviceheadersp);
							}
							if(request.getParameter("materialDesc"+i)!=null && !request.getParameter("materialDesc"+i).equals("")){
								returnItem.setDescription(request.getParameter("materialDesc"+i));
							}
							if(request.getParameter("uom"+i)!=null && !request.getParameter("uom"+i).equals("")){
								returnItem.setUom(request.getParameter("uom"+i));
							}
							if(request.getParameter("remarks"+i)!=null && !request.getParameter("remarks"+i).equals("")){
								returnItem.setRemarks(request.getParameter("remarks"+i));
							}
							if(request.getParameter("returnQuantity"+i)!=null && !request.getParameter("returnQuantity"+i).equals("")){
								returnItem.setReturnQuantity(Long.parseLong(request.getParameter("returnQuantity"+i)));
							}
							//sending Main store to SAP
							if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
								fromStoreId		=	request.getParameter("fromStore");
								returnItem.setStore(request.getParameter("fromStore"));
							}
							if(request.getParameter("matPlant"+i)!=null && !request.getParameter("matPlant"+i).equals("")){
								returnItem.setPlant(request.getParameter("matPlant"+i));
							}
							
							Long approvedQuantity = 0L;
							if(request.getParameter("expry&Batch&mrp&qoh"+i)!=null && !request.getParameter("expry&Batch&mrp&qoh"+i).equals("")){
								SimpleDateFormat expiryDate				=	new SimpleDateFormat("dd/MM/yyyy");
							    String batchWithexpDate = request.getParameter("expry&Batch&mrp&qoh"+i);
							    String batchWithExpDate[] = batchWithexpDate.split(",");
							    String batchNo = batchWithExpDate[0].toString();
							    String expDate = batchWithExpDate[1].toString();
							    String quantity = batchWithExpDate[2].toString();
							    String mrp = batchWithExpDate[3].toString();
							    String id = request.getParameter("materialID"+i);
							    Session session = HibernateUtil.getSessionFactory().openSession();
							    
							    
								try {
									session.beginTransaction();
									ArrayList<StockReturnItemTbl> stockReturnItemTblList = (ArrayList<StockReturnItemTbl>) session.createQuery("from StockReturnItemTbl gr where gr.approveFlag='1' and gr.deleteFlag != '1' and gr.quantityOnHand='"+ quantity+ "' and gr.batchNo='"+ batchNo+ "' and gr.msMatServiceHeaderSpTbl.materialServiceSpId='"+ id+ "' order by gr.stockReturnHeaderTbl.returnHeaderId desc ").list();
									
									if(stockReturnItemTblList != null && stockReturnItemTblList.size()>=1){
										for(StockReturnItemTbl stockReturnItemTbl:stockReturnItemTblList){
											approvedQuantity = approvedQuantity + stockReturnItemTbl.getReturnQuantity();
										}
									}
									session.getTransaction().commit();
								} catch (Exception e) {
									//printStackTraceMessage(e);
									log.error(e);
									session.getTransaction().rollback();
								} finally {
									if (session.isOpen()) {
										session.close();
									}
								}
								
							    returnItem.setQuantityOnHand(Long.parseLong(quantity));
							    returnItem.setBatchNo(batchNo);
							    returnItem.setExpiryDate(expiryDate.parse(expDate));
							    returnItem.setMrp(Double.parseDouble(mrp));
							}
							if(returnItem.getReturnQuantity() < (returnItem.getQuantityOnHand() - approvedQuantity)){
								list.add(returnItem);
							}else{
								qtyHandExceds = true;
								request.setAttribute("status","There is a pending Qty / Return Quantity Exceeds Quntity On  Hand for "+
								returnItem.getDescription()+"-"+returnItem.getBatchNo()+"-"+returnItem.getReturnQuantity());
							}
							 
						}
					}
				}
				if(returnItemId!=null && !returnItemId.equals("")){
					returnStr	=	util.approveStockReturn(list, fromStoreId);
				}
			}
			synchronized (this) {
				if(returnStr!=null && returnStr.contains("Fail")){
					if(qtyHandExceds){
						request.setAttribute("status",request.getAttribute("status"));
					}else{
						request.setAttribute("status",returnStr);
					}
					
				}else{
					StockReturnItemTbl stkReturnTbl	=	null;					
					if(list!=null && list.size()>0){
						boolean genFlag	=	util.update(indentStockbean);
						 if(genFlag){
							for(int i=0; i<list.size(); i++) {
								Long returnHeaderId=indentStockbean.getReturnHeaderId();
								if(returnHeaderId!=null && returnHeaderId>0){
									stkReturnTbl	=	(StockReturnItemTbl)list.get(i);
									indentStockbean.setReturnHeaderId(returnHeaderId);
									stkReturnTbl.setStockReturnHeaderTbl(indentStockbean);
									stkReturnTbl.setApproveFlag("1");
								}
								update = util.update(stkReturnTbl);
							}
							if(update){
								if(countrows==checkCount){
									StockReturnHeaderTbl stockheader = (StockReturnHeaderTbl)util.getObjectWithTwoConditions("StockReturnHeaderTbl", "returnHeaderId", request.getParameter("returnHeaderId"), "", "");
									if(stockheader!=null){
										stockheader.setStatus("Approved");
										util.update(stockheader);
										if(qtyHandExceds){
											request.setAttribute("status", "Successfully  Approved Except"+request.getAttribute("status"));
										}else{
											request.setAttribute("status","Successfully  Approved ");
										}
										
									}
								}else{
									StockReturnHeaderTbl stockheader = (StockReturnHeaderTbl)util.getObjectWithTwoConditions("StockReturnHeaderTbl", "returnHeaderId", request.getParameter("returnHeaderId"), "", "");
									if(stockheader!=null){
										stockheader.setStatus("Partial Approved");
										util.update(stockheader);
										request.setAttribute("status","Successfully  Partial Approved");
									}
								}
							}
						}else{
							request.setAttribute("status","Transaction Failed");
						}
					}
				}
				list.clear();
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Update");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	//shravani

	public ActionForward disapproveStockReturn(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		try{
			StockReturnHeaderTbl indentStockbean		=   null;
			int totRows = 0;
			String cancelledReason = "";
			boolean cancelFlag = false;
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(request.getParameter("returnHeaderId")!=null && !request.getParameter("returnHeaderId").equals("")){
				indentStockbean		= (StockReturnHeaderTbl) util.getObject("StockReturnHeaderTbl", "returnHeaderId", "", 0, Long.parseLong(request.getParameter("returnHeaderId")));
				
				if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")) {
					totRows = Integer.parseInt(request.getParameter("matTblLength"));
				}
				if(request.getParameter("disapproveReason")!=null && !request.getParameter("disapproveReason").equals("")) {
					cancelledReason = request.getParameter("disapproveReason");
				}
				indentStockbean.setCancelFlag("1");
				indentStockbean.setApprovedBy(genBy);
				indentStockbean.setCancelledBy(genBy);
				indentStockbean.setCancelledReason(cancelledReason);
				 util.update(indentStockbean);
				 if(totRows>0){
					for(int i=1;i<=totRows;i++) {
						if(request.getParameter("returnItemId"+i)!=null && !request.getParameter("returnItemId"+i).equals("")){
							StockReturnItemTbl returnItemTbl = (StockReturnItemTbl)util.getObjectWithTwoConditions("StockReturnItemTbl", "returnItemId", request.getParameter("returnItemId"+i), "", "");
							returnItemTbl.setCancelReason(cancelledReason);
							returnItemTbl.setDeleteFlag("1");
							returnItemTbl.setCancelledDate(new java.util.Date(System.currentTimeMillis()));
							returnItemTbl.setCancelledBy(genBy);
							cancelFlag = util.update(returnItemTbl);
						}
					}
				}
				if(cancelFlag){
					request.setAttribute("status","Successfully  Disapproved and Updated");
				}else{
					request.setAttribute("status","Transaction Failed");
				}
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			request.setAttribute("status","Failed To Update");
			log.error(e);
		}
		return mapping.findForward("success");
	}
}