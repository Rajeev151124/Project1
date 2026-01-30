<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.ArrayList"%>
	<head>
		<!--<meta http-equiv="refresh" content="25" >-->
		<script type="text/javascript">
			$(function() {
				var chart;
				var rchart;
				var oTable;
				grid_refresh();
				chart_refresh();
				report_refresh();
			});
			
			function chart_refresh() {
				$.ajax({
						type: "GET",
						url: "doctorWorkListAction.do?dispatch=getJimsDashboardValues",
						dataType:"json",
						success: function(data){
							console.log(data)
							if(data.Dashboard.length){
								$.each(data.Dashboard, function(i,data){
									var colors 		= 	Highcharts.getOptions().colors,
									categories 	= 	['Allopathy', 'Homeopathy', 'Ayurveda','Diet and Yoga','Physiotherapy','Dental'],
									name 		=   'Medical Discipline',
									data 		=   [	{	y: data.alTotal,
															color: colors[0],
															drilldown:  {
																			name: 'Allopathy',
																			categories: data.alConsultingDr,
																			data: data.alCount,
																			color: colors[0]
																		}
														},{ y: data.hoTotal,
															color: colors[1],
															drilldown: 	{
																			name: 'Homeopathy',
																			categories: data.hoConsultingDr,
																			data: data.hoCount,
																			color: colors[1]
																		}
														},{	y: data.ayTotal,
															color: colors[2],
															drilldown:  {
																			name: 'Ayurveda',
																			categories: data.ayConsultingDr,
																			data: data.ayCount,
																			color: colors[2]
																		}
														},{ y: data.dietTotal,
															color: colors[3],
															drilldown: 	{
																			name: 'Diet and Yoga',
																			categories: data.dietConsultingDr,
																			data: data.dietCount,
																			color: colors[3]
																		}
														},{ y: data.phyTotal,
															color: colors[4],
															drilldown: 	{
																			name: 'Physiotherapy',
																			categories: data.phyConsultingDr,
																			data: data.phyCount,
																			color: colors[4]
																		}
														},{ y: data.dTotal,
															color: colors[5],
															drilldown: 	{
																			name: 'Dental',
																			categories: data.dConsultingDr,
																			data: data.dCount,
																			color: colors[5]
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
											text: 'Discipline/Doctor wise patient Count'
										},
										subtitle: {
											text: 'Click the columns to view Doctor-Patient Count. Click again to view Discipline wise Count.'
										},
										xAxis: {
											categories: categories,
											title: {
												text: "Medical Discipline"
											}
										},
										yAxis: {
												min: 0,
												title: {
												text: 'Total Patient Count'
											},
											tickInterval: 1
											
											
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
													s = this.x+' Patient Count' +':<b> '+ this.y +'</b><br/>';
												if (point.drilldown) {
													s += 'Click to view '+ point.category +' Patients';
												} else {
													s += 'Click to return to Discipline wise Patient Count ';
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
			
			
			function report_refresh() {
				$.ajax({
						type: "GET",
						url: "doctorWorkListAction.do?dispatch=getReportForDashboard",
						dataType:"json",
						success: function(data){
							if(data.CountReport.length){
								$.each(data.CountReport, function(i,data){
									rchart = new Highcharts.Chart({
										chart: {
											renderTo: 'container2',
											defaultSeriesType: 'bar'
										},
										title: {
											text: 'Episode Chart'
										},
										xAxis: {
											categories: data.consultingDr,
											title: {
												text: 'Consulting Doctors'
											}
										},
										yAxis: {
											min: 0,
											title: {
												text: 'Total Episode Count'
											},
											tickInterval: 1
										},
										legend: {
											backgroundColor: '#FFFFFF',
											reversed: true
										},
										tooltip: {
											formatter: function() {
												return ''+
													 this.series.name +': '+ this.y +'';
											}
										},
										plotOptions: {
											series: {
												stacking: 'normal'
											}
										},
										series: [  {
											name: 'Pending',
											data: data.peCount,
											color:'#c42525'
										},{
											name: 'Completed',
											data: data.coCount,
											color:'#8bbc21'
										}/*,{
											type: 'pie',
											name: 'Total consumption',
											data: [ {
												name: 'Pending',
												y: data.peTotal,
												color: '#c42525' // John's color
											},{
												name: 'Completed', 
												y: data.coTotal,
												color: '#8bbc21' // Jane's color
											}],
											center: [250, 80],
											size: 75,
											showInLegend: false,
											dataLabels: {
												enabled: false
											}
										}*/],exporting: {
											enabled: false
										}
									});
								});
							}
						}
					});
				setTimeout(report_refresh, 60000); // schedule next refresh after 1 min
			}
			
			//Displaying doctor worklist grid details
			function grid_refresh() {
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#patient").dataTable( {
								"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
													$(nRow).children().each(function(index, td) {							
																if(index == 7)  {							
																	if ($(td).html() === "close") {
																		$(td).parent().css("color", "#007836");
																	}                   
																}else if(index == 4){																
																	if ($(td).html() === "emg") {
																		$(td).parent().css("color", "#e30450");
																	}                    
																}
													});                       
													return nRow;
												},
								"bServerSide": true,
								"sAjaxSource": "doctorWorkListAction.do?dispatch=searchForJimsAdmin",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "sno" },
												{  "sName": "id" },
												{ "sName": "first_name" },
												{ "sName": "episode_Id" },
												{ "sName": "episode_Type" },
												{ "sName": "medical_discipline" },
												{ "sName": "docyor_name" },
												{ "sName": "status" }
											 ]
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
					   <h3>Dashboard12</h3>    
					</div>
					<div>
						<table width="100%">
							<tr align="center">
								<td align="left"><fieldset class="step"><legend>Doctor Worklist</legend></fieldset></td>
							</tr>
						</table>
					</div>
					<div id="container">
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th >Token No</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Episode Id</th>
										<th>Episode Type</th>
										<th>Medical Discipline</th>
										<th>Doctor Name</th>
										<th>Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<div id="container1" style="min-width: 400px; height: 400px; padding-top:10px;margin: 0 auto"></div>
					<div id="container2" style="min-width: 400px; height: 400px; padding-top:10px;margin: 0 auto"></div>
				</form>
			</div>		
		</div>
	</body>