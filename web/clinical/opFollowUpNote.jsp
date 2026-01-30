<%@page import="com.cgsl.neura.login.ExpiryDateCheck"%>
<%@ page import="com.cgsl.neura.bean.PatientClinicalRecordTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.OpFollowupNoteTbl" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.ArrayList"%>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="crheadervo" class="com.cgsl.neura.bean.PatientClinicalRecordTbl" scope="page" />
<jsp:useBean id="followUpNoteForm" class="com.cgsl.neura.bean.OpFollowupNoteTbl" scope="page" />
<%	
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdfvt 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	String purpose = "";
	Date dischargedDate = null;
	if(request.getAttribute("crheadervo")!=null){
		crheadervo = (PatientClinicalRecordTbl)request.getAttribute("crheadervo");
	}	
	String patId=request.getParameter("patientId");
	String epdId=request.getParameter("episodeId");
	String epdType=request.getParameter("epdType");
	String consDocId=request.getParameter("consDocId");
	String consDocName=request.getParameter("consDocName");
	String medDisDate=request.getParameter("medDisDate");
	String opdTatID=request.getParameter("tatId");
	String admittingDoctor = "";
	String signOff1 = "";
	String openFrom = "";
	long admittingDocId=0;
	if(request.getParameter("disDateTime")!=null &&!request.getParameter("disDateTime").equals("") ){
		dischargedDate = sdfvt.parse(request.getParameter("disDateTime"));
	}
	if(request.getParameter("opFollowUpNoteId")!=null &&!request.getParameter("opFollowUpNoteId").equals("") ){
		openFrom = request.getParameter("opFollowUpNoteId");
	}
	String ipaddress	=	request.getServerName();int port =	request.getLocalPort();
	%>
<head>
<style>
		#wrapper1 {
			background-color: #FFFFFF;
			border: 2px solid #FFFFFF;
			border-radius: 10px;
			box-shadow: 0 0 3px #AAAAAA;
			height: 100%;
			overflow: scroll;
			width: 100%;
		}
		#tab1{
			background:#fbb87d;
		}
		#tab2{
			background:#b1d492;
		}
		#tab3{
			background:#e3cde3;
		}
		
		#wrapper1 form legend {
			padding: 0px 0px 0px 0px;
			opacity:1;
			font-size: 14px;
			border-top:0px !important;
			background-color: transparent !important;
		}
		
		.prntHder {
			font-size: 14px !important;
			width: 40%;
		}
		.prntNml {
			font-family: Tahoma !important;	
			font-size: 13px !important;
			width: 40%;
		}
		.prntSign {
			font-size:13px;
		}
		@media print {
			thead {
				display: table-header-group;
			}
		}
		div#ccStyle, div#hisIllnessStyle {
			
			width:99em;
			height:150px !important;
			overflow-y: auto;
			
		}
		
		.codeSnippetContainer {
			clear: both;
			min-width: 260px;
		}
		.codeSnippetContainerTabs {
			height: 23px;
			position: relative;
			vertical-align: middle;
			z-index: 1;
		}
		.codeSnippetContainerTab {
			color: #2A2A2A;
			float: left;
			font-family: 'Segoe UI', 'Lucida Grande', Verdana, Arial, Helvetica, sans-serif !important;
			font-size: 12px;
			font-style: normal !important;
			height: 22px;
			padding: 0 15px;
			vertical-align: baseline;
			width: auto;
		}
		.codeSnippetContainerTabActive {
			background: none repeat scroll 0 0 #F8F8F8;
			border-left: 1px solid #939393;
			border-right: 1px solid #939393;
			border-top: 1px solid #939393;
			color: #707070;
			float: left;
			font-family: 'Segoe UI', 'Lucida Grande', Verdana, Arial, Helvetica, sans-serif !important;
			font-size: 12px;
			font-style: normal !important;
			height: 22px;
			padding: 0 15px;
			vertical-align: baseline;
			width: auto;
		}
		.codeSnippetContainerTabPhantom {
			background: none repeat scroll 0 0 #F8F8F8;
			border-left: 1px solid #939393;
			border-right: 1px solid #939393;
			border-top: 1px solid #939393;
			color: #C2C2C2;
			float: left;
			font-family: 'Segoe UI', 'Lucida Grande', Verdana, Arial, Helvetica, sans-serif !important;
			font-size: 12px;
			font-style: normal !important;
			height: 22px;
			padding: 0 15px;
			vertical-align: baseline;
			width: auto;
		}
		.codeSnippetContainerTabSingle {
			background-color: #FFFFFF;
			color: #707070;
			float: left;
			font-family: 'Segoe UI', 'Lucida Grande', Verdana, Arial, Helvetica, sans-serif !important;
			font-size: 12px;
			font-style: normal !important;
			height: 23px;
			position: relative;
			vertical-align: baseline;
			width: auto;
		}
		.codeSnippetContainerTabSingle {
			border-color: #939393 #939393 #FFFFFF;
			border-style: solid;
			border-top-left-radius: 4px;
			border-top-right-radius: 4px;
			border-width: 1px;
		}
		.codeSnippetContainerTabSingle a {
			display: inline-block;
			padding: 0 8px;
		}
		.codeSnippetContainerTab a, .codeSnippetContainerTab a:link, .codeSnippetContainerTab a:visited, .codeSnippetContainerTab a:active {
			color: #000000;
			font-weight: bold;
			position: relative;
			text-decoration: none;
			top: 2px;
		}
		.codeSnippetContainerTabActive a, .codeSnippetContainerTabActive a:link, .codeSnippetContainerTabActive a:visited, .codeSnippetContainerTabActive a:active {
			color: #707070;
			position: relative;
			text-decoration: none;
			top: 2px;
		}
		.codeSnippetContainerTabPhantom a, .codeSnippetContainerTabPhantom a:link, .codeSnippetContainerTabPhantom a:visited, .codeSnippetContainerTabPhantom a:active {
			color: #8B8B8B !important;
			position: relative;
			text-decoration: none;
			top: 2px;
		}
		.codeSnippetContainerTabSingle a, .codeSnippetContainerTabSingle a:link, .codeSnippetContainerTabSingle a:visited, .codeSnippetContainerTabSingle a:active {
			color: #000000;
			font-weight: bold;
			position: relative;
			text-decoration: none;
			top: 2px;
		}
		.codeSnippetContainerTab a:hover {
			color: #707070;
			position: relative;
			top: 2px;
		}
		.codeSnippetContainerTabActive a:hover {
			color: #707070;
			position: relative;
			top: 2px;
		}
		.codeSnippetContainerTabPhantom a:hover {
			color: #C2C2C2;
			position: relative;
			top: 2px;
		}
		.codeSnippetContainerTabSingle a:hover {
			color: #707070;
			position: relative;
			top: 2px;
		}
		.codeSnippetContainerCodeContainer {
			border-color: #939393;
			border-left: 1px solid #939393;
			border-style: solid;
			border-width: 1px;
			clear: both;
			margin-bottom: 12px;
			position: relative;
			top: -1px;
		}
		.codeSnippetToolBar {
			height: auto;
			width: auto;
		}
		.codeSnippetToolBarText {
			background-color: #FFFFFF;
			float: right;
			height: 0;
			padding-left: 0;
			padding-right: 0;
			position: relative;
			top: -8px;
			vertical-align: top;
			width: auto;
		}
		.codeSnippetToolBarText a:link, .codeSnippetToolBarText a:visited, .codeSnippetToolBarText a:active {
			background-color: #FFFFFF;
			color: #2A2A2A;
			font-family: 'Segoe UI', 'Lucida Grande', Verdana, Arial, Helvetica, sans-serif !important;
			font-size: 10px;
			font-style: normal !important;
			margin-left: 15px;
			margin-right: 15px;
			padding-left: 8px;
			padding-right: 8px;
			text-decoration: none;
		}
		.codeSnippetToolBarText a:hover {
			color: #3390B1;
		}
		.codeSnippetToolBarText a, .codeSnippetToolBarText a:link {
			color: #1364C4;
			text-decoration: none;
		}
		.codeSnippetToolBarText a:visited, .codeSnippetToolBarText a:active {
			color: #03697A;
			text-decoration: none;
		}
		.codeSnippetContainerCode {
			margin: 0;
			padding: 5px 6px;
			width: auto;
		}
		.codeSnippetContainerCode div {
			margin: 0;
			padding: 0;
		}
		.codeSnippetContainerCode pre {
			font-family: Consolas, Courier, monospace !important;
			font-style: normal;
			font-weight: normal;
			margin: 0;
			overflow: auto;
			padding: 5px;
			word-wrap: normal;
		}
		.codeSnippetContainerTabSingle {
			background-color: #FFFFFF;
			border-right: 1px solid #939393;
			border-top: 1px solid #939393;
			font-size: 1em;
			left: auto;
			top: auto;
		}
		#extraNotes{
			background-image: url(images/journal_icon.png);
			background-repeat: no-repeat;
			border:0px;
		}
		div#icdTableStyle{
			border:1px solid #B2B2B2;
			width:100%;
			height:200px;
			overflow-y: auto;
			overflow-x: auto;
			border-radius: 4px;
			box-shadow: 0 0 2px 1px rgba(0, 0, 0, 0.1) inset;
		}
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
		}		
		.ui-autocomplete-loading {
			background: white url('images/waitloader.gif') right center no-repeat;
		}
		.disableLink{
			 pointer-events: none;
			 cursor: default;
		}
		
