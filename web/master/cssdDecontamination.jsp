<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@page import="com.cgsl.neura.bean.CssdRequestDetailsTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>


<% Utility util = Utility.getInstance(); 
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdf1=new SimpleDateFormat("HH:mm");
	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<CssdRequestDetailsTbl> sendList = null;
							%>
	<head>
	<style>
		html, body {
  overflow-y: auto;
}
</style>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">		
		<script src="autocompleteManager/cgslJquery.js"></script>
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script>
			<%
				TokenProcessor tp		=	TokenProcessor.getInstance();
				tp.saveToken(request);
			%>
			function loadValues() {
				<% 	long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					String currentDate					=	sdf.format(resultdate);	
					String currentDate1					=	sdf1.format(resultdate);	
					String startTime		= null;	
					String endTime		= null;	
					if(request.getAttribute("requestFrom") != null && !request.getAttribute("requestFrom").equals("")) {
						String reqFrom 	=	(String) request.getAttribute("requestFrom");  %>
						document.getElementById("requestFrom").value		=	'<%=reqFrom%>';
				<%	}
				if(request.getAttribute("itemBean") != null && !request.getAttribute("itemBean").equals("")) {
					sendList = (ArrayList<CssdRequestDetailsTbl>)request.getAttribute("itemBean");
					for(CssdRequestDetailsTbl sendTbl:sendList){
							if(sendTbl.getMasterSetTbl()!=null){ 
								System.out.println("raj1"+sendTbl.getMasterSetTbl().getSetId());%>
								document.getElementById("setId").value		=	'<%=sendTbl.getMasterSetTbl().getSetId()%>';
								document.getElementById("setId").readOnly   = true;
						<%  }if(sendTbl.getMasterSetTbl()!=null){ %>
								document.getElementById("setCode").value	=	'<%=sendTbl.getMasterSetTbl().getSetCode()%>';
								document.getElementById("setCode").readOnly = true;
						<%  }if(sendTbl.getMasterSetTbl()!=null){ %>
								document.getElementById("setName").value	=	'<%=sendTbl.getMasterSetTbl().getSetDesc()%>';
								document.getElementById("setName").readOnly   = true;
						<% 	}if(sendTbl.getMasterNursingStationTbl()!=null){ %>
								$("#departmentName option[value='<%=sendTbl.getMasterNursingStationTbl().getNursingStationId()%>']").attr("selected",true);
								$("#departmentName option[value!='<%=sendTbl.getMasterNursingStationTbl().getNursingStationId()%>']").attr("disabled","disabled");
						<%	}if(sendTbl.getIssuedQty()!=null){%>
								document.getElementById("quantity").value	=	'<%=sendTbl.getIssuedQty()%>';
								document.getElementById("quantity").readOnly   = true;
						<%	}if(sendTbl.getRecievedComments()!=null){%>
								document.getElementById("note").value	=	'<%=sendTbl.getRecievedComments()%>';
								document.getElementById("note").readOnly   = true;
						<%	}if(sendTbl.getRecievedBy()!=null){%>
								document.getElementById("receivedBy").value	=	'<%=sendTbl.getRecievedBy()%>';
								document.getElementById("receivedBy").readOnly   = true;
						<%	}if(user!=null && user.getEmpDetailsTbl()!=null){ %>
								document.getElementById("loginBy").value		=	'<%=user.getEmpDetailsTbl().getFirstName()%>';
								document.getElementById("loginBy").readOnly   = true;
						 <%	}if(sendTbl.getRequestId()!=null){%>
								document.getElementById("requestId").value	=	'<%=sendTbl.getRequestId()%>';       
						<%  }
					}
				}%>
		    }
			$(function() {
					$("#startTime").timepicker();
					$("#endTime").timepicker({
							onSelect: function(dateText,inst){
								console.log("dateText = "+dateText+"   inst : "+inst);
								var startTime = $('#startTime').val();
							calculateTime();
							}
						});
				});
				function calculateTime1() {
					var currentTime1 = $('#currenttime1').val();
					var startTime = $('#startTime').val();
					var currentTimeArray = currentTime1.split(":");
					var currentInputHrs = parseInt(currentTimeArray[0]);
					var currentInputMins = parseInt(currentTimeArray[1]);
					var startTimeArray = startTime.split(":");
					var startInputHrs = parseInt(startTimeArray[0]);
					var startInputMins = parseInt(startTimeArray[1]);
					var currentMin = currentInputHrs*60 + currentInputMins;
					var startMin = startInputHrs*60 + startInputMins;
					var result;
					  if (startMin < currentMin) {
						  jQuery.blockUI({ 
								theme:     true, 
								message:  'StartTime should not be Lessthan CurrentTime', 
								timeout:   2000 
							});
							 document.getElementById("save").disabled=true;
						} else {
							 document.getElementById("save").disabled=false;
						 result = startMin - currentMin;
						}
					var minutesElapsed = result % 60;
					var hoursElapsed = (result - minutesElapsed) / 60;
					var elapsedTime = hoursElapsed + ":" + (minutesElapsed < 10 ? '0'+minutesElapsed : minutesElapsed)
						console.log(elapsedTime);
						if(elapsedTime === "0:00"  )
						{
							jQuery.blockUI({ 
								theme:     true, 
								message:  'Currenttime and StartTime should not be same', 
								timeout:   2000 
							});
							$("#startTime").val("");
						} 
				}
				function calculateTime() {
					var startTime = $('#startTime').val();
					var endTime = $('#endTime').val();
					var startTimeArray = startTime.split(":");
					var startInputHrs = parseInt(startTimeArray[0]);
					var startInputMins = parseInt(startTimeArray[1]);
					var endTimeArray = endTime.split(":");
					var endInputHrs = parseInt(endTimeArray[0]);
					var endInputMins = parseInt(endTimeArray[1]);
					var startMin = startInputHrs*60 + startInputMins;
					var endMin = endInputHrs*60 + endInputMins;
					var result;
						if (endMin < startMin) {
							  jQuery.blockUI({ 
									theme:     true, 
									message:  'EndTime should not be Lessthan StartTime', 
									timeout:   2000 
								});
								 document.getElementById("save").disabled=true;
						} else {
							 document.getElementById("save").disabled=false;
							 result = endMin - startMin;
						}

					var minutesElapsed = result % 60;
					var hoursElapsed = (result - minutesElapsed) / 60;
					var elapsedTime = hoursElapsed + ":" + (minutesElapsed < 10 ? '0'+minutesElapsed : minutesElapsed)
						console.log(elapsedTime);
						if(elapsedTime === "0:00"  )
						{
							jQuery.blockUI({ 
								theme:     true, 
								message:  'Start time and EndTime should not be same', 
								timeout:   2000 
							});
							$("#endTime").val("");
						} 
				}
			
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Send Set CSSD', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
				$('#comments').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96, 124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});

