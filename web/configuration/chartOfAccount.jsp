<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.ChartOfAccountsTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.*"%>
<% Utility util = Utility.getInstance(); %>
<%!@SuppressWarnings("unchecked")%>
<jsp:useBean id="chartOfBean" class="com.cgsl.neura.bean.ChartOfAccountsTbl" scope="page" />
	<head>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.saveForm.dispatch.value	=	target;
			}
			
			function setCOABlocked() {
				if(document.saveForm.chartOfAccountsBlocked.checked) {
					document.saveForm.chartOfAccountsBlocked.value	=	true;
				}else {
					document.saveForm.chartOfAccountsBlocked.value	=	false;
				}
			}
	
			function viewHistory() {
				var value	=	document.getElementById('chartOfAccountsId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Chart Of Accounts Code&id='+value+'&tableName=chart_of_accounts_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			function loadValues(){
			<%	if(request.getAttribute("coaform")!=null) {
					chartOfBean	=	(ChartOfAccountsTbl)request.getAttribute("coaform");%>
					//console.log('<%=chartOfBean.getChartOfAccountsCode()%>');
					$('#chartOfAccountsCode').val('<%=chartOfBean.getChartOfAccountsCode()%>');
					document.getElementById('chartOfAccountsCode').readOnly=true;
					$('#chartOfAccountsDesc').val('<%=chartOfBean.getChartOfAccountsDesc()%>');
					$('#lengthOfGlAccount').val('<%=chartOfBean.getLengthOfGlAccount()%>');
					$("select[name='languageId'] option[value='<%=chartOfBean.getMasterLanguageTbl().getLanguageId()%>']").attr("selected", true);
					$('#chartOfAccountsId').val('<%=chartOfBean.getChartOfAccountsId()%>');
					<%		if(chartOfBean.getChartOfAccountsBlocked()==1){%>
					document.getElementById("chartOfAccountsBlocked").checked=true;
				<% 	} if(chartOfBean.getControllingIntegration() != null){ %>
						$("select[name='controllingIntegration'] option[value='<%=chartOfBean.getControllingIntegration()%>']").attr("selected", true);
		<%			}
				}	%>
			}
			
			$(document).ready(function(){
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null) {
					String chartOfAccountsBlocked =(String)request.getAttribute("status");   %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Chart Of Account', 
						message:  '<%=chartOfAccountsBlocked%>', 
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
					<h3> Chart Of Accounts</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="createCOA.do" method="post">
					<table width="100%">							
						<tr>
							<td width="50%" align="right"> Chart Of Accounts Code <span class="mandatory">*</span></td>
							<td>
								<input type="text" name="chartOfAccountsCode"  id="chartOfAccountsCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"/>
							</td>
						</tr>
						<tr>
							<td align="right"> Chart Of Accounts Description <span class="mandatory">*</span></td>
							<td><input type="text" name="chartOfAccountsDesc" id="chartOfAccountsDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40" /></td>
						</tr>
						<tr>
							<td align="right">Length Of GL Account <span class="mandatory">*</span></td>
							<td><input type="text" name="lengthOfGlAccount" id="lengthOfGlAccount"  class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[2]]" maxlength="2" /></td>
						</tr>
						<tr>
								<td align="right">Controlling Integration</td>
								<td><select id="controllingIntegration" name="controllingIntegration" class="input_field_mdropdown">
		<%						if(chartOfBean.getControllingIntegration()!=null && !chartOfBean.getControllingIntegration().equals("")){
										if(chartOfBean.getControllingIntegration().equals("Manual Testing")) { %>			
											<option value="Manual Testing" selected>Manual Testing</option>
											<option value="Automation">Automation</option>
		<%						}else if(chartOfBean.getControllingIntegration().equals("Automation")) { %>
											<option value="Automation" selected>Automation</option>
											<option value="Manual Testing" >Manual Testing</option>
									<%}}else {	%>
										<option value="select"></option>
										<option value="Manual Testing" selected>Manual Testing</option>
										<option value="Automation">Automation</option>
		<%						}	%>	
								</select></td>
							</tr>
						<tr>
							<td align="right"> Language <span class="mandatory">*</span></td>
							<td><select id="languageId" name="languageId" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
							<% try{
								 Hashtable ht=  (Hashtable) application.getAttribute("languageList");
								 ArrayList listOfIds =(ArrayList)ht.get("Ids");
								 Integer id=0; String desc=""; Integer langID = 0;
								 if(chartOfBean.getMasterLanguageTbl() != null) {
									langID=chartOfBean.getMasterLanguageTbl().getLanguageId(); 
								 }
								 if(listOfIds!=null){
									 for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(langID.equals(id)){	  %>
										  <option value="<%=id%>" selected> <%=desc%></option>
									  <%}else{	  %>
										  <option value="<%=id%>" > <%=desc%></option>
									  <%}
									  } 
									 }
								 }catch(Exception ex){ex.printStackTrace();}	%>  
							</select></td>
						</tr>
						<tr>
							<td align="right">Status [ Blocked ]</td>
							<td><input type="checkbox" name="chartOfAccountsBlocked" id="chartOfAccountsBlocked"/>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2"> 
		<%					if(request.getAttribute("buttonText")!=null) {	
								if(request.getAttribute("buttonText").equals("update")) {   %>
									<input type="button" value="View History" onclick="viewHistory()">
									<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
									<input name="reset" type="button" value="Reset" id="reset" onclick="loadValues();"/>
		<%			     		}
							}else {	%>
								<input name="save" type="submit" id="save" value="Save" onclick="set('save')"/>
								<input name="reset" type="reset" value="Reset" id="reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 					}  	%>
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" name="chartOfAccountsId" id="chartOfAccountsId"/>
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>