</style>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
	<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
	<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery.sidr.light.css">
	<script language="javaScript" type="text/javascript" src="js/clinicalRecordLoadScript.js"></script>
	<script src="autocompleteManager/cgslJquery.js"></script>
	<script src="autocompleteManager/jquery-ui.js"></script>
	<script src="js/jquery.ui.timepicker.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript">
	</script>
	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<script type="text/javascript" src="js/jquery.session.js"></script>
	<script type="text/javascript" src="js/jquery.sidr.min.js"></script>
	<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
	<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
	<script language="javaScript" type="text/javascript" src="js/calendar.js"></script>
	<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
	<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
	<script language="javaScript" type="text/javascript" src="js/opFollowUpNoteScript.js"></script>
	<script src="js/descOTajax.js"></script>
	<script type="text/javascript">
		window.moveTo(0,0); 
		window.resizeTo(screen.availWidth ,screen.availHeight);
		$(function() {
			$('#date1').datepicker({
				minDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
			});
			
		});
		var reqCount = 0;
		$(document).ready(function(){
		
			var patientValue = '<%=patId%>';var request1 = new XMLHttpRequest();
	    request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg', true);
		 request1.send();request1.onload = function() { status = request1.status;if (request1.status == 200){  
		 document.getElementById('photoCard1').style.display='block';
		 document.getElementById("photoCard1").innerHTML                = '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg" alt="Photo" height="80" width="80">';				 } else {}}
			$("#printPreviewForm").validationEngine();
			document.getElementById("consDoctorId").value			=	'<%=consDocId%>';
			document.getElementById("consDoctorName").value			=	'<%=consDocName%>';
			document.getElementById("orderById").value				=	'<%=consDocId%>'
			document.getElementById("orderByName").value			=	'<%=consDocName%>';
			document.getElementById("orderByName").readOnly			=	true;
	<%		if(request.getAttribute("formBean")!=null){
				followUpNoteForm = (OpFollowupNoteTbl)request.getAttribute("formBean");
				if(followUpNoteForm.getOpFollowupNoteId()!=null ){	%>
					document.getElementById("opFollowUpNoteId").value = '<%=followUpNoteForm.getOpFollowupNoteId()%>';
	<%			}if(followUpNoteForm.getSignOff()!=null ){	
					signOff1 = followUpNoteForm.getSignOff();
					if(signOff1.equals("1")){%>
						disableAllFields();
						document.getElementById('record').disabled=true;
						document.getElementById('signOffBtn').disabled=true;
						$('#preview').show();
						document.getElementById("isSignOff").value = "yes";
						//document.getElementById('addendumNotesRow').style.display='table-row';
						//document.getElementById('addendumSignOffRow').style.display='table-row';
	<%				}
				}if(followUpNoteForm.getFollowUpDate()!=null ){	%>
					document.getElementById("date1").value = '<%=sdf.format(followUpNoteForm.getFollowUpDate())%>';
					document.getElementById("dateFollowUP").value = '<%=sdf.format(followUpNoteForm.getFollowUpDate())%>';
					document.getElementById("DateRowPP").innerHTML ='<%=sdf.format(followUpNoteForm.getFollowUpDate())%>';
					
	<%			}if(followUpNoteForm.getPatientsCondition()!=null){
					String reasonForAdm	=	"";
					reasonForAdm = followUpNoteForm.getPatientsCondition().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var reason = '<%=reasonForAdm%>';
					// while(reason.contains('br/>') || reason.contains('*-*')) {
					while(reason.indexOf('br/>') != -1 || reason.indexOf('*-*') != -1){	
						reason = reason.replace('<br/>', '\n');
						reason = reason.replace('*-*', "'");
					}
					document.getElementById("patientsCondition").value = reason;
					document.getElementById("patientsConditionPP").innerHTML = reason;
	<%			}if(followUpNoteForm.getGeneralExamination()!=null){
					String referDoc	=	"";
					referDoc = followUpNoteForm.getGeneralExamination().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var referDoc1 = '<%=referDoc%>';
					//while(referDoc1.contains('br/>')  || referDoc1.contains('*-*')) {
					while(referDoc1.indexOf('br/>') != -1 || referDoc1.indexOf('*-*') != -1){		
						referDoc1 = referDoc1.replace('<br/>', '\n');
						referDoc1 = referDoc1.replace('*-*', "'");
					}
					document.getElementById("generalExamination").value = referDoc1;
					document.getElementById("generalExaminationPP").innerHTML = referDoc1;
		<%		}if(followUpNoteForm.getHeadAndNeck()!=null){
					String finalDiag	=	"";
					finalDiag = followUpNoteForm.getHeadAndNeck().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var finalDiag1 = '<%=finalDiag%>';
					//while(finalDiag1.contains('br/>')  || finalDiag1.contains('*-*')) {
					while(finalDiag1.indexOf('br/>') != -1 || finalDiag1.indexOf('*-*') != -1){	
						finalDiag1 = finalDiag1.replace('<br/>', '\n');
						finalDiag1 = finalDiag1.replace('*-*', "'");
					}
					document.getElementById("headAndNeck").value = finalDiag1;
					document.getElementById("headAndNeckPP").innerHTML = finalDiag1;
	<%			}if(followUpNoteForm.getEyes()!=null){
					String procedure	=	"";
					procedure = followUpNoteForm.getEyes().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var procedure1 = '<%=procedure%>';
					//while(procedure1.contains('br/>') || procedure1.contains('*-*')) {
						while(procedure1.indexOf('br/>') != -1 || procedure1.indexOf('*-*') != -1){
						procedure1 = procedure1.replace('<br/>', '\n');
						procedure1 = procedure1.replace('*-*', "'");
					}
					document.getElementById("eyes").value = procedure1;
					document.getElementById("eyesPP").innerHTML = procedure1;
	<%			}if(followUpNoteForm.getEnt()!=null){
					String presentation	=	"";
					presentation = followUpNoteForm.getEnt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var presentation1 = '<%=presentation%>';
					//while(presentation1.contains('<br/>') || presentation1.contains('*-*')) {
					while(presentation1.indexOf('br/>') != -1 || presentation1.indexOf('*-*') != -1){	
						presentation1 = presentation1.replace('<br/>', '\n');
						presentation1 = presentation1.replace('*-*', "'");
					}
					document.getElementById("ent").value = presentation1;
					document.getElementById("entPP").innerHTML = presentation1;
	<%			}if(followUpNoteForm.getLungs()!=null){
					String pastMedical1	=	"";
					pastMedical1 = followUpNoteForm.getLungs().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var pastMedical2 = '<%=pastMedical1%>';
					//while(pastMedical2.contains('br/>') || pastMedical2.contains('*-*')) {
					while(pastMedical2.indexOf('br/>') != -1 || pastMedical2.indexOf('*-*') != -1){	
						pastMedical2 = pastMedical2.replace('<br/>', '\n');
						pastMedical2 = pastMedical2.replace('*-*', "'");
					}
					document.getElementById("lungs").value = pastMedical2;
					document.getElementById("lungsPP").innerHTML = pastMedical2;
	<%			}if(followUpNoteForm.getHeart()!=null){
					String allergies1	=	"";
					allergies1 = followUpNoteForm.getHeart().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var allergies2 = '<%=allergies1%>';
					//while(allergies2.contains('br/>') || allergies2.contains('*-*')) {
					while(allergies2.indexOf('br/>') != -1 || allergies2.indexOf('*-*') != -1){		
						allergies2 = allergies2.replace('<br/>', '\n');
						allergies2 = allergies2.replace('*-*', "'");
					}
					document.getElementById("heart").value = allergies2;
					document.getElementById("heartPP").innerHTML = allergies2;
	<%			}if(followUpNoteForm.getAbdomen()!=null){
					String physicalExam1	=	"";
					physicalExam1 = followUpNoteForm.getAbdomen().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var physicalExam2 = '<%=physicalExam1%>';
					//while(physicalExam2.contains('br/>') || physicalExam2.contains('*-*')) {
					while(physicalExam2.indexOf('br/>') != -1 || physicalExam2.indexOf('*-*') != -1){
						physicalExam2 = physicalExam2.replace('<br/>', '\n');
						physicalExam2 = physicalExam2.replace('*-*', "'");
					}
					document.getElementById("abdomen").value = physicalExam2;
					document.getElementById("abdomenPP").innerHTML = physicalExam2;
	<%			}if(followUpNoteForm.getRectal()!=null){
					String hospitalCourse1	=	"";
					hospitalCourse1 = followUpNoteForm.getRectal().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var hospitalCourse2 = '<%=hospitalCourse1%>';
					//while(hospitalCourse2.contains('br/>') || hospitalCourse2.contains('*-*')) {
					while(hospitalCourse2.indexOf('br/>') != -1 || hospitalCourse2.indexOf('*-*') != -1){	
						hospitalCourse2 = hospitalCourse2.replace('<br/>', '\n');
						hospitalCourse2 = hospitalCourse2.replace('*-*', "'");
					}
					document.getElementById("rectal").value = hospitalCourse2;
					document.getElementById("rectalPP").innerHTML = hospitalCourse2;
	<%			}if(followUpNoteForm.getPelvis()!=null){
					String labResults1	=	"";
					labResults1 = followUpNoteForm.getPelvis().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var labResults2 = '<%=labResults1%>';
					//while(labResults2.contains('br/>') || labResults2.contains('*-*')) {
					while(labResults2.indexOf('br/>') != -1 || labResults2.indexOf('*-*') != -1){
						labResults2 = labResults2.replace('<br/>', '\n');
						labResults2 = labResults2.replace('*-*', "'");
					}
					document.getElementById("pelvis").value = labResults2;
					document.getElementById("pelvisPP").innerHTML = labResults2;
	<%			}if(followUpNoteForm.getExtremities()!=null){
					String radResults1	=	"";
					radResults1 = followUpNoteForm.getExtremities().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var radResults2 = '<%=radResults1%>';
					//while(radResults2.contains('br/>') || radResults2.contains('*-*')) {
					while(radResults2.indexOf('br/>') != -1 || radResults2.indexOf('*-*') != -1){
						radResults2 = radResults2.replace('<br/>', '\n');
						radResults2 = radResults2.replace('*-*', "'");
					}
					document.getElementById("extremities").value = radResults2;
					document.getElementById("extremitiesPP").innerHTML = radResults2;
	<%			}if(followUpNoteForm.getNeurological()!=null){
					String diagTests1	=	"";
					diagTests1 = followUpNoteForm.getNeurological().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var diagTests2 = '<%=diagTests1%>';
					//while(diagTests2.contains('br/>') || diagTests2.contains('*-*')) {
					while(diagTests2.indexOf('br/>') != -1 || diagTests2.indexOf('*-*') != -1){
						diagTests2 = diagTests2.replace('<br/>', '\n');
						diagTests2 = diagTests2.replace('*-*', "'");
					}
					document.getElementById("neurological").value = diagTests2;
					document.getElementById("neurologicalPP").innerHTML = diagTests2;
	<%			}if(followUpNoteForm.getTemp()!=null ){	%>
					document.getElementById("temp").value = '<%=followUpNoteForm.getTemp()%>';
					document.getElementById("tempPP").innerHTML = '<%=followUpNoteForm.getTemp()%>';
	<%			}if(followUpNoteForm.getPr()!=null ){	%>
					document.getElementById("pr").value = '<%=followUpNoteForm.getPr()%>';
					document.getElementById("prPP").innerHTML = '<%=followUpNoteForm.getPr()%>';
	<%			}if(followUpNoteForm.getRr()!=null ){	%>
					document.getElementById("rr").value = '<%=followUpNoteForm.getRr()%>';
					document.getElementById("rrPP").innerHTML = '<%=followUpNoteForm.getRr()%>';
	<%			}if(followUpNoteForm.getBp()!=null ){	%>
					document.getElementById("bp").value = '<%=followUpNoteForm.getBp()%>';
					document.getElementById("bpPP").innerHTML = '<%=followUpNoteForm.getBp()%>';
	<%			}if(followUpNoteForm.getWeight()!=null ){	%>
					document.getElementById("weight").value = '<%=followUpNoteForm.getWeight()%>';
					document.getElementById("weightPP").innerHTML = '<%=followUpNoteForm.getWeight()%>';
	<%			}if(followUpNoteForm.getHeight()!=null ){	%>
					document.getElementById("height").value = '<%=followUpNoteForm.getHeight()%>';
					document.getElementById("heightPP").innerHTML = '<%=followUpNoteForm.getHeight()%>';
	<%			}if(followUpNoteForm.getBmi()!=null ){	%>
					document.getElementById("bmi").value = '<%=followUpNoteForm.getBmi()%>';
					document.getElementById("bmiPP").innerHTML = '<%=followUpNoteForm.getBmi()%>';
	<%			}if(followUpNoteForm.getSpo2()!=null ){	%>
					document.getElementById("spo2").value = '<%=followUpNoteForm.getSpo2()%>';
					document.getElementById("spo2PP").innerHTML = '<%=followUpNoteForm.getSpo2()%>';
	<%			}
	
	
	if(followUpNoteForm.getRecommendations()!=null){
					String pastMed	=	"";
					pastMed = followUpNoteForm.getRecommendations().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var pastMed21 = '<%=pastMed%>';
					//while(pastMedical2.contains('br/>') || pastMedical2.contains('*-*')) {
					while(pastMed21.indexOf('br/>') != -1 || pastMed21.indexOf('*-*') != -1){	
						pastMed21 = pastMed21.replace('<br/>', '\n');
						pastMed21 = pastMed21.replace('*-*', "'");
					}
					document.getElementById("physianAdvice").value = pastMed21;
					
				   document.getElementById("physianAdviceCheckPP").innerHTML = pastMed21;
	<%			}
	
	if(followUpNoteForm.getPastMedicaHistory()!=null){
					String pastMedical11	=	"";
					pastMedical11 = followUpNoteForm.getPastMedicaHistory().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var pastMedical21 = '<%=pastMedical11%>';
					//while(pastMedical2.contains('br/>') || pastMedical2.contains('*-*')) {
					while(pastMedical21.indexOf('br/>') != -1 || pastMedical21.indexOf('*-*') != -1){	
						pastMedical21 = pastMedical21.replace('<br/>', '\n');
						pastMedical21 = pastMedical21.replace('*-*', "'");
					}
					document.getElementById("pr1").value = pastMedical21;
					document.getElementById("pr1PP").innerHTML = pastMedical21;
	<%			}
	
	if(followUpNoteForm.getPastSurgicalHistory()!=null){
					String pastMedical111	=	"";
					pastMedical111 = followUpNoteForm.getPastSurgicalHistory().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var pastMedical211 = '<%=pastMedical111%>';
					//while(pastMedical2.contains('br/>') || pastMedical2.contains('*-*')) {
					while(pastMedical211.indexOf('br/>') != -1 || pastMedical211.indexOf('*-*') != -1){	
						pastMedical211 = pastMedical211.replace('<br/>', '\n');
						pastMedical211 = pastMedical211.replace('*-*', "'");
					}
					document.getElementById("pr111").value = pastMedical211;
					document.getElementById("pr111PP").innerHTML = pastMedical211;
	<%			}
	
	
	if(followUpNoteForm.getProvisionalDiagnosis()!=null){
					String pastMedical1112	=	"";
					pastMedical1112 = followUpNoteForm.getProvisionalDiagnosis().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var pastMedical2112 = '<%=pastMedical1112%>';
					//while(pastMedical2.contains('br/>') || pastMedical2.contains('*-*')) {
					while(pastMedical2112.indexOf('br/>') != -1 || pastMedical2112.indexOf('*-*') != -1){	
						pastMedical2112 = pastMedical2112.replace('<br/>', '\n');
						pastMedical2112 = pastMedical2112.replace('*-*', "'");
					}
					document.getElementById("pd11").value = pastMedical2112;
					document.getElementById("pd11PP").innerHTML = pastMedical2112;
	<%			}
	
	if(followUpNoteForm.getSurgicalIntervention()!=null){
					String pastMedical1112	=	"";
					pastMedical1112 = followUpNoteForm.getSurgicalIntervention().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var pastMedical2112 = '<%=pastMedical1112%>';
					//while(pastMedical2.contains('br/>') || pastMedical2.contains('*-*')) {
					while(pastMedical2112.indexOf('br/>') != -1 || pastMedical2112.indexOf('*-*') != -1){	
						pastMedical2112 = pastMedical2112.replace('<br/>', '\n');
						pastMedical2112 = pastMedical2112.replace('*-*', "'");
					}
					document.getElementById("pd1111").value = pastMedical2112;
					document.getElementById("pd1111PP").innerHTML = pastMedical2112;
	<%			}
	
	
	if(followUpNoteForm.getLaboratory()!=null){
					String conditionAtDis1	=	"";
					conditionAtDis1 = followUpNoteForm.getLaboratory().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var conditionAtDis2 = '<%=conditionAtDis1%>';
					//while(conditionAtDis2.contains('br/>') || conditionAtDis2.contains('*-*')) {
					while(conditionAtDis2.indexOf('br/>') != -1 || conditionAtDis2.indexOf('*-*') != -1){
						conditionAtDis2 = conditionAtDis2.replace('<br/>', '\n');
						conditionAtDis2 = conditionAtDis2.replace('*-*', "'");
					}
					document.getElementById("laboratory").value = conditionAtDis2;
					document.getElementById("laboratoryPP").innerHTML = conditionAtDis2;
	<%			}if(followUpNoteForm.getRadiology()!=null){
					String medications1	=	"";
					medications1 = followUpNoteForm.getRadiology().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var medications2 = '<%=medications1%>';
					//while(medications2.contains('br/>') || medications2.contains('*-*')) {
					while(medications2.indexOf('br/>') != -1 || medications2.indexOf('*-*') != -1){
						medications2 = medications2.replace('<br/>', '\n');
						medications2 = medications2.replace('*-*', "'");
					}
					document.getElementById("radiology").value = medications2;
					document.getElementById("radiologyPP").innerHTML = medications2;
	<%			}if(followUpNoteForm.getOthers()!=null){
					String dietary1	=	"";
					dietary1 = followUpNoteForm.getOthers().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var dietary2 = '<%=dietary1%>';
					//while(dietary2.contains('br/>') || dietary2.contains('*-*')) {
					while(dietary2.indexOf('br/>') != -1 || dietary2.indexOf('*-*') != -1){	
						dietary2 = dietary2.replace('<br/>', '\n');
						dietary2 = dietary2.replace('*-*', "'");
					}
					document.getElementById("others").value = dietary2;
					document.getElementById("othersPP").innerHTML = dietary2;
	<%			}if(followUpNoteForm.getImpression()!=null){
					String conditionAtDis1	=	"";
					conditionAtDis1 = followUpNoteForm.getImpression().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var conditionAtDis2 = '<%=conditionAtDis1%>';
					//while(conditionAtDis2.contains('br/>') || conditionAtDis2.contains('*-*')) {
					while(conditionAtDis2.indexOf('br/>') != -1 || conditionAtDis2.indexOf('*-*') != -1){	
						conditionAtDis2 = conditionAtDis2.replace('<br/>', '\n');
						conditionAtDis2 = conditionAtDis2.replace('*-*', "'");
					}
					document.getElementById("impression").value = conditionAtDis2;
					document.getElementById("impressionPP").innerHTML = conditionAtDis2;
	<%			}if(followUpNoteForm.getPrevInvestigations()!=null){
					String medications1	=	"";
					medications1 = followUpNoteForm.getPrevInvestigations().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var medications2 = '<%=medications1%>';
					//while(medications2.contains('br/>') || medications2.contains('*-*')) {
					while(medications2.indexOf('br/>') != -1 || medications2.indexOf('*-*') != -1){	
						medications2 = medications2.replace('<br/>', '\n');
						medications2 = medications2.replace('*-*', "'");
					}
					document.getElementById("prevInvestigations").value = medications2;
					document.getElementById("prevInvestigationsPP").innerHTML = medications2;
	<%			}if(request.getAttribute("medListForOpFollowUp")!=null){
					String dietary1	=	request.getAttribute("medListForOpFollowUp").toString();
					%>
					var dietary2 = '<%=dietary1%>';
					//alert(dietary2);
					document.getElementById("medications").value = dietary2;
					
					document.getElementById("medicationsPP").value = dietary2;
					document.getElementById("medicationsPP").innerHTML = dietary2;
				
	<%			}if(followUpNoteForm.getFollowUpAdvice()!=null){
					String remarks1	=	"";
					remarks1 = followUpNoteForm.getFollowUpAdvice().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var remarks2 = '<%=remarks1%>';
					//while(remarks2.contains('br/>') || remarks2.contains('*-*')) {
					while(remarks2.indexOf('br/>') != -1 || remarks2.indexOf('*-*') != -1){
						remarks2 = remarks2.replace('<br/>', '\n');
						remarks2 = remarks2.replace('*-*', "'");
					}
					document.getElementById("followUpAdvice").value = remarks2;
					document.getElementById("followUpAdvicePP").innerHTML = remarks2;
	<%			}if(followUpNoteForm.getRemarks()!=null){
					String pendingInvest1	=	"";
					pendingInvest1 = followUpNoteForm.getRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					
					var pendingInvest2 = '<%=pendingInvest1%>';
					//while(pendingInvest2.contains('br/>') || pendingInvest2.contains('*-*')) {
					while(pendingInvest2.indexOf('br/>') != -1 || pendingInvest2.indexOf('*-*') != -1){
						pendingInvest2 = pendingInvest2.replace('<br/>', '\n');
						pendingInvest2 = pendingInvest2.replace('*-*', "'");
					}
					document.getElementById("remarks").value = pendingInvest2;
					document.getElementById("remarksPP").innerHTML = pendingInvest2;
	<%			}//if(followUpNoteForm.getSignedBy()!=null ){	%>
					<%-- document.getElementById("signedBy").value = '<%=followUpNoteForm.getSignedBy()%>'; --%>
	<%			//}
	if(followUpNoteForm.getGeneratedDate()!=null ){	%>
					document.getElementById("generatedDate1").value = '<%=sdf.format(followUpNoteForm.getGeneratedDate())%>';
					
	<%			}if(followUpNoteForm.getGeneratedBy()!=null ){	%>
					document.getElementById("generatedBy").value = '<%=followUpNoteForm.getGeneratedBy()%>';
	<%			}if(followUpNoteForm.getAddendumNotes()!=null){
					String addendumNotes	=	"";
					addendumNotes = followUpNoteForm.getAddendumNotes().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
					var addNote = '<%=addendumNotes%>';
					//while(addNote.contains('br/>') || addNote.contains('*-*')) {
					while(addNote.indexOf('br/>') != -1 || addNote.indexOf('*-*') != -1){	
						addNote = addNote.replace('<br/>', '\n');
						addNote = addNote.replace('*-*', "'");
					}
					document.getElementById("addendumNotes").value = addNote;
					document.getElementById("addendumNotes").readOnly = true;
					document.getElementById("addendumNotesPP").innerHTML = addNote;
					//document.getElementById('addendumNotesRow').style.display = 'table-row';
					//document.getElementById('addendumNotesPPRow').style.display = 'table-row';
	<%			}if(followUpNoteForm.getAddendumDate()!=null ){	%>
					document.getElementById("addendumDate1").value = '<%=sdfvt.format(followUpNoteForm.getAddendumDate())%>';
					document.getElementById("addendumDatePP").innerHTML = '<%=sdfvt.format(followUpNoteForm.getAddendumDate())%>';
					//document.getElementById('addendumByPPRow').style.display = 'table-row';
	<%			}if(followUpNoteForm.getAddendumBy()!=null ){	%>
					document.getElementById("addendumBy").value = '<%=followUpNoteForm.getAddendumBy()%>';
					document.getElementById("addendumByPP").innerHTML = '<%=followUpNoteForm.getAddendumBy()%>';
					//document.getElementById('addendumByPPRow').style.display = 'table-row';
					document.getElementById('addendumSignOffRow').style.display='none';
	<%			}
	
			}%>
		<%		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				EpisodeDetailsTbl ed 	=	null;
				if(request.getAttribute("episodeBean") != null) {
					ed 						=	(EpisodeDetailsTbl)request.getAttribute("episodeBean");	
					if(ed.getEmpDetailsTblAdmitingDoctor()!=null){
						admittingDoctor = util.getDoctorFullName(ed.getEmpDetailsTblAdmitingDoctor());
						admittingDocId = ed.getEmpDetailsTblAdmitingDoctor().getEmployeeId();
					}
					if(ed.getMasterDepartmentTbl()!=null){%>
						document.getElementById('consDocDeptId').value	=	'<%=ed.getMasterDepartmentTbl().getDeptId()%>';
		<%			}
					if(ed.getTatId()!=null){%>
						document.getElementById('tatId').value	=	'<%=ed.getTatId()%>';
		<%			}%>
					document.getElementById('patientID').value	=	'<%=ed.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById('episodeID').value	=	'<%=ed.getEpisodeId()%>';
		<%			if(!ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Male")) { %>
						
		<%			}
					if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getMobile()!=null ) { %>
						document.getElementById('mobileNo').value	=	'<%=ed.getPatientDetailsTbl().getMobile()%>';
		<%			}
		
		          if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getBarcode()!=null ) {
					byte[] barImage=Base64.encodeBase64(ed.getPatientDetailsTbl().getBarcode());%>
					createThumbNailForBarCode('<%=new String(barImage)%>')	
		<%			}
					if(ed.getPatientDetailsTbl().getDob()!=null){	%>
						var dob 									=	'<%=sdf.format(ed.getPatientDetailsTbl().getDob())%>';
						document.getElementById("dob").value		=	dob;
						if(dob != "") {
							//findAgeFromDOB(dob,'ageYear','ageMonth','ageDays','dob');
						}
		<%			}%>				
					document.getElementById("gend").value		=	'<%=ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
		<%			if(ed.getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(ed.getPatientDetailsTbl().getPhotoIdCard());%>
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
		<%			}else{
						if(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
						//	photoCard.setAttribute("src", "images/femaleImage.jpeg");
		<%				} else {%>
						//	photoCard.setAttribute("src", "images/maleImage.jpeg");
		<%				}
					}	%>
		<%			if(ed.getEpisodeType().equalsIgnoreCase("opd") || ed.getEpisodeType().equalsIgnoreCase("hlck") || ed.getEpisodeType().equalsIgnoreCase("proc") || ed.getEpisodeType().equalsIgnoreCase("tc")){	%>
						document.getElementById('adviceAdmissionRow').style.display = "table-row";
						document.getElementById("patId").innerHTML				=	window.opener.document.getElementById('patId').innerHTML;
						document.getElementById("patName").innerHTML			=	window.opener.document.getElementById('patName').innerHTML;
						document.getElementById("visit").innerHTML				=	window.opener.document.getElementById('visit').innerHTML;
						
						document.getElementById("years").innerHTML				=	window.opener.document.getElementById('years').innerHTML;
						document.getElementById("gender").innerHTML				=	window.opener.document.getElementById('gender').innerHTML;
						document.getElementById("bloodGroup").innerHTML			=	window.opener.document.getElementById('bloodGroup').innerHTML;
						
						document.getElementById("speciality").innerHTML			=	window.opener.document.getElementById('speciality').innerHTML;
						document.getElementById("doctor").innerHTML				=	window.opener.document.getElementById('doctor').innerHTML;
						document.getElementById("dateOfAdmission").innerHTML	=	window.opener.document.getElementById('dateOfAdmission').innerHTML;
		<%			}else{	%>
						document.getElementById("patId").innerHTML				=	window.opener.document.getElementById('patId').innerHTML;
						document.getElementById("patName").innerHTML			=	window.opener.document.getElementById('patName').innerHTML;
						document.getElementById("visit").innerHTML				=	window.opener.document.getElementById('visit').innerHTML;
						
						document.getElementById("years").innerHTML				=	window.opener.document.getElementById('years').innerHTML;
						document.getElementById("gender").innerHTML				=	window.opener.document.getElementById('gender').innerHTML;
						document.getElementById("bloodGroup").innerHTML			=	window.opener.document.getElementById('bloodGroup').innerHTML;
						
						document.getElementById("speciality").innerHTML			=	window.opener.document.getElementById('speciality').innerHTML;
						document.getElementById("doctor").innerHTML				=	window.opener.document.getElementById('doctor').innerHTML;
						document.getElementById("admittingDoctor").innerHTML	=	window.opener.document.getElementById('admittingDoctor').innerHTML;
						
						document.getElementById("dateOfAdmission").innerHTML	=	window.opener.document.getElementById('dateOfAdmission').innerHTML;
						document.getElementById("dischargeDate").innerHTML		=	window.opener.document.getElementById('dischargeDate').innerHTML;
						document.getElementById("nursingStationView").innerHTML	=	window.opener.document.getElementById('nursingStationView').innerHTML;
						document.getElementById("bedNameView").innerHTML		=	window.opener.document.getElementById('bedNameView').innerHTML;
		<%			}	%>
		
		<%		}
				if(request.getAttribute("encounterStatus")!=null && !request.getAttribute("encounterStatus").equals("") && request.getAttribute("encounterStatus").equals("close")){%>
					document.getElementById('orderSave').style			=	'display:none';
		<%			if(dischargedDate!=null && ExpiryDateCheck.dateDifference(dischargedDate)>3){%>
						document.getElementById('record').style.display='none';
						document.getElementById('signOffBtn').style.display='none';
						$('#preview').show();
			<%		}
				}
				String redgNo="";
				if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl()!=null){
					String empTypeId1	=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId().toString();
					if(user.getEmpDetailsTbl().getEmpRegNum()!=null){
						redgNo=user.getEmpDetailsTbl().getEmpRegNum().toString();
					}
					%>
					document.getElementById('redgNo').value='<%=redgNo%>';
					document.getElementById('redgNo').innerHTML='<%=redgNo%>';
					//alert(document.getElementById('redgNo').value);
					<%
					if(empTypeId1.equals("1086") || empTypeId1.equals("1106") || empTypeId1.equals("1001")){
						String loginDocName = 	"";
						if(user.getEmpDetailsTbl()!=null){
							loginDocName 	= 	util.getDoctorFullName(user.getEmpDetailsTbl());
						}%>
						document.getElementById("orderById").value				=	'<%=user.getEmpDetailsTbl().getEmployeeId()%>'
						document.getElementById("orderByName").value			=	'<%=loginDocName%>';
						document.getElementById("orderByName").readOnly			=	true;
				<%	}
				}%>
				/*var epdId=document.getElementById('episodeID').value;
				var epdType=document.getElementById('episodeType').value;
				var patId=document.getElementById('patientID').value;
				var tatId=document.getElementById('tatId').value;
				var docId=document.getElementById('consDoctorId').value;
				getServicesForPP(epdId,epdType,docId,tatId);
				getOpdDrugsForPP(epdId,epdType,docId,tatId);
				getScheduleDetailsOfPatientPP(patId,tatId);
				getFollowUpAdviceForPP(epdId,epdType,docId,tatId);*/
				//Vitals
				if(window.opener.document.getElementById('tempc')!=null && window.opener.document.getElementById('tempc').value!="" && window.opener.document.getElementById('tempc').innerHTML!=""){
					document.getElementById("temp").value =	window.opener.document.getElementById("tempc").innerHTML+" F ";
					document.getElementById("tempPP").innerHTML =	window.opener.document.getElementById("tempc").innerHTML+" F ";
				}
				if(window.opener.document.getElementById('heart')!=null && window.opener.document.getElementById('heart').value!="" && window.opener.document.getElementById('heart').innerHTML!=""){
					document.getElementById("pr").value =	window.opener.document.getElementById("heart").innerHTML+" /Min ";
					document.getElementById("prPP").innerHTML =	window.opener.document.getElementById("heart").innerHTML+" /Min ";
				}
				if(window.opener.document.getElementById('resp')!=null && window.opener.document.getElementById('resp').value!="" && window.opener.document.getElementById('resp').innerHTML!=""){
					document.getElementById("rr").value =	window.opener.document.getElementById("resp").innerHTML+" /Min ";
					document.getElementById("rrPP").innerHTML =	window.opener.document.getElementById("resp").innerHTML+" /Min ";
				}
				if(window.opener.document.getElementById('lowBP')!=null && window.opener.document.getElementById('lowBP').value!="" && window.opener.document.getElementById('lowBP').innerHTML!=""){
					document.getElementById("bp").value =	window.opener.document.getElementById("lowBP").innerHTML;
					document.getElementById("bpPP").innerHTML =	window.opener.document.getElementById("lowBP").innerHTML;
				}
				if(window.opener.document.getElementById('highBP')!=null && window.opener.document.getElementById('highBP').value!="" && window.opener.document.getElementById('highBP').innerHTML!=""){
					document.getElementById("bp").value =	document.getElementById("bp").value+"/"+window.opener.document.getElementById("highBP").innerHTML;
					document.getElementById("bpPP").innerHTML =	document.getElementById("bpPP").innerHTML+"/"+window.opener.document.getElementById("highBP").innerHTML;
				}
				if(document.getElementById("bp").value!=""){
					document.getElementById("bp").value =	document.getElementById("bp").value+" mmHg ";
					document.getElementById("bpPP").innerHTML =	document.getElementById("bp").value+"  ";
				}
				if(window.opener.document.getElementById('spo')!=null && window.opener.document.getElementById('spo').value!="" && window.opener.document.getElementById('spo').innerHTML!=""){
					document.getElementById("spo2").value =	window.opener.document.getElementById("spo").innerHTML+" % ";
					document.getElementById("spo2PP").innerHTML =	window.opener.document.getElementById("spo").innerHTML+" % ";
				}
				if(window.opener.document.getElementById('weight')!=null && window.opener.document.getElementById('weight').value!="" && window.opener.document.getElementById('weight').innerHTML!=""){
					document.getElementById("weight").value =	window.opener.document.getElementById("weight").innerHTML+" KGs ";
					document.getElementById("weightPP").innerHTML =	window.opener.document.getElementById("weight").innerHTML+" KGs ";
				}
				if(window.opener.document.getElementById('height')!=null && window.opener.document.getElementById('height').value!="" && window.opener.document.getElementById('height').innerHTML!=""){
					document.getElementById("height").value =	window.opener.document.getElementById("height").innerHTML+" Cms ";
					document.getElementById("heightPP").innerHTML =	window.opener.document.getElementById("height").innerHTML+" Cms ";
				}
				if(window.opener.document.getElementById('bmiVit')!=null && window.opener.document.getElementById('bmiVit').value!="" && window.opener.document.getElementById('bmiVit').innerHTML!=""){
					document.getElementById("bmi").value =	window.opener.document.getElementById("bmiVit").innerHTML+" ";
					document.getElementById("bmiPP").innerHTML =	window.opener.document.getElementById("bmiVit").innerHTML+" ";
				}
				document.getElementById("patNamePP").value=window.opener.document.getElementById('patName').innerHTML;
				document.getElementById("patGenderPP").value=window.opener.document.getElementById('gender').innerHTML;
				document.getElementById("patAgePP").value=window.opener.document.getElementById('years').innerHTML;
				document.getElementById("patAttndDocPP").value=window.opener.document.getElementById('doctor').innerHTML;
				document.getElementById("dischargeDatePP").value=window.opener.document.getElementById('dischargeDate').innerHTML;
				document.getElementById("dateOfAdmissionPP").value=window.opener.document.getElementById('dateOfAdmission').innerHTML;
				document.getElementById("specialityPP").value=window.opener.document.getElementById('speciality').innerHTML;
				var epType = window.opener.document.getElementById('episodeType').value;
				if(epType=="ipd"){
					document.getElementById("encounterTypePP").value = "InPatient";
				}else if(epType=="emg"){
					document.getElementById("encounterTypePP").value = "EmgPatient";
				}else if(epType=="dac"){
					document.getElementById("encounterTypePP").value = "DayCarePatient";
				}else if(epType=="hlck"){
					document.getElementById("encounterTypePP").value = "HealthChecks";
				}else if(epType=="opd"){
					document.getElementById("encounterTypePP").value = "Out Patient";
				}
				if(document.getElementById("openFrom").value!=""){
					if(document.getElementById("isSignOff").value=='yes'){
						document.getElementById('tab1').click();
						//$('#tab1').addClass('disableLink');
						$('#tab2').addClass('disableLink');
					}else{
						document.getElementById('tab3').click();
						$('#tab1').addClass('disableLink');
						$('#tab2').addClass('disableLink');
					}
					document.getElementById('recordAndSignOffBtnTbl').style.display='none';
				}else{
					document.getElementById('tab1').click();
				}
				
				
		});
		function createThumbNailForPhoto(imag){
			imag = 'data:image/png;base64,'+imag;
			photoCard.setAttribute("src", imag);
		}
		
		/*function openPrintPage(){
			w = 835;
			h = 650;
			var left 		= 	(screen.width/2)-(w/2)+85;
			var top 		= 	(screen.height/2)-(h/2)-32;
			window.open('opFollowUpNotePrint.jsp','OP Follow Up Note Print','toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=835, height=450, top='+top+', left='+left);
			
		}*/
		$('#tab1').live('click', function (event){
			//alert("click the tab1 ");
			var epdId=document.getElementById('episodeID').value;
			var epdType=document.getElementById('episodeType').value;
			var patId=document.getElementById('patientID').value;
			var tatId=document.getElementById('tatId').value;
			var docId=document.getElementById('consDoctorId').value;
			document.getElementById("laboratory").value = "";
			document.getElementById("laboratoryPP").innerHTML = "";
			document.getElementById("radiology").value = "";
			document.getElementById("radiologyPP").innerHTML = "";
			document.getElementById("medications").value = "";
			//document.getElementById("medicationsPP").innerHTML = "";
			document.getElementById("followUpAdvice").value = "";
			document.getElementById("followUpAdvicePP").innerHTML = "";
			getServicesForOPFollowUpNote(epdId,epdType,docId,tatId);
			getRecommendationsForOPFollowUpNote(epdId,epdType,docId,tatId);
			getOpdDrugsForOPFollowUpNote(epdId,epdType,docId,tatId);
			getScheduleDetailsOfPatientOPFollowUpNote(patId,tatId);
			getFollowUpAdviceForOPFollowUpNote(epdId,epdType,docId,tatId);
		});
		$('#tab3').live('click', function (event){
			//alert("click the tab3 ");
			var epdId=document.getElementById('episodeID').value;
			var epdType=document.getElementById('episodeType').value;
			var patId=document.getElementById('patientID').value;
			var tatId=document.getElementById('tatId').value;
			var docId=document.getElementById('consDoctorId').value;
			document.getElementById("laboratory").value = "";
			document.getElementById("laboratoryPP").innerHTML = "";
			document.getElementById("radiology").value = "";
			document.getElementById("radiologyPP").innerHTML = "";
			document.getElementById("medications").value = "";
			//document.getElementById("medicationsPP").innerHTML = "";
			document.getElementById("followUpAdvice").value = "";
			document.getElementById("followUpAdvicePP").innerHTML = "";
			
			getServicesForOPFollowUpNote(epdId,epdType,docId,tatId);
			getRecommendationsForOPFollowUpNote(epdId,epdType,docId,tatId);
			getOpdDrugsForOPFollowUpNote(epdId,epdType,docId,tatId);
			getFollowUpAdviceForOPFollowUpNote(epdId,epdType,docId,tatId);
			getScheduleDetailsOfPatientOPFollowUpNote(patId,tatId);
			
		});
		
		function savePage(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var tatId=document.getElementById('tatId').value;
			var opFollowUpNoteId=document.getElementById('opFollowUpNoteId').value;
			var formStatus = $('#printPreviewForm').validationEngine('validate');
			if(!formStatus) {
				return false;
			}else{
				document.getElementById('record').disabled=true;
				document.getElementById('signOffBtn').disabled=true;
				var jqxhr = $.post("clinicalOpFollowUpNoteAction.do?dispatch=saveOpFollowUpNote&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId+"&opFollowUpNoteId="+opFollowUpNoteId, $( "#printPreviewForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'OP Follow Up Note', 
						message:  responseText, 
						timeout:   3000 
					});
					getOpFollowUpNoteWhileLoad();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				}) 
			}
		}
		
		function signOffPage(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var tatId=document.getElementById('tatId').value;
			var opFollowUpNoteId=document.getElementById('opFollowUpNoteId').value;
			var formStatus = $('#printPreviewForm').validationEngine('validate');
			//Added Validation for Advice Admission
			var epType=document.getElementById("episodeType").value;
			if(epType=="opd" || epType=="hlck" || epType == "proc" || epType=="tc" ){//for OP Patients only
				if(document.getElementById('adviceAdmissionHidden').value!=""){
					if( (document.getElementById('adviceAdmissionHidden').value=="yes" && document.getElementById('adviceAdmission').value!="") || document.getElementById('adviceAdmissionHidden').value=="no"){
						formStatus = true;
					}else{
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Advice Admission', 
							message:  'Please enter Advice Admission', 
							timeout:   3000 
						});
						formStatus = false;
					}
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Advice Admission', 
						message:	'Do you want to advise Patient to be admitted?',
						timeout:   3000 
					});
					formStatus = false;
				}
			}
			//message:  'Do you want to advice admission to the patient?', 
			//End Validation
			if(!formStatus) {
				return false;
			}else{
				document.getElementById('record').style.display='none';
				document.getElementById('signOffBtn').style.display='none';
				var jqxhr = $.post("clinicalOpFollowUpNoteAction.do?dispatch=saveOpFollowUpNote&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&opFollowUpNoteId="+opFollowUpNoteId+"&tatId="+tatId, $( "#printPreviewForm" ).serialize(),{type: "data",success: function (data) {	}	})
					.done(function(responseText) { 
						$('#printPreviewForm')[0].reset();
						getOpFollowUpNoteWhileLoad();
						alert("OP Follow Up Note Saved successfully");
						disableAllFields();
						$('#preview').show();
					}) 
			}
		}
		function getOpFollowUpNoteWhileLoad(){
		
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var tatId=document.getElementById('tatId').value;
			$.ajax({
				type: "GET",
				url: "clinicalOpFollowUpNoteAction.do?dispatch=getOpFollowUpNote&episodeId="+epdId+"&patientId="+patId+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.OpFollowUpNote.length){
						$.each(data.OpFollowUpNote, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){
								document.getElementById("opFollowUpNoteId").value = data.opFollowUpNoteId;
								document.getElementById("patientsCondition").value = data.patientCondition;
								document.getElementById("patientsConditionPP").innerHTML = data.patientCondition;
								document.getElementById("generalExamination").value = data.generalExamination;
								document.getElementById("generalExaminationPP").innerHTML = data.generalExamination;
								document.getElementById("headAndNeck").value = data.headAndNeck;
								document.getElementById("headAndNeckPP").innerHTML = data.headAndNeck;
								document.getElementById("eyes").value = data.eyes;
								document.getElementById("eyesPP").innerHTML = data.eyes;
								document.getElementById("ent").value = data.ent;
								document.getElementById("entPP").innerHTML = data.ent;
								document.getElementById("lungs").value = data.lungs;
								document.getElementById("lungsPP").innerHTML = data.lungs;
								document.getElementById("heart").value = data.heart;
								document.getElementById("heartPP").innerHTML = data.heart;
								document.getElementById("abdomen").value = data.abdomen;
								document.getElementById("abdomenPP").innerHTML = data.abdomen;
								document.getElementById("rectal").value = data.rectal;
								document.getElementById("rectalPP").innerHTML = data.rectal;
								document.getElementById("pelvis").value = data.pelvis;
								document.getElementById("pelvisPP").innerHTML = data.pelvis;
								document.getElementById("extremities").value = data.extremities;
								document.getElementById("extremitiesPP").innerHTML = data.extremities;
								document.getElementById("neurological").value = data.neurological;
								document.getElementById("neurologicalPP").innerHTML = data.neurological;
								document.getElementById("temp").value = data.temp;
								document.getElementById("tempPP").innerHTML = data.temp;
								document.getElementById("pr").value = data.pr;
								document.getElementById("prPP").innerHTML = data.pr;
								document.getElementById("rr").value = data.rr;
								document.getElementById("rrPP").innerHTML = data.rr;
								document.getElementById("bp").value = data.bp;
								document.getElementById("bpPP").innerHTML = data.bp;
								document.getElementById("weight").value = data.weight;
								document.getElementById("weightPP").innerHTML = data.weight;
								document.getElementById("height").value = data.height;
								document.getElementById("heightPP").innerHTML = data.height;
								document.getElementById("bmi").value = data.bmi;
								document.getElementById("bmiPP").innerHTML = data.bmi;
								document.getElementById("spo2").value = data.spo2;
								document.getElementById("spo2PP").innerHTML = data.spo2;
								document.getElementById("laboratory").value = data.laboratory;
								document.getElementById("laboratoryPP").innerHTML = data.laboratory;
								document.getElementById("radiology").value = data.radiology;
								document.getElementById("radiologyPP").innerHTML = data.radiology;
								document.getElementById("recommendations").value = data.recommendations;
								document.getElementById("recommendationsPP").innerHTML = data.recommendations;
								document.getElementById("others").value = data.others;
								document.getElementById("othersPP").innerHTML = data.others;
								document.getElementById("impression").value = data.impression;
								document.getElementById("impressionPP").innerHTML = data.impression;
								document.getElementById("prevInvestigations").value = data.prevInvestigations;
								document.getElementById("prevInvestigationsPP").innerHTML = data.prevInvestigations;
								document.getElementById("medications").value = data.medications;
								
								document.getElementById("medicationsPP").innerHTML = data.medications;
								document.getElementById("followUpAdvice").value = data.followUpAdvice;
								document.getElementById("followUpAdvicePP").innerHTML = data.followUpAdvice;
								document.getElementById("remarks").value = data.remarks;
								document.getElementById("remarksPP").innerHTML = data.remarks;
								document.getElementById("date1").value = data.followUpDate; 
								document.getElementById("DateRowPP").innerHTML = data.followUpDate; 
								//document.getElementById("signedBy").value = data.signedBy;
								document.getElementById("signOff").value = data.signOff;
								document.getElementById("generatedBy").value = data.genBy;
								document.getElementById("generatedDate1").value = data.genDate;
								//Addendum
								document.getElementById("addendumNotes").value = data.addendumNotes;
								document.getElementById("addendumNotesPP").innerHTML = data.addendumNotes;
								document.getElementById("addendumBy").value = data.addendumBy;
								document.getElementById("addendumByPP").innerHTML = data.addendumBy;
								document.getElementById("addendumDate1").value = data.addendumDate;
								document.getElementById("addendumDatePP").innerHTML = data.addendumDate;
								
								document.getElementById("pr1").value = data.pr1;
								document.getElementById("pr1PP").innerHTML = data.pr1;
								
								document.getElementById("pr111").value = data.pr111;
								document.getElementById("pr111PP").innerHTML = data.pr111;
								
								document.getElementById("pd11").value = data.pd11;
								document.getElementById("pd11PP").innerHTML = data.pd11;
								
								document.getElementById("pd1111").value = data.pd1111;
								document.getElementById("pd1111PP").innerHTML = data.pd1111;
							
							//}
						});
					}
				}
			});
		}
		function disableAllFields(){
			document.getElementById("date1").readOnly = true;
			$('#date1').datepicker("destroy");
			document.getElementById("patientsCondition").readOnly = true;
			document.getElementById("generalExamination").readOnly = true;
			document.getElementById("headAndNeck").readOnly = true;
			document.getElementById("eyes").readOnly = true;
			document.getElementById("ent").readOnly = true;
			document.getElementById("lungs").readOnly = true;
			document.getElementById("heart").readOnly = true;
			document.getElementById("abdomen").readOnly = true;
			document.getElementById("rectal").readOnly = true;
			document.getElementById("pelvis").readOnly = true;
			document.getElementById("extremities").readOnly = true;
			document.getElementById("neurological").readOnly = true;
			document.getElementById("temp").readOnly = true;
			document.getElementById("pr").readOnly = true;
			document.getElementById("rr").readOnly = true;
			document.getElementById("bp").readOnly = true;
			document.getElementById("weight").readOnly = true;
			document.getElementById("height").readOnly = true;
			document.getElementById("bmi").readOnly = true;
			document.getElementById("spo2").readOnly = true;
			document.getElementById("laboratory").readOnly = true;
			document.getElementById("radiology").readOnly = true;
			document.getElementById("recommendations").readOnly = true;
			document.getElementById("others").readOnly = true;
			document.getElementById("impression").readOnly = true;
			document.getElementById("prevInvestigations").readOnly = true;
			document.getElementById("medications").readOnly = true;
			document.getElementById("followUpAdvice").readOnly = true;
			document.getElementById("remarks").readOnly = true;
			//document.getElementById("signedBy").readOnly = true;
			if(document.getElementById("addendumNotes").value!=""){
				document.getElementById("addendumNotes").readOnly = true;
			}
			
		}
		
		
		function capitalizeSentences(id){
			var capText1 = document.getElementById(""+id+"").value;
			var capText = "";
			if(capText1!= null && capText1!=""){
				var lastChar = capText1[capText1.length -1];
				if(lastChar=="."){
					capText = capText1.slice("",-1);
				}else{
					capText = capText1;
				}
				var allCaps = false;//document.getElementById("allCaps").checked
				//var capLock = true;//convert to small words
				var capLock = false;//convert to as it is i.e without checks upper and lower case letters
				if(capLock == 1 || capLock == true){
					capText = capText.toLowerCase();
				}
				if(allCaps == 1 || allCaps == true){
					capText = capText.replace(/\n/g,". [-<br>-] ");
					var wordSplit = ' ';
				}else{
					capText = capText.replace(/\.\n/g,".[-<br>-]. ");
					capText = capText.replace(/\.\s\n/g,". [-<br>-]. ");
					var wordSplit = '. ';
				}
				var wordArray = capText.split(wordSplit);
				var numWords = wordArray.length;
				for(x=0;x<numWords;x++) {
					wordArray[x] = wordArray[x].replace(wordArray[x].charAt(0),wordArray[x].charAt(0).toUpperCase());
					if(allCaps == 1 || allCaps == true){
						if(x==0) {
							capText = wordArray[x]+" ";
						}else if(x != numWords -1){
							capText = capText+wordArray[x]+" ";
						}else if(x == numWords -1){
							capText = capText+wordArray[x];
						}
					}else{
						if(x==0) {
							capText = wordArray[x]+". ";
						}else if(x != numWords -1){
							capText = capText+wordArray[x]+". ";
						}else if(x == numWords -1){
							capText = capText+wordArray[x];
						}
					}
				}
				if(allCaps == 1 || allCaps == true){
					capText = capText.replace(/\.\s\[-<br>-\]\s/g,"\n");
					capText = capText.replace(/\.\s\[-<br>-\]/g,"\n");
				}else{
					capText = capText.replace(/\[-<br>-\]\.\s/g,"\n");
				}
				capText = capText.replace(/\si\s/g," I ");      	
				document.getElementById(""+id+"").value = capText;
			}
		}
		
		function Validate(event) {
                                var regex = new RegExp("[a-z 0-9-+\/|.,()@#&=:;%]");
                                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                                if (!regex.test(key)) {
                                        event.preventDefault();
                                        return false;
                                }
                        }
		
		
		function signOffForAddendum() {
			if(document.getElementById('addendumNotes').value!=""){
				document.getElementById("addendumSignOff").disabled=true;
				var jqxhr = $.post("clinicalOpFollowUpNoteAction.do?dispatch=saveAddendumNoteForOPFollowUpNote&opFollowUpNoteId="+document.getElementById('opFollowUpNoteId').value+"&addendumNotes="+document.getElementById('addendumNotes').value,$( "#printPreviewForm" ).serialize(), {type: "data",success: function (data) {	}	})
								.done(function(responseText) {
									if(responseText!=""){
										$('#printPreviewForm')[0].reset();
										getOpFollowUpNoteWhileLoad();
										alert(responseText);
										disableAllFields();
										//$('#preview').show();
										document.getElementById("addendumSignOff").disabled=false;
										document.getElementById("addendumSignOff").style.display="none";
										document.getElementById("addendumNotesPPRow").style.display="none";
										document.getElementById("addendumByPPRow").style.display="none";
									}else{
										jQuery.blockUI({ 
											theme:     true, 
											title:    'OP Follow Up Note Addendum', 
											message:  'Failed to Save Addendum Note', 
											timeout:   3000 
										});
									}
								})
			}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Addendum Note', 
					message:  'Please Enter Addendum Note', 
					timeout:   3000 
				});
			}				
		}
		
		//code start here
                function createThumbNailForBarCode(imag){
				imag = 'data:image/png;base64,'+imag;
				//alert("data===="+ imag);
				bCode.setAttribute("src", imag);
			}
		//code start here

		
	</script>
