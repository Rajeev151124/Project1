<%@ page import="java.util.Date"%>
	<head>
	<style>
  .small-text {
    font-size: 12px;
  }

  .input-small {
    font-size: 12px;
    height: 22px;
    padding: 2px 4px;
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
			
			/*--row click event to capture row value which is invisible--*/
			$('#patient tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#patient tbody tr").live('click',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					if(aData[11]!="1"){
						document.getElementById("patientId").value	=	aData[1];
						document.searchForm.dispatch.value	=	'display';
						$('#searchForm').trigger('submit');
					}else{
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Patient Registration Search', 
							message:  'User '+aData[12]+' is editing this record', 
							timeout:   2000 
						});
					}
				}				
			});
			function grid_refresh() {
    var fromDate = document.getElementById('fromDate').value.trim();
    var toDate = document.getElementById('toDate').value.trim();
    var patId = document.getElementById('PatientID').value.trim();
    var MobileNumber = document.getElementById('MobileNumber').value.trim();

    var queryParts = [];
    if (patId !== "" || MobileNumber !== "") {
        if (patId !== "") {
            queryParts.push("patId=" + encodeURIComponent(patId));
        }
        if (MobileNumber !== "") {
            queryParts.push("MobileNumber=" + encodeURIComponent(MobileNumber));
        }
    } else if (fromDate !== "" && toDate !== "") {
        queryParts.push("fromDate=" + encodeURIComponent(fromDate));
        queryParts.push("toDate=" + encodeURIComponent(toDate));
    } else {
        var today = new Date();
        var dd = String(today.getDate()).padStart(2, '0');
        var mm = String(today.getMonth() + 1).padStart(2, '0'); // January is 0!
        var yyyy = today.getFullYear();
        var currentDate = dd + '/' + mm + '/' + yyyy;

        fromDate = toDate = currentDate;
        queryParts.push("fromDate=" + encodeURIComponent(fromDate));
        queryParts.push("toDate=" + encodeURIComponent(toDate));
    }
    var query = "searchPatient.do?dispatch=search";
    if (queryParts.length > 0) {
        query += "&" + queryParts.join("&");
    }
    var oTable1 = $("#patient").dataTable();
    oTable1.fnDestroy();
    oTable = $("#patient").dataTable({
        "bServerSide": true,
        "sAjaxSource": query,
        "bProcessing": true,
        "sPaginationType": "full_numbers",
        "bJQueryUI": true,
        "aoColumns": [
            { "sName": "date", "bSortable": true },
            { "sName": "Id", "bSortable": true },
            { "sName": "first_name", "bSortable": true },
            { "sName": "Gender", "bSortable": true },
            { "sName": "age", "bSortable": true },
            { "sName": "mobile", "bSortable": true },
            { "sName": "City", "bSortable": true },
            { "sName": "Category", "bSortable": true },
            { "sName": "genBy", "bSortable": true }
        ]
    });
}
			$(function() {
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						grid_refresh();	
					}
				});
				$("#search1").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						grid_refresh();	
					}
				});
			});
			
			$(function() {
				// grab the button and assign event
				$("#new").click(function() {
					document.searchForm.dispatch.value	=	'patientRedirect';
					$('#searchForm').trigger('submit');
				});
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				//$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				//$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				grid_refresh();	
				 var myTable=$('#patient').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Patient Registration Search', 
								message:  'Special symbols not allowed', 
								timeout:   2000 
							});
							$(this).val("");
							return false;
						}else {
							myTable.fnFilter($(this).val());
						}
					});
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});				
				//$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				//$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));				
			});
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			$(function(){
			 
			});
			function clearValues(){
				document.getElementById('PatientID').value="";
				document.getElementById('MobileNumber').value="";
				}
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Patient Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchPatient.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr class="small-text">
								  <td>From Date</td>
								  <td>
									<input type="text" id="fromDate" name="fromDate"   style="width: 90px;"
										   class="input_field_medium input-small validate[custom[custdate],past[now]] text-input datepicker"/>
								  </td>

								  <td>To Date</td>
								  <td>
									<input type="text" id="toDate" name="toDate"   style="width: 90px;"
										   class="input_field_medium input-small validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
								  </td>

								  <td>
									<input type="button" id="search" name="search" value="Search" class="input-small"/>
								  </td>

								  <td style="padding-left: 5px;">
									<input type="button" id="new" name="new" value="New Patient" class="input-small"/>
								  </td>
								<td>&nbsp;</td><td>&nbsp;</td><td>&nbsp;</td><td>&nbsp;</td>
								  <td style="white-space: nowrap;">Patient ID</td>
								  <td>
								  <input type="text" id="PatientID" name="PatientID" size="14" class="input-small" maxlength="14"
										 oninput="this.value = this.value.replace(/[^a-zA-Z0-9]/g, '').toUpperCase();" />
								</td>
								 <td style="white-space: nowrap;"><span style="color: red;">OR</span> Mobile Number</td>
								  <td>
								  <input type="text" id="MobileNumber" name="MobileNumber" size="12" maxlength="10"
										 class="input-small"
										 oninput="this.value = this.value.replace(/[^0-9]/g, '').slice(0, 10);" />
								</td>

								  <td>
									<input type="button" id="search1" name="search1" value="Search" class="input-small"/>
									<input type="button" id="clear" name="clear" value="clear" class="input-small" onclick="clearValues();"  />
									
									<span style="color: red; white-space: nowrap; font-size: 11px;">(With-Out Auto Search)</span>
								  </td>
								</tr>
								</table>
						</div>
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th width="1%">S.No.</th>
										<!-- <th width="10%">Primary Id</th> -->
										<th width="10%">Patient Id</th>
										<th width="20%">Patient Name</th>
										<th width="10%">Gender</th>
										<th width="20%">Age       </th>
										<!-- <th width="10%">Blood Group</th> -->
										<th width="10%">Mobile</th>
										<th width="20%">City</th>
										<th width="20%">Patient Category</th>
										<th width="20%">Generated By</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/> 
				</form>
			</div>
		</div>
    </body>