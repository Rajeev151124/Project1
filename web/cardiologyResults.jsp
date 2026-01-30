<%@page import="com.cgsl.neura.bean.CardiologyResultTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterTestParametersTbl" %>
<%@ page import="com.cgsl.neura.bean.MsMatServiceHeaderSpTbl" %>
<%@ page import="com.cgsl.neura.bean.ParametersValueTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterHumanTypeTbl" %>
<%@ page import="com.cgsl.neura.bean.TemplateEditorTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>

<jsp:useBean id="bean" class="com.cgsl.neura.bean.CardiologyResultTbl" scope="page" />
<jsp:useBean id="beanParam" class="com.cgsl.neura.bean.ParametersValueTbl" scope="page" />
<% Utility util = Utility.getInstance(); %>
	<head>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>	
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<script src="autocompleteManager/cgslJquery.js"></script>
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script>
			window.moveTo(0,0); 
			window.resizeTo(screen.availWidth ,screen.availHeight); 
			
				function viewHistory(){
				var value=document.getElementById('testParamId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Test Parameter Id&id='+value+'&tbl=master_test_parameters_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function quantitativeFunction(value){
				if(value=="Value"){
					document.getElementById('quantitativeTable').style.display="table";
					document.getElementById('qualitativeTable').style.display="none";
					document.getElementById('qualitativeResult').value = "";
					document.getElementById('uomid').style.display="table-row";
					document.getElementById('templateTable').style.display="none";
				}else if(value=="Fixed"){
					document.getElementById('uomid').style.display="none";
					document.getElementById('uomid').value = "";
					document.getElementById('quantitativeTable').style.display="none";
					document.getElementById('qualitativeTable').style.display="table";
					document.getElementById('templateTable').style.display="none";
				}else if(value=="Template"){
					document.getElementById('quantitativeTable').style.display="none";
					document.getElementById('qualitativeTable').style.display="none";
					document.getElementById('qualitativeResult').value = "";
					document.getElementById('uomid').style.display="none";
					document.getElementById('uomid').value = "";
					document.getElementById('templateTable').style.display="table";					
}
}
				    function loadValues() {
				<%
				String resValue="";
				if(request.getAttribute("cardiologyId")!=null ){%>
				document.getElementById("cardiologyResultId").value='<%=request.getAttribute("cardiologyId")%>';
				<%}%>
				
				<% if(request.getAttribute("cardiologyBean")!=null){
						bean = (CardiologyResultTbl)request.getAttribute("cardiologyBean");
                        MsMatServiceHeaderSpTbl msMat = null;
					if(bean!=null){
					    if(bean.getEpisodeServiceRenderedTbl()!=null&&bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null&&bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null&&!bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equals("")){
						  msMat = (MsMatServiceHeaderSpTbl)util.getObject("MsMatServiceHeaderSpTbl","materialServiceSpId",bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),0,0);
						TemplateEditorTbl tet = null;
											tet = (TemplateEditorTbl)util.getObject("TemplateEditorTbl","msMatServiceHeaderSpTbl.materialServiceSpId",bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId(),0,0l);
											
											if(bean!=null && bean.getResultDesc()!=null && !bean.getResultDesc().equalsIgnoreCase("")){
												resValue= bean.getResultDesc().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
											}else{
												if(tet!=null && tet.getEditorData()!=null){
													resValue = tet.getEditorData().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
												}
											}
						}
						if(resValue!=null){
							%>
							document.getElementById('finalRadResult').value='<%=resValue%>';
							<%
						}else{
							if(msMat!=null&&msMat.getRadTestResult()!=null&&!msMat.getRadTestResult().equals("")){ 
				              resValue = msMat.getRadTestResult().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("\"", "").replaceAll("\'", "").replaceAll(" ","&nbsp"); 
				            }
							%>
							document.getElementById('finalRadResult').value='<%=resValue%>';
							<%
						}
						
						if(bean.getPatientDetailsTbl() != null ) {	%>
							$('#patientId').val('<%=bean.getPatientDetailsTbl().getPatientId()%>');
				<% 			if( bean.getPatientDetailsTbl().getFirstName()!=null) {	%>
								$('#patientName').val('<%=bean.getPatientDetailsTbl().getFirstName()%>');
				<% 			}
						}if(bean.getEpisodeServiceRenderedTbl()!=null && bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null) {	%>
							$('#serviceRenderedId').val('<%=bean.getEpisodeServiceRenderedTbl().getServiceRenderedId()%>');
							$('#serviceId').val('<%=bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>');
				<%			if(bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()!=null){%>
								$('#serviceName').val('<%=bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()%>');
				<%			}%>
				<% 		}if(bean.getEpisodeDetailsTbl() != null) {	%>
							$('#episodeId').val('<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>');
				<% 		}if(bean.getAge() != null) {	%>
							$('#age').val('<%=bean.getAge()%>');
				<% 		}if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getMasterGenderTbl()!=null && bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!= null) {	%>
								$('#gender').val('<%=bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>');
				<% 		}if(bean.getMasterDepartmentTblByCardiology()!=null && bean.getMasterDepartmentTblByCardiology().getDeptId()!=null ) {	%>
								$('#speciality').val('<%=bean.getMasterDepartmentTblByCardiology().getDeptId()%>');
				<% 		}if(bean.getEmpDetailsTblByCardiology()!=null && bean.getEmpDetailsTblByCardiology().getEmployeeId()!=null ) {	%>
								$('#resultEnteredDoc').val('<%=bean.getEmpDetailsTblByCardiology().getEmployeeId()%>');
								$('.jqte-test').jqte();
				<% 		}else{%>
								$('.jqte-test').jqte();
							    getRoasterDocotrsList('resultEnteredDoc',1104);
				<%		}
						
				}
				}%>
				
				    }
					
					var wind=""; 
			<%	if(request.getAttribute("printFormId")!=null && !request.getAttribute("printFormId").equals("")){
						String id = request.getAttribute("printFormId").toString(); %>
						printFile('<%=id%>');
			<%	}%>
			function printFile(patientId){
				 wind = window.open("Prints/cardiologyPrint"+patientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
					function set(target){
					//alert("target"+target);
				        document.saveForm.dispatch.value=target;
			        }
					
				$(document).ready(function(){
				$("#speciality option[value='1525']").hide();
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				//document.getElementById('quantitativeTable').style.display="table";			 
				<%if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status"); 
						if(request.getAttribute("cardiologyResultId")!=null){
						String id =(String) request.getAttribute("cardiologyResultId");%>
						document.getElementById("cardiologyResultId").value='<%=id%>';
						window.opener.gridRefreshOpd();
						window.opener.gridRefreshIpd();
						$('<div></div>').appendTo('body')
							.html('<div><h6><br> Do you want to print details?</h6></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									Close: function () {
										$(this).dialog("close");
									},
									Print: function () {
										var cardiologyResultId = '<%=request.getAttribute("cardiologyResultId")%>';
										 var url		=	'cardiologyFinalPrint.jsp?cardiologyResultId='+cardiologyResultId;
				                         window.open(url,'','scrollbars=yes, resizable=yes,height=800, width=700');
										/*document.getElementById("cardiologyResultId").value='<%=request.getAttribute("cardiologyResultId")%>';
										document.saveForm.dispatch.value =	'cardiologySamplePrint';
										$("#saveForm")[0].submit();*/
										$(this).remove();
									}
								},
								close: function (event, ui) {
									$(this).remove();
								}
							});
					<%}else{%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Pharmacy Stock Issue', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% 	}
				}  	%>
				loadValues();
				
				//loadValues();
				
			});
			
		</script>
		<style>
		.heightAuto{
		height:auto !imporotant;
		overflow: unset !important;
		}
		</style>
	</head>
	<body>
		<div id="content" class="heightAuto">            
            <div id="wrapper" class="heightAuto" >
				<div style="" id="titletxt">
					<h3>Results Parameters</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="cardiologyWorkListAction.do" method="post">
                <div id="details" style="height:555px;border:0px solid">				
					<table width="100%" border="0">
								<table width="100%">
									<tbody>									
										<tr>
											<td>Patient ID</td>
											<td align="left"><input name="patientId" id="patientId" type="text" readOnly /></td>
											<td>Patient Name</td>
											<td align="left"><input name="patientName" id="patientName" type="text" readOnly /></td>
											<td>Age</td>
											<td align="left"><input name="age" id="age" size="30" type="text" readOnly /></td>
										</tr>
										<tr>
											<td>Gender</td>
											<td align="left"><input name="gender" id="gender" type="text" readOnly /></td>
											<td>Episode ID</td>
											<td align="left"><input name="episodeId" id="episodeId" type="text"readOnly /></td>
											<td>Service Name</td>
											<td align="left"><input name="serviceName" size="30" id="serviceName" type="text" readOnly /></td>				
									   </tr>
									   <tr>
									        <td>Speciality</td>
											<td align="left">
									        <select name="speciality"	id="speciality" class="input_field_mdropdown" onchange="getRoasterDocotrsList('resultEnteredDoc',this.value)">
											    <option  value="">Select</option>
					<% 					try {
												Hashtable ht		= 	util.getDepartmentListByCondition();
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												int id				=	0; 
												String desc			=	"";
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();	%>
														<% if(id==1104){%>
														   <option value="<%=id%>" selected ><%=desc%></option>	
														   
														<%}else { %>
															<option value="<%=id%>"> <%=desc%></option>		
									<%	    		} 
												}
										 } 
									   } catch(Exception ex) {
										  ex.printStackTrace();
									   } 	%>
									       </select>
									 </td>
									 <td>Result Entered Doctor</td>
											<td align="left">
											<select name="resultEnteredDoc"	id="resultEnteredDoc" class="input_field_mdropdown validate[required]" >
											    <option  value="">Select</option>
				     <%		          try {
											Hashtable ht		= 	util.getEmployeeList();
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
									</tbody>
								</table >
								
							
								
								<table id="editorTable" width="100%" >
								
										<tr>
											<td><textarea class='jqte-test'  name="finalRadResult" id="finalRadResult" ></textarea></td>
										</tr>
									</table>  
								<table width="100%">
									<tbody>
										<tr>
											<th class="tblFooters" align="right" colSpan="2">
	<%--				<%							if(request.getAttribute("update")!=null){
													if(request.getAttribute("update").equals("update")){--%> 
						<%							if(request.getAttribute("cardiologyId")!=null){
														System.out.println("-------------------------------hi--------------");%>
														<input type="button" value="View History" onClick="viewHistory()">
														<input id="update" name="update" type="submit"  value="Update" onclick="set('updateOpdResultTemplate');"/>
														<!-- <input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>-->
					<%								}
												else{ %>
													<!-- <input type="submit" id="save" name="save" value="Save" onclick="set('saveTestParameter');checkParameterValues()"/> -->
													<input type="submit" id="save" name="save" value="Save" onclick="set('saveOpdResultTemplate')"/>
													<!-- <input type="button" id="reset" name="reset" value="Reset" onclick="resetResult();$('#saveForm').validationEngine('hideAll');"/>
													 <!--  <input type="submit" id="print" name="print" value="Print" onclick="cardiologyPrintResult();"/>--> 
													
					<%							}%>
												<input type="hidden" name="dispatch" id="dispatch"/>
												<input type="hidden" id="testParamId"  size="20" name="testParamId" value=""/>
												<input type="hidden" id="serviceRenderedId" name="serviceRenderedId" />
												<input type="hidden" id="serviceName"  name="serviceName"/>
												<input type="hidden" id="assignParamId"  name="assignParamId"/>
												<input type="hidden" id="cardiologyResultId"  name="cardiologyResultId"/>
												<input type="hidden" id="serviceId"  name="serviceId"/>
											</th>  
										</tr>
									</tbody>
								</table>
					</table>
                </div>					
				</form>
			</div>
		</div>
		
	</body>
