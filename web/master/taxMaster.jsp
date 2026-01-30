<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterTaxTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterTaxTbl" scope="page"/>
	<head>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value	=	target;
			}			
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory() {
				var value	=	document.getElementById('taxId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Tax ID&id='+value+'&tbl=master_tax_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			$(function() {
				$('#taxFromDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true
				});
				$('#taxToDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true
				});
			});

			function loadValues() { 
		<%		SimpleDateFormat sdf= 	new SimpleDateFormat("dd/MM/yyyy");
				if(request.getAttribute("formBean")!= null) {
					form 			=	(MasterTaxTbl)request.getAttribute("formBean"); %>
					document.getElementById("taxId").value				=	'<%=form.getTaxId()%>';
					document.getElementById("taxName").value			=	'<%=form.getTaxName()%>';
					document.getElementById("taxRate").value			=	'<%=form.getTaxRate()%>';
					document.getElementById("taxExemptionLimit").value	=	'<%=form.getTaxExemptionLimit()%>';
					$("select[name='serviceEntity'] option[value='<%=form.getMasterServiceEntityTbl().getServiceEntityId()%>']").attr("selected", true);
					document.getElementById("taxFromDate").value		=	'<%=sdf.format(form.getFromDate())%>';
					document.getElementById("taxToDate").value			=	'<%=sdf.format(form.getToDate())%>';
		<%		}	%>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Tax Master', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}  %>
				loadValues();
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Tax Master</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="taxMasterAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="40%" align="right">Tax Name <span class="mandatory">*</span></td>
							<td><input type="text" id="taxName" name="taxName" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]"/></td>
						</tr>
						<tr>
							<td align="right">Rate of Tax <span class="mandatory">*</span></td>
							<td><input type="text" name="taxRate" id="taxRate" class="input_field_medium validate[required,custom[number]]"/></td>
						</tr>
						<tr>
							<td align="right">Exemption Limit <span class="mandatory">*</span></td>
							<td><input type="text" name="taxExemptionLimit" id="taxExemptionLimit" class="input_field_medium validate[required,custom[onlyNumbers]]"/> (For TDS purpose this exemption limit is useful)</td>
						</tr>
						<tr>
							<td align="right">Service Entity <span class="mandatory">*</span></td>
							<td>
								<select id="serviceEntity" name="serviceEntity" class="input_field_mdropdown validate[required]">
									<option value="" >select</option>
					<% 				try {
										Hashtable ht		=	util.getServiceEntityList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										int serviceEntityId	=	0;
										if(form.getMasterServiceEntityTbl() != null) {
											serviceEntityId	=	form.getMasterServiceEntityTbl().getServiceEntityId(); 
										} 
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(id == serviceEntityId) {    %>
													<option value="<%=id%>" selected> <%=desc%></option>
					<%							} else {   %>
													<option value="<%=id%>" > <%=desc%></option>
					<%					  		}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">From date <span class="mandatory">*</span></td>
							<td><input type="text" name="taxFromDate" id="taxFromDate" class="input_field_medium validate[required,custom[custdate],past[now],maxSize[10]] text-input datepicker" maxlength="10" /></td>
						</tr>
						<tr>
							<td align="right">To date <span class="mandatory">*</span></td>
							<td><input type="text" name="taxToDate" id="taxToDate" class="input_field_medium validate[required,custom[custdate],future[#taxFromDate],maxSize[10]] text-input datepicker" maxlength="10" /></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
					<%		   	if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {   %>
										<input type="button" value="View History" onClick="viewHistory()">
										<input name="update" type="submit" value="Update" id="update" onclick="set('updateTaxMaster');"/>
										<input type="button" value="Reset" name="reset" id="reset" onclick="loadValues();">
					<%				}
								} else {  	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('createTaxMaster');">
									<input type="reset" value="Reset" name="reset" id="reset" onclick="set('reset');$('#saveForm').validationEngine('hideAll');">
					<% 			} 			%>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="taxId" id="taxId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>