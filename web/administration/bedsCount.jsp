<%@page import="com.cgsl.neura.bean.BedCountVO"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Set"%>
<html>
<body>
	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Beds Count</h3> 
			</div>
			<table id="bedsTbl" border="1px" cellspacing="0" cellpadding="0" >
		<%	Long totalCount1=0l;
			Long totalCount2=0l;
			Long totalCount3=0l; 
			ArrayList list = (ArrayList)request.getAttribute("list");
			if(request.getAttribute("list")!=null && list.size()>0){
				//ArrayList list = (ArrayList)request.getAttribute("list");
				ArrayList<Object []> rateList = (ArrayList<Object []>)list.get(0);
				HashMap map = (HashMap)list.get(1);%>
				<tr class="hder"><td style="width:20px;"><b>Floor/RateType</b></td>
				<% for(Object [] mr : rateList){%>
					<td width="10%"><b><%=mr[1].toString()%></b></td>
				<% }%>
				<td><b>Total</b></td>
				</tr>
				<%	Set s =	map.keySet();
					Iterator floorIt	=	s.iterator();
					while(floorIt.hasNext()){
						String	floorDesc	=	(String)floorIt.next();
						HashMap	 rateMap	=	(HashMap)map.get(floorDesc);
						Set s1 = rateMap.keySet();
						%>
						<tr><td><b><%=floorDesc%></b></td>
					<%	Long floorWiseCount1=0l;
						Long floorWiseCount2=0l;
						Long floorWiseCount3=0l;	
						for(Object[] mr : rateList){
							String desc	=	mr[1].toString();
							Iterator rateIt	= s1.iterator();
							while(rateIt.hasNext()){
							String	rateDesc	=	(String)rateIt.next();
								if(desc.equals(rateDesc)){
									BedCountVO	 vo	=	(BedCountVO)rateMap.get(rateDesc);%>
									<td>
									<%	if(!(vo.getAvailBeds()==0 && vo.getBookedBeds()==0 && vo.getRoomcleaningBeds()==0)){%>
											<table border="1px" cellspacing="0" cellpadding="1" width="100%" id="bedsTbl1">
												<tr class="hder"><td>A</td><td>B</td><td>RC</td></tr>
												<% floorWiseCount1 = floorWiseCount1+vo.getAvailBeds();
													floorWiseCount2 = floorWiseCount2+vo.getBookedBeds();
													floorWiseCount3 = floorWiseCount3+vo.getRoomcleaningBeds();
												%>
												<tr><td><%=vo.getAvailBeds()%></td><td><%=vo.getBookedBeds()%></td><td><%=vo.getRoomcleaningBeds()%></td></tr>
											</table>
									<%	}else{%>
											<table><tr><td></td><td></td><td></td></tr>
											<tr><td></td><td></td><td></td></tr></table>
									<%	}%>
									</td>
									
							<%	}
							} 
						} %>
						<td>
							<table border="1px" cellspacing="0" cellpadding="1" width="100%"><tr class="hder"><td align="center">A</td><td align="center">B</td><td align="center">RC</td></tr>
									<%	totalCount1 = totalCount1+floorWiseCount1;
										totalCount2 = totalCount2+floorWiseCount2;
										totalCount3 = totalCount3+floorWiseCount3;
									%>
									<tr><td align="center"><%=floorWiseCount1%></td><td align="center"><%=floorWiseCount2%></td><td align="center"><%=floorWiseCount3%></td></tr>
							</table>
						</td>
						</tr>
				<%	}
			 }%>
			 </table>
			 <table width="100%">
				<tr>
					<td align="right"><b>Grand Total</b></td>
					<td>
						<table>
							<tr>
								<td><font color="green"><b>Available</b></font></td>
								<td><font color="red"><b>Booked</b></font></td>
								<td><font color="orange"><b>Room Cleaning</b></font></td>
							</tr>
							<tr>
								<td align="center"><%=totalCount1%></td>
								<td align="center"><%=totalCount2%></td>
								<td align="center"><%=totalCount3%></td>
							</tr>
						</table>
					</td>
				</tr>
			 </table>
		</div>
	</div>
</body>
</html>