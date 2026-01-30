<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterPatientSourceTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterPatientSourceTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
			
			function viewHistory() {
				var value=document.getElementById('patientSourceId').value;
				var value2=document.getElementById('patientSourceCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Patient Source Code&id='+value+'&id2='+value2+'&tableName=master_patient_source_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterPatientSourceTbl) request.getAttribute("formBean");
				} if(form.getPatientSourceCode() != null) { %>
					$("#patientSourceCode").val('<%=form.getPatientSourceCode()%>');
		<%		} if(form.getPatientSourceDesc() != null) { %>	
					$("#patientSourceDesc").val('<%=form.getPatientSourceDesc()%>');
		<%		} if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {	%>	
						document.getElementById("patientSourceCode").readOnly	= 	true;
						$("#patientSourceId").val('<%=form.getPatientSourceId()%>');
		<%			}
				} %>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Patient Source', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
			});
			
							function Validate(event) {
                                var regex = new RegExp("[a-z 0-9 A-Z]");
                                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                                if (!regex.test(key)) {
                                        event.preventDefault();
                                        return false;
                                }
                        }
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Patient Source</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="savePatientSourceAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Patient Source Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="patientSourceCode" name="patientSourceCode" style="text-transform:uppercase" onkeypress="return Validate(event)"; class="input_field_medium validate[required]" maxlength="10"/></td>
						</tr>
						<tr>
							<td align="right">Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="patientSourceDesc" name="patientSourceDesc" style="text-transform:uppercase" onkeypress="return Validate(event)"; class="input_field_medium validate[required]" maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="patientSourceId" name="patientSourceId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>