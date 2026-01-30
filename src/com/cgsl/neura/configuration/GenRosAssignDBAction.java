package com.cgsl.neura.configuration;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.GeneralExamDeptAssgnTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterGeneralExaminationTbl;
import com.cgsl.neura.bean.MasterReviewSystemsTbl;
import com.cgsl.neura.bean.RosDeptAssgnTbl;
import com.cgsl.neura.utility.Utility;

/**
 * @author Govindaraju V
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class GenRosAssignDBAction extends DispatchAction{
	Utility 		util		 =		Utility.getInstance();
	GenRosAssignDAO	dao			 =		new GenRosAssignDAO(); 
	org.apache.log4j.Logger log  =	    Logger.getLogger(GenRosAssignDBAction.class);
	/* General Examination Dept Assignment */
	/**
	 * To save test parameter and test 
     * @param code object .
     * @return string.
     */
	public ActionForward saveGenExamAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
		   	GeneralExamDeptAssgnTbl bean 					= 	(GeneralExamDeptAssgnTbl)form;
		   	MasterDepartmentTbl test							= 	new MasterDepartmentTbl();
		   	MasterGeneralExaminationTbl testparam			= 	new MasterGeneralExaminationTbl();
		   	String desc									=	"";
		   	if(request.getParameter("deptID")!=null && !request.getParameter("deptID").equals("")){
		   		test.setDeptId(Integer.parseInt(request.getParameter("deptID")));
		   		bean.setMasterDepartmentTbl(test);
		   	}
		   	boolean flag 								= 	dao.checkAssignRecordAvailability(bean);
		   	if(!flag){
				String values[] 						=	request.getParameterValues("genItems");
				if(values.length>0){
			    	for(int i=0;i<values.length;i++){
			    		testparam.setGeneralExaminationId(Integer.parseInt(values[i]));
			    		bean.setMasterGeneralExaminationTbl(testparam);
			    		//bean.set)(user.getUserName());
						util.save(bean);
					}
			    	desc 								= 	util.getDescFromId("deptId", "departmentDesc", "MasterDepartmentTbl",test.getDeptId());
					request.setAttribute("Success","Successfully Assigned General Examinations To Department :"+desc);
					request.setAttribute("TestParamAssignBean",null);	 
				}
		   	}else{
				request.setAttribute("Success","General Examinations Already Existed For Department :"+desc);
				request.setAttribute("TestParamAssignBean",null);	 
		   	}
		   }catch(Exception e){
			   log.error(e);
			   request.setAttribute("Success","FCR");
		   }
	    return mapping.findForward("success");
	}
	/**
	 * To reset 
     * @param code object .
     * @return 
     */
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
			request.setAttribute("TestParamAssignBean",null);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * To get test parameter list by test 
     * @param code object .
     * @return .
     */
	public ActionForward searchGenExamAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{
			GeneralExamDeptAssgnTbl bean 		= 	(GeneralExamDeptAssgnTbl)form;
			MasterDepartmentTbl test			= 	new MasterDepartmentTbl();
			if(request.getParameter("deptID")!=null && !request.getParameter("deptID").equals("")){
		   		test.setDeptId(Integer.parseInt(request.getParameter("deptID")));
		   		bean.setMasterDepartmentTbl(test);
		   	}
			String listOfParameters 	= 	dao.searchGen(bean);
			String desc					= 	util.getDescFromId("deptId", "departmentDesc", "MasterDepartmentTbl",test.getDeptId());
			if(!listOfParameters.equals("")){
				request.setAttribute("ListOfParameters",listOfParameters);
				request.setAttribute("update","update");
			}else{
				request.setAttribute("Success","There Are No General Examinations  For This Department :"+desc);
			}
			request.setAttribute("TestParamAssignBean",bean);
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * To update test parameter and test 
     * @param code object .
     * @return string.
     */
	public ActionForward updateGenExamAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		String desc					="";
		try{
			GeneralExamDeptAssgnTbl bean 			= 	(GeneralExamDeptAssgnTbl)form;
			MasterDepartmentTbl test				= 	new MasterDepartmentTbl();
			MasterGeneralExaminationTbl testparam	=	new MasterGeneralExaminationTbl();
			if(request.getParameter("deptID")!=null && !request.getParameter("deptID").equals("")){
				test.setDeptId(Integer.parseInt(request.getParameter("deptID")));
				bean.setMasterDepartmentTbl(test);
			}
			desc 					= 	util.getDescFromId("deptId", "departmentDesc", "MasterDepartmentTbl",test.getDeptId());
			dao.delete(bean);
			String values[] 		=	request.getParameterValues("genItems");
			if(values.length>0){
				for(int i=0;i<values.length;i++){
					testparam.setGeneralExaminationId(Integer.parseInt(values[i]));
		    		bean.setMasterGeneralExaminationTbl(testparam);
					util.save(bean);
				}
				request.setAttribute("Success","Successfully Updated General Examinations To Department :"+desc);
			}
			request.setAttribute("TestParamAssignBean",null);
		}catch(Exception e){
			log.error(e);
			request.setAttribute("Success","Fail To Update The General Examinations  for Department: "+desc);
		}
		return mapping.findForward("success");
	} 
	
	public ActionForward saveRosAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{ 
		   	RosDeptAssgnTbl bean 					= 	(RosDeptAssgnTbl)form;
		   	MasterDepartmentTbl test				= 	new MasterDepartmentTbl();
		   	MasterReviewSystemsTbl testparam		= 	new MasterReviewSystemsTbl();
		   	String desc								=	"";
		   	if(request.getParameter("deptID")!=null && !request.getParameter("deptID").equals("")){
		   		test.setDeptId(Integer.parseInt(request.getParameter("deptID")));
		   		bean.setMasterDepartmentTbl(test);
		   	}
		   	boolean flag 								= 	dao.checkAssignRecordAvailabilityRos(bean);
		   	if(!flag){
				String values[] 						=	request.getParameterValues("genItems");
				if(values.length>0){
			    	for(int i=0;i<values.length;i++){
			    		testparam.setReviewSystemsId(Integer.parseInt(values[i]));
			    		bean.setMasterReviewSystemsTbl(testparam);
						util.save(bean);
					}
			    	desc 								= 	util.getDescFromId("deptId", "departmentDesc", "MasterDepartmentTbl",test.getDeptId());
					request.setAttribute("Success","Successfully Assigned Review System To Department :"+desc);
					request.setAttribute("TestParamAssignBean",null);	 
				}
		   	}else{
				request.setAttribute("Success","Review Systems Already Existed For Department :"+desc);
				request.setAttribute("TestParamAssignBean",null);	 
		   	}
		   }catch(Exception e){
			   request.setAttribute("Success","FCR");
			   log.error(e);   
		   }
	    return mapping.findForward("success");
	}
	/**
	 * To reset 
     * @param code object .
     * @return 
     */
	public ActionForward resetRos(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
	/*	try{ 
			request.setAttribute("TestParamAssignBean",null);
		}catch(Exception e){
			log.error(e);
		}*/
		return mapping.findForward("success");
	}
	/**
	 * To get test parameter list by test 
     * @param code object .
     * @return .
     */
	public ActionForward searchRosAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try{
			RosDeptAssgnTbl bean 			= 	(RosDeptAssgnTbl)form;
			MasterDepartmentTbl test		= 	new MasterDepartmentTbl();
			if(request.getParameter("deptID")!=null && !request.getParameter("deptID").equals("")){
		   		test.setDeptId(Integer.parseInt(request.getParameter("deptID")));
		   		bean.setMasterDepartmentTbl(test);
		   	}
			String listOfParameters 	= 	dao.searchRos(bean);
			String desc					= 	util.getDescFromId("deptId", "departmentDesc", "MasterDepartmentTbl",test.getDeptId());
			if(!listOfParameters.equals("")){
				request.setAttribute("ListOfParameters",listOfParameters);
				request.setAttribute("update","update");
			}else{
				request.setAttribute("Success","There Are No Review Systems For This Department :"+desc);
			}
			request.setAttribute("TestParamAssignBean",bean);
			request.setAttribute("search","Y");
		}catch(Exception e){
			log.error(e);
		}
		return mapping.findForward("success");
	}
	/**
	 * To update test parameter and test 
     * @param code object .
     * @return string.
     */
	public ActionForward updateRosAssign(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		String desc					="";
		try{
			RosDeptAssgnTbl bean 				= 	(RosDeptAssgnTbl)form;
			MasterDepartmentTbl test			= 	new MasterDepartmentTbl();
			MasterReviewSystemsTbl testparam	=	new MasterReviewSystemsTbl();
			if(request.getParameter("deptID")!=null && !request.getParameter("deptID").equals("")){
				test.setDeptId(Integer.parseInt(request.getParameter("deptID")));
				bean.setMasterDepartmentTbl(test);
			}
			desc 					= 	util.getDescFromId("deptId", "departmentDesc", "MasterDepartmentTbl",test.getDeptId());
			dao.deleteRos(bean);
			String values[] 		=	request.getParameterValues("genItems");
			if(values.length>0){
				for(int i=0;i<values.length;i++){
					testparam.setReviewSystemsId(Integer.parseInt(values[i]));
		    		bean.setMasterReviewSystemsTbl(testparam);
					util.save(bean);
				}
				request.setAttribute("Success","Successfully Updated Review Systems To Department :"+desc);
			}
			request.setAttribute("TestParamAssignBean",null);
		}catch(Exception e){
			log.error(e);
			request.setAttribute("Success","Fail To Update The Review Systems  for Department: "+desc);
		}
		return mapping.findForward("success");
	} 
}