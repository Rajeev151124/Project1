<%
	int i = Integer.parseInt(request.getParameter("i"));
	String gti[] = new String[i];
	String gto[] = new String[i];
	String time[] = new String[i];
	String cumml[] = new String[i];
	String ss = "";
	for(int ii=0;ii<i;ii++){
		gti[ii] = request.getParameter("GTI"+(ii+1));
		gto[ii] = request.getParameter("GTO"+(ii+1));
		time[ii] = request.getParameter("Time"+(ii+1));
		cumml[ii] = request.getParameter("CUMM"+(ii+1));
		System.out.println("cumlativ"+cumml[ii]);
	}
%>
<html>
	<head>
		<title>..:: Nirvana - IONursing Table View ::..</title>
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
		<script>
		
			function Calculate(){
				var ss = "<table width='100%' border='0' cellpadding='1' cellspacing='1'><tr><TH id=th2>Duration</TH><TH id=th4>Total Input</TH><TH id=th5>Grand Total Input</TH><TH id=th6>Total Output</TH><TH id=th7>Grand Total Output</TH><TH id=th8>Total Cumilative</TH>  </tr>";
				var cummlative = new Array();
				var outtake= new Array();
				var intake= new Array();
				var dummyArray = new Array();
				<%	for(int iii=0; iii<gti.length;iii++){ %>
						intake[<%=iii%>] = <%=gti[iii]%>;
						outtake[<%=iii%>] = <%=gto[iii]%>;
						cummlative[<%=iii%>] = <%=cumml[iii]%>;
						dummyArray[<%=iii%>]="<%=time[iii]%>";
			
				ss=ss + "<tr><Td align='center'>"+dummyArray[<%=iii%>]+" </Td><Td align='center'>"+intake[<%=iii%>] +"</td><Td align='center'>"+outtake[<%=iii%>] +"</Td><Td align='center'>"+outtake[<%=iii%>]+"</Td><Td align='center'>"+outtake[<%=iii%>]+"</Td><Td>"+outtake[<%=iii%>]+"</Td></tr>";
				<%  }	%>	
				ss=ss+"</table>";
				document.all.reportGrid.innerHTML = ss;
			}
			
		</script>
	</head>
	<body onload="Calculate()">
		<table>
			<tr align="left">
				<th height="27" colspan="2" align="left">IO Nursing Table View</th>
			</tr>
			<tr>
				<td height="27" align="left">
					<div id="reportGrid"></div>
				</td>
			</tr>
		</table>
	</body>
</html>
