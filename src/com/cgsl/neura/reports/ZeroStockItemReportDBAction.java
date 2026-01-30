package com.cgsl.neura.reports;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;

public class ZeroStockItemReportDBAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(ZeroStockItemReportDBAction.class);
	ZeroStockItemReportDAO dao			=	new ZeroStockItemReportDAO();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf		     =	new SimpleDateFormat("yyyy-MM-dd");

	public ActionForward zeroStock(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		String material			  =	"";
		Integer store             = 0;
		Integer loc               = 0;
		Integer genericId		  = 0;
		String fromQuantity       = "";
		String toQuantity         = "";
		String  fromMrp			  = "";
		String  toMrp			  = "";
		String  dosage			  = "";
		Integer reportType 		  = 0;
		Date fromDate			  = null;
		Integer userLocId=0;
		ArrayList<InventoryBatchTbl> list  =	new ArrayList();
		try{
			if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
				   material		  =	request.getParameter("materialId");
			}
			Integer isAdmin=0;
			Long empId=0l;
			HttpSession session			=	request.getSession(false);
			UserProfilesTbl user		=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		if(user!=null){
			if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
				userLocId  = user.getMasterLocationTbl().getLocationId();
			}if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmployeeId()!=null){
				empId=user.getEmpDetailsTbl().getEmployeeId();
			}
			EmpDetailsTbl edt = (EmpDetailsTbl)util.getObject("EmpDetailsTbl", "employeeId", empId.toString(), 0, 0l);
			if(edt!=null && edt.getIsAdmin() != null){
				isAdmin=edt.getIsAdmin();
			}
		}
			if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
				  loc		      =	 Integer.parseInt(request.getParameter("locationId"));
			}
			 String masterLocationListSize=util.getLocationListSize();
				String locationIds[];
				Integer locationId= 0;
		  		Integer locationId1=0;
		  		Integer locationSize=0;
		  		if(request.getParameter("locationId")!=null && !request.getParameter("locationId").equals("")){
					String locset="";
					String locations[]=request.getParameterValues("locationId");
					locationSize = locations.length;
					////loc.setLocationId(Integer.parseInt(request.getParameter("location")));
					if(locations.length > 1 ) {
					   	for(int i=0;i<locations.length;i++) {
					   		locset=locset+(locations[i])+"@";
						}
					   	//bean.setMultiLocationId(locset);
					   	//bean.setMasterLocationTbl(loc);
					}else{
						locationId=Integer.parseInt(request.getParameter("locationId"));
						//bean.setMultiLocationId(request.getParameter("location"));
						//bean.setMasterLocationTbl(loc);
					}
					if(locset!=null & !locset.equals("")){
						locationIds=locset.split("@");
						if(locationIds!=null && locationIds.length>=1){
							locationId=Integer.parseInt(locationIds[0]);
						}
						if(locationIds!=null && locationIds.length>=2){
							locationId1=Integer.parseInt(locationIds[1]);
						}
						
					}
	  			}
			if(request.getParameter("store")!=null && !request.getParameter("store").equals("")){
				   store		  =	Integer.parseInt(request.getParameter("store"));
			}
			if(request.getParameter("fromQuantity")!=null && !request.getParameter("fromQuantity").equals("")){
				fromQuantity	  =	request.getParameter("fromQuantity");
			}
			if(request.getParameter("toQuantity")!=null && !request.getParameter("toQuantity").equals("")){
				toQuantity		  =	request.getParameter("toQuantity");
			}
			if(request.getParameter("fromMrp")!=null && !request.getParameter("fromMrp").equals("")){
				fromMrp	  		  =	request.getParameter("fromMrp");
			}
			if(request.getParameter("toMrp")!=null && !request.getParameter("toMrp").equals("")){
				toMrp		      =	request.getParameter("toMrp");
			}
			//genericName
			if(request.getParameter("genericName")!=null && !request.getParameter("genericName").equals("")){
				genericId		      =	Integer.parseInt(request.getParameter("genericName"));
				
			}
			if(request.getParameter("formOfDosage")!=null && !request.getParameter("formOfDosage").equals("")){
				dosage		      =	request.getParameter("formOfDosage");
				
			}
			if(request.getParameter("reportType")!=null && !request.getParameter("reportType").equals("")){
				reportType		  =	Integer.parseInt(request.getParameter("reportType"));
			}
			if(request.getParameter("fromDate")!=null && !request.getParameter("fromDate").equals("")){
				fromDate		  =	sdf.parse(request.getParameter("fromDate"));
			}
			list        =      dao.searchZeroStock(genericId,material,store,loc,fromMrp,toMrp,reportType,dosage,fromDate,locationId,locationId1,userLocId,isAdmin,locationSize,masterLocationListSize);
			
				request.setAttribute("list", list);
				request.setAttribute("selectedDate", fromDate);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
		return mapping.findForward("success");
	}
}
