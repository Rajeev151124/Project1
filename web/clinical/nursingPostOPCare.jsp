<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.NursingPostOpTbl" %>
<%@ page import="com.cgsl.neura.bean.PacuDetailsTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.NursingPostOpTbl" scope="page" />
<jsp:useBean id="pacuForm" class="com.cgsl.neura.bean.PacuDetailsTbl" scope="page" />
	<head>
		<title>..:: Neura - Post OP Care ::..</title>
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
			
			function GetICDValueFromChild(id,purpose,ShortDesc) {
				document.getElementById("postIcdCode").value		=	id;
				document.getElementById("postIcdCode1").value		=	ShortDesc;
			}
			
			function displayIntubatedValues(value) {
				if(value == "true") {
					document.getElementById("intubate1").style.display 		= 	"table-row";
					document.getElementById("intubate2").style.display 		= 	"table-row";
					document.getElementById("intubate3").style.display 		= 	"table-row";
					document.getElementById("intubate4").style.display 		= 	"table-row";
					document.getElementById("intubate5").style.display 		= 	"table-row";
					document.getElementById("intubate6").style.display 		= 	"table-row";
				} else {
					document.getElementById("intubate1").style.display 		= 	"none";
					document.getElementById("intubate2").style.display 		= 	"none";
					document.getElementById("intubate3").style.display 		= 	"none";
					document.getElementById("intubate4").style.display 		= 	"none";
					document.getElementById("intubate5").style.display 		= 	"none";
					document.getElementById("intubate6").style.display 		= 	"none";
				}
			}
			
			function displayExtubatedValues(value) {
				if(value == "true") {
					document.getElementById("extubate1").style.display 		= 	"table-row";
				} else {
					document.getElementById("extubate1").style.display 		= 	"none";
				}
			}
			
			$(function() {
				$(function() {
				  $('#intubateDate').datepicker({ 
					 	//minDate: new Date,
						dateFormat: 'dd/mm/yy'
				   });
				});
			});
			
			function removeSaveValidations() {
				$('#primaryProcedure').removeClass('validate[required]');
				$('#transfer').removeClass('validate[required]');
			}
			
			function addSaveValidations() {
				$('#primaryProcedure').addClass('validate[required]');
				$('#transfer').addClass('validate[required]');
			}
			
			function loadValues() {
			<%	if(request.getAttribute("pacuBean") != null) {
					pacuForm 				=	(PacuDetailsTbl) request.getAttribute("pacuBean"); %>
					document.getElementById("pacuId").value					=	'<%=pacuForm.getPacuId()%>';
			<%		if(pacuForm.getMasterMaterialServiceHeaderTblByPrimaryProcedureId() != null) {			%>
						document.getElementById("procedureId").value		=	'<%=pacuForm.getMasterMaterialServiceHeaderTblByPrimaryProcedureId().getMaterialServiceId()%>';
						document.getElementById("primaryProcedure").value	=	'<%=pacuForm.getMasterMaterialServiceHeaderTblByPrimaryProcedureId().getMaterialServiceDesc()%>';
			<%		} if(pacuForm.getEmpDetailsTblByPrimaryAnesthetistId() != null) { 	%>			
						document.getElementById("anesthetistId").value		=	'<%=pacuForm.getEmpDetailsTblByPrimaryAnesthetistId().getEmployeeId()%>';
						document.getElementById("anesthetist").value		=	'<%=pacuForm.getEmpDetailsTblByPrimaryAnesthetistId().getFirstName()%>';
			<%		} if(pacuForm.getEmpDetailsTblByPrimarySurgeonId() != null) { 		%>			
						document.getElementById("surgeonId").value			=	'<%=pacuForm.getEmpDetailsTblByPrimarySurgeonId().getEmployeeId()%>';
						document.getElementById("primarySurgeon").value		=	'<%=pacuForm.getEmpDetailsTblByPrimarySurgeonId().getFirstName()%>';
			<%		} if(pacuForm.getEmpDetailsTblByTechnicianId() != null) { 			%>			
						document.getElementById("technicianId").value		=	'<%=pacuForm.getEmpDetailsTblByTechnicianId().getEmployeeId()%>';
						document.getElementById("technician").value			=	'<%=pacuForm.getEmpDetailsTblByTechnicianId().getFirstName()%>';
			<%		} if(pacuForm.getEmpDetailsTblByScrubNurseId() != null) { 			%>			
						document.getElementById("nurseId").value			=	'<%=pacuForm.getEmpDetailsTblByScrubNurseId().getEmployeeId()%>';
						document.getElementById("scrubNurse").value			=	'<%=pacuForm.getEmpDetailsTblByScrubNurseId().getFirstName()%>';
			<%		} if(pacuForm.getEmpDetailsTblByAssistantSurgeonId() != null) { 	%>			
						document.getElementById("assistantSurgeonId").value	=	'<%=pacuForm.getEmpDetailsTblByAssistantSurgeonId().getEmployeeId()%>';
						document.getElementById("assistantSurgeon").value	=	'<%=pacuForm.getEmpDetailsTblByAssistantSurgeonId().getFirstName()%>';
			<%		} if(pacuForm.getEmpDetailsTblByAssistantAnesthetistId() != null) { %>			
						document.getElementById("assistantAnesthetistId").value	=	'<%=pacuForm.getEmpDetailsTblByAssistantAnesthetistId().getEmployeeId()%>';
						document.getElementById("assistantAnesthetist").value	=	'<%=pacuForm.getEmpDetailsTblByAssistantAnesthetistId().getFirstName()%>';
			<%		} if(pacuForm.getEmpDetailsTblByCirculatoryNurseId() != null) { 	%>			
						document.getElementById("assistantNurseId").value	=	'<%=pacuForm.getEmpDetailsTblByCirculatoryNurseId().getEmployeeId()%>';
						document.getElementById("circulatoryNurse").value	=	'<%=pacuForm.getEmpDetailsTblByCirculatoryNurseId().getFirstName()%>';
			<%		}
				} if(request.getAttribute("formBean") != null && request.getAttribute("pacuBean") == null) {
					form 					=	(NursingPostOpTbl) request.getAttribute("formBean"); 	%>
					document.getElementById("nursingPostOPCareId").value	=	'<%=form.getNursingPostOpId()%>';
					document.getElementById("patientId").value				=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("episodeId").value				=	'<%=form.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById("otId").value					=	'<%=form.getOtPoaTbl().getOtId()%>';
			<%		if(form.getMasterMaterialServiceHeaderTbl() != null) {			%>		
						document.getElementById("procedureId").value		=	'<%=form.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()%>';
						document.getElementById("primaryProcedure").value	=	'<%=form.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()%>';
			<%		} if(form.getEmpDetailsTblByPrimaryAnesthetistId() != null) { 	%>
						document.getElementById("anesthetistId").value		=	'<%=form.getEmpDetailsTblByPrimaryAnesthetistId().getEmployeeId()%>';
						document.getElementById("anesthetist").value		=	'<%=form.getEmpDetailsTblByPrimaryAnesthetistId().getFirstName()%>';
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
						document.getElementById("assistantSurgeonId").value	=	'<%=form.getEmpDetailsTblByAssistantSurgeonId().getEmployeeId()%>';
						document.getElementById("assistantSurgeon").value	=	'<%=form.getEmpDetailsTblByAssistantSurgeonId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByAssistantAnesthetistId() != null) { %>			
						document.getElementById("assistantAnesthetistId").value	=	'<%=form.getEmpDetailsTblByAssistantAnesthetistId().getEmployeeId()%>';
						document.getElementById("assistantAnesthetist").value	=	'<%=form.getEmpDetailsTblByAssistantAnesthetistId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByAssistantNurseId() != null) { 		%>			
						document.getElementById("assistantNurseId").value	=	'<%=form.getEmpDetailsTblByAssistantNurseId().getEmployeeId()%>';
						document.getElementById("circulatoryNurse").value	=	'<%=form.getEmpDetailsTblByAssistantNurseId().getFirstName()%>';
			<%		} if(form.isIfIntubated()) {					%>
						document.getElementById("intubated1").click();
			<%			if(form.getMode() != null) { 				%>			
							$("select[name='mode'] option[value='<%=form.getMode()%>']").attr("selected", true);
			<%			} if(form.getExpiratoryVolume() != null ) { %>
							document.getElementById("expiratoryRate").value	=	'<%=form.getExpiratoryVolume()%>';
			<%			} if(form.getMinVolume() != null ) { 		%>
							document.getElementById("minuteVolume").value	=	'<%=form.getMinVolume()%>';		
			<%			} if(form.getFio2() != null ) { 			%>
							document.getElementById("fio2").value			=	'<%=form.getFio2()%>';		
			<%			} if(form.getDate() != null ) { 			%>
							document.getElementById("intubateDate").value	=	'<%=util.convertDateFormat(form.getDate())%>';
			<%			} if(form.getInspiratoryRate() != null ) { 	%>
							document.getElementById("inspiratoryRate").value=	'<%=form.getInspiratoryRate()%>';
			<%			} if(form.getTidalVolume() != null ) { 		%>
							document.getElementById("tidalVolume").value	=	'<%=form.getTidalVolume()%>';
			<%			} if(form.getAirwayPressure() != null ) { 	%>
							document.getElementById("airwayPressure").value	=	'<%=form.getAirwayPressure()%>';
			<%			} if(form.getSaturation() != null ) { 		%>
							document.getElementById("saturation").value		=	'<%=form.getSaturation()%>';
			<%			}
						SimpleDateFormat sdf= 	new SimpleDateFormat("HH:mm:ss");
						int fromHour		= 	0;
						int fromMin 		=	0;
						if(form.getTime() != null && !form.getTime().equals("")) {			   
							String time 	=  	sdf.format(form.getTime());
							if(!time.equals("") && time != null) {
								String t[] 	= 	time.split(":");
								fromHour 	=	Integer.parseInt(t[0]);
								fromMin 	= 	Integer.parseInt(t[1]); %>
								$("select[name='fromHour'] option[value='<%=fromHour%>']").attr("selected", true);
								$("select[name='fromMin'] option[value='<%=fromMin%>']").attr("selected", true);
			<%				}
						} if(form.isExtubation()) { 				%>
							document.getElementById("extubation1").click();
			<%				if(form.getEmpDetailsTblByAnesthetistId() != null) { 	%>			
								$("select[name='anaesthetistName'] option[value='<%=form.getEmpDetailsTblByAnesthetistId().getEmployeeId()%>']").attr("selected", true);
			<%				} if(form.getEmpDetailsTblByNurseId() != null) { 		%>			
								$("select[name='nurseName'] option[value='<%=form.getEmpDetailsTblByNurseId().getEmployeeId()%>']").attr("selected", true);
			<%				}
						} else {	%>
							document.getElementById("extubation2").click();
			<%			}	
					} else {		%>
						document.getElementById("intubated2").click();	
			<%		} if(form.getMasterInvasiveLineInSituTbl() != null) { 			%>			
						$("select[name='invasiveLine'] option[value='<%=form.getMasterInvasiveLineInSituTbl().getInvasiveLineInSituId()%>']").attr("selected", true);
			<%		} if(form.getDressing() != null) { 								%>
						document.getElementById("dressing").value			=	'<%=form.getDressing()%>';
			<%		} if(form.getMasterTransferTbl() != null) { 					%>
						$("select[name='transfer'] option[value='<%=form.getMasterTransferTbl().getTransferId()%>']").attr("selected", true);
			<%		} if(form.getComments() != null) { 								%>
						document.getElementById("comments").value			=	'<%=form.getComments()%>';
			<%		} 
				} if(request.getAttribute("formBean") != null && request.getAttribute("pacuBean") != null) {
					form 					=	(NursingPostOpTbl) request.getAttribute("formBean"); %>
					document.getElementById("nursingPostOPCareId").value	=	'<%=form.getNursingPostOpId()%>';
					document.getElementById("patientId").value				=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("episodeId").value				=	'<%=form.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById("otId").value					=	'<%=form.getOtPoaTbl().getOtId()%>';
			<%	}
				ArrayList preOpDiagList		=	new ArrayList();
				if(request.getAttribute("preOpDiagList") != null) {
					preOpDiagList 			=	(ArrayList)request.getAttribute("preOpDiagList");
				}
				ArrayList additionalProcList=	new ArrayList();
				if(request.getAttribute("additionalProcList") != null) {
					additionalProcList 		=	(ArrayList)request.getAttribute("additionalProcList");
				}	
				ArrayList postOPDiagList	=	new ArrayList();
				if(request.getAttribute("postOPDiagList") != null) {
					postOPDiagList 			=	(ArrayList)request.getAttribute("postOPDiagList");
				}	
				String intraOPComplications = 	"";
				if(request.getAttribute("intraOPComplications") != null && request.getAttribute("intraOPComplications") != "") {	
					intraOPComplications	=	(String) request.getAttribute("intraOPComplications");		%>
					document.getElementById("intraOPComplications").value	=	'<%=intraOPComplications%>';
			<%	}	%>			
			}
			
			$(document).ready(function () {
				$('#saveForm').validationEngine();
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Nursing PostOP Care',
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
					<h3>Nursing Post OP Care</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="nursingPostOPCareAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="23%" align="right">Patient Id <span class="mandatory">*</span></td>
							<td width="30%"><input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" readOnly />
								<a href="javascript:PopupCenter('patientOTPOASFS.jsp','111',835,650,'search');">
									<img border="0" src="images/icon_sfs.gif" class="icon">
								</a>
								<input type="submit" id="fetch" name="fetch" value="Fetch ..." onClick="removeSaveValidations();set('fetchNursingPostOPCare');"/>
							</td>
							<td width="19%" align="right">Episode Id <span class="mandatory">*</span></td>
							<td width="28%"><input type="text" class="input_field_medium validate[required]" id="episodeId" name="episodeId" readOnly />&nbsp;</td>
						</tr>
						<tr>
							<td align="right">OT Id <span class="mandatory">*</span></td>
							<td colspan="3"><input type="text" class="input_field_medium validate[required]" id="otId" name="otId" readOnly />&nbsp;</td>
						</tr>
						<tr>
							<th align="right" colspan="5">
								<input type="submit" id="display" name="display" value="Display" onclick="removeSaveValidations();set('displayNursingPostOPCare');" />
								<input type="reset" name="reset" id="reset" value="Reset" onclick="$('#saveForm').validationEngine('hide');" >
							</th>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Operation Team</legend></fieldset></td>
						</tr>
						<tr>
							<td align="right">Primary Surgeon</td>
							<td><input type="text" id="primarySurgeon" name="primarySurgeon" class="input_field_medium" readOnly /></td>
							<td align="right">Assistant Surgeon</td>
							<td><input type="text" id="assistantSurgeon" name="assistantSurgeon" class="input_field_medium" readOnly /></td>
						</tr>
						<tr>
							<td align="right">Anesthetist</td>
							<td><input type="text" id="anesthetist" name="anesthetist" class="input_field_medium" readOnly /></td>
							<td align="right">Assistant Anesthetist</td>
							<td><input type="text" id="assistantAnesthetist" name="assistantAnesthetist" class="input_field_medium" readOnly /></td>
						</tr>
						<tr>
							<td align="right">Scrub Nurse</td>
							<td><input type="text" id="scrubNurse" name="scrubNurse" class="input_field_medium" readOnly /></td>
							<td align="right">Circulatory Nurse</td>
							<td><input type="text" id="circulatoryNurse" name="circulatoryNurse" class="input_field_medium" readOnly /></td>
						</tr>
						<tr>
							<td align="right">Technician</td>
							<td colspan="3"><input type="text" id="technician" name="technician" class="input_field_medium" readOnly /></td>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Procedures</legend></fieldset></td>
						</tr>
						<tr>
							<td align="right">Primary Procedure <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_large validate[required]" id="primaryProcedure" name="primaryProcedure" readOnly /></td>
						</td>	
						<tr>
							<td align="right">Additional Procedure</td>
							<td>
								<script id="xmlDataIsland1" type="xml/data">
									<companies>
				<%			 			try {
											Iterator itr				=	additionalProcList.iterator();
											while(itr.hasNext()) {
												NursingPostOpTbl post	=	(NursingPostOpTbl)itr.next();	%>
												<company1>
													<AdditionalProcedureName><%=post.getServiceName()%></AdditionalProcedureName>
													<ProcedureDepartment><%=post.getDeptName()%></ProcedureDepartment>
												</company1>
				<%							}
										} catch (Exception e) {
											e.printStackTrace();
										}	%>
									</companies>		
								</script>
								<script type="text/javascript">
									//	create ActiveWidgets data model - XML-based table
									var table1 = new AW.XML.Table;
									//  get reference to the xml data island node
									var xmlNode1 = document.getElementById("xmlDataIsland1");
									// extract xml string
									var xmlString1 = xmlNode1.innerHTML;
									//	assign xml data
									table1.setXML(xmlString1);
									//	define column labels
									var columns1= ["Additional Procedure","Department"];
									//	create ActiveWidgets Grid javascript object
									var obj1 = new AW.UI.Grid;
									//	assign unique id for the grid element
									obj1.setId("myGrid1")
									obj1.setStyle("width","70%");
									obj1.setColumnWidth([120,105]);
									obj1.setSize(230,80);
									//	obj1.setStyle("height","100%");
									//	set number of columns, rows
									obj1.setColumnCount(2);
									obj1.setRowCount(<%=additionalProcList.size()%>);
									//	provide column labels
									obj1.setHeaderText(columns1);
									//	define data formats
									var str = new AW.Formats.String;
									var num = new AW.Formats.Number;
									//	set data formats
									obj1.setCellFormat([str,str]);
									//	provide external model as a grid data source
									obj1.setCellModel(table1);
									//	write grid html to the page
									document.write(obj1);
								</script>
							</td>
							<td align="right">Pre OP Diagnosis</td>
							<td>
								<script id="xmlDataIsland" type="xml/data">
									<companies>
				<%			 			try {
											Iterator it					=	preOpDiagList.iterator();
											while(it.hasNext()) {
												NursingPostOpTbl post	=	(NursingPostOpTbl)it.next();	%>
												<company>
													<ICDCode><%=post.getIcdCodeShortDesc()%></ICDCode>
													<Description><%=post.getIcdCodeDesc()%></Description>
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
									obj.setColumnWidth([70,125]);
									obj.setSize(200,80);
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
								</script>
							</td>							
						</tr>
						<tr>
							<td align="right">Post OP Diagnosis</td>
							<td colspan="3">
								<script id="xmlDataIsland2" type="xml/data">
									<companies>
				<%			 			try {
											Iterator it2				=	postOPDiagList.iterator();
											while(it2.hasNext()) {
												NursingPostOpTbl post	=	(NursingPostOpTbl)it2.next();	%>				
												<company2>
													<ICDCode><%=post.getIcdCodeShortDesc()%></ICDCode>
													<Description><%=post.getIcdCodeDesc()%></Description>
												</company2>
				<%							}
										} catch (Exception e) {
											e.printStackTrace();
										}	%>								
									</companies>
								</script>
								<script type="text/javascript">
									//	create ActiveWidgets data model - XML-based table
									var table2 = new AW.XML.Table;
									//  get reference to the xml data island node
									var xmlNode2 = document.getElementById("xmlDataIsland2");
									// extract xml string
									var xmlString2 = xmlNode2.innerHTML;
									//	assign xml data
									table2.setXML(xmlString2);
									//	define column labels
									var columns2= ["Icd Code","Description"];
									//	create ActiveWidgets Grid javascript object
									var obj2 = new AW.UI.Grid;
									//	assign unique id for the grid element
									obj2.setId("myGrid2")
									obj2.setStyle("width","70%");
									obj2.setColumnWidth([70,150]);
									obj2.setSize(230,80);
									//	obj2.setStyle("height","100%");
									//	set number of columns, rows
									obj2.setColumnCount(2);
									obj2.setRowCount(<%=postOPDiagList.size()%>);
									//	provide column labels
									obj2.setHeaderText(columns2);
									//	define data formats
									var str = new AW.Formats.String;
									var num = new AW.Formats.Number;
									//	set data formats
									obj2.setCellFormat([str,str]);
									//	provide external model as a grid data source
									obj2.setCellModel(table2);
									//	write grid html to the page
									document.write(obj2);
								</script>
							</td>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Intra OP Complications</legend></fieldset></td>
						</tr>
						<tr>
							<td align="right">Intra OP Complications</td>
							<td colspan="3"><input type="text" id="intraOPComplications" name="intraOPComplications" class="input_field_large" readOnly /></td>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Vitals</legend></fieldset></td>
						</tr>
						<tr>
							<td align="right">Vitals</td>
							<td>
								<input type="button" name="addVitals" value="Enter Add / Modify vitals"  onclick="getPatientID();"/>
							</td>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Others</legend></fieldset></td>
						</tr>
						<tr>
							<td align="right">If Intubated</td>
							<td>
								<input type="radio" name="intubated" id="intubated1" value="true" onclick="displayIntubatedValues(this.value)"> Yes
								<input type="radio" name="intubated" id="intubated2" value="false" onclick="displayIntubatedValues(this.value)" checked="true"> No
							</td>
						</tr>
						<tr id="intubate1" style="display:none;">
							<td align="right">Mode</TD>
							<td>
								<select id="mode" name="mode" class="input_field_mdropdown">
									<option value="">Select</option>
									<option value="CPAP">CPAP</option>
									<option value="SIMV">SIMV</option>
									<option value="BIPAP">BIPAP</option>
									<option value="CMV">CMV</option>
								</select>
							</td>
							<td align="right">Expiratory Rate</td>
							<td><input type="text" id="expiratoryRate" name="expiratoryRate" class="input_field_medium"/> /min</td>
						</tr>
						<tr id="intubate2" style="display:none;">
							<td align="right">Minute Volume</td>
							<td><input type="text" id="minuteVolume" name="minuteVolume" class="input_field_medium"/> ml</td>
							<td align="right">FiO2</td>
							<td><input type="text" id="fio2" name="fio2" class="input_field_medium"/> %</td>
						</tr>
						<tr id="intubate3" style="display:none;">
							<td align="right">Date</td>
							<td><input type="text" id="intubateDate" name="intubateDate" class="input_field_medium text-input datepicker"/></td>
							<td align="right">Inspiratory Rate</td>
							<td><input type="text" id="inspiratoryRate" name="inspiratoryRate" class="input_field_medium"/> /min</td>
						</tr>
						<tr id="intubate4" style="display:none;">
							<td align="right">Tidal volume</td>
							<td><input type="text" id="tidalVolume" name="tidalVolume" class="input_field_medium"/> ml</td>
							<td align="right">Airway Pressure</td>
							<td><input type="text" id="airwayPressure" name="airwayPressure" class="input_field_medium"/> /min</td>
						</tr>
						<tr id="intubate5" style="display:none;">
							<td align="right">Saturation</td>
							<td><input type="text" id="saturation" name="saturation" class="input_field_medium"/> %</td>
							<td align="right">Time</td>
							<td>
					<% 			String s1		=	"";		%>	
								<select id="fromHour" name="fromHour" class="input_field_yeardropdown">
									<option value="">hours</option>
					<%				for(int hh=0;hh<=23;hh++) {
										s1	=	new Integer(hh).toString();		%>	
										<option value="<%=s1%>"><%=s1%></option>
					<%				} 	%>
								</select>&nbsp;(hh)&nbsp;
								<select id="fromMin" name="fromMin" class="input_field_yeardropdown">
									<option value="">mins</option>
					<%				for(int ss=0;ss<=59;ss++) { 	%>
										<option value="<%=ss%>"><%=ss%></option>
					<%				} 	%>				
								</select>
							</td>
						</tr>
						<tr id="intubate6" style="display:none;">
							<td align="right">Extubation</td>
							<td>
								<input type="radio" name="extubation" id="extubation1" value="true" onclick="displayExtubatedValues(this.value)"> Yes
								<input type="radio" name="extubation" id="extubation2" value="false" onclick="displayExtubatedValues(this.value)" checked="true"> No
							</td>
						</tr>
						<tr id="extubate1" style="display:none;">
							<td align="right">Anaesthetist Name</td>
							<td>
								<select id="anaesthetistName" name="anaesthetistName" class="input_field_mdropdown">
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
							<td align="right">Nurse Name</td>
							<td>
								<select id="nurseName" name="nurseName" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getEmpListByEmpType("Nurse");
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
							<td align="right">Other Invasive Line In-Situ</td>
							<td>
								<select id="invasiveLine" name="invasiveLine" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getInvasiveLineInSituList();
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
							<td align="right">Dressing</td>
							<td><textarea id="dressing" name="dressing" style="border: outset;overflow:auto;" class="input_field_color" cols="22" rows="3"></textarea></td>
						</tr>
						<tr>
							<td align="right">Transfer <span class="mandatory">*</span></td>
							<td>
								<select id="transfer" name="transfer" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getPatientTransferList();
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
							<td align="right">Comments</td>
							<td><textarea id="comments" name="comments" style="border: outset;overflow:auto;" class="input_field_color" cols="22" rows="3"></textarea></td>
						</tr>
						<tr>
							<th align="right" colspan="5">
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="addSaveValidations();set('updateNursingPostOPCare')" />
										<input type="button" name="reset" id="reset" value="Reset" onclick="loadValues();$('#saveForm').validationEngine('hide');" >
				<%					}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="addSaveValidations();set('saveNursingPostOPCare')" />
									<input type="reset" name="reset" id="reset" value="Reset" onclick="$('#saveForm').validationEngine('hide');" >
				<% 				}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="procedureId" name="procedureId"/>
								<input type="hidden" id="anesthetistId" name="anesthetistId"/>
								<input type="hidden" id="surgeonId" name="surgeonId"/>
								<input type="hidden" id="nurseId" name="nurseId"/>
								<input type="hidden" id="technicianId" name="technicianId"/>
								<input type="hidden" id="assistantAnesthetistId" name="assistantAnesthetistId"/>
								<input type="hidden" id="assistantSurgeonId" name="assistantSurgeonId"/>
								<input type="hidden" id="assistantNurseId" name="assistantNurseId"/>
								<input type="hidden" id="nursingPostOPCareId" name="nursingPostOPCareId"/>
								<input type="hidden" id="pacuId" name="pacuId"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>