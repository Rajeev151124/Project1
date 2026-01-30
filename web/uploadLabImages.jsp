<%@ page language="java" %>
<html>
	<head>
		<title>
			Title
		</title>
		<script language="javascript">
		function a(){
			window.opener.GetValue();
			window.close();
		}
		function set(target){
			if(document.getElementById('myRequestFile').value!=""){
				document.getElementById('dispatch').value=target;
			}else
				return false;
		}
		function callClose(msg){
			if(msg!=""){
				alert(msg);
				a();
			}
		}
		</script>
	</head>
	<%  String msg = "";
		if(request.getAttribute("Message")!=null){
			msg = (String)request.getAttribute("Message");
		}%>
	<body onload="callClose('<%=msg%>');">
		<form name="resultSample"  enctype="multipart/form-data" action="labupload.do" method="post">
			<input type="file" name="myRequestFile" id="myRequestFile" property="myRequestFile">
			<input type="submit" name="upload" onClick="return set('upload');" value="Upload"/>
			<input type="button" name="Close" value="Close" onClick="a()" />
			<input type="hidden" name="id" value="<%= request.getParameter("id")%>" />
			<input type="hidden" name="dispatch" id="dispatch"/>
		</form>
		</h1>
	</body>
</html>
