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
			
		<% 	int totalExcellent		=	0;
			int totalGood			=	0;
			int totalAverage		=	0;
			int totalPoor			=	0;
			String subcatogories	=	 "'FoodService'"+","+"'Doctor'"+","+"'FrontReceiption'"+","+"'Admission'"+","+"'Cleanlines'"+","+"'Nursing'"+","+"'TotalExp'"+","+"'Services'"+","+"'Maintenance'";
			String poorData			= 	"";
			String averageData		=	"";
			String goodData			=	"";
			String excellentData	=	"";
			if(request.getAttribute("patSatisfactionList") != null && !request.getAttribute("patSatisfactionList").equals("")) {
				ArrayList  dbList	= (ArrayList)request.getAttribute("patSatisfactionList");
				Iterator it = dbList.iterator();
				while(it.hasNext()){
					PatientFeedbackOutputTbl obj = (PatientFeedbackOutputTbl)it.next();
					if(obj.getTotalExcellent()!=null){
						totalExcellent  = obj.getTotalExcellent();
					}
					if(obj.getTotalGood()!=null){
						totalGood  = obj.getTotalGood();
					}
					if(obj.getTotalAverage()!=null){
						totalAverage  = obj.getTotalAverage();
					}
					if(obj.getTotalPoor()!=null){
						totalPoor  = obj.getTotalPoor();
					}
					if(obj.getFoodPoor()!=null ){
						poorData  = obj.getFoodPoor()+","+obj.getDocPoor()+","+obj.getFrPoor()+","+obj.getAdmPoor()+","+obj.getClPoor()+","+obj.getNurPoor()+","+obj.getTotExpPoor()+","+obj.getServicesPoor()+","+obj.getMaintenancePoor();
					}
					if(obj.getFoodAverage()!=null ){
						averageData  = obj.getFoodAverage()+","+obj.getDocAverage()+","+obj.getFrAverage()+","+obj.getAdmAverage()+","+obj.getClAverage()+","+obj.getNurAverage()+","+obj.getTotExpAverage()+","+obj.getServicesAverage()+","+obj.getMaintenanceAverage();
					}
					if(obj.getFoodGood()!=null ){
						goodData  = obj.getFoodGood()+","+obj.getDocGood()+","+obj.getFrGood()+","+obj.getAdmGood()+","+obj.getClGood()+","+obj.getNurGood()+","+obj.getTotExpGood()+","+obj.getServicesGood()+","+obj.getMaintenanceGood();
					}
					if(obj.getFoodExcellent()!=null ){
						excellentData  = obj.getFoodExcellent()+","+obj.getDocExcellent()+","+obj.getFrExcellent()+","+obj.getAdmExcellent()+","+obj.getClExcellent()+","+obj.getNurExcellent()+","+obj.getTotExpExcellent()+","+obj.getServicesExcellent()+","+obj.getMaintenanceExcellent();
					}
				}
			}	%>
		
			$(function () {
				var chart;
				var oTable;
				$(document).ready(function() {
					var colors 		= 	Highcharts.getOptions().colors,
						categories 	= 	['Poor', 'Average', 'Good','Excellent'],
						name 		=   'Opinions',
						data 		=   [	{	y: <%=totalPoor%>,
												color: "red",
												drilldown:  {
																name: 'Level',
																categories: [<%=subcatogories%>],
																data: [<%=poorData%>],
																color: "red"
															}
											},{ y: <%=totalAverage%>,
												color: "orange",
												drilldown:  {
																name: 'Level',
																categories: [<%=subcatogories%>],
																data: [<%=averageData%>],
																color: "orange"
															}
											},{	y: <%=totalGood%>,
												color: "magenta",
												drilldown:  {
																name: 'Level',
																categories: [<%=subcatogories%>],
																data: [<%=goodData%>],
																color: "magenta"
															}
											},{	y: <%=totalExcellent%>,
												color: "green",
												drilldown:  {
																name: 'Level',
																categories: [<%=subcatogories%>],
																data: [<%=excellentData%>],
																color: "green"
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
							text: ' Patients Feedback'
						},
						subtitle: {
							text: 'Click on the bar to view Category wise count. Click again to view  patient feedback .'
						},
						xAxis: {
							categories: categories,
							title: {
								text: "Levels"
							}
						},
						yAxis: {
							title: {
								text: 'Patient Feedback Count'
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
												setChart(drilldown.name, drilldown.categories, drilldown.data, drilldown.color);
											} else { // restore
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
									s = 'Feedback:'+this.x+' Count' +':<b> '+ this.y +'</b><br/>';
								if (point.drilldown) {
									s += 'Click to view Category wise count';
								} else {
									s += 'Click to return to  Patient Feedback';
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
				<form id="patSatisfaction" name="patSatisfaction" action="patientSfn.do" method="post">
					<div style="" id="titletxt">
					   <h3>Patient Feedback Report</h3>    
					</div>
					<div>
						<table>
							<tr>
								<td>From Date</td>
								<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
								<td>To Date</td>
								<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
								<td><input type="submit" id="search" name="search" value="Search" onclick="set('searchPatientSatisfacton');"/>
									<input type="hidden" name="dispatch" id="dispatch"/>
								</td>
							</tr>
						</table>
					</div>
					<div id="container1" style="min-width: 400px; height: 400px; padding-top:10px;margin: 0 auto"></div>
				</form>
			</div>		
		</div>
	</body>