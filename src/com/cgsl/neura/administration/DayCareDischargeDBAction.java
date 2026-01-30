package com.cgsl.neura.administration;

import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.EpisodePayerPlanTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.finance.PaymentDAO;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"rawtypes","unlikely-arg-type"})
public class DayCareDischargeDBAction extends DispatchAction {
	org.apache.log4j.Logger log	=	Logger.getLogger(DayCareDischargeDBAction.class);
	FinancialDischargeDAO dao 	= new FinancialDischargeDAO();
	PaymentDAO			payDao	=	new PaymentDAO();
	Utility util = Utility.getInstance();
	public ActionForward fetchServices(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		Session session  	=	HibernateUtil.getSessionFactory().openSession();
		HttpSession session1=request.getSession(false);
		try{
			UserProfilesTbl user				=	(UserProfilesTbl)(session1).getAttribute("LoginDetails");
			long userid = 0;
			if(user!=null && !user.equals("")){
				if(user.getUserId()!=null && !user.getUserId().equals("")){
					 userid = user.getEmpDetailsTbl().getEmployeeId();
				}
			}
			String patientId	=	"";
			String medPatientId =	"";
			String episodeId	=	"";
			if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("") && request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
				patientId = dao.getFinancialDischargedPatientId(request.getParameter("patientID"),request.getParameter("episodeID"));
			}if(request.getParameter("episodeID")!=null && !request.getParameter("episodeID").equals("")){
				episodeId		=	request.getParameter("episodeID");
			}
			
			if(patientId!=null && !patientId.equals("")){
				request.setAttribute("status","Financial Discharge Already Done");
			}else{
				if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){
			
					medPatientId = util.getMedicalDischargedPatientId(request.getParameter("patientID"),request.getParameter("episodeID"));
				}
				if(medPatientId!=null && !medPatientId.equals("")){
					 EpisodePayerPlanTbl payer = util.getActivePayerPlanForPatient(request.getParameter("patientID"), episodeId);
					 StringBuffer qry =new StringBuffer();
					 if(payer.getMsCustomerSpTbl().getCustomerSpCode()!=null && payer.getMsCustomerSpTbl().getCustomerSpCode().equals("0110000006")){
						  qry = new StringBuffer("select x.total_bill,(x.total_amount+x.discount) from ( select SUM(esrt.confirmed_qty*esrt.service_price)as total_bill,  (select SUM(pdt.total_amount) from payment_details_tbl pdt where esrt.episode_id = pdt.episode_id) as total_amount, (select nvl(sum(dht.total_discount_amount),0) from discount_header_tbl dht where esrt.episode_id = dht.episode_id) as discount  from episode_service_rendered_tbl esrt,episode_payer_plan_tbl eppt where  esrt.delete_flag =1 and esrt.episode_id = '"+episodeId+"'  and eppt.episode_id = esrt.episode_id   and eppt.active_payer =1  and eppt.customer_sp_code = '0110000006'  group by total_amount,discount  )x ");
					 }else{
							  qry = new StringBuffer("select x.patient_contri,(x.total_amount+x.discount) from (select SUM(ppat.patient_contribution)as patient_contri,(select SUM(pdt.total_amount) from payment_details_tbl pdt where esrt.episode_id = pdt.episode_id) as total_amount, (select nvl(sum(dht.total_discount_amount),0) from discount_header_tbl dht where esrt.episode_id = dht.episode_id) as discount from episode_service_rendered_tbl esrt,episode_payer_plan_tbl eppt,patient_pay_apportionment_tbl ppat  where esrt.delete_flag =1 and esrt.episode_id = '"+episodeId+"' and eppt.episode_id = esrt.episode_id  and eppt.active_payer =1 and eppt.customer_sp_code != '0110000006' and ppat.episode_id = esrt.episode_id and ppat.service_rendered_id = esrt.service_rendered_id group by total_amount,discount )x ");
					                              
					 }
					List al =  (List) session.createSQLQuery(qry.toString()).list();
				     if(al!=null && al.size()>0){
				    	 Double a1 =0.00;
				    	 Double a2 = 0.00;
				    	 Iterator it = al.iterator();
				    	 while(it.hasNext()){
				    		 Object [] bean = (Object[]) it.next();
				    		 if(bean[0]!=null && !bean[0].equals("")){
				    			  a1 = (Double) bean[0];
				    		 }
				    		 if(bean[1]!=null && !bean[1].equals("")){
				    			  a2 = (Double) bean[1];
				    		 }
				    	 }
				    	 if(a1!=null && !a1.equals("") && a2!=null && !a2.equals("")){
				    		 if(a1.equals(a2)){
				    			 try{
				    				 session.beginTransaction();
				    				 Query query = session.createSQLQuery("call proc_daycare_process('"+userid+"','"+episodeId+"')");
				    				 query.executeUpdate();
		                              session.getTransaction().commit();
		                               request.setAttribute("status","Day Care Discharge Done");
				    			 }catch(Exception e){
		                    			util.printStackTraceMessage(e);
		                    			log.error(e);
		                    			session.getTransaction().rollback();
		                            }
		                    finally{
		                    	if(session.isOpen()){
		            				session.close();
		            			}
		                    	
		                    }
				    		 }else{
				    			 request.setAttribute("status","Patient need to pay due amount");  
				    		 }
				    	 }
                        
				     }else{
				    		request.setAttribute("status","Failed");
				     }
					
				}else{
					request.setAttribute("status","Medical Discharge Not Performed");
				}
			}
		
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
		}
		return mapping.findForward("success");
	}

}