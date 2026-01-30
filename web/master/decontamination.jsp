<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.CssdSendSetDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.DecontaminationZoneTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterFromStoreTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>

<%	Utility util = Utility.getInstance();
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdf1=new SimpleDateFormat("HH:mm");
	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	ArrayList<CssdSendSetDetailsTbl> decontaminationList = new ArrayList<CssdSendSetDetailsTbl>();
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
			<%	TokenProcessor tp		=	TokenProcessor.getInstance();
				tp.saveToken(request);%>
				function loadValues() {
					<% long serverTime 					=	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 			=	new java.util.Date(serverTime);
						String currentDate					=	sdf.format(resultdate);	
						String currentDate1					=	sdf1.format(resultdate);
						String startTime		= null;	
						String endTime		= null;	
						if(request.getAttribute("decontaminationList") != null && !request.getAttribute("decontaminationList").equals("")) {
								decontaminationList = (ArrayList<CssdSendSetDetailsTbl>)request.getAttribute("decontaminationList");
								String setId	=	"";
								String departmentDesc	=	"";
								if(user!=null && user.getEmpDetailsTbl()!=null){ %>
									document.getElementById("loginBy").value		=	'<%=user.getEmpDetailsTbl().getFirstName()%>';
									document.getElementById("loginBy").readOnly = true;
							<%	}	
							for(CssdSendSetDetailsTbl decontaminationBean:decontaminationList){
									if(decontaminationBean.getSendSetId()!=null){ %>
										document.getElementById("sendsetId").value		=	'<%=decontaminationBean.getSendSetId()%>';
										document.getElementById("sendsetId").readOnly = true;
								<%  }if(decontaminationBean.getMasterSetTbl()!=null){ %>
										document.getElementById("setName").value	=	'<%=decontaminationBean.getMasterSetTbl().getSetDesc()%>';
										document.getElementById("setName").readOnly = true;
								<%  }if(decontaminationBean.getRequestQty()!=null){ %>
										document.getElementById("quantity").value	=	'<%=decontaminationBean.getRequestQty()%>';
										document.getElementById("quantity").readOnly = true;
								<%  }if(decontaminationBean.getComments()!=null){ %>
										document.getElementById("note").value	=	'<%=decontaminationBean.getComments()%>';
										document.getElementById("note").readOnly = true;
								<%  }if(decontaminationBean.getSentBy()!=null){ %>
										document.getElementById("sentBy").value	=	'<%=decontaminationBean.getSentBy()%>';	
										document.getElementById("sentBy").readOnly = true;
								<%  }if(currentDate!=null){ %>
										document.getElementById("currenttime").value	=	'<%=currentDate%>';	
											document.getElementById("currenttime").readOnly = true;
								<%  }if(decontaminationBean.getMasterSetTbl()!=null && decontaminationBean.getMasterSetTbl().getSetId()!=null){ %>
										document.getElementById("setId").value	=	'<%=decontaminationBean.getMasterSetTbl().getSetId()%>';
										document.getElementById("setId").readOnly = true;
								<%  }if(decontaminationBean.getMasterSetTbl()!=null){ %>
										document.getElementById("setCode").value	=	'<%=decontaminationBean.getMasterSetTbl().getSetCode()%>';
										document.getElementById("setCode").readOnly = true;
								<%  }if(decontaminationBean!=null){ %>
										document.getElementById("batchNo").value	=	'<%=decontaminationBean.getBatchNo()%>';
										document.getElementById("batchNo").readOnly = true;
								<%	}
							}%>
					<%	}
						if(request.getAttribute("requestFrom") != null && !request.getAttribute("requestFrom").equals("")) {
							String reqFrom 	=	(String) request.getAttribute("requestFrom");  %>
							document.getElementById("requestFrom").value		=	'<%=reqFrom%>';
							document.getElementById("note").value = "";
							document.getElementById("note").disabled = true;
							//document.getElementById("notesCell").style.display = "none";
							//document.getElementById("notesLbl").style.display = "none";
					<%	}%>
						
				}
				$(document).ready(function(){
					$("#saveForm").validationEngine();
					<%	if(request.getAttribute("status") != null) {
							String status 	=	(String) request.getAttribute("status");  %>
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Deconatmination', 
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
				$(function () {
				$("#add").click(function() {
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
							<table width="100%">
								<tbody>
									<tr align="left">
									</tr>
								</tbody>
							</table>    
							<table width="100%">
								<tr >
									<td width="50%" align="right">
										<span class="mandatory"></span>
									</td>
									
								</tr>  
							</table>
							<table width="100%" border="0">
								
								<tr>
									<td  width="25%" align="right">Set Name </td>
									<td  width="25%" ><input type="text" id="setName" name="setName" style="text-transform:capitalize;"  /> 
									<input type="button" name="add" id="add" value="Fetch"></td>
									<td></td>
									<td width="25%" align="right">Sent by</td>
									<td  width="25%" ><input type="text" id="sentBy" name="sentBy"  /> </td>
													
								</tr>
								<tr>
									<td  width="25%" align="right">Set Code </td>
									<td  width="25%"> <input type="hidden" id="setId" name="setId" style="text-transform:capitalize;" /><input type="text" id="setCode" name="setCode" style="text-transform:capitalize;" /> </td>
									<td></td>
									<td  width="25%" align="right">Operated Date & Time </td>
									<td  width="25%" ><input type="text" id="currenttime" name="currenttime" /></td>
									
								</tr>
								<tr>
									<td   align="right">Quantity</td>
									<td  width="25%" ><input type="text" id="quantity" name="quantity"  style="text-transform:capitalize;"  /></td>
									<td></td>
									<td  width="25%" align="right">Operated by </td>
									<td  width="25%" ><input type="text" id="loginBy" name="loginBy"   /></td>
										
								</tr>
						</td>
								<tr> 
									<td width="25%" align="right">Comments<span class="mandatory">*</span></td>
									<td width="25%" ><textarea  id="comments" name="comments"  cols="17" rows="3" class="input_field_medium validate[required]" ></textarea> </td>
									<td></td>
									<td id="notesLbl" width="25%" align="right">Note</td>
									<td id="notesCell" width="25%"> <textarea id="note" name="note" cols="17" rows="3"  style="text-transform:capitalize;" readOnly></textarea> </td>	
								</tr>
								<tr>
									<td></td>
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
																	}
																 catch(Exception ex) {
																	ex.printStackTrace();
																} 	%>
												</select>									
										</td>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td align="right" >Start Time </td>
										<td><input type="text" id="startTime" readonly name="startTime" style="text-transform:capitalize;"   onChange="calculateTime1();"  /></td>
									</tr>	
								</tr>	
								<tr>
									<td></td>
									<td></td>
									<td></td>
									<td align="right" >End Time </td>
									<td><input type="text" id="endTime" name="endTime" style="text-transform:capitalize;" readonly /></td>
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
										</table>
									</td>
								</tr>
							</table>
							<table width="100%">
						<tr>
							<th class="tblFooters" align="right" colSpan="4">
							&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
								<input type="hidden" name="sendsetId" id="sendsetId"/> 	
								<input type="hidden" name="batchNo" id="batchNo"/> 	
								<input type="hidden" name="requestFrom" id="requestFrom"/> 	
								<!-- <input id="reset" type="reset" onclick="$('#saveForm').validationEngine('hideAll');" value="Reset" name="reset">-->
								<input type="submit" name="save" id="save" value="Save" onClick="set('saveDecontaminationSet');">
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="currenttime1" id="currenttime1" value="<%=currentDate1%>"/>
								<input type="hidden" name="decontId" id="decontId"/>
							</th>
						</tr>
					</table>
					</table>
						
					
				</form>	
			</div>	
		</div>
		<style>
		html, body {
  overflow-y: auto;
}
</style>
	</body>