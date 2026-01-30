<%@ page import="com.cgsl.neura.bean.AssignClinicalIconsTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="java.util.Iterator"%>
<%
	Utility util = Utility.getInstance();
	
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		
%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.AssignAttributeToNotesTbl" scope="page" />
<jsp:useBean id="role" class="com.cgsl.neura.bean.RoleAssignmentHeaderTbl" scope="page" />	
	<head>
	<style>
     .pointerEvents{
			pointer-events:none !important;
			}
</style>

		<script>
		
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
		 	    }, 3000);
				document.saveForm.dispatch.value				=	target;
				
			}
			
			function removeAssignValidations() {
				$('#clinicalNotes').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#clinicalNotes').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#attrId').removeClass('validate[required]');
				$('#clinicalNotes').removeClass('validate[required]');
			}
			
			function loadValues(){
			<%	if(request.getAttribute("RoleItmes")!=null){
						ArrayList al=null;
						al=(ArrayList)request.getAttribute("RoleItmes");
						AssignClinicalIconsTbl acit = null;
						Iterator listIt = al.iterator();
						while(listIt.hasNext()){
							acit = (AssignClinicalIconsTbl)listIt.next();
							if(acit.getAssignIconId()!=null){%>
								document.getElementById('assignIconId').value='<%=acit.getAssignIconId()%>';
							<%}
							if(acit.getMasterDivisionTbl()!=null && acit.getMasterDivisionTbl().getDivisionId()!=null){%>
								$("select[name='attrId'] option[value='<%=acit.getMasterDivisionTbl().getDivisionId()%>']").attr("selected", true);
							<%}
							if(acit.getMasterRoleTbl()!=null && acit.getMasterRoleTbl().getRoleId()!=null){%>
								$("select[name='roleId'] option[value='<%=acit.getMasterRoleTbl().getRoleId()%>']").attr("selected", true);
							<%}
							if(acit.getOpConsultantNoteId()!=null && acit.getOpConsultantNoteId()==1 ){%>
								document.getElementById('opConsultantNoteId').checked = true;
							<%}
							if(acit.getClinicalNotesId()!=null && acit.getClinicalNotesId()==1){%>
								document.getElementById('clinicalNotesId').checked = true;
							<%}
							if(acit.getClinicalCalculatorsId()!=null && acit.getClinicalCalculatorsId()==1){%>
								document.getElementById('clinicalCalculatorsId').checked = true;
							<%}
							if(acit.getChartsId()!=null && acit.getChartsId()==1 ){%>
								document.getElementById('chartsId').checked = true;
							<%}
							if(acit.getMedAdminChartId()!=null && acit.getMedAdminChartId()==1 ){%>
								document.getElementById('medAdminChartId').checked = true;
							<%}
							if(acit.getOrderId()!=null && acit.getOrderId()==1 ){%>
								document.getElementById('orderId').checked = true;
							<%}
							if(acit.getGeneralInstructionId()!=null && acit.getGeneralInstructionId()==1 ){%>
								document.getElementById('generalInstructionId').checked = true;
							<%}
							if(acit.getRecordDiagnosisId()!=null && acit.getRecordDiagnosisId()==1 ){%>
								document.getElementById('recordDiagnosisId').checked = true;
							<%}
							if(acit.getRecordProcedureId()!=null && acit.getRecordProcedureId()==1 ){%>
								document.getElementById('recordProcedureId').checked = true;
							<%}
							if(acit.getReferralSummaryId()!=null && acit.getReferralSummaryId()==1 ){%>
								document.getElementById('referralSummaryId').checked = true;
							<%}
							if(acit.getUploadImagesId()!=null && acit.getUploadImagesId()==1 ){%>
								document.getElementById('uploadImagesId').checked = true;
							<%}
							if(acit.getBedManagementId()!=null && acit.getBedManagementId()==1 ){%>
								document.getElementById('bedManagementId').checked = true;
							<%}
							if(acit.getAllergiesId()!=null && acit.getAllergiesId()==1 ){%>
								document.getElementById('allergiesId').checked = true;
							<%}
							if(acit.getTransferPractitionerId()!=null && acit.getTransferPractitionerId()==1 ){%>
								document.getElementById('transferPractitionerId').checked = true;
							<%}
							if(acit.getRadiotheraphyId()!=null && acit.getRadiotheraphyId()==1 ){%>
								//document.getElementById('radiotheraphyId').checked = true;
							<%}
							if(acit.getConsentFormId()!=null && acit.getConsentFormId()==1 ){%>
								document.getElementById('consentFormId').checked = true;
							<%}
							if(acit.getTnmId()!=null && acit.getTnmId()==1 ){%>
								//document.getElementById('TnmId').checked = true;
							<%}
							if(acit.getDietNotesId()!=null && acit.getDietNotesId()==1 ){%>
								//document.getElementById('DietNotesId').checked = true;
							<%}
							if(acit.getTentativeId()!=null && acit.getTentativeId()==1 ){%>
								document.getElementById('tentativeId').checked = true;
							<%}
							if(acit.getAttributeId()!=null && acit.getAttributeId()==1 ){%>
								//document.getElementById('attributeId').checked = true;
							<%}
							if(acit.getAttributeId()!=null && acit.getAttributeId()==1 ){%>
								//document.getElementById('attributeId').checked = true;
							<%}
							if(acit.getDischargeSummaryId()!=null && acit.getDischargeSummaryId()==1 ){%>
								document.getElementById('DischargeSummaryId').checked = true;
							<%}
							if(acit.getHCNotesId()!=null && acit.getHCNotesId()==1 ){%>
								document.getElementById('HCNotesId').checked = true;
							<%}
							if(acit.getPUReportsId()!=null && acit.getPUReportsId()==1 ){%>
								//document.getElementById('PUReportsId').checked = true;
							<%}
							if(acit.getExternalPrescriptionId()!=null && acit.getExternalPrescriptionId()==1 ){%>
								document.getElementById('externalPrescriptionId').checked = true;
							<%}
							if(acit.getOpToIpTransferId()!=null && acit.getOpToIpTransferId()==1 ){%>
								//document.getElementById('opToIpTransferId').checked = true;
							<%}
							if(acit.getVitalsNoteId()!=null && acit.getVitalsNoteId()==1 ){%>
								//document.getElementById('vitalsNoteId').checked = true;
							<%}
							if(acit.getVaccineId()!=null && acit.getVaccineId()==1 ){%>
								document.getElementById('vaccineId').checked = true;
							<%}
							if(acit.getGrowthChartId()!=null && acit.getGrowthChartId()==1 ){%>
								//document.getElementById('growthChartId').checked = true;
							<%}
							if(acit.getInternalAppointmentId()!=null && acit.getInternalAppointmentId()==1 ){%>
								document.getElementById('internalAppointmentId').checked = true;
						<%}if(acit.getVitalABDM()!=null && acit.getVitalABDM()==1 ){%>
								document.getElementById('vitalABDM').checked = true;
						<%}if(acit.getPtNo()!=null && acit.getPtNo()==1 ){%>
								document.getElementById('ptNo').checked = true;
						<%}if(acit.getInvestigationFormId()!=null && acit.getInvestigationFormId()==1 ){%>
								document.getElementById('investigationFormId').checked = true;
						<%}
							
							
						}
					}%>
			}
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				loadValues();
					
				<%if(request.getAttribute("status")!=null){
					String msg = request.getAttribute("status").toString();%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Assign Clinical Icon Successfully', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
					
		<%	 	}%>
				
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Clinical Icons</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="assignClinicalIconsAction.do" method="post">
					<table width="100%">
					
						<tr >
							<td width="35%" align=right>Visit/Visit Type <span class="mandatory">*</span> </td>
							<td width="65%">
								<select id="attrId" name="attrId" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
