<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.OxygenCheckingStatusTbl1"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.OxygenCheckingStatusTbl1" scope="page" />
<script type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Oxygen Checking Status OHC ::..</title>
	    <script>
		const monthNames = ["January", "February", "March", "April", "May", "June",
  "July", "August", "September", "October", "November", "December"
];
const d = new Date();

$(function(){
				$('#dateOfOxy').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			   
			});
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
		    SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		    SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
            tp.saveToken(request);
            Utility util = Utility.getInstance();
		%>
			function set(target) {
				document.saveForm.dispatch.value=target;
				
			}
			$(document).ready(function() {

				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				<%	if(request.getAttribute("oxygenStatusBean") != null) {
					form =(OxygenCheckingStatusTbl1)request.getAttribute("oxygenStatusBean"); %>
					
					document.getElementById('oxygenId').value='<%=form.getOxygenIdOHC1()%>';
					
					<%if(form.getOxygenDate()!=null){%>
						document.getElementById('dateOfOxy').value='<%=sdf.format(form.getOxygenDate())%>';
					<%}%>
					<%if(form.getReadingAmbulanceCylinder1()!=null){%>
						document.getElementById('radAmCy1').value='<%=form.getReadingAmbulanceCylinder1().replaceAll("\\r\\n|\\r|\\n", " ")%>';
					<%}%>
					<%if(form.getReadingAmbulanceCylinder2()!=null){%>
						document.getElementById('radAmCy2').value='<%=form.getReadingAmbulanceCylinder2().replaceAll("\\r\\n|\\r|\\n", " ")%>';
					<%}%>
					<%if(form.getOhcCylinder1()!=null){%>
						document.getElementById('ohcCy1').value='<%=form.getOhcCylinder1().replaceAll("\\r\\n|\\r|\\n", " ")%>';
					<%}%>
					<%if(form.getOhcCylinder2()!=null){%>
						document.getElementById('OhcCy2').value='<%=form.getOhcCylinder2().replaceAll("\\r\\n|\\r|\\n", " ")%>';
					<%}%>
					<%if(form.getPortableLifeKit()!=null){%>
						document.getElementById('portaLif2').value='<%=form.getPortableLifeKit().replaceAll("\\r\\n|\\r|\\n", " ")%>';
					<%}%>
					<%if(form.getNursingOfficerName()!=null){%>
						document.getElementById('nurOff').value='<%=form.getNursingOfficerName().replaceAll("\\r\\n|\\r|\\n", " ")%>';
					<%}%>
					<%if(form.getCmoMoName()!=null){%>
						document.getElementById('cmoName').value='<%=form.getCmoMoName().replaceAll("\\r\\n|\\r|\\n", " ")%>';
					<%}%>
					
				<%}%>
				
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' Oxygen Status Details', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				
			});
			function emptyCheck(){
if (!document.getElementById("radAmCy1").value &&
!document.getElementById("radAmCy2").value &&
!document.getElementById("ohcCy1").value &&
!document.getElementById("OhcCy2").value &&
!document.getElementById("portaLif2").value &&
!document.getElementById("nurOff").value &&
!document.getElementById("cmoName").value )
					{
					event.preventDefault();
					alert('Please select at least one TextBox.');
				}}
		function loadValuess(){
		location.reload();
	}
		</script>
		<style>
			.midTable tr:first-child td{
				font-size: 14px !important;
				font-weight: bold;
			}
			.midTable tr th,.midTable tr td{
				padding: 5px;

			}
			.midTable tr th:first-child,.midTable tr td:first-child{
max-width: 50px !important;
			}
			.midTable tr th input,.midTable tr td input{
				max-width: 150px !important;
			}
			.midTable tr th:first-child input,.midTable tr td:first-child input{
				max-width: 50px !important;
			}
		</style>
	</head>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Oxygen Cylinders Filling Checklist - Hospital  <!--<script>document.write(monthNames[d.getMonth()])</script>--> </h3>    
				</div>
				<form name="saveForm" id="saveForm" action="oxygenCylindersFillingClOhc1Action.do" method="post">
				<!-- header logo and banner start here -->
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%" style="display: none;">
									<tr>
										<td width="100%"><div align="left" id="innerOpdDiv">
										<img  align="left" src="images/pdf/MRPL-Header.jpg" style="margin:5px  5px 0; width:100%;"></div></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
				
				<br>
					<table width="100%" border="0" cellspacing="0" cellpadding="0" style="" class="midTable">
						<% 	Date d= new Date();
								String currDate=sdf.format(d);%>
							<tr>
									<td align="left" valign="middle" ><h4>Date :</h4></td>
									<td><input type="text"  id="dateOfOxy" name="dateOfOxy" readOnly style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium " value="<%=currDate%>" / ></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Central Oxygen Cylinder #1 :</h4></td>
									<td ><textarea  id="radAmCy1" name="radAmCy1" style="text-transform:capitalize;height:52px;width:305px;" class="input_field_medium " / ></textarea></td>
							</tr>
							
							<tr>
									<td align="left" valign="middle" ><h4>Central Oxygen Cylinder #2 :</h4></td>
									<td ><textarea  id="radAmCy2" name="radAmCy2" style="text-transform:capitalize;height:52px;width:305px;" class="input_field_medium " / ></textarea></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Portable Oxygen Cylinder #1 :</h4></td>
									<td ><textarea  id="ohcCy1" name="ohcCy1" style="text-transform:capitalize;height:52px;width:305px;" class="input_field_medium " / ></textarea></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Portable Oxygen Cylinder #2 :</h4></td>
									<td ><textarea  id="OhcCy2" name="OhcCy2" style="text-transform:capitalize;height:52px;width:305px;" class="input_field_medium " / ></textarea></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Ambulance Oxygen Cylinder #1 :</h4></td>
									<td ><textarea  id="portaLif2" name="portaLif2" style="text-transform:capitalize;height:52px;width:305px;" class="input_field_medium " / ></textarea></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Nursing Officer Name :</h4></td>
									<td><input type="text"  id="nurOff" name="nurOff" style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium " / ></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>CMO/MO Name :</h4></td>
									<td><input type="text"  id="cmoName" name="cmoName" style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium " / ></td>
							</tr>
							
						
						<tr>
							<th class="tblFooters" align="right" colSpan="10">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
										<input name="update" type="submit" value="Update" id="Update" onclick="set('update1');emptyCheck();"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValuess();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('saveOxygen1');emptyCheck();"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="loadValuess();"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="oxygenId" id="oxygenId"/> 
								<input type="hidden" name="dateBox" id="dateBox"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    	</table>
				</form>
			
			</div>
		</div>
	</body>
</html>