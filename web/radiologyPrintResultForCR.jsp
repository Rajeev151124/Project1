	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.HashMap"%>
	<%@ page import		=	"java.util.Hashtable"%>		
	<%@ page import		=	"java.util.Iterator"%>
	<%@ page import		=	"java.util.ArrayList"%>
	<%@ page import		=	"com.cgsl.neura.utility.Utility" %>
	 <%@ page import	=	"com.cgsl.neura.clinical.RadiologyDAO" %>
	  <%@ page import	=	"com.cgsl.neura.bean.RadiologyPatientResultTbl" %>
	<%! @SuppressWarnings("rawtypes") %>
	<% Utility util 	= Utility.getInstance(); %>
	<!DOCTYPE html>
		<html>
			<head>
				<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
				<title>..:: Neura - Radiology Result Entry ::..</title>
				<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
				<link type="text/css" rel="stylesheet" href="css/style.css"/>
				<link type="text/css" rel="stylesheet" href="css/template.css"/>
				<link href="css/generic.css" type="text/css" rel="stylesheet">
			
			<%	String patID = request.getParameter("patientID");
			    String epiID = request.getParameter("episodeID");
			    String esrID = request.getParameter("esrId");
				ArrayList list1		=	new ArrayList();
				String uniqueID		=	null;
				RadiologyDAO dao    =   new  RadiologyDAO();
				uniqueID			=	dao.radioPrintResultSearchForCR(patID,epiID,esrID);
				if(uniqueID!=null){
					list1			=	 dao.getPatientResultDetails(uniqueID);// util.getPatientResultDetails(uniqueID);
				}	%>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
			<div style="" id="titletxt">
			   <h3>Test Result</h3>    
			</div>
			<table width="98%" >
			 <tr>
			 <td> 
					<TABLE width="98%" border="0">
						<TBODY>
					<%	
							if(list1.size()>0 ){
								Iterator it1  = list1.iterator();
								while(it1.hasNext()){
									RadiologyPatientResultTbl radioVO= (RadiologyPatientResultTbl)it1.next();
									String impression="";
									if(radioVO.getImpression()!=null){
										impression=radioVO.getImpression();
									}
					%>
							<tr>
								<th colspan="4" align="center">Not Authorised</th>
							</tr>
							<TR>
								<TD width="19%"><strong>Patient Name</strong> </TD>
								<TD width="30%"><%=radioVO.getPatientDetailsTbl().getFirstName()%></TD> 
								<TD width="25%"><strong>Patient ID </strong></TD>
								<TD width="26%"><%=radioVO.getPatientDetailsTbl().getPatientId()%></TD>
							</TR>
							 <TR>
								<TD><strong>Test Type</strong> </TD>
								<TD><%=radioVO.getTestType()%></TD>  
								<TD><strong>Test Name</strong></TD>
								<TD><%=radioVO.getTestName()%></TD>  
							</TR>
							 <TR>
								<TD><strong>Technician  Name</strong></TD>
								 <% if(radioVO.getEmpDetailsTblByTechnicianId()!=null){ %>
								<TD><%= radioVO.getEmpDetailsTblByTechnicianId().getFirstName()%></TD>
								 <% } else{ %>
								 <TD><strong>-</strong></TD>
								 <% } %>
								<TD><strong>Anesthetist Name</strong></TD>
								 <% if(radioVO.getEmpDetailsTblByAnesthesistId()!=null){ %>
								<TD><%=radioVO.getEmpDetailsTblByAnesthesistId().getFirstName()%></TD>  
									 <% } else{ %>
								<TD><strong>-</strong></TD>
								 <% } %>
							 </TR>  
						</TBODY>
					</TABLE>
				   <br/><br />
				<TABLE width="98%" border="0">
					<tbody>
					   <TR >
							<TH height="21" colspan="4"><strong>Department of Radiology</strong></TH>
						</TR>
						<TR>
							<TD ><strong>Film Size</strong> </TD>
							<TD width="29%" ><%=radioVO.getMasterFilmSizeTbl().getFilmSizeDesc()%></TD>  
							 <TD width="15%"><strong>Film Used</strong> </TD>
							<TD width="28%"><%=radioVO.getMasterFilmTypeTbl().getFilmTypeDesc()%></TD>  
						</TR>
						<TR>
							<TD width="28%"><strong>Impression</strong></TD>
							<TD colspan="3"><%= impression%> </TD>  
						</TR>
						<TR>
							<TD><strong>Procedural Details</strong></TD>
							<TD colspan="3"><%=  radioVO.getProcedural()%></TD>  
						</TR>
						<TR>
							<TD><strong>Post Procedural Complications</strong></TD>
							<% if(radioVO!=null){ 
								if(radioVO.getMasterPostProcedureComplicationsTbl()!=null){	%>
							<TD colspan="3">
								<%=radioVO.getMasterPostProcedureComplicationsTbl().getComplicationDesc()%>
							</TD>  
							<% }  } %>
						</TR>
					</TBODY>
				</TABLE>
				</table>
		<br />
		<br />
		<br />
		<br />
			<table width="98%">	
				<tr>
					<td width="15%" align="left"> <strong>Comments :</strong></td>
					<td width="85%" align="left"> <%= radioVO.getComments()%></td>
				</tr>
				<tr>
					<td colspan="2">&nbsp;</td>
				</tr>
				<tr>
					<td colspan="2">&nbsp;</td>
				</tr>
				<tr>
					<td colspan="2">&nbsp;</td>
				</tr>
				<tr>
					<td colspan="2">&nbsp;</td>
				</tr>
				<tr>
					<td align="left"> <strong>Date :</strong></td>
					<td align="right"> <strong>Authorised Signatory</strong> </td>
				</tr>
				<tr>
					<td colspan="2">&nbsp;</td>
				</tr>
				<tr>
					<td colspan="2">&nbsp;</td>
				</tr>				
				<tr>
					<td colspan="2">&nbsp;</td>
				</tr>	
			<%	}	} else { %>
					<tr>
						<td colspan="2">Radiology Result is not Entered</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
					<tr>
						<td colspan="2">&nbsp;</td>
					</tr>
			<%	}	%>
			</table>
			</FORM>
			</div>
		</div>
	</body>
</html>

