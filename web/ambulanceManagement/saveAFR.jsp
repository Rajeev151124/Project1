<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.AmbulanceFuelRefillingTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.AmbulanceFuelRefillingTbl" scope="page" />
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
				$('#refillDate').datepicker({ 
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
			function loadValues() {
				<%	if(request.getAttribute("AmbulanceFuelRefillingTblBean") != null) {
					form =(AmbulanceFuelRefillingTbl)request.getAttribute("AmbulanceFuelRefillingTblBean"); %>
					
					document.getElementById('fuelRefillId').value='<%=form.getFuelRefillId()%>';
					
					<%if(form.getRefillDate()!=null){%>
						document.getElementById('refillDate').value='<%=sdf.format(form.getRefillDate())%>';
					<%}%>
					<%if(form.getVehicleNo()!=null){%>
						document.getElementById('vehicleNo').value='<%=form.getVehicleNo()%>';
					<%}%>
					<%if(form.getOpeningKms()!=null){%>
						document.getElementById('openingKms').value='<%=form.getOpeningKms()%>';
					<%}%>
					<%if(form.getClosingKms()!=null){%>
						document.getElementById('closingKms').value='<%=form.getClosingKms()%>';
					<%}%>
					<%if(form.getTotalKms()!=null){%>
						document.getElementById('totalKms').value='<%=form.getTotalKms()%>';
					<%}%>
					<%if(form.getFuelRefilled()!=null){%>
						document.getElementById('fuelRefilled').value='<%=form.getFuelRefilled()%>';
					<%}%>
					<%if(form.getRemarks()!=null){%>
						document.getElementById('remarks').value='<%=form.getRemarks().replaceAll("\\r\\n|\\r|\\n", " ")%>';
					<%}%>
					
				<%}%>
				calculateKms();
				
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
			
			//new caluculat code start here
			function calculateKms(){
			var text1 = document.getElementById("openingKms");
var text2 = document.getElementById("closingKms");
var text3 =  document.getElementById("totalKms");
   var openingKms = parseFloat(text1.value);
   if (isNaN(openingKms)) openingKms =0;
   var closingKms = parseFloat(text2.value);
   if (isNaN(closingKms)) closingKms = 0;
    var Total_number = parseFloat(text3.value);

console.log(closingKms+"+"+openingKms);

	  var result =  closingKms - openingKms;
   
   document.getElementById("totalKms").value = result;
   if( openingKms > closingKms ){
  // alert("Please give big value");
  document.getElementById("disToggle").style.display ='block';
  document.querySelector(".buttonDis").disabled = true;
   openingKms = parseFloat('');
   closingKms = parseFloat('');
   Total_number = parseFloat('');
   //return false;
   }else{
  document.getElementById("disToggle").style.display ='none';
  document.querySelector(".buttonDis").disabled = false;
   }
  
   
 
   
			}
			//new caluculat code end here
			
			// function calculateKms(){
			
				 // var openingKms = parseInt(document.getElementById("openingKms").value);
				 // var closingKms = parseInt(document.getElementById("closingKms").value);
				 // verify();
				 // var result = closingKms - openingKms;
				// alert(result);
				 // if(result>0)
				 // document.getElementById("totalKms").value = result;
			// }
			
			
			
			
			// function verify(){
				 // var openingKms = parseInt(document.getElementById("openingKms").value);
				 // var closingKms = parseInt(document.getElementById("closingKms").value);
				 // if(openingKms>closingKms){
					 // alert("Opening Kms Should be less than Closing Kms");
					 // document.getElementById("openingKms").value='';
					 // document.getElementById("closingKms").value='';
					 // document.getElementById("totalKms").value='';
					 
				 // }
			// }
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
					<h3>Ambulance Fuel Refilling  </h3>    
				</div>
				<form name="saveForm" id="saveForm" action="saveAFRAction.do" method="post">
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
									<td align="left" valign="middle" ><h4>Date<span class='mandatory'>*</span> :</h4></td>
									<td><input type="text"  id="refillDate" name="refillDate"  required readonly="readonly"style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium " value="<%=currDate%>" / ></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Vehicle No</h4></td>
									<td><input type="text"  id="vehicleNo" name="vehicleNo" required style="text-transform:uppercase;height:36px;width:180px;" class="input_field_medium " / ></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Opening Kms<span class='mandatory'>*</span> :</h4></td>
									<td><input oninput="calculateKms()" type="text"  id="openingKms" name="openingKms" required style="text-transform:capitalize;height:36px;width:180px;"  class="input_field_medium validate[required,custom[amount]]" / ></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Closing Kms<span class='mandatory'>*</span> :</h4></td>
									<td><input oninput="calculateKms()" type="text"  id="closingKms" name="closingKms" required style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium validate[required,custom[amount]]" / >
									<div style="color:red;display:none;" id="disToggle">Opening Kms Should be less than Closing Kms</div></td>
							</tr>
								<tr>
									<td align="left" valign="middle" ><h4>Total Kms :</h4></td>
									<td><input type="text"  id="totalKms" name="totalKms"  readonly style="text-transform:capitalize;height:36px;width:180px;" onclick="calculateKms()" onkeydown="calculateKms()" onkeyup="calculateKms()" class="input_field_medium " / ></td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Fuel Refilled<span class='mandatory'>*</span> :</h4></td>
									<td><input type="text"  id="fuelRefilled" name="fuelRefilled" required style="text-transform:capitalize;height:36px;width:180px;" class="input_field_medium validate[required,custom[amount]]" / > (in Ltr's)</td>
							</tr>
							<tr>
									<td align="left" valign="middle" ><h4>Remarks :</h4></td>
									<td ><textarea  id="remarks" name="remarks" style="text-transform:capitalize;height:52px;width:305px;" class="input_field_medium " / ></textarea></td>
							</tr>
						
							
							
						
						<tr>
							<th class="tblFooters" align="right" colSpan="9">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
										<input name="update" class="buttonDis" type="submit" value="Update" id="update" onclick="set('saveAfr');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValuess();"/>
		<%							}
								}else {   	%>
									<input name="save" class="buttonDis" type="submit" id="save" value="Save" onclick="set('saveAfr');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="loadValuess();"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="fuelRefillId" id="fuelRefillId"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    	</table>
				</form>
			
			</div>
		</div>
		
	</body>
</html>