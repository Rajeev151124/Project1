   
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

<head>
		<script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
        <script type="text/javascript">
			
			$("#pmsServiceWl tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this);
			
			});
				$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
				$('#fromDate').val('<%=currDate%>');
				$('#toDate').val('<%=currDate%>');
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
								document.getElementById("statRemarks").value=document.getElementById("remarks").value;
								document.getElementById("pms").value=document.getElementById("pmsVal").value;
								var pmsId=document.getElementById("pms").value;
								var RemarksOfStatus	=	document.getElementById("statRemarks").value;
								if(document.getElementById("statRemarks").value==""){
									alert('Please Enter Remarks');
								}else{
									setForCancel(pmsId,RemarksOfStatus);
									$( this ).dialog( "close" );
								}
							}	
						}
					},
					close: function() {
					
					}
				});
			});
			function setForCancel(pmsId,RemarksOfStatus){
				var jqxhr = $.post("pMSServiceWorklistAction.do?dispatch=statusRemarks", {type: "data", pmsId:pmsId,RemarksOfStatus:RemarksOfStatus,success: function (data) {	}	})
							.done(function(responseText) { 
								oTable.fnDraw();
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Remarks Saved succesfully', 
									message:  responseText, 
									timeout:   2000 
								});
							})
			}
			function setForCancel1(pms){
                       var result =pms;								
							if(result!=""){
								$('<div></div>').appendTo('body')
								.html('<div><h6><br>Do you want to Cancel it?</h6></div>')
								.dialog({
									modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
									width: 'auto', resizable: false,
									buttons: {
										Yes: function () {
											$(this).remove();
											 $.ajax({
					                    	type: "POST",
						                    url: "pMSServiceWorklistAction.do?dispatch=statusCancelRemarks&pms="+pms,
						
						                       success: function(data){
                                                        jQuery.blockUI( { 
			                                                  theme:     true, 
			                                                  title:    'Service Details', 
			                                                  message:  'Service Cancelled Successfully', 
			                                                  timeout:   80000 
			                                                   }); 	
	                                                      location.reload();															  
						                         }
									
					                      });
										  
										},
							     
										No: function () {
											$(this).dialog("close");
										}
									},
									close: function (event, ui) {
										$(this).remove();
									}
									 
							});
					}
				
			}
			function reasonForCanc(pms){

				$('#dialog_form').empty();
				var hElement = document.createElement("h3");
					hElement.innerHTML ="Remarks";
				var divTag1 = document.createElement("div");
					divTag1.className = 'formContainer';
				var ccLabel = document.createElement("div");
					ccLabel.className = 'label';
					ccLabel.setAttribute("style","margin-top:30px");
					ccLabel.innerHTML = "Remarks";
				var divTag2 = document.createElement("div");
					divTag2.className = 'formContainer';
				var ccElement = document.createElement("input");
					ccElement.setAttribute("type", "text");
					ccElement.setAttribute("maxlength", "100");
					ccElement.setAttribute("name", "remarks");
					ccElement.setAttribute("id", "remarks");
					ccElement.setAttribute("class", "validate[required]");
			
				var ccHidElement1 = document.createElement("input");
					ccHidElement1.setAttribute("type", "hidden");
					ccHidElement1.setAttribute("name", "pmsVal");
					ccHidElement1.setAttribute("id","pmsVal" );
					ccHidElement1.setAttribute("value", pms);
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
			
			var oTable;
			
		function gridRefresh(){
					var fromDate=document.getElementById('fromDate').value;
				    var toDate=document.getElementById('toDate').value;
					var maintainBy=document.getElementById('maintainBy').value;
			        var oTable1 = $("#pmsServiceWl").dataTable();
			     oTable1.fnDestroy();
				 oTable	=	$("#pmsServiceWl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "pMSServiceWorklistAction.do?dispatch=searchPmsDetails&fromDate="+fromDate+"&toDate="+toDate+"&maintainBy="+maintainBy,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
                         "fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
							 var pmsId=aData[11];
											if(aData[6] == "Completed" ){
												$('td:eq(6)', nRow).html('<a href="#test">' + aData[6] + '</a>'),
												$('td:eq(6)', nRow).addClass('clickable').click(function() {
											 var url='savePmsMasterCompletedDetails.jsp?pmsId='+pmsId;
			                                 var targetWin = window.open(url,'123','overflow:auto','scrollbars=yes,width=1500,height=1500;');
											 location.reload(true);
												});
								         }	
									},
								"aoColumns": [	{  "sName": "sno" },
												{ "sName": "equipment_code" },
												{ "sName": "equipment_desc"},
												{ "sName": "model",},
												{ "sName": "serial_no"},
												{ "sName": "pms_schedule"},
												{
														"aTargets": [0],
														"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){													if((oData[6]=="Pending")){
																var b = $('<button style="margin:0;height:50px;font-size:8pt;">' + oData[6] + '</button>');
																b.button();
																b.on('click',function(){
																var pms=oData[11];
																reasonForCanc(pms);
																return false;
																});
																$(nTd).empty();
																$(nTd).prepend(b);
															}
														},
														"bSortable": false
													},
											    { "sName": "pms_schedule_date"},
												{ "sName": "remarks"},
											{
														"aTargets": [0],
														"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															if((oData[6]=="Pending" || oData[6]=="In Process" || oData[6]=="Opened")){
																var b = $('<button style="margin:0">Cancel</button>');
																b.button();
																b.on('click',function(){
																var pms=oData[11];
																setForCancel1(pms);
																
																return false;
																});
																$(nTd).empty();
																$(nTd).prepend(b);
															}
														
														},
														"bSortable": false
													},
													{ "sName": "maintain_by"},
											 ],
									"fnDrawCallback": function() {
																$('#pmsServiceWl tr').on('mouseenter', function (e) {
																	var data = "";
																	if ( typeof oTable != 'undefined' ) {
																		data = oTable.fnGetData(this);
																		if(data!=null){
																			if(data[6]=="In Process"){
																				$('#myMenu').enableContextMenuItems('#Completed,#In Process,#Pending');;	
																					}
																					else if(data[6]=="Pending"){
																						$('#myMenu').enableContextMenuItems('#Completed,#In Process,#Pending');
																					}
																					else if(data[6]=="Completed"){
																					$('#myMenu').disableContextMenuItems('#Completed,#In Process,#Pending');  
																					}
																					else if(data[6]=="Opened"){
																					$('#myMenu').enableContextMenuItems('#Completed,#In Process,#Pending');
																					}
																					else if(data[6]=="Cancel"){  
																					$('#myMenu').disableContextMenuItems('#Completed,#In Process,#Pending');  

																					}
																					
																					
																		}
																	};
																			$(this).contextMenu({
																				menu: 'myMenu',
																				data:data															
																			},
																			function (action, el, pos, data) {
																				if((action == "In Process") || (action == "Pending") || (action == "Completed")){
																				
																var jqxhr = $.post("pMSServiceWorklistAction.do?dispatch=getStatusDetails", {type: "data", pmsId:data[11],value:action,success: function (data){} })
                                                                 .done(function(responseText) {																 
																		if(responseText == "Pms Status Changed succesfully") {
																			oTable.fnDraw();	
																				
																		}
																 })
															}
															});
															
														}); 
													 $('#myMenu tr').on('mouseout', function (e) {
													 $(".contextMenu").hide();
												    });
											}
							});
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
				gridRefresh();
			});				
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
					<h3>PMS Service WL</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="pMSServiceWorklistAction.do" method="post">			
					<div id="container">
					<div>
						<table width="100%">
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" readOnly  name="fromDate" class="input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker" /></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" readOnly  name="toDate" class="input_field_medium validate[optional,custom[custdate],future[#fromDate],past[now]] text-input datepicker" /></td>
									<td align="left">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Maintain By
						            <select name="maintainBy" id="maintainBy" class="input_field_mdropdown validate[optional]">
							              <option value="">Select</option>
							              <option value="BIO-MEDICAL(CSSD/UPS MAINTENANCE)">BIO-MEDICAL(CSSD/UPS MAINTENANCE)</option>
							              <option value="INFORMATION TECHNOLOGY">INFORMATION TECHNOLOGY</option>
							        </select>
							</td>
						            <td align="right"><input type="button" id="search" name="search" value="Search" /></td>
							 </tr>
                                <input type="hidden" name="statRemarks" id="statRemarks" />
								<input type="hidden" name="dispatch" id="dispatch"/>
                                <input type="hidden" name="pms" id="pms"/>							

                      </table>
				   </div>
						<div id="demo_jui">
							<table id="pmsServiceWl" class="display" width="100%">
								<thead>
									<tr>
									    <th width="25%">S.No</th>
									    <th width="25%">Equipment Code</th>
										<th width="25%">Equipment Description</th>
										<th width="25%">Model</th>
										<th width="25%">Serial No</th>
										<th width="25%">PMS Schedule</th>
										<th width="25%">PMS Status</th>
										<th width="25%">PMS Schedule Date</th>
										<th width="25%">Remarks</th>
								        <th width="25%">Cancel</th>
										<th width="25%">Maintain By</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
						
				</form>
			</div>
		</div>
		<ul id="myMenu" class="contextMenu">
			<li ><a href="#In Process">In Process </a></li>
			<li ><a href="#Pending">Pending</a></li>
 		<li ><a href="#Completed">Completed</a></li>
		
		</ul>
    </body>