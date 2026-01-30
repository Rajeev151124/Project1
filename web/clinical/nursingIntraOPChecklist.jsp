<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.IntraOpCheckListTbl" %>
<%@ page import="com.cgsl.neura.bean.OtPoaTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.IntraOpCheckListTbl" scope="page" />
<jsp:useBean id="poaForm" class="com.cgsl.neura.bean.OtPoaTbl" scope="page" />
	<head>
		<title>..:: Neura - Nursing IntraOP CheckList::..</title>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.saveForm.dispatch.value					=	target;
			}
			
			// Patient SFS
			function GetValueFromChild(id,firstName,episodeId,episodeType,episodeDate,Status,gender,DOB) {
				document.getElementById("patientId").value			=	id;
				document.getElementById("episodeId").value			=	episodeId;
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
			function removeSaveValidations() {
				$('#episodeId').removeClass('validate[required]');
				$('#otId').removeClass('validate[required]');
				$('#surgeon').removeClass('validate[required]');
				$('#anesthetist').removeClass('validate[required]');
				$('#technician').removeClass('validate[required]');
				$('#nurse').removeClass('validate[required]');
				$('#procedureDate').removeClass('validate[required]');
			}
			
			function addSaveValidations() {
				var formStatus = $('#saveForm').validationEngine('validate');
				if(formStatus) {
					$('#episodeId').addClass('validate[required]');
					$('#otId').addClass('validate[required]');
					$('#surgeon').addClass('validate[required]');
					$('#anesthetist').addClass('validate[required]');
					$('#technician').addClass('validate[required]');
					$('#nurse').addClass('validate[required]');
					$('#procedureDate').addClass('validate[required]');
				}
			}
			
			function loadValues() {
		<%		if(request.getAttribute("poaBean") != null) {
					poaForm 			=	(OtPoaTbl) request.getAttribute("poaBean"); 	%>
					document.getElementById("otId").value					=	'<%=poaForm.getOtId()%>';
					document.getElementById("episodeId").value				=	'<%=poaForm.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById("procedureId").value			=	'<%=poaForm.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()%>';
					document.getElementById("procedureDate").value			=	'<%=util.convertDateFormat(poaForm.getOperationDate())%>';
					document.getElementById("anesthetistId").value			=	'<%=poaForm.getEmpDetailsTblByAnesthetistId().getEmployeeId()%>';
					document.getElementById("anesthetist").value			=	'<%=poaForm.getEmpDetailsTblByAnesthetistId().getFirstName()%>';
					document.getElementById("surgeonId").value				=	'<%=poaForm.getEmpDetailsTblBySurgeonId().getEmployeeId()%>';
					document.getElementById("surgeon").value				=	'<%=poaForm.getEmpDetailsTblBySurgeonId().getFirstName()%>';
					document.getElementById("nurseId").value				=	'<%=poaForm.getEmpDetailsTblByNurseId().getEmployeeId()%>';
					document.getElementById("nurse").value					=	'<%=poaForm.getEmpDetailsTblByNurseId().getFirstName()%>';
					document.getElementById("technicianId").value			=	'<%=poaForm.getEmpDetailsTblByTechnicianId().getEmployeeId()%>';
					document.getElementById("technician").value				=	'<%=poaForm.getEmpDetailsTblByTechnicianId().getFirstName()%>';
		<%			SimpleDateFormat sdf1 	= 	new SimpleDateFormat("HH:mm:ss");
					int frmHrs 				= 	0;
					int frmMins 			=	0;
					int toHrs 				= 	0;
					int toMins				=	0;	
					if(poaForm.getStartTime() != null && !poaForm.getStartTime().equals("")) {
						String time 		=  poaForm.getStartTime();
						if(!time.equals("") && time != null) {
							String t[] 		= 	time.split(":");
							
							frmHrs 			= 	Integer.parseInt(t[0]);
							frmMins 		= 	Integer.parseInt(t[1]); %>
							$("select[name='fromHour'] option[value='<%=frmHrs%>']").attr("selected", true);
							$("select[name='fromMin'] option[value='<%=frmMins%>']").attr("selected", true);
		<%				}
					} if(poaForm.getEndTime() != null && !poaForm.getEndTime().equals("")) {
						String time 		=  	poaForm.getEndTime();
						if(!time.equals("") && time != null) {
							String t[] 		= 	time.split(":");
							
							toHrs 			=	Integer.parseInt(t[0]);
							toMins 			= 	Integer.parseInt(t[1]); %>
							$("select[name='toHour'] option[value='<%=toHrs%>']").attr("selected", true);
							$("select[name='toMin'] option[value='<%=toMins%>']").attr("selected", true);
		<%				}
					}
				} if(request.getAttribute("formBean") != null && request.getAttribute("poaBean") == null) {
					form 						=	(IntraOpCheckListTbl) request.getAttribute("formBean"); %>
					document.getElementById("intraOpCheckListId").value		=	'<%=form.getIntraOpCheckListId()%>';
					document.getElementById("patientId").value				=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("episodeId").value				=	'<%=form.getEpisodeDetailsTbl().getEpisodeId()%>';
		<%			if(form.getOtPoaTbl() != null) {							%>
						document.getElementById("otId").value				=	'<%=form.getOtPoaTbl().getOtId()%>';
		<%			} if(form.getMasterMaterialServiceHeaderTbl() != null) {	%>
						document.getElementById("procedureId").value		=	'<%=form.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()%>';
		<%			} if(form.getOperationDate() != null) {						%>
						document.getElementById("procedureDate").value		=	'<%=util.convertDateFormat(form.getOperationDate())%>';
		<%			} if(form.getEmpDetailsTblByAnesthetistId() != null) {		%>
						document.getElementById("anesthetistId").value		=	'<%=form.getEmpDetailsTblByAnesthetistId().getEmployeeId()%>';
						document.getElementById("anesthetist").value		=	'<%=form.getEmpDetailsTblByAnesthetistId().getFirstName()%>';
		<%			} if(form.getEmpDetailsTblBySurgeonId() != null) {			%>
						document.getElementById("surgeonId").value			=	'<%=form.getEmpDetailsTblBySurgeonId().getEmployeeId()%>';
						document.getElementById("surgeon").value			=	'<%=form.getEmpDetailsTblBySurgeonId().getFirstName()%>';
		<%			} if(form.getEmpDetailsTblBySurgeonId() != null) {			%>
						document.getElementById("nurseId").value			=	'<%=form.getEmpDetailsTblByNurseId().getEmployeeId()%>';
						document.getElementById("nurse").value				=	'<%=form.getEmpDetailsTblByNurseId().getFirstName()%>';
		<%			} if(form.getEmpDetailsTblBySurgeonId() != null) {			%>
						document.getElementById("technicianId").value		=	'<%=form.getEmpDetailsTblByTechnicianId().getEmployeeId()%>';
						document.getElementById("technician").value			=	'<%=form.getEmpDetailsTblByTechnicianId().getFirstName()%>';
		<%			} if(form.isIsIdBandOn()) {					%>
						document.getElementById("idBandon").click();
		<%			} if(form.isIsAllergyBandOn()) {			%>
						document.getElementById("allergyBandon").click();
		<%			} if(form.isIsBloodArranged()) {			%>
						document.getElementById("bloodArranged").click();
		<%			} if(form.isIsConsentTaken()) {				%>
						document.getElementById("consentTaken").click();
		<%			} if(form.isIsBowelWashGiven()) {			%>
						document.getElementById("bowelWashGiven").click();
		<%			} if(form.isIsInvestigationDone()) {		%>
						document.getElementById("investigationDone").click();
		<%			} if(form.isIsNpo()) {						%>
						document.getElementById("npo").click();
		<%			} if(form.isIsPacDone()) {					%>
						document.getElementById("pacDone").click();	
		<%			} if(form.isIsPartPreparationDone()) {		%>
						document.getElementById("partPreparationDone").click();	
		<%			} if(form.isIsMedicalClearanceObtained()) {	%>
						document.getElementById("medicalClearenceObtained").click();
		<%			} if(form.isIsPreOpMedicationGiven()) {		%>
						document.getElementById("preOPMedicationGiven").click();
		<%			} if(form.isIsSiteMarkingDone()) {			%>
						document.getElementById("siteMarkingDone").click();
		<%			} if(form.isIsValuableRemoved()) {			%>
						document.getElementById("valublesRemoved").click();	
		<%			}
					SimpleDateFormat sdf1 	= 	new SimpleDateFormat("HH:mm:ss");
					int frmHrs 				= 	0;
					int frmMins 			=	0;
					int toHrs 				= 	0;
					int toMins				=	0;	
					if(form.getOperationStartTime() != null && !form.getOperationStartTime().equals("")) {
						String time 		=  sdf1.format(form.getOperationStartTime());
						if(!time.equals("") && time != null) {
							String t[] 		= 	time.split(":");
							
							frmHrs 			= 	Integer.parseInt(t[0]);
							frmMins 		= 	Integer.parseInt(t[1]); %>
							$("select[name='fromHour'] option[value='<%=frmHrs%>']").attr("selected", true);
							$("select[name='fromMin'] option[value='<%=frmMins%>']").attr("selected", true);
			<%			}
					} if(form.getOperationEndTime() != null && !form.getOperationEndTime().equals("")) {
						String time 		=  	sdf1.format(form.getOperationEndTime());
						if(!time.equals("") && time != null) {
							String t[] 		= 	time.split(":");
							
							toHrs 			=	Integer.parseInt(t[0]);
							toMins 			= 	Integer.parseInt(t[1]); %>
							$("select[name='toHour'] option[value='<%=toHrs%>']").attr("selected", true);
							$("select[name='toMin'] option[value='<%=toMins%>']").attr("selected", true);
			<%			}
					}	
				} if(request.getAttribute("formBean") != null && request.getAttribute("poaBean") != null) {
					form 					=	(IntraOpCheckListTbl) request.getAttribute("formBean"); 	%>
					document.getElementById("intraOpCheckListId").value		=	'<%=form.getIntraOpCheckListId()%>';
					document.getElementById("patientId").value				=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
		<%		} 	%>			
			}
			
			$(document).ready(function () {
				$('#saveForm').validationEngine();
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Nursing IntraOP CheckList', 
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
				   <h3>Nursing IntraOP CheckList</h3>
				</div>
				<form id="saveForm" name="saveForm" action="nursingIntraOPChecklistAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="23%" align="right">Patient Id <span class="mandatory">*</span></td>
							<td width="30%"><input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" readOnly />
								<a href="javascript:PopupCenter('patientOTSFS.jsp','111',835,650,'search');">
									<img border="0" src="images/icon_sfs.gif" class="icon">
								</a>
								<input type="submit" id="fetch" name="fetch" value="Fetch ..." onClick="removeSaveValidations();set('fetchNursingIntraOPCheckList');"/>
							</td>
							<td width="19%" align="right">Episode Id <span class="mandatory">*</span></td>
							<td width="28%"><input type="text" class="input_field_medium validate[required]" id="episodeId" name="episodeId" readOnly />&nbsp;</td>
						</tr>
						<tr>
							<th align="right" colspan="5">
								<input type="submit" id="display" name="display" value="Display" onclick="removeSaveValidations();set('displayNursingIntraOPCheckList');" />
								<input type="reset" name="reset" id="reset" value="Reset" onclick="$('#saveForm').validationEngine('hide');" >
							</th>
						</tr>
						<tr>
							<!--<td align="right">Procedure <span class="mandatory">*</span></td>
							<td><input class="input_field_medium validate[required]" id="procedure" name="procedure" readOnly />&nbsp;</td>-->
							<td align="right">OT Id <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required]" id="otId" name="otId" readOnly /></td>
							<td align="right">Operation Date <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required]" id="procedureDate" name="procedureDate" readOnly /></td>
						</tr>
						<tr>
							<td align="right">Surgeon <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required]" id="surgeon" name="surgeon" readOnly /></td>
							<td align="right">Anesthetist <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required]" id="anesthetist" name="anesthetist" readOnly /></td>
						</tr>
						<tr>
							<td align="right">Technician <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required]" id="technician" name="technician" readOnly /></td>
							<td align="right">Nurse <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required]" id="nurse" name="nurse" readOnly /></td>
						</tr>
						<tr><td colspan="4">&nbsp;</td></tr>
						<tr>
					<% 		String s1		=	"";
							String s2		=	"";		%>
							<td align="right" colspan="2"> Operation Start Time</td>
							<td colspan="2">
								<select id="fromHour" name="fromHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>
										<option value="<%=s1%>"><%=s1%></option>
					<%				} %>
								</select>&nbsp;(hh)&nbsp;
								<select id="fromMin" name="fromMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { %>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} %>
								</select>&nbsp; (mm)
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">Operation End Time</td>
							<td colspan="2">
								<select id="toHour" name="toHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s2	=	new Integer(hh).toString();		%>
										<option value="<%=s2%>"><%=s2%></option>
					<%				} %>		
									
								</select>&nbsp;(hh)&nbsp;
								<select id="toMin" name="toMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { 	%>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} %>
								</select>&nbsp; (mm)
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">ID BandOn</td>
							<td colspan="2"><input type="checkbox" id="idBandon" name="idBandon"/></td>
						</tr>
						<tr>
							<td align="right" colspan="2">Allergy BandOn</td>
							<td colspan="2"><input type="checkbox" id="allergyBandon" name="allergyBandon"/></td>
						</tr>
						<tr>
							<td align="right" colspan="2">Blood Arranged</td>
							<td colspan="2"><input type="checkbox" id="bloodArranged" name="bloodArranged"/></td>
						</tr>
						<tr>
							<td align="right" colspan="2">Consent Taken</td>
							<td colspan="2"><input type="checkbox" id="consentTaken" name="consentTaken"/></td>
						</tr>
						<tr>
							<td align="right" colspan="2">Enema/Bowel Wash Given</td>
							<td colspan="2"><input type="checkbox" id="bowelWashGiven" name="bowelWashGiven"/></td>
						</tr>
						<tr>
							<td align="right" colspan="2">Investigation Done</td>
							<td colspan="2"><input type="checkbox" id="investigationDone" name="investigationDone"/></td>
						</tr>
						<tr>
							<td align="right" colspan="2">NPO</td>
							<td colspan="2"><input type="checkbox" id="npo" name="npo"/></td>
						</tr>
						<tr>
							<td align="right" colspan="2">PAC Done</td>
							<td colspan="2"><input type="checkbox" id="pacDone" name="pacDone"/></td>
						</tr>
						<tr>
							<td align="right" colspan="2">Part Preparation Done</td>
							<td colspan="2"><input type="checkbox" id="partPreparationDone" name="partPreparationDone"/></td>
						</tr>
						<tr>
							<td align="right" colspan="2">Medical Clearance Obtained</td>
							<td colspan="2"><input type="checkbox" id="medicalClearenceObtained" name="medicalClearenceObtained"/></td>
						</tr>
						<tr>
							<td align="right" colspan="2">Pre OP Medication Given</td>
							<td colspan="2"><input type="checkbox" id="preOPMedicationGiven" name="preOPMedicationGiven"/></td>
						</tr>
						<tr>
							<td align="right" colspan="2">Site Marking Done</td>
							<td colspan="2"><input type="checkbox" id="siteMarkingDone" name="siteMarkingDone"/></td>
						</tr>
						<tr>
							<td align="right" colspan="2">Valubles/Belongings Removed</td>
							<td colspan="2"><input type="checkbox" id="valublesRemoved" name="valublesRemoved"/></td>
						</tr>
						<tr>
							<th align="right" colspan="5">
				<%				if(request.getAttribute("buttonText") != null) {
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="addSaveValidations();set('updateNursingIntraOPCheckList');" />
										<input type="button" name="reset" id="reset" value="Reset" onclick="loadValues();$('#saveForm').validationEngine('hide');" >
				<%					}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="addSaveValidations();set('saveNursingIntraOPCheckList')" />
									<input type="reset" name="reset" id="reset" value="Reset" onclick="$('#saveForm').validationEngine('hide');" >
				<% 				}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="intraOpCheckListId" name="intraOpCheckListId"/>
								<input type="hidden" id="procedureId" name="procedureId"/>
								<input type="hidden" id="anesthetistId" name="anesthetistId"/>
								<input type="hidden" id="surgeonId" name="surgeonId"/>
								<input type="hidden" id="nurseId" name="nurseId"/>
								<input type="hidden" id="technicianId" name="technicianId"/>
								<input type="hidden" id="processName" name="processName" value="Nursing Intra OP CheckList"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>