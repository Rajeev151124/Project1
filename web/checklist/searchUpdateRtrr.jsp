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
        var val="Refrigerator Temperature Record Details";
		function exportToExcelFun() {
			
					$j('#wcId').table2excel({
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
			
			/*--row click event to capture row value which is invisible--*/
			
			$("#wcId tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("refrigeratorTempId").value	=	aData[1];
					document.searchForm.dispatch.value	=	'displayForRtrr';
					$('#searchForm').trigger('submit');
				}				
			});
			$("#wcId tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("refrigeratorTempId").value	=	aData[1];
					document.searchForm.dispatch.value	=	'displayForRtrr';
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
				var oTable1 = $("#wcId").dataTable();
			   oTable1.fnDestroy();
				oTable	=	$("#wcId").dataTable( {
					"aLengthMenu": [ [10, 50, 100, 1000], [10, 50, 100, "ALL"]],
								"bServerSide": true,
								"sAjaxSource": "searchUpdateRtrrAction.do?dispatch=searchRtrr&fromDate="+fromDate+"&toDate="+toDate,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false, false );
							
							
				 //Date code start here
var today = new Date();
				
				var  months = ["January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"];
var d = new Date();
var monthName=months[d.getMonth()];
document.getElementById("yearFetch").innerHTML = monthName+"/"+today.getFullYear();
				//Date code start here			
							
							
							
			}
			
			$('#search').live('click', function (event) {
			var formStatus = $('#searchForm').validationEngine('validate');
			if(formStatus) {
				document.getElementById('wcId').style.display='table'
				
				gridRefresh();
			}
		});
			$(function(){
				  var myTable=$('#wcId').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Refrigerator Temperature Record Details', 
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
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Refrigerator Temperature Recording - <span id="yearFetch"></span> </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchUpdateRtrrAction.do" method="post">			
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
							<table id="wcId" class="display">
								<thead>
								<th></th>
									<tr><th></th>
										<th>Sno</th>
										<th>Date</th>
										<th>Temp</th>
										<th>Shift Time</th>
										<th>Remarks</th>
										<th>NSG Officer Name</th>
										<th>Shift Type</th>
										<th>CMO/MO Name	</th>
										<th>Generated By</th>
										<th>Generated Date & Time</th>
										<th>Location</th>
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="refrigeratorTempId" id="refrigeratorTempId"/>
					
				</form>
			</div>
		</div>
    </body>