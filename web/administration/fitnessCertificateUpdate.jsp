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
                   slcgrid();
					
			});
			
			/*--row click event to capture row value which is invisible--*/
			$('#slcId tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				
				$(oTable.fnSettings().aoData).each(function () {
					
					$(this.nTr).removeClass('row_selected');
					
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#slcId tbody tr").live('dblclick',function (event) {
					
				var aData = oTable.fnGetData(this); 
				
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("employeeID").value	=	aData[1];
					document.getElementById("employeeID2").value	=	aData[12];

				}
				//document.searchForm.dispatch.value	=	'displayFitnessCertificate1';
if(document.getElementById("employeeID2").value=="Pending"){
					document.searchForm.dispatch.value	=	'displayFitnessCertificate1';
				    $('#searchForm').trigger('submit');
					}else if(document.getElementById("employeeID2").value=="Cancelled"){
						jQuery.blockUI({ 
								theme:     true, 
								title:    'Note', 
								message:  'Record Cancelled', 
								timeout:   2000 
							});
					}else{
						jQuery.blockUI({ 
								theme:     true, 
								title:    'Fitness Approve', 
								message:  'Record Already Approved', 
								timeout:   2000 
							});
					}
			});
				//$('#searchForm').trigger('submit');
		
			$(function() {
					
					$('#slcFromDate').datepicker({ 
						maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						changeMonth: true,
						changeYear: true
					});
					$('#slcToDate').datepicker({ 
						maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						changeMonth: true,
						changeYear: true
					});
					
		});
			$('#slcsearch').live('click', function (event) {
					var formStatus = $('#searchForm').validationEngine('validate');
						if(formStatus) {
						slcgrid();
					}
				});
			var oTable ;
			function slcgrid(){
				
			var fromDate=	document.getElementById("slcFromDate").value;
			
			var toDate	=	document.getElementById("slcToDate").value;
			//alert(fromDate+"============"+toDate);
			
				 oTable = $("#slcId").dataTable();
				oTable.fnDestroy();
				oTable	=	$("#slcId").dataTable( {
								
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
			$(function(){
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
			});
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>FITNESS CERTIFICATE UPDATION</h3>
				</div>
					<form id="searchForm" name="searchForm" action="searchUpdatefitnessCertificateAction.do" method="post">					
						<div id="sickDiv" name="sickDiv" style="display">
							<div>
								<table id="ftDateDiv1" >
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
								<table id="slcHead"  width="100%" >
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
						
					
						<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="employeeID" id="employeeID"/>
					<input type="hidden" name="employeeID2" id="employeeID2"/>

					</form>
			</div>
		</div>		
	</body>