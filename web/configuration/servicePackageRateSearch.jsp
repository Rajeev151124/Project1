     <head>
        <script type="text/javascript">
		
			$("#servicePackageRate tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("servicePackageRateMatId").value		=	aData[0];
					document.getElementById("servicePackagePayer").value			=	aData[1];
					/* document.getElementById("medicalDisciplineValue").value			=	aData[5];
					document.getElementById("mediDisciplineId").value			    =	aData[5]; */
					document.getElementById("medicalDisciplineValue").value			=	aData[4];
					document.getElementById("mediDisciplineId").value			    =	aData[5];
					//alert("fff"+document.getElementById("mediDisciplineId").value);
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#servicePackageRate").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchServicePackageRateAction.do?dispatch=searchAllServices",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
				oTable.fnSetColumnVis( 0, false, false );
				oTable.fnSetColumnVis( 1, false, false  );
				oTable.fnSetColumnVis( 5, false, false  );
			});
			
			$("#servicePackageRateDoctor tbody tr").live('click',function (event) {
				$(oTable2.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable2.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("servicePackageRateMatId").value		=	aData[0];
					document.getElementById("servicePackagePayer").value			=	aData[1];
					document.getElementById("employeeId").value						=	aData[2];
					document.getElementById("medicalDisciplineValue").value			=	aData[4];
					document.getElementById("mediDisciplineId").value			    =	aData[5];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable2;
			$(document).ready(function () {
				oTable2	=	$("#servicePackageRateDoctor").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchServicePackageRateAction.do?dispatch=searchDoctorFeeService",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
				oTable2.fnSetColumnVis( 0, false, false  );
				oTable2.fnSetColumnVis( 1, false, false );
				oTable2.fnSetColumnVis( 2, false, false  );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Service Package Rate Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchServicePackageRateAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="servicePackageRate" class="display">
								<thead>
									<tr>
										<th width="25%">ServiceMatID</th>
										<th width="25%">ServiceCustId</th>
										<th width="25%">ServicePackage</th>
										<th width="25%">Payer</th>
										<th width="25%">MedicalDiscipline</th>
										<th></th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Doctor Fee's</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="servicePackageRateDoctor" class="display">
								<thead>
									<tr>
										<th width="25%">ServiceMatID</th>
										<th width="25%">ServiceCustId</th>
										<th width="25%">EmployeeId</th>
										<th width="25%">ServicePackage</th>
										<th width="25%">Payer</th>
										<th width="25%">Doctor</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="servicePackageRateMatId" name="servicePackageRateMatId"/>
					<input type="hidden" id="servicePackagePayer" name="servicePackagePayer"/>
					<input type="hidden" id="employeeId" name="employeeId"/>
					<input type="hidden" id="medicalDisciplineValue" name="medicalDisciplineValue"/>
					<input type="hidden" id="mediDisciplineId" name="mediDisciplineId"/>
				</form>
			</div>
		</div>
    </body>