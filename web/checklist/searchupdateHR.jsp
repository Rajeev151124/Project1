	<%@ page import="java.util.Date"%>
	<%@ page import="java.text.SimpleDateFormat" %>
	<%SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	Date d = new Date();
	String currDate=sdf.format(d);%>
	<head>
	<style>
.dataTables_length {
    width: 151;
    float: left;
}
.dataTables_filter {
    width: 50%;
    float: left;
    text-align: left;
}.dataTables_info {
    width: 13%;
    float: left;
}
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
				
			});
		var val="Health Register Details";
			function exportToExcelFun() {
				
						$j('#HealthRegisterID').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: val.toUpperCase()
									+ ".xls",
							fileext: ".xls",
							exclude_img: true,
							exclude_links: true,
							exclude_inputs: true
							
						});
				
			}
			
			
			$("#HealthRegisterID tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); 
				
				if (null != aData) {  
					document.getElementById("HealthRegisterId").value	=	aData[1];
					document.searchForm.dispatch.value	=	'displayForHR';
					$('#searchForm').trigger('submit');
				}				
			});
			$("#HealthRegisterID tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); 
				
				if (null != aData) { 
					document.getElementById("HealthRegisterId").value	=	aData[1];
					document.searchForm.dispatch.value	=	'displayForHR';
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
				var oTable1 = $("#HealthRegisterID").dataTable();
			   oTable1.fnDestroy();
				oTable	=	$("#HealthRegisterID").dataTable( {
								"aLengthMenu": [ [10, 50, 100, 1000], [10, 50, 100, "ALL"]],
								"bServerSide": true,
								"sAjaxSource": "searchupdateHRAction.do?dispatch=searchHR&fromDate="+fromDate+"&toDate="+toDate,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
								
							});
							oTable.fnSetColumnVis( 0, false, false );
			}
			$('#search').live('click', function (event) {
			var formStatus = $('#searchForm').validationEngine('validate');
			if(formStatus) {
				document.getElementById('HealthRegisterID').style.display='table'
				
				gridRefresh();
			}
		});
			$(function(){
				  var myTable=$('#HealthRegisterID').dataTable();		
				  
				  $('.dataTables_filter input').unbind('keyup change').bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'HealthRegisterId', 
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
					<h3> Search Health Register Details  </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchupdateHRAction.do" method="post">			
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
							<table id="HealthRegisterID" class="display">
								<thead>
									<tr><th width="10%">sno</th>
										<th width="10%">Health Register Id</th>
										<th width="10%">Worker Name</th>
										<th width="10%">Contractor Name</th>
										<th width="10%">Department</th>
										<th width="10%">Age</th>
										<th width="10%">Gender</th>
										<th width="10%">Date Of Employment On Present Work</th>
										<th width="10%">Date Of Leaving or Transfer To Other Work</th>
										<th width="10%">Reason For Discharge Or Transfer</th>
										<th width="10%">Nature Of Job</th>
										<th width="10%">Raw Materials Products Or By Products</th>
										<th width="10%">Date</th>
										<th width="10%">Result</th>
										<th width="10%">Signs & Symptoms observed during Examination</th>
										<th width="10%">Nature Of Test And Results There Of</th>
										<th width="10%">If Declared Unfit For Work & Period of Suspension</th>
										<th width="10%">Whether Certified of Unfitness To The Worker</th>
										<th width="10%">Re-certified Fit To Resume Duty On</th>
										<th width="10%">Location</th>
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="HealthRegisterId" id="HealthRegisterId"/>
					
				</form>
			</div>
		</div>
    </body>