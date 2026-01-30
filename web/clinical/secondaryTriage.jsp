<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.bean.SecTriageDtlsErTbl"%>
<%@page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.Hashtable"%>
<%@page import="java.util.ArrayList"%>
<%@ page import="java.util.Date" %>
<%@ page import="java.util.Calendar" %>
<% Utility util = Utility.getInstance();%>
<jsp:useBean id="bedForm" class="com.cgsl.neura.bean.BookBedTbl" scope="page" />
<jsp:useBean id="secForm" class="com.cgsl.neura.bean.SecTriageDtlsErTbl" scope="page" />
<html>
<head>
	<script language="javaScript" type="text/javaScript" src="js/episodeajax.js"></script>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<script type="text/javascript" src="js/jquery1.js"></script>
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<script type="text/javascript" src="js/jquery-ui.min.js"></script>
	
	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<script src="js/jquery.ui.timepicker.js"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	
<script>
	
		$(function() {
			$('#secDateAccident1').datepicker({ 
				maxDate: new Date,
				changeMonth: true,
				changeYear: true,
				dateFormat: 'dd/mm/yy'
			});
			$('#secTimeAccident1').timepicker();
			
		});
		window.moveTo(0,0); 
		window.resizeTo(screen.availWidth ,screen.availHeight); 
		window.onload=function(){
		//Loading values from formBean(SecTriageDtlsErTbl vo)
		<%if(request.getAttribute("formBean")!=null){
				secForm = (SecTriageDtlsErTbl)request.getAttribute("formBean");
				DateFormat timeFormatter1	=	new SimpleDateFormat("HH:mm");
				SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");%>
			<%	if(secForm.getDonotAssignBed() == 0){%>
					document.getElementById("donotAssignBed").checked = false;
					document.getElementById("donotAssignBed").disabled = true;
					//document.getElementById("doNotAssignId").style.display='none';
			<%	}else{%>
					document.getElementById("donotAssignBed").checked = true;
					document.getElementById("donotAssignBed").disabled = true;
			<%	}
				if(secForm.getReAssignBed() == 0){%>
					//$("#reAssignId").hide();
					document.getElementById("reAssignBed").checked = false;
					document.getElementById("reAssignBed").disabled = true;
			<%	}else{%>
					document.getElementById("reAssignBed").checked = true;
					document.getElementById("reAssignBed").disabled = true;
			<%	}
				if(secForm.getSecPriorityZone() !=null && secForm.getSecPriorityZone().equals("R")){ %>
					document.getElementById("priorityzone1").checked = '<%=secForm.getSecPriorityZone()%>';
					document.getElementById("priorityzone1").disabled = true;
					document.getElementById("priorityzone2").disabled = true;
					document.getElementById("priorityzone3").disabled = true;
			<%	}else if(secForm.getSecPriorityZone() !=null && secForm.getSecPriorityZone().equals("Y")){ %>
					document.getElementById("priorityzone2").checked = '<%=secForm.getSecPriorityZone()%>';
					document.getElementById("priorityzone1").disabled = true;
					document.getElementById("priorityzone2").disabled = true;
					document.getElementById("priorityzone3").disabled = true;
			<%	}else if(secForm.getSecPriorityZone() !=null && secForm.getSecPriorityZone().equals("G")){ %>
					document.getElementById("priorityzone3").checked = '<%=secForm.getSecPriorityZone() %>';
					document.getElementById("priorityzone1").disabled = true;
					document.getElementById("priorityzone2").disabled = true;
					document.getElementById("priorityzone3").disabled = true;
			<%	}else{%>
			 		$("#priorityId").hide();
			 <%	}
				if(secForm.getSecPriorityZoneDesc()!=null){%>			
					document.getElementById("secPriorityZoneDesc").value = '<%=secForm.getSecPriorityZoneDesc()%>';
					document.getElementById("secPriorityZoneDesc").disabled = true;
			<%	}%>
				 $("#search").hide();
				 $("#getBed").hide();
			<%	if(secForm.getSecDisasterFlag()!=null){
					if(secForm.getSecDisasterFlag()==0){%>
						document.getElementById("secDisasterFlag").checked = false;
						document.getElementById("secDisasterFlag").disabled = true;
			<%		}else{%>
						document.getElementById("secDisasterFlag").checked = true;
						enable();
						document.getElementById("secDisasterFlag").disabled = true;
			<%		}
				}
				if(secForm.getSecDisaterArea()!=null){%>
				
					document.getElementById("secDisaterArea").value = '<%=secForm.getSecDisaterArea()%>';
					document.getElementById("secDisaterArea").readOnly = true;
			<%  } 
				if(secForm.getMasterErDisasterTypeTbl()!=null && secForm.getMasterErDisasterTypeTbl().getErDisasterTypeId()!=null){%>
					document.getElementById("disasterTypeId").value = '<%=secForm.getMasterErDisasterTypeTbl().getErDisasterTypeId()%>';
					document.getElementById("disasterTypeId").disabled = true;
			<%	} 
				if(secForm.getSecTreatmentArea()!=null){%>
					document.getElementById("treatmentId").value = '<%=secForm.getSecTreatmentArea()%>';
					document.getElementById("treatmentId").disabled = true;
			<%	}else{%>
			 		$("#bedDetailsTrId").hide();
			<%	}
				if(secForm.getMasterBedTbl()!=null && secForm.getMasterBedTbl().getBedId()!=null){%>
					document.getElementById("bedId").value = '<%=secForm.getMasterBedTbl().getBedName()%>';
					document.getElementById("bedId").disabled = true;
			<%	} 
				if(secForm.getSecPreentingPrblm()!=null){
					String presentingPblm	=	"";
					presentingPblm = secForm.getSecPreentingPrblm().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");%>
					var problem = "<%=presentingPblm%>";
					while(problem.includes('br/>')) {
						problem = problem.replace('<br/>', '\n');
					}
					document.getElementById("secPreentingPrblm").value = problem;
					document.getElementById("secPreentingPrblm").disabled = true;
			<%	}else{%>
					document.getElementById("secPreentingPrblm").disabled = true;
			<%	}
				if(secForm.getSecDtlsInjury() == 0){%>
					document.getElementById("secDtlsInjury").checked = false;
					document.getElementById("secDtlsInjury").disabled = true;
			<%	}else{%>
					document.getElementById("secDtlsInjury").checked = true;
					enable();
					document.getElementById("secDtlsInjury").disabled = true;
			<%	}
			if(secForm.getMsMechanismOfInjTbl()!=null && secForm.getMsMechanismOfInjTbl().getMechanismOfInjId()!=null){%>
					document.getElementById("injuryId").value = '<%=secForm.getMsMechanismOfInjTbl().getMechanismOfInjId()%>';
					document.getElementById("injuryId").disabled = true;
			<%	} 
			if(secForm.getSecDateAccident()!=null){%>
					document.getElementById("secDateAccident1").value = '<%=sdf1.format(secForm.getSecDateAccident())%>';
					document.getElementById("secDateAccident1").disabled = true;
			<%	} 
			if(secForm.getSecTimeAccident()!=null){%>
					document.getElementById("secTimeAccident1").value = '<%=timeFormatter1.format(secForm.getSecTimeAccident())%>';
					document.getElementById("secTimeAccident1").disabled = true;
			<%	} %>
			<%	if(secForm.getSecPlaceOfAccident()!=null){
					String accidentPlace	=	"";
					accidentPlace = secForm.getSecPlaceOfAccident().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");%>
					var place = "<%=accidentPlace%>";
					while(place.includes('br/>')) {
						place = place.replace('<br/>', '\n');
					}
					document.getElementById("secPlaceOfAccident").value = place;
					document.getElementById("secPlaceOfAccident").disabled = true;
			<%	} 
				if(secForm.getSecMlcFlag() == 0){%>
					document.getElementById("secMlcFlag").checked = false;
					document.getElementById("secMlcFlag").disabled = true;
			<%	}else{%>
					document.getElementById("secMlcFlag").checked = true;
					enable();
					document.getElementById("secMlcFlag").disabled = true;
			<%	}
				if(secForm.getSecMlcNo()!=null){%>
					document.getElementById("secMlcNo").value = '<%=secForm.getSecMlcNo()%>';
					document.getElementById("secMlcNo").disabled = true;
			<%	} 
				if(secForm.getMasterMlcTypeTbl()!=null && secForm.getMasterMlcTypeTbl().getMlcTypeId()!=null){%>
					document.getElementById("mlcTypeId").value = '<%=secForm.getMasterMlcTypeTbl().getMlcTypeId()%>';
					document.getElementById("mlcTypeId").disabled = true;
			<%	} 
				if(secForm.getSecPoliceRprtNo()!=null){%>
					document.getElementById("secPoliceRprtNo").value = '<%=secForm.getSecPoliceRprtNo()%>';
					document.getElementById("secPoliceRprtNo").disabled = true;
			<%	} 
				if(secForm.getSecPoliceStnDtls()!=null){
					String psAddress	=	"";
					psAddress = secForm.getSecPoliceStnDtls().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");%>
					var erAddress = "<%=psAddress%>";
					while(erAddress.includes('br/>')) {
						erAddress = erAddress.replace('<br/>', '\n');
					}
					document.getElementById("secPoliceStnDtls").value = erAddress;
					document.getElementById("secPoliceStnDtls").disabled = true;
			<%	}else{%>
					document.getElementById("secPoliceStnDtls").disabled = true;
			<%	}
	
		//Loading Values from BookBed Table-----
		}else{
		
				if(request.getAttribute("bedBean") != null) {
					bedForm 	= (BookBedTbl) request.getAttribute("bedBean");
					if(bedForm.getMasterRateTypeTbl().getPriorityZone()!=null && bedForm.getMasterRateTypeTbl().getPriorityZone().equals("R")){ %>
						document.getElementById("priorityzone1").checked = '<%=bedForm.getMasterRateTypeTbl().getPriorityZone()%>';
						document.getElementById("primaryPriorityzone").value = '<%=bedForm.getMasterRateTypeTbl().getPriorityZone()%>';
						document.getElementById("priorityzone1").disabled = true;
						document.getElementById("priorityzone2").disabled = true;
						document.getElementById("priorityzone3").disabled = true;
				<%	}else if(bedForm.getMasterRateTypeTbl().getPriorityZone()!=null && bedForm.getMasterRateTypeTbl().getPriorityZone().equals("Y")){ %>
						document.getElementById("priorityzone2").checked = '<%=bedForm.getMasterRateTypeTbl().getPriorityZone()%>';
						document.getElementById("primaryPriorityzone").value = '<%=bedForm.getMasterRateTypeTbl().getPriorityZone()%>';
						document.getElementById("priorityzone1").disabled = true;
						document.getElementById("priorityzone2").disabled = true;
						document.getElementById("priorityzone3").disabled = true;
				<%	}else if(bedForm.getMasterRateTypeTbl().getPriorityZone()!=null &&bedForm.getMasterRateTypeTbl().getPriorityZone().equals("G")){ %>
						document.getElementById("priorityzone3").checked = '<%=bedForm.getMasterRateTypeTbl().getPriorityZone() %>';
						document.getElementById("primaryPriorityzone").value = '<%=bedForm.getMasterRateTypeTbl().getPriorityZone()%>';
						document.getElementById("priorityzone1").disabled = true;
						document.getElementById("priorityzone2").disabled = true;
						document.getElementById("priorityzone3").disabled = true;
				<%	} %>
					
					document.getElementById("secPriorityZoneDesc").value = '<%=bedForm.getEpisodeDetailsTbl().getErPriorityDesc() %>';
				<%	if(bedForm.getEpisodeDetailsTbl().getErIsDisaster() !=null && bedForm.getEpisodeDetailsTbl().getErIsDisaster() == 1){%>
						document.getElementById("secDisasterFlag").checked = true;
					<%}else{%>
						document.getElementById("secDisasterFlag").checked = false;
						//document.getElementById("secDisasterFlag").disabled = true;
					<%}%>
					document.getElementById("primaryDisasterFlag").value = '<%=bedForm.getEpisodeDetailsTbl().getErIsDisaster()%>';
				<% 	if(bedForm.getEpisodeDetailsTbl().getErDisasterArea()!=null){%>
						enable();
						//document.getElementById("secDisasterFlag").disabled = true;
						document.getElementById("secDisaterArea").value = '<%=bedForm.getEpisodeDetailsTbl().getErDisasterArea()%>';
						//document.getElementById("secDisaterArea").readOnly = true;
				<%  } 
				  if(bedForm.getEpisodeDetailsTbl().getMasterErDisasterTypeTbl()!=null && bedForm.getEpisodeDetailsTbl().getMasterErDisasterTypeTbl().getErDisasterTypeId()!=null && !bedForm.getEpisodeDetailsTbl().getMasterErDisasterTypeTbl().getErDisasterTypeId().equals("")){%>
						document.getElementById("primaryDisasterTypeId").value = '<%=bedForm.getEpisodeDetailsTbl().getMasterErDisasterTypeTbl().getErDisasterTypeId()%>';
						document.getElementById("disasterTypeId").value = '<%=bedForm.getEpisodeDetailsTbl().getMasterErDisasterTypeTbl().getErDisasterTypeId()%>';
						//$("select[name='disasterTypeId'] option[value='<%=bedForm.getEpisodeDetailsTbl().getMasterErDisasterTypeTbl().getErDisasterTypeId()%>']").attr("selected", true);
						//$("select[name='disasterTypeId'] option[value!='<%=bedForm.getEpisodeDetailsTbl().getMasterErDisasterTypeTbl()%>']").attr("disabled","disabled");
				<%	} %>
					$("select[name='treatmentId'] option[value='<%=bedForm.getMasterRateTypeTbl().getRateTypeId()%>']").attr("selected", true);
					$("select[name='treatmentId'] option[value!='<%=bedForm.getMasterRateTypeTbl().getRateTypeId()%>']").attr("disabled","disabled");
					document.getElementById("bedId").value = '<%=bedForm.getMasterBedTbl().getBedName()%>';
					document.getElementById("bedId").readOnly = true;
					 $("#search").hide();
					 $("#getBed").hide();
					document.getElementById("bookingId").value = '<%=bedForm.getBookingId()%>';
				<%	if(bedForm.getPatientDetailsTbl()!=null && bedForm.getPatientDetailsTbl().getPatientId()!=null && !bedForm.getPatientDetailsTbl().getPatientId().equals("")){%>
						document.getElementById("patientId").value = '<%=bedForm.getPatientDetailsTbl().getPatientId()%>';
				<%	} 
					if(bedForm.getEpisodeDetailsTbl()!=null && bedForm.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && bedForm.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()!=null){%>
						document.getElementById("consultingDoctorAttending").value = '<%=bedForm.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()%>';
				<%	} 
					if(bedForm.getEpisodeDetailsTbl()!=null && bedForm.getEpisodeDetailsTbl().getEpisodeId()!=null){%>
						document.getElementById("episodeId").value = '<%=bedForm.getEpisodeDetailsTbl().getEpisodeId()%>';
				<%	} 
				} %>
		<%}%>
				
			
		<%		if(request.getAttribute("status")!=null){
					String status=(String)request.getAttribute("status");
					if(status == "Triage Details Saved Successfully"){
							if(request.getAttribute("patientId") != null && request.getAttribute("episodeId")!=null){%>
								document.getElementById("patientId").value = '<%=request.getAttribute("patientId")%>';
								document.getElementById("episodeId").value = '<%=request.getAttribute("episodeId")%>';
						<%	} %>
						$('<div></div>').appendTo('body')
							.html('<div><h5><%=status%> <br> Do you want to Proceed Patient Chart details?</h5></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									Close: function () {
										if (window.opener.document.getElementById('wList').value == "doctorWL") {
												window.opener.getEmgPatients();
										}else{
											window.opener.getNurseList();
										}
										$(this).dialog("close");
									},PatientChart: function () {
										//alert(document.getElementById("patientId").value+"-----------");
										var url='doctorWorkListAction.do?dispatch=dwlClinicalRecord&patientId='+document.getElementById("patientId").value+'&episodeId='+document.getElementById("episodeId").value;
										var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
										targetWin.focus();
										if (window.opener.document.getElementById('wList').value == "doctorWL") {
												window.opener.getEmgPatients();
										}else{
											window.opener.getNurseList();
										}
										$(this).dialog("close");
										//patientChart();
										
									}
								},
								close: function (event, ui) {
									$(this).remove();
									window.close();
									if (window.opener.document.getElementById('wList').value == "doctorWL") {
											window.opener.getEmgPatients();
									}else{
										window.opener.getNurseList();
									}
								}
						});
			<%		}else{ %>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Secondary Triage Details', 
							message:  '<%=status%>', 
							timeout:   4000 
						});
			<%		}	
				}  %>
			
		}
		
