<%@ page import="java.util.Date"%>
	<head>
	    <script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript">
		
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
			
			function gridRefresh() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#patient").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "LabHistopathologyWLAction.do?dispatch=searchLabHistoWL&fromDate="+fromDate+"&toDate="+toDate+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"fnDrawCallback": function() {
															$('#patient tr').on('mouseenter', function (e) {
																var data = "";
																if ( typeof oTable != 'undefined' ) {
																	data = oTable.fnGetData(this);
																	if(data!=null){
																		    if(data[9]=="Pending"){
																				$('#myMenu').disableContextMenuItems('#Accession/Grossing,#Frozen,#Processing,#Enbedding/Cutting/Staining,#Submission,#Re-Submission,#Report for Typing');
																				$('#myMenu').enableContextMenuItems('#BarCode');	
																			}else if(data[9]=="BarCode"){
																				$('#myMenu').disableContextMenuItems('#Frozen,#Processing,#Enbedding/Cutting/Staining,#Submission,#Re-Submission,#Report for Typing');
																				$('#myMenu').enableContextMenuItems('#BarCode,#Accession/Grossing');
																			}else if(data[9]=="Accession/Grossing"){
																				$('#myMenu').disableContextMenuItems('#Accession/Grossing,#Enbedding/Cutting/Staining,#Submission,#Re-Submission,#Report for Typing');
																				$('#myMenu').enableContextMenuItems('#BarCode,#Frozen,#Processing');
																			}else if(data[9]=="Processing" || data[9]=="Frozen"){
																				$('#myMenu').disableContextMenuItems('#Accession/Grossing,#Frozen,#Processing,#Submission,#Re-Submission,#Report for Typing');
																				$('#myMenu').enableContextMenuItems('#BarCode,#Enbedding/Cutting/Staining');
																			}else if(data[9]=="Enbedding/Cutting/Staining"){
																				$('#myMenu').disableContextMenuItems('#Accession/Grossing,#Frozen,#Processing,#Enbedding/Cutting/Staining,#Re-Submission,#Report for Typing');
																				$('#myMenu').enableContextMenuItems('#BarCode,#Submission');
																			}else if(data[9]=="Submission"){
																				$('#myMenu').disableContextMenuItems('#Accession/Grossing,#Frozen,#Processing,#Enbedding/Cutting/Staining,#Submission');
																				$('#myMenu').enableContextMenuItems('#BarCode,#Re-Submission,#Report for Typing');
																			}else if(data[9]=="Re-Submission"){
																				$('#myMenu').disableContextMenuItems('#Accession/Grossing,#Frozen,#Processing,#Enbedding/Cutting/Staining,#Submission');
																				$('#myMenu').enableContextMenuItems('#BarCode,#Re-Submission,#Report for Typing');
																			}else if(data[9]=="Report for Typing"){
																				$('#myMenu').disableContextMenuItems('#Accession/Grossing,#Frozen,#Processing,#Enbedding/Cutting/Staining,#Submission,#Re-Submission,#Report for Typing');
																				$('#myMenu').enableContextMenuItems('#BarCode');
																			}
																			//$('#myMenu').enableContextMenuItems('#BarCode,#Accession/Grossing,#Frozen,#Processing,#Enbedding/Cutting/Staining,#Submission,#Re-Submission,#Report for Typing');	
																		$(this).contextMenu({
																				menu: 'myMenu',
																				data:data															
																			},
																			function (action, el, pos, data) {
																				if(action == "BarCode"){
																					var url='labHistoSampCollect.do?dispatch=collectHistoSamp&sampleId='+data[0]+'&patientId='+data[1]+'&episodeId='+data[3]+'&orderId='+data[4]+'&service='+data[6]+'&serviceId='+data[10]+'&histoPStatus='+action;
																					var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:400;');
																				}
																				if(action == "Accession/Grossing"){
																					var jqxhr = $.post("updateHistoPStatusAction.do?dispatch=updateHistoPStatus", {type: "data",sampleId:data[0],histoPStatus:action,success: function (data){
																					} }).done(function(responseText) { 																					
																						if(responseText == "success") {																				
																							oTable.fnDraw();
																							
																						} 
																					})																									
																				}
																				if(action == "Frozen"){
																					var jqxhr = $.post("updateHistoPStatusAction.do?dispatch=updateHistoPStatus", {type: "data",sampleId:data[0],histoPStatus:action,success: function (data){
																					} }).done(function(responseText) { 																					
																						if(responseText == "success") {																				
																							oTable.fnDraw();
																							
																						} 
																					})	
																				}
																				if(action == "Processing"){
																					var jqxhr = $.post("updateHistoPStatusAction.do?dispatch=updateHistoPStatus", {type: "data",sampleId:data[0],histoPStatus:action,success: function (data){
																					} }).done(function(responseText) { 																					
																						if(responseText == "success") {																				
																							oTable.fnDraw();
																							
																						} 
																					})	
																				}
																				if(action == "Enbedding/Cutting/Staining"){
																					var jqxhr = $.post("updateHistoPStatusAction.do?dispatch=updateHistoPStatus", {type: "data",sampleId:data[0],histoPStatus:action,success: function (data){
																					} }).done(function(responseText) { 																					
																						if(responseText == "success") {																				
																							oTable.fnDraw();
																							
																						} 
																					})	
																				}
																				if(action == "Submission"){
																					var url='histoPStatus.jsp?sampleId='+data[0]+'&histoPStatus='+action;
																					var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:400;');
																				} 
																				if(action == "Re-Submission"){
																					var url='histoPStatus.jsp?sampleId='+data[0]+'&histoPStatus='+action;
																					var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:400;');
																				}
																				if(action == "Report for Typing"){
																					var jqxhr = $.post("updateHistoPStatusAction.do?dispatch=updateHistoPStatus", {type: "data",sampleId:data[0],histoPStatus:action,success: function (data){
																					} }).done(function(responseText) { 																					
																						if(responseText == "success") {																			
																							oTable.fnDraw();
																							
																						} 
																					})	
																				}
																		    });
																	}
																}
															});

															$('#myMenu tr').on('mouseout', function (e) {
																$(".contextMenu").hide();
															});
											}
											
											
								    } );
								oTable.fnSetColumnVis( 0, false,false);
								oTable.fnSetColumnVis( 10, false,false );
			}
			
			function dateValidation() {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus){
				gridRefresh();
				}
			}
			/* Ajax Data grid*/
			var oTableOpd;
			var oTable;
			var sampleTable;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Lab', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>	
				gridRefresh();
			});
			
			function refresh(){
				gridRefresh();
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Lab Histopathology WL</h3>
				</div>
				<form id="searchForm" name="searchForm" action="LabHistopathologyWLAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],past[now],required] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],past[now],required] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search" onclick="dateValidation();"/></td>
									<td align="right" width="53%"><a href="javascript:refresh();" id="clickRefresh"><b>Refresh</b></a></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Acknowledged Patients</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
									    <th>SampleID</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Encounter Id</th>
										<th>Order Id</th>
										<th>Barcode Id</th>
										<th>Service Name</th>
										<th>Generated Time</th>
										<th>Status</th>
										<th>PStatus</th>
										<th>Service ID</th>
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
		    <li ><a href="#BarCode" id="BarCode">BarCode</a></li>
			<li ><a href="#Accession/Grossing" id="Accession/Grossing">Accession/Grossing</a></li>
			<li ><a href="#Frozen" id="Frozen">Frozen</a></li>
			<li ><a href="#Processing" id="Processing">Processing</a></li>
			<li ><a href="#Enbedding/Cutting/Staining" id="Enbedding/Cutting/Staining" >Enbedding/Cutting/Staining</a></li>	
			<li><a href="#Submission" id="Submission">Submission</a></li>
            <li><a href="#Re-Submission" id="Re-Submission">Re-Submission</a></li>
            <li><a href="#Report for Typing" id="Report for Typing">Report for Typing</a></li>			
		</ul>
	</body>