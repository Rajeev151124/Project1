package com.cgsl.neura.inventory;

import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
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

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.GeneralOrderConsumptionTbl;
import com.cgsl.neura.bean.IndentHeaderTbl;
import com.cgsl.neura.bean.IndentIssueHeaderTbl;
import com.cgsl.neura.bean.IndentIssueItemTbl;
import com.cgsl.neura.bean.IndentItemTbl;
import com.cgsl.neura.bean.IndentVO;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterGstTaxTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PharmacySaleGstTbl;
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
public class IndentDBAction extends DispatchAction {
	IndentDAO  dao  			= 	new IndentDAO();
	Utility	util				=	Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(IndentDBAction.class);
	DateFormat timeFormatter	=	new SimpleDateFormat("hh:mm:ss");
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
	public ActionForward checkMedicalDischargeStatus(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try{
			String episodeId 	= 	"";
			String medDisId 	= 	"";
			if(request.getParameter("patientId")!=null  && !request.getParameter("patientId").equals("") ){
				episodeId = util.getEpisodeId1(request.getParameter("patientId"));
				if(episodeId!=null && !episodeId.equals("")){
					medDisId = util.getSingleColumnFromTblWithTwoConditions("dischargeId","MedicalDischargeDetailsTbl", "episodeDetailsTbl.episodeId", episodeId, "cancelFlag", "0");
				}
			}
			response.setContentType("text/html");
			PrintWriter out 	= 	response.getWriter();
			out.flush();
			if(medDisId!=null && !medDisId.equals("")){
				response.getWriter().print("failure");
			}else{
				response.getWriter().print("success");
			}
			if(!response.isCommitted()) {
				return mapping.findForward("nursingWorkListDef");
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
	
	//Added For GeneralOrder
	public ActionForward createGeneralOrder(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		IndentVO	bean					=	null;
		EpisodeServiceRenderedTbl eps		=	null;
		GeneralOrderConsumptionTbl goc		=	null;
		MsMatServiceHeaderSpTbl mat			=	null;
		MasterDepartmentTbl mdt				=	null;
		MsMatServiceHeaderSpTbl mat1		=	null;
		EpisodeDetailsTbl	episode			=	null;
		PatientDetailsTbl 	pat				=	null;
		ArrayList	list					=	new ArrayList();
		ArrayList<EpisodeServiceRenderedTbl>	epsList					=	new ArrayList<EpisodeServiceRenderedTbl>();
		ArrayList<GeneralOrderConsumptionTbl>	gocList					=	new ArrayList<GeneralOrderConsumptionTbl>();
		SimpleDateFormat sdf				=	new SimpleDateFormat("dd/MM/yyyy");
		HttpSession	session					=	request.getSession(false);
		UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null ){
			genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		Date genDate = new Date(System.currentTimeMillis());
		String 		docNo					=	"";
		String 		episodeId				=	"";
		String 		patientId				=	"";
		Double		totAmt					=	0d;
		Double		totAmtByItem			=	0d;
		Double		lineItemAmnt			=	0d;
		int			lineItemQuant			=	0;
		String 		movType					=	"";
		String 		tabName 				= 	"";
		String 		storeId					=	"";
		MasterGstTaxTbl  cgst = null;
		MasterGstTaxTbl  sgst = null;
		MasterGstTaxTbl  igst = null;
		PharmacySaleGstTbl psgt = null;
		PharmacySaleGstTbl epsgt = null;
		try{
			if(request.getParameter("tabName")!=null && !request.getParameter("tabName").equals("")){
				tabName = request.getParameter("tabName");
			}
			EpisodePayerPlanTbl epPayer	=	util.getActivePayerPlanForPatient(patientId, episodeId);
			if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
				int length	=	Integer.parseInt(request.getParameter("matTblLength"));
				for(int i =1;i<=length;i++){
					bean 	= 	new IndentVO();
					if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("")){
						if(tabName.equalsIgnoreCase("Sale")){
							psgt = new PharmacySaleGstTbl();
							movType				=	"Sale";
							goc		=	new GeneralOrderConsumptionTbl();
							eps		=	new EpisodeServiceRenderedTbl();
							if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
								patientId			=	request.getParameter("patientId");
								bean.setPatientId(patientId);
								pat	=	new PatientDetailsTbl();
								pat.setPatientId(patientId);
								eps.setPatientDetailsTbl(pat);
								goc.setPatientDetailsTbl(pat);
								psgt.setPatientDetailsTbl(pat);
								if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
									episodeId	=	request.getParameter("episodeId");	
									
									if(episodeId!=null && !episodeId.equals("")){
										episode	=	new EpisodeDetailsTbl();
										episode.setEpisodeId(episodeId);
										eps.setEpisodeDetailsTbl(episode);
										eps.setProcessId(episodeId);
										goc.setEpisodeDetailsTbl(episode);
										psgt.setEpisodeDetailsTbl(episode);
									}	
								}
							}
							if(request.getParameter("procedureId"+i)!=null && !request.getParameter("procedureId"+i).equals("")){
								bean.setProcedureId(request.getParameter("procedureId"+i));
								mat1	=	new MsMatServiceHeaderSpTbl();
								mat1.setMaterialServiceSpId(request.getParameter("procedureId"+i));
								eps.setMsMatServiceHeaderSpTblByProcedureId(mat1);
								goc.setMsMatServiceHeaderSpTblByProcedureId(mat1);
							}
							if(request.getParameter("procedureName"+i)!=null && !request.getParameter("procedureName"+i).equals("")){
								bean.setProcedureName(request.getParameter("procedureName"+i));
								goc.setProcedureName(request.getParameter("procedureName"+i));
							}
							if(request.getParameter("materialId"+i)!=null && !request.getParameter("materialId"+i).equals("")){
								bean.setMaterialId(request.getParameter("materialId"+i));
								mat	=	new MsMatServiceHeaderSpTbl();
								mdt	=	new MasterDepartmentTbl();
								mat.setMaterialServiceSpId(request.getParameter("materialId"+i));
								eps.setMsMatServiceHeaderSpTbl(mat);
								goc.setMsMatServiceHeaderSpTblByMaterialServiceSpId(mat);
								MsMatServiceHeaderSpTbl ms	=	(MsMatServiceHeaderSpTbl)util.getObject("MsMatServiceHeaderSpTbl", "materialServiceSpId", request.getParameter("materialId"+i), 0, 0);
								mdt.setDeptId(ms.getMasterDepartmentTbl().getDeptId());
								eps.setMasterDepartmentTbl(mdt);
								goc.setMasterDepartmentTbl(mdt);
								eps.setMasterMaterialGroupSpTbl(ms.getMasterMaterialGroupSpTbl());
							}
							if(request.getParameter("materialDesc"+i)!=null && !request.getParameter("materialDesc"+i).equals("")){
								bean.setMaterialName(request.getParameter("materialDesc"+i));
							}
							if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
								bean.setUom(request.getParameter("UOM"+i));
								eps.setUom(request.getParameter("UOM"+i));
								goc.setUom(request.getParameter("UOM"+i));
							}
							if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
								//SimpleDateFormat expiryDate				=	new SimpleDateFormat("dd/MM/yyyy");
								String batchWithexpDate = request.getParameter("batchNo"+i);
								String values[] = batchWithexpDate.split(",");
								String batchNo  = values[0].toString();
								String mfgDate  = values[1].toString();
								String expDate  = values[2].toString();
								String mrp 		= values[3].toString();
								String quantity = values[4].toString();
								if(batchNo!=null && !batchNo.equals("")){
									bean.setBatchNo(batchNo);
									eps.setBatchNo(batchNo);
									goc.setBatchNo(batchNo);
								}
								if(mfgDate!=null && !mfgDate.equals("")){
									bean.setMfgDate(mfgDate);
									goc.setMfgDate(sdf.parse(mfgDate));
								}
								if(expDate!=null && !expDate.equals("")){
									bean.setExpDate(expDate);
									eps.setExpiryDate(sdf.parse(expDate));
									goc.setExpDate(sdf.parse(expDate));
								}
								if(mrp!=null && !mrp.equals("")){
									bean.setPrice(Double.parseDouble(mrp));
									lineItemAmnt	=	Double.parseDouble(mrp);
									eps.setServicePrice(lineItemAmnt);
									goc.setMrp(Float.parseFloat(mrp));
								}
								
								if(quantity!=null && !quantity.equals("")){
									bean.setQuantOnHand(Double.parseDouble(quantity));
									goc.setQtyOnHand(Long.parseLong(quantity));
								}
							}
							if(request.getParameter("ordRemarks")!=null && !request.getParameter("ordRemarks").equals("")){
								eps.setOrderedRemarks(request.getParameter("ordRemarks"));
								goc.setOrderedRemarks(request.getParameter("ordRemarks"));
							}
							if(request.getParameter("matPlant"+i)!=null && !request.getParameter("matPlant"+i).equals("")){
								bean.setPlant(request.getParameter("matPlant"+i));
								eps.setPlant(request.getParameter("matPlant"+i));
								goc.setPlant(request.getParameter("matPlant"+i));
							}
							MasterStoreTbl store	=	null;
							if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
								storeId		=	request.getParameter("fromStore");
								bean.setStore(request.getParameter("fromStore"));
								if(storeId!=null && !storeId.equals("")){
									store	=	new MasterStoreTbl();
									store.setStoreId(Integer.parseInt(storeId));
								}
							}
								/*if(request.getParameter("fromStore1")!=null && !request.getParameter("fromStore1").equals("")){
									bean.setBillDisply(request.getParameter("fromStore1"));
									
								}*/
							
							eps.setMasterStoreTbl(store);
							/*if(request.getParameter("fromStore1")!=null  && !request.getParameter("fromStore1").equals("")){
								eps.setBillDisplay(Integer.parseInt(request.getParameter("fromStore1")));
							}*/
							goc.setMasterStoreTbl(store);
					
						
							if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("")){
								bean.setReqQuant(Integer.parseInt(request.getParameter("reqdQuant"+i)));
								lineItemQuant	=	Integer.parseInt(request.getParameter("reqdQuant"+i));
								eps.setQuantity(lineItemQuant);
								goc.setRequiredQty(Long.parseLong(request.getParameter("reqdQuant"+i)));
								eps.setConfirmedQty(lineItemQuant);
								eps.setReturnQty(0l);
								eps.setPharmacyConfirmQuantity(0);
								eps.setServiceAvail((byte)1);
								eps.setAuthorizeFlag((byte)0);
								eps.setIsCompletelyPaid((byte)0);
								eps.setPriority((byte)0);
								eps.setDiscountFlag((byte)0);
								eps.setDeleteFlag((byte)1);
								eps.setBomId(0);
								eps.setPaymentFlag((byte)0);
								eps.setServiceStatus((byte)0);
								eps.setGeneratedDate(genDate);
								eps.setGeneratedTime(genDate);
								eps.setGeneratedBy(genBy);
								
								goc.setGeneratedBy(genBy);
								goc.setGeneratedDate(genDate);
								goc.setGeneratedTime(genDate);
								goc.setMovtype(movType);
								goc.setMovtype("Sale");
								eps.setCaptureFrom("GeneralOrder");
								goc.setSetCaptureFrom("GeneralOrder");
								psgt.setCaptureFrom("GeneralOrder");
								
								if(epPayer!=null){
									eps.setMsCustomerSpTbl(epPayer.getMsCustomerSpTbl());
									if(epPayer.getEpisodeDetailsTbl()!=null && epPayer.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
										eps.setEmpDetailsTblOnBehalfOrderBy(epPayer.getEpisodeDetailsTbl().getEmpDetailsTbl());
									}
								}
								
								//gst start
								//CGSTID
								if(request.getParameter("cgstId"+i)!=null && !request.getParameter("cgstId"+i).equals("")){
									cgst = new MasterGstTaxTbl();
									cgst.setGstTaxId(Integer.parseInt(request.getParameter("cgstId"+i)));
									goc.setCgstTaxId(cgst);
									psgt.setCgstTaxId(cgst);
								}
								//CGST AMT
								if(request.getParameter("cgstAmt"+i)!=null && !request.getParameter("cgstAmt"+i).equals("")){
									goc.setCgstItemAmt(Double.parseDouble(request.getParameter("cgstAmt"+i)));
									psgt.setCgstItemAmt(Double.parseDouble(request.getParameter("cgstAmt"+i)));
								}
								//SGSTID
								if(request.getParameter("sgstId"+i)!=null && !request.getParameter("sgstId"+i).equals("")){
									sgst = new MasterGstTaxTbl();
									sgst.setGstTaxId(Integer.parseInt(request.getParameter("sgstId"+i)));
									goc.setSgstTaxId(sgst);
									psgt.setSgstTaxId(sgst);
								}
								//SGST AMT
								if(request.getParameter("sgstAmt"+i)!=null && !request.getParameter("sgstAmt"+i).equals("")){
									goc.setSgstItemAmt(Double.parseDouble(request.getParameter("sgstAmt"+i)));
									psgt.setSgstItemAmt(Double.parseDouble(request.getParameter("sgstAmt"+i)));
								}
								//IGSTID
								if(request.getParameter("igstId"+i)!=null && !request.getParameter("igstId"+i).equals("")){
									igst = new MasterGstTaxTbl();
									igst.setGstTaxId(Integer.parseInt(request.getParameter("igstId"+i)));
									goc.setIgstTaxId(igst);
									psgt.setCgstTaxId(igst);
								}
								//IGST AMT
								if(request.getParameter("igstAmt"+i)!=null && !request.getParameter("igstAmt"+i).equals("")){
									goc.setIgstItemAmt(Double.parseDouble(request.getParameter("igstAmt"+i)));
									psgt.setIgstItemAmt(Double.parseDouble(request.getParameter("igstAmt"+i)));
								}
								//Item_rate_witout gst
								if(request.getParameter("rate"+i)!=null && !request.getParameter("rate"+i).equals("")){
									goc.setRateWiseAmt(Double.parseDouble(request.getParameter("rate"+i).toString()));
									psgt.setRateWithOutGst(Double.parseDouble(request.getParameter("rate"+i).toString()));
								}
							}
							Integer id = util.saveForID(psgt);
							if(id!=null && !id.equals("")){
								epsgt = new PharmacySaleGstTbl();
								epsgt.setPharSaleGstId(id);
								eps.setPharmacySaleGstTbl(epsgt);
								
							}
							
							totAmtByItem	=	lineItemAmnt*lineItemQuant;
							bean.setTotalPriceByItem(totAmtByItem);
							bean.setProfitCenterByItem(dao.getProfitCenter(bean.getMaterialId()));
							bean.setIndentedBy(user.getUserName());
							totAmt	=	totAmt+totAmtByItem;
							list.add(bean);
							if(episodeId!=null && !episodeId.equals("")){
								epsList.add(eps);
								gocList.add(goc);
							}else{
								request.setAttribute("status", "Patient Should Have a Open Episode");
								return mapping.findForward("failure");
							}
						}else{
							goc		=	new GeneralOrderConsumptionTbl();
							movType				=	"Consumption";
							if(request.getParameter("consumptionPatId")!=null && !request.getParameter("consumptionPatId").equals("")){
								patientId			=	request.getParameter("consumptionPatId");
								bean.setPatientId(patientId); 
								pat	=	new PatientDetailsTbl();
								pat.setPatientId(patientId);
								goc.setPatientDetailsTbl(pat);
								if(request.getParameter("consumptionEpisodeId")!=null && !request.getParameter("consumptionEpisodeId").equals("")){
									episodeId	=	request.getParameter("consumptionEpisodeId");	
									if(episodeId!=null && !episodeId.equals("")){
										episode	=	new EpisodeDetailsTbl();
										episode.setEpisodeId(episodeId);
										goc.setEpisodeDetailsTbl(episode);
									}	
								}
								bean.setPatientId(request.getParameter("consumptionPatId"));
							}
							if(request.getParameter("procedureId"+i)!=null && !request.getParameter("procedureId"+i).equals("")){
								bean.setProcedureId(request.getParameter("procedureId"+i));
								mat1	=	new MsMatServiceHeaderSpTbl();
								mat1.setMaterialServiceSpId(request.getParameter("procedureId"+i));
								goc.setMsMatServiceHeaderSpTblByProcedureId(mat1);
							}
							if(request.getParameter("procedureName"+i)!=null && !request.getParameter("procedureName"+i).equals("")){
								bean.setProcedureName(request.getParameter("procedureName"+i));
								goc.setProcedureName(request.getParameter("procedureName"+i));
							}
							if(request.getParameter("materialId"+i)!=null && !request.getParameter("materialId"+i).equals("")){
								bean.setMaterialId(request.getParameter("materialId"+i));
								MsMatServiceHeaderSpTbl mat2	=	new MsMatServiceHeaderSpTbl();
								mat2.setMaterialServiceSpId(request.getParameter("materialId"+i));
								goc.setMsMatServiceHeaderSpTblByMaterialServiceSpId(mat2);
								MsMatServiceHeaderSpTbl ms	=	(MsMatServiceHeaderSpTbl)util.getObject("MsMatServiceHeaderSpTbl", "materialServiceSpId", request.getParameter("materialId"+i), 0, 0);
								goc.setMasterDepartmentTbl(ms.getMasterDepartmentTbl());
							}
							if(request.getParameter("materialDesc"+i)!=null && !request.getParameter("materialDesc"+i).equals("")){
								bean.setMaterialName(request.getParameter("materialDesc"+i));
							}
							if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
								bean.setUom(request.getParameter("UOM"+i));
								goc.setUom(request.getParameter("UOM"+i));
							}
							if(request.getParameter("batchNo"+i)!=null && !request.getParameter("batchNo"+i).equals("")){
								String batchWithexpDate = request.getParameter("batchNo"+i);
								String values[] = batchWithexpDate.split(",");
								String batchNo  = values[0].toString();
								String mfgDate  = values[1].toString();
								String expDate  = values[2].toString();
								String mrp 		= values[3].toString();
								String quantity = values[4].toString();
							
								if(batchNo!=null && !batchNo.equals("")){
									bean.setBatchNo(batchNo);
									goc.setBatchNo((batchNo));
								}
								if(quantity!=null && !quantity.equals("")){
									bean.setQuantOnHand(Double.parseDouble(quantity));
									goc.setQtyOnHand(Long.parseLong(quantity));
								}
								if(mrp!=null && !mrp.equals("")){
									bean.setPrice(Double.parseDouble(mrp));
									lineItemAmnt	=	Double.parseDouble(mrp);
									goc.setMrp(Float.parseFloat(mrp));
								}
								if(mfgDate!=null && !mfgDate.equals("")){
									bean.setMfgDate(mfgDate);
									goc.setMfgDate(sdf.parse(mfgDate));
								}
								if(expDate!=null && !expDate.equals("")){
									bean.setExpDate(expDate);
									goc.setExpDate(sdf.parse(expDate));
								}
							}
							
