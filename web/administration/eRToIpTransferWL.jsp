<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<% Utility util = Utility.getInstance();%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.NursingCategoryAssgnTbl" scope="page" />
<html>
<head>
<style>
	a.right {
	   display: inline-block;
	   text-align: right;
	   width: 95%;
	}
</style>
<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
<script>
	
	//$('#search').live('click', function (event) {
	function redirectToEpisode(epdId,patId,tarTatId){
		document.getElementById('patientId').value=	patId;
		document.getElementById('episodeId').value=	epdId;
		document.getElementById('trTatId').value=	tarTatId;
		
	}
	var patientsTable;
	function getNurseList() {
		var patientsTable1 = $("#nurseList").dataTable();
		patientsTable1.fnDestroy();
		patientsTable		=	$("#nurseList").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "createNursingNotes.do?dispatch=searchErToIpWL",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	{  "sName": "id",bVisible:false },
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
															//{ "sName": "otStaus",bVisible:false},
															{ "sName": "bedId",bVisible:false}
														 ]
						} );
						
						setTimeout(getNurseList, 240000); // schedule next refresh after 15sec
						
	}
	
	$("#nurseList tbody tr").live('dblclick',function (event) {
		var aData = patientsTable.fnGetData(this); // get datarow
		/*assign a value to display*/
		if (null != aData) {  // null if we clicked on title row
			document.getElementById("patientId").value	=	aData[1];
			document.getElementById("episodeId").value	=	aData[5];
			document.getElementById('trTatId').value	=	aData[0];
			document.searchForm.dispatch.value	=	'transferERToIp';
			$('#searchForm').trigger('submit');
			/*$( "#erTransfer" ).dialog({
					resizable: false,
					height:140,
					modal: true,
					buttons: {
						"No": function() {
							$(this).dialog( "close" );
						},
						"Yes": function() {
							
							$(this).dialog("close");
						}
					},
					close: function (event, ui) {
						$(this).remove();
					}
				});*/
		}
	});
	
	$(document).ready(function () {
		getNurseList();
	});
	$(function(){
	  var myTable=$('#nurseList').dataTable();			  
	  $('.dataTables_filter input')
		.unbind('keyup change')
		.bind('keyup change', function(e){
			if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Transfer work list', 
					message:  'Special symbols not allowed', 
					timeout:   2000 
				});
				$(this).val("");
				return false;
			}else {
				myTable.fnFilter($(this).val());
			}
		});
	});
	
	function refresh(){
		getNurseList();	
	}
	
</script>
</head>
<body id="dt_example">
	<div id="erTransfer" title="ER Transfer" style="display:none">
		<p>Do you want to transfer from ER To IP?</p>
	</div>
	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3 style="float:left;">ER To IP Transfer WorkList</h3><div style="float:right;margin: 5px 10px 5px 5px;"><a class="right" href="javascript:refresh();" ><b>Refresh</b></a></div>
			</div>
			<form id="searchForm" name="searchForm" action="createNursingNotes.do" method="post">
				<div id="container">
					<div id="demo_jui">
						<div id="nwl" >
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
										<!--  <th>Ot Status</th>-->
										<th>Bed Id</th>
									</tr>
								</thead>
							</table>
						</div>
					</div>
				</div>
				<input type="hidden" name="patientId" id="patientId"/>
				<input type="hidden" name="episodeId" id="episodeId"/>
				<input type="hidden" name="trTatId" id="trTatId"/>
				<input type="hidden" name="dispatch" id="dispatch"/>
			</form>
		</div>
	</div>
	<ul id="myMenu" class="contextMenu">
		<li><a href="#occupiedNArrived">Arrived and Occupied</a></li>
		<!-- <li><a href="#prepareDischargeAdv">Prepare Discharge Advices</a></li> -->
		<li><a href="#discharge">Discharge</a></li>
	</ul>
	<ul id="emgMenu" class="contextMenu">
		<li><a href="#secondaryTriage">Secondary Triage Details</a></li>
		<li><a href="#patientChart">Patient Chart</a></li>
		<li><a href="#erCheckOut">ER Check Out</a></li>
	</ul>
</body>
</html>