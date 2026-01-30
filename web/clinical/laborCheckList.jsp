<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.bean.LaborCheckListTbl"%>
<%@page import="java.util.Date"%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.LaborCheckListTbl" scope="page" />
	<head>
<style>
	
	 .pointerEvents{
                pointer-events:none !important;
                }
	</style>
		<title>..:: Neura - Labour CheckList ::..</title>
		
		<script>
		

function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 6000);
				document.saveForm.dispatch.value=target;
			}
			function setValue(val,val1){
				window.opener.GetValueFromChild(val,val1);
                 //  alert(val+"============"+val1)
				window.close();
			}
			
			function viewHistory(){
				var value=document.getElementById("laborCheckListId").value;
				window.open('changeHistory.jsp?name=Labour Check List ID&id='+value+'&tableName=labor_check_list_tbl','127','width=500,height=300')
			}
			
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,gender,EpsiodeDate,Status,dept,deptId) {				
				document.getElementById("patientId").value=id;
				document.getElementById("episodeId").value=episodeId;
				document.getElementById("deptName").value=dept;
				document.getElementById("deptId").value=deptId;
				document.getElementById("patientId").focus();
			}
			
			function MM_openBrWindow(theURL,winName,features) { //v2.0
			    window.open(theURL,winName,features);
			}
			
			window.onload = function(){
			<%	if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   %>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'LaborCheckList', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} %>
			}	
			
			function loadValues() {
			<%	if(request.getAttribute("checklist")!=null){
					bean =(LaborCheckListTbl)request.getAttribute("checklist");
					    if(bean.getLaborCheckListId()!=null && !bean.getLaborCheckListId().equals("")){ %>
					    	  document.getElementById("laborCheckListId").value		=	'<%=bean.getLaborCheckListId()%>'; 
				 	  <%}
						if(bean.getPatientDetailsTbl() != null) { %>
							document.getElementById("patientId").value		=	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
			<%		    } 
						if(bean.getEpisodeDetailsTbl()!= null) { %>
							document.getElementById("episodeId").value		=	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
			<%		    } 
					    if(bean.getEmpDetailsTblByNurseId()!= null) { 
							String fname	= 	"";
							String mname 	= 	"";
							String lname 	= 	"";
							if(bean.getEmpDetailsTblByNurseId().getFirstName()!=null){
								 fname= bean.getEmpDetailsTblByNurseId().getFirstName();
							}
							if(bean.getEmpDetailsTblByNurseId().getMiddleName()!=null){
								 mname =bean.getEmpDetailsTblByNurseId().getMiddleName();
							}
							if(bean.getEmpDetailsTblByNurseId().getLastName()!=null){
								lname = bean.getEmpDetailsTblByNurseId().getLastName();
							}		%>
							document.getElementById("staffName").value		=	'<%=fname +" "+mname+" "+lname %>';
							document.getElementById("staffId").value		=	'<%=bean.getEmpDetailsTblByNurseId().getEmployeeId()%>';
			<%		    } 
					    if(bean.getEmpDetailsTblByConsultantId()!= null) { %>
							document.getElementById("doctorId").value		=	'<%=bean.getEmpDetailsTblByConsultantId().getEmployeeId()%>';
			<%		    } 
					    if(bean.getMasterDepartmentTbl()!= null) { %>
							document.getElementById("deptName").value		=	'<%=bean.getMasterDepartmentTbl().getDepartmentDesc()%>';
							document.getElementById("deptId").value			=	'<%=bean.getMasterDepartmentTbl().getDeptId()%>';
			<%		    } if(bean.getMasterNursingStationTbl()!= null) { %>
							document.getElementById("wardId").value			=	'<%=bean.getMasterNursingStationTbl().getNursingStationId()%>';
			<%		    } if(bean.getMasterBedTbl()!= null) { %>
							document.getElementById("bedId").value		=	'<%=bean.getMasterBedTbl().getBedId()%>';
			<%		    } if(bean.getGeneratedDate()!=null) {			%>
							document.getElementById("generatedDate1").value	=	'<%=bean.getGeneratedDate()%>';
			<%		    } if(bean.getGeneratedTime()!=null) {	%>
							document.getElementById("generatedTime1").value	=	'<%=bean.getGeneratedTime()%>';
			<%		    } if(bean.getIsIdBandOn()) { %>
							document.getElementById("isIdBandOn1").click();
			<%			} else {	%>
							document.getElementById("isIdBandOn2").click();
			<%			} if(bean.getIsAllergyBandOn()) { %>
							document.getElementById("isAllergyBandOn1").click();
			<%			} else {	%>
							document.getElementById("isAllergyBandOn2").click();
			<%			} if(bean.getIsBowelWashGiven()) { %>
							document.getElementById("isBowelWashGiven1").click();
			<%			} else {	%>
							document.getElementById("isBowelWashGiven2").click();
			<%			} if(bean.getIsNillPerOral()) { %>
							document.getElementById("isNillPerOral1").click();
			<%			} else {	%>
							document.getElementById("isNillPerOral2").click();
			<%			} if(bean.getIsPartPreparationDone()) { %>
							document.getElementById("isPartPreparationDone1").click();
			<%			} else {	%>
							document.getElementById("isPartPreparationDone2").click();
			<%			} if(bean.getIsTrueLaborPainsOccured()) { %>
							document.getElementById("isTrueLaborPainsOccured1").click();
			<%			} else {	%>
							document.getElementById("isTrueLaborPainsOccured2").click();
			<%			} if(bean.getIsValuableRemoved()) { %>
							document.getElementById("isValuableRemoved1").click();
			<%			} else {	%>
							document.getElementById("isValuableRemoved2").click();
			<%			} if(bean.getIsImmunizationDone()) { %>
							document.getElementById("isImmunizationDone1").click();
			<%			} else {	%>
							document.getElementById("isImmunizationDone2").click();
			<%			} if(bean.getRemarks()!=null && !bean.getRemarks().equals("")) { 
			String str1=bean.getRemarks().replace("\"", "");
			%>
				var remarkDesc = "<%=str1.replaceAll("[\r]", "").replaceAll("[\n]", "<br/>")%>";
							while(remarkDesc.includes('br/>')) {
								remarkDesc = remarkDesc.replace('<br/>', '\n');
							}
							document.getElementById("remarks").value=remarkDesc;
			<%			}else{%>
								document.getElementById("remarks").value="";
						<%}
					}%>
					
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			<%  String nurse 	= 	"";
			    String nurseID	=	"";
				HttpSession session1=request.getSession(false);
				if(session1.getAttribute("name")!=null) {
					nurse  = (String)session1.getAttribute("name");
				} if(session1.getAttribute("empID")!=null) {
					nurseID  = session1.getAttribute("empID").toString();
				} %> 
				
			$(document).ready(function(){
				$('#saveForm').validationEngine();
				loadValues();
			});
			
			function removeValidations() {
				$('#episodeId').removeClass('validate[required]');
			}
			
			
		</script>
	</head>
	
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Labour Checklist</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="laborChecklistActionSave.do" method=post>
					<table width="100%">
						<tr>
							<td width="50%" align="right">Patient ID <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="hidden" id="laborCheckListId" size="15" maxlength="14" name="laborCheckListId"/>
								<input type="hidden" id="hpatientId" size="14" maxlength="14" name="hpatientId"/>
								<% if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("update")){	%>
									<input type="text" id="patientId" name="patientId" size="15"  maxlength="14" class="input_field_medium validate[required]" readOnly/>
								<% }else{ %>
									<input type="text"  id="patientId" name="patientId" size="15" maxlength="15" class="input_field_medium validate[required]" readOnly/>
										<a href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); ">
												<img border="0" src="images/icon_sfs.gif" class="icon">
										</a>
										<input name="fetch" style="display:none;" type="submit" id="fetch" value="Fetch details..." onclick="set('fetch');removeValidations();"/>
								<%	} %>							
								
							</td>
						</tr>
						<input type="hidden" id="checkTime1" size="11" name="checkTime1" />
						<input type="hidden" id="processName" size="25" name="processName"  value="Labor Check List"/>
						<input type="hidden" id="createdDate1" size="15" name="createdDate1" />
						<input type="hidden" id="bedDate1" size="15" name="bedDate1" />
						<input type="hidden" id="createdTime1" size="11" name="createdTime1" />
						<input type="hidden" id="nurseActivityId" size="11" name="nurseActivityId" />
						
						<input type="hidden" id="generatedDate1" size="15" name="generatedDate1" />
						<input type="hidden" id="generatedTime1" size="11" name="generatedTime1" />
						<input type="hidden" id="wardId" size="11" name="wardId" />
						<input type="hidden" id="bedId" size="11" name="bedId" />
						<input type="hidden" id="doctorId" size="11" name="doctorId" />
						
						<tr>
							<td align="right">Episode ID <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required]" id="episodeId" size="15" maxlength="14" name="episodeId" readonly />&nbsp;</td>
						</tr> 
						<tr>
							<td align="right">Staff Name </td>
							<td><input type="text" class="input_field_medium" id="staffName" size="15"  name="staffName"  readonly value="<%=nurse%>"/> 
								<input type="hidden" id="staffId" size="11" name="staffId" value="<%=nurseID%>"/>
							</td>
						</tr>
						<tr>
							<td align="right">Department </td>
							<td><input type="text" class="input_field_medium" id="deptName" size="30" name="deptName"  readonly />&nbsp;
								<input type="hidden" id="deptId" size="11" name="deptId" />
							</td>
						</tr>			 
						<tr>
							<td align="right">ID Band On </td>
							<td>
								<input name="isIdBandOn" type="radio" id="isIdBandOn1" value="Yes">Yes&nbsp;&nbsp;
								<input name="isIdBandOn" type="radio" id="isIdBandOn2" checked="true" value="No" />No&nbsp;
							</td>
						</tr>
						<tr>
							<td align="right">Allergy Band On </td>
							<td>
								<input name="isAllergyBandOn" type="radio" id="isAllergyBandOn1" value="Yes">Yes&nbsp;&nbsp;
								<input name="isAllergyBandOn" type="radio" id="isAllergyBandOn2" checked="true"  value="No"/>No&nbsp;
							</td>
						</tr>
						<tr>
							<td align="right">Nil Per Oral</td>
							<td>
								<input name="isNillPerOral" type="radio" id="isNillPerOral1" value="Yes">Yes&nbsp;&nbsp;
								<input name="isNillPerOral" type="radio" id="isNillPerOral2" checked="true" value="No" />No&nbsp;
							</td>
						</tr>
						
						<tr>
							<td align="right">Enema / Bowel wash given</td>
							<td>
								<input name="isBowelWashGiven" type="radio" id="isBowelWashGiven1" value="Yes">Yes&nbsp;&nbsp;
								<input name="isBowelWashGiven" type="radio" id="isBowelWashGiven2" checked="true" value="No" />No&nbsp;
							</td>
						</tr>
						<tr>
							<td align="right">Part Preparation Done</td>
							<td>
								<input name="isPartPreparationDone" type="radio" id="isPartPreparationDone1" value="Yes">Yes&nbsp;&nbsp;
								<input name="isPartPreparationDone" type="radio" id="isPartPreparationDone2"  checked="true" value="No" />No&nbsp;
							</td>
						</tr>
						<tr>
							<td align="right">True Labour Pains Occured</td>
							<td>
								<input name="isTrueLaborPainsOccured" type="radio" id="isTrueLaborPainsOccured1" value="Yes">Yes&nbsp;&nbsp;
								<input name="isTrueLaborPainsOccured" type="radio" id="isTrueLaborPainsOccured2"  checked="true"  value="No" />No&nbsp;
							</td>
						</tr>
						<tr>
							<td align="right">Immunization Done </td>
							<td>
								<input name="isImmunizationDone" type="radio" id="isImmunizationDone1"  value="Yes">Yes&nbsp;&nbsp;
								<input name="isImmunizationDone" type="radio" id="isImmunizationDone2" checked="true" value="No">No&nbsp;
							</td>
						</tr>
						<tr>
							<td align="right">Valuables / Belongings Removed </td>
							<td><input name="isValuableRemoved" type="radio" id="isValuableRemoved1"  value="Yes">Yes&nbsp;&nbsp;
								<input name="isValuableRemoved" type="radio" id="isValuableRemoved2"  checked="true" value="No">No&nbsp;
							</td>
						</tr>
						<tr>
							<td align="right">Remarks</td>
							<td>
								<textarea id="remarks" name="remarks" class="input_field_color validate[maxSize[100]]" style="overflow:auto" maxlength="100" rows="4" cols="30"></textarea>
							</td>
						</tr>
						
						<tr>
							<th class="tblFooters" align="right" colSpan="5">
				<%				if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){	
									%>
										<%if(request.getAttribute("editNotPossible")==null){	%>
										<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
										<%}else{%>
											<input name="update" type="submit" disabled="true" class="addPointerEvents" value="Update" id="update" onclick="set('update');"/>
										<%}%>
										<input type="button" name="reset" id="reset" value="Reset" onclick="loadValues();" />
										<INPUT type="button" value="View History" onClick="viewHistory()" />
									<%} 
							        
								} else {	%>
									<input name="add" type="submit" id="add" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input type="reset" name="reset" id="reset" value="Reset"  onclick="$('#saveForm').validationEngine('hide');"/>
				<%     			}  	%>
								<input type="hidden" name="dispatch" id="dispatch"/> 
							
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>	
	</body>