$(document).ready(function() {
			// binds form submission and fields to the validation engine
			$("#secondaryTriage").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
        });	
		function getBedDetailsTri() {
			var patientId			=	document.getElementById("patientId").value;
			var payer="";
			var customerGrp="";
			if(patientId == "") {
				alert("Please Select Patient");
				return false;
			}
			if(document.getElementById('bedId').value != "") {
				return false;
			}
			xmlHttp					=	GetXmlHttpObject();
			if(xmlHttp == null) {
				alert ("Your browser does not support AJAX!");
				return;
			} else {
				var url        		=   "ajaxAction.do?dispatch=getBedDetails&patientId="+patientId+"&payer="+payer+"&customerGrp="+customerGrp;
				xmlHttp.onreadystatechange	=	getBedandWardDetails1;
				xmlHttp.open("GET",url,true);
				xmlHttp.send(null);
				jQuery.blockUI({ css: { border: 'none', 
										padding: '10px', 
										backgroundColor: '#000', 
										'-webkit-border-radius': '10px', 
										'-moz-border-radius': '10px', 
										opacity: .5, 
										color: '#fff'
									} });
			}
		}
		function getBedandWardDetails1() { 
			if (xmlHttp.readyState == 4) { 
				var results			=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
				if(results.childNodes[0]!=null){
					var items		=	results.childNodes[0].nodeValue.split(",");
					if(items[0] == "0" && items[1] == "0" && items[2] == "0" && items[3] == "0") {
						//alert("Bed is not booked for Current Date");
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'Bed is not booked for Current Date', 
							timeout:   6000 
						});
					} else if(items[4] == "0"){
						alert("Bed Price is not configured for this payer");
					}else{
						document.getElementById('bedId').value			=	items[0];
					}
				}
				jQuery.unblockUI();
			}
		}
		function set(target){
			document.secondaryTriage.dispatch.value=target;				
		}
		function getPriority(val) {
			if(val == 'R') {
				document.getElementById('secPriorityZoneDesc').value = "Critical";
			}else if(val == 'Y') {
				document.getElementById('secPriorityZoneDesc').value = "Urgent";
			}else {
				document.getElementById('secPriorityZoneDesc').value = "Non-critical";
			}
		}
		function enable1() {
			if(document.getElementById("reAssignBed").checked){
				$("#doNotAssignId").hide();
				document.getElementById("priorityzone1").checked=false;
				document.getElementById("priorityzone2").checked=false;
				document.getElementById("priorityzone3").checked=false;
				document.getElementById("priorityzone1").disabled = false;
				document.getElementById("priorityzone2").disabled = false;
				document.getElementById("priorityzone3").disabled = false;
				document.getElementById("secPriorityZoneDesc").value="";
				//document.getElementById("secDisasterFlag").checked = false;
				//enable();
				//document.getElementById("secDisasterFlag").disabled = false;
				//document.getElementById("secDisaterArea").value="";
				//document.getElementById("secDisaterArea").readOnly=false;
				<%if(bedForm.getEpisodeDetailsTbl()!=null && bedForm.getEpisodeDetailsTbl().getMasterErDisasterTypeTbl()!=null && bedForm.getEpisodeDetailsTbl().getMasterErDisasterTypeTbl().getErDisasterTypeId()!= null){%>
				//	$("select[name='disasterTypeId'] option[value='<%=bedForm.getEpisodeDetailsTbl().getMasterErDisasterTypeTbl().getErDisasterTypeId()%>']").attr("selected", true);
				//	$("select[name='disasterTypeId'] option[value!='<%=bedForm.getEpisodeDetailsTbl().getMasterErDisasterTypeTbl()%>']").attr("disabled",false);
				<%}%>
				//document.getElementById("disasterTypeId").value="";
				<%if(bedForm.getMasterRateTypeTbl()!=null && bedForm.getMasterRateTypeTbl().getRateTypeId()!=null){%>
					$("select[name='treatmentId'] option[value='<%=bedForm.getMasterRateTypeTbl().getRateTypeId()%>']").attr(true);
					$("select[name='treatmentId'] option[value!='<%=bedForm.getMasterRateTypeTbl().getRateTypeId()%>']").attr("disabled",false);
				<%}%>
				document.getElementById("treatmentId").value="";
				document.getElementById("bedId").value="";
				document.getElementById("bedId").readOnly=false;
				 $("#search").show();
				 $("#getBed").show();
			}
		}
		function enable() {
			if(document.getElementById("secDisasterFlag").checked ) {
				document.getElementById("check").style.display="table-row";
			}else{
				document.getElementById("check").style.display="none";
			}
			if(document.getElementById("secDtlsInjury").checked){
				document.getElementById("injuryCheck").style.display="table-row";
				document.getElementById("injuryCheck1").style.display="table-row";
			}
			else{
				document.getElementById("injuryCheck").style.display="none";
				document.getElementById("injuryCheck1").style.display="none";
			}
			if(document.getElementById("secMlcFlag").checked){
				document.getElementById("mlcCheck").style.display="table-row";
			}
			else {
				document.getElementById("mlcCheck").style.display="none";
			} 
		}
		function MM_openBrWindow(theURL,winName,features) {
			var treatmentId=document.getElementById("treatmentId").value;
			var fromSndryTriage = document.getElementById("fromSndryTriage").value;
			var bookingId = document.getElementById("bookingId").value;
			var priorityZone;
			if(document.getElementById('priorityzone1').checked){
				priorityZone = document.getElementById('priorityzone1').value;
			}else if(document.getElementById('priorityzone2').checked){
				priorityZone = document.getElementById('priorityzone2').value;
			}else{
				priorityZone = document.getElementById('priorityzone3').value;
			}
			if(document.getElementById("priorityzone1").checked || document.getElementById("priorityzone2").checked|| document.getElementById("priorityzone3").checked){
				var transferValidate = $('#secondaryTriage').validationEngine('validate');
				if(transferValidate){
					theURL = theURL +'?dispatch=emergencyBedSearch&treatmentId='+treatmentId+'&fromSndryTriage='+fromSndryTriage+'&priorityZone='+priorityZone;
					var targetWin = window.open(theURL,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
					//targetWin.focus();
				}else{
					return false;
				}
			}else{
				jQuery.blockUI({ 
						theme:     true, 
						title:    'Secondary Triage', 
						message:  'Please Select priority Zone First', 
						timeout:   3000 
					});
			}
			
		}
		function dateFormat(date, format) {
			// Calculate date parts and replace instances in format string accordingly
			format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
			format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
			format = format.replace("YYYY", date.getFullYear());
			return format;
		}
		function closeForm(){
			window.close();
		}
		
		function donotAssign(){
			document.getElementById("priorityzone1").checked=false;
			document.getElementById("priorityzone2").checked=false;
			document.getElementById("priorityzone3").checked=false;
			document.getElementById("secPriorityZoneDesc").value="";
			document.getElementById("treatmentId").value="";
			document.getElementById("bedId").value="";
			$("#reAssignId").hide();
			$("#priorityId").hide();
			$("#bedDetailsTrId").hide();
		}
		function validations(target) {
			if(document.getElementById("reAssignBed").checked && document.getElementById('bedId').value == ""){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Secondary Triage', 
					message:  'Bed/Bay Number is Required', 
					timeout:   3000 
				});
				return false;
			}
			var formStatus = $('#secondaryTriage').validationEngine('validate');
			if(!formStatus) {
				return false;
			}
			set(target);
			return true;
		
		}
