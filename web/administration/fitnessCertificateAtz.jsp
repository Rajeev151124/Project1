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
				
				/* if(document.getElementById("employeeID2").value=="Pending"){
				document.searchForm.dispatch.value	=	'displayFitnessCertificate';
				$('#searchForm').trigger('submit');
				}else{
					jQuery.blockUI({ 
							theme:     true, 
							title:    'Medical Certificate Approve', 
							message:  'Record Already Approved', 
							timeout:   2000 
						});
				} */
				
				if(document.getElementById("employeeID2").value=="Pending"){
					document.searchForm.dispatch.value	=	'displayFitnessCertificate';
				    $('#searchForm').trigger('submit');
					}else if(document.getElementById("employeeID2").value=="Cancelled"){
						jQuery.blockUI({ 
								theme:     true, 
								title:    'Note', 
								message:  'Fitness Certificate Cancelled', 
								timeout:   2000 
							});
					}else{
						jQuery.blockUI({ 
								theme:     true, 
								title:    'Fitness Approve', 
								message:  'Fitness Certificate Already Approved', 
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
					//alert(aData1[15]);
				}
				if(document.getElementById("employeeID4").value=="Pending"){
				document.searchForm.dispatch.value	=	'displayFitnessCertificate2';
			    $('#searchForm').trigger('submit');
				}else if(document.getElementById("employeeID4").value=="Cancelled"){
					jQuery.blockUI({ 
							theme:     true, 
							title:    'Note', 
							message:  'Sickness Certificate Cancelled', 
							timeout:   2000 
						});
				}else{
					jQuery.blockUI({ 
							theme:     true, 
							title:    'Sickness Approve', 
							message:  'Sickness Certificate Already Approved', 
							timeout:   2000 
						});
				}
			});
			
			
			
			
			
			$(function() {
			$('#smcFromDate,#slcFromDate,#dFromDate,#mlcFromDate,#mlcTrekFromDate,#slcFromDate3').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
			});
			$('#smcToDate,#slcToDate,#dToDate,#mlcToDate,#mlcTrekToDate,#slcToDate3').datepicker({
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
				$('#dc').live('click', function (event) {
					var formStatus = $('#searchForm').validationEngine('validate');
						if(formStatus) {
						dcgrid();
					}
				});
				$('#smc').live('click', function (event) {
					var formStatus = $('#searchForm').validationEngine('validate');
						if(formStatus) {
						smcgrid();
					}
				});
				$('#mic').live('click', function (event) {
						var formStatus = $('#searchForm').validationEngine('validate');
						if(formStatus) {
						mlcgrid();
					}
				});
				$('#mlcTrek').live('click', function (event) {
							var formStatus = $('#searchForm').validationEngine('validate');
							if(formStatus) {
						mlcTrekgrid();
					}
				});
			$('#slcsearch2').live('click', function (event) {
					var formStatus = $('#searchForm').validationEngine('validate');
							if(formStatus) {
						slcgrid2();
							}
				});
			
		});
			function sickLeaveCertificatePrint(val,val2) {
				
				var queryString 	= 	"";	 
				var slcId				= 	val;
                var slcItemId				= 	val2;	 
				queryString 		= 	queryString +"slcId="+slcId+"&slcItemId="+slcItemId;
					//	alert("43546====="+queryString);
				MM_openBrWindow('sickLeaveCertificatePrint.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
				
			}
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			var oTable ;
			function slcgrid(){
				
			var fromDate=	document.getElementById("slcFromDate").value;
			
			var toDate	=	document.getElementById("slcToDate").value;
		//	alert(fromDate+"============"+toDate);
			
				 oTable = $("#slcId").dataTable();
				oTable.fnDestroy();
				
				oTable=	$("#slcId").dataTable( {
								
								"bServerSide": true,
								"sAjaxSource": "fitnessCertificateAuthorizationAction.do?dispatch=SearchFitnessCertificate&fromDateSickLeave="+fromDate+"&toDateSickLeave="+toDate+"",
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
												{ "sName": "billAmt" }
												
												
												
											
												
												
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
								"sAjaxSource": "sickLeaveCertificateAction.do?dispatch=searchSickLeaveCertificateApproval&fromDateSickLeave="+fromDate+"&toDateSickLeave="+toDate+"",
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
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){																
																if(oData[13]!="Pending" && oData[13]!="Cancelled"){
																sickLeaveCertificatePrint(oData[1],oData[15]);
																}else if(oData[13]=="Cancelled"){
																	jQuery.blockUI({ 
																			theme:     true, 
																			title:    'Note', 
																			message:  'Recored Cancelled', 
																			timeout:   1350 
						});
																}else{
																	jQuery.blockUI({ 
																			theme:     true, 
																			title:    'MEDICAL CERTIFICATE APPROVE', 
																			message:  'Please Approve Record First', 
																			timeout:   1350 
						});
																}
																return false;	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},
												{ "sName": "billAmt","bVisible": false }
												
												
											
												
												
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
				
				document.getElementById('ftDateDiv6').style.display="none";
				document.getElementById('smcDiv').style.display="none";
				document.getElementById('mlcDiv').style.display="none";
				document.getElementById('mlcTrekDiv').style.display="none";
				
			}
			else if(ctype=="2"){
			//	alert("good");
				slcgrid();
				document.getElementById('fitDiv').style.display="block";
				
				document.getElementById('ftDateDiv2').style.display="none";
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('smcDiv').style.display="none";
				document.getElementById('ftDateDiv1').style.display="none";
				document.getElementById('mlcDiv').style.display="none";
				document.getElementById('mlcTrekDiv').style.display="none";
				document.getElementById('ftDateDiv6').style.display="none";
				
				document.getElementById('deathDiv').style.display="none";
			}
			else if(ctype=="3"){
				document.getElementById('smcDiv').style.display="block";
				document.getElementById('ftDateDiv3').style.display="none";
				document.getElementById('mlcDiv').style.display="none";
				document.getElementById('mlcTrekDiv').style.display="none";
				document.getElementById('ftDateDiv6').style.display="none";
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('fitDiv').style.display="block";
				document.getElementById('deathDiv').style.display="none";
				
			}
			else if(ctype=="4") {
				document.getElementById('mlcDiv').style.display="block";
				document.getElementById('mlcTrekDiv').style.display="none";
				document.getElementById('ftDateDiv4').style.display="none";
				document.getElementById('ftDateDiv5').style.display="none";
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('fitDiv').style.display="block";
				document.getElementById('ftDateDiv6').style.display="none";
				document.getElementById('deathDiv').style.display="none";
				document.getElementById('smcDiv').style.display="none";
				
			}
			else if(ctype=="5") {
				document.getElementById('mlcTrekDiv').style.display="block";
				document.getElementById('mlcDiv').style.display="none";
				document.getElementById('ftDateDiv4').style.display="none";
				document.getElementById('ftDateDiv5').style.display="none";
				document.getElementById('ftDateDiv6').style.display="none";
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('fitDiv').style.display="block";
				document.getElementById('deathDiv').style.display="none";
				document.getElementById('smcDiv').style.display="none";
				
			}
			else if(ctype=="6") {
				document.getElementById('mlcTrekDiv').style.display="block";
				document.getElementById('mlcDiv').style.display="none";
				document.getElementById('ftDateDiv4').style.display="none";
				document.getElementById('ftDateDiv6').style.display="none";
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('fitDiv').style.display="block";
				document.getElementById('deathDiv').style.display="none";
				document.getElementById('smcDiv').style.display="none";
				
			}
			else{
				document.getElementById('mlcDiv').style.display="none";
				document.getElementById('sickDiv').style.display="none";
				document.getElementById('deathDiv').style.display="none";
				document.getElementById('smcDiv').style.display="none";
				document.getElementById('mlcTrekDiv').style.display="none";
			}
		}
			/* $(function(){
			  var myTable=$('#slcId').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Employee Search', 
							message:  'Special symbols are not allowed', 
							timeout:   2000 
						});
						$(this).val("");
						return false;
					}else {
						myTable.fnFilter($(this).val());
					}
				});
			}); */
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>CERTIFICATE APPROVALS</h3>
				</div>
					<form id="searchForm" name="searchForm" action="fitnessCertificateAuthorizationAction.do" method="post">					
						<table>
							<tr>
								<td width="30%">Certificate Type </td>
								<td width="70%">
									<select id="certificateType" onchange="myFunction()">
										<option value="0">SELECT</option>
										<option value="2">FITNESS CERTIFICATE</option>
										<option value="1">SICK LEAVE CERTIFICATE</option>
										<option value="3" style="display:none;">Student Medical Certificate</option>
										<option value="4" style="display:none;">MLC Intimation Certificate</option>
										<option value="5" style="display:none;">Medical Certificate For Trekking</option>
										<option value="6" style="display:none;">Death Certificate</option>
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
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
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
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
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
											<th>Sick Id</th>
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
											<th>print</th>	
											<th style="display:none">print</th>	
										</tr>
									</thead>
									<tbody> </tbody>
								</table>
								
							</div>
						</div>
					
						<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="employeeID" id="employeeID"/>
					<input type="hidden" name="employeeID2" id="employeeID2"/>
					<input type="hidden" name="employeeID3" id="employeeID3"/>
					<input type="hidden" name="employeeID4" id="employeeID4"/>
					<input type="hidden" name="slcItemId" id="slcItemId"/>
					</form>
			</div>
		</div>		
	</body>