    <head> 
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#AliasId tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#AliasId tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("billHeadsId").value			=	aData[0];
					document.getElementById("billHeadsService").value		=	aData[1];
					document.getElementById("serviceCodeId").value			=	aData[2];
					document.getElementById("serviceNameId").value			=	aData[3];
					document.getElementById("AliasserviceCode").value		=	aData[4];
					document.getElementById("AliasserviceName").value		=	aData[5];
					document.getElementById("PayerType").value				=	aData[6];
					document.searchForm.dispatch.value						=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#AliasId").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchUpdatePayerwiseServiceAction.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							//oTable.fnSetColumnVis( 0, false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Service Alias Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchUpdatePayerwiseServiceAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="AliasId" class="display">
								<thead>
									<tr>
										<th width="2%">Bill Heads Id </th>
										<th width="15%">Bill Heads Name</th>
										<th width="15%">Service Code</th>
										<th width="15%">Service Name</th>
										<th width="10%">Alias service Code</th>
										<th width="15%">Alias service Name</th>
										<th width="10%">Payer</th>
										
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="billHeadsId" name="billHeadsId"/> 
					<input type="hidden" id="billHeadsService" name="billHeadsService"/> 
					<input type="hidden" id="serviceCodeId" name="serviceCodeId"/> 
					<input type="hidden" id="serviceNameId" name="serviceNameId"/> 
					<input type="hidden" id="AliasserviceCode" name="AliasserviceCode"/> 
					<input type="hidden" id="AliasserviceName" name="AliasserviceName"/> 
					<input type="hidden" id="PayerType" name="PayerType"/> 
					
					
				</form>
			</div>
		</div>
    </body>