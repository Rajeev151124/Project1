	<%@ page import="java.util.Date"%>
	<%@ page import="java.text.SimpleDateFormat" %>
	<%SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	Date d = new Date();
	String currDate=sdf.format(d);%>
	<head>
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
        var val="Oxygen Status Details";
		function exportToExcelFun() {
			
					$j('#linen').table2excel({
						include: ".noExl",
						name: "Excel Document Name",
						filename: val.toUpperCase()
								+ "  From Date  "
								
								+ "  To Date  "
								+ ".xls",
						fileext: ".xls",
						exclude_img: true,
						exclude_links: true,
						exclude_inputs: true
						
					});
			
		}
			const monthNames = ["January-2021", "February-2021", "March-2021", "April-2021", "May-2021", "June-2021",
  "July-2021", "August-2021", "September-2021", "October-2021", "November-2021", "December-2021"
];
const d = new Date();
			/*--row click event to capture row value which is invisible--*/
			
			$("#linen tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("oxygenIdOHC1").value	=	aData[1];
					document.searchForm.dispatch.value	=	'display1';
					$('#searchForm').trigger('submit');
				}				
			});
			$("#linen tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("oxygenId").value	=	aData[1];
					document.searchForm.dispatch.value	=	'display1';
					$('#searchForm').trigger('submit');
				}				
			});
				$(document).ready(function () {
					$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$('#fromDate').val('<%=currDate%>');
				$('#toDate').val('<%=currDate%>');
				gridRefresh();
				});
			/* Ajax Data grid*/
			var oTable;
		function gridRefresh(){
			var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#linen").dataTable();
			   oTable1.fnDestroy();
				oTable	=	$("#linen").dataTable( {
					"aLengthMenu": [ [10, 50, 100, 1000], [10, 50, 100, "ALL"]],
								"bServerSide": true,
								"sAjaxSource": "searchUpdateOxygenStatusOhc1Action.do?dispatch=search1&fromDate="+fromDate+"&toDate="+toDate,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false, false );
			
			
			
		}
		$('#search').live('click', function (event) {
			var formStatus = $('#searchForm').validationEngine('validate');
			if(formStatus) {
				document.getElementById('linen').style.display='table'
				
				gridRefresh();
			}
		});
        </script>
    </head>	
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Oxygen Cylinders Filling Checklist - Hospital

  <!--<script>document.write(monthNames[d.getMonth()])</script>--> </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchUpdateOxygenStatusOhc1Action.do" method="post">			
					<div id="container">
						<div id="demo_jui">
						<table>
						<td>From Date<span class="mandatory">*</span></td>
									<td><input type="text" id="fromDate" readOnly  name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
									<td>To Date<span class="mandatory">*</span></td>
									<td><input type="text" id="toDate" readOnly  name="toDate" class="input_field_medium validate[required,custom[custdate],future1[#fromDate],past[now]] text-input datepicker" /></td>
						<td align="right"><input type="button" id="search" name="search" value="Search" /></td>
						<td ><input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="left" style="text-align: right;float:right;margin-right:1431px;" onclick="exportToExcelFun()"></td>
						</table>
							<table id="linen" class="display" style="display">
								<thead>
									<tr><th>S.No</th>
										<th>OHC1 Id</th>
										<th width="5%">Date</th>
										<th width="10%">Central Oxygen Cylinder #1</th>
										<th width="10%">Central Oxygen Cylinder #2</th>
										<th width="10%">Portable Oxygen Cylinder #1	</th>
										<th width="10%">Portable Oxygen Cylinder #2</th>
										<th width="10%">Ambulance Oxygen Cylinder #1 </th>
										<th width="10%">Nursing Officer Name</th>
										<th width="10%">CMO/MO Name	</th>
										<th width="7%">Generated By</th>
										<th width="10%">Generated Date	</th>
										<th width="10%">Location	</th>
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="oxygenIdOHC1" id="oxygenIdOHC1"/>
					
				</form>
			</div>
		</div>
    </body>