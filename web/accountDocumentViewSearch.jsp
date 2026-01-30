<%@ page import="java.util.Date"%>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
        <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
        <link type="text/css" rel="stylesheet" href="grid/media/themes/base/jquery-ui.css" media="all"/>
        <link type="text/css" rel="stylesheet" href="grid/media/themes/smoothness/jquery-ui-1.7.2.custom.css" media="all"/>
		<script type="text/javascript" src="grid/scripts/jquery.js"></script>
        <script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">  
		<script type="text/javascript" src="js/jquery.session.js"></script>
        <script type="text/javascript">
			$(function(){
				$(function() {
				  $('#docFromDate').datepicker({ 
					 	maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						
				   });
				});
			});
			$(function(){
				$(function() {
				   $('#docToDate').datepicker({ 
					  maxDate: new Date,
						dateFormat: 'dd/mm/yy',
				   });
				});
			});
			$(function(){
				$(function() {
				  $('#postFromDate').datepicker({ 
					 	maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						
				   });
				});
			});
			$(function(){
				$(function() {
				   $('#postToDate').datepicker({ 
					  maxDate: new Date,
						dateFormat: 'dd/mm/yy',
				   });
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
			
			$("#patient tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					window.opener.GetValueFromChild(aData[0],aData[2],aData[1]);
					window.close();
				}
			});
			$(function() {
				// grab the button and assign event
			  $("#search").click(function() {
				var docFromDate=document.getElementById('docFromDate').value;
				var docToDate=document.getElementById('docToDate').value;
				var postFromDate=document.getElementById('postFromDate').value;
				var postToDate=document.getElementById('postToDate').value;
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchaccountDocumentView.do?dispatch=search&docFromDate="+docFromDate+"&docToDate="+docToDate+"&postFromDate="+postFromDate+"&postToDate="+postToDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
			  });
			}); 
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchaccountDocumentView.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
				//$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});				
			});
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
        </script>
    </head>
	<body id="dt_example">
	<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Search Patient</h3>    
            </div>
		<form id="searchForm" name="searchForm" action="searchPatient.do" method="post">			
			<div id="container">
				<div>
					<table>
						<tr>
							<td>Document From Date</td>
							<td><input type="text" id="docFromDate" name="docFromDate" class="input_field_medium validate[optional,past[now],past[#docToDate]]"/></td>
							<td>Document To Date</td>
							<td><input type="text" id="docToDate" name="docToDate" class="input_field_medium validate[option,future[#docFromDate],past[now]]"/></td>
						</tr>
						<tr>
							<td>Posting From Date</td>
							<td><input type="text" id="postFromDate" name="postFromDate" class="input_field_medium validate[optional,past[now],past[#postToDate]]"/></td>
							<td>Posting To Date</td>
							<td><input type="text" id="postToDate" name="postToDate" class="input_field_medium validate[option,future[#postFromDate],past[now]]"/></td>
							<td><input type="button" id="search" name="search" value="Search"/></td>
						</tr>
					</table>
				</div>
				<div id="demo_jui">
					<table id="patient" class="display">
						<thead>
							<tr>
								<th width="25%">Document No</th>
								<th width="25%">Service Entity</th>
								<th width="25%">Fiscal Year</th>
								<th width="25%">Document Date</th>
								<th width="25%">Posting Date</th>
							</tr>
						</thead>
						<tbody> </tbody>
					</table>
				</div>
			</div>	
			<div align="right">
				<input type="hidden" name="dispatch" id="dispatch"/>
			</div>
		</form>
		</div>
		</div>
    </body>