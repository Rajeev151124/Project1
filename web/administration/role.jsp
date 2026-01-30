<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterRoleTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterRoleTbl" scope="page" />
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
				document.insertForm.dispatch.value	=	target;
			}			
			
			$(document).ready(function() {
				$("#insertForm").validationEngine();
		<% 		if(request.getAttribute("status") != null) {
					String message 	=	(String)request.getAttribute("status");   %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Role Creation', 
						message:  '<%=message%>', 
						timeout:   2000 
					});					
		<%		} 	%>
				loadValues();
			});
        //Added by srikar for reset screen
        function resetValidation(){
				location.reload();
			}
			//end
			function loadValues() {
		<%		if(request.getAttribute("roleBean") != null) {
					bean = (MasterRoleTbl)request.getAttribute("roleBean"); %>
					$("#roleDesc").val('<%=bean.getRoleDesc()%>') ;
					$("#roleid").val('<%=bean.getRoleId()%>') ;
		<%		}	%>
			}
//Added by srikar to change to uppercase letters
        function checkCharacter(){
			var myString = document.getElementById('roleDesc').value;
			if (myString.indexOf("\"") != -1 || myString.indexOf("'") != -1){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Material Master ', 
					message:  'Invalid Quotes', 
					timeout:   2000 
				});
				document.getElementById('roleDesc').value='';
			}
		}
		//end here	
		function Validate(event) {
                                var regex = new RegExp("[a-z A-Z 0-9-_+/%$.()@#&=:;]");
                                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                                if (!regex.test(key)) {
                                        event.preventDefault();
                                        return false;
                                }
                        }
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">			
				   <h3>Create Role</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="roleAction.do" method="post">		
					<table width="100%" border="0">
						<tr>
							<td width="50%" align=right>Role <span class="mandatory">*</span></td>
							<td><input type="text" id="roleDesc" name="roleDesc" onBlur="checkCharacter()" style="text-transform:uppercase" maxlength=40 onkeypress="return Validate(event)" class="input_field_medium validate[required]"/></td>	
						</tr> 
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents"  onclick="set('updateRole');"/>
										<input name="reset" type="button" value="Reset" id="reset" onclick="set('reset'); return resetValidation();" />
				<%					}
								} else {	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('saveRole');"/>
									<input name="reset" type="reset" value="Reset" id="reset" />
				<% 				}  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" id="roleid" name="roleid"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />								
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>	
	</body>