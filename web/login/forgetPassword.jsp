<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
		<title>Neura : Forget Password Page</title>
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
		
		<style>
			.input_login{
	         border: 0;
		}
			input[type="text"]:focus{
				border-color: white !important;
				box-shadow: 0 0 10px rgba(40, 167, 69, 0.6) !important;
			}
			
		</style>
		
		<script>
	        function set1(target) {
				document.forgetPasswordForm.dispatch.value				=	target;
			}
			function validateFields() {
				if(document.getElementById("userName").value=="") {
				   document.getElementById("errorMessage").innerHTML= "Please Enter User Name" ;
				   document.getElementById("errorMessage").style.color = "white";
					//alert("Please Enter User Name");
					document.getElementById("userName").focus();
					return false;
				}
				if(document.getElementById("secuQues").value!="") {
					if(document.getElementById("answer").value=="") {
						//alert("Please Enter Answer");
						document.getElementById("errorMessage").innerHTML=" Please Enter Answer ";
						document.getElementById("errorMessage").style.color = "white";
						document.getElementById("answer").focus(); 
						return false;
					}else{
                       // alert("Please do not use Old Passwords");
						set1('forgetPassword1');
						return true;
					}
				}	
				set1('forgetPassword');
				return true;
			}
			function setElementVisibility(elementToSet, showItSwitch, keepPlacementSwitch) {				
				if (showItSwitch) {
					elementToSet.style.display 								= 	"inline";
					elementToSet.style.visibility 							= 	"visible";
				}else {
					if (keepPlacementSwitch) {
						elementToSet.style.display 							= 	"inline";
						elementToSet.style.visibility 						= 	"hidden";
					}else {
						elementToSet.style.display 							= 	"none";
					}
				}
			}	
			function hiding(){
				setElementVisibility(document.getElementById("secQs"), false, false);
				setElementVisibility(document.getElementById("ans"), false, false);
			<%	String msg													=	"";
				if(request.getAttribute("Message")!=null) {
					msg														=	request.getAttribute("Message").toString();%>
					//alert('<%=msg%>');
					document.getElementById("errorMessage").innerHTML       = '<span style=color:#ffffff><%=msg%></span>'
			<%	}
				String  quesId = ""; 
					int qid;
				System.out.println("The QUestion ID  is"+ request.getAttribute("quesID"));
				if(request.getAttribute("quesID")!=null){%>
					document.getElementById('forgot_QA').className 			= 	"forgotpassword_QA_bg";
					setElementVisibility(document.getElementById("secQs"), true, true);
					setElementVisibility(document.getElementById("ans"), true, true);
			<%		qid 													= 	(Integer)request.getAttribute("quesID");
			        quesId                                                     =    util.getQuestionFromID(qid);
				}%>
			}
		</script>	
	</head>
	<body style="margin-top:96px;" class="login_body" onload="hiding()">
		<form name="forgetPasswordForm" action="forgetPassAction.do" method="post"> 
			<table width="688" border="0" align="center" cellpadding="0" cellspacing="0" id="nirvana_box">
				<tr>
					<td align="right" style="padding-right:20px;"><table border="0" align="right" cellpadding="0" cellspacing="0">
						<tr>
							<td height="22" style="padding-right:5px;"><a href="#" class="toplinks"><b>Help</b></a></td>
						  <td class="helpIcon"><a href="#" class="toplinks"><img src="images/blank.gif" alt="" width="16" height="16"></a></td>
						</tr>
					</table></td>
				</tr>
				<tr>
					<td valign="top" class="forgotpassword_username_bg" id="forgot_QA"><table  border="0" cellspacing="0" cellpadding="2" class="forgotpasword_fields">
						<tr>
							<td align="left" height="30" colspan="2" class="errorMsgs" style="padding-top: 9px; padding-bottom:0px;"><div id="errorMessage"></div></td>
						</tr>
					<%	String userId 											= 	"";
						String uid												=	"";
						String pass   											= 	"";
						String empID   											= 	"";
						String ansr												= 	"";
						HttpSession userses										=	request.getSession(true);
						if(userses.getAttribute("LoginUser")!=null) {
							userId												= 	userses.getAttribute("LoginUser").toString();
							//System.out.println("userId"+userId);
						}
						if(userses.getAttribute("LoginPass")!=null) {
							pass												= 	userses.getAttribute("LoginPass").toString();
							//System.out.println("pass"+pass);
						}
						if(userses.getAttribute("empID")!=null) {
							empID												= 	userses.getAttribute("empID").toString();
							//System.out.println("empID"+empID);
						}	
						if(request.getAttribute("empID")!=null) {
							empID												= 	request.getAttribute("empID").toString();
							//System.out.println("empID"+empID);
						}	
						if(request.getAttribute("userID")!=null){
							uid 												= 	request.getAttribute("userID").toString();
							//System.out.println("uID -- "+uid);
						}
						if(request.getAttribute("ansr")!=null){
							ansr 												= 	request.getAttribute("ansr").toString();
							//System.out.println("ansr -- "+ansr);;
						}	
						System.out.println("In forgetPassword jsp page");	%>
						<tr>
							<td >
								<%-- <input  type="text" style="border:0;" name="userName" class="input_login" id="userName" value="<%=uid%>" autocomplete="off"/> --%>
								<input type="text" style="border:0;" name="userName" class="input_login" id="userName" value="<%=uid%>" autocomplete="off" <% if(!uid.isEmpty()) { %> readonly <% } %> />
							</td>
						</tr>
						<!--<tr>
							<td><img src="images/empty_dot.gif" alt="" width="1" height="8" /></td>
						</tr>-->
						<tr id="secQs">
							<td height="25"><label class="input_login" >
								<input type="text" border="0" style="margin:4px;border:0;" name="secuQues" id="secuQues" class="login_fields_QA" value="<%=quesId%>" autocomplete="off" readonly />
							</label></td>
						</tr>
						<input type="hidden" name="hAnswer" id="hAnswer" value="<%=ansr %>" />
						<input type="hidden" name="userName" id="userName" value="<%=userId %>" />
						<input type="hidden" name="password" id="password" value="<%=pass%>" /> 
						<input type="hidden" name="empID" id="empID" value="<%=empID%>" />
						<!--<tr><td><img src="images/empty_dot.gif" alt="" width="1" height="8" /></td>	</tr>-->
                        <tr id="ans"><td ><input type="text" border="0" style="color:#fff;margin:2px;border:0;" name="answer" id="answer" autocomplete="off" class="input_login"/></td></tr>
						<tr><td>&nbsp;</td></tr>
						<tr>
							<td colspan="2"><input type="hidden" name="dispatch" id="dispatch"/>
								<input type="submit" class="submitbtn" name="login" value="" id="button" onclick="return validateFields()"/>							  <input type="button" class="cancelbtn" name="cancel" value="" id="cancel" onclick="javascript:document.location.href='login.do'; " />							</td>
						</tr>
					</table></td>
				</tr>
				<tr><td class="copyright" ><b>Copyright &copy; 2025 Crane Global Solutions Limited. All rights reserved. </b></td></tr>
			</table>
		</form>
		<div id="basic-modal-content">
			<h3>Neura Help Page</h3>
			<p>If you are having trouble logging in with your username and password, here are several options you can try:</p>
			<ol>
				<li> 	Return to the Login Page to make another attempt.</li>
				<li> 	Modify your password by answering your 'Secret Question' in the Forgotten Password Page.</li>
				<li> 	Your browser must be set to accept a 'cookie' to login to the site.</li>
				<li> 	This website has been designed for Google Chrome .
					    If your are using a different one, you may not be able to view and use the site properly. <br />
					 
				</li>
				<li> 	Contact your Administrator
					<hr style="padding:0px; margin:0px;" /><br />
					<b>Copyright &copy; 2025 Crane Global Solutions Limited. All rights reserved. </b>
				</li>
			</ol>
		</div>
		<!-- preload the images -->
		<div style='display:none'><img src='images/x.png' alt='' /></div>
		<!-- Load jQuery, SimpleModal and Basic JS files -->
		<script type='text/javascript' src='js/jquery1.js'></script>
		<script type='text/javascript' src='js/jquery.simplemodal.js'></script>
		<script type='text/javascript' src='js/basic.js'></script>
	</body>
</html>