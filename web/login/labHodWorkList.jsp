<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.ArrayList"%>
	<head>
		<script type="text/javascript">
			$(function() {
				var chart;
				var oTable;
				  grid_refresh();
				  chart_refresh();
			});
			
			function chart_refresh() {
				$.ajax({
						type: "GET",
						url: "doctorWorkListAction.do?dispatch=getLabDetails",
						dataType:"json",
						success: function(data){
							if(data.Dashboard.length){
								$.each(data.Dashboard, function(i,data){
									var colors 		= 	Highcharts.getOptions().colors,
									categories 	= 	['Collected', 'Acknowledged', 'Result Entered','Authorized'],
									name 		=   'Process Type',
									data 		=   [	{	y: data.pendingTotal,
															color: colors[0],
															drilldown:  {
																			name: 'Collected',
																			categories: data.pendingConsultingDr,
																			data: data.pendingCount,
																			color: colors[0]
																		}
														},{ y: data.ackTotal,
															color: colors[2],
															drilldown: 	{
																			name: 'Acknowledged',
																			categories: data.ackConsultingDr,
																			data: data.ackCount,
																			color: colors[2]
																		}
														},{	y: data.resTotal,
															color: colors[1],
															drilldown:  {
																			name: 'ResultEntered',
																			categories: data.resConsultingDr,
																			data: data.resCount,
																			color: colors[1]
																		}
														},{	y: data.authoTotal,
															color: colors[3],
															drilldown:  {
																			name: 'Authorized',
																			categories: data.authConsultingDr,
																			data: data.authCount,
																			color: colors[3]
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
											text: 'Process Type/Service Count'
										},
										subtitle: {
											text: 'Click the columns to view Department wise-Service Count. Click again to view Process Type wise Count.'
										},
										xAxis: {
											categories: categories,
											title: {
												text: "Process Type"
											}
										},
										yAxis: {
											allowDecimals: false,
											title: {
												text: 'Total Service Count'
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
													s = this.x+' Service Count' +':<b> '+ this.y +'</b><br/>';
												if (point.drilldown) {
													s += 'Click to view '+ point.category +' Patients';
												} else {
													s += 'Click to return to Process Type wise Service Count ';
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
								});
							}
						}
					});
				setTimeout(chart_refresh, 60000); // schedule next refresh after 1 min
			}
			//Displaying doctor worklist grid details
			
			function grid_refresh() {
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "doctorWorkListAction.do?dispatch=searchOrderList",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
				setTimeout(grid_refresh, 60000); // schedule next refresh after 1 min
			}
			
		</script>
	</head>	
	<body>
		<div id="content">            
            <div id="wrapper">
				<form id="dashboardForm" name="dashboardForm" action="loginAction.do" method="post">
					<div style="" id="titletxt">
					   <h3>Dashboard</h3>    
					</div>
					<div id="container">
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Encounter Id</th>
										<th>Encounter Type</th>
										<th>Service</th>
										<th>Department</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<div id="container1" style="min-width: 400px; height: 400px; padding-top:10px;margin: 0 auto"></div>
				</form>
			</div>		
		</div>
	</body>