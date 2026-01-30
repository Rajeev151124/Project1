<html>
<head>
<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
<script>
	$(document).ready(function () {
		getNurseList();
	});
	function redirectToEpisode(epdId,patId,tarTatId){
		document.getElementById('patientId').value=	patId;
		document.getElementById('episodeId').value=	epdId;
		document.getElementById('trTatId').value=	tarTatId;
		document.searchForm.dispatch.value	=	'transferERToIp';
		$('#searchForm').trigger('submit');
	}
	function getNurseList() {
		var patientsTable1 = $("#nurseList").dataTable();
		patientsTable1.fnDestroy();
		patientsTable		=	$("#nurseList").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "createERList.do?dispatch=erlist&requestFrom=erCheckOut",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	{ "sName": "id",bVisible:false },
															{ "sName": "patientId" },
															{ "sName": "patName"},
															{ "sName": "age",bSortable:false},
															{ "sName": "gender"},
															{ "sName": "episodeId"},
															{ "sName": "speciality"},
															{ "sName": "docName"},
															{ "sName": "admissionDate",bSortable:false},
															{ "sName": "bed"},
															{ "sName": "room"},
															{ "sName": "qStatus"},
															{ "sName": "episodeType",bVisible:false},
															{ "sName": "otStaus",bVisible:false},
															{ "sName": "bedId",bVisible:false}
														],
											"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
												if(aData[1]!="" && aData[5]!="" ){
													$('td:eq(0)', nRow).html('<a href="#ClinicalRecord">' + aData[1] + '</a>'),
													$('td:eq(0)', nRow).addClass('clickable').click(function() {
														var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+aData[1]+'&episodeId='+aData[5]+'&criteria=ipwl';
														var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
													});
												}
											}
								} );
						$('#nurseList tr').live('mouseover', function () {
							var data = "";
							if ( typeof patientsTable != 'undefined' ) {
								data = patientsTable.fnGetData(this);
								if(data!=null){
									var sTitle;
									sTitle= data[13];
									this.setAttribute( 'title', sTitle );
								}	
							}
						} );
						patientsTable.$('tr').tooltip( {
							"delay": 0,
							"track": true,
							"fade": 250
						} );
						//setTimeout(getNurseList,300000); // schedule next refresh after 5 Min
						
	}
	$("#nurseList tbody tr").live('dblclick',function (event) {
		$(patientsTable.fnSettings().aoData).each(function () {
			$(this.nTr).removeClass('row_selected');
		});
		$(event.target.parentNode).addClass('row_selected');
		var aData = patientsTable.fnGetData(this); // get datarow
		/*assign a value to display*/
		if (null != aData) {  // null if we clicked on title row
			var jqxhr = $.post("doctorWorkListAction.do?dispatch=checkPatientChartStatus", {type: "data", id:aData[1],value:aData[5],success: function (aData){} })
			.done(function(responseText) { 
				if(responseText == "success") {
					var url='doctorWorkListAction.do?dispatch=erCheckOut&patientId='+aData[1]+'&episodeId='+aData[5]+'&criteria=ipwl';
					var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
				}else{
					$(function() {
							$( "#erCheckout" ).dialog({
								resizable: false,
								height:140,
								modal: true,
								buttons: {
									"No": function() {
										$( this ).dialog( "close" );
									},
									"Yes": function() {
										$( this ).dialog( "close" );
										var url='doctorWorkListAction.do?dispatch=erCheckOut&patientId='+aData[1]+'&episodeId='+aData[5]+'&criteria=ipwl';
										var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
									}
								}
							});
						});
				}
			})
		}
	});
	function refresh(){
		getNurseList();	
	}
	
</script>
</head>
<body id="dt_example">
	<div id="erCheckout" title="ER CheckOut" style="display:none">
		<p>Consulting fee does not exist.Do you want to proceed ER CheckOut?</p>
	</div>
	
	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3 style="float:left;">ER CheckOut</h3><div style="float:right;margin: 5px 10px 5px 5px;"><a class="right" href="javascript:refresh();" ><b>Refresh</b></a></div>
			</div>
			<form id="searchForm" name="searchForm" action="createERList.do" method="post">
				<div id="container">
					<div id="demo_jui">
						<div id="nwl" >
							<table id="legendId" width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend id='worklistLabelText'>ER CheckOut</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="nurseList" class="display" width="100%">
								<thead>
									<tr>
										<th>TAT Id</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Encounter Id</th>
										<th>Speciality</th>
										<th>Attending Doctor</th>
										<th>Admission Date</th>
										<th>Bed</th>
										<th>Room</th>
										<th>Queue Status</th>
										<th>Episode Type</th>
										<th>Ot Status</th>
										<th>Bed Id</th>
									</tr>
								</thead>
							</table>
						</div>
					</div>
				</div>
				<input type="hidden" name="wList" id="wList" value="nurseWL" />
				<input type="hidden" name="patientId" id="patientId"/>
				<input type="hidden" name="episodeId" id="episodeId"/>
				<input type="hidden" name="trTatId" id="trTatId"/>
				<input type="hidden" name="dispatch" id="dispatch"/>
			</form>
		</div>
	</div>
	
	
</body>
</html>