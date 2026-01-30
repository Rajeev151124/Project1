<%@page import="com.cgsl.neura.bean.EpisodeDocumentsUploadTbl"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodePayerPlanTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodeTagTbl"%>
<%@ page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@ page import="com.cgsl.neura.bean.RoleBasedDiscountTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import ="java.text.DecimalFormat" %>
<%@ page import ="java.text.NumberFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%  Utility util = Utility.getInstance(); 
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy hh:mm a");
	SimpleDateFormat dateFormatt 	= 	new SimpleDateFormat(util.getDateFormat());
	long serverTime 			=	System.currentTimeMillis(); // Get current server time.
	java.util.Date resultdate 	=	new java.util.Date(serverTime);
	String currentDate			=	sdf.format(resultdate);	
	Hashtable employeeListHt		 = 	util.getEmployeeListForEncounter();
	Hashtable nursingListHt		 = 	util.getNursingStationListForOp();
	Hashtable bedListHt		 = 	util.getBedListForOp();
	Hashtable departmentByCondListHt = 	util.getDepartmentListByCondition();
    NumberFormat formatter 	=	new DecimalFormat("#0.00"); 
    TokenProcessor tp		=	TokenProcessor.getInstance();
    tp.saveToken(request);
    String orderName		=	"";
	String procDoctorId		=	"";
    HttpSession userSession	=	request.getSession(false);
    if(userSession.getAttribute("LoginUser") != null) {
		orderName			=	userSession.getAttribute("LoginUser").toString();
    } %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page"/>
