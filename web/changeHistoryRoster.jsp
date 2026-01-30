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
										SimpleDateFormat sdft = new SimpleDateFormat("HH:mm");					
										SimpleDateFormat sdf1	=	 new SimpleDateFormat("dd/MM/yyyy");
										SimpleDateFormat sdf2 			=   new SimpleDateFormat("dd/MM/yyyy");	
										ArrayList changeList = util.getChangeHistorySaveRoaster(request.getParameter("id"),request.getParameter("id1"),request.getParameter("tableName"),request.getParameter("tableName1"));
										if(changeList.size()>0) {	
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
													<%}if(bean.getOldValue() != null && !bean.getOldValue().equalsIgnoreCase("null") && (bean.getFieldName().equalsIgnoreCase("generated_time") || bean.getFieldName().equalsIgnoreCase("break1_from_time") || bean.getFieldName().equalsIgnoreCase("break2_from_time") || bean.getFieldName().equalsIgnoreCase("break3_from_time") || bean.getFieldName().equalsIgnoreCase("break1_to_time") || bean.getFieldName().equalsIgnoreCase("break2_to_time") || bean.getFieldName().equalsIgnoreCase("break3_to_time") || bean.getFieldName().equalsIgnoreCase("from_time") || bean.getFieldName().equalsIgnoreCase("to_time") || bean.getFieldName().equalsIgnoreCase("roster_from_time") || bean.getFieldName().equalsIgnoreCase("roster_to_time")) && (request.getParameter("tableName").equalsIgnoreCase("roster_header_tbl") || request.getParameter("tableName1").equalsIgnoreCase("roster_detailed_tbl"))){%>
														<% String dateString = bean.getOldValue();
																	SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSS");
																	Date date=null;
																	try { date = inputFormat.parse(dateString);} catch (ParseException e) {e.printStackTrace();}
														if(bean.getFieldName().equalsIgnoreCase("generated_time")){			%>
														<old><%=sdf.format(date)%></old>
														<%}else{%>	<old><%=sdft.format(date)%></old> <%}}else if(bean.getOldValue()!=null && !bean.getOldValue().equalsIgnoreCase("null")  && bean.getFieldName().equalsIgnoreCase("is_force_book_allowed")){%>
														<%if(bean.getOldValue().equals("0")){%>
														<old><%="UnCheck"%></old>
														<%}else{%><old><%="Check"%></old><%}%>
													<%}else if(bean.getOldValue()!=null && !bean.getOldValue().equalsIgnoreCase("null")){%>
														
														<old><%=bean.getOldValue()%></old>
													<%}else{%>
														<old></old>
													<%}if (bean.getNewValue() != null && !bean.getNewValue().equalsIgnoreCase("null") && (bean.getFieldName().equalsIgnoreCase("generated_time") || bean.getFieldName().equalsIgnoreCase("break1_from_time") || bean.getFieldName().equalsIgnoreCase("break2_from_time") || bean.getFieldName().equalsIgnoreCase("break3_from_time") || bean.getFieldName().equalsIgnoreCase("break1_to_time") || bean.getFieldName().equalsIgnoreCase("break2_to_time") || bean.getFieldName().equalsIgnoreCase("break3_to_time") || bean.getFieldName().equalsIgnoreCase("from_time") || bean.getFieldName().equalsIgnoreCase("to_time") || bean.getFieldName().equalsIgnoreCase("roster_from_time") || bean.getFieldName().equalsIgnoreCase("roster_to_time")) && (request.getParameter("tableName").equalsIgnoreCase("roster_header_tbl") || request.getParameter("tableName1").equalsIgnoreCase("roster_detailed_tbl"))) {%>
														<% String dateString = bean.getNewValue();
																	SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSS");
																	Date date=null;
																	try { date = inputFormat.parse(dateString);} catch (ParseException e) {e.printStackTrace();}
																	if(bean.getFieldName().equalsIgnoreCase("generated_time")){		%>
														<newValue><%=sdf.format(date)%></newValue>
																	<%}else{%><newValue><%=sdft.format(date)%></newValue><%}}else if(bean.getNewValue()!=null && !bean.getNewValue().equalsIgnoreCase("null")  && bean.getFieldName().equalsIgnoreCase("is_force_book_allowed")){%>
														<%if(bean.getNewValue().equals("0")){%>
														<old><%="UnCheck"%></old>
														<%}else{%><old><%="Check"%></old><%}%>
													<%}else if(bean.getNewValue()!=null && !bean.getNewValue().equalsIgnoreCase("null")){%>
														<newValue><%=bean.getNewValue()%></newValue>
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
									obj.setColumnWidth([(window.innerWidth/4),(window.innerWidth/7),(window.innerWidth/7),(window.innerWidth/4),(window.innerWidth/8)]);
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