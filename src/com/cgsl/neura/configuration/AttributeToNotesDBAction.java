package com.cgsl.neura.configuration;

import java.io.IOException;
import java.text.SimpleDateFormat;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.AssignAttributeToNotesTbl;
import com.cgsl.neura.bean.MasterAttributeTbl;
import com.cgsl.neura.bean.MasterTemplateTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;
public class AttributeToNotesDBAction extends DispatchAction {
	
	Utility util=Utility.getInstance();
	AttributeToNotesDAO dao 	=   new AttributeToNotesDAO();
	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
	public ActionForward save(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			   	AssignAttributeToNotesTbl bean 	= 	(AssignAttributeToNotesTbl)form;
			   	MasterTemplateTbl temp			= 	new MasterTemplateTbl();
			   	MasterAttributeTbl attr			= 	new MasterAttributeTbl();
			   	String desc						=	"";								
			   	if(request.getParameter("attrId")!=null && !request.getParameter("attrId").equals("")){
			   		attr.setAttrId(Integer.parseInt(request.getParameter("attrId")));
			   	}
			   	bean.setMasterAttributeTbl(attr);
			   	boolean flag 								= 	dao.checkAssignRecordAvailability(bean);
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
			    if(!flag){
					String values[] 						=	request.getParameterValues("clinicalNotes");
					if(values.length>0){
				    	for(int i=0;i<values.length;i++){
				    		temp.setTemplateId(Integer.parseInt(values[i]));
				    		bean.setMasterTemplateTbl(temp);
				    		bean.setGeneratedBy(genBy);
							util.save(bean);
						}
				    	desc 								= 	util.getAttributeDescFromAttributeId(attr.getAttrId());
						request.setAttribute("Success","Successfully assigned attributes to clinicalnotes :"+desc);
						request.setAttribute("AttributeAssignBean",null);	 
					}
			   	}else{
					request.setAttribute("Success","attributes already assigned for clinicalnotes :"+desc);
					request.setAttribute("AttributeAssignBean",null);	 
			   	}
		   }catch(Exception e){
			   request.setAttribute("Success","FCR");
		    }
	    return mapping.findForward("success");
	}
	
	public ActionForward search(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{
			AssignAttributeToNotesTbl bean 					= 	(AssignAttributeToNotesTbl)form;
			MasterAttributeTbl attr							= 	new MasterAttributeTbl();
			if(request.getParameter("attrId")!=null && !request.getParameter("attrId").equals("")){
				attr.setAttrId(Integer.parseInt(request.getParameter("attrId")));
		   	}
			bean.setMasterAttributeTbl(attr);
			String listOfAttributes 					= 	dao.search(bean);
			String desc = util.getTestDescFromTestId(bean.getMasterAttributeTbl().getAttrId());
			if(!listOfAttributes.equals("")){
				request.setAttribute("ListOfAttributes",listOfAttributes);
				request.setAttribute("update","update");
			}else{
				request.setAttribute("Success","There are no clinical Notes for this Attributes :"+desc);
			}
			request.setAttribute("AttributeAssignBean",bean);
		}catch(Exception e){}
		return mapping.findForward("success");
	}
	
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			request.setAttribute("AttributeAssignBean",null);
		}catch(Exception e){}
		return mapping.findForward("success");
	}
	
	public ActionForward update(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		String desc					="";
		try{
			AssignAttributeToNotesTbl bean 	= 	(AssignAttributeToNotesTbl)form;
		   	MasterTemplateTbl temp			= 	new MasterTemplateTbl();
		   	MasterAttributeTbl attr			= 	new MasterAttributeTbl();
		   	if(request.getParameter("attrId")!=null && !request.getParameter("attrId").equals("")){
				attr.setAttrId(Integer.parseInt(request.getParameter("attrId")));
		   	}
			bean.setMasterAttributeTbl(attr);
			desc										=	util.getAttributeDescFromAttributeId(bean.getMasterAttributeTbl().getAttrId());
			dao.delete(bean);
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
			String values[] 							=	request.getParameterValues("clinicalNotes");
			if(values.length>0){
				for(int i=0;i<values.length;i++){
					temp.setTemplateId(Integer.parseInt(values[i]));
		    		bean.setMasterTemplateTbl(temp);
		    		bean.setGeneratedBy(genBy);
					util.save(bean);
				}
				request.setAttribute("Success","Successfully update the Clinical Notes for Attributes: "+desc);
			}
			request.setAttribute("AttributeAssignBean",null);
		}catch(Exception e){
			request.setAttribute("Success","Fail to update the Clinical Notes for Attributes: "+desc);
		}
		return mapping.findForward("success");
	} 
}
