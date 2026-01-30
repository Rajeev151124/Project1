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
			ArrayList ManagementReportList = null;
			ArrayList MonthlyManagementReportList = null;
			ArrayList DoctorDepartmentRevenueReportList = null;
			
			if(request.getAttribute("ManagementReport")!=null){
	    	  ManagementReportList =(ArrayList)request.getAttribute("ManagementReport");
			  System.out.println("******&&&& Size*****"+ManagementReportList.size());
       } if(request.getAttribute("MonthlyManagementReport")!=null){
	    	  MonthlyManagementReportList =(ArrayList)request.getAttribute("MonthlyManagementReport");
			  System.out.println("******&&&& Size*****"+MonthlyManagementReportList.size());
       }if(request.getAttribute("DoctorDepartmentRevenueReport")!=null){
	    	  DoctorDepartmentRevenueReportList =(ArrayList)request.getAttribute("DoctorDepartmentRevenueReport");
			  System.out.println("******&&&& Size*****"+DoctorDepartmentRevenueReportList.size());
       }%>

	 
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
					//alert('<%=reportCategory%>');
					
				document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();	
		  <%	}if(reportCategory!=null && reportCategory.equals("DailyManagementReport")){ %>
	         ManagementReportFun();
			 toggleDateFields('DailyManagementReport');
	        document.getElementById('ManagementReportTbl').style.display = "table"; 
			
			<%}if(reportCategory!=null && reportCategory.equals("MonthDateManagementReport")){ %>
	         monthlyManagementReportFun();
			 toggleDateFields('MonthDateManagementReport');
	        document.getElementById('MonthlyManagementReportTbl').style.display = "table"; 
			
		<%}if(reportCategory!=null && reportCategory.equals("DoctorDepartmentRevenueReport")){ %>
			//alert("anilkumar");
	         DoctorDepartmentRevenueReport();
			toggleDateFields('DoctorDepartmentRevenueReport');
		document.getElementById('DoctorDepartmentRevenueReportTbl').style.display = "table"; 
			<%}%>
	});	
	function ManagementReportFun(){
		str = 'Management Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#ManagementReportTbl','<%=userName%>');
		});
		$("#ManagementReportTbl").dataTable( {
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
						"iDisplayLength"    : -1,
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sno","bSortable":false },
										{ "sName": "Department" },
										{ "sName": "Department" },
									]
					});
	}
	
	function monthlyManagementReportFun(){
		str = ' Monthly Management Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#MonthlyManagementReportTbl','<%=userName%>');
		});
		$("#MonthlyManagementReportTbl").dataTable( {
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
						"iDisplayLength"    : -1,
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "sno","bVisible": false  },
										{ "sName": "Department" },
										{ "sName": "Department" },
									]
					});
	}
	
	function DoctorDepartmentRevenueReport(){
		//alert("anil");
		str = ' Doctor Department Revenue Report';
		$("#pdf").live('click',function()
		{
			generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#DoctorDepartmentRevenueReportTbl','<%=userName%>');
		});
		$("#DoctorDepartmentRevenueReportTbl").dataTable( {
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
						iDisplayLength: -1,
						"aoColumns": [	
										{ "sName": "Department" },
										{ "sName": "Department" },
										{ "sName": "Department" },
										{ "sName": "Department" },
										{ "sName": "Department" },
										{ "sName": "Department" },
										{ "sName": "Department" },
										{ "sName": "Department" },
										{ "sName": "Department" },
										{ "sName": "Department" },
										{ "sName": "Department" },
										{ "sName": "Department" },
										{ "sName": "Department" },
										{ "sName": "Department" },
										{ "sName": "Department" },
										{ "sName": "Department" }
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
				case "MonthDateManagementReport":
						$('#fromDateLbl').hide();
						$('#toDateLbl').hide();					
						$('#fromDate').hide();
						$('#toDate').hide();					
						//$('#frmDt').hide();
						//$('#toDte').hide();
						break; 
				case "DailyManagementReport":
						$('#fromDateLbl').hide();
						$('#toDateLbl').hide();					
						$('#fromDate').hide();
						$('#toDate').hide();					
						//$('#frmDt').hide();
						//$('#toDte').hide();
						break; 
				default:
						$('#toDateLbl').show();	
						$('#toDate').show();
						$('#fromDate').show();
						$("#fromDateLbl").html("From Date <span class=mandatory>*</span>");
						$("#fromDateLbl").show();
	} 
	
}

		function exportToExcelFun(val) {
				
				if(val=="DailyManagementReport"){
						$j('#ManagementReportTbl').table2excel({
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
					if(val=="MonthDateManagementReport"){
						$j('#MonthlyManagementReportTbl').table2excel({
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
					if(val=="DoctorDepartmentRevenueReport"){
						$j('#DoctorDepartmentRevenueReportTbl').table2excel({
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
				
		 	$(document).ready(function(){ 
			
				<%if(request.getAttribute("open1")!=null){%>
					printFile11();
	 				 <%}if(request.getAttribute("open")!=null){%>
					printFile1();
		      <%}if(request.getAttribute("open2")!=null){%>
				printFile12();
			      <%} if(request.getAttribute("status")!=null){%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    ' REPORT', 
						message:  'No records found', 
						timeout:   2000 
					});
				<%		}  %>
				
				$("#searchForm").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
			});
			
			function printFile1(){
				
				var wind1 = window.open("Prints/MTDMANAGEMENTREPORT.pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
			}
	   function printFile11(){printFile12
				
				var wind1 = window.open("Prints/DAILYMANAGEMENTREPORT.pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
			}
	   function printFile12(){
			
			//var wind1 = window.open("Prints/DOCTORWISEREVENUEREPORT.pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		//	wind1.window.focus();
		}
				
				
			
</script>
</head>
<body>
	<div id="content">            
			<div id="wrapper_report" >
				<div style="" id="titletxt">
					<h3>Revenue Reports</h3>    
				</div>
				
			<form id="searchForm" name="searchForm" action="revenueReportAction.do" method="post">
		
		<table>
								<tr>
									<td>Business Report Category<span class="mandatory">*</span></td>
									<td><select style="width:120px;background-color: #ECF6C3;" name="reportCategory" id="reportCategory" class="validate[required]" onchange="toggleDateFields(this.value);" >	
											<option value="">Select</option>
									<%		try {
												Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"REPORTS");
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String id			=	""; 
												String desc			=	"";
												if(listOfIds != null) {
													int listOfIdsSize	=	listOfIds.size();
													for(int i=0;i<listOfIdsSize;i++) {
														
														id 			= 	listOfIds.get(i).toString();
														desc 		= 	ht.get(id).toString();
														//System.out.println(desc);
														%>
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
										<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('revenueReport')" />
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
				
					<table id="ManagementReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th style="display:none">S.No</th><th>Department</th><th>Count</th>
							</tr>
						</thead>
						<tbody>
					<% if(reportCategory!=null && reportCategory.equals("DailyManagementReport") && ManagementReportList!=null && ManagementReportList.size()>0){ 
							int size=ManagementReportList.size();
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])ManagementReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td style='display:none'><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td td align="left"><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="left"><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								
							</tr>
						  <%}
							ManagementReportList.clear();%>
				      <%}%>	
					</tbody>
				</table>
				
				<table id="MonthlyManagementReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th style="display:none">S.No</th><th>Department</th><th>Count</th>
							</tr>
						</thead>
						<tbody>
					<% if(reportCategory!=null && reportCategory.equals("MonthDateManagementReport") && MonthlyManagementReportList!=null && MonthlyManagementReportList.size()>0){ 
							int size=MonthlyManagementReportList.size();
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])MonthlyManagementReportList.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td style='display:none'><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td td align="left"><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td td align="left"><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								
							</tr>
						  <%}
							MonthlyManagementReportList.clear();%>
				      <%}%>	
					</tbody>
				</table>
				
				<table id="DoctorDepartmentRevenueReportTbl" style="display:none" class="display">
						<thead>
							<tr>
			<th>Doctor Name</th><th>Department Name</th><th>No Of OP Fresh Patients</th>
			<th>No Of OP Follow up Patients</th><th>No Of OP Investigations</th>
	<th>No Of OP Procedures</th><th>OP Consultation Revenue</th><th>OP Investigation Revenue</th>
	<th>OP Procedure Revenue</th><th>OP Other Revenue</th><th>No Of IP Patients</th><th>IP Patient Revenue</th><th>OP Pharmacy Count</th><th>OP Pharmacy Revenue</th>
	<th>Registration Count</th><th>Registration Revenue</th> 
					</tr>
						</thead>
						<tbody>
					<% if(reportCategory!=null && reportCategory.equals("DoctorDepartmentRevenueReport") && DoctorDepartmentRevenueReportList!=null && DoctorDepartmentRevenueReportList.size()>0){ 
							int size=DoctorDepartmentRevenueReportList.size();
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])DoctorDepartmentRevenueReportList.get(i);%>
								<tr>
									
								<%	if(bean.length>0 && bean[0]!=null){%>
										<td align="left"><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td align="left"><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>2 && bean[2]!=null){%>
										<td  align="left"><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td  align="left"><%=bean[3]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td align="left"><%=bean[4]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%>
										<td align="left"><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>6 && bean[6]!=null){%>
										<td align="left"><%=bean[6]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>7 && bean[7]!=null){%>
										<td  align="left"><%=bean[7]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>8 && bean[8]!=null){%>
										<td align="left"><%=bean[8]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>9 && bean[9]!=null){%>
										<td align="left"><%=bean[9]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>10 && bean[10]!=null){%>
										<td  align="left"><%=bean[10]%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(bean.length>11 && bean[11]!=null){%>
										<td  align="left"><%=bean[11]%></td>
								<%	}else{%>
										<td></td>
								<%	}
								
								if(bean.length>12 && bean[12]!=null){%>
										<td  align="left"><%=bean[12]%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(bean.length>13 && bean[13]!=null){%>
										<td align="left"><%=bean[13]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>14 && bean[14]!=null){%>
										<td align="left"><%=bean[14]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>15 && bean[15]!=null){%>
										<td align="left"><%=bean[15]%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								
							</tr>
						  <%}
							DoctorDepartmentRevenueReportList.clear();%>
				      <%}%>	
					</tbody>
				</table>
				</div>
			<style type="text/css">
				table .DoctorDepartmentRevenueReportTbl{
  empty-cells: hide;
}

				ManagementReportFun td, th{
				font-size: 10px;	
				}
</style>
			
			
			
	</div>
</body>
						     