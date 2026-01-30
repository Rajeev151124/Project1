<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Set"%>
<%@ page import="java.util.HashSet"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.MasterTemplateTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterTemplateDetailsTbl" %>
<% Utility util = Utility.getInstance();%>
<jsp:useBean id="template" class="com.cgsl.neura.bean.MasterTemplateTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Floor ::..</title>
	    <script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.insertForm.dispatch.value=target;
			}

			function enableFieldsT() {
				document.getElementById("templatedetails").style.display="table";
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Template', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});
			
			function loadValues(){
				<%
					Set<Integer> 	empList		=	new HashSet<Integer>();
					if(request.getAttribute("template")!=null && !request.getAttribute("template").equals("")){
					template	=	(MasterTemplateTbl)request.getAttribute("template");%>
						document.getElementById("templateDesc").value		=	'<%=template.getTemplateDesc()%>';
						document.getElementById('templateDesc').readOnly	=	true;
					<%if(template.getTemplateType()!=null && !template.getTemplateType().equals("")){%>
						document.getElementById("templateType").value		=	'<%=template.getTemplateType()%>';
					<%}
					if(template.getMasterDepartmentTbl()!=null){%>
						document.getElementById("deptId").value		=	'<%=template.getMasterDepartmentTbl().getDeptId()%>';
					<%}
					if(template.getAssgnTemplateEmptypeTbl()!=null){
						empList		=	template.getAssgnTemplateEmptypeTbl();
					}
					//template display 
					if(request.getAttribute("templateDetails")!=null && !request.getAttribute("templateDetails").equals("")){
						int i=0;
						ArrayList<MasterTemplateDetailsTbl>	list	=	(ArrayList<MasterTemplateDetailsTbl>)request.getAttribute("templateDetails");
						for(MasterTemplateDetailsTbl bean:list){
							i++;
							System.out.println(".........................");%>
							
							var tbl = document.getElementById('temptblSample');
								var lastRow = tbl.rows.length;
								// if there's no header row in the table, then iteration = lastRow + 1
								var iteration = lastRow;
								var row = tbl.insertRow(lastRow);
								// create a new cell  --0 or Index
								var cell0 = row.insertCell(0);
								var el0 = document.createElement('input');
								  	el0.type = 'text';
								  	el0.name = 'checkbox1' + <%=i%>;
								  	el0.id = 'checkbox1' + <%=i%>;
								  	el0.value = <%=i%>;
								  	el0.size = 1;
								  	el0.readOnly=true;
								  	cell0.appendChild(el0);
							
							// create a new cell   --1 type of text field
								var cell1 = row.insertCell(1);
								var el1 = document.createElement('SELECT') ;
								   	el1.name = 'textType' + <%=i%>;
								   	el1.id = 'textType' + <%=i%>;
								   	el1.className	=	"input_field_medium validate[required]";
								var objOption = document.createElement('option') ;  
								   	objOption.text="Select"; 
								   	objOption.value="";
								   	el1.options.add(objOption) 
								var objOption1 = document.createElement('option') ;  
								var objOption2 = document.createElement('option') ;
								var objOption3 = document.createElement('option') ;
								var objOption4 = document.createElement('option') ;
								var objOption5 = document.createElement('option') ;
								var objOption6 = document.createElement('option') ;
								var objOption7 = document.createElement('option') ;
								var objOption8 = document.createElement('option') ;
								var objOption9 = document.createElement('option') ;
								var objOption10 = document.createElement('option') ;
								   	objOption2.text="Label"; 
								   	objOption2.value="Label";
								   	el1.options.add(objOption2)   
								   	objOption1.text="Text"; 
								   	objOption1.value="Text";
								   	el1.options.add(objOption1)
								   	objOption3.text="TextArea"; 
								   	objOption3.value="TextArea";
								   	el1.options.add(objOption3)
								   	objOption4.text="CheckBox"; 
								   	objOption4.value="CheckBox";
								   	el1.options.add(objOption4)
								   	objOption5.text="Radio"; 
								   	objOption5.value="Radio";
								   	el1.options.add(objOption5)
								   	objOption6.text="Dropdown"; 
								   	objOption6.value="Dropdown";
								   	el1.options.add(objOption6)
								   	objOption7.text="ListBox"; 
								   	objOption7.value="ListBox";
								   	el1.options.add(objOption7)
									objOption8.text="Date"; 
								   	objOption8.value="Date";
								   	el1.options.add(objOption8)
									objOption9.text="Time"; 
								   	objOption9.value="Time";
								   	el1.options.add(objOption9)
									objOption10.text="DateTime"; 
								   	objOption10.value="DateTime";
								   	el1.options.add(objOption10)
								   	el1.onchange=function(){distressFieldsAddRow(<%=i%>)};
									cell1.appendChild(el1);
									switch('<%=bean.getTextType()%>'){//Type of Text
										case "Label":
											objOption2.selected=true
										break;
										case "Text":
											objOption1.selected=true
										break;
										case "TextArea":
											objOption3.selected=true
										break;
										case "CheckBox":
											objOption4.selected=true
										break;
										case "Radio":
											objOption5.selected=true
										break;
										case "Dropdown":
											objOption6.selected=true
										break;
										case "ListBox":
											objOption7.selected=true
										break;
										case "Date":
											objOption8.selected=true
										break;
										case "Time":
											objOption9.selected=true
										break;
										case "DateTime":
											objOption10.selected=true
										break;
									}
									
							// create a new cell   --2 text field name
								var cell2 = row.insertCell(2);
								var el2 = document.createElement('input');
								  	el2.type = 'text';
								  	el2.name = 'name' + <%=i%>;
								  	el2.id = 'name' + <%=i%>;
								  	el2.size = '30';
								  	el2.className	=	"input_field_medium validate[required]"; 
								  	el2.style.display='none';
								  	cell2.appendChild(el2);	
									
							// create a new cell   --3 text field value
								var cell3 = row.insertCell(3);
								var el3 = document.createElement('input');
								   	el3.name = 'field' + <%=i%>;
								   	el3.id = 'field' + <%=i%>;
								  // el2.size = 50;
								   	el3.className	=	"input_field_large validate[required]";  
								   	el3.style.display='none';
								   	el3.type = 'text';
								   	cell3.appendChild(el3);
									
							// create a new cell   --4 //text filed size  
								var cell4 = row.insertCell(4);
								var el4 = document.createElement('input');
								  	el4.type = 'text';
								  	el4.name = 'size' + <%=i%>;
								  	el4.id = 'size' + <%=i%>;
								  	el4.size = '5';
								  	el4.className	=	"input_field_small validate[required]"; 
								  	el4.style.display='none';
								  	cell4.appendChild(el4);
								  
							// create a new cell   --5 //text field validation 
								var cell5 = row.insertCell(5);
								var el5 = document.createElement('SELECT') ;
								   	el5.name = 'opt' + <%=i%>;
								   	el5.id = 'opt' + <%=i%>;
								   	el5.className	=	"input_field_mdropdown validate[required]";
								var objOption = document.createElement('option') ;  
								   	objOption.text="Select"; 
								   	objOption.value="";
								   	el5.options.add(objOption) 
								var objOption11 = document.createElement('option') ;  
								var objOption12 = document.createElement('option') ;
								   	objOption11.text="Mandatory"; 
								   	objOption11.value="Mandatory";
								   	el5.options.add(objOption11)
								   	objOption12.text="Optional"; 
								   	objOption12.value="Optional";
								   	el5.options.add(objOption12)
								   	el5.style.display='none';
								   	cell5.appendChild(el5);
								   
							// create a new cell   --6 //text field validation 
								var cell6 = row.insertCell(6);
								var el6 = document.createElement('SELECT') ;
								   	el6.name = 'disDir' + <%=i%>;
								   	el6.id = 'disDir' + <%=i%>;
								   	el6.className	=	"input_field_mdropdown validate[required]";
								var objOption = document.createElement('option') ;  
								   	objOption.text="Select"; 
								   	objOption.value="";
								   	el6.options.add(objOption) 
								var objOption21 = document.createElement('option') ;  
								var objOption22 = document.createElement('option') ;
								   	objOption21.text="Horizantal"; 
								   	objOption21.value="Horizantal";
								   	el6.options.add(objOption21)
								   	objOption22.text="Vertical"; 
								   	objOption22.value="Vertical";
								   	el6.options.add(objOption22)
								   	el6.style.display='none';
									el6.onchange=function(){selectDirection(<%=i%>,this.value)};
								   	cell6.appendChild(el6);
									
							// create a new cell   --7 //text filed size  
								var cell7 = row.insertCell(7);
								var el7 = document.createElement('input');
								  	el7.type = 'text';
								  	el7.name = 'row' + <%=i%>;
								  	el7.id = 'row' + <%=i%>;
								  	el7.size = '5';
								  	el7.className	=	"input_field_small validate[required]"; 
								  	el7.style.display='none';
								  	cell7.appendChild(el7);
								
							// create a new cell   --8 //text filed size  
								var cell8 = row.insertCell(8);
								var el8 = document.createElement('input');
								  	el8.type = 'text';
								  	el8.name = 'column' + <%=i%>;
								  	el8.id = 'column' + <%=i%>;
								  	el8.size = '5';
								  	el8.className	=	"input_field_small validate[required]"; 
								  	el8.style.display='none';
								  	cell8.appendChild(el8);								
									
							// create a new cell   --9 //Delete Button
								var cell9 = row.insertCell(9);
								var el9 = document.createElement('img');
									//el9.type = 'image';
									el9.name = 'bdel' + <%=i%>;
									el9.id = 'bdel' + <%=i%>;
									el9.src="images/delete.png";
									el9.onclick = function(){deleteRecordFromBedTable(<%=i%>)};
									cell9.appendChild(el9);
									
							// create a new cell   --10 //Add Row Button
								var cell10 = row.insertCell(10);
								var e10 = document.createElement('input');
								  	e10.type = 'button';
								  	e10.name = 'addRow' + <%=i%>;
								  	e10.id = 'addRow' + <%=i%>;
									e10.value='Add Row'
									e10.onclick = function(){addRecordToBedTable(<%=i%>)};
								  	cell10.appendChild(e10);
									
									distressFieldsAddRow(<%=i%>);//automatic display corresponding text field type
									
								switch('<%=bean.getTextType()%>'){
										case "Label":
											el2.value='<%=bean.getTextFieldName()%>'//TextFieldName
											if("Horizantal" ==  '<%=bean.getDirection()%>'){
												objOption21.selected=true//display direction
												el7.value='<%=bean.getRowCount()%>'//row count
												el8.value='<%=bean.getColumnCount()%>'//column count
												selectDirection(<%=i%> ,document.getElementById("disDir"+iteration).value);
											}else{
												objOption22.selected=true
											}
											break;
										case "Text":
											el2.value='<%=bean.getTextFieldName()%>'
											el4.value='<%=bean.getTextSize()%>'//text size
											if("Mandatory" ==  '<%=bean.getTextOption()%>'){//mandatory/optional
												objOption11.selected=true
											}else{
												objOption12.selected=true
											}
											break;
										case "TextArea":
											el2.value='<%=bean.getTextFieldName()%>'
											el4.value='<%=bean.getTextSize()%>'
											if("Mandatory" ==  '<%=bean.getTextOption()%>'){//mandatory or optional
												objOption11.selected=true
											}else{
												objOption12.selected=true
											}
											break;
										case "CheckBox":
											el2.value='<%=bean.getTextFieldName()%>'
											el3.value='<%=bean.getTextFieldValue()%>'
											if("Mandatory" ==  '<%=bean.getTextOption()%>'){
												objOption11.selected=true
											}else{
												objOption12.selected=true
											}
											break;
										case "Radio":
											el2.value='<%=bean.getTextFieldName()%>'
											el3.value='<%=bean.getTextFieldValue()%>'
											if("Mandatory" ==  '<%=bean.getTextOption()%>'){
												objOption11.selected=true
											}else{
												objOption12.selected=true
											}
											break;
										case "Dropdown":
											el2.value='<%=bean.getTextFieldName()%>'
											el3.value='<%=bean.getTextFieldValue()%>'
											if("Mandatory" ==  '<%=bean.getTextOption()%>'){
												objOption11.selected=true
											}else{
												objOption12.selected=true
											}
											break;
										case "ListBox":
											el2.value='<%=bean.getTextFieldName()%>'
											el3.value='<%=bean.getTextFieldValue()%>'
											if("Mandatory" ==  '<%=bean.getTextOption()%>'){
												objOption11.selected=true
											}else{
												objOption12.selected=true
											}
											break;
										case "Date":
											el2.value='<%=bean.getTextFieldName()%>'
											if("Mandatory" ==  '<%=bean.getTextOption()%>'){//mandatory/optional
												objOption11.selected=true
											}else{
												objOption12.selected=true
											}
											break;
										case "Time":
											el2.value='<%=bean.getTextFieldName()%>'
											if("Mandatory" ==  '<%=bean.getTextOption()%>'){//mandatory/optional
												objOption11.selected=true
											}else{
												objOption12.selected=true
											}
											break;
										case "DateTime":
											el2.value='<%=bean.getTextFieldName()%>'
											if("Mandatory" ==  '<%=bean.getTextOption()%>'){//mandatory/optional
												objOption11.selected=true
											}else{
												objOption12.selected=true
											}
											break;
									}
									document.getElementById("tbllength").value	=	'<%=i%>';
					<%	}
					}
				}%>
			}
			
			
			
			
			function addRowToTemplateTable()	{
				var mlastRow=document.getElementById('temptblSample').rows.length-1;
				if(mlastRow < 100){
				// set the textbox as readonly ...
								var tbl = document.getElementById('temptblSample');
								var lastRow = tbl.rows.length;
								// if there's no header row in the table, then iteration = lastRow + 1
								var iteration = lastRow;
								var row = tbl.insertRow(lastRow);
								  
								// create a new cell  --0 or Index
								var cell0 = row.insertCell(0);
								var el0 = document.createElement('input');
								  	el0.type = 'text';
								  	el0.name = 'checkbox1' + iteration;
								  	el0.id = 'checkbox1' + iteration;
								  	el0.value = iteration;
								  	el0.size = 1;
								  	el0.readOnly=true;
								  	cell0.appendChild(el0);
								
								// create a new cell   --1 type of text field
								var cell1 = row.insertCell(1);
								var el1 = document.createElement('SELECT') ;
								   	el1.name = 'textType' + iteration;
								   	el1.id = 'textType' + iteration;
								   	el1.className	=	"input_field_medium validate[required]";
								var objOption = document.createElement('option') ;  
								   	objOption.text="Select"; 
								   	objOption.value="";
								   	el1.options.add(objOption) 
								var objOption1 = document.createElement('option') ;  
								var objOption2 = document.createElement('option') ;
								var objOption3 = document.createElement('option') ;
								var objOption4 = document.createElement('option') ;
								var objOption5 = document.createElement('option') ;
								var objOption6 = document.createElement('option') ;
								var objOption7 = document.createElement('option') ;
								var objOption8 = document.createElement('option') ;
								var objOption9 = document.createElement('option') ;
								var objOption10 = document.createElement('option') ;
								   	objOption2.text="Label"; 
								   	objOption2.value="Label";
								   	el1.options.add(objOption2)   
								   	objOption1.text="Text"; 
								   	objOption1.value="Text";
								   	el1.options.add(objOption1)
								   	objOption3.text="TextArea"; 
								   	objOption3.value="TextArea";
								   	el1.options.add(objOption3)
								   	objOption4.text="CheckBox"; 
								   	objOption4.value="CheckBox";
								   	el1.options.add(objOption4)
								   	objOption5.text="Radio"; 
								   	objOption5.value="Radio";
								   	el1.options.add(objOption5)
								   	objOption6.text="Dropdown"; 
								   	objOption6.value="Dropdown";
								   	el1.options.add(objOption6)
								   	objOption7.text="ListBox"; 
								   	objOption7.value="ListBox";
								   	el1.options.add(objOption7)
									objOption8.text="Date"; 
								   	objOption8.value="Date";
								   	el1.options.add(objOption8)
									objOption9.text="Time"; 
								   	objOption9.value="Time";
								   	el1.options.add(objOption9)
									objOption10.text="DateTime"; 
								   	objOption10.value="DateTime";
								   	el1.options.add(objOption10)
								   	el1.onchange=function(){distressFieldsAddRow(iteration)};
								   	cell1.appendChild(el1);
						
								// create a new cell   --2 text field name
								var cell2 = row.insertCell(2);
								var el2 = document.createElement('input');
								  	el2.type = 'text';
								  	el2.name = 'name' + iteration;
								  	el2.id = 'name' + iteration;
								  	el2.size = '30';
								  	el2.className	=	"input_field_medium validate[required]"; 
								  	el2.style.display='none';
								  	cell2.appendChild(el2);
								  
								// create a new cell   --3 text field value
								var cell3 = row.insertCell(3);
								var el3 = document.createElement('input');
								   	el3.name = 'field' + iteration;
								   	el3.id = 'field' + iteration;
								  // el2.size = 50;
								   	el3.className	=	"input_field_large validate[required]";  
								   	el3.style.display='none';
								   	el3.type = '';
								   	cell3.appendChild(el3);
								 
								// create a new cell   --4 //text filed size  
								var cell4 = row.insertCell(4);
								var el4 = document.createElement('input');
								  	el4.type = 'text';
								  	el4.name = 'size' + iteration;
								  	el4.id = 'size' + iteration;
								  	el4.size = '5';
								  	el4.className	=	"input_field_small validate[required]"; 
								  	el4.style.display='none';
								  	cell4.appendChild(el4);
								  
								// create a new cell   --5 //text field validation 
								var cell5 = row.insertCell(5);
								var el5 = document.createElement('SELECT') ;
								   	el5.name = 'opt' + iteration;
								   	el5.id = 'opt' + iteration;
								   	el5.className	=	"input_field_mdropdown validate[required]";
								var objOption = document.createElement('option') ;  
								   	objOption.text="Select"; 
								   	objOption.value="";
								   	el5.options.add(objOption) 
								var objOption1 = document.createElement('option') ;  
								var objOption2 = document.createElement('option') ;
								   	objOption1.text="Mandatory"; 
								   	objOption1.value="Mandatory";
								   	el5.options.add(objOption1)
								   	objOption2.text="Optional"; 
								   	objOption2.value="Optional";
								   	el5.options.add(objOption2)
								   	el5.style.display='none';
								   	cell5.appendChild(el5);
								   
								// create a new cell   --6 //text field validation 
								var cell6 = row.insertCell(6);
								var el6 = document.createElement('SELECT') ;
								   	el6.name = 'disDir' + iteration;
								   	el6.id = 'disDir' + iteration;
								   	el6.className	=	"input_field_mdropdown validate[required]";
								var objOption = document.createElement('option') ;  
								   	objOption.text="Select"; 
								   	objOption.value="";
								   	el6.options.add(objOption) 
								var objOption1 = document.createElement('option') ;  
								var objOption2 = document.createElement('option') ;
								   	objOption1.text="Horizantal"; 
								   	objOption1.value="Horizantal";
								   	el6.options.add(objOption1)
								   	objOption2.text="Vertical"; 
								   	objOption2.value="Vertical";
								   	el6.options.add(objOption2)
								   	el6.style.display='none';
									el6.onchange=function(){selectDirection(iteration,this.value)};
								   	cell6.appendChild(el6);
									
								// create a new cell   --7 //text filed size  
								var cell7 = row.insertCell(7);
								var el7 = document.createElement('input');
								  	el7.type = 'text';
								  	el7.name = 'row' + iteration;
								  	el7.id = 'row' + iteration;
								  	el7.size = '5';
								  	el7.className	=	"input_field_small validate[required]"; 
								  	el7.style.display='none';
								  	cell7.appendChild(el7);
								
								// create a new cell   --8 //text filed size  
								var cell8 = row.insertCell(8);
								var el8 = document.createElement('input');
								  	el8.type = 'text';
								  	el8.name = 'column' + iteration;
								  	el8.id = 'column' + iteration;
								  	el8.size = '5';
								  	el8.className	=	"input_field_small validate[required]"; 
								  	el8.style.display='none';
								  	cell8.appendChild(el8);								
									
								// create a new cell   --9 //Delete Button
									var cell9 = row.insertCell(9);
									var el9 = document.createElement('img');
									//el9.type = 'image';
									el9.name = 'bdel' + iteration;
									el9.id = 'bdel' + iteration;
									el9.src="images/delete.png";
									el9.onclick = function(){deleteRecordFromBedTable(iteration)};
									cell9.appendChild(el9);
									
								// create a new cell   --10 //Add Row Button
								var cell10 = row.insertCell(10);
								var e10 = document.createElement('input');
								  	e10.type = 'button';
								  	e10.name = 'addRow' + iteration;
								  	e10.id = 'addRow' + iteration;
									e10.value='Add Row'
									e10.onclick = function(){addRecordToBedTable(iteration)};
								  	cell10.appendChild(e10);
									
								   document.insertForm.tbllength.value=lastRow;
				}else{
					alert("cannot allow more than 50 rows..");
				}
			}
			
			function addRowAbove(lastRow){
				var tbl = document.getElementById('temptblSample');
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow); 
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var el0 = document.createElement('input');
					el0.type = 'text';
					el0.name = 'checkbox1' + iteration;
					el0.id = 'checkbox1' + iteration;
					el0.value = iteration;
					el0.size = 1;
					el0.readOnly=true;
					cell0.appendChild(el0);
				
				// create a new cell   --1 type of text field
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('SELECT') ;
					el1.name = 'textType' + iteration;
					el1.id = 'textType' + iteration;
					el1.className	=	"input_field_medium validate[required]";
				var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el1.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				var objOption2 = document.createElement('option') ;
				var objOption3 = document.createElement('option') ;
				var objOption4 = document.createElement('option') ;
				var objOption5 = document.createElement('option') ;
				var objOption6 = document.createElement('option') ;
				var objOption7 = document.createElement('option') ;
				var objOption8 = document.createElement('option') ;
				var objOption9 = document.createElement('option') ;
				var objOption10 = document.createElement('option') ;
					objOption2.text="Label"; 
					objOption2.value="Label";
					el1.options.add(objOption2)   
					objOption1.text="Text"; 
					objOption1.value="Text";
					el1.options.add(objOption1)
					objOption3.text="TextArea"; 
					objOption3.value="TextArea";
					el1.options.add(objOption3)
					objOption4.text="CheckBox"; 
					objOption4.value="CheckBox";
					el1.options.add(objOption4)
					objOption5.text="Radio"; 
					objOption5.value="Radio";
					el1.options.add(objOption5)
					objOption6.text="Dropdown"; 
					objOption6.value="Dropdown";
					el1.options.add(objOption6)
					objOption7.text="ListBox"; 
					objOption7.value="ListBox";
					el1.options.add(objOption7)
					objOption8.text="Date"; 
					objOption8.value="Date";
					el1.options.add(objOption8)
					objOption9.text="Time"; 
					objOption9.value="Time";
					el1.options.add(objOption9)
					objOption10.text="DateTime"; 
					objOption10.value="DateTime";
					el1.options.add(objOption10)
					el1.onchange=function(){distressFieldsAddRow(iteration)};
					cell1.appendChild(el1);
		
				// create a new cell   --2 text field name
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'name' + iteration;
					el2.id = 'name' + iteration;
					el2.size = '30';
					el2.className	=	"input_field_medium validate[required]"; 
					el2.style.display='none';
					cell2.appendChild(el2);
				  
				// create a new cell   --3 text field value
				var cell3 = row.insertCell(3);
				var el3 = document.createElement('input');
					el3.name = 'field' + iteration;
					el3.id = 'field' + iteration;
				  // el2.size = 50;
					el3.className	=	"input_field_large validate[required]";  
					el3.style.display='none';
					el3.type = '';
					cell3.appendChild(el3);
				 
				// create a new cell   --4 //text filed size  
				var cell4 = row.insertCell(4);
				var el4 = document.createElement('input');
					el4.type = 'text';
					el4.name = 'size' + iteration;
					el4.id = 'size' + iteration;
					el4.size = '5';
					el4.className	=	"input_field_small validate[required]"; 
					el4.style.display='none';
					cell4.appendChild(el4);
				  
				// create a new cell   --5 //text field validation 
				var cell5 = row.insertCell(5);
				var el5 = document.createElement('SELECT') ;
					el5.name = 'opt' + iteration;
					el5.id = 'opt' + iteration;
					el5.className	=	"input_field_small validate[required]";
				var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				var objOption2 = document.createElement('option') ;
					objOption1.text="Mandatory"; 
					objOption1.value="Mandatory";
					el5.options.add(objOption1)
					objOption2.text="Optional"; 
					objOption2.value="Optional";
					el5.options.add(objOption2)
					el5.style.display='none';
					cell5.appendChild(el5);
				   
				// create a new cell   --6 //text field validation 
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('SELECT') ;
					el6.name = 'disDir' + iteration;
					el6.id = 'disDir' + iteration;
					el6.className	=	"input_field_small validate[required]";
				var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el6.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				var objOption2 = document.createElement('option') ;
					objOption1.text="Horizantal"; 
					objOption1.value="Horizantal";
					el6.options.add(objOption1)
					objOption2.text="Vertical"; 
					objOption2.value="Vertical";
					el6.options.add(objOption2)
					el6.style.display='none';
					el6.onchange=function(){selectDirection(iteration,this.value)};
					cell6.appendChild(el6);
					
				// create a new cell   --7 //text filed size  
				var cell7 = row.insertCell(7);
				var el7 = document.createElement('input');
					el7.type = 'text';
					el7.name = 'row' + iteration;
					el7.id = 'row' + iteration;
					el7.size = '5';
					el7.className	=	"input_field_small validate[required]"; 
					el7.style.display='none';
					cell7.appendChild(el7);
				
				// create a new cell   --8 //text filed size  
				var cell8 = row.insertCell(8);
				var el8 = document.createElement('input');
					el8.type = 'text';
					el8.name = 'column' + iteration;
					el8.id = 'column' + iteration;
					el8.size = '5';
					el8.className	=	"input_field_small validate[required]"; 
					el8.style.display='none';
					cell8.appendChild(el8);								
					
				// create a new cell   --9 //Delete Button
					var cell9 = row.insertCell(9);
					var el9 = document.createElement('img');
					//el9.type = 'image';
					el9.name = 'bdel' + iteration;
					el9.id = 'bdel' + iteration;
					el9.src="images/delete.png";
					el9.onclick = function(){deleteRecordFromBedTable(iteration)};
					cell9.appendChild(el9);
					
				// create a new cell   --10 //Add Row Button
				var cell10 = row.insertCell(10);
				var e10 = document.createElement('input');
					e10.type = 'button';
					e10.name = 'addRow' + iteration;
					e10.id = 'addRow' + iteration;
					e10.value='Add Row'
					e10.onclick = function(){addRecordToBedTable(iteration)};
					cell10.appendChild(e10);
			}
			
