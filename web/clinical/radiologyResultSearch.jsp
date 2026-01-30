<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%Utility util = Utility.getInstance();%>
<jsp:useBean id="radioack" class="com.cgsl.neura.bean.RadioAcknowledgeInputVO" scope="page" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<style>
			A:link {color:black;}
			A:visited {color:black;}
			A:active {color:black;}
			A:hover {color: red;}
		</style>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Radiology Result Entry ::..</title>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<%	ArrayList radioResultEntryList=new ArrayList();
			HttpSession session1=request.getSession();
			if(request.getAttribute("radioResultEntryList")!=null){	
				radioResultEntryList =(ArrayList)request.getAttribute("radioResultEntryList");
				session1.setAttribute("radioResultEntryList",radioResultEntryList);
			}%>
		<script>
		
			$(function() {
				$('#dateFrom').datepicker({ 
				 	maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true						
				});
				$('#dateTo').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true
				});
			});

			var flag1=true;
			function mandatory(){
				var pateintId=document.getElementById('patientID').value;
				var fromDate = document.getElementById('dateFrom').value;
				var toDate = document.getElementById('dateTo').value;
				var testTypeID=document.getElementById('testTypeID').value;
				var testNameID=document.getElementById('testNameID').value;
				if(pateintId=="" && fromDate=="" && toDate=="" && testTypeID==""){
					alert("Enter Some Search Criteria");
					return false;
				}
				if(testNameID=="" && testTypeID!=""){
					alert("Enter Test Name");
					return false;
				}
				if(!datecheck())
					return false;
				else
					return true;
			}
			function datecheck(){
				var date1=document.radiologyresult.dateFrom.value;
				var date2=document.radiologyresult.dateTo.value;
				if(date1!="" && date2==""){
					alert("Enter To Date");
					document.radiologyresult.dateTo.focus();
					return false;
				}
				if(date2!="" && date1==""){
					alert("Enter From Date");
					document.radiologyresult.dateFrom.focus();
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
				}else
					return true;
			}
			function set(target){
				document.radiologyresult.dispatch.value=target;
			}
			function clickButton(){
				document.getElementById('search').click();
			}
			function Enter(e){
				if(e.keyCode==13)
				return false;
			}
			function openResult(uid, result){
				var url='radiologyResultsEntry.jsp?uniqueID='+uid+'&result='+result;
				window.open(url,'123','height=575, width=550');
			}
			window.onload = function() {
				<% 	String msg="";
					if(request.getAttribute("Message")!=null){
						msg=request.getAttribute("Message").toString();%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Results Acknowledged', 
							message:  '<%=msg%>', 
							timeout:   2000 
						});
				<%}
					if(request.getAttribute("searchCriteria")!=null){
						radioack =(RadioAcknowledgeInputVO)request.getAttribute("searchCriteria");
					}else{%>
						$("#dateFrom").val(dateFormat(new Date(), "DD/MM/YYYY"));
						$("#dateTo").val(dateFormat(new Date(), "DD/MM/YYYY"));
				<%	}%>
			}
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			function GetValueFromChild(myVal1){
				document.getElementById('patientID').value=myVal1;  
			}
			function MM_openBrWindow(url,no,hieght){
				targetWin = window.open(url,no,hieght);
				targetWin.focus();
			}
			function validateAlphaNumericCharacters(e){
				var validchars='abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890';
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
			function validate(){
				var dateFrom = document.getElementById('dateFrom').value;
				var dateTo = document.getElementById('dateTo').value;
				if(dateFrom==""){
					alert(" Enter From Date ");
					return false;
				}
				if(dateTo==""){
					alert(" Enter To Date ");
					return false;
				}
				if(!datecheck())
					return false;
				return true;
			}
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
		</script>
	</head>
	<body>
	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Result Entry</h3>    
			</div>
		<FORM name="radiologyresult"  action="radiologyresultaction.do" method="post">
			<table width="100%">
				<tbody>
					
					<tr >
						<td align=right width=47% >Patient ID</td>
						<td width=53%><input type="text" maxlength="14" name="patientID"  id="patientID" value="<%= radioack.getPatientID()%>" />
						 &nbsp; <a href="javascript:PopupCenter('patientOpenSFS.jsp','111',835,650,'search'); ">
				<img border="0" src="images/icon_sfs.gif" class="icon">
				</a>&nbsp; &nbsp; &nbsp;
						</td>
					</tr>
					<tr >
						<td align=right width=47%>Date [From - To] <span class="mandatory">*</span></td>
						<td><input  size="10" type="text" name="dateFrom" id="dateFrom" value="<%= radioack.getDateFrom()%>" />
							  - 
						   <input type="text" size="10" name="dateTo" id="dateTo" value="<%= radioack.getDateTo()%>" />
						</td>
					</tr>
					<tr >
						<td align=right >Department</td>
						<td ><select name="testTypeID" id="testTypeID" onchange="getTestName(this.value,'testNameID')">
								<option value="" >Select...</option>
					<% 			try{
									Hashtable ht		= 	util.getTestType();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									int id			=	0;
									String desc			=	"";
									int deptId 			= 	0;	
									if(radioack.getTestTypeID()!=null && !radioack.getTestTypeID().equals("")){
										deptId=Integer.parseInt(radioack.getTestTypeID());
									}
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();
											if(deptId == id) {  %>
												<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%						} else {  %>
												<option value="<%=id%>" > <%=desc%></option>
		<%									}
										} 
									}
								} catch (Exception e) {
									e.printStackTrace();
								}	%>
							</select>
						</td>
					</tr>
					<tr >
						<td align=right >Test Name</td>
						<td ><select name="testNameID" id="testNameID">
								<option value="">Select...</option>
							 <% try{
									Hashtable ht		= 	util.getRadiologyTestName();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									int id			=	0;
									String desc			=	"";
									int testId 			= 	0;	
									if(radioack.getTestNameID()!=null && !radioack.getTestNameID().equals("")){
										testId=Integer.parseInt(radioack.getTestNameID());
									}
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();
											if(testId == id) {  %>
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
					<tr >
						<td align=right >Status</td>
						<td>
					<%	if((radioack.getStatus()).equalsIgnoreCase("Acknowledge") || radioack.getStatus().equalsIgnoreCase("")){%>
							<input type="radio"  checked="checked" name="status" value="Acknowledge">Pending&nbsp;&nbsp;
							<input type="radio"  name="status" value="ResultEntered">Completed&nbsp;&nbsp;
							<input type="radio"  name="status" value="All">All&nbsp;&nbsp;
					<%	}if((radioack.getStatus()).equalsIgnoreCase("ResultEntered")){%>
							<input type="radio"   name="status" value="Acknowledge">Pending&nbsp;&nbsp;
							<input type="radio" checked="checked" name="status" value="ResultEntered">Completed&nbsp;&nbsp;
							<input type="radio"  name="status" value="All">All&nbsp;&nbsp;
					<%	}if((radioack.getStatus()).equalsIgnoreCase("All")){%>
							<input type="radio"   name="status" value="Acknowledge">Pending&nbsp;&nbsp;
							<input type="radio"  name="status" value="ResultEntered">Completed&nbsp;&nbsp;
							<input type="radio" checked="checked" name="status" value="All">All&nbsp;&nbsp;
					<%	}%>	
						</td>
					</tr>
					<TR>
						<TH colspan="2" class=tblFooters align=right>
							<input type="submit" name="search"  id="search" onclick="set('radioresultsearch');return validate();" value="Search"/>
							<input type="submit" name="reset"  onclick="set('reset')" value="Reset"/>
						</TH>
					</TR>
				</tbody>
			</table>
			<% if(request.getAttribute("abc")!=null){%>
			<TABLE border="0" width ="100%" >
				<tr>
					<th  align="left">Enter Result</th>
				</tr>
			</TABLE>
			<div style="width:99.8%; height:200px; overflow:scroll; border:1px solid">         
				<TABLE border="0" width ="100%" class="data" id="tablestructure">
					<TR class="hder">
						<TH id=th2>Patient ID </TH>
						<TH id=th3>Patient Name </TH>
						<TH id=th4>Episode ID </TH>
						<TH id=th5>Department</TH>
						<TH id=th2>Test Name </TH>
						<TH id=th4>Results</TH>
						<!--<TH id=th5>Status</TH>-->
					</TR>
			<%		if(radioResultEntryList.size()>0 ){
						String patId="";
						String patName="";
						String episodeId="";
						String testname="";
						int testId=0;
						String sampleId="";
						Iterator it = radioResultEntryList.iterator();
						while(it.hasNext()){
							RadiologyPatientResultTbl resultVO= (RadiologyPatientResultTbl)it.next(); 
							if(resultVO.getPatientDetailsTbl()!=null){
								patId=resultVO.getPatientDetailsTbl().getPatientId();
								patName=resultVO.getPatientDetailsTbl().getFirstName()+" "+resultVO.getPatientDetailsTbl().getLastName();
							}
							if(resultVO.getEpisodeDetailsTbl()!=null){
								episodeId=resultVO.getEpisodeDetailsTbl().getEpisodeId();
							}%>
					<TR>
						<td ><%=patId%></td>
						<td><%=patName%></td>
						<td><%=episodeId%></td>
						<td><%= resultVO.getTestType()%></td>
						<td><%= resultVO.getTestName() %></td>
						<td align="center" >
						<a href="javascript: openResult('<%= resultVO.getUniqueID()%>','<%= resultVO.getResult()%>')">
							<%= resultVO.getResult()%></a>
						</td>
						<!--<td> <%=resultVO.getStatus()%> </td>-->
					</TR>
		<%				}
					}%>
				</table>
			</div>
		<%	}%>
		<input type="hidden" name="dispatch" value=""/> 
		</FORM>
		</div>
		</div>
	</body>
</html>