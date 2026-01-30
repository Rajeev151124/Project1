<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterRoleTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterRoleTbl" scope="page" />
	<head>	
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
		function runBatchFile(value) {				
			$.ajax({
				type: "GET",
				url: "ajaxAction.do?dispatch=sapBatchCall&value="+value,
				dataType:"json",
				success: function(data){						
				}
			});
		}
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">			
				   <h3>Batch Calls</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="batchAction.do" method="post">		
					<table width="100%" border="0">	
						<tr>
							<td align=right>Run Batch For Registration</td>
							<td><input name="save" type="button" id="save" value="Registration" onclick="runBatchFile('registration');"/>	</td>
							<td align=right>Run Batch For IP Refund</td>
							<td><input name="save" type="button" id="save" value="IP Refund" onclick="runBatchFile('iprefund');"/>	</td>
						</tr>
						<tr>
							<td align=right>Run Batch For OP Refund With SAP</td>
							<td><input name="save" type="button" id="save" value="OP Refund" onclick="runBatchFile('oprefund');"/>	</td>
							<td align=right>Run Batch For Authorized Cancelled Services</td>
							<td><input name="save" type="button" id="save" value="Authorized Cancelled Services" onclick="runBatchFile('authcancelService');"/>	</td>							
						</tr>
						<tr>
							<td align=right>Run Batch For Retail Pharmacy Interaction With SAP</td>
							<td><input name="save" type="button" id="save" value="Retail Pharmacy" onclick="runBatchFile('retailPharmacy');"/>	</td>
							<td align=right>Run Batch For Retail Pharmacy Return Interaction With SAP</td>
							<td><input name="save" type="button" id="save" value="Retail Pharmacy Return" onclick="runBatchFile('retailPharmacyReturn');"/>	</td>
						</tr>
						<tr>
							<td align=right>Run Batch Process For IPD Payment</td>
							<td><input name="save" type="button" id="save" value="IPD Payment" onclick="runBatchFile('ipdPayment');"/>	</td>
							<td align=right>Run Batch Process For OPD Payment</td>
							<td><input name="save" type="button" id="save" value="OPD Payment" onclick="runBatchFile('opdPayment');"/>	</td>
						</tr>
						<tr>
							<td align=right>Run Batch Process For IPD Invoice</td>
							<td><input name="save" type="button" id="save" value="IPD Invoice" onclick="runBatchFile('ipdInvoice');"/>	</td>
							<td align=right>Run Batch Process For Authorize Payment</td>
							<td><input name="save" type="button" id="save" value="Authorize Payment" onclick="runBatchFile('authorizePayment');"/>	</td>
						</tr>
					</table>
				</form>
			</div>
		</div>	
	</body>