<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.cgsl.neura.bean.JointPatientCancerStagingTbl"%>
<%@page import="com.cgsl.neura.bean.JointPatientInvestigationTreatmentReviewTbl"%>
<%@page import="com.cgsl.neura.bean.JointPatientPlanOfCareTbl"%>
<%@page import="com.cgsl.neura.bean.JointPatientPriorTreatmentTbl"%>
<%@page import="com.cgsl.neura.bean.JointPatientTreatmentSummaryTbl"%>
<%@page import="com.cgsl.neura.bean.PatientJointClinicTbl"%>
<%@ page import	=	"java.text.SimpleDateFormat" %>

<% Utility util = Utility.getInstance();%>
<html>
<head>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>	
	<script type="text/javascript" src="js/jquery-1.6.min.js" ></script>
	<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
	<style>
		@page  
		{ 
			size: auto;  
			margin: 25mm 10mm 15mm 10mm;
		} 
		#wrapper1 {
			background-color: #fff;
			border: 2px solid #ffffff;
			border-radius: 10px;
			box-shadow: 0 0 3px #aaaaaa;
			height: auto;
			min-height:100%;
			width: 100%;
		}
		table{
			font-size:	13px;
		}
		TD{font-family: Tahoma; font-size: 13px;}
		tr.spaceUnder td {
			padding-top: 5px;
		}
		tr.spaceUnderHdr td {
			padding-top: 5px;
		}
		@media print {
			thead {
				 : table-header-group;
			}
		}
		.test {
			border: 1px solid #000000;
		}
		
	</style>
	<script>
		var templateDesc1 = '';
		var generatedId = '';
		var generatedBy='';
		$(document).ready(function () {
			<%
			SimpleDateFormat sdfvt 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				PatientJointClinicTbl jointClinicBean	=	null;		
				ArrayList<JointPatientCancerStagingTbl>	cancerStagingList	=	null;
				ArrayList<JointPatientInvestigationTreatmentReviewTbl>	treatmentReviewList	=	null;
				ArrayList<JointPatientPlanOfCareTbl>	planOfCareList	=	null;
				ArrayList<JointPatientPriorTreatmentTbl>	priorTreatmentList	=	null;
				ArrayList<JointPatientTreatmentSummaryTbl>	treatmentSummaryList	=	null;	
				
				if(request.getAttribute("jointClinicBean") != null && !request.getAttribute("jointClinicBean").equals("")) {
					jointClinicBean = (PatientJointClinicTbl)request.getAttribute("jointClinicBean");					
				}
				if(request.getAttribute("cancerStagingList")!=null){
					cancerStagingList	=	(ArrayList<JointPatientCancerStagingTbl>)request.getAttribute("cancerStagingList");%>
					document.getElementById('CancerStagingTbl').style.display="table";
			<%	}
				if(request.getAttribute("treatmentReviewList")!=null){
					treatmentReviewList	=	(ArrayList<JointPatientInvestigationTreatmentReviewTbl>)request.getAttribute("treatmentReviewList");%>
					document.getElementById('investigationTreatmentReviewTbl').style.display="table";
			<%	}
				if(request.getAttribute("planOfCareList")!=null){
					planOfCareList	=	(ArrayList<JointPatientPlanOfCareTbl>)request.getAttribute("planOfCareList");%>
					document.getElementById('planOfCareTbl').style.display="table";
			<%	}if(request.getAttribute("priorTreatmentList")!=null){
				    priorTreatmentList	=	(ArrayList<JointPatientPriorTreatmentTbl>)request.getAttribute("priorTreatmentList");%>
					document.getElementById('priorTreatmentTbl').style.display="table";
			<%	}if(request.getAttribute("treatmentSummaryList")!=null){
				    treatmentSummaryList	=	(ArrayList<JointPatientTreatmentSummaryTbl>)request.getAttribute("treatmentSummaryList");%>
					document.getElementById('treatmentSummaryTbl').style.display="table";
			<%	}
			%>
			document.getElementById('patientId').value='<%=request.getParameter("patientId")%>';
			
			document.getElementById('patientIdPP').innerHTML = window.opener.document.getElementById('patientId').value;
			document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patName').innerHTML;
			document.getElementById('age').innerHTML = window.opener.document.getElementById('years').innerHTML;
			document.getElementById('gender').innerHTML = window.opener.document.getElementById('gender').innerHTML;
			document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('doctor').innerHTML;
			document.getElementById('attndDocDept').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
			document.getElementById('category').innerHTML = window.opener.document.getElementById('payrCategory').innerHTML;
			var epType	=	window.opener.document.getElementById('episodeType').value;
			if(epType=='opd' || epType=='hlck' || epType=='proc'){
				document.getElementById('admsnDateTilte').innerHTML =	'Date';
				document.getElementById('admsnDate').innerHTML = '<%=sdfvt.format(jointClinicBean.getGeneratedTime())%>';
			}else{
				document.getElementById('admsnDateTilte').innerHTML =	'Date';
				document.getElementById('admsnDate').innerHTML = '<%=sdfvt.format(jointClinicBean.getGeneratedTime())%>';
			}
			$('#print').live('click', function (event) {
				$('#print').hide();
				window.print();
			});
			jQuery(document).bind("keyup keydown", function(e){
				if(e.ctrlKey && e.keyCode == 80){
					$('#print').hide();
				}
			});
		});
		
	</script>
