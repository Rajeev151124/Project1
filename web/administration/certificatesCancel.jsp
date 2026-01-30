<%@ page import="java.util.Date"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<% Utility util = Utility.getInstance();%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>

<html>
<head>
<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>

	<head>
		<script type="text/javascript">
		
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
						document.getElementById("sickLeaveId").value=document.getElementById("slccId").value;
						
						if(document.getElementById("reasonForCancellation").value==""){
							alert('Please Enter Reason For Cancellation');
						}else{
							setForCancel('cancelCertificate');
							$( this ).dialog( "close" );
						}
					}	
				}
			},
			close: function() {
			
			}
		});
	});	
	$(function() {
		$( "#dialog_form2" ).dialog({
			autoOpen: false,
			height: 180,
			width: 375,
			modal: true,
			buttons: {
				Cancel: function() {
					$( this ).dialog( "close" );
				},
				"OK": function() {
					var flag = $("#dialForm2").validationEngine('validate');								
					if(flag){
						document.getElementById("reasonForCancellation").value=document.getElementById("reason").value;
						document.getElementById("fitnessCertiId").value=document.getElementById("fitId").value;
						
						if(document.getElementById("reasonForCancellation").value==""){
							alert('Please Enter Reason For Cancellation');
						}else{
							setForCancel('cancelCertificateFitness');
							$( this ).dialog( "close" );
						}
					}	
				}
			},
			close: function() {
			
			}
		});
	});
			$(document).ready(function () {
                $("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
                  // slcgrid();
				//var aData2 = oTable.fnGetData(this); 
				
				/*assign a value to display*/
							
			});
						
			/*--row click event to capture row value which is invisible--*/
			$('#slcId tbody tr').live('click', function (event) {        
				
				
				$(oTable.fnSettings().aoData).each(function () {
					
					$(this.nTr).removeClass('row_selected');
					
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#slcId tbody tr").live('dblclick',function (event) {
					
				var aData = oTable.fnGetData(this); 
				
				
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("employeeID").value	=	aData[1];
					document.getElementById("employeeID2").value	=	aData[12];
				}
				
				if(document.getElementById("employeeID2").value=="Pending"){
			//	document.searchForm.dispatch.value	=	'displayFitnessCertificate';
		//	$('#searchForm').trigger('submit');
				}else{
					jQuery.blockUI({ 
							theme:     true, 
							title:    'Medical Certificate Approve', 
							message:  'Record Already Approved', 
							timeout:   2000 
						});
				}
			});
			
			
			$('#slcId2 tbody tr').live('click', function (event) { 
				$(oTable1.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			$("#slcId2 tbody tr").live('dblclick',function (event) {
				var aData1 = oTable1.fnGetData(this); 
				if (null != aData1) { 
                     		// null if we clicked on title row
					document.getElementById("employeeID3").value	=	aData1[1];
					document.getElementById("employeeID4").value	=	aData1[13];
					document.getElementById("slcItemId").value	=	aData1[15];
					
				}
				if(document.getElementById("employeeID4").value=="Pending"){
				//document.searchForm.dispatch.value	=	'displayFitnessCertificate2';
			//	$('#searchForm').trigger('submit');
				}else{
					jQuery.blockUI({ 
							theme:     true, 
							title:    'Fitness Approve', 
							message:  'Record Already Approved', 
							timeout:   2000 
						});
				}
			});
			
			
			$(function() {
			$('#slcFromDate,#slcFromDate3').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
			});
			$('#slcToDate,#slcToDate3').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
			});
				$('#slcsearch').live('click', function (event) {
				//	alert("65135468");
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						slcgrid();
					}
					
				});
			$('#slcsearch2').live('click', function (event) {
					var formStatus = $('#searchForm').validationEngine('validate');
							if(formStatus) {
						slcgrid2();
							}
				});
			
		});
			
	function reasonForCanc(slcId,slcitemid){
		//alert(slcitemid);
		document.getElementById("slcItemId").value	=	slcitemid;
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
			ccElement.setAttribute("name", "reason");
			ccElement.setAttribute("id", "reason");
			ccElement.setAttribute("class", "validate[required]");
		//slc Id
		var ccHidElement1 = document.createElement("input");
			ccHidElement1.setAttribute("type", "hidden");
			ccHidElement1.setAttribute("name", "slccId");
			ccHidElement1.setAttribute("id","slccId" );
			ccHidElement1.setAttribute("value", slcId);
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
	function reasonForCancFitness(fitnessId){
		$('#dialog_form2').empty();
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
			ccElement.setAttribute("name", "reason");
			ccElement.setAttribute("id", "reason");
			ccElement.setAttribute("class", "validate[required]");
		//fit Id
		var ccHidElement1 = document.createElement("input");
			ccHidElement1.setAttribute("type", "hidden");
			ccHidElement1.setAttribute("name", "fitId");
			ccHidElement1.setAttribute("id","fitId" );
			ccHidElement1.setAttribute("value", fitnessId);
		var formEl = document.createElement("form");
			formEl.setAttribute("name","dialForm2");
			formEl.setAttribute("id","dialForm2");
		ccLabel.appendChild(ccElement);
		ccLabel.appendChild(ccHidElement1);
		divTag1.appendChild(ccLabel);
		formEl.appendChild(divTag1);
		$('#dialog_form2').append(formEl);
		$("#dialForm2").validationEngine();
		$( "#dialog_form2" ).dialog( "open" );
	}
			var oTable ;
			function slcgrid(){
				
			var fromDate=	document.getElementById("slcFromDate").value;
			
			var toDate	=	document.getElementById("slcToDate").value;
		
			
				 oTable = $("#slcId").dataTable();
				oTable.fnDestroy();
				
				oTable=	$("#slcId").dataTable( {
								
								"bServerSide": true,
								"sAjaxSource": "fitnessCertificateAction.do?dispatch=searchFitnessCertificateCancel&fromDateSickLeave="+fromDate+"&toDateSickLeave="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Cancel</button>');
															b.button();
															b.on('click',function(){																
																reasonForCancFitness(oData[1]);
																return false;	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												}
											  ]
								
							});
							oTable.fnSetColumnVis( 0, false, false );
							document.getElementById('slcId').style.display="table";
							
			
			}
			
			
			var oTable1 ;
			function slcgrid2(){
				
		var fromDate=	document.getElementById("slcFromDate3").value;
			var toDate	=	document.getElementById("slcToDate3").value;
			
			
				 oTable1 = $("#slcId2").dataTable();
				oTable1.fnDestroy();
				oTable1	=	$("#slcId2").dataTable( {
								
								"bServerSide": true,
								"sAjaxSource": "sickLeaveCertificateAction.do?dispatch=sickLeaveCertificateApprovalCancel&fromDateSickLeave="+fromDate+"&toDateSickLeave="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt"},
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Cancel</button>');
															b.button();
															b.on('click',function(){																
																reasonForCanc(oData[1],oData[15]);
																return false;	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},{  "sName": "Id",
													"bVisible": false }
																							
												
												
											  ]
								
							});
							oTable1.fnSetColumnVis( 0, false, false );
							document.getElementById('slcId2').style.display="table";
							
			
			}
			
			function myFunction(){
			var ctype=document.getElementById('certificateType').value;
			if(ctype=="1"){
                      slcgrid2();
				document.getElementById('sickDiv').style.display="block";
				document.getElementById('fitDiv').style.display="none";
				document.getElementById('ftDateDiv1').style.display="none";
				document.getElementById('ftDateDiv2').style.display="none";
				
				
			}
			else if(ctype=="2"){
			//	alert("good");
				slcgrid();
				document.getElementById('fitDiv').style.display="block";
				
				document.getElementById('ftDateDiv2').style.display="none";
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('ftDateDiv1').style.display="none";
			}

			else{
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('fitDiv').style.display="none";
			}
		}
		
		function setForCancel(target){
		document.searchForm.dispatch.value=target;
		document.getElementById('searchForm').action = "certificatesCancellationAction.do";
		$('#searchForm').trigger('submit');
	}
	
		$(document).ready(function() {
		<% 	if(request.getAttribute("status") != null) {
				String status 	=	(String) request.getAttribute("status");%>
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Certificate Cancellation', 
					message:  '<%=status%>', 
					timeout:   4000 
				});
		<% 	}%>
	});

		</script>
	</head>
	<body>
	<div id="dialog_form" title="Cancel Sick Leave"></div>
	<div id="dialog_form2" title="Cancel Fitness Leave"></div>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>CANCELLED CERTIFICATES</h3>
				</div>
					<form id="searchForm" name="searchForm" action="certificatesCancellationAction.do" method="post">					
						<table>
							<tr>
								<td width="30%">Certificate Type </td>
								<td width="70%">
									<select id="certificateType" onchange="myFunction()">
										<option value="0">SELECT</option>
										<option value="2">FITNESS CERTIFICATE</option>
										<option value="1">SICK LEAVE CERTIFICATE</option>
									</select>
								</td>
							</tr>
						</table>
						<div id="fitDiv" name="fitDiv" style="display:none">
							<div>
								<table id="ftDateDiv2" >
									<tr>
										<td>From Date</td>
										<td><input type="text" id="slcFromDate" name="slcFromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker" /></td>
										<td>To Date</td>
										<td><input type="text" id="slcToDate" name="slcToDate" class="input_field_medium validate[custom[custdate],future[#slcFromDate],past[now]] text-input datepicker"/></td>
										<td><input type="button" id="slcsearch" name="slcsearch" value="Search"/></td>
									</tr>
								</table>
							</div>
						
							<div>
								<table id="fitHead"  width="100%" style="display:none">
									<tbody>
										<tr align="left">
											<td>
												<fieldset class="step">
													<legend>Fitness Certificate</legend>
												</fieldset>
											</td>
										</tr>
									</tbody>
								</table>
								<table id="slcId" class="display" width="100%" style="display:none">
									<thead>
										<tr>
											<th>id</th>
											<th>SNo</th>
											<th>Patient Id</th>
											<th>Patient Name</th>
											<th>Father Name</th>
											<th>AGE</th>
											<th>Purpose of</th>
											<th>Date</th>											
											<th>Medical Officer</th>
											<th>Reg No.</th>											
											<th>Generated By</th>
											<th>Generated Date</th>	
											<th>Status</th>
                                            <th>Cancel</th>											
                                            										
										</tr>
									</thead>
									<tbody> </tbody>
								</table>
								
							</div>
						</div>
						<div id="sickDiv" name="sickDiv" style="display:none">
							<div>
								<table id="ftDateDiv1" style="display:none">
									<tr>
										<td>From Date</td>
										<td><input type="text" id="slcFromDate3" name="slcFromDate3" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
										<td>To Date</td>
										<td><input type="text" id="slcToDate3" name="slcToDate3" class="input_field_medium validate[required,custom[custdate],future[#slcFromDate],past[now]] text-input datepicker"/></td>
										<td><input type="button" id="slcsearch2" name="slcsearch2" value="Search"/></td>
									</tr>
								</table>
							</div>
						
							<div>
								<table id="slcHead"  width="100%" style="display:none">
									<tbody>
										<tr align="left">
											<td>
												<fieldset class="step">
													<legend>Sick Leave Certificate</legend>
												</fieldset>
											</td>
										</tr>
									</tbody>
								</table>
								<table id="slcId2" class="display" width="100%" style="display:none">
									<thead>
										<tr>
											<th>id</th>
											<th>SNo</th>
											<th>Patient Id</th>
											<th>Patient Name</th>
											<th>Disease</th>
											<th>Age</th>
											<th>Date</th>
											<th>From</th>
											<th>To</th>
											<th>Resume From</th>
											<th>Doctor Name</th>
											<th>Generated By</th>
											<th>Generated Date</th>
											<th>Status</th>	
											<th>Cancel</th>	
											<th>Slc Item Id</th>
											
										</tr>
									</thead>
									<tbody> </tbody>
								</table>
								
							</div>
						</div>
					<input type="hidden" name="sickLeaveId" id="sickLeaveId"/>
					<input type="hidden" name="fitnessCertiId" id="fitnessCertiId"/>
						<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="employeeID" id="employeeID"/>
					<input type="hidden" name="employeeID2" id="employeeID2"/>
					<input type="hidden" name="employeeID3" id="employeeID3"/>
					<input type="hidden" name="employeeID4" id="employeeID4"/>
					<input type="hidden" name="slcItemId" id="slcItemId"/>
					<input type="hidden" name="reasonForCancellation" id="reasonForCancellation"/>
					</form>
			</div>
		</div>		
	</body>