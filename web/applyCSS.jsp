<%	String theme		=	"";
	HttpSession ses		=	request.getSession(false);
	if(ses.getAttribute("theme")!=null) {
		theme			=	ses.getAttribute("theme").toString();
	}
	if(theme!=null && !theme.equals("")) {
		%>
		<link href="css/<%=theme%>.css" rel="stylesheet" type="text/css" />
		<link href="css/style.css" rel="stylesheet" type="text/css" />
		<script language="javaScript" type="text/javascript" src="js/shortcut.js"></script>	
<%	}//else { %>
		<!--<script>
			alert("YOUR SESSION HAS EXPIRED!");
			parent.parent.location.href = "nirvanalogin1.jsp";			
		</script>-->
<%//	}	%>