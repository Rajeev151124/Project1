<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.AnesthesiaIntraOpTbl" %>
<%@ page import="com.cgsl.neura.bean.IntraOpCheckListTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.AnesthesiaIntraOpTbl" scope="page" />
<jsp:useBean id="intraOPCheckListForm" class="com.cgsl.neura.bean.IntraOpCheckListTbl" scope="page" />
	<head>
		<title>..:: Neura - Anesthesia Intra Operative Task ::..</title>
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
			
			function getPatientID(){
				var patid= document.getElementById("patientId").value;
				var url='vitalsSFS.jsp?purpose=clinicalRecord&vitaltype=normal&patientID='+patid;
				MM_openBrWindow(url,'123','scrollbars=yes,width=900,height=600')
			}
			
			function MM_openBrWindow(theURL,winName,features) {
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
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
			
			function displayAnesthesiaFields(val) {
				if(val != "") {
					if(val == 1001) {
						document.getElementById("gaTable").style.display 	= 	"table";
						document.getElementById("nonGaTable").style.display = 	"none";
						document.getElementById("patPosition").style.display= 	"table-row";
					} else {
						document.getElementById("gaTable").style.display 	= 	"none";
						document.getElementById("nonGaTable").style.display = 	"table";
						document.getElementById("patPosition").style.display= 	"table-row";
					}
				} else {
					document.getElementById("gaTable").style.display 		= 	"none";
					document.getElementById("nonGaTable").style.display 	= 	"none";
					document.getElementById("patPosition").style.display 	= 	"none";
				}
			}

			function calcN20() {
				var i	=	document.getElementById("o2").value;
				var k	=	i*3/4;
				document.getElementById("n2o").value	=	k.toFixed(2);
			}
			
			function calcO2() {
				var i	=	document.getElementById("n2o").value;
				var k	=	i*1/4;
				document.getElementById("o2").value		=	k.toFixed(2);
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
			<%		} if(intraOPCheckListForm.getEmpDetailsTblByNurseId() != null) { 	%>			
						document.getElementById("nurseId").value			=	'<%=intraOPCheckListForm.getEmpDetailsTblByNurseId().getEmployeeId()%>';
						document.getElementById("scrubNurse").value			=	'<%=intraOPCheckListForm.getEmpDetailsTblByNurseId().getFirstName()%>';
			<%		} 	
				} if(request.getAttribute("formBean") != null && request.getAttribute("intraOPCheckListBean") == null) {
					form 					=	(AnesthesiaIntraOpTbl) request.getAttribute("formBean"); 	%>
					document.getElementById("anesthesiaIntraOpId").value	=	'<%=form.getAnesthesiaIntraOp()%>';
					document.getElementById("patientId").value				=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("episodeId").value				=	'<%=form.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById("otId").value					=	'<%=form.getOtPoaTbl().getOtId()%>';
			<%		if(form.getMasterMaterialServiceHeaderTbl() != null) {			%>		
						document.getElementById("procedureId").value		=	'<%=form.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()%>';
						document.getElementById("primaryProcedure").value	=	'<%=form.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()%>';
			<%		} if(form.getEmpDetailsTblByPrimaryAnesthesiaId() != null) { 	%>
						document.getElementById("anesthetistId").value		=	'<%=form.getEmpDetailsTblByPrimaryAnesthesiaId().getEmployeeId()%>';
						document.getElementById("anesthetist").value		=	'<%=form.getEmpDetailsTblByPrimaryAnesthesiaId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByPrimarySurgeonId() != null) { 		%>
						document.getElementById("surgeonId").value			=	'<%=form.getEmpDetailsTblByPrimarySurgeonId().getEmployeeId()%>';
						document.getElementById("primarySurgeon").value		=	'<%=form.getEmpDetailsTblByPrimarySurgeonId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByPrimaryTechnicianId() != null) { 	%>		
						document.getElementById("technicianId").value		=	'<%=form.getEmpDetailsTblByPrimaryTechnicianId().getEmployeeId()%>';
						document.getElementById("technician").value			=	'<%=form.getEmpDetailsTblByPrimaryTechnicianId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByPrimaryNurseId() != null) { 		%>		
						document.getElementById("nurseId").value			=	'<%=form.getEmpDetailsTblByPrimaryNurseId().getEmployeeId()%>';
						document.getElementById("scrubNurse").value			=	'<%=form.getEmpDetailsTblByPrimaryNurseId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByAssistantSurgeonId() != null) { 	%>
						$("select[name='assistantSurgeon'] option[value='<%=form.getEmpDetailsTblByAssistantSurgeonId().getEmployeeId()%>']").attr("selected", true);
			<%		} if(form.getEmpDetailsTblByAssistantAnesthesiaId() != null) {	%>
						$("select[name='assistantAnesthetist'] option[value='<%=form.getEmpDetailsTblByAssistantAnesthesiaId().getEmployeeId()%>']").attr("selected", true);
			<%		} if(form.getEmpDetailsTblByAssistantNurseId() != null) { 		%>
						$("select[name='circulatoryNurse'] option[value='<%=form.getEmpDetailsTblByAssistantNurseId().getEmployeeId()%>']").attr("selected", true);
			<%		} if(form.getMasterAnesthesiaTypeTbl() != null) { 				%>
						$("select[name='anesthesiaType'] option[value='<%=form.getMasterAnesthesiaTypeTbl().getAnesthesiaTypeId()%>']").attr("selected", true);
						displayAnesthesiaFields('<%=form.getMasterAnesthesiaTypeTbl().getAnesthesiaTypeId()%>');
			<%		} if(form.getMasterAntisialogogueTbl() != null) { 				%>
						$("select[name='antisialogogue'] option[value='<%=form.getMasterAntisialogogueTbl().getAntisialogogueId()%>']").attr("selected", true);
			<%		} if(form.getMasterEttSizeTbl() != null) { 						%>
						$("select[name='ettSize'] option[value='<%=form.getMasterEttSizeTbl().getEttSizeId()%>']").attr("selected", true);
			<%		} if(form.getMasterInductionAgentTbl() != null) { 				%>
						$("select[name='inductionAgent'] option[value='<%=form.getMasterInductionAgentTbl().getInductionAgentId()%>']").attr("selected", true);
			<%		} if(form.getMasterInhalationAgentTbl() != null) { 				%>
						$("select[name='inhalationAgent'] option[value='<%=form.getMasterInhalationAgentTbl().getInhalationAgentId()%>']").attr("selected", true);
			<%		} if(form.getMasterIvcathTbl() != null) { 						%>
						$("select[name='ivCath'] option[value='<%=form.getMasterIvcathTbl().getIvcathId()%>']").attr("selected", true);
			<%		} if(form.getMasterMuscleRelaxantTbl() != null) { 				%>
						$("select[name='muscleRelaxant'] option[value='<%=form.getMasterMuscleRelaxantTbl().getMuscleRelaxantId()%>']").attr("selected", true);
			<%		} if(form.getMasterNarcoticsTbl() != null) { 					%>
						$("select[name='narcotics'] option[value='<%=form.getMasterNarcoticsTbl().getNarcoticsId()%>']").attr("selected", true);
			<%		} if(form.getMasterVentilationTbl() != null) { 					%>
						$("select[name='ventilation'] option[value='<%=form.getMasterVentilationTbl().getVentilationId()%>']").attr("selected", true);
			<%		} if(form.getO2() != null) { 									%>
						document.getElementById("o2").value					=	'<%=form.getO2()%>';
			<%		} if(form.getN2o() != null) { 									%>
						document.getElementById("n2o").value				=	'<%=form.getN2o()%>';
			<%		} if(form.getLocalAnesthesiaUsed() != null) { 					%>
						$("select[name='localAnesthesiaUsed'] option[value='<%=form.getLocalAnesthesiaUsed()%>']").attr("selected", true);
			<%		} if(form.getLpNeedleUsed() != null) { 							%>
						$("select[name='lpNeedleUsed'] option[value='<%=form.getLpNeedleUsed()%>']").attr("selected", true);
			<%		} if(form.getSiteOfInjection() != null) { 						%>
						$("select[name='siteOfInjection'] option[value='<%=form.getSiteOfInjection()%>']").attr("selected", true);
			<%		} if(form.getMasterPatientPositionTbl() != null) { 				%>
						$("select[name='patientPosition'] option[value='<%=form.getMasterPatientPositionTbl().getPatientPositionId()%>']").attr("selected", true);
			<%		} if(form.getMasterIntraOpComplicationsTbl() != null) { 		%>
						$("select[name='intraOpComplications'] option[value='<%=form.getMasterIntraOpComplicationsTbl().getIntraOpComplicationsId()%>']").attr("selected", true);
			<%		} if(form.getAnesthetistNotes() != null) { 						%>
						document.getElementById("anesthetistNotes").value	=	'<%=form.getAnesthetistNotes()%>';
			<%		} 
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
			<%			}
					} if(form.getEndTime() != null && !form.getEndTime().equals("")) {			   
						String time 		=  	sdf1.format(form.getEndTime());
						if(!time.equals("") && time != null) {
							String t[] 		= 	time.split(":");
							toHrs 			=	Integer.parseInt(t[0]);
							toMins 			= 	Integer.parseInt(t[1]); %>
							$("select[name='toHour'] option[value='<%=toHrs%>']").attr("selected", true);
							$("select[name='toMin'] option[value='<%=toMins%>']").attr("selected", true);
			<%			}
					}	
				}  if(request.getAttribute("formBean") != null && request.getAttribute("intraOPCheckListBean") != null) {
					form 					=	(AnesthesiaIntraOpTbl) request.getAttribute("formBean"); 	%>
					document.getElementById("anesthesiaIntraOpId").value	=	'<%=form.getAnesthesiaIntraOp()%>';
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
			            title:    'Anesthesia Intra Operative Task',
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
				   <h3>Anesthesia Intra Operative Task</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="anesthesiaIntraOPTaskAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="23%" align="right">Patient Id <span class="mandatory">*</span></td>
							<td width="30%"><input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" readOnly />
								<a href="javascript:PopupCenter('patientOTPOASFS.jsp','111',835,650,'search');">
									<img border="0" src="images/icon_sfs.gif" class="icon">
								</a>
								<input type="submit" id="fetch" name="fetch" value="Fetch ..." onClick="removeSaveValidations();set('fetchAnesthesiaIntraOPTask');"/>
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
								<input type="submit" id="display" name="display" value="Display" onclick="removeSaveValidations();set('displayAnesthesiaIntraOPTask');" />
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
												AnesthesiaIntraOpTbl ai		=	(AnesthesiaIntraOpTbl)it.next();	%>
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
							<td colspan="4" align="left"><fieldset class="step"><legend>Anesthesia Intra Op time Notation</legend></fieldset></td>
						</tr>
						<tr>
							<td align="right">Start date</td>
							<td><input type="text" id="anesStartDate" name="anesStartDate" class="input_field_medium" value="<%=util.convertDateFormat1(util.getCurrentDate(),"yyyy-mm-dd","dd/mm/yyyy")%>" readOnly /></td>
							<td align="right">End date</td>
							<td><input type="text" id="anesEndDate" name="anesEndDate" class="input_field_medium" value="<%=util.convertDateFormat1(util.getCurrentDate(),"yyyy-mm-dd","dd/mm/yyyy")%>" readOnly /></td>
						</tr>
						<tr>
				<% 			String s1		=	"";		%>	
							<td align="right">Start Time</td>
							<td>
								<select id="fromHour" name="fromHour" class="input_field_yeardropdown">
									<option value="">hours</option>
				<%					for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
				<%					} 	%>				
								</select>&nbsp;(hh)&nbsp;
								<select id="fromMin" name="fromMin" class="input_field_yeardropdown">
									<option value="">mins</option>
				<%					for(int ss=0;ss<=59;ss++) { %>
										<option value="<%=ss%>"><%=ss%></option>
				<%					} 	%>
								</select>&nbsp; (mm)
							</td>
							<td align="right">End Time</td>
							<td>
								<select id="toHour" name="toHour" class="input_field_yeardropdown">
									<option value="">hours</option>
				<%					for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
				<%					} 	%>		
								</select>&nbsp;(hh)&nbsp;
								<select id="toMin" name="toMin" class="input_field_yeardropdown">
									<option value="">mins</option>
				<%					for(int ss=0;ss<=59;ss++) { 	%>
										<option value="<%=ss%>"><%=ss%></option>
				<%					} 	%>				
								</select>&nbsp; (mm)
							</td>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Anesthesia Details</legend></fieldset></td>
						</tr>
						<tr>
							<td align="right">Anesthesia Type</td>
							<td>
								<select id="anesthesiaType" name="anesthesiaType" class="input_field_mdropdown" onchange="displayAnesthesiaFields(this.value)">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getAnesthesiaTypeList();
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
							<td colspan="4">
								<table width="100%" id="gaTable" style="display:none;">
									<tr align="center">
										<td colspan="4" align="left"><fieldset class="step"><legend>Induction Details</legend></fieldset></td>
									</tr>
									<tr>
										<td align="right" width="23%">Antisialagogue</td>
										<td width="30%">
											<select id="antisialogogue" name="antisialogogue" class="input_field_mdropdown">
												<option value="">Select</option>
				<% 								try {
													Hashtable ht		= 	util.getAntisialogogueList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													int id				=	0; 
													String desc			=	"";
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(id).toString();	%>	
															<option value="<%=id%>"> <%=desc%></option>					 
				<%										}
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												} 	%>
											</select>
										</td>
										<td align="right" width="19%">ETT SIZE</td>
										<td width="28%">
											<select id="ettSize" name="ettSize" class="input_field_mdropdown">
												<option value="">Select</option>
				<% 								try {
													Hashtable ht		= 	util.getEttSizeList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													int id				=	0; 
													String desc			=	"";
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(id).toString();	%>	
															<option value="<%=id%>"> <%=desc%></option>					 
				<%										}
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												} 	%>
											</select>
										</td>
									</tr>
									<tr>
										<td align="right">Induction Agent</td>
										<td>
											<select id="inductionAgent" name="inductionAgent" class="input_field_mdropdown">
												<option value="">Select</option>
				<% 								try {
													Hashtable ht		= 	util.getInductionAgentList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													int id				=	0; 
													String desc			=	"";
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(id).toString();	%>	
															<option value="<%=id%>"> <%=desc%></option>					 
				<%										}
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												} 	%>
											</select>
										</td>
										<td align="right">Inhalation Agent</td>
										<td>
											<select id="inhalationAgent" name="inhalationAgent" class="input_field_mdropdown">
												<option value="">Select</option>
				<% 								try {
													Hashtable ht		= 	util.getInhalationAgentList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													int id				=	0; 
													String desc			=	"";
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(id).toString();	%>	
															<option value="<%=id%>"> <%=desc%></option>					 
				<%										}
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												} 	%>
											</select>
										</td>
									</tr>
									<tr>
										<td align="right">IV CATH</td>
										<td>
											<select id="ivCath" name="ivCath" class="input_field_mdropdown">
												<option value="">Select</option>
				<% 								try {
													Hashtable ht		= 	util.getIvCathList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													int id				=	0; 
													String desc			=	"";
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(id).toString();	%>	
															<option value="<%=id%>"> <%=desc%></option>					 
				<%										}
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												} 	%>
											</select>
										</td>
										<td align="right">Musle Relaxant</td>
										<td>
											<select id="muscleRelaxant" name="muscleRelaxant" class="input_field_mdropdown">
												<option value="">Select</option>
				<%			 					try {
													Hashtable ht		= 	util.getMuscleRelaxantList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													int id				=	0; 
													String desc			=	"";
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(id).toString();	%>	
															<option value="<%=id%>"> <%=desc%></option>					 
				<%										}
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												} 	%>
											</select>
										</td>
									</tr>
									<tr>
										<td align="right">Narcotics</td>
										<td>
											<select id="narcotics" name="narcotics" class="input_field_mdropdown">
												<option value="">Select</option>
				<% 								try {
													Hashtable ht		= 	util.getNarcoticsList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													int id				=	0; 
													String desc			=	"";
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(id).toString();	%>	
															<option value="<%=id%>"> <%=desc%></option>					 
				<%										}
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												} 	%>
											</select>
										</td>
										<td align="right">Ventilation</td>
										<td>
											<select id="ventilation" name="ventilation" class="input_field_mdropdown">
												<option value="">Select</option>
				<% 								try {
													Hashtable ht		= 	util.getVentilationList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													int id				=	0; 
													String desc			=	"";
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(id).toString();	%>	
															<option value="<%=id%>"> <%=desc%></option>					 
				<%										}
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												} 	%>
											</select>
										</td>
									</tr>
									<tr>
										<td align="right"> O2 </td>
										<td><input class="input_field_medium validate[custom[number],maxSize[5]]" id="o2" name="o2" onBlur="calcN20()"/></td>
										<td align="right"> N2O </td>
										<td><input class="input_field_medium validate[custom[number],maxSize[5]]" id="n2o" name="n2o" onBlur="calcO2()"/></td>
									</tr>									
								</table>
							</td>
						</tr>						
						<tr>
							<td colspan="4">
								<table width="100%" id="nonGaTable" style="display:none;">
									<tr>
										<td align="right" width="23%">Anesthesia Used</td>
										<td width="30%">
											<select id="localAnesthesiaUsed" name="localAnesthesiaUsed" class="input_field_mdropdown">
												<option value="">Select</option>
												<option value="0.1-0.25% Bupivacaine" >0.1-0.25% Bupivacaine</option>
												<option value="Lignicane 2%" >Lignicane 2%</option>
												<option value="0.5% Bupivicaine" >0.5% Bupivicaine</option>
											</select>
										</td>
										<td width="19%">&nbsp;</td>
										<td width="28%">&nbsp;</td>
									</tr>
									<tr>
										<td align="right">LP Needle Used</td>
										<td>
											<select name="lpNeedleUsed" id="lpNeedleUsed" class="input_field_mdropdown">
												<option value="">Select</option>
												<option value="24F">24F </option>
											</select>
										</td>
									</tr>
									<tr>
										<td align="right">Site Of Injuction</td>
										<td>
											<select name="siteOfInjection" id="siteOfInjection" class="input_field_mdropdown">
												<option value="">Select</option>
												<option value="Above L4">Above L4 </option>
												<option value="Below L4">below l4 </option>
												<option value="L2-L4">L2-L4</option>
												<option value="T8-T10">T8-T10</option>
												<option value="T5-T7">T5-T7 </option>
											</select>
										</td>
									</tr>
								</table>
							</td>		
						</tr>
						<tr id="patPosition" style="display:none;">
							<td align="right">Patient Position</td>
							<td>
								<select id="patientPosition" name="patientPosition" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getPatientPositionList();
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
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Vital Parameters</legend></fieldset></td>
						</tr>
						<tr>
							<td>
								<input type="button" name="addVitals" value="Enter Add / Modify vitals" onclick="getPatientID();"/>
							</td>
						</tr>
						<tr>
							<td align="right">Intra Op Complications</td>
							<td>
								<select id="intraOpComplications" name="intraOpComplications" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getIntraOpComplicationsList();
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
							</tr>
						<tr>
							<td align="right">Anesthetist Notes</td>
							<td><textarea id="anesthetistNotes" name="anesthetistNotes" style="border: outset;overflow:auto;" class="input_field_color" cols="25" rows="3"></textarea></td>
						</tr>	
						<tr>
							<th align="right" colspan="5">
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="addSaveValidations();set('updateAnesthesiaIntraOPTask')" />
										<input type="button" name="reset" id="reset" value="Reset" onclick="loadValues();$('#saveForm').validationEngine('hide');" >
				<%					}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="addSaveValidations();set('saveAnesthesiaIntraOPTask')" />
									<input type="reset" name="reset" id="reset" value="Reset" onclick="$('#saveForm').validationEngine('hide');" >
				<% 				}  			%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="procedureId" name="procedureId"/>
								<input type="hidden" id="anesthetistId" name="anesthetistId"/>
								<input type="hidden" id="surgeonId" name="surgeonId"/>
								<input type="hidden" id="nurseId" name="nurseId"/>
								<input type="hidden" id="technicianId" name="technicianId"/>
								<input type="hidden" id="anesthesiaIntraOpId" name="anesthesiaIntraOpId"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>