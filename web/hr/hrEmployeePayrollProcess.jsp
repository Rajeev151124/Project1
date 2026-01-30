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

<%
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
			<form name="ppForm" id="ppForm"  method="post" action="employeePayrollProcessAction.do">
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
												var date = new Date();
												var currentMonth = date.getMonth();
												var currentDate = date.getDate();
												var currentYear = date.getFullYear();
											   $('#ppStartDate').datepicker({ 
													maxDate: new Date,
													dateFormat: 'dd/mm/yy',
													changeMonth: true,
													changeYear: true,
													yearRange: "-100:+0",
													onClose: function(dateText, inst) {
														$(this).focus();
													}
											   });

											   
											});
											$(function() {
											   $('#ppEndDate').datepicker({ 
													minDate:0,
													dateFormat: 'dd/mm/yy',
													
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
									
									
									  
							   function setPPDts(target){
											
												if(document.getElementById("ppEmpId").value==''){
													
														jQuery.blockUI( { 
															theme:     true, 
															title:    'PayRoll Process', 
															message:  'Please Select Employee Id', 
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
											
												if(document.getElementById("empIdRange1").value==''){
													
														jQuery.blockUI( { 
															theme:     true, 
															title:    'PayRoll Process', 
															message:  'Please Select Employee Id', 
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
										   
										   if(document.getElementById("empIdRange1").value){
											
											  document.ppForm.dispatch.value=target;
											  document.ppForm.submit();
														 }else{
											  return false;
										  }
													
												
									} 
									  function printBill(empid){
										  // wind 
											  window.open("Prints/EmployeeReport"+empid+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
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
									
								
								});	
									
									
									function reSetPersonal() {
										document.getElementById("ppEmpId").value		=	"";
										document.getElementById("Month").value		=	"";
										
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
															<legend>Salary Processing</legend>
															</fieldset>
															</td>
														</tr>
													</tbody>
												</table> 
												
												<table width="50%" align="center" border="0">
																						
													<tr>
														<td  width="25%" align="right">Employee Id<span class="mandatory">*</span></td>
														<td ><input type="text" id="ppEmpId" name="ppEmpId"/></td>
														
														
													</tr>	
													<tr>
														<td  width="25%" align="right">Month<span class="mandatory">*</span></td>
														<td><input type="text" id="Month" name="Month" class="input_field_medium validate[required,past[now]] text-input datepicker"/></td>
														
													</tr>
													
												
													<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
													
													<tr align="right">
														<td colspan="100" width="25%" align="right">
															

																<input 	type="button" id="authPrint" name="authPrint"  onclick="setPPDts('PrintPP');"  value="Print" title="Print is used for getting one month single Employee data in PDF Print"/>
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
									
													
							
		
					
			
								
					
			
					<input type="hidden" id="dispatch" name="dispatch" />
				
			
				

	
	
	
		</form>
	
							<!--  End Of Payroll Process Tab    -->
						
					
				
		</div>
	</div>
	</body>
	
	</html>
