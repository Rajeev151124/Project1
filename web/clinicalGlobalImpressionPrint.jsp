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
            <div id="wrapper1" >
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
								<td colSpan="6" ><center><b><h3>CLINICAL GLOBAL IMPRESSION (CGI)</h3></b></center></td>
							</tr>
							<tr style="display:none" id="clinicalRow1" class="break">
    <td></td>
    <td><span id="severityIllnessSerialNo"></span>Severity of illness</td>
    <td>:</td>
    <td width="65%"><div id="severityIllness" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow2" class="break">
    <td></td>
    <td><span id="globalImproveSerialNo"></span><b>Global improvement:</b> Rate total improvement whether or not, in your judgement, it is due entirely to drug treatment. Compared to his condition at admission to the project, how much has he changed?</td>
    <td>:</td>
    <td width="65%"><div id="globalImprove" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow3" class="break">
    <td></td>
    <td><span id="markedSerialNo"></span><b>Marked</b> &nbsp Vast improvement. Complete or nearly complete remission of all symptoms</td>
    <td>:</td>
    <td width="65%"><div id="marked" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow4" class="break">
    <td></td>
    <td><span id="moderateSerialNo"></span><b>Moderate</b> &nbsp Decided improvement. Partial remission of symptoms</td>
    <td>:</td>
    <td width="65%"><div id="moderate" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow5" class="break">
    <td></td>
    <td><span id="minimalSerialNo"></span><b>Minimal</b> &nbsp Slight improvement which doesn't alter status of care of patient</td>
    <td>:</td>
    <td width="65%"><div id="minimal" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow6" class="break">
    <td></td>
    <td><span id="unchangedWorseSerialNo"></span>Unchanged or worse</td>
    <td>:</td>
    <td width="65%"><div id="unchangedWorse" style="white-space: pre-line"></div></td>
</tr>

					
							<tr style="display:none" id="clinicalRow7" class="break">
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
				var serialNo=0;
					if(window.opener.document.getElementById('severityIllnessTask')!=null && window.opener.document.getElementById('severityIllnessTask').value!=""){
						document.getElementById('clinicalRow7').style.display = 'table-row';
						document.getElementById('clinicalRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("severityIllnessTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('severityIllnessTask').innerHTML = selectedText;
						serialNo++;document.getElementById('severityIllnessSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('severityIllness').innerHTML = window.opener.document.getElementById('severityIllnessTask').value;
				    }
					if(window.opener.document.getElementById('globalImproveTask')!=null && window.opener.document.getElementById('globalImproveTask').value!=""){
						document.getElementById('clinicalRow7').style.display = 'table-row';
						document.getElementById('clinicalRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("globalImproveTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('globalImproveSerialNo').innerHTML = serialNo+'. '; //document.getElementById('globalImproveTask').innerHTML = selectedText;
						document.getElementById('globalImprove').innerHTML = window.opener.document.getElementById('globalImproveTask').value;
					}
					if(window.opener.document.getElementById('markedTask')!=null && window.opener.document.getElementById('markedTask').value!=""){
						document.getElementById('clinicalRow7').style.display = 'table-row';
						document.getElementById('clinicalRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("markedTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('markedSerialNo').innerHTML = serialNo+'. '; //document.getElementById('markedTask').innerHTML = selectedText;
						document.getElementById('marked').innerHTML = window.opener.document.getElementById('markedTask').value;
					}
										
					if(window.opener.document.getElementById('moderateTask')!=null && window.opener.document.getElementById('moderateTask').value!=""){
						document.getElementById('clinicalRow7').style.display = 'table-row';
						document.getElementById('clinicalRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("moderateTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('moderateSerialNo').innerHTML = serialNo+'. '; //	document.getElementById('moderateTask').innerHTML = selectedText;
						document.getElementById('moderate').innerHTML = window.opener.document.getElementById('moderateTask').value;
					}
					if(window.opener.document.getElementById('minimalTask')!=null && window.opener.document.getElementById('minimalTask').value!=""){
						document.getElementById('clinicalRow7').style.display = 'table-row';
						document.getElementById('clinicalRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("minimalTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('minimalSerialNo').innerHTML = serialNo+'. '; //	document.getElementById('minimalTask').innerHTML = selectedText;
						document.getElementById('minimal').innerHTML = window.opener.document.getElementById('minimalTask').value;
					}
					if(window.opener.document.getElementById('unchangedWorseTask')!=null && window.opener.document.getElementById('unchangedWorseTask').value!=""){
						document.getElementById('clinicalRow7').style.display = 'table-row';
						document.getElementById('clinicalRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("unchangedWorseTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('unchangedWorseSerialNo').innerHTML = serialNo+'. '; //	document.getElementById('unchangedWorseTask').innerHTML = selectedText;
						document.getElementById('unchangedWorse').innerHTML = window.opener.document.getElementById('unchangedWorseTask').value;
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