<%@page import="org.apache.struts.Globals"%>
<%@page import="java.util.StringTokenizer"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="com.cgsl.neura.login.ExpiryDateCheck"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>

<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
<% Utility util = Utility.getInstance(); 
   Date disDate=null;
     TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request);%>

<html>
<head>
	<script type="text/javascript" src="js/ajax.js"></script>
	<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
	<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
<script>
	$(document).ready(function() {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
				
			<%	if(request.getAttribute("status") != null) {
				String status 				=	(String) request.getAttribute("status");  %>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'File Tracking Details', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
				
				
			});
		var len="";

		$(function() {
				
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#lastEpisodeFromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#lastEpisodeToDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});	
			 
			  $(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientVal" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchInActiveFileCreation",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						$(" #patientVal ").val( ui.item.id );
						$(" #patientNam ").val( ui.item.name );
						document.getElementById("patientNam").readOnly=true;
						$(" #caseSheetVal ").val( ui.item.caseSheetVal );
						document.getElementById("caseSheetVal").readOnly=true;
						$(" #locationID ").val( ui.item.locationID );
						document.getElementById("locationID").readOnly=true;
						$(" #lastEpisodeId ").val( ui.item.episode );
						document.getElementById("lastEpisodeId").readOnly=true;
						$(" #lastEpisodeDate").val( ui.item.episodeDate );
						document.getElementById("lastEpisodeDate").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientVal").value='';
							document.getElementById("patientNam").value='';
							document.getElementById("caseSheetVal").value='';
							document.getElementById("locationID").value='';
							document.getElementById("lastEpisodeId").value='';
							document.getElementById("lastEpisodeDate").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.caseSheetVal+ "-" + item.locationID+ "-" +item.episode+ "-"+item.episodeDate+ "</a>" )
					.appendTo( ul );
					
				};	
				
			}); 
	function searchFileTracking(){
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var patientVal=document.getElementById('patientVal').value;
				var patientNam=document.getElementById('patientNam').value;
				var locationID=document.getElementById('locationID').value;
				var lastEpisodeId=document.getElementById('lastEpisodeId').value;
				var lastEpisodeDate=document.getElementById('lastEpisodeDate').value;
				var caseSheetVal=document.getElementById('caseSheetVal').value;
				var lastEpisodeFromDate=document.getElementById('lastEpisodeFromDate').value;
				var lastEpisodeToDate=document.getElementById('lastEpisodeToDate').value;
				
				var oTable1 = $("#searchFileCreationTbl").dataTable();
			   oTable1.fnDestroy();
				oTable	=	$("#searchFileCreationTbl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchInActiveFileTrackingAction.do?dispatch=searchInactiveFileCreationDetails&fromDate="+fromDate+"&toDate="+toDate+"&patientVal="+patientVal+"&patientNam="+patientNam+"&locationID="+locationID+"&lastEpisodeId="+lastEpisodeId+"&lastEpisodeDate="+lastEpisodeDate+"&caseSheetVal="+caseSheetVal+"&lastEpisodeFromDate="+lastEpisodeFromDate+"&lastEpisodeToDate="+lastEpisodeToDate,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
											if(aData[8] != ""){
												$('td:eq(8)', nRow).html('<a href="#searchInActiveFileTrackingAction" style="color: #636"> Edit </a>'),
												$('td:eq(8)', nRow).addClass('clickable').click(function() {
													
												var url='searchUpdateInActiveFileDetails.jsp?fileId='+aData[8];
												var targetWin = window.open(url,'_blank',"scrollbars=no,height=200;");
                                                location.reload(true);
												});
								         }	
									}
							});
			}
			
		$('#search').live('click', function (event) {
			var formStatus = $('#searchForm').validationEngine('validate');
			if(formStatus) {
				searchFileTracking();
				document.getElementById('searchFileCreationTbl').style.display = "table";
				document.getElementById('searchFileCreationTbl').style.width = "100%";

			}
		});
	</script>
</head>
<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Search/Update In-Active Files</h3>     
				</div>
				<form id="searchForm" name="searchForm" action="searchInActiveFileTrackingAction.do" method="post">
					<table width="100%" border="0">
						<tr>
									<td>File Created From Date</td>
									<td><input type="text" id="fromDate"   name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker" /></td>
									<td>File Created To Date</td>
									<td><input type="text" id="toDate"   name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[optional,custom[custdate],future1[#fromDate],past[now]] text-input datepicker" /></td>
									<td>Patient ID</td>
								<td>
							       <input type="text" id="patientVal" name="patientVal" style="background-color: #ECF6C3;" />
								</td>
								
							    <td>Patient Name</td>
								<td>
							       <input type="text" id="patientNam" name="patientNam" style="background-color: #ECF6C3;"/>
								</td>
								 <td>Case Sheet Id</td>
								<td>
							       <input type="text" id="caseSheetVal" name="caseSheetVal" style="background-color: #ECF6C3;" />
								</td></tr>
						<tr>
								<td>Location</td>
								<td>  <input type="text" name="locationID" id="locationID" style="background-color: #ECF6C3;">
							     
							    </td>
								<td>Last Episode ID</td>
								<td>
							       <input type="text" id="lastEpisodeId" name="lastEpisodeId" style="background-color: #ECF6C3;" />
								</td>
								<td>Last Episode Date</td>
								<td>
							       <input type="text" id="lastEpisodeDate" name="lastEpisodeDate" style="background-color: #ECF6C3;" />
								</td>
								<td>Last Episode From Date</td>
								<td>
							       <input type="text" id="lastEpisodeFromDate" name="lastEpisodeFromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker" />
								</td>
								<td>Last Episode To Date</td>
								<td>
							       <input type="text" id="lastEpisodeToDate" name="lastEpisodeToDate" style="background-color: #ECF6C3;" class="input_field_medium validate[custom[custdate],future1[#lastEpisodeFromDate],past[now]] text-input datepicker" />
								</td>
								</tr><tr>
								<td align="right"><input type="button" id="search" name="search" value="Search" /></td>
								<td align="right"><input type="Reset" id="reset" name="reset" value="Reset" /></td>
                              <input type="hidden" name="dispatch" id="dispatch"/>
						 </tr>
					</table>	
					<div id="demo_jui">
							<table id="searchFileCreationTbl" style="display:none;width:100% !important;" class="display">
								<thead>
									<tr>
									    <th width="1%">S.No</th>
										<th width="100%">Patient ID</th>
										<th width="25%">Patient Name</th>
										<th width="25%">Case Sheet ID</th>
										<th width="25%">Last Episode ID</th>
										<th width="25%">Last Episode Date</th>
										<th width="25%">Location</th>
										<th width="25%">File Status</th>
										<th width="25%" >Action</th>
									</tr>
								</thead>
																
							</table>
						</div>
					</form>
			</div>
		</div>
	</body>
	</html>