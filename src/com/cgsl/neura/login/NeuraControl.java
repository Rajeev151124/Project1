package com.cgsl.neura.login;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.tiles.TilesRequestProcessor;
import org.hibernate.SessionFactory;

public class NeuraControl extends TilesRequestProcessor  {
	/* @author 
	 *  Ramesh 
	 */
	org.apache.log4j.Logger log	=	org.apache.log4j.Logger.getLogger(NeuraControl.class);
	 private static final SessionFactory sf;
	 static{
		 sf = HibernateUtil.getSessionFactory(); 
	 }
	 protected boolean processPreprocess (HttpServletRequest request,HttpServletResponse response){
		 HttpSession session		=	request.getSession(false);
         String serPath				=	request.getServletPath();
         request.getRequestURI();request.getRequestURL();
         String uname				=   (String) session.getAttribute("LoginUser");
         if(serPath.endsWith("wrapr/v3/sms/send.do") || serPath.endsWith("wrapr/v3/record/on-link.do") || serPath.endsWith("wrapr/v3/record/fetch.do") || serPath.endsWith("wrapr/v3/record/discover.do") || serPath.endsWith("wrapr/v3/profile/share.do") || serPath.endsWith("/wrapr/v3/ping.do") || serPath.endsWith("/loginAction.do") || serPath.endsWith("/forgetPassAction.do") || serPath.endsWith("/forgetPass.do") && uname==null ){
        	 return true;
         }
         if(session!=null && uname!=null){
        	/* try {
                 sf.getCurrentSession().beginTransaction();  
                 sf.getCurrentSession().getTransaction().commit();  
             } catch (StaleObjectStateException staleEx) { 
                 log.error("This interceptor does not implement optimistic concurrency control!");  
             } catch (Exception ex) {  
                 try { 
                     if (sf.getCurrentSession().getTransaction().isActive()) {  
                         log.debug("Trying to rollback database transaction after exception");  
                         sf.getCurrentSession().getTransaction().rollback();  
                     }  
                 } catch (Exception rbEx) {  
                     log.error("Could not rollback transaction after exception!", rbEx);  
                 }  
             } */
        	 return true;
         }
         try{
        	 request.getRequestDispatcher("/login/loginPage.jsp").forward(request,response);
        	 log.info("************SESSION TIMEDOUT********************");
        	 return false;
         }catch (Exception e) {
			e.printStackTrace();
		}
        return false; 
	}
}