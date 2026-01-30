package com.cgsl.neura.operations;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.apache.struts.util.TokenProcessor;

import com.cgsl.neura.bean.MasterAccountAssignmentTbl;
import com.cgsl.neura.bean.MasterBuyingGroupTbl;
import com.cgsl.neura.bean.MasterItemCategoryTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterPurchaseUnitTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterUomTbl;
import com.cgsl.neura.bean.MasterVendorTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PurchaseRequistionItemTbl;
import com.cgsl.neura.bean.RequestForQuotationItemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.bean.VendorContractConditionDetailsTbl;
import com.cgsl.neura.bean.VendorContractHeaderTbl;
import com.cgsl.neura.bean.VendorContractItemTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;


/**
 * Jan 11, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"unchecked","rawtypes"})
public class ContractDBAction extends DispatchAction{
	org.apache.log4j.Logger log					=	Logger.getLogger(ContractDBAction.class);
	ContractDAO dao 							= 	new ContractDAO();
	Utility util								=	Utility.getInstance();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward saveDirect(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session=request.getSession(false);
				UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				VendorContractHeaderTbl 				bean=(VendorContractHeaderTbl)form;
				SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
				MasterVendorTbl vendor					=	new MasterVendorTbl();
				MasterServiceEntityTbl ser				=	new MasterServiceEntityTbl();
				MasterBuyingGroupTbl buyGrp				=	new MasterBuyingGroupTbl();
				MasterPurchaseUnitTbl pur				=	new MasterPurchaseUnitTbl();
				bean.setDocumentId("");
				if(request.getParameter("vendor")!=null && !request.getParameter("vendor").equals("")){
					vendor.setVendorId(request.getParameter("vendor"));
					bean.setMasterVendorTbl(vendor);
				}
				if(request.getParameter("buyingGroupID")!=null && !request.getParameter("buyingGroupID").equals("")){
					buyGrp.setBuyingGroupId(Integer.parseInt(request.getParameter("buyingGroupID")));
					bean.setMasterBuyingGroupTbl(buyGrp);
				}
				if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					bean.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("purUnit")!=null && !request.getParameter("purUnit").equals("")){
					pur.setPurchaseUnitId(Integer.parseInt(request.getParameter("purUnit")));
					bean.setMasterPurchaseUnitTbl(pur);
				}
				if(request.getParameter("contractTypeID")!=null && !request.getParameter("contractTypeID").equals("")){
					bean.setContractType(request.getParameter("contractTypeID"));
				}
				if(request.getParameter("agreDate")!=null && !request.getParameter("agreDate").equals("")){
					bean.setAgreementDate(sdf.parse(request.getParameter("agreDate")));
				}
				if(request.getParameter("validityStart")!=null && !request.getParameter("validityStart").equals("")){
					bean.setValidityStartDate(sdf.parse(request.getParameter("validityStart")));
				}
				if(request.getParameter("validityEnd")!=null && !request.getParameter("validityEnd").equals("")){
					bean.setValidityEndDate(sdf.parse(request.getParameter("validityEnd")));
				}
				if(request.getParameter("targetValue")!=null && !request.getParameter("targetValue").equals("")){
					bean.setTargetValue(Integer.parseInt(request.getParameter("targetValue")));
				}
				bean.setTransactionId("Direct");
				bean.setGeneratedDate(new Date());
				bean.setGeneratedTime(new Date());
				bean.setGeneratedBy(user.getUserName());
				String id								=	"";
				int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
				boolean saveFlag=false;
				boolean saveItemFlag=false;
				int totRows=0;
				if (request.getParameter("tablelength") !=null && !request.getParameter("tablelength").equals("")) {
					totRows 							= 	Integer.parseInt(request.getParameter("tablelength"));
				}
				if(totRows!=0){
					id									=	util.getCurrentRunningNumber(1060, year, user.getMasterServiceEntityTbl().getServiceEntityId());
					bean.setContractId(id);
					saveFlag					=	util.save(bean);
					if(saveFlag){
						util.updateCurrentRunningNumber(1060, year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						for(int i=1;i<=totRows;i++){
							if(request.getParameter("line"+i)!=null){
								VendorContractItemTbl lbean					=	new VendorContractItemTbl();
								MasterAccountAssignmentTbl acc				=	new MasterAccountAssignmentTbl();
								MasterItemCategoryTbl item					=	new MasterItemCategoryTbl();
								MsMatServiceHeaderSpTbl	matService 			=	new MsMatServiceHeaderSpTbl();								
								MasterUomTbl uom							=	new MasterUomTbl();
								MasterUomTbl peruom							=	new MasterUomTbl();
								MasterLocationTbl loc						=	new MasterLocationTbl();
								MasterStoreTbl store						=	new MasterStoreTbl();
								MasterMaterialGroupSpTbl matSerGrp			=	new MasterMaterialGroupSpTbl();
								lbean.setVendorContractHeaderTbl(bean);
								if(request.getParameter("acctAssgn"+i)!=null && !request.getParameter("acctAssgn"+i).equals("")){
									acc.setAccountAssignmentId(Integer.parseInt(request.getParameter("acctAssgn"+i)));
									lbean.setMasterAccountAssignmentTbl(acc);
								}
								if(request.getParameter("itemCat"+i)!=null && !request.getParameter("itemCat"+i).equals("")){
									item.setItemCategoryId(Integer.parseInt(request.getParameter("itemCat"+i)));
									lbean.setMasterItemCategoryTbl(item);
								}
								if(request.getParameter("matId"+i)!=null && !request.getParameter("matId"+i).equals("")){
									matService.setMaterialServiceSpId(request.getParameter("matId"+i));
									lbean.setMsMatServiceHeaderSpTbl(matService);
								}
								if(request.getParameter("matDesc"+i)!=null && !request.getParameter("matDesc"+i).equals("")){
									lbean.setMaterialServiceDesc(request.getParameter("matDesc"+i));
								}
								if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
									lbean.setQuantity(Integer.parseInt(request.getParameter("quantity"+i)));
								}
								if(request.getParameter("unitOfMeas"+i)!=null && !request.getParameter("unitOfMeas"+i).equals("")){
									uom.setUomId(Integer.parseInt(request.getParameter("unitOfMeas"+i)));
									lbean.setMasterUomTblByQuantityUomId(uom);
								}
								if(request.getParameter("price"+i)!=null && !request.getParameter("price"+i).equals("")){
									lbean.setPrice(Double.parseDouble(request.getParameter("price"+i)));
								}
								if(request.getParameter("per"+i)!=null && !request.getParameter("per"+i).equals("")){
									lbean.setPer(Integer.parseInt(request.getParameter("per"+i)));
								}
								if(request.getParameter("perUomID"+i)!=null && !request.getParameter("perUomID"+i).equals("")){
									peruom.setUomId(Integer.parseInt(request.getParameter("perUomID"+i)));
									lbean.setMasterUomTblByPerUomId(uom);
								}
								if(request.getParameter("matGrp"+i)!=null && !request.getParameter("matGrp"+i).equals("")){
									matSerGrp.setMaterialGroupSpId(Long.parseLong(request.getParameter("matGrp"+i)));
									lbean.setMasterMaterialGroupSpTbl(matSerGrp);
								}
								if(request.getParameter("location"+i)!=null && !request.getParameter("location"+i).equals("")){
									loc.setLocationId(Integer.parseInt(request.getParameter("location"+i)));
									lbean.setMasterLocationTbl(loc);
								}
								if(request.getParameter("store"+i)!=null && !request.getParameter("store"+i).equals("")){
									store.setStoreId(Integer.parseInt(request.getParameter("store"+i)));
									lbean.setMasterStoreTbl(store);
								}
								lbean.setLineItemNo(i);
								saveItemFlag=util.save(lbean);
								if(saveItemFlag){
									System.out.print("direct "+ lbean.getLineItemNo()+"-"+bean.getContractId());
									if(request.getParameter("conditionTblLength"+i)!=null ){
										int conditionLength=Integer.parseInt(request.getParameter("conditionTblLength"+i));
										System.out.print("Condition Length "+i+" = "+conditionLength);
										for(int j=1;j<=conditionLength;j++){
											if( ( (!request.getParameter("conditionAmount"+j+i).equals("")) || 
													request.getParameter("conditionAmount"+j+i).length()>0) &&
													( (!request.getParameter("conditionQuantity"+j+i).equals("")) || 
															request.getParameter("conditionQuantity"+j+i).length()>0)
															){
												VendorContractConditionDetailsTbl cbean=new VendorContractConditionDetailsTbl();
												MasterUomTbl qUom=new MasterUomTbl();
												MasterUomTbl pUom=new MasterUomTbl();
												cbean.setVendorContractHeaderTbl(bean);
												cbean.setLineItemNo(i);
												if(request.getParameter("conditionQuantity"+j+i)!=null && !request.getParameter("conditionQuantity"+j+i).equals("")){
													cbean.setQuantity(Integer.parseInt(request.getParameter("conditionQuantity"+j+i)));
												}
													
												if(request.getParameter("condQtyUOM1"+i)!=null || (!(request.getParameter("condQtyUOM1"+i).equals(""))) || request.getParameter("condQtyUOM1"+i).length()>0 ){
													qUom.setUomId(Integer.parseInt(request.getParameter("condQtyUOM1"+i)));
													cbean.setMasterUomTblByUomId(qUom);
												}											
												if(request.getParameter("conditionAmount"+j+i)!=null){
													cbean.setAmount(Double.parseDouble(request.getParameter("conditionAmount"+j+i)));
												}
												cbean.setUnit("INR");
												if(request.getParameter("conditionPer1"+i)!=null){
													cbean.setPer(Integer.parseInt(request.getParameter("conditionPer1"+i)));
												}
												// AS its value is(id, desc)
												if(request.getParameter("condPerUOM1"+i)!=null || (!request.getParameter("condPerUOM1"+i).equals("") )){
													String perUOM[]=request.getParameter("condPerUOM1"+i).split(",");
													pUom.setUomId(Integer.parseInt(perUOM[0]));
													cbean.setMasterUomTblByUomId1(pUom);
													util.save(cbean);
												}
											}
										}
									}
								}
							}
						}
						
					}
				}
				if(saveFlag && saveItemFlag){
					request.setAttribute("status","Contract created successfully with id:-"+id);
				}else{
					request.setAttribute("status","Failed to create Contract");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}
		}catch(Exception e){
			e.printStackTrace();
			request.setAttribute("status","Failed to create Contract");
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
	public ActionForward fetchwithPR(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		try{
			ArrayList<PurchaseRequistionItemTbl> prlist = new ArrayList<PurchaseRequistionItemTbl>();
			ArrayList list								=	new ArrayList();
			VendorContractHeaderTbl bean				= 	new VendorContractHeaderTbl();
			String prID									=	request.getParameter("prId");
			bean.setRadio("pr");
			bean.setDocumentId(prID);
			prlist										=	dao.getContractItemList(prID,"pr");
			Iterator<PurchaseRequistionItemTbl> it		=	prlist.iterator();
			VendorContractHeaderTbl head				=	new VendorContractHeaderTbl();
			while(it.hasNext()){
				PurchaseRequistionItemTbl pr			=	(PurchaseRequistionItemTbl)it.next();
				head.setMasterBuyingGroupTbl(pr.getMasterBuyingGroupTbl());
				head.setMasterPurchaseUnitTbl(pr.getMasterPurchaseUnitTbl());
				head.setMasterVendorTbl(pr.getMasterVendorTbl());
				head.setDocumentId(pr.getPurchaseRequistionTbl().getPrId());
				VendorContractItemTbl item				=	new VendorContractItemTbl();
				item.setMasterAccountAssignmentTbl(pr.getMasterAccountAssignmentTbl());
				item.setMasterItemCategoryTbl(pr.getMasterItemCategoryTbl());
				item.setMsMatServiceHeaderSpTbl(pr.getMsMatServiceHeaderSpTbl());
				item.setPrice(pr.getPrice());
				item.setMasterUomTblByPerUomId(pr.getMasterUomTbl());
				item.setMasterUomTblByQuantityUomId(pr.getMasterUomTbl());
				item.setMasterMaterialGroupSpTbl(pr.getMasterMaterialGroupSpTbl());
				item.setMasterLocationTbl(pr.getMasterLocationTbl());
				item.setMasterStoreTbl(pr.getMasterStoreTbl());
				list.add(item);
			}
			request.setAttribute("contractBean",head);
			if(list!=null && list.size()>0){
				request.setAttribute("contractItemList",list);
			}else{
				request.setAttribute("status","No Records Found");
				request.setAttribute("empty","empty");
			}
			request.setAttribute("searchItem",bean);
		}catch(Exception e){
			request.setAttribute("status","Transaction failed");
			log.error(e);
			e.printStackTrace();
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
	public ActionForward fetchwithRFQ(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		try{
			ArrayList<RequestForQuotationItemTbl> rqlist 	= 	new ArrayList<RequestForQuotationItemTbl>();
			ArrayList list									=	new ArrayList();
			VendorContractHeaderTbl bean					= 	new VendorContractHeaderTbl();
			String rfqId									=	request.getParameter("rfqId");
			bean.setRadio("rfq");
			bean.setDocumentId(rfqId);
			VendorContractHeaderTbl head					=	new VendorContractHeaderTbl();
			rqlist											=	dao.getContractItemList(rfqId,"rfq");
			Iterator it										=	rqlist.iterator();
			while(it.hasNext()){
				RequestForQuotationItemTbl rq				=	(RequestForQuotationItemTbl)it.next();
				head.setMasterServiceEntityTbl(rq.getRequestForQuotationTbl().getMasterServiceEntityTbl());
				head.setMasterBuyingGroupTbl(rq.getRequestForQuotationTbl().getMasterBuyingGroupTbl());
				head.setMasterVendorTbl(rq.getRequestForQuotationTbl().getMasterVendorTbl());
				head.setMasterPurchaseUnitTbl(rq.getRequestForQuotationTbl().getMasterPurchaseUnitTbl());
				VendorContractItemTbl item					=	new VendorContractItemTbl();
				item.setMasterAccountAssignmentTbl(rq.getMasterAccountAssignmentTbl());
				item.setMasterItemCategoryTbl(rq.getMasterItemCategoryTbl());
				item.setMsMatServiceHeaderSpTbl(rq.getMsMatServiceHeaderSpTbl());
				item.setQuantity(rq.getQuantity());
				item.setPrice(rq.getPrice());
				item.setMasterUomTblByPerUomId(rq.getMasterUomTbl());
				item.setMasterUomTblByQuantityUomId(rq.getMasterUomTbl());
				item.setMasterMaterialGroupSpTbl(rq.getMasterMaterialGroupSpTbl());
				item.setMasterLocationTbl(rq.getMasterLocationTbl());
				item.setMasterStoreTbl(rq.getMasterStoreTbl());
				list.add(item);
			}
			request.setAttribute("contractBean",head);
			if(list!=null && list.size()>0){
				request.setAttribute("contractItemList",list);
			}else{
				request.setAttribute("empty","empty");
				request.setAttribute("status","No Records Found");
			}
			request.setAttribute("searchItem",bean);
		}catch(Exception e){
			request.setAttribute("status","Transaction Failed");
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward savewithPR(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				HttpSession session							=	request.getSession(false);
				UserProfilesTbl user						=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				VendorContractHeaderTbl bean				=	(VendorContractHeaderTbl)form;
				SimpleDateFormat sdf						=	new SimpleDateFormat("dd/MM/yyyy");
				MasterVendorTbl vendor						=	new MasterVendorTbl();
				MasterServiceEntityTbl ser					=	new MasterServiceEntityTbl();
				MasterBuyingGroupTbl buyGrp					=	new MasterBuyingGroupTbl();
				MasterPurchaseUnitTbl pur					=	new MasterPurchaseUnitTbl();
				if(request.getParameter("vendor")!=null && !request.getParameter("vendor").equals("")){
					vendor.setVendorId(request.getParameter("vendor"));
					bean.setMasterVendorTbl(vendor);
				}
				if(request.getParameter("buyingGroupID")!=null && !request.getParameter("buyingGroupID").equals("")){
					buyGrp.setBuyingGroupId(Integer.parseInt(request.getParameter("buyingGroupID")));
					bean.setMasterBuyingGroupTbl(buyGrp);
				}
				if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					bean.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("purUnit")!=null && !request.getParameter("purUnit").equals("")){
					pur.setPurchaseUnitId(Integer.parseInt(request.getParameter("purUnit")));
					bean.setMasterPurchaseUnitTbl(pur);
				}
				if(request.getParameter("contractTypeID")!=null && !request.getParameter("contractTypeID").equals("")){
					bean.setContractType(request.getParameter("contractTypeID"));
				}
				if(request.getParameter("agreDate")!=null && !request.getParameter("agreDate").equals("")){
					bean.setAgreementDate(sdf.parse(request.getParameter("agreDate")));
				}
				if(request.getParameter("validityStart")!=null && !request.getParameter("validityStart").equals("")){
					bean.setValidityStartDate(sdf.parse(request.getParameter("validityStart")));
				}
				if(request.getParameter("validityEnd")!=null && !request.getParameter("validityEnd").equals("")){
					bean.setValidityEndDate(sdf.parse(request.getParameter("validityEnd")));
				}
				if(request.getParameter("targetValue")!=null && !request.getParameter("targetValue").equals("")){
					bean.setTargetValue(Integer.parseInt(request.getParameter("targetValue")));
				}
	
				if(request.getParameter("Ref_to_PR").equals("pr")){
					bean.setDocumentId(request.getParameter("prId"));
					bean.setTransactionId("PR");
				}
				if(request.getParameter("Ref_to_PR").equals("rfq")){
					bean.setDocumentId(request.getParameter("rfqId"));
					bean.setTransactionId("RFQ");
				}
				bean.setGeneratedDate(new Date());
				bean.setGeneratedTime(new Date());
				bean.setGeneratedBy(user.getUserName());
				String id								=	"";
				int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
				boolean saveFlag=false;
				boolean saveItemFlag=false;
				int totRows=0;
				if (request.getParameter("prTableLength") !=null && !request.getParameter("prTableLength").equals("") && !request.getParameter("Ref_to_PR").equals("direct")) {
					totRows 							= 	Integer.parseInt(request.getParameter("prTableLength"));
				}
				if(totRows!=0){
					id									=	util.getCurrentRunningNumber(1060, year, user.getMasterServiceEntityTbl().getServiceEntityId());
					bean.setContractId(id);
					saveFlag							=	util.save(bean);
					if(saveFlag){
						util.updateCurrentRunningNumber(1060, year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						for(int i=1;i<=totRows;i++){
							if(request.getParameter("line"+i)!=null){
								VendorContractItemTbl lbean=new VendorContractItemTbl();
								MasterAccountAssignmentTbl acc				=	new MasterAccountAssignmentTbl();
								MasterItemCategoryTbl item					=	new MasterItemCategoryTbl();
								MsMatServiceHeaderSpTbl matService			=	new MsMatServiceHeaderSpTbl();
								MasterUomTbl uom							=	new MasterUomTbl();
								MasterUomTbl peruom							=	new MasterUomTbl();
								MasterLocationTbl loc						=	new MasterLocationTbl();
								MasterStoreTbl store						=	new MasterStoreTbl();
								MasterMaterialGroupSpTbl matSerGrp			=	new MasterMaterialGroupSpTbl();
								lbean.setVendorContractHeaderTbl(bean);
								if(request.getParameter("acctAssgn"+i)!=null && !request.getParameter("acctAssgn"+i).equals("")){
									acc.setAccountAssignmentId(Integer.parseInt(request.getParameter("acctAssgn"+i)));
									lbean.setMasterAccountAssignmentTbl(acc);
								}
								if(request.getParameter("itemCat"+i)!=null && !request.getParameter("itemCat"+i).equals("")){
									item.setItemCategoryId(Integer.parseInt(request.getParameter("itemCat"+i)));
									lbean.setMasterItemCategoryTbl(item);
								}
								if(request.getParameter("matId"+i)!=null && !request.getParameter("matId"+i).equals("")){
									matService.setMaterialServiceSpId(request.getParameter("matId"+i));
									lbean.setMsMatServiceHeaderSpTbl(matService);
								}
								if(request.getParameter("matDesc"+i)!=null && !request.getParameter("matDesc"+i).equals("")){
									lbean.setMaterialServiceDesc(request.getParameter("matDesc"+i));
								}
								if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
									lbean.setQuantity(Integer.parseInt(request.getParameter("quantity"+i)));
								}
								if(request.getParameter("unitOfMeas"+i)!=null && !request.getParameter("unitOfMeas"+i).equals("")){
									uom.setUomId(Integer.parseInt(request.getParameter("unitOfMeas"+i)));
									lbean.setMasterUomTblByQuantityUomId(uom);
								}
								if(request.getParameter("price"+i)!=null && !request.getParameter("price"+i).equals("")){
									lbean.setPrice(Double.parseDouble(request.getParameter("price"+i)));
								}
								if(request.getParameter("per"+i)!=null && !request.getParameter("per"+i).equals("")){
									lbean.setPer(Integer.parseInt(request.getParameter("per"+i)));
								}
								if(request.getParameter("perUomID"+i)!=null && !request.getParameter("perUomID"+i).equals("")){
									peruom.setUomId(Integer.parseInt(request.getParameter("perUomID"+i)));
									lbean.setMasterUomTblByPerUomId(uom);
								}
								if(request.getParameter("matGrp"+i)!=null && !request.getParameter("matGrp"+i).equals("")){
									matSerGrp.setMaterialGroupSpId(Long.parseLong(request.getParameter("matGrp"+i)));
									lbean.setMasterMaterialGroupSpTbl(matSerGrp);
								}
								if(request.getParameter("location"+i)!=null && !request.getParameter("location"+i).equals("")){
									loc.setLocationId(Integer.parseInt(request.getParameter("location"+i)));
									lbean.setMasterLocationTbl(loc);
								}
								if(request.getParameter("store"+i)!=null && !request.getParameter("store"+i).equals("")){
									store.setStoreId(Integer.parseInt(request.getParameter("store"+i)));
									lbean.setMasterStoreTbl(store);
								}
								lbean.setLineItemNo(i);
								saveItemFlag								=	util.save(lbean);
								if(saveItemFlag){
									if(request.getParameter("conditionTblLength"+i)!=null ){
										int conditionLength					=	Integer.parseInt(request.getParameter("conditionTblLength"+i));
										for(int j=1;j<=conditionLength;j++){
											if( ( (!request.getParameter("conditionAmount"+j+i).equals("")) || 
													request.getParameter("conditionAmount"+j+i).length()>0) &&
													( (!request.getParameter("conditionQuantity"+j+i).equals("")) || 
															request.getParameter("conditionQuantity"+j+i).length()>0)
															){
												VendorContractConditionDetailsTbl cbean	=	new VendorContractConditionDetailsTbl();
												MasterUomTbl qUom						=	new MasterUomTbl();
												MasterUomTbl pUom						=	new MasterUomTbl();
												cbean.setVendorContractHeaderTbl(bean);
												cbean.setLineItemNo(i);
												if(request.getParameter("conditionQuantity"+j+i)!=null && !request.getParameter("conditionQuantity"+j+i).equals("")){
													cbean.setQuantity(Integer.parseInt(request.getParameter("conditionQuantity"+j+i)));
												}
												if(request.getParameter("condQtyUOM1"+i)!=null || (!(request.getParameter("condQtyUOM1"+i).equals(""))) || request.getParameter("condQtyUOM1"+i).length()>0 ){
													qUom.setUomId(Integer.parseInt(request.getParameter("condQtyUOM1"+i)));
													cbean.setMasterUomTblByUomId(qUom);
												}											
												if(request.getParameter("conditionAmount"+j+i)!=null){
													cbean.setAmount(Double.parseDouble(request.getParameter("conditionAmount"+j+i)));
												}
												cbean.setUnit("INR");
												if(request.getParameter("conditionPer1"+i)!=null){
													cbean.setPer(Integer.parseInt(request.getParameter("conditionPer1"+i)));
												}
												// AS its value is(id, desc)
												if(request.getParameter("condPerUOM1"+i)!=null || !request.getParameter("condPerUOM1"+i).equals("") ){
													String perUOM[]						=	request.getParameter("condPerUOM1"+i).split(",");
													pUom.setUomId(Integer.parseInt(perUOM[0]));
													cbean.setMasterUomTblByUomId1(pUom);
													util.save(cbean);
												}
											}
										}
									}
								}
							}
						}
					}
				}
				if(saveFlag && saveItemFlag){
					request.setAttribute("status","Contract created successfully with id:-"+id);
				}else{
					request.setAttribute("status","Failed to create Contract");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			request.setAttribute("status","transaction Failed");
			e.printStackTrace();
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
	public ActionForward searchContract(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<VendorContractItemTbl> list		=	new ArrayList<VendorContractItemTbl>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	dao.searchContract(pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho);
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
			for(VendorContractItemTbl l : list) {
				JsonArray row 						= 	new JsonArray();
				row.add(new JsonPrimitive(l.getVendorContractHeaderTbl().getContractId()));
				if(l.getVendorContractHeaderTbl().getGeneratedDate()!=null){
					String date						=	util.convertDateFormat(l.getVendorContractHeaderTbl().getGeneratedDate());
					row.add(new JsonPrimitive(date));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMsMatServiceHeaderSpTbl()!=null && !l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMaterialServiceDesc()!=null){
					row.add(new JsonPrimitive(l.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterMaterialGroupSpTbl()!=null){
					row.add(new JsonPrimitive(l.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterLocationTbl() !=null){
					row.add(new JsonPrimitive(l.getMasterLocationTbl().getLocationId()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				if(l.getMasterStoreTbl()  !=null){
					row.add(new JsonPrimitive(l.getMasterStoreTbl().getStoreId()));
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
			e.printStackTrace();
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws Exception
	 */
	public ActionForward contractSearchWithDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		try{
			ArrayList list=new ArrayList();
			ArrayList contractItemList 					= 	new ArrayList();
			ArrayList contractConditionList 			= 	new ArrayList();
			VendorContractHeaderTbl head				= 	new VendorContractHeaderTbl();
			VendorContractHeaderTbl bean				= 	new VendorContractHeaderTbl();
			String contractID							=	request.getParameter("contractID");
			bean.setContractId(contractID);
			head										=	dao.getContractHeader(contractID);
			contractItemList 							= 	dao.contractLineItemSearch(contractID);	
			request.setAttribute("contractBean",head);
			if(contractItemList.size()>0){
				request.setAttribute("contractItemList",contractItemList);
			}else{
				request.setAttribute("status","No Records Found");
				request.setAttribute("empty","empty");
			}
			contractConditionList 						= 	dao.contractConditionItemList(contractID);
			Iterator it									=	contractConditionList.iterator();
			while(it.hasNext()){	
				VendorContractConditionDetailsTbl con	=	(VendorContractConditionDetailsTbl)it.next();
				con.setItemLine(con.getLineItemNo());
				list.add(con);
			}
			if(list.size()>0){
				request.setAttribute("contractConditionList",list);
			}
			request.setAttribute("searchItem",bean);
		}catch(Exception e){
			request.setAttribute("status","Transaction Failed");
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward updateContract(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				VendorContractHeaderTbl bean			=	(VendorContractHeaderTbl)form;
				SimpleDateFormat sdf					=	new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat tsdf					=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				MasterVendorTbl vendor					=	new MasterVendorTbl();
				MasterServiceEntityTbl ser				=	new MasterServiceEntityTbl();
				MasterBuyingGroupTbl buyGrp				=	new MasterBuyingGroupTbl();
				MasterPurchaseUnitTbl pur				=	new MasterPurchaseUnitTbl();
				if(request.getParameter("vendor")!=null && !request.getParameter("vendor").equals("")){
					vendor.setVendorId(request.getParameter("vendor"));
					bean.setMasterVendorTbl(vendor);
				}
				if(request.getParameter("buyingGroupID")!=null && !request.getParameter("buyingGroupID").equals("")){
					buyGrp.setBuyingGroupId(Integer.parseInt(request.getParameter("buyingGroupID")));
					bean.setMasterBuyingGroupTbl(buyGrp);
				}
				if(request.getParameter("serviceEntity")!=null && !request.getParameter("serviceEntity").equals("")){
					ser.setServiceEntityId(Integer.parseInt(request.getParameter("serviceEntity")));
					bean.setMasterServiceEntityTbl(ser);
				}
				if(request.getParameter("purUnit")!=null && !request.getParameter("purUnit").equals("")){
					pur.setPurchaseUnitId(Integer.parseInt(request.getParameter("purUnit")));
					bean.setMasterPurchaseUnitTbl(pur);
				}
				if(request.getParameter("contractTypeID")!=null && !request.getParameter("contractTypeID").equals("")){
					bean.setContractType(request.getParameter("contractTypeID"));
				}
				if(request.getParameter("agreDate")!=null && !request.getParameter("agreDate").equals("")){
					bean.setAgreementDate(sdf.parse(request.getParameter("agreDate")));
				}
				if(request.getParameter("validityStart")!=null && !request.getParameter("validityStart").equals("")){
					bean.setValidityStartDate(sdf.parse(request.getParameter("validityStart")));
				}
				if(request.getParameter("validityEnd")!=null && !request.getParameter("validityEnd").equals("")){
					bean.setValidityEndDate(sdf.parse(request.getParameter("validityEnd")));
				}
				if(request.getParameter("targetValue")!=null && !request.getParameter("targetValue").equals("")){
					bean.setTargetValue(Integer.parseInt(request.getParameter("targetValue")));
				}
				if(request.getParameter("contractId")!=null && !request.getParameter("contractId").equals("")){
					bean.setContractId(request.getParameter("contractId"));
				}
				if(request.getParameter("documentId")!=null && !request.getParameter("documentId").equals("")){
					bean.setDocumentId(request.getParameter("documentId"));
				}else{
					bean.setDocumentId("");
				}
				if(request.getParameter("transactionId")!=null && !request.getParameter("transactionId").equals("")){
					bean.setTransactionId(request.getParameter("transactionId"));
				}
				if(request.getParameter("genDate")!=null && !request.getParameter("genDate").equals("")){
					bean.setGeneratedDate(sdf.parse(request.getParameter("genDate")));
				}
				if(request.getParameter("genBy")!=null && !request.getParameter("genBy").equals("")){
					bean.setGeneratedBy(request.getParameter("genBy"));
				}
				if(request.getParameter("genTime")!=null && !request.getParameter("genTime").equals("")){
					bean.setGeneratedTime(tsdf.parse(request.getParameter("genTime")));
				}
				boolean updateFlag						=	false;
				boolean updateItemFlag					=	false;
				int totRows								=	0;
				if (request.getParameter("prTableLength") !=null && !request.getParameter("prTableLength").equals("")) {
					totRows 							= 	Integer.parseInt(request.getParameter("prTableLength"));
				}
				if(totRows!=0){
					updateFlag							=	util.update(bean);
					if(updateFlag){
						for(int i=1;i<=totRows;i++){
							if(request.getParameter("line"+i)!=null){
								VendorContractItemTbl lbean=new VendorContractItemTbl();
								MasterAccountAssignmentTbl acc				=	new MasterAccountAssignmentTbl();
								MasterItemCategoryTbl item					=	new MasterItemCategoryTbl();
								MsMatServiceHeaderSpTbl matService			=	new MsMatServiceHeaderSpTbl();
								MasterUomTbl uom							=	new MasterUomTbl();
								MasterUomTbl peruom							=	new MasterUomTbl();
								MasterLocationTbl loc						=	new MasterLocationTbl();
								MasterStoreTbl store						=	new MasterStoreTbl();
								MasterMaterialGroupSpTbl matSerGrp		=	new MasterMaterialGroupSpTbl();
								lbean.setVendorContractHeaderTbl(bean);
								if(request.getParameter("acctAssgn"+i)!=null && !request.getParameter("acctAssgn"+i).equals("")){
									acc.setAccountAssignmentId(Integer.parseInt(request.getParameter("acctAssgn"+i)));
									lbean.setMasterAccountAssignmentTbl(acc);
								}
								if(request.getParameter("itemCat"+i)!=null && !request.getParameter("itemCat"+i).equals("")){
									item.setItemCategoryId(Integer.parseInt(request.getParameter("itemCat"+i)));
									lbean.setMasterItemCategoryTbl(item);
								}
								if(request.getParameter("matId"+i)!=null && !request.getParameter("matId"+i).equals("")){
									matService.setMaterialServiceSpId(request.getParameter("matId"+i));
									lbean.setMsMatServiceHeaderSpTbl(matService);
								}
								if(request.getParameter("matDesc"+i)!=null && !request.getParameter("matDesc"+i).equals("")){
									lbean.setMaterialServiceDesc(request.getParameter("matDesc"+i));
								}
								if(request.getParameter("quantity"+i)!=null && !request.getParameter("quantity"+i).equals("")){
									lbean.setQuantity(Integer.parseInt(request.getParameter("quantity"+i)));
								}
								if(request.getParameter("unitOfMeas"+i)!=null && !request.getParameter("unitOfMeas"+i).equals("")){
									uom.setUomId(Integer.parseInt(request.getParameter("unitOfMeas"+i)));
									lbean.setMasterUomTblByQuantityUomId(uom);
								}
								if(request.getParameter("price"+i)!=null && !request.getParameter("price"+i).equals("")){
									lbean.setPrice(Double.parseDouble(request.getParameter("price"+i)));
								}
								if(request.getParameter("per"+i)!=null && !request.getParameter("per"+i).equals("")){
									lbean.setPer(Integer.parseInt(request.getParameter("per"+i)));
								}
								if(request.getParameter("perUomID"+i)!=null && !request.getParameter("perUomID"+i).equals("")){
									peruom.setUomId(Integer.parseInt(request.getParameter("perUomID"+i)));
									lbean.setMasterUomTblByPerUomId(uom);
								}
								if(request.getParameter("matGrp"+i)!=null && !request.getParameter("matGrp"+i).equals("")){
									matSerGrp.setMaterialGroupSpId(Long.parseLong(request.getParameter("matGrp"+i)));
									lbean.setMasterMaterialGroupSpTbl(matSerGrp);
								}
								if(request.getParameter("location"+i)!=null && !request.getParameter("location"+i).equals("")){
									loc.setLocationId(Integer.parseInt(request.getParameter("location"+i)));
									lbean.setMasterLocationTbl(loc);
								}
								if(request.getParameter("store"+i)!=null && !request.getParameter("store"+i).equals("")){
									store.setStoreId(Integer.parseInt(request.getParameter("store"+i)));
									lbean.setMasterStoreTbl(store);
								}
								if(request.getParameter("lineNo"+i)!=null && !request.getParameter("lineNo"+i).equals("")){
									lbean.setLineItemNo(Integer.parseInt(request.getParameter("lineNo"+i)));
								}
								updateItemFlag								=	util.update(lbean);
								if(updateItemFlag){
									if(request.getParameter("conditionTblLength"+i)!=null ){
										int conditionLength=Integer.parseInt(request.getParameter("conditionTblLength"+i));
										for(int j=1;j<=conditionLength;j++){
											if((!request.getParameter("conditionAmount"+j+i).equals("") || request.getParameter("conditionAmount"+j+i).length()>0) && ( (!request.getParameter("conditionQuantity"+j+i).equals("")) ||	request.getParameter("conditionQuantity"+j+i).length()>0)){
												VendorContractConditionDetailsTbl cbean=new VendorContractConditionDetailsTbl();
												MasterUomTbl qUom			=	new MasterUomTbl();
												MasterUomTbl pUom			=	new MasterUomTbl();
												cbean.setVendorContractHeaderTbl(bean);
												if(request.getParameter("conditionID"+j+i)!=null && !request.getParameter("conditionID"+j+i).equals("")){
													cbean.setContractConditionId(Integer.parseInt(request.getParameter("conditionID"+j+i)));
												}
												if(request.getParameter("lineCondition"+i)!=null && !request.getParameter("lineCondition"+i).equals("")){
													cbean.setLineItemNo(Integer.parseInt(request.getParameter("lineCondition"+i)));
												}
												if(request.getParameter("conditionQuantity"+j+i)!=null && !request.getParameter("conditionQuantity"+j+i).equals("")){
													cbean.setQuantity(Integer.parseInt(request.getParameter("conditionQuantity"+j+i)));
												}
												if(request.getParameter("condQtyUOM1"+i)!=null || (!(request.getParameter("condQtyUOM1"+i).equals(""))) || request.getParameter("condQtyUOM1"+i).length()>0 ){
													qUom.setUomId(Integer.parseInt(request.getParameter("condQtyUOM1"+i)));
													cbean.setMasterUomTblByUomId(qUom);
												}											
												if(request.getParameter("conditionAmount"+j+i)!=null){
													cbean.setAmount(Double.parseDouble(request.getParameter("conditionAmount"+j+i)));
												}
												cbean.setUnit("INR");
												if(request.getParameter("conditionPer"+i)!=null){
													cbean.setPer(Integer.parseInt(request.getParameter("conditionPer"+i)));
												}
												// AS its value is(id, desc)
												if(request.getParameter("condPerUOM"+i)!=null && !request.getParameter("condPerUOM"+i).equals("") ){
													pUom.setUomId(Integer.parseInt(request.getParameter("condPerUOM"+i)));
													cbean.setMasterUomTblByUomId1(pUom);
												}
												if(cbean.getContractConditionId()!=null){
													util.update(cbean);
												}else{
													util.save(cbean);
												}
											}
										}
									}
								}
							}
						}
					}
				}
				if(updateFlag && updateItemFlag){
					request.setAttribute("status","Contract Updated successfully with id:-"+bean.getContractId());
				}else{
					request.setAttribute("status","Failed to update Contract");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}	
		}catch(Exception e){
			request.setAttribute("status","Transaction Failed");
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws Exception
	 */
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		return mapping.findForward("success");
	}
}