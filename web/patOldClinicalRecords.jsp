<%@ page import="java.util.*"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.Base64"%>
<%@page import="java.util.Arrays"%>
<%@page import="java.io.BufferedReader"%>
<%@page import="java.io.FileReader"%>
<%@page import="java.io.File"%>
<%@page import="java.io.IOException"%>
<%@page import="java.io.BufferedReader"%>
<%@page import="java.io.FileReader"%>
<%@page import="java.nio.file.Files"%>
<%Utility util = Utility.getInstance();%>

<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html>
	<head>
		<title>	Title</title>
		<LINK href="css/his.css.css" type=text/css rel=stylesheet>
		<script>
				
		     <%
			   String patId = request.getParameter("patId");
			  // System.out.println("****patId*******"+patId);
			   String patOldRecordPath = util.getPatOldRecordsPath();
			   String finalPath="";
			   //System.out.println("***********"+patOldRecordPath);
			   File folder = new File(patOldRecordPath);
			   File[] patfiles = folder.listFiles();
			  // System.out.println("@@@@@@@@@@@@"+patfiles);
			   byte[] byteData = null;
			   String base64String = "";
			   if(patfiles!=null){
				   for(File file: patfiles){
					   if(file.isFile()){
						    String fileName = file.getName();
						    String parts[] = fileName.split("\\.");
						    String name = parts[0];
							if(name.equalsIgnoreCase(patId)){
							   finalPath = patOldRecordPath+"/"+fileName;
							}
						}
					  }
			   }
				File imageFile = new File(finalPath);
				//System.out.println("********imageFile******"+imageFile);
				// System.out.println("********finalPath******"+finalPath);
				if (imageFile.getPath() != null && finalPath != "") {
						byteData = Files.readAllBytes(imageFile.toPath());
						base64String = Base64.getEncoder().encodeToString(byteData);
						//System.out.println("*****************patuploadrecordsss*******************"+base64String);
				}
			 
		       %>
			  
			  function dispayPdf(){
				  var base64Chars = "<%=base64String%>";
				  if(base64Chars != null &&  base64Chars != ""){
					var byteCharacters = atob(base64Chars);
					  var byteNumbers = new Array(byteCharacters.length);
					  for(var i=0;i<byteCharacters.length;i++){
						  byteNumbers[i]=byteCharacters.charCodeAt(i);
					  }
					  var byteArray = new Uint8Array(byteNumbers);
					  var blob = new Blob([byteArray], {type: 'application/pdf'});
					  var url = URL.createObjectURL(blob);
					  var iframe1 = document.getElementById('pdfViewer1');
					  iframe1.src=url;
				  } else{
					  alert("No Documents Available For this Patient");
					  window.close();
				  }
			  
				}
				window.onload  = dispayPdf;
			  
			  
		</script>
	</head>
	<body>
		<iframe id="pdfViewer1" src="" width="100%" height="600px" style="border: 1px solid blck;"></iframe>
	</body>
</html>