<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

</body>
</html><%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<html>
	<head>
	<link href="css/mainstyle.css " type="text/css" rel="stylesheet">
	<link href="css/style.css " type="text/css" rel="stylesheet">
	<script src="autocompleteManager/cgslJquery.js"></script>
	<style>	
	@page  
	{ 
	size: auto;   /* auto is the initial value */ 

	/* this affects the margin in the printer settings */ 
	margin: 15mm 10mm 15mm 10mm; 
	}
	body{
		font-family:Tahoma !important;
	}
	tr.break td {
	 /* height: 10px;*/
		font-size: 13px !important;
	}
	tr.spaceUnder td {
		padding-top: 25px;
		font-size: 13px !important;
	}

    @media print {
		thead {
			display: table-header-group;
		}
	}
	
	</style>
	
	</head>
	<body onload="onLoad()">
		<div id="content">            
            <div id="wrapper1">
				<form>				    
					<table  style="border:0px solid #000;" width="100%" >
						<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="4">
								<table width="100%">
									<tr>
										<td width="35%"><div align="left" id="innerOpdDiv">
										<img height="auto" align="left" src="images/Print_logos/logoAndAddress.png" style="margin: 5px;"></div></td>
										<!--<td width="70%"><div align="left" style="font-size: 20px;">&nbsp;<%=util.getHospitalFullName() %></div>
										<div align="left" style="font-size: 12px;">&nbsp;&nbsp;&nbsp;<%=util.getStreetAddress() %><br></div>
										<div align="left" style="font-size: 12px;">&nbsp;&nbsp;&nbsp;<%=util.getMainAddress() %><br></div></td>-->
									</tr>
								</table>
								<br>
								<table style="border:2px solid #000; font-size:12px; margin-bottom:10px;" align="right" width="100%" border="0" cellspacing="0" cellpadding="4" >
									<tr>
										<td width="19%" ><b>Patient ID</b></td>
										<td width="4%" >:</td>
										<td width="25%"><label id="patientIdPP">-</label></td>
										
										<td width="19%" ><b>Patient Name</b></td>
										<td width="4%" >:</td>
										<td><label id="patientName">-</label></td>
									</tr>
									<tr >	
										<td><b>Age/Gender</b></td>
										<td>:</td>
										<td><label id="age">-</label> / <label id="gender">-</label></td>
										
										<td><b>Encounter ID</b></td>
										<td>:</td>
										<td><label id="episodeId">-</label></td>
									</tr>
									<tr >	
										<td><b>Speciality</b></td>
										<td>:</td>
										<td><label id="attndDocDept"></b></label></td>
										<td><strong><label id="attendingDoctorLbl">Attending Doctor</label></strong></td>
										<td>:</td>
										<td><label id="attndDoc"></label></td>
									</tr>
									<tr >	
										<td><strong><label id="admsnDateTilte">Admission Date</label></strong></td>
										<td>:</td>
										<td><label id="admissionDate">-</label></td>
									</tr>
								</table>
								<table id="consultByTbl" style="border:2px solid #000; font-size:14px; margin-top:5px; margin-bottom:5px; display:none;" width="100%" border="0" cellspacing="0" cellpadding="2" >
									<tr>
										<td  width="19%"><b>Consult By</b></td>
										<td width="4%">:</td>
										<td><label id="consultBy"></b></label></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
					<tbody>
							<tr>
								<td colSpan="6" ><center><b><h3>BARNES AKATHISIA RATING SCALE (BAS)</h3></b></center></td>
							</tr>
							<tr style="display:none" id="barnesRow1" class="break">
    <td></td>
    <td><span id="objectiveSerialNo"></span>Objective</td>
    <td>:</td>
    <td width="65%"><div id="objective" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="barnesRow2" class="break">
    <td></td>
    <td><span id="subjectiveSerialNo"></span>Subjective</td>
    <td>:</td>
    <td width="65%"><div id="subjective" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="barnesRow3" class="break">
    <td></td>
    <td><span id="distressRelatedSerialNo"></span>Distress related to restlessness</td>
    <td>:</td>
    <td width="65%"><div id="distressRelated" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="barnesRow4" class="break">
    <td></td>
    <td><span id="globalClinicalSerialNo"></span>Global Clinical Assessment of Akathisia</td>
    <td>:</td>
    <td width="65%"><div id="globalClinical" style="white-space: pre-line"></div></td>
