<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="org.hibernate.Session" %>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Hashtable"%>
<%@page import="com.cgsl.neura.bean.AdmissionCheckListTbl"%>
<%@page import="java.util.Date"%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.AdmissionCheckListTbl" scope="page" />
	<head>
		<title>..:: Neura - Admission Checklist ::..</title>
		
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
					source: "ajaxAction.do?dispatch=searchPatient",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$( "#patientId" ).val( ui.item.id );
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			function set(target){				
				document.insertForm.dispatch.value	=	target;				
			}
			function viewHistory(){
				var value=document.getElementById('admissionId').value;
				window.open('changeHistory.jsp?name=Admission Check List ID&id='+value,'127','width=500,height=300')
			}
			function valuablesDescription(obj){
				if(obj=="Yes"){
					document.getElementById("valueble").style.display	=	"table-row";
				}else{
					document.getElementById("valueble").style.display	=	"none";
				}
		    }
			window.onload = function(){
			<%	if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'AdmissionCheckList', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} %>
			}	
			
			function resetValues() {
				document.getElementById("valuable2").click();
			}
			
			function loadValues() {
	 		<%	if(request.getAttribute("nurseadmissionchecklist")!=null){
					bean =(AdmissionCheckListTbl)request.getAttribute("nurseadmissionchecklist");
						if(bean.getPatientDetailsTbl() != null) { %>
							document.getElementById("patientId").value		=	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
			<%		    } 
						if(bean.getEpisodeDetailsTbl()!= null) { %>
							document.getElementById("episodeId").value		=	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
			<%		    } 
					    if(bean.getEmpDetailsTbl()!= null) { 
							String fname	= 	"";
							String mname 	= 	"";
							String lname 	= 	"";
							if(bean.getEmpDetailsTbl().getFirstName()!=null){
								 fname= bean.getEmpDetailsTbl().getFirstName();
							}
							if(bean.getEmpDetailsTbl().getMiddleName()!=null){
								 mname =bean.getEmpDetailsTbl().getMiddleName();
							}
							if(bean.getEmpDetailsTbl().getLastName()!=null){
								lname = bean.getEmpDetailsTbl().getLastName();
							}		%>
							document.getElementById("doctorName").value		=	'<%=fname +" "+mname+" "+lname %>';
							document.getElementById("doctorId").value		=	'<%=bean.getEmpDetailsTbl().getEmployeeId()%>';
			<%		    }if(bean.getMasterBedTbl()!= null) { %>
							document.getElementById("bedName").value		=	'<%=bean.getMasterBedTbl().getBedName()%>';
							document.getElementById("bedNumber").value		=	'<%=bean.getMasterBedTbl().getBedId()%>';
			<%		    }%>
					    document.getElementById("admissionId").value		=	'<%=bean.getAdmissionCheckListId()%>';
			<%		    if(bean.getCreatedDate()!=null) {			%>
							document.getElementById("createdDate1").value	=	'<%=bean.getCreatedDate()%>';
			<%		    } if(bean.getCreatedTime()!=null) {	%>
							document.getElementById("createdTime1").value	=	'<%=bean.getCreatedTime()%>';
			<%		    } if(bean.getCheckListTime()!=null) {	%>
							document.getElementById("checkTime1").value		=	'<%=bean.getCheckListTime()%>';
			<%			}if(bean.getIdentificationBand()!=null && !bean.getIdentificationBand().equalsIgnoreCase("0")){%>
							document.getElementById("identificationBand").checked = true;
			<%			}else{%>
							document.getElementById("identificationBand").checked = false;
			<%			}if(bean.getConsentForAdmissionRx()!=null && !bean.getConsentForAdmissionRx().equalsIgnoreCase("0")){%>
							document.getElementById("consentForAdmissionRx").checked = true;
			<%			}else{%>
							document.getElementById("consentForAdmissionRx").checked = false;
			<%			}if(bean.getPatientVulnerable()!=null && !bean.getPatientVulnerable().equalsIgnoreCase("0")){%>
							document.getElementById("patientVulnerable").checked = true;
			<%			}else{%>
							document.getElementById("patientVulnerable").checked = false;
			<%			}if(bean.getHistPhysAssessment()!=null && !bean.getHistPhysAssessment().equalsIgnoreCase("0")){%>
							document.getElementById("histPhysAssessment").checked = true;
			<%			}else{%>
							document.getElementById("histPhysAssessment").checked = false;
			<%			}if(bean.getInpatientGuideBook()!=null && !bean.getInpatientGuideBook().equalsIgnoreCase("0")){%>
							document.getElementById("inpatientGuideBook").checked = true;
			<%			}else{%>
							document.getElementById("inpatientGuideBook").checked = false;
			<%			}if(bean.getPatientRightsExplained()!=null && !bean.getPatientRightsExplained().equalsIgnoreCase("0")){%>
							document.getElementById("patientRightsExplained").checked = true;
			<%			}else{%>
							document.getElementById("patientRightsExplained").checked = false;
			<%			}if(bean.getPatRespExplained()!=null && !bean.getPatRespExplained().equalsIgnoreCase("0")){%>
							document.getElementById("patRespExplained").checked = true;
			<%			}else{%>
							document.getElementById("patRespExplained").checked = false;
			<%			}if(bean.getPainAssessRecorded()!=null && !bean.getPainAssessRecorded().equalsIgnoreCase("0")){%>
							document.getElementById("painAssessRecorded").checked = true;
			<%			}else{%>
							document.getElementById("painAssessRecorded").checked = false;
			<%			}if(bean.getPtAwareSurroundings()!=null && !bean.getPtAwareSurroundings().equalsIgnoreCase("0")){%>
							document.getElementById("ptAwareSurroundings").checked = true;
			<%			}else{%>
							document.getElementById("ptAwareSurroundings").checked = false;
			<%			}if(bean.getExplainedSafetyMeasures()!=null && !bean.getExplainedSafetyMeasures().equalsIgnoreCase("0")){%>
							document.getElementById("explainedSafetyMeasures").checked = true;
			<%			}else{%>
							document.getElementById("explainedSafetyMeasures").checked = false;
			<%			}if(bean.getThermometerIndented()!=null && !bean.getThermometerIndented().equalsIgnoreCase("0")){%>
							document.getElementById("thermometerIndented").checked = true;
			<%			}else{%>
							document.getElementById("thermometerIndented").checked = false;
			<%			}if(bean.getRemarks()!=null){
							String remarks	=	"";
							remarks = bean.getRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");%>
							var remarks1 = "<%=remarks%>";
							while(remarks1.contains('br/>')) {
								remarks1 = remarks1.replace('<br/>', '\n');
							}
							document.getElementById("remarks").value = remarks1;
			<%			}
				}%>
			}
			$(document).ready(function(){
				$('#insertForm').validationEngine();
				loadValues();
			});
			
		</script>
	</head>
	<%	ArrayList bannerlist = new ArrayList();
		if(request.getAttribute("Banner")!=null){
			String str = request.getAttribute("Banner").toString();
			javax.servlet.http.HttpSession sess = request.getSession(false);
			if(sess.getAttribute("BannerList")!=null){
				bannerlist =(ArrayList)sess.getAttribute("BannerList");
				if(str.equalsIgnoreCase("NursingAdmissionList")&& bannerlist.size()>0){	}
			}
		}	%>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Admission Check List</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="addnurseadmissioncheck.do" method=post>
					<table width="100%">
						<tr>
							<td width="50%" align="right">Patient ID <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="hidden" id="admissionId" size="14" maxlength="14" name="admissionId"/>
								<!--<input type="hidden" id="hpatientId" size="14" maxlength="14" name="hpatientId"/>-->
								<% if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("update")){	%>
									<input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" readOnly />
								<% }else{ %>
									<input type="text"  id="patientId" name="patientId" class="input_field_medium validate[required]" />
									<input name="fetch" type="submit" id="fetch" value="Fetch details" onclick="set('fetch');"/>
								<%	} %>							
								
							</td>
						</tr>
						<input type="hidden" id="checkTime1" name="checkTime1" />
						<input type="hidden" id="processName" name="processName"  value="Admission Check List"/>
						<input type="hidden" id="createdDate1" name="createdDate1" />
						<!--<input type="hidden" id="bedDate1" name="bedDate1" />-->
						<input type="hidden" id="createdTime1" name="createdTime1" />
						<input type="hidden" id="nurseActivityId" name="nurseActivityId" />
						<tr>
							<td align="right">Episode ID <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium" id="episodeId" maxlength="14" name="episodeId" readonly />&nbsp;</td>
						</tr> 
						<tr>
							<td align="right"><input  type="checkbox" id="identificationBand" name="identificationBand" /></td>
							<td align="left">Identification Band </td>
						</tr>
						<tr>
							<td align="right"><input type="checkbox" id="consentForAdmissionRx" name="consentForAdmissionRx" /></td>
							<td align="left">Consent for Admission & Rx </td>
						</tr>
						<tr>
							<td align="right"><input type="checkbox" id="patientVulnerable" name="patientVulnerable" /></td>
							<td align="left">Is the patient vulnerable? </td>
						</tr>
						<tr>
							<td align="right"><input type="checkbox" id="histPhysAssessment" name="histPhysAssessment" /></td>
							<td align="left">History & Physical Assessment </td>
						</tr>
						<tr>
							<td align="right"><input type="checkbox" id="inpatientGuideBook" name="inpatientGuideBook" /></td>
							<td align="left">Inpatient guide book given </td>
						</tr>
						<tr>
							<td align="right"><input type="checkbox" id="patientRightsExplained" name="patientRightsExplained" /></td>
							<td align="left">Patient  rights explained </td>
						</tr>
						<tr>
							<td align="right"><input type="checkbox" id="patRespExplained" name="patRespExplained" /></td>
							<td align="left">Pt responisibility explained </td>
						</tr>
						<tr>
							<td align="right"><input type="checkbox" id="painAssessRecorded" name="painAssessRecorded" /></td>
							<td align="left">Pain assessment recorded </td>
						</tr>
						<tr>
							<td align="right"><input type="checkbox" id="ptAwareSurroundings" name="ptAwareSurroundings" /></td>
							<td align="left">Pt made aware of surroundings </td>
						</tr>
						<tr>
							<td align="right"><input type="checkbox" id="explainedSafetyMeasures" name="explainedSafetyMeasures" /></td>
							<td align="left">Explained safety measures </td>
						</tr>
						<tr>
							<td align="right"><input type="checkbox" id="thermometerIndented" name="thermometerIndented" /></td>
							<td align="left">Thermometer indented </td>
						</tr>
						<tr>
							<td align="right">Remarks  </td>
							<td align="left"><textarea name="remarks" id="remarks"></textarea></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="5">
				<%				if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){	%>
										<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
										<input type="button" name="reset" id="reset" value="Reset" onclick="loadValues();" />
										<INPUT type="button" value="View History" onClick="viewHistory()" />
				<%			        }
								} else {	%>
									<input name="add" type="submit" id="add" value="Save" onclick="set('save');"/>
									<input type="reset" name="reset" id="reset" value="Reset" onclick="$('#insertForm').validationEngine('hide');resetValues();"/>
				<%     			}  	%>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="bedName" id="bedName"/> 
								<input type="hidden" name="bedNumber" id="bedNumber"/> 
								<input type="hidden" name="doctorName" id="doctorName"/> 
								<input type="hidden" name="doctorId" id="doctorId"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>	
	</body>
