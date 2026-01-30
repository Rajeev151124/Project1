<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>Neura : Change Password</title>
		<link href="css/style.css" type="text/css" rel="stylesheet"/>
		
		<script>
			function set1(target) {
				document.changeForm.dispatch.value						=	target;
			}
			function checkPassword(strng) {
				if (strng == "") {
					alert("Please Enter New password");
					document.getElementById("intialPassword").value 		= 	"";
					return false;
				}	    
				if ((strng.length < 6) || (strng.length > 10)) {
					alert("The password Length should be Between 6 to 10 Characters");	
					document.getElementById("intialPassword").value 		= 	"";
					document.getElementById("intialPassword").focus();
					return false;			
				}else if (!(((strng.search(/[a-z]+/) > -1) || (strng.search(/[A-Z]+/) > -1)) && (strng.search(/[0-9]+/) > -1) && (strng.search(/[@#$%^&*]+/) > -1))) {
					alert("The password must contain at least one Alphabet one number and one Symbol");
					document.getElementById("intialPassword").value 		= 	"";
					document.getElementById("intialPassword").focus();
					return false;
				}
				return true;
			}
			function matchPassword() {
				if(document.changeForm.passwordold.value=="") {
					alert("Enter Old password");
					document.changeForm.passwordold.focus();
					return false;
				}
				if(!(document.changeForm.passwordold.value==document.changeForm.password.value)) {
					alert("Enter Correct Old Password");
					document.changeForm.passwordold.focus();
					return false;
				}
				if(document.changeForm.intialPassword.value=="") {
					alert("Enter new password");
					document.changeForm.intialPassword.focus();
					return false;
				}
				if(document.changeForm.repeatPassword.value=="") {
					alert("Enter Retype password");
					document.changeForm.repeatPassword.focus();
					return false;
				}
				if(!(document.changeForm.repeatPassword.value==document.changeForm.intialPassword.value)) {
					alert("Repeat password is not matching with intial password");
					document.changeForm.repeatPassword.focus();
					return false;
				}
				/*else if(document.changeForm.repeatPassword.value==document.changeForm.intialPassword.value){
					alert("Sucessfully Changed Password");
				}*/
				return true;
			}
			function onloadFunction() {	
			<% 	String msg												=	"";
				if(request.getAttribute("Message")!=null){
					msg													=	request.getAttribute("Message").toString();
					if(msg.equals("please don't use old passwords")){%>
						alert("<%=msg%>");
				<%	}else{ %>
						alert("<%=msg%>");
						window.opener.document.getElementById('test').value	=	"1";
						window.opener.document.getElementById('logout').click();
						self.close();
			<%		} 
				}	%>
				history.forward(1);
				shortCutinti();
			}
			function shortCutinti() {
				shortcut.add("ALT+C", function() {
					//Cancel Button
					document.getElementById('cancel').click();
				});	
				shortcut.add("ALT+H", function() {
					//change Button
					document.getElementById("change").click();
				});
			}	
		</script>
	</head> 
	<body class="main" style="margin:15px;" onload="onloadFunction()">
      	<form name="changeForm" action="changeAction.do" method="post"> 
			<table  width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr valign="top">
					<td  align="left"><table width="100%" class="main" border="0" cellspacing="0" cellpadding="0">
						<tr>
							<td width="8" class="bc_left"><img src="images/blank.gif" alt="" /></td>
							<td width="1198" class="bc_heading">Change Password</td>
							<td width="19" class="bc_right"><img src="images/blank.gif" alt="" /></td>
						</tr>
						<tr>
							<td colspan="3" valign="top" class="box_content">
								<table width=100px border="0" cellpadding="0" cellspacing="0" >
									<tr>
										<td  valign="top">
											<table width="100%" border="0" cellpadding="0" cellspacing="0">
											 <%	String userId 			= 	"";
												String pass   			= 	"";
												String empID   			= 	"";
												HttpSession userses		=	request.getSession(true);
												if(userses.getAttribute("LoginUser")!=null) {
													userId				= 	userses.getAttribute("LoginUser").toString();
													 System.out.println("userId"+userId);
												}
												if(userses.getAttribute("LoginPass")!=null) {
													pass				= 	userses.getAttribute("LoginPass").toString();
													System.out.println("pass"+pass);
												}
												if(userses.getAttribute("empID")!=null) {
													empID				= 	userses.getAttribute("empID").toString();
													System.out.println("empID"+empID);
												}	 					%>	
												<tr>
													<td height="30" align="left" class="label"> Old Password : </td>
													<td  colspan="2" align="center"><input type="password" class="input_field_medium" name="passwordold" id="passwordold" />
													<input type="hidden" name="userName" id="userName" value="<%=userId %>" />
													<input type="hidden" name="password" id="password" value="<%=pass%>" /> 
													<input type="hidden" name="empID" id="empID" value="<%=empID%>" /></td>
												</tr>
												<tr>
													<td height="30" align="left" class="label"> New Password      : </td>
													<td colspan="2" align="center"><input type="password" class="input_field_medium" name="intialPassword" id="intialPassword" onblur="return checkPassword(this.value)"/></td>
												</tr>
												<tr>
													<td height="30" align="left" class="label"> Confirm New Password : </td>
													<td colspan="2" align="center"><input type="password" class="input_field_medium" name="repeatPassword" id="repeatPassword"/></td>
												</tr>
												<tr>
													<td>&nbsp;</td>
													<td>
														<table align="right" border="0" cellpadding="0" cellspacing="4">
															<tr>
																<td>
																	<table border="0" cellspacing="0" cellpadding="0">
																	   <tr>
																			<td class="leftcurvebtn">&nbsp;</td>
																			<td><input type="submit" name="change" id="change" value="Change" alt="change" class="middlebtn" onclick="set1('change');return matchPassword()" /></td>
																			<td class="rightcurvebtn"></td>
																		</tr>
																	 </table>					
																  </td>
																  <td>
																	<table border="0" cellspacing="0" cellpadding="0">
																		<tr>
																		   <td class="leftcurvebtn">&nbsp;</td>
																		   <td><input type="button" name="cancel" id="cancel" value="Cancel" class="middlebtn" onclick="javascript:self.close();"/></td>
																		   <td class="rightcurvebtn"></td>
																		</tr>
																	</table>
																 </td>
															 </tr>  
														</table>
													</td>
											   </tr>                       
											</table>
										</td>
									</tr>	
									<tr>
										<td align="left" valign="bottom"><img src="img/line.jpg" width="400" height="1" /></td>
									</tr>
								</table>
							 </td>
						</tr>
						<tr>
							<td align="left" class="bc_bot_left"><img src="images/blank.gif" alt="" width="7" height="7" /></td>
							<td class="bc_bot"><img src="images/blank.gif" alt="" width="5" height="5" /></td>
							<td align="right" class="bc_bot_right"><img src="images/blank.gif" alt="" width="7" height="7" /></td>
						</tr>
					</table></td>
				</tr>
				<tr>
					<td> 
						<font color="#FF0000"> * After Successfully changing Password. You have to Re-login </font>
					</td>
				</tr>
				<tr valign="top">
					<td align="left">&nbsp;</td>
					<td align="left">&nbsp;</td>
				</tr>
			</table>
			<input type="hidden" name="dispatch" id="dispatch"/>
		</form>
	</body>
</html>