</tr>

					
							<tr style="display:none" id="barnesRow5" class="break">
								<td></td>
								<td></td><td><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="total" style="white-space: pre-line" ></div></td>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							</tr>
							<tr>
								<td></td>
								<td colSpan="2" width="65%" align='right' ><div id="generatedBy" style="white-space: pre-line" ></div></td>
								<td></td>
							</tr>
							<tr>
								<td></td>
								<td  colSpan="2" width="65%" align='right'><div id="generatedDate" style="white-space: pre-line" ></div></td>
								<td></td>
							</tr>
						</tbody>
					</table>
				</form>
			</div>
		</div>
		<script type="text/javascript">
			function onLoad(){	
			//alert("hi");
				document.getElementById('patientIdPP').innerHTML = window.opener.document.getElementById('patientIdPP').innerHTML;
				document.getElementById('episodeId').innerHTML = window.opener.document.getElementById('episodeId').innerHTML;
				document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patientName').innerHTML;
				document.getElementById('age').innerHTML = window.opener.document.getElementById('age').innerHTML;
				document.getElementById('gender').innerHTML = window.opener.document.getElementById('gender').innerHTML;
				document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('attndDoc').innerHTML;
				document.getElementById('attndDocDept').innerHTML = window.opener.document.getElementById('attndDocDept').innerHTML;
				document.getElementById('admissionDate').innerHTML = window.opener.document.getElementById('admsnDate').innerHTML;
				document.getElementById('admsnDateTilte').innerHTML =	'Date Of Visit';
				
				var serialNo = 0;

				if(window.opener.document.getElementById('objectiveTask') != null && window.opener.document.getElementById('objectiveTask').value != "") {
				    document.getElementById('barnesRow5').style.display = 'table-row';
				    document.getElementById('barnesRow1').style.display = 'table-row';
				    var skillsSelect = window.opener.document.getElementById("objectiveTask");
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    //document.getElementById('objectiveTask').innerHTML = selectedText;
				    serialNo++;
				    document.getElementById('objectiveSerialNo').innerHTML = serialNo + '. ';
				    document.getElementById('objective').innerHTML = window.opener.document.getElementById('objectiveTask').value;
				}

				if(window.opener.document.getElementById('subjectiveTask') != null && window.opener.document.getElementById('subjectiveTask').value != "") {
				    document.getElementById('barnesRow5').style.display = 'table-row';
				    document.getElementById('barnesRow2').style.display = 'table-row';
				    var skillsSelect = window.opener.document.getElementById("subjectiveTask");
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    //document.getElementById('subjectiveTask').innerHTML = selectedText;
				    serialNo++;
				    document.getElementById('subjectiveSerialNo').innerHTML = serialNo + '. ';
				    document.getElementById('subjective').innerHTML = window.opener.document.getElementById('subjectiveTask').value;
				}

				if(window.opener.document.getElementById('distressRelatedTask') != null && window.opener.document.getElementById('distressRelatedTask').value != "") {
				    document.getElementById('barnesRow5').style.display = 'table-row';
				    document.getElementById('barnesRow3').style.display = 'table-row';
				    var skillsSelect = window.opener.document.getElementById("distressRelatedTask");
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    //document.getElementById('distressRelatedTask').innerHTML = selectedText;
				    serialNo++;
				    document.getElementById('distressRelatedSerialNo').innerHTML = serialNo + '. ';
				    document.getElementById('distressRelated').innerHTML = window.opener.document.getElementById('distressRelatedTask').value;
				}

				if(window.opener.document.getElementById('globalClinicalTask') != null && window.opener.document.getElementById('globalClinicalTask').value != "") {
				    document.getElementById('barnesRow5').style.display = 'table-row';
				    document.getElementById('barnesRow4').style.display = 'table-row';
				    var skillsSelect = window.opener.document.getElementById("globalClinicalTask");
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    //document.getElementById('globalClinicalTask').innerHTML = selectedText;
				    serialNo++;
				    document.getElementById('globalClinicalSerialNo').innerHTML = serialNo + '. ';
				    document.getElementById('globalClinical').innerHTML = window.opener.document.getElementById('globalClinicalTask').value;
				}

					if(window.opener.document.getElementById('total')!=null && window.opener.document.getElementById('total').value>=0){
						
						document.getElementById('total').innerHTML = window.opener.document.getElementById('total').value;
					}
				if(window.opener.document.getElementById('generatedBy')!=null && window.opener.document.getElementById('generatedBy').value!=""){
						document.getElementById('generatedBy').innerHTML = window.opener.document.getElementById('generatedBy').value;
				}
				if(window.opener.document.getElementById('generatedDate')!=null && window.opener.document.getElementById('generatedDate').value!=""){
						document.getElementById('generatedDate').innerHTML = window.opener.document.getElementById('generatedDate').value;
				}
				window.print();
			}
		</script>
	</body>
</html> 