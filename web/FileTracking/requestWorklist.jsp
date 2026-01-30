<%@page import="org.apache.struts.Globals"%>
<%@page import="java.util.StringTokenizer"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="com.cgsl.neura.login.ExpiryDateCheck"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.text.SimpleDateFormat"%>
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
function set(target) {
	document.requestForm.dispatch.value	=	target;	
}

	$(document).ready(function() {
		
				test=[];
				searchRequestData();
				document.getElementById('searchRequestTbl').style.display = "table";
				$("#requestForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			<%
			String username			=	"";	
			String name				=	"";
			String designation		=	"";
			long serverTime 				=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 		=	new java.util.Date(serverTime);
			SimpleDateFormat sdf			=	new SimpleDateFormat("yyyy-MM-dd");
			if(request.getAttribute("status") != null) {
				String status 				=	(String) request.getAttribute("status");  %>
				
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'File Tracking Details', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
				
				
			});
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
					source: "ajaxAction.do?dispatch=searchFileCreation",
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
		function accepted(value,t){
			fileId=value;
				if(t=='true' && test.indexOf(fileId) === -1){
					test.push(fileId);
					document.getElementById('submitButtons').style.display="table";
				}else if(t==true && test.indexOf(fileId) === -1){
					test.push(fileId);
					document.getElementById('submitButtons').style.display="table";
				}else{
					var index = test.indexOf(value);
					test.splice(index,1);	
				}
				//alert(test.length);
				if(test.length==0){
					document.getElementById('submitButtons').style.display="none";
				}
			//console.log(test);
			document.getElementById('testValues').value=test;

		}
	var count=0;
	var j=0;
	function searchRequestData(){
		//alert("serach");
		var i=0;
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var patientVal=document.getElementById('patientVal').value;
				var patientNam=document.getElementById('patientNam').value;
				var locationID=document.getElementById('locationID').value;
				var lastEpisodeId=document.getElementById('lastEpisodeId').value;
				var lastEpisodeDate=document.getElementById('lastEpisodeDate').value;
				var caseSheetVal=document.getElementById('caseSheetVal').value;
				
				var oTable1 = $("#searchRequestTbl").dataTable();
			   oTable1.fnDestroy();
				oTable	=	$("#searchRequestTbl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "RequestRaisedWorklistAction.do?dispatch=searchRequestData&fromDate="+fromDate+"&toDate="+toDate+"&patientVal="+patientVal+"&patientNam="+patientNam+"&locationID="+locationID+"&lastEpisodeId="+lastEpisodeId+"&lastEpisodeDate="+lastEpisodeDate+"&caseSheetVal="+caseSheetVal,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{
												    "bUseRendered": false,
												    "fnRender" : function ( oObj ) {
													count++;
													j= j+1;
													return '<input type="checkbox" id='+"checkId"+ ++i +'  value='+oObj.aData[9]+' onclick="accepted(value,checked);"> ';
												    },
												    sClass: 'center', 
												    "aTargets": [ 0 ],
													},
													{ "sName": "patId" },
													{ "sName": "pat_name"},
													{ "sName": "caseSheetId"},
													{ "sName": "lastEpiId"},
													{ "sName": "lastEpiDate"},
													{ "sName": "reqLoc"},													
													{ "sName": "reqBy"},
													{ "sName": "status"},
													
												] 
							});
			}
			
		$('#search').live('click', function (event) {
			$("#requestForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			var formStatus = $('#requestForm').validationEngine('validate');
			if(formStatus) {
				searchRequestData();
									document.getElementById('searchRequestTbl').style.display = "table";
									document.getElementById('searchRequestTbl').style.width = "100%";

			}
		});
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientVal" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchFileCreation",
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
			function toDateValidate(){
				$('#toDate').addClass("input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker");
				$('#toDate').removeClass("input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker");
			}
			function fromDateValidate(){
				$('#fromDate').addClass("input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker");
				$('#fromDate').removeClass("input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker");
			}
			function checkAll(){
				var tbllen 		= 	count;
				var val= "";
				if(document.getElementById('labcheckAll').checked) {
					for (i=j;i<=tbllen;i--){
						//alert(tbllen)
							document.getElementById('checkId'+i).checked = true;
							val=document.getElementById('checkId'+i).value;
							this.accepted(val,'true');
					}
				}else{
					for (i=j;i<=tbllen;i--){
						document.getElementById('checkId'+i).checked = false;
						this.accepted(val,'false');
					}
				}
			}
			</script>
	
	
</head>
<body>
	<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Request Worklist</h4>     
				</div>
				<form id="requestForm" name="requestForm" action="RequestRaisedWorklistAction.do" method="post">
					<table width="100%" border="0">
						<tr>
									<td>File Created From Date</td>
									<td><input type="text" id="fromDate"   name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker" onclick="toDateValidate()"/></td>
									<td>File Created To Date</td>
									<td><input type="text" id="toDate"   name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[optional,custom[custdate],future1[#fromDate],past[now]] text-input datepicker" onclick="fromDateValidate()"/></td>
								<td>Patient ID</td>
								<td>
							       <input type="text" id="patientVal" name="patientVal" style="background-color: #ECF6C3;" />
								</td>
								
							    <td>Patient Name</td>
								<td>
							       <input type="text" id="patientNam" name="patientNam" style="background-color: #ECF6C3;" class="input_field_medium validate[optional]" />
								</td>
								 <td>Case Sheet Id</td>
								<td>
							       <input type="text" id="caseSheetVal" name="caseSheetVal" style="background-color: #ECF6C3;" class="input_field_medium validate[optional]" />
								</td></tr>
								<tr>
								<td>Location</td>
								<td>  <input type="text" name="locationID" id="locationID" style="background-color: #ECF6C3;" class="input_field_medium validate[optional]" >
									
							    </td>
								<td>Last Episode ID</td>
								<td>
							       <input type="text" id="lastEpisodeId" name="lastEpisodeId" style="background-color: #ECF6C3;" class="input_field_medium validate[optional]" />
								</td>
								<td>Last Episode Date</td>
								<td>
							       <input type="text" id="lastEpisodeDate" name="lastEpisodeDate" style="background-color: #ECF6C3;" class="input_field_medium validate[optional]" />
								</td>
								
								</tr><tr>
								<th>Check All<input type="checkbox"  name="labcheckAll" id="labcheckAll" onclick="checkAll();"/></th>
								<td align="right"><input type="button" id="search" name="search" value="Search" /></td>
								<td align="right"><input type="Reset" id="reset" name="reset" value="Reset" /></td>
						 </tr>
					</table>	
					<div id="demo_jui">
							<table id="searchRequestTbl" style="display:none;" class="display">
								<thead>
									<tr>
										<th width="1%">Check</th>
										<th width="100%">Patient ID</th>
										<th width="25%">Patient Name</th>
										<th width="25%">Case Sheet ID</th>
										<th width="25%">Last Episode ID</th>
										<th width="25%">Last Episode Date</th>
										<th width="25%">Requested Location</th>
										<th width="25%">Requested By</th>
										<th width="25%">Status</th>
									</tr>
								</thead>
															
							</table>
							
							<table id="submitButtons" style="display:none;" class="display">
								<tr><td><input type="submit" id="confirm" name="confirm" value="Confirm" onclick="set('saveConfirmRequest');" /></td>	
								<td><input type="submit" id="reject" name="reject" value="Reject" onclick="set('saveReject');" /></td>
							</tr></table>
							<td><input type="hidden" id="dispatch" name="dispatch"/></td>
							<input type="hidden" id="testValues" name="testValues"/>
					<td><input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' /></td>
					
					</div>
					
					</form>
				</div>
				</div>
			
</body>
</html>