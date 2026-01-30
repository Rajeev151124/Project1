<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.MasterDataTbl"%>
<%@page import="java.util.ArrayList"%>
<% Utility util = Utility.getInstance();%>
<%
String episodeId="";
String medDeathDate ="";
String userName="";
if(request.getParameter("episodeId") != null){
		episodeId	=	request.getParameter("episodeId");
   } 
 medDeathDate = util.getSingleColumnFromTblWithTwoConditions("deathDate", "MedicalDischargeDetailsTbl", "episodeDetailsTbl.episodeId", episodeId, "cancelFlag", "0");
 if(medDeathDate!=null && !medDeathDate.equals("")){
	  String date1array[]=medDeathDate.split(" ");
	 userName=date1array[0];	 
 }
%>
<html>
<head>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>	
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
	<style>
		@page  
		{ 
			size: auto;   /* auto is the initial value */ 

			/* this affects the margin in the printer settings */ 
			margin: 25mm 10mm 15mm 10mm;
		} 
		body {
			background-color: white !important;
		}

		#wrapper1 {
			
			height: auto;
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
	
		
	</style>
	<script>
		var templateDesc1 = '';
		var generatedId = '';
		var generatedBy='';
		$(document).ready(function () {
			document.getElementById('patientId').value='<%=request.getParameter("patientId")%>';
			document.getElementById('templateId').value='<%=request.getParameter("templateId")%>';
			document.getElementById('templateCount').value='<%=request.getParameter("templateCount")%>';
			document.getElementById('templateDesc').value='<%=request.getParameter("desc")%>';
			templateDesc1 = document.getElementById('templateDesc').value;
			document.getElementById('name123').innerHTML = templateDesc1;
			
			document.getElementById('patientIdPP').innerHTML = window.opener.document.getElementById('patientId').value;
			document.getElementById('episodeId').innerHTML = window.opener.document.getElementById('episodeId').value;
			document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patName').innerHTML;
			document.getElementById('age').innerHTML = window.opener.document.getElementById('years').innerHTML;
			document.getElementById('gender').innerHTML = window.opener.document.getElementById('gender').innerHTML;
			document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('doctor').innerHTML;
			document.getElementById('attndDocDept').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
			
			var epType	=	window.opener.document.getElementById('episodeType').value;
			if(epType=='opd' || epType=='hlck' || epType=='proc' || epType=='tc'){
				document.getElementById('admsnDateTilte').innerHTML =	'Date Of Visit';
				document.getElementById('dischargeDateTilte').style.display = 'none';
				document.getElementById('dischargeDateColaon').style.display = 'none';
				document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
				<%
				if(medDeathDate==null || medDeathDate.equals("")){%>
					document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDateTime').value;
				<%}
				%>
				}else{
				document.getElementById('admsnDateTilte').innerHTML =	'Admission Date';
				document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
				<%
				if(medDeathDate==null || medDeathDate.equals("")){%>
					document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDateTime').value;
				<%}
				%>
				
			}
			
			//document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
			//document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDateTime').value;
									
			$.ajax({
				type: "GET",
				url: "ajaxAction.do?dispatch=searchTemplateDataAccToSearchCriteria&patientId="+document.getElementById('patientId').value+"&templateId="+document.getElementById('templateId').value+"&templateCount="+document.getElementById('templateCount').value+"&episodeId="+document.getElementById('episodeId').innerHTML,
				dataType:"json",
				success: function(data){
						if(data.Messages.length){
							var j=0;
							//console.log("length-----"+data.Messages.length);
							$.each(data.Messages, function(i,small){
								//console.log("i-----"+i);
								var tppLen=0;
								$.each(small, function(property, cheif) {
								var date;
								var templateCount;
								var templateID;
								var templateDesc;
								var flag = true;
								var k="";
								var k1="";
								var flag2=true;
								var unWriteFields=true;
								var tableName;
								var count=0;
								var column=0;
								var widthValue=0;
								var end="";
								//var j=0;
								header=0;
								//console.log("Cheif----"+cheif.length);
								var tpLen=cheif.length;
								
									$.each(cheif, function(s,bedData){
									tppLen++;
									//console.log(tppLen);
										if(bedData.displayDir !=null && bedData.displayDir !=""){
											if(bedData.displayDir	==	"Vertical"){
												if(flag){
													$("#searchSaveData").append(k);
													k="";
												}else{
													k	 = k+"</tr>"
													k1	 = k1+"</tr>"
													if(unWriteFields){
														$('#'+tableName).append(k);
														$('#'+tableName).append(k1);
													}
													k="";
													k1="";
												}
												flag=true;
											}else{
												//header	=	3
												if(flag){
													$("#searchSaveData").append(k);
													k="";
												}else{
													k	 = k+"</tr>"
													k1	 = k1+"</tr>"
													if(unWriteFields){
														$('#'+tableName).append(k);
														$('#'+tableName).append(k1);
													}
													k="";
													k1="";
												}
												column	=	bedData.column;
												header	=	bedData.column;
												count=column;
												tableName	=	'table'+j;
												j++;
												flag=false;
												flag2=true;
											}
											unWriteFields	= false;
										}
										if(flag){
												if(bedData.textType == "Label"){
													k=k+"<tr class=spaceUnderHdr><td colspan='3' style=font-size:16px ><b>"+bedData.textFieldName+"</b></td></tr>"
												}else{
													if(bedData.textFieldValue == null || bedData.textFieldValue==""){
														//k=k+"<tr><td style='text-align:left' width='30%'></td><td style='text-align:left'>  </td></tr>"
													}else{
														//console.log("tpppLen----"+tpppLen);
														if(tppLen==tpLen){
															//k=k+"<tr><td style='text-align:left' width='50%'>"+bedData.textFieldName+"</td><td style='text-align:left;white-space: pre-line;'>"+bedData.textFieldValue+"</td></tr>"
															//k=k+"<tr class=spaceUnder><td colspan='3' font-size='10px'><table width='100%'><tr><td style='text-align:left'><i>"+bedData.textFieldName+" : "+bedData.textFieldValue+"</i></td></tr></table></td></tr>"
															end="<tr class=spaceUnder><td colspan='3' font-size='10px'><table width='100%'><tr><td style='text-align:left'><i>"+bedData.textFieldName+" : "+bedData.textFieldValue+"</i></td></tr></table></td></tr>"
														}else{
															//k=k+"<tr><td style='text-align:left' width='20%'>"+bedData.textFieldName+"</td><td style='text-align:left;white-space: pre-line;'>"+bedData.textFieldValue+"</td></tr>"
															k=k+"<tr class=spaceUnder><td style='text-align:left' width='30%' valign='top'><b>"+bedData.textFieldName+"</b></td><td width='10px' valign='top' >:</td><td style='text-align:left;white-space: pre-line;'>"+bedData.textFieldValue+"</td></tr>"
														}
														
														//console.log("value-----"+bedData.textFieldValue);
														date=bedData.date;
														var generate = bedData.generatedBy.split("-");
														generatedBy=generate[1];
														generatedId = generate[0];
														//generatedBy=bedData.generatedBy;
														templateCount=bedData.templateCount;
														templateID=bedData.tempId;
														templateDesc=bedData.templtDesc;
													}	
												}
										}else{
											if(bedData.textType == "Label"){
													k=k+"<tr><td colspan='3'><table id='"+tableName+"' name='"+tableName+"' width='100%'><tr><td colspan='"+column+"'><b><h3>"+bedData.textFieldName+"</h3></b></td></tr></table></td></tr>"
													$("#searchSaveData").append(k);
													k="";
													widthValue	=	parseInt(100/column);
											}else{
												if(bedData.textFieldValue == null || bedData.textFieldValue==""){
													if(count == 0){
														//count=3;
														count	=	column;
														//k=k+"</tr>"
														k1=k1+"</tr>"
														flag2	=	true;
													}
													if(header > 0){
														header--;
														//k=k+"<tr><td>"+bedData.textFieldName+"</td>"
														if(flag2){
															k=k+"<tr><td style='text-align:left' class='hder' width='"+widthValue+"%'><b>"+bedData.textFieldName+"</b></td>"
															k1=k1+"<tr><td style='text-align:left' width='"+widthValue+"%'>  </td>"
															count--;
															flag2=false;
														}else{
															k=k+"<td style='text-align:left' class='hder' width='"+widthValue+"%'><b>"+bedData.textFieldName+"</b></td>"
															count--;
															k1=k1+"<td style='text-align:left' width='"+widthValue+"%'>  </td>"
														}
													}else{
														if(flag2){
															if(bedData.textFieldValue!="null" && bedData.textFieldValue!=""){
															k1=k1+"<tr><td style='text-align:left;display:table' width='"+widthValue+"%'>  </td>"
															count--;
															flag2=false;
															}
														}else{
															count--;
															k1=k1+"<td style='text-align:left;display:table' width='"+widthValue+"%'>  </td>"
														}
													}
													date=bedData.date;
													var generate = bedData.generatedBy.split("-");
													generatedBy=generate[1];
													generatedId = generate[0];
													//generatedBy=bedData.generatedBy;
													templateCount=bedData.templateCount;
													templateID=bedData.tempId;
													templateDesc=bedData.templtDesc;
												}else{
													unWriteFields=true;
													if(count == 0){
														//count=3;
														count	=	column;
														//k=k+"</tr>"
														k1=k1+"</tr>"
														flag2	=	true;
													}
													if(header > 0){
														header--;
														//k=k+"<tr><td>"+bedData.textFieldName+"</td>"
														if(flag2){
															k=k+"<tr><td style='text-align:left' class='hder' width='"+widthValue+"%'><b>"+bedData.textFieldName+"</b></td>"
															k1=k1+"<tr><td style='text-align:left;white-space: pre-line;' width='"+widthValue+"%'>"+bedData.textFieldValue+"</td>"
															count--;
															flag2=false;
														}else{
															k=k+"<td style='text-align:left' style='text-align:left' class='hder' width='"+widthValue+"%'><b>"+bedData.textFieldName+"</b></td>"
															count--;
															k1=k1+"<td style='text-align:left;white-space: pre-line;' width='"+widthValue+"%'>"+bedData.textFieldValue+"</td>"
														}
													}else{
														if(flag2){
															k1=k1+"<tr><td style='text-align:left;white-space: pre-line;' width='"+widthValue+"%'>"+bedData.textFieldValue+"</td>"
															count--;
															flag2=false;
														}else{
															count--;
															k1=k1+"<td  style='text-align:left;white-space: pre-line;' width='"+widthValue+"%'>"+bedData.textFieldValue+"</td>"
														}
													}
													date=bedData.date;
													var generate = bedData.generatedBy.split("-");
													generatedBy=generate[1];
													generatedId = generate[0];
													//generatedBy=bedData.generatedBy;
													templateCount=bedData.templateCount;
													templateID=bedData.tempId;
													templateDesc=bedData.templtDesc;
												}
											}
										}
									});
									//console.log("tppLen---"+tppLen);
									if(flag){
										$("#searchSaveData").append(k);
										k="";
									}else{
										k	 = k+"</tr>"
										k1	 = k1+"</tr>"
										if(unWriteFields){
											$('#'+tableName).append(k);
											$('#'+tableName).append(k1);
											unWriteFields	= false;
										}
										k="";
										k1="";
									}
									k="<tr class=spaceUnderHdr id=WellsDVTScoreRow style=display:none><td colspan='3'>0-2 DVT unlikely Consider d-dimer test to rule out DVT.</br>2 or >2 DVT likely Consider imagine veins in the leg.</td></tr>"
									$("#searchSaveData").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=nutritionalAssessmentRow style=display:none><td colspan='3'>If the score is less than 11, advise Dietitian Consultation.</td></tr>"
									$("#searchSaveData").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=morseFallRiskAssessmentRow style=display:none><td colspan='3'><table width=100%><tr><td align=left><b>Risk Level</b></td><td align=left><b>Morse Fall Scale Score</b></td><td align=left><b>Action</b></td></tr><tr><td>1. Low Risk</td><td>0-24</td><td>Implement low risk fall prevention Interventions.</td></tr><tr><td>2. Medium Risk Interventions.</td><td>25-44</td><td>Implement Medium risk fall prevention</td></tr><tr><td>3. High Risk</td><td>45 & Higher</td><td>Implement High risk fall prevention Interventions.</td></tr></table></td></tr>"
									$("#searchSaveData").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=bradenPressureUlcerRiskAssessmentRow style=display:none><td colspan='3'>Patients with a total score of 18 or less are considered to be at risk of developing pressure ulcers.</br>19-23=No risk, 15-18=Low risk, 13-14=Moderate risk, 10-12=High risk, <=9=Very High Risk.</br></br><b>Code Characteristics:</b></br></br>1. Non blanchable erythema of intact skin that does not resolve within 1hr of pressure relief.</br>2. Partial thickness skin loss involving epidermis and/or dermis.</br>3. Full thickness skin loss involving damage or necrosis to the subcutaneous tissue that may extend down to but not through the fascia.</br>4. Full thickness skin loss involving damage or necrosis to muscle, bone or supporting structures.</br>N/A- unable to stage, Accurate staging not possible due to extensive necrotic tissue.</td></tr>"
									$("#searchSaveData").append(k);
									k="";
									k="<tr class=spaceUnderHdr id=behaviouralRatingScaleRow style=display:none><td colspan='3'>Functional activity score(Cough / movement)</br>A - No Limitation</br>B - Mild Limitation</br>C - Severe Limitation</br># (Relative to baseline)</br></br>*Assess muscle tone in patients with spinal cord lesion or injury at a  level above the lesion injury. Assess patients with hemiplegia on the unaffected side.</br></br>** This item cannot be measured in patients with artificial airways.</td></tr>"
									$("#searchSaveData").append(k);
									k="";
									if(end!=""){
										$("#searchSaveData").append(end);
										end="";
									}
									k="<tr><td colspan='3' align='right'><font color=#0042AE>"+generatedBy+"</font>&nbsp;&nbsp;&nbsp;&nbsp;<input type=button id=print name=print value=Print /></td></tr>"
									$("#searchSaveData").append(k);
									k="";
								});
							});
							if(templateDesc1.toUpperCase()=="WELLS DVT SCORE"){
								document.getElementById("WellsDVTScoreRow").style.display="table-row";
							}else if(templateDesc1.toUpperCase()=="MORSE FALL RISK ASSESSMENT"){
								document.getElementById("morseFallRiskAssessmentRow").style.display="table-row";
							}else if(templateDesc1.toUpperCase()=="NUTRITIONAL ASSESSMENT"){
								document.getElementById("nutritionalAssessmentRow").style.display="table-row";
							}else if(templateDesc1.toUpperCase()=="BRADEN PRESSURE ULCER RISK ASSESSMENT"){
								document.getElementById("bradenPressureUlcerRiskAssessmentRow").style.display="table-row";
							}else if(templateDesc1.toUpperCase()=="BEHAVIOURAL RATING SCALE"){
								document.getElementById("behaviouralRatingScaleRow").style.display="table-row";
							}
							if(!(document.getElementById('attndDoc').innerHTML==generatedBy)){
								$.ajax({
									type: "GET",
									url: "clinicalRecordAjaxAction.do?dispatch=getUserInfoByUserId&userId="+generatedId,
									dataType:"json",
									success: function(data){
										if(data.userDetails.length){
											$.each(data.userDetails, function(i,data){
												if(data.userTypeId==1086 || data.userTypeId==1106){//type is Doctor or Doctor cum Surgeon
													if(epType=='opd' || epType=='hlck' || epType=='proc'){
														document.getElementById('attendingDoctorLbl').innerHTML =	'Consulting Doctor';
														document.getElementById('attndDoc').innerHTML = generatedBy;
														document.getElementById('attndDocDept').innerHTML = data.userDeptDesc;
													}else{
														document.getElementById('consultByTbl').style.display='table';
														document.getElementById('consultBy').innerHTML = generatedBy;
													}
												}
											});
										}
									}
								});
							}
						}
						
				}
			});
			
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
		
	</script>
</head>
<body id="dt_example">
	<div id="content">
	
		<div id="wrapper1">
		<!--<div class="images">
		<img src="images/logo.jpg" height="auto" width="90px" align="left"  style="margin: 5px;"/>
		</div>-->
		<form  name="clinicalForm" id="clinicalForm">
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%">
									<tr>
										<td><div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
										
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
										
										<td><b>Episode ID</b></td>
										<td>:</td>
										<td><label id="episodeId">-</label></td>
									</tr>
									<tr >	
										<td><b>Speciality</b></td>
										<td>:</td>
										<td><label id="attndDocDept"></b></label></td>
										<!-- <td><b>Attending Doctor</b></td> -->
										<td><strong><label id="attendingDoctorLbl">Attending Doctor</label></strong></td>
										<td>:</td>
										<td><label id="attndDoc"></label></td>
									</tr>
									<tr>	
										<td><strong><label id="admsnDateTilte">Admission Date</label></strong></td>
										<td>:</td>
										<td><label id="admsnDate">-</label></td>
										<%
										if(medDeathDate!=null && !medDeathDate.equals("")){%>
										<td><strong><label id="expireTilte">Expired Date</label></strong></td>
										<td id="expireDateColaon" >:</td>
										<td ><%=userName%></td>
										<%}else{%>
										<td><strong><label id="dischargeDateTilte">Discharge Date</label></strong></td>
										<td id="dischargeDateColaon" >:</td>
										<td><label id="dischargeDate"></label></td>
										<%}
										%>
										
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
							<td width="100%" colspan="1">
								<table width="100%">
									<tr width="100%">
										<td align="center"><h2><u><label id="name123"></center></label></u></h2></td>
									</tr>
								</table>
								<table id="searchSaveData"  border="0" align="center" width="100%">
									<input type="hidden" id="patientId" name="patientId"/>
									<input type="hidden" id="templateId" name="templateId"/>
									<input type="hidden" id="templateCount" name="templateCount"/>
									<input type="hidden" id="templateDesc" name="templateDesc"/>
								</table>
							</td>
						</tr>
					</tbody>
					<!-- <tfoot>
						<tr><td width="100%" colspan="3">
						<table width="100%"><tr><td><img src="images/chlstamp.jpeg" height="auto" width="90px" align="right"  style="margin: 5px;"/></table></tr></td>
						</td></tr>
					</tfoot> -->
				</table>
			</form>
			
		</div>
	</div>
</body>
</html>