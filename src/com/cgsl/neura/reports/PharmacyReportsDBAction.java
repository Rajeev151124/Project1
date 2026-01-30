package com.cgsl.neura.reports;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.ExcellCreator;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"rawtypes","incomplete-switch"})
public class PharmacyReportsDBAction extends DispatchAction {
	Utility	util				=	Utility.getInstance();
	PharmacyReportsDAO dao		= 	new PharmacyReportsDAO();
	org.apache.log4j.Logger log	=	Logger.getLogger(PharmacyReportsDBAction.class);
	public ActionForward printReports(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		
		String fromDate1		=	"";
		String toDate1			=	"";
		String validFrom1		=	"";
		String validTo1			=	"";
	    String reportCategory	=	"";
	    String materialServiceId=	"";
	    String materialService	=	"";
		String storeId			=	"";
		String store			=	"";
		String grnStoreId		=	"";
		Integer nDays           = 0;
	    Date fromDate			=	null;
		Date toDate				=	null;
		Date validFrom			=	null;
		Date validTo			=	null;
		ArrayList list			=	null;
		String material			  =	"";
		Integer store1            = 0;
		Integer loc               = 0;
		Integer genericId		  = 0;
		String fromQuantity       = "";
		String toQuantity         = "";
		String  fromMrp			  = "";
		String  toMrp			  = "";
		Integer  quantity		  = 0;
		Integer reportType 		  = 0;
		Integer storeIdForFastM   = 0;
		String formOfDosage		  ="";
		Integer storeGst			=null;
		String episodeId          =   "";
		String patientName        = "";  
		//sohaib
        String storeIdForDoc      =  "";
        String visitType="";
        Integer userLocId=0;
		String  storeIdForGrnDis   ="";
	//	Integer userLocId=0;

		String  storeIdForIndent ="";
		try{
			
			
			String masterLocationListSize=util.getLocationListSize();
			String locationIds[];
			Integer locationId1= 0;
	  		Integer locationId11=0;
	  		Integer locationSize=0;
	  		
	  		if(request.getParameter("locationIdForGrnDis")!=null && !request.getParameter("locationIdForGrnDis").equals("")){
				String locset="";
				String locations[]=request.getParameterValues("locationIdForGrnDis");
				locationSize = locations.length;
				if(locations.length > 1 ) {
				   	for(int i=0;i<locations.length;i++) {
				   		locset=locset+(locations[i])+"@";
					}
				}else{
					locationId11=Integer.parseInt(request.getParameter("locationIdForGrnDis"));
				}
				if(locset!=null & !locset.equals("")){
					locationIds=locset.split("@");
					if(locationIds!=null && locationIds.length>=1){
						locationId11=Integer.parseInt(locationIds[0]);
					}
					if(locationIds!=null && locationIds.length>=2){
						locationId11=Integer.parseInt(locationIds[1]);
					}
					
				}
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
			if(edt!=null&&edt.getIsAdmin()!=null){
				isAdmin=edt.getIsAdmin();
			}
		}
	  		
			if(request.getParameter("fromDate")!=null){
				fromDate1		=	request.getParameter("fromDate");
			}
			if(request.getParameter("toDate")!=null){
				toDate1			=	request.getParameter("toDate");
			}
			if(fromDate1 != null && !fromDate1.equals("")) {
				fromDate			=	util.convertStringToDateFormat(fromDate1);
			}
			if(toDate1 != null && !toDate1.equals("")) {
				toDate				=	util.convertStringToDateFormat(toDate1);
			}
			//for material expiry report
			if(request.getParameter("validFrom")!=null){
				validFrom1		=	request.getParameter("validFrom");
			}
			if(request.getParameter("validTo")!=null){
				validTo1		=	request.getParameter("validTo");
			}
			if(validFrom1 != null && !validFrom1.equals("")) {
				validFrom		=	util.convertStringToDateFormat(validFrom1);
			}
			if(validTo1 != null && !validTo1.equals("")) {
				validTo			=	util.convertStringToDateFormat(validTo1);
			}
			if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
				materialServiceId		=	request.getParameter("materialId");
			}
			if(request.getParameter("materialDesc")!=null && !request.getParameter("materialDesc").equals("")){
				request.getParameter("materialDesc");
			}
			if(request.getParameter("storeId")!=null && !request.getParameter("storeId").equals("")){
				storeId		=	request.getParameter("storeId");
			}else{
				storeId = "";
			}
			if(request.getParameter("storeIdForFastMovable")!=null && !request.getParameter("storeIdForFastMovable").equals("")){
				storeIdForFastM		=	Integer.parseInt(request.getParameter("storeIdForFastMovable"));
			}else{
				storeIdForFastM = 0;
			}
			if(request.getParameter("store")!=null && !request.getParameter("store").equals("")){
				store		=	request.getParameter("store");
			}
			if(request.getParameter("grnStoreId")!=null && !request.getParameter("grnStoreId").equals("")){
				grnStoreId		=	request.getParameter("grnStoreId");
			}
			if(request.getParameter("nDays")!=null && !request.getParameter("nDays").equals("")){
				nDays		=	Integer.parseInt(request.getParameter("nDays"));
			}
			if(request.getParameter("grnStoreId")!=null && !request.getParameter("grnStoreId").equals("")){
				grnStoreId		=	request.getParameter("grnStoreId");
			}
			if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
				   material		  =	request.getParameter("materialId");
			}
			if(request.getParameter("location")!=null && !request.getParameter("location").equals("")){
				  loc		      =	 Integer.parseInt(request.getParameter("location"));
			}
			if(request.getParameter("store1")!=null && !request.getParameter("store1").equals("")){
				
				   store1		  =	Integer.parseInt(request.getParameter("store1"));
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
			if(request.getParameter("quantity")!=null && !request.getParameter("quantity").equals("")){
				quantity		  =	Integer.parseInt(request.getParameter("quantity"));
			}
			if(request.getParameter("formOfDosage")!=null && !request.getParameter("formOfDosage").equals("")){
				formOfDosage		  =	request.getParameter("formOfDosage");
			}
			if(request.getParameter("storeGst")!=null && !request.getParameter("storeGst").equals("")){
				
				storeGst		  =	Integer.parseInt(request.getParameter("storeGst"));
			}if(request.getParameter("storeIdForGrnDis")!=null && !request.getParameter("storeIdForGrnDis").equals("")){
				storeIdForGrnDis    =	request.getParameter("storeIdForGrnDis");
			}
			if(request.getParameter("storeIdForIndent")!=null && !request.getParameter("storeIdForIndent").equals("")){
				storeIdForIndent    =	request.getParameter("storeIdForIndent");
			
			}
			//genericName
			if(request.getParameter("genericName")!=null && !request.getParameter("genericName").equals("")){
				genericId		      =	Integer.parseInt(request.getParameter("genericName"));
				
			}
			if(request.getParameter("reportType")!=null && !request.getParameter("reportType").equals("")){
				reportType		  =	Integer.parseInt(request.getParameter("reportType"));
			}
			
		    if(request.getParameter("reportCategory")!=null){
		    	reportCategory=request.getParameter("reportCategory").trim();
		    }	
		    if(request.getParameter("episodeId")!=null){
		    	episodeId=request.getParameter("episodeId").trim();
		    }
		    if(request.getParameter("patientName")!=null){
		    	patientName=request.getParameter("patientName").trim();
		    }
		    //
             if(request.getParameter("storeIdForDoc")!=null && !request.getParameter("storeIdForDoc").equals("")){
				
            	storeIdForDoc		  =	request.getParameter("storeIdForDoc");
			}
             if(request.getParameter("visitType")!=null && !request.getParameter("visitType").equals("")){
 				
             	visitType		  =	request.getParameter("visitType");
 			}
             //
        //     String masterLocationListSize=util.getLocationListSize();
			//	String locationIds[];
			//	Integer locationId1= 0;
		  	//	Integer locationId11=0;
		  //		Integer locationSize=0;
             if(request.getParameter("locationIdForResDrugs")!=null && !request.getParameter("locationIdForResDrugs").equals("")){
					String locset="";
					String locations[]=request.getParameterValues("locationIdForResDrugs");
					locationSize = locations.length;
					if(locations.length > 1 ) {
					   	for(int i=0;i<locations.length;i++) {
					   		locset=locset+(locations[i])+"@";
						}
					}else{
						locationId11=Integer.parseInt(request.getParameter("locationIdForResDrugs"));
					}
					if(locset!=null & !locset.equals("")){
						locationIds=locset.split("@");
						if(locationIds!=null && locationIds.length>=1){
							locationId11=Integer.parseInt(locationIds[0]);
						}
						if(locationIds!=null && locationIds.length>=2){
							locationId11=Integer.parseInt(locationIds[1]);
						}
						
					}
			}
            
             //sohaib
 		if(user!=null){
 			if(user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null){
 				userLocId  = user.getMasterLocationTbl().getLocationId();
 			}if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getEmployeeId()!=null){
 				empId=user.getEmpDetailsTbl().getEmployeeId();
 			}
 			EmpDetailsTbl edt = (EmpDetailsTbl)util.getObject("EmpDetailsTbl", "employeeId", empId.toString(), 0, 0l);
 			if(edt!=null){
 				isAdmin=edt.getIsAdmin();
 			}
 		}

