<%@page import="com.cgsl.neura.bean.EpisodeDocumentsUploadTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeDocumentsUploadTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeDocumentsUploadTbl"%>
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
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import ="java.text.DecimalFormat" %>
<%@ page import ="java.text.NumberFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.ShedulingDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.OutPatientToInPatientTransferTbl"%>
<%  Utility util = Utility.getInstance(); 
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy hh:mm a");
	long serverTime 			=	System.currentTimeMillis(); // Get current server time.
	java.util.Date resultdate 	=	new java.util.Date(serverTime);
	String currentDate			=	sdf.format(resultdate);	
	Hashtable employeeListHt		 = 	util.getEmployeeList();
	Hashtable departmentByCondListHt = 	util.getDepartmentListByCondition();
    NumberFormat formatter 	=	new DecimalFormat("#0.00"); 
    TokenProcessor tp		=	TokenProcessor.getInstance();
    tp.saveToken(request);
    String orderName		=	"";
	String procDoctorId		=	"";
	String docName1 = "";
    HttpSession userSession	=	request.getSession(false);
    if(userSession.getAttribute("LoginUser") != null) {
		orderName			=	userSession.getAttribute("LoginUser").toString();
		
    } %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page"/>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page"/>
<jsp:useBean id="tag" class="com.cgsl.neura.bean.EpisodeTagTbl" scope="page"/>
<jsp:useBean id="episodeform" class="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" scope="page"/>
	<head>
		<style>
                .pointerEvents{pointer-events:none !important;}
		</style>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/episodeScript.js"></script>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<style>	
			.suggestionsBox {position: relative;left: 0px;margin: 10px 0px 0px 0px;width: 200px;color: black;top: 936px;font:Arial, Helvetica, sans-serif;font-size:10;font-style:inherit}
			.suggestionList {margin: 0px;padding: 0px;background-color:#AECAF7;border:ridge;border-color:#CCCCCC;}
			.suggestionList li {margin: 0px 0px 3px 0px;padding: 3px;cursor: pointer;}
			.suggestionList li:hover {background-color: #659CD8;}
			{background-color: #659CD8;}
			#afocus:active, #afocus:focus { outline: blue thin dotted; }
			.ttip {position: absolute;width: 350px;color: #fff;padding: 20px;-webkit-box-shadow: 0 1px 2px #303030;-moz-box-shadow: 0 1px 2px #303030;box-shadow: 0 1px 2px #303030;border-radius: 8px 8px 8px 8px;-moz-border-radius: 8px 8px 8px 8px;-webkit-border-radius: 8px 8px 8px 8px;-o-border-radius: 8px 8px 8px 8px;background-color:#a7cfe8;display: none}
			.large {display: none;position: absolute;background: #FFFFFF;padding: 0px;z-index: 10;min-height: 0px;min-width: 0px;color: #336699;}
			.pointerEvents{pointer-events:none !important;}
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
				if((target=='reset' || target=='getLastEpisodeDetails')){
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
			//Added By Ashok
			function ResetPage(){
				location.reload();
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
						url: "ajaxAction.do?dispatch=getSchedulingDetailsOfPatient&schedulePatientId="+schedulePatientId+"&scheduleId="+'<%=request.getParameter("shedulingId")%>',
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
				var consulAttDoc  =		document.getElementById('consultingDoctor').value;
				var treatMentId	  =		document.getElementById('treatmentId').value;
				var priorityZone;
				if(document.getElementById('priorityzone1').checked){
					priorityZone = document.getElementById('priorityzone1').value;
				}else if(document.getElementById('priorityzone2').checked){
					priorityZone = document.getElementById('priorityzone2').value;
				}else{
					priorityZone = document.getElementById('priorityzone3').value;
				}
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
				theURL = theURL +'?dispatch=emergencyBedSearch&treatmentId='+ treatId+'&priorityZone='+priorityZone;
				var targetWin = window.open (theURL,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
				
			}
			function dateFormat(date, format) {
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			function GetValueFromChild(id,firstName,alias,gender,bloodGroup,DOB,age,mobile,city,country,state,pinCode) {
				document.getElementById("patientId").value		=	id;
				document.getElementById("patientName").value	=	firstName;
				document.getElementById('wardNumber').value 	=	"";
				document.getElementById('bedNumber').value 		=	"";
			}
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
				var left 		= 	(screen.width/2)-(w/2)+85;
				var top 		= 	(screen.height/2)-(h/2)-32;
				var targetWin = window.open (pageURL,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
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
			/*function refSource(val) {
				if(val == "" || val=="1003") { 
					document.getElementById('referenceValues').style.display	=	"none";
					document.getElementById('refDoctor').value 						= 	"";
					document.getElementById('refHospital').value 					= 	"";
				}
				else {
					document.getElementById('referenceValues').style.display	=	"table-row";
				}
			}*/
			function refSource(val) {
			if (document.getElementById("referrelSourceId").value ==1004){
				$('#refDoctor').removeClass("validate[required]");
				$('#refDoctor').addClass("validate[required]");
				
				}
					document.getElementById('checkme').style.display				=	"none";
					document.getElementById('checkme1').style.display				=	"none";
				if(val == "" ){
					document.getElementById('referenceValues').style.display  		=	"none";
					document.getElementById('refDoctor').value 						= 	"";
					document.getElementById('refHospital').value 					= 	"";
					document.getElementById('referenceValuesText').style.display	=	"";	
					document.getElementById('refDoctorNotAuto').value 				= 	"";	
				}
				else if(val!="1004"){
					document.getElementById('referenceValues').style.display		=	"none";
					document.getElementById('refDoctor').value 						= 	"";
					document.getElementById('refHospital').value  					= "";
					document.getElementById('referenceValuesText').style.display	=	"table-row";
				}else{
					document.getElementById('referenceValues').style.display		=	"table-row";
					document.getElementById('referenceValuesText').style.display	=	"none";	
					document.getElementById('refDoctorNotAuto').value 				= 	"";					
				}
				document.getElementById('refDoctor').value 							= 	"";
			}
			function enableTextDctr(){
				
				var val =document.getElementById('referrelSourceId').value
				if(val=="1004"){
					
					if(document.getElementById('checkme').checked){
						document.getElementById('referenceValues').style.display		=	"none";
						document.getElementById('refDoctor').value 						= 	"";
						document.getElementById('refHospital').value  					= 	"";
						document.getElementById('referenceValuesText').style.display	=	"table-row";
					}else{
						document.getElementById('checkme').style.display				=	"table-row";
						document.getElementById('checkme1').style.display				=	"";
						document.getElementById('referenceValues').style.display		=	"table-row";
						document.getElementById('referenceValuesText').style.display	=	"none";
						document.getElementById('refDoctorNotAuto').value 				= 	"";	
					}
				}
			}
			function showDocDept(val) {
				if(val == 'doctor') {
					document.getElementById('refMediumId').style.display	    =	"table-row";
					document.getElementById('refMediumOtherId').style.display	=	"none";
					document.getElementById('referenceMediumOthers').value = "";
				}else if(val == 'others') {
					document.getElementById('refMediumId').style.display		=	"none";
					document.getElementById('deptId').value = "";
					document.getElementById('refMediumOtherId').style.display	=	"table-row";
					document.getElementById('consultingDoctor').value 			= "";
				}
			}
//added by ssagar
	function patientTypeEpisode(ppName,deptId,Id){
		
		if(document.getElementById("episodeType").value==='ipd'){
			$('#otherReferalText').show();	
            $('#buddyNameTd1').show();	
            $('#buddyNameTd').show();
            $('#pamentTypeTr').show();
	
		}
		//document.getElementById("otherReferalText").style.display = 'none';
				fieldName 			= 	ppName;
				var dept			=	deptId;
				stateValue				= 	Id;
				xmlHttp				=	GetXmlHttpObject();
				if (xmlHttp == null) {
					alert ("Your browser does not support AJAX!");
					return;
				} else {
					var url        	=   "ajaxAction.do?dispatch=getEpisodeTypePatientList&id="+dept;
					xmlHttp.onreadystatechange	=	stateChangedDoc1;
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
	function stateChangedDoc1() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
			if(results.childNodes[0] != null) { 
				var items			=	results.childNodes[0].nodeValue.split(",");
				var count			=	items.length;
				var i				=	0;
				var j				=	1;
				combo.options[0] 	= 	new Option('','');
				while(i < count) {				
					var m 			= 	new Option(items[i+1],items[i]);
					combo.options[j]=	m;
					if(stateValue!="" && stateValue == items[i]){
						combo.options[j].selected 	= 	true;
					}
					i 				= 	i + 2;
					j 				= 	j + 1;
				}
				jQuery.unblockUI();
			}
		}
	}
			function episodeFields(epitype,update) {
				document.getElementById("patientType").visible="true";
				document.getElementById("patientType").visible="true";
				var patId = document.getElementById('patientId').value;
				if (document.getElementById("episodeType").value =="diag"){
				$('#referrelSourceId').removeClass("validate[required]");
				$('#referrelSourceId').addClass("validate[required]");
				$('.refidId').append("<span class='mandatory'>*</span>");
				$('#consultingDoctorAttending').removeClass("validate[required]");
				$('.md span').remove();
				}
				if(epitype!="" && update=="" && (epitype=="emg" || epitype=="ipd" || epitype=="dac" )){
					var jqxhr = $.post("ajaxAction.do?dispatch=searchExistedBed&patientId="+patId, {success: function (data){} })
					.done(function(responseText) { 
						if(responseText !="null" && responseText !="") {
							/* jQuery.blockUI( { 
									theme:     true, 
									title:    'Episode', 
									message:  'Bed '+responseText+ ' is Already Booked for this Patient so you can create multiple encounters to all except IP,Emg & Daycare patients', 
									timeout:   5000 
								}); */
							alert('Bed '+responseText+ ' is Already Booked for this Patient so you can create multiple encounters to all except IP,Emg & Daycare patients'); 
							document.getElementById("episodeType").value='';
							return false;	
							}
						});
				}
				disableMenuItems();
				if(epitype!="" && epitype!="emg" && update==""){
					 <%if(request.getParameter("type")== null){%>
					getRateTypeForEpisodeType('rateTypeIdEpisode',epitype);
					 <%}%>
				}
				//sagarpp
				if(document.getElementById("episodeType").value =="opd")
				{
					$("#patientType").show();
					$("#patientType1").show();
				}
				else if (document.getElementById("episodeType").value =="ipd")
				{
					$("#patientType").show();
					$("#patientType1").show();
					$("#patientType").show();
					$("#patientType1").show();
					$('#vegNon1').addClass('');
				}else if (document.getElementById("episodeType").value =="emg")
				{
				$('#vegNon1').addClass('');
				}else if (document.getElementById("episodeType").value =="dac")
				{
				$('#vegNon1').addClass('');
				}
				else
				{
					$("#patientType").hide();	
					$("#patientType1").hide();
					$('#vegNon1').removeClass('');
				}
				
				if((document.getElementById("episodeType").value == "opd")|| (document.getElementById("episodeType").value == "rtd")) {
					//alert(document.getElementById("previcousBtn").style.display		=	"table-row");
					document.getElementById("previcousBtn").style.display = "table-row";
					document.getElementById("resonForOTher").style.display	=	"table-row";
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
					document.getElementById("consultDocDeptId").style.display	=	"none";
					document.getElementById("visitTypes").style.display			=	"table-row";
					document.getElementById("bedValues").style.display			=	"none";
					document.getElementById("wardValues").style.display			=	"none";
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"table-row";
					document.getElementById("serviceHdrId").style.display		=	"none";
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
					document.getElementById("consultDocDeptIdAttending").style.display	=	"table-row";
					document.getElementById("speDocChangeTd").style.display	=	"table-row";
					document.getElementById("consultingDoctor").style.display	=	"table-row";
					document.getElementById('speMedChange').innerHTML		= 'Medical Discipline';
					document.getElementById('speDeptChange').innerHTML		= 'Medical Speciality';
					document.getElementById('speDocChange').innerHTML		= 'Consulting Doctor';
					if((document.getElementById("episodeType").value == "rtd")){
					   //document.getElementById("countforpractitioner").style.display	=	"none";
					}else{
					   //document.getElementById("countforpractitioner").style.display	=	"table-row";
					}
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display	=	"none";
					document.getElementById("rateTypeIdForDisp").style.display	=	"table-row";
					document.getElementById("otSchedule").style.display	=	"table-row";
					document.getElementById("unassigned").style.display	=	"table-row";
					getEpisodeValue();
				}else if((document.getElementById("episodeType").value == "ipd")) {
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
					document.getElementById("consultDocDeptId").style.display	=	"none";//ipd,daycare,emg
					document.getElementById("visitTypes").style.display			=	"none";
					document.getElementById("resonForOTher").style.display		=	"table-row";
					document.getElementById("bedValues").style.display			=	"table-row";
					document.getElementById("wardValues").style.display			=	"table-row";
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"table-row";
					document.getElementById("serviceHdrId").style.display		=	"none";
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
					document.getElementById("consultDocDeptIdAttending").style.display	=	"table-row";
					document.getElementById("speDocChangeTd").style.display	=	"table-row";
					document.getElementById("consultingDoctor").style.display	=	"table-row";
					document.getElementById('speMedChange').innerHTML		= 'Medical Discipline';
					document.getElementById('speDeptChange').innerHTML		= 'Medical Speciality';
					document.getElementById('speDocChange').innerHTML		= 'Consulting Doctor';
					//document.getElementById("countforpractitioner").style.display	=	"none";
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display	=	"none";
					document.getElementById("rateTypeIdForDisp").style.display	=	"none";
					document.getElementById("otSchedule").style.display	=	"table-row";
					document.getElementById("speDocChangeTd").style.display	=	"table-row";
					document.getElementById("consultingDoctor").style.display	=	"table-row";
					document.getElementById("unassigned").style.display	=	"none";
					document.getElementById("previouseConsultation").style.display			=	"none";
					
				}else if((document.getElementById("episodeType").value == "dac")) {
					document.getElementById("dayCareValues").style.display	=	"table-row";					
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
					document.getElementById("consultDocDeptId").style.display	=	"table-row";
					document.getElementById("visitTypes").style.display			=	"none";
					document.getElementById("resonForOTher").style.display		=	"table-row";
					document.getElementById("bedValues").style.display			=	"table-row";
					document.getElementById("wardValues").style.display			=	"table-row";
					document.getElementById("consultDocDeptIdAttending").style.display	=	"table-row";//for front end opd,daycare,emrg,ipd
					document.getElementById('speMedChange').innerHTML		= 'Medical Discipline';
					document.getElementById('speDeptChange').innerHTML		= 'Medical Speciality';
					document.getElementById('speDocChange').innerHTML		= 'Consulting Doctor';
					//document.getElementById("countforpractitioner").style.display	=	"none";
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"table-row";
					document.getElementById("serviceHdrId").style.display		=	"none";
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display	=	"none";
					document.getElementById("rateTypeIdForDisp").style.display	=	"none";
					document.getElementById("otSchedule").style.display	=	"table-row";
					document.getElementById("unassigned").style.display	=	"none";
					document.getElementById("previouseConsultation").style.display			=	"none";
					
				}else if(document.getElementById("episodeType").value == "emg") {
					document.getElementById("visitTypes").style.display			=	"none";
					document.getElementById("resonForOTher").style.display		=	"table-row";
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
					document.getElementById("bedValues").style.display			=	"table-row";
					document.getElementById("wardValues").style.display			=	"table-row";
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"table-row";
					document.getElementById("serviceHdrId").style.display		=	"none";
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
					document.getElementById("consultDocDeptId").style.display	=	"none";
					document.getElementById("consultDocDeptIdAttending").style.display	=	"table-row";
					document.getElementById("speDocChangeTd").style.display	=	"table-row";
					document.getElementById("consultingDoctor").style.display	=	"table-row";
					document.getElementById('speMedChange').innerHTML		= 'Medical Discipline';
					document.getElementById('speDeptChange').innerHTML		= 'Medical Speciality';
					document.getElementById('speDocChange').innerHTML		= 'Consulting Doctor';
					//document.getElementById("countforpractitioner").style.display	=	"none";
					document.getElementById("primatyTriageId").style.display	=	"table-row";
					document.getElementById("visitDetailsId").style.display		=	"table-row";
					document.getElementById("bedValues").style.display			=	"none";
					document.getElementById("wardValues").style.display			=	"none";
					document.getElementById("rateTypeIdForDisp").style.display	=	"none";
					document.getElementById("otSchedule").style.display	=	"table-row";
					document.getElementById("unassigned").style.display	=	"none";
					document.getElementById("fileLocationIdForDisp").style.display	=	"none";
					document.getElementById("fileReqLocationIdForDisp").style.display	=	"none";
					document.getElementById("fileLocationCheckHide").style.display	=	"none";document.getElementById("previouseConsultation").style.display			=	"table-row";
					document.getElementById("priorityzone1").disabled = true;
					document.getElementById("priorityzone2").disabled = true;
				}else if(document.getElementById("episodeType").value == "proc") {
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
					document.getElementById("consultDocDeptId").style.display	=	"none";
					document.getElementById("visitTypes").style.display			=	"none";
					document.getElementById("resonForOTher").style.display		=	"table-row";
					document.getElementById("bedValues").style.display			=	"none";
					document.getElementById("wardValues").style.display			=	"none";
					document.getElementById("proceduresRowId").style.display	=	"table-row";
					document.getElementById("procedureSerTowId").style.display	=	"table-row";
					document.getElementById("procedureSerTowId1").style.display	=	"table-row";
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"none";
					document.getElementById("serviceHdrId").style.display		=	"none";
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
					document.getElementById("consultDocDeptIdAttending").style.display	=	"none";
					//document.getElementById("countforpractitioner").style.display	=	"none";
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display	=	"none";
					document.getElementById("rateTypeIdForDisp").style.display	=	"table-row";
					document.getElementById("otSchedule").style.display	=	"table-row";
					document.getElementById("unassigned").style.display	=	"none";
					document.getElementById("fileLocationIdForDisp").style.display	=	"none";
					document.getElementById("fileReqLocationIdForDisp").style.display	=	"none";
					document.getElementById("fileLocationCheckHide").style.display	=	"none";document.getElementById("previouseConsultation").style.display			=	"table-row";
				}else if(document.getElementById("episodeType").value == "diag") {
					if(document.getElementById("patCatogory").value =="External"){
					document.getElementById("changeType").disabled = true;
					}
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
					document.getElementById("consultDocDeptId").style.display	=	"none";
					document.getElementById("visitTypes").style.display			=	"none";
					document.getElementById("resonForOTher").style.display		=	"table-row";
					document.getElementById("bedValues").style.display			=	"none";
					document.getElementById("wardValues").style.display			=	"none";
					document.getElementById("serviceHideIpd").style.display		=	"table-row";
					document.getElementById("serviceHdrId1").style.display		=	"table-row";
					document.getElementById("serviceHdrId").style.display		=	"table-row";
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
					document.getElementById("consultDocDeptIdAttending").style.display	="table-row";
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display	=	"none";
					document.getElementById("rateTypeIdForDisp").style.display	=	"table-row";
					document.getElementById("otSchedule").style.display	=	"table-row";
					document.getElementById("unassigned").style.display	=	"none";
					document.getElementById("speDocChangeTd").style.display	=	"table-row";
					document.getElementById("consultingDoctor").style.display	=	"table-row";
					document.getElementById("previouseConsultation").style.display			=	"table-row";
				}else if(document.getElementById("episodeType").value == "hlck") {
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
					document.getElementById("consultDocDeptId").style.display	=	"none";
					document.getElementById("visitTypes").style.display			=	"none";
					document.getElementById("resonForOTher").style.display		=	"table-row";
					document.getElementById("bedValues").style.display			=	"none";
					document.getElementById("wardValues").style.display			=	"none";
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"none";
					document.getElementById("serviceHdrId").style.display		=	"none";
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					document.getElementById("healthCheckServiceId").style.display	=	"table-row";
					document.getElementById("healthCheckRowId1").style.display	=	"table-row";
					document.getElementById("healthCheckRowId").style.display	=	"table-row";
					document.getElementById("consultDocDeptIdAttending").style.display	=	"none";
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display	=	"none";
					document.getElementById("rateTypeIdForDisp").style.display	=	"table-row";
					document.getElementById("otSchedule").style.display	=	"table-row";
					document.getElementById("unassigned").style.display	=	"none";
					//document.getElementById("countforpractitioner").style.display	=	"none";
					document.getElementById("fileLocationIdForDisp").style.display	=	"none";
					document.getElementById("fileReqLocationIdForDisp").style.display	=	"none";
					document.getElementById("fileLocationCheckHide").style.display	=	"none";document.getElementById("previouseConsultation").style.display			=	"table-row";
				}else if((document.getElementById("episodeType").value == "tc")) {
					document.getElementById("campLocationIdForDisp").style.display		=	"table-row";
					document.getElementById("previcousBtn").style.display = "table-row";
					document.getElementById("resonForOTher").style.display	=	"table-row";
					document.getElementById("consultingDoctor").style.display	=	"table-row";
					document.getElementById("payerPlanAddButtonId").style.display	=	"table-row";
					document.getElementById("consultDocDeptId").style.display	=	"none";
					document.getElementById("speDocChangeTd").style.display	=	"table-row";
					document.getElementById("visitTypes").style.display			=	"table-row";
					document.getElementById("bedValues").style.display			=	"none";
					document.getElementById("wardValues").style.display			=	"none";
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"table-row";
					document.getElementById("serviceHdrId").style.display		=	"none";
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
					document.getElementById("consultDocDeptIdAttending").style.display	=	"table-row";
						document.getElementById('speMedChange').innerHTML		= 'Medical Discipline';
					document.getElementById('speDeptChange').innerHTML		= 'Medical Speciality';
					document.getElementById('speDocChange').innerHTML		= 'Consulting Doctor';
					if((document.getElementById("episodeType").value == "rtd")){
					   //document.getElementById("countforpractitioner").style.display	=	"none";
					}else{
					   //document.getElementById("countforpractitioner").style.display	=	"table-row";
					}
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display	=	"none";
					document.getElementById("rateTypeIdForDisp").style.display	=	"table-row";
					document.getElementById("otSchedule").style.display	=	"table-row";
					document.getElementById("unassigned").style.display	=	"table-row";
					getEpisodeValue();
				} else {
					document.getElementById("payerPlanAddButtonId").style.display	=	"none";
					document.getElementById("bedValues").style.display			=	"none";
					document.getElementById("wardValues").style.display			=	"none";
					document.getElementById("visitTypes").style.display			=	"none";
					document.getElementById("resonForOTher").style.display		=	"none";
					document.getElementById("serviceHideIpd").style.display		=	"none";
					document.getElementById("serviceHdrId1").style.display		=	"none";
					document.getElementById("serviceHdrId").style.display		=	"none";
					document.getElementById("proceduresRowId").style.display	=	"none";
					document.getElementById("procedureSerTowId").style.display	=	"none";
					document.getElementById("procedureSerTowId1").style.display	=	"none";
					document.getElementById("healthCheckServiceId").style.display	=	"none";
					document.getElementById("healthCheckRowId1").style.display	=	"none";
					document.getElementById("healthCheckRowId").style.display	=	"none";
					document.getElementById("consultingDoctor").style.display	=	"none";
					document.getElementById("speDocChangeTd").style.display	=	"none";
					document.getElementById("consultDocDeptId").style.display	=	"none";
					//document.getElementById("countforpractitioner").style.display	=	"none";
					document.getElementById("primatyTriageId").style.display	=	"none";
					document.getElementById("visitDetailsId").style.display		=	"none";
					document.getElementById("rateTypeIdForDisp").style.display	=	"none";
					document.getElementById("otSchedule").style.display	=	"none";
					document.getElementById("unassigned").style.display	=	"none";
					document.getElementById("fileLocationIdForDisp").style.display	=	"none";
					document.getElementById("fileReqLocationIdForDisp").style.display	=	"none";
					document.getElementById("fileLocationCheckHide").style.display	=	"none";
				}
				if(document.getElementById('patientId')!=null && document.getElementById("episodeType").value == "diag"){
							var jqxhr = $.post("ajaxAction.do?dispatch=getEpisodeStatus&patientId="+document.getElementById("patientId").value,$("#saveForm").serialize(), {type: "data",success: function (data) {	}	})
											.done(function(responseText) { 
												if(responseText!="null"){
													alert(responseText);
													document.getElementById("changeType").disabled = false;
													$( "#changeType" ).click();
												}
											})
											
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
					return false;
				}
				
				return true;
			}
			
			function checkPayerCheckBox(iteration,flag){
				var a=document.getElementById('payerTblLength').value;
				var b;
				if(document.getElementById('episodePayerPlan'+iteration).value != ""){
					alert('You Cannt Change Active Payer');
					if(document.getElementById('payerCheck'+iteration).checked){
						document.getElementById('payerCheck'+iteration).checked=false
					}else{
						document.getElementById('payerCheck'+iteration).checked=true
					}
					return false;
				} else {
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
			function updateTextNodeValue(elementId, newValue) {
			    var element = document.getElementById(elementId); // Get the parent element
			    if (element && element.textNode) {
			        element.textNode.nodeValue = newValue; // Update textNode value
			    } else if (element && element.firstChild) {
			        // Fallback: Locate textNode dynamically
			        element.firstChild.nodeValue = newValue;
			    }
			}
			function addPayerRows(val,val1) {
				//alert(val);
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
				var cell0 = row.insertCell(0);
					var el0=document.createElement("div");
					el0.type 		= 	'hidden';
					el0.id="sno"+iteration;
					el0.name="sno"+iteration;
					var textNode = document.createTextNode(iteration);
					el0.appendChild(textNode);
					cell0.appendChild(el0);
					el0.textNode = textNode;
				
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
				el1.onchange	=	function (){getPayerPlan(this.value,'payerPlan'+iteration),policyDisable(iteration);};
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
				el2.onchange	=	function (){setTarrif(iteration)};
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
				el2a.onchange	=	function (){getTarrif(iteration)};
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
				
				var cell6 		= 	row.insertCell(11);
				var el6 		= 	document.createElement('input');
				el6.type 		= 	'text';
				el6.name 		= 	'creditLimit' + iteration;
				el6.id 			= 	'creditLimit' + iteration;
				//el6.value		=   1000000;
				el6.maxlength	=	7;
				el6.setAttribute('class','input_field_medium validate[custom[amount],maxSize[9]]');
				cell6.appendChild(el6);
				//alert("test");
				var cell7 = row.insertCell(12);
				var el7= document.createElement('img');
				el7.name = 'del' + iteration;
				el7.id = 'del' + iteration;
				el7.src="images/delete.png";
				if(val1=='update'){
				cell7.appendChild(el7);
				}else{
				el7.onclick = function(event){deleteRecordFromTablep(iteration)};
				cell7.appendChild(el7);
				}
				var cell8 		= 	row.insertCell(13);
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
				function deleteRecordFromTablep(event) {
                var index= event;
				console.log("index---"+index);
				var ind=parseInt(index);
				//console.log("ind---"+ind);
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
								var length=document.getElementById('payerTbl').rows.length-1;
								document.getElementById("payerTbl").deleteRow(index);
								//console.log("len---"+length);
								//console.log("index---"+index);
								for(var i=index+1;i<=length;i++) {
									(function(i) {
										var j	=	i-1;
												document.getElementById('customerGroup'+i).id		=	'customerGroup' + j;
												document.getElementById('customerGroup'+j).name	    =	'customerGroup' + j;
												document.getElementById('customerGroup' + j).onchange 	= 	function() {getPayerPlan(this.value,'payerPlan'+j),policyDisable(j)};
												
												document.getElementById('payerPlan'+i).id			=	'payerPlan' + j;
												document.getElementById('payerPlan'+j).name		    =	'payerPlan' + j;
												document.getElementById('payerPlan' + j).onchange 	= 	function() {setTarrif(j)};
												document.getElementById('payerCheck'+i).id				=	'payerCheck' + j;
												document.getElementById('payerCheck'+j).name				=	'payerCheck['+j+']';
												document.getElementById('payerCheck' + j).onclick 	= 	function() {checkPayerCheckBox(j,this.value)};
												document.getElementById('insuranceComp' + i).id			=	'insuranceComp' + j;
												document.getElementById('insuranceComp' + j).name		=	'insuranceComp' + j;
												document.getElementById('insuranceComp' + j).onchange 	= 	function() {getTarrif(j)};
												document.getElementById('payerTarrif'+i).id		=	'payerTarrif' + j;
												document.getElementById('payerTarrif'+j).name	    =	'payerTarrif' + j;
												document.getElementById('policyNo'+i).id		=	'policyNo' + j;
												document.getElementById('policyNo'+j).name	    =	'policyNo' + j;
												document.getElementById('primaryInsurer'+i).id		=	'primaryInsurer' + j;
												document.getElementById('primaryInsurer'+j).name	    =	'primaryInsurer' + j;
												document.getElementById('validUpto'+i).id		=	'validUpto' + j;
												document.getElementById('validUpto'+j).name	    =	'validUpto' + j;
												document.getElementById('rank'+i).id		=	'rank' + j;
												document.getElementById('rank'+j).name	    =	'rank' + j;
												document.getElementById('alNo'+i).id		=	'alNo' + j;
												document.getElementById('alNo'+j).name	    =	'alNo' + j;
												document.getElementById('creditLimit'+i).id		=	'creditLimit' + j;
												document.getElementById('creditLimit'+j).name	    =	'creditLimit' + j;
												document.getElementById('insurancerela' + i).id				=	'insurancerela' + j;
												document.getElementById('insurancerela' + j).name				=	'insurancerela' + j;
												document.getElementById('episodePayerPlan' + i).id				=	'episodePayerPlan' + j;
												document.getElementById('episodePayerPlan' + j).name				=	'episodePayerPlan' + j;
												document.getElementById('sno' + i).id				=	'sno' + j;
												document.getElementById('sno' + j).name				=	'sno' + j;
												document.getElementById('sno' + j).innerHTML 		=	j;
												document.getElementById('del' + i).id				=	'del' + j;
												document.getElementById('del' + j).name				=	'del' + j;
												document.getElementById('del' + j).onclick			=	function(event){deleteRecordFromTablep(j)};
											//	reArangeId(j+1);
												dynCalendar(j+1);
											}(i));
										
								}
								document.getElementById('payerTblLength').value				=	length-1;
								if(document.getElementById('payerTblLength').value == 0) {
									document.getElementById("payerTbl").style.display ="none";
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
function displayComments(){<%		if(request.getAttribute("episodeDetails")!=null){
					EpisodeDetailsTbl e		=	(EpisodeDetailsTbl)request.getAttribute("episodeDetails");
					Long empIdd	=	0L;
					if(e.getEmpDetailsTbl()!=null && e.getEmpDetailsTbl().getEmployeeId()!=null && !e.getEmpDetailsTbl().getEmployeeId().equals("")){
						empIdd	=	Long.parseLong(e.getEmpDetailsTbl().getEmployeeId().toString());
					}%>if(document.getElementById('medicalDiscipline').value!='<%=e.getMasterMedicalDisciplineTbl().getMedicalDisciplineId()%>' || document.getElementById('consultingDoctor').value!='<%=empIdd%>'){document.getElementById('commentRow').style.display='table-row';}else{document.getElementById('commentRow').style.display='none';}<%		}	%>}
			function getDeptList(val){
				document.getElementById('medicalSpeciality').value="";
				document.getElementById('consultingDoctor').value="";
				getDepartmentListFromMedicalDiscipline(val,'medicalSpeciality');
			}
			function changeDepartmentSelection(val){
				getMasterTableIdsAndNamesForDeptAndMedDescId(val,'consultingDoctor');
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
				if(document.getElementById('customerGroup'+iteration).value == 'Z010') {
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
				} else {
					document.getElementById('policyNo'+iteration).style.display			=	"inline";
					document.getElementById('policyNo'+iteration).value					=	"";
					document.getElementById('primaryInsurer'+iteration).value			=	"";
					document.getElementById('validUpto'+iteration).value				=	"";
					document.getElementById('primaryInsurer'+iteration).style.display	=	"inline";
					document.getElementById('validUpto'+iteration).style.display		=	"inline";
					document.getElementById('creditLimit'+iteration).style.display		=	"inline";
					document.getElementById('rank'+iteration).value						=	'';
					document.getElementById('alNo'+iteration).value						=	'';
					//document.getElementById('rank'+iteration).readOnly					=	true;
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
				getServicePrice(str,payer,payerTarrif,payerGrp,'','',episodeRateType,interPatientCategory);//sudha
			}
			function previouseConsultation1() {var patientId			=	document.getElementById("patientId").value;window.open('previouseConsultation.jsp?patientId='+patientId+'','','width=458,height=444,left=850,top=100,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');}
			//added by sagar for opd fees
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
			checkcount();
			var patientid=document.getElementById('patientId').value;
			//var migreate		=	document.getElementById('episodeTestId').value;
				var episodeType		=	document.getElementById('episodeType').value;
			
				var episodeId 		= 	document.getElementById('episodeId').value;
				var str				=	document.getElementById('consultingDoctor').value;
				var payerLen		=	document.getElementById('payerTblLength').value;
				//var payer			=	document.getElementById('payerPlan'+payerLen).value;
				var episodeRateType	=	document.getElementById('rateTypeIdEpisode').value;
				//var payerGrp		=	document.getElementById('customerGroup'+payerLen).value;
				var patientId		=	document.getElementById("patientId").value;
				var deptDocId		=	document.getElementById("medicalSpeciality").value;
				var interPatCat		=	document.getElementById('interPatientCategory').value;
				var deptDocId		=	document.getElementById("medicalSpeciality").value;
				var medDispId		=	0;
				medDispId=document.getElementById("medicalDiscipline").value;
				var patCatogory = document.getElementById("patCatogory").value;
				var payer		=	"";
				var payerGrp	=	"";
				var payerTarrif =	"";
				var migrated=document.getElementById('isMigreated').value
				var visitid =document.getElementById('visitId').value
				var zerofee			=	document.getElementById('visitId').value;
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
						message:  'Please Select Practitioner ', 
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
				if((episodeType=='opd')|| (episodeType=='rtd')|| (episodeType=='tc')){
					getDoctorServicePriceFromPayerMedicalDisp(payerGrp,payer,payerTarrif,str,episodeRateType,patientId,episodeId,deptDocId,interPatCat,medDispId,patCatogory);//sudha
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
				} /* else if(document.getElementById('serviceItemID'+iteration).value=="DROP000021"){// doctor fee (Add By Anilkumar)
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Doctor fee can not be cancelled', 
						timeout:   2000 
					});
					document.getElementById('txtRow1'+iteration).checked=true;
				} */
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
					  // alert("--in-----");
						document.getElementById('txtRow1'+iteration).checked=false;
						$('#reasonForCancelSer'+iteration).addClass('validate[required,maxSize[100]]');
					}else{
						//alert("--out-----");
						document.getElementById('txtRow1'+iteration).checked=true;
						$('#reasonForCancelSer'+iteration).removeClass('validate[required,maxSize[100]]');
					}
				}
                //Added checkbox condition for services by srikar
                    var tot= new Number(0); 
                    var length=document.saveForm.serviceTblLength.value;
                  //alert(length +"--"+document.saveForm.serviceTblLength.value);
				for(var i=1;i<=parseInt(length);i++){
                 //alert(document.getElementById('txtRow1'+i).checked = true);
                    if(document.getElementById('txtRow1'+i).checked == true){
					if(document.getElementById("serviceQuantity"+i).value!='' && document.getElementById('servicePrice'+i).value!=''){
						document.getElementById('netPrice'+i).innerHTML=(document.getElementById("serviceQuantity"+i).value*document.getElementById('servicePrice'+i).value);
						tot = tot+(document.getElementById("serviceQuantity"+i).value*document.getElementById('servicePrice'+i).value);
					}
				}}
				$('#grandTotal').val(tot.toFixed(2));//End here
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
			function addServiceRows(result) {
				//alert("***"+result);
				var items		=	result.split("#");
				var serTab			=	document.getElementById('serviceTblLength').value;

				var str = items[4];
				var docFee = items[1];
				//alert("deptid"+items[0]);
			var flag=true;

				if(serTab !="" && items[0]!='41'){
					for(var i=1;i<=serTab;i++){
						if(str == document.getElementById('serviceItemID'+i).value){
							alert("Service Already Added");
							flag=false;
							//return false;
						}
					}
                }


				if(serTab!=""){
					for(var i=1;i<=parseInt(serTab);i++){
						if(document.getElementById('serviceItemID'+i).value==items[4] && items[4] == 'DROP000021'){
						//alert("serv11"+items[4]);
							if(items[3]==""){
								document.getElementById('deptDesc'+i).innerHTML=$("#deptIdAttending option:selected").text();
							}else{
								document.getElementById('deptDesc'+i).innerHTML=items[3];
							}
							document.getElementById('serviceDepartmentID'+i).value=items[2];
							
							document.getElementById('servicePrice' + i).value = items[7];
							
							if (document.getElementById("patCatogory").value == 'Others') {
									document.getElementById('servicePriceVal'+i).innerHTML=parseFloat(items[7]).toFixed(2);
									document.getElementById('netPrice' + i).innerHTML = parseFloat(items[7]).toFixed(2);
							} else {
									document.getElementById('servicePriceVal'+i).innerHTML= "0.00";
									document.getElementById('netPrice' + i).innerHTML = "0.00";
							}
							
							document.getElementById('doctorIdForSer'+i).value=items[8];
							document.getElementById('payerLineID'+i).value=items[9];
							if(document.getElementById('fullDoctorFee'+i)!=null)
								document.getElementById('fullDoctorFee'+i).value=items[18];
							flag=false;
							resetServiceValue();
						}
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
					//el1.onClick  = function(){datRe(this.value)}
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
								url: "episodeAction.do?dispatch=getTestDetails&materialId="+items[4],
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
					//aded by sagar 
					var cell5 		= 	row.insertCell(5);
				
					var el5=document.createElement("div");
					el5.id="servicePriceVal"+iteration;
					el5.name="servicePriceVal"+iteration;
					if(document.getElementById("DynamicserviceId").value=="0"){
						var textNode = document.createTextNode(items[7]);
						el5.appendChild(textNode);
					}
					cell5.appendChild(el5);
					
					var el51 		= 	document.createElement('input');
					el51.type 		= 	'hidden';
					if(document.getElementById("DynamicserviceId").value=="1"){
						//alert("IN");
						el51.className	=	'input_field_text';
						el51.type		=	'text';
						//start by srikar (showing alert like "Numbers Only")
						el51.className	=	"input_field_medium validate[optional,custom[amount],maxSize[8]]";
						//End here 
						el51.onblur	=	function(){getNetPrice(document.saveForm.serviceTblLength.value)}
					}
					el51.name 		= 	'servicePrice' + iteration;
					el51.id 		= 	'servicePrice' + iteration;
					el51.value		=	items[7];
					cell5.appendChild(el51);
					
					
					var cell6 		= 	row.insertCell(6);
					var el6		 	= 	document.createElement('input');
					el6.className	=	'input_field_text';
					el6.type		=	'text';
					el6.setAttribute('class', 'input_field_text validate[optional,custom[amount]]');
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
					var textNode = document.createTextNode(netPrice.toFixed(2));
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
					var bedId 		= 	document.createElement('input') ;
					bedId.type		=	'hidden';
					bedId.name		=	'hBedId'+iteration;
					bedId.id		=	'hBedId'+iteration;
					if(result !="" && items[4]=="BEDC000001"){
						bedId.value		=	items[18];
					}else{
						bedId.value = "";
					}
					cell16.appendChild(bedId);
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
						if(document.getElementById("episodeType").value == "diag"){}else{
						var a	=	document.getElementById('serviceTblLength').value;var b;
						for(b=1; b<=a;b++) {
							if(document.getElementById('txtRow1'+b).checked == true) {document.getElementById('txtRow1'+b).disabled = true;}
						}
					}
			 	}
			 		<%}%>
					$("#saveForm").validationEngine();
				}
				
			}	
			
			//sagar1
			function addServiceRows1(result) {
				//alert("addServiceRows1");
				//alert("addServiceRows1===="+result);
				var items		=	result.split("#");
				result
				var serTab			=	document.getElementById('serviceTblLength').value;
				//alert("123"+serTab);
				var flag=true;
				if(serTab!=""){
					//alert("1");
					for(var i=1;i<=parseInt(serTab);i++){
						//alert("2"+parseInt(serTab));
						if(document.getElementById('serviceItemID'+i).value==items[4] && items[4] =='DROP000022'){
							//alert("hiiisagar");
/* 							if(items[3]==""){
								document.getElementById('deptDesc'+i).innerHTML=$("#deptIdAttending option:selected").text();
							}else{
								document.getElementById('deptDesc'+i).innerHTML=items[3];
							} */
							//document.getElementById('serviceDepartmentID'+i).value=items[2];
							document.getElementById('servicePriceVal'+i).innerHTML=items[7];
							document.getElementById('servicePrice'+i).value=items[7];
							document.getElementById('netPrice'+i).innerHTML=items[7];
							document.getElementById('doctorIdForSer'+i).value=items[8];
							document.getElementById('payerLineID'+i).value=items[9];
							if(result !="" && items[4]=="DROP000022"){
							document.getElementById('fullDoctorFee'+i).value=items[18];
							}
							flag=false;
							resetServiceValue();
						}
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
					if(result !="" && items[4]=="DROP000022"){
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
					if(items[4] == 'DROP000022'){
						/*if(deptDesc==""){
							deptDesc=$("#deptIdAttending option:selected").text();
						}*/
					}		
					var textNode = document.createTextNode(deptDesc);
					el3.appendChild(textNode);
					cell3.appendChild(el3);
					
					var el31 		= 	document.createElement('input') ;
					el31.type		=	'hidden';
					el31.name		=	'serviceDepartmentID'+iteration;
					el31.id			=	'serviceDepartmentID'+iteration;
					var depId="";
					/*if(items[2] != ''){
						depId=items[2];
					}else{
						depId=document.getElementById('deptIdAttending').value;
					}*/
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
								url: "episodeAction.do?dispatch=getTestDetails&materialId="+items[4],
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
					if(result !="" && items[4]=="DROP000022"){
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
					
					
					$("#saveForm").validationEngine();
				}
				
			}
			//sagar2
				
			function openServices(path)	{
				var url			=	'serviceList.do?serID='+path;
				window.open(url,'444','height=250, width=500');
			}
									
			function checkPatient(target) {
				var patientId			=	document.getElementById("patientId").value;
				var deptIdAtt				=	document.getElementById("medicalSpeciality").value;
				var consultingDoctorAtt	=	document.getElementById("consultingDoctor").value;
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
			
			
						
			function validations(target) {
				
				var serviceTableVal		=	document.saveForm.serviceTblLength.value;
				//var pharmacyTableVal	=	document.saveForm.pharmacyTblLength.value;
				var healthCheckTableVal	=	document.saveForm.healthCheckServiceTblLength.value;
				var procedureTableVal	=	document.saveForm.procedureServiceTblLength.value;
				var payerPlanTableVal	=	document.saveForm.payerTblLength.value;
				var episodeType			=	document.getElementById('episodeType').value;
				var remarks				= encodeURI(remarksInput);
				if(document.getElementById("patientId").value == "" || document.getElementById("patientId").value == 0) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Enter Patient ID', 
						timeout:   2000 
					});
					return false;
				} if(document.getElementById('episodeType').value == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Select Episode Type', 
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
					var dite = document.getElementsByName("vegNonType").value;
					if(dite == ""&& episodeType=='ipd') {
					
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Select vegNonType Plan', 
						timeout:   2000 
					});
					document.getElementsByName("vegNonType").focus();
					return false;
				}/* if((serviceTableVal == "" || serviceTableVal == "0") && (pharmacyTableVal == "0" || pharmacyTableVal == "") && document.getElementById("payerPlan1").value !="ipd" ) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'At least one service to be ordered!', 
						timeout:   2000 
					});
					return false;
				} if(document.getElementById("payerCheck1").checked == false) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Select atleast One Payer Plan', 
						timeout:   2000 
					});
					return false;
				}*/ if((document.getElementById('episodeType').value != "emg") &&(document.getElementById('episodeType').value != "opd") && (document.getElementById('episodeType').value != "diag") && (document.getElementById('episodeType').value != "rtd") && (document.getElementById('episodeType').value != "hlck") && (document.getElementById('episodeType').value != "tc") && (document.getElementById('episodeType').value != "proc") &&  (document.getElementById('bedNumber').value == "" || document.getElementById('wardNumber').value == "")) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Bed Booking is necessary !', 
						timeout:   2000 
					});
					return false;
				} if(document.getElementById('episodeType').value == "emg") {
				/*	if(document.getElementById('triageDate').value == "") {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'Triage Date required', 
							timeout:   2000 
						});
						return false;
					} if(document.getElementById('triageFromHour').value == "" && document.getElementById('triageFromMin').value == "") {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'Triage Time required', 
							timeout:   2000 
						});
						return false;
					} if(!datecheck()) {
						return false;
					}	*/
				}
				//	Payer Table
				
				//payerPlanTableVal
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
								} /*if(document.getElementById('policyNo'+b).value == "") {
									jQuery.blockUI( { 
										theme:     true, 
										title:    'Episode', 
										message:  'Please Enter Policy Number', 
										timeout:   2000 
									});
									return false;
								}*/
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
	<%if(request.getAttribute("buttonText") == null) {	%>		
	var checkbox = document.getElementById("txtRow11");
		if(document.getElementById("episodeType").value == "diag"){
	if (checkbox.checked) {
    } else {
       jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'At least One Service is Mandatory !', 
							timeout:   2000 
						});
						return false;
    }
	}
		<%}%>
		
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
				if((document.getElementById('episodeType').value == "proc") && (procedureTableVal=="" || procedureTableVal==0)) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'At least One Service is Mandatory !', 
						timeout:   2000 
					});
					return false;
				}
				//changes done for canceling the health checkup 
				/* if((document.getElementById('episodeType').value == "hlck") && (healthCheckTableVal=="" || healthCheckTableVal==0)) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'At least One Service is Mandatory !', 
						timeout:   2000 
					});
					return false;
				} */
				// Service Table			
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
				if(document.getElementById('episodeType').value !="" && document.getElementById('episodeType').value == "diag"){
                   var serTab			=	document.getElementById('serviceTblLength').value;
					var flag=true;
                     var tblRowsCount =0 ;
					if(serTab !=""){
						for(var i=1;i<=serTab;i++){
                          if(document.getElementById('txtRow1'+i).checked == false) {
                                tblRowsCount++;
                          }
						}
					}
					/* if( parseInt(serTab) == parseInt(tblRowsCount)){
						//alert("=========="+parseInt(serTab));
						//alert("=========="+parseInt(tblRowsCount));
						jQuery.blockUI( { 
								theme:     true, 
								title:    'Episode', 
								message:  'Please Check atleast One Service', 
								timeout:   3000 
							});
							return false;
					} */
				}
				if(document.getElementById('episodeType').value !="" && document.getElementById('episodeType').value == "hlck"){
					var a	=	document.getElementById('healthCheckServiceTblLength').value;
					var b;
					var flag	=	0;
					var flag1	=	0;
					if(document.getElementById('episodeId').value==""){
						for(b=1;b<=a;b++){
							if(document.getElementById('htxtRow1'+b).checked) {
								if(document.getElementById('hserviceItemID'+b).value=="DROP000021"){
									flag1	=1;
									if(document.getElementById('hprimaryConsult'+b).checked) {
										flag	=	1;
										break;
									}
								}
								
							}
						}
						if(flag==0 && flag1==1){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Episode', 
								message:  'Please Check Primary Doctor', 
								timeout:   3000 
							});
							return false;
						}
					}
					var hlLength	=	document.getElementById('healthCheckServiceTblLength').value;
					var hlFlag	=	0;
					if(hlLength !=""){
						for(var i=1;i<=hlLength;i++){
							if(document.getElementById('htxtRow1'+i).checked) {
							 hlFlag	=	1;
							 break;
							}
						}
						//comment for health check cancel
						/* if(hlFlag==0){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Episode', 
								message:  'At least One Service is Mandatory !', 
								timeout:   3000 
							});
							return false;
						} */
					}
				}
				if(document.getElementById('episodeType').value == "proc") {
					var ppLength	=	document.getElementById('procedureServiceTblLength').value;
					var ppFlag	=	0;
					if(ppLength !=""){
						for(var i=1;i<=ppLength;i++){
							if(document.getElementById('ptxtRow1'+i).checked) {
							 ppFlag	=	1;
							 break;
							}
						}
						if(ppFlag==0){
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Episode', 
								message:  'At least One Service is Mandatory !', 
								timeout:   3000 
							});
							return false;
						}
					}
				}
				
				
				set(target);
				var formStatus = $('#saveForm').validationEngine('validate');
				if(!formStatus) {
					return false;
				}
				return true;
				/* if(formStatus) {
				document.saveForm.submit();
			} */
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
			var buttonvalue="";
			function loadValues() {
				if (document.getElementById("patientId").value.startsWith("TMPB")) {
					$("#episodeType option[value='diag']").attr("selected", "selected");
						document.getElementById("changeType").disabled = true;
					}
				var total=new Number(0);
				document.getElementById("checkme").style.display	=	"none";
				document.getElementById("checkme1").style.display	=	"none";
				document.getElementById("patientType").style.display	=	"none";
				document.getElementById("patientType1").style.display	=	"none";
				episodeFields(document.getElementById("episodeType").value,'');
			<% 	if(request.getAttribute("formBean") != null) {
					form 			=	(EpisodeDetailsTbl) request.getAttribute("formBean"); %>
					  
					   <%if(form.getGpReferral()!=null && !form.getGpReferral().equals("")){%>
						document.getElementById("gpReferal").value		=	'<%=form.getGpReferral()%>';
					<%}if(form.getOtherReferral()!=null && !form.getOtherReferral().equals("")){%>
						document.getElementById("otherReferal").value		=	'<%=form.getOtherReferral()%>';	
					<%}if(form.getIdentificationMark()!=null && !form.getIdentificationMark().equals("")){%>
						document.getElementById("identificationMark").value		=	'<%=form.getIdentificationMark()%>';	
					<%}if(form.getBuddyName()!=null && !form.getBuddyName().equals("")){%>
						document.getElementById("buddyName").value		=	'<%=form.getBuddyName()%>';	
					<%}if(form.getDayCareType()!=null && !form.getDayCareType().equals("")){%>
						document.getElementById("dayCareHeading").value		=	'<%=form.getDayCareType()%>';	
					<%}if(form.getPaymentMode()!=null && !form.getPaymentMode().equals("")){%>
						document.getElementById("paymentModeId").value		=	'<%=form.getPaymentMode()%>';	
					<%} if(form.getPatientDetailsTbl() != null) { %>
							document.getElementById("patientId").value		=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("genBy").value		=	'<%=form.getGeneratedBy()%>';
							document.getElementById("genDate").value		=	'<%=sdf1.format(form.getGeneratedDate())%>';
							document.getElementById("genTime").value		=	'<%=sdf.format(form.getGeneratedTime())%>';
						
					<%		String fullName	=	"";
							fullName = util.getPatientFullName1(form.getPatientDetailsTbl());
							%>
							document.getElementById("patientName").value	=	'<%=fullName%>';
					<%		if(form.getPatientDetailsTbl().getMasterPatientSourceTbl()!=null){ %>
								document.getElementById("patientSourceName").value		=	'<%=form.getPatientDetailsTbl().getMasterPatientSourceTbl().getPatientSourceDesc()%>';
					<%		}if(form.getPatientDetailsTbl().getMasterInterPatCategoryTbl()!=null){ %>
								document.getElementById("interPatientCategory").value		=	'<%=form.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer()%>';
					<%		}else{%>
								document.getElementById("interPatientCategory").value		=	0.00;
					<%		}if(form.getPatientDetailsTbl().getMasterPatientcategoryTbl()!=null){ %>
								document.getElementById("patCatogory").value		=	'<%=form.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()%>';
								if(document.getElementById("patCatogory").value== 'External'){
									  document.getElementById("changeType").disabled = true;
									}else{
									 document.getElementById("changeType").disabled = false;
									}
					<%		}else{%>
								document.getElementById("patCatogory").value		=	'';
               
					<%		}if(form.getPatientDetailsTbl().getPatientCategoryDesc()!=null){ %>
								document.getElementById("patDetails").value		=	'<%=form.getPatientDetailsTbl().getPatientCategoryDesc()%>';
                                 
					<%		}else{%>
								document.getElementById("patDetails").value		=	'';
					<%		} if(form.getRefDoctor() != null && !form.getRefDoctor().equals("")) { 	%>
							  document.getElementById("refDoctorNotAuto").value		=	'<%=form.getRefDoctor()%>';
					<%		}else{%>
								document.getElementById("refDoctorNotAuto").value		=	'<%=form.getRefHospital()%>';
					<%		}
						} if(form.getMasterReferralSourceTbl() != null) { %>
							document.getElementById("referrelSourceId").value		=	'<%=form.getMasterReferralSourceTbl().getReferralSourceId()%>';
							refSource('<%=form.getMasterReferralSourceTbl().getReferralSourceId()%>');
					<%	 }if(form.getIsVip()!=null && form.getIsVip()==(byte)1){ %>
								document.getElementById("isVip1").click();
					<%	 }else{ %>
								document.getElementById("isVip2").click();
					<%	}if(form.getPhotoIdCard() != null) {
							byte[] patIdCardImage;
							patIdCardImage=Base64.encodeBase64(form.getPhotoIdCard());%>
							document.getElementById('imagePath').style.display='block';
							createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
					 <%	}if(form.getIsVegetarian()!=null && form.getIsVegetarian().equals("1")){ %>
							document.getElementById("vegNon1").click();
					<%	}else if(form.getIsVegetarian()!=null && form.getIsVegetarian().equals("0")){ %>
							document.getElementById("vegNon2").click();
					<%	}else if(form.getIsVegetarian()!=null && form.getIsVegetarian().equals("3")){ %>
							document.getElementById("vegNon3").click();
					<%	}else { %>
								//document.getElementById("vegNon3").click();
					<%	} %>
			     /* if(form.getOnlineRegCheck()!=null && form.getOnlineRegCheck().equals("O")){ */
			           //  	document.getElementById("online1").checked        = true;		           
			          //  document.getElementById("online2").disabled       = true;
					//	document.getElementById("InstAptCharge").disabled = true;
          	/*}else if(form.getOnlineRegCheck()!=null && form.getOnlineRegCheck().equals("I")){ */
			            //console.log("------else if---");
		              // 	document.getElementById("InstAptCharge").checked  = true;
			         //   document.getElementById("online1").disabled       = true;
			          //  document.getElementById("online2").disabled       = true;
           	/*}else{*/ 
                         //console.log("----else---");
			           //  document.getElementById("online2").checked        = true;
			            // document.getElementById("online1").disabled       = true;
						// document.getElementById("InstAptCharge").disabled = true;
            <%		/*}*/
			        if(form.getUnassignedPractitioner()!= null && (byte)form.getUnassignedPractitioner()==1){  %>
						document.getElementById("unassignedPrctitioner").checked=true;
						unassignedHide();
			<%		}if(form.getPreviousEpisodeType()!= null && !form.getPreviousEpisodeType().equals("")){  %>
						document.getElementById("previousEntrCheck").checked=true;
						preEntrHide();
			<%		}if(form.getRefDoctor() != null) { 	%>
						document.getElementById("refDoctor").value		=	'<%=form.getRefDoctor()%>';
			<%		}if(form.getEmpDetailsTblReferralSourceDoctor() != null) { 	%>
						document.getElementById("ref").value		=	'<%=form.getEmpDetailsTblReferralSourceDoctor().getEmployeeId()%>';
			<%		} if(form.getRefHospital() != null) { 	%>
						document.getElementById("refHospital").value	=	'<%=form.getRefHospital()%>';
			<%		} if(form.getRemarks() != null) { 	
			            String remarks=form.getRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
							%>
						var remarksVar= '<%=remarks%>';
						var ss2="'";							
						while(remarksVar.indexOf('>>111>>') != -1){
							remarksVar = remarksVar.replace('>>111>>',ss2 );
						}
						document.getElementById("remarksInput").value		=	remarksVar;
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
			<%		}if(form.getEpisodeType() != null && !form.getEpisodeType().equals("")) { System.out.println("---------Ravi---------------");	%>
			            // alert('<%=form.getEpisodeType()%>');
						$("#episodeType option[value='<%=form.getEpisodeType()%>']").attr("selected",true);
						$("#episodeType option[value!='<%=form.getEpisodeType()%>']").attr("disabled","disabled");
						episodeFields('<%=form.getEpisodeType()%>','update');
						if (document.getElementById("patientId").value.startsWith("TMPB")) {
					$("#episodeType option[value='diag']").attr("selected", "selected");
						document.getElementById("changeType").disabled = true;
					}	
						var pc;
						<% if(form.getMasterEpisodePatientTypeTbl()!= null && (form.getEpisodeType().equals("opd") || form.getEpisodeType().equals("ipd"))) {%>
							pc = '<%=form.getMasterEpisodePatientTypeTbl().getEpisodeTypeId()%>';
							patientTypeEpisode('patientType','<%=form.getEpisodeType()%>',pc);
						<% }%>
			<%		}if(form.getMasterEpisodePatientTypeTbl() != null ) { System.out.println("----------teja-------");	%>
						//$("#patientType option[value='<%=form.getMasterEpisodePatientTypeTbl().getEpisodeTypeId()%>']").attr("selected",true);
						$("#patientType option[value!='<%=form.getMasterEpisodePatientTypeTbl().getEpisodeTypeId()%>']").attr("disabled","disabled");
			<%		}
					if(form.getEpisodeType() != null && (form.getEpisodeType().equals("hlck") || form.getEpisodeType().equals("proc")) ) { 	
						if(form.getMasterDepartmentTbl() != null) { 	%>
							document.getElementById("deptIdAtdHC").value	=	'<%=form.getMasterDepartmentTbl().getDeptId()%>';
			<%			}if(form.getEmpDetailsTbl() != null) { 	%>
							document.getElementById("doctorAtdHC").value	=	'<%=form.getEmpDetailsTbl().getEmployeeId()%>';
			<%			}
					}if(form.getMasterVisitTypeTbl() != null) { 	%>
						$("#visitId option[value='<%=form.getMasterVisitTypeTbl().getVisitTypeId()%>']").attr("selected",true);
						$("#visitId option[value!='<%=form.getMasterVisitTypeTbl().getVisitTypeId()%>']").attr("disabled","disabled");
			<%		}if(form.getMasterReasonForVisitTbl() != null) { 	%>
						$("#reasonForVisitId option[value='<%=form.getMasterReasonForVisitTbl().getReasonForVisitId()%>']").attr("selected",true);
						$("#reasonForVisitId option[value!='<%=form.getMasterReasonForVisitTbl().getReasonForVisitId()%>']").attr("disabled","disabled");
			<%		}if(form.getReasonForVisitOthers() != null) { 
						String ss=form.getReasonForVisitOthers().replaceAll("[\r]", "").replaceAll("[\n]", "").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
							%>							var notes= '<%=ss%>';
							var ss2="'";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						  }
						document.getElementById("reasonForVisitOthers").value		=	notes;
			<%		}if(form.getMasterDepartmentTblAdmitingDoctor() != null) { 	%>
						$("#deptId option[value='<%=form.getMasterDepartmentTblAdmitingDoctor().getDeptId()%>']").attr("selected",true);
						//$("#deptId option[value!='<%=form.getMasterDepartmentTblAdmitingDoctor().getDeptId()%>']").attr("disabled","disabled");
			<%		}if(form.getEmpDetailsTblAdmitingDoctor() != null) { 	%>
						$("#consultingDoctor option[value='<%=form.getEmpDetailsTblAdmitingDoctor().getEmployeeId()%>']").attr("selected",true);
						$("#consultingDoctor option[value!='<%=form.getEmpDetailsTblAdmitingDoctor().getEmployeeId()%>']").attr("disabled","disabled");
			<%		}if(form.getMasterMedicalDisciplineTbl() != null) { 	%>
		               $("#medicalDiscipline option[value='<%=form.getMasterMedicalDisciplineTbl().getMedicalDisciplineId()%>']").attr("selected",true);
			           $("#medicalDiscipline option[value!='<%=form.getMasterMedicalDisciplineTbl().getMedicalDisciplineId()%>']").attr("disabled","disabled");
       <%		}if(form.getMasterDepartmentTbl() != null) { 	%>
						$("#medicalSpeciality option[value='<%=form.getMasterDepartmentTbl().getDeptId()%>']").attr("selected",true);
						$("#medicalSpeciality option[value!='<%=form.getMasterDepartmentTbl().getDeptId()%>']").attr("disabled","disabled");
						document.getElementById('medicalSpeciality').disabled=false;
			<%		}if(form.getEmpDetailsTbl() != null) { 	%>
						$("#consultingDoctorAttending option[value='<%=form.getEmpDetailsTbl().getEmployeeId()%>']").attr("selected",true);
						$("#consultingDoctorAttending option[value!='<%=form.getEmpDetailsTbl().getEmployeeId()%>']").attr("disabled","disabled");
			<%		}if(form.getMasterDepartmentTblForPrimaryDoctor()!= null) { 	%>
						document.getElementById("deptPrimaryId").value	= 	'<%=form.getMasterDepartmentTblForPrimaryDoctor().getDeptId()%>';
			<%		}if(form.getPrimaryEmpDetailsTbl()!= null) { 	%>
						document.getElementById("doctorPrimaryId").value	= 	'<%=form.getPrimaryEmpDetailsTbl().getEmployeeId()%>';
			<%		}if(form.getErLocation()!= null) { 	%>
						document.getElementById("erLocation").value	= 	'<%=form.getErLocation()%>';
			<%		}if(form.getErModeOfArrival()!= null) { 	%>
						document.getElementById("erModeOfArrival").value	= 	'<%=form.getErModeOfArrival()%>';
			<%		}if(form.getErMobileNo()!= null && form.getErMobileNo()!=0) { %>
						document.getElementById("erMobileNo").value	= 	'<%=form.getErMobileNo()%>';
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
					//while(erAddress.indexOf('<br>') != -1) {
					while(erAddress.indexOf('<br/>') != -1 ||erAddress.indexOf('<br>') != -1) {	
						erAddress = erAddress.replace('<br/>', '\n');
					}
					document.getElementById("erAddress").value = erAddress;
			<%		String erremark	=	"";
					if(form.getErRemarks()!=null){ 
						erremark=form.getErRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");
					}  %>
					var erRemarkss = "<%=erremark%>";
					//while(erRemarkss.indexOf('<br>') != -1) {
					while(erRemarkss.indexOf('<br/>') != -1 ||erRemarkss.indexOf('<br>') != -1) {
						erRemarkss = erRemarkss.replace('<br/>', '\n');
					}
					document.getElementById("erRemarks").value = erRemarkss;
			<%		String unAssremark	=	"";
					if(form.getUnAssRemarks()!=null){ 
						unAssremark=form.getUnAssRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");
					}  %>
					var unRemarkss = `<%=unAssremark%>`;
					//while(unRemarkss.indexOf('<br>') != -1) {
					while(unRemarkss.indexOf('<br/>') != -1 ||unRemarkss.indexOf('<br>') != -1) {	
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
								document.getElementById("bedNumber").value	= 	'<%=bookBed.getMasterBedTbl().getBedName()%>';
								document.getElementById("wardNumber").value	= 	'<%=bookBed.getMasterRateTypeTbl().getRateTypeDesc()%>';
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
						if(form.getMasterErDisasterTypeTbl()!=null){  %>
							$("#disasterTypeId option[value='<%=form.getMasterErDisasterTypeTbl().getErDisasterTypeId()%>']").attr("selected",true);
							$("#disasterTypeId option[value!='<%=form.getMasterErDisasterTypeTbl().getErDisasterTypeId()%>']").attr("disabled","disabled");
			<%			}
					}if(request.getAttribute("buttonText") != null) {	

							if(request.getAttribute("buttonText").equals("update")) {	%>	
								document.getElementById("episodeId").value	= 	'<%=form.getEpisodeId()%>';
								//document.getElementById("patCount").style.display='none';
								  buttonvalue= 'update'; 
							
					   <%   if(request.getAttribute("payerList") != null && !request.getAttribute("payerList").equals("")) {
							   ArrayList	payerList	=	(ArrayList)request.getAttribute("payerList");
							if(payerList.size()>1){%>
										//addPayerRows('update');	 
						<%	}%>  
			<%			    }
						} 
					}if(request.getAttribute("payerList") != null && !request.getAttribute("payerList").equals("")) {

						if(request.getAttribute("buttonText").equals("update")) {	%>	
							document.getElementById("episodeId").value	= 	'<%=form.getEpisodeId()%>';
							//document.getElementById("patCount").style.display='none';
							  buttonvalue= 'update';
                       <%   if(request.getAttribute("payerList") != null && !request.getAttribute("payerList").equals("")) {
						       ArrayList	payerList	=	(ArrayList)request.getAttribute("payerList");
						    if(payerList.size()>1){%>
										//addPayerRows('update');	 
						<%	}%>  
			<%			    }
                        } 
					}if(request.getAttribute("payerList") != null && !request.getAttribute("payerList").equals("")) {

						ArrayList	payerList	=	(ArrayList)request.getAttribute("payerList");
						if(payerList.size()>0){
							Iterator epPay	=	payerList.iterator();	
							int ep	=	1;
							
							while(epPay.hasNext()){
								EpisodePayerPlanTbl epPayer		=	(EpisodePayerPlanTbl)epPay.next();
								//if(payerList.size()>= ep){
								//System.out.println("*******************--------****---"+ep);
									if(ep==1){
										if(epPayer.getActivePayer().equals("1")){
											//System.out.println("*******************----if--****---"); 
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
							<%			}if(epPayer.getRank()!=null){ %>
											document.getElementById("rank<%=ep%>").value	 	 = 	'<%=epPayer.getRank()%>';
							<%			}if(epPayer.getAlNo()!=null){ %>
											document.getElementById("alNo<%=ep%>").value	 	 = 	'<%=epPayer.getAlNo()%>';
							<%			}if(epPayer.getCreditLimit()!=null){ %>
											document.getElementById("creditLimit<%=ep%>").value	 	 = 	'<%=epPayer.getCreditLimit()%>';
							<%			}if(epPayer.getMsCustomerSpTblByTariff()!=null){ %>
											document.getElementById("payerTarrif<%=ep%>").value	 	 = 	'<%=epPayer.getMsCustomerSpTblByTariff().getCustomerSpCode()%>';
							<%			}if(epPayer.getEpisodePayerPlanId()!= null){ %>
											document.getElementById("episodePayerPlan<%=ep%>").value	 	 = 	'<%=epPayer.getEpisodePayerPlanId()%>';
											document.getElementById("episodePayerPlan<%=ep%>").readOnly = true;
							<%			}
									}else{ %>
										addPayerRows(<%=ep%>,'update');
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
						if(serList.size()>0){ System.out.println("*******************----OPD--****---"); 
							Iterator serListIt	=	serList.iterator();	
							int ep	=	1;
							while(serListIt.hasNext()){
								EpisodeServiceRenderedTbl epSer		=	(EpisodeServiceRenderedTbl)serListIt.next(); %>
								addServiceRows('');
								//addServiceRows1('');
						<%		if(epSer.getServiceRenderedId() != null) { 	%>
									document.getElementById("serviceRenderedIdOpd<%=ep%>").value    = 	'<%=epSer.getServiceRenderedId()%>';
						<%		}if(epSer.getMasterMaterialGroupSpTbl() != null) { 	%>
									document.getElementById("serviceGroupID<%=ep%>").value	 	    = 	'<%=epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>';
									document.getElementById("grpDesc<%=ep%>").innerHTML	 	        = 	'<%=epSer.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%>';
						<%		}if(epSer.getMasterDepartmentTbl() != null) { 	%>
									document.getElementById("serviceDepartmentID<%=ep%>").value  	= 	'<%=epSer.getMasterDepartmentTbl().getDeptId()%>';
									document.getElementById("deptDesc<%=ep%>").innerHTML	 	    = 	'<%=epSer.getMasterDepartmentTbl().getDepartmentDesc()%>';
						<%		}else if(epSer.getMsMatServiceHeaderSpTbl() != null && epSer.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl()!=null){%>
									document.getElementById("serviceDepartmentID<%=ep%>").value  	= 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDeptId()%>';
									document.getElementById("deptDesc<%=ep%>").innerHTML	 	    = 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDepartmentDesc()%>';
						<%		}
								if(epSer.getMsMatServiceHeaderSpTbl() != null) { 	%>
									document.getElementById("serviceItemID<%=ep%>").value			= 	'<%=epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
						<%		}
								String serAlias="";
								if(epSer.getMsMatServiceHeaderSpTbl() != null && epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
									if(epSer.getServiceAlias()!=null && epSer.getMsServicePackRateTbl()!=null && epSer.getMsServicePackRateTbl().getMasterRateTypeTbl()!=null){
										serAlias = epSer.getServiceAlias()+"("+epSer.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+")";
									}
								}else if(epSer.getMsMatServiceHeaderSpTbl() != null && (epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().startsWith("SUR") || epSer.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().startsWith("ANS"))){
									serAlias = epSer.getMsMatServiceHeaderSpTbl().getMaterialDesc()+"( "+util.getDoctorFullName(epSer.getEmpDetailsTblOnBehalfOrderBy())+" )";
								}else if(epSer.getServiceAlias()!=null && !epSer.getServiceAlias().equals("")){
									serAlias = epSer.getServiceAlias();
								}else{
									serAlias=epSer.getMsMatServiceHeaderSpTbl().getMaterialDesc();
								}%>
								document.getElementById("matSerDesc<%=ep%>").innerHTML	 	    = 	'<%=serAlias%>';
						<%		if(epSer.getServiceAlias()!= null && !epSer.getServiceAlias().equals("")) { 	%>
									document.getElementById("serviceAlias<%=ep%>").value			= 	'<%=epSer.getServiceAlias()%>';
						<%		}if(epSer.getServicePrice() != null) { 	%>
									document.getElementById("servicePrice<%=ep%>").value			= 	parseFloat('<%=epSer.getServicePrice()%>').toFixed(2);;
									
									document.getElementById("servicePriceVal<%=ep%>").innerHTML	 	 = 	parseFloat('<%=epSer.getServicePrice()%>').toFixed(2);
						<%		}if(epSer.getQuantity() != null) { 	%>
									document.getElementById("serviceQuantity<%=ep%>").value			= 	'<%=epSer.getQuantity()%>';
									document.getElementById("serviceQuantity<%=ep%>").readOnly = true;  
									document.getElementById("netPrice<%=ep%>").innerHTML	 	 = 		parseFloat('<%=epSer.getServicePrice() * epSer.getQuantity()%>').toFixed(2);;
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
						if(proList.size()>0){ //System.out.println("*******************----PRO--****---"); 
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
						<%		}if(epSer.getEmpDetailsTblForProcHealthCheck()!= null) { //System.out.println("$$$$$$$$$$$-------"+epSer.getEmpDetailsTblForProcHealthCheck().getFirstName());%>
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
						if(checkList.size()>0){ //System.out.println("*******************----PRO--****---"); 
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
				}if(request.getAttribute("patientDetails")!=null){	
					PatientDetailsTbl pat	=	(PatientDetailsTbl)request.getAttribute("patientDetails"); 
					String patName			=	util.getPatientFullName(pat);
					if(pat.getMasterPatientSourceTbl()!=null){ %>
						document.getElementById("patientSourceName").value		=	'<%=pat.getMasterPatientSourceTbl().getPatientSourceDesc()%>';
			<%		}
					if(pat.getMasterInterPatCategoryTbl()!=null){ %>
						document.getElementById("interPatientCategory").value		=	'<%=pat.getMasterInterPatCategoryTbl().getInterPatCategoryPer()%>';
			<%		}else{%>
						document.getElementById("interPatientCategory").value		=	0.00;
			<%		}
					if(pat.getMasterPatientcategoryTbl()!=null){ %>
						document.getElementById("patCatogory").value		=	'<%=pat.getMasterPatientcategoryTbl().getPatientCategoryDesc()%>';
                    if(document.getElementById("patCatogory").value== 'TEMPORARY/EXTERNAL'){
                      document.getElementById("changeType").disabled = true;
                    }else{
                     document.getElementById("changeType").disabled = false;
                    }
			<%		}else{%>
						document.getElementById("patCatogory").value		=	'';
			<%		}
					if(pat.getPatientCategoryDesc()!=null){ %>
						document.getElementById("patDetails").value		=	'<%=pat.getPatientCategoryDesc()%>';
			<%		}else{%>
						document.getElementById("patDetails").value		=	'';
			<%		}%>
					document.getElementById("patientId").value		=	'<%=pat.getPatientId()%>';
					document.getElementById("patientName").value	=	'<%=patName%>';
		   <%     	if(request.getAttribute("epsiodeTypeAtReload")!=null && !request.getAttribute("epsiodeTypeAtReload").equals("") && !request.getAttribute("epsiodeTypeAtReload").toString().equalsIgnoreCase("notOPD")){ %>		
					document.getElementById("episodeType").value    =   'ipd';
					episodeFields("ipd",'');
		   <%     	}if(request.getAttribute("onlyForDefaultOPD")!=null && !request.getAttribute("onlyForDefaultOPD").equals("") && request.getAttribute("onlyForDefaultOPD").toString().equalsIgnoreCase("onlyForDefaultOPD")){ %>
                       
						document.getElementById("episodeType").value    =   'opd';
		  				episodeFields("opd",'');
		  				document.getElementById("visitId").value    =   '1'
		    <%	   }else if(request.getAttribute("onlyForDefaultOPD")!=null && !request.getAttribute("onlyForDefaultOPD").equals("") && request.getAttribute("onlyForDefaultOPD").toString().equalsIgnoreCase("diagnosticsForTemp")){ %>
                        
						document.getElementById("episodeType").value    =   'diag';
		  				episodeFields("diag",'');
		  	<%	   }
		   
				} if(request.getAttribute("epdPatId")!=null){
					String patId=(String)request.getAttribute("epdPatId"); %>
					document.getElementById("patientId").value		=	'<%=patId%>';
					<%if(patId.substring(0,2).equals("EX")){%>
					document.getElementById("onlyForDefaultOPD").value	=	"diagnosticsForTemp";
					<%}else{%>
						document.getElementById("onlyForDefaultOPD").value	=	"onlyForDefaultOPD";
					<%}%>
					document.saveForm.dispatch.value	=	'getLastEpisodeDetails';
					$('#referenceMedium').removeClass('validate[required]');
					$('#episodeType').removeClass('validate[required]');
					$('#deptIdAttending').removeClass('validate[required]');
					$('#consultingDoctorAttending').removeClass('validate[required]');
					$('#visitId').removeClass('validate[required]');
					$('#rateTypeIdEpisode').removeClass('validate[required]');
					$('#consultingDoctor').removeClass('validate[required]');
					$('#orderBy').removeClass('validate[required]');
					$('#payerPlan1').removeClass('validate[required]');
					$('#customerGroup1').removeClass('validate[required]');
					$('#referrelSourceId').removeClass('validate[required]');
					$('#deptId').removeClass('validate[required]');
					$('#identificationMark').removeClass('validate[required]');
					$('#saveForm').trigger('submit');
			<%	} if(request.getAttribute("PayDivPatientId")!=null){
					String patId=(String)request.getAttribute("PayDivPatientId");  %>
					document.getElementById("payDivPatientId").value		=	'<%=patId%>';
			<%	} if(request.getAttribute("PayDivEpisodeId")!=null){
					String epiId=(String)request.getAttribute("PayDivEpisodeId");  %>
					document.getElementById("payDivEpisodeId").value		=	'<%=epiId%>';
			<%	} if(request.getAttribute("procedureId")!=null){
					String procId=(String)request.getAttribute("procedureId");  %>
					document.getElementById("payDivProcedureId").value		=	'<%=procId%>';
			<%	} if(request.getAttribute("patDivDocName")!=null){
					String patDivDocNames=(String)request.getAttribute("patDivDocName");  %>
					document.getElementById("patDivDocNameId").value		=	'<%=patDivDocNames%>';
			<%	}if (form.getMasterCampLocationTbl() != null) { %>
 			   $("#campLocation option[value='<%=form.getMasterCampLocationTbl().getCampId()%>']").attr("selected", true);
		<% } %>
}//end of loadValues()
		
			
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
				
			});
			
			function dynCalendar(num) {				
				$('#validUpto'+num).datepicker({ 
				 	minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			}
			
			function checkPayerPlan(){
				var interPatCat	=	document.getElementById('interPatientCategory').value;
				if(document.getElementById('episodeType').value == "emg"){
					var payerLen	=	document.getElementById('payerTblLength').value;
					var payer		=	document.getElementById('payerPlan'+payerLen).value;
					var customerGrp	=	document.getElementById('customerGroup'+payerLen).value;
					var payerTarrif	=	document.getElementById('payerTarrif'+payerLen).value;
					if(payer == "") {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'Select Payer Plan To get Bed Price and Details', 
							timeout:   2000 
						});
						return false;
					}else{
						getEmgBedDetails(payerTarrif,customerGrp,interPatCat);
					}
				}else{
					var payerLen	=	document.getElementById('payerTblLength').value;
					var payer		=	document.getElementById('payerPlan'+payerLen).value;
					var customerGrp	=	document.getElementById('customerGroup'+payerLen).value;
					var payerTarrif	=	document.getElementById('payerTarrif'+payerLen).value;
					if(payer == "") {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Episode', 
							message:  'Select Payer Plan To get Bed Price and Details', 
							timeout:   2000 
						});
						return false;
					}else{
						getBedDetails(payer,payerTarrif,customerGrp,interPatCat);
					}
				}
			}
			function getEmgBedDetailsInUpdating(){
				getEmgBedDetailsInUpdate("","","");
			}
			
			function printPatient(pid,epiId) {
                    
				var ptype=pid.substring(0,3);
				if(ptype!="EXT"){
					var queryString 	= 	"";	 
					//var pid				= 	document.getElementById("patientId").value;	 
					queryString 		= 	queryString +"patientId="+pid+"&episodeId="+epiId+"";   
					MM_openBrWindows('patientDetailsPrint.jsp?'+queryString,'','width=750,height=900');	
				}
			}
			
			function printPatientDetails(pid,epiId) {
				var ptype=pid.substring(0,3);
				if(ptype!="EXT"){
					var queryString 	= 	"";	
					queryString 		= 	queryString +"patientId="+pid+"&episodeId="+epiId+"";   
					MM_openBrWindows('patientERInfoPrint.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
				}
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
				String episodeId    	= "";
				String patientId = "";
				String bedNamee = "";
				String DateOfAdmission = "";
				String shedulingId="";
				%>
					
			$(document).ready(function () {
				var genderAgeDesc="";
				<%if(request.getParameter("shedulingId")!=null && !request.getParameter("shedulingId").equals("") && request.getParameter("type").toString().equals("createOPVisit")){
			
				shedulingId = request.getParameter("shedulingId");
				ShedulingDetailsTbl sdt				=	(ShedulingDetailsTbl)util.getObject("ShedulingDetailsTbl","shedulingId",shedulingId, 0, 0l);%>
				<%if(sdt!=null && sdt.getPatientDetailsTbl()!=null && sdt.getPatientDetailsTbl().getPatientId()!=null){%>
				document.getElementById('patientId').value='<%=sdt.getPatientDetailsTbl().getPatientId()%>';
				<%if(sdt.getPatientDetailsTbl() != null && sdt.getPatientDetailsTbl().getPatientId()!=null){%>
						document.getElementById('patientId').value		=	'<%=sdt.getPatientDetailsTbl().getPatientId()%>';
						document.getElementById('patientId').readOnly=true;
								<%}%>
						episodeFields('opd','');
						document.getElementById('episodeType').value='opd';	 
						document.getElementById('rateTypeIdEpisode').value=1;
                         document.getElementById('walkin2').checked=true;
                          getSchedulingDetails(walkin2);
						<%}%>
				<%String fullName	=	"",genderAgeDesc="";
				if(sdt!=null && sdt.getPatientDetailsTbl()!=null){
						fullName = util.getPatientFullName(sdt.getPatientDetailsTbl());%>
				document.getElementById("patientName").value	=	'<%=fullName%>';
				<%}%>
				<%if(sdt!=null && sdt.getPatientDetailsTbl()!=null && sdt.getPatientDetailsTbl().getMasterPatientcategoryTbl()!=null && sdt.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()!=null){%>
				document.getElementById("patCatogory").value		=	'<%=sdt.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()%>';
				<%}%>
				<%if(sdt!=null && sdt.getPatientDetailsTbl()!=null && sdt.getMasterDepartmentTbl().getDeptId()!=null){%>
				document.getElementById('deptIdAttending').value = '<%=sdt.getMasterDepartmentTbl().getDeptId()%>';
				<%}%>
				<%if(sdt!=null && sdt.getPatientDetailsTbl()!=null && sdt.getEmpDetailsTbl().getEmployeeId()!=null){%>
				document.getElementById('consultingDoctorAttending').value = '<%=sdt.getEmpDetailsTbl().getEmployeeId()%>';
				<%}%>
		       $("#deptIdAttending option[value='"+document.getElementById('deptIdAttending').value+"']").attr("selected","selected");
		       $("#deptIdAttending option[value!='"+document.getElementById('deptIdAttending').value+"']").attr("disabled","disabled");
		       getRoasterDocotrsList('consultingDoctorAttending',document.getElementById('deptIdAttending').value);
		       $("#consultingDoctorAttending option[value='"+document.getElementById('consultingDoctorAttending').value+"']").attr("selected","selected");
		       $("#consultingDoctorAttending option[value!='"+document.getElementById('consultingDoctorAttending').value+"']").attr("disabled","disabled");
						episodeFields('opd','');
						document.getElementById('episodeType').value='opd';
					
							<%if(sdt!=null && sdt.getPatientDetailsTbl()!=null && sdt.getPatientDetailsTbl().getMasterInterPatCategoryTbl()!=null && sdt.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer()!=null){%>
						document.getElementById("interPatientCategory").value		=	'<%=sdt.getPatientDetailsTbl().getMasterInterPatCategoryTbl().getInterPatCategoryPer()%>';
						<%}%>
						<%if(sdt!=null && sdt.getPatientDetailsTbl()!=null && sdt.getEmpDetailsTbl().getEmployeeId()!=null){%>
						getDoctorServicePrice(document.getElementById('consultingDoctorAttending').value);
						<%}%>
				<%}%>
				$('#otherReferalText').hide();	
				$('#buddyNameTd1').hide();	
				$('#buddyNameTd').hide();	
				$('#pamentTypeTr').hide();
                $("#deptIdAttending option[value='1525']").hide();
				<%
				if(request.getParameter("transferRequest")!=null && !request.getParameter("transferRequest").equals("")  && request.getParameter("transferRequest").toString().equals("fromOpToIp") && session.getAttribute("patIdClinicalDashBoard")!=null  && session.getAttribute("patIdClinicalDashBoard")!="null"  && !session.getAttribute("patIdClinicalDashBoard").equals("")){%>
				<%
						PatientDetailsTbl patBean = (PatientDetailsTbl) util.getObject("PatientDetailsTbl", "patientId",session.getAttribute("patIdClinicalDashBoard").toString(), 0, 0);
%>                 document.getElementById("patientId").value		=	'<%=patBean.getPatientId()%>';
					document.getElementById("patCatogory").value		=	'<%=patBean.getMasterPatientcategoryTbl().getPatientCategoryDesc()%>';
						<%		String patName			=	util.getPatientFullName(patBean);
						%>
						document.getElementById("patientName").value	=	'<%=patName%>';
						document.getElementById('opVisitId').value='<%=session.getAttribute("visitIdClinicalDashBoard")%>';
						if(document.getElementById('opVisitId').value!=null){
						document.getElementById('opToIp').style.display='table-row';
						document.getElementById('previousEpisodeId').value=document.getElementById('opVisitId').value;
                        }
                      document.getElementById('episodeType').value='ipd';
						episodeFields('ipd','');
						
					<%	}
			System.out.println("=-------------"+request.getAttribute("bedName"));
			
			if(request.getAttribute("bedName")!=null && !request.getAttribute("bedName").toString().equals("")){
				bedNamee = (String)request.getAttribute("bedName");
				System.out.println("=-------------"+bedNamee);
				}
				if(request.getAttribute("DateOfAdmission")!=null && !request.getAttribute("DateOfAdmission").toString().equals("")){
				System.out.println("=-----66666--------"+request.getAttribute("DateOfAdmission"));
				java.text.SimpleDateFormat sdf10 = new java.text.SimpleDateFormat("dd/MM/yyyy");
					DateOfAdmission=sdf10.format(request.getAttribute("DateOfAdmission"));
				}
				if(request.getAttribute("doctName")!=null && !request.getAttribute("doctName").toString().equals("")){
				docName1 = (String)request.getAttribute("doctName");
				System.out.println("=-------------"+docName1);
				}

				%>
				 $("#episodeType option[value='retail']").hide();
			<%	if(request.getAttribute("update")!=null && !request.getAttribute("update").toString().equals("")){%>
					document.getElementById("requestFrom").value = "update";
			<%	}%>
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				loadValues();
			<%	if(request.getAttribute("status")!=null){
					if(request.getAttribute("PayDivPatientId")!=null){
						String patId=(String)request.getAttribute("PayDivPatientId");
						String epiId=(String)request.getAttribute("PayDivEpisodeId");
						if(request.getAttribute("episodeType")!=null && request.getAttribute("episodeType").toString().equals("emg")){%>
							 	printPatientDetails('<%=patId%>','<%=epiId%>');
					  <%} 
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
					if(request.getAttribute("PayDivPatientId")!=null){
						patientId	=	(String)request.getAttribute("PayDivPatientId");	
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
						var mobiles="";
						var genDate;
						var docname="";
						var catagory="";
						var  genBy="";
						var  updatedBy="";
						var nationlity;
						var fullAddress="";
						var bedName="";
						var roomNo;
						var WardName="";
						var pincode="";
						var Religion="";
						var Occupation="";
						var admittingDoctor="";
						var EmergencyRelDesc="";
						var babyBirthTime="";
						var dateOfBirth;
						var paymentMode="";
						var buddyName="";
						var patNames="";
						
						
						<% 
						String catagory1="";
						if(request.getAttribute("episodeBean1")!=null && !request.getAttribute("episodeBean1").equals("")){
						
						form1 			=	(EpisodeDetailsTbl) request.getAttribute("episodeBean1");
							if(form1!=null && form1.getPatientDetailsTbl()!=null)  {%>
							<%if(form1.getPatientDetailsTbl().getMobile()!=null){%>
								mobiles = '<%=form1.getPatientDetailsTbl().getMobile()%>';
							<%}%>
							<%if(form1.getGeneratedTime()!=null){%>
								genDate	=	'<%=sdf.format(form1.getGeneratedTime())%>';
							<%}%>
							<%if(form1.getEmpDetailsTbl()!=null){%>
								docname	=	'<%=util.getDoctorFullName(form1.getEmpDetailsTbl())%>';
							<%}%>
							<%if(form1.getPatientDetailsTbl().getMasterRelationTbl()!=null && form1.getPatientDetailsTbl().getMasterRelationTbl().getRelationDesc()!=null){%>
								catagory= '<%=form1.getPatientDetailsTbl().getMasterRelationTbl().getRelationDesc()%>';
							<%}%>
							<%if(form1.getGeneratedBy()!=null){%>
								genBy	= '<%=form1.getGeneratedBy()%>';
							<%}if(form1.getUpdatedBy()!=null){%>
								updatedBy	= '<%=form1.getUpdatedBy()%>';
							<%}
							
							EpisodeDetailsTbl patt	= (EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId.toString(),"status", "open");
							
							if(patt!=null && patt.getIsVegetarian()!=null){%>
							document.getElementById('dietVariable').value='<%=patt.getIsVegetarian()%>';
							document.getElementById('dietVariable').innerHTML='<%=patt.getIsVegetarian()%>';

							
							<%}%>
							<%if(form1.getPatientDetailsTbl().getMasterNationalityTbl()!=null && !form1.getPatientDetailsTbl().getMasterNationalityTbl().equals("") && form1.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc()!=null && !form1.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc().equals("")){%>
									nationlity='<%=form1.getPatientDetailsTbl().getMasterNationalityTbl().getNationalityDesc()%>';
							<%}%>
							<%if(form1.getPatientDetailsTbl().getCorrPincode()!=null){%>
									pincode='<%=form1.getPatientDetailsTbl().getCorrPincode()%>';
							<%}%>
							<%if(form1.getPatientDetailsTbl().getMasterReligionTbl()!=null && !form1.getPatientDetailsTbl().getMasterReligionTbl().equals("")  && form1.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc()!=null && !form1.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc().equals("")){%>
									Religion='<%=form1.getPatientDetailsTbl().getMasterReligionTbl().getReligionDesc()%>';
									
							<%}%>
							<%if(form1.getPatientDetailsTbl().getOccupationDesc()!=null){%>
									Occupation='<%=form1.getPatientDetailsTbl().getOccupationDesc()%>';
									
							<%}%>
							<%if(form1.getEmpDetailsTblAdmitingDoctor()!=null){;%>
									admittingDoctor = '<%=util.getDoctorFullName(form1.getEmpDetailsTblAdmitingDoctor())%>';
									
							<%}%>
							<%if(form1.getPatientDetailsTbl().getEmergencyRelDesc()!=null && !form1.getPatientDetailsTbl().getEmergencyRelDesc().equals("")){%>
									EmergencyRelDesc = '<%=form1.getPatientDetailsTbl().getEmergencyRelDesc()%>';
							
							<%}%>
							
							
							<%if(form1.getPatientDetailsTbl().getCorrStreet() != null && !form1.getPatientDetailsTbl().getCorrStreet().equals("")) {%>
								fullAddress		=	fullAddress+" "+'<%=form1.getPatientDetailsTbl().getCorrStreet()%>';
							<%} if(form1.getPatientDetailsTbl().getCorrHsno() !=null && !form1.getPatientDetailsTbl().getCorrHsno().equals("")) {%>
								 fullAddress		=	fullAddress+" "+'<%=form1.getPatientDetailsTbl().getCorrHsno()%>';
							<%} if(form1.getPatientDetailsTbl().getCorrCity() != null && !form1.getPatientDetailsTbl().getCorrCity().equals("")) {%>
								 fullAddress		=	fullAddress+" "+'<%=form1.getPatientDetailsTbl().getCorrCity()%>';
							<%}if(form1.getPatientDetailsTbl().getDob()!=null){%>
								dateOfBirth='<%=sdf.format(form1.getPatientDetailsTbl().getDob())%>';
							<%}if(form1.getPatientDetailsTbl().getBabyBirthTime()!=null && !form1.getPatientDetailsTbl().getBabyBirthTime().equals("")){
								
								%>
								babyBirthTime='<%=form1.getPatientDetailsTbl().getBabyBirthTime()%>';
							<%}if(form1.getPaymentMode()!=null && !form1.getPaymentMode().equals("")){%>
								paymentMode='<%=form1.getPaymentMode()%>';
							<%}if(form1.getMasterEpisodePatientTypeTbl()!=null && form1.getMasterEpisodePatientTypeTbl().getEpisodeTypeDesc()!=null){%>
							     //alert("diagnosiss");
								patNames='<%=form1.getMasterEpisodePatientTypeTbl().getEpisodeTypeDesc()%>';
							<%}if(form1.getBuddyName()!=null && !form1.getBuddyName().equals("")){%>
								buddyName='<%=form1.getBuddyName()%>';
							<%}
							
							String threeColumns          =   util.getThreeColumnsFromTblWithTwoConditions("masterBedTbl.bedName","masterRateTypeTbl.rateTypeDesc","masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc","BookBedTbl","episodeDetailsTbl.episodeId",episodeId,"","");
							if(threeColumns!=null && !threeColumns.equals("")){
							String[] splited = threeColumns.split(",");
							if(splited.length>=3 && splited[0]!=null && splited[1]!=null && splited[2]!=null){%>
							bedName  = '<%=splited[0]%>';
							roomNo   = '<%=splited[1]%>';
							WardName = '<%=splited[2]%>';
							<%}
						}
							
						}
							}%>
						if(prefixType!="" && (prefixType=='DC' || prefixType=='IP')){
							
							printIpdDetails(document.getElementById("payDivPatientId").value,document.getElementById("payDivEpisodeId").value);
							//dac ipd
							$('<div></div>').appendTo('body')
								//.html('<div><h5><%=status%> <br> Do you want to print details?</h5><h6><td>IP Labels Form</td><td><input type="checkbox" id="ipLablesFormId" name="ipLablesFormId"/></td><br><td>General consent Form</td><td><input type="checkbox" id="generalFormId" name="generalFormId"/></td><br><td>Admission consent Form</td><td><input type="checkbox" id="admisionFId" name="admisionFId" value="Admission"/></td><br><td>No Bed Availability consent Form</td><td><input type="checkbox" id="bedFormId" name="bedFormId" value="NoBed" /></td><br><td>Wrist Band</td><td ><input type="checkbox" id="bandId" name="bandId" value="Wristband" /></td> </div>')
								.html('<div><h5><%=status%> <br> Do you want to print details?</h5><h6><td>Bar Code </td><td ><input type="checkbox" id="bandId" name="bandId" value="Wristband" /></td></br><td>Admission Consent Form</td><td><input type="checkbox" id="AdmissionConcentFormId" name="AdmissionConcentFormId"/></td></br><td>Admission Rule Details</td><td><input type="checkbox" id="admissionruleId" name="admissionruleId"/></td></br><td>Admission Cum Consent Form</td><td><input type="checkbox" id="admissionCumConsentFormId" name="admissionCumConsentFormId"/></td></br><td>IP Labels Form</td><td><input type="checkbox" id="ipLablesFormId" name="ipLablesFormId"/></td><br><td>General Consent Form</td><td><input type="checkbox" id="generalFormId" name="generalFormId"/></td><br><td>Admission consent Form</td><td><input type="checkbox" id="admisionFId" name="admisionFId" value="Admission"/></td><br><td>No Bed Availability consent Form</td><td><input type="checkbox" id="bedFormId" name="bedFormId" value="NoBed" /></td> </div>')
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
											var bandIdPrint =   document.getElementById('bandId').checked;
											var patIdPrint	=	document.getElementById('payDivPatientId').value;
											var epiIdPrint	=	document.getElementById('payDivEpisodeId').value;
											var admissionrulePrint=document.getElementById('admissionruleId').checked;
											var admissionConsentFormPrint=document.getElementById('AdmissionConcentFormId').checked;
											var patDivDocs	=	document.getElementById('patDivDocNameId').value;
											
											//printSample(ipLabel,general,admision,nobed,bandIdPrint,patIdPrint,epiIdPrint);
											
											var admissionCumConsentFormPrint=document.getElementById('admissionCumConsentFormId').checked;
											
											$.ajax({
												type: "POST",
												url: "ajaxAction.do?dispatch=getpayerType&episodeId="+"<%=episodeId%>"+"&patientId="+patIdPrint,
												dataType:"json",
												success: function(data){
													//alert("1");
													if(data.Messages.length){
														//alert("2");
														$.each(data.Messages, function(i,data){
															//alert("3");
															$('#payertype').val(data.payercode);
															$('#flag').val(data.activeflag);
															$('#groupCode').val(data.groupCode);
															
														});
													
													}
													
												}
												
											});
											//alert("Click here Fetching Details");
											printSample(ipLabel,general,admision,nobed,bandIdPrint,patIdPrint,epiIdPrint,admissionConsentFormPrint,admissionrulePrint,admissionCumConsentFormPrint,document.getElementById("payDivPatientId").value,mobiles,genDate,docname,catagory,genBy,nationlity,fullAddress,dateOfBirth,babyBirthTime,paymentMode,bedName,roomNo,WardName,pincode,Religion,Occupation,admittingDoctor,EmergencyRelDesc,document.getElementById("payertype").value,document.getElementById("flag").value,document.getElementById("groupCode").value,document.getElementById("paymentModeId").value,buddyName,updatedBy,patNames,patDivDocs);
											//printSample(ipLabel,general,admision,nobed,patIdPrint,epiIdPrint);
											if(prefixType!="" && (prefixType=='OP' || prefixType=='DG' || prefixType=='HC')){
												openRedirect();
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
								$('<div></div>').appendTo('body')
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
								});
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
				}if(request.getAttribute("transferEpisode")!=null ){
					String transferEncounter=request.getAttribute("transferEpisode").toString();
					if(request.getAttribute("trTatId")!=null ){
						String transferTatId=request.getAttribute("trTatId").toString();%>
						document.getElementById('transferTatId').value='<%=transferTatId%>';	
				<%	}%>
					document.getElementById('transferEncounter').value='<%=transferEncounter%>';	
			<%	}  	%>
			
			<%  if(request.getAttribute("diagstatus") != null) {
				String status 	=	(String) request.getAttribute("diagstatus");   	%>
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Encounter Disable', 
					message:  '<%=status%>', 
					timeout:   2000 
						});
		<%	} 	%>	
				if (document.getElementById('medicalSpeciality').value == "") {
					document.getElementById("consultingDoctor").innerHTML = '<option value="">Select</option>';
				}
				//loadValues();
			});
			
			  function printSample(ipLabel,generalForm,consentForm,roomnonAvail,bandIdPrint,admissionConsentFormPrint,admissionrulePrint,admissionCumConsentFormPrint,epiId,patId,pat,mobile,genDate,docname,catagory,genBy,nationlity,fullAddress,dateOfBirth,babyBirthTime,paymentMode,bedName,roomNo,WardName,pincode,Religion,Occupation,admittingDoctor,EmergencyRelDesc,ram,sag,groupCode,mode,buddyName,updatedBy,patNames,patDivDocs){
				var wind1=null;
				var wind11=null;
				var wind111=null;
				var wind1111=null;
				var wind11111=null;
				var wind1234=null;
				var wind123=null;
				var wind12=null; 
				if(generalForm){
					wind1 = window.open("generalForm.jsp?patientFullname="+"<%=patientFullname%>","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					wind1.window.focus();
					generalForm = false;
				}
				var timer1 = setInterval(function() {
					if(((!generalForm && consentForm) && (wind1 == null || wind1.window.closed))) {  
						clearInterval(timer1);
						if(consentForm){
							wind1 = window.open("patientConsentFormPrint.jsp?patientFullname="+"<%=patientFullname%>","Report2","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
							wind1.window.focus();
							consentForm = false;
				 		}
					}
	   			}, 1000);
				var timer2 = setInterval(function() {
					if((!consentForm && !generalForm && roomnonAvail) && (wind1 == null || wind1.window.closed)) {  
						clearInterval(timer2);
						if(roomnonAvail){
							wind1 = window.open("roomnonAvail.jsp?patientId="+patId+"&episodeId="+epiId,"Report3","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
							wind1.window.focus();
							roomnonAvail = false;
				 		}
					}
	   			}, 1000);
				var timer3 = setInterval(function() {
					if((!roomnonAvail && !consentForm && !generalForm && ipLabel) && (wind1 == null || wind1.window.closed)) {  
						clearInterval(timer3);
						if(ipLabel){
							wind1 = window.open("ipLablesPrint.jsp?patDoctNamee="+"<%=docName1%>"+"&patientFullname="+"<%=patientFullname%>"+"&patAge="+"<%=patientAge%>"+"&patGender="+"<%=patientGender%>"+"&episodeId="+"<%=episodeId%>"+"&patId="+"<%=patientId%>"+"&bedName="+"<%=bedNamee%>"+"&DateOfAdmission="+"<%=DateOfAdmission%>","Report4","width=1140,toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
							wind1.window.focus();
							ipLabel = false;
				   		}
			 		}
	   			}, 1000);
				var timer4 = setInterval(function() {
					if((!ipLabel && !roomnonAvail && !consentForm && !generalForm && bandIdPrint) && (wind1 == null || wind1.window.closed)) {  
						clearInterval(timer4);
						if(bandIdPrint){
							wind1 = window.open("wristBand.jsp?patientId="+"<%=patientId%>"+"&episodeId="+"<%=episodeId%>","Report5","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
							wind1.window.focus();
							bandIdPrint = false;
				 		}
		   			}
	 			}, 1000);
	   			var timer5 = setInterval(function() {
			   		if((!bandIdPrint && !ipLabel && !roomnonAvail && !consentForm && !generalForm && patId) && (wind1 == null || wind1.window.closed)) {  
					  	clearInterval(timer5);
					  	if(patId){
							wind1 = window.open("AdmissionCumConsentForm.jsp?patientId="+pat+"&mobile="+mobile+"&genDate="+genDate+"&docname="+docname+"&catagory="+catagory+"&genBy="+genBy+"&nationlity="+nationlity+"&fullAddress="+fullAddress+"&bedName="+bedName+"&roomNo="+roomNo+"&wardno="+WardName+"&pincode="+pincode+"&Religion="+Religion+"&Occupation="+Occupation+"&admittingDoctor="+admittingDoctor+"&GuidenceName="+EmergencyRelDesc+"&birthDate="+dateOfBirth+"&birthTime="+babyBirthTime+"&paymentMode="+paymentMode+"&payertype="+ram+"&flag="+sag+"&groupCode="+groupCode+"&patientFullname="+"<%=patientFullname%>"+"&patAge="+"<%=patientAge%>"+"&patGender="+"<%=patientGender%>"+"&episodeId="+"<%=episodeId%>"+"&buddyName="+buddyName+"&updatedBy="+updatedBy+"&patientType="+patNames,"Report8","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
							wind1.window.focus();
						  	patId = false;
						}
			  		}
				}, 1000);
	   			var timer6 = setInterval(function() {
				  	if((!patId && !bandIdPrint && !ipLabel && !roomnonAvail && !consentForm && !generalForm && epiId) && (wind1 == null || wind1.window.closed)) {  
					  	clearInterval(timer6);
					  	if(epiId){
							wind1 = window.open("Admissionrule.jsp?patientId="+pat+"&mobile="+mobile+"&genDate="+genDate+"&docname="+docname+"&catagory="+catagory+"&genBy="+genBy+"&nationlity="+nationlity+"&fullAddress="+fullAddress+"&bedName="+bedName+"&roomNo="+roomNo+"&wardno="+WardName+"&pincode="+pincode+"&payertype="+ram+"&flag="+sag+"&groupCode="+groupCode+"&patientFullname="+"<%=patientFullname%>"+"&patAge="+"<%=patientAge%>"+"&patGender="+"<%=patientGender%>"+"&episodeId="+"<%=episodeId%>","Report6","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
							wind1.window.focus();
							epiId = false;
					  	}
					}  
			   	}, 1000);
	   			var timer7 = setInterval(function() {
					if((!epiId && !patId && !bandIdPrint && !ipLabel && !roomnonAvail && !consentForm && !generalForm && admissionCumConsentFormPrint) && (wind1 == null || wind1.window.closed)) {  
					  	clearInterval(timer7);
					  	if(admissionCumConsentFormPrint){
							wind1 = window.open("AdmissionConsentForm.jsp?patientId="+patId+"&patientFullname="+"<%=patientFullname%>"+"&patAge="+"<%=patientAge%>"+"&patGender="+"<%=patientGender%>"+"&episodeId="+"<%=episodeId%>","Report7","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
							wind1.window.focus();
							admissionCumConsentFormPrint = false;
					 	}
					}
		  		}, 1000);
				
			}
			
			function deleteRecord(value) { 
    var row = document.getElementById('row_' + value);
    
    $('<div></div>').appendTo('body')
        .html('<div><h6><br>Do you want to Delete?</h6></div>')
        .dialog({
            modal: true,
            title: 'Message',
            zIndex: 10000,
            autoOpen: true,
            width: 'auto',
            resizable: false,
            buttons: {
                No: function () {
                    $(this).dialog("close");
                },
                Yes: function () {
                    var jqxhr = $.post("ajaxAction.do?dispatch=deleteEpisodeDocuments", {
                        type: "data",
                        EpisodeDocumentsId: value,
                        success: function (data) {}
                    })
                    .done(function(responseText) { 
                        jQuery.blockUI({ 
                            theme: true, 
                            title: 'Delete Document', 
                            message: responseText, 
                            timeout: 2000 
                        });
                        row.remove();
                        updateSerialNumbers();
                    });
                    $(this).dialog("close");
                }
            }
        });
}
function updateSerialNumbers() {
    var rows = document.querySelectorAll("tr[id^='row_']");
    var serialNumber = 1;
    rows.forEach(function(row) {
        var cells = row.getElementsByTagName("td");
        if (cells.length > 0 && row.style.display !== 'none') {
            cells[0].innerText = serialNumber;
            serialNumber++; //
        }
    });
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
			function openRedirect(){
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
			
			function printFile(patientId){
				wind1 = window.open("Prints/PatientReport"+patientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
			}
			function checkPreviousEncounter(){
				   var chked = document.getElementById('prevEntr').checked;			   
				   var patientId = document.getElementById('patientId').value;
				   if(patientId==""){
				     alert(" Patient ID is required ");
					 document.getElementById('prevEntr').checked = false;
					 return false;
				   }else{
				 //  if(chked){
								$.ajax({
									type: "POST",
									url: "ajaxAction.do?dispatch=getPrevEncounterDetails&patientId="+patientId,									
									success: function(episodeId){
										if(episodeId!=null && episodeId.length>0){
											var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+patientId+'&episodeId='+episodeId+'&encounterStatus=close';
											var targetWin = window.open (url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Previous Encounter Details', 
												message:  'No Previous Encounter For This Patient', 
												timeout:   2000 
											});
										
										}
									}
								});
						
							$('.ttip').mouseleave(function() {
								$(this).hide();
								$(".large").fadeOut("fast");
							});
				  // }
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
						
						$(" #patientId ").val( ui.item.id );
						
						document.getElementById("patientId").readOnly=true;
						$(" #patientName ").val( ui.item.name );
						document.getElementById("patientName").readOnly=true;
						$(" #patientSourceName ").val( ui.item.patientSourceDesc );
						document.getElementById("patientSourceName").readOnly=true;
						$(" #interPatientCategory " ).val( ui.item.interPatientCategory);
						$(" #visitId " ).val( ui.item.visitEncounterType);
						$(" #patCatogory ").val(ui.item.category);
						$(" #patDetails " ).val( ui.item.details);
						$(" #patientStatus ").val(ui.item.patientStatus);	
						$(" #mediDisciplineId ").val(ui.item.medicalDispPatId);
						$(" #deptMedicalSpecialId ").val(ui.item.deptMedicalSpecialId);
						
						if(ui.item.category=='External'){							
						
						if(ui.item.category == 'External'){
						$("#episodeType option[value='diag']").attr("selected","selected");
							episodeFields("diag",'');
							document.getElementById("changeType").disabled = true;
							
						}
						if(ui.item.category == 'External'){
							$("#changeType option[value='1']").attr("disabled","disabled");
						}
						//rasheed end here
						}else{
							//$("#changeType").removeAttr('disabled');
							document.getElementById("changeType").disabled = false;
						}
						
						
						if(ui.item.patientStatus=='BlackList'){
							$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
								document.getElementById("marque").textContent = "This Patient is Blacklisted... Remarks:"+ui.item.remarks;
						}
						return false;
					},
					
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("patientName").value='';
							document.getElementById("patientSourceName").value='';
							document.getElementById("interPatientCategory").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.mobile+"</a>" )
					.appendTo( ul );
				};	
			});
			
			function resetServiceValues(){
				$('#blockedId').html(" ");
				$('#remarksInput').html(" ");
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("patientName").value='';
				document.getElementById("patientSourceName").value='';
				document.getElementById("interPatientCategory").value='';
				document.getElementById("patCatogory").value='';
				document.getElementById("patDetails").value='';
				
				//this is for clearing scheduling
				document.getElementById('schedulingId').value = "";
				document.getElementById('schedulFrom').value = "";
				document.getElementById('schedulTo').value = "";
				document.getElementById('schedulingSplty').value = "";
				document.getElementById('schedulingDoctor').value = "";
				document.getElementById("changeType").disabled = false;
				$("#episodeType option[value='']").attr("selected",true);
				$("#episodeType option[value!='']").attr("disabled",false);
				$("#fileLocation option[value='']").attr("selected",true);
				$("#fileReqLocation option[value='']").attr("selected",true);
				document.getElementById("fileTrackCheck").checked = false;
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
					var cell4 = row.insertCell(3);
					var textNode = document.createTextNode('Delete');
					cell4.appendChild(textNode);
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
					//alert(document.getElementById("fileTableLength").value);
					
					var cell3 = row.insertCell(3);
					var el3 = document.createElement('img');
					el3.name = 'del' + iteration;
					el3.id = 'del' + iteration;
					el3.src="images/delete.png";
					el3.onclick = function(event){deleteRecordFromTable(iteration+1)};
					cell3.appendChild(el3);
				}	
				//dynCalendar(iteration);
				$("#saveForm").validationEngine();	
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
			}
		function showBlogImage(image, title, type) {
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
			function unassignedHide(){
				if(document.getElementById('unassignedPrctitioner').checked) {
					document.getElementById("unAssRemarks").style.display='table-row';
					$('#unAssRemarks').addClass('validate[required]');
				}else{
					document.getElementById("unAssRemarks").style.display='none';
					document.getElementById("unAssRemarks").value="";
					$('#unAssRemarks').removeClass('validate[required]');
				}
			}
			function preEntrHide(){
				if(document.getElementById('previousEntrCheck').checked) {
					document.getElementById("previousEpisodeType").style.display='table-row';
					$('#unAssRemarks').addClass('validate[required]');
				}else{
					document.getElementById("previousEpisodeType").style.display='none';
					document.getElementById("previousEpisodeType").value="";
					$('#unAssRemarks').removeClass('validate[required]');
				}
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
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#refDoctor" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchReferalDoctors",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #refDoctor ").val( ui.item.id );
						//$(" #ref").val( ui.item.id );
						//var v=document.getElementById("refDoctor").vlaue;
						document.getElementById("ref").value=ui.item.id;
						//alert(document.getElementById("ref").value);
						document.getElementById("refDoctor").readOnly=true;
						$(" #refDoctor ").val( ui.item.name );
						$(" #refDoctorId ").val( ui.item.dept );
						return false;
					},
					
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("refDoctor").value='';
							document.getElementById("refDoctorId").value='';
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
					.append( "<a>" +item.name+"-"+item.dept+"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			$('#toDoctorBtn').live('click', function (event) {
								
								document.getElementById('refDoctor').value="";
								document.getElementById('refDoctor').readOnly=false;
							});
			//Added Aswini 
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#gpReferal" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=getGpReferaalEmployee",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						
						$("#gpReferal").val( ui.item.ename );
						document.getElementById("gpReferal").readOnly=false;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("gpReferal").value='';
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
					.append( "<a>" + item.eid + "-" + item.ecode + "-" + item.ename +"-" +item.contact+ "</a>" )
					.appendTo( ul );
					
				};	
			});	
			//Added Aswini 
			/* /* $(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#buddyName" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=getBuddyEmployee",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						
						$("#buddyName").val( ui.item.ename );
						document.getElementById("buddyName").readOnly=false;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("buddyName").value='';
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
					.append( "<a>" + item.eid + "-" + item.ename + "-" + item.etype +"-" +item.mobile+ "</a>" )
					.appendTo( ul );
					 
				};	
			}); */
        function getRoasterDocotrsList(ccName,deptId) {
		 if(deptId==""){
           return false;
        }
		fieldName 			= 	ccName;
		var dept			=	deptId;
		var episodeType		=	document.getElementById("episodeType").value;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
				/* if(episodeType=="ipd" && dept!="" || episodeType=="emg" && dept!="")
				{ */var url = "";
				if(dept!=""!=null && dept!=""){url        =   "ajaxAction.do?dispatch=getDoctorListForDeptIpd&id="+dept;}
			/* }else{
				var url        	=   "ajaxAction.do?dispatch=getMultipleRoasterDocotrsList&id="+dept;
				//var url        	=   "ajaxAction.do?dispatch=getRoasterDocotrsList&id="+dept;
			} */
			xmlHttp.onreadystatechange	=	stateChangedDocForEpisode;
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
	//Added by srikar for total count of the patients available for the particular doctor 
	function checkcount(){
		/* if($("#consultingDoctorAttending").val() != "" && $("#episodeType").val() != "") {
				var consultingDoctorAttending=document.getElementById('consultingDoctorAttending').value;
				var episodeType=document.getElementById('episodeType').value;
		        var jqxhr = $.post("ajaxAction.do?dispatch=checkcount&consultingDoctorAttending="+consultingDoctorAttending+"&episodeType="+episodeType, {type: "data",success: function (data) {	}	})
							.done(function(responseText) { 
								if(responseText!=null && responseText!=""){
									document.getElementById('count').value=responseText;
									
								} 
							})			
			} else {
				jQuery.blockUI( {
					theme:     true,
					title:    'Episode',
					message:  'Plz Select Practitioner',
					timeout:   2000
				});
			} */
		}
		//End here
	function checkEpisodeType(){
		if(document.getElementById('episodeType').value==""){
			alert("Please select EpisodeType");
			$("#fileLocation option[value='']").attr("selected",true);
			$("#fileReqLocation option[value='']").attr("selected",true);
		}
	}
	
			function checkQuote(event) {
					const remarksInput = document.getElementById("remarksInput");
					if (remarksInput && remarksInput === document.activeElement && event.keyCode === 13) {
						return true; 
					}
					const reasonForVisitOthers = document.getElementById("reasonForVisitOthers");
					if (reasonForVisitOthers && reasonForVisitOthers === document.activeElement && event.keyCode === 13) {
						return true; 
					}
					
					
				if (event.keyCode === 13) {
					event.preventDefault(); 
					return false; 
				}
			}

		</script>
	</head>
	<body>
	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Encounter Details</h3>    
				</div>
				<div id="blockedId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(255, 255, 255); font-weight: 700; font-size: small;"></div>
				<form id="saveForm" name="saveForm" action="episodeAction.do" method="post" enctype="multipart/form-data" onkeydown="checkQuote(event)">
					<table width="100%" border="0">
						<tr>
							<input type="hidden" id="payDivPatientId" name="payDivPatientId" class="input_field_medium validate[required]" readOnly />
							<input type="hidden" id="payDivEpisodeId" name="payDivEpisodeId" class="input_field_medium validate[required]" readOnly />
							<input type="hidden" id="payDivProcedureId" name="payDivProcedureId"  />
							<input type="hidden" id="patDivDocNameId" name="patDivDocNameId" class="input_field_medium validate[required]" readOnly />
							<td align="right">Patient Id <span class="mandatory">*</span></td>
							<td>
							<%	if(request.getAttribute("buttonText") != null && request.getAttribute("buttonText").equals("update")) {	%>
									<input type="text" id="patientId" name="patientId" readOnly class="input_field_medium validate[required]" />
							<%	} else  
                                     if(request.getAttribute("trTatId") != null)  {	%>
									<input type="text" id="patientId" name="patientId" readonly class="input_field_medium validate[required]" />
									<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()" style="display:none"/>
									<!--  <input type="checkbox" id="prevEntr" name="prevEntr" onclick="checkPreviousEncounter()" >Check Previous Encounter-->
									<input type="button" id="prevEntr" name="prevEntr" value="Previous Encounter Details" onclick="checkPreviousEncounter()"/>
							<%	}else{	%>
                                    <input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" />
									<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
									<!--  <input type="checkbox" id="prevEntr" name="prevEntr" onclick="checkPreviousEncounter()" >Check Previous Encounter-->
									<input type="button" id="prevEntr" name="prevEntr" value="Previous Encounter Details" onclick="checkPreviousEncounter()"/>
                            <%	}	%>
							</td>
							<td align="right">Patient Name </td>
							<td> <input  type="text" id="patientName" name="patientName" class="input_field_medium" readOnly /></td>
						</tr>
						<tr>
							<td align="right">Patient Category</td>
							<td><input type="text" id="patCatogory" name="patCatogory" readOnly /></td>
							<td align="right">Details</td>
							<td><input type="text" id="patDetails" name="patDetails"  readOnly /></td>
						</tr>
						<tr>
							<!--<td align="right" class="amd">Referral source <span class="mandatory">*</span></td>-->
							<td align="right" class="refidId">Referral source</td>
							<td align="left">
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
								<input type="checkbox"  id="checkme"  name="checkme" onclick="enableTextDctr();">
								<label id="checkme1">From Free TextBox</label>
								</td>
							<td align="right">Patient Source </td>
							<td><input  type="text" id="patientSourceName" name="patientSourceName" class="input_field_medium" readOnly /></td>
						</tr>
						
						<tr id="referenceValues" style="display:none;width:100%;">
							<!--<td align="right" class="mmd" >Name<span class="mandatory">*</span></td> -->
							<td align="right" class="mmd" >Name<span class="mandatory">*</span></td>
							<td>
								<input type="text" id="refDoctor" name="refDoctor" class="input_field_medium validate[custom[onlyLetterSp],maxSize[30]]"/>
								<input type="button" id="toDoctorBtn" name="toDoctorBtn" value="Clear" />
							</td>
							<td align="right">Details</td>
							<td> <input type="text" id="refHospital" name="refHospital" onBlur="checkCharacterForField()" class="input_field_medium validate[maxSize[45]]" maxlength="30" /></td>
						</tr>
						<tr id="referenceValuesText" style="display:none;width:100%;">
							<td align="right" class="mmd" >Name</td>
							<td>
								<input type="text" id="refDoctorNotAuto" name="refDoctorNotAuto" class="input_field_medium validate[custom[onlyLetterSp],maxSize[30]]"/>
								<!--<input type="button" id="toDoctorBtn" name="toDoctorBtn" value="Clear" />-->
							</td>
							
							<td ></td>
							<td> </td>
						</tr>
						<tr>
							<td align="right">Encounter Type <span class="mandatory">*</span></td>
							<td>
								<select id="episodeType" name="episodeType" class="input_field_mdropdown validate[required]" onchange="episodeFields(this.value,'');">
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
														<option value="<%=id%>" > <%=desc%></option>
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
							<td align="right">Diet Type</td>
							<td ><input type="radio"  id="vegNon1" name="vegNonType"  value="Vegetarian"/>Veg<input type="radio" id="vegNon2"  name="vegNonType" value="NonVeg"/>Non-Veg<input type="radio" id="vegNon3"  name="vegNonType"  value="pureveg"/>Pure Veg</td>
							
						</tr>
						<tr id="otherReferalText">
						     <td align="right">GP Referral</td>
							 <td><input type="text" id="gpReferal" name="gpReferal" class="input_field_medium validate[custom[onlyLetterSp],maxSize[30]]"/></td>
							 <td align="right">Other Referral</td>
							 <td><input type="text" id="otherReferal" name="otherReferal" class="input_field_medium validate[custom[onlyLetterSp],maxSize[30]]"/></td>
						</tr>
						<tr style="display:none;">
							<td align="right" id="patientType1">Patient Type <span class="mandatory">*</span></td>
							<td>
								<select id="patientType" name="patientType" class="input_field_mdropdown validate[optional]" >
									
								</select>
								</td>
								<td id="buddyNameTd1" align="right">SRF ID</td>
								<td  id="buddyNameTd"><textarea id="buddyName" name="buddyName" class="input_field_medium"></textarea></td>
								</tr>
						<tr id="dayCareValues" style="display:none;width:100%;">
										<td align="right">Type</td>
										<td> <select  id="dayCareHeading" name="dayCareHeading" class="input_field_mdropdown">            
												<option value="" >Select</option>
												<option value="Dialysis" selected="true">Dialysis</option>
												<option value="Gastroenterology">Gastroenterology</option>												
												<option value="Bronchoscopy">Bronchoscopy</option>												
											</select>
										</td>
						</tr>			
						<tr id="previousEType" >
							<td align="right">Previous Encounter Type</td>
							<td><input type="checkbox" id="previousEntrCheck" name="previousEntrCheck" onclick="preEntrHide();"/>
								<select id="previousEpisodeType" name="previousEpisodeType" class="input_field_mdropdown validate[required]" style="display:none">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		=  (Hashtable) application.getAttribute("episodeTypeList");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										String id			=	""; String epType="";
										String desc			=	"";
										if(form.getPreviousEpisodeType()!=null){
											epType	=	form.getPreviousEpisodeType().toString();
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
							</td>
							<td align="right">Remarks</td>
							<td><textarea id="remarksInput" style="text-transform:capitalize;"   name="remarksInput" class="input_field_medium validate[optional,custom[onlyAddress],maxSize[4000]]"></textarea></td>		
						</tr>
						<tr id="visitTypes" style="display:none;">
							<td align="right">Visit Type <span class="mandatory">*</span></td>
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
												desc 		= 	ht.get(id).toString();	
												if(id==1){%>
												<option value="<%=id%>"selected="true" > <%=desc%></option>					 
										<%}else{%>
													<option value="<%=id%>" > <%=desc%></option>
									  <%   		} 
										}
										}} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td align="right">Is VIP</td>
							<td><input type="radio" id="isVip1" name="vip" value="Yes"/>Yes<input type="radio" id="isVip2" checked="checked" name="vip" value="No"/>No</td>
						</tr>
						<tr id="resonForOTher" style="display:none;">
							<td align="right">Reason For Visit</td>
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
							<td align="right">Notes For Accounts</td>
							<td><textarea id="reasonForVisitOthers" name="reasonForVisitOthers" class="input_field_medium validate[optional,maxSize[1000]]"/></textarea></td>
						</tr>
						<tr id="pamentTypeTr">
						<td align="right"></td>
						<td align="left"></td>
						<td align="right">Payment Mode<span class="mandatory">*</span></td>
						<td align="left">
						<select id="paymentModeId" name="paymentModeId" class="input_field_mdropdown validate[required]">
							<option value="">Select</option>
							<option value="Cash">CASH</option>
							<option value="Credit">CREDIT</option>
							<option value="Reimbursement">REIMBURSEMENT</option>
						</select>
						</td>
						</tr>
						<tr id="rateTypeIdForDisp" style="display:none;">
							<td width="25%" align="right">Rate Type <span class="mandatory">*</span></td>  
							<td>
								<select id="rateTypeIdEpisode" name="rateTypeIdEpisode" class="input_field_mdropdown validate[required]" onChange="changeAttendingDR();" >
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
												<option value="<%=id%>" ><%=desc%></option>					 
							<%				}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
						<tr id="otSchedule" style="display:none;">
							<td align="right">Walk-in<input type="radio" id="walkin1" name="walkin" checked="checked" value="Walkin" onclick="getSchedulingDetails(this.value);"/>Scheduled<input type="radio" id="walkin2" name="walkin" value="Scheduling" onclick="getSchedulingDetails(this.value);"/></td>
							<td  id="schFromTO2" style="display:none"><input  type="text" id="schedulingId" name="schedulingId" class="input_field_medium" readOnly /></td>
							<td id="schFromTO1" align="right" style="display:none">Time Slots</td>
							<td id="schFromTO" style="display:none"><input  type="text" id="schedulFrom" name="schedulFrom" class="input_field_medium" size="8" readOnly />
							<input  type="text" id="schedulTo" name="schedulTo" class="input_field_medium" size="8"  readOnly /></td>
						</tr>
						<tr id="fileLocationCheckHide" style="display:none;">
							<td align="right">File Not Required</td>
							<td align="left"><input type="checkbox" id="fileTrackCheck" name="fileTrackCheck" onclick="fileLocationHide()" /></td>
							<td></td>
							<td></td>
						</tr>
						<tr id="fileLocationIdForDisp" style="display:none;">
						<td width="25%" align="right">File Location<span class="mandatory">*</span></td>
						<td>
							<select id="fileLocation" name="fileLocation" class="input_field_mdropdown validate[required]" onChange="checkEpisodeType()">
									<option value="">Select</option>
							<%		try {
										Hashtable ht		= 	util.getMasterFileLocationsList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	
												if(id!=50){%>
												<option value="<%=id%>"> <%=desc%></option>					 
											<%	}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
						</td>
						</tr>
						<tr id="campLocationIdForDisp" style="display:none;">
						<td width="25%" align="right">Camp Location<span class="mandatory">*</span></td>
						<td>
							<select id="campLocation" name="campLocation" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
							<%		try {
										Hashtable ht		= 	util.getMasterCampLocationsList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	
												if(id!=50){%>
												<option value="<%=id%>"> <%=desc%></option>					 
											<%	}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
						</td>
						</tr>
					<tr id="fileReqLocationIdForDisp" style="display:none;">
						<td width="25%" align="right">File Requesting Location<span class="mandatory">*</span></td>
						<td>
								
								<select id="fileReqLocation" name="fileReqLocation" class="input_field_mdropdown validate[required]" onChange="checkEpisodeType()">
									<option value="">Select</option>
							<%		try {
										Hashtable ht		= 	util.getMasterFileLocationsList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id!=50){	%>
												<option value="<%=id%>"> <%=desc%></option>					 
											<%	}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
						</td>
						</tr>	
						<tr id="opToIp" style="display:none">
							
							<td align="right">OP Visit Id</td>
							<td><input type="text" id="previousEpisodeId" name="previousEpisodeId" class="input_field_medium" readOnly /></td>
						</tr>
						<tr id="otScheduleDoctorRow" style="display:none">
							<td align="right">Speciality</td>
							<td><input type="text" id="schedulingSplty" name="schedulingSplty" readOnly /></td>
							<td align="right">Doctor</td>
							<td><input type="text" id="schedulingDoctor" name="schedulingDoctor" readOnly /></td>
						</tr>
						<tr>
						</tr>
						<tr id="unassigned" style="display:none;">
							<td align="right">Unassigned Patient</td>
							<td><input type="checkbox" id="unassignedPrctitioner" name="unassignedPrctitioner" onclick="unassignedHide();"/><textarea name="unAssRemarks" id ="unAssRemarks"  rows="1" cols="30" style="display:none"></textarea></td>
							<td></td>
							<td></td>	
						</tr>
						<tr align="left">
							<td colspan="4" align="left"><fieldset class="step"><legend>Upload Files </legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="4">
								<table id="fileTable" name="fileTable" width="100%" border="0"></table>
								<input type="hidden" id="fileTableLength" name="fileTableLength" value="0"/>
							</td>
						</tr>
						<tr>
							<td colspan="4" align="right">
								<input type="button" id="add" name="add" value="Add Files" onClick="addFileRows()"/>
							</td>
						</tr>
				<%		if(request.getAttribute("episodeImageList")!=null){
							ArrayList imgList=(ArrayList)request.getAttribute("episodeImageList");
								if(imgList!=null && imgList.size()>0){%>		
							<tr align="left">
								<td colspan="4">
									<table border="0" width="100%">	
										<tr>	
											<td colspan="4" align="left"><fieldset class="step"><legend>Uploaded Files </legend></fieldset></td>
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
											String EpisodeDocumentsId=""; 
											byte[] image=null;
											if(doc.getEpisodeDocumentsUploadId()!=null){
												EpisodeDocumentsId= doc.getEpisodeDocumentsUploadId().toString();
											}
											if(doc.getDocumentName()!=null){
												docName=doc.getDocumentName();
											}
											if(doc.getImage()!=null){
												image=Base64.encodeBase64(doc.getImage());
											}	%>
										<tr id="row_<%=EpisodeDocumentsId%>" >	
											<td><%=h%></td>
											<td><%=docName%></td>
				<%							if(doc.getImage()!=null){
												image=Base64.encodeBase64(doc.getImage());%>
												<td class="Imglnk"><a href="javascript:showBlogImage('<%=new String(image)%>','<%=docName%>'); "><%=docName%></a></td>
				<%							}else{	%>
												<td>No Image</td>
				<%							}%>
				 <td>
                              <img src="images/delete.png" onclick="deleteRecord('<%=EpisodeDocumentsId%>')" >
                                       </td>
										</tr>	
				<%						h++;}%>							
									</table>
								</td>
							</tr>
				<%		}}%>
						<tr id="visitDetailsId" style="display:none;">
							<td colspan="4">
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
										<td align="right">Identification Mark</td>
										<td><input type="text" id="identificationMark" name="identificationMark"   /></td>
										<td></td>
										<td></td>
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
										<td align="right"><label>Mobile Number </label></td>
										<td ><input type="text" id="erMobileNo" name="erMobileNo"   maxlength="14" class="input_field_medium validate[custom[integer],minSize[10],maxSize[10],onlyNumbers]" /></td>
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
							<td colspan="4">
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
										<td width="6%">Ref.Letter No.</td>
										<td width="6%">AL No.</td>
										<td width="13%">Credit Limit</td>
										<td width="13%">Delete</td>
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
										<td><input type="text" name="creditLimit1" id="creditLimit1" class="input_field_small" maxlength="7" style="display:none"/>
										<input type="hidden" name="episodePayerPlan1" id="episodePayerPlan1" /></td>
									</tr>
								</table>
							</td>
						</tr>
						<tr id="payerPlanAddButtonId" style="display:none;">
							<td colspan="4" align="right">
								<input type="button" id="btnAdd" value="Add Row" onClick="addPayerRows()">
								<input type="hidden" id="payerTblLength" name="payerTblLength" value="1"/> 
							</td>
						</tr>
						<td colspan="6" align="left" id="previcousBtn" style="display:none">
								<input type="button" id="previouseConsultation" name="previouseConsultation" value="Previous Consultation" onClick="previouseConsultation1()"/>
							</td>
						<tr id="consultDocDeptId" style="display:none;width:100%;">
							<td align="right">Speciality</td>
					 		<td>
								<select id="deptId" name="deptId" class="input_field_medium" onchange="getRoasterDocotrsList('consultingDoctor',this.value)">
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
						
						<tr id="consultDocDeptIdAttending" style="display:none;width:100%;">
							<td align="right"><label id="speMedChange" >Medical Discipline </label><span class="mandatory">*</span></td>
							<td>
								<select id="medicalDiscipline" name="medicalDiscipline" class="input_field_mdropdown validate[required]" onchange="getDeptList(this.value,'medicalSpeciality');displayComments();">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getMedicalDisiciplineList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td align="right"><label id="speDeptChange" >Medical Speciality </label><span class="mandatory">*</span></td>
							<td>
								<select id="medicalSpeciality" name="medicalSpeciality" class="input_field_mdropdown validate[required]" onchange="changeDepartmentSelection(this.value,'consultingDoctor');">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getDepartmentListFromMedicalDiscipline(0);
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 		Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												%>
													<option value="<%=id%>"> <%=desc%></option>						 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}%>
								</select>
							</td>
						</tr>
					<tr id="speDocChangeTd" style="display:none;width:100%;">
						<td align="right"><label id="speDocChange">Consulting Doctor</label><span class="mandatory">*</span></td>
							<td>
								<select id="consultingDoctor" name="consultingDoctor" class="input_field_mdropdown validate[required]" onchange="getDoctorServicePrice(this.value);displayComments();">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getEmployeeList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										Integer doctorId			=	0;
										if(form.getEmpDetailsTbl()!= null) {
											doctorId	=	form.getEmpDetailsTbl().getEmployeeId().intValue(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == doctorId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select></td></tr> 
						<tr id="primatyTriageId" style="display:none;">
							<td colspan="4">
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
										<td><input  type="text" id="erDisasterArea" name="erDisasterArea" class="input_field_medium validate[required]" /></td>	
										<td align="right"><label>Disaster Type</label><span class="mandatory">*</span></td>
										<td> <select class="input_field_mdropdown validate[required]" id="disasterTypeId" name="disasterTypeId">            
												<option value="">Select</option>
												<%  try{
														Hashtable ht = util.getDisasterTypeList();  
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; 
														String desc="";
														for(int i=0;i<listOfIds.size();i++){
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();%>
															<option value="<%=id%>"> <%=desc%></option>
												<%      }
													}catch(Exception ex){
														ex.printStackTrace();
													} %>									  
											</select>
										</td>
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
							<!-- 	<input type="button" id="bookBed" name="bookBed" value="Book Bed" onClick="checkPatient()"/> -->
							 	<input type="button" id="bookBed" name="bookBed" value="Book Bed" onClick="checkPatient('bookBed')"/>
								<input type="button" id="editBed" name="editBed" value="Edit Bed" onClick="checkPatient('editBed')"/>
								<input type="button" id="Search" name="Search" value="Get Bed Details" onClick="checkPayerPlan();"/>
							</td>
						</tr> 
						<tr id="wardValues" style="display:none;">
							<td align="right">Ward Number</td>
							<td><input type="text" id="wardNumber" name="wardNumber" class="input_field_medium" maxlength="30" readOnly /></td>
							<td align="right">Bed Number</td>
							<td> <input type="text" id="bedNumber" name="bedNumber" class="input_field_medium" maxlength="30" readOnly /></td>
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
										$( "#DynamicserviceId" ).val( ui.item.dynamicPrice);
										document.getElementById("serviceName").readOnly=true;
										document.getElementById('DynamicserviceId').value=ui.item.dynamicPrice;
										
										return false;
									},
									change: function( event, ui ) {
										if(ui.item==null){
											document.getElementById("serviceName").value='';
											document.getElementById("serviceId").value='';
											document.getElementById("DynamicserviceId").value='';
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
									.append( "<a>" + item.matName +"-"+item.matGrpName+"-"+item.matDeptName+"-"+item.dynamicPrice+"</a>" )
									.appendTo( ul );
									
								};	
							});
							function resetServiceValue(){
								document.getElementById('serviceId').value="";
								document.getElementById('serviceName').value="";
								document.getElementById('DynamicserviceId').value="";
								document.getElementById('serviceName').readOnly=false;
							}
							
						</script>
						<tr id="serviceHideIpd" style="display:none;">
							<td align="right">Service Id</td>
							<td align="left" colspan="3">
								<input type="text" class="input_field_medium" name="serviceName" id="serviceName">
								<input type="hidden" name="serviceId"  id="serviceId">
								<input type="hidden" name="DynamicserviceId"  id="DynamicserviceId"/>
								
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
						<tr id="serviceHdrId1" style="display:none;">
							<td colspan="4">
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
									<td></td><td></td><td></td><td></td><td></td>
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
										<tr class="hder"><td width="2%" colspan="2">S.No</td><td width="15%">Service Group</td><td width="15%">Department</td><td width="25%">Service</td><td width="10%">Unit Price</td><td width="1%">Quantity</td><td width="5%">UOM</td><td width="7%">Net Price</td><td width="2%">Stat</td><td width="10%">Doctor<span class="mandatory">*</span></td><td width="15%">Reason For Cancel</td><td width="20%">Order Id</td><td width="20%">Capture From</td><td width="20%">Generated Date</td></tr>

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
						</tr><tr>
							<td align="right" colspan="5">
								<table>
								<tr>
								<td><div id="serviceTblFooter" style="display:none">Total Price<input style="width:80px;" type="text" id="grandTotal" name="grandTotal" readOnly/></div></td>
								<td><%			if(request.getAttribute("buttonText") != null) {	
										if(request.getAttribute("buttonText").equals("update")) {	%>
											<input type="submit" class="addPointerEvents" id="update" name="update" value="Update" onclick="return validations('updateEpisode');" />
											<input type="reset" name="reset" id="reset" value="Reset" onclick="ResetPage();" />
						<%				}
									} else {	%>
										
										<input type="submit" id="save" class="addPointerEvents"  name="save" value="Save" onclick="return validations('createEpisode');" />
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
								<input type="hidden" id="genBy" name="genBy"/>
								<input type="hidden" id="genDate" name="genDate"/>
								<input type="hidden" id="genTime" name="genTime"/>
								<input type="hidden" id="bomId" name="bomId"/>
								<input type="hidden" id="deptPrimaryId" name="deptPrimaryId"/>
								<input type="hidden" id="doctorPrimaryId" name="doctorPrimaryId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="deptPrimaryIdHC" name="deptPrimaryIdHC"/>
								<input type="hidden" id="doctorPrimaryIdHC" name="doctorPrimaryIdHC"/>
								<input type="hidden" id="deptIdAtdHC" name="deptIdAtdHC"/>
								<input type="hidden" id="doctorAtdHC" name="doctorAtdHC"/>
								<input type="hidden" id="interPatientCategory" name="interPatientCategory"/>
								<input type="hidden" id="transferEncounter" name="transferEncounter"/>
								<input type="hidden" id="transferTatId" name="transferTatId"/>
								<input type="hidden" id="onlyForDefaultOPD" name="onlyForDefaultOPD"/>
								<input type="hidden" id="patientStatus" name="patientStatus"/>
								<input type="hidden" id="requestFrom" name="requestFrom" value = "" />
								<input type="hidden" id="isMigreated" name="isMigreated" value = "" />
								<input type="hidden" id="episodeTestId" name="episodeTestId" value=""/>
								<input type="hidden" id="refDoctorId" name="refDoctorId" value=""/>
								<input type="hidden" id="ref" name="ref" value=""/>
								<input type="hidden" id="payertype" name="payertype"value="" />
								<input type="hidden" id="flag" name="flag" value="" />
								<input type="hidden" id="groupCode" name="groupCode" value="" />
								<input type="hidden" id="dietVariable" name="dietVariable"  />
								<input type="hidden" id="opVisitId" name="opVisitId"/>
							</td>
						</tr>
					</table>
				</form>
			</div>
			<div id="blog-image-modal" ></div>
		</div>
		<div id="referralSource-content"></div>
	</body>
	</body>
	
	</body>
	 