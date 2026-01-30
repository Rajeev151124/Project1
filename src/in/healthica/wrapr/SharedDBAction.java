package in.healthica.wrapr;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Session;

import com.cgsl.neura.administration.PatientRegistrationDAO;
import com.cgsl.neura.bean.KinAddressTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientDocumentUploadTbl;
import com.cgsl.neura.bean.PermanentAddressTbl;
import com.cgsl.neura.bean.TemporaryAddressTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;

public class SharedDBAction extends DispatchAction {
	Utility	util				=	Utility.getInstance();
	PatientRegistrationDAO dao=new PatientRegistrationDAO();

	public ActionForward searchSharedProfileData(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		try {
			List<ABDMSharedProfileDetailsTbl> abdmList = null;
				Session session = HibernateUtil.getSessionFactory().openSession();
				try{
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					session.beginTransaction();
					SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
					abdmList = (ArrayList<ABDMSharedProfileDetailsTbl>)session.createQuery("from ABDMSharedProfileDetailsTbl a where a.generatedDate='"+sdf.format(resultdate)+"' order by tokenNo desc").list();
					session.getTransaction().commit();
				}catch (Exception e) {
					util.printStackTraceMessage(e);
					log.error(e);
					session.getTransaction().rollback();
			    }finally{
					if(session.isOpen()){session.close();}
				}	
			JsonArray abdmArray		 		= 	new JsonArray();
			JsonObject abdmRow				=	null;
			if(abdmList!=null && abdmList.size()>0){
				for(ABDMSharedProfileDetailsTbl abdm:abdmList){
					abdmRow			=	new JsonObject();
					//share profile id
					if(abdm.getAbdmSharedId()!=null){
						abdmRow.addProperty("abdmSharedId",abdm.getAbdmSharedId());
					}else{
						abdmRow.addProperty("abdmSharedId","");
					}
					//token no
					if(abdm.getTokenNo()!=null){
						abdmRow.addProperty("tokenNo",abdm.getTokenNo());
					}else{
						abdmRow.addProperty("tokenNo","");
					}
					//name
					if(abdm.getName()!=null){
						abdmRow.addProperty("name",abdm.getName());
					}else{
						abdmRow.addProperty("name","");
					}
					//gender
					if(abdm.getGender()!=null){
						abdmRow.addProperty("gender",abdm.getGender());
					}else{
						abdmRow.addProperty("gender","");
					}
					//phone
					if(abdm.getMobile()!=null){
						abdmRow.addProperty("mobile",abdm.getMobile());
					}else{
						abdmRow.addProperty("mobile","");
					}
					//dob
					if(abdm.getDob()!=null){
						abdmRow.addProperty("dob",abdm.getDob());
					}else{
						abdmRow.addProperty("dob","");
					}
					//abha address
					if(abdm.getAbhaAddress()!=null){
						abdmRow.addProperty("abhaAddrss",abdm.getAbhaAddress());
					}else{
						abdmRow.addProperty("abhaAddrss","");
					}
					//abha no.
					if(abdm.getAbhaNumber()!=null){
						abdmRow.addProperty("abhaNum",abdm.getAbhaNumber());
					}else{
						abdmRow.addProperty("abhaNum","");
					}
					abdmArray.add(abdmRow);
				}
				abdmList.clear();
			}
			response.setContentType("text/html");
			response.getWriter().print("{\"Messages\":"+abdmArray.toString()+"}");
		    PrintWriter out 				= 	response.getWriter();
		    out.flush();
		    if(!response.isCommitted()){
		    	return mapping.findForward("success");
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

public ActionForward display(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response) throws Exception {
	try{
	PatientDetailsTbl bean		=   new PatientDetailsTbl();
	String abhaNo			= "";
	if(request.getParameter("abhaNo")!=null && !request.getParameter("abhaNo").equals("")) {
		abhaNo = request.getParameter("abhaNo");
	}
	bean = (PatientDetailsTbl)util.getObject("PatientDetailsTbl", "abhaNumber", abhaNo, 0, 0l);
	if(bean!=null) {//abha address mapped for patient
	PermanentAddressTbl perAddress				=	dao.getPatientPerAddDetails(bean);
	TemporaryAddressTbl temAddress				=	dao.getPatientTempAddDetails(bean);
	KinAddressTbl kinAddress					=	dao.getPatientKinAddDetails(bean);
	ArrayList<PatientDocumentUploadTbl> imageList=(ArrayList<PatientDocumentUploadTbl>)util.tableDetails("PatientDocumentUploadTbl", "patientDetailsTbl.patientId", bean.getPatientId());
	request.setAttribute("patbean",bean);
	request.setAttribute("patPerbean",perAddress);
	request.setAttribute("patTembean",temAddress);
	request.setAttribute("patKinbean",kinAddress);
	request.setAttribute("patImageList",imageList);
	request.setAttribute("buttonText","update");
	}else{//abha address not mapped for patient
		ABDMSharedProfileDetailsTbl abdm = new ABDMSharedProfileDetailsTbl();
		String shareProfileId = "";
		if(request.getParameter("shareProfileId")!=null && !request.getParameter("shareProfileId").equals("")) {
			shareProfileId = request.getParameter("shareProfileId");
		}
		abdm = (ABDMSharedProfileDetailsTbl)util.getObject("ABDMSharedProfileDetailsTbl", "abdmSharedId", shareProfileId, 0, 0l);
		request.setAttribute("abdmbean",abdm);
	}
	
	}catch(Exception e){
		log.error(e);
	}
	return mapping.findForward("display");
}
public PatientDetailsTbl getPatientDetails(String patientId) {
	Session session 					= 	null;
	PatientDetailsTbl bean = null;
	try {
		session  						=	HibernateUtil.getSessionFactory().openSession();			
		session.beginTransaction();
		bean=(PatientDetailsTbl)session.createQuery("from PatientDetailsTbl p where p.patientId='"+patientId+"'").uniqueResult();
		session.getTransaction().commit();
	}catch (Exception e) {	
		session.getTransaction().rollback();
		log.error(e);
	}finally{
		if(session.isOpen()){
			session.close();
		}
	}
	return bean;
}
}
