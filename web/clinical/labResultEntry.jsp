<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.SampleCollectionSearchInputVO"%>
<%@ page import="com.cgsl.neura.bean.LabResultTbl"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); %>
<%@ page import="java.util.Hashtable"%>
<%	SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy");
	ArrayList list=new ArrayList();
	ArrayList list1=new ArrayList();
	HttpSession session1=request.getSession();
	if(request.getAttribute("resultSearchList")!=null){	
		list =(ArrayList)request.getAttribute("resultSearchList");
		list1 =(ArrayList)request.getAttribute("resultSearchList");
		session1.setAttribute("resultSearchList",list);
	}%>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.SampleCollectionSearchInputVO" scope="page" />
		<style>
			#linkColor{
				color:#6A5ACD;
			}
		</style>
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
			
			function setDefaultVal(patientid,sampleid,testgroupid,testid,epiid,criteria,age,gender,patientdob){
				var url='labresultentrysave.do?dispatch=display&tgrpID='+testgroupid+'&patientID='+patientid+'&sampleID='+sampleid+'&testID='+testid+'&episodeID='+epiid+'&age='+age+'&gender='+gender+'&patientDOB='+patientdob;
				//window.open(url,"900","height=400, width=1000,Scrollbars=1"); 
				var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
			}
			
			function setDefaultValues(patientid,sampleid,testgroupid,testid,epiid,resultid,age,gender,patientdob){
				var url='showlabresultentry.do?dispatch=displayResult&tgrpID='+testgroupid+'&patientID='+patientid+'&sampleID='+sampleid+'&testID='+testid+'&episodeID='+epiid+'&resultid='+resultid+'&age='+age+'&gender='+gender+'&patientDOB='+patientdob;
				//window.open(url,"900","height=400, width=1000,Scrollbars=1"); 
				var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
			}
			
			function setDefaultValuesReverify(patientid,sampleid,testgroupid,testid,epiid,resultid,age,gender,patientdob){
				var url='showlabresultentry.do?dispatch=displayResult&tgrpID='+testgroupid+'&patientID='+patientid+'&sampleID='+sampleid+'&testID='+testid+'&episodeID='+epiid+'&resultid='+resultid+'&age='+age+'&gender='+gender+'&patientDOB='+patientdob;
				//window.open(url,"900","height=400, width=1000,Scrollbars=1"); 
				var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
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
			function datecheck(){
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
				}else if(today.getTime()< date22.getTime())	{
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
			function openImage(path){
				var url='labimage.jsp?path='+path;
				targetWin = window.open(url,'123','height=600, width=1000');
				targetWin.focus();
			}
			function openViewImage(pid,eid,uid,tid,testid){
				var url='labViewImage.jsp?pid='+pid+'&eid='+eid+'&uid='+uid+'&tid='+tid+'&testid='+testid;
				targetWin = window.open(url,'123','height=200, width=400');
				targetWin.focus();
			}
			function openResult(pid,eid,uid,tid,testid){
				var id=pid+'_'+eid+'_'+uid+'_'+tid+'_'+testid; 
				var url='uploadLabImages.jsp?id='+id;
				targetWin = window.open(url,'123','height=200, width=400');
				targetWin.focus();
			}
			function GetValue(){
				document.getElementById('ressearch').click();
			}
			function GetValueFromChild(myValue){ 
				document.getElementById('patientID').value=myValue; 
				document.getElementById('patientID').focus(); 
			} 
			window.onload = function() {
		<%		String uID = ""; 
				String msg = "";
				if(request.getAttribute("Message")!=null){
					msg = (String)request.getAttribute("Message");%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Lab Sample Result Entry', 
			            message:  '<%=msg%>', 
			            timeout:   2000 
			        });
		<%		}
				if(request.getAttribute("empty")!=null) {%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Lab Sample Result Entry', 
			            message:  'No result found', 
			            timeout:   2000 
			        });
		<% 		} 
				if(request.getAttribute("searchCriteria")!=null){
					form1 =(SampleCollectionSearchInputVO)request.getAttribute("searchCriteria");
				}else{ %>
					$("#dateFrom").val(dateFormat(new Date(), "DD/MM/YYYY"));
					$("#dateTo").val(dateFormat(new Date(), "DD/MM/YYYY"));
		<%		}%>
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
					$( "#patientname" ).val( ui.item.name );
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("patientId").value='';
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
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Lab Result Entry</h3>    
				</div>
				<FORM name="resultSample"  enctype="multipart/form-data" action="resultentryaction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="100%">
								<table width="100%">
									<tbody>										
										<tr >
											<td align=right width=47% >Patient ID</td>
											<td width=53%>
												<input type="text" maxlength="14" name="patientID"  id="patientID" value="<%=form1.getPatientID() %>" />&nbsp;&nbsp;
												<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/>
												<!-- <a href="javascript:PopupCenter('patientOpenSFS.jsp','111',835,650,'search'); ">
													<img border="0" src="images/icon_sfs.gif" class="icon">
												</a> -->
											</td>
										</tr>
										<tr >
											<td align=right width=47%>Date [From - To]<span class="mandatory">*</span> </td>
											<td><input readonly="true" type="text" name="dateFrom" id="dateFrom" value="<%=form1.getDateFrom() %>" /> - 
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
										<%	if (form1.getStatus().equalsIgnoreCase("Acknowledged") || form1.getStatus().equalsIgnoreCase("")){%>
												<input type="radio" checked="checked" name="status" value="Acknowledged">Acknowledged&nbsp;&nbsp;
												<input type="radio" name="status" value="ResultEntered">Result Entered&nbsp;&nbsp;
												<!--<input type="radio" name="status" value="ReVerification">Re-Verification&nbsp;&nbsp;-->
												<input type="radio" name="status" value="All">All&nbsp;&nbsp;
										<%	}
											if (form1.getStatus().equalsIgnoreCase("ResultEntered")){%>
												<input type="radio"  name="status" value="Acknowledged">Acknowledged&nbsp;&nbsp;
												<input type="radio" checked="checked" name="status" value="ResultEntered">Result Entered&nbsp;&nbsp;
												<!--<input type="radio" name="status" value="ReVerification">Re-Verification&nbsp;&nbsp;-->
												<input type="radio" name="status" value="All">All&nbsp;&nbsp;
										<%	}
											if (form1.getStatus().equalsIgnoreCase("ReVerification")){%>
												<input type="radio"  name="status" value="Acknowledged">Acknowledged&nbsp;&nbsp;
												<input type="radio"  name="status" value="ResultEntered">Result Entered&nbsp;&nbsp;
											<!--	<input type="radio" checked="checked" name="status" value="ReVerification">Re-Verification&nbsp;&nbsp;-->
												<input type="radio" name="status" value="All">All&nbsp;&nbsp;
										<%	}
											if (form1.getStatus().equalsIgnoreCase("All")){%>
												<input type="radio"  name="status" value="Acknowledged">Acknowledged&nbsp;&nbsp;
												<input type="radio"  name="status" value="ResultEntered">Result Entered&nbsp;&nbsp;
											<!--	<input type="radio" name="status" value="ReVerification">Re-Verification&nbsp;&nbsp;-->
												<input type="radio" checked="checked" name="status" value="All">All&nbsp;&nbsp;
										<%	}%>
											</td>
										</tr>
										<TR>
											<TH colspan="2" class="tblFooters" align="right">
												<input type="submit" id="ressearch" name="ressearch" onclick="set('resultentrysearch'); return check();" value="Test Search" />
												<input type="submit" id="reset" name="reset" value="Reset" onclick="set('reset')"/>
											</TH>
										</TR>
									</tbody>
								</table>
							</td>
						</tr>
		  <%		 int i = 1;  %>
						<tr>
							<td> 
							<!-- <div style="height:300px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA"> -->
									<table border="0" width="100%" id="tableOne"%>
										<tr>
											<td colspan=16 align="left"><fieldset class="step"><legend>Lab Result</legend></fieldset> </td>
										</tr>
										<tbody>
											<TR class="hder">
												<th>&nbsp;</th>
												<th>Patient ID</th>
												<th>Patient Name</th>
												<th>Episode ID</th>
												<th>Sample ID</th>
												<th>panel/Package</th>
												<th>Test Name</th>
												<th>Image&nbsp;Upload</th>
												<th>Status</th>
											</TR>
									<% 			int ii=0;
												if(request.getAttribute("empty")==null){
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
															String  resultidRe = "";
															String sampleId="";
															String age = "";
															String patientDOB = "";
															String gender ="";
															String bomName="";
															String fName="";
															String lName="";
															String bgColorCode="";
															
															LabResultTbl resultVO= (LabResultTbl)it.next(); 
															if(resultVO.getLabSampleTbl()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM()!=null && resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null){
																bomName			=	resultVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc();
															}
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
																	patientDOB   =   sdf.format(resultVO.getPatientDetailsTbl().getDob());
																	age	=	util.findAgeFromDOB(resultVO.getPatientDetailsTbl().getDob());
																		
																		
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
											<TR style="background-color:<%=bgColorCode%>" >
												<td>
												
												<% 	if(resultVO.getStatus().equals("Acknowledged")){%>
													<input type="radio" name="radio" onclick="setDefaultVal('<%=patId%>','<%=sampleId%>','<%=testGroupId%>','<%=testId%>','<%=episodeId%>','<%=resultVO.getCriteria()%>','<%=age%>','<%=gender%>' ,'<%=patientDOB%>')"/>
												<%	}else if(resultVO.getStatus().equals("ReVerification")){ %>
													<input type="radio" name="radio" onclick="setDefaultValuesReverify('<%=patId%>','<%=sampleId%>','<%=testGroupId%>','<%=testId%>','<%=episodeId%>','<%=resultidRe%>','<%=age%>','<%=gender%>','<%=patientDOB%>')"/>
												<%	}else{ %>
													<input type="radio" name="radio" onclick="setDefaultValues('<%=patId%>','<%=sampleId%>','<%=testGroupId%>','<%=testId%>','<%=episodeId%>','<%=resultidRe%>','<%=age%>','<%=gender%>','<%=patientDOB%>')"/>
												<%	}%>
												</td>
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
												 
												<td><%if(!resultVO.getNo_image().equals("0")) 	{%>
														<a id="linkColor" href="javascript:openViewImage('<%= patId%>','<%= episodeId%>','<%=sampleId%>','<%=testGroupId%>','<%=testId%>');"><%= resultVO.getNo_image()%></a>
												<%	}%>
												<%if(resultVO.getStatus().equals("Acknowledged") && resultVO.getCriteria().equals("0")){%>		
													<input type="button" name="Upload" value="Upload Image" onclick="openResult('<%=patId%>','<%=episodeId%>','<%=sampleId%>','<%=testGroupId%>','<%=testId%>')" />
												<%}%>
												</td>
												<td><%= resultVO.getStatus()%></td>
											</TR>
														<% if (form1.getStatus().equalsIgnoreCase("Acknowledged")){				
															}
														}
													}
													ii++;
												}else{%>
											<tr><td colspan="17"> <!--No Match found--></td></tr>
											<%	}
												i++; %>
										</tbody>
									</table>
							<!-- </div> -->	
							</td>
							<input type="hidden" id="currentDate" value="" name="currentDate">
							<input type="hidden" id="currentTime" value="" name="currentTime">
							<input type="hidden" name="testgroupID" id="testgroupID">
							<input type="hidden" name="testID" id="testID">
							<input type="hidden" name="patientID" id="patientID">
							<input type="hidden" name="sampleID" id="sampleID">
							<input type="hidden" name="episodeID" id="episodeID">
							<input type="hidden" name="criteria" id="criteria">
						</tr>
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="submit" name="resetPage" id="resetPage" style="display:none;" onClick="set('reset');"/>
					</table>
				</FORM>
			</div>	
		</div>
	</body>
