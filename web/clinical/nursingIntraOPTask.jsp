<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.NursingIntraOpTbl" %>
<%@ page import="com.cgsl.neura.bean.IntraOpCheckListTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.NursingIntraOpTbl" scope="page" />
<jsp:useBean id="intraOPCheckListForm" class="com.cgsl.neura.bean.IntraOpCheckListTbl" scope="page" />
	<head>
		<title>..:: Neura - Nursing Intra Operative Task ::..</title>
		<script type="text/javascript" src="js/aw.js"></script>
		<link rel="stylesheet" type="text/css" href="css/aw.css">
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.saveForm.dispatch.value					=	target;
			}
			
			// Patient OTSOASFS
			function getOTPatientDetailsFromSFS(otId,patientId,episodeId,firstName,gender,Service,Anesthetist,Surgeon,operationDate) {
				document.getElementById("otId").value				=	otId;
				document.getElementById("patientId").value			=	patientId;
				document.getElementById("episodeId").value			=	episodeId;
				//document.getElementById("primaryProcedure").value	=	Service;
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
			function getActiveProblems() {
				document.getElementById("activeProblems").value		=	"";
				var count 				= 	0;
				var list 				= 	new Array();
				var obj 				= 	document.getElementById("actprob");
				for(var i=0;i< obj.options.length;i++) {
					if(obj.options[i].selected) {
						if(obj.options[i].value != "") {
							list[count]	= 	obj.options[i].value;
							count++;
						}
					}
				}
				document.getElementById("activeProblems").value		=	list;
			}
			
			function getCountDoneValues(value) {
				if(value == "true") {
					document.getElementById("countVal1").style.display 		= 	"table-row";
					document.getElementById("countVal2").style.display 		= 	"table-row";
				} else {
					document.getElementById("countVal1").style.display 		= 	"none";
					document.getElementById("countVal2").style.display 		= 	"none";
				}
			}
			
			function getOthersComments(value) {
				if(value == "true") {
					document.getElementById("othersComments1").style.display= 	"table-cell";
					document.getElementById("othersComments2").style.display= 	"table-cell";
				} else {
					document.getElementById("othersComments1").style.display= 	"none";
					document.getElementById("othersComments2").style.display= 	"none";
				}
			}
			
			function removeSaveValidations() {
				$('#primaryProcedure').removeClass('validate[required]');
			}
			
			function addSaveValidations() {
				$('#primaryProcedure').addClass('validate[required]');
			}
			
			function loadValues() {
			<%	Vector listOfAddtionalProcs 	= 	new Vector();
				if(request.getAttribute("listOfAddtionalProcs") != null) {
					String str 					= 	request.getAttribute("listOfAddtionalProcs").toString();
					StringTokenizer st			= 	new StringTokenizer(str,",");
					while(st.hasMoreTokens()) {
						listOfAddtionalProcs.add(st.nextToken());			
					}
				}
				SimpleDateFormat sdf1 			= 	new SimpleDateFormat("HH:mm:ss");
				if(request.getAttribute("intraOPCheckListBean") != null) {
					intraOPCheckListForm 		=	(IntraOpCheckListTbl) request.getAttribute("intraOPCheckListBean");
					if(intraOPCheckListForm.getMasterMaterialServiceHeaderTbl() != null) {	%>
						document.getElementById("procedureId").value		=	'<%=intraOPCheckListForm.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()%>';
						document.getElementById("primaryProcedure").value	=	'<%=intraOPCheckListForm.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()%>';
			<%		} if(intraOPCheckListForm.getEmpDetailsTblByAnesthetistId() != null) { 	%>			
						document.getElementById("anesthetistId").value		=	'<%=intraOPCheckListForm.getEmpDetailsTblByAnesthetistId().getEmployeeId()%>';
						document.getElementById("anesthetist").value		=	'<%=intraOPCheckListForm.getEmpDetailsTblByAnesthetistId().getFirstName()%>';
			<%		} if(intraOPCheckListForm.getEmpDetailsTblBySurgeonId() != null) { 		%>			
						document.getElementById("surgeonId").value			=	'<%=intraOPCheckListForm.getEmpDetailsTblBySurgeonId().getEmployeeId()%>';
						document.getElementById("primarySurgeon").value		=	'<%=intraOPCheckListForm.getEmpDetailsTblBySurgeonId().getFirstName()%>';
			<%		} if(intraOPCheckListForm.getEmpDetailsTblByTechnicianId() != null) { 	%>			
						document.getElementById("technicianId").value		=	'<%=intraOPCheckListForm.getEmpDetailsTblByTechnicianId().getEmployeeId()%>';
						document.getElementById("technician").value			=	'<%=intraOPCheckListForm.getEmpDetailsTblByTechnicianId().getFirstName()%>';
			<%		} if(intraOPCheckListForm.getEmpDetailsTblByNurseId() != null) { 		%>			
						document.getElementById("nurseId").value			=	'<%=intraOPCheckListForm.getEmpDetailsTblByNurseId().getEmployeeId()%>';
						document.getElementById("scrubNurse").value			=	'<%=intraOPCheckListForm.getEmpDetailsTblByNurseId().getFirstName()%>';
			<%		}
					int otFromHour				= 	0;
					int otFromMin 				=	0;
					int otToHour 				= 	0;
					int otToMin					=	0;	
					if(intraOPCheckListForm.getOperationStartTime() != null && !intraOPCheckListForm.getOperationStartTime().equals("")) {			   
						String time 			=  sdf1.format(intraOPCheckListForm.getOperationStartTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							otFromHour 			= 	Integer.parseInt(t[0]);
							otFromMin 			= 	Integer.parseInt(t[1]); %>
							$("select[name='otFromHour'] option[value='<%=otFromHour%>']").attr("selected", true);
							$("select[name='otFromMin'] option[value='<%=otFromMin%>']").attr("selected", true);
			<%			}
					} if(intraOPCheckListForm.getOperationEndTime() != null && !intraOPCheckListForm.getOperationEndTime().equals("")) {			   
						String time 			=  	sdf1.format(intraOPCheckListForm.getOperationEndTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							otToHour 			=	Integer.parseInt(t[0]);
							otToMin 			= 	Integer.parseInt(t[1]); %>
							$("select[name='otToHour'] option[value='<%=otToHour%>']").attr("selected", true);
							$("select[name='otToMin'] option[value='<%=otToMin%>']").attr("selected", true);
			<%			}
					}
				} if(request.getAttribute("formBean") != null && request.getAttribute("intraOPCheckListBean") == null) {
					form 						=	(NursingIntraOpTbl) request.getAttribute("formBean"); 	%>
					document.getElementById("nursingIntraOpId").value		=	'<%=form.getNursingIntraOp()%>';
					document.getElementById("patientId").value				=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("episodeId").value				=	'<%=form.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById("otId").value					=	'<%=form.getOtPoaTbl().getOtId()%>';
			<%		if(form.getMasterMaterialServiceHeaderTbl() != null) {			%>		
						document.getElementById("procedureId").value		=	'<%=form.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()%>';
						document.getElementById("primaryProcedure").value	=	'<%=form.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()%>';
			<%		} if(form.getEmpDetailsTblByPrimaryAnesthetistId() != null) { 	%>
						document.getElementById("anesthetistId").value		=	'<%=form.getEmpDetailsTblByPrimaryAnesthetistId().getEmployeeId()%>';
						document.getElementById("anesthetist").value		=	'<%=form.getEmpDetailsTblByPrimaryAnesthetistId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByPrimarySurgeonId() != null) { 		%>
						document.getElementById("surgeonId").value			=	'<%=form.getEmpDetailsTblByPrimarySurgeonId().getEmployeeId()%>';
						document.getElementById("primarySurgeon").value		=	'<%=form.getEmpDetailsTblByPrimarySurgeonId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByTechnicianId() != null) { 			%>		
						document.getElementById("technicianId").value		=	'<%=form.getEmpDetailsTblByTechnicianId().getEmployeeId()%>';
						document.getElementById("technician").value			=	'<%=form.getEmpDetailsTblByTechnicianId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByPrimaryNurseId() != null) { 		%>		
						document.getElementById("nurseId").value			=	'<%=form.getEmpDetailsTblByPrimaryNurseId().getEmployeeId()%>';
						document.getElementById("scrubNurse").value			=	'<%=form.getEmpDetailsTblByPrimaryNurseId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByAssistantSurgeonId() != null) { 	%>
						$("select[name='assistantSurgeon'] option[value='<%=form.getEmpDetailsTblByAssistantSurgeonId().getEmployeeId()%>']").attr("selected", true);
			<%		} if(form.getEmpDetailsTblByAssistantAnesthetistId() != null) {	%>
						$("select[name='assistantAnesthetist'] option[value='<%=form.getEmpDetailsTblByAssistantAnesthetistId().getEmployeeId()%>']").attr("selected", true);
			<%		} if(form.getEmpDetailsTblByAssistantNurseId() != null) { 		%>
						$("select[name='circulatoryNurse'] option[value='<%=form.getEmpDetailsTblByAssistantNurseId().getEmployeeId()%>']").attr("selected", true);
			<%		} 
					int otSetupFromHour			= 	0;
					int otSetupFromMin 			=	0;
					int otSetupToHour 			= 	0;
					int otSetupToMin			=	0;	
					if(form.getOtSetupStartTime() != null && !form.getOtSetupStartTime().equals("")) {			   
						String time 			=  sdf1.format(form.getOtSetupStartTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							otSetupFromHour 	= 	Integer.parseInt(t[0]);
							otSetupFromMin 		= 	Integer.parseInt(t[1]); %>
							$("select[name='otSetupFromHour'] option[value='<%=otSetupFromHour%>']").attr("selected", true);
							$("select[name='otSetupFromMin'] option[value='<%=otSetupFromMin%>']").attr("selected", true);
			<%			}
					} if(form.getOtSetupEndTime() != null && !form.getOtSetupEndTime().equals("")) {			   
						String time 			=  	sdf1.format(form.getOtSetupEndTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							otSetupToHour 		=	Integer.parseInt(t[0]);
							otSetupToMin 		= 	Integer.parseInt(t[1]); %>
							$("select[name='otSetupToHour'] option[value='<%=otSetupToHour%>']").attr("selected", true);
							$("select[name='otSetupToMin'] option[value='<%=otSetupToMin%>']").attr("selected", true);
			<%			}
					}
					int otFromHour				= 	0;
					int otFromMin 				=	0;
					int otToHour 				= 	0;
					int otToMin					=	0;	
					if(form.getOtStartTime() != null && !form.getOtStartTime().equals("")) {			   
						String time 			=  sdf1.format(form.getOtStartTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							otFromHour 			= 	Integer.parseInt(t[0]);
							otFromMin 			= 	Integer.parseInt(t[1]); %>
							$("select[name='otFromHour'] option[value='<%=otFromHour%>']").attr("selected", true);
							$("select[name='otFromMin'] option[value='<%=otFromMin%>']").attr("selected", true);
			<%			}
					} if(form.getOtEndTime() != null && !form.getOtEndTime().equals("")) {			   
						String time 			=  	sdf1.format(form.getOtEndTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							otToHour 			=	Integer.parseInt(t[0]);
							otToMin 			= 	Integer.parseInt(t[1]); %>
							$("select[name='otToHour'] option[value='<%=otToHour%>']").attr("selected", true);
							$("select[name='otToMin'] option[value='<%=otToMin%>']").attr("selected", true);
			<%			}
					}
					int anesthesiaFromHour		= 	0;
					int anesthesiaFromMin 		=	0;
					int anesthesiaToHour 		= 	0;
					int anesthesiaToMin			=	0;	
					if(form.getAnesthesiaStartTime() != null && !form.getAnesthesiaStartTime().equals("")) {			   
						String time 			=  sdf1.format(form.getAnesthesiaStartTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							anesthesiaFromHour 	= 	Integer.parseInt(t[0]);
							anesthesiaFromMin 	= 	Integer.parseInt(t[1]); %>
							$("select[name='anesthesiaFromHour'] option[value='<%=anesthesiaFromHour%>']").attr("selected", true);
							$("select[name='anesthesiaFromMin'] option[value='<%=anesthesiaFromMin%>']").attr("selected", true);
			<%			}
					} if(form.getAnesthesiaEndTime() != null && !form.getAnesthesiaEndTime().equals("")) {			   
						String time 			=  	sdf1.format(form.getAnesthesiaEndTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							anesthesiaToHour 	=	Integer.parseInt(t[0]);
							anesthesiaToMin 	= 	Integer.parseInt(t[1]); %>
							$("select[name='anesthesiaToHour'] option[value='<%=anesthesiaToHour%>']").attr("selected", true);
							$("select[name='anesthesiaToMin'] option[value='<%=anesthesiaToMin%>']").attr("selected", true);
			<%			}
					}
					int surgeoryFromHour		= 	0;
					int surgeoryFromMin 		=	0;
					int surgeoryToHour 			= 	0;
					int surgeoryToMin			=	0;	
					if(form.getSurgeoryStartTime() != null && !form.getSurgeoryStartTime().equals("")) {			   
						String time 			=  sdf1.format(form.getSurgeoryStartTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							surgeoryFromHour 	= 	Integer.parseInt(t[0]);
							surgeoryFromMin 	= 	Integer.parseInt(t[1]); %>
							$("select[name='surgeoryFromHour'] option[value='<%=surgeoryFromHour%>']").attr("selected", true);
							$("select[name='surgeoryFromMin'] option[value='<%=surgeoryFromMin%>']").attr("selected", true);
			<%			}
					} if(form.getSurgeoryEndTime() != null && !form.getSurgeoryEndTime().equals("")) {			   
						String time 			=  	sdf1.format(form.getSurgeoryEndTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							surgeoryToHour 		=	Integer.parseInt(t[0]);
							surgeoryToMin 		= 	Integer.parseInt(t[1]); %>
							$("select[name='surgeoryToHour'] option[value='<%=surgeoryToHour%>']").attr("selected", true);
							$("select[name='surgeoryToMin'] option[value='<%=surgeoryToMin%>']").attr("selected", true);
			<%			}
					}
					int primaryProcedureFromHour= 	0;
					int primaryProcedureFromMin =	0;
					int primaryProcedureToHour 	= 	0;
					int primaryProcedureToMin	=	0;	
					if(form.getPrimaryProcedureStartTime() != null && !form.getPrimaryProcedureStartTime().equals("")) {			   
						String time 			=  sdf1.format(form.getPrimaryProcedureStartTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							primaryProcedureFromHour 	= 	Integer.parseInt(t[0]);
							primaryProcedureFromMin 	= 	Integer.parseInt(t[1]); %>
							$("select[name='primaryProcedureFromHour'] option[value='<%=primaryProcedureFromHour%>']").attr("selected", true);
							$("select[name='primaryProcedureFromMin'] option[value='<%=primaryProcedureFromMin%>']").attr("selected", true);
			<%			}
					} if(form.getPrimaryProcedureEndTime() != null && !form.getPrimaryProcedureEndTime().equals("")) {			   
						String time 			=  	sdf1.format(form.getPrimaryProcedureEndTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							primaryProcedureToHour 		=	Integer.parseInt(t[0]);
							primaryProcedureToMin 		= 	Integer.parseInt(t[1]); %>
							$("select[name='primaryProcedureToHour'] option[value='<%=primaryProcedureToHour%>']").attr("selected", true);
							$("select[name='primaryProcedureToMin'] option[value='<%=primaryProcedureToMin%>']").attr("selected", true);
			<%			}
					}
					int additionalProcedureFromHour		= 	0;
					int additionalProcedureFromMin 		=	0;
					int additionalProcedureToHour 		= 	0;
					int additionalProcedureToMin		=	0;	
					if(form.getAdditionalProcedureStartTime() != null && !form.getAdditionalProcedureStartTime().equals("")) {			   
						String time 			=  sdf1.format(form.getAdditionalProcedureStartTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							additionalProcedureFromHour = 	Integer.parseInt(t[0]);
							additionalProcedureFromMin 	= 	Integer.parseInt(t[1]); %>
							$("select[name='additionalProcedureFromHour'] option[value='<%=additionalProcedureFromHour%>']").attr("selected", true);
							$("select[name='additionalProcedureFromMin'] option[value='<%=additionalProcedureFromMin%>']").attr("selected", true);
			<%			}
					} if(form.getAdditionalProcedureEndTime() != null && !form.getAdditionalProcedureEndTime().equals("")) {			   
						String time 			=  	sdf1.format(form.getAdditionalProcedureEndTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							additionalProcedureToHour 	=	Integer.parseInt(t[0]);
							additionalProcedureToMin 	= 	Integer.parseInt(t[1]); %>
							$("select[name='additionalProcedureToHour'] option[value='<%=additionalProcedureToHour%>']").attr("selected", true);
							$("select[name='additionalProcedureToMin'] option[value='<%=additionalProcedureToMin%>']").attr("selected", true);
			<%			}
					}
					int otCleanupFromHour		= 	0;
					int otCleanupFromMin 		=	0;
					int otCleanupToHour 		= 	0;
					int otCleanupToMin			=	0;	
					if(form.getOtCleanupStartTime() != null && !form.getOtCleanupStartTime().equals("")) {			   
						String time 			=  sdf1.format(form.getOtCleanupStartTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							otCleanupFromHour 	= 	Integer.parseInt(t[0]);
							otCleanupFromMin 	= 	Integer.parseInt(t[1]); %>
							$("select[name='otCleanupFromHour'] option[value='<%=otCleanupFromHour%>']").attr("selected", true);
							$("select[name='otCleanupFromMin'] option[value='<%=otCleanupFromMin%>']").attr("selected", true);
			<%			}
					} if(form.getOtCleanupEndTime() != null && !form.getOtCleanupEndTime().equals("")) {			   
						String time 			=  	sdf1.format(form.getOtCleanupEndTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							otCleanupToHour 	=	Integer.parseInt(t[0]);
							otCleanupToMin 		= 	Integer.parseInt(t[1]); %>
							$("select[name='otCleanupToHour'] option[value='<%=otCleanupToHour%>']").attr("selected", true);
							$("select[name='otCleanupToMin'] option[value='<%=otCleanupToMin%>']").attr("selected", true);
			<%			}
					} if(form.getEquipmentDetailsTbl() != null) { 	%>
						$("select[name='equipment'] option[value='<%=form.getEquipmentDetailsTbl().getEquipmentId()%>']").attr("selected", true);
			<%		}				
					int equipmentFromHour		= 	0;
					int equipmentFromMin 		=	0;
					int equipmentToHour 		= 	0;
					int equipmentToMin			=	0;	
					if(form.getEquipmentStartTime() != null && !form.getEquipmentStartTime().equals("")) {			   
						String time 			=  sdf1.format(form.getEquipmentStartTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							equipmentFromHour 	= 	Integer.parseInt(t[0]);
							equipmentFromMin 	= 	Integer.parseInt(t[1]); %>
							$("select[name='equipmentFromHour'] option[value='<%=equipmentFromHour%>']").attr("selected", true);
							$("select[name='equipmentFromMin'] option[value='<%=equipmentFromMin%>']").attr("selected", true);
			<%			}
					} if(form.getEquipmentEndTime() != null && !form.getEquipmentEndTime().equals("")) {			   
						String time 			=  	sdf1.format(form.getEquipmentEndTime());
						if(!time.equals("") && time != null) {
							String t[] 			= 	time.split(":");
							equipmentToHour 	=	Integer.parseInt(t[0]);
							equipmentToMin 		= 	Integer.parseInt(t[1]); %>
							$("select[name='equipmentToHour'] option[value='<%=equipmentToHour%>']").attr("selected", true);
							$("select[name='equipmentToMin'] option[value='<%=equipmentToMin%>']").attr("selected", true);
			<%			}
					} if(form.isIsPreProcedureCount()) {	%>
						document.getElementById("preProcedureCount1").click();	
			<%		} else {		%>
						document.getElementById("preProcedureCount2").click();	
			<%		} if(form.isIsPostProcedureCount()) {	%>
						document.getElementById("postProcedureCount1").click();	
			<%		} else {		%>
						document.getElementById("postProcedureCount2").click();	
			<%		} if(!form.isIsCountDone()) {	%>
						document.getElementById("countDone1").click();
			<%		} else {		%>
						document.getElementById("countDone2").click();
			<%			if(form.isIsSentToLab()) {	%>			
							document.getElementById("sentToLab1").click();	
			<%			} else {	%>
							document.getElementById("sentToLab2").click();	
			<%			} if(form.isIsSoiled()) {	%>			
							document.getElementById("soiled1").click();	
			<%			} else {	%>
							document.getElementById("soiled2").click();	
			<%			} if(form.isIsOthers()) {	%>			
							document.getElementById("others1").click();
			<%				if(form.getOthersComments() != null ) {	%>	
								document.getElementById("othersComments").value	=	'<%=form.getOthersComments()%>';
			<%				}				
						} else {	%>
							document.getElementById("others2").click();	
			<%			}
					} if(form.getComments() != null ) {	%>
						document.getElementById("comments").value			=	'<%=form.getComments()%>';
			<%		} if(form.getMasterTransferTbl() != null) { 	%>
						$("select[name='transfer'] option[value='<%=form.getMasterTransferTbl().getTransferId()%>']").attr("selected", true);
			<%		}
				} 
				if(request.getAttribute("formBean") != null && request.getAttribute("intraOPCheckListBean") != null) {
					form 					=	(NursingIntraOpTbl) request.getAttribute("formBean"); 	%>
					document.getElementById("nursingIntraOpId").value		=	'<%=form.getNursingIntraOp()%>';
					document.getElementById("patientId").value				=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("episodeId").value				=	'<%=form.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById("otId").value					=	'<%=form.getOtPoaTbl().getOtId()%>';
			<%	}
				ArrayList preOpDiagList		=	new ArrayList();
				if(request.getAttribute("preOpDiagList") != null) {
					preOpDiagList 			=	(ArrayList)request.getAttribute("preOpDiagList");
				}	%>
			}
			
			$(document).ready(function () {
				$('#saveForm').validationEngine();
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Nursing Intra Operative Task',
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} 	%>	
				loadValues();
			});
			
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Nursing Intra Operative Task</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="nursingIntraOPTaskAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="23%" align="right">Patient Id <span class="mandatory">*</span></td>
							<td width="30%"><input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" readOnly />
								<a href="javascript:PopupCenter('patientOTPOASFS.jsp','111',835,650,'search');">
									<img border="0" src="images/icon_sfs.gif" class="icon">
								</a>
								<input type="submit" id="fetch" name="fetch" value="Fetch ..." onClick="removeSaveValidations();set('fetchNursingIntraOPTask');"/>
							</td>
							<td width="19%" align="right">Episode Id <span class="mandatory">*</span></td>
							<td width="28%"><input type="text" class="input_field_medium validate[required]" id="episodeId" name="episodeId" readOnly />&nbsp;</td>
						</tr>
						<tr>
							<td align="right">OT Id <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required]" id="otId" name="otId" readOnly />&nbsp;</td>
							<td align="right">Primary Procedure <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_large validate[required]" id="primaryProcedure" name="primaryProcedure" readOnly /></td>
						</tr>
						<tr>
							<th align="right" colspan="5">
								<input type="submit" id="display" name="display" value="Display" onclick="removeSaveValidations();set('displayNursingIntraOPTask');" />
								<input type="reset" name="reset" id="reset" value="Reset" onclick="$('#saveForm').validationEngine('hide');" >
							</th>
						</tr>
						<tr>
							<td align="right">Additional Procedure</td>
							<td>
								<select id="actprob" name="actprob" class="input_field_ldropdown" multiple="multiple" size="6" onchange="getActiveProblems()">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getServiceListForOT();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										long id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Long.parseLong(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(listOfAddtionalProcs.contains(listOfIds.get(i).toString())) {		%>
													<option value="<%=id%>" selected="selected" ><%=desc%></option>
				<%								} else {	%>
													<option value="<%=id%>" > <%=desc%></option>
				<%								}  					 
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select><br>
								[ctrl to select multiple Options] <input type="hidden" id="activeProblems" name="activeProblems" value=""/>
							</td>
							<td align="right">Pre OP Diagnosis</td>
							<td>
								<script id="xmlDataIsland" type="xml/data">
									<companies>
				<%			 			try {
											Iterator it						=	preOpDiagList.iterator();
											while(it.hasNext()) {
												NursingIntraOpTbl ai		=	(NursingIntraOpTbl)it.next();	%>
												<company>
													<ICDCode><%=ai.getIcdCodeShortDesc()%></ICDCode>
													<Description><%=ai.getIcdCodeDesc()%></Description>
												</company>
				<%							}
										} catch (Exception e) {
											e.printStackTrace();
										}	%>
									</companies>
								</script>
								<script type="text/javascript">
									//	create ActiveWidgets data model - XML-based table
										var table = new AW.XML.Table;
									//  get reference to the xml data island node
										var xmlNode = document.getElementById("xmlDataIsland");
									// extract xml string
										var xmlString = xmlNode.innerHTML;
									//	assign xml data
										table.setXML(xmlString);
									//	define column labels
									var columns = ["ICD Code","Description"];
									//	create ActiveWidgets Grid javascript object
									var obj = new AW.UI.Grid;
									//	assign unique id for the grid element
									obj.setId("myGrid");
									obj.setStyle("width","70%");
									obj.setColumnWidth([70,150]);
									obj.setSize(225,80);
									//	obj.setStyle("height","100%");
									//	set number of columns, rows
									obj.setColumnCount(2);
									obj.setRowCount(<%=preOpDiagList.size()%>);
									//	provide column labels
									obj.setHeaderText(columns);
									//	define data formats
									var str = new AW.Formats.String;
									var num = new AW.Formats.Number;
									//	set data formats
									obj.setCellFormat([str,str]);
									//	provide external model as a grid data source
									obj.setCellModel(table);
									//	write grid html to the page
									document.write(obj);
									obj.onCellClicked = function(event, col, row){setValue((this.getCellText(0, row)))};
								</script>
							</td>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Operation Details</legend></fieldset></td>
						</tr>
						<tr>
							<td align="right">Primary Surgeon</td>
							<td><input type="text" id="primarySurgeon" name="primarySurgeon" class="input_field_medium" readOnly /></td>
							<td align="right">Assistant Surgeon</td>
							<td>
								<select id="assistantSurgeon" name="assistantSurgeon" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getEmpListByEmpType("Gen%Sur");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										long id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Long.parseLong(listOfIds.get(i).toString());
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
							<td align="right">Anesthetist</td>
							<td><input type="text" id="anesthetist" name="anesthetist" class="input_field_medium" readOnly /></td>
							<td align="right">Assistant Anesthetist</td>
							<td>
								<select id="assistantAnesthetist" name="assistantAnesthetist" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getEmpListByEmpType("Anes");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										long id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Long.parseLong(listOfIds.get(i).toString());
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
							<td align="right">Scrub Nurse</td>
							<td><input type="text" id="scrubNurse" name="scrubNurse" class="input_field_medium" readOnly /></td>
							<td align="right">Circulatory Nurse</td>
							<td>
								<select id="circulatoryNurse" name="circulatoryNurse" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getEmpListByEmpType("OT Incharge Nurse");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										long id				=	0;  
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Long.parseLong(listOfIds.get(i).toString());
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
							<td align="right">Technician</td>
							<td colspan="3"><input type="text" id="technician" name="technician" class="input_field_medium" readOnly /></td>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Time Notations</legend></fieldset></td>
						</tr>
						<tr>
							<td align="right">OT Setup Start date</td>
							<td><input type="text" id="otSetupStartDate1" name="otSetupStartDate1" class="input_field_medium" value="<%=util.convertDateFormat1(util.getCurrentDate(),"yyyy-mm-dd","dd/mm/yyyy")%>" readOnly /></td>
							<td align="right">OT Setup End date</td>
							<td><input type="text" id="otSetupEndDate1" name="otSetupEndDate1" class="input_field_medium" value="<%=util.convertDateFormat1(util.getCurrentDate(),"yyyy-mm-dd","dd/mm/yyyy")%>" readOnly /></td>
						</tr>
						<tr>
							<td align="right">Anesthesia Start date</td>
							<td><input type="text" id="anesStartDate" name="anesStartDate" class="input_field_medium" value="<%=util.convertDateFormat1(util.getCurrentDate(),"yyyy-mm-dd","dd/mm/yyyy")%>" readOnly /></td>
							<td align="right">Anesthesia End date</td>
							<td><input type="text" id="anesEndDate" name="anesEndDate" class="input_field_medium" value="<%=util.convertDateFormat1(util.getCurrentDate(),"yyyy-mm-dd","dd/mm/yyyy")%>" readOnly /></td>
						</tr>
					<% 	String s1		=	"";		%>	
						<tr>
							<td align="right">OT Setup Start Time</td>
							<td>
								<select id="otSetupFromHour" name="otSetupFromHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>				
								</select>&nbsp;(hh)&nbsp;
								<select id="otSetupFromMin" name="otSetupFromMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { %>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>
								</select>&nbsp; (mm)
							</td>
							<td align="right">OT Setup End Time</td>
							<td>
								<select id="otSetupToHour" name="otSetupToHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>
								</select>&nbsp;(hh)&nbsp;
								<select id="otSetupToMin" name="otSetupToMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { 	%>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>				
								</select>&nbsp; (mm)
							</td>
						</tr>
						<tr>
							<td align="right">OT Start Time</td>
							<td>
								<select id="otFromHour" name="otFromHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>				
								</select>&nbsp;(hh)&nbsp;
								<select id="otFromMin" name="otFromMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { %>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>
								</select>&nbsp; (mm)
							</td>
							<td align="right">OT End Time</td>
							<td>
								<select id="otToHour" name="otToHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>
								</select>&nbsp;(hh)&nbsp;
								<select id="otToMin" name="otToMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { 	%>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>				
								</select>&nbsp; (mm)
							</td>
						</tr>
						<tr>
							<td align="right">Anesthesia Start Time</td>
							<td>
								<select id="anesthesiaFromHour" name="anesthesiaFromHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>				
								</select>&nbsp;(hh)&nbsp;
								<select id="anesthesiaFromMin" name="anesthesiaFromMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { %>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>
								</select>&nbsp; (mm)
							</td>
							<td align="right">Anesthesia End Time</td>
							<td>
								<select id="anesthesiaToHour" name="anesthesiaToHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>
								</select>&nbsp;(hh)&nbsp;
								<select id="anesthesiaToMin" name="anesthesiaToMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { 	%>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>				
								</select>&nbsp; (mm)
							</td>
						</tr>
						<tr>
							<td align="right">Surgeory Start Time</td>
							<td>
								<select id="surgeoryFromHour" name="surgeoryFromHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>				
								</select>&nbsp;(hh)&nbsp;
								<select id="surgeoryFromMin" name="surgeoryFromMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { %>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>
								</select>&nbsp; (mm)
							</td>
							<td align="right">Surgeory End Time</td>
							<td>
								<select id="surgeoryToHour" name="surgeoryToHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>
								</select>&nbsp;(hh)&nbsp;
								<select id="surgeoryToMin" name="surgeoryToMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { 	%>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>				
								</select>&nbsp; (mm)
							</td>
						</tr>
						<tr>
							<td align="right">Primary Procedure Start Time</td>
							<td>
								<select id="primaryProcedureFromHour" name="primaryProcedureFromHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>				
								</select>&nbsp;(hh)&nbsp;
								<select id="primaryProcedureFromMin" name="primaryProcedureFromMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { %>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>
								</select>&nbsp; (mm)
							</td>
							<td align="right">Primary Procedure End Time</td>
							<td>
								<select id="primaryProcedureToHour" name="primaryProcedureToHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>
								</select>&nbsp;(hh)&nbsp;
								<select id="primaryProcedureToMin" name="primaryProcedureToMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { 	%>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>				
								</select>&nbsp; (mm)
							</td>
						</tr>
						<tr>
							<td align="right">Additional Procedure Start Time</td>
							<td>
								<select id="additionalProcedureFromHour" name="additionalProcedureFromHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>				
								</select>&nbsp;(hh)&nbsp;
								<select id="additionalProcedureFromMin" name="additionalProcedureFromMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { %>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>
								</select>&nbsp; (mm)
							</td>
							<td align="right">Additional Procedure End Time</td>
							<td>
								<select id="additionalProcedureToHour" name="additionalProcedureToHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>
								</select>&nbsp;(hh)&nbsp;
								<select id="additionalProcedureToMin" name="additionalProcedureToMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { 	%>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>				
								</select>&nbsp; (mm)
							</td>
						</tr>
						<tr>
							<td align="right">OT Cleanup Start Time</td>
							<td>
								<select id="otCleanupFromHour" name="otCleanupFromHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>				
								</select>&nbsp;(hh)&nbsp;
								<select id="otCleanupFromMin" name="otCleanupFromMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { %>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>
								</select>&nbsp; (mm)
							</td>
							<td align="right">OT Cleanup End Time</td>
							<td>
								<select id="otCleanupToHour" name="otCleanupToHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>
								</select>&nbsp;(hh)&nbsp;
								<select id="otCleanupToMin" name="otCleanupToMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { 	%>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>				
								</select>&nbsp; (mm)
							</td>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Equipment Details</legend></fieldset></td>
						</tr>
						<tr>
							<td align="right">Equipment</td>
							<td>
								<select id="equipment" name="equipment" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getEquipmentDetailsList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										String id			=	""; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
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
							<td align="right">Equipment Start Time</td>
							<td>
								<select id="equipmentFromHour" name="equipmentFromHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>				
								</select>&nbsp;(hh)&nbsp;
								<select id="equipmentFromMin" name="equipmentFromMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { %>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>
								</select>&nbsp; (mm)
							</td>
							<td align="right">Equipment End Time</td>
							<td>
								<select id="equipmentToHour" name="equipmentToHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>
								</select>&nbsp;(hh)&nbsp;
								<select id="equipmentToMin" name="equipmentToMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { 	%>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>				
								</select>&nbsp; (mm)
							</td>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Counts</legend></fieldset></td>
						</tr>
						<tr>
							<td align="right">Pre Procedure Count</td>
							<td>
								<input type="radio" name="preProcedureCount" id="preProcedureCount1" value="true" > Yes
								<input type="radio" name="preProcedureCount" id="preProcedureCount2" value="false" checked="true"> No
							</td> 
							<td align="right">Post Procedure Count</td>
							<td>
								<input type="radio" name="postProcedureCount" id="postProcedureCount1" value="true" > Yes
								<input type="radio" name="postProcedureCount" id="postProcedureCount2" value="false" checked="true"> No
							</td> 
						</tr>
						<tr>
							<td align="right">Count Done</td>
							<td colspan="3">
								<input type="radio" name="countDone" id="countDone1" value="false" checked="true" onclick="getCountDoneValues(this.value)"> Correct
								<input type="radio" name="countDone" id="countDone2" value="true" onclick="getCountDoneValues(this.value)"> InCorrect
							</td> 
						</tr>
						<tr id="countVal1" style="display:none;">
							<td align="right">Sent to Lab</td>
							<td>
								<input type="radio" name="sentToLab" id="sentToLab1" value="true" > Yes
								<input type="radio" name="sentToLab" id="sentToLab2" value="false" checked="true"> No
							</td> 
							<td align="right">Soiled</td>
							<td>
								<input type="radio" name="soiled" id="soiled1" value="true" > Yes
								<input type="radio" name="soiled" id="soiled2" value="false" checked="true"> No
							</td> 
						</tr>
						<tr id="countVal2" style="display:none;">
							<td align="right">Others</td>
							<td>
								<input type="radio" name="others" id="others1" value="true" onclick="getOthersComments(this.value)"> Yes
								<input type="radio" name="others" id="others2" value="false" checked="true" onclick="getOthersComments(this.value)"> No
							</td>
							<td align="right" id="othersComments1" style="display:none;">Others Comments</td>
							<td id="othersComments2" style="display:none;"><textarea id="othersComments" name="othersComments" style="border: outset;overflow:auto;" class="input_field_color" cols="20" rows="3"></textarea></td>
						</tr>
						<tr>
							<td align="right">Comments</td>
							<td colspan="3"><textarea id="comments" name="comments" style="border: outset;overflow:auto;" class="input_field_color" cols="20" rows="3"></textarea></td>
						</tr>
						<tr>
							<td align="right">Transfer</td>
							<td>
								<select id="transfer" name="transfer" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getPatientTransferList();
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
							<th align="right" colspan="5">
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="addSaveValidations();set('updateNursingIntraOPTask')" />
										<input type="button" name="reset" id="reset" value="Reset" onclick="loadValues();$('#saveForm').validationEngine('hide');" >
				<%					}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="addSaveValidations();set('saveNursingIntraOPTask')" />
									<input type="reset" name="reset" id="reset" value="Reset" onclick="$('#saveForm').validationEngine('hide');" >
				<% 				}  			%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="procedureId" name="procedureId"/>
								<input type="hidden" id="anesthetistId" name="anesthetistId"/>
								<input type="hidden" id="surgeonId" name="surgeonId"/>
								<input type="hidden" id="nurseId" name="nurseId"/>
								<input type="hidden" id="technicianId" name="technicianId"/>
								<input type="hidden" id="nursingIntraOpId" name="nursingIntraOpId"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>