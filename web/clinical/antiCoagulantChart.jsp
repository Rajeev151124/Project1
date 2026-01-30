<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="org.hibernate.*"%>
<%@ page import="java.sql.*" %>
<%@page import="com.cgsl.neura.bean.AntiCoagulantChartTbl"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.AntiCoagulantChartTbl" scope="page" />
<jsp:useBean id="user" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - AntiCoagulant Chart ::..</title>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<style type="text/css"></style>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target){
				document.insertForm.dispatch.value=target;
			}
			
			function GetValueFromChild(id,firstName,alias,gender,bloodGroup,DOB,age,mobile,city,country,state,pinCode) {
				document.getElementById("patientId").value	=	id;
				document.getElementById("patientId").focus();
			}
			
			function viewHistory(){
				var value=document.getElementById('antiCoagulantChartId').value;
				targetWin = window.open('changeHistory.jsp?name=AntiCoagulant ID&id='+value,'127','width=500,height=300')
				targetWin.focus();
			}
			
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}	
			
			function fetchValidation(){
				$("#patientId").removeClass("validate[required]");
				$("#episodeID").removeClass("validate[required]");
				$("#consultantName").removeClass("validate[required]");
				$("#deptName").removeClass("validate[required]");
				$("#wardName").removeClass("validate[required]");
				$("#bedName").removeClass("validate[required]");
				$("#doctorOrdered").removeClass("validate[required]");
			}
			
			function noChars(e)	{
				var keynum;
				var keychar;
				var numcheck;
				if(window.event)
				{
				keynum=e.keyCode;
				}
				else if(e.which)
				{
				keynum=e.which;
				}
				keychar=String.fromCharCode(keynum);
				numcheck=/\d/;
				return numcheck.test(keychar);
			}

			var ControlToSet;
			var theForm = document.frm;
			var CalWidth=180;
			var StartYear = "";
			var EndYear = "";
			var FormatAs;
			var NN4 = (navigator.appName.indexOf("Netscape")>=0 && !document.getElementById)? true : false;
			var NN6 = (document.getElementById && navigator.appName.indexOf("Netscape")>=0 )? true: false;
			var TOP;
			var LEFT;

			if(NN4)document.captureEvents(Event.MOUSEMOuVE);

			document.onmousemove = LogPosition;

			function LogPosition(evt){

				if (NN4||NN6){
				LEFT=evt.screenX;
				TOP=evt.screenY-10;
				}
				else{
				LEFT=event.screenX;
				TOP=event.screenY-10;
				}

			}
			function ShowCalendar(CONTROL,START_YEAR,END_YEAR,FORMAT){
				ControlToSet = eval(CONTROL);
				StartYear = START_YEAR;
				EndYear = END_YEAR;
				FormatAs = FORMAT;
				var strFeatures = "width=" + CalWidth + ",height=140" + ",left=" + LEFT + ",top=" + TOP;
				var CalWindow = window.open("img/HTMLCalendar.htm","Calendar", strFeatures)
				CalWindow.focus();
			} //End Function

			function SetDate(DATE){
				if(ControlToSet){
					ControlToSet.value = DATE; 
				}
				ControlToSet = null;
				StartYear = null;
				EndYear = null;
				FormatAs = null;
			} 
			window.onload = function(){
			<%	if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'AntiCoagulant chart', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} 
			    if(request.getAttribute("FormBean")!=null){
			     		DateFormat timeFormatter				=	new SimpleDateFormat("hh:mm:ss");
						bean =(AntiCoagulantChartTbl)request.getAttribute("FormBean");
						if(bean.getPatientDetailsTbl() != null) { %>
							document.getElementById("patientId").value	   =	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
			<%		   } 
						if(bean.getEpisodeDetailsTbl()!= null) { %>
							document.getElementById("episodeID").value	   =	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
			<%		    } 
					    if(bean.getEmpDetailsTblByConsultantId()!= null) {  			%>
							document.getElementById("consultantID").value	=	  '<%=bean.getEmpDetailsTblByConsultantId().getEmployeeId()%>';
							document.getElementById("consultantName").value	=	  '<%=bean.getEmpDetailsTblByConsultantId().getFirstName()%>';
			<%		  	 } 
					    if(bean.getMasterDepartmentTbl()!= null) { %>
							document.getElementById("deptName").value		=	  '<%=bean.getMasterDepartmentTbl().getDepartmentDesc()%>';
							document.getElementById("deptId").value			=	  '<%=bean.getMasterDepartmentTbl().getDeptId()%>';
			<%		    } 
					    if(bean.getMasterWardTbl()!= null) { %>
							document.getElementById("wardID").value			=	  '<%=bean.getMasterWardTbl().getWardId()%>';
							document.getElementById("wardName").value		=	  '<%=bean.getMasterWardTbl().getWardName()%>';
			<%		    } 
						if(bean.getMasterBedTbl()!= null) { %>
							document.getElementById("bedID").value		    =	  '<%=bean.getMasterBedTbl().getBedId()%>';
							document.getElementById("bedName").value		=	  '<%=bean.getMasterBedTbl().getBedName()%>';
			<%		    } 																					 %>
					    document.getElementById("antiCoagulantChartId").value=	  '<%=bean.getAntiCoagulantChartId()%>';
			<%		    if(bean.getCreatedDate()!=null){  %>
							 document.getElementById("createdDate1").value	=	  '<%=bean.getCreatedDate()%>'
			<%		    }
						if(bean.getMasterTestTbl()!= null) { %>
							document.getElementById("testId").value		    =	  '<%=bean.getMasterTestTbl().getTestId()%>';
			<%		    } 
					     if(bean.getCreatedTime()!=null){	%>
							 document.getElementById("createdTime1").value	=	  '<%=timeFormatter.format(bean.getCreatedTime())%>';
			<%		    }
						 if(bean.getInr()!=null){	    %>
							 document.getElementById("inr").value	=	  '<%=bean.getInr()%>';
			<%		    }
						 if(bean.getControl()!=null){	%>
							 document.getElementById("control").value	=	  '<%=bean.getControl()%>';
			<%		    }
						 if(bean.getDoseGiven()!=null){	%>
							 document.getElementById("doseGiven").value	=	  '<%=bean.getDoseGiven()%>';
			<%		    }
						if(bean.getDoseOrder()!=null){	%>
							 document.getElementById("doseOrder").value	=	  '<%=bean.getDoseOrder()%>';
			<%		    }
						 
		     	}																						 %>
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
			$(document).ready(function(){
				$("#insertForm").validationEngine();
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
					<div style="" id="titletxt">
					   <h3>Anti Coagulant Chart</h3>    
					</div>
				<FORM name="insertForm" id="insertForm" action="saveAntiCoagulant.do" method="post">
					<%	 String username = "";
						 HttpSession session1=request.getSession(false);
					     if(session1.getAttribute("LoginDetails")!=null) {
					   		 user=(UserProfilesTbl)session1.getAttribute("LoginDetails");
							 username  = user.getUserName();
						 }
			   		 %>		
					<TABLE width="100%">
						<TBODY>
							<TR> 
								<TD colspan="2" align=right >Patient ID <span class="mandatory">*</span></TD>
								<TD colspan="2" ><input type="text" id="patientId"  name="patientId" readonly="readonly" class="input_field_medium validate[required]"/>
								&nbsp;<a href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); "><img border="0" src="images/icon_sfs.gif" class="icon"></a>
								<INPUT name="fetch" type="submit" id="fetch" value="Fetch details..." onclick="set('fetch');fetchValidation();"/>
								
							</TR>
								<input type="hidden" id="processName" size="15" name="processName"  value="AntiCoagulantChartList"/>
								<input type="hidden" id="createdDate1" size="15" name="createdDate1" />
								<input type="hidden" name="antiCoagulantChartId" id="antiCoagulantChartId" />
								<input type="hidden" id="createdTime1" size="15" name="createdTime1" />
								<input type="hidden" id="createdBy" name="createdBy"/>
								<input type="hidden" id="nurseActivityID" size="15" name="nurseActivityID" />
								<input type="hidden" id="testId" name="testId"/>
							<TR>
								<TD colspan="2" align=right>Episode ID <span class="mandatory">*</span></TD>
								<TD colspan="2" ><input type="text" id="episodeID"  name="episodeID" readonly="readonly" class="input_field_medium validate[required]"/>&nbsp;</TD>
							</TR> 
							<TR>
								<TD colspan="2" align=right>Nurse Name <span class="mandatory">*</span></TD>
								<TD colspan="2" ><input type="text" id="nurseID"  name="nurseID"   value=<%=username%>  readonly="readonly"/></TD>
							</TR>
							<TR>
								<TD colspan="2" align=right>Consultant Name <span class="mandatory">*</span></TD>
								<TD colspan="2" ><input type="text" id="consultantName"  name="consultantName" readonly="readonly" class="input_field_medium validate[required]"/>
								<input type="hidden" id="consultantID" size="18" name="consultantID"/> 
								</TD>
							</TR>
							<tr >
								<TD colspan="2" align="right">Department <span class="mandatory">*</span></TD>
								<TD colspan="2" ><input  type="text" class="input_field_medium validate[required]" id="deptName"  name="deptName"  readonly  />&nbsp;
												 <input type="hidden" id="deptId" size="11" name="deptId" />&nbsp;
								</TD>
							</TR>
							<TR>
								<TD colspan="2" align="right">Ward <span class="mandatory">*</span></TD>
								<TD colspan="2" ><input type="text"  class="input_field_medium validate[required]" id="wardName" size="11" name="wardName" readonly="readonly"/>
												 <input type="hidden" id="wardID" size="11" name="wardID" />&nbsp;
								</TD>
							</TR>
							<TR>   
								<TD colspan="2" align="right">Bed No. <span class="mandatory">*</span></TD>
								<TD colspan="2" ><input  type="text"  class="input_field_medium validate[required]"  id="bedName"  name="bedName" readonly="readonly"/>&nbsp;
												<input type="hidden" id="bedID"  name="bedID" />&nbsp;
								</TD>
							</TR>
							<TR>
								<TD height="27" colspan="2" align="right"><b>Test Value </b> </TD>
								<TD colspan="2" >	
							</TR> 
							<TR>
								<TD width="38%" height="14" align="right">PT</TD>
								<TD width="12%" align="left"><input  type="text"  id="control"  name="control" readOnly="readOnly"  onkeypress=" return noChars(event)" /><b>secs</b></TD>
								<TD width="12%" align="right" >Drug</TD>
								<TD width="38%" ><select id="drug" name="drug" onchange="getAntiDoseOrdered(document.insertForm.inr.value,this.value,'doseOrder');">
								<option value=""> </option>
								<% String drugs="";
								   if(bean.getDrug()!=null){
										 drugs=bean.getDrug();
								   }%>
								<option value="Acitrom" <%if(drugs.equalsIgnoreCase("Acitrom")) {out.println("selected");}%>>Acitrom</option>
								<option value="Warfarin" <%if(drugs.equalsIgnoreCase("Warfarin")) {out.println("selected");}%>>Warfarin</option>
								</select></TD>
							</TR>
							<TR>
								<TD align=right>INR</TD>
								<TD align=left><input  type="text" id="inr"  name="inr" readonly="readonly"/>	  &nbsp;</TD>
								<TD align="right" >Dose Order 	          
								<TD > <input type="text" id="doseOrder"  name="doseOrder" readOnly="readOnly" />
							</TR>
							<TR>
								<!-- <TD align=right>Order Date</TD>
								<TD align=left><input  id="orderDate"  name="orderDate" /></TD> -->
								<TD align="right">Dose Given </td> 
								<TD ><input type="text" id="doseGiven"  name="doseGiven"/><b>mg</b></td>
							</TR>
							<TR>
								<TD colspan="2" align="right">&nbsp;</TD>
								<TD align="right" >OrderBy<span class="mandatory">*</span> </TD>
								<TD width="50%" ><select id="doctorOrdered" name="doctorOrdered" class="input_field_medium validate[required]">
												<option value=""></option>
												 <% try{
													// String did=util.getWardIdFromWardName(bean.getMasterWardTbl().getWardId());
													 int wardid = 0;
													 if(bean.getMasterWardTbl()!=null){
														 wardid = bean.getMasterWardTbl().getWardId();
													 }
													
													 Hashtable ht= util.getDoctorsListByWard(wardid);
													 ArrayList listOfIds =(ArrayList)ht.get("Ids");
													 int id=0; String desc="";
													 int orderid = 0;
													 if(listOfIds!=null){
													 for(int i=0;i<listOfIds.size();i++){
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();
															if(bean.getEmpDetailsTblByDoctorOrderedId()!=null){
															  orderid =Integer.parseInt(bean.getEmpDetailsTblByDoctorOrderedId().getEmployeeId().toString());
															}
															if(id==orderid){
															 %>
															<option selected="true" value="<%=id%>" ><%=desc%></optin>
														  <%} else { %>
															<option value="<%=id%>"> <%=desc%></option>
														 <% }
														} 
														} 
													}catch(Exception ex){ }
													 %>
												</SELECT> </TD>  
							</TR>
							<TR>
								<TH class="tblFooters" align="right"  colSpan="7">
						 <%		   if(request.getAttribute("buttonText")!=null){	
									   if(request.getAttribute("buttonText").equals("update")){				   %>
							  				 <input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
											 <input type="button" value="View History" onClick="viewHistory()">
							   <%  	 }}
								   else{   %>
											<INPUT name="save" type="submit" id="save" value="Save" onclick="set('save');"/>
								<% }  %>
							  	<input type="reset" name="reset" id="reset" value="Reset" >
							    <input type="hidden" name="dispatch" id="dispatch"/>
							    <input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' /></TD>
								&nbsp;
								</TH>
							</TR>
						</TBODY>
					</TABLE>
				  <!--second table--> 
					<tr>
						<td>&nbsp;</td>
					</tr>
					<tr>
						<td colspan="7">
							<table width="100%"  border="0" cellpadding="0" cellspacing="0">
								<tr>
									<td colspan="2" align="left">&nbsp;</td>
								</tr>          

							</table>
						</td>
					</tr>
			    </FORM>
			</div>
		</div>
	</body>
</html>