							if(request.getParameter("matPlant"+i)!=null && !request.getParameter("matPlant"+i).equals("")){
								bean.setPlant(request.getParameter("matPlant"+i));
								goc.setPlant(request.getParameter("matPlant"+i));
							}
							if(request.getParameter("ordRemarks")!=null && !request.getParameter("ordRemarks").equals("")){
								goc.setOrderedRemarks(request.getParameter("ordRemarks"));
							}
							MasterStoreTbl store	=	null;
							if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
								storeId		=	request.getParameter("fromStore");
								bean.setStore(request.getParameter("fromStore"));
								if(storeId!=null && !storeId.equals("")){
									store	=	new MasterStoreTbl();
									store.setStoreId(Integer.parseInt(storeId));
								}
							}
							goc.setMasterStoreTbl(store);
							/*if(request.getParameter("fromStore1")!=null && !request.getParameter("fromStore").equals("")){
								bean.setBillDisply(request.getParameter("fromStore1"));
								
							}*/
							if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("")){
								bean.setReqQuant(Integer.parseInt(request.getParameter("reqdQuant"+i)));
								lineItemQuant	=	Integer.parseInt(request.getParameter("reqdQuant"+i));
								goc.setRequiredQty(Long.parseLong(request.getParameter("reqdQuant"+i)));
								goc.setGeneratedDate(genDate);
								goc.setGeneratedTime(genDate);
								goc.setGeneratedBy(genBy);
								goc.setSetCaptureFrom("GeneralOrder");
								goc.setMovtype(movType);
							}
							//gst start
							//CGSTID
							if(request.getParameter("cgstId"+i)!=null && !request.getParameter("cgstId"+i).equals("")){
								cgst = new MasterGstTaxTbl();
								cgst.setGstTaxId(Integer.parseInt(request.getParameter("cgstId"+i)));
								goc.setCgstTaxId(cgst);
								
							}
							//CGST AMT
							if(request.getParameter("cgstAmt"+i)!=null && !request.getParameter("cgstAmt"+i).equals("")){
								goc.setCgstItemAmt(Double.parseDouble(request.getParameter("cgstAmt"+i)));
							}
							//SGSTID
							if(request.getParameter("sgstId"+i)!=null && !request.getParameter("sgstId"+i).equals("")){
								sgst = new MasterGstTaxTbl();
								sgst.setGstTaxId(Integer.parseInt(request.getParameter("sgstId"+i)));
								goc.setSgstTaxId(sgst);
							}
							//SGST AMT
							if(request.getParameter("sgstAmt"+i)!=null && !request.getParameter("sgstAmt"+i).equals("")){
								goc.setSgstItemAmt(Double.parseDouble(request.getParameter("sgstAmt"+i)));
							}
							//IGSTID
							if(request.getParameter("igstId"+i)!=null && !request.getParameter("igstId"+i).equals("")){
								igst = new MasterGstTaxTbl();
								igst.setGstTaxId(Integer.parseInt(request.getParameter("igstId"+i)));
								goc.setIgstTaxId(igst);
							}
							//IGST AMT
							if(request.getParameter("igstAmt"+i)!=null && !request.getParameter("igstAmt"+i).equals("")){
								goc.setIgstItemAmt(Double.parseDouble(request.getParameter("igstAmt"+i)));
							}
							totAmtByItem	=	lineItemAmnt*lineItemQuant;
							bean.setTotalPriceByItem(totAmtByItem);
							bean.setProfitCenterByItem(dao.getProfitCenter(bean.getMaterialId()));
							bean.setIndentedBy(user.getUserName());
							totAmt	=	totAmt+totAmtByItem;
							list.add(bean);
							if(episodeId!=null && !episodeId.equals("") || tabName.equalsIgnoreCase("DepartmentalConsumptions")){
								gocList.add(goc);
							}else{
								request.setAttribute("status", "Patient Should Have a Open Episode");
								return mapping.findForward("failure");
							}
						}
					}
				}//For Loop Close
				docNo = dao.saveAndUpdateStockOfGeneralOrderProcess(list,gocList,epsList,storeId);
				response.getWriter().print(docNo);
				
			}	
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("failure");
	}
	
	public ActionForward searchMaterialForSale(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		ArrayList list = null;
		String patientId = "";
		String fromDate	= "";
		String toDate	= "";
		String matId	= "";
		try {
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				patientId = request.getParameter("patientId");
			}
			if(request.getParameter("frmDate")!=null && !request.getParameter("frmDate").equals("")){
				fromDate = request.getParameter("frmDate");
			}
			if(request.getParameter("toDate")!=null && !request.getParameter("toDate").equals("")){
				toDate = request.getParameter("toDate");
			}
			if(request.getParameter("material1")!=null && !request.getParameter("material1").equals("")){
				matId = request.getParameter("material1");
			}
			list			=	(ArrayList) util.searchMaterialsForSale(patientId,fromDate,toDate,matId);
			request.setAttribute("saleMaterialList",list );
			request.setAttribute("patientId", request.getParameter("patientId"));
			request.setAttribute("fromDate", request.getParameter("frmDate"));
			request.setAttribute("toDate", request.getParameter("toDate"));
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("searchGenOrder");
	}
	/**
	 * @author Sandeep
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	
	public ActionForward searchMaterialForConsumption(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		ArrayList list 			= null;
		String forward			= 	"searchGenOrder";
		try{
			String tabName 			= 	"";
			String id				=	null;
			String fdate			=	"";
			String tdate			=	"";
			String patId			=	"";
			String matId			=	""; 
			String checkValue		=   "";
			if(request.getParameter("tabName")!=null && !request.getParameter("tabName").equals("")){
				tabName = request.getParameter("tabName");
				
			}
			if((tabName.equalsIgnoreCase("PatientConsumptions")) || (tabName.equalsIgnoreCase("DepartmentalConsumptions"))){
				if(tabName.equalsIgnoreCase("PatientConsumptions")){
					id		=	request.getParameter("fromStore2");
					matId	=	request.getParameter("material2");
					patId	=	request.getParameter("consumptionPatId");
					fdate	=	request.getParameter("frmDateCon");
					tdate	=	request.getParameter("toDateCon");
					checkValue	=	request.getParameter("check2");
					
				}else{
					id		=	request.getParameter("fromStore3");
					matId	=	request.getParameter("material3");
					fdate	=	request.getParameter("frmDateDeptCon");
					tdate	=	request.getParameter("toDateDeptCon");
					checkValue	=	request.getParameter("check3");
				}
			}
			
			if(request.getParameter("requestFrom")!=null && !request.getParameter("requestFrom").equals("") && request.getParameter("requestFrom").equalsIgnoreCase("generalOrderReturn")){
				forward = "returnGeneralOrder";
			}
			
			if(checkValue!=null && !checkValue.equals("")){
				checkValue = "yes";
			}else{
				checkValue = "no";
			}
			
			list	= (ArrayList) util.searchMaterialsForConsumption(patId,id,fdate,tdate,matId,checkValue);
			request.setAttribute("storeDesc", request.getParameter("fromStore"));
			request.setAttribute("consumptionList",list );
			request.setAttribute("frmConDate",fdate );
			request.setAttribute("toConDate",tdate );
			
			request.setAttribute("tabName",tabName );
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward(forward);
	}
	
	public ActionForward createReturnOrder(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		IndentVO	bean					=	null;
		EpisodeServiceRenderedTbl eps		=	new EpisodeServiceRenderedTbl();
		GeneralOrderConsumptionTbl goc		=	new GeneralOrderConsumptionTbl();
		ArrayList	list					=	new ArrayList();
		ArrayList<EpisodeServiceRenderedTbl>	epsList					=	new ArrayList<EpisodeServiceRenderedTbl>();
		ArrayList<GeneralOrderConsumptionTbl>	gocList					=	new ArrayList<GeneralOrderConsumptionTbl>();
		HttpSession	session					=	request.getSession(false);
		UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null){
			genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		Date genDate = new Date(System.currentTimeMillis());
		String 		docNo					=	"";
		String 		episodeId				=	"";
		String 		patientId				=	"";	
		//boolean 	flag					=	false;
		Double		totAmt					=	0d;
		Double		totAmtByItem			=	0d;
		Double		lineItemAmnt			=	0d;
		String 		movType					=	"";
		String 		tabName 				= 	"";
		String 		orderId					=	"";
		String 		storeId					=	"";
		boolean gocFlag						=	false;
		try{
			if(request.getParameter("tabName")!=null && !request.getParameter("tabName").equals("")){
				tabName = request.getParameter("tabName");
			}
			if((request.getParameter("saleTblLength")!=null && !request.getParameter("saleTblLength").equals(""))||(request.getParameter("patconsumptionTblLength")!=null && !request.getParameter("patconsumptionTblLength").equals(""))||(request.getParameter("deptconsumptionTblLength")!=null && !request.getParameter("deptconsumptionTblLength").equals(""))){
				int length	=	0;
				if((!request.getParameter("saleTblLength").equals("0") && !request.getParameter("saleTblLength").equals(""))){
					length	=	Integer.parseInt(request.getParameter("saleTblLength"));
				}else if((!request.getParameter("patconsumptionTblLength").equals("0") && !request.getParameter("patconsumptionTblLength").equals(""))){
					length	=	Integer.parseInt(request.getParameter("patconsumptionTblLength"));
				}else if((!request.getParameter("deptconsumptionTblLength").equals("0") && !request.getParameter("deptconsumptionTblLength").equals(""))){
					length	=	Integer.parseInt(request.getParameter("deptconsumptionTblLength"));
				}
				for(int i =1;i<=length;i++){
					bean = new IndentVO();
					if(tabName.equalsIgnoreCase("Sale")){
						int 		reqQty					=	0;
						Long 		retQty					=	null;
						int 		result					=	0;
						Long 		result1					=	null;
						int			lineItemQuant			=	0;
						if(request.getParameter("retQuantityInSale"+i)!=null && !request.getParameter("retQuantityInSale"+i).equals("")){
							if(request.getParameter("orderId"+i)!=null && !request.getParameter("orderId"+i).equals("")){
								orderId = request.getParameter("orderId"+i);
								eps		=	(EpisodeServiceRenderedTbl)util.getObjectWithTwoConditions("EpisodeServiceRenderedTbl", "serviceRenderedId", orderId, "", "");
								goc		=	(GeneralOrderConsumptionTbl)util.getObjectWithTwoConditions("GeneralOrderConsumptionTbl", "episodeServiceRenderedTbl.serviceRenderedId", orderId, "", "");
							}
							if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
								patientId			=	request.getParameter("patientId");
								bean.setPatientId(patientId);
								movType				=	"Sale";
								if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
									episodeId	=	request.getParameter("episodeId");	
								}
							}
							if(request.getParameter("procedureId"+i)!=null && !request.getParameter("procedureId"+i).equals("")){
								bean.setProcedureId(request.getParameter("procedureId"+i));
							}
							if(request.getParameter("procedureName"+i)!=null && !request.getParameter("procedureName"+i).equals("")){
								bean.setProcedureName(request.getParameter("procedureName"+i));
							}
							if(request.getParameter("materialName"+i)!=null && !request.getParameter("materialName"+i).equals("")){
								bean.setMaterialId(request.getParameter("materialName"+i));
							}
							if(request.getParameter("materialDesc"+i)!=null && !request.getParameter("materialDesc"+i).equals("")){
								bean.setMaterialName(request.getParameter("materialDesc"+i));
							}
							if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
								bean.setUom(request.getParameter("UOM"+i));
							}
							if(request.getParameter("batch"+i)!=null && !request.getParameter("batch"+i).equals("")){
								bean.setBatchNo(request.getParameter("batch"+i));
							}
							if(request.getParameter("retRemarks")!=null && !request.getParameter("retRemarks").equals("")){
								eps.setReturnRemarks(request.getParameter("retRemarks"));
								if(goc!=null){
									goc.setReturnRemarks(request.getParameter("retRemarks"));
								}
							}
							if(request.getParameter("quantOnHand"+i)!=null && !request.getParameter("quantOnHand"+i).equals("")){
								bean.setQuantOnHand(Double.parseDouble(request.getParameter("quantOnHand"+i)));
							}
							if(request.getParameter("matPlant1"+i)!=null && !request.getParameter("matPlant1"+i).equals("")){
								bean.setPlant(request.getParameter("matPlant1"+i));
							}
							MasterStoreTbl store	=	null;
							if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
								storeId		=	request.getParameter("fromStore");
								bean.setStore(request.getParameter("fromStore"));
								if(storeId!=null && !storeId.equals("")){
									store	=	new MasterStoreTbl();
									store.setStoreId(Integer.parseInt(storeId));
								}
							}
							eps.setMasterStoreTbl(store);
							if(goc!=null)
								goc.setMasterStoreTbl(store);
							if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
								bean.setPrice(Double.parseDouble(request.getParameter("mrp"+i)));
								lineItemAmnt	=	Double.parseDouble(request.getParameter("mrp"+i));
							}
							if(request.getParameter("mfgDate"+i)!=null && !request.getParameter("mfgDate"+i).equals("")){
								bean.setMfgDate(request.getParameter("mfgDate"+i));
							}
							if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
								bean.setExpDate(request.getParameter("expDate"+i));
							}
							reqQty	=	eps.getQuantity();
							retQty	=	eps.getReturnQty();
							if(retQty==null){
								retQty=0L;
							}
							if(((request.getParameter("retQuantityInSale"+i)!=null && !request.getParameter("retQuantityInSale"+i).equals("")) )){
								if((request.getParameter("retQuantityInSale"+i)!=null && !(request.getParameter("retQuantityInSale"+i).equals("")))){
									
									bean.setRetQuant(Integer.parseInt(request.getParameter("retQuantityInSale"+i)));
									lineItemQuant	=	Integer.parseInt(request.getParameter("retQuantityInSale"+i));
									
								}
								String d	=	String.valueOf(lineItemQuant);
								if(d!=null && !d.equals("")){
									//result		=	reqQty-lineItemQuant;
									result		=	reqQty-(lineItemQuant+retQty.intValue());
									result1		=	retQty+lineItemQuant;
								}
								eps.setConfirmedQty(result);
								eps.setReturnQty((result1));
								eps.setPharmacyConfirmQuantity(result1.intValue());
								if(goc!=null)
								goc.setReturnQty(result1);
								goc.setReturnedBy(genBy);
								goc.setReturnedDate(genDate);
								//CGST AMT
								PharmacySaleGstTbl pstbl = (PharmacySaleGstTbl)util.getObject("PharmacySaleGstTbl", "pharSaleGstId", eps.getPharmacySaleGstTbl().getPharSaleGstId().toString(), 0, 0l);
								if(request.getParameter("cgstAmt"+i)!=null && !request.getParameter("cgstAmt"+i).equals("")){
									goc.setCgstItemAmt(Double.parseDouble(request.getParameter("cgstAmt"+i)));
									if(pstbl!=null){
										pstbl.setCgstItemAmt(Double.parseDouble(request.getParameter("cgstAmt"+i)));
									}
								}
								
								//SGST AMT
								if(request.getParameter("sgstAmt"+i)!=null && !request.getParameter("sgstAmt"+i).equals("")){
									goc.setSgstItemAmt(Double.parseDouble(request.getParameter("sgstAmt"+i)));
									if(pstbl!=null){
										pstbl.setSgstItemAmt(Double.parseDouble(request.getParameter("sgstAmt"+i)));
									}
								}
								//IGST AMT
								if(request.getParameter("igstAmt"+i)!=null && !request.getParameter("igstAmt"+i).equals("")){
									goc.setIgstItemAmt(Double.parseDouble(request.getParameter("igstAmt"+i)));
									if(pstbl!=null){
										pstbl.setIgstItemAmt(Double.parseDouble(request.getParameter("igstAmt"+i)));
									}
								}
								if(pstbl!=null){
									util.update(pstbl);
								}
							}
							
							totAmtByItem	=	lineItemAmnt*lineItemQuant;
							bean.setTotalPriceByItem(totAmtByItem);
							bean.setProfitCenterByItem(dao.getProfitCenter(bean.getMaterialId()));
							bean.setIndentedBy(user.getUserName());
							totAmt	=	totAmt+totAmtByItem;
							list.add(bean);
							if(episodeId!=null && !episodeId.equals("")){
								epsList.add(eps);
								gocList.add(goc);
							}else{
								request.setAttribute("status", "Patient Should Have a Open Episode");
								return mapping.findForward("failure");
							}
						}								
					}else{
						Long 		retQty					=	null;
						Long 		result1					=	null;
						Long 	lineItemQuant				=	null;
						String returnRemarks = "";
						if(request.getParameter("retRemarks")!=null && !request.getParameter("retRemarks").equals("")){
							returnRemarks = request.getParameter("retRemarks");
						}
						if(((request.getParameter("retQuantityInPat"+i)!=null && !request.getParameter("retQuantityInPat"+i).equals(""))) || (request.getParameter("retQuantityInDept"+i)!=null && !request.getParameter("retQuantityInDept"+i).equals(""))){
							if(request.getParameter("orderId"+i)!=null && !request.getParameter("orderId"+i).equals("")){
								orderId = request.getParameter("orderId"+i);
								goc		=	(GeneralOrderConsumptionTbl)util.getObjectWithTwoConditions("GeneralOrderConsumptionTbl", "orderId", orderId, "", "");
							}
							movType				=	"Consumption";
							if(request.getParameter("consumptionPatId")!=null && !request.getParameter("consumptionPatId").equals("")){
								patientId			=	request.getParameter("consumptionPatId");
								bean.setPatientId(patientId);
								if(request.getParameter("consumptionEpisodeId")!=null && !request.getParameter("consumptionEpisodeId").equals("")){
									episodeId	=	request.getParameter("consumptionEpisodeId");	
								}
							}
							if(request.getParameter("procedureId"+i)!=null && !request.getParameter("procedureId"+i).equals("")){
								bean.setProcedureId(request.getParameter("procedureId"+i));
							}
							if(request.getParameter("procedureName"+i)!=null && !request.getParameter("procedureName"+i).equals("")){
								bean.setProcedureName(request.getParameter("procedureName"+i));
							}
							if(request.getParameter("materialName"+i)!=null && !request.getParameter("materialName"+i).equals("")){
								bean.setMaterialId(request.getParameter("materialName"+i));
							}
							if(request.getParameter("materialDesc"+i)!=null && !request.getParameter("materialDesc"+i).equals("")){
								bean.setMaterialName(request.getParameter("materialDesc"+i));
							}
							if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
								bean.setUom(request.getParameter("UOM"+i));
							}
							if(request.getParameter("batch"+i)!=null && !request.getParameter("batch"+i).equals("")){
								bean.setBatchNo(request.getParameter("batch"+i));
							}
							if(request.getParameter("quantOnHand"+i)!=null && !request.getParameter("quantOnHand"+i).equals("")){
								bean.setQuantOnHand(Double.parseDouble(request.getParameter("quantOnHand"+i)));
							}
							if(request.getParameter("matPlant"+i)!=null && !request.getParameter("matPlant"+i).equals("")){
								bean.setPlant(request.getParameter("matPlant"+i));
							}
							MasterStoreTbl store	=	null;
							if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
								storeId		=	request.getParameter("fromStore");
								bean.setStore(request.getParameter("fromStore"));
								if(storeId!=null && !storeId.equals("")){
									store	=	new MasterStoreTbl();
									store.setStoreId(Integer.parseInt(storeId));
								}
							}
							eps.setMasterStoreTbl(store);
							if(request.getParameter("mrp"+i)!=null && !request.getParameter("mrp"+i).equals("")){
								bean.setPrice(Double.parseDouble(request.getParameter("mrp"+i)));
								lineItemAmnt	=	Double.parseDouble(request.getParameter("mrp"+i));
							}
							if(request.getParameter("mfgDate"+i)!=null && !request.getParameter("mfgDate"+i).equals("")){
								bean.setMfgDate(request.getParameter("mfgDate"+i));
							}
							if(request.getParameter("expDate"+i)!=null && !request.getParameter("expDate"+i).equals("")){
								bean.setExpDate(request.getParameter("expDate"+i));
							}
							
							retQty	=	goc.getReturnQty();
							if(retQty==null){
								retQty=0L;
							}
							if(((request.getParameter("retQuantityInPat"+i)!=null && !request.getParameter("retQuantityInPat"+i).equals(""))) || (request.getParameter("retQuantityInDept"+i)!=null && !request.getParameter("retQuantityInDept"+i).equals(""))){
								if((request.getParameter("retQuantityInPat"+i)!=null && !(request.getParameter("retQuantityInPat"+i).equals("")))){
									bean.setRetQuant(Integer.parseInt(request.getParameter("retQuantityInPat"+i)));
									lineItemQuant	=	Long.parseLong(request.getParameter("retQuantityInPat"+i));
									
								}else if(request.getParameter("retQuantityInDept"+i)!=null && !request.getParameter("retQuantityInDept"+i).equals("")){
									bean.setRetQuant(Integer.parseInt(request.getParameter("retQuantityInDept"+i)));
									lineItemQuant	=	Long.parseLong(request.getParameter("retQuantityInDept"+i));
								}	
								if(lineItemQuant!=null && !lineItemQuant.equals("")){
									result1		=	retQty + lineItemQuant;
								}
								goc.setReturnQty(result1);
								goc.setReturnRemarks(returnRemarks);
								goc.setReturnedBy(genBy);
								goc.setReturnedDate(genDate);
								//CGST AMT
								if(request.getParameter("cgstAmt"+i)!=null && !request.getParameter("cgstAmt"+i).equals("")){
									goc.setCgstItemAmt(Double.parseDouble(request.getParameter("cgstAmt"+i)));
								}
								
								//SGST AMT
								if(request.getParameter("sgstAmt"+i)!=null && !request.getParameter("sgstAmt"+i).equals("")){
									goc.setSgstItemAmt(Double.parseDouble(request.getParameter("sgstAmt"+i)));
								}
								//IGST AMT
								if(request.getParameter("igstAmt"+i)!=null && !request.getParameter("igstAmt"+i).equals("")){
									goc.setIgstItemAmt(Double.parseDouble(request.getParameter("igstAmt"+i)));
								}
							}
							totAmtByItem	=	lineItemAmnt*lineItemQuant;
							bean.setTotalPriceByItem(totAmtByItem);
							bean.setProfitCenterByItem(dao.getProfitCenter(bean.getMaterialId()));
							bean.setIndentedBy(user.getUserName());
							totAmt	=	totAmt+totAmtByItem;
							list.add(bean);
							if((episodeId!=null && !episodeId.equals("")) || tabName.equalsIgnoreCase("DepartmentalConsumptions")){
								gocList.add(goc);
							}else{
								request.setAttribute("status", "Patient Should Have a Open Episode");
								return mapping.findForward("failure");
							}
						
						}
				}
			}	
			if(movType.equals("Consumption")){//For Consumption - departmental consumables
				docNo	=	dao.returnIndentMaterialStockForSaleRConsumption(list,storeId,genBy);
			}else{//for patient - sale
				docNo	=	dao.returnIndentMaterialStockForSaleRConsumption(list,storeId,genBy);
			}
			if(!docNo.equals("")){
				String temp[]	=	docNo.split("&");
				if(temp!=null && temp.length>0 && temp[0]!=null && temp[0].equals("Message in Failure")){
					response.getWriter().print(docNo);
				}else{
					if(!patientId.equals("") || tabName.equalsIgnoreCase("DepartmentalConsumptions")){
						if(tabName.equalsIgnoreCase("Sale")){
							if(epsList!=null && epsList.size()>0){
								for(EpisodeServiceRenderedTbl esr:epsList){
									util.update(esr);
								}
							}
							if(gocList!=null && gocList.size()>0){
								for(GeneralOrderConsumptionTbl gocl:gocList){
									gocFlag = util.update(gocl);
								}
							}
							if(gocFlag){
								response.getWriter().print("Stock Return Successfully To Patient "+patientId);
							}else{
								response.getWriter().print("Stock Return Failed To Patient "+patientId);
							}
						}else{
							if(gocList!=null && gocList.size()>0){
								for(GeneralOrderConsumptionTbl gocl:gocList){
									gocFlag = util.update(gocl);
								}
							}
							if(gocFlag){
								response.getWriter().print("Stock Return Successfully For Consumption/Departmental ");
							}else{
								response.getWriter().print("Stock Return Failed For Consumption/Departmental ");
							}
						}
					}
				}
			}else{
				response.getWriter().print("Failed To Return Stock");
			}
				
			request.setAttribute("tabName",tabName );
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return mapping.findForward("failure");
	}
	public ActionForward createIndent(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		HttpSession	session					=	request.getSession(false);
		UserProfilesTbl user				=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy						=	user.getUserName()+"-";
		if(user.getEmpDetailsTbl()!=null){
			genBy =	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		try{
			IndentHeaderTbl indentbean					=  new IndentHeaderTbl();
			MasterStoreTbl masterstoretbl           	=  null;
			MasterStoreTbl masterstoretbl1          	=  null;
			IndentItemTbl indentitem                	=  null;
			MsMatServiceHeaderSpTbl msserviceheadersp	=  new MsMatServiceHeaderSpTbl();
			
			int countrows=Integer.parseInt(request.getParameter("matTblLength"));
			if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
				
				masterstoretbl = new MasterStoreTbl();
				masterstoretbl.setStoreId(Integer.parseInt(request.getParameter("fromStore")));
				 indentbean.setMasterStoreTblforfromstore(masterstoretbl);
			}
			if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
				masterstoretbl1 = new MasterStoreTbl();
				
				masterstoretbl1.setStoreId(Integer.parseInt(request.getParameter("toStore")));
				indentbean.setMasterStoreTblfortostore(masterstoretbl1);
			}
			if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
				 
				SimpleDateFormat sd			=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				String dateTime = request.getParameter("date")+" "+ request.getParameter("time");
				Date date=new Date();
				indentbean.setGeneratedDate(date);
				indentbean.setGeneratedTime(sd.parse(dateTime));
				
			}
			
			if(request.getParameter("loginBy")!=null && !request.getParameter("loginBy").equals("")){
				
				indentbean.setLoginBy(request.getParameter("loginBy"));
			}
			if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")){
				
				indentbean.setRemarks(request.getParameter("remarks").toString());
			}
			if(countrows>0){
			    indentbean.setStatus("pending");
			}
		    indentbean.setCancelledFlag("0");
		    indentbean.setGeneratedBy(genBy);
		     util.save(indentbean);
		    Long indentheaderid=indentbean.getIndentHeaderId();
		    
			for(int i=1;i<=countrows;i++){
				
				if(request.getParameter("check"+i)!=null && !request.getParameter("check"+i).equals("")){
					indentitem = new IndentItemTbl();
					
					if(request.getParameter("materialName"+i)!=null && !request.getParameter("materialName"+i).equals("")){
						msserviceheadersp.setMaterialServiceSpId(request.getParameter("materialName"+i));
						indentitem.setMsMatServiceHeaderSpTbl(msserviceheadersp);
					}
					
					if(request.getParameter("materialDesc"+i)!=null && !request.getParameter("materialDesc"+i).equals("")){
						indentitem.setDescription(request.getParameter("materialDesc"+i));
					}
					
					if(request.getParameter("UOM"+i)!=null && !request.getParameter("UOM"+i).equals("")){
						indentitem.setUom(request.getParameter("UOM"+i));
					}
					
					if(request.getParameter("quantOnHand"+i)!=null && !request.getParameter("quantOnHand"+i).equals("")){
						indentitem.setQuantityOnHand(Long.parseLong(request.getParameter("quantOnHand"+i)));
					}
					
					if(request.getParameter("reqdQuant"+i)!=null && !request.getParameter("reqdQuant"+i).equals("")){
						indentitem.setRequiredQuantity(Long.parseLong(request.getParameter("reqdQuant"+i)));
						indentitem.setIssueQty(0l);
					}
					
					if(request.getParameter("matPlant"+i)!=null && !request.getParameter("matPlant"+i).equals("")){
						indentitem.setPlant(request.getParameter("matPlant"+i));
					}
					if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
						indentitem.setStore(request.getParameter("fromStore"));
					}
					indentitem.setIndentHeaderTbl(indentbean);
					indentitem.setDeleteFlag("0");
					indentitem.setApproveFlag("0");
					indentitem.setGeneratedBy(genBy);
					indentitem.setGeneratedDate(new Date(System.currentTimeMillis()));
					indentitem.setGeneratedTime(new Date(System.currentTimeMillis()));
					util.save(indentitem);
				}
			}
		    if(String.valueOf(indentheaderid)!=null && !"".equals(String.valueOf(indentheaderid))){
			    request.setAttribute("status", "Indent Raised with Indent Number :"+String.valueOf(indentheaderid));
		    }else{
			    request.setAttribute("status", "Failed To Raise Indent");
			   
		    }
			response.getWriter().print(String.valueOf(indentheaderid));
		    response.setContentType("text/html");
	        PrintWriter out 				= 	response.getWriter();
	        out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
		    } else {
		    	return null;
		    }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);

		}
		return mapping.findForward("failure");
	}
	// Add approveCreateIndent for Stock Increase in Sub Store By Pallavi
	public ActionForward approveCreateIndent(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		String 	indentClearenceNo					=	"";
		ArrayList<IndentIssueItemTbl> list			=	new ArrayList<IndentIssueItemTbl>();
		try{
			IndentIssueHeaderTbl indentIssuebean	=   null;
			IndentHeaderTbl indentbean				=	null;
			IndentIssueItemTbl itemBean				=	null;
			MsMatServiceHeaderSpTbl mmserhead		=	null;
			boolean update 							=   false;
			int tableLength							= 	0;
			long issuedQty							= 	0l;
			long totalOrderQty						=	0l;
			long totalIssuedQty						=	0l;
			String fromStoreId						=	"";
			String itemId							=	"";
			String indentHeaderId					=	"";
			String indentIssueHeaderId				=	"";
			String genBy							=	"";
			String date								=	"";
			String dateTime							=	"";
			HttpSession session						=	request.getSession(false);
			UserProfilesTbl user					= 	(UserProfilesTbl)session.getAttribute("LoginDetails");
			genBy = user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null){
				genBy = genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
			}
			if(request.getParameter("indentissueHeaderId")!=null && !request.getParameter("indentissueHeaderId").equals("")){
				indentIssueHeaderId	=	request.getParameter("indentissueHeaderId").toString();
				indentIssuebean		= (IndentIssueHeaderTbl) util.getObject("IndentIssueHeaderTbl", "indentIssueHeaderId", "", 0, Long.parseLong(request.getParameter("indentissueHeaderId")));
	            indentHeaderId		=	indentIssuebean.getIndentHeaderTbl().getIndentHeaderId().toString();
	            indentbean		= (IndentHeaderTbl) util.getObject("IndentHeaderTbl", "indentHeaderId", "", 0, Long.parseLong(indentHeaderId));
	            if(request.getParameter("loginUserBy")!=null && !request.getParameter("loginUserBy").equals("")){
	            	indentbean.setApprovedBy(request.getParameter("loginUserBy"));
				}
	            if(request.getParameter("loginUserBy")!=null && !request.getParameter("loginUserBy").equals("")){
	        	   indentIssuebean.setApprovedBy(request.getParameter("loginUserBy"));
				}
			}
			indentIssueHeaderId=indentIssuebean.getIndentIssueHeaderId().toString();
			if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
				tableLength = Integer.parseInt(request.getParameter("matTblLength"));
				for(int i=1; i<=tableLength; i++) {
					if(request.getParameter("check"+i)!=null && request.getParameter("check"+i).equals("on")){//Only checked
						if(request.getParameter("indentIssueItemId"+i)!=null && !request.getParameter("indentIssueItemId"+i).equals("")){
							itemBean = (IndentIssueItemTbl)util.getObjectWithTwoConditions("IndentIssueItemTbl", "indentIssueItemId", request.getParameter("indentIssueItemId"+i), "", "");
							
							if(request.getParameter("materialID"+i)!=null && !request.getParameter("materialID"+i).equals("")){
								mmserhead		=	new MsMatServiceHeaderSpTbl();
								mmserhead.setMaterialServiceSpId(request.getParameter("materialID"+i));
								itemBean.setMsMatServiceHeaderSpTbl(mmserhead);
							}
							if(request.getParameter("indentIssueItemId"+i)!=null && !request.getParameter("indentIssueItemId"+i).equals("")){
								itemId=request.getParameter("indentIssueItemId"+i);
								itemBean.setIndentIssueItemId(Long.parseLong(request.getParameter("indentIssueItemId"+i)));
							}
							if(request.getParameter("uom"+i)!=null && !request.getParameter("uom"+i).equals("")){
								itemBean.setUom(request.getParameter("uom"+i));
							}
							if(request.getParameter("quantitiOnHand"+i)!=null && !request.getParameter("quantitiOnHand"+i).equals("")){
								itemBean.setQuantityOnHand(Long.parseLong(request.getParameter("quantitiOnHand"+i)));
							}
							if(request.getParameter("orderQuantity"+i)!=null && !request.getParameter("orderQuantity"+i).equals("")){
								itemBean.setRequestQty(Long.parseLong(request.getParameter("orderQuantity"+i)));
							}
							if(request.getParameter("approvedQuantity"+i)!=null && !request.getParameter("approvedQuantity"+i).equals("")){
								issuedQty	=	Long.parseLong(request.getParameter("approvedQuantity"+i));
								itemBean.setTotalissueQty(issuedQty);
							}
							//sending Main store to SAP
							if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
								fromStoreId		=	request.getParameter("fromStore");
								itemBean.setStore(request.getParameter("fromStore"));
							}
							if(request.getParameter("plant")!=null && !request.getParameter("plant").equals("")){
								itemBean.setPlant(request.getParameter("plant"));
							}
							if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
								itemBean.setBatchNum(request.getParameter("batchNo"));
							}
							if(Long.parseLong(indentIssueHeaderId)!=0){
								indentIssuebean.setIndentIssueHeaderId(Long.parseLong(indentIssueHeaderId));
								itemBean.setIndentIssueHeaderTbl(indentIssuebean);
							}
							itemBean.setApprovestatus("Approved");
							if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
								SimpleDateFormat sd			=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
								date	 = request.getParameter("date");
								dateTime = request.getParameter("date")+" "+ request.getParameter("time");
								itemBean.setApprdispptime(sd.parse(dateTime));
								itemBean.setApprdisappby(request.getParameter("loginUserBy"));
							}
							list.add(itemBean);
						}
					}
				}
				if(! itemId.equals(null) && !itemId.equals("")){
					indentClearenceNo	=	util.approveIndent(list,fromStoreId,genBy,date,dateTime,user.getMasterServiceEntityTbl().getServiceEntityId());
				}
			}
			synchronized (this) {
				if(indentClearenceNo.startsWith("Fail")){
					request.setAttribute("status",indentClearenceNo);
				}else{
					IndentIssueItemTbl	itemtbl	=	null;
					if(list!=null && list.size()>0){
						boolean updateIndentBean = util.update(indentIssuebean);
						util.update(indentbean);
						if(updateIndentBean){
							for(int i=0; i<list.size(); i++) {
								itemtbl	=	(IndentIssueItemTbl)list.get(i);
								itemtbl.setIndentSubStrClearenceNo(indentClearenceNo);
								update = util.update(itemtbl);
								String indentItemId=itemtbl.getIndentIssueItemId().toString();
								if(update){
									totalIssuedQty	=	getIssuedQtyForApprove(Long.parseLong(indentIssueHeaderId));
									totalOrderQty	=	getOrderedQty(Long.parseLong(indentHeaderId));
									itemBean = (IndentIssueItemTbl)util.getObjectWithTwoConditions("IndentIssueItemTbl", "indentIssueItemId", indentItemId, "", "");
								}
							}
							if(indentHeaderId!=null && !indentHeaderId.equals("")){
								IndentHeaderTbl header = (IndentHeaderTbl)util.getObjectWithTwoConditions("IndentHeaderTbl", "indentHeaderId", indentHeaderId, "", "");
								if(header!=null){
									if(totalIssuedQty==totalOrderQty){
										header.setSubStoreStatus("Approved");
									}else if(totalOrderQty>totalIssuedQty){
										header.setSubStoreStatus("Partial Approved");
									}
									util.update(header);
									request.setAttribute("status","Approved Successfully");
								}
							}
						}
					}else{
						request.setAttribute("status","Failed To Approve");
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
	public ActionForward disapproveCreateIndent(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		int 	movType								=	304;
		String 	indentClearenceNo					=	"";
		ArrayList<IndentIssueItemTbl> list			=	new ArrayList<IndentIssueItemTbl>();
		try{
			IndentIssueHeaderTbl indentIssuebean	=   null;
			IndentHeaderTbl indentbean				=	null;
			IndentIssueItemTbl itemBean				=	null;
			MsMatServiceHeaderSpTbl mmserhead		=	null;
			boolean update 							=   false;
			int tableLength							= 	0;
			long issuedQty							= 	0l;
			long totalOrderQty						=	0l;
			long totalIssuedQty						=	0l;
			String indentHeaderId					=	"";
			String indentIssueHeaderId				=	"";
			String toStoreId						=	"";
			if(request.getParameter("indentissueHeaderId")!=null && !request.getParameter("indentissueHeaderId").equals("")){
				indentIssueHeaderId	=	request.getParameter("indentissueHeaderId").toString();
				indentIssuebean		= (IndentIssueHeaderTbl) util.getObject("IndentIssueHeaderTbl", "indentIssueHeaderId", "", 0, Long.parseLong(request.getParameter("indentissueHeaderId")));
	           indentHeaderId		=	indentIssuebean.getIndentHeaderTbl().getIndentHeaderId().toString();
	           indentbean		= (IndentHeaderTbl) util.getObject("IndentHeaderTbl", "indentHeaderId", "", 0, Long.parseLong(indentHeaderId));
	            if(request.getParameter("loginUserBy")!=null && !request.getParameter("loginUserBy").equals("")){
					 indentbean.setApprovedBy(request.getParameter("loginUserBy"));
				}
	           if(request.getParameter("loginUserBy")!=null && !request.getParameter("loginUserBy").equals("")){
	            	indentIssuebean.setApprovedBy(request.getParameter("loginUserBy"));
				}
			}
			indentIssueHeaderId=indentIssuebean.getIndentIssueHeaderId().toString();
			if(request.getParameter("matTblLength")!=null && !request.getParameter("matTblLength").equals("")){
				tableLength = Integer.parseInt(request.getParameter("matTblLength"));
				for(int i=1; i<=tableLength; i++) {
					if(request.getParameter("check"+i)!=null && request.getParameter("check"+i).equals("on")){//Only checked
						if(request.getParameter("indentIssueItemId"+i)!=null && !request.getParameter("indentIssueItemId"+i).equals("")){
							itemBean = (IndentIssueItemTbl)util.getObjectWithTwoConditions("IndentIssueItemTbl", "indentIssueItemId", request.getParameter("indentIssueItemId"+i), "", "");
							
							if(request.getParameter("materialID"+i)!=null && !request.getParameter("materialID"+i).equals("")){
								mmserhead		=	new MsMatServiceHeaderSpTbl();
								mmserhead.setMaterialServiceSpId(request.getParameter("materialID"+i));
								itemBean.setMsMatServiceHeaderSpTbl(mmserhead);
							}
							
							if(request.getParameter("indentIssueItemId"+i)!=null && !request.getParameter("indentIssueItemId"+i).equals("")){
								itemBean.setIndentIssueItemId(Long.parseLong(request.getParameter("indentIssueItemId"+i)));
							}
							if(request.getParameter("uom"+i)!=null && !request.getParameter("uom"+i).equals("")){
								itemBean.setUom(request.getParameter("uom"+i));
							}
							if(request.getParameter("quantitiOnHand"+i)!=null && !request.getParameter("quantitiOnHand"+i).equals("")){
								itemBean.setQuantityOnHand(Long.parseLong(request.getParameter("quantitiOnHand"+i)));
							}
							if(request.getParameter("orderQuantity"+i)!=null && !request.getParameter("orderQuantity"+i).equals("")){
								itemBean.setRequestQty(Long.parseLong(request.getParameter("orderQuantity"+i)));
							}
							if(request.getParameter("approvedQuantity"+i)!=null && !request.getParameter("approvedQuantity"+i).equals("")){
								issuedQty	=	Long.parseLong(request.getParameter("approvedQuantity"+i));
								itemBean.setTotalissueQty(issuedQty);
							}
							//sending Main store to SAP
							if(request.getParameter("toStore")!=null && !request.getParameter("toStore").equals("")){
								toStoreId		=	request.getParameter("toStore");
								itemBean.setStore(request.getParameter("toStore"));
							}
							if(request.getParameter("plant")!=null && !request.getParameter("plant").equals("")){
								itemBean.setPlant(request.getParameter("plant"));
							}
							if(request.getParameter("batchNo")!=null && !request.getParameter("batchNo").equals("")){
								itemBean.setBatchNum(request.getParameter("batchNo"));
							}
							if(Long.parseLong(indentIssueHeaderId)!=0){
								indentIssuebean.setIndentIssueHeaderId(Long.parseLong(indentIssueHeaderId));
								itemBean.setIndentIssueHeaderTbl(indentIssuebean);
							}
							itemBean.setApprovestatus("DisApproved");
							if(request.getParameter("disapproveReason")!=null && !request.getParameter("disapproveReason").equals("")) {
								itemBean.setDisapprreason(request.getParameter("disapproveReason"));
							}
							if(request.getParameter("date")!=null && !request.getParameter("date").equals("")){
								SimpleDateFormat sd			=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
								String dateTime = request.getParameter("date")+" "+ request.getParameter("time");
								itemBean.setApprdispptime(sd.parse(dateTime));
								itemBean.setApprdisappby(request.getParameter("loginUserBy"));
							}
							list.add(itemBean);
						}
					}
				}
				if(movType==304){
					indentClearenceNo	=	util.disApproveIndent(list,toStoreId);
				}
			}
			synchronized (this) {	
				if(indentClearenceNo.startsWith("F")){
					
					request.setAttribute("status",indentClearenceNo);
				}else{
					IndentIssueItemTbl	itemtbl	=	null;
					if(list!=null && list.size()>0){
						boolean updateIndentBean = util.update(indentIssuebean);
						util.update(indentbean);
						if(updateIndentBean){
							for(int i=0; i<list.size(); i++) {
								itemtbl	=	(IndentIssueItemTbl)list.get(i);
								itemtbl.setIndentSubStrClearenceNo(indentClearenceNo);
								update = util.update(itemtbl);
								String indentItemId=itemtbl.getIndentIssueItemId().toString();
								if(update){
									totalIssuedQty	=	getIssuedQty(Long.parseLong(indentIssueHeaderId));
									totalOrderQty	=	getOrderedQty(Long.parseLong(indentHeaderId));
									itemBean = (IndentIssueItemTbl)util.getObjectWithTwoConditions("IndentIssueItemTbl", "indentIssueItemId", indentItemId, "", "");
								}
							}
							if(indentHeaderId!=null && !indentHeaderId.equals("")){
								IndentHeaderTbl header = (IndentHeaderTbl)util.getObjectWithTwoConditions("IndentHeaderTbl", "indentHeaderId", indentHeaderId, "", "");
								if(header!=null){
									if(totalIssuedQty==totalOrderQty){
										header.setSubStoreStatus("DisApproved");
									}else if(totalOrderQty>totalIssuedQty){
										header.setSubStoreStatus("Partial Approved");
									}
									util.update(header);
									request.setAttribute("status","Disapproved Successfully");
								}
							}
						}
					}else{
						request.setAttribute("status","Failed To DisApprove");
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
	public ActionForward redirectToSubStoreWL(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		return mapping.findForward("reDirectToMatWL");
	}
	//sunayana
	public ActionForward accept(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		try{
			IndentHeaderTbl indentbean		=   null;
			boolean update 					=   false;
			if(request.getParameter("indentHeaderId")!=null && !request.getParameter("indentHeaderId").equals("")){
				
				indentbean		= (IndentHeaderTbl) util.getObject("IndentHeaderTbl", "indentHeaderId", "", 0, Long.parseLong(request.getParameter("indentHeaderId")));
				
				if(request.getParameter("acceptBy")!=null && !request.getParameter("acceptBy").equals("")){
					 indentbean.setApprovedBy(request.getParameter("acceptBy"));
				}
				indentbean.setStatus("Accepted");
				update = util.update(indentbean);
				if(update){
					request.setAttribute("status","Successfully  Accepted and Updated");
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
	//sunayana
	public ActionForward reject(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		try{
			IndentHeaderTbl indentbean		=   null;
			boolean update 					=   false;
			if(request.getParameter("indentHeaderId")!=null && !request.getParameter("indentHeaderId").equals("")){
				
				indentbean		= (IndentHeaderTbl) util.getObject("IndentHeaderTbl", "indentHeaderId", "", 0, Long.parseLong(request.getParameter("indentHeaderId")));
				
				if(request.getParameter("acceptBy")!=null && !request.getParameter("acceptBy").equals("")){
					 indentbean.setApprovedBy(request.getParameter("acceptBy"));
				}
				if(request.getParameter("rejectReason")!=null && !request.getParameter("rejectReason").equals("")){
					 indentbean.setRejectedReasons(request.getParameter("rejectReason"));
				}
				indentbean.setStatus("Rejected");
				update = util.update(indentbean);
				if(update){
					request.setAttribute("status","Successfully Rejected");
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
	public Long getApprovedQty(long itemId){
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Long ihbean=0l;
		try {
			session.beginTransaction();
			ihbean								=	(Long)session.createQuery("select i.totalapproveQty from IndentItemTbl i WHERE i.indentItemId='"+itemId+"'").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return ihbean;
	}
	public Long getIssuedQty(long itemId){
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Long ihbean=0l;
		try {
			session.beginTransaction();
			ihbean								=	(Long)session.createQuery("select sum(i.issueQty) from IndentIssueItemTbl i where i.indentIssueHeaderTbl.indentIssueHeaderId="+itemId+" and i.approvestatus='DisApproved' group by (i.indentIssueHeaderTbl.indentIssueHeaderId)").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return ihbean;
	}
	public Long getOrderedQty(long itemId){
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Long ihbean=0l;
		try {
			session.beginTransaction();
			ihbean								=	(Long)session.createQuery("select sum(i.requiredQuantity) from IndentItemTbl i where i.indentHeaderTbl.indentHeaderId="+itemId+" group by (i.indentHeaderTbl.indentHeaderId)").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return ihbean;
	}
	public Long getIssuedQtyForApprove(long itemId){
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		Long ihbean=0l;
		try {
			session.beginTransaction();
			ihbean								=	(Long)session.createQuery("select sum(i.issueQty) from IndentIssueItemTbl i where i.indentIssueHeaderTbl.indentIssueHeaderId="+itemId+" and i.approvestatus='Approved' group by (i.indentIssueHeaderTbl.indentIssueHeaderId)").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
	    }
		return ihbean;
	}
//added by shravani for search indent
	public ActionForward searchIndent(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		String fromDate1			=	request.getParameter("fromDate");
		String toDate1				=	request.getParameter("toDate");
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		Integer loginUserStoreCode = 0;
		if(user.getMasterStoreTbl()!=null){
		loginUserStoreCode	=	user.getMasterStoreTbl().getStoreId();
		}
		Date fromDate				=	null;
		Date toDate					=	null;
		String fromStore 			=	"";
		Long indentID 			=	0l;
		String status 				= 	"";
		if(fromDate1 != null && !fromDate1.equals("")) {
			fromDate			=	util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1 != null && !toDate1.equals("")) {
			toDate				=	util.convertStringToDateFormat(toDate1);
		}
		if(request.getParameter("fromStore")!=null && !request.getParameter("fromStore").equals("")){
			fromStore = request.getParameter("fromStore");
		}
		
		if(request.getParameter("indentID")!=null && !request.getParameter("indentID").equals("")){
			indentID = Long.parseLong(request.getParameter("indentID"));
		}
		
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		
		EntityWithPageCount ep	=	dao.searchIndent(fromDate, toDate,fromStore,indentID,status,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,util.getDateFormat(),loginUserStoreCode);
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
				
				//indent ID
				if(ed[0]!=null && !ed[0].equals("")){
					row.add(new JsonPrimitive(ed[0].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//material id
				if(ed[1]!=null && !ed[1].equals("")){
					row.add(new JsonPrimitive(ed[1].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//material desc
				if(ed[2]!=null && !ed[2].equals("")){
					row.add(new JsonPrimitive(ed[2].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//uom
				if(ed[3]!=null && !ed[3].equals("")){
					row.add(new JsonPrimitive(ed[3].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//qunty
				if(ed[4]!=null && !ed[4].equals("")){
					row.add(new JsonPrimitive(ed[4].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				// Date&Time
				if(ed[5]!=null && !ed[5].equals("")){
					row.add(new JsonPrimitive(sdf.format((Date)ed[5])));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//Indent by
				if(ed[6]!=null && !ed[6].equals("")){
					row.add(new JsonPrimitive(ed[6].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//frm store
				if(ed[7]!=null && !ed[7].equals("")){
					row.add(new JsonPrimitive(ed[7].toString()));
				}else{
					row.add(new JsonPrimitive(""));
				}
				//issue qty
				if(ed[8]!=null && !ed[8].toString().trim().equalsIgnoreCase("0")){
					row.add(new JsonPrimitive(ed[8].toString()));
				}else if(ed[8]!=null && ed[8].toString().trim().equalsIgnoreCase("0")){
					row.add(new JsonPrimitive("pending"));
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

}