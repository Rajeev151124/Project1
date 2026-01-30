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
<script>
function set(target) {
		document.searchForm.dispatch.value	=	target;	
}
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
						//alert( ui.item.locationID);
						if(ui.item.locationID=="JIMS Hospital"){
							$(" #locationID ").val(1003);
						}else{
							$(" #locationID ").val(1002);
						}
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

	$(document).ready(function() {
				test=[];
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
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
			
			function caseSheetAvail(i){
				//alert(i);
				for(var j=1;i>1;j++){
				var caseId=document.getElementById("caseSheetId"+(i-1)).value;
				//alert("case"+caseId);
				var sheetId=document.getElementById("caseSheetId"+i).value;
				//alert("sheet"+sheetId);
				if(caseId!=sheetId){
					i--;
				//alert(i);
				}else{
					alert("The given casesheet ID is already entered. Please re-enter new Case Sheet ID");
				document.getElementById("add").disabled='true';
				}
				i=1;
				}
			}
		
		var tableToExcel = (function () {
            var uri = 'data:application/vnd.ms-excel;base64,', 
			template = '<html xmlns:o="urn:schemas-microsoft-com:office:office" xmlns:x="urn:schemas-microsoft-com:office:excel" xmlns="http://www.w3.org/TR/REC-html40"><head></head><body> <table>{table}</table></body></html>'                
			, base64 = function (s) { 
			return window.btoa(unescape(encodeURIComponent(s))); 
			}, 
			format = function (s, c) { 
			return s.replace(/{(\w+)}/g, function (m, p) { 
			return c[p]; 
			});
			};                
			return function (table, name) {                
			if (!table.nodeType) 
				table = document.getElementById(table);               
			var ctx = { worksheet: name || 'Worksheet', table: table.innerHTML };                
			var link = document.createElement("a");    
			link.href = uri + base64(format(template, ctx));
			link.style = "visibility:hidden";
			link.download = "File Tracking Report - " + document.getElementById("fromDate").value + "_" +
			document.getElementById("toDate").value+".xls";
			
			document.body.appendChild(link);
			link.click();
			document.body.removeChild(link);	          
			};        
		})();
	
	function setMed(value,valueOne) {
		
		if(test!=""){
			if(value!=null && value!="" && value=="fileTransfer" && valueOne!=null && valueOne!="" ){
			
			document.getElementById("transferRequestTbl").style.display="none";
			document.getElementById("transferConfirmTbl").style.display="table";
			if(valueOne=="1002"){
				document.getElementById('currentLocationCon').value="JIMS College";
				document.getElementById('toLocationCon').value="JIMS Hospital";
			}else{
				document.getElementById('currentLocationCon').value="JIMS Hospital";
				document.getElementById('toLocationCon').value="JIMS College";
			}
		}else if(value!=null && value!="" && value=="fileRequest" && valueOne!=null && valueOne!="" ){
			
			document.getElementById("transferConfirmTbl").style.display="none";
			document.getElementById("transferRequestTbl").style.display="table";
			if(valueOne=="1002"){
				document.getElementById('currentLocationReq').value="JIMS College";
				document.getElementById('toLocationReq').value="JIMS Hospital";
			}else{
				document.getElementById('currentLocationReq').value="JIMS Hospital";
				document.getElementById('toLocationReq').value="JIMS College";
			}
		}else{
				alert("Please Select Any Option");
				document.getElementById('fileStatus').value="";
		}
		}else{
				alert("Please Check At Least One Check Box");
				document.getElementById('fileStatus').value="";
		}
		
	}
	function accepted(value,t){
			fileId=value;
				if(t=='true' && test.indexOf(fileId) === -1){
					test.push(fileId);
				}else if(t==true && test.indexOf(fileId) === -1){
					test.push(fileId);
				}else{
					var index = test.indexOf(value);
					test.splice(index,1);	
				}
			//console.log(test);
			document.getElementById('testValues').value=test;

		}
	var count=0;
	var j=0;
	function searchFileTracking(){
		//alert("hII");
		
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
								"sAjaxSource": "fileTrackingAction.do?dispatch=searchFileTransferRequest&fromDate="+fromDate+"&toDate="+toDate+"&patientVal="+patientVal+"&patientNam="+patientNam+"&locationID="+locationID+"&lastEpisodeId="+lastEpisodeId+"&lastEpisodeDate="+lastEpisodeDate+"&caseSheetVal="+caseSheetVal+"&lastEpisodeFromDate="+lastEpisodeFromDate+"&lastEpisodeToDate="+lastEpisodeToDate,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{
												    "bUseRendered": false,
												    "fnRender" : function ( oObj ) {
														count++;
														//alert("count"+count); 
														j= j+1;
													return '<input type="checkbox" id='+"checkId"+ j +'  value='+oObj.aData[8]+' onclick="accepted(value,checked);"> ';
												 },
												   sClass: 'center', 
												    "aTargets": [ 0 ],
													},
													 { "sName": "patId" },
													{ "sName": "patName"},
													{ "sName": "caseSheetId"},
													{ "sName": "lastEpisodeId"},
													{ "sName": "lastEpisodeDate"},
													{ "sName": "location"},
													{ "sName": "fileStatus"},
												]
							});
							
			}
			
		$('#search').live('click', function (event) {
			$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			var formStatus = $('#searchForm').validationEngine('validate');
		
			if(formStatus) {
				searchFileTracking();
									document.getElementById('searchFileCreationTbl').style.display = "table";
									document.getElementById('searchFileCreationTbl').style.width = "100%";

			}
		});
			function toDateValidate(){
				$('#toDate').addClass("input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker");
				$('#toDate').removeClass("input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker");
			}
			function fromDateValidate(){
				$('#fromDate').addClass("input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker");
				$('#fromDate').removeClass("input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker");
			}
			function toDateValidateEpi(){
				$('#lastEpisodeToDate').addClass("input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker");
				$('#lastEpisodeToDate').removeClass("input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker");
			}
			function fromDateValidateEpi(){
				$('#lastEpisodeFromDate').addClass("input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker");
				$('#lastEpisodeFromDate').removeClass("input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker");
			}
			function checkAll(){
				var tbllen 		= 	count;
				var val= "";
				if(document.getElementById('labcheckAll').checked) {
					for (i=j;i<=tbllen;i--){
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
					<h3>File Transfer/Request File</h3></div>
				<form id="searchForm" name="searchForm" action="fileTransferOrRequestAction.do" method="get">
					<table width="100%" border="0">
						<tr>	<td>Last Episode From Date</td>
								<td>
							       <input type="text" id="lastEpisodeFromDate" name="lastEpisodeFromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker" />
								</td>
								<td>Last Episode To Date</td>
								<td>
							       <input type="text" id="lastEpisodeToDate" name="lastEpisodeToDate" style="background-color: #ECF6C3;" class="input_field_medium validate[custom[custdate],future1[#lastEpisodeFromDate],past[now]] text-input datepicker"  />
								</td>
						</tr>
						<tr>
									<td>File Created From Date</td>
									<td><input type="text" id="fromDate" readOnly  name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker" /></td>
									<td>File Created To Date</td>
									<td><input type="text" id="toDate" readOnly  name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[optional,custom[custdate],future1[#fromDate],past[now]] text-input datepicker" /></td>
								<td>Patient ID</td>
								<td>
							       <input type="text" id="patientVal" name="patientVal" style="background-color: #ECF6C3;" />
								</td>
								
							    <td>Patient Name</td>
								<td>
							       <input type="text" id="patientNam" name="patientNam" style="background-color: #ECF6C3;" class="input_field_medium validate[optional]" />
								</td>
								</tr>
								<tr>
								<td>Location<span class="mandatory">*</span></td>
								<td>  <select type="text" name="locationID" id="locationID" style="background-color: #ECF6C3;" class="input_field_mdropdown validate[required]" required >
									<option value=''>Select</option>
									<option value='1002'>JIMS College</option>
									<option value='1003'>JIMS Hospital</option>
								</select>
							    </td>
								<td>Last Episode ID</td>
								<td>
							       <input type="text" id="lastEpisodeId" name="lastEpisodeId" style="background-color: #ECF6C3;" class="input_field_medium validate[optional]" />
								</td>
								<td>Last Episode Date</td>
								<td>
							       <input type="text" id="lastEpisodeDate" name="lastEpisodeDate" style="background-color: #ECF6C3;" class="input_field_medium validate[optional]" />
								</td>
								 <td>Case Sheet Id</td>
								<td>
							       <input type="text" id="caseSheetVal" name="caseSheetVal" style="background-color: #ECF6C3;" class="input_field_medium validate[optional]" />
								</td>
								</tr><tr>
								<th>Check All<input type="checkbox"  name="labcheckAll" id="labcheckAll" onclick="checkAll();"/></th>
								<td align="right"><input type="button" id="search" name="search" value="Search" /></td>
								<td align="right"><input type="Reset" id="reset" name="reset" value="Reset" /></td>
								<td align="right">
									<input type="button" name="prints" id="prints" value="Export to Excel" onclick="tableToExcel('searchFileCreationTbl', 'patient Registration Report');"> 
								</td>
						 </tr>
					</table>	
					<div id="demo_jui">
							<table id="searchFileCreationTbl"  name="searchFileCreationTbl" style="display:none;" class="display">
								<thead>
									<tr>
										<th width="1%">Check</th>
										<th width="100%">Patient ID</th>
										<th width="25%">Patient Name</th>
										<th width="25%">Case Sheet ID</th>
										<th width="25%">Last Episode ID</th>
										<th width="25%">Last Episode Date</th>
										<th width="25%">Location</th>
										<th width="25%">File Status</th>
									</tr>
								</thead>
																
							</table>
					</div>
					
					<div>
					<table id="transferTbl" class="display">
					<thead>
					<tr><td>Selected as</td></tr>
					<tr>
					<td>
					<select name="fileStatus" id="fileStatus" class="input_field_mdropdown validate[optional]">	
											<option  value="">Select</option>
											<option  value="fileTransfer">File Transfer</option>
											<option  value="fileRequest">File Request</option>
					</select>	
					<input type='button' id='saveContinue' name='saveContinue' value='Save & Continue' onclick='setMed(document.getElementById("fileStatus").value,document.getElementById("locationID").value)'>
					</td>
					</tr>
					</thead>
					</table>
					</div>
					<table id="transferConfirmTbl"  class="display" style="display:none;">
					<tr id='filetransferGrid'>
					<tr>
						<td>Current Location  <input type="text" id="currentLocationCon" name="currentLocationCon" class="input_field_medium validate[required]" readOnly /></td>
						<td align="left" width="75%">To Location&nbsp;&nbsp;&nbsp;&nbsp;<input type="text" id="toLocationCon" name="toLocationCon" class="input_field_medium validate[required]" readOnly /></td>
								
					</tr>
					<tr>
					<td align="left">Transfer By  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
					<%
				            HttpSession userses		=	request.getSession(false);
				            UserProfilesTbl user	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
				            if(user != null) {
					               username 			=	user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName();
				        }%>
					     <input type="text" id="transferByCon" name="transferByCon" class="input_field_medium[required]" readonly="true" value='<%=username%>' />
					   </td>
								
					<td align="left">Requested By <input type="text" id="requestedBy" name="requestedBy" class="input_field_medium validate[required]" />
								</td>	
					</tr>
					<td>Transfer Date &nbsp;&nbsp;&nbsp;&nbsp;<input type="text" id="transferDateCon" name="transferDateCon"  class="input_field_medium validate[required]" readOnly value='<%=sdf.format(resultdate)%>' />
					</td>
					</tr>
					<th class="tblFooters" align="left" colspan="2">
                                <br></br>
								<input type="submit" id="confirm" name="confirm" value="Confirm" onclick="set('saveConfirm');" />
					</th>
					</table>
					<table id="transferRequestTbl"  class="display" style="display:none;">
					<tr id='filerequestGrid'>
					<tr>
						<td>Current Location  <input type="text" id="currentLocationReq" name="currentLocationReq" class="input_field_medium validate[required]" readOnly /></td>
						<td align="left" width="75%">To Location&nbsp;&nbsp;&nbsp;&nbsp;<input type="text" id="toLocationReq" name="toLocationReq" class="input_field_medium validate[required]" readOnly /></td>
								
					</tr>
					<tr>
					<td align="left">Raised By  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%		
				         
				            HttpSession userses1		=	request.getSession(false);
				            UserProfilesTbl user1	=	(UserProfilesTbl)userses1.getAttribute("LoginDetails");
				            if(user1 != null) {
					               username 			=	user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName();
				        }%>
					     <input type="text" id="raisedByReq" name="raisedByReq" class="input_field_medium[required]" readonly="true" value='<%=username%>'/>
					   </td>
								
					<td align="left">Requested To <input type="text" id="requestedTo" name="requestedTo" class="input_field_medium validate[required]" disabled />
								</td>		
					</tr>
					<td>Raised Date &nbsp;&nbsp;&nbsp;&nbsp;<input type="text" id="raisedDateReq" name="raisedDateReq"  class="input_field_medium validate[required]" readOnly value='<%=sdf.format(resultdate)%>' />
								</td>
					</tr>
					
					<th class="tblFooters" align="left" colspan="2">
                                <br></br>
								<input type="submit" id="confirm" name="confirm" value="Confirm" onclick="set('saveConfirm');" />
					</th>
					</table>
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="testValues" name="testValues"/>
					</form>
				</div>
				</div>
				
</body>
</html>