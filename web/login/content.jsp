<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.ArrayList"%>
	<head>
	<meta http-equiv="x-ua-compatible" content="IE=9">
	<meta http-equiv="X-UA-Compatible" content="IE=100" />
	<meta http-equiv="X-UA-Compatible" content="IE=Edge" />
		<script type="text/javascript">
			$(function() {
					var chart;
				var oTable;
				  grid_refresh();
				  chart_refresh();
				  count_refresh();
			});
			
			function chart_refresh() {
				$.ajax({
						type: "GET",
						url: "doctorWorkListAction.do?dispatch=getDashboardValues",
						dataType:"json",
						success: function(data){
							if(data.Dashboard.length){
								$.each(data.Dashboard, function(i,data){
									var colors 		= 	Highcharts.getOptions().colors,
									categories 	= 	['Out-Patient', 'In-Patient', 'Emergency','Day-Care','Health Checks','Procedures','Diagnostics'],
									name 		=   'Encounter Type',
									data 		=   [	{	y: data.opTotal,
															color: colors[0],
															drilldown:  {
																			name: 'Out-Patient',
																			categories: data.opConsultingDr,
																			data: data.opCount,
																			color: colors[0]
																		}
														},{ y: data.ipTotal,
															color: colors[2],
															drilldown: 	{
																			name: 'In-Patient',
																			categories: data.ipConsultingDr,
																			data: data.ipCount,
																			color: colors[2]
																		}
														},{	y: data.emTotal,
															color: colors[1],
															drilldown:  {
																			name: 'Emergency',
																			categories: data.emConsultingDr,
																			data: data.emCount,
																			color: colors[1]
																		}
														},{	y: data.dacTotal,
															color: colors[3],
															drilldown:  {
																			name: 'Day-Care',
																			categories: data.dacConsultingDr,
																			data: data.dacCount,
																			color: colors[3]
																		}
														},{	y: data.hlckTotal,
															color: colors[4]
														},{	y: data.procTotal,
															color: colors[5]
														},{	y: data.diagTotal,
															color: colors[6]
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
											text: 'Encounter Type/Doctor wise patient Count'
										},
										subtitle: {
											text: 'Click the columns to view Doctor-Patient Count. Click again to view Encounter Type wise Count.'
										},
										xAxis: {
											categories: categories,
											labels: {
												rotation: -30,
												align: 'right',                          
												style: {
													fontSize: '10px',
													font: 'bold 1em Arial'														
												}
											},
											title: {
												text: "Encounter Type"
											}
										},
										yAxis: {
											allowDecimals: false,
											title: {
												text: 'Total Patient Count'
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
													s = this.x+' Patient Count' +':<b> '+ this.y +'</b><br/>';
												if (point.drilldown) {
													s += 'Click to view '+ point.category +' Patients';
												} else {
													s += 'Click to return to Encounter Type wise Patient Count ';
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
								"sAjaxSource": "doctorWorkListAction.do?dispatch=searchForAdmin",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "id" },
												{ "sName": "first_name" },
												{ "sName": "episode_Id" },
												{ "sName": "episode_Type" },
												{ "sName": "status" }
											 ]
							});
					setTimeout(grid_refresh, 60000); // schedule next refresh after 1 min
			}
			
			function count_refresh() {
				$.ajax({
						type: "GET",
						url: "doctorWorkListAction.do?dispatch=getDashboardReferralValues",
						dataType:"json",
						success: function(data){
							if(data.Dashboard.length){
								$.each(data.Dashboard, function(i,data){
									var colors 		= 	Highcharts.getOptions().colors,
									chart = new Highcharts.Chart({
										chart: {
											renderTo: 'container2',
											type: 'column'
										},
										title: {
											text: 'Daily Total Referrals'
										},
										xAxis: {
											categories: [
												'OP Referrals', 
												'IP Referrals'
											]
										},
										yAxis: {
										 min: 0,
										allowDecimals: false,
											title: {
												text: 'Referrals'
											}
										},
										/*legend: {
											layout: 'vertical',
											backgroundColor: '#FFFFFF',
											align: 'left',
											verticalAlign: 'top',
											x: 100,
											y: 70,
											floating: true,
											shadow: true
										},*/
										tooltip: {
											formatter: function() {
												return ''+
													this.x +': '+ this.y +'';
											}
										},
										plotOptions: {
											column: {
												pointPadding: 0.2,
												borderWidth: 0
											}
										},
										series: [{
											name: 'Referrals',
											data: data.count
									
										}],
										exporting: {
											enabled: false
										}
									});
								});
							}
						}
					});
				setTimeout(count_refresh, 60000); // schedule next refresh after 1 min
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
										<th>Encounter Status</th>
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