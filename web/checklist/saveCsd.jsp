<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.CovidScreenDetailsTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>

<script type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<jsp:useBean id="form" class="com.cgsl.neura.bean.CovidScreenDetailsTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
	    <script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
		   
		    SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
            tp.saveToken(request);
            Utility util = Utility.getInstance();
			byte[] Signature=null;
			EmpDetailsTbl empObj =null;
			UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			String empId = user.getEmpDetailsTbl().getEmployeeId().toString();
			// System.out.println(empId+"eeeeeeeeeeeee");
			String empTypeId			=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId().toString();
			// System.out.println(empTypeId+"aaaaaaaaaa");
			if(empTypeId.equals("") || empTypeId.equals("1086") || empTypeId.equals("1106") || empTypeId.equals("1039")){	
			empObj=(EmpDetailsTbl) util.getObject("EmpDetailsTbl","employeeId",empId,0,0l);
				// System.out.println(empObj);
				if(empObj!=null && empObj.getDigitalSignature()!=null){
						Signature=Base64.encodeBase64(empObj.getDigitalSignature());
							// System.out.println(Signature+"sigssssss");
				}
			}
		%>
		
		
			function openPrintPage() {
				var queryString 	= 	"";	 
				var csdId				= 	document.getElementById("csdId").value;	 
				queryString 		= 	queryString +"csdId="+csdId+"&";   
				MM_openBrWindow('csdreceipt.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
			}
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}
			}
			function set(target) {
				
				document.saveForm.dispatch.value=target;
				
			}
			
			function loadValues() {
			<%	if(request.getAttribute("covidDetailBean") != null) {
					form =(CovidScreenDetailsTbl)request.getAttribute("covidDetailBean"); %>
		
			
			document.getElementById('csdId').value='<%=form.getCovidDetailId()%>';
			
			<%if(form.getCovidDate()!=null)	{%>
						document.getElementById('screeningDate').value='<%=sdf.format(form.getCovidDate())%>'; 
						

					<%		}if (form.getPatName()!=null){%>
						document.getElementById('patName').value='<%=form.getPatName()%>';	
						
						<%		}if (form.getAge()!=null){%>
						document.getElementById('age').value='<%=form.getAge()%>';	
							<%		}
							
							if (form.getMobile()!=null){%>
						document.getElementById('mobileNo').value='<%=form.getMobile()%>';	
						
						<%		}	
						if (form.getAadharNo()!=null){%>
						document.getElementById('aadharNo').value='<%=form.getAadharNo()%>';	
						<%		}
						
						if (form.getLocalAddress()!=null){%>
						document.getElementById('locAddress').value='<%=form.getLocalAddress().replaceAll("\\r\\n|\\r|\\n", " ")%>';	
						<%		}
						
						if (form.getContractName()!=null){%>
						document.getElementById('conName').value='<%=form.getContractName()%>';	
						<%		}
						
							if (form.getSuperviserName()!=null){%>
						document.getElementById('supName').value='<%=form.getSuperviserName()%>';	
						<%		}
						
							if (form.getSupMobileNo()!=null){%>
						document.getElementById('supMob').value='<%=form.getSupMobileNo()%>';	
						<%		}
						
						
							if (form.getNewPass()!=null){%>
						document.getElementById('newPass').value='<%=form.getNewPass()%>';	
						<%		}
						
							if (form.getShutdown()!=null){%>
						document.getElementById('shutdown').value='<%=form.getShutdown()%>';	
						<%		}
						
						
							if (form.getSympamatic()!=null){%>
						document.getElementById('Symptomatic').value='<%=form.getSympamatic()%>';	
						<%		}
						
							if (form.getTravelHistory()!=null){%>
						document.getElementById('traHistory').value='<%=form.getTravelHistory().replaceAll("\\r\\n|\\r|\\n", " ")%>';	
						<%		} %>
				
						<%if(form.getRtpcrDetails()!=null && !form.getRtpcrDetails().equals("")){%>
								document.getElementById("rtPcrDet").value='<%=form.getRtpcrDetails().replaceAll("\\r\\n|\\r|\\n", " ")%>';	
						<%}%>
						<%if(form.getVaccineDetais()!=null && !form.getVaccineDetais().equals("")){%>
							document.getElementById("vacciDetails").value='<%=form.getVaccineDetais().replaceAll("\\r\\n|\\r|\\n", " ")%>';	
						<%}%>
						<%if(form.getGender()!=null && !form.getGender().equals("")){%>
							document.getElementById("gender").value='<%=form.getGender()%>';	
						<%}%>
						<%if(form.getLeaveType()!=null && !form.getLeaveType().equals("")){%>
							document.getElementById("leaveType").value='<%=form.getLeaveType()%>';	
						<%}%>
						<%if(form.getLeaveFrom()!=null && !form.getLeaveFrom().equals("")){%>
							document.getElementById("leaveFrom").value='<%=sdf.format(form.getLeaveFrom())%>';	
						<%}%>
						<%if(form.getLeaveTo()!=null && !form.getLeaveTo().equals("")){%>
							document.getElementById("leaveTo").value='<%=sdf.format(form.getLeaveTo())%>';	
						<%}%>
						<%if(form.getHeartRate()!=null && !form.getHeartRate().equals("")){%>
							document.getElementById("heartRate").value='<%=form.getHeartRate()%>';	
						<%}%>
						<%if(form.getSpO2()!=null && !form.getSpO2().equals("")){%>
							document.getElementById("spO2").value='<%=form.getSpO2()%>';	
						<%}%>
						<%if(form.getTemp()!=null && !form.getTemp().equals("")){%>
							document.getElementById("temp").value='<%=form.getTemp()%>';	
						<%}%>
						var sOff = <%=form.getSignOff()%>;
						if(sOff == 1){
						document.getElementById("update").disabled=true;
						document.getElementById("signOff").disabled=true;
						
						}else{
							document.getElementById("update").disabled=false;
						document.getElementById("signOff").disabled=false;
						
						}
						
			<%		}%>
							
		}	




		
			$(function(){
				
				//condition wise signOff button disabled code start here
var empTypeId=<%=user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId().toString()%>
		console.log(empTypeId);
		
		if(empTypeId == 1086 || empTypeId == 1106 || empTypeId == 1039){
			//console.log("empTypeId=== "+empTypeId);
			$("#signOff").css("display","inline-block");
			
			}else{
				//console.log(""else --- empTypeId=== "+empTypeId);
				
			$("#signOff").css("display","none");
			}
			
	//condition wise signOff button disabled code start here		
				
				$('#screeningDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			  /*  $('#leaveFrom').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			    $('#leaveTo').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   }); */
			   $('#leaveFrom').datepicker({
                                     //minDate:0,
                                        dateFormat: 'dd/mm/yy',
                                        changeMonth: true,
                                        changeYear: true,
                                         onClose: function (selectedDate, instance) {
                                             if (selectedDate != '') {
                           $("#leaveTo").datepicker("option", "minDate", selectedDate);
                        var date = $.datepicker.parseDate(instance.settings.dateFormat, selectedDate, instance.settings);
                                             date.setMonth(date.getMonth() + 12);
                                                  console.log(selectedDate, date);
                                                 $("#leaveTo").datepicker("option", "maxDate", date);
                }
           }});
                                        $('#leaveTo').datepicker({
											 minDate:0,
                                        maxDate:  new Date,
                                        dateFormat: 'dd/mm/yy',
                                        changeMonth: true,
                                        changeYear: true,
                                         onClose: function () {
                                         $("#leaveFrom").datepicker("option");
                                    }
                                });
			});

			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' Covid Screen Details', 
							message:  '<%=status%>', 
							timeout:   2000 
						});

			 <% } %>
				loadValues();
			});
			
			
		</script>
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Covid Screening Details</h3>  
				
					  
				</div>
				<form name="saveForm" id="saveForm" action="saveCsdAction.do" method="post">
				
				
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
				<!-- header logo and banner end here -->
				<br>
				
				<br>
			 	<table>

					<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding-left:30px" class="midTable">
						<tr>
						<td>
						Screening Date </td><td>:
						</td>
						<% 	Date d= new Date();
								String currDate=sdf.format(d);%>
							<td>
								<input type="text"  name="screeningDate"  id="screeningDate" readonly class="input_field_medium validate[custom[custdate]] text-input datepicker" value="<%=currDate%>"/></td>	
							</td>
							
						</tr>
						
						<tr >
							<td >Patient Name <span class="mandatory">*</span></td><td>:</td>	
							
							<td >
								<input type="text"  name="patName"  id="patName" class="input_field_medium validate[required]" style=" !important;margin-top:10px;" placeholder="" />
							</td>
						</tr>
						
						<tr><td> Age <span class="mandatory">*</span></td><td>:</td>
							
						<td>
							<input type="text"  name="age"  id="age" class="input_field_medium validate[required]" style=" !important;margin-top:10px;" placeholder="Age" />	
						</td>
					</tr>
						<tr><td>Gender</td><td>:</td>
								<td>
									<select name="gender" id="gender" style="margin-top:10px;" >	
										<option  value="Male">Male</option>
										<option  value="Female">Female</option>
										
									</select>
								</td>
					</tr>

				</tr>
				<tr><td>Mobile No <span class="mandatory">*</span></td><td>:</td>
					<td>
					<input type="text"  name="mobileNo"  id="mobileNo" class="input_field_medium validate[required]" maxlength="10" style="!important;margin-top:10px;"  />
				</td>
			
			</tr>
						<tr>
							<td>Aadhar No.</td><td>:</td>
							
							<td><input type="text"  name="aadharNo"  id="aadharNo" class="input_field_medium" maxlength="12" style=" !important;margin-top:10px;"  /></td>
						</tr>
						<tr>
							<td> Local Address </td><td>:</td>
							
							<td><textarea name="locAddress" id="locAddress" cols="20" rows="4"  style="margin-top:10px;" ></textarea></td>
						</tr>
						<tr>
							<td>Contract Name</td><td>:</td>
							
							<td><input type="text"  name="conName"  id="conName" class="textBox" style="margin-top:10px;"  /></td>
						</tr>
						<tr>
							
							<td>Superviser Name</td><td>:</td>
							
							<td><input type="text"  name="supName"  id="supName" class="textBox" style="margin-top:10px;"  /></td>
						</tr>
						<tr>
							<td>Superviser Mob No.</td><td>:</td>
							<td><input type="text"  name="supMob"  id="supMob" class="textBox" maxlength="10" style="margin-top:10px;"  /></td>
						</tr>
                        <tr>
							<td>New Pass</td><td>:</td>
							
							<td><input type="text"  name="newPass"  id="newPass" class="textBox" style="margin-top:10px;"  /></td>
						</tr>
                        <tr>
							<td>Shutdown</td><td>:</td>
							
							<td><input type="text"  name="shutdown"  id="shutdown" class="textBox" style="margin-top:10px;"  /></td>
						</tr>
						 <tr>
							<td>Symptomatic</td><td>:</td>
							
							<td><input type="text"  name="Symptomatic"  id="Symptomatic" class="textBox" style="margin-top:10px;"  /></td>
						</tr>
						<tr>
							<td>Travel History <span class="mandatory">*</span></td><td>:</td>
							
							<td><textarea name="traHistory" id="traHistory" cols="40" rows="4" class="validate[required]" style="margin-top:10px;" ></textarea></td>
						</tr>
						<tr>
							<td> RT- PCR Details</td><td>:</td>
							
							<td><textarea name="rtPcrDet" id="rtPcrDet" cols="40" rows="4"  style="margin-top:10px;" ></textarea></td>
						</tr>
						<tr>
							<td> Vaccination Details</td><td>:</td>
							
							<td><textarea name="vacciDetails" id="vacciDetails" cols="40" rows="4"  style="margin-top:10px;" ></textarea></td>
						</tr>
						<tr>
							<td>Type Of Leave </td><td>:</td>	
							<td>
								<input type="text"  name="leaveType"  id="leaveType"  class="textBox validate[maxSize[50]]" style="width: 200px ;margin-top:10px;" placeholder="" />
							</td>
						</tr>
						<tr>
							<td>Leave</td><td></td>
							<td>
							<span>From </span>
								<input type="text"  name="leaveFrom"  id="leaveFrom" readonly style=" margin-top:10px;"class="input_field_medium validate[custom[custdate]] text-input datepicker" />
								<span>To </span>
								<span><input type="text"  name="leaveTo"  id="leaveTo" readonly style=" margin-top:10px;"class="input_field_medium validate[custom[custdate]] text-input datepicker" /></span>
								
								</td>	
								
							</td>
						</tr>
						
						<tr>
							<td>
								<h3>Vitals</h3>
							</td>
						</tr>
						<tr>
							<td>Heart Rate <span class="mandatory">*</span></td><td>:</td>
							<td >
								<input type="text" name="heartRate" id="heartRate" style=" !important;margin-top:10px;" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[3]]"/> beats / Min
							</td>
						</tr>
						<tr>
							<td>SpO2 <span class="mandatory">*</span></td><td>:</td>
							<td>
								<input type="text" name="spO2" id="spO2" style=" !important;margin-top:10px;" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[3]]"/> %
							</td>
						</tr>
						<tr>
							<td>Temp <span class="mandatory">*</span></td><td>:</td>
							<td>
								<input type="text" name="temp" id="temp"  style=" !important;margin-top:10px;" class="input_field_medium validate[required]"/> <sup>o</sup>F	
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="4">
							<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
										<td><input name="update" type="submit" value="Record" id="update" onclick="set('saveCsd');"/>
										
										<input type="submit"  id="signOff" name="signOff" value="SignOff" onclick="set('signOffUser');"/>
										<input type="button" class="disNone" id="preview" name="preview" value="Print"  onClick="openPrintPage()"/></td>
		<%							}
								}else {   	%>
									<td><input name="save"  type="submit" id="save" value="Record" onclick="set('saveCsd');"/></td>
									
									<!--<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>-->
		<% 						}  %>
	
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="csdId" id="csdId"/> 
								
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
					</table>						
			    	</table>
				</form>
				
			</div>
		</div>
	</body>
</html>