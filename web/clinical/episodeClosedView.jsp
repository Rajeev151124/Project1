<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance();%> 
	<head>
        <script type="text/javascript">
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var fromDate	=	document.getElementById('fromDate').value;
						var toDate		=	document.getElementById('toDate').value;
						var patientId	=	document.getElementById('patientID').value;
						var deptid		=	document.getElementById('department').value;
						
						var oTable1 	= 	$("#episode").dataTable();
						oTable1.fnDestroy();
						oTable			=	$("#episode").dataTable( {
												/*"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
																	$(nRow).children().each(function(index, td) {							
																				if(index == 7)  {							
																					if ($(td).html() === "close") {
																						$(td).parent().css("color", "#FF3229");
																					}else {
																						$(td).parent().css("color", "#000");
																					}                    
																				}
																	});                       
																	return nRow;
																},*/
												"bServerSide": true,
												"sAjaxSource": "episodeSearchClosedAction.do?dispatch=searchClosedEpisode&fromDate="+fromDate+"&toDate="+toDate+"&patID="+patientId+"&deptID="+deptid,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true
											});
						oTable.fnSetColumnVis( 0, false );
					}						
				});
			}); 
			
			$("#episode tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("patientId").value	=	aData[1];
					document.getElementById("episodeId").value	=	aData[3];
					openEncounterDetails(aData[3],aData[4],'',aData[2]);
				}
			});
			
			function openEncounterDetails(epID,epType,docName,patientName){
				var pid				= 	document.getElementById("patientId").value;
				var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+pid+'&episodeId='+epID+'&encounterStatus=close';
				var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:700;');
			}
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#episode").dataTable( {
				/*"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
									$(nRow).children().each(function(index, td) {							
												if(index == 7)  {							
													if ($(td).html() === "close") {
														$(td).parent().css("color", "#FF3229");
													}else {
														$(td).parent().css("color", "#000");
													}                    
												}
									});                       
									return nRow;
								},*/
								"bServerSide": true,
								"sAjaxSource": "episodeSearchClosedAction.do?dispatch=searchClosedEpisode",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});	
							oTable.fnSetColumnVis( 0, false );
							$('#fromDate').datepicker({	
								maxDate: new Date,
								dateFormat: 'dd/mm/yy',
								changeMonth: true,
								changeYear: true,
								yearRange: "-100:+0"
							});
							$('#toDate').datepicker({
								maxDate: new Date,
								dateFormat: 'dd/mm/yy',
								changeMonth: true,
								changeYear: true,
								yearRange: "-100:+0"
							});
			});
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			});
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientID" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatient",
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			function resetServiceValues(){
				document.getElementById("patientID").value='';
				document.getElementById("patientID").readOnly=false;
			}
			$(function(){
				  var myTable=$('#episode').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",;]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Episode Closed View', 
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
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Encounter Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="episodeSearchClosedAction.do" method="post">
					<div id="container">
						<div>
							<table width="100%">
								<TR>
									<td align=right>Patient ID</td>
									<td>  
										<input type="text" id="patientID" name="patientID" class="input_field_medium"></input>
										<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
									</td>
								</TR>
								<tr>
									<td align="right">Speciality</td>
									<td>
										<SELECT id="department" name="department" class="input_field_mdropdown">
										<option  value="">Select</option>
										<% 	try{
												Hashtable ht= util.getDepartmentListByCondition();
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												Integer id=0; String desc="";
												int deptid=0;
												for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(id==deptid ){%>
														<option selected="true" value="<%=id%>"> <%=desc%></option>
												<% 	}else{ %>
														<option value="<%=id%>"> <%=desc%></option>
												<% 	}	
												}
											}catch(Exception ex){ex.printStackTrace();} %>	
										</SELECT>
									</td>
								</tr>	
								<tr>
									<td align="right">From Date - To Date</td>
									<td>
										<input type="text" id="fromDate" name="fromDate" readOnly class="input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker" /> -
										<input type="text" id="toDate" name="toDate" readOnly class="input_field_medium validate[optional,custom[custdate],future[#fromDate]] text-input datepicker" />
										<input type="button" id="search" name="search" value="Search"/>
									</td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="episode" class="display" width="100%">
								<thead>
									<tr>
										<th>Generated Date</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Encounter Id</th>
										<th>Encounter Type</th>
										<th>Attending Doctor</th>
										<th>Speciality</th>
										<th>Encounter Date</th>
										<th>Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/> 
					<input type="hidden" name="episodeId" id="episodeId"/>
				</form>
			</div>
		</div>
    </body>