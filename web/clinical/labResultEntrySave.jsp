<%@page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="org.hibernate.Session" %>
<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.ParametersValueTbl"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<% Utility util = Utility.getInstance(); %>
<%@ page import="java.util.Hashtable"%>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.SampleCollectionSearchInputVO" scope="page" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Lab Result Entry ::..</title>
		
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>	
		<script src="autocompleteManager/cgslJquery.js"></script>
		
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		
		<script>
		window.moveTo(0,0); 
		window.resizeTo(screen.availWidth ,screen.availHeight);
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			String uID = ""; 
			ArrayList list=new ArrayList();
			ArrayList list1=new ArrayList();
			HttpSession session1=request.getSession();
			UserProfilesTbl user=(UserProfilesTbl)session1.getAttribute("LoginDetails");
		%>
			function checkAll(len){
				var i =0;
				var flag = true;
				for(i = 0; i<len; i++){
					if(!document.getElementById('check' +i).checked){
						flag = false;
						break;
					}
				}
				if(flag == false){
					alert(" check all the rows");
				}
				return flag;
			}
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				window.open(theURL,winName,features);
			}
			function GetValueFromChild(myVal1){
				document.resultSample.patientID.value=myVal1;
			}
			function currDateNTime(){
				var currMonth = new Date().getMonth();
				var currYear = new Date().getFullYear();
				var currDay = new Date().getDate();
				document.getElementById("currentDate").value = currDay+"/"+(currMonth+1)+"/"+currYear ;
				var currHH = new Date().getHours();
				var currSS = new Date().getSeconds();
				var currMM = new Date().getMinutes();
				document.getElementById("currentTime").value = currHH+":"+currMM+":"+currSS;
			}	
			function setDefaultVal(patientid,sampleid,testgroupid,testid,episodeid,testName){
				document.getElementById('patientID').value=patientid;
				document.getElementById('testID').value=testid;
				document.getElementById('sampleID').value=sampleid;
				document.getElementById('testgroupID').value=testgroupid;
				document.getElementById('episodeID').value=episodeid;
				document.getElementById('testnameTest').value=testName;
			}
			function mandatoryFields(uID){
				var tbl = document.getElementById('tableOne');
				var tlen = tbl.rows.length;
				for(var i=0;i<tlen;i++){
					var uID1= document.getElementById('uniqueID'+i);
					var resID = document.getElementById('resultID'+uID1).value;
					alert(uID1+" "+resID);
					if(resID!=""){
						alert(" Result Entry is required ");
						return false;
					}
				}
				return true;
			}	
			function mandatory(){
				var pateintId=document.getElementById('patientID').value;
				var fromDate = document.getElementById('dateFrom').value;
				var toDate = document.getElementById('dateTo').value;
				var testID=document.getElementById('testID').value;
				if(pateintId=="" && fromDate=="" && toDate=="" && testID==""){
					alert("Enter Some Search Criteria");
					return false;
				}else
					return true;
			}
			function datecheck() {
				var date1=document.resultSample.dateFrom.value;
				var date2=document.resultSample.dateTo.value;
				if(date1==""){
					alert("Enter From Date");
					document.resultSample.dateFrom.focus();
					return false;
				}
				if(date2==""){
					alert("Enter To Date");
					document.resultSample.dateTo.focus();
					return false;		
				}   
				if(date1!="" && date2==""){
					alert("Enter To Date");
					document.resultSample.dateTo.focus();
					return false;
				}
				if(date2!="" && date1==""){
					alert("Enter From Date");
					document.resultSample.dateFrom.focus();
					return false;
				}
				var day1;
				var day2;
				var month1;
				var month2;
				var year1;
				var year2;
				var date1array=new Array();
				date1array=date1.split('/');
				day1=date1array[0];
				month1=date1array[1];
				year1=date1array[2];
				var date2array=new Array();
				date2array=date2.split('/');
				day2=date2array[0];
				month2=date2array[1];
				year2=date2array[2];
				var date11=new Date(year1,month1-1,day1);
				var date22=new Date(year2,month2-1,day2);
				var today=new Date();
				if(today.getTime()< date11.getTime()){
					alert("From Date should Not be greater than Current Date");
					return false;
				}else if(today.getTime()< date22.getTime()){
						alert("To Date should Not be greater than Current Date");
						return false;
				}else if (date11.getTime()>date22.getTime()){
					alert("To date should be greater than From date");
					return false;
				}else{
					document.resultSample.submit();
					return true;
				}
			}
			function check(){
				if(!datecheck())
					return false;
				else
					return true;
			}
			function set(target){
				document.resultSample.dispatch.value=target;
			}
			function resultTest(j){
			    var paramValue    =  document.getElementById('paramLength').value;
			    var result	    =	document.getElementById('result'+j).value;
				if(result!=""){
					for(var i=0;i<paramValue;i++){
							var value1  =   document.getElementById('value1'+i).innerHTML;
							var value2  =   document.getElementById('value2'+i).innerHTML;
							var operators = {
									'>':  function(a, b) { return a > b},
									'<':  function(a, b) { return a < b },
									'>=': function(a, b) { return a >= b },
									'<=': function(a, b) { return a <= b },
									'=':  function(a, b) { return a = b},											 
							};
							var op1  =  document.getElementById('oper1'+i).textContent;
							var op2  =  document.getElementById('oper2'+i).textContent;
							if( document.getElementById('prefix'+i).innerHTML == "critical"){
							     
								if(operators[op1](Number(result), Number(value1))){
										document.getElementById('result'+j).style.color="red";
										document.getElementById('prefixtype1'+j).value = "L";
										return alert("Critical Lower");
								}else if(operators[op2](Number(result), Number(value2))){
										document.getElementById('result'+j).style.color="red";
										document.getElementById('prefixtype1'+j).value = "H";
										return alert("Critical Higher");
								
								}else{
									document.getElementById('result'+j).style.color="green";
									document.getElementById('prefixtype1'+j).value = "N";
									return true;
								}
							}else if(document.getElementById('prefix'+i).innerHTML == "abnormal"){
								//alert("1");
								if(operators[op1](Number(result), Number(value1))){
										//alert("2");
										document.getElementById('result'+j).style.color="red";
										document.getElementById('prefixtype1'+j).value = "L";
										return alert("Abnormal Lower");
								}else if(operators[op2](Number(result), Number(value2))){
										//alert("3");
										document.getElementById('result'+j).style.color="red";
										document.getElementById('prefixtype1'+j).value = "H";
										return alert("Abnormal Higher");
								
								}else{
									document.getElementById('result'+j).style.color="green";
									document.getElementById('prefixtype1'+j).value = "N";
									return true;
								}
							
							}
					}
				}else{
					alert("please enter result");
				}           
		    }
			
			/* function resultTest1(j){
			    var paramValue    =  document.getElementById('paramLength').value;
			    var result	    =	document.getElementById('result'+j).value;
				//alert(""+result);
				if(result!=""){
					for(var i=0;i<paramValue;i++){
							var value1  =   document.getElementById('value1'+i).innerHTML;
							var value2  =   document.getElementById('value2'+i).innerHTML;
							var operators = {
									'>':  function(a, b) { return a > b},
									'<':  function(a, b) { return a < b },
									'>=': function(a, b) { return a >= b },
									'<=': function(a, b) { return a <= b },
									'=':  function(a, b) { return a = b},											 
							};
							var op1  =  document.getElementById('oper1'+i).textContent;
							var op2  =  document.getElementById('oper2'+i).textContent;
							if(operators[op1](Number(result), Number(value1)) && operators[op2](Number(result), Number(value2))){
									document.getElementById('result'+j).style.color="black";
									document.getElementById('prefixtype1'+j).value = "N";
									return alert("normal");
							}
							if( document.getElementById('prefix'+i).innerHTML == "critical"){
									if(operators[op1](Number(result), Number(value1))){
										document.getElementById('result'+j).style.color="red";
										var pName  =   document.getElementById('patName').innerHTML;
										var pId  =   document.getElementById('patientId').innerHTML;
										var testname  =   document.getElementById('testnameid').innerHTML;
										var mobile = document.getElementById('docphoneno').value;
										//var mobile  =  "0004587965";
										//sendSms(testname,pId,pName,mobile);
										document.getElementById('prefixtype1'+j).value = "C";
										return alert("critical");
									}else if(operators[op2](Number(result), Number(value2))){
										document.getElementById('result'+j).style.color="red";
										var pName  =   document.getElementById('patName').innerHTML;
										var pId  =   document.getElementById('patientId').innerHTML;
										var testname  =   document.getElementById('testnameid').innerHTML;
										var mobile = document.getElementById('docphoneno').value;
										//var mobile  =  "0004587965";
										//sendSms(testname,pId,pName,mobile);
										document.getElementById('prefixtype1'+j).value = "C";
										return alert("critical");
									}
							}
					}
					document.getElementById('result'+j).style.color="black";
					document.getElementById('prefixtype1'+j).value = "A";
					return alert("abnormal");
				}else{
					alert("please enter result");
				}           
		    } */
			
			
		
				function sendSms(testname,patientId,patname,mobile){
						$.ajax({
							type: "POST",
							url: "ajaxAction.do?dispatch=getSmsAjax&testname="+testname+"&patientId="+patientId+"&patname="+patname+"&mobile="+mobile,
							dataType:"json",
							success: function(data){
								if(data.Messages.length){
								
							    }
							}
						});
				}
			
			function openImage(path){
				var url='labImage.jsp?path='+path;
				window.open(url,'123','height=600, width=1000');
			}
			function openViewImage(pid,eid,uid){
				var url='labViewImage.jsp?pid='+pid+'&eid='+eid+'&uid='+uid;
				window.open(url,'123','height=200, width=400');
			}
			function SetAllCheckBoxes(FormName, AreaID, CheckValue){
				if(!document.forms[FormName])
					return;
				var objCheckBoxes = document.getElementById(AreaID).getElementsByTagName('input');
				if(!objCheckBoxes)
					return;
				var countCheckBoxes = objCheckBoxes.length;
				if(!countCheckBoxes)
					objCheckBoxes.checked = CheckValue;
				else
					for(var i = 1; i < countCheckBoxes; i++)
						objCheckBoxes[i].checked = CheckValue;
			}
			
			function GetValue(){
				document.getElementById('ressearch').click();
			}
			function mess(msg){
				if(msg!=""){
					alert(msg);
					opener.document.getElementById("resetPage").click();
					self.close();
				}
		<%		if(request.getAttribute("empty")!=null) {%>
					alert('No result found');
		<% 		} %>
			}
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			} 
			
		$(document).ready(function (){
				<%	String msg = "";
				if(request.getAttribute("Message")!=null){
				  msg = (String)request.getAttribute("Message");
				}
				uID = ""; 
				list=new ArrayList();
				list1=new ArrayList();
				EpisodeDetailsTbl epiBean = null;
				
				session1=request.getSession();
				if(request.getAttribute("ResultSaveList")!=null && !request.getAttribute("ResultSaveList").equals("")){	
					list =(ArrayList)request.getAttribute("ResultSaveList");
					list1 =(ArrayList)request.getAttribute("ResultSaveList");
					session1.setAttribute("ResultSaveList",list);
					
					if(list.size()==0){%>
						alert("please assign test parameters to test");
						document.getElementById("save").style.display="none";
					<%}
				}
				user=(UserProfilesTbl)session1.getAttribute("LoginDetails");
				if(request.getAttribute("searchCriteria")!=null){
				   form1 =(SampleCollectionSearchInputVO)request.getAttribute("searchCriteria");
				} 
				if(list.size()>0 ){
					Iterator itr = list.iterator();
					while(itr.hasNext()){
						String floorName="";
						String bedNo="";
						String nursingStn="";
						String episodeId="";
					    String fName="";
						String lName="";
						LabResultTbl resultVOItr= (LabResultTbl)itr.next(); 
						
						
						if(resultVOItr.getEpisodeDetailsTbl()!=null && resultVOItr.getEpisodeDetailsTbl().getEpisodeId()!=null){
							episodeId	=	resultVOItr.getEpisodeDetailsTbl().getEpisodeId();
							
						}
						String ptntId = resultVOItr.getPatientDetailsTbl().getPatientId();
						//epiBean = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "patientDetailsTbl.patientId", ptntId, 0, 0);
						epiBean = (EpisodeDetailsTbl)util.getObject("EpisodeDetailsTbl", "episodeId", episodeId, 0, 0);
						if(epiBean!=null && epiBean.getPatientDetailsTbl()!=null){
							if(epiBean.getPatientDetailsTbl().getFirstName()!=null){
							fName	=	epiBean.getPatientDetailsTbl().getFirstName();
							}
							if(epiBean.getPatientDetailsTbl().getLastName()!=null){
							lName	=	epiBean.getPatientDetailsTbl().getLastName();
							}
						}
						if(epiBean.getPatientDetailsTbl().getPatientId()!=null){%>
							document.getElementById("patientId").innerHTML		=	'<%=resultVOItr.getPatientDetailsTbl().getPatientId()%>';
					  <%}
					    if(epiBean.getPatientDetailsTbl().getPhotoIdCard() != null) {
							
							byte[] patIdCardImage;
							patIdCardImage=Base64.encodeBase64(epiBean.getPatientDetailsTbl().getPhotoIdCard());%>
							document.getElementById('imagePath').style.display='block';
							createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			<%			}else{
							if(epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
								document.getElementById('imagePath').style.display='block';
								photoCard.setAttribute("src", "images/femaleImage.jpeg");
			<%				} else {%>
								document.getElementById('imagePath').style.display='block';
								photoCard.setAttribute("src", "images/maleImage.jpeg");
			<%				}		
						}
						if(resultVOItr.getMasterTestParametersTbl()!=null && resultVOItr.getMasterTestParametersTbl().getQualitativeResult()!=null && resultVOItr.getMasterTestParametersTbl().getResultType().equalsIgnoreCase("Template")){%>
							document.getElementById('templateTable').style.display="table";
					<%	}
						
						episodeId = epiBean.getEpisodeId();
						
						BookBedTbl bookBedBean	= null;
						if(ptntId!=null && !ptntId.equals("") && episodeId!=null && !episodeId.equals("")){										
						bookBedBean	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", ptntId, "episodeDetailsTbl.episodeId", episodeId);
						}
						if(bookBedBean!=null){
							if(bookBedBean.getMasterBedTbl()!=null){
								if(bookBedBean.getMasterBedTbl().getBedCode()!=null){
									bedNo	=	bookBedBean.getMasterBedTbl().getBedCode();%>
									document.getElementById("bedno").innerHTML	=	'<%=bookBedBean.getMasterBedTbl().getBedName()%>';
									<%
									}
									if(bookBedBean.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()!=null){
										floorName	=	bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();%>
											document.getElementById("floor").innerHTML	=	'<%=bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc()%>';
											<%
									}
									if(bookBedBean.getMasterBedTbl().getNursingCategoryTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl()!=null && bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()!=null ){
										nursingStn	=	bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();%>
										document.getElementById("nurstn").innerHTML	=	'<%=bookBedBean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()%>';
										<%
									}
								}
						}
					  	if(epiBean.getPatientDetailsTbl()!=null && epiBean.getPatientDetailsTbl().getFirstName()!=null ){%>	
							
							document.getElementById("patName").innerHTML		=	'<%=fName+"  "+lName%>';
							document.getElementById('patientName').value		=	'<%=fName+"  "+lName%>'; 
				 	 	<%}
					    if(epiBean.getPatientDetailsTbl()!=null && epiBean.getPatientDetailsTbl().getDob()!=null){
							SimpleDateFormat sdfDate1 = new SimpleDateFormat("dd/MM/yyyy");
							SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	%>		
							document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdfDate2.format(epiBean.getPatientDetailsTbl().getDob()))%>';
					    <%}	
						  if(epiBean.getPatientDetailsTbl()!=null && epiBean.getPatientDetailsTbl().getMasterGenderTbl()!=null && epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){%>
							document.getElementById("gender").innerHTML		=	'<%=epiBean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
						<%}	
						  if(epiBean.getEpisodeId()!=null){%>
							document.getElementById("visit").innerHTML		=	'<%=epiBean.getEpisodeId()%>';
						<%}
						   if(epiBean.getEmpDetailsTbl()!=null){
							   String fName1="";
							   String lName1="";
						   	   if(epiBean.getEmpDetailsTbl().getFirstName()!=null){
							   		fName1=epiBean.getEmpDetailsTbl().getFirstName();
						   	   }
							   if(epiBean.getEmpDetailsTbl().getLastName()!=null){
							   		lName1=epiBean.getEmpDetailsTbl().getLastName();
						   	   }%>
						   		document.getElementById("doctor").innerHTML		=	'<%=fName1+"  "+lName1%>';
					  <%  }
						   if(epiBean.getEmpDetailsTbl()!=null && epiBean.getEmpDetailsTbl().getEmergencyNo() != null){%>
							document.getElementById("docphoneno").value		=	'<%=epiBean.getEmpDetailsTbl().getEmergencyNo()%>';
					<%     }
					}
				}	%>
				$('.jqte-test').jqte();
				$("#resultSample").validationEngine(); 
			});
		</script>
	</head>
	
	<body onload='mess("<%=msg%>")'>
		<div id="content">            
			<div id="wrapper1">
				<div style="" id="titletxt">
					<h3>Lab Result Entry</h3>    
				</div>
			<form name="resultSample" id="resultSample"  enctype="multipart/form-data" action="resultentryaction.do" method="post">
				<table width="100%" border="0">
					<tr>
						<td>
							<table width=100%>
								<%
								if(epiBean!=null && epiBean.getEpisodeType()!=null){
									if(epiBean.getEpisodeType().equalsIgnoreCase("ipd") || epiBean.getEpisodeType().equalsIgnoreCase("dac") || epiBean.getEpisodeType().equalsIgnoreCase("emg")){%>
										<table width="100%">
											<tr>
												<td>
													<div id="patientBanner" class="patientBanner">
													<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
														<tr>
															<td width="13%" align="left">Patient Name</td>
															<td width="15%" align="left">:&nbsp;&nbsp;<strong><label id="patName" name="patName" ></label></strong></td>
															<td width="13%" align="left">Patient ID</td>
															<td width="13%" align="left">:&nbsp;&nbsp;<strong><label id="patientId" name="patientId"></label></strong></td>
															<td width="15%" align="left">Age</td>
															<td width="20%" align="left">:&nbsp;&nbsp;<strong><label id="years" name="years"></label></strong></td>
															<td width="20%" rowspan="4" align="right"><div style="display:none;padding-top: 6px;" id="imagePath" ><img id="photoCard" width="60" height="60"></div></td>
														</tr>
														<tr>
															<td align="left">Visit ID</td>
															<td align="left">:&nbsp;&nbsp;<strong><label id="visit" name="visit"></label></strong></td>
															<td align="left">Gender </td>
															<td align="left">:&nbsp;&nbsp;<strong><label id="gender" name="gender"></label></strong></td>
															<td align="left">Consulting Doctor</td>
															<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" name="doctor"></label></strong></td>
															<td></td>
														</tr>
														<tr>
															<td align="left">Floor </td>
															<td align="left">:&nbsp;&nbsp;<strong><label id="floor" name="floor"></label></strong></td>
															<td align="left">Nursing station</td>
															<td align="left">:&nbsp;&nbsp;<strong><label id="nurstn" name="nurstn"></label></strong></td>
															<td align="left">Bed Number </td>
															<td align="left">:&nbsp;&nbsp;<strong><label id="bedno" name="bedno"></label></strong></td>
															<td></td>
														</tr>
														
													</table>
												</div>
												<div id="patientbannerRight" class="patientbannerRight"></div>
											</td>
										</tr>
									</table>
									
							  <%}else{%>	
								    <table width="100%">
										<tr>
											<td>
												<div id="patientBanner" class="patientBanner">
													<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
														<tr>
															<td width="15%">Patient Name</td>
															<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" ></label></strong></td>
															<td width="15%">Patient ID</td>
															<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"></label></strong></td>
															<td width="20%" rowspan="4" align="right"><div style="display:none;padding-top: 6px;" id="imagePath" ><img id="photoCard" width="60" height="60"></div></td>
														</tr>
														<tr>
															<td>Age</td>
															<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years"></label></strong></td>
															<td>Visit ID</td>
															<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="visit" name="visit"></label></strong></td>
															<td></td>
														</tr>
														<tr>
															<td>Gender </td>
															<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender"></label></strong></td>
															<td>Consulting Doctor</td>
															<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="doctor" name="doctor"></label></strong></td>
															<td></td>
														</tr>
													</table>
												</div>
											</td>
										</tr>
									</table>
					          <%}}%>
				             
	              <%		int i = 1;
				            int ii=0; %>
					        <tr>
								<td> 
									<!-- <div style="height:300px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA"> -->
										<table border="0" width="100%" id="tableOne" border="1">
											<tr>
												<%	  	String tgrpdesc = "";
												if(request.getAttribute("TGRPDESC")!=null){
												tgrpdesc = (String)request.getAttribute("TGRPDESC");
												}%>
												<th  colspan=16 align="left"><%=tgrpdesc%> </th>
											</tr>
										<tbody>
											<TR class="hder">
												<th>&nbsp;</th>
												<th>Sample ID</th>
												<th>Test Name</th>
												<th>Parameter</th>
												<th>Result Entered By</th>
												<th>UOM</th>
												<th>
													<table width="100%" border="0">
														<tr>Range</tr>
															<tr>
																<th width="25%">PrefixDesc</th>
																<th width="25%">Low</th>
																<th width="25%">High</th>
																<th width="25%">Suffix</th>
															</tr>
													</table>
												</th>
												<th>Result<span class="mandatory" >*</span></th>
												<th>Comments</th> 
												</TR>
							<%						if(list.size()>0){
														String patId="";
														String episodeId="";
														String testGroupname="";
														int testGroupId=0;
														String testname="";
														int testId=0;
														String sampleId="";
														String paramName="";
														String resultType="";
														String uom="";
														String methodology="";
														String methodologyId="";
														Iterator it = list.iterator();
														while(it.hasNext()){
															LabResultTbl resultVO= (LabResultTbl)it.next(); 
															if(resultVO.getPatientDetailsTbl()!=null){
																if(resultVO.getPatientDetailsTbl().getPatientId()!=null && !resultVO.getPatientDetailsTbl().getPatientId().equals("")){
																	patId=resultVO.getPatientDetailsTbl().getPatientId();
																}
															}
															if(resultVO.getEpisodeDetailsTbl()!=null){
																episodeId=resultVO.getEpisodeDetailsTbl().getEpisodeId();
															}
															if(resultVO.getLabSampleTbl()!=null){
																sampleId=resultVO.getLabSampleTbl().getSampleId();
															}
															if(resultVO.getMasterTestgroupTbl()!=null){
																testGroupname=resultVO.getMasterTestgroupTbl().getTestGroupDesc();
																testGroupId=resultVO.getMasterTestgroupTbl().getTestgroupId();
																
															}
															if(resultVO.getMasterTestTbl()!=null){
																testname=resultVO.getMasterTestTbl().getTestDesc();
																
																testId=resultVO.getMasterTestTbl().getTestId();
																if(resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl()!=null && resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterMethodologySpTbl()!=null){
																	methodology=resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterMethodologySpTbl().getMethodologySpDesc();
																	methodologyId=resultVO.getMasterTestTbl().getMsMatServiceHeaderSpTbl().getMasterMethodologySpTbl().getMethodologySpId();
																}
															}
															if(resultVO.getMasterTestParametersTbl()!=null){
																paramName=resultVO.getMasterTestParametersTbl().getParameterLongDesc();
															}
															if(resultVO.getMasterTestParametersTbl()!=null && resultVO.getMasterTestParametersTbl().getResultType()!=null){
																resultType=resultVO.getMasterTestParametersTbl().getResultType();
																
															}
															if(resultVO.getUom()!=null && !resultVO.getUom().equals("")){
																uom = resultVO.getUom();
															}
															%>
															<TR >
																
																<td><input type="checkbox" class="validate[minCheckbox[1]] checkbox" name="check<%=ii%>" id="check<%=ii%>" onclick="setDefaultVal('<%=patId%>','<%=sampleId%>','<%=testGroupId%>','<%=testId%>','<%=episodeId%>','<%=testname%>')"></td>
																
																<td><%=sampleId%></td>
																<td><label id="testnameid" name="testnameid" value=""><%=testname%></label></td>
																<td><table><tr><td></td><td><%=paramName%><td></tr>
																	<tr><td>Methdology</td><td>
																			<select name="methodology<%=ii%>" id="methodology<%=ii%>">
																				<option value="">Select</option>
																				<option value="<%=methodologyId%>"><%=methodology%></option>
																			</select>
																		<td></tr></table> </td>
																<td> <input type="text" name="resultEntered<%=ii%>" id="resultEntered<%=ii%>" readonly value="<%=user.getUserName()%>" ></td>
																<%if(resultType.equalsIgnoreCase("Value")){%>
																	<td><%=uom%></td>
															<%}else{%>
																	<td></td>
															<%}%>
															<%   if(resultVO.isQualitative()){%>
																		<td></td>
																<%}else if(resultType.equalsIgnoreCase("Value")){ %>
																	<td>
																		<table width="100%" border="0">
																			
																				<%ArrayList<ParametersValueTbl> finalParamList	= 	resultVO.getParamValuesList();
																				
																				Iterator finalItr =	finalParamList.iterator();
																				int z=0;
																				while (finalItr.hasNext()) {
																					ParametersValueTbl paramObj = (ParametersValueTbl) finalItr.next();%>
																					<tr>
																						<td align="center" width="25%">
																						    <%if(paramObj.getPrefixDesc()!=null && !paramObj.getPrefixDesc().equals("")){%>
																						    	<label id="prefixDesc<%=z%>" name="prefixDesc<%=z%>"  value="" ><%=paramObj.getPrefixDesc()%></label>
																						   <% }else{%>  
																								<label id="prefixDesc<%=z%>" name="prefixDesc<%=z%>"  value="" ></label> 
																							<% }%>
																							<label id="prefix<%=z%>" style="display:none" name="prefix<%=z%>"  value="" ><%=paramObj.getPrefix()%></label>
																						</td>
																						<td align="center" width="25%"><label id="oper1<%=z%>"  name="oper1<%=z%>"   value="" ><%=paramObj.getOperator3()%></label><label id="value1<%=z%>" name="value1<%=z%>"  value="" ><%=paramObj.getValue1()%></label></td>
																						<!--<td><label id="value1<%=z%>" name="value1<%=z%>"  value="" ><%=paramObj.getValue1()%></label></td>-->
																						<td align="center" width="25%"><label id="oper2<%=z%>"  name="oper2<%=z%>"   value="" ><%=paramObj.getOperator4()%></label><label id="value2<%=z%>" name="value2<%=z%>"  value="" ><%=paramObj.getValue2()%></label></td>
																						<!--<td><label id="value2<%=z%>" name="value2<%=z%>"  value="" ><%=paramObj.getValue2()%></label></td>-->
																						<td>
																							<%if(paramObj.getSuffix()!=null && !paramObj.getSuffix().equals("")){%>
																							    	<label id="sufix<%=z%>" name="sufix<%=z%>"  value="" ><%=paramObj.getSuffix()%></label>
																							   <% }else{%>  
																									<label id="sufix<%=z%>" name="sufix<%=z%>"  value="" ></label> 
																								<% }%>
																						</td>	
																					</tr>
																		<%z=z+1;}%>
																			
																		</table>
																	</td>
																	<input type="hidden" id="paramLength" name="paramLength" value="<%=finalParamList.size()%>">
																	<%}else{%>
																		
																		<td></td>
																<%}%>
																	<td>
																		<%  if(resultVO.isQualitative()){
																				String listitem=resultVO.getResult();
																				List listdata=new ArrayList();
																				if(listitem.length()!=0){
																					String listdata1[]=listitem.split("/");
																					listdata=Arrays.asList(listdata1);
																				}  
																						Iterator it22 = listdata.iterator();%>
																						<select name="result<%=ii%>"  id="result<%=ii%>" class="input_field_mdropdown validate[required]">
																							<option value=""></option>
																				<%			while(it22.hasNext()){
																								String data=(String)it22.next();%>
																								<option value="<%=data%>" <%if(resultVO.getResult().equals(data))out.println("selected"); %>><%=data%></option>
											<% 												}%>
																						</select>
																	<%		}	else if(resultType.equalsIgnoreCase("Template")){ %>
																					<table id="templateTable" width="100%" style="display:none;">
																						<tr>
																							<td>
																								<textarea name="result<%=ii%>" id ="result<%=ii%>" class="jqte-test"><%=resultVO.getMasterTestParametersTbl().getQualitativeResult()%></textarea>
																							</td>
																						</tr>
																					</table>
																																							
															<%					}else{ %>
																					<input type="text" size="5" maxlength="10"  name="result<%=ii%>" id="result<%=ii%>" class="input_field_small validate[required]"  value="" onBlur="resultTest('<%=ii%>');" />
													
																					<input type="hidden" name="prefixtype1<%=ii%>" id="prefixtype1<%=ii%>" value=""/>
																		<%		}%>
																	</td>
																	<td width='20%'><textarea id="comment<%=ii%>" name="comment<%=ii%>" onkeypress="return Enter(event)" rows=2 cols=25 style="overflow:auto">- </textarea></td>
															</TR>
																<td><input type="hidden" name="test_ID<%=ii%>" id="test_ID<%=ii%>" value="<%=testId%>"></td>
																<%	ii++;
														}
													}%>
										</tbody>
										</table>
									<!-- </div>  -->
									<tr>
										<td colspan="10" align="center"><input type="submit" id="save" name="save" value="Save" style.display="table" onclick="set('saveResultEntry');currDateNTime();return checkAll('<%=ii%>');"></td></tr>
									</td>
										<input type="hidden" id="currentDate" value="" name="currentDate">
										<input type="hidden" id="currentTime" value="" name="currentTime">
										<input type="hidden" name="testgroupID" id="testgroupID">
										<input type="hidden" name="testID" id="testID">
										<input type="hidden" name="patientID" id="patientID">
										<input type="hidden" name="sampleID" id="sampleID">
										<input type="hidden" name="episodeID" id="episodeID">
										<input type="hidden" name="patientName" id="patientName">
										<input type="hidden" name="testnameTest" id="testnameTest">
										<input type="hidden" id="docphoneno" name="docphoneno" value=""/>
							</tr>
										<input type="hidden" name="dispatch" />
										<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</table>
						</td>		
					</tr>
				</table>
			</FORM>
		</div>
	</div>	
</body>
</html>