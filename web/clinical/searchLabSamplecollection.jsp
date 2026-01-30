	<%@ page import="org.hibernate.Session"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.HashMap"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.Hashtable"%>

<%
    Utility util = Utility.getInstance();
	ArrayList list = new ArrayList();
	ArrayList list1 = new ArrayList();
	if (request.getAttribute("sampleSearchList") != null) {
		list = (ArrayList) request.getAttribute("sampleSearchList");
		list1 = (ArrayList) request.getAttribute("sampleSearchList");
		HttpSession session1 = request.getSession();
		session1.setAttribute("sampleSearchList", list);
	}
%>
<jsp:useBean id="form1"
	class="com.cgsl.neura.bean.SampleCollectionSearchInputVO" scope="page" />
<script type="text/javaScript" src="js/ajax.js"></script>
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
			};
			function GetValueFromChild(myVal1){
				document.saveForm.patientID.value=myVal1;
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
			var flag1=false;
			function sampleChecking(){	
				var myString = "";
				var str="";
				var uniqueID = "";
				var testID = "";
				var testName = "";
				//var volume=0;
				var volume="";
				var dob="";
				var flag = "";
				var testType="";
				var tlen = document.getElementById('len').value;
				//alert(" Tlen "+tlen);
				for(var ii=1;ii<=tlen;ii++){
					var chk = document.getElementById('checkHide'+ii).value;
					//alert(chk);
					if(document.getElementById("check"+chk).checked){
						flag = true;
						break;
					}else{
						flag = false;
					}
				}
				if(flag){
			<%Iterator it = list.iterator();
			while (it.hasNext()) {
				SampleCollectionSearchOutputVO sampleCollection = (SampleCollectionSearchOutputVO) it.next();%>
				if(document.getElementById('check<%=sampleCollection.getUniqueID()%>').checked){
						var patientID = '<%=sampleCollection.getPatientID()%>';
						var episodeID = '<%=sampleCollection.getEpisodeID()%>';
						var sampleTypeID = '<%=sampleCollection.getSampleTypeID()%>';
						var containerTypeID='<%=sampleCollection.getContainerTypeID()%>';
						var testType='<%=sampleCollection.getType()%>';
						//myString = patientID+"-"+episodeID+"-"+labID+"-"+sampleTypeID+"-"+containerTypeID;
						if(uniqueID!=null && uniqueID!=""){
							uniqueID = uniqueID+",<%=sampleCollection.getUniqueID()%>";
						}else{
							uniqueID = "<%=sampleCollection.getUniqueID()%>";
						}
						if(testID!=null && testID!=""){
							testID = testID + ",<%=sampleCollection.getTestID()%>";
						}else{
							testID ="<%=sampleCollection.getTestID()%>";
						}
						if(testName!=null && testName!=""){
							testName = testName + ",<%=sampleCollection.getTestName()%>";
						}else{
							testName = "<%=sampleCollection.getTestName()%>";
						}
					
						volume	= "<%=sampleCollection.getVolumeRequired()%>";
						//alert(testName);
						if(str=="" || myString==str){
							flag1=true;
						}else{
							alert("Unable to create a single sample for these selections");
							flag1=false;
							return false;
						}
						str = myString;
					}	
			<%}%>
				}else{
					alert(" Select any record from the grid ");
				}
				if(flag1==true)	{
					var url='sampleCollectionDetail.jsp?testID='+testID+'&uniqueID='+uniqueID+'&testName='+testName+'&volume='+volume+'&type='+testType;
					//window.open(url,'123','height=400, width=1000');
					var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
				}
			}
			function viewSample(){
			<% Iterator its = list.iterator();
			while (its.hasNext()) {
				SampleCollectionSearchOutputVO sampleCollection = (SampleCollectionSearchOutputVO) its.next();%>
					if(document.getElementById('check<%=sampleCollection.getUniqueID()%>').checked){
						var sid='<%=sampleCollection.getUniqueID()%>';
						var volume='<%=sampleCollection.getVolumeRequired()%>';
						var testName="<%=sampleCollection.getTestName()%>";
						var tid = '<%=sampleCollection.getTestID()%>';
						var testType='<%=sampleCollection.getType()%>';
						var url='sampleCollectionDetail.jsp?sampleID='+sid+'&volume='+volume+'&testName='+testName+'&tid='+tid+'&type='+testType;
						//window.open(url,'123','height=400, width=1000');
						var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
					}
			<%}%>
			}
			function mandatory(){
				var pateintId=document.getElementById('patientID').value;
				var fromDate = document.getElementById('dateFrom').value;
				var toDate = document.getElementById('dateTo').value;
				var testID=document.getElementById('testID').value;
				/* var labID=document.getElementById('labID').value; */
				var episodeType = document.getElementById('episodeType').value;
				datecheck();
				alert(" 1 "+pateintId+" 2 "+fromDate+" 3 "+toDate+" 4 "+testID+" 5 "+episodeType);
				/* if(pateintId=="" && fromDate=="" && toDate=="" && testID=="" && labID=="" && episodeType =="" ){
					alert("Enter Some Search Criteria");
					return false;
				} */
				if(pateintId=="" && fromDate=="" && toDate=="" && testID=="" && episodeType =="" ){
					alert("Enter Some Search Criteria");
					return false;
				}
				return true;
			}
			function datecheck() {
				var date1=document.saveForm.dateFrom.value;
				var date2=document.saveForm.dateTo.value;
				if(date1==""){
					alert("Enter From Date");
					document.saveForm.dateFrom.focus();
					return false;
				}
				if(date2==""){
					alert("Enter To Date");
					document.saveForm.dateTo.focus();
					return false;		
				}
				if(date1!="" && date2==""){
					alert("Enter To Date");
					document.saveForm.dateTo.focus();
					return false;
				}
				if(date2!="" && date1==""){
					alert("Enter From Date");
					document.saveForm.dateFrom.focus();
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
				if (today.getTime()< date11.getTime()){
					alert("From Date should Not be greater than Current Date");
					return false;
				}else if (date11.getTime()>date22.getTime()){
					alert("To date should be greater than From date");
					return false;
				}else if (today.getTime()< date22.getTime()){
					alert("To Date should not be greater than current date");
					return false;
				}
				return true;
			}
			function check(){
				if(!datecheck())
					return false;
				else
					return true;
			}
			function set(target){
				document.saveForm.dispatch.value=target;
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
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
			$(document).ready(function () {
				<%if (request.getAttribute("empty") != null) {%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Lab Sample Collection', 
							message:  'No records found', 
							timeout:   2000 
						});
				<%} else {%>
						$("#dateFrom").val(dateFormat(new Date(), "DD/MM/YYYY"));
						$("#dateTo").val(dateFormat(new Date(), "DD/MM/YYYY"));
				<%}
				String bgColorCode="";
				if (request.getAttribute("colorCode") != null && !request.getAttribute("colorCode").equals("#000")) {
					bgColorCode = (String) request.getAttribute("colorCode");
					
				}
				if (request.getAttribute("labSampleCollect") != null && !request.getAttribute("labSampleCollect").equals("")) {
					String patId = "";
					String genDate = "";
					
					if (request.getAttribute("labPatId") != null) {
						patId = (String) request.getAttribute("labPatId");
					}
					
					if (request.getAttribute("labGenDate") != null) {
						genDate = (String) request.getAttribute("labGenDate");
					}%>
						document.getElementById('patientID').value='<%=patId%>';
						document.getElementById('dateFrom').value='<%=genDate%>';
						document.getElementById('dateTo').value='<%=genDate%>';
						document.getElementById('color').value='<%=bgColorCode%>';
						document.saveForm.dispatch.value	=	'samplesearch';
						$('#saveForm').trigger('submit');
						//document.getElementById('patPopUp').style.display = 'none';
			<%  } %>
			});
		function GetValueFromChild(myValue) {
			document.getElementById('patientID').value = myValue;
			document.getElementById('patientID').focus();
		}
		function dateFormat(date, format) {
			// Calculate date parts and replace instances in format string accordingly
			format = format.replace("DD", (date.getDate() < 10 ? '0' : '')
					+ date.getDate()); // Pad with '0' if needed
			format = format.replace("MM", (date.getMonth() < 9 ? '0' : '')
					+ (date.getMonth() + 1)); // Months are zero-based
			format = format.replace("YYYY", date.getFullYear());
			return format;
		}
		
		//Auto Complete Manager
		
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
<%
	if (request.getAttribute("searchCriteria") != null) {
		form1 = (SampleCollectionSearchInputVO) request
				.getAttribute("searchCriteria");
	}
%>
<body>
	<div id="content">
		<div id="wrapper">
			<form name="saveForm" action="sampleaction.do" method="post" id="saveForm">
				<div style="" id="titletxt">
					<h3>Sample Collection</h3>
				</div>
				<table width="100%" border="0">
					<tr>
						<td width="100%">
							<table width="100%">
								<tbody>
									<tr>
										<td align=right width=47%>Patient ID</td>
										<TD><label> <input type="text" id="patientID" name="patientID" class="input_field_medium" />&nbsp;<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/>
										<!-- <a id="patPopUp" name="patPopUp" href="javascript:PopupCenter('patientOpenSFS.jsp','111',835,650,'search'); ">
														<img border="0" src="images/icon_sfs.gif" class="icon">
														</a> -->
											</label></TD>
									</tr>
									<tr>
										<td align=right width=47%>Date [From - To] <span
											class="mandatory">*</span></td>
										<td><input readonly="true" type="text" name="dateFrom"
											id="dateFrom" value="<%=form1.getDateFrom()%>"
											class="input_field_small" /> dd/mm/yyyy - <input type="text"
											readonly="true" name="dateTo" id="dateTo"
											value="<%=form1.getDateTo()%>" class="input_field_small" />
											dd/mm/yyyy</td>
									</tr>
									<tr>
										<td align=right width=47%>Episode Type</td>
										<td><select name="episodeType" id="episodeType"
											class="input_field_mdropdown">
												<option></option>
												<%
													try {
														Hashtable ht = (Hashtable) application.getAttribute(
																"episodeTypeList");
														ArrayList listOfIds = (ArrayList) ht.get("Ids");
														String id = "";
														String desc = "";
														if (listOfIds != null) {
															for (int i = 0; i < listOfIds.size(); i++) {
																id = listOfIds.get(i).toString();
																desc = ht.get(id).toString();
																if (id.equals(form1.getEpisodeType())) {
												%>
												<option selected value="<%=id%>">
													<%=desc%></option>
												<%
													} else {
												%>
												<option value="<%=id%>">
													<%=desc%></option>
												<%
													}
															}
														}
													} catch (Exception ex) {
														ex.printStackTrace();
													}
												%>
										</select></td>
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
									<tr>
										<td align=right>Test Name</td>
										<td><select name="testID" id="testID"
											class="input_field_mdropdown">
												<option></option>
												<%
													try {
														Hashtable ht = util.getAllTests();
														ArrayList listOfIds = (ArrayList) ht.get("Ids");
														String id = "";
														String desc = "";
														if (listOfIds != null) {
															for (int i = 0; i < listOfIds.size(); i++) {
																id = listOfIds.get(i).toString();
																desc = ht.get(id).toString();
																if (form1.getTestID() != null) {
																	String testid = form1.getTestID();
																	if (id.equals(testid)) {
												%>
												<option selected="selected" value="<%=id%>">
													<%=desc%></option>
												<%
													} else {
												%>
												<option value="<%=id%>">
													<%=desc%></option>
												<%
													}
																}
															}
														}
													} catch (Exception ex) {
														ex.printStackTrace();
													}
												%>
										</select></td>
									</tr>
									<tr>
										<td align=right>Status</td>
										<td>
											<%
												if (form1.getStatus().equalsIgnoreCase("Pending")
														|| form1.getStatus().equalsIgnoreCase("")) {
											%>
											<input type="radio" checked="checked" name="status"
											id="status" value="Pending">Pending&nbsp;&nbsp; <input
											type="radio" name="status" value="Collected">Collected&nbsp;&nbsp;
											<input type="radio" name="status" value="All">All&nbsp;&nbsp;
											<%
												}
												if (form1.getStatus().equalsIgnoreCase("Collected")) {
											%> <input
											type="radio" name="status" value="Pending" id="status">Pending&nbsp;&nbsp;
											<input type="radio" checked="checked" name="status"
											value="Collected">Collected&nbsp;&nbsp; <input
											type="radio" name="status" value="All">All&nbsp;&nbsp;
											<%
												}
												if (form1.getStatus().equalsIgnoreCase("All")) {
											%> <input
											type="radio" name="status" value="Pending" id="status">Pending&nbsp;&nbsp;
											<input type="radio" name="status" value="Collected">Collected&nbsp;&nbsp;
											<input type="radio" checked="checked" name="status"
											value="All">All&nbsp;&nbsp; <%
 	                                            }
 	                                          %>
										</td>
									</tr>
									<TR>
										<TH colspan="2" class="tblFooters" align="right">
											<input type="submit" name="samplesearch" id="samplesearch" value="Sample Search" onclick="set('samplesearch');" />
											<input	type="submit" name="reset" id="reset" value="Reset"	onclick="set('reset')" />
										</TH>
									</TR>
								</tbody>
							</table>
						</td>
					</tr>
					<tr>
						<td>
							<%
								if (list1.size() > 0) {
									String Head = "";
									String disabled = "";
									String cdisabled = "";
									if (form1.getStatus().equalsIgnoreCase("Pending")) {
										Head = "Pending";
										disabled = "style='display:none'";
									} else if (form1.getStatus().equalsIgnoreCase("Collected")) {
										Head = "Collected";
										cdisabled = "style='display:none'";
									} else {
										Head = "Pending & Collected";
									}
							%>
							<table border="0" width="100%">
								<tbody>

									<TR>
										<td colspan=10 align='left'><fieldset class="step">
												<legend><%=Head%>
													Sample Details
												</legend>
											</fieldset></td>
									</tr>
								</tbody>
							</table>
							<!-- <div style="height: 200px; width: 100%; overflow: auto; border: solid; border-width: thin; border-color: #99B8CA">-->
								<table border="0" width="100%">
									<tbody>
										<TR class="hder">
											<th>S.No.</th>
											<th>Patient ID</th>
											<th>Patient Name</th>
											<th>Episode ID</th>
											<th <%=disabled%>>Sample ID</th>
											<th>panel/package</th>
											<th>Test Name</th>
											<th <%=disabled%>>Date &amp; Time of collection</th>
											<th>Sample Type</th>
											<th <%=disabled%> <%=cdisabled%>>Sample Status</th>
										</TR>
										<%
											Iterator it1 = list1.iterator();
												int i = 0;
												int kk = 0;
												String testType="";
												while (it1.hasNext()) {
													SampleCollectionSearchOutputVO sampleCollection = (SampleCollectionSearchOutputVO) it1.next();
													i++;
													if(sampleCollection.getType()!=null && !sampleCollection.getType().equals("")){
														
														testType=sampleCollection.getType();
													}
													
													
													bgColorCode=sampleCollection.getPriority().equals("1")?"#FFA500":"";
													
										%>
										<TR style="background-color:<%=bgColorCode%>">
											<td>
												<%
													if (form1.getStatus().equalsIgnoreCase("Pending")
																	|| form1.getStatus().equalsIgnoreCase("")) {
												%>
												<input type="radio" name="checkSample" id="check<%=sampleCollection.getUniqueID()%>" value="<%=sampleCollection.getUniqueID()%>" /> 
												<input type="hidden" name="checkHide<%=i%>" id="checkHide<%=i%>" value="<%=sampleCollection.getUniqueID()%>"> <%
											 	}
											 	if (form1.getStatus().equalsIgnoreCase("Collected")) {%>       
									            <input	type="radio" name="checkSample" id="check<%=sampleCollection.getSampleID()%>" value="<%=sampleCollection.getSampleID()%>" />
												 <%}
											 		 if (form1.getStatus().equalsIgnoreCase("All")) {
											   %> <%=i%>
											    <%}%>
											</td>
											<td><%=sampleCollection.getPatientID()%></td>
											<td><%=sampleCollection.getPatientName()%></td>
											<td><%=sampleCollection.getEpisodeID()%></td>
											<td <%=disabled%>><%=sampleCollection.getSampleID()%></td>
											<%	if(!sampleCollection.getType().equals("LEIS")){%>
												<td><%=sampleCollection.getTestName()%></td>
											<%	}else{%>
												<td>--</td>
											<%	}if(sampleCollection.getType().equals("LEIS")){%>
												<td><%=sampleCollection.getTestName()%></td>
											<%	}else{%>
												<td>--</td>
											<%	}%>
											<td <%=disabled%>><%=sampleCollection.getDateOfCollection()%></td>
											<td><%=sampleCollection.getSampleType()%></td>
											<td <%=disabled%> <%=cdisabled%>><%=sampleCollection.getStatus()%></td>
										</TR>
										<%
											kk++;
												}
										%>
										<input type="hidden" name="len" id="len" value="<%=i%>" />
										<input type="hidden" name="type" id="type" value="<%=testType%>"/>
									</tbody>
								</table>
							<!-- </div> -->
							<table border="0" width="100%">
								<tr>
									<th colspan="10" align="right">
										<%
											if (form1.getStatus().equalsIgnoreCase("Pending") || form1.getStatus().equalsIgnoreCase("")) {	%>
												<input type="button" value="Insert Sample Details"	onclick="return sampleChecking();" /> <%
											}
											if (form1.getStatus().equalsIgnoreCase("Collected")) {%>
												<input	type="button" value="View Sample Details" onclick="return viewSample();" /> <%
											}%>
											<input type="submit" name="resetPage" id="resetPage" style="display: none;"	onClick="set('reset');" />
									</th>
								</tr>
							</table> <%
						}
					 %>
						</td>
					</tr>

				</table>
				<input type="hidden" name="dispatch" value="error" />
				<input type="hidden" name="color" id="color"/>
			</form>
		</div>
	</div>
</body>
