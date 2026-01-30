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
			
			/*--row click event to capture row value which is invisible--*/
			$('#invoiceverification tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#invoiceverification tbody tr").live('dblclick',function (event) {
				$('#fromDate').removeClass("validate[required,custom[custdate],past[now]] text-input datepicker");
				$('#toDate').removeClass("validate[required,custom[custdate],future[#fromDate]] text-input datepicker");
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("admissionCheckListId").value	=	aData[0];
				    //alert(aData[0]+" "+aData.length);
				}				
				window.open('invoiceDisplays.do?dispatch=display&Id='+aData[0],'123','width=1000,height=650')
				
				$('#searchForm').trigger('submit');
			});
			
			$(function() {
				// grab the button and assign event
			  $("#search").click(function() {
			  var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						
						var fromDate1=document.getElementById('fromDate').value;
						var toDate1=document.getElementById('toDate').value;
						var oTable1 = $("#invoiceverification").dataTable();
						oTable1.fnDestroy();
						oTable	=	$("#invoiceverification").dataTable( {
										"bServerSide": true,
										"sAjaxSource": "invoiceSearch.do?dispatch=Search&fromDate1="+fromDate1+"&toDate1="+toDate1+"",
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true

										
									});
									$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
									oTable.fnSetColumnVis( 0, false,false);
					}
				});
			}); 
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#invoiceverification").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "invoiceSearch.do?dispatch=Search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false,false );
							$("#searchForm").validationEngine();
			});
			
		</script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3> Display Invoice Verification </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="InvoiceVerifiSearch.do" method="post">			
<!-- 					<div id="container">
						<div>
							<table>
								<tr>
									<td>Document Date [From - To]</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
									<td> - </td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate]] text-input datepicker"/></td>
									<td><input type="submit" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div> -->
						<div id="demo_jui">
							<table id="invoiceverification" class="display">
								<thead>
									<tr>
									    <th width="25%"></th>
										<th width="25%">Document No.</th>
										<th width="25%">Document Date</th>
										<th width="25%">Service Entity</th>
										<th width="25%">fiscal Year</th>
										<th width="25%">Posting Date</th>
										<th width="25%">Period</th>
										<th width="25%">Currency</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="admissionCheckListId" id="admissionCheckListId"/> 
				</form>
			</div>
		</div>
    </body>