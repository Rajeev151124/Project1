<%@ page import="com.cgsl.neura.bean.AuditLogTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.ParseException"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import ="java.text.SimpleDateFormat" %>
<% Utility util=Utility.getInstance();%>
	<head>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css">
		<link type="text/css" rel="stylesheet" href="css/generic.css">
		<link type='text/css' rel="stylesheet" href="css/aw.css"/>		
		<script type="text/javascript" src="js/aw.js" ></script>
		<script>
			window.onresize = function() {document.location.reload(true);} 
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>View History</h3>    
				</div>
				<form name="changeViewForm" method="post"  >
					<table width="100%">
						<tr align="right">
							<td> <%= request.getParameter("name")%> &nbsp; :  </td>
							<td align="left"><input type="text" value="<%= request.getParameter("id")%>" readonly /></td>
						</tr>
						<tr>
							<td colspan="2">
								<script id="xmlDataIsland" type="xml/data">
								<companies>
					<%					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");	
										SimpleDateFormat sdf1	=	 new SimpleDateFormat("dd/MM/yyyy");
										SimpleDateFormat sdf2 			=   new SimpleDateFormat("dd/MM/yyyy");	
										ArrayList changeList = null;
										if(request.getParameter("tableName").equals("master_coa_se_assignment_tbl")){
										changeList = util.getChangeHistoryCOA(request.getParameter("id"),request.getParameter("tableName"));
										}else{
										changeList = util.getChangeHistory(request.getParameter("id"),request.getParameter("tableName"));
										}
										if(changeList.size() > 0) {	
										    Iterator it = changeList.iterator();
											String updatedBy="";
											while(it.hasNext())	{
												AuditLogTbl bean = (AuditLogTbl)it.next();	
												if(bean.getUpdatedBy()!=null){
													updatedBy=bean.getUpdatedBy();
												}%>
												<company>
													<%if(bean.getFieldName()!=null){%>
													<field><%=bean.getFieldName()%></field>
													<%}else{%>
													<field></field>
													<%}if(bean.getOldValue()!=null && !bean.getOldValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("generated_time") && request.getParameter("tableName").equalsIgnoreCase("roster_header_tbl")){%>
														<% String dateString = bean.getOldValue();
																	SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSS");
																	Date date=null;
																	try { date = inputFormat.parse(dateString);} catch (ParseException e) {e.printStackTrace();}%>
														<old><%=sdf.format(date)%></old>
													<%}else if(bean.getOldValue()!=null && !bean.getOldValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("title_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String titles=util.getDescFromId("titleId","titleDesc", "MasterTitleTbl", Integer.parseInt(bean.getOldValue()));%>
														<old><%=titles%></old>
													<%}else if(bean.getOldValue()!=null && !bean.getOldValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("corr_state_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String state=util.getDescFromId("stateId","stateDesc", "MasterStateTbl", Integer.parseInt(bean.getOldValue()));%>
														<old><%=state%></old>
													<%}else if(bean.getOldValue()!=null && !bean.getOldValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("patient_source_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String stateIds=util.getDescFromId("patientSourceId","patientSourceDesc", "MasterPatientSourceTbl", Integer.parseInt(bean.getOldValue()));%>
														<old><%=stateIds%></old>
													<%}else if(bean.getOldValue()!=null && !bean.getOldValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("gender_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String genderIds=util.getDescFromId("genderId","genderDesc", "MasterGenderTbl", Integer.parseInt(bean.getOldValue()));%>
														<old><%=genderIds%></old>
													<%}else if(bean.getOldValue()!=null && !bean.getOldValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("blood_group_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String bloodGroupIds=util.getDescFromId("bloodGroupId","bloodGroupDesc", "MasterBloodGroupTbl", Integer.parseInt(bean.getOldValue()));%>
														<old><%=bloodGroupIds%></old>
													<%}else if(bean.getOldValue()!=null && !bean.getOldValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("corr_district_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String districtIds=util.getDescFromId("districtId","districtDesc", "MasterDistrictTbl", Integer.parseInt(bean.getOldValue()));%>
														<old><%=districtIds%></old>
													<%}else if(bean.getOldValue()!=null && !bean.getOldValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("language_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String languageIds=util.getDescFromId("languageId","languageDesc", "MasterLanguageTbl", Integer.parseInt(bean.getOldValue()));%>
														<old><%=languageIds%></old>
													<%}else if(bean.getOldValue()!=null && !bean.getOldValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("relation_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String relationIds=util.getDescFromId("relationId","relationDesc", "MasterRelationTbl", Integer.parseInt(bean.getOldValue()));%>
														<old><%=relationIds%></old>
													<%}else if(bean.getOldValue()!=null && !bean.getOldValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("insurance_company_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String insuranceCompanyIds=util.getDescFromId("insuranceCompanyId","relationDesc", "MasterInsuranceCompanyTbl", Integer.parseInt(bean.getOldValue()));%>
														<old><%=insuranceCompanyIds%></old>
													<%}else if(bean.getOldValue()!=null && !bean.getOldValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("nextkin_relation_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String relationIdss=util.getDescFromId("relationId","relationDesc", "MasterRelationTbl", Integer.parseInt(bean.getOldValue()));%>
														<old><%=relationIdss%></old>
													<%}else if(bean.getOldValue()!=null && !bean.getOldValue().equalsIgnoreCase("null")){%>
														
														<old><%=bean.getOldValue()%></old>
													<%}else{%>
														<old></old>	
													<%}if(bean.getNewValue()!=null && !bean.getNewValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("generated_time")&& request.getParameter("tableName").equalsIgnoreCase("roster_header_tbl")){%>
														<% String dateString = bean.getNewValue();
																	SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSS");
																	Date date=null;
																	try { date = inputFormat.parse(dateString);} catch (ParseException e) {e.printStackTrace();}%>
														<newValue><%=sdf.format(date)%></newValue>
													<%}else if(bean.getNewValue()!=null && !bean.getNewValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("title_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String titles=util.getDescFromId("titleId","titleDesc", "MasterTitleTbl", Integer.parseInt(bean.getNewValue()));%>
														<newValue><%=titles%></newValue>
													<%}else if(bean.getNewValue()!=null && !bean.getNewValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("corr_state_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String state=util.getDescFromId("stateId","stateDesc", "MasterStateTbl", Integer.parseInt(bean.getNewValue()));%>
														<newValue><%=state%></newValue>
													<%}else if(bean.getNewValue()!=null && !bean.getNewValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("patient_source_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String stateIds=util.getDescFromId("patientSourceId","patientSourceDesc", "MasterPatientSourceTbl", Integer.parseInt(bean.getNewValue()));%>
														<newValue><%=stateIds%></newValue>
													<%}else if(bean.getNewValue()!=null && !bean.getNewValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("gender_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String genderIds=util.getDescFromId("genderId","genderDesc", "MasterGenderTbl", Integer.parseInt(bean.getNewValue()));%>
														<newValue><%=genderIds%></newValue>
													<%}else if(bean.getNewValue()!=null && !bean.getNewValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("blood_group_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String bloodGroupIds=util.getDescFromId("bloodGroupId","bloodGroupDesc", "MasterBloodGroupTbl", Integer.parseInt(bean.getNewValue()));%>
														<newValue><%=bloodGroupIds%></newValue>
													<%}else if(bean.getNewValue()!=null && !bean.getNewValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("corr_district_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String districtIds=util.getDescFromId("districtId","districtDesc", "MasterDistrictTbl", Integer.parseInt(bean.getNewValue()));%>
														<newValue><%=districtIds%></newValue>
													<%}else if(bean.getNewValue()!=null && !bean.getNewValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("language_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String languageIds=util.getDescFromId("languageId","languageDesc", "MasterLanguageTbl", Integer.parseInt(bean.getNewValue()));%>
														<newValue><%=languageIds%></newValue>
													<%}else if(bean.getNewValue()!=null && !bean.getNewValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("relation_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String relationIds=util.getDescFromId("relationId","relationDesc", "MasterRelationTbl", Integer.parseInt(bean.getNewValue()));%>
														<newValue><%=relationIds%></newValue>
													<%}else if(bean.getNewValue()!=null && !bean.getNewValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("insurance_company_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String insuranceCompanyIds=util.getDescFromId("insuranceCompanyId","insuranceCompanyCode", "MasterInsuranceCompanyTbl", Integer.parseInt(bean.getNewValue()));%>
														<newValue><%=insuranceCompanyIds%></newValue>
													<%}else if(bean.getNewValue()!=null && !bean.getNewValue().equalsIgnoreCase("null") && bean.getFieldName().equalsIgnoreCase("nextkin_relation_id") && request.getParameter("tableName").equalsIgnoreCase("patient_details_tbl")){%>
														<% String relationIdss=util.getDescFromId("relationId","relationDesc", "MasterRelationTbl", Integer.parseInt(bean.getNewValue()));%>
														<newValue><%=relationIdss%></newValue>
													<%}else{%>
														<newValue><%=bean.getNewValue()%></newValue>
													<%}if(bean.getTimeStamp()!=null){%>
														<date><%=sdf.format(bean.getTimeStamp())%></date>	
													<%}else{%>
														<date></date>
													<%}if(updatedBy!=null && !updatedBy.equals("")){%>
														<user><%=updatedBy%></user>
													<%}else{%>
														<user></user>
													<%}%>
												</company>
					<%						}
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
									var columns = ["Field Name", "Old Value", "New Value", "Change Date","User Name"];
									//	create ActiveWidgets Grid javascript object
									var obj = new AW.UI.Grid;
									//	assign unique id for the grid element
									obj.setId("myGrid");
									obj.setStyle("width","97%");
									//	set number of columns, rows
									obj.setColumnCount(5);
									obj.setRowCount(<%=changeList.size()%>);
									obj.setColumnWidth([(window.innerWidth/4),(window.innerWidth/7),(window.innerWidth/7),(window.innerWidth/4),(window.innerWidth/4)]);
									//obj.setColumnWidth([125,80,80,125,60]);
									//	provide column labels
									obj.setHeaderText(columns);
									//	define data formats
									var str = new AW.Formats.String;
									var num = new AW.Formats.Number;
									//	set data formats
									obj.setCellFormat([str, str, str, str, str]);
									//	provide external model as a grid data source
									obj.setCellModel(table);
									//	write grid html to the page
									document.write(obj);
									//	obj.onCellClicked = function(event, col, row){setValue((this.getCellText(0, row)))};
								</script>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right">
								<input type="button" name="Close" value="Close" onclick="window.close()" />	
							</td>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>