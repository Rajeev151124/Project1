<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Iterator" %>
<%@ page import="org.hibernate.*"%>
<%@ page import="com.cgsl.neura.bean.PatientFamilyHistoryTbl"%>
<% Utility util = Utility.getInstance(); %>
<!DOCTYPE>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Banner Risks ::..</title>
		<script language="javaScript" type="text/javaScript" src="js/Validations.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script>
			function onLoadFunction(){
			<%  ArrayList list=null;
				javax.servlet.http.HttpSession sess = request.getSession(false);
				if(sess.getAttribute("BannerPatientId")!=null){
					String patId =sess.getAttribute("BannerPatientId").toString();
					list =util.getBannerRisks(patId);
				} %>

			}
		</script>
	</head>
	<body onload="onLoadFunction()">
		<center>
			<FORM name="searchForm" action="searchuserrole.do" method="post">
				<table width="100%" border="0">
					<tr>
						<td> 
							<TABLE width="100%">
								<TBODY>
									<TR align="left">
										<TH height="27" colspan="2" align="left"><span class="style2">Risks</span></TH>
									</TR>
								</TBODY>
							</TABLE>
							<TABLE width =100% class=data id=tablestructure>
								<THEAD>
									<TR>
										<TH id=th2>Relation</TH>
										<TH id=th2>Description</TH>
									</TR>
								</THEAD>
								<TBODY>
								<%if(list!=null){
									Iterator it=list.iterator();
									while(it.hasNext()){
										PatientFamilyHistoryTbl pat=(PatientFamilyHistoryTbl)it.next(); %>
									<tr>
										<td ><%=pat.getRelation()%></td>
										<td ><%=pat.getDescription()%></td>
									</tr>
				<%				}}%>	
								</TBODY>
							</table>
						</td>	
					</tr>
				</table>			
			</FORM>
		</center>
	</body>
</html>

