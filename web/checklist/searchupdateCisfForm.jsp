<%@ page import="java.util.Date"%>
	<%@ page import="java.text.SimpleDateFormat" %>
	<%SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	Date d = new Date();
	String currDate=sdf.format(d);%>
<style>
	.dataTables_length {
    width: 10%;
    float: left;
}
</style>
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
		var val="CISF FORM DETAILS";
			function exportToExcelFun() {
				
						$j('#cvdformID').table2excel({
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
			
			
			$("#cvdformID tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); 
				
				if (null != aData) {  
					document.getElementById("cvdformId").value	=	aData[1];
					document.searchForm.dispatch.value	=	'displayForCisf';
					$('#searchForm').trigger('submit');
				}				
			});
			$("#cvdformID tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("cvdformId").value	=	aData[1];
					document.searchForm.dispatch.value	=	'displayForCisf';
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
				var oTable1 = $("#cvdformID").dataTable();
			   oTable1.fnDestroy();
				oTable	=	$("#cvdformID").dataTable( {
								"aLengthMenu": [ [10, 50, 100, 1000], [10, 50, 100, "ALL"]],
								"bServerSide": true,
								"sAjaxSource": "searchupdateCisfFormAction.do?dispatch=searchCisf&fromDate="+fromDate+"&toDate="+toDate,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
								
							});
							oTable.fnSetColumnVis( 0, false, false );
			}
			$('#search').live('click', function (event) {
			var formStatus = $('#searchForm').validationEngine('validate');
			if(formStatus) {
				document.getElementById('cvdformID').style.display='table'
				
				gridRefresh();
			}
		});
			
			$(function(){
				  var myTable=$('#cvdformID').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'cvdformId', 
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
					<h3>Search Covid Screening For Fitness  </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchupdateCisfFormAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
						<table>
						<td>From Date<span class="mandatory">*</span></td>
									<td><input type="text" id="fromDate" readOnly  name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
									<td>To Date<span class="mandatory">*</span></td>
									<td><input type="text" id="toDate" readOnly  name="toDate" class="input_field_medium validate[required,custom[custdate],future1[#fromDate],past[now]] text-input datepicker" /></td>
						<td align="right"><input type="button" id="search" name="search" value="Search" /></td>
						<td><input type="hidden" id="exportToExcel" name="exportToExcel"  value="Excel" align="left" style="text-align: right;float:right;margin-left:1431px;" onclick="exportToExcelFun()"></td>
						</table>
							<table id="cvdformID" class="display">
								<thead>
									<tr>
										<th width="20%">FORM-Id</th>
										<th width="10%">Sno</th>
										<th width="10%">Name</th>
										<th width="10%">Gender</th>
										<th width="10%">Age</th>
										<th width="20%">Id-No</th>
										<th width="10%">Mobile No</th>
										<th width="20%">Covid Test Done On</th>
										<th width="20%">Covid Test Status</th>
										<!--<th width="20%">Quartine-From</th>
										<th width="20%">Quartine-To</th>
										<th width="20%">Tested Positive On</th>
										<th width="20%">Test Status</th>
										<th width="20%">Retest On</th>
										<th width="20%">Retest Status</th>
										<th width="20%">Quartine Period Extend To</th>
										<th width="20%">Temperature</th>
										<th width="20%">Spo2</th>
										<th width="20%">Pr</th>
										<th width="20%">Asymptomatic</th>
										<th width="20%">Fit to Resume Duty On</th>-->
										<th width="20%">Generated By</th>
										<!--<th width="20%">Generated Date</th>-->
										<th width="20%">Generated Time</th>
										<th width="20%">Location</th>
										
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="cvdformId" id="cvdformId"/>
					
				</form>
			</div>
		</div>
    </body>