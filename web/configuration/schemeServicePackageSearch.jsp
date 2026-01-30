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
			$('#payerRate tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				var aData = oTable.fnGetData(this); // get datarow
				var aData = oTable.fnGetData(this); // get datarow
				var currDate=	new Date();
				var dd = currDate.getDate();
				var mm = currDate.getMonth()+1; //January is 0!
				var yyyy = currDate.getFullYear();
				if(dd<10){dd='0'+dd} if(mm<10){mm='0'+mm} 
				currDate = yyyy+'/'+mm+'/'+dd;
				var toDte	=	aData[6];
				var str = toDte.split("/");
				toDte=str[2]+"/"+str[1]+"/"+str[0];
				/*assign a value to display*/
				if ((toDte>currDate && null != aData) || toDte==""){  // null if we clicked on title row
					document.getElementById("schemeServicePackId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}else{
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Scheme Service Package', 
			            message:  'Record Cannot be Updated', 
			            timeout:   2000 
			        });
					
				}
			});
			
			
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#payerRate").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "schemeServicePackageSearchAction.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false,false);
			});
		</script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3> Scheme Service Package Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="schemeServicePackageSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="payerRate" class="display">
								<thead>
									<tr>
										<th width="25%">Id</th>
										<th width="25%">Scheme</th>
										<th width="25%">Payer Category</th>
										<th width="25%">Payer</th>
										<th width="25%">Service</th>
										<th width="25%">ValidFrom</th>
										<th width="25%">ValidTo</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="schemeServicePackId" id="schemeServicePackId"/> 
				</form>
			</div>
		</div>
    </body>