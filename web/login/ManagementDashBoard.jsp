<%@page import="com.cgsl.neura.bean.PaymentDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Set"%>
<%@ page import="com.cgsl.neura.bean.IpdFinalReportVO" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.math.RoundingMode" %>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	DecimalFormat df = new DecimalFormat("#0.00");
	tp.saveToken(request);
	ArrayList list	=	new ArrayList();
	ArrayList outlist	=	new ArrayList();
	ArrayList investigationlist	=	new ArrayList();
	ArrayList bedusagelist	=	new ArrayList();
	ArrayList opdlist	=	new ArrayList();
	ArrayList ipdlist	=	new ArrayList();
	ArrayList dischargelist	=	new ArrayList();
	ArrayList dischargeanalysislist	=	new ArrayList();
	ArrayList revenuelist	=	new ArrayList();
	ArrayList summarylist	=	new ArrayList();


		if(request.getAttribute("Indoor")!=null){
			list	=	(ArrayList)request.getAttribute("Indoor");
		}
		if(request.getAttribute("Outdoor")!=null){
			outlist	=	(ArrayList)request.getAttribute("Outdoor");
		}
		if(request.getAttribute("Investigation")!=null){
			investigationlist	=	(ArrayList)request.getAttribute("Investigation");
		
		}
		
		if(request.getAttribute("Bedusage")!=null){
			bedusagelist	=	(ArrayList)request.getAttribute("Bedusage");
		}
		if(request.getAttribute("OpdReport")!=null){
			opdlist	=	(ArrayList)request.getAttribute("OpdReport");
		}
		if(request.getAttribute("IpdReport")!=null){
			ipdlist	=	(ArrayList)request.getAttribute("IpdReport");
		}
		if(request.getAttribute("Discharge")!=null){
			dischargelist	=	(ArrayList)request.getAttribute("Discharge");
		}
		if(request.getAttribute("DischargeAnalysis")!=null){
			dischargeanalysislist	=	(ArrayList)request.getAttribute("DischargeAnalysis");
		}
		if(request.getAttribute("Revenue")!=null){
			revenuelist	=	(ArrayList)request.getAttribute("Revenue");
		}
		if(request.getAttribute("Summary")!=null){
			summarylist	=	(ArrayList)request.getAttribute("Summary");
		}
		
	
	%>
	
<html>
	<head>
	
	<style>
	#wrapper_report {
		background-color: #FFFFFF;
		background-image :url("images/cgsl_logo_watermark.jpg");
		background-position: center center;
		background-repeat: no-repeat;
		border-radius: 10px;
		box-shadow: 0 0 3px #AAAAAA;
		height: 100%;
		overflow: scroll;
		width: 100%;
		
	}	
	
