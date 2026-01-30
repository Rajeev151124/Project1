<%@page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable "%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<%@ include file="../applyCSS.jsp" %>
		<script>
			function radioCheck(val) {
				var selection = document.myForm.theme;								
				for(i=0;i<selection.length;i++)  {
					if(selection[i].checked == true)  {
						selection[0].value = "1001";						
						document.getElementById("theme").value = selection[i].value;						
					}				
				}
			}
			function set(target) {
				document.myForm.dispatch.value	=	target;
			}
			function onload() {
			<%	String msg		=		"";
				if(request.getAttribute("Message")!=null) {
					msg			=	request.getAttribute("Message").toString();
				}
				if(msg!=null && !msg.equals("")) {	%>
					alert('<%=msg%>');
					parent.parent.location.reload();
			<%	}	%>
			}
		</script>
	</head>	
	<body onLoad="onload()">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Theme Setup</h3>    
				</div>
				<form id="myForm" name="myForm" action="theme.do" method="post"> 
					<table width="100%" border="0" cellspacing="0" cellpadding="0">
						<tr><td colspan="2">&nbsp;</td></tr>
						<tr>
							<td colspan="2" align="left"><fieldset class="step"><legend>Apply Theme</legend></fieldset></td>
						</tr>
						<tr><td colspan="2">&nbsp;</td></tr>
						<tr>
							<td width="20%">Select Theme To Apply : </td>
							<td align="left"> 
								<%
									try {
										HttpSession	session1									=	request.getSession(false);
										UserProfilesTbl user=(UserProfilesTbl)session1.getAttribute("LoginDetails");
										Hashtable ht		= util.getThemeList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										for(int i=0;i<listOfIds.size();i++) {
											id 				= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 			= 	ht.get(id).toString();
											int themeId			=	user.getMasterThemeTbl().getThemeId();
											if(id==themeId) {	%>
										<input type="radio" name="theme" id="theme" checked value="<%=id%>"/><img src="images/<%=desc%>.png" border="0" align="texttop" />									
								<% 			}else {		%>
										<input type="radio" name="theme" id="theme" value="<%=id%>"/><img src="images/<%=desc%>.png" border="0" align="texttop" />
								<% 			}
										}	
									}catch(Exception ex){ ex.printStackTrace(); }	%>					
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2"> 
								<input name="apply" type="submit" id="apply" value="Apply" onClick="set('updateTheme');"/>
							</th>
						</tr>									
					</table>
					<input type="hidden" name="dispatch" id="dispatch" value=""/>		
				</form>
			</div>
		</div>
	</body>
