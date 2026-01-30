<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>  
<%@ page import="com.cgsl.neura.bean.OtRequestDetailsTbl" %>  
<% Utility util = Utility.getInstance(); %>

<!DOCTYPE html>
<HTML lang=en dir=ltr xml:lang="en" xmlns="http://www.w3.org/1999/xhtml">
	
	<HEAD>
		<TITLE>Show OT Schedule Details</TITLE>
		<META http-equiv=Content-Type content="text/html; charset=utf-8">
		<LINK href="css/his.css.css" type=text/css rel=stylesheet>
		<LINK media=print href="css/print.css" type=text/css rel=stylesheet>

		<script>
			function displayStatus(){

			<%	if(request.getAttribute("status")!=null){
					String s=(String)request.getAttribute("status");
					if(s.equalsIgnoreCase("S")){	%>
						alert("For this patient Booking ID is already generated ");
						self.close();
				<%	}else if(s.equalsIgnoreCase("A")){%>
						alert("Patient should be an IPD patient");
						self.close();
				<%	}else if(s.equalsIgnoreCase("F")){%>
						//alert("Service should be ordered in episode to schedule");
						alert("Price Not Attached to Service.");
						self.close();
				<%	}
				}	%>

			<%
				if(request.getAttribute("OTBookingID")!=null){
					String s=(String)request.getAttribute("OTBookingID");
					if(!s.equalsIgnoreCase(""))		%>
						alert("OT Scheduling created successfully \n OT Scheduling ID : "+'<%=s%>');
					self.close();
					window.opener.location.reload();
			<%	}	%>		

			}
			 
			function set(target){
			//  alert(target);
				document.showCalender1.dispatch.value=target;
			}  
			
			function MM_openBrWindow1(theURL,winName,features) { 
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			
		</script>

		<META content="MSHTML 6.00.6000.16609" name=GENERATOR>
		<style type="text/css">
		<!--
		body {
			margin-left: 0px;
			margin-top: 0px;
			margin-right: 0px;
			margin-bottom: 0px;
		}
		-->
		</style>
	</HEAD>
	<body onLoad="displayStatus()">
		<FORM name="showCalender1" action="otShowCal.do" method="post">
			<tr>
			   <td> 
				<table width=100%>
					<tbody>
						<tr class=odd>
							<th></th>
							<th>OT Room</th>
					  <% 	String css="";
							ArrayList showOtRoom=new ArrayList();
							HttpSession session1=request.getSession(false);	
							HttpSession requestId=request.getSession(false);
							String check="";
							try{
								if(session1.getAttribute("showOtRoomVO")!=null){
									showOtRoom=(ArrayList)session.getAttribute("showOtRoomVO");
								}
								Hashtable ht= util.getActivityAreaListForOT();
								ArrayList listOfIds =(ArrayList)ht.get("Ids");
								Integer id=0; String desc="";
								for(int i=0;i<listOfIds.size();i++){
									id = Integer.parseInt(listOfIds.get(i).toString());
									Iterator it=showOtRoom.iterator();
									while(it.hasNext()){
										OtRequestDetailsTbl reqVO=(OtRequestDetailsTbl)it.next();
										String surName=reqVO.getMsMatServiceHeaderSpTbl().getMaterialDesc();
										requestId.setAttribute("otRequestId",reqVO);	
										if(id.equals(reqVO.getMasterActivityAreaTbl().getActivityAreaId())) {
											css="class=availabledates";
											check="checked";
										}
										else {	
												css="";
												check="";
										}
									}
									desc = ht.get(id).toString(); %>
									<tr class=odd>
										<TD><input type="radio" name="cal" value="<%=id%>" <%=check%>> </TD>
										<td <%=css%>><%=desc%></td>
									</TR>		
							<%  }
							}catch(Exception ex){out.println("");}%>
							<TH class=tblFooters align=right colSpan="2">	  
								<input type="submit" value="Show Calender" onClick="set('showCalender');"> 
								<input type="hidden" name="dispatch" id="dispatch"/>
							</TH>
					</tbody>
				</table>
				</tr>	  
				  <tr align="center">
				  <td colspan="7"><table width="100%"  border="0" cellpadding="0" cellspacing="0">
			<tr>
				<td width="10" class="availabledates">&nbsp;</td>
				<td align="left">Preference</td>
			</tr>
		</FORM>
	</BODY>
</HTML>