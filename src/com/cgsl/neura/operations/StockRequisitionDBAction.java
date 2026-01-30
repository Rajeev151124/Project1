package com.cgsl.neura.operations;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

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

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
/*import com.cgsl.neura.bean.MasterMaterialServiceHeaderTbl;
import com.cgsl.neura.bean.MasterServiceMaterialGroupTbl;*/
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.StockReservationHeaderTbl;
import com.cgsl.neura.bean.StockReservationItemTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes"})
public class StockRequisitionDBAction extends DispatchAction {
		Utility util	=	Utility.getInstance();
		StockRequisitionDAO stockdao = new StockRequisitionDAO();
		org.apache.log4j.Logger log	=	Logger.getLogger(StockRequisitionDBAction.class);
	public ActionForward searchReservation(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException,ServletException {
		try{
			ArrayList listStock=null;							
			StockReservationHeaderTbl 	   stock	=	new StockReservationHeaderTbl();
			PatientDetailsTbl 			   pat		=	new PatientDetailsTbl();
			EpisodeDetailsTbl 			   episode	=	new EpisodeDetailsTbl();
			MasterMaterialGroupSpTbl  group			=	new	MasterMaterialGroupSpTbl();
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				pat.setPatientId(request.getParameter("patientId"));
				stock.setPatientDetailsTbl(pat);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episode.setEpisodeId(request.getParameter("episodeId"));
				stock.setEpisodeDetailsTbl(episode);
			}
			if(request.getParameter("materialGroupId")!=null && !request.getParameter("materialGroupId").equals("")){
				group.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroupId")));
				stock.setMasterMaterialGroupSpTbl(group);
			}
			listStock=stockdao.searchStocks(stock);
			request.setAttribute("stock",stock);
			request.setAttribute("listStock",listStock);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}

	public ActionForward addReservation(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException,ServletException {
		try{
			ArrayList listStock=null;							
			StockReservationHeaderTbl 	   stock	=	new StockReservationHeaderTbl();
			PatientDetailsTbl 			   pat		=	new PatientDetailsTbl();
			EpisodeDetailsTbl 			   episode	=	new EpisodeDetailsTbl();
			/*MasterServiceMaterialGroupTbl  group	=	new	MasterServiceMaterialGroupTbl();*/
			MasterMaterialGroupSpTbl  group			=	new	MasterMaterialGroupSpTbl();
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				pat.setPatientId(request.getParameter("patientId"));
				stock.setPatientDetailsTbl(pat);
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episode.setEpisodeId(request.getParameter("episodeId"));
				stock.setEpisodeDetailsTbl(episode);
			}
			if(request.getParameter("materialGroupId")!=null && !request.getParameter("materialGroupId").equals("")){
				group.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroupId")));
				stock.setMasterMaterialGroupSpTbl(group);
			}
			listStock=stockdao.searchStocks(stock);
			StockReservationItemTbl item = new StockReservationItemTbl();
			ArrayList relist=new ArrayList();
			String sid[]=request.getParameterValues("checkStock");						
			for(int i=0;i<sid.length;i++) {	
				String a=sid[i];
				String temp[]=a.split(",");
				String serid=temp[0];
				String desc=temp[1];
				String ordquantity=temp[2];
				String availquantity=temp[3];	
				MsMatServiceHeaderSpTbl mat	=	new MsMatServiceHeaderSpTbl();
				mat.setMaterialServiceSpId((serid));
				mat.setMaterialDesc((desc));
				item.setMsMatServiceHeaderSpTbl(mat);
				item.setOrderedQuantity(Integer.parseInt(ordquantity));
				item.setAvailableQuantity(Integer.parseInt(availquantity));
				relist.add(item);
			}
			request.setAttribute("list",relist);
			request.setAttribute("stock",stock);
			request.setAttribute("listStock",listStock);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}

	public ActionForward saveReservation(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException,ServletException {
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
				StockReservationHeaderTbl 	   stock	=	new StockReservationHeaderTbl();
				PatientDetailsTbl 			   pat		=	new PatientDetailsTbl();
				EpisodeDetailsTbl 			   episode	=	new EpisodeDetailsTbl();
				MasterMaterialGroupSpTbl  group			=	new	MasterMaterialGroupSpTbl();
				if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					pat.setPatientId(request.getParameter("patientId"));
					stock.setPatientDetailsTbl(pat);
				}
				if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
					episode.setEpisodeId(request.getParameter("episodeId"));
					stock.setEpisodeDetailsTbl(episode);
				}
				if(request.getParameter("materialGroupId")!=null && !request.getParameter("materialGroupId").equals("")){
					group.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroupId")));
					stock.setMasterMaterialGroupSpTbl(group);
				}
				HttpSession ses=request.getSession(false);
				int year = Calendar.getInstance().get(Calendar.YEAR);
				UserProfilesTbl user=(UserProfilesTbl)ses.getAttribute("LoginDetails");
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
				Calendar cal = Calendar.getInstance();
				cal.getTime();
				stock.setGeneratedDate(date);
				stock.setGeneratedTime(cal.getTime());
				stock.setGeneratedBy(genBy);
				String id = util.getCurrentRunningNumber(1063,year,user.getMasterServiceEntityTbl().getServiceEntityId());
				if(id!=null && id!="") {
					stock.setReservationId(id);
					boolean saveflag = util.save(stock);		
					if(saveflag){
						util.updateCurrentRunningNumber(1063,year,user.getMasterServiceEntityTbl().getServiceEntityId(),id);
						request.setAttribute("status","Stock Requisition  succesfully saved with  Id:"+id);
						int size=Integer.parseInt(request.getParameter("tablelength"));
						for(int n=1;n<size;n++)	{
							StockReservationItemTbl item 		= 	new StockReservationItemTbl();
							MsMatServiceHeaderSpTbl mat				=	new MsMatServiceHeaderSpTbl();
							mat.setMaterialServiceSpId(request.getParameter("serviceID"+n));
							item.setMsMatServiceHeaderSpTbl(mat);
							item.setStockReservationHeaderTbl(stock);
							item.setLineItemNo(n);
							item.setOrderedQuantity(Integer.parseInt(request.getParameter("orderQuantity"+n)));
							item.setAvailableQuantity(Integer.parseInt(request.getParameter("availableQuantity"+n)));
							if(request.getParameter("requestQuantity"+n)!=null && !request.getParameter("requestQuantity"+n).equals("")){
								item.setRequestedQuantity(Integer.parseInt(request.getParameter("requestQuantity"+n)));
							}else {
								item.setRequestedQuantity(0);
							}
							util.save(item);
						}	
					}else {
						request.setAttribute("status"," Failed To Create Stock Requisition");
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
	
	public ActionForward reset(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		return mapping.findForward("success");
	}

}//End class.
