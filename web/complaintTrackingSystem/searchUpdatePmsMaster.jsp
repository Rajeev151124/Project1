   
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	Date d = new Date();
	String currDate=sdf.format(d);
	tp.saveToken(request);
	
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EmpDetailsTbl" scope="page" />

<head>
		<script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
        <script type="text/javascript">
			
			
			
		 	$("#pmsUpdate tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); 
				
			});
				         
      $(function() {
				$( "#dialog_form" ).dialog({
					autoOpen: false,
					height: 180,
					width: 375,
					modal: true,
					buttons: {
						Cancel: function() {
							$( this ).dialog( "close" );
						},
						"OK": function() {
							var flag = $("#dialForm").validationEngine('validate');								
							if(flag){
								document.getElementById("reasonForCancellation").value=document.getElementById("reason").value;
								document.getElementById("pmsNo").value=document.getElementById("pmsNum").value;
								var pms=document.getElementById("pmsNo").value;
								var cancelReason	=	document.getElementById("reasonForCancellation").value;
								if(document.getElementById("reasonForCancellation").value==""){
									alert('Please Enter Reason For Cancellation');
								}else{
									setForCancel(pms,cancelReason);
									$( this ).dialog( "close" );
								}
							}	
						}
					},
					close: function() {
					
					}
				});
			});
			function setForCancel(pms,reason){
				var jqxhr = $.post("pMSServiceReportAction.do?dispatch=pmsCancel", {type: "data", pmsId:pms,CancelReason:reason,success: function (data) {	}	})
							.done(function(responseText) { 
								oTable.fnDraw();
								jQuery.blockUI( { 
									theme:     true, 
									title:    'complaint Cancel Worklist', 
									message:  responseText, 
									timeout:   2000 
								});
							})
			}
			function reasonForCanc(pmsNo){
				$('#dialog_form').empty();
				var hElement = document.createElement("h3");
					hElement.innerHTML ="Reason For Cancellation";
				var divTag1 = document.createElement("div");
					divTag1.className = 'formContainer';
				var ccLabel = document.createElement("div");
					ccLabel.className = 'label';
					ccLabel.setAttribute("style","margin-top:30px");
					ccLabel.innerHTML = "Reason";
				var divTag2 = document.createElement("div");
					divTag2.className = 'formContainer';
				var ccElement = document.createElement("input");
					ccElement.setAttribute("type", "text");
					ccElement.setAttribute("maxlength", "100");
					ccElement.setAttribute("name", "reason");
					ccElement.setAttribute("id", "reason");
					ccElement.setAttribute("class", "validate[required]");
			
				var ccHidElement1 = document.createElement("input");
					ccHidElement1.setAttribute("type", "hidden");
					ccHidElement1.setAttribute("name", "pmsNum");
					ccHidElement1.setAttribute("id","pmsNum" );
					ccHidElement1.setAttribute("value", pmsNo);
					
				var formEl = document.createElement("form");
					formEl.setAttribute("name","dialForm");
					formEl.setAttribute("id","dialForm");
				ccLabel.appendChild(ccElement);
				ccLabel.appendChild(ccHidElement1);
				divTag1.appendChild(ccLabel);
				formEl.appendChild(divTag1);
					
				$('#dialog_form').append(formEl);
			
				$("#dialForm").validationEngine();
				$( "#dialog_form" ).dialog( "open" );
			}
			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
			
		$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
				$('#fromDate').val('<%=currDate%>');
				$('#toDate').val('<%=currDate%>');
				gridRefresh();
			});	
			var oTable;
			function gridRefresh(){
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#pmsUpdate").dataTable();
			   oTable1.fnDestroy();
				oTable	=	$("#pmsUpdate").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "pMSServiceReportAction.do?dispatch=searchUpdatePmsDetails&fromDate="+fromDate+"&toDate="+toDate,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,			
								"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
							                	if(aData[11] != "" & aData[11] != "0" & aData[7]!="Cancel"){	
												$('td:eq(8)', nRow).html('<a href="#fractionDetailsAction"> Update </a>'),
												$('td:eq(8)', nRow).addClass('clickable').click(function() {					
												var url='searchUpdatePms.jsp?pmsID='+aData[11];
												var targetWin = window.open(url,'_blank','scrollbars=yes,width=1500,height=1500;');
												location.reload(true)
												});
								         }	
									},
									"aoColumns": [	{  "sName": "sno"},
												{  "sName": "equipment_code" },
												{  "sName": "equipment_desc" },
												{ "sName": "model" },
												{ "sName": "serialNo" },
												{ "sName": "pms_schedule" },
												{ "sName": "pms_schedule_date_time"},
												{  "sName": "status" },
												{ "sName": "update"},
												{
													"aTargets": [0],
								"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
														if(oData[7]!="Cancel"){
															var b = $('<button style="margin:0">Cancel</button>');
															b.button();
															b.on('click',function(){
																var pmsNo=oData[11];
																reasonForCanc(pmsNo);
																return false;
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														}
													}
												},
												{ "sName": "pms_schedule_by"},
										]
							
							});
			}
				$('#search').live('click', function (event) {
			var formStatus = $('#searchForm').validationEngine('validate');
			if(formStatus) {
				gridRefresh();
			}
		});
		</script>
    </head>
	<body id="dt_example">
	<div id="dialog_form" title="Please Enter Remarks Here"></div>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Search/Update PMS Master</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="pMSServiceReportAction.do" method="post">			
					<div id="container">
					<div>
						<table width="100%">
								<tr>
									<td>From Date<span class="mandatory">*</span></td>
									<td><input type="text" id="fromDate" readOnly  name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
									<td>To Date<span class="mandatory">*</span></td>
									<td><input type="text" id="toDate" readOnly  name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker" /></td>
								
									<td align="right"><input type="button" id="search" name="search" value="Search" /></td>
								</tr>
								<input type="hidden" name="reasonForCancellation" id="reasonForCancellation" />
								<input type="hidden" name="dispatch" id="dispatch"/>
                                <input type="hidden" name="pmsID" id="pmsID"/>		
									<input type="hidden" name="pmsNo" id="pmsNo"/>
							</table></div>
						<div id="demo_jui">
							<table id="pmsUpdate" class="display" width="100%">
								<thead>
									<tr>
									    <th width="1%">S.No</th>
										<th width="5%">Equipment Code</th>
										<th width="25%">Equipment Desc</th>
										<th width="25%">Model</th>
										<th width="25%">Serial No</th>
										<th width="25%">PMS Schedule</th>
										<th width="25%">PMS Schedule Date & Time</th>
										<th width="25%">Status</th>
										<th width="25%">Update </th>
										<th width="25%">Cancel</th>
										<th width="25%">PMS Schedule By</th>
									</tr>
								</thead>
								<tbody> </tbody>
								<input type="hidden" name="pmsNo" id="pmsNo"/>
								<input type="hidden" name="equipmentId" id="equipmentId"/>												
							</table>
						</div>
					</div>	
					
					
				</form>
			</div>
		</div>
    </body>