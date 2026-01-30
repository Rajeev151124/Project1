<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import=" java.lang.Math" %>
<%@page import="com.cgsl.neura.bean.IndentVO"%>
<%@ page import="com.cgsl.neura.hrBean.EmpShiftDetailsTimingsTbl" %>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@ page import="com.cgsl.neura.hrBean.EmpMonthAttendanceTbl" %>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="com.cgsl.neura.hrBean.EmployeeDetailsVO"%>
<%@ page import="java.util.Set"%>
<%@ page import="java.util.Date"%>
<jsp:useBean id="shiftForm" class="com.cgsl.neura.hrBean.EmpShiftDetailsTimingsTbl" scope="page" />
<jsp:useBean id="levForm" class="com.cgsl.neura.hrBean.EmpMonthAttendanceTbl" scope="page" />
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />

<%  HrUtility util1 = HrUtility.getInstance(); 
	TokenProcessor tp		=	TokenProcessor.getInstance();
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
	String userName		=	session1.getAttribute("LoginUser").toString();
%>
		<%	ArrayList list	=	new ArrayList();
		if(request.getAttribute("finalList")!=null){
			list	=	(ArrayList)request.getAttribute("finalList");
			System.out.println("----finalListsree-----"+list.size());
		}
		
	%>

<html>
	<head>
		<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
		<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
	
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>		
	
		
		<style>
			A:link {color:black;}
			A:visited {color:black;}
			A:active {color:black;}
			A:hover {color: red;}
		</style>
		<script>
			$(document).ready(function() {		
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				
				$("#ppForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				
				
			});
			function set(target){
				document.saveForm.dispatch.value	=	target;
			}
			
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Payroll Process</h3>
				</div> 
			<form name="ppForm" id="ppForm"  method="post" action="payrollProcessAction.do">
					<div class="webfx-main-body">
						<!-- begin tab pane -->
					
							<script type="text/javascript">
							//	tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );
							</script>
							<!--  BEGIN OF Payroll Process -->
							
							
								<script type="text/javascript">
								//	tabPane.addTabPage( document.getElementById( "usage-page" ) );
								</script>
								<script>
									$(function() {
										$('#startDate').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
									   
									   $('#endDate').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
								   });
								</script>
								
								
								<script>		
									$(function() {
												$('#Month').datepicker({ 
													maxDate: new Date,
													changeMonth: true,
													changeYear: true,
													dateFormat: 'dd/mm/yy',
													onSelect: function(date){
														var dates = date.split('/');
														var lastDate = new Date(dates[2], dates[1], 0);
														var y = lastDate.getFullYear(), 
														m = lastDate.getMonth(),
														d = lastDate.getDate();
														m = ('0'+ (m+1)).slice(-2);
														$('#Month').val(m+'/'+y);
													 }
													});								   
												});
									
									
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#ppEmpId" ).autocomplete({
											minLength: 3,
											source: "hrAjaxAction.do?dispatch=searchEmployeeDetails",
											open: function(event, ui) {
											$(this).autocomplete("widget").css({
												"width": 600
											});					
											},
											select: function( event, ui ) {
												$(" #ppEmpId ").val( ui.item.id );												
												document.getElementById("ppEmpId").readOnly=true;
												
												
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("ppEmpId").value='';
													
													
													
													return false;
												}
											}
										}).keyup(function() {
											var isValid = false;
											for (i in validOptions) {
												if (validOptions[i]==(this.value.slice(-1))) {
													isValid = true;
												}
											}
											if (isValid) {
												this.value = previousValue
											} else {
												previousValue = this.value;
											}
										}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
											return $( "<li>" )
											.append( "<a>" + item.id + "-" + item.name + "</a>" )
											.appendTo( ul );
											
										};	
													
												
									});
									//
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#empIdRange1" ).autocomplete({
											minLength: 3,
											source: "hrAjaxAction.do?dispatch=searchEmployeeDetails",
											open: function(event, ui) {
											$(this).autocomplete("widget").css({
												"width": 600
											});					
											},
											select: function( event, ui ) {
												$(" #empIdRange1 ").val( ui.item.id );												
												document.getElementById("empIdRange1").readOnly=true;
												
												
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("empIdRange1").value='';
													
													
													
													return false;
												}
											}
										}).keyup(function() {
											var isValid = false;
											for (i in validOptions) {
												if (validOptions[i]==(this.value.slice(-1))) {
													isValid = true;
												}
											}
											if (isValid) {
												this.value = previousValue
											} else {
												previousValue = this.value;
											}
										}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
											return $( "<li>" )
											.append( "<a>" + item.id + "-" + item.name + "</a>" )
											.appendTo( ul );
											
										};	
													
												
									});
									//
									//
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#empIdRange2" ).autocomplete({
											minLength: 3,
											source: "hrAjaxAction.do?dispatch=searchEmployeeDetails",
											open: function(event, ui) {
											$(this).autocomplete("widget").css({
												"width": 600
											});					
											},
											select: function( event, ui ) {
												$(" #empIdRange2 ").val( ui.item.id );												
												document.getElementById("empIdRange2").readOnly=true;
												
												
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("empIdRange2").value='';
													
													
													
													return false;
												}
											}
										}).keyup(function() {
											var isValid = false;
											for (i in validOptions) {
												if (validOptions[i]==(this.value.slice(-1))) {
													isValid = true;
												}
											}
											if (isValid) {
												this.value = previousValue
											} else {
												previousValue = this.value;
											}
										}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
											return $( "<li>" )
											.append( "<a>" + item.id + "-" + item.name + "</a>" )
											.appendTo( ul );
											
										};	
													
												
									});
									//
									
									  function abc(empid){
										
											if(document.getElementById("ppEmpId").value){
														document.getElementById("empIdRange1").disabled 			= 	true;
														document.getElementById("empIdRange2").disabled 			= 	true;
														document.getElementById("mulPrint").disabled 			= 	true;	
														document.getElementById("TestRun").disabled 			= 	true;
														document.getElementById("mulPrintsInSingleDoc").disabled 			= 	true;

											}	
											if(document.getElementById("empIdRange1").value){
														document.getElementById("ppEmpId").disabled 			= 	true;
														document.getElementById("authPrint").disabled 			= 	true;													

											}	
											
									   }
							   function setPPDts(target){
											
												if(document.getElementById("ppEmpId").value==''){
													
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Pay Roll Process', 
															message:  'Please Mention Employee Id', 
															timeout:   2000 
														});
														return false;
													}
												
												if(document.getElementById("Month").value==''){
													
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Pay Roll Process', 
														message:  'Please Enter Month', 
														timeout:   2000 
													});
													return false;
												}
												
										   if(document.getElementById("ppEmpId").value){
											
											  document.ppForm.dispatch.value=target;
											  document.ppForm.submit();
														 }else{
											  return false;
										  }
										
									} 
									
							   function setPPDts1(target){											
												if(document.getElementById("Month").value==''){
													
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Pay Roll Process', 
														message:  'Please Enter Month', 
														timeout:   2000 
													});
													return false;
												}
												
												if((document.getElementById("ppEmpId").value=='') && (document.getElementById("empIdRange1").value=='' && document.getElementById("empIdRange2").value=='') && (document.getElementById("department").value=='') ) {
													
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Pay Roll Process', 
														message:  'Please Select any one ', 
														timeout:   2000 
													});
													return false;
												}
												document.ppForm.dispatch.value=target;
												document.ppForm.submit();												
									} 
									  function printBill(empid){
										  // wind 
											  window.open("Prints/EmployeeReport"+empid+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
											 //wind.window.focus();
												}
										
									function mulPrintBill(employeeId){
										//alert("-----"+employeeId);
										//window.open("Prints/EmployeeReport"+employeeId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
											 //wind.window.focus();
										//alert(employeeId);	
										var str	=	employeeId.split("@");
										//alert("-----"+str.length);
										for(var i=0;i<str.length-2;i++){
											var wind1="";
											wind1 = window.open("Prints/EmployeeReport"+str[i]+".pdf","Report"+i,"toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
											// window.print("Prints/PatientReport"+patientId+".pdf");
											//wind1.window.focus();
										}	 
											 
											 
									}
									function MulPrintsBillInSingleDoc(empid1){
										//	var wind1=""; 
											  // wind 
												 window.open("Prints/EmployeeReport1.pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
												 //wind.window.focus();
										}
									$(document).ready(function(){
										<%		if(request.getAttribute("empid") != null){
														String id = request.getAttribute("empid").toString(); %>
														printBill('<%=id%>');// it is stock issue ID
														

										<%		}	%>
										<%		if(request.getAttribute("empIdlist") != null){
														
													//System.out.println("////////////////////"+request.getAttribute("empIdlist"));
														String id = request.getAttribute("empIdlist").toString(); %>
														mulPrintBill('<%=id%>');
												
										<%	}%>
										<%		if(request.getAttribute("empid1") != null){
											String id1 = request.getAttribute("empid1").toString(); %>
											
											MulPrintsBillInSingleDoc('<%=id1%>');

							<%		}	%>
											
									
									<% if(request.getAttribute("status")!=null){
											String status =(String)request.getAttribute("status");%>
											jQuery.blockUI( { 
									            theme:     true, 
									            title:    'Employee', 
									            message:  '<%=status%>', 
									            timeout:   2000 
									        });
									<%  } %>
									
								
								
									
									<%	String empIdRange1		= "";
										String empIdRange2			= "";
										String advanceCategory= "";
										Date Month=null;
										if(request.getAttribute("empIdRange1")!=null && !request.getAttribute("empIdRange1").equals("")){
											empIdRange1	=	request.getAttribute("empIdRange1").toString();%>
											document.getElementById('empIdRange1').value='<%=empIdRange1%>';
											document.getElementById('frempIdRange1').value='<%=empIdRange1%>';
											
									<%	}
										if(request.getAttribute("empIdRange2")!=null && !request.getAttribute("empIdRange2").equals("")){
											empIdRange2	=	request.getAttribute("empIdRange2").toString();%>
											document.getElementById('empIdRange2').value='<%=empIdRange2%>';
											document.getElementById('frempIdRange2').value='<%=empIdRange2%>';
									<%	}
									if(request.getAttribute("Month")!=null && !request.getAttribute("Month").equals("")){
											Month	=	(Date)request.getAttribute("Month");%>
											document.getElementById('Month').value='<%=sdf1.format(Month)%>';
											
									<%	}
										if(request.getAttribute("EmplyoeeExcelReport")!=null && !request.getAttribute("EmplyoeeExcelReport").equals("")){
											advanceCategory	=	(String)request.getAttribute("EmplyoeeExcelReport");%>
											
											$("#EmplyoeeExcelReport option[value='<%=advanceCategory%>']").attr("selected","selected");
											document.getElementById("rprtText").innerHTML='Emplyoee Report';
									<%  }
										if(!advanceCategory.equals("") && advanceCategory.equals("EmplyoeeExcelAdvanceReport")){%>
										emplyoeeExcelAdvanceReport();
											
											document.getElementById('EmplyoeeExcelTbl').style.display	=	"table";
									<%	}%>
								});		
									
								function emplyoeeExcelAdvanceReport(){
										
										str = 'Emplyoee Excel Report';
									$("#pdf").live('click',function()
									{
										generatePDF(false,str+' ','From : '+ document.getElementById('frempIdRange1').value +'  To : '+document.getElementById('frempIdRange2').value,'#EmplyoeeExcelTbl','<%=userName%>');
									});
										$("#EmplyoeeExcelTbl").dataTable( {
											"oTableTools" : {
												"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
												"aButtons" : [ {
													"sExtends" : "xls",
													"sTitle" : str.toUpperCase()
															+ "  Employee ID Range From  "
															+ document.getElementById('frempIdRange1').value
															+ "  Employee ID Range To  "
															+ document.getElementById('frempIdRange2').value,
													"bShowAll" : false
												} ]
											},
														"sDom": 'W T<"clear">lfrtip',
														"bJQueryUI": true,
														"sPaginationType": "full_numbers",
														"aoColumns": [	
																		
																		{ "sName": "EmployeeID" },
																		{ "sName": "Employee Name" },
																		{ "sName": "Present Days" },
																		{ "sName": "weekOff" },
																		{ "sName": "lop" },
																		{ "sName": "el" },
																		{ "sName": "sl" },
																		{ "sName": "cl" },
																		{ "sName": "grandTotal" },
																		{ "sName": "totalAmount" },
																		{ "sName": "totalDeduction" },
																		{ "sName": "totalDeduction1" },
																		{ "sName": "Desgination" },
																		{ "sName": "Department" },
																		{ "sName": "Bank A/C No." },
																		{ "sName": "bankBranch" },
																		{ "sName": "totalWorkedDays" },
																		{ "sName": "houseRent" },
																		{ "sName": "convAllowance" },
																		{ "sName": "eduAllowance" },
																		{ "sName": "medicalAllowance" },
																		{ "sName": "transportAllowance" },
																		{ "sName": "mealCoupon" },
																		{ "sName": "otherAllowance" },
																		{ "sName": "splAllowance" },
																		{ "sName": "basicSalary" },
																		{ "sName": "pf" },
																		{ "sName": "employeePf" },
																		{ "sName": "professionalTax" },
																		{ "sName": "insurance" },
																		{ "sName": "tds" },
																		{ "sName": "otherDeduction" },
																		{ "sName": "pfNo" },
																		{ "sName": "dateOfJoining" },
																		{ "sName": "TotalDaysofpresentMonth" },
																		{ "sName": "PerDaySalary" },
																		{ "sName": "totalmonthsalary" },
																		{ "sName": "totalmonthLop" },
																		{ "sName": "AMOUNT1" },
																		{ "sName": "AMOUNT2" },
																		{ "sName": "NetPay" },
																		{ "sName": "TotalSalary" }
																		
																	 ]
																		 
													});
									}
							 
									function reSetPersonal() {
										document.getElementById("ppEmpId").value		=	"";
										document.getElementById("Month").value		=	"";
									//	document.getElementById("ppStartDate").value		=	"";
									//	document.getElementById("ppEndDate").value		=	"";
										document.getElementById("empIdRange1").value		=	"";
										document.getElementById("empIdRange2").value		=	"";
										document.getElementById("ppEmpId").disabled 			= 	false;
										document.getElementById("empIdRange1").disabled 			= 	false;
										document.getElementById("empIdRange2").disabled 			= 	false;
										document.getElementById("authPrint").disabled 			= 	false;
										document.getElementById("mulPrint").disabled 			= 	false;
										document.getElementById("ppEmpId").readOnly 			= 	false;
										document.getElementById("empIdRange1").readOnly 			= 	false;
										document.getElementById("empIdRange2").readOnly 			= 	false;
										document.getElementById("TestRun").disabled 			= 	false;
										document.getElementById("mulPrintsInSingleDoc").disabled 			= 	false;

									}
									

								</script>
									<table width="100%" border="0">
										<tr>
											<td colspan="11"> 
												<table width="100%">
													<tbody>
														<tr align="left">
															<td>										
															<fieldset class="step">
															<legend>Salary Procedure</legend>
															</fieldset>
															</td>
														</tr>
													</tbody>
												</table> 
												
												<table width="50%" align="center" border="0">
																						
													<tr>
														<td  width="25%" align="right">Employee Id<span class="mandatory">*</span></td>
														<td ><input type="text" id="ppEmpId" name="ppEmpId" onBlur="abc(this.value)"/></td>
														
														
													</tr>	
													<tr>
														<td  width="25%" align="right">Month<span class="mandatory">*</span></td>
														<td><input type="text" id="Month" name="Month" class="input_field_medium validate[required,past[now]] text-input datepicker"/></td>
														
													</tr>
													<tr>
														<td width="25%" align="right">Department </td>
														<td><select  id="department" name="department" class="input_field_mdropdown validate[required]" >
											              <option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util1.getDepartmentType();
												                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												                              int id				=	0; 
												                              String desc			=	"";
												                              if(listOfIds != null) {
													                             for(int i=0;i<listOfIds.size();i++) {
														                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														                             desc 		    = 	ht.get(id).toString();	%>
														                            <option value="<%=id%>"> <%=desc%></option>					 
									                              <%		}}}catch(Exception ex) {
													                          ex.printStackTrace();} 	%> </select>
													    </td>	
													</tr>													
													<tr>
														<td  width="25%" align="right">Employee Id Range From<span class="mandatory">*</span></td>
														<td><input type="text" id="empIdRange1" name="empIdRange1" onBlur="abc(this.value)"/></td>
														<input type="hidden" name="frempIdRange1" id="frempIdRange1"/>
														<td  width="25%" align="right">Employee Id Range To<span class="mandatory">*</span></td>
														<td><input type="text" id="empIdRange2" name="empIdRange2" /></td>
														<input type="hidden" name="frempIdRange2" id="frempIdRange2"/>
														
													</tr>															
												
												
													<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
													
													<tr align="right">
														<td colspan="100" width="25%" align="right">
															

																<input type="submit" id="TestRun" name="TestRun"  title="Run is used for getting one month Total Employee's data in Grid as well as Excel download" value="Run" onclick="setPPDts1('MultipleEmpExcelPP')" />
																<input type="hidden" id="EmplyoeeExcelReport" name="EmplyoeeExcelReport" value="Emplyoee Excel Advance Report"/>
																<input 	type="button" id="authPrint" name="authPrint"  onclick="setPPDts('PrintPP');"  value="Print" title="Print is used for getting one month single Employee data in PDF Print"/>
																<input 	type="button" id="mulPrint" name="mulPrint"  onclick="setPPDts1('MultipleEmpPrintPP');"  value="Multiple Prints" title="MultiplePrints is used for getting one month Total Employee's data in individual PDF Prints EmployeeId wise"/>
																<input 	type="button" id="mulPrintsInSingleDoc" name="mulPrintsInSingleDoc"  onclick="setPPDts1('MultiplePrintsInSingleDoc');"  value="Multiple Prints In Single Doc" title="MultiplePrintsInSingleDoc is used for getting one month Total Employee's data in single PDF Print"/>
																<input type='button'  id ="reset" value="Reset" name="reset"  onclick="reSetPersonal()"/>
														
														</td>
													</tr>
												</table>
											</td>
										</tr>										
									</table>
									<input type="hidden" id="ppSalaryEmpId" name="ppSalaryEmpId" />
									<input type="hidden" id="ppId" name="ppId"/>
									<input type="hidden" id="pId" name="pId"   />
									
									</div>
									
													
							
		
					
			<table width="100%">								
						
				
								<table>
									<tr align="center">
										<td><h3 id="rprtText"></h3></td>
									</tr>
								</table>
			
		<div id="demo_jui">
			<div style="height:250px; width:1050px; overflow-x:scroll ; overflow-y: scroll; padding-bottom:10px;">
		        <table id="EmplyoeeExcelTbl" style="display:none" class="display">
		            <thead>
		                <tr>
		          
							<th>EmployeeID</th>
							<th>Employee Name</th>
							<th>Present Days</th>
							<th>WeekOff</th>
							<th>Lop</th>
							<th>El</th>
							<th>Sl</th>
							<th>Cl</th>
							<th>GrandTotal</th>
							<th>TotalAmount</th>
							<th>TotalDeduction</th>
							<th>TotalDeduction1</th>
							<th>Desgination</th>
							<th>Department</th>
							<th>Bank A/C No.</th>
							<th>BankBranch</th>
							<th>TotalWorkedDays</th>
							<th>HouseRent</th>
							<th>ConvAllowance</th>
							<th>EduAllowance</th>
							<th>MedicalAllowance</th>
							<th>TransportAllowance</th>
							<th>MealCoupon</th>
							<th>OtherAllowance</th>
							<th>SplAllowance</th>
							<th>BasicSalary</th>
							<th>Pf</th>
							<th>EmployeePf</th>
							<th>ProfessionalTax</th>
							<th>Insurance</th>
							<th>Tds</th>
							<th>OtherDeduction</th>
							<th>PfNo</th>
							<th>DateOfJoining</th>
							<th>TotalDaysofpresentMonth</th>
							<th>PerDaySalary</th>
							<th>Totalmonthsalary</th>
							<th>TotalmonthLop</th>
							<th>AMOUNT1</th>
							<th>AMOUNT2</th>
							<th>NetPay</th>
							<th>TotalSalary</th>

							
		                </tr>
		            </thead>
		            <tbody>
		          		<% if(list!=null && list.size()>0){ 
							System.out.println("----finalListif-----"+list.size());
							
							int i=0;
								Iterator it 	=	list.iterator();
								while(it.hasNext()){
									i++;
									EmployeeDetailsVO  fvo 	=(EmployeeDetailsVO)it.next();
									System.out.println("----fvo.getEmployeeId-----"+fvo.getEmployeeId());
									%>
							<tr> 
									<%	if(fvo.getEmployeeId()!=null && !fvo.getEmployeeId().equals("")){%>
												<td><%=fvo.getEmployeeId()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getEmpName()!=null && !fvo.getEmpName().equals("")){%>
												<td><%=fvo.getEmpName()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getPresentDays()!=null && !fvo.getPresentDays().equals("")){%>
												<td><%=fvo.getPresentDays()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getWeekOffs()!=null && !fvo.getWeekOffs().equals("")){%>
												<td><%=fvo.getWeekOffs()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getTotalWorkedDays()!=null && !fvo.getTotalWorkedDays().equals("")){%>
												<td><%=fvo.getTotalWorkedDays()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getLopDays()!=null && !fvo.getLopDays().equals("")){%>
												<td><%=fvo.getLopDays()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getEl()!=null && !fvo.getEl().equals("")){%>
											<td><%=fvo.getEl()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getSl()!=null && !fvo.getSl().equals("")){%>
											<td><%=fvo.getSl()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getCl()!=null && !fvo.getCl().equals("")){%>
											<td><%=fvo.getCl()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getGrandTotal()!=null && !fvo.getGrandTotal().equals("")){%>
											<td><%=fvo.getGrandTotal()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getTotalAmount()!=null && !fvo.getTotalAmount().equals("")){%>
											<td><%=fvo.getTotalAmount()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getTotalDeduction()!=null && !fvo.getTotalDeduction().equals("")){%>
											<td><%=fvo.getTotalDeduction()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getTotalDeduction1()!=null && !fvo.getTotalDeduction1().equals("")){%>
											<td><%=fvo.getTotalDeduction1()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getDesignDesc()!=null && !fvo.getDesignDesc().equals("")){%>
											<td><%=fvo.getDesignDesc()%></td>
										<%  }else{%>
												<td></td>
										<%  }

											if(fvo.getDeptHrDesc()!=null && !fvo.getDeptHrDesc().equals("")){%>
											<td><%=fvo.getDeptHrDesc()%></td>
										<%  }else{%>
												<td></td>
										<%  }

											if(fvo.getBankAc()!=null && !fvo.getBankAc().equals("")){%>
											<td><%=fvo.getBankAc()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getBankBranch()!=null && !fvo.getBankBranch().equals("")){%>
											<td><%=fvo.getBankBranch()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getHouseRent()!=null && !fvo.getHouseRent().equals("")){%>
											<td><%=fvo.getHouseRent()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getConvAllowance()!=null && !fvo.getConvAllowance().equals("")){%>
											<td><%=fvo.getConvAllowance()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getEduAllowance()!=null && !fvo.getEduAllowance().equals("")){%>
											<td><%=fvo.getEduAllowance()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getMedicalAllowance()!=null && !fvo.getMedicalAllowance().equals("")){%>
											<td><%=fvo.getMedicalAllowance()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getTransportAllowance()!=null && !fvo.getTransportAllowance().equals("")){%>
											<td><%=fvo.getTransportAllowance()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getMealCoupon()!=null && !fvo.getMealCoupon().equals("")){%>
											<td><%=fvo.getMealCoupon()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getOtherAllowance()!=null && !fvo.getOtherAllowance().equals("")){%>
											<td><%=fvo.getOtherAllowance()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getSplAllowance()!=null && !fvo.getSplAllowance().equals("")){%>
											<td><%=fvo.getSplAllowance()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getBasicSalary()!=null && !fvo.getBasicSalary().equals("")){%>
											<td><%=fvo.getBasicSalary()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getEpf()!=null && !fvo.getEpf().equals("")){%>
											<td><%=fvo.getEpf()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getEmployeePf()!=null && !fvo.getEmployeePf().equals("")){%>
											<td><%=fvo.getEmployeePf()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getProfessionalTax()!=null && !fvo.getProfessionalTax().equals("")){%>
											<td><%=fvo.getProfessionalTax()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getInsurance()!=null && !fvo.getInsurance().equals("")){%>
											<td><%=fvo.getInsurance()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getTds()!=null && !fvo.getTds().equals("")){%>
											<td><%=fvo.getTds()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getOtherDeduction()!=null && !fvo.getOtherDeduction().equals("")){%>
											<td><%=fvo.getOtherDeduction()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getPfNo()!=null && !fvo.getPfNo().equals("")){%>
											<td><%=fvo.getPfNo()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getDateOfJoining()!=null && !fvo.getDateOfJoining().equals("")){%>
											<td><%=fvo.getDateOfJoining()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getTotalDaysofpresentMonth()!=null && !fvo.getTotalDaysofpresentMonth().equals("")){%>
											<td><%=fvo.getTotalDaysofpresentMonth()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getPerDaySalary()!=null && !fvo.getPerDaySalary().equals("")){%>
											<td><%=fvo.getPerDaySalary()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getTotalmonthsalary()!=null && !fvo.getTotalmonthsalary().equals("")){%>
											<td><%=fvo.getTotalmonthsalary()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getTotalmonthLop()!=null && !fvo.getTotalmonthLop().equals("")){%>
											<td><%=fvo.getTotalmonthLop()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getAMOUNT1()!=null && !fvo.getAMOUNT1().equals("")){%>
											<td><%=fvo.getAMOUNT1()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getAMOUNT2()!=null && !fvo.getAMOUNT2().equals("")){%>
											<td><%=fvo.getAMOUNT2()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getNetPay()!=null && !fvo.getNetPay().equals("")){%>
											<td><%=fvo.getNetPay()%></td>
										<%  }else{%>
												<td></td>
										<%  }
											if(fvo.getTotalSalary()!=null && !fvo.getTotalSalary().equals("")){%>
											<td><%=fvo.getTotalSalary()%></td>
										<%  }else{%>
												<td></td>
										<%  }


											%>
									</tr>
							<%	}
							
						} %>
						
								
						</tbody>
					</table>
					<input type="hidden" id="dispatch" name="dispatch" />
				
			
				

		</div>		
	
	</div>
	</table>
	<style type="text/css">
				#EmplyoeeExcelTbl td, th {
					font-size: 10px;
				}
		</style>
	</form>
	
							<!--  End Of Payroll Process Tab    -->
						
					
				
		</div>
	</div>
	</body>
	
	</html>
