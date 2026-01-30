package com.cgsl.neura.operations;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.MRPReportVO;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterMovementTypeTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterUomTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PurchaseRequistionItemTbl;
import com.cgsl.neura.bean.PurchaseRequistionTbl;
import com.cgsl.neura.bean.ReservationHeaderTbl;
import com.cgsl.neura.bean.ReservationItemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class MRPDBAction extends DispatchAction {
	 Utility util=Utility.getInstance();

	public ActionForward executeMRP(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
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
		int year = Calendar.getInstance().get(Calendar.YEAR);
		Calendar cal = Calendar.getInstance();
    	cal.getTime();
		String locationid="",matid="",storeid="",matdesc="",planDate="",sDate="";;
		int pldate=0,grdate=0,purdate=0;
		boolean flag=false;
		boolean prflag=true;
		ArrayList storeList=null;
		ArrayList stores=null;
		ArrayList storeItem=null;
		ArrayList prList=null;
		ArrayList GenPRList=new ArrayList();
		ArrayList matTimeList=new ArrayList();
		//String centralStore ="";
		MRPReportVO mrplistvo=null;
		Long qtysum=0L;
		long reqQty=0;
		long q_ty_sum=0;
		MRPReportVO mrpvo=new MRPReportVO();
		ReservationHeaderTbl savebean = new ReservationHeaderTbl();
		ReservationItemTbl resbean	=	new ReservationItemTbl();
		PurchaseRequistionTbl 	prvo	=	new PurchaseRequistionTbl();
		PurchaseRequistionItemTbl 	prlinevo	=	new	PurchaseRequistionItemTbl();
		if(request.getParameter("matID")!=null){
			if(request.getParameter("matID").equals("")){
				matid=request.getParameter("matID");
				mrpvo.setMaterialid(matid);
				flag=true;
			}else{
				matid=request.getParameter("matID");
				mrpvo.setMaterialid(matid);
			}
		
		}
		String ckPR="", scheduling="";
		boolean checkPR=false,checkSchedule=false;
		if(request.getParameter("createPR")!=null){
			 if(request.getParameter("createPR").equals("on")){
				 checkPR=true;
				 ckPR=request.getParameter("createPR");
				 request.setAttribute("ckPR",ckPR);
			 }else{
				 request.setAttribute("ckPR","");
			 }
		}
		if(request.getParameter("scheduling")!=null){
			if(request.getParameter("scheduling").equals("on")){
				checkSchedule=true;
				scheduling = request.getParameter("scheduling");
				request.setAttribute("schedule",scheduling);
			}else{
				request.setAttribute("schedule","");	
			}
		}
		if(request.getParameter("mrpdate")!=null){
			planDate=request.getParameter("mrpdate");
		}
		if(request.getParameter("locationID")!=null){
			locationid= request.getParameter("locationID");
			mrpvo.setLocation(locationid);
			String locdesc=util.getLocationNameFromLocationId(Integer.parseInt(locationid));
			if(flag){
				request.setAttribute("MMsg","All Materials in "+locdesc);
			}
		}
		request.setAttribute("loc",locationid);
		request.setAttribute("Material",matid);
		MRPDao mrpdao=new MRPDao();
		stores = mrpdao.storesBylocation(mrpvo);
		Iterator store_itlist = stores.iterator();
		while(store_itlist.hasNext()){
			MRPReportVO mrp_vo = (MRPReportVO)store_itlist.next();
			storeList=mrpdao.StoreList(mrp_vo);
			MRPReportVO mrpcentral=new MRPReportVO();
			boolean centralBool=false;
			int i=1;
			if(storeList!=null){
				 Iterator storeit=storeList.iterator();
				 while(storeit.hasNext()){
					  MRPReportVO mrp=(MRPReportVO)storeit.next();
					  	  if(matid.equals("")){
					  		  if(mrp.getCentralstore().equals("1")){
					  			  centralBool=true;
					  			  mrpcentral=mrp;
					  		  }else{
					  			  storeItem=mrpdao.StoreListByID(mrp.getStoreid(),matid,locationid);
					  			  if(storeItem.size()>0){
					  				  Iterator stit=storeItem.iterator();
					  				  while(stit.hasNext()){
					  					  MRPReportVO m_rp=(MRPReportVO)stit.next();
					  					  MRPReportVO mr_p=new MRPReportVO();
										  int rpoint=0;
										  int qty = 0;
										  int replinishqty=0;
										  int reqqty = 0;
							  	  	  	  boolean reservbool = true;
										  mr_p.setMattypeid(m_rp.getMattypeid());
										  if(m_rp.getLotsizeID().equals("1001") || m_rp.getLotsizeID().equals("1002") ){
											  if(m_rp.getTotalstock()!=null && !m_rp.getTotalstock().equals("")){
													  qty= Integer.parseInt(m_rp.getTotalstock());
											  }
											  if(m_rp.getReplinishqty()!=null && !m_rp.getReplinishqty().equals("")){
													replinishqty=Integer.parseInt(m_rp.getReplinishqty());
											  }
											  if(m_rp.getReorderpint()!=null && !m_rp.getReorderpint().equals("")){
													  rpoint=Integer.parseInt(m_rp.getReorderpint());
											  }
											  if(replinishqty>qty){
												  reqqty = replinishqty - qty;
											  }else{
												  reqqty = qty - replinishqty;
											  }
										  }
										  qtysum=mrpdao.ReservationList(m_rp.getMaterialid(),mrp.getStoreid());
									      if(qtysum!=null){
									    	  q_ty_sum=qtysum;
									      }else{
									    	  q_ty_sum=0;
									      }	
									      if(q_ty_sum<reqqty || q_ty_sum==0){
									    	  if(qty<rpoint){
									    		  if(qtysum!=null){
									    			  long qty_sum=qtysum;
									    			  reqQty=reqqty-qty_sum;
									    		  }else{
									    			  reqQty=reqqty;
									    		  }
									    	  }else{
									    		  reservbool = false;
									    	  }
									    	  if(reservbool){
									    		  	MasterMovementTypeTbl movType   =  null;
									    			MasterStoreTbl  recstore			=	new MasterStoreTbl();
									    			MasterLocationTbl locationByLoc		=	new MasterLocationTbl();
									    			if(request.getParameter("mrpdate")!=null){
									    				Date converteddate=util.convertStringToDateFormat(request.getParameter("mrpdate"));
									    				savebean.setBaseLineDate(converteddate);
									    			}
									    			recstore.setStoreId(Integer.parseInt(m_rp.getStoreid()));
									    			savebean.setMasterStoreTbl(recstore);
									    			locationByLoc.setLocationId(Integer.parseInt(locationid));
									    			savebean.setMasterLocationTblByLocationId(locationByLoc);
									    			savebean.setMasterGlAccountTbl(null);
									    			savebean.setMasterCostCenterTbl(null);
									    			movType =(MasterMovementTypeTbl)util.getObject("MasterMovementTypeTbl", "movementTypeCode", "123", 0,0);
									    			savebean.setMasterMovementTypeTbl(movType);
									    		    savebean.setGeneratedDate(date);
									    		    savebean.setGeneratedTime(cal.getTime());
									    		    savebean.setGeneratedBy(genBy);
									    		    String id = util.getCurrentRunningNumber(1063,year,user.getMasterServiceEntityTbl().getServiceEntityId());
									    			boolean saveHeaderflag = false;
									    			if(id!=null && id!=""){
									    				savebean.setReservationId(id);
									    				saveHeaderflag	= util.save(savebean);
									    				if(saveHeaderflag){
									    					util.updateCurrentRunningNumber(1063,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
									    				}
									    			}
									    		    mr_p.setReqty(""+reqQty);
									    		    if(m_rp.getTotalstock()!=null){
									    		    	 mr_p.setTotalstock(m_rp.getTotalstock());
									    		    }else{
									    		    	 mr_p.setTotalstock("0");
									    		    }
									    		    resbean.setReservationHeaderTbl(savebean);
									    		    mr_p.setPrid("Reserv/"+id);
									    		    MsMatServiceHeaderSpTbl materailser = new MsMatServiceHeaderSpTbl();
													MasterLocationTbl lineLocation	 =	new MasterLocationTbl();
													MasterStoreTbl 	  lineStore		 =  new MasterStoreTbl();
													MasterUomTbl lineUom	= new MasterUomTbl();
													materailser.setMaterialServiceSpId(m_rp.getMaterialid());
													resbean.setMsMatServiceHeaderSpTbl(materailser);
									    		    String mdes=util.getMaterialNameFromMaterialId(m_rp.getMaterialid());
									    		    mr_p.setMatdesc(mdes);
									    		    mr_p.setMaterialid(m_rp.getMaterialid());
									    		    mr_p.setStoreid(mrp.getStoreid());
									    		 	mr_p.setMattypeid(m_rp.getMattypeid());
									    		 	resbean.setLineItemId(i);
									    		 	if(!m_rp.getReqty().equals("")){
									    		 		resbean.setQantity(new Integer(m_rp.getReqty()).intValue());
									    		 	}
									    		    if(checkSchedule){
									    			    matTimeList=mrpdao.MaterialTimeList(m_rp.getMaterialid());
									    			    Iterator mattimeit=matTimeList.iterator();
									    			    MRPReportVO m_r_p=null;
									    			    while(mattimeit.hasNext()){
									    			    	m_r_p=(MRPReportVO)mattimeit.next();
									    			    	if(m_r_p.getPlandeltime()!=null && !m_r_p.getPlandeltime().equals("0")){
									    			    		pldate=Integer.parseInt(m_r_p.getPlandeltime());
									    			    	}
									    			    	if(m_r_p.getGrProcessTime()!=null && !m_r_p.getGrProcessTime().equals("0")){
									    			    		grdate=Integer.parseInt(m_r_p.getGrProcessTime());
									    			    	}
									    			    	if(m_r_p.getPurprocetime()!=null && !m_r_p.getPurprocetime().equals("0")){
									    			    		purdate=Integer.parseInt(m_r_p.getPurprocetime());
									    			    	}
									    			    	if((pldate+grdate+purdate)!=0){
																String arrFrom[]=planDate.split("/");
																Calendar from = Calendar.getInstance();
																from.set(Integer.parseInt(arrFrom[0]),Integer.parseInt(arrFrom[1])-1,Integer.parseInt(arrFrom[2]));
																Date dt=from.getTime();
																Calendar c = Calendar.getInstance();
																c.setTime(dt);
																c.add(Calendar.DATE,(pldate+grdate+purdate));
																dt = c.getTime();
																SimpleDateFormat sdf					=	new SimpleDateFormat("yyyy-MM-dd");
																sDate=sdf.format(dt);	
																mr_p.setDeliveryDate(sDate);
									    				  }
									    			  }
									    			  request.setAttribute("SCH","SCH");
									    		  }
									    		  lineUom.setUomId(null);
									    		  resbean.setMasterUomTbl(lineUom);
									    		  lineStore.setStoreId(Integer.parseInt(m_rp.getStoreid()));
									    		  resbean.setMasterStoreTblByItem(lineStore);
									    		  resbean.setMasterCostCenterTbl(null);
									    		  resbean.setMasterGlAccountTbl(null);
									    		  lineLocation.setLocationId(Integer.parseInt(locationid));
									    		  resbean.setMasterLocationTbl(lineLocation); 
									    		  lineUom.setUomId(Integer.parseInt(m_rp.getBaseUnit()));
									    		  resbean.setMasterUomTbl(lineUom);
									    		  util.save(resbean);
									    		  GenPRList.add(mr_p);
									    		  i++;
									    	  }
									      }else{
									    	  ArrayList reservedList = null;
									    	  reservedList=mrpdao.ReservedList(m_rp.getMaterialid(),mrp.getStoreid());
									    	  Iterator reservedIt = reservedList.iterator();
									    	  while(reservedIt.hasNext()){
									    		  ReservationItemTbl res = (ReservationItemTbl)reservedIt.next();
									    		  mr_p.setPrid("OldReserv/"+res.getReservationHeaderTbl().getReservationId());
									    		  mr_p.setReqty(""+res.getQantity());
									    		  mr_p.setMaterialid(res.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
									    		 String matName=util.getMaterialNameFromMaterialId(res.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
									    		  mr_p.setMatdesc(matName);
									    		  mr_p.setStoreid(res.getMasterStoreTblByItem().getStoreId().toString());
									    	  }
									    	  if(m_rp.getTotalstock()!=null){
									    		  	mr_p.setTotalstock(m_rp.getTotalstock());
								    		  }else{
								    		    	 mr_p.setTotalstock("0");
								    		  }
									    	  if(checkSchedule){
									    		  matTimeList=mrpdao.MaterialTimeList(matid);
									    		  Iterator mattimeit=matTimeList.iterator();
									    		  MRPReportVO m_r_p=null;
									    		  while(mattimeit.hasNext()){
									    			  m_r_p=(MRPReportVO)mattimeit.next();
									    			  if(m_r_p.getPlandeltime()!=null && !m_r_p.getPlandeltime().equals("0")){
									    				  pldate=Integer.parseInt(m_r_p.getPlandeltime());
									    			  }
									    			  if(m_r_p.getGrProcessTime()!=null  && !m_r_p.getGrProcessTime().equals("0")){
									    				  grdate=Integer.parseInt(m_r_p.getGrProcessTime());
									    			  }
									    			  if(m_r_p.getPurprocetime()!=null  && !m_r_p.getPurprocetime().equals("0")){
									    				  purdate=Integer.parseInt(m_r_p.getPurprocetime());
									    			  }
									    			  if((pldate+grdate+purdate)!=0){
									    				  String arrFrom[]=planDate.split("/");
									    				  Calendar from = Calendar.getInstance();
									    				  from.set(Integer.parseInt(arrFrom[0]),Integer.parseInt(arrFrom[1])-1,Integer.parseInt(arrFrom[2]));
									    				  Date dt=from.getTime();
									    				  Calendar c = Calendar.getInstance();
									    				  c.setTime(dt);
									    				  c.add(Calendar.DATE,(pldate+grdate+purdate));
									    				  dt = c.getTime();
									    				  SimpleDateFormat sdf					=	new SimpleDateFormat("yyyy-MM-dd");
														  sDate=sdf.format(dt);	
									    				  mr_p.setDeliveryDate(sDate);
									    			  }
									    			  GenPRList.add(mr_p);
									    		  }
									    		  request.setAttribute("SCH","SCH");
									    	  }
									      }
					  				  }
					  			  }
	                        }
					  	  }else{
					  	  	  if(mrp.getCentralstore().equals("1")){
					  	  		  centralBool=true;
					  	  		  mrpcentral=mrp;
					  	  	  }else{
					  	  	    storeItem=mrpdao.StoreListByID(mrp.getStoreid(),matid,locationid);
					  	  	    Iterator stitemit=storeItem.iterator();
					  	  	    while(stitemit.hasNext()){
					  	  	    	MRPReportVO m_rp=(MRPReportVO)stitemit.next();
					  	  	    	MRPReportVO mr_p=new MRPReportVO();
					  	  	    	int rpoint=0;
					  	  	    	int qty = 0;
					  	  	    	int replinishqty=0;
					  	  	    	int reqqty = 0;
					  	  	    	boolean reservbool = true;
					  	  	    	mr_p.setMattypeid(m_rp.getMattypeid());
					  	  	    	if(m_rp.getLotsizeID().equals("1001") || m_rp.getLotsizeID().equals("1002") ){
					  	  	    		if(m_rp.getTotalstock()!=null){
					  	  	    			if(!m_rp.getTotalstock().equals("")){
					  	  	    				qty= Integer.parseInt(m_rp.getTotalstock());
					  	  	    			}
					  	  	    		}
									 	if(m_rp.getReplinishqty()!=null){
									 		if(!m_rp.getReplinishqty().equals("")){
												replinishqty=Integer.parseInt(m_rp.getReplinishqty());
									 		}
									 	}
									 	if(m_rp.getReorderpint()!=null){
									 		if(!m_rp.getReorderpint().equals("")){
									 			rpoint=Integer.parseInt(m_rp.getReorderpint());
									 		}
									 	}
									 	if(replinishqty>qty){
									 		reqqty = replinishqty - qty;
									 	}else{
									 		reqqty = qty - replinishqty;
									 	}
					  	  	    	}
					  	  	    	qtysum=mrpdao.ReservationList(matid,mrp.getStoreid());
					  	  	    	if(qtysum!=null){
					  	  	    		q_ty_sum=qtysum.intValue();
					  	  	    	}else{
					  	  	    		q_ty_sum=0;
					  	  	    	}
					  	  	    	if(q_ty_sum<reqqty || q_ty_sum==0){
					  	  	    		if(qty<rpoint){
					  	  	    			if(qtysum!=null && !qtysum.equals("") ){
					  	  	    				int qty_sum=qtysum.intValue();
					  	  	    				reqQty=reqqty-qty_sum;
					  	  	    			}else{
					  	  	    				reqQty=reqqty;
					  	  	    			}
					  	  	    		}else{
					  	  	    			reservbool = false;
					  	  	    		}
					  	  	    		if(reservbool){
						  	  	    		MasterMovementTypeTbl movType   =   new MasterMovementTypeTbl();
							    			MasterStoreTbl  recstore			=	new MasterStoreTbl();
							    			MasterLocationTbl locationByLoc		=	new MasterLocationTbl();
							    			if(request.getParameter("mrpdate")!=null){
							    				Date converteddate=util.convertStringToDateFormat(request.getParameter("mrpdate"));
							    				savebean.setBaseLineDate(converteddate);
							    			}
							    			recstore.setStoreId(Integer.parseInt(mrp.getStoreid()));
							    			savebean.setMasterStoreTbl(recstore);
							    			locationByLoc.setLocationId(Integer.parseInt(locationid));
							    			savebean.setMasterLocationTblByLocationId(locationByLoc);	
							    			savebean.setMasterGlAccountTbl(null);
							    			movType =(MasterMovementTypeTbl)util.getObject("MasterMovementTypeTbl", "movementTypeCode", "123", 0,0);
							    			savebean.setMasterMovementTypeTbl(movType);
							    		    savebean.setGeneratedDate(date);
							    		    savebean.setGeneratedTime(cal.getTime());
							    		    savebean.setGeneratedBy(genBy);
							    		    String id = util.getCurrentRunningNumber(1063,year,user.getMasterServiceEntityTbl().getServiceEntityId());
							    		    if(id!=null && id!=""){
							    				savebean.setReservationId(id);
							    				util.save(savebean);
							    				util.updateCurrentRunningNumber(1063,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
							    			}
							    		    m_rp.setReqty(""+reqQty);
											mr_p.setReqty(""+reqQty);
											if(m_rp.getTotalstock()!=null){
												mr_p.setTotalstock(m_rp.getTotalstock());
											}else {
												mr_p.setTotalstock("0");
											}
											resbean.setReservationHeaderTbl(savebean);
											mr_p.setPrid("NewReserv/"+savebean.getReservationId());
											MsMatServiceHeaderSpTbl materailser = new MsMatServiceHeaderSpTbl();
											MasterLocationTbl lineLocation	 =	new MasterLocationTbl();
											MasterStoreTbl 	  lineStore		 =  new MasterStoreTbl();
											MasterUomTbl lineUom	= new MasterUomTbl();
					  	  	    			String mdes=util.getMaterialNameFromMaterialId(m_rp.getMaterialid());
					  	  	    			mr_p.setMatdesc(mdes);
					  	  	    			mr_p.setMaterialid(m_rp.getMaterialid());
					  	  	    			materailser.setMaterialServiceSpId(m_rp.getMaterialid());
					  	  	    			resbean.setMsMatServiceHeaderSpTbl(materailser);
					  	  	    			resbean.setLineItemId(i);
					  	  	    			if(!m_rp.getReqty().equals("")){
					  	  	    				resbean.setQantity(new Integer(m_rp.getReqty()).intValue());
					  	  	    			}
											if(checkSchedule){
												matTimeList=mrpdao.MaterialTimeList(matid);
												Iterator mattimeit=matTimeList.iterator();
												MRPReportVO m_r_p=null;
												while(mattimeit.hasNext()){
													m_r_p=(MRPReportVO)mattimeit.next();
													if(m_r_p.getPlandeltime()!=null && !m_r_p.getPlandeltime().equals("0")){
														pldate=Integer.parseInt(m_r_p.getPlandeltime());
													}
													if(m_r_p.getGrProcessTime()!=null && !m_r_p.getGrProcessTime().equals("0")){
														grdate=Integer.parseInt(m_r_p.getGrProcessTime());
													}
													if(m_r_p.getPurprocetime()!=null && !m_r_p.getPurprocetime().equals("0")){
														purdate=Integer.parseInt(m_r_p.getPurprocetime());
													}
													if((pldate+grdate+purdate)!=0){
														String arrFrom[]=planDate.split("/");
														Calendar from = Calendar.getInstance();
														from.set(Integer.parseInt(arrFrom[0]),Integer.parseInt(arrFrom[1])-1,Integer.parseInt(arrFrom[2]));
														Date dt=from.getTime();
														Calendar c = Calendar.getInstance();
														c.setTime(dt);
														c.add(Calendar.DATE,(pldate+grdate+purdate));
														dt = c.getTime();
														SimpleDateFormat sdf					=	new SimpleDateFormat("yyyy-MM-dd");
														sDate=sdf.format(dt);	
												        mr_p.setDeliveryDate(sDate);
													}
												}
												request.setAttribute("SCH","SCH");
											}
											lineUom.setUomId(0);
								    		resbean.setMasterUomTbl(lineUom);
								    		lineStore.setStoreId(Integer.parseInt(m_rp.getStoreid()));
								    		resbean.setMasterStoreTblByItem(lineStore);
								    		resbean.setMasterCostCenterTbl(null);
								    		resbean.setMasterGlAccountTbl(null);
								    		lineLocation.setLocationId(Integer.parseInt(locationid));
								    		resbean.setMasterLocationTbl(lineLocation); 
								    		lineUom.setUomId(Integer.parseInt(m_rp.getBaseUnit()));
								    		resbean.setMasterUomTbl(lineUom);
								    		 util.save(resbean);
											GenPRList.add(mr_p);
											i++;
					  	  	    		}
					  	  	    }else{
					  	  	    	   ArrayList reservedList = new ArrayList();
									   reservedList=mrpdao.ReservedList(matid,mrp.getStoreid());
									   Iterator reservedIt = reservedList.iterator();
									   while(reservedIt.hasNext()){
										    ReservationItemTbl res = (ReservationItemTbl)reservedIt.next();
											mr_p.setPrid("OldReserv/"+res.getReservationHeaderTbl().getReservationId());
											mr_p.setReqty(""+res.getQantity());
											mr_p.setMaterialid(res.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
											String matName=util.getMaterialNameFromMaterialId(res.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
											mr_p.setMatdesc(matName);
											mr_p.setStoreid(res.getMasterStoreTblByItem().getStoreId().toString());
									   }
									   if(m_rp.getTotalstock()!=null){
										   mr_p.setTotalstock(m_rp.getTotalstock());
									   }else {
										   mr_p.setTotalstock("0");
									   }
									   if(checkSchedule){
										   matTimeList=mrpdao.MaterialTimeList(matid);
										   Iterator mattimeit=matTimeList.iterator();
										   MRPReportVO m_r_p=null;
											while(mattimeit.hasNext()){
												m_r_p=(MRPReportVO)mattimeit.next();
												if(m_r_p.getPlandeltime()!=null && !m_r_p.getPlandeltime().equals("0")){
													pldate=Integer.parseInt(m_r_p.getPlandeltime());
												}
												if(m_r_p.getGrProcessTime()!=null && !m_r_p.getGrProcessTime().equals("0")){
													grdate=Integer.parseInt(m_r_p.getGrProcessTime());
												}
												if(m_r_p.getPurprocetime()!=null && !m_r_p.getPurprocetime().equals("0")){
													purdate=Integer.parseInt(m_r_p.getPurprocetime());
												}
												if((pldate+grdate+purdate)!=0){
													String arrFrom[]=planDate.split("/");
													Calendar from = Calendar.getInstance();
													from.set(Integer.parseInt(arrFrom[0]),Integer.parseInt(arrFrom[1])-1,Integer.parseInt(arrFrom[2]));
													Date dt=from.getTime();
													Calendar c = Calendar.getInstance();
													c.setTime(dt);
													c.add(Calendar.DATE,(pldate+grdate+purdate));
													dt = c.getTime();
													SimpleDateFormat sdf					=	new SimpleDateFormat("yyyy-MM-dd");
													sDate=sdf.format(dt);	
													mr_p.setDeliveryDate(sDate);
										  	  }
											GenPRList.add(mr_p);
										 }
										request.setAttribute("SCH","SCH");
									 }
					  	  	    }
					  	  	  }
					  	     }
					  	  }
				}
				if(checkPR){
					 if(matid.equals("")){
						 if(centralBool){
							 storeid=mrpcentral.getStoreid();
							 storeItem=mrpdao.CentralStoreListById(storeid,matid,locationid);
							 Iterator centralit=storeItem.iterator();
							 MRPReportVO mrpcentralvo=null;
							 int k=1;
							 int prqty = 0;
							 while(centralit.hasNext()){
								 mrpcentralvo=(MRPReportVO)centralit.next();
								 mrplistvo=new MRPReportVO();
								 prList=mrpdao.PRListbyMatid(mrpcentralvo.getMaterialid());
								 if(prList.size()>=0){
								    	Iterator prlistit =prList.iterator();
								 		if(prlistit.hasNext()){
								 			PurchaseRequistionItemTbl pr =(PurchaseRequistionItemTbl)prlistit.next();
								 			if(pr.getQuantity()!=null && !pr.getQuantity().equals("")){
								 				prqty = pr.getQuantityL().intValue();
								 			}
								 		 }
										 int qty=0;
										 int rpoint=0;
										 int maxstock=0;
										 int reqqty =0;
										 int genqty = 0;
										 if(mrpcentralvo.getTotalstock()!=null && !mrpcentralvo.getTotalstock().equals("")){
										 		qty = new Integer(mrpcentralvo.getTotalstock()).intValue();
										 }
										 if(mrpcentralvo.getReorderpint()!=null && !mrpcentralvo.getReorderpint().equals("")){
										 		rpoint = new Integer(mrpcentralvo.getReorderpint()).intValue();
										 }
										 if(mrpcentralvo.getReplinishqty()!=null && !mrpcentralvo.getReplinishqty().equals("")){
												maxstock = new Integer(mrpcentralvo.getReplinishqty()).intValue();
										 }
										 if(mrpcentralvo.getLotsizeID()!=null && mrpcentralvo.getLotsizeID().equals("1002")){
											 if(maxstock > qty){
												 reqqty = maxstock - qty;
											 }else{
												 reqqty = qty - maxstock;
											 }
										 }else{
											if(rpoint > qty){
												reqqty=rpoint - qty;
											}else{
												reqqty = qty - reqqty;
											}
										 }
										 if(reqqty>prqty){
											 genqty = reqqty - prqty;	
											 prflag = true;
										 }else{
											 prflag = false;
										 }
										 mrplistvo.setTotalstock(""+qty); 
						                 if(prflag){
											    if(k==1){
													prvo.setGeneratedDate(date);
													prvo.setGeneratedTime(cal.getTime());
													prvo.setGeneratedBy(genBy);
													String id 						=	util.getCurrentRunningNumber(1056,year,user.getMasterServiceEntityTbl().getServiceEntityId());
													boolean saveflag				=	false;
													if(id!=null && !id.equalsIgnoreCase("")){
														prvo.setPrId(id);
														saveflag				=	util.save(prvo);
													}
													if(saveflag){
														util.updateCurrentRunningNumber(1056,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
													}
											     }
												 prlinevo.setPurchaseRequistionTbl(prvo);	
												 mrplistvo.setPrid("NewPR/"+prvo.getPrId());			
												 prlinevo.setLineItemNo(k);
												 prlinevo.setMasterAccountAssignmentTbl(null);
												 prlinevo.setItemStatus((byte)0);
												 MsMatServiceHeaderSpTbl  mmsh = new MsMatServiceHeaderSpTbl();
												 mmsh.setMaterialServiceSpId(mrpcentralvo.getMaterialid());
												 matdesc=util.getMaterialNameFromMaterialId(mrpcentralvo.getMaterialid());
												 mmsh.setMaterialDesc(matdesc);
												 prlinevo.setServiceMaterialDesc(matdesc);
												 prlinevo.setMsMatServiceHeaderSpTbl(mmsh);
												 MasterStoreTbl store  = new MasterStoreTbl();
												 store.setStoreId(Integer.parseInt(mrpcentralvo.getStoreid()));
												 prlinevo.setMasterStoreTbl(store);
												 MasterLocationTbl loccc = new MasterLocationTbl();
												 loccc.setLocationId(Integer.parseInt(locationid));
												 prlinevo.setMasterLocationTbl(loccc);
												 mrplistvo.setMatdesc(matdesc);
											     mrplistvo.setMaterialid(mrpcentralvo.getMaterialid());
												 prlinevo.setStatus("MRP");
												 prlinevo.setMasterUomTbl(null);
												 prlinevo.setMasterBuyingGroupTbl(null);
												 prlinevo.setDeliveryDate(date);
												 String str=util.getMaterialGroupFromMaterialID(mrpcentralvo.getMaterialid());
												 String[] grp=str.split("-");
												 MasterMaterialGroupSpTbl matGrp	=	new MasterMaterialGroupSpTbl();
												 matGrp.setMaterialGroupSpId(Long.parseLong(grp[0]));
												 matGrp.setMaterialGroupSpDesc(grp[1]);
											     prlinevo.setMasterMaterialGroupSpTbl(matGrp);
												 prlinevo.setPrice(0.0);
												 prlinevo.setTotvalue("0");
												 prlinevo.setMasterPurchaseUnitTbl(null);
												 mrplistvo.setMainStore(storeid);
												 mrplistvo.setMattypeid(mrpcentralvo.getMattypeid());
												 if(checkSchedule){
													matTimeList=mrpdao.MaterialTimeList(mrpcentralvo.getMaterialid());
													Iterator mattimeit=matTimeList.iterator();
													MRPReportVO m_r_p=null;
													while(mattimeit.hasNext()){
														m_r_p=(MRPReportVO)mattimeit.next();
														if(m_r_p.getPlandeltime()!=null  && !m_r_p.getPlandeltime().equals("0")){
															pldate=Integer.parseInt(m_r_p.getPlandeltime());
														}
														if(m_r_p.getGrProcessTime()!=null &&  !m_r_p.getGrProcessTime().equals("0")){
															grdate=Integer.parseInt(m_r_p.getGrProcessTime());
														}
														if(m_r_p.getPurprocetime()!=null && !m_r_p.getPurprocetime().equals("0")){
															purdate=Integer.parseInt(m_r_p.getPurprocetime());
														}
														if((pldate+grdate+purdate)!=0){
															String arrFrom[]=planDate.split("/");
															Calendar from = Calendar.getInstance();
															from.set(Integer.parseInt(arrFrom[0]),Integer.parseInt(arrFrom[1])-1,Integer.parseInt(arrFrom[2]));
															Date dt=from.getTime();
															Calendar c = Calendar.getInstance();
															c.setTime(dt);
															c.add(Calendar.DATE,(pldate+grdate+purdate));
															dt = c.getTime();
															SimpleDateFormat sdf					=	new SimpleDateFormat("yyyy-MM-dd");
															sDate=sdf.format(dt);	
															prlinevo.setDeliveryDate(sdf.parse(sDate));
															mrplistvo.setDeliveryDate(sDate);
														}else{
															  prlinevo.setDeliveryDate(date);
														}
													}
													request.setAttribute("SCH","SCH");
												}
											     mrplistvo.setReqty(""+genqty);
											     util.save(prlinevo);
												 k++;
												 GenPRList.add(mrplistvo);
								        }else{		
								              ArrayList oldPRList = null;	
								              if(matid!=null && !matid.equals("")){
								            	  matdesc=util.getMaterialNameFromMaterialId(matid);
								              }
					               	          oldPRList = mrpdao.getOldPRList(matid);
					               	          Iterator oldPRIt = oldPRList.iterator();
					               	          while(oldPRIt.hasNext()){
					               	        	  	PurchaseRequistionItemTbl  pr	=	(PurchaseRequistionItemTbl)oldPRIt.next();
													mrplistvo.setPrid("OldPR/"+pr.getPurchaseRequistionTbl().getPrId());
													mrplistvo.setMaterialid(pr.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
													String mattypeid=util.getMaterialTypeFromMatID(Integer.parseInt(pr.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
													mrplistvo.setReqty(pr.getQuantity().toString());
													mrplistvo.setMainStore(pr.getMasterStoreTbl().getStoreId().toString());
													mrplistvo.setMattypeid(mattypeid);
					               	          } 
							                  if(checkSchedule){
													matTimeList=mrpdao.MaterialTimeList(matid);
													Iterator mattimeit=matTimeList.iterator();
													MRPReportVO m_r_p=null;
													while(mattimeit.hasNext()){
														m_r_p=(MRPReportVO)mattimeit.next();
														if(m_r_p.getPlandeltime()!=null && !m_r_p.getPlandeltime().equals("0")){
															pldate=Integer.parseInt(m_r_p.getPlandeltime());
														}
														if(m_r_p.getGrProcessTime()!=null && !m_r_p.getGrProcessTime().equals("0")){
															grdate=Integer.parseInt(m_r_p.getGrProcessTime());
														}
														if(m_r_p.getPurprocetime()!=null && !m_r_p.getPurprocetime().equals("0")){
															purdate=Integer.parseInt(m_r_p.getPurprocetime());
														}
														if((pldate+grdate+purdate)!=0){
															String arrFrom[]=planDate.split("/");
															Calendar from = Calendar.getInstance();
															from.set(Integer.parseInt(arrFrom[0]),Integer.parseInt(arrFrom[1])-1,Integer.parseInt(arrFrom[2]));
															Date dt=from.getTime();
															Calendar c = Calendar.getInstance();
															c.setTime(dt);
															c.add(Calendar.DATE,(pldate+grdate+purdate));
															dt = c.getTime();
															SimpleDateFormat sdf					=	new SimpleDateFormat("yyyy-MM-dd");
															sDate=sdf.format(dt);	
															prlinevo.setDeliveryDate(sdf.parse(sDate));
															mrplistvo.setDeliveryDate(sDate);
														}
														GenPRList.add(mrplistvo);
												   }
													request.setAttribute("SCH","SCH");
											 }
									 }
								}
							}
						 }
					 }else{
						if(centralBool){
							int prqty =0;
							prList=mrpdao.PRListbyMatid(matid);
							Iterator prlistit = prList.iterator();
							if(prlistit.hasNext()){
								PurchaseRequistionItemTbl  pr	= 	(PurchaseRequistionItemTbl)prlistit.next();
							    if(pr.getQuantity()!=null){
							    	if(!pr.getQuantity().equals("")){
							    	}
							    }
							}
							if(prList.size()>=0){
								storeid=mrpcentral.getStoreid();
								storeItem=mrpdao.CentralStoreListById(storeid,matid,locationid);
								Iterator centralit=storeItem.iterator();
								MRPReportVO mrpcentralvo=null;
								while(centralit.hasNext()){
									mrpcentralvo=(MRPReportVO)centralit.next();
									mrplistvo=new MRPReportVO();
									int qty=0;
									int rpoint=0;
									int maxstock=0;
									int reqqty =0;
									int genqty = 0;
									if(mrpcentralvo.getTotalstock()!=null && !mrpcentralvo.getTotalstock().equals("")){
											qty = new Integer(mrpcentralvo.getTotalstock()).intValue();
									}
									if(mrpcentralvo.getReorderpint()!=null && !mrpcentralvo.getReorderpint().equals("")){
											rpoint = new Integer(mrpcentralvo.getReorderpint()).intValue();
									}
									if(mrpcentralvo.getReplinishqty()!=null && !mrpcentralvo.getReplinishqty().equals("")){
											maxstock = new Integer(mrpcentralvo.getReplinishqty()).intValue();
									}
									if(mrpcentralvo.getLotsizeID().equals("1002")){
										if(maxstock > qty){
											reqqty = maxstock - qty;
										}else{
											reqqty = qty - maxstock;
										}
									}else{
										if(rpoint > qty){
											reqqty=rpoint - qty;
										}else{
											reqqty = qty - reqqty;
										}
									}
									if(reqqty>prqty){
										genqty = reqqty - prqty;	
										prflag = true;
									}else{
										prflag = false;
									}
									mrplistvo.setTotalstock(""+qty); 
									if(prflag){	    
										 if(checkPR){
											 prvo.setGeneratedDate(date);
											 prvo.setGeneratedTime(cal.getTime());
											 prvo.setGeneratedBy(genBy);
											 String id 						=	util.getCurrentRunningNumber(1056,year,user.getMasterServiceEntityTbl().getServiceEntityId());
											 boolean saveflag				=	false;
											 if(id!=null && !id.equalsIgnoreCase("")){
												 prvo.setPrId(id);
												 saveflag				=	util.save(prvo);
											 }
											 if(saveflag){
												 util.updateCurrentRunningNumber(1056,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
											 }
											 prlinevo.setPurchaseRequistionTbl(prvo);	
											 mrplistvo.setPrid("NewPR"+prvo.getPrId());
											 prlinevo.setLineItemNo(1);
											 prlinevo.setMasterAccountAssignmentTbl(null);
											 prlinevo.setItemStatus((byte)0);
											 MasterStoreTbl str	=	new MasterStoreTbl();
											 str.setStoreId(Integer.parseInt(mrpcentralvo.getStoreid()));
											 prlinevo.setMasterStoreTbl(str);
											 MasterLocationTbl loc = new MasterLocationTbl();
											 loc.setLocationId(Integer.parseInt(locationid));
											 prlinevo.setMasterLocationTbl(loc);
											 matdesc=util.getMaterialNameFromMaterialId(mrpcentralvo.getMaterialid());
											 MsMatServiceHeaderSpTbl header	=	new MsMatServiceHeaderSpTbl();
											 header.setMaterialServiceSpId(mrpcentralvo.getMaterialid());
											 header.setMaterialDesc(matdesc);
											 prlinevo.setMsMatServiceHeaderSpTbl(header);
											 prlinevo.setServiceMaterialDesc(matdesc);
											 MsMatServiceHeaderSpTbl mat=(MsMatServiceHeaderSpTbl)util.getObject("MasterMaterialServiceHeaderTbl", "materialServiceId", "", Integer.parseInt(mrpcentralvo.getMaterialid()), 0);
											 MasterUomTbl uom=new MasterUomTbl();
											 uom.setUomId(mat.getMasterBaseUnitTbl().getBaseUnitId());
											 prlinevo.setMasterUomTbl(uom);
											 mrplistvo.setMatdesc(matdesc);
											 mrplistvo.setMaterialid(mrpcentralvo.getMaterialid());
											 prlinevo.setStatus("MRP");
											 
											 prlinevo.setMasterBuyingGroupTbl(null);
											 String str1=util.getMaterialGroupFromMaterialID(mrpcentralvo.getMaterialid());
											 String[] grp1=str1.split("-");
											 MasterMaterialGroupSpTbl matGrp1	=	new MasterMaterialGroupSpTbl();
											 matGrp1.setMaterialGroupSpId(Long.parseLong(grp1[0]));
											 matGrp1.setMaterialGroupSpDesc(grp1[1]);
										     prlinevo.setMasterMaterialGroupSpTbl(matGrp1);
										     prlinevo.setPrice(0.0);
										     prlinevo.setTotvalue("0");
										     prlinevo.setMasterPurchaseUnitTbl(null);
										     mrplistvo.setMainStore(mrpcentralvo.getStoreid());
										     mrplistvo.setTotalstock(""+qty);
										     mrplistvo.setMattypeid(mrpcentralvo.getMattypeid());
										     if(checkSchedule){
										    	 matTimeList=mrpdao.MaterialTimeList(mrpcentralvo.getMaterialid());
										    	 Iterator mattimeit=matTimeList.iterator();
												 MRPReportVO m_r_p=null;
												 while(mattimeit.hasNext()){
													 m_r_p=(MRPReportVO)mattimeit.next();
													 if(m_r_p.getPlandeltime()!=null && !m_r_p.getPlandeltime().equals("0")){
														 pldate=Integer.parseInt(m_r_p.getPlandeltime());
													 }
													 if(m_r_p.getGrProcessTime()!=null && !m_r_p.getGrProcessTime().equals("0")){
														 grdate=Integer.parseInt(m_r_p.getGrProcessTime());
													 }
													 if(m_r_p.getPurprocetime()!=null && !m_r_p.getPurprocetime().equals("0")){
														 purdate=Integer.parseInt(m_r_p.getPurprocetime());
													 }
													 if((pldate+grdate+purdate)!=0){
														 String arrFrom[]=planDate.split("/");
														 Calendar from = Calendar.getInstance();
														 from.set(Integer.parseInt(arrFrom[0]),Integer.parseInt(arrFrom[1])-1,Integer.parseInt(arrFrom[2]));
														 Date dt=from.getTime();
														 Calendar c = Calendar.getInstance();
														 c.setTime(dt);
														 c.add(Calendar.DATE,(pldate+grdate+purdate));
														 dt = c.getTime();
														 SimpleDateFormat sdf					=	new SimpleDateFormat("yyyy-MM-dd");
														 sDate=sdf.format(dt);	
														 prlinevo.setDeliveryDate(sdf.parse(sDate));
														 mrplistvo.setDeliveryDate(sDate);
													 }else{
														 	prlinevo.setDeliveryDate(date);
													 }
													 util.save(prlinevo);
													 GenPRList.add(mrplistvo);
												 }
											}else{
												prlinevo.setDeliveryDate(date);
												 util.save(prlinevo);
											}
											mrplistvo.setReqty(""+genqty);				
											request.setAttribute("SCH","SCH");
											GenPRList.add(mrplistvo);
										}
									}else{
										ArrayList oldPRList = null;	
										if(matid!=null && !matid.equals("")){
											matdesc=util.getMaterialNameFromMaterialId(matid);
										}
										oldPRList = mrpdao.getOldPRList(matid);
										Iterator oldPRIt = oldPRList.iterator();
										while(oldPRIt.hasNext()){
											PurchaseRequistionItemTbl pr	=	(PurchaseRequistionItemTbl)oldPRIt.next();
											mrplistvo.setPrid("OldPR/"+pr.getPurchaseRequistionTbl().getPrId());
											mrplistvo.setMaterialid(pr.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().toString());
											String mattypeid=util.getMaterialTypeFromMatID(Integer.parseInt(pr.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()));
											mrplistvo.setReqty(pr.getQuantity().toString());
											mrplistvo.setMainStore(pr.getMasterStoreTbl().getStoreId().toString());
											mrplistvo.setMattypeid(mattypeid);
										} 
										if(checkSchedule){
											matTimeList=mrpdao.MaterialTimeList(matid);
											Iterator mattimeit=matTimeList.iterator();
											MRPReportVO m_r_p=null;
											while(mattimeit.hasNext()){
												m_r_p=(MRPReportVO)mattimeit.next();
												if(m_r_p.getPlandeltime()!=null && !m_r_p.getPlandeltime().equals("0")){
													pldate=Integer.parseInt(m_r_p.getPlandeltime());
												}
												if(m_r_p.getGrProcessTime()!=null && !m_r_p.getGrProcessTime().equals("0")){
													grdate=Integer.parseInt(m_r_p.getGrProcessTime());
												}
												if(m_r_p.getPurprocetime()!=null && !m_r_p.getPurprocetime().equals("0")){
													purdate=Integer.parseInt(m_r_p.getPurprocetime());
												}
												if((pldate+grdate+purdate)!=0){
													String arrFrom[]=planDate.split("/");
													Calendar from = Calendar.getInstance();
													from.set(Integer.parseInt(arrFrom[0]),Integer.parseInt(arrFrom[1])-1,Integer.parseInt(arrFrom[2]));
													Date dt=from.getTime();
													Calendar c = Calendar.getInstance();
													c.setTime(dt);
													c.add(Calendar.DATE,(pldate+grdate+purdate));
													dt = c.getTime();
													SimpleDateFormat sdf					=	new SimpleDateFormat("yyyy-MM-dd");
													sDate=sdf.format(dt);	
													prlinevo.setDeliveryDate(sdf.parse(sDate));
													mrplistvo.setDeliveryDate(sDate);
												}
												GenPRList.add(mrplistvo);
											 }
											request.setAttribute("SCH","SCH");
										}	
									}
								}
							}else{
								matdesc=util.getMaterialNameFromMaterialId(matid);
							}
						}
					 }
				}	
			}
		}
		request.setAttribute("mrplist",GenPRList);
		return mapping.findForward("success");
	}
	
	public ActionForward home(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		return mapping.findForward("home");
	}
	
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		return mapping.findForward("success");
	} 

}