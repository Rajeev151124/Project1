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
<%  SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
    ArrayList list=new ArrayList();
	ArrayList list1=new ArrayList();
	if(request.getAttribute("printResultList")!=null){	
		list =(ArrayList)request.getAttribute("printResultList");
		list1 =(ArrayList)request.getAttribute("printResultList");
	}%>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.SampleCollectionSearchInputVO" scope="page" />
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
				document.printresult.patientID.value=myVal1;
			}
			var flag1=true;
			function currDateNTime(){
				var currMonth = new Date().getMonth();
				var currYear = new Date().getFullYear();
				var currDay = new Date().getDate();
			}
			function mandatory(){
				var pateintId=document.getElementById('patientID').value;
				var fromDate = document.getElementById('dateFrom').value;
				if(pateintId=="" && fromDate==""){
					alert("Enter Some Search Criteria");
					return false;
				}else
					return true;
			}
			function datecheck(){
				var date1=document.printresult.dateFrom.value;
				var date2=document.printresult.dateTo.value;
				if(date1==""){
					alert("Enter From Date");
					document.printresult.dateFrom.focus();
					return false;
				}
				if(date2==""){
					alert("Enter To Date");
					document.printresult.dateTo.focus();
					return false;		
				}   
				if(date1!="" && date2==""){
					alert("Enter To Date");
					document.printresult.dateTo.focus();
					return false;
				}
				if(date2!="" && date1==""){
					alert("Enter From Date");
					document.printresult.dateFrom.focus();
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
					document.printresult.submit();
					return true;
				}
			}
			function check(){
				if(!mandatory())
					return false;
				if(!datecheck())
					return false;
				else
					return true;
			}
			function set(target){
				document.printresult.dispatch.value=target;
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
			/* function printpopup(patID,epiID,samID,grpID,tesID,resultid,age,gender,patientDOB){
				var url='labPrintResultForm.jsp?patientID='+patID+'&episodeID='+epiID+'&sampleID='+samID+'&testgrpID='+grpID+'&testID='+tesID+'&resultid='+resultid+'&age='+age+'&gender='+gender+'&patientDOB='+patientDOB;
				//targetWin = window.open(url,'123',"height=500, width=700,Scrollbars=1");
				var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
				targetWin.focus();
			} */
			function printSample(patID,epiID,samID,grpID,tesID,resultid,age,gender,patientDOB,printcount){
				document.getElementById("PrpatId").value=patID;
				document.getElementById("PrEpisodeIdd").value=epiID
				document.getElementById("PrSampleId").value=samID
				document.getElementById("PrTestGroupId").value=grpID
				document.getElementById("PrTestId").value=tesID
				document.getElementById("PrResultid").value=resultid
				document.getElementById("PrAge").value=age
				document.getElementById("PrGender").value=gender
				document.getElementById("PrPatientDOB").value=patientDOB
				document.getElementById("pCount").value=printcount
				document.printresult.dispatch.value	=	'samplePrint';
				$('#printresult').trigger('submit');
			}
			
			  <%   
				if(request.getAttribute("printFormId")!=null){
					String id = request.getAttribute("printFormId").toString(); %>
					printFile('<%=id%>');
		<%		}  %>
			
		var wind=""; 
		function printFile(patientId){
			wind = window.open("Prints/labPrint"+patientId+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
			// window.print("Prints/PatientReport"+patientId+".pdf");
			wind.window.focus();
		}
		function closeWin(){
			if(wind && wind.open() && !wind.closed)wind.close();
		}
			
		
			window.onload = function(){
			<%	if(request.getAttribute("empty")!=null) {%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Lab Print Result', 
			            message:  'No result found', 
			            timeout:   2000 
			        });
			<% 	} if(request.getAttribute("searchCriteria")!=null){
				   form1 =(SampleCollectionSearchInputVO)request.getAttribute("searchCriteria");
				}else{%>
					$("#dateFrom").val(dateFormat(new Date(), "DD/MM/YYYY"));
					$("#dateTo").val(dateFormat(new Date(), "DD/MM/YYYY"));
			<%	}%>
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
					<h3>Lab Print Details</h3>    
				</div>
				<FORM name="printresult" id="printresult" action="labprintsummary.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="100%">
								<table width="100%">
									<tbody>										
										<tr >
											<td align=right width=47% >Patient ID</td>
											<td width=53%>
												<input type="text" maxlength="10" name="patientID"  id="patientID" value="<%=form1.getPatientID()%>"/>&nbsp;&nbsp;
												<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/>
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
											<td align=right width=47%>Date [From - To]<span class="mandatory">*</span> </td>
										  <td><input readonly="true" type="text" name="dateFrom" id="dateFrom" value="<%=form1.getDateFrom() %>" />
												- 
											   <input type="text" readonly="true" name="dateTo" id="dateTo" value="<%=form1.getDateTo() %>" />
											</td>
										</tr>
									
										<tr>
											<th colspan="2" class=tblFooters align=right >
												<input type='button' onclick="set('printresultsearch');  return check();" value="Search"/>
												<input type="submit" id="reset" name="reset" value="Reset" onclick="set('reset')">
											</th>
										</tr>
									</tbody>
								</table>
							</td>
						</tr>
						<tr>
							<td> 
								<table border="0" width=100%>
									<tbody>
										<tr class="hder">
											<th>Sample ID</th>
											<th>Patient ID</th>
											<th>Patient Name</th>
											<th>Episode ID</th>
											<th>Panel/Package</th>
											<th>Test Name</th>
											<th>Status</th>
											<th> Print </th>
										</tr>
			  
			<%			
							if(list.size()>0 ){
								Iterator it1 = list.iterator();
								String sampleGlobalID	=	"";
								while(it1.hasNext()){
									String patId="";
									String patName="";
									String episodeId="";
									String labName="";
									String labId="";
									String testGroupname="";
									int testGroupId=0;
									String testname="";
									int testId=0;
									String sampleId="";
									String age = "";
									String gender ="";
									String patientDOB = "";
									String resultid="";
									String bomName="";
									int printCount=0;
									String bgColorCode="#FFA500";
									LabResultTbl printVO= (LabResultTbl)it1.next();
									if(printVO.getPatientDetailsTbl()!=null){
										String fName	=	"";
										String lName	=	"";
										if(printVO.getPatientDetailsTbl().getPatientId()!=null && !printVO.getPatientDetailsTbl().getPatientId().equals("")){
											patId=printVO.getPatientDetailsTbl().getPatientId();
										}
										if(printVO.getPatientDetailsTbl().getFirstName()!=null && !printVO.getPatientDetailsTbl().getFirstName().equals("")){
											fName	=	printVO.getPatientDetailsTbl().getFirstName();
										}
										if(printVO.getPatientDetailsTbl().getLastName()!=null && !printVO.getPatientDetailsTbl().getLastName().equals("")){
											lName	=	printVO.getPatientDetailsTbl().getLastName();
										}
										patName=fName+" "+lName;
										if(printVO.getPatientDetailsTbl().getDob()!=null){
											age	=	util.findAgeFromDOB(printVO.getPatientDetailsTbl().getDob());
											patientDOB   =   sdf.format(printVO.getPatientDetailsTbl().getDob());
											
											
										}
										if(printVO.getLabSampleTbl()!=null && printVO.getLabSampleTbl().getEpisodeServiceRenderedTbl()!=null && printVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM()!=null && printVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc()!=null){
											bomName			=	printVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getMatServiceHeaderSpTblForBOM().getMaterialDesc();
										}
										if(printVO.getPatientDetailsTbl().getMasterGenderTbl()!=null){
											gender	=	printVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
										}
										if(printVO.getResultId()!=null){
											resultid=printVO.getResultId().toString();
											
										}
									}
									if(printVO.getEpisodeDetailsTbl()!=null){
										episodeId=printVO.getEpisodeDetailsTbl().getEpisodeId();
									}
									if(printVO.getLabSampleTbl()!=null){
										sampleId=printVO.getLabSampleTbl().getSampleId();
									}
									if(printVO.getMasterTestgroupTbl()!=null){
										testGroupname=printVO.getMasterTestgroupTbl().getTestGroupDesc();
										testGroupId=printVO.getMasterTestgroupTbl().getTestgroupId();
									}
									if(printVO.getMasterTestTbl()!=null){
										testname=printVO.getMasterTestTbl().getTestDesc();
										testId=printVO.getMasterTestTbl().getTestId();
									}
									if(printVO.getPrintCount()!=null && printVO.getPrintCount()!=0){
										printCount=printVO.getPrintCount();
									
									}
									if(printVO.getLabSampleTbl()!=null && printVO.getLabSampleTbl().getEpisodeServiceRenderedTbl()!=null && printVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getPriority()!=null){
										bgColorCode	=	printVO.getLabSampleTbl().getEpisodeServiceRenderedTbl().getPriority().toString().equals("1")?"#FFA500":"";
									}
									
										if(!sampleGlobalID.equals(sampleId)){
											sampleGlobalID	=	sampleId;
										%>
											<tr style="background-color:<%=bgColorCode%>">
												<td><%=sampleId%></td>
												<td><%=patId%></td>
												<td><%=patName%></td>
												<td><%=episodeId%></td>
												<% if(testGroupname!=null && !testGroupname.equals("")){ %>
														<td><%=testGroupname%></td>
												<%}else if(bomName!=null && !bomName.equals("")){%>
														<td><%=bomName%></td>
												<%}else{%>
														<td>--</td>
												<%}%>
												
												<% if(testGroupname!=null && !testGroupname.equals("")){ %>
														<td>--</td>
												<%}else if(bomName!=null && !bomName.equals("")){%>
														<td>--</td>
												<%}else{%>
														<td><%=testname%></td>
												<%}%>
												
												<td><%= printVO.getStatus()%></td>
												<% if (! printVO.getStatus().equalsIgnoreCase("Pending") && !printVO.getStatus().equalsIgnoreCase("De-Authorised") && !printVO.getStatus().equalsIgnoreCase("Result Entered")){%>
												<!--<td><input type="button" value="Print" id="print" name="print" onclick="printpopup('<%=patId%>','<%=episodeId%>','<%=sampleId%>','<%=testGroupId%>','<%=testId%>','<%=resultid %>','<%=age%>','<%=gender%>','<%=patientDOB%>')" /></td>-->
												<td><input type="button" value="Print" id="print" name="print" onclick="printSample('<%=patId%>','<%=episodeId%>','<%=sampleId%>','<%=testGroupId%>','<%=testId%>','<%=resultid %>','<%=age%>','<%=gender%>','<%=patientDOB%>','<%=printCount%>')" /></td>
												<%}else{%>
												<td>&nbsp;</td>
												<%}%>
											</tr>
				<%					    }
								}
							} %>
									</tbody>
								</table>
							</td>
						</tr>
						<input type="hidden" name="PrpatId" id ="PrpatId"  value=""/>
						<input type="hidden" name="PrEpisodeIdd" id ="PrEpisodeIdd"  value=""/>
						<input type="hidden" name="PrSampleId" id ="PrSampleId"  value=""/>
						<input type="hidden" name="PrTestGroupId" id ="PrTestGroupId"  value=""/>
						<input type="hidden" name="PrTestId" id ="PrTestId"  value=""/>
						<input type="hidden" name="PrResultid" id ="PrResultid"  value=""/>
						<input type="hidden" name="PrAge" id ="PrAge"  value=""/>
						<input type="hidden" name="PrGender" id ="PrGender"  value=""/>
						<input type="hidden" name="PrPatientDOB" id ="PrPatientDOB"  value=""/>
						<input type="hidden" name="pCount" id ="pCount"  value=""/>
						<input type="hidden" name="dispatch" value=""/>
					</table>
				</FORM>
			</div>	
		</div>	
	</body>
