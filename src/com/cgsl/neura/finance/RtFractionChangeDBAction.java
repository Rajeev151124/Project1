package com.cgsl.neura.finance;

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

import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.RtFractionIssueDetalisTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;


public class RtFractionChangeDBAction extends DispatchAction {
	org.apache.log4j.Logger		log	=	Logger.getLogger(RtFractionChangeDBAction.class);
	RtFractionChangeDAO		dao	=	new RtFractionChangeDAO();
	Utility util=Utility.getInstance();
	@SuppressWarnings("unchecked")
	public  ActionForward search(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		ArrayList<RtFractionIssueDetalisTbl>	list	=	null;
		
		try{
			String patientId	=	request.getParameter("patientId");
			String episodeId	=	request.getParameter("episodeId");
			
			list				=	dao.getServiceList(patientId,episodeId);
			
			if(list != null && list.size()>0){
				request.setAttribute("list", list);
				
			}else{
				request.setAttribute("status", "There is No Record With This Search Criteria");
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
	public  ActionForward updatePrice(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		try{
			Integer	noServices	=	0;
			
			HttpSession session =	request.getSession(false);
			UserProfilesTbl user=(UserProfilesTbl)session.getAttribute("LoginDetails");
			PatientDetailsTbl pat			=	null;
			EpisodeDetailsTbl epd			=	null;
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
			if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
				pat				=	new PatientDetailsTbl();
				pat.setPatientId(request.getParameter("patientId"));
			}
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				epd             = 	new EpisodeDetailsTbl();
				epd.setEpisodeId(request.getParameter("episodeId"));
			}
			if(request.getParameter("noofServices")!=null && !request.getParameter("noofServices").equals("")){
				noServices	=	Integer.parseInt(request.getParameter("noofServices"));
			}
			boolean	flag	=	false;
			SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy");
			for(int i=1;i<=noServices;i++){
				if(request.getParameter("serviceRenderId"+i)!=null && !request.getParameter("serviceRenderId"+i).equals("")){
					String serviceid = request.getParameter("serviceRenderId"+i).toString();
					Integer id = Integer.parseInt(serviceid.trim());
					
					RtFractionIssueDetalisTbl bean		=	(RtFractionIssueDetalisTbl)util.getObject("RtFractionIssueDetalisTbl", "rtFractionId", "", id, 0);
					
					if(request.getParameter("serviceRenderId"+i)!=null && !request.getParameter("serviceRenderId"+i).equals("")){
						String serviceid1 = request.getParameter("serviceRenderId"+i).toString();
						Integer serId = Integer.parseInt(serviceid1.trim());
						bean.setRtFractionId(serId);
					}
					if(request.getParameter("deleteService"+i)!=null && !request.getParameter("deleteService"+i).equals("")){
						bean.setDeleteFlag((byte)0);
						Integer esserId = bean.getEpisodeServiceRenderedTbl().getServiceRenderedId();
						EpisodeServiceRenderedTbl esbean		=	(EpisodeServiceRenderedTbl)util.getObject("EpisodeServiceRenderedTbl", "serviceRenderedId", "", esserId, 0);
						if(esbean.getConfirmedQty()>0){
							Integer qty = esbean.getConfirmedQty()-1;
							esbean.setConfirmedQty(qty);
							util.update(esbean);
						}
					}
					if(request.getParameter("chequeDate"+i)!=null && !request.getParameter("chequeDate"+i).equals("")){
						String inputText = request.getParameter("chequeDate"+i).toString();
						Date date = sdf2.parse(inputText);
						bean.setGeneratedDate(date);
					}
					flag=util.update(bean);
					
				}
			}
			if(flag){
				request.setAttribute("status", "Services Updated Successfully");
			}else{
				request.setAttribute("status", "Failed to Modify Services");
			}
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	
}