<% 									try{
									Hashtable ht= util.getEpisodeTypeForClinicalIcons();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										
										%>
											<option value="<%=id%>"  > <%=desc%></option>
											
											
									<%}
								}catch(Exception ex){ex.printStackTrace();} %>
								</select>
								
						</tr>
						
					<tr>
							<td width="49%" align="right">Roles <span class="mandatory">*</span></td>
							<td ><select id="roleId" name="roleId" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
		  <%								 try{
												Hashtable ht= util.getRolesList();
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												int id=0; String desc="";
												int roleid=0;
												if(listOfIds!=null){
												for(int i=0;i<listOfIds.size();i++){
													id =Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(role.getMasterRoleTbl()!=null){
														roleid	=	role.getMasterRoleTbl().getRoleId();
													}
													%>
														<option  value="<%=id%>" > <%=desc%></option>
		
										<%	}
												}
										} catch(Exception e){ e.printStackTrace();}    %>  
										</select>
							</td>
						</tr>   
						<tr>
						<td width="35%"></td>
						<td width="65%">
						<input type="submit" name=search value=Search id=search onclick="set('searchAssignClinicalIcons');"/> </td>
						</tr>
						
					<table border="0" align="center" width="70%">
						
						<h3 class="hder">Clinical Icons</h3>
						
								<tr>
									<td><input id="opConsultantNoteId" name="opConsultantNoteId" type="checkbox">Op Consultant Notes</td>
									<td><input id="clinicalNotesId" name="clinicalNotesId" type="checkbox">Clinical Notes</td>
									<td><input id="clinicalCalculatorsId" name="clinicalCalculatorsId" type="checkbox">Clinical Calculators</td>
									<td><input id="chartsId" name="chartsId" type="checkbox">Charts</td>
								</tr>
								<tr>
									<td><input id="medAdminChartId" name="medAdminChartId" type="checkbox">MAR</td>
									<td><input id="orderId" name="orderId" type="checkbox">Plan Of Care	</td>
									<td><input id="generalInstructionId" name="generalInstructionId" type="checkbox">General Instruction</td>
									<td><input id="recordDiagnosisId" name="recordDiagnosisId" type="checkbox">Diagnosis</td>
								</tr>
								<tr>
									<td><input id="recordProcedureId" name="recordProcedureId" type="checkbox">Procedure</td>
									<td><input id="referralSummaryId" name="referralSummaryId" type="checkbox">Internal Referral</td>
									<td><input id="uploadImagesId" name="uploadImagesId" type="checkbox">Upload Images</td>
									<td><input id="bedManagementId" name="bedManagementId" type="checkbox">Bed Management</td>
								</tr>
								<tr>
									<td><input id="allergiesId" name="allergiesId" type="checkbox">Record Allergies</td>
									<td><input id="transferPractitionerId" name="transferPractitionerId" type="checkbox">Transfer Practitioner</td>
									<td><input id="tentativeId" name="tentativeId" type="checkbox">Tentative Discharge Date</td>
									<td><input id="consentFormId" name="consentFormId" type="checkbox">Consent Form</td>
								</tr>
								<tr>
									<td><input id="DischargeSummaryId" name="DischargeSummaryId" type="checkbox">Discharge Summary</td>
									<!--<td><input id="HCNotesId" name="HCNotesId" type="checkbox">Health Check Notes</td>-->
									
									<td><input id="vaccineId" name="vaccineId" type="checkbox">Vaccine</td>
									<td><input id="vitalABDM" name="vitalABDM" type="checkbox">VitalABDM</td>
									<td><input id="ptNo" name="ptNo" type="checkbox">PT Note</td>
								</tr>
								<tr>
									
								</tr>
								<tr>
									<!--<td><input id="radiotheraphyId" name="radiotheraphyId" type="checkbox">Radiotheraphy</td>
									<td><input id="TnmId" name="TnmId" type="checkbox">Tnm</td>
									<td><input id="DietNotesId" name="DietNotesId" type="checkbox">DietNotes</td>
									<td><input id="attributeId" name="attributeId" type="checkbox">Attribute</td>
									<td><input id="PUReportsId" name="PUReportsId" type="checkbox">Pat Upload Reports</td>
									<td><input id="growthChartId" name="growthChartId" type="checkbox">GrowthChart</td>
									<td><input id="externalPrescriptionId" name="externalPrescriptionId" type="checkbox">External  Requisition</td> 
									<td><input id="opToIpTransferId" name="opToIpTransferId" type="checkbox">opToIpTransfer</td>
									<td><input id="vitalsNoteId" name="vitalsNoteId" type="checkbox">Vitals Notes</td>-->
								</tr>
								<tr>
								<td><input id="investigationFormId" name="investigationFormId" type="checkbox">Ext Ref</td>
								</tr>
									<tr>
									<!--<td><input id="internalAppointmentId" name="internalAppointmentId" type="checkbox">Internal Appointment</td> -->
									
									<td></td>
									<td></td>
								</tr>
									<tr>
							<TH class=tblFooters align=right  colSpan=2>
<% 								if(request.getAttribute("update")!=null){
									if(request.getAttribute("update").equals("update")){%>
									<input name="update" type="submit" id="update" class="addPointerEvents" value="Update"  onclick="addAssignValidations();set('updateAssignClinicalIcons');"/>
<%									}}else{%>
									<input name="save" type="submit" id="save" class="addPointerEvents" value="Save" onclick="addAssignValidations();set('saveAssignClinicalIcons');"/>
<%									}%>
								<input name="reset" type="submit" style="display:none" value="Reset" id="reset" onclick="resetAssignValidations();set('reset');"/>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="assignIconId" id="assignIconId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</TH>  
						</tr>
					</table>									
						
					</table>
				</form>			
			</div>
		</div>
	</body>