</style>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>	
		
		<script>
		
		
		
	
	
			function dashboardFullview(type){
			var url="dashboardFullview.jsp?boxtype="+type;
			var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1500; dialogHeight:600; dialogLeft:150px; dialogTop:70px;');
		}
		function set(target){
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
				
				<%	Date fromDate		= null;
					Date toDate			= null;
					if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
						fromDate	=	(Date)request.getAttribute("fromDate");%>
						document.getElementById('fromDate').value='<%=sdf1.format(fromDate)%>';
						
						document.getElementById('frDate').value='<%=sdf.format(fromDate)%>';
				<%	}
					if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
						toDate	=	(Date)request.getAttribute("toDate");%>
						document.getElementById('toDate').value='<%=sdf1.format(toDate)%>';
						document.getElementById('tDate').value='<%=sdf.format(toDate)%>';
				<%	}
					if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){	%>
						IndoorFun();
						document.getElementById('IndoorTbl').style.display	=	"table";
						document.getElementById("rprtText").innerHTML='IN DOOR';
						document.getElementById("rprtText").style="color:blue";
				<%	}
				if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){	%>
						OutdoorFun();
						document.getElementById('OutdoorTbl').style.display	=	"table";
						document.getElementById("rprtqText").innerHTML='OUT DOOR';
						document.getElementById("rprtqText").style="color:blue";
				<%	}
				if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){	%>
						InvestFun();
						document.getElementById('InvestTbl').style.display	=	"table";
						document.getElementById("invest").innerHTML='INVESTIGATION / PROCEDURE (For All Encounter)';
						document.getElementById("invest").style="color:blue";
						
				<%	}
				if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){	%>
						BedusageFun();
						document.getElementById('BedusageTbl').style.display	=	"table";
						document.getElementById("bedusage").innerHTML='BED USAGE';
						document.getElementById("bedusage").style="color:blue";
				<%	}
				
				if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){	%>
						OpdFun();
						document.getElementById('OpdTbl').style.display	=	"table";
						document.getElementById("opd").innerHTML='DEPARTMENT WISE BUSINESS FOR OPD';
						document.getElementById("opd").style="color:blue";
						
				<%	}
				if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){	%>
						IpdFun();
						document.getElementById('IpdTbl').style.display	=	"table";
						document.getElementById("ipd").innerHTML='DEPARTMENT WISE BUSINESS FOR IPD';
						document.getElementById("ipd").style="color:blue";
						
				<%	}
				if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){	%>
						DischargeFun();
						document.getElementById('DischargeTbl').style.display	=	"table";
						document.getElementById("discharge").innerHTML='PATIENT LEVEL ANALYSIS';
						document.getElementById("discharge").style="color:blue";
				<%	}if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){	%>
						DischargeAnalysisFun();
						document.getElementById('DischargeAnalysisTbl').style.display	=	"table";
						document.getElementById("dischargeanalysis").innerHTML='DISCHARGE ANALYSIS';
						document.getElementById("dischargeanalysis").style="color:blue";
				<%	}if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){	%>
						RevenueFun();
						document.getElementById('RevenueTbl').style.display	=	"table";
						document.getElementById("revenue").innerHTML='TOTAL REVENUE BREAKUP(YTD)';
						document.getElementById("revenue").style="color:blue";
				<%	}if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){	%>
						SummaryFun();
						document.getElementById('SummaryTbl').style.display	=	"table";
						document.getElementById("summary").innerHTML='COLLECTION SUMMARY REPORT';
						document.getElementById("summary").style="color:blue";
				<%	}%>	
					
			});			
			function IndoorFun(){	
			 var str ='';
				str = 'IN DOOR';
			$("#pdf1").click(function()
			{
				generatePDF(true, str + ' ', 'From : '+ document.getElementById('frDate').value + '  To : '+ document.getElementById('tDate').value,'#IndoorTbl',"");
			});
					$("#IndoorTbl").dataTable( {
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
							
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							  "aoColumns": [	{  "sName": "sno","bSortable":false },
											{  "sName": "Patient Id","bSortable":false  },
											{ "sName": "Patient Name" ,"bSortable":false },
											{  "sName": "Patient Type","bSortable":false  },
											{ "sName": "episode Id","bSortable":false  },
										
											] 
						 
				});
			} 
			
			
			function OutdoorFun(){	
			 var str ='';
				str = 'OUT DOOR';
			$("#pdf2").click(function()
			{
				generatePDF(true, str + ' ', 'From : '+ document.getElementById('frDate').value + '  To : '+ document.getElementById('tDate').value,'#OutdoorTbl',"");
			});
			
					$("#OutdoorTbl").dataTable( {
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
							
						
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							  "aoColumns": [	{  "sName": "sno","bSortable":false },
											{  "sName": "Patient Id","bSortable":false  },
											{ "sName": "Patient Name" ,"bSortable":false },
											{  "sName": "Patient Type","bSortable":false  },
											{ "sName": "episode Id","bSortable":false  },
										
											] 
						 
				});
			}
			
			function InvestFun(){	
			
				
			 var str ='';
				str = 'INVESTIGATION / PROCEDURE (For All Encounter)';
			$("#pdf").click(function()
			{
				generatePDF(true, str + ' ', 'From : '+ document.getElementById('frDate').value + '  To : '+ document.getElementById('tDate').value,'#InvestTbl',"");
			}); 
					$("#InvestTbl").dataTable( {
						 "oTableTools" : {
					"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
					"aButtons" : [ {
						"sExtends" : "xls",
						"sTitle" : str.toUpperCase()
								+ "  From Date  "
								+ document.getElementById('frDate').value
								+ "  To Date  "
								+ document.getElementById('frDate').value,
						"bShowAll" : false
					} ]
				}, 
								
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							  "aoColumns": [	{  "sName": "sno","bSortable":false },
											{  "sName": "Patient Id","bSortable":false  },
											{ "sName": "Patient Name" ,"bSortable":false },
											{  "sName": "Patient Type","bSortable":false  },
											{ "sName": "episode Id","bSortable":false  },
											{  "sName": "sno","bSortable":false },
											{  "sName": "Patient Id","bSortable":false  },
											{ "sName": "Patient Name" ,"bSortable":false },
											{ "sName": "Patient Name" ,"bSortable":false },
											{ "sName": "Patient Name" ,"bSortable":false }
										
											] 
						 
				});
							
			}
			function BedusageFun(){	
			 var str ='';
				str = 'BED USAGE';
			$("#pdf3").click(function()
			{
				generatePDF(true, str + ' ', 'From : '+ document.getElementById('frDate').value + '  To : '+ document.getElementById('tDate').value,'#BedusageTbl',"");
			});
				$("#BedusageTbl").dataTable( {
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
							
						
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							  "aoColumns": [	{  "sName": "sno","bSortable":false },
											{  "sName": "Patient Id","bSortable":false  },
											{ "sName": "Patient Name" ,"bSortable":false },
											{  "sName": "Patient Type","bSortable":false  },
											
										
											] 
						 
				});
			}
			function OpdFun(){	
			 var str ='';
				str = 'DEPARTMENT WISE BUSINESS FOR OPD';
			$("#pdf4").click(function()
			{
				generatePDF(true, str + ' ', 'From : '+ document.getElementById('frDate').value + '  To : '+ document.getElementById('tDate').value,'#OpdTbl',"");
			});
					$("#OpdTbl").dataTable( {
						
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							  "aoColumns": [	{  "sName": "sno","bSortable":false },
											{  "sName": "Patient Id","bSortable":false  },
											{ "sName": "Patient Name" ,"bSortable":false },
											{  "sName": "Patient Type","bSortable":false  },
											{  "sName": "sno","bSortable":false },
											{  "sName": "Patient Id","bSortable":false  },
											{ "sName": "Patient Name" ,"bSortable":false },
											{  "sName": "Patient Type","bSortable":false  },
											{  "sName": "Patient Type","bSortable":false  },
										
											] ,
							"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
						      var row	= aiDisplay.toString().split(",");
						      var opdftdcnt = 0.00; 
							  var opdftdamt = 0.00;
							  var opdmtdcnt = 0.00;
							  var opdmtavg = 0.00;
							  var opdmtdamt = 0.00;
							  var opdytdcnt = 0.00;
							  var opdytdamt = 0.00;
					
						if(row.length>=1 && aiDisplay.toString()!=""){
							for ( var i=0 ; i<row.length; i++ )
							{
								opdftdcnt += (aaData[row[i]][2])*1;
								opdftdamt += (aaData[row[i]][3])*1;
								opdmtdcnt += (aaData[row[i]][4])*1;
								opdmtavg  +=  (aaData[row[i]][5])*1;
								opdmtdamt += (aaData[row[i]][6])*1;
								opdytdcnt += (aaData[row[i]][7])*1;
								opdytdamt += (aaData[row[i]][8])*1;
							
							}
							document.getElementById("opdftdcnt").innerHTML = opdftdcnt;
							document.getElementById("opdftdamt").innerHTML = opdftdamt;
							document.getElementById("opdmtdcnt").innerHTML = opdmtdcnt;
							document.getElementById("opdmtavg").innerHTML = opdmtavg;
							document.getElementById("opdmtdamt").innerHTML = opdmtdamt;
							document.getElementById("opdytdcnt").innerHTML = opdytdcnt;
							document.getElementById("opdytdamt").innerHTML = opdytdamt;
							
						}
					}
						 
				});
			}
			function IpdFun(){	
			 var str ='';
				str = 'DEPARTMENT WISE BUSINESS FOR IPD';
			$("#pdf5").click(function()
			{
				generatePDF(true, str + ' ', 'From : '+ document.getElementById('frDate').value + '  To : '+ document.getElementById('tDate').value,'#IpdTbl',"");
			});
					$("#IpdTbl").dataTable( {
						
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							  "aoColumns": [	{  "sName": "sno","bSortable":false },
											{  "sName": "Patient Id","bSortable":false  },
											{ "sName": "Patient Name" ,"bSortable":false },
											{  "sName": "Patient Type","bSortable":false  },
											{  "sName": "sno","bSortable":false },
											{  "sName": "Patient Id","bSortable":false  },
											{ "sName": "Patient Name" ,"bSortable":false },
											{  "sName": "Patient Type","bSortable":false  },
											{  "sName": "Patient Type","bSortable":false  },
											
										
											] ,
							"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
						      var row	= aiDisplay.toString().split(",");
						      var ftd_cnt = 0.00;
							  var ftd_amt = 0.00;
							  var mtd_cnt = 0.00;
							  var mtd_cnt_avg = 0.00;
							  var mtd_amt = 0.00;
							  var ytd_cnt = 0.00;
							  var ytd_amt = 0.00;
					
						if(row.length>=1 && aiDisplay.toString()!=""){
							for ( var i=0 ; i<row.length; i++ )
							{
								ftd_cnt += (aaData[row[i]][2])*1;
								ftd_amt += (aaData[row[i]][3])*1;
								mtd_cnt += (aaData[row[i]][4])*1;
					            mtd_cnt_avg += (aaData[row[i]][5])*1;
								mtd_amt += (aaData[row[i]][6])*1;
								ytd_cnt += (aaData[row[i]][7])*1;
								ytd_amt += (aaData[row[i]][8])*1;
							
							}
							document.getElementById("ftd_cnt").innerHTML = ftd_cnt;
							document.getElementById("ftd_amt").innerHTML = ftd_amt;
							document.getElementById("mtd_cnt").innerHTML = mtd_cnt;
							document.getElementById("mtd_cnt_avg").innerHTML = mtd_cnt_avg;
							document.getElementById("mtd_amt").innerHTML = mtd_amt;
							document.getElementById("ytd_cnt").innerHTML = ytd_cnt;
							document.getElementById("ytd_amt").innerHTML = ytd_amt;
							
						}
					}
											
						 
				});
			}
			
			function DischargeFun(){	
			
			 var str ='';
				str = 'PATIENT LEVEL ANALYSIS';
			$("#pdf6").click(function()
			{
				generatePDF(true, str + ' ', 'From : '+ document.getElementById('frDate').value + '  To : '+ document.getElementById('tDate').value,'#DischargeTbl',"");
			});
		
					$("#DischargeTbl").dataTable( {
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
							
						
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							  "aoColumns": [	{  "sName": "sno","bSortable":false },
											{  "sName": "Patient Id","bSortable":false  },
											{ "sName": "Patient Name" ,"bSortable":false },
											{  "sName": "Patient Type","bSortable":false  },
											{  "sName": "sno","bSortable":false },
											{  "sName": "sno","bSortable":false },
											{  "sName": "sno","bSortable":false },
											{  "sName": "sno","bSortable":false },
											
										
											] 
						 
				});
			}
			function DischargeAnalysisFun(){	
			
			 var str ='';
				str = 'DISCHARGE ANALYSIS';
			$("#pdf7").click(function()
			{
				generatePDF(true, str + ' ', 'From : '+ document.getElementById('frDate').value + '  To : '+ document.getElementById('tDate').value,'#DischargeAnalysisTbl',"");
			});
			
					$("#DischargeAnalysisTbl").dataTable( {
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
							
						
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							  "aoColumns": [	{  "sName": "sno","bSortable":false },
											{  "sName": "Patient Id","bSortable":false  },
											{ "sName": "Patient Name" ,"bSortable":false },
											{  "sName": "Patient Type","bSortable":false  },
										
											
										
											] 
						 
				});
			}
			
			
			function RevenueFun(){	
			 var str ='';
				str = 'TOTAL REVENUE BREAKUP';
			$("#pdf8").click(function()
			{
				generatePDF(true, str + ' ', 'From : '+ document.getElementById('frDate').value + '  To : '+ document.getElementById('tDate').value,'#RevenueTbl',"");
			});
			
					$("#RevenueTbl").dataTable( {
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
							
						
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							  "aoColumns": [	{  "sName": "sno","bSortable":false },
											{  "sName": "Patient Id","bSortable":false  },
											{ "sName": "Patient Name" ,"bSortable":false },
											{ "sName": "Patient Name" ,"bSortable":false },
											
										
											] 
						 
				});
			}
			function SummaryFun(){	
			 var str ='';
				str = 'COLLECTION SUMMARY REPORT';
			$("#pdfc").click(function()
			{
				generatePDF(true, str + ' ', 'From : '+ document.getElementById('frDate').value + '  To : '+ document.getElementById('tDate').value,'#SummaryTbl',"");
			});
			
					$("#SummaryTbl").dataTable( {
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
							
						
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							  "aoColumns": [	{  "sName": "sno","bSortable":false },
											{  "sName": "Patient Id","bSortable":false  },
											{ "sName": "Patient Name" ,"bSortable":false },
											{ "sName": "Patient Name" ,"bSortable":false },
											{  "sName": "sno","bSortable":false }
											
											
										
											] 
						 
				});
			}
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
		
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>MIS Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="ManagmentDashboardAction.do" method="post">		
				<table>
					<tr>
						<td>From Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="fromDate" name="fromDate" style="background-color:white;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
							<input type="hidden" name="frDate" id="frDate"/>
							
						</td>
						<td>To Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
							<input type="hidden" name="tDate" id="tDate"/>
							<input type="submit" id="printReport" name="printReport" value="Search"/>
						</td>
					</tr>
				</table>	
				<table width="100%">								
					<tr>
						<th class="tblFooters" align="right" colspan="2">
							
							
							<input type="hidden" id="dispatch" name="dispatch" />
							
						</th>
					</tr>
				</table>
				
				
				<table border ="1" width="100%" style="table-layout:fixed">
						<tr width="100%" height="40%">
						<td width="25%" class="contentCA" valign="top"><h3><a href="javascript:dashboardFullview('PATIENT LEVEL ANALYSIS');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3><div align="left" id="container7" style="min-width: 300px; height: 300px;overflow:scroll; padding-top:2px;margin: 0 auto;">
						 <input type="button" name="PDF" id="pdf6" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
						<table>
					<tr>
						<td><h3 id="discharge"></h3></td>
					</tr>
				</table>
				<div id="demo_jui">
					<table id="DischargeTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th style="color:darkred">S.No</th>
								<th style="color:darkred">Desc</th>
								<th style="color:darkred">FTD_Count</th>
								<th style="color:darkred">MTD_Count</th>
								<th style="color:darkred">MTD_Count_Avg</th>
								<th style="color:darkred">MTD_Amount_Projection</th>
								<th style="color:darkred">YTD_Count</th>
								<th style="color:darkred">YTD_Count_Avg</th>
							</tr>
						</thead>
						<tbody>
						<% if(dischargelist!=null && dischargelist.size()>0){
								int j=0;
								for (int i = 0; i < dischargelist.size(); i++){
									Object[] obj = (Object[])dischargelist.get(i);
									j++;%>
									<tr>
									<%	if(obj!=null){%>
											<td align="right" style="color:#B8860B"><%=j%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td align="right" style="color:#6495ED"><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td align="right" style="color:blue"><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>2 && obj[2]!=null){%>
											<td align="right" style="color:green"><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>3 && obj[3]!=null){%>
											<td align="right" style="color:green"><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>4 && obj[4]!=null){%>
											<td align="right" style="color:green"><%=obj[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>5 && obj[5]!=null){%>
											<td align="right" style="color:red"><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>6 && obj[6]!=null){%>
											<td align="right" style="color:red"><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>	
									
									</tr>
						<%		}dischargelist.clear();%>
								 
							
						<%}%>	
						</tbody>
					</table>
				</div></td>	
							
							
							<td width="25%"  class="contentCA" valign="top"><h3><a href="javascript:dashboardFullview('DISCHARGE ANALYSIS');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3><div align="left" id="container6" style="min-width: 300px; height: 300px;overflow:scroll; padding-top:2px;margin: 0 auto;">
							 <input type="button" name="PDF" id="pdf7" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
							<table>
					<tr>
						<td><h3 id="dischargeanalysis"></h3></td>
					</tr>
				</table>
				<div id="demo_jui">
					<table id="DischargeAnalysisTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th style="color:darkred">S.No</th>
								<th style="color:darkred">Desc</th>
								<th style="color:darkred">Count</th>
								<th style="color:darkred">ARPOB</th>
								
							</tr>
						</thead>
						<tbody>
						<% if(dischargeanalysislist!=null && dischargeanalysislist.size()>0){
								int j=0;
								for (int i = 0; i < dischargeanalysislist.size(); i++){
									Object[] obj = (Object[])dischargeanalysislist.get(i);
									j++;%>
									<tr>
									<%	if(obj!=null){%>
											<td align="right" style="color:#B8860B"><%=j%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td align="right" style="color:#indigo"><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td align="right" style="color:#green"><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>2 && obj[2]!=null){%>
											<td align="right" style="color:#6495ED"><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>	
									
									</tr>
						<%		}dischargeanalysislist.clear();%>
								 
							
						<%}%>	
						</tbody>
					</table>
				</div>	
							
							</div></td>							
						</tr>	
						<tr width="100%" height="50%">
						<td width="25%" class="contentCA" valign="top"><h3><a href="javascript:dashboardFullview('DEPARTMENT WISE BUSINESS FOR IPD ');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3><div align="left" id="container5" style="min-width:300px; height: 300px;overflow:scroll; padding-top:2px;margin: 0 auto;">
								
								 <input type="button" name="PDF" id="pdf5" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
								<table>
					<tr>
						<td><h3 id="ipd"></h3></td>
					</tr>
				</table>
				<div id="demo_jui">
					<table id="IpdTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th style="color:darkred">S.No</th>
								<th style="color:darkred">Desc</th>
								<th style="color:darkred">FTD_COUNT</th>
								<th style="color:darkred">FTD_AMOUNT</th>
								<th style="color:darkred">MTD_COUNT</th>
								<th style="color:darkred">MTD_AMOUNT</th>
								<th style="color:darkred">MTD_AMOUNT_PROJECTION</th>
								<th style="color:darkred">YTD_COUNT</th>
								<th style="color:darkred">YTD_AMOUNT</th>
							
							</tr>
						</thead>
						<tbody>
						<% if(ipdlist!=null && ipdlist.size()>0){
								int j=0;
								for (int i = 0; i < ipdlist.size(); i++){
									Object[] obj = (Object[])ipdlist.get(i);
									j++;%>
									<tr>
									<%	if(obj!=null){%>
											<td align="right" ><%=j%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td align="right" style="color:indigo"><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td align="right" style="color:blue"><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>2 && obj[2]!=null){%>
											<td align="right" style="color:blue"><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>3 && obj[3]!=null){%>
											<td align="right"  style="color:green"><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>4 && obj[4]!=null){%>
											<td align="right" style="color:green"><%=obj[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>5 && obj[5]!=null){%>
											<td align="right" style="color:green"><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>6 && obj[6]!=null){%>
											<td align="right" style="color:red"><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>7 && obj[7]!=null){%>
											<td align="right" style="color:red"><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>	
									
									</tr>
						<%		}ipdlist.clear();%>
								 
							
						<%}%>	
						</tbody>
							<tfoot>
						<td></td>
						<td align="right" style="color:red"><b>Total</b></td>
						<td  id="ftd_cnt" align="right" style="color:red"></td>
						<td  id="ftd_amt" align="right" style="color:red"></td>
						<td  id="mtd_cnt" align="right" style="color:red"></td>
						<td  id="mtd_cnt_avg" align="right" style="color:red"></td>
						<td  id="mtd_amt" align="right" style="color:red"></td>
						<td  id="ytd_cnt"  align="right" style="color:red"></td>
						<td  id="ytd_amt" align="right" style="color:red"></td>
						</tfoot>
					</table>
				</div>	
				</div>	
							
							</div></td>
							<td width="25%" class="contentCA" valign="top"><h3><a href="javascript:dashboardFullview('IN DOOR');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3><div align="left" id="container8" style="min-width: 300px; height: 300px;overflow:scroll; padding-top:2px;margin: 0 auto;">
							 <input type="button" name="PDF" id="pdf1" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
							<table>
					<tr>
						<td><h3 id="rprtText"></h3></td>
					</tr>
				</table>
				<div id="demo_jui">
					<table id="IndoorTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th style="color:darkred">S.No</th>
								<th style="color:darkred">Desc</th>
								<th style="color:darkred">FTD</th>
								<th style="color:darkred">MTD</th>
								<th style="color:darkred">YTD</th>
							
							</tr>
						</thead>
						<tbody>
						<% if(list!=null && list.size()>0){
								int j=0;
								for (int i = 0; i < list.size(); i++){
									Object[] obj = (Object[])list.get(i);
									j++;%>
									<tr>
									<%	if(obj!=null){%>
											<td align="right" style="color:#B8860B"><%=j%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td align="right" style="color:#6495ED"><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td align="right" style="color:blue"><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>2 && obj[2]!=null){%>
											<td align="right" style="color:green"><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>3 && obj[3]!=null){%>
											<td align="right" style="color:red"><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>											
									</tr>
						<%		}list.clear();%>
								 
							
						<%}%>	
						</tbody>
					</table>
				</div>	</div></td>	
						</tr>
						<tr width="100%" height="50%">
						<td width="25%" class="contentCA" valign="top"><h3><a href="javascript:dashboardFullview('OUT DOOR');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3><div align="left" id="container9" style="min-width: 300px; height: 300px;overflow:scroll; padding-top:2px;margin: 0 auto;">
						 <input type="button" name="PDF" id="pdf2" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
						<table>
					<tr>
						<td><h3 id="rprtqText"></h3></td>
					</tr>
				</table>
				<div id="demo_jui">
					<table id="OutdoorTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th  style="color:darkred">S.No</th>
								<th  style="color:darkred">Desc</th>
								<th  style="color:darkred">FTD</th>
								<th  style="color:darkred">MTD</th>
								<th  style="color:darkred">YTD</th>
							
							</tr>
						</thead>
						<tbody>
						<% if(outlist!=null && outlist.size()>0){
								int j=0;
								for (int i = 0; i < outlist.size(); i++){
									Object[] obj = (Object[])outlist.get(i);
									j++;%>
									<tr>
									<%	if(obj!=null){%>
											<td align="right" style="color:red"><%=j%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td align="right" style="color:#6495ED"><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td align="right" style="color:blue"><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>2 && obj[2]!=null){%>
											<td align="right" style="color:green"><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>3 && obj[3]!=null){%>
											<td align="right" style="color:red"><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>											
									</tr>
						<%		}outlist.clear();%>
								 
							
						<%}%>	
						</tbody>
					</table>
				</div></div></td>	
							<td width="25%" class="contentCA" valign="top"><h3><a href="javascript:dashboardFullview('BED USAGE');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3><div align="left" id="container10" style="min-width: 300px; height: 300px;overflow:scroll; padding-top:2px;margin: 0 auto;">
							 <input type="button" name="PDF" id="pdf3" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
							<table>
					<tr>
						<td><h3 id="bedusage"></h3></td>
					</tr>
				</table>
				<div id="demo_jui">
					<table id="BedusageTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th  style="color:darkred">S.No</th>
								<th  style="color:darkred">Bed Type</th>
								<th  style="color:darkred">Total no of Beds</th>
								<th  style="color:darkred">Bed usage (%)</th>
								
							</tr>
						</thead>
						<tbody>
						<% if(bedusagelist!=null && bedusagelist.size()>0){
								int j=0;
								for (int i = 0; i < bedusagelist.size(); i++){
									Object[] obj = (Object[])bedusagelist.get(i);
									j++;%>
									<tr>
									<%	if(obj!=null){%>
											<td align="right" style="color:red"><%=j%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td align="right" style="color:green"><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td align="right" style="color:indigo"><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>2 && obj[2]!=null){%>
											<td align="right" style="color:darkblue"><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>	
									
									</tr>
						<%		}bedusagelist.clear();%>
								 
							
						<%}%>	
						</tbody>
					</table>
				</div>	</div></td>	
							
						</tr>
						<tr width="100%" height="50%">
						<td width="25%" class="contentCA" valign="top"><h3><a href="javascript:dashboardFullview('DEPARTMENT WISE BUSINESS FOR OPD');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3><div align="left" id="container11" style="min-width: 300px; height: 300px;overflow:scroll; padding-top:2px;margin: 0 auto;">
						 <input type="button" name="PDF" id="pdf4" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
						<table>
					<tr>
						<td><h3 id="opd"></h3></td>
					</tr>
				</table>
				<div id="demo_jui">
					<table id="OpdTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th  style="color:darkred">S.No</th>
								<th  style="color:darkred">Desc</th>
								<th  style="color:darkred">FTD_Count</th>
								<th  style="color:darkred">FTD_Amount</th>
								<th  style="color:darkred">MTD_Count</th>
								<th  style="color:darkred">MTD_Amount</th>
								<th  style="color:darkred">MTD_Amount_Projection</th>
								<th  style="color:darkred">YTD_Count</th>
								<th  style="color:darkred">YTD_Amount</th>
							</tr>
						</thead>
						<tbody>
						<% if(opdlist!=null && opdlist.size()>0){
								int j=0;
								for (int i = 0; i < opdlist.size(); i++){
									Object[] obj = (Object[])opdlist.get(i);
									j++;%>
									<tr>
									<%	if(obj!=null){%>
											<td align="right" style="color:sienna"><%=j%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td align="right" style="color:indigo"><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td align="right" style="color:blue"><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>2 && obj[2]!=null){%>
											<td align="right" style="color:blue"><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>3 && obj[3]!=null){%>
											<td align="right" style="color:green"><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>4 && obj[4]!=null){%>
											<td align="right" style="color:green"><%=obj[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>5 && obj[5]!=null){%>
											<td align="right" style="color:green"><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>6 && obj[6]!=null){%>
											<td align="right" style="color:red"><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>7 && obj[7]!=null){%>
											<td align="right" style="color:red"><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>	
									
									</tr>
						<%		}opdlist.clear();%>
								 
							
						<%}%>	
						</tbody>
						<tfoot>
						<td></td>
						<td align="right" style="color:red"><b>Total</b></td>
						<td  id="opdftdcnt" align="right" style="color:red"></td>
						<td  id="opdftdamt" align="right" style="color:red"></td>
						<td  id="opdmtdcnt" align="right" style="color:red"></td>
						<td  id="opdmtavg" align="right" style="color:red"></td>
						<td  id="opdmtdamt" align="right" style="color:red"></td>
						<td  id="opdytdcnt"  align="right" style="color:red"></td>
						<td  id="opdytdamt" align="right" style="color:red"></td>
						</tfoot>
					</table>
				</div>	</div></td>	.
				        
						<td width="25%" class="contentCA" valign="top"><h3><a href="javascript:dashboardFullview('TOTAL REVENUE BREAKUP(YTD)');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3><div align="left" id="container12" style="min-width: 300px; height: 300px;overflow:scroll; padding-top:2px;margin: 0 auto;">
						 <input type="button" name="PDF" id="pdf8" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
						<table>
					<tr>
						<td><h3 id="revenue"></h3></td>
					</tr>
				</table>
				<div id="demo_jui">
					<table id="RevenueTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th  style="color:darkred">S.No</th>
								<th  style="color:darkred">Desc</th>
								<th  style="color:darkred">Amount</th>
								<th  style="color:darkred">PERCENTAGE OF TOTAL REVENUE</th>
							</tr>
						</thead>
						<tbody>
						<% if(revenuelist!=null && revenuelist.size()>0){
								int j=0;
								for (int i = 0; i < revenuelist.size(); i++){
									Object[] obj = (Object[])revenuelist.get(i);
									j++;%>
									<tr>
									<%	if(obj!=null){%>
											<td align="right" style="color:red"><%=j%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td align="right" style="color:green"><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td align="right" style="color:indigo"><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>2 && obj[2]!=null){%>
											<td align="right" style="color:blue"><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>	
									
									</tr>
						<%		}revenuelist.clear();%>
								 
							
						<%}%>	
						</tbody>
					</table>
				</div>
						
						</div>
						</td>	
							
						</tr>
						<tr width="100%" height="50%">
						<td width="25%" class="contentCA" valign="top"><h3><a href="javascript:dashboardFullview('INVESTIGATION / PROCEDURE (For All Encounter)');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3><div align="left" id="container13" style="min-width: 300px; height: 300px;overflow:scroll; padding-top:2px;margin: 0 auto;">
						<!-- <td width="25%"class="contentCA" valign="top"><h3><a href="javascript:dashboardFullview('INVESTIGATION / PROCEDURE (For All Encounter)');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3><div  id="container13" style="min-width: 300px;width:100%; height: 300px;overflow:scroll; padding-top:2px;"> -->
						
						 <input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
						<table>
					<tr>
						<td><h3 id="invest"></h3></td>
					</tr>
				</table>
				
				<div id="demo_jui">
					<table id="InvestTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th style="color:darkred">S.No</th>
								<th  style="color:darkred">Dept</th>
								<th  style="color:darkred">FTD_Count</th>
								<th  style="color:darkred">FTD_Amount</th>
								<th  style="color:darkred">MTD_Count</th>
								<th  style="color:darkred">MTD_Count_Avg</th>
								<th  style="color:darkred">MTD_Amount</th>
								<th  style="color:darkred">YTD_Count</th>
								<th  style="color:darkred">YTD_Count_Avg</th>
								<th  style="color:darkred">YTD_Amount</th>
								
							</tr>
						</thead>
						<tbody>
						<% if(investigationlist!=null && investigationlist.size()>0){
								int j=0;
								for (int i = 0; i < investigationlist.size(); i++){
									Object[] obj = (Object[])investigationlist.get(i);
									j++;%>
									<tr>
									<%	if(obj!=null){%>
											<td align="right" align="center"  style="color:sienna"><%=j%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td align="right" align="right"  style="color:cornflowerblue"><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td align="right" align="center" style="color:blue"><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>2 && obj[2]!=null){%>
											<td align="right" align="center"  style="color:blue"><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>3 && obj[3]!=null){%>
											<td  align="right" style="color:green"><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>4 && obj[4]!=null){%>
											<td  align="right"  style="color:green"><%=obj[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>5 && obj[5]!=null){%>
											<td  align="right" style="color:green"><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>6 && obj[6]!=null){%>
											<td  align="right" style="color:red"><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>7 && obj[7]!=null){%>
											<td  align="right" style="color:red"><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>8 && obj[8]!=null){%>
											<td align="right"  style="color:red"><%=obj[8].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>	
									
									</tr>
						<%		}investigationlist.clear();%>
								 
							
						<%}%>	
						</tbody>
					</table>
				</div>	</div></td>	
				
				
						<!--<td style="width: 170%;overflow: hidden;display: inline-block;white-space: nowrap"class="contentCA" valign="top"><h3><a href="javascript:dashboardFullview('COLLECTION SUMMARY REPORT');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3><div  id="container14" style="min-width: 300px;width:100%; height: 300px;overflow:scroll; padding-top:2px;"> -->
						<td width="25%" class="contentCA" valign="top"><h3><a href="javascript:dashboardFullview('COLLECTION SUMMARY REPORT');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3><div align="left" id="container14" style="min-width: 300px; height: 300px;overflow:scroll; padding-top:2px;margin: 0 auto;">
						 <input type="button" name="PDF" id="pdfc" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
						<table>
					<tr>
						<td><h3 id="summary"></h3></td>
					</tr>
				</table>
				
				<div id="demo_jui">
					<table id="SummaryTbl" style="display:none" class="display">
						<thead>
							<tr>
								 <th style="color:darkred">S.No</th>
								<th  style="color:darkred">PARTICULARS</th>
								<th  style="color:darkred">FTD</th>
								<th  style="color:darkred">MTD</th>
								<th  style="color:darkred">YTD</th>
								
								
							</tr>
						</thead>
						<tbody>
						<% if(summarylist!=null && summarylist.size()>0){
								int j=0;
								for (int i = 0; i < summarylist.size(); i++){
									Object[] obj = (Object[])summarylist.get(i);
									j++;%>
									<tr>
									<%	if(obj!=null){%>
											<td align="right" style="color:sienna"><%=j%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td align="right" style="color:cornflowerblue"><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>1 && obj[1]!=null){%>
											<td align="right" style="color:blue"><%=obj[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>2 && obj[2]!=null){%>
											<td align="right" style="color:green"><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>3 && obj[3]!=null){%>
											<td align="right" style="color:red"><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>	
									
									</tr>
						<%		}summarylist.clear();%>
								 
							
						<%}%>	
						</tbody>
					</table>
				</div>	</div></td>	
						
							
						</tr>
						
					</table>
			
				<style type="text/css">
					#IndoorTbl td, th {
						font-size: 15px;
					}
					#OutdoorTbl td, th {
						font-size: 15px;
					}
					#InvestTbl td, th {
						font-size: 15px;
					}
					#BedusageTbl td, th {
						font-size: 15px;
					}
					#OpdTbl td, th {
						font-size: 15px;
					}
					#IpdTbl td, th {
						font-size: 15px;
					}
					#DischargeTbl td, th {
						font-size: 15px;
					}
					#DischargeAnalysisTbl td, th {
						font-size: 15px;
					}
					#RevenueTbl td, th {
						font-size: 15px;
					}
					#SummaryTbl td, th {
						font-size: 15px;
					}
					
				</style>
				
				</form>
			</div>
		</div>
	</body>
	</html>