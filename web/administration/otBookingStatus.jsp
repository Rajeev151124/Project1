<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.OtRequestDetailsTbl" %>      
<% Utility util = Utility.getInstance(); %>
<%	SimpleDateFormat sdfDate122=	new SimpleDateFormat("HH:mm");
	SimpleDateFormat sdfDate=	new SimpleDateFormat("HH:mm");
	ArrayList requestList=new ArrayList();
	if(request.getAttribute("searchList")!=null) {
		 requestList =(ArrayList)request.getAttribute("searchList");
	}%>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.OtRequestDetailsTbl" scope="page" />	
	<head>
		<link href="css/aw.css" rel="stylesheet">
		<script src="js/aw.js" type="text/javascript"></script>
		<script>

			$(function() {
				$('#fromDate').datepicker({ 
					dateFormat: 'dd/mm/yy',
					constrainInput: true						
				});
				$('#toDate').datepicker({ 
					dateFormat: 'dd/mm/yy',
					constrainInput: true						
				});
			});
			
			function test() {
				var dept=document.getElementById("requestedDepartment").value;
				var dept1=document.getElementById("department").value;
				var restype=document.getElementById("bookingType").value;
				var res=document.getElementById("surgeonName").value;
				var aarea=document.getElementById("activityArea").value;
				var fromDate=document.getElementById("fromDate").value;
				var fromtime=document.getElementById("fromTime").value;
				var totime=document.getElementById("toTime").value;  
				if(dept=="") {
					alert("Please Select Department:");
					document.getElementById("department").focus();
					return false;
				}
				else
				if(restype=="")
				{
					alert("please Select resourceType:");
					document.getElementById("resourceType").focus();
					return false;
				}
				else
				if(res=="")
				{
					alert("please Select Resource:");
					document.getElementById("resource").focus();
					return false;
				}
				else
				if(rtype=="")
				{
					alert("please Select Roomtype:");
					document.getElementById("roomtype").focus();
					return false;
				}
				else
				if(aarea=="")
				{
					alert("please Select ActivityArea:");
					document.getElementById("activityArea").focus();
					return false;
				}		
				else
				if(fromDate==""){
					alert("Enter from date");			
					document.getElementById("fromDate").focus();
					return false;
				}
				else
				{
					var cDate = new Date();
					var fDate = new Date();
					var dateArr = fromDate.split("/");
					fDate.setFullYear(dateArr[2],dateArr[1]-1,dateArr[0]);
					if(fDate.getTime() < cDate.getTime())
					{
						alert("From date should not be a past date");
						document.createRoaster.fromDate.value = "";
						document.createRoaster.fromDate.focus();
						return false;
					}		
				}
				if(fromtime=="")
				{
				alert("Please provide from Time");
				document.getElementById("fromTime").focus();
				return false;
				}				
				else
				if(totime=="")
				{
				alert("please provide to Time");
				document.getElementById("toTime").focus();
				return false;
				}		
				else							
				return true;
			} 
			
			function set(target) { 		
			  document.searchBookingStatus.dispatch.value=target;
			}
			
			var flag="";	
			var id = "";
			var pID = ""; var epID = "";
			var sID = "";
			var status = "";
			
			function checkServiceRendered(theURL,winName,features){
				var srID = document.getElementById("srID").value;
				if(srID!=""){
					window.open(theURL+'?requestID='+id,winName,features);		
				}		  
			}
			
			function sum(){
				alert("");
			}
			
			function setValue(value,value1,value3)	{	
					document.getElementById('selectedotschedulingId').value=value1;
				  id = value; 
				  epID = value3;
			<%	 if(requestList.size()>0 && requestList!=null){
					Iterator it1 = requestList.iterator();
					while(it1.hasNext()){
						OtRequestDetailsTbl addVO = (OtRequestDetailsTbl)it1.next();		%>	 
						var rID = '<%=addVO.getOtRequestId()%>'; 	
						if(id==rID){
							pID = '<%=addVO.getPatientDetailsTbl().getPatientId()%>';
							sID = '<%=addVO.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';
							status = '<%=addVO.getStatus()%>';	  
						}	
			<%		}
				}	%>	
				if(pID!=""){
					getEpisodeIdFromPatientId(pID,sID,'heID','episode');
				}
				if(status=="Cancel")
					document.getElementById("cancel").disabled = true;
				else
					document.getElementById("cancel").disabled = false;	
			} 
			
			function cancelBook(){	  
				  if(id=="") {
					jQuery.blockUI( {
						theme:     true,
						title:    'OT Scheduling/Booking',
						message:  'Select one OT Request ID to cancel request',
						timeout:   2000
					});
					//alert("Select one OT Request ID to cancel request");
					return false;
				  } else {
					 var st=confirm("Do you want to Cancel this booking");
					 if(st) {
						document.searchBookingStatus.selectedotrequestId.value = id;
						document.searchBookingStatus.dispatch.value='deleteBooking';		
						return true;
					 }
					 else {
						return false;
					 }	  
				  }
			}
			
			function MM_openBrWindow1(theURL,winName,features) {
				if(id == "") {
					jQuery.blockUI( {
						theme:     true,
						title:    'OT Scheduling/Booking',
						message:  'Select one OT Request ID to show schedule details',
						timeout:   2000
					});
					//alert("Select one OT Request ID to show schedule details");alert("Select one OT Request ID to show schedule details");
				}else {
					//alert("epID--"+epID);
					if(pID!="" && epID!="") {					
						targetWin = window.open(theURL+'?dispatch=showOTSchedule&requestID='+id,winName,features);
						targetWin.focus();
					}else{
						jQuery.blockUI( {
							theme:     true,
							title:    'OT Scheduling/Booking',
							message:  'Please Create IP Encounter To Book OT Scheduling',
							timeout:   2000
						});
					}			 	
				}	
			}
			function MM_openBrWindowForBookedDisplay(theURL,winName,features) {
				if(id == "") {
					jQuery.blockUI( {
						theme:     true,
						title:    'OT Scheduling/Booking',
						message:  'Select one OT Scheduling ID to show schedule details',
						timeout:   2000
					});
					//alert("Select one OT Scheduling ID to show schedule details");
				}else {
					if(pID!="") {
						var schId=document.getElementById('selectedotschedulingId').value;
						targetWin = window.open(theURL+'?dispatch=showOTScheduleDetails&scheduleId='+schId,winName,features);
						targetWin.focus();
					}			 	
				}	
			}
			function MM_openBrWindow(theURL,winName,features) { 
				if(id=="")
					jQuery.blockUI( {
						theme:     true,
						title:    'OT Scheduling/Booking',
						message:  'Select one OT Request ID to display details',
						timeout:   2000
					});
					//alert("Select one OT Request ID to display details");
				else{
					targetWin = window.open(theURL+'?dispatch=dispalyOTSchedule&check123='+id,winName,features);
					targetWin.focus();
				}
			}
			
			function MM_openBrWindowPatient(theURL,winName,features) {
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			} 
			
			function GetValueFromChild(patId,patName,epiId) {
				document.getElementById("patientId").value 	= 	patId;
				document.getElementById("heID").value 		= 	epiId;
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL		=	""+pageURL+"?criteria="+criteria;
				var left 		= 	(screen.width/2)-(w/2)+85;
				var top 		= 	(screen.height/2)-(h/2)-32;
				var targetWin 	= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
			$(document).ready(function (){
				$("#searchBookingStatus").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("Message")!=null){
					String msg=(String)request.getAttribute("Message");%>
					jQuery.blockUI( {
						theme:     true,
						title:    'OT Scheduling/Booking',
						message:  '<%=msg%>',
						timeout:   2000,
						//Added By Ashok to clear patientId if no exits
						onUnblock: function() {
						// Clear the patientId field after message disappears
						$('#patientId').val('');
            }
					});
			<%	}	%>
			});
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientsForOT",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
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
			
			function resetServiceValues(){
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
			}
			
		</script>
	</HEAD>
	<%if(request.getAttribute("searchVO")!=null) {
				form1 =(OtRequestDetailsTbl)request.getAttribute("searchVO");
			} %>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div id="titletxt">
					<h3>OT Scheduling/Booking</h3>    
				</div>
				<FORM name="searchBookingStatus" id="searchBookingStatus" action="bookingStatus.do" method="post">
					<TABLE width="100%">
						<TR >
							<TD align=right width="19%">Patient ID</TD>
							<TD ><input type="text" id="patientId" name="patientId" value="<%if(form1.getPatientDetailsTbl() != null) {%><%=form1.getPatientDetailsTbl().getPatientId()%><%}%>" maxlength="14" />
								<!--<a href="javascript:PopupCenter('patientSFS.jsp','111',835,650,'search'); ">
									<img border="0" src="images/icon_sfs.gif" class="icon">
								</a>-->
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
								<table name="hiddentable" id="hiddentable">
									<input type="hidden" name="heID" id="heID" /> 
									<input type="hidden" name="hepisodeID" id="hepisodeID" /> 
									<input type="hidden" name="srID" id="srID"/> 
									<input type="button" name="dummy"  value="Dummy" id="dummy" onClick="sum()" style="display:none"  />
								</table>
							</td>
							<td align=left width="10%">OT Request ID</td>
							<td><input type="text" id="otrequestId" name="otrequestId" value="<%if(form1.getOtRequestId() != null) {%><%=form1.getOtRequestId()%><% } %>" maxlength="14" />
								<input type="hidden" name="selectedotrequestId" id="selectedotrequestId"/>
								<input type="hidden" name="selectedotschedulingId" id="selectedotschedulingId"/></td>
						</tr>	
						<TR >
							<TD width="19%" align=right>Requested Speciality</TD>
							<TD><SELECT id="requestedDepartment" name="requestedDepartment">
							 <OPTION value="">Select</OPTION>      
							<%Integer deptId = 0;
							 if(form1.getMasterDepartmentTblByDepartmentId() != null) {
								deptId  = form1.getMasterDepartmentTblByDepartmentId().getDeptId();
							 }
							 try {
							 Hashtable ht= util.getDepartmentListByCondition();
							 ArrayList listOfIds =(ArrayList)ht.get("Ids");
							 Integer id = 0; String desc = "";
							 for(int i=0;i<listOfIds.size();i++){
								id   = Integer.parseInt(listOfIds.get(i).toString());
								desc = ht.get(id).toString();
								if(id.equals(deptId)){ %>
								   <option value="<%=id%>" selected><%=desc%></option>
							<%	}else{	%>
								   <option value="<%=id%>"><%=desc%></option>		
							<% }} }catch(Exception ex){ex.printStackTrace();}%>
							</select>
							</label></TD>
							<TD align=left>OT Room</TD>
							<TD width="20%" ><select id="activityArea" name="activityArea">
							  <OPTION value="">Select</OPTION>
							 <%Integer roomId  = 0;
							  if(form1.getMasterActivityAreaTbl() != null) {
									roomId = form1.getMasterActivityAreaTbl().getActivityAreaId();
							  } 
							  try {
								Hashtable ht= util.getActivityAreaListForOT();
								ArrayList listOfIds =(ArrayList)ht.get("Ids");
								Integer id=0; String desc="";
								for(int i=0;i<listOfIds.size();i++){
									id = Integer.parseInt(listOfIds.get(i).toString());
									desc = ht.get(id).toString();
									if(id.equals(roomId)) {	  %>
										<option value="<%=id%>" selected><%=desc%></option>
								<%	}else{	%>	
										<option value="<%=id%>" ><%=desc%></option>
							<% 		}	
								}
							 }catch(Exception ex){ex.printStackTrace();}%>	        
							</select> </TD>
						</TR>
						<TR >
							<TD align=right>Date [From - To ]</TD>
							<TD width="37%"><input type="text" class="input_field_medium validate[custom[custdate],maxSize[10]]" id="fromDate" maxlength="10" name="fromDate" value=""/>	 	  
							  <input type="text" class="input_field_medium validate[custom[custdate],future[#fromDate]maxSize[10]]" id="toDate" maxlength="10" name="toDate" value=""/> &nbsp;
							</TD>
							<TD colspan="2" align=left>&nbsp;</TD>
						</TR> 	  
						<tr >
							<td align=right >Status</td>
							<td>
							<%	String pcheck="",bcheck="",ccheck="";
								if(form1.getStatus() != null) {
									if(form1.getStatus().equals("") || form1.getStatus().equalsIgnoreCase("Pending")){
										pcheck = "checked";
									}else{
										if(form1.getStatus().equalsIgnoreCase("Booked")){
											bcheck = "checked";
										}else if(form1.getStatus().equalsIgnoreCase("Cancel")){
											ccheck = "checked";
										}		
									}
								}else {
									pcheck = "checked";
								} %>				
								<input type="radio" name="status" value="Pending" <%=pcheck%>  >Pending&nbsp;&nbsp;
								<input type="radio" name="status" value="Booked" <%=bcheck%>  >Booked/Confirmed&nbsp;&nbsp;
								<input type="radio" name="status" value="Cancel" <%=ccheck%>  >Cancel&nbsp;&nbsp;			</td>
								<TD colspan="2" align=left>	</TD>
						</tr>
						<TH class=tblFooters align=right colSpan="4">
								<input type="submit" onClick="set('search')" value="Search"/>
							  <input type="submit" value="Reset" onClick="set('reset')"/>
						</TH>
					</TABLE>
					<script id="xmlDataIsland" type="xml/data">
						<companies>
	<%						if(requestList!=null && requestList.size()>0){
								Iterator it1 = requestList.iterator();
								while(it1.hasNext()){
									OtRequestDetailsTbl addVO = (OtRequestDetailsTbl)it1.next();		
									String opDate="";
									String schedulingId="";
									String time="";
									String age="";
									String diagnosis="";
									String episodeId="";
									String gender="";
									String surgeonName="";
									String anesthetistName="";
									
									if(addVO.getOperationDate()!=null){
										opDate=util.convertDateFormat(addVO.getOperationDate());
									}
									if(addVO.getOtSchedulingId()!=null){
										schedulingId=addVO.getOtSchedulingId();
									}if(addVO.getStartTime()!=null && addVO.getEndTime()!=null){
										Date reqTime1 = sdfDate.parse(addVO.getStartTime());
										Date estTime1 = sdfDate.parse(addVO.getEndTime());
										time=sdfDate.format(reqTime1)+"-"+sdfDate.format(estTime1);
									}
									SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	
									if(addVO.getPatientDetailsTbl().getDob()!=null){
										age	=	util.convertDatetoAge(sdfDate2.format(addVO.getPatientDetailsTbl().getDob()));
									}if(addVO.getDiagnosis()!=null){
										diagnosis=addVO.getDiagnosis();
									}if(addVO.getPatientDetailsTbl().getPatientId()!=null){
									
										episodeId=util.getEpisodeId1(addVO.getPatientDetailsTbl().getPatientId());
										if(episodeId==null){
											episodeId="";
										}
									}else{
										episodeId="";
									}
									if(addVO.getPatientDetailsTbl()!=null && addVO.getPatientDetailsTbl().getMasterGenderTbl()!=null && addVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
										gender=addVO.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
									}
									if(addVO.getScheduledSurgeon()!=null && !addVO.getScheduledSurgeon().equals("")){
										surgeonName	=	addVO.getScheduledSurgeon();
									}else{
										surgeonName	=	util.getDoctorFullName(addVO.getEmpDetailsTbl());
									}
									if(addVO.getScheduledAnesthetist()!=null && !addVO.getScheduledAnesthetist().equals("")){
										anesthetistName	=	addVO.getScheduledAnesthetist();
									}else if(addVO.getEmpDetailsTblByAnesthesiologistId()!=null){
										anesthetistName	=	util.getDoctorFullName(addVO.getEmpDetailsTblByAnesthesiologistId());
									}	
									Date reqTime = sdfDate122.parse(addVO.getReqTime());
									Date estTime = sdfDate122.parse(addVO.getEstimatedTime());	
									%>
									<company>
										<OTRequestID><%=addVO.getOtRequestId()%></OTRequestID>
										<PatientID><%=addVO.getPatientDetailsTbl().getPatientId()%></PatientID>
										<PatientName><%=addVO.getPatientDetailsTbl().getFirstName()%></PatientName>
										<EncounterID><%=episodeId%></EncounterID>
										<Age><%=age%></Age>
										<Gender><%=gender%></Gender>
										<Diagnosis><![CDATA[<%=diagnosis%>]]></Diagnosis>
										<Procedures><![CDATA[<%=addVO.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>]]></Procedures>
										<Surgeon><%=surgeonName%></Surgeon>
										<Anesthesiologist><%=anesthetistName%></Anesthesiologist>
										<EstimatedTime><%=sdfDate122.format(reqTime)+"-"+sdfDate122.format(estTime)%></EstimatedTime>
										<RequestDate><%=util.convertDateFormat(addVO.getReqDate())%></RequestDate>
										<OTSchedulingID><%=schedulingId%></OTSchedulingID>
										<ScheduleDate><%=opDate%></ScheduleDate>
										<Slot><%=time%></Slot>
									</company>
	<%							}
							}	%>
						</companies>
					</script>
					<script type="text/javascript">
						//	create ActiveWidgets data model - XML-based table
						var table = new AW.XML.Table;
						//  get reference to the xml data island node
						var xmlNode = document.getElementById("xmlDataIsland");
						// extract xml string
						var xmlString = xmlNode.innerHTML;
						//	assign xml data
						table.setXML(xmlString);
						var columns =columns = ["OT Request ID", "Patient ID", "Patient Name", "Encounter ID", "Age", "Gender", "Diagnosis", "Procedure", "Surgeon", "Anesthesiologist", "Estimated Time", "Request Date","OT Scheduling ID","Schedule Date", "Slot"];
						//	define column labels
						
						//	create ActiveWidgets Grid javascript object
						var obj = new AW.UI.Grid;
						//	assign unique id for the grid element
						obj.setId("myGrid");
						obj.setStyle("width","100%");
						//	set number of columns, rows
						obj.setColumnCount(15);
						obj.setRowCount(<%=requestList.size()%>);
						//	provide column labels
						obj.setHeaderText(columns);
						//	define data formats
						var str = new AW.Formats.String;
						var num = new AW.Formats.Number;
						//	set data formats
						obj.setCellFormat([str, str, str, str, str,str,str,str,str,str,str,str,str,str,str]);
						//	provide external model as a grid data source
						obj.setCellModel(table);
						//	write grid html to the page
						document.write(obj);
						obj.onCellClicked = function(event, col, row){setValue(this.getCellText(0, row),this.getCellText(12, row),this.getCellText(3, row))};
						//0--OT Request ID
						//7--OT Scheduling ID
					</script>
					<table width="100%">
						<TH class=tblFooters align=right colSpan="4">
			 <%				String savedis="";
							try{
								if(request.getAttribute("saveDisable")!=null){
									savedis = (String)request.getAttribute("saveDisable");	 %>
									<input type="button" name="display1" value="Display OT Request Details" onClick="MM_openBrWindow('otDisplay.do','123','width=600,height=600');"/>
									<input type="submit" value="Cancel Book" onclick="return cancelBook();" name="cancel" id="cancel"/>
									<%if(pcheck.equals("checked")){%>
									<input type="button" name="display1" value="Book Schedule" onClick="MM_openBrWindow1('otShow.do','124','width=800,height=650,scrollbars=1');"/>
									<%}else{%>
									<input type="button" name="display1" value="Show Schedule Details" onClick="MM_openBrWindowForBookedDisplay('otShow.do','124','width=800,height=650,scrollbars=1');"/>
									<%}%>
			<%					}
							}catch(Exception e){e.printStackTrace();}%>
							<input type="hidden" name="dispatch" id="dispatch" />
						</TH>
					</TABLE>
				</FORM>
			</div>
		</div>
	</BODY>