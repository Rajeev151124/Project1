package com.cgsl.neura.reports;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class StockOverviewReportsDBAction extends DispatchAction {
	
	Utility	util				 =	Utility.getInstance();
	StockOverviewReportsDAO dao		 = 	new StockOverviewReportsDAO();
	org.apache.log4j.Logger log	 =	Logger.getLogger(StockOverviewReportsDBAction.class);
	
	public ActionForward stockOverview(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String material			  =	"";
		Integer store             = 0;
		Integer loc               = 0;
		Integer genericId		  = 0;
		String fromQuantity       = "";
		String toQuantity         = "";
		String  fromMrp			  = "";
		String  toMrp			  = "";
		Integer reportType 		  = 0;
		ArrayList<InventoryBatchTbl> list  =	new ArrayList();
		try{
			if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
				   material		  =	request.getParameter("materialId");
			}
			if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
				  loc		      =	 Integer.parseInt(request.getParameter("location"));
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
			if(request.getParameter("reportType")!=null && !request.getParameter("reportType").equals("")){
				reportType		  =	Integer.parseInt(request.getParameter("reportType"));
			}
				list        =      dao.searchStockOverview(genericId,material,store,loc,fromQuantity,toQuantity,fromMrp,toMrp,reportType);
			if(list!=null && list.size()>0){
				request.setAttribute("list", list);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
		return mapping.findForward("success");
	}
	
	
	
	public ActionForward pharmacyStockOverview(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		String material			  =	"";
		Integer store             = 0;
		Integer loc               = 0;
		Integer genericId		  = 0;
		String fromQuantity       = "";
		String toQuantity         = "";
		String  fromMrp			  = "";
		String  toMrp			  = "";
		Integer reportType 		  = 0;
		ArrayList<InventoryBatchTbl> list  =	new ArrayList();
		try{
			if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
				   material		  =	request.getParameter("materialId");
			}
			if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
				  loc		      =	 Integer.parseInt(request.getParameter("location"));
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
			if(request.getParameter("reportType")!=null && !request.getParameter("reportType").equals("")){
				reportType		  =	Integer.parseInt(request.getParameter("reportType"));
			}
				list        =      dao.searchPharmacyStockOverview(genericId,material,store,loc,fromQuantity,toQuantity,fromMrp,toMrp,reportType);
			if(list!=null && list.size()>0){
				request.setAttribute("list", list);
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		
		return mapping.findForward("pharmaSuccess");
	}
	
	
	
}
