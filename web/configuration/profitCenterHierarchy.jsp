<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterProfitCenterHierarchyTbl" %>
<%@page import="java.text.SimpleDateFormat"%>
<%	
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft				=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterProfitCenterHierarchyTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory() {
				var value			=	document.getElementById('profitCenterHierarchyCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Profit Center Hierarchy Code&id='+value+'&tbl=master_profit_center_hierarchy_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterProfitCenterHierarchyTbl) request.getAttribute("formBean");
					if(form.getProfitCenterHierarchyCode() != null) { %>
						document.getElementById("profitCenterHierarchyCode").value		=	'<%=form.getProfitCenterHierarchyCode()%>';
		<%			} if(form.getProfitCenterHierarchyDesc() != null) { %>	
						document.getElementById("profitCenterHierarchyDesc").value		=	'<%=form.getProfitCenterHierarchyDesc()%>';
		<%			} if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("update")) {	%>	
							document.getElementById("profitCenterHierarchyCode").readOnly	= 	true;
							document.getElementById("profitCenterHierarchyId").value	= 	'<%=form.getProfitCenterHierarchyId()%>';
		<%				}
					}
					%>
		<%          if(form.getGeneratedDate()!= null) { %>
			            document.getElementById("genDate").value		=	'<%=sdf.format(form.getGeneratedDate())%>';
			      <%  }else{ %>
	                     document.getElementById("genDate").value='';
	 <%	}          if(form.getGeneratedTime() != null) { %>
			            document.getElementById("genTime").value		=	'<%=sdft.format(form.getGeneratedTime())%>';
			      <%  }else{ %>
	                     document.getElementById("genTime").value='';
	 <%	}         if(form.getGeneratedBy()!=null && !form.getGeneratedBy().equals("")){ %>
			             document.getElementById("genBy").value=	'<%=form.getGeneratedBy()%>';
	 <%	} 
} %>
                }
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Profit Center Hierarchy', 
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
					<h3>Profit Center Hierarchy </h3>    
				</div>
				<form id="saveForm" name="saveForm" action="profitCenterHierarchyAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Profit Center Hierarchy Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="profitCenterHierarchyCode" name="profitCenterHierarchyCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Profit Center Hierarchy Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="profitCenterHierarchyDesc" name="profitCenterHierarchyDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('updateProfitCenterHierarchy')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('saveProfitCenterHierarchy');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="profitCenterHierarchyId" name="profitCenterHierarchyId" />
								<input type="hidden" id="genDate"  name="genDate" value=""/>
								<input type="hidden" id="genTime"  name="genTime" value=""/>
								<input type="hidden" id="genBy"  name="genBy" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>