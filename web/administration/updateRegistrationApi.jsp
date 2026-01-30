<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterSchemeTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MultiModePaymentDetailsTbl"%>
<%@ page import="javax.servlet.http.HttpSession"%>
<%@ page import="java.text.DecimalFormat"%>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl"
	scope="page" />
<%
	TokenProcessor tp = TokenProcessor.getInstance();
	Utility util = Utility.getInstance();
	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1 = new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDateTime = new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfDateTime1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
	DecimalFormat df = new DecimalFormat("#0.00");
	Integer loginUserId = 0;
	HttpSession userSession = request.getSession(false);
	if (userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl) userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
	}
	tp.saveToken(request);

	HttpSession session1 = request.getSession(false);
	String userName = session1.getAttribute("LoginUser").toString();
	Hashtable storeHt = null;
%>
<head>
<style>
#apiUrl {
	width: 480px;
}
</style>
<script>
		
			function set(target) {
				document.searchForm.dispatch.value	=	target;	
			}
			
			$(function() {
				$('#fromDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
			});
			
			function clearDate(){
				document.getElementById("fromDate").value = '';
			}
			
			function checkValidation() {
			if (document.getElementById("fromDate").value == "") {
				alert("Please Choose Date Field");
				//document.getElementById('saveOrUpdateApiResponse').disabled = false;
				return false;
			} else{
			return true;
			}
			}		
			
			window.onload = function() {
				document.getElementById('apiUrl').value='https://workflow-api.iitm.ac.in/HMISpatientdetails?token=9IHGxdjfsHiWz5S';
			//	document.getElementById('apiUrl').value='http://199.166.155.53:9999/mock/patientRegistrationAPI';
				
		<%if (request.getAttribute("status") != null) {
				String status = (String) request.getAttribute("status");%>
				alert('<%=status%>');
<%}%>
	}
</script>
</head>
<body>
	<div id="content">
		<div id="wrapper_report">
			<div style="" id="titletxt">
				<h3>Update Registration API</h3>
			</div>
			<form id="searchForm" name="searchForm"
				action="PatientRegistrationDBAction.do" method="post">
				<table>
					<tr>
						<td id="fromDateLbl">Date<span class="mandatory">*</span></td>
						<td id="fromDateTxt"><input type="text" id="fromDate"
							name="fromDate" style="background-color: #ECF6C3;"
							class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" onkeydown="return false" maxlength="10"/></td>
						<td><input type="hidden" name="frDate" id="frDate" /></td>

						<td id="apiUrlLbl">API URL with Token<span class="mandatory">*</span></td>
						<td id="apiUrlInput"><input type="text" id="apiUrl"
							name="apiUrl" style="background-color: #ECF6C3;" readonly /></td>
						<td><input type="submit" id="runApi" name="runApi"
							value="Run API" onclick="set('saveOrUpdateApiResponse'); return checkValidation()"  /> <input
							type="button" id="clear" name="clear" value="Reset" onclick="clearDate()"/> <input
							type="hidden" id="dispatch" name="dispatch" /></td>
					</tr>
				</table>
		</div>

		</form>
	</div>
</body>
