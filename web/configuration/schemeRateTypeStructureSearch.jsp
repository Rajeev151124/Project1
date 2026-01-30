    <head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
// 			$('#schemeRateTypeStructure tbody tr').live('click', function (event) { 
// 				/*change the color of the row which is selected*/
// 				$(oTable.fnSettings().aoData).each(function () {
// 					$(this.nTr).removeClass('row_selected');
// 				});
// 				$(event.target.parentNode).addClass('row_selected');
// 			});
			
			
			$("#schemeRateTypeStructure tbody tr").live('click',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if(null != aData){
					var currDate=	new Date();
					var dd = currDate.getDate();
					var mm = currDate.getMonth()+1; //January is 0!
					var yyyy = currDate.getFullYear();
					if(dd<10){dd='0'+dd} if(mm<10){mm='0'+mm} 
					currDate = yyyy+'/'+mm+'/'+dd;
					var toDte	=	aData[5];
					var str = toDte.split("/");
					toDte=str[2]+"/"+str[1]+"/"+str[0];
					if(toDte>currDate || toDte=="" ){
						document.getElementById("schemeStructureId").value			=	aData[0];
						document.searchForm.dispatch.value	=	'displaySchemeRateTypeStructure';
						$('#searchForm').trigger('submit');
					}else{
						jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Scheme Rate Type Structure', 
				            message:  'Record Cannot be Updated', 
				            timeout:   2000 
				        });
					}	
				}
			});
			
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#schemeRateTypeStructure").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchSchemeRateTypeStructureAction.do?dispatch=searchSchemeRateTypeStructure",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
				oTable.fnSetColumnVis( 0, false, false );
			});
			
			function getCustomerMasterData(){
				jQuery.blockUI({ css: { 
					border: 'none', 
					padding: '10px', 
					backgroundColor: '#000', 
					'-webkit-border-radius': '10px', 
					'-moz-border-radius': '10px', 
					opacity: .5, 
					color: '#fff'
				} });
			var jqxhr = $.post("ajaxAction.do?dispatch=getCustomerMasterData", {type: "data",success: function (data){} })
						.done(function(responseText) { 
							if(responseText == "success") {
								
							} 
						})	
				jQuery.unblockUI();	
		}
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Scheme Structure Details Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchSchemeRateTypeStructureAction.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
									<td>Customer/Payer Master Data From SAP</td>
									<td><input type="button" id="rfcData" name="rfcData" value="Click Here" onclick="getCustomerMasterData()"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="schemeRateTypeStructure" class="display">
								<thead>
									<tr>
										<th width="25%">SchemeDetailsID</th>
										<th width="25%">Scheme Rate Type</th>
										<th width="25%">Payer Category</th>
										<th width="25%">Payer</th>
										<th width="25%">Valid From</th>
										<th width="25%">Valid To</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="schemeStructureId" name="schemeStructureId"/>
				</form>
			</div>
		</div>
    </body>