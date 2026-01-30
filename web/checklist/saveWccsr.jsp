<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.WaterCoolerCleaningTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.WaterCoolerCleaningTbl" scope="page" />
<script type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Oxygen Checking Status ::..</title>
	    <script>
		const monthNames = ["January", "February", "March", "April", "May", "June",
  "July", "August", "September", "October", "November", "December"
];
const d = new Date();

$(function(){
				$('#cleanedDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			   $('#nextDue').datepicker({ 
					minDate: new Date,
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
			function validateForm(event) {
    const field1 = document.getElementById('cleanedBy').value;
    const field2 = document.getElementById('nextDue').value;
    const field3 = document.getElementById('remarks').value;
    const field4 = document.getElementById('nsgSign').value;
    const field5 = document.getElementById('cmoName').value;
    if (!field1 && !field2 && !field3 && !field4 && !field5) {
		event.preventDefault();
        alert('Please select at least one field.');
		return;
    }
}
			function loadValues() {
				<%	if(request.getAttribute("WaterCoolerCleaningBean") != null) {
					form =(WaterCoolerCleaningTbl)request.getAttribute("WaterCoolerCleaningBean"); %>
					
					document.getElementById('waterCoolerId').value='<%=form.getWaterCoolerId()%>';
					
					<%if(form.getCleanedDate()!=null){%>
						document.getElementById('cleanedDate').value='<%=sdf.format(form.getCleanedDate())%>';
					<%}%>
					<%if(form.getCleanedBy()!=null){%>
						document.getElementById('cleanedBy').value='<%=form.getCleanedBy()%>';
					<%}%>
					<%if(form.getNextDue()!=null){%>
						document.getElementById('nextDue').value='<%=sdf.format(form.getNextDue())%>';
					<%}%>
					<%if(form.getRemarks()!=null){%>
						document.getElementById('remarks').value='<%=form.getRemarks().replaceAll("\\r\\n|\\r|\\n", " ")%>';
					<%}%>
					<%if(form.getNsgOfficerSign()!=null){%>
						document.getElementById('nsgSign').value='<%=form.getNsgOfficerSign()%>';
					<%}%>
					<%if(form.getCmoSign()!=null){%>
						document.getElementById('cmoName').value='<%=form.getCmoSign()%>';
					<%}%>
					
				<%}%>
			}
				$(document).ready(function() {

				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' Water Cooler Cleaning Details', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});
			
			
		</script>
		<script> document.getElementById('saveForm').addEventListener('submit', validateForm);</script>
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
					<h3>Water Cooler Cleaning Status - <script>document.write(monthNames[d.getMonth()])</script> </h3>    
				</div>
				<form name="saveForm" id="saveForm" action="saveWccsrAction.do" method="post">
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
									<td><input type="text"  id="cleanedDate" name="cleanedDate" readOnly style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium " value="<%=currDate%>" / ></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Cleaned By :</h4></td>
									<td><input type="text"  id="cleanedBy" name="cleanedBy" style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium " / ></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Next Due :</h4></td>
									<td><input type="text"  id="nextDue" name="nextDue" readOnly style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium " / ></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Remarks :</h4></td>
									<td ><textarea  id="remarks" name="remarks" style="text-transform:capitalize;height:52px;width:305px;" class="input_field_medium " / ></textarea></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Sign Of Nsg Officer :</h4></td>
									<td><input type="text"  id="nsgSign" name="nsgSign" style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium " / ></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>CMO/MO Name :</h4></td>
									<td><input type="text"  id="cmoName" name="cmoName" style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium " / ></td>
							</tr>
							
						
						<tr>
							<th class="tblFooters" align="right" colSpan="9">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
										<input name="update" type="submit" value="Update" id="update" onclick="set('updateWccsr');validateForm(event);"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('saveWccsr');validateForm(event);"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="waterCoolerId" id="waterCoolerId"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    	</table>
				</form>
			
			</div>
		</div>
	</body>
</html>