<%@ page import="com.cgsl.neura.bean.MasterInsuranceCompanyTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterInsuranceCompanyTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Insurance Company ::..</title>
	    <script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.saveForm.dispatch.value=target;
			}
			
			function loadValues() {
			<%	  if(request.getAttribute("InsuranceCompanyFormBean") != null) {
					bean =(MasterInsuranceCompanyTbl)request.getAttribute("InsuranceCompanyFormBean"); %>
			<%    	if(bean.getInsuranceCompanyCode()!=null)	{%>
						document.getElementById('insuranceCompanyCode').value='<%=bean.getInsuranceCompanyCode()%>';
						document.getElementById('insuranceCompanyCode').readOnly=true;
			<%		}%>
			<%	  	if(bean.getInsuranceCompanyType()!=null)	{%>
						document.getElementById('insuranceCompanyType').value='<%=bean.getInsuranceCompanyType()%>'; 
			<%		}%>
					document.getElementById('insuranceCompanyId').value='<%=bean.getInsuranceCompanyId()%>';
			<%   }	 %>					
			} 
			
			function viewHistory() {
				var value=document.getElementById('insuranceCompanyCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Insurance Company Code ID&id='+value+'&tbl=master_insurance_company_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("InsuranceCompanyStatus") != null) {
						String status 	=	(String) request.getAttribute("InsuranceCompanyStatus");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'InsuranceCompanyCode', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <%} %>
				loadValues();
			});
			
		</script>
	</head>
	
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Insurance Company Details</h3> 
				</div>
				<form  id="saveForm" name="saveForm" action="insuranceCompanyAction.do" method="post">
					<table width="100%">
						<tr>
							<td width="50%" align="right">Insurance Code <span class="mandatory">*</span></td>
							<td><input type="text" id="insuranceCompanyCode" name="insuranceCompanyCode" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4" /></td>
						<tr>  
							<td align="right" >Insurance Company<span class="mandatory">*</span></td>
							<td ><input type="text" id="insuranceCompanyType" name="insuranceCompanyType" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]"  maxlength="40"/></td>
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
								<input type="hidden" name="insuranceCompanyId" id="insuranceCompanyId"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    	</table>
				</form>
			</div>
		</div>
	</body>
</html>