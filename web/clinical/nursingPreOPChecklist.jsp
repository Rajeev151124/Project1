<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.NursingPreOpTbl" %>
<%@ page import="com.cgsl.neura.bean.PreOpCheckListTbl" %>
<%@ page import="com.cgsl.neura.bean.PreAnesthesiaCheckupTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PreOpCheckListTbl" scope="page" />
<jsp:useBean id="preOpForm" class="com.cgsl.neura.bean.NursingPreOpTbl" scope="page" />
<jsp:useBean id="pacForm" class="com.cgsl.neura.bean.PreAnesthesiaCheckupTbl" scope="page" />
	<head>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.saveForm.dispatch.value					=	target;
			}
			
			// Patient SFS
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status,gender,DOB) {
				document.getElementById("patientId").value			=	id;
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
				$('#surgeon').removeClass('validate[required]');
				$('#anesthetist').removeClass('validate[required]');
				$('#technician').removeClass('validate[required]');
				$('#nurse').removeClass('validate[required]');
				$('#procedure').removeClass('validate[required]');
				$('#procedureDate').removeClass('validate[required]');
			}
			
			function addSaveValidations() {
				var formStatus = $('#saveForm').validationEngine('validate');
				if(formStatus) {
					$('#episodeId').addClass('validate[required]');
					$('#surgeon').addClass('validate[required]');
					$('#anesthetist').addClass('validate[required]');
					$('#technician').addClass('validate[required]');
					$('#nurse').addClass('validate[required]');
					$('#procedure').addClass('validate[required]');
					$('#procedureDate').addClass('validate[required]');
				}
			}		
			
			function loadValues() {
		<%		if(request.getAttribute("pacBean") != null) {
					pacForm 			=	(PreAnesthesiaCheckupTbl) request.getAttribute("pacBean"); 	%>
					document.getElementById("episodeId").value				=	'<%=pacForm.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById("procedureId").value			=	'<%=pacForm.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()%>';
					document.getElementById("procedure").value				=	'<%=pacForm.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()%>';
					document.getElementById("procedureDate").value			=	'<%=util.convertDateFormat(pacForm.getOperationDate())%>';
					document.getElementById("anesthetistId").value			=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblByAnesthetisticId().getEmployeeId()%>';
					document.getElementById("anesthetist").value			=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblByAnesthetisticId().getFirstName()%>';
					document.getElementById("surgeonId").value				=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblBySurgeonId().getEmployeeId()%>';
					document.getElementById("surgeon").value				=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblBySurgeonId().getFirstName()%>';
					document.getElementById("nurseId").value				=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblByNurseId().getEmployeeId()%>';
					document.getElementById("nurse").value					=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblByNurseId().getFirstName()%>';
					document.getElementById("technicianId").value			=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblByTechnicianId().getEmployeeId()%>';
					document.getElementById("technician").value				=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblByTechnicianId().getFirstName()%>';
		<%		} if(request.getAttribute("formBean") != null && request.getAttribute("pacBean") == null) {
					form 						=	(PreOpCheckListTbl) request.getAttribute("formBean"); %>
					document.getElementById("opCheckListId").value			=	'<%=form.getOpCheckListId()%>';
					document.getElementById("patientId").value				=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("episodeId").value				=	'<%=form.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById("procedureId").value			=	'<%=form.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()%>';
					document.getElementById("procedure").value				=	'<%=form.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()%>';
					document.getElementById("procedureDate").value			=	'<%=util.convertDateFormat(form.getOperationDate())%>';
					document.getElementById("anesthetistId").value			=	'<%=form.getEmpDetailsTblByAnesthetistId().getEmployeeId()%>';
					document.getElementById("anesthetist").value			=	'<%=form.getEmpDetailsTblByAnesthetistId().getFirstName()%>';
					document.getElementById("surgeonId").value				=	'<%=form.getEmpDetailsTblBySurgeonId().getEmployeeId()%>';
					document.getElementById("surgeon").value				=	'<%=form.getEmpDetailsTblBySurgeonId().getFirstName()%>';
					document.getElementById("nurseId").value				=	'<%=form.getEmpDetailsTblByNurseId().getEmployeeId()%>';
					document.getElementById("nurse").value					=	'<%=form.getEmpDetailsTblByNurseId().getFirstName()%>';
					document.getElementById("technicianId").value			=	'<%=form.getEmpDetailsTblByTechnicianId().getEmployeeId()%>';
					document.getElementById("technician").value				=	'<%=form.getEmpDetailsTblByTechnicianId().getFirstName()%>';
		<%			if(form.isIsIdBandOn()) {					%>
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
				} if(request.getAttribute("formBean") != null && request.getAttribute("pacBean") != null) {
					form 					=	(PreOpCheckListTbl) request.getAttribute("formBean"); 	%>
					document.getElementById("opCheckListId").value			=	'<%=form.getOpCheckListId()%>';
					document.getElementById("patientId").value				=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
					
		<%		} if(request.getAttribute("preOpBean") != null ) {
					preOpForm 				=	(NursingPreOpTbl) request.getAttribute("preOpBean"); %>
					document.getElementById("preOpId").value				=	'<%=preOpForm.getPreOpId()%>';
		<%		}	%>			
			}
			
			$(document).ready(function () {
				$('#saveForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Nursing PreOP CheckList', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} 	%>	
				loadValues();
			});
			
			function viewHistory(){
				var value=document.getElementById('opCheckListId').value;
				window.open('changeHistory.jsp?name=Nursing PreOp CheckList ID&id='+value,'127','width=500,height=300')
			}
			
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Nursing PreOP CheckList</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="nursingPreOPChecklistAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="23%" align="right">Patient Id <span class="mandatory">*</span></td>
							<td width="30%"><input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" readOnly />
								<a href="javascript:PopupCenter('patientOTSFS.jsp','111',835,650,'search');">
									<img border="0" src="images/icon_sfs.gif" class="icon">
								</a>
								<input type="submit" id="fetch" name="fetch" value="Fetch ..." onClick="removeSaveValidations();set('fetchNursingPreOPCheckList');"/>
							</td>
							<td width="19%" align="right">Episode Id <span class="mandatory">*</span></td>
							<td width="28%"><input type="text" class="input_field_medium validate[required]" id="episodeId" name="episodeId" readOnly />&nbsp;</td>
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
						<tr>
							<td align="right">Procedure <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required]" id="procedure" name="procedure" readOnly />&nbsp;</td>
							<td align="right">Procedure Date <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_large validate[required]" id="procedureDate" name="procedureDate" readOnly /></td>
						</tr>
						<tr><td colspan="4">&nbsp;</td></tr>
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
										<input type="submit" id="update" name="update" value="Update" onclick="addSaveValidations();set('updateNursingPreOPCheckList');" />
										<input type="button" name="reset" id="reset" value="Reset" onclick="loadValues();$('#saveForm').validationEngine('hide');" >
										<input type="button" value="View History" onClick="viewHistory()"/>
				<%					}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="addSaveValidations();set('saveNursingPreOPCheckList')" />
									<input type="reset" name="reset" id="reset" value="Reset" onclick="$('#saveForm').validationEngine('hide');" >
				<% 				}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="preOpId" name="preOpId"/>
								<input type="hidden" id="opCheckListId" name="opCheckListId"/>
								<input type="hidden" id="procedureId" name="procedureId"/>
								<input type="hidden" id="anesthetistId" name="anesthetistId"/>
								<input type="hidden" id="surgeonId" name="surgeonId"/>
								<input type="hidden" id="nurseId" name="nurseId"/>
								<input type="hidden" id="technicianId" name="technicianId"/>
								<input type="hidden" id="processName" name="processName" value="Nursing PreOp CheckList"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>