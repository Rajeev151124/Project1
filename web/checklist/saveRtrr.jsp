<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.RefrigeratorTemperatureRecordingTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.RefrigeratorTemperatureRecordingTbl" scope="page" />
<script type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Refrigerator Temperature Recording Register ::..</title>
	    <script>
		

$(function(){
				$('#refrDate').datepicker({ 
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
			function shiftTypeFunc(){
				var sVal=document.getElementById('shftTime').value;
				if(sVal=="7:00 AM"){
					//alert("7");
					 	$("select[name='shftType'] option[value='A']").attr("selected", true);
				}else if(sVal=="3:00 PM"){
					//alert("3");
					$("select[name='shftType'] option[value='B']").attr("selected", true);
				}else if(sVal=="11:00 PM"){
					$("select[name='shftType'] option[value='C']").attr("selected", true);
				}else{
					$("select[name='shftType'] option[value='']").attr("selected", true);
				}
				//alert("shifttype"+sVal);
			}
			function shiftTimeFunc(){
				var sTval =document.getElementById('shftType').value;
				if(sTval=="A"){
					$("select[name='shftTime'] option[value='7:00 AM']").attr("selected", true);
				}else if(sTval=="B"){
					//alert("3");
					$("select[name='shftTime'] option[value='3:00 PM']").attr("selected", true);
				}else if(sTval=="C"){
					//alert("3");
					$("select[name='shftTime'] option[value='11:00 PM']").attr("selected", true);
				}else{
					$("select[name='shftTime'] option[value='']").attr("selected", true);
				}
			}
			function loadValues() {
				<%	if(request.getAttribute("RefrigeratorTemperatureRecordingBean") != null) {
					form =(RefrigeratorTemperatureRecordingTbl)request.getAttribute("RefrigeratorTemperatureRecordingBean"); %>
					
					document.getElementById('refrigeratorTempId').value='<%=form.getRefrigeratorTempId()%>';
					<%if(form.getMasterLocationTbl()!=null){%>
						document.getElementById('locationId').value='<%=form.getMasterLocationTbl().getLocationId()%>';
					<%}%>
					<%if(form.getRefrDate()!=null){%>
						document.getElementById('refrDate').value='<%=sdf.format(form.getRefrDate())%>';
					<%}%>
					<%if(form.getShftTime()!=null){%>
						document.getElementById('shftTime').value='<%=form.getShftTime()%>';
					<%}%>
					<%if(form.getTemp()!=null){%>
						document.getElementById('temp').value='<%=form.getTemp()%>';
					<%}%>
					<%if(form.getRemarks()!=null){%>
						document.getElementById('remarks').value='<%=form.getRemarks().replaceAll("\\r\\n|\\r|\\n", " ")%>';
					<%}%>
					<%if(form.getNsgName()!=null){%>
						document.getElementById('nsgName').value='<%=form.getNsgName()%>';
					<%}%>
					<%if(form.getShftType()!=null){%>
						document.getElementById('shftType').value='<%=form.getShftType()%>';
					<%}%>
					<%if(form.getCmoName()!=null){%>
						document.getElementById('cmoName').value='<%=form.getCmoName()%>';
					<%}%>
					
				<%}%>
			}
				$(document).ready(function() {

				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' Refrigerator Temperature Recording', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
			 var today = new Date();
				loadValues();
				var  months = ["January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"];
var d = new Date();
var monthName=months[d.getMonth()];
document.getElementById("yearFetch").innerHTML = monthName+"/"+today.getFullYear();
			});
			
			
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
					<h3>Refrigerator Temperature Recording Register - <span id="yearFetch"></span> </h3>    
				</div>
				<form name="saveForm" id="saveForm" action="saveRtrrAction.do" method="post">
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
					<tr>
						<td align="left">Location<span class="mandatory">*</span></td>
							<td align="left">
									<select id="locationId" name="locationId" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
						<% 			try {
										Hashtable ht		= 	util.getLocationList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										if(listOfIds != null && listOfIds.size()>0){
											int listOfIdsSize	=	listOfIds.size();
											for(int i=0;i<listOfIdsSize;i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>				 
							<%				}
										}ht.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							</tr>
						<% 	Date d= new Date();
								String currDate=sdf.format(d);%>
							<tr>
									<td align="left" valign="middle" ><h4>Date :</h4></td>
									<td><input type="text"  id="refrDate" name="refrDate" readOnly style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium " value="<%=currDate%>" / ></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Shift Time :</h4></td>
									<td>
										<select id="shftTime" name="shftTime" onchange="shiftTypeFunc()" class="input_field_medium validate[required]">
											<option value="">select</option>
											<option value="7:00 AM">7:00 AM</option>
											<option value="3:00 PM">3:00 PM</option>
											<option value="11:00 PM">11:00 PM</option>
										</select>
									</td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Temperature</h4></td>
									<td><input type="text"  id="temp" name="temp" style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium " / > <sup>O</sup>C</td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Remarks :</h4></td>
									<td ><textarea  id="remarks" name="remarks" style="text-transform:capitalize;height:52px;width:305px;" class="input_field_medium " / ></textarea></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Sign Of Nsg Officer :</h4></td>
									<td><input type="text"  id="nsgName" name="nsgName" style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium " / ></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Shift Type :</h4></td>
									<td>
										<select id="shftType" name="shftType" onchange="shiftTimeFunc()" class="input_field_medium validate[required]">
											<option value="">select</option>
											<option value="A">A</option>
											<option value="B">B</option>
											<option value="C">C</option>
										</select>
									</td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>CMO/MO Name :</h4></td>
									<td><input type="text"  id="cmoName" name="cmoName" style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium " / ></td>
							</tr>
							
						
						<tr>
							<th class="tblFooters" align="right" colSpan="9">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
										<input name="update" type="submit" value="Update" id="update" onclick="set('updateRtrr');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('saveRtrr');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="refrigeratorTempId" id="refrigeratorTempId"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    	</table>
				</form>
			
			</div>
		</div>
	</body>
</html>