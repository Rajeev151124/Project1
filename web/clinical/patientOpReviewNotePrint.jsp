<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.cgsl.neura.bean.OpReviewNoteTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import	=	"com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<% Utility util = Utility.getInstance();%>
<html>
<head>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>	
	<script type="text/javascript" src="js/jquery-1.6.min.js" ></script>
	<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
	<style>
		@page  
		{ 
			size: auto; 
			margin: 25mm 10mm 15mm 10mm;
		} 
		#wrapper1 {
			background-color: #fff;
			border: 2px solid #ffffff;
			border-radius: 10px;
			box-shadow: 0 0 3px #aaaaaa;
			height: auto;
			min-height:100%;
			width: 100%;
		}
		TD{font-family: Tahoma; font-size: 13px;}
		tr.spaceUnder td {
			padding-top: 5px;
		}
		tr.spaceUnderHdr td {
			padding-top: 8px;
		}
		@media print {
			thead {
				display: table-header-group;
			}
		}
		.test {
			border: 1px solid #000000;
		}
		
	</style>
	<script>
		var templateDesc1 = '';
		var generatedId = '';
		var generatedBy='';
		$(document).ready(function () {
			<%	
				OpReviewNoteTbl OpReviewBean	=	null;
				if(request.getAttribute("OpReviewBean") != null && !request.getAttribute("OpReviewBean").equals("")) {
					OpReviewBean = (OpReviewNoteTbl)request.getAttribute("OpReviewBean");	%>	
					document.getElementById('opReviewTbl').style.display="table";
					<%if(OpReviewBean!=null ){
						if(OpReviewBean.getComplaintsClinicalFindings()!=null){%>
							document.getElementById('complaints').innerHTML	=	'<%=OpReviewBean.getComplaintsClinicalFindings().replaceAll("\\s+", " ")%>';
					<%	}if(OpReviewBean.getAdvise()!=null){%>
							document.getElementById('advice').innerHTML	=	'<%=OpReviewBean.getAdvise().replaceAll("\\s+", " ")%>';
					<%	}if(OpReviewBean.getInvestigations()!=null){%>
							document.getElementById('investgatons').innerHTML	=	'<%=OpReviewBean.getInvestigations().replaceAll("\\s+", " ")%>';
					<%	}if(OpReviewBean.getMedications()!=null){%>
							document.getElementById('medications').innerHTML	=	'<%=OpReviewBean.getMedications().replaceAll("\\s+", " ")%>';
					<%	}if(OpReviewBean.getPlanOfCare()!=null){%>
							document.getElementById('planOfCare').innerHTML	=	'<%=OpReviewBean.getPlanOfCare().replaceAll("\\s+", " ")%>';
					<%	}if(OpReviewBean.getAdmit()!=null && OpReviewBean.getAdmit().equals("1"))	{%>	
							document.getElementById('admit').innerHTML	= "yes"; 
					<% 	}else if(OpReviewBean.getAdmit()!=null && OpReviewBean.getAdmit().equals("0")){%>
							document.getElementById('admit').innerHTML	= "No";
					<%	}if(OpReviewBean.getReviewdate()!=null){
					        String DATE_FORMAT      =   "dd/MM/yyyy";
			                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);%>
							document.getElementById('reviewDate').innerHTML='<%=sdf.format(OpReviewBean.getReviewdate())%>';
					<%	}
					}%>
			<%	}
			%>
			
			<%
			SimpleDateFormat sdfvt 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String ptId ="";
			String epId ="";
			ptId  = request.getParameter("patientId");
			epId  = request.getParameter("epdId");
		    EpisodeDetailsTbl edt	= null;
		    edt 	=	(EpisodeDetailsTbl) util.getObjectWithTwoConditions("EpisodeDetailsTbl", "patientDetailsTbl.patientId",ptId,"episodeId",epId);
			if(edt.getEmpDetailsTbl()!=null && !edt.getEmpDetailsTbl().equals("") && edt.getEmpDetailsTbl().getDigitalSignature()!= null){ 
						byte[] docDigiSignature;
						docDigiSignature=Base64.encodeBase64(edt.getEmpDetailsTbl().getDigitalSignature());%>
						createThumbNailForPhoto('<%=new String(docDigiSignature)%>')
			  <% }
			  		String name				=	"";
					String designation		=	"";
					if(edt != null) {
						name 				=	edt.getEmpDetailsTbl().getFirstName()+" "+edt.getEmpDetailsTbl().getLastName();
						designation 		=	edt.getEmpDetailsTbl().getMasterRoleTbl().getRoleDesc();
					}
			%>
			//document.getElementById('patientId').value='<%=request.getParameter("patientId")%>';
			document.getElementById('patientId').value='<%=request.getParameter("patientId")%>';
			document.getElementById('epdId').value='<%=request.getParameter("epdId")%>';
			document.getElementById('episodeId').innerHTML = '<%=request.getParameter("epdId")%>';
			
			document.getElementById('patientIdPP').innerHTML = window.opener.document.getElementById('patientId').value;
			document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patName').innerHTML;
			document.getElementById('age').innerHTML = window.opener.document.getElementById('years').innerHTML;
			document.getElementById('gender').innerHTML = window.opener.document.getElementById('gender').innerHTML;
				<%		if(edt.getEmpDetailsTbl()!=null){
					String doctorName = "";
					if(edt.getEmpDetailsTbl().getMasterTitleTbl()!=null && edt.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
						doctorName = edt.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}
					if(edt.getEmpDetailsTbl().getFirstName()!=null){
						doctorName = doctorName+" "+edt.getEmpDetailsTbl().getFirstName();
					}
					if(edt.getEmpDetailsTbl().getMiddleName()!=null){
						doctorName = doctorName+" "+edt.getEmpDetailsTbl().getMiddleName();
					}
					if(edt.getEmpDetailsTbl().getLastName()!=null){
						doctorName = doctorName+" "+edt.getEmpDetailsTbl().getLastName();
					}%>
					document.getElementById("attndDoc").innerHTML				=	'<%=doctorName%>';
					
		<%		}%>
			<%		if(edt.getMasterDepartmentTbl()!=null){%>
					document.getElementById("attndDocDept").innerHTML			=	'<%=edt.getMasterDepartmentTbl().getDepartmentDesc()%>';		
		    <%	}%>
			<%String category = util.getPatientPayerType(ptId, epId);%>
			document.getElementById('category').innerHTML = '<%=category%>';
			var epType	=	window.opener.document.getElementById('episodeType').value;
			if(epType=='opd' || epType=='hlck' || epType=='proc'){
				<% if(edt.getGeneratedTime()!= null) { %>
				document.getElementById('admsnDate').innerHTML = '<%=sdfvt.format(edt.getGeneratedTime())%>';
				 <%		}%>
			}else{
			<% if(edt.getGeneratedTime()!= null) { %>
				document.getElementById('admsnDate').innerHTML = '<%=sdfvt.format(edt.getGeneratedTime())%>';
				 <%		}%>
			}
			$('#print').live('click', function (event) {
				$('#print').hide();
				window.print();
			});
			jQuery(document).bind("keyup keydown", function(e){
				if(e.ctrlKey && e.keyCode == 80){
					$('#print').hide();
				}
			});
		});
		function createThumbNailForPhoto(imag){
		   imag = 'data:image/png;base64,'+imag;
		   doctorSignature.setAttribute("src", imag);
		}
	</script>
