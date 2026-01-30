
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@page import="com.cgsl.neura.bean.BedCountVO"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
	<head>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">		
		<script src="autocompleteManager/cgslJquery.js"></script>
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<style>
			.hide{
				visibility: hidden
			}
		</style>
		<script>
			
		function set(target) {
			if(document.getElementById('fromDate').value!="null" && document.getElementById('fromDate').value!="" && document.getElementById('toDate').value!="null" && document.getElementById('toDate').value!=""){
				document.searchForm.dispatch.value	=	target;
				$("#searchForm")[0].submit();
			}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Scroll Report', 
					message:  'Search With From Date And To Date', 
					timeout:   2000 
				});
				return false;
			}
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
				$("#fromTime").timepicker();
				$("#toTime").timepicker();
			});	
			
			$(document).ready(function(){ 
				<%if(request.getAttribute("open")!=null ){
                      Integer path =(Integer)request.getAttribute("scrollreport"); %>
                   //var pathValue = "<%=path%>";  Prints/Payment1.pdf"
                     var result = '<%=path%>' + "" + "Payment1.pdf";
						console.log(result); 
                      var wind1 = window.open("Prints/"+result+"","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				       wind1.window.focus();

		<%		}if(request.getAttribute("status")!=null){%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'SCROLL REPORT', 
						message:  'No records found', 
						timeout:   2000 
					});
				<%		}  %>
				$("#searchForm").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
			});
			
		
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Scroll Report</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="scrollReportAction.do" method="post">		
					<table>
						<tr>
							<td id="fromDateLbl">From Date<span class="mandatory">*</span></td>
							<td><input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
							<td id="fromDateLbl">From Time</td>
							<td><input type="text" id="fromTime" name="fromTime"  style="background-color: #ECF6C3;" class="input_field_small" placeholder="HH:MM" readOnly/></td>
							<td id="toDateLbl">To Date<span class="mandatory">*</span></td>
							<td><input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
							<td id="toDateLbl">To Time</td>
							<td><input type="text" id="toTime" name="toTime" style="background-color: #ECF6C3;" class="input_field_small" placeholder="HH:MM" readOnly/></td>
						</tr>
					</table>	
					<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="button" id="printReport" name="printReport" value="Search" onclick="set('displayScrollReport')" />
								<input type="hidden" id="dispatch" name="dispatch" />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>
	