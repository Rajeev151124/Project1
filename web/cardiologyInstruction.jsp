<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util = Utility.getInstance(); %>

<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
<LINK href="css/his.css.css" type=text/css rel=stylesheet>
</head>

<%  String inst="";
 if(request.getParameter("instruction")!=null && !request.getParameter("instruction").equalsIgnoreCase("")){ %>
<% inst=util.getRadiologyInstruction(request.getParameter("instruction"));%>
<% }   %>
<body>
<table width="100%" border="0">
<tr>
	<th align="left"> Pre-Test Instruction</th>
	</tr>
<tr><td><%=inst%></td></tr>
	
</table>
</body>
</html>