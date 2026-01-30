<%@page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.bean.TurnAroundConsTbl"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.LinkedHashMap"%>
<%@page import="java.util.Set"%>
	<% Utility util 	= Utility.getInstance(); %>

<style>
	tr.break td {
		padding-top: 4px;
		font-size: 14px !important;
	}
	tr.break1 td {
		padding-top: 70px;
		font-size: 14px !important;
	}
	#wrapper1 {
		background-color: #FFFFFF;
		background-image: url("images/cgsl_logo_watermark.jpg");
		background-position: center center;
		background-repeat: no-repeat;
		border: 2px solid #FFFFFF;
		border-radius: 10px;
		box-shadow: 0 0 3px #AAAAAA;
		height: 100%;
	   
		width: 100%;
	}

	td {
    overflow-x: hidden;
    overflow-y: hidden;
    max-width: 90px;
	
}
	tr.ac td {
		border:5pt solid grey;
	}
	#tokenDiv {
	  height: 560px;
	  overflow-y: scroll;
	}
	#tokenTbl1 {
	  width: 100%;
	  margin-top: 100px;
	  margin-bottom: 100px;
	  border-collapse: collapse;
	}

</style>
<style type="text/css">
   input {font-weight:bold;}
   input { text-align: center}
</style>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<script src="autocompleteManager/cgslJquery.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
<html>
<%
String  viewMsg = "";
%>
<script>
<%	if(request.getAttribute("viewInfo")!=null) {%>
	  viewMsg = (String)request.getAttribute("viewInfo");
	<%}else {%>

		viewMsg= "Welcome to <%=util.getHospitalFullName()%> HOSPITAL";
<%	}%>
	window.setTimeout(function(){ document.location.reload(true); }, 120000);//reloaded for every 1 Minute
	var my_time;
	$(document).ready(function() {
	  pageScroll();
	  $("#tokenDiv").mouseover(function() {
		clearTimeout(my_time);
	  }).mouseout(function() {
		pageScroll();
	  });
	});

	function pageScroll() {  
		var objDiv = document.getElementById("tokenDiv");
		objDiv.scrollTop = objDiv.scrollTop + 1;  
		if (objDiv.scrollTop == (objDiv.scrollHeight - 560)) {
			objDiv.scrollTop = 0;
		}
		my_time = setTimeout('pageScroll()', 25);
	}
