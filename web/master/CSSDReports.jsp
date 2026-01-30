<%@page import="javax.imageio.spi.ServiceRegistry"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodePayerPlanTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterSchemeTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
<%@ page import="com.cgsl.neura.bean.ShedulingDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.TurnAroundConsTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Enumeration"%>
<%@ page import="java.util.Set"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="com.cgsl.neura.utility.TimeDiff"%>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfDate1=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdfDate2=	new SimpleDateFormat("HH:mm");
	tp.saveToken(request);
	Integer loginUserId	= 0;
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
	}
	HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();%>
	<%	ArrayList machineWiseCyclelist	=	new ArrayList();
		if(request.getAttribute("machineWiseCyclelist")!=null){
			machineWiseCyclelist	=	(ArrayList)request.getAttribute("machineWiseCyclelist");
		}
		ArrayList wardWiseList	=	new ArrayList();
		if(request.getAttribute("wardWiseList")!=null){
			wardWiseList	=	(ArrayList)request.getAttribute("wardWiseList");
		}
		ArrayList numberofbreakdownList	=	new ArrayList();
		if(request.getAttribute("numberofbreakdownList")!=null){
			numberofbreakdownList	=	(ArrayList)request.getAttribute("numberofbreakdownList");
		}
		ArrayList resterilizationList	=	new ArrayList();
		if(request.getAttribute("resterilizationList")!=null){
			resterilizationList	=	(ArrayList)request.getAttribute("resterilizationList");
		}
		ArrayList dailyCssdList	=	new ArrayList();
		if(request.getAttribute("dailyCssdList")!=null){
			dailyCssdList	=	(ArrayList)request.getAttribute("dailyCssdList");
		}
		%>
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>		
		<script>
			function set(target) {
				document.searchFormCSSD.dispatch.value	=	target;	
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
			$("#searchFormCSSD").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
					var wind=""; 
					<%	Date fromDate			= null;
						Date toDate				= null;
						String reportCategory	= null;
						if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf1.format(fromDate)%>';
					<%	}
						if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate		=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf1.format(toDate)%>';
					<%	}
						if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
							reportCategory	=	(String)request.getAttribute("reportCategory");%>
							$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
							document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();	
					<%	}						
						if(reportCategory!=null && reportCategory.equals("MachineWiseCycleReport")){%>
							MachineWiseCycleReport();
							document.getElementById('MachineWiseCycleReportTbl').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("WardWiseSetDetailReport")){%>
							WardWiseSetdetailsReport();
							//document.getElementById('WardWiseSetdetailsColumns').style.display	=	"table";
							document.getElementById('WardWiseSetdetailsReport').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("NumberofbreakdownsReports")){%>
							NumberofbreakdownsReport();
							document.getElementById('NumberofbreakdownsReport').style.display	=	"table";
					<%  } 
						if(reportCategory!=null && reportCategory.equals("ResterilizationReports")){%>
							ResterilizationReport();
							document.getElementById('ResterilizationReport').style.display	=	"table";
					<%  }  
						if(reportCategory!=null && reportCategory.equals("DailyCSSDstockReport")){%>
							DailyCSSDstockReport();
							document.getElementById('DailyCSSDstockReport').style.display	=	"table";
					<%  } %>
			});	
			
		
			function MachineWiseCycleReport(){
				str = 'Machine Wise Cycle Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MachineWiseCycleReportTbl','<%=userName%>');
				});
				$("#MachineWiseCycleReportTbl").dataTable( {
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
								"aoColumns": [	{ "sName": "SNo" },
												{ "sName": "Machine Name" },
												{ "sName": "Cycle No" },
												{ "sName": "Start time" },
												{ "sName": "End time" },
												{ "sName": "Date" }												
											 ]
				});
			}
			
			function WardWiseSetdetailsReport(){
				str = 'Ward Wise Setdetails Report';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#WardWiseSetdetailsReport','<%=userName%>');
			});
				$("#WardWiseSetdetailsReport").dataTable( {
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
								"aoColumns": [	{ "sName": "SNo" },
												{ "sName": "Date and Time" },
												{ "sName": "Set Name" },
												{ "sName": "Set ID" },
												{ "sName": "Issued by" },
												{ "sName": "Issued by" },
												{ "sName": "Issued by" },
												{ "sName": "Issued by" },
												{ "sName": "Issued by" },
												{ "sName": "Issued by" },
												{ "sName": "Received by"},
												{ "sName": "Received by"}
											]
							});
			}
			
			function NumberofbreakdownsReport(){
				str = 'Number of breakdowns Report';
				str = 'Number of breakdowns Report';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#NumberofbreakdownsReport','<%=userName%>');
			});
				$("#NumberofbreakdownsReport").dataTable( {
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
								"aoColumns": [	{ "sName": "SNo" },
												{ "sName": "Date" },
												{ "sName": "Machine Name" },
												{ "sName": "Logged Date & Time" },
												//{ "sName": "Completed Date & Time" },
												{ "sName": "Complaint"}
											 ]
							});
			}
			
			function ResterilizationReport(){
				str = 'Resterilization Report';
			$("#pdf").live('click',function()
			{
				generatePDF(true,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#ResterilizationReport','<%=userName%>');
			});
				$("#ResterilizationReport").dataTable( {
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
								"aoColumns": [	{ "sName": "SNo" },
												{ "sName": "Date" },
												{ "sName": "Machine name" },
												{ "sName": "Set Name"},
												{ "sName": "Set ID" },
												{ "sName": "Quantity" },
												{ "sName": "Microbiologist"},
												/* { "sName": "CSSD Incharge" }		 */									
											]
							});
			}
			
			function DailyCSSDstockReport(){
				str = 'Daily CSSD stock Report';
			$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DailyCSSDstockReport','<%=userName%>');
			});
				$("#DailyCSSDstockReport").dataTable( {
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
								"aoColumns": [	{ "sName": "SNo" },
												{ "sName": "Date" },
												{ "sName": "Set Id"},
												{ "sName": "Set Code"},
												{ "sName": "Set Code"},
												{ "sName": "Set Code"},
												{ "sName": "Set Code"},
												{ "sName": "quantity"}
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
			
			function exportToExcelFun(val) {
			//str="reportCategory";
				if(val=="DailyCSSDstockReport"){
						$j('#DailyCSSDstockReport').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val.toUpperCase()
									+ "  From Date  "
									+ "  To Date  "
									+  ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				if(val=="MachineWiseCycleReport"){
						$j('#MachineWiseCycleReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val.toUpperCase()
									+ "  From Date  "
									+ "  To Date  "
									+  ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="NumberofbreakdownsReports"){
						$j('#NumberofbreakdownsReport').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val.toUpperCase()
									+ "  From Date  "
									+ "  To Date  "
									+  ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="WardWiseSetDetailReport"){
						$j('#WardWiseSetdetailsReport').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val.toUpperCase()
									+ "  From Date  "
									+ "  To Date  "
									+  ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
				
				if(val=="ResterilizationReports"){
						$j('#ResterilizationReport').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val.toUpperCase()
									+ "  From Date  "
									+ "  To Date  "
									+  ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				}
			}
			
			
			
			
			
		</script>
	</head>
	<body >
		<div id="content">            
			<div id="wrapper_report" >
				<div style="" id="titletxt">
					<h3>CSSD Reports</h3>    
				</div>
				<form id="searchFormCSSD" name="searchFormCSSD" action="cssdReportsAction.do" method="post">		
							<table>
								<tr>
									<td>CSSD Report Category<span class="mandatory">*</span></td>
									<td><select style="width:120px;background-color: #ECF6C3;" name="reportCategory" id="reportCategory" class="validate[required]" >	
											<option value="">Select</option>
									<%		try {
												Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"Cssd");
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String id			=	""; 
												String desc			=	"";
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	listOfIds.get(i).toString();
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id.trim()%>"> <%=desc%></option>					 
									<%				}
												}
											}catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select>
									</td>
									<td id="fromDateLbl">From Date<span id="frmDt" class="mandatory">*</span></td>
									<td>
										<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
										<input type="hidden" name="frDate" id="frDate"/>
									</td>
									<input type="hidden" name="frTime" id="frTime"/></td>
									<td id="toDateLbl">To Date<span  id="toDte" class="mandatory">*</span></td>
									<td>
										<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
										<input type="hidden" name="tDate" id="tDate"/>	
										<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('printOPDReports')" />
										<input type="reset" id="reset" name="reset" value="Reset" />
									</td>
									<input type="hidden" name="tDate" id="tDate"/>	</td>
									<input type="hidden" name="tTime" id="tTime"/>	</td>
								</tr>
							</table>
							<table width="100%">								
								<tr>
									<th class="tblFooters" align="right" colspan="2">
										<input type="hidden" id="dispatch" name="dispatch" />
									</th>
								</tr>
							</table>
							<table>
								<tr align="center">
									<td><h3 id="rprtText"></h3></td>
								</tr>
							</table>
							<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun(document.getElementById('reportCategory').value)">
			<input type="button" name="PDF" id="pdf" value="Save to PDF" align="right" style="text-align: right;float:right;"/>
			<div id="demo_jui">
		        <table id="MachineWiseCycleReportTbl" style="display:none" class="display" width="centre">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Date</th><th>Machine Name</th><th>Cycle No.</th><th>Start Time</th><th>End Time</th>
						</tr>
		            </thead>
		            <tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("MachineWiseCycleReport") && machineWiseCyclelist!=null && machineWiseCyclelist.size()>0){ 
							for (int i = 0; i < machineWiseCyclelist.size(); i++){
								Object[] obj	=	(Object[])machineWiseCyclelist.get(i);	%>
								  <tr>
								<%	if(obj!=null){%>
										<td align="center"><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(obj.length>0 && obj[0]!=null){%>
										<td align="center"><%=sdf.format((Date)obj[0])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>1 && obj[1]!=null){%>
										<td align="center"><%=obj[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(obj.length>2 && obj[2]!=null){%>
											<td align="center"><%=obj[2].toString()%></td>
									<%	}else{%>
											<td></td>
								<% }
								if(obj.length>3 && obj[3]!=null){%>
											<td align="center"><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
								<% }if(obj.length>=4 && obj[4]!=null){%>
										<td align="center"><%=obj[4].toString()%></td>
								<%	}
									else{%>
										<td></td>
								<%	}%>
								  </tr>
					<% 		}
						} %>
		            </tbody>
		        </table>
			
				<table id="WardWiseSetdetailsReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Requested Date and Time</th><th>Set Id</th><th>Set Code</th><th>Set Name</th><th>Requested By</th><th>Issued By</th><th>Issued Qty</th><th>To Nursing station</th><th>Issued date and time</th><th>Received By</th><th>Received date </th>
						</tr>
		            </thead>
		            <tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("WardWiseSetDetailReport") && wardWiseList!=null && wardWiseList.size()>0){ 
							for (int i = 0; i < wardWiseList.size(); i++){
								Object[] edt	=	(Object[])wardWiseList.get(i);	%>
								<tr>
								<%	if(edt!=null){%>
										<td align="center"><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(edt.length>0 && edt[0]!=null){%>
										
										<td align="center"><%=sdfDate1.format(edt[0])%></td>
								<%	}
									else{ %>
										<td></td>
								<%	}
									if(edt.length>1 && edt[1]!=null){%>
										<td align="center"><%=edt[1].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>2 && edt[2]!=null){%>
										<td align="center"><%=edt[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt.length>3 && edt[3]!=null){%>
										<td align="center"><%=edt[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(edt.length>=4 && edt[4]!=null){%>
										<td align="center"><%=edt[4].toString()%></td>
								<%	}
									else{%>
										<td></td>
										<%	}
								if(edt.length>=5 && edt[5]!=null){%>
										<td align="center"><%=edt[5].toString()%></td>
								<%	}
									else{%>
										<td></td>
										<%	}
								if(edt.length>=6 && edt[6]!=null){%>
										<td align="center"><%=edt[6].toString()%></td>
								<%	}
									else{%>
										<td></td>
										<%	}
								if(edt.length>=7 && edt[7]!=null){%>
										<td align="center"><%=edt[7].toString()%></td>
								<%	}
									else{%>
										<td></td>
										<%	}
								if(edt.length>=8 && edt[8]!=null){%>
										<td align="center"><%=sdfDate.format(edt[8])%></td>
								<%	}
									else{%>
										<td></td>
										<%	}
								if(edt.length>=9 && edt[9]!=null){%>
										<td align="center"><%=edt[9].toString()%></td>
								<%	}
									else{%>
										<td></td>
										<%	}
								if(edt.length>=10 && edt[10]!=null){%>
										<td align="center"><%=sdf.format(edt[10])%></td>
								<%	}
									else{%>
										<td></td>
										
								<%	} %>
								</tr>
					<% 		}
						} %>
		            </tbody>
		        </table>
				
				<table id="NumberofbreakdownsReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Date</th><th>Machine Name</th><th>Logged Date & Time</th><th>Completed Date & Time</th><!--<th>Complaint</th>-->
		                </tr>
		            </thead>
		            <tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("NumberofbreakdownsReports") && numberofbreakdownList!=null && numberofbreakdownList.size()>0){ 
							for (int i = 0; i < numberofbreakdownList.size(); i++){
								Object[] nbr	=	(Object[])numberofbreakdownList.get(i);		 %>
								<tr>
								<%	if(nbr!=null){%>
										<td align="center"><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(nbr.length>0 && nbr[0]!=null){%>
										<td align="center"><%=sdf.format((Date)nbr[0])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(nbr.length>1 && nbr[1]!=null){%>
									<td align="center"><%=nbr[1].toString()%></td>
							<%	}else{%>
									<td></td>
								<%	}if(nbr.length>2 && nbr[2]!=null){%>
										<td align="center"><%=nbr[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(nbr.length>3 && nbr[3]!=null){%>
										<td align="center"><%=nbr[3]%></td>
								<%	}else{%>
										<td></td>
								
								<%	}%>
								</tr>
					<% 		}
						} %>
		            </tbody>
		        </table>
				<table id="ResterilizationReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Date</th><th>Machine Name</th><th>Set Name</th><th>Set Id</th>
							<th>Quantity</th><th>Microbiologist</th>
						</tr>
		            </thead>
		            <tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("ResterilizationReports") && resterilizationList!=null && resterilizationList.size()>0){ 
							int k=0;
							for (int i = 0; i < resterilizationList.size(); i++){
								Object[] edt1	=	(Object[])resterilizationList.get(i);		 %>
								<tr>
								<%	if(edt1!=null){%>
										<td align="center"><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt1.length>0 && edt1[0]!=null){%>
										<td align="center"><%=sdf.format((Date)edt1[0])%></td>
										
								<%	}else{%>
										<td></td>
								<%		}if(edt1.length>1 && edt1[1]!=null){%>
									<td align="center"><%=edt1[1].toString()%></td>
							<%	}
									else{%>
									<td></td>
								<%  }
									if(edt1.length>2 && edt1[2]!=null){%>
									<td align="center"><%=edt1[2]%></td>
								<%		}else{%>
									<td></td>
								<%	}
									if(edt1.length>3 && edt1[3]!=null){%>
										<td align="center"><%=edt1[3]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt1.length>4 && edt1[4]!=null){%>
										<td align="center"><%=edt1[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(edt1.length>=5 && edt1[5]!=null){%>
										<td align="center"><%=edt1[5].toString()%></td>
								<%		}else{%>
									<td></td>
								<%	}
									k++;%>
									
								</tr>
					<% 		}
						} %>
		            </tbody>
		        </table>
				
				<table id="DailyCSSDstockReport" style="display:none" class="display">
		            <thead>
		                <tr>
		                    <th>S.No.</th><th>Date</th><th>Set Id</th><th>Set Code</th><th>Set Name</th><th>Quantity</th><th>Batch No.</th><th>Expiry</th>
						</tr>
		            </thead>					
		            <tbody>
		          		<% if(reportCategory!=null && reportCategory.equals("DailyCSSDstockReport") && dailyCssdList!=null && dailyCssdList.size()>0){ 
		          			int l=1;
							for (int i = 0; i < dailyCssdList.size(); i++){
								Object[] dcsr	=	(Object[])dailyCssdList.get(i);	 %>
								<tr>
									<%	if(dcsr!=null){%>
											<td align="center"><%=l%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(dcsr.length>0 && dcsr[0]!=null){%>
											<td align="center"><%=sdf.format(dcsr[0])%></td>											
									<%	}else{%>
											<td></td>
									<%		}
										if(dcsr.length>1 && dcsr[1]!=null){%>
											<td align="center"><%=dcsr[1].toString()%></td>
									<%	}else{%>
											<td></td>
									<%  }if(dcsr.length>2 && dcsr[2]!=null){%>
											<td align="center"><%=dcsr[2].toString()%></td>
									<%	}else{%>
											<td></td>
									<%  }
										if(dcsr.length>3 && dcsr[3]!=null){%>
											<td align="center"><%=dcsr[3]%></td>
									<%	}else{%>
											<td></td>
									<%	}
									if(dcsr.length>4 && dcsr[4]!=null){%>
											<td align="center"><%=dcsr[4]%></td>
									<%	}else{%>
											<td></td>
									<%	}
									if(dcsr.length>5 && dcsr[5]!=null){%>
											<td align="center"><%=dcsr[5]%></td>
									<%	}else{%>
											<td></td>
									<%	}
									if(dcsr.length>6 && dcsr[6]!=null){%>
											<td align="center"><%=sdf.format(dcsr[6])%></td>
									<%	}else{%>
											<td></td>
									<%	}
									l++;%>
								</tr>
					<% 		}
						} %>
		            </tbody>
		        </table>
				
				 
			</div>
			<style type="text/css">
				
				#MachineWiseCycleReportTbl td, th {
					font-size: 10px;
				}
				#WardWiseSetdetailsReport td, th {
					font-size: 10px;
				}
				#NumberofbreakdownsReport td, th {
					font-size: 10px;
				}
				#ResterilizationReport td, th {
					font-size: 10px;
				}
				#DailyCSSDstockReport td, th {
					font-size: 10px;
				}
			</style>	
		</form>
	</div>
  </div>