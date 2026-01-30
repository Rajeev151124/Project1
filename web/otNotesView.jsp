<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.SurgeonNotesOtTbl" %>
<%@ page import="com.cgsl.neura.bean.OtWorklistTbl" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.text.DateFormat"%>
<% Utility util = Utility.getInstance(); %>

<head>
	<meta charset="utf-8">
	<title>OT Notes</title>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	
	<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css"> 
	<script src="autocompleteManager/cgslJquery.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
	
	<script>
		$(function() {
			$( "#tabs" ).tabs().addClass( "ui-tabs-vertical ui-helper-clearfix" );
			$( "#tabs li" ).removeClass( "ui-corner-top" ).addClass( "ui-corner-left" );
		});
		
		$(document).ready(function(){
			document.getElementById("otId").value='<%=request.getParameter("otWorklistId")%>';
		<%	OtWorklistTbl otBean	=	(OtWorklistTbl)util.getObject("OtWorklistTbl","otWorklistId","",Integer.parseInt(request.getParameter("otWorklistId")),0);	
			if(otBean!=null){
				if(otBean.getOtShedulingTbl()!=null && otBean.getOtShedulingTbl().getOtRequestDetailsTbl()!=null){	%>
					document.getElementById("otReqId").value='<%=otBean.getOtShedulingTbl().getOtRequestDetailsTbl().getOtRequestId()%>';
			<%	}
				if(otBean.getIsPreOpNurNote()==null){	%>
					document.getElementById("preOpNurId").style	=	"display:none";
			<%	}else if(otBean.getIsPreOpNurNote().equals("0")){	%>
					document.getElementById("preOpNurRec").innerHTML	=	"*";
			<%	}
				if(otBean.getIsIntraOpNurNote()==null){	%>
					document.getElementById("intraOpNurId").style	=	"display:none";
			<%	}else if(otBean.getIsIntraOpNurNote().equals("0")){	%>
					document.getElementById("intraOpNurRec").innerHTML	=	"*";
			<%	}
				if(otBean.getIsPostOpNurNote()==null){	%>
					document.getElementById("postOpNurId").style	=	"display:none";
			<%	}else if(otBean.getIsPostOpNurNote().equals("0")){	%>
					document.getElementById("postOpNurRec").innerHTML	=	"*";
			<%	}
				if(otBean.getIsPreOpNote()==null){	%>
					document.getElementById("preOpNotesId").style	=	"display:none";
			<%	}else if(otBean.getIsPreOpNote().equals("0")){	%>
					document.getElementById("preOpNotesRec").innerHTML	=	"*";
			<%	}
				if(otBean.getIsSurgeonNoteRecorded()==null){	%>
					document.getElementById("surgeonNotesId").style	=	"display:none";
			<%	}
				if(otBean.getIsPostOpNote()==null){	%>
					document.getElementById("postOpNotesId").style	=	"display:none";
			<%	}else if(otBean.getIsPostOpNote().equals("0")){	%>
					document.getElementById("postOpNotesRec").innerHTML	=	"*";
			<%	}
				if(otBean.getIsPreOpChecklist()==null){	%>
					document.getElementById("preOpCheckId").style	=	"display:none";
			<%	}else if(otBean.getIsPreOpChecklist().equals("0")){	%>
					document.getElementById("preOpCheckRec").innerHTML	=	"*";
			<%	}
				if(otBean.getIsPostOpChecklist()==null){	%>
					document.getElementById("postOpCheckId").style	=	"display:none";
			<%	}else if(otBean.getIsPostOpChecklist().equals("0")){	%>
					document.getElementById("postOpCheckRec").innerHTML	=	"*";
			<%	}
				if(otBean.getIsSurgSafChecklist()==null){	%>
					document.getElementById("surgicalCheckId").style	=	"display:none";
			<%	}else if(otBean.getIsSurgSafChecklist().equals("0")){	%>
					document.getElementById("surgicalCheckRec").innerHTML	=	"*";
			<%	}
				if(otBean.getIsBloodTransfusion()==null ){	%>
					document.getElementById("bloodFormId").style	=	"display:none";
			<%	}
				if(otBean.getIsPostAnesNotes()==null){	%>
					document.getElementById("postAnId").style	=	"display:none";
			<%	}else if(otBean.getIsPostAnesNotes().equals("0")){	%>
					document.getElementById("postAnRec").innerHTML	=	"*";
			<%	}
				if(otBean.getIsIntraOpAnesNotes()==null){	%>
					document.getElementById("intraOpAnId").style	=	"display:none";
			<%	}else if(otBean.getIsIntraOpAnesNotes().equals("0")){	%>
					document.getElementById("intraOpAnRec").innerHTML	=	"*";
			<%	}
				if(otBean.getIsAldreteScore()==null){	%>
					document.getElementById("aldScoreId").style	=	"display:none";
			<%	}else if(otBean.getIsAldreteScore().equals("0")){	%>
					document.getElementById("aldScoreRec").innerHTML	=	"*";
			<%	}
			}	%>	
			preAnaesthesiaNotesSearch();
		});
	</script>
	<style>
		.ui-tabs-vertical { width: 100%; }
		.ui-tabs-vertical .ui-tabs-nav { padding: .2em .1em .2em .2em; float: left; width: 20em; }
		.ui-tabs-vertical .ui-tabs-nav li { clear: left; width: 100%; border-bottom-width: 1px !important; border-right-width: 0 !important; margin: 0 -1px .2em 0; }
		.ui-tabs-vertical .ui-tabs-nav li a { display:block; }
		.ui-tabs-vertical .ui-tabs-nav li.ui-tabs-active { padding-bottom: 0; padding-right: .1em; border-right-width: 1px; border-right-width: 1px; }
		.ui-tabs-vertical .ui-tabs-panel { padding: 1em; float: right; width: 78em;}
	</style>
