<%@ page import="com.cgsl.neura.bean.MasterDischargeSummaryTbl" %>
<%@ page import="com.cgsl.neura.bean.DischargeSummaryTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.ShedulingDetailsTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
 <jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterDischargeSummaryTbl" scope="page" />
 <jsp:useBean id="bean1" class="com.cgsl.neura.bean.DischargeSummaryTbl" scope="page" />
<% Utility util = Utility.getInstance(); 
Hashtable dList		= 	util.getDepartmentListByCondition();
Hashtable empList		= 	util.getEmployeeList();
SimpleDateFormat sdfv1 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm");%>
	<head>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script src="autocompleteManager/cgslJquery.js"></script>
		<script src="js/clinicalScript.js"></script>
		<script language="javaScript" type="text/javascript" src="js/clinicalNoteFun.js"></script>
		<link rel="stylesheet" href="autocompleteManager/jquery-ui.css">
		<script src="autocompleteManager/cgslJquery.js"></script>
	    <script src="autocompleteManager/jquery-ui.js"></script>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<link rel="stylesheet" href="/resources/demos/style.css">
		<script>
		    $(function() {
			$( "#appointmentDate" ).datepicker({
			     minDate: 0,
				 dateFormat : 'dd/mm/yy',
				 maxDate: "+1y"
	    	});
		  });
		   
  </script>
  
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
<link type="text/css" rel="stylesheet" href="css/template.css"/>
<link rel="stylesheet" type="text/css" href="css/jquery.sidr.light.css">
<script language="javaScript" type="text/javascript" src="js/clinicalRecordLoadScript.js"></script>
<script src="autocompleteManager/cgslJquery.js"></script>
<script src="autocompleteManager/jquery-ui.js"></script>
<script src="js/jquery.ui.timepicker.js"></script>
<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript">
</script>
<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.blockUI.js"></script>
<script type="text/javascript" src="js/jquery.session.js"></script>
<script type="text/javascript" src="js/jquery.sidr.min.js"></script>
<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
<script language="javaScript" type="text/javascript" src="js/calendar.js"></script>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
<script language="javaScript" type="text/javascript" src="js/clinicalNoteFun.js"></script>
<script src="js/descOTajax.js"></script>
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8">
		</script>
		<script>
		<%
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
			EpisodeDetailsTbl  form =null;
			if(request.getAttribute("episodeId1")!=null)
			{
			    form = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId",request.getAttribute("episodeId1").toString(),0, 0l);
			}
			Long consultDocId=0l;
			String patientId="";
			String episodeId="";
			String shedulingId="";
			if(form!=null && form.getPatientDetailsTbl()!=null && form.getPatientDetailsTbl().getPatientId()!=null)
				{
				      patientId=form.getPatientDetailsTbl().getPatientId();
				}
				if(form!=null && form.getEpisodeId()!=null)
				{
				      episodeId=form.getEpisodeId();
				}
			if(form!=null && form.getEmpDetailsTbl()!=null && form.getEmpDetailsTbl().getEmployeeId()!=null )
					{
					   consultDocId = form.getEmpDetailsTbl().getEmployeeId();
					}
			ShedulingDetailsTbl sd=	(ShedulingDetailsTbl)util.getObjectWithTwoConditions("ShedulingDetailsTbl","empDetailsTbl.employeeId",Long.toString(consultDocId), "patientDetailsTbl.patientId", patientId);
			if(sd!=null)
			{
			
				shedulingId = sd.getShedulingId();
			}
			else{
			      shedulingId ="";
			}
		
		%>
			function fetchData(idval) {
				document.getElementById("disSummaryId").value = idval;
				document.saveForm.dispatch.value				=	'fetch';
				$('#saveForm').trigger('submit');
			}
			function fetchPreviousData() {
				//document.getElementById("patientId").value = latestidval;
				
				document.saveForm.dispatch.value				=	'fetchPreviousData';
				$('#saveForm').trigger('submit');
			}
			
			function set(target) {
				document.saveForm.dispatch.value				=	target;
			}
			function MM_openBrWindowBook(theURL,winName,features) { 				
				window.open(theURL,winName,features);				 	
			}
			function openre(disSummaryId)
			{
				document.getElementById("disSummaryId").value = disSummaryId;
				//alert(document.getElementById("disSummaryId").value);
				var url = 'dischargeSum.jsp?disSummaryId='+document.getElementById("disSummaryId").value;
				window.open(url,'','scrollbars=yes, resizable=yes,height=400, width=400');
			}
			
			$(document).ready(function(){
				<% 	if(request.getAttribute("patientId1")!=null){
					String pat = request.getAttribute("patientId1").toString();%>
					document.getElementById("patientId").value='<%=pat%>';
				<%	}if(request.getAttribute("episodeId1")!=null){
						String epi = request.getAttribute("episodeId1").toString(); System.out.println("----epi-----"+epi);%>
						document.getElementById("episodeId").value='<%=epi%>';
						//banner start
					<%
						EpisodeDetailsTbl epiBean =(EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl","episodeId",epi,0,0l);
						String patName	=	"";
						long diffDays	=	0;
						if(epiBean.getPatientDetailsTbl()!=null && epiBean.getPatientDetailsTbl().getFirstName()!=null){
							patName=epiBean.getPatientDetailsTbl().getFirstName();
						}if(epiBean.getPatientDetailsTbl()!=null && epiBean.getPatientDetailsTbl().getLastName()!=null){
							patName=patName+" "+epiBean.getPatientDetailsTbl().getLastName();
						}%>
						document.getElementById("visitbanner").innerHTML				=	'<%=epiBean.getEpisodeId()%>';
						document.getElementById("patientId").value				=	'<%=epiBean.getPatientDetailsTbl().getPatientId()%>';
						document.getElementById("patNamebanner").innerHTML			=	'<%=patName%>';
						document.getElementById("patIdbanner").innerHTML				=	'<%=epiBean.getPatientDetailsTbl().getPatientId()%>';
					<%	if(epiBean.getPatientDetailsTbl()!=null && epiBean.getPatientDetailsTbl().getDob()!=null){
								SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());
								String completeAge = util.convertDatetoAge(sdfDate2.format(epiBean.getPatientDetailsTbl().getDob()));
								String yearsAge = "";
								String[] splited = completeAge.split("\\s+");//Split the string by Spaces
								if(splited.length>=2){
									yearsAge = splited[0]+" "+splited[1];
								}else {
									yearsAge = "0 Years";
								}%>		
									document.getElementById("years").innerHTML		=	'<%=yearsAge%>';
					<%	}	
						if(epiBean.getPatientDetailsTbl()!=null && epiBean.getPatientDetailsTbl().getMasterGenderTbl()!=null && epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){%>
							document.getElementById("genderbanner").innerHTML		=	'<%=epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
					<%	}if(epiBean.getPatientDetailsTbl()!=null && epiBean!=null){	
										 String	epp =	util.getPatientPayerType(epiBean.getPatientDetailsTbl().getPatientId(),epiBean.getEpisodeId());
										if(epp!=null && !epp.equals("")){	%>
										document.getElementById("categorybanner").innerHTML	='<%=epp%>';
									<%	}	
						}if(epiBean.getGeneratedTime()!= null) { %>
						document.getElementById("admDatebanner").innerHTML				=	'<%=sdfv1.format(epiBean.getGeneratedTime())%>';
				<%	}
				
					String bedDetails	=	util.getBedDetailsForDietitianWL(epiBean.getPatientDetailsTbl().getPatientId(), epiBean.getEpisodeId());	
									if(bedDetails!=null && !bedDetails.equals("")){%>
										var bed				=	'<%=bedDetails%>';
										var temp			=	bed.split(",");
										document.getElementById("roombanner").innerHTML			=	temp[0];
										document.getElementById("nurseStationbanner").innerHTML	=	temp[1];
								<%	}
								if(epiBean!=null ){ 
									String medDisDate = util.getSingleColumnFromTblWithTwoConditions("generatedTime", "MedicalDischargeDetailsTbl", "episodeDetailsTbl.episodeId", episodeId, "cancelFlag", "0");
									  if(medDisDate!=null && !medDisDate.equals("") ){ System.out.println("---------medcal-------------------");%>
											document.getElementById("disDatebanner").innerHTML		=	'<%=sdfv1.format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(medDisDate))%>';
										<%}else{ System.out.println("--------------ip empty--------------");%>
											var stamp = new Date();
											var currentDate = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
											document.getElementById("disDatebanner").innerHTML		=	currentDate;
									<%	}
									
								}
					}if(request.getAttribute("dischargeSummaryId")!=null){
				String disId = request.getAttribute("dischargeSummaryId").toString();%>
				document.getElementById("disSummaryId").value='<%=disId%>';	
				<%	}if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					alert('<%=status%>');
					/*jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Pre Anaesthesia Notes', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });*/
					//self.close();
					openre(document.getElementById("disSummaryId").value);
					//window.opener.location.reload();
			<%	} 	%>
				loadValues("");
				$('.jqte-test').jqte();
			});
			function loadValues(text){
			<%	String resValue="";
				String resValue1="";
				if(request.getAttribute("savedDSBean")!=null){
					bean1 = (DischargeSummaryTbl)request.getAttribute("savedDSBean");
					if(bean1.getGeneratedDate()!=null){%>	
							document.getElementById("genDate").value		=	'<%=sdft.format(bean1.getGeneratedDate())%>';
					<% 	}if(bean1.getDisSummaryId()!=null){%>	
							document.getElementById("discdesc").value		=	'<%=bean1.getDiscdesc()%>';
					<% 	}if(bean1.getEpisodeDetailsTbl().getEpisodeId()!=null){%>	
							document.getElementById("episodeId").value		=	'<%=bean1.getEpisodeDetailsTbl().getEpisodeId()%>';
					<% 	}if(bean1.getGeneratedBy()!=null && !bean1.getGeneratedBy().equals("")){ %>
							document.getElementById("genBy").value=	'<%=bean1.getGeneratedBy()%>';
					<%  }else{ %>
							document.getElementById("genBy").value='';
					<% 	}if(bean1.getEditorData()!= null  && !bean1.getEditorData().equals("")) {
							resValue1	=	bean1.getEditorData().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
						} %>
						var temp1 = '<%=resValue1%>';
						//alert('<%=resValue1%>');
						document.getElementById('editorData').value =	temp1;
						document.getElementById('editorTable').style.display="table";
				<% 	} else if(request.getAttribute("savedPreviousDSBean")!=null){
						bean1 = (DischargeSummaryTbl)request.getAttribute("savedPreviousDSBean");
						if(bean1.getDiscdesc()!=null){%>	
								document.getElementById("discdesc").value		=	'<%=bean1.getDiscdesc()%>';
						<% 	}if(bean1.getEditorData()!= null  && !bean1.getEditorData().equals("")) {
								resValue1	=	bean1.getEditorData().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
							} %>
							var temp1 = '<%=resValue1%>';
							//alert('<%=resValue1%>');
							document.getElementById('editorData').value =	temp1;
							document.getElementById('editorTable').style.display="table";
						<%
					}else {  
						if(request.getAttribute("dischSummBean")!=null){
							bean = (MasterDischargeSummaryTbl)request.getAttribute("dischSummBean");
							if(bean.getDisSummaryId()!=null){%>	
								document.getElementById("discdesc").value		=	'<%=bean.getDisSummaryId()%>';	
						<% 	}if(bean.getEditorData() != null  && !bean.getEditorData().equals("")) {
								resValue	=	bean.getEditorData().toString().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
							} %>
								var tempHistory = '<%=resValue%>';
								document.getElementById('editorData').value =	tempHistory;
								document.getElementById('editorTable').style.display="table";
					<% 	} 
					} %>
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			}	
		</script>