</head>
<body id="dt_example">
	<div id="content">
	
		<div id="wrapper1">
		
			<form  name="patientOrganForm" id="patientOrganForm">
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%">
									<tr>
										<td width="10%"><div align="left" id="innerOpdDiv">
										<img src="images/logo.jpg" height="auto" width="100px" align="left"  style="margin: 5px;"/></div></td>
										<td colspan="14"><div align="center" style="font-size: 25px;">Basavatarakam Indo-American Cancer Hospital & Research Institute</div></td>
									</tr>
								</table>
								<table style="border:2px solid #000; font-size:13px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
									<tr>
										<td width="19%" ><b>Patient ID</b></td>
										<td width="4%" >:</td>
										<td><label id="patientIdPP">-</label></td>
										
										<td width="19%" ><b>Patient Name</b></td>
										<td width="4%" >:</td>
										<td><label id="patientName">-</label></td>
									</tr>
									<tr >	
										<td><b>Age/Gender</b></td>
										<td>:</td>
										<td><label id="age">-</label> / <label id="gender">-</label></td>
										
										<td><b>Visit ID</b></td>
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
									<tr>	
										<td><strong><label id="admsnDateTilte">Date Of Visit</label></strong></td>
										<td>:</td>
										<td><label id="admsnDate">-</label></td>
										<td><strong><label id="categoryTilte">Category :</label></strong></td>
										<td>:</td>
										<td><label id="category"></label></td>
									</tr>
									
								</table>
							</th>
						</tr>
					</thead>
					<tbody>
						<tr>
							<td width="100%" colspan="1">
								<table width="100%">
									<tr width="100%">
										<td align="center"><h2><u><label>OP Review Note</center></label></u></h2></td>
									</tr>
								</table>
								<table id="opReviewTbl" width="100%" border="0" style="display:none">
									<tr>
										<td>									
											<h3>Complaints & Clinical Findings: &nbsp;</h3>
										</td>
										<td><label id="complaints"></label></td>
									</tr>
									<tr>
										<td>									
											<h3>Advice: &nbsp;</h3>
										</td>
										<td><label id="advice"></label></td>
									</tr>
									<tr>
										<td>									
											<h3>Investigations: &nbsp;</h3>
										</td>
										<td><label id="investgatons"></label></td>
									</tr>
									<tr>
										<td>									
											<h3>Medications: &nbsp;</h3>
										</td>
										<td><label id="medications"></label></td>
									</tr>
									<tr>
										<td>									
											<h3>Plan Of Care: &nbsp;</h3>
										</td>
										<td><label id="planOfCare"></label></td>
									</tr>
									<tr>
										<td>									
											<h3>Admit: &nbsp;</h3>
										</td>
										<td><label id="admit"></label></td>
									</tr>
									<tr>
										<td>									
											<h3>Review Date: &nbsp;</h3>
										</td>
										<td><label id="reviewDate"></label></td>
									</tr>
								</table>														
								<table id="searchSaveData"  border="0" align="center" width="100%">
									<input type="hidden" id="patientId" name="patientId"/>
									<input type="hidden" id="templateId" name="templateId"/>
									<input type="hidden" id="templateCount" name="templateCount"/>
									<input type="hidden" id="templateDesc" name="templateDesc"/>
									<input type="hidden" id="epdId" name="epdId"/>
								</table>
							</td>
						</tr>
					</tbody>
					<tfoot>
						<tr><td width="100%" colspan="3">
						<table width="100%"><tr><td><img src="images/chlstamp.jpeg" height="auto" width="90px" align="right"  style="margin: 5px;"/></table></tr></td>
						</td></tr>
					</tfoot>
					<tr>
							<td width="100%" colspan="3" align="right">
							<div style="font-size: 15px;">
							<p align="right"><img id="doctorSignature" width="104" height="40"></p>
							<p align="right"><b><%=name%></b></p>
							</div>
						</td>
						</tr>
				</table>
			</form>			
		</div>
	</div>
</body>
</html>