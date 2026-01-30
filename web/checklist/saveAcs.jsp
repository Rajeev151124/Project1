<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.AmbulanceConditionTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.AmbulanceConditionTbl" scope="page" />

<html>
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Ambulance ::..</title>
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
			
			
			function openPrintPage(){
		
					window.open('Ambulanceprint.jsp?ambulanceId='+document.getElementById('ambulanceId').value,'Clinical Record','toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=835, height=450');
		
	}
			
			
			function HistiryYES() {
				if(document.getElementById("OKL1").checked){
					document.getElementById("field1").value="Ok";	
				}if(document.getElementById("Not_OkL1").checked){
					document.getElementById("field1").value="No";
				}
				if(document.getElementById("OKL2").checked){
					document.getElementById("field2").value="Ok";	
				}if(document.getElementById("Not_OkL2").checked){
					document.getElementById("field2").value="No";
				}
				if(document.getElementById("OKL4").checked){
					document.getElementById("field4").value="Ok";	
				}if(document.getElementById("Not_OkL4").checked){
					document.getElementById("field4").value="No";
				}
				if(document.getElementById("OKL5").checked){
					document.getElementById("field5").value="Ok";	
				}if(document.getElementById("Not_OkL5").checked){
					document.getElementById("field5").value="No";
				}
				if(document.getElementById("OKL6").checked){
					document.getElementById("field6").value="Ok";	
				}if(document.getElementById("Not_OkL6").checked){
					document.getElementById("field6").value="No";
				}
				if(document.getElementById("OKL7").checked){
					document.getElementById("field7").value="Ok";	
				}if(document.getElementById("Not_OkL7").checked){
					document.getElementById("field7").value="No";
				}
				if(document.getElementById("OKL8").checked){
					document.getElementById("field8").value="Ok";	
				}if(document.getElementById("Not_OkL8").checked){
					document.getElementById("field8").value="No";
				}
				if(document.getElementById("OKL9").checked){
					document.getElementById("field9").value="Ok";	
				}if(document.getElementById("Not_OkL9").checked){
					document.getElementById("field9").value="No";
				}
				if(document.getElementById("OKL10").checked){
					document.getElementById("field10").value="Ok";	
				}if(document.getElementById("Not_OkL10").checked){
					document.getElementById("field10").value="No";
				}
				if(document.getElementById("OKL11").checked){
					document.getElementById("field11").value="Ok";	
				}if(document.getElementById("Not_OkL11").checked){
					document.getElementById("field11").value="No";
				}
				if(document.getElementById("OKL12").checked){
					document.getElementById("field12").value="Ok";	
				}if(document.getElementById("Not_OkL12").checked){
					document.getElementById("field12").value="No";
				}
				if(document.getElementById("OKLR19").checked){
					document.getElementById("field13").value="Ok";	
				}if(document.getElementById("Not_OkLR19").checked){
					document.getElementById("field13").value="No";
				}
				
			}
			
				function loadValues() {
			<%	if(request.getAttribute("floorCodeFormBean") != null) {
					form =(AmbulanceConditionTbl)request.getAttribute("floorCodeFormBean");%> 
					
				document.getElementById("ambulanceId").value='<%=form.getAmbulanceId()%>';
				//document.getElementById("save").value='Update';
				//document.getElementById("preview").style.display='table-row';	
				<%		}if(form.getAmbulanceDate()!=null)	{%>
						document.getElementById('dateBox').value='<%=sdf.format(form.getAmbulanceDate())%>'; 
						
				<%}%>
				
				<%if(form!=null && form.getConditionOfBreak()!=null){%>
					document.getElementById("okLT1").value='<%=form.getConditionOfBreak()%>';
				<%}%>
				<%if(form!=null && form.getActFlagOne()!=null && form.getActFlagOne().equals("Ok")){%>
				document.getElementById("OKL1").checked = true;
				document.getElementById("field1").value="Ok";	
				<%}else{%>
				<%if(form!=null && form.getActFlagOne()!=null && form.getActFlagOne().equals("No")){%>
				document.getElementById("Not_OkL1").checked = true;
				document.getElementById("field1").value="No";
				<%}%>
				
				<% }%>
				<%if(form!=null && form.getConditionOfEmergency()!=null){%>
					document.getElementById("okLT2").value='<%=form.getConditionOfEmergency()%>';
				<%}%>
				<%if(form!=null && form.getActFlagTwo()!=null && form.getActFlagTwo().equals("Ok")){%>
				document.getElementById("OKL2").checked = true;
				document.getElementById("field2").value="Ok";	
				<%}else{%>
				<%if(form!=null && form.getActFlagTwo()!=null && form.getActFlagTwo().equals("No")){%>
				document.getElementById("Not_OkL2").checked = true;
				document.getElementById("field2").value="No";	
				<%}%>
				<% }%>
				<%if(form!=null && form.getConditionOfBattery()!=null){%>
					document.getElementById("okLT4").value='<%=form.getConditionOfBattery()%>';
				<%}%>
				<%if(form!=null && form.getActFlagThre()!=null && form.getActFlagThre().equals("Ok")){%>
				document.getElementById("OKL4").checked = true;
				document.getElementById("field4").value="Ok";
				
				<%}else{%>
				<%if(form!=null && form.getActFlagThre()!=null && form.getActFlagThre().equals("No")){%>
				document.getElementById("Not_OkL4").checked = true;
				document.getElementById("field4").value="No";
				<%}%>
				<% }%>
				<%if(form!=null && form.getConditionOfHeadLights()!=null){%>
					document.getElementById("okLT5").value='<%=form.getConditionOfHeadLights()%>';
				<%}%>
				<%if(form!=null && form.getActFlagFour()!=null && form.getActFlagFour().equals("Ok")){%>
				document.getElementById("OKL5").checked = true;
				document.getElementById("field5").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagFour()!=null && form.getActFlagFour().equals("No")){%>
				document.getElementById("Not_OkL5").checked = true;
				document.getElementById("field5").value="No";
				<% }%>
				<% }%>
				<%if(form!=null && form.getConditionOfAirpressure()!=null){%>
					document.getElementById("okLT6").value='<%=form.getConditionOfAirpressure()%>';
				<%}%>
				<%if(form!=null && form.getActFlagFive()!=null && form.getActFlagFive().equals("Ok")){%>
				document.getElementById("OKL6").checked = true;
				document.getElementById("field6").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagFive()!=null && form.getActFlagFive().equals("No")){%>
				document.getElementById("Not_OkL6").checked = true;
				document.getElementById("field6").value="No";
				<% }%>
				<% }%>
				<%if(form!=null && form.getConditionOfSpareTyre()!=null){%>
					document.getElementById("okLT7").value='<%=form.getConditionOfSpareTyre()%>';
				<%}%>
				<%if(form!=null && form.getActFlagSix()!=null && form.getActFlagSix().equals("Ok")){%>
				document.getElementById("OKL7").checked = true;
				document.getElementById("field7").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagSix()!=null && form.getActFlagSix().equals("No")){%>
				document.getElementById("Not_OkL7").checked = true;
				document.getElementById("field7").value="No";
				<% }%>
				<% }%>
				<%if(form!=null && form.getConditionOfWipers()!=null){%>
					document.getElementById("okLT8").value='<%=form.getConditionOfWipers()%>';
				<%}%>
				<%if(form!=null && form.getActFlagSev()!=null && form.getActFlagSev().equals("Ok")){%>
				document.getElementById("OKL8").checked = true;
				document.getElementById("field8").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagSev()!=null && form.getActFlagSev().equals("No")){%>
				document.getElementById("Not_OkL8").checked = true;
				document.getElementById("field8").value="No";
				<% }%>
				<%}%>
				<%if(form!=null && form.getDieselInTankFull()!=null){%>
					document.getElementById("okLT9").value='<%=form.getDieselInTankFull()%>';
				<%}%>
				
				<%if(form!=null && form.getActFlagEigh()!=null && form.getActFlagEigh().equals("Ok")){%>
				document.getElementById("OKL9").checked = true;
				document.getElementById("field9").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagEigh()!=null && form.getActFlagEigh().equals("No")){%>
				document.getElementById("Not_OkL9").checked = true;
				document.getElementById("field9").value="No";
				<% }%>
				<% }%>
				<%if(form!=null && form.getEngineOilLevel()!=null){%>
					document.getElementById("okLT10").value='<%=form.getEngineOilLevel()%>';
				<%}%>
				<%if(form!=null && form.getActFlagNine()!=null && form.getActFlagNine().equals("Ok")){%>
				document.getElementById("OKL10").checked = true;
				document.getElementById("field10").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagNine()!=null && form.getActFlagNine().equals("No")){%>
				document.getElementById("Not_OkL10").checked = true;
				document.getElementById("field10").value="No";
				<% }%>
				<% }%>
				<%if(form!=null && form.getWaterCoolantLevel()!=null){%>
					document.getElementById("okLT11").value='<%=form.getWaterCoolantLevel()%>';
				<%}%>
				<%if(form!=null && form.getActFlagTen()!=null && form.getActFlagTen().equals("Ok")){%>
				document.getElementById("OKL11").checked = true;
				document.getElementById("field11").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagTen()!=null && form.getActFlagTen().equals("No")){%>
				document.getElementById("Not_OkL11").checked = true;
				document.getElementById("field11").value="No";
				<% }%>
				<% }%>
				<%if(form!=null && form.getAC()!=null){%>
					document.getElementById("okLT12").value='<%=form.getAC()%>';
				<%}%>
				<%if(form!=null && form.getActFlagElev()!=null && form.getActFlagElev().equals("Ok")){%>
				document.getElementById("OKL12").checked = true;
				document.getElementById("field12").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagElev()!=null && form.getActFlagElev().equals("No")){%>
				document.getElementById("Not_OkL12").checked = true;
				document.getElementById("field12").value="No";
				<% }%>
				<% }%>
				<%if(form!=null && form.getRemarks()!=null){%>
					document.getElementById("okLTR19").value='<%=form.getRemarks()%>';
				<%}%>
				<%if(form!=null && form.getActFlagTwe()!=null && form.getActFlagTwe().equals("Ok")){%>
				document.getElementById("OKLR19").checked = true;
				document.getElementById("field13").value="Ok";
				<%}else{%>
				<%if(form!=null && form.getActFlagTwe()!=null && form.getActFlagTwe().equals("No")){%>
				document.getElementById("Not_OkLR19").checked = true;
				document.getElementById("field13").value="No";
				<% }%>
				<% }%>
				
				<%if(form!=null && form.getAmbulanceDriver()!=null){%>
					document.getElementById("temBox").value='<%=form.getAmbulanceDriver()%>';
				
			<%}%>		
			
			<%if(form!=null && form.getMedicalOfficer()!=null){%>
					document.getElementById("temBox1").value='<%=form.getMedicalOfficer()%>';
				
			<%}%>		
		}	 
			
			
			

			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' Ambulance', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});
			
			function resetfunction(){
				location.reload();
			}
		</script>
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Ambulance Condition Status Register </h3>    
				</div>
				<form name="saveForm" id="saveForm" action="saveAcsAction.do" method="post">
				
				
				<!-- header logo and banner start here -->
				<table>

					<table width="100%" border="0" cellspacing="0" cellpadding="0" style="" class="midTable">
						<tr><td>Date</td><td>:</td>
							<td>
								<input type="text"  name="dateBox"  id="dateBox" class="textBox dateBox" style="width: 200px !important;" placeholder="Date" />
					</td>
					
				</tr>
						<tr><td>Condition of Break (brake)System</td><td>:</td>
							<td>
							<section class="custom">
								<input type="radio" name="OKL1" id="OKL1" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL1">Ok</label>
								<input type="radio" name="OKL1" id="Not_OkL1" value="Not Ok" onclick="HistiryYES()" ><label class=" col" for="Not_OkL1">Not Ok</label>
							</section>
						</td>
						<td>
							<textarea name="okLT1" id="okLT1" cols="30" rows="3" maxlength="100"></textarea>
						</td>
					</tr>
						<tr><td>Condition of Emergency Siren/Horn</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL2" id="OKL2" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL2">Ok</label>
									<input type="radio" name="OKL2" id="Not_OkL2" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL2">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT2" id="okLT2" cols="30" rows="3" maxlength="100" ></textarea>
							</td>
					</tr>
						<tr><td>Condition of Battery</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL4" id="OKL4" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL4">Ok</label>
									<input type="radio" name="OKL4" id="Not_OkL4" value="Not Ok"  onclick="HistiryYES()"><label class=" col" for="Not_OkL4">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT4" id="okLT4" cols="30" rows="3" maxlength="100" ></textarea>
							</td>
					</tr>

				</tr>
				<tr><td>Condition of Head lights ,brake lights, indicator lights & tail lights</td><td>:</td>
					<td>
						<section class="custom">
							<input type="radio" name="OKL5" id="OKL5" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL5">Ok</label>
							<input type="radio" name="OKL5" id="Not_OkL5" value="Not Ok" onclick="HistiryYES()" ><label class=" col" for="Not_OkL5">Not Ok</label>
						</section>
					</td>
					<td>
						<textarea name="okLT5" id="okLT5" cols="30" rows="3" maxlength="100" ></textarea>
					</td>
			</tr>
						<tr>
							<td>Condition of Air pressure in the 4 tyres</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL6" id="OKL6" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL6">Ok</label>
									<input type="radio" name="OKL6" id="Not_OkL6" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL6">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT6" id="okLT6" cols="30" rows="3" maxlength="100" ></textarea>
							</td>
						</tr>
						<tr>
							<td>Condition of spare tyre </td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL7" id="OKL7" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL7">Ok</label>
									<input type="radio" name="OKL7" id="Not_OkL7" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL7">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT7" id="okLT7" cols="30" rows="3" maxlength="100" ></textarea>
							</td>
						</tr>
						<tr>
							<td>Condition of wipers</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL8" id="OKL8" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL8">Ok</label>
									<input type="radio" name="OKL8" id="Not_OkL8" value="Not Ok"  onclick="HistiryYES()"><label class=" col" for="Not_OkL8">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT8" id="okLT8" cols="30" rows="3" maxlength="100" ></textarea>
							</td>
						</tr>
						<tr>
							<td>Diesel in tank full /half/quarter</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL9" id="OKL9" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL9">Ok</label>
									<input type="radio" name="OKL9" id="Not_OkL9" value="Not Ok" onclick="HistiryYES()"><label class=" col" for="Not_OkL9">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT9" id="okLT9" cols="30" rows="3" maxlength="100" ></textarea>
							</td>
						</tr>
						<tr>
							<td>Engine Oil level/indicator</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL10" id="OKL10" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL10">Ok</label>
									<input type="radio" name="OKL10" id="Not_OkL10" value="Not Ok"  onclick="HistiryYES()"><label class=" col" for="Not_OkL10">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT10" id="okLT10" cols="30" rows="3" maxlength="100" ></textarea>
							</td>
						</tr>
						<tr>
							<td>Water/coolant level in Radiator</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL11" id="OKL11" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL11">Ok</label>
									<input type="radio" name="OKL11" id="Not_OkL11" value="Not Ok" onclick="HistiryYES()" ><label class=" col" for="Not_OkL11">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT11" id="okLT11" cols="30" rows="3" maxlength="100" ></textarea>
							</td>
						</tr>
						<tr>
							<td>AC</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKL12" id="OKL12" value="Ok" onclick="HistiryYES()"><label class="col" for="OkL12">Ok</label>
									<input type="radio" name="OKL12" id="Not_OkL12" value="Not Ok" onclick="HistiryYES()" ><label class=" col" for="Not_OkL12">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLT12" id="okLT12" cols="30" rows="3" maxlength="100" ></textarea>
							</td>
						</tr>
						

                        <tr>
							<td> Remarks</td><td>:</td>
							<td>
								<section class="custom">
									<input type="radio" name="OKLR19" id="OKLR19" value="Ok" onclick="HistiryYES()"><label class="col" for="OkLR19">Ok</label>
									<input type="radio" name="OKLR19" id="Not_OkLR19" value="Not Ok"  onclick="HistiryYES()"><label class=" col" for="Not_OkLR19">Not Ok</label>
								</section>
							</td>
							<td>
								<textarea name="okLTR19" id="okLTR19" cols="30" rows="3" maxlength="100" ></textarea>
							</td>
						</tr>
                        <tr>
							<td>Ambulance Driver</td><td>:</td>
							<td><input type="text" name="temBox" id="temBox" class="textBox" onkeypress="return checkQuote();" style="width: 200px !important;" /></td>
						</tr>
						<tr>
							<td style="text-align: left;">Medical Officer<td>:</td><td> <input type="text" id="temBox1"  onkeypress="return checkQuote();" name="temBox1" class="textBox" style="width: 200px !important;" /></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="4">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
										<input name="update" type="submit" value="Update" class="addPointerEvents" id="update" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="resetfunction();"/>
										<input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()" />
										
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('saveAmbulance1');"/>
									<input type="button" id="reset" name="reset" value="Reset" onclick="resetfunction();"/>
									
									
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								
								<input type="hidden" name="field1" id="field1"/>
								<input type="hidden" name="field2" id="field2"/>
								<input type="hidden" name="field4" id="field4"/>
								<input type="hidden" name="field5" id="field5"/>
								<input type="hidden" name="field6" id="field6"/>
								<input type="hidden" name="field7" id="field7"/>
								<input type="hidden" name="field8" id="field8"/>
								<input type="hidden" name="field9" id="field9"/>
								<input type="hidden" name="field10" id="field10"/>
								<input type="hidden" name="field11" id="field11"/>
								<input type="hidden" name="field12" id="field12"/>
								<input type="hidden" name="field13" id="field13"/>
								<input type="hidden" id="genDate"  name="genDate" value=""/>
					            <input type="hidden" id="genTime"  name="genTime" value=""/>
					            <input type="hidden" id="genBy"  name="genBy" value=""/>
								<input type="hidden" name="ambulanceId" id="ambulanceId"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    			
			    	</table>
				</form>
				
				 <script>
	
// datetime set start here
	var today = new Date();
var date = today.getDate()+'/'+(today.getMonth()+1)+'/'+today.getFullYear();
var time = today.getHours() + ":" + today.getMinutes() + ":" + today.getSeconds();
//var dateTime = date+' '+time;
var dateTime = date;
  document.getElementById("dateBox").value = dateTime;
  // datetime set end here
  $( function() {
    $( ".dateBox" ).datepicker({
      changeMonth: true,
      changeYear: true,
	  minDate: 0,
	  dateFormat: 'dd/mm/yy'
    });
    });
	function checkQuote() {
			if(event.keyCode ==13) {//enter key
				event.keyCode = 0;
				return false;
			}
		}
		</script>
			</div>
		</div>
	</body>
</html>