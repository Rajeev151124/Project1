<%@page import="com.cgsl.neura.InformationSystem.ReportsDao"%>
<%@page import="com.cgsl.neura.InformationSystem.BedOccupancyRateVo"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.ArrayList"%>
	<head>
		<!--<meta http-equiv="refresh" content="25" >-->
		<script type="text/javascript">	
			
		<%	int occupied = 0;
			int avilable = 0;
			String mainCatogories     = "";
		    String  wardOccupyBed	  = "";	
			String totalBeds	      = "";
			String wardAvailableBeds  = "";
			ReportsDao dao            =  new ReportsDao();
			ArrayList  dbList	=  dao.getAssignedWardsTotalAvailableBed();
			if(dbList!=null && dbList.size()>0){
				Iterator  it = dbList.iterator();
				int k=0;
				int l=0;
				int m=0;
				int n=0;
				while(it.hasNext()){
					BedOccupancyRateVo  vo = (BedOccupancyRateVo)it.next();
					occupied  = occupied + vo.getOccupiedbeds();
					avilable  = avilable + vo.getAvailabeds();
					if(k==0){
						mainCatogories = mainCatogories+"'"+vo.getWardName()+"'";
					}else{
						mainCatogories = mainCatogories+",'"+vo.getWardName()+"'";
					}
					if(l==0){
						wardOccupyBed = wardOccupyBed+vo.getOccupiedbeds();
					}else{
						wardOccupyBed = wardOccupyBed+","+vo.getOccupiedbeds();
					}
					if(m==0){
						wardAvailableBeds = wardAvailableBeds+vo.getAvailabeds();
					}else{
						wardAvailableBeds = wardAvailableBeds+","+vo.getAvailabeds();
					}
					if(n==0){
						totalBeds = totalBeds+vo.getTotalbeds();
					}else{
						totalBeds = totalBeds+","+vo.getTotalbeds();
					}
					k++;
					l++;
					m++;
					n++;
				}
			} %>
			
			$(function () {
				var chart;
				$(document).ready(function() {
					chart = new Highcharts.Chart({
						chart: {
							renderTo: 'container'
						},
						title: {
							text: 'Bed Occupancy chart'
						},
						xAxis: {
							categories: [<%=mainCatogories%>]
						},
						tooltip: {
							formatter: function() {
								var s;
								if (this.point.name) { // the pie chart
									s = ''+
										this.point.name +': '+ this.y +' Beds';
								} else {
									s = ''+
										this.x  +': '+ this.y;
								}
								return s;
							}
						},
						labels: {
							items: [{
								html: 'Total Beds Details',
								style: {
									left: '40px',
									top: '8px',
									color: 'black'
								}
							}]
						},
						series: [{
							type: 'column',
							name: 'Occupied',
							data: [<%=wardOccupyBed%>],
							color:'red'
						},{
							type: 'column',
							name: 'Available',
							data: [<%=wardAvailableBeds%>],
							color:'green'
						},{
							type: 'column',
							name: 'Total',
							data: [<%=totalBeds%>],
							color:'blue'
						}, {
							type: 'pie',
							name: 'Total consumption',
							data: [{
								name: 'Occupied', 
								y: <%=occupied%>,
								color: 'red' // Jane's color
							}, {
								name: 'Available',
								y: <%=avilable%>,
								color: 'green' // John's color
							}],
							center: [100, 80],
							size: 100,
							showInLegend: false,
							dataLabels: {
								enabled: false
							}
						}]
					});
				});
			});
				
			function set(target){
				document.bedOccupancyForm.dispatch.value=target;
			}
			
		</script>
	</head>	 
	<body>
		<div id="content">            
            <div id="wrapper">
				<form id="bedOccupancyForm" name="bedOccupancyForm" action="biReportsBed.do" method="post">
					<div style="" id="titletxt">
					   <h3>Bed Occupancy Report</h3>    
					</div>
					<div id="container" style="min-width: 400px; height: 400px; padding-top:10px;margin: 0 auto"></div>
				</form>
			</div>		
		</div>
	</body>