		    /* ============================Dispensed Report======================================== */
		    if(reportCategory.equals("opdDispndReport")){
		    	list	=	dao.searchOPDDispensedReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("ipdDispndReport")){
		    	list	=	dao.searchIPDDispensedReport(fromDate,toDate);
		    }
		    /* ============================Dispensed Detailed Report======================================== */
		    if(reportCategory.equals("opdDispndDetailedReport")){
		    	
		    	list	=	dao.searchOPDDeatiledDispensedReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("ipdDispndDetailedReport")){
		    	request.setAttribute("store", store);
		      // list	=	dao.searchIPDDeatiledDispensedReport(fromDate,toDate,store);
		    	 list	=	dao.searchIPDDeatiledDispensedReport(fromDate,toDate);
		    }
		    /* ============================Prescription VS Dispensed Report======================================== */
		    if(reportCategory.equals("opdPrescVsDisp")){
		    	list	=	dao.searchOPDPrescriptnVsDispensdReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("ipdPrescVsDisp")){
		    	list	=	dao.searchIPDPrescriptnVsDispensdReport(fromDate,toDate);
		    }
		    /* ============================Dispensed Report======================================== */
		    if(reportCategory.equals("opdDrugsPending")){
		    	list	=	dao.searchOPDDrugsPendingReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("ipdDrugsPending")){
		    	list	=	dao.searchIPDDrugsPendingReport(fromDate,toDate);
		    }
		    /* ============================Discount Sales Report======================================== */
		    if(reportCategory.equals("opdDiscountSalesReport")){
		    	list	=	dao.searchOPDDiscountSalesReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("retailDiscountSalesReport")){
		    	list	=	dao.searchRetailDiscountSalesReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("retailSalesReport")){
		    	list	=	dao.searchRetailSalesReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("retailPrescriptionReport")){
		    	
		    	list	=	dao.searchRetailPrescriptionReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("opdRetailReturnsBillReport")){
		    	list	=	dao.searchOpdRetailReturnsBillReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("opdRetailReturnsDrugReport")){
		    	list	=	dao.searchOpdRetailReturnsDrugReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("ipdRetailReturnsDrugReport")){
		    	list	=	dao.searchIpdReturnsDrugReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("GeneralOrderSalesReport")){
		    	request.setAttribute("store", store);
		    	list	=	dao.searchGeneralOrderSalesReport(fromDate,toDate,store);
		    }
		    if(reportCategory.equals("NonMovableStockReport")){
		    	request.setAttribute("grnStoreId", grnStoreId);
		    	request.setAttribute("nDays", nDays);
		    	list	=	dao.searchNonMovableStockReport(nDays,grnStoreId);
		    }
		    if(reportCategory.equals("GRNReport")){
		    	request.setAttribute("grnStoreId", grnStoreId);
		    	list	=	dao.searchgrnReport(fromDate,toDate,grnStoreId);
		    }
		    if(reportCategory.equals("GRNReportWithGst")){
		    	request.setAttribute("grnStoreId", grnStoreId);
		    	list	=	dao.searchgrnReportWithGst(fromDate,toDate,grnStoreId);
		    }
		    if(reportCategory.equals("MaterialExpiryReport")){
		    	list	=	dao.searchMaterialExpiryReport(validFrom,validTo);
		    }
		    if(reportCategory.equals("StockLedgerReport")){
		    	list	=	dao.searchStockLedgerReport(fromDate,toDate,storeId,materialServiceId);
		    	request.setAttribute("materialServiceId", materialServiceId);
		    	request.setAttribute("materialService", materialService);
				request.setAttribute("storeId", storeId);
		    }
		    if(reportCategory.equals("GrnReturnReport")){
		    	list	=	dao.searchGrnReturnReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("GRNSummaryReport")){
		    	list	=	dao.searchGrnSummaryReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("PharmacyStockOverviewReport")){		    	
		    	list	=	dao.searchPharmacyStockOverview(genericId,material,store1,loc,fromQuantity,toQuantity,fromMrp,toMrp,reportType,fromDate,toDate);
		    }
		    if(reportCategory.equals("ProductInwardOutwardReport")){
		    	request.setAttribute("storeId", grnStoreId);
		    	list	=	dao.searchProductInwardOutwardReport(fromDate,toDate,grnStoreId);
		    }
		    if(reportCategory.equals("ItemWiseGoodsIssueReport")){
		    	request.setAttribute("storeId", grnStoreId);
		    	list	=	dao.searchItemWiseGoodsIssueReport(fromDate,toDate,storeId,materialServiceId);
		    	request.setAttribute("materialServiceId", materialServiceId);
		    }
		    if(reportCategory.equals("FastMovableItemReport")){
		    	list	=	dao.searchFastMovableItemReport(fromDate,toDate,quantity,storeIdForFastM);
		    	request.setAttribute("qty", quantity);
				request.setAttribute("storeIdForFastMovable", storeIdForFastM);
		    }
		    if(reportCategory.equals("GRNDisapprovalItemsReport")){
		    	list	=	dao.searchGRNDisapprovalItemsReport(fromDate,toDate,locationId11,locationId11,userLocId,isAdmin,locationSize,masterLocationListSize,storeIdForGrnDis);
		    }
		    if(reportCategory.equals("IndentWiseSummaryReport")){
		    	list	=	dao.searchIndentWiseSummaryReport(fromDate,toDate,storeIdForIndent);
		    }
		    if(reportCategory.equals("PharmacySaleReport")){
		    	request.setAttribute("storeId", grnStoreId);
		    	list	=	dao.searchPharmacySaleReport(fromDate,toDate,storeId,materialServiceId);
		    }
		    if(reportCategory.equals("ItemWiseReturnReport")){
		    	list	=	dao.searchItemWiseReturnReport(fromDate,toDate);
		    }
		    
