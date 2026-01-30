<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterAccountAssignmentTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterAccountAssignmentTbl" scope="page" />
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
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;
			}
			
			function viewHistory() {
				var value	=	document.getElementById('accountAssignmentCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Account Assignment Code&id='+value+'&tbl=master_account_assignment_tbl','127','width=500,height=300')
				targetWin.focus();
			}
				 

			function loadValues(){
		<%		if(request.getAttribute("aaBean")!=null) {
					bean	=	(MasterAccountAssignmentTbl)request.getAttribute("aaBean");%>
					$("#accountAssignmentCode").val('<%=bean.getAccountAssignmentCode()%>');
					document.getElementById('accountAssignmentCode').readOnly=true;
					$("#accountAssignmentDesc").val('<%=bean.getAccountAssignmentDesc()%>');
					$("#accountAssignmentId").val('<%=bean.getAccountAssignmentId()%>');
		<%	    if(bean.getGeneratedDate() != null && !bean.getGeneratedDate().equals("")) { %>
		            document.getElementById("genDate").value		=	'<%=sdf.format(bean.getGeneratedDate())%>';
        <%	}   if(bean.getGeneratedTime() != null && !bean.getGeneratedTime().equals("")) { %>
		            document.getElementById("genTime").value		=	'<%=sdft.format(bean.getGeneratedTime())%>';
        <%	}   if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){ %>
		            document.getElementById("genBy").value=	'<%=bean.getGeneratedBy()%>';
        	 <%	} 
				 } %>
			} 
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null) {
					String status =(String)request.getAttribute("status");   %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'ACCOUNT ASSIGNMENT', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<%		} 	%>
				loadValues();
			});
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3> Account Assignment</h3>    
				</div>
				<form id="saveForm" name="saveForm"  action="addAccountAssignment.do" method="post">
					<table width="100%">							
						<tr >
							<td width="50%" align="right">Account Assignment Code <span class="mandatory">*</span></td>
							<td><input type="text" id="accountAssignmentCode" name="accountAssignmentCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"/></td>
						</tr>
						<tr >
							<td align="right">Account Assignment Description <span class="mandatory">*</span></td>
							<td><input type="text" id="accountAssignmentDesc" name="accountAssignmentDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2"> 
	<%							if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
										<input name="reset" type="Button" value="Reset" id="reset" onclick="loadValues();"/>
	<%					     		}
								}else {	  %>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input name="reset" type="reset" value="Reset" id="reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
	<%	 						}  	%>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" id="accassId" name="accassId" />
								<input type="hidden" id="genDate"  name="genDate" value=""/>
								<input type="hidden" id="genTime"  name="genTime" value=""/>
								<input type="hidden" id="genBy"  name="genBy" value=""/>
								<input type="hidden" id="accountAssignmentId" name="accountAssignmentId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>	
				</form>
			</div>
		</div>
	</body>