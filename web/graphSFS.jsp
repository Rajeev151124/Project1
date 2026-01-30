<html>
<head>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>	
	<script src="highcharts/jquery.min.js"></script>
	<script src="highcharts/highcharts.js"></script>
	<script src="highcharts/modules/exporting.js"></script>
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
	<script type="text/javascript">
		$(function() {
			document.getElementById('episodeId').value='<%=request.getParameter("episodeId")%>';
			document.getElementById('testId').value='<%=request.getParameter("testId")%>';
			//alert(document.getElementById('episodeId').value+"---"+document.getElementById('testId').value);
			var chart;
			chart_refresh();
		});
		function chart_refresh() {
			$.ajax({
				type: "GET",
				url: "clinicalRecordAjaxAction.do?dispatch=getResultsInGraph&episodeId="+document.getElementById('episodeId').value+"&testId="+document.getElementById('testId').value,
				dataType:"json",
				success: function(data){
					if(data.resultsGraph.length){
						$.each(data.resultsGraph, function(k,v){
							chart = new Highcharts.Chart({
								chart: {
									renderTo: 'container',
									defaultSeriesType: 'line',
									marginRight: 130,
									marginBottom: 25
								},
								title: {
									text: 'Test Result Average',
									x: -20 //center
								},
								/*subtitle: {
									text: 'Source: WorldClimate.com',
									x: -20
								},*/
								xAxis: {
									title: {
										text: 'Date/Time'
									},
									categories: v.dates
								},
								yAxis: {
									title: {
										text: 'Result'
									},
									plotLines: [{
										value: 0,
										width: 1,
										color: '#808080'
									}]
								},
								tooltip: {
									formatter: function() {
											return '<b>'+ this.series.name +'</b><br/>'+
											this.x +': '+ this.y ;
									}
								},
								legend: {
									layout: 'vertical',
									align: 'right',
									verticalAlign: 'top',
									x: -10,
									y: 100,
									borderWidth: 0
								},
								series: [{
									name: v.testDesc,
									data: v.results
								}],
								exporting: {
									enabled: false
								}
							});
						});
					}
				}
			});
		}
	</script>

</head>
<body>
	<div id="content">            
        <div id="wrapper">
			<div id="container" style="width: 800px; height: 400px; margin: 0 auto"></div>
			<form  name="clinicalForm" id="clinicalForm">
				<table id="searchData"  border="0" align="center" width="100%">
					<input type="hidden" id="episodeId" name="episodeId"/>
					<input type="hidden" id="testId" name="testId"/>
				</table>
			</form>
		</div>		
	</div>
</body>
</html>