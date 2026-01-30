<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.MedicalCertificateTbl"%>
<%@ page import="java.util.Date"%>
<link type="text/css" rel="stylesheet" href="css/clinicalBeds.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
		<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script src="autocompleteManager/jquery-1.8.3.js"></script>    
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
		<script type="text/javascript" src="webcam_files/jquery.js"></script>
		<script type="text/javascript" src="webcam_files/prettify.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
	
<jsp:useBean id="form" class="com.cgsl.neura.bean.MedicalCertificateTbl" scope="page" />


<html>
	<head>
	<style>
		  .pointerEvents{
			pointer-events:none !important;
			}
    </style>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
	 <script> 
	 <%
		TokenProcessor tp		=	TokenProcessor.getInstance();
	   
	    SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
     tp.saveToken(request);
		Utility util = Utility.getInstance();
	%>
	
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
              $('.addPointerEvents').removeClass('pointerEvents');
		 	    }, 3000);
				document.saveForm.dispatch.value=target;
				
			}
		
		$(function(){
				$('#dob').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			});
			
            function printFile(mcId){
			window.open('studentMedicalCertificatePrint.jsp?mcId='+mcId,'width=700,height=500,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
					
		    }
	 
			$(document).ready(function() {
				
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' STUDENT MEDICAL CERTIFICATE', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
                <%if(request.getAttribute("mcId") != null) {
						String mcId 	=	(String) request.getAttribute("mcId");   	%>
						printFile('<%=mcId%>')
			 <% } %>
			});
			
			</script>
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>STUDENT MEDICAL CERTIFICATE</h3>  
				</div>
		<form name="saveForm" id="saveForm" action="studentMedicalCertificateAction.do" method="post" style="margin:10px">
				
				
				<!-- header logo and banner start here -->
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: none">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%" style="display: none;">
									<tr>
										<td width="100%"><div align="left" id="innerOpdDiv">
										<img  align="left" src="images/pdf/MRPL-Header.jpg" style="margin:5px; width:100%;"></div></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
				<!-- header logo and banner end here -->
				<h3 align="left"></h3>
				<table width="80%" border="0" cellspacing="1" style="font-size:20px">
				<tr>
				<td>Name of the Student<span class="mandatory">*</span></td>
				<td><input type="text" id="stdName" name="stdName" class="input_field_medium validate[required]"/></td>
				<td>
				<select id="rel" name="rel">
				<option value="">SELECT</option>
				<option value="Daughter">DAUGHTER</option>
				<option value="Son">SON</option>
				</select> Of
				</td>
				<td><input type="text" id="relName" name="relName" class="input_field_medium"/></td>
				</tr>
				
				<tr>
				<td>Date Of Birth</td>
				<td><input type="text" id="dob" name="dob" class="datepicker input_field_medium"/></td>
				</tr>
				<tr>
				<td>Identification Mark</td>
				<td><textarea id="idMark" name="idMark" cols="15" rows="3" class="input_field_medium"></textarea>
				</tr>
				</table>
				<table >
				<tr><td ><h3><u>DECLARATION TO FITNESS</u></h3></td></tr>
				</table>
				<table width="50%">
				<tr>
				<td>Observation</td>
				<td>Remarks</td>
				</tr>
				<tr>
				<td>Able to distinguish with each eye at a <br>distance of 25 meters in good day light<br>(with glasses if worn)</td>
				<td><textarea id="rMark1" name="rMark1" cols="20" rows="3"></textarea></td>
				</tr>
				<tr>
				<td>Readily distinguishes the pigmentary colours red and green</td>
				<td><textarea id="rMark2" name="rMark2" cols="20" rows="3"></textarea></td>
				</tr>
				<tr>
				<td>Hearing ability</td>
				<td><textarea id="rMark3" name="rMark3" cols="20" rows="3"></textarea></td>
				</tr>
				<tr>
				<td>Any other disease or disability</td>
				<td><textarea  id="rMark4" name="rMark4" cols="20" rows="3"></textarea></td>
				</tr>
				<tr>
				<td>Blood Group </td>
								<td><select name="bloodGroup" id="bloodGroup" class="input_field_mdropdown">
									<option  value="">Select</option>
									<option  value="A+ve"> A+ve</option>
									<option  value="A-ve"> A-ve</option>
									<option  value="AB+ve"> AB+ve</option>
									<option  value="AB-ve"> AB-ve</option>
									<option  value="B+ve"> B+ve</option>
									<option  value="B-ve"> B-ve</option>
									<option  value="O+ve"> O+ve</option>
									<option  value="O-ve"> O-ve</option>
									<option  value="Unknown"> Unknown</option>
										 
									</select>									</td>
				</tr>
				</table>
			
						
						<table width="100%" border="0" cellspacing="2" style="font-size:20px">
				<tr>
						<th class="tblFooters" align="right" colSpan="4">
								<%	if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
							<td>	<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('studentMedicalCertificate');"/></td>
							<td><input type="button" id="preview" name="preview" value="Print"  onClick="openPrintPage()"/></td>
									<%	}
									}else {   	%>
							<td>	<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('studentMedicalCertificate');"/></td>

									<% 	}  %>
							<input type="hidden" name="dispatch" id="dispatch"/> 
							<input type="hidden" name="mcId" id="mcId"/> 
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						</th>  
					</tr>
				</table>					
		</form>
				
	</div>
	</div>
	</body>
</html>