function checkQuote() {
                    if(event.keyCode == 13) {//enter
                    event.keyCode = 0;
                    return false;
                    }       
		}
		
		</script>
</head>
<body>
<div id="content">            
	<div id="wrapper">
		<div style="" id="titletxt">
			<h3>Triage Details</h3>    
		</div>
		<form name="secondaryTriage"  id="secondaryTriage" method="post" action="episodeSndTriage.do">
			<table width="100%" border="0" style="display:table">
				<tr id="reAssignId">
					<td align="right"><label>Re Assign Bed</label></td>
					<td><input type="checkbox" class="input_field_medium" id="reAssignBed" name="reAssignBed" onkeypress="return checkQuote();" onclick="enable1()" /></td>
				</tr>
				<tr id="doNotAssignId">
					<td align="right"><label>Do Not Assign Bed</label></td>
					<td><input type="checkbox" class="input_field_medium" id="donotAssignBed" name="donotAssignBed" onkeypress="return checkQuote();" onclick="donotAssign()" /></td>
				</tr>
				<tr id="priorityId">
					<td align="right">Priority Zone<span class="mandatory">*</span></td>
					<td>
						<input type="radio" name="secPriorityZone"  id="priorityzone1" value="R" onclick="getPriority(this.value); getPriorityZone('treatmentId',this.value);" />Red
						<input type="radio" name="secPriorityZone"  id="priorityzone2" value="Y" onclick="getPriority(this.value); getPriorityZone('treatmentId',this.value);" />Yellow
						<input type="radio" name="secPriorityZone"  id="priorityzone3" value="G" onclick="getPriority(this.value); getPriorityZone('treatmentId',this.value);" />Green
					</td>
					<td align="right"><label>Priority</label></td>
					<td><input  type="text" id="secPriorityZoneDesc" name="secPriorityZoneDesc" onkeypress="return checkQuote();" class="input_field_medium" value="" size="10" readOnly /></td>
				</tr>
				<tr>
					<td align="right"><label>Disaster</label></td>
					<td><input type="checkbox" class="input_field_medium" id="secDisasterFlag" name="secDisasterFlag" onkeypress="return checkQuote();" onclick="enable();" /></td>
				</tr>
				<TR  style="display:none" id="check" >
					<td align=right><label>Disaster Area</label><span class="mandatory">*</span></td>
					<td><input  type="text" id="secDisaterArea" name="secDisaterArea" onkeypress="return checkQuote();" class="input_field_medium validate[required]"/></td>	
					<td align="right"><label>Disaster Type</label><span class="mandatory">*</span></td>
					<td><select class="input_field_mdropdown validate[required]" id="disasterTypeId" name="disasterTypeId">            
							<option value="">Select</option>
							<% try{
									Hashtable ht = util.getDisasterTypeList();  
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; 
									String desc="";
									int disasterTypeId=0;
									for(int i=0;i<listOfIds.size();i++){
										id 			= 	Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();%>
											<option value="<%=id%>"> <%=desc%></option>
							<%  	}	
								}catch(Exception ex){
									ex.printStackTrace();
								} %>									  
					</select>
					</td>
				</TR>
				<tr id="bedDetailsTrId">
					<td align="right">Treatment area<span class="mandatory">*</span></td>
					<td> <select class="input_field_mdropdown validate[required]" id="treatmentId" onkeypress="return checkQuote();" name="treatmentId">            
							<option value="">Select</option>
							<% try{
									Hashtable ht = util.getRateTypeList();  
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; 
									String desc="";
									int treatmentId=0;
									for(int i=0;i<listOfIds.size();i++){
										id 			= 	Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();%>
											<option value="<%=id%>"> <%=desc%></option>
							<%  	}	
								}catch(Exception ex){
									ex.printStackTrace();
								} %>	
						</select>
					</td>
					<td align=right><label>Bed/Bay Number</label></td>
					<td><input  type="text" id="bedId" name="bedId"  size="10" onkeypress="return checkQuote();" class="input_field_medium"/>
						<input type="button"  name="search" id="search" value="Search" onclick="MM_openBrWindow('bookBedSFSAction.do','123','width=600,height=400,scrollbars=Yes'); $('#emergencybookbed').validationEngine();"/>
						<input type="button" id="getBed" name="getBed" value="Get Bed Details" onClick="getBedDetailsTri();"/>
					</td>	
				</tr>
				<tr>
					<td align="right"><label>Presenting Problem</label></td>
					<td><textarea id="secPreentingPrblm" name="secPreentingPrblm" onkeypress="return checkQuote();" rows="3" cols="40"></textarea></td>
				</tr>
				<tr align="center">
					<td colspan="11" align="left"><fieldset class="step"><legend>Trauma/Injury Details</legend></fieldset></td>
				</tr>
				<tr>
					<td align="right"><label>Details of Trauma/Injury</label></td>
					<td><input type="checkbox" class="input_field_medium" id="secDtlsInjury" name="secDtlsInjury" onkeypress="return checkQuote();" onclick="enable()" /></td>
				</tr>
				<TR style="display:none" id="injuryCheck" >
					
						<td align=right><label>Mechanism of Injury</label><span class="mandatory">*</span></td>
						<td> <select class="input_field_mdropdown validate[required]" id="injuryId" name="injuryId">            
								<option value="">Select</option>
						<% 		try{
									Hashtable ht = util.getMechanismInjuryList();  
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; 
									String desc="";
									int injuryId=0;
									for(int i=0;i<listOfIds.size();i++){
										id 			= 	Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();%>
											<option value="<%=id%>"> <%=desc%></option>
							<%  	}	
								}catch(Exception ex){
									ex.printStackTrace();
								} %>	
								</select>
						</td>
						<td align=right><label>Date & Time of Accident</label><span class="mandatory">*</span></td>
						<td><input type="text" class="input_field_medium validate[required,custom[custdate],past[now]]text-input datepicker" id="secDateAccident1" maxlength="10" name="secDateAccident1" />
							-<input type="text" class="input_field_medium validate[required]" id="secTimeAccident1" name="secTimeAccident1" />
						</td>
					
				</TR>
				<TR style="display:none" id="injuryCheck1">
						<td align="right"><label>Place of Accident</label><span class="mandatory">*</span></td>
						<td><textarea id="secPlaceOfAccident" class="input_field_medium validate[required]" name="secPlaceOfAccident" onkeypress="return checkQuote();"  rows="3" cols="40"></textarea></td>
					
				</TR>
				<tr align="center">
					<td colspan="11" align="left"><fieldset class="step"><legend>MLC Details</legend></fieldset></td>
				</tr>
				<tr>
					<td align="right"><label>MLC</label></td>
					<td><input type="checkbox" class="input_field_medium" id="secMlcFlag" name="secMlcFlag" onclick="enable()" /></td>
				</tr>
				<TR  style="display:none" id="mlcCheck" >
					<td align=right><label>MLC No</label><span class="mandatory">*</span></td>
					<td><input  type="text" id="secMlcNo" name="secMlcNo" class="input_field_medium validate[required]"/></td>	
					<td align="right"><label>MLC Type</label><span class="mandatory">*</span></td>
					<td><select class="input_field_mdropdown validate[required]" id="mlcTypeId" name="mlcTypeId">            
							<option value="">Select</option>
							<% try{
									Hashtable ht = util.getMlcTypeList();  
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; 
									String desc="";
									int mlcTypeId=0;
									for(int i=0;i<listOfIds.size();i++){
										id 			= 	Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();%>
											<option value="<%=id%>"> <%=desc%></option>
							<%  	}	
								}catch(Exception ex){
									ex.printStackTrace();
								} %>										  
						</select>
					</td>
				</TR>
				<tr>
					<td align="right"><label>Police Report No</label></td>
					<td><input  type="text" id="secPoliceRprtNo" name="secPoliceRprtNo" class="input_field_medium" onkeypress="return checkQuote();" value=""/></td>
					<td align="right"><label>Police Station Details</label></td>
					<td><textarea id="secPoliceStnDtls" name="secPoliceStnDtls" onkeypress="return checkQuote();" rows="3" cols="40"></textarea></td>
				</tr>
				<tr>
				<td colspan="4" align="right">
				<%	if(request.getAttribute("buttonText")!=null){	
						if(request.getAttribute("buttonText").equals("close")){ %>
							<input name="close" type="button" value="Close" id="close" onclick="closeForm()"/></td>
				<%		}
					}else{	%>
						<input type="submit" name="save" value="Save" onclick="return validations('saveSecondaryTriage')"/></td>
				<%	}	%>
				</tr>
				<input type="hidden" name="dispatch" id="dispatch"/>
				<input type="hidden" name="bookingId" id="bookingId"/>
				<input type="hidden" name="patientId" id="patientId"/>
				<input type="hidden" name="episodeId" id="episodeId"/>
				<input type="hidden" name="primaryPriorityzone" id="primaryPriorityzone"/>
				<input type="hidden" name="primaryDisasterFlag" id="primaryDisasterFlag"/>
				<input type="hidden" name="primaryDisasterTypeId" id="primaryDisasterTypeId"/>
				<input type="hidden" name="consultingDoctorAttending" id="consultingDoctorAttending"/>
				<input type="hidden" name="fromSndryTriage" id="fromSndryTriage" value="secondaryTriage"/>
			</table>
		</form>
	</div>
</div>
</body>
</html>