<%@page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.PatientUploadReportTbl" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%Utility util = Utility.getInstance();%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="physioForm" class="com.cgsl.neura.bean.PhysiotherapyTbl" scope="page" />
<html>
	<head>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="css/template.css"/>	
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<style>
			@page  
		{ 
			size: auto;   /* auto is the initial value */ 

			/* this affects the margin in the printer settings */ 
			margin: 25mm 10mm 15mm 10mm;
		} 
		#wrapper1 {
			background-color: #fff;
			border: 2px solid #ffffff;
			border-radius: 10px;
			box-shadow: 0 0 3px #aaaaaa;
			height: auto;
			min-height:100%;
			width: 100%;
		}
		TD{font-family: Tahoma; font-size: 13px;}
		tr.spaceUnder td {
			padding-top: 5px;
		}
		tr.spaceUnderHdr td {
			padding-top: 8px;
		}
		
		</style>
		
		<script>
		
		function textMessage(){
			
			 var url='patUploadReports.jsp?doc='+document.getElementById('doc').value+'&episodeId='+document.getElementById('episodeId').value;
			window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
			
		}
		$(document).ready(function () {
			 <%if(request.getParameter("doc")!=null){
				PatientUploadReportTbl risPat		=	(PatientUploadReportTbl)util.getObject("PatientUploadReportTbl", "patientUploadRptId", request.getParameter("doc"),0, 0);
				String patId=request.getParameter("doc");
				byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(risPat.getReports());
			%>
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			 <%}%>
		});
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			jQuery(document).bind("keyup keydown", function(e){
				if(e.ctrlKey && e.keyCode == 80){
					$('#preview').hide();
				}
			});
		</script>
	</head>
	<body>
	  <div id="content">
		<div id="wrapper1">
			<form  name="clinicalPhysiotherapyForm" id="clinicalPhysiotherapyForm" method="POST">
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%">
									<tr>
										<td><div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
										
									</tr>

								</table>
								<br><br>
								<table>
									<tr>
										<td align="right"></td>
										<td><div  id="imagePath" name="imagePath" align="center"><img id="photoCard" name="photoCard" width="1000" height="600"></div></td>
										<td align="right"></td>  
										<td ></td>
									</tr>
								<table>
				   </table> 
				</form>
			</div>
		</div>
	</body>
</html>