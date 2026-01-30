<%@ page import="java.net.InetAddress"%>
<!DOCTYPE html>
<HTML>
	<HEAD>
		<TITLE> Test Image </TITLE>
	</HEAD>
	<BODY BGCOLOR="#FFFFFF">
		<%String imagePath	=	"";
				InetAddress ownIP	=	InetAddress.getLocalHost();
				String ipaddress	=	request.getServerName();//ownIP.getHostAddress();
				int port			=	request.getLocalPort();
			String path=request.getParameter("path");%>
		<img src="http://<%=ipaddress%>:<%=port%>/Neura/LabImages/<%=path%>"/>
	</BODY>
</HTML>