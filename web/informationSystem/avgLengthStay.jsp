<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.PatientFeedbackOutputTbl"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.ArrayList"%>
	<head>
		<!--<meta http-equiv="refresh" content="25" >-->
		<script type="text/javascript">	
			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
			
		<% 
			int lessFourval		=	0;
			if(request.getAttribute("lessThanFour") != null && !request.getAttribute("lessThanFour").equals("")) {
				lessFourval	= ((Integer)request.getAttribute("lessThanFour")).intValue();
			}
			int graterFourval		=	0;
			if(request.getAttribute("greaterThanFour") != null && !request.getAttribute("greaterThanFour").equals("")) {
				graterFourval	= ((Integer)request.getAttribute("greaterThanFour")).intValue();
			}
			String deptCatogories	=	 "";
			String patcount	=	 "";
			if(request.getAttribute("deptlist") != null && !request.getAttribute("deptlist").equals("")) {
				ArrayList  list 	= (ArrayList)request.getAttribute("deptlist");
				int k=0;
				for(int i =0; i<list.size();i++){
					Object[] obj = (Object[])list.get(i);
					if(k==0){
						deptCatogories   =  deptCatogories+obj[1];
					}else{
						deptCatogories   =  deptCatogories+","+obj[1];
					}
					if(k==0){
						patcount   =  patcount+obj[0];
					}else{
						patcount   =  patcount+","+obj[0];
					}
					k++;
				}
			}
		%>
		
			$(function () {
				var chart;
				var oTable;
				$(document).ready(function() {
					var colors 		= 	Highcharts.getOptions().colors,
						categories 	= 	['Lessthan4', 'Greaterthan4'],
						name 		=   'Opinions',
						data 		=   [	{	y: <%=lessFourval%>,
												color: "green"
											},{ y: <%=graterFourval%>,
												color: "red",
												drilldown:  {
																name: 'Level',
																categories: [<%=deptCatogories%>],
																data: [<%=patcount%>],
																color: "red",
																
															}
											}
										];
				
					function setChart(name, categories, data, color) {
						chart.xAxis[0].setCategories(categories);
						chart.series[0].remove();
						chart.addSeries({
							showInLegend: false,
							name: name,
							data: data,
							color: color || 'white'
						});
					}
				
					chart = new Highcharts.Chart({
						chart: {
							renderTo: 'container1',
							type: 'column'
						},
						title: {
							text: 'Patient Average Length of Stay'
						},
						subtitle: {
							text: 'Click on the bar to view Department wise Patient count. Click again to view  Average length of Stay.'
						},
						xAxis: {
							categories: categories,
							title: {
								text: "Departments"
							}
						},
						yAxis: {
							title: {
								text: 'Patient Count'
							}
						},
						plotOptions: {
							column: {
								cursor: 'pointer',
								point: {
									events: {
										click: function() {
											var drilldown = this.drilldown;
											if (drilldown) { // drill down
												//document.getElementById("test").style.display="inline";
												document.getElementById("stayDetails").style.display			=	"table";
												setChart(drilldown.name, drilldown.categories, drilldown.data, drilldown.color);
											} else { // restore
												document.getElementById("stayDetails").style.display			=	"none";
												setChart(name, categories, data);
											}
										}
									}
								},
								dataLabels: {
									enabled: true,
									color: colors[0],
									style: {
										fontWeight: 'bold'
									},
									formatter: function() {
										return this.y +'';
									}
								}
							}
						},
						tooltip: {
							formatter: function() {
								var point = this.point,
									s = this.x+' Patients Count' +':<b> '+ this.y +'</b><br/>';
								if (point.drilldown) {
									s += 'Click to view Department wise count';
								} else {
									s += 'Click to return to  Patient Average length of stay';
								}
								return s;
							}
						},
						series: [{
							showInLegend: false,
							name: name,
							data: data,
							color: 'white'
						}],
						exporting: {
							enabled: false
						}
					});
				<%	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
					if(request.getAttribute("FromDate") != null && !request.getAttribute("FromDate").equals("")) {
						String fdate	=	(String)request.getAttribute("FromDate");	%>	
						document.getElementById("fromDate").value= '<%=sdf.format(sdf1.parse(fdate))%>';
				<%	}if(request.getAttribute("ToDate") != null && !request.getAttribute("ToDate").equals("")) {
						String tdate	=	(String)request.getAttribute("ToDate");		%>	
						document.getElementById("toDate").value= '<%=sdf.format(sdf1.parse(tdate))%>';
				<%	} 	%>
				});
				
			});
			
			function set(target){
				document.patSatisfaction.dispatch.value=target;
			}
			
		</script>
	</head>	
	<body>
		<div id="content">            
            <div id="wrapper">
				<form id="patSatisfaction" name="patSatisfaction" action="patientAvgStay.do" method="post">
					<div style="" id="titletxt">
					   <h3>Average Length stay Report</h3>    
					</div>
					<div>
						<table>
							<tr>
								<td>From Date</td>
								<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
								<td>To Date</td>
								<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
								<td><input type="submit" id="search" name="search" value="Search" onclick="set('searchAverageLengthStay');"/>
									<input type="hidden" name="dispatch" id="dispatch"/>
								</td>
							</tr>
						</table>
					</div>
					<div id="container1" style="min-width: 400px; height: 350px; padding-top:10px;margin: 0 auto"></div>
					<%  if(request.getAttribute("patientDetails") != null && !request.getAttribute("patientDetails").equals("")) {
							ArrayList  patList 	= (ArrayList)request.getAttribute("patientDetails");
							int k=0;  %>
							<div id="stayDetails" name="stayDetails" style="display:none; width:100%;margin-top:3px;">
								<table  width="100%">
									<tr width="100%" class="hder">
										<td>PatientID</td>
										<td>EpisodeID</td>
										<td>DeptID</td>
										<td>DeptName</td>
										<td>AdmissionDate</td>
										<td>DischargeDate</td>
										<td>Stay</td>
										<td>DischargeID</td>
									</tr>									
							<%	for(int i =0; i<patList.size();i++){
										Object[] obj = (Object[])patList.get(i); 
							%>
										<tr>
										<td><%=obj[0]%></td>
										<td><%=obj[1]%></td>
										<td><%=obj[2]%></td>
										<td><%=obj[3]%></td>
										<td><%=sdf.format(sdf1.parse(obj[4].toString()))%></td>
										<td><%=sdf.format(sdf1.parse(obj[5].toString()))%></td>
										<td><%=obj[6]%></td>
										<td><%=obj[7]%></td>
										</tr> 
							<%	} %>
								</table>
						</div>
					<%	} %>
				</form>
			</div>		
		</div>
	</body>