<%@ page import="java.net.InetAddress"%>
<!DOCTYPE html>
<HTML>
	<HEAD>
		<TITLE> Test Image </TITLE>
	</HEAD>
	<BODY BGCOLOR="#FFFFFF">
	<% String imagePath	=	"";
	   String extn      =  "";
		InetAddress ownIP	=	InetAddress.getLocalHost();
		String ipaddress	=	request.getServerName();//ownIP.getHostAddress();
		int port			=	request.getLocalPort();
		String path=request.getParameter("path");
		//System.out.println("==================================image path:"+path);
		    int i = path.lastIndexOf('.');
	 		if (i > 0) {
	 			extn = path.substring(i+1);
			}
            if(extn.equalsIgnoreCase("JPG")||extn.equalsIgnoreCase("JPEG") || extn.equalsIgnoreCase("PNG")){	%>	
		       <img src="http://<%=ipaddress%>:<%=port%>/Neura/RadiologyImages/<%=path%>"/>
		<%	}else{ %>
			   <video width="400" controls> 
			     <source src="http://<%=ipaddress%>:<%=port%>/Neura/RadiologyImages/<%=path%>" type="video/mp4"/>
				 <source src="http://<%=ipaddress%>:<%=port%>/Neura/RadiologyImages/<%=path%>" type="video/webm"/>
				 <source src="http://<%=ipaddress%>:<%=port%>/Neura/RadiologyImages/<%=path%>" type="video/ogg"/>
			   </video>
		<%    }   %>
	</BODY>
</HTML>