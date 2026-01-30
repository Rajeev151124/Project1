<%@ page import="javax.imageio.spi.ServiceRegistry"%>
<%@ page import="org.apache.struts.Globals"%>
<%@ page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="com.cgsl.neura.utility.TimeDiff"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.HistoReportBean"%>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<head>
	<script type="text/javascript" src="js/validations.js"></script>
	<script type="text/javascript" src="js/ajax.js"></script>	
	<script type="text/javascript" src="js/pdfmake.js"></script>
	<script type="text/javascript"src="js/vfs_fonts.js"></script>
	<script type="text/javascript"src="js/generic.js"></script>
	
	<style>.hide{visibility: hidden}</style>
<script>

<%	ArrayList list	=	null;
	TokenProcessor tp		  =	TokenProcessor.getInstance();
	Utility util 			  = Utility.getInstance();
	SimpleDateFormat sdf	  =	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	  =	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDate  =	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfDate1 =	new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
	SimpleDateFormat sdfDate2 =	new SimpleDateFormat("dd-MM-yyyy");
		tp.saveToken(request);
		Integer loginUserId	= 0;
		HttpSession userSession	=	request.getSession(false);
		if(userSession.getAttribute("LoginDetails") != null) {
			userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
			loginUserId = userForm.getUserId();
		}
		   HttpSession	session1   =	request.getSession(false);
		   String userName		   =	session1.getAttribute("LoginUser").toString();
			
	       ArrayList HospitalBusinessReportList = null;
	       ArrayList DeptWiseDiagnstAmtCountReportList = null;
	       ArrayList OPDDoctorWiseCollectionReportList = null;
	       ArrayList InhouseDoctorEarningReportList = null;
	       ArrayList OPDDeptWiseDoctorCollectionReportList = null;
	       ArrayList OPDSalesReportList = null;
		   ArrayList IPDBusinessReportList=null;
		   ArrayList DepartmentWiseDoctorWisepatientCountReportList=null;
		   ArrayList DoctorWiseIntensiveReportList=null;
		   ArrayList DeptWiseDoctorBusinessList=null;
		   ArrayList DailyMISReportList = null;
		   ArrayList DepartmentWiseBusinessForIPDList = null;
		   ArrayList DoctorWiseCurrentInPatientList   = null;
		    ArrayList IpdReportList   = null;
			ArrayList DeptPendingList   = null;
			ArrayList OpdDiagnosisFinalReportList = null;
			
			ArrayList DailysisReportList = null;
			ArrayList DoctorWiseInvestigationList = null;   
			ArrayList DoctorPerformanceReportList = null;
			ArrayList DailySalesreportList = null;
			ArrayList MonthlyMISReportList = null;
			
			
			
			
			
				  
	       if(request.getAttribute("OPDBusinessReport")!=null){
	    	   HospitalBusinessReportList = (ArrayList)request.getAttribute("OPDBusinessReport");  
			   
		    }
	       if(request.getAttribute("DeptWiseDiagnstAmtCountReport")!=null){
	    	   DeptWiseDiagnstAmtCountReportList = (ArrayList)request.getAttribute("DeptWiseDiagnstAmtCountReport");  
			   
		    }
	       if(request.getAttribute("OPDDoctorWiseCollectionReport")!=null){
	    	   OPDDoctorWiseCollectionReportList =(ArrayList)request.getAttribute("OPDDoctorWiseCollectionReport");
	       }
	       if(request.getAttribute("InhouseDoctorEarningReport")!=null){
	    	   InhouseDoctorEarningReportList =(ArrayList)request.getAttribute("InhouseDoctorEarningReport");
	       }
	       if(request.getAttribute("OPDDeptWiseDoctorCollectionReport")!=null){
	    	   OPDDeptWiseDoctorCollectionReportList =(ArrayList)request.getAttribute("OPDDeptWiseDoctorCollectionReport");
	       }
	       if(request.getAttribute("OPDSalesReport")!=null){
	    	   OPDSalesReportList =(ArrayList)request.getAttribute("OPDSalesReport");
	       }
		    if(request.getAttribute("IPDBusinessReport")!=null){
	    	   IPDBusinessReportList =(ArrayList)request.getAttribute("IPDBusinessReport");
	       }
		  if(request.getAttribute("DepartmentWiseDoctorWisepatientCountReport")!=null){
	    	   DepartmentWiseDoctorWisepatientCountReportList =(ArrayList)request.getAttribute("DepartmentWiseDoctorWisepatientCountReport");
	       }
		   if(request.getAttribute("DoctorWiseIntensiveReport")!=null){
	    	   DoctorWiseIntensiveReportList =(ArrayList)request.getAttribute("DoctorWiseIntensiveReport");
	       }
		   if(request.getAttribute("DeptWiseDoctorBusiness")!=null){
	    	   DeptWiseDoctorBusinessList =(ArrayList)request.getAttribute("DeptWiseDoctorBusiness");
	       }
		   if(request.getAttribute("DailyMISReport")!=null){
	    	   DailyMISReportList =(ArrayList)request.getAttribute("DailyMISReport");
	       }
		    if(request.getAttribute("DoctorWiseCurrentInPatient")!=null){
	    	   DoctorWiseCurrentInPatientList =(ArrayList)request.getAttribute("DoctorWiseCurrentInPatient");
	       }
		    if(request.getAttribute("IpdReport")!=null){
	    	   IpdReportList =(ArrayList)request.getAttribute("IpdReport");
	       }
		   if(request.getAttribute("DeptWisePendingList")!=null){
	    	   DeptPendingList =(ArrayList)request.getAttribute("DeptWisePendingList");
	       }
		   if(request.getAttribute("DepartmentWiseBusinessForIPD")!=null){
	    	   DepartmentWiseBusinessForIPDList =(ArrayList)request.getAttribute("DepartmentWiseBusinessForIPD");
	       }
		    if(request.getAttribute("OpdDiagnosisFinalReport")!=null){
	    	   OpdDiagnosisFinalReportList =(ArrayList)request.getAttribute("OpdDiagnosisFinalReport");
			   System.out.println("OpdDiagnosisFinalReportList"+OpdDiagnosisFinalReportList.size());
	       }
		   
		   
		   if(request.getAttribute("DailysisReport")!=null){
			 
	    	   DailysisReportList =(ArrayList)request.getAttribute("DailysisReport");
			  
	       }
	   
	      if(request.getAttribute("DoctorWiseInvestigationReport")!=null){
			  System.out.println("hari");
	    	  DoctorWiseInvestigationList =(ArrayList)request.getAttribute("DoctorWiseInvestigationReport");
       }
	      
	      
	      if(request.getAttribute("DoctorPerformanceReport")!=null){
	    	  DoctorPerformanceReportList =(ArrayList)request.getAttribute("DoctorPerformanceReport");
       }
	      
	      if(request.getAttribute("DailySalesreport")!=null){
	    	  DailySalesreportList =(ArrayList)request.getAttribute("DailySalesreport");
       }
	      
	      if(request.getAttribute("MonthlyMISReport")!=null){
	    	  MonthlyMISReportList =(ArrayList)request.getAttribute("MonthlyMISReport");
			  System.out.println("******&&&& Size*****"+MonthlyMISReportList.size());
       }
	   
	 %>

	 
	function set(target) {
		document.searchForm.dispatch.value	=	target;	
	}
	$(function() {
		$('#fromDate').datepicker({
			maxDate: new Date,
			dateFormat: 'dd/mm/yy',
			changeMonth: true,
			changeYear: true,
		});
		$('#toDate').datepicker({
			maxDate: new Date,
			dateFormat: 'dd/mm/yy',
			changeMonth: true,
			changeYear: true,
		});
	});
		   
		   
	function MM_openBrWindow(theURL,winName,features) { 	
		targetWin 			= 	window.open(theURL,winName,features);
		if(targetWin != null ) {
			targetWin.focus();
		}	
	}
			  
	$(document).ready(function () {
		
		$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
		var wind=""; 
		<%	Date fromDate			= null;
			Date toDate				= null;
			String reportCategory	= null;
			String fromTime		    = null;
			String toTime		    = null;
			String slotTime		    = "";
			if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
				fromDate	=	(Date)request.getAttribute("fromDate");%>
				document.getElementById('fromDate').value='<%=sdf.format(fromDate)%>';
				document.getElementById('frDate').value='<%=sdf1.format(fromDate)%>';
		<%	}
			if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
				toDate		=	(Date)request.getAttribute("toDate");%>
				document.getElementById('toDate').value='<%=sdf.format(toDate)%>';
				document.getElementById('tDate').value='<%=sdf1.format(toDate)%>';
				
				 <%	}if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
				reportCategory	=	(String)request.getAttribute("reportCategory");%>
				$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
				document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();	
		<%	}if(reportCategory!=null && reportCategory.equals("OPDBusinessReport")){%>
				OPDBusinessReport();
				document.getElementById('OPDBusinessReportTbl').style.display = "table";
		  <%}if(reportCategory!=null && reportCategory.equals("DeptWiseDiagnstAmtCountReport")){%>
				DeptWiseDiagnstAmtCountReport();
				document.getElementById('DeptWiseDiagnstAmtCountReportTbl').style.display = "table";
		  <%}if(reportCategory!=null && reportCategory.equals("OPDDoctorWiseCollectionReport")){%>
				OPDDoctorWiseCollectionReport();
				document.getElementById('OPDDoctorWiseCollectionReportTbl').style.display = "table";
		  <%}if(reportCategory!=null && reportCategory.equals("InhouseDoctorEarningReport")){%>
				InhouseDoctorEarningReport();
				document.getElementById('InhouseDoctorEarningReportTbl').style.display = "table";
		  <%}if(reportCategory!=null && reportCategory.equals("OPDDeptWiseDoctorCollectionReport")){%>
				OPDDeptWiseDoctorCollectionReport();
				document.getElementById('OPDDeptWiseDoctorCollectionReportTbl').style.display = "table";
		  <%}if(reportCategory!=null && reportCategory.equals("OPDSalesReport")){%>
				OPDSalesReport();
				document.getElementById('OPDSalesReportTbl').style.display = "table";
		<%  }if(reportCategory!=null && reportCategory.equals("IPDBusinessReport")){%>
				IPDBusinessReport();
				$("#pdf").hide();							
				document.getElementById('IPDBusinessReportTbl').style.display = "table";
		  <%}if(reportCategory!=null && reportCategory.equals("DepartmentWiseDoctorWisepatientCountReport")){%>
				DepartmentWiseDoctorWisepatientCount();												
				document.getElementById('DepartmentWiseDoctorWisepatientCountTbl').style.display = "table";
		  <%}if(reportCategory!=null && reportCategory.equals("DoctorWiseIntensiveReport")){%>
				DoctorWiseIntensiveReportCount();												
				document.getElementById('DoctorWiseIntensiveReportTbl').style.display = "table";
		<%	}if(reportCategory!=null && reportCategory.equals("DeptWiseDoctorBusiness")){%>
				DeptWiseDoctorBusiness();												
				document.getElementById('DeptWiseDoctorBusinessTbl').style.display = "table"; 
		<%	}if(reportCategory!=null && reportCategory.equals("DailyMISReport")){%>
				DailyMISReportFun();	
				toggleDateFields('DailyMISReport');
				document.getElementById('DailyMISReportTbl').style.display = "table"; 
			<%	}if(reportCategory!=null && reportCategory.equals("DoctorWiseCurrentInPatient")){%>		
				        DoctorWiseCurrentInPatientFun();
							toggleDateFields('DoctorWiseCurrentInPatient');
				document.getElementById('DoctorWiseCurrentInPatientTbl').style.display = "table"; 
				<%	}if(reportCategory!=null && reportCategory.equals("IpdReport")){%>	
				        IpdReportFun();	
				document.getElementById('IpdReportTbl').style.display = "table"; 
				<%	}if(reportCategory!=null && reportCategory.equals("DeptWisePendingList")){%>		
				        DeptWisePendingListFun();
							//toggleDateFields('DeptWisePendingList');
				document.getElementById('DeptWisePendingListTbl').style.display = "table"; 
		<%	}if(reportCategory!=null && reportCategory.equals("DepartmentWiseBusinessForIPD")){%>
				DepartmentWiseBusinessForIPDFun();												
				document.getElementById('DepartmentWiseBusinessForIPDTbl').style.display = "table"; 
		
		
		
		<%	}
		if(reportCategory!=null && reportCategory.equals("DailysisReport")){%>
				DailysisReportReportFun();												
				document.getElementById('DailysisReportTbl').style.display = "table"; 
		<%	}
	  if(reportCategory!=null && reportCategory.equals("DoctorwiseInvestigationReport")){ System.out.println("hari123");%>
	  DoctorWiseInvestigationReportFun();												
			document.getElementById('DoctorWiseInvestigationReportTbl').style.display = "table"; 
	<%	}
	
		
	  if(reportCategory!=null && reportCategory.equals("DoctorPerformanceReport")){%>
	  DoctorPerformanceReportFun();												
			document.getElementById('DoctorPerformanceReportTbl').style.display = "table"; 
	<%	}
	  
	  
	  if(reportCategory!=null && reportCategory.equals("DailySalesreport")){%>
	  DailySalesreportFun();												
			document.getElementById('DailySalesreportTbl').style.display = "table"; 
	<%	}
	  
	  
	  if(reportCategory!=null && reportCategory.equals("MonthlyMISReport")){%>
	  MonthlyMISReportFun();												
			document.getElementById('MonthlyMISReportTbl').style.display = "table"; 
	<%	}
	  
		
		
		
		
		 if(reportCategory!=null && reportCategory.equals("OpdDiagnosisFinalReport")){%>
	  OpdDiagnosisFinalReportFun();												
			document.getElementById('OpdDiagnosisFinalReportTbl').style.display = "table"; 
	<%	}
		
		
		%>
						     
	});	
	
	
	function DeptWisePendingListFun(){
		str = 'Department Wise Pending List';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DeptWisePendingListTbl','<%=userName%>');
		});
		$("#DeptWisePendingListTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  On Date  "
							+ document.getElementById('frDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sNo" },
										{ "sName": "doctorname" },
										{ "sName": "patientid" },
										{ "sName": "patientname" },
										{ "sName": "age" },
										{ "sName": "admitdate" },
										{ "sName": "patienttype" },
										{ "sName": "episodeid" },
										{ "sName": "ward" },	
										{ "sName": "bed" },
										{ "sName": "department" }
									
									 ]
					});
	}
	
	function IpdReportFun(){
		str = 'Ipd Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#IpdReportTbl','<%=userName%>');
		});
		$("#IpdReportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  On Date  "
							+ document.getElementById('frDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sNo" },
										{ "sName": "doctorname" },
										{ "sName": "patientid" },
										{ "sName": "patientname" },
										{ "sName": "age" },
										{ "sName": "admitdate" },
										{ "sName": "patienttype" },
										{ "sName": "episodeid" },
										{ "sName": "ward" },	
										{ "sName": "bed" },
										{ "sName": "department" },
										{ "sName": "address" },	
										{ "sName": "phonenum" }	,
										{ "sName": "sNo" },
										{ "sName": "doctorname" },
										{ "sName": "patientid" },
										{ "sName": "patientname" },
										{ "sName": "age" },
										{ "sName": "admitdate" },
										{ "sName": "patienttype" },
										{ "sName": "patienttype" },
										{ "sName": "patienttype" }
									 ]
					});
	}
	
		function DoctorWiseCurrentInPatientFun(){
		str = 'Doctor Wise Current InPatient';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ',''+ document.getElementById('frDate').value,'#DoctorWiseCurrentInPatientTbl','<%=userName%>');
		});
		$("#DoctorWiseCurrentInPatientTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  On Date  "
							+ document.getElementById('frDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sNo" },
										{ "sName": "doctorname" },
										{ "sName": "patientid" },
										{ "sName": "patientname" },
										{ "sName": "age" },
										{ "sName": "admitdate" },
										{ "sName": "patienttype" },
										{ "sName": "episodeid" },
										{ "sName": "ward" },	
										{ "sName": "bed" },
										{ "sName": "department" },
										{ "sName": "address" },	
										{ "sName": "phonenum" }	
									 ]
					});
	}
	
	
	function DailyMISReportFun(){
		str = 'Daily MIS Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','On : '+ document.getElementById('frDate').value,'#DailyMISReportTbl','<%=userName%>');
		});
		$("#DailyMISReportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  On Date  "
							+ document.getElementById('frDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sNo" },
										{ "sName": "desc" },
										{ "sName": "amount" }	
									 ]
					});
	}
	function DeptWiseDoctorBusiness(){
		str = 'Department Wise Doctors Business WithOut Payer';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DepartmentWiseDoctorWisepatientCountTbl','<%=userName%>');
		});
		$("#DeptWiseDoctorBusinessTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('frDate').value
							+ "  To Date  "
							+ document.getElementById('tDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sno" },
										{ "sName": "Dept name" },
										{ "sName": "Doct Name" },
										{ "sName": "patient type" },
										{ "sName": "episode type" },
										{ "sName": "total Business" }	
									 ]
					});
	}
	
	function DoctorWiseIntensiveReportCount(){
		str = 'DoctorWiseIntensiveReport';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DoctorWiseIntensiveReportTbl','<%=userName%>');
		});
		$("#DoctorWiseIntensiveReportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('frDate').value
							+ "  To Date  "
							+ document.getElementById('tDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sno" },
										{ "sName": "Dept Name" },
										{ "sName": "Doct Name" },
										{ "sName": "Other Referal" },
										{ "sName": "Gp Referal" },
										{ "sName": "Patient Type" },
										{ "sName": "Patient Id" },
										{ "sName": "episode Id" },	
										{ "sName": "Patient Name" },	
										{ "sName": "Gender" },	
										{ "sName": "age" },	
										{ "sName": "Diascharge date" },	
										{ "sName": "Total Bill Amt " },	
										{ "sName": "Patient Room Amt" },	
										{ "sName": "Patient Investment Amt" },	
										{ "sName": "Attending doctor Bed Per" },	
										{ "sName": "Attending doctor Invs Per" },
										{ "sName": "Other Referal Bed Per" },
										{ "sName": "Other Referal Invs Per" },
										{ "sName": "GP Referal Bed Per" },
										{ "sName": "GP Referal Invs Per" },
										{ "sName": "Attending Disc Total  Amt" },
										{ "sName": "Other Disc Total  Amt" },
										{ "sName": "Gp Disc Total  Amt" },
										{ "sName": "Payer" }
									 ]
					});
	}
	
	function DepartmentWiseDoctorWisepatientCount(){
		str = 'Department Wise Doctor Wise patient Count';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DepartmentWiseDoctorWisepatientCountTbl','<%=userName%>');
		});
		$("#DepartmentWiseDoctorWisepatientCountTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('frDate').value
							+ "  To Date  "
							+ document.getElementById('tDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sno" },
										{ "sName": "Dept name" },
										{ "sName": "Doct Name" },
										{ "sName": "patient type" },
										{ "sName": "company name" },
										{ "sName": "Opd count" },
										{ "sName": "ipd count" }	
									 ]
					});
	}
	
	function OPDBusinessReport(){
		str = 'Hospital Business Reports';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#OPDBusinessReportTbl','<%=userName%>');
		});
		$("#OPDBusinessReportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('frDate').value
							+ "  To Date  "
							+ document.getElementById('tDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sno" },
										{ "sName": "Card Renewal Amt" },
										{ "sName": "Registration Amt" },
										{ "sName": "OtherBills" },
										{ "sName": "Registration Total Amt" },
										{ "sName": "Investigation Done" },
										{ "sName": "Investgation Cancel" },
										{ "sName": "Discount On Investgation" },
										{ "sName": "Investgation Total Amt" },
										{ "sName": "Doctor Fee" },
										{ "sName": "Total Amt" },
										{ "sName": "pharmacy_amt" }
									]
					});
	}
	function OPDDeptWiseDoctorCollectionReport(){
		str = 'OPD DEPARTMENT WISE DOCTOR COLLECTION REPORT';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#OPDDeptWiseDoctorCollectionReportTbl','<%=userName%>');
		});
		$("#OPDDeptWiseDoctorCollectionReportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('frDate').value
							+ "  To Date  "
							+ document.getElementById('tDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sno" },
										{ "sName": "Doctor Name" },
										{ "sName": "Patient count New " },
										{ "sName": "Doctor Visit New" },
										{ "sName": "Opd Fees new" },
										{ "sName": "Total Investigation New" },
										{ "sName": "Patient count Old" },
										{ "sName": "Doctor Visit Old" },
										{ "sName": "Opd Fees old" },
										{ "sName": "Total Investigation Old" },
										{ "sName": "Total Amount" }
										
										
									 ]
					});
	}

	function DeptWiseDiagnstAmtCountReport(){
		str = 'DEPARTMENT WISE DIAGNOSTIC AMOUNT & COUNT REPORT';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DeptWiseDiagnstAmtCountReportTbl','<%=userName%>');
		});
		$("#DeptWiseDiagnstAmtCountReportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('frDate').value
							+ "  To Date  "
							+ document.getElementById('tDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	
										{ "sName": "S.No" },
										{ "sName": "Department" },
										{ "sName": "Opd Total Amount" },
										{ "sName": "Opd Count" },
										{ "sName": "Ipd total Amount" },
										{ "sName": "Ipd Count" },
										{ "sName": "Total Amount" },
										{ "sName": "Total count" }										
										
									 ]
					});
	}
	
	function OPDDoctorWiseCollectionReport(){
		str = 'OPD DOCTOR WISE COLLECTION REPORT';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#OPDDoctorWiseCollectionReportTbl','<%=userName%>');
		});
		$("#OPDDoctorWiseCollectionReportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('frDate').value
							+ "  To Date  "
							+ document.getElementById('tDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	
										{ "sName": "S.No" },
										{ "sName": "Doctor Name" },
										{ "sName": "Patient Count" },
										{ "sName": "Doctor Fees" },
										{ "sName": "Discount" },
										{ "sName": "Refund" },	
										{ "sName": "Total Amount" }							
										
									 ]
					});
	}
	function InhouseDoctorEarningReport(){
		str = 'INHOUSE DOCTOR EARNING REPORT';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#InhouseDoctorEarningReportTbl','<%=userName%>');
		});
		$("#InhouseDoctorEarningReportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('frDate').value
							+ "  To Date  "
							+ document.getElementById('tDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	
										{ "sName": "S.No" },
										{ "sName": "Doctor" },
										{ "sName": "Amount" }								
										
									 ]
					});
	}
	function OPDSalesReport(){
		str = 'OPD SALES REPORT';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#OPDSalesReportTbl','<%=userName%>');
		});
		$("#OPDSalesReportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('frDate').value
							+ "  To Date  "
							+ document.getElementById('tDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	
										{ "sName": "S.No" },
										{ "sName": "Doctor" },
										{ "sName": "Amount" }								
										
									 ]
					});
	}
	function IPDBusinessReport(){
		str = 'IPD Businesss Reports';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#IPDBusinessReportTbl','<%=userName%>');
		});
		$("#IPDBusinessReportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('frDate').value
							+ "  To Date  "
							+ document.getElementById('tDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [									
										{ "sName": "sno" },										
										{ "sName": "v_beds_total_amt" },										
										{ "sName": "v_other_expns" },										
										{ "sName": "v_bd_othr_exp" },										
										{ "sName": "v_consu_issue" },										
										{ "sName": "v_consu_return" },										
										{ "sName": "v_consu_tot" },                                        
										{ "sName": "v_ot_charge" },										
										{ "sName": "v_ot_med_issu" },										
										{ "sName": "v_ot_med_return" },										
										{ "sName": "v_ot_med_tot" },										
										{ "sName": "v_ot_con_issu" },										
										{ "sName": "v_ot_con_return" },                                        
										{ "sName": "v_ot_cons_tot" },										
										{ "sName": "v_ot_other_expn" },										
										{ "sName": "v_ot_chrg_med_cons_othrexp" },										
										{ "sName": "v_bd_exp_cons_ot_total" },										
										{ "sName": "v_investigation_done" },										
										{ "sName": "v_investigation_cancel" },										
										{ "sName": "v_inves_tot" },
										{ "sName": "v_pharmacy_issue" },
										{ "sName": "v_pharmacy_return" },
                                        { "sName": "v_pharmacy_tot" },
										{ "sName": "v_inves_phar_total" },
										{ "sName": "v_tot_ind_bus_wit_out_doc" },
										{ "sName": "v_doc_fee" },
										{ "sName": "v_surg_fee" },
										{ "sName": "v_ans_fee" },
                                        { "sName": "v_doc_sur_ans_fee_tot" },
										{ "sName": "v_refund_amt" },
										{ "sName": "v_discount_amt" },
										{ "sName": "v_refun_dis_total" },
										{ "sName": "v_indoor_busi" }

									 ]
					});
	}
	function DepartmentWiseBusinessForIPDFun(){
		str = 'Department Wise Business For IPD';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DepartmentWiseBusinessForIPDTbl','<%=userName%>');
		});
		$("#DepartmentWiseBusinessForIPDTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('frDate').value
							+ "  To Date  "
							+ document.getElementById('tDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sno" },
										{ "sName": "Department" },
										{ "sName": "patientRooms" },
										{ "sName": "doctorFee" },
										{ "sName": "Investigation Done" },
										{ "sName": "pharmacy" },
										{ "sName": "consumables" },
										{ "sName": "otFee" },
										{ "sName": "SurgeonFee" },
										{ "sName": "anaesthetistFee" },
										{ "sName": "otOperatives" },
										{ "sName": "wardExpences" },
										{ "sName": "otherExpences" }
									]
					});
	}
	
	function OpdDiagnosisFinalReportFun(){
		//alert("gopi");
			str = 'Opd Diagnosis Final Report';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#OpdDiagnosisFinalReportTbl','<%=userName%>');
			});
			$("#OpdDiagnosisFinalReportTbl").dataTable( {
			
				"oTableTools" : {
					"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons" : [ {
						"sExtends" : "xls",
						"sTitle" : str.toUpperCase()
								+ "  From Date  "
								+ document.getElementById('frDate').value
								+ "  To Date  "
								+ document.getElementById('tDate').value,
						"bShowAll" : false
					} ]
				},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{ "sName": "sno" },
											{ "sName": "Department" },
											{ "sName": "patientRooms" },
											{ "sName": "doctorFee" },
											{ "sName": "Investigation Done" },
											{ "sName": "pharmacy" },
											{ "sName": "consumables" },
											{ "sName": "otFee" },
											{ "sName": "SurgeonFee" },
											{ "sName": "anaesthetistFee" },
											{ "sName": "otOperatives" },
											{ "sName": "wardExpences" },
											{ "sName": "otherExpences" },	
											{ "sName": "SurgeonFee" },
											{ "sName": "anaesthetistFee" },
											{ "sName": "otOperatives" },
											{ "sName": "wardExpences" },
											{ "sName": "otherExpences" ,
												} ],
							"fnFooterCallback" : function(nRow, aaData, iStart,
									iEnd, aiDisplay) {
								var row = aiDisplay.toString().split(",");
								var billAmountTotalSum = 0;
								var discoutTotalSum = 0;
								var cancelledAmoutTotalSum = 0;
								var netAmountTotalSum = 0;
								var netAmountTotalSum1 = 0;
								if (row.length >= 1 && aiDisplay.toString() != "") {
									for ( var i = 0; i < row.length; i++) {
										billAmountTotalSum += aaData[row[i]][10] * 1;
										discoutTotalSum += aaData[row[i]][11] * 1;
										cancelledAmoutTotalSum += aaData[row[i]][12] * 1;
										netAmountTotalSum += aaData[row[i]][13] * 1;
										netAmountTotalSum1 += aaData[row[i]][14] * 1;
										
									}
									document.getElementById("totalbill").innerHTML = billAmountTotalSum
											.toFixed(2);
									document.getElementById("discountamount").innerHTML = discoutTotalSum
											.toFixed(2);
									document.getElementById("paidAmount").innerHTML = cancelledAmoutTotalSum
											.toFixed(2);
									document.getElementById("netbillamount").innerHTML = netAmountTotalSum
											.toFixed(2);
											
									document.getElementById("dueamount").innerHTML = netAmountTotalSum1
											.toFixed(2);
								}
							}
						});
	}
	
	
	//hari 
	
	function DailysisReportReportFun(){
		str = 'Dailysis Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DailysisReportTbl','<%=userName%>');
		});
		$("#DailysisReportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  On Date  "
							+ document.getElementById('frDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sNo" },
										{ "sName": "doctorname" },
										{ "sName": "patientid" },
										{ "sName": "patientname" },
										{ "sName": "age" },
										{ "sName": "admitdate" },
										{ "sName": "patienttype" },
										{ "sName": "episodeid" },
										{ "sName": "ward" },	
										{ "sName": "bed" },
										{ "sName": "department" }
									
									 ]
					});
	}
	
	
	
	function DoctorWiseInvestigationReportFun(){
		str = 'Doctor wise Investigation Report';
		$("#pdf").live('click',function()
		{

			generatePDF(false,str+' ','On : '+ document.getElementById('frDate').value,'#DoctorWiseInvestigationReportTbl','<%=userName%>');
		});
		$("#DoctorWiseInvestigationReportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  On Date  "
							+ document.getElementById('frDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sNo" },
										{ "sName": "desc" },
										{ "sName": "amount" },
										{ "sName": "amount" },
										{ "sName": "amount" }	
										//{ "sName": "amount" }	
									 ]
					});
	}
	
	
	
	function DoctorPerformanceReportFun(){
		str = 'Doctor Performance Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ',''+ document.getElementById('frDate').value,'#DoctorPerformanceReportTbl','<%=userName%>');
		});
		$("#DoctorPerformanceReportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  On Date  "
							+ document.getElementById('frDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sNo" },
										{ "sName": "doctorname" },
										{ "sName": "patientid" },
										{ "sName": "patientname" },
										{ "sName": "age" },
										{ "sName": "admitdate" },
										{ "sName": "patienttype" },
										{ "sName": "episodeid" },
										{ "sName": "ward" },	
										{ "sName": "bed" },
										{ "sName": "department" },
										{ "sName": "address" },	
										{ "sName": "phonenum" },	
										
										{ "sName": "phonenum" }	
									 ]
					});
	}
	
	
	function DailySalesreportFun(){
		str = 'Daily Sale Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','On : '+ document.getElementById('frDate').value,'#DailySalesreportTbl','<%=userName%>');
		});
		$("#DailySalesreportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  On Date  "
							+ document.getElementById('frDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sNo" },
										{ "sName": "desc" },
										{ "sName": "amount" }	
									 ]
					});
	}
	
	
	
	
	function MonthlyMISReportFun(){
		str = 'Monthly MIS Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyMISReportTbl','<%=userName%>');
		});
		$("#MonthlyMISReportTbl").dataTable( {
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : str.toUpperCase()
							+ "  From Date  "
							+ document.getElementById('frDate').value
							+ "  To Date  "
							+ document.getElementById('tDate').value,
					"bShowAll" : false
				} ]
			},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sno" },
										{ "sName": "Department" },
										{ "sName": "patientRooms" },
										{ "sName": "doctorFee" },
										{ "sName": "Investigation Done" },
										{ "sName": "pharmacy" },
										{ "sName": "consumables" },
										{ "sName": "otFee" },
										{ "sName": "SurgeonFee" },
										{ "sName": "anaesthetistFee" },
										{ "sName": "otOperatives" },
										{ "sName": "wardExpences" },
										{ "sName": "otherExpences" },	
										{ "sName": "SurgeonFee" },
										{ "sName": "anaesthetistFee" },
										{ "sName": "otOperatives" },										
									]
					});
	}
	
	function printFile(reportCategory){
		 wind = window.open("Prints/rpt"+reportCategory+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		 wind.window.focus();
	}
	function closeWin(){
			if(wind && wind.open() && !wind.closed)wind.close();
	}
	function toggleDateFields(value){
		//alert(value);
	switch(value) {
    case "DailyMISReport":
						$('#fromDate').show();
						$("#fromDateLbl").html("Date <span class=mandatory>*</span>");
						$('#toDateLbl').hide();	
						$('#toDate').hide();
						$("#fromDateLbl").show();
						break;
    case "DoctorWiseCurrentInPatient":
						$('#fromDateLbl').hide();
						$('#toDateLbl').hide();					
						$('#fromDate').hide();
						$('#toDate').hide();					
						//$('#frmDt').hide();
						//$('#toDte').hide();
						break;
	 /*  case "DeptWisePendingList":
						$('#fromDateLbl').hide();
						$('#toDateLbl').hide();					
						$('#fromDate').hide();
						$('#toDate').hide();					
						//$('#frmDt').hide();
						//$('#toDte').hide();
						break; */
				
    default:
						$('#toDateLbl').show();	
						$('#toDate').show();
						$('#fromDate').show();
						$("#fromDateLbl").html("From Date <span class=mandatory>*</span>");
						$("#fromDateLbl").show();
	} 
	 /*  if(value=="DailyMISReport"){
		  $('#toDateLbl').hide();
			$('#toDateTxt').hide();
	  $("#fromDateLbl").html("Date <span class=mandatory>*</span>");
		}else{       
			$('#toDateLbl').show();	
			$('#toDateTxt').show();
			$("#fromDateLbl").html("From Date <span class=mandatory>*</span>");
		} */
	}

	
	
	function exportToExcelFun(val) {
				if(val=="DailyMISReport"){
						$j('#DailyMISReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="DailySalesreport"){
						$j('#DailySalesreportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				
				if(val=="DailysisReport"){
						$j('#DailysisReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="DepartmentWiseBusinessForIPD"){
						$j('#DepartmentWiseBusinessForIPDTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="DepartmentWiseDoctorWisepatientCountReport"){
						$j('#DepartmentWiseDoctorWisepatientCountTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="DeptWiseDiagnstAmtCountReport"){
						$j('#DeptWiseDiagnstAmtCountReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="DeptWiseDoctorBusiness"){
						$j('#DeptWiseDoctorBusinessTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				
				if(val=="DeptWisePendingList"){
						$j('#DeptWisePendingListTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="DoctorPerformanceReport"){
						$j('#DoctorPerformanceReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="DoctorWiseCurrentInPatient"){
						$j('#DoctorWiseCurrentInPatientTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="DoctorWiseIntensiveReport"){
						$j('#DoctorWiseIntensiveReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="DoctorwiseInvestigationReport"){
						$j('#DoctorWiseInvestigationReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="IPDBusinessReport"){
						$j('#IPDBusinessReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="InhouseDoctorEarningReport"){
						$j('#InhouseDoctorEarningReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="IpdReport"){
						$j('#IpdReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="MonthlyMISReport"){
						$j('#MonthlyMISReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="OPDBusinessReport"){
						$j('#OPDBusinessReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="OPDDeptWiseDoctorCollectionReport"){
						$j('#OPDDeptWiseDoctorCollectionReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="OPDDoctorWiseCollectionReport"){
						$j('#OPDDoctorWiseCollectionReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="OPDSalesReport"){
						$j('#OPDSalesReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				
				if(val=="OpdDiagnosisFinalReport"){
						$j('#OpdDiagnosisFinalReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val +  str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('frDate').value
									+ "  To Date  "
									+ document.getElementById('tDate').value+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
			}
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
</script>
</head>
<body>
	<div id="content">            
			<div id="wrapper_report" >
				<div style="" id="titletxt">
					<h3>Hospital Businesss Reports</h3>    
				</div>
				
			<form id="searchForm" name="searchForm" action="hospitalBussinessReportAction.do" method="post">
		
		<table>
								<tr>
									<td>Business Report Category<span class="mandatory">*</span></td>
									<td><select style="width:120px;background-color: #ECF6C3;" name="reportCategory" id="reportCategory" class="validate[required]" onchange="toggleDateFields(this.value);" >	
											<option value="">Select</option>
									<%		try {
												Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"HospitalBusiness");
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String id			=	""; 
												String desc			=	"";
												if(listOfIds != null) {
													int listOfIdsSize	=	listOfIds.size();
													for(int i=0;i<listOfIdsSize;i++) {
														id 			= 	listOfIds.get(i).toString();
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id.trim()%>"> <%=desc%></option>					 
									<%				}
												}ht.clear();
											}catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select>
									</td>
									<td id="fromDateLbl">From Date<span id="frmDt" class="mandatory">*</span></td>
									<td id="fromDateTxt">
										<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
										<input type="hidden" name="frDate" id="frDate"/>
									</td>
									<input type="hidden" name="frTime" id="frTime"/></td>
									<td id="toDateLbl">To Date<span  id="toDte" class="mandatory">*</span></td>
									<td id="toDateTxt">
										<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
										<input type="hidden" name="tDate" id="tDate"/>	
									</td>
									<input type="hidden" name="tDate" id="tDate"/>	</td>
									<input type="hidden" name="tTime" id="tTime"/>	</td>
									
								</tr>
							</table>	
							<table width="100%">								
								<tr>
									<th class="tblFooters" align="right" colspan="2">
										<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('printHospitalBusinessReports')" />
										<input type="reset" id="reset" name="reset" value="Reset" />
										<input type="hidden" id="dispatch" name="dispatch" />
									</th>
								</tr>
							</table>
							<table>
								<tr align="center">
									<td><h3 id="rprtText"></h3></td>
								</tr>
							</table>
							<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
                        <input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun(document.getElementById('reportCategory').value)">							
	
							<div id="demo_jui">
					<table id="DepartmentWiseDoctorWisepatientCountTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Department</th>
								<th>Doctor Name</th>
								<th style="display:none">Patient Type</th>
								<th>Payer Name</th>
								<th>OPD Count</th>
								<th>IPD Count</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(reportCategory!=null && reportCategory.equals("DepartmentWiseDoctorWisepatientCountReport") && DepartmentWiseDoctorWisepatientCountReportList!=null && DepartmentWiseDoctorWisepatientCountReportList.size()>0){ 
							 int size=DepartmentWiseDoctorWisepatientCountReportList.size();

							for (int i = 0; i < size; i++){
								System.out.println("DepartmentWiseDoctorWisepatientCountReportList"+DepartmentWiseDoctorWisepatientCountReportList.size());
								Object[] bean	=	(Object[])DepartmentWiseDoctorWisepatientCountReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td  align="right"><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td  align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>								
										<td  align="right"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td  align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td style="display:none" align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td style="display:none"></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td  align="right"><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }%>
							</tr>
						  <%} %>
				      <%}%>	
					</tbody>
				</table>
				<%if(list!=null && list.size()>0)
					list.clear(); %>
					<table id="OPDBusinessReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th><th>Card Renewal Amt</th><th>Reg./Hos. Fees</th><th>OtherBills </th><th>Registration Total Amt</th><th> Investigation Done</th>
								<th>Investgation Cancel</th><th>Discount On Investgation</th><th>Investgation Total Amt</th><th>Doctor Fee</th><th>Pharmacy Amt</th><th> Total Amt</th>
							</tr>
						</thead>
						<tbody>
						<% if(reportCategory!=null && reportCategory.equals("OPDBusinessReport") && HospitalBusinessReportList!=null && HospitalBusinessReportList.size()>0){ 
							 int size=HospitalBusinessReportList.size();

							for (int i = 0; i < size; i++){
								//System.out.println("HospitalBusinessRep123ortList"+HospitalBusinessReportList.size());
								Object[] bean	=	(Object[])HospitalBusinessReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td td align="right"><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td td align="right"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td td align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td td align="right"><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>6 && bean[6]!=null){%> 
										<td td align="right"><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>7 && bean[7]!=null){%> 
									<td td align="right"><%=bean[7].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>8 && bean[8]!=null){%> 
									<td td align="right"><%=bean[8].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>9 && bean[9]!=null){%> 
										<td td align="right"><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>10 && bean[10]!=null){%> 
										<td td align="right"><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }%>
							</tr>
						  <%} %>
				      <%}%>	
					</tbody>
				</table>
				<%if(list!=null && list.size()>0)
					list.clear(); %>
					
					<table id="DeptWiseDiagnstAmtCountReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Department</th>
								<th>Opd Total Amount</th>
								<th>Opd Count</th>
								<th>Ipd Total Amount</th>
								<th>Ipd Count</th>
								<th>Total Amount</th>
								<th>Total Count</th>
							</tr>
						</thead>
						<tbody>
						<% if(reportCategory!=null && reportCategory.equals("DeptWiseDiagnstAmtCountReport") && DeptWiseDiagnstAmtCountReportList!=null && DeptWiseDiagnstAmtCountReportList.size()>0){ 
							 int size=DeptWiseDiagnstAmtCountReportList.size();

							for (int i = 0; i < size; i++){
								System.out.println("DeptWiseDiagnstAmtCountReport"+DeptWiseDiagnstAmtCountReportList.size());
								Object[] bean	=	(Object[])DeptWiseDiagnstAmtCountReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td ><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td td align="right"><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>6 && bean[6]!=null){%> 
										<td><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }%>
							</tr>
						  <%} %>
				      <%}%>	
					</tbody>
				</table>
				<%if(list!=null && list.size()>0)
					list.clear(); %>
					
					<table id="OPDDoctorWiseCollectionReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Doctor Name</th>
								<th>Patient Count</th>
								<th>Doctor Fees</th>
								<th>Discount </th>
								<th>Refund</th>
								<th>Total Amount</th>
							</tr>
						</thead>
						<tbody>
						<% if(reportCategory!=null && reportCategory.equals("OPDDoctorWiseCollectionReport") && OPDDoctorWiseCollectionReportList!=null && OPDDoctorWiseCollectionReportList.size()>0){ 
							 int size=OPDDoctorWiseCollectionReportList.size();

							for (int i = 0; i < size; i++){
								System.out.println("OPDDoctorWiseCollectionReportList"+OPDDoctorWiseCollectionReportList.size());
								Object[] bean	=	(Object[])OPDDoctorWiseCollectionReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td td align="right"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td td align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td td align="right"><%=bean[5].toString()%></td>
									<%	}else{%>
										<td></td>
							 	<%	}%>
							</tr>
						  <%} %>
				      <%}%>	
					</tbody>
				</table>
				<%if(list!=null && list.size()>0)
					list.clear(); %>
                 <table id="InhouseDoctorEarningReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Doctor</th>
								<th>Amount</th>
							</tr>
						</thead>
						<tbody>
						<% if(reportCategory!=null && reportCategory.equals("InhouseDoctorEarningReport") && InhouseDoctorEarningReportList!=null && InhouseDoctorEarningReportList.size()>0){ 
							 int size=InhouseDoctorEarningReportList.size();

							for (int i = 0; i < size; i++){
								System.out.println("InhouseDoctorEarningReportList"+InhouseDoctorEarningReportList.size());
								Object[] bean	=	(Object[])InhouseDoctorEarningReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}%>
							</tr>
						  <%} %>
				      <%}%>	
					</tbody>
				</table>
				<%if(list!=null && list.size()>0)
					list.clear(); %>
					
					<table id="OPDDeptWiseDoctorCollectionReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Doctor Name</th>
								<th>Patient Count New</th>
								<th>Doctor Visit New</th>
								<th>Opd Fees New</th>
								<th>Total Investigation Amt New </th>
								<th>Patient Count Old</th>
								<th>Doctor Visit Old</th>
								<th>Opd Fees Old</th>
								<th>Total Investigation Old</th>
								<th>Total Amount</th>
							</tr>
						</thead>
						<tbody>
						
						<% if(reportCategory!=null && reportCategory.equals("OPDDeptWiseDoctorCollectionReport") && OPDDeptWiseDoctorCollectionReportList!=null && OPDDeptWiseDoctorCollectionReportList.size()>0){ 
							 int size=OPDDeptWiseDoctorCollectionReportList.size();

							for (int i = 0; i < size; i++){
								System.out.println("OPDDeptWiseDoctorCollectionReportList"+OPDDeptWiseDoctorCollectionReportList.size());
								Object[] bean	=	(Object[])OPDDeptWiseDoctorCollectionReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{ %>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td td align="right"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td td align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td td align="right"><%=bean[5].toString()%></td>
									<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>6 && bean[6]!=null){%>
										<td td align="right"><%=bean[6].toString()%></td>
								<%	}else{ %>
										<td></td>
								<%	}if(bean.length>7 && bean[7]!=null){%> 
										<td td align="right"><%=bean[7].toString()%></td>
									<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>8 && bean[8]!=null){%> 
										<td td align="right"><%=bean[8].toString()%></td>
									<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>9 && bean[9]!=null){%> 
										<td td align="right"><%=bean[9].toString()%></td>
									<%	}else{%>
										<td></td>
							 	<%	}%>
							</tr>
						  <%} %>
				      <%}%>	
					</tbody>
				</table>
				<%if(list!=null && list.size()>0)
					list.clear(); %>
					
					<table id="OPDSalesReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Description</th>
								<th>Amount</th>
							</tr>
						</thead>
						<tbody>
						<% if(reportCategory!=null && reportCategory.equals("OPDSalesReport") && OPDSalesReportList!=null && OPDSalesReportList.size()>0){ 
							 int size=OPDSalesReportList.size();

							for (int i = 0; i < size; i++){
								System.out.println("OPDSalesReportList"+OPDSalesReportList.size());
								Object[] bean	=	(Object[])OPDSalesReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}%>
							</tr>
						  <%} %>
				      <%}%>	
					</tbody>
				</table>
				<%if(list!=null && list.size()>0)
					list.clear(); %>
				
					<table id="IPDBusinessReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>								
								<th>Bed Total Amount</th>	
								<th>Other Expences</th>	
								<th>Bed Other Expences</th>	
								<th>Consumable Issue</th>	
								<th>Consumable Return</th>	
								<th>Consumable Total</th>	
                                <th>OT Charge</th>	
                                <th>OT Medical Issue</th>	
								<th>OT Medical Return</th>	
								<th>OT Medical Total</th>	
								<th>OT Consumable Issue</th>	
								<th>OT Consumable Return</th>	
								<th>OT Consumable Total</th>	
								<th>OT Other Expences</th>	
								<th>OT medical Consumable Other Expences</th>	
								<th>Bed Expences Consumable OT Total</th>	
								<th>Investigation Done</th>	
								<th>Investigation Cancel</th>	
								<th>Investigation Total</th>	
								<th>Pharmacy Issue</th>	
								<th>Pharmacy Return</th>	
	                            <th>Pharmacy Total</th>	
	                            <th>Investigation Pharmacy Total</th>	
	                            <th>Total Business without Doc</th>	
	                            <th>Doctor Fee</th>	
	                            <th>Surgeon Fee</th>	
						        <th>Anesthesia Fee</th>	
	                            <th>Doctor Surgeon Anesthesia Fee Total</th>	
	                            <th>Refund Amount</th>	
	                            <th>Discount Amount</th>	
	                            <th>Refund Discount Total</th>	
	                            <th>Indoor Business</th>									
							</tr>
						</thead>
						<tbody>
						<% if(reportCategory!=null && reportCategory.equals("IPDBusinessReport") && IPDBusinessReportList!=null && IPDBusinessReportList.size()>0){ 
							 int size=IPDBusinessReportList.size();

							for (int i = 0; i < size; i++){
								System.out.println("IPDBusinessReportList"+IPDBusinessReportList.size());
								Object[] bean	=	(Object[])IPDBusinessReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>										
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>										
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>							 							
								<%	}if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>										
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>														
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4]%></td>
								<%	}else{%>
										<td></td>										
								<%	}if(bean.length>5 && bean[5]!=null){%>
										<td td align="right"><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>							 							
								<%	}if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6]%></td>
								<%	}else{%>
										<td></td>										
								<%	}if(bean.length>7 && bean[7]!=null){%>
										<td td align="right"><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>							 								
								<%	}if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8]%></td>
								<%	}else{%>
										<td></td>										
								<%	}if(bean.length>9 && bean[9]!=null){%>
										<td td align="right"><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>10 && bean[10]!=null){%>
										<td><%=bean[10]%></td>
								<%	}else{%>
										<td></td>										
								<%	}if(bean.length>11 && bean[11]!=null){%>
										<td td align="right"><%=bean[11].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>12 && bean[12]!=null){%>
										<td><%=bean[12]%></td>
								<%	}else{%>
										<td></td>	
								<%	}if(bean.length>13 && bean[13]!=null){%>
										<td td align="right"><%=bean[13].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>14 && bean[14]!=null){%>
										<td><%=bean[14]%></td>
								<%	}else{%>
										<td></td>										
								<%	}if(bean.length>15 && bean[15]!=null){%>
										<td td align="right"><%=bean[15].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>16 && bean[16]!=null){%>
										<td><%=bean[16]%></td>
								<%	}else{%>
										<td></td>	
								<%	}if(bean.length>17 && bean[17]!=null){%>
										<td td align="right"><%=bean[17].toString()%></td>
								<%	}else{%>
										<td></td>	
								<%	}if(bean.length>18 && bean[18]!=null){%>
										<td><%=bean[18]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>19 && bean[19]!=null){%>
										<td><%=bean[19]%></td>
								<%	}else{%>
										<td></td>										
								<%	}if(bean.length>20 && bean[20]!=null){%>
										<td td align="right"><%=bean[20].toString()%></td>
								<%	}else{%>
										<td></td>							 								
								<%	}if(bean.length>21 && bean[21]!=null){%>
										<td><%=bean[21]%></td>
								<%	}else{%>
										<td></td>										
								<%	}if(bean.length>22 && bean[22]!=null){%>
										<td td align="right"><%=bean[22].toString()%></td>
								<%	}else{%>
										<td></td>							 								
								<%	}if(bean.length>23 && bean[23]!=null){%>
										<td><%=bean[23]%></td>
								<%	}else{%>
										<td></td>										
								<%	}if(bean.length>24 && bean[24]!=null){%>
										<td td align="right"><%=bean[24].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>25 && bean[25]!=null){%>
										<td><%=bean[25]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>26 && bean[26]!=null){%>
										<td td align="right"><%=bean[26].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>27 && bean[27]!=null){%>
										<td><%=bean[27]%></td>
								<%	}else{%>
										<td></td>	
								<%	}if(bean.length>28 && bean[28]!=null){%>
										<td td align="right"><%=bean[28].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>29 && bean[29]!=null){%>
										<td><%=bean[29]%></td>
								<%	}else{%>
										<td></td>	
								<%	}if(bean.length>30 && bean[30]!=null){%>
										<td td align="right"><%=bean[30].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>31 && bean[31]!=null){%>
										<td td align="right"><%=bean[31].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%  }     %>						
															
							</tr>
						  <%} %>
				      <%}%>	
					</tbody>
				</table>
				<%if(list!=null && list.size()>0)
					list.clear(); %>	
				
				<table id="DoctorWiseIntensiveReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th><th>Department  Name</th><th>Doct Name</th><th>Other Referal</th><th>Gp Referal</th><th style="display:none">Patient Type</th><th>Patient Id</th><th>episode Id</th><th>Patient Name</th><th>Gender</th>
								<th>age</th><th>Diascharge date</th><th>Total Bill Amt</th><th>Patient Room Amt</th><th>Patient Investigation Amt</th><th>Attending doctor Bed Per</th>
								<th>Attending doctor Invs Per</th><th>Other Referal Bed Per</th><th>Other Referal Invs Per</th><th>GP Referal Bed Per</th><th>GP Referal Investigation Per</th><th>Attending Disc Total  Amt</th><th>Other Disc Total  Amt</th><th>Gp Disc Total  Amt</th><th>Payer</th>
							</tr>
						</thead>
						<tbody>
						<% if(reportCategory!=null && reportCategory.equals("DoctorWiseIntensiveReport") && DoctorWiseIntensiveReportList!=null && DoctorWiseIntensiveReportList.size()>0){ 
							 int size=DoctorWiseIntensiveReportList.size();

							for (int i = 0; i < size; i++){
								
								Object[] bean	=	(Object[])DoctorWiseIntensiveReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>2 && bean[2]!=null){%>
										<td td align="right"><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td td align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%>
										<td td align="right"><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>6 && bean[6]!=null){%>
										<td td align="right"><%=bean[6].toString()%></td>
								<%	}else{%>
								<td></td>
								<%	}if(bean.length>7 && bean[7]!=null){%>
									<td td align="right"><%=bean[7].toString()%></td>
								<%	}else{%>
									<td></td>
								<%	}if(bean.length>8 && bean[8]!=null){%>
										<td td align="right"><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>9 && bean[9]!=null){%>
										<td td align="right"><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>10 && bean[10]!=null){%>
										<td td align="right"><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>11 && bean[11]!=null){%>
										<td td align="right"><%=bean[11].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>12 && bean[12]!=null){%>
										<td td align="right"><%=bean[12].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>13 && bean[13]!=null){%>
										<td td align="right"><%=bean[13].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>14 && bean[14]!=null){%>
										<td td align="right"><%=bean[14].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>15 && bean[15]!=null){%>
										<td td align="right"><%=bean[15].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>16 && bean[16]!=null){%>
										<td td align="right"><%=bean[16].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>17 && bean[17]!=null){%>
										<td td align="right"><%=bean[17].toString()%></td>
								<%	}else{%>
									<td></td>
								<%	}if(bean.length>18 && bean[18]!=null){%>
										<td td align="right"><%=bean[18].toString()%></td>
								<%	}else{%>
									<td></td>
								<%	}if(bean.length>19 && bean[19]!=null){%>
										<td td align="right"><%=bean[19].toString()%></td>
								<%	}else{%>
									<td></td>
								<%	}if(bean.length>20 && bean[20]!=null){%>
										<td td align="right"><%=bean[20].toString()%></td>
								<%	}else{%>
									<td></td>
							 	<%	}if(bean.length>21 && bean[21]!=null){%>
										<td td align="right"><%=bean[21].toString()%></td>
								<%	}else{%>
									<td></td>
							 	<%	}if(bean.length>22 && bean[22]!=null){%>
										<td td align="right"><%=bean[22].toString()%></td>
								<%	}else{%>
									<td></td>
							 	
								<%	}if(bean.length>23 && bean[23]!=null){%>
										<td td align="right"><%=bean[23].toString()%></td>
								<%	}else{%>
									<td></td>
								
								
							 	<%	}%>
							</tr>
						<%	}%>
				     <%	}%>
					</tbody>
				</table>
				<%if(list!=null && list.size()>0)
					list.clear(); %>
				
				
				<table id="DeptWiseDoctorBusinessTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th><th>Department  Name</th><th>Doct Name</th><th style="display:none">Patient Type</th><th>Episode Type</th><th>Total Business</th>
							</tr>
						</thead>
						<tbody>
						<% if(reportCategory!=null && reportCategory.equals("DeptWiseDoctorBusiness") && DeptWiseDoctorBusinessList!=null && DeptWiseDoctorBusinessList.size()>0){ 
							 int size=DeptWiseDoctorBusinessList.size();

							for (int i = 0; i < size; i++){
								
								Object[] bean	=	(Object[])DeptWiseDoctorBusinessList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>2 && bean[2]!=null){%>
										<td  td align="right"><%=bean[2].toString()%></td>
								<%	}else{%>
										<td ></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td  td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td ></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td  style="display:none" td align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td style="display:none" ></td>
								<%	}%>
							</tr>
						<%	}%>
				     <%	}%>
					</tbody>
				</table>
				<%if(list!=null && list.size()>0)
					list.clear(); %>
				<table id="DailyMISReportTbl" style="display:none" class="display">
					<thead>
						<tr>
							<th>S.No</th>
							<th>Description</th>
							<th>Amount</th>
						</tr>
					</thead>
					<tbody>
				<% 	if(reportCategory!=null && reportCategory.equals("DailyMISReport") && DailyMISReportList!=null && DailyMISReportList.size()>0){ 
						int size=DailyMISReportList.size();
						
						for (int i = 0; i < size; i++){
							Object[] bean	=	(Object[])DailyMISReportList.get(i);
							
							
							if(bean!=null &&  bean.length>1 && bean[1]!=null && bean[1].toString().equals("")){%>
								<tr style="background-color:#7e7b7a">
								<td style="background-color:#7e7b7a"><%=i+1%></td>
						<%	}else{%>
								<tr><td><%=i+1%></td>
						<%	}
							if(bean.length>0 && bean[0]!=null){%>
									<td><%=bean[0]%></td>
							<%	}else{%>
									<td></td>
							<%	}if(bean.length>1 && bean[1]!=null){%>
									<td td align="right"><%=bean[1].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}%>
						</tr>
					  <%} %>
				  <%}%>	
					</tbody>
				</table>
				<table id="DepartmentWiseBusinessForIPDTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th><th>Department</th><th>Patient Rooms</th><th>Doctor Fee </th><th> Investigation Done</th>
								<th>Pharmacy</th><th>Consumables</th><th>OT Charges</th><th>Surgeon Fee</th><th>Anaesthetist Fee</th><th>OT Operatives</th><th>Ward Expences</th><th>Other Expences</th>
							</tr>
						</thead>
						<tbody>
					<% if(reportCategory!=null && reportCategory.equals("DepartmentWiseBusinessForIPD") && DepartmentWiseBusinessForIPDList!=null && DepartmentWiseBusinessForIPDList.size()>0){ 
							int size=DepartmentWiseBusinessForIPDList.size();
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])DepartmentWiseBusinessForIPDList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td td align="right"><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td td align="right"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td td align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td td align="right"><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>6 && bean[6]!=null){%> 
										<td td align="right"><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>7 && bean[7]!=null){%> 
									<td td align="right"><%=bean[7].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>8 && bean[8]!=null){%> 
									<td td align="right"><%=bean[8].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>9 && bean[9]!=null){%> 
										<td td align="right"><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>10 && bean[10]!=null){%> 
										<td td align="right"><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>11 && bean[11]!=null){%> 
										<td td align="right"><%=bean[11].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }%>
							</tr>
						  <%}
							DepartmentWiseBusinessForIPDList.clear();%>
				      <%}%>	
					</tbody>
				</table>
					
					<table id="DoctorWiseCurrentInPatientTbl" style="display:none" class="display">

						<thead>
							<tr>
								<th>Row</th><th>DOCTOR NAME/Patient ID</th><th>Patient Name  </th><th> Age </th>
								<th>Admit Date/Time</th><th>Patient Type</th><th>Episode ID </th><th>WARD</th><th>Bed No</th><th>Department</th><th>Address</th><th>Phone NO</th><th>Payer Name</th>
							</tr>
						</thead>
						<tbody>
					<% if(reportCategory!=null && reportCategory.equals("DoctorWiseCurrentInPatient") && DoctorWiseCurrentInPatientList!=null && DoctorWiseCurrentInPatientList.size()>0){ 
							int size=DoctorWiseCurrentInPatientList.size();
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])DoctorWiseCurrentInPatientList.get(i);	
							if(bean!=null &&  bean.length>1 && bean[1]!=null && bean[1].toString().equals("")){%>
								<tr style="background-color:lightblue">
								<td style="background-color:lightblue"><%=i+1%></td>
						<%	}else{%>
								<tr><td><%=i+1%></td>
										<%	}
							if(bean.length>0 && bean[0]!=null){%>
								    <td><%=bean[0]%></td>
									<%}else{%>
										<td></td>	
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td td align="right"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td td align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td td align="right"><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>6 && bean[6]!=null){%> 
										<td td align="right"><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>7 && bean[7]!=null){%> 
									<td td align="right"><%=bean[7].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>8 && bean[8]!=null){%> 
									<td td align="right"><%=bean[8].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>9 && bean[9]!=null){%> 
										<td td align="right"><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>10 && bean[10]!=null){%> 
										<td td align="right"><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>11 && bean[11]!=null){%> 
										<td td align="right"><%=bean[11].toString()%></td>
								<%	}else{%>
										<td></td>
										
										
								<%  }%>
							</tr>
						  <%}
							DoctorWiseCurrentInPatientList.clear();%>
				      <%}%>	
					</tbody>
				</table>
				<table id="IpdReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Episode Id</th><th> Payer </th>
								<th>Patient Rooms</th><th>Doctor Fees</th><th>Laboratory</th><th>Radiology</th><th>Sonography</th><th>Cardiology</th><th>Ward Expenses</th><th>Pharmacy</th>
								<th>Common Services</th><th>Nephrology</th><th>Gastroentrology</th><th>OT Operatives</th><th>Surgery</th><th>OT Services</th><th>Bill Head Total</th><th>Actual Bill</th><th>Difference Amount</th>
							</tr>
						</thead>
						<tbody>
					<% if(reportCategory!=null && reportCategory.equals("IpdReport") && IpdReportList!=null && IpdReportList.size()>0){ 
							int size=IpdReportList.size();
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])IpdReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td td align="right"><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td td align="right"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td td align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td td align="right"><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>6 && bean[6]!=null){%> 
										<td td align="right"><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>7 && bean[7]!=null){%> 
									<td td align="right"><%=bean[7].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>8 && bean[8]!=null){%> 
									<td td align="right"><%=bean[8].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>9 && bean[9]!=null){%> 
										<td td align="right"><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>10 && bean[10]!=null){%> 
										<td td align="right"><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>11 && bean[11]!=null){%> 
										<td td align="right"><%=bean[11].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>12 && bean[12]!=null){%> 
										<td td align="right"><%=bean[12].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>13 && bean[13]!=null){%> 
										<td td align="right"><%=bean[13].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>14 && bean[14]!=null){%> 
										<td td align="right"><%=bean[14].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>15 && bean[15]!=null){%> 
										<td td align="right"><%=bean[15].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>16 && bean[16]!=null){%> 
										<td td align="right"><%=bean[16].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>17 && bean[17]!=null){%> 
										<td td align="right"><%=bean[17].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>18 && bean[18]!=null){%> 
										<td td align="right"><%=bean[18].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>19 && bean[19]!=null){%> 
										<td td align="right"><%=bean[19].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>20 && bean[20]!=null){%> 
										<td td align="right"><%=bean[20].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }%>
							</tr>
						  <%}
							IpdReportList.clear();%>
				      <%}%>	
					</tbody>
				</table>
				
				<table id="DeptWisePendingListTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th><th>Patient Id</th><th>Episode Id</th><th>Patient Name</th><th>Age</th>
								<th>Gender</th><th>Floor Name/Speciality</th><th>Ward Name</th><th>Bed No</th><th>Speciality</th><th>Service Name</th>
								
							</tr>
						</thead>
						<tbody>
					<% if(reportCategory!=null && reportCategory.equals("DeptWisePendingList") && DeptPendingList!=null && DeptPendingList.size()>0){ 
							int size=DeptPendingList.size();
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])DeptPendingList.get(i);	
								if(bean!=null &&  bean.length>1 && bean[1]!=null && bean[1].toString().equals("")){%>
								<tr style="background-color:lightblue">
								<td style="background-color:lightblue"><%=i+1%></td>
						<%	}else{%>
								<tr><td><%=i+1%></td>
										<%	}
							if(bean.length>0 && bean[0]!=null){%>
								    <td><%=bean[0]%></td>
									<%}else{%>
										<td></td>	
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td td align="right"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td td align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td td align="right"><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>6 && bean[6]!=null){%> 
										<td td align="right"><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>7 && bean[7]!=null){%> 
									<td td align="right"><%=bean[7].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>8 && bean[8]!=null){%> 
									<td td align="right"><%=bean[8].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>9 && bean[9]!=null){%> 
										<td td align="right"><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								
								<%  }%>
							</tr>
						  <%}
							DeptPendingList.clear();%>
				      <%}%>	
					</tbody>
				</table>
				
				<table id="OpdDiagnosisFinalReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Episode Id</th><th>Episode Type</th>
								<th>Patient Type</th><th>Speciality</th><th>Doctor Name</th><th>Diag Doctor Name</th><th>Bill NO</th><th>Total Bill</th><th>Discount Amount</th>
								<th>Paid Amount</th><th>Net Bill Amount</th><th>Due Amount</th><th>Payer</th><th>Generated Date</th><th>Generated By</th>
							</tr>
						</thead>
						<tbody>
					<% if(reportCategory!=null && reportCategory.equals("OpdDiagnosisFinalReport") && OpdDiagnosisFinalReportList!=null && OpdDiagnosisFinalReportList.size()>0){ 
							int size=OpdDiagnosisFinalReportList.size();
							for (int i = 0; i < size; i++){
						
								Object[] bean	=	(Object[])OpdDiagnosisFinalReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td td align="right"><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td td align="right"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td td align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td td align="right"><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>6 && bean[6]!=null){%> 
										<td td align="right"><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>7 && bean[7]!=null){%> 
									<td td align="right"><%=bean[7].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>8 && bean[8]!=null){%> 
									<td td align="right"><%=bean[8].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>9 && bean[9]!=null){%> 
										<td td align="right"><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>10 && bean[10]!=null){%> 
										<td td align="right"><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>11 && bean[11]!=null){%> 
										<td td align="right"><%=bean[11].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>12 && bean[12]!=null){%> 
										<td td align="right"><%=bean[12].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>13 && bean[13]!=null){%> 
										<td td align="right"><%=bean[13].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>14 && bean[14]!=null){%> 
										<td td align="right"><%=bean[14].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>15 && bean[15]!=null){%> 
										<td td align="right"><%=bean[15].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>16 && bean[16]!=null){%> 
										<td td align="right"><%=bean[16].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }%>
							</tr>
						  <%}
							OpdDiagnosisFinalReportList.clear();%>
							<tfoot>
							<tr><td></td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td><b>Total</b></td><td id="totalbill" style="font-weight:bold;" align="right"></td><td id="discountamount" style="font-weight:bold;" align="right"></td><td id="paidAmount" style="font-weight:bold;" align="right"></td><td id="netbillamount" style="font-weight:bold;" align="right"></td><td id="dueamount" style="font-weight:bold;" align="right"></td><td></td><td></td><td></td></tr></tfoot>			
							      <%}%>	
					</tbody>
				</table>
				
				
				
				
				
				<table id="DailysisReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th><th>Description</th><th>FTD Count LCC</th><th>FTD Count CASH </th><th> Total FTD Count</th>
								<th>FTD Amount</th><th>MTD Count</th><th>MTD Count Avg</th><th>MTD Amount</th><th>MTD Amount Avg</th><th>Monthly Projection</th>
								<!--<th>Ward Expences</th>-->
							</tr>
						</thead>
						<tbody>
					<%  
					if(reportCategory!=null && reportCategory.equals("DailysisReport") && DailysisReportList!=null && DailysisReportList.size()>0){ 
							int size=DailysisReportList.size();
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])DailysisReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td td align="right"><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td td align="right"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td td align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td td align="right"><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>6 && bean[6]!=null){%> 
										<td td align="right"><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>7 && bean[7]!=null){%> 
									<td td align="right"><%=bean[7].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>8 && bean[8]!=null){%> 
									<td td align="right"><%=bean[8].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>9 && bean[9]!=null){%> 
										<td td align="right"><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  } %>
								
							</tr>
						  <%}
							DailysisReportList.clear();%>
				      <%}%>	
					</tbody>
				</table>




   <table id="DoctorWiseInvestigationReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.no</th>
								<th>Doctor Name</th>
								<th>Total Amount</th>
								<th>Total Cash Amount</th>
								<th>Total corp Amount</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(reportCategory!=null && reportCategory.equals("DoctorwiseInvestigationReport") && DoctorWiseInvestigationList!=null && DoctorWiseInvestigationList.size()>0){ 
							 int size=DoctorWiseInvestigationList.size();

							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])DoctorWiseInvestigationList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
								 <td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td  align="right"><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td  align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>								
										<td  align="right"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td  align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	} %>
								</tr>
						  <%}
						  DoctorWiseInvestigationList.clear();%>
				      <%}%>	
					</tbody>
				</table>
   




                    <table id="DoctorPerformanceReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th><th>Doctor Name</th><th>OPD Total Sales</th><th>IPD Total Sales</th><th>Total Sales Doctor</th>
								<th>Fees for OPD Doctor</th><th>Fees for IPD</th><th>Total Fees</th><th>IPD Patient Count HP</th><th>IPD Patient Count PP</th><th>Total IPD Patient</th><th>OPD Patient Count HP</th>
								<th>OPD Patient Count PP</th><th>Total OPD Patient</th>
								<!--<th>Due Amount</th>-->
							</tr>
						</thead>
						<tbody>
					<% if(reportCategory!=null && reportCategory.equals("DoctorPerformanceReport") && DoctorPerformanceReportList!=null && DoctorPerformanceReportList.size()>0){
System.out.println("hari");						
							int size=DoctorPerformanceReportList.size();
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])DoctorPerformanceReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td td align="right"><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td td align="right"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td td align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td td align="right"><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>6 && bean[6]!=null){%> 
										<td td align="right"><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>7 && bean[7]!=null){%> 
									<td td align="right"><%=bean[7].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>8 && bean[8]!=null){%> 
									<td td align="right"><%=bean[8].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>9 && bean[9]!=null){%> 
										<td td align="right"><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>10 && bean[10]!=null){%> 
										<td td align="right"><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>11 && bean[11]!=null){%> 
										<td td align="right"><%=bean[11].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>12 && bean[12]!=null){%> 
										<td td align="right"><%=bean[12].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }
											%>
							</tr>
						  <%}
							DoctorPerformanceReportList.clear();%>
				      <%}%>	
					</tbody>
				</table>
				






       <table id="DailySalesreportTbl" style="display:none" class="display">
					<thead>
						<tr>
							<th>S.No</th>
							<th>Description</th>
							<th>Value / Amount</th>
						</tr>
					</thead>
					<tbody>
				<% 	System.out.println("--------reportCategory----------"+reportCategory);
				System.out.println("--------DailySalesreportList----------"+DailySalesreportList);
				if(reportCategory!=null && reportCategory.equals("DailySalesreport") && DailySalesreportList!=null && DailySalesreportList.size()>0){ 
						int size=DailySalesreportList.size();
						System.out.println("--------reportCategory----------"+reportCategory);
						System.out.println("--------size----------"+size);
						for (int i = 0; i < size; i++){
							Object[] bean	=	(Object[])DailySalesreportList.get(i);
							
							
							if(bean!=null &&  bean.length>1 && bean[1]!=null && bean[1].toString().equals("")){%>
								<tr style="background-color:#7e7b7a">
								<td style="background-color:#7e7b7a"><%=i+1%></td>
						<%	}else{%>
								<tr><td><%=i+1%></td>
						<%	}
							if(bean.length>0 && bean[0]!=null){%>
									<td><%=bean[0]%></td>
							<%	}else{%>
									<td></td>
							<%	}if(bean.length>1 && bean[1]!=null){%>
									<td td align="right"><%=bean[1].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}%>
						</tr>
					  <%} 
						DailySalesreportList.clear();%>
				  <%}%>	
					</tbody>
				</table>
       


    <table id="MonthlyMISReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th><th>Depatment</th><th>IPD Pts</th><th>IPD Total Amt</th><th>IPD Bill / Pt</th>
								<th>ARPOB</th><th>ALOS</th><th>HP</th><th>PP</th><th>NB</th><th>OPD Pts</th><th> OPDTotal Amt</th>
								<th>APP</th><th>DC Pts</th><th>DC Total Amt</th><th>Total Amount</th>
							</tr>
						</thead>
						<tbody>
					<% if(reportCategory!=null && reportCategory.equals("MonthlyMISReport") && MonthlyMISReportList!=null && MonthlyMISReportList.size()>0){ 
							int size=MonthlyMISReportList.size();
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])MonthlyMISReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td td align="right"><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="right"><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td td align="right"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td td align="right"><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td td align="right"><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td td align="right"><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>6 && bean[6]!=null){%> 
										<td td align="right"><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>7 && bean[7]!=null){%> 
									<td td align="right"><%=bean[7].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>8 && bean[8]!=null){%> 
									<td td align="right"><%=bean[8].toString()%></td>
								<%	}else{%>
									<td></td>
								<%  }if(bean.length>9 && bean[9]!=null){%> 
										<td td align="right"><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>10 && bean[10]!=null){%> 
										<td td align="right"><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>11 && bean[11]!=null){%> 
										<td td align="right"><%=bean[11].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>12 && bean[12]!=null){%> 
										<td td align="right"><%=bean[12].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>13 && bean[13]!=null){%> 
										<td td align="right"><%=bean[13].toString()%></td>
								<%	}else{%>
										<td></td>
											<%  }if(bean.length>14 && bean[14]!=null){%> 
										<td td align="right"><%=bean[14].toString()%></td>
								<%	}else{%>
										<td></td>
											
											
											<%  }%>
								
							</tr>
						  <%}
							MonthlyMISReportList.clear();%>
				      <%}%>	
					</tbody>
				</table>
				</div>
			
			<style type="text/css">
				OPDBusinessReport td, th {
					font-size: 10px;
				}
				DeptWiseDiagnstAmtCountReport td, th {
					font-size: 10px;
				}
				OPDDoctorWiseCollectionReport td, th {
					font-size: 10px;
				}
				InhouseDoctorEarningReport td, th {
					font-size: 10px;
				}
				OPDDeptWiseDoctorCollectionReport td, th {
					font-size: 10px;
				}
				OPDSalesReport td, th {
					font-size: 10px;
				}
				IPDBusinessReport td,th{
				font-size: 10px;
				}
				DepartmentWiseDoctorWisepatientCountReport td, th{
				font-size: 10px;	
				}
				DoctorWiseIntensiveReport td, th{
				font-size: 10px;	
				}
				DeptWiseDoctorBusiness td, th{
				font-size: 10px;	
				}
				DailyMISReportFun td, th{
				font-size: 10px;	
				}
				DoctorWiseCurrentInPatientFun td, th{
				font-size: 10px;	
				}
				IpdReportFun td, th{
				font-size: 10px;	
				}
				DeptWisePendingListFun td, th{
				font-size: 10px;	
				}
				
				DailysisReportReportFun td, th{
				font-size: 10px;	
				}
				
				DoctorWiseInvestigationReportFun td, th{
				font-size: 10px;	
				}
			
			DoctoPerformanceReportFun td, th{
				font-size: 10px;	
				}
				
				DailySalesreportFun td, th{
				font-size: 10px;	
				}
				
				MonthlyMISReportFun td, th{
				font-size: 10px;	
				}	
	</div>
</body>
						     