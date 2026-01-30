$(function() {
	var exactAge = document.getElementById("years").innerHTML;
	//alert("full age fetch age redy -- "+exactAge);
years=0;
months =0;
var pos = exactAge.split(" ");
for(i=0;i<pos.length;i++){
if(pos[i] == "Yrs"){
years = pos[i-1]
}else if(pos[i] == "Mons"){
months = pos[i-1]
}
}

var agefix =years+"."+months;
 //alert("fitch age"+agefix);
var age =  parseInt(years)+((1/12)*parseInt(months));

document.getElementById("agefix").value=agefix;
document.getElementById("age").value=age;
//var value = "";
var value = document.getElementById("gender").innerHTML;


// height weight BMI start here
// var bothAH = [];
// var bothAW = [];
// var bothAB = [];
var datavaluesAH=[];
	var datavaluesAW=[];
	var datavaluesAB=[];
$.ajax({
		type: "POST",
		url: "clinicalRecordAjaxAction.do?dispatch=getVitals&patientId="+document.getElementById('patientId').value,
		dataType:"json",
		success: function(data){
			
			if(data.Vitals.length){
				$.each(data.Vitals, function(i,data){
					console.log(data);
var objH = {};
var objW = {};
var objB = {};
if(data.height!=''){
objH["x"] = age;
objH["y"] = data.height;
objH["display"] = agefix;
datavaluesAH.push(objH); 
}
if(data.weight!=''){
objW["x"] = age;
objW["y"] = data.weight;
objW["display"] = agefix;
datavaluesAW.push(objW); 
}
if(data.bmi!=''){
objB["x"] = age;
objB["y"] = data.bmi;
objB["display"] = agefix;
datavaluesAB.push(objB); 
}
});
//bothAH1 = bothAH;	

if(agefix < 5){
		var ageMin = 0; 
		var ageMax = 5.0; 
		var minHeight = 0; 
		var maxHeight = 160.0; 
		
	 }
	 else{
		var ageMin =5.0; 
		var ageMax = 18; 
		var minHeight = 60; 
		var maxHeight = 250.0;
	 }

	 if(agefix < 5){
		var ageMinP = 0; 

		if(age <=3){
		var ageMaxP = parseInt(age)+2; ; 
		}
		else{
		var ageMaxP = 5;
		}
		
		// var ageMaxP= 5.0; 
		var minHeight = 0; 
		var maxHeight = 160.0; 
		
	 }
	 else{
		var ageMinP =5.0; 
		if(age <=16){
			var ageMaxP = parseInt(age)+2; ; 
			}
			else{
			var ageMaxP = 18;
			}
		// var ageMaxP = 18; 
		var minHeight = 60; 
		var maxHeight = 250.0;
	 }



		//height 5-18 growthchart start here 
		var chartHeight5_18 = new Highcharts.Chart({
			
			chart: {    
				renderTo: 'containerGrowthChart'	
			},		
			   
			 xAxis: {			
				 allowDecimals:false,
				 startOnTick: true,
				 endOnTick: true,
		
			min:ageMin,
			max:ageMax,
			gridLineWidth: 1,
				  gridLineColor: 'lightgray',
				  gridLineDashStyle: 'longdash',
			tickInterval:0.50,				
					title: {
						text: 'Age (Completed years)'
					},
					labels: {
							 rotation: -70,
						  align: 'right',
						  style: {
							 fontSize: '12px'
						 }
		 }
				},
				  yAxis: {
						  gridLineWidth: 1,
							gridLineColor: 'lightgray',
							gridLineDashStyle: 'longdash',
					 title: {
						text: 'Length (cm)'
					},
			 plotLines: [{
						value: 0,
						width: 1,
						color: '#F2F2F2'
					}],           
				   tickInterval: 5,
				 allowDecimals:true,
					min: minHeight,     
				   max: maxHeight		   			
				   },
				   
				 plotOptions: {
					spline: {
						pointStart: 5.0,
						marker: {
							radius: 0,
							lineColor: '#666666',
							lineWidth: 1
						},
						animation:false,
					   }				
				   },
				   animation: { enabled: false } ,
				legend: {
					 layout: 'vertical',
					align: 'right',
					verticalAlign: 'top',
					borderWidth: 0,
					reversed: true,
					y:10,			
					width: 100,   
					 itemMarginTop: 10,
					itemMarginBottom:10 
				},         
				exporting: { enabled: false }, 
				tooltip: { headerFormat: '<b>{series.name}</b><br>', pointFormat: 'Years: <b>{point.display}<b><br>Height : <b>{point.y:.2f}</b>' }, 
					  
		});
		
			  while (chartHeight5_18.series.length > 0) 
			  chartHeight5_18.series[0].remove(true);
		//height 5-18 growthchart end here 
		//height 5-18 without Percentile growthchart start here 
		/* var chartWHeight5_18 = new Highcharts.Chart({
			
			chart: {    
				renderTo: 'containerGrowthChartPrint'	,
				// plotBorderWidth: 1,
			},		
			   
			 xAxis: {			
				 allowDecimals:false,
				 startOnTick: true,
				 endOnTick: true,
	
			min:ageMinP,
			max:ageMaxP,
			gridLineWidth: 0,
				  gridLineColor: 'lightgray',
				  gridLineDashStyle: 'longdash',
						tickInterval:0.50,				
					title: {
						text: 'Age'
					},
					labels: {
							 rotation: -70,
						  align: 'right',
						  style: {
							 fontSize: '12px'
						 }
		 },
		 lineWidth: 1,
		 lineColor:"black",
				},
				  yAxis: {
					// tickWidth: 1,
						  gridLineWidth: 0,
							gridLineColor: 'lightgray',
							gridLineDashStyle: 'longdash',
					 title: {
						text: 'Length (cm)'
					},
			 plotLines: [{
						value: 0,
						width: 1,
						color: '#F2F2F2'
					}],           
				   tickInterval: 20,
				 allowDecimals:true,
					min: minHeight,     
				   max: maxHeight,	
				   lineWidth: 1	,
				   lineColor:"black"   			
				   },
				   
				 plotOptions: {
					spline: {
						pointStart: 5.0,
						marker: {
							radius: 0,
							lineColor: '#666666',
							lineWidth: 0
						},
						animation:false,
					}				
				},
				animation: { enabled: false } ,
				// legend: {
				//      layout: 'vertical',
				//     align: 'right',
				//     verticalAlign: 'top',
				//     borderWidth: 0,
				//     reversed: true,
				//     y:10,			
				//     width: 100,   
				//      itemMarginTop: 10,
				//     itemMarginBottom:10 
				// },   
				legend: false,      
				exporting: { enabled: false }, 
				tooltip: { headerFormat: '<b>{series.name}</b><br>', pointFormat: 'Years: <b>{point.display}<b><br>Height : <b>{point.y:.2f}</b>' }, 
					  
		}); 
		
			  while (chartWHeight5_18.series.length > 0) 
			  chartWHeight5_18.series[0].remove(true); */  
		//height 5-18 without Percentile  growthchart end here 
	
		//Weight 5-18 Male growthchart Start here
		var chartWeight5_18 = new Highcharts.Chart({
						
						chart: {    
							renderTo: 'containerWeightGrowthChart'	
						},		
						   
						 xAxis: {			
							 allowDecimals:false,
							 startOnTick: true,
							 endOnTick: true,
					
						min:ageMin,
						max:ageMax,
						gridLineWidth: 1,
							  gridLineColor: 'lightgray',
							  gridLineDashStyle: 'longdash',
						tickInterval:0.50,				
								title: {
									text: 'Age (Completed years)'
								},
								labels: {
										 rotation: -70,
									  align: 'right',
									  style: {
										 fontSize: '12px'
									 }
					 }
							},
							  yAxis: {
									  gridLineWidth: 1,
										gridLineColor: 'lightgray',
										gridLineDashStyle: 'longdash',
								 title: {
									text: 'Weight (kg)'
								},
						 plotLines: [{
									value: 0,
									width: 1,
									color: '#F2F2F2'
								}],           
							   tickInterval: 5,
							 allowDecimals:true,
								min: 0,     
							   max: 100		   			
							   },
							   
							 plotOptions: {
								spline: {
									pointStart: 5.0,
									marker: {
										radius: 0,
										lineColor: '#666666',
										lineWidth: 1
									},
									animation:false,
								   }				
							   },
							   animation: { enabled: false } ,
							legend: {
								 layout: 'vertical',
								align: 'right',
								verticalAlign: 'top',
								borderWidth: 0,
								reversed: true,
								y:10,			
								width: 100,   
								 itemMarginTop: 10,
								itemMarginBottom:10 
							},         
							exporting: { enabled: false } ,
							tooltip: { headerFormat: '<b>{series.name}</b><br>', pointFormat: 'Years: <b>{point.display}<b><br>Weight : <b>{point.y:.2f}</b>' }, 
					});
		
			while (chartWeight5_18.series.length > 0) 
			chartWeight5_18.series[0].remove(true);					
			//Weight 5-18 Male growthchart end here
	//Weight 5-18 without Percentile growthchart start here 
	/* var chartWWeight5_18 = new Highcharts.Chart({
				
	chart: {    
		renderTo: 'containerWeightGrowthChartPrint'	,
		// plotBorderWidth: 1,
	},		
	   
	 xAxis: {			
		 allowDecimals:false,
		 startOnTick: true,
		 endOnTick: true,
	
	min:ageMinP,
	max:ageMaxP,
	gridLineWidth: 0,
		  gridLineColor: 'lightgray',
		  gridLineDashStyle: 'longdash',
	tickInterval:0.50,				
			title: {
				text: 'Age'
			},
			labels: {
					 rotation: -70,
				  align: 'right',
				  style: {
					 fontSize: '12px'
				 }
	},
	lineWidth: 1	,
	   lineColor:"black"  
		},
		  yAxis: {
				  gridLineWidth: 0,
					gridLineColor: 'lightgray',
					gridLineDashStyle: 'longdash',
			 title: {
				text: 'Weight (kg)'
			},
	 plotLines: [{
				value: 0,
				width: 1,
				color: '#F2F2F2'
			}],           
		   tickInterval: 5,
		 allowDecimals:true,
			min: 0,     
		   max: 100	,
		   lineWidth: 1	,
	   lineColor:"black"     			
		   },
		   
		 plotOptions: {
			spline: {
				pointStart: 5.0,
				marker: {
					radius: 0,
					lineColor: '#666666',
					lineWidth: 1
				},
				animation:false,
			   }				
		   },
		   animation: { enabled: false } ,
		// legend: {
		//      layout: 'vertical',
		//     align: 'right',
		//     verticalAlign: 'top',
		//     borderWidth: 0,
		//     reversed: true,
		//     y:10,			
		//     width: 100,   
		//      itemMarginTop: 10,
		//     itemMarginBottom:10 
		// },         
		legend: false,
		exporting: { enabled: false } ,
		tooltip: { headerFormat: '<b>{series.name}</b><br>', pointFormat: 'Years: <b>{point.display}<b><br>Weight : <b>{point.y:.2f}</b>' }, 
	});
	
	  while (chartWWeight5_18.series.length > 0) 
	  chartWWeight5_18.series[0].remove(true); */
		//weught 5-18 without Percentile  growthchart start here 
			
		//BMI 5-18 Male growthchart Start here
			var chartBMI5_18 = new Highcharts.Chart({
			
				chart: {    
					renderTo: 'containerBMIGrowthChart'	
				},		
				
				xAxis: {			
					allowDecimals:false,
					startOnTick: true,
					endOnTick: true,
			
				min:ageMin,
				max:ageMax,
				gridLineWidth: 1,
					gridLineColor: 'lightgray',
					gridLineDashStyle: 'longdash',
				tickInterval:0.50,				
						title: {
							text: 'Age (Completed years)'
						},
						labels: {
								rotation: -70,
							align: 'right',
							style: {
								fontSize: '12px'
							}
			}
					},
					yAxis: {
							gridLineWidth: 1,
								gridLineColor: 'lightgray',
								gridLineDashStyle: 'longdash',
						title: {
							text: 'BMIs'
						},
				plotLines: [{
							value: 0,
							width: 1,
							color: '#F2F2F2'
						}],           
					tickInterval: 5,
					allowDecimals:true,
						min: 0,     
					max: 50		   			
					},
					
					plotOptions: {
						spline: {
							pointStart: 5.0,
							marker: {
								radius: 0,
								lineColor: '#666666',
								lineWidth: 1
							},
							animation:false,
						}				
					},
					animation: { enabled: false } ,
					legend: {
						layout: 'vertical',
						align: 'right',
						verticalAlign: 'top',
						borderWidth: 0,
						reversed: true,
						y:10,			
						width: 100,   
						itemMarginTop: 10,
						itemMarginBottom:10 
					},         
					exporting: { enabled: false }  ,
					tooltip: { headerFormat: '<b>{series.name}</b><br>', pointFormat: 'Years: <b>{point.display}<b><br>BMI : <b>{point.y:.2f}</b>' }, 
			});
			
				while (chartBMI5_18.series.length > 0) 
				chartBMI5_18.series[0].remove(true);                
			//BMI 5-18 Male growthchart Start here
	
			//BMI 5-18 without Percentile growthchart start here 
			/* var chartWBMI5_18 = new Highcharts.Chart({
				
				chart: {    
					renderTo: 'containerBMIGrowthChartPrint',
					// plotBorderWidth: 1,	
				},		
				   
				 xAxis: {			
					 allowDecimals:false,
					 startOnTick: true,
					 endOnTick: true,
		
				min:ageMinP,
				max:ageMaxP,
				gridLineWidth: 0,
					  gridLineColor: 'lightgray',
					  gridLineDashStyle: 'longdash',
				tickInterval:0.50,				
						title: {
							text: 'Age'
						},
						labels: {
								 rotation: -70,
							  align: 'right',
							  style: {
								 fontSize: '12px'
							 }
			 },
			 lineWidth: 1	,
				   lineColor:"black"  
					},
					  yAxis: {
							  gridLineWidth: 0,
								gridLineColor: 'lightgray',
								gridLineDashStyle: 'longdash',
						 title: {
							text: 'BMIs'
						},
				 plotLines: [{
							value: 0,
							width: 1,
							color: '#F2F2F2'
						}],           
					   tickInterval: 5,
					 allowDecimals:true,
						min: 0,     
					   max: 50,
					   lineWidth: 1	,
				   lineColor:"black"  
					   },
					   
					 plotOptions: {
						spline: {
							pointStart: 5.0,
							marker: {
								radius: 0,
								lineColor: '#666666',
								lineWidth: 1
							},
							animation:false,
						   }				
					   },
					   animation: { enabled: false } ,
					// legend: {
					//      layout: 'vertical',
					//     align: 'right',
					//     verticalAlign: 'top',
					//     borderWidth: 0,
					//     reversed: true,
					//     y:10,			
					//     width: 100,   
					//      itemMarginTop: 10,
					//     itemMarginBottom:10 
					// },   
					legend: false,      
					exporting: { enabled: false }  ,
					tooltip: { headerFormat: '<b>{series.name}</b><br>', pointFormat: 'Years: <b>{point.display}<b><br>BMI : <b>{point.y:.2f}</b>' }, 
			});
			
				  while (chartWBMI5_18.series.length > 0) 
				  chartWBMI5_18.series[0].remove(true); */
		//BMI 5-18 without Percentile  growthchart end here 
	
	//    Just Heigh chat design end here 

// total points fetch data condition wise end here
if(agefix < 5){//ends at 1444
	
	//Percentile data if conditaion start here
/* for boys */
if (value == 'Male') {
  //height 0-5 Male growthchart start here 
  chartHeight5_18.setTitle({ text: "Height For Male" }); 
         
  chartHeight5_18.addSeries({
		   type: 'scatter',
		   name: 'Percentile',
		   data: datavaluesAH,
		   marker: {
				   symbol: 'url(images/icon2.png)',
				   allowDecimals:true,
			   radius: 7,
			   enabled: true,
			   
		   },
		   animation: false
		   
	   });
	   chartHeight5_18.addSeries({
		   type: 'spline',
		   // color: '#FF0202',
		   name: '3', 
		   
  data:[
  [0,46.3],[0.6,63.6],[1,71.3],[1.6,77.2],[2,81.4],[2.1,82.1],[2.6,85.5],[3,89.1],[3.6,92.4],[4,95.4],[4.6,98.4],[5,101.2]       
  ],
  });      
  //            chart.series[1].remove();
  chartHeight5_18.addSeries({
		   type: 'spline',
		  name: '15',                
  data:[
  [0,47.9],[0.6,65.4],[1,73.3],[1.6,79.5],[2,83.9],[2.6,88.4],[3,92.2],[3.1,92.8],[3.2,93.4],[3.3,94],[3.4,94.6],[3.5,95.2],[4,99],[4.6,102.1],[5,105.2]
  ],
	   });
	   chartHeight5_18.addSeries({
		   type: 'spline',
		   name: '25',            
  data:[
  [0,48.6],[0.6,66.2],[1,74.1],[1.6,80.4],[2,85.1],[2.6,89.6],[3,93.6],[3.6,97.2],[4,100.5],[4.6,103.7],[5,106.8]
  ],
  });
  chartHeight5_18.addSeries({
		   type: 'spline',
		   name: '50',           
  data:[
  [0,49.9],[0.6,67.6],[1,75.7],[1.6,82.3],[2,87.1],[2.6,91.9],[3,96.1],[3.6,99.9],[4,103.3],[4.6,106.7],[5,110]
  ],
  });
  chartHeight5_18.addSeries({
		   type: 'spline',
			name: '75',            
  data:[
  [0,51.2],[0.6,69.1],[1,77.4],[1.6,84.1],[2,89.2],[2.6,94.2],[3.1,99.3],[3.6,102.5],[4,106.2],[4.6,109.6],[5,113.1]
  ],
	   });	
	   
	   chartHeight5_18.addSeries({
		   type: 'spline',
			name: '95',            
  data:[
  [0,53],[0.6,71.1],[1,79.7],[1.6,86.7],[2,92.1],[2.6,97.5],[3,102.2],[3.6,106.4],[4,110.2],[4.6,113.9],[5,117.6]
  ],
	   });		
	   chartHeight5_18.addSeries({
		   type: 'spline',
			name: '97', 
				   
  data:[
  [0,53.4],[0.6,71.6],[1,80.2],[1.6,87.3],[2,92.9],[2.6,98.3],[3,103.1],[3.6,107.3],[4,111.2],[4.6,115],[5,118.7]
  ],
	   });	
   //height 0-5 Male growthchart end here 

  //height 0-5 without Percentile growthchart start here 
  /* chartWHeight5_18.setTitle({ text: "Height VS Age" }); 
	   
  chartWHeight5_18.addSeries({
		   type: 'scatter',
		   name: 'Percentile',
		   data: datavaluesAH,
		   marker: {
				   symbol: 'url(images/icon2.png)',
				   allowDecimals:true,
			   radius: 7,
			   enabled: true,
			   
		   },
		   animation: false
		   
	   });
	   chartWHeight5_18.addSeries({
		   type: 'spline',
		   // color: '#FF0202',
		   name: '3', 
		   
  data:[
  [0,46.3],[0.6,63.6],[1,71.3],[1.6,77.2],[2,81.4],[2.1,82.1],[2.6,85.5],[3,89.1],[3.6,92.4],[4,95.4],[4.6,98.4],[5,101.2]       
  ],
  });      
  //            chart.series[1].remove();
  chartWHeight5_18.addSeries({
		   type: 'spline',
		  name: '15',                
  data:[
  [0,47.9],[0.6,65.4],[1,73.3],[1.6,79.5],[2,83.9],[2.6,88.4],[3,92.2],[3.1,92.8],[3.2,93.4],[3.3,94],[3.4,94.6],[3.5,95.2],[4,99],[4.6,102.1],[5,105.2]
  ],
	   });
	   chartWHeight5_18.addSeries({
		   type: 'spline',
		   name: '25',            
  data:[
  [0,48.6],[0.6,66.2],[1,74.1],[1.6,80.4],[2,85.1],[2.6,89.6],[3,93.6],[3.6,97.2],[4,100.5],[4.6,103.7],[5,106.8]
  ],
  });
  chartWHeight5_18.addSeries({
		   type: 'spline',
		   name: '50',           
  data:[
  [0,49.9],[0.6,67.6],[1,75.7],[1.6,82.3],[2,87.1],[2.6,91.9],[3,96.1],[3.6,99.9],[4,103.3],[4.6,106.7],[5,110]
  ],
  });
  chartWHeight5_18.addSeries({
		   type: 'spline',
			name: '75',            
  data:[
  [0,51.2],[0.6,69.1],[1,77.4],[1.6,84.1],[2,89.2],[2.6,94.2],[3.1,99.3],[3.6,102.5],[4,106.2],[4.6,109.6],[5,113.1]
  ],
	   });	
	   
	   chartWHeight5_18.addSeries({
		   type: 'spline',
			name: '95',            
  data:[
  [0,53],[0.6,71.1],[1,79.7],[1.6,86.7],[2,92.1],[2.6,97.5],[3,102.2],[3.6,106.4],[4,110.2],[4.6,113.9],[5,117.6]
  ],
	   });		
	   chartWHeight5_18.addSeries({
		   type: 'spline',
			name: '97', 
				   
  data:[
  [0,53.4],[0.6,71.6],[1,80.2],[1.6,87.3],[2,92.9],[2.6,98.3],[3,103.1],[3.6,107.3],[4,111.2],[4.6,115],[5,118.7]
  ],
	   });	 */
  //height 0-5 without Percentile growthchart end here 
  
   //Weight 0-5 Male growthchart Start here
   chartWeight5_18.setTitle({ text: "Weight For Male" }); 
				
   chartWeight5_18.addSeries({
			type: 'scatter',
			name: 'Percentile',
			data: datavaluesAW,
			marker: {
					symbol: 'url(images/icon2.png)',
					allowDecimals:true,
				radius: 7,
				enabled: true,
				
			},
			animation: false
			
		});
		chartWeight5_18.addSeries({
			type: 'spline',
			// color: '#FF0202',
			name: '3', 
			
   data:[
   [0,2.5],[0.6,6.4],[1,7.8],[1.6,8.9],[2,9.8],[2.6,10.7],[3,11.4],[3.6,12.2],[4,12.9],[4.6,13.6],[5,14.3]  
   ],
   });      
   //            chart.series[1].remove();
   chartWeight5_18.addSeries({
			type: 'spline',
		   name: '15',                
   data:[
   [0,2.9],[0.6,7.1],[1,8.6],[1.6,9.7],[2,10.8],[2.6,11.8],[3,12.7],[3.6,13.5],[4,14.3],[4.6,15.2],[5,16]
   ],
		});
		chartWeight5_18.addSeries({
			type: 'spline',
			name: '25',            
   data:[
   [0,3],[0.6,7.4],[1,9],[1.6,10.1],[2,11.3],[2.6,12.3],[3,13.2],[3.6,14.1],[4,15],[4.6,15.9],[5,16.7]
   ],
   });
   chartWeight5_18.addSeries({
			type: 'spline',
			name: '50',           
   data:[
   [0,3.3],[0.6,7.9],[1,9.6],[1.6,10.9],[2,12.2],[2.6,13.3],[3,14.3],[3.6,15.3],[4,16.3],[4.6,17.3],[5,18.3]
   ],
   });
   chartWeight5_18.addSeries({
			type: 'spline',
			 name: '75',            
   data:[
   [0,3.7],[0.6,8.5],[1,10.4],[1.6,11.8],[2,13.1],[2.6,14.4],[3,15.6],[3.6,16.7],[4,17.8],[4.6,19],[5,20.1]
   ],
		});	
		
		chartWeight5_18.addSeries({
			type: 'spline',
			 name: '95',            
   data:[
   [0,4.2],[0.6,9.5],[1,11.5],[1.6,13.1],[2,14.7],[2.6,16.2],[3,17.5],[3.6,18.9],[4,20.2],[4.6,21.6],[5,23]
   ],
		});		
		chartWeight5_18.addSeries({
			type: 'spline',
			 name: '97', 
					
   data:[
   [0,4.3],[0.6,9.7],[1,11.8],[1.6,13.5],[2,15.1],[2.6,16.6],[3,18],[3.6,19.4],[4,20.9],[4.6,22.3],[5,23.8]
   ],
		});
   //Weight 0-5 Male growthchart end here
  
  //weight 0-5 without Percentile growthchart start here 
  /* chartWWeight5_18 .setTitle({ text: "Weight  VS Age" }); 
				
  chartWWeight5_18 .addSeries({
		   type: 'scatter',
		   name: 'Percentile',
		   data: datavaluesAW,
		   marker: {
				   symbol: 'url(images/icon2.png)',
				   allowDecimals:true,
			   radius: 7,
			   enabled: true,
			   
		   },
		   animation: false
		   
	   });
	   chartWWeight5_18 .addSeries({
		   type: 'spline',
		   // color: '#FF0202',
		   name: '3', 
		   
  data:[
  [0,2.5],[0.6,6.4],[1,7.8],[1.6,8.9],[2,9.8],[2.6,10.7],[3,11.4],[3.6,12.2],[4,12.9],[4.6,13.6],[5,14.3]  
  ],
  });      
  //            chart.series[1].remove();
  chartWWeight5_18 .addSeries({
		   type: 'spline',
		  name: '15',                
  data:[
  [0,2.9],[0.6,7.1],[1,8.6],[1.6,9.7],[2,10.8],[2.6,11.8],[3,12.7],[3.6,13.5],[4,14.3],[4.6,15.2],[5,16]
  ],
	   });
	   chartWWeight5_18 .addSeries({
		   type: 'spline',
		   name: '25',            
  data:[
  [0,3],[0.6,7.4],[1,9],[1.6,10.1],[2,11.3],[2.6,12.3],[3,13.2],[3.6,14.1],[4,15],[4.6,15.9],[5,16.7]
  ],
  });
  chartWWeight5_18 .addSeries({
		   type: 'spline',
		   name: '50',           
  data:[
  [0,3.3],[0.6,7.9],[1,9.6],[1.6,10.9],[2,12.2],[2.6,13.3],[3,14.3],[3.6,15.3],[4,16.3],[4.6,17.3],[5,18.3]
  ],
  });
  chartWWeight5_18 .addSeries({
		   type: 'spline',
			name: '75',            
  data:[
  [0,3.7],[0.6,8.5],[1,10.4],[1.6,11.8],[2,13.1],[2.6,14.4],[3,15.6],[3.6,16.7],[4,17.8],[4.6,19],[5,20.1]
  ],
	   });	
	   
	   chartWWeight5_18 .addSeries({
		   type: 'spline',
			name: '95',            
  data:[
  [0,4.2],[0.6,9.5],[1,11.5],[1.6,13.1],[2,14.7],[2.6,16.2],[3,17.5],[3.6,18.9],[4,20.2],[4.6,21.6],[5,23]
  ],
	   });		
	   chartWWeight5_18 .addSeries({
		   type: 'spline',
			name: '97', 
				   
  data:[
  [0,4.3],[0.6,9.7],[1,11.8],[1.6,13.5],[2,15.1],[2.6,16.6],[3,18],[3.6,19.4],[4,20.9],[4.6,22.3],[5,23.8]
  ],
	   }); */		
   //weight 0-5 without Percentile growthchart end here 
  
  //BMI 0-5 Male growthchart Start here
  chartBMI5_18.setTitle({ text: "BMI For Male" }); 
				
  chartBMI5_18.addSeries({
		   type: 'scatter',
		   name: 'Percentile',
		   data: datavaluesAB,
		   marker: {
				   symbol: 'url(images/icon2.png)',
				   allowDecimals:true,
			   radius: 7,
			   enabled: true,
			   
		   },
		   animation: false
		   
	   });
	   chartBMI5_18.addSeries({
		   type: 'spline',
		   // color: '#FF0202',
		   name: '3', 
		   
  data:[
  [0,11.3],[0.6,14.9],[1,14.5],[1.6,14],[2,13.9],[2.6,13.7],[3,13.5],[3.6,13.3],[4,13.2],[4.6,13.1],[5,13]  
  ],
  });      
  //            chart.series[1].remove();
  chartBMI5_18.addSeries({
		   type: 'spline',
		  name: '15',                
  data:[
  [0,12.2],[0.6,15.9],[1,15.5],[1.6,14.9],[2,14.8],[2.6,14.6],[3,14.4],[3.6,14.2],[4,14.1],[4.6,14],[5,13.9]
  ],
	   });
	   chartBMI5_18.addSeries({
		   type: 'spline',
		   name: '25',            
  data:[
  [0,12.6],[0.6,16.4],[1,15.9],[1.6,15.3],[2,15.2],[2.6,15],[3,14.8],[3.6,14.6],[4,14.5],[4.6,14.4],[5,14.3]
  ],
  });
  chartBMI5_18.addSeries({
		   type: 'spline',
		   name: '50',           
  data:[
  [0,13.4],[0.6,17.3],[1,16.8],[1.6,16.1],[2,16],[2.6,15.8],[3,15.6],[3.6,15.4],[4,15.3],[4.6,15.3],[5,15.2]
  ],
  });
  chartBMI5_18.addSeries({
		   type: 'spline',
			name: '75',            
  data:[
  [0,14.3],[0.6,18.3],[1,17.7],[1.6,17],[2,16.9],[2.6,16.7],[3,16.5],[3.6,16.3],[4,16.2],[4.6,16.2],[5,16.1]
  ],
	   });	
	   
	   chartBMI5_18.addSeries({
		   type: 'spline',
			name: '95',            
  data:[
  [0,15.8],[0.6,19.9],[1,19.2],[1.6,18.5],[2,18.3],[2.6,18],[3,17.8],[3.6,17.7],[4,17.6],[4.6,17.6],[5,17.7]
  ],
	   });		
	   chartBMI5_18.addSeries({
		   type: 'spline',
			name: '97', 
				   
  data:[
  [0,16.1],[0.6,20.3],[1,19.6],[1.6,18.8],[2,18.7],[2.6,18.4],[3,18.2],[3.6,18],[4,18],[4.6,18],[5,18.1]
  ],
	   });
  //BMI 0-5 Male growthchart end here
  //BMI 0-5 without Percentile growthchart start here 
  chartWBMI5_18.setTitle({ text: "BMI VS Age" }); 
				
  chartWBMI5_18.addSeries({
	   type: 'scatter',
	   name: 'Percentile',
	   data: datavaluesAB,
	   marker: {
			   symbol: 'url(images/icon2.png)',
			   allowDecimals:true,
		   radius: 7,
		   enabled: true,
		   
	   },
	   animation: false
	   
   });
   chartWBMI5_18.addSeries({
	   type: 'spline',
	   // color: '#FF0202',
	   name: '3', 
	   
data:[
[0,11.3],[0.6,14.9],[1,14.5],[1.6,14],[2,13.9],[2.6,13.7],[3,13.5],[3.6,13.3],[4,13.2],[4.6,13.1],[5,13]  
],
});      
//            chart.series[1].remove();
chartWBMI5_18.addSeries({
	   type: 'spline',
	  name: '15',                
data:[
[0,12.2],[0.6,15.9],[1,15.5],[1.6,14.9],[2,14.8],[2.6,14.6],[3,14.4],[3.6,14.2],[4,14.1],[4.6,14],[5,13.9]
],
   });
   chartWBMI5_18.addSeries({
	   type: 'spline',
	   name: '25',            
data:[
[0,12.6],[0.6,16.4],[1,15.9],[1.6,15.3],[2,15.2],[2.6,15],[3,14.8],[3.6,14.6],[4,14.5],[4.6,14.4],[5,14.3]
],
});
chartWBMI5_18.addSeries({
	   type: 'spline',
	   name: '50',           
data:[
[0,13.4],[0.6,17.3],[1,16.8],[1.6,16.1],[2,16],[2.6,15.8],[3,15.6],[3.6,15.4],[4,15.3],[4.6,15.3],[5,15.2]
],
});
chartWBMI5_18.addSeries({
	   type: 'spline',
		name: '75',            
data:[
[0,14.3],[0.6,18.3],[1,17.7],[1.6,17],[2,16.9],[2.6,16.7],[3,16.5],[3.6,16.3],[4,16.2],[4.6,16.2],[5,16.1]
],
   });	
   
   chartWBMI5_18.addSeries({
	   type: 'spline',
		name: '95',            
data:[
[0,15.8],[0.6,19.9],[1,19.2],[1.6,18.5],[2,18.3],[2.6,18],[3,17.8],[3.6,17.7],[4,17.6],[4.6,17.6],[5,17.7]
],
   });		
   chartWBMI5_18.addSeries({
	   type: 'spline',
		name: '97', 
			   
data:[
[0,16.1],[0.6,20.3],[1,19.6],[1.6,18.8],[2,18.7],[2.6,18.4],[3,18.2],[3.6,18],[4,18],[4.6,18],[5,18.1]
],
   });	
  //BMI 0-5 without Percentile growthchart end here 
}
else if (value == 'Female'){
	//height 0-5 Male growthchart start here 
    chartHeight5_18.setTitle({ text: "Height For Female" });
        
    chartHeight5_18.addSeries({
             type: 'scatter',
             name: 'Percentile',
             data: datavaluesAH,
             marker: {
                     symbol: 'url(images/icon2.png)',
                 radius: 4
             },
             animation: false
         });
         chartHeight5_18.addSeries({
             type: 'spline',
             name: '3',  
             
    data:[
    [0,45.6],[0.6,61.5],[1,69.2],[1.6,75.2],[2,79.6],[2.6,84],[3,87.9],[3.6,91.4],[4,94.6],[4.6,97.6],[5,100.5]
    ],				          
    });      
    //            chart.series[1].remove();
    chartHeight5_18.addSeries({
             type: 'spline',
            name: '15',   
    data:[
    [0,47.2],[0.6,63.4],[1,71.3],[1.6,77.7],[2,82.4],[2.6,87],[3,91.1],[3.6,94.8],[4,98.3],[4.6,101.5],[5,104.5]
    ],			                
         });                      
         chartHeight5_18.addSeries({
             type: 'spline',
             name: '25',            
    data:[
    [0,47.9],[0.5,62.5],[1,72.3],[1.6,78.7],[2,83.5],[2.6,88.3],[3,92.5],[3.6,96.3],[4,99.8],[4.6,103.1],[5,106.2]
    ],
         });
         chartHeight5_18.addSeries({
             type: 'spline',
             name: '50',   
    data:[
    [0,49.1],[0.6,65.7],[1,74],[1.6,80.7],[2,85.7],[2.6,90.7],[3,95.1],[3.6,99],[4,102.7],[4.6,106.2],[5,109.4]
    ],        
         });
         chartHeight5_18.addSeries({
             type: 'spline',
              name: '75',            
    data:[
    [0,50.4],[0.6,67.3],[1,75.8],[1.6,82.7],[2,87.9],[2.6,93.1],[3,97.6],[3.6,101.8],[4,105.6],[4.6,109.2],[5,112.6]
    ],
         });		
         chartHeight5_18.addSeries({
             type: 'spline',
              name: '95',            
    data:[
    [0,52.2],[0.6,69.5],[1,78.3],[1.6,85.5],[2,91],[2.6,96.5],[3,101.3],[3.6,105.7],[4,109.8],[4.6,113.6],[5,117.2]
    ],
         });		
         chartHeight5_18.addSeries({
             type: 'spline',
              name: '97',            
    data:[
    [0,52.7],[0.6,70],[1,78.9],[1.6,86.2],[2,91.8],[2.6,97.3],[3,102.2],[3.6,106.7],[4,110.8],[4.6,114.7],[5,118.4]
    ],
         });	
	 //height 0-5 Male growthchart end here 

	//height 0-5 without Percentile growthchart start here 
    /* chartWHeight5_18.setTitle({ text: "Height VS Age" });
        
    chartWHeight5_18.addSeries({
             type: 'scatter',
             name: 'Percentile',
             data: datavaluesAH,
             marker: {
                     symbol: 'url(images/icon2.png)',
                 radius: 4
             },
             animation: false
         });
         chartWHeight5_18.addSeries({
             type: 'spline',
             name: '3',  
             
    data:[
    [0,45.6],[0.6,61.5],[1,69.2],[1.6,75.2],[2,79.6],[2.6,84],[3,87.9],[3.6,91.4],[4,94.6],[4.6,97.6],[5,100.5]
    ],				          
    });      
    //            chart.series[1].remove();
    chartWHeight5_18.addSeries({
             type: 'spline',
            name: '15',   
    data:[
    [0,47.2],[0.6,63.4],[1,71.3],[1.6,77.7],[2,82.4],[2.6,87],[3,91.1],[3.6,94.8],[4,98.3],[4.6,101.5],[5,104.5]
    ],			                
         });                      
         chartWHeight5_18.addSeries({
             type: 'spline',
             name: '25',            
    data:[
    [0,47.9],[0.5,62.5],[1,72.3],[1.6,78.7],[2,83.5],[2.6,88.3],[3,92.5],[3.6,96.3],[4,99.8],[4.6,103.1],[5,106.2]
    ],
         });
         chartWHeight5_18.addSeries({
             type: 'spline',
             name: '50',   
    data:[
    [0,49.1],[0.6,65.7],[1,74],[1.6,80.7],[2,85.7],[2.6,90.7],[3,95.1],[3.6,99],[4,102.7],[4.6,106.2],[5,109.4]
    ],        
         });
         chartWHeight5_18.addSeries({
             type: 'spline',
              name: '75',            
    data:[
    [0,50.4],[0.6,67.3],[1,75.8],[1.6,82.7],[2,87.9],[2.6,93.1],[3,97.6],[3.6,101.8],[4,105.6],[4.6,109.2],[5,112.6]
    ],
         });		
         chartWHeight5_18.addSeries({
             type: 'spline',
              name: '95',            
    data:[
    [0,52.2],[0.6,69.5],[1,78.3],[1.6,85.5],[2,91],[2.6,96.5],[3,101.3],[3.6,105.7],[4,109.8],[4.6,113.6],[5,117.2]
    ],
         });		
         chartWHeight5_18.addSeries({
             type: 'spline',
              name: '97',            
    data:[
    [0,52.7],[0.6,70],[1,78.9],[1.6,86.2],[2,91.8],[2.6,97.3],[3,102.2],[3.6,106.7],[4,110.8],[4.6,114.7],[5,118.4]
    ],
         }); */	
	//height 0-5 without Percentile growthchart end here 
	
	 //Weight 0-5 Male growthchart Start here
     chartWeight5_18.setTitle({ text: "Weight For Female" });
                 
     chartWeight5_18.addSeries({
              type: 'scatter',
              name: 'Percentile',
              data: datavaluesAW,
              marker: {
                      symbol: 'url(images/icon2.png)',
                  radius: 4
              },
              animation: false
          });
          chartWeight5_18.addSeries({
              type: 'spline',
              name: '3',  
              
data:[
 [0,2.4],[0.6,5.8],[1,7.1],[1.6,8.2],[2,9.2],[2.6,10.1],[3,11],[3.6,11.8],[4,12.5],[4.6,13.2],[5,14]
],				          
    });      
//            chart.series[1].remove();
chartWeight5_18.addSeries({
              type: 'spline',
             name: '15',   
data:[
 [0,2.8],[0.6,6.4],[1,7.9],[1.6,9],[2,10.1],[2.6,11.2],[3,12.1],[3.6,13.1],[4,14],[4.6,14.8],[5,15.7]
],			                
          });                      
          chartWeight5_18.addSeries({
              type: 'spline',
              name: '25',            
data:[
 [0,2.9],[0.6,6.7],[1,8.2],[1.6,9.4],[2,10.6],[2.6,11.7],[3,12.7],[3.6,13.7],[4,14.7],[4.6,15.6],[5,16.5]
],
          });
          chartWeight5_18.addSeries({
              type: 'spline',
              name: '50',   
data:[
 [0,3.2],[0.6,7.3],[1,8.9],[1.6,10.2],[2,11.5],[2.6,12.7],[3,13.9],[3.6,15],[4,16.1],[4.6,17.2],[5,18.2]
],        
          });
          chartWeight5_18.addSeries({
              type: 'spline',
               name: '75',            
data:[
 [0,3.6],[0.6,7.9],[1,9.7],[1.6,11.1],[2,12.5],[2.6,13.8],[3,15.1],[3.6,16.4],[4,17.7],[4.6,18.9],[5,20.2]
],
          });		
          chartWeight5_18.addSeries({
              type: 'spline',
               name: '95',            
data:[
 [0,4],[0.6,8.9],[1,11],[1.6,12.6],[2,14.2],[2.6,15.7],[3,17.3],[3.6,18.8],[4,20.4],[4.6,22],[5,23.5]
],
          });		
          chartWeight5_18.addSeries({
              type: 'spline',
               name: '97',            
data:[
 [0,4.2],[0.6,9.2],[1,11.3],[1.6,13],[2,14.6],[2.6,16.2],[3,17.8],[3.6,19.5],[4,21.1],[4.6,22.8],[5,24.4]
],
          });	
	 //Weight 0-5 Male growthchart end here
	
	//weight 0-5 without Percentile growthchart start here 
    /* chartWWeight5_18 .setTitle({ text: "Weight  VS Age" });
                 
    chartWWeight5_18 .addSeries({
             type: 'scatter',
             name: 'Percentile',
             data: datavaluesAW,
             marker: {
                     symbol: 'url(images/icon2.png)',
                 radius: 4
             },
             animation: false
         });
         chartWWeight5_18 .addSeries({
             type: 'spline',
             name: '3',  
             
data:[
[0,2.4],[0.6,5.8],[1,7.1],[1.6,8.2],[2,9.2],[2.6,10.1],[3,11],[3.6,11.8],[4,12.5],[4.6,13.2],[5,14]
],				          
   });      
//            chart.series[1].remove();
chartWWeight5_18 .addSeries({
             type: 'spline',
            name: '15',   
data:[
[0,2.8],[0.6,6.4],[1,7.9],[1.6,9],[2,10.1],[2.6,11.2],[3,12.1],[3.6,13.1],[4,14],[4.6,14.8],[5,15.7]
],			                
         });                      
         chartWWeight5_18 .addSeries({
             type: 'spline',
             name: '25',            
data:[
[0,2.9],[0.6,6.7],[1,8.2],[1.6,9.4],[2,10.6],[2.6,11.7],[3,12.7],[3.6,13.7],[4,14.7],[4.6,15.6],[5,16.5]
],
         });
         chartWWeight5_18 .addSeries({
             type: 'spline',
             name: '50',   
data:[
[0,3.2],[0.6,7.3],[1,8.9],[1.6,10.2],[2,11.5],[2.6,12.7],[3,13.9],[3.6,15],[4,16.1],[4.6,17.2],[5,18.2]
],        
         });
         chartWWeight5_18 .addSeries({
             type: 'spline',
              name: '75',            
data:[
[0,3.6],[0.6,7.9],[1,9.7],[1.6,11.1],[2,12.5],[2.6,13.8],[3,15.1],[3.6,16.4],[4,17.7],[4.6,18.9],[5,20.2]
],
         });		
         chartWWeight5_18 .addSeries({
             type: 'spline',
              name: '95',            
data:[
[0,4],[0.6,8.9],[1,11],[1.6,12.6],[2,14.2],[2.6,15.7],[3,17.3],[3.6,18.8],[4,20.4],[4.6,22],[5,23.5]
],
         });		
         chartWWeight5_18 .addSeries({
             type: 'spline',
              name: '97',            
data:[
[0,4.2],[0.6,9.2],[1,11.3],[1.6,13],[2,14.6],[2.6,16.2],[3,17.8],[3.6,19.5],[4,21.1],[4.6,22.8],[5,24.4]
],
         }); */	
	 //weight 0-5 without Percentile growthchart end here 
	
	//BMI 0-5 Male growthchart Start here
    chartBMI5_18.setTitle({ text: "BMI For Female" });
                 
    chartBMI5_18.addSeries({
             type: 'scatter',
             name: 'Percentile',
             data: datavaluesAB,
             marker: {
                     symbol: 'url(images/icon2.png)',
                 radius: 4
             },
             animation: false
         });
         chartBMI5_18.addSeries({
             type: 'spline',
             name: '3',  
             
data:[
[0,11.2],[0.6,14.3],[1,13.9],[1.6,13.4],[2,13.5],[2.6,13.3],[3,13.2],[3.6,13.1],[4,12.9],[4.6,12.9],[5,12.8]
],				          
   });      
//            chart.series[1].remove();
chartBMI5_18.addSeries({
             type: 'spline',
            name: '15',   
data:[
[0,12.1],[0.6,15.4],[1,15],[1.6,14.4],[2,14.4],[2.6,14.3],[3,14.1],[3.6,14],[4,13.9],[4.6,13.9],[5,13.8]
],			                
         });                      
         chartBMI5_18.addSeries({
             type: 'spline',
             name: '25',            
data:[
[0,12.5],[0.6,15.9],[1,15.4],[1.6,14.8],[2,14.8],[2.6,14.7],[3,14.5],[3.6,14.4],[4,14.4],[4.6,14.3],[5,14.3]
],
         });
         chartBMI5_18.addSeries({
             type: 'spline',
             name: '50',   
data:[
[0,13.3],[0.6,16.9],[1,16.4],[1.6,15.7],[2,15.7],[2.6,15.5],[3,15.4],[3.6,15.3],[4,15.3],[4.6,15.3],[5,15.3]
],        
         });
         chartBMI5_18.addSeries({
             type: 'spline',
              name: '75',            
data:[
[0,14.2],[0.6,18],[1,17.4],[1.6,16.7],[2,16.6],[2.6,16.5],[3,16.3],[3.6,16.3],[4,16.3],[4.6,16.3],[5,16.3]
],
         });		
         chartBMI5_18.addSeries({
             type: 'spline',
              name: '95',            
data:[
[0,15.5],[0.6,19.6],[1,19],[1.6,18.2],[2,18.1],[2.6,17.9],[3,17.8],[3.6,17.8],[4,17.9],[4.6,18],[5,18.1]
],
         });		
         chartBMI5_18.addSeries({
             type: 'spline',
              name: '97',            
data:[
[0,15.9],[0.6,20.1],[1,19.4],[1.6,18.6],[2,18.5],[2.6,18.3],[3,18.2],[3.6,18.2],[4,18.3],[4.6,18.4],[5,18.6]
],
         });
	//BMI 0-5 Male growthchart end here
	//BMI 0-5 without Percentile growthchart start here 
	chartWBMI5_18.setTitle({ text: "BMI VS Age" });
                 
    chartWBMI5_18.addSeries({
                                 type: 'scatter',
                                 name: 'Percentile',
                                 data: datavaluesAB,
                                 marker: {
                                         symbol: 'url(images/icon2.png)',
                                     radius: 4
                                 },
                                 animation: false
                             });
                             chartWBMI5_18.addSeries({
                                 type: 'spline',
                                 name: '3',  
                                 
                 data:[
                    [0,11.2],[0.6,14.3],[1,13.9],[1.6,13.4],[2,13.5],[2.6,13.3],[3,13.2],[3.6,13.1],[4,12.9],[4.6,12.9],[5,12.8]
                 ],				          
                       });      
                 //            chart.series[1].remove();
                 chartWBMI5_18.addSeries({
                                 type: 'spline',
                                name: '15',   
                 data:[
                    [0,12.1],[0.6,15.4],[1,15],[1.6,14.4],[2,14.4],[2.6,14.3],[3,14.1],[3.6,14],[4,13.9],[4.6,13.9],[5,13.8]
                 ],			                
                             });                      
                             chartWBMI5_18.addSeries({
                                 type: 'spline',
                                 name: '25',            
                 data:[
                    [0,12.5],[0.6,15.9],[1,15.4],[1.6,14.8],[2,14.8],[2.6,14.7],[3,14.5],[3.6,14.4],[4,14.4],[4.6,14.3],[5,14.3]
                 ],
                             });
                             chartWBMI5_18.addSeries({
                                 type: 'spline',
                                 name: '50',   
                 data:[
                    [0,13.3],[0.6,16.9],[1,16.4],[1.6,15.7],[2,15.7],[2.6,15.5],[3,15.4],[3.6,15.3],[4,15.3],[4.6,15.3],[5,15.3]
                 ],        
                             });
                             chartWBMI5_18.addSeries({
                                 type: 'spline',
                                  name: '75',            
                 data:[
                    [0,14.2],[0.6,18],[1,17.4],[1.6,16.7],[2,16.6],[2.6,16.5],[3,16.3],[3.6,16.3],[4,16.3],[4.6,16.3],[5,16.3]
                 ],
                             });		
                             chartWBMI5_18.addSeries({
                                 type: 'spline',
                                  name: '95',            
                 data:[
                    [0,15.5],[0.6,19.6],[1,19],[1.6,18.2],[2,18.1],[2.6,17.9],[3,17.8],[3.6,17.8],[4,17.9],[4.6,18],[5,18.1]
                 ],
                             });		
                             chartWBMI5_18.addSeries({
                                 type: 'spline',
                                  name: '97',            
                 data:[
                    [0,15.9],[0.6,20.1],[1,19.4],[1.6,18.6],[2,18.5],[2.6,18.3],[3,18.2],[3.6,18.2],[4,18.3],[4.6,18.4],[5,18.6]
                 ],
                             });	
	//BMI 0-5 without Percentile growthchart end here 
}
else{

}
 //Percentile data if conditaion end here
	}
	else if(agefix <= 18){
		//Percentile data if conditaion start here
	
	/* for boys */
	if (value == 'Male') {	
		 
		 //height 5-18 Male growthchart start here 
		 chartHeight5_18.setTitle({ text: "Height For Male" }); 
	
		 chartHeight5_18.addSeries({
			 type: 'scatter',
			 name: 'Percentile',
			 data: datavaluesAH,
			 marker: {
					 symbol: 'url(images/icon2.png)',
				 radius: 4
			 },
			 animation: false
		 });
		 chartHeight5_18.addSeries({
			 type: 'spline',
			 name: '3',            
	data:[
	[5.0,99.0],[5.6,101.6],[6.0,104.2],[6.6,106.8],[7.0,109.3],[7.6,111.8],[8.0,114.3],[8.6,116.7],[9.0,119.0],[9.6,121.3],[10.0,123.6],[10.6,125.9],[11.0,128.2],[11.6,130.7],[12.0,133.2],[12.6,135.7],[13.0,138.3],[13.6,140.9],[14.0,143.4],[14.6,145.8],[15.0,148.0],[15.6,150.0],[16.0,151.8],[16.6,153.4],[17.0,155.0],[17.6,156.6],[18.0,158.1]
	],
	});      
	//            chart.series[1].remove();
	chartHeight5_18.addSeries({
			 type: 'spline',
			name: '10',                
	data:[
	[5,102.3],[5.5,105],[6,107.7],[6.5,110.4],[7,113],[7.5,115.7],[8,118.2],[8.5,120.8],[9,123.2],[9.5,125.6],[10,128.1],[10.5,130.5],[11,133],[11.5,135.6],[12,138.3],[12.5,141],[13,143.7],[13.5,146.4],[14,149],[14.5,151.5],[15,153.7],[15.5,155.7],[16,157.4],[16.5,159.1],[17,160.6],[17.5,162.1],[18,163.6]
	],
		 });
		 chartHeight5_18.addSeries({
			 type: 'spline',
			 name: '25',            
	data:[
	[5,105.6],[5.5,108.4],[6,111.2],[6.5,114],[7,116.8],[7.5,119.6],[8,122.3],[8.5,124.9],[9,127.5],[9.5,130],[10,132.6],[10.5,135.2],[11,137.8],[11.5,140.6],[12,143.3],[12.5,146.2],[13,149],[13.5,151.8],[14,154.5],[14.5,157],[15,159.2],[15.5,161.2],[16,162.9],[16.5,164.5],[17,165.9],[17.5,167.3],[18,168.7]
	],
	});
	chartHeight5_18.addSeries({
			 type: 'spline',
			 name: '50',           
	data:[
	[5,108.9],[5.5,111.9],[6,114.8],[6.5,117.8],[7,120.7],[7.5,123.5],[8,126.4],[8.5,129.1],[9,131.8],[9.5,134.5],[10,137.2],[10.5,139.9],[11,142.7],[11.5,145.5],[12,148.4],[12.5,151.4],[13,154.3],[13.5,157.2],[14,159.9],[14.5,162.3],[15,164.5],[15.5,166.5],[16,168.1],[16.5,169.6],[17,171],[17.5,172.3],[18,173.6]
	],
	});
	chartHeight5_18.addSeries({
			 type: 'spline',
			  name: '75',            
	data:[
	[5,112.4],[5.5,115.4],[6,118.5],[6.5,121.6],[7,124.6],[7.5,127.6],[8,130.5],[8.5,133.4],[9,136.3],[9.5,139.1],[10,141.9],[10.5,144.7],[11,147.6],[11.5,150.5],[12,153.5],[12.5,156.5],[13,159.5],[13.5,162.4],[14,165.1],[14.5,167.6],[15,169.7],[15.5,171.6],[16,173.1],[16.5,174.5],[17,175.8],[17.5,177],[18,178.2]
	],
		 });	
		 
		 chartHeight5_18.addSeries({
			 type: 'spline',
			  name: '90',            
	data:[
	[5,115.9],[5.5,119],[6,122.2],[6.5,125.4],[7,128.6],[7.5,131.7],[8,134.8],[8.5,137.8],[9,140.7],[9.5,143.7],[10,146.6],[10.5,149.5],[11,152.5],[11.5,155.6],[12,158.6],[12.5,161.7],[13,164.7],[13.5,167.6],[14,170.3],[14.5,172.7],[15,174.8],[15.5,176.5],[16,178],[16.5,179.3],[17,180.4],[17.5,181.5],[18,182.5]
	],
		 });		
		 chartHeight5_18.addSeries({
			 type: 'spline',
			  name: '97',            
	data:[
	[5,119.4],[5.5,122.7],[6,126],[6.5,129.3],[7,132.6],[7.5,135.9],[8,139.1],[8.5,142.2],[9,145.3],[9.5,148.3],[10,151.4],[10.5,154.4],[11,157.5],[11.5,160.6],[12,163.7],[12.5,166.8],[13,169.9],[13.5,172.7],[14,175.4],[14.5,177.7],[15,179.7],[15.5,181.4],[16,182.7],[16.5,183.8],[17,184.8],[17.5,185.8],[18,186.7]
	],
		 });		
	 
	 //height 5-18 Male growthchart end here 
	//height 5-18 without Percentile growthchart start here 
	/* chartWHeight5_18.setTitle({ text: "Height  VS Age" }); 
	
	chartWHeight5_18.addSeries({
		 type: 'scatter',
		 name: 'Percentile',
		 data: datavaluesAH,
		 marker: {
				 symbol: 'url(images/icon2.png)',
			 radius: 4
		 },
		 animation: false
	 });
	chartWHeight5_18.addSeries({
		 type: 'spline',
		 name: '3',            
	data:[
	[5.0,99.0],[5.6,101.6],[6.0,104.2],[6.6,106.8],[7.0,109.3],[7.6,111.8],[8.0,114.3],[8.6,116.7],[9.0,119.0],[9.6,121.3],[10.0,123.6],[10.6,125.9],[11.0,128.2],[11.6,130.7],[12.0,133.2],[12.6,135.7],[13.0,138.3],[13.6,140.9],[14.0,143.4],[14.6,145.8],[15.0,148.0],[15.6,150.0],[16.0,151.8],[16.6,153.4],[17.0,155.0],[17.6,156.6],[18.0,158.1]
	],
	});      
	//            chart.series[1].remove();
	chartWHeight5_18.addSeries({
		 type: 'spline',
		name: '10',                
	data:[
	[5,102.3],[5.5,105],[6,107.7],[6.5,110.4],[7,113],[7.5,115.7],[8,118.2],[8.5,120.8],[9,123.2],[9.5,125.6],[10,128.1],[10.5,130.5],[11,133],[11.5,135.6],[12,138.3],[12.5,141],[13,143.7],[13.5,146.4],[14,149],[14.5,151.5],[15,153.7],[15.5,155.7],[16,157.4],[16.5,159.1],[17,160.6],[17.5,162.1],[18,163.6]
	],
	 });
	chartWHeight5_18.addSeries({
		 type: 'spline',
		 name: '25',            
	data:[
	[5,105.6],[5.5,108.4],[6,111.2],[6.5,114],[7,116.8],[7.5,119.6],[8,122.3],[8.5,124.9],[9,127.5],[9.5,130],[10,132.6],[10.5,135.2],[11,137.8],[11.5,140.6],[12,143.3],[12.5,146.2],[13,149],[13.5,151.8],[14,154.5],[14.5,157],[15,159.2],[15.5,161.2],[16,162.9],[16.5,164.5],[17,165.9],[17.5,167.3],[18,168.7]
	],
	});
	chartWHeight5_18.addSeries({
		 type: 'spline',
		 name: '50',           
	data:[
	[5,108.9],[5.5,111.9],[6,114.8],[6.5,117.8],[7,120.7],[7.5,123.5],[8,126.4],[8.5,129.1],[9,131.8],[9.5,134.5],[10,137.2],[10.5,139.9],[11,142.7],[11.5,145.5],[12,148.4],[12.5,151.4],[13,154.3],[13.5,157.2],[14,159.9],[14.5,162.3],[15,164.5],[15.5,166.5],[16,168.1],[16.5,169.6],[17,171],[17.5,172.3],[18,173.6]
	],
	});
	chartWHeight5_18.addSeries({
		 type: 'spline',
		  name: '75',            
	data:[
	[5,112.4],[5.5,115.4],[6,118.5],[6.5,121.6],[7,124.6],[7.5,127.6],[8,130.5],[8.5,133.4],[9,136.3],[9.5,139.1],[10,141.9],[10.5,144.7],[11,147.6],[11.5,150.5],[12,153.5],[12.5,156.5],[13,159.5],[13.5,162.4],[14,165.1],[14.5,167.6],[15,169.7],[15.5,171.6],[16,173.1],[16.5,174.5],[17,175.8],[17.5,177],[18,178.2]
	],
	 });	
	 
	chartWHeight5_18.addSeries({
		 type: 'spline',
		  name: '90',            
	data:[
	[5,115.9],[5.5,119],[6,122.2],[6.5,125.4],[7,128.6],[7.5,131.7],[8,134.8],[8.5,137.8],[9,140.7],[9.5,143.7],[10,146.6],[10.5,149.5],[11,152.5],[11.5,155.6],[12,158.6],[12.5,161.7],[13,164.7],[13.5,167.6],[14,170.3],[14.5,172.7],[15,174.8],[15.5,176.5],[16,178],[16.5,179.3],[17,180.4],[17.5,181.5],[18,182.5]
	],
	 });		
	chartWHeight5_18.addSeries({
		 type: 'spline',
		  name: '97',            
	data:[
	[5,119.4],[5.5,122.7],[6,126],[6.5,129.3],[7,132.6],[7.5,135.9],[8,139.1],[8.5,142.2],[9,145.3],[9.5,148.3],[10,151.4],[10.5,154.4],[11,157.5],[11.5,160.6],[12,163.7],[12.5,166.8],[13,169.9],[13.5,172.7],[14,175.4],[14.5,177.7],[15,179.7],[15.5,181.4],[16,182.7],[16.5,183.8],[17,184.8],[17.5,185.8],[18,186.7]
	],
	 }); */		
	
	//height 5-18 without Percentile growthchart end here 
	
	 //Weight 5-18 Male growthchart Start here
	 chartWeight5_18.setTitle({ text: "Weight For Male" }); 
	
	//            if(chart.series.length>=2)
	//          chart.series[1].remove();
	chartWeight5_18.addSeries({
	   type: 'scatter',
	   name: 'Percentile',
	   data: datavaluesAW,
	   marker: {
			   symbol: 'url(images/icon2.png)',
		   radius: 4
	   },
	   animation: false
	});
	chartWeight5_18.addSeries({
	   type: 'spline',
	   name: '3',            
	data:[
	[5,13.2],[5.5,13.8],[6,14.5],[6.5,15.3],[7,16],[7.5,16.7],[8,17.5],[8.5,18.3],[9,19.1],[9.5,19.9],[10,20.7],[10.5,21.6],[11,22.6],[11.5,23.8],[12,24.9],[12.5,26.1],[13,27.5],[13.5,29],[14,30.7],[14.5,32.6],[15,34.5],[15.5,36.1],[16,37.5],[16.5,38.7],[17,39.8],[17.5,40.8],[18,41.8]
	],
	});      
	//            chart.series[1].remove();
	chartWeight5_18.addSeries({
	   type: 'spline',
	  name: '10',                
	data:[
	[5,14.3],[5.5,15],[6,15.8],[6.5,16.8],[7,17.6],[7.5,18.5],[8,19.5],[8.5,20.5],[9,21.5],[9.5,22.4],[10,23.5],[10.5,24.6],[11,25.9],[11.5,27.3],[12,28.7],[12.5,30.2],[13,31.8],[13.5,33.6],[14,35.5],[14.5,37.7],[15,39.8],[15.5,41.6],[16,43.1],[16.5,44.4],[17,45.6],[17.5,46.7],[18,47.7]
	],
	});
	chartWeight5_18.addSeries({
	   type: 'spline',
	   name: '25',            
	data:[
	[5,15.6],[5.5,16.5],[6,17.4],[6.5,18.6],[7,19.6],[7.5,20.7],[8,21.9],[8.5,23.2],[9,24.3],[9.5,25.6],[10,26.9],[10.5,28.3],[11,29.8],[11.5,31.6],[12,33.3],[12.5,35.1],[13,37],[13.5,39.1],[14,41.3],[14.5,43.7],[15,45.9],[15.5,47.9],[16,49.5],[16.5,50.9],[17,52.1],[17.5,53.2],[18,54.3]
	],
	});
	chartWeight5_18.addSeries({
	   type: 'spline',
	   name: '50',           
	data:[
	[5,17.1],[5.5,18.2],[6,19.3],[6.5,20.7],[7,21.9],[7.5,23.3],[8,24.8],[8.5,26.4],[9,27.9],[9.5,29.4],[10,31.1],[10.5,32.8],[11,34.7],[11.5,36.9],[12,39],[12.5,41.2],[13,43.3],[13.5,45.7],[14,48.2],[14.5,50.8],[15,53.1],[15.5,55.2],[16,56.8],[16.5,58.2],[17,59.5],[17.5,60.6],[18,61.6]
	],
	});
	chartWeight5_18.addSeries({
	   type: 'spline',
		name: '75',            
	data:[
	[5,19],[5.5,20.3],[6,21.7],[6.5,23.3],[7,24.9],[7.5,26.6],[8,28.5],[8.5,30.5],[9,32.3],[9.5,34.3],[10,36.3],[10.5,38.5],[11,40.9],[11.5,43.5],[12,46],[12.5,48.6],[13,51.1],[13.5,53.8],[14,56.4],[14.5,59.1],[15,61.6],[15.5,63.6],[16,65.2],[16.5,66.6],[17,67.8],[17.5,68.7],[18,69.7]
	],
	});	
	
	chartWeight5_18.addSeries({
	   type: 'spline',
		name: '90',            
	data:[
	[5,21.3],[5.5,22.9],[6,24.6],[6.5,26.6],[7,28.6],[7.5,30.8],[8,33.2],[8.5,35.7],[9,38],[9.5,40.5],[10,43],[10.5,45.8],[11,48.7],[11.5,51.8],[12,54.8],[12.5,57.8],[13,60.7],[13.5,63.6],[14,66.3],[14.5,69.1],[15,71.5],[15.5,73.4],[16,74.8],[16.5,76.1],[17,77.1],[17.5,77.8],[18,78.6]
	],
	});		
	chartWeight5_18.addSeries({
	   type: 'spline',
		name: '97',            
	data:[
	[5,24.2],[5.5,26.1],[6,28.3],[6.5,30.8],[7,33.4],[7.5,36.2],[8,39.4],[8.5,42.6],[9,45.5],[9.5,48.6],[10,51.8],[10.5,55.2],[11,58.7],[11.5,62.5],[12,66.1],[12.5,69.5],[13,72.6],[13.5,75.6],[14,78.3],[14.5,80.9],[15,83.1],[15.5,84.7],[16,85.8],[16.5,86.8],[17,87.5],[17.5,88],[18,88.4]
	],
	});		
	
	//Weight 5-18 Male growthchart end here
	
	//weight 5-18 without Percentile growthchart start here 
	/* chartWWeight5_18.setTitle({ text: "Weight  VS Age" }); 
	chartWWeight5_18.addSeries({
	 type: 'scatter',
	 name: 'Percentile',
	 data: datavaluesAW,
	 marker: {
			 symbol: 'url(images/icon2.png)',
		 radius: 4
	 },
	 animation: false
	});
	chartWWeight5_18.addSeries({
	 type: 'spline',
	 name: '3',            
	data:[
	[5,13.2],[5.5,13.8],[6,14.5],[6.5,15.3],[7,16],[7.5,16.7],[8,17.5],[8.5,18.3],[9,19.1],[9.5,19.9],[10,20.7],[10.5,21.6],[11,22.6],[11.5,23.8],[12,24.9],[12.5,26.1],[13,27.5],[13.5,29],[14,30.7],[14.5,32.6],[15,34.5],[15.5,36.1],[16,37.5],[16.5,38.7],[17,39.8],[17.5,40.8],[18,41.8]
	],
	});      
	//            chart.series[1].remove();
	chartWWeight5_18.addSeries({
	 type: 'spline',
	name: '10',                
	data:[
	[5,14.3],[5.5,15],[6,15.8],[6.5,16.8],[7,17.6],[7.5,18.5],[8,19.5],[8.5,20.5],[9,21.5],[9.5,22.4],[10,23.5],[10.5,24.6],[11,25.9],[11.5,27.3],[12,28.7],[12.5,30.2],[13,31.8],[13.5,33.6],[14,35.5],[14.5,37.7],[15,39.8],[15.5,41.6],[16,43.1],[16.5,44.4],[17,45.6],[17.5,46.7],[18,47.7]
	],
	});
	chartWWeight5_18.addSeries({
	 type: 'spline',
	 name: '25',            
	data:[
	[5,15.6],[5.5,16.5],[6,17.4],[6.5,18.6],[7,19.6],[7.5,20.7],[8,21.9],[8.5,23.2],[9,24.3],[9.5,25.6],[10,26.9],[10.5,28.3],[11,29.8],[11.5,31.6],[12,33.3],[12.5,35.1],[13,37],[13.5,39.1],[14,41.3],[14.5,43.7],[15,45.9],[15.5,47.9],[16,49.5],[16.5,50.9],[17,52.1],[17.5,53.2],[18,54.3]
	],
	});
	chartWWeight5_18.addSeries({
	 type: 'spline',
	 name: '50',           
	data:[
	[5,17.1],[5.5,18.2],[6,19.3],[6.5,20.7],[7,21.9],[7.5,23.3],[8,24.8],[8.5,26.4],[9,27.9],[9.5,29.4],[10,31.1],[10.5,32.8],[11,34.7],[11.5,36.9],[12,39],[12.5,41.2],[13,43.3],[13.5,45.7],[14,48.2],[14.5,50.8],[15,53.1],[15.5,55.2],[16,56.8],[16.5,58.2],[17,59.5],[17.5,60.6],[18,61.6]
	],
	});
	chartWWeight5_18.addSeries({
	 type: 'spline',
	  name: '75',            
	data:[
	[5,19],[5.5,20.3],[6,21.7],[6.5,23.3],[7,24.9],[7.5,26.6],[8,28.5],[8.5,30.5],[9,32.3],[9.5,34.3],[10,36.3],[10.5,38.5],[11,40.9],[11.5,43.5],[12,46],[12.5,48.6],[13,51.1],[13.5,53.8],[14,56.4],[14.5,59.1],[15,61.6],[15.5,63.6],[16,65.2],[16.5,66.6],[17,67.8],[17.5,68.7],[18,69.7]
	],
	});	
	
	chartWWeight5_18.addSeries({
	 type: 'spline',
	  name: '90',            
	data:[
	[5,21.3],[5.5,22.9],[6,24.6],[6.5,26.6],[7,28.6],[7.5,30.8],[8,33.2],[8.5,35.7],[9,38],[9.5,40.5],[10,43],[10.5,45.8],[11,48.7],[11.5,51.8],[12,54.8],[12.5,57.8],[13,60.7],[13.5,63.6],[14,66.3],[14.5,69.1],[15,71.5],[15.5,73.4],[16,74.8],[16.5,76.1],[17,77.1],[17.5,77.8],[18,78.6]
	],
	});		
	chartWWeight5_18.addSeries({
	 type: 'spline',
	  name: '97',            
	data:[
	[5,24.2],[5.5,26.1],[6,28.3],[6.5,30.8],[7,33.4],[7.5,36.2],[8,39.4],[8.5,42.6],[9,45.5],[9.5,48.6],[10,51.8],[10.5,55.2],[11,58.7],[11.5,62.5],[12,66.1],[12.5,69.5],[13,72.6],[13.5,75.6],[14,78.3],[14.5,80.9],[15,83.1],[15.5,84.7],[16,85.8],[16.5,86.8],[17,87.5],[17.5,88],[18,88.4]
	],
	});	 */
	//weight 5-18 without Percentile growthchart end here 
	
	//BMI 5-18 Male growthchart Start here
	chartBMI5_18.setTitle({ text: "BMI For Male" }); 
	
	chartBMI5_18.addSeries({
		  type: 'scatter',
		  name: 'Percentile',
		  data: datavaluesAB,
		  marker: {
				  symbol: 'url(images/icon2.png)',
			  radius: 4
		  },
		  animation: false
	  });
	  chartBMI5_18.addSeries({
		  type: 'spline',
		  name: '3',            
	data:[
	[5,12.1],[5.5,12.2],[6,12.2],[6.5,12.3],[7,12.3],[7.5,12.4],[8,12.5],[8.5,12.6],[9,12.7],[9.5,12.8],[10,12.9],[10.5,13],[11,13.1],[11.5,13.2],[12,13.3],[12.5,13.5],[13,13.6],[13.5,13.7],[14,13.8],[14.5,14],[15,14.2],[15.5,14.4],[16,14.6],[16.5,14.9],[17,15.1],[17.5,15.4],[18,15.6]
	],
	});      
	//            chart.series[1].remove();
	  chartBMI5_18.addSeries({
		  type: 'spline',
		 name: '5',                
	data:[
	[5,12.4],[5.5,12.4],[6,12.5],[6.5,12.5],[7,12.6],[7.5,12.7],[8,12.8],[8.5,12.9],[9,13],[9.5,13.1],[10,13.2],[10.5,13.3],[11,13.5],[11.5,13.6],[12,13.8],[12.5,13.9],[13,14],[13.5,14.2],[14,14.3],[14.5,14.5],[15,14.7],[15.5,14.9],[16,15.1],[16.5,15.4],[17,15.6],[17.5,15.9],[18,16.2]
	],
	  });
	  chartBMI5_18.addSeries({
		  type: 'spline',
		  name: '10',            
	data:[
	[5,12.8],[5.5,12.9],[6,12.9],[6.5,13],[7,13.1],[7.5,13.2],[8,13.3],[8.5,13.4],[9,13.5],[9.5,13.7],[10,13.8],[10.5,14],[11,14.1],[11.5,14.3],[12,14.5],[12.5,14.6],[13,14.8],[13.5,14.9],[14,15.1],[14.5,15.3],[15,15.5],[15.5,15.8],[16,16],[16.5,16.3],[17,16.6],[17.5,16.8],[18,17.1]
	],
	});
	  chartBMI5_18.addSeries({
		  type: 'spline',
		  name: '25',           
	data:[
	[5,13.6],[5.5,13.7],[6,13.7],[6.5,13.8],[7,13.9],[7.5,14.1],[8,14.2],[8.5,14.4],[9,14.5],[9.5,14.7],[10,14.9],[10.5,15.1],[11,15.4],[11.5,15.6],[12,15.8],[12.5,16],[13,16.3],[13.5,16.5],[14,16.7],[14.5,16.9],[15,17.2],[15.5,17.4],[16,17.7],[16.5,18],[17,18.3],[17.5,18.6],[18,18.9]
	],
	});
	  chartBMI5_18.addSeries({
		  type: 'spline',
		   name: '50',            
	data:[
	[5,14.7],[5.5,14.8],[6,14.9],[6.5,15],[7,15.1],[7.5,15.3],[8,15.5],[8.5,15.7],[9,15.9],[9.5,16.2],[10,16.4],[10.5,16.7],[11,17],[11.5,17.3],[12,17.7],[12.5,17.9],[13,18.2],[13.5,18.5],[14,18.7],[14.5,19],[15,19.3],[15.5,19.6],[16,19.9],[16.5,20.2],[17,20.5],[17.5,20.8],[18,21.1]
	],
	  });	
	  
	  chartBMI5_18.addSeries({
		  type: 'spline',
		   name: '23',            
	data:[
	[5,15.7],[5.5,15.8],[6,16],[6.5,16.1],[7,16.3],[7.5,16.5],[8,16.7],[8.5,17],[9,17.3],[9.5,17.6],[10,18],[10.5,18.3],[11,18.7],[11.5,19.1],[12,19.5],[12.5,19.8],[13,20.2],[13.5,20.5],[14,20.8],[14.5,21.1],[15,21.4],[15.5,21.7],[16,22],[16.5,22.4],[17,22.6],[17.5,22.9],[18,23.2]
	],
	  });		
	  chartBMI5_18.addSeries({
		  type: 'spline',
		   name: '27',            
	data:[
	[5,17.5],[5.5,17.6],[6,17.8],[6.5,18],[7,18.2],[7.5,18.5],[8,18.8],[8.5,19.2],[9,19.6],[9.5,20.1],[10,20.5],[10.5,21],[11,21.5],[11.5,22.1],[12,22.6],[12.5,23],[13,23.4],[13.5,23.8],[14,24.2],[14.5,24.5],[15,24.9],[15.5,25.2],[16,25.5],[16.5,25.8],[17,26],[17.5,26.3],[18,26.6]
	],
	  });		
	
	//BMI 5-18 Male growthchart end here
	//BMI 5-18 without Percentile growthchart start here 
	/* chartWBMI5_18.setTitle({ text: "BMI VS Age" }); 
	   
	chartWBMI5_18.addSeries({
		  type: 'scatter',
		  name: 'Percentile',
		  data: datavaluesAB,
		  marker: {
				  symbol: 'url(images/icon2.png)',
			  radius: 4
		  },
		  animation: false
	  });
	  chartWBMI5_18.addSeries({
		  type: 'spline',
		  name: '3',            
	data:[
	[5,12.1],[5.5,12.2],[6,12.2],[6.5,12.3],[7,12.3],[7.5,12.4],[8,12.5],[8.5,12.6],[9,12.7],[9.5,12.8],[10,12.9],[10.5,13],[11,13.1],[11.5,13.2],[12,13.3],[12.5,13.5],[13,13.6],[13.5,13.7],[14,13.8],[14.5,14],[15,14.2],[15.5,14.4],[16,14.6],[16.5,14.9],[17,15.1],[17.5,15.4],[18,15.6]
	],
	});      
	//            chart.series[1].remove();
	  chartWBMI5_18.addSeries({
		  type: 'spline',
		 name: '5',                
	data:[
	[5,12.4],[5.5,12.4],[6,12.5],[6.5,12.5],[7,12.6],[7.5,12.7],[8,12.8],[8.5,12.9],[9,13],[9.5,13.1],[10,13.2],[10.5,13.3],[11,13.5],[11.5,13.6],[12,13.8],[12.5,13.9],[13,14],[13.5,14.2],[14,14.3],[14.5,14.5],[15,14.7],[15.5,14.9],[16,15.1],[16.5,15.4],[17,15.6],[17.5,15.9],[18,16.2]
	],
	  });
	  chartWBMI5_18.addSeries({
		  type: 'spline',
		  name: '10',            
	data:[
	[5,12.8],[5.5,12.9],[6,12.9],[6.5,13],[7,13.1],[7.5,13.2],[8,13.3],[8.5,13.4],[9,13.5],[9.5,13.7],[10,13.8],[10.5,14],[11,14.1],[11.5,14.3],[12,14.5],[12.5,14.6],[13,14.8],[13.5,14.9],[14,15.1],[14.5,15.3],[15,15.5],[15.5,15.8],[16,16],[16.5,16.3],[17,16.6],[17.5,16.8],[18,17.1]
	],
	});
	  chartWBMI5_18.addSeries({
		  type: 'spline',
		  name: '25',           
	data:[
	[5,13.6],[5.5,13.7],[6,13.7],[6.5,13.8],[7,13.9],[7.5,14.1],[8,14.2],[8.5,14.4],[9,14.5],[9.5,14.7],[10,14.9],[10.5,15.1],[11,15.4],[11.5,15.6],[12,15.8],[12.5,16],[13,16.3],[13.5,16.5],[14,16.7],[14.5,16.9],[15,17.2],[15.5,17.4],[16,17.7],[16.5,18],[17,18.3],[17.5,18.6],[18,18.9]
	],
	});
	  chartWBMI5_18.addSeries({
		  type: 'spline',
		   name: '50',            
	data:[
	[5,14.7],[5.5,14.8],[6,14.9],[6.5,15],[7,15.1],[7.5,15.3],[8,15.5],[8.5,15.7],[9,15.9],[9.5,16.2],[10,16.4],[10.5,16.7],[11,17],[11.5,17.3],[12,17.7],[12.5,17.9],[13,18.2],[13.5,18.5],[14,18.7],[14.5,19],[15,19.3],[15.5,19.6],[16,19.9],[16.5,20.2],[17,20.5],[17.5,20.8],[18,21.1]
	],
	  });	
	  
	  chartWBMI5_18.addSeries({
		  type: 'spline',
		   name: '23',            
	data:[
	[5,15.7],[5.5,15.8],[6,16],[6.5,16.1],[7,16.3],[7.5,16.5],[8,16.7],[8.5,17],[9,17.3],[9.5,17.6],[10,18],[10.5,18.3],[11,18.7],[11.5,19.1],[12,19.5],[12.5,19.8],[13,20.2],[13.5,20.5],[14,20.8],[14.5,21.1],[15,21.4],[15.5,21.7],[16,22],[16.5,22.4],[17,22.6],[17.5,22.9],[18,23.2]
	],
	  });		
	  chartWBMI5_18.addSeries({
		  type: 'spline',
		   name: '27',            
	data:[
	[5,17.5],[5.5,17.6],[6,17.8],[6.5,18],[7,18.2],[7.5,18.5],[8,18.8],[8.5,19.2],[9,19.6],[9.5,20.1],[10,20.5],[10.5,21],[11,21.5],[11.5,22.1],[12,22.6],[12.5,23],[13,23.4],[13.5,23.8],[14,24.2],[14.5,24.5],[15,24.9],[15.5,25.2],[16,25.5],[16.5,25.8],[17,26],[17.5,26.3],[18,26.6]
	],
	  }); */	
	//BMI 5-18 without Percentile growthchart end here 
	 } 
	else if (value == 'Female') {
	//height 5-18 Female growthchart end here 
	 
	 chartHeight5_18.addSeries({
			 type: 'scatter',
			 name: 'Percentile',
			 data: datavaluesAH,
			 marker: {
					 symbol: 'url(images/icon2.png)',
				 radius: 4
			 },
			 animation: false
		 });
		 chartHeight5_18.addSeries({
			 type: 'spline',
			 name: '3',  
	data:[
	[5,97.2],[5.5,99.8],[6,102.3],[6.5,104.9],[7,107.4],[7.5,110],[8,112.6],[8.5,115.2],[9,117.8],[9.5,120.5],[10,123.3],[10.5,126.1],[11,128.8],[11.5,131.5],[12,134],[12.5,136.3],[13,138.2],[13.5,139.9],[14,141.3],[14.5,142.4],[15,143.3],[15.5,144.1],[16,144.7],[16.5,145.2],[17,145.7],[17.5,146.2],[18,146.6]
	],				          
	});      
	//            chart.series[1].remove();
	chartHeight5_18.addSeries({
			 type: 'spline',
			name: '10',   
	data:[
	[5,100.5],[5.5,103.2],[6,106],[6.5,108.7],[7,111.4],[7.5,114.1],[8,116.8],[8.5,119.6],[9,122.4],[9.5,125.2],[10,128.1],[10.5,130.9],[11,133.7],[11.5,136.4],[12,138.9],[12.5,141.1],[13,142.9],[13.5,144.5],[14,145.8],[14.5,146.8],[15,147.5],[15.5,148.1],[16,148.6],[16.5,149.1],[17,149.5],[17.5,149.8],[18,150.2]
	],			                
		 });                      
		 chartHeight5_18.addSeries({
			 type: 'spline',
			 name: '25',            
	data:[
	[5,103.9],[5.5,106.8],[6,109.7],[6.5,112.5],[7,115.4],[7.5,118.2],[8,121.1],[8.5,124],[9,126.9],[9.5,129.9],[10,132.8],[10.5,135.7],[11,138.6],[11.5,141.2],[12,143.7],[12.5,145.8],[13,147.6],[13.5,149.1],[14,150.2],[14.5,151.1],[15,151.8],[15.5,152.3],[16,152.7],[16.5,153.1],[17,153.4],[17.5,153.6],[18,153.9]
	],
		 });
		 chartHeight5_18.addSeries({
			 type: 'spline',
			 name: '50',   
	data:[
	[5,107.5],[5.5,110.5],[6,113.5],[6.5,116.5],[7,119.4],[7.5,122.4],[8,125.4],[8.5,128.4],[9,131.4],[9.5,134.4],[10,137.4],[10.5,140.4],[11,143.3],[11.5,145.9],[12,148.4],[12.5,150.5],[13,152.2],[13.5,153.6],[14,154.7],[14.5,155.5],[15,156.1],[15.5,156.6],[16,156.9],[16.5,157.2],[17,157.4],[17.5,157.6],[18,157.8]
	],        
		 });
		 chartHeight5_18.addSeries({
			 type: 'spline',
			  name: '75',            
	data:[
	[5,111.3],[5.5,114.4],[6,117.4],[6.5,120.5],[7,123.5],[7.5,126.6],[8,129.6],[8.5,132.7],[9,135.8],[9.5,138.9],[10,142],[10.5,145],[11,147.9],[11.5,150.6],[12,153],[12.5,155.1],[13,156.8],[13.5,158.2],[14,159.2],[14.5,160],[15,160.5],[15.5,160.9],[16,161.2],[16.5,161.4],[17,161.6],[17.5,161.7],[18,161.9]
	],
		 });		
		 chartHeight5_18.addSeries({
			 type: 'spline',
			  name: '90',            
	data:[
	[5,115.2],[5.5,118.3],[6,121.5],[6.5,124.6],[7,127.7],[7.5,130.8],[8,133.9],[8.5,137],[9,140.2],[9.5,143.3],[10,146.4],[10.5,149.5],[11,152.4],[11.5,155.1],[12,157.5],[12.5,159.6],[13,161.3],[13.5,162.7],[14,163.7],[14.5,164.5],[15,165],[15.5,165.3],[16,165.6],[16.5,165.7],[17,165.9],[17.5,166],[18,166.1]
	],
		 });		
		 chartHeight5_18.addSeries({
			 type: 'spline',
			  name: '97',            
	data:[
	[5,119.3],[5.5,122.5],[6,125.6],[6.5,128.7],[7,131.9],[7.5,135],[8,138.1],[8.5,141.3],[9,144.5],[9.5,147.6],[10,150.8],[10.5,153.9],[11,156.8],[11.5,159.6],[12,162],[12.5,164.1],[13,165.9],[13.5,167.2],[14,168.2],[14.5,169],[15,169.5],[15.5,169.8],[16,170.1],[16.5,170.2],[17,170.4],[17.5,170.5],[18,170.6]
	],
		 });		
	//height 5-18 Female growthchart end here 
	
	//height 5-18 without Percentile growthchart start here 
	/* chartWHeight5_18.setTitle({ text: "Height VS Age" });
	chartWHeight5_18.addSeries({
		   type: 'scatter',
		   name: 'Percentile',
		   data: datavaluesAH,
		   marker: {
				   symbol: 'url(images/icon2.png)',
			   radius: 4
		   },
		   animation: false
	   });
	  chartWHeight5_18.addSeries({
		   type: 'spline',
		   name: '3',  
	data:[
	[5,97.2],[5.5,99.8],[6,102.3],[6.5,104.9],[7,107.4],[7.5,110],[8,112.6],[8.5,115.2],[9,117.8],[9.5,120.5],[10,123.3],[10.5,126.1],[11,128.8],[11.5,131.5],[12,134],[12.5,136.3],[13,138.2],[13.5,139.9],[14,141.3],[14.5,142.4],[15,143.3],[15.5,144.1],[16,144.7],[16.5,145.2],[17,145.7],[17.5,146.2],[18,146.6]
	],				          
	});      
	//            chart.series[1].remove();
	  chartWHeight5_18.addSeries({
		   type: 'spline',
		  name: '10',   
	data:[
	[5,100.5],[5.5,103.2],[6,106],[6.5,108.7],[7,111.4],[7.5,114.1],[8,116.8],[8.5,119.6],[9,122.4],[9.5,125.2],[10,128.1],[10.5,130.9],[11,133.7],[11.5,136.4],[12,138.9],[12.5,141.1],[13,142.9],[13.5,144.5],[14,145.8],[14.5,146.8],[15,147.5],[15.5,148.1],[16,148.6],[16.5,149.1],[17,149.5],[17.5,149.8],[18,150.2]
	],			                
	   });                      
	  chartWHeight5_18.addSeries({
		   type: 'spline',
		   name: '25',            
	data:[
	[5,103.9],[5.5,106.8],[6,109.7],[6.5,112.5],[7,115.4],[7.5,118.2],[8,121.1],[8.5,124],[9,126.9],[9.5,129.9],[10,132.8],[10.5,135.7],[11,138.6],[11.5,141.2],[12,143.7],[12.5,145.8],[13,147.6],[13.5,149.1],[14,150.2],[14.5,151.1],[15,151.8],[15.5,152.3],[16,152.7],[16.5,153.1],[17,153.4],[17.5,153.6],[18,153.9]
	],
	   });
	  chartWHeight5_18.addSeries({
		   type: 'spline',
		   name: '50',   
	data:[
	[5,107.5],[5.5,110.5],[6,113.5],[6.5,116.5],[7,119.4],[7.5,122.4],[8,125.4],[8.5,128.4],[9,131.4],[9.5,134.4],[10,137.4],[10.5,140.4],[11,143.3],[11.5,145.9],[12,148.4],[12.5,150.5],[13,152.2],[13.5,153.6],[14,154.7],[14.5,155.5],[15,156.1],[15.5,156.6],[16,156.9],[16.5,157.2],[17,157.4],[17.5,157.6],[18,157.8]
	],        
	   });
	  chartWHeight5_18.addSeries({
		   type: 'spline',
			name: '75',            
	data:[
	[5,111.3],[5.5,114.4],[6,117.4],[6.5,120.5],[7,123.5],[7.5,126.6],[8,129.6],[8.5,132.7],[9,135.8],[9.5,138.9],[10,142],[10.5,145],[11,147.9],[11.5,150.6],[12,153],[12.5,155.1],[13,156.8],[13.5,158.2],[14,159.2],[14.5,160],[15,160.5],[15.5,160.9],[16,161.2],[16.5,161.4],[17,161.6],[17.5,161.7],[18,161.9]
	],
	   });		
	  chartWHeight5_18.addSeries({
		   type: 'spline',
			name: '90',            
	data:[
	[5,115.2],[5.5,118.3],[6,121.5],[6.5,124.6],[7,127.7],[7.5,130.8],[8,133.9],[8.5,137],[9,140.2],[9.5,143.3],[10,146.4],[10.5,149.5],[11,152.4],[11.5,155.1],[12,157.5],[12.5,159.6],[13,161.3],[13.5,162.7],[14,163.7],[14.5,164.5],[15,165],[15.5,165.3],[16,165.6],[16.5,165.7],[17,165.9],[17.5,166],[18,166.1]
	],
	   });		
	  chartWHeight5_18.addSeries({
		   type: 'spline',
			name: '97',            
	data:[
	[5,119.3],[5.5,122.5],[6,125.6],[6.5,128.7],[7,131.9],[7.5,135],[8,138.1],[8.5,141.3],[9,144.5],[9.5,147.6],[10,150.8],[10.5,153.9],[11,156.8],[11.5,159.6],[12,162],[12.5,164.1],[13,165.9],[13.5,167.2],[14,168.2],[14.5,169],[15,169.5],[15.5,169.8],[16,170.1],[16.5,170.2],[17,170.4],[17.5,170.5],[18,170.6]
	],
	   }); */	
	//height 5-18 without Percentile growthchart end here 
	
	//Weight 5-18 Female growthchart Start here
	chartWeight5_18.setTitle({ text: "Weight For Female" });
	 
	 chartWeight5_18.addSeries({
			  type: 'scatter',
			  name: 'Percentile',
			  data: datavaluesAW,
			  marker: {
					  symbol: 'url(images/icon2.png)',
				  radius: 4
			  },
			  animation: false
		  });
		  chartWeight5_18.addSeries({
			  type: 'spline',
			  name: '3',  
	data:[
	[5,12.3],[5.5,13],[6,13.7],[6.5,14.4],[7,15.1],[7.5,15.9],[8,16.7],[8.5,17.5],[9,18.5],[9.5,19.5],[10,20.7],[10.5,22],[11,23.3],[11.5,24.8],[12,26.2],[12.5,27.6],[13,28.9],[13.5,30.2],[14,31.3],[14.5,32.3],[15,33.1],[15.5,34],[16,34.7],[16.5,35.5],[17,36.2],[17.5,36.9],[18,37.6]
	],				          
	});      
	//            chart.series[1].remove();
		  chartWeight5_18.addSeries({
			  type: 'spline',
			 name: '10',   
	data:[
	[5,13.4],[5.5,14.3],[6,15.1],[6.5,15.9],[7,16.8],[7.5,17.7],[8,18.7],[8.5,19.7],[9,20.9],[9.5,22.1],[10,23.5],[10.5,25.1],[11,26.7],[11.5,28.4],[12,30],[12.5,31.6],[13,33.1],[13.5,34.4],[14,35.6],[14.5,36.6],[15,37.5],[15.5,38.3],[16,39.1],[16.5,39.8],[17,40.5],[17.5,41.1],[18,41.8]
	],			                
		  });                      
		  chartWeight5_18.addSeries({
			  type: 'spline',
			  name: '25',            
	data:[
	[5,14.8],[5.5,15.7],[6,16.7],[6.5,17.7],[7,18.7],[7.5,19.9],[8,21.1],[8.5,22.3],[9,23.7],[9.5,25.3],[10,26.9],[10.5,28.8],[11,30.7],[11.5,32.6],[12,34.5],[12.5,36.3],[13,37.9],[13.5,39.4],[14,40.6],[14.5,41.7],[15,42.5],[15.5,43.3],[16,44],[16.5,44.7],[17,45.3],[17.5,46],[18,46.6]
	],
		  });
		  chartWeight5_18.addSeries({
			  type: 'spline',
			  name: '50',   
	data:[
	[5,16.4],[5.5,17.6],[6,18.7],[6.5,19.9],[7,21.2],[7.5,22.5],[8,24],[8.5,25.5],[9,27.2],[9.5,29],[10,31],[10.5,33.2],[11,35.4],[11.5,37.6],[12,39.8],[12.5,41.8],[13,43.6],[13.5,45.1],[14,46.4],[14.5,47.5],[15,48.4],[15.5,49.1],[16,49.7],[16.5,50.3],[17,50.9],[17.5,51.5],[18,52]
	],        
		  });
		  chartWeight5_18.addSeries({
			  type: 'spline',
			   name: '75',            
	data:[
	[5,18.5],[5.5,19.9],[6,21.3],[6.5,22.7],[7,24.2],[7.5,25.9],[8,27.6],[8.5,29.5],[9,31.5],[9.5,33.6],[10,36],[10.5,38.4],[11,41],[11.5,43.6],[12,46],[12.5,48.2],[13,50.2],[13.5,51.8],[14,53.2],[14.5,54.3],[15,55.1],[15.5,55.8],[16,56.3],[16.5,56.9],[17,57.3],[17.5,57.8],[18,58.2]
	],
		  });		
		  chartWeight5_18.addSeries({
			  type: 'spline',
			   name: '90',            
	data:[
	[5,21.3],[5.5,22.9],[6,24.6],[6.5,26.3],[7,28.2],[7.5,30.1],[8,32.2],[8.5,34.4],[9,36.7],[9.5,39.3],[10,42],[10.5,44.8],[11,47.7],[11.5,50.6],[12,53.4],[12.5,55.8],[13,57.9],[13.5,59.7],[14,61.1],[14.5,62.2],[15,62.9],[15.5,63.5],[16,64],[16.5,64.4],[17,64.7],[17.5,65],[18,65.3]
	],
		  });		
		  chartWeight5_18.addSeries({
			  type: 'spline',
			   name: '97',            
	data:[
	[5,25],[5.5,27],[6,29.1],[6.5,31.2],[7,33.4],[7.5,35.7],[8,38.1],[8.5,40.7],[9,43.4],[9.5,46.3],[10,49.4],[10.5,52.6],[11,55.9],[11.5,59.1],[12,62.1],[12.5,64.8],[13,67.1],[13.5,69],[14,70.4],[14.5,71.4],[15,72.1],[15.5,72.5],[16,72.8],[16.5,73.1],[17,73.3],[17.5,73.4],[18,73.5]
	],
		  });		
	
	//Weight 5-18 Female growthchart end here
	
	//Weight 5-18 without Percentile growthchart start here 
	/* chartWWeight5_18.setTitle({ text: "Weight VS Age" });
	chartWWeight5_18.addSeries({
	type: 'scatter',
	name: 'Percentile',
	data: datavaluesAW,
	marker: {
			symbol: 'url(images/icon2.png)',
		radius: 4
	},
	animation: false
	});
	chartWWeight5_18.addSeries({
	type: 'spline',
	name: '3',  
	data:[
	[5,12.3],[5.5,13],[6,13.7],[6.5,14.4],[7,15.1],[7.5,15.9],[8,16.7],[8.5,17.5],[9,18.5],[9.5,19.5],[10,20.7],[10.5,22],[11,23.3],[11.5,24.8],[12,26.2],[12.5,27.6],[13,28.9],[13.5,30.2],[14,31.3],[14.5,32.3],[15,33.1],[15.5,34],[16,34.7],[16.5,35.5],[17,36.2],[17.5,36.9],[18,37.6]
	],				          
	});      
	//            chart.series[1].remove();
	chartWWeight5_18.addSeries({
	type: 'spline',
	name: '10',   
	data:[
	[5,13.4],[5.5,14.3],[6,15.1],[6.5,15.9],[7,16.8],[7.5,17.7],[8,18.7],[8.5,19.7],[9,20.9],[9.5,22.1],[10,23.5],[10.5,25.1],[11,26.7],[11.5,28.4],[12,30],[12.5,31.6],[13,33.1],[13.5,34.4],[14,35.6],[14.5,36.6],[15,37.5],[15.5,38.3],[16,39.1],[16.5,39.8],[17,40.5],[17.5,41.1],[18,41.8]
	],			                
	});                      
	chartWWeight5_18.addSeries({
	type: 'spline',
	name: '25',            
	data:[
	[5,14.8],[5.5,15.7],[6,16.7],[6.5,17.7],[7,18.7],[7.5,19.9],[8,21.1],[8.5,22.3],[9,23.7],[9.5,25.3],[10,26.9],[10.5,28.8],[11,30.7],[11.5,32.6],[12,34.5],[12.5,36.3],[13,37.9],[13.5,39.4],[14,40.6],[14.5,41.7],[15,42.5],[15.5,43.3],[16,44],[16.5,44.7],[17,45.3],[17.5,46],[18,46.6]
	],
	});
	chartWWeight5_18.addSeries({
	type: 'spline',
	name: '50',   
	data:[
	[5,16.4],[5.5,17.6],[6,18.7],[6.5,19.9],[7,21.2],[7.5,22.5],[8,24],[8.5,25.5],[9,27.2],[9.5,29],[10,31],[10.5,33.2],[11,35.4],[11.5,37.6],[12,39.8],[12.5,41.8],[13,43.6],[13.5,45.1],[14,46.4],[14.5,47.5],[15,48.4],[15.5,49.1],[16,49.7],[16.5,50.3],[17,50.9],[17.5,51.5],[18,52]
	],        
	});
	chartWWeight5_18.addSeries({
	type: 'spline',
	 name: '75',            
	data:[
	[5,18.5],[5.5,19.9],[6,21.3],[6.5,22.7],[7,24.2],[7.5,25.9],[8,27.6],[8.5,29.5],[9,31.5],[9.5,33.6],[10,36],[10.5,38.4],[11,41],[11.5,43.6],[12,46],[12.5,48.2],[13,50.2],[13.5,51.8],[14,53.2],[14.5,54.3],[15,55.1],[15.5,55.8],[16,56.3],[16.5,56.9],[17,57.3],[17.5,57.8],[18,58.2]
	],
	});		
	chartWWeight5_18.addSeries({
	type: 'spline',
	 name: '90',            
	data:[
	[5,21.3],[5.5,22.9],[6,24.6],[6.5,26.3],[7,28.2],[7.5,30.1],[8,32.2],[8.5,34.4],[9,36.7],[9.5,39.3],[10,42],[10.5,44.8],[11,47.7],[11.5,50.6],[12,53.4],[12.5,55.8],[13,57.9],[13.5,59.7],[14,61.1],[14.5,62.2],[15,62.9],[15.5,63.5],[16,64],[16.5,64.4],[17,64.7],[17.5,65],[18,65.3]
	],
	});		
	chartWWeight5_18.addSeries({
	type: 'spline',
	 name: '97',            
	data:[
	[5,25],[5.5,27],[6,29.1],[6.5,31.2],[7,33.4],[7.5,35.7],[8,38.1],[8.5,40.7],[9,43.4],[9.5,46.3],[10,49.4],[10.5,52.6],[11,55.9],[11.5,59.1],[12,62.1],[12.5,64.8],[13,67.1],[13.5,69],[14,70.4],[14.5,71.4],[15,72.1],[15.5,72.5],[16,72.8],[16.5,73.1],[17,73.3],[17.5,73.4],[18,73.5]
	],
	});	 */
	//weight 5-18 without Percentile growthchart end here 
	
	//BMI 5-18 Female growthchart Start here
	chartBMI5_18.setTitle({ text: "BMI For Female" });
	chartBMI5_18.addSeries({
			 type: 'scatter',
			 name: 'Percentile',
			 data: datavaluesAB,
			 marker: {
					 symbol: 'url(images/icon2.png)',
				 radius: 4
			 },
			 animation: false
		 });
		 chartBMI5_18.addSeries({
			 type: 'spline',
			 name: '3',  
	data:[
	[5,11.9],[5.5,11.9],[6,12],[6.5,12.1],[7,12.1],[7.5,12.2],[8,12.3],[8.5,12.3],[9,12.4],[9.5,12.5],[10,12.7],[10.5,12.8],[11,13],[11.5,13.2],[12,13.4],[12.5,13.7],[13,13.9],[13.5,14.1],[14,14.3],[14.5,14.5],[15,14.7],[15.5,14.9],[16,15],[16.5,15.2],[17,15.4],[17.5,15.5],[18,15.7]
	],				          
	});      
	//            chart.series[1].remove();
		 chartBMI5_18.addSeries({
			 type: 'spline',
			name: '5',   
	data:[
	[5,12.1],[5.5,12.2],[6,12.2],[6.5,12.3],[7,12.4],[7.5,12.5],[8,12.6],[8.5,12.7],[9,12.8],[9.5,12.9],[10,13.1],[10.5,13.2],[11,13.4],[11.5,13.7],[12,13.9],[12.5,14.2],[13,14.4],[13.5,14.6],[14,14.9],[14.5,15.1],[15,15.2],[15.5,15.4],[16,15.6],[16.5,15.8],[17,16],[17.5,16.1],[18,16.3]
	],			                
		 });                      
		 chartBMI5_18.addSeries({
			 type: 'spline',
			 name: '10',            
	data:[
	[5,12.5],[5.5,12.6],[6,12.7],[6.5,12.8],[7,12.8],[7.5,12.9],[8,13.1],[8.5,13.2],[9,13.3],[9.5,13.5],[10,13.7],[10.5,13.9],[11,14.1],[11.5,14.4],[12,14.7],[12.5,15],[13,15.2],[13.5,15.5],[14,15.7],[14.5,16],[15,16.1],[15.5,16.3],[16,16.5],[16.5,16.7],[17,16.9],[17.5,17.1],[18,17.3]
	],
		 });
		 chartBMI5_18.addSeries({
			 type: 'spline',
			 name: '25',   
	data:[
	[5,13.3],[5.5,13.4],[6,13.5],[6.5,13.6],[7,13.7],[7.5,13.9],[8,14],[8.5,14.2],[9,14.4],[9.5,14.6],[10,14.9],[10.5,15.2],[11,15.5],[11.5,15.8],[12,16.1],[12.5,16.5],[13,16.8],[13.5,17.1],[14,17.3],[14.5,17.6],[15,17.8],[15.5,18],[16,18.2],[16.5,18.4],[17,18.6],[17.5,18.7],[18,18.9]
	],        
		 });
		 chartBMI5_18.addSeries({
			 type: 'spline',
			  name: '50',            
	data:[
	[5,14.3],[5.5,14.4],[6,14.5],[6.5,14.7],[7,14.9],[7.5,15.1],[8,15.3],[8.5,15.6],[9,15.8],[9.5,16.1],[10,16.5],[10.5,16.8],[11,17.2],[11.5,17.6],[12,18],[12.5,18.4],[13,18.8],[13.5,19.1],[14,19.4],[14.5,19.7],[15,19.9],[15.5,20.1],[16,20.3],[16.5,20.4],[17,20.6],[17.5,20.8],[18,21]
	],
		 });		
		 chartBMI5_18.addSeries({
			 type: 'spline',
			  name: '23',            
	data:[
	[5,15.5],[5.5,15.7],[6,15.9],[6.5,16.1],[7,16.4],[7.5,16.6],[8,16.9],[8.5,17.2],[9,17.6],[9.5,18],[10,18.4],[10.5,18.8],[11,19.3],[11.5,19.8],[12,20.2],[12.5,20.7],[13,21.1],[13.5,21.5],[14,21.8],[14.5,22],[15,22.3],[15.5,22.4],[16,22.6],[16.5,22.8],[17,22.9],[17.5,23.1],[18,23.2]
	],
		 });		
		 chartBMI5_18.addSeries({
			 type: 'spline',
			  name: '27',            
	data:[
	[5,18],[5.5,18.3],[6,18.6],[6.5,18.9],[7,19.3],[7.5,19.7],[8,20.1],[8.5,20.5],[9,21],[9.5,21.4],[10,21.9],[10.5,22.5],[11,23],[11.5,23.6],[12,24.1],[12.5,24.7],[13,25.2],[13.5,25.6],[14,25.9],[14.5,26.2],[15,26.3],[15.5,26.4],[16,26.5],[16.5,26.6],[17,26.7],[17.5,26.7],[18,26.8]
	],
		 });
	//BMI 5-18 Female growthchart end here
	//BMI 5-18 without Percentile growthchart start here 
	/* chartWBMI5_18.setTitle({ text: "BMI VS Age" }); */
	
	/* Same value calculation */	
	
		/* chartWBMI5_18.addSeries({
				 type: 'scatter',
				 name: 'Percentile',
				 data: datavaluesAB,
				 marker: {
						 symbol: 'url(images/icon2.png)',
					 radius: 4
				 },
				 animation: false
			 });
			 chartWBMI5_18.addSeries({
				 type: 'spline',
				 name: '3',  
	data:[
	 [5,11.9],[5.5,11.9],[6,12],[6.5,12.1],[7,12.1],[7.5,12.2],[8,12.3],[8.5,12.3],[9,12.4],[9.5,12.5],[10,12.7],[10.5,12.8],[11,13],[11.5,13.2],[12,13.4],[12.5,13.7],[13,13.9],[13.5,14.1],[14,14.3],[14.5,14.5],[15,14.7],[15.5,14.9],[16,15],[16.5,15.2],[17,15.4],[17.5,15.5],[18,15.7]
	],				          
	   });      
	//            chart.series[1].remove();
			 chartWBMI5_18.addSeries({
				 type: 'spline',
				name: '5',   
	data:[
	 [5,12.1],[5.5,12.2],[6,12.2],[6.5,12.3],[7,12.4],[7.5,12.5],[8,12.6],[8.5,12.7],[9,12.8],[9.5,12.9],[10,13.1],[10.5,13.2],[11,13.4],[11.5,13.7],[12,13.9],[12.5,14.2],[13,14.4],[13.5,14.6],[14,14.9],[14.5,15.1],[15,15.2],[15.5,15.4],[16,15.6],[16.5,15.8],[17,16],[17.5,16.1],[18,16.3]
	],			                
			 });                      
			 chartWBMI5_18.addSeries({
				 type: 'spline',
				 name: '10',            
	data:[
	 [5,12.5],[5.5,12.6],[6,12.7],[6.5,12.8],[7,12.8],[7.5,12.9],[8,13.1],[8.5,13.2],[9,13.3],[9.5,13.5],[10,13.7],[10.5,13.9],[11,14.1],[11.5,14.4],[12,14.7],[12.5,15],[13,15.2],[13.5,15.5],[14,15.7],[14.5,16],[15,16.1],[15.5,16.3],[16,16.5],[16.5,16.7],[17,16.9],[17.5,17.1],[18,17.3]
	],
			 });
			 chartWBMI5_18.addSeries({
				 type: 'spline',
				 name: '25',   
	data:[
	 [5,13.3],[5.5,13.4],[6,13.5],[6.5,13.6],[7,13.7],[7.5,13.9],[8,14],[8.5,14.2],[9,14.4],[9.5,14.6],[10,14.9],[10.5,15.2],[11,15.5],[11.5,15.8],[12,16.1],[12.5,16.5],[13,16.8],[13.5,17.1],[14,17.3],[14.5,17.6],[15,17.8],[15.5,18],[16,18.2],[16.5,18.4],[17,18.6],[17.5,18.7],[18,18.9]
	],        
			 });
			 chartWBMI5_18.addSeries({
				 type: 'spline',
				  name: '50',            
	data:[
	 [5,14.3],[5.5,14.4],[6,14.5],[6.5,14.7],[7,14.9],[7.5,15.1],[8,15.3],[8.5,15.6],[9,15.8],[9.5,16.1],[10,16.5],[10.5,16.8],[11,17.2],[11.5,17.6],[12,18],[12.5,18.4],[13,18.8],[13.5,19.1],[14,19.4],[14.5,19.7],[15,19.9],[15.5,20.1],[16,20.3],[16.5,20.4],[17,20.6],[17.5,20.8],[18,21]
	],
			 });		
			 chartWBMI5_18.addSeries({
				 type: 'spline',
				  name: '23',            
	data:[
	 [5,15.5],[5.5,15.7],[6,15.9],[6.5,16.1],[7,16.4],[7.5,16.6],[8,16.9],[8.5,17.2],[9,17.6],[9.5,18],[10,18.4],[10.5,18.8],[11,19.3],[11.5,19.8],[12,20.2],[12.5,20.7],[13,21.1],[13.5,21.5],[14,21.8],[14.5,22],[15,22.3],[15.5,22.4],[16,22.6],[16.5,22.8],[17,22.9],[17.5,23.1],[18,23.2]
	],
			 });		
			 chartWBMI5_18.addSeries({
				 type: 'spline',
				  name: '27',            
	data:[
	 [5,18],[5.5,18.3],[6,18.6],[6.5,18.9],[7,19.3],[7.5,19.7],[8,20.1],[8.5,20.5],[9,21],[9.5,21.4],[10,21.9],[10.5,22.5],[11,23],[11.5,23.6],[12,24.1],[12.5,24.7],[13,25.2],[13.5,25.6],[14,25.9],[14.5,26.2],[15,26.3],[15.5,26.4],[16,26.5],[16.5,26.6],[17,26.7],[17.5,26.7],[18,26.8]
	],
			 }); */	
	//BMI 5-18 without Percentile growthchart end here 
	 }
	else {
		 alert("Error!");    
	 }
	
	
	//height 5-18 growthchart end here 
	 //Percentile data if conditaion end here
	
	
	}

// total points fetch data condition wise end here

}
}
});


	});