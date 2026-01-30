<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.OtRequestDetailsTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance();
	SimpleDateFormat sdfDate=	new SimpleDateFormat("HH:mm");
 %>
<link type="text/css" rel="stylesheet" href="css/style.css"/>
<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>	
<link type="text/css" rel="stylesheet" href="css/generic.css"/>
<script>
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

if(NN4)document.captureEvents(Event.MOUSEMOVE);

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

	

  function displayStatus() {
	self.close();
 }
  </script>
</HEAD>


<jsp:useBean id="vo" class="com.cgsl.neura.bean.OtRequestDetailsTbl" scope="page" />
<%
 String specialInstrument="";
 Date reqTime = null;
Date estTime = null;
try {
if(session.getAttribute("outputVO")!=null){
	vo = (OtRequestDetailsTbl)session.getAttribute("outputVO");
	if(vo.getSpecialInstrumentRequired()!=null){
		specialInstrument=vo.getSpecialInstrumentRequired();
	}
	if(vo.getReqTime()!=null){
		reqTime=sdfDate.parse(vo.getReqTime());
	}
	if(vo.getEstimatedTime()!=null){
		estTime=sdfDate.parse(vo.getEstimatedTime());
	}
 }			
}catch(Exception e){out.println("");}

%>


<body>
<div id="content">            
            <div id="wrapper">
			<div id="titletxt" style="">
               <h3>OT Request Details</h3>    
            </div>
<FORM name="displayForm" action="otDisplay.do" method="post">
  <table width="100%">
    <tbody>      
      <tr >
        <td align=right>Patient ID</td>
        <td ><input type="text" name="patientId" readonly="readonly"  value="<%=vo.getPatientDetailsTbl().getPatientId()%>"/>
            <input type="hidden" name="otRequestId" value="<%=vo.getOtRequestId()%>">
        </td>
      </tr>
      <tr >
        <td width="33%" align=right>Booking Type</td>
        <td width="67%" ><input type="text" name="bookingType" readonly="readonly" value="<%=vo.getBookingType()%>"/></td>
      <tr >
        <td width="33%" align=right>Requested Department </td>
        <td width="67%" >        
            <input type="text" name="requestedDepartment" readonly="readonly"  value="<%=vo.getMasterDepartmentTblByReqDepartmentId().getDepartmentDesc()%>" size="35"/>
        </td>
      </tr>
      <tr >
        <td align=right>Service Group </td>
        <td align="left" >
            <input type="text" name="serviceGroup" readonly="readonly" value="<%=vo.getMasterBillHeadsTbl().getBillHeadsDesc()%>"/>
      </td>
      </tr>
      <tr >
        <td align=right>Department </td>
        <td>
            <input type="text" name="department" readonly="readonly" value="<%=vo.getMasterDepartmentTblByDepartmentId().getDepartmentDesc()%>"/>
       </td>
      </tr>
      <tr >
        <td align=right>Service </td>
        <td>
            <input type="text" name="service" readonly="readonly" value="<%=vo.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>"/>
       </td>
      </tr>
      <tr >
        <td align=right>Main Surgeon </td>
        <td>
            <input type="text" name="surgeonName" readonly="readonly" value="<%=vo.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+vo.getEmpDetailsTbl().getFirstName()+" "+ vo.getEmpDetailsTbl().getMiddleName()+" "+vo.getEmpDetailsTbl().getLastName()%>"/>            
        </td>
      </tr>
      <tr >
        <td align=right>OT Room </td>
        <td>
            <input type="text" name="activityArea" readonly="readonly" value="<%=vo.getMasterActivityAreaTbl().getActivityAreaDesc()%>"/>
        </td>
      </tr>
      <tr >
        <td align=right>Procedure Date </td>
        <% %>
        <td ><input type="text" name="procedureDate" readonly="readonly" value="<%=util.convertDateFormat(vo.getReqDate())%>"/></td>
      </tr>
      <tr >
        <td align=right>Start Time <span class="mandatory"></span></td>
        <td><input type="text" name="procedureTime" readonly="readonly" value="<%=sdfDate.format(reqTime)%>"/></td>
      </tr>
	  <tr >
        <td align=right>End Time </td>
        <td><input type="text" name="estimatedTime" readonly="readonly" value="<%=sdfDate.format(estTime)%>"/></td>
      </tr>
      <tr >
        <td align=right>Anesthesia Methods<span class="mandatory"></span></td>
                <td><input type="text" name="anesthesiaMethod" readonly="readonly" value="<%=util.getAnesthesiaMethodDescFromID(Integer.parseInt(vo.getAnesthesiaMethodId()))%>"/>
        </td>
      </tr>
      <tr >
        <td align=right>Comments<span class="mandatory"></span></td>
        <td ><textarea id="comments" name="comments" readonly="readonly" cols="30" rows="3"><%=vo.getComments()%></textarea></td>
      </tr>
      <tr >
        <td align=right>Special Instruments <span class="mandatory"></span></td>
        <td ><textarea id="specialInstruments" name="specialInstruments" readonly="readonly" cols="30" rows="3"><%=specialInstrument%></textarea></td>
      </tr>
    <th class=tblFooters align=right 
	  colspan="4"> <input type="button" name="exit" value="Close" onClick="displayStatus()"/>
    </table>
</FORM>
</div>
</div>
</BODY>