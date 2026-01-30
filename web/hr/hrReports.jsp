<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterSchemeTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="java.text.DecimalFormat" %>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDateTime	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	DecimalFormat df     	= 	new DecimalFormat("#0.00");
	Integer loginUserId	= 0;
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
	}
	tp.saveToken(request);
	
	HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();
%>       
	<%	ArrayList list	=	null;
		int size=0; 
		if(request.getAttribute("detailsList")!=null){
			list	=	(ArrayList)request.getAttribute("detailsList");
			size	=	list.size();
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
			

			function dynCalendar() {
				//alert("dynCalendar");
				$('#validFrom').datepicker({ 
					//maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#validTo').datepicker({ 
					//minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
			}
			
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%	Date fromDate		= null;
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
			<%	}if(request.getAttribute("validFrom")!=null && !request.getAttribute("validFrom").equals("")){
					fromDate	=	(Date)request.getAttribute("validFrom");%>
					document.getElementById('validFrom').value='<%=sdf.format(fromDate)%>';
					document.getElementById('frDate').value='<%=sdf1.format(fromDate)%>';
			<%	}if(request.getAttribute("validTo")!=null && !request.getAttribute("validTo").equals("")){
					toDate		=	(Date)request.getAttribute("validTo");%>
					document.getElementById('validTo').value='<%=sdf.format(toDate)%>';
					document.getElementById('tDate').value='<%=sdf1.format(toDate)%>';
			<%	}if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
					reportCategory	=	(String)request.getAttribute("reportCategory");%>
					$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
					document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();	
					//$("#reportCategory option[value='']").attr("selected","selected");
			<%	}						
				  if(reportCategory!=null && reportCategory.equals("ESIReport")){%>
					esiReportFun();
					document.getElementById('esiReportTbl').style.display	=	"table";
			<%  } if(reportCategory!=null && reportCategory.equals("KYCReport")){%>
					kycReportFun(); 
					document.getElementById('kycReportTbl').style.display	=	"table";
			<%  } if(reportCategory!=null && reportCategory.equals("ProbationListReport")){%>
					 probationListReportFun();
					document.getElementById('ProbationListReportTbl').style.display	=	"table";
			<%  }if(reportCategory!=null && reportCategory.equals("EPFReport")){%>
					epfReportFun();   
					document.getElementById('epfReportTbl').style.display	=	"table";
			<%  } if(reportCategory!=null && reportCategory.equals("IncrementListReport")){%>
					 IncrementListReportFun();
					document.getElementById('IncrementListReportTbl').style.display	=	"table";
			<%  } if(reportCategory!=null && reportCategory.equals("PaySheetReport")){%>
					 PaySheetReportFun();
					 document.getElementById('PaySheetReportTbl').style.display	=	"table";
			<%  }  if(reportCategory!=null && reportCategory.equals("NetSalaryReport")){%>
						NetSalaryReportFun();
					 document.getElementById('NetSalaryReportTbl').style.display	=	"table";
			<%  } 	%>	
			});	
			
			
			var str = '';
			function esiReportFun(){
			str = 'ESI Report';
				$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#esiReportTbl','<%=userName%>');
			});
				
				$("#esiReportTbl").dataTable( {
					"oTableTools": {
						"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons": [
											{
												"sExtends": "xls",
												"sTitle": "EMPLOYEE ESI Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
												"bShowAll": false
											}
										]
									},
					"sDom": 'W T<"clear">lfrtip',
					"bJQueryUI": true,
					"sPaginationType": "full_numbers",
					"aoColumns": [	{ "sName": "SNo" },
									{ "sName": "employee_id" },
									{ "sName": "employee_name" },
									{ "sName": "esi" },
									{ "sName": "gross" },
									{ "sName": "esi ded employe" },
									{ "sName": "esi ded employer" },									
									{ "sName": "working_days" },
									{ "sName": "generate_by" },
									{ "sName": "generate_date" }
								 ],
				});
			}
			
			function kycReportFun(){
				str = 'KYC Report';
					$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#kycReportTbl','<%=userName%>');
				});
					
					$("#kycReportTbl").dataTable( {
						"oTableTools": {
							"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons": [
												{
													"sExtends": "xls",
													"sTitle": "EMPLOYEE KYC Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
													"bShowAll": false
												}
											]
										},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "SNo" },
										{ "sName": "employee_id" },
										{ "sName": "employee_name" },
										{ "sName": "bank_no" },
										{ "sName": "aadhar_no" },									
										{ "sName": "pan_no" },
										{ "sName": "dob" },
										{ "sName": "generate_by" },
										{ "sName": "generate_date" }
									 ],
					});
				}
			
			function probationListReportFun(){
				str = 'Probation List Report';
					$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#kycReportTbl','<%=userName%>');
				});
					
					$("#ProbationListReportTbl").dataTable( {
						"oTableTools": {
							"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons": [
												{
													"sExtends": "xls",
													"sTitle": "Probation List Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
													"bShowAll": false
												}
											]
										},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "SNo" },
										{ "sName": "employee_id" },
										{ "sName": "employee_name" },
										{ "sName": "department" },
										{ "sName": "date_of_join" },									
										{ "sName": "conformation_date" },
										{ "sName": "generate_by" },
										{ "sName": "generate_date" }
									 ],
					});
				}
			
			function epfReportFun(){
				str = 'EPF Report';
					$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#epfReportTbl','<%=userName%>');
				});
					
					$("#epfReportTbl").dataTable( {
						"oTableTools": {
							"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons": [
												{
													"sExtends": "xls",
													"sTitle": "EPF Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
													"bShowAll": false
												}
											]
										},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "SNo" },
										{ "sName": "employee_id" },
										{ "sName": "employee_name" },
										{ "sName": "employee_pf_no" },	
										{ "sName": "employee_uan" },
										{ "sName": "basic salary" },
										{ "sName": "EPF" },
										{ "sName": "fpf" },									
										{ "sName": "emp pension" },
										{ "sName": "generate_by" },
										{ "sName": "generate_date" }
									 ],
					});
				}
			
			function IncrementListReportFun(){
				str = 'Increment List Report';
					$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#IncrementListReportTbl','<%=userName%>');
				});
					
					$("#IncrementListReportTbl").dataTable( {
						"oTableTools": {
							"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons": [
												{
													"sExtends": "xls",
													"sTitle": "Increment List Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
													"bShowAll": false
												}
											]
										},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "SNo" },
										{ "sName": "employee_id" },
										{ "sName": "employee_name" },
										{ "sName": "date_of_join" },	
										{ "sName": "increment_date" },
										{ "sName": "generate_by" },
										{ "sName": "generate_date" }
									 ],
					});
				}
			
			function PaySheetReportFun(){
				str = 'Pay Sheet Report';
					$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#PaySheetReportTbl','<%=userName%>');
				});
					
					$("#PaySheetReportTbl").dataTable( {
						"oTableTools": {
							"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons": [
												{
													"sExtends": "xls",
													"sTitle": "Pay Sheet Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
													"bShowAll": false
												}
											]
										},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "SNo" },
										{ "sName": "employee_id" },
										{ "sName": "employee_name" },
										{ "sName": "date_of_join" },	
										{ "sName": "increment_date" },
										{ "sName": "generate_by" },
										{ "sName": "generate_date" }
									 ],
					});
		}
			
			function NetSalaryReportFun(){
				str = 'Net Salary Report';
					$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#NetSalaryReportTbl','<%=userName%>');
				});
					
					$("#NetSalaryReportTbl").dataTable( {
						"oTableTools": {
							"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons": [
												{
													"sExtends": "xls",
													"sTitle": "Net Salary Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
													"bShowAll": false
												}
											]
										},
						"sDom": 'W T<"clear">lfrtip',
						"bJQueryUI": true,
						"sPaginationType": "full_numbers",
						"aoColumns": [	{ "sName": "SNo" },
										{ "sName": "employee_id" },
										{ "sName": "employee_name" },
										{ "sName": "date_of_join" },	
										{ "sName": "increment_date" },
										{ "sName": "generate_by" },
										{ "sName": "generate_date" }
									 ],
					});
		}	
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>HR Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="hrReportsAction.do" method="post">		
					<table>
						<tr>
						<td>Report Category<span class="mandatory">*</span></td>
							<td><select style="background-color: #ECF6C3;width:120px;" name="reportCategory" id="reportCategory" class="validate[required]" > <!-- onChange="category(this.value);" -->	
									<option value="">Select</option>
							<%		try {
										Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"HR");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										String id			=	""; 
										String desc			=	"";
										if(listOfIds != null) {
											int listOfIdsSize=	listOfIds.size();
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
							
							<td id="fromDateLbl">From Date<span class="mandatory">*</span></td>
							<td id="fromDateTxt"><input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
							 <input type="hidden" name="frDate" id="frDate"/></td>
							<td  id="toDateLbl">To Date<span class="mandatory">*</span></td>
							<td id="toDateTxt"><input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
							<input type="hidden" name="tDate" id="tDate"/></td>
							
							<td id="vdFrom" style="display:none">From Date<span class="mandatory">*</span></td>
							<td id="vFrom" style="display:none"><input type="text" id="validFrom" name="validFrom" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate]] text-input datepicker"/></td>
							   <input type="hidden" name="vFDate" id="vFDate"/></td>
							   
							<td id="vdTo" style="display:none">To Date<span class="mandatory">*</span></td>
							<td id="vTo" style="display:none"><input type="text" id="validTo" name="validTo" style="background-color: #ECF6C3;"  class="input_field_medium validate[required,custom[custdate],future[#validFrom]] text-input datepicker"/></td>
							   <input type="hidden" name="vTDate" id="vTDate"/></td>
							<td>
						</tr>
					</table>
					<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('printReports')" />
								<input type="reset" id="reset" name="reset" value="Reset" />
								<input type="hidden" id="dispatch" name="dispatch" />
								
							</th>
						</tr>
					</table>
					
					<table>
						<tr>
							<td><h3 id="rprtText"></h3></td>
						</tr>
					</table>
					<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
					<div id="demo_jui">
					<table id="esiReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No.</th>
								<th>Employee Id</th>
								<th>Employee Name</th>
								<th>ESI No.</th>
								<th>Gross</th>
								<th>ESI DEDUCTION(EMPLOYEE)</th>
								<th>ESI DEDUCTION(EMPLOYER)</th>
								<th>Working Days</th>	
								<th>Generated By</th>
								<th>Generated Date</th>									
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("ESIReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size;i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									  <tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[1]!=null){
											if(obj[2]!=null){%>
												<td><%=obj[1].toString()+" "+obj[2].toString()%></td>
									<%		}else{%>
												<td><%=obj[1].toString()%></td>
									<%		}%>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[4]!=null){%>
											<td><%=obj[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[4]!=null){	
										double emp = Integer.valueOf(obj[4].toString());
										emp= (emp/1.75);%>										
										<td><%=df.format(emp)%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[4]!=null){	
										double employer = Integer.valueOf(obj[4].toString());
										employer= (employer/4.75);%>										
										<td><%=df.format(employer)%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[5]!=null){	%>
											<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}				
										if(obj[7]!=null){	%>
										<td><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[6]!=null){	%>
										<td><%=sdf.format(obj[6])%></td>
									<%	}else{%>
											<td></td>
									<%	}	%>
									  </tr>
						<% 		}%>
						
							<%} %>
						</tbody>
					</table>	
					
					
					<table id="kycReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No.</th>
								<th>Employee Id</th>
								<th>Employee Name</th>
								<th>Bank No.</th>
								<th>AAdhar No.</th>
								<th>PAN No.</th>
								<th>DOB</th>	
								<th>Generated By</th>
								<th>Generated Date</th>									
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("KYCReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size;i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									  <tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[1]!=null){
											if(obj[2]!=null){%>
												<td><%=obj[1].toString()+" "+obj[2].toString()%></td>
									<%		}else{%>
												<td><%=obj[1].toString()%></td>
									<%		}%>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[4]!=null){%>
											<td><%=obj[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[5]!=null){	%>
										<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[6]!=null){	%>
										<td><%=sdf.format(obj[6])%></td>
									<%	}else{%>
										<td></td>
									<%	}										
										if(obj[7]!=null){	%>
										<td><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[8]!=null){	%>
										<td><%=sdf.format(obj[8])%></td>
									<%	}else{%>
											<td></td>
									<%	}	%>
									  </tr>
							<% 		}%>
						
							<%} %>
						</tbody>
					</table>				
			
					<table id="ProbationListReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No.</th>
								<th>Employee Id</th>
								<th>Employee Name</th>
								<th>Department</th>
								<th>Date of Join</th>
								<th>Confirmation Date</th>	
								<th>Generated By</th>
								<th>Generated Date</th>									
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("ProbationListReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size;i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									  <tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[1]!=null){
											if(obj[2]!=null){%>
												<td><%=obj[1].toString()+" "+obj[2].toString()%></td>
									<%		}else{%>
												<td><%=obj[1].toString()%></td>
									<%		}%>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[4]!=null){%>
											<td><%=sdf.format(obj[4])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[5]!=null){	%>
										<td><%=sdf.format(obj[5])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[6]!=null){	%>
										<td><%=obj[6].toString()%></td>
									<%	}else{%>
										<td></td>
									<%	}										
										if(obj[7]!=null){	%>
										<td><%=sdf.format(obj[7])%></td>
									<%	}else{%>
											<td></td>
									<%	} %>
									  </tr>
							<% 		}%>
						
							<%} %>
						</tbody>
					</table>
					
					<table id="epfReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No.</th>
								<th>Employee Id</th>
								<th>Employee Name</th>
								<th>Employee PF No.</th>
								<th>UAN</th>
								<th>Wages</th>								
								<th>E.P.F</th>
								<th>F.P.F</th>
								<th>EMP PENSION</th>	
								<th>Generated By</th>
								<th>Generated Date</th>									
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("EPFReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size;i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									  <tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[1]!=null){
											if(obj[2]!=null){%>
												<td><%=obj[1].toString()+" "+obj[2].toString()%></td>
									<%		}else{%>
												<td><%=obj[1].toString()%></td>
									<%		}%>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[4]!=null){%>
											<td><%=obj[4].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[5]!=null){	%>
										<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[5]!=null){	
										double epf = Integer.valueOf(obj[5].toString());
										epf= (epf/12);%>										
										<td><%=df.format(epf)%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[5]!=null){	
										double fpf = Integer.valueOf(obj[5].toString());
										fpf= (fpf/8.33);%>										
										<td><%=df.format(fpf)%></td>
									<%	}else{%>
										<td></td>
									<%	}
										if(obj[5]!=null){
										double empPension = Integer.valueOf(obj[5].toString());
										empPension= (empPension/3.67);%>										
										<td><%=df.format(empPension)%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[6]!=null){	%>
										<td><%=obj[6].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[7]!=null){	%>
										<td><%=sdf.format(obj[7])%></td>
									<%	}else{%>
											<td></td>
									<%	}	%>
									  </tr>
							<% 		}%>
						
							<%} %>
						</tbody>
					</table>
					
					
					<table id="IncrementListReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No.</th>
								<th>Employee Id</th>
								<th>Employee Name</th>
								<th>Date of Join</th>
								<th>Increment Due Date</th>
								<th>Generated By</th>
								<th>Generated Date</th>									
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("IncrementListReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size;i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									  <tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[1]!=null){
											if(obj[2]!=null){%>
												<td><%=obj[1].toString()+" "+obj[2].toString()%></td>
									<%		}else{%>
												<td><%=obj[1].toString()%></td>
									<%		}%>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[3]!=null){%>
											<td><%=sdf.format(obj[3])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[4]!=null){%>
											<td><%=sdf.format(obj[4])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[5]!=null){	%>
										<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj[6]!=null){	%>
										<td><%=sdf.format(obj[6])%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									  </tr>
							<% 		}%>
						
							<%} %>
						</tbody>
					</table>
					
					
					<table id="PaySheetReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No.</th>
								<th>Employee Id</th>
								<th>Employee Name</th>
								<th>Date of Join</th>
								<th>Increment Due Date</th>
								<th>Generated By</th>
								<th>Generated Date</th>									
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("PaySheetReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size;i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									  <tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[1]!=null){
											if(obj[2]!=null){%>
												<td><%=obj[1].toString()+" "+obj[2].toString()%></td>
									<%		}else{%>
												<td><%=obj[1].toString()%></td>
									<%		}%>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[3]!=null){%>
											<td><%=sdf.format(obj[3])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[4]!=null){%>
											<td><%=sdf.format(obj[4])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[5]!=null){	%>
										<td><%=obj[5].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj[6]!=null){	%>
										<td><%=sdf.format(obj[6])%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									  </tr>
							<% 		}%>
						
							<%} %>
						</tbody>
					</table>
					
					
					<table id="NetSalaryReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No.</th>
								<th>Employee Id</th>
								<th>Employee Name</th>
								<th>Date of Join</th>
								<th>Increment Due Date</th>
								<th>Generated By</th>
								<th>Generated Date</th>									
							</tr>
						</thead>
						<tbody>
							<% if(reportCategory!=null && reportCategory.equals("NetSalaryReport") && list!=null && list.size()>0){ 
								for (int i = 0; i < size;i++){
									Object[] obj	=	(Object[])list.get(i);	%>
									  <tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[1]!=null){ %>
												<td><%=obj[1].toString()%></td>
									
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[8]!=null){%>
											<td><%=sdf.format(obj[8])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[9]!=null){%>
											<td><%=sdf.format(obj[9])%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj[7]!=null){	%>
										<td><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj[6]!=null){	%>
										<td><%=sdf.format(obj[6])%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
									  </tr>
							<% 		}%>
						
							<%} %>
						</tbody>
					</table>
					
					<%if (list!=null && list.size()>0){
						list.clear();
					}%>
				</div>
				<style type="text/css">
					#esiReportTbl td, th {
						font-size: 10px;
					}
					#kycReportTbl td, th {
						font-size: 10px;
					}
					#ProbationListReportTbl td, th {
						font-size: 10px;
					}
					#epfReportTbl td, th {
						font-size: 10px;
					}
					#IncrementListReportTbl td,th {
						font-size: 10px;
					}
					#PaySheetReportTbl td,th {
						font-size: 10px;
					}
					#NetSalaryReportTbl td,th {
						font-size: 10px;
					}
				</style>
			</form>
		</div>		
</body>