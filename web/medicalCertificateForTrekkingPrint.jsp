<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@ page import="com.cgsl.neura.bean.MedicalFitnessTrekkingTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%
			Utility util = Utility.getInstance();
%>

<jsp:useBean id="form" class="com.cgsl.neura.bean.MedicalFitnessTrekkingTbl" scope="page" />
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
		</style>
	        <script>
		window.onload = function() {
	<%
	SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");	
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");	
				int selectedLoc=0;
			String loc="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }
				String sno		=	request.getParameter("medicalFitnessId");
				String patName="";
				String dob="";
				String address="";
				String bpr="";
				String bpr1="";
				String bloodgroup="";
				String physicalfitness="";
				String allergies="";
				String usefulEmerg="";
				String medicalexam="";
				String onDate="";
				String nameOfDoctor="";
				String degree="";
				String regno="";
				String signseal="";
				MedicalFitnessTrekkingTbl slct =null;
				slct= (MedicalFitnessTrekkingTbl)util.getObject("MedicalFitnessTrekkingTbl","medicalFitnessId",sno,0,0);
				if(slct!=null){
					if(slct.getPatientName()!=null){
					patName = slct.getPatientName();
					
					%>
					document.getElementById("Participant").value='<%=patName%>';
				<%}else{%>
					document.getElementById("Participant").value='';
				<%}%>
				
				<%if(slct.getDOB()!=null){
					dob=sdf1.format(slct.getDOB());%>
					document.getElementById("Dob").value='<%=dob%>';
				<%}else{%>
					document.getElementById("Dob").value='';
				<%}%>
				
				<%if(slct.getAddress()!=null){
				address=slct.getAddress();%>
				document.getElementById("adress").value='<%=address%>';
				<%}else{%>
				document.getElementById("adress").value='';
				<%}%>
				
				<%bpr=slct.getBloodPressureReading();
				if(bpr!=null){%>
				document.getElementById("bpr").value='<%=bpr%>';
				<%}else{%>
				document.getElementById("bpr").value='';
				<%}%>
				<%bpr1=slct.getUnderMedication();%>
				<%if(bpr1!=null){%>
				document.getElementById("bpr1").value='<%=bpr1%>';
				<%}else{%>
				document.getElementById("bpr1").value='';
				<%}%>
				<%bloodgroup=slct.getBloodGroup();
				if(bloodgroup!=null){%>
				document.getElementById("bloodgroup").value='<%=bloodgroup%>';
				<%}else{%>
				document.getElementById("bloodgroup").value='';
				<%}%>
				<%physicalfitness=slct.getPhysicalfitness();
				if(physicalfitness!=null){%>
				document.getElementById("stdName1").value='<%=physicalfitness%>';
				<%}else{%>
				document.getElementById("stdName1").value='';
				<%}%>
				
				<%allergies=slct.getAllergies();
				if(allergies!=null){%>
				document.getElementById("drugallergy").value='<%=allergies%>';
				<%}else{%>
				document.getElementById("drugallergy").value='';
				<%}%>
				
				<%usefulEmerg=slct.getUsefulEmerg();
				if(usefulEmerg!=null){%>
				document.getElementById("usefulEmerg").value='<%=usefulEmerg%>';
				<%}else{%>
				document.getElementById("usefulEmerg").value='';
				<%}%>
				
				<%medicalexam=slct.getMedicalexam();
				if(medicalexam!=null){%>
				document.getElementById("medicalexam").value='<%=medicalexam%>';
				<%}else{%>
				document.getElementById("medicalexam").value='';
				<%}%>
				
				<%if(slct.getOnDate()!=null){
				onDate=sdf1.format(slct.getOnDate());
				%>
					document.getElementById("onDate").value='<%=onDate%>';
				<%}else{%>
					document.getElementById("onDate").value='';
				<%}
				%>
				
				
				<%nameOfDoctor=slct.getNameOfDoctor();
				if(nameOfDoctor!=null){%>
				document.getElementById("nameOfDoctor").value='<%=nameOfDoctor%>';
				<%}else{%>
				document.getElementById("nameOfDoctor").value='';
				<%}%>
				
				
				<%degree=slct.getDegree();
				if(degree!=null){%>
				document.getElementById("degree").value='<%=degree%>';
				<%}else{%>
				document.getElementById("degree").value='';
				<%}%>
				
				<%regno=slct.getRegno();
				if(regno!=null){%>
				document.getElementById("regno").value='<%=regno%>';
				<%}else{%>
				document.getElementById("regno").value='';
				<%}%>
				
				<%signseal=slct.getSignseal();
				if(signseal!=null){%>
				document.getElementById("signseal").value='<%=signseal%>';
				<%}else{%>
				document.getElementById("signseal").value='';
				<%}%>
				
				<%
				} %>
				//window.print();
		}
				</script>
	<body>
		<div id="content">            
			<div id="wrapper">
			<div id="PrintLetterHead">
			<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%" style="display;">
									<tr>
										<td width="100%"><div align="left" id="innerOpdDiv">
										<img  align="left" src="images/Print_logos/logoAndAddress.png" style="margin:5px  5px 0; width:100%;">
										</div></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
				<div style=""id="PrintLetterHead">
					<h3 align="center">MEDICAL FITNESS CERTIFICATE FOR TREKKING</h3>  
				</div>
		<form name="saveForm" id="saveForm" action="medicalCertificateForTrekkingAction.do" method="post" style="margin:10px">
			
				<table>
				<tr style="display:none">
				<td class="disNone">Patient Id</td>
				<td class="disNone"><input type="text" name="employeeId" id="employeeId" /></td>
				<td class="disNone"><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/></td>
				</tr>
				</table>
				<table style="padding-left:20px;padding-right:20px">
				<tr>
				<td><div style="width:18%; float:left;padding-top:10px">Participant Name</div><div  style="width:82%; float:left;padding-top:10px" class="inputFeild"><input type="text" id="Participant" name="Participant" class="input_field_medium" style="width:100%;"/></div></td>
				</tr>
				<tr>
				<td><div style="width:14%; float:left;padding-top:10px">Date of Birth</div><div  style="width:86%; float:left;padding-top:10px" class="inputFeild"><input type="text" id="Dob" name="Dob" class="input_field_medium" style="width:100%;"/></div></td>
				</tr>
				<tr>
				<td><div style="width:9%; float:left;padding-top:10px">Address</div><div  style="width:91%; float:left;padding-top:10px" class="inputFeild"><input type="text" id="adress" name="adress" class="input_field_medium" style="width:100%;"/></div></td>
				</tr>
				<tr>
				<td>
				<div style="padding-top:10px" >Does the participant suffer from any chronic disease like?</div>
				<div style="padding-top:10px">Diabetes Mellitus' Bronchial Asthma, Epilepsy, Heart...</div>
				<div style="padding-top:10px">Problem etc? if yes , please mention Details..</div>
				</td>
				</tr>
				
				<tr>
				<td><div style="width:24%; float:left;padding-top:10px">Blood pressure reading</div><div  style="width:76%; float:left;padding-top:10px" class="inputFeild"><input type="text" id="bpr" name="bpr" class="input_field_medium"  style="width:100%;"/></div></td>
				</tr>
				<tr>
				<td><div style="width:95%; float:left;padding-top:10px">Is the participant under medication of any kind? if yes, please Mention Details -</div><div  style="width:100%; float:left;padding-top:10px" class="inputFeild"><input type="text" id="bpr1" name="bpr1" class="input_field_medium"  style="width:100%;"/></div></td>
				</tr>
					<tr>
				<td><div style="width:14%; float:left;padding-top:10px">Blood Group</div><div  style="width:86%; float:left;" class="inputFeild"><input type="text" id="bloodgroup" name="bloodgroup" class="input_field_medium" style="width:100%;padding-top:10px"/></div></td>
				</tr>
				<tr>
				<td><div style="width:29%; float:left;padding-top:10px">Your overall physical fitness</div><div  style="width:71%; float:left;padding-top:10px" class="inputFeild"><input type="text" id="stdName1" name="stdName1" class="input_field_medium" style="width:100%;"/></div></td>
				</tr>
				<tr>
				<td><div style="width:20%; float:left;padding-top:10px">Any Drug Allergies</div><div  style="width:80%; float:left;padding-top:10px" class="inputFeild"><input type="text" id="drugallergy" name="drugallergy" class="input_field_medium" style="width:100%;"/></div></td>
				</tr>
				<tr>
				<td><div style="width:100%; float:left;padding-top:10px">Any other information related to the health of the participant that would be useful in emergencies</div><div  style="width:100%; float:left;padding-top:10px" class="inputFeild"><input type="text" id="usefulEmerg" name="usefulEmerg" class="input_field_medium"  style="width:100%;"/></div></td>
				</tr>
				<tr>
				<td><div style="width:38%; float:left;padding-top:10px">I have medically Examined Mr. / Mrs</div><div  style="width:62%; float:left;padding-top:10px" class="inputFeild"><input type="text" id="medicalexam" name="medicalexam" class="input_field_medium" style="width:100%;"/></div></td>
				</tr>
				
				<tr>
				<td><div style="width:10%; float:left;padding-top:10px">On Date</div>
				<div  style="width:24%; float:left;padding-top:10px" class="inputFeild">
				<input type="text" id="onDate" name="onDate" class="input_field_medium" style="width:30%;"/>
				</div>
				<div style="width:60%; float:left;padding-top:10px">and found him/her fit to undergo a trekking or Expedition,</div> 
