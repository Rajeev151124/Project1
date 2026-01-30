<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<% Utility util = Utility.getInstance();%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<html>
<head>
<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
<script>
	$(function() {
		$( "#dialog_form" ).dialog({
			autoOpen: false,
			height: 180,
			width: 375,
			modal: true,
			buttons: {
				Cancel: function() {
					$( this ).dialog( "close" );
				},
				"OK": function() {
					var flag = $("#dialForm").validationEngine('validate');								
					if(flag){
						document.getElementById("reasonForCancellation").value=document.getElementById("reason").value;
						document.getElementById("patientId").value=document.getElementById("patId").value;
						document.getElementById("episodeId").value=document.getElementById("epiId").value;
						document.getElementById("bookingId").value=document.getElementById("bedBookingId").value;
						if(document.getElementById("reasonForCancellation").value==""){
							alert('Please Enter Reason For Cancellation');
						}else{
							setForCancel('cancelPreBookingBed');
							$( this ).dialog( "close" );
						}
					}	
				}
			},
			close: function() {
			
			}
		});
	});
/* 	function search1(){
		var floorId = $('#floorId').val();
		//var patId	= $('#patientID').val();	
		var nursingId = $('#nursingStationId').val();
		if((floorId == 0 || floorId==""|| floorId=="null")){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'Nursing WorkList', 
				message:  'Please Select Floor', 
				timeout:   2000 
			});
		}else{
			document.getElementById('cancelBedWL').style.display = 'inline';
			getCancelBedList();
		}
	} */
	$(document).ready(function() {
		getCancelBedList();
		<% 	if(request.getAttribute("status") != null) {
				String status 	=	(String) request.getAttribute("status");%>
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Bed Cancellation', 
					message:  '<%=status%>', 
					timeout:   4000 
				});
		<% 	}%>
	});
	function reasonForCanc(patientId,episodeId,bookingId){
		$('#dialog_form').empty();
		var hElement = document.createElement("h3");
			hElement.innerHTML ="Reason For Cancellation";
		var divTag1 = document.createElement("div");
			divTag1.className = 'formContainer';
			
		var ccLabel = document.createElement("div");
			ccLabel.className = 'label';
			ccLabel.setAttribute("style","margin-top:30px");
			ccLabel.innerHTML = "Reason";
		var divTag2 = document.createElement("div");
			divTag2.className = 'formContainer';
		var ccElement = document.createElement("input");
			ccElement.setAttribute("type", "text");
			ccElement.setAttribute("name", "reason");
			ccElement.setAttribute("id", "reason");
			ccElement.setAttribute("class", "validate[required]");
		//Patient Id
		var ccHidElement1 = document.createElement("input");
			ccHidElement1.setAttribute("type", "hidden");
			ccHidElement1.setAttribute("name", "patId");
			ccHidElement1.setAttribute("id","patId" );
			ccHidElement1.setAttribute("value", patientId);
		//EpisodeId
		var ccHidElement2 = document.createElement("input");
			ccHidElement2.setAttribute("type", "hidden");
			ccHidElement2.setAttribute("name", "epiId");
			ccHidElement2.setAttribute("id","epiId" );
			ccHidElement2.setAttribute("value", episodeId);
		//BookingId
		var ccHidElement3 = document.createElement("input");
			ccHidElement3.setAttribute("type", "hidden");
			ccHidElement3.setAttribute("name", "bedBookingId");
			ccHidElement3.setAttribute("id","bedBookingId" );
			ccHidElement3.setAttribute("value", bookingId);
		var formEl = document.createElement("form");
			formEl.setAttribute("name","dialForm");
			formEl.setAttribute("id","dialForm");
		ccLabel.appendChild(ccElement);
		//ccLabel.appendChild(ccHidElement);
		ccLabel.appendChild(ccHidElement1);
		ccLabel.appendChild(ccHidElement2);
		ccLabel.appendChild(ccHidElement3);
		//ccLabel.appendChild(ccHidElement4);
		divTag1.appendChild(ccLabel);
		formEl.appendChild(divTag1);
		$('#dialog_form').append(formEl);
		$("#dialForm").validationEngine();
		$( "#dialog_form" ).dialog( "open" );
	}
	
	function getCancelBedList() {
		var patientsTable1 = $("#cancelBedTbl").dataTable();
		patientsTable1.fnDestroy();
		patientsTable		=	$("#cancelBedTbl").dataTable( {
											"bServerSide": true,
											//"sAjaxSource": "bedcancel.do?dispatch=searchCanceledBedWL&floorId="+document.getElementById('floorId').value+"&nursingId="+document.getElementById('nursingStationId').value+"&patientId="+document.getElementById('patientID').value,
											"sAjaxSource": "preBookingCancelBed.do?dispatch=searchPreBookingCanceledBed",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	{ "sName": "booking_Id",bVisible:false},
															{ "sName": "patientId" },
															{ "sName": "patName"},
															{ "sName": "age",bSortable:false},
															{ "sName": "gender"},
															{ "sName": "booking_Date",bSortable:false},
															{ "sName": "bed"},
															{ "sName": "room"},
															{ "sName": "floor"},
															{ "sName": "encounter_Id"},
															{
																"aTargets": [0],
																"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
																	var b = $('<button style="margin:0;height:25px;font-size:8pt;">Cancel</button>');
																	b.button();
																	b.on('click',function(){;
																		reasonForCanc(oData[1],oData[9],oData[0]);
																		return false;
																	});
																	$(nTd).empty();
																	$(nTd).prepend(b);
																	
																},
																"bSortable": false
															},
															{ "sName": "bed_Id",bVisible:false},
															
														],
								} );
						
						
	}
	
	function resetServiceValues(){
		document.getElementById("patientID").value='';
		document.getElementById("patientID").readOnly=false;
	}
	function refresh(){
		getCancelBedList();	
	}
	function setForCancel(target){
		document.searchForm.dispatch.value=target;
		document.getElementById('searchForm').action = "preBookingCancelBed.do";
		$('#searchForm').trigger('submit');
	}
	
</script>
</head>
<body id="dt_example">
	<div id="dialog_form" title="Cancel Bed"></div>
	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3 id="labelText">Bed Cancellation</h3>
			</div>
			<form id="searchForm" name="searchForm" action="preBookingCancelBed.do" method="post">
				<div id="container">
					<div id="demo_jui">
						<div id="cancelBedWL">
							<table id="legendId" width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend id='worklistLabelText'>Cancel Bed WorkList
												<a style="float:right;" href="javascript:refresh();" ><b>Refresh</b></a></legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="cancelBedTbl" class="display" width="100%">
								<thead>
									<tr>
										<th>Booking Id</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Booking Date</th>
										<th>Bed</th>
										<th>Room</th>
										<th>Floor</th>
										<th>Encounter Id</th>
										<th></th>
										<th>BedId</th>
										
									</tr>
								</thead>
							</table>
						</div>
					</div>
				</div>
				<input type="hidden" name="patientId" id="patientId"/>
				<input type="hidden" name="episodeId" id="episodeId"/>
				<input type="hidden" name="bookingId" id="bookingId"/>
				<input type="hidden" name="reasonForCancellation" id="reasonForCancellation"/>
				<input type="hidden" name="dispatch" id="dispatch"/>
			</form>
		</div>
	</div>
	
</body>
</html>