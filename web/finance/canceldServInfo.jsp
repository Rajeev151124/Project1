<%@page import="java.util.Iterator"%>
<%@page import="java.util.ArrayList"%>
<%@ page import="java.text.DecimalFormat"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<!DOCTYPE html>
<html>
<script>
	<%ArrayList list = new ArrayList();%>
	$(document).ready(function (){
		<% if(request.getAttribute("canceldServiceInfo") != null ) {
			list	=	(ArrayList)request.getAttribute("canceldServiceInfo");
		}%>
	});
</script>
<body>
	<h4>cancelled Services Details</h4> 
	<% if(list!=null && list.size()>0){%>
	<table border="1"><tr><th>Service Name</th><th>Price</th><th>Discount</th></tr>
	<%
			Iterator it = list.iterator();
			while(it.hasNext()){
				Object[] obj  = (Object[])it.next();
				out.print("<tr>");
				out.print("<td>"+obj[1]+"</td>");
				out.print("<td>"+df.format(obj[0])+"</td>");
				if(obj.length>=4 && obj[2]!=null){
					out.print("<td>"+df.format(obj[2])+"</td>");
				}else{
					out.print("<td>"+""+"</td>");
				}
				
				out.print("</tr>");
			}%>
	</table>
	<%}else{%>
		<script>
			alert("No service is cancelled for this Patient");
			window.close();
		</script>
	<%}%>
	
</body>
</html>