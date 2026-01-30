<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); %>
<%@ page import="java.util.Hashtable"%>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.SampleCollectionSearchInputVO" scope="page" />
<%  SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy");	
    ArrayList list=new ArrayList();
	ArrayList list1=new ArrayList();
	HttpSession session1=request.getSession();
	if(request.getAttribute("resultAuthSearchList")!=null){	
		list =(ArrayList)request.getAttribute("resultAuthSearchList");
		list1 =(ArrayList)request.getAttribute("resultAuthSearchList");
		session1.setAttribute("resultAuthSearchList",list);
	}%>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
			$(function(){
				$(function() {
				  $('#dateFrom').datepicker({ 
					 	maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						constrainInput: true,
						changeMonth: true,
						changeYear: true
				   });
				});
			});//]]> 
			$(function(){
				$(function() {
				   $('#dateTo').datepicker({ 
						maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						constrainInput: true,
						changeMonth: true,
						changeYear: true
				   });
				});
			});
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			function GetValueFromChild(myVal1){
				document.resultAuthorise.patientID.value=myVal1;
			}
		
			function setDefalutVal(patientid,epiid,sampleid,testgroupid,testid,resultid,status,age,gender,patientDob){
				document.getElementById('patientID').value=patientid;
				document.getElementById('testID').value=testid;
				document.getElementById('sampleID').value=sampleid;
				document.getElementById('testgroupID').value=testgroupid;
				document.getElementById('episodeID').value = epiid;
				var url='labresultauth.do?dispatch=displayResultAuthorization&tgrpID='+testgroupid+'&patientID='+patientid+'&sampleID='+sampleid+'&testID='+testid+'&episodeID='+epiid+'&resultid='+resultid+'&status='+status+'&age='+age+'&gender='+gender+'&patientDOB='+patientDob;
				var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
			} 
			
			function setDefalutValForAuthorizeSearch(patientid,epiid,sampleid,testgroupid,testid,resultid,status,age,gender,patientDob){
				document.getElementById('patientID').value=patientid;
				document.getElementById('testID').value=testid;
				document.getElementById('sampleID').value=sampleid;
				document.getElementById('testgroupID').value=testgroupid;
				document.getElementById('episodeID').value = epiid;
				var url='labresultauth.do?dispatch=displayResultAuthorizationForAuthorized&tgrpID='+testgroupid+'&patientID='+patientid+'&sampleID='+sampleid+'&testID='+testid+'&episodeID='+epiid+'&resultid='+resultid+'&status='+status+'&age='+age+'&gender='+gender+'&patientDOB='+patientDob;
				var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
			}
			
			function setDefalutValForUnAuthorizeSearch(patientid,epiid,sampleid,testgroupid,testid,resultid,status,age,gender,patientDob){
				document.getElementById('patientID').value=patientid;
				document.getElementById('testID').value=testid;
				document.getElementById('sampleID').value=sampleid;
				document.getElementById('testgroupID').value=testgroupid;
				document.getElementById('episodeID').value = epiid;
				var url='labresultauth.do?dispatch=displayResultUnAuthorizationForAuthorized&tgrpID='+testgroupid+'&patientID='+patientid+'&sampleID='+sampleid+'&testID='+testid+'&episodeID='+epiid+'&resultid='+resultid+'&status='+status+'&age='+age+'&gender='+gender+'&patientDOB='+patientDob;
				var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
			}
			function reasonEnable(){
		<%		Iterator it2 = list.iterator();
				while(it2.hasNext()){
					LabResultTbl resultVO= (LabResultTbl)it2.next();
					String testRenId="";
					if(resultVO.getLabTestTbl()!=null){
						testRenId=resultVO.getLabTestTbl().getTestRenderedId();
					}%>
					if(document.getElementById("authorised<%=testRenId%>").value=="no"){
						document.getElementById("fcomment<%=testRenId%>").value="";
						document.getElementById("fcomment<%=testRenId%>").disabled=false;
					}else{
						document.getElementById("fcomment<%=testRenId%>").value="-";
						document.getElementById("fcomment<%=testRenId%>").disabled=true;
					}
		<%		}	%>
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
			function datecheck(){
				var date1=document.resultAuthorise.dateFrom.value;
				var date2=document.resultAuthorise.dateTo.value;
				if(date1==""){
					alert("Enter From Date");
					document.resultAuthorise.dateFrom.focus();
					return false;
				}
				if(date2==""){
					alert("Enter To Date");
					document.resultAuthorise.dateTo.focus();
					return false;		
				}  
				if(date1!="" && date2==""){
					alert("Enter To Date");
					document.resultAuthorise.dateTo.focus();
					return false;
				}
				if(date2!="" && date1==""){
					alert("Enter From Date");
					document.resultAuthorise.dateFrom.focus();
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
					document.resultAuthorise.submit();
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
				document.resultAuthorise.dispatch.value=target;
			}
			function alphanumaric(e){
				var validchars='ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789';
				var keynum;
				var keychar;
				var numcheck;
				if(window.event){
					keynum=e.keyCode;
				}else if(e.which){
					keynum=e.which;
				}
				keychar=String.fromCharCode(keynum);
				if(validchars.indexOf(keychar)==-1){
					return false;
				}else{
					return true;
				}
			}
			function validateIntegerFields(e){
				var keynum;
				var keychar;
				var numcheck;
				if(window.event){
					keynum=e.keyCode;
				}else if(e.which){
					keynum=e.which;
				}
				keychar=String.fromCharCode(keynum);
				numcheck=/\d/;
				return numcheck.test(keychar);
			}
			function Enter(e){
				if(e.keyCode==13)
				return false;
			}
			function setValue(val){
				document.getElementById('resultvalue').value=val;
			}
			window.onload = function(){
			<%	if(request.getAttribute("empty")!=null) {%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Lab Result Authorization', 
			            message:  'No result found', 
			            timeout:   2000 
			        });
			<% } 
				if(request.getAttribute("searchCriteria")!=null){
				   form1 =(SampleCollectionSearchInputVO)request.getAttribute("searchCriteria");
				}else{%>
					$("#dateFrom").val(dateFormat(new Date(), "DD/MM/YYYY"));
					$("#dateTo").val(dateFormat(new Date(), "DD/MM/YYYY"));
			<%	}%>
			}	 
			function ChangeAuth(){
				value1=document.getElementById("resultvalue").value;
				if(value1!="") {
			<%		ArrayList listsess=new ArrayList();
					if(request.getAttribute("resultAuthSearchList")!=null){	
						
						listsess =(ArrayList)request.getAttribute("resultAuthSearchList");
						session.setAttribute("resultAuthSearchList",listsess);
					} %>
					var url='labChangeAuthorization.jsp?resultID='+value1;
					window.open(url,"ChangeAuthorization","height=400, width=1000,Scrollbars=1");
				}
			}
			function GetValueFromChild(myValue){ 
				document.getElementById('patientID').value=myValue; 
				document.getElementById('patientID').focus(); 
			} 
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientID" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientStatusOpen",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600,
							"max-height":'200px',
							"overflow-y": 'auto',
							"overflow-x": 'hidden'
							
						});					
						},
					select: function( event, ui ) {
						$( "#patientID" ).val( ui.item.id );
						document.getElementById("patientID").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientID").value='';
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
				      .append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
				};	
			});
			
			function resetServiceValue(){
				document.getElementById("patientID").value='';
				document.getElementById("patientID").readOnly=false;
			}
		</script>
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Lab Result Authorization</h3>    
				</div>
				<FORM name="resultAuthorise"  action="resultentryauthorisation.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="100%">
								<table width="100%">
									<tbody>										
										<tr >
											<td align=right width=47% >Patient ID</td>
											<td width=53%><input type="text" maxlength="14" name="patientID"  id="patientID" value="<%=form1.getPatientID() %>" /> &nbsp;&nbsp;
											<!-- 	<a href="javascript:PopupCenter('patientOpenSFS.jsp','111',835,650,'search'); "> 
											<img border="0" src="images/icon_sfs.gif" class="icon"> </a> -->
											<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/>
											</td>
										</tr>
										<tr >
											<td align=right width=47%>Date [From - To] <span class="mandatory">*</span></td>
											<td><input readonly="true" type="text" name="dateFrom" id="dateFrom" value="<%=form1.getDateFrom() %>" />
												- 
											   <input type="text" readonly="true" name="dateTo" id="dateTo" value="<%=form1.getDateTo() %>" />
											</td>
										</tr>
										<tr>
										<td align="right">Department</td>							
										<td align="left">
											<select id="deptId" name="deptId" class="input_field_mdropdown" >
												<option value="">Select</option>
								<% 				try {
													Hashtable ht		= 	util.getLabDepartmentList();
													ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
													String id				=	""; 
													String desc			=	"";
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	listOfIds.get(i).toString();
															desc 		= 	ht.get(id).toString();%>
															<option value="<%=id%>"><%=desc%></option>
								<%					  	}
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												}	%>
											</select>
										</td>
									</tr>
										
										<tr >
											<td align=right >Test Name</td>
											<td >
												<select name="testID" id="testID">
													<option></option>
											<% 		try{
														Hashtable ht= util.getAllTests();
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														String id=""; String desc="";
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = listOfIds.get(i).toString();
																desc = ht.get(id).toString();
																if(form1.getTestID()!=null){
																	String testid=form1.getTestID();
																	if(id.equals(testid)){%>
													<option selected="selected" value="<%=id%>" > <%=desc%></option>
											<%						}else{%>
													<option value="<%=id%>" > <%=desc%></option>
											<%						}
																}
															} 
														}
													} catch(Exception ex){ex.printStackTrace();}%>
												</select>
											</td>
										</tr>
										<tr >
											<td align=right >Status</td>
											<td>
											<%if (form1.getStatus().equalsIgnoreCase("ResultEntered") || form1.getStatus().equalsIgnoreCase("")){%>
												<input type="radio" checked="checked" name="status" value="ResultEntered">Result Entered&nbsp;&nbsp;
												<input type="radio" name="status" value="ResultAuthorised">Result Authorised&nbsp;&nbsp;
												<input type="radio" name="status" value="ResultUnAuthorised">Result De-Authorised&nbsp;&nbsp;
												<input type="radio" name="status" value="All">All&nbsp;&nbsp;
											<%}if (form1.getStatus().equalsIgnoreCase("ResultAuthorised")){%>
												<input type="radio"  name="status" value="ResultEntered">Result Entered&nbsp;&nbsp;
												<input type="radio"  checked="checked" name="status" value="ResultAuthorised">Result Authorised&nbsp;&nbsp;
												<input type="radio"  name="status" value="ResultUnAuthorised">Result De-Authorised&nbsp;&nbsp;
												<input type="radio"  name="status" value="All">All&nbsp;&nbsp;
											<%}if (form1.getStatus().equalsIgnoreCase("ResultUnAuthorised")){%>
												<input type="radio"  name="status" value="ResultEntered">Result Entered&nbsp;&nbsp;
												<input type="radio"  name="status" value="ResultAuthorised">Result Authorised&nbsp;&nbsp;
												<input type="radio"  checked="checked" name="status" value="ResultUnAuthorised">Result De-Authorised&nbsp;&nbsp;
												<input type="radio"  name="status" value="All">All&nbsp;&nbsp;
											<%}if (form1.getStatus().equalsIgnoreCase("All")){					%>
												<input type="radio"  name="status" value="ResultEntered">Result Entered&nbsp;&nbsp;
												<input type="radio"  name="status" value="ResultAuthorised">Result Authorised&nbsp;&nbsp;
												<input type="radio"  name="status" value="ResultUnAuthorised">Result De-Authorized&nbsp;&nbsp;
												<input type="radio"  checked="checked" name="status" value="All">All&nbsp;&nbsp;
											<%}%>	
											</td>
										</tr>
										<TR>
											<TH colspan="2" class=tblFooters align=right >
												<input type='submit' id="search" name="search" onclick="set('resultauthorisedsearch'); return check();"  value="Test Search"/>
												<input type="submit" name="reset" id="reset" value="Reset" onclick="set('reset')" />
											</TH>
										</TR>
									</tbody>
								</table>
							</td>
						</tr>
						<tr>
						<% if (form1.getStatus().equalsIgnoreCase("ResultEntered")){%> 	
							<td> 
								<table border="0" width=100%>
									<thead>
										<td colspan="17" align="left"><fieldset class="step"><legend>Authorize Result</legend></fieldset> </td>
									</thead>
								</table>
							<!--  	<div style="height:300px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">-->
									<table border="0" width=100%>
										<tbody>
											<TR class="hder">
												<th>&nbsp;</th>
												<th>Patient ID</th>
												<th>Patient Name</th>
												<th>Episode ID</th>
												<th>Sample ID</th>
												<th>panel/Package</th>
												<th>Test Name</th>
												<th>Status</th>	
											</TR>
					<%		if(request.getAttribute("empty")==null){
								if(list.size()>0 ){
									
									Iterator it = list.iterator();
									while(it.hasNext()){
										String resultidRe="";
										String patId="";
										String patName="";
										String episodeId="";
										String labName="";
										String testGroupname="";
										int testGroupId=0;
										String testname="";
										int testId=0;
										String sampleId="";
										String patientDOB = "";
										String age = "";
										String gender ="";
										String bomName="";
										String fName="";
										String lName="";
										String bgColorCode="";
										LabResultTbl resultVO= (LabResultTbl)it.next();
										if(resultVO.getResultId()!=null){
											resultidRe=resultVO.getResultId().toString();
											
										}
										if(resultVO.getLabSampleTbl()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null){
											bomName			=	resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc();
										}
										if(resultVO.getPatientDetailsTbl()!=null){
											patId=resultVO.getPatientDetailsTbl().getPatientId();
											if(resultVO.getPatientDetailsTbl().getFirstName()!=null && !resultVO.getPatientDetailsTbl().getFirstName().equals("")){
												fName	=	resultVO.getPatientDetailsTbl().getFirstName();
											}
											if(resultVO.getPatientDetailsTbl().getLastName()!=null && !resultVO.getPatientDetailsTbl().getLastName().equals("")){
												lName	=	resultVO.getPatientDetailsTbl().getLastName();
											}
											patName=fName+" "+lName;
											
											if(resultVO.getPatientDetailsTbl().getDob()!=null){
												age	=	util.findAgeFromDOB(resultVO.getPatientDetailsTbl().getDob());
												patientDOB   =   sdf.format(resultVO.getPatientDetailsTbl().getDob());
												
												
											}
											if(resultVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
												gender	=	resultVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
												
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
										}
										if(resultVO.getPriority()!=null){
											bgColorCode	=	resultVO.getPriority().equals("1")?"#FFA500":"";
											
										
										}
										%>
											<TR style="background-color:<%=bgColorCode%>">
												<td><input type="radio" name="radio" id="radio" onclick="setDefalutVal('<%=patId%>','<%=episodeId%>','<%=sampleId%>','<%=testGroupId%>','<%=testId%>','<%=resultidRe%>','<%=resultVO.getStatus()%>','<%=age%>','<%=gender%>','<%=patientDOB%>');"></td>
												<td><%=patId%> </td>
												<td><%=patName%></td>
												<td><%=episodeId%></td>
												<td><%=sampleId%></td>
												<% if(testGroupname!=null && !testGroupname.equals("")){ %>
												<td><%=testGroupname%></td>
												<%}else if(bomName!=null && !bomName.equals("")){%>
												<td><%=bomName%></td>
												<%}else{%>
												<td>--</td>
												<%}%>
												<td><%=testname%></td>
												<td><%= resultVO.getStatus()%></td>
											</tr>	
					<%				}%>
			<% 					}
							}else{%>
					<%		}  %>
										</tbody>
									</table>
							<!-- </div> -->	
							</td>
						</tr>
			<%			}%>
			<% 			if (form1.getStatus().equalsIgnoreCase("ResultAuthorised")){%>
						<tr>
							<td> 
							<!-- 	<div style="height:300px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA"> -->
									<table border="0" width=100%>
										<tbody>
											<TR class="hder">
												<th>&nbsp;</th>
												<th>Patient ID</th>
												<th>Patient Name</th>
												<th>Episode ID</th>
												<th>Sample ID</th>
												<th>panel/Package</th>
												<th>Test Name</th>
												<th>Status</th>	
											</TR>
			<%				if(request.getAttribute("empty")==null){
								if(list.size()>0 ){
									Iterator it = list.iterator();
									while(it.hasNext()){
										String patId="";
										String patName="";
										String episodeId="";
										String labName="";
										String testGroupname="";
										int testGroupId=0;
										String testname="";
										int testId=0;
										String sampleId="";
										String paramName="";
										String uom="";
										String lLimit="";
										String uLimit="";
										String resultidRe="";
										String age = "";
										String gender ="";
										String bomName="";
										String patientDOB = "";
										String fName="";
										String lName="";
										LabResultTbl resultVO= (LabResultTbl)it.next();
										if(resultVO.getResultId()!=null){
											resultidRe=resultVO.getResultId().toString();
											
										}
										if(resultVO.getLabSampleTbl()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null){
											bomName			=	resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc();
										}
										if(resultVO.getPatientDetailsTbl()!=null){
											patId=resultVO.getPatientDetailsTbl().getPatientId();
											if(resultVO.getPatientDetailsTbl().getFirstName()!=null && !resultVO.getPatientDetailsTbl().getFirstName().equals("")){
												fName	=	resultVO.getPatientDetailsTbl().getFirstName();
											}
											if(resultVO.getPatientDetailsTbl().getLastName()!=null && !resultVO.getPatientDetailsTbl().getLastName().equals("")){
												lName	=	resultVO.getPatientDetailsTbl().getLastName();
											}
											patName=fName+" "+lName;
											if(resultVO.getPatientDetailsTbl().getDob()!=null){
												age	=	util.findAgeFromDOB(resultVO.getPatientDetailsTbl().getDob());
												patientDOB   =   sdf.format(resultVO.getPatientDetailsTbl().getDob());
											}
											if(resultVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
												gender	=	resultVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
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
										}else if(resultVO.getMasterTestTbl()!=null){
											testname=resultVO.getMasterTestTbl().getTestDesc();
											testId=resultVO.getMasterTestTbl().getTestId();
										}
										if(resultVO.getMasterTestParametersTbl()!=null){
											paramName=resultVO.getMasterTestParametersTbl().getParameterLongDesc();
											lLimit=resultVO.getLowerLimit();
											uLimit=resultVO.getUpperLimit();
											if(resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
												uom=resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
											}
										}									%>
											<TR >
												<td><input type="radio" name="radio" id="radio" onclick="setDefalutValForAuthorizeSearch('<%=patId%>','<%=episodeId%>','<%=sampleId%>','<%=testGroupId%>','<%=testId%>','<%=resultidRe%>','<%=resultVO.getStatus()%>','<%=age%>','<%=gender%>','<%=patientDOB%>');"></td>
												<td><%=patId%> </td>
												<td><%=patName%></td>
												<td><%=episodeId%></td>
												<td><%=sampleId%></td>
												<% if(testGroupname!=null && !testGroupname.equals("")){ %>
												<td><%=testGroupname%></td>
												<%}else if(bomName!=null && !bomName.equals("")){%>
												<td><%=bomName%></td>
												<%}else{%>
												<td>--</td>
												<%}%>
												<td><%=testname%></td>
												<td><%= resultVO.getStatus()%></td>
								<%	}%>
											</TR>
			<% 					}
							}else{%>
											<tr><td colspan="20"> <!--No Match found--></td></tr>
			<%				} %>
										</tbody>
									</table>
								<!-- </div>-->
							</td>
						</tr>
			<%			}if (form1.getStatus().equalsIgnoreCase("ResultUnAuthorised")){
						%>
						<tr>
							<td> 
							<!-- 	<div style="height:300px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA"> -->
									<table border="0" width=100%>
										<tbody>
											<TR class="hder">
												<th>&nbsp;</th>
												<th>Patient ID</th>
												<th>Patient Name</th>
												<th>Episode ID</th>
												<th>Sample ID</th>
												<th>panel/Package</th>
												<th>Test Name</th>
												<th>Status</th>	
											</TR>
			<%				if(request.getAttribute("empty")==null){
								if(list.size()>0 ){
									Iterator it = list.iterator();
									while(it.hasNext()){
										String patId="";
										String patName="";
										String episodeId="";
										String labName="";
										String testGroupname="";
										int testGroupId=0;
										String testname="";
										int testId=0;
										String sampleId="";
										String paramName="";
										String uom="";
										String lLimit="";
										String uLimit="";
										String resultidRe="";
										String age = "";
										String gender ="";
										String bomName="";
										String patientDOB = "";
										String fName="";
										String lName="";
										LabResultTbl resultVO= (LabResultTbl)it.next();
										if(resultVO.getResultId()!=null){
											resultidRe=resultVO.getResultId().toString();
											
										}
										if(resultVO.getLabSampleTbl()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null){
											bomName			=	resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc();
										}
										if(resultVO.getPatientDetailsTbl()!=null){
											patId=resultVO.getPatientDetailsTbl().getPatientId();
											if(resultVO.getPatientDetailsTbl().getFirstName()!=null && !resultVO.getPatientDetailsTbl().getFirstName().equals("")){
												fName	=	resultVO.getPatientDetailsTbl().getFirstName();
											}
											if(resultVO.getPatientDetailsTbl().getLastName()!=null && !resultVO.getPatientDetailsTbl().getLastName().equals("")){
												lName	=	resultVO.getPatientDetailsTbl().getLastName();
											}
											patName=fName+" "+lName;
											if(resultVO.getPatientDetailsTbl().getDob()!=null){
												age	=	util.findAgeFromDOB(resultVO.getPatientDetailsTbl().getDob());
												patientDOB   =   sdf.format(resultVO.getPatientDetailsTbl().getDob());
											}
											if(resultVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
												gender	=	resultVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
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
										}else if(resultVO.getMasterTestTbl()!=null){
											testname=resultVO.getMasterTestTbl().getTestDesc();
											testId=resultVO.getMasterTestTbl().getTestId();
										}
										if(resultVO.getMasterTestParametersTbl()!=null){
											paramName=resultVO.getMasterTestParametersTbl().getParameterLongDesc();
											lLimit=resultVO.getLowerLimit();
											uLimit=resultVO.getUpperLimit();
											if(resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
												uom=resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
											}
										}									%>
											<TR >
												<td><input type="radio" name="radio" id="radio" onclick="setDefalutValForUnAuthorizeSearch('<%=patId%>','<%=episodeId%>','<%=sampleId%>','<%=testGroupId%>','<%=testId%>','<%=resultidRe%>','<%=resultVO.getStatus()%>','<%=age%>','<%=gender%>','<%=patientDOB%>');"></td>
												<td><%=patId%> </td>
												<td><%=patName%></td>
												<td><%=episodeId%></td>
												<td><%=sampleId%></td>
												<% if(testGroupname!=null && !testGroupname.equals("")){ %>
												<td><%=testGroupname%></td>
												<%}else if(bomName!=null && !bomName.equals("")){%>
												<td><%=bomName%></td>
												<%}else{%>
												<td>--</td>
												<%}%>
												<td><%=testname%></td>
												<td><%= resultVO.getStatus()%></td>
								<%	}%>
											</TR>
			<% 					}
							}else{%>
											<tr><td colspan="20"> <!--No Match found--></td></tr>
			<%				} %>
										</tbody>
									</table>
								<!-- </div>-->
							</td>
						</tr>
			<%			}%>
						<input type='hidden' id='resultvalue' name='resultvalue' />
						<input type="hidden" id="currentDate" value="" name="currentDate" />
						<input type="hidden" id="currentTime" value="" name="currentTime" />
						<% if (form1.getStatus().equalsIgnoreCase("All")){%> 
						<tr>
							<td> 
							<!-- <div style="height:300px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA"> -->
									<table border="0" width=100%>
										<tbody>
											<TR class="hder">
												<th>&nbsp;</th>
												<th>Patient ID</th>
												<th>Patient Name</th>
												<th>Episode ID</th>
												<th>Sample ID</th>
												<th>Test Group</th>
												<th>Test Name</th>
												<th>Status</th>		
											</TR>
				<%					if(request.getAttribute("empty")==null){
										if(list.size()>0 ){
											Iterator it = list.iterator();
											while(it.hasNext()){
												String patId="";
												String patName="";
												String episodeId="";
												String labName="";
												String testGroupname="";
												int testGroupId=0;
												String testname="";
												int testId=0;
												String sampleId="";
												String paramName="";
												String uom="";
												String lLimit="";
												String uLimit="";
												String  resultidRe = "";
												String age = "";
												String gender ="";
												String patientDOB = "";
												String fName="";
												String lName="";
											LabResultTbl resultVO= (LabResultTbl)it.next(); 
												if(resultVO.getResultId()!=null){
													resultidRe=resultVO.getResultId().toString();
												}
												if(resultVO.getPatientDetailsTbl()!=null){
													patId=resultVO.getPatientDetailsTbl().getPatientId();
													if(resultVO.getPatientDetailsTbl().getFirstName()!=null && !resultVO.getPatientDetailsTbl().getFirstName().equals("")){
														fName	=	resultVO.getPatientDetailsTbl().getFirstName();
													}
													if(resultVO.getPatientDetailsTbl().getLastName()!=null && !resultVO.getPatientDetailsTbl().getLastName().equals("")){
														lName	=	resultVO.getPatientDetailsTbl().getLastName();
													}
													patName=fName+" "+lName;
													if(resultVO.getPatientDetailsTbl().getDob()!=null){
														age	=	util.findAgeFromDOB(resultVO.getPatientDetailsTbl().getDob());
														patientDOB   =   sdf.format(resultVO.getPatientDetailsTbl().getDob());
													}
													if(resultVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
														gender	=	resultVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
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
												}
												if(resultVO.getMasterTestParametersTbl()!=null){
													paramName=resultVO.getMasterTestParametersTbl().getParameterLongDesc();
													lLimit=resultVO.getLowerLimit();
													uLimit=resultVO.getUpperLimit();
													if(resultVO.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
														uom=resultVO.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
													}
												}%>
											<TR >
												<td><input type="radio" name="radio" id="radio" onclick="setDefalutVal('<%=patId%>','<%=episodeId%>','<%=sampleId%>','<%=testGroupId%>','<%=testId%>','<%=resultidRe%>','<%=resultVO.getStatus()%>','<%=age%>','<%=gender%>','<%=patientDOB%>');"></td>
												<td><%=patId%> </td>
												<td><%=patName%></td>
												<td><%=episodeId%></td>
												<td><%=sampleId%></td>
												<td><%=testGroupname%></td>
												<td><%=testname%></td>
												<td><%= resultVO.getStatus()%></td>
										<%	}%>
											</TR>
				<% 						}
									}else{%>
											<tr><td colspan="20"> <!--No Match found--></td></tr>
				<%					} %>
										</tbody>
									</table>
							<!-- </div> -->
							</td>
						</tr>
			<%			}%>
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="testgroupID" id="testgroupID">
						<input type="hidden" name="testID" id="testID">
						<input type="hidden" name="patientID" id="patientID">
						<input type="hidden" name="sampleID" id="sampleID">
						<input type="hidden" name="episodeID" id="episodeID">
						<input type="hidden" name="criteria" id="criteria">
					</table>
				</FORM>
			</div>	
		</div>
	</body>
