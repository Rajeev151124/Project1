package com.cgsl.neura.administration;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import com.cgsl.neura.bean.ServiceWorkListVO;
@SuppressWarnings({"rawtypes"})
public class PagenationServiceWorkListAction extends Action {	
	org.apache.log4j.Logger log				=	Logger.getLogger(PagenationServiceWorkListAction.class);
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException {
		HttpSession sess=request.getSession(false);			
		HttpSession serviceSession=request.getSession(false);
		if(serviceSession.getAttribute("serviceVO")!=null) {
			ServiceWorkListVO serviceVO;
			serviceVO = (ServiceWorkListVO)serviceSession.getAttribute("serviceVO");
			serviceSession.setAttribute("serviceVO",serviceVO);
		}
		ArrayList pagenationlist=new ArrayList();
		if(request.getAttribute("serviceList")!=null) {
			pagenationlist	=	(ArrayList)request.getAttribute("serviceList");
			request.setAttribute("serviceList",pagenationlist);
			sess.removeAttribute("groupConfirm");
			request.removeAttribute("groupConfirm");
			sess.removeAttribute("dietList");
			request.removeAttribute("dietList");
			sess.removeAttribute("groupList");
		}
		if(request.getAttribute("dietList")!=null) {
			pagenationlist	=	(ArrayList)request.getAttribute("dietList");
			request.setAttribute("dietList",pagenationlist);
			sess.removeAttribute("groupConfirm");
			request.removeAttribute("groupConfirm");						
			sess.removeAttribute("groupList");
		}
		if(request.getAttribute("groupList")!=null) {
			pagenationlist	=	(ArrayList)request.getAttribute("groupList");
			request.setAttribute("groupList",pagenationlist);
			sess.removeAttribute("groupConfirm");
			request.removeAttribute("groupConfirm");
			sess.removeAttribute("pagelist12");
			sess.removeAttribute("dietList");
			request.removeAttribute("dietList");					
		}
		if(request.getAttribute("confirmList")!=null) {
			pagenationlist	=	(ArrayList)request.getAttribute("confirmList");
			request.setAttribute("confirmList",pagenationlist);			
			sess.removeAttribute("dietList");
			request.removeAttribute("dietList");
			sess.removeAttribute("groupList");
		}
		return mapping.findForward("success");
	}
}