</head>
<body id="dt_example">
	<div id="content">
	
		<div id="wrapper1">
		
			<form  name="patientOrganForm" id="patientOrganForm">
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%">
									<tr>
										<td width="10%"><div align="left" id="innerOpdDiv">
										<img src="images/logo.jpg" height="auto" width="100px" align="left"  style="margin: 5px;"/></div></td>
										<td colspan="14"><div align="center" style="font-size: 25px;">Basavatarakam Indo-American Cancer Hospital & Research Institute</div></td>
									</tr>
								</table>
								<table style="border:2px solid #000; font-size:13px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
									<tr>
										<td width="19%" ><b>Patient ID</b></td>
										<td width="4%" >:</td>
										<td><label id="patientIdPP">-</label></td>
										
										<td width="19%" ><b>Patient Name</b></td>
										<td width="4%" >:</td>
										<td><label id="patientName">-</label></td>
									</tr>
									<tr >	
										<td><b>Age/Gender</b></td>
										<td>:</td>
										<td><label id="age">-</label> / <label id="gender">-</label></td>
										
										<td><b>Visit ID</b></td>
										<td>:</td>
										<td><label id="episodeId">-</label></td>
									</tr>
									<tr >	
										<td><b>Speciality</b></td>
										<td>:</td>
										<td><label id="attndDocDept"></b></label></td>
										
										<td><strong><label id="attendingDoctorLbl">Attending Doctor</label></strong></td>
										<td>:</td>
										<td><label id="attndDoc"></label></td>
									</tr>
									<tr>	
										<td><strong><label id="admsnDateTilte">Date</label></strong></td>
										<td>:</td>
										<td><label id="admsnDate">-</label></td>
										<td><strong><label id="categoryTilte">Category :</label></strong></td>
										<td>:</td>
										<td><label id="category"></label></td>
									</tr>
									
								</table>
							</th>
						</tr>
					</thead>
					<tbody>
						<tr>
							<td width="100%" colspan="1">
								<table width="100%">
									<tr width="100%">
										<td align="center"><h2><u><label>Patient Joint Clinic Form</center></label></u></h2></td>
									</tr>
								</table>
								<table id="investigationTreatmentReviewTbl" width="100%" border="0" style="display:none">
									<tr>
										<td>									
											<h3>INVESTIGATION/TREATMENT REVIEW &nbsp;</h3>
										</td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th>S.No</th>
														<th>Investigations</th>
														<th>Report Date</th>
														<th>Impression/Significant Findings</th>
													</tr>
												</thead>
												<tbody>
													<% if(treatmentReviewList!=null && treatmentReviewList.size()>0){ 
														JointPatientInvestigationTreatmentReviewTbl	treatmentBean	=	null;	
														for(int i = 0; i < treatmentReviewList.size(); i++){ 					    	  
															treatmentBean	=	(JointPatientInvestigationTreatmentReviewTbl)treatmentReviewList.get(i);		%>
															<tr>
															<%	if(treatmentBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(treatmentBean.getInvestigation()!=null){%>
																	<td><center><%=treatmentBean.getInvestigation().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(treatmentBean.getReportDate()!=null){
																  String DATE_FORMAT      =   "dd/MM/yyyy";
				                                                  java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);%>
																	<td><center><%=sdf.format(treatmentBean.getReportDate())%></center></td>
															<%	}else{%>
																	 <td></td>
															<%	}
																if(treatmentBean.getImpressionSignificantFindings()!=null){%>
																	<td><center><%=treatmentBean.getImpressionSignificantFindings().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  %>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table id="CancerStagingTbl" width="100%" border="0" style="display:none">
									<tr width="100%">
										<td>									
											<h3>CANCER &nbsp;</h3>
										</td>
									</tr>
									<% if(cancerStagingList!=null && cancerStagingList.size()>0){ 
										JointPatientCancerStagingTbl	cancerStageBean	=	null;	
										for(int i = 0; i < cancerStagingList.size(); i++){ 					    	  
											cancerStageBean	=	(JointPatientCancerStagingTbl)cancerStagingList.get(i);		%>
											<tr width="100%">
										
											<%if(cancerStageBean.getClinicalStaging()==1){%>
												<td style="font-size: 13px;"><b>CLINICAL STAGING:</b></td>
											<%}%>
											</tr>	
											<tr width="100%">
												<%if(cancerStageBean.getCt()!=null){%>
														<td width="35%"><b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;cT :</b>
														<%=cancerStageBean.getCt().replaceAll("\\s+", " ")%></td>
												<%	}else{%>
														<td width="35%"></td>
												<%	}%>
												<%if(cancerStageBean.getCn()!=null){%>
														<td width="20%"><b>cN :</b><%=cancerStageBean.getCn().replaceAll("\\s+", " ")%></td>
												<%	}else{%>
														<td width="20%"></td>
												<%	}%>
												<%if(cancerStageBean.getCm()!=null){%>
														<td width="45%"><b>cM :</b><%=cancerStageBean.getCm().replaceAll("\\s+", " ")%></td>
												<%	}else{%>
														<td width="45%"></td>
												<%	}%>
											</tr>
											<tr width="100%">
													<td></td>
											</tr>
											<tr width="100%">
											<%if(cancerStageBean.getPostTreatmentStaging()==1){%>
												<td style="font-size: 13px;"><b>POST TREATMENT STAGING:</b></td>
											<%}%>
											</tr>	
											<tr width="100%">
												<%if(cancerStageBean.getYt()!=null){%>
														<td><b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;yT :</b>
															<%=cancerStageBean.getYt().replaceAll("\\s+", " ")%></td>
												<%	}else{%>
														<td></td>
												<%	}%>
												
												<%if(cancerStageBean.getYn()!=null){%>
														<td><b>yN :</b>
															<%=cancerStageBean.getYn().replaceAll("\\s+", " ")%></td>
												<%	}else{%>
														<td></td>
												<%	}%>
												
												<%if(cancerStageBean.getYm()!=null){%>
														<td><b>yM :</b>
															<%=cancerStageBean.getYm().replaceAll("\\s+", " ")%></td>
												<%	}else{%>
														<td></td>
												<%	}%>
											</tr>
											<tr width="100%">
											<%if(cancerStageBean.getPathologyStaging()==1){%>
												<td style="font-size: 13px;"><b>PATHOLOGY STAGING:</b></td>
											<%	}%>
											</tr>
											<tr width="100%">
												<%if(cancerStageBean.getPt()!=null){%>
														<td><b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;pT :</b>
															<%=cancerStageBean.getPt().replaceAll("\\s+", " ")%></td>
												<%	}else{%>
														<td></td>
												<%	}%>
												<%if(cancerStageBean.getPn()!=null){%>
														<td><b>pN :</b>
															<%=cancerStageBean.getPn().replaceAll("\\s+", " ")%></td>
												<%	}else{%>
														<td></td>
												<%	}%>
												
												<%if(cancerStageBean.getPm()!=null){%>
														<td><b>pM :</b>
															<%=cancerStageBean.getPm().replaceAll("\\s+", " ")%></td>
												<%	}else{%>
														<td></td>
												<%	}%>
											</tr>
											<tr width="100%">
												<td></td>
											</tr>
											<tr width="100%">
												<%if(cancerStageBean.getYpt()!=null){%>
												<td><b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;ypT :</b>
														<%=cancerStageBean.getYpt().replaceAll("\\s+", " ")%></td>
												<%	}else{%>
														<td></td>
												<%	}%>
												<%if(cancerStageBean.getYpn()!=null){%>
														<td><b>ypN :</b>
															<%=cancerStageBean.getYpn().replaceAll("\\s+", " ")%></td>
												<%	}else{%>
														<td></td>
												<%	}%>
												<%if(cancerStageBean.getYpm()!=null){%>
														<td><b>ypM :</b>
															<%=cancerStageBean.getYpm().replaceAll("\\s+", " ")%></td>
												<%	}else{%>
														<td></td>
												<%	}%>
											</tr>
										<% 	}
										}%>
								</table>
								<table id="priorTreatmentTbl" width="100%" border="0" style="display:none">
									<tr>
										<td>									
											<h3>PRIOR TREATMENT &nbsp;</h3>
										</td>
									</tr>
									<tr>
										<td>
											<table class="test" width="100%">
												<thead>
													<tr>
														<th>S.No</th>
														<th>Treatment Modality</th>
														<th>Date</th>
														<th>Treatment Details</th>
													</tr>
												</thead>
												<tbody>
													<% if(priorTreatmentList!=null && priorTreatmentList.size()>0){ 
														JointPatientPriorTreatmentTbl	priorBean	=	null;	
														for(int i = 0; i < priorTreatmentList.size(); i++){ 					    	  
															priorBean	=	(JointPatientPriorTreatmentTbl)priorTreatmentList.get(i);		%>
															<tr>
															<%	if(priorBean!=null){%>
																	<td><center><%=i+1%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(priorBean.getTreatmentModality()!=null){%>
																	<td><center><%=priorBean.getTreatmentModality().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(priorBean.getTreatmentDate()!=null){
																String DATE_FORMAT      =   "dd/MM/yyyy";
																java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);%>
																	<td><center><%=sdf.format(priorBean.getTreatmentDate())%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}
																if(priorBean.getTreatmentDetails()!=null){%>
																	<td><center><%=priorBean.getTreatmentDetails().replaceAll("\\s+", " ")%></center></td>
															<%	}else{%>
																	<td></td>
															<%	}%>								
															</tr>
													<% 	}
													}  %>
												</tbody>
											</table>
										</td>
									</tr>
								</table>
								<table id="planOfCareTbl" style="display:none">																
											<%
										if(planOfCareList!=null && planOfCareList.size()>0){ 
												JointPatientPlanOfCareTbl	palnofcareBean	=	null;	
												for(int i = 0; i < planOfCareList.size(); i++){
												palnofcareBean	=	(JointPatientPlanOfCareTbl)planOfCareList.get(i);%>
												<%if(palnofcareBean.getPlanOfCare()!=null){%>
												<tr>
													<td></td>
												</tr>
												<tr>
													<td style="font-size: 14px;"><b>Plan of Care:</b>
													<td><%=palnofcareBean.getPlanOfCare().replaceAll("\\s+", " ")%></td>
																		
												</tr>
												<tr>
													<td></td>
												</tr>
												<%	}if(palnofcareBean.getRemarks()!=null){%>	
												<tr>
													<td style="font-size: 14px;"><b>Remarks:</b></td>
													<td><%=palnofcareBean.getRemarks().replaceAll("\\s+", " ")%></td>								  
												</tr>
												<tr>
													<td></td>
												</tr>
												<%	}if(palnofcareBean.getNewTreatmentPlanReason()!=null || palnofcareBean.getModificationofExistingReason()!=null || palnofcareBean.getContinueExistingTreatmentReason()!=null || palnofcareBean.getTreatmentTobeStoppedReason()!=null || palnofcareBean.getNoTreatmentReason()!=null || palnofcareBean.getTreatmentCompletedReason()!=null){%>	
												<tr>
													<td><h3>TREATMENT PLAN</h3></td>
												</tr>	
											<%}%>
											<% if(palnofcareBean.getNewTreatmentPlanReason()!=null){%>
												<tr>
													<td style="font-size: 14px;"><b>New Treatment Plan: </b></td>
														<td><%=palnofcareBean.getNewTreatmentPlanReason().replaceAll("\\s+", " ")%></td>
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}if(palnofcareBean.getModificationofExistingReason()!=null){%>	
												<tr>
													<td style="font-size: 14px;"><b>Modification of Existing Treatment Plan (Please Document Reason): </b></td>
														<td><%=palnofcareBean.getModificationofExistingReason().replaceAll("\\s+", " ")%></td>
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}if(palnofcareBean.getContinueExistingTreatmentReason()!=null){%>
												<tr>
													<td style="font-size: 14px;"><b>Continue Existing Treatment :</b></td>
														<td><%=palnofcareBean.getContinueExistingTreatmentReason().replaceAll("\\s+", " ")%></td>
																												
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}if(palnofcareBean.getTreatmentTobeStoppedReason()!=null){%>		
												<tr>
													<td style="font-size: 14px;"><b>Treatment to be Stopped (Please Document Reason): </b></td>												
														<td><%=palnofcareBean.getTreatmentTobeStoppedReason().replaceAll("\\s+", " ")%></td>
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}if(palnofcareBean.getNoTreatmentReason()!=null){%>
												<tr>
													<td style="font-size: 14px;"><b>No Treatment (Please Document Reason): </b></td>
														<td><%=palnofcareBean.getNoTreatmentReason().replaceAll("\\s+", " ")%></td>
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}if(palnofcareBean.getTreatmentCompleted()==2 && palnofcareBean.getTreatmentCompletedReason()!=null){%>
												<tr>
													<td style="font-size: 14px;"><b>Treatment Completed : </b></td>
														<td><%=palnofcareBean.getTreatmentCompletedReason().replaceAll("\\s+", " ")%></td>
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}if(palnofcareBean.getRadicalCurativeReason()!=null || palnofcareBean.getPalliativeSymptomaticReason()!=null){%>
											<tr>
								                 <td><h3>INTENT OF TREATMENT</h3></td>
								            </tr>
											<%}%>
											<%if(palnofcareBean.getRadicalCurativeReason()!=null){%>
												<tr>
													<td style="font-size: 14px;"><b>Radical/Curative (Please Mention Treatment Protocol,if any): </b></td>
														<td><%=palnofcareBean.getRadicalCurativeReason().replaceAll("\\s+", " ")%></td>
												</tr>
												<tr>
													<td></td>
												</tr>
												<tr>
													<td></td>
												</tr>
												
											<%	}if(palnofcareBean.getPalliativeSymptomaticReason()!=null){%>
												<tr>
													<td style="font-size: 14px;"><b>Palliative/Symptomatic (Please Mention Treatment Protocol,if any): </b></td>
														<td><%=palnofcareBean.getPalliativeSymptomaticReason().replaceAll("\\s+", " ")%></td>
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}
											}}%>
								</table>
								<table id="treatmentSummaryTbl" style="display:none">
									<%
										if(treatmentSummaryList!=null && treatmentSummaryList.size()>0){ 
												JointPatientTreatmentSummaryTbl	summaryBean	=	null;	
												for(int i = 0; i < treatmentSummaryList.size(); i++){
												summaryBean	=	(JointPatientTreatmentSummaryTbl)treatmentSummaryList.get(i);%>
												<%if(summaryBean.getChemotherapy()!=null || summaryBean.getChemotherapyRemarks()!=null || summaryBean.getSurgeryRemarks()!=null || summaryBean.getRadiotherapy()!=null || summaryBean.getRadiotherapyRemarks()!=null || summaryBean.getAdditional()!=null || summaryBean.getAdditionalRemarks()!=null){%>
													<tr>
													<td><h3>TREATMENT SUMMARY</h3> </td>
													</tr>
								                <%}%>
								 				<%if(summaryBean.getChemotherapy()!=null){%>
												<tr>
													<td style="font-size: 14px;"><b>Chemotherapy :</b> </td>
													<td><%=summaryBean.getChemotherapy()%></td>													
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}if(summaryBean.getChemotherapyRemarks()!=null){%>
												<tr>
												 <td style="font-size: 14px;"><b>Chemotherapy Remarks :</b></td>
														<td><%=summaryBean.getChemotherapyRemarks()%></td>
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}if(summaryBean.getSurgeryRemarks()!=null){%>
												<tr>
													<td style="font-size: 14px;"><b>Surgery Remarks :</b> </td>
													<td><%=summaryBean.getSurgeryRemarks()%></td>
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}if(summaryBean.getRadiotherapy()!=null){%>
												<tr>
													<td style="font-size: 14px;"><b>Radiotherapy  :</b> </td>
													<td><%=summaryBean.getRadiotherapy()%></td>
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}if(summaryBean.getRadiotherapyRemarks()!=null){%>	
												<tr>
													<td style="font-size: 14px;"><b>Radiotherapy Remarks :</b></td>
													<td><%=summaryBean.getRadiotherapyRemarks()%></td>
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}if(summaryBean.getAdditional()!=null){%>	
												<tr>
													<td style="font-size: 14px;"><b>Additional  : </b></td>
													<td><%=summaryBean.getAdditional()%></td>
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}if(summaryBean.getAdditionalRemarks()!=null){%>
												<tr>
												  <td style="font-size: 14px;"><b>Additional Remarks :</b></td>
														<td><%=summaryBean.getAdditionalRemarks()%></td>
												</tr>
												<tr>
													<td></td>
												</tr>												
											<%	}if(summaryBean.getTreatmentDetails()!=null){%>
												<tr>
													<td style="font-size: 14px;"><b>Treatment Details  :</b> </td>
													<td><%=summaryBean.getTreatmentDetails()%></td>
												</tr>
												<tr>
													<td></td>
												</tr>												
											 <%	}if(summaryBean.getDateOfCompletion()!=null){
													String DATE_FORMAT      =   "dd/MM/yyyy";
													java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);%>
												<tr>
													<td style="font-size: 14px;"><b>Date Of Completion:</b> </td>
													<td><%=sdf.format(summaryBean.getDateOfCompletion())%></td>
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}if(summaryBean.getTumor()!=null){%>										 
												<tr>
													<td style="font-size: 14px;"><b>Tumor Board Opinion:</b> </td>
													<td><%=summaryBean.getTumor()%></td>
												</tr>
												<tr>
													<td></td>
												</tr>
											<%	}
											}
										}%>			
								</table>															
								<table id="searchSaveData"  border="0" align="center" width="100%">
									<input type="hidden" id="patientId" name="patientId"/>
									<input type="hidden" id="templateId" name="templateId"/>
									<input type="hidden" id="templateCount" name="templateCount"/>
									<input type="hidden" id="templateDesc" name="templateDesc"/>
									<input type="hidden" id="epdId" name="epdId"/>
								</table>
							</td>
						</tr>
					</tbody>
					<tr>
						<td align="right"><input type="button" id="print" name="print" value="Print" /></td>
						</tr>
					<tfoot>
						<tr><td width="100%" colspan="3">
						<table width="100%"><tr><td><img src="images/chlstamp.jpeg" height="auto" width="90px" align="right"  style="margin: 5px;"/></table></tr></td>
						</td></tr>
					</tfoot>
				</table>
			</form>			
		</div>
	</div>
</body>
</html>