</head>
<body>
	<div id="content">            
           <div id="wrapper">
			<div style="" id="titletxt">
				<h3>Diet Summary</h3>    
			</div>
			<form name="saveForm" id="saveForm" action="DietSummaryCli.do" method="post">	
			<%	
					if(form!=null && form.getEpisodeType()!=null && form.getEpisodeType().equalsIgnoreCase("rtd")){%>
				<table width="100%">
					<tr>
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<TR>
										<TD width="5%" align="left" >Patient Name</TD>
										<TD width="21%" align="left">:&nbsp;&nbsp;<strong><label id="patNamebanner" value=""></label></strong></TD>
										<TD width="10%" align="left">Patient ID</TD>
										<TD width="14%" align="left">:&nbsp;&nbsp;<strong><label id="patIdbanner" value=""></label></strong></a></TD>
										<TD width="10%" align="left">Visit ID</TD>
										<TD width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visitbanner" value=""></label></strong></TD>
									</TR>
									<TR>
										<TD  width="15% align="left">Age</TD><TD align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></TD>
										<TD width="15% align="left">Gender </TD><TD align="left">:&nbsp;&nbsp;<strong><label id="genderbanner" value=""></label></strong></TD>
										 <TD width="15% align="left">RT No</TD><TD align="left">:&nbsp;&nbsp;<strong><label id="rtNo" value=""></label></strong></TD>
									</TR>
									<TR>
										<TD  width="15%" align="left">Date of Admission</TD>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="admDatebanner" value=""></label></strong></TD>
										<TD width="15%" align="left">Patient Category</TD>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="categorybanner" value=""></label></strong></TD>
										<TD  width="15%" align="left">Discharge Date</TD>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="disDatebanner" value=""></label></strong></TD></TD>
									</TR>
								</table>
							</div>
						</td>
					</tr>
				</table>
				<%			}else{%>
				<table width="100%">
					<tr>
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<TR>
										<TD width="10%" align="left" >Patient Name</TD>
										<TD width="21%" align="left">:&nbsp;&nbsp;<strong><label id="patNamebanner" value=""></label></strong></TD>
										<TD width="10%" align="left">Patient ID</TD>
										<TD width="14%" align="left">:&nbsp;&nbsp;<strong><label id="patIdbanner" value=""></label></strong></a></TD>
										<TD width="10%" align="left">Visit ID</TD>
										<TD width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visitbanner" value=""></label></strong></TD>
									</TR>
									<TR>
										<TD align="left">Age</TD><TD align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></TD>
										<TD align="left">Gender </TD><TD align="left">:&nbsp;&nbsp;<strong><label id="genderbanner" value=""></label></strong></TD>
										<TD align="left" width="11%">Bed/Nursing Station</TD>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="roombanner" value=""></label></strong> / <strong><label id="nurseStationbanner" value=""></label></strong></TD>
									</TR>
									<TR>
										<TD width="15%" align="left">Date of Admission</TD>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="admDatebanner" value=""></label></strong></TD>
										<TD  width="15%" align="left">Patient Category</TD>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="categorybanner" value=""></label></strong></TD>
										<TD  width="15%" align="left">Discharge Date</TD>
										<TD align="left">:&nbsp;&nbsp;<strong><label id="disDatebanner" value=""></label></strong></TD></TD>
									</TR>
								</table>
							</div>
						</td>
					</tr>
				</table>
				<%}
				%>
				<table width="100%" border="0">
					<tr>
						<td width="100%"> 
							<table width="100%">
								<tbody>									
									 
									<tr>
							<td  width="10%" align="right">Diet desc<span class="mandatory">*</span></td>
							<td  width="12%" ><select id="discdesc" name="discdesc"class="input_field_mdropdown validate[optional]"onchange="fetchData(this.value);">
								<option value="">Select</option>
			
			<% 					try {
									Hashtable ht		= 	util.getDischargeDescList();
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									int id				=	0; 
									String desc			=	"";
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();	%>
											<option value="<%=id%>"> <%=desc%></option>					 
			<%							}
									}
								} catch(Exception ex) {
									ex.printStackTrace();
								} 	%>
								</select>
							</td>
						</tr> 
						</table>
							 <table id="editorTable" width="100%" style="display:none">
								<tr>
									<td>
										<textarea name="editorData" id ="editorData" class="jqte-test" rows="12" cols="80"></textarea>
									</td>
								</tr> 
							</table> 
							<table width="100%" align="left">
								<tbody>
									<tr>
								<%	if(request.getAttribute("savedDSBean")!=null){ 
								bean1 = (DischargeSummaryTbl)request.getAttribute("savedDSBean");
								if(bean1.getDisSummaryId()!=null){
								%>       
								        <td><input type="submit" id="update" name="update" value="Update" onclick="set('update1')"><input type="button" id="print" name="print" value="Print" onclick="openre('<%=bean1.getDisSummaryId()%>')"/></td>
								<%	}
								}else if(request.getAttribute("dischSummBean")!=null || request.getAttribute("savedPreviousDSBean")!=null){	%>	
									<td> <input type="submit" align="center" id="save" name="save" value="Save" onclick="set('save1')"/></td>
								<%}%>
								</tr>
									<tr>
											<input type="hidden" name="dispatch" id="dispatch"/>
											<input type="hidden" name="disSummaryId" id="disSummaryId" value='<%=bean1.getDisSummaryId()%>'/>
											<input type="hidden" name="patientId" id="patientId"/>
											<input type="hidden" name="episodeId" id="episodeId"/>
											<input type="hidden" name="scheduleId" id="scheduleId" value='<%=shedulingId%>'/>
											<input type="hidden" id="genDate"  name="genDate" value=""/>
				                            <input type="hidden" id="genTime"  name="genTime" value=""/>
				                            <input type="hidden" id="genBy"  name="genBy" value=""/>
											<input type="hidden" name="consultingDoctor" id="consultingDoctor"/>
											<input type="hidden" name="deptId" id="deptId"/>
											<input type="hidden" name="deptId1" id="deptId1"/>
											<input type="hidden" name="deptId2" id="deptId2"/>
											<input type="hidden" name="consultingDoctor2" id="consultingDoctor2"/>
											<input type="hidden" name="consultingDoctor1" id="consultingDoctor1"/>
									</tr>
								</tbody>
							</table>
						</td>
					</tr>
				</table>			
			</form>
		</div>
	</div>
</body>
