<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.ServiceWorkListVO"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>  
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="serviceVO" class="com.cgsl.neura.bean.ServiceWorkListVO" scope="page" />
	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<style>
			a:link,a:visited,a:active{
				color:#000;
			}
			a:hover{
				color:#000000;
			}
		</style>
		<script>
			$(function() {
				var date 		 =	new Date();
				var currentMonth =	date.getMonth();
				var currentDate  =	date.getDate();
				var currentYear  =	date.getFullYear();
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "serviceWork.do?dispatch=searchPendingServices&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "generated_date",bVisible:false },
												{  "sName": "patient_id" },
												{  "sName": "patient_name" },
												{  "sName": "episode_id" },
												{ "sName": "episode_Type" },
												{ "sName": "ser_grp_name" },
												{ "sName": "dept_name" },
												{ "sName": "service_name"},
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Confirm</button>');
															b.button();
															b.on('click',function(){
																var jqxhr = $.post("serviceWork.do?dispatch=confirmService", {type: "data", serId:oData[9],success: function (data) {	}	})
																	.done(function(responseText) { 
																		//grid_refresh();
																		oTable.fnDraw();
																		jQuery.blockUI( { 
																			theme:     true, 
																			title:    'Service Worklist', 
																			message:  responseText, 
																			timeout:   2000 
																		});
																	})
																return false;
															});
															$(nTd).empty();
															$(nTd).prepend(b);
															
													},
													"bSortable": false
												},
												{ "sName": "rendered_ID",bVisible:false}
											]	
							});	
							oTable.fnSetColumnVis( 9, false,false);
							oTable.fnSetColumnVis( 0, false,false );
			}
			//pharmacy cancel
			function pharmacyrefresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable11 = $("#pharmacy").dataTable();
				oTable11.fnDestroy();
				
				var oTableP	=	$("#pharmacy").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "serviceWork.do?dispatch=searchPharmacyPendingServices&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "generated_date",bVisible:false },
												{  "sName": "patient_id" },
												{  "sName": "patient_name" },
												{  "sName": "episode_id" },
												{ "sName": "episode_Type" },
												{ "sName": "ser_grp_name" },
												{ "sName": "dept_name" },
												{ "sName": "service_name"},
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Cancel</button>');
															b.button();
															b.on('click',function(){
																var jqxhr = $.post("serviceWork.do?dispatch=cancelPharmacyService", {type: "data", serId:oData[9],success: function (data) {	}	})
																	.done(function(responseText) { 
																		//grid_refresh();
																		oTableP.fnDraw();
																		jQuery.blockUI( { 
																			theme:     true, 
																			title:    'Service Worklist', 
																			message:  responseText, 
																			timeout:   2000 
																		});
																	})
																return false;
															});
															$(nTd).empty();
															$(nTd).prepend(b);
															
													},
													"bSortable": false
												},
												{ "sName": "rendered_ID",bVisible:false}
											]	
							});	
							oTableP.fnSetColumnVis( 9, false,false);
							oTableP.fnSetColumnVis( 0, false,false);
			}
			
			//Pharmacy Canel
			function searchRec(){
				var formStatus = $('#serviceForm').validationEngine('validate');
				if(formStatus) {
					grid_refresh();	
					pharmacyrefresh();
				}
				
			}	
				
			
			function MM_openBrWindow(theURL,winName,features) {
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			
			
			
			$(document).ready(function(){
				grid_refresh();	
				pharmacyrefresh();
				$("#serviceForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		String msg="";
				if(request.getAttribute("status")!=null){
					msg=request.getAttribute("status").toString();%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Service WorkList', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<%		} %>
		});
		
		
	</script>			 
</head>
<body>
	<div id="content">            
        <div id="wrapper">
		<div style="" id="titletxt">
            <h3>Service Worklist</h3>    
        </div>
			<form name="serviceForm" id="serviceForm" action="serviceWork.do" method="post">
				<table  border="0" width="100%">
					<tr>
						<td  align=right width="40%">Episode Creation Date [From  - To]</td>
						<td  width="15%" align="rignt"><input type="text"  class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"  id="fromDate" name="fromDate" maxlength="10" size="10" value="" />&nbsp; -	</td>
						<td  align="left""><input type="text" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker" id="toDate" name="toDate" maxlength="10" size="10" value="" />     </td>
						<td align="left"><input type="button" name="search" id="search" value="Search" onClick="searchRec()"/></td>
						<!-- <td  align="right">&nbsp;Bed Transfer&nbsp;
							<a href="javascript:MM_openBrWindow('workListBedTransfer.do?dispatch=searchBedTransaferDetails&Type=<%="BT"%>','123','width=975,height=450,scrollbars=Yes'); ">
								<img border="0" src="images/icon_sfs.gif" class="icon">
							</a>
						</td>-->
						<td align="right">Bed Maintenance&nbsp;
							<a href="javascript:MM_openBrWindow('workListBedTransfer.do?dispatch=searchBedTransaferDetails&Type=<%="BM"%>','123','width=975,height=450,scrollbars=Yes'); ">
								<img border="0" src="images/icon_sfs.gif" class="icon">
							</a>
						</td>
					</tr>  
					<tr style="display:none" >
						<td colspan="4">								 
						</td>
						<td align="right">Bed Maintenance&nbsp;
							<a href="javascript:MM_openBrWindow('workListBedTransfer.do?dispatch=searchBedTransaferDetails&Type=<%="BM"%>','123','width=975,height=450,scrollbars=Yes'); ">
								<img border="0" src="images/icon_sfs.gif" class="icon">
							</a>
						</td>
					</tr>
					<input type="hidden" name="dispatch" id="dispatch" />
				</table>
				<div id="container">
					<div id="demo_jui">
						<table id="patient" class="display" width="100%">
							<thead>
								<tr>
									<th>Generated Date</th>
									<th>Patient Id</th>
									<th>Patient Name</th>
									<th>Encounter Id</th>
									<th>Episode Type</th>
									<th>Service Group Name</th>
									<th>Speciality</th>
									<th>Service Name</th>
									<th>Status</th>
									<th>Service Rendered Id</th>
								</tr>
							</thead>
							<tbody> </tbody>
						</table>
						<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Pharmacy Services For Cancellation</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
						</table>
						<table id="pharmacy" class="display" width="100%">
							<thead>
								<tr>
									<th>Generated Date</th>
									<th>Patient Id</th>
									<th>Patient Name</th>
									<th>Encounter Id</th>
									<th>Episode Type</th>
									<th>Service Group Name</th>
									<th>Speciality</th>
									<th>Service Name</th>
									<th>Status</th>
									<th>Service Rendered Id</th>
								</tr>
							</thead>
							<tbody> </tbody>
						</table>						
					</div>
				</div>
			</form>
		</div>
	</div>
</body>