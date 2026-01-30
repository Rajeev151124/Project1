<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.FirstInformationReportTbl"%>
<%@ page import="java.util.Date"%>
<script type="text/javascript" src="js/jquery.blockUI.js"></script>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<script src="autocompleteManager/cgslJquery.js"></script>  
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
		<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script src="autocompleteManager/cgslJquery.js"></script>    
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
		<script type="text/javascript" src="webcam_files/jquery.js"></script>
		<script type="text/javascript" src="webcam_files/prettify.js"></script>
		<script src="webcam_files/default.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script language ="JavaScript" SRC="js/timepicker.js"></script>
<jsp:useBean id="form" class="com.cgsl.neura.bean.FirstInformationReportTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
		<style>
        /* Container for the input and custom tooltip */
        .tooltip-container {
            position: relative;
            display: inline-block;
        }

        /* Tooltip text style */
        .tooltip-text {
            visibility: hidden;
            width: 160px;
            background-color: red; /* Red background color */
            color: white; /* White text color */
            text-align: center;
            border-radius: 5px;
            padding: 5px;
            position: absolute;
            z-index: 1;
            bottom: 125%; /* Position the tooltip above the input */
            left: 50%;
            margin-left: -80px; /* Center the tooltip */
            opacity: 0;
            transition: opacity 0.3s;
        }

        /* Show tooltip on hover */
        .tooltip-container:hover .tooltip-text {
            visibility: visible;
            opacity: 1;
        }

        /* Input styling for demonstration */
        input[type="text"] {
            padding: 8px;
            margin-top: 20px;
        }
    </style>
	 <script> 
		<%TokenProcessor tp		=	TokenProcessor.getInstance();
		   
		    SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat  sdf3 	=   new SimpleDateFormat("HH:mm");
            tp.saveToken(request);
			Utility util = Utility.getInstance();
			    
		%>
		function openPrintPage() {
				var queryString 	= 	"";	 
				var firId				= 	document.getElementById("firId").value;	 
				queryString 		= 	queryString +"firId="+firId+"&";   
				MM_openBrWindow('firreport.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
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
			

	 $(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForEncounter",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
						$(" #patientName ").val( ui.item.name );
						document.getElementById("patientName").readOnly=true;
						$(" #desg ").val( ui.item.designation );
						
					$(" #dept ").val( ui.item.department );
						
						$(" #gender ").val( ui.item.gender );
						
						$(" #addr ").val( ui.item.address );
						
						$(" #age ").val( ui.item.dob );
						
						$(" #empCode ").val( ui.item.empCode );
						
						
						return false;
					},
					
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("patientName").value='';
							return false;
						}
					}
				}).keyup(function() {
					var isValid = false;
					for (i in validOptions) {
						if (validOptions[i]==(this.value.slice(-1))) {
							isValid = true;
						}
					}
					if (isValid) {
						this.value = previousValue
					} else {
						previousValue = this.value;
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.id + "-" + item.name + "-" + item.mobile+"</a>" )
					.appendTo( ul );
				};	
			});
			
			
			
			
			
			function myFunction() {
  var checkBox = document.getElementById("others");
  var text = document.getElementById("others1");
  if (checkBox.checked == true){
    text.style.display = "inline-block";
  } else {
     text.style.display = "none";
  }
}






function deptFunc(){
	var text1 = document.getElementById("dept").value;
	//alert("hiii"+text1);
	if(text1=="Others"){
		//alert("others");
		document.getElementById("others1").style.display="inline-block";
	}else{
		document.getElementById("others1").style.display="none";
	}
}

			$(document).ready(function() {
				var year1 = new Date().getFullYear();
			var year2 = parseInt(year1)+1;
			//alert(year1+"===="+year2);
			document.getElementById('year1').innerHTML = year1+'-'+year2;
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' FIRST INFORMATION REPORT', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});
			function loadValues() {
				<%	if(request.getAttribute("FirstInformationReportTblBean") != null) {
							form =(FirstInformationReportTbl)request.getAttribute("FirstInformationReportTblBean");%> 
				<%}%>
							document.getElementById('firId').value='<%=form.getFirId()%>';
				<%	if(form.getHead()!=null)	{%>
							document.getElementById('head').value='<%=form.getHead()%>'; 
				<%		}
					if(form.getPatientId()!=null)	{%>
							document.getElementById('patientId').value='<%=form.getPatientId()%>'; 
				<%		}
					if(form.getPatientName()!=null)	{%>
				document.getElementById('patientName').value='<%=form.getPatientName()%>'; 

				<%		}
					if(form.getPrintDate()!=null)	{%>
							document.getElementById('printDate').value='<%=sdf.format(form.getPrintDate())%>'; 
							
				<%		}
					if(form.getDesg()!=null)	{%>
							document.getElementById('desg').value='<%=form.getDesg()%>'; 

				<%		}
					if(form.getEmpCode()!=null)	{%>
							document.getElementById('empCode').value='<%=form.getEmpCode()%>'; 

				<%		}
				
					if(form.getContrName()!=null)	{%>
							document.getElementById('contrName').value='<%=form.getContrName()%>'; 

				<%		}
					if(form.getReportTimeOhc()!=null)	{%>
							document.getElementById('reportTimeOhc').value='<%=sdf3.format(form.getReportTimeOhc())%>'; 
				<% 		}	
					if(form.getDepartment()!=null)	{%>
				
							document.getElementById('dept').value='<%=form.getDepartment()%>';
							//alert("hiii==="+'<%=form.getDepartment()%>');
							if('<%=form.getDepartment()%>' == "Others" ){
								//alert("hiii");
							
								document.getElementById("others1").style.display="inline-block";
								<%if(form.getOthers1()!=null){%>
									//alert('<%form.getOthers1();%>');
								document.getElementById('others1').value='<%=form.getOthers1()%>';
								<%}else{%>
									document.getElementById('others1').value='';
								<%}%>
							
							}else{
								document.getElementById("others1").style.display="none";
								
							}
				<%		}
					if(form.getSection()!=null)	{%>
							document.getElementById('section').value='<%=form.getSection()%>';
				<%		}	
					if(form.getHospArrivalTime()!=null)	{%>
							document.getElementById('arrivalTime').value='<%=sdf3.format(form.getHospArrivalTime())%>';
				<%		}
					if (form.getAge()!=null){%>
							document.getElementById('age').value='<%=form.getAge()%>';	
				<%		}	
					if (form.getGender()!=null){%>
							document.getElementById('gender').value='<%=form.getGender()%>';	
				<%		}
					if (form.getAddress()!=null){%>
							document.getElementById('addr').value='<%=form.getAddress()%>';	
				<%		}
					if (form.getHow()!=null){%>
							document.getElementById('how').value='<%=form.getHow()%>';	
				<%		}
					if (form.getWhere()!=null){%>
							document.getElementById('where').value='<%=form.getWhere()%>';	
				<%		}
					if (form.getWhen()!=null){%>
							document.getElementById('when').value='<%=form.getWhen()%>';	
				<%		}
					if (form.getIdentificationMarks1()!=null){%>
							document.getElementById('idMark1').value='<%=form.getIdentificationMarks1()%>';	
				<%		}
					if (form.getIdentificationMarks2()!=null){%>
							document.getElementById('idMark2').value='<%=form.getIdentificationMarks2()%>';	
				<%		}
					if (form.getByStander()!=null){%>
							document.getElementById('bystanderName').value='<%=form.getByStander()%>';	
				<%		}
					if (form.getCaseDetails()!=null){%>
							document.getElementById('caseDetails').value='<%=form.getCaseDetails()%>';	
				<%		}
					if (form.getStatus()!=null){%>
							document.getElementById('status').value='<%=form.getStatus()%>';	
				<%		}
					if (form.getAdvisedRest()!=null){%>
							document.getElementById('restAdvised').value='<%=form.getAdvisedRest()%>';	
				<%		}
					if (form.getProvisionalDiagnosis()!=null){%>
							document.getElementById('provDiag').value='<%=form.getProvisionalDiagnosis()%>';	
				<%		}
					if (form.getGivenTreatment()!=null){%>
							document.getElementById('givenTreatment').value='<%=form.getGivenTreatment()%>';	
				<%		}
			
					if (form.getReferTo()!=null){%>
							document.getElementById('referTo').value='<%=form.getReferTo()%>';	
				<%		}%>
				}
				$(function(){
				$('#repDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			   $('#age').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0"
			   });
			   $('#printDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			   $('#reportTimeOhc').timepicker();
			    $("#arrivalTime").timepicker();
			});
			</script>
			
			

	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>FIRST INFORMATION REPORT</h3>  
				</div>
		<form name="saveForm" id="saveForm" action="saveFIRAction.do" method="post" style="margin:10px">
				
				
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
				<table width="90%">
					<tr>
						<td>OHC/FIR/<span id="year1"></span>/ <input type="text" id="head" name="head" onkeyup="this.value=this.value.replace(/[\\']/g, '')"  style="width:130px"></span></td>
						</tr>
						</table>
				<table width="80%" border="0" cellspacing="1" style="font-size:20px">
					
					
						<tr>
						<td>Patient Id <span class="mandatory">*</span></td>
						<td><input type="text" id="patientId" name="patientId" maxlength=29 class="input_field_medium validate[required]"></td>
						<td>Name</td>
							<td><input type="text" id="patientName" maxlength=149 name="patientName" onkeyup="this.value=this.value.replace(/[\\']/g, '')" class="input_field_medium" readOnly ></td>
							<% 	Date d= new Date();
								String currDate=sdf.format(d);%>
							<td>Date</td>
							<td><input type="text" id="printDate" name="printDate" class="input_field_medium validate[custom[custdate]] text-input datepicker" value="<%=currDate%>"></td>
						</tr>
						
					
						<tr>
							<td>Designation</td>
							<td><input type="text" id="desg" name="desg" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength=149 class="input_field_medium"></td>
							<td>Employee Code</td>
							<td><input type="text" id="empCode" name="empCode" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength=29 class="input_field_medium"></td>
							<td>Time of reporting at OHC1/OHC2</td>
							<td>  <div class="tooltip-container"><input type="text" id="reportTimeOhc" style="width: 70;" name="reportTimeOhc" placeholder="HH:MM"  pattern="([01][0-9]|2[0-3]):([0-5][0-9])" title="Enter time in HH:MM format" ><div class="tooltip-text">Enter time in HH:MM format</div></div></td> 

						</tr>
					
						<tr>
							<td>Department</td>
							<td><input type="text" id="dept" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength=149 name="dept" class="input_field_medium" ></td>
							<td>Section</td>
							<td><input type="text" id="section" name="section" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength=29 class="input_field_medium"></td>
							<td>Hospital arrival time</td>
							<td><div class="tooltip-container"><input type="text" style="width: 70;" id="arrivalTime" name="arrivalTime" placeholder="HH:MM"  pattern="([01][0-9]|2[0-3]):([0-5][0-9])" title="Enter time in HH:MM format" class="input_field_small"   placeholder="HH:MM" ><div class="tooltip-text">Enter time in HH:MM format</div></div></td>
						</tr>
					<tr >
					
					<td></td>
							<td >
							<input type="text" id="others1" name="others1" style="display:none" class="input_field_medium">
							
							</td>
							
						</tr>
						
						<tr width="50%">
						<td>Contractors Name</td>
							<td><input type="text" name="contrName" maxlength=149 id="contrName" onkeyup="this.value=this.value.replace(/[\\']/g, '')"  class="input_field_medium" style="margin-top:10px" /></td>
							<td>Age</td>
							<td><input type="text" id="age" name="age" style="width:100px" class="input_field_medium text-input datepicker" readOnly ></td>
							<td>Gender</td>
							<td>
								<select name="gender" id="gender" class="input_field_medium validate[optional]">
								<option value="">Select</option>
									<option value="Male">Male</option>
									<option value="Female">Female</option>
							</td>
							
						</tr>
					<tr>
					<td>Address</td>
							<td><textarea name="addr" id="addr" cols="20" rows="3" maxlength=999 onkeyup="this.value=this.value.replace(/[\\']/g, '')"  style="margin-top:10px" maxlength=999 ></textarea></td>
							</tr>
						
				</table>
			<h3 align="left"><u>PLACE OF ACCIDENT & DETAILS OF ACCIDENT</u></h3>
				<table width="80%" border="0" cellspacing="2" style="font-size:20px">
						<tr>
							<td width="25%">How</td>
							<td width="25%"> <textarea  name="how" id="how" cols="40" rows="3" onkeyup="this.value=this.value.replace(/[\\']/g, '')" style="margin-top:10px" maxlength=999 ></textarea></td>
							<td width="25%" align="right">Identification Marks 1)</td>
							<td width="25%"><textarea name="idMark1" id="idMark1" cols="40" rows="3"  onkeyup="this.value=this.value.replace(/[\\']/g, '')" style="margin-top:10px;" maxlength=999 ></textarea></td>
						</tr>
						
						<tr>
						<td width="25%"> Where</td>
							<td width="25%"> <textarea name="where" id="where" cols="40" rows="3" onkeyup="this.value=this.value.replace(/[\\']/g, '')"  style="margin-top:10px" maxlength=999 ></textarea></td>
							<td align="right">2)</td>
							<td width="25%"><textarea name="idMark2" id="idMark2" cols="40" rows="3" onkeyup="this.value=this.value.replace(/[\\']/g, '')"  style="margin-top:10px;" maxlength=999 ></textarea></td>
						</tr>
						
						<tr>
						<td width="25%"> When</td>
							<td width="25%"><textarea name="when" id="when" cols="40" rows="3"  onkeyup="this.value=this.value.replace(/[\\']/g, '')" style="margin-top:10px" maxlength=999 ></textarea></td>
							<td width="25%" align="right">Name of the Bystander</td>
							<td width="25%"><input type="text"  name="bystanderName" id="bystanderName" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength=149  class="input_field_medium"></td>
						</tr>
						<tr>
							
							<td width="25%">CASE<br>DETAILS</td>
							<td width="25%"><textarea  name="caseDetails" id="caseDetails" cols="40" rows="3" onkeyup="this.value=this.value.replace(/[\\']/g, '')"  style="margin-top:10px" maxlength=999 ></textarea></td>
							<td width="25%" align="right">Status</td>
						<td width="25%">
							<select name="status" id="status" class="input_field_medium validate[optional]">
							<option value="">Select</option>
							<option value="fit">Fit</option>
							<option value="unfit">Unfit</option>
							</select>
						</td>
					</td>
						</tr>
						
						<tr>
						<td width="25%">Number of days rest advised</td>
				<td width="25%"><input name="restAdvised" id="restAdvised" type="text" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength=4 class="input_field_medium validate[custom[integer]]"></td>
				<td width="25%" align="right">Provisional Diagnosis</td>
				<td width="25%"><input name="provDiag" id="provDiag" type="text" onkeyup="this.value=this.value.replace(/[\\']/g, '')" class="textBox" maxlength=999 ></td>
				</tr>
				<tr>
					<td width="25%">Treatment given</td>
				<td width="25%"><textarea name="givenTreatment" id="givenTreatment" onkeyup="this.value=this.value.replace(/[\\']/g, '')" cols="40" rows="3" maxlength=3999 ></textarea></td>
				<td width="25%" align="right">Referred to</td>
				<td width="255"><input type="text" name="referTo" id="referTo" onkeyup="this.value=this.value.replace(/[\\']/g, '')" maxlength=149  class="textBox"></td>
						</table>
						
						<table width="100%" border="0" cellspacing="2" style="font-size:20px">
				<tr width="100%">
						<th class="tblFooters" align="right" colSpan="4">
								<%	if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
							<td width="20%">	<input name="update" type="submit" value="Update" id="update" onclick="set('saveFIR');"/>
							<input type="button" id="preview" name="preview" value="Print"  onClick="openPrintPage()"/></td>
									<%	}
									}else {   	%>
							<td width="20%">	<input name="save" type="submit" id="save" value="Save" onclick="set('saveFIR');"/></td>

									<% 	}  %>
							<input type="hidden" name="dispatch" id="dispatch"/> 
							<input type="hidden" name="firId" id="firId"/> 
							<input type="hidden" name="patIdAuto" id="patIdAuto"/> 
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						</th>  
					</tr>
				</table>					
		</form>
				
	</div>
	</div>
	</body>
</html>