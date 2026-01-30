<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.InspectionAssemblyZoneTbl"%>
<%@ page import="com.cgsl.neura.bean.ProcessingAutoclaveTbl"%>
<%@ page import="com.cgsl.neura.bean.CssdRequestDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="com.cgsl.neura.master.CssdWLDBAction"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.text.SimpleDateFormat"%>

<% Utility util = Utility.getInstance(); 
	CssdWLDBAction cssd = new CssdWLDBAction();
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdf2=new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	InspectionAssemblyZoneTbl inspectionBean1 = new InspectionAssemblyZoneTbl();
	ProcessingAutoclaveTbl autoClaveBean1 = new ProcessingAutoclaveTbl();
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
<style>
			#linkColor{
				color:#6A5ACD;
			}
		</style>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script>
			
			<%	TokenProcessor tp		=	TokenProcessor.getInstance();
				tp.saveToken(request);%>
			function loadValues() {
					<% long serverTime 					=	System.currentTimeMillis(); // Get current server time.
						java.util.Date resultdate 			=	new java.util.Date(serverTime);
						String curDate						=sdf2.format(resultdate);
						ProcessingAutoclaveTbl autoClave = cssd.getRecentAutoClaveDetails(curDate);
						
						String getRecentCycleNo = cssd.getRecentCycleNo(curDate);
						String getLoadNo = cssd.getLoadNo(curDate);
						if(autoClave!=null){
							if(autoClave.getBowieTickTest()!=null && autoClave.getBowieTickTest().equals("Pass")){%>
								document.getElementById('checkMultiple').disabled=false;
								document.getElementById('checkMultipleRow').style.display="table-row";
								document.getElementById('passRow').style.display="table-row";
								document.getElementById('passAndFailRow').style.display="none";
								document.getElementById('isPass1Row').style.display="none";
								document.getElementById('isPass2Row').style.display="none";
								document.getElementById('isPass3Row').style.display="none";
						<%	}else{%>
								document.getElementById('isPass1Row').style.display="table-row";
								document.getElementById('isPass2Row').style.display="table-row";
								document.getElementById('isPass3Row').style.display="table-row";
								document.getElementById('checkMultiple').disabled=true;
								document.getElementById('checkMultipleRow').style.display="none";
								document.getElementById('passRow').style.display="none";
								document.getElementById('passAndFailRow').style.display="none";
								document.getElementById('isPass1').disabled=false;
						<%	if(autoClave.getIsPass1()==1){%>
									document.getElementById('isPass1').checked=true;
									document.getElementById('isPass1').disabled=true;
									document.getElementById('isPass2').disabled=false;
									document.getElementById('isPass3').disabled=true;
							<%	}if(autoClave.getIsPass2()==1){%>
									document.getElementById('isPass2').checked=true;
									document.getElementById('isPass2').disabled=true;
									document.getElementById('isPass1').checked=true;
									document.getElementById('isPass1').disabled=true;
									document.getElementById('isPass3').disabled=false;
							<%	}if(autoClave.getIsPass3()==1){%>
									document.getElementById('isPass3').checked=true;
									document.getElementById('isPass3').disabled=true;
									document.getElementById('isPass1Row').style.display="none";
									document.getElementById('isPass2Row').style.display="none";
									document.getElementById('isPass3Row').style.display="none";
									document.getElementById('checkMultiple').disabled=false;
									document.getElementById('checkMultipleRow').style.display="table-row";
								
							<%	}
							}if(getRecentCycleNo!=null){
								int cyclNo = Integer.parseInt(getRecentCycleNo);
								int cycleNumber1 = cyclNo+1;
								for(int i=1 ;i<=10 ; i++){
									if(cycleNumber1==i || cyclNo==i){%>
										$("#cycleNo option[value='<%=i%>']").attr("disabled",false);
										$("#cycleNo option[value='<%=cyclNo%>']").attr("selected",true);
										//$("#cycleNo option[value>'<%=autoClaveBean1.getCycleNo()%>']").attr("disabled","disabled");
								<%	}else{%>
										$("#cycleNo option[value='<%=i%>']").attr("disabled","disabled");
										//$("#cycleNo option[value>'<%=autoClaveBean1.getCycleNo()%>']").attr("disabled","disabled");
								<%	}
								}
							}else{
								int cyclNo = 0;
								int cycleNumber1 = cyclNo+1;
								for(int i=1 ;i<=10 ; i++){
									if(cycleNumber1==i || cyclNo==i){%>
										$("#cycleNo option[value='<%=i%>']").attr("disabled",false);
										$("#cycleNo option[value='<%=cyclNo%>']").attr("selected",true);
										//$("#cycleNo option[value>'<%=autoClaveBean1.getCycleNo()%>']").attr("disabled","disabled");
								<%	}else{%>
										$("#cycleNo option[value='<%=i%>']").attr("disabled","disabled");
										//$("#cycleNo option[value>'<%=autoClaveBean1.getCycleNo()%>']").attr("disabled","disabled");
								<%	}
								}
							}
						
						}else{%>
							document.getElementById('checkMultiple').disabled=true;
							document.getElementById('checkMultipleBtn').style.display="table-cell";
							//document.getElementById('checkMultipleRow').style.display="none";
							document.getElementById('passAndFailRow').style.display="table-row";
						<%	int cyclNo = 0;
							int cycleNumber1 = cyclNo+1;
							for(int i=1 ;i<=10 ; i++){
								if(cycleNumber1==i || cyclNo==i){%>
									$("#cycleNo option[value='<%=i%>']").attr("disabled",false);
									$("#cycleNo option[value='<%=cyclNo%>']").attr("selected",true);
							<%	}else{%>
									$("#cycleNo option[value='<%=i%>']").attr("disabled","disabled");
							<%	}
							}
							
						}
						if(autoClave!=null){
							if(autoClave.getBmsPcd()!=null && autoClave.getBmsPcd().equalsIgnoreCase("Pass2")){%>
								document.getElementById('loadNoRow').style.display="table-row";
						<%	}else{%>
								document.getElementById('loadNoRow').style.display="none";
						<%	}if(getLoadNo!=null && !getLoadNo.equals("")){
								int ldNo = Integer.parseInt(getLoadNo);
								int loadNo1 = ldNo+1;
								for(int i=1 ;i<=15 ; i++){
									if(loadNo1==i || ldNo==i){%>
										$("#loadNo option[value='<%=i%>']").attr("disabled",false);
										$("#loadNo option[value='<%=ldNo%>']").attr("selected",true);
										//$("#cycleNo option[value>'<%=autoClaveBean1.getCycleNo()%>']").attr("disabled","disabled");
								<%	}else{%>
										$("#loadNo option[value='<%=i%>']").attr("disabled","disabled");
										//$("#loadNo option[value>'<%=autoClaveBean1.getCycleNo()%>']").attr("disabled","disabled");
								<%	}
								}
							}else{
								int ldNo = 0;
								int loadNo1 = ldNo+1;
								for(int i=1 ;i<=15 ; i++){
									if(loadNo1==i || ldNo==i){%>
										$("#loadNo option[value='<%=i%>']").attr("disabled",false);
										$("#loadNo option[value='<%=ldNo%>']").attr("selected",true);
										//$("#cycleNo option[value>'<%=autoClaveBean1.getCycleNo()%>']").attr("disabled","disabled");
								<%	}else{%>
										$("#loadNo option[value='<%=i%>']").attr("disabled","disabled");
										//$("#cycleNo option[value>'<%=autoClaveBean1.getCycleNo()%>']").attr("disabled","disabled");
								<%	}
								}
							}
						}else{%>
						<%	int ldNo = 0;
							int loadNo1 = ldNo+1;
							for(int i=1 ;i<=15 ; i++){
								if(loadNo1==i || ldNo==i){%>
									$("#loadNo option[value='<%=i%>']").attr("disabled",false);
									$("#loadNo option[value='<%=ldNo%>']").attr("selected",true);
							<%	}else{%>
									$("#loadNo option[value='<%=i%>']").attr("disabled","disabled");
							<%	}
							}
							
						}
						String currentDate					=	sdf.format(resultdate);	
						if(request.getAttribute("autoclaveBean1") != null && !request.getAttribute("autoclaveBean1").equals("")) {
							autoClaveBean1 = (ProcessingAutoclaveTbl)request.getAttribute("autoclaveBean1");
							if(user!=null && user.getEmpDetailsTbl()!=null){ %>
								document.getElementById("loginBy").value		=	'<%=user.getEmpDetailsTbl().getFirstName()%>';
								document.getElementById("loginBy").readOnly = true;
						<%	}if(autoClaveBean1.getAutoId()!=null){%>
								document.getElementById("autoClaveId").value		=	'<%=autoClaveBean1.getAutoId()%>';
						<%	}if(autoClaveBean1.getCssdRequestDetailsTbl()!=null){ %>
								document.getElementById("requestId").value		=	'<%=autoClaveBean1.getCssdRequestDetailsTbl().getRequestId()%>';
								document.getElementById("requestId").readOnly = true;
						<%	}if(autoClaveBean1.getMasterSetTbl()!=null){ %>
								document.getElementById("setId").value		=	'<%=autoClaveBean1.getMasterSetTbl().getSetId()%>';
								document.getElementById("setId").readOnly = true;
						<%	}if(autoClaveBean1.getMasterSetTbl()!=null){ %>
								document.getElementById("setCode").value		=	'<%=autoClaveBean1.getMasterSetTbl().getSetCode()%>';
								document.getElementById("setCode").readOnly = true;
						<%  }if(autoClaveBean1.getMasterSetTbl()!=null){ %>
								document.getElementById("setName").value	=	'<%=autoClaveBean1.getMasterSetTbl().getSetDesc()%>';
								document.getElementById("setName").readOnly = true;
						<%  }if(autoClaveBean1.getQty()!=null){ %>
								document.getElementById("qty").value	=	'<%=autoClaveBean1.getQty()%>';
								document.getElementById("qty").readOnly = true;
						<%  }if(autoClaveBean1.getPerformedBy()!=null){ %>
								document.getElementById("receivedBy").value	=	'<%=autoClaveBean1.getPerformedBy()%>';	
								document.getElementById("receivedBy").readOnly = true;
						<%  }if(currentDate!=null){ %>
								document.getElementById("operatedDate").value	=	'<%=currentDate%>';		
								document.getElementById("operatedDate").readOnly = true;
						<%	}if(autoClaveBean1.getNote()!=null){ %>
								document.getElementById("note").value	=	'<%=autoClaveBean1.getNote()%>';
								document.getElementById("note").readOnly = true;
						<%	}if(autoClaveBean1.getBatchNo()!=null){ 
									String batchNo	=	"";
									batchNo = autoClaveBean1.getBatchNo().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
									var batchNo1 = '<%=batchNo%>';
									/*while(batchNo1.contains('br/>')  || batchNo1.contains('*-*')) {
										batchNo1 = batchNo1.replace('<br/>', '\n');
										batchNo1 = batchNo1.replace('*-*', "'");
									}*/
									while(batchNo1.indexOf('<br/>') != -1) {
										batchNo1 = batchNo1.replace('<br/>', '\n');
													batchNo1 = batchNo1.replace('*-*', "'");
									}
									document.getElementById("batchNo").value = batchNo1;
									document.getElementById("batchNo").readOnly   = true;	
						<%	}if(autoClaveBean1.getComments()!=null){ %>
								document.getElementById("comments").value	=	'<%=autoClaveBean1.getComments()%>';	
								document.getElementById("comments").readOnly = true;	
						<%	}if(autoClaveBean1.getExpiryDate()!=null){ 
								Date d	= autoClaveBean1.getExpiryDate() ;
								SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
								String expDatee=sdf1.format(d);%>
								document.getElementById("expiryDate").value	=	'<%=expDatee%>';
								document.getElementById("expiryDate").readOnly = true;	
						<%	}
						}else if(request.getAttribute("inspectionBean1") != null && !request.getAttribute("inspectionBean1").equals("")){
							inspectionBean1 = (InspectionAssemblyZoneTbl)request.getAttribute("inspectionBean1");
							if(user!=null && user.getEmpDetailsTbl()!=null){ %>
								document.getElementById("loginBy").value		=	'<%=user.getEmpDetailsTbl().getFirstName()%>';
								document.getElementById("loginBy").readOnly = true;
								document.getElementById('checkMultipleBtn').style.display="table-cell";
						<%	}if(inspectionBean1.getCssdRequestDetailsTbl()!=null){ %>
								document.getElementById("requestId").value		=	'<%=inspectionBean1.getCssdRequestDetailsTbl().getRequestId()%>';
								document.getElementById("requestId").readOnly = true;
						<%	}if(inspectionBean1.getMasterSetTbl()!=null){ %>
								document.getElementById("setId").value		=	'<%=inspectionBean1.getMasterSetTbl().getSetId()%>';
								document.getElementById("setId").readOnly = true;
						<%	}if(inspectionBean1.getMasterSetTbl()!=null){ %>
								document.getElementById("setCode").value		=	'<%=inspectionBean1.getMasterSetTbl().getSetCode()%>';
								document.getElementById("setCode").readOnly = true;
						<%  }if(inspectionBean1.getMasterSetTbl()!=null){ %>
								document.getElementById("setName").value	=	'<%=inspectionBean1.getMasterSetTbl().getSetDesc()%>';
								document.getElementById("setName").readOnly = true;
						<%  }if(inspectionBean1.getQty()!=null){ %>
								document.getElementById("qty").value	=	'<%=inspectionBean1.getQty()%>';
								document.getElementById("qty").readOnly = true;
						<%  }if(inspectionBean1.getPerformBy()!=null){ %>
								document.getElementById("receivedBy").value	=	'<%=inspectionBean1.getPerformBy()%>';	
								document.getElementById("receivedBy").readOnly = true;
						<%  }if(currentDate!=null){ %>
								document.getElementById("operatedDate").value	=	'<%=currentDate%>';		
								document.getElementById("operatedDate").readOnly = true;
						<%	}if(inspectionBean1.getComments()!=null){ %>
								document.getElementById("note").value	=	'<%=inspectionBean1.getComments()%>';
								document.getElementById("note").readOnly = true;
						<%	}if(inspectionBean1.getBatchNo()!=null){ 
									String batchNo	=	"";
									batchNo = inspectionBean1.getBatchNo().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
									var batchNo1 = '<%=batchNo%>';
								/*	while(batchNo1.contains('br/>')  || batchNo1.contains('*-*')) {
										batchNo1 = batchNo1.replace('<br/>', '\n');
										batchNo1 = batchNo1.replace('*-*', "'");
									}*/
									while(batchNo1.indexOf('<br/>') != -1) {
										batchNo1 = batchNo1.replace('<br/>', '\n');
													batchNo1 = batchNo1.replace('*-*', "'");
									}
									document.getElementById("batchNo").value = batchNo1;
									document.getElementById("batchNo").readOnly   = true;
						<%	}if(inspectionBean1.getExpiryDate()!=null){ 
								Date d	= inspectionBean1.getExpiryDate() ;
								SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
								String expDatee=sdf1.format(d);%>
								document.getElementById("expiryDate").value	=	'<%=expDatee%>';
								document.getElementById("expiryDate").readOnly = true;	
						<%	}
						}%>
						
				}
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Auto Clave Details', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
				$("#save").click(function(){
	document.getElementById("save").style.pointerEvents = "none";
						 setTimeout(function () {          
                         document.getElementById("save").style.pointerEvents = "unset";
						}, 2000);
			});
			$('#failComments').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96, 124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});
			$('#bIfailComments').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96, 124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});
