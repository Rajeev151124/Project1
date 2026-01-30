package com.cgsl.neura.finance;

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

import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterPatientcategoryTbl;
import com.cgsl.neura.bean.MasterPricingMatrixHeaderTbl;
import com.cgsl.neura.bean.MasterPricingMatrixItemTbl;
import com.cgsl.neura.bean.MasterRateTypeTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;

/**
 * @author Govindaraju V
 *
 */
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type"})
public class MasterPricingMatrixDBAction  extends DispatchAction{
	MasterPricingMatrixDAO dao     			=    new MasterPricingMatrixDAO();
	Utility	util							=    Utility.getInstance();
	org.apache.log4j.Logger log				=	 Logger.getLogger(MasterPricingMatrixDBAction.class);
	SimpleDateFormat 		formatter 		=	 new SimpleDateFormat("dd/MM/yyyy");
	
	public ActionForward save(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		MasterPricingMatrixHeaderTbl	 header		=	new MasterPricingMatrixHeaderTbl();
		boolean 	flagHeader				=	false;
		boolean		itemflag			    =	false;
		try{
			TokenProcessor tp		=	TokenProcessor.getInstance();
			HttpSession session				=	request.getSession(false);
			if(tp.isTokenValid(request,true)) {
				MasterPatientcategoryTbl	mpct	=	null;
				MasterRateTypeTbl	mrtt	        =	null;
				MasterMaterialGroupSpTbl mmgt		=	null;
				MasterDepartmentTbl mdept			=	null;
				if(request.getParameter("patientCategory") != null && !request.getParameter("patientCategory").equals("")) {
					mpct 			=	new MasterPatientcategoryTbl();
					mpct.setPatientCategoryId(Integer.parseInt(request.getParameter("patientCategory")));
					header.setMasterPatientcategoryTbl(mpct);
				}
				if(request.getParameter("rateType") != null && !request.getParameter("rateType").equals("")) {
					mrtt			=	new MasterRateTypeTbl();
					mrtt.setRateTypeId(Integer.parseInt(request.getParameter("rateType")));
					header.setMasterRateTypeTbl(mrtt);
				}
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String genBy				=	user.getUserName()+"-";
				if(user.getEmpDetailsTbl()!=null ){
					genBy				=	genBy+util.getDoctorFullName(user.getEmpDetailsTbl());
				}
				header.setGeneratedDate(resultdate);
				header.setGeneratedBy(genBy);
				boolean flag		= 	true;
				flag				=	dao.checkAvailabilityForPricingMatrix(header);
				if(flag){
					flagHeader			= 	util.save(header);
					int tlen=1;
					if(request.getParameter("tbllength")!=null){
						if(!request.getParameter("tbllength").equals("")){
							tlen=Integer.parseInt(request.getParameter("tbllength"));
						}
					}
					if(flagHeader){
						request.setAttribute("status","Saved Succesfully");
						for(int i=1;i<=tlen;i++){
							MasterPricingMatrixItemTbl item		=	new MasterPricingMatrixItemTbl();
							item.setMasterPricingMatrixHeaderTbl(header);
							if(request.getParameter("materialGroup"+i) != null && !request.getParameter("materialGroup"+i).equals("")) {
								mmgt	=	new MasterMaterialGroupSpTbl();
								mmgt.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroup"+i)));
								item.setMasterMaterialGroupSpTbl(mmgt);
							}
							/*if(request.getParameter("deptId"+i) != null && !request.getParameter("deptId"+i).equals("")) {
								mdept	=	new MasterDepartmentTbl();
								mdept.setDeptId(Integer.parseInt(request.getParameter("deptId"+i)));
								item.setMasterDepartmentTbl(mdept);
							}*/
							if(request.getParameter("freeOfCost"+i) != null && !request.getParameter("freeOfCost"+i).equals("")) {
								item.setBillingType(request.getParameter("freeOfCost"+i));
							}
							item.setGeneratedDate(resultdate);
							item.setGeneratedBy(genBy);
							itemflag	=	util.save(item);
						}
					}else{
						request.setAttribute("status","Failed to assign transactions");
					}
				}else{
					request.setAttribute("status","Transactions Already assigned please update");
				}
			}else{
				request.setAttribute("status","resubmit");
				return mapping.findForward("reSubmit");
			}		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		if(flagHeader && itemflag){
			request.setAttribute("status","Pricing Matrix Details Created Successfully");
		}else{
			request.setAttribute("status","Pricing Matrix Details Already Assigned");
		}
			
		return mapping.findForward("success");
	}
	
	public ActionForward search(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		MasterPricingMatrixHeaderTbl		 hdr		=	new MasterPricingMatrixHeaderTbl();
		MasterPatientcategoryTbl mpct 		=	null;
		MasterRateTypeTbl mrtt				=	null;
		ArrayList list			=	new ArrayList();
		try{
			if(request.getParameter("patientCategory")!=null && !request.getParameter("patientCategory").equals("")){
				mpct	=	new MasterPatientcategoryTbl();
				mpct.setPatientCategoryId(Integer.parseInt(request.getParameter("patientCategory")));
				hdr.setMasterPatientcategoryTbl(mpct);
			}
			if(request.getParameter("rateType")!=null && !request.getParameter("rateType").equals("")){
				mrtt	=	new MasterRateTypeTbl();
				mrtt.setRateTypeId(Integer.parseInt(request.getParameter("rateType")));
				hdr.setMasterRateTypeTbl(mrtt);
			}
			boolean flag	=	dao.checkAvailabilityForPricingMatrix(hdr);
			if(!flag){
				list	=	dao.searchPricingMatrixAssign(hdr);
				if(list!=null &&  list.size()>0){
					request.setAttribute("pricingMatrixItems",list);
				}else{
					request.setAttribute("status","No Items Found");
				}
				request.setAttribute("pricingMatrixvo",hdr);
				request.setAttribute("save","search");
			}else{
				request.setAttribute("pricingMatrixvo",hdr);
				request.setAttribute("status","No Records Found");
			}
			
			
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
			return mapping.findForward("success");
		
	}
	public ActionForward update(ActionMapping mapping,ActionForm form,HttpServletRequest request,HttpServletResponse response)throws Exception{
		TokenProcessor tp		=	TokenProcessor.getInstance();
		if(tp.isTokenValid(request,true)) {
			boolean updateflag=false;
			MasterPricingMatrixItemTbl item =  null;
			MasterMaterialGroupSpTbl mmgt = null;
			MasterDepartmentTbl mdept = null;
			int tlen=0;
			if(request.getParameter("tbllength")!=null){
				tlen=Integer.parseInt(request.getParameter("tbllength"));
			}
			for(int i=1;i<=tlen;i++){
				item = new MasterPricingMatrixItemTbl();
				MasterPricingMatrixHeaderTbl hdr	=	new MasterPricingMatrixHeaderTbl();
				if(request.getParameter("hdrId")!=null && !request.getParameter("hdrId").equals("")){
					hdr.setPricingMatrixHeaderId(Integer.parseInt(request.getParameter("hdrId")));
					item.setMasterPricingMatrixHeaderTbl(hdr);
				}
				if(request.getParameter("materialGroup"+i)!=null && !request.getParameter("materialGroup"+i).equalsIgnoreCase("")){
					mmgt	=	new MasterMaterialGroupSpTbl();
					mmgt.setMaterialGroupSpId(Long.parseLong(request.getParameter("materialGroup"+i)));
					item.setMasterMaterialGroupSpTbl(mmgt);
				}
				/*if(request.getParameter("deptId"+i) != null && !request.getParameter("deptId"+i).equals("")) {
					mdept	=	new MasterDepartmentTbl();
					mdept.setDeptId(Integer.parseInt(request.getParameter("deptId"+i)));
					item.setMasterDepartmentTbl(mdept);
				}*/
				
				if(request.getParameter("ID"+i)!=null && !request.getParameter("ID"+i).equals("")){
					item.setPricingMatrixItemId(Integer.parseInt(request.getParameter("ID"+i))); 
				}
				if(request.getParameter("freeOfCost"+i)!=null && !request.getParameter("freeOfCost"+i).equals("")){
					item.setBillingType(request.getParameter("freeOfCost"+i));
				}else{
					item.setBillingType("");
				}
				
				if(item.getPricingMatrixItemId()!=null){
					updateflag=util.update(item);
				}else{
					updateflag=util.save(item);
				}
			}
			if(updateflag){
				request.setAttribute("status","Pricing Matrix Details Successfully Updated" );
			}else {
				request.setAttribute("status","Failed TO Update");
			}
		}else{
			request.setAttribute("status","resubmit");
			return mapping.findForward("reSubmit");
		}
		return mapping.findForward("success");
	}
	
}
