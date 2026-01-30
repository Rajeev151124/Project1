<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
    <head>
        <title>..:: Neura - Nurse Assessment Form ::..</title>
        <script type="text/javascript">
			$(function(){
				$(function() {
				  $('#fromDate').datepicker({ 
					 	maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						
				   });
				});
			});//]]> 
			$(function(){
				$(function() {
				   $('#toDate').datepicker({ 
					  maxDate: new Date,
						dateFormat: 'dd/mm/yy',
				   });
				});
			});//]]> 
			/*--row click event to capture row value which is invisible--*/
			$('#patient tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#patient tbody tr").live('dblclick',function (event) {
				$('#fromDate').removeClass("validate[required,custom[custdate],past[now]] text-input datepicker");
				$('#toDate').removeClass("validate[required,custom[custdate],future[#fromDate]] text-input datepicker");
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("NurseAssessmentID").value	=	aData[0];
				}
				document.searchForm.dispatch.value	=	'display';
				$('#searchForm').trigger('submit');
			});
			$(function() {
				// grab the button and assign event
			  $("#search").click(function() {
			    var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					var fromDate=document.getElementById('fromDate').value;
					var toDate=document.getElementById('toDate').value;
					var oTable1 = $("#patient").dataTable();
					oTable1.fnDestroy();
					oTable	=	$("#patient").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "searchNurseAssessment.do?dispatch=searchAssessment&fromDate="+fromDate+"&toDate="+toDate+"",
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true/*,
									"aoColumns": [	{  "sName": "Id",
														"bSearchable": true,
														"bSortable": true,
														"bVisible": true },
													{ "sName": "first_name" },
													{ "sName": "alias",
														"bSearchable": false,
														"bSortable": false,
														"bVisible": false },
													{ "sName": "Gender" },
													{ "sName": "blood_group","bSortable": false },
													{ "sName": "DOB" },
													{ "sName": "age" ,"bSortable": false },
													{ "sName": "mobile" },
													{ "sName": "City" },
													{  "sName": "country",
														"bSearchable": false,
														"bSortable": false,
														"bVisible": false },
													{ "sName": "State","bSortable": false  },
													{  "sName": "pin_Code",
														"bSearchable": false,
														"bSortable": false,
														"bVisible": false }
												  ]*/
								});
								oTable.fnSetColumnVis( 0, false,false);
				}

			  });
			}); 
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchNurseAssessment.do?dispatch=searchAssessment",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "first_name" },
												{ "sName": "alias",
													"bSearchable": false,
													"bSortable": false,
													"bVisible": false },
												{ "sName": "Gender" },
												{ "sName": "blood_group","bSortable": false },
												{ "sName": "DOB" },
												{ "sName": "age" ,"bSortable": false },
												{ "sName": "mobile" }
												
											  ]
							});
							$("#searchForm").validationEngine();
			});
			
        </script>
    </head>
	<body id="dt_example">
	<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Nursing Assesment Search</h3>    
            </div>
		<form id="searchForm" name="searchForm" action="searchNurseAssessment.do" method="post">			
			<div id="container">
				<div>
					<table>
						<tr>
							<td>From Date</td>
							<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
							<td>To Date</td>
							<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate]] text-input datepicker"/></td>
							<td><input type="button" id="search" name="search" value="Search"/></td>
						</tr>
					</table>
				</div>
				<div id="demo_jui">
					<table id="patient" class="display">
						<thead>
							<tr>
								<th width="25%">NurseAssessmentID</th>
								<th width="25%">PatientId</th>
								<th width="25%">PatientName</th>
								<th width="25%">EpisodeID</th>
								<th width="25%">Department</th>
								<th width="25%">Ward</th>
								<th width="25%">CreatedDate</th>
								<th width="25%">CreatedTime</th>
							</tr>
						</thead>
						<tbody> </tbody>
					</table>
				</div>
			</div>	
			<div align="right">
				<input type="hidden" name="dispatch" id="dispatch"/>
				<input type="hidden" name="NurseAssessmentID" id="NurseAssessmentID"/> 
			</div>
		</form>
		</div>
		</div>
    </body>