<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="java.util.*, java.io.*" %>
<% Utility util = Utility.getInstance(); %>
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
		<title>Neura : Initial Password Page</title>
		<!-- Page styles -->
		<link type='text/css' href='css/generic.css' rel='stylesheet' media='screen' />
		<link type='text/css' href='css/style.css' rel='stylesheet' media='screen' />
		<link type='text/css' href='css/demo.css' rel='stylesheet' media='screen' />
		<!-- Contact Form CSS files -->
		<link type='text/css' href='css/basic.css' rel='stylesheet' media='screen' />
		<!-- IE 6 "fixes" -->
		<!--[if lt IE 7]>
		<link type='text/css' href='css/basic_ie.css' rel='stylesheet' media='screen' />
		<![endif]-->
		<!-- JS files are loaded at the bottom of the page -->
		<script>
	        function set1(target) {
	        	document.initPasswordForm.dispatch.value	=	target;
			}
			function validateFields() {
				var correctAnswerError = false; 
				if(document.initPasswordForm.intialPassword.value=="") {
					alert("Please Enter New Password");
					document.initPasswordForm.intialPassword.focus();
					return false;
				}else if(document.initPasswordForm.repeatPassword.value=="") {
					alert("Please Enter Retype New Password");
					document.initPasswordForm.repeatPassword.focus();
					return false;
				}else if(document.initPasswordForm.questionId.value=="") {
					alert("Please Select SecurityQuestion");
					document.initPasswordForm.questionId.focus();
					return false;
				}else if(document.initPasswordForm.answer.value=="") {
					alert("Please Enter Answer");
					document.initPasswordForm.answer.focus();
					return false;
				}
				 if (document.initPasswordForm.answer.value == "" && alertMessage == "Please Enter Correct Answer") {
				        alert("Please Enter Correct Answer");				        
				        correctAnswerError = true;
				        return false; 
				    }
				 if (!correctAnswerError) {
				        set1('intialPassword');
				        return true;  // Allow form submission
				    }
				//set1('intialPassword');
				return false;
			}
			
			function resetFormFields() {
			    // Reset password fields
			    document.getElementById("intialPassword").value = "";
			    document.getElementById("repeatPassword").value = "";	    
			    document.getElementById("questionId").value = "";
			    document.getElementById("answer").value = "";		   
			}
			
			function checkPassword(strng) {
				if (strng == "") {
					//alert("Please Enter New password");
					document.getElementById("intialPassword").value 	= 	"";
					return false;
				}	    
				if ((strng.length < 6) || (strng.length > 10)) {
					alert("The password must contain at least one Alphabet one number and one Symbol & password Length should be Between 6 to 10 Characters ");	
					document.getElementById("intialPassword").value 	= 	"";
				//	alert("Please Enter New password");
					document.getElementById("intialPassword").focus();
					
					return false;			
				} else if(!(((strng.search(/[a-z]+/) > -1) || (strng.search(/[A-Z]+/) > -1)) && (strng.search(/[0-9]+/) > -1) && (strng.search(/[@#$%^&*]+/) > -1))) {
					alert("The password must contain at least one Alphabet one number and one Symbol & password Length should be Between 6 to 10 Characters");
					document.getElementById("intialPassword").value 	= 	"";
					document.getElementById("intialPassword").focus();
					return false;
				}
				return true;		
			}
			function matchPassword() {
				if(!(document.initPasswordForm.intialPassword.value==document.initPasswordForm.repeatPassword.value) && document.initPasswordForm.repeatPassword.value!="") {
					alert("Retype password is not matching with intial password");
					document.getElementById("intialPassword").value 	= 	"";
					document.getElementById("repeatPassword").value	=	"";
					return false;
				}
				return true;
			}
			function onloadFunction() {
		<%		HttpSession userses									   =	request.getSession(true);
				String msg	                                            = "";
				if(request.getAttribute("Message")!=null) {
					msg													=	request.getAttribute("Message").toString();
				}
				if(!msg.equals("")) { 										%>
					displayErrorMessage('<%=msg%>');
		 						
		<%  	}															%>				
			}
			function displayErrorMessage(val) {
				alert(val);
			}
		</script>		
		</script>
<style>
.input_login {
    width: 136px !important;
}
.kcontainer {
    top: 11px;
}
input[type="text"], input[type="password"], textarea, select {
border:unset !important;
    box-shadow: 0 0 12px 1px rgba(0, 0, 0, 0.1) inset;
}
</style>
	</head>
	<body style="margin-top:96px;" class="login_body" onload="onloadFunction();" >
		<form name="initPasswordForm" id="initPasswordForm" action="initPassAction.do" method="post">
		 <%	String userId 											= 	"";
			String pass   											=	"";
			String empID   											= 	"";
				//HttpSession userses									=	request.getSession(true);
				if(userses.getAttribute("LoginUser")!=null) {
					userId											= 	userses.getAttribute("LoginUser").toString();
					System.out.println("userId"+userId);
				}
				if(userses.getAttribute("LoginPass")!=null) {
					pass											= 	userses.getAttribute("LoginPass").toString();
					System.out.println("pass"+pass);
				}
				if(userses.getAttribute("empID")!=null) {
					empID											= 	userses.getAttribute("empID").toString();
					System.out.println("empID"+empID);
				}	%>
			<table width="688" border="0" align="center" cellpadding="0" cellspacing="0" id="nirvana_box">
				<tr>
					<<td align="right" style="padding-right:20px;"><table border="0" align="right" cellpadding="0" cellspacing="0">
						<tr>
							<td height="22" style="padding-right:5px;"><a href="#" class="toplinks"><b>Help</b></a></td>
                            <td class="helpIcon"><a href="#" class="toplinks"><img src="images/blank.gif" alt="" width="16" height="16"></a></td>
						</tr>
					</table></td>
				</tr>
				<tr>
					<td valign="top" class="resetpassword_bg"><table  border="0" cellspacing="0" cellpadding="0" class="resetpasword_fields">
						<tr>
							<td height="20" colspan="2" class="errorMsg" style="color: black;"><ul><li>Error Message</li></ul></td>
						</tr>
						<tr>
							<td>&nbsp;</td>
							<td><label class="input_login">
								<input autocomplete="off" type="password" style="color:#fff;" name="intialPassword" class="input_login" width="55" id="intialPassword" onchange="return checkPassword(this.value)" value="<%= request.getAttribute("intialPassword") != null ? request.getAttribute("intialPassword") : "" %>"  />
							</label></td>
						</tr>
						
						<tr>
							<td>&nbsp;</td>
							<td style="" ><label class="input_login">
								<input autocomplete="off" type="password" style="color:#fff;margin-top:9px" name="repeatPassword" class="input_login" id="repeatPassword" onblur="return matchPassword()" value="<%= request.getAttribute("repeatPassword") != null ? request.getAttribute("repeatPassword") : "" %>"/>
							</label></td>
						</tr>
						
						<tr>
							<td class="frtpwd">&nbsp;</td>
							<td style="padding-right:10px;margin-top:11px"><div class="kcontainer"><select name="questionId" id="questionId" class="reset-mdropdown"  style="display-boder:0">
								<option value="">select any question</option>
								 <%	try{												   
										Utility ut   			= 	Utility.getInstance();
										Hashtable ht 			= 	ut.getSecurityQuestionList();												
										ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
										String questionIDFromRequest = (String) request.getAttribute("questionID");
										String id=""; String desc="";int id1;
										for(int i=0;i<listOfIds.size();i++){
											id 					= 	listOfIds.get(i).toString();
											id1 				= 	Integer.parseInt(id);
										    desc 				=	ht.get(id1).toString();
										    
										    String selected = "";
							                if (questionIDFromRequest != null && questionIDFromRequest.equals(id)) {
							                    selected = "selected";
							                }
											
											%>
											<!--  <option value="<%=id%>"> <%=desc%> </option> -->
										    <option value="<%= id %>" <%= selected %>> <%= desc %> </option>
								<% 	    }
									}catch(Exception ex) { ex.printStackTrace(); }							%>
							</select></div></td>
						</tr>
						<tr>
							<td><img src="images/empty_dot.gif" /></td>
							<td><img src="images/empty_dot.gif" /></td>
						</tr>
						<tr>
							<td>&nbsp;</td>
							<td><input autocomplete="off" type="text" style="color:#fff;margin-top: 8px;" name="answer" id="answer" class="input_login"/></td>
						</tr>
						<tr>
							<td>&nbsp;</td>
							<td align="right" style="padding-right:10px;">&nbsp;</td>
						</tr>
						
						<tr height="10"></tr>
						<tr>
							<td width="200">&nbsp;</td>
							<td style="padding-right:10px;"><label>
								<input type="image" src="images/change_btn.gif" name="change" id="change" onclick="return validateFields()" />
								<!--   <input type="image" src="images/reset_btn.gif" name="reset" id="reset" onclick="javascript:document.initPasswordForm.reset(); return false;"/> -->
								<input type="image" src="images/reset_btn.gif" name="reset" id="reset" onclick="resetFormFields(); return false;" />
								<input type="hidden" name="userName" id="userName" value="<%=userId %>" />
								<input type="hidden" name="password" id="password" value="<%=pass%>" /> 
								<input type="hidden" name="empID" id="empID" value="<%=empID%>" />
								<input type="hidden" name="dispatch" id="dispatch"/>
							</label></td>
						</tr>
					</table></td>
				</tr>
				<tr>
					<td class="copyright" ><b>Copyright &copy; 2025 Crane Global Solutions Limited. All rights reserved.</b> </td>
				</tr>
			</table>
		</form>
		<div id="basic-modal-content">
			<h3>Neura Help Page</h3>
			<p>If you are having trouble logging in with your username and password, here are several options you can try:</p>
			<ol>
				<li> 	Return to the Login Page to make another attempt.</li>
				<li> 	Modify your password by answering your 'Secret Question' in the Forgotten Password Page.</li>
				<li> 	Your browser must be set to accept a 'cookie' to login to the site.</li>
				<li> 	This website has been designed for Google Chrome. 
					If your are using a  different one, you may not be able to view and use the site properly. <br />
					
				</li>
				<li> 	Contact  your Administrator
					<hr style="padding:0px; margin:0px;" /><br />
					<b>Copyright &copy; 2025 Crane Global Solutions Limited. All rights reserved. </b>
				</li>
			</ol>
		</div>
		<!-- preload the images -->
		<div style='display:none'>
			<img src='images/x.png' alt='' />
		</div>
		<!-- Load jQuery, SimpleModal and Basic JS files -->
		<script type='text/javascript' src='js/jquery1.js'></script>
		<script type='text/javascript' src='js/jquery.simplemodal.js'></script>
		<script type='text/javascript' src='js/basic.js'></script>
	</body>
</html>	