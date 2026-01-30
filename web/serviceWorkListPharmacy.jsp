<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.ServiceWorkListPharmacyVO"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<title>..:: PharmacyList ::..</title>
<LINK href="css/his.css.css" type=text/css rel=stylesheet>
<LINK media=print href="css/print.css" type=text/css rel=stylesheet>
<style type="text/css">
<!--
body {
	margin-left: 0px;
	margin-top: 0px;
	margin-right: 0px;
	margin-bottom: 0px;
}
.style1 {color: #F5F5F5}
-->
</style>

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
function displayBookingStatus(){
alert("hai");

<%String ro=(String)request.getAttribute("rowNo");%>
		 
		 window.opener.GetValueFromChild(str,<%=ro%>);
window.close();
}
var str;
   function set(target){
		  document.servicePharmacy.dispatch.value=target;
		 }
		 
		 function setValue(val){
		  str=val
		 
		 document.getElementById('check1234').value=val;
 	
}

  function validatepass(value,value1){

	 if(value > value1){
	 alert("Please Verify ConfirmedQuantity");
	 return false;
	}
	return true;
	}


</script>
  <FORM name="servicePharmacy" action="serviceWork.do" method="post">
  <TABLE class=data id=tableId width="100%">

  <THEAD>
  <TR>
  	<TH width="3%" id=th1>Select</TH>
	<TH width="14%" id=th3>ServiceName</TH>
	<TH width="14%" id=th4>BatchNO</TH>
	<TH width="14%" id=th4>ExpiryDate</TH>
	<TH width="14%" id=th5>StockAvail</TH>
    <TH width="14%" id=th5>ConfirmedQuantity</TH>
    <TH width="14%" id=th5>Store</TH>
	<TH width="14%" id=th5>Location</TH>

	</TR></THEAD>
	<tr>
  <%
  ArrayList pharmacyList=new ArrayList();
pharmacyList=(ArrayList)request.getAttribute("pharmacyList");
Iterator it=pharmacyList.iterator();
while(it.hasNext()){
	ServiceWorkListPharmacyVO svo=(ServiceWorkListPharmacyVO)it.next();
%>
<input id="check1234" readonly="readonly" name="check1234" type="hidden" size="10" value=""/>			
  <td><input type="radio" name="select1" value="<%=svo.getServiceId()%>,<%=svo.getBatch()%>,<%=svo.getStoreId()%>,<%=svo.getLocationId()%>,<%=svo.getTotquantity()%>,<%=svo.getExpiryDate()%>,<%=svo.getTotalStock()%>" onClick="setValue(document.getElementById('pharmacyValues'+<%=svo.getBatch()%>).value);"></td>
<%String sername=util.getServiceDescFromId(Integer.parseInt(svo.getServiceId()));%>
<td><%=sername%></td>
	<TD><%=svo.getBatch()%></TD>
	<TD><%=svo.getExpiryDate()%></TD>
	<TD><%=svo.getTotquantity()%></TD>
<td><input type="text" name="pharmacyValues<%=svo.getBatch()%>" value="" onkeypress=" return noChars(event)"  onBlur=" return validatepass(this.value,<%=svo.getTotquantity()%>)"/></td>
	
	<TD><%=svo.getStoreDesc()%></TD>
	<TD><%=svo.getLocationDesc()%></TD>
	</tr>
<%}%>
</table> 
    <input type="submit" onclick="set('confirmPharmacy');return displayBookingStatus()" value="OK"/> 
	<input type="hidden" name="dispatch" id="dispatch" />
	</FORM>
</table>
</center>
</body>
</html>