<div style="width:100%;float:left;padding-top:10px">School Tour, in the high altitude of Himalayas. As per history and Clinical Examination he/she is not
suffering from any chronic disease or any ailment that can be a deterrent to a trekking expedition.</div>
				</td>
				</tr>
				<tr>
				<td></td>
				</tr>
				<tr>
				<td>
				<table width="100%">
				<tr>
				<td width="8%">Name of Dr</td>
				<td width="13%"><div  class="inputFeild"> <input type="text" id="nameOfDoctor" name="nameOfDoctor" class="input_field_medium" /></div></td>
				<td width="2%">Degree</td>
				<td width="20%"><div  class="inputFeild"><input type="text" id="degree" name="degree" class="input_field_medium" style="width:60%;"/></div></td>
				</tr>
				</table>
				<table width="50%">
				<tr style="padding-top:10px;width:100%">
				<td width="4%">Reg No</td>
				<td width="10%"><div  class="inputFeild"><input type="text" id="regno" name="regno" class="input_field_medium" style="width:auto;"/></div></td>
				</tr>
				</table>
				</td></tr>
				<tr>
				<td><div style="width:21%; float:left;padding-top:20px">Singnature and Seal</div><div  style="width:30%; float:left;padding-top:20px" class="inputFeild"><input type="text" id="signseal" name="signseal" class="input_field_medium" style="width:100%;"/></div></td>
				</tr>
				
				</table>
					
						<table width="100%" border="0" cellspacing="2" style="font-size:20px">
				<tr style="display:none">
					<td><input name="save" type="submit" id="save" value="Save" onclick="set('MedicalTrekkingCertificate');"  class="disNone"/>
					<input type="button" id="preview" name="preview" value="Print"  onclick="myApp.printTable()"  class="disNone"/></td>
				</tr>
							<input type="hidden" name="dispatch" id="dispatch"/> 
							<input type="hidden" name="medicalFitnessId" id="medicalFitnessId"/> 
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						
					
				</table>					
		</form>
				
	</div>
	</div>
	</div>
			
	</body>