<%@ page import="java.util.Date"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<% Utility util = Utility.getInstance();%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
	
	<%@ page import="java.text.SimpleDateFormat" %>
	<%SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	Date d = new Date();
	String currDate=sdf.format(d);%>
<html>
<head>
<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>

	<head>
		<script type="text/javascript">
		
		
			function sickLeaveCertificatePrint(val) {
				var queryString 	= 	"";	 
				var slcId				= 	val;	 
				queryString 		= 	queryString +"slcId="+slcId;   
				MM_openBrWindow('cISFRefLetterReprint.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
			}
			
		
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
	
		$(function() {
			$('#slcFromDate').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
			});
			$('#slcToDate').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
			});
				$('#slcsearch').live('click', function (event) {
					slcgrid();
				});
				
		});
		
			$(document).ready(function () {
					$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$('#slcFromDate').val('<%=currDate%>');
				$('#slcToDate').val('<%=currDate%>');
				slcgrid();
				});
			/* Ajax Data grid*/
			//studentMedicalCertificate GRID
			
			//sickleavecertificate grid
			function slcgrid(){
				
			var fromDate=	document.getElementById("slcFromDate").value;
			var toDate	=	document.getElementById("slcToDate").value;
			
			
				var oTable1 = $("#slcId").dataTable();
				oTable1.fnDestroy();
				oTable1	=	$("#slcId").dataTable( {
								
								"bServerSide": true,
								"sAjaxSource": "cisfReferralLetterAction.do?dispatch=searchcisfReferralLetterForEmp&fromDateSickLeave="+fromDate+"&toDateSickLeave="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												{ "sName": "billAmt" },
												
												
												
											
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																
																sickLeaveCertificatePrint(oData[1]);
																return false;	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},
												{ "sName": "billAmt" }
												
											  ]
								
							});
							oTable1.fnSetColumnVis( 0, false, false );
							document.getElementById('slcId').style.display="table";
							
			
			}
			
				
		function myFunction(){
			var ctype=document.getElementById('certificateType').value;
			if(ctype=="1"){
				document.getElementById('sickDiv').style.display="block";
				document.getElementById('ftDateDiv1').style.display="table";
				document.getElementById('deathDiv').style.display="none";
				document.getElementById('smcDiv').style.display="none";
				document.getElementById('mlcDiv').style.display="none";
				
			}
			
		}
			
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Referral Letter</h3>
				</div>
					<form id="searchForm" name="searchForm" action="" method="post">
						<table style="display:none">
							<tr>
								<td width="30%">Certificate Type </td>
								<td width="70%">
									<select id="certificateType" onchange="myFunction()">
										<option value="0">select</option>
										<option value="1">Sick Leave Certificate</option>
										<option value="2">Death Certificate</option>
										<option value="3">Student Medical Certificate</option>
										<option value="4">MLC Intimation Certificate</option>
									</select>
								</td>
							</tr>
						</table>
						
						<div id="sickDiv" name="sickDiv" style="display">
							<div>
								<table id="ftDateDiv1" style="display">
									<tr>
										<td>From Date</td>
										<td><input type="text" id="slcFromDate" name="slcFromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
										<td>To Date</td>
										<td><input type="text" id="slcToDate" name="slcToDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
										<td><input type="button" id="slcsearch" name="slcsearch" value="Search"/></td>
										<td style="display:none" align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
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
								<table id="slcId" class="display" width="100%" style="display:none">
									<thead>
										<tr>
											<th>id</th>
											<th>SNo</th>
											<th>Patient Id</th>
											<th>Dependent Id</th>
											<th>Patient Name</th>
											<th>Generated By</th>
											<th>Generated Date</th>
											<th>Generated Time</th>
											<th>Print</th>
											<th>Location</th>
										</tr>
									</thead>
									<tbody> </tbody>
								</table>
								
							</div>
						</div>
						
						<div id="deathDiv" name="deathDiv" style="display">
							<div>
								<table id="ftDateDiv2" name="ftDateDiv2" style="display:none">
									<tr>
										<td>From Date</td>
										<td><input type="text" id="dFromDate" name="dFromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
										<td>To Date</td>
										<td><input type="text" id="dToDate" name="dToDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
										<td><input type="button" id="dc" name="dc" value="Search"/></td>
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
									</tr>
								</table>
							</div>
							<div>
								<table id="dcHead"  width="100%" style="display:none">
									<tbody>
										<tr align="left">
											<td>
												<fieldset class="step">
													<legend>Death Certificate</legend>
												</fieldset>
											</td>
										</tr>
									</tbody>
								</table>
								<table id="employeeId"  class="display" style="display:none" width="100%">
									<thead>
										<tr>
											<th>id</th>
											<th>SNo</th>
											<th>Patient Id</th>
											<th>IP NO</th>
											<th>Date</th>
											<th>Patient Name</th>
											<th>location</th>
											<th>from</th>
											<th>Ward</th>
											<th>Suffering from</th>
											<th>Expired at</th>
											<th>Expired date</th>
											<th>Generated By</th>
											<th>Generated Date</th>
											<th>Generated Time</th>
											<th>Print</th>
										</tr>
									</thead>
									<tbody> </tbody>
								</table>
								
							</div>
						</div>
							
						<div id="smcDiv" name="smcDiv" style="display">
							<div>
								<table id="ftDateDiv3" name="ftDateDiv3" style="display:none">
									<tr>
										<td>From Date</td>
										<td><input type="text" id="smcFromDate" name="smcFromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
										<td>To Date</td>
										<td><input type="text" id="smcToDate" name="smcToDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
										<td><input type="button" id="smc" name="smc" value="Search"/></td>
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
									</tr>
								</table>
							</div>
							<div>
								<table id="smcHead" width="100%" style="display:none">
									<tbody>
										<tr align="left">
											<td>
												<fieldset class="step">
													<legend>Student Medical Cerficate</legend>
												</fieldset>
											</td>
										</tr>
									</tbody>
								</table>
								<table id="mcId" class="display" style="display:none" width="100%">
									<thead>
										<tr>
											<th>id</th>
											<th>SNo</th>
											<th>Student Name</th>
											<th>Relation Type
											<th>Father Name</th>
											<th>Date Of Birth</th>
											<th>Identification Mark</th>
											<th>Remark</th>
											<th>Remark1</th>
											<th>Hearing ability</th>
											<th>Any other disease or disability</th>
											<th>Blood Group</th>
											<th>Generated By</th>
											<th>Generated Date</th>
											<th>Generated Time</th>
											<th>Print</th>
										</tr>
									</thead>
									<tbody> </tbody>
								</table>
								
							</div>
						</div>
						
						<div id="mlcDiv" name="mlcDiv" style="display">
							<div>
								<table id="ftDateDiv4" name="ftDateDiv4" style="display:none">
									<tr>
										<td>From Date</td>
										<td><input type="text" id="mlcFromDate" name="mlcFromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
										<td>To Date</td>
										<td><input type="text" id="mlcToDate" name="mlcToDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
										<td><input type="button" id="mic" name="mic" value="Search" /></td>
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
									</tr>
								</table>
							</div>
							<div>
								<table id="mlcHead" width="100%" style="display:none">
									<tbody>
										<tr align="left">
											<td>
												<fieldset class="step">
													<legend>MLC Intimation Certificate</legend>
												</fieldset>
											</td>
										</tr>
									</tbody>
								</table>
								<table id="mlcId" class="display" width="100%" style="display:none">
									<thead>
										<tr>
											<th>id</th>
											<th>SNo</th>
											<th>Patient Id</th>
											<th>Death Date</th>
											<th>Death Time</th>
											<th>Patient Name</th>
											<th>Age</th>
											<th>Reason</th>
											<th>Refer To</th>
											<th>Disease</th>
											<th>Expired Place</th>
											<th>Expired on</th>
											<th>Generated By</th>
											<th>Generated Date</th>
											<th>Generated Time</th>
											<th>Print</th>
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