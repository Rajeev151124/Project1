<%@ page import="java.util.Date"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
	<head>
	<style>
			tr.withPriorityCss{
				background-color:#FFA500;
			}
		</style>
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
				//refresh();
			});
			<%	
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			Utility util = Utility.getInstance();
			SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		    Date d= new Date();
			String currDate=sdf1.format(d);
							
		%>
			$('#opdpatient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTableOpd.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTableOpd.fnGetData(this); // get datarow
				/*assign a value to display*/
				var popups1 = [];
				var popups2 = [];
				if(aData[9] == "Pending"){
					if (null != aData) {  // null if we clicked on title row
					
						document.getElementById("patientId").value	=	aData[1];
						document.getElementById("episodeId").value	=	aData[2];
						//document.getElementById("generatedDate").value	=	aData[6];
						document.searchForm.dispatch.value	=	'searchAcknowledgeFromWL';
						$('#searchForm').trigger('submit'); 
					}
				}
				if(aData[9] == "Acknowledged"){
					if (confirm("Do You Want Acknowledgement Print for Patient: "+aData[1]) == true) {
                        var url1		=	'radiologyPrintAck.jsp?srenid='+aData[10];
						var url2		=	'radiologyPrintId.jsp?srenid='+aData[10];
						popups1.push(window.open(url1,'','height=300, width=700'));
						popups2.push(window.open(url2,'','height=450, width=700'));
                    }
				}
			});
			
			function gridRefreshOpd() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#opdpatient").dataTable();
				oTable1.fnDestroy();
				oTableOpd		=	$("#opdpatient").dataTable({
											"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
												//alert(aData[12]);
												if (aData[10] == "Pending") {
													$('td', nRow).css("color", "#000");
												}else{
													$('td', nRow).css("background-color", "#FFA500");
												}                   
												if (aData[12] == "1") {
													$('td', nRow).css("background-color", "#FFA500");
												}
											},
											"bServerSide": true,
											"sAjaxSource": "radiologyWorkListAction.do?dispatch=searchOpd&fromDate="+fromDate+"&toDate="+toDate+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true
								} );
								oTableOpd.fnSetColumnVis( 11, false, false );	
				//setTimeout(gridRefreshOpd, 240000);
			}
			
			//start ipd grid
			/*--row click event to capture row value which is invisible--*/
			$('#ipdpatient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				var popups1 = [];
				var popups2 = [];
				if(aData[12] == "Pending"){
					if (null != aData) {  
						document.getElementById("patientId").value	=	aData[1];
						document.getElementById("episodeId").value	=	aData[2];
						//document.getElementById("generatedDate").value	=	aData[6];
						document.searchForm.dispatch.value	=	'searchAcknowledgeFromWL';
						$('#searchForm').trigger('submit');
						//alert("---:"+aData[14]);
					}
				}
				if(aData[12] == "Acknowledged"){
					if (confirm("Do You Want Acknowledgement Print for Patient: "+aData[1]) == true) {
						var url1		=	'radiologyPrintAck.jsp?srenid='+aData[13];
						var url2		=	'radiologyPrintId.jsp?srenid='+aData[13];
						popups1.push(window.open(url1,'','height=300, width=700'));
						popups2.push(window.open(url2,'','height=450, width=700'));
					}	
				}
			});
			
			function gridRefreshIpd() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#ipdpatient").dataTable();
				oTable1.fnDestroy();
			/*	oTable		=	$("#ipdpatient").dataTable({
									"fnDrawCallback": function() {
										// after table is redrawndo something here
										document.getElementById("patientId").value	=	"";
										document.getElementById("episodeId").value	=	"";
										document.getElementById("generatedDate").value	=	"";
									},
									"bServerSide": true,
									"sAjaxSource": "radiologyWorkListAction.do?dispatch=searchIpd&fromDate="+fromDate+"&toDate="+toDate+"",
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"aoColumns": [	
													{  "sName": "Id",bVisible:false },
													{  "sName": "SNO"},
													{ "sName": "patient_Id" },
													{ "sName": "episode_Id" },
													{ "sName": "patient_name"},
													{ "sName": "serviceName"},
													{ "sName": "prescribed_by"},
													{  "sName": "date" },
													{ "sName": "Action",bVisible:false}
													
												 ]
								});
												oTableOpd.fnSetColumnVis( 8, false , false);*/
												//setTimeout(gridRefreshIpd, 240000); // schedule next refresh after 15sec
												oTable		=	$("#ipdpatient").dataTable( {
														"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
															//alert(aData[14]);
															if (aData[13] == "Pending") {
																$('td', nRow).css("color", "#000");
															}else{
																$('td', nRow).css("background-color", "#FFA500");
															}                   
															if (aData[15] == "1") {
																$('td', nRow).css("background-color", "#FFA500");
															}
														},
														"bServerSide": true,
														"sAjaxSource": "radiologyWorkListAction.do?dispatch=searchIpdEmgDac&fromDate="+fromDate+"&toDate="+toDate+"",
														"bProcessing": true,
														"sPaginationType": "full_numbers",
														"bJQueryUI": true
									} );
								oTable.fnSetColumnVis( 14, false, false );	
			}
			
			$('#search').live('click', function (event) {
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						gridRefreshOpd();
						gridRefreshIpd();
					}
				});
				//gridSampleCollected()
			});
			
			/* Ajax Data grid*/
			var oTableOpd;
			var oTable;
			var sampleTable;
			<!-- -->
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
				gridRefreshOpd();
				gridRefreshIpd();
				//gridSampleCollected()
			});
			
			function refresh(){
				gridRefreshOpd();
				gridRefreshIpd();
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Radiology Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="radiologyWorkListAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" maxlength="10" value="<%=currDate%>"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker" maxlength="10" value="<%=currDate%>"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
									<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>OPD Patients</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="opdpatient" class="display" width="100%">
								<thead>
									<tr>
										
										<th>S No</th>
										<th>Patient Id</th>
										<th>Episode Id</th>
										<th>Patient Name</th>
										<th>Gender</th>
										<th>Age</th>
										<th>Service Alias</th>
										<th>Prescribed By</th>
										<th>Generated By</th>
										<th>Date</th>
										<th>Status</th>
										<th>srenid</th>
										
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>IPD Patients</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="ipdpatient" class="display" width="100%">
								<thead>
									<tr>
										
										<th>S No</th>
										<th>Patient Id</th>
										<th>Episode Id</th>
										<th>Patient Name</th>
										<th>Gender</th>
										<th>Age</th>
										<th>Service Alias</th>
										<th>Prescribed By</th>
										<th>Generated By</th>
										<th>Date</th>
										<th>Bed No.</th>
										<th>Floor</th>
										<th>Nursing Station</th>
										<th>Status</th>
										<th>srenid</th>
										
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
					<input type="hidden" name="generatedDate" id="generatedDate"/>
					<input type="hidden" name="bgcolor" id="bgcolor"/>
				</form>
			</div>
		</div>
	</body>