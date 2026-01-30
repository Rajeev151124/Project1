<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PacuDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.NursingIntraOpTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PacuDetailsTbl" scope="page" />
<jsp:useBean id="nursingIntraOpForm" class="com.cgsl.neura.bean.NursingIntraOpTbl" scope="page" />
	<head>
		<title>..:: Neura - PACU ::..</title>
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
			
			function getPatientID(){
			alert("hi");
				var patid= document.getElementById("patientId").value;
				var url='vitalsSFS.jsp?purpose=clinicalRecord&vitaltype=normal&patientID='+patid;
				MM_openBrWindow(url,'123','scrollbars=yes,width=900,height=600')
			}
			function MM_openBrWindow(theURL,winName,features) {
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			// Patient OTSOASFS
			function getOTPatientDetailsFromSFS(otId,patientId,episodeId,firstName,gender,Service,Anesthetist,Surgeon,operationDate) {
				document.getElementById("otId").value				=	otId;
				document.getElementById("patientId").value			=	patientId;
				document.getElementById("episodeId").value			=	episodeId;
				//document.getElementById("primaryProcedure").value	=	Service;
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
			
			function removeSaveValidations() {
				$('#primaryProcedure').removeClass('validate[required]');
			}
			
			function addSaveValidations() {
				$('#primaryProcedure').addClass('validate[required]');
			}
			
			function loadValues() {
			<%	if(request.getAttribute("nursingIntraOpBean") != null) {
					nursingIntraOpForm 		=	(NursingIntraOpTbl) request.getAttribute("nursingIntraOpBean");
					if(nursingIntraOpForm.getMasterMaterialServiceHeaderTbl() != null) {			%>
						document.getElementById("procedureId").value		=	'<%=nursingIntraOpForm.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()%>';
						document.getElementById("primaryProcedure").value	=	'<%=nursingIntraOpForm.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()%>';
			<%		} if(nursingIntraOpForm.getEmpDetailsTblByPrimaryAnesthetistId() != null) { 	%>			
						document.getElementById("anesthetistId").value		=	'<%=nursingIntraOpForm.getEmpDetailsTblByPrimaryAnesthetistId().getEmployeeId()%>';
						document.getElementById("anesthetist").value		=	'<%=nursingIntraOpForm.getEmpDetailsTblByPrimaryAnesthetistId().getFirstName()%>';
			<%		} if(nursingIntraOpForm.getEmpDetailsTblByPrimarySurgeonId() != null) { 		%>			
						document.getElementById("surgeonId").value			=	'<%=nursingIntraOpForm.getEmpDetailsTblByPrimarySurgeonId().getEmployeeId()%>';
						document.getElementById("primarySurgeon").value		=	'<%=nursingIntraOpForm.getEmpDetailsTblByPrimarySurgeonId().getFirstName()%>';
			<%		} if(nursingIntraOpForm.getEmpDetailsTblByTechnicianId() != null) { 			%>			
						document.getElementById("technicianId").value		=	'<%=nursingIntraOpForm.getEmpDetailsTblByTechnicianId().getEmployeeId()%>';
						document.getElementById("technician").value			=	'<%=nursingIntraOpForm.getEmpDetailsTblByTechnicianId().getFirstName()%>';
			<%		} if(nursingIntraOpForm.getEmpDetailsTblByPrimaryNurseId() != null) { 			%>			
						document.getElementById("nurseId").value			=	'<%=nursingIntraOpForm.getEmpDetailsTblByPrimaryNurseId().getEmployeeId()%>';
						document.getElementById("scrubNurse").value			=	'<%=nursingIntraOpForm.getEmpDetailsTblByPrimaryNurseId().getFirstName()%>';
			<%		} if(nursingIntraOpForm.getEmpDetailsTblByAssistantSurgeonId() != null) { 		%>			
						document.getElementById("assistantSurgeonId").value	=	'<%=nursingIntraOpForm.getEmpDetailsTblByAssistantSurgeonId().getEmployeeId()%>';
						document.getElementById("assistantSurgeon").value	=	'<%=nursingIntraOpForm.getEmpDetailsTblByAssistantSurgeonId().getFirstName()%>';
			<%		} if(nursingIntraOpForm.getEmpDetailsTblByAssistantAnesthetistId() != null) { 	%>			
						document.getElementById("assistantAnesthetistId").value	=	'<%=nursingIntraOpForm.getEmpDetailsTblByAssistantAnesthetistId().getEmployeeId()%>';
						document.getElementById("assistantAnesthetist").value	=	'<%=nursingIntraOpForm.getEmpDetailsTblByAssistantAnesthetistId().getFirstName()%>';
			<%		} if(nursingIntraOpForm.getEmpDetailsTblByAssistantNurseId() != null) { 		%>			
						document.getElementById("assistantNurseId").value	=	'<%=nursingIntraOpForm.getEmpDetailsTblByAssistantNurseId().getEmployeeId()%>';
						document.getElementById("circulatoryNurse").value	=	'<%=nursingIntraOpForm.getEmpDetailsTblByAssistantNurseId().getFirstName()%>';
			<%		}
				} if(request.getAttribute("formBean") != null && request.getAttribute("nursingIntraOpBean") == null) {
					form 					=	(PacuDetailsTbl) request.getAttribute("formBean"); 	%>
					document.getElementById("pacuId").value					=	'<%=form.getPacuId()%>';
					document.getElementById("patientId").value				=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("episodeId").value				=	'<%=form.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById("otId").value					=	'<%=form.getOtPoaTbl().getOtId()%>';
			<%		if(form.getMasterMaterialServiceHeaderTblByPrimaryProcedureId() != null) {		%>		
						document.getElementById("procedureId").value		=	'<%=form.getMasterMaterialServiceHeaderTblByPrimaryProcedureId().getMaterialServiceId()%>';
						document.getElementById("primaryProcedure").value	=	'<%=form.getMasterMaterialServiceHeaderTblByPrimaryProcedureId().getMaterialServiceDesc()%>';
			<%		} if(form.getEmpDetailsTblByPrimaryAnesthetistId() != null) { 	%>
						document.getElementById("anesthetistId").value		=	'<%=form.getEmpDetailsTblByPrimaryAnesthetistId().getEmployeeId()%>';
						document.getElementById("anesthetist").value		=	'<%=form.getEmpDetailsTblByPrimaryAnesthetistId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByPrimarySurgeonId() != null) { 		%>
						document.getElementById("surgeonId").value			=	'<%=form.getEmpDetailsTblByPrimarySurgeonId().getEmployeeId()%>';
						document.getElementById("primarySurgeon").value		=	'<%=form.getEmpDetailsTblByPrimarySurgeonId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByTechnicianId() != null) { 			%>		
						document.getElementById("technicianId").value		=	'<%=form.getEmpDetailsTblByTechnicianId().getEmployeeId()%>';
						document.getElementById("technician").value			=	'<%=form.getEmpDetailsTblByTechnicianId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByScrubNurseId() != null) { 			%>		
						document.getElementById("nurseId").value			=	'<%=form.getEmpDetailsTblByScrubNurseId().getEmployeeId()%>';
						document.getElementById("scrubNurse").value			=	'<%=form.getEmpDetailsTblByScrubNurseId().getFirstName()%>';
			<%		}if(form.getEmpDetailsTblByAssistantSurgeonId() != null) { 		%>			
						document.getElementById("assistantSurgeonId").value	=	'<%=form.getEmpDetailsTblByAssistantSurgeonId().getEmployeeId()%>';
						document.getElementById("assistantSurgeon").value	=	'<%=form.getEmpDetailsTblByAssistantSurgeonId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByAssistantAnesthetistId() != null) { %>			
						document.getElementById("assistantAnesthetistId").value	=	'<%=form.getEmpDetailsTblByAssistantAnesthetistId().getEmployeeId()%>';
						document.getElementById("assistantAnesthetist").value	=	'<%=form.getEmpDetailsTblByAssistantAnesthetistId().getFirstName()%>';
			<%		} if(form.getEmpDetailsTblByCirculatoryNurseId() != null) { 	%>			
						document.getElementById("assistantNurseId").value	=	'<%=form.getEmpDetailsTblByCirculatoryNurseId().getEmployeeId()%>';
						document.getElementById("circulatoryNurse").value	=	'<%=form.getEmpDetailsTblByCirculatoryNurseId().getFirstName()%>';
			<%		} if(form.getComments() != null) { 								%>
						document.getElementById("comments").value			=	'<%=form.getComments()%>';
			<%		} if(form.getSpecialInstruction() != null) { 					%>
						document.getElementById("specialInstruction").value	=	'<%=form.getSpecialInstruction()%>';
			<%		} if(form.getMasterTransferTbl() != null) { 	%>
						$("select[name='transfer'] option[value='<%=form.getMasterTransferTbl().getTransferId()%>']").attr("selected", true);
			<%		}
				} if(request.getAttribute("formBean") != null && request.getAttribute("nursingIntraOpBean") != null) {
					form 					=	(PacuDetailsTbl) request.getAttribute("formBean"); 	%>
					document.getElementById("pacuId").value					=	'<%=form.getPacuId()%>';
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
				}		%>			
			}
			
			$(document).ready(function () {
				$('#saveForm').validationEngine();
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'PACU',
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
				   <h3>PACU/Recovery Room</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="pacuAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="23%" align="right">Patient Id <span class="mandatory">*</span></td>
							<td width="30%"><input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" readOnly />
								<a href="javascript:PopupCenter('patientOTPOASFS.jsp','111',835,650,'search');">
									<img border="0" src="images/icon_sfs.gif" class="icon">
								</a>
								<input type="submit" id="fetch" name="fetch" value="Fetch ..." onClick="removeSaveValidations();set('fetchPACU');"/>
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
								<input type="submit" id="display" name="display" value="Display" onclick="removeSaveValidations();set('displayPACU');" />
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
												PacuDetailsTbl pacu		=	(PacuDetailsTbl)itr.next();	%>
												<company1>
													<AdditionalProcedureName><%=pacu.getServiceName()%></AdditionalProcedureName>
													<ProcedureDepartment><%=pacu.getDeptName()%></ProcedureDepartment>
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
									var columns1= ["Additional Procedure","Department",];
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
									obj1.onCellClicked = function(event, col, row){setValue((this.getCellText(0, row)))};
								</script>
							</td>
							<td align="right">Pre OP Diagnosis</td>
							<td>
								<script id="xmlDataIsland" type="xml/data">
									<companies>
				<%			 			try {
											Iterator it					=	preOpDiagList.iterator();
											while(it.hasNext()) {
												PacuDetailsTbl sn		=	(PacuDetailsTbl)it.next();	%>
												<company>
													<ICDCode><%=sn.getIcdCodeShortDesc()%></ICDCode>
													<Description><%=sn.getIcdCodeDesc()%></Description>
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
									obj.onCellClicked = function(event, col, row){setValue((this.getCellText(0, row)))};
								</script>
							</td>							
						</tr>
						<tr>
							<td align="right">Vitals</td>
							<td>
								<input type="button" name="addVitals" value="Enter Add / Modify vitals" onclick="getPatientID();"/>
							</td>
						</tr>
						<tr>
							<td align="right">Comments</td>
							<td><textarea id="comments" name="comments" style="border: outset;overflow:auto;" class="input_field_color" cols="25" rows="3"></textarea></td>
						</tr>
						<tr>
							<td align="right">Special Instruction</td>
							<td><textarea id="specialInstruction" name="specialInstruction" style="border: outset;overflow:auto;" class="input_field_color" cols="25" rows="3"></textarea></td>
						</tr>
						<tr>
							<td align="right">Transfer</td>
							<td>
								<select id="transfer" name="transfer" class="input_field_mdropdown">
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
						</tr>
						<tr>
							<th align="right" colspan="5">
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="addSaveValidations();set('updatePACU')" />
										<input type="button" name="reset" id="reset" value="Reset" onclick="loadValues();$('#saveForm').validationEngine('hide');" >
				<%					}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="addSaveValidations();set('savePACU')" />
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
								<input type="hidden" id="pacuId" name="pacuId"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>