</head>
<body>
	<div id="content">
		<div id="wrapper1">
				<div style="" id="titletxt">
					<h3>OP Note</h3>
				</div>
				<%	if(ed!=null && ed.getEpisodeType()!=null){
			if(ed.getEpisodeType().equalsIgnoreCase("opd") || ed.getEpisodeType().equalsIgnoreCase("hlck") || ed.getEpisodeType().equalsIgnoreCase("proc") || ed.getEpisodeType().equalsIgnoreCase("tc")){%>
				<table width="100%">
					<tr>
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr align="left">
										<td width="10%">Patient Name</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
										<td width="10%">Encounter ID</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
										<td width="20%" rowspan="3" align="right"><div id="photoCard1" >
										<img id="photoCard" width="80" height="80"></div></td>
									</tr>
									<tr align="left">
										<td>Age</td>
										<td>:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
										<td>Gender </td>
										<td>:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
										<td>Blood Group</td>
										<td>:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr align="left">
										<td>Speciality</td>
										<td>:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
										<td>Consulting Doctor</td>
										<td>:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
										<td>Visit Date</td>
										<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
									</tr>
								</table>
							</div>
							<div id="patientbannerRight" class="patientbannerRight"></div>
						</td>
					</tr>
				</table>
<%			}else{%>
				<table width="100%">
					<tr>
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr align="left">
										<td width="10%">Patient Name</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
										<td width="10%">Encounter ID</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
										<td rowspan="3" valign="middle"></td>
										<td width="20%" rowspan="3" align="right" style="padding-top:5px"><div id="photoCard" ><img id="photoCard" width="80" height="80"></div></td>
									</tr>
									<tr align="left">
										<td>Age</td>
										<td>:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
										<td>Gender </td>
										<td>:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
										<td>Blood Group</td>
										<td>:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr align="left">
										<td>Speciality</td>
										<td>:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
										<td>Attending Doctor</td>
										<td>:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
										<td>Admitting Doctor</td>
										<td>:&nbsp;&nbsp;<strong><label id="admittingDoctor" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr align="left"> 
										<td>Date of Admission</td>
										<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
										<td>Discharge Date</td>
										<td>:&nbsp;&nbsp;<strong><label id="dischargeDate" value=""></label></strong></td>
										<td width="11%">Nursing Station/Bed</td>
										<td>:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong> / <strong><label id="bedNameView" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
									</tr>
								</table>
							</div>
							<div id="patientbannerRight" class="patientbannerRight"></div>
						</td>
					</tr>
				</table>
<%			}
		}%>
		
		<table width="100%" id="recordAndSignOffBtnTbl">
			<tr>
				<td  align="right" width="95%">
					<input type="button" name="record" id="record" value="Record" style=" background-color: #00FF00; " onclick="savePage()"/>
				</td>
				<td  align="left" >
					<input type="button" name="signOffBtn" id="signOffBtn" value="Sign Off" style=" background-color: #00FF00; " onclick="signOffPage()"/>
				</td>
			</tr>
		</table>
			
		<div class="webfx-main-body">
			<!-- begin tab pane -->
			<div class="tab-pane" id="article-tab">
				<script type="text/javascript">tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );</script>
				<!--  BEGIN OF CHEIF COMPLAINTS  -->
				<div class="tab-page" id="note_page" >
					<h2 id="tab1" class="tab">OP Note</h2>
					<script type="text/javascript">tabPane.addTabPage( document.getElementById( "note_page" ) );</script>
					<form id="printPreviewForm" name="printPreviewForm" method="POST" >
					<table width="100%" border="0">
						<tr id="mainRow">
							<td colSpan="3">
								<fieldset class="step"><legend>OP Note</legend></fieldset>
							</td>
						</tr>
						<tr>
							<td width="25%">Chief Complaint</td>
							<td width="10%" ><b>:</b></td>
							<td><textarea id="patientsCondition" name="patientsCondition" rows="3" cols="50" onclick="startR()" onBlur="capitalizeSentences('patientsCondition'); stopR()"  ></textarea></td>
						</tr>
						
						<tr>
							<td width="25%">Past Medical History</td>
							<td width="10%" ><b>:</b></td>
							<td><textarea id="pr1" name="pr1" rows="3" cols="50"  onclick="startRpr1()" onBlur="capitalizeSentences('pr1');stopRpr1();" ></textarea></td>
						</tr>
						
						<tr>
							<td width="25%">Past Surgical History</td>
							<td width="10%" ><b>:</b></td>
							<td><textarea id="pr111" name="pr111" rows="3" cols="50" onclick="startRpr111()" onBlur="capitalizeSentences('pr111');stopRpr111();" ></textarea></td>
						</tr>
					

						<tr id="mainRow">
							<td colSpan="3">
								<fieldset class="step"><legend>Physical Examination</legend></fieldset>
							</td>
						</tr>
						<tr>
							<td>General Examination</td>
							<td><b>:</b></td>
							<td><textarea id="generalExamination" name="generalExamination"  rows="3" cols="50" onclick="startRGE()" onBlur="capitalizeSentences('generalExamination');stopRGE();" ></textarea></td>
						</tr>
						<tr>
							<td>Head & Neck</td>
							<td><b>:</b></td>
							<td><textarea id="headAndNeck" name="headAndNeck"  rows="3" cols="50" onclick="startHeadAndNeack()" onBlur="capitalizeSentences('headAndNeck');stopHeadAndNeack();"></textarea></td>
						</tr>
						<tr>
							<td>Eyes</td>
							<td><b>:</b></td>
							<td><textarea id="eyes" name="eyes" rows="3" cols="50" onclick="startEyes()" onBlur="capitalizeSentences('eyes');stopEyes();"></textarea></td>
						</tr>
						<tr>
							<td>ENT</td>
							<td><b>:</b></td>
							<td><textarea id="ent" name="ent" rows="3" cols="50" onclick="startEnt()" onBlur="capitalizeSentences('ent');stopEnt();"></textarea></td>
						</tr>
						<tr>
							<td>Lungs</td>
							<td><b>:</b></td>
							<td><textarea id="lungs" name="lungs" rows="3" cols="50"  onclick="startLungs()" onBlur="capitalizeSentences('lungs');stopLungs();"></textarea></td>
						</tr>
						<tr>
							<td>Heart</td>
							<td><b>:</b></td>
							<td><textarea id="heart" name="heart" rows="3" cols="50" onclick="startHeart()" onBlur="capitalizeSentences('heart');stopHeart();"></textarea></td>
						</tr>
						<tr>
							<td>Abdomen</td>
							<td><b>:</b></td>
							<td><textarea id="abdomen" name="abdomen" rows="3" cols="50" onclick="startAbdomen()" onBlur="capitalizeSentences('abdomen');stopAbdomen();"></textarea></td>
						</tr>
						<tr>
							<td>Rectal</td>
							<td><b>:</b></td>
							<td><textarea id="rectal" name="rectal"  rows="3" cols="50" onclick="startRectal()" onBlur="capitalizeSentences('rectal');stopRectal();"></textarea></td>
						</tr>
						<tr>
							<td>Pelvis</td>
							<td><b>:</b></td>
							<td><textarea id="pelvis" name="pelvis"  rows="3" cols="50" onclick="startPelvis()" onBlur="capitalizeSentences('pelvis');stopPelvis();"></textarea></td>
						</tr>
						<tr>
							<td>Extremities</td>
							<td><b>:</b></td>
							<td><textarea id="extremities" name="extremities"  rows="3" cols="50" onclick="startExtremities()" onBlur="capitalizeSentences('extremities');stopExtremities();"></textarea></td>
						</tr>
						<tr>
							<td>Neurological</td>
							<td><b>:</b></td>
							<td><textarea id="neurological" name="neurological"  rows="3" cols="50" onclick="startNeurological()" onBlur="capitalizeSentences('neurological');stopNeurological();"></textarea></td>
						</tr>
						<tr id="vitalParametersRow">
							<td colSpan="3">
								<fieldset class="step"><legend>Vital Parameters</legend></fieldset>
							</td>
						</tr>
						<tr>
							<td>Temp</td>
							<td><b>:</b></td>
							<td><input type="text" id="temp" name="temp"  maxlength="10"  onkeypress="return Validate(event);" /></td>
						</tr>
						<tr>
							<td>PR</td>
							<td><b>:</b></td>
							<td><input type="text" id="pr" name="pr" maxlength="6"   onkeypress="return Validate(event);"  /></td>
						</tr>
						<tr>
							<td>RR</td>
							<td><b>:</b></td>
							<td><input type="text" id="rr" name="rr" maxlength="6" onkeypress="return Validate(event);"  /></td>
						</tr>
						<tr>
							<td>BP</td>
							<td><b>:</b></td>
							<td><input type="text" id="bp" name="bp"   maxlength="6" onkeypress="return Validate(event);" /></td>
						</tr>
						<tr>
							<td>Weight</td>
							<td><b>:</b></td>
							<td><input type="text" id="weight" name="weight"  maxlength="5" onkeypress="return Validate(event);"   /></td>
						</tr>
						<tr>
							<td>Height</td>
							<td><b>:</b></td>
							<td><input type="text" id="height"  maxlength="5" name="height" onkeypress="return Validate(event);" /></td>
						</tr>
						<tr>
							<td>BMI</td>
							<td><b>:</b></td>
							<td><input type="text" id="bmi" name="bmi" maxlength="5" onkeypress="return Validate(event);"   /></td>
						</tr>
						<tr>
							<td>SPO2</td>
							<td><b>:</b></td>
							<td><input type="text" id="spo2" name="spo2" maxlength="6" onkeypress="return Validate(event);" /></td>
						</tr>
						
						<tr>
							<td width="25%">Provisional Diagnosis</td>
							<td width="10%" ><b>:</b></td>
							<td><textarea id="pd11" name="pd11" rows="3" cols="50" onclick="startRPD()" onBlur="capitalizeSentences('patientsCondition');stopRPD();" ></textarea></td>
						</tr>
						
						<tr id="planOfCareRow" style="display:none">
							<td colSpan="3">
								<fieldset class="step"><legend>Plan of Care</legend></fieldset>
							</td>
						</tr>
						
						
						
						<tr>
							<td width="25%">Surgical Intervention</td>
							<td width="10%" ><b>:</b></td>
							<td><textarea id="pd1111" name="pd1111" rows="3" cols="50"  onclick="startRpd1111()" onBlur="capitalizeSentences('patientsCondition');stopRpd1111()" ></textarea></td>
						</tr>
						
						<tr style="display:none">
							<td>Laboratory</td>
							<td><b>:</b></td>
							<td><textarea id="laboratory" name="laboratory"  rows="3" cols="50" onBlur="capitalizeSentences('laboratory');" ></textarea></td>
						</tr>
						<tr style="display:none">
							<td>Radiology</td>
							<td><b>:</b></td>
							<td><textarea id="radiology" name="radiology"  rows="3" cols="50" onBlur="capitalizeSentences('radiology');"></textarea></td>
						</tr>
						<tr style="display:none">
							<td>Recommendations/Nutritional Advice</td>
							<td><b>:</b></td>
							<td><textarea id="recommendations" name="recommendations"  rows="3" cols="50" onBlur="capitalizeSentences('recommendations');"></textarea></td>
						</tr>
						<tr>
							<td>Others</td>
							<td><b>:</b></td>
							<td><textarea id="others" name="others" rows="3" cols="50" onclick="startROthers()" onBlur="capitalizeSentences('others');stopROthers()"></textarea></td>
						</tr>
						<tr>
							<td>Impression</td>
							<td><b>:</b></td>
							<td><textarea id="impression" name="impression" rows="3" cols="50" onclick="startRImpression()" onBlur="capitalizeSentences('impression');stopRImpression();"></textarea></td>
						</tr>
						<tr>
							<td>Previous Investigations (External)</td>
							<td><b>:</b></td>
							<td><textarea id="prevInvestigations" name="prevInvestigations" rows="3" cols="50" onclick="startRPE()" onBlur="capitalizeSentences('prevInvestigations');stopRPE()"></textarea></td>
						</tr>
						<tr style="display:none">
							<td>Medications</td>
							<td><b>:</b></td>
							<td><textarea id="medications" name="medications" rows="3" cols="50" onBlur="capitalizeSentences('medications');"></textarea></td>
						</tr> 
						<tr style="display:none">
							<td>Follow Up Advice</td>
							<td><b>:</b></td>
							<td><textarea id="followUpAdvice" name="followUpAdvice" rows="3" cols="50" onBlur="capitalizeSentences('followUpAdvice');"></textarea></td>
						</tr>
						<tr>
							<td>Remarks</td>
							<td><b>:</b></td>
							<td><textarea id="remarks" name="remarks"  rows="3" cols="50"  onclick="startRemarks()"  onBlur="capitalizeSentences('remarks');stopRemarks();"></textarea></td>
						</tr>
						<tr>
							<td colSpan="3">
								<fieldset class="step"><legend>Follow up Date </legend></fieldset>
							</td>
						</tr>
						<tr >
							<td>Date</td>
							<td><b>:</b></td>
							<td><input type="text" id="date1" name="date1" class="input_field_large text-input datepicker"/></td>
						</tr>
						<!-- <tr>
							<td>This note is electronically signed by<span class="mandatory">*</span></td>
							<td><b>:</b></td>
							<td><input type="text" id="signedBy" name="signedBy" class="input_field_large validate[required]"/></td>
						</tr> -->
						<tr id="addendumNotesRow" style="display:none">
							<td>Addendum Notes</td>
							<td><b>:</b></td>
							<td><textarea id="addendumNotes" name="addendumNotes" rows="3" cols="50" onBlur="capitalizeSentences('addendumNotes');"></textarea></td>
						</tr>
						<tr id="addendumSignOffRow" style="display:none">
							<td align="right" colSpan="3">
								<input type="button" id="addendumSignOff" name="addendumSignOff" value="SignOff" onClick="signOffForAddendum()"/>
							</td>
						</tr>
						<!-- <tr>
							<td align="right" colSpan="3">
								<input type="button" id="record" name="record" value="Record" onClick="savePage()"/>
								<input type="button" id="signOffBtn" name="signOffBtn" value="Sign Off" onClick= "signOffPage()" />
								<input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()" style="display:none"/>
							</td>
						</tr>-->
						<tr>
							<input type="hidden" name="signOff" id="signOff" />
							<input type="hidden" name="openFrom" id="openFrom" value="<%=openFrom%>" />
							<input type="hidden" name="opFollowUpNoteId" id="opFollowUpNoteId" />
							<input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
							<input type="hidden" name="mobileNo" id="mobileNo"  />
							<input type="hidden" maxlength="10" name="episodeID" id="episodeID" value="<%=epdId%>" />
							<input type="hidden" name="maritalStatus" id="maritalStatus" value="<%="status" %>"/>
							<input type="hidden" name="dob" id="dob" value=""/>
							<input type="hidden" name="ageYear" id="ageYear" value=""/>
							<input type="hidden" name="ageMonth" id="ageMonth" value=""/>
							<input type="hidden" name="ageDays" id="ageDays" value=""/>
							<input type="hidden" name="consDoctorId" id="consDoctorId" value="<%=consDocId%>"/>
							<input type="hidden" name="consDoctorName" id="consDoctorName" value="<%=consDocName%>"/>
							<input type="hidden" name="gend" id="gend" value=""/>
							<input type="hidden" id="consDocDeptId" name="consDocDeptId" />
							<input type="hidden" name="episodeType" id="episodeType" value="<%=epdType%>"/>
							<input type="hidden" name="" id="patNamePP"/>
							<input type="hidden" name="patAgePP" id="patAgePP" />
							<input type="hidden" name="patGenderPP" id="patGenderPP" />
							<input type="hidden" name="patAttndDocPP" id="patAttndDocPP" />
							<input type="hidden" name="dateOfAdmissionPP" id="dateOfAdmissionPP" />
							<input type="hidden" name="specialityPP" id="specialityPP" />
							<input type="hidden" name="encounterTypePP" id="encounterTypePP" />
							<input type="hidden" name="dischargeDatePP" id="dischargeDatePP" />
							<input type="hidden" name="generatedBy" id="generatedBy" />
							<input type="hidden" name="generatedDate1" id="generatedDate1" />
							<input type="hidden" name="isSignOff" id="isSignOff" />
							<input type="hidden" name="addendumBy" id="addendumBy" value="" />
							<input type="hidden" name="addendumDate1" id="addendumDate1" />
							<input type="hidden" name="purpose" id="purpose" value="<%=purpose%>" />
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						</tr>
					</table>
				</form>
				</div>
				<div class="tab-page" id="plan_of_care_page" >
					<h2 id="tab2" class="tab">Plan Of Care</h2>
					<script type="text/javascript">tabPane.addTabPage( document.getElementById( "plan_of_care_page" ) );</script>
					<script>
									$('#orderByResetBtn').live('click', function (event) {
										document.getElementById('orderById').value="";
										document.getElementById('orderByName').value="";
										document.getElementById('orderByName').readOnly=false;
									});

									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#orderByName" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchDoctorsForOrderingInClinicalRecord",
											select: function( event, ui ) {
												$( "#orderByName" ).val( ui.item.name);
												$( "#orderById" ).val( ui.item.id);
												document.getElementById("orderByName").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("orderByName").value='';
													document.getElementById("orderById").value='';
													return false;
												}else{
													document.getElementById("orderByName").readOnly=true;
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
											.append( "<a>" + item.name +"</a>" )
											.appendTo( ul );
											
										};	
									});


									function resetServiceValue(){
										document.getElementById('serviceId').value="";
										document.getElementById('serviceName').value="";
										document.getElementById('serviceName').readOnly=false;
									}
									function displayFavourate(){	
										var url='favouritesDisplaySFS.jsp';
										var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:800;');
									
									}
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#serviceName" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchServicesForClinicalRecord",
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
											.append( "<a>" + item.matName +"=>"+item.matGrpName+"=>"+item.matDeptName+"</a>" )
											.appendTo( ul );
											
										};	
									});

									function getServicePriceandUOM() {
										if(document.getElementById("patientID").value==""){
											alert("select Patient ID");
											resetServiceValue();
											return false;
										} 
										var str			=	document.getElementById('serviceId').value;
										if(str == "") {
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Clinical Record', 
												message:  'Select Service', 
												timeout:   2000 
											});
											return false;
										}
										var epType=document.getElementById("episodeType").value;
										if(str=='CHHC0000059' && (epType=='ipd' || epType=='emg' || epType=='dac')){
											getHelthCheckPriceForClinical(str,"","","",$('#patientID').val(),$('#episodeID').val(),"","");
											//getHelthCheckPriceForClinical(str,payerName,name,payerGrp,rateType,interPatCat);
										}else {
											if(str=='CHHC0000059'){
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Clinical Record', 
													message:  'This Service Cannot be Added For this Episode Type', 
													timeout:   2000 
												});
												return false;
											}else{
												getServicePrice(str,"","","",$('#patientID').val(),$('#episodeID').val(),"","");
											}
										}
									}
									
									function addServiceRows(result) {
										jQuery.unblockUI();
										var orderedItems	=	document.getElementById('previousOrders').value;
										var items			=	result.split("#");
										var n 				= 	orderedItems.indexOf(items[4]);
										var preViousFalg	=	false;
										var currentFalg		=	false;
										if(parseInt(n)>=0){
											preViousFalg=true;
										}
										var tblLength=document.getElementById('serviceTblLength').value;
										for(var i=1;i<=tblLength;i++){
											if(document.getElementById('service'+i).value == items[4]){
												currentFalg=true;
											}
										}
										if(preViousFalg || currentFalg){
											$('<div></div>').appendTo('body')
												.html('<div><h6><br> Service has been ordered. Do you want to add it?</h6></div>')
												.dialog({
													modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
													width: 'auto', resizable: false,
													buttons: {
														Yes: function () {
															$(this).remove();
															adjustServiceTable(result);
														},
														No: function () {
															$(this).dialog("close");
															resetServiceValue();
														}
													},
													close: function (event, ui) {
														$(this).remove();
														resetServiceValue();
													}
												});
										}else{
											adjustServiceTable(result);
										}
									}
									function placeOrder(result,rowNo){
										document.getElementById("serviceTbl").style.display ="table";
										var items		=	result.split("#");
										var mlastRow	=	document.getElementById('serviceTbl').rows.length;
										var tbl 		= 	document.getElementById('serviceTbl');
										//var lastRow 	= 	tbl.rows.length;
										// if there's no header row in the table, then iteration = lastRow + 1
										//console.log('---in add---'+rowNo);
										var lastRow		=	rowNo;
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
											var textNode = document.createTextNode('Quantity');
											cell02.appendChild(textNode);
											var cell22 = row.insertCell(5);
											cell22.style =	'display:none';
											var textNode = document.createTextNode('UOM');
											cell22.appendChild(textNode);
											var cell03 = row.insertCell(6);
											cell03.style =	'display:none';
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
											var textNode = document.createTextNode('Calc');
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
										if(items[19] != "ZER1" && items[19] != "ZLEI") {
											var el4 	= 	document.createTextNode(items[5]);
											cell4.appendChild(el4);
										} else {  
											var el4=document.createElement("div");
											var alink = document.createElement("a");
											alink.id="link"+iteration;
											//alink.href = "#";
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
										if(items[0]!='172'){
											cell6.style =	'display:table-column';
										}
										if(items[19]!='ZSUR'){
											var el6		 	= 	document.createElement('input');
											el6.className	=	'input_field_text';
											el6.type		=	'text';
											el6.style		=   'width:40px';
											el6.name 		= 	'frequency' + iteration;
											el6.id 			= 	'frequency' + iteration;
											if(items[0] == "1014") {
												el6.readOnly=	true;
											}
											el6.value		=	'1';
											el6.size 		= 	5;
											el6.maxLength 	= 	3;
											el6.className	=	"input_field_mdropdown validate[required,custom[onlyNumbers]]";	
											cell6.appendChild(el6);
										}
										var cell7 		= 	row.insertCell(5);
										cell7.style =	'display:none';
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
										cell8.style =	'display:none';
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
										var cell12 		= 	row.insertCell(10);
										if(items[19]=='ZSUR'){
												
											var el121 		= 	document.createElement('input');
											el121.type 		= 	'checkbox';
											el121.name 		= 	'calcFee' ;
											el121.id 		= 	'calcFee' + iteration;
											el121.value		=	iteration;
											el121.setAttribute('class','validate[minCheckbox[1],maxCheckbox[1]] checkbox');
											cell12.appendChild(el121);
										}
										//<input class=" type="checkbox" name="group[group]" id="maxcheck1" value="5"/>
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
										resetServiceValue();
										$("#orderForm").validationEngine();
									}
									
									function adjustServiceTable(result) {
										var tbl 		= 	document.getElementById('serviceTbl');
										var length  	= 	tbl.rows.length;
										if(parseInt(length)==0){
											placeOrder(result,0);
											document.getElementById('serviceTblLength').value	=	1;
										}else if(parseInt(length)==1){
											placeOrder(result,1);
											document.getElementById('serviceTblLength').value	=	1;
										}else{
											var items		=	result.split("#");
											var groupId		=	items[0];
											var rowNo=0,rowNo1=0;
											if(parseInt(groupId) ==	29){
												for(var j=1;j<parseInt(length);j++){
													if(document.getElementById("serviceGroup"+j).value=="29"){
														rowNo	=	j;
													}
												}
												if(rowNo==0){
													rowNo	=	1;
												}else{
													rowNo	=	rowNo+1;
												}
											}else if(parseInt(groupId) ==	38){
												for(var j=1;j<parseInt(length);j++){
													if(document.getElementById("serviceGroup"+j).value=="38"){
														rowNo	=	j;
													}else if(document.getElementById("serviceGroup"+j).value=="29"){
														rowNo1	=	j;
													}
												}
												if(rowNo==0){
													if(parseInt(rowNo1)>0){
														rowNo	=	parseInt(rowNo1)+1;
													}else{
														rowNo	=	1;
													}
												}else{
													rowNo	=	rowNo+1;
												}
											}else{
												rowNo	=	length;
											}
											if(parseInt(rowNo)<parseInt(length)){
												for(var i=parseInt(length)-1;i>=parseInt(rowNo);i--) {
													(function(i) {
														var j	=	i+1;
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
														document.getElementById('serviceCode' + i).id		=	'serviceCode' + j;
														document.getElementById('serviceCode' + j).name		=	'serviceCode' + j;
														document.getElementById('serviceAlias' + i).id		=	'serviceAlias' + j;
														document.getElementById('serviceAlias' + j).name	=	'serviceAlias' + j;
														document.getElementById('serPackId' + i).id			=	'serPackId' + j;
														document.getElementById('serPackId' + j).name		=	'serPackId' + j;
														document.getElementById('servicePrice' + i).id		=	'servicePrice' + j;
														document.getElementById('servicePrice' + j).name	=	'servicePrice' + j;
														if(document.getElementById("matMtposMara"+i).value!="ZSUR"){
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
															document.getElementById('serPriority' + i).id		=	'serPriority' + j;
															document.getElementById('serPriority' + j).name		=	'serPriority' + j;
														}else{
															document.getElementById('calcFee' + i).id			=	'calcFee' + j;
															document.getElementById('calcFee' + j).name			=	'calcFee' ;
														}
														document.getElementById('matBillHeadsCode' + i).id		=	'matBillHeadsCode' + j;
														document.getElementById('matBillHeadsCode' + j).name	=	'matBillHeadsCode' + j;
														document.getElementById('matMtposMara' + i).id			=	'matMtposMara' + j;
														document.getElementById('matMtposMara' + j).name		=	'matMtposMara' + j;
														
														document.getElementById('ServcDel' + i).id			=	'ServcDel' + j;
														document.getElementById('ServcDel' + j).name		=	'ServcDel' + j;
														document.getElementById('serSno' + i).id			=	'serSno' + j;
														document.getElementById('serSno' + j).name			=	'serSno' + j;
														document.getElementById('serSno' + j).innerHTML 	=	j;
														document.getElementById('ServcDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j)};
													}(i));
												}
											}
											placeOrder(result,parseInt(rowNo));
											document.getElementById('serviceTblLength').value	=	length;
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
																document.getElementById('serviceCode' + i).id		=	'serviceCode' + j;
																document.getElementById('serviceCode' + j).name		=	'serviceCode' + j;
																document.getElementById('serviceAlias' + i).id		=	'serviceAlias' + j;
																document.getElementById('serviceAlias' + j).name	=	'serviceAlias' + j;
																document.getElementById('serPackId' + i).id			=	'serPackId' + j;
																document.getElementById('serPackId' + j).name		=	'serPackId' + j;
																if(document.getElementById("matMtposMara"+i).value!="ZSUR"){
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
																	document.getElementById('serPriority' + i).id		=	'serPriority' + j;
																	document.getElementById('serPriority' + j).name		=	'serPriority' + j;
																}else{
																	document.getElementById('calcFee' + i).id			=	'calcFee' + j;
																	document.getElementById('calcFee' + j).name			=	'calcFee' ;
																}
																document.getElementById('matBillHeadsCode' + i).id		=	'matBillHeadsCode' + j;
																document.getElementById('matBillHeadsCode' + j).name	=	'matBillHeadsCode' + j;
																document.getElementById('matMtposMara' + i).id			=	'matMtposMara' + j;
																document.getElementById('matMtposMara' + j).name		=	'matMtposMara' + j;
																
																document.getElementById('ServcDel' + i).id			=	'ServcDel' + j;
																document.getElementById('ServcDel' + j).name		=	'ServcDel' + j;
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

									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#drugs" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchDrugs&episodeId="+document.getElementById("episodeType").value+"",
											select: function( event, ui ) {
												$( "#drugs" ).val( ui.item.name);
												$( "#drugsID" ).val( ui.item.id);
												checkDrugForOrder(ui.item);
												//addRowToDrugsTable(ui.item);
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("drugs").value='';
													//document.getElementById("drugsID").value='';
													return false;
												}else{
													document.getElementById("drugs").readOnly=true;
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
											.append( "<a>" + item.name +"-"+item.Qty +"</a>")
											.appendTo( ul );											
										};
									});
								      function checkDrugForOrder(data) {
					                  /*  var qty = data.Qty;
					                   if(qty==0){
					                   jQuery.blockUI( { 
					                   theme:     true, 
					                   title:    'Order Medication', 
					                   message:  'Stock Not Available', 
					                   timeout:   2000 
					                   });											
					                  document.getElementById("drugs").value='';
					                 return false;
					                }	   */
										var orderedItems	=	document.getElementById('previousOrders').value;
										var n 				= 	orderedItems.indexOf(data.id);
										var preViousFalg	=	false;
										var currentFalg		=	false;
										if(parseInt(n)>=0){
											preViousFalg=true;
										}
										if (document.getElementById('drugstablelength').value>=1) {
											var a=document.getElementById('drugstablelength').value;
											var b;
											for(b=1;b<=a;b++) {
												if( document.getElementById('hdrugss'+b).value == data.id ) {
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Cinical Note', 
														message:  'Record Already there, Update that Record', 
														timeout:   2000 
													});
													document.getElementById('drugs').value="";
													document.getElementById('drugs').readOnly=false;
													document.getElementById('drugsID').value="";	
													return false;
												}
											}
										}
										if(preViousFalg){
											$('<div></div>').appendTo('body')
												.html('<div><h6><br> Drug has been ordered. Do you want to add it?</h6></div>')
												.dialog({
													modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
													width: 'auto', resizable: false,
													buttons: {
														Yes: function () {
															$(this).remove();
															addRowToDrugsTable(data);
														},
														No: function () {
															$(this).dialog("close");
															resetDrugValue();
														}
													},
													close: function (event, ui) {
														$(this).remove();
														resetDrugValue();
													}
												});
										}else{
											addRowToDrugsTable(data);
										}
									}
									function resetDrugValue(){
										document.getElementById('drugsID').value="";
										document.getElementById('drugs').value="";
										document.getElementById('drugs').readOnly=false;
									}
									function addRowToDrugsTable(data) {
										var epdType=document.getElementById('episodeType').value;
										var mlastRow=document.getElementById('tblDrugs').rows.length-1;
										var aRow1 = document.getElementById('txtRow1'+mlastRow);
										var tbl = document.getElementById('tblDrugs');
										var lastRow = tbl.rows.length;
										var iteration = lastRow;
										var row = tbl.insertRow(lastRow);
										if(lastRow ==0)
											$(row).addClass('hder');
										var flag="flase";
										if(mlastRow==-1) {
											var cell0 = row.insertCell(0);
											var textNode = document.createTextNode('S.No.');
											cell0.appendChild(textNode);
											var cell11 = row.insertCell(1);
											var textNode = document.createTextNode('');
											cell11.appendChild(textNode);
											var cell2 = row.insertCell(2);
											var textNode = document.createTextNode('Drugs');
											cell2.appendChild(textNode);
											var cell3 = row.insertCell(3);
											var textNode = document.createTextNode('Generic');
											cell3.appendChild(textNode);
											var cell4 = row.insertCell(4);
											var textNode = document.createTextNode('Category');
											cell4.appendChild(textNode);
											
											var cell14 = row.insertCell(5);
											var el144=document.createElement("div");
											var sp = document.createElement("span");
											sp.className="mandatory";
											var sptxt = document.createTextNode("*");
											sp.appendChild(sptxt);
											var textNode = document.createTextNode('Route');												
											el144.appendChild(textNode);
											el144.appendChild(sp);
											cell14.appendChild(el144);
											
											var cell5 = row.insertCell(6);
											var el55=document.createElement("div");
											//var sp = document.createElement("span");
											//sp.className="mandatory";
											//var sptxt = document.createTextNode("*");
											//sp.appendChild(sptxt);
											var textNode = document.createTextNode('Frequency');												
											el55.appendChild(textNode);
											//el55.appendChild(sp);
											cell5.appendChild(el55);
											var cell10 = row.insertCell(7);
											var textNode = document.createTextNode('Dosage Quantity');
											cell10.appendChild(textNode);
											var cell6 = row.insertCell(8);
											var el66=document.createElement("div");
											var sp = document.createElement("span");
											sp.className="mandatory";
											var sptxt = document.createTextNode("*");
											sp.appendChild(sptxt);
											var textNode = document.createTextNode('Duration');
											el66.appendChild(textNode);
											el66.appendChild(sp);
											cell6.appendChild(el66);
											
											var cell7 = row.insertCell(9);
											var el77=document.createElement("div");
											var sp = document.createElement("span");
											sp.className="mandatory";
											var sptxt = document.createTextNode("*");
											sp.appendChild(sptxt);
											var textNode = document.createTextNode('Duration UOM');
											el77.appendChild(textNode);
											el77.appendChild(sp);
											cell7.appendChild(el77);
											
											
											var cell5 = row.insertCell(10);
											var el55=document.createElement("div");
											var sp = document.createElement("span");
											sp.className="mandatory";
											var sptxt = document.createTextNode("*");
											sp.appendChild(sptxt);
											var textNode = document.createTextNode('Dosage Period');												
											el55.appendChild(textNode);
											el55.appendChild(sp);
											cell5.appendChild(el55);
											
											var cell5 = row.insertCell(11);
											var el55=document.createElement("div");
											var sp = document.createElement("span");
											sp.className="mandatory";
											var sptxt = document.createTextNode("*");
											sp.appendChild(sptxt);
											var textNode = document.createTextNode('Medical Instructions');												
											el55.appendChild(textNode);
											el55.appendChild(sp);
											cell5.appendChild(el55);
											
											
											var cell8 = row.insertCell(12);
											var textNode = document.createTextNode('Strength');
											cell8.setAttribute("style","display:none;");
											cell8.appendChild(textNode);
											
											var cell9 = row.insertCell(13);
											var textNode = document.createTextNode('I/E');
											cell9.setAttribute("style","display:none;");
											cell9.appendChild(textNode);
											
											var cell15 = row.insertCell(14);
											var el155=document.createElement("div");
											var sp = document.createElement("span");
											sp.className="mandatory";
											var sptxt = document.createTextNode("*");
											sp.appendChild(sptxt);
											var textNode = document.createTextNode('Start Time');
											el155.appendChild(textNode);
											if(epdType=="ipd" || epdType=="dac" || epdType=="emg"){
												el155.appendChild(sp);
											}
											cell15.appendChild(el155);
											
											var cell11 = row.insertCell(15);
											var textNode = document.createTextNode('Description');
											cell11.appendChild(textNode);
											
											var cell13 = row.insertCell(16);
											var textNode = document.createTextNode('Build MAR');
											cell13.appendChild(textNode);
											
											var cell12 = row.insertCell(17);
											var textNode = document.createTextNode('Delete');
											cell12.appendChild(textNode);
											
											
											
											var iteration = 1;
											var row = tbl.insertRow(1);
											mlastRow=0;
										}
										document.getElementById('drugstablelength').value=iteration;
										if(mlastRow>=0) {
											// if there's no header row in the table, then iteration = lastRow + 1 
											// create a new cell  --0 or Index
											var cell0 = row.insertCell(0);
											var el0=document.createElement("div");
											el0.id="drugsSno"+iteration;
											el0.name="drugsSno"+iteration;
											var textNode = document.createTextNode(iteration);
											el0.appendChild(textNode);
											cell0.appendChild(el0);
											//create a cell for Favourite
											checkFavDrug(document.getElementById('drugsID').value,document.getElementById("favUser").value,iteration);
											var cell11 = row.insertCell(1);
											var el11h = document.createElement('input');
											el11h.type = 'hidden';
											el11h.name = 'isFavDrug' + iteration;
											el11h.id = 'isFavDrug' + iteration;
											cell11.appendChild(el11h);
											var el11 = document.createElement('img');
											el11.name = 'fav' + iteration;
											el11.id = document.getElementById('drugsID').value;
											if(document.getElementById("favImage").value == "1" ) {
												el11.src="images/favourite_icon.png";
												el11.onclick = function(event){makeUnFavouriteDrug(event.target.id,document.getElementById("favUser").value)};
											} else {
												el11.src="images/unfavourite_icon.png";
												el11.onclick = function(event){makeFavouriteDrug(event.target.id,document.getElementById("favUser").value)};
											}
											cell11.appendChild(el11);												
											// create a new cell  --2
											var cell2 = row.insertCell(2);
											
											var eldh = document.createElement('input');
											eldh.type = 'hidden';
											eldh.name = 'hDeptId' + iteration;
											eldh.id = 'hDeptId' + iteration;
											eldh.value = data.dept;
											
											var elsh = document.createElement('input');
											elsh.type = 'hidden';
											elsh.name = 'hSerGrpId' + iteration;
											elsh.id = 'hSerGrpId' + iteration;
											elsh.value = data.serviceGroup;
											
											var el2h = document.createElement('input');
											el2h.type = 'hidden';
											el2h.name = 'hdrugss' + iteration;
											el2h.id = 'hdrugss' + iteration;
											el2h.value = data.id;
											var el2 = document.createElement('input');
											el2.type = 'text';
											el2.name = 'drugss' + iteration;
											el2.id = 'drugss' + iteration;
											el2.setAttribute('class','input_field_color');
											el2.size = 15;
											el2.readonly=true;
											el2.disabled=true;
											el2.value= data.name;
											cell2.appendChild(el2);
											cell2.appendChild(el2h);
											cell2.appendChild(eldh);
											cell2.appendChild(elsh);
											// create a new cell   --3
											var cell3 = row.insertCell(3);
											var el3 = document.createElement('div');
											el3.type = 'text';
											el3.name = 'molecules' + iteration;
											el3.id = 'molecules' + iteration;
											var textNode 	= 	document.createTextNode( data.generic);
											el3.appendChild(textNode);
											cell3.appendChild(el3);
											// create a new cell   --4
											var cell4 = row.insertCell(4);
											var el4 = document.createElement('div');
											el4.type = 'text';
											el4.name = 'laboratory' + iteration;
											el4.id = 'laboratory' + iteration;
											var textNode 	= 	document.createTextNode(data.laboratory);
											el4.appendChild(textNode);
											cell4.appendChild(el4);
											
											var cell5 = row.insertCell(5);
											var el5 = document.createElement('select');
											el5.name = 'route' + iteration;
											el5.id = 'route' + iteration;
											el5.setAttribute('class','input_field_color');
											el5.className	=	"validate[required]";
											cell5.appendChild(el5);
											
											// create a new cell   --5
											var cell5 = row.insertCell(6);
											var el5 = document.createElement('select');
											el5.name = 'dosages' + iteration;
											el5.id = 'dosages' + iteration;
											el5.setAttribute('class','input_field_color');
											var objOption0 = document.createElement('option') ;
											objOption0.text="Select"; 
											objOption0.value="";
											el5.options.add(objOption0)
											var objOption1 = document.createElement('option') ;
											objOption1.text="OD";
											objOption1.value="OD";
											el5.options.add(objOption1)
											var objOption2 = document.createElement('option') ;
											objOption2.text="BD";
											objOption2.value="BD";
											el5.options.add(objOption2)
											var objOption3 = document.createElement('option') ;
											objOption3.text="TID"; 
											objOption3.value="TD";
											el5.options.add(objOption3)
											var objOption4 = document.createElement('option') ;
											objOption4.text="QID"; 
											objOption4.value="QD";
											el5.options.add(objOption4)
											var objOption5 = document.createElement('option') ;
											objOption5.text="HS"; 
											objOption5.value="HS";
											el5.options.add(objOption5)
											var objOption6 = document.createElement('option') ;
											objOption6.text="SOS"; 
											objOption6.value="SOS";
											el5.options.add(objOption6)
											var objOption7 = document.createElement('option') ;
											objOption7.text="STAT"; 
											objOption7.value="STAT";
											el5.options.add(objOption7)
											if(!(epdType =='ipd' || epdType=='dac' || epdType=='emg')){
												var objOption8 = document.createElement('option') ;
												objOption8.text="As Advised by Dr"; 
												objOption8.value="ADVBYDOC";
												el5.options.add(objOption8)
											}
											el5.onchange = function() { checkDosage(this.value,iteration)};
											//el5.className	=	"validate[required]";
											cell5.appendChild(el5);
											
											var cell10 = row.insertCell(7);
											var el10 = document.createElement('select');
											el10.name = 'dosageQty' + iteration;
											el10.id = 'dosageQty' + iteration;
											el10.setAttribute('class','input_field_color');
											var objOption2 = document.createElement('option') ;
											objOption2.text="1";
											objOption2.value="1";
											el10.options.add(objOption2)
											var objOption3 = document.createElement('option') ;
											objOption3.text="2";
											objOption3.value="2";
											el10.options.add(objOption3)
											var objOption4 = document.createElement('option') ;
											objOption4.text="3";
											objOption4.value="3";
											el10.options.add(objOption4)
											var objOption5 = document.createElement('option') ;
											objOption5.text="4";
											objOption5.value="4";
											el10.options.add(objOption5)
											var objOption6 = document.createElement('option') ;
											objOption6.text="5";
											objOption6.value="5";
											el10.options.add(objOption6)
											var objOption9 = document.createElement('option') ;
											objOption9.text="1/2"; 
											objOption9.value="0.5";
											el10.options.add(objOption9)
											el10.className	=	"validate[required]"
											cell10.appendChild(el10);
											// create a new cell   --7
											var cell7 = row.insertCell(8);
											var el7 = document.createElement('select');
											el7.name = 'duration' + iteration;
											el7.id = 'duration' + iteration;
											el7.setAttribute('class','input_field_color');
											for(i=1;i<=31;i++){
												var objOption0 = document.createElement('option') ;
												objOption0.text=i; 
												objOption0.value=i;
												el7.options.add(objOption0)
											}
											el7.onchange = function() { calQuantity(this.value,iteration)};
											el7.className	=	"validate[required]";
											cell7.appendChild(el7);
											// create a new cell   --8
											var cell6 = row.insertCell(9);
											var el6 = document.createElement('select');
											el6.name = 'durationUom' + iteration;
											el6.id = 'durationUom' + iteration;
											el6.setAttribute('class','input_field_color');
											var objOption1 = document.createElement('option') ;
											objOption1.text="Day(s)";
											objOption1.value="Day(s)";
											el6.options.add(objOption1)
											var objOption2 = document.createElement('option') ;
											objOption2.text="Week(s)";
											objOption2.value="Week(s)";
											el6.options.add(objOption2)
											var objOption3 = document.createElement('option') ;
											objOption3.text="Month(s)";
											objOption3.value="Month(s)";
											el6.options.add(objOption3)
											var objOption4 = document.createElement('option') ;
											objOption4.text="Year(s)";
											objOption4.value="Year(s)";
											el6.options.add(objOption4)
											el6.onchange = function() { calQuantity(this.value,iteration)};
											el6.className	=	"validate[required]";
											cell6.appendChild(el6);
											
											
											var cell10Period = row.insertCell(10);
			var el10 = document.createElement('select');
			el10.name = 'dosagePerid' + iteration;
			el10.id = 'dosagePerid' + iteration;
			el10.setAttribute('class','input_field_color');
			el10.className	=	"validate[required]";
			var objOption1 = document.createElement('option') ;
			objOption1.text="";
			objOption1.value="";
			el10.options.add(objOption1)
			var objOption2 = document.createElement('option') ;
			objOption2.text="0-0-1";
			objOption2.value="0-0-1";
			el10.options.add(objOption2)
			var objOption3 = document.createElement('option') ;
			objOption3.text="0-1-1";
			objOption3.value="0-1-1";
			el10.options.add(objOption3)
			var objOption4 = document.createElement('option') ;
			objOption4.text="0-1-0";
			objOption4.value="0-1-0";
			el10.options.add(objOption4)
			var objOption5 = document.createElement('option') ;
			objOption5.text="1-0-0";
			objOption5.value="1-0-0";
			el10.options.add(objOption5)
			var objOption6 = document.createElement('option') ;
			objOption6.text="1-0-1";
			objOption6.value="1-0-1";
			el10.options.add(objOption6)
			var objOption7 = document.createElement('option') ;
			objOption7.text="1-1-0"; 
			objOption7.value="1-1-0";
			el10.options.add(objOption7)
			var objOption8 = document.createElement('option') ;
			objOption8.text="1-1-1";
			objOption8.value="1-1-1";
			el10.options.add(objOption8)
			el10.className	=	"validate[required]";
			cell10Period.appendChild(el10);
			
			var cell10medInst = row.insertCell(11);
			var el10 = document.createElement('select');
			el10.name = 'medInsts' + iteration;
			el10.id = 'medInsts' + iteration;
			el10.setAttribute('class','input_field_color');
			el10.className	=	"validate[required]";
			var objOption1 = document.createElement('option') ;
			objOption1.text="";
			objOption1.value="";
			el10.options.add(objOption1)
			var objOption2 = document.createElement('option') ;
			objOption2.text="Before A Meal";
			objOption2.value="Before A Meal";
			el10.options.add(objOption2)
			var objOption3 = document.createElement('option') ;
			objOption3.text="After A Meal";
			objOption3.value="After A Meal";
			el10.options.add(objOption3)
			var objOption4 = document.createElement('option') ;
			objOption4.text="Empty Stomach";
			objOption4.value="Empty Stomach";
			el10.options.add(objOption4)
			el10.className	=	"validate[required]";
			cell10medInst.appendChild(el10);
											
											
											
											
											// create a new cell   --9
											var cell8 = row.insertCell(12);
											var el8 = document.createElement('input');
											el8.type = 'text';
											el8.name = 'strength' + iteration;
											el8.id = 'strength' + iteration;
											el8.setAttribute('class','input_field_color');
											el8.size = 3;
											el8.value = document.getElementById('strength').value;
											el8.readOnly=true;
											cell8.setAttribute("style","display:none;");
											cell8.appendChild(el8);
											// create a new cell   --10
											var cell9 = row.insertCell(13);
											var el9 = document.createElement('input');
											el9.type = 'text';
											el9.name = 'ie' + iteration;
											el9.id = 'ie' + iteration;
											el9.setAttribute('class','input_field_color');
											el9.size = 3;
											el9.readOnly=true;
											cell9.setAttribute("style","display:none;");
											cell9.appendChild(el9);
											
											var cell15 		= 	row.insertCell(14);
											var el15 		= 	document.createElement('input');
											el15.type 		= 	'text';
											el15.size 		= 	5;
											el15.name 		= 	'startTime' + iteration;
											el15.id 		= 	'startTime' + iteration;
											if(epdType=='ipd' || epdType=='emg' || epdType=='dac' ){
												el15.className	=	"validate[required]";
												el15.readOnly	=	true;
											}
											cell15.appendChild(el15);
											
											var cell11 = row.insertCell(15);
											var el11 = document.createElement('textarea');
											el11.name = 'predescription' + iteration;
											el11.id = 'predescription' + iteration;
											el11.style.width ='200px';
											el11.style.height= '27px';
											el11.style.overflow="auto";
											el11.setAttribute('class','input_field_color');
											el11.cols= 8;
											el11.style.overflow="auto";
											var el11h = document.createElement('input');
											el11h.type = 'hidden';
											el11h.name = 'hQuantity' + iteration;
											el11h.id = 'hQuantity' + iteration;
											cell11.appendChild(el11);
											cell11.appendChild(el11h);
											
											var cell13 		= 	row.insertCell(16);
											var el13 		= 	document.createElement('input');
											el13.type 		= 	'checkbox';
											el13.name 		= 	'buildMar' + iteration;
											el13.id 		= 	'buildMar' + iteration;
											if(epdType=='ipd' || epdType=='emg' || epdType=='dac' ){
												el13.checked	=	true;
											}
											el13.onclick 	= 	function(){removeTimeValidation(iteration)};
											cell13.appendChild(el13);
											var cell12 = row.insertCell(17);
											var el12 = document.createElement('img');
											el12.name = 'DrugsDel' + iteration;
											el12.id = 'DrugsDel' + iteration;
											el12.src="images/delete.png";
											el12.onclick = function(){deleteRecordFromDrugsTable(iteration)};
											cell12.appendChild(el12);
											$.ajax({
												type: "GET",
												url: "ajaxAction.do?dispatch=getRouteForDrug&drugId="+data.id,
												dataType:"json",
												success: function(data){
													if(data.Routes.length){
														$.each(data.Routes, function(i,data){
															 $('#route'+iteration).append($('<option>', { 
																value: data.routeId,
																text : data.routeDesc 
															}));
														});
													}
												}
											});
											dynamicTimeForDrug(iteration);
										}
										document.getElementById('drugs').value="";
										document.getElementById('drugs').readOnly=false;
										document.getElementById('drugsID').value="";
										$("#orderForm").validationEngine();
									}
									function removeTimeValidation(it){
										if(document.getElementById('buildMar'+it).checked){
											$('#startTime'+it).addClass("validate[required]");
											document.getElementById('startTime'+it).disabled=false;
										}else{
											$('#startTime'+it).removeClass("validate[required]");
											$("#orderForm").validationEngine("hide");
											document.getElementById('startTime'+it).value="";
											document.getElementById('startTime'+it).disabled=true;
										}
									}
									function dynamicTimeForDrug(num){
										$('#startTime'+num).timepicker();
									}
									//Delete from Drugs Table
									function deleteRecordFromDrugsTable(index) {
										document.getElementById('DrugsDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Delete?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('DrugsDel' + index).onclick			=	function(){deleteRecordFromDrugsTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('drugstablelength').value;
														document.getElementById("tblDrugs").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('drugsSno' + i).id			=	'drugsSno' + j;
																document.getElementById('drugsSno' + j).name		=	'drugsSno' + j;
																document.getElementById('drugsSno' + j).innerHTML	=	j;
																document.getElementById('isFavDrug'+i).id			=	'isFavDrug' + j;
																document.getElementById('isFavDrug'+j).name			=	'isFavDrug' + j;
																document.getElementsByName('fav'+i)[0].name			=	'fav' + j;
																document.getElementById('hDeptId'+i).id				=	'hDeptId' + j;
																document.getElementById('hDeptId'+j).name			=	'hDeptId' + j;
																document.getElementById('hSerGrpId'+i).id				=	'hSerGrpId' + j;
																document.getElementById('hSerGrpId'+j).name			=	'hSerGrpId' + j;
																document.getElementById('hdrugss'+i).id				=	'hdrugss' + j;
																document.getElementById('hdrugss'+j).name			=	'hdrugss' + j;
																document.getElementById('drugss'+i).id				=	'drugss' + j;
																document.getElementById('drugss'+j).name			=	'drugss' + j;
																document.getElementById('molecules' + i).id			=	'molecules' + j;
																document.getElementById('molecules' + j).name		=	'molecules' + j;
																document.getElementById('laboratory' + i).id		=	'laboratory' + j;
																document.getElementById('laboratory' + j).name		=	'laboratory' + j;
																document.getElementById('route' + i).id				=	'route' + j;
																document.getElementById('route' + j).name			=	'route' + j;
																document.getElementById('durationUom' + i).id		=	'durationUom' + j;
																document.getElementById('durationUom' + j).name		=	'durationUom' + j;
																document.getElementById('dosageQty' + i).id			=	'dosageQty' + j;
																document.getElementById('dosageQty' + j).name		=	'dosageQty' + j;
																document.getElementById('duration' + i).id			=	'duration' + j;
																document.getElementById('duration' + j).name		=	'duration' + j;
																document.getElementById('dosages' + i).id			=	'dosages' + j;
																document.getElementById('dosages' + j).name			=	'dosages' + j;
																document.getElementById('dosages' + j).onchange 	= 	function() { checkDosage(this.value,j)};
																document.getElementById('duration' + j).onchange 	= 	function() { calQuantity(this.value,j)};
																document.getElementById('durationUom' + j).onchange = 	function() { calQuantity(this.value,j)};
																document.getElementById('strength' + i).id			=	'strength' + j;
																document.getElementById('strength' + j).name		=	'strength' + j;
																document.getElementById('ie' + i).id				=	'ie' + j;
																document.getElementById('ie' + j).name				=	'ie' + j;
																document.getElementById('startTime' + i).id			=	'startTime' + j;
																document.getElementById('startTime' + j).name		=	'startTime' + j;
																document.getElementById('predescription' + i).id	=	'predescription' + j;
																document.getElementById('predescription' + j).name	=	'predescription' + j;
																document.getElementById('buildMar' + i).id			=	'buildMar' + j;
																document.getElementById('buildMar' + j).name		=	'buildMar' + j;
																document.getElementById('hQuantity' + i).id			=	'hQuantity' + j;
																document.getElementById('hQuantity' + j).name		=	'hQuantity' + j;
																document.getElementById('DrugsDel' + i).id			=	'DrugsDel' + j;
																document.getElementById('DrugsDel' + j).name		=	'DrugsDel' + j;
																document.getElementById('DrugsDel' + j).onclick		=	function(){deleteRecordFromDrugsTable(j)};
															}(i));	
														}
														document.getElementById('drugstablelength').value			=	length-1;
														if(document.getElementById('drugstablelength').value == 0) {
															document.getElementById("tblDrugs").deleteRow(0);
														}										
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('drugstablelength').value != 0){
														document.getElementById('DrugsDel' + index).onclick			=	function(){deleteRecordFromDrugsTable(index)};
													}
												}
											});
										}
									function changeAutoCompleteSource(val) {
										var epdType1	=	document.getElementById('episodeType').value;
										if(val) {
											$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchFavDrugs&epdType1="+epdType1+"");
											document.getElementById("favImage").value	=	"1";
										} else {
											$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchDrugs" );
											document.getElementById("favImage").value	=	"0";
										}
									}
									function checkDosage(val,i) {
										var dUom	=	'durationUom'+i;
										var uom 	= 	'duration'+i;
										var dosageQty = 'dosageQty'+i;
										var duration = 'duration'+i;
										if(val == "SOS"|| val == "STAT") {
											$("select[name='"+dUom+"'] option[value='Day(s)']").attr("selected", true);
											$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", true);
											if(val == "STAT") {
												$("select[name='"+uom+"'] option[value='1']").attr("selected", true);
												$("select[name='"+uom+"'] option[value!='1']").attr("disabled", true);
											} else {
												$("select[name='"+uom+"'] option[value!='1']").attr("disabled", false);
												$("select[name='"+uom+"'] option[value='0']").attr("selected", true);
											}
										} else if(val == "HS") {
											$("select[name='"+uom+"'] option[value='1']").attr("selected", true);
											//$("select[name='"+uom+"'] option[value!='1']").attr("disabled", true);
											$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
											$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", false);
										} else if(val == "ADVBYDOC"){
											$("select[name='"+dosageQty+"'] option[value='1']").attr("selected", true);
											$("select[name='"+dosageQty+"'] option[value!='1']").attr("disabled", true);
											$("select[name='"+duration+"'] option[value='1']").attr("selected", true);
											$("select[name='"+duration+"'] option[value!='1']").attr("disabled", true);
											$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
											$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", true);
											document.getElementById("startTime"+i).disabled = true;
											$('#predescription'+i).addClass("validate[required]");
										} else {
											$("select[name='"+dosageQty+"'] option[value='1']").attr("selected", true);
											$("select[name='"+dosageQty+"'] option[value!='1']").attr("disabled", false);
											$("select[name='"+duration+"'] option[value='1']").attr("selected", true);
											$("select[name='"+duration+"'] option[value!='1']").attr("disabled", false);
											$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
											$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", false);
										}
										calQuantity(val,i);
									}
									function calQuantity(val,i) {
										var dUom		=	document.getElementById('durationUom'+i).value;
										var uom 		= 	document.getElementById('duration'+i).value;
										var dosage 		=	document.getElementById('dosages'+i).value;
										var calDosage 	= 	0;
										var calDUom		=	0;
										if(dosage != "") {  
											if(dosage == "OD") {
												calDosage 	= 	1;
											} else if(dosage == "BD") {
												calDosage 	= 	2;
											} else if(dosage == "TD") {
												calDosage 	= 	3;
											} else if(dosage == "QD") {
												calDosage 	= 	4;
											} else if(dosage == "HS") {
												calDosage 	= 	1;
											} else if(dosage == "SOS") {
												calDosage 	= 	1;
											} else if(dosage == "STAT") {
												calDosage 	= 	1;
											} else if(dosage == "ADVBYDOC") {
												calDosage 	= 	1;
											}
											if(dUom != "") {
												if(dUom == "Day(s)") {
													calDUom = 	1;
												} else if(dUom == "Week(s)") {
													calDUom = 	7;
												} else if(dUom == "Month(s)") {
													calDUom = 	30;
												} else if(dUom == "Year(s)") {
													calDUom = 	365;
												}
												if(uom != 0) {
													document.getElementById('hQuantity'+i).value= Number(calDosage) * Number(calDUom) * Number(uom);
												}
											}
										}									
									}
									$('#orderSave').live('click', function (event) {
										var flag=$("#orderForm").validationEngine('validate');
										/*var epType=document.getElementById("episodeType").value;
										if(epType=="opd" || epType=="hlck" || epType == "proc"){//for OP Patients only
											if(document.getElementById('adviceAdmissionHidden').value!=""){
												if( (document.getElementById('adviceAdmissionHidden').value=="yes" && document.getElementById('adviceAdmission').value!="") || document.getElementById('adviceAdmissionHidden').value=="no"){
													flag = true;
												}else{
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Advice Admission', 
														message:  'Please enter Advice Admission', 
														timeout:   3000 
													});
													flag = false;
												}
											}else{
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Advice Admission', 
													message:  'Do you want to advice admission to the patient?', 
													timeout:   3000 
												});
												flag = false;
											}
										}*/
										if(flag){
											document.getElementById("orderSave").disabled	=	true;
											var patId=document.getElementById('patientID').value;
											var epdId=document.getElementById('episodeID').value;
											var tatId=document.getElementById('tatId').value;
											var epdType=document.getElementById('episodeType').value;	
											var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveOrdersData&patientId="+patId+"&episodeId="+epdId+"&epdType="+epdType+"&tatId="+tatId+"&captureFrom=OPFollowUpNote",$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
																.done(function(responseText) { 
																	jQuery.blockUI( { 
																		theme:     true, 
																		title:    'Order Save', 
																		message:  responseText, 
																		timeout:   2000 
																	});
																	$('#serviceTbl').empty();
																	$('#tblDrugs').empty()
																	$("#serviceTblLength").val("");
																	$("#drugstablelength").val("");
																	$('#orderForm')[0].reset();
																	getScheduleDetailsOfPatient('<%=patId%>');
																	document.getElementById("orderSave").disabled	=	false;
																	document.getElementById("adviceAdmissionHidden").value = "";
																	resetDoctor();
																}) 
										}					
									});
									function resetDoctor(){
										document.getElementById('orderById').value=document.getElementById('consDoctorId').value;
										document.getElementById('orderByName').value=document.getElementById('consDoctorName').value;
										document.getElementById("orderByName").readOnly			=	true;
									}
									/*$('#tab2').live('click', function (event) {
										var epdType=document.getElementById('episodeType').value;
										if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){
											document.getElementById('ipdHead').style.display='table-row';
											document.getElementById('ipdDiet').style.display='table-row';
											document.getElementById('appointment').style='display:none';
											document.getElementById('appiontmentTblRow').style='display:none';
											document.getElementById('appointmentBookRow').style='display:none';
										}
									});*/
									function displayOrderTabe(){
										$('#patServicesDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patOpdDrugsDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patIpdDrugsDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patDietDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patPhysicianAdviceTbl').parents('div.dataTables_wrapper').first().hide();
										document.getElementById('patServicesDetails').style.display='none';
										document.getElementById('patOpdDrugsDetails').style.display='none';
										document.getElementById('patIpdDrugsDetails').style.display='none';
										document.getElementById('patDietDetails').style.display='none';
										document.getElementById('patPhysicianAdviceTbl').style.display='none';
									}
									$(function() {
										displayOrderTabe();
										$('#searchOrder').change(function() {
											displayOrderTabe();
											var hisVal=$('#searchOrder').val();
											if(hisVal=="serviceOrder"){
												document.getElementById('patServicesDetails').style.display='table';
												patServicesSearch();
											}else if(hisVal=="drugOrder"){
												var epdTpe=document.getElementById('episodeType').value;
												if(epdTpe=='opd' || epdTpe=='tc'){
													document.getElementById('patOpdDrugsDetails').style.display='table';
													patOPDDrugsSearch();
												}else if(epdTpe=='ipd' || epdTpe=='emg' || epdTpe=='dac' ){
													document.getElementById('patIpdDrugsDetails').style.display='table';
													patIPDDrugsSearch();
												}
											}else if(hisVal=="dietOrder"){
												document.getElementById('patDietDetails').style.display='table';
												patDietSearch();
											} else if(hisVal=="physicianAdvice"){
												document.getElementById('patPhysicianAdviceTbl').style.display='table';
												patPhysicianAdvice();
											}
										});	
									});
									
									var patServicesTable;
									function patServicesSearch(){// added by anil for fetching the service.
										var patId=document.getElementById('patientID').value;
										var epdId=document.getElementById('episodeID').value;
										 //alert("====episodeID==="+epdId);
										var patServicesTable1 = $("#patServicesDetails").dataTable();
										patServicesTable1.fnDestroy();
										patServicesTable	=	$("#patServicesDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatServices&patientId="+patId+"&episodeId="+epdId,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
											"iDisplayLength": 5,
											aoColumnDefs  : [
											{
												"bUseRendered": false,
												"fnRender" : function ( oObj ) {
													return '<input type="checkbox" value='+ oObj.aData +'> ';
												},
												sClass: 'center', 
												"aTargets": [ 0 ],
												bVisible:false
												},{      
														"aTargets": [14],
														"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
														if(oData[15]==1){
														}else{
														  var b = $('<button style="margin:0;height:25px;font-size:8pt;" class="diaplyBtn">Delete</button>');
																b.button();
																b.on('click',function(){
																$('#opdDrugDynamicDiv').remove();
																$('<div id="opdDrugDynamicDiv"></div>').appendTo('body')
																	.html('<div><h6>Do you want to Delete?</h6></div>')
																	.dialog({
																		modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
																		width: 'auto', resizable: false,
																		buttons: {
																			Close: function () {
																				$(this).dialog("close");
																			},
																			Delete: function () { 
																				var jqxhr = $.post("clinicalSearchAction.do?dispatch=deleteService", {type: "data", orderId:oData[2],service:oData[10],success: function (data) {	}	})
																				.done(function(responseText) { 
																					jQuery.blockUI( { 
																						theme:     true, 
																						title:    'OP FollowUp Note', 
																						message:  responseText, 
																						timeout:   2000 
																					});
																					patServicesTable.fnDraw();
																				})
																				$(this).dialog("close");
																			}
																		},
																		close: function (event, ui) {
																			//$(this).remove();
																		}
																});
																return false;
															});
																$(nTd).empty();
																$(nTd).prepend(b);
															//}
														}
														},
														"bSortable": false
													}
												
												
												],
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patServicesTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patServicesTable.fnSetColumnVis( 8, false,false );
										//patServicesTable.fnSetColumnVis( 7, false,false );
										patServicesTable.fnSetColumnVis( 9, false,false );
										patServicesTable.fnSetColumnVis( 10, false,false );
										patServicesTable.fnSetColumnVis( 0, false,false );
									}
									
									
									var patIpdDrugsTable;
									function patIPDDrugsSearch(){
										var patId=document.getElementById('patientID').value;
										var patIpdDrugsTable1 = $("#patIpdDrugsDetails").dataTable();
										patIpdDrugsTable1.fnDestroy();
										patIpdDrugsTable	=	$("#patIpdDrugsDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatIpdDrugs&patientId="+patId,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
											"iDisplayLength": 5,
											aoColumnDefs  : [
											{
												"bUseRendered": false,
												"fnRender" : function ( oObj ) {
													return '<input type="checkbox" value='+ oObj.aData +'> ';
												},
												sClass: 'center', 
												"aTargets": [ 0 ],
												bVisible:false
												
											}],
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patIpdDrugsTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patIpdDrugsTable.fnSetColumnVis( 6, false );
										patIpdDrugsTable.fnSetColumnVis( 7, false );
										patIpdDrugsTable.fnSetColumnVis( 0, false );
									}
									
									var patOpdDrugsTable;
									function patOPDDrugsSearch(){
										var patId=document.getElementById('patientID').value;
										var patOpdDrugsTable1 = $("#patOpdDrugsDetails").dataTable();
										patOpdDrugsTable1.fnDestroy();
										patOpdDrugsTable	=	$("#patOpdDrugsDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatOpdDrugs&patientId="+patId,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
											"iDisplayLength": 5,
											aoColumnDefs  : [
											{
												"bUseRendered": false,
												"fnRender" : function ( oObj ) {
													return '<input type="checkbox" value='+ oObj.aData +'> ';
												},
												sClass: 'center', 
												"aTargets": [ 0 ],
												bVisible:false
												},{
														"aTargets": [12],
														"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
														  if(oData[13]==1){
																//alert("anilkumar");
															}else{
																var b = $('<button style="margin:0;height:25px;font-size:8pt;">Delete</button>');
																b.button();
																b.on('click',function(){
															
																$('#opdDrugDynamicDiv').remove();
																$('<div id="opdDrugDynamicDiv"></div>').appendTo('body')
																	.html('<div><h6>Do you want to Delete?</h6></div>')
																	.dialog({
																		modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
																		width: 'auto', resizable: false,
																		buttons: {
																			Close: function () {
																				$(this).dialog("close");
																			},
																			Delete: function () { 
																				var jqxhr = $.post("clinicalSearchAction.do?dispatch=deleteDrug", {type: "data", orderId:oData[2],drugId:oData[8],success: function (data) {	}	})
																				.done(function(responseText) { 
																					jQuery.blockUI( { 
																						theme:     true, 
																						title:    'OP FollowUp Note', 
																						message:  responseText, 
																						timeout:   2000 
																					});
																					patOpdDrugsTable.fnDraw();
																				})
																				$(this).dialog("close");
																			}
																		},
																		close: function (event, ui) {
																			
																		}
																});
																return false;
															});
																$(nTd).empty();
																$(nTd).prepend(b);
															}
														},
														"bSortable": false
													},
												
												
												
												],
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patOpdDrugsTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patOpdDrugsTable.fnSetColumnVis( 4, false,false );
										patOpdDrugsTable.fnSetColumnVis( 5, false,false );
										patOpdDrugsTable.fnSetColumnVis( 9, false,false );
									}
									var patPhysicianAdviceTable;
									function patPhysicianAdvice(){
										var patId=document.getElementById('patientID').value;
										var patPhysicianAdviceTable1 = $("#patPhysicianAdviceTbl").dataTable();
										patPhysicianAdviceTable1.fnDestroy();
										patPhysicianAdviceTable	=	$("#patPhysicianAdviceTbl").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatPhysicianAdv&patientId="+patId,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
											"iDisplayLength": 5,
											aoColumnDefs  : [
											{
												"bUseRendered": false,
												"fnRender" : function ( oObj ) {
													return '<input type="checkbox" value='+ oObj.aData +'> ';
												},
												sClass: 'center', 
												"aTargets": [ 0 ],
												bVisible:false
												
											}],
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patPhysicianAdviceTable.fnGetNodes()).attr('checked',this.checked);});}
										});
									}
									var patDietTable;
									function patDietSearch(){
										var patId=document.getElementById('patientID').value;
										var patDietTable1 = $("#patDietDetails").dataTable();
										patDietTable1.fnDestroy();
										patDietTable	=	$("#patDietDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatDiet&patientId="+patId,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
											"iDisplayLength": 5,
											aoColumnDefs  : [
											{
												"bUseRendered": false,
												"fnRender" : function ( oObj ) {
													return '<input type="checkbox" value='+ oObj.aData +'> ';
												},
												sClass: 'center', 
												"aTargets": [ 0 ],
												bVisible:false
												
											}],
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patDietTable.fnGetNodes()).attr('checked',this.checked);});}
										});
									}
									function openGridForServices(id){
										var url='orderGridSFS.jsp?serviceCat='+id+'&patientID='+$('#patientID').val()+'&episodeID='+$('#episodeID').val();
										var targetWin = window.open(url,'123','overflow:auto;scrollbars=yes;dialogWidth:500; dialogHeight:500;');
									}
									
									function changeIcon(){
										if(document.getElementById('imgVal').value=="1"){
											document.getElementById('toggleMenu').src="images/rewind.png";
											document.getElementById('imgVal').value="0";
										}	
										else{
											document.getElementById('toggleMenu').src="images/fastforward.png";
											document.getElementById('imgVal').value="1";
										}	
									}
									function displayDrugsField(){
										if(document.getElementById("drugsRow").style.display=="none"){
											document.getElementById("drugsRow").style.display="table-row";
										}else{
											document.getElementById("drugsRow").style.display="none";
										}
									}
									function displayDietField(){
										if(document.getElementById("ipdDiet").style.display=="none"){
											document.getElementById("ipdDiet").style.display="table-row";
										}else{
											document.getElementById("ipdDiet").style.display="none";
											document.getElementById("dietType1").value="";
											document.getElementById("dietType2").value="";
											document.getElementById("dietType3").value="";
										}
									}
								<!-- Appointment script start -->	
									$(function(){
										$('#appointmentDate').datepicker({
											minDate: new Date,
											dateFormat: 'dd/mm/yy',
										});
									});
									function MM_openBrWindowBook(theURL,winName,features) { 				
										window.open(theURL,winName,features);				 	
									}
									function getBooKAppointment(doctorIdRTr,patId) { 
										var	rosDate	=	document.getElementById("appointmentDate").value;
										if(doctorIdRTr !="" && rosDate!=""){
											  $.ajax({
												type: "POST",
												url: "clinicalRecordAjaxAction.do?dispatch=getRoasterDetailsOfDoctor&doctorIdRTr="+doctorIdRTr+"&rosDate="+rosDate,
												dataType:"json",
												success: function(data){
													if(data.Messages.length){
														$.each(data.Messages, function(i,data){
															MM_openBrWindowBook('showcalend.do?dispatch=displayDate&rosName='+data.rosDetailID+'&patId='+patId+'&slotDate='+rosDate,'124','width=1100,height=600,scrollbars=1,toolbar=no,location=no');
														});
													}else{
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Episode', 
															message:  'Roaster Not Created', 
															timeout:   2000 
														});		
													}
												}
											});
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Cinical Note', 
												message:  'Plz Select Date', 
												timeout:   2000 
											});
											return false;
										}
									}
									$('#tab2').live('click', function (event) {
										var epdType=document.getElementById('episodeType').value;
										if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){
											document.getElementById('ipdHead').style.display='table-row';
											document.getElementById('ipdDiet').style.display='table-row';
											document.getElementById('appointment').style='display:none';
											document.getElementById('appiontmentTblRow').style='display:none';
											document.getElementById('appointmentBookRow').style='display:none';
										}
										getScheduleDetailsOfPatient('<%=patId%>');
										getPreviousDayOrders();
									});
									function getPreviousDayOrders(){
										var patId=document.getElementById('patientID').value;
										var epdId=document.getElementById('episodeID').value;
										var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPreiousDayOrder&patientId="+patId+"&episodeId="+epdId,$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
											.done(function(responseText) {document.getElementById('previousOrders').value=responseText;}) 
									}
									function getScheduleDetailsOfPatient(patVal){
										if(document.getElementById("appointmentTableLength").value!="" && document.getElementById("appointmentTableLength").value>0){
											$("#appointmentTable tr").remove();
											document.getElementById("appointmentTableLength").value=0;
										}
										$.ajax({
											type: "POST",
											url: "clinicalRecordAjaxAction.do?dispatch=getAppointmentDetails&patVal="+patVal,
											dataType:"json",
											success: function(data){
												if(data.Messages.length){
													$.each(data.Messages, function(i,small){
														$.each(small, function(property, cheif) {
															if(property=="scheArray"){
																if(cheif.length){
																	$.each(cheif, function(s,scheData){
																		addRowAppointmentDetails(scheData);
																	});	
																}
															}
														});	
													});
												}else{
													jQuery.blockUI( { 
														theme:     true, 
														title:    ' Clinical Notes ', 
														message:  'No Next Appointments', 
														timeout:   2000 
													});
												}
											}
										});
									}
									function enable(val){
										if(val=="yes") {
											document.getElementById("adviceAdmissionTD").style.display="table-cell";
											document.getElementById("adviceAdmissionHidden").value = "yes";
										}else{
											document.getElementById("adviceAdmissionTD").style.display="none";
											document.getElementById("adviceAdmissionHidden").value = "no";
										}
									}
				<!-- Appointment script END -->					
								</script>
         
          <form id="orderForm" name="orderForm" method="POST">
            <div id="container">
              <div id="demo_jui">
                <table id="patServicesDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Service Group</th>
                      <th>Service Name</th>
                      <th>Department</th>
                      <th>Reason</th>
                      <th>Comments</th>
						<th>Status</th>
                      <th>Service Group Id</th>
                      <th>Service Id</th>
                      <th >Department Id</th>
					   <th>Department Id</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
					  <th>delete</th> 
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
               <table id="patOpdDrugsDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                     <!--<th>Prescribed/Dispensed Drug</th> -->
					  <th>Prescribed/Dispensed Drug</th>
                      <th>Laboratory</th>
                      <th>Generic</th>
                      <!--<th>Comments</th>-->
                      <th>Generic</th>
                      <th>Generic</th>
                      <th>Comments</th>
					  <th>Drug Id<th>
                      <th>Generated By</th>
					  <th>Generated Date<th>
					    
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
                <table id="patIpdDrugsDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Prescribed/Dispensed Drug</th>
                      <th>Laboratory</th>
                      <th>Generic</th>
                      <th>Comments</th>
                      <th>Drug Id</th>
                      <th>Drug Id</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
				<table id="patPhysicianAdviceTbl" class="display" width="100%">
					<thead>
						<tr>
							<th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
							<th>Patient Id</th>
							<th>Encounter Id</th>
							<th>Physician Advice(Recommendations)</th>
							<th>Advice Admission</th>
							<th>Recorded By</th>
							<th>Recorded Date</th>
						</tr>
					</thead>
					<tbody> </tbody>
				</table>
				
				<table id="patDietDetails" class="display" width="100%">
					<thead>
						<tr>
							<th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
							<th>Encounter Id</th>
							<th>Meal Type</th>
							<th>Diet Type</th>
							<th>Recorded By</th>
							<th>Recorded Date</th>
						</tr>
					</thead>
					<tbody> </tbody>
				</table>
              </div>
            </div>
            <table width="100%" border="0">
              <tr>
                <td></td><td></td>
				<!-- <td width="10px"><a id="simple-menu" href="#sidr" ><img id ="toggleMenu" src="images/fastforward.png" onClick="changeIcon()"/></a>
                  <input type="hidden" id="imgVal" value="1"></td>
                <td> 
				<div id="sidr">
                    <ul>
						<li class="labMainClass">Laboratory
							<ul>
								<li><a id ="Biochemistry" class="labClass" onclick ="openGridForServices(this.id)" href="#">Biochemistry</a></li>
								<li><a id="Hematology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Hematology & Hemostasis</a></li>
								<li><a id="Immunology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Immunology</a></li>
								<li><a id="Microbiology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Microbiology</a></li>
								<li><a id="Infectious" class="labClass" onclick ="openGridForServices(this.id)" href="#">Infectious Molecular Biology</a></li>
								<li><a id="Pathology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Pathology</a></li>
								<li><a id="Histopathology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Histopathology</a></li>
								<li><a id="Toxicology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Toxicology</a></li>
								<li><a id="Panel" class="labClass" onclick ="openGridForServices(this.id)" href="#">Panel</a></li>
								<li><a id="Urine" class="labClass" onclick ="openGridForServices(this.id)" href="#">Urine</a></li>
								<li><a id="Stool" class="labClass" onclick ="openGridForServices(this.id)" href="#">Stool</a></li>
							</ul>
						</li>
						<li class="radMainClass">Radiology
							<ul>
								<li><a id="XRay" class="radClass" onclick ="openGridForServices(this.id)" href="#">XRay</a></li>
								<li><a id="Sonogram" class="radClass" onclick ="openGridForServices(this.id)" href="#">Ultrasonography</a></li>
								<li><a id="CT" class="radClass" onclick ="openGridForServices(this.id)" href="#">CT Scan</a></li>
								<li><a id="MRI" class="radClass" onclick ="openGridForServices(this.id)" href="#">MRI</a></li>
								<li><a id="Nuclear" class="radClass" onclick ="openGridForServices(this.id)" href="#">Nuclear Medicine</a></li>
								<li><a id="PET" class="radClass" onclick ="openGridForServices(this.id)" href="#">PET CT</a></li>
								<li><a id="MammoGraphy" class="radClass" onclick ="openGridForServices(this.id)" href="#">Mammography</a></li>
								<li><a id="BMD" class="radClass" onclick ="openGridForServices(this.id)" href="#">BMD</a></li>
								<!--<li><a id="Cardio" class="radClass" onclick ="openGridForServices(this.id)" href="#">Cardio Respiratory Test</a></li>
								<li><a id="Other" class="radClass" onclick ="openGridForServices(this.id)" href="#">Other Radiology</a></li>
							</ul>
						</li>
						<li><a id="cardVasc" class="cardVascMainClass" onclick="openGridForServices(this.id)" href="#">Cardio Vascular</a></li>
						<li><a id="Pulmonary" class="cardVascMainClass" onclick="openGridForServices(this.id)" href="#">Pulmonary</a></li>
						<li><a id="NeuroDiag" class="cardVascMainClass" onclick="openGridForServices(this.id)" href="#">Neuro Diagnostics</a></li>
						<li class="rehabMainClass">Rehabilitation
							<ul>
								<li><a id="Ortho" class="rehabClass" onclick ="openGridForServices(this.id)" href="#">Ortho</a></li>
								<li><a id="Neuro" class="rehabClass" onclick ="openGridForServices(this.id)" href="#">Neuro</a></li>
								<li><a id="Cardiac" class="rehabClass" onclick ="openGridForServices(this.id)" href="#">Cardiac</a></li>
							</ul>
						</li>
					</ul>
                  </div>
				</td>-->
                <td>
				<table width="100%" border="0">
                    <tr>
                      <td><fieldset class="step">
                        <legend>Order Search</legend>
                        </fieldset></td>
                    </tr>
                    <tr>
                      <td><table width="100%">
                          <tr>
                            <td width="19%" align="right">Search Criteria</td>
                            <td width="67%" align="left"><select name="searchOrder" id="searchOrder" class="input_field_color" >
                                <option value>select</option>
                                <option value="serviceOrder">Services</option>
                                <option value="drugOrder">Medication</option>
								<option value="dietOrder">Diet</option>
								<option value="physicianAdvice">Physician Advice</option>
                              </select>
                            </td>
                          </tr>
                        </table></td>
                    </tr>
                    <tr>
                      <td ><fieldset class="step">
                        <legend>Orders</legend>
                        </fieldset></td>
                    </tr>
                    <tr>
                      <td width="100%"><table width="100%">
                          <tr>
                            <td width="22%" align="right">Ordering Practitioner</td>
                            <td align="left" width="80%" ><input type="text" size="25" class="input_field_medium" name="orderByName" id="orderByName">
                              <input type="hidden" name="orderById"  id="orderById">
                              <input type="button" id="orderByResetBtn" name="orderByResetBtn" value="Clear"/>
                            </td>
                          </tr>
                        </table></td>
                    </tr>
                    <tr>
                      <td ><fieldset class="step">
                        <legend>Service Order</legend>
                        </fieldset></td>
                    </tr>
                    <tr>
                      <td width="100%"><table width="100%">
                          <tr>
                            <td width="22%" align="right">Services</td>
                            <td align="left" width="80%" ><input type="text" size="25" class="input_field_medium" name="serviceName" id="serviceName">
                              <input type="hidden" name="serviceId"  id="serviceId">
                              <input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onClick="resetServiceValue()"/>
                           <%	if(medDisDate!=null && !medDisDate.equals("")){%>
									<input type="button" value="Add" onClick="getServicePriceandUOM();" disabled="true" />
							<%	}else{%>
									<input type="button" value="Add" onClick="getServicePriceandUOM();"/>
							<%	}%>
							  
                            </td>
                          </tr>
                        </table></td>
                    </tr>
                    <tr>
                      <td><table width="100%" border="0" id="serviceTbl" name="serviceTbl" style="display:none;">
                          <tr class="hder">
                            <td>S.No</td>
                            <td>Service Group</td>
                            <td>Department</td>
                            <td>Service</td>
                            <td style="display:display">Quantity</td>
                            <td style="display:none">UOM</td>
                            <td style="display:none">Duration</td>
                            <td>Reason For Procedure</td>
                            <td>Remarks</td>
                            <td>Priority</td>
							<td>Calc</td>
                            <td>Delete</td>
                          </tr>
                        </table>
                        <input type="hidden" name="serviceTblLength" id="serviceTblLength" value="0"/>
                      </td>
                    </tr>
                    <tr>
                      <td ><fieldset class="step">
                        <legend>Medication Order</legend>
                        </fieldset></td>
                    </tr>
                    <tr>
                      <td width="100%"><table width="100%">
                          <tr id="drugsRow" >
                            <td width="22%" align="right">Medication</td>
                            <td width="80%" align="left" >
						<%	if(medDisDate!=null && !medDisDate.equals("")){%>
								<input type="text" name="drugs" id="drugs" size="25" disabled="true" class="input_field_medium"/>
						<%	}else{%>
								<input type="text" name="drugs" id="drugs" size="25" class="input_field_medium"/>
						<%	}%>
								<input type="hidden" id="drugsID" name="drugsID"/>
								<input type="hidden" id="favUser" name="favUser" value="">
								<input type="hidden" id="favImage" name="favImage" value="">
								<input type="hidden" id="strength" name="strength"/>
								<input type="button" id="drugResetBtn" name="drugResetBtn" value="Clear" onClick="resetDrugValue()"/>
								<input type="checkbox" id="favCheck" name="favCheck" onClick="changeAutoCompleteSource(this.checked)"/>
								Search From Favourites 
							  <input type="button" id="favCheckB" name="favCheckB" value ="Favourites" onclick="displayFavourate()"/>
							  </td>
                          </tr>
                        </table></td>
                    </tr>
                    <tr>
                      <td><table class="odd" id="tblDrugs" border="0" width="100%">
                        </table>
                        <input type="hidden" name="drugstablelength" id="drugstablelength" />
                      </td>
                    </tr>
                    <tr>
						<td><fieldset class="step"><legend>Physician's Advice</legend></fieldset></td>
					</tr>
					<tr>
						<td width="100%">
							<table width="100%">
								<tr>
									<td align="right">Recommendations/Nutritional Advice</td>
									<td align="left"><textarea id="physianAdvice" name="physianAdvice" rows="3" cols="100"></textarea></td>
								</tr>
								<!-- <tr id="adviceAdmissionRow" style="display:none">
									<td align="right"><input type="checkbox" name="adviceAdmissionCheck" id="adviceAdmissionCheck" onclick="enable();"/>Advice Admission</td>
									<td align="left" id="adviceAdmissionTD" style="display:none"><textarea id="adviceAdmission" name="adviceAdmission" rows="3" cols="100"></textarea></td>								
								</tr> -->
								<tr id="adviceAdmissionRow" style="display:none">
									<td align="right">Advice Admission<span class="mandatory">*</span>
										<input type="radio" name="adviceAdmissionCheck" value="yes" id="adviceAdmissionCheck" onclick="enable(this.value)"   />Yes
										<input type="radio" name="adviceAdmissionCheck" value="No" id="adviceAdmissionCheck"  onclick="enable(this.value)">No
										<input type="hidden" name="adviceAdmissionHidden" value="" id="adviceAdmissionHidden"  />
									</td>
									<td align="left" id="adviceAdmissionTD" style="display:none"><textarea id="adviceAdmission" name="adviceAdmission" class="validate[required]" rows="3" cols="100"></textarea></td>								
								</tr>
								<tr id="pendingInvestigaionRow">
									<td align="right">Pending Investigations</td>
									<td align="left"><textarea id="pendingInvestigations" name="pendingInvestigations" rows="3" cols="100"></textarea></td>								
								</tr>
							</table>
						</td>
					</tr>

                    <tr id="ipdHead" style="display:none;">
                      <td ><fieldset class="step">
                        <legend>Diet Order</legend>
                        </fieldset></td>
                    </tr>
                    <tr id="ipdDiet" style="display:none;">
                      <td><table width="100%" border="0" cellspacing="6">
                          <tr class="hder">
                            <td align="right" width="22%">Meal Type</td>
                            <td align="left">Diet type</td>
                          </tr>
                          <tr >
                            <td align="right">Break Fast
                              <input type="hidden" id="mealType1" name="mealType1" value="Breakfast"/></td>
					  <%		if(medDisDate!=null && !medDisDate.equals("")){%>
									<td align="left"><select name="dietType1" id="dietType1" class="input_field_mdropdown">
										<option  value="">Select</option>
										</select>
									</td>
					<%			}else{%>
									<td align="left"><select name="dietType1" id="dietType1" class="input_field_mdropdown">
										<option  value="">Select</option>
									<% 	try{
											Hashtable ht=  util.getDietTypeByFlag("1");
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int bloodGroupId=0;
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();%>
												<option value="<%=id%>" > <%=desc%></option>
										<% 	} 
										}catch(Exception ex){ex.printStackTrace();} %>
									  </select>
									</td>
					<%			}%>
                          </tr>
                          <tr >
                            <td align="right">Lunch
                              <input type="hidden" id="mealType2" name="mealType2" value="Lunch"/></td>
					   <%		if(medDisDate!=null && !medDisDate.equals("")){%>
									<td align="left"><select name="dietType2" id="dietType2" class="input_field_mdropdown">
										<option  value="">Select</option>
										</select>
									</td>
						<%		}else{%>
									<td align="left"><select name="dietType2" id="dietType2" class="input_field_mdropdown">
										<option  value="">Select</option>
										<% try{
											Hashtable ht=  util.getDietTypeByFlag("0");
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int bloodGroupId=0;
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();%>
												<option value="<%=id%>" > <%=desc%></option>
										<%  }
										}catch(Exception ex){ex.printStackTrace();} %>
									  </select>
									</td>
					<%			}%>
                          </tr>
                          <tr>
                            <td align="right">Dinner
                              <input type="hidden" id="mealType3" name="mealType3" value="Dinner"/></td>
					   <%		if(medDisDate!=null && !medDisDate.equals("")){%>
									<td align="left"><select name="dietType3" id="dietType3" class="input_field_mdropdown">
										<option  value="">Select</option>
										</select>
									</td>
						<%		}else{%>
									<td align="left"><select name="dietType3" id="dietType3" class="input_field_mdropdown">
										<option  value="">Select</option>
										<% try{
											Hashtable ht=  util.getDietTypeByFlag("0");
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int bloodGroupId=0;
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();%>
												<option value="<%=id%>" > <%=desc%></option>
										<%	}
										}catch(Exception ex){ex.printStackTrace();} %>
									  </select>
									</td>
						<%		}%>
                          </tr>
                        </table>
                        <input type="hidden" name="dietTblLength" id="dietTblLength" value="3"/>
                      </td>
                    </tr>
					<tr id="appointment">
						<td ><fieldset class="step"><legend>Follow up date</legend></fieldset></td>
					</tr>
					<tr id="appiontmentTblRow">
						<td>
							<table id="appointmentTable" border="0" width="100%">
								
							</table>
							<input type="hidden" name="appointmentTableLength" id="appointmentTableLength" />
						</td>
					</tr>
					<tr>
						<td>
							<table width="100%" border="0">
								<tr id="appointmentBookRow">
								     <td align="left" >Appointment Date</td>
									<td align="left">  <input type="text" name="appointmentDate" id="appointmentDate" class="input_field_medium validate[optional,custom[custdate]] text-input datepicker" readonly /><input type="button" name="appointmentButn" id="appointmentButn" value="Book Appointment" onclick="getBooKAppointment('<%=consDocId%>','<%=patId%>');"/><input type="button" name="butn" id="butn" value="Get Appointment Info" onclick="getScheduleDetailsOfPatient('<%=patId%>');" /></td>									
								</tr>
								<tr id="followupadviceRow">
								 <td align="left" >Follow up advise</td>
								 <td align="left"><textarea id="followupAdvice" name="followupAdvice" rows="3" cols="100"></textarea></td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<input type="hidden" name="previousOrders" id="previousOrders">
						<input type="hidden" name="tatId" id="tatId"/>
						<td align="right" style="position: fixed; top: 326px; right: 12px;">
							<input type="button" name="orderSave" id="orderSave" value="Save" style=" background-color: #00FF00; "/>
						</td>
                    </tr>
                  </table></td>
				</tr>
            </table>
          </form>
		</div>
		<div class="tab-page" id="print_preview">
            <h2 id="tab3" class="tab">Print Preview</h2>
            <script type="text/javascript">
				tabPane.addTabPage( document.getElementById( "print_preview" ) );
			</script>
			<script>
				function openPrintPage(){
					w = 835;
					h = 650;
					var left 		= 	(screen.width/2)-(w/2)+85;
					var top 		= 	(screen.height/2)-(h/2)-32;
					window.open('opFollowUpNotePrint.jsp?opdTatID='+<%=opdTatID%>,'OP Note Print','toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=835, height=450, top='+top+', left='+left);
					
				}
			</script>
        <form id="previewForm" name="previewForm" method="POST">
            <table width="100%" border="0">
				<tr  id="patientsConditionRow">
					<td width="20%"><b>Chief�Complaint</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td width="65%"><div id="patientsConditionPP" style="white-space: pre-line" ></div></td>
				</tr>
				
				<tr id="pr1Row">
					<td width="28%"  valign="top" ><b>Past Medical History</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="pr1PP" style="white-space: pre-line" ></div></td>
				</tr>
				
				<tr id="pr111Row">
					<td width="28%"  valign="top" ><b>Past Surgical History</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="pr111PP" style="white-space: pre-line" ></div></td>
				</tr>
				
				<tr id="">
					<td colSpan="3" ><fieldset class="step">
					<legend>Physical Examination</legend>
					</fieldset></td>
				</tr>
				<tr  id="generalExaminationRow" class="break">
					<td width="25%" valign="top"><b>General Examination</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td width="65%"><div id="generalExaminationPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="headAndNeckRow" class="break">
					<td width="28%" valign="top"><b>Head & Neck</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="headAndNeckPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="eyesRow" class="break">
					<td width="28%" valign="top"><b>Eyes</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="eyesPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="entRow" class="break">
					<td width="28%" valign="top"><b>ENT</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="entPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="lungsRow" class="break">
					<td width="28%" valign="top" ><b>Lungs</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="lungsPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="heartRow" class="break" >
					<td width="28%" valign="top"><b>Heart</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="heartPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="abdomenRow" class="break">
					<td width="28%" valign="top" ><b>Abdomen</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="abdomenPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="rectalRow" class="break">
					<td width="28%" valign="top" ><b>Rectal</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="rectalPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="pelvisRow" class="break">
					<td width="28%" valign="top" ><b>Pelvis</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="pelvisPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="extremitiesRow" class="break" >
					<td width="28%"  valign="top" ><b>Extremities</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="extremitiesPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr style="display:none" id="neurologicalRow" class="break">
					<td width="28%" valign="top" ><b>Neurological</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="neurologicalPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr >
					<td colSpan="3" ><fieldset class="step">
					  <legend>Vitals</legend>
					  </fieldset></td>
				</tr>
				<tr  id="tempRow" class="break">
					<td width="28%" valign="top" ><b>Temp</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="tempPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="prRow" class="break" >
					<td width="28%" valign="top" ><b>PR</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="prPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr id="rrRow" class="break" >
					<td width="28%"  valign="top" ><b>RR</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="rrPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="bpRow" class="break" >
					<td width="28%" valign="top" ><b>BP</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="bpPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="weightRow" class="break">
					<td width="28%" valign="top" ><b>Weight</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="weightPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="heightRow" class="break">
					<td width="28%" valign="top" ><b>Height</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="heightPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="bmiRow" class="break" >
					<td width="28%" valign="top" ><b>BMI</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="bmiPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr id="spo2Row" class="break" >
					<td width="28%" valign="top" ><b>SPO2</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="spo2PP" style="white-space: pre-line" ></div></td>
				</tr>
				
				<tr id="pd11Row" class="break" >
					<td width="28%" valign="top" ><b>Provisional Diagnosis</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="pd11PP" style="white-space: pre-line" ></div></td>
				</tr>
				
				<tr >
					<td colSpan="3"><fieldset class="step">
					<legend>Plan Of Care</legend>
					</fieldset></td>
				</tr>
				
				<tr id="pd1111Row" class="break" >
					<td width="28%" valign="top" ><b>Surgical Intervention</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="pd1111PP" style="white-space: pre-line" ></div></td>
				</tr>
				
				<tr  id="laboratoryRow" class="break">
					<td width="28%" valign="top" ><b>Laboratory</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="laboratoryPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="radiologyRow" class="break" >
					<td width="28%" valign="top" ><b>Radiology</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="radiologyPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="recommendationsRow" class="break" >
					<td width="28%" valign="top" ><b>Recommendations/Nutritional Advice</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="physianAdviceCheckPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="othersRow" class="break" >
					<td width="28%"  valign="top" ><b>Others</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="othersPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="impressionRow" class="break" >
					<td width="28%" valign="top" ><b>Impression</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="impressionPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="prevInvestigationsRow" class="break">
					<td width="28%" valign="top" ><b>Previous Investigations (External)</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="prevInvestigationsPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="medicationsRow" class="break">
					<td width="28%" valign="top" ><b>Medications</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td width="30%"><div id="medicationsPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="followUpAdviceRow" class="break" >
					<td width="28%" valign="top" ><b>Follow Up Advice</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="followUpAdvicePP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr  id="remarksRow" class="break" >
					<td width="28%" valign="top" ><b>Remarks</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="remarksPP" style="white-space: pre-line" ></div></td>
				</tr>
               
			       <tr  id="dateFollowUP" class="break" >
					<td width="28%" valign="top" ><b>Date</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="DateRowPP" style="white-space: pre-line" ></div></td>
				</tr>
				 <tr id="nextAppointRowPP">
					<td colSpan="3"><fieldset class="step">
					  <legend>Follow Up Date</legend>
					  </fieldset></td>
				  </tr>
				 
				  <tr>
					<td colSpan="3">
						<table id="nextAppointmentTablePP" border="0" width="100%">
							<input type="hidden" name="nextAppointmentTableLengthPP" id="nextAppointmentTableLengthPP" />
						</table>
					</td>
				  </tr>
				  <tr>
					<td colSpan="3">
						<table id="appointmentTablePP" border="0" width="100%">
							<input type="hidden" name="appointmentTableLengthPP" id="appointmentTableLengthPP" />
						</table>
					</td>
				  </tr>
				<tr style="display:none" id="addendumNotesPPRow" class="break">
					<td width="28%" valign="top" ><b>Addendum Note</b></td>
					<td width="10%" valign="top" ><b>:</b></td>
					<td><div id="addendumNotesPP" style="white-space: pre-line" ></div></td>
				</tr>
				<tr style="display:none" id="addendumByPPRow"><td align='right' colspan='3'><b><div id="addendumByPP" style="white-space: pre-line" ></div></b>&nbsp;&nbsp;&nbsp;<i><div id="addendumDatePP" style="white-space: pre-line" ></div></i></td></tr>	
	
				  <tr align="right">
					<td colSpan="3">
						<input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()"/>
						<label id="attendingDoctorLbl" style="display:none;"></label>
						<label id="attndDoc" style="display:none;"></label>
						<label id="speciality" style="display:none;"></label>
					</td>
				  </tr>
             
            </table>
          </form>
        </div>
	<!--	<div class="tab-page" id="prev_cons_note_page" >
			<h2 id="tab4" class="tab">Previous Consultant Note</h2>
			<script type="text/javascript">tabPane.addTabPage( document.getElementById( "prev_cons_note_page" ) );</script>
			<script>
				var chiefComplaints = "";
				var historyIllNess = "";
				var painScore = "";
				var allergies = "";
				var surgicalHistory = "";
				var medicalHistory = "";
				var immunization = "";
				var familyHistory = "";
				var medication = "";
				var personalHistory = "";
				var occupation = "";
				var menstrual = "";
				var obstetric = "";
				var labServ = "";
				var radServ = "";
				var otherServ = "";
				
				var chiefCount=0;
				var historyIllCount=0;
				var painScoreCount=0;
				var allergiesCount=0;
				var surCount=0;
				var medCount=0;
				var immunizationCount=0;
				var familyHistCount=0;
				var personalHistCount=0;
				var medicationCount=0;
				var occupationCount=0;
				var rosCount=0;
				var genExamCount=0;
				var pdCount=0
				var fdCount=0;
				var l=0;
				var r=0;
				var o=0;
				var drugsCount=0;
				var genInstCount=0;
				var procCount=0;
				var reffCount=0;
				var appointmentCount=0;
				var nextAppointmentCount=0;
				var vitalsCount=0;
				var physicianAdvCount=0;
				var admissionAdvCount=0
				var pendingInvestCount=0;
				var followupAdviceCount=0;
				$('#tab4').live('click', function (event) {
					reqCount++;
					var epdId=document.getElementById('episodeID').value;
					var patId=document.getElementById('patientID').value;
					var docId=document.getElementById('consDoctorId').value;
					var consDocDeptId=document.getElementById('consDocDeptId').value;
					if(reqCount<=1){
						getPrevEncounterDetails(patId,consDocDeptId,docId,epdId);
					}
				});
				function getPrevEncounterDetails(patId,consDocDeptId,docId,epdId){
					var epdType=document.getElementById('episodeType').value;
					var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=getPrevEncounterDetails", {type: "data", patientId:patId,consDocDeptId:consDocDeptId,consDocId:docId,currentEncounterId:epdId ,success: function (data){} })
					.done(function(responseText) { 
						if(responseText != "") {
							details	=	responseText.split(",");
							if(details.length>=1 && (details[0]!='undefined' || details[0]!=undefined)){
								tatId = details[0];
							}
							if(details.length>=2 && (details[1]!='undefined' || details[1]!=undefined)){
								epdId = details[1];
							}
							if(details.length>=3 && (details[2]!='undefined' || details[2]!=undefined)){
								docId = details[2];
							}
							chiefComplaints = "";
							historyIllNess = "";
							painScore = "";
							allergies = "";
							surgicalHistory = "";
							medicalHistory = "";
							immunization = "";
							familyHistory = "";
							medication = "";
							personalHistory = "";
							occupation = "";
							menstrual = "";
							obstetric = "";
							labServ = "";
							radServ = "";
							otherServ = "";
							
							chiefCount=0;
							historyIllCount=0;
							painScoreCount=0;
							allergiesCount=0;
							surCount=0;
							medCount=0;
							immunizationCount=0;
							familyHistCount=0;
							personalHistCount=0;
							medicationCount=0;
							occupationCount=0;
							rosCount=0;
							genExamCount=0;
							pdCount=0
							fdCount=0;
							l=0;
							r=0;
							o=0;
							drugsCount=0;
							genInstCount=0;
							procCount=0;
							reffCount=0;
							appointmentCount=0;
							nextAppointmentCount=0;
							vitalsCount=0;
							physicianAdvCount=0;
							admissionAdvCount=0
							pendingInvestCount=0;
							followupAdviceCount=0;
							
							getChiefComplaintsForPP(epdId,epdType,tatId);
							getPatHistPresentIllnessForPP(epdId,epdType,tatId);
							getPatPainScoreForPP(epdId,epdType,tatId);
							getPatAllergiesForPP(epdId,epdType);
							getSurgicalHistoryForPP(epdId,epdType,tatId);
							getImmunizationForPP(epdId,epdType,tatId);
							getFamilyHistoryForPP(epdId,epdType,tatId);
							getPersonalHistoryForPP(epdId,epdType,tatId);
							getMedicationHistForPP(epdId,epdType,tatId);
							getOccupationalHistForPP(epdId,epdType,tatId);
							getMenstrualHistForPP(epdId,epdType,tatId);
							getObstetricHistForPP(epdId,epdType,tatId);
							getChildBirthForPP(epdId,epdType,tatId);
							getVitalsForPP(epdId,epdType);
							getROSForPP(epdId,epdType,tatId);
							getGenExaminationForPP(epdId,epdType,tatId);
							getDiagnosisForPP(epdId,epdType,tatId);
							getServicesForPP(epdId,epdType,docId,tatId);
							if(epdType=='opd' || epdType=='hlck' || epdType=='proc'){
								getOpdDrugsForPP(epdId,epdType,docId,tatId);
							}else{
								getIpdDrugsForPP(epdId,epdType,tatId);
							}
							//getDietForPP(epdId,epdType);
							getGenInstructionsForPP(epdId,epdType);
							getProceduresForPP(epdId,epdType,tatId);
							getCrossReferenceForPP(epdId,epdType,tatId);
							getScheduleDetailsOfPatientPP(patId,tatId);
							getPhysicianAdviceForPP(epdId,epdType,docId,tatId);
							getPendingInvestigationForPP(epdId,epdType,docId,tatId);
							getFollowUpAdviceForPP(epdId,epdType,docId,tatId);
							getSignOffTime(epdId,tatId);
						}else{
							jQuery.blockUI( { 
								theme:     true, 
								title:    'OP Follow UP Note', 
								message:  'Consultant Note is not exist for this patient', 
								timeout:   3000 
							});	
						}
					})
				}
			</script>
			<form>
				<table  style="border:0px solid #000;" width="100%" >
					<tbody>
						<tr>
							<td width="100%" colSpan="1">
								<table width="100%" cellpadding="0" cellspacing="12">
									<tr id="ccRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend valign="top">Chief complaints</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<div id ="chief" class="prntNml" style="white-space: pre-line;width:100%;" ></div>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="illRow"> 
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>History Of Presenting Illness</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<div id ="presentIllness" class="prntNml" style="white-space: pre-line;width:100%;" >
														</div>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="painScoreRow"> 
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Pain Score</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<div id ="painScore1" class="prntNml" style="white-space: pre-line;width:100%;" >
														</div>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="allergiesRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Allergies</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<div id ="allergies" class="prntNml" style="white-space: pre-line;width:100%;">
														</div>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									
									<tr id="medicalRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Past Medical History</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<div id ="medical" class="prntNml" style="white-space: pre-line;width:100%;">
														</div>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="surgRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Past Surgical History</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<div id ="surgical" class="prntNml" style="white-space: pre-line;width:100%;">
														</div>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="immunRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Immunizations</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<div id ="immunTbl" class="prntNml" style="white-space: pre-line;width:100%;">
														</div>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="famRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Family History</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<table id ="fHistory" class="prntNml" style="white-space: pre-line;width:100%;">
															<tr width="100%">
																<td id ="fHistoryData"></td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="persRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Social History</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<table id ="pHistory" class="prntNml" style="white-space: pre-line;width:100%;">
															<tr width="100%">
																<td id ="pHistoryData"></td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="coMorbidRow" style="display:none">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Co-Morbid History</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<table id ="coMrbdHistory" class="prntNml" style="white-space: pre-line;width:100%;">
															<tr width="100%">
																<td id ="coMrbdHistoryData"></td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="medRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Medication History</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<table id ="medctnHistory" class="prntNml" style="white-space: pre-line;width:100%;">
															<tr width="100%">
																<td id ="medctnHistoryData"></td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="occupRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Occupational History</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<div id ="oHistory" class="prntNml" style="white-space: pre-line;width:100%;">
														</div>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="menstRow">
										<td>
											<table width="100%" id="normalMenstrualTbl" >
												<tr>
													<td valign="top" width="100%">
														<fieldset class="step"> <legend>Menstrual History</legend> </fieldset>
													</td>
												</tr>
												<tr>
													<td>
														<table id ="menstrualTblPP" class="prntNml" style="border-spacing:0px;" width="100%">
														</table>	
														 <input type="hidden" name="menstrualTblPPL" id="menstrualTblPPL" />
													</td>
												</tr>
											</table>
											<table width="100%" id="othersMenstrualTbl" style="display:none">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Menstrual History</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<div id ="othersMenstrualTblPP" class="prntNml" style="white-space: pre-line;width:100%;">
														</div>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="obsRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="100%" id="normalObstetricTbl" >
														<fieldset class="step"> <legend>Obstetric History</legend> </fieldset>
													</td>
												</tr>
												<tr>
													<td><table class="odd" class="prntNml" id="obstetricTblPP" border="0" width="100%">
													  </table>
													  <input type="hidden" name="obstetricTblPPL" id="obstetricTblPPL" />
													</td>
												</tr>
											</table>
											<table width="100%" id="othersObstetricTbl" style="display:none">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Obstetric History</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<div id ="othersObstHistory" class="prntNml" style="white-space: pre-line;width:100%;">
														</div>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="childRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="100%">
														<fieldset class="step"> <legend>Child Birth History</legend> </fieldset>
													</td>
												</tr>
												<tr>
													<td>
														<td><table class="odd" class="prntNml" id="birthTblPP" style="border-spacing:0px;" width="100%">
														  </table>
														  <input type="hidden" name="birthTblPPL" id="birthTblPPL" />
														</td>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									
									<tr id="rosRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Review Of System</legend> </fieldset>
													</td>
												</tr>
												<tr>
													<td>
														<table id ="ros" style="border-spacing: 0px;" width="100%">
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									
									<tr id="genExamRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Physical Examination</legend> </fieldset>
													</td>
												</tr>
												<tr id="vitalsRow">
													<td>
														<table width="100%">
															<tr>
																<td valign="top" width="25%" style="font-size: 13px;"><b>Vitals</b></td>
																<td width="2%" valign="top" style="font-size: 12px;"><b>:</b></td>
																<td width="73%">
																	<table id ="vitalsTable" style="border-spacing:0px;" width="100%">
																		<tr class="prntNml"><td>Temperature : <label id="vitTempPP1" ></label></td></tr>
																		<tr class="prntNml"><td>Pulse Rate : <label id="vitPulseRatePP1" ></label></td></tr>
																		<tr class="prntNml"><td>Resp. Rate : <label id="vitRespPP1" ></label></td></tr>
																		<tr class="prntNml"><td>BP : <label id="vitBpPP1" ></label></td></tr>
																		<tr class="prntNml"><td>SPO2 : <label id="vitSpo2PP1" ></label> </td></tr>
																		<tr class="prntNml"><td>Weight : <label id="vitWeightPP1" ></label></td></tr>
																		<tr class="prntNml"><td>Height : <label id="vitHeightPP1" ></label></td></tr>
																		<tr class="prntNml"><td>BMI : <label id="bmiVitPP1" ></label></td></tr>
																	</table>
																</td>
															</tr>
														</table>
													</td>
												</tr>
												<tr>
													<td>
														<table id ="genExamination" style="border-spacing: 0px;" width="100%"></table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="impressionRow">
										<td valign="top" width="25%">
											<fieldset class="step"> <legend>Impressions</legend> </fieldset>
										</td>
									</tr>
									<tr id="pdRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%" style="font-size: 13px;" ><b>Provisional Diagnosis</b></td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<table id ="pDiagnosis" style="border-spacing:0px;" width="100%"></table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="fdRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%" style="font-size: 13px;"><b>Final Diagnosis</b></td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<table id ="fDiagnosis" style="border-spacing:0px;" width="100%"></table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="servicesRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Plan Of Care</legend> </fieldset>
													</td>
												</tr>
												<tr id="laboratoryRow">
													<td valign="top" width="25%" style="font-size: 12px;"><b>Laboratory</b></td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%"  style="font-family:Tahoma;font-size:13px"><div id ="laboratoryTbl"   style="white-space: pre-line;width:100%;" ></div></td>
												</tr>
												<tr id="radiologyRow">
													<td valign="top" width="25%" style="font-size: 12px;"><b>Radiology</b></td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%" style="font-family:Tahoma;font-size:13px"><div id ="radiologyTbl"  style="white-space: pre-line;width:100%;" ></div></td>
												</tr>
												<tr id="othersRow" >
													<td valign="top" width="25%" style="font-size: 12px;"><b>Others</b></td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%" style="font-family:Tahoma;font-size:13px"><div id ="othersTbl"  style="white-space: pre-line;width:100%;"></div></td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="drugsRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Medications</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<table id ="drugsTable" style="border-spacing: 0px;" width="100%"></table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="genInstRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top">
														<fieldset class="step"> <legend>General Instruction</legend> </fieldset>
													</td>
												</tr>
												<tr>
													<td>
														<table id ="genInstTable" style="border-spacing: 0px;" width="100%"></table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="procRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Record Procedure</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<table id ="procTable" style="border-spacing:0px;" width="100%">
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="phyAdviceRow" style="display:none">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Recommendations/Nutritional Advice</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<table id ="phyAdviceTable" style="border-spacing:0px;" width="100%"></table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="admissionAdviceRow" style="display:none">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Advice Admission</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<table id ="admissionAdviceTable" style="border-spacing:0px;" width="100%"></table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="pendingInvestRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Pending Investigation</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<table id ="pendingInvestTable" style="border-spacing:0px;" width="100%"></table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="refRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top">
														<fieldset class="step"> <legend>Referral</legend> </fieldset>
													</td>
												</tr>
												<tr>
													<td>
														<table id ="crossReffTable" style="border-spacing: 0px;" width="100%"></table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="appRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top">
														<fieldset class="step"> <legend>Follow Up Date</legend> </fieldset>
													</td>
												</tr>
												<tr>
													<td>
														<table id ="appTable" style="border-spacing: 0px;" width="100%"></table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="nextAppRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Next Appointment Date</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<label id ="nextAppointmentDate" style=" font-size:13px;"></label>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="followUPAdviceRow">
										<td>
											<table width="100%">
												<tr>
													<td valign="top" width="25%">
														<fieldset class="step"> <legend>Follow Up Advice</legend> </fieldset>
													</td>
													<td width="2%" valign="top" ><b>:</b></td>
													<td width="73%">
														<table id ="followupAdivceTable" style="border-spacing: 0px;" width="100%">
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<tr class="prntSign">
										<td style=" padding:0px 5px; font-size:13px; margin-top:-3px;">
											<i>This document is electronically signed by <label id="attndDoc1"></label></i>
										</td>
									</tr>
									<tr align="right">
										<td>
											<table width="100%">
												<tr>
													<td id="noteSignOfUserPrt" align="right" width="75%"></td>
													<td id="noteSignOftimePrt" align="right"></td>
												</tr>
											</table>
										</td>
									</tr>
									
								</table>
							</td>
						</tr>
					</tbody>
				</table>	
			</form>
		</div> -->
			</div>
		</div>	
			<input type="hidden" name='redgNo' id='redgNo'>	
			<input type="hidden" name='recommendationsPP' id='recommendationsPP'>
            <img id="bCode" height="25" width="210" style="display:none;"/>	
		</div>
	</div>
	<script>
	
		if ("webkitSpeechRecognition" in window) {
      //Chief Complaint Start here 
		const patientsCondition = new webkitSpeechRecognition();
        patientsCondition.continuous = true; // Continuous speech recognition
        patientsCondition.interimResults = true; // Provide interim results 
		function startR(){
			patientsCondition.start();
		}
		function stopR(){
			patientsCondition.stop();
		}
        patientsCondition.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("patientsCondition").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//Chief Complaint end here
		//Past Medical History Start here 
		const pastMedicalHistory  = new webkitSpeechRecognition();
        pastMedicalHistory.continuous = true; // Continuous speech recognition
        pastMedicalHistory.interimResults = true; // Provide interim results 
		function startRpr1(){
			pastMedicalHistory.start();
		}
		function stopRpr1(){
			pastMedicalHistory.stop();
		}
        pastMedicalHistory.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("pr1").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//Past Medical History end here
		//Past Surgical History Start here 
		const pastSurgicalHistory  = new webkitSpeechRecognition();
        pastSurgicalHistory.continuous = true; // Continuous speech recognition
        pastSurgicalHistory.interimResults = true; // Provide interim results 
		function startRpr111(){
			pastSurgicalHistory.start();
		}
		function stopRpr111(){
			pastSurgicalHistory.stop();
		}
        pastSurgicalHistory.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("pr111").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//Past Surgical History end here
		//General Examination Start here 
		const generalExamination  = new webkitSpeechRecognition();
        generalExamination.continuous = true; // Continuous speech recognition
        generalExamination.interimResults = true; // Provide interim results 
		function startRGE(){
			generalExamination.start();
		}
		function stopRGE(){
			generalExamination.stop();
		}
        generalExamination.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("generalExamination").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//General Examination end here
		//Provisional Diagnosis Start here 
		const provisionalDiagnosis  = new webkitSpeechRecognition();
        provisionalDiagnosis.continuous = true; // Continuous speech recognition
        provisionalDiagnosis.interimResults = true; // Provide interim results 
		function startRPD(){
			provisionalDiagnosis.start();
		}
		function stopRPD(){
			provisionalDiagnosis.stop();
		}
        provisionalDiagnosis.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("pd11").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//Provisional Diagnosis end here
		//Surgical Intervention Start here 
		const surgicalIntervention  = new webkitSpeechRecognition();
        surgicalIntervention.continuous = true; // Continuous speech recognition
        surgicalIntervention.interimResults = true; // Provide interim results 
		function startRpd1111(){
			surgicalIntervention.start();
		}
		function stopRpd1111(){
			surgicalIntervention.stop();
		}
        surgicalIntervention.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("pd1111").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//Surgical Intervention end here
		//Others Start here 
		const recOthers  = new webkitSpeechRecognition();
        recOthers.continuous = true; // Continuous speech recognition
        recOthers.interimResults = true; // Provide interim results 
		function startROthers(){
			recOthers.start();
		}
		function stopROthers(){
			recOthers.stop();
		}
        recOthers.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("others").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//Others end here
		//Impression Start here 
		const recImpression  = new webkitSpeechRecognition();
        recImpression.continuous = true; // Continuous speech recognition
        recImpression.interimResults = true; // Provide interim results 
		function startRImpression(){
			recImpression.start();
		}
		function stopRImpression(){
			recImpression.stop();
		}
        recImpression.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("impression").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//Impression end here
		//Previous Investigations (External) Start here 
		const recPI  = new webkitSpeechRecognition();
        recPI.continuous = true; // Continuous speech recognition
        recPI.interimResults = true; // Provide interim results 
		function startRPE(){
			recPI.start();
		}
		function stopRPE(){
			recPI.stop();
		}
        recPI.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("prevInvestigations").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//Previous Investigations (External) end here
		//Remarks Start here 
		const recRemarks  = new webkitSpeechRecognition();
        recRemarks.continuous = true; // Continuous speech recognition
        recRemarks.interimResults = true; // Provide interim results 
		function startRemarks(){
			recRemarks.start();
		}
		function stopRemarks(){
			recRemarks.stop();
		}
        recRemarks.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("remarks").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//Remarks end here
		//HeadAndNeack  Start here 
		const recHeadAndNeack  = new webkitSpeechRecognition();
        recHeadAndNeack.continuous = true; // Continuous speech recognition
        recHeadAndNeack.interimResults = true; // Provide interim results 
		function startHeadAndNeack(){
			recHeadAndNeack.start();
		}
		function stopHeadAndNeack(){
			recHeadAndNeack.stop();
		}
        recHeadAndNeack.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("headAndNeck").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//HeadAndNeack end here
		//eyes  Start here 
		const recEyes  = new webkitSpeechRecognition();
        recEyes.continuous = true; // Continuous speech recognition
        recEyes.interimResults = true; // Provide interim results 
		function startEyes(){
			recEyes.start();
		}
		function stopEyes(){
			recEyes.stop();
		}
        recEyes.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("eyes").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//eyes end here
		//ent  Start here 
		const recEnt  = new webkitSpeechRecognition();
        recEnt.continuous = true; // Continuous speech recognition
        recEnt.interimResults = true; // Provide interim results 
		function startEnt(){
			recEnt.start();
		}
		function stopEnt(){
			recEnt.stop();
		}
        recEnt.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("ent").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//ent end here
		//lungs  Start here 
		const recLungs  = new webkitSpeechRecognition();
        recLungs.continuous = true; // Continuous speech recognition
        recLungs.interimResults = true; // Provide interim results 
		function startLungs(){
			recLungs.start();
		}
		function stopLungs(){
			recLungs.stop();
		}
        recLungs.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("lungs").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//lungs end here
		//heart  Start here 
		const recHeart  = new webkitSpeechRecognition();
        recHeart.continuous = true; // Continuous speech recognition
        recHeart.interimResults = true; // Provide interim results 
		function startHeart(){
			recHeart.start();
		}
		function stopHeart(){
			recHeart.stop();
		}
        recHeart.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("heart").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//heart end here
		//abdomen  Start here 
		const recAbdomen  = new webkitSpeechRecognition();
        recAbdomen.continuous = true; // Continuous speech recognition
        recAbdomen.interimResults = true; // Provide interim results 
		function startAbdomen(){
			recAbdomen.start();
		}
		function stopAbdomen(){
			recAbdomen.stop();
		}
        recAbdomen.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("abdomen").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//abdomen end here
		//abdomen  Start here 
		const recRectal  = new webkitSpeechRecognition();
        recRectal.continuous = true; // Continuous speech recognition
        recRectal.interimResults = true; // Provide interim results 
		function startRectal(){
			recRectal.start();
		}
		function stopRectal(){
			recRectal.stop();
		}
        recRectal.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("rectal").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//abdomen end here
		//pelvis  Start here 
		const recPelvis  = new webkitSpeechRecognition();
        recPelvis.continuous = true; // Continuous speech recognition
        recPelvis.interimResults = true; // Provide interim results 
		function startPelvis(){
			recPelvis.start();
		}
		function stopPelvis(){
			recPelvis.stop();
		}
        recPelvis.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("pelvis").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//pelvis end here
		//extremities  Start here 
		const recExtremities  = new webkitSpeechRecognition();
        recExtremities.continuous = true; // Continuous speech recognition
        recExtremities.interimResults = true; // Provide interim results 
		function startExtremities(){
			recExtremities.start();
		}
		function stopExtremities(){
			recExtremities.stop();
		}
        recExtremities.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("extremities").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//extremities end here
		//neurological  Start here 
		const recNeurological  = new webkitSpeechRecognition();
        recNeurological.continuous = true; // Continuous speech recognition
        recNeurological.interimResults = true; // Provide interim results 
		function startNeurological(){
			recNeurological.start();
		}
		function stopNeurological(){
			recNeurological.stop();
		}
        recNeurological.onresult = (event) => {
          for (let i = event.resultIndex; i < event.results.length; i++) {
            if (event.results[i].isFinal) {
              document.getElementById("neurological").value += event.results[i][0].transcript + " ";
            }
          }
        };
		//neurological end here

      } else {
        // Display a message in the console if Speech Recognition API is not available
        console.log("Speech Recognition Not Available");
      }
	  
	 /*  var abc = val;
	  alert(abc)
		stopR(abc) */
	//}
	
	
	 
	
/*	if ("webkitSpeechRecognition" in window) {
       // if(document.getElementById("patientsCondition").id=="patientsCondition"){
		const recognition1 = new webkitSpeechRecognition();
        recognition1.continuous = true; // Continuous speech recognition
        recognition1.interimResults = true; // Provide interim results while speaking
		//}
		//alert();
		function startR(val){
			recognition1.start();
		}
		
        function stopR(){
          recognition1.stop();
        };

        // Event listener for the "result" event when speech is recognized
        recognition1.onresult = (event) => {
          // Process each recognized speech result
          for (let i = event.resultIndex; i < event.results.length; i++) {
            // Check if the current result is final (not an interim result)
            if (event.results[i].isFinal) {
              // Append the recognized transcript to the overall transcript variable
              document.getElementById("patientsCondition").value += event.results[i][0].transcript + " ";
            }
          }
          // Update the transcriptElement to display the current transcript
			//console.log(transcript);
         // transcriptElement.value = transcript;
        };
      } else {
        // Display a message in the console if Speech Recognition API is not available
        console.log("Speech Recognition Not Available");
      }
*/
	</script>
	
</body>