<jsp:useBean id="tag" class="com.cgsl.neura.bean.EpisodeTagTbl" scope="page"/>
	<head>   
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/episodeScript.js"></script>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<style>
		
			.suggestionsBox {
				position: relative;
				left: 0px;
				margin: 10px 0px 0px 0px;
				width: 200px;
				color: black;
				top: 936px;
				font:Arial, Helvetica, sans-serif;
				font-size:10;
				font-style:inherit
			}
			
			.suggestionList {
				margin: 0px;
				padding: 0px;
				background-color:#AECAF7;
				border:ridge;
				border-color:#CCCCCC;
			}
			
			.suggestionList li {
				margin: 0px 0px 3px 0px;
				padding: 3px;
				cursor: pointer;
			}
			
			.suggestionList li:hover {
				background-color: #659CD8;
			}
			
			{
				background-color: #659CD8;
			}
			
			#afocus:active, #afocus:focus { outline: blue thin dotted; }
			.ttip {
				position: absolute;
				width: 350px;
				color: #fff;
				padding: 20px;
				-webkit-box-shadow: 0 1px 2px #303030;
				-moz-box-shadow: 0 1px 2px #303030;
				box-shadow: 0 1px 2px #303030;
				border-radius: 8px 8px 8px 8px;
				-moz-border-radius: 8px 8px 8px 8px;
				-webkit-border-radius: 8px 8px 8px 8px;
				-o-border-radius: 8px 8px 8px 8px;
				/*background-image:-moz-linear-gradient(top, #FFFFFF, #7463AA);
				background-image: -webkit-gradient(linear, left top, left bottom, from(#F45000), to(#FF8000));
				filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#F45000', endColorstr='#FF8000', GradientType=0);*/
				background-color:#a7cfe8;
				display: none
			}
			.large {
				display: none;
				position: absolute;
				background: #FFFFFF;
				padding: 0px;
				z-index: 10;
				min-height: 0px;
				min-width: 0px;
				color: #336699;
			}.pointerEvents{
                pointer-events:none !important;
                }
			
		</style>
		<script>
		    function changeAttendingDR(){
			      document.getElementById('consultingDoctorAttending').value = "";					
		     }	
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
			 }, 3000);
				document.saveForm.dispatch.value				=	target;
				var formStatus=$('#saveForm').validationEngine('validate');
				if (formStatus && document.getElementById('serviceTblLength').value >= 0){
				var a	=	document.getElementById('serviceTblLength').value; var b;
				for(b=1; b<=a;b++) {if(document.getElementById('txtRow1'+b).checked == true) {document.getElementById('txtRow1'+b).disabled = false;}}}
				if(target=='reset' || target=='getLastEpisodeDetails'){
					$("#saveForm")[0].submit();
				}
				
			}
			
			function disableMenuItems(){
				if(document.getElementById("episodeType").value !=''){
					$("#episodeType option[value='"+document.getElementById("episodeType").value+"']").attr("selected","selected");
					$("#episodeType option[value!='"+document.getElementById("episodeType").value+"']").attr("disabled","disabled");
				}
			}
			
			function getPriority(val) { 
				if(val == 'R') {
					document.getElementById('erPriorityDesc').value = "Critical";
					document.getElementById('treatmentAreaRow').style.display = "table-row";
				}else if(val == 'Y') {
					document.getElementById('erPriorityDesc').value = "Urgent";
					document.getElementById('treatmentAreaRow').style.display = "table-row";
				}else {
					document.getElementById('erPriorityDesc').value = "Non-critical";
					document.getElementById('treatmentAreaRow').style.display = "table-row";
				}
			}
				function dynamicCal(iteration) {
			$('#chequeDate'+iteration).datepicker({ 
				minDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true
			});
		}
		
			function previouseConsultation1() {
				var patientId			=	document.getElementById("patientId").value;
				//alert(patientId+"4565");
				window.open('previouseConsultation.jsp?patientId='+patientId+'','','width=458,height=444,left=850,top=100,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
			}
			function getSchedulingDetails(val) { 
				if(val == 'Walkin') {
					document.getElementById('schedulingId').value = "";
					document.getElementById('schedulFrom').value = "";
					document.getElementById('schedulTo').value = "";
					document.getElementById("schFromTO").style.display='none';
					document.getElementById("schFromTO1").style.display='none';
					document.getElementById("schFromTO2").style.display='none';
					
				}else {
					var schedulePatientId	= document.getElementById('patientId').value;
					if(schedulePatientId !=""){
					  $.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getSchedulingDetailsOfPatient&schedulePatientId="+schedulePatientId,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
										document.getElementById("schFromTO").style.display='table-cell';
										document.getElementById("schFromTO1").style.display='table-cell';
										document.getElementById("schFromTO2").style.display='table-cell';
										document.getElementById("schedulingId").value=data.schId;
										document.getElementById("schedulFrom").value=data.scFrom;
										document.getElementById("schedulTo").value=data.scTo;
										document.getElementById("otScheduleDoctorRow").style.display='table-row';
										document.getElementById("schedulingSplty").value=data.speciality;
										document.getElementById("schedulingDoctor").value=data.doctor;
										
								});
							}else{
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Episode', 
									message:  'No Schedule For Today', 
									timeout:   2000 
								});
								document.getElementById("walkin1").click();				
							}
						}
					});
				
					}else{
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'Please Select PatientId', 
							timeout:   2000 
						});
						return false;
					}
				}
				
			}
			
			function enable() {
				if(document.getElementById("erIsDisaster").checked ) {
					document.getElementById("check").style.display="table-row";
				}else {
					document.getElementById("check").style.display="none";
				} 
			}
			
			function emergencyBookCheck(){
				var patEmgId	  =		document.getElementById('patientId').value;
				var consulAttDoc  =		document.getElementById('consultingDoctorAttending').value;
				var treatMentId	  =		document.getElementById('treatmentId').value;
				var priorityZone;
				if(document.getElementById('priorityzone1').checked){
					priorityZone = document.getElementById('priorityzone1').value;
				}else if(document.getElementById('priorityzone2').checked){
					priorityZone = document.getElementById('priorityzone2').value;
				}else{
					priorityZone = document.getElementById('priorityzone3').value;
				}
				//var episodeType	  =		document.getElementById('episodeType').value;
				if(patEmgId == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Please Select PatientID', 
						timeout:   3000 
					});
					return false;
				} 
				if(consulAttDoc == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Please Select Attending Doctor', 
						timeout:   3000 
					});
					return false;
				}if(treatMentId == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Please Select Treatment Area', 
						timeout:   3000 
					});
					return false;
				}
				  MM_openBrWindow('bookBedSFSAction.do','123','width=400,height=300,scrollbars=Yes',consulAttDoc,treatMentId,patEmgId,priorityZone); 
			}
			
			function MM_openBrWindow(theURL,winName,features,docAttendingID,treatId,patEmgId,priorityZone) {
				//var fromDate = dateFormat(new Date(), "DD/MM/YYYY");
				//var toDate = dateFormat(new Date(), "DD/MM/YYYY");
				theURL = theURL +'?dispatch=emergencyBedSearch&treatmentId='+ treatId+'&priorityZone='+priorityZone;
				var targetWin = window.open(theURL,'_blank','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
				
			}
			
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			// Patient SFS
			function GetValueFromChild(id,firstName,alias,gender,bloodGroup,DOB,age,mobile,city,country,state,pinCode) {
				document.getElementById("patientId").value		=	id;
				document.getElementById("patientName").value	=	firstName;
				// clearing bed Details
			//	document.getElementById('wardNumber').value 	=	"";
			//	document.getElementById('bedNumber').value 		=	"";
			}
			
			// materialSFS
			function getMaterialIdFromMaterialSFS(id,lineNo,name) {
				document.getElementById('serviceId').value		=	id;
				document.getElementById('serviceName').value	=	name;
				document.getElementById('serviceName').focus();
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {		
				if(pageURL == 'bookBedSFS.jsp') {
					if(document.getElementById('wardNumber').value != "" && document.getElementById('bedNumber').value != "") {
						var bed	=	document.getElementById('bedNumber').value;
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'Bed '+bed+ 'is Already Booked for the Patient', 
							timeout:   2000 
						});
						return false;
					}
				}
				if(criteria!=""){
					pageURL		=	""+pageURL+"?criteria="+criteria;
				}
				//var pageURL		=	""+pageURL+"?criteria="+criteria;
				var left 		= 	(screen.width/2)-(w/2)+85;
				var top 		= 	(screen.height/2)-(h/2)-32;
				var targetWin =window.open(pageURL,'_blank','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
				//var targetWin 	= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				//targetWin.focus();
			}
			
			function refMedium() {
				if(document.getElementById('referrelSourceId').value == '1001') {  //for direct
					document.getElementById('referenceValues').style.display	=	"none";
				} else {
					document.getElementById('referenceValues').style.display	=	"table-row";
				}
				document.getElementById('refDoctor').value 						= 	"";
				document.getElementById('refHospital').value 					= 	"";
			}
			function refSource(val) {
				if(val == "" || val=="1003") { 
					document.getElementById('referenceValues').style.display	=	"none";
					document.getElementById('refDoctor').value 						= 	"";
					document.getElementById('refHospital').value 					= 	"";
				} else {
					document.getElementById('referenceValues').style.display	=	"table-row";
				}
			}
			
			function showDocDept(val) {
				if(val == 'doctor') {
					document.getElementById('refMediumId').style.display	    =	"table-row";
					document.getElementById('refMediumOtherId').style.display	=	"none";
					document.getElementById('referenceMediumOthers').value = "";
				}else if(val == 'others') {
					document.getElementById('refMediumId').style.display	=	"none";
				//	document.getElementById('deptId').value = "";
					document.getElementById('refMediumOtherId').style.display	=	"table-row";
					document.getElementById('consultingDoctor').value = "";
				}
			}
			
			function episodeFields(epitype,update) {
				var patId = document.getElementById('patientId').value;
				if(epitype!="" && update=="" && (epitype=="emg" || epitype=="ipd" || epitype=="dac" )){
					//alert("bedcheck");
					var jqxhr = $.post("ajaxAction.do?dispatch=searchExistedBed&patientId="+patId, {success: function (data){} })
					.done(function(responseText) { 
						if(responseText !="null" && responseText !="") {
							jQuery.blockUI( { 
									theme:     true, 
									title:    'Episode', 
									message:  'Bed '+responseText+ ' is Already Booked for this Patient so you can create multiple encounters to all except IP,Emg & Daycare patients', 
									timeout:   5000 
								});
							document.getElementById("episodeType").value='';
							return false;	
							}
						});
				}
				disableMenuItems();
				if(epitype!="" && epitype!="emg" && update==""){
					getRateTypeForEpisodeType('rateTypeIdEpisode',epitype);
				}
				if((document.getElementById("episodeType").value == "opd")|| (document.getElementById("episodeType").value == "rtd")) {
				
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
					//ipd,emrg,daycare,
				//	document.getElementById("consultDocDeptId").style.display	=	"none";
					
					document.getElementById("visitTypes").style.display			=	"table-row";
					document.getElementById("bedValues").style.display			=	"none";
				//	document.getElementById("wardValues").style.display			=	"none";
				//	document.getElementById("tagValues").style.display			=	"none";
				//	document.getElementById("tagValues1").style.display			=	"none";
				//	document.getElementById("tagValues2").style.display			=	"none";
					//Services
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"table-row";
					document.getElementById("serviceHdrId").style.display		=	"none";
					//Pharmacy
					//document.getElementById("pharmacyTblHideIpd").style.display	=	"none";
					//document.getElementById("pharmacyTblHideIpdh").style.display=	"none";
					//procedure
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					//Health Check
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
					//for front end opd,daycare,emrg,ipd
					document.getElementById("consultDocDeptIdAttending").style.display	=	"table-row";
					document.getElementById('speDocChange').innerHTML		= 'Doctor';
					document.getElementById('speDeptChange').innerHTML		= 'Speciality';
					
					//document.getElementById("consultDocDeptIdAttending1").style.display	=	"table-row";
					//document.getElementById('speDocChange1').innerHTML		= 'Practitioner';
					//document.getElementById('speDeptChange1').innerHTML		= 'Speciality';
					
					//document.getElementById("consultDocDeptIdAttending2").style.display	=	"table-row";
					//document.getElementById('speDocChange2').innerHTML		= 'Practitioner';
					//document.getElementById('speDeptChange2').innerHTML		= 'Speciality';

					//emg
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display	=	"none";
				//	document.getElementById("rateTypeIdForDisp").style.display	=	"table-row";
					document.getElementById("otSchedule").style.display	=	"table-row";
					//document.getElementById("unassigned").style.display	=	"table-row";
					document.getElementById("nurseValues").style.display	=	"none";
				}else if((document.getElementById("episodeType").value == "ipd")) {
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
				//	document.getElementById("consultDocDeptId").style.display	=	"table-row";//ipd,daycare,emg
					document.getElementById("visitTypes").style.display			=	"none";
					document.getElementById("bedValues").style.display			=	"table-row";
				//	document.getElementById("wardValues").style.display			=	"table-row";
				//	document.getElementById("tagValues").style.display			=	"none";
				//	document.getElementById("tagValues1").style.display			=	"none";
				//	document.getElementById("tagValues2").style.display			=	"none";
					//Services
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"table-row";
					document.getElementById("serviceHdrId").style.display		=	"none";
					//Pharmacy
					//document.getElementById("pharmacyTblHideIpd").style.display	=	"none";
					//document.getElementById("pharmacyTblHideIpdh").style.display=	"none";
					//procedure 
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					//Health Check
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
					//for front end opd,daycare,emrg,ipd
					document.getElementById("consultDocDeptIdAttending").style.display	=	"table-row";
					document.getElementById('speDocChange').innerHTML		= 'Attending Doctor';
					document.getElementById('speDeptChange').innerHTML		= 'Speciality';
					//emg
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display	=	"none";
					//document.getElementById("rateTypeIdForDisp").style.display	=	"none";
					document.getElementById("otSchedule").style.display	=	"table-row";
				//	document.getElementById("unassigned").style.display	=	"none";
				//	document.querySelector(".opEpiId").style.display	=	"table-row";
					document.getElementById("nurseValues").style.display	=	"table-row";
				}else if((document.getElementById("episodeType").value == "dac")) {
					document.getElementById("dayCareValues").style.display	=	"table-row";					
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
				//	document.getElementById("consultDocDeptId").style.display	=	"table-row";
					document.getElementById("visitTypes").style.display			=	"none";
					document.getElementById("bedValues").style.display			=	"table-row";
				//	document.getElementById("wardValues").style.display			=	"table-row";
				//	document.getElementById("tagValues").style.display			=	"none";
				//	document.getElementById("tagValues1").style.display			=	"none";
				//	document.getElementById("tagValues2").style.display			=	"none";
					//for front end opd,daycare,emrg,ipd
					document.getElementById("consultDocDeptIdAttending").style.display	=	"table-row";//for front end opd,daycare,emrg,ipd
					document.getElementById('speDocChange').innerHTML		= 'Attending Doctor';
					document.getElementById('speDeptChange').innerHTML		= 'Speciality';
					//Services
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"table-row";
					document.getElementById("serviceHdrId").style.display		=	"none";
					//Pharmacy
					//document.getElementById("pharmacyTblHideIpd").style.display	=	"none";
					//document.getElementById("pharmacyTblHideIpdh").style.display=	"none";
					//procedure
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					//Health Check
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
					//emg
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display	=	"none";
				//	document.getElementById("rateTypeIdForDisp").style.display	=	"none";
					document.getElementById("otSchedule").style.display	=	"table-row";
				//	document.getElementById("unassigned").style.display	=	"none";
					 document.getElementById("nurseValues").style.display	=	"none";
				}else if(document.getElementById("episodeType").value == "emg") {
					document.getElementById("visitTypes").style.display			=	"none";
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
					document.getElementById("bedValues").style.display			=	"table-row";
				//	document.getElementById("wardValues").style.display			=	"table-row";
				//	document.getElementById("tagValues").style.display			=	"table-row";
				//	document.getElementById("tagValues1").style.display			=	"table-row";
				//	document.getElementById("tagValues2").style.display			=	"table-row";
					//Services
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"table-row";
					document.getElementById("serviceHdrId").style.display		=	"none";
					//Pharmacy
					//document.getElementById("pharmacyTblHideIpd").style.display	=	"none";
					//document.getElementById("pharmacyTblHideIpdh").style.display=	"none";
					//procedure
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					//Health Check
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
				//	document.getElementById("consultDocDeptId").style.display	=	"table-row";
					//for front end opd,daycare,emrg,ipd
					document.getElementById("consultDocDeptIdAttending").style.display	=	"table-row";
					document.getElementById('speDocChange').innerHTML		= 'Attending Doctor';
					document.getElementById('speDeptChange').innerHTML		= 'Speciality';
					//emg
					document.getElementById("primatyTriageId").style.display	=	"table-row";
					document.getElementById("visitDetailsId").style.display		=	"table-row";
					document.getElementById("bedValues").style.display			=	"none";
				//	document.getElementById("wardValues").style.display			=	"none";
				//	document.getElementById("rateTypeIdForDisp").style.display	=	"none";
					document.getElementById("otSchedule").style.display	=	"table-row";
				//	document.getElementById("unassigned").style.display	=	"none";
					document.getElementById("nurseValues").style.display	=	"none";
				}else if(document.getElementById("episodeType").value == "proc") {
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
				//	document.getElementById("consultDocDeptId").style.display	=	"none";
					document.getElementById("visitTypes").style.display			=	"none";
					document.getElementById("bedValues").style.display			=	"none";
				//	document.getElementById("wardValues").style.display			=	"none";
				//	document.getElementById("tagValues").style.display			=	"none";
				//	document.getElementById("tagValues1").style.display			=	"none";
				//	document.getElementById("tagValues2").style.display			=	"none";
					//procedure
					document.getElementById("proceduresRowId").style.display	=	"table-row";
					document.getElementById("procedureSerTowId").style.display	=	"table-row";
					document.getElementById("procedureSerTowId1").style.display	=	"table-row";
					//Services
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"none";
					document.getElementById("serviceHdrId").style.display		=	"none";
					//Pharmacy
					//document.getElementById("pharmacyTblHideIpd").style.display	=	"none";
					//document.getElementById("pharmacyTblHideIpdh").style.display=	"none";
					//Health Check
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
					//for front end opd,daycare,emrg,ipd
					document.getElementById("consultDocDeptIdAttending").style.display	=	"none";
					//emg
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display	=	"none";
				//	document.getElementById("rateTypeIdForDisp").style.display	=	"table-row";
					document.getElementById("otSchedule").style.display	=	"table-row";
				//	document.getElementById("unassigned").style.display	=	"none";
					document.getElementById("nurseValues").style.display	=	"none";
				}else if(document.getElementById("episodeType").value == "diag") {
					document.getElementById("changeType").disabled = true;
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
				//	document.getElementById("consultDocDeptId").style.display	=	"none";
					document.getElementById("visitTypes").style.display			=	"none";
					document.getElementById("bedValues").style.display			=	"none";
				//	document.getElementById("wardValues").style.display			=	"none";
				//	document.getElementById("tagValues").style.display			=	"none";
				//	document.getElementById("tagValues1").style.display			=	"none";
				//	document.getElementById("tagValues2").style.display			=	"none";
					//Services
					document.getElementById("serviceHideIpd").style.display		=	"table-row";
					document.getElementById("serviceHdrId1").style.display		=	"table-row";
					document.getElementById("serviceHdrId").style.display		=	"table-row";
					//document.getElementById("serviceTblFooter").style.display	=	"table-row";
					//Pharmacy
					//document.getElementById("pharmacyTblHideIpd").style.display	=	"none";
					//document.getElementById("pharmacyTblHideIpdh").style.display=	"none";
					//procedure
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					//Health Check
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
					//for front end opd,daycare,emrg,ipd
					document.getElementById("consultDocDeptIdAttending").style.display	=	"none";
					//emg
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display	=	"none";
				//	document.getElementById("rateTypeIdForDisp").style.display	=	"table-row";
					document.getElementById("otSchedule").style.display	=	"table-row";
				//	document.getElementById("unassigned").style.display	=	"none";
					document.getElementById("nurseValues").style.display	=	"none";
				}else if(document.getElementById("episodeType").value == "hlck") {
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
				//	document.getElementById("consultDocDeptId").style.display	=	"none";
					document.getElementById("visitTypes").style.display			=	"none";
					document.getElementById("bedValues").style.display			=	"none";
				//	document.getElementById("wardValues").style.display			=	"none";
				//	document.getElementById("tagValues").style.display			=	"none";
				//	document.getElementById("tagValues1").style.display			=	"none";
				//	document.getElementById("tagValues2").style.display			=	"none";
					//Services
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"none";
					document.getElementById("serviceHdrId").style.display		=	"none";
					//Pharmacy
					//document.getElementById("pharmacyTblHideIpd").style.display	=	"none";
					//document.getElementById("pharmacyTblHideIpdh").style.display=	"none";
					//procedure
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					//Health Check
					document.getElementById("healthCheckServiceId").style.display	=	"table-row";
					document.getElementById("healthCheckRowId1").style.display	=	"table-row";
					document.getElementById("healthCheckRowId").style.display	=	"table-row";
					//for front end opd,daycare,emrg,ipd
					document.getElementById("consultDocDeptIdAttending").style.display	=	"none";
					//emg
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display	=	"none";
				//	document.getElementById("rateTypeIdForDisp").style.display	=	"table-row";
					document.getElementById("otSchedule").style.display	=	"table-row";
				//	document.getElementById("unassigned").style.display	=	"none";
					 document.getElementById("nurseValues").style.display	=	"none";
				} else {
					document.getElementById("payerPlanAddButtonId").style.display	=	"none";
					document.getElementById("bedValues").style.display			=	"none";
				//	document.getElementById("wardValues").style.display			=	"none";
				//	document.getElementById("tagValues").style.display			=	"none";
				//	document.getElementById("tagValues1").style.display			=	"none";
				//	document.getElementById("tagValues2").style.display			=	"none";
					document.getElementById("visitTypes").style.display			=	"none";
					//Services
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"none";
					document.getElementById("serviceHdrId").style.display		=	"none";
					//Pharmacy
					//document.getElementById("pharmacyTblHideIpd").style.display	=	"none";
					//document.getElementById("pharmacyTblHideIpdh").style.display=	"none";
					//procedure
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					//Health Check
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
					//for front end opd,daycare,emrg,ipd
					document.getElementById("consultDocDeptIdAttending").style.display	=	"none";
				//	document.getElementById("consultDocDeptId").style.display	=	"none";
					//emg
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display		=	"none";
				//	document.getElementById("rateTypeIdForDisp").style.display	=	"none";
					document.getElementById("otSchedule").style.display	=	"none";
				//	document.getElementById("unassigned").style.display	=	"none";
					document.getElementById("nurseValues").style.display	=	"none";
				}
			}	
			
			function selfValidate(cg) {
				if(cg != "") {
					getPayerPlan(cg,'payerPlan1');
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Please Select Customer Group', 
						timeout:   2000 
					});
					//document.getElementById('customerGroup1').value		=	"";
					return false;
				}
				
				return true;
			}
			
			function checkPayerCheckBox(iteration,flag){
				var a=document.getElementById('payerTblLength').value;
				var b;
				if(document.getElementById('episodePayerPlan'+iteration).value != ""){//alert("========1======="+a);
					alert('You Cannt Change Active Payer');
					if(document.getElementById('payerCheck'+iteration).checked){
						document.getElementById('payerCheck'+iteration).checked=false
					}else{
						document.getElementById('payerCheck'+iteration).checked=true
					}
					return false;
				} else {//alert("========2======="+a);
					for(b=1;b<=a;b++){
						if(document.getElementById('payerCheck'+iteration).checked){
							if( iteration!=b && document.getElementById('payerCheck'+b).checked) {
								//alert('Please Select Only One Payer Plan');
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Episode', 
									message:  'Please Select Only One Payer Plan', 
									timeout:   3000 
								});
								document.getElementById('payerCheck'+iteration).checked=false;
								return false;
							}
						}
					}
				}
			}
			
			function addPayerRows() {
				var	epiTypeVal	=	document.getElementById('episodeType').value;
				var mlastRow	=	document.getElementById('payerTbl').rows.length-1;
				// set the textbox as readonly
				var tbl 		= 	document.getElementById('payerTbl');
				var lastRow	 	= 	tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration 	= 	lastRow;
				if(epiTypeVal=='opd' || epiTypeVal=='proc' || epiTypeVal=='hlck' || epiTypeVal=='diag'){
				   if(iteration > 2){
						//alert("You can not Add more than Two payer");
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'You can not Add more than Two payer', 
							timeout:   2000 
						});
						return false;
				   }
				}
				var row 		= 	tbl.insertRow(lastRow);
  				var cell0 		= 	row.insertCell(0);
				var textNode	= 	document.createTextNode(iteration);
				cell0.appendChild(textNode);
  				var cell1 		= 	row.insertCell(1);
				var el1 		= 	document.createElement('input');
				el1.type		=	'checkbox';
				el1.name 		= 	'payerCheck' + iteration;
				el1.id 			= 	'payerCheck' + iteration;
				el1.onclick=function(){checkPayerCheckBox(iteration,this.value)};
				cell1.appendChild(el1);
				//el1.checked		=	true;
				
  				var cell1a 		= 	row.insertCell(2);
				var el1 		= 	document.createElement('SELECT');
				el1.name 		= 	'customerGroup' + iteration;
				el1.id 			= 	'customerGroup' + iteration;
				el1.className	=	'input_field_mdropdown';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el1.options.add(objOption)				
	<% 			try {
					Hashtable ht				= 	util.getMsCustomerAccGroupList();
					ArrayList listOfIds 		=	(ArrayList)ht.get("Ids");
					String  id					=	""; 
					String desc					=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 						= 	listOfIds.get(i).toString();
						//if(id != 1001) {
							desc				= 	ht.get(id).toString(); %>
							var objOption1 		= 	document.createElement('option') ;  
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							el1.options.add(objOption1)
		<% 				//}
					} 
				} catch(Exception ex) {
					ex.printStackTrace();
				} 	%>
				el1.onchange	=	function (){getPayerPlan(this.value,'payerPlan'+iteration);policyDisable(iteration);};
				cell1a.appendChild(el1);
				var cell2 		= 	row.insertCell(3);
				var el2 		= 	document.createElement('SELECT') ;
				el2.name 		= 	'payerPlan' + iteration;
				el2.id 			= 	'payerPlan' + iteration;
				el2.className	=	'input_field_sdropdown';
				//el2.className	=	"input_field_mdropdown validate[required]";	
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el2.options.add(objOption) 
	<% 			try {
					Hashtable ht			=	 util.getCustomerListforAllTypesExceptGipsaPayer("");
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					String id				=	""; 
					String desc				=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 					= 	listOfIds.get(i).toString();
						desc 				= 	ht.get(id).toString();	%>
						var objOption1 		= 	document.createElement('option') ;  
						objOption1.text		=	"<%=desc%>"; 
						objOption1.value	=	"<%=id%>";
						el2.options.add(objOption1);
		<%	
	 				}
				} catch (Exception ex) {
					ex.printStackTrace();
				}	%>
				el2.onchange	=	function (){setTarrif(iteration);};
				cell2.appendChild(el2); 
				
				var cell21 		= 	row.insertCell(4);
				var el2a 		= 	document.createElement('SELECT') ;
				el2a.name 		= 	'insuranceComp' + iteration;
				el2a.id 		= 	'insuranceComp' + iteration;
				el2a.className	=	'input_field_mdropdown validate[required]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el2a.options.add(objOption) 
	<% 			try {
					Hashtable ht			=	 util.getPayerInsuranceCompanyList();
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					String id				=	""; 
					String desc				=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 					= 	listOfIds.get(i).toString();
						desc 				= 	ht.get(id).toString();	%>
						var objOption1 		= 	document.createElement('option') ;  
						objOption1.text		=	"<%=desc%>"; 
						objOption1.value	=	"<%=id%>";
						el2a.options.add(objOption1);
		<%	
	 				}
				} catch (Exception ex) {
					ex.printStackTrace();
				}	%>
				el2a.onchange	=	function (){getTarrif(iteration);};
				var el21 		= 	document.createElement('input');
				el21.type 		= 	'hidden';
				el21.name 		= 	'payerTarrif' + iteration;
				el21.id 		= 	'payerTarrif' + iteration;
				cell21.appendChild(el2a); 
				cell21.appendChild(el21); 
				
				var cell3 		= 	row.insertCell(5);
				var el3 		= 	document.createElement('input');
				el3.name 		= 	'policyNo' + iteration;
				el3.id 			= 	'policyNo' + iteration;
				el3.type 		= 	'text';
				el3.className	=	'input_field_small';
				cell3.appendChild(el3); 
				var cell4 		= 	row.insertCell(6);
				var el4 		= 	document.createElement('input');
				el4.type 		= 	'text';
				el4.name 		= 	'primaryInsurer' + iteration;
				el4.id 			= 	'primaryInsurer' + iteration;
				el4.className	=	'input_field_stext';
				cell4.appendChild(el4); 
				//Added for relationship
				var cell21 		= 	row.insertCell(7);
				var el2a 		= 	document.createElement('SELECT') ;
				el2a.name 		= 	'insurancerela' + iteration;
				el2a.id 		= 	'insurancerela' + iteration;
				el2a.className	=	'input_field_mdropdown validate[optional]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el2a.options.add(objOption) 
	<% 			try {
					Hashtable ht			=	 util.getRelationList();
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					Integer id				=	0; 
					String desc				=	"";
					int size=	listOfIds.size();
					for(int i=0;i<size;i++) {
						id 					= 	Integer.valueOf(listOfIds.get(i).toString());
						desc 				= 	ht.get(id).toString();	%>
						var objOption1 		= 	document.createElement('option') ;  
						objOption1.text		=	"<%=desc%>"; 
						objOption1.value	=	"<%=id%>";
						el2a.options.add(objOption1);
		<%	
	 				}
				} catch (Exception ex) {
					ex.printStackTrace();
				}	%>
				cell21.appendChild(el2a);
				var cell41 		= 	row.insertCell(8);
				var el41 		= 	document.createElement('input');
				el41.type 		= 	'text';
				el41.name 		= 	'validUpto' + iteration;
				el41.id 		= 	'validUpto' + iteration;
				el41.className	=	'input_field_small';
				el41.readOnly	=	true;
				cell41.appendChild(el41);
				
				var cell5 		= 	row.insertCell(9);
				var el5 		= 	document.createElement('input');
				el5.type 		= 	'text';
				el5.name 		= 	'rank' + iteration;
				el5.id 			= 	'rank' + iteration;
				//el5.maxlength	=	2;
				el5.className	=	'input_field_mdropdown validate[required]';
				//el5.className	=	'input_field_mdropdown validate[required]';
				el5.readOnly 	= 	false;
				cell5.appendChild(el5);
				
				var cell9 		= 	row.insertCell(10);
				var el9 		= 	document.createElement('input');
				el9.type 		= 	'text';
				el9.name 		= 	'alNo' + iteration;
				el9.id 			= 	'alNo' + iteration;
				//el5.maxlength	=	2;
				el9.className	=	'input_field_mdropdown validate[optional]';
				//el5.className	=	'input_field_mdropdown validate[required]';
				el9.readOnly 	= 	false;
				cell9.appendChild(el9);
				
				//Added by varshini
				
				var cell27 		= 	row.insertCell(11);
				var e27 		= 	document.createElement('input');
				e27.type 		= 	'text';
				e27.name 		= 	'employeeName' + iteration;
				e27.id 			= 	'employeeName' + iteration;
				e27.className	=	'input_field_mdropdown validate[optional]';
				cell27.appendChild(e27);
				
				
				var cell25 		= 	row.insertCell(12);
				var e25 		= 	document.createElement('input');
				e25.type 		= 	'text';
				e25.name 		= 	'claimIdNo' + iteration;
				e25.id 			= 	'claimIdNo' + iteration;
				e25.className	=	'input_field_mdropdown validate[optional]';
				cell25.appendChild(e25);
				
				var cell26		= 	row.insertCell(13);
				var e26 		= 	document.createElement('input');
				e26.type 		= 	'text';
				e26.name 		= 	'referredBy' + iteration;
				e26.id 			= 	'referredBy' + iteration;
				e26.className	=	'input_field_mdropdown validate[optional]';
				cell26.appendChild(e26);
				
				var cell6 		= 	row.insertCell(14);
				var el6 		= 	document.createElement('input');
				el6.type 		= 	'text';
				el6.name 		= 	'creditLimit' + iteration;
				el6.id 			= 	'creditLimit' + iteration;
				//el6.value		=   1000000;
				el6.maxlength	=	7;
				el6.className	=	'input_field_mdropdown validate[optional]';
				el6.setAttribute('class','input_field_medium validate[custom[amount],maxSize[9]]');
				cell6.appendChild(el6);
				
				var cell7 = row.insertCell(15);
				var el7= document.createElement('img');
				el7.name = 'del' + iteration;
				el7.id = 'del' + iteration;
				el7.src="images/delete.png";
				el7.onclick = function(){deleteRecordFromTablep(iteration)};
				cell7.appendChild(el7);
				
				var cell8 		= 	row.insertCell(16);
				var el8		= 	document.createElement('input');
				el8.type 		= 	'hidden';
				el8.name 		= 	'episodePayerPlan' + iteration;
				el8.id 			= 	'episodePayerPlan' + iteration;
				cell8.appendChild(el8);
				document.saveForm.payerTblLength.value		=	lastRow;
				dynCalendar(iteration);
				$('#saveForm').validationEngine();
			}
			//Newly Added for delete Payer Row
				function deleteRecordFromTablep(index) {
				console.log("index---"+index);
				var ind=parseInt(index);
				console.log("ind---"+ind);
				document.getElementById('del' + ind).onclick			=	"";
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
								document.getElementById('del' + ind).onclick			=	function(){deleteRecordFromTablep(index)};
							},
							Yes: function () {
								var length  	= 	document.getElementById('payerTblLength').value;
								document.getElementById("payerTbl").deleteRow(index);
								//console.log("len---"+length);
								//console.log("index---"+index);
								for(var i=index;i<(length); i++) {
								//console.log("i---"+i);
									(function(i) {
										var j	=	i-1;
										document.getElementById('customerGroup'+i).id		=	'customerGroup' + j;
										document.getElementById('customerGroup'+j).name	    =	'customerGroup' + j;
										document.getElementById('payerPlan'+i).id			=	'payerPlan' + j;
										document.getElementById('payerPlan'+j).name		    =	'payerPlan' + j;
										document.getElementById('payerCheck'+i).id			=	'payerCheck' + j;
										//console.log('uploads['+j+']');
										document.getElementById('payerCheck'+j).name		=	'payerCheck['+j+']';
										document.getElementById('payerPlan' + i).id			=	'payerPlan' + j;
										document.getElementById('payerPlan' + j).name		=	'payerPlan' + j;
										//document.getElementById('expiryDate' + j).setAttribute('class','input_field_medium validate[custom[custdate],past[now]] text-input datepicker');
										document.getElementById('insuranceComp' + i).id		=	'insuranceComp' + j;
										document.getElementById('insuranceComp' + j).name	=	'insuranceComp' + j;
										document.getElementById('payerTarrif'+i).id			=	'payerTarrif' + j;
										document.getElementById('payerTarrif'+j).name	    =	'payerTarrif' + j;
										document.getElementById('policyNo'+i).id			=	'policyNo' + j;
										document.getElementById('policyNo'+j).name	    	=	'policyNo' + j;
										document.getElementById('primaryInsurer'+i).id		=	'primaryInsurer' + j;
										document.getElementById('primaryInsurer'+j).name	=	'primaryInsurer' + j;
										document.getElementById('validUpto'+i).id			=	'validUpto' + j;
										document.getElementById('validUpto'+j).name	   		=	'validUpto' + j;
										document.getElementById('rank'+i).id				=	'rank' + j;
										document.getElementById('rank'+j).name	    		=	'rank' + j;
										document.getElementById('alNo'+i).id				=	'alNo' + j;
										document.getElementById('alNo'+j).name	    		=	'alNo' + j;
										document.getElementById('employeeName'+i).id		=	'employeeName' + j;
										document.getElementById('employeeName'+j).name	    =	'employeeName' + j;
										document.getElementById('claimIdNo'+i).id			=	'claimIdNo' + j;
										document.getElementById('claimIdNo'+j).name	    	=	'claimIdNo' + j;
										document.getElementById('referredBy'+i).id			=	'referredBy' + j;
										document.getElementById('referredBy'+j).name	    =	'referredBy' + j;
										document.getElementById('creditLimit'+i).id			=	'creditLimit' + j;
										document.getElementById('creditLimit'+j).name	    =	'creditLimit' + j;
										//document.getElementById('customerGroup'+i).id		=	'customerGroup' + j;
										//document.getElementById('customerGroup'+j).name	=	'customerGroup' + j;
										//document.getElementById('issueDate' + j).setAttribute('class','input_field_medium validate[custom[custdate],future[#startDate'+j+'],past[now]] text-input datepicker ');
										document.getElementById('del' + i).id				=	'del' + j;
										document.getElementById('del' + j).name				=	'del' + j;
										document.getElementById('sno' + i).id				=	'sno' + j;
										document.getElementById('sno' + j).name				=	'sno' + j;
										document.getElementById('sno' + j).innerHTML 		=	j+1;
										document.getElementById('del' + j).onclick			=	function(){deleteRecordFromTablep(j+1)};
										reArangeId(j+1);
										dynCalendar(j+1);
									}(i));
										
								}
								document.getElementById('payerTblLength').value				=	length-1;
								if(document.getElementById('payerTblLength').value == 0) {
									document.getElementById("payerTbl").deleteRow(0);
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('payerTblLength').value != 0){
								document.getElementById('del' + ind).onclick			=	function(){deleteRecordFromTablep(index)};
							}
						}
					});
			}

			
			function setTarrif(iteration){
				var payerGrp=document.getElementById('customerGroup'+iteration).value;
				var payer=document.getElementById('payerPlan'+iteration).value;
				if(payerGrp!='Z004'){
					document.getElementById('payerTarrif'+iteration).value=payer;
					document.getElementById('insuranceComp'+iteration).disabled=true;
				}else{
					document.getElementById('payerTarrif'+iteration).value="";
					document.getElementById('insuranceComp'+iteration).disabled=false;
					getInsuranceCompaniesByPayer(document.getElementById('payerPlan'+iteration).value,'insuranceComp'+iteration);
				}
			}
			
			function getTarrif(iteration){
				var payer=document.getElementById('payerPlan'+iteration).value;
				var insuranceId=document.getElementById('insuranceComp'+iteration).value;
				var jqxhr = $.post("ajaxAction.do?dispatch=getTarrifByPayerAndInsurance&payerId="+payer+"&insuranceId="+insuranceId, {type: "data",success: function (data) {	}	})
								.done(function(responseText) { 
									if(responseText!=""){
										document.getElementById('payerTarrif'+iteration).value=responseText;
									}else{
										jQuery.blockUI({ 
											theme:     true, 
											title:    'Encounter', 
											message:  'No Tarrif assigned for payer and insurance', 
											timeout:   3000 
										});
										document.getElementById('insuranceComp'+iteration).value='';
									}
									
								}) 
			}
			
			function policyDisable(iteration) {
				if(document.getElementById('customerGroup'+iteration).value == 'Z010') { //rate
					document.getElementById('policyNo'+iteration).style.display			=	"none";
					document.getElementById('policyNo'+iteration).value					=	"";
					document.getElementById('primaryInsurer'+iteration).value			=	"";
					document.getElementById('validUpto'+iteration).value				=	"";
					document.getElementById('primaryInsurer'+iteration).style.display	=	"none";
					document.getElementById('validUpto'+iteration).style.display		=	"none";
					document.getElementById('creditLimit'+iteration).style.display		=	"none";
					document.getElementById('rank'+iteration).value						=	"1";
					document.getElementById('rank'+iteration).readOnly					=	true;
					document.getElementById('alNo'+iteration).value						=	"1";
					document.getElementById('alNo'+iteration).readOnly					=	true;
					document.getElementById('employeeName'+iteration).style.display		=	"none";
					document.getElementById('claimIdNo'+iteration).style.display		=	"none";
					document.getElementById('referredBy'+iteration).style.display		=	"none";
					
				} else if(document.getElementById('customerGroup'+iteration).value == 'Z004') {//payer
					document.getElementById('policyNo'+iteration).style.display			=	"inline";
					document.getElementById('policyNo'+iteration).value					=	"";
					document.getElementById('primaryInsurer'+iteration).value			=	"";
					document.getElementById('validUpto'+iteration).value				=	"";
					document.getElementById('primaryInsurer'+iteration).style.display	=	"inline";
					document.getElementById('validUpto'+iteration).style.display		=	"inline";
					document.getElementById('creditLimit'+iteration).style.display		=	"inline";
					document.getElementById('rank'+iteration).value						=	'';
					document.getElementById('alNo'+iteration).value						=	'';
					document.getElementById('alNo'+iteration).style.display				=	"inline";
					document.getElementById('employeeName'+iteration).style.display		=	"none";
					document.getElementById('claimIdNo'+iteration).style.display		=	"none";
					document.getElementById('referredBy'+iteration).style.display		=	"none";
					//document.getElementById('rank'+iteration).readOnly				=	true;
				}else { //corporate
					document.getElementById('policyNo'+iteration).style.display			=	"inline";
					document.getElementById('policyNo'+iteration).value					=	"";
					document.getElementById('primaryInsurer'+iteration).value			=	"";
					document.getElementById('validUpto'+iteration).value				=	"";
					document.getElementById('primaryInsurer'+iteration).style.display	=	"inline";
					document.getElementById('validUpto'+iteration).style.display		=	"inline";
					document.getElementById('creditLimit'+iteration).style.display		=	"inline";
					document.getElementById('rank'+iteration).value						=	'';
					document.getElementById('alNo'+iteration).style.display				=	"none";
					document.getElementById('employeeName'+iteration).style.display		=	"inline";
					document.getElementById('claimIdNo'+iteration).style.display		=	"inline";
					document.getElementById('referredBy'+iteration).style.display		=	"inline";
					//document.getElementById('rank'+iteration).readOnly				=	true;
				}
			}
			
			function getServicePriceandUOM() {
				var str			=	document.getElementById('serviceId').value;
				var payerLen	=	document.getElementById('payerTblLength').value;
				var episodeRateType	=	document.getElementById('rateTypeIdEpisode').value;
				var interPatientCategory	=	document.getElementById('interPatientCategory').value;
				
				var payer		=	"";
				var payerGrp	=	"";
				var payerTarrif =	"";
				for(var i=1;i<=payerLen;i++){
					if(document.getElementById('payerCheck'+i).checked){
						payer		=	document.getElementById('payerPlan'+i).value;
						payerGrp	=	document.getElementById('customerGroup'+i).value;
						payerTarrif =	document.getElementById('payerTarrif'+i).value;
					}
				}
				if(episodeRateType == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Please Select Rate Type', 
						timeout:   2000 
					});
					return false;
				} 
				if(str == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Enter Service Id', 
						timeout:   2000 
					});
					return false;
				} if(payer == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Select Payer Plan', 
						timeout:   2000 
					});
					return false;
				}
				//alert("--"+str+"--"+payer+"--"+payerGrp+"--"+episodeRateType);
				getServicePrice(str,payer,payerTarrif,payerGrp,'','',episodeRateType,interPatientCategory);//sudha
			}
			function getEpisodeValue() {
				var patientid=document.getElementById('patientId').value;
				$.post("ajaxAction.do?dispatch=getEpisodeIdFromEPSRTbl&patientId="+patientid, {type: "data",success: function (data) {	}	})
								.done(function(responseText) {
									if(responseText!=null && responseText!="" && responseText>0){
										document.getElementById('episodeTestId').value="1";
									}else{
										document.getElementById('episodeTestId').value="0";
									}
									
								}) 
			}
			
			function getDoctorServicePrice(empId) {
				var episodeType		=	"opd";
				var episodeId 		= 	document.getElementById('episodeId').value;
				var str				=	document.getElementById('consultingDoctorAttending').value;
				var payerLen		=	document.getElementById('payerTblLength').value;
				//var payer			=	document.getElementById('payerPlan'+payerLen).value;
				var episodeRateType	=	document.getElementById('rateTypeIdEpisode').value;
				//var payerGrp		=	document.getElementById('customerGroup'+payerLen).value;
				var patientId		=	document.getElementById("patientId").value;
				var deptDocId		=	document.getElementById("deptIdAttending").value;
				var interPatCat		=	document.getElementById('interPatientCategory').value;
				var payer		=	"";
				var payerGrp	=	"";
				var payerTarrif =	"";
				var migrated=document.getElementById('isMigreated').value
				//var deptCat=document.getElementById("departmentCat").value;
				//alert("==========departmentCat===="+deptCat);
				for(var i=1;i<=payerLen;i++){
					if(document.getElementById('payerCheck'+i).checked){
						payer		=	document.getElementById('payerPlan'+i).value;
						payerGrp	=	document.getElementById('customerGroup'+i).value;
						payerTarrif	=	document.getElementById('payerTarrif'+i).value;
					}
				}
				if(patientId == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Please Enter PatientId', 
						timeout:   2000 
					});
					return false;
				}
				if(episodeRateType == "" && episodeType!='emg' && episodeType!='ipd' && episodeType!='dac') {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Please Select Rate Type', 
						timeout:   2000 
					});
					return false;
				} 
				 if(payer == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Select Payer Plan', 
						timeout:   2000 
					});
					return false;
				}if(episodeType!="" && episodeType=="opd" && str == "" && episodeType!='rtd') {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Please Select Doctor ', 
						timeout:   2000 
					});
					return false;
				}if(episodeType!="" && episodeType!="opd" && str == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Please Select Attending Doctor', 
						timeout:   2000 
					});
					return false;
				}
				if(episodeType=="opd")  {
					getDoctorServicePriceMatrixFromPayer(payerGrp,payer,payerTarrif,str,episodeRateType,patientId,episodeId,deptDocId,interPatCat);
					return true;
				}
			}
			
			function checkServiceGroup(iteration){
				if(document.getElementById('serviceItemID'+iteration).value=="BEDC000001"){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Bed Price can not be cancelled', 
						timeout:   2000 
					});
					document.getElementById('txtRow1'+iteration).checked=true;
				}/*else if(document.getElementById('serviceItemID'+iteration).value=="DROP000021"){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Doctor fee can not be cancelled', 
						timeout:   2000 
					});
					document.getElementById('txtRow1'+iteration).checked=true;
				}*/
				else if(document.getElementById('serviceAvailed'+iteration).value==1){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Service cannot be cancelled after confirmation', 
						timeout:   2000 
					});
					document.getElementById('txtRow1'+iteration).checked=true;
				}else{
					if(!document.getElementById('txtRow1'+iteration).checked){
					   //alert("--in-----");
						document.getElementById('txtRow1'+iteration).checked=false;
						$('#reasonForCancelSer'+iteration).addClass('validate[required,maxSize[100]]');
					}else{
						//alert("--out-----");
						document.getElementById('txtRow1'+iteration).checked=true;
						$('#reasonForCancelSer'+iteration).removeClass('validate[required,maxSize[100]]');
					}
				}
			}
			function getNetPrice(length){
				var tot= new Number(0); 
				for(var i=1;i<=parseInt(length);i++){
					if(document.getElementById("serviceQuantity"+i).value!='' && document.getElementById('servicePrice'+i).value!=''){
						document.getElementById('netPrice'+i).innerHTML=(document.getElementById("serviceQuantity"+i).value*document.getElementById('servicePrice'+i).value);
						tot = tot+(document.getElementById("serviceQuantity"+i).value*document.getElementById('servicePrice'+i).value);
					}
				}
				$('#grandTotal').val(tot.toFixed(2));
				
			}
			function serviceAvailCheckForPharmacy(iteration){
				if(document.getElementById('pharmacyAvailed'+iteration).value==1){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Service cannot be cancelled after confirmation', 
						timeout:   2000 
					});
					document.getElementById('pharmacyCheck'+iteration).checked=true;
				}
			}
			function deleteDocPrice(){
				var serTab			=	document.getElementById('serviceTblLength').value;
				var flag=true;
				if(serTab!=""){
					for(var i=1;i<=parseInt(serTab);i++){
						if(document.getElementById("serviceTblLength").value > 0 && document.getElementById('serviceItemID'+i).value=='DROP000021'){
							$("#serviceTbl tr:eq(1)").remove();
							document.getElementById("serviceTblLength").value=0
						}
					}
				}
			}
			function addServiceRows(result) {//alert("===============result======"+result);
				var items		=	result.split("#");
				var serTab			=	document.getElementById('serviceTblLength').value;
			//	alert("===============serTab======"+serTab);
				var flag=true;
				if(serTab!=""){
					for(var i=1;i<=parseInt(serTab);i++){//alert("===============result======"+items[7]);
					if(items[7]=='0.0'){
					//	alert("=====items[7]=1==="+items[7]);
						document.getElementById('paymentDetails').style.display='none';
						document.getElementById('PaymentModeAddButtonId').style.display='none';
						document.getElementById("amount").value=items[7];
					document.getElementById("payingAmount").value=items[7];
					document.getElementById("amt2").value=items[7];
					}else{//alert("=====items[7]==2=="+items[7]);
						document.getElementById('paymentDetails').style.display='table-row';
						document.getElementById('PaymentModeAddButtonId').style.display='table-row';
						document.getElementById("amount").value=items[7];
					document.getElementById("payingAmount").value=items[7];
					document.getElementById("amt2").value=items[7];
					}
						if(document.getElementById('serviceItemID'+i).value==items[4] && items[4] == 'DROP000021'){
							if(items[3]==""){
								document.getElementById('deptDesc'+i).innerHTML=$("#deptIdAttending option:selected").text();
							}else{
								document.getElementById('deptDesc'+i).innerHTML=items[3];
							}
							document.getElementById('serviceDepartmentID'+i).value=items[2];
							document.getElementById('servicePriceVal'+i).innerHTML=items[7];
							document.getElementById('servicePrice'+i).value=items[7];
							
							document.getElementById('netPrice'+i).innerHTML=items[7];
							document.getElementById('doctorIdForSer'+i).value=items[8];
							document.getElementById('payerLineID'+i).value=items[9];
							document.getElementById('fullDoctorFee'+i).value=items[18];
							flag=false;
							resetServiceValue();
						}
					}
				}else{
					if(items[7]=='0.0'){
					//	alert("=====items[7]===="+items[7]);
						document.getElementById('paymentDetails').style.display='none';
						document.getElementById('PaymentModeAddButtonId').style.display='none';
					}else{
						document.getElementById('paymentDetails').style.display='table-row';
						document.getElementById('PaymentModeAddButtonId').style.display='table-row';
						document.getElementById("amount").value=items[7];
					document.getElementById("payingAmount").value=items[7];
					document.getElementById("amt2").value=items[7];
					}
				}
				if(flag){
					var mlastRow	=	document.getElementById('serviceTbl').rows.length-1;
					var tbl 		= 	document.getElementById('serviceTbl');
					var lastRow 	= 	tbl.rows.length;
					// if there's no header row in the table, then iteration = lastRow + 1
					var iteration 	= 	lastRow;
					var row 		= 	tbl.insertRow(lastRow);		
					
					var cell0 		= 	row.insertCell(0);
					var textNode 	= 	document.createTextNode(iteration);
					cell0.appendChild(textNode); 
					if(result !="" && items[4]=="DROP000021"){
						var el0h 		= 	document.createElement('input') ;
						el0h.type		=	'hidden';
						el0h.name		=	'fullDoctorFee'+iteration;
						el0h.id			=	'fullDoctorFee'+iteration;
						el0h.value		=	items[18];
						cell0.appendChild(el0h);
					}
					var cell1 		= 	row.insertCell(1);
					var el1 		= 	document.createElement('input');
					el1.type 		= 	'Checkbox';
					el1.name 		= 	'txtRow1' + iteration;
					el1.id 			= 	'txtRow1' + iteration;
					cell1.appendChild(el1);
					el1.checked		=	true;
					el1.onchange	=	function(){checkServiceGroup(iteration)}
					var cell2 		= 	row.insertCell(2);
				//	var el2 		= 	document.createTextNode(items[1]);
				//	cell2.appendChild(el2);
					
					var el2=document.createElement("div");
					el2.id="grpDesc"+iteration;
					el2.name="grpDesc"+iteration;
					var textNode = document.createTextNode(items[1]);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					var el21 		= 	document.createElement('input') ;
					el21.type		=	'hidden';
					el21.name		=	'serviceGroupID'+iteration;
					el21.id			=	'serviceGroupID'+iteration;
					el21.value		=	items[0];
					cell2.appendChild(el21);				
					//var cell3 		=	row.insertCell(3);
					//var el3 		=	document.createTextNode(items[3]);
					var cell3 		=	row.insertCell(3);
					var el3=document.createElement("div");
					el3.id="deptDesc"+iteration;
					el3.name="deptDesc"+iteration;
					var deptDesc	=	items[3];
					if(items[4] == 'DROP000021'){
						if(deptDesc==""){
							deptDesc=$("#deptIdAttending option:selected").text();
						}
					}		
					var textNode = document.createTextNode(deptDesc);
					el3.appendChild(textNode);
					cell3.appendChild(el3);
					
					var el31 		= 	document.createElement('input') ;
					el31.type		=	'hidden';
					el31.name		=	'serviceDepartmentID'+iteration;
					el31.id			=	'serviceDepartmentID'+iteration;
					var depId="";
					if(items[2] != ''){
						depId=items[2];
					}else{
						depId=document.getElementById('deptIdAttending').value;
					}
					el31.value		=	depId;
					cell3.appendChild(el31);
					
					if(items[19] == "ZER1" || items[19] == "ZLEI"){//For lab Services only
						var cell4 		= 	row.insertCell(4);
						var el4=document.createElement("div");
						el4.id="matSerDesc"+iteration;
						el4.name="matSerDesc"+iteration;
						var alink = document.createElement("a");
						alink.id="link"+iteration;
						//alink.href = "#k";
						alink.href = "javascript:void(0)";
						//alink.href = "javascript:getTestDetails('"+items[4]+"','"+iteration+"')";
						alink.text = items[5];
						el4.appendChild(alink);
						
						var el5=document.createElement("div");
						el5.id="large"+iteration;
						el5.className	=	'large';
						var innerDiv=document.createElement("div");
						innerDiv.id="tip"+iteration;
						innerDiv.className	=	'ttip';
						el5.appendChild(innerDiv);
						el4.appendChild(el5);
						cell4.appendChild(el4);
						//Hidden 
						var el41 		= 	document.createElement('input') ;
						el41.type		=	'hidden';
						el41.name		=	'serviceItemID'+iteration;
						el41.id			=	'serviceItemID'+iteration;
						el41.value		=	items[4];
						cell4.appendChild(el41);
						
						$('#link'+iteration).click(function() {
							$(".ttip").fadeOut("fast");
							$(".large").fadeOut("fast");
							var $this = $(this);
							$.ajax({
								type: "POST",
								url: "saveOpdRegistrationAction.do?dispatch=getTestDetails&materialId="+items[4],
								dataType:"json",
								success: function(data){
									if(data.test.length){
										var testsList = "<table><tr><td><b>'"+items[5]+"'</b></td></tr>"
										$.each(data.test, function(key,val){
											testsList += '<tr><td>'+val.testDesc+'</td></tr>';
										});
										testsList += "</table>";
										$this.parent().children('#large'+iteration).html(function() {
											$('#tip'+iteration).css({
												left: $this.position() + '20px',
												top: $this.position() + '50px'
											}).show().html(testsList);
										}).fadeIn("fast");
									}else{
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Lab Details', 
											message:  'No Test Under This Panel', 
											timeout:   2000 
										});
									
									}
								}
							});
						});
						$('.ttip').mouseleave(function() {
							$(this).hide();
							$(".large").fadeOut("fast");
						});
						
					}else{
						var cell4 		= 	row.insertCell(4);
					//	var el4 	= 	document.createTextNode(items[5]);
					//	cell4.appendChild(el4);
						var el4=document.createElement("div");
						el4.id="matSerDesc"+iteration;
						el4.name="matSerDesc"+iteration;
						var textNode = document.createTextNode(items[5]);
						el4.appendChild(textNode);
						cell4.appendChild(el4);
						var el41 		= 	document.createElement('input') ;
						el41.type		=	'hidden';
						el41.name		=	'serviceItemID'+iteration;
						el41.id			=	'serviceItemID'+iteration;
						el41.value		=	items[4];
						cell4.appendChild(el41);
					}
					var cell5 		= 	row.insertCell(5);
					//var el5 		= 	document.createTextNode(items[7]);
					//cell5.appendChild(el5);
					var el5=document.createElement("div");
					el5.id="servicePriceVal"+iteration;
					el5.name="servicePriceVal"+iteration;
					var textNode = document.createTextNode(items[7]);
					el5.appendChild(textNode);
					cell5.appendChild(el5);
				//	alert("============1======");
					document.getElementById("amount").value=items[7];
					document.getElementById("payingAmount").value=items[7];
					document.getElementById("amt2").value=items[7];
				//	alert("============2======");
					var el51 		= 	document.createElement('input');
					el51.type 		= 	'hidden';
					el51.name 		= 	'servicePrice' + iteration;
					el51.id 		= 	'servicePrice' + iteration;
					el51.value		=	items[7];
					cell5.appendChild(el51);
					var cell6 		= 	row.insertCell(6);
					var el6		 	= 	document.createElement('input');
					el6.className	=	'input_field_text';
					el6.type		=	'text';
					el6.name 		= 	'serviceQuantity' + iteration;
					el6.id 			= 	'serviceQuantity' + iteration;
					el6.onblur	=	function(){getNetPrice(document.saveForm.serviceTblLength.value)}
					if(result !="" && items[4]=="DROP000021"){
						el6.readOnly=true;
					}else if(result !="" && items[4]=="BEDC000001"){
						el6.readOnly=true;
					}else{
						el6.readOnly=false;
					}
					el6.size		=	'2';
					el6.value		=	'1';
					//el6.className	=	"input_field_text validate[optional,custom[onlyNumbers]]";	
					cell6.appendChild(el6); 
					var cell7 		= 	row.insertCell(7);
				//	var el7 		=	document.createTextNode(items[6]);
				//	cell7.appendChild(el7);
					
					var el7=document.createElement("div");
					el7.id="uomSer"+iteration;
					el7.name="uomSer"+iteration;
					var textNode = document.createTextNode(items[6]);
					el7.appendChild(textNode);
					cell7.appendChild(el7);
					
					//cell7.appendChild(el7);				
					//var netPrice	=	parseInt(items[7])*el6.value;
					var netPrice	=	parseInt(items[7])*parseInt($('#serviceQuantity'+iteration).val());
					var cell8 		= 	row.insertCell(8);
				//	var el8 		= 	document.createTextNode(netPrice);
				//	cell8.appendChild(el8);
					var el8=document.createElement("div");
					el8.id="netPrice"+iteration;
					el8.name="netPrice"+iteration;
					var textNode = document.createTextNode(netPrice);
					el8.appendChild(textNode);
					cell8.appendChild(el8);
					
				/* 	var cell9 		= 	row.insertCell(9);
					var el9 		= 	document.createTextNode(items[8]);
					cell9.appendChild(el9);
					var el91 		= 	document.createElement('input');
					el91.type 		= 	'hidden';
					el91.name 		= 	'serviceMinAmt' + iteration;
					el91.id 		= 	'serviceMinAmt' + iteration;
					el91.value		=	items[8];
					cell9.appendChild(el91); */				
					var cell10 		= 	row.insertCell(9);
					var el10 		= 	document.createElement('input');
					el10.type 		= 	'checkbox';
					el10.name 		= 	'servicePriority' + iteration;
					el10.id 		= 	'servicePriority' + iteration;
					cell10.appendChild(el10);
					//var cell11 		= 	row.insertCell(10);
					var el11 		= 	document.createElement('input');
					el11.type 		= 	'hidden';
					el11.name 		= 	'doctorIdForSer' + iteration;
					el11.id 		= 	'doctorIdForSer' + iteration;
					el11.value 		= 	items[8];
					cell10.appendChild(el11);
					//new field
					var cell12 		= 	row.insertCell(10);
					if(result==""){
						var el12 		= 	document.createElement('input');
						el12.type 		= 	'text';
						el12.name 		= 	'reasonForCancelSer' + iteration;
						el12.id 		= 	'reasonForCancelSer' + iteration;
						el12.size		=	40;
						el12.onblur		=	function(){checkCharacter(iteration)};
						
						//el12.setAttribute('class','input_field_mdropdown validate[custom[onlyLetterSp],maxSize[100]]');
					}else{
						var el12 		= 	document.createElement('input');
						el12.type 		= 	'hidden';
						el12.name 		= 	'reasonForCancelSer' + iteration;
						el12.id 		= 	'reasonForCancelSer' + iteration;
						el12.onblur		=	function(){checkCharacter(iteration)};
				  }
					cell12.appendChild(el12);
					
					//Order Id
					var cell17 		= 	row.insertCell(11);
					var el17=document.createElement("div");
					el17.id="orderId"+iteration;
					el17.name="orderId"+iteration;
					//el17.appendChild('');
					cell17.appendChild(el17);
					//Capture From
					var cell18 		= 	row.insertCell(12);
					var el18=document.createElement("div");
					el18.id="captureFrom"+iteration;
					el18.name="captureFrom"+iteration;
					//el18.appendChild('');
					cell18.appendChild(el18);
					//Generated Time
					var cell19 		= 	row.insertCell(13);
					var el19=document.createElement("div");
					el19.id="generatedTime"+iteration;
					el19.name="generatedTime"+iteration;
					cell19.appendChild(el19);
					
					var cell12g 	= 	row.insertCell(14);
					var el121g 		= 	document.createElement('input');
					el121g.type 	= 	'hidden';
					el121g.name 	= 	'payerLineID' + iteration;
					el121g.id 		= 	'payerLineID' + iteration;
					el121g.value 	= 	items[9];
					cell12g.appendChild(el121g);
					//var cell13 		= 	row.insertCell(11);
					var el13 		= 	document.createElement('input');
					el13.type 		= 	'hidden';
					el13.name 		= 	'serviceRenderedIdOpd' + iteration;
					el13.id 		= 	'serviceRenderedIdOpd' + iteration;
					//el13.value 		= 	items[9];
					cell12g.appendChild(el13);
					var cell14 		= 	row.insertCell(15);
					var el14 		= 	document.createElement('input');
					el14.type 		= 	'hidden';
					el14.name 		= 	'serviceAvailed' + iteration;
					el14.id 		= 	'serviceAvailed' + iteration;
					//el13.value 		= 	items[9];
					cell14.appendChild(el14);
					
					var cell15 		= 	row.insertCell(16);
					var el45 		= 	document.createElement('input') ;
					el45.type		=	'hidden';
					el45.name		=	'serviceAlias'+iteration;
					el45.id			=	'serviceAlias'+iteration;
					el45.value		=	items[5];
					cell15.appendChild(el45);
					
					var cell16 		= 	row.insertCell(17);
					var el46 		= 	document.createElement('input') ;
					el46.type		=	'hidden';
					el46.name		=	'serviceCode'+iteration;
					el46.id			=	'serviceCode'+iteration;
					el46.value		=	items[10];
					cell16.appendChild(el46);
					var el466 		= 	document.createElement('input') ;
					el466.type		=	'hidden';
					el466.name		=	'serPackId'+iteration;
					el466.id		=	'serPackId'+iteration;
					el466.value		=	items[11];
					cell16.appendChild(el466);
					
					var el467 		= 	document.createElement('input') ;
					el467.type		=	'hidden';
					el467.name		=	'roomCharge'+iteration;
					el467.id		=	'roomCharge'+iteration;
					el467.value		=	items[12];
					cell16.appendChild(el467);
					var el468 		= 	document.createElement('input') ;
					el468.type		=	'hidden';
					el468.name		=	'nursingCare'+iteration;
					el468.id		=	'nursingCare'+iteration;
					el468.value		=	items[13];
					cell16.appendChild(el468);
					var el469 		= 	document.createElement('input') ;
					el469.type		=	'hidden';
					el469.name		=	'medicalSupportFacility'+iteration;
					el469.id		=	'medicalSupportFacility'+iteration;
					el469.value		=	items[14];
					cell16.appendChild(el469);
					var el470 		= 	document.createElement('input') ;
					el470.type		=	'hidden';
					el470.name		=	'addnlNursingCare'+iteration;
					el470.id		=	'addnlNursingCare'+iteration;
					el470.value		=	items[15];
					cell16.appendChild(el470);
					var el471 		= 	document.createElement('input') ;
					el471.type		=	'hidden';
					el471.name		=	'addnlMedicalSupportFacility'+iteration;
					el471.id		=	'addnlMedicalSupportFacility'+iteration;
					el471.value		=	items[16];
					cell16.appendChild(el471);
					var el472 		= 	document.createElement('input') ;
					el472.type		=	'hidden';
					el472.name		=	'luxuryTaxAmt'+iteration;
					el472.id		=	'luxuryTaxAmt'+iteration;
					el472.value		=	items[17];
					cell16.appendChild(el472);
					document.saveForm.serviceTblLength.value	=	lastRow;
					resetServiceValue();
					if(document.getElementById("episodeType").value == "diag"){
						//document.getElementById("serviceTblFooter").style.display = "table-row";
						$('#serviceTblFooter').show();
						var total= new Number(0);
						for(var i=1;i<=parseInt(document.saveForm.serviceTblLength.value);i++){
							if(document.getElementById("netPrice"+i).value!=''){
								total = parseFloat(total)+parseFloat(document.getElementById("netPrice"+i).innerHTML);
							}
						}
						$('#grandTotal').val(total.toFixed(2));
					}
					<%if(request.getAttribute("buttonText") == null) {	%>
			 		if (document.getElementById('serviceTblLength').value >= 0)	{
			 			var a	=	document.getElementById('serviceTblLength').value;var b;
			 			for(b=1; b<=a;b++) {if(document.getElementById('txtRow1'+b).checked == true) {document.getElementById('txtRow1'+b).disabled = true;}}}
			 		<%}%>
					
					$("#saveForm").validationEngine();
				}
			}			
				
			function openServices(path)	{
				var url			=	'serviceList.do?serID='+path;
				window.open(url,'444','height=250, width=500');
			}
									
			function checkPatient(target) {
				var patientId			=	document.getElementById("patientId").value;
				var deptIdAtt				=	document.getElementById("deptIdAttending").value;
				var consultingDoctorAtt	=	document.getElementById("consultingDoctorAttending").value;
				if(patientId == "") {
					//alert("Please Select Patient");
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Please Select Patient', 
						timeout:   2000 
					});
				}else if(deptIdAtt == "") {
					//alert("Please select Speciality");
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Please Select Speciality Of Attending Doctor', 
						timeout:   2000 
					});
				}else if(consultingDoctorAtt == ""){
					//alert("Please select Practitioner");
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Please select Attending Doctor', 
						timeout:   2000 
					});
				}else {
					if(target=="editBed"){
						PopupCenter('editBedSFS.jsp','111',835,650,'search');
					}else{
						PopupCenter('bookBedSFS.jsp','111',835,650,'search');
					}
					
				}
			}
			function changeMandotory(value){
				
			if(value==1002 || value==1006){	
			
				$('#remarks2').toggleClass("validate[optional]");
			}else{
				$('#remarks2').addClass("validate[optional]");
			}
			/* if(value==1001 || value==1002 || value==1003  || value==1004 || value==1005){
				$('#tid2').removeClass("validate[required, custom[onlyNumbers,minSize[10],maxSize[10]]]");
				
			}else{
				$('#tid2').addClass("validate[required, custom[onlyNumbers,minSize[10],maxSize[10]]]");
			} */
			if(value==1004 || value==1005){
				//alert(value);
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
				$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				$('#bank2').addClass("validate[optional]");
				$('#cardType2').addClass("validate[optional]");
				$('#batchNo2').addClass("validate[optional]");
				$('#approvalNo2').addClass("validate[optional]");
				$('#chequeDate2').addClass("validate[optional,text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[required,maxSize[9]]");
				$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[3],maxSize[10]]]");
			}
			else if(value==1002 || value==1003 ){
				//alert("rk");
				//alert(value);
				//$('#amt').show();
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[required]");
				$('#cardNumber2').addClass("validate[required, custom[onlyNumbers,maxSize[16]]]");
				$('#bank2').addClass("validate[required]");
				$('#cardType2').addClass("validate[optional]");
				$('#batchNo2').addClass("validate[optional]");
				$('#approvalNo2').addClass("validate[optional],custom[onlyNumbers,minSize[1],maxSize[10]]]");
				$('#chequeDate2').addClass("validate[required, text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[optional]");
				$('#remove').addClass("validate[optional]");
				$('#tid2').addClass("validate[optional, custom[onlyNumbers,minSize[3],maxSize[5]]]");
			}
			else if(value==1001 || 1007){
				//alert(value);
				//$('#amt').show();
				$('#amt2').addClass("validate[required,custom[amount]]");
				//$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
				//$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				//$('#bank2').addClass("validate[optional]");
				//$('#cardType2').addClass("validate[optional]");
				//$('#batchNo2').addClass("validate[optional]");
				//$('#approvalNo2').addClass("validate[optional]");
				//$('#chequeDate2').addClass("validate[required, text-input datepicker]");
				//$('#chequeNeftRno2').addClass("validate[optional]");
				//$('#remove').addClass("validate[optional]");
				//$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[10],maxSize[10]]]");
			}
			
		}
			
		function paymentModeSelect(value,iteration){
			//alert("paymentModeSelect");
			if(document.getElementById("paymentMode"+iteration).value=='1001'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}else if(document.getElementById("paymentMode"+iteration).value=='1002' || document.getElementById("paymentMode"+iteration).value=='1003'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="table";
				document.getElementById("cardNumber"+iteration).style.display="table";
				document.getElementById("bank"+iteration).style.display="table";
				document.getElementById("cardType"+iteration).style.display="table";
				document.getElementById("batchNo"+iteration).style.display="table";
				document.getElementById("approvalNo"+iteration).style.display="table";
				document.getElementById("tid"+iteration).style.display="table";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}else if(document.getElementById("paymentMode"+iteration).value=='1004' || document.getElementById("paymentMode"+iteration).value=='1005'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="table";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="table";
				document.getElementById("remarks"+iteration).style.display="table";
				document.getElementById("rowDel"+iteration).style.display="table";
			}else if(document.getElementById("paymentMode"+iteration).value=='1008' ){
			
			document.getElementById("amt"+iteration).style.display="table";
			document.getElementById("holderName"+iteration).style.display="table";
			document.getElementById("chequeNeftRno"+iteration).style.display="table";
			document.getElementById("remarks"+iteration).style.display="none";
			document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";				
			
			}else{
				document.getElementById("amt"+iteration).style.display="none";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="none";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="none";
				document.getElementById("rowDel"+iteration).style.display="table";
			}
		}
		
		function addPaymentModeRows(){
			var mlastRow=document.getElementById('paymentTbl').rows.length-1;
			var tbl = document.getElementById('paymentTbl');
			var lastRow = tbl.rows.length;
			// if there's no header row in the table, then iteration = lastRow + 1
			if(lastRow < 20){
			//if(lastRow < 7){
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				// create a new cell   --0 type of text field
				var cell10 		= 	row.insertCell(0);
				var el0 		= 	document.createElement('SELECT');
				el0.name 		= 	'paymentMode' + iteration;
				el0.id 			= 	'paymentMode' + iteration;
				cell10.align	=	'center'
				el0.className	=	'input_field_mdropdown validate[required]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el0.options.add(objOption)						
				<% try{
					 Hashtable ht			=	util.getPaymentModeList() ;
					 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					 Integer id				=	0;
					 String desc			=	"";
						for(int i=0;i<listOfIds.size();i++){
							id = Integer.parseInt(listOfIds.get(i).toString());
							desc				= 	ht.get(id).toString(); %>
							var objOption1 		= 	document.createElement('option') ;  
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							el0.options.add(objOption1)
		<% 				}
					} catch(Exception ex) {
						ex.printStackTrace();
					} 	%>
				el0.onchange	=	function (){paymentModeSelect(this.value,iteration);};				
				cell10.appendChild(el0);
				// create a new cell   --1 text field name
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('input');
					el1.type = 'text';
					el1.name = 'amt' + iteration;
					el1.id = 'amt' + iteration;
					//el1.size = '10';
					el1.className	=	"input_field_small validate[required,custom[amount]]"; 
					el1.style.display='none';
					el1.style.direction='RTL';
					el1.onblur	=	function (){amountBalance(this.value,iteration);};
					//el1.style.display='table';
					cell1.align	=	'center'
					cell1.appendChild(el1);	
				// create a new cell   --2 text field value
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'holderName' + iteration;
					el2.id = 'holderName' + iteration;
					//el2.size = '40';
					el2.className	=	"input_field_medium validate[optional,custom[onlyLetterSp]]";  
					//el2.style.display='table';
					el2.style.display='none';
					cell2.align	=	'center'
					cell2.appendChild(el2);
				// create a new cell   --3 //text filed size  
				var cell3 = row.insertCell(3);
				var el3 = document.createElement('input');
					el3.type = 'text';
					el3.name = 'cardNumber' + iteration;
					el3.id = 'cardNumber' + iteration;
					//el3.size = '16';
					el3.className	=	"input_field_medium validate[optional, custom[onlyNumbers,maxSize[16]]]"; 
					//el3.style.display='table';
					el3.style.display='none';
					cell3.align	=	'center'
					cell3.appendChild(el3);	
				// create a new cell   --4 //text field validation 
				var cell14 		= 	row.insertCell(4);
				var el4 		= 	document.createElement('SELECT');
				el4.name 		= 	'bank' + iteration;
				el4.id 			= 	'bank' + iteration;
				el4.className	=	'input_field_mdropdown validate[optional]';
				el4.style.display='none';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				cell14.align	=	'center'
				el4.options.add(objOption)
				<% try{
					 Hashtable ht			=	util.getBankList() ;
					 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					 Integer id				=	0;
					 String desc			=	"";
						for(int i=0;i<listOfIds.size();i++){
							id = Integer.parseInt(listOfIds.get(i).toString());
							desc				= 	ht.get(id).toString(); %>
							var objOption1 		= 	document.createElement('option') ;  
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							el4.options.add(objOption1)
		<% 				}
					} catch(Exception ex) {
						ex.printStackTrace();
					} 	%>																		
				cell14.appendChild(el4);
				// create a new cell   --5 //text field validation 
				var cell15 		= 	row.insertCell(5);
				var el5 		= 	document.createElement('SELECT');
				el5.name 		= 	'cardType' + iteration;
				el5.id 			= 	'cardType' + iteration;
				el5.className	=	'input_field_mdropdown validate[optional]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el5.style.display='none';
				el5.options.add(objOption)
				var objOption1	=	document.createElement('option');
				var objOption2	=	document.createElement('option');
				var objOption3	=	document.createElement('option');
				var objOption4	=	document.createElement('option');
				var objOption5	=	document.createElement('option');
				var objOption6	=	document.createElement('option');
				objOption1.text	=	"VISA Card"; 
				objOption1.value=	"VISA";
				objOption2.text	=	"VISA ELECTRON"; 
				objOption2.value=	"VISAELECTRON";
				objOption3.text	=	"MASTER CARD"; 
				objOption3.value=	"MASTERCARD";
				objOption4.text	=	"MAESTRO"; 
				objOption4.value=	"MAESTRO";
				objOption5.text	=	"CIRRUS"; 
				objOption5.value=	"CIRRUS";
				objOption6.text	=	"AMERICAN EXPRESS"; 
				objOption6.value=	"AMERICANEXPRESS";
				el5.options.add(objOption1);
				el5.options.add(objOption2)
				el5.options.add(objOption3)	
				el5.options.add(objOption4)
				el5.options.add(objOption5)
				el5.options.add(objOption6)
				cell15.align	=	'center'				
				cell15.appendChild(el5);
				// create a new cell   --6 //text filed size  
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('input');
					el6.type = 'text';
					el6.name = 'batchNo' + iteration;
					el6.id = 'batchNo' + iteration;
					//el6.size = '3';
					el6.className	=	"input_field_medium validate[optional]"; 
					//el6.style.display='table';
					el6.style.display='none';
					cell6.align	=	'center'
					cell6.appendChild(el6);
					
				var cell7 = row.insertCell(7);
				var el7 = document.createElement('input');
				el7.type = 'text';
				el7.name = 'approvalNo' + iteration;
				el7.id = 'approvalNo' + iteration;
				el7.className	=	"input_field_medium validate[optional]"; 
				el7.style.display='none';
				cell7.align	=	'center'
				cell7.appendChild(el7);

				var cell71 = row.insertCell(8);
				var el71 = document.createElement('input');
				el71.type = 'text';
				el71.name = 'tid' + iteration;
				el71.id = 'tid' + iteration;
				el71.className	=	"input_field_medium validate[optional,custom[onlyNumbers,minSize[3]]]"; 
				el71.style.display='none';
				cell71.align	=	'center'
				cell71.appendChild(el71);
				
				//added code for date
				var cell8= row.insertCell(9);
				var el8=document.createElement("input");
				el8.type='text';
				el8.name='chequeDate'+ iteration;
				el8.id='chequeDate'+ iteration;
				el8.className="input_field_medium validate[required, text-input datepicker]";
				el8.style.display='none';
				cell8.align='center';
				cell8.appendChild(el8);
				
				//added code for cheque/neft R.no
				var cell9= row.insertCell(10);
				var el9=document.createElement("input");
				el9.type='text';
				el9.name='chequeNeftRno'+ iteration;
				el9.id='chequeNeftRno'+ iteration;
				el9.className="input_field_medium validate[required]";
				el9.style.display='none';
				cell9.align='center';
				cell9.appendChild(el9);
												
				//added code for remarks
				var cell10= row.insertCell(11);
				var el10=document.createElement("input");
				el10.type='text';
				el10.name='remarks'+ iteration;
				el10.id='remarks'+ iteration;
				el10.className="input_field_medium validate[optional]";
				el10.style.display='none';
				cell10.align='center';
				cell10.appendChild(el10);
									
				//create a cell for delete --7
				var cell11 = row.insertCell(12);
				var el11 = document.createElement('img');
				el11.name = 'rowDel' + iteration;
				el11.id = 'rowDel' + iteration;
				el11.src="images/delete.png";
				el11.onclick = function(){deleteRecordFromServicesTable(iteration)};
				cell11.appendChild(el11);
				dynamicCal(iteration);
					document.getElementById("paymentTblLength").value	=	lastRow;
					//alert(""+document.getElementById("paymentTblLength").value);
			}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Pyament Mode', 
					message:  'Can Not Allow More Than 3 Rows ', 
					timeout:   2000 
				});
			}	
		}
		function amountBalance(value,iteration){
			var tbl = document.getElementById('paymentTbl');
			var lastRow = tbl.rows.length;
			//alert("=============="+lastRow);
			var amt=0.00;
			for(var i=3;i<lastRow;i++){//alert("=====amt====="+document.getElementById("amt"+i).value);
				if(document.getElementById("amt"+i).value !=''){
					amt	=	amt	+ parseFloat(document.getElementById("amt"+i).value);
				}	
			}
			var payingAmt	=	parseFloat(document.getElementById("payingAmount").value);
			var remain		=	payingAmt	-	amt;
			if(remain >0){
				document.getElementById("amt2").value	=	remain;
			}else{
				document.getElementById("amt2").value	=	0.00;
			}
			//alert(value);
		}
		function deleteRecordFromServicesTable(index) {

			document.getElementById('rowDel' + index).onclick	=	"";
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Do you want to Delete?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
							document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
						},
						Yes: function () {
							var length=document.getElementById('paymentTbl').rows.length-1;
							document.getElementById("paymentTbl").deleteRow(index);
							for(var i=index+1;i<=length;i++) {
								(function(i) {
									var j	=	i-1;
									document.getElementById('paymentMode'+i).id			=	'paymentMode' + j;
									document.getElementById('paymentMode'+j).name		=	'paymentMode' + j;
									document.getElementById('paymentMode'+j).onchange 	= 	function() { paymentModeSelect(this.value,j)};
									document.getElementById('amt'+i).id					=	'amt' + j;
									document.getElementById('amt'+j).name				=	'amt' + j;
									document.getElementById('holderName' + i).id		=	'holderName' + j;
									document.getElementById('holderName' + j).name		=	'holderName' + j;
									document.getElementById('cardNumber' + i).id		=	'cardNumber' + j;
									document.getElementById('cardNumber' + j).name		=	'cardNumber' + j;
									document.getElementById('bank' + i).id				=	'bank' + j;
									document.getElementById('bank' + j).name			=	'bank' + j;
									document.getElementById('cardType' + i).id			=	'cardType' + j;
									document.getElementById('cardType' + j).name		=	'cardType' + j;
									document.getElementById('approvalNo' + i).id		=	'approvalNo' + j;
									document.getElementById('approvalNo' + j).name		=	'approvalNo' + j;
									document.getElementById('tid' + i).id		=	'tid' + j;
									document.getElementById('tid' + j).name		=	'tid' + j;
									document.getElementById('chequeDate'+i).id			=	'chequeDate' + j;
									document.getElementById('chequeDate'+j).name		=	'chequeDate' + j;
									document.getElementById('batchNo' + i).id			=	'batchNo' + j;
									document.getElementById('batchNo' + j).name			=	'batchNo' + j;
									document.getElementById('rowDel' + i).id			=	'rowDel' + j;
									document.getElementById('rowDel' + j).name			=	'rowDel' + j;
									document.getElementById('rowDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j)};
								}(i));	
							}
							document.getElementById('paymentTblLength').value		=	length-1;
							if(document.getElementById('paymentTblLength').value == 0) {
								//document.getElementById("serviceTbl").deleteRow(0);
								document.getElementById("paymentTbl").style.display ="none";
							}
							$(this).remove();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						if(document.getElementById('paymentTblLength').value != 0){
							document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
						}
					}
				});
		}	
	function paymentModeSelectInitial(){
		
		//alert("paymentModeSelectInitial**********");
		//alert('payment mode:'+document.getElementById("paymentMode2").value);
		if(document.getElementById("paymentMode2").value=='1001'){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="none";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1004' || document.getElementById("paymentMode2").value=='1005'){
			//alert('cheque');
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="table";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1006' ){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="table";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}
		else if(document.getElementById("paymentMode2").value=='1002' || document.getElementById("paymentMode2").value=='1003' ){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="table";
			document.getElementById("cardNumber2").style.display="table";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="table";
			document.getElementById("batchNo2").style.display="table";
			document.getElementById("approvalNo2").style.display="table";
			document.getElementById("tid2").style.display="table";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1008' ){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="table";
			document.getElementById("remarks2").style.display="none";
			document.getElementById("bank2").style.display="none";
				document.getElementById("cardType2").style.display="none";
				document.getElementById("batchNo2").style.display="none";
				document.getElementById("tid2").style.display="none";
				document.getElementById("approvalNo2").style.display="none";
				document.getElementById("chequeDate2").style.display="none";
		}else{
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="none";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}		
	}
			function validations(target) {
				var serviceTableVal		=	document.saveForm.serviceTblLength.value;
				//var pharmacyTableVal	=	document.saveForm.pharmacyTblLength.value;
				var healthCheckTableVal	=	document.saveForm.healthCheckServiceTblLength.value;
				var procedureTableVal	=	document.saveForm.procedureServiceTblLength.value;
				var payerPlanTableVal	=	document.saveForm.payerTblLength.value;
				var episodeType			=	document.getElementById('episodeType').value;
				if(document.getElementById("patientId").value == "" || document.getElementById("patientId").value == 0) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Enter Patient ID', 
						timeout:   2000 
					});
					return false;
				} 
				var episodeRateType	=	document.getElementById('rateTypeIdEpisode').value;
				if(episodeRateType == "" && episodeType!='emg' && episodeType!='ipd' && episodeType!='dac') {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Please Select Rate Type', 
						timeout:   2000 
					});
					return false;
				} if(document.getElementById("payerPlan1").value == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Select Payer Plan', 
						timeout:   2000 
					});
					document.getElementById("payerPlan1").focus();
					return false;
				}
				if (document.getElementById('payerTblLength').value >= 1) {
					var a=document.getElementById('payerTblLength').value;
					var b;
					var flagCheck	=	false;
					for(b=1; b<=a;b++) {
						if(document.getElementById('payerCheck'+b).checked == true){
							flagCheck	= true;
						}
					}
					if(flagCheck){
						for(b=2; b<=a;b++) {
							if(document.getElementById('payerCheck'+b).checked == true) {
								if(document.getElementById('customerGroup'+b).value == "") {
									jQuery.blockUI( { 
										theme:     true, 
										title:    'Episode', 
										message:  'Please Select Customer Group', 
										timeout:   2000 
									});
									return false;
								} if(document.getElementById('payerPlan'+b).value == "") {
									jQuery.blockUI( { 
										theme:     true, 
										title:    'Episode', 
										message:  'Please Select Payer Plan', 
										timeout:   2000 
									});
									return false;
								}
							}
						}
					} else{
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'Please Check At Least One Payer Row', 
							timeout:   2000 
						});
						return false;
					}
				} if (document.getElementById('payerTblLength').value >= 2)	{
					var a							=	document.getElementById('payerTblLength').value;
					var b;
					for(b=2; b <= a;b++){
						if(document.getElementById('payerCheck'+b).checked == true) {
							var	aa 					=	a;
							var bb 					=	b;
							for(bb; bb<=aa;aa--) {
								if(document.getElementById('payerCheck'+aa).checked == true) {
									if(bb != aa) {
										var	cg 		=	document.getElementById('customerGroup'+bb).value;
										var	pp 		=	document.getElementById('payerPlan'+bb).value;
										var	polNo 	=	document.getElementById('policyNo'+bb).value;
										var	val 	=	document.getElementById('customerGroup'+aa).value;
										var	val1 	=	document.getElementById('payerPlan'+aa).value;
										var	val2 	=	document.getElementById('policyNo'+aa).value;
										if(polNo == val2  && cg == val && pp == val1) {
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Episode', 
												message:  'Policy No Should Not Be Same For Same Payer Plan/Not Empty', 
												timeout:   2000 
											});
											return false;
										}
									}
								}
							}
						}
					}	
				}
				if(document.getElementById('episodeType').value == "opd" || document.getElementById('episodeType').value == "diag") {
					if (serviceTableVal == "" || serviceTableVal==0)	{
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'At least One Service is Mandatory !', 
							timeout:   2000 
						});
						return false;
					}
				}
							
				if (document.getElementById('serviceTblLength').value >= 0)	{
					var a	=	document.getElementById('serviceTblLength').value;
					var b;
					for(b=1; b<=a;b++) {
						if(document.getElementById('txtRow1'+b).checked == true) {
							var val =	document.getElementById('serviceQuantity'+b).value;
							if(val==0  || val <= 0) {
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Episode', 
									message:  'Quantity should be possitive No Only', 
									timeout:   2000 
								});
								return false;
							}
						}
					}
				}
				set(target);
				var formStatus = $('#saveForm').validationEngine('validate');
				if(!formStatus) {
					return false;
				}
				return true;
	}
		function getPractionerUnitsList(desc,unitsId){
			var depId=document.getElementById("deptIdAttending").value;
			getRoasterDocotrsUnitsList(desc,depId,unitsId);
		}
			function datecheck() {
				var date1		=	document.getElementById('triageDate').value;
				var day1;
				var month1;
				var year1;
				var date1array	=	new Array();
				date1array		=	date1.split('/');
				day1			=	date1array[0];
				month1			=	date1array[1];
				year1			=	date1array[2];
				var date11		=	new Date(year1,month1-1,day1);
		  		var today		=	new Date();
				if(today.getTime() < date11.getTime()) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'From Date should Not be greater than Current Date', 
						timeout:   2000 
					});
					return false;
				} else {
					return true;
				}	
			}
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			
			function loadValues() {
				var total=new Number(0);
			<% 	if(request.getAttribute("formBean") != null) {
					form 			=	(EpisodeDetailsTbl) request.getAttribute("formBean"); 
					if(form.getPatientDetailsTbl() != null) { %>
						document.getElementById("patientId").value		=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
						document.getElementById("genDate").value		=	'<%=sdf1.format(form.getGeneratedDate())%>';
						document.getElementById("genTime").value		=	'<%=sdf.format(form.getGeneratedTime())%>';
						
				<%		String fullName	=	"";
						fullName = util.getPatientFullName(form.getPatientDetailsTbl());
						%>
						document.getElementById("patientName").value	=	'<%=fullName%>';
				<%		
						if(form.getPatientDetailsTbl().getMasterInterPatCategoryTbl()!=null){ %>
							document.getElementById("interPatientCategory").value		=	'<%=form.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer()%>';
				<%		}else{%>
							document.getElementById("interPatientCategory").value		=	0.00;
				<%		}
						if(form.getPatientDetailsTbl().getMasterPatientcategoryTbl()!=null){ %>
							document.getElementById("patCatogory").value		=	'<%=form.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()%>';
				<%		}else{%>
							document.getElementById("patCatogory").value		=	'';
				<%		}if(form.getPatientDetailsTbl().getDob()!=null){ %>
							document.getElementById("opPatAge").value		=	'<%=util.convertDatetoAge(dateFormatt.format(form.getPatientDetailsTbl().getDob()))%>';
				<%		}else{%>
							document.getElementById("opPatAge").value		=	'';
				<%		}if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getMasterGenderTbl()!=null && form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){ %>
							document.getElementById("opPatGender").value		=	'<%=form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
				<%		}else{%>
							document.getElementById("opPatGender").value		=	'';
				<%		}if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getCorrHsno()!=null){ %>
							document.getElementById("opPatAddress").value		=	'<%=form.getPatientDetailsTbl().getCorrHsno()%>';
				<%		}if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getCorrStreet()!=null){%>
							document.getElementById("opPatAddress").value		=	document.getElementById("opPatAddress").value+" "+'<%=form.getPatientDetailsTbl().getCorrStreet()%>';
				<%		}if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getCorrCity()!=null){%>
							document.getElementById("opPatAddress").value		=	document.getElementById("opPatAddress").value+" "+'<%=form.getPatientDetailsTbl().getCorrCity()%>';
				<%		}if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getFatherName()!=null){ %>
							document.getElementById("fatherName").value		=	'<%=form.getPatientDetailsTbl().getFatherName()%>';
				<%		}else{%>
							document.getElementById("fatherName").value		=	'';
				<%		}if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getMotherName()!=null){ %>
							document.getElementById("motherName").value		=	'<%=form.getPatientDetailsTbl().getMotherName()%>';
				<%		}else{%>
							document.getElementById("motherName").value		=	'';
				<%		}if(form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getSpouseName()!=null){ %>
							document.getElementById("spouseName").value		=	'<%=form.getPatientDetailsTbl().getSpouseName()%>';
				<%		}else{%>
							document.getElementById("spouseName").value		=	'';
				<%		}
					}if(form.getMasterReferralSourceTbl() != null) { %>
						document.getElementById("referrelSourceId").value		=	'<%=form.getMasterReferralSourceTbl().getReferralSourceId()%>';
						refSource('<%=form.getMasterReferralSourceTbl().getReferralSourceId()%>');
			<%		}if(form.getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(form.getPhotoIdCard());%>
						document.getElementById('imagePath').style.display='block';
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
		      <%	}
			     /* if(form.getOnlineRegCheck()!=null && form.getOnlineRegCheck().equals("O")){ */%>
			            //console.log("------if---");
		             //  	document.getElementById("online1").checked        = true;		           
			          //  document.getElementById("online2").disabled       = true;
					//	document.getElementById("InstAptCharge").disabled = true;
            <%		/*}else if(form.getOnlineRegCheck()!=null && form.getOnlineRegCheck().equals("I")){ */%>
			            //console.log("------else if---");
		              // 	document.getElementById("InstAptCharge").checked  = true;
			         //   document.getElementById("online1").disabled       = true;
			          //  document.getElementById("online2").disabled       = true;
            <%		/*}else{*/ %>
                         //console.log("----else---");
			           //  document.getElementById("online2").checked        = true;
			            // document.getElementById("online1").disabled       = true;
						// document.getElementById("InstAptCharge").disabled = true;
            <%		/*}*/if(form.getRefDoctor() != null) { 	%>
						document.getElementById("refDoctor").value		=	'<%=form.getRefDoctor()%>';
			<%		} if(form.getRefHospital() != null) { 	%>
						document.getElementById("refHospital").value	=	'<%=form.getRefHospital()%>';
			<%		} if(form.getRemarks() != null) { 	%>
			            document.getElementById("remarks").value	=	'<%=form.getRemarks()%>';
            <%		}
			        if(form.getShedulingDetailsTbl() != null) { 	%>
						document.getElementById("walkin2").click();
						document.getElementById("schedulingId").value		=	'<%=form.getShedulingDetailsTbl().getShedulingId()%>';
						document.getElementById("schedulFrom").value		=	'<%=form.getShedulingDetailsTbl().getFromTime()%>';
						document.getElementById("schedulTo").value			=	'<%=form.getShedulingDetailsTbl().getToTime()%>';
						document.getElementById("schedulingSplty").value	=	'<%=form.getShedulingDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()%>';
						<%
						String doctorName = "";
						if(form.getShedulingDetailsTbl().getEmpDetailsTbl()!=null && form.getShedulingDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
							doctorName = form.getShedulingDetailsTbl().getEmpDetailsTbl().getFirstName();
						}if(form.getShedulingDetailsTbl().getEmpDetailsTbl()!=null && form.getShedulingDetailsTbl().getEmpDetailsTbl().getLastName()!=null){
							doctorName = doctorName+" "+form.getShedulingDetailsTbl().getEmpDetailsTbl().getLastName();
						}%>
						document.getElementById("schedulingDoctor").value	=	'<%=doctorName%>';
			<%		}if(form.getEpisodeType() != null && !form.getEpisodeType().equals("")) { 	%>
						$("#episodeType option[value='<%=form.getEpisodeType()%>']").attr("selected",true);
						$("#episodeType option[value!='<%=form.getEpisodeType()%>']").attr("disabled","disabled");
						episodeFields('<%=form.getEpisodeType()%>','update');
			<%		}if(form.getDeptCategory() != null && !form.getDeptCategory().equals("")) { 	%>
						$("#departmentCat option[value='<%=form.getDeptCategory()%>']").attr("selected",true);
						$("#departmentCat option[value!='<%=form.getDeptCategory()%>']").attr("disabled","disabled");
			<%		}if(form.getMasterVisitTypeTbl() != null) { 	%>
						$("#visitId option[value='<%=form.getMasterVisitTypeTbl().getVisitTypeId()%>']").attr("selected",true);
						$("#visitId option[value!='<%=form.getMasterVisitTypeTbl().getVisitTypeId()%>']").attr("disabled","disabled");
			<%		}if(form.getMasterDepartmentTbl() != null) { 	%>
						$("#deptIdAttending option[value='<%=form.getMasterDepartmentTbl().getDeptId()%>']").attr("selected",true);
						$("#deptIdAttending option[value!='<%=form.getMasterDepartmentTbl().getDeptId()%>']").attr("disabled","disabled");
			<%		}if(form.getEmpDetailsTbl() != null) { 	%>
						$("#consultingDoctorAttending option[value='<%=form.getEmpDetailsTbl().getEmployeeId()%>']").attr("selected",true);
						$("#consultingDoctorAttending option[value!='<%=form.getEmpDetailsTbl().getEmployeeId()%>']").attr("disabled","disabled");
			<%		}if(form.getMasterNursingStationTbl() != null && form.getMasterNursingStationTbl().getNursingStationId()!=null) { 	%>
						$("#nursingStationId option[value='<%=form.getMasterNursingStationTbl().getNursingStationId()%>']").attr("selected",true);
						$("#nursingStationId option[value!='<%=form.getMasterNursingStationTbl().getNursingStationId()%>']").attr("disabled","disabled");
			<%		}if(form.getBedId() != null && form.getBedId().getBedId()!=null) { 	%>
						$("#ipBedId option[value='<%=form.getBedId().getBedId()%>']").attr("selected",true);
						$("#ipBedId option[value!='<%=form.getBedId().getBedId()%>']").attr("disabled","disabled");
			<%		}if(form.getMasterDepartmentTblForPrimaryDoctor()!= null) { 	%>
						document.getElementById("deptPrimaryId").value	= 	'<%=form.getMasterDepartmentTblForPrimaryDoctor().getDeptId()%>';
			<%		}if(form.getPrimaryEmpDetailsTbl()!= null) { 	%>
						document.getElementById("doctorPrimaryId").value	= 	'<%=form.getPrimaryEmpDetailsTbl().getEmployeeId()%>';
			<%		}if(form.getErLocation()!= null) { 	%>
						document.getElementById("erLocation").value	= 	'<%=form.getErLocation()%>';
			<%		}if(form.getErModeOfArrival()!= null) { 	%>
						document.getElementById("erModeOfArrival").value	= 	'<%=form.getErModeOfArrival()%>';
			<%		}if(form.getErEmailId()!= null) { 	%>
						document.getElementById("erEmailId").value	= 	'<%=form.getErEmailId()%>';
			<%		}if(form.getErEscortAmbulanceServ()!= null) { 	%>
						document.getElementById("erEscortAmbulanceServ").value	= 	'<%=form.getErEscortAmbulanceServ()%>';
			<%		}if(form.getErEscortAmbulanceContact()!= null) { 	%>
						document.getElementById("erEscortAmbulanceContact").value	= 	'<%=form.getErEscortAmbulanceContact()%>';
			<%		}if(form.getErVehicleRegnNo()!= null) { 	%>
						document.getElementById("erVehicleRegnNo").value	= 	'<%=form.getErVehicleRegnNo()%>';
			<%		}if(form.getMasterErAccompanyTbl() != null) { 	%>
						$("#accompaniedId option[value='<%=form.getMasterErAccompanyTbl().getErAccompanyId()%>']").attr("selected",true);
						$("#accompaniedId option[value!='<%=form.getMasterErAccompanyTbl().getErAccompanyId()%>']").attr("disabled","disabled");
			<%		}if(form.getMasterRelationTbl() != null) { 	%>
						$("#relationId option[value='<%=form.getMasterRelationTbl().getRelationId()%>']").attr("selected",true);
						$("#relationId option[value!='<%=form.getMasterRelationTbl().getRelationId()%>']").attr("disabled","disabled");
			<%		}String erAdd	=	"";
					if(form.getErAddress()!=null){ 
						erAdd=form.getErAddress().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");
					}  %>
					var erAddress = "<%=erAdd%>";
					//while(erAddress.contains('<br/>')) {
					while(erAddress.indexOf('<br/>') != -1) {	
						erAddress = erAddress.replace('<br/>', '\n');
					}
					document.getElementById("erAddress").value = erAddress;
			<%		String erremark	=	"";
					if(form.getErRemarks()!=null){ 
						erremark=form.getErRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");
					}  %>
					var erRemarkss = "<%=erremark%>";
					//while(erRemarkss.contains('<br/>')) {
					while(erRemarkss.indexOf('<br/>') != -1) {
						erRemarkss = erRemarkss.replace('<br/>', '\n');
					}
					document.getElementById("erRemarks").value = erRemarkss;
			<%		String unAssremark	=	"";
					if(form.getUnAssRemarks()!=null){ 
						unAssremark=form.getUnAssRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");
					}  %>
					var unRemarkss = "<%=unAssremark%>";
					//while(unRemarkss.contains('<br/>')) {
					while(unRemarkss.indexOf('<br/>') != -1) {	
						unRemarkss = unRemarkss.replace('<br/>', '\n');
					}
					document.getElementById("unAssRemarks").value = unRemarkss;
			<%		if(form.getErVisitDateTime()!=null){ %>
						document.getElementById("visitDate").value	 	 = 	'<%=sdf.format(form.getErVisitDateTime())%>';
						$('#fromDate1').attr('readonly',true).datepicker("destroy");
		   <%		}if(form.getErmasterCountryTbl() != null) { 	%>
						$("#permanentCountry option[value='<%=form.getErmasterCountryTbl().getCountryId()%>']").attr("selected",true);
						$("#permanentCountry option[value!='<%=form.getErmasterCountryTbl().getCountryId()%>']").attr("disabled","disabled");
			<%		}if(form.getMasterStateTbl() != null) { 	%>
						$("#permanentState option[value='<%=form.getMasterStateTbl().getStateId()%>']").attr("selected",true);
						$("#permanentState option[value!='<%=form.getMasterStateTbl().getStateId()%>']").attr("disabled","disabled");
			<%		}if(form.getErmasterDistrictTbl() != null) { 	%>
						$("#cityId option[value='<%=form.getErmasterDistrictTbl().getDistrictId()%>']").attr("selected",true);
						$("#cityId option[value!='<%=form.getErmasterDistrictTbl().getDistrictId()%>']").attr("disabled","disabled");
			<%		}if(request.getAttribute("bookBed")!=null && !request.getAttribute("bookBed").equals("")){
						BookBedTbl bookBed	=	(BookBedTbl)request.getAttribute("bookBed");
						if(bookBed!= null && !bookBed.equals("")){
							if(form.getEpisodeType() != null && !form.getEpisodeType().equals("emg")){ %>
								document.getElementById("bedValues").style.display			=	"none";
							//	document.getElementById("bedNumber").value	= 	'<%=bookBed.getMasterBedTbl().getBedName()%>';
							//	document.getElementById("wardNumber").value	= 	'<%=bookBed.getMasterRateTypeTbl().getRateTypeDesc()%>';
				<%			}else{ %>
								document.getElementById("emgbedNumber").value	= 	'<%=bookBed.getMasterBedTbl().getBedName()%>';
				<%				if(bookBed.getMasterRateTypeTbl()!=null && bookBed.getMasterRateTypeTbl().getPriorityZone()!=null){
									if(bookBed.getMasterRateTypeTbl().getPriorityZone().equals("R")){  %>
										document.getElementById("priorityzone1").checked=true;
										document.getElementById('treatmentAreaRow').style.display='table-row';
										$('#search').hide();
										$('#Search').hide();
				<%					}else if(bookBed.getMasterRateTypeTbl().getPriorityZone().equals("Y")){  %>
										document.getElementById("priorityzone2").checked=true;
										document.getElementById('treatmentAreaRow').style.display='table-row';
										$('#search').hide();
										$('#Search').hide();
				<%					}else if(bookBed.getMasterRateTypeTbl().getPriorityZone().equals("G")){  %>
										document.getElementById("priorityzone3").checked=true;
										document.getElementById('treatmentAreaRow').style.display='table-row';
										$('#search').hide();
										$('#Search').hide();
				<%					}if(form.getErPriorityDesc()!=null){  %>
										document.getElementById("erPriorityDesc").value='<%=form.getErPriorityDesc()%>';
				<%					}  %>
									$("#treatmentId option[value='<%=bookBed.getMasterRateTypeTbl().getRateTypeId()%>']").attr("selected",true);
									$("#treatmentId option[value!='<%=bookBed.getMasterRateTypeTbl().getRateTypeId()%>']").attr("disabled","disabled");
				<%				}
								
							}
						}
					}else{
						if(form.getEpisodeType() != null && form.getEpisodeType().equals("emg")){ %>
							document.getElementById('treatmentAreaRow').style.display='table-row';
							$('#search').hide();
							$('#Search').hide();
							$('#emgSearch').show();
							
					<%	}
					}if(form.getErIsDisaster()!= null && form.getErIsDisaster()==(byte)1){   %>
						document.getElementById("erIsDisaster").click();
			<%			if(form.getErDisasterArea()!=null){  %>
							document.getElementById("erDisasterArea").value	= 	'<%=form.getErDisasterArea()%>';
			<%			}
					}if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("update")) {	%>	
							document.getElementById("episodeId").value	= 	'<%=form.getEpisodeId()%>';
			<%			}
					}if(request.getAttribute("payerList") != null && !request.getAttribute("payerList").equals("")) {
						ArrayList	payerList	=	(ArrayList)request.getAttribute("payerList");
						if(payerList.size()>0){
							Iterator epPay	=	payerList.iterator();	
							int ep	=	1;
							while(epPay.hasNext()){
								EpisodePayerPlanTbl epPayer		=	(EpisodePayerPlanTbl)epPay.next();
								//if(payerList.size()>= ep){
									if(ep==1){
										if(epPayer.getActivePayer().equals("1")){ 
										%>
											document.getElementById("payerCheck<%=ep%>").checked=true;
								<%			if(epPayer.getMasterRateTypeTbl() != null) { 	%>
												$("#rateTypeIdEpisode option[value='<%=epPayer.getMasterRateTypeTbl().getRateTypeId()%>']").attr("selected",true);
												$("#rateTypeIdEpisode option[value!='<%=epPayer.getMasterRateTypeTbl().getRateTypeId()%>']").attr("disabled","disabled");
									<%		}
										}else{ %>
											document.getElementById("payerCheck<%=ep%>").checked=false;
									<%	}if(epPayer.getPolicyNo()!=null){ %>
											document.getElementById("policyNo<%=ep%>").value	 	 = 	'<%=epPayer.getPolicyNo()%>';
							<%			}if(epPayer.getPrimaryInsurer()!=null){ %>
											document.getElementById("primaryInsurer<%=ep%>").value	 	 = 	'<%=epPayer.getPrimaryInsurer()%>';
											document.getElementById("primaryInsurer<%=ep%>").readOnly = true;
							<%			}if(epPayer.getValidUpto()!=null){ %>
											document.getElementById("validUpto<%=ep%>").value	 	 = 	'<%=sdf1.format(epPayer.getValidUpto())%>';
											document.getElementById("validUpto<%=ep%>").readOnly = true;
							<%			}
							            if(epPayer.getRank()!=null){ %>
											document.getElementById("rank<%=ep%>").value	 	 = 	'<%=epPayer.getRank()%>';
							<%			} 
										if(epPayer.getAlNo()!=null){ %>
											document.getElementById("alNo<%=ep%>").value	 	 = 	'<%=epPayer.getAlNo()%>';
							<%			}if(epPayer.getEmployeeName()!=null){ %>
											document.getElementById("employeeName<%=ep%>").value	 	 = 	'<%= epPayer.getEmployeeName()%>';
							<%			}if(epPayer.getClaimIdNo()!=null){ %>
											document.getElementById("claimIdNo<%=ep%>").value	 	 = 	'<%= epPayer.getClaimIdNo()%>';
							<%			}if(epPayer.getReferredBy()!=null){ %>
											document.getElementById("referredBy<%=ep%>").value	 	 = 	'<%=epPayer.getReferredBy()%>';
							<%			}if(epPayer.getCreditLimit()!=null){ %>
											document.getElementById("creditLimit<%=ep%>").value	 	 = 	'<%=epPayer.getCreditLimit()%>';
							<%			}if(epPayer.getMsCustomerSpTblByTariff()!=null){ %>
											document.getElementById("payerTarrif<%=ep%>").value	 	 = 	'<%=epPayer.getMsCustomerSpTblByTariff().getCustomerSpCode()%>';
							<%			}if(epPayer.getEpisodePayerPlanId()!= null){ %>
											document.getElementById("episodePayerPlan<%=ep%>").value	 	 = 	'<%=epPayer.getEpisodePayerPlanId()%>';
											document.getElementById("episodePayerPlan<%=ep%>").readOnly = true;
							<%			}
									}else{ %>
										addPayerRows(<%=ep%>);
							<%			if(epPayer.getActivePayer().equals("1")){ 
								%>
											document.getElementById("payerCheck<%=ep%>").checked=true;
							<%		   		if(epPayer.getMasterRateTypeTbl() != null) { 	%>
												$("#rateTypeIdEpisode option[value='<%=epPayer.getMasterRateTypeTbl().getRateTypeId()%>']").attr("selected",true);
												$("#rateTypeIdEpisode option[value!='<%=epPayer.getMasterRateTypeTbl().getRateTypeId()%>']").attr("disabled","disabled");
							<%				}
										}  
										if(epPayer.getMsCustomerSpTbl()!=null && epPayer.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null){ %>
											$("#customerGroup<%=ep%> option[value='<%=epPayer.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode()%>']").attr("selected",true);
											$("#customerGroup<%=ep%> option[value!='<%=epPayer.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode()%>']").attr("disabled","disabled");
											$("#payerPlan<%=ep%> option[value='<%=epPayer.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected",true);
											$("#payerPlan<%=ep%> option[value!='<%=epPayer.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
							<%			}if(epPayer.getMsCustomerSpTbl()!=null && epPayer.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl()!=null && !epPayer.getMsCustomerSpTbl().getMsCustAcctGrpSpTbl().getCustAcctGrpSpCode().equalsIgnoreCase("Z004")){%>
												document.getElementById('insuranceComp<%=ep%>').disabled=true;
							<%			}if(epPayer.getMasterPayerInsuranceTbl()!=null){ %>
											$("#insuranceComp<%=ep%> option[value='<%=epPayer.getMasterPayerInsuranceTbl().getPayerInsuranceCode()%>']").attr("selected",true);
											$("#insuranceComp<%=ep%> option[value!='<%=epPayer.getMasterPayerInsuranceTbl().getPayerInsuranceCode()%>']").attr("disabled","disabled");
							<%			}if(epPayer.getMsCustomerSpTblByTariff()!=null){ %>
											document.getElementById("payerTarrif<%=ep%>").value	 	 = 	'<%=epPayer.getMsCustomerSpTblByTariff().getCustomerSpCode()%>';
							<%			}if(epPayer.getPolicyNo()!=null){ %>
											document.getElementById("policyNo<%=ep%>").value	 	 = 	'<%=epPayer.getPolicyNo()%>';
							<%			}if(epPayer.getPrimaryInsurer()!=null){ %>
											document.getElementById("primaryInsurer<%=ep%>").value	 	 = 	'<%=epPayer.getPrimaryInsurer()%>';
											document.getElementById("primaryInsurer<%=ep%>").readOnly = true;
							<%			}if(epPayer.getValidUpto()!=null){ %>
											document.getElementById("validUpto<%=ep%>").value	 	 = 	'<%=sdf1.format(epPayer.getValidUpto())%>';
											document.getElementById("validUpto<%=ep%>").readOnly = true;
							<%			}if(epPayer.getRank()!=null){ %>
											document.getElementById("rank<%=ep%>").value	 	 = 	'<%=epPayer.getRank()%>';
							<%			}if(epPayer.getAlNo()!=null){ %>
											document.getElementById("alNo<%=ep%>").value	 	 = 	'<%=epPayer.getAlNo()%>';
							<%			}if(epPayer.getEmployeeName()!=null){ %>
											document.getElementById("employeeName<%=ep%>").value	 = 	'<%= epPayer.getEmployeeName()%>';
							<%			}if(epPayer.getClaimIdNo()!=null){ %>
											document.getElementById("claimIdNo<%=ep%>").value	 	 = 	'<%= epPayer.getClaimIdNo()%>';
							<%			}if(epPayer.getReferredBy()!=null){ %>
											document.getElementById("referredBy<%=ep%>").value	 	 = 	'<%=epPayer.getReferredBy()%>';
							<%			}if(epPayer.getCreditLimit()!=null){ %>
											document.getElementById("creditLimit<%=ep%>").value	 	 = 	'<%=epPayer.getCreditLimit()%>';
							<%			}if(epPayer.getEpisodePayerPlanId()!=null){ %>
											document.getElementById("episodePayerPlan<%=ep%>").value	 	 = 	'<%=epPayer.getEpisodePayerPlanId()%>';
											document.getElementById("episodePayerPlan<%=ep%>").readOnly = true;
							<%			}
									}
								//}
								ep++;	
							}
						}
					}if(request.getAttribute("episodIpdEmgDacList") != null && !request.getAttribute("episodIpdEmgDacList").equals("")) {
						ArrayList	serList	=	(ArrayList)request.getAttribute("episodIpdEmgDacList");
						if(serList.size()>0){ 
							Iterator serListIt	=	serList.iterator();	
							int ep	=	1;
							while(serListIt.hasNext()){
								EpisodeServiceRenderedTbl epSer		=	(EpisodeServiceRenderedTbl)serListIt.next(); %>
								addServiceRows('');
						<%		if(epSer.getServiceRenderedId() != null) { 	%>
									document.getElementById("serviceRenderedIdOpd<%=ep%>").value    = 	'<%=epSer.getServiceRenderedId()%>';
						<%		}if(epSer.getMasterMaterialGroupSpTbl() != null) { 	%>
									document.getElementById("serviceGroupID<%=ep%>").value	 	    = 	'<%=epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>';
									document.getElementById("grpDesc<%=ep%>").innerHTML	 	        = 	'<%=epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%>';
						<%		}if(epSer.getMasterDepartmentTbl() != null) { 	%>
									document.getElementById("serviceDepartmentID<%=ep%>").value  	= 	'<%=epSer.getMasterDepartmentTbl().getDeptId()%>';
									document.getElementById("deptDesc<%=ep%>").innerHTML	 	    = 	'<%=epSer.getMasterDepartmentTbl().getDepartmentDesc()%>';
						<%		}if(epSer.getMsMatServiceHeaderSpTbl() != null) { 	%>
									document.getElementById("serviceItemID<%=ep%>").value			= 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
						<%		}
								String serAlias="";
								if(epSer.getMsMatServiceHeaderSpTbl() != null && epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
									if(epSer.getServiceAlias()!=null && epSer.getMsServicePackRateTbl()!=null && epSer.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
										serAlias = epSer.getServiceAlias()+"("+epSer.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+")";
									}
								}else if(epSer.getServiceAlias()!=null && !epSer.getServiceAlias().equals("")){
									serAlias = epSer.getServiceAlias();
								}else{
									serAlias=epSer.getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}%>
								document.getElementById("matSerDesc<%=ep%>").innerHTML	 	    = 	'<%=serAlias%>';
						<%		if(epSer.getServiceAlias()!= null && !epSer.getServiceAlias().equals("")) { 	%>
									document.getElementById("serviceAlias<%=ep%>").value			= 	'<%=epSer.getServiceAlias()%>';
						<%		}if(epSer.getServicePrice() != null) { 	%>
									document.getElementById("servicePrice<%=ep%>").value			= 	'<%=epSer.getServicePrice()%>';
									document.getElementById("servicePriceVal<%=ep%>").innerHTML	 	 = 	'<%=epSer.getServicePrice()%>';
						<%		}if(epSer.getQuantity() != null) { 	%>
									document.getElementById("serviceQuantity<%=ep%>").value			= 	'<%=epSer.getQuantity()%>';
									document.getElementById("serviceQuantity<%=ep%>").readOnly = true;  
									document.getElementById("netPrice<%=ep%>").innerHTML	 	 = 	'<%=epSer.getServicePrice() * epSer.getQuantity()%>';
						<%		}if(epSer.getMsMatServiceHeaderSpTbl()!= null && epSer.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl() != null) { 	%>
									document.getElementById("uomSer<%=ep%>").innerHTML			= 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl().getUomSpDesc()%>';
									document.getElementById("uomSer<%=ep%>").readOnly = true;
						<%		}if(epSer.getPriority() != null && epSer.getPriority()==(byte)1) { 	%>
									document.getElementById("servicePriority<%=ep%>").checked=true;
						<%		}else{ %>
									document.getElementById("servicePriority<%=ep%>").checked=false;
						<%		}if(epSer.getMsCustomerSpTbl()!= null) { 	%>
									document.getElementById("payerLineID<%=ep%>").value			= 	'<%=epSer.getMsCustomerSpTbl().getCustomerSpCode()%>';
						<%		}if(epSer.getServiceAvail()!= null && epSer.getServiceAvail()==(byte)1) { 	%>
									document.getElementById("serviceAvailed<%=ep%>").value			= 	'1';
						<%		}else{ %>
									document.getElementById("serviceAvailed<%=ep%>").value			= 	'0';
						<%		}if(epSer.getOrderId()!= null){%>
									document.getElementById("orderId<%=ep%>").innerHTML			= 	'<%=epSer.getOrderId()%>';
						<%		}if(epSer.getCaptureFrom()!= null){
									if(epSer.getCaptureFrom().equalsIgnoreCase("Episode")){%>
										document.getElementById("captureFrom<%=ep%>").innerHTML = 'Encounter';
								<%	}else{%>
										document.getElementById("captureFrom<%=ep%>").innerHTML			= 	'<%=epSer.getCaptureFrom()%>';
								<%	}
								}if(epSer.getGeneratedTime()!= null){%>
									document.getElementById("generatedTime<%=ep%>").innerHTML			= 	'<%=sdfT.format(epSer.getGeneratedTime())%>';
						<%		}%>
								if(document.getElementById("servicePriceVal<%=ep%>").value!=''){
									total = total + parseFloat(document.getElementById("servicePriceVal<%=ep%>").innerHTML);
								}
						<%		ep++;
							}%>
							$('#grandTotal').val(total.toFixed(2));
					<%	}
					}if(request.getAttribute("episodeProcList") != null && !request.getAttribute("episodeProcList").equals("")) {
						ArrayList	proList	=	(ArrayList)request.getAttribute("episodeProcList");
						if(proList.size()>0){ 
							Iterator proListIt	=	proList.iterator();	
							int ep	=	1;
							while(proListIt.hasNext()){
								EpisodeServiceRenderedTbl epSer		=	(EpisodeServiceRenderedTbl)proListIt.next(); %>
								addRowProceduresTable('');
						<%		if(epSer.getServiceRenderedId() != null) { 	%>
									document.getElementById("pserviceRenderedId<%=ep%>").value    = 	'<%=epSer.getServiceRenderedId()%>';
						<%		}if(epSer.getMasterMaterialGroupSpTbl() != null) { 	%>
									document.getElementById("pserviceGroupID<%=ep%>").value	 	    = 	'<%=epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>';
									document.getElementById("pgrpDesc<%=ep%>").innerHTML	 	        = 	'<%=epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%>';
						<%		}if(epSer.getMasterDepartmentTbl() != null) { 	%>
									document.getElementById("pserviceDepartmentID<%=ep%>").value  	= 	'<%=epSer.getMasterDepartmentTbl().getDeptId()%>';
									document.getElementById("pdeptDesc<%=ep%>").innerHTML	 	    = 	'<%=epSer.getMasterDepartmentTbl().getDepartmentDesc()%>';
						<%		}if(epSer.getMsMatServiceHeaderSpTbl() != null) { 	%>
									document.getElementById("pserviceItemID<%=ep%>").value			= 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
						<%		}if(epSer.getServiceAlias()!= null && !epSer.getServiceAlias().equals("")) { 	%>
									document.getElementById("pserviceAlias<%=ep%>").value			= 	'<%=epSer.getServiceAlias()%>';
									document.getElementById("pmatSerDesc<%=ep%>").innerHTML	 	    = 	'<%=epSer.getServiceAlias()%>';
						<%		}else{%>
									document.getElementById("pserviceAlias<%=ep%>").value			= 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
									document.getElementById("pmatSerDesc<%=ep%>").innerHTML	 	    = 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
						<%		}if(epSer.getServicePrice() != null) { 	%>
									document.getElementById("pservicePrice<%=ep%>").value			= 	'<%=epSer.getServicePrice()%>';
									document.getElementById("pservicePriceVal<%=ep%>").innerHTML	 	 = 	'<%=epSer.getServicePrice()%>';
						<%		}if(epSer.getQuantity() != null) { 	%>
									document.getElementById("pserviceQuantity<%=ep%>").value			= 	'<%=epSer.getQuantity()%>';
									document.getElementById("pserviceQuantity<%=ep%>").readOnly = true;  
									document.getElementById("pnetPrice<%=ep%>").innerHTML	 	 = 	'<%=epSer.getServicePrice() * epSer.getQuantity()%>';
						<%		}if(epSer.getMsMatServiceHeaderSpTbl()!= null && epSer.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl() != null) { 	%>
									document.getElementById("puomSer<%=ep%>").innerHTML			= 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl().getUomSpDesc()%>';
									document.getElementById("puomSer<%=ep%>").readOnly = true;
						<%		}if(epSer.getPriority() != null && epSer.getPriority()==(byte)1) { 	%>
									document.getElementById("pservicePriority<%=ep%>").checked=true;
						<%		}else{ %>
									document.getElementById("pservicePriority<%=ep%>").checked=false;
						<%		}if(epSer.getMsCustomerSpTbl()!= null) { 	%>
									document.getElementById("ppayerLineID<%=ep%>").value			= 	'<%=epSer.getMsCustomerSpTbl().getCustomerSpCode()%>';
						<%		}if(epSer.getEmpDetailsTblForProcHealthCheck()!= null) { %>
									document.getElementById("pdoctorIdForSer<%=ep%>").innerHTML			= 	'<%=epSer.getEmpDetailsTblForProcHealthCheck().getFirstName()%>';
						<%		}if(epSer.getServiceAvail()!= null && epSer.getServiceAvail()==(byte)1) { 	%>
									document.getElementById("pserviceAvailed<%=ep%>").value			= 	'1';
						<%		}else{ %>
									document.getElementById("pserviceAvailed<%=ep%>").value			= 	'0';
						<%		}if(epSer.getEmpDetailsTblForProcHealthCheck()!= null ) { 	
									procDoctorId = epSer.getEmpDetailsTblForProcHealthCheck().getEmployeeId().toString();%>
									document.getElementById('procedureDoctorId').value = <%=procDoctorId%>;
						<%		}if(epSer.getOrderId()!= null){%>
									document.getElementById("procOrderId<%=ep%>").innerHTML			= 	'<%=epSer.getOrderId()%>';
						<%		}if(epSer.getCaptureFrom()!= null){
									if(epSer.getCaptureFrom().equalsIgnoreCase("Episode")){%>
										document.getElementById("procCaptureFrom<%=ep%>").innerHTML = 'Encounter';
								<%	}else{%>
										document.getElementById("procCaptureFrom<%=ep%>").innerHTML			= 	'<%=epSer.getCaptureFrom()%>';
								<%	}
								}if(epSer.getGeneratedTime()!= null){%>
									document.getElementById("procGeneratedTime<%=ep%>").innerHTML			= 	'<%=sdfT.format(epSer.getGeneratedTime())%>';
						<%		}
							ep++;
							}
						}
					}if(request.getAttribute("episodeHealthCheckList") != null && !request.getAttribute("episodeHealthCheckList").equals("")) {
						ArrayList	checkList	=	(ArrayList)request.getAttribute("episodeHealthCheckList");
						if(checkList.size()>0){ 
							Iterator checkListIt	=	checkList.iterator();	
							int ep	=	1;
							while(checkListIt.hasNext()){
								EpisodeServiceRenderedTbl epSer		=	(EpisodeServiceRenderedTbl)checkListIt.next(); 
								if(epSer.getMsMatServiceHeaderSpTbl() != null) { 	%>
									addRowHealthCheckTable('','<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>');
						<%		}
								if(epSer.getServiceRenderedId() != null) { 	%>
									document.getElementById("hserviceRenderedId<%=ep%>").value    = 	'<%=epSer.getServiceRenderedId()%>';
						<%		}if(epSer.getMasterMaterialGroupSpTbl() != null) { 	%>
									document.getElementById("hserviceGroupID<%=ep%>").value	 	    = 	'<%=epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>';
									document.getElementById("hgrpDesc<%=ep%>").innerHTML	 	        = 	'<%=epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%>';
						<%		}if(epSer.getMasterDepartmentTbl() != null) { 	%>
									document.getElementById("hserviceDepartmentID<%=ep%>").value  	= 	'<%=epSer.getMasterDepartmentTbl().getDeptId()%>';
									document.getElementById("hdeptDesc<%=ep%>").innerHTML	 	    = 	'<%=epSer.getMasterDepartmentTbl().getDepartmentDesc()%>';
						<%		}if(epSer.getMsMatServiceHeaderSpTbl() != null) { 	%>
									document.getElementById("hserviceItemID<%=ep%>").value			= 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
									document.getElementById("hmatSerDesc<%=ep%>").innerHTML	 	    = 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
						<%		}if(epSer.getMatServiceHeaderSpTblForBOM() != null) { 	%>
									document.getElementById("healthPackageIdBOM<%=ep%>").value			= 	'<%=epSer.getMatServiceHeaderSpTblForBOM().getMaterialServiceSpId()%>';
									document.getElementById("healthPackageIdBOM<%=ep%>").innerHTML	 	    = 	'<%=epSer.getMatServiceHeaderSpTblForBOM().getMaterialDesc()%>';
						<%		}else{ %>
									document.getElementById("healthPackageIdBOM<%=ep%>").value			= 	"";
									document.getElementById("healthPackageIdBOM<%=ep%>").innerHTML	 	= 	"";
						<%		}if(epSer.getServiceAlias()!= null && !epSer.getServiceAlias().equals("")) { 	%>
									document.getElementById("hserviceAlias<%=ep%>").value			= 	'<%=epSer.getServiceAlias()%>';
									document.getElementById("hmatSerDesc<%=ep%>").innerHTML	 	    = 	'<%=epSer.getServiceAlias()%>';
						<%		}else{%>
									document.getElementById("hserviceAlias<%=ep%>").value			= 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
									document.getElementById("hmatSerDesc<%=ep%>").innerHTML	 	    = 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
						<%		}if(epSer.getServicePrice() != null) { 	%>
									document.getElementById("hservicePrice<%=ep%>").value			= 	'<%=epSer.getServicePrice()%>';
									document.getElementById("hservicePriceVal<%=ep%>").innerHTML	 	 = 	'<%=epSer.getServicePrice()%>';
						<%		}if(epSer.getQuantity() != null) { 	%>
									document.getElementById("hserviceQuantity<%=ep%>").innerHTML			= 	'<%=epSer.getQuantity()%>';
									//document.getElementById("hserviceQuantity<%=ep%>").readOnly = true;  
									document.getElementById("hnetPrice<%=ep%>").innerHTML	 	 = 	'<%=epSer.getServicePrice() * epSer.getQuantity()%>';
						<%		}if(epSer.getMsMatServiceHeaderSpTbl()!= null && epSer.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl() != null) { 	%>
									document.getElementById("huomSer<%=ep%>").innerHTML			= 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMasterUomSpTbl().getUomSpDesc()%>';
									document.getElementById("huomSer<%=ep%>").readOnly = true;
						<%		}if(epSer.getPriority() != null && epSer.getPriority()==(byte)1) { 	%>
									document.getElementById("hservicePriority<%=ep%>").checked=true;
									document.getElementById("hservicePriority<%=ep%>").disabled		=	true;
						<%		}else{ %>
									document.getElementById("hservicePriority<%=ep%>").checked=false;
									document.getElementById("hservicePriority<%=ep%>").disabled		=	true;
						<%		}if(epSer.getMsCustomerSpTbl()!= null) { 	%>
									document.getElementById("hpayerLineID<%=ep%>").value			= 	'<%=epSer.getMsCustomerSpTbl().getCustomerSpCode()%>';
						<%		}if(epSer.getEmpDetailsTblForProcHealthCheck()!= null) { 	%>
									document.getElementById("hdoctorIdForSer<%=ep%>").innerHTML			= 	'<%=epSer.getEmpDetailsTblForProcHealthCheck().getFirstName()%>';
						<%		}if(epSer.getServiceAvail()!= null && epSer.getServiceAvail()==(byte)1) { 	%>
									document.getElementById("hserviceAvailed<%=ep%>").value			= 	'1';
						<%		}else{ %>
									document.getElementById("hserviceAvailed<%=ep%>").value			= 	'0';
						<%		}
								if(epSer.getMsMatServiceHeaderSpTbl()!=null && epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("DROP000021")){
									if(epSer.getIsPrimaryConsultant()!= null && epSer.getIsPrimaryConsultant()==(byte)1) { 	%>
										document.getElementById("hprimaryConsult<%=ep%>").checked		= 	true;
										document.getElementById("hprimaryConsult<%=ep%>").disabled		=	true;
							<%		}else{ %>
										document.getElementById("hprimaryConsult<%=ep%>").disabled		=	true;
							<%		}
								}if(epSer.getOrderId()!= null){%>
									document.getElementById("hlckOrderId<%=ep%>").innerHTML			= 	'<%=epSer.getOrderId()%>';
						<%		}if(epSer.getCaptureFrom()!= null){
									if(epSer.getCaptureFrom().equalsIgnoreCase("Episode")){%>
										document.getElementById("hlckCaptureFrom<%=ep%>").innerHTML = 'Encounter';
								<%	}else{%>
										document.getElementById("hlckCaptureFrom<%=ep%>").innerHTML			= 	'<%=epSer.getCaptureFrom()%>';
								<%	}
								}if(epSer.getGeneratedTime()!= null){%>
									document.getElementById("hlckGeneratedTime<%=ep%>").innerHTML			= 	'<%=sdfT.format(epSer.getGeneratedTime())%>';
						<%		}
							ep++;
							}
						}
					}
				}if(request.getAttribute("patientDetails")!=null){	System.out.println("=======patientDetails=========");
					PatientDetailsTbl pat	=	(PatientDetailsTbl)request.getAttribute("patientDetails"); 
					String patName			=	util.getPatientFullName(pat);
				   
					if(pat.getMasterInterPatCategoryTbl()!=null){ %>
						document.getElementById("interPatientCategory").value		=	'<%=pat.getMasterInterPatCategoryTbl().getInterPatCategoryPer()%>';
			<%		}else{%>
						document.getElementById("interPatientCategory").value		=	0.00;
			<%		}
					if(pat.getMasterPatientcategoryTbl()!=null){ %>
						document.getElementById("patCatogory").value		=	'<%=pat.getMasterPatientcategoryTbl().getPatientCategoryDesc()%>';
			<%		}else{%>
						document.getElementById("patCatogory").value		=	'';
			<%		}if(pat.getMasterGenderTbl()!=null && pat.getMasterGenderTbl().getGenderDesc()!=null){ %>
						document.getElementById("opPatGender").value		=	'<%=pat.getMasterGenderTbl().getGenderDesc()%>';
			<%		}else{%>
						document.getElementById("opPatGender").value		=	'';
			<%		}if(pat.getCorrHsno()!=null){ System.out.println("======address1========"+pat.getCorrHsno());%>
						document.getElementById("opPatAddress").value		=	'<%=pat.getCorrHsno()%>';
			<%		}if(pat.getCorrStreet()!=null){System.out.println("======address2========"+pat.getCorrStreet());%>
						document.getElementById("opPatAddress").value		=	document.getElementById("opPatAddress").value+" , "+'<%=pat.getCorrStreet()%>';
			<%		}if(pat.getCorrCity()!=null){System.out.println("======address3========"+pat.getCorrCity());%>
						document.getElementById("opPatAddress").value		=	document.getElementById("opPatAddress").value+" , "+'<%=pat.getCorrCity()%>';
			<%		}if(pat.getFatherName()!=null){ %>
						document.getElementById("fatherName").value		=	'<%=pat.getFatherName()%>';
			<%		}else{%>
						document.getElementById("fatherName").value		=	'';
			<%		}if(pat.getMotherName()!=null){ %>
						document.getElementById("motherName").value		=	'<%=pat.getMotherName()%>';
			<%		}else{%>
						document.getElementById("motherName").value		=	'';
			<%		}if(pat.getSpouseName()!=null){ %>
						document.getElementById("spouseName").value		=	'<%=pat.getSpouseName()%>';
			<%		}else{%>
						document.getElementById("spouseName").value		=	'';
			<%		}%>
					document.getElementById("patientId").value		=	'<%=pat.getPatientId()%>';
					document.getElementById("patientName").value	=	'<%=patName%>';
		   <%     	if(request.getAttribute("onlyForDefaultOPD")!=null && !request.getAttribute("onlyForDefaultOPD").equals("") && request.getAttribute("onlyForDefaultOPD").toString().equalsIgnoreCase("onlyForDefaultOPD")){ %>
						document.getElementById("episodeType").value    =   'opd';
		  				episodeFields("opd",'');
		  				document.getElementById("visitId").value    =   '1'
		    <%	   }else if(request.getAttribute("onlyForDefaultOPD")!=null && !request.getAttribute("onlyForDefaultOPD").equals("") && request.getAttribute("onlyForDefaultOPD").toString().equalsIgnoreCase("diagnosticsForTemp")){ %>
						document.getElementById("episodeType").value    =   'diag';
		  				episodeFields("diag",'');
		  	<%	   }
		   
				}if(request.getAttribute("age")!=null){
					String age=(String)request.getAttribute("age"); %>
					<%if(age!=null){System.out.println("=============="+age); %>
						document.getElementById("opPatAge").value		=	'<%=age%>';
			<%		}else{%>
						document.getElementById("opPatAge").value		=	'';
			<%		}
				}
					if(request.getAttribute("epdPatId")!=null){
					String patId=(String)request.getAttribute("epdPatId"); %>
					document.getElementById("patientId").value		=	'<%=patId%>';
					<%if(patId.substring(0,2).equals("TM")){%>
						document.getElementById("onlyForDefaultOPD").value	=	"diagnosticsForTemp";
					<%}else{%>
						document.getElementById("onlyForDefaultOPD").value	=	"onlyForDefaultOPD";
					<%}%>
					document.saveForm.dispatch.value	=	'getLastEpisodeDetails';
					$("#saveForm")[0].submit();
				//	$('#referenceMedium').removeClass('validate[required]');
					$('#episodeType').removeClass('validate[required]');
					$('#deptIdAttending').removeClass('validate[required]');
					$('#consultingDoctorAttending').removeClass('validate[required]');
					$('#visitId').removeClass('validate[required]');
					$('#rateTypeIdEpisode').removeClass('validate[required]');
					$('#consultingDoctor').removeClass('validate[required]');
				//	$('#orderBy').removeClass('validate[required]');
					$('#payerPlan1').removeClass('validate[required]');
					$('#customerGroup1').removeClass('validate[required]');
					$('#referrelSourceId').removeClass('validate[required]');
				//	$('#deptId').removeClass('validate[required]');
				//	$('#identificationMark').removeClass('validate[required]');
			<%	} if(request.getAttribute("PayDivPatientId")!=null){
					String patId=(String)request.getAttribute("PayDivPatientId");  %>
					document.getElementById("payDivPatientId").value		=	'<%=patId%>';
			<%	} if(request.getAttribute("PayDivEpisodeId")!=null){
					String epiId=(String)request.getAttribute("PayDivEpisodeId");  %>
					document.getElementById("payDivEpisodeId").value		=	'<%=epiId%>';
			<%	} if(request.getAttribute("procedureId")!=null){
					String procId=(String)request.getAttribute("procedureId");  %>
					document.getElementById("payDivProcedureId").value		=	'<%=procId%>';
			<%	} %>	
			}
			
			function posChk(ev) {
				var top 	= 	($("#serviceId").position().top) +8;
				var left 	= 	$("#serviceId").position().left;				
				$('#suggestions').css('top',top);
				$('#suggestions').css('left',left);
			}
			
			$(function() {
				$('#validUpto1').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy'
				});
				$('#triageDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy'
				})
				 $('#chequeDate2').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
			});
			});
			
			function dynCalendar(num) {				
				$('#validUpto'+num).datepicker({ 
				 	minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			}
			
			function getEmgBedDetailsInUpdating(){
				getEmgBedDetailsInUpdate("","","");
			}
			
			function printPatient(pid,epiId) {
				//alert(pid);
				//var patTyp=document.getElementById("patientId").value;
				//alert("patType"+patTyp);
				var ptype=pid.substring(0,3);
				if(ptype!="EXT"){
					var queryString 	= 	"";	 
					//var pid				= 	document.getElementById("patientId").value;	 
					queryString 		= 	queryString +"patientId="+pid+"&episodeId="+epiId+"";   
					MM_openBrWindows('patientDetailsPrint.jsp?'+queryString,'','width=750,height=900');	
				}
			}
			
			function printPatientDetails(pid,epiId) {
				var queryString 	= 	"";	 
				//var pid				= 	document.getElementById("patientId").value;	
				//alert("pid"+pid);
				queryString 		= 	queryString +"patientId="+pid+"&episodeId="+epiId+"";   
				MM_openBrWindows('patientInfoPrint.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
				}
			
	       //Newly Added For Ipd
          function printIpdDetails(pid,epiId) {
				var queryString 	= 	"";	 
				var vid				= 	document.getElementById("visitId").value;	
				queryString 		= 	queryString +"patientId="+pid+"&episodeId="+epiId+"";   
				MM_openBrWindows('ipPrint.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
				}
			
			function MM_openBrWindows(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
          
			<% String patientFullname	= "";
				String patientGender	= "";
				String patientAge		= "";
				String episodeId    	= "";%>
			$(document).ready(function () {
			<%	if(request.getAttribute("update")!=null && !request.getAttribute("update").toString().equals("")){%>
					document.getElementById("requestFrom").value = "update";
			<%	}%>
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status")!=null){
					if(request.getAttribute("PayDivPatientId")!=null){
						String patId=(String)request.getAttribute("PayDivPatientId");
						String epiId=(String)request.getAttribute("PayDivEpisodeId");
						if(request.getAttribute("update")!=null || patId.substring(0,2).equals("TM") ){
						} else{
							if(request.getAttribute("visitType")!=null && !request.getAttribute("visitType").toString().equals("2")){ %>
						    /*  printPatient('<%=patId%>','<%=epiId%>'); 
							 	printPatientDetails('<%=patId%>','<%=epiId%>');*/
					  <%	} 
						}
					}  
					String receiptId="";
					if(request.getAttribute("receiptId")!=null){
					receiptId=	(String)request.getAttribute("receiptId");
					}
			        String status =(String)request.getAttribute("status"); 
					if(request.getAttribute("PateintFullName")!=null){
						patientFullname	=	(String)request.getAttribute("PateintFullName");	
					}
					if(request.getAttribute("patAge")!=null){
						patientAge	=	(String)request.getAttribute("patAge");	
					}
					if(request.getAttribute("patGender")!=null){
						patientGender	=	(String)request.getAttribute("patGender");	
					}
					if(request.getAttribute("episodeId")!=null){
						episodeId	=	(String)request.getAttribute("episodeId");	
					}
					if(request.getAttribute("procedureId")!=null){%>
						document.getElementById("payDivProcedureId").value = '<%=request.getAttribute("procedureId").toString()%>'
			<%		}if(request.getAttribute("procDocId")!=null && !request.getAttribute("procDocId").equals("")){
						procDoctorId = (String)request.getAttribute("procDocId");	%>
			<%		}
					if(request.getAttribute("PayDivPatientId")!=null && request.getAttribute("PayDivEpisodeId")!=null){  %>	
						document.getElementById("payDivPatientId").value	=	'<%=request.getAttribute("PayDivPatientId").toString()%>';
						document.getElementById("payDivEpisodeId").value	=	'<%=request.getAttribute("PayDivEpisodeId").toString()%>';
						var idType	=	document.getElementById("payDivEpisodeId").value;
						var prefixType = idType.substring(0,2); 
						if(prefixType!="" && (prefixType=='DC' || prefixType=='IP')){
							
							printIpdDetails(document.getElementById("payDivPatientId").value,document.getElementById("payDivEpisodeId").value);
							//dac ipd
							$('<div></div>').appendTo('body')
								//.html('<div><h5><%=status%> <br> Do you want to print details?</h5><h6><td>IP Labels Form</td><td><input type="checkbox" id="ipLablesFormId" name="ipLablesFormId"/></td><br><td>General consent Form</td><td><input type="checkbox" id="generalFormId" name="generalFormId"/></td><br><td>Admission consent Form</td><td><input type="checkbox" id="admisionFId" name="admisionFId" value="Admission"/></td><br><td>No Bed Availability consent Form</td><td><input type="checkbox" id="bedFormId" name="bedFormId" value="NoBed" /></td><br><td>Wrist Band</td><td ><input type="checkbox" id="bandId" name="bandId" value="Wristband" /></td> </div>')
								.html('<div><h5><%=status%> <br> Do you want to print details?</h5><h6><td>IP Labels Form</td><td><input type="checkbox" id="ipLablesFormId" name="ipLablesFormId"/></td><br><td>General consent Form</td><td><input type="checkbox" id="generalFormId" name="generalFormId"/></td><br><td>Admission consent Form</td><td><input type="checkbox" id="admisionFId" name="admisionFId" value="Admission"/></td><br><td>No Bed Availability consent Form</td><td><input type="checkbox" id="bedFormId" name="bedFormId" value="NoBed" /></td> </div>')
								.dialog({
									modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
									width: 'auto', resizable: false,
									buttons: {
										Close: function () {
											$(this).dialog("close");
										},Print: function () {
											var ipLabel		=	document.getElementById('ipLablesFormId').checked;
											var general		=	document.getElementById('generalFormId').checked;
											var admision	=	document.getElementById('admisionFId').checked;
											var nobed		=	document.getElementById('bedFormId').checked;
											//var bandIdPrint =   document.getElementById('bandId').checked;
											var patIdPrint	=	document.getElementById('payDivPatientId').value;
											var epiIdPrint	=	document.getElementById('payDivEpisodeId').value;
											//printSample(ipLabel,general,admision,nobed,bandIdPrint,patIdPrint,epiIdPrint);
											printSample(ipLabel,general,admision,nobed,patIdPrint,epiIdPrint);
											if(prefixType!="" && (prefixType=='OP' || prefixType=='DG' || prefixType=='HC')){
											//	openRedirect();
											}
											$(this).dialog("close");
										}
									},
									close: function (event, ui) {
										$(this).remove();
									}
							});
						}else if(prefixType!="" && (prefixType=='ER')){
							$('<div></div>').appendTo('body')
								.html('<div><h5><center><%=status%></center></h5></div>')
								.dialog({
									modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
									width: 'auto', resizable: false,
									buttons: {
										Close: function () {
											$(this).dialog("close");
										}
									},
									close: function (event, ui) {
										$(this).remove();
									}
								});
						}else if(prefixType!="" && (prefixType=='PR')){
							var prId = document.getElementById("payDivProcedureId").value;
							console.log("PRID--"+prId);
							if(prId=='PROC000002'){
								console.log("PRID1--"+prId);
								$('<div></div>').appendTo('body')
								.html('<div><h5><%=status%> <br> Do you want to print details?</h5><h6><td>Endoscopy General Form</td><td><input type="checkbox" id="endoscopyGenFormId" name="endoscopyGenFormId"/></td><br><td>Endoscopy consent Form</td><td><input type="checkbox" id="endoscopyConsentId" name="endoscopyConsentId" value="EndoscopyConsent"/></td><br><td>Endoscopy Procedures Form</td><td><input type="checkbox" id="endoscopyProcedureId" name="endoscopyProcedureId" value="EndoscopyProcedure" /></td><h6></div>')
								.dialog({
									modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
									width: 'auto', resizable: false,
									buttons: {
										Close: function () {
											$(this).dialog("close");
										},Print: function () {
											var general		=	document.getElementById('endoscopyGenFormId').checked;
											var consent		=	document.getElementById('endoscopyConsentId').checked;
											var form1		=	document.getElementById('endoscopyProcedureId').checked;
											var patIdPrint	=	document.getElementById('payDivPatientId').value;
											var epiIdPrint	=	document.getElementById('payDivEpisodeId').value;
											printEndoscopyForProc(general,consent,form1,patIdPrint,epiIdPrint);
											$(this).dialog("close");
										}
									},
									close: function (event, ui) {
										$(this).remove();
									}
								});
							}else if(prId=='PROC000003'){
								console.log("PRID2--"+prId);
								$('<div></div>').appendTo('body')
								.html('<div><h5><%=status%> <br> Do you want to print details?</h5><h6><td>Bronchoscopy General Form</td><td><input type="checkbox" id="bronchoscopyGenFormId" name="bronchoscopyGenFormId"/></td><br><td>Bronchoscopy consent Form</td><td><input type="checkbox" id="bronchoscopyConsentId" name="bronchoscopyConsentId" value="BronchoscopyConsent"/></td><br><td>Bronchoscopy Procedures Form</td><td><input type="checkbox" id="bronchoscopyProcedureId" name="bronchoscopyProcedureId" value="BronchoscopyProcedure" /></td></h6></div>')
								.dialog({
									modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
									width: 'auto', resizable: false,
									buttons: {
										Close: function () {
											$(this).dialog("close");
										},Print: function () {
											var bronGenForm = document.getElementById('bronchoscopyGenFormId').checked;
											var bronConForm = document.getElementById('bronchoscopyConsentId').checked;
											var bronProForm = document.getElementById('bronchoscopyProcedureId').checked;
											var patIdPrint	=	document.getElementById('payDivPatientId').value;
											var epiIdPrint	=	document.getElementById('payDivEpisodeId').value;
											printForBronscopyProc(bronGenForm,bronConForm,bronProForm,patIdPrint,epiIdPrint);
											$(this).dialog("close");
										}
									},
									close: function (event, ui) {
										$(this).remove();
									}
								});
							}else if(prId=='PROC000004'){
								console.log("PRID3--"+prId);
								$('<div></div>').appendTo('body')
								.html('<div><h5><%=status%> <br> Do you want to print details?</h5><h6><td>Dialysis Consent Form</td><td><input type="checkbox" id="dialysisConFormId" name="dialysisConFormId"/></td></h6></div>')
								.dialog({
									modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
									width: 'auto', resizable: false,
									buttons: {
										Close: function () {
											$(this).dialog("close");
										},Print: function () {
											var dialConFormId = document.getElementById('dialysisConFormId').checked;
											var patIdPrint	=	document.getElementById('payDivPatientId').value;
											var epiIdPrint	=	document.getElementById('payDivEpisodeId').value;
											printForDialysisProc(dialConFormId,patIdPrint,epiIdPrint);
											$(this).dialog("close");
										}
									},
									close: function (event, ui) {
										$(this).remove();
									}
								});
							}else{
								$('<div></div>').appendTo('body')
								.html('<div><h5><center><%=status%></center></h5></div>')
								.dialog({
									modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
									width: 'auto', resizable: false,
									buttons: {
										Close: function () {
											$(this).dialog("close");
										}
									},
									close: function (event, ui) {
										$(this).remove();
									}
								});
							}
							
						} else{
							//printFile(idType);
							if(document.getElementById("requestFrom").value=='update'){
								$('<div></div>').appendTo('body')
								.html('<div><h5><center><%=status%></center></h5></div>')
								.dialog({
									modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
									width: 'auto', resizable: false,
									buttons: {
										Close: function () {
											$(this).dialog("close");
										}
									},
									close: function (event, ui) {
										$(this).remove();
									}
								});
							}else{
								if('<%=patientFullname%>'!=null){
									printFile1('<%=patientFullname%>');
								}
								alert('<%=status%>');
							
								if('<%=receiptId%>'!=null){
									printFile('<%=receiptId%>');
								}
							
								/*$('<div></div>').appendTo('body')
								.html('<div><h5><center><%=status%></center></h5></div>')
								 .dialog({
									modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
									width: 'auto', resizable: false,
									buttons: {
										Close: function () {
											$(this).dialog("close");
										},
										Discount: function () {
											document.saveForm.dispatch.value	=	'discountRedirect';
											$("#saveForm")[0].submit();
											$(this).dialog("close");
										},
										Payment: function () {
											document.saveForm.dispatch.value	=	'paymentRedirect';
											$("#saveForm")[0].submit();
											$(this).dialog("close");
										}
									},
									close: function (event, ui) {
										$(this).remove();
									}
								}); */
							}
						}
					<%}else if(request.getAttribute("epEpisode")!=null){%>
						$('<div></div>').appendTo('body')
								.html('<div><h5><center><%=status%></center></h5></div>')
								.dialog({
									modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
									width: 'auto', resizable: false,
									buttons: {
										Close: function () {
											$(this).dialog("close");
										}
									},
									close: function (event, ui) {
										$(this).remove();
									}
								});
			 <% 	}else{%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Episode', 
							message:  '<%=status%>', 
							timeout:   3000 
						});
			 <% 	}
				} 	%>
				loadValues();
			});
			
			//function printSample(ipLabel,generalForm,consentForm,roomnonAvail,bandIdPrint,patId,epiId){
			function printSample(ipLabel,generalForm,consentForm,roomnonAvail,patId,epiId){
				if(generalForm){
					var wind1=""; 
					wind1 = window.open("generalForm.jsp?patientFullname="+"<%=patientFullname%>","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind1.window.focus();
				}if(consentForm){
					var wind11=""; 
					wind11 = window.open("patientConsentFormPrint.jsp?patientFullname="+"<%=patientFullname%>","Report2","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind11.window.focus();
				}if(roomnonAvail){
					var wind111=""; 
					wind111 = window.open("roomnonAvail.jsp?patientId="+patId+"&episodeId="+epiId,"Report3","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind111.window.focus();
				}if(ipLabel){
					var wind1111=""; 
					wind1111 = window.open("ipLablesPrint.jsp?patientId="+patId+"&patientFullname="+"<%=patientFullname%>"+"&patAge="+"<%=patientAge%>"+"&patGender="+"<%=patientGender%>"+"&episodeId="+"<%=episodeId%>","Report4","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind1111.window.focus();
				}/*if(bandIdPrint){
					var wind11111=""; 
					wind11111 = window.open("wristBand.jsp?patientId="+patId+"&episodeId="+epiId,"Report5","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind11111.window.focus();
				}*/
				
			}
			function printEndoscopyForProc(generalForm,consentForm,disClosureForm,patId,epiId){
				if(generalForm){
					var wind1=""; 
					wind1 = window.open("endoscopyDisclosureForm.jsp?patientFullname="+"<%=patientFullname%>&doctorId="+"<%=procDoctorId%>","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind1.window.focus();
				}
				if(consentForm){
					var wind2=""; 
					wind2 = window.open("endoscopyConsentForm.jsp?patientFullname="+"<%=patientFullname%>","Report2","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind2.window.focus();
				}
				if(disClosureForm){
					var wind3=""; 
					wind3 = window.open("endoscopyProcedureForm.jsp?patientFullname="+"<%=patientFullname%>","Report3","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind3.window.focus();
				}
			}
			function printForBronscopyProc(generalForm,consentForm,disClosureForm,patId,epiId){
				if(generalForm){
					var wind1=""; 
					wind1 = window.open("bronchoscopyDisclosureFrm.jsp?patientFullname="+"'<%=patientFullname%>'","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind1.window.focus();
				}
				if(consentForm){
					var wind2=""; 
					wind2 = window.open("bronchoscopyConsentForm.jsp?patientFullname="+"'<%=patientFullname%>'","Report2","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind2.window.focus();
				}
				if(disClosureForm){
					var wind3=""; 
					wind3 = window.open("bronchoscopyProcedureForm.jsp?patientFullname="+"'<%=patientFullname%>'","Report3","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind3.window.focus();
				}
				
			}
			function printForDialysisProc(generalForm,patId,epiId){
				if(generalForm){
					var wind1=""; 
					wind1 = window.open("dialysisConsentForm.jsp?patientFullname="+"'<%=patientFullname%>'","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind1.window.focus();
				}
			}
			
			 function openRedirect(){//alert("========1========");
				$('<div></div>').appendTo('body')
						.html('<div><h5><center>Episode</center></h5></div>')
						.dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: 'auto', resizable: false,
							buttons: {
								Close: function () {
									$(this).dialog("close");
								},
								Discount: function () {
									document.saveForm.dispatch.value	=	'discountRedirect';
									$("#saveForm")[0].submit();
									$(this).dialog("close");
								},
								Payment: function () {
									document.saveForm.dispatch.value	=	'paymentRedirect';
									$("#saveForm")[0].submit();
									$(this).dialog("close");
								}
							},
							close: function (event, ui) {
								$(this).remove();
							}
					    });
			}  
			function printFile1(episodeId){
				wind2 = window.open("Prints/Payment"+episodeId.trim()+".pdf","Report2","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind2.window.focus();
			} 
			function printFile(receiptId,episodeId){
			//	alert("========receiptId====="+receiptId);
				if(receiptId!=null && receiptId!=""){
					wind1 = window.open("Prints/Payment"+receiptId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind1.window.focus();
				}
			}
			
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForEncounter",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						if(ui.item.openIpEpisode=='1'){
							alert("Patient is Already in Admission");
						}else{
						$(" #patientId ").val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
						$(" #patientName ").val( ui.item.name );
						document.getElementById("patientName").readOnly=true;
						$(" #opPatAge ").val( ui.item.age );
						$(" #opPatGender ").val( ui.item.gender );
						$(" #opPatAddress ").val( ui.item.address );
						$(" #fatherName ").val( ui.item.fatherName );
						$(" #motherName ").val( ui.item.motherName );
						$(" #spouseName ").val( ui.item.spouseName );
						$(" #visitId ").val( ui.item.visitType );
						$(" #opPatdob ").val( ui.item.dob );
						//alert("====="+ui.item.dob);
						$(" #genderId ").val( ui.item.genderId );
						document.getElementById("opPatAge").readOnly=true;
						document.getElementById("opPatGender").readOnly=true;
						document.getElementById("opPatAddress").readOnly=true;
						document.getElementById("fatherName").readOnly=true;
						document.getElementById("motherName").readOnly=true;
						document.getElementById("spouseName").readOnly=true;
						getRateTypeForEpisodeType('rateTypeIdEpisode','opd');
					//	$(" #patientSourceName ").val( ui.item.patientSourceDesc );
					//	document.getElementById("patientSourceName").readOnly=true;
						$(" #interPatientCategory " ).val( ui.item.interPatientCategory);
						$(" #patCatogory ").val(ui.item.category);
					//	$(" #patDetails " ).val( ui.item.details);
						$(" #patientStatus ").val(ui.item.patientStatus);
                        $(" #isMigreated ").val(ui.item.isMigreated);
                        document.getElementById("isMigreated").readOnly=true;						
						if(ui.item.category=='Temporary / External'){							
							var op = document.getElementById("episodeType").getElementsByTagName("option");
							for (var i = 0; i < op.length; i++) {
							  // lowercase comparison for case-insensitivity
							  ((op[i].value == "diag") || (op[i].value == "hlck") )
								? op[i].disabled = false 
								: op[i].disabled = true ;
							}				
							document.getElementById("changeType").disabled = true;
							$("#episodeType option[value='diag']").attr("selected","selected");
							episodeFields("diag",'');
						}else{
							document.getElementById("changeType").disabled = false;
						}
						if(ui.item.patientStatus=='Inactive'){
							$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
								document.getElementById("marque").textContent = "This Patient is Inactive... Remarks:"+ui.item.remarks;
						}
						document.getElementById("patientIDappendForm").style.display			=	"block";
						document.getElementById("patientIDappend").innerHTML = document.getElementById("patientId").value;
						
						return false;
						}
					},
					
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("patientName").value='';
						//	document.getElementById("patientSourceName").value='';
							document.getElementById("interPatientCategory").value='';
							document.getElementById("opPatGender").value='';
							document.getElementById("opPatAge").value='';
							document.getElementById("opPatAddress").value='';
							document.getElementById("fatherName").value='';
							document.getElementById("motherName").value='';
							document.getElementById("spouseName").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.mobile+"-"+item.isMigreated+"</a>" )
					.appendTo( ul );
				};	
			});
			
			
			
			
			
			function resetServiceValues(){
				$('#blockedId').html(" ");
				$('#remarks').html(" ");
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("patientName").value='';
			//	document.getElementById("patientSourceName").value='';
				document.getElementById("interPatientCategory").value='';
				document.getElementById("patCatogory").value='';
			//	document.getElementById("patDetails").value='';
				//this is for clearing scheduling
				document.getElementById('schedulingId').value = "";
				document.getElementById('schedulFrom').value = "";
				document.getElementById('schedulTo').value = "";
				document.getElementById('schedulingSplty').value = "";
				document.getElementById('schedulingDoctor').value = "";
				document.getElementById("changeType").disabled = false;
				$("#episodeType option[value='']").attr("selected",true);
				$("#episodeType option[value!='']").attr("disabled",false);
				
			}
			function fetchBedPriceDetails(){
				
				if(document.getElementById("patientId").value!=""){
				var interPatCat	=	document.getElementById('interPatientCategory').value;
				var payerLen = document.getElementById('payerTblLength').value;
				var patId = document.getElementById('patientId').value;
				var bedId=document.getElementById('ipBedId').value;
				for(var i=1;i<=payerLen;i++){
					if(document.getElementById('payerCheck'+i).checked){
						document.getElementById("bedPayer").value	= document.getElementById('payerPlan'+i).value;
						document.getElementById("bedPayerTarrif").value	= document.getElementById('payerTarrif'+i).value;
						document.getElementById("bedCustomerGrp").value = document.getElementById('customerGroup'+i).value;
					}
				}
				getIPBedDetails(document.getElementById("bedCustomerGrp").value,document.getElementById("bedPayer").value,document.getElementById("bedPayerTarrif").value,bedId,interPatCat);			
			}else{
				alert("Please Select Patient");
			}
		}
			function addFileRows() {
				var mlastRow	=	document.getElementById('fileTable').rows.length;
				//console.log("mlastRow-----"+mlastRow);
				var tbl 		= 	document.getElementById('fileTable');
				var lastRow 	= 	tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration 	= 	lastRow-1;
				//console.log("iteration-----"+iteration);
				var row 		= 	tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder');
				if(mlastRow==0) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No.');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Document Name');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Upload Files');
					cell3.appendChild(textNode);
					var iteration = 0;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('fileTableLength').value=iteration+1;
				if(mlastRow>=0) {
					var cell0 = row.insertCell(0);
					var el0=document.createElement("div");
					el0.id="sno"+iteration;
					el0.name="sno"+iteration;
					var textNode = document.createTextNode(iteration+1);
					el0.appendChild(textNode);
					cell0.appendChild(el0);
					
					var cell1 = row.insertCell(1);
					var el1 = document.createElement('input');
					el1.type = 'text';
					el1.name = 'documentName' + iteration;
					el1.id = 'documentName' + iteration;
					el1.setAttribute('class','input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]');
					cell1.appendChild(el1);
					
					var cell2 		= 	row.insertCell(2);
					var el2 		= 	document.createElement('input');
					el2.type 		= 	'file';
					el2.name 		= 	'uploads['+iteration+']';
					el2.id 			= 	'file' + iteration;
					el2.setAttribute('class','validate[required]');
					el2.onchange=function(){validateSize(this,iteration)};
					cell2.appendChild(el2);
					document.getElementById("fileTableLength").value=lastRow;
					
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('img');
					el3.name = 'del' + iteration;
					el3.id = 'del' + iteration;
					el3.src="images/delete.png";
					el3.onclick = function(){deleteRecordFromTable(iteration+1)};
					cell3.appendChild(el3);
				}	
				//dynCalendar(iteration);
				$("#saveForm").validationEngine();	
			}
			
			function deleteRecordFromTable(event) {
				 var index= event;
				console.log("index---"+index);
				var ind=parseInt(index)-1;
				console.log("ind---"+ind);
				//document.getElementById('del' + index).onclick			=	"";
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
								document.getElementById('del' + index).onclick			=	function(){deleteRecordFromTable(index)};
							},
							Yes: function () {
								var length  	= 	document.getElementById('fileTableLength').value;
								document.getElementById("fileTable").deleteRow(index);
								for(var i=index;i<length;i++) {
								//	(function(i) {
										var j	=	i-1;
										document.getElementById('documentName'+i).id			=	'documentName' + j;
										document.getElementById('documentName'+j).name		=	'documentName' + j;
										document.getElementById('file'+i).id				=	'file' + j;
										console.log('uploads['+j+']');
										document.getElementById('file'+j).name				=	'uploads['+j+']';
										document.getElementById('del' + i).id				=	'del' + j;
										document.getElementById('del' + j).name				=	'del' + j;
										document.getElementById('sno' + i).id				=	'sno' + j;
										document.getElementById('sno' + j).name				=	'sno' + j;
										document.getElementById('sno' + j).innerHTML 		=	j+1;
										document.getElementById('del' + j).onclick			=	function(event){deleteRecordFromTable(index)};
									//	reArangeId(j+1);
								//	}(i));
										
								}
								document.getElementById('fileTableLength').value				=	length-1;
								if(document.getElementById('fileTableLength').value == 0) {
									document.getElementById("fileTable").deleteRow(0);
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('fileTableLength').value != 0){
								document.getElementById('del' + index).onclick			=	function(event){deleteRecordFromTable(index)};
							}
						}
					});
			}function showBlogImage(image, title, type) {
			    $('#blog-image-modal').empty();
			    image = 'data:image/jpg;base64,' + image;
			    var $wrapper = $('<div />').css({
			        'max-width': '100%', 
			        'max-height': '100%', 
			        'overflow': 'auto',   
			        'text-align': 'center',
			        'display': 'block' 
			    });
			    var $img = $("<img />").attr("src", image).attr("alt", title).css({
			        'width': '100%',  
			        'height': '100%',   
			        'object-fit': 'contain', 
			        'display': 'block',
			        'margin': 'auto',
			    });
			    $wrapper.append($img);
			    $('#blog-image-modal').append($wrapper);
			    $('#blog-image-modal').dialog({
			        modal: true,
			        title: title,
			        zIndex: 10000,
			        autoOpen: true,
			        width: 600,
			        height: 400,
			        resizable: false,
			        draggable: false,
			        closeOnEscape: true,
			        position: ['center', 50],
			        open: function () {
			            $(this).dialog("option", "position", ['center', 50]);
			            var imgElement = $img[0];
			            var imgWidth = imgElement.width;
			            var imgHeight = imgElement.height;
			            if (imgWidth > 600) {
			                $img.css('width', '100%');
			            }
			            if (imgHeight > 400) {
			                $img.css('height', '100%');
			            }
			        },
			        beforeClose: function () {
			            $('#blog-image-modal').dialog("option", "position", ['center', 50]);
			        }
			    });
			}
		function checkCharacter(iteration){
			var myString = document.getElementById('reasonForCancelSer'+iteration).value;
			if (myString.indexOf("\"") != -1 || myString.indexOf("'") != -1){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Encounter', 
					message:  'Invalid Quotes', 
					timeout:   2000 
				});
			}
		}
		function checkCharacterForField(){
			var myString = document.getElementById('refHospital').value;
			if (myString.indexOf("\"") != -1 || myString.indexOf("'") != -1){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Encounter', 
					message:  'Invalid Quotes', 
					timeout:   2000 
				});
				
			}
		}
		//added by varshini
		function removeMandatory(val){
			if(val==1005){
				$('.amd span').remove();
				$('.mmd span').remove();
				$('#refDoctor').removeClass("validate[optional]");
			}else{
				$('.amd span').remove();
				$('.mmd span').remove();
				$('.amd').append("<span class='mandatory'>*</span>");
				$('.mmd').append("<span class='mandatory'>*</span>");
				$('#refDoctor').addClass("validate[required]");
			}
		}
		
		function GetOfferAmount1(){	
			<%	double discount1=0.0;
					HttpSession session4				=	request.getSession(false);
					Integer roleId2=0;
					UserProfilesTbl user2			=	(UserProfilesTbl)session4.getAttribute("LoginDetails");
					if(user2!=null){
						roleId2=user2.getEmpDetailsTbl().getMasterRoleTbl().getRoleId();
					}
					RoleBasedDiscountTbl rbd3=(RoleBasedDiscountTbl)util.getObject("RoleBasedDiscountTbl", "masterRoleTbl.roleId", roleId2.toString(), 0, 0l);
					if(rbd3!=null){
						if(rbd3.getDiscount()!=null){
						discount1 =rbd3.getDiscount();}%>
					var Result1=<%=discount1%>
						//alert(Result1);
						if(document.getElementById('opDiscountPer').value <= Result1){
							  var aRow1 = document.getElementById('amount').value;
		  var aRow2 = document.getElementById('opDiscountPer').value;
		  var aRow3 = document.getElementById('opDiscountAmt').value;  
			 if(aRow1 !="" && aRow2!="") {
				  //calculating the percentageinrupees value
				  var percentageinrupees=(aRow1)*(aRow2 /100);
				  //calculating the finalamt value
				  var finalAmt=aRow1-percentageinrupees;
				  //assigning the percentageinrupees and final amount to textboxs in the table..
				  document.getElementById('opDiscountAmt').value=percentageinrupees.toFixed(2);  
                  document.getElementById('lessDiscount').value=percentageinrupees.toFixed(2); 
				    var aRow4=percentageinrupees.toFixed(2); 
                    document.getElementById('payingAmount').value=Math.round(aRow1-aRow4);       				  
                    document.getElementById('amt2').value=Math.round(aRow1-aRow4);       				  
				      
			}
						}else{
							alert("Entered More Than Given Percetage %");
									document.getElementById('opDiscountPer').value='';
									document.getElementById('opDiscountAmt').value ='';
						}
					<%}else{%>
			var aRow1 = document.getElementById('amount').value;
		  var aRow2 = document.getElementById('opDiscountPer').value;
		  var aRow3 = document.getElementById('opDiscountAmt').value;  
			 if(aRow1 !="" && aRow2!="") {
				  //calculating the percentageinrupees value
				  var percentageinrupees=(aRow1)*(aRow2 /100);
				  //calculating the finalamt value
				  var finalAmt=aRow1-percentageinrupees;
				  //assigning the percentageinrupees and final amount to textboxs in the table..
				  document.getElementById('opDiscountAmt').value=percentageinrupees.toFixed(2);  
                  document.getElementById('lessDiscount').value=percentageinrupees.toFixed(2); 
				    var aRow4=percentageinrupees.toFixed(2); 
                    document.getElementById('payingAmount').value=Math.round(aRow1-aRow4);       				  
                    document.getElementById('amt2').value=Math.round(aRow1-aRow4);      
			}	
					<%}%>	
		}
		function GetPercentage1(){ //alert("=====1===");
			<%	double discount2=0.0;
					HttpSession session3				=	request.getSession(false);
					Integer roleId3=0;
					UserProfilesTbl user3			=	(UserProfilesTbl)session3.getAttribute("LoginDetails");
					if(user3!=null){
						roleId3=user3.getEmpDetailsTbl().getMasterRoleTbl().getRoleId();
					}
					RoleBasedDiscountTbl rbd2=(RoleBasedDiscountTbl)util.getObject("RoleBasedDiscountTbl", "masterRoleTbl.roleId", roleId3.toString(), 0, 0l);
					if(rbd2!=null){
						if(rbd2.getDiscount()!=null){
						discount2 =rbd2.getDiscount();}%>
					var Result2=<%=discount2%>
					if(document.getElementById('opDiscountAmt').value <= Result2){
						var aRow1 = document.getElementById('amount').value;
			var aRow2 = document.getElementById('opDiscountPer').value;
			var aRow3 = document.getElementById('opDiscountAmt').value;  
           if(parseFloat(aRow3)>parseFloat(aRow1)){
			   alert("Discount Amount Should not be morethan Bill Amount");
		   }			   
				if(aRow1 !="" && aRow3!="")	{        
				  var percetage=((100)*(parseFloat(aRow3)/parseFloat(aRow1)));        
				  document.getElementById('opDiscountPer').value=percetage.toFixed(2);         
				  document.getElementById('lessDiscount').value=aRow3;      
				  document.getElementById('payingAmount').value=aRow1-aRow3;      
				  document.getElementById('amt2').value=aRow1-aRow3;      
				}
					}else{
						alert("Entered More Than Given Percetage % Amount");
									document.getElementById('opDiscountPer').value='';
									document.getElementById('opDiscountAmt').value ='';
					}
					<%}else{%>
			var aRow1 = document.getElementById('amount').value;
			var aRow2 = document.getElementById('opDiscountPer').value;
			var aRow3 = document.getElementById('opDiscountAmt').value;  
           if(parseFloat(aRow3)>parseFloat(aRow1)){
			   alert("Discount Amount Should not be morethan Bill Amount");
		   }			   
				if(aRow1 !="" && aRow3!="")	{        
				  var percetage=((100)*(parseFloat(aRow3)/parseFloat(aRow1)));        
				  document.getElementById('opDiscountPer').value=percetage.toFixed(2);         
				  document.getElementById('lessDiscount').value=aRow3;      
				  document.getElementById('payingAmount').value=aRow1-aRow3;      
				  document.getElementById('amt2').value=aRow1-aRow3;      
				}
					<%}%>
		}
			//added by varshini
			/*function addOnlineRegRows(result) {
				var items		=	result.split("#");
				var serTab			=	document.getElementById('onlineTblLength').value;
				var flag=true;
				if(flag){
					var mlastRow	=	document.getElementById('onlineTbl').rows.length-1;
					var tbl 		= 	document.getElementById('onlineTbl');
					var lastRow 	= 	tbl.rows.length;
					// if there's no header row in the table, then iteration = lastRow + 1
					var iteration 	= 	lastRow;
					var row 		= 	tbl.insertRow(lastRow);		
					
					var cell0 		= 	row.insertCell(0);
					var textNode 	= 	document.createTextNode(iteration);
					cell0.appendChild(textNode); 
					if(result !="" && items[4]=="DROP000021"){
						var el0h 		= 	document.createElement('input') ;
						el0h.type		=	'hidden';
						el0h.name		=	'RfullDoctorFee'+iteration;
						el0h.id			=	'RfullDoctorFee'+iteration;
						el0h.value		=	items[18];
						cell0.appendChild(el0h);
					}
					var cell1 		= 	row.insertCell(1);
					var el1 		= 	document.createElement('input');
					el1.type 		= 	'Checkbox';
					el1.name 		= 	'RtxtRow1' + iteration;
					el1.id 			= 	'RtxtRow1' + iteration;
					cell1.appendChild(el1);
					el1.checked		=	true;
					el1.onchange	=	function(){checkServiceGroup(iteration)}
					var cell2 		= 	row.insertCell(2);
				
					var el2=document.createElement("div");
					el2.id="RgrpDesc"+iteration;
					el2.name="RgrpDesc"+iteration;
					var textNode = document.createTextNode(items[1]);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					var el21 		= 	document.createElement('input') ;
					el21.type		=	'hidden';
					el21.name		=	'RserviceGroupID'+iteration;
					el21.id			=	'RserviceGroupID'+iteration;
					el21.value		=	items[0];
					cell2.appendChild(el21);				
					
					var cell3 		=	row.insertCell(3);
					var el3=document.createElement("div");
					el3.id="RdeptDesc"+iteration;
					el3.name="RdeptDesc"+iteration;
					var deptDesc	=	items[3];
					if(items[4] == 'DROP000021'){
						if(deptDesc==""){
							deptDesc=$("#deptIdAttending option:selected").text();
						}
					}		
					var textNode = document.createTextNode(deptDesc);
					el3.appendChild(textNode);
					cell3.appendChild(el3);
					
					var el31 		= 	document.createElement('input') ;
					el31.type		=	'hidden';
					el31.name		=	'RserviceDepartmentID'+iteration;
					el31.id			=	'RserviceDepartmentID'+iteration;
					var depId="";
					if(items[2] != ''){
						depId=items[2];
					}else{
						depId=document.getElementById('deptIdAttending').value;
					}
					el31.value		=	depId;
					cell3.appendChild(el31);
				
					var cell4 		= 	row.insertCell(4);
					var el4=document.createElement("div");
					el4.id="RmatSerDesc"+iteration;
					el4.name="RmatSerDesc"+iteration;
					var textNode = document.createTextNode(items[5]);
					el4.appendChild(textNode);
					cell4.appendChild(el4);
					var el41 		= 	document.createElement('input') ;
					el41.type		=	'hidden';
					el41.name		=	'RserviceItemID'+iteration;
					el41.id			=	'RserviceItemID'+iteration;
					el41.value		=	items[4];
					cell4.appendChild(el41);
						
					var cell5 		= 	row.insertCell(5);
					var el5=document.createElement("div");
					el5.id="RservicePriceVal"+iteration;
					el5.name="RservicePriceVal"+iteration;
					var textNode = document.createTextNode(items[7]);
					el5.appendChild(textNode);
					cell5.appendChild(el5);
					
					var el51 		= 	document.createElement('input');
					el51.type 		= 	'hidden';
					el51.name 		= 	'RservicePrice' + iteration;
					el51.id 		= 	'RservicePrice' + iteration;
					el51.value		=	items[7];
					cell5.appendChild(el51);
					var cell6 		= 	row.insertCell(6);
					var el6		 	= 	document.createElement('input');
					el6.className	=	'input_field_text';
					el6.type		=	'text';
					el6.name 		= 	'RserviceQuantity' + iteration;
					el6.id 			= 	'RserviceQuantity' + iteration;
					el6.onblur	=	function(){getNetPrice(document.saveForm.onlineTblLength.value)}
					if(result !="" && items[4]=="DROP000021"){
						el6.readOnly=true;
					}else if(result !="" && items[4]=="BEDC000001"){
						el6.readOnly=true;
					}else{
						el6.readOnly=false;
					}
					el6.size		=	'2';
					el6.value		=	'1';
					cell6.appendChild(el6); 
					var cell7 		= 	row.insertCell(7);
			
					var el7=document.createElement("div");
					el7.id="RuomSer"+iteration;
					el7.name="RuomSer"+iteration;
					var textNode = document.createTextNode(items[6]);
					el7.appendChild(textNode);
					cell7.appendChild(el7);
					
					var netPrice	=	parseInt(items[7])*parseInt($('#RserviceQuantity'+iteration).val());
					var cell8 		= 	row.insertCell(8);
					var el8=document.createElement("div");
					el8.id="RnetPrice"+iteration;
					el8.name="RnetPrice"+iteration;
					var textNode = document.createTextNode(netPrice);
					el8.appendChild(textNode);
					cell8.appendChild(el8);
					
					
					var cell10 		= 	row.insertCell(9);
					var el10 		= 	document.createElement('input');
					el10.type 		= 	'checkbox';
					el10.name 		= 	'RservicePriority' + iteration;
					el10.id 		= 	'RservicePriority' + iteration;
					cell10.appendChild(el10);
				
					var el11 		= 	document.createElement('input');
					el11.type 		= 	'hidden';
					el11.name 		= 	'RdoctorIdForSer' + iteration;
					el11.id 		= 	'RdoctorIdForSer' + iteration;
					el11.value 		= 	items[8];
					cell10.appendChild(el11);
					var cell12 		= 	row.insertCell(10);
					if(result==""){
						var el12 		= 	document.createElement('input');
						el12.type 		= 	'text';
						el12.name 		= 	'RreasonForCancelSer' + iteration;
						el12.id 		= 	'RreasonForCancelSer' + iteration;
						el12.size		=	40;
					}else{
						var el12 		= 	document.createElement('input');
						el12.type 		= 	'hidden';
						el12.name 		= 	'RreasonForCancelSer' + iteration;
						el12.id 		= 	'RreasonForCancelSer' + iteration;
					}
					cell12.appendChild(el12);
					
					//Order Id
					var cell17 		= 	row.insertCell(11);
					var el17=document.createElement("div");
					el17.id="RorderId"+iteration;
					el17.name="RorderId"+iteration;
					cell17.appendChild(el17);
					//Capture From
					var cell18 		= 	row.insertCell(12);
					var el18=document.createElement("div");
					el18.id="RcaptureFrom"+iteration;
					el18.name="RcaptureFrom"+iteration;
					cell18.appendChild(el18);
					//Generated Time
					var cell19 		= 	row.insertCell(13);
					var el19=document.createElement("div");
					el19.id="RgeneratedTime"+iteration;
					el19.name="RgeneratedTime"+iteration;
					cell19.appendChild(el19);
					
					var cell12g 	= 	row.insertCell(14);
					var el121g 		= 	document.createElement('input');
					el121g.type 	= 	'hidden';
					el121g.name 	= 	'RpayerLineID' + iteration;
					el121g.id 		= 	'RpayerLineID' + iteration;
					el121g.value 	= 	items[9];
					cell12g.appendChild(el121g);
					
					var el13 		= 	document.createElement('input');
					el13.type 		= 	'hidden';
					el13.name 		= 	'RserviceRenderedIdOpd' + iteration;
					el13.id 		= 	'RserviceRenderedIdOpd' + iteration;
					
					cell12g.appendChild(el13);
					var cell14 		= 	row.insertCell(15);
					var el14 		= 	document.createElement('input');
					el14.type 		= 	'hidden';
					el14.name 		= 	'RserviceAvailed' + iteration;
					el14.id 		= 	'RserviceAvailed' + iteration;
					//el13.value 		= 	items[9];
					cell14.appendChild(el14);
					
					var cell15 		= 	row.insertCell(16);
					var el45 		= 	document.createElement('input') ;
					el45.type		=	'hidden';
					el45.name		=	'RserviceAlias'+iteration;
					el45.id			=	'RserviceAlias'+iteration;
					el45.value		=	items[5];
					cell15.appendChild(el45);
					
					var cell16 		= 	row.insertCell(17);
					var el46 		= 	document.createElement('input') ;
					el46.type		=	'hidden';
					el46.name		=	'RserviceCode'+iteration;
					el46.id			=	'RserviceCode'+iteration;
					el46.value		=	items[10];
					cell16.appendChild(el46);
					var el466 		= 	document.createElement('input') ;
					el466.type		=	'hidden';
					el466.name		=	'RserPackId'+iteration;
					el466.id		=	'RserPackId'+iteration;
					el466.value		=	items[11];
					cell16.appendChild(el466);
					
					var el467 		= 	document.createElement('input') ;
					el467.type		=	'hidden';
					el467.name		=	'RroomCharge'+iteration;
					el467.id		=	'RroomCharge'+iteration;
					el467.value		=	items[12];
					cell16.appendChild(el467);
					var el468 		= 	document.createElement('input') ;
					el468.type		=	'hidden';
					el468.name		=	'RnursingCare'+iteration;
					el468.id		=	'RnursingCare'+iteration;
					el468.value		=	items[13];
					cell16.appendChild(el468);
					var el469 		= 	document.createElement('input') ;
					el469.type		=	'hidden';
					el469.name		=	'RmedicalSupportFacility'+iteration;
					el469.id		=	'RmedicalSupportFacility'+iteration;
					el469.value		=	items[14];
					cell16.appendChild(el469);
					var el470 		= 	document.createElement('input') ;
					el470.type		=	'hidden';
					el470.name		=	'RaddnlNursingCare'+iteration;
					el470.id		=	'RaddnlNursingCare'+iteration;
					el470.value		=	items[15];
					cell16.appendChild(el470);
					var el471 		= 	document.createElement('input') ;
					el471.type		=	'hidden';
					el471.name		=	'RaddnlMedicalSupportFacility'+iteration;
					el471.id		=	'RaddnlMedicalSupportFacility'+iteration;
					el471.value		=	items[16];
					cell16.appendChild(el471);
					var el472 		= 	document.createElement('input') ;
					el472.type		=	'hidden';
					el472.name		=	'RluxuryTaxAmt'+iteration;
					el472.id		=	'RluxuryTaxAmt'+iteration;
					el472.value		=	items[17];
					cell16.appendChild(el472);
					document.saveForm.onlineTblLength.value	=	lastRow;
					resetServiceValue();
					
					$("#saveForm").validationEngine();
				}
			}
			function getOnlineServicePrice(val) {
				if(val=="online" || val=="InstAptCharge"){
					var str ="";
					if(val=="online"){
						str			=	"ONRF000001";
					}else{
						str			=	"INAC000001";
					}
					var payerLen	            =	document.getElementById('payerTblLength').value;
					var episodeRateType      	=	document.getElementById('rateTypeIdEpisode').value;
					var interPatientCategory	=	document.getElementById('interPatientCategory').value;
					var rateTypeForBookBeds1	=	document.getElementById('rateTypeForBookBeds').value;
					var episodeType1	        =	document.getElementById('episodeType').value 
					var payer		=	"";
					var payerGrp	=	"";
					var payerTarrif =	"";
					for(var i=1;i<=payerLen;i++){
						if(document.getElementById('payerCheck'+i).checked){
							payer		=	document.getElementById('payerPlan'+i).value;
							payerGrp	=	document.getElementById('customerGroup'+i).value;
							payerTarrif =	document.getElementById('payerTarrif'+i).value;
						}
					}
					if(episodeRateType == "" && (episodeType1=='emg' || episodeType1=='ipd' || episodeType1=='dac')) {
						if(rateTypeForBookBeds1==""){
							//console.log("----rateTypeForBookBeds1----33333-----"+rateTypeForBookBeds1);
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Episode', 
								message:  'Please Select Rate Type', 
								timeout:   2000 
							});
							document.getElementById("online2").checked=true;
							return false;
						}else{
							episodeRateType	=	rateTypeForBookBeds1;
						}
						
					}else if(episodeRateType == "" ) {
						 //console.log("----rateTypeForBookBeds1---444444------"+rateTypeForBookBeds1);
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'Please Select Rate Type', 
							timeout:   2000 
						});
						document.getElementById("online2").checked=true;
						return false;
					} 
					if(str == "") {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'Enter Service Id', 
							timeout:   2000 
						});
						document.getElementById("online2").checked=true;
						return false;
					} if(payer == "") {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'Select Payer Plan', 
							timeout:   2000 
						});
						document.getElementById("online2").checked=true;
						return false;
					}
					getOnlineReg(str,payer,payerTarrif,payerGrp,'','',episodeRateType,interPatientCategory);
				}else{
					//document.getElementById("onlineId1").style.display	=	"none";
					//document.getElementById("online2").checked=true;
					if(document.getElementById("onlineTblLength").value>0 || document.getElementById("onlineTblLength").value!=""){
						$("#onlineTbl tr:last").remove();
						document.getElementById("onlineTblLength").value=0;
					}
					document.getElementById("onlineId1").style.display	=	"none";
					document.getElementById('onlineTblLength').value	= "";
				}
			}*/ // end of varshini
			var buttonClicked = false;
			function handleButtonClick() {
			  if (!buttonClicked) {
				buttonClicked = true; // Set flag to indicate button click
				// Perform your function or action here
				console.log('Button clicked!');
				// Reset the buttonClicked flag after a certain time (ex: 4 seconds)
				setTimeout(function() {
				  buttonClicked = false; // Reset flag after 4 seconds
				}, 4000);
			  }
			}

 
            function checkBalance(){
			var payingAmt	=	parseFloat(document.getElementById("payingAmount").value);
			var tbl 		= 	document.getElementById('paymentTbl');
			var lastRow 	= 	tbl.rows.length;
			var totalAmt	=	0.0;
			for(var i=2;i<lastRow;i++){
				if(document.getElementById("amt"+i).value != ""){
					totalAmt	=	totalAmt+parseFloat(document.getElementById("amt"+i).value);
				}
			}
			//alert(totalAmt+""+payingAmt)
			if(payingAmt != totalAmt){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'PAYMENT', 
					message:  'Amount not match in payment mode', 
					timeout:   2000 
				});
				return false;
			}else{
				validations('createEpisode');
				handleButtonClick();
				
			}
            //Authenticate code
			var flag1	=	false;
			/*var length = document.getElementById("length").value;
			for(var j=1;j<=length;j++){
				if((document.getElementById("authorize"+j).checked)){
					flag1= true;
				}
			}*/
			if(document.getElementById("outamt").value>0){
				//alert("hie");
			flag1= true;
			//alert("hie"+flag1);
			}
		   if(flag1){
				//alert("hie1"+flag1);
				if(document.getElementById("authenticatedBy").value==""){
				//	alert("hie2"+flag1);
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Authenticate', 
						message:  'Please Enter Authenticate Credentials', 
						timeout:   2000 
					});
					return false;
				}
			}else{
				return true;
			}			
		}
			function discountHide(){
				if(document.getElementById('opDiscount').checked) {
					document.getElementById("discountRow").style.display='table-row';
					//$("#opAuthorizedBy option[value='nayanRaj']").attr("selected",true);
				}else{
					document.getElementById("discountRow").style.display='none';
					document.getElementById("opDiscountAmt").value="";
					document.getElementById("opDiscountPer").value="";
					document.getElementById("opAuthorizedBy").value="";
					document.getElementById("opDiscountRemarks").value="";
					document.getElementById("lessDiscount").value="0";
					document.getElementById("payingAmount").value=document.getElementById("amount").value;
					document.getElementById("amt2").value=document.getElementById("amount").value;
				}
			}
			
			function outs(){
			//alert(4408);
		    var pay 		= document.getElementById("payingAmount").value;
			var billamount	= document.getElementById("amount").value;
			//alert("=="+document.getElementById("amount").value);
			var discount		= document.getElementById("lessDiscount").value;
			//alert("=="+document.getElementById("lessDiscount").value);
			var outstanding = billamount - pay - discount;
			//alert("-----pay-----"+pay+"------authamount----"+authamount+"-----discount-----"+discount+"------outstanding-------"+outstanding.toFixed(2));
			if(discount>0){
				document.getElementById("outamt").value = outstanding.toFixed(2);
			}
			else{
				document.getElementById("outamt").value = outstanding.toFixed(2);
			}
			document.getElementById("amt2").value = pay;
			var flag1	= false;
			if(pay== 0.0 ){
				flag1= true;
			}
			if(flag1){
				document.getElementById("paymentTbl").style.display="none";
				document.getElementById("PaymentModeAddButtonId").style.display="none";
			//	document.getElementById("transType").style.display="none";
			}else{			
				document.getElementById("paymentTbl").style.display="table";
				document.getElementById("PaymentModeAddButtonId").style.display="table";
			//	document.getElementById("transType").style.display="table-row";
			}
		}
		function checkFields(){
			//alert(4466);
			if(document.getElementById("outamt").value>0){
				/* if(document.getElementById("remarks").value==""){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Authencate', 
							message:  'Please Enter Remarks', 
							timeout:   2000 
						});
				
					} */
					if(document.getElementById('authorizedby').selectedIndex == ''){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Authencate', 
							message:  'Please Select authorizeBy', 
							timeout:   2000 
						});
					}
			}
		}
    function getRoasterDocotrsListForOPD(ccName,deptId) {
        if(deptId==""){
           return false;
        }
		fieldName 			= 	ccName;
		var dept			=	deptId;
		//var episodeType		=	document.getElementById("episodeType").value;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			if(episodeType=="ipd" && dept!="" || episodeType=="emg" && dept!="")
			{
				var url        =   "ajaxAction.do?dispatch=getDoctorListForDeptIpd&id="+dept;
			}else{
				
				var url        	=   "ajaxAction.do?dispatch=getMultipleRoasterDocotrsList&id="+dept;//Ashok for getting dorpdown as same as encounter OPD
			}
			
			xmlHttp.onreadystatechange	=	stateChangedDoc;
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
	function validateSize(file,iteration) {
				var fileExtension = ['jpg','png'];
					if ($.inArray($(file).val().split('.').pop().toLowerCase(), fileExtension) == -1) { //Shouldn't allow other than .jpg files
	                        jQuery.blockUI({ 
						    theme:     true, 
						    title:    'Files', 
						    message:  'Only Image format is allowed.', 
						    timeout:   2000 		
						});
						   //alert("Only PDF & Image format is allowed.");
	                        document.getElementById("file"+iteration).value=""; 
							//document.getElementById("file1").value="";// Clean field
					}else{ 	
                       	var file = event.target.files[0];  //get the selected file
						var maxSizeInBytes = 10 * 1024 * 1024;   //10MB in bytes
						if (file && (file.size >= maxSizeInBytes)) {
								 jQuery.blockUI( { 
						              theme:     true, 
						              title:    'File', 
						              message:  'File size exceeds 10 MB. Please select a smaller file.', 
						              timeout:   2000 
					                });
								//document.getElementById("file1").value="";
								document.getElementById("file"+iteration).value="";	// Clean field  
								
							}
					}
			}
		</script>
	</head>
	<body>
	
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>OPD Registration</h3>    
				</div>
				<div id="blockedId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(255, 255, 255); font-weight: 700; font-size: small;"></div>
				<form id="saveForm" name="saveForm" action="saveOpdRegistrationAction.do" method="post" enctype="multipart/form-data">
					<table width="100%" border="0">
					<!-- design adjustment code start here -->
						<tr>
							<td colspan="6">
								<table width="100%" >
										<tr style="display:none">
					<td align="right">Encounter Type <span class="mandatory">*</span></td>
							<td>
								<select id="episodeType" name="episodeType" class="input_field_mdropdown validate[required]" onchange="episodeFields(this.value,'')">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		=  (Hashtable) application.getAttribute("episodeTypeList");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										String id			=	""; String epType="";
										String desc			=	"";
										if(form.getEpisodeType()!=null){
											epType	=	form.getEpisodeType().toString();
											
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(id.equals(epType)) {		%>
													<option value="<%=id%>" selected> <%=desc%></option>
											<%	}else{	%>
													<option value="<%=id%>"> <%=desc%></option>	
											<%	}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
								<a href="episode.do"><input type="submit" value="Click To Change Type" id="changeType" name="changeType" onclick="set('getLastEpisodeDetails');"></a>
							</td>
					</tr>
						<tr>
							<input type="hidden" id="payDivPatientId" name="payDivPatientId" class="input_field_medium validate[required]" readOnly />
							<input type="hidden" id="payDivEpisodeId" name="payDivEpisodeId" class="input_field_medium validate[required]" readOnly />
							<input type="hidden" id="payDivProcedureId" name="payDivProcedureId"  />
							<td align="right" width="100px;">Patient Id <span class="mandatory">*</span></td>
							<td  width="250px;">
							<%	if(request.getAttribute("buttonText") != null && request.getAttribute("buttonText").equals("update")) {	%>
									<input type="text" id="patientId" name="patientId" readOnly class="input_field_medium validate[required]" />
							<%	} else {	%>
									<input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" />
									<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
									<!--  <input type="checkbox" id="prevEntr" name="prevEntr" onclick="checkPreviousEncounter()" >Check Previous Encounter
									<input type="button" id="prevEntr" name="prevEntr" value="Previous Encounter Details" onclick="checkPreviousEncounter()"/>-->
							<%	}	%>
							</td>
							<td align="right" width="100px;">Patient Name </td>
						  	<td> <input  type="text" id="patientName" name="patientName" class="input_field_medium" readOnly /></td>
						    <td align="right" width="100px;">Age</td>
							<td><input type="text" id="opPatAge" name="opPatAge" readOnly />
							<input type="hidden" id="opPatdob" name="opPatdob" readOnly /></td>
						</tr>

						<tr>
							<td align="right">Patient Category</td>
							<td style="position: relative;">
							<input type="text" id="patCatogory" name="patCatogory" readOnly /></td>
							<td align="right">Gender</td>
							<td><input type="text" id="opPatGender" name="opPatGender" readOnly />
							<input type="hidden" id="genderId" name="genderId" readOnly /></td>
							<td align="right">Address</td>
							<td><textarea id="opPatAddress" name="opPatAddress" readOnly  ></textarea></td>
							<!--<td align="right" width="100px;">MLC_NUMBER </td>>
						  	<td> <input  type="text" id="mlcNUMBER" name="mlcNUMBER" class="input_field_medium validate[optional,custom[integer],minSize[4],maxSize[4]]"  /></td>-->
						    
							<td align="right">Visit Type<span class="mandatory">*</span></td>
							<td>
								<select id="visitId" name="visitId" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getVisitTypeList();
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
						</tr>
						<tr>
							<td align="right">Father Name</td>
							<td style="position: relative;">
							<input type="text" id="fatherName" name="fatherName" readOnly /></td>
							<td align="right">Mother Name</td>
							<td><input type="text" id="motherName" name="motherName" readOnly /></td>
							<td align="right">Spouse</td>
							<td><input type="text" id="spouseName" name="spouseName" readOnly /></td>
							
						</tr>
						<tr style="display:none">
							<!--<td align="right" class="amd">Referral source <span class="mandatory">*</span></td>-->
							<td align="right" class="amd">Referral source</td>
							<td>
								<!--<select id="referrelSourceId" name="referrelSourceId"  class="input_field_medium validate[optional]" onchange="refSource(this.value); removeMandatory(this.value);">-->
								    <select id="referrelSourceId" name="referrelSourceId"  class="input_field_medium validate[optional]" onchange="refSource(this.value);">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getReferralSourceList();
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
							<td align="right">Remarks</td>
							<td><textarea id="remarks" style="text-transform:capitalize;"   name="remarks" class="input_field_medium validate[optional,custom[onlyAddress],maxSize[4000]]"></textarea></td>		
					<td></td>
					<td></td>
							</tr>
						
						<tr id="referenceValues" style="display:none;width:100%;">
							<!--<td align="right" class="mmd" >Name<span class="mandatory">*</span></td> -->
							<td align="right" class="mmd" >Name</td>
							<td><input type="text" id="refDoctor" name="refDoctor" class="input_field_medium validate[custom[onlyLetterSp],maxSize[30]]"/></td>
							<td align="right">Details</td>
							<td> <input type="text" id="refHospital" name="refHospital" onBlur="checkCharacterForField()" class="input_field_medium validate[maxSize[45]]" maxlength="30" /></td>
						</tr>
						<tr id="dayCareValues" style="display:none;width:100%;">
										<td align="right"></td>
										<td> <select  id="dayCareHeading" name="dayCareHeading" class="input_field_mdropdown">            
												<option value="" >Select</option>
												<option value="chemotheraphy" selected="true">Chemotheraphy</option>
												<option value="supportivecare">Supportive Care</option>												
											</select>
										</td>
						</tr>				
								
						<tr id="visitTypes">
							
							<td align="right">Reason for Visit</td>
							<td>
								<select id="reasonForVisitId" name="reasonForVisitId" class="input_field_medium">
									<option value="">Select</option>
							<%		try {
										Hashtable ht		= 	util.getReasonForVisitList();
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
								<td  align="right">Rate Type <span class="mandatory">*</span></td>  
							<td>
								<select id="rateTypeIdEpisode" name="rateTypeIdEpisode" class="input_field_mdropdown validate[required] onChange="changeAttendingDR();" >
									<option value="">Select</option> 
							<%		try {
										Hashtable ht		= 	util.getRateTypeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
							<%				}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
						  	</td> 
							</tr>
						<tr id="otSchedule" >
							<td align="right">Walk-in</td><td><input type="radio" id="walkin1" name="walkin" checked="checked" value="Walkin" onclick="getSchedulingDetails(this.value);"/>Scheduled<input type="radio" id="walkin2" name="walkin" value="Scheduling" onclick="getSchedulingDetails(this.value);"/></td>
							<td  id="schFromTO2" style="display:none"><input  type="text" id="schedulingId" name="schedulingId" class="input_field_medium" readOnly /></td>
							<td id="schFromTO1" align="right" style="display:none">Time Slots</td>
							<td id="schFromTO" style="display:none"><input  type="text" id="schedulFrom" name="schedulFrom" class="input_field_medium" size="8" readOnly />
							<input  type="text" id="schedulTo" name="schedulTo" class="input_field_medium" size="8"  readOnly /></td>
							<td colspan="6" align="right">
								<input type="button" id="previouseConsultation" name="previouseConsultation" value="Previous Consultation" onClick="previouseConsultation1()"/>
							</td>
						<td></td>
						<td></td>
						</tr>
						<tr id="otScheduleDoctorRow" style="display:none">
							<td align="right">Speciality</td>
							<td><input type="text" id="schedulingSplty" name="schedulingSplty" readOnly /></td>
							<td align="right">Doctor</td>
							<td><input type="text" id="schedulingDoctor" name="schedulingDoctor" readOnly /></td>
						</tr>
								</table>

							</td>
						</tr>
					<!-- design adjustment code start here -->
						<tr>
						</tr>
						
						<tr align="left">
							<td colspan="6" align="left"><fieldset class="step"><legend>Upload Files </legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="6">
								<table id="fileTable" name="fileTable" width="100%" border="0">
									
								</table>
								<input type="hidden" id="fileTableLength" name="fileTableLength" value="0"/>
							</td>
						</tr>
						<tr>
							<td colspan="6" align="right">
								<input type="button" id="add" name="add" value="Add Files" onClick="addFileRows()"/>
							</td>
						</tr>
				<%		if(request.getAttribute("episodeImageList")!=null){
							ArrayList imgList=(ArrayList)request.getAttribute("episodeImageList");
								if(imgList!=null && imgList.size()>0){%>		
							<tr align="left">
								<td colspan="6">
									<table border="0" width="100%">	
										<tr>	
											<td colspan="6" align="left"><fieldset class="step"><legend>Uploaded Files </legend></fieldset></td>
										</tr>
										<tr class="hder">
											<td>S No</td>
											<td>Document Name</td>
											<td>UploadFiles</td>
											<td>Delete</td>
										</tr>
				<%						int h=1;
										Iterator imgIt=imgList.iterator();
										while(imgIt.hasNext()){
											EpisodeDocumentsUploadTbl doc=(EpisodeDocumentsUploadTbl)imgIt.next();
											String docName="";
											byte[] image=null;
											if(doc.getDocumentName()!=null){
												docName=doc.getDocumentName();
											}
											if(doc.getImage()!=null){
												image=Base64.encodeBase64(doc.getImage());
											}	%>
										<tr>	
											<td><%=h%></td>
											<td><%=docName%></td>
				<%							if(doc.getImage()!=null){
												image=Base64.encodeBase64(doc.getImage());%>
												<td class="Imglnk"><a href="javascript:showBlogImage('<%=new String(image)%>','<%=docName%>'); "><%=docName%></a></td>
				<%							}else{	%>
												<td>No Image</td>
				<%							}%>
										</tr>	
				<%						h++;}%>							
									</table>
								</td>
							</tr>
				<%		}}%>
						<tr id="visitDetailsId" style="display:none;">
							<td colspan="6">
								<table>
									<tr align="center">
										<td colspan="11" align="left"><fieldset class="step"><legend>Visit Details</legend></fieldset></td>
									</tr>
									<tr>
										<td align="right"><label>Visit Date & Time</label></td>
										<td><input  type="text" id="visitDate" name="visitDate" class="input_field_medium" value="<%=currentDate%>" readOnly /></td>
										<td align="right"><label>Location</label></td>
										<td> <select class="input_field_mdropdown" id="erLocation" name="erLocation">            
												<option value="E">Emergency room</option>
											</select>
										</td>		
									</tr>
									

									<tr>
										<td align="right"><label>Mode Of Arrival</label></td>
										<td> <select  id="erModeOfArrival" name="erModeOfArrival" class="input_field_mdropdown">            
												<option value="" selected="true">Select</option>
												<option value="A">Ambulance</option>
												<option value="T">Transport</option>
												<option value="W">Walking</option>
											</select>
										</td>
										<td align="right"><label>Accompanied By</label></td>
										<td><select class="input_field_mdropdown" id="accompaniedId" name="accompaniedId">            
												<option value="">Select</option>
												<% 	try{
														Hashtable ht = util.getAccompanyList();  
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; 
														String desc="";
														for(int i=0;i<listOfIds.size();i++){
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString(); %>
															<option value="<%=id%>"> <%=desc%></option>
												<%      }	
													}catch(Exception ex){
														ex.printStackTrace();
													}	 %>									  
											</select>
										</td>
									</tr>
									<tr>
										<td align="right"><label>Relation Ship</label></td>
										<td> <select class="input_field_mdropdown " id="relationId" name="relationId">            
												<option value="">Select</option>
												<%  try{
														Hashtable ht = util.getRelationList();  
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; 
														String desc="";
														for(int i=0;i<listOfIds.size();i++){
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString(); %>
															<option value="<%=id%>"> <%=desc%></option>
												 <%     }	
													}catch(Exception ex){
														ex.printStackTrace();
													} %>									  
											</select>
										</td>
										<td align="right"><label>Address</label></td>
										<td><textarea name="erAddress" id ="erAddress"  rows="3" cols="40"></textarea></td>
									</tr>
									<tr>
										<td align="right">Country</td>
										<td><select id="permanentCountry" name="permanentCountry"  class="input_field_mdropdown" onChange="getStates(this.value,'permanentState');" >
											 <OPTION value="">Select</OPTION>
										<%  try{
												Hashtable ht=  (Hashtable) application.getAttribute("countryList");
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												int id=0; String desc="";
												for(int i=0;i<listOfIds.size();i++){
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();	%>
														  <option value="<%=id%>"> <%=desc%></option>
										<% 		}
											} catch(Exception ex){
												ex.printStackTrace();
											} %>									  
											</select>
										</td>
										<td  align="right">State</td>
										<td ><select id="permanentState" name="permanentState" class="input_field_mdropdown" onChange="getDistricts(this.value,'cityId');">
											<OPTION value="">Select</OPTION>
										   <% 	try{
													int plid				=	0;	
													Hashtable ht= util.getStatesListByCountry(plid);
													ArrayList listOfIds = (ArrayList)ht.get("Ids");
													Integer id=0;
													String desc="";
													for(int i=0; i<listOfIds.size();i++){
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString(); %>
														<option value="<%=id%>"> <%=desc%></option>
										  <%        }
												}catch(Exception ex){
													ex.printStackTrace();
												}%>
											</select>
										</td>
									</tr>
									<tr>
										<td align="right"><label>City/Town</label></td>
										<td ><select id="cityId" name="cityId" class="input_field_mdropdown">
											<OPTION value="">Select</OPTION>
										  
											</select>
										</td>
										</tr>
									<tr>
										<td align="right"><label>Email Id</label></td>
										<td><input  type="text" id="erEmailId" name="erEmailId" size="30" class="input_field_medium validate[custom[email]]"/></td>
										<td align="right"><label>Remarks</label></td>
										<td><textarea name="erRemarks"  id="erRemarks" rows="3" cols="40"></textarea></td>
									</tr>
									<tr align="center">
										<td colspan="11" align="left"><fieldset class="step"><legend>Ambulance Details</legend></fieldset></td>
									</tr>
									<tr>
										<td align="right"><label>Name of Escort/Ambulance</label></td>
										<td><input  type="text" id="erEscortAmbulanceServ" name="erEscortAmbulanceServ" class="input_field_medium validate[custom[onlyLetterSp]]"/></td>
										<td align="right"><label>Escort/Ambulance Contact Number</label></td>
										<td><input  type="text" id="erEscortAmbulanceContact" name="erEscortAmbulanceContact" class="input_field_medium validate[custom[integer],onlyNumbers]"/></td>
									</tr>
									<tr>
										<td align="right"><label>Motor Vehicle Registration Number</label></td>
										<td><input  type="text" id="erVehicleRegnNo" name="erVehicleRegnNo" class="input_field_medium"/></td>
									</tr>
								</table>
							</td>
						</tr>
						
						<tr align="center">
							<td colspan="11" align="left"><fieldset class="step"><legend>Payer Plan</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="6">
								<table width="100%" border="0" id="payerTbl">
									<tr class="hder">
										<td width="6%" colspan="2">S.No.</td>
										<td width="17%">Customer Group</td>
										<td width="13%">Payer Plan</td>
										<td width="13%">Insurance Group</td>
										<td width="11%">Policy No.</td>
										<td width="17%">Primary Insurer</td>
										<td width="17%">Relationship</td>
										<td width="17%">Valid Upto</td>
										<td width="6%">Ref.Letter No</td>
										<td width="6%">AL No.</td>
										<td width="6%">Employee Name</td>
										<td width="6%">Claim Id No.</td>
										<td width="6%">Referred By</td>
										<td width="13%">Credit Limit</td>
									</tr>
									<tr>
										<td>1</td>
										<td><input type="checkbox" checked="true" name="payerCheck1" id="payerCheck1" onclick="checkPayerCheckBox('1',this.value);"> </td>
										<td>
											<select name="customerGroup1" id="customerGroup1" class="input_field_mdropdown" onChange="selfValidate(this.value); policyDisable(1);">
						<%	 					try{
													Hashtable ht		= 	util.getMsCustomerAccGroupList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													String  id			=	"";
													String desc			=	"";
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	listOfIds.get(i).toString();
															desc 		= 	ht.get(id).toString();	
															if(id.equals("Z010")){ %>
																<option selected value="<%=id%>"> <%=desc%></option>
						<%									}
														}
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												} 	%>
											</select> 
										</td>
										<td> 
											<select  name="payerPlan1" id="payerPlan1" class="input_field_sdropdown validate[required]">
												<option value="0110000006" selected >SELF</option>
											</select>        
										</td>
										<td> 
											<select  name="insuranceComp1" id="insuranceComp1" class="input_field_sdropdown validate[optional]" style="display:none">
												<option value="" ></option>
											</select>
											<input type="hidden" maxlength="10" name="payerTarrif1" id="payerTarrif1" class="input_field_small" value="0110000006"/>	
										</td>
										<td><input type="text" maxlength="10" name="policyNo1" id="policyNo1" class="input_field_small" style="display:none"/></td>
										<td><input type="text" name="primaryInsurer1" id="primaryInsurer1" class="input_field_stext" style="display:none"/></td>
										<td><input type="text" name="validUpto1" id="validUpto1" class="input_field_small" style="display:none"/></td>
										<td><input type="text" name="rank1" id="rank1" class="input_field_text" maxlength="40" value="" style="display:none"  /></td>
										<td><input type="text" name="alNo1" id="alNo1" class="input_field_text" maxlength="40" value=""  style="display:none" /></td>
										
										<td><input type="text" name="employeeName1" id="employeeName1" class="input_field_text" maxlength="40" value=""  style="display:none" /></td>
										<td><input type="text" name="claimIdNo1" id="claimIdNo1" class="input_field_text" maxlength="40" value=""  style="display:none" /></td>
										<td><input type="text" name="referredBy1" id="referredBy1" class="input_field_text" maxlength="40" value=""  style="display:none" /></td>
										
										<td><input type="text" name="creditLimit1" id="creditLimit1" class="input_field_small" class="input_field_sdropdown validate[optional]" maxlength="7" style="display:none"/>
										<input type="hidden" name="episodePayerPlan1" id="episodePayerPlan1" /></td>
									</tr>
								</table>
							</td>
						</tr>
						<tr id="payerPlanAddButtonId">
							<td colspan="6" align="right">
								<input type="hidden" id="btnAdd" value="Add Row" onClick="addPayerRows()">
								<input type="hidden" id="payerTblLength" name="payerTblLength" value="1"/> 
							</td>
						</tr>
						<tr id="consultDocDeptId" style="display:none;width:100%;">
							<td align="right">Speciality</td>
					 		<td>
								<select id="deptId" name="deptId" class="input_field_medium" onchange="getRoasterDocotrsListForOPD('consultingDoctor',this.value)">
									<option value="">Select</option>
				<% 					try {
										//Hashtable ht		= 	util.getDepartmentListByCondition();
										//ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										ArrayList listOfIds =	(ArrayList)departmentByCondListHt.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	departmentByCondListHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td align="right">Second Admitting Doctor</td>
							<td>
								<select id="consultingDoctor" name="consultingDoctor" class="input_field_medium" >
									<option value="">Select</option>
							<%		try {
										//Hashtable ht		= 	util.getEmployeeList();
										//ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										ArrayList listOfIds =	(ArrayList)employeeListHt.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	employeeListHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
						<tr id="consultDocDeptIdAttending" style="width:100%;">
						<td colspan="6">
						<table style="width:100%;">
						<tr>
							<!--<td align="right">Department Category<span class="mandatory">*</span></td>	
							<td>
								<select id="departmentCat" name="departmentCat" class="input_field_mdropdown validate[required]"  >
								<option value="">Select</option>
								<option value="general">General</option>
								<option value="superSpeciality">Super Speciality</option>
						 		</select>
							</td>-->
							<td align="right"><label id="speDeptChange" >Speciality</label><span class="mandatory">*</span></td>
					 		<td>
								<select id="deptIdAttending" name="deptIdAttending" class="input_field_mdropdown validate[required]" onchange="getRoasterDocotrsListForOPD('consultingDoctorAttending',this.value)">
									<option value="">Select</option>
				<% 					try {
										//Hashtable ht		= 	util.getDepartmentListByCondition();
										//ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										ArrayList listOfIds =	(ArrayList)departmentByCondListHt.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	departmentByCondListHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										} 
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<!--<td align="right"><label class="unitsPrefix">Units</label><span class="mandatory">*</span></td>
										<td><SELECT id="units" name="units"	class="input_field_mdropdown validate[required]" onchange="getPractionerUnitsList('consultingDoctorAttending',this.value)" >
											<option  value="">Select</option>
											<% try{
												 Hashtable ht= util.getUnitsList();
												 ArrayList listOfIds =(ArrayList)ht.get("Ids");
												 Integer id=0; String desc="";
												 int unitId=0;
												 if(form.getMsUnitTbl()!=null && form.getMsUnitTbl().getUnitId()!=null) {
													 unitId		=	form.getMsUnitTbl().getUnitId(); 
												}
												 for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(id==unitId ){%>
														   <option selected="true" value="<%=id%>"> <%=desc%></option>
												 <% }else{ %>
															  <option  value="<%=id%>"> <%=desc%></option>
												  <% }	
											  } }catch(Exception ex){ex.printStackTrace();} %>	
											</SELECT>
										</td>-->
							<td align="right"><label id="speDocChange" >Doctor</label><span class="mandatory">*</span></td>
							<td>
								<select id="consultingDoctorAttending" name="consultingDoctorAttending" class="input_field_mdropdown validate[required]" onchange="getDoctorServicePrice(this.value)">
									<option value="">Select</option>
							<%		try {
										//Hashtable ht		= 	util.getEmployeeList();
										//ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										ArrayList listOfIds =	(ArrayList)employeeListHt.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	employeeListHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							</tr>
							<tr id="nurseValues" style="display:none;">
							<td align=right>Nursing Station<span class="mandatory">*</span></td>
									<td align=left>  
										<select id="nursingStationId" name="nursingStationId" onchange="getBedName(this.value,'ipBedId')"  class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
							<%		try {
										ArrayList listOfIds =	(ArrayList)nursingListHt.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	nursingListHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
										</select>
									</td>
									<td align=right>Bed<span class="mandatory">*</span></td>
									<td align=left>  
										<select id="ipBedId" name="ipBedId" class="input_field_mdropdown validate[required]" onchange="fetchBedPriceDetails();">
										<option value="">Select</option>
										<%		try {
										ArrayList listOfIds =	(ArrayList)bedListHt.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	bedListHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
										</select>
									</td>
									
								</tr>
							</table>
							</td>
						</tr>
						
						<!--<tr id="consultDocDeptIdAttending1" style="display:none;width:100%;">
							<td align="right"><label id="speDeptChange1" >Speciality</label></td>
					 		<td>
								<select id="deptIdAttending1" name="deptIdAttending1" class="input_field_mdropdown validate[optional]" onchange="getRoasterDocotrsList('consultingDoctorAttending1',this.value)">
									<option value="">Select</option>
				<% 					try {
										//Hashtable ht		= 	util.getDepartmentListByCondition();
										//ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										ArrayList listOfIds =	(ArrayList)departmentByCondListHt.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	departmentByCondListHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										} 
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td align="right"><label id="speDocChange1" >Doctor</label></td>
							<td>
								<select id="consultingDoctorAttending1" name="consultingDoctorAttending1" class="input_field_mdropdown validate[optional]" >
									<option value="">Select</option>
							<%		try {
										//Hashtable ht		= 	util.getEmployeeList();
										//ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										ArrayList listOfIds =	(ArrayList)employeeListHt.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	employeeListHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>-->
						<tr id="primatyTriageId" style="display:none;">
							<td colspan="6">
								<table width="100%">
									<tr align="center" id="primatyTriage" >
										<td colspan="11" align="left"><fieldset class="step"><legend>Primary Triage Details</legend></fieldset></td>
									</tr>
									<tr>
										<td align="right">Priority Zone<span class="mandatory">*</span></td>
										<td>
											<input type="radio" name="priorityzone"  id="priorityzone1" value="R" onclick="getPriority(this.value); getPriorityZone('treatmentId',this.value);" />Red
											<input type="radio" name="priorityzone"  id="priorityzone2" value="Y" onclick="getPriority(this.value); getPriorityZone('treatmentId',this.value);" />Yellow
											<input type="radio" name="priorityzone"  id="priorityzone3" value="G" onclick="getPriority(this.value); getPriorityZone('treatmentId',this.value);" />Green
										</td>
										<td align="right"><label>Priority</label><span class="mandatory">*</span></td>
										<td><input  type="text" id="erPriorityDesc" name="erPriorityDesc" class="input_field_medium validate[required]" value="" readOnly /></td>
									</tr>
									<tr>
										<td align="right"><label>Disaster</label></td>
										<td><input type="checkbox" class="input_field_medium" id="erIsDisaster" name="erIsDisaster" onclick="enable();" /></td>
									</tr>
									<TR  style="display:none" id="check" >
										<td align="right"><label>Disaster Area</label><span class="mandatory">*</span></td>
										<td><input  type="text" id="erDisasterArea" name="erDisasterArea" class="input_field_medium validate[required]"/></td>	
									</TR>
									<tr id="treatmentAreaRow" style="display:none">
										<td align="right">Treatment area<span class="mandatory">*</span></td>
										<td> <select class="input_field_mdropdown validate[required]" id="treatmentId" name="treatmentId">            
											<option value="">Select</option>
											<%  try{
													Hashtable ht = util.getRateTypeList();  
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													int id=0; 
													String desc="";
													int treatmentId=0;
													for(int i=0;i<listOfIds.size();i++){
														id 	 = 	Integer.parseInt(listOfIds.get(i).toString());
														desc = 	ht.get(id).toString();%>
															<option value="<%=id%>"> <%=desc%></option>
											<%  	}	
												}catch(Exception ex){
													ex.printStackTrace();
												} %>	
											</select>
										</td>
										<td align="right"><label>Bed/Bay Number</label></td>
										<td><input  type="text" id="emgbedNumber" name="emgbedNumber"  size="10" class="input_field_medium validate[required]" readOnly />
											<input type="button"  name="search" id="search" value="EmgBedBook" onclick="emergencyBookCheck();"/>
											<input type="button" id="Search" name="Search" value="Get Bed Details" onClick="checkPayerPlan();"/>
											<input type="button" id="emgSearch" name="emgSearch" value="Get Bed Details" onClick="getEmgBedDetailsInUpdating();" style="display:none"/>
										</td>	
									</tr>
								</table>
							</td>
						</tr>
						<tr id="bedValues" style="display:none;width:100%;">
							<td colspan="4" align="right">
							<!-- 	<input type="button" id="bookBed" name="bookBed" value="Book Bed" onClick="checkPatient()"/>
							 	<input type="button" id="bookBed" name="bookBed" value="Book Bed" onClick="checkPatient('bookBed')"/>
								<input type="button" id="editBed" name="editBed" value="Edit Bed" onClick="checkPatient('editBed')"/>
								<input type="button" id="Search" name="Search" value="Get Bed Details" onClick="checkPayerPlan();"/> -->
							</td>
						</tr> 
						
						<script>
							$(function() {
								var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
								previousValue = "";
								$( "#serviceName" ).autocomplete({
									minLength: 3,
									source: "ajaxAction.do?dispatch=searchInvestigationServices",
									open: function(event, ui) {
									$(this).autocomplete("widget").css({
										"width": 500
									});					
									},
									select: function( event, ui ) {
										$( "#serviceName" ).val( ui.item.matName);
										$( "#serviceId" ).val( ui.item.matId);
										document.getElementById("serviceName").readOnly=true;
										return false;
									},
									change: function( event, ui ) {
										if(ui.item==null){
											document.getElementById("serviceName").value='';
											document.getElementById("serviceId").value='';
											return false;
										}else{
											document.getElementById("serviceName").readOnly=true;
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
									.append( "<a>" + item.matName +"-"+item.matGrpName+"-"+item.matDeptName+"</a>" )
									.appendTo( ul );
									
								};	
							});
							
							function resetServiceValue(){
								document.getElementById('serviceId').value="";
								document.getElementById('serviceName').value="";
								document.getElementById('serviceName').readOnly=false;
							}
						</script>
						<tr id="serviceHideIpd" style="display:none;">
							<td align="right">Service Id</td>
							<td align="left" colspan="3">
								<input type="text" class="input_field_medium" name="serviceName" id="serviceName">
								<input type="hidden" name="serviceId"  id="serviceId">
								<input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue()"/>
							<!-- 	<span class="tblFooters">
									<input name="serviceBtn" type="button" value="..." id="serviceBtn" onclick="javascript:PopupCenter('materialSFS.jsp','111',835,650,'search')"/>
								</span> -->
								<input type="button" value="Add" onclick="getServicePriceandUOM();"/>
							</td>
						</tr>
						<tr align="center" id="serviceHdrId" style="display:none;">
							<td colspan="11" align="left"><fieldset class="step"><legend>Services</legend></fieldset></td>
						</tr>
						<tr id="serviceHdrId1" >
							<td colspan="6">
								<div style="width:100%; height:200px; overflow:scroll; border:1px solid;"> 
								<a name="k"></a>
									<table width="100%" border="0" id="serviceTbl" name="serviceTbl">
										<tr class="hder">
											<td width="2%" colspan="2">S.No.</td>
											<td  width="15%" >Service Group</td>
											<td  width="15%">Department</td>
											<td width="25%">Service</td>
											<td  width="10%">Unit Price</td>
											<td width="1%">Quantity</td>
											<td  width="5%">UOM</td>
											<td  width="7%">Net Price</td>
											<td  width="2%">Stat</td>
											<td  width="20%">Reason for Cancel</td>
											<td width="20%">Order Id</td>
											<td width="20%">Captured From</td>
											<td width="20%">Generated Date</td>
										</tr>
									</table>
									<input type="hidden" name="serviceTblLength" id="serviceTblLength" value=""/>
								</div>
							</td>
						</tr>
						<tr> <td align=right colspan="4">Bill Amount</td>
									     	   <td colspan="4" align=left><input type="text" class="input_field_medium" id="amount" readonly="readonly" style="direction:RTL;" size="11" name="amount" /></td>
											</tr>
											<tr> 
											
											<td align="right" colspan="4">Discount<input type="checkbox" id="opDiscount" name="opDiscount" onclick="discountHide();"/></td></tr>
											<tr id="discountRow" style="display:none">
											<td colspan="15" align="right">
											<table width="75%" border="0" style=" position:relative;right:0;" >
											<tr>
											<td align="right" >Disc Amt<span class="mandatory">*</span></td><td><input type="text" name="opDiscountAmt" id="opDiscountAmt" class="input_field_medium validate[custom[amount],required]" onblur="GetPercentage1()" "size="5"/></td>
											<td align="right" >Disc(%)<span class="mandatory">*</span></td><td><input type="text" name="opDiscountPer" id="opDiscountPer" onblur="GetOfferAmount1()" class="input_field_medium validate[required,max[100]]" size="5"/></td>
											<td align="right" > Authorized By</td>
										    <td > <select class="input_field_mdropdown" id="opAuthorizedBy" name="opAuthorizedBy">
											<option value="select">Select </option>
											<option value="CEO">CEO</option>
											<option value="Director">Director</option>
											<option value="Chairmen">Chairmen</option>
											<option value="Consultant">Consultant Doctor</option>
											<option value="Billing">Billing Manager </option>
											</select></td>
											<td align="right" >Discount Remarks<span class="mandatory">*</span></td><td><textarea name="opDiscountRemarks" id ="opDiscountRemarks" class="input_field_medium validate[required]" rows="3" cols="20"></textarea></td>
						                    </tr></table>
											</td>
											</tr>
											<tr><td align=right colspan="4">Less Discount</td>
											  <td colspan="4" align=left>
											    <input type="text" class="input_field_medium" id="lessDiscount"  name="lessDiscount" readonly="readonly" style="direction:RTL;" value="0" size=11/>
											  </td>
											</tr>
											<tr><td align=right colspan="4">Paying Amount</td>
											   <td colspan="4" align=left><input type="text" class="input_field_medium validate[required,custom[amount]]" style="direction:RTL;" id="payingAmount"  onblur="outs()" maxlength="12" size=11 name="payingAmount"/></td>
											</tr>
											<tr>
								            <td align=right colspan="4">Outstanding Amount</span></td>
								            <td colspan="4" align=left><input type="text" class="input_field_medium maxlength="10" name="outamt" id="outamt" style="direction:RTL;" style="display:table"  onblur="outs()"   readonly="readonly" value="0.00" size=11 /></td>
								             </tr>
						<tr id="paymentDetails">
									<td colspan="7">
										<table width="100%" border="0" id="paymentTbl">
											<tr align="center">
												<td colspan="13" align="left"><fieldset class="step"><legend>Payment Details</legend></fieldset></td>
											</tr>
											
											<tr class="hder">
												<td width="10%">Payment Mode<span class="mandatory">*</span></td>
												<td width="5%">Amount<span class="mandatory">*</span></td>
												<td width="10%">Card Holder Name<span class="mandatory">*</span></td>
												<td width="10%">Card Number<span class="mandatory">*</span></td>
												<td width="8%">Bank<span class="mandatory">*</span></td>
												<td width="8%">Card Type</td>
												<td width="6%">Batch Number</td>
												<td width="7%">invoice No.</td>
												<td width="7%" class="invoice">TID</td>
												<td width="6%" >Date<span class="mandatory">*</span></td>
												<td width="7%">Cheque/NEFT R.No.<span class="mandatory">*</span></td>
												<td width="6%"class="amd">Remarks</td>
												<td width="5%">Delete</td>
											</tr>
											<tr>
												<td align="center">
													<select name="paymentMode2" id="paymentMode2" onChange="paymentModeSelectInitial();changeMandotory(this.value);" class="input_field_mdropdown validate[required]">
														<option  value="" >Select</option>
															<% try{
																 Hashtable ht			=	util.getPaymentModeList() ;
																 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																 Integer id				=	0;
																 String desc			=	"";
																 for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();
																	if(desc.equalsIgnoreCase("cash")){%>
																		<option value="<%=id%>"  selected="selected"> <%=desc%></option>
																	<%}else{%>
																	
																		<option value="<%=id%>" > <%=desc%></option>
																	<%}
															     }	
															}catch(Exception ex){
																ex.printStackTrace();
															} %>	
													</select>
												</td>
												<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" style="direction:RTL;" style="display:table"/></td>
												<td align="center"><input type="text"  name="holderName2" id="holderName2" maxlength="40" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]"  style="display:none"/></td>
												<td align="center"><input type="text" name="cardNumber2" id="cardNumber2"  maxlength="16" class="input_field_medium validate[required,custom[onlyNumbers],minSize[4],maxSize[16]]" style="display:none"/></td>
												<td align="center"><select id="bank2" name="bank2"  class="input_field_medium validate[required]" style="display:none">
														<option value="" >Select</option>
														<%
														try {
															Hashtable ht = util.getBankList();
															ArrayList listOfIds = (ArrayList) ht.get("Ids");
															int id = 0;
															String desc = "";
															for (int i = 0; i < listOfIds.size(); i++) {
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();%>
															<option  value="<%=id%>"><%=desc%></option>
												<%			}
														} catch (Exception ex) {
															ex.printStackTrace();
														}%>
													</select>
												</td>
												<td align="center"><select id="cardType2" name="cardType2" style="display:none">
														<option value="" >Select</option>
														<option value="VISA" >VISA Card</option>
														<option value="VISAELECTRON" >VISA ELECTRON</option>
														<option value="MASTERCARD" >MASTER CARD</option>
														<option value="MAESTRO" >MAESTRO</option>
														<option value="CIRRUS">CIRRUS</option>
														<option value="AMERICANEXPRESS">AMERICAN EXPRESS</option>
													</select>
												</td>
												<td align="center"><input type="text" name="batchNo2" id="batchNo2"  style="display:none"/></td>
												<td align="center"><input type="text" name="approvalNo2" id="approvalNo2" class="input_field_medium validate[optional, custom[onlyNumbers,minSize[1]]]" style="display:none"/></td>
												<td align="center"><input type="text" name="tid2" id="tid2" class="input_field_medium validate[optional, custom[onlyNumbers,minSize[3]]]" style="display:none"/></td>
												<td align="center"><input type="text" name="chequeDate2" id="chequeDate2" placeholder="DD/MM/YYYY" size="7"  readOnly> </td>										
												<td align="center"><input type="text" name="chequeNeftRno2" id="chequeNeftRno2"  type="String" style="display:none"/></td>
												<td align="center"><input type="text" name="remarks2" id="remarks2"  style="display:none"/></td>
												
												<td align="center"></td>
											</tr>
										</table>
									</td>
								</tr>
								<tr id="PaymentModeAddButtonId" style="display:table;">
									<td colspan="4" align="right">
										<input type="button" id="btnAdd" value="Add Row" onClick="addPaymentModeRows()">
									</td>
								</tr>	
						<tr id="proceduresRowId" style="display:none;">
						<td>
							<table>
								<tr>
									<td align="right">Procedures</td>
									<td align="left">
										<input type="text" class="input_field_medium" name="procedureName" id="procedureName">
										<input type="hidden" name="procedureId"  id="procedureId">
										<input type="hidden" name="procedureDoctorId"  id="procedureDoctorId">
										<input type="hidden" name="procMatDeptId"  id="procMatDeptId">
										<input type="hidden" name="procMatDeptDesc"  id="procMatDeptDesc">
										<input type="hidden" name="procMatGrpId"  id="procMatGrpId">
										<input type="hidden" name="procMatGrpDesc"  id="procMatGrpDesc">
									</td>
									<td><input type="button" id="procedureResetBtn" name="procedureResetBtn" value="Clear" onclick="resetProcedureValue()"/></td>
									<td><input type="button" value="Add" onclick="getProcedureService();"/></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
								</tr>
							</table>
						</td>
						</tr>
						<tr align="center" id ="procedureSerTowId1" style="display:none;">
							<td colspan="11" align="left"><fieldset class="step"><legend>Procedures</legend></fieldset></td>
						</tr>
						<tr id ="procedureSerTowId" style="display:none;">
							<td colspan="4">
								<div style="width:100%; height:200px; overflow:scroll; border:1px solid;"> 
									<table width="110%" border="0" id="procedureServiceTbl" name="procedureServiceTbl">
										<tr class="hder">
											<td width="2%" colspan="2">S.No</td>
											<td width="15%">Service Group</td>
											<td width="15%">Department</td>
											<td width="25%">Service</td>
											<td width="10%">Unit Price</td>
											<td width="1%">Quantity</td>
											<td width="5%">UOM</td>
											<td width="7%">Net Price</td>
											<td width="2%">Stat</td>
											<td width="10%">Doctor<span class="mandatory">*</span></td>
											<td width="15%">Reason For Cancel</td>
											<td width="20%">Order Id</td>
											<td width="20%">Capture From</td>
											<td width="20%">Generated Date</td>
										</tr>
									</table>
									<input type="hidden" name="procedureServiceTblLength" id="procedureServiceTblLength" value=""/>
								</div>
							</td>
						</tr>
						
						<tr id="healthCheckServiceId" style="display:none;">
							<td align="right">Health Check Services</td>
							<td align="left" colspan="3">
								<input type="text" class="input_field_medium" name="healthCheckName" id="healthCheckName">
								<input type="hidden" name="healthCheckId"  id="healthCheckId">
								<input type="hidden" name="healthMatDeptId"  id="healthMatDeptId">
								<input type="hidden" name="healthMatDeptDesc"  id="healthMatDeptDesc">
								<input type="hidden" name="healthMatGrpId"  id="healthMatGrpId">
								<input type="hidden" name="healthMatGrpDesc"  id="healthMatGrpDesc">
								<input type="button" id="healthResetBtn" name="healthResetBtn" value="Clear" onclick="resetHealthCheckValue()"/>
								<input type="button" value="Add" onclick="getHealthCheckService();"/>
							</td>
						</tr>
						<tr align="center" id ="healthCheckRowId1" style="display:none;">
							<td colspan="11" align="left"><fieldset class="step"><legend>Health Check</legend></fieldset></td>
						</tr>
						<tr id ="healthCheckRowId" style="display:none;">
							<td colspan="4">
								<div style="width:100%; height:200px; overflow:scroll; border:1px solid;"> 
									<table width="150%" border="0" id="healthCheckServiceTbl" name="healthCheckServiceTbl">
										<tr class="hder">
											<td colspan="2">S.No</td>
											<td>Service Group</td>
											<td>Department</td>
											<td>Service</td>
											<td>Unit Price</td>
											<td>Quantity</td>
											<td>UOM</td>
											<td>Net Price</td>
											<td>Stat</td>
											<td>Doctor<span class="mandatory">*</span></td>
											<td>Primary Doctor</td>
											<td>Order Id</td>
											<td>Capture From</td>
											<td>Generated Date</td>
											<td>Reason For Cancel</td>
										</tr>
									</table>
									<input type="hidden" name="healthCheckServiceTblLength" id="healthCheckServiceTblLength" value=""/>
								</div>
							</td>
						</tr>
						<!-- added by varshini  -->
						<!-- <tr id="onlineId1" style="display:none;">
							<td colspan="4">
								<div style="width:100%; height:100px; overflow:scroll; border:1px solid;"> 
								<a name="k"></a>
									<table width="100%" border="0" id="onlineTbl" name="onlineTbl">
										<tr class="hder">
											<td width="2%" colspan="2">S.No</td>
											<td  width="15%" >Service Group</td>
											<td  width="15%">Department</td>
											<td width="25%">Service</td>
											<td  width="10%">Unit Price</td>
											<td width="1%">Quantity</td>
											<td  width="5%">UOM</td>
											<td  width="7%">Net Price</td>
											<td  width="2%">Stat</td>
											<td  width="20%">Reason For Cancel</td>
											<td width="20%">Order Id</td>
											<td width="20%">Capture From</td>
											<td width="20%">Generated Date</td>
										</tr>
									</table>
									<input type="hidden" name="onlineTblLength" id="onlineTblLength" value=""/>
								</div>
							</td>
						</tr>-->
						<tr>
							<td align="right" colspan="5">
								<table>
								<tr>
								<td><div id="serviceTblFooter" style="display:none">Total Price<input style="width:80px;" type="text" id="grandTotal" name="grandTotal" /></div></td>
									<!-- <td align="right">Patient</td>
							      <td> <input type="radio" id="online1" name="online1" value="online" onclick="getOnlineServicePrice(this.value)"/>Online
							          <input type="radio" id="online2" name="online1" checked="checked" value="offline" onclick="getOnlineServicePrice(this.value)" />Off line
							           <input type="radio" id="InstAptCharge" name="online1" value="InstAptCharge" onclick="getOnlineServicePrice(this.value)" />InstAptCharge 
							      </td>-->
								<td><%			if(request.getAttribute("buttonText") != null) {	
										if(request.getAttribute("buttonText").equals("update")) {	%>
											<input type="submit" id="update" name="update" class="addPointerEvents" value="Update" onclick="return validations('updateEpisode');" />
									<!--	<input type="button" name="reset" id="reset" value="Reset" onclick="loadValues();"  > -->
											
											<input type="submit" name="reset" id="reset" value="Reset" onclick="set('displayEpisode');" />
											<!-- <input type="button" value="View History" onClick="viewHistory()" > -->
						<%				}
									} else {	%>
									    <input type="hidden" id="authenticatedBy" name="authenticatedBy" value=""/>
										<input type="button" id="billAuthenticate" name="billAuthenticate" value="Authenticate" onClick="checkFields()" />
										<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="return checkBalance();" />
										<input type="submit" name="reset" id="reset" value="Reset" onclick="set('reset');" />
						<% 			}  	%></td>
								</tr>
								</table>
					
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="episodeId" name="episodeId"/>
								<input type="hidden" id="bedBookingId" name="bedBookingId"/>
								<input type="hidden" id="rateTypeForBookBeds" name="rateTypeForBookBeds"/>
								<input type="hidden" id="episodeTagId" name="episodeTagId"/>
								<input type="hidden" id="confirmedQuantity" name="confirmedQuantity"/>
								<input type="hidden" id="discountFlag" name="discountFlag"/>
								<input type="hidden" id="discountId" name="discountId"/>
								<input type="hidden" id="paymentFlag" name="paymentFlag"/>
								<input type="hidden" id="completelyPaid" name="completelyPaid"/>
								<input type="hidden" id="genDate" name="genDate"/>
								<input type="hidden" id="genTime" name="genTime"/>
								<input type="hidden" id="bomId" name="bomId"/>
								<input type="hidden" id="deptPrimaryId" name="deptPrimaryId"/>
								<input type="hidden" id="doctorPrimaryId" name="doctorPrimaryId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="deptPrimaryIdHC" name="deptPrimaryIdHC"/>
								<input type="hidden" id="doctorPrimaryIdHC" name="doctorPrimaryIdHC"/>
								<input type="hidden" id="interPatientCategory" name="interPatientCategory"/>
								<input type="hidden" id="onlyForDefaultOPD" name="onlyForDefaultOPD"/>
								<input type="hidden" id="patientStatus" name="patientStatus"/>
								<input type="hidden" id="requestFrom" name="requestFrom" value = "" />
								<input type="hidden" name="bedPayer" id="bedPayer"/>
								<input type="hidden" name="bedPayerTarrif" id="bedPayerTarrif"/>
								<input type="hidden" name="bedCustomerGrp" id="bedCustomerGrp"/>
								<input type="hidden" name="bedConsultingDoctor" id="bedConsultingDoctor"/>
								<input type="hidden" id="paymentTblLength" name="paymentTblLength" value="2">
								<input type="hidden" id="isMigreated" name="isMigreated" value = "" />
								<input type="hidden" id="episodeTestId" name="episodeTestId" value=""/>
							</td>
						</tr>
					</table>
				</form>
				
			<div id="blog-image-modal" ></div>
		</div>
		<div id="referralSource-content"></div>
		<script>
				$("#patientIDappend").live('click',function (event) {
				//alert(123);
				//var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				var dataGet = document.getElementById("patientIDappend").innerHTML;
					//alert(dataGet);
				if (null != dataGet) {  // null if we clicked on title row
					//if(aData[10]!="1"){
						document.getElementById("patientId").value	=	dataGet;
						//alert(document.getElementById("patientId").value);
						document.searchForm.dispatch.value	=	'display';
						$('#searchForm').trigger('submit');
					//}
				}
					else{
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Patient Registration Search', 
							message:  'User '+aData[11]+' is editing this record', 
							timeout:   2000 
						});
					//}
				}				
			});
			</script>
			<div class="patientIDappendForm" id="patientIDappendForm" style="display:none">
				<form class="" id="searchForm" name="searchForm" action="searchPatient.do" method="post">			
				<a  id="patientIDappend"></a>
				<input type="hidden" id="dispatch" name="dispatch"/>
				<input type="hidden" name="patientId" id="patientId"/> 
				</form>
				</div>
			</div>
		<style>
		.patientIDappendForm {
        position: absolute;
        top: 47px;
        right: 90px;
        width: auto;
        height: auto;
    }

    .patientIDappendForm a {
        padding: 5px 10px;
        font-weight: bold;
        cursor: pointer;
        border-radius: 20%;
        text-decoration: underline;
        color: blue;
    }

    /* Ensure that marquee appears in its original position */
    #blockedId {
        position: absolute;
        top: 25px;
        width: 100%;
        white-space: nowrap; /* Prevent text from wrapping */
    }

    #marque {
        display: inline-block;
        white-space: nowrap;
    }

    #discountRow input {
        width: 75px;
    }

    #discountRow select {
        width: auto;
    }
		</style>
		<div id="patientCategory-content"></div>
	</body>