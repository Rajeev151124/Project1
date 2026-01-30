<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
    <head>
        <title>..:: Neura - Diabetic Chart Search ::..</title>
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
			$('#diabeticChart tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#diabeticChart tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("diabeticChartId").value	=	aData[0];
				}
				document.searchForm.dispatch.value	=	'display';
				$('#searchForm').trigger('submit');
			});
			$(function() {
				// grab the button and assign event
			  $("#search").click(function() {
				var fromDate1=document.getElementById('fromDate').value;
				var toDate1=document.getElementById('toDate').value;
				var oTable1 = $("#diabeticChart").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#diabeticChart").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchDiabeticChart.do?dispatch=search&fromDate1="+fromDate+"&toDate1="+toDate+"",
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
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "episodeid",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true  },
												{ "sName": "department",
												  "bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "bloodsugar",
												  "bSearchable": false,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "insulinordered",
												  "bSearchable": false,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "insulindose" ,"bSortable": false },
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
				oTable	=	$("#diabeticChart").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchDiabeticChart.do?dispatch=search",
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
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "episodeid",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true  },
												{ "sName": "department",
												  "bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "bloodsugar",
												  "bSearchable": false,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "insulinordered",
												  "bSearchable": false,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "insulindose" ,"bSortable": false },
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
               <h3>Search Diabetic Chart</h3>    
            </div>
		<form id="searchForm" name="searchForm" action="searchDiabeticChart.do" method="post">			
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
					<table id="diabeticChart" class="display">
						<thead>
							<tr>
								<th width="25%">DiabeticId</th>
								<th width="25%">Patient Id</th>
								<th width="25%">Patient Name</th>
								<th width="25%">Episode Id</th>
								<th width="25%">Department</th>
								<th width="25%">Blood Sugar</th>
								<th width="25%">Insulin Ordered</th>
								<th width="25%">Insulin Dose</th>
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
				<input type="hidden" name="diabeticChartId" id="diabeticChartId"/> 
			</div>
		</form>
		</div>
		</div>
    </body>