$('#bmsComments').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96, 124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});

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
			$(function() {
				//$("#sterileHoldingtime").timepicker();
				$("#dryingTime").timepicker({
						onSelect: function(dateText,inst){
							console.log("dateText = "+dateText+"   inst : "+inst);
							//var sterileHoldingtime = $('#sterileHoldingtime').val();
							//calculateTime();
						}
					});
			});
			$(function() {
				$("#sterileHoldingtime").timepicker();
				$("#endTime").timepicker({
						onSelect: function(dateText,inst){
							console.log("dateText = "+dateText+"   inst : "+inst);
							var startTime = $('#sterileHoldingtime').val();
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
			function enable(val){
				if(val=='Pass'){
					document.getElementById('passRow').style.display = "table-row";
					document.getElementById('failRow').style.display = "none";
					document.getElementById("fail").checked = false;
				}else{
					document.getElementById('failRow').style.display = "table-row";
					document.getElementById('passRow').style.display = "none";
					/* document.getElementById('machineNo').value="";
					document.getElementById('biIndicator').value="";
					document.getElementById('temperature').value="";
					document.getElementById('dryingTime').value="";
					document.getElementById('startTime').value="";
					document.getElementById('endTime').value=""; */
					document.getElementById("pass").checked = false;
				}
			}	
			function enable1(val){
				if(val=='Fail1'){
					document.getElementById('failRow1').style.display = "table-row";
					document.getElementById("pass1").checked = false;
				}else{
					document.getElementById('failRow1').style.display = "none";
					document.getElementById("fail1").checked = false;
					document.getElementById("pass1").checked = true;
				}	
				
			}
			function enable2(val){
				if(val=='Fail2'){
					document.getElementById('failRow2').style.display = "table-row";
					document.getElementById("pass2").checked = false;
					document.getElementById('loadNoRow').style.display="none";
				}else{
					document.getElementById('failRow2').style.display = "none";
					document.getElementById("fail2").checked = false;
					document.getElementById("pass2").checked = true;
					document.getElementById('loadNoRow').style.display="table-row";
				}	
				
			}
			function enable3(val){
				if(val=='Plasma'){
					document.getElementById('plasmaRow').style.display = "table-row";
					document.getElementById('autoclaveRow').style.display = "none";
					document.getElementById("autoClave1").checked = false;
				}else{
					
					document.getElementById('autoclaveRow').style.display = "table-row";
					document.getElementById('plasmaRow').style.display = "none";
					document.getElementById("plasma").checked = false;
				}
			}
			function checkMultipleButton(){
				//document.getElementById('multipleButtonCommentsTd').style.display = "table-cell";
				//document.getElementById('passAndFailRow').style.display = "table-row";
				$('#multipleButtonCommentsTd').toggle();
				$('#passAndFailRow').toggle();
				document.getElementById('failRow').style.display = "none";
				document.getElementById('passRow').style.display = "none";
			}
			function set(target){
					document.saveForm.dispatch.value=target;
					$('#saveForm').trigger('submit');				
				}
			function Validate(event) {
                var regex = new RegExp("[0-9]");
                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                if (!regex.test(key)) {
                        event.preventDefault();
                        return false;
                }
                function Validate1(event) {
                    var regex = /^[0-9]*$/; 
                    var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                    if (!regex.test(key)) {
                        event.preventDefault();
                        return false;
                    }
                }

        }
		</script>		
	</head>
	<body>	
	<div id="content">            
        <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Sterilization/Autoclave</h3> 
            </div>
			
             <form id="saveForm" name="saveForm" action="cssdWlAction.do" method="post" >
				<table width="100%" border="0">
					<tr>
						<td align="right">Set Name</td>
						<td align="left"><input type="text" id="setName" name="setName" /> 
						<input type="button" name="add" id="add" value="Fetch"></td>
						<td width="25%" align="right">Rejected By</td>
						<td  width="25%" ><input type="text" id="receivedBy" name="receivedBy" style="text-transform:capitalize;"  /></td>
						
					</tr>
					<tr>
						<td  width="25%" align="right">Sent Code </td>
						<td  width="25%"> <input type="text" id="setCode" name="setCode" style="text-transform:capitalize;" /><input type="hidden" id="setId" name="setId" style="text-transform:capitalize;" /> </td>
						<td  width="25%" align="right">Performed By</td>
						<td  width="25%" ><input type="text" id="loginBy" name="loginBy"  style="text-transform:capitalize;"  /></td>
						<td colspan="2"></td>
					</tr>
					<tr>
						<td  width="25%" align="right">Expiry Date</td>
						<td><input align="left" type="text" id="expiryDate" name="expiryDate"  style="text-transform:capitalize;" /></td>
						<td  width="25%" align="right">Operated Date & Time</td>
						<td  width="25%"><input type="text" id="operatedDate" name="operatedDate"  style="text-transform:capitalize;" /></td>
						<td colspan="2"></td>
					</tr>
					<tr>
						<!--<td   align="right">Quantity</td>
						<td  width="25%" ><input type="text" id="qty" name="qty" style="text-transform:capitalize;"  /> </td>-->
						
						<td  align="right">Batch No.</td>
						<!--<td ><input type="text" id="batchNo" name="batchNo" style="text-transform:capitalize;width:150px;"  /></td>
						<td colspan="2"></td>-->
						<td width="3%"><textarea id="batchNo" name="batchNo"  cols="17" readOnly ></textarea></td>
						<td align="right">Note</td>
						<td  width="25%" ><textarea id="note" name="note" rows="2" cols="17" readOnly ></textarea></td>
						<td colspan="2"></td>
					</tr> 
					<tr>
						<td   align="right">Quantity</td>
						<td  width="25%" ><input type="text" id="qty" name="qty" style="text-transform:capitalize;"  /> </td>
					</tr>
					<tr>
						<td colspan="2" width="50%">
							<table id="cssdMaterialTbl" width="100%">
								<thead>
								<tr class="hder" >
									  <th>S.No</th>
									  <th>Details</th>
									  <th>Reference</th>
									  <th>Quantity</th>
								</tr>
							  </thead>
							  <input name="matTblLength" id="matTblLength" type="hidden" value="0" />
							</table>
						</td>
						<td colspan="2" width="50%" >
					<table width="100%">
						<tr id="checkMultipleRow">
							<td colspan="3"  width="50%" align="right" id="checkMultipleBtn" ><input type="button"  id="checkMultiple" name="checkMultiple" value="Check Multiple" onclick="checkMultipleButton();" ></td>
							<td colspan="3" id="multipleButtonCommentsTd" style="display:none"><textarea id="multipleButtonComments" name="multipleButtonComments" rows="3" cols="17" ></textarea></td>
						</tr>
						<tr id="passAndFailRow">
							<td colspan="3" align="right"> Bowie tick Test<span class="mandatory">*</span></td>
							<td colspan="3" align="left">
							<input type="radio" id= "pass" value="Pass" name="bowieTickTest" onclick="enable(this.value)" class="validate[required]" >
							<label for = "form1_no" >Pass</label>
							<input type="radio" id= "fail" value="Fail" name="bowieTickTest" onclick="enable(this.value)" class="validate[required]" >
							<label for = "form2_yes" >Fail</label>
							</td>
						</tr>		
						<tr id="failRow" style="display:none">
							<td colspan="3" align="right">Remarks<span class="mandatory">*</span></td>
							<td colspan="3"><textarea id="failComments" name="failComments" rows="3" cols="30" class="input_field_medium validate[required,maxSize[40]]"  ></textarea></td>
						</tr>
						
						<tr id="isPass1Row" style="display:none">
							<td colspan="3" align="right">Pass1</td>
							<td colspan="3"><input type="checkbox" id="isPass1" name="isPass1" disabled class="input_field validate[required]"></td>
						</tr>
						<tr id="isPass2Row" style="display:none">
							<td colspan="3" align="right">Pass2</td>
							<td colspan="3"><input type="checkbox" id="isPass2" name="isPass2" disabled class="input_field validate[required]"></td>
						</tr>
						<tr id="isPass3Row" style="display:none">
							<td colspan="3" align="right">Pass3</td>
							<td colspan="3"><input type="checkbox" id="isPass3" name="isPass3" disabled class="input_field validate[required]"></td>
						</tr>
						
						<tr id="passRow" align="center" style="display:none">
							<td colspan="6">
								<table width="100%" >
									<tr>
										<td colspan="2" ></td>
										<td width="42%" align="right">BI indicator</td>
										<td  width="24%" >
											<input type="radio" id= "pass1" value="Pass1" name="bIIndicator" onclick="enable1(this.value)"  class="validate[required]">
											<label for = "form1_no" >Pass</label>
											<input type="radio" id= "fail1" value="Fail1" name="bIIndicator" onclick="enable1(this.value)"  class="validate[required]" >
											<label for = "form2_yes" >Fail</label>
										</td>
							
									</tr>
									<tr id="failRow1" style="display:none">
										<td colspan="3" align="right">Remarks<span class="mandatory">*</span></td>
										<td colspan="3"><textarea id="bIfailComments" name="bIfailComments" rows="3" cols="30" class="input_field_medium validate[required,maxSize[40]]"  ></textarea></td>
									</tr>
									<tr>
										<td colspan="2" ></td>
										<td width="42%" align="right">BMS PCD<span class="mandatory">*</span></td>
										<td  width="24%" >
											<input type="radio" id= "pass2" value="Pass2" name="bmsPcd" onclick="enable2(this.value)"  class="validate[required]" >
											<label for = "form1_no" >Pass</label>
											<input type="radio" id= "fail2" value="Fail2" name="bmsPcd" onclick="enable2(this.value)"  class="validate[required]" >
											<label for = "form2_yes" >Fail</label>
										</td>
							
									</tr>
									<tr id="failRow2" style="display:none">
										<td colspan="3" align="right">Remarks<span class="mandatory">*</span></td>
										<td colspan="3"><textarea id="bmsComments" name="bmsComments" rows="3" cols="30" class="input_field_medium validate[required,maxSize[40]]"  ></textarea></td>
									</tr>
									<tr>
										<td colspan="2" ></td>
										<td width="42%" align="right">Machine Name<span class="mandatory">*</span></td>
										<td  width="50%" >
											<input type="radio" id= "plasma" value="Plasma" name="machineName" onclick="enable3(this.value)"  class="radio_arrow validate[required]" >
											<label for = "form1_no" >Plasma Sterilization</label>
											<input type="radio" id= "autoClave1" value="AutoClave" name="machineName" onclick="enable3(this.value)"  class=" radio_arrow validate[required]" >
											<label for = "form2_yes" >Autoclave</label>
										</td>
							
									</tr>
										<tr id="plasmaRow"  style="display:none">
										<td colspan="2"></td> 
										<td width="25%" align="right">Plasma Sterilization<span class="mandatory">*</span></td>
										<td><select id="plasmaRow" name="plasmaRow" class="input_field_mdropdown validate[required]">
										<option  value="">Select</option>
										<option  value="Sterred100s">Sterred 100s</option>
										<option  value="Sterred50Nx">Sterred 50Nx</option>
										</select></td>
										</tr>
										<tr id="autoclaveRow"  style="display:none">
										<td colspan="2"></td> 
										<td width="25%" align="right">Autoclave<span class="mandatory">*</span></td>
										<td><select id="autoclaveRow" name="autoclaveRow" class="input_field_mdropdown validate[required]">
										<option  value="">Select</option>
										<option  value="Machine1">Machine1</option>
										<option  value="Machine2">Machine2</option>
										</select></td>
											
										</tr>
									<tr>
										<td colspan="2"></td> 
										<td width="25%" align="right">Cycle No.<span class="mandatory">*</span></td>
										<!--  <td ><input type="text" id="cycleNo" name="cycleNo" style="text-transform:capitalize;width:150px;"  class="input_field_medium validate[required,custom[onlyNumbers],maxSize[2]]" maxlength="2" /></td>-->
										<td><select id="cycleNo" name="cycleNo" class="input_field_mdropdown validate[required]">
										<option  value="">Select</option>
										<option  value="1">1</option><option  value="2">2</option>
										<option  value="3">3</option><option  value="4">4</option>
										<option  value="5">5</option><option  value="6">6</option>
										<option  value="7">7</option><option  value="8">8</option>
										<option  value="9">9</option><option  value="10">10</option>
										</select></td>
											
									</tr>
									<tr id="loadNoRow"  style="display:none">
										<td colspan="2"></td> 
										<td width="25%" align="right" >Load No.<span class="mandatory">*</span></td>
										<td><select id="loadNo" name="loadNo" class="input_field_mdropdown validate[required]" >
										<option  value="">Select</option>
										<option  value="1">1</option><option  value="2">2</option>
										<option  value="3">3</option><option  value="4">4</option>
										<option  value="5">5</option><option  value="6">6</option>
										<option  value="7">7</option><option  value="8">8</option>
										<option  value="9">9</option><option  value="10">10</option>
										<option  value="11">11</option><option  value="12">12</option>
										<option  value="13">13</option><option  value="14">14</option>
										<option  value="15">15</option>
										</select></td>
											
									</tr>
									<tr>
										<td colspan="2"></td> 
										<td width="25%" align="right">Type of Cycle<span class="mandatory">*</span></td>
										<td><select id="typeofcycle" name="typeofcycle" class="input_field_mdropdown validate[required]">
										<option  value="">Select</option>
										<option  value="LongCycle">Long Cycle</option>
										<option  value="LiquidCycle">Liquid Cycle</option>
										</select></td>
											
									</tr>
									<tr>
										<td colspan="2"></td> 
										<td width="25%" align="right">Temperature</td>
										<td  width="25%" ><input type="text" id="temperature" name="temperature" style="text-transform:capitalize; width:45px;" class="input_field_medium validate[required,custom[onlyNumbers],maxSize[4]]"  maxlength="4" onkeypress="return Validate1(event)"  />
											<select name="temperature1" id="temperature1"  >	
												<option  value="c">&deg;C</option>
												<option  value="f">&deg;F</option>
											</select></td>
										<td colspan="2"></td> 
									</tr>
									<tr>
										<td colspan="2"></td> 
										<td width="25%" align="right">Sterile holding time<span class="mandatory">*</span></td>
										<td  width="25%" ><input type="text" readonly id="sterileHoldingtime" name="sterileHoldingtime" readOnly /></td>
										
									</tr>
									<tr>
											<td colspan="2"></td> 
											<td width="25%" align="right">Drying Time</td>
											<td  width="25%" ><input type="text" readonly id="dryingTime" name="dryingTime"/></td>
									</tr>
									<tr>
											<td colspan="2" ></td>
											<td width="25%" align="right">Start Time</td>
											<td  width="25%" ><input type="text" readonly id="startTime" name="startTime"/></td>
									</tr>
									<tr>
											<td colspan="2" ></td>
											<td width="25%" align="right">End Time</td>
											<td  width="25%" ><input type="text" readonly id="endTime" name="endTime"/></td>
									</tr>
								</table>
							</td>
						</tr>
								
					</table></td></tr>
				
			</table>
			<br><br><br>
			<table width="100%" >
				<tr><td align="right">
				<input type="submit" name="save" id="save" value="Save" onClick="set('saveAutoclave');">
				<input type="hidden" name="dispatch" id="dispatch"/>
				<input type="hidden" name="requestId" id="requestId"/>
				<input type="hidden" name="autoClaveId" id="autoClaveId"/>
				</td></tr>
			</table>
		</form>
		</div>
	</div>		
<style>
	radio_arrow {
 width: 15px !important;
    margin: -2px 0 0 13px !important;
    position: relative !important;

    z-index: 996 !important;

}
</style>	
	</body>