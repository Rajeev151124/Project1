<%@page import="com.cgsl.neura.hrBean.EmpMonthDeductionTbl"%>
<%@page import="com.cgsl.neura.hrBean.EmpYearDeductionTbl"%>
<%@page import="com.cgsl.neura.hrBean.EmpSalaryAddPaymentTbl"%>
<%@page import="com.cgsl.neura.hrBean.DutyRoasterTbl"%>
<%@page import="com.cgsl.neura.hrBean.EmployeeContactDetailsTbl"%>
<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.hrBean.EmployeeQualDetailsTbl" %>
<%@ page import="com.cgsl.neura.hrBean.EmpSalaryDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import=" java.lang.Math" %>
<%@page import="com.cgsl.neura.bean.IndentVO"%>
<jsp:useBean id="form" class="com.cgsl.neura.hrBean.EmployeeProfDetailsTbl" scope="page" />
<jsp:useBean id="dutyForm" class="com.cgsl.neura.hrBean.DutyRoasterTbl" scope="page" />
<jsp:useBean id="addPaymentForm" class="com.cgsl.neura.hrBean.EmpSalaryAddPaymentTbl"></jsp:useBean>
<jsp:useBean id="monthlyDeductionForm" class="com.cgsl.neura.hrBean.EmpMonthDeductionTbl"></jsp:useBean>
<jsp:useBean id="yearlyDeductionForm" class="com.cgsl.neura.hrBean.EmpYearDeductionTbl"></jsp:useBean>
<jsp:useBean id="empSalForm" class="com.cgsl.neura.hrBean.EmpSalaryDetailsTbl" scope="page" />

<% HrUtility util = HrUtility.getInstance(); 
   UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");  
  %>

