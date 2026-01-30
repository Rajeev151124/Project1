<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterServiceMaterialTypeTbl"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterServiceMaterialTypeTbl" scope="page" />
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
				var value	=	document.getElementById('serviceMaterialTypeCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Material Type Code&id='+value+'&tbl=master_service_material_type_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			function loadValues() {
			<%	if(request.getAttribute("materialTypeBean") != null) {
					bean =(MasterServiceMaterialTypeTbl)request.getAttribute("materialTypeBean"); %>
					document.getElementById('serviceMaterialTypeCode').value='<%=bean.getServiceMaterialTypeCode()%>';
			<%		if(bean.getServiceMaterialTypeId() != null && bean.getServiceMaterialTypeId() != 0 && !bean.getServiceMaterialTypeId().equals("")){ %>
						document.getElementById('serviceMaterialTypeCode').readOnly=true;
			<%		}	%>
					document.getElementById('serviceMaterialTypeDesc').value='<%=bean.getServiceMaterialTypeDesc()%>'; 
					document.getElementById('serviceMaterialTypeId').value='<%=bean.getServiceMaterialTypeId()%>';
			<% 	}	%>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%  if(request.getAttribute("status") != null) {
					String statu 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Matetrial Type', 
						message:  '<%=statu%>', 
						timeout:   2000 
					});
			<%	} 	%>
				loadValues();
			});
		
		</script>
	</head>
	<body >
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Material Type</h3>    
				</div>
				<form id="saveForm"name="saveForm" action="materialTypeAction.do" method="post">
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Material Type Code <span class="mandatory">*</span></td>		
							<td align="left"><input type="text" id="serviceMaterialTypeCode" name="serviceMaterialTypeCode" class="input_field_medium validate[required,custom[onlyLetterNumber],ajax[ajaxCodeCheckingCall],minSize[4],maxSize[4]]" maxlength="4"/>
							<input type="hidden" id="serviceMaterialTypeId" maxlength="4" size="20" name="serviceMaterialTypeId" value=""  /></td>		
						</tr>
						<tr>
							<td align="right">Material Type Description <span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="serviceMaterialTypeDesc" name="serviceMaterialTypeDesc" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],ajax[ajaxDescCheckingCall],maxSize[40]]" maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="serviceMaterialTypeId" id="serviceMaterialTypeId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />  
							</th>  
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>