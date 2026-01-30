<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.AccountNumberRangeTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<%@ page import="java.util.Hashtable"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.AccountNumberRangeTbl" scope="page" />
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Nirvana - Number Range::..</title>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value	=	target;
			}
			
			function compare() {
				if($("#toNo").val()<$("#fromNo").val()){
						alert("To Number should be greater than From Number");
						document.getElementById("toNo").value		=	"";
						return false;
					}
			}
			
			function viewHistory() {
				var value	=	document.getElementById('accountNumberRangeCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Account Number Code&id='+value+'&tbl=account_number_range_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			$(document).ready(function(){
			// binds form submission and fields to the validation engine
			$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("AccountForm")!=null) {
						bean			=	(AccountNumberRangeTbl)request.getAttribute("AccountForm");
					}
					if(request.getAttribute("status")!=null) {
						String status 	=	(String)request.getAttribute("status");   %>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'ACCOUNT NUMBER RANGE', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			<%		} 	
				if(bean.getAccountNumberRangeCode()!=null){ %>
				document.getElementById("accountNumberRangeCode").value='<%=bean.getAccountNumberRangeCode()%>';
				document.getElementById("accountNumberRangeId").value	= '<%=bean.getAccountNumberRangeId()%>';
			<%	}if(bean.getFromNo()!=null){ %>	
				document.getElementById("fromNo").value='<%=bean.getFromNo()%>';
			<%	}if(bean.getToNo()!=null){			%>		
				document.getElementById("toNo").value='<%=bean.getToNo()%>';
			<%	}if(request.getAttribute("buttonText")!=null){	
					if(request.getAttribute("buttonText").equals("update")){ 
						%>	
						document.getElementById("accountNumberRangeCode").readOnly	= true;
			<%		}
				} 	%>	
		   });
			
		</script>
	</head>
	<body>
		<form id="saveForm" name="saveForm" action="accountNumRangeAction.do" method="post">
			<table width="100%">
				<tr>
					<td width="100%">
						<table width="100%">
							<tr align="left"><th height="27" colspan="2" align="left"> Account Number Range </th></tr>
							<tr>
								<td width="50%" align="right">Account Number Range Code <span class="mandatory">*</span></td>
								<td><input id="accountNumberRangeCode" name="accountNumberRangeCode"   class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"/></td>
							</tr>
							<tr>
								<td align="right">Account Number Range(From-To) <span class="mandatory">*</span></td>
								<td>
									<input id="fromNo" name="fromNo" class="input_field_medium validate[required,custom[integer]]" size="20" maxlength="16" value="" /> - 
									<input id="toNo"   name="toNo"   class="input_field_medium validate[required,custom[integer]]" size="20" maxlength="16" value="" />
								</td>
							</tr>
							<tr>
								<th class="tblFooters" align="right" colspan="2"> 
		<%							if(request.getAttribute("buttonText")!=null) {	
										if(request.getAttribute("buttonText").equals("update")) {   	%>
											<input type="button" value="View History" onclick="viewHistory()">
											<input name="update" type="submit" value="Update" id="update" onclick="set('update');compare()"/>
		<%					     		}
									}else {	  %>
										<input name="save" type="submit" id="save" value="Save" onclick="set('save');compare()"/>
		<%	 						}  	%>
									<input id="reset" name="reset" type="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
									<input type="hidden" name="dispatch" id="dispatch"/>
									<input type="hidden" id="accountNumberRangeId" name="accountNumberRangeId" />
								</th>
							</tr>
						</table>
					</td>
				</tr>
			</table>	
		</form>
	</body>
</html>