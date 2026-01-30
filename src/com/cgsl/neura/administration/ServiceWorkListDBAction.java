package com.cgsl.neura.administration;

import java.io.IOException;
import java.io.PrintWriter;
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

import com.cgsl.neura.bean.ChartOfAccountsTbl;
import com.cgsl.neura.bean.CostComponentTransactionTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;
import com.cgsl.neura.bean.MasterServiceMaterialGroupTbl;
import com.cgsl.neura.bean.MmfiTransactionPostingTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPharmacyReceivedTbl;
import com.cgsl.neura.bean.ServiceWorkListPharmacyVO;
import com.cgsl.neura.bean.ServiceWorkListVO;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;

/**
 * Feb 4, 2013
 * @author anil.kumar
 * @version
 */
@SuppressWarnings({"rawtypes","unchecked","unlikely-arg-type"})
public class ServiceWorkListDBAction extends DispatchAction {
	org.apache.log4j.Logger log							=	Logger.getLogger(ServiceWorkListDBAction.class);
	Utility util										=	Utility.getInstance();
	ServiceWorkListDAO sdao								=	new ServiceWorkListDAO();
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			ServiceWorkListVO sVO							=	(ServiceWorkListVO)form;
			ArrayList serviceList							=	new ArrayList();
			ArrayList dietList								=	new ArrayList();
			ArrayList groupList1							=	new ArrayList();
			ArrayList groupList2							=	new ArrayList();
			ArrayList groupConfirm							=	new ArrayList();
			request.setAttribute("serviceVO",sVO);	
			if(sVO.getWardNo()	!=	null && !sVO.getWardNo().equals("")) {
				sVO.setDepartment("");
				sVO.setEpisodeType("");
				serviceList									=	sdao.searchNurseActivityDetails(sVO);
				if(serviceList.size()!=0) {			
					request.setAttribute("serviceList",serviceList);
					request.setAttribute("display","display");
				}else {				
					request.setAttribute("status","No Record Found");
				}
			}else if(sVO.getDepartment() != null && (!sVO.getDepartment().equalsIgnoreCase(""))) { 								
				if(sVO.getServiceStatus()!=null){
					if(sVO.getServiceStatus().equalsIgnoreCase("0")) {
						search1(mapping,form,request,response);
						groupList1								=	(ArrayList)request.getAttribute("groupList1");
						if(groupList1.size()!=0) {
							Iterator it							=	groupList1.iterator();
							while(it.hasNext()) {						
								ServiceWorkListVO svo			=	(ServiceWorkListVO)it.next();							
								if(svo.getEpisodeType().equalsIgnoreCase("ipd")|| svo.getEpisodeType().equalsIgnoreCase("amb")) {
									
									if(svo.getMinAmount()-svo.getAmountPaid()==0) {						
										if(svo.getDepartment().equalsIgnoreCase(sVO.getDepartment())) {
											groupList2.add(svo);
										}
									}
								}else if(svo.getEpisodeType().equalsIgnoreCase("opd") ||(svo.getEpisodeType().equalsIgnoreCase("emg")))  {
									if(svo.getServicePrice()-svo.getAmountPaid()==0) {
										if(svo.getDepartment().equalsIgnoreCase(sVO.getDepartment())) {									
											groupList2.add(svo);
										}
									}
								}										
							}														
							if(groupList2.size()!=0) {
								request.setAttribute("groupList",groupList2);
								request.setAttribute("display","display");
							}else {												
								request.setAttribute("status","No Record Found ");	
							}				
						}																	
					}else if(sVO.getServiceStatus().equalsIgnoreCase("1")) {
						groupConfirm							=	sdao.confirmServices(sVO);							
						if(groupConfirm.size()!=0) {								
							request.setAttribute("groupConfirm",groupConfirm);
							request.setAttribute("display","display");
						}else {							
							request.setAttribute("status","No Record Found ");
						}
					}
				}
			}else if(sVO.getDietPlan() != null &&(!sVO.getDietPlan().equalsIgnoreCase(""))) {
				sVO.setDepartment("");
				sVO.setEpisodeType("");
				dietList									=	sdao.searchDPlanDetails(sVO);	
				if(dietList.size()!=0) {				
					request.setAttribute("dietList",dietList);
				} else {								
					request.setAttribute("status","No Record Found");
				}
			}
		}catch(Exception e){
			request.setAttribute("status","Transaction Failed");
			log.error(e);
		}
		return mapping.findForward("success");
	}	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward search1(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			ServiceWorkListVO sphvo							=	(ServiceWorkListVO)form;		
			ServiceWorkListVO cwvo							=	new ServiceWorkListVO();
			ServiceWorkListVO cwvo1							=	new ServiceWorkListVO();
			ServiceWorkListVO cwv							=	new ServiceWorkListVO();
			ArrayList caList								=	new ArrayList();
			ArrayList list2									=	new ArrayList();
			ArrayList addPatientList						=	new ArrayList();
			ServiceWorkListVO svo							=	new ServiceWorkListVO();
			ArrayList patientList							=	new ArrayList();
			ArrayList list1									=	new ArrayList();String dd="",mm="";
			ArrayList patientAmountList						=	new ArrayList();
			ArrayList groupList								=	new ArrayList();
			patientList										=	sdao.getServiceRender1(sphvo);
			Iterator patientIterator						=	patientList.iterator();
			while(patientIterator.hasNext()){
				ServiceWorkListVO serviceVO					=	(ServiceWorkListVO)patientIterator.next();
				if(!serviceVO.getPatientId().equalsIgnoreCase(svo.getPatientId())){		
					groupList								=	sdao.getServiceRender2(serviceVO);
					svo.setPatientId(serviceVO.getPatientId());
					addPatientList.add(svo);
					Iterator it								=	groupList.iterator();
					while(it.hasNext()) {
						double totalamount = 0,creditLimit = 0,amount1 = 0,payerAmount = 0,amount2 = 0;
						ServiceWorkListVO cvo1				=	(ServiceWorkListVO)it.next();
						if((!cwvo.getPatientId().equalsIgnoreCase(cvo1.getPatientId()))&& (!cwv.getPatientId().equalsIgnoreCase(cvo1.getPatientId()))) {						
							totalamount						=	sdao.getPayment1(cvo1.getPatientId(),cvo1.getEpisodeId());
							amount1							=	amount1+totalamount;							
							cwvo.setPatientId(cvo1.getPatientId());
							list1.add(cwvo);
						}
						if((!cwvo1.getPatientId().equalsIgnoreCase(cvo1.getPatientId()))&& (!cwv.getPatientId().equalsIgnoreCase(cvo1.getPatientId()))) {							
							creditLimit						=	sdao.getCreditLimt1(cvo1.getPatientId(),cvo1.getEpisodeId());
							amount1							=	amount1+creditLimit;
							cwvo1.setPatientId(cvo1.getPatientId());
							list2.add(cwvo1);
						}	
						if(cwv.getPatientId().equalsIgnoreCase(cvo1.getPatientId())) {
							amount1							=	cwv.getTotalAmount();
						}
						double amountpaid=0,amount=0;						
						if(!cwv.getServiceRenderedId().equalsIgnoreCase(cvo1.getServiceRenderedId())) {				
							payerAmount						=	sdao.getPayerContribution(cvo1.getPatientId(),cvo1.getEpisodeId(),cvo1.getServiceRenderedId());
							amountpaid						=	amountpaid+payerAmount;
							cvo1.setAmountPaid(amountpaid);
						}
						dd									=	sdao.getDiscountHeader(cvo1.getPatientId(),cvo1.getEpisodeId());
						if(!dd.equalsIgnoreCase("")) {				
							String temp[]					=	dd.split(",");
							if(temp[1].equalsIgnoreCase("0")) {
								if(!cwv.getPatientId().equalsIgnoreCase(cvo1.getPatientId())) {
									amount1					=	amount1+Double.parseDouble(temp[0]);
								}
							}else if(temp[1].equalsIgnoreCase("1")) {							
								if(!cwv.getServiceId().equalsIgnoreCase(cvo1.getServiceId())) {					
									double sda				=	sdao.getDiscountDetailed(cvo1.getPatientId(),cvo1.getEpisodeId(),cvo1.getServiceId());
									amountpaid				=	amountpaid+sda;
									cvo1.setAmountPaid(amountpaid);							
								}				
							} 
						}
						mm									=	sdao.getRefundHeader(cvo1.getPatientId(),cvo1.getEpisodeId());
						if(!mm.equalsIgnoreCase("")) {				
							String ff[]						=	mm.split(",");
							if(ff[1].equalsIgnoreCase("0")){
								if(!cwv.getPatientId().equalsIgnoreCase(cvo1.getPatientId())){
									amount1=amount1+Double.parseDouble(ff[0]);
								}
							}else if(ff[1].equalsIgnoreCase("1")){
								double srm					=	sdao.getRefundDetailed(cvo1.getPatientId(),cvo1.getEpisodeId(),cvo1.getServiceRenderedId());
								amountpaid					=	amountpaid+srm;
								cvo1.setAmountPaid(amountpaid);
							}
						}
						
						if(cvo1.getEpisodeType().equalsIgnoreCase("ipd") ||(cvo1.getEpisodeType().equalsIgnoreCase("amb")) ){
							if(cvo1.getConfirmedQuantity()>=1){
								amount1						=	amount1-cvo1.getMinAmount();
								cvo1.setAmountPaid(cvo1.getMinAmount());
								amount2						=	cvo1.getMinAmount();
							}	
							if(cvo1.getMinAmount()>cvo1.getAmountPaid()){
								amount						=	cvo1.getMinAmount()-cvo1.getAmountPaid();
								
								if(amount < amount1){
									amount1					=	amount1-amount;
									amount2					=	amount+cvo1.getAmountPaid();
									cvo1.setBalance(amount2);
								}else if(amount >=amount1 && amount1!=0){
									amount2					=	amount1+cvo1.getAmountPaid();
									amount1					=	0;
								}else if(amount1==0 && amount!=0){
									amount2					=	cvo1.getAmountPaid();
								}
							}
							if(cvo1.getMinAmount()<=cvo1.getAmountPaid()){
								amount2						=	cvo1.getMinAmount();
							}
							cvo1.setAmountPaid(amount2);
							cwv.setTotalAmount(amount1);
							cwv.setPatientId(cvo1.getPatientId());
							cwv.setServiceRenderedId(cvo1.getServiceRenderedId());
							cwv.setServiceId(cvo1.getServiceId());
							caList.add(cwv);
						}else if(cvo1.getEpisodeType().equalsIgnoreCase("opd")){
							if(cvo1.getConfirmedQuantity()>=1){
								amount2						=	cvo1.getServicePrice();				
								amount1						=	amount1-cvo1.getServicePrice();
								cvo1.setAmountPaid(cvo1.getServicePrice());
							}
							if(cvo1.getServicePrice()>cvo1.getAmountPaid()){
								amount						=	cvo1.getServicePrice()-cvo1.getAmountPaid();
								if(amount<amount1){
									amount1					=	amount1-amount;
									amount2					=	amount+cvo1.getAmountPaid();
								}else if(amount >=amount1 && amount1!=0){
									amount2					=	amount1+cvo1.getAmountPaid();
									amount1					=	0;
								}else if(amount1==0 && amount!=0){
									amount2					=	cvo1.getAmountPaid();
								}
							}
							if(cvo1.getServicePrice()<=cvo1.getAmountPaid()){
								cvo1.setAmountPaid(cvo1.getServicePrice());
							}
							cvo1.setAmountPaid(amount2);
							cwv.setTotalAmount(amount1);
							cwv.setPatientId(cvo1.getPatientId());
							cwv.setServiceRenderedId(cvo1.getServiceRenderedId());
							cwv.setServiceId(cvo1.getServiceId());
							caList.add(cwv);			
						}else if(cvo1.getEpisodeType().equalsIgnoreCase("emg")){
							cvo1.setAmountPaid(cvo1.getServicePrice());	
						}
						patientAmountList.add(cvo1);
					}
				}
			}
			request.setAttribute("groupList1",patientAmountList);
		}catch(Exception e){
			request.setAttribute("status","Transaction Failed");
			log.error(e);
		}
		return null;
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return list
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward serviceStock(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			ArrayList list									=	new ArrayList();
			HttpSession session								=	request.getSession(false);
			UserProfilesTbl user							=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			int store;
			String s										=	request.getParameter("ID");
			String s2										=	request.getParameter("service");
			String patientId								=	request.getParameter("patientId");
			String episodeId								=	request.getParameter("episodeId");
			String episodeType								=	request.getParameter("episodeType");
			if(episodeType.equalsIgnoreCase("ipd")) {
				list										=	sdao.pharmacyList(patientId,episodeId,s,episodeType);
			}
			if(episodeType.equalsIgnoreCase("opd")){
				store										=	user.getMasterStoreTbl().getStoreId();
				list										=	sdao.pharmacyListopd(patientId,episodeId,s,episodeType,store);
			}
			request.setAttribute("pharmacyList",list);
			request.setAttribute("rowNo",s2);
		}catch(Exception e){
			request.setAttribute("status","Transaction Failed");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward confirmServices(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			HttpSession session=request.getSession(false);
			UserProfilesTbl user							=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			SimpleDateFormat sdf							=	new SimpleDateFormat("dd/MM/yyyy");
			ArrayList serviceList							=	new ArrayList();
			ArrayList dietList								=	new ArrayList();
			ArrayList groupList								=	new ArrayList();
			ArrayList groupList1							=	new ArrayList();
			ArrayList groupList2							=	new ArrayList();
			ServiceWorkListVO sVO							=	(ServiceWorkListVO)form;
			boolean stockFlag								=	true;
			request.setAttribute("serviceVO",sVO);
			int avail										=	0;
			String priceType								=	"";
			if(request.getParameter("nurseCheck")!=null){
				String nurseC[]=request.getParameterValues("nurseCheck");
				for(int i=0;i<nurseC.length;i++){
					sdao.updateNurseActivity(nurseC[i]);
				}
			}
			if(request.getParameterValues("groupCheck")!=null){
				String groupC[]								=	request.getParameterValues("groupCheck");
				String sp[];
				for(int ii=0;ii<groupC.length;ii++){
					int totalStock=0;
					sp										=	groupC[ii].split(",");
					String confirmQty						=	request.getParameter("confimedQuantity"+sp[0]);
					ArrayList patientList=new ArrayList();
					patientList								=	sdao.getServiceRenderDetails(sp[0]);
					int quan=0,orderedquan=0;
					Iterator iterator1						=	patientList.iterator();
					while(iterator1.hasNext()){
						ServiceWorkListPharmacyVO spvo1		=	(ServiceWorkListPharmacyVO)iterator1.next();
						quan								=	spvo1.getTotquantity();
						orderedquan							=	spvo1.getUsedquantity();
					}
					String quantity							=	sp[1];
					String stock							=	sp[2];
					if(stock.equalsIgnoreCase("1")){
						totalStock							=	Integer.parseInt(request.getParameter("totStock"+sp[0]));
					}
					int i									=	Integer.parseInt(quantity)-Integer.parseInt(confirmQty);
					int orderQuan							=	orderedquan+Integer.parseInt(confirmQty);
					if(i==0){
						avail								=	1;	
					}else{
						avail								=	0;
					}
					ServiceWorkListVO serviceVO				=	new ServiceWorkListVO();
					serviceVO.setServiceRenderedId(sp[0]);
					MmfiTransactionPostingTbl vo			=	new MmfiTransactionPostingTbl();
					vo										=	sdao.getTranactionDetails(user,Integer.parseInt(sp[3]));
					int year 								= 	Calendar.getInstance().get(Calendar.YEAR);
					String id								=	"";
					String postDate							=	"";
					if(vo!=null && !vo.equals("")){
						ArrayList fiscalList				=	util.getOpenClosePeriodStatus(user,vo.getAccountType(),postDate);
						if(fiscalList!=null && fiscalList.size()>0){
					 		int period						=	0;
							int pyear						=	0;
							Iterator itf					=	fiscalList.iterator();
							while(itf.hasNext()){
								Object[] obj				=	(Object[])itf.next();
								period						=	Integer.parseInt(obj[0].toString());
								pyear						=	Integer.parseInt(obj[1].toString());
							}
							id=util.getCurrentRunningNumber(1053, year, user.getMasterServiceEntityTbl().getServiceEntityId());
							if(id!=null && !id.equals("")){
								ChartOfAccountsTbl chart	=	new ChartOfAccountsTbl();
								String serviceMatId			=	sp[3];
								priceType 					= 	vo.getPriceType();
								serviceVO					=	sdao.getServiceDetails(serviceVO);
								vo.setCreditAmount(serviceVO.getServicePrice());
								vo.setDebitAmount(serviceVO.getServicePrice());
								vo.setDocumentId(id);
								vo.setGeneratedDate(new Date());
								vo.setGeneratedBy(user.getUserName());
								vo.setPostingDate(new Date());
								vo.setDocumentDate(new Date());
								vo.setPeriod(period);
								vo.setFiscalYear(pyear);
								vo.setMasterCurrencyTbl(user.getMasterServiceEntityTbl().getMasterCurrencyTbl());
								Hashtable ht				= 	util.getGeneralLedgerDesc(vo.getMasterServiceEntityTbl().getServiceEntityId());
								ArrayList listOfIds 		=	(ArrayList)ht.get("Ids");
								Integer cid					=	0; 
								for(int j=0;j<listOfIds.size();j++) {
									cid 					= 	Integer.parseInt(listOfIds.get(j).toString());
								}
								chart.setChartOfAccountsId(cid);
								vo.setChartOfAccountsTbl(chart);
								if(stock.equalsIgnoreCase("1")){
									if(Integer.parseInt(confirmQty)<=totalStock){
											
										if(request.getParameter("jsonString"+sp[0])!=null && !request.getParameter("jsonString"+sp[0]).equalsIgnoreCase("")){
											JsonParser parser	=	new JsonParser();
											String jsonImg 		= 	request.getParameter("jsonString"+sp[0]);
											Object obj 			= 	parser.parse(jsonImg);
											JsonArray array 	= 	(JsonArray)obj;
											
											for(int j=0;j<array.size();j++){
												JsonObject jsonObject = (JsonObject)array.get(j) ;
									        	String png 		= 	jsonObject.get("docVal").toString();
									        	
									        	png				=	png.replace("\"", "");
									        	String v[]		=	png.split("@");
												String matDocId	=	v[0];
												String batchNo	=	v[1];
												String expDate	=	v[2];
												String conQty	=	v[4];
												PatientPharmacyReceivedTbl sphvo	=	new PatientPharmacyReceivedTbl();
												EpisodeServiceRenderedTbl epdr 		= 	new EpisodeServiceRenderedTbl();
												EpisodeDetailsTbl epd				=	new EpisodeDetailsTbl();
												PatientDetailsTbl pat				=	new PatientDetailsTbl();
												epd.setEpisodeId(serviceVO.getEpisodeId());
												sphvo.setEpisodeDetailsTbl(epd);
												pat.setPatientId(serviceVO.getPatientId());
												sphvo.setPatientDetailsTbl(pat);
												epdr.setServiceRenderedId(Integer.parseInt(sp[0]));
												sphvo.setEpisodeServiceRenderedTbl(epdr);
												sphvo.setBatchNo(batchNo);
												sphvo.setMasterStoreTbl(user.getMasterStoreTbl());
												sphvo.setMasterLocationTbl(user.getMasterLocationTbl());
												sphvo.setOrderedQuantity(quan);
												sphvo.setExpDate(sdf.parse(expDate));
												sphvo.setConfirmedQuantity(Integer.parseInt(conQty));
												sphvo.setGeneratedBy(user.getUserName());
												sphvo.setGeneratedDate(new Date());
												sphvo.setGeneratedTime(new Date());
												util.save(sphvo);
												sdao.inventoryBatch(serviceMatId,batchNo,user.getMasterStoreTbl().getStoreId(),Integer.parseInt(conQty),matDocId);
												sdao.materialMaster(serviceMatId,user.getMasterStoreTbl().getStoreId(),Integer.parseInt(conQty));
											}
											sdao.updateServieAvail(sp[0],orderQuan,avail);
										}else{
											stockFlag			=	false;
										}
									}else{
										stockFlag			=	false;
									}
								}else{
									sdao.updateServieAvail(sp[0],orderQuan,avail);
								}
								if(stockFlag){
									CostComponentTransactionTbl costVO		=	new CostComponentTransactionTbl();
									EpisodeServiceRenderedTbl cepdr			=	new EpisodeServiceRenderedTbl();
									MasterMaterialServiceHeaderTbl serHead	=	new MasterMaterialServiceHeaderTbl();
									EpisodeDetailsTbl epd					=	new EpisodeDetailsTbl();
									MasterServiceMaterialGroupTbl sergroup	=	new MasterServiceMaterialGroupTbl();
									MasterDepartmentTbl dept				=	new MasterDepartmentTbl();
									PatientDetailsTbl pat					=	new PatientDetailsTbl();
									pat.setPatientId(serviceVO.getPatientId());
									epd.setEpisodeId(serviceVO.getEpisodeId());
									dept.setDeptId(Integer.parseInt(serviceVO.getDepartment()));
									sergroup.setServiceMaterialGroupId(Integer.parseInt(serviceVO.getServiceGroup()));
									serHead.setMaterialServiceId(Integer.parseInt(serviceVO.getServiceId()));
									cepdr.setServiceRenderedId(Integer.parseInt(sp[0]));
									costVO.setEpisodeServiceRenderedTbl(cepdr);
									costVO.setEpisodeDetailsTbl(epd);
									costVO.setMasterDepartmentTbl(dept);
									costVO.setPatientDetailsTbl(pat);
									costVO.setMasterServiceMaterialGroupTbl(sergroup);
									costVO.setMasterMaterialServiceHeaderTbl(serHead);
									costVO.setMasterLocationTbl(vo.getMasterLocationTbl());
									costVO.setMasterServiceEntityTbl(vo.getMasterServiceEntityTbl());
									costVO.setMasterGlAccountTbl(vo.getMasterGlAccountTblByDebitGlAccountId());
									costVO.setConfirmedQuantity(Integer.parseInt(confirmQty));
									costVO.setGeneratedBy(user.getUserName());
									if(vo.getPriceType()!=null){
										if(priceType.equalsIgnoreCase("Standard Price")){
											costVO.setCostPrice(vo.getStandardPrice());
										}else{
											costVO.setCostPrice(vo.getMovingPrice());
										}
									}
									costVO.setGeneratedTime(new Date());
									costVO.setGeneratedDate(new Date());
									boolean save			=	util.save(vo);
									if(save){
										util.updateCurrentRunningNumber(1053, year, user.getMasterServiceEntityTbl().getServiceEntityId(), id);
										util.save(costVO);
										request.setAttribute("status","Service confirmed");
									}else{
										request.setAttribute("status","Failed to post");
									}
								}else{
									request.setAttribute("status","Confirm Quantity is less than Available Stock");
								}
							}else{
								request.setAttribute("status","Failed to generate service worklist id");
							}
						}else{
							request.setAttribute("status","Posting period closed");
						}
						search1(mapping,form,request,response);
						groupList1							=	(ArrayList)request.getAttribute("groupList1");
						if(groupList1.size()!=0){
							Iterator it1					=	groupList1.iterator();
							while(it1.hasNext()){
								ServiceWorkListVO svo		=	(ServiceWorkListVO)it1.next();
								if(svo.getEpisodeType().equalsIgnoreCase("ipd")|| svo.getEpisodeType().equalsIgnoreCase("amb")){
									if(svo.getMinAmount()-svo.getAmountPaid()==0){
										if(svo.getDepartment().equalsIgnoreCase(sVO.getDepartment())){
											groupList2.add(svo);
										}
									}
								}else if(svo.getEpisodeType().equalsIgnoreCase("opd") ||(svo.getEpisodeType().equalsIgnoreCase("emg"))){
									if(svo.getServicePrice()-svo.getAmountPaid()==0){
										if(svo.getDepartment().equalsIgnoreCase(sVO.getDepartment())){									
											groupList2.add(svo);
										}
									}
								}
							}
							if(groupList2.size()!=0){
								session.setAttribute("groupList",groupList2);
								request.setAttribute("groupList",groupList2);
								request.setAttribute("display","display");
							}
						}
					}else{
						request.setAttribute("status","MMfi integration not done for service worklist");
					}
				}	
			}
			if(sVO.getNurseActivity()!=null &&(!(sVO.getNurseActivity().equalsIgnoreCase("")))){
				serviceList									=	sdao.searchNurseActivityDetails(sVO);
				request.setAttribute("serviceList",serviceList);
				session.setAttribute("serviceList",serviceList);
				request.setAttribute("display","display");
			}
			if(sVO.getServiceGroup()!=null &&(!(sVO.getServiceGroup().equalsIgnoreCase("")))){
				groupList									=	sdao.searchGroupDetails(sVO);
				session.setAttribute("groupList",groupList);
				request.setAttribute("groupList",groupList);
				request.setAttribute("display","display");
			}
			if(sVO.getDietPlan()!=null &&(!sVO.getDietPlan().equalsIgnoreCase(""))){
				dietList									=	sdao.searchDPlanDetails(sVO);	
				session.setAttribute("dietList",dietList);
				request.setAttribute("dietList",dietList);
			}
		}catch(Exception e){
			request.setAttribute("status","Transaction Failed");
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
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward searchBedTransaferDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		String s="";
		try{
			ArrayList list									=	new ArrayList();
			String type										=	request.getParameter("Type");
			if(type.equalsIgnoreCase("BT")){
				list										=	sdao.getBedTransferDetails();
				s											=	"transferSuccess";
			}
			if(type.equalsIgnoreCase("BM")){
				list										=	sdao.getBedMaintainence();
				s											=	"mainSuccess";
			}
			request.setAttribute("TransferList",list);
		}catch(Exception e){
			request.setAttribute("status","Transaction Failed");
			log.error(e);
		}
		return mapping.findForward(s);
	}
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return message
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward confirmBedMTransfer(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try{
			ArrayList list									=	new ArrayList();
			String bed										=	request.getParameter("bedId");
			sdao.updateBedMain(bed);
			list											=	sdao.getBedMaintainence();
			request.setAttribute("TransferList",list);
			request.setAttribute("status","Bed moved to available successfully");
		}catch(Exception e){
			request.setAttribute("status","Transaction Failed");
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
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward confirmTransfer(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws IOException, ServletException {
		try{
			ArrayList list									=	new ArrayList();
			String bed=request.getParameter("bedId");
			String sourceBed=request.getParameter("sourceBedId");
			sdao.updateBedTranfer(bed,"O");
			sdao.updateBedTranfer(sourceBed,"M");
			list=sdao.getBedTransferDetails();
			request.setAttribute("TransferList",list);
			request.setAttribute("status","Bed status changed successfully");
		}catch(Exception e){
			request.setAttribute("status","Transaction Failed");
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
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward getPharmacyDetails(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		try{
			ArrayList list=new ArrayList();
			HttpSession session=request.getSession(false);
			UserProfilesTbl user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String s								=	request.getParameter("ID");
			String s2								=	request.getParameter("service");
			String patientId						=	request.getParameter("patientId");
			String episodeId						=	request.getParameter("episodeId");
			String episodeType						=	request.getParameter("episodeType");
			if(episodeType.equalsIgnoreCase("ipd") || episodeType.equalsIgnoreCase("amb") || episodeType.equalsIgnoreCase("emg")){
				list								=	sdao.pharmacyList(patientId,episodeId,s,episodeType);
			}
			if(episodeType.equalsIgnoreCase("opd")){
				list								=	sdao.pharmacyListopd(patientId,episodeId,s,episodeType,user.getMasterStoreTbl().getStoreId());
			}
			if(list!=null && list.size()>0){
				request.setAttribute("pharmacyList",list);
			}else{
				request.setAttribute("status","No Records Found");
			}
			request.setAttribute("rowNo",s2);
		}catch(Exception e){
			request.setAttribute("status","Transaction Failed");
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws ServletException
	 */
	public ActionForward reset(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		return mapping.findForward("success");
	}
	
	public ActionForward searchPendingServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate=null;
		Date toDate=null;
		SimpleDateFormat sdf=new SimpleDateFormat(util.getDateFormat());
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	sdao.searchPendingServices(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			for(Object[] ed : list) {
				row 			= 	new JsonArray();
				if(ed!=null){
					if(ed.length>0 && ed[0]!=null){
						row.add(new JsonPrimitive(sdf.format((Date)ed[0])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.length>1 && ed[1]!=null && !ed[1].toString().equals("")){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.length>2 && ed[2]!=null && !ed[2].toString().equals("")){
						row.add(new JsonPrimitive(ed[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.length>3 && ed[3]!=null && !ed[3].toString().equals("")){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.length>4 && ed[4]!=null && !ed[4].toString().equals("")){
						row.add(new JsonPrimitive(ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.length>5 && ed[5]!=null && !ed[5].toString().equals("")){
						row.add(new JsonPrimitive(ed[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.length>6 && ed[6]!=null && !ed[6].toString().equals("")){
						row.add(new JsonPrimitive(ed[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.length>7 && ed[7]!=null && !ed[7].toString().equals("")){
						row.add(new JsonPrimitive(ed[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					row.add(new JsonPrimitive(""));
					if(ed.length>8 && ed[8]!=null && !ed[8].toString().equals("")){
						row.add(new JsonPrimitive(ed[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}	
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward confirmService(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			boolean flag=false;
			flag		=	sdao.confirmService(Integer.parseInt(request.getParameter("serId")));
			if(flag){
				response.getWriter().print("Service Confirm succesfully");
			}else{
				response.getWriter().print("Failed to confirm Service");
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
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	
	public ActionForward searchPharmacyPendingServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		Collection<Object[]> list	=	new ArrayList<Object[]>();
		JQueryDataTableParamModel param 	= 	DataTablesParamUtility.getParam(request);
		String fromDate1=request.getParameter("fromDate");
		String toDate1=request.getParameter("toDate");
		Date fromDate=null;
		Date toDate=null;
		SimpleDateFormat sdf=new SimpleDateFormat(util.getDateFormat());
		if(fromDate1!=null && !fromDate1.equals("")){
			fromDate=util.convertStringToDateFormat(fromDate1);
		}
		if(toDate1!=null && !toDate1.equals("")){
			toDate=util.convertStringToDateFormat(toDate1);
		}
		String sEcho 			= 	param.sEcho;
		long pageNo				=	0;
		if(param.iDisplayStart==0){
			pageNo				=	1;
		}else{
			pageNo				=	(param.iDisplayStart/param.iDisplayLength)+1;
		}
		EntityWithPageCount ep	=	sdao.searchPharmacyPendingServices(fromDate, toDate,pageNo, param.iDisplayLength,param.sSearch,param.iSortColumnIndex,param.sSortDirection,param.sEcho,request.getParameter("patientId"));
		list					=	ep.getObjects();//dao.searchEpisode(fromDate,toDate);
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; //value will be set when code filters patient by keyword
		JsonArray data 			= 	new JsonArray(); //data that will be shown in the table
		iTotalRecords 			= 	ep.getPageCount();//list.size();
		iTotalDisplayRecords 	= 	ep.getPageCount();
		try {
			JsonObject jsonResponse 		= 	new JsonObject();			
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords", iTotalDisplayRecords);
			JsonArray row 		=	null;
			for(Object[] ed : list) {
				row 			= 	new JsonArray();
				if(ed!=null){
					if(ed.length>0 && ed[0]!=null){
						row.add(new JsonPrimitive(sdf.format((Date)ed[0])));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.length>1 && ed[1]!=null && !ed[1].toString().equals("")){
						row.add(new JsonPrimitive(ed[1].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.length>2 && ed[2]!=null && !ed[2].toString().equals("")){
						row.add(new JsonPrimitive(ed[2].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.length>3 && ed[3]!=null && !ed[3].toString().equals("")){
						row.add(new JsonPrimitive(ed[3].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.length>4 && ed[4]!=null && !ed[4].toString().equals("")){
						row.add(new JsonPrimitive(ed[4].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.length>5 && ed[5]!=null && !ed[5].toString().equals("")){
						row.add(new JsonPrimitive(ed[5].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.length>6 && ed[6]!=null && !ed[6].toString().equals("")){
						row.add(new JsonPrimitive(ed[6].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					if(ed.length>7 && ed[7]!=null && !ed[7].toString().equals("")){
						row.add(new JsonPrimitive(ed[7].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					row.add(new JsonPrimitive(""));
					if(ed.length>8 && ed[8]!=null && !ed[8].toString().equals("")){
						row.add(new JsonPrimitive(ed[8].toString()));
					}else{
						row.add(new JsonPrimitive(""));
					}
					data.add(row);
				}
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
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
	
	public ActionForward cancelPharmacyService(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception{
		try{
			boolean flag=false;
			flag		=	sdao.cancelPharmacyService(Integer.parseInt(request.getParameter("serId")),request);
			if(flag){
				response.getWriter().print("Service Cancelled succesfully");
			}else{
				response.getWriter().print("Failed to Cancelled Service");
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
			log.error(e);
			return mapping.findForward("failure");
		}
	}
}