<html>
	<head>
		<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
		<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/hrEmployee.js"></script>
			<script type="text/javascript" src="js/validations.js"></script>
			<script type="text/javaScript" src="js/ajax.js"></script>
		<style>
			A:link {color:black;}
			A:visited {color:black;}
			A:active {color:black;}
			A:hover {color: red;}
		.div {
			border-collapse: collapse;
			border-color:#4CAF50;
			border: 2px solid #4CAF50;
		}
		.div th {
			background-color: #4CAF50;
			color: white;
		}
		.div tr > td
		{
		  nth-child(even){background-color: #f2f2f2};
		  padding-bottom: 0.5em;
		}
		
		
			select.salPosition {
			width:auto;
			}

			/*IE FIX */
			select#salPosition {
				width:90%;
			}
			
			select.salDepartment {
			width:auto;
			}

			/*IE FIX */
			select#salDepartment {
				width:45%;
			}
			
			select.addPayDepartment {
			width:auto;
			}

			/*IE FIX */
			select#addPayDepartment {
				width:45%;
			}
			
			select.addPayPosition {
			width:auto;
			}

			/*IE FIX */
			select#addPayPosition {
				width:90%;
			}
			
			select.yearlyDepartment {
			width:auto;
			}

			/*IE FIX */
			select#yearlyDepartment {
				width:45%;
			}
			
			select.yearlyPosition {
			width:auto;
			}

			/*IE FIX */
			select#yearlyPosition {
				width:90%;
			}
		</style>
		<script>
			$(document).ready(function() {
				$("#salStructureForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$("#addPayForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$("#monthlyForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$("#yearlyForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});// for non ajax calls
				getSalStructureDts();			
				getAdditionalPaymentsOfEmp();
				getYearlyDedutionsOfEmp();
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
			
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Salary Structure</h3>
				</div> 				
				<div class="webfx-main-body">
					<!-- begin tab pane -->
					<div class="tab-pane" id="article-tab">
						<script type="text/javascript">
							tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );
						</script>
						<!--  BEGIN OF Sale Search  -->
						<form name="salStructureForm" id="salStructureForm"  method="post" action="salaryStructureAction.do">
							<div class="tab-page" id="usage-page" >
								<h2 id="tab1" class="tab">Salary Structure</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "usage-page" ) );
								</script>
								<script>
									function getSalStructureDts(){
										<%if (request.getAttribute("empSalBean")!= null) { 
										    	empSalForm =	(EmpSalaryDetailsTbl)request.getAttribute("empSalBean");												
												if(empSalForm.getEmployeeProfDetailsTbl()!=null){%>
													document.getElementById("salEmpId").value='<%=empSalForm.getEmployeeProfDetailsTbl().getEmployeeId()%>'
													document.getElementById("salEmpId").readOnly=true;
										<%		}else{%>
													document.getElementById("salEmpId").value='';
										<%		}if(empSalForm.getEmpSalaryId()!=null){%>
													document.getElementById("empSalaryId").value='<%=empSalForm.getEmpSalaryId()%>'
													document.getElementById("empSalaryId").readOnly=true;
										<%		}else{%>
													document.getElementById("empSalaryId").value='';
										<%		}if(empSalForm.getEmployeeProfDetailsTbl()!=null){%>
													document.getElementById("salEmpName").value='<%=empSalForm.getEmployeeProfDetailsTbl().getFirstName()%>'
													document.getElementById("salEmpName").readOnly=true;
										<%		}else{%>
													document.getElementById("salEmpName").value='';
										<%		}if(empSalForm.getMasterHrDepartmentTbl()!=null){%>			
													$("select[name='salDepartment'] option[value='<%=empSalForm.getMasterHrDepartmentTbl().getDeptHrId()%>']").attr("selected", true);
													$("select[name='salDepartment'] option[value!='<%=empSalForm.getMasterHrDepartmentTbl().getDeptHrId()%>']").attr("disabled", true);
										<%		}else{%>
													$("select[name='salDepartment'] option[value='']").attr("selected", true);
										<%		}if(empSalForm.getMasterPositionTbl()!=null){%>
													$("select[name='salPosition'] option[value='<%=empSalForm.getMasterPositionTbl().getPositionId()%>']").attr("selected", true);
													$("select[name='salPosition'] option[value!='<%=empSalForm.getMasterPositionTbl().getPositionId()%>']").attr("disabled", true);
										<%		}else{%>
													$("select[name='salPosition'] option[value='']").attr("selected", true);
										<%		}if(empSalForm.getStartDate()!=null){%>
													document.getElementById("salStartDate").value='<%=sdf.format(empSalForm.getStartDate())%>'
													document.getElementById("salStartDate").readOnly=true;
										<%		}else{%>
													document.getElementById("salStartDate").value=''
										<%		}if(empSalForm.getEndDate()!=null){%>
													document.getElementById("salEndDate").value='<%=sdf.format(empSalForm.getEndDate())%>'
													document.getElementById("salEndDate").readOnly=true;
										<%		}else{%>
													document.getElementById("salEndDate").value='';
										<%		}if(empSalForm.getMonCtc()!=null){%>
													document.getElementById("salMntCtc").value='<%=empSalForm.getMonCtc()%>'
										<%		}else{%>
													document.getElementById("salMntCtc").value=''
										<%		}if(empSalForm.getBasicSalary()!=null){%>
													document.getElementById("salBasic").value='<%=empSalForm.getBasicSalary()%>'
										<%		}else{%>
													document.getElementById("salBasic").value=''
										<%		}if(empSalForm.getBasicSalaryPerc()!=null){%>
													document.getElementById("salBasicPerc").value='<%=empSalForm.getBasicSalaryPerc()%>'
										<%		}else{%>
													document.getElementById("salBasicPerc").value=''
										<%		}if(empSalForm.getHouseRent()!=null){%>
													document.getElementById("salHouRent").value='<%=empSalForm.getHouseRent()%>'
										<%		}else{%>
													document.getElementById("salHouRent").value=''
										<%		}if(empSalForm.getHouseRentPerc()!=null){%>
													document.getElementById("salHouRentPerc").value='<%=empSalForm.getHouseRentPerc()%>'
										<%		}else{%>
													document.getElementById("salHouRentPerc").value=''
										<%		}if(empSalForm.getConvAllowance()!=null){%>
													document.getElementById("salConveyance").value='<%=empSalForm.getConvAllowance()%>'
										<%		}else{%>
													document.getElementById("salConveyance").value=''
										<%		}if(empSalForm.getEduAllowance()!=null){%>
													document.getElementById("salEducation").value='<%=empSalForm.getEduAllowance()%>'
										<%		}else{%>
													document.getElementById("salEducation").value=''
										<%		}if(empSalForm.getMedicalAllowance()!=null){%>
													document.getElementById("salMedical").value='<%=empSalForm.getMedicalAllowance()%>'
										<%		}else{%>
													document.getElementById("salMedical").value=''
										<%		}if(empSalForm.getMealCoupon()!=null){%>
													document.getElementById("salMealCoupon").value='<%=empSalForm.getMealCoupon()%>'
										<%		}else{%>
													document.getElementById("salMealCoupon").value=''
										<%		}if(empSalForm.getTransportAllowance()!=null){%>
													document.getElementById("salTransport").value='<%=empSalForm.getTransportAllowance()%>'
										<%		}else{%>
													document.getElementById("salTransport").value=''
										<%		}if(empSalForm.getOtherAllowance()!=null){%>
													document.getElementById("salOther").value='<%=empSalForm.getOtherAllowance()%>'
										<%		}else{%>
													document.getElementById("salOther").value=''
										<%		}if(empSalForm.getPf()!=null){%>
													document.getElementById("salErPf").value='<%=empSalForm.getPf()%>'
										<%		}else{%>
													document.getElementById("salErPf").value=''
										<%		}if(empSalForm.getPfPerc()!=null){%>
													document.getElementById("salErPfPerc").value='<%=empSalForm.getPfPerc()%>'
										<%		}else{%>
													document.getElementById("salErPfPerc").value=''
										<%		}if(empSalForm.getSplAllowance()!=null){%>
													document.getElementById("salSpecial").value='<%=empSalForm.getSplAllowance()%>'
										<%		}else{%>
													document.getElementById("salSpecial").value=''
										<%		}if(empSalForm.getGrandTotal()!=null){%>
													document.getElementById("grossTotal").value='<%=empSalForm.getGrandTotal()%>'
										<%		}else{%>
													document.getElementById("grossTotal").value=''
										<%		} %>													
													document.getElementById('salSave').style.display = 'none';
													document.getElementById('reset').style.display = 'none';
										<%  }else{%>
													salReset();											
													document.getElementById('salUpdate').style.display = 'none';
											<%	}%>										
										}
									
								    $(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#salEmpId" ).autocomplete({
											minLength: 3,
											source: "hrAjaxAction.do?dispatch=searchEmployeeDetails",
											open: function(event, ui) {
											$(this).autocomplete("widget").css({
												"width": 600
											});					
											},
											select: function( event, ui ) {
												$(" #salEmpId ").val( ui.item.id );												
												document.getElementById("salEmpId").readOnly=true;
												$( "#salEmpName" ).val( ui.item.name );
												document.getElementById("salEmpName").readOnly=true;
												$("select#salDepartment option[value='" + ui.item.departmentId + "']").attr("selected",true);
												$("select#salDepartment option[value!='" + ui.item.departmentId + "']").attr("disabled",true);
												$("select#salPosition option[value='" + ui.item.positionId + "']").attr("selected",true);
												$("select#salPosition option[value!='" + ui.item.positionId + "']").attr("disabled",true);
												$( "#salStartDate" ).val( ui.item.startDate );
												document.getElementById("salStartDate").readOnly=true;
												$( "#salEndDate" ).val( ui.item.endDate );
												document.getElementById("salEndDate").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("salEmpId").value='';
													document.getElementById("salEmpName").value='';
													document.getElementById("salDepartment").value='';
													document.getElementById("salPosition").value='';
													document.getElementById("salStartDate").value='';
													document.getElementById("salEndDate").value='';													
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
									function salReset(){
										document.getElementById("salEmpId").value="";
										document.getElementById("salEmpName").value="";
										document.getElementById("salDepartment").value="";
										document.getElementById("salPosition").value="";
										document.getElementById("salStartDate").value="";
										document.getElementById("salEndDate").value="";
										document.getElementById("salEmpId").readOnly=false;
										document.getElementById("salEmpName").readOnly=false;
										document.getElementById("salDepartment").readOnly=false;
										document.getElementById("salPosition").readOnly=false;
										document.getElementById("salStartDate").readOnly=false;
										document.getElementById("salEndDate").readOnly=false;
										
										document.getElementById("salMntCtc").value="";
										document.getElementById("salBasic").value="";
										document.getElementById("salBasicPerc").value="";
										document.getElementById("salHouRent").value="";
										document.getElementById("salHouRentPerc").value="";
										document.getElementById("salConveyance").value="";
										document.getElementById("salEducation").value="";
										document.getElementById("salMedical").value="";
										document.getElementById("salMealCoupon").value="";
										document.getElementById("salTransport").value="";
										document.getElementById("salOther").value="";
										document.getElementById("salErPf").value="";
										document.getElementById("salSpecial").value="";
										document.getElementById("grossTotal").value="";
											
									}
									
									function GetErPfPerc(){
										var basicSalary	=	0;
										var sal	=	13.36;
										var ErPfPerc	=	0;
										if(document.getElementById('salBasic').value!=""){
											basicSalary	=	document.getElementById('salBasic').value;
										}										
										if(basicSalary>0){
											ErPfPerc	=	(Math.round(parseFloat(basicSalary*sal)/100)); 
											document.getElementById('salErPf').value	=	ErPfPerc;
											//document.getElementById('salErPf').readOnly	=	true;
										}else{
											document.getElementById('salErPf').value	=	ErPfPerc;
											//document.getElementById('salErPf').readOnly	=	true;
										}
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											//document.getElementById('salSpecial').value= "";
											return false;
										}
										calculateTotal();
										//document.getElementById('cal').click();
										//document.getElementById('grossTotalBtn').click();
									}
									
									function GetPercentage(){
										var percentage	=	0;
										var basicSalary	=	0;
										var monthCTC	=	0;
										
										if(document.getElementById('salMntCtc').value!=""){
											monthCTC = parseFloat(document.getElementById('salMntCtc').value); 
										}
										if(document.getElementById('salBasic').value!=""){
											basicSalary = parseFloat(document.getElementById('salBasic').value);
											if(basicSalary>monthCTC){
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Salary Structure', 
													message:  'Please Enter The Amount Below MonthCTC', 
													timeout:   2000 
												});
												document.getElementById('salBasic').value='';
												return false;
											}										
										}
										if(monthCTC>0 && basicSalary>0){        
											percentage=(parseFloat((basicSalary*100)/monthCTC));										
											document.getElementById('salBasicPerc').value=Math.round(percentage);
											//GetErPfPerc();
										}else{
											document.getElementById('salBasicPerc').value=Math.round(percentage);
											//GetErPfPerc();
										}
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											document.getElementById('salBasic').value= "";
											return false;
										}
										calculateTotal();
									}		
									function GetPercentage1(){
										var perc		=	0;
										var basicSalary	=	0;
										var monthCTC	=	0;
										
										if(document.getElementById('salMntCtc').value!=""){
											monthCTC = parseFloat(document.getElementById('salMntCtc').value);
										}   
										if(document.getElementById('salBasicPerc').value!=""){
											perc = parseFloat(document.getElementById('salBasicPerc').value);
											if(perc>100){
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Salary Structure', 
													message:  'Please Enter Below 100%', 
													timeout:   2000 
												});
												return false;
											}											
										}
										if(perc>0 && monthCTC>0){        
										  basicSalary=(Math.round(parseFloat(monthCTC*(perc/100))));        
										  document.getElementById('salBasic').value=basicSalary;
										 // GetErPfPerc();
										}else{
											document.getElementById('salBasic').value=basicSalary;
											//GetErPfPerc();
										}
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											document.getElementById('salBasicPerc').value= "";
											return false;
										}
										calculateTotal();
									}
									function GetPercentage2(){
										var houseRent = 0;
										var monthCTC = 0;	
										var percentage	=	0;										
										if(document.getElementById('salBasic').value!=""){
											monthCTC = parseFloat(document.getElementById('salBasic').value);
										}
										if( document.getElementById('salHouRent').value!=""){
											houseRent = parseFloat(document.getElementById('salHouRent').value);
											if(houseRent>monthCTC){
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Salary Structure', 
													message:  'Please Enter The Amount Below MonthCTC', 
													timeout:   2000 
												});
												return false;
											}
										}
										if(monthCTC >0 && houseRent>0){
										  var percentage=(parseFloat((houseRent*100)/monthCTC));        
										  document.getElementById('salHouRentPerc').value=Math.round(percentage);         
										}else{
											document.getElementById('salHouRentPerc').value=Math.round(percentage);
										}
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											document.getElementById('salHouRent').value= "";
											return false;
										}
										calculateTotal();
									}
									function GetPercentage3(){										
										var perc1 = 0;
										var monthCTC = 0;
										var basicSalary=0;
										if(document.getElementById('salBasic').value!=null){
											monthCTC = parseFloat(document.getElementById('salBasic').value);
										}
										if(document.getElementById('salHouRentPerc').value!=""){
											perc1 = parseFloat(document.getElementById('salHouRentPerc').value);
											if(perc1>100){
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Salary Structure', 
													message:  'Please Enter Below 100%', 
													timeout:   2000 
												});
												return false;
											}
										}										
										if(perc1 >0 && monthCTC>0){        
										  basicSalary=(Math.round(parseFloat(monthCTC*(perc1/100))));        
										  document.getElementById('salHouRent').value=basicSalary;         
										}else{
											document.getElementById('salHouRent').value=basicSalary;
										}
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											document.getElementById('salHouRentPerc').value= "";
											return false;
										}
										calculateTotal();
									}
									function GetPercentage6(){										
										var perc1 = 0;
										var monthCTC = 0;
										var basicSalary=0;
										if(document.getElementById('salBasic').value!=null){
											monthCTC = parseFloat(document.getElementById('salBasic').value);
										}
										if(document.getElementById('salErPfPerc').value!=""){
											perc1 = parseFloat(document.getElementById('salErPfPerc').value);
											if(perc1>100){
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Salary Structure', 
													message:  'Please Enter Below 100%', 
													timeout:   2000 
												});
												return false;
											}
										}										
										if(perc1 >0 && monthCTC>0){        
										  basicSalary=(Math.round(parseFloat(monthCTC*(perc1/100))));        
										  document.getElementById('salErPf').value=basicSalary;         
										}else{
											document.getElementById('salErPf').value=basicSalary;
										}
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											document.getElementById('salErPfPerc').value= "";
											return false;
										}
										calculateTotal();
									}
									function GetPercentage5(){
										var houseRent = 0;
										var monthCTC = 0;	
										var percentage	=	0;										
										if(document.getElementById('salBasic').value!=""){
											monthCTC = parseFloat(document.getElementById('salBasic').value);
										}
										if( document.getElementById('salErPf').value!=""){
											houseRent = parseFloat(document.getElementById('salErPf').value);
											if(houseRent>monthCTC){
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Salary Structure', 
													message:  'Please Enter The Amount Below MonthCTC', 
													timeout:   2000 
												});
												return false;
											}
										}
										if(monthCTC >0 && houseRent>0){
										  var percentage=(parseFloat((houseRent*100)/monthCTC));  
										 document.getElementById('salErPfPerc').value=Math.round(percentage);         
										}else{
											document.getElementById('salErPfPerc').value=Math.round(percentage);
										}
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											document.getElementById('salErPf').value= "";
											return false;
										}
										calculateTotal();
									}
									function calculateTotal(){
										var CTC			=	0;
										var basicSal	=	0;
										var medAllow	=	0;
										var houseRent	=	0;
										var conveyAllow	=	0;
										var eduAllow	=	0;
										var medAllow	=	0;
										var mealCoupons	=	0;
										var travelAllow	=	0;
										var otherAllow	=	0;
										var erPf		=	0;
										var splAllow	=	0;
										var	result		=	0;
										if(document.getElementById('salMntCtc').value!=null && document.getElementById('salMntCtc').value!=""){
											CTC			=	parseFloat(document.getElementById('salMntCtc').value);
										}
										if(document.getElementById('salBasic').value!=null && document.getElementById('salBasic').value!=""){
											basicSal	=	parseFloat(document.getElementById('salBasic').value);
										}
										if(document.getElementById('salHouRent').value!=null && document.getElementById('salHouRent').value!=""){
											houseRent	=	parseFloat(document.getElementById('salHouRent').value);
										}
										if(document.getElementById('salConveyance').value!=null && document.getElementById('salConveyance').value!=""){
											conveyAllow	=	parseFloat(document.getElementById('salConveyance').value);
										}
										if(document.getElementById('salEducation').value!=null && document.getElementById('salEducation').value!=""){
											eduAllow	=	parseFloat(document.getElementById('salEducation').value);
										}										
										if(document.getElementById('salMedical').value!=null && document.getElementById('salMedical').value!=""){
											medAllow	=	parseFloat(document.getElementById('salMedical').value);
										}
										if(document.getElementById('salMealCoupon').value!=null && document.getElementById('salMealCoupon').value!=""){
											mealCoupons	=	parseFloat(document.getElementById('salMealCoupon').value);
										}
										if(document.getElementById('salTransport').value!=null && document.getElementById('salTransport').value!=""){
											travelAllow	=	parseFloat(document.getElementById('salTransport').value);
										}
										if(document.getElementById('salOther').value!=null && document.getElementById('salOther').value!=""){
											otherAllow	=	parseFloat(document.getElementById('salOther').value);
										}
										if(document.getElementById('salErPf').value!=null && document.getElementById('salErPf').value!=""){
											erPf		=	parseFloat(document.getElementById('salErPf').value);	
										}
										if(document.getElementById('salSpecial').value!=null && document.getElementById('salSpecial').value!=""){
											splAllow	=	parseFloat(document.getElementById('salSpecial').value);
										}									
										
										result	=		basicSal+houseRent+conveyAllow+eduAllow+medAllow+mealCoupons+travelAllow+otherAllow+erPf+splAllow;
										if(result==CTC){
											document.getElementById('grossTotal').value=	(Math.round(parseFloat(result)));
										}
									}
									function calFunction(){
										var CTC			=	0;										
										var basicSal	=	0;
										var medAllow	=	0;
										var houseRent	=	0;
										var conveyAllow	=	0;
										var eduAllow	=	0;
										var medAllow	=	0;
										var mealCoupons	=	0;
										var travelAllow	=	0;
										var otherAllow	=	0;
										var erPf		=	0;
										var allComponents	=	0;
										if(document.getElementById('salMntCtc').value!=null && document.getElementById('salMntCtc').value!=""){
											CTC			=	parseFloat(document.getElementById('salMntCtc').value);
										}
										if(document.getElementById('salBasic').value!=null && document.getElementById('salBasic').value!=""){
											basicSal	=	parseFloat(document.getElementById('salBasic').value);
										}
										if(document.getElementById('salHouRent').value!=null && document.getElementById('salHouRent').value!=""){
											houseRent	=	parseFloat(document.getElementById('salHouRent').value);
										}
										if(document.getElementById('salConveyance').value!=null && document.getElementById('salConveyance').value!=""){
											conveyAllow	=	parseFloat(document.getElementById('salConveyance').value);
										}
										if(document.getElementById('salEducation').value!=null && document.getElementById('salEducation').value!=""){
											eduAllow	=	parseFloat(document.getElementById('salEducation').value);
										}										
										if(document.getElementById('salMedical').value!=null && document.getElementById('salMedical').value!=""){
											medAllow	=	parseFloat(document.getElementById('salMedical').value);
										}
										if(document.getElementById('salMealCoupon').value!=null && document.getElementById('salMealCoupon').value!=""){
											mealCoupons	=	parseFloat(document.getElementById('salMealCoupon').value);
										}
										if(document.getElementById('salTransport').value!=null && document.getElementById('salTransport').value!=""){
											travelAllow	=	parseFloat(document.getElementById('salTransport').value);
										}
										if(document.getElementById('salOther').value!=null && document.getElementById('salOther').value!=""){
											otherAllow	=	parseFloat(document.getElementById('salOther').value);
										}
										if(document.getElementById('salErPf').value!=null && document.getElementById('salErPf').value!=""){
											erPf		=	parseFloat(document.getElementById('salErPf').value);	
										}
										allComponents	=	CTC-(basicSal+houseRent+conveyAllow+eduAllow+mealCoupons+travelAllow+medAllow+otherAllow+erPf);
										document.getElementById('allComponents').value=	(Math.round(parseFloat(allComponents)));
									}
									function ctc(){
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>=0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											document.getElementById('salMntCtc').value= "";
											return false;
										}
									}
									function conveyAllow(){
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>=0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											document.getElementById('salConveyance').value= "";
											return false;
										}
									}
									function eduAllow(){
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>=0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											document.getElementById('salEducation').value= "";
											return false;
										}
									}
									function medAllow(){
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>=0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											document.getElementById('salMedical').value= "";
											return false;
										}
									}
									function mealCoupons(){
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>=0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											document.getElementById('salMealCoupon').value= "";
											return false;
										}
									}
									function transportAllow(){
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>=0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											document.getElementById('salTransport').value= "";
											return false;
										}
									}
									function otherAllow(){
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>=0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											document.getElementById('salOther').value= "";
											return false;
										}
									}
									function erPf(){
										calFunction();
										var allComponents	=	parseFloat(document.getElementById("allComponents").value);	
										if(allComponents>=0){
											document.getElementById('salSpecial').value=	(Math.round(parseFloat(allComponents)));
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Salary Structure Details', 
												message:  'Please Enter Below Special Allowances', 
												timeout:   2000 
											});
											document.getElementById('salErPf').value= "";
											return false;
										}
									}
									
									function setSalStructureDts(target){
										if(target=="searchSalStructureDetails"){
											document.salStructureForm.dispatch.value=target;
											document.salStructureForm.submit();
										}else{
											var flag =$("#salStructureForm").validationEngine('validate');
											if(flag){
												if(document.getElementById("salEmpId").value==''){
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Salary Structure Details', 
														message:  'Please Select Employee Id', 
														timeout:   2000 
													});
													return false;
												}else{
													if(flag){
														document.salStructureForm.dispatch.value=target;
														document.salStructureForm.submit();
													}
												}
											}
										}
									}
									
									function salClear(){
										document.getElementById("salEmpId").value="";
										/* document.getElementById("salEmpName").value="";
										document.getElementById("salDepartment").value="";
										document.getElementById("salPosition").value="";
										document.getElementById("salStartDate").value="";
										document.getElementById("salEndDate").value=""; */
										document.getElementById("salEmpId").readOnly=false;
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
														<legend>Salary Structure</legend>
														</fieldset>
														</td>
													</tr>
												</tbody>
											</table> 
											
											<table width="100%" border="0">
												<tr>
													<td  width="25%" align="right">Employee Id<span class="mandatory">*</span></td>
													<td width="45%"><input type="text" id="salEmpId" name="salEmpId"/>
														<input type="button" width="10" id="salSearch" name="salSearch" value="Fetch" onclick="setSalStructureDts('searchSalStructureDetails');"/>
														<input type="button" width="10" id="salSearch" name="salSearch" value="Clear" onClick="salClear();"/>
													</td>
													<td  width="25%" align="right">Employee Name </td>

													<td><input type="text" id="salEmpName" name="salEmpName" readOnly></td>												

												</tr>													
												<tr>
													<td width="25%" align="right">Department</td>
													<td><select  id="salDepartment" name="salDepartment" >
														<option value="">Select</option>
														  <%try {
																	Hashtable ht		= 	util.getDepartmentType();
																	ArrayList listOfIds =	(ArrayList)ht.get("Ids");
																	int id				=	0; 
																	String desc			=	"";
																	if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		    = 	ht.get(id).toString();	%>
																		<option value="<%=id%>"> <%=desc%></option>					 
												  <%				}}}catch(Exception ex) {
															  ex.printStackTrace();} 	%> 
														</select>
													 </td>
												<!--	<td><input type="text" id="salDepartment" name="salDepartment"></td>-->
													<td width="25%" align="right">Position</td>
													<td><select  id="salPosition" name="salPosition"  >
														<option value="">Select</option>
															  <%try {
																		  Hashtable ht		= 	util.getPositionType();
																		  ArrayList listOfIds =	(ArrayList)ht.get("Ids");
																		  int id				=	0; 
																		  String desc			=	"";
																		  if(listOfIds != null) {
																			 for(int i=0;i<listOfIds.size();i++) {
																				 id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																				 desc 		    = 	ht.get(id).toString();	%>
																				<option value="<%=id%>"> <%=desc%></option>					 
															  <%		}}}catch(Exception ex) {
																		  ex.printStackTrace();} 	%> 
														</select>
													</td>	
												<!--	<td><input type="text" id="salPosition" name="salPosition"></td>	-->													
												</tr>													
												<tr> 
													<td  width="25%" align="right">Start Date</td>
													<td  width="25%" ><input type="text" id="salStartDate" name="salStartDate" readOnly/></td>
													<td  width="25%" align="right">End Date</td>
													<td  width="25%" ><input type="text" id="salEndDate" name="salEndDate" readOnly/></td>
												</tr>
											</table>
											<br><br>
											<table align="center" class="div" width="40%">
												<th></th>
												<th>Components</th>
												<th>Per Month</th>
												<tr>
													<td></td><td></td><td></td>
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:left">Month CTC<span class="mandatory">*</span></div>
													</td>
													<td><input type="text" id="salMntCtc" name="salMntCtc" onblur="ctc();calculateTotal();" class="input_field_medium validate[required,custom[integer],minSize[0],maxSize[15]]"/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:left">Basic Salary</div>
													</td>
													<td><input type="text" id="salBasic" name="salBasic" onblur="GetPercentage()" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]"/>
														<input type="text" size="3" id="salBasicPerc" name="salBasicPerc" placeholder="%" onblur="GetPercentage1()" class="validate[optional,custom[amount],minSize[0],maxSize[15]]"/>
													</td>														
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:left">House Rent Allownce</div>
													</td>
													<td><input type="text" id="salHouRent" name="salHouRent" onblur="GetPercentage2()" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]"/>
														<input type="text" size="3" id="salHouRentPerc" name="salHouRentPerc" placeholder="%" onblur="GetPercentage3()" class="validate[optional,custom[amount],maxSize[40]]"/>
													</td>														
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:left">Conveyance Allowance</div>
													</td>
													<td><input type="text" id="salConveyance" name="salConveyance" onblur="conveyAllow();calculateTotal();" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]"/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:left">Education Allowance</div>
													</td>
													<td><input type="text" id="salEducation" name="salEducation" onblur="eduAllow();calculateTotal();" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]"/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:left">Medical Allowance</div>
													</td>
													<td><input type="text" id="salMedical" name="salMedical" onblur="medAllow();calculateTotal();" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]"/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:left">Meal Coupon</div>
													</td>
													<td><input type="text" id="salMealCoupon" name="salMealCoupon" onblur="mealCoupons();calculateTotal();" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]"/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:left">Transport Allowance</div>
													</td>
													<td><input type="text" id="salTransport" name="salTransport" onblur="transportAllow();calculateTotal();" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]"/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:left">Other Allowance</div>
													</td>
													<td><input type="text" id="salOther" name="salOther" onblur="otherAllow();calculateTotal();" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]"/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:left">ER PF</div>
													</td>
													<td><input type="text" id="salErPf" name="salErPf" onblur="GetPercentage5();" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]"/>
														<input type="text" size="3" id="salErPfPerc" name="salErPfPerc" placeholder="%" onblur="GetPercentage6()" class="validate[optional,custom[amount],maxSize[40]]"/>
													</td>														
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:left">Spl. Allowance</div>
													</td>
													<td>
														<input type="text" id="salSpecial" name="salSpecial" readOnly="true" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]"/>
													<!--	<input type='button'  id="cal" name="cal" value="Cal"  onclick="calFunction();" />-->
													</td>														
												</tr>
												<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
												<tr>
													<td></td>
												<!--	<td>	
														<div style="float:centre">Gross Total:</div>
													</td>-->
													<td align="left">Gross Total:</td>
													<td><input type="text" id="grossTotal" name="grossTotal" class="input_field_medium" style="height:25px;width:85px" readOnly="true"/>
														<!--<input type="button" id="grossTotalBtn" name="grossTotalBtn" value="Calculate" onclick="calculateTotal();" class="input_field_medium" style="height:25px;width:85px" />-->
													</td>														
												</tr>												
											</table>
										</td>
									</tr>
									<tr>
										<td colspan="100" align="right">
											<input type="button" id="salSave" value="Save" name="salSave" class="input_field_medium" style="height:25px;width:85px" onclick="setSalStructureDts('saveSalStructureDetails');"/>
											<input type="button" id="salUpdate" value="Update" name="salUpdate" class="input_field_medium" style="height:25px;width:85px" onclick="setSalStructureDts('updateSalStructureDetails');"/>
											<input type="reset" id="reset" value="Reset" name="reset" class="input_field_medium" style="height:25px;width:85px" onClick="salReset();"/>
											<input type="hidden" id="empSalaryId" name="empSalaryId" />
											<input type="hidden" id="allComponents" name="allComponents" />
										</td>
									</tr>									
								</table>
								<input type="hidden" id="dispatch" name="dispatch" />
							</div>
						</form>
						<!--  END OF Sale Search TAB    -->
						<!-- Start Of Experience Details-->
						<form name="addPayForm" id="addPayForm"  method="post" action="salaryStructureAction.do">
							<div class="tab-page" id="api-page">
								<h2 id="tab2" class="tab">Additional Payments</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "api-page" ) );
								</script>
								<script>		
									
								 
								   
								   
								   
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#addPayEmpId" ).autocomplete({
											minLength: 3,
											source: "hrAjaxAction.do?dispatch=searchEmployeeDetails",
											open: function(event, ui) {
											$(this).autocomplete("widget").css({
												"width": 600
											});					
											},
											select: function( event, ui ) {
												$(" #addPayEmpId").val( ui.item.id );												
												document.getElementById("addPayEmpId").readOnly=true;												
												$( "#addPayFirstName" ).val( ui.item.name );
												document.getElementById("addPayFirstName").readOnly=true;                                              									
												$("select#addPayDepartment option[value='" + ui.item.departmentId + "']").attr("selected",true);
												$("select#addPayDepartment option[value!='" + ui.item.departmentId + "']").attr("disabled",true);													
												$("select#addPayPosition option[value='" + ui.item.positionId  + "']").attr("selected",true);
												$("select#addPayPosition option[value!='" + ui.item.positionId  + "']").attr("disabled",true);													
												$( "#addPayStartDate" ).val( ui.item.startDate );
												document.getElementById("addPayStartDate").readOnly=true;												
												$( "#addPayEndDate" ).val( ui.item.endDate );
												document.getElementById("addPayEndDate").readOnly=true;											
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("addPayEmpId").value='';
													document.getElementById("addPayFirstName").value='';													
													document.getElementById("addPayDepartment").value='';
													document.getElementById("addPayPosition").value='';
													document.getElementById("addPayStartDate").value='';
													document.getElementById("addPayEndDate").value='';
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
											.append( "<a>" + item.id + "-" + item.name +"</a>" )
											.appendTo( ul );
											
										};	
										
									});
								   
								   
								   function reSetPayment() {								   
										document.getElementById("addPayEmpId").value		=	"";
										document.getElementById("addPayFirstName").value	=	"";										
										document.getElementById("addPayDepartment").value	=	"";
										document.getElementById("addPayPosition").value		=	"";
										document.getElementById("addPayStartDate").value	=	"";
										document.getElementById("addPayEndDate").value		=	"";
										document.getElementById("addPayArrears").value		=	"";
										document.getElementById("addPayOther").value		=	"";
										document.getElementById("addPayExtraHrs").value		=	"";
										document.getElementById("addPayTotal").value		=	0;
     							   }
								   
								   
								
								   
								   function setAddPayments(target){
										if(target=="getAdditionalPaymentsOfEmp"){
											document.addPayForm.dispatch.value=target;
											document.addPayForm.submit();
										}else{
											var flag =$("#addPayForm").validationEngine('validate');
											if(flag){
												if(document.getElementById("addPayEmpId").value==''){
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Additional Payment Details', 
														message:  'Please Select Employee Id', 
														timeout:   2000 
													});
													return false;
												}else{
													if(flag){
														document.addPayForm.dispatch.value=target;
														document.addPayForm.submit();
													}
												}
											}
										}
									}
								   
								  function addFunction() {									 
									   var arrears = document.getElementById("addPayArrears").value;
									   var others = document.getElementById("addPayOther").value;
									   var extraHours = document.getElementById("addPayExtraHrs").value;
                                       var  total = 0;									
									   total = Number(arrears)+Number(others)+Number(extraHours);									
									    document.getElementById("addPayTotal").value= total;									  
								   }
								  
								  
								  function getAdditionalPaymentsOfEmp(){				
										<%	     if (request.getAttribute("empAddBean")!= null) { 
											         addPaymentForm =	(EmpSalaryAddPaymentTbl)request.getAttribute("empAddBean");
													if(addPaymentForm.getEmployeeProfDetailsTbl().getEmployeeId()!=null) { %>	
													     document.getElementById("addPayEmpId").readOnly=true;		
														document.getElementById("addPayEmpId").value='<%=addPaymentForm.getEmployeeProfDetailsTbl().getEmployeeId()%>'							
										<%	    	} else { %>
														document.getElementById("addPayEmpId").value='';							
										<%      	}if(addPaymentForm.getEmployeeProfDetailsTbl()!=null){%>
														document.getElementById("addPayFirstName").value='<%=addPaymentForm.getEmployeeProfDetailsTbl().getFirstName()%>'
										<%			}else{%>
														document.getElementById("addPayFirstName").value='';
										<%			}if(addPaymentForm.getMasterHrDepartmentTbl()!=null){%>										            
										               $("#addPayDepartment option[value='<%=addPaymentForm.getMasterHrDepartmentTbl().getDeptHrId()%>']").attr("selected",true);
		                                               $("#addPayDepartment option[value!='<%=addPaymentForm.getMasterHrDepartmentTbl().getDeptHrId()%>']").attr("disabled",true);
										<%			}else{%>
														document.getElementById("addPayDepartment").value='';
										<%			}if(addPaymentForm.getMasterPositionTbl()!=null){%>										           
									             	 $("#addPayPosition option[value='<%=addPaymentForm.getMasterPositionTbl().getPositionId()%>']").attr("selected",true);
		                                             $("#addPayPosition option[value!='<%=addPaymentForm.getMasterPositionTbl().getPositionId()%>']").attr("disabled",true);
										<%			}else{%>
														document.getElementById("addPayPosition").value='';
										<%			}if(addPaymentForm.getEmployeeProfDetailsTbl()!=null){%>
														document.getElementById("addPayStartDate").value='<%=sdf.format(addPaymentForm.getEmployeeProfDetailsTbl().getStartDate())%>'
										<%			}else{%>
														document.getElementById("addPayStartDate").value='';
										<%			}if(addPaymentForm.getEmployeeProfDetailsTbl()!=null){%>
														document.getElementById("addPayEndDate").value='<%=sdf.format(addPaymentForm.getEmployeeProfDetailsTbl().getEndDate())%>'
										<%			}else{%>
														document.getElementById("addPayEndDate").value='';
										<%			}if(addPaymentForm.getArrears()!=null){%>
														document.getElementById("addPayArrears").value='<%=addPaymentForm.getArrears()%>'
										<%			}else{%>
														document.getElementById("addPayArrears").value='';
										<%			}if(addPaymentForm.getOtherAllowance()!=null){%>
														document.getElementById("addPayOther").value='<%=addPaymentForm.getOtherAllowance()%>'
										<%			}else{%>
														document.getElementById("addPayOther").value='';
										<%			}if(addPaymentForm.getExtraHourAllowance()!=null){%>
														document.getElementById("addPayExtraHrs").value='<%=addPaymentForm.getExtraHourAllowance()%>'
										<%			}else{%>
														document.getElementById("addPayExtraHrs").value='';
										<%			}if(addPaymentForm.getTotalAmount()!=null){%>
														document.getElementById("addPayTotal").value='<%=addPaymentForm.getTotalAmount()%>'
										<%			}else{%>
														document.getElementById("addPayTotal").value='';
										<%			}if(addPaymentForm.getAddPaymentId()!=null){%>
										               document.getElementById("addPaymentId").value='<%=addPaymentForm.getAddPaymentId()%>'
						                <%			}else{%>
									                   document.getElementById("addPaymentId").value='';
					                	<%			} %>													
													document.getElementById('addPaySave').style.display = 'none';
													document.getElementById('addReset').style.display = 'none';
										<% 		}else{ %>													
													document.getElementById('addPayUpdate').style.display = 'none';
										<%		}%>
																	
																
									} 
								     
											function clear1() {
												document.getElementById("addPayEmpId").value="";
												document.getElementById("addPayEmpId").readOnly=false;	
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
														<legend>Additional Payments</legend>
														</fieldset>
														</td>
													</tr>
												</tbody>
											</table> 
											
											<table width="100%" border="0">
												<tr>
													<td  width="25%" align="right">Employee Id<span class="mandatory">*</span></td>
													<td width="45%"><input type="text" id="addPayEmpId" name="addPayEmpId" class="input_field_medium validate[required]">
													<input type='button'  value="Fetch"  onclick="setAddPayments('getAdditionalPaymentsOfEmp');"/>
													<input type='button'  id="clear" name="clear" value="Clear"  onclick="clear1();"/>
												    </td>
													
													<td  width="25%" align="right">Employee Name</td>
													<td><input type="text" id="addPayFirstName" name="addPayFirstName" readOnly="true" />
													<input type="hidden" id ="addPaymentId" name="addPaymentId"/></td>
												</tr>

												<tr>
													<td width="25%" align="right">Department</td>
												<td><select  id="addPayDepartment" name="addPayDepartment" >
											              <option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util.getDepartmentType();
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
														 
														<td width="25%" align="right">Position</td>
														 <td><select  id="addPayPosition" name="addPayPosition"  >
												              <option value="">Select</option>
										                              <%try {
													                              Hashtable ht		= 	util.getPositionType();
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
													<td  width="25%" align="right">Start Date</td>
													<td  width="25%" ><input type="text" id="addPayStartDate" name="addPayStartDate" readOnly="true"/></td>
													<td  width="25%" align="right">End Date</td>
													<td  width="25%" ><input type="text" id="addPayEndDate" name="addPayEndDate" readOnly="true"/></td>
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:right">Arrears</div>
													</td>
													<td><input type="text" input  id="addPayArrears" name="addPayArrears" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]" onblur="addFunction()";/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:right">Other Allowance</div>
													</td>
													<td><input type="text" id="addPayOther" name="addPayOther" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]" onblur="addFunction()";/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:right">Extra Hours Allowance</div>
													</td>
													<td><input type="text" id="addPayExtraHrs" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]" name="addPayExtraHrs" onblur="addFunction()";/></td>														
												</tr>											
												<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
												<tr>
													<td></td>
												<!--	<td>	
														<div style="float:centre">Gross Total:</div>
													</td>-->
													<td align="right">Total:</td>
													<td><input type="text" id="addPayTotal" value="0" name="addPayTotal"  readOnly="true"/></td>														
												</tr>
												<tr>
													<td colspan="100" align="right">													    
														<input type="button" id="addPaySave" value="Save" name="addPaySave" class="input_field_medium" style="height:25px;width:85px" onclick="setAddPayments('savePaymentDetails');"  />
														<input type="button" id="addPayUpdate" value="Update" name="addPayUpdate" class="input_field_medium" style="height:25px;width:85px" onclick="setAddPayments('updatePaymentDetails');" />
														<input type='button'  value="Reset"  id="addReset" name="addReset" style="height:25px;width:85px"  onclick="reSetPayment()"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>										
								</table>	
								<input type="hidden" id="dispatch" name="dispatch" />
							</div>
						</form>
						<!-- End Of Qualification Details-->
						<!-- Start Of Experience Details-->
						
						<!-- End Of Experience Details-->
						<form name="yearlyForm" id="yearlyForm"  method="post" action="salaryStructureAction.do">
							<div class="tab-page" id="apiper-page">
								<h2 id="tab4" class="tab">Deductions</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "apiper-page" ) );
								</script>
								<script>
								   
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#yearlyEmpId" ).autocomplete({
											minLength: 3,
											source: "hrAjaxAction.do?dispatch=searchEmployeeDetails",
											open: function(event, ui) {
											$(this).autocomplete("widget").css({
												"width": 600
											});					
											},
											select: function( event, ui ) {
												$(" #yearlyEmpId").val( ui.item.id );												
												document.getElementById("yearlyEmpId").readOnly=true;												
												$( "#yearlyEmpFirstName" ).val( ui.item.name );
												document.getElementById("yearlyEmpFirstName").readOnly=true;
												$("select#yearlyDepartment option[value='" + ui.item.departmentId + "']").attr("selected",true);
												$("select#yearlyDepartment option[value!='" + ui.item.departmentId + "']").attr("disabled",true);													
												$("select#yearlyPosition option[value='" + ui.item.positionId  + "']").attr("selected",true);
												$("select#yearlyPosition option[value!='" + ui.item.positionId  + "']").attr("disabled",true);	
												$( "#yearlyStartDate" ).val( ui.item.startDate );
												document.getElementById("yearlyStartDate").readOnly=true;												
												$( "#yearlyEndDate" ).val( ui.item.endDate );
												document.getElementById("yearlyEndDate").readOnly=true;						
										          return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("yearlyEmpId").value='';
													document.getElementById("yearlyEmpFirstName").value='';													
													document.getElementById("yearlyDepartment").value='';
													document.getElementById("yearlyPosition").value='';
													document.getElementById("yearlyStartDate").value='';
													document.getElementById("yearlyEndDate").value='';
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
											.append( "<a>" + item.id + "-" + item.name +"</a>" )
											.appendTo( ul );
											
										};	
										
									});
									
									function reSetYearlyDed() {
										document.getElementById("yearlyEmpId").value		 =	"";
										document.getElementById("yearlyEmpId").readOnly=false;		
										document.getElementById("yearlyEmpFirstName").value	 =	"";
										document.getElementById("yearlyDepartment").value	 =	"";
										document.getElementById("yearlyPosition").value		 =	"";
										document.getElementById("yearlyStartDate").value	 =	"";
										document.getElementById("yearlyEndDate").value		 =	"";
										document.getElementById("yearlyProfTax").value		 =	"";
										document.getElementById("yearlyInsurance").value	 =	"";
										document.getElementById("yearlyTDS").value		     =	"";
										document.getElementById("yearlyEmpPF").value		 =	"";
										document.getElementById("yearlyOthrDed").value		 =	"";
										document.getElementById("yearlyTotal").value		 =	"";
										document.getElementById("yearlyCantDed").value		 =	"";
     							   }
									
									 									 
									 function setYearlyDed(target){
											if(target=="getYearlyDedutionsOfEmp"){
												document.yearlyForm.dispatch.value=target;
												document.yearlyForm.submit();
											}else{
												var flag =$("#yearlyForm").validationEngine('validate');
												if(flag){
													if(document.getElementById("yearlyEmpId").value==''){
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Deducations Details', 
															message:  'Please Select Employee Id', 
															timeout:   2000 
														});
														return false;
													}else{
														if(flag){
															document.yearlyForm.dispatch.value=target;
															document.yearlyForm.submit();
														}
													}
												}
											}
										}
									   
									 function getYearlyDedutionsOfEmp(){				
											<%	     if (request.getAttribute("empYearlyDedBean")!= null) { 
												            yearlyDeductionForm =	(EmpYearDeductionTbl)request.getAttribute("empYearlyDedBean");
														if(yearlyDeductionForm.getEmployeeProfDetailsTbl().getEmployeeId()!=null) { %>	
														  document.getElementById("yearlyEmpId").readOnly=true;		
														  document.getElementById("yearlyEmpId").value='<%=yearlyDeductionForm.getEmployeeProfDetailsTbl().getEmployeeId()%>'							
											<%	    	} else { %>
															document.getElementById("yearlyEmpId").value='';							
											<%      	}if(yearlyDeductionForm.getEmployeeProfDetailsTbl()!=null){%>
															document.getElementById("yearlyEmpFirstName").value='<%=yearlyDeductionForm.getEmployeeProfDetailsTbl().getFirstName()%>'
											<%			}else{%>
															document.getElementById("yearlyEmpFirstName").value='';
											<%			}if(yearlyDeductionForm.getMasterHrDepartmentTbl()!=null){%>										            
											                $("#yearlyDepartment option[value='<%=yearlyDeductionForm.getMasterHrDepartmentTbl().getDeptHrId()%>']").attr("selected",true);
						                                    $("#yearlyDepartment option[value!='<%=yearlyDeductionForm.getMasterHrDepartmentTbl().getDeptHrId()%>']").attr("disabled",true);
											<%			}else{%>
															document.getElementById("yearlyDepartment").value='';
											<%			}if(yearlyDeductionForm.getMasterPositionTbl()!=null){%>										           
											               $("#yearlyPosition option[value='<%=yearlyDeductionForm.getMasterPositionTbl().getPositionId()%>']").attr("selected",true);
									                       $("#yearlyPosition option[value!='<%=yearlyDeductionForm.getMasterPositionTbl().getPositionId()%>']").attr("disabled",true);
											<%			}else{%>
															document.getElementById("yearlyPosition").value='';
											<%			}if(yearlyDeductionForm.getEmployeeProfDetailsTbl()!=null){%>
															document.getElementById("yearlyStartDate").value='<%=sdf.format(yearlyDeductionForm.getEmployeeProfDetailsTbl().getStartDate())%>'
											<%			}else{%>
															document.getElementById("yearlyStartDate").value='';
											<%			}if(yearlyDeductionForm.getEmployeeProfDetailsTbl()!=null){%>
															document.getElementById("yearlyEndDate").value='<%=sdf.format(yearlyDeductionForm.getEmployeeProfDetailsTbl().getEndDate())%>'
											<%			}else{%>
															document.getElementById("yearlyEndDate").value='';
											<%			}if(yearlyDeductionForm.getProfessionalTax()!=null){%>
															document.getElementById("yearlyProfTax").value='<%=yearlyDeductionForm.getProfessionalTax()%>'
											<%			}else{%>
															document.getElementById("yearlyProfTax").value='';
											<%			}if(yearlyDeductionForm.getInsurance()!=null){%>
															document.getElementById("yearlyInsurance").value='<%=yearlyDeductionForm.getInsurance()%>'
											<%			}else{%>
															document.getElementById("yearlyInsurance").value='';
											<%			}if(yearlyDeductionForm.getTds()!=null){%>
															document.getElementById("yearlyTDS").value='<%=yearlyDeductionForm.getTds()%>'
											<%			}else{%>
															document.getElementById("yearlyTDS").value='';
											<%			}if(yearlyDeductionForm.getEmployeePf()!=null){%>
															document.getElementById("yearlyEmpPF").value='<%=yearlyDeductionForm.getEmployeePf()%>'
											<%			}else{%>
															document.getElementById("yearlyEmpPF").value='';
											<%			}if(yearlyDeductionForm.getOtherDeduction()!=null){%>
											               document.getElementById("yearlyOthrDed").value='<%=yearlyDeductionForm.getOtherDeduction()%>'
							                <%			}else{%>
									                		document.getElementById("yearlyOthrDed").value='';
					                 		<%			}if(yearlyDeductionForm.getTotalDeduction()!=null){%>
						                                 	document.getElementById("yearlyTotal").value='<%=yearlyDeductionForm.getTotalDeduction()%>'
		                                	<%			}else{%>
							                               document.getElementById("yearlyTotal").value='';
		                                    <%			}if(yearlyDeductionForm.getEmpDeductionId()!=null){%>
											               document.getElementById("YearlyEmpDeductionId").value='<%=yearlyDeductionForm.getEmpDeductionId()%>'
							                <%			}else{%>
										                   document.getElementById("YearlyEmpDeductionId").value='';
						                	<%			}if(yearlyDeductionForm.getCanteenDeduction()!=null){%>
															document.getElementById("yearlyCantDed").value='<%=yearlyDeductionForm.getCanteenDeduction()%>'
											<%			}else{%>
															document.getElementById("yearlyCantDed").value='';
											<%			} if(yearlyDeductionForm.getYearlyAdvance()!=null){%>
															document.getElementById("yearlyAdvance").value='<%=yearlyDeductionForm.getYearlyAdvance()%>'
											<%			}else{%>
															document.getElementById("yearlyAdvance").value='';
											<%			}if(yearlyDeductionForm.getYearlyHostel()!=null){%>
															document.getElementById("yearlyHostel").value='<%=yearlyDeductionForm.getYearlyHostel()%>'
											<%			}else{%>
															document.getElementById("yearlyHostel").value='';
											<%			} %>
														document.getElementById('yearlySave').style.display = 'none';
														document.getElementById('yearlyReset').style.display = 'none';
											<% 		}else{ %>														
														document.getElementById('yearlyUpdate').style.display = 'none';													
											<%		}%>
																		
																	
										} 
										
										function addFunction2() {									 
										   var profTax = document.getElementById("yearlyProfTax").value;
										   var insurance = document.getElementById("yearlyInsurance").value;
										   var tds = document.getElementById("yearlyTDS").value; 
										   var empPf = document.getElementById("yearlyEmpPF").value;
										   var otherDed = document.getElementById("yearlyOthrDed").value;
										   var cantDed = document.getElementById("yearlyCantDed").value;
										   var  total = 0;	
										   
									         total = Number(profTax)+Number(insurance)+Number(tds)+Number(empPf)+Number(otherDed)+Number(cantDed);									
									         document.getElementById("yearlyTotal").value= total;									  
								   }
								   
								   
										function clear2() {
											document.getElementById("yearlyEmpId").value="";
											document.getElementById("yearlyEmpId").readOnly=false;	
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
														<legend>Deductions</legend>
														</fieldset>
														</td>
													</tr>
												</tbody>
											</table> 
											
											<table width="100%" border="0">
												<tr>
													<td  width="25%" align="right">Employee Id<span class="mandatory">*</span></td>
													<td width="45%"><input type="text" id="yearlyEmpId" name="yearlyEmpId" class="input_field_medium validate[required]">
													<input type='button'  value="Fetch"  onclick="setYearlyDed('getYearlyDedutionsOfEmp');"/>
													<input type='button'  id="clear" name="clear" value="Clear"  onclick="clear2();"/>
													</td>
													<td  width="25%" align="right">Employee Name </td>
													<td><input type="text" id="yearlyEmpFirstName" name="yearlyEmpFirstName" readOnly="true">
												        <input type="hidden" id="YearlyEmpDeductionId" name="yearlyEmpDeductionId" /></td>
												</tr>
                                               											
												<tr>
													<td width="25%" align="right">Department</td>
													<td><select  id="yearlyDepartment" name="yearlyDepartment" >
											              <option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util.getDepartmentType();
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
													<td width="25%" align="right">Position</td>
													<td><select  id="yearlyPosition" name="yearlyPosition"  >
												              <option value="">Select</option>
										                              <%try {
													                              Hashtable ht		= 	util.getPositionType();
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
													<td  width="25%" align="right">Start Date</td>
													<td  width="25%" ><input type="text" id="yearlyStartDate" name="yearlyStartDate" readOnly="true"/></td>
													<td  width="25%" align="right">End Date</td>
													<td  width="25%" ><input type="text" id="yearlyEndDate" name="yearlyEndDate" readOnly="true"/></td>
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:right">Employee PF</div>
													</td>
													<td><input type="text" input name="yearlyEmpPF" id="yearlyEmpPF" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]" onblur="addFunction2()";/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:right">Professional Tax</div>
													</td>
													<td><input type="text" id="yearlyProfTax" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]" name="yearlyProfTax" onblur="addFunction2()";/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
													<div style="float:right">Insurance</div>
													</td>
													<td><input type="text" id="yearlyInsurance" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]" name="yearlyInsurance" onblur="addFunction2()";/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
														<div style="float:right">Canteen Deductions</div>
													</td>
													<td><input type="text" id="yearlyCantDed" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]" name="yearlyCantDed" onblur="addFunction2()";/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
													   <div style="float:right">TDS</div>
													</td>
													<td><input type="text" id="yearlyTDS" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]" name="yearlyTDS" onblur="addFunction2()";/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
													   <div style="float:right">Hostel</div>
													</td>
													<td><input type="text" id="yearlyHostel" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]" name="yearlyHostel" onblur="addFunction2()";/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
													   <div style="float:right">Advance Payment</div>
													</td>
													<td><input type="text" id="yearlyAdvance" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]" name="yearlyAdvance" onblur="addFunction2()";/></td>														
												</tr>
												<tr>
													<td></td>
													<td>	
													  <div style="float:right">Other Deductions</div>
													</td>
													<td><input type="text" id="yearlyOthrDed" class="input_field_medium validate[optional,custom[integer],minSize[0],maxSize[15]]" name="yearlyOthrDed" onblur="addFunction2()";/></td>														
												</tr>
												<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
												<tr>
													<td></td>
													<td align="right">Total:</td>
													<td><input type="text" id="yearlyTotal" value="0" name="yearlyTotal" readOnly="true" /></td>														
												</tr>
												<tr>
													<td colspan="100" align="right">													    
														<input type="button" id="yearlySave" value="Save" name="yearlySave" class="input_field_medium" style="height:25px;width:85px" onclick="setYearlyDed('saveYearlyDeductions');"/>
														<input type="button" id="yearlyUpdate" value="Update" name="yearlyUpdate" class="input_field_medium" style="height:25px;width:85px" onclick="setYearlyDed('updateYearlyDedutions');" />
														<input type='button'  value="Reset"  id="yearlyReset" name="yearlyReset" style="height:25px;width:85px"  onclick="reSetYearlyDed()"/>
													</td>
												</tr>
											</table>
										</td>
									</tr>										
								</table>
								<input type="hidden" id="dispatch" name="dispatch" />	
							</div>
						</form>
					</div>
				</div>				
				<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>" value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />							
				<input type="hidden" id="dispatch" name="dispatch" />
			</div>
		</div>
	</body>
</html>	