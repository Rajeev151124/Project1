<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.SortedSet"%>
<%@ page import="java.util.TreeSet"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.BookBedTbl" %>
<%@ page import="com.cgsl.neura.bean.SearchBedOutputVO" %>
<%@ page import="com.cgsl.neura.bean.SearchBedInputVO" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.BookBedTbl" scope="page" />
<jsp:useBean id="searchVo" class="com.cgsl.neura.bean.SearchBedInputVO" scope="page" />
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			/*$(function() {
				$('#fromDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
				 	minDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});*/
			
			function GetValueFromChild(id,firstName,alias,gender,bloodGroup,DOB,age,mobile,city,country,state,pinCode) {				
				document.getElementById("patientID").value=id;
			}
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL="patientSFS.jsp?criteria="+criteria;
				var left = (screen.width/2)-(w/2)+85;
				var top = (screen.height/2)-(h/2)-32;
				var targetWin = window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			function MM_openBrWindow(theURL,winName,features) {
				var patientId=document.bookbed.patientID.value;		
				if(patientId!=""){
					getOPDEpisodeFromPatientID(patientId);
				}
				var fromDate=document.bookbed.fromDate.value;		
				var toDate=document.bookbed.toDate.value;
				var departmentID=document.bookbed.departmentID.value;				
				var doctorID=document.bookbed.doctorID.value;				
				var wardID=document.bookbed.wardID.value;			 
				if(document.bookbed.waitingID!=null){
					if(document.bookbed.waitingID.value==""){
						alert("Enter waiting id");
						document.bookbed.waitingID.focus();
						return false;
					}
				}
				if(fromDate==""){
					alert("Enter from date");
					document.bookbed.fromDate.focus();
					return false;
				}else{
					var cDate = new Date();
					var fDate = new Date();
					var dateArr = fromDate.split("/");
					fDate.setFullYear(dateArr[2],dateArr[1]-1,dateArr[0]);
					if(fDate.getTime() < cDate.getTime()){
						alert("From date should not be a past date");
						document.bookbed.fromDate.value = "";
						document.bookbed.fromDate.focus();
						return false;
					}		
				}
				if(toDate==""){
					alert("Enter to date");
					document.bookbed.toDate.focus();
					return false;
				}else{
					var fdate = new Date();
					var frmArr = fromDate.split("/");
					fdate.setFullYear(frmArr[2],frmArr[1]-1,frmArr[0]);
					var tDate = new Date();
					var toArr = toDate.split("/");
					tDate.setFullYear(toArr[2],toArr[1]-1,toArr[0]);
					if(tDate.getTime() < fdate.getTime()){
						alert("To date should be greater than from date");
						document.bookbed.toDate.value = "";
						document.bookbed.toDate.focus();
						return false;
					}

				}
				if(departmentID==""){
					alert("Select department");
					document.bookbed.departmentID.focus();
					return false;
				}
				if(doctorID==""){
					alert("Select doctor");
					document.bookbed.doctorID.focus();
					return false;
				}	
				if(wardID==""){
					alert("Select room type");
					document.bookbed.wardID.focus();
					return false;
				}			
				var type = document.getElementsByName("bookingType");
				var bookingTypeValue ="";
				for(var i =0 ; i< type.length ; i++){
				   if(type[i].checked){
					 bookingTypeValue = type[i].value;
				   }
				} 
				if(document.bookbed.waitingID==null){
					if(document.bookbed.bookingID==null){
						theURL = theURL +'?patientID='+ document.bookbed.patientID.value +'&fromDate=' + document.bookbed.fromDate.value +'&toDate=' + document.bookbed.toDate.value + '&departmentID=' + document.bookbed.departmentID.value + '&doctorID=' + document.bookbed.doctorID.value+ '&wardID=' + document.bookbed.wardID.value+ '&bookingType=' + bookingTypeValue;
					}else{
						theURL = theURL +'?patientID='+ document.bookbed.patientID.value +'&fromDate=' + document.bookbed.fromDate.value +'&toDate=' + document.bookbed.toDate.value + '&departmentID=' + document.bookbed.departmentID.value + '&doctorID=' + document.bookbed.doctorID.value+ '&wardID=' + document.bookbed.wardID.value+ '&bookingType=' + bookingTypeValue+ '&bookingID=' + document.bookbed.bookingID.value;
					}
				}else{
					if(document.bookbed.bookingID==null){
						theURL = theURL +'?patientID='+ document.bookbed.patientID.value +'&fromDate=' + document.bookbed.fromDate.value +'&toDate=' + document.bookbed.toDate.value + '&departmentID=' + document.bookbed.departmentID.value + '&doctorID=' + document.bookbed.doctorID.value+ '&wardID=' + document.bookbed.wardID.value+ '&bookingType=' + bookingTypeValue+ '&waitingID=' + document.bookbed.waitingID.value;
					}else{
						theURL = theURL +'?patientID='+ document.bookbed.patientID.value +'&fromDate=' + document.bookbed.fromDate.value +'&toDate=' + document.bookbed.toDate.value + '&departmentID=' + document.bookbed.departmentID.value + '&doctorID=' + document.bookbed.doctorID.value+ '&wardID=' + document.bookbed.wardID.value+ '&bookingType=' + bookingTypeValue+ '&waitingID=' + document.bookbed.waitingID.value+ '&bookingID=' + document.bookbed.bookingID.value;
					}
				}
				window.open(theURL,winName,features);
			}
			function set(target){
				document.bookbed.dispatch.value=target;
			}
			function fetchBIDDetails(target){
				var bookingID = document.bookbed.bookingID.value;
				if(bookingID==""){
					alert("Enter booking id");
					document.bookbed.bookingID.focus();
					return false;
				}			
				document.bookbed.dispatch.value=target;
				return true;
			}
			function fetchWIDDetails(target){
				var waitingID = document.bookbed.waitingID.value;
				if(waitingID==""){
					alert("Enter waiting id");
					document.bookbed.waitingID.focus();
					return false;
				}			
				document.bookbed.dispatch.value=target;
				return true;
			}	
			function searchBookBed(val){
				<%if(request.getAttribute("list")!=null){%>
					document.getElementById('bedTable').style.display='none';
				<%}%>
				if(val=='NewBooking'){
					document.getElementById('bookId').style.display='none';
					document.getElementById('waitId').style.display='none';
					document.getElementById('pbutton').style.display='table-row';
				}else if(val=='FromWaitingList'){
					document.getElementById('bookId').style.display='none';
					document.getElementById('pbutton').style.display='none';
					document.getElementById('waitId').style.display='table-row';
				}else if(val=='Rescheduling'){
					document.getElementById('bookId').style.display='table-row';
					document.getElementById('waitId').style.display='none';
					document.getElementById('pbutton').style.display='none';
				}
				document.getElementById('bookingID').value="";
				document.getElementById('waitingID').value="";
				document.getElementById('patientID').value="";
				document.getElementById('fromDate').value="";
				document.getElementById('toDate').value="";
				document.getElementById('departmentID').value="";
				document.getElementById('doctorID').value="";
				document.getElementById('wardID').value="";
				
			}
			function displayBookingStatus(bookingStatus,ID){
				if(bookingStatus=="SB"){
					alert("Successfully booked Booking ID "+ID);
				}else if(bookingStatus=="BF"){
					alert("Booking failed");
				}else if(bookingStatus=="WS"){
					alert("Waiting ID generated "+ID);
				}else if(bookingStatus=="WF"){
					alert("Waiting failed");
				}else if(bookingStatus=="BAE"){
					alert("For this patient bed is already booked in this range");
				}else if(bookingStatus=="WAE"){
					alert("For this patient Waiting ID is already generated in this range");
				}
				self.close();
			}	
			//from show ward transfer
			
			function MM_openBrWindow(theURL,winName,features) {
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}	
			function bookingvalidations(target){
				//var input = $("form [input:radio]:checked").parent().hasClass('availabledates');			
				var input = $( "form input:checked").parent().hasClass('availabledates');
				//console.log(input);
				if(!input){
					jQuery.blockUI({ 
							theme:     true, 
							title:    'BED BOOKING', 
							message:  'Select at least One day', 
							timeout:   3000 
						});
					return false;
				}		
				$('.patId span').remove();
				$('.patId').append("<span class='mandatory'>*</span>");
				$('#patientID').addClass("validate[required]");	
				return true;
			}
			function waitingValidation(){
				var pID = document.bookbed.patientID.value;
				var  priorityID= document.bookbed.priorityID.value;
				if(pID == 0 || pID==""|| pID=="null"){
					alert("Enter patient id");
					return false;
				}		
				if(priorityID==""){
					alert("Select Priority");
					document.bookbed.priorityID.focus();
					return false;
				}
				document.bookbed.dispatch.value=target;
			}
			$(document).ready(function (){
				$("#bookbed").validationEngine(); 
				<% 	if(request.getAttribute("status")!=null){
						String status=(String)request.getAttribute("status");%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'BED BOOKING', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			<%		}
						
				  if(request.getAttribute("blist")!=null){
					ArrayList blist = (ArrayList)request.getAttribute("blist");
					if(blist.size()==0){%>
						alert("No results found");
			<%		}else{%>
						document.getElementById("patientID").disabled = false;
						document.getElementById("pbutton").disabled = false;
						document.getElementById("fromDate").disabled = false;
						document.getElementById("toDate").disabled = false;
						document.getElementById("departmentID").disabled = false;
						document.getElementById("doctorID").disabled = false;
						document.getElementById("wardID").disabled = false;
			<%		}
				}
				if(request.getAttribute("wlist")!=null){
					ArrayList wlist = (ArrayList)request.getAttribute("wlist");
					if(wlist.size()==0){%>
						alert("No results found");
			<%		}else{%>
						document.getElementById("patientID").disabled = false;
						document.getElementById("pbutton").disabled = false;
						document.getElementById("fromDate").disabled = false;
						document.getElementById("toDate").disabled = false;
						document.getElementById("departmentID").disabled = false;
						document.getElementById("doctorID").disabled = false;
						document.getElementById("wardID").disabled = false;	
			<%		}
				}
				ArrayList list = new ArrayList();
				SearchBedOutputVO vo=new SearchBedOutputVO();
				ArrayList setBedName = new ArrayList();
				SortedSet setBedID = new TreeSet();
				SortedSet setDate = new TreeSet(); 
				if(request.getAttribute("list")!=null){
					list=(ArrayList)request.getAttribute("list");
					
					session.setAttribute("resultslist",list);
					for(int i=list.size()-1;i>=0;i--){
						vo=(SearchBedOutputVO)list.get(i);
						String bed1ID	=	"";
						if(Integer.parseInt(vo.getBedID()) <= 9) {
							bed1ID		=	"0"+vo.getBedID();
						} else {
							bed1ID		=	vo.getBedID();
						}
							setBedID.add(bed1ID);
							setDate.add(vo.getDate());							
						}
						Iterator itBedID = setBedID.iterator();
						while(itBedID.hasNext()){
							String bID = (String)itBedID.next();
							setBedName.add(util.getBedDescFromID(Integer.parseInt(bID)));
						}
						request.setAttribute("listOfDates",setDate);
				}
				String bookingType = "";   
				if(request.getAttribute("bookingType")!=null){
					bookingType = (String)request.getAttribute("bookingType");
				}
				String patID = "";   
				if(request.getAttribute("patientID")!=null){
					patID = (String)request.getAttribute("patientID");
				}
				%>
				loadValues();
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			});
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			function loadValues(){
				<%if(request.getAttribute("searchBean")!=null){
						searchVo=(SearchBedInputVO)request.getAttribute("searchBean");
						if(searchVo.getBookingType()!=null){
							if(searchVo.getBookingType().equals("NewBooking")){%>
								document.getElementById('NewBooking').checked=true;
								document.getElementById('pbutton').disabled = false;
				<%			}else if(searchVo.getBookingType().equals("FromWaitingList")){%>
								document.getElementById('FromWaitingList').checked=true;
								document.getElementById('waitId').style.display='table-row';								
								$('#pbutton').hide();
				<%			}else if(searchVo.getBookingType().equals("Rescheduling")){%>
								document.getElementById('Rescheduling').checked=true;
								$('#pbutton').hide();
								document.getElementById('bookId').style.display='table-row';
				<%			}
						}	%>
						$("select[name='departmentID'] option[value='<%=searchVo.getDepartmentID()%>']").attr("selected", true);
						$("select[name='doctorID'] option[value='<%=searchVo.getDoctorID()%>']").attr("selected", true);
						$("select[name='wardID'] option[value='<%=searchVo.getWardID()%>']").attr("selected", true);
				<%	}%>
			}
			function check(){
				alert(<%=list.size()%>);
			}
			function searchBooking(){
				var op =$('input:radio[name=bookingType]:checked').val();
				$('#priorityID').removeClass("validate[required]");
				$('#patientID').removeClass("validate[required]");
				$('#waitingID').removeClass("validate[required]");
				$('#bookingID').removeClass("validate[required]");
				$('.patId span').remove();
				$('.bookId span').remove();
				$('.waitId span').remove();
					
			}
			function fetchDetails(){
				$('#fromDate').removeClass("validate[required,custom[custdate],future[now],past[#toDate],maxSize[10]] text-input datepicker");
				$('#toDate').removeClass("validate[required,custom[custdate],future[now],maxSize[10]] text-input datepicker");
				$('#departmentID').removeClass("validate[required]");
				$('#doctorID').removeClass("validate[required]");
				$('#wardID').removeClass("validate[required]");					
			}
			function generateWaiting(){
				var op =$('input:radio[name=bookingType]:checked').val();
				$('#priorityID').addClass("validate[required]");			
				$('.patId span').remove();
				$('.patId').append("<span class='mandatory'>*</span>");
				$('#patientID').addClass("validate[required]");				
				if(op =="Rescheduling"){					
					$('#bookingID').addClass("validate[required]");
					$('.bookId span').remove();
					$('.bookId').append("<span class='mandatory'>*</span>");
				}else if(op == "FromWaitingList"){
					$('#waitingID').addClass("validate[required]");
					$('.waitId span').remove();
					$('.waitId').append("<span class='mandatory'>*</span>");
				}else{
				
				}
			}
			
			function resetValidations() {
				/*$('#fromDate').removeClass("validate[required,custom[custdate],future[now],past[#toDate]]");
				$('#toDate').removeClass("validate[required,custom[custdate],future[now]]");
				$('#departmentID').removeClass('validate[required]');
				$('#doctorID').removeClass('validate[required]');
				$('#wardID').removeClass('validate[required]');*/
				$('#bookbed')[0].submit();
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Bed Booking</h3>    
            </div>
			<FORM name="bookbed"  id="bookbed" method="post" action="bookBedAction.do">
				<table width="100%" border="0">
					<tr>
						<td> 
							<TABLE width="100%">
								<TBODY>									 
									<TR >
										<TD width="43%" align=right >Booking Type <span class="mandatory">*</span></TD>
										<TD width="57%" >
											<input name="bookingType" type="radio" id="NewBooking" value="NewBooking" checked="true" onclick="searchBookBed(this.value)"/>	New Booking
											<input type="radio" name="bookingType" id="FromWaitingList" value="FromWaitingList" onclick="searchBookBed(this.value)"/>From Waiting List 
											<input type="radio" name="bookingType" id="Rescheduling" value="Rescheduling" onclick="searchBookBed(this.value)"/>Rescheduling 
										</TD>
									</TR>  
									<TR id="bookId" style="display:none">
										<TD align="right" class="bookId">Booking ID<span class="mandatory">*</span></TD>
										<%	String bookingID = "";
												if(searchVo.getBookingID()!=null){
													bookingID  = searchVo.getBookingID();
												}%>
										<TD ><input type="text" class="input_field_medium validate[required]" id="bookingID" value="<%=bookingID%>" size="15" maxlength="15"  name="bookingID" /> 
										&nbsp;<input type="submit" value="Fetch Details" onclick="fetchDetails();return fetchBIDDetails('fetchBIDDetails');"/> </TD>
									</TR>
									<TR id="waitId" style="display:none">
										<TD width="43%" align="right" class="waitId">Waiting ID<span class="mandatory">*</span></TD>
										<%	String waitingID = "";
											if(searchVo.getWaitingID()!=null){
												waitingID =searchVo.getWaitingID();
											}%>
										<TD ><input type="text" class="input_field_medium validate[required]" id="waitingID" size="15" value="<%=waitingID%>" maxlength="15"  name="waitingID"/> 
											&nbsp;<input type="submit" value="Fetch Details" onclick="fetchDetails();return fetchWIDDetails('fetchWIDDetails');"/></TD>
									</TR>   
									<TR id="patId">
										<TD width="43%" align=right class="patId">Patient ID</TD>
										<%	String patientID = "";
											if(searchVo.getPatientID()!=null){
												patientID = searchVo.getPatientID();
											}%>
										<TD ><input type="text" class="input_field_medium" id="patientID" size="15" name="patientID" value="<%=patientID%>" maxlength="15" readonly="readonly" />
										&nbsp;<input name="pbutton" id="pbutton" type="button" onclick="PopupCenter('patientSFS.jsp','111',835,650,'search');"  value="..." /></TD>
									</TR>  
									<TR ><%
										
										java.text.SimpleDateFormat sdf1 = new java.text.SimpleDateFormat("dd/MM/yyyy");
										String date=sdf1.format(new Date());										
									%>
										<TD width="43%" align=right> Date [From - To]<span class="mandatory">*</span></TD>
										<TD ><input type="text" readOnly class="input_field_small validate[required,custom[custdate],future[now],past[#toDate],maxSize[10]] text-input datepicker" id="fromDate" name="fromDate" value="<%=searchVo.getFromDate()%>" maxlength="10" />
											<input type="text" readOnly class="input_field_small validate[required,custom[custdate],future[now],maxSize[10]] text-input datepicker" id="toDate" name="toDate" value="<%=searchVo.getToDate()%>" maxlength="10" /> &nbsp;
										</TD>
									</TR>
									<TR >
										<TD align=right>Department <span class="mandatory">*</span></TD>
											<TD ><SELECT id="departmentID" name="departmentID" onchange="getDoctorsByDepartment(this.value,'doctorID');" class="input_field_mdropdown validate[required]">
												<OPTION value="">Select...</OPTION>
												<% try{
														Hashtable ht= util.getDepartmentForBedList();
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";
														int deptID = 0;
														if(searchVo.getDepartmentID()!=null){
															deptID = Integer.parseInt(searchVo.getDepartmentID());
														}
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if(deptID==id){ %>
																	<option value="<%=id%>" selected> <%=desc%></option>
							 <% 								}else{%>		
																	<option value="<%=id%>" > <%=desc%></option>
							 <%									}
															} 
														}
													}catch(Exception ex){ex.printStackTrace();}%>
					   
												</SELECT> 
											</TD>
									</TR>
									<TR >
										<TD align=right>Doctor <span class="mandatory">*</span></TD>
										<TD ><SELECT id="doctorID" name="doctorID" onchange="getWardsByDeptEmp(document.bookbed.departmentID.value,this.value,'wardID')" class="input_field_mdropdown validate[required]">
												<OPTION value="">Select...</OPTION>
												<% 	try{
														int deptID = 0;
														if(searchVo.getDepartmentID()!=null){
															deptID = Integer.parseInt(searchVo.getDepartmentID());
														}
														Hashtable ht= util.getEmpListByDept(deptID);
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";
														long doctorId = 0;
														if(searchVo.getDoctorID()!=0){
															doctorId=searchVo.getDoctorID();
														}
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if(doctorId==id){ %>
																	<option value="<%=id%>" selected> <%=desc%></option>
							 <% 								}else{%>
																	<option value="<%=id%>" > <%=desc%></option>
							 <%									}
															}
														}
													}catch(Exception ex){ex.printStackTrace();}%>
											</SELECT> 
										</TD>
									</TR>
									<TR >
										<TD align=right>Room Type <span class="mandatory">*</span></TD>
										<TD ><SELECT id="wardID" name="wardID" class="input_field_mdropdown validate[required]">
												<OPTION value="">Select...</OPTION>
							<% 						try{
														long doctorId = 0;
														if(searchVo.getDoctorID()!=0){
															doctorId=searchVo.getDoctorID();
														}
														int deptID = 0;
														if(searchVo.getDepartmentID()!=null){
															deptID = Integer.parseInt(searchVo.getDepartmentID());
														}
														Hashtable ht= util.getWardListByDeptandEmployee(deptID,doctorId);
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";
														int wardID =0;
														if(searchVo.getWardID()!=null){
															wardID=Integer.parseInt(searchVo.getWardID());
															
														}
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if(wardID==id){ %>
																	<option value="<%=id%>" selected> <%=desc%></option>
														 <% 	}else{ %>
																	<option value="<%=id%>" > <%=desc%></option>
														 <%		}
															} 
														}
													}catch(Exception ex){ex.printStackTrace();}%>    
											</SELECT> 
										</TD>
									</TR>
									<TR>
										<TH  align=right colSpan=5>
											<table name="refreshtable" id="refreshtable">
												
											</table>	
											<input type="submit"  name="search" id="search" value="Search" onclick="set('search'); searchBooking();"/>  	 
											<input name="reset" type="Submit" value="Reset" id="reset" onclick="set('reset');resetValidations();"/>
										</TH>
									</TR>
								</TBODY>
							</TABLE>
							
							
							
							<%if(list.size()>0){
							int ii=0;%>
							<div id="details" style="width:100%; height:280px; overflow:scroll; border:0px solid">
							<table border="0" cellpadding="1" cellspacing="1" id="bedTable">
								<tr>
									<td  align="center"></td>      
							<% 		Iterator itBedName00 = setBedName.iterator();
									while (itBedName00.hasNext()) {
										String bedname00 = (String) itBedName00.next();%>
										<td  align="center"><strong><%=bedname00%></strong></td>
							 <% 	} %>
								</tr>
							<% 		Iterator itTempDate = setDate.iterator();
									while (itTempDate.hasNext()) { 
										String DATE_FORMAT = "dd/MM/yyyy";
										java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);
										Date sDDate = (Date)itTempDate.next();				
										String sDate=sdf.format(sDDate);%>
								<tr>
									<td  align="center"><strong><%=sDate%></strong></td>
								<% 		Iterator itBedTempID = setBedID.iterator();
										while (itBedTempID.hasNext()) { 
											String bd = (String)itBedTempID.next();
											for(int i=0;i<list.size();i++){
												SearchBedOutputVO vooo	=	(SearchBedOutputVO)list.get(i);
												String bed2ID	= 	vooo.getBedID();
												if(Integer.parseInt(vooo.getBedID()) <= 9) {
													bed2ID		=	"0"+vooo.getBedID();
												} else {
													bed2ID		=	vooo.getBedID();
												}
												if(sDDate==vooo.getDate() && bd.equals(bed2ID)) { 
													String myStatus = vooo.getBedStatus();
													String pid = vooo.getPatientID();													
													String diff = "";
													String myClass = "";
													String checked="";
													String disabled="";
													if(myStatus!=null){
														if(myStatus.equalsIgnoreCase("B")){
															if(bookingType.equalsIgnoreCase("Rescheduling")){
																if(pid.equalsIgnoreCase(patID)){
																	myClass = "bookeddates";
																	checked = "checked";
																	disabled = "disabled";
																}else{
																	myClass = "bookeddates";
																	checked = "checked";
																	disabled = "disabled";										
																}
															}else{
																myClass = "bookeddates";
																checked = "checked";
																disabled = "disabled";
															}
														}else if(myStatus.equalsIgnoreCase("A")){
															myClass = "availabledates";
														}else if(myStatus.equalsIgnoreCase("M")){
															myClass = "maintenancedates";
															checked = "checked";
															disabled = "disabled";
														}else if(myStatus.equalsIgnoreCase("O")){
															myClass = "bookeddates";
															checked = "checked";
															disabled = "disabled";
														}else if(myStatus.equalsIgnoreCase("W")){
															myClass = "waitdates";
														}else{
															myClass = "availabledates";
														}
														
													}else{
														myClass = "availabledates";
													} %>
									<td  align="center" class="<%=myClass%>">
								<%					if(myClass.equalsIgnoreCase("bookeddates")){ %>
													<input type="button" value="I" name="" id="" onclick="MM_openBrWindow('patientbeddetails.do?bedID=<%=bd%>&patientID=<%=pid%>','124','width=250,height=350,scrollbars=Yes')"/>
								<%					} %>
													<input name='<%="cb"+ii%>' id='<%="cb"+ii%>' type="radio" value='<%="cbv"+ii+";"+bd+";"+sDate+";"+myStatus+";"+pid %>' <%=checked%> <%=disabled%>/>
								<%					break;
												}
											}%> 
									</td>
									<% 	} %>
								</tr>
							<% 		ii++;} 	%>
								
							</table>
							<table>
								<TR>
									<td align="right">Priority <span class="mandatory" >*</span></td>
									<td >
										<SELECT id="priorityID" name="priorityID" class="input_field_mdropdown validate[required]">
										<OPTION value="">Select...</OPTION>
							<% 				try{
												Hashtable ht= util.getPriorityList();
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												int id=0; String desc="";
												if(listOfIds!=null){
													for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString(); %>
															<option value="<%=id%>"> <%=desc%> </option>
							 <%        				} 
												}
											}catch(Exception ex){ex.printStackTrace();}%>
										</SELECT>
									</td>
								</TR>
								<TR>
									<TD align=right colSpan=4>
										<INPUT name="waiting" type="submit"  id="waiting" value="Generate Waiting" onclick="set('waiting'); generateWaiting();">
										<input type="submit"   name="bookbed" id="bookbed" value="Book Bed" onclick="set('bookbed');return bookingvalidations();"/>
										<input type="hidden" name="patdispatch"/> 
									&nbsp;</TD>
								</TR>
							</table>
							<table>
								<tr>
									<td class="bookeddates" width="20"></td>							
									<td class="">Booked</td>
								</tr>
								<tr>
									<td class="maintenancedates" width="20"></td>							
									<td class="">Maintenance</td>
								</tr>
								<tr>
									<td class="availabledates" width="20"></td>							
									<td class="">Available</td>
								</tr>
							</table>
							</div>
							<%}%>
						</td>
					</tr>
				</table>
				<input type="hidden" name="dispatch" id="dispatch"/>
				<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
			</FORM>			
	</body>