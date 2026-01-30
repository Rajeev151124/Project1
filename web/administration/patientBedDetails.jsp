<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
<%@ page import="com.cgsl.neura.bean.BookBedTbl" %>
 <jsp:useBean id="form" class="com.cgsl.neura.bean.BookBedTbl" scope="page" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
	<link type="text/css" rel="stylesheet" href="css/style.css"/> 
	<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
	<title>..:: Neura - Bed details::..</title>
	<script>
		 function set(){
			window.close();
		 }	
		window.onload = function() {
		<%	String admissionDate="";
			if(request.getAttribute("bookbedvo")!=null){
				form =(BookBedTbl)request.getAttribute("bookbedvo");
				if(form.getGeneratedDate()!=null){
					admissionDate=util.convertDateFormat(form.getGeneratedDate());
				}
			} %>
		} 
	</script>
	</head>
	<body >
		<center>
			<FORM name="searchForm" action="" method="post">
				<table width="100%" border="0">
					<tr>
						<td> 
							<TABLE width="100%">
								<TBODY>
									<TR align="left">
										<TH height="27" colspan="2" align="left"><span class="style2">Bed Details </span></TH>
									</TR>  
									<TR class=odd>
										<TD width="36%" align=right bgcolor="#E5E5E5">Booking ID </TD>
										<TD width="64%" bgcolor="#E5E5E5" ><%=form.getBookingId()%></TD>
									</TR>
									<TR class=odd>
										<TD align=right bgcolor="#E5E5E5">Department</TD>
										<TD bgcolor="#E5E5E5"><%=form.getMasterDepartmentTbl().getDepartmentDesc()%></TD>
									</TR>
									<TR class=odd>
										<TD align=right bgcolor="#E5E5E5">Doctor</TD>
										<TD bgcolor="#E5E5E5"><%=form.getEmpDetailsTbl().getFirstName()%></TD>
									</TR>
									<TR class=odd>
										<TD align=right bgcolor="#E5E5E5">Room Type </TD>
										<TD bgcolor="#E5E5E5"><%=form.getMasterWardTbl().getWardName()%></TD>
									</TR>
									<TR class=odd>
										<TD align=right bgcolor="#E5E5E5">Bed No </TD>
										<TD bgcolor="#E5E5E5"><%=form.getMasterBedTbl().getBedName()%></TD>
									</TR>
									<TR class=odd>
										<TD align=right bgcolor="#E5E5E5">Patient ID </TD>
										<TD bgcolor="#E5E5E5"><%=form.getPatientDetailsTbl().getPatientId()%></TD>
									</TR>
									<TR class=odd>
										<TD align=right bgcolor="#E5E5E5">Episode ID </TD>
										<%if(form.getEpisodeDetailsTbl()!=null){%>
										<TD bgcolor="#E5E5E5"><%=form.getEpisodeDetailsTbl().getEpisodeId()%></TD>
										<%}else{%>
										<td bgcolor="#E5E5E5"></td>
										<%}%>
									</TR>
									<TR class=odd >
										<TD align=right bgcolor="#E5E5E5">Patient Name </TD>
										<%if(form.getPatientDetailsTbl().getFirstName()!=null && form.getPatientDetailsTbl().getLastName()!=null){%>
										<TD bgcolor="#E5E5E5"><%=form.getPatientDetailsTbl().getFirstName()+" "+form.getPatientDetailsTbl().getLastName()%></TD>
										<%}else if(form.getPatientDetailsTbl().getFirstName()!=null){%>
										<td bgcolor="#E5E5E5"><%=form.getPatientDetailsTbl().getFirstName()%></td>
										<%}else{%>
										<td bgcolor="#E5E5E5"></td>
										<%}%>
									</TR>
									<TR class=odd>
										<TD align=right bgcolor="#E5E5E5">Gender</TD>
										<TD bgcolor="#E5E5E5"><%=form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%></TD>
									</TR>
									<TR class=odd >
										<TD align=right bgcolor="#E5E5E5">Admission Date </TD>
										<TD bgcolor="#E5E5E5"><%=admissionDate%></TD>
									</TR>
									<TR>
										<TH class=tblFooters align=right colSpan=3> 
											<input type=submit align="middle" name="reset" id="reset" value="Close" onClick="set()"/>
											&nbsp;&nbsp;&nbsp;
											<input type="hidden" id="dispatch" name="dispatch"/>	</TH>
									</TR>
								</TBODY>
							</TABLE>
						</td>
					</tr>
				</table>
			</FORM>
		</center>
	</body>
</html>





