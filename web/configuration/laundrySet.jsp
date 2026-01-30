
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean. MasterLaundrySetTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterDepartmentTbl"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterLaundrySetTbl" scope="page" />
<% Utility util = Utility.getInstance();%>
	<head>
	    <style>
	       .pointerEvents{
                pointer-events:none !important;
				background:#bcbcbc;
                }	
		</style>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				 var formStatus=$('#saveForm').validationEngine('validate');
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
			
			function viewHistory() {
				var value=document.getElementById('setCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Set Code ID&id='+value+'&tbl=master_set_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
				<%		if(request.getAttribute("formBean") != null) {
							form 	=	( MasterLaundrySetTbl)request.getAttribute("formBean");
						}if(form.getSetId() != null) { %>
							$("#setId").val('<%=form.getSetId()%>');
				<%		}
						if(form.getSetCode() != null) { %>
							$("#setCode").val('<%=form.getSetCode()%>');
				<%		} if(form.getSetDesc() != null) { %>	
							$("#setDesc").val('<%=form.getSetDesc()%>');
				<%		} if(request.getAttribute("buttonText") != null) {	
							if(request.getAttribute("buttonText").equals("update")) {	%>	
								document.getElementById("setCode").readOnly= 	true;
								$("#setId").val('<%=form.getSetId()%>');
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
			            title:    'Set Materials', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
			});
            function checkQuote() {
                    if(event.keyCode == 34) {//double quotes
                    event.keyCode = 0;
                    return false;
                    }
                    if(event.keyCode == 39) {//single quotes
                    event.keyCode = 0;
                    return false;
                    }
					if(event.keyCode == 92) {
                    event.keyCode = 0;
                    return false;
                    }
					if(event.keyCode == 96) {
                    event.keyCode = 0;
                    return false;
                    }
					if(event.keyCode == 124) {
                    event.keyCode = 0;
                    return false;
                    }
					if(event.keyCode == 126) {
                    event.keyCode = 0;
                    return false;
                    }
					if(event.keyCode == 60) {
                    event.keyCode = 0;
                    return false;
                    }
					if(event.keyCode == 62) {
                    event.keyCode = 0;
                    return false;
                    }
                }
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Sets</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveLaundrySetAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="25%" align="right">Set Code<span class="mandatory">*</span></td>
							<td align="left"><input type="hidden" id="setId" name="setId" class="input_field_medium validate[required,custom[onlyNumbers]]" maxlength="20" /><input type="text" id="setCode" name="setCode" style="text-transform: uppercase;" class="input_field_medium validate[required]" onkeypress="return checkQuote();" maxlength="20"/></td>
						</tr>
						<tr>
							<td align="right">Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="setDesc" name="setDesc" style="text-transform: uppercase;" onkeypress="return checkQuote();" class="input_field_medium validate[required]" maxlength="40"/></td>
						</tr>
						
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<%			if(request.getAttribute("buttonText") != null) {	
												if(request.getAttribute("buttonText").equals("update")) {	%>
													<input type="button" value="View History" onclick="viewHistory()">
													<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
													<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
								<%				}
											} else {	%>
												<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('save');" />
												<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
								<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="setId" name="setId" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>