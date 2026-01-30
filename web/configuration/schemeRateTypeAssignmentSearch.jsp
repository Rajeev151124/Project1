    <head>
        <script type="text/javascript">
			/*--row click event to capture row value which is invisible--*/
			
			
			$("#schemeRateType tbody tr").live('click',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if(null != aData){
					var currDate=	new Date();
					var dd = currDate.getDate();
					var mm = currDate.getMonth()+1; //January is 0!
					var yyyy = currDate.getFullYear();
					if(dd<10){dd='0'+dd} if(mm<10){mm='0'+mm} 
					currDate = dd+'/'+mm+'/'+yyyy;
					var toDte	=	aData[6];
					if(toDte>currDate || toDte=="" ){
						document.getElementById("schemeDetailsId").value			=	aData[0];
						document.searchForm.dispatch.value	=	'displaySchemeRateTypeAssignment';
						$('#searchForm').trigger('submit');
					}else{
						jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Scheme Rate Type Assignment', 
				            message:  'Record Cannot be Updated', 
				            timeout:   2000 
				        });
					}	
				}
				
				/*if (null != aData) {  // null if we clicked on title row
					document.getElementById("schemeDetailsId").value			=	aData[0];
					document.searchForm.dispatch.value	=	'displaySchemeRateTypeAssignment';
					$('#searchForm').trigger('submit');
				}*/				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#schemeRateType").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchSchemeRateTypeAssignmentAction.do?dispatch=searchSchemeRateTypeAssignment",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
			});
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Scheme Details Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchSchemeRateTypeAssignmentAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="schemeRateType" class="display">
								<thead>
									<tr>
										<th width="25%">SchemeDetailsID</th>
										<th width="25%">SchemeName</th>
										<th width="25%">Applicability</th>
										<th width="25%">Card Name</th>
										<th width="25%">Rate Type</th>
										<th width="25%">Valid From</th>
										<th width="25%">Valid To</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="schemeDetailsId" name="schemeDetailsId"/>
				</form>
			</div>
		</div>
    </body>