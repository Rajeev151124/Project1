package com.cgsl.neura.clinical;

import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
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

import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.login.LoginUserInfo;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;

	public class HealthCheckCancellationDBAction extends DispatchAction {
		private static final long serialVersionUID = 1L;
		private static final String String = null;
		HealthCheckCancellationDAO dao 	= 	 new HealthCheckCancellationDAO();
		EpisodeDAO daoo     			=   new EpisodeDAO();
		Utility util 			=	 Utility.getInstance();
		SimpleDateFormat sdf	=	 new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdf1	=	 new SimpleDateFormat("dd/MM/yyyy");
		org.apache.log4j.Logger log		=	Logger.getLogger(HealthCheckCancellationDBAction.class);
	    
	 	@SuppressWarnings("unchecked")
		public ActionForward searchPatient(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			//System.out.println("-----: searchPatient Method :-----");
			ArrayList<Object[]> list	=	new ArrayList<Object[]>();
			SimpleDateFormat sdf				=	new SimpleDateFormat(util.getDateFormat());
			DecimalFormat numberFormat = new DecimalFormat("#.00");
			String term				   = request.getParameter("term");
			//BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			//String answer = reader.readLine();

			list					   = dao.searchPatient(term.toUpperCase());
			try {
				JsonArray array 				= 	new JsonArray();
				if(list!=null && list.size()>0){
					JsonObject row   = null;
					for (Object[] patObjs : list) {
						row 		= 	new JsonObject();
						row.addProperty("patId",patObjs[0].toString());
						row.addProperty("patName",patObjs[1].toString()+patObjs[3].toString());
						row.addProperty("epiId",patObjs[4].toString());
						//row.addProperty("tot",numberFormat.format(patObjs[5]));//patObjs[5].toString());
						//row.addProperty("amount",patObjs[6].toString());
						array.add(row);
					}
					list.clear();
				}
				response.getWriter().print(array.toString());
				response.setContentType("text/html");
			    PrintWriter out 				= 	response.getWriter();
			    out.flush();
			    if(!response.isCommitted()){
			    	return mapping.findForward("success");
			    } else {
			    	return null;
			    }	
			} catch (JsonIOException e) {
				//util.printStackTraceMessage(e);
				log.error(e);
				response.setContentType("text/html");
				response.getWriter().print(e.getMessage());
				return mapping.findForward("failure");
			}
		}
	 	
	 	@SuppressWarnings("unchecked")
		public ActionForward healthcheckcancellation(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
			log.info("-----: healthcheckcancellation :-----");
			try{
				TokenProcessor tp                                        =        TokenProcessor.getInstance();
                if(tp.isTokenValid(request,true)) {
                HttpSession session                                    =        request.getSession(false);
			String episodeId ="";
			String remarks ="";
			boolean flag = false;
			int count = 0;
			if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				episodeId = request.getParameter("episodeId");
			}
			if(request.getParameter("hari")!=null && !request.getParameter("hari").equals("")){
				remarks = request.getParameter("hari");
			}
						String obj =	request.getParameter("tmp");
			String[] test = obj.split(",");
			if(test.length>0){
				for(int i=0;i<test.length;i++){
					////System.out.println("Health Check Package Bom Id--"+test[i]);
					log.info("---Health Check Package Bom Id---"+test[i]);
					flag = dao.cancelHealthCheckPackage(episodeId,test[i], remarks );
					if(flag){
						count = count+1;
					}
				}
			}
			if(test.length == count){
				request.setAttribute("status", "HealthCheck Package Cancelled Successfully");
			}else{
				request.setAttribute("status", "Failed to Cancel HealthCheck Package");
			}
			}
			}catch(Exception e){   
				util.printStackTraceMessage(e);
				log.error(e);
			}
			
			return mapping.findForward("success");
		}
	 	
	 	@SuppressWarnings("unchecked")
		public ActionForward displayHealthCheckServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
			log.info("-----: displayHealthCheckServices Method :-----"+LoginUserInfo.getUserInfo(request));
			ArrayList<EpisodeServiceRenderedTbl> episodeHealthCheckList	= 	null;
			episodeHealthCheckList	=	daoo.getEpisodeTypeHealthCheckOrderServicesDetails(request.getParameter("patientId"), request.getParameter("episodeId"));
			if(episodeHealthCheckList !=null && episodeHealthCheckList.size() > 0) {
				request.setAttribute("episodeHealthCheckList",episodeHealthCheckList);
				log.info("--------------------episodeHealthCheckList-------------------"+episodeHealthCheckList.size());
			}else{
				request.setAttribute("status","Pateint doesnot have HealthCheck Package,Please CheckOnce");
			}
			request.setAttribute("patientId", request.getParameter("patientId"));
			request.setAttribute("episodeId", request.getParameter("episodeId"));
			return mapping.findForward("success");
		}
	 	
}