$("#save").click(function(){
	document.getElementById("save").style.pointerEvents = "none";
						 setTimeout(function () {          
                         document.getElementById("save").style.pointerEvents = "unset";
						}, 2000);
});


			});
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#setName" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchCssdMaterials",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 350
						});					
						},		
					select: function( event, ui ) {
						$(" #setId ").val( ui.item.id );
						$(" #setName ").val( ui.item.name );
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("setName").value='';
							document.getElementById("setId").value='';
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
					.append( "<a>" + item.id + "-" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			$(function () {
				$("#add").click(function() {
				 if(document.getElementById("setId").value==""){
					 jQuery.blockUI({ 
							theme:     true, 
							title:    'Request Cssd', 
							message:  "Please Select SetId", 
							timeout:   2000 
							});
						return false;
					 }		
					if(document.getElementById("setId").value !="") {
						var setId	=	document.getElementById("setId").value;
						var oTable1 = $("#cssdMaterialTbl").dataTable();
						oTable1.fnDestroy();
						oTable		=	$("#cssdMaterialTbl").dataTable({
													"bServerSide": true,
													"sAjaxSource": "cssdWlAction.do?dispatch=searchCssdMaterials&setId="+setId,
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{	"sName":"Sno"},
																	{	"sName":"Details"},
																	{  "sName": "Reference" },
																	{  "sName": "quantity" }
												
																]
													
										} );
						
					}
				});
			});
			function set(target){
				document.saveForm.dispatch.value=target;
				$('#saveForm').trigger('submit');				
			}
			
			
			
		</script>		
	</head>
	<body>	
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Decontamination zone</h3> 
				</div>
				<form id="saveForm" name="saveForm" action="cssdWlAction.do" method="post" >
					<table width="100%" border="0">
						<td colspan="2"> 
							<table width="100%" border="0">
								<tr>
									<td  width="25%" align="right">Set Name </td>
									<td  width="25%" ><input type="text" id="setName" name="setName" style="text-transform:capitalize;"  class="input_field_medium validate[required,,maxSize[40]]" maxlength="40" /> 
									<input type="button" name="add" id="add" value="Fetch"></td>
									<td width="25%" align="right">Rejected by</td>
									<td  width="25%" ><input type="text" id="receivedBy" name="receivedBy"  style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[40]]"  maxlength="40" /> </td>
								</tr>
								<tr>
									<td  width="25%" align="right">Set Code </td>
									<td  width="25%"> <input type="hidden" id="setId" name="setId" style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[40]]" maxlength="40"/><input type="text" id="setCode" name="setCode" style="text-transform:capitalize;" /> </td>
									<td  width="25%" align="right">Operated Date & Time </td>
									<td  width="25%" ><input type="text" id="time" name="time" value="<%=currentDate%>" class="input_field_medium validate[optional,maxSize[40]]" maxlength="40" readOnly /> </td>
									<td  width="25%" align=right style="display:none;">Timer  </td>
									<td  width="25%" style="display:none;"><span id="stopwatch">00:00:00</span> </td>
									
								</tr>
								<tr>
									<td   align="right">Quantity</td>
									<td  width="25%" ><input type="text" id="quantity" name="quantity"  style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[40]]" maxlength="40" /></td>
									<td  width="25%" align="right">Operated by </td>
									<td  width="25%" ><input type="text" id="loginBy" name="loginBy"  style="text-transform:capitalize;" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" maxlength="40" /></td>
								</tr>
								<tr> 
									<td width="25%" align="right">Comments</td>
									<td width="25%" ><textarea id="comments" name="comments" cols="17" rows="3"  style="text-transform:capitalize;" class="input_field_medium validate[optional]"></textarea> </td>								
									<td width="25%" align="right">Note</td>
									<td  width="25%"> <textarea id="note" name="note" cols="17" rows="3" style="text-transform:capitalize;" class="input_field_medium validate[optional]"  readOnly></textarea> </td>
									
								</tr>
								<tr>
									<td></td>
									<td></td>
									<td width="25%" align="right">Machine <span class="mandatory">*</span></td>
									<td  width="25%" >
										<select name="machine" id="machine" class="input_field_mdropdown validate[required]" >	
											<option  value="">Select</option>
											<option  value="ultraSonic1">UltraSonic1</option>
											<option  value="ultraSonic2">UltraSonic2</option>
											<option  value="washerDisinfector1">Washer Disinfector1</option>
											<option  value="washerDisinfector2">Washer Disinfector2</option>
												
										</select>									
								</td>
									
								</tr>
								<tr>
									<td></td>
									<td></td>
									<td width="25%" align="right">Solutions <span class="mandatory">*</span></td>
									<td  width="25%" >
										<select id="solution" name="solution" class="input_field_mdropdown validate[required]" >	
											<option  value="">Select</option>
											<option  value="solutions1">Solution1</option>
											<option  value="solutions2">Solution2</option>
										</select>									
									</td>
								</tr>
								<tr>
									<td></td>
									<td></td>
									<td width="25%" align="right">Cleaning Process<span class="mandatory">*</span></td>
									<td  width="25%" >
										<select name="cleaningprocess" id="cleaningprocess" class="input_field_mdropdown validate[required]" >	
											<option  value="">Select</option>
												<% 		try {
															Hashtable ht		= 	util.getMasterCleaning();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																String  id			=   "";
																String desc			=	"";
																for(int i=0;i<listOfIds.size();i++) {
																	id 				= listOfIds.get(i).toString();
																	desc 			= 	ht.get(id).toString();%>
																	<option value="<%=id%>" > <%=desc%></option>			 
												<%				}
														}catch(Exception ex) {
															ex.printStackTrace();
														} 	%>
										</select>									
									</td>
								</tr>
								<tr>
									<td></td>
									<td></td>
									<td align="right" >Start Time </td>
									<td><input type="text" id="startTime" readonly name="startTime" style="text-transform:capitalize;"   onChange="calculateTime1();"  /></td>
								</tr>	
								<tr>
									<td></td>
									<td></td>
									<td align="right" >End Time </td>
									<td><input type="text" id="endTime" name="endTime" style="text-transform:capitalize;"  readonly /></td>
								</tr>
								 <tr height="auto">
						            <td colspan="2" valign="top">
						            	<table id="cssdMaterialTbl" width="100%">
											<thead>
												<tr class="hder" >
												  <th>Sno</th>
												  <th>Details</th>
												  <th>Reference</th>
												  <th>Quantity</th>
												</tr>
											</thead>
											<input name="matTblLength" id="matTblLength" type="hidden" value="0" />
										</table>
									</td>
								</tr>		
							</table>
						</td>
					</table>
					<br><br><br>
					<table width="100%">
						<tr>
							<th class="tblFooters" align="right" colSpan="4">
									&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
								<input type="submit" name="save" id="save" value="Save" onClick="set('decontaminationSave');">
								<!--  <input id="reset" type="reset" onclick="$('#saveForm').validationEngine('hideAll');" value="Reset" name="reset">-->
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="requestFrom" id="requestFrom"/> 	
								<input type="hidden" name="setId" id="setId"/>
								<input type="hidden" name="setName" id="setName"/>
								<input type="hidden" name="quantity" id="quantity"/>
								<input type="hidden" name="loginBy" id="loginBy"/>
								<input type="hidden" name="requestId" id="requestId"/>
								<input type="hidden" name="comments" id="comments"/>
								<input type="hidden" name="currenttime1" id="currenttime1" value="<%=currentDate1%>"/>
								<input type="hidden" name="decontId" id="decontId"/>
							</th>
						</tr>
					</table>
				</form>	
			</div>
		</div>		
	</body>