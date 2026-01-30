<%@ page language="java" %>
<html>
	<head>
		<title>Title</title>
		<script language="javascript">
			function a(){
				window.opener.GetValue();
				window.close();
			}
			function set(target){
				if(document.getElementById('myRequestFile').value!=""){
					document.resultSample.dispatch.value=target;
				} else
				return false;
			}
			function checkFile(fieldObj)
            {
				var formats = "JPG jpg JPEG jpeg png PNG ogg OGG webm WEBM MP4 mp4";
				var extn = "";
				var name = fieldObj.value;
				var i = name.lastIndexOf('.');
				if (i > 0) {
					extn = name.substring(i+1);
				}
				var check = "";
				check = formats.match(extn);
				if(check==null){
				 document.getElementById("upload").disabled=true;
                   alert("you can't upload ."+extn+" format file");				 
				}else{
					document.getElementById("upload").disabled=false;
				}
			}
			window.onload = function() {
				<% 	String msg="";
					if(request.getAttribute("status")!=null){
						msg=request.getAttribute("status").toString();%>
						alert('<%=msg%>');
						window.close();
				<%}%>
			}	
		</script>
	</head>
	<body>
		<FORM name="resultSample"  enctype="multipart/form-data" action="upload.do" method="post">
			<input type="file" name="myRequestFile" id="myRequestFile" property="myRequestFile" onchange="checkFile(this)">
			<input type="submit" name="upload" id="upload" onclick="return set('upload');" value="Upload"/>
			<input type="button" name="Close" value="Close" onclick="a()" />
			<input type="hidden" name="id" value="<%= request.getParameter("id")%>" />
			<input type="hidden" id="uniqueID" name="uniqueID" value="<%= request.getParameter("uniqueID")%>" />
			<input type="hidden" name="dispatch" id="dispatch"/>
		</form>
		</h1>
	</body>
</html>
