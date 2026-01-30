<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.OtWorklistTbl" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="java.text.DateFormat"%>
<% Utility util = Utility.getInstance();
String ipaddress	=	request.getServerName();
int port			=	request.getLocalPort();

 %>
<jsp:useBean id="otForm" class="com.cgsl.neura.bean.OtWorklistTbl" scope="page" /> 
<%  SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");
	%>
	<head>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
		<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script src="autocompleteManager/cgslJquery.js"></script>    
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		
		<script>
	
			
			function getOTStatus(actId,procDate,strtTime,endTime,patId){
				var jqxhr = $.post("ajaxAction.do?dispatch=checkPreviousOTBlockedSlots", {type: "data", activityArea1:actId,date1:procDate,frmTime1:strtTime,toTime1:endTime,patId1:patId,success: function (data){} })
								.done(function(responseText) { 
									if(responseText == "true") {
										jQuery.blockUI({ 
											theme:     true, 
											title:    'OT Request Form', 
											message:  'Prodedure Is Already Scheduled In This Time Frame', 
											timeout:   2000 
										});
										document.getElementById("timepicker1").value="";
										$("select[name='hour'] option[value='']").attr("selected", true);
										$("select[name='min'] option[value='0']").attr("selected", true);
										return false;
									}else{
										//set('saveOTRequest');
									}	
								})	
				
			}
			
			function set(target) { 
				document.requestForm.dispatch.value=target;
			}
			
			function loadValues(){
				/* ----------------------------Patient Banner -----------------------------*/
			<%	if(request.getAttribute("otBean")!=null){
					otForm 	=	(OtWorklistTbl) request.getAttribute("otBean");
					if(otForm.getOtWorklistId()!=null){ %>
						document.getElementById("otWorklistId").value			=	'<%= otForm.getOtWorklistId()%>';
				<%	}if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getProcedureCount()!=null){ %>
						document.getElementById("procedureCount").value			=	'<%= otForm.getOtShedulingTbl().getProcedureCount()%>';
				<%	}else{	%>
						document.getElementById("procedureCount").value			=	'0';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()!=null){	 %>
						document.getElementById("patientId").innerHTML		=	'<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()%>';
				<%	}
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getFirstName()!=null ){%>	
						document.getElementById("patName").innerHTML		=	'<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getFirstName()+"  "+otForm.getOtShedulingTbl().getPatientDetailsTbl().getLastName()%>';
				<%	}
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getDob()!=null){
						SimpleDateFormat sdfDate1 = new SimpleDateFormat("dd/MM/yyyy");
						SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	%>		
						document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdfDate2.format(otForm.getOtShedulingTbl().getPatientDetailsTbl().getDob()))%>';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){%>
						document.getElementById("gender").innerHTML		=	'<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getEpisodeDetailsTbl()!=null && otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId()!=null){%>
						document.getElementById("visit").innerHTML		=	'<%=otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId()%>';
				<%	}
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getOtShedulingId()!=null ){%>
						document.getElementById("doctor").innerHTML		=	'<%=otForm.getOtShedulingTbl().getOtShedulingId()%>';
				<%	}
					String bedDetails	=	util.getBedDetailsForDietitianWL(otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId(), otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId());	
					if(bedDetails!=null && !bedDetails.equals("")){%>
						var bed				=	'<%=bedDetails%>';
						var temp			=	bed.split(",");
						document.getElementById("room").innerHTML			=	temp[0];
						document.getElementById("nurseStation").innerHTML	=	temp[1];
				<%	}	%>
				<%	if(otForm.getOtShedulingTbl().getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(otForm.getOtShedulingTbl().getPatientDetailsTbl().getPhotoIdCard());%>
						document.getElementById('photoCard').style.display='block';
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
				<%	}else{
						if(otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							//document.getElementById("pic").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
					<%	} else {%>
							photoCard.setAttribute("src", "images/maleImage.jpeg");
					<%	}
					}	%>	
			<%	}	%>
			}
		
			$(document).ready(function (){
				$("#requestForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%  String msg = "";
				if(request.getAttribute("status")!=null){				 
				  msg = request.getAttribute("status").toString();%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'OT Scheduling', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
			<%	}%>
				loadValues();
			});
			
			function getServicePriceandUOM() {
				var str			=	document.getElementById('service').value;
				var surgeon		=	document.getElementById('surgeonName').value;
				if(str == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'OT Procedure', 
						message:  'Select Service', 
						timeout:   2000 
					});
					return false;
				}
				if(surgeon == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'OT Procedure', 
						message:  'Select Surgeon', 
						timeout:   2000 
					});
					return false;
				}
				getServicePrice(str,"","","",document.getElementById('patientId').innerHTML,document.getElementById('visit').innerHTML,"","");
			}
			
			function addServiceRows(result) {
				var flag	=	"false";
				var items	=	result.split("#");
				var count	=	document.getElementById('procedureCount').value;
				var len		=	document.getElementById('serviceTblLength').value;
				var total	=	parseInt(count)+parseInt(len);
				if(total>=3){
					alert('You Can Order Maximum of 3 Extra Procedures');
					flag="true";
					return;
				}
				if (document.getElementById('serviceTblLength').value==1) {
					alert('You can Order One Procedure At Once');
					flag="true";
					return;
				}
				/*if (document.getElementById('serviceTblLength').value>=1) {
					var a=document.getElementById('serviceTblLength').value;
					var b;
					for(b=1;b<=a;b++) {
						if( (document.getElementById('service'+b).value) == items[4] ) {
							alert('Record Already there, Update that Record');
							flag="true";
							break;
						}
					}
				}*/
				if (flag!="true") {
					document.getElementById("serviceTbl").style.display ="table";
					var mlastRow	=	document.getElementById('serviceTbl').rows.length;
					var tbl 		= 	document.getElementById('serviceTbl');
					var lastRow 	= 	tbl.rows.length;
					// if there's no header row in the table, then iteration = lastRow + 1
					var iteration 	= 	lastRow;
					var row 		= 	tbl.insertRow(lastRow);		
					if(lastRow==0) {
						$(row).addClass('hder'); 
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode('S.No');
						cell0.appendChild(textNode);
						var cell20 = row.insertCell(1);
						var textNode = document.createTextNode('Service Group');
						cell20.appendChild(textNode);
						var cell01 = row.insertCell(2);
						var textNode = document.createTextNode('Department');
						cell01.appendChild(textNode);
						var cell21 = row.insertCell(3);
						var textNode = document.createTextNode('Service');
						cell21.appendChild(textNode);
						var cell02 = row.insertCell(4);
						var textNode = document.createTextNode('Frequency');
						cell02.appendChild(textNode);
						var cell22 = row.insertCell(5);
						var textNode = document.createTextNode('UOM');
						cell22.appendChild(textNode);
						var cell03 = row.insertCell(6);
						var textNode = document.createTextNode('Duration');
						cell03.appendChild(textNode);
						var cell23 = row.insertCell(7);
						var textNode = document.createTextNode('Reason For Procedure');
						cell23.appendChild(textNode);
						var cell24 = row.insertCell(8);
						var textNode = document.createTextNode('Remarks');
						cell24.appendChild(textNode);
						var cell04 = row.insertCell(9);
						var textNode = document.createTextNode('Priority');
						cell04.appendChild(textNode);
						var cell25 = row.insertCell(10);
						var textNode = document.createTextNode('Surgeon');
						cell25.appendChild(textNode);
						var cell26 = row.insertCell(11);
						var textNode = document.createTextNode('Delete');
						cell26.appendChild(textNode);
						
						var iteration = 1;
						var row = tbl.insertRow(1);
						mlastRow=0;
					}
					var cell0 		= 	row.insertCell(0);
					var el0			=	document.createElement("div");
					el0.id			=	"serSno"+iteration;
					el0.name		=	"serSno"+iteration;
					var textNode 	= 	document.createTextNode(iteration);
					el0.appendChild(textNode);
					cell0.appendChild(el0);										
					var el11 		= 	document.createElement('input') ;
					el11.type		=	'hidden';
					el11.name		=	'payerPlan'+iteration;
					el11.id			=	'payerPlan'+iteration;
					el11.value		=	items[9];
					cell0.appendChild(el11);
					
					var el11a 		= 	document.createElement('input') ;
					el11a.type		=	'hidden';
					el11a.name		=	'matBillHeadsCode'+iteration;
					el11a.id		=	'matBillHeadsCode'+iteration;
					el11a.value		=	items[18];
					cell0.appendChild(el11a);
					var el11b 		= 	document.createElement('input') ;
					el11b.type		=	'hidden';
					el11b.name		=	'matMtposMara'+iteration;
					el11b.id		=	'matMtposMara'+iteration;
					el11b.value		=	items[19];
					cell0.appendChild(el11b);
					
					
					var cell2 		= 	row.insertCell(1);
					var el2 		= 	document.createTextNode(items[1]);
					cell2.appendChild(el2);
					var el21 		= 	document.createElement('input') ;
					el21.type		=	'hidden';
					el21.name		=	'serviceGroup'+iteration;
					el21.id			=	'serviceGroup'+iteration;
					el21.value		=	items[0];
					cell2.appendChild(el21);
					
					var cell3 		=	row.insertCell(2);
					var el3 		=	document.createTextNode(items[3]);
					cell3.appendChild(el3); 
					var el31 		= 	document.createElement('input') ;
					el31.type		=	'hidden';
					el31.name		=	'department'+iteration;
					el31.id			=	'department'+iteration;
					el31.value		=	items[2];
					cell3.appendChild(el31);
					
					var cell4 		= 	row.insertCell(3);
					if(items[0] != "1013") {
						var el4 	= 	document.createTextNode(items[5]);
						cell4.appendChild(el4);
					} else {  
						var newdiv 	= 	document.createElement('div');
						var divIdName 	= 	'my'+iteration+'Div';
						newdiv.setAttribute('id',divIdName);
						var serName = 	items[5];
						newdiv.innerHTML= 	"<a href=\"#\" onclick=\"openServices('"+items[4]+"')\">"+serName+"</a>";
						cell4.appendChild(newdiv);
					}
					var el41 		= 	document.createElement('input') ;
					el41.type		=	'hidden';
					el41.name		=	'service'+iteration;
					el41.id			=	'service'+iteration;
					el41.value		=	items[4];
					cell4.appendChild(el41);	 
					var el51 		= 	document.createElement('input');
					el51.type 		= 	'hidden';
					el51.name 		= 	'servicePrice' + iteration;
					el51.id 		= 	'servicePrice' + iteration;
					el51.value		=	items[7];
					cell4.appendChild(el51);
					
					var cell6 		= 	row.insertCell(4);
					if(items[19]!='ZSUR'){
						var el6		 	= 	document.createElement('input');
						el6.className	=	'input_field_text';
						el6.type		=	'text';
						el6.name 		= 	'frequency' + iteration;
						el6.id 			= 	'frequency' + iteration;
						if(items[0] == "1014") {
							el6.readOnly=	true;
						}
						el6.value		=	'1';
						el6.size 		= 	5;
						el6.maxLength 	= 	3;
						el6.className	=	"input_field_mdropdown validate[optional,custom[onlyNumbers]]";	
						cell6.appendChild(el6);
					}
					
					var cell7 		= 	row.insertCell(5);
					if(items[19]!='ZSUR'){
						var el7 		= 	document.createElement('select');
						el7.name 		= 	'uom' + iteration;
						el7.id 			= 	'uom' + iteration;
						el7.setAttribute('class','input_field_color');
						var objOption1 	=	document.createElement('option') ;
						objOption1.text	=	"Days"; 
						objOption1.value=	"Days";
						el7.options.add(objOption1)
						var objOption2 	=	document.createElement('option') ;
						objOption2.text	=	"Weeks"; 
						objOption2.value=	"Weeks";
						el7.options.add(objOption2)
						var objOption3 	=	document.createElement('option') ;
						objOption3.text	=	"Months";
						objOption3.value=	"Months";
						el7.options.add(objOption3)
						var objOption4 	=	document.createElement('option') ;
						objOption4.text	=	"Years"; 
						objOption4.value=	"Years";
						el7.options.add(objOption4)
						cell7.appendChild(el7);										
					}
					
					var cell8 		=	row.insertCell(6);
					if(items[19]!='ZSUR'){
						var el8 		= 	document.createElement('input');
						el8.type 		= 	'text';
						el8.name 		= 	'durationS' + iteration;
						el8.id 			= 	'durationS' + iteration;
						el8.setAttribute('class','input_field_medium validate[custom[integer]]');
						el8.size		=	5;
						el8.maxLength 	=	2;
						el8.value		=	1;
						cell8.appendChild(el8);
					}
					var cell9 		= 	row.insertCell(7);
					if(items[19]!='ZSUR'){
						
						var el91 		= 	document.createElement('textarea');
						el91.type 		= 	'text';
						el91.name 		= 	'serReasons' + iteration;
						el91.id 		= 	'serReasons' + iteration;
						if(items[0]==38){
							el91.className='validate[required]';
						}
						cell9.appendChild(el91);
					}	
					var cell9 		= 	row.insertCell(8);
					if(items[19]!='ZSUR'){
							
						var el91 		= 	document.createElement('textarea');
						el91.type 		= 	'text';
						el91.name 		= 	'serComments' + iteration;
						el91.id 		= 	'serComments' + iteration;
						cell9.appendChild(el91);
					}	
					var cell11 		= 	row.insertCell(9);
					if(items[19]!='ZSUR'){
							
						var el11 		= 	document.createElement('input');
						el11.type 		= 	'checkbox';
						el11.name 		= 	'serPriority' + iteration;
						el11.id 		= 	'serPriority' + iteration;
						cell11.appendChild(el11);
					}
					
					
					var cell121 		= 	row.insertCell(10);
					if(items[19]!='ZSUR'){
						var el122 		= 	document.createTextNode($("#surgeonName option:selected").text());
						cell121.appendChild(el122);
						
						var el21a 		= 	document.createElement('input') ;
						el21a.type		=	'hidden';
						el21a.name		=	'surgeonID'+iteration;
						el21a.id		=	'surgeonID'+iteration;
						el21a.value		=	document.getElementById("surgeonName").value;
						cell121.appendChild(el21a);
						
					}
					
					//create a cell for delete
					var cell10 = row.insertCell(11);
					var el10 = document.createElement('img');
					el10.name = 'ServcDel' + iteration;
					el10.id = 'ServcDel' + iteration;
					el10.src="images/delete.png";
					el10.onclick = function(){deleteRecordFromServicesTable(iteration)};
					cell10.appendChild(el10);
					
					var el11c 		= 	document.createElement('input');
					el11c.type 		= 	'hidden';
					el11c.name 		= 	'serviceAlias' + iteration;
					el11c.id 		= 	'serviceAlias' + iteration;
					el11c.value		=	items[5];
					cell10.appendChild(el11c);
					
					var el111c 		= 	document.createElement('input');
					el111c.type 	= 	'hidden';
					el111c.name 	= 	'serviceCode' + iteration;
					el111c.id 		= 	'serviceCode' + iteration;
					el111c.value	=	items[10];
					cell10.appendChild(el111c);
					
					var el1111c 		= 	document.createElement('input');
					el1111c.type 	= 	'hidden';
					el1111c.name 	= 	'serPackId' + iteration;
					el1111c.id 		= 	'serPackId' + iteration;
					el1111c.value	=	items[11];
					cell10.appendChild(el1111c);
													
					document.getElementById('serviceTblLength').value	=	iteration;
					$("#requestForm").validationEngine();
				}
				
			}
			
			//Delete from Services Table
			function deleteRecordFromServicesTable(index) {
				document.getElementById('ServcDel' + index).onclick			=	"";
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
								document.getElementById('ServcDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
							},
							Yes: function () {
								var length  	= 	document.getElementById('serviceTblLength').value;
								document.getElementById("serviceTbl").deleteRow(index);
								for(var i=index+1;i<=length;i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('payerPlan'+i).id			=	'payerPlan' + j;
										document.getElementById('payerPlan'+j).name			=	'payerPlan' + j;
										document.getElementById('payerPlan'+j).onchange 	= 	function() { document.getElementById("service"+j).value	=""};
										document.getElementById('serviceGroup'+i).id		=	'serviceGroup' + j;
										document.getElementById('serviceGroup'+j).name		=	'serviceGroup' + j;
										document.getElementById('serviceGroup'+j).onchange 	= 	function() { getRos(this.value,'department',j)  };
										document.getElementById('department' + i).id		=	'department' + j;
										document.getElementById('department' + j).name		=	'department' + j;
										document.getElementById('department' + j).onchange 	= 	function() { getRos(this.value,'service',j)  };
										document.getElementById('service' + i).id			=	'service' + j;
										document.getElementById('service' + j).name			=	'service' + j;
										document.getElementById('service' + j).onchange 	= 	function() { getClinicalSerPriceMinPriceFromSerId(this.value,'servicePrice','servicePrice',j,document.patientHistory.patientID.value,document.patientHistory.episodeID.value,'minPrice')}; 
										document.getElementById('servicePrice' + i).id		=	'servicePrice' + j;
										document.getElementById('servicePrice' + j).name	=	'servicePrice' + j;
										document.getElementById('frequency' + i).id			=	'frequency' + j;
										document.getElementById('frequency' + j).name		=	'frequency' + j;
										document.getElementById('uom' + i).id				=	'uom' + j;
										document.getElementById('uom' + j).name				=	'uom' + j;
										document.getElementById('durationS' + i).id			=	'durationS' + j;
										document.getElementById('durationS' + j).name		=	'durationS' + j;
										document.getElementById('serReasons' + i).id		=	'serReasons' + j;
										document.getElementById('serReasons' + j).name		=	'serReasons' + j;
										document.getElementById('serComments' + i).id		=	'serComments' + j;
										document.getElementById('serComments' + j).name		=	'serComments' + j;
										document.getElementById('ServcDel' + i).id			=	'ServcDel' + j;
										document.getElementById('ServcDel' + j).name		=	'ServcDel' + j;
										document.getElementById('serPriority' + i).id		=	'serPriority' + j;
										document.getElementById('serPriority' + j).name		=	'serPriority' + j;
										document.getElementById('surgeonID' + i).id			=	'surgeonID' + j;
										document.getElementById('surgeonID' + j).name		=	'surgeonID' + j;
										document.getElementById('serSno' + i).id			=	'serSno' + j;
										document.getElementById('serSno' + j).name			=	'serSno' + j;
										document.getElementById('serSno' + j).innerHTML 	=	j;
										document.getElementById('ServcDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j)};
									}(i));	
								}
								document.getElementById('serviceTblLength').value		=	length-1;
								if(document.getElementById('serviceTblLength').value == 0) {
									//document.getElementById("serviceTbl").deleteRow(0);
									document.getElementById("serviceTbl").style.display ="none";
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('serviceTblLength').value != 0){
								document.getElementById('ServcDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
							}
						}
					});
			}
			
			var patientIdValue ='<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()%>';
			var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg', true);
			     request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{  
			            document.getElementById('pic').style.display='block';
						document.getElementById("pic").innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg" alt="Photo" height="75" width="80">';
				 } else {
				 
				}
			  }
			
			
			
			
			
			function checkValidation(){
				var len	=	document.getElementById('serviceTblLength').value;
				if(parseInt(len)>0){
					set('saveContinuousProcedure');
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'OT Procedure', 
						message:  'Please add one OT Procedure', 
						timeout:   2000 
					});
					return false;
				}
			}
			
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper1">
				<div id="titletxt" style="">
					<h3>OT Continuous Procedure</h3>    
				</div>
				<FORM name="requestForm" id="requestForm" action="otNurseWorkListAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td> 
								<div id="patientBanner" class="patientBanner">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
										<tr>
											<td width="15%">Patient Name</td>
											<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
											<td width="15%">Patient ID</td>
											<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
											<td width="20%" rowspan="5" align="right"><div id="pic"><img id="photoCard" width="80" height="80"></div></td>
										</tr>
										<tr>
											<td>Age</td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
											<td>Encounter ID</td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="visit" name="visit" value=""></label></strong></td>
										</tr>
										<tr>
											<td>Gender </td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
											<td>OT Scheduling Id</td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="doctor" name="doctor" value=""></label></strong></td>
										</tr>
										<tr>
											<td>Nursing Station </td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="nurseStation" name="nurseStation" value=""></label></strong></td>
											<td>Bed No:</td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="room" name="room" value=""></label></strong></td>
										</tr>
									</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table >
					<TABLE width="100%">
						<TR >
							<TD width="18%" align="right">Service Group <span class="mandatory">*</span></TD>
							<TD width="36%" >
								<select name="serviceGroup" id="serviceGroup" onChange="getDepartmentFromSpServiceGroup(this.value,'department')" class="input_field_mdropdown validate[required]">
									<OPTION value="">Select</OPTION>       
	<%								try	{
										Hashtable ht	= util.getServiceMaterialGroupListForOT1();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										String id=""; String desc="";
										for(int i=0;i<listOfIds.size();i++){
											id = (listOfIds.get(i).toString());
											desc = ht.get(id).toString();%>
											<option value="<%=id%>"><%=desc%></option>
	<% 									}
									}catch(Exception ex){out.println("");}%>
								</select>
							</TD>
						</tr>	
						<TR >
							<TD align=right>Department <span class="mandatory">*</span></TD>
							<TD align="left" >
								<select id="department" name="department" onChange="getProcedure(this.value,document.getElementById('serviceGroup').value,'service')" class="input_field_mdropdown validate[required]">
									<OPTION value="">Select</OPTION>
	<%								try {
										Hashtable ht		=	util.getDepartmentList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";
										for(int i=0;i<listOfIds.size();i++) {
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();  %>
											<option value="<%=id%>"><%=desc%></option>
	<%  								}
									}catch(Exception ex){out.println("");}%>
									<OPTION value=""></OPTION>
								</SELECT>
							</TD>
						</TR>
						<TR>	
							<TD align="right" >Procedure <span class="mandatory">*</span></TD>
							<TD align="left" >
								<SELECT id="service" name="service" class="input_field_mdropdown validate[required]"  >
									<OPTION value="">Select</OPTION>
								</SELECT>
							</TD>
						</tr>
						<TR >
							<TD align=right>Surgeon <span class="mandatory">*</span></TD>
							<TD >
								<!--<SELECT id="surgeonName" name="surgeonName" class="input_field_mdropdown validate[required]" onfocus="getSurgeonList(document.getElementById('department').value,'surgeonName')">
									<OPTION value="">Select</OPTION>     
								</select>-->
								<SELECT id="surgeonName" name="surgeonName" class="input_field_mdropdown validate[required]" >
									<OPTION value="">Select</OPTION>     
		<% 							try{
										Hashtable ht= util.getSurgeonListForOT();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();%>
											<option value="<%=id%>"><%=desc%></option>
		<% 								}
									}catch(Exception ex){out.println("");}%>
								</select>
								<input type="button" value="Add" onclick="getServicePriceandUOM();"/>
							</TD>
						</TR>
						<tr>
							<td colspan="2">
								<table width="100%" border="0" id="serviceTbl" name="serviceTbl" style="display:none;">
									<tr class="hder">
										<td>S.No</td>
										<td>Service Group</td>
										<td>Department</td>
										<td>Service</td>
										<td>Frequency</td>
										<td>UOM</td>
										<td>Duration</td>
										<td>Reason For Procedure</td>
										<td>Remarks</td>
										<td>Priority</td>
										<td>Surgeon</td>
										<td>Delete</td>
									</tr>
								</table>
								<input type="hidden" name="serviceTblLength" id="serviceTblLength" value="0"/>
							</td>
						</tr>	
							
						
						<TH class=tblFooters align=right colSpan="2">  
		<%					String savedis="";
							if(request.getAttribute("saveDisable")!=null){
								savedis = (String)request.getAttribute("saveDisable");%>  
								<input type="submit" value="Update" onClick="set('updateOTRequest');" /> 
								<input type="submit" id="reset" name="reset" value="Reset" onclick="set('reset');"/>
		<%					} else {%>  
								<input type="submit" value="Save" onclick="return checkValidation();" /> 
		<% 					} 	%>
						</TH>
						<input type="hidden" name="otWorklistId" id="otWorklistId"/>
						<input type="hidden" name="procedureCount" id="procedureCount"/>
						<input type="hidden" name="serviceId" id="serviceId"/>
						<input type="hidden" name="dispatch" id="dispatch" />
					</TABLE>
				</FORM>
			</div>
		</div>
	</BODY>