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
<%@page import="com.cgsl.neura.bean.DietReportVo"%>
<%@page import="com.cgsl.neura.bean.SnacksReportVo"%>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />

<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	DecimalFormat df     	= 	new DecimalFormat("#0.00");
	tp.saveToken(request);
	Integer loginUserId	= 0;
	int listSize	=	0;
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
	}
	
	HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();
%>

	<%	ArrayList list	=	null;
		ArrayList listnew	=	null;
		ArrayList listsnack	=	null;
		if(request.getAttribute("PatientExtraRoomServicesList")!=null){
			list		=	(ArrayList)request.getAttribute("PatientExtraRoomServicesList");
			listSize	=	list.size();
		}
		if(request.getAttribute("PatientDietFromBreakfastToLunch")!=null){
			listnew		=	(ArrayList)request.getAttribute("PatientDietFromBreakfastToLunch");
			
		}
		if(request.getAttribute("PatientDietFromSnacksToDinner")!=null){
			listsnack		=	(ArrayList)request.getAttribute("PatientDietFromSnacksToDinner");
			
		}
	%>
	<head>
	<style>
                html, body {
                overflow-y: auto;
                }
                
	</style>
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
						
						if(reportCategory!=null && reportCategory.equals("PatientExtraRoomServicesReport")){%>
							PatientExtraRoomServicesReport();
							document.getElementById('PatientExtraRoomServicesReportTbl').style.display	=	"table";
					<%  }
					if(reportCategory!=null && reportCategory.equals("PatientDietFromBreakfastToLunch")){%>
							PatientDietFromBreakfastToLunchTblFun();
							document.getElementById('PatientDietFromBreakfastToLunchTbl').style.display	=	"table";
					<%  }
					if(reportCategory!=null && reportCategory.equals("PatientDietFromSnacksToDinner")){%>
							PatientDietFromSnacksToDinnerFun();
							document.getElementById('PatientDietFromSnacksToDinnerTbl').style.display	=	"table";
					<%  }%>
							
			});	
			var str;
			function PatientExtraRoomServicesReport(){
				str = 'Patient Extra Room Services Report';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#PatientExtraRoomServicesReportTbl','<%=userName%>');
				});
				$("#PatientExtraRoomServicesReportTbl").dataTable( {
				
					"oTableTools": {
						"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons": [
							
							{
								"sExtends": "xls",
								"sTitle": "Patient Extra Room Services Report"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
								"bShowAll": false
							}
						]
					},					
					"sDom": 'W T<"clear">lfrtip',
					"bJQueryUI": true,
					"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
					"sPaginationType": "full_numbers",
					"aoColumns": [	{ "sName": "Sno" },
									{ "sName": "patientId" },
									{ "sName": "patientName" },
									{ "sName": "Room No" },
									{ "sName": "Order By" },
									{ "sName": "Date" },
									{ "sName": "Item Name" },
									{ "sName": "Quantity" },
									{ "sName": "Rate" },
									{ "sName": "Amount" }
								 ],
						    	"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
									var row	=	aiDisplay.toString().split(",");
									var dietQuantity	=	0;
									var dietPrice		=	0.00;
									var totalDietAmt	=	0.00;
									if(row.length>=1 && aiDisplay.toString()!=""){
										for ( var i=0 ; i<row.length; i++ ){	
											dietQuantity 	= 	aaData[row[i]][7];
											dietPrice 		= 	aaData[row[i]][8];
											totalDietAmt  	= 	totalDietAmt+(dietQuantity*dietPrice);
										}
										document.getElementById("totalDietAmtId").innerHTML=totalDietAmt.toFixed(2);
									}
								}				 
				});
			}
			function PatientDietFromBreakfastToLunchTblFun(){
				str = 'Patient Diet From Breakfast To Lunch';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#PatientDietFromBreakfastToLunchTbl','<%=userName%>');
				});
				$("#PatientDietFromBreakfastToLunchTbl").dataTable( {
				
					"oTableTools": {
						"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons": [
							
							{
								"sExtends": "xls",
								"sTitle": "Patient Diet From Breakfast To Lunch"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
								"bShowAll": false
							}
						]
					},					
					"sDom": 'W T<"clear">lfrtip',
					"bJQueryUI": true,
					"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
					"sPaginationType": "full_numbers",
					"aoColumns": [	{ "sName": "Sno" },
									{ "sName": "patientId" },
									{ "sName": "patientName" },
									{ "sName": "Room No" },
									{ "sName": "Order By" },
									{ "sName": "Date" },
									{ "sName": "Item Name" },
									{ "sName": "Quantity" },
									{ "sName": "Rate" },
									{ "sName": "Rate" },
									{ "sName": "Rate" },
									
									{ "sName": "Amount" }
								 ],
						    	
				});
			}
			
			function PatientDietFromSnacksToDinnerFun(){
				str = 'Patient Diet Report From Snacks  To Dinner';
				$("#pdf").live('click',function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#PatientDietFromSnacksToDinnerTbl','<%=userName%>');
				});
				$("#PatientDietFromSnacksToDinnerTbl").dataTable( {
				
					"oTableTools": {
						"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons": [
							
							{
								"sExtends": "xls",
								"sTitle": "Patient Diet Report From Snacks  To Dinner"+"  From Date  "+document.getElementById('frDate').value+"  To Date  "+document.getElementById('tDate').value,
								"bShowAll": false
							}
						]
					},					
					"sDom": 'W T<"clear">lfrtip',
					"bJQueryUI": true,
					"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
					"sPaginationType": "full_numbers",
					"aoColumns": [	{ "sName": "Sno" },
									{ "sName": "patientId" },
									{ "sName": "patientName" },
									{ "sName": "Room No" },
									{ "sName": "Order By" },
									{ "sName": "Date" },
									{ "sName": "Item Name" },
									{ "sName": "Quantity" },
									{ "sName": "Rate" },
									{ "sName": "episode" },
									{ "sName": "Rate" },
									{ "sName": "Amount" }
								 ],
						    	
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
				if(val=="PatientDietFromBreakfastToLunch"){
						$j('#PatientDietFromBreakfastToLunchTbl').table2excel({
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
				
				
				
				if(val=="PatientDietFromSnacksToDinner"){
						$j('#PatientDietFromSnacksToDinnerTbl').table2excel({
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
				
				
				
				if(val=="PatientExtraRoomServicesReport"){
						$j('#PatientExtraRoomServicesReportTbl').table2excel({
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
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Diet Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="dietReportsAction.do" method="post">		
							<table>
								<tr>
									<td>Diet Report Category<span class="mandatory">*</span></td>
									<td><select style="width:120px;background-color: #ECF6C3;" name="reportCategory" id="reportCategory" class="validate[required]" onchange="trendAnalysisCheck()">	
											<option value="">Select</option>
									<%		try {
												Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"Diet");
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String id			=	""; 
												String desc			=	"";
												int listOfIdsSize	=	listOfIds.size();
												if(listOfIds != null && listOfIds.size()>0) {
													for(int i=0;i<listOfIdsSize;i++) {
														id 			= 	listOfIds.get(i).toString();
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id.trim()%>"> <%=desc%></option>					 
									<%				}
												}
												ht.clear();
											}catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select>
									</td>
									<td>From Date<span class="mandatory">*</span></td>
									<td>
										<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
										<input type="hidden" name="frDate" id="frDate"/>
									</td>
									<td>To Date<span class="mandatory">*</span></td>
									<td>
										<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
										<input type="hidden" name="tDate" id="tDate"/>	
									</td>
								</tr>
								</table>
								<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('printDietReports')" />
			<!-- 								<input type="button" id="printReport" name="printReport" value="Print" onclick="printReports()" /> -->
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
				<table id="PatientExtraRoomServicesReportTbl" style="display:none" class="display">
		            <thead>
		                <tr>
							<th>S.No</th>
							<th>Patient ID</th>
							<th>Patient Name</th>
							<th>Room No</th>
		                    <th>Ordered By</th>
		                    <th>Date</th>
		                    <th>Item Name</th>
		                    <th>Quantity</th>
		                    <th>Rate (Rs.)</th>
		                    <th>Amount (Rs.)</th>
						</tr>
		            </thead>
		            <tbody>
		       	<%	 	Double	totDietAmt	=	0.0;
						if(reportCategory!=null && reportCategory.equals("PatientExtraRoomServicesReport") && list!=null && list.size()>0){ 
							Iterator it	=	list.iterator();
							int i	=	1;
							while(it.hasNext()){
								Integer	quantity	=	0;
								Double	price		=	0.0;
								
								Object[]	obj		=	(Object[]) it.next();
								if(obj!=null){%>
									<tr>
										<td align="center"><%=i%></td>
										<%if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
										<%}else{%>	
											<td></td>
										<%}
										String patientName	=	"";
										if(obj.length>2 && obj[2]!=null){
											patientName = (String) obj[2];
										}
										if(obj.length>3 && obj[3]!=null){
											patientName	=	patientName + " "+ (String)obj[3];
										}%>
										<td><%=patientName%></td>
										<%if(obj.length>1 && obj[1]!=null){%>
											<td><%=obj[1].toString()%></td>
										<%}else{%>	
											<td></td>
										<%}String orderBy	=	"";
										if(obj.length>6 && obj[6]!=null){
											orderBy = (String) obj[6];
										}
										if(obj.length>7 && obj[7]!=null){
											orderBy	=	orderBy + " "+ (String)obj[7];
										}%>
										<td><%=orderBy%></td>
										<%if(obj.length>5 && obj[5]!=null){%>	
											<td><%=sdf.format(obj[5])%></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>4 && obj[4]!=null){%>
											<td><%=obj[4].toString()%></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>9 && obj[9]!=null){
											quantity	=	Integer.parseInt(obj[9].toString());
										%>
											<td align="center"><%=quantity%></td>
										<%}else{%>
											<td></td>
										<%}if(obj.length>8 && obj[8]!=null){
											price	=	Double.parseDouble((obj[8]).toString());
										%>
											<td align="right"><%=df.format(price)%></td>
										<%}else{%>
											<td></td>
										<%}if(price!=null && quantity!=null){
											totDietAmt	=	totDietAmt+(quantity*price);%>
											<td align="right"><%=df.format(quantity*price)%></td>
										<%}else{%>
											<td align="right">0.00</td>
										<%}	%>
									</tr>	
					<%  		}i++;%>
									
					<%		}list.clear();
						}	%>	
							<tfoot>
								<tr bgcolor="#02FA17">
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td><b>Total Rs</b></td>
									<td  align="right" id="totalDietAmtId"></td>
								</tr>
							</tfoot>
					</tbody>
		        </table>
				<table id="PatientDietFromBreakfastToLunchTbl" style="display:none" class="display">
		            <thead>
		                <tr>
						    <th>S no </th>
							<th>Patient Id</th>
							<th>Episode Id</th>
							<th>Patient Name</th>
							<th>Bed </th>
						    <th>DOCTOR NAME </th>
						    <th>Final Diagnosis</th>
							<th>Food allergy</th>
							<th>Diet Code </th>
							<th>Diet Type </th>
							<th>Diet Desc </th>
							
						     <th>Generated Date</th>
							
		                    
						</tr>
		            </thead>
		            <tbody>
		       	<% if(reportCategory!=null && reportCategory.equals("PatientDietFromBreakfastToLunch") && listnew!=null && listnew.size()>0){ 
							int size1=listnew.size();
							
							for (int i = 0; i < size1; i++){
								Object[] obj = (Object[])listnew.get(i);
								
								%>
									
								<tr>
											<td align="center"><%=i+1%></td>

										<%if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>1 && obj[1]!=null){%>
											<td><%=obj[1].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>2 && obj[2]!=null){%>
											<td><%=obj[2].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>3 && obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>4 && obj[4]!=null){%>
											<td><%=obj[4].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>6 && obj[6]!=null){%>
											<td><%=obj[6].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>7 && obj[7]!=null){%>
											<td><%=obj[7].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>8 && obj[8]!=null){%>
											<td><%=obj[8].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>9 && obj[9]!=null){%>
											<td><%=obj[9].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>10 && obj[10]!=null){%>
											<td><%=obj[10].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
											
												</tr>
									
				      <%}
					  }%>	
					</tbody>
		        </table>
				<table id="PatientDietFromSnacksToDinnerTbl" style="display:none" class="display">
		            <thead>
		                <tr>
						    <th>S no </th>
						    <th>Patient Id</th>
								<th>Episode</th>
							<th>Patient Name</th>
						
							<th>Bed </th>
						    <th>DOCTOR NAME </th>
						    <th>Final Diagnosis</th>
							<th>Food allergy</th>
							<th>Diet Code </th>
							<th>Snacks</th>
							<th>Dinner</th>
						    <th>Generated Date</th>
							
		                    
						</tr>
		            </thead>
					  <tbody>
		       	<% if(reportCategory!=null && reportCategory.equals("PatientDietFromSnacksToDinner") && listsnack!=null && listsnack.size()>0){  
							int size1=listsnack.size();
							
							for (int i = 0; i < size1; i++){
								Object[] obj = (Object[])listsnack.get(i);
								
								%>
									
								<tr>
											<td align="center"><%=i+1%></td>

										<%if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>1 && obj[1]!=null){%>
											<td><%=obj[1].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>2 && obj[2]!=null){%>
											<td><%=obj[2].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>3 && obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>4 && obj[4]!=null){%>
											<td><%=obj[4].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>5 && obj[5]!=null){%>
											<td><%=obj[5].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>6 && obj[6]!=null){%>
											<td><%=obj[6].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>7 && obj[7]!=null){%>
											<td><%=obj[7].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>8 && obj[8]!=null){%>
											<td><%=obj[8].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>9 && obj[9]!=null){%>
											<td><%=obj[9].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
										<%if(obj.length>10 && obj[10]!=null){%>
											<td><%=obj[10].toString()%></td>
										<%}else{%>
										<td></td>
										<%}%>
										
											
												</tr>
									
				      <%}
					  }%>	
					</tbody>
		          
		        </table>
		    </div>
		    <style type="text/css">
				#PatientExtraRoomServicesReportTbl td, th {
					font-size: 10px;
				}
				#PatientDietFromBreakfastToLunchTbl td, th {
					font-size: 10px;
				}
				#PatientDietFromSnacksToDinnerTbl td, th {
					font-size: 10px;
				}
			</style>
		    
		</form>
	</div>
  </div>
</body>