</script>
<body>
	<div id="content">
		<div id="wrapper1">			
			<!-- <table  cellspacing="0" cellpadding="0" width="100%" border="0"> 
			<table  align="center" width="100%" border="0"> 
				<tr><td width="7%"><img src="images/CHARNOCKLOGO1.jpg" style="margin: 5px;" width="124px" height="60" align="center"><b></td>

				<td width="62%" bgcolor="blue" align="center" colspan="8"><font size="15" color="white"><b><%=util.getHospitalFullName()%></b></font>	</td> 

				</tr>
			</table>
			<table  cellspacing="0" cellpadding="0" width="100%"> 
			
			<tr ><td align="center" bgcolor="blue" colspan="4" ><font size="6" color="white" ><b>Phone No : 033-40-500-500</b></font>	</td>
				 <td align="center" colspan="4" bgcolor="blue"><font size="6" color="white" ><b>Appointments: 033-40-500-500</b>	</font>	</td>
			</tr>
			<tr height="25" bgcolor="blue"><td colspan="8"></td></tr>
			<tr class="ac" height="60"><td colspan="8" bgcolor="blue" align="center"  ><font size="6" color="white"><b>TODAY'S CONSULTATIONS</b></font></td></tr>
			</table>-->
			<table  align="center" width="100%" border="0">
				<tr>
					<td width="7%"><img src="images/Print_logos/idLogo.png" style="margin: 5px;" width="125px" height="65" align="center"><b></td>
					<td width="55%" bgcolor="blue" align="center" colspan="8"><font size="12" color="white"><b>TODAY'S CONSULTATIONS</b></font>	</td> 
				</tr>
			</table>
			<div id="tokenDiv">
			<table id="tokenTbl" border="" cellspacing="0" cellpadding="0" width="100%" bgcolor="#AEF0FC">
				<tr class="break"><td colspan="8" bgcolor="black"></td></tr>
			<%	if(request.getAttribute("docMap")!=null){
					LinkedHashMap map = (LinkedHashMap)request.getAttribute("docMap");%> 
					<tr>
			<%		if(map!= null && !map.equals("")){
						Iterator en			=	map.keySet().iterator();
						while(en.hasNext()){
							String docName = en.next().toString();%> 
							<tr class="break">
						<%  String[] parts1 = docName.split("<br>");
							String doctorName	=	parts1[0];
							String department	=	parts1[1];%>
							<td rowspan="2" width="12%" height="60" bgcolor="#2E64FE" ><b><font size="5" color="white"><%=doctorName%></font></b><br><b><font size="3" color="white"><%=department%></font></b></td>
						<% 	Object  obj= (Object)map.get(docName);
							ArrayList patList = (ArrayList)obj;
							int walkinCount = 0;%>
								
						<%	if(patList!= null && !patList.equals("")){
								int j=0;
								for(int i=0;i<patList.size();i++){
									String patName = patList.get(i).toString();
									String[] parts = patName.split(",");
									if(!parts[0].equals("W")){
										if(i==12){
											break;
										}
										j=i;
										
										if(i==6){%>
											</tr><tr>
									  <%}										
										String patName1	=	parts[0];
										String patName2	=	"";
										String patName3	=	"";								
										String patFullName	=	patName2+" "+parts[1]+" "+patName3;	
										String tokenNo	=	parts[2];
										if(i==0){
											walkinCount++;%>
											<td valign="top" bgcolor="FFBF00" width="12%" height="50" ><input style="width:40px;height:30;font-size: 12pt" type="text" value="<%=tokenNo%>"  readonly /><font size="2"><%=patFullName%></font><br><b><font size="3"><%=patName1%></font></b></td>							
									<%	}else if(i==1){
											walkinCount++;%>
											<td valign="top" bgcolor="#F4FA58"  height="50" ><input style="width:40px;height:30;font-size:12pt" type="text" value="<%=tokenNo%>"  readonly/><font size="2"><%=patFullName%></font><br><b><font size="3"><%=patName1%></font></b></td>
									 <%	}else if(i==2){
											walkinCount++;%>
											<td valign="top" bgcolor="#FBFACC" height="50" ><input type="text" style="width:40px;height:30;font-size:12pt" value="<%=tokenNo%>"  readonly /><font size="2"><%=patFullName%></font><br><b><font size="3">&nbsp;<%=patName1%></font></b></td>
									 <%	}else { 
											walkinCount++;%>
											<td valign="top" height="50" ><input type="text" style="width:40px;height:30;font-size:12pt" value="<%=tokenNo%>"  readonly /><font size="2"><%=patFullName%></font><br><b><font size="3"><%=patName1%></font></b></td>
									 <%	}									
									}
								}
							} 
							if(walkinCount<12){									
								if(walkinCount<=6){
									for(int j=walkinCount;j<6;j++){%>
										<td width="12%"  nowrap height="50"></td>
								<%	}%>
									</tr><tr>
							<%		for(int j=0;j<6;j++){%>
										<td width="12%"  nowrap height="50"></td>
								<%	}%>
							<%	}else{
									for(int j=walkinCount;j<12;j++){%>
										<td width="12%"  nowrap height="50"></td>
								<%	}%>
							<%	}
							}%>
							</tr>
					<%	} 
					}%> 
					<tr class="break"><td colspan="8" bgcolor="black"></td></tr>
			<%	}%>
			</tr>	
			<tr height="80" bgcolor="blue" align="center"><td colspan="8"><font size="15" color="white"><b><marquee scrolldelay="10"><%=viewMsg%></marquee></b></td></tr>		
		</table>
		</div>
		<p></p>
		<p></p>
			
		</div>
	</div>
</body>
</html>
