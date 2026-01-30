<html>
	<head>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<script type="text/javascript" src="highcharts/jquery.min.js"></script>
		<script type="text/javascript" src="highcharts/highcharts.js"></script>
		<script type="text/javascript" src="highcharts/themes/grid.js"></script>
	<%	int i = Integer.parseInt(request.getParameter("i"));
		String ss = "";
		String timeVal = "";
		String gti1 = "";
		String gto1 = "";
		String cumml1 = "";	
		for(int j=0;j<i;j++) {
			if(j<i) {
				timeVal	=	timeVal+"'"+request.getParameter("Time"+(j+1))+"'"+",";
				gti1	=	gti1+request.getParameter("GTI"+(j+1))+",";
				gto1	=	gto1+request.getParameter("GTO"+(j+1))+",";
				cumml1	=	cumml1+request.getParameter("CUMM"+(j+1))+",";
			} else {
				timeVal	=	timeVal+"'"+request.getParameter("Time"+(j+1))+"'";
				gti1	=	gti1+request.getParameter("GTI"+(j+1));
				gto1	=	gto1+request.getParameter("GTO"+(j+1));
				cumml1	=	cumml1+request.getParameter("CUMM"+(j+1));
			}
		}	%>
		<!-- 2. Add the JavaScript to initialize the chart on document ready -->
		<script type="text/javascript">
			var chart;
			$(document).ready(function() {
				chart 					= 	new Highcharts.Chart({
					chart: {
						renderTo: 'container',
						defaultSeriesType: 'line'
					},
					title: {
						text: 'I/O Chart'
					},
					/*subtitle: {
						text: 'Source: Phani'
					},*/
					xAxis: {
						title: {
							text: 'Duration(hrs)'
						},
						categories: [<%=timeVal%>]
					},
					yAxis: {
						title: {
							text: 'Volume(ml)'
						}
					},
					tooltip: {
						enabled: false,
						formatter: function() {
							return '<b>'+ this.series.name +'</b><br/>'+
								this.x +': '+ this.y +'°C';
						}
					},
					plotOptions: {
						line: {
							dataLabels: {
								enabled: true
							},
							enableMouseTracking: false
						}
					},
					series: [{
						name: 'Grand Total Intake',
						data: [<%=gti1%>]
					}, {
						name: 'Grand Total Output',
						data: [<%=gto1%>]
					}, {
						name: 'Cummulative',
						data: [<%=cumml1%>]
					}]
				});
			});
		</script>
	</head>	
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>I/O Chart Graphical View</h3>
				</div>
				<!-- 3. Add the container -->
				<div id="container" style="height: 90%; margin: 0 auto"></div>
			</div>
		</div>	
	</body>
</html>