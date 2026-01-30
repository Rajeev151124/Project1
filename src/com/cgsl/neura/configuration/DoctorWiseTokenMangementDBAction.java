package com.cgsl.neura.configuration;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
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
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.TokenManagementDoctorsActiveTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
@SuppressWarnings({"unchecked"})
public class DoctorWiseTokenMangementDBAction  extends DispatchAction {
	Utility    util                         =   Utility.getInstance();
	org.apache.log4j.Logger	log			    =  Logger.getLogger(DoctorWiseTokenMangementDBAction.class);	
	DoctorWiseTokenMangementDAO dao			=	new DoctorWiseTokenMangementDAO();
	
	public ActionForward saveConsultantDoctors(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
		
		HttpSession session			=	request.getSession(false);
		Session session1  	=	HibernateUtil.getSessionFactory().openSession();
		session1.beginTransaction();
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		boolean flag                =   false ; 		
		TokenManagementDoctorsActiveTbl  bean =  null;	
		Date date					=	new Date(System.currentTimeMillis());  
		int tableLength				=	0;
		EmpDetailsTbl  empprof = new EmpDetailsTbl();
		if(user.getEmpDetailsTbl()!=null){
			genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
		}
		try {	
			TokenProcessor tp					=	TokenProcessor.getInstance();
			if(tp.isTokenValid(request,true)) {
			Query qry	=	 session1.createQuery("delete from TokenManagementDoctorsActiveTbl");
			qry.executeUpdate();
			session1.getTransaction().commit();	
			String viewInfo = "";
			if(request.getParameter("viewInformation")!=null && !request.getParameter("viewInformation").equals("")){
				viewInfo = request.getParameter("viewInformation");
			}
			if(request.getParameter("tokenTblLength")!=null && !request.getParameter("tokenTblLength").equals("")){
				  tableLength = Integer.parseInt(request.getParameter("tokenTblLength"));
				  for(int i=1; i<=tableLength; i++) {
					  bean = new TokenManagementDoctorsActiveTbl();
					  bean.setViewInformation(viewInfo);
					  if(request.getParameter("drValue"+i)!=null && !request.getParameter("drValue"+i).equalsIgnoreCase("")) {
						  empprof.setEmployeeId(Long.parseLong(request.getParameter("drValue"+i)));								
					  } 
					  bean.setEmpDetailsTbl(empprof);
					  bean.setGeneratedBy(genBy);
					  bean.setGeneratedDate(date);
					  flag = util.save(bean);
				}
			}	// table length loop
		
			if(flag){
				request.setAttribute("status", "Doctors Saved Successfully");   
		    } else{
		           request.setAttribute("status", "Fail in Saving");	  
		    }
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}finally {
			if(session1.isOpen()) {
				session1.close();
			}
		}
		return mapping.findForward("success");
	}
	
public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {		
		
		Session session				=	null;
		String 	doctorValue		    =	"";
		String	doctorName			=	"";
		try{
			session  	=	HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			JsonArray finalArray=new JsonArray();
			JsonObject json = null;
			ArrayList<TokenManagementDoctorsActiveTbl> list =	(ArrayList<TokenManagementDoctorsActiveTbl>)session.createQuery(" from TokenManagementDoctorsActiveTbl e").list();
			if(list!=null && list.size()>0){
				for (TokenManagementDoctorsActiveTbl turn : list) {
					if(turn!=null && turn.getEmpDetailsTbl()!=null){
						json = new JsonObject();
						doctorValue = turn.getEmpDetailsTbl().getEmployeeId().toString();
						doctorName = util.getDoctorFullName(turn.getEmpDetailsTbl());
						if(doctorValue!=null && !doctorValue.equals("")){
							json.addProperty( "doctorValue", doctorValue);
						}else{
							json.addProperty( "doctorValue", "");
						}
						if(doctorName!=null && !doctorName.equals("")){
							json.addProperty( "doctorName", doctorName);
						}else{
							json.addProperty( "doctorName", "");
						}						
						if(turn.getViewInformation() != null && !turn.getViewInformation().equals("")) {
							json.addProperty("viewInfo", turn.getViewInformation());
						}else{
							json.addProperty("viewInfo", "");
						}
						if(turn.getEmpDetailsTbl() != null && turn.getEmpDetailsTbl().getMasterDepartmentTblByDeptId()!=null){
							json.addProperty("speciality", turn.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDepartmentDesc());
						}else{
							json.addProperty("speciality", "");
						}
						finalArray.add(json);
						
					}
				}
			}
			response.setContentType("text/html"); 
			response.getWriter().print("{\"doctorDetails\":"+finalArray.toString()+"}");
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		response.setContentType("application/json");            
	    PrintWriter out 				= 	response.getWriter();
	    out.flush();
	    if(!response.isCommitted()){
	    	return mapping.findForward("success");
	    } else {
	    	return null;
	    }
  }
		

}