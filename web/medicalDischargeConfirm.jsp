<!DOCTYPE html>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="org.hibernate.*"%>
<%@ page import="java.util.Date" %>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Confirm Message ::..</title>
		<style type="text/css"></style>
		<script>
	
			function set(target){
				 document.insertForm.dispatch.value=target;
			}
		
			function onLoadFunction(){
			  <%
			     Utility util = Utility.getInstance();
			    // Hashtable ht = null;
			    // Vector vec = null;
				ArrayList list = null;
				ArrayList list35 = null;
			     String patientId ="";
			     String episodeId = "";
			    // HttpSession sess = request.getSession(false);
				 if(request.getAttribute("unConfirmedServicesList")!=null){
					list = (ArrayList)request.getAttribute("unConfirmedServicesList");
				 }
				 if(request.getAttribute("returnUnConfirmedServicesList")!=null){
					list35 = (ArrayList)request.getAttribute("returnUnConfirmedServicesList");
				 }
			    if(request.getAttribute("patientID")!=null){
					patientId = request.getAttribute("patientID").toString();
			    }
				if(request.getAttribute("episodeID")!=null){
					episodeId = request.getAttribute("episodeID").toString();
			    }
			  %>
			}
		
			function mandatory(){
				 window.close();
			}
	
		</script>
	</head>
	<body onload="onLoadFunction()"><center><table width="100%" border="0">
 		 <FORM name="insertForm" action="conversionFactor.do" method="post">
  <tr>
	<td width="100%"> 
	<div  style="width:100%; height:250px; overflow:scroll; border:1px solid">
<TABLE width="100%" colspan=4>
  <TBODY>
  <TR>
	  <td  colspan=4><b><font color="red">The Following Department Services not confirmed to Patient ID :</font> <font color="green"><%=patientId%> </font><font color="red"> and EpisodeID :</font> <font color="green"><%=episodeId%></font></b></td>
	</TR>
	<TR>
	  
	  </tr>
   <%
     if(list!=null && list.size()>0){
     	for(int i=0;i<list.size();i++){ 
     		String desc = list.get(i).toString();%>
			 <tr>
	       		<td colspan=4><%=desc%></td>
	      	</tr>
	     <%}
     }	
   %> 
   <%
     if(list35!=null && list35.size()>0){%>
    	 <TR>
			  <td  colspan=4><b><font color="red">Return Pharmacy Items which are not confirmed by the Pharmacist to Patient ID :</font> <font color="green"><%=patientId%> </font><font color="red"> and EpisodeID :</font> <font color="green"><%=episodeId%></font></b></td>
			</TR>
     	<% for(int i=0;i<list35.size();i++){ 
     		String desc = list35.get(i).toString();%>
			 <tr>
	       		<td colspan=4><%=desc%></td>
	      	</tr>
	     <%}
     }	
   %> 
	</tbody>
</table>
</div>
	<table width=100%>
  <tbody>
	<TR>
	<TH class=tblFooters align=center  colSpan=5>
		   <INPUT name="close" type="button" id="close" value="Close" onclick="return mandatory()"/>
		   <input type="hidden" name="dispatch" id="dispatch"/> 
      
	</TH>  
</TR>
	</TBODY></TABLE></td>
  </tr>
 
 
  </FORM>
</table>
</center>
</body>
</html>
