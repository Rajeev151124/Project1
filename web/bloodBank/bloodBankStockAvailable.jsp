<%@ page import="java.util.Date"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.BloodBankCrossMatchTbl" scope="page" />
	<head>
		<script type="text/javascript">
		/*--row click event to capture row value which is invisible--*/
			/*$('#mainTable tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				/*$(oTable3.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});*/
		function gridRefresh1() {
					var oTable2 = $("#mainTable").dataTable();
					oTable2.fnDestroy();
					oTable3		=	$("#mainTable").dataTable({
												"bServerSide": true,
												"sAjaxSource": "bloodbankstockavailableAction.do?dispatch=stockAvailable",
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
													if(aData[0]!=""){
														$('td:eq(0)', nRow).addClass('clickable').click(function() {
															getPatientDetails(aData[0]);
															return false;
														});
													}
													return nRow;
												},
												"aoColumns": [
																{ "sName": "component_id" ,"bVisible": false},
																{ "sName": "component_Desc" },
																{ "sName": "Quantity"},
																{ "sName": "Expiry_Date"}
																
															 ]
									} );
			}
			function getPatientDetails(val){
				visible();
				document.getElementById("patient").style.display			=	"table";
				var oTable1 	= 	$("#patId").dataTable();
				oTable1.fnDestroy();
				//var oTable;
				oTable4	=	$("#patId").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "bloodbankstockavailableAction.do?dispatch=componentDetails&componentId="+val,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [
												{ "sName": "bloodgroup" ,"bSortable": false},
												{ "sName": "preDonorId" ,"bSortable": false},
												{ "sName": "componentType" ,"bSortable": false},
												{ "sName": "quantity","bSortable": false},
												{ "sName": "status","bSortable": false},
												{ "sName": "collectionstartdate","bSortable": false },
												{ "sName": "expirydate" ,"bSortable": false}
												
											 ]
							});	
							//document.getElementById("mainTable").style.display			=	"none";
							document.getElementById("backid").style.display				=	"table";
			}
			function visible(){
				document.getElementById("patient").style.display			=	"none";
			}
			
			function visiblePMR(){
				document.getElementById("mainTable").style.display			=	"table";
				document.getElementById("patient").style.display			=	"none";
			}
				
			$('#search').live('click', function (event) {
			var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
				gridRefresh1();
				}
				//gridSampleCollected()
			});
			
			/* Ajax Data grid*/
			//var oTableOpd;
			var oTable3;
			var oTable4;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				gridRefresh1();
			});
			
			function refresh(){
				gridRefresh1();
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Blood Bank Stock Available WL Search</h3>
				</div>
				<form id="searchForm" name="searchForm" action="bloodbankstockavailableAction" method="post">
					<div id="container">
						<div id="demo_jui">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Blood Bank WL</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="mainTable" class="display" width="100%">
								<thead>
									<tr>
										<th>Component Id</th>
										<th>Component Type</th>
										<th>Quantity</th>
										<th>Exp Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<div id="patient" style="display:none;width:100%;">
							<div>&nbsp;</div>
							<div ><fieldset class="step"><legend>Component Details</legend></fieldset></div>
							<table id="patId" class="display" style="display:table;" width="100%">
								<thead>
									<tr>
										<th>Blood Group</th>
										<th>Unit Number</th>
										<th>Component Type</th>
										<th>Quantity</th>
										<th>Status</th>
										<th>Collection Start Date</th>
										<th>Expiry Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
						<div id ="backid" style="display:none;"><input type="button" id="back" name="back" value="BACK" onclick="visiblePMR()"/></div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="donationId" id="donationId"/>
					<input type="hidden" name="componentId" id="componentId"/>
				</form>
			</div>
		</div>