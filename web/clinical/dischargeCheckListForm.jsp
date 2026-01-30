<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.DischargeCheckListTbl"%>
<%@page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
 <jsp:useBean id="bean" class="com.cgsl.neura.bean.DischargeCheckListTbl" scope="page" />
 <jsp:useBean id="user" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
		
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForDischargeChecklist",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.patientId);
						document.getElementById("patientId").readOnly=true;
						$( "#patientName" ).val( ui.item.name );
						document.getElementById("patientName").readOnly=true;
						$( "#episodeId" ).val( ui.item.episodeId );
						document.getElementById("episodeId").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("patientName").value='';
							document.getElementById("episodeId").value='';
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
					.append( "<a>" + item.patientId + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+ "-" +item.episodeId+"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			function resetValues(){
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("patientName").value='';
				document.getElementById("episodeId").value='';
			}
			function refresh(){
				window.location.reload();
			    return false;
			}
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
                if(document.getElementById('isDeathSummaryHandover2').checked==true){
                }else{		
					if(document.getElementById("checkOut").value==1){
					document.insertForm.dispatch.value=target;		
					$('#insertForm').trigger('submit');
					}else{
						jQuery.blockUI( { 
								theme:     true, 
								title:    'Discharge Note', 
								message:  'Please Check Ready to checkout Box.', 
								timeout:   2000 
								});
								return false;
					}
				}
				if(document.getElementById('isDischargeSummaryHandover2').checked==true){
                   
					if (document.getElementById('isDischargeSummaryHandover2').value=="No"){ 
                           
						if(document.getElementById('isDischargeSummaryHandover2').disabled==false){
							 if(target=='update'){ 
							    document.insertForm.dispatch.value=target;		
								$('#insertForm').trigger('submit');
								
							}else{
								jQuery.blockUI( { 
								theme:     true, 
								title:    'Discharge Note', 
								message:  'Discharge note is not given to the patient.', 
								timeout:   2000 
								});
								return false;
							}
						}else{ 
						if(document.getElementById('isDeathSummaryHandover1').checked==true && target!='fetch' && target=='save'){
							 document.insertForm.dispatch.value=target;		
							$('#insertForm').trigger('submit');
							}else if(target=='update' && document.getElementById('isDeathSummaryHandover1').checked==true){
								document.insertForm.dispatch.value=target;		
							$('#insertForm').trigger('submit');
							}else if (target=='fetch'){
								document.insertForm.dispatch.value=target;		
							$('#insertForm').trigger('submit');
                            }else{
                            event.preventDefault();
                              if(target=='update'){
									jQuery.blockUI({ 
									theme: true, 
									title: 'Discharge Note', 
									message: 'Death Summary Handover cannot be updated.', 
									timeout: 2000 
								});
								return false;
                              }
								jQuery.blockUI({ 
									theme: true, 
									title: 'Discharge Note', 
									message: 'Death Summary Handover cannot be updated.', 
									timeout: 2000 
								});
								return false;
							}
	
						}							
					}
				}else{		
					if(document.getElementById("checkOut").value==1){
					document.insertForm.dispatch.value=target;		
					$('#insertForm').trigger('submit');
					}else{
						jQuery.blockUI( { 
								theme:     true, 
								title:    'Discharge Note', 
								message:  'Please Check Ready to checkout Box.', 
								timeout:   2000 
								});
								return false;
					}
				}
		}
			
			function viewHistory() {
				var value=document.getElementById('dischargeCheckListId').value;
				targetWin = window.open('changeHistory.jsp?name=Discharge ID&id='+value,'127','width=500,height=300')
				targetWin.focus();
			}
			
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status) {				
				document.getElementById("patientId").value	=	id;
				document.getElementById("patientId").focus();
			}
			var radiobuttonvalue;
			var radiobuttonForDeath;
			let spanElement1;
			 let spanElement;
			function loadValues() {
				      spanElement1 = document.getElementById("mandatorySpan1");
					 spanElement1.classList.remove("mandatory");
					  spanElement = document.getElementById("mandatorySpan");
					spanElement.classList.remove("mandatory");
				document.getElementById("isDischargeSummaryHandover1").disabled	=	true;
				document.getElementById("isDischargeSummaryHandover2").disabled	=	true;
				document.getElementById("isDischargeSummaryHandover3").disabled	=	true;
				document.getElementById("isFollowUpVisits1").disabled			=	true;
				document.getElementById("isFollowUpVisits2").disabled			=	true;
				document.getElementById("isFollowUpVisits3").disabled			=	true;
				document.getElementById("isEmergencyContactNo1").disabled		=	true;
				document.getElementById("isEmergencyContactNo2").disabled		=	true;
				document.getElementById("isEmergencyContactNo3").disabled		=	true;
				document.getElementById("isFollowUpTreatment1").disabled		=	true;
				document.getElementById("isFollowUpTreatment2").disabled		=	true;
				document.getElementById("isFollowUpTreatment3").disabled		=	true;
				document.getElementById("isDeathSummaryHandover1").disabled		=	true;
				document.getElementById("isDeathSummaryHandover2").disabled		=	true;
				document.getElementById("isDeathSummaryHandover3").disabled		=	true;
				document.getElementById("isDeathCertificateHandover1").disabled	=	true;
				document.getElementById("isDeathCertificateHandover2").disabled	=	true;
				document.getElementById("isDeathCertificateHandover3").disabled	=	true;
		<%		String username 		= 	"";
				HttpSession session1	=	request.getSession(false);
			    if(session1.getAttribute("LoginDetails")!=null) {
					user				=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
					username  			= 	user.getUserName();
				}
				SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy"); 
				if(request.getAttribute("nursedischargeCheckList")!=null) {
					bean 				=	(DischargeCheckListTbl)request.getAttribute("nursedischargeCheckList");
					String patientName	=	"";
					if(bean.getPatientDetailsTbl() != null) { %>
						document.getElementById("patientId").value		=	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
		<%				if(bean.getPatientDetailsTbl().getFirstName()!=null){
							patientName=bean.getPatientDetailsTbl().getFirstName();
						}
						if(bean.getPatientDetailsTbl().getLastName()!=null){
							patientName=patientName+" "+bean.getPatientDetailsTbl().getLastName();
						}%>
						document.getElementById("patientName").value	=	'<%=patientName%>';
		<%			} if(bean.getEpisodeDetailsTbl()!= null) { %>
						document.getElementById("episodeId").value		=	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
		<%			}	if(bean.getCheckOut()!= null && bean.getCheckOut()==1) { %>
						document.getElementById("checkOutPatient").disabled	=	true;
						document.getElementById('checkOutPatient').checked=true;
						document.getElementById("checkOut").value		=	'<%=bean.getCheckOut()%>';
		<%			} if(bean.getEmpDetailsTblByConsultantId()!= null) { 
						String fname	= 	"";
						String mname 	= 	"";
						String lname 	=	"";
						if(bean.getEmpDetailsTblByConsultantId().getFirstName()!=null){
							fname		= 	bean.getEmpDetailsTblByConsultantId().getFirstName();
						} if(bean.getEmpDetailsTblByConsultantId().getMiddleName()!=null){
							mname 		=	bean.getEmpDetailsTblByConsultantId().getMiddleName();
						} if(bean.getEmpDetailsTblByConsultantId().getLastName()!=null){
						  	lname 		= 	bean.getEmpDetailsTblByConsultantId().getLastName();
						}	%>
						document.getElementById("doctorName").value		=	'<%=fname+" "+mname+" "+lname %>';
						document.getElementById("doctorId").value		=	'<%=bean.getEmpDetailsTblByConsultantId().getEmployeeId()%>';
		<%			} if(bean.getMasterDepartmentTbl()!= null) { %>
						document.getElementById("deptName").value		=	'<%=bean.getMasterDepartmentTbl().getDepartmentDesc()%>';
						document.getElementById("deptId").value			=	'<%=bean.getMasterDepartmentTbl().getDeptId()%>';
		<%			}  if(bean.getMasterBedTbl()!= null) { %>
						document.getElementById("bedName").value		=	'<%=bean.getMasterBedTbl().getBedName()%>';
						document.getElementById("bedNumber").value		=	'<%=bean.getMasterBedTbl().getBedId()%>';
		<%		    } if(bean.getMasterBedTbl()!=null && bean.getMasterBedTbl().getNursingCategoryTbl()!= null) { 
						if(bean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!= null) {%>
							document.getElementById("nursingStation").value		=	'<%=bean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()%>';
		<%			    }if(bean.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl()!= null) {%>
							document.getElementById("room").value		=	'<%=bean.getMasterBedTbl().getNursingCategoryTbl().getMasterRateTypeTbl().getRateTypeDesc()%>';
		<%			    }	
					} if(bean.getRoomName() != null && !bean.getRoomName().equals("")) {	%>
						document.getElementById("room").value	=	  '<%=bean.getRoomName()%>';
		<%			} if(bean.getNursingStationName() != null && !bean.getNursingStationName().equals("")) {	%>
						document.getElementById("nursingStation").value	=	  '<%=bean.getNursingStationName()%>';
		<%			}																				 %>
					document.getElementById("dischargeCheckListId").value	=	'<%=bean.getDischargeCheckListId()%>';
		<%		    if(bean.getDischargeDate() != null) {
						Date db 		= 	bean.getDischargeDate();
						String discrg	=	util.convertDateFormat(db);%>	
						document.getElementById("dischargeDate1").value	=	  '<%=discrg%>';
		<%		    } if(bean.getCreatedDate() != null) {						%>	
						document.getElementById("createdDate1").value	=	  '<%=bean.getCreatedDate()%>';
		<%		    } if(bean.getCreatedTime() != null) {	%>
						document.getElementById("createdTime1").value	=	  '<%=bean.getCreatedTime()%>';
		<%			} if(bean.getDischargeStatus()!=null){%> 
						document.getElementById('dischargeStatus').value='<%=bean.getDischargeStatus()%>';
		<%				if(bean.getDischargeStatus().equals("Death") || bean.getDischargeType().equals("Deceased")) { %>
                            document.getElementById("isDeath").value						=	'<%=bean.isIsDeath()%>';
							  spanElement1 = document.getElementById("mandatorySpan1");
								spanElement1.classList.remove("mandatory");
								  spanElement = document.getElementById("mandatorySpan");
								spanElement.classList.add("mandatory");
								
							document.getElementById("isDischargeSummaryHandover1").disabled	=	true;
							document.getElementById("isDischargeSummaryHandover2").disabled	=	true;
							document.getElementById("isDischargeSummaryHandover3").disabled	=	true;
							document.getElementById("isFollowUpVisits1").disabled			=	true;
							document.getElementById("isFollowUpVisits2").disabled			=	true;
							document.getElementById("isFollowUpVisits3").disabled			=	true;
							document.getElementById("isEmergencyContactNo1").disabled		=	true;
							document.getElementById("isEmergencyContactNo2").disabled		=	true;
							document.getElementById("isEmergencyContactNo3").disabled		=	true;
							document.getElementById("isFollowUpTreatment1").disabled		=	true;
							document.getElementById("isFollowUpTreatment2").disabled		=	true;
							document.getElementById("isFollowUpTreatment3").disabled		=	true;
							document.getElementById("isDeathSummaryHandover1").disabled		=	false;
							document.getElementById("isDeathSummaryHandover2").disabled		=	false;
							document.getElementById("isDeathSummaryHandover3").disabled		=	false;
							document.getElementById("isDeathCertificateHandover1").disabled	=	false;
							document.getElementById("isDeathCertificateHandover2").disabled	=	false;
							document.getElementById("isDeathCertificateHandover3").disabled	=	false;
			      <%} else {	%>
						        spanElement = document.getElementById("mandatorySpan");
								spanElement.classList.remove("mandatory");
								spanElement1 = document.getElementById("mandatorySpan1");
								spanElement1.classList.add("mandatory");
							document.getElementById("isDischargeSummaryHandover1").disabled	=	false;
							document.getElementById("isDischargeSummaryHandover2").disabled	=	false;
							document.getElementById("isDischargeSummaryHandover3").disabled	=	false;
							document.getElementById("isFollowUpVisits1").disabled			=	false;
							document.getElementById("isFollowUpVisits2").disabled			=	false;
							document.getElementById("isFollowUpVisits3").disabled			=	false;
							document.getElementById("isEmergencyContactNo1").disabled		=	false;
							document.getElementById("isEmergencyContactNo2").disabled		=	false;
							document.getElementById("isEmergencyContactNo3").disabled		=	false;
							document.getElementById("isFollowUpTreatment1").disabled		=	false;
							document.getElementById("isFollowUpTreatment2").disabled		=	false;
							document.getElementById("isFollowUpTreatment3").disabled		=	false;
							document.getElementById("isDeathSummaryHandover1").disabled		=	true;
							document.getElementById("isDeathSummaryHandover2").disabled		=	true;
							document.getElementById("isDeathSummaryHandover3").disabled		=	true;
							document.getElementById("isDeathCertificateHandover1").disabled	=	true;
							document.getElementById("isDeathCertificateHandover2").disabled	=	true;
							document.getElementById("isDeathCertificateHandover3").disabled	=	true;
			<%			}
					} if(bean.getIsDeathCertificateHandover()!=null){
						if(bean.getIsDeathCertificateHandover().equalsIgnoreCase("Yes")){%>
							document.getElementById("isDeathCertificateHandover1").selected	=	true;
			<%			}else if(bean.getIsDeathCertificateHandover().equalsIgnoreCase("No")){%>
							document.getElementById("isDeathCertificateHandover2").selected	=	true;
			<%			}else if(bean.getIsDeathCertificateHandover().equalsIgnoreCase("NA")){%>
							document.getElementById("isDeathCertificateHandover3").selected	=	true;
			<%			}
					} if(bean.getIsIdBandRemoved()!=null){
						if(bean.getIsIdBandRemoved().equalsIgnoreCase("Yes")){%>
							document.getElementById("isIdBandRemoved1").checked	=	true;
			<%			}else if(bean.getIsIdBandRemoved().equalsIgnoreCase("No")){%>
							document.getElementById("isIdBandRemoved2").checked	=	true;
			<%			}else if(bean.getIsIdBandRemoved().equalsIgnoreCase("NA")){%>
							document.getElementById("isIdBandRemoved3").checked	=	true;
			<%			}
					} if(bean.getIsAllergyBandRemoved()!=null){
						if(bean.getIsAllergyBandRemoved().equalsIgnoreCase("Yes")){%>
							document.getElementById("isAllergyBandRemoved1").checked	=	true;
			<%			}else if(bean.getIsAllergyBandRemoved().equalsIgnoreCase("No")){%>
							document.getElementById("isAllergyBandRemoved2").checked	=	true;
			<%			}else if(bean.getIsAllergyBandRemoved().equalsIgnoreCase("NA")){%>
							document.getElementById("isAllergyBandRemoved3").checked	=	true;
			<%			}
					} if(bean.getIsInvasiveRemoved()!=null){
						if(bean.getIsInvasiveRemoved().equalsIgnoreCase("Yes")){%>
							document.getElementById("isInvasiveRemoved1").checked	=	true;
			<%			}else if(bean.getIsInvasiveRemoved().equalsIgnoreCase("No")){%>
							document.getElementById("isInvasiveRemoved2").checked	=	true;
			<%			}else if(bean.getIsInvasiveRemoved().equalsIgnoreCase("NA")){%>
							document.getElementById("isInvasiveRemoved3").checked	=	true;
			<%			}
					} if(bean.getIsInvestigationHandover()!=null){
						if(bean.getIsInvestigationHandover().equalsIgnoreCase("Yes")){%>
							document.getElementById("isInvestigationHandover1").checked	=	true;
			<%			}else if(bean.getIsInvestigationHandover().equalsIgnoreCase("No")){%>
							document.getElementById("isInvestigationHandover2").checked	=	true;
			<%			}else if(bean.getIsInvestigationHandover().equalsIgnoreCase("NA")){%>
							document.getElementById("isInvestigationHandover3").checked	=	true;
			<%			}
					} if(bean.getIsValuableReturned()!=null){
						if(bean.getIsValuableReturned().equalsIgnoreCase("Yes")){%>
							document.getElementById("isValuableReturned1").checked	=	true;
			<%			}else if(bean.getIsValuableReturned().equalsIgnoreCase("No")){%>
							document.getElementById("isValuableReturned2").checked	=	true;
			<%			}else if(bean.getIsValuableReturned().equalsIgnoreCase("NA")){%>
							document.getElementById("isValuableReturned3").checked	=	true;
			<%			}
					} if(bean.getIsDischargeSummaryHandover()!=null){
						if(bean.getIsDischargeSummaryHandover().equalsIgnoreCase("Yes")){%>
						 radiobuttonvalue= '<%=bean.getIsDischargeSummaryHandover()%>';
						//  alert(radiobuttonvalue);
							document.getElementById("isDischargeSummaryHandover1").checked	=	true;
			<%			}else if(bean.getIsDischargeSummaryHandover().equalsIgnoreCase("No")){%>
							document.getElementById("isDischargeSummaryHandover2").checked	=	true;
							 
			<%			}else if(bean.getIsDischargeSummaryHandover().equalsIgnoreCase("NA")){%>
							document.getElementById("isDischargeSummaryHandover3").checked	=	true;
			<%			}
					} if(bean.getIsDeathSummaryHandover()!=null){
						if(bean.getIsDeathSummaryHandover().equalsIgnoreCase("Yes")){%>
						   radiobuttonForDeath=  '<%=bean.getIsDeathSummaryHandover()%>'
						 
							document.getElementById("isDeathSummaryHandover1").checked	=	true;
			<%			}else if(bean.getIsDeathSummaryHandover().equalsIgnoreCase("No")){%>
							document.getElementById("isDeathSummaryHandover2").checked	=	true;
			<%			}else if(bean.getIsDeathSummaryHandover().equalsIgnoreCase("NA")){%>
							document.getElementById("isDeathSummaryHandover3").checked	=	true;
			<%			}
					} if(bean.getIsDeathCertificateHandover()!=null){
						if(bean.getIsDeathCertificateHandover().equalsIgnoreCase("Yes")){%>
							document.getElementById("isDeathCertificateHandover1").checked	=	true;
			<%			}else if(bean.getIsDeathCertificateHandover().equalsIgnoreCase("No")){%>
							document.getElementById("isDeathCertificateHandover2").checked	=	true;
			<%			}else if(bean.getIsDeathCertificateHandover().equalsIgnoreCase("NA")){%>
							document.getElementById("isDeathCertificateHandover3").checked	=	true;
			<%			}
					} if(bean.getIsDischargeSummaryExplained()!=null){
						if(bean.getIsDischargeSummaryExplained().equalsIgnoreCase("Yes")){%>
							document.getElementById("isDischargeSummaryExplained1").checked	=	true;
			<%			}else if(bean.getIsDischargeSummaryExplained().equalsIgnoreCase("No")){%>
							document.getElementById("isDischargeSummaryExplained2").checked	=	true;
			<%			}else if(bean.getIsDischargeSummaryExplained().equalsIgnoreCase("NA")){%>
							document.getElementById("isDischargeSummaryExplained3").checked	=	true;
			<%			}
					} if(bean.getIsExplainedMedDoseFreq()!=null){
						if(bean.getIsExplainedMedDoseFreq().equalsIgnoreCase("Yes")){%>
							document.getElementById("isExplainedMedDoseFreq1").checked	=	true;
			<%			}else if(bean.getIsExplainedMedDoseFreq().equalsIgnoreCase("No")){%>
							document.getElementById("isExplainedMedDoseFreq2").checked	=	true;
			<%			}else if(bean.getIsExplainedMedDoseFreq().equalsIgnoreCase("NA")){%>
							document.getElementById("isExplainedMedDoseFreq3").checked	=	true;
			<%			}
					} if(bean.getIsWoundDrainsRemoved()!=null){
						if(bean.getIsWoundDrainsRemoved().equalsIgnoreCase("Yes")){%>
							document.getElementById("isWoundDrainsRemoved1").checked	=	true;
			<%			}else if(bean.getIsWoundDrainsRemoved().equalsIgnoreCase("No")){%>
							document.getElementById("isWoundDrainsRemoved2").checked	=	true;
			<%			}else if(bean.getIsWoundDrainsRemoved().equalsIgnoreCase("NA")){%>
							document.getElementById("isWoundDrainsRemoved3").checked	=	true;
			<%			}
					} if(bean.getIsUrinaryCatheterRemoved()!=null){
						if(bean.getIsUrinaryCatheterRemoved().equalsIgnoreCase("Yes")){%>
							document.getElementById("isUrinaryCatheterRemoved1").checked	=	true;
			<%			}else if(bean.getIsUrinaryCatheterRemoved().equalsIgnoreCase("No")){%>
							document.getElementById("isUrinaryCatheterRemoved2").checked	=	true;
			<%			}else if(bean.getIsUrinaryCatheterRemoved().equalsIgnoreCase("NA")){%>
							document.getElementById("isUrinaryCatheterRemoved3").checked	=	true;
			<%			}
					} if(bean.getIsElectrodesRemoved()!=null){
						if(bean.getIsElectrodesRemoved().equalsIgnoreCase("Yes")){%>
							document.getElementById("isElectrodesRemoved1").checked	=	true;
			<%			}else if(bean.getIsElectrodesRemoved().equalsIgnoreCase("No")){%>
							document.getElementById("isElectrodesRemoved2").checked	=	true;
			<%			}else if(bean.getIsElectrodesRemoved().equalsIgnoreCase("NA")){%>
							document.getElementById("isElectrodesRemoved3").checked	=	true;
			<%			}
					} if(bean.getIsPlasterMarksRemoved()!=null){
						if(bean.getIsPlasterMarksRemoved().equalsIgnoreCase("Yes")){%>
							document.getElementById("isPlasterMarksRemoved1").checked	=	true;
			<%			}else if(bean.getIsPlasterMarksRemoved().equalsIgnoreCase("No")){%>
							document.getElementById("isPlasterMarksRemoved2").checked	=	true;
			<%			}else if(bean.getIsPlasterMarksRemoved().equalsIgnoreCase("NA")){%>
							document.getElementById("isPlasterMarksRemoved3").checked	=	true;
			<%			}
					} if(bean.getIsDressingRemovedChanged()!=null){
						if(bean.getIsDressingRemovedChanged().equalsIgnoreCase("Yes")){%>
							document.getElementById("isDressingRemovedChanged1").checked	=	true;
			<%			}else if(bean.getIsDressingRemovedChanged().equalsIgnoreCase("No")){%>
							document.getElementById("isDressingRemovedChanged2").checked	=	true;
			<%			}else if(bean.getIsDressingRemovedChanged().equalsIgnoreCase("NA")){%>
							document.getElementById("isDressingRemovedChanged3").checked	=	true;
			<%			}
					} if(bean.getIsExplainedWoundDressing()!=null){
						if(bean.getIsExplainedWoundDressing().equalsIgnoreCase("Yes")){%>
							document.getElementById("isExplainedWoundDressing1").checked	=	true;
			<%			}else if(bean.getIsExplainedWoundDressing().equalsIgnoreCase("No")){%>
							document.getElementById("isExplainedWoundDressing2").checked	=	true;
			<%			}else if(bean.getIsExplainedWoundDressing().equalsIgnoreCase("NA")){%>
							document.getElementById("isExplainedWoundDressing3").checked	=	true;
			<%			}
					} if(bean.getIsExplainedSafetyMeasures()!=null){
						if(bean.getIsExplainedSafetyMeasures().equalsIgnoreCase("Yes")){%>
							document.getElementById("isExplainedSafetyMeasures1").checked	=	true;
			<%			}else if(bean.getIsExplainedSafetyMeasures().equalsIgnoreCase("No")){%>
							document.getElementById("isExplainedSafetyMeasures2").checked	=	true;
			<%			}else if(bean.getIsExplainedSafetyMeasures().equalsIgnoreCase("NA")){%>
							document.getElementById("isExplainedSafetyMeasures3").checked	=	true;
			<%			}
					} if(bean.getIsMedEquipEducationGiven()!=null){
						if(bean.getIsMedEquipEducationGiven().equalsIgnoreCase("Yes")){%>
							document.getElementById("isMedEquipEducationGiven1").checked	=	true;
			<%			}else if(bean.getIsMedEquipEducationGiven().equalsIgnoreCase("No")){%>
							document.getElementById("isMedEquipEducationGiven2").checked	=	true;
			<%			}else if(bean.getIsMedEquipEducationGiven().equalsIgnoreCase("NA")){%>
							document.getElementById("isMedEquipEducationGiven3").checked	=	true;
			<%			}
					} if(bean.getIsExplainedRehabilitation()!=null){
						if(bean.getIsExplainedRehabilitation().equalsIgnoreCase("Yes")){%>
							document.getElementById("isExplainedRehabilitation1").checked	=	true;
			<%			}else if(bean.getIsExplainedRehabilitation().equalsIgnoreCase("No")){%>
							document.getElementById("isExplainedRehabilitation2").checked	=	true;
			<%			}else if(bean.getIsExplainedRehabilitation().equalsIgnoreCase("NA")){%>
							document.getElementById("isExplainedRehabilitation3").checked	=	true;
			<%			}
					} if(bean.getIsTakeHomeMedicationExpl()!=null){
						if(bean.getIsTakeHomeMedicationExpl().equalsIgnoreCase("Yes")){%>
							document.getElementById("isTakeHomeMedicationExpl1").checked	=	true;
			<%			}else if(bean.getIsTakeHomeMedicationExpl().equalsIgnoreCase("No")){%>
							document.getElementById("isTakeHomeMedicationExpl2").checked	=	true;
			<%			}else if(bean.getIsTakeHomeMedicationExpl().equalsIgnoreCase("NA")){%>
							document.getElementById("isTakeHomeMedicationExpl3").checked	=	true;
			<%			}
					} if(bean.getIsHandedOverCd()!=null){
						if(bean.getIsHandedOverCd().equalsIgnoreCase("Yes")){%>
							document.getElementById("isHandedOverCd1").checked	=	true;
			<%			}else if(bean.getIsHandedOverCd().equalsIgnoreCase("No")){%>
							document.getElementById("isHandedOverCd2").checked	=	true;
			<%			}else if(bean.getIsHandedOverCd().equalsIgnoreCase("NA")){%>
							document.getElementById("isHandedOverCd3").checked	=	true;
			<%			}
					} if(bean.getIsPharmacyReturns()!=null){
						if(bean.getIsPharmacyReturns().equalsIgnoreCase("Yes")){%>
							document.getElementById("isPharmacyReturns1").checked	=	true;
			<%			}else if(bean.getIsPharmacyReturns().equalsIgnoreCase("No")){%>
							document.getElementById("isPharmacyReturns2").checked	=	true;
			<%			}else if(bean.getIsPharmacyReturns().equalsIgnoreCase("NA")){%>
							document.getElementById("isPharmacyReturns3").checked	=	true;
			<%			}
					} if(bean.getIsFollowUpVisits()!=null){
						if(bean.getIsFollowUpVisits().equalsIgnoreCase("Yes")){%>
							document.getElementById("isFollowUpVisits1").checked	=	true;
			<%			}else if(bean.getIsFollowUpVisits().equalsIgnoreCase("No")){%>
							document.getElementById("isFollowUpVisits2").checked	=	true;
			<%			}else if(bean.getIsFollowUpVisits().equalsIgnoreCase("NA")){%>
							document.getElementById("isFollowUpVisits3").checked	=	true;
			<%			}
					} if(bean.getIsEmergencyContactNo()!=null){
						if(bean.getIsEmergencyContactNo().equalsIgnoreCase("Yes")){%>
							document.getElementById("isEmergencyContactNo1").checked	=	true;
			<%			}else if(bean.getIsEmergencyContactNo().equalsIgnoreCase("No")){%>
							document.getElementById("isEmergencyContactNo2").checked	=	true;
			<%			}else if(bean.getIsEmergencyContactNo().equalsIgnoreCase("NA")){%>
							document.getElementById("isEmergencyContactNo3").checked	=	true;
			<%			}
					} if(bean.getIsFollowUpTreatment()!=null){
						if(bean.getIsFollowUpTreatment().equalsIgnoreCase("Yes")){%>
							document.getElementById("isFollowUpTreatment1").checked	=	true;
			<%			}else if(bean.getIsFollowUpTreatment().equalsIgnoreCase("No")){%>
							document.getElementById("isFollowUpTreatment2").checked	=	true;
			<%			}else if(bean.getIsFollowUpTreatment().equalsIgnoreCase("NA")){%>
							document.getElementById("isFollowUpTreatment3").checked	=	true;
			<%			}
					} if(bean.getRemarks() != null) { 	
			            String remarks=bean.getRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
							%>
						var remarksVar= '<%=remarks%>';
						var ss2="'";							
						while(remarksVar.indexOf('>>111>>') != -1){
							remarksVar = remarksVar.replace('>>111>>',ss2 );
						}
						document.getElementById("remarks").value = remarksVar;
			<%		}else{%>
			$('#remarks').val('');
			<%		} if(bean.getOthersSpecify() != null) { 	
			            String othersSpecify=bean.getOthersSpecify().replaceAll("[\r]", "").replaceAll("[\n]", "").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
							%>
						var OthersSpecifyVar= '<%=othersSpecify%>';
						var ss2="'";							
						while(OthersSpecifyVar.indexOf('>>111>>') != -1){
							OthersSpecifyVar = OthersSpecifyVar.replace('>>111>>',ss2 );
						}
						document.getElementById("othersSpecify").value = OthersSpecifyVar;
			<%		}else{%>
			$('#othersSpecify').val('');
			<%		}	%>
 <%				if(request.getAttribute("buttonText") != null) {	
								if(request.getAttribute("buttonText").equals("update")) {	%>
											         				document.getElementById("fetch").disabled	=	true;

 <%}}%>									
									 

				<%}	%>
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
			$(document).ready(function() {
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Discharge CheckList', 
			            message:  '<%=status%>', 
			            timeout:   2000 

			        });
			<%	} %>
				loadValues();
			});	
			
			$('#checkOutPatient').live('click', function (event) {
				if(document.getElementById('checkOutPatient').checked){
					$('<div></div>').appendTo('body')
							.html('<div><h6><br> Do you want to checkout patient?</h6></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									No: function () {
										//$(this).dialog("close");
										document.getElementById('checkOut').value="0";
										document.getElementById('checkOutPatient').checked=false;
                                         $(this).dialog("close");
									},
									Yes: function () {
										$(this).remove();
										document.getElementById('checkOut').value="1";
										document.getElementById('checkOutPatient').checked=true;
									}
								},
								close: function (event, ui) {
									$(this).remove();
								}
							});
				}else{
					$('<div></div>').appendTo('body')
							.html('<div><h6><br> Do you want to deselect checkout patient?</h6></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									No: function () {
										$(this).dialog("close");
										document.getElementById('checkOut').value="1";
										document.getElementById('checkOutPatient').checked=true;
									},
									Yes: function () {
										$(this).remove();
										document.getElementById('checkOut').value="0";
										document.getElementById('checkOutPatient').checked=false;
									}
								},
								close: function (event, ui) {
									$(this).remove();
								}
							});
				}
			});
			
			function handleRadioClick() { 
			if(radiobuttonvalue=='Yes'){
				jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Discharge CheckList', 
			            message:  ' Discharge Summary Handover cannot be No.', 
			            timeout:   2000 
			        });
					document.getElementById("isDischargeSummaryHandover2").checked	=false;
					document.getElementById("isDischargeSummaryHandover1").checked	=true;
				return false  
			}else{
				 if(radiobuttonvalue==undefined){
				 jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Discharge CheckList', 
			            message:  ' Discharge Summary Handover cannot be No.', 
			            timeout:   2000 
			        });
				document.getElementById("isDischargeSummaryHandover2").checked	=false;
				document.getElementById("isDischargeSummaryHandover1").checked	=true;

				return false  
				 }
				
			}}
			function handleRadioClickForDeath() { 
			if(radiobuttonForDeath=='Yes'){
			jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Discharge CheckList', 
			            message:  ' Death Summary Handover cannot be No.', 
			            timeout:   2000 
			        });
				document.getElementById("isDeathSummaryHandover2").checked	=false;
				document.getElementById("isDeathSummaryHandover1").checked	=true;

				return false  
			}else{ 
				 if(radiobuttonForDeath==undefined){
				jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Discharge CheckList', 
			            message:  ' Death Summary Handover cannot be No.', 
			            timeout:   2000 
			        });
				document.getElementById("isDeathSummaryHandover2").checked	=false;
				document.getElementById("isDeathSummaryHandover1").checked	=true;

				return false  
				 }
				
			}}
			
			
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Discharge Checklist</h3>    
				</div>
				<FORM name="insertForm" id="insertForm" action="saveDischargecheckList.do" method="post">
					<table width="100%">
						<tr>
							<td width="50%" align="right">Patient ID <span class="mandatory">*</span></td>
							<td><input type="text" id="patientId"   maxlength="15" name="patientId" class="input_field_medium validate[required]"/>
							    <%				if(request.getAttribute("buttonText") != null) {	
								if(request.getAttribute("buttonText").equals("update")) {	%>
									<input name="fetch" type="button" id="fetch" value="Fetch details..." onclick="set('fetch');"/>
			<%					}
							} else { %>
								&nbsp;<input name="clear" type="reset" id="clear" value="Clear" onclick="refresh();"/><input name="fetch" type="button" id="fetch" value="Fetch details..." onclick="set('fetch');"/>
			<% 				} 	 %>
							</td>
						</tr>
						<tr>
							<td align=right >Patient Name</td>
							<td ><input type="text" id="patientName"  name="patientName" readonly="readonly"/></td>
						</tr>
						<tr>
							<td align=right >Encounter Id</td>
							<td ><input type="text" id="episodeId"  name="episodeId" readonly="readonly"/></td>
						</tr>
						<tr>
							<td align=right>Nurse</td>
							<td ><input type="text" id="nurseId" maxlength="15" name="nurseId" readonly="readonly" value="<%=username %>"/></td>
						</tr>
						<tr>
							<td align=right>Consultant</td>
							<td><input style="width:145px" type="text" id="doctorName" size="15" name="doctorName" readonly /> 
								<input type="hidden" id="doctorId" name="doctorId" />
							</td>
						</tr>
						<tr>
							<td align=right>Department </td>
							<td><input style="width:145px" type="text" id="deptName" size="11" name="deptName" readonly />
								<input type="hidden" id="deptId" name="deptId" />
							</td>
						</tr>
						<tr>
							<td align=right>Nursing Station </td>
							<td><input type="text" id="nursingStation" name="nursingStation" readonly />
							</td>
						</tr>
						<tr>
							<td align=right>Room </td>
							<td><input type="text" id="room" name="room" readonly />
							</td>
						</tr>
						<tr>   
							<td align=right>Bed No. </td>
							<td><input style="width:145px" type="text" id="bedName" size="11" name="bedName" readonly />
								<input type="hidden" id="bedNumber" name="bedNumber" />
							</td>
						</tr>   
						<tr>
							<td align=right>Discharge Checklist Date </td>
							<td><input type="text" id="dischargeDate1" name="dischargeDate1" value="<%=sdf.format(new Date())%>" readonly="readonly"/>
						</tr>
						<tr>
							<td align=right>ID Band Removed</td>
						  	<td><input type="radio" name="isIdBandRemoved" id="isIdBandRemoved1" value="Yes"/> Yes
						 		<input type="radio" name="isIdBandRemoved" id="isIdBandRemoved2" value="No" checked="true"/>	No
								<input type="radio" name="isIdBandRemoved" id="isIdBandRemoved3" value="NA" />NA
							</td>
						</tr>
						<tr>
							<td align=right>Allergy Band Removed</td>
							<td><input type="radio" name="isAllergyBandRemoved" id="isAllergyBandRemoved1" value="Yes"/> Yes
								<input type="radio" name="isAllergyBandRemoved" id="isAllergyBandRemoved2" value="No" checked="true"/> No
								<input type="radio" name="isAllergyBandRemoved" id="isAllergyBandRemoved3" value="NA"/> NA
							</td>
						</tr>
						<tr>
							<td align=right>IV Invasive Removed </td>
							<td><input type="radio" name="isInvasiveRemoved" id="isInvasiveRemoved1" value="Yes"/> Yes
							    <input type="radio" name="isInvasiveRemoved" id="isInvasiveRemoved2" value="No" checked="true"/> No
								<input type="radio" name="isInvasiveRemoved" id="isInvasiveRemoved3" value="NA"/> NA
							</td>
						</tr>
						<tr>
							<td align=right>Investigation Handed over </td>
							<td><input type="radio" name="isInvestigationHandover" id="isInvestigationHandover1" value="Yes"/> Yes
								<input type="radio" name="isInvestigationHandover" id="isInvestigationHandover2" value="No"  checked="true"/> No
								<input type="radio" name="isInvestigationHandover" id="isInvestigationHandover3" value="NA"  /> NA
							</td>
						</tr>
						<tr>
							<td align=right>Valuable Returned </td>
							<td><input type="radio" name="isValuableReturned" id="isValuableReturned1" value="Yes"/> Yes
								<input type="radio" name="isValuableReturned" id="isValuableReturned2" value="No"  checked="true"/> No
								<input type="radio" name="isValuableReturned" id="isValuableReturned3" value="NA" /> NA
							</td>
						</tr>
						<tr>

							<td align=right>Discharge Summary Handover   <span id="mandatorySpan1" class="mandatory">*</span></td>

							<td><input type="radio" name="isDischargeSummaryHandover" id="isDischargeSummaryHandover1" value="Yes"/> Yes
							<input type="radio" name="isDischargeSummaryHandover" id="isDischargeSummaryHandover2" value="No" checked="true" onclick="handleRadioClick()" /> No
								<input type="radio" name="isDischargeSummaryHandover" id="isDischargeSummaryHandover3" value="NA" /> NA
							</td>	
						</tr>
						<tr>
							<td align=right>Death Summary Handover  <span id="mandatorySpan" class="mandatory">*</span> </td>
							<td><input type="radio" name="isDeathSummaryHandover" id="isDeathSummaryHandover1" value="Yes"/> Yes
								<input type="radio" name="isDeathSummaryHandover" id="isDeathSummaryHandover2" value="No" checked="true"  onclick="handleRadioClickForDeath()"  /> No
								<input type="radio" name="isDeathSummaryHandover" id="isDeathSummaryHandover3" value="NA" /> NA
							</td>
						</tr>
						<tr>
							<td align=right>Death Certificate Handover  </td>
							<td><input type="radio" name="isDeathCertificateHandover" id="isDeathCertificateHandover1" value="Yes"/> Yes
								<input type="radio" name="isDeathCertificateHandover" id="isDeathCertificateHandover2" value="No" checked="true"/> No
								<input type="radio" name="isDeathCertificateHandover" id="isDeathCertificateHandover3" value="NA" /> No
							</td>
						</tr>
						<tr>
							<td align=right>Discharge Summary explained  </td>
							<td><input type="radio" name="isDischargeSummaryExplained" id="isDischargeSummaryExplained1" value="Yes"/> Yes
								<input type="radio" name="isDischargeSummaryExplained" id="isDischargeSummaryExplained2" value="No" checked="true"/> No
								<input type="radio" name="isDischargeSummaryExplained" id="isDischargeSummaryExplained3" value="NA" />NA
							</td>
						</tr>
						<tr>
							<td align=right>Explained Medication Dose & Frequency  </td>
							<td><input type="radio" name="isExplainedMedDoseFreq" id="isExplainedMedDoseFreq1" value="Yes"/> Yes
								<input type="radio" name="isExplainedMedDoseFreq" id="isExplainedMedDoseFreq2" value="No" checked="true"/> No
								<input type="radio" name="isExplainedMedDoseFreq" id="isExplainedMedDoseFreq3" value="NA" />NA
							</td>
						</tr>
						<tr>
							<td align=right>Wound Drains Removed </td>
							<td><input type="radio" name="isWoundDrainsRemoved" id="isWoundDrainsRemoved1" value="Yes"/> Yes
								<input type="radio" name="isWoundDrainsRemoved" id="isWoundDrainsRemoved2" value="No" checked="true"/> No
								<input type="radio" name="isWoundDrainsRemoved" id="isWoundDrainsRemoved3" value="NA" />NA
							</td>
						</tr>
						<tr>
							<td align=right>Urinary Catheter removed </td>
							<td><input type="radio" name="isUrinaryCatheterRemoved" id="isUrinaryCatheterRemoved1" value="Yes"/> Yes
								<input type="radio" name="isUrinaryCatheterRemoved" id="isUrinaryCatheterRemoved2" value="No" checked="true"/> No
								<input type="radio" name="isUrinaryCatheterRemoved" id="isUrinaryCatheterRemoved3" value="NA" />NA
							</td>
						</tr>
						<tr>
							<td align=right>Electrodes Removed </td>
							<td><input type="radio" name="isElectrodesRemoved" id="isElectrodesRemoved1" value="Yes"/> Yes
								<input type="radio" name="isElectrodesRemoved" id="isElectrodesRemoved2" value="No" checked="true"/> No
								<input type="radio" name="isElectrodesRemoved" id="isElectrodesRemoved3" value="NA" />NA
							</td>
						</tr>	
						<tr>
							<td align=right>Plaster Marks Removed </td>
							<td><input type="radio" name="isPlasterMarksRemoved" id="isPlasterMarksRemoved1" value="Yes"/> Yes
								<input type="radio" name="isPlasterMarksRemoved" id="isPlasterMarksRemoved2" value="No" checked="true"/> No
								<input type="radio" name="isPlasterMarksRemoved" id="isPlasterMarksRemoved3" value="NA" />NA
							</td>
						</tr>
						<tr>
							<td align=right>Dressing Removed/Changed </td>
							<td><input type="radio" name="isDressingRemovedChanged" id="isDressingRemovedChanged1" value="Yes"/> Yes
								<input type="radio" name="isDressingRemovedChanged" id="isDressingRemovedChanged2" value="No" checked="true"/> No
								<input type="radio" name="isDressingRemovedChanged" id="isDressingRemovedChanged3" value="NA" />NA
							</td>
						</tr>
						<tr>
							<td align=right>Explained Wound Dressing </td>
							<td><input type="radio" name="isExplainedWoundDressing" id="isExplainedWoundDressing1" value="Yes"/> Yes
								<input type="radio" name="isExplainedWoundDressing" id="isExplainedWoundDressing2" value="No" checked="true"/> No
								<input type="radio" name="isExplainedWoundDressing" id="isExplainedWoundDressing3" value="NA" />NA
							</td>
						</tr>
						<tr>
							<td align=right>Explained safety Measures </td>
							<td><input type="radio" name="isExplainedSafetyMeasures" id="isExplainedSafetyMeasures1" value="Yes"/> Yes
								<input type="radio" name="isExplainedSafetyMeasures" id="isExplainedSafetyMeasures2" value="No" checked="true"/> No
								<input type="radio" name="isExplainedSafetyMeasures" id="isExplainedSafetyMeasures3" value="NA" />NA
							</td>
						</tr>
						<tr>
							<td align=right>Medical Equipment Education given </td>
							<td><input type="radio" name="isMedEquipEducationGiven" id="isMedEquipEducationGiven1" value="Yes"/> Yes
								<input type="radio" name="isMedEquipEducationGiven" id="isMedEquipEducationGiven2" value="No" checked="true"/> No
								<input type="radio" name="isMedEquipEducationGiven" id="isMedEquipEducationGiven3" value="NA" />NA
							</td>
						</tr>
						<tr>
							<td align=right>Explained Rehabilitation </td>
							<td><input type="radio" name="isExplainedRehabilitation" id="isExplainedRehabilitation1" value="Yes"/> Yes
								<input type="radio" name="isExplainedRehabilitation" id="isExplainedRehabilitation2" value="No" checked="true"/> No
								<input type="radio" name="isExplainedRehabilitation" id="isExplainedRehabilitation3" value="NA" />NA
							</td>
						</tr>
						<tr>
							<td align=right>Take Home Medications Explained</td>
							<td><input type="radio" name="isTakeHomeMedicationExpl" id="isTakeHomeMedicationExpl1" value="Yes"/> Yes
								<input type="radio" name="isTakeHomeMedicationExpl" id="isTakeHomeMedicationExpl2" value="No" checked="true"/> No
								<input type="radio" name="isTakeHomeMedicationExpl" id="isTakeHomeMedicationExpl3" value="NA" />NA
							</td>
						</tr>
						<tr>
							<td align=right>Handed Over CD </td>
							<td><input type="radio" name="isHandedOverCd" id="isHandedOverCd1" value="Yes"/> Yes
								<input type="radio" name="isHandedOverCd" id="isHandedOverCd2" value="No" checked="true"/> No
								<input type="radio" name="isHandedOverCd" id="isHandedOverCd3" value="NA" />NA
							</td>
						</tr>
						<tr>
							<td align=right>Pharmacy returns </td>
							<td><input type="radio" name="isPharmacyReturns" id="isPharmacyReturns1" value="Yes"/> Yes
								<input type="radio" name="isPharmacyReturns" id="isPharmacyReturns2" value="No" checked="true"/> No
								<input type="radio" name="isPharmacyReturns" id="isPharmacyReturns3" value="NA" />NA
							</td>
						</tr>
						<tr>
							<td align=right>Others Specify</td>
							<td><textarea name="othersSpecify" id="othersSpecify" ></textarea></td>
						</tr>
						<tr>
							<td align=right>Remarks</td>
							<td><textarea name="remarks" id="remarks" ></textarea></td>
						</tr>
						<tr>
							<td align=right ><strong>Patient and family explained about </strong></td>
							<td>&nbsp;</td>
						</tr>
						<tr>
							<td align=right>Follow UP Visits</td>
							<td><input type="radio" name="isFollowUpVisits" id="isFollowUpVisits1" value="Yes"/> Yes
								<input type="radio" name="isFollowUpVisits" id="isFollowUpVisits2" value="No" checked="true"/> No
								<input type="radio" name="isFollowUpVisits" id="isFollowUpVisits3" value="NA" /> NA
							</td>
						</tr>
						<tr>
							<td align=right>Emergency Contact No.</td>
						    <td><input type="radio" name="isEmergencyContactNo" id="isEmergencyContactNo1" value="Yes"/> Yes
								<input type="radio" name="isEmergencyContactNo" id="isEmergencyContactNo2" value="No" checked="true"/> No
								<input type="radio" name="isEmergencyContactNo" id="isEmergencyContactNo3" value="NA" /> NA
							</td>
						</tr>
						<tr>
							<td align=right>Follow UP Treatment  </td>
							<td><input type="radio" name="isFollowUpTreatment" id="isFollowUpTreatment1" value="Yes"/> Yes
						 	    <input type="radio" name="isFollowUpTreatment" id="isFollowUpTreatment2" value="No" checked="true"/> No
								<input type="radio" name="isFollowUpTreatment" id="isFollowUpTreatment3" value="NA"/> NA
							</td>
						<tr>
						<tr>
							<td align=right>Ready to checkout? <span class="mandatory">*</span></td>
							<td><input type="checkbox" name="checkOutPatient" id="checkOutPatient" >
								<input type="hidden" name="checkOut" id="checkOut" value="0"/>
							</td>
						<tr>
						<input type="hidden" name="dischargeStatus" id="dischargeStatus" />
						<th class=tblFooters align=right colSpan=2>
			<%				if(request.getAttribute("buttonText") != null) {	
								if(request.getAttribute("buttonText").equals("update")) {	%>
									<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
									<input name="reset" type="button" value="Reset" id="reset" onclick="loadValues();"/>
									<input type="button" value="View History" onClick="viewHistory()">	
			<%					}
							} else { %>
								<input name="save" type="button" id="save" value="Save" class="addPointerEvents" onclick="set('save');">
								<input name="Reset" type="reset" value="Reset" id="reset" onclick="$('#insertForm').validationEngine('hideAll');"/> 
			<% 				} 	 %>
						</th>
					</table>
					<input type="hidden" id="dispatch" name="dispatch" />					
					<input type="hidden" id="dischargeCheckListId" name="dischargeCheckListId"/>
					<input type="hidden" id="checkTime1" name="checkTime1" />
					<input type="hidden" id="processName" name="processName" value="discharge Check List"/>
					<input type="hidden" id="createdDate1" name="createdDate1" />
					<input type="hidden" id="createdTime1" name="createdTime1" />
					<input type="hidden" id="nurseActivityId" name="nurseActivityId" />
					<input type="hidden" id="isDeath" name="isDeath"/>
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
				</form>
			</div>
		</div>
	</body>