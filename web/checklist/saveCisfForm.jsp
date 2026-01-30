<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.CisfFormDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<script type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<jsp:useBean id="form" class="com.cgsl.neura.bean.CisfFormDetailsTbl" scope="page" />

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
		
		function cisfprint() {
				var queryString 	= 	"";	 
				var cvd				= 	document.getElementById("cvdformId").value;	 
				queryString 		= 	queryString +"cvdformId="+cvd+"&";   
				MM_openBrWindow('cisfformreceipt.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
			}
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}
			}
		function loadValues() {
			
			<%	if(request.getAttribute("CisfFormDetailsBean") != null) {
					form =(CisfFormDetailsTbl)request.getAttribute("CisfFormDetailsBean");
						
					%>
			
			
			document.getElementById('cvdformId').value='<%=form.getCvdFormId()%>';
		
			<%if (form.getName()!=null){%>
						document.getElementById('name').value='<%=form.getName()%>';
						<%	} if (form.getGender()!=null){%>
						document.getElementById('gender').value='<%=form.getGender()%>';	
						<%	} if (form.getAge()!=null){%>
						document.getElementById('age').value='<%=form.getAge()%>';
						<% } if(form.getEmpType()!=null){%>
							document.getElementById('empType').value='<%=form.getEmpType()%>';
						<%	} if (form.getIdNo()!=null){%>
						document.getElementById('idno').value='<%=form.getIdNo()%>';	
						<%	}if (form.getMobile()!=null){%>
						document.getElementById('mobile').value='<%=form.getMobile()%>';
						<%	}if(form.getCvdTestDateOn()!=null)	{%>
						document.getElementById('cvdtestdateon').value='<%=sdf.format(form.getCvdTestDateOn())%>';			
						<%  }if (form.getCvdTestStatus()!=null){%>
						document.getElementById('status').value='<%=form.getCvdTestStatus()%>';
						if(document.getElementById('status').value== 'positive'){
							$(".reportedChange").addClass("displayTable");
							$(".reportedChangeInside").addClass("displayTable");
						}
						<%	}%>	
						<% if(form.getVaccineDetails()!=null){%>
						//alert('<%=form.getVaccineDetails()%>');
							document.getElementById('vaccineDetails').value='<%=form.getVaccineDetails()%>';
						<%	}if(form.getQuarFrom()!=null)	{%>
						document.getElementById('quarfrom').value='<%=sdf.format(form.getQuarFrom())%>';
						<%  }if(form.getQuarTo()!=null)	{%>
						document.getElementById('quarto').value='<%=sdf.format(form.getQuarTo())%>';
						<%  }if(form.getTestPositiveOn()!=null)	{%>
						document.getElementById('testpositiveon').value='<%=sdf.format(form.getTestPositiveOn())%>';
						<%  }if (form.getTestStatus()!=null){%>
						document.getElementById('status2').value='<%=form.getTestStatus()%>';
						if(document.getElementById('status2').value== 'positive'){
							$(".reportedChange").addClass("displayTable");
							$(".reportedChangeInside").addClass("displayTable");
						}else{
								$(".reportedChangeInside").removeClass("displayTable");
						}	
						<%  }if(form.getRetestOn()!=null)	{%>
						document.getElementById('reteston').value='<%=sdf.format(form.getRetestOn())%>';
						<%  }if (form.getReTest()!=null){%>
						document.getElementById('status3').value='<%=form.getReTest()%>';
						if(document.getElementById('status3').value== 'positive'){
							$(".reportedChange").addClass("displayTable");
							$(".reportedChangeInside").addClass("displayTable");
						}						
						<%	}if(form.getQuarPeriod()!=null)	{%>
						document.getElementById('quarperiod').value='<%=sdf.format(form.getQuarPeriod())%>';
						<%} if(form.getLeaveFrom()!=null) {%>
							document.getElementById('leaveFrom').value='<%=sdf.format(form.getLeaveFrom())%>';
						<% } if(form.getLeaveTo()!=null){%>
							document.getElementById('leaveTo').value='<%=sdf.format(form.getLeaveTo())%>';
						<%  }if(form.getTemp()!=null)	{%>
						document.getElementById('temp').value='<%=form.getTemp()%>';
						<%  }if(form.getSpo2()!=null)	{%>
						document.getElementById('spo2').value='<%=form.getSpo2()%>';
						<%  }if(form.getPr()!=null)	{%>
						document.getElementById('pr').value='<%=form.getPr()%>';
						<%  }if(form.getAsympto()!=null)	{%>
						document.getElementById('asympto').value='<%=form.getAsympto()%>';
						<%  }if(form.getFitDuty()!=null)	{%>
						document.getElementById('fitduty').value='<%=form.getFitDuty()%>';
					
						<%  }if(form.getTravelHistory()!=null)	{%>
						console.log('hiii');
						document.getElementById('traHistory').value='<%=form.getTravelHistory()%>';
						<% }%>
						var sOff = <%=form.getSignOff()%>;
						if(sOff == 1){
						document.getElementById("update").disabled=true;
						document.getElementById("signOff").disabled=true;
						
						}else{
							document.getElementById("update").disabled=false;
						document.getElementById("signOff").disabled=false;
						
						}
					
			<%}%>
						
				}	 
		function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
			
			$(function(){
				$('#testdate,#testpositiveon,#reteston,#cvdtestdateon').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			   
			});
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
				$('#quarperiod').datepicker({ 
					minDate: 0,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			      /* $('#leaveFrom').datepicker({ 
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
			   
			   //Leave From and Leave Date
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
								//Quarntine Date picker
								 $('#quarfrom').datepicker({
                                     //minDate:0,
                                        dateFormat: 'dd/mm/yy',
                                        changeMonth: true,
                                        changeYear: true,
                                         onClose: function (selectedDate, instance) {
                                             if (selectedDate != '') {
                           $("#quarto").datepicker("option", "minDate", selectedDate);
                        var date = $.datepicker.parseDate(instance.settings.dateFormat, selectedDate, instance.settings);
                                             date.setMonth(date.getMonth() + 12);
                                                  console.log(selectedDate, date);
                                                 $("#quarto").datepicker("option", "maxDate", date);
                }
           }});
                                        $('#quarto').datepicker({
											 minDate:0,
                                        maxDate:  new Date,
                                        dateFormat: 'dd/mm/yy',
                                        changeMonth: true,
                                        changeYear: true,
                                         onClose: function () {
                                         $("#quarfrom").datepicker("option");
                                    }
                                });
			});
			
			function reportedChange(){
				var reportedValue = document.getElementById("status").value;
				if(reportedValue == "positive"){
					$(".reportedChange").addClass("displayTable");
				
				}else{
						$(".reportedChange").removeClass("displayTable");
						$(".reportedChangeInside").removeClass("displayTable");
						
						
						$('#status2 option').prop('selected', function() {
								return this.defaultSelected;
							});
				}
			}
			
			function reportedChangeInside(){
				var reportedValue = document.getElementById("status2").value;
				if(reportedValue == "positive"){
					$(".reportedChangeInside").addClass("displayTable");
				
				}else{
						$(".reportedChangeInside").removeClass("displayTable");
				}
			}
			function reportedChangeInside2(){
				var reportedValue = document.getElementById("status3").value;
				if(reportedValue == "positive"){
					$(".reportedChangeInside2").addClass("displayTable");
				
				}else{
						$(".reportedChangeInside2").removeClass("displayTable");
				}
			}
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' CISF FORM DETAILS', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});

		</script>
		<style>
		style{
			display:none
		}
		.displayNone{
			display:none;
		}
		.displayTable{
			display:table-row;
		}
		
		</style>
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Covid Screening For Fitness</h3>  
				
					  
				</div>
				<form name="saveForm" id="saveForm" action="saveCisfFormAction.do" method="post">
				
				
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
				
			 	<table>

					<table  width="100%" border="0" cellspacing="0" cellpadding="0" style="padding-left:30px" class="midTable">
					
						<tr>
							<td>Patient Name <span class="mandatory">*</span></td> 
							<td><input type="text" name="name" id="name"class="textBox validate[required]" style="width:130px;margin-top:10px"  ></td>
								
						</tr>
						<tr>
						<td>Age <span class="mandatory">*</span></td>
							<td><input type="text"  name="age"  id="age" class="textBox validate[custom[integer],maxSize[3]]" style="width: 130px !important;margin-top:10px;"/></td>
						
						</tr>
						<tr>
							<td>Gender <span class="mandatory">*</span></td>
							<td>
								<select name="gender" id="gender" style="width: 130px !important;margin-top:10px;">
									<option value="">SELECT</option>
									<option value="MALE">MALE</option>
									<option value="FEMALE">FEMALE</option>
								</select>
							</td>
							</tr>
						<tr>
								<td><select name="empType" id="empType" style="width: 130px !important;margin-top:10px;">
									<option value="">SELECT</option>
									<option value="Employee">Employee</option>
									<option value="CISF">CISF</option>
									<option value="Contract">Contract</option>
									</select>
								</td>
							<td><input type="text"  name="idno"  id="idno" class="textBox"  style="width: 130px !important;margin-top:10px;"/><td>	
						</tr>
					
						<tr>
							<td>Mobile No <span class="mandatory">*</span></td>
							<td><input type="text"  name="mobile"  id="mobile" class="validate[required,custom[integer],minSize[10],maxSize[10]]"  style="width: 130px !important;margin-top:10px;"/><td>	
						</tr>
					
						<tr width="100%">
							<td width="25%">Covid-19 Test Done On</td>
							<td width="25%"><input type="text"  name="cvdtestdateon"  id="cvdtestdateon" class=" validate[custom[custdate]] text-input datepicker"  style="width: 130px !important;margin-top:10px;"/></td>
							<td width="25%" id="reported">Reported</td>
							<td width="25%">
								<select id="status" name="cvdteststatus" onchange="reportedChange()" style="width: 130px !important;margin-top:10px;">
									<option value="">SELECT</option>
									<option value="negative" checked>NEGATIVE</option>
									<option value="positive">POSITIVE</option>
								</select>
							</td>
						</tr>
						<tr>
							<td>Vaccination Details</td>
							<td><textarea  name="vaccineDetails"  id="vaccineDetails" cols="40" rows="3"  style="margin-top:10px;height: 76px; width: 132px;"></textarea></td>
						</tr>
						
						<tr class=" reportedChange displayNone">
							<td>Quartined From </td>
							<td><input type="text"  name="quarfrom"  id="quarfrom" class=" validate[custom[custdate]] text-input datepicker" value=""  style="width: 130px !important;margin-top:10px;"/></td>
							<td>To</td>
							<td><input type="text"  name="quarto"  id="quarto" class=" validate[custom[custdate]] text-input datepicker"  value="" style="width: 130px !important;margin-top:10px;"/></td>
						</tr>
					
						<tr  class="reportedChange displayNone">
							<td>Tested Positive On</td>
							<td><input type="text"  name="testpositiveon"  id="testpositiveon" class=" validate[custom[custdate]] text-input datepicker"  style="width: 130px !important;margin-top:10px;"/></td>
							<td>Reported</td>
							<td>
								<select id="status2" name="testpostive" onchange="reportedChangeInside()" style="width: 130px !important;margin-top:10px;">
									<option value="">SELECT</option>
									<option value="negative">NEGATIVE</option>
									<option value="positive">POSITIVE</option>
								</select>
							</td>
						</tr>
					
						<tr  class="reportedChangeInside displayNone">
							<td>Re-Tested On</td>
							<td><input type="text"  name="reteston"  id="reteston" class="textBox"  style="width: 130px !important;margin-top:10px;"/></td>
							<td>Reported</td>
							<td>
								<select id="status3" name="retest" onchange="reportedChangeInside2()" style="width: 130px !important;margin-top:10px;">
									<option value="">SELECT</option>
									<option value="negative">NEGATIVE</option>
									<option value="positive">POSITIVE</option>
								</select>
							</td>
						</tr>
					
						<tr class="reportedChangeInside2 displayNone">
							<td>Quartine Period Has<br> Been Extended Till</td>
							<td><input type="text"  name="quarperiod"  id="quarperiod" class="textBox"  style="width: 130px !important;margin-top:10px;"/></td>
						</tr>
						<tr>
							<td>Leave From</td>
							<td>
							<span> </span>
								<input type="text"  name="leaveFrom"  id="leaveFrom" readonly style="width:130px; margin-top:10px;"class=" validate[custom[custdate]] text-input datepicker" />
								<td>To </td>
								<td><input type="text"  name="leaveTo"  id="leaveTo" readonly style="width:130px; margin-top:10px;"class="input_field_small validate[custom[custdate]] text-input datepicker" /></td>
								
								</td>	
								
							</td>
						</tr>
						<tr>
							<td>
								<h3>Vitals</h3>
							</td>
						</tr>
						<tr>
							<td>Temp <span class="mandatory">*</span></td>
							<td><input type="text"  name="temp"  id="temp" class="textBox  validate[required]"  style="width: 130px !important;margin-top:10px;"/> <sup>o</sup> f</td>
							<td>SPO2 <span class="mandatory">*</span></td>
							<td><input type="text"  name="spo2"  id="spo2" class="textBox validate[required]"  style="width: 130px !important;margin-top:10px;"/> %</td>
							
						</tr>
						
						<tr>
							<td>PR <span class="mandatory">*</span></td>
							<td><input type="text"  name="pr"  id="pr" class="textBox validate[required]"  style="width: 130px !important;margin-top:10px;"/> /min</td>
						</tr>
					
						
						
						<tr>
							<td>Asymptomatic</td>
							<td><textarea  name="asympto"  id="asympto" cols="40" rows="3"  style="margin-top:10px; height: 76px; width: 132px;"></textarea></td>
						</tr>
						<tr>
							<td>Travel History <span class="mandatory">*</span></td>
							
							<td><textarea name="traHistory" id="traHistory" cols="40" rows="4" class="validate[required]" style="margin-top:10px;" ></textarea></td>
						</tr>
						<tr>
							<td>Fit To Resume Duty</td>
							<td><textarea  name="fitduty"  id="fitduty" cols="40" rows="3"  style="margin-top:10px;height: 76px; width: 132px;"></textarea></td>
						</tr>
					
							<th class="tblFooters" align="right" colSpan="4">
							<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
										<td><input name="update" type="submit" value="Record" id="update" onclick="set('saveCisfForm');"/></td>
										<td><input type="submit"  style="margin-left:10px;" id="signOff" name="signOff" value="SignOff" onclick="set('signOffUserCisf');"/></td>
										
										<td><input name="print" style="margin-left:10px;" type="button" id="print" value="Print" onclick="cisfprint()"/></td>
		<%							}
								}else {   	%>
									<td><input name="save" type="submit" id="save" value="Record" onclick="set('saveCisfForm');"/></td>
		<% 						}  %>
	
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="cvdformId" id="cvdformId"/> 
								
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
											
			    	</table>
				</form>
				
			</div>
		</div>
	</body>
</html>