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
<%@page import="org.apache.struts.util.TokenProcessor"%>
<% Utility util = Utility.getInstance(); %>
<%@ page import="java.util.Hashtable"%>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.SampleCollectionSearchInputVO" scope="page" />
<%		ArrayList list=new ArrayList();
		ArrayList list1=new ArrayList();
		HttpSession session1=request.getSession();
		if(request.getAttribute("acknowledgeSearchList")!=null){	
			list =(ArrayList)request.getAttribute("acknowledgeSearchList");
			list1 =(ArrayList)request.getAttribute("acknowledgeSearchList");
			session1.setAttribute("acknowledgeSearchList",list);
		}%>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
		<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
		%>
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
			function GetValueFromChild(myVal1){	//alert(myVal1);
				document.labAcknowledge.patientID.value=myVal1;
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
				var date1=document.labAcknowledge.dateFrom.value;
				var date2=document.labAcknowledge.dateTo.value;
				 if(date1==""){
					alert("Enter From Date");
					document.labAcknowledge.dateFrom.focus();
					return false;
				}
				if(date2==""){
					alert("Enter To Date");
					document.labAcknowledge.dateTo.focus();
					return false;		
				}        
				if(date1!="" && date2==""){
					alert("Enter To Date");
					document.labAcknowledge.dateTo.focus();
					return false;
				}
				if(date2!="" && date1==""){
					alert("Enter From Date");
					document.labAcknowledge.dateFrom.focus();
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
				}else if(date11.getTime()>date22.getTime()){
					alert("To date should be greater than From date");
					return false;
				}else{
					 document.labAcknowledge.submit();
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
				document.labAcknowledge.dispatch.value=target;
			}
			function checkreason(){
		<%		Iterator it4 = list.iterator();
				while(it4.hasNext()){
					SaveAcknowledgeSampleVO acknowledgeVO= (SaveAcknowledgeSampleVO)it4.next();	%>
					if(document.getElementById("ack<%=acknowledgeVO.getUniqueID()%>").value=="no"){
						if(document.getElementById("reason<%=acknowledgeVO.getUniqueID()%>").value==""){
							document.getElementById("reason<%=acknowledgeVO.getUniqueID()%>").focus();
							alert('Reason Required');
							return false;
						}
					}
		<%		}%>
				return true;
			}
			function reasonEnable(){
		<%		Iterator it2 = list.iterator();
				 while(it2.hasNext()){
					SaveAcknowledgeSampleVO acknowledgeVO= (SaveAcknowledgeSampleVO)it2.next();	%>
						if(document.getElementById("ack<%=acknowledgeVO.getUniqueID()%>").value=="no"){
							document.getElementById("reason<%=acknowledgeVO.getUniqueID()%>").value="";
							document.getElementById("reason<%=acknowledgeVO.getUniqueID()%>").disabled=false;
						}
						if(document.getElementById("ack<%=acknowledgeVO.getUniqueID()%>").value=="yes" || document.getElementById("ack<%=acknowledgeVO.getUniqueID()%>").value=="wait"){
							document.getElementById("reason<%=acknowledgeVO.getUniqueID()%>").value="-";
							document.getElementById("reason<%=acknowledgeVO.getUniqueID()%>").disabled=true;
						}
		<%		}%>
			}
			function reasonEnableRej(){
		<%		Iterator it3 = list.iterator();
				 while(it3.hasNext()){
					SaveAcknowledgeSampleVO acknowledgeVO= (SaveAcknowledgeSampleVO)it3.next();	%>
						if(document.getElementById("ack<%=acknowledgeVO.getUniqueID()%>").value=="Rejected"){
							document.getElementById("reason<%=acknowledgeVO.getUniqueID()%>").value="";
							document.getElementById("reason<%=acknowledgeVO.getUniqueID()%>").disabled=false;
						}
						if(document.getElementById("ack<%=acknowledgeVO.getUniqueID()%>").value=="Acknowledge"){
							document.getElementById("reason<%=acknowledgeVO.getUniqueID()%>").value="-";
							document.getElementById("reason<%=acknowledgeVO.getUniqueID()%>").disabled=true;
						}
		<%		}%>
			}
			function vendorEnable(id){
				if(document.getElementById("outSource"+id).checked ){
					document.getElementById("vendor"+id).disabled=false;				
				}else{
					document.getElementById("vendor"+id).value="";
					document.getElementById("vendor"+id).disabled=true;					
				} 
			}
			function setIdValue(value){
				document.getElementById("sampleId").value = value;
				document.getElementById("reason").disabled=false;
				return true;
			}
			window.onload = function() {
		<%		String msg = "";
				if(request.getAttribute("status")!=null){
					msg = (String)request.getAttribute("status");%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Lab Sample Acknowledgement', 
			            message:  '<%=msg%>', 
			            timeout:   2000 
			        });
		<%		}		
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
			
			//Auto Complete Manager
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientID" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientStatusOpenPrint",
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
					 .append( "<a>" + item.id + "-" + item.name + "-" + item.barcode+ "-" + item.age +"-"+ item.episodeId +"-"+ item.mobile +"</a>" )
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
					<h3>Sample Acknowledgement</h3>    
				</div>
				<form name="labAcknowledge"  action="acknowledgeAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="100%">
								<table width="100%">
									<tbody>
										
										<tr>
											<td align=right width=47% >Patient ID</td>
											<td width=53%><input type="text" maxlength="14" name="patientID"  id="patientID" value="<%=form1.getPatientID() %>" />&nbsp;&nbsp;
											<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/> 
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
													<option value="">Select</option>
		<% 											try{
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
		<%										if (form1.getStatus().equalsIgnoreCase("Waiting") || form1.getStatus().equalsIgnoreCase("")){%>
												<input type="radio"  checked="checked" name="status" value="Waiting">Collected&nbsp;&nbsp;
												<input type="radio"  name="status" value="Acknowledge">Acknowledged&nbsp;&nbsp;
												<input type="radio"  name="status" value="Rejected">Rejected&nbsp;&nbsp;
												<input type="radio"  name="status" value="Outsourced">OutSourced&nbsp;&nbsp;
												<input type="radio"  name="status" value="All">All&nbsp;&nbsp;
		<%										}if (form1.getStatus().equalsIgnoreCase("Acknowledge")){%>
												<input type="radio"   name="status" value="Waiting">Collected&nbsp;&nbsp;
												<input type="radio" checked="checked" name="status" value="Acknowledge">Acknowledged&nbsp;&nbsp;
												<input type="radio"  name="status" value="Rejected">Rejected&nbsp;&nbsp;
												<input type="radio"  name="status" value="Outsourced">OutSourced&nbsp;&nbsp;
												<input type="radio"  name="status" value="All">All&nbsp;&nbsp;
		<%										}if (form1.getStatus().equalsIgnoreCase("Rejected")){%>
												<input type="radio"  name="status" value="Waiting">Collected&nbsp;&nbsp;
												<input type="radio"  name="status" value="Acknowledge">Acknowledged&nbsp;&nbsp;
												<input type="radio" checked="checked" name="status" value="Rejected">Rejected&nbsp;&nbsp;
												<input type="radio"  name="status" value="Outsourced">OutSourced&nbsp;&nbsp;
												<input type="radio" name="status" value="All">All&nbsp;&nbsp;
		<%										}if (form1.getStatus().equalsIgnoreCase("Outsourced")){%>
												<input type="radio"  name="status" value="Waiting">Collected&nbsp;&nbsp;
												<input type="radio"  name="status" value="Acknowledge">Acknowledged&nbsp;&nbsp;
												<input type="radio"  name="status" value="Rejected">Rejected&nbsp;&nbsp;
												<input type="radio"  name="status" checked="checked" value="Outsourced" >OutSourced&nbsp;&nbsp;
												<input type="radio" name="status" value="All">All&nbsp;&nbsp;
		<%										}if (form1.getStatus().equalsIgnoreCase("All")){%>
												<input type="radio"  name="status" value="Waiting">Collected&nbsp;&nbsp;
												<input type="radio"  name="status" value="Acknowledge">Acknowledged&nbsp;&nbsp;
												<input type="radio"  name="status" value="Rejected">Rejected&nbsp;&nbsp;
												<input type="radio"  name="status" value="Outsourced">OutSourced&nbsp;&nbsp;
												<input type="radio" checked="checked" name="status" value="All">All&nbsp;&nbsp;
		<%										}	%>
											</td>
										</tr>
										<TR>
											<TH colspan="2" class=tblFooters align=right >
												<input type="submit" id="search" name="search" value="Sample Search" onclick="set('acknowledgesearch'); return check();"/>
												<input type="submit" onclick="set('reset');" value="Reset" id="reset" name="reset"/>
											</TH>
										</TR>
									</tbody>
								</table>
							</td>
						</tr>
						<tr>
		<% 				if (form1.getStatus().equalsIgnoreCase("Waiting")){%>
							<td> 	
								<table border="0" width=100%>
									<thead>
										<TR ><td colspan=13 align='left'><fieldset class="step"><legend>Collected Sample Acknowledge</legend></fieldset></td></tr>
									</thead>	
								</table>
								<!-- <div style="height:200px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">-->
									<table border="0" width=100%>
										<tbody>
											<TR class="hder">
												<th width="60">Patient ID</th>
												<th width="67">Patient Name</th>
												<th width="69">Episode ID</th>
												<th width="67">Sample ID</th>
												<th width="67">panel/package</th>
												<th width="56">Test Name</th>
												<th width="150">Date &amp; Time of collection</th>
												<th width="96">Expected Completion Days</th>
												<th width="71" style="display:none">Status</th>
												<th width="63">Out Source</th>
												<th width="156">Acknowledge/Rejected</th>
												<th width="138">Reason for
													Rejection</th>
												<th width="138">Vendor List</th>
											</TR>
										<%	if(request.getAttribute("empty")==null){
												if(list.size()>0 ){
													Iterator it1 = list.iterator();
													while(it1.hasNext()){
														SaveAcknowledgeSampleVO acknowledgeVO= (SaveAcknowledgeSampleVO)it1.next();
														String bgColorCode=acknowledgeVO.getPriority().equals("1")?"#FFA500":"";%>
											<TR style="background-color:<%=bgColorCode%>" >
												<td><%= acknowledgeVO.getPatientID()%> </td>
												<td><%= acknowledgeVO.getPatientName()%></td>
												<td><%= acknowledgeVO.getEpisodeID()%></td>
												<td><%= acknowledgeVO.getSampleID()%></td>
												<%	if(!acknowledgeVO.getType().equals("LEIS")){%>
												<td><%=acknowledgeVO.getTestName()%></td>
												<%	}else{%>
												<td>--</td>
												<%	}if(acknowledgeVO.getType().equals("LEIS")){%>
												<td><%=acknowledgeVO.getTestName()%></td>
												<%	}else{%>
												<td>--</td>
												<%	}%>
												<td><%= acknowledgeVO.getDateOfCollection()%></td>
												<td><%= acknowledgeVO.getExpected()%></td>
												<td style="display:none"><%= acknowledgeVO.getStatus()%></td> 
												<input type="hidden" id="sampleId" name="sampleId"  />
												<td><input type="checkbox" name="outSource<%=acknowledgeVO.getUniqueID()%>" id="outSource<%=acknowledgeVO.getUniqueID()%>" value="yes" onclick="vendorEnable('<%=acknowledgeVO.getUniqueID()%>')"/></td>
												<td><select id="ack<%=acknowledgeVO.getUniqueID()%>" name="ack<%=acknowledgeVO.getUniqueID()%>" onchange="reasonEnable()">
														<option value="wait" id="wait<%=acknowledgeVO.getUniqueID()%>" > Wait</option>
														<option value="yes" id="ackno<%=acknowledgeVO.getUniqueID()%>" > Acknowledge</option>
														<option value="no" id="rej<%=acknowledgeVO.getUniqueID()%>" > Rejected </option>
													</select>
												</td>
												<td><select id="reason<%=acknowledgeVO.getUniqueID()%>" disabled name="reason<%=acknowledgeVO.getUniqueID()%>" >
													<option value="">Select...</option>
													<option value="Spoiled specimen">Spoiled specimen</option>
													<option value="Incorrect specimen">Incorrect specimen</option>
													<option value="Qty insufficient">Qty insufficient</option>
													<option value="Vol not recorded">Vol not recorded</option>
													<option value="No Collection Date">No Collection Date</option>
													<option value="Container Breakage">Container Breakage</option>
													<option value="Blood clotted">Blood clotted</option>
													<option value="Speciman Frozen">Speciman Frozen</option>
													<option value="No Test marked">No Test marked</option>
													<option value="Unlabeled">Unlabeled</option>
													<option value="Incorrectly labeled">Incorrectly labeled</option>
													</select>
												</td>
												<td>
													<select id="vendor<%=acknowledgeVO.getUniqueID()%>" disabled name="vendor<%=acknowledgeVO.getUniqueID()%>"  >
														<option value="">Select...</option>
						<% 								try {
															Hashtable ht		= 	util.getVendorListForLaboratory();
															ArrayList listOfIds =	(ArrayList)ht.get("Ids");
															String  glid="";String desc="";
															if(listOfIds!=null) {
																for(int i=0;i<listOfIds.size();i++) {
																	glid 		= 	listOfIds.get(i).toString();
																	desc 		= 	ht.get(glid).toString();	%>
																	<option value="<%=glid%>" > <%=desc%></option>
						<% 											
																}
															}
														}catch(Exception ex) {
															ex.printStackTrace();
														}	%>
													</select>
												</td>
										<% 			}	
												}%>
											</TR>
		<% 										if (form1.getStatus().equalsIgnoreCase("Waiting")){%>
											<tr>
												<th colspan="13" width=100%  align="right"><span class="tblFooters">
													<input type="submit" onclick="set('saveAcknowledge'); return checkreason();" name="save" value="Save" /></span>	</th>
											</tr>	
										</tbody>
									</table>
								<!-- </div> -->
							</td>
						
		<%										}
											}else{
											}
						}%>
						</tr>		<!-- acknowledge-->
						<tr>
		<% 				if (form1.getStatus().equalsIgnoreCase("Acknowledge")){%>
							<td> 	
								<table border="0" width=100%>
									<thead>
										<TR ><td colspan=13 align='left'><fieldset class="step"><legend>Collected & Acknowledge</legend></fieldset></td></tr>
									</thead>	
								</table>
							<!-- <div style="height:200px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">-->
									<table border="0" width=100%>
										<tbody>
											<TR class="hder">
												<th width="60">Patient ID</th>
												<th width="67">Patient Name</th>
												<th width="69">Episode ID</th>
												<th width="67">Sample ID</th>
												<th width="67">Panel/package</th>
												<th width="56">Test Name</th>
												<th width="150">Date &amp; Time of collection</th>
												<th width="96">Expected Completion Days</th>
												<th width="71" style="display:none">Status</th>
												<th width="63">Out Source</th>
												<th width="156">Acknowledge/Rejected</th>
												<th width="138">Reason for
													Rejection</th>
												<th width="138">Vendor List</th>
											</TR>
										<%	if(request.getAttribute("empty")==null){
												if(list.size()>0 ){
													Iterator it1 = list.iterator();
													while(it1.hasNext()){
														SaveAcknowledgeSampleVO acknowledgeVO= (SaveAcknowledgeSampleVO)it1.next();%>
											<TR >
												<td><%= acknowledgeVO.getPatientID()%> </td>
												<td><%= acknowledgeVO.getPatientName()%></td>
												<td><%= acknowledgeVO.getEpisodeID()%></td>
												<td><%= acknowledgeVO.getSampleID()%></td>
												<%	if(!acknowledgeVO.getType().equals("LEIS")){%>
												<td><%=acknowledgeVO.getTestName()%></td>
												<%	}else{%>
												<td>--</td>
												<%	}if(acknowledgeVO.getType().equals("LEIS")){%>
												<td><%=acknowledgeVO.getTestName()%></td>
												<%	}else{%>
												<td>--</td>
												<%	}%>
												<td><%= acknowledgeVO.getDateOfCollection()%></td>
												<td><%= acknowledgeVO.getExpected()%></td>
												<td style="display:none"><%= acknowledgeVO.getStatus()%></td> 
												<input type="hidden" id="sampleId" name="sampleId"  />
												<td><input type="checkbox" name="outSource<%=acknowledgeVO.getUniqueID()%>" id="outSource<%=acknowledgeVO.getUniqueID()%>" value="yes" onclick="vendorEnable('<%=acknowledgeVO.getUniqueID()%>')"/></td>
												<td>Acknowledge<input type="hidden" value="Acknowledge" name="ack<%=acknowledgeVO.getUniqueID()%>" id="ack<%=acknowledgeVO.getUniqueID()%>" >
											<!-- 	<td><select id="ack<%=acknowledgeVO.getUniqueID()%>" name="ack<%=acknowledgeVO.getUniqueID()%>" onchange="reasonEnableRej()">
														<option value="Acknowledge" id="ackno<%=acknowledgeVO.getUniqueID()%>" > Acknowledge</option>
														<option value="Rejected" id="rej<%=acknowledgeVO.getUniqueID()%>" > Rejected </option>
													</select> -->
												</td>
												<td><select id="reason<%=acknowledgeVO.getUniqueID()%>" disabled name="reason<%=acknowledgeVO.getUniqueID()%>" >
													<option value="">Select...</option>
													<option value="Spoiled specimen">Spoiled specimen</option>
													<option value="Incorrect specimen">Incorrect specimen</option>
													<option value="Qty insufficient">Qty insufficient</option>
													<option value="Vol not recorded">Vol not recorded</option>
													<option value="No Collection Date">No Collection Date</option>
													<option value="Container Breakage">Container Breakage</option>
													<option value="Blood clotted">Blood clotted</option>
													<option value="Speciman Frozen">Speciman Frozen</option>
													<option value="No Test marked">No Test marked</option>
													<option value="Unlabeled">Unlabeled</option>
													<option value="Incorrectly labeled">Incorrectly labeled</option>
													</select>
												</td>
												<td>
													<select id="vendor<%=acknowledgeVO.getUniqueID()%>" disabled name="vendor<%=acknowledgeVO.getUniqueID()%>"  >
														<option value="">Select...</option>
						<% 								try {
															Hashtable ht		= 	util.getVendorListForLaboratory();
															ArrayList listOfIds =	(ArrayList)ht.get("Ids");
															String  glid="";String desc="";
															if(listOfIds!=null) {
																for(int i=0;i<listOfIds.size();i++) {
																	glid 		= 	listOfIds.get(i).toString();
																	desc 		= 	ht.get(glid).toString();	%>
																	<option value="<%=glid%>" > <%=desc%></option>
						<% 											
																}
															}
														}catch(Exception ex) {
															ex.printStackTrace();
														}	%>
													</select>
												</td>
										<% 			}	
												}%>
											</TR>
		<% 										if (form1.getStatus().equalsIgnoreCase("Acknowledge")){%>
											<tr>
												<th colspan="13" width=100%  align="right"><span class="tblFooters">
													<input type="submit" onclick="set('saveRejectionAfterAcknowledge'); return checkreason();" name="save" value="Save" /></span>	</th>
											</tr>	
										</tbody>
									</table>
								<!-- </div> -->
							</td>
						
		<%										}
											}else{
											}
						}%>
						</tr>						
				<%
						String disabled="";
						String ssdisabled="";
						String sdisabled="";
						String Header="";
					//	if (form1.getStatus().equalsIgnoreCase("Acknowledge")){
						//	disabled="style='display:none'";
						//	ssdisabled="style='display:none'";
						//	Header="Acknowledged";
						//}else
						if (form1.getStatus().equalsIgnoreCase("Outsourced")){
							disabled="style='display:none'";
							ssdisabled="style='display:none'";
							Header="OutSourced";
						}else if (form1.getStatus().equalsIgnoreCase("Rejected")){
							ssdisabled="";
							disabled="style='display:none'";
							Header="Rejected";
						}else if (form1.getStatus().equalsIgnoreCase("All")){
							disabled="style='display:none'";
							Header="Collected/Acknowledged/Rejected/OutSourced ";
						}else{
						}
						if(!form1.getStatus().equalsIgnoreCase("All")){
							sdisabled="style='display:none'";
						}
						if (!form1.getStatus().equalsIgnoreCase("Waiting") && !form1.getStatus().equalsIgnoreCase("Acknowledge")){%>
							<td> 
								<table border="0" width=100%>
									<thead>
										<TR width=100%><td colspan=12 align='left'><fieldset class="step"><legend><%=Header%> Sample Acknowledge</legend></fieldset></td></tr>
									</thead>
								</table>
							<!-- <div style="height:200px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">-->
									<table border="0" width=100%>	
										<tbody>
											<TR class="hder">
												<th width="60">Patient ID</th>
												<th width="67">Patient Name</th>
												<th width="69">Episode ID</th>
												<th width="67">Sample ID</th>
												<th width="67">Panel/package</th>
												<th width="56">Test Name</th>
												<th width="150">Date &amp; Time of collection</th>
												<th width="96" <%=disabled%>>Expected Completion Days</th>
												<th width="71" <%=sdisabled%>>Status</th>
												<th width="63">Out Source</th>
												<th width="138" <%=ssdisabled%>>Reason for
												Rejection</th>
												<th width="138">Vendor List</th>
											</TR>
		<%								if(request.getAttribute("empty")==null){
											if(list.size()>0 ){
												Iterator it1 = list.iterator();
												while(it1.hasNext()){
													SaveAcknowledgeSampleVO acknowledgeVO= (SaveAcknowledgeSampleVO)it1.next(); %>
											<TR >
												<td><%= acknowledgeVO.getPatientID()%> </td>
												<td><%= acknowledgeVO.getPatientName()%></td>
												<td><%= acknowledgeVO.getEpisodeID()%></td>
												<td><%= acknowledgeVO.getSampleID()%></td>
												<%	if(!acknowledgeVO.getType().equals("LEIS")){%>
												<td><%=acknowledgeVO.getTestName()%></td>
												<%	}else{%>
												<td>--</td>
												<%	}if(acknowledgeVO.getType().equals("LEIS")){%>
												<td><%=acknowledgeVO.getTestName()%></td>
												<%	}else{%>
												<td>--</td>
												<%	}%>
												<td><%= acknowledgeVO.getDateOfCollection()%></td>
												<td style="display:none"><center>-</center></td>
												<td <%=sdisabled%>><%= acknowledgeVO.getStatus()%></td> 
												<input type="hidden" id="sampleId" name="sampleId"  />
												<td>
											<% 		if(acknowledgeVO.isOutsourcing()){%>
														Yes
											<%		} else{ %>
														No
											<%		}%>
												</td>
												<td <%=ssdisabled%>> 
		<% 											if(acknowledgeVO.getReason()!=null){%>
													<%= acknowledgeVO.getReason()%>
		<% 											}else{%>
													-
		<%											}%>
												</td>
												<td> 
		<% 											if(acknowledgeVO.getVendorid()!=null) { %>
														<%= acknowledgeVO.getVendorName()%>
		<%				  							} else  { %>
														-
		<% 											}%>
												</td>
		<% 										}	
											}%>
											</TR>
										</tbody>
									</table>
							<!-- </div> -->	
							</td>
		<%								}else{%>
							<tr><td colspan="13"> <!--No Match found--></td></tr>
		<%								}
						} %>
						</tr>
						<input type="hidden" name="dispatch" id "dispatch" />
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					</table>
				</form>
			</div>	
		</div>		
	</body>