		    if(reportCategory.equals("TotalPharmacyissueitemforIpd")){
		    	request.setAttribute("epdId", episodeId);
		    	request.setAttribute("patientName", patientName);		    	
		    	list=dao.searchTotalPharmacyissueitemforIpd(episodeId);
		    }
		    //sohaib
		    if(reportCategory.equals("DoctorWiseSummaryReport")){   //sohaib
		    	list	=	dao.searchDoctorWiseSummaryReport(fromDate,toDate,storeIdForDoc,visitType,locationId11,locationId11,userLocId,isAdmin,locationSize,masterLocationListSize);
		    }
		    if(reportCategory.equals("IPPharmacyBillingReport")){   //sohaib
		    	list	=	dao.searchIPPharmacyBillingReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("PharmacySaleReportWithGST")){  //sohaib
		    	list	=	dao.searchPharmacySaleReportWithGSTReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("IPPharmacyCancellationReport")){
		    	list	=	dao.searchIPPharmacyCancellationReport(fromDate,toDate);
		    }
		    if(reportCategory.equals("GSTPharmacySummaryReport")){
		    	list	=	dao.searchGSTPharmacySummaryReport(fromDate,toDate,storeGst,formOfDosage);
		    }
		    
		    //sohaib
			request.setAttribute("detailsList", list);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		request.setAttribute("storeId", storeId);
		request.setAttribute("fromDate", fromDate);
		request.setAttribute("toDate", toDate);
		request.setAttribute("validFrom", validFrom);
		request.setAttribute("validTo", validTo);
		request.setAttribute("storeIdForGrnDis", storeIdForGrnDis);
		request.setAttribute("storeIdForIndent", storeIdForIndent);
		request.setAttribute("reportCategory", reportCategory);
		request.setAttribute("storeIdForDoc", storeIdForDoc);
		request.setAttribute("visitType", visitType);
		return mapping.findForward("success");
	}
	// Start by amulya
			public ActionForward printReportsExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
			    String reportCategory     = "";
				reportCategory = request.getParameter("reportCategory").trim();
			    ReportCategory currentcategories = ReportCategory.valueOf(reportCategory);
			   
				switch(currentcategories) {
					    case  PharmacySaleReport :
					    	  PharmacySaleReportExcel(mapping, form, request, response);
					    	  break;	
					    case  ItemWiseGoodsIssueReport :
					    	  ItemWiseGoodsIssueReportExcel(mapping, form, request, response);
					    	  break;
					    case  retailSalesReport :
					    	  retailSalesReportExcel(mapping, form, request, response);
					    	  break; 
					    case  ipdDispndDetailedReport :
					    	  ipdDispndDetailedReportExcel(mapping, form, request, response);
					    	  break; 
					    case  opdRetailReturnsDrugReport :
					    	  opdRetailReturnsDrugReportExcel(mapping, form, request, response);
							  break; 
					    case  ipdRetailReturnsDrugReport  :
					    	  ipdRetailReturnsDrugReportExcel(mapping, form, request, response);
					    	  break; 
					    case  NonMovableStockReport :
					    	  NonMovableStockReportExcel(mapping, form, request, response);
							  break; 
					    case  opdDispndReport :
					    	  opdDispndReportExcel(mapping, form, request, response);
							  break; 
					    case  ipdDispndReport :
					    	  ipdDispndReportExcel(mapping, form, request, response);
							  break; 
					    case  opdDispndDetailedReport :
					    	  opdDispndDetailedReportExcel(mapping, form, request, response);
							  break;
					    case  opdPrescVsDisp :
					    	  opdPrescVsDispExcel(mapping, form, request, response);
							  break;
					    case  ipdPrescVsDisp :
					    	  ipdPrescVsDispExcel(mapping, form, request, response);
							  break;
					    case  opdDrugsPending :
					    	  opdDrugsPendingExcel(mapping, form, request, response);
							  break;
					    case  ipdDrugsPending :
					    	  ipdDrugsPendingExcel(mapping, form, request, response);
							  break;
					    case  opdDiscountSalesReport :
					    	  opdDiscountSalesReportExcel(mapping, form, request, response);
							  break;
					    case  retailDiscountSalesReport :
					    	  retailDiscountSalesReportExcel(mapping, form, request, response);
							  break;
					    case  retailPrescriptionReport :
					    	  retailPrescriptionReportExcel(mapping, form, request, response);
							  break;
					    case  opdRetailReturnsBillReport :
					    	  opdRetailReturnsBillReportExcel(mapping, form, request, response);
							  break;
					    case  MaterialExpiryReport :     
					    	  MaterialExpiryReport(mapping, form, request, response);
							  break;
					    case  GRNReport :
					    	  GRNReportExcel(mapping, form, request, response);
							  break;
					    case  ProductInwardOutwardReport :
					    	  ProductInwardOutwardReportExcel(mapping, form, request, response);
							  break;
					    case  GrnReturnReport :
					    	GrnReturnReportExcel(mapping, form, request, response);
							  break;
					    case  GRNSummaryReport :
					    	GRNSummaryReportExcel(mapping, form, request, response);
							  break;
					    case GeneralOrderSalesReport :
					    	GeneralOrderSalesReportExcel(mapping, form, request, response);
							  break;
					    case FastMovableItemReport :
					    	FastMovableItemReportExcel(mapping, form, request, response);
							  break;
		    }  
				    request.setAttribute("reportCategory", reportCategory);
				   
				    {	 
						}
				return mapping.findForward(null);
				
			}
			
			private ActionForward opdPrescVsDispExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
	    		     ArrayList list    = dao.searchOPDPrescriptnVsDispensdReport(fromDate,toDate);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateopdPrescVsDispExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=OpdPrescriptionVsDispensedExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward FastMovableItemReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	
		    	Integer storeIdForFastM  					= 0;
		       
		    	Integer qty                                  =  0;
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		if(request.getParameter("storeIdForFastMovable")!=null && !request.getParameter("storeIdForFastMovable").equals("")){
					
		    			storeIdForFastM		=	Integer.parseInt(request.getParameter("storeIdForFastMovable"));
					}else{
					
						storeIdForFastM = 0;
					}
					
	                 if(request.getParameter("quantity") !=null && !request.getParameter("quantity").equals("")){
	                		
	                	  qty		=	Integer.parseInt(request.getParameter("quantity"));
	                	 
	  		    	}

	    		     ArrayList list    = dao.searchFastMovableItemReport(fromDate,toDate,qty,storeIdForFastM);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateFastMovableItemReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=FastMovableItemReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward GeneralOrderSalesReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	String storeId                              =  "";	    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
		    		
	                  if(request.getParameter("store") !=null && !request.getParameter("store").equals("")){
			    		
			    		storeId		=	request.getParameter("store");
			    	}
			    	
	    		     ArrayList list    = dao.searchGeneralOrderSalesReport(fromDate,toDate,storeId);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateGeneralOrderSalesReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=GeneralOrderSalesReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward GRNSummaryReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
			    	
	    		     ArrayList list    = dao.searchGrnSummaryReport(fromDate,toDate);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateGRNSummaryReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=GRNReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward GrnReturnReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
		    		
	    		     ArrayList list    = dao.searchGrnReturnReport(fromDate,toDate);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateGrnReturnReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=GrnReturnReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward ProductInwardOutwardReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	
		    	String grnStoreId                              = "";
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
	    		     ArrayList list    = dao.searchProductInwardOutwardReport(fromDate,toDate,grnStoreId);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateProductInwardOutwardReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=ProductInwardOutwardReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}
			private ActionForward GRNReportExcel(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response)throws IOException {
		    	
		    	
		    	String grnStoreId                              = "";
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		if(request.getParameter("grnStoreId")!=null && !request.getParameter("grnStoreId").equals("")){
						grnStoreId		=	request.getParameter("grnStoreId");
					}
	    		     ArrayList list    = dao.searchgrnReport(fromDate,toDate,grnStoreId);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateGRNReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=GRNDetailReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward MaterialExpiryReport(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	
		    	try{
		    	
		    		String validFrom1		  =	"";
		    		String validTo1			  =	"";
		    		Date validFrom			  =	null;
		    		Date validTo			  =	null;
		    	
		    		if(request.getParameter("validFrom")!=null){
						validFrom1		=	request.getParameter("validFrom");
					}
					if(request.getParameter("validTo")!=null){
						validTo1		=	request.getParameter("validTo");
					}
					if(validFrom1 != null && !validFrom1.equals("")) {
						validFrom		=	util.convertStringToDateFormat(validFrom1);
					}
					if(validTo1 != null && !validTo1.equals("")) {
						validTo			=	util.convertStringToDateFormat(validTo1);
					}
		    		
	    		     ArrayList list    = dao.searchMaterialExpiryReport(validFrom,validTo);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateMaterialExpiryReport(list,request);            
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=MaterialExpiryReport.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward opdRetailReturnsBillReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
	    		     ArrayList list    = dao.searchOpdRetailReturnsBillReport(fromDate,toDate);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateopdRetailReturnsBillReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=OpdRetailReturnsBillReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward retailPrescriptionReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
			    	
	    		     ArrayList list    = dao.searchRetailPrescriptionReport(fromDate,toDate);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateretailPrescriptionReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=RetailPrescriptionReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward retailDiscountSalesReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
			    	
	    		     ArrayList list    = dao.searchRetailDiscountSalesReport(fromDate,toDate);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateretailDiscountSalesReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=RetailDiscountSalesReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward opdDiscountSalesReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
			    	
	    		     ArrayList list    = dao.searchOPDDiscountSalesReport(fromDate,toDate);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateopdDiscountSalesReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=OpdDiscountSalesReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward ipdDrugsPendingExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
			    	
	    		     ArrayList list    = dao.searchIPDDrugsPendingReport(fromDate,toDate);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateipdDrugsPendingExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=IpdDrugsPendingExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward opdDrugsPendingExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
			    	
	    		     ArrayList list    = dao.searchOPDDrugsPendingReport(fromDate,toDate);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateopdDrugsPendingExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=OpdDrugsPendingExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward ipdPrescVsDispExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
			    	
	    		     ArrayList list    = dao.searchIPDPrescriptnVsDispensdReport(fromDate,toDate);
	    		     ExcellCreator creteExcell=new ExcellCreator();
	    		     wb=creteExcell.generateipdPrescVsDispExcel(list,request);
		    		
	    		     response.setHeader("Content-Disposition","attachment;filename=IpdPrescriptionVsDispensedExcel.xls");
	    		     out = response.getOutputStream();
		    		 wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			

			private ActionForward opdDispndDetailedReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
			    	
		    		     ArrayList list    = dao.searchOPDDeatiledDispensedReport( fromDate, toDate);
		    		     
		    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateopdDispndDetailedReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=OpdDispensedDetailedReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward ipdDispndReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
			    	
	    		     ArrayList list    = dao.searchIPDDispensedReport(fromDate,toDate);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateipdDispndReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=IpdDispensedReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward opdDispndReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
			    	
	    		     ArrayList list    = dao.searchOPDDispensedReport(fromDate,toDate);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateopdDispndReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=OpdDispensedReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward NonMovableStockReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	
				Integer nDays                               =  (int) 0.0;
				String storeId			                    =  "";
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
			    	if(request.getParameter("grnStoreId") !=null && !request.getParameter("grnStoreId").equals("")){
			    		
			    		storeId		=	request.getParameter("grnStoreId");
			    	}
			    	if(request.getParameter("nDays") !=null && !request.getParameter("nDays").equals("")){
			    		request.getParameter("nDays");
			    	}
			    	
		    		     
	    		     ArrayList list    = dao.getNonMovableStockReportExcel(nDays, storeId);
	    		     
	    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateNonMovableStockReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=NonMovableStockReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward ipdRetailReturnsDrugReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    	
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
			    	
		    		     ArrayList list    = dao.getipdRetailReturnsDrugReportExcel( fromDate, toDate);
		    		     
		    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateipdRetailReturnsDrugReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=IpdRetailReturnsDrugReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward opdRetailReturnsDrugReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
			    	
		    		     ArrayList list    = dao.getopdRetailReturnsDrugReportExcel( fromDate, toDate);
		    		     
		    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateopdRetailReturnsDrugReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=OpdRetailReturnsDrugReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward ipdDispndDetailedReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
			    	
		    		     ArrayList list    = dao.getipdDispndDetailedReportExcel( fromDate, toDate);
		    		     
		    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateipdDispndDetailedReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=IpdDispensedDetailedReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward retailSalesReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException {
		    	
		    	
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		
			    	
		    		     ArrayList list    = dao.getretailSalesReportExcel( fromDate, toDate);
		    		     
		    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateretailSalesReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=RetailSalesReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			private ActionForward ItemWiseGoodsIssueReportExcel(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response)throws IOException, ServletException 
			{
		    	
				String storeId			                    =  "";
				String materialServiceId			        =  "";
		    	ServletOutputStream out                     = null;
		    	Workbook wb				                    = null;
		    	try{
		    		
		    		String fromDate1				        =	"";
		    		String toDate1					        =	"";
		    	    Date fromDate					        =	null;
		    		Date toDate						        =	null;
		    		
		    		
		    		if(request.getParameter("fromDate")!=null){
		    			fromDate1		=	request.getParameter("fromDate");
		    		}
		    		if(request.getParameter("toDate")!=null){
		    			toDate1			=	request.getParameter("toDate");
		    		}
		    		if(fromDate1 != null && !fromDate1.equals("")) {
		    			fromDate			=	util.convertStringToDateFormat(fromDate1);
		    		}
		    		if(toDate1 != null && !toDate1.equals("")) {
		    			toDate				=	util.convertStringToDateFormat(toDate1);
		    		}
		    		if(request.getParameter("storeId")!=null && !request.getParameter("storeId").equals("")){
						storeId		=	request.getParameter("storeId");
					}else{
						storeId = "";
					}
		    		if(request.getParameter("materialId")!=null && !request.getParameter("materialId").equals("")){
						materialServiceId		=	request.getParameter("materialId");
					}
			    	
		    		     
		    		     ArrayList list    = dao.getItemWiseGoodsIssueReportExcel( fromDate, toDate, storeId, materialServiceId);
		    		    
		    		     ExcellCreator creteExcell=new ExcellCreator();
		    		     
		    		wb=creteExcell.generateItemWiseGoodsIssueReportExcel(list,request);
		    		
		    		response.setHeader("Content-Disposition","attachment;filename=ItemWiseGoodsIssueReportExcel.xls");
		    		
		    		out = response.getOutputStream();
		    		wb.write(out);
		    		
		    	}catch(Exception e){
		    		util.printStackTraceMessage(e);
		    		log.error(e);
		    	}
		    	finally{
		    		out.flush();
		    		out.close();
		    	}
		    	return mapping.findForward(null);
		}

			public enum ReportCategory {
				
				PharmacySaleReport,
				ItemWiseGoodsIssueReport,
				retailSalesReport,
				ipdDispndDetailedReport,
				opdRetailReturnsDrugReport,
				ipdRetailReturnsDrugReport,
				NonMovableStockReport,
				opdDispndReport,
				ipdDispndReport,
				opdDispndDetailedReport,
				opdPrescVsDisp,
				ipdPrescVsDisp,
				opdDrugsPending,
				ipdDrugsPending,
				opdDiscountSalesReport,
				retailDiscountSalesReport,
				retailPrescriptionReport,
				opdRetailReturnsBillReport,
				MaterialExpiryReport,
				GRNReport,
				GRNReportWithGst,
				StockLedgerReport,
				ProductInwardOutwardReport,
				GrnReturnReport,
				GRNSummaryReport,
				GeneralOrderSalesReport,
				FastMovableItemReport
				
				
			}
				
			
			 private ActionForward PharmacySaleReportExcel(ActionMapping mapping, ActionForm form, HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException
				 {            
						String storeId			                    =  "";
						String materialServiceId			        =  "";
				    	ServletOutputStream out                     = null;
				    	Workbook wb				                    = null;
				    	try{
				    		
				    		String fromDate1				        =	"";
				    		String toDate1					        =	"";
				    	    Date fromDate					        =	null;
				    		Date toDate						        =	null;
				    		
				    		if(request.getParameter("fromDate")!=null){
				    			fromDate1		=	request.getParameter("fromDate");
				    		}
				    		if(request.getParameter("toDate")!=null){
				    			toDate1			=	request.getParameter("toDate");
				    		}
				    		if(fromDate1 != null && !fromDate1.equals("")) {
				    			fromDate			=	util.convertStringToDateFormat(fromDate1);
				    		}
				    		if(toDate1 != null && !toDate1.equals("")) {
				    			toDate				=	util.convertStringToDateFormat(toDate1);
				    		}
				    		
			    		     ArrayList list    = dao.searchPharmacySaleReport( fromDate, toDate, storeId, materialServiceId);
			    		     
			    		     ExcellCreator creteExcell=new ExcellCreator();
			    		     
				    		wb=creteExcell.generatePharmacySaleReportExcel(list,request);
				    		
				    		response.setHeader("Content-Disposition","attachment;filename=PharmacySaleReportExcel.xls");
				    		
				    		out = response.getOutputStream();
				    		wb.write(out);
				    		
				    	}catch(Exception e){
				    		util.printStackTraceMessage(e);
				    		log.error(e);
				    	}
				    	finally{
				    		out.flush();
				    		out.close();
				    	}
				    	return mapping.findForward(null);
				}
}
