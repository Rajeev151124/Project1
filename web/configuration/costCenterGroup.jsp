<%@ page import="com.cgsl.neura.bean.MasterCostCenterGroupTbl" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterCostCenterGroupTbl" scope="page" />
	<head>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
		
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
			
			function viewHistory() {
				var value			=	document.getElementById('costCenterGroupCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Cost Center Group Code&id='+value+'&tbl=master_cost_center_group_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
		      <%	if(request.getAttribute("formBean") != null) {
					   form 	=	(MasterCostCenterGroupTbl) request.getAttribute("formBean");
					if(form.getCostCenterGroupCode() != null) { %>
						$("#costCenterGroupCode").val('<%=form.getCostCenterGroupCode()%>');
		       <%	} if(form.getCostCenterGroupDesc() != null) { %>	
						$("#costCenterGroupDesc").val('<%=form.getCostCenterGroupDesc()%>');
		       <%    }  if(form.getGeneratedBy()!=null && !form.getGeneratedBy().equals("")){ %>
				         document.getElementById("genBy").value=	'<%=form.getGeneratedBy()%>';
		       <%    }else{ %>
	                    document.getElementById("genBy").value='';
			   <%  } %>			
			           document.getElementById("genDate").value		=	'<%=sdf.format(form.getGeneratedDate())%>';
				       document.getElementById("genTime").value		=	'<%=sdft.format(form.getGeneratedTime())%>';		
		       <%	if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("update")) {	%>	
							document.getElementById("costCenterGroupCode").readOnly	= 	true;
							$("#costCenterGroupId").val('<%=form.getCostCenterGroupId()%>');
	           <%		}
					}	
				}	%>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Cost Center Group', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>
				loadValues();
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Cost Center Group </h3>    
				</div>
				<form id="saveForm" name="saveForm" action="costCenterGroupAction.do" method="post">	
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Cost Center Group Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="costCenterGroupCode" name="costCenterGroupCode" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Cost Center Group Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="costCenterGroupDesc" name="costCenterGroupDesc" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input type="submit" id="update" name="update" value="Update" onclick="set('updateCostCenterGroup')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('saveCostCenterGroup');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="costCenterGroupId" name="costCenterGroupId" />
								 <input type="hidden" name="genBy" id="genBy"/>
								<input type="hidden" name="genDate" id="genDate"/>
								<input type="hidden" name="genTime" id="genTime"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>