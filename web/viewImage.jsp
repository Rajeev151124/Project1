<%@ page import="java.util.*"%>
<%@ page import="com.cgsl.neura.clinical.RadiologyDAO" %>
<%@ page import="com.cgsl.neura.bean.RadiologyUploadImagesTbl" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html>
	<head>
		<title>	Title</title>
		<LINK href="css/his.css.css" type=text/css rel=stylesheet>
		<script>
			function openImage(path){
				var url='image.jsp?path='+path;
				targetWin = window.open(url,'444','height=600, width=1000');
				targetWin.focus();
			}
			function set(target,value){
				document.getElementById('path').value=value;
				document.viewimage.dispatch.value=target;
				//alert('Image Deleted');
			}
			function closeWin(){
				window.opener.GetValue();
				window.close();
			}
			window.onload = function() {
			<%	String msg="";
				if(request.getAttribute("status")!=null){
					msg=(String)request.getAttribute("status");%>
					alert('<%=msg%>');	
			<%	}%>
			}

		</script>
	</head>
	<body>
		<form name="viewimage" action="deleteImage.do">
			<table width="100%" border="1">
				<tr class="odd">
					<th> Image  </th>
					<th> Delete </th>
				</tr>
	<%				RadiologyDAO dao = new RadiologyDAO(); 
					ArrayList list=new ArrayList(); 
					list=dao.getImages(request.getParameter("pid"),request.getParameter("eid"),request.getParameter("uid"),request.getParameter("aid"));
					Iterator it=list.iterator();
					int i=1;
					
					while(it.hasNext()){
					RadiologyUploadImagesTbl	ss =(RadiologyUploadImagesTbl)it.next();%>
				<tr class="odd">
					<td> <a href="javascript:openImage('<%=ss.getPath()%>');">Image<%=i%> </a>  </td>
					<td> <input type="submit" name="Delete" value="Delete" onclick="set('delete','<%=ss.getPath()%>');"> </td>
				</tr>	
	<%				i++;
					}%>
				<tr class="odd">
						<th colspan="2" align="right"> <input type="button" value="Close" onclick="closeWin()" /> </th>
						
				</tr>
				<input type="hidden" id="uniqueID" name="uniqueID" value="<%= request.getParameter("aid")%>" />
			</table>
			<input type="hidden" name="path" id="path"/>
			<input type="hidden" name="dispatch" id="dispatch"/>
		</form>
	</body>
</html>