var deletedRows = [];
function deleteRecordFromBedTable(event) {
    var index = event;
    document.getElementById('bdel' + index).onclick = "";
    // Show confirmation dialog
    $('<div></div>').appendTo('body')
        .html('<div><h6><br> Do you want to Delete?</h6></div>')
        .dialog({
            modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
            width: 'auto', resizable: false,
            buttons: {
                No: function () {
                    $(this).dialog("close");
                    document.getElementById('bdel' + index).onclick = function(){ deleteRecordFromBedTable(index) };
                },
                Yes: function () {
                    var tbl = document.getElementById('temptblSample');
                    var length = tbl.rows.length;
                    document.getElementById("temptblSample").deleteRow(index);
                    deletedRows.push(index);
                    for (var i = parseInt(index) + 1; i < length; i++) {
                        (function(i) {
                            var j = i - 1;
						document.getElementById('checkbox1'+i).id				=	'checkbox1' + j;
						document.getElementById('checkbox1'+j).name				=	'checkbox1' + j;
						document.getElementById('checkbox1'+j).value			=	 j;
						document.getElementById('textType'+i).id				=	'textType' + j;
						document.getElementById('textType'+j).name				=	'textType' + j;
						document.getElementById('textType'+j).onchange			=	function(){distressFieldsAddRow(j)};
						document.getElementById('name'+i).id					=	'name' +j;
						document.getElementById('name'+j).name					=	'name' + j;
						document.getElementById('field'+i).id					=	'field' +j;
						document.getElementById('field'+j).name					=	'field' + j;
						document.getElementById('size'+i).id					=	'size' +j;
						document.getElementById('size'+j).name					=	'size' + j;
						document.getElementById('opt'+i).id						=	'opt' +j;
						document.getElementById('opt'+j).name					=	'opt' + j;
						document.getElementById('row'+i).id						=	'row' +j;
						document.getElementById('row'+j).name					=	'row' + j;
						document.getElementById('column'+i).id					=	'column' +j;
						document.getElementById('column'+j).name				=	'column' + j;
						document.getElementById('disDir'+i).id					=	'disDir' +j;
						document.getElementById('disDir'+j).name				=	'disDir' + j;
						document.getElementById('disDir'+j).onchange			=	function(){selectDirection(j,this.value)};
						document.getElementById('bdel'+i).id					=	'bdel' +j;
						document.getElementById('bdel'+j).name					=	'bdel' + j;
						document.getElementById('bdel' +j).onclick				=	function(){deleteRecordFromBedTable(j)};
					 })(i);
                    }
                    document.getElementById('tbllength').value = length - 2;

                    // Close dialog
                    $(this).dialog("close");
                }
            }
        });
}
			function resetTable() {
    deletedRows = []; 
}
			function addRecordToBedTable(event) {
				var index= event;
				var tbl 		= 	document.getElementById('temptblSample');
				var length  	= 	tbl.rows.length;
				//alert('asbfdbfds------------'+length);
				//document.getElementById("temptblSample").deleteRow(index);
				//for(var i=parseInt(index);i<length;i++) {
				//console.log('-----index-------'+index);
				for(var i=parseInt(length)-1;i>=parseInt(index);i--) {
					(function(i) {
						var j	=	i+1;
						console.log('old id---i-'+i);
						console.log('new id---j-'+j);
						document.getElementById('checkbox1'+i).id				=	'checkbox1' + j;
						document.getElementById('checkbox1'+j).name				=	'checkbox1' + j;
						document.getElementById('checkbox1'+j).value			=	 j;
						document.getElementById('textType'+i).id				=	'textType' + j;
						document.getElementById('textType'+j).name				=	'textType' + j;
						document.getElementById('textType'+j).onchange			=	function(){distressFieldsAddRow(j)};
						document.getElementById('name'+i).id					=	'name' +j;
						document.getElementById('name'+j).name					=	'name' + j;
						document.getElementById('field'+i).id					=	'field' +j;
						document.getElementById('field'+j).name					=	'field' + j;
						document.getElementById('size'+i).id					=	'size' +j;
						document.getElementById('size'+j).name					=	'size' + j;
						document.getElementById('opt'+i).id						=	'opt' +j;
						document.getElementById('opt'+j).name					=	'opt' + j;
						document.getElementById('disDir'+i).id					=	'disDir' +j;
						document.getElementById('disDir'+j).name				=	'disDir' + j;
						document.getElementById('disDir'+j).onchange			=	function(){selectDirection(j,this.value)};
						document.getElementById('row'+i).id						=	'row' +j;
						document.getElementById('row'+j).name					=	'row' + j;
						document.getElementById('column'+i).id					=	'column' +j;
						document.getElementById('column'+j).name				=	'column' + j;
						document.getElementById('bdel'+i).id					=	'bdel' +j;
						document.getElementById('bdel'+j).name					=	'bdel' + j;
						document.getElementById('addRow'+i).id					=	'addRow' +j;
						document.getElementById('addRow'+j).name				=	'addRow' + j;
						document.getElementById('bdel' +j).onclick				=	function(){deleteRecordFromBedTable(j)};
						document.getElementById('addRow' +j).onclick			=	function(){addRecordToBedTable(j)};
					}(i));
				}
				addRowAbove(event);
				document.getElementById("tbllength").value=	length;
			}
			
			function distressFieldsAddRow(iteration) {
			console.log(iteration+"----"+document.getElementById("textType"+iteration).value);
				if(document.getElementById("textType"+iteration).value=='Text'){
					document.getElementById("field"+iteration).style.display="none";
					document.getElementById("field"+iteration).type="Text";
					document.getElementById("size"+iteration).style.display="table";
					document.getElementById("opt"+iteration).style.display="table";
					document.getElementById("name"+iteration).style.display="table";
					document.getElementById("disDir"+iteration).style.display="none";
				}else if(document.getElementById("textType"+iteration).value=='TextArea'){
					document.getElementById("field"+iteration).style.display="none";
					document.getElementById("field"+iteration).type="TextArea";
					document.getElementById("size"+iteration).style.display="table";
					document.getElementById("opt"+iteration).style.display="table";
					document.getElementById("name"+iteration).style.display="table";
					document.getElementById("disDir"+iteration).style.display="none";
				}else if(document.getElementById("textType"+iteration).value=='CheckBox'){
					document.getElementById("field"+iteration).style.display="table";
					document.getElementById("field"+iteration).type="text";
					document.getElementById("size"+iteration).style.display="none";
					document.getElementById("opt"+iteration).style.display="table";
					document.getElementById("name"+iteration).style.display="table";
					document.getElementById("disDir"+iteration).style.display="none";
				}else if(document.getElementById("textType"+iteration).value=='Label'){
					document.getElementById("field"+iteration).style.display="none";
					document.getElementById("field"+iteration).type="label";
					document.getElementById("size"+iteration).style.display="none";
					document.getElementById("opt"+iteration).style.display="none";
					document.getElementById("name"+iteration).style.display="table";
					document.getElementById("disDir"+iteration).style.display="table";
				}else if(document.getElementById("textType"+iteration).value=='Radio'){
					document.getElementById("field"+iteration).style.display="table";
					document.getElementById("field"+iteration).type="text";
					document.getElementById("size"+iteration).style.display="none";
					document.getElementById("opt"+iteration).style.display="table";
					document.getElementById("name"+iteration).style.display="table";
					document.getElementById("disDir"+iteration).style.display="none";
				}else if(document.getElementById("textType"+iteration).value=='Dropdown'){
					document.getElementById("field"+iteration).style.display="table";
					document.getElementById("field"+iteration).type="text";
					document.getElementById("size"+iteration).style.display="none";
					document.getElementById("opt"+iteration).style.display="table";
					document.getElementById("name"+iteration).style.display="table";
					document.getElementById("disDir"+iteration).style.display="none";
				}
				else if(document.getElementById("textType"+iteration).value=='ListBox'){
					document.getElementById("field"+iteration).style.display="table";
					document.getElementById("field"+iteration).type="text";
					document.getElementById("size"+iteration).style.display="none";
					document.getElementById("opt"+iteration).style.display="table";
					document.getElementById("name"+iteration).style.display="table";
					document.getElementById("disDir"+iteration).style.display="none";
				}
				else if(document.getElementById("textType"+iteration).value=='Date' || document.getElementById("textType"+iteration).value=='Time' || document.getElementById("textType"+iteration).value=='DateTime'){
					document.getElementById("field"+iteration).style.display="none";
					document.getElementById("field"+iteration).type="Date";
					document.getElementById("size"+iteration).style.display="none";
					document.getElementById("opt"+iteration).style.display="table";
					document.getElementById("name"+iteration).style.display="table";
					document.getElementById("disDir"+iteration).style.display="none";
				}
				else{
					document.getElementById("field"+iteration).style.display="none";
					document.getElementById("field"+iteration).value="";
					document.getElementById("size"+iteration).style.display="none";
					document.getElementById("size"+iteration).value="";
					document.getElementById("opt"+iteration).style.display="none";
					document.getElementById("opt"+iteration).value="";
					document.getElementById("name"+iteration).style.display="none";
					document.getElementById("name"+iteration).value="";				
					document.getElementById("disDir"+iteration).style.display="none";
					document.getElementById("disDir"+iteration).value="";
				}
			}
			
			function selectDirection(iteration ,value){
				if(value	==	"Vertical"){
					document.getElementById("row"+iteration).style.display="none";
					document.getElementById("column"+iteration).style.display="none";
				}else if(value	==	"Horizantal"){
					document.getElementById("row"+iteration).style.display="table";
					document.getElementById("column"+iteration).style.display="table";
				}
			}
			function refresh(){
				window.location.reload();
			    return false;
			}
		</script>
	</head>
	
	<body onload="enableFieldsT()">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Clinical Template Creations</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="updateTemplateAction.do" method="post">
					<input type="hidden" name="dispatch"  id ="dispatch"/>  
					<table width="100%">
						<tr>
							<td width="50%" align="right">Template  Description <span class="mandatory">*</span></td>
							<td><input type="text" id="templateDesc" name="templateDesc" class="input_field_mdropdown validate[required]" /></td>
						<tr>
						<tr>
							<td width="50%" align="right">Speciality</td>							
							<td align="left">
								<select id="deptId" name="deptId" >
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getDepartmentListByCondition();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();%>
													<option value="<%=id%>"><%=desc%></option>
					<%						}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							<td align="right"></td>
							<td align="left"></td>
						</tr>
						<tr>
							<td width="50%" align="right">Template Type<span class="mandatory">*</span></td>							
							<td align="left">
								<select id="templateType" name="templateType" class="validate[required]">
									<option value="">Select</option>
									<option value="physician">Doctor Notes</option>
									<option value="nurse">Nursing Notes</option>
									<!--<option value="nursingNoteTwo">Nursing Note 2</option>-->
									<option value="serviceNote">Service Notes</option>
								</select>
							</td>
							<td align="right"></td>
							<td align="left"></td>
						</tr>
