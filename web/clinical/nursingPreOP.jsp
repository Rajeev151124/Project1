<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.NursingPreOpTbl" %>
<%@ page import="com.cgsl.neura.bean.OtShedulingTbl" %>
<%@ page import="com.cgsl.neura.bean.PreAnesthesiaCheckupTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.NursingPreOpTbl" scope="page" />
<jsp:useBean id="otScheduleForm" class="com.cgsl.neura.bean.OtShedulingTbl" scope="page" />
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
			
			function displayNPOFields(val) {
				if(val) {
					document.getElementById("npo1").style.display = "table-row";
					document.getElementById("npo2").style.display = "table-row";
					document.getElementById("npo3").style.display = "table-row";
				} else {
					document.getElementById("npo1").style.display = "none";
					document.getElementById("npo2").style.display = "none";
					document.getElementById("npo3").style.display = "none";
				}	
			}
			
			function displayLifeSupportFields(val) {
				if(val == "true") {
					document.getElementById("lsm1").style.display = "table-row";
					document.getElementById("lsm2").style.display = "table-row";
					document.getElementById("lsm3").style.display = "table-row";
				} else {
					document.getElementById("lsm1").style.display = "none";
					document.getElementById("lsm2").style.display = "none";
					document.getElementById("lsm3").style.display = "none";
				}	
			}
			
			function removeSaveValidations() {
				$('#episodeId').removeClass('validate[required]');
				$('#pacId').removeClass('validate[required]');
				$('#procedure').removeClass('validate[required]');
				$('#surgeon').removeClass('validate[required]');
				$('#anesthetist').removeClass('validate[required]');
			}
			
			function addSaveValidations() {
				var formStatus = $('#saveForm').validationEngine('validate');
				if(formStatus) {
					$('#episodeId').addClass('validate[required]');
					$('#pacId').addClass('validate[required]');
					$('#procedure').addClass('validate[required]');
					$('#surgeon').addClass('validate[required]');
					$('#anesthetist').addClass('validate[required]');
				}
			}		
			
			function loadValues() {
				document.getElementById("npoStartDate").value				=	'<%=util.convertDateFormat1(util.getCurrentDate(),"yyyy-mm-dd","dd/mm/yyyy")%>';
		<%		if(request.getAttribute("pacBean") != null) {
					pacForm 			=	(PreAnesthesiaCheckupTbl) request.getAttribute("pacBean"); 	%>
					document.getElementById("pacId").value					=	'<%=pacForm.getPacId()%>';
					document.getElementById("episodeId").value				=	'<%=pacForm.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById("procedureId").value			=	'<%=pacForm.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()%>';
					document.getElementById("procedure").value				=	'<%=pacForm.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()%>';
					document.getElementById("opDate").value					=	'<%=util.convertDateFormat(pacForm.getOperationDate())%>';
					document.getElementById("anesthetistId").value			=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblByAnesthetisticId().getEmployeeId()%>';
					document.getElementById("anesthetist").value			=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblByAnesthetisticId().getFirstName()%>';
					document.getElementById("surgeonId").value				=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblBySurgeonId().getEmployeeId()%>';
					document.getElementById("surgeon").value				=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblBySurgeonId().getFirstName()%>';
					document.getElementById("nurseId").value				=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblByNurseId().getEmployeeId()%>';
		<%		} if(request.getAttribute("formBean") != null) {
					form 						=	(NursingPreOpTbl) request.getAttribute("formBean"); %>
					document.getElementById("preOpId").value				=	'<%=form.getPreOpId()%>';
					document.getElementById("patientId").value				=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
		<%			if(form.getPartPreparation() != null) { %>			
						$("select[name='partPreparation'] option[value='<%=form.getPartPreparation()%>']").attr("selected", true);
		<%			} if(form.isIsNpo()) {					%>
						document.getElementById("npo").click();	
		<%				if(form.getStartDate() != null) {	%>
							document.getElementById("npoStartDate").value	=	'<%=util.convertDateFormat1(form.getStartDate().toString(),"yyyy-mm-dd","dd/mm/yyyy")%>';
		<%				} 
						SimpleDateFormat sdf1 	= 	new SimpleDateFormat("HH:mm:ss");
						int frmHrs 				= 	0;
						int frmMins 			=	0;
						int toHrs 				= 	0;
						int toMins				=	0;	
						if(form.getStartTime() != null && !form.getStartTime().equals("")) {			   
							String time 		=  sdf1.format(form.getStartTime());
							if(!time.equals("") && time != null) {
								String t[] 		= 	time.split(":");
								
								frmHrs 			= 	Integer.parseInt(t[0]);
								frmMins 		= 	Integer.parseInt(t[1]); %>
								$("select[name='fromHour'] option[value='<%=frmHrs%>']").attr("selected", true);
								$("select[name='fromMin'] option[value='<%=frmMins%>']").attr("selected", true);
		<%					}
						}
						if(form.isIsAllowedSipsOfWater()) {	%>
							document.getElementById("allowedwater1").click();	
		<%				} else {							%>
							document.getElementById("allowedwater2").click();	
		<%				}					
					} if(form.getBowelWash() != null) { 	%>			
						$("select[name='enemaBowelWash'] option[value='<%=form.getBowelWash()%>']").attr("selected", true);
		<%			} if(form.isIsValuableRemoved()) {		%>
						document.getElementById("valuablesRemoved1").click();
		<%			} else { 								%>
						document.getElementById("valuablesRemoved2").click()
		<%			} if(form.isIsPatientOnLifeSupportMachine()) {	%>
						document.getElementById("lifeSupportMachine1").click();
		<%				if(form.isIsVentilator()) {			%>
							document.getElementById("ventilator1").click();
		<%				} else { 							%>
							document.getElementById("ventilator2").click()
		<%				} if(form.isIsIabp()) {				%>
							document.getElementById("iabp1").click();
		<%				} else { 							%>
							document.getElementById("iabp2").click()
		<%				} if(form.isIsBipap()) {			%>
							document.getElementById("bipap1").click();
		<%				} else { 							%>
							document.getElementById("bipap2").click()
		<%				}			
					} else {								%>	
						document.getElementById("lifeSupportMachine2").click();
		<%			} if(form.isIsTracheostomy()) {			%>
						document.getElementById("tracheostomy1").click();
		<%			} else {								%>
						document.getElementById("tracheostomy2").click()
		<%			} if(form.isIsTractionsPo()) {			%>
						document.getElementById("tractionsPop1").click();
		<%			} else { 								%>
						document.getElementById("tractionsPop2").click()
		<%			} if(form.isIsDrains()) {				%>
						document.getElementById("drains1").click();
		<%			} else { 								%>
						document.getElementById("drains2").click()
		<%			} if(form.isIsUrinaryCatheter()) {		%>
						document.getElementById("urinaryCatheter1").click();
		<%			} else { 								%>
						document.getElementById("urinaryCatheter2").click()
		<%			} if(form.isIsPacemaker()) {			%>
						document.getElementById("paceMaker1").click();
		<%			} else { 								%>
						document.getElementById("paceMaker2").click()
		<%			} if(form.isIsOthers()) {				%>
						document.getElementById("others1").click();
		<%			} else { 								%>
						document.getElementById("others2").click()
		<%			} if(form.getComments() != null) { 		%>
						document.getElementById("comments").value	=	'<%=form.getComments()%>';
		<%			}
				}	%>
			}
			
			$(document).ready(function () {
				$('#saveForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Nursing PreOP', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} 	%>	
				loadValues();
			});
			
			function viewHistory(){
				var value=document.getElementById('preOpId').value;
				window.open('changeHistory.jsp?name=Nursing PreOp ID&id='+value,'127','width=500,height=300')
			}
			
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Nursing PreOP</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="nursingPreOPAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="23%" align="right">Patient Id <span class="mandatory">*</span></td>
							<td width="30%"><input  type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" readOnly />
								<a href="javascript:PopupCenter('patientOTSFS.jsp','111',835,650,'search');">
									<img border="0" src="images/icon_sfs.gif" class="icon">
								</a>
								<input type="submit" id="fetch" name="fetch" value="Fetch ..." onClick="removeSaveValidations();set('fetchNursingPreOP');"/>
							</td>
							<td width="19%" align="right">Episode Id <span class="mandatory">*</span></td>
							<td width="28%"><input type="text" class="input_field_medium validate[required]" id="episodeId" name="episodeId" readOnly />&nbsp;</td>
						</tr>
						<tr>
							<td align="right">PAC Id <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_large validate[required]" id="pacId" name="pacId" readOnly /></td>
							<td align="right">Procedure <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required]" id="procedure" name="procedure" readOnly />&nbsp;</td>
						</tr>
						<tr>
							<td align="right">Surgeon <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required]" id="surgeon" name="surgeon" readOnly /></td>
							<td align="right">Anesthetist <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required]" id="anesthetist" name="anesthetist" readOnly /></td>
						</tr>
						<tr><td colspan="4">&nbsp;</td></tr>
						<tr>
							<td align="right" colspan="2">Part Preparation</td>
							<td colspan="2">
								<select id="partPreparation" name="partPreparation" class="input_field_mdropdown">
									<option></option>               
									<option value="NECK TO THIGH">NECK TO THIGH </option>
									<option value="NIPPLE TO THIGH">NIPPLE TO THIGH </option>
									<option value="SHOULDER TO THIGH">SHOULDER TO THIGH </option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">NPO</td>
							<td colspan="2">
								<input type="checkbox" id="npo" name="npo" onclick="displayNPOFields(this.checked)"/>
							</td>
						</tr>
						<tr id="npo1" style="display:none;">
							<td align="right" colspan="2">Start Date</td>
							<td colspan="2">
								<input type="text" id="npoStartDate" name="npoStartDate" class="input_field_medium" value="" readOnly />
							</td>
						</tr>
						<tr	id="npo2" style="display:none;">
					<% 		String s1		=	"";		
							String s2		=	"";		%>	
							<td align="right" colspan="2">Start Time</td>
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
						<tr id="npo3" style="display:none;">
							<td align="right" colspan="2">Allowed Sips of Water</td>
							<td colspan="2">
								<input type="radio" name="allowedwater" id="allowedwater1" value="true"/> Yes
								<input type="radio" name="allowedwater" id="allowedwater2" value="false" checked/> No 
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">Enema/Bowel Wash</td>
							<td colspan="2">
								<select id="enemaBowelWash" name="enemaBowelWash" class="input_field_mdropdown">
									<option></option>               
									<option value="SOAP WATER ENEMA">SOAP WATER ENEMA</option>
									<option value="PROCTOLYSS ENEMA">PROCTOLYSS ENEMA</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">Valuables/Belongings Removed</td>
							<td colspan="2">
								<input type="radio" name="valuablesRemoved" id="valuablesRemoved1" value="true"/> Yes
								<input type="radio" name="valuablesRemoved" id="valuablesRemoved2" value="false" checked/> No
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">Is Patient On Life Support Machine</td>
							<td colspan="2">
								<input type="radio" name="lifeSupportMachine" id="lifeSupportMachine1" value="true" onclick="displayLifeSupportFields(this.value)"/> Yes
								<input type="radio" name="lifeSupportMachine" id="lifeSupportMachine2" value="false" onclick="displayLifeSupportFields(this.value)" checked/> No
							</td>
						</tr>
						<tr id="lsm1" style="display:none;">
							<td align="right" colspan="2">Ventilator</td>
							<td colspan="2">
								<input type="radio" name="ventilator" id="ventilator1" value="true"/> Yes
								<input type="radio" name="ventilator" id="ventilator2" value="false" checked/> No
							</td>
						</tr>
						<tr id="lsm2" style="display:none;">
							<td align="right" colspan="2">IABP</td>
							<td colspan="2">
								<input type="radio" name="iabp" id="iabp1" value="true"/> Yes
								<input type="radio" name="iabp" id="iabp2" value="false" checked/> No
							</td>
						</tr>
						<tr id="lsm3" style="display:none;">
							<td align="right" colspan="2">BIPAP</td>
							<td colspan="2">
								<input type="radio" name="bipap" id="bipap1" value="true"/> Yes
								<input type="radio" name="bipap" id="bipap2" value="false" checked/> No
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">Tracheostomy</td>
							<td colspan="2">
								<input type="radio" name="tracheostomy" id="tracheostomy1" value="true"/> Yes
								<input type="radio" name="tracheostomy" id="tracheostomy2" value="false" checked/> No
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">Tractions/POP</td>
							<td colspan="2">
								<input type="radio" name="tractionsPop" id="tractionsPop1" value="true"/> Yes
								<input type="radio" name="tractionsPop" id="tractionsPop2" value="false" checked/> No
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">Drains</td>
							<td colspan="2">
								<input type="radio" name="drains" id="drains1" value="true"/> Yes
								<input type="radio" name="drains" id="drains2" value="false" checked/> No
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">Urinary Catheter</td>
							<td colspan="2">
								<input type="radio" name="urinaryCatheter" id="urinaryCatheter1" value="true"/> Yes
								<input type="radio" name="urinaryCatheter" id="urinaryCatheter2" value="false" checked/> No
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">PaceMaker</td>
							<td colspan="2">
								<input type="radio" name="paceMaker" id="paceMaker1" value="true"/> Yes
								<input type="radio" name="paceMaker" id="paceMaker2" value="false" checked/> No
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">Others</td>
							<td colspan="2">
								<input type="radio" name="others" id="others1" value="true"/> Yes
								<input type="radio" name="others" id="others2" value="false" checked/> No
							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">Comments</td>
							<td colspan="2"><textarea id="comments" name="comments" style="border: outset;overflow:auto;" class="input_field_color" cols="25" rows="4"></textarea></td>
						</tr>
						<tr>
							<th align="right" colspan="5">
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="addSaveValidations();set('updateNursingPreOP');" />
										<input type="button" name="reset" id="reset" value="Reset" onclick="loadValues();$('#saveForm').validationEngine('hide');" >
										<input type="button" value="View History" onClick="viewHistory()"/>
				<%					}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="addSaveValidations();set('saveNursingPreOP')" />
									<input type="reset" name="reset" id="reset" value="Reset" onclick="$('#saveForm').validationEngine('hide');" >
				<% 				}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="preOpId" name="preOpId"/>
								<input type="hidden" id="procedureId" name="procedureId"/>
								<input type="hidden" id="anesthetistId" name="anesthetistId"/>
								<input type="hidden" id="surgeonId" name="surgeonId"/>
								<input type="hidden" id="nurseId" name="nurseId"/>
								<input type="hidden" id="opDate" name="opDate"/>
								<input type="hidden" id="processName" name="processName" value="NursingPreOp"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>