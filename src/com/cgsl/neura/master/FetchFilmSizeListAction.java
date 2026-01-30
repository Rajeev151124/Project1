package com.cgsl.neura.master;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

@SuppressWarnings({"rawtypes","unchecked"})
public class FetchFilmSizeListAction extends Action {
	org.apache.log4j.Logger log	=	Logger.getLogger(FetchFilmSizeListAction.class);
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		ArrayList fsizeList 	= 	new ArrayList();
		ArrayList filmsList 	= 	new ArrayList();
		ArrayList filmsType 	= 	new ArrayList();
		ArrayList updfslist 	= 	new ArrayList();
		ArrayList updftlist 	= 	new ArrayList();
		ArrayList upnfslist 	= 	new ArrayList();
		String len 				= 	request.getParameter("len");
		int size 				= 	Integer.parseInt(len);
		String fsizeID 			= 	"";
		String matID 			= 	request.getParameter("matid");
		if(matID.equals("0")) {
			for(int i=0;i<=size;i++) {
				if(request.getParameter("fsize"+i) != null) {
					fsizeID 	= 	request.getParameter("fsize"+i);
					fsizeList.add(fsizeID);
					filmsList.add(request.getParameter("filmNo"+i));
					filmsType.add(request.getParameter("fmtype"+i));
				}
			}
		} else {
			for(int i=0;i<=size;i++) {
				if(request.getParameter("fsize"+i) != null) {
					fsizeID 	= 	request.getParameter("fsize"+i);
					fsizeList.add(fsizeID);
					filmsList.add(request.getParameter("filmNo"+i));
					filmsType.add(request.getParameter("fmtype"+i));
				} else {
					updftlist.add(request.getParameter("fmtype"+i));
					upnfslist.add(request.getParameter("filmNo"+i));
				}
				if(request.getParameter("filmSizeID"+i) != null) {
					updfslist.add(request.getParameter("filmSizeID"+i));
				}
			}
		}
		HttpSession session 	= 	request.getSession(true);
		session.setAttribute("filmsizelist",fsizeList);
		session.setAttribute("filmsList",filmsList);
		session.setAttribute("filmstypes",filmsType);
		session.setAttribute("upfs",updfslist);
		session.setAttribute("upns",upnfslist);
		session.setAttribute("upft",updftlist);
    	
    	
    	return mapping.findForward("success");
    }
}