<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterReasonCodesTbl"%>
<jsp:useBean id="reasoncodebean" class="com.cgsl.neura.bean.MasterReasonCodesTbl" scope="page" />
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
				document.saveForm.dispatch.value=target;
			}
			
			function loadValues() {
			<%	  if(request.getAttribute("ReasonCodeFormBean") != null) {
					reasoncodebean =(MasterReasonCodesTbl)request.getAttribute("ReasonCodeFormBean"); %>
					document.getElementById('reasonCode').value='<%=reasoncodebean.getReasonCode()%>';
					document.getElementById('reasonCode').readOnly=true;
					document.getElementById('reasonDesc').value='<%=reasoncodebean.getReasonDesc()%>'; 
					document.getElementById('reasonId').value='<%=reasoncodebean.getReasonId()%>';
			 <%   }		%>					
			} 
			
			function viewHistory() {
				var value=document.getElementById('reasonId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Reason Code ID&id='+value+'&tableName=master_reason_codes_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			$(document).ready(function() {
				
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			  <%if(request.getAttribute("ReasonCodeStatus") != null) {
						String status 	=	(String) request.getAttribute("ReasonCodeStatus");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'ReasonCode', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <%} %>
				loadValues();
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Reason Codes </h3>    
				</div>
				<form  id="saveForm" name="saveForm" action="reasoncode.do" method=post>
					<table width="100%">
						<tr>
							<td width="50%" align="right">Reason Code <span class="mandatory">*</span></td>
							<td><input type="text" id="reasonCode" name="reasonCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4" /></td>
						<tr>  
							<td align="right" >Reason Code Description <span class="mandatory">*</span></td>
							<td ><input type="text" id="reasonDesc" name="reasonDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]"  maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="reasonId" id="reasonId"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    	</table>
				</form>
			</div>
		</div>
	</body>