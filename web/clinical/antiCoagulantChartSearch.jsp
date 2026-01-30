<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
    <head>
        <title>..:: Neura - Anti Coagulant Chart Search ::..</title>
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
			$('#antiCoagulantChart tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#antiCoagulantChart tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("antiCoagulantChartId").value	=	aData[0];
				}
				document.searchForm.dispatch.value	=	'display';
				$('#searchForm').trigger('submit');
			});
			$(function() {
				// grab the button and assign event
			  $("#search").click(function() {
				var fromDate1=document.getElementById('fromDate').value;
				var toDate1=document.getElementById('toDate').value;
				var oTable1 = $("#antiCoagulantChart").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#antiCoagulantChart").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchantiCoagulantChart1.do?dispatch=search&fromDate1="+fromDate+"&toDate1="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patientid" ,
												  "bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patientname",
													"bSearchable": false,
													"bSortable": false,
													"bVisible": true },
												{ "sName": "episodeid" },
												{ "sName": "department",
												  "bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "wardname" },
												{ "sName": "bedname" },
												{ "sName": "consultingname" },
												{ "sName": "pt" },
												{ "sName": "inr" },
												{ "sName": "drug",
												  "bSearchable": false,
													"bSortable": false,
													"bVisible": true },
												{ "sName": "doseordered",
												  "bSearchable": false,
													"bSortable": false,
													"bVisible": true },
												{ "sName": "doctorordered"},
												{ "sName": "createddate",
												   "bSearchable": true,
												   "bSortable": true,
												   "bVisible": true  },
												{  "sName": "createdtime"}
											  ]
							});
							oTable.fnSetColumnVis( 0, false );

			  });
			}); 
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#antiCoagulantChart").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchantiCoagulantChart1.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patientid" ,
												  "bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patientname",
													"bSearchable": false,
													"bSortable": false,
													"bVisible": true },
												{ "sName": "episodeid" },
												{ "sName": "department",
												  "bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "wardname" },
												{ "sName": "bedname" },
												{ "sName": "consultingname" },
												{ "sName": "pt" },
												{ "sName": "inr" },
												{ "sName": "drug",
												  "bSearchable": false,
													"bSortable": false,
													"bVisible": true },
												{ "sName": "doseordered",
												  "bSearchable": false,
													"bSortable": false,
													"bVisible": true },
												{ "sName": "doctorordered"},
												{ "sName": "createddate",
												   "bSearchable": true,
												   "bSortable": true,
												   "bVisible": true  },
												{  "sName": "createdtime"}
											  ]
							});
			});
			
        </script>
    </head>
	<body id="dt_example">
	<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Search Anti Coagulant Chart</h3>    
            </div>
		<form id="searchForm" name="searchForm" action="searchantiCoagulantChart1.do" method="post">			
			<div id="container">
				<div>
					<table>
						<tr>
							<td>From Date</td>
							<td><input type="text" id="fromDate" name="fromDate"/></td>
							<td>To Date</td>
							<td><input type="text" id="toDate" name="toDate"/></td>
							<td><input type="button" id="search" name="search" value="Search"/></td>
						</tr>
					</table>
				</div>
				<div id="demo_jui">
					<table id="antiCoagulantChart" class="display">
						<thead>
							<tr>
								<th width="25%">AntiCoagulantId</th>
								<th width="25%">Patient Id</th>
								<th width="25%">Patient Name</th>
								<th width="25%">Episode Id</th>
								<th width="25%">Department</th>
								<th width="25%">Ward Name</th>
								<th width="25%">Bed Name</th>
								<th width="25%">Consulting Name</th>
								<th width="25%">PT</th>
								<th width="25%">INR</th>
								<th width="25%">Durg</th>
								<th width="25%">Dose Order</th>
								<th width="25%">Doctor Ordered </th>
								<th width="25%">Created Date</th>
								<th width="25%">Created Time</th>
							</tr>
						</thead>
						<tbody> </tbody>
					</table>
				</div>
			</div>	
			<div align="right">
				<input type="hidden" name="dispatch" id="dispatch"/>
				<input type="hidden" name="antiCoagulantChartId" id="antiCoagulantChartId"/> 
			</div>
		</form>
		</div>
		</div>
    </body>