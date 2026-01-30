<%@ page import="java.util.Date"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util = Utility.getInstance(); %>
	<head>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script type="text/javascript">
			
			function grid_refresh() {				
				document.getElementById('legendId').style.display='table';
				document.getElementById('patient').style.display='table';
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#patient").dataTable( {
									"bServerSide": true,									 
									"sAjaxSource": "PatientClearenceAction.do?dispatch=patClear",
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"aaSorting": [[ 12, "desc" ]],
									"aoColumns": [	{  "sName": "Id",bVisible:false },
													{  "sName": "patientQ"},
													{ "sName": "patId"},
													{ "sName": "pat_name"},
													{ "sName": "episodeId"},
													{ "sName": "speciality"},
													{ "sName": "doctor"},
													{ "sName": "Action"},
													{ "sName": "phone"},
													/* {
														"aTargets": [0],
														"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															if(oData[7]!="Pending"){
																var b = $('<button style="margin:0;height:25px;font-size:8pt;">Vitals</button>');
																b.button();
																b.on('click',function(){
																	var url='vitalsSFS.jsp?purpose=clinicalRecord&vitaltype=normal&patientID='+oData[2]+'&episodeId='+oData[4];
																	var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
																	return false;
																});
																$(nTd).empty();
																$(nTd).prepend(b);
															}
														},
														"bSortable": false
													}, */
													{
														"aTargets": [0],
														"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
																var b = $('<button style="margin:0">Confirm</button>');
																b.button();
														/*		b.on('click',function(){
																	var jqxhr = $.post("maintenanceWork.do?dispatch=confirmService", {type: "data", maintainceProcessId:oData[9],success: function (data) {	}	})
																		.done(function(responseText) { 
																			//grid_refresh();
																			//if(responseText == "success") {
																								//getNurseList();
																								oTable.fnDraw();
																						//	}
	                                                                     //oTable.fnDraw();

																		})
																	return false;
																});*/
																b.on('click',function(){
																	var jqxhr = $.post("PatientClearenceAction.do?dispatch=paSearchUpdate&id="+oData[0]+"&value=inProgress",{type: "data", success: function (data) {	}	} )
																	//var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
																	.done(function(responseText) {
																	grid_refresh();
																	})
																	return false;
																});
														
																$(nTd).empty();
																$(nTd).prepend(b);
																
														},
														"bSortable": false
													}
													
												 ],
												 } )
				//setTimeout(grid_refresh, 240000); // schedule next refresh after 15sec
				
			}
			
			/* function refresh(){
				grid_refresh();	
			} */ 
			
			$('#patient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					//console.log("5-----"+aData[5]);
				}
			});
			
			/* $('#searchPaWl').live('click', function (event) {
				var flag=$("#searchForm").validationEngine('validate');
				if(flag){
					grid_refresh();
				}
				 var myTable=$('#patient').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'OP Worklist Search', 
								message:  'Special symbols are not allowed', 
								timeout:   2000 
							});
							$(this).val("");
							return false;
						}else {
							myTable.fnFilter($(this).val());
						}
					});
				
			}); */
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null){
					String status=(String)request.getAttribute("status");%>
					jQuery.blockUI( {
						theme:     true,
						title:    'Doctor Woklist',
						message:  '<%=status%>',
						timeout:   2000
					});
		<%		}	%>
		grid_refresh();
			});
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>OP Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="doctorWorkListAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<%-- <table>
								<tr>
									<td align="right"><label id="speDeptChange" >Speciality</label><span class="mandatory">*</span></td>
									<td>
										<select id="deptIdAttending" name="deptIdAttending" class="input_field_mdropdown validate[required]" onchange="getRoasterDocotrsList('consultingDoctorAttending',this.value)">
											<option value="">Select</option>
						<% 					try {
												Hashtable ht		= 	util.getDepartmentListByCondition();
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												int id				=	0; 
												String desc			=	"";
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id%>"> <%=desc%></option>					 
						<%							}
												} 
											} catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select>
									</td>
									<td align="right"><label id="speDocChange" >Practitioner</label></td>
									<td>
										<select id="consultingDoctorAttending" name="consultingDoctorAttending" class="input_field_mdropdown validate[optional]">
											<option value="">Select</option>
										</select>
									</td>
									<td><input type="button" name="searchPaWl" id="searchPaWl" value="Search"/></td>
								</tr>
							</table> --%>
							<table id="legendId" width="100%" style="display:none;">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend id='worklistLabelText'>OP Worklist
												<a style="float:right;" href="javascript:refresh();" ><b>Refresh</b></a></legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="patient" class="display" style="display:none;" width="100%">
								<thead>
									<tr width="100%">
										<th >Id</th>
										<th>Patient Q</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Encounter Id</th>
										<th>Speciality</th>
										<th>Doctor</th>
										<th>Phone No.</th>
										<th>Regn Time</th>
										<th>Action</th>	
										 										
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
				</form>
			</div>
		</div>
		<div id="dialog-form" title="Reassign Doctor">
			
		</div>
		
	</body>