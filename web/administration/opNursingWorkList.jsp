<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<% Utility util = Utility.getInstance();%>
<html>
<head>
<script>
	$(function() {
		getNurseList();
	});
	function getNurseList() {
		var patientsTable1 = $("#nurseList").dataTable();
		patientsTable1.fnDestroy();
		patientsTable		=	$("#nurseList").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "createNursingNotes.do?dispatch=searchOPNurseWL",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	
															{ "sName": "patientId" },
															{ "sName": "patName"},
															{ "sName": "age",bSortable:false},
															{ "sName": "gender"},
															{ "sName": "episodeId"},
															{ "sName": "docName"},
															{ "sName": "visitDate",bSortable:false},
															{"sName" : "status"},
															{"sName" : "episodeType",bVisible:false}
														 ],
											"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
													if(aData[8]!="hlck"){
														if(aData[0]!="" && aData[4]!=""){
															$('td:eq(0)', nRow).html('<a href="#ClinicalRecord">' + aData[0] + '</a>'),
															$('td:eq(0)', nRow).addClass('clickable').click(function() {
																if(aData[7]!="" && aData[7]=="Start Consultation "){
																	var url='doctorWorkListAction.do?dispatch=dwlClinicalRecord&patientId='+aData[0]+'&episodeId='+aData[4];
																	var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
																}else{
																	jQuery.blockUI({ 
																		theme:     true, 
																		title:    'OP Nursing WorkList', 
																		message:  'Patient Consultation is not started.Cannot access Patient Chart', 
																		timeout:   3000 
																	});
																}
															});
														}
													}
											}
						} );
						setTimeout(getNurseList, 240000); // schedule next refresh after 15sec
						
	}
	$(function(){
	  var myTable=$('#nurseList').dataTable();			  
	  $('.dataTables_filter input')
		.unbind('keyup change')
		.bind('keyup change', function(e){
			if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
				jQuery.blockUI({ 
					theme:     true, 
					title:    'OP nursing work list', 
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
				<h3>OP Nurse Worklist</h3>
			</div>
			<form id="searchForm" name="searchForm" action="createNursingNotes.do" method="post">
				<div id="container">
					<div id="demo_jui">
						<div>
							<table id="legendId" width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>OP Nursing WorkList</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="nurseList" class="display" width="100%">
								<thead>
									<tr>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Encounter Id</th>
										<th>Consulting Doctor</th>
										<th>Visit Date</th>
										<th>Status</th>
									</tr>
								</thead>
							</table>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</body>
</html>