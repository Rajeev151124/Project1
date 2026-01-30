<%@ page import="java.util.Date"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<% Utility util = Utility.getInstance();%>
	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript">
		
			$(function() {
				grid_refresh();
			});
			
			function search1(){
				var floorId 		= 	$('#floorId').val();
				var patId			= 	$('#patientID').val();	
				var nursingId 		= 	$('#nursingStationId').val();
				if((floorId == 0 || floorId==""|| floorId=="null") && patId==""){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Nursing WorkList', 
						message:  'Please select Floor or Patient ID', 
						timeout:   2000 
					});
				}else{
					grid_refresh();
				}
			}
			
			function grid_refresh() {
				var oTable1 = $("#dietTable").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#dietTable").dataTable( {
									"oTableTools": {
										"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
										"aButtons": [
											{
												"sExtends": "pdf",
												"sTitle": "Dietitian Worklist",
												"sPdfOrientation": "landscape",
												"sPdfMessage": "Dietitian Worklist on given date range.",
												"bShowAll": true
											},
											{
												"sExtends": "xls",
												"sTitle": "Dietitian Worklist",
												"bShowAll": true	
											},
											{
												"sExtends": "print",
												"sTitle": "Dietitian Worklist",
												"bShowAll": false
											}
										]
									},
									"sDom": 'T<"clear">lfrtip',
									"bServerSide": true,
									"sAjaxSource": "dietitianWorkListAction.do?dispatch=search&floorId="+document.getElementById('floorId').value+"&nursingId="+document.getElementById('nursingStationId').value+"&ipdPatientId="+document.getElementById('patientID').value,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
								});
								oTable.fnSetColumnVis( 0, false , false);
			}
			
			/*--row click event to capture row value which is invisible--*/
			$('#dietTable tbody tr').live('click', function (event) {
				var aData = oTable.fnGetData(this); // get data row
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("patientId").value	=	aData[2];
					document.getElementById("dieticianWorklistId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$("#floorId").removeClass("validate[required]");
					$('#searchForm').trigger('submit');
				}
			});
			
			/* Ajax Data grid*/
			var oTable;
			var oTable2;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null){
					String status=(String)request.getAttribute("status");%>
					jQuery.blockUI( {
						theme:     true,
						title:    'Dietitian Woklist',
						message:  '<%=status%>',
						timeout:   2000
					});
		<%		}	%>
			});
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientID" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientWithIPDTypeOpenEncounters",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #patientID ").val( ui.item.id );
						document.getElementById("patientID").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientID").value='';
							return false;
						}
					}
				}).keyup(function() {
					var isValid = false;
					for (i in validOptions) {
						if (validOptions[i]==(this.value.slice(-1))) {
							isValid = true;
						}
					}
					if (isValid) {
						this.value = previousValue
					} else {
						previousValue = this.value;
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile + "-"+ item.episodeId +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			function resetServiceValues(){
				document.getElementById("patientID").value='';
				document.getElementById("patientID").readOnly=false;
			}
			
			function refresh(){
				grid_refresh();
			}
		</script>
	</head>
	<body >
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Dietitian Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="dietitianWorkListAction.do" method="post">
					<table width="100%">
						<tbody>
							<TR>
								<td align=right>Patient ID</td>
								<td>  
									<input type="text" id="patientID" name="patientID" class="input_field_medium"></input>
									<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
								</td>
							</TR>
							<TR>
								<td align=right>Floor</td>
								<td>  
									<select id="floorId" name="floorId" onchange="getNursingName(this.value,'nursingStationId')" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
						<% 			try {	    
										Hashtable ht		= 	util.getFloorList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										int floorId			=	0;
										for(int i=0;i<listOfIds.size();i++) {
											id 				= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 			= 	ht.get(id).toString();
											if(floorId	==	id) {	%>
												<option value="<%=id%>" selected="selected"> <%=desc%></option>
						<%					} else {	%>
												<option value="<%=id%>" > <%=desc%></option>
						<% 					}				
										}
									} catch (Exception e) {
										e.printStackTrace();
									} 	%>
									</select>
								</td>
							</TR>
							<TR>
								<td align=right>Nursing Station</td>
								<td>  
									<select id="nursingStationId" name="nursingStationId"  class="input_field_mdropdown">
										<option value="">Select</option>
							
									</select>&nbsp;
									<input type="button" id="search" name="search" value="Search" onClick="search1()">
								</td>
								<td align="right"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
							</TR>
						</tbody>
					</table>
					<div id="container">
						<div id="demo_jui">
							<table id="dietTable" class="display" width="100%">
								<thead>
									<tr>
										<th style="display:none">Id</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Encounter Id</th>
										<th>Admitting Doctor</th>
										<th style="min-width:100px">Diet Plan</th>
										<th>Meal Timings</th>
										<th>Food Items</th>
										<th>Date Of Admission</th>
										<th>Nursing Station</th>
										<th>Room</th>
										<th>Bed</th>
										<th>Requested Room</th>
										<th>Reason For Change</th>
										<th>Remarks From Clinical Dashboard</th>
									</tr>
								</thead>
							</table>
						</div>
					</div>
					
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="dieticianWorklistId" id="dieticianWorklistId"/>
				</form>
			</div>
		</div>
	</body>