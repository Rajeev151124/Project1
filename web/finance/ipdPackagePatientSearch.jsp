    <head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#episode tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#episode tbody tr").live('click',function (event) {	
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("ipdPackageHdrPatientId").value	=	aData[0];
				}
				//alert("--"+aData[0]+"--"+aData[9])
				var status=aData[9];
				if(status!="Cancel"){
					document.searchForm.dispatch.value	=	'displayIPDPackagePatientAssign';
					$('#searchForm').trigger('submit');
				}
			});
			
		
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#episode").dataTable( {
				"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
									if(aData[10]=='Cancel'){
										$('td', nRow).css("background-color", "#E77471");
									}else{
										$('td', nRow).css("color", "#000");
									}
								},
								"bServerSide": true,
								"sAjaxSource": "ipdPackageAssignSearchAction.do?dispatch=searchIPDPackagePatientAssign",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});	
							oTable.fnSetColumnVis( 0, false,false );
			});
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			});
			$(function(){
				  var myTable=$('#episode').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'IPD Package Assignment Search ', 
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
					<h3>IPD Package Assignment Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="ipdPackageAssignSearchAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="episode" class="display">
								<thead>
									<tr>
										<th>ID</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Encounter Id</th>
										<th>Package</th>
										<th>Package Amount</th>
										<th>Payer</th>
										<th>No.Of Days Stay</th>
										<th>Valid From</th>
										<th>Valid To</th>
										<th>Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="ipdPackageHdrPatientId" id="ipdPackageHdrPatientId"/>
				</form>
			</div>
		</div>
    </body>