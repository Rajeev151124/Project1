<%@ page import="java.util.*"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<!DOCTYPE html>
<html>
	<head>
		<title>	Title</title>
		<LINK href="css/his.css.css" type=text/css rel=stylesheet>
		<script>
			function openImage(path){
				var url='labImage.jsp?path='+path;
				targetWin = window.open(url,'444','height=600, width=1000');
				targetWin.focus();
			}
			function set(target,value){
				document.getElementById('path').value=value;
				document.getElementById('dispatch').value=target;
			}
			function closeWin(){
				window.opener.GetValue();
				window.close();
			}
			window.onload = function() {
			<%if(request.getAttribute("status")!=null){
				String status=(String)request.getAttribute("status");%>
				alert('<%=status%>');	
			<%}%>	
			}
		</script>
	</head>
	<body>
		<form name="viewimage" action="deletelabImage.do">
			<table width="100%" border="1">
				<tr class="odd">
					<th> Image  </th>
					<th> Delete </th>
				</tr>
			<%	Utility util = Utility.getInstance(); 
				ArrayList list=new ArrayList(); 
				String u_ID = "";
				if(request.getParameter("uid")!=null){
					u_ID = request.getParameter("uid");
		
				}
				list=util.getImage(request.getParameter("pid"),request.getParameter("eid"),u_ID.split("_")[0],request.getParameter("tid"),request.getParameter("testid"));
				Iterator it=list.iterator();
				int i=1;
				String ss = "";
				while(it.hasNext()){
					ss =(String)it.next();%>
				<tr class="odd">
					<td> <a href="javascript:openImage('<%=ss%>');">Image<%=i%> </a>  </td>
					<td> <input type="submit" name="Delete" value="Delete" onclick="set('delete','<%=ss%>');"> </td>
				</tr>	
			<%i++;}%>
				<tr class="odd">
					<th colspan="2" align="right"> <input type="button" value="Close" onclick="closeWin()" /> </th>
				</tr>
			</table>
			<input type="hidden" name="path" id="path"/>
			<input type="hidden" name="dispatch" id="dispatch"/>
		</form>
	</body>
</html>