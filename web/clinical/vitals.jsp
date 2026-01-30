<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<%@ page import="com.cgsl.neura.bean.PatientVitalsTbl" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.text.DateFormat"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%
 TokenProcessor tp		=	TokenProcessor.getInstance();
    tp.saveToken(request);
%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.PatientVitalsTbl" scope="page" /> 
    <head>	
<style>
	
	 .pointerEvents{
                pointer-events:none !important;
                }
	</style>
		<script src="js/aw.js" type="text/javascript"></script>
		<script LANGUAGE="JavaScript" SRC="js/timepicker.js"></script>
		<link href="css/aw.css" rel="stylesheet">
		<script>
			/* $(function(){
				$(function() {
				  $('#date').datepicker({ 
					 	maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						
				   });
				});
			}); *///]]> 
      document.addEventListener('keydown', function(event) {
            if (event.key === 'F5') {
                event.preventDefault();
            }
            if ((event.ctrlKey && event.key === 'r') || 
                (event.ctrlKey && event.shiftKey && event.key === 'R')) {
                event.preventDefault();
            }
        });

			
		
			function refreshData(){
					document.getElementById("comments").value = "";
					document.getElementById("pulse").value = "";
					document.getElementById("spo2").value = "";
					document.getElementById("respiration").value = "";
					document.getElementById("bloodPressureSBP").value = "";
					document.getElementById("temperatureC").value = "";
					document.getElementById("bloodPressureDBP").value = "";
					document.getElementById("heartRate").value = "";
					document.getElementById("temperatureFrom").value = "";
					document.getElementById("temperatureF").value = "";
					document.getElementById("hh").value = "";
					document.getElementById("mm").value = "";
					document.getElementById("cbg").value = "";
					document.getElementById("pulseRate").value = "";
					<%  		Date 	dd1	=	new Date(System.currentTimeMillis());
						Calendar calendar1 = Calendar.getInstance();
						calendar1.setTime(dd1);
						int hours1   = 	calendar1.get(Calendar.HOUR_OF_DAY);
						int mm1		=	calendar1.get(Calendar.MINUTE);		
										%>
						document.getElementById("hh").value = "<%=hours1%>";
					document.getElementById("mm").value = "<%=mm1%>";
							}
			function loadValues() {
				//alert("Hiii");
			<%	if(request.getAttribute("nursevitallist")!=null){
					bean 									=	(PatientVitalsTbl)request.getAttribute("nursevitallist");
				}
				String userId 									= 	"";
				HttpSession session1							=	request.getSession(false); 
				if(session1.getAttribute("LoginUser")!=null)
					userId 			=	session1.getAttribute("LoginUser").toString();
				String userdesc	=	userId;  
				if(bean.getEpisodeDetailsTbl()!=null) {	%>
					$("#episodeId").val('<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>') ;	
		  <%	} 
				if(request.getAttribute("patientID12")!=null) { %>
				
					$("#patientId").val('<%=request.getAttribute("patientID12")%>') ;	
		  <%	}else if(bean.getEpisodeDetailsTbl()!=null){%>
					$("#patientId").val('<%=bean.getPatientDetailsTbl().getPatientId()%>') ;	
		 <% 	}  %> 
		 
		 
		 <%  		Date 	dd	=	new Date(System.currentTimeMillis());
						Calendar calendar = Calendar.getInstance();
						calendar.setTime(dd);
						int hours   = 	calendar.get(Calendar.HOUR_OF_DAY);
						int mm		=	calendar.get(Calendar.MINUTE);									%>
						
							<%for(int i=00 ;i<=23 ; i++){
								if(i==hours){%>
									$("#hh option[value='<%=i%>']").attr("selected",true);
								<%}
								if(i>hours){%>
									$("#hh option[value='<%=i%>']").attr("disabled",true);
							<%	}else {%>
									$("#hh option[value='<%=i%>']").attr("disabled",false);	
							<%	}
							}%>
							<%for(int j=00 ;j<=59 ; j++){
								if(j==mm){%>
									$("#mm option[value='<%=j%>']").attr("selected",true);
								<%}
								if(j>mm){%>
									$("#mm option[value='<%=j%>']").attr("disabled",true);
							<%	}else {%>
									$("#mm option[value='<%=j%>']").attr("disabled",false);	
							<%	}
							}%>
			} 	
			
			$(document).ready(function(){
				$("#insertForm").validationEngine();
				<%	if(request.getAttribute("Message") != null) {
						String status 	=	(String) request.getAttribute("Message");   	%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Nurse Vitals', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
			});
		
			function fetchValidation(){
				$("#heartRate").removeClass("validate[custom[onlyNumbers],maxSize[3]]");
				$("#pulse").removeClass("validate[custom[onlyNumbers],maxSize[3]]");
				$("#spo2").removeClass("validate[custom[onlyNumbers],maxSize[3]]");
				$("#respiration").removeClass("validate[custom[onlyNumbers],maxSize[2]]");
				$("#bloodPressureSBP").removeClass("validate[custom[onlyNumbers],maxSize[3]]");
				$("#temperatureC").removeClass("validate[custom[onlyNumbers],maxSize[3]]");
				$("#bloodPressureDBP").removeClass("validate[custom[onlyNumbers],maxSize[3]]");
			}
		
			
function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 6000);
				document.insertForm.dispatch.value=target;
			}
		
		<%	ArrayList bannerlist = null;
			if(request.getAttribute("Banner")!=null){
				String str = request.getAttribute("Banner").toString();
				javax.servlet.http.HttpSession sess = request.getSession(false);
				if(sess.getAttribute("BannerList")!=null){
					bannerlist =(ArrayList)sess.getAttribute("BannerList");
				if(str.equalsIgnoreCase("NursingAdmissionList")&& bannerlist.size()>0){ %>
			<%	}
			}} %>	

			function GetValueFromChild(myValue,myValue1,myValue2){
				document.getElementById('patientId').value=myValue;
				document.getElementById('episodeId').value=myValue2;
				document.getElementById('patientId').focus(); 
			}

			var ControlToSet;
			var theForm 		=	document.frm;
			var CalWidth		=	180;
			var StartYear 		=	"";
			var EndYear 		=	"";
			var FormatAs;
			var NN4 			=	(navigator.appName.indexOf("Netscape")>=0 && !document.getElementById)? true : false;
			var NN6 			=	(document.getElementById && navigator.appName.indexOf("Netscape")>=0 )? true: false;
			var TOP;
			var LEFT;
			if(NN4)document.captureEvents(Event.MOUSEMOuVE);
			document.onmousemove = LogPosition;
			function LogPosition(evt){
				if (NN4||NN6){
					LEFT		=	evt.screenX;
					TOP			=	evt.screenY-10;
				} else {
					LEFT		=	event.screenX;
					TOP			=	event.screenY-10;
				}
			}
			
			function ShowCalendar(CONTROL,START_YEAR,END_YEAR,FORMAT){
				ControlToSet 	=	eval(CONTROL);
				StartYear 		= START_YEAR;
				EndYear 		= END_YEAR;
				FormatAs 		= FORMAT;
				var strFeatures = "width=" + CalWidth + ",height=140" + ",left=" + LEFT + ",top=" + TOP;
				var CalWindow 	= window.open("img/HTMLCalendar.htm","Calendar", strFeatures)
				CalWindow.focus();
			} //End Function
			
			function SetDate(DATE){
				if(ControlToSet){
					ControlToSet.value = DATE; 
				}
				ControlToSet 	=	null;
				StartYear 		=	null;
				EndYear 		=	null;
				FormatAs 		=	null;
			} 
			
			function displayErrorMessage(val){
				if(val!=""){
					alert(val);
				}
			}

			function validateFetch() {
				var p=document.getElementById("patientId").value;
				if(p=="null" || p==""){
					alert("Enter Patient ID");
					document.getElementById("patientId").focus();
					return false;
				}
				return true;
			}
			
			function validateSearch() {
				var p	=	document.getElementById("patientId").value;
				var h	=	document.getElementById("heartRate").value;
				var tf	=	document.getElementById("temperatureFrom").value;
				var pu	=	document.getElementById("pulse").value;
				var tc	=	document.getElementById("temperatureC").value;
				var sp	=	document.getElementById("spo2").value;
				var rp	=	document.getElementById("respiration").value;
				var bp	=	document.getElementById("bloodPressureSBP").value;
				var bpp	=	document.getElementById("bloodPressureDBP").value;
				if(p=="" || p=="null")
				{
					alert("Enter Patient ID");
					return false;
				}
				var e=document.getElementById("episodeId").value;
				if(e=="null" || e=="")
				{
					alert("Please click FetchDetails to get Episode ID");
					return false;
				}
				if(h=="" && tf=="" && tc=="" && pu=="" && sp=="" && rp=="" && bp=="" && bpp==""){
					alert("Please enter atleast one vital field");
					return false;
				}
				
				return true;
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria+"&stage=vitals";
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
		</script>
	</head>
	<body onload="disableFields();">
		<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Vitals</h3>    
			</div>
			<form name="insertForm"  id="insertForm" action="vital.do" method="post"> 
				<%  String vitalType 		=	request.getParameter("vitaltype");
				
					if(vitalType!=null){
						vitalType = request.getAttribute("vitalType").toString();
					}
					ArrayList al1		=	new ArrayList();
					HttpSession session2=	request.getSession(false);
					if(request.getAttribute("vitallist")!=null){
					al1 				=	(ArrayList)request.getAttribute("vitallist");}
			    %>
				<script>
				
					function disableFields() {
					<% if(vitalType!=null){%>
					<%	if(vitalType.equalsIgnoreCase("maternity")) { %>
							document.getElementById("induction").style.display="none";
					<%	}	%>
					 <%  }  %>
					}
					
					function celtofarenhiet() {
						if(document.getElementById("temperatureC").value!=null && document.getElementById("temperatureC").value!=""){
							var xx	=	document.getElementById("temperatureC").value*1.8+32;
							document.getElementById("temperatureF").value=Math.round(xx, 3);
						}
					}
					
					function farenhiettocell() {
						if(document.getElementById("temperatureF").value!=null && document.getElementById("temperatureF").value!=""){
							var x=(document.getElementById("temperatureF").value-32)*5/9;
							document.getElementById("temperatureC").value=Math.round(x, 3);
						}
					}
					
				</script>	
			
				<table width="100%">
					<tbody>
						<tr>
							<td width="50%" align=right >Patient ID <span class="mandatory">*</span></td>
							<%	String pID ="";
								if(request.getParameter("patientID")!=null){
									pID = request.getParameter("patientID");
								}else{
								}  
							%>
							<td>
								<input type="text" id="patientId" size="15" name="patientId" readonly="readonly" maxlength=14/>
								<a href="javascript:PopupCenter('patientOpenSFS.jsp','111',835,650,'search'); ">
									<img border="0" src="images/icon_sfs.gif" class="icon">
								</a>&nbsp; &nbsp; &nbsp;
								<input name="fetch" type="submit" id="fetch" value="Fetch details..." onclick="set('fetchDetails');return validateFetch();"/>
							</td>
						</tr>
					</tbody>
				</table>
				<script id="xmlDataIsland" type="xml/data">
					<companies>
						<%
							HttpSession session3	=	request.getSession(false);
							SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
							DateFormat timeFormatter				=	new SimpleDateFormat("hh:mm:ss");
							Iterator it=al1.iterator();
							while(it.hasNext()){
								String age			=	""; 
								String heartRate	=	"";
								String pulse		=	"";
								String respiration	=	"";
								String bP			=	"";
								String dbP			=	"";
								String temperature	=	"";
								String date			=	"";
								String time			=	"";
								String spo2			=	"";
								String cbg          =   "";
				                String pulseRate    =   "";
								
								PatientVitalsTbl viVO1=(PatientVitalsTbl)it.next();
								String pname=util.getPatientNameFromId(viVO1.getPatientDetailsTbl().getPatientId()); //  getPatientNameFromPatientId(viVO1.getPatientDetailsTbl().getPatientId() );
								//String gender=util.getPatientGenderFromPatientId(new Long(viVO1.getPatientId()).toString());
								//String dob =   util.convertDatetoAge(sdf.format(l.getDob()));   //util.getPatientDOBFromPatientId(viVO1.getPatientDetailsTbl().getPatientId() );
								if(viVO1.getPatientDetailsTbl().getDob()!=null){
								    
									age =  util.convertDatetoAge(sdf.format(viVO1.getPatientDetailsTbl().getDob()).toString());  //util.convertDatetoAge(dob);
								}
								if(viVO1.getHeartRate()!=null){
									heartRate 	=	viVO1.getHeartRate().toString();
								}
								if(viVO1.getPulseRate()!=null){
									pulse	=	viVO1.getPulseRate().toString();
								}
								if(viVO1.getRespiratoryRate()!=null){
									respiration	=	viVO1.getRespiratoryRate().toString();
								}
								if(viVO1.getBpSbp()!=null ){
									bP	=	viVO1.getBpSbp().toString() ;
								}
								if(viVO1.getTemperature()!=null){
									temperature	=	viVO1.getTemperature().toString();
								}
								if(viVO1.getBpDbp()!=null){
									dbP	=	viVO1.getBpDbp().toString();
								}
								if(viVO1.getVitalDate()!=null){
									date	=	util.convertDateFormat( viVO1.getVitalDate()).toString() ;
								} 
								if(viVO1.getVitalTime()!=null){
									time	=	viVO1.getVitalTime();
									time=time;//+":00";
								}
								if(viVO1.getSpo()!=null){
									spo2=viVO1.getSpo().toString();
								}
								if(viVO1.getCbg() != null){    //Added by srikar for vitals
                                  cbg = viVO1.getCbg().toString();
                                  int n = cbg.length();
                                  cbg = cbg.substring(0, n-2);
                                }
				                if(viVO1.getPulseRate() != null){
                                  pulseRate = viVO1.getPulseRate().toString();
                                  int n = pulseRate.length();
                                  pulseRate = pulseRate.substring(0, n-2);
                                }//End here
								
						%>   
					  <company>
						<PatientName><%=pname%></PatientName>
						<Age><%=age%></Age>
						<HeartRate><%=heartRate%></HeartRate>
						<Pulse><%=pulse %></Pulse>
						<Respiration><%=respiration%></Respiration>
						<%  if(!bP.equals("") || !dbP.equals("")){%>
								<BP><%=bP%>/<%=dbP%></BP>
						<%  } else{ %>
								<BP><%=bP%><%=dbP%></BP>
						<%  } %>
				   <Temperature><%=temperature%></Temperature>
				   <Spo2><%=spo2%></Spo2>
				   <Date><%=date %></Date>
				   <Time><%=time%></Time>
				   <PulseRate><%= pulseRate %></PulseRate>
					<CBG><%= cbg %></CBG>
					  </company>
					<%}%>
					</companies>
				</script>
				<script type="text/javascript">
						//	create ActiveWidgets data model - XML-based table
						var table 	= new AW.XML.Table;
						//  get reference to the xml data island node
						var xmlNode = document.getElementById("xmlDataIsland");
						// extract xml string
						var xmlString = xmlNode.innerHTML;
						//	assign xml data
						table.setXML(xmlString);
						//	define column labels
						var columns = ["Patient Name", "Age", "Heart Rate", "Pulse", "Respiration", "BP", "Temperature","SpO<sub>2<sub>", "Date", "Time","Pulse Rate (Min)", "CBG (mg/dl)"];
						//	create ActiveWidgets Grid javascript object
						var obj 	= new AW.UI.Grid;
						//	assign unique id for the grid element
						obj.setId("myGrid");
						obj.setStyle("width","88%");
						//	set number of columns, rows
						obj.setColumnCount(12);
						obj.setRowCount(<%=al1.size()%>);
						//	provide column labels
						obj.setHeaderText(columns);
						//	define data formats
						var str = new AW.Formats.String;
						var num = new AW.Formats.Number;
						//	set data formats
						obj.setCellFormat([str, str, str, str, str,str,str,str,str,str,str,str]);
						//	provide external model as a grid data source
						obj.setCellModel(table);
						//	write grid html to the page
						document.write(obj);
						obj.onCellClicked = function(event, col, row){setValue((this.getCellText(0, row)))};
						document.getElementById('myGrid-headers-end').style.display="none";
				</script>
				<table width="100%">
					<tbody>
						<input type="hidden" id="vitalType" size="11" name="vitalType" value="<%=vitalType%>" />
						<input type="hidden" id="vitalId" size="11" name="vitalId" />
						<input type="hidden" id="checkTime" size="11" name="checkTime" />
						<input type="hidden" id="processName" size="11" name="processName"  value="Vitals"/>
						<input type="hidden" id="createdDate" size="11" name="createdDate" />
						<input type="hidden" id="bedDate" size="11" name="bedDate" />
						<input type="hidden" id="createdTime" size="11" name="createdTime" />
						<input type="hidden" id="nurseActivityId" size="11" name="nurseActivityId" />
						<tr>
							<td width="50%" align=right>Episode  ID <span class="mandatory">*</span></td>
							<td>
								<input type="text" id="episodeId" size="15" name="episodeId" maxlength="14" readonly="readonly" />
							</td>
						</tr> 
						<input type="hidden" id="nurseId" size="11" name="nurseId" value="4000000002"/> 
				   
					<!--<tr >
					<td align=right>Consultant Name <span class="mandatory">*</span></td>
				   <td ><input class="textfield" id="doctorId" size="11" name="doctorId" readonly="readonly" value="<%="bean.getEmpDetailsTblByConsultantId().getEmployeeId()"%>"/> 
					 <input type="hidden" id="doctor" size="11" name="doctor" value="<%="bean.getEmpDetailsTblByConsultantId().getEmployeeId()"%>" />
				  </td>
					</tr>
					<tr >
				  <td width="50%" align=right>Department <span class="mandatory">*</span></td>
					<td ><input class="textfield" id="deptId" size="11" name="deptId" readonly="readonly" value="<%="bean.getMasterDepartmentTbl().getDeptId()"%>"/>
					 <input type="hidden" id="dept" size="11" name="dept" value="<%="bean.getMasterDepartmentTbl().getDeptId()" %>" />
					</td>
					</tr>
					 <tr >
				  <td width="50%" align=right>Ward <span class="mandatory">*</span></td>
					<td ><input class="textfield" id="wardId" size="11" name="wardId" readonly="readonly" value="<%="bean.getMasterWardTbl().getWardId()"%>"/>
				   <input type="hidden" id="ward" size="11" name="ward" value="<%="bean.getMasterWardTbl().getWardId()" %>"/>
					</td>
					</tr>
					 <tr >   
					 <td width="50%" align=right>Bed No. <span class="mandatory">*</span></td>
					<td ><input class="textfield" id="bedNumber" size="11" name="bedNumber" readonly="readonly" value="<%="bean.  getBedNumber()"%>"/>
					 <input type="hidden" id="bed" size="11" name="bed" value="<%="bean.getBed()"%>"/>
				   </td>
					</tr> -->
					<%
						try{
							if(vitalType.equalsIgnoreCase("maternity"))
						{
					%>  
						
					<script>
						function getLabormethod()  {
							if(document.getElementById("labor").value="induced") {
								document.getElementById("induction").style.display="inline";
							} else{
								document.getElementById("induction").style.display="none";
							}
						}
						
						function getLabormethodS(){
							if(document.getElementById("labor").value="spontaneous"){
								document.getElementById("induction").style.display="none";
							}
						}
						
					</script>	
					</tbody>
				</table>
				<table width="100%">	
					<tr>
						<td width="25%" align="right">Labor</td>
						<td width="25%" ><input type="radio" name="labor" id="labor" value="spontaneous" checked="true" onclick="getLabormethodS();">Spontaneous
											<input type="radio" name="labor" id="labor" value="induced" onclick="getLabormethod();">Induced</td> 
					<td>
					<table width="100%" id="induction" display="none">
						<tbody>
							<tr>   
								<td width="30%" align=right>Induction Method </td> 
								<td width="50%" ><select id="inductionMethod" name="inductionMethod">
									<option value="">Select</option>
									<% 			try{
													Hashtable ht		= 	util.getInductionMethod();
													ArrayList listOfIds =	(ArrayList) ht.get("Ids");
													Integer id			=	0;
													String desc			=	"";
													int deptId 			= 	0;	
													if(bean.getMasterInductionMethodTbl()!= null) {
														deptId			=	bean.getMasterInductionMethodTbl().getInductionMethodId(); 
													}										
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(id).toString();
															if(deptId == id) {  %>
																<option value="<%=id%>" selected="selected"> <%=desc%></option>
									<%						} else {  %>
																<option value="<%=id%>" > <%=desc%></option>
									<%						}
														} 
													}
												} catch (Exception e) {
													e.printStackTrace();
												}	%>	
									</select>
								</td>
							</tr>   
						</tbody>
					</table>
					   <%} }catch(Exception e){} %>
					</td>
					</tr>
				</table>
				<table  width="100%">
					<tr>
						<td  align="right" >Date :</td>
						<% 	Date d= new Date();
							SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
							String currDate=sdf1.format(d);%>
						<td ><input type="text" id="date" size="11" maxlength="3" name="date" value="<%=currDate%>" readOnly /></td>
						<td  align="right" >Time :</td>
						<td>
						<select name="hh" id="hh">
							<option  value="00" selected="true">00</option>
							<option  value="01">01</option>
							<option  value="02">02</option>
							<option  value="03">03</option>
							<option  value="04">04</option>
							<option  value="05">05</option>
							<option  value="06">06</option>
							<option  value="07">07</option>
							<option  value="08">08</option>
							<option  value="09">09</option>
							<option  value="10">10</option>
							<option  value="11">11</option>
							<option  value="12">12</option>
							<option  value="13">13</option>
							<option  value="14">14</option>
							<option  value="15">15</option>
							<option  value="16">16</option>
							<option  value="17">17</option>
							<option  value="18">18</option>
							<option  value="19">19</option>
							<option  value="20">20</option>
							<option  value="21">21</option>
							<option  value="22">22</option>
							<option  value="23">23</option>
						</select>
						(hrs.)
						<select name="mm" id="mm">
							<option  value="00" selected="true">00</option>
							<option  value="01">01</option>
							<option  value="02">02</option>
							<option  value="03">03</option>
							<option  value="04">04</option>
							<option  value="05">05</option>
							<option  value="06">06</option>
							<option  value="07">07</option>
							<option  value="08">08</option>
							<option  value="09">09</option>
							<option  value="10">10</option>
							<option  value="11">11</option>
							<option  value="12">12</option>
							<option  value="13">13</option>
							<option  value="14">14</option>
							<option  value="15">15</option>
							<option  value="16">16</option>
							<option  value="17">17</option>
							<option  value="18">18</option>
							<option  value="19">19</option>
							<option  value="20">20</option>
							<option  value="21">21</option>
							<option  value="22">22</option>
							<option  value="23">23</option>
							<option  value="24">24</option>
							<option  value="25">25</option>
							<option  value="26">26</option>
							<option  value="27">27</option>
							<option  value="28">28</option>
							<option  value="29">29</option>
							<option  value="30">30</option>
							<option  value="31">31</option>
							<option  value="32">32</option>
							<option  value="33">33</option>
							<option  value="34">34</option>
							<option  value="35">35</option>
							<option  value="36">36</option>
							<option  value="37">37</option>
							<option  value="38">38</option>
							<option  value="39">39</option>
							<option  value="40">40</option>
							<option  value="41">41</option>
							<option  value="42">42</option>
							<option  value="43">43</option>
							<option  value="44">44</option>
							<option  value="45">45</option>
							<option  value="46">46</option>
							<option  value="47">47</option>
							<option  value="48">48</option>
							<option  value="49">49</option>
							<option  value="50">50</option>
							<option  value="51">51</option>
							<option  value="52">52</option>
							<option  value="53">53</option>
							<option  value="54">54</option>
							<option  value="55">55</option>
							<option  value="56">56</option>
							<option  value="57">57</option>
							<option  value="58">58</option>
							<option  value="59">59</option>
						</select>
						(mins.)
						</td>
							<!--<td width="42%"><input class="textfield" id="time" size="11" name="time" maxlength="3" onKeyPress=" return validateIntegerFields(event)"/>  % 
							</td>-->
					</tr>
					<tr>
						<td align=right >CBG </td>
						<td ><input type="text" id="cbg" name="cbg" maxLength="6" class="input_field validate[custom[amount],maxSize[6]]"/> mg/dl </td>
						<td align=right >Pulse Rate </td>
						<td ><input type="text" id="pulseRate" name="pulseRate" maxLength="6" class="input_field validate[custom[amount],maxSize[6]]"/> / Min </td>
						</tr>
					<tr>
						<td  align="right" >Heart Rate :</td>
						<td width="23%"><input type="text" id="heartRate" size="11" maxlength="6" name="heartRate" class="input_field_medium validate[custom[amount],maxSize[6]]"/> 
						beats / Min </td>
						<td  width="15%" align="right" >Temperature From :</td>
						<td ><select id="temperatureFrom" name="temperatureFrom">
							<option value="">Select</option> 
							<option value="Oral">Oral</option>
							<option value="Rectal">Rectal</option>
							<option value="Auxillary">Axillary</option>
							</select>
						<input type="text" id="temperatureC" size="3"  name="temperatureC" class="input_field validate[custom[amount]]" onblur="celtofarenhiet();"/><sup>o</sup>C &nbsp;
								<input type="text" id="temperatureF" size="3"  name="temperatureF" class="input_field validate[custom[amount]]" onblur="farenhiettocell();"/><sup>o</sup>F &nbsp;
						</td>
					</tr>
					<tr>
						<td width="25%" align="right" >Heart Rate :</td>
						<td ><input type="text" id="pulse" size="11" maxlength="6" name="pulse" class="input_field_medium validate[custom[amount],maxSize[6]]"/> 
						beats / Min 
						</td>
						<td width="15%" align="right" >SpO<sub>2</sub>:</td>
						<td width="42%"><input type="text" id="spo2" size="11" name="spo2" maxlength="6" class="input_field_medium validate[custom[amount],maxSize[6]]"/>  % 
						</td>
					</tr>
					<tr>
						<td align="right" >Respiration Rate :</td>
						<td ><input type="text" id="respiration" size="11" maxlength="6" name="respiration" class="input_field_medium validate[custom[amount],maxSize[6]]"/> 
						breaths / Min 
						</td>
						<td align=right>Blood Pressure :</td>
						 <td><input type="text" id="bloodPressureSBP" size="11" maxlength="3" name="bloodPressureSBP" class="input_field_small validate[custom[onlyNumbers],maxSize[3]]"/> 
						 SBP - mmHg / <input type="text" id="bloodPressureDBP" size="11" name="bloodPressureDBP" maxlength="3" class="input_field_small validate[custom[onlyNumbers],maxSize[3]]"/>DBP - mmHg</td>
					</tr>
				   <!-- <tr >
					<td align=right>Temperature [Celcius] <span class="mandatory">*</span> </td>
					<td ><input class="textfield" id="temperatureC" size="11" maxlength="5" name="temperatureC" />

					</td>
					</tr> -->
				 
					<tr>
						<td  align=right >Comments :</td>
						<td ><textarea cols=20 rows=3 id="comments" size="11" name="comments"  textarea style="overflow:auto" maxlength="300"></textarea>   
						</td><td></td><td></td>
					</tr>
					
				</table>
			    <table width="100%">
					<tr>
						<th class="tblFooters" align="right"  colSpan="5">
							
					   <%	if(request.getAttribute("buttonText")!=null){	
								if(request.getAttribute("buttonText").equals("update")){ %>
									<input name="update" type="submit" value="Update" class="addPointerEvents" id="update" onclick="set('update');"/>
							<%	}
							} else{	%>
								<input name="add" type="submit" id="add" value="Save" class="addPointerEvents" onclick="set('saveVital');return validateSearch();">
							 <%  }  %>
							 <input type="button" name="reset" id="reset" value="Reset" onclick="refreshData();"/>
							<input type="hidden" name="dispatch" id="dispatch"/> 
							<td>
							  <% 	String clinical ="";
							   	String clinical1 ="clinical";
									if(request.getParameter("purpose")!=null){
										clinical1=request.getParameter("purpose");
									}if(request.getAttribute("purpose")!=null){
										clinical1=(String)request.getAttribute("purpose");
									}
							 %>
							<input type="hidden" name="clinicalRecord" id="clinicalRecord" value="<%=clinical1%>" />
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</td>
						</th>
					</tr>
				</table>
			</form>
		</div>
		</div>
	</body>
</html>
