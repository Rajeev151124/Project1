<html>
	<head>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<%	int i = Integer.parseInt(request.getParameter("i"));
		String totIp[] = new String[i];
		String gti[] = new String[i];
		String totOp[] = new String[i];
		String gto[] = new String[i];
		String time[] = new String[i];
		String cumml[] = new String[i];
		String ss = "";
		for(int j=0;j<i;j++){
			totIp[j] = request.getParameter("TI"+(j+1));
			gti[j] = request.getParameter("GTI"+(j+1));
			totOp[j] = request.getParameter("TO"+(j+1));
			gto[j] = request.getParameter("GTO"+(j+1));
			time[j] = request.getParameter("Time"+(j+1));
			cumml[j] = request.getParameter("CUMM"+(j+1));
		}	%>
		<script>
		
			function Calculate(){
				var ss = "<table width='100%' border='0' cellpadding='0' cellspacing='0' style='background-color:#eee'><tr><td><table width='100%' border='0' cellpadding='1' cellspacing='1'><tr><TH>Duration</TH><TH>Input</TH><TH>Total Input</TH><TH>Output</TH><TH>Total Output</TH><TH>Balance</TH>  </tr>";
				var cummlative = new Array();
				var totIp	= 	new Array();
				var gti		=	new Array();
				var totOp	=	new Array();
				var gto		=	new Array();
				var time	=	new Array();
				var cumml	=	new Array();
			<%	for(int k=0; k<gti.length;k++){ %>
					time[<%=k%>] =	"<%=time[k]%>";
					totIp[<%=k%>] =	"<%=totIp[k]%>";
					gti[<%=k%>] =	"<%=gti[k]%>";
					totOp[<%=k%>] =	"<%=totOp[k]%>";
					gto[<%=k%>] =	"<%=gto[k]%>";
					cumml[<%=k%>] = <%=cumml[k]%>;
					ss=ss + "<tr><td align='center' style='background-color:#fff'>"+time[<%=k%>]+" </td><td align='center' style='background-color:#fff'>"+totIp[<%=k%>] +"</td><td align='center' style='background-color:#fff'>"+gti[<%=k%>] +"</td><td align='center' style='background-color:#fff'>"+totOp[<%=k%>]+"</td><td align='center' style='background-color:#fff'>"+gto[<%=k%>]+"</td><td align='center' style='background-color:#fff'>"+cumml[<%=k%>]+"</td></tr>";
			<%  }	%>		
				ss=ss+"</table></td></tr></table>";
				document.all.reportGrid.innerHTML = ss;
			}
			
		</script>
	</head>
	<body onload="Calculate()">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>I/O Chart Table View</h3>
				</div>
				<div style="width:100%; height:97%; overflow:scroll; border:1px solid">
				<table border="0" width="100%">
					<tr>
						<td height="27" align="left">
							<div id="reportGrid"></div>
						</td>
					</tr>
				</table>
				</div>
			</div>
		</div>
	</body>
</html>