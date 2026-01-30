<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterDepartmentTbl" %>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />

<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd-MMM-yyyy(HH:mm)");
	SimpleDateFormat sdf2   =   new SimpleDateFormat("dd/MM/yyyy");
	Date date				=	new Date();
	tp.saveToken(request);
		Integer loginUserId	= 0;
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
	}
	ArrayList list	=	new ArrayList();
	if(request.getAttribute("reportCategoryList")!=null){
		list	=	(ArrayList)request.getAttribute("reportCategoryList");
	}
	HttpSession	session1					=	request.getSession(false);
		String userName		=	session1.getAttribute("LoginUser").toString();
	%>
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		<script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>	
		
		<style>
			.hide{
				visibility: hidden
			}
		</style>
		<script>
			
		function parseDate(str) {
			var mdy = str.split('/')
			return new Date(mdy[2], mdy[1],mdy[0]-1);
		}
		function monthDiff(d1, d2) {
			return (d2-d1)/(1000*60*60*24);
		}
		function set(target) {
			var flag	=	$("#searchForm").validationEngine('validate');
			if(flag){
				var fromDate	=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var reportDesc	=	document.getElementById("reportCategory").value;
				document.searchForm.dispatch.value	=	target;
				document.searchForm.submit();
			}
		}
		$(function() {
			$('#fromDate').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
				onSelect: checkGreaterDate
			});
			$('#toDate').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
				onSelect: checkGreaterDate
			});
		});				
		function checkGreaterDate(){
			var sdate = document.getElementById("fromDate").value;
			
			var edate = document.getElementById("toDate").value;
		
			if(sdate!="" && edate!=""){
			var pattern = new RegExp( /^(((0[1-9]|[12]\d|3[01])\/(0[13578]|1[02])\/((18|19|[2-9]\d)\d{2}))|((0[1-9]|[12]\d|30)\/(0[13456789]|1[012])\/((18|19|[2-9]\d)\d{2}))|((0[1-9]|1\d|2[0-8])\/02\/((18|19|[2-9]\d)\d{2}))|(29\/02\/((1[6-9]|[2-9]\d)(0[48]|[2468][048]|[13579][26])|((16|[2468][048]|[3579][26])00))))$/);
			var match1 = pattern.exec(sdate);
				if (match1 == null){
					document.getElementById("fromDate").value="";
					jQuery.blockUI({ 
						theme:     true,
						message:  'Invalid Date Format', 
						timeout:   2000 
					});
					return false;	
				}
				var match2 = pattern.exec(edate);
				if (match2 == null){
					document.getElementById("toDate").value="";
					jQuery.blockUI({ 
						theme:     true,
						message:  'Invalid Date Format', 
						timeout:   2000 
					});
					return false;	
				}
					var val 		= sdate.split("/");
					var sfinalVal	=	val[2]+'-'+val[1]+'-'+val[0];
					var val2 		= edate.split("/");
					var efinalVal	=	val2[2]+'-'+val2[1]+'-'+val2[0];
					var start = new Date(sfinalVal).getTime(),
					end = new Date(efinalVal).getTime();
					var valueFinal = (end - start) / 86400000;
					if(parseInt(valueFinal)>=0){
					}else{
						document.getElementById("toDate").value="";
						jQuery.blockUI({ 
							theme:     true,
							message:  'To Date should be Greater than From Date', 
							timeout:   2000 
						});
						return false;
					}
			}
		}	
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
					<%	Date fromDate			= null;
						Date toDate			= null;
						String reportCategory	= "";
						String patientId="";
						if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf2.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf2.format(fromDate)%>';
					<%	}
						if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate	=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf2.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf2.format(toDate)%>';
					<%	}
						if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
							reportCategory	=	(String)request.getAttribute("reportCategory");%>
							$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
							document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();	
					<%	}
						if(!reportCategory.equals("") && reportCategory.equals("ComplaintGivenBetweenPeriodOfTime")){%>
						ComplaintGivenBetweenPeriodOfTime();
						document.getElementById('complaintGivenBetweenPeriodOfTimeTbl').style.display	=	"table";
				<%	}
						if(!reportCategory.equals("") && reportCategory.equals("BioMedicalReport")){%>
						 BioMedicalReport();
							document.getElementById('bioMedicalReportTbl').style.display	=	"table";
					<%	}
						if(!reportCategory.equals("") && reportCategory.equals("ComplaintCancelledReport")){%>
						ComplaintCancelledReport();
							document.getElementById('complaintCancelledReportTbl').style.display	=	"table";
					<%	}
						if(!reportCategory.equals("") && reportCategory.equals("PMSSchedulingReport")){%>
						PMSSchedulingReport();
							document.getElementById('pMSSchedulingReportTbl').style.display	=	"table";
					<%	}
						if(!reportCategory.equals("") && reportCategory.equals("PMSServiceReport")){%>
						PMSServiceReport();
							document.getElementById('pMSServiceReportTbl').style.display	=	"table";
					<%	}%>

							
			});			
	
			var str;
			function ComplaintGivenBetweenPeriodOfTime(){	
			str = 'Complaint Given Between Period Of Time';
			$("#pdf").live('click',function()
			{
				generatePDF1(false,str+' ','From Date : '+ document.getElementById('frDate').value +'  To Date : '+document.getElementById('tDate').value,'#complaintGivenBetweenPeriodOfTimeTbl','<%=userName%>',1);
			});
				$("#complaintGivenBetweenPeriodOfTimeTbl").dataTable( {
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									
									{
										"sExtends": "xls",
										"sTitle": "ComplaintGivenBetweenPeriodOfTime"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
									
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "Sno" },
							                {  "sName": "complaintNo" },
											{  "sName": "complaintDesc" },
											{ "sName": "fromDept" },
											{ "sName": "toDept" },
											{ "sName": "complaintGivenBy" },
											{ "sName": "recorderdDateTime"},
											{ "sName": "resolvedDateTime"},
											{ "sName": "tatDiff"},
											{ "sName": "complaintRemarks"},
											{ "sName": "status"},
											{ "sName": "statusRemarks"},
											{ "sName": "updatedBy"},
										    { "sName": "closeBy"}
											
										]
				});
			}
			function BioMedicalReport(){	
			str = 'Bio Medical Report';
				$("#pdf").live('click',function()
			{
				generatePDF1(false,str+' ','From Date :    '+document.getElementById('frDate').value+'  To Date : '+document.getElementById('tDate').value,'#bioMedicalReportTbl','<%=userName%>',1);
			});
				$("#bioMedicalReportTbl").dataTable( {
						"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": "Bio Medical Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
									
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "Sno" },
											{  "sName": "complaintNo"},
											{  "sName": "complaintDesc" },
											{ "sName": "fromDept" },
											{ "sName": "toDept"},
											{ "sName": "equipmentName"},
											{ "sName": "complaintGivenBy" },
											{ "sName": "recorderdDateTime"},
											{ "sName": "resolvedDateTime"},
											{ "sName": "tatDiff"},
											{ "sName": "status"},
											{ "sName": "complaintRemarks" },
											{ "sName": "statusRemarks"}
										]
							
				});
			}
			function ComplaintCancelledReport(){	
			str = 'Complaint Cancelled Report';
				$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +' To :  '+document.getElementById('tDate').value,'#complaintCancelledReportTbl','<%=userName%>');
			});
				$("#complaintCancelledReportTbl").dataTable( {
							"oTableTools": {
								"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
								"aButtons": [
									{
										"sExtends": "xls",
										"sTitle": "Complaint Cancelled Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
										"bShowAll": false
									}
								]
							},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"sPaginationType": "full_numbers",
							"aoColumns": [  {  "sName": "Sno" },
							                {  "sName": "complaintNo"},
											{  "sName": "complaintDesc" },
											{ "sName": "fromDept" },
											{ "sName": "toDept"},
											{ "sName": "equipmentDesc"},
											{ "sName": "complaintGivenBy" },
											{ "sName": "recorderdDateTime"},
											{  "sName": "status" },
											{ "sName": "cancelledBy" },
											{ "sName":  "cancelledDate" },
											{ "sName": "cancelledRemarks"}
										]
							
				});
			}		
			function PMSSchedulingReport(){	
				str = 'PMS Scheduling Report';
				$("#pdf").live('click',function()
				{
					generatePDF1(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#pMSSchedulingReportTbl','<%=userName%>',1);
				});
					$("#pMSSchedulingReportTbl").dataTable( {
								"oTableTools": {
									"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
									"aButtons": [
										
										{
											"sExtends": "xls",
											"sTitle": "PMS Scheduling Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
										
									]
								},
								"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"sPaginationType": "full_numbers",
								"aoColumns": [	{  "sName": "Sno" },
												{  "sName": "equipmentCode" },
												{ "sName": "equipmentDesc" },
												{ "sName": "model" },
												{ "sName": "serialNo" },
												{ "sName": "manufacturer"},
												{ "sName": "dealer"},
												{ "sName": "pmsSchedule"},
												{"sName":"pmsStatus"},
												{"sName":"pmsScheduleDateAndTime"},
												{"sName":"pmsScheduleDoneBy"},
												{"sName":"updateBy"},
												{"sName":"updateDateTime"},
												{"sName":"cancelBy"},
												{"sName":"cancelRemarks"},
												{"sName":"cancelDateTime"},
											]
					});
				}
			function PMSServiceReport(){	
				str = 'PMS Service Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#pMSServiceReportTbl','<%=userName%>');
				});
					$("#pMSServiceReportTbl").dataTable( {
								"oTableTools": {
									"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
									"aButtons": [
										
										{
											"sExtends": "xls",
											"sTitle": "PMS Service Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
											"bShowAll": false
										}
										
									]
								},
								"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"sPaginationType": "full_numbers",
								"aoColumns": [	{  "sName": "Sno" },
												{  "sName": "equipmentCode" },
												{ "sName": "equipmentDesc" },
												{ "sName": "model" },
												{ "sName": "serialNo" },
												{ "sName": "pmsSchedule"},
												{"sName":"pmsStatus"},
												{ "sName": "remarks" },
												{ "sName": "accessoriesUsed" },
												{ "sName": "sparesReplaced"},
												{ "sName": "consumablesUsed/Replaced"},
												{ "sName": "downTime"},
												{"sName":"serviceDoneBy"}
											]
					});
				}
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Complaint Tracking Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="complaintTrackingReportsAction.do" method="post">		
					<table>
						<tr>
							<td>Report Category<span class="mandatory">*</span></td>
									<td><select style="background-color: #ECF6C3;width:120px;" name="reportCategory" id="reportCategory" class="validate[required]"  >	
											<option value="">Select</option>
									<%		try {
												Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"ComplaintReports");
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
							<td id="fromDateLbl" class="fd">From Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="fromDate" readOnly  name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" onblur="checkGreaterDate();"/>
								<input type="hidden" name="frDate" id="frDate"/>
							</td>
							<td id="toDateLbl" class="td">To Date<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="toDate" readOnly  name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" onblur="checkGreaterDate();"/>
								<input type="hidden" name="tDate" id="tDate"/></td>
								<td>
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('displayComplaintTrackingReport')" /></td>
								<td><input type="button" name="PDF" id="pdf" value="PDF to Print"/>
							<input type="button" id="printExcell" name="printReport" value="Direct Excel" onclick="set('complaintTrackingExcellReports')" />
							<input type="reset" id="reset" name="reset" value="Reset" />
								<input type="hidden" id="dispatch" name="dispatch" />
							</td>
						</tr>
						
					</table>
					<table>
						<tr>
							<td><h3 id="rprtText"></h3></td>
						</tr>
					</table>
					<table id="complaintGivenBetweenPeriodOfTimeTbl" style="display:none" class="display">
						<thead>
							    <th>S.No</th>
								<th>Complaint No</th>
								<th>Complaint Desc</th>
								<th>From Department</th>
								<th>To Department</th>
								<th>Complaint Given By</th>
								<th>Recorded Date & Time</th>
								<th>Resolved Date & Time</th>
								<th>TAT Difference</th>
								<th>Complaint Remarks</th>
								<th>Status</th>
								<th>Status Remarks</th>
								<th>Updated By</th>
								<th>Close By</th>
							</tr>
						</thead>
						<tbody>
							<% 	if(!reportCategory.equals("") && reportCategory.equals("ComplaintGivenBetweenPeriodOfTime") && list!=null && list.size()>0){ 
									for(int i = 0; i < list.size(); i++){
										Object[] obj	=	(Object[])list.get(i);%>
										<tr>
												<td align="center"><%=i+1%></td>
										<%	if(obj[0]!=null){%>
													<td><%=obj[0]%></td>
											<%	}else{%>
												<td></td>
											<%	}if(obj[1]!=null){%>
													<td><%=obj[1]%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj[2]!=null){%>
									         	<td><%=obj[2]%></td>
												<%}else{%>
													<td></td>
											<%	}%>
											<%	if(obj[3]!=null){%>
													<td><%=obj[3]%></td>
											<%	}else{%>
													<td></td>
											<%	}	
												if(obj[4]!=null){%>
												<td><%=obj[4]%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj[5]!=null){%>
														<td><%=obj[5]%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj[6]!=null){%>
													<td><%=obj[6]%></td>
												<%}else{%>
													<td></td>
											<%	}if(obj[7]!=null){%>
													<td><%=obj[7].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj[8]!=null){%>
													<td><%=obj[8].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj[9]!=null){%>
													<td><%=obj[9].toString()%></td>
														
											<% 	}else{%>
													<td></td>
											<%	}if(obj[10]!=null){%>
													<td><%=obj[10].toString()%></td>
														
											<% 	}else{%>
													<td></td>
											<%	}if(obj[11]!=null){%>
													<td><%=obj[11].toString()%></td>
														
											<% 	}else{%>
													<td></td>
											<%	}if(obj[16]!=null){%>
													<td><%=obj[16].toString()%></td>
														
											<% 	}else{%>
													<td></td>
											<%	}%>
										
										</tr>
								  <%}%>
									
						<%		}%>
						
						</tbody>
					</table>
					<table id="bioMedicalReportTbl" style="display:none" class="display">
						<thead>
							<tr>  
							    <th> S.No</th>
								<th>Complaint No</th>
								<th>Complaint Desc</th>
								<th>From Department</th>
								<th>To Department</th>
								<th>Equipment Name</th>
								<th>Complaint Given By</th>
								<th>Recorded Date & Time</th>
								<th>Resolved Date & Time</th>
								<th>TAT Difference</th>
								<th>Status</th>
								<th>Complaint Remarks</th>
								<th>Status Remarks</th>
							</tr>
						</thead>
						<tbody>
							<% 	if(!reportCategory.equals("") && reportCategory.equals("BioMedicalReport") && list!=null && list.size()>0){ 
									for(int i = 0; i < list.size(); i++){
											Object[] obj	=	(Object[])list.get(i);%>
											<tr><td align="center"><%=i+1%></td>
											<%	if(obj.length>0 && obj[0]!=null){%>
													<td><%=obj[0].toString()%></td>
											<%	}else{ %>
													<td></td>
											<%	}
												if(obj.length>1 && obj[1]!=null){%>
													<td><%=obj[1].toString()%></td>
											<%	}else{ %>
													<td></td>
											<%	}if(obj.length>2 && obj[2]!=null){%>
											       <td><%=obj[2]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>3 && obj[3]!=null){%>
													<td><%=obj[3]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>4 && obj[4]!=null){%>
											      <td><%=obj[4]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>5 && obj[5]!=null){%>
													<td><%=obj[5]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>6 && obj[6]!=null){%>
													<td><%=obj[6]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>7 && obj[7]!=null){%>
													<td><%=obj[7]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>8 && obj[8]!=null){%>
													<td><%=obj[8]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>9 && obj[9]!=null){%>
													<td><%=obj[9]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>10 && obj[10]!=null){%>
													<td><%=obj[10]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>11 && obj[11]!=null){%>
													<td><%=obj[11]%></td>
											<%	}else{ %>
														<td></td>
											<%	}%>
										</tr>
										
								  <%}%>
						<%		}%>
						</tbody>
					</table>
					
					<table id="complaintCancelledReportTbl" style="display:none" class="display">
						<thead>
							<tr>  <th> S.No</th>
							    <th>Complaint No</th>
								<th>Complaint Desc</th>
								<th>From Department</th>
								<th>To Department</th>
								<th>Equipment Description</th>
								<th>Complaint Given By</th>
								<th>Recorded Date & Time</th>
								<th>Status</th>
								<th>Cancelled By</th>
								<th>Cancelled Date</th>
								<th>Cancelled Remarks</th>
							</tr>
						</thead>
						<tbody>
							<% 	if(!reportCategory.equals("") && reportCategory.equals("ComplaintCancelledReport") && list!=null && list.size()>0){ 
									for(int i = 0; i < list.size(); i++){
										Object[] obj	=	(Object[])list.get(i);%>
										<tr><td align="center"><%=i+1%></td>
											<%	if(obj.length>0 && obj[0]!=null){%>
													<td><%=obj[0].toString()%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>1 && obj[1]!=null){%>
													<td><%=obj[1]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>2 && obj[2]!=null){%>
											<td><%=obj[2]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>3 && obj[3]!=null){%>
													<td><%=obj[3]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>4 && obj[4]!=null){%>
											<td><%=obj[4]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>5 && obj[5]!=null){%>
													<td><%=obj[5]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>6 && obj[6]!=null){%>
													<td><%=obj[6]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>7 && obj[7]!=null){%>
													<td><%=obj[7]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>8 && obj[8]!=null){%>
													<td><%=obj[8]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>9 && obj[9]!=null){%>
													<td><%=obj[9]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>10 && obj[10]!=null){%>
													<td><%=obj[10]%></td>
											<%	}else{ %>
														<td></td>
											<%	}%>
										</tr>
										
								  <%}%>
									<tfoot></tfoot>
						<%		}%>
						</tbody>
					</table>
					<table id="pMSSchedulingReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Equipment Code</th>
								<th>Equipment Description</th>
								<th>Model</th>
								<th>Serial No</th>
								<th>Manufacturer</th>
								<th>Dealer</th>
								<th>PMS Schedule</th>
								<th>PMS Status</th>
								<th>PMS Schedule Date & Time</th>
								<th>PMS Schedule By</th>
								<th>Update By</th>
								<th>Update Date & Time</th>
								<th>Cancel By</th>
								<th>Cancel Remarks</th>
								<th>Cancel Date & Time</th>
								
							</tr>
						</thead>
						<tbody>
							<% 	if(!reportCategory.equals("") && reportCategory.equals("PMSSchedulingReport") && list!=null && list.size()>0){ 
									for(int i = 0; i < list.size(); i++){
										Object[] obj	=	(Object[])list.get(i);%>
										<tr>
												<td align="center"><%=i+1%></td>
										<%	if(obj.length>0 && obj[0]!=null){%>
													<td><%=obj[0].toString()%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>1 && obj[1]!=null){%>
													<td><%=obj[1]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>2 && obj[2]!=null){%>
													<td><%=obj[2]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>3 && obj[3]!=null){%>
													<td><%=obj[3]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>4 && obj[4]!=null){%>
													<td><%=obj[4]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>5 && obj[5]!=null){%>
													<td><%=obj[5]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>6 && obj[6]!=null){%>
													<td><%=obj[6]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>7 && obj[7]!=null){%>
													<td><%=obj[7]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>8 && obj[8]!=null){%>
													<td><%=obj[8]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>9 && obj[9]!=null){%>
													<td><%=obj[9]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>10 && obj[10]!=null){%>
													<td><%=obj[10]%></td>
											<%	}else{ %>
														<td></td>
											<%	}
											if(obj.length>11 && obj[11]!=null){%>
													<td><%=obj[11]%></td>
											<%	}else{ %>
														<td></td>
											<%	}
											if(obj.length>12 && obj[12]!=null){%>
													<td><%=obj[12]%></td>
											<%	}else{ %>
														<td></td>
											<%	}
											if(obj.length>13 && obj[13]!=null){%>
													<td><%=obj[13]%></td>
											<%	}else{ %>
														<td></td>
											<%	}
											if(obj.length>14 && obj[14]!=null){%>
													<td><%=obj[14]%></td>
											<%	}else{ %>
														<td></td>
											<%	}%>
										</tr>
								  <%}%>
									
						<%		}%>
						
						</tbody>
					</table>
					<table id="pMSServiceReportTbl" style="display:none" class="display">
						<thead>
							<tr>
							    <th>S.No</th>
								<th>Equipment Code</th>
								<th>Equipment Description</th>
								<th>Model</th>
								<th>Serial No</th>
								<th>PMS Schedule</th>
								<th>PMS Status</th>
								<th>Remarks</th>
								<th>Accessories Used</th>
								<th>Spares Replaced</th>
								<th>Consumables Used/Replaced</th>
								<th>Down Time</th>
								<th>Service Done By</th>
							</tr>
						</thead>
						<tbody>
							<% 	if(!reportCategory.equals("") && reportCategory.equals("PMSServiceReport") && list!=null && list.size()>0){ 
									for(int i = 0; i < list.size(); i++){
										Object[] obj	=	(Object[])list.get(i);%>
										<tr>
												<td align="center"><%=i+1%></td>
										<%	if(obj.length>0 && obj[0]!=null){%>
													<td><%=obj[0].toString()%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>1 && obj[1]!=null){%>
													<td><%=obj[1]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>2 && obj[2]!=null){%>
													<td><%=obj[2]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>3 && obj[3]!=null){%>
													<td><%=obj[3]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>4 && obj[4]!=null){%>
													<td><%=obj[4]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>5 && obj[5]!=null){%>
													<td><%=obj[5]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>6 && obj[6]!=null){%>
													<td><%=obj[6]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>7 && obj[7]!=null){%>
													<td><%=obj[7]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>8 && obj[8]!=null){%>
													<td><%=obj[8]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>9 && obj[9]!=null){%>
													<td><%=obj[9]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>10 && obj[10]!=null){%>
													<td><%=obj[10]%></td>
											<%	}else{ %>
														<td></td>
											<%	}if(obj.length>11 && obj[11]!=null){%>
													<td><%=obj[11]%></td>
											<%	}else{ %>
														<td></td>
											<%	}
													%>
										</tr>
								  <%}%>
						<%		}%>
						
						</tbody>
					</table>
					<style type="text/css">
						#complaintGivenBetweenPeriodOfTimeTbl td, th {
							font-size: 10px;
						}
						#bioMedicalReportTbl td, th {
							font-size: 10px;
						}
						#complaintCancelledReportTbl td, th {
							font-size: 10px;
						}
						#pMSSchedulingReportTbl td, th {
							font-size: 10px;
						}
						#pMSServiceReportTbl td, th {
							font-size: 10px;
						}
					</style>
				</form>
			</div>
		</div>
	</body>
	