<!-- 						<tr>
							<td width="50%" align="right">Display Type<span class="mandatory">*</span></td>							
							<td align="left">
								<select id="displayType" name="displayType" class="validate[required]">
									<option value="">Select</option>
									<option value="horizantal">Horizantal</option>
									<option value="vertical">Vertical</option>
								</select>
							</td>
							<td align="right"></td>
							<td align="left"></td>
						</tr> -->
						<tr>
							<td width="50%" align="right">Employee Type<span class="mandatory">*</span></td>							
							<td align="left">
								<select id="empTypeId" name="empTypeId" multiple="multiple" style="width:200px" class="validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getEmpTypeList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(empList.contains(id)){%>
													<option value="<%=id%>" selected="selected"> <%=desc%></option>
												<%}else{%>
													<option value="<%=id%>"><%=desc%></option>
												<%}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
							<td align="right"></td>
							<td align="left"></td>
						</tr>	
					</table>
					<table width="100%"  id="templatedetails" style="display:none">
						<tr align="center">
							<td colspan="11" align="left"><fieldset class="step"><legend>Template</legend></fieldset></td>
						</tr>
						<tr>
							<td>
								<table border="0" width="100%" id="temptblSample">
									<tr  class="hder">
										<td width="10">S.No</td>
										<td width="100">Type Of Text<span class="mandatory">*</span></td>
										<td width="80">Text Field Name<span class="mandatory">*</span></td>
										<td width="100">Text Field value<span class="mandatory">*</span></td>
										<td width="30">Size<span class="mandatory">*</span></td>
										<td width="50">Mandatory/Optional<span class="mandatory">*</span></td>
										<td width="30">DisplayType<span class="mandatory">*</span></td>
										<td width="30">Row Count<span class="mandatory">*</span></td>
										<td width="30">Column Count<span class="mandatory">*</span></td>
										<td width="30">Delete</td>
										<td width="30">Add Row</td>
									</tr>
								</table>
							</td>
						</tr>
						<input type="hidden" name="tbllength" id="tbllength" value=""/> 
						<tr>
							<td>
								<table width="100%" id="addRow">
									<tr>
										<td align="right" colspan="5"><input name="btnAdd2" type="button" id="btnAdd" onclick="addRowToTemplateTable();" value="Add Row" /></td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
					<table width="100%">
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
								<input name="save" type="submit" id="save" value="Update" onclick="set('updateTemplate');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="refresh();"/>
						</tr>
					</table>
				</form>
			</div>
	    </div>
	</body>
</html>