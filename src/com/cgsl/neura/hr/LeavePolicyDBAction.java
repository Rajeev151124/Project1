package com.cgsl.neura.hr;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.hrBean.MasterHrEmpTypeTbl;
import com.cgsl.neura.hrBean.MasterLeavePolicyTbl;
import com.cgsl.neura.hrBean.MasterPositionTbl;
import com.cgsl.neura.hrutility.HrUtility;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonIOException;

public class LeavePolicyDBAction extends DispatchAction {
	HrUtility hrutil 						= 	HrUtility.getInstance();
	Utility    util                         =   Utility.getInstance();
	org.apache.log4j.Logger log				=	Logger.getLogger(LeavePolicyDBAction.class);
	LeavePolicyDAO  dao                      = 	new LeavePolicyDAO();
	
	public ActionForward saveLeavePolicy(ActionMapping mapping,ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception  {
		
		
		HttpSession session = request.getSession(false);
		UserProfilesTbl user = (UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy         = user.getUserName();
		boolean check               =   true ;
		MasterLeavePolicyTbl  mstrLeavePolicy =  new MasterLeavePolicyTbl();
	    try {	    
	    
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
		
		if(request.getParameter("emptype")!=null && !request.getParameter("emptype").equalsIgnoreCase("") && request.getParameter("position")!=null && !request.getParameter("position").equalsIgnoreCase("") ){
			
			
			check	=	dao.checkRecordAvailabilityWithBoth(request.getParameter("emptype"),request.getParameter("position"));
			
		}else {		
			
			
			check = dao.checkRecordAvailabilityWithSingle(request.getParameter("emptype"));
			
		}
		if(check) {
			
		if(request.getParameter("emptype")!=null && !request.getParameter("emptype").equalsIgnoreCase("")){
			
			MasterHrEmpTypeTbl	mstrEmpType	=	new MasterHrEmpTypeTbl();
		  mstrEmpType.setEmpHrId(Integer.parseInt(request.getParameter("emptype")));
		  mstrLeavePolicy.setMasterHrEmpTypeTbl(mstrEmpType);
		}
		if(request.getParameter("position")!=null && !request.getParameter("position").equalsIgnoreCase("")){
			
			MasterPositionTbl	positionTbl	=	new MasterPositionTbl();
			positionTbl.setPositionId(Long.parseLong(request.getParameter("position")));
			mstrLeavePolicy.setMasterPositionTbl(positionTbl);
		}
		if(request.getParameter("al")!=null && !request.getParameter("al").equalsIgnoreCase("")){
			mstrLeavePolicy.setAnnualLeave(Double.parseDouble(request.getParameter("al")));
		}else{
			mstrLeavePolicy.setAnnualLeave(Double.parseDouble("0"));
		}
		if(request.getParameter("cl")!=null && !request.getParameter("cl").equalsIgnoreCase("")){
			mstrLeavePolicy.setCasualLeave(Double.parseDouble(request.getParameter("cl")));
		}else{
			mstrLeavePolicy.setCasualLeave(Double.parseDouble("0"));
		}
		if(request.getParameter("sl")!=null && !request.getParameter("sl").equalsIgnoreCase("")){
			mstrLeavePolicy.setSickLeave(Double.parseDouble(request.getParameter("sl")));
		}else{
			mstrLeavePolicy.setSickLeave(Double.parseDouble("0"));
		}
		if(request.getParameter("ml")!=null && !request.getParameter("ml").equalsIgnoreCase("")){
			mstrLeavePolicy.setMaternityLeave(Double.parseDouble(request.getParameter("ml")));
		}else{
			mstrLeavePolicy.setMaternityLeave(Double.parseDouble("0"));
		}
		if(request.getParameter("pl")!=null && !request.getParameter("pl").equalsIgnoreCase("")){
			mstrLeavePolicy.setPaternityLeave(Double.parseDouble(request.getParameter("pl")));
		}else{
			mstrLeavePolicy.setPaternityLeave(Double.parseDouble("0"));
		}
		if(request.getParameter("ol")!=null && !request.getParameter("ol").equalsIgnoreCase("")){
			mstrLeavePolicy.setOptionalLeave(Double.parseDouble(request.getParameter("ol")));
		}else{
			mstrLeavePolicy.setOptionalLeave(Double.parseDouble("0"));
		}
		if(request.getParameter("gl")!=null && !request.getParameter("gl").equalsIgnoreCase("")){
			mstrLeavePolicy.setGeneralLeave(Double.parseDouble(request.getParameter("gl")));
		}else{
			mstrLeavePolicy.setGeneralLeave(Double.parseDouble("0"));
		}
		if(request.getParameter("compOff")!=null && request.getParameter("compOff").equalsIgnoreCase("yes")){
			mstrLeavePolicy.setCompOff("1");
		}else{
			mstrLeavePolicy.setCompOff("0");
		}
		if(request.getParameter("alCarry")!=null && request.getParameter("alCarry").equalsIgnoreCase("yes")){
			mstrLeavePolicy.setAnnualLeaveCarry("1");
		}else{
			mstrLeavePolicy.setAnnualLeaveCarry("0");
		}
		if(request.getParameter("clCarry")!=null && request.getParameter("clCarry").equalsIgnoreCase("Yes")){
			mstrLeavePolicy.setCasualLeaveCarry("1");                                                          
		}else{
			mstrLeavePolicy.setCasualLeaveCarry("0");
		}
		if(request.getParameter("slCarry")!=null && request.getParameter("slCarry").equalsIgnoreCase("Yes")){
			mstrLeavePolicy.setSickLeaveCarry("1");
		}else{
			mstrLeavePolicy.setSickLeaveCarry("0");
		}
		if(request.getParameter("causalCarryForward")!=null && !request.getParameter("causalCarryForward").equalsIgnoreCase("")){
			mstrLeavePolicy.setCausalCarryForward(Double.parseDouble(request.getParameter("causalCarryForward")));
		}else{
			mstrLeavePolicy.setCausalCarryForward(Double.parseDouble("0"));
		}
		if(request.getParameter("annualCarryForward")!=null && !request.getParameter("annualCarryForward").equalsIgnoreCase("")){
			mstrLeavePolicy.setAnnualCarryForward(Double.parseDouble(request.getParameter("annualCarryForward")));
		}else{
			mstrLeavePolicy.setAnnualCarryForward(Double.parseDouble("0"));
		}
		if(request.getParameter("sickCarryForward")!=null && !request.getParameter("sickCarryForward").equalsIgnoreCase("")){
			mstrLeavePolicy.setSickCarryForward(Double.parseDouble(request.getParameter("sickCarryForward")));
		}else{
			mstrLeavePolicy.setSickCarryForward(Double.parseDouble("0"));
		}
		
		boolean flag = util.save(mstrLeavePolicy);
        if(flag){
	      request.setAttribute("status", "Leave Policy Saved Successfully ");
        }
	} else{
           request.setAttribute("status", " Leave Policy Already Exists");
        }
}catch (Exception e) {
	    	util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
	    }
		
	    return mapping.findForward("success");
		
	}
	public ActionForward searchLeavePolicy(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception {
		
		try{			
			MasterLeavePolicyTbl leavePolicyTbl	=	null;
		 	if(request.getParameter("emptype")!=null && !request.getParameter("emptype").equalsIgnoreCase("") && request.getParameter("position")!=null && !request.getParameter("position").equalsIgnoreCase("") ){
				
				
				leavePolicyTbl	=	dao.getRecordForBoth(request.getParameter("emptype"),request.getParameter("position"));
			}else {		
				
				
				leavePolicyTbl = dao.getRecordForEmpType(request.getParameter("emptype"));
			}
		    if(leavePolicyTbl!=null){
				request.setAttribute("empLevBean",leavePolicyTbl);
			}else{
				request.setAttribute("status","No record found");	
				return mapping.findForward("success");
			}	  
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("display");
	}
	
	public ActionForward updateLeavePolicy(ActionMapping mapping,ActionForm form,
			HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession session			=	request.getSession(false);
		UserProfilesTbl user	    =	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String genBy				=	user.getUserName()+"-";
		MasterLeavePolicyTbl  mstrLeavePolicyUpdt =   new MasterLeavePolicyTbl();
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
		try {	
			    if(request.getParameter("policyId")!=null && !request.getParameter("policyId").equals("")){
			    	mstrLeavePolicyUpdt 	= (MasterLeavePolicyTbl)util.getObjectWithTwoConditions("MasterLeavePolicyTbl", "policyId", request.getParameter("policyId"), "", "");   
			    } 			    
			    if(request.getParameter("emptype")!=null && !request.getParameter("emptype").equalsIgnoreCase("")){
					MasterHrEmpTypeTbl	mstrEmpType	=	new MasterHrEmpTypeTbl();
					mstrEmpType.setEmpHrId(Integer.parseInt(request.getParameter("emptype")));
					mstrLeavePolicyUpdt.setMasterHrEmpTypeTbl(mstrEmpType);
				}				
				if(request.getParameter("position")!=null && !request.getParameter("position").equalsIgnoreCase("")){
					
					MasterPositionTbl	positionTbl	=	new MasterPositionTbl();
					positionTbl.setPositionId(Long.parseLong(request.getParameter("position")));
					
					mstrLeavePolicyUpdt.setMasterPositionTbl(positionTbl);
				}			    
			    if(request.getParameter("al")!=null && !request.getParameter("al").equalsIgnoreCase("")){
			    	mstrLeavePolicyUpdt.setAnnualLeave(Double.parseDouble(request.getParameter("al")));
				}else{
					mstrLeavePolicyUpdt.setAnnualLeave(Double.parseDouble("0"));
				}
				if(request.getParameter("cl")!=null && !request.getParameter("cl").equalsIgnoreCase("")){
					mstrLeavePolicyUpdt.setCasualLeave(Double.parseDouble(request.getParameter("cl")));
				}else{
					mstrLeavePolicyUpdt.setCasualLeave(Double.parseDouble("0"));
				}
				if(request.getParameter("sl")!=null && !request.getParameter("sl").equalsIgnoreCase("")){
					mstrLeavePolicyUpdt.setSickLeave(Double.parseDouble(request.getParameter("sl")));
				}else{
					mstrLeavePolicyUpdt.setSickLeave(Double.parseDouble("0"));
				}
				if(request.getParameter("ml")!=null && !request.getParameter("ml").equalsIgnoreCase("")){
					mstrLeavePolicyUpdt.setMaternityLeave(Double.parseDouble(request.getParameter("ml")));
				}else{
					mstrLeavePolicyUpdt.setMaternityLeave(Double.parseDouble("0"));
				}
				if(request.getParameter("pl")!=null && !request.getParameter("pl").equalsIgnoreCase("")){
					mstrLeavePolicyUpdt.setPaternityLeave(Double.parseDouble(request.getParameter("pl")));
				}else{
					mstrLeavePolicyUpdt.setPaternityLeave(Double.parseDouble("0"));
				}
				if(request.getParameter("ol")!=null && !request.getParameter("ol").equalsIgnoreCase("")){
					mstrLeavePolicyUpdt.setOptionalLeave(Double.parseDouble(request.getParameter("ol")));
				}else{
					mstrLeavePolicyUpdt.setOptionalLeave(Double.parseDouble("0"));
				}
				if(request.getParameter("gl")!=null && !request.getParameter("gl").equalsIgnoreCase("")){
					mstrLeavePolicyUpdt.setGeneralLeave(Double.parseDouble(request.getParameter("gl")));
				}else{
					mstrLeavePolicyUpdt.setGeneralLeave(Double.parseDouble("0"));
				}
				if(request.getParameter("compOff")!=null &&  request.getParameter("compOff").equalsIgnoreCase("yes")){
					mstrLeavePolicyUpdt.setCompOff("1");
				}else{
					mstrLeavePolicyUpdt.setCompOff("0");
				}
				if(request.getParameter("alCarry")!=null  && request.getParameter("alCarry").equalsIgnoreCase("yes")){
					mstrLeavePolicyUpdt.setAnnualLeaveCarry("1");
				}else{
					mstrLeavePolicyUpdt.setAnnualLeaveCarry("0");
				}
				if(request.getParameter("clCarry")!=null && request.getParameter("clCarry").equalsIgnoreCase("yes")){
					mstrLeavePolicyUpdt.setCasualLeaveCarry("1");
				}else{
					mstrLeavePolicyUpdt.setCasualLeaveCarry("0");
				}
				if(request.getParameter("slCarry")!=null && request.getParameter("slCarry").equalsIgnoreCase("yes")){
					mstrLeavePolicyUpdt.setSickLeaveCarry("1");
				}else{
					mstrLeavePolicyUpdt.setSickLeaveCarry("0");
				}				
				if(request.getParameter("causalCarryForward")!=null && !request.getParameter("causalCarryForward").equalsIgnoreCase("")){
				    	mstrLeavePolicyUpdt.setCausalCarryForward(Double.parseDouble(request.getParameter("causalCarryForward")));
				}else{
					mstrLeavePolicyUpdt.setCausalCarryForward(Double.parseDouble("0"));
				}
				if(request.getParameter("annualCarryForward")!=null && !request.getParameter("annualCarryForward").equalsIgnoreCase("")){
					mstrLeavePolicyUpdt.setAnnualCarryForward(Double.parseDouble(request.getParameter("annualCarryForward")));
				}else{
					mstrLeavePolicyUpdt.setAnnualCarryForward(Double.parseDouble("0"));
				}
				if(request.getParameter("sickCarryForward")!=null && !request.getParameter("sickCarryForward").equalsIgnoreCase("")){
					mstrLeavePolicyUpdt.setSickCarryForward(Double.parseDouble(request.getParameter("sickCarryForward")));
				}else{
					mstrLeavePolicyUpdt.setSickCarryForward(Double.parseDouble("0"));
				}
				boolean flag = util.update(mstrLeavePolicyUpdt);
		          if(flag){
			        request.setAttribute("status", "Leave Policy  Updated Successfully ");
		          }else{
		    	   request.setAttribute("status", "Failed in Updating Leave Policy");  
		          }			      	
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
		return mapping.findForward("success");
	}
}