</head>
<body>
	<div id="content">
	<div id="wrapper1">
	<form>
	<div id="tabs">
		<ul>
			<li id="preAnId"><a href="#preAn">Pre Anaesthesia Notes</a></li>
			<li id="intraOpAnId"><a href="#intraOpAn">Intra Operative Anaesthesia Notes<b id='intraOpAnRec'></b></a></li>
			<li id="postAnId"><a href="#postAn">Post Anaesthesia Notes<b id='postAnRec'></b></a></li>
			<li id="preOpNurId"><a href="#preOpNur">Pre Operative Nursing Notes<b id='preOpNurRec'></b></a></li>
			<li id="intraOpNurId"><a href="#intraOpNur">Intra Operative Nursing Notes<b id='intraOpNurRec'></b></a></li>
			<li id="postOpNurId"><a href="#postOpNur">Post Operative Nursing Notes<b id='postOpNurRec'></b></a></li>
			<li id="preOpCheckId"><a href="#preOpCheck">Pre Operative CheckList<b id='preOpCheckRec'></b></a></li>
			<li id="preOpNotesId"><a href="#preOpNotes">Pre Operative Notes<b id='preOpNotesRec'></b></a></li>
			<li id="postOpCheckId"><a href="#postOpCheck">Post Operative CheckList<b id='postOpCheckRec'></b></a></li>
			<li id="postOpNotesId"><a href="#postOpNotes">Post Operative Notes<b id='postOpNotesRec'></b></a></li>
			<li id="surgeonNotesId"><a href="#surgeonNotes">Surgeon Notes<b id='surgeonNotesRec'></b></a></li>
			<li id="bloodFormId"><a href="#bloodForm">Blood Transfusion Record Form</a></li>
			<li id="aldScoreId"><a href="#aldScore">Aldrete Score<b id='aldScoreRec'></b></a></li>
			<li id="surgicalCheckId"><a href="#surgicalCheck">Surgical Safety CheckList<b id='surgicalCheckRec'></b></a></li>
		</ul>
		<!-- Pre Anaesthesia Notes -->
		<div id="preAn">
			<script>
				$('#preAnId').live('click', function (event) {
					preAnaesthesiaNotesSearch();
				});
				function preAnaesthesiaNotesSearch() {
					$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=searchPreAnesthesiaNotes&id="+document.getElementById("otReqId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									document.getElementById("opDiagPreAn").innerHTML			=	data.opDiag;
									document.getElementById("procPreAn").innerHTML				=	data.proc;
									document.getElementById("allergyPreAn").innerHTML			=	data.allergy;
									document.getElementById("tempPreAn").innerHTML				=	data.temp;
									document.getElementById("pulsePreAn").innerHTML				=	data.pulse;
									document.getElementById("respRatePreAn").innerHTML			=	data.respRate;
									document.getElementById("bloodPressurePreAn").innerHTML		=	data.bloodPressure;
									document.getElementById("heightPreAn").innerHTML			=	data.height;
									document.getElementById("weightPreAn").innerHTML			=	data.weight;
									document.getElementById("spo2PreAn").innerHTML				=	data.spo2;
									document.getElementById("specifySHPreAn").innerHTML			=	data.specifySH;
									document.getElementById("cardioNotesPreAn").innerHTML		=	data.cardioNotes;
									document.getElementById("gastroNotesPreAn").innerHTML		=	data.gastroNotes;
									document.getElementById("respSysNotesPreAn").innerHTML		=	data.respSysNotes;
									document.getElementById("muscSysNotesPreAn").innerHTML		=	data.muscSysNotes;
									document.getElementById("geniSysNotesPreAn").innerHTML		=	data.geniSysNotes;
									document.getElementById("centralSysNotesPreAn").innerHTML	=	data.centralSysNotes;
									document.getElementById("endocrineSysNotesPreAn").innerHTML	=	data.endocrineSysNotes;
									document.getElementById("medHistoryPreAn").innerHTML		=	data.medHistory;
									document.getElementById("medicationNotesPreAn").innerHTML	=	data.medicationNotes;
									document.getElementById("prevAnestheticsNotesPreAn").innerHTML	=	data.prevAnesthetics;
									document.getElementById("cnsPreAn").innerHTML				=	data.cns;
									document.getElementById("cvsPreAn").innerHTML				=	data.cvs;
									document.getElementById("rsPreAn").innerHTML				=	data.rs;
									document.getElementById("giPreAn").innerHTML				=	data.gi;
									document.getElementById("guPreAn").innerHTML				=	data.gu;
									document.getElementById("endoSysPreAn").innerHTML			=	data.endoSys;
									document.getElementById("othersPreAn").innerHTML			=	data.others;
									document.getElementById("airwayNotesPreAn").innerHTML		=	data.airwayNotes;
									document.getElementById("cardiacNotesPreAn").innerHTML		=	data.cardiacNotes;
									document.getElementById("lungsNotesPreAn").innerHTML		=	data.lungsNotes;
									document.getElementById("othersFindingsPreAn").innerHTML	=	data.othersFindings;
									document.getElementById("labPreAn").innerHTML				=	data.lab;
									document.getElementById("radioPreAn").innerHTML				=	data.radio;
									document.getElementById("deptPreAn").innerHTML				=	data.dept;
									document.getElementById("treatmentPreAn").innerHTML			=	data.treatment;
									document.getElementById("unitsPreAn").innerHTML				=	data.units;
									document.getElementById("preMedPreAn").innerHTML			=	data.preMed;
									document.getElementById("npoStatusPreAn").innerHTML			=	data.npoStatus;
									document.getElementById("otherOrderPreAn").innerHTML		=	data.otherOrder;
									document.getElementById("specifyPreAn").innerHTML			=	data.specify;
									document.getElementById("commentsPreAn").innerHTML			=	data.comments;
									document.getElementById("smokingPreAn").innerHTML			=	data.smoking;
									document.getElementById("drugsUsePreAn").innerHTML			=	data.drugsUse;
									document.getElementById("alcoholPreAn").innerHTML			=	data.alcohol;
									document.getElementById("ptAdvisePreAn").innerHTML			=	data.ptAdvise;
									document.getElementById("abtsPreAn").innerHTML				=	data.abts;
									document.getElementById("thPreAn").innerHTML				=	data.th;
									document.getElementById("tcPreAn").innerHTML				=	data.tc;
									document.getElementById("generalPreAn").innerHTML			=	data.general;
									document.getElementById("regionalPreAn").innerHTML			=	data.regional;
									document.getElementById("macPreAn").innerHTML				=	data.mac;
									document.getElementById("spinalPreAn").innerHTML			=	data.spinal;
									document.getElementById("epiduralPreAn").innerHTML			=	data.epidural;
									document.getElementById("localPreAn").innerHTML				=	data.local;
									document.getElementById("pnbPreAn").innerHTML				=	data.pnb;
									document.getElementById("othersAnesthesiaPreAn").innerHTML	=	data.othersAnesthesia;
									document.getElementById("iPreAn").innerHTML					=	data.i;
									document.getElementById("iiPreAn").innerHTML				=	data.ii;
									document.getElementById("iiiPreAn").innerHTML				=	data.iii;
									document.getElementById("ivPreAn").innerHTML				=	data.iv;
									document.getElementById("vPreAn").innerHTML					=	data.v;
									document.getElementById("cantPreAn").innerHTML				=	data.cant;
									document.getElementById("ansPlanPreAn").innerHTML			=	data.ansPlan;
									document.getElementById("riskPreAn").innerHTML				=	data.risk;
									document.getElementById("allQuesPreAn").innerHTML			=	data.allQues;
									document.getElementById("invasivePreAn").innerHTML			=	data.invasive;
									document.getElementById("cardioPreAn").innerHTML			=	data.cardio;
									document.getElementById("gastroPreAn").innerHTML			=	data.gastro;
									document.getElementById("respSysPreAn").innerHTML			=	data.respSys;
									document.getElementById("muscSysPreAn").innerHTML			=	data.muscSys;
									document.getElementById("geniSysPreAn").innerHTML			=	data.geniSys;
									document.getElementById("centralSysPreAn").innerHTML		=	data.centralSys;
									document.getElementById("endocrineSysPreAn").innerHTML		=	data.endocrineSys;
									document.getElementById("medicationPreAn").innerHTML		=	data.medication;
									document.getElementById("prevAnestheticsPreAn").innerHTML	=	data.prevAnestheticsNotes;
									document.getElementById("airwayPreAn").innerHTML			=	data.airway;
									document.getElementById("cardiacPreAn").innerHTML			=	data.cardiac;
									document.getElementById("lungsPreAn").innerHTML				=	data.lungs;
									
									document.getElementById("genByPreAn").innerHTML				=	data.generatedBy;
									document.getElementById("genTimePreAn").innerHTML			=	data.generatedTime;
									document.getElementById("patNamePreAn").innerHTML			=	data.pname;
									document.getElementById("patIdPreAn").innerHTML				=	data.pid;
									
								});
							}
						}
					});
				}
			</script>
			
					<div id="titletxt" style="">
						<h3>Pre Anaesthesia Notes</h3>
					</div>
					<table width="100%" border="1" cellspacing="0" cellpadding="0">
						<tr class='hder'>
							<td colspan='3' align="center">
							Generated By:<label id="genByPreAn"></label> &nbsp;&nbsp; Time:<label id="genTimePreAn"></label>
							</td>
							</tr>
						<tr>
							<td width="39">Patient ID:<strong><label id="patIdPreAn"></label></strong></td>
							<td colspan="2">Patient Name:<strong><label id="patNamePreAn"></label></strong></td>
						</tr>
						<tr>
							<td width="39%">Operative Diagnosis</td>
							<td colspan="2">:<strong><label id="opDiagPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Procedures</td>
							<td colspan="2">:
							<strong><label id="procPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Allergies</td>
							<td colspan="2">:
							<strong><label id="allergyPreAn"></label></strong></td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Vital Sign</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td>Temp</td>
							<td colspan="2">:
							<strong><label id="tempPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Pulse</td>
							<td colspan="2">:
							<strong><label id="pulsePreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Resp Rate</td>
							<td colspan="2">:
							<strong><label id="respRatePreAn"></label></strong></td>
						</tr>
						<tr>
							<td>BP</td>
							<td colspan="2">:
							<strong><label id="bloodPressurePreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Height</td>
							<td colspan="2">:
							<strong><label id="heightPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Weight</td>
							<td colspan="2">:
							<strong><label id="weightPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Spo2</td>
							<td colspan="2">:
							<strong><label id="spo2PreAn"></label></strong></td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Social History</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td>Smoking:<strong><label id="smokingPreAn"></label></strong></td>
							<td>Drug Use:<strong><label id="drugsUsePreAn"></label></strong></td>
							<td>Alcohol:<strong><label id="alcoholPreAn"></label></strong></td>
							
						</tr>
						<tr>
							<td>specify</td>
							<td colspan="2">:
							<strong><label id="specifySHPreAn"></label></strong></td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Review of Systems</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td>Cardiovascular System</td>
							<td width="47%">:
							<strong><label id="cardioPreAn"></label></strong></td>
							<td width="14%">Details:
							<strong><label id="cardioNotesPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Gastrointestinal System</td>
							<td>:
							<strong><label id="gastroPreAn"></label></strong></td>
							<td>Details:
							<strong><label id="gastroNotesPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Respiratory System</td>
							<td>:
							<strong><label id="respSysPreAn"></label></strong></td>
							<td>Details:
							<strong><label id="respSysNotesPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Musc. and Skeleton System</td>
							<td>:
							<strong><label id="muscSysPreAn"></label></strong></td>
							<td>Details:
							<strong><label id="muscSysNotesPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Genitourinary System</td>
							<td>:
							<strong><label id="geniSysPreAn"></label></strong></td>
							<td>Details:
							<strong><label id="geniSysNotesPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Central Nervous System</td>
							<td>:
							<strong><label id="centralSysPreAn"></label></strong></td>
							<td>Details:
							<strong><label id="centralSysNotesPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Endocrine System</td>
							<td>:
							<strong><label id="endocrineSysPreAn"></label></strong></td>
							<td>Details:
							<strong><label id="endocrineSysNotesPreAn"></label></strong></td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Other Medical History</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td>Other Medical History</td>
							<td colspan="2">:
								<strong><label id="medHistoryPreAn"></label></strong>
							</td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Medication History</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td>MEDICATION</td>
							<td>:
							<strong><label id="medicationPreAn"></label></strong></td>
							<td>Details:
							<strong><label id="medicationNotesPreAn"></label></strong></td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Previous Anesthetics</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td>Previous Anesthetic</td>
							<td>:
							<strong><label id="prevAnestheticsPreAn"></label></strong></td>
							<td>Details:
							<strong><label id="prevAnestheticsNotesPreAn"></label></strong></td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Physicial Examination</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td>CNS</td>
							<td colspan="2">:
							<strong><label id="cnsPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>CVS</td>
							<td colspan="2">:
							<strong><label id="cvsPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>RS</td>
							<td colspan="2">:
							<strong><label id="rsPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>GI</td>
							<td colspan="2">:
							<strong><label id="giPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>GU</td>
							<td colspan="2">:
							<strong><label id="guPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Endocrine System</td>
							<td colspan="2">:
							<strong><label id="endoSysPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Others</td>
							<td colspan="2">:
							<strong><label id="othersPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Airway</td>
							<td>:
							<strong><label id="airwayPreAn"></label></strong></td>
							<td>Remarks:
							<strong><label id="airwayNotesPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Cardiac</td>
							<td>:
							<strong><label id="cardiacPreAn"></label></strong></td>
							<td>Remarks:
							<strong><label id="cardiacNotesPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Lungs(Added Sounds)</td>
							<td>:
							<strong><label id="lungsPreAn"></label></strong></td>
							<td>Remarks:
							<strong><label id="lungsNotesPreAn"></label></strong></td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Other Findings</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td>Others</td>
							<td colspan="2">:
							<strong><label id="othersFindingsPreAn"></label></strong></td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Investigations</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td>Laboratory</td>
							<td colspan="2"><strong><label id="labPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Radiology</td>
							<td colspan="2"><strong><label id="radioPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Department Results</td>
							<td colspan="2"><strong><label id="deptPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Treatment/Procedure Results</td>
							<td colspan="2"><strong><label id="treatmentPreAn"></label></strong></td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Pre OP Orders</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table width="100%" border="1" cellspacing="0" cellpadding="0">
									<tr>
										<td>Pt advised regarding BT</td>
										<td>:<strong><label id="ptAdvisePreAn"></label></strong></td>
										<td>ABTS for exchange donors </td>
										<td>:<strong><label id="abtsPreAn"></label></strong></td>
									</tr>
									<tr>
										<td>T &amp; H</td>
										<td>:
											<strong><label id="thPreAn"></label></strong></td>
										<td>T &amp; C</td>
										<td>:
											<strong><label id="tcPreAn"></label></strong></td>
									</tr>
								</table>
							</td>
							<td>Units</td>
							<td>:
								<strong><label id="unitsPreAn"></label></strong>
							</td>
						</tr>
						<tr>
							<td>Pre Medication</td>
							<td colspan="2">:
							<strong><label id="preMedPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>NPO Status</td>
							<td colspan="2">:
							<strong><label id="npoStatusPreAn"></label></strong></td>
						</tr>
						<tr>
							<td>Others</td>
							<td colspan="2">:
							<strong><label id="otherOrderPreAn"></label></strong></td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Type of Anesthesia</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td valign="top">
								<table width="100%" border="1" cellspacing="0" cellpadding="0">
									<tr>
										<td>General</td>
										<td>:
											<strong><label id="generalPreAn"></label></strong></td>
										<td>Regional</td>
										<td>:
											<strong><label id="regionalPreAn"></label></strong></td>
									</tr>
									<tr>
										<td>Epidural</td>
										<td>:
										<strong><label id="epiduralPreAn"></label></strong></td>
										<td>Local</td>
										<td>:
										<strong><label id="localPreAn"></label></strong></td>
									</tr>
								</table>
							</td>
							<td colspan="2">
								<table width="100%" border="1" cellspacing="0" cellpadding="0">
									<tr>
										<td>MAC</td>
										<td>:
											<strong><label id="macPreAn"></label></strong></td>
										<td>Spinal</td>
										<td>:
											<strong><label id="spinalPreAn"></label></strong></td>
									</tr>
									<tr>
										<td>PNB</td>
										<td>:
										<strong><label id="pnbPreAn"></label></strong></td>
										<td>Others</td>
										<td>:
										<strong><label id="othersAnesthesiaPreAn"></label></strong></td>
									</tr>
									<tr>
										<td>specify</td>
										<td colspan="3">:
										<strong><label id="specifyPreAn"></label></strong></td>
									</tr>
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>ASA Class</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td>
								<table width="100%" border="1" cellspacing="0" cellpadding="0">
									<tr>
										<td>I</td>
										<td>:
											<strong><label id="iPreAn"></label></strong></td>
										<td>II</td>
										<td>:
											<strong><label id="iiPreAn"></label></strong></td>
									</tr>
									<tr>
										<td>V</td>
										<td>:
											<strong><label id="vPreAn"></label></strong></td>
										<td>6E (Cant Ventilate/Intubate-EMERGENCY)</td>
										<td>:
											<strong><label id="cantPreAn"></label></strong></td>
									</tr>
									<tr>
										<td>All questions answered</td>
										<td>:
											<strong><label id="allQuesPreAn"></label></strong></td>
										<td>Inasive montioring explained</td>
										<td>:
											<strong><label id="invasivePreAn"></label></strong></td>
									</tr>
								</table>
							</td>
							<td colspan="2" valign="top">
								<table width="100%" border="1" cellspacing="0" cellpadding="0">
									<tr>
										<td>III</td>
										<td>:
											<strong><label id="iiiPreAn"></label></strong></td>
										<td>IV</td>
										<td>:
											<strong><label id="ivPreAn"></label></strong></td>
									</tr>
									<tr>
										<td>Anaesthesia plan dis with pt.</td>
										<td>:
											<strong><label id="ansPlanPreAn"></label></strong></td>
										<td>Risks and benefits discussed</td>
										<td>:
											<strong><label id="riskPreAn"></label></strong></td>
									</tr>
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="3">
								<fieldset class="step">
									<legend>Comments</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td>Comments</td>
							<td colspan="2" valign="top">:
								<strong><label id="commentsPreAn"></label></strong></td>
						</tr>
					</table>
				
		</div>
		
		<!--Intra Operative Anesthesia Notes -->
		<div id="intraOpAn">
			<script>
				$('#intraOpAnId').live('click', function (event) {
					intraOpAnesNotesSearch();
				});
				function intraOpAnesNotesSearch() {
					$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=searchIntraOpAnesNotes&id="+document.getElementById("otId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$("#intraOpAnesDiv").empty();
								$.each(data.Messages, function(i,data){
									$("#intraOpAnesDiv").append("<tr class='hder'><td width='100%' colspan='4'>Generated By:&nbsp;"+data.generatedBy+" &nbsp;&nbsp; Time:"+data.generatedTime+"</td></tr>");
									$("#intraOpAnesDiv").append("<tr><td width='25%' align='right'>Patient Name</td><td>:<strong>"+data.pname+"</strong></td><td width='15%' align='right'>Patient Id</td><td>:<strong>"+data.pid+"</strong></td></tr>");
									$("#intraOpAnesDiv").append("<tr><td width='25%' align='right'>Date</td><td>:<strong>"+data.date+"</strong></td><td width='15%' align='right'>Time</td><td>:<strong>"+data.hh+"hr"+data.mm+"min</strong></td></tr>");
									$("#intraOpAnesDiv").append("<tr><td width='25%' align='right'>Heart Rate</td><td>:<strong>"+data.hearRate+"</strong>&nbsp;beats / Min</td><td width='15%' align='right'>Temperature</td><td>:<strong>"+data.temp+"&nbsp;</strong>Degree Celcius</td></tr>");
									$("#intraOpAnesDiv").append("<tr><td width='25%' align='right'>Pulse</td><td>:<strong>"+data.pulse+"</strong>&nbsp;beats / Min</td><td width='15%' align='right'>Spo2</td><td>:<strong>"+data.spo2+"</strong>%</td></tr>");
									$("#intraOpAnesDiv").append("<tr><td width='25%' align='right'>Respiration Rate</td><td>:<strong>"+data.respRate+"</strong>&nbsp;breaths/Min</td><td width='15%' align='right'>Blood Pressure</td><td>:<strong>"+data.bpSBP+"</strong>SBP - mmHg /<strong>"+data.bpDBP+"</strong>DBP - mmHg</td></tr>");
									$("#intraOpAnesDiv").append("<tr><td width='25%' align='right'>Notes</td><td colspan='3' style='text-align:left;white-space: pre-line;'>:<strong>"+data.comments+"</strong></td></tr>");
								});
							}
						}
					});
				}
			</script>
			
				<div style="" id="titletxt">
					<h3>Intra Operative Anaesthesia Notes</h3>    
				</div>
				<form name="intraOpAnesform"  id="intraOpAnesform">
					<table id="intraOpAnesDiv" width="100%" border="1">
					</table>
				</form>	
			
		</div>
		
		<!--Post Anesthesia Notes -->
		<div id="postAn">
			<script>
				$('#postAnId').live('click', function (event) {
					postAnesNotesSearch();
				});
				function postAnesNotesSearch() {
					$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=searchPostAnesNotes&id="+document.getElementById("otId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$("#postAnesDiv").empty();
								$.each(data.Messages, function(i,data){
									$("#postAnesDiv").append("<tr class='hder'><td width='100%' colspan='4'>Generated By:&nbsp;"+data.generatedBy+" &nbsp;&nbsp; Time:"+data.generatedTime+"</td></tr>");
									$("#postAnesDiv").append("<tr><td width='25%' align='right'>Patient Name</td><td>:<strong>"+data.pname+"</strong></td><td width='15%' align='right'>Patient Id</td><td>:<strong>"+data.pid+"</strong></td></tr>");
									$("#postAnesDiv").append("<tr><td width='25%' align='right'>Date</td><td>:<strong>"+data.date+"</strong></td><td width='15%' align='right'>Time</td><td>:<strong>"+data.hh+"hr"+data.mm+"min</strong></td></tr>");
									$("#postAnesDiv").append("<tr><td width='25%' align='right'>Heart Rate</td><td>:<strong>"+data.hearRate+"</strong>&nbsp;beats / Min</td><td width='15%' align='right'>Temperature</td><td>:<strong>"+data.temp+"&nbsp;</strong>Degree Celcius</td></tr>");
									$("#postAnesDiv").append("<tr><td width='25%' align='right'>Pulse</td><td>:<strong>"+data.pulse+"</strong>&nbsp;beats / Min</td><td width='15%' align='right'>Spo2</td><td>:<strong>"+data.spo2+"</strong>%</td></tr>");
									$("#postAnesDiv").append("<tr><td width='25%' align='right'>Respiration Rate</td><td>:<strong>"+data.respRate+"</strong>&nbsp;breaths/Min</td><td width='15%' align='right'>Blood Pressure</td><td>:<strong>"+data.bpSBP+"</strong>SBP - mmHg /<strong>"+data.bpDBP+"</strong>DBP - mmHg</td></tr>");
									$("#postAnesDiv").append("<tr><td width='25%' align='right'>Notes</td><td colspan='3' style='text-align:left;white-space: pre-line;'>:<strong>"+data.comments+"</strong></td></tr>");
								});
							}
						}
					});
				}
			</script>
			
				<div style="" id="titletxt">
					<h3>Post Anaesthesia Notes</h3>    
				</div>
				<form name="postAnesform"  id="postAnesform">
					<table id="postAnesDiv" width="100%" border="1">
					</table>
				</form>	
			
		</div>
		<!-- Pre Operative Nursing Notes -->
		<div id="preOpNur">
			<script>
				$('#preOpNurId').live('click', function (event) {
					preOpNurNotesSearch();
				});
				function preOpNurNotesSearch() {
					$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=searchPreOpNursingNotes&id="+document.getElementById("otId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$("#preOpNurNotesDiv").empty();
								$.each(data.Messages, function(i,data){
									$("#preOpNurNotesDiv").append("<tr class='hder'><td width='100%' colspan='4'>Generated By:&nbsp;"+data.generatedBy+" &nbsp;&nbsp; Time:"+data.generatedTime+"</td></tr>");
									$("#preOpNurNotesDiv").append("<tr><td width='25%' align='right'>Patient Name</td><td>:<strong>"+data.pname+"</strong></td><td width='15%' align='right'>Patient Id</td><td>:<strong>"+data.pid+"</strong></td></tr>");
									$("#preOpNurNotesDiv").append("<tr><td width='25%' align='right'>Date</td><td>:<strong>"+data.date+"</strong></td><td width='15%' align='right'>Time</td><td>:<strong>"+data.hh+"hr"+data.mm+"min</strong></td></tr>");
									$("#preOpNurNotesDiv").append("<tr><td width='25%' align='right'>Heart Rate</td><td>:<strong>"+data.hearRate+"</strong>&nbsp;beats / Min</td><td width='15%' align='right'>Temperature</td><td>:<strong>"+data.temp+"&nbsp;</strong>Degree Celcius</td></tr>");
									$("#preOpNurNotesDiv").append("<tr><td width='25%' align='right'>Pulse</td><td>:<strong>"+data.pulse+"</strong>&nbsp;beats / Min</td><td width='15%' align='right'>Spo2</td><td>:<strong>"+data.spo2+"</strong>%</td></tr>");
									$("#preOpNurNotesDiv").append("<tr><td width='25%' align='right'>Respiration Rate</td><td>:<strong>"+data.respRate+"</strong>&nbsp;breaths/Min</td><td width='15%' align='right'>Blood Pressure</td><td>:<strong>"+data.bpSBP+"</strong>SBP - mmHg /<strong>"+data.bpDBP+"</strong>DBP - mmHg</td></tr>");
									$("#preOpNurNotesDiv").append("<tr><td width='25%' align='right'>Notes</td><td colspan='3' style='text-align:left;white-space: pre-line;'>:<strong>"+data.comments+"</strong></td></tr>");
								});
							}
						}
					});
				}
			</script>
			
				<div style="" id="titletxt">
					<h3>Pre Operative Nursing Notes</h3>    
				</div>
				<form name="preOpNurNotesform"  id="preOpNurNotesform">
					<table id="preOpNurNotesDiv" width="100%" border="1">
					</table>
				</form>	
			
		</div>
		
		<!-- Intra Operative Nursing Notes -->
		<div id="intraOpNur">
			<script>
				$('#intraOpNurId').live('click', function (event) {
					intraOpNurNotesSearch();
				});
				function intraOpNurNotesSearch() {
					$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=searchIntraOpNursingNotes&id="+document.getElementById("otId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$("#intraOpNurNotesformDiv").empty();
								$.each(data.Messages, function(i,data){
									$("#intraOpNurNotesformDiv").append("<tr class='hder'><td width='100%' colspan='4'>Generated By:&nbsp;"+data.generatedBy+" &nbsp;&nbsp; Time:"+data.generatedTime+"</td></tr>");
									$("#intraOpNurNotesformDiv").append("<tr><td width='25%' align='right'>Patient Name</td><td>:<strong>"+data.pname+"</strong></td><td width='15%' align='right'>Patient Id</td><td>:<strong>"+data.pid+"</strong></td></tr>");
									$("#intraOpNurNotesformDiv").append("<tr><td width='25%' align='right'>Date</td><td>:<strong>"+data.date+"</strong></td><td width='15%' align='right'>Time</td><td>:<strong>"+data.hh+"hr"+data.mm+"min</strong></td></tr>");
									$("#intraOpNurNotesformDiv").append("<tr><td width='25%' align='right'>Heart Rate</td><td>:<strong>"+data.hearRate+"</strong>&nbsp;beats / Min</td><td width='15%' align='right'>Temperature</td><td>:<strong>"+data.temp+"&nbsp;</strong>Degree Celcius</td></tr>");
									$("#intraOpNurNotesformDiv").append("<tr><td width='25%' align='right'>Pulse</td><td>:<strong>"+data.pulse+"</strong>&nbsp;beats / Min</td><td width='15%' align='right'>Spo2</td><td>:<strong>"+data.spo2+"</strong>%</td></tr>");
									$("#intraOpNurNotesformDiv").append("<tr><td width='25%' align='right'>Respiration Rate</td><td>:<strong>"+data.respRate+"</strong>&nbsp;breaths/Min</td><td width='15%' align='right'>Blood Pressure</td><td>:<strong>"+data.bpSBP+"</strong>SBP - mmHg /<strong>"+data.bpDBP+"</strong>DBP - mmHg</td></tr>");
									$("#intraOpNurNotesformDiv").append("<tr><td width='25%' align='right'>Notes</td><td colspan='3' style='text-align:left;white-space: pre-line;'>:<strong>"+data.comments+"</strong></td></tr>");
								});
							}
						}
					});
				}
			</script>
			
				<div style="" id="titletxt">
					<h3>Intra Operative Nursing Notes</h3>    
				</div>
				<form name="intraOpNurNotesform"  id="intraOpNurNotesform">
					<table id="intraOpNurNotesformDiv" width="100%" border="1">
					</table>
				</form>	
			
		</div>
		
		<!-- Post Operative Nursing Notes -->
		<div id="postOpNur">
			<script>
				$('#postOpNurId').live('click', function (event) {
					postOpNurNotesSearch();
				});
				function postOpNurNotesSearch() {
					$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=searchPostOpNursingNotes&id="+document.getElementById("otId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$("#postOpNurNotesDiv").empty();
								$.each(data.Messages, function(i,data){
									$("#postOpNurNotesDiv").append("<tr class='hder'><td width='100%' colspan='4'>Generated By:&nbsp;"+data.generatedBy+" &nbsp;&nbsp; Time:"+data.generatedTime+"</td></tr>");
									$("#postOpNurNotesDiv").append("<tr><td width='25%' align='right'>Patient Name</td><td>:<strong>"+data.pname+"</strong></td><td width='15%' align='right'>Patient Id</td><td>:<strong>"+data.pid+"</strong></td></tr>");
									$("#postOpNurNotesDiv").append("<tr><td width='25%' align='right'>Date</td><td>:<strong>"+data.date+"</strong></td><td width='15%' align='right'>Time</td><td>:<strong>"+data.hh+"hr"+data.mm+"min</strong></td></tr>");
									$("#postOpNurNotesDiv").append("<tr><td width='25%' align='right'>Heart Rate</td><td>:<strong>"+data.hearRate+"</strong>&nbsp;beats / Min</td><td width='15%' align='right'>Temperature</td><td>:<strong>"+data.temp+"&nbsp;</strong>Degree Celcius</td></tr>");
									$("#postOpNurNotesDiv").append("<tr><td width='25%' align='right'>Pulse</td><td>:<strong>"+data.pulse+"</strong>&nbsp;beats / Min</td><td width='15%' align='right'>Spo2</td><td>:<strong>"+data.spo2+"</strong>%</td></tr>");
									$("#postOpNurNotesDiv").append("<tr><td width='25%' align='right'>Respiration Rate</td><td>:<strong>"+data.respRate+"</strong>&nbsp;breaths/Min</td><td width='15%' align='right'>Blood Pressure</td><td>:<strong>"+data.bpSBP+"</strong>SBP - mmHg /<strong>"+data.bpDBP+"</strong>DBP - mmHg</td></tr>");
									$("#postOpNurNotesDiv").append("<tr><td width='25%' align='right'>Notes</td><td colspan='3' style='text-align:left;white-space: pre-line;'>:<strong>"+data.comments+"</strong></td></tr>");
								});
							}
						}
					});
				}
			</script>
			
				<div style="" id="titletxt">
					<h3>Post Operative Nursing Notes</h3>    
				</div>
				<form name="postOpNurNotesform"  id="postOpNurNotesform">
					<table id="postOpNurNotesDiv" width="100%" border="1">
					</table>
				</form>	
			
		</div>
		
		<!--Pre Operative CheckList-->
		<div id="preOpCheck">
			<script>
				$('#preOpCheckId').live('click', function (event) {
					preOperativeCheckListSearch();
				});
				function preOperativeCheckListSearch() {
					$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=searchPreOpCheckList&id="+document.getElementById("otId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									document.getElementById("idBandPreChck").innerHTML			=	data.idBand;
									document.getElementById("pacPreChck").innerHTML				=	data.pac;
									document.getElementById("skinPreChck").innerHTML			=	data.skin;
									document.getElementById("otDressPreChck").innerHTML			=	data.otDress;
									document.getElementById("allergiesPreChck").innerHTML		=	data.allergies;
									document.getElementById("preMedPreChck").innerHTML			=	data.preMed;
									document.getElementById("plateletPreChck").innerHTML		=	data.platelet;
									document.getElementById("bloodProductPreChck").innerHTML	=	data.bloodProduct;
									document.getElementById("frozenPreChck").innerHTML			=	data.frozen;
									document.getElementById("radiologyPreChck").innerHTML		=	data.radiology;
									document.getElementById("idForSitePreChck").innerHTML		=	data.idForSite;
									document.getElementById("phyClearancePreChck").innerHTML	=	data.phyClearance;
									document.getElementById("surProfilePreChck").innerHTML		=	data.surProfile;
									document.getElementById("tempPreChck").innerHTML			=	data.temp;
									document.getElementById("pulsePreChck").innerHTML			=	data.pulse;
									document.getElementById("respRatePreChck").innerHTML		=	data.respRate;
									document.getElementById("bpPreChck").innerHTML				=	data.bp;
									document.getElementById("jewelPreChck").innerHTML			=	data.jewel;
									document.getElementById("prosethesisPreChck").innerHTML		=	data.prosethesis;
									document.getElementById("denturesPreChck").innerHTML		=	data.dentures;
									document.getElementById("avFistulaPreChck").innerHTML		=	data.avFistula;
									document.getElementById("consentPreChck").innerHTML			=	data.consent;
									document.getElementById("nbmPreChck").innerHTML				=	data.nbm;
									document.getElementById("bladderPreChck").innerHTML			=	data.bladder;
									document.getElementById("pacemakerPreChck").innerHTML		=	data.pacemaker;
									document.getElementById("hivPreChck").innerHTML				=	data.hiv;
									document.getElementById("hcvPreChck").innerHTML				=	data.hcv;
									document.getElementById("hbsAgPreChck").innerHTML			=	data.hbsAg;
									document.getElementById("rhTypePreChck").innerHTML			=	data.rhType;
									document.getElementById("bloodPreChck").innerHTML			=	data.blood;
									document.getElementById("painScorePreChck").innerHTML		=	data.painScore;
									document.getElementById("genByPreChckWN").innerHTML			=	data.generatedByWN;
									document.getElementById("genTimePreChckWN").innerHTML		=	data.generatedTimeWN;
									/* ot */
									document.getElementById("idBandOTPreChck").innerHTML		=	data.idBandOT;
									document.getElementById("pacOTPreChck").innerHTML			=	data.pacOT;
									document.getElementById("skinOTPreChck").innerHTML			=	data.skinOT;
									document.getElementById("otDressOTPreChck").innerHTML		=	data.otDressOT;
									document.getElementById("allergiesOTPreChck").innerHTML		=	data.allergiesOT;
									document.getElementById("preMedOTPreChck").innerHTML		=	data.preMedOT;
									document.getElementById("plateletOTPreChck").innerHTML		=	data.plateletOT;
									document.getElementById("bloodProductOTPreChck").innerHTML	=	data.bloodProductOT;
									document.getElementById("frozenOTPreChck").innerHTML		=	data.frozenOT;
									document.getElementById("radiologyOTPreChck").innerHTML		=	data.radiologyOT;
									document.getElementById("idForSiteOTPreChck").innerHTML		=	data.idForSiteOT;
									document.getElementById("phyClearanceOTPreChck").innerHTML	=	data.phyClearanceOT;
									document.getElementById("surProfileOTPreChck").innerHTML	=	data.surProfileOT;
									document.getElementById("tempOTPreChck").innerHTML			=	data.tempOT;
									document.getElementById("pulseOTPreChck").innerHTML			=	data.pulseOT;
									document.getElementById("respRateOTPreChck").innerHTML		=	data.respRateOT;
									document.getElementById("bpOTPreChck").innerHTML			=	data.bpOT;
									document.getElementById("jewelOTPreChck").innerHTML			=	data.jewelOT;
									document.getElementById("prosethesisOTPreChck").innerHTML	=	data.prosethesisOT;
									document.getElementById("denturesOTPreChck").innerHTML		=	data.denturesOT;
									document.getElementById("avFistulaOTPreChck").innerHTML		=	data.avFistulaOT;
									document.getElementById("consentOTPreChck").innerHTML		=	data.consentOT;
									document.getElementById("nbmOTPreChck").innerHTML			=	data.nbmOT;
									document.getElementById("bladderOTPreChck").innerHTML		=	data.bladderOT;
									document.getElementById("pacemakerOTPreChck").innerHTML		=	data.pacemakerOT;
									document.getElementById("hivOTPreChck").innerHTML			=	data.hivOT;
									document.getElementById("hcvOTPreChck").innerHTML			=	data.hcvOT;
									document.getElementById("hbsAgOTPreChck").innerHTML			=	data.hbsAgOT;
									document.getElementById("rhTypeOTPreChck").innerHTML		=	data.rhTypeOT;
									document.getElementById("bloodOTPreChck").innerHTML			=	data.bloodOT;
									document.getElementById("painScoreOTPreChck").innerHTML		=	data.painScoreOT;
									
									document.getElementById("genByPreChck").innerHTML			=	data.generatedBy;
									document.getElementById("genTimePreChck").innerHTML			=	data.generatedTime;
									document.getElementById("patNamePreChck").innerHTML			=	data.pname;
									document.getElementById("patIdPreChck").innerHTML			=	data.pid;
									
								});
							}
						}
					});
				}
			</script>
			
					<div id="titletxt" style="">
						<h3>Pre Operative Checklist</h3>
					</div>
					<table width="100%" border="1" cellspacing="0" cellpadding="0">
						<tr class='hder'>
							<td colspan='2' align="center">
								Generated By:<label id="genByPreChckWN"></label> &nbsp;&nbsp; Time:<label id="genTimePreChckWN"></label>
							</td>
							<td colspan='2' align="center">
								Generated By:<label id="genByPreChck"></label> &nbsp;&nbsp; Time:<label id="genTimePreChck"></label>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="center">Ward Nurse</td>
							<td colspan="2" align="center">OT Nurse</td>
						</tr>
						<tr>
							<td width="31%">Patient ID</td>
							<td width="16%">:<strong><label id="patIdPreChck"></label></strong></td>
							<td width="31%">Patient Name</td>
							<td width="16%">:<strong><label id="patNamePreChck"></label></strong></td>
						</tr>
						<tr>
							<td width="31%">ID Band on</td>
							<td width="16%">:<strong><label id="idBandPreChck"></label></strong></td>
							<td width="31%">ID Band on:</td>
							<td width="16%">:<strong><label id="idBandOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>PAC</td>
							<td>:<strong><label id="pacPreChck"></label></strong></td>
							<td>PAC</td>
							<td>:<strong><label id="pacOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Physician Clearance</td>
							<td>:<strong><label id="phyClearancePreChck"></label></strong></td>
							<td>Physician Clearance</td>
							<td>:<strong><label id="phyClearanceOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Consent for surgery</td>
							<td>:<strong><label id="consentPreChck"></label></strong></td>
							<td>Consent for surgery</td>
							<td>:<strong><label id="consentOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Identification of site</td>
							<td>:<strong><label id="idForSitePreChck"></label></strong></td>
							<td>Identification of site</td>
							<td>:<strong><label id="idForSiteOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Skin Preparation Completed</td>
							<td>:<strong><label id="skinPreChck"></label></strong></td>
							<td>Skin Preparation Completed</td>
							<td>:<strong><label id="skinOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>NBM Since</td>
							<td>:<strong><label id="nbmPreChck"></label></strong></td>
							<td>NBM Since</td>
							<td>:<strong><label id="nbmOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Allergies</td>
							<td>:<strong><label id="allergiesPreChck"></label></strong></td>
							<td>Allergies</td>
							<td>:<strong><label id="allergiesOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Pre Op Medications</td>
							<td>:<strong><label id="preMedPreChck"></label></strong></td>
							<td>Pre Op Medications</td>
							<td>:<strong><label id="preMedOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Antiplatelets Given</td>
							<td>:<strong><label id="plateletPreChck"></label></strong></td>
							<td>Antiplatelets Given</td>
							<td>:<strong><label id="plateletOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td colspan="4"><fieldset class="step"><legend>Vital Sign</legend></fieldset></td>
						</tr>
						<tr>
							<td>Temp</td>
							<td>:<strong><label id="tempPreChck"></label></strong></td>
							<td>Temp</td>
							<td>:<strong><label id="tempOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Pulse</td>
							<td>:<strong><label id="pulsePreChck"></label></strong></td>
							<td>Pulse</td>
							<td>:<strong><label id="pulseOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Resp Rate</td>
							<td>:<strong><label id="respRatePreChck"></label></strong></td>
							<td>Resp Rate</td>
							<td>:<strong><label id="respRateOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>BP</td>
							<td>:<strong><label id="bpPreChck"></label></strong></td>
							<td>BP</td>
							<td>:<strong><label id="bpOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Bladder</td>
							<td>:<strong><label id="bladderPreChck"></label></strong></td>
							<td>Bladder</td>
							<td>:<strong><label id="bladderOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>OT Dress on</td>
							<td>:<strong><label id="otDressPreChck"></label></strong></td>
							<td>OT Dress on</td>
							<td>:<strong><label id="otDressOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Jewellary</td>
							<td>:<strong><label id="jewelPreChck"></label></strong></td>
							<td>Jewellary</td>
							<td>:<strong><label id="jewelOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Prosethesis</td>
							<td>:<strong><label id="prosethesisPreChck"></label></strong></td>
							<td>Prosethesis</td>
							<td>:<strong><label id="prosethesisOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Dentures</td>
							<td>:<strong><label id="denturesPreChck"></label></strong></td>
							<td>Dentures</td>
							<td>:<strong><label id="denturesOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Pacemaker</td>
							<td>:<strong><label id="pacemakerPreChck"></label></strong></td>
							<td>Pacemaker</td>
							<td>:<strong><label id="pacemakerOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>AV Fistula on Hand</td>
							<td>:<strong><label id="avFistulaPreChck"></label></strong></td>
							<td>AV Fistula on Hand</td>
							<td>:<strong><label id="avFistulaOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td colspan="4"><fieldset class="step"><legend>Viral Screening</legend></fieldset></td>
						</tr>
						<tr>
							<td>HIV</td>
							<td>:<strong><label id="hivPreChck"></label></strong></td>
							<td>HIV</td>
							<td>:<strong><label id="hivOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>HBsAg</td>
							<td>:<strong><label id="hbsAgPreChck"></label></strong></td>
							<td>HBsAg</td>
							<td>:<strong><label id="hbsAgOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>HCV</td>
							<td>:<strong><label id="hcvPreChck"></label></strong></td>
							<td>HCV</td>
							<td>:<strong><label id="hcvOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Blood Grouping</td>
							<td>:<strong><label id="bloodPreChck"></label></strong></td>
							<td>Blood Grouping</td>
							<td>:<strong><label id="bloodOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Rh Typing</td>
							<td>:<strong><label id="rhTypePreChck"></label></strong></td>
							<td>Rh Typing</td>
							<td>:<strong><label id="rhTypeOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Blood Products Reserved as advised</td>
							<td>:<strong><label id="bloodProductPreChck"></label></strong></td>
							<td>Blood Products Reserved as advised</td>
							<td>:<strong><label id="bloodProductOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Frozen Biopsy Required</td>
							<td>:<strong><label id="frozenPreChck"></label></strong></td>
							<td>Frozen Biopsy Required</td>
							<td>:<strong><label id="frozenOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Radiology Films Received</td>
							<td>:<strong><label id="radiologyPreChck"></label></strong></td>
							<td>Radiology Films Received</td>
							<td>:<strong><label id="radiologyOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Pain Score</td>
							<td>:<strong><label id="painScorePreChck"></label></strong></td>
							<td>Pain Score</td>
							<td>:<strong><label id="painScoreOTPreChck"></label></strong></td>
						</tr>
						<tr>
							<td>Surgical Profile</td>
							<td>:<strong><label id="surProfilePreChck"></label></strong></td>
							<td>Surgical Profile</td>
							<td>:<strong><label id="surProfileOTPreChck"></label></strong></td>
						</tr>
					</table>
				
		</div>
		
		<!--Pre Operative Notes -->
		<div id="preOpNotes">
			<script>
				$('#preOpNotesId').live('click', function (event) {
					preOpNotesSearch();
				});
				function preOpNotesSearch() {
					$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=searchPreOpNotes&id="+document.getElementById("otId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$("#preOpNotesDiv").empty();
								$.each(data.Messages, function(i,data){
									$("#preOpNotesDiv").append("<tr class='hder'><td width='100%' colspan='4'>Generated By:&nbsp;"+data.generatedBy+" &nbsp;&nbsp; Time:"+data.generatedTime+"</td></tr>");
									$("#preOpNotesDiv").append("<tr><td width='25%' align='right'>Patient Name</td><td>:<strong>"+data.pname+"</strong></td><td width='15%' align='right'>Patient Id</td><td>:<strong>"+data.pid+"</strong></td></tr>");
									$("#preOpNotesDiv").append("<tr><td width='25%' align='right'>Date</td><td>:<strong>"+data.date+"</strong></td><td width='15%' align='right'>Time</td><td>:<strong>"+data.hh+"hr"+data.mm+"min</strong></td></tr>");
									$("#preOpNotesDiv").append("<tr><td width='25%' align='right'>Heart Rate</td><td>:<strong>"+data.hearRate+"</strong>&nbsp;beats / Min</td><td width='15%' align='right'>Temperature</td><td>:<strong>"+data.temp+"&nbsp;</strong>Degree Celcius</td></tr>");
									$("#preOpNotesDiv").append("<tr><td width='25%' align='right'>Pulse</td><td>:<strong>"+data.pulse+"</strong>&nbsp;beats / Min</td><td width='15%' align='right'>Spo2</td><td>:<strong>"+data.spo2+"</strong>%</td></tr>");
									$("#preOpNotesDiv").append("<tr><td width='25%' align='right'>Respiration Rate</td><td>:<strong>"+data.respRate+"</strong>&nbsp;breaths/Min</td><td width='15%' align='right'>Blood Pressure</td><td>:<strong>"+data.bpSBP+"</strong>SBP - mmHg /<strong>"+data.bpDBP+"</strong>DBP - mmHg</td></tr>");
									$("#preOpNotesDiv").append("<tr><td width='25%' align='right'>Notes</td><td colspan='3' style='text-align:left;white-space: pre-line;'>:<strong>"+data.comments+"</strong></td></tr>");
								});
							}
						}
					});
				}
			</script>
			
				<div style="" id="titletxt">
					<h3>Pre Operative Notes</h3>    
				</div>
				<form name="preOpNotesform"  id="preOpNotesform">
					<table id="preOpNotesDiv" width="100%" border="1">
					</table>
				</form>	
			
		</div>
		
		<!-- Post Operative CheckList-->
		<div id="postOpCheck">
			<script>
				$('#postOpCheckId').live('click', function (event) {
					postOperativeCheckListSearch();
				});
				function postOperativeCheckListSearch() {
					$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=searchPostOpCheckList&id="+document.getElementById("otId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									document.getElementById("patNamePoChck").innerHTML			=	data.pname;
									document.getElementById("patIdPoChck").innerHTML			=	data.pid;
									document.getElementById("tempPoChck").innerHTML				=	data.temp;
									document.getElementById("pulsePoChck").innerHTML			=	data.pulse;
									document.getElementById("respRatePoChck").innerHTML			=	data.respRate;
									document.getElementById("bpPoChck").innerHTML				=	data.bp;
									document.getElementById("antibioticsPoChck").innerHTML		=	data.antibiotics;
									document.getElementById("anesthesiaTypePoChck").innerHTML	=	data.anesthesiaType;
									document.getElementById("conciousnessPoChck").innerHTML		=	data.conciousness;
									document.getElementById("o2SuppliPoChck").innerHTML			=	data.o2Suppli;	
									document.getElementById("etTubePoChck").innerHTML			=	data.etTube;	
									document.getElementById("airwayPoChck").innerHTML			=	data.airway;	
									document.getElementById("ivFluidPoChck").innerHTML			=	data.ivFluid;
									document.getElementById("painScorePoChck").innerHTML		=	data.painScore;
									document.getElementById("drainPoChck").innerHTML			=	data.drain;
									document.getElementById("foleysPoChck").innerHTML			=	data.foleys;	
									document.getElementById("skinIntactPoChck").innerHTML		=	data.skinIntact;	
									document.getElementById("analgesicsPoChck").innerHTML		=	data.analgesics;	
									document.getElementById("epiduralPoChck").innerHTML			=	data.epidural;	
									document.getElementById("genByPoChck").innerHTML			=	data.generatedBy;
									document.getElementById("genTimePoChck").innerHTML			=	data.generatedTime;
								});
								
							}
						}
					});
				}
			</script>
			
					<div id="titletxt" style="">
						<h3>Post Operative Checklist</h3>
					</div>
					<table width="100%" border="1" cellspacing="0" cellpadding="0">
						<tr class='hder'>
							<td colspan='2' align="center">
								Generated By:<label id="genByPoChck"></label> &nbsp;&nbsp; Time:<label id="genTimePoChck"></label>
							</td>
						</tr>
						<tr>
							<td width="46%">Patient ID:<strong><label id="patIdPoChck"></label></strong></td>
							<td width="54%">Patient Name:
								<strong><label id="patNamePoChck"></label></strong>
							</td>
						</tr>
						<tr>
							<td colspan="2"><fieldset class="step"><legend>Vital Sign</legend></fieldset></td>
						</tr>
						<tr>
							<td>Temp</td>
							<td>:
								<strong><label id="tempPoChck"></label></strong></td>
						</tr>
						<tr>
							<td>Pulse</td>
							<td>:
								<strong><label id="pulsePoChck"></label></strong></td>
						</tr>
						<tr>
							<td>Resp Rate</td>
							<td>:
								<strong><label id="respRatePoChck"></label></strong></td>
						</tr>
						<tr>
							<td>BP</td>
							<td>:
								<strong><label id="bpPoChck"></label></strong></td>
						</tr>
						<tr>
							<td>Pre Op antibiotics given</td>
							<td>:
								<strong><label id="antibioticsPoChck"></label></strong></td>
						</tr>
						<tr>
							<td>Type of Anaesthesia</td>
							<td>:
								<strong><label id="anesthesiaTypePoChck"></label></strong></td>
						</tr>
						<tr>
							<td>Conciousness</td>
							<td>:
								<strong><label id="conciousnessPoChck"></label></strong></td>
						</tr>
						<tr>
							<td>O2 Suppliment</td>
							<td>:
								<strong><label id="o2SuppliPoChck"></label></strong></td>
						</tr>
						<tr>
							<td>ET Tube</td>
							<td>:
								<strong><label id="etTubePoChck"></label></strong></td>
						</tr>
						<tr>
							<td>Airway</td>
							<td>:
								<strong><label id="airwayPoChck"></label></strong></td>
						</tr>
						<tr>
							<td>IV Fluid</td>
							<td>:
								<strong><label id="ivFluidPoChck"></label></strong></td>
						</tr>
						<tr>
							<td>Pain Score</td>
							<td>:
								<strong><label id="painScorePoChck"></label></strong></td>
						</tr>
						<tr>
							<td>Drains / Tubes</td>
							<td>:
								<strong><label id="drainPoChck"></label></strong></td>
						</tr>
						<tr>
							<td>Foleys Catheter</td>
							<td>:
								<strong><label id="foleysPoChck"></label></strong></td>
						</tr>
						<tr>
							<td>Skin Intact</td>
							<td>:
								<strong><label id="skinIntactPoChck"></label></strong></td>
						</tr>
						<tr>
							<td>Post OP Analgesics</td>
							<td>:
								<strong><label id="analgesicsPoChck"></label></strong></td>
						</tr>
						<tr>
							<td>Epidural Catheter</td>
							<td>:
								<strong><label id="epiduralPoChck"></label></strong></td>
						</tr>
					</table>
				
		</div>
		
		<!-- Post operative Notes-->
		<div id="postOpNotes">
			<script>
				$('#postOpNotesId').live('click', function (event) {
					postOpNotesSearch();
				});
				function postOpNotesSearch() {
					$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=searchPostOpNotes&id="+document.getElementById("otId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									document.getElementById("patNamePoON").innerHTML		=	data.pname;
									document.getElementById("patientIdPoON").innerHTML		=	data.pid;
									document.getElementById("datePoON").innerHTML			=	data.date;
									document.getElementById("hhPoON").innerHTML				=	data.hh;
									document.getElementById("mmPoON").innerHTML				=	data.mm;
									document.getElementById("heartRatePoON").innerHTML		=	data.hearRate;
									document.getElementById("temperatureCPoON").innerHTML	=	data.temp;
									celtofarenhietPoON(data.temp);
									document.getElementById("pulsePoON").innerHTML			=	data.pulse;
									document.getElementById("spo2PoON").innerHTML			=	data.spo2;
									document.getElementById("respirationPoON").innerHTML	=	data.respRate;	
									document.getElementById("bloodPressureSBPPoON").innerHTML	=	data.bpSBP;	
									document.getElementById("bloodPressureDBPPoON").innerHTML	=	data.bpDBP;	
									document.getElementById("commentsPoON").innerHTML		=	data.comments;	
								});
								
							}
						}
					});
				}
				function celtofarenhietPoON(temp) {
					var xx	=	temp*1.8+32;
					document.getElementById("temperatureFPoON").innerHTML=Math.round(xx, 3);
				}
			</script>
			
				<div style="" id="titletxt">
					<h3>Post Operative Notes</h3>    
				</div>
				<form name="poNotesForm"  id="poNotesForm">
					<table width="100%" border="1">
						<tr>
							<td width="25%" align="right">Patient Name</td>
							<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patNamePoON" name="patNamePoON" value=""></label></strong></td>
							<td width="15%" align="right">Patient ID</td>
							<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientIdPoON" name="patientIdPoON"value=""></label></strong></td>
						</tr>				
						<tr>
							<td width="25%" align="right">Date</td>
							<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="datePoON" name="datePoON" value=""></label></strong></td>
							<td width="15%" align="right">Time</td>
							<td>
								:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="hhPoON" name="hhPoON" value=""></label></strong>hr&nbsp;&nbsp;
								<strong><label id="mmPoON" name="mmPoON" value=""></label></strong>min
							</td>
						</tr>
						<tr>
							<td width="25%" align="right" >Heart Rate </td>
							<td>
								:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="heartRatePoON" name="heartRatePoON" value=""></label></strong>&nbsp;&nbsp;beats / Min
							</td>
							<td  width="15%" align="right" >Temperature</td>
							<td>
								:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="temperatureCPoON" name="temperatureCPoON" value=""></label></strong>Degree Celsius &nbsp;
								&nbsp;<strong><label id="temperatureFPoON" name="temperatureFPoON" value=""></label></strong>Farenheit
							</td>
						</tr>
						<tr>
							<td width="25%" align="right" >Pulse </td>
							<td>
								:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="pulsePoON" name="pulsePoON" value=""></label></strong>beats / Min 
							</td>
							<td width="15%" align="right" >Spo2 </td>
							<td width="42%">
								:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="spo2PoON" name="spo2PoON" value=""></label></strong>% 
							</td>
						</tr>
						<tr>
							<td align="right" >Respiration Rate</td>
							<td>
								:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="respirationPoON" name="respirationPoON" value=""></label></strong>breaths / Min 
							</td>
							<td align=right>Blood Pressure</td>
							<td>
								:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="bloodPressureSBPPoON" name="bloodPressureSBPPoON" value=""></label></strong>SBP - mmHg /
								&nbsp;&nbsp;<strong><label id="bloodPressureDBPPoON" name="bloodPressureDBPPoON" value=""></label></strong>DBP - mmHg
							</td>
						</tr>
						<tr>
							<td  align="right" >Post Operative Notes</td>
							<td colspan='3' style='text-align:left;white-space: pre-line;'>
								:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="commentsPoON" name="commentsPoON" value=""></label></strong>
							</td>
						</tr>	
					</table>
				</form>	
			
		</div>
		
		<!-- Surgeon Notes -->
		<div id="surgeonNotes">
			<script>
				$('#surgeonNotesId').live('click', function (event) {
					surgeonNotesSearch();
				});
				function surgeonNotesSearch() {
					$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=searchSurgeonNotes&id="+document.getElementById("otId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$("#surgeonDiv").empty();
								$.each(data.Messages, function(i,data){
									//$("#surgeonDiv").append("<tr ><td width='100%' colspan='4'><fieldset class='step'><legend>New record</legend></fieldset></td></tr>");
									$("#surgeonDiv").append("<tr class='hder'><td width='100%' colspan='4'>Generated By:&nbsp;"+data.generatedBy+" &nbsp;&nbsp; Time:&nbsp;"+data.generatedTime+"</td></tr>");
									$("#surgeonDiv").append("<tr><td width='25%' align='right'>Patient Name</td><td>:<strong>"+data.pname+"</strong></td><td width='15%' align='right'>Patient Id</td><td>:<strong>"+data.pid+"</strong></td></tr>");
									$("#surgeonDiv").append("<tr><td width='25%' align='right'>Date</td><td>:<strong>"+data.date+"</strong></td><td width='15%' align='right'>Time</td><td>:<strong>"+data.hh+"</strong>hr<strong>"+data.mm+"</strong>min</td></tr>");
									$("#surgeonDiv").append("<tr style='display:none;'><td width='25%' align='right'>Heart Rate</td><td>:<strong>"+data.hearRate+"</strong>&nbsp;beats / Min</td><td width='15%' align='right'>Temperature</td><td>:<strong>"+data.temp+"&nbsp;</strong>Degree Celcius</td></tr>");
									$("#surgeonDiv").append("<tr style='display:none;'><td width='25%' align='right'>Pulse</td><td>:<strong>"+data.pulse+"</strong>&nbsp;beats / Min</td><td width='15%' align='right'>Spo2</td><td>:<strong>"+data.spo2+"</strong>%</td></tr>");
									$("#surgeonDiv").append("<tr style='display:none;'><td width='25%' align='right'>Respiration Rate</td><td>:<strong>"+data.respRate+"</strong>&nbsp;breaths/Min</td><td width='15%' align='right'>Blood Pressure</td><td>:<strong>"+data.bpSBP+"</strong>SBP - mmHg /<strong>"+data.bpDBP+"</strong>DBP - mmHg</td></tr>");
									$("#surgeonDiv").append("<tr><td width='25%' align='right'>Diagnosis</td><td colspan='3' style='text-align:left;white-space: pre-line;'>:<strong>"+data.diagnosis+"</strong></td></tr>");
									$("#surgeonDiv").append("<tr><td width='25%' align='right'>Procedure Done</td><td colspan='3' style='text-align:left;white-space: pre-line;'>:<strong>"+data.procedureDone+"</strong></td></tr>");
									$("#surgeonDiv").append("<tr><td width='25%' align='right'>Findings</td><td colspan='3' style='text-align:left;white-space: pre-line;'>:<strong>"+data.findings+"</strong></td></tr>");
									$("#surgeonDiv").append("<tr><td width='25%' align='right'>Operative Steps</td><td colspan='3' style='text-align:left;white-space: pre-line;'>:<strong>"+data.operativeSteps+"</strong></td></tr>");
									$("#surgeonDiv").append("<tr><td width='25%' align='right'>Events/Remarks</td><td colspan='3' style='text-align:left;white-space: pre-line;'>:<strong>"+data.comments+"</strong></td></tr>");
									
								});
							}
						}
					});
				}
			</script>
			
				<div style="" id="titletxt">
					<h3>Surgeon Notes</h3>    
				</div>
				
				<form name="surgeonForm"  id="surgeonForm">
					<table id="surgeonDiv" width="100%" border="1">
					</table>
				</form>	
			
		</div>
		
		<!-- Blood Transfusion Record Form -->
		<div id="bloodForm">
			<script>
				$('#bloodFormId').live('click', function (event) {
					bloodTransRecrdFormSearch();
				});
				function bloodTransRecrdFormSearch() {
					$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=searchBloodTransRecrdForm&id="+document.getElementById("otId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$("#bloodTransDiv").empty();
								$.each(data.Messages, function(i,data){
									//$("#surgeonDiv").append("<tr ><td width='100%' colspan='4'><fieldset class='step'><legend>New record</legend></fieldset></td></tr>");
									$("#bloodTransDiv").append("<tr class='hder'><td width='100%' colspan='4'>Generated By:&nbsp;"+data.generatedBy+" &nbsp;&nbsp; Time:&nbsp;"+data.generatedTime+"</td></tr>");
									$("#bloodTransDiv").append("<tr><td width='25%' align='right'>Patient Name</td><td>:<strong>"+data.pname+"</strong></td><td width='15%' align='right'>Patient Id</td><td>:<strong>"+data.pid+"</strong></td></tr>");
									$("#bloodTransDiv").append("<tr><td width='25%' align='right'>Blood Bag No</td><td>:<strong>"+data.bloodBag+"</strong></td><td width='15%' align='right'>Bl. Grp & Rh(D) Type</td><td>:<strong>"+data.blGrp+"</strong></td></tr>");
									$("#bloodTransDiv").append("<tr><td width='25%' align='right'>Quantity Of Blood</td><td>:<strong>"+data.quantity+"</strong></td><td width='15%' align='right'>Volume To Be Infused</td><td>:<strong>"+data.volume+"</strong></td></tr>");
									$("#bloodTransDiv").append("<tr><td width='25%' align='right'>Expiry Date</td><td>:<strong>"+data.expDate+"</strong></td><td width='15%' align='right'>Pre-Transfusion</td><td>:<strong>"+data.preTransfusion+"</strong></td></tr>");
									$("#bloodTransDiv").append("<tr><td width='25%' align='right'>Start Date</td><td>:<strong>"+data.startDate+"</strong></td><td width='15%' align='right'>Start Time</td><td>:<strong>"+data.startTime+"</strong></td></tr>");
									
									$("#bloodTransDiv").append("<tr><td width='100%' colspan='4'><fieldset class='step'><legend>Vitals</legend></fieldset></td></tr>");
									$("#bloodTransDiv").append("<tr><td width='25%' align='right'>Temp</td><td>:<strong>"+data.temp+"</strong></td><td width='15%' align='right'>HR</td><td>:<strong>"+data.hr+"</strong></td></tr>");
									$("#bloodTransDiv").append("<tr><td width='25%' align='right'>RR</td><td>:<strong>"+data.rr+"</strong></td><td width='15%' align='right'>BP</td><td>:<strong>"+data.bp+"</strong></td></tr>");
									$("#bloodTransDiv").append("<tr><td width='25%' align='right'>SpO2</td><td>:<strong>"+data.spO2+"</strong></td><td width='15%' align='right'>Remarks</td><td>:<strong>"+data.remarks+"</strong></td></tr>");
									
									$("#bloodTransDiv").append("<tr><td width='100%' colspan='4'><fieldset class='step'><legend>Record of Signs & Symptom of Transfusion Reaction</legend></fieldset></td></tr>");
									$("#bloodTransDiv").append("<tr><td width='25%' align='right'>Time(in min)</td><td>:<strong>"+data.time+"</strong></td><td width='15%' align='right'>Signs & Symptoms</td><td>:<strong>"+data.signsSymp+"</strong></td></tr>");
									$("#bloodTransDiv").append("<tr><td width='25%' align='right'>Remarks</td><td>:<strong>"+data.signRemarks+"</strong></td><td width='15%' align='right'>Completion Date</td><td>:<strong>"+data.endDate+"</strong></td></tr>");
									$("#bloodTransDiv").append("<tr><td width='25%' align='right'>Completion Time</td><td>:<strong>"+data.endTime+"</strong></td><td width='15%' align='right'>Final Remarks</td><td>:<strong>"+data.endRemarks+"</strong></td></tr>");
									$("#bloodTransDiv").append("<tr><td width='25%' align='right'>Staff Nurse Name</td><td>:<strong>"+data.nurseName+"</strong></td><td width='15%' align='right'>Doctors Name</td><td>:<strong>"+data.docName+"</strong></td></tr>");
								});
							}
						}
					});
				}
			</script>
			
				<div style="" id="titletxt">
					<h3>Blood Transfusion Record Form</h3>    
				</div>
				
				<form name="bloodTransForm"  id="bloodTransForm">
					<table id="bloodTransDiv" width="100%" border="1">
					</table>
				</form>	
			
		</div>
		
		<!-- Aldrete Score -->
		<div id="aldScore">
			<script>
				$('#aldScoreId').live('click', function (event) {
					aldreteScoreSearch();
				});
				function aldreteScoreSearch() {
					$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=searchAldreteScore&id="+document.getElementById("otId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$("#aldScreDiv").empty();
								$.each(data.Messages, function(i,data){
									$("#aldScreDiv").append("<tr class='hder'><td width='100%' colspan='4'>Generated By:&nbsp;"+data.generatedBy+" &nbsp;&nbsp; Time:&nbsp;"+data.generatedTime+"</td></tr>");
									$("#aldScreDiv").append("<tr><td width='25%' align='right'>Patient Name</td><td>:<strong>"+data.pname+"</strong></td><td width='15%' align='right'>Patient Id</td><td>:<strong>"+data.pid+"</strong></td></tr>");
									$("#aldScreDiv").append("<tr><td width='25%' align='center'>Measures</td><td colspan='2' align='center'>Task</td><td>Past Recovery</td></tr>");
									$("#aldScreDiv").append("<tr><td width='25%' align='left'><strong>Activity</strong></td><td colspan='2'><strong>"+data.actvityTask+"</strong></td><td><strong>"+data.actvityScore+"</strong></td></tr>");
									$("#aldScreDiv").append("<tr><td width='25%' align='left'><strong>Respiration</strong></td><td colspan='2'><strong>"+data.respTask+"</strong></td><td><strong>"+data.respScore+"</strong></td></tr>");
									$("#aldScreDiv").append("<tr><td width='25%' align='left'><strong>Circulation</strong></td><td colspan='2'><strong>"+data.circTask+"</strong></td><td><strong>"+data.circScore+"</strong></td></tr>");
									$("#aldScreDiv").append("<tr><td width='25%' align='left'><strong>Consciousness</strong></td><td colspan='2'><strong>"+data.consTask+"</strong></td><td><strong>"+data.consScore+"</strong></td></tr>");
									$("#aldScreDiv").append("<tr><td width='25%' align='left'><strong>02 Saturation</strong></td><td colspan='2'><strong>"+data.o2Task+"</strong></td><td><strong>"+data.o2Score+"</strong></td></tr>");
								});
							}
						}
					});
				}
			</script>
			
				<div style="" id="titletxt">
					<h3>Aldrete Score</h3>    
				</div>
				<form name="aldScreForm"  id="aldScreForm">
					<table id="aldScreDiv" width="100%" border="1">
					</table>
				</form>	
			
		</div>
		
		<!-- Surgical Safety CheckList-->
		<div id="surgicalCheck">
			<script>
				$('#surgicalCheckId').live('click', function (event) {
					surgicalSafetySearch();
				});
				function surgicalSafetySearch() {
					$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=searchSurgSafetyCheckList&id="+document.getElementById("otId").value,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									document.getElementById("patNameSSC").innerHTML			=	data.pname;
									document.getElementById("patIdSSC").innerHTML			=	data.pid;
									document.getElementById("patConfirmSSC").innerHTML		=	data.patCnfrm;
									document.getElementById("siteMarkSSC").innerHTML		=	data.siteMarked;
									document.getElementById("machineCheckSSC").innerHTML	=	data.anMachine;
									document.getElementById("pulseSSC").innerHTML			=	data.pulse;
									document.getElementById("allergySSC").innerHTML			=	data.allergy;
									document.getElementById("airwaySSC").innerHTML			=	data.airway;
									document.getElementById("inducRemarksSSC").innerHTML	=	data.inducRemarks;
									document.getElementById("teamCnfrmSSC").innerHTML		=	data.teamCnfrm;	
									document.getElementById("patCnfrmSSC").innerHTML		=	data.patCnfrm;	
									document.getElementById("antibioticSSC").innerHTML		=	data.antibiotic;	
									document.getElementById("skinRemarksSSC").innerHTML		=	data.skinRemarks;
									document.getElementById("criticalStepSSC").innerHTML	=	data.criticalStep;
									document.getElementById("timeSSC").innerHTML			=	data.time;
									document.getElementById("bloodLossSSC").innerHTML		=	data.bloodLoss;	
									document.getElementById("patConcernsSSC").innerHTML		=	data.patConcerns;	
									document.getElementById("sterilitySSC").innerHTML		=	data.sterility;	
									document.getElementById("equipIssueSSC").innerHTML		=	data.equipIssue;	
									document.getElementById("imgDispSSC").innerHTML			=	data.imgDisp;
									document.getElementById("nameSSC").innerHTML			=	data.name;
									document.getElementById("countSSC").innerHTML			=	data.count;	
									document.getElementById("specLabelSSC").innerHTML		=	data.specLabel;	
									document.getElementById("equiProblmSSC").innerHTML		=	data.equiProblm;	
									document.getElementById("recoveryConcernSSC").innerHTML	=	data.recoveryConcern;
									document.getElementById("remarksSSC").innerHTML			=	data.finRemarks;
									document.getElementById("genBySSC").innerHTML				=	data.generatedBy;
									document.getElementById("genTimeSSC").innerHTML			=	data.generatedTime;
								});
								
							}
						}
					});
				}
			</script>
			
					<div id="titletxt" style="">
						<h3>Surgical Safety CheckList</h3>
					</div>
					<table width="100%" border="1" cellspacing="0" cellpadding="0">
						<tr class='hder'>
							<td colspan='2' align="center">
								Generated By:<label id="genBySSC"></label> &nbsp;&nbsp; Time:<label id="genTimeSSC"></label>
							</td>
						</tr>
						<tr>
							<td width="46%">Patient ID:<strong><label id="patIdSSC"></label></strong></td>
							<td width="54%">Patient Name:
								<strong><label id="patNameSSC"></label></strong>
							</td>
						</tr>
						<tr>
							<td colspan="2"><fieldset class="step"><legend>Before Induction of Anaesthesia</legend></fieldset></td>
						</tr>
						<tr>
							<td width="46%">Has the patient confirmed his/her identity,site,procedure and consent?</td>
							<td width="54%">:
								<strong><label id="patConfirmSSC"></label></strong>
							</td>
						</tr>
						<tr>
							<td>Is the site marked?</td>
							<td>:
								<strong><label id="siteMarkSSC"></label></strong>
							</td>
						</tr>
						<tr>
							<td>Is the anaesthesia machine and medication check complete?</td>
							<td>:
								<strong><label id="machineCheckSSC"></label></strong>
							</td>
						</tr>
						<tr>
							<td>Is the Pulse Oximeter on the patient and functioning?</td>
							<td>:
								<strong><label id="pulseSSC"></label></strong>
							</td>
						</tr>
						<tr>
							<td>Does the patient have Known Allergy?</td>
							<td>:
								<strong><label id="allergySSC"></label></strong>
							</td>
						</tr>
						<tr>
							<td>Difficult airway or aspiration risk?</td>
							<td>:
								<strong><label id="airwaySSC"></label></strong>
							</td>
						</tr>
						<tr>
							<td>Remarks</td>
							<td style='text-align:left;white-space: pre-line;'>:
								<strong><label id="inducRemarksSSC"></label></strong>
							</td>
						</tr>
						<tr><td></td><td></td></tr>
						<tr>
							<td colspan="2"><fieldset class="step"><legend>Before Skin Incision</legend></fieldset></td>
						</tr>
						<tr>
							<td>Confirmed all team members have introduced themselves by name and role.</td>
							<td>:
								<strong><label id="teamCnfrmSSC"></label></strong></td>
						</tr>
						<tr>
							<td>Confirmed the patients name, procedure and where the incision will be made.</td>
							<td>:
								<strong><label id="patCnfrmSSC"></label></strong></td>
						</tr>
						<tr>
							<td>Has antibiotic prophylaxis been given within the last 60min?</td>
							<td>:
								<strong><label id="antibioticSSC"></label></strong></td>
						</tr>
						<tr>
							<td>Remarks</td>
							<td style='text-align:left;white-space: pre-line;'>:
								<strong><label id="skinRemarksSSC"></label></strong></td>
						</tr>
						<tr><td></td><td></td></tr>
						<tr>
							<td colspan="2"><fieldset class="step"><legend>Anticipated Critical Events</legend></fieldset></td>
						</tr>
						<tr><td></td><td></td></tr>
						<tr>
							<td colspan="2"><fieldset class="step"><legend>1. To Surgeon: </legend></fieldset></td>
						</tr>
						<tr>
							<td>What are the critical or non-routine steps?</td>
							<td>:
								<strong><label id="criticalStepSSC"></label></strong></td>
						</tr>
						<tr>
							<td>How long will the cause take?</td>
							<td>:
								<strong><label id="timeSSC"></label></strong></td>
						</tr>
						<tr>
							<td>What is the anticipated blood loss?</td>
							<td>:
								<strong><label id="bloodLossSSC"></label></strong></td>
						</tr>
						<tr>
							<td colspan="2"><fieldset class="step"><legend>2. To Anaesthetist</legend></fieldset></td>
						</tr>
						<tr>
							<td>Are there any patient-specific concerns?</td>
							<td>:
								<strong><label id="patConcernsSSC"></label></strong></td>
						</tr>
						<tr>
							<td colspan="2"><fieldset class="step"><legend>3. To Nursing Team</legend></fieldset></td>
						</tr>
						<tr>
							<td>Has sterility (including indicator results) been confirmed? </td>
							<td>:
								<strong><label id="sterilitySSC"></label></strong></td>
						</tr>
						<tr>
							<td>Are there equipment issues or any concerns?</td>
							<td>:
								<strong><label id="equipIssueSSC"></label></strong></td>
						</tr>
						<tr>
							<td>Is essential imaging displayed?</td>
							<td>:
								<strong><label id="imgDispSSC"></label></strong></td>
						</tr>
						<tr>
							<td colspan="2"><fieldset class="step"><legend>Before patient leaves Operating Room</legend></fieldset></td>
						</tr>
						<tr><td></td><td></td></tr>
						<tr>
							<td colspan="2"><fieldset class="step"><legend>Nurses verbally confirms</legend></fieldset></td>
						</tr>
						<tr>
							<td>The name of the procedure</td>
							<td>:
								<strong><label id="nameSSC"></label></strong></td>
						</tr>
						<tr>
							<td>Completion of instrument, sponge and needle counts</td>
							<td>:
								<strong><label id="countSSC"></label></strong></td>
						</tr>
						<tr>
							<td>Specimen labelling (read specimen labels aloud,including patient name)</td>
							<td>:
								<strong><label id="specLabelSSC"></label></strong></td>
						</tr>
						<tr>
							<td>Whether there are any equipment problems to be addressed</td>
							<td>:
								<strong><label id="equiProblmSSC"></label></strong></td>
						</tr>
						<tr><td></td><td></td></tr>
						<tr>
							<td colspan="2"><fieldset class="step"><legend>To Surgeon, Anaesthetist and Nurses</legend></fieldset></td>
						</tr>
						<tr>
							<td>What are the key concerns for recovery and management of this patient?</td>
							<td style='text-align:left;white-space: pre-line;'>:
								<strong><label id="recoveryConcernSSC"></label></strong></td>
						</tr>
						<tr>
							<td>Remarks</td>
							<td  style='text-align:left;white-space: pre-line;'>:
								<strong><label id="remarksSSC"></label></strong></td>
						</tr>
					</table>
				
		</div>
	</div>
	<input type="hidden" name="otId" id="otId"/>
	<input type="hidden" name="otReqId" id="otReqId"/>
	</form>
	</div>
	</div>
</body>