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
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
		<style>
		.headerImg{
			width:100%;
		}
		.headerImg td img{
			width:100%;
			height:150px;
		}
		.inputFeild input{
			min-width:150px;
			border:0 !important;
			border-bottom:1px solid #000000 !important;
			padding-left:10px !important;
			margin-bottom:5px !important;
			box-shadow:unset !important;
			border-radius:0 !important;
		}
		.pointerEvents{
			pointer-events:none !important;
			}
</style>
	<script type="text/javascript" src="js/validations.js"></script>
	 <script> 
	 <%
		TokenProcessor tp		=	TokenProcessor.getInstance();
	   
	    SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
     tp.saveToken(request);
		Utility util = Utility.getInstance();
		UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
		String title ="";
		String fname="";
		String lname="";
		String fullName="";
		String regNo="";
		String qualification="";
	%>
	
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
     $('.addPointerEvents').removeClass('pointerEvents');
		 	    }, 3000);
				document.saveForm.dispatch.value=target;
				
			}
			function printFile(fitnessId){
			window.open('medicalCertificateForTrekkingPrint.jsp?medicalFitnessId='+fitnessId,'width=700,height=500,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
					
		}
		
		function getPreviousAllergies(patId){
				var str="";
				$.ajax({
					type: "POST",
					url: "clinicalRecordAjaxAction.do?dispatch=getAllergies&patientId="+patId,
					dataType:"json",
					success: function(data){
						if(data.Allergies.length){
							$.each(data.Allergies, function(i,data){
									if(data.noAllergy==""){
										if(data.allergen!=""){
											if(str==""){
												str	=	data.allergen;
											}else{
												str	=	str+","+data.allergen;
											}
										}
									}	
							});
							if(str!=""){
								document.getElementById("drugallergy").value	=	str;
							}else{
								document.getElementById("drugallergy").innerHTML	=	"NKA";
							}
						}
					}
				});
			}
			$(document).ready(function() {
				<%if(user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1086 || user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1106){
					if(user.getEmpDetailsTbl().getFirstName()!=null && user.getEmpDetailsTbl().getLastName()!=null){
						fname=user.getEmpDetailsTbl().getFirstName();
						lname=user.getEmpDetailsTbl().getLastName();
						fullName=fname+lname;%>
						document.getElementById('nameOfDoctor').value='<%=fullName%>';
					<%}else{%>
					document.getElementById('nameOfDoctor').value='';
					<%}
					if(user.getEmpDetailsTbl().getEmpRegNum()!=null){
						regNo=user.getEmpDetailsTbl().getEmpRegNum().toString();%>
						document.getElementById('regno').value='<%=regNo%>';
					<%}else{%>
						document.getElementById('regno').value='';
					<%}if(user.getEmpDetailsTbl().getQualification()!=null){
						qualification=user.getEmpDetailsTbl().getQualification();%>
						document.getElementById('degree').value='<%=qualification%>';
					<%}else{%>
					document.getElementById('degree').value='';
					<%}
					}
				%>
				//alert('<%=title%>');
				
				
				
				
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' MEDICAL FITNESS CERTIFICATE FOR TREKKING', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
			  <%if(request.getAttribute("fitnessId") != null) {
						String fitnessId 	=	(String) request.getAttribute("fitnessId");   	%>
						//alert('<%=fitnessId%>');
						printFile('<%=fitnessId%>')
			 <% } %>

			});
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#employeeId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForCertificates",
					open: function(event, ui) {
						
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #employeeId").val( ui.item.id );
						$(" #Participant").val( ui.item.name );
						$(" #Dob").val( ui.item.dob );
						document.getElementById("Dob").readOnly=true;						
						$(" #adress").val( ui.item.address );						
						$(" #bloodgroup").val( ui.item.bloodGroupDesc );						
						document.getElementById("employeeId").readOnly=true;
						getPreviousAllergies(ui.item.id);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("employeeId").value='';													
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
					.append( "<a>" + item.id + "-" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
				  $('#Dob').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0",
					onClose: function(dateText, inst) {
						$(this).focus();
					}
				});
				$('#onDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0",
					onClose: function(dateText, inst) {
						$(this).focus();
					}
				});
				
			});
			
			
			function resetServiceValues(){
			 $('#saveForm')[0].reset();
			 document.getElementById("employeeId").readOnly=false;
		}	

var myApp = new function () {
        this.printTable = function () {
            var tab = document.getElementById('PrintLetterHead');

            var style = "<style>";
            style = style + "body{margin:0 auto;}.letterHead { width: 100%;height: 96.5%; position: relative;}";
            style = style + ".headerTop { width: 400px;height: 35px;background-color: #c31526;}";
            style = style + ".headerTop img { width: 200px;}";
            style = style + ".headerLogo{ text-align:right;padding-right: 30px;}";
            style = style + ".headerLogo img{ width: 150px;}";
            style = style + ".footer{position: absolute;bottom: 0;width: 100%;}";
            style = style + ".footleftlogo{float: left;display: inline-block;padding-left: 30px;}";
            style = style + ".footleftlogo img{ width: 130px; }";
            style = style + ".footrightAdd{float: right;display: inline-block;text-align: right;font-size: 14px;font-weight: bold;padding-right: 30px; }";
            style = style + ".footRightBg{float: right;width: 15px;height: 95px;background: #c31526;position: absolute;right: 0;}";
            style = style + ".footLinePrint{position: absolute;margin: 0 auto;height: 3px;border-top: 3px solid #848484;bottom: -13px;left: 30px; right:30px; margin-top: 3px;padding-top: 3px;margin-bottom: 5px;}";

            style = style + ".clearBoth{clear: both;}.printByleft{float: left;}.printByRight{float: right;}";
			style = style + "input{border:0px; border-bottom:1px solid #bebebe !important;  }.disNone{display:none;}.PrintLetterHead{width:100%; float:left;}.PrintLetterHead h3{ text-align:center !important;}";
			
            style = style + "</style>";
    
            var win = window.open('', '', 'height=900,width=1024');
            win.document.write(style); 
				win.document.write("<div style='width:100%; float:left; text-align:center !important;'><img src='images/pdf/MRPL-Header-new.jpg' title='' ></div>");  			
            win.document.write(tab.outerHTML);
            
            win.document.close();
            win.print();
        }
    }			
			
			</script>
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
			<div id="PrintLetterHead">
				<div style=""id="PrintLetterHead">
					<h3 align="center">MEDICAL FITNESS CERTIFICATE FOR TREKKING</h3>  
				</div>
		<form name="saveForm" id="saveForm" action="medicalCertificateForTrekkingAction.do" method="post" style="margin:10px";>
			
				<table style="padding-left:20px">
				<tr>
				<td class="disNone">Patient Id </td>
				<td class="disNone" ><input type="text" name="employeeId" id="employeeId" /></td>
				<td class="disNone"><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/></td>
				</tr>
				</table>
				<table style="padding-left:20px;padding-right:100px">
				<tr>
				<td><div style="width:12%; float:left;padding-top:10px">Participant Name </div><div  style="width:88%; float:left;" class="inputFeild"><input type="text" id="Participant" name="Participant" class="input_field_medium validate[required]" style="width:100%;"/></div></td>
				</tr>
				<tr>
				<td><div style="width:9%; float:left;padding-top:10px">Date of Birth</div><div  style="width:91%; float:left;" class="inputFeild"><input type="text" id="Dob" name="Dob" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker" style="width:100%;padding-top:10px"" placeholder="DD/MM/YYYY"/></div></td>
				</tr>
				<tr>
				<td><div style="width:6%; float:left;padding-top:10px">Address</div> <div  style="width:94%;float:left;" class="inputFeild"><input type="text" id="adress" name="adress" class="input_field_medium" style="width:100%;padding-top:10px"/></div></td>
				</tr>
				<tr>
				<td>
				Does the participant suffer from any chronic disease like? <br>
Diabetes Mellitus' Bronchial Asthma, Epilepsy, Heart...<br>
Problem etc? if yes , please mention Details..<br>
				</td>
				</tr>
				
				<tr>
				<td><div style="width:16%; float:left;padding-top:10px">Blood pressure reading</div><div  style="width:84%; float:left;padding-top:10px" class="inputFeild"><input type="text" id="bpr" name="bpr" class="input_field_medium"  style="width:100%;"/></div></td>
				</tr>
				<tr>
				<td><div style="width:52%; float:left;padding-top:10px">Is the participant under medication of any kind? if yes, please Mention Details -</div><div  style="width:48%; float:left;padding-top:10px" class="inputFeild"><input type="text" id="bpr1" name="bpr1" class="input_field_medium"  style="width:100%;"/></div></td>
				</tr>
					<tr>
				<td><div style="width:10%; float:left;padding-top:10px">Blood Group</div><div  style="width:90%; float:left;" class="inputFeild"><input type="text" id="bloodgroup" name="bloodgroup" class="input_field_medium" style="width:100%;"/></div></td>
				</tr>
				<tr>
				<td><div style="width:20%; float:left;padding-top:10px">Your overall physical fitness</div><div  style="width:80%;padding-top:10px; float:left;" class="inputFeild"><input type="text" id="stdName1" name="stdName1" class="input_field_medium" style="width:100%;"/></div></td>
				</tr>
				<tr>
				<td><div style="width:13%; float:left;">Any Drug Allergies</div><div  style="width:87%; float:left;" class="inputFeild"><input type="text" id="drugallergy" name="drugallergy" class="input_field_medium" style="width:100%;"/></div></td>
				</tr>
				<tr>
				<td><div style="width:100%; float:left;">Any other information related to the health of the participant that would be useful in emergencies</div><div  style="width:100%; float:left;" class="inputFeild"><input type="text" id="usefulEmerg" name="usefulEmerg" class="input_field_medium"  style="width:100%;"/></div></td>
				</tr>
				<tr>
				<td><div style="width:24%; float:left;">I have medically Examined Mr. / Mrs</div><div  style="width:76%; float:left;" class="inputFeild"><input type="text" id="medicalexam" name="medicalexam" class="input_field_medium" style="width:100%;"/></div></td>
				</tr>
				
				<tr>
				<td><div style="width:6%; float:left;">On Date</div><div  style="width:18%; float:left;" class="inputFeild"><input type="text" id="onDate" name="onDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"  style="width:100%; "readonly="readonly" placeholder="DD/MM/YYYY"/></div><div style="width:76%; float:left;">and found him/her fit to undergo a trekking or Expedition,School Tour, in the high altitude of Himalayas.</div></td>
				</tr>
				<tr>
				<td> <div>
 As per history and Clinical Examination he/she is not 
suffering from any chronic disease or any ailment that can be a deterrent to a trekking expedition.</div></td>
				</tr>
				<tr>
				<td>
				<table width="100%">
				<tr>
				<td style="width:8%">Name of Dr</td>
				<td><div  class="inputFeild"> <input type="text" id="nameOfDoctor" name="nameOfDoctor" class="input_field_medium" style="width:75%;"/></div></td>
				<td style="width:5%">Degree</td>
				<td><div  class="inputFeild"><input type="text" id="degree" name="degree" class="input_field_medium" style="width:75%;"/></div></td>
</tr>
<tr>
				<td>Reg No</td>
				<td><div  class="inputFeild"><input type="text" id="regno" name="regno" class="input_field_medium" style="width:75%;"/></div></td>
				</tr>
				</table>
				</td></tr>
				<tr>
				<td><div style="width:14%; float:left;padding-top:20px">Singnature and Seal</div><div  style="width:30%; float:left;padding-top:20px" class="inputFeild"><input type="text" id="signseal" name="signseal" class="input_field_medium" style="width:87%;"/></div></td>
				</tr>
				
				</table>
					
						<table width="100%" border="0" cellspacing="2" style="font-size:20px;padding-left:20px">
				<tr>
					<td><input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('MedicalTrekkingCertificate');"  class="disNone"/>
					<input type="button" id="preview" name="preview" value="Print" style="display:none"  onclick="myApp.printTable()"  class="disNone"/></td>
				</tr>
							<input type="hidden" name="dispatch" id="dispatch"/> 
							<input type="hidden" name="mcId" id="mcId"/> 
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						
					
				</table>					
		</form>
				
	</div>
	</div>
	</div>
	</body>
</html>