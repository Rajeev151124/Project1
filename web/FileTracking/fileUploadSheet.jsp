<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="java.util.StringTokenizer"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="com.cgsl.neura.login.ExpiryDateCheck"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date" %>
<%@ page import="com.cgsl.neura.bean.FileCreationTbl"%>
<%@ page import="org.apache.struts.upload.FormFile"%>
<jsp:useBean id="requestForm" class="com.cgsl.neura.bean.FileCreationTbl" scope="page" />
<% Utility util = Utility.getInstance(); 
   Date disDate=null;
     TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request);%>

<html>
<head>
	<script type="text/javascript" src="js/ajax.js"></script>
	<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
	<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
<script>
function set(target) {
	//alert(target);
	document.requestForm.dispatch.value	=	target;	
	$('#requestForm').submit();
}

	$(document).ready(function() {
				test=[];
				$("#requestForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			<%
			String username			=	"";	
			String name				=	"";
			String designation		=	"";
			long serverTime 				=	System.currentTimeMillis(); // Get current server time.
			java.util.Date resultdate 		=	new java.util.Date(serverTime);
			SimpleDateFormat sdf			=	new SimpleDateFormat("yyyy-MM-dd");
			if(request.getAttribute("status") != null) {
				String status 				=	(String) request.getAttribute("status");  %>
				
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'File Tracking Details', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
			
		/*	$('#file').on('change', function(e) {
        var ext = this.value.split('.').pop().toLowerCase();
        if (ext !== 'xls' && ext !== 'xlsx') {
            alert('Only .xls and .xlsx files are allowed.');
            this.value = ''; // clear invalid input
        }
    });*/
			});
			function downloadSampleTemplate(target){
		document.requestForm.dispatch.value=target;
		document.requestForm.submit();
	}
			function validator(file){
				var ext = file.split(".").pop();
				switch(ext)
				{
					case 'xls':
						break;
					case 'xlsx':
						break;
					default:
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Upload Casesheets', 
							message:  'This is not an allowed file type.', 
							timeout:   2500 
						});
						$('#file').val('');
				}
			}
			</script>
	
	
</head>
<body>
	<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Upload Casesheets</h4>     
				</div>
				<form id="requestForm" name="requestForm" action="FileUploadSheetAction.do" method="post" enctype="multipart/form-data" >
					<table width="100%" border="0">
						<tr>
									<td>Location<span class="mandatory">*</span></td>
								<td>  <select type="text" name="locationID" id="locationID" style="background-color: #ECF6C3;" class="input_field_mdropdown validate[required]" required >
									<option value=''>Select</option>
									<option value='1002'>JIMS College</option>
									<option value='1003'>JIMS Hospital</option>
								</select>
							    </td>
								<td class="fileUpload btn">
			                        <a href="#" onclick="downloadSampleTemplate('downloadSampleExcelTemplate')">Sample Template</a> &nbsp;&nbsp;
		                        </td>
								<td><label for="id_excel">Excel: </label><span class="mandatory">*</span></td>
								<td class="fileUpload btn">
								<input type="file" name="file" id="file" class="input_field_mdropdown validate[required]" onchange='validator(this.value)' />
									<input type='submit' id='saveExcel' name='saveExcel' value='Export' onclick="set('saveFromExcelSheet');">
								</td>
								</tr><tr>
						 </tr>
					</table>	
					<div id="demo_jui">
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" id="photVal" name="photVal"/>
							<input type="hidden" name="transcationName" id="transcationName" value="FileUploadSheetTemplate"/>
					<td><input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' /></td>
					
					</div>
					
					</form>
				</div>
				</div>
			
</body>
</html>