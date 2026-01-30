<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<html>
	<head>
	    <link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/beds.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
	<style>
		#wrapper1 {
			background-color: #FFFFFF;
			background-image: url("images/cgsl_logo_watermark.jpg");
			background-position: center center;
			background-repeat: no-repeat;
			border-radius: 10px;
			box-shadow: 0 0 3px #AAAAAA;
			height: 100%;
			overflow: scroll;
			width: 100%;
			
		}

		
	</style>
		<script type="text/javascript">
			function test1(visibl) {
				if(visibl=="hide") {
					/*var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '34px,*'); */
					setElementVisibility(document.getElementById('main'),false,false);	
					setElementVisibility(document.getElementById('sub'),true,true);	
					$("#content_left_panel").css("width","3.5%");   
					$("#content").css("width","95.2%"); 
				}else if(visibl=="show") {
				/*	var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '178px,*'); */
					setElementVisibility(document.getElementById('sub'),false,false);	
					setElementVisibility(document.getElementById('main'),true,true);
					$("#content_left_panel").css("width","15%");
					$("#content").css("width","initial"); 
				}
			}
				$(function() {
						var chart;
						var chart1;
						count_refresh('',''); 
						count_refresh13('','');
	                    myFunction();				
						//calculateTot();
				$('#fromDate').datepicker({
						maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						changeMonth: true,
						changeYear: true,
					});
				$('#toDate').datepicker({
						maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						changeMonth: true,
						changeYear: true,
				});
					var stamp = new Date();
					document.getElementById('fromDate').value = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
					document.getElementById('toDate').value = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
		});
		
				var grandTot = 0;
				function count_refresh(val1,val2) {
					grandTot = 0;
								$.ajax({
									type: "GET",
									url: "doctorWorkListAction.do?dispatch=getCeoDashboardValues&fromDate="+val1+"&toDate="+val2+"",
									dataType:"json",
									success: function(data){
										if(data.Dashboard.length){
											$.each(data.Dashboard, function(i,data){
																	count_refresh1(data);
																	count_refresh2(data);
																	count_refresh3(data);
																	count_refresh4(data);
																	count_refresh5(data);
																	count_refresh6(data);
																	count_refresh7(data);
															});
										
									if(parseFloat(document.getElementById('totalLbl5').innerHTML)>0){
										grandTot =  parseFloat(grandTot)+parseFloat(document.getElementById('totalLbl5').innerHTML);
									}
									if(parseFloat(document.getElementById('totalLbl6').innerHTML)>0){
										grandTot =  parseFloat(grandTot)+parseFloat(document.getElementById('totalLbl6').innerHTML);
									}

									if(parseFloat(document.getElementById('totalLbl7').innerHTML)>0){
										grandTot =  parseFloat(grandTot)+parseFloat(document.getElementById('totalLbl7').innerHTML);
									}
									
										document.getElementById('grandTotal').innerHTML = grandTot;
								}
							}
					});
				//setTimeout(count_refresh, 60000); // schedule next refresh after 1 min
			}
			function count_refresh13(val1,val2) {
				$.ajax({
						type: "GET",
						url: "doctorWorkListAction.do?dispatch=getDoctorwiseCeoDashBoardValues&fromDate="+val1+"&toDate="+val2+"",
						dataType:"json",
						success: function(data){
							if(data.length){
								$.each(data, function(i,data){
												count_refresh10(data);
												count_refresh11(data);
												count_refresh12(data); 
												count_refresh8(data);
												//count_refresh14(data);
												count_refresh15(data);
												count_refresh16(data);
												count_refresh17(data);
												count_refresh18(data);
												count_refresh19(data);
												count_refresh20(data.deptWiseRevArray);
												count_refresh21(data.pharmRevArray);
												count_refresh22(data);
												count_refresh23(data);
												count_refresh24(data.deptWiseTatArray);
												//count_refresh22(data.pharmRevArrayExp);
								});
								if(parseFloat(document.getElementById('totalLbl23').innerHTML)>0){
										grandTot =  parseFloat(grandTot)+parseFloat(document.getElementById('totalLbl23').innerHTML);
									}
										document.getElementById('grandTotal').innerHTML = grandTot;
							}
					}
			});
		}			//setTimeout(count_refresh, 60000); // schedule next refresh after 1 min
	
	
	
		function myFunction() {
			var days = document.getElementById("days").value;
				$.ajax({
					type: "GET",
					url: "doctorWorkListAction.do?dispatch=getDoctorwiseCeoDashBoardValues&days="+days+"",
					dataType:"json",
					success: function(data){
						if(data.length){
							$.each(data, function(i,data){
											count_refresh22(data.pharmRevArrayExp);
							});
						}
				}
		});
	}
			function count_refresh1(data) {
				document.getElementById('totalLbl1').innerHTML = parseFloat(data.CashTotal)+parseFloat(data.ArsTotal)+parseFloat(data.EhsTotal)+parseFloat(data.OtherCreditsTotal)+parseFloat(data.ForiegnTotal);
				var colors = Highcharts.getOptions().colors,
						chart1 = new Highcharts.Chart({
							chart: {
									type: 'pie',
									renderTo : 'container1',
									options3d: {
									enabled: true,
									alpha: 45
						             }
					            },
							title: {
									text: 'Registrations'
								   },
							tooltip: {
								    enabled: true
									},
							plotOptions: {
									  pie: {
											allowPointSelect: true,
											cursor: 'pointer',
											dataLabels: {
												enabled: false
												//distance: 0
											},
										showInLegend: true
										}
									}, 
							series: [{
										ignoreHiddenPoint: true,
										data: [  ['Cash<b>('+data.CashTotal+')</b>',  data.CashTotal ],
												 ['Ars<b>('+data.ArsTotal+')</b>',   data.ArsTotal],
												 ['Ehs<b>('+data.EhsTotal+')</b>',   data.EhsTotal],
												 ['Others<b>('+data.OtherCreditsTotal+')</b>',   data.OtherCreditsTotal],
												 ['F N<b>('+data.ForiegnTotal+')</b>',   data.ForiegnTotal]
										].filter(function(d) {return d[1] > 0})
									}],	

								/* series: [{
									  
										data: [{
											name: 'CASH<b>('+data.CashTotal+')</b>',
										    y : data.CashTotal,
										    color:'grey'
										 
										}, {
											name: 'ARS<b>('+data.ArsTotal+')</b>',
											y: data.ArsTotal,
											color:'pink'
										   
										}, {
											name: 'EHS<b>('+data.EhsTotal+')</b>',
											y: data.EhsTotal,
											color:'blue'
										}, {
											name: 'Others<b>('+data.OtherCreditsTotal+')</b>',
											y: data.OtherCreditsTotal,
											color:'orange'
										}, {
											name: 'FN<b>('+data.ForiegnTotal+')</b>',
											y: data.ForiegnTotal,
											color:'purple'
										}]
									}],*/
							exporting: {
										enabled: false
										}
						});
				//setTimeout(count_refresh1, 60000); // schedule next refresh after 1 min
			}  
			function count_refresh2(data) {
				var colors = Highcharts.getOptions().colors;
					document.getElementById('totalLbl2').innerHTML = parseFloat(data.ipCashTotal)+parseFloat(data.ipArsTotal)+parseFloat(data.ipEhsTotal)+parseFloat(data.ipOtherCreditsTotal)+parseFloat(data.ipForiegnTotal);					
							chart1 = new Highcharts.Chart({
								chart: {
										type: 'pie',
										renderTo : 'container2',
										options3d: {
										enabled: true,
										alpha: 45
						             }
					            },
									/*chart: {
										renderTo: 'container2',
										type: 'pie'
									},*/
				
								title: {
										text: 'Admissions'
									},
								tooltip: {
										enabled: true
									},
								plotOptions: {
										pie: {
											allowPointSelect: true,
											cursor: 'pointer',
											dataLabels: {
														enabled: false
														//distance: -20
											            },
										showInLegend: true
										}
									},
									series: [{
										ignoreHiddenPoint: true,
										data: [  ['Cash<b>('+data.ipCashTotal+')</b>',  data.ipCashTotal ],
												 ['Ars<b>('+data.ipArsTotal+')</b>',   data.ipArsTotal],
												 ['Ehs<b>('+data.ipEhsTotal+')</b>',   data.ipEhsTotal],
												 ['Others<b>('+data.ipOtherCreditsTotal+')</b>',   data.ipOtherCreditsTotal],
												 ['F N<b>('+data.ipForiegnTotal+')</b>',   data.ipForiegnTotal]
										].filter(function(d) {return d[1] > 0})
									}],
							 exporting: {
										enabled: false
										}
				});
				//setTimeout(count_refresh2, 60000); // schedule next refresh after 1 min
			}
			function count_refresh3(data) {
					var colors = Highcharts.getOptions().colors;
					document.getElementById('totalLbl3').innerHTML = parseFloat(data.disCashTotal)+parseFloat(data.disArsTotal)+parseFloat(data.disEhsTotal)+parseFloat(data.disOtherCreditsTotal)+parseFloat(data.disForiegnTotal);
	                        chart1 = new Highcharts.Chart({
									chart: {
										type: 'pie',
										renderTo : 'container3',
										options3d: {
												enabled: true,
												alpha: 45
						                    }
					                },
									/*chart: {
										renderTo: 'container3',
										type: 'pie'
									},*/
				             title: {
										text: 'Discharges'
									},
							tooltip: {
										enabled: true
									},
							plotOptions: {
									 pie: {
											allowPointSelect: true,
											cursor: 'pointer',
											dataLabels: {
											   enabled: false
											},
										showInLegend: true
										}
									},
								series: [{
										ignoreHiddenPoint: true,
										data: [  ['Cash<b>('+data.disCashTotal+')</b>',  data.disCashTotal ],
												 ['Ars<b>('+data.disArsTotal+')</b>',   data.disArsTotal],
												 ['Ehs<b>('+data.disEhsTotal+')</b>',   data.disEhsTotal],
												 ['Others<b>('+data.disOtherCreditsTotal+')</b>',   data.disOtherCreditsTotal],
												 ['F N<b>('+data.disForiegnTotal+')</b>',   data.disForiegnTotal]
										].filter(function(d) {return d[1] > 0})
									}],
									/*series: [{
									  data: [{
											name: 'Cash<b>('+data.disCashTotal+')</b>',
										   y : data.disCashTotal,
										    color:'grey'
										}, {
											name: 'Ars<b>('+data.disArsTotal+')</b>',
											y: data.disArsTotal,
											color:'pink'
										   
										}, {
											name: 'Ehs<b>('+data.disEhsTotal+')</b>',
											y: data.disEhsTotal,
											color:'blue'
										}, {
											name: 'O C<b>('+data.disOtherCreditsTotal+')</b>',
											y: data.disOtherCreditsTotal,
											color:'orange'
										}, {
											name: 'F N<b>('+data.disForiegnTotal+')</b>',
											y: data.disForiegnTotal,
											color:'purple'
										}]
									}],*/
									exporting: {
													enabled: false
												}
								});
										
				//setTimeout(count_refresh3, 60000); // schedule next refresh after 1 min
			}
			function count_refresh4(data) {
					var colors = Highcharts.getOptions().colors;
						document.getElementById('totalLbl4').innerHTML = parseFloat(data.bedCashTotal)+parseFloat(data.bedArsTotal)+parseFloat(data.bedEhsTotal)+parseFloat(data.bedOtherCreditsTotal)+parseFloat(data.bedForiegnTotal);			
								chart1 = new Highcharts.Chart({
									 chart: {
										type: 'pie',
										renderTo : 'container4',
										options3d: {
										enabled: true,
										alpha: 45
						             }
					            },
									/*chart: {
										renderTo: 'container4',
										type: 'pie'
									},*/
								title: {
										text: 'Occupancy'
									},
								tooltip: {
										enabled: true
									},
								plotOptions: {
									     pie: {
											allowPointSelect: true,
											cursor: 'pointer',
											 dataLabels: {
											       enabled: false
											},
											showInLegend: true
										}
									},
									series: [{
										ignoreHiddenPoint: true,
										data: [  ['Cash<b>('+data.bedCashTotal+')</b>',  data.bedCashTotal ],
												 ['Ars<b>('+data.bedArsTotal+')</b>',   data.bedArsTotal],
												 ['Ehs<b>('+data.bedEhsTotal+')</b>',   data.bedEhsTotal],
												 ['Others<b>('+data.bedOtherCreditsTotal+')</b>',   data.bedOtherCreditsTotal],
												 ['F N<b>('+data.bedForiegnTotal+')</b>',   data.bedForiegnTotal]
										].filter(function(d) {return d[1] > 0})
									}],
									/*series: [{
											data: [{
												name: 'Cash<b>('+data.bedCashTotal+')</b>',
												y: data.bedCashTotal,
												color:'grey'
											}, {
												name: 'Ars<b>('+data.bedArsTotal+')</b>',
												y: data.bedArsTotal,
												color:'pink'
											}, {
												name: 'Ehs<b>('+data.bedEhsTotal+')</b>',
												y: data.bedEhsTotal,
												color:'blue'
												
											}, {
												name: 'O C<b>('+data.bedOtherCreditsTotal+')</b>',
												y: data.bedOtherCreditsTotal,
												color:'orange'
												
											}, {
												name: 'F N<b>('+data.bedForiegnTotal+')</b>',
												y: data.bedForiegnTotal,
												color:'purple'
												
												}]
										}],*/
								exporting: {
											enabled: false
											}
				});
			//setTimeout(count_refresh4, 60000); // schedule next refresh after 1 min
		    }
			function count_refresh5(data) {
					var colors = Highcharts.getOptions().colors;
						document.getElementById('totalLbl5').innerHTML = parseFloat(data.opcCashTotal)+parseFloat(data.opcArsTotal)+parseFloat(data.opcEhsTotal)+parseFloat(data.opcOtherCreditsTotal)+parseFloat(data.opcForiegnTotal);						
								chart1 = new Highcharts.Chart({
									 chart: {
										type: 'pie',
										renderTo : 'container5',
										options3d: {
												enabled: true,
												alpha: 45
						                    }
					            },				
									/*chart: {
										renderTo: 'container5',
										type: 'pie'
									},*/
									title: {
											text: 'OP Collections'
										},
										tooltip: {
											enabled: true
										},
										plotOptions: {
											pie: {
												allowPointSelect: true,
												cursor: 'pointer',
												dataLabels: {
													enabled: false
												},
												showInLegend: true
											}
										}, 
									 series: [{
										ignoreHiddenPoint: true,
										data: [  ['Cash<b>('+data.opcCashTotal+')</b>',  data.opcCashTotal ],
												 ['Ars<b>('+data.opcArsTotal+')</b>',   data.opcArsTotal],
												 ['Ehs<b>('+data.opcEhsTotal+')</b>',   data.opcEhsTotal],
												 ['Others<b>('+data.opcOtherCreditsTotal+')</b>',   data.opcOtherCreditsTotal],
												 ['F N<b>('+data.opcForiegnTotal+')</b>',   data.opcForiegnTotal]
										].filter(function(d) {return d[1] > 0})
									}],
									/* series: [{
												data: [{
													name: 'CASH<b>('+data.opcCashTotal+')</b>',
													y: data.opcCashTotal,
													color:'grey'
												}, {
													name: 'ARS<b>('+data.opcArsTotal+')</b>',
													y: data.opcArsTotal,
													color:'pink'
												}, {
													name: 'EHS<b>('+data.opcEhsTotal+')</b>',
													y: data.opcEhsTotal,
													color:'blue'
													
												}, {
													name: 'O C<b>('+data.opcOtherCreditsTotal+')</b>',
													y: data.opcOtherCreditsTotal,
													color:'orange'
												}, {
													name: 'F N<b>('+data.opcForiegnTotal+')</b>',
													y: data.opcForiegnTotal,
													color:'purple'
													}]
											}],*/
											exporting: {
													enabled: false
												}
						});
						//setTimeout(count_refresh5, 60000); // schedule next refresh after 1 min
				}
			function count_refresh6(data) {
					var colors = Highcharts.getOptions().colors;
						document.getElementById('totalLbl6').innerHTML = parseFloat(data.ipcCashTotal)+parseFloat(data.ipcArsTotal)+parseFloat(data.ipcEhsTotal)+parseFloat(data.ipcOtherCreditsTotal)+parseFloat(data.ipcForiegnTotal);									
							chart1 = new Highcharts.Chart({
							     chart: {
										type: 'pie',
										renderTo : 'container6',
										options3d: {
										enabled: true,
										alpha: 45
						               }
					                },								
									/*chart: {
										renderTo: 'container6',
										type: 'pie'
									},*/
									title: {
											text: 'IP Collections'
										},
									tooltip: {
											enabled: true
										},
									plotOptions: {
											pie: {
												allowPointSelect: true,
												cursor: 'pointer',
												dataLabels: {
													enabled: false
												},
											showInLegend: true
											}
										}, 
                                    series: [{
										ignoreHiddenPoint: true,
										data: [  ['Cash<b>('+data.ipcCashTotal+')</b>',  data.ipcCashTotal ],
												 ['Ars<b>('+data.ipcArsTotal+')</b>',   data.ipcArsTotal],
												 ['Ehs<b>('+data.ipcEhsTotal+')</b>',   data.ipcEhsTotal],
												 ['Others<b>('+data.ipcOtherCreditsTotal+')</b>',   data.ipcOtherCreditsTotal],
												 ['F N<b>('+data.ipcForiegnTotal+')</b>',   data.ipcForiegnTotal]
										].filter(function(d) {return d[1] > 0})
									}],									
									/* series: [{
												data: [{
													name: 'Cash<b>('+data.ipcCashTotal+')</b>',
													y: data.ipcCashTotal,
													color:'grey'
												}, {
													name: 'Ars<b>('+data.ipcArsTotal+')</b>',
													y: data.ipcArsTotal,
													color:'pink'
													
												}, {
													name: 'Ehs<b>('+data.ipcEhsTotal+')</b>',
													y: data.ipcEhsTotal,
													color:'blue'
													
												}, {
													name: 'O C<b>('+data.ipcOtherCreditsTotal+')</b>',
													y: data.ipcOtherCreditsTotal,
													color:'orange'
													
												}, {
													name: 'F N<b>('+data.ipcForiegnTotal+')</b>',
													y: data.ipcForiegnTotal,
													color:'purple'
													
													}]
											}],*/
										exporting: {
													enabled: false
												}
					    });
				//setTimeout(count_refresh6, 60000); // schedule next refresh after 1 min
		}
			function count_refresh7(data) {
				var colors = Highcharts.getOptions().colors;
						document.getElementById('totalLbl7').innerHTML = parseFloat(data.phCashTotal)+parseFloat(data.phArsTotal)+parseFloat(data.phEhsTotal)+parseFloat(data.phOtherCreditsTotal)+parseFloat(data.phForiegnTotal);									
								chart1 = new Highcharts.Chart({
                                 chart: {
										type: 'pie',
										renderTo : 'container7',
										options3d: {
										enabled: true,
										alpha: 45
						               }
					                },								
									/*chart: {
										renderTo: 'container7',
										type: 'pie'
									},*/
									title: {
											text: 'Pharmacy Collections'
											},
									tooltip: {
											enabled: true
											},
									plotOptions: {
											pie: {
													allowPointSelect: true,
													cursor: 'pointer',
													dataLabels: {
													enabled: false
													},
												showInLegend: true
												}
											}, 
                                       series: [{
										ignoreHiddenPoint: true,
										data: [  ['Cash<b>('+data.phCashTotal+')</b>',  data.phCashTotal ],
												 ['Ars<b>('+data.phCashTotal+')</b>',   data.phArsTotal],
												 ['Ehs<b>('+data.phEhsTotal+')</b>',   data.phEhsTotal],
												 ['Others<b>('+data.phOtherCreditsTotal+')</b>',   data.phOtherCreditsTotal],
												 ['F N<b>('+data.phForiegnTotal+')</b>',   data.phForiegnTotal]
										].filter(function(d) {return d[1] > 0})
									}],											 
											/* series: [{
													data: [{
														name: 'CASH<b>('+data.phCashTotal+')</b>',
														y: data.phCashTotal,
														color:'grey'
													}, {
														name: 'ARS<b>('+data.phArsTotal+')</b>',
														y: data.phArsTotal,
														color:'pink'
														
													}, {
														name: 'EHS<b>('+data.phEhsTotal+')</b>',
														y: data.phEhsTotal,
														color:'blue'
													}, {
														name: 'O C<b>('+data.phOtherCreditsTotal+')</b>',
														y: data.phOtherCreditsTotal,
														color:'orange'
													}, {
														name: 'F N<b>('+data.phForiegnTotal+')</b>',
														y: data.phForiegnTotal,
														color:'purple'
														}]
												}],*/
									    exporting: {
													enabled: false
												   }
					});
				//setTimeout(count_refresh7, 60000); // schedule next refresh after 1 min
		    }
			
			/*function count_refresh9(data) {
				//var test = $.parseJSON(data);
				
	//var test =[{ "name": "cases","y": 23}, {"name": "revenue","y":  34}, {"name":"1D5","y": 56}, {"name": "diag","y":  14}];
		var test = [{"name":"NUCLEAR MEDICINE","y":17},{"name":"PHYSIOTHERAPY","y":3},{"name":"DIET DEPARTMENT","y":4},{"name":"ANAESTHESIOLOGY","y":17},{"name":"PSYCHIATRY DEPARTMENT","y":1},{"name":"RADIATION ONCOLOGY","y":12},{"name":"RADIOLOGY","y":20},{"name":"GENERAL MEDICINE","y":24},{"name":"MEDICAL ONCOLOGY","y":12},{"name":"SURGICAL ONCOLOGY","y":24},{"name":"PATHOLOGY DEPARTMENT","y":2},{"name":"GYNAECOLOGY","y":4},{"name":"CARDIOLOGY DEPARTMENT","y":1},{"name":"GASTROENTEROLOGY DEPT","y":1},{"name":"EAR NOSE THROAT","y":1}];
		
				//	alert('*******test*dynamic********'+data);
				var colors = Highcharts.getOptions().colors,
									
				chart1 = new Highcharts.Chart({
					chart: {
						renderTo: 'container13',
						type: 'pie'
					},
								
					title: {
						text: 'Dept count'
					},
					tooltip: {
						enabled: false
					},
					plotOptions: {
							pie: {
								allowPointSelect: true,
								cursor: 'pointer',
								dataLabels: {
								enabled: true
									
								}
							}
						},
				   series: [{
						
						data: test
							
						}],
						exporting: {
									enabled: false
								}
					});
												//setTimeout(count_refresh3, 60000); // schedule next refresh after 1 min
			}*/
			
			//arrival bed
			function count_refresh10(data) {
				var colors = Highcharts.getOptions().colors,
				//document.getElementById('totalLbl10').innerHTML = parseFloat(data.phCashTotal)+parseFloat(data.phArsTotal)+parseFloat(data.phEhsTotal)+parseFloat(data.phOtherCreditsTotal)+parseFloat(data.phForiegnTotal);																	
				chart1 = new Highcharts.Chart({
					                      chart: {
						                      renderTo: 'container10',
						                      type: 'column'
					                        },
					                    title: {
						                     text: 'Arrival to Bed'
					                           },
					                    xAxis: {
						                     categories: ['5Mins', '10Mins', '15Mins', '>15Mins'],
						                title: {
							                 text: 'Time'
								              }
						                 },
					                   yAxis: {
								             //min:0,
								             //max:4,
								       title: {
									         text:'Patient count'
								            }
							           },
			                        tooltip: {
						                      enabled: true
					                         },
					               /* plotOptions: {
											pie: {
												allowPointSelect: true,
												cursor: 'pointer',
												dataLabels: {
												enabled: true,
												distance: -20
												}
						                    }
					                }, */
					                 legend: {
										 enabled: false
											},
									   series: [{
										   name: 'Time',
											data: [{
												name: '5Mins',
												y: data.BedArrivalCount,
												color : 'green'
											}, {
												name: '10Mins',
												y: data.BedArrivalCount10,
												color : 'yellow'
											}, {
												name: '15Mins',
												y: data.BedArrivalCount15,
												color : 'yellow'
											}, {
												name: '>15Mins',
												y: data.BedArrivalCount20,
												color : 'red'
											}]
											/* name: 'Time',
											data: [
												['5Mins',data.BedArrivalCount],
												['10Mins',data.BedArrivalCount10],
												['15Mins',data.BedArrivalCount15],
												['>15Mins',data.BedArrivalCount20]
												
											] */
										}],
									exporting: {
												enabled: false
												}
						});
					//setTimeout(count_refresh10, 60000); // schedule next refresh after 1 min
			}
			
			//Arrival to ip physician
			function count_refresh11(data) {
				
				var colors = Highcharts.getOptions().colors,
									
				chart1 = new Highcharts.Chart({
					chart: {
						renderTo: 'container11',
						type: 'column'
					},
								
					title: {
						text: 'Arrival to IP Physician'
					},
					 xAxis: {
						categories: ['5Mins', '10Mins', '15Mins', '>15Mins'],
						title: {
							text: 'Time'
								}
						},
					yAxis: {
								title: {
									text:'Patient count'
								}
							},
					
					tooltip: {
						enabled: true
					},
					plotOptions: {
						pie: {
							allowPointSelect: true,
							cursor: 'pointer',
							dataLabels: {
								enabled: true,
								
							}
						}
					}, 
					
					 legend: {
                         enabled: false
                            },
				   series: [{
						name: 'Time',
						data: [{
							name: '5Mins',
							y: data.IpArrivalCount,
							color : 'green'
						}, {
							name: '10Mins',
							y: data.IpArrivalCount10,
							color : 'yellow'
						}, {
							name: '15Mins',
							y: data.IpArrivalCount15,
							color : 'yellow'
						}, {
							name: '>15Mins',
							y: data.IpArrivalCount20,
							color : 'red'
						}]
						/* data: [
							['5Mins',data.OpArrivalCount],
							['10Mins',data.OpArrivalCount10],
							['15Mins',data.OpArrivalCount15],
							['>15Mins',data.OpArrivalCount20]
							 */
					}],
						exporting: {
								enabled: false
									}
					});
				//setTimeout(count_refresh11, 60000); // schedule next refresh after 1 min
			}
			//Arrival to op physician
			function count_refresh12(data) {
				
				var colors = Highcharts.getOptions().colors,
									
				chart1 = new Highcharts.Chart({
					chart: {
						renderTo: 'container12',
						type: 'column'
					},
								
					title: {
						text: 'Arrival to OP Physician'
					},
					 xAxis: {
						categories: ['5Mins', '10Mins', '15Mins', '>15Mins'],
						title: {
							text: 'Time'
								}
						},
					yAxis: {
								//min:0,
								//max:4,
								title: {
									text:'Patient count'
								}
							},
							
					tooltip: {
						enabled: true
					},
					plotOptions: {
						pie: {
							allowPointSelect: true,
							cursor: 'pointer',
							dataLabels: {
								enabled: true,
								
							}
						}
					}, 
					
					 legend: {
                         enabled: false
                            },
					
				   series: [{
							name: 'Time',
							data: [{
									name: '5Mins',
									y: data.OpArrivalCount,
									color : 'green'
									}, {
										name: '10Mins',
										y: data.OpArrivalCount10,
										color : 'yellow'
									}, {
										name: '15Mins',
										y: data.OpArrivalCount15,
										color : 'yellow'
									}, {
										name: '>15Mins',
										y: data.OpArrivalCount20,
										color : 'red'
									}]
						/* data: [
							['5Mins',data.OpArrivalCount],
							['10Mins',data.OpArrivalCount10],
							['15Mins',data.OpArrivalCount15],
							['>15Mins',data.OpArrivalCount20]
							 */
					}],
						exporting: {
								enabled: false
									}
					});
				//setTimeout(count_refresh12, 60000); // schedule next refresh after 1 min
			}
			// *** For Atidhi Collections by Sunayana Mehar***
			 function count_refresh8(data) {
				var colors = Highcharts.getOptions().colors;
					document.getElementById('totalLbl8').innerHTML = parseFloat(data.CashTotal1)+parseFloat(data.ArsTotal1)+parseFloat(data.EhsTotal1)+parseFloat(data.OtherCreditsTotal1)+parseFloat(data.ForiegnTotal1)+parseFloat(data.refundGrandTotal);																
								chart1 = new Highcharts.Chart({
									chart: {
										type: 'pie',
										renderTo : 'container8',
										options3d: {
										enabled: true,
										alpha: 45
						}
					},					
									/*chart: {
										renderTo: 'container8',
										type: 'pie'
									},*/
				
									title: {
										text: ''
									},
									tooltip: {
										enabled: true
									},
									plotOptions: {
												pie: {
													allowPointSelect: true,
													cursor: 'pointer',
													dataLabels: {
													enabled: false
													},
													showInLegend: true
												}
									}, 
									  series: [{
										ignoreHiddenPoint: true,
										data: [  ['Cash<b>('+data.CashTotal1+')</b>',  data.CashTotal1 ],
												 ['Ars<b>('+data.ArsTotal1+')</b>',   data.ArsTotal1],
												 ['Ehs<b>('+data.EhsTotal1+')</b>',   data.EhsTotal1],
												 ['Others<b>('+data.OtherCreditsTotal1+')</b>',   data.OtherCreditsTotal1],
												 ['F N<b>('+data.ForiegnTotal1+')</b>',   data.ForiegnTotal1],
												 ['R A<b>('+data.refundGrandTotal+')</b>',   data.refundGrandTotal ]
										].filter(function(d) {return d[1] > 0})
									}],		
									/*series: [{
													data: [{
														name: 'CASH<b>('+data.CashTotal1+')</b>',
														y: data.CashTotal1,
														color:'grey'
													}, {
														name: 'ARS<b>('+data.ArsTotal1+')</b>',
														y: data.ArsTotal1,
														color:'pink'
													}, {
														name: 'EHS<b>('+data.EhsTotal1+')</b>',
														y: data.EhsTotal1,
														color:'blue'
													}, {
														name: 'O C<b>('+data.OtherCreditsTotal1+')</b>',
														y: data.OtherCreditsTotal1,
														color:'orange'
													},{
														name: 'F N<b>('+data.ForiegnTotal1+')</b>',
														y: data.ForiegnTotal1,
														color:'purple'
													},{
														name: 'R A<b>('+data.RefundAmount1+')</b>',
														y: data.RefundAmount1,
														color:'brown'
													}]
													
													
											}],*/
									exporting: {
												enabled: false
												}
								});
								if(parseFloat(document.getElementById('totalLbl8').innerHTML)>0){
									//alert("totalLbl81---");
									grandTot =  parseFloat(grandTot)+parseFloat(document.getElementById('totalLbl8').innerHTML);
									document.getElementById('grandTotal').innerHTML = grandTot;
								}
			                }
		// *** For Medical Discharge Count by Sunayana Mehar***
			 function count_refresh15(data) {
				
				var colors = Highcharts.getOptions().colors,
									
				chart1 = new Highcharts.Chart({
					chart: {
						renderTo: 'container15',
						type: 'column'
					},
								
					title: {
						text: 'Medical Discharges'
					},
					 xAxis: {
						categories: ['60 Mins', '90 Mins', '120 Mins'],
						title: {
							text: 'Time'
								}
						},
					yAxis: {
								//min:0,
								//max:4,
								title: {
									text:'Patient count',
									id:'data.MedicalDischargeCount111'
								}
							},
							
					tooltip: {
						enabled: true,
						//pointFormat: '{series.60 Mins,90 Mins,120 Mins}<br/>Total: {data.MedicalDischargeCount111}'
						//pointFormat: '{series.name}: {point.y}<br/>Total: {point.stackTotal}'
					},
					plotOptions: {
						pie: {
							allowPointSelect: true,
							cursor: 'pointer',
							dataLabels: {
							enabled: true
								
							}
						}
					}, 
					legend: {
                         enabled: false
						
                            },
					
				   series: [{
						name: 'Time',
						data: [{
							name: '60 Mins',
							y: data.MedicalDischargeCount,
							color : 'green'
						}, {
							name: '90 Mins',
							y: data.MedicalDischarge10,
							color : 'yellow'
						}, {
							name: '120 Mins',
							y: data.MedicalDischargeCount15,
							color : 'yellow'
						}]
					}],
						exporting: {
								enabled: false
									}
			});
		}
			
		//setTimeout(count_refresh5, 60000); // schedule next refresh after 1 min
		
		// *** Added for SurgeryCount by Sunayana Mehar ***
		        function count_refresh16(data) {
					var colors = Highcharts.getOptions().colors;
						document.getElementById('totalLbl16').innerHTML = parseFloat(data.CashTotal12)+parseFloat(data.ArsTotal12)+parseFloat(data.EhsTotal12)+parseFloat(data.OtherCreditsTotal12)+parseFloat(data.ForiegnTotal12);																		
								chart1 = new Highcharts.Chart({
									 chart: {
										type: 'pie',
										renderTo : 'container16',
										options3d: {
										enabled: true,
										alpha: 45
						             }
					            },				
									/*chart: {
										renderTo: 'container5',
										type: 'pie'
									},*/
				
										title: {
											text: 'Surgery Collections'
										},
										tooltip: {
											enabled: true
										},
										plotOptions: {
											pie: {
												allowPointSelect: true,
												cursor: 'pointer',
												dataLabels: {
													enabled: false
												},
												 showInLegend: true
											}
										}, 
									 series: [{
										ignoreHiddenPoint: true,
										data: [  ['Cash<b>('+data.CashTotal12+')</b>',  data.CashTotal12 ],
												 ['Ars<b>('+data.ArsTotal12+')</b>',   data.ArsTotal12],
												 ['Ehs<b>('+data.EhsTotal12+')</b>',   data.EhsTotal12],
												 ['Others<b>('+data.OtherCreditsTotal12+')</b>',   data.OtherCreditsTotal12],
												 ['F N<b>('+data.ForiegnTotal12+')</b>',   data.ForiegnTotal12]
										].filter(function(d) {return d[1] > 0})
									}],
							exporting: {
								enabled: false
									}
			                    });
								if(parseFloat(document.getElementById('totalLbl16').innerHTML)>0){
									//alert("totalLbl81---");
									grandTot =  parseFloat(grandTot)+parseFloat(document.getElementById('totalLbl16').innerHTML);
									document.getElementById('grandTotal').innerHTML = grandTot;
								}
		                    }
		//*** For Discharge Type by Sunayana Mehar ***					
		 function count_refresh17(data) {
					var colors = Highcharts.getOptions().colors;
						//document.getElementById('totalLbl8').innerHTML = parseFloat(data.CashTotal12)+parseFloat(data.ArsTotal12)+parseFloat(data.EhsTotal12)+parseFloat(data.OtherCreditsTotal12)+parseFloat(data.ForiegnTotal12);																		
								chart1 = new Highcharts.Chart({
									 chart: {
										type: 'pie',
										renderTo : 'container17',
										options3d: {
										enabled: true,
										alpha: 45
						             }
					            },				
									/*chart: {
										renderTo: 'container5',
										type: 'pie'
									},*/
				
										title: {
											text: 'Discharge Type'
										},
										tooltip: {
											enabled: true
										},
										plotOptions: {
											pie: {
												allowPointSelect: true,
												cursor: 'pointer',
												dataLabels: {
													enabled: false
												},
												 showInLegend: true
												
											}
										}, 
									 series: [{
										ignoreHiddenPoint: true,
										data: [  ['CompleteRecovery<b>('+data.completeRecoveryCount1+')</b>',data.completeRecoveryCount1 ],
												 ['LAMA<b>('+data.LAMATotal1+')</b>',data.LAMATotal1],
												 ['DAMA<b>('+data.DAMATotal1+')</b>',data.DAMATotal1],
												 ['Absconding<b>('+data.AbscondingCount1+')</b>',data.AbscondingCount1],
												 ['Deceased<b>('+data.DeceasedCount1+')</b>', data.DeceasedCount1]
										].filter(function(d) {return d[1] > 0})
									}],
							exporting: {
								enabled: false
									}
			                    });
		                    }
			//*** For Discarded Blood in ml by Sunayana Mehar ***	
			function count_refresh18(data) {
					var colors = Highcharts.getOptions().colors;
					chart1 = new Highcharts.Chart({
						chart: {
							type: 'pie',
							renderTo : 'container18',
							options3d: {
								enabled: false,
								alpha: 45
							 }
						},				
						title: {
							text: ''
						},
						tooltip: {
							enabled: true
						},
						plotOptions: {
							pie: {
								allowPointSelect: true,
								cursor: 'pointer',
								dataLabels: {
									enabled: false
								},
								 showInLegend: true
							}
						}, 
						series: [{
							ignoreHiddenPoint: true,
							data: [  ['ml<b>('+data.RDPCount1+')</b>',data.RDPCount1 ]
							].filter(function(d) {return d[1] > 0})
						}],
						exporting: {
							enabled: false
						}
					});
			}
			//*** For Registrations Categories by Sunayana Mehar ***
			function count_refresh19(data) {
				document.getElementById('totalLbl19').innerHTML = parseFloat(data.TempCount1)+parseFloat(data.PermTotal1)+parseFloat(data.FNTotal1)+parseFloat(data.NonCancerCount1)+parseFloat(data.OtherRegTotal1);
				//var colors = Highcharts.getOptions().colors,
								var colors = Highcharts.getOptions().colors;
						//document.getElementById('totalLbl8').innerHTML = parseFloat(data.CashTotal12)+parseFloat(data.ArsTotal12)+parseFloat(data.EhsTotal12)+parseFloat(data.OtherCreditsTotal12)+parseFloat(data.ForiegnTotal12);																		
								chart1 = new Highcharts.Chart({
									 chart: {
										type: 'pie',
										renderTo : 'container19',
										options3d: {
										enabled: true,
										alpha: 45
						             }
					            },				
									/*chart: {
										renderTo: 'container5',
										type: 'pie'
									},*/
									title: {
											text: 'Registration Category'
										},
										tooltip: {
											enabled: true
										},
										plotOptions: {
											pie: {
												allowPointSelect: true,
												cursor: 'pointer',
												dataLabels: {
													enabled: false
												},
												 showInLegend: true
											}
										}, 
								 series: [{
										ignoreHiddenPoint: true,
										data: [  ['Temporary<b>('+data.TempCount1+')</b>',  data.TempCount1 ],
												 ['Permanent<b>('+data.PermTotal1+')</b>',   data.PermTotal1],
												 ['FN<b>('+data.FNTotal1+')</b>',   data.FNTotal1],
												 ['Non-Cancer<b>('+data.NonCancerCount1+')</b>',   data.NonCancerCount1],
										         ['OtherRegTotal<b>('+data.OtherRegTotal1+')</b>',   data.OtherRegTotal1]
										
										].filter(function(d) {return d[1] > 0})
									}],	
								exporting: {
										enabled: false
										}
								});
			
			}
			//*** For DeptCount Revenue by Sunayana Mehar ***
			function count_refresh20(data) {
				var test = $.parseJSON(data);
				var colors = Highcharts.getOptions().colors,
				chart1 = new Highcharts.Chart({
					chart: {
						renderTo: 'container20',
						type: 'pie'
					},
					title: {
						text: 'Deptcount Revenue'
					},
					tooltip: {
						enabled: false
					},
					plotOptions: {
							pie: {
								allowPointSelect: true,
								cursor: 'pointer',
								dataLabels: {
								enabled: false
									
								},
							showInLegend: true
							}
						},
				   series: [{
						data: test
					     }],
				   exporting: {
									enabled: false
								}
					});
				//setTimeout(count_refresh3, 60000); // schedule next refresh after 1 min
			}
			function count_refresh21(data) {
				var test = $.parseJSON(data);
				var colors = Highcharts.getOptions().colors,
				chart1 = new Highcharts.Chart({
					chart: {
						renderTo: 'container21',
						type: 'pie'
					},
					title: {
						text: 'Pharmacy Stock Value'
					},
					tooltip: {
						enabled: true
					},
					plotOptions: {
							pie: {
								allowPointSelect: true,
								cursor: 'pointer',
								dataLabels: {
								enabled: false
									
								},
							showInLegend: true
							}
						},
				   series: [{
						data: test
					     }],
				   exporting: {
									enabled: false
								}
					});
				//setTimeout(count_refresh3, 60000); // schedule next refresh after 1 min
			}
			
			function count_refresh22(data) {
				var test = $.parseJSON(data);
				var colors = Highcharts.getOptions().colors,
				chart1 = new Highcharts.Chart({
					chart: {
						renderTo: 'container22',
						type: 'pie'
					},
					title: {
						text: 'Expiring Pharmacy Stock Value'
					},
					tooltip: {
						enabled: true
					},
					plotOptions: {
							pie: {
								allowPointSelect: true,
								cursor: 'pointer',
								dataLabels: {
								enabled: false
									
								},
							showInLegend: true
							}
						},
				   series: [{
						data: test
					     }],
				   exporting: {
									enabled: false
								}
					});
			//setTimeout(count_refresh3, 60000); // schedule next refresh after 1 min
			} 
			function count_refresh23(data) {
				var colors = Highcharts.getOptions().colors;
				
					document.getElementById('totalLbl23').innerHTML = parseFloat(data.ipcCashTotal)+parseFloat(data.ipcArsTotal)+parseFloat(data.ipcEhsTotal)+parseFloat(data.ipcOtherCreditsTotal)+parseFloat(data.ipcForiegnTotal);									
						
						//alert("-------"+parseFloat(data.ipcArsTotal));
						chart1 = new Highcharts.Chart({
						     chart: {
									type: 'pie',
									renderTo : 'container23',
									options3d: {
									enabled: true,
									alpha: 45
					               }
				                },								
								/*chart: {
									renderTo: 'container6',
									type: 'pie'
								},*/
								title: {
										text: 'RT Collections'
									},
								tooltip: {
										enabled: true
									},
								plotOptions: {
										pie: {
											allowPointSelect: true,
											cursor: 'pointer',
											dataLabels: {
												enabled: false
											},
										showInLegend: true
										}
									}, 
                                series: [{
									ignoreHiddenPoint: true,
									data: [  ['Cash<b>('+data.ipcCashTotal+')</b>',  data.ipcCashTotal ],
											 ['Ars<b>('+data.ipcArsTotal+')</b>',   data.ipcArsTotal],
											 ['Ehs<b>('+data.ipcEhsTotal+')</b>',   data.ipcEhsTotal],
											 ['O C<b>('+data.ipcOtherCreditsTotal+')</b>',   data.ipcOtherCreditsTotal],
											 ['F N<b>('+data.ipcForiegnTotal+')</b>',   data.ipcForiegnTotal]
									].filter(function(d) {return d[1] > 0})
								}],									
								/* series: [{
											data: [{
												name: 'Cash<b>('+data.ipcCashTotal+')</b>',
												y: data.ipcCashTotal,
												color:'grey'
											}, {
												name: 'Ars<b>('+data.ipcArsTotal+')</b>',
												y: data.ipcArsTotal,
												color:'pink'
												
											}, {
												name: 'Ehs<b>('+data.ipcEhsTotal+')</b>',
												y: data.ipcEhsTotal,
												color:'blue'
												
											}, {
												name: 'O C<b>('+data.ipcOtherCreditsTotal+')</b>',
												y: data.ipcOtherCreditsTotal,
												color:'orange'
												
											}, {
												name: 'F N<b>('+data.ipcForiegnTotal+')</b>',
												y: data.ipcForiegnTotal,
												color:'purple'
												
												}]
										}],*/
									exporting: {
												enabled: false
											}
									});
									
						
			
		
			//setTimeout(count_refresh6, 60000); // schedule next refresh after 1 min
	}//*** For DeptCount Revenue by Sunayana Mehar ***
			function count_refresh24(data) {
				var test = $.parseJSON(data);
				var colors = Highcharts.getOptions().colors,
				chart1 = new Highcharts.Chart({
					chart: {
						renderTo: 'container20',
						type: 'pie'
					},
					title: {
						text: 'Deptcount Revenue'
					},
					tooltip: {
						enabled: false
					},
					plotOptions: {
							pie: {
								allowPointSelect: true,
								cursor: 'pointer',
								dataLabels: {
								enabled: false
									
								},
							showInLegend: true
							}
						},
				   series: [{
						data: test
					     }],
				   exporting: {
									enabled: false
								}
					});
				//setTimeout(count_refresh3, 60000); // schedule next refresh after 1 min
			}
			//*** For Tat Revenue by sreevidya ***
			function count_refresh24(data) {
				var test = $.parseJSON(data);
				var colors = Highcharts.getOptions().colors,
				chart1 = new Highcharts.Chart({
					chart: {
						renderTo: 'container24',
						type: 'pie'
					},
					title: {
						text: 'Tat Revenue'
					},
					tooltip: {
						enabled: false
					},
					plotOptions: {
							pie: {
								allowPointSelect: true,
								cursor: 'pointer',
								dataLabels: {
								enabled: false
									
								},
							showInLegend: true
							}
						},
				   series: [{
						data: test
					     }],
				   exporting: {
									enabled: false
								}
					});
				//setTimeout(count_refresh3, 60000); // schedule next refresh after 1 min
			}
			
			$(function() {
			document.getElementById('grandTotal').innerHTML = grandTot;
				$("#search").click(function() {
					document.getElementById('grandTotal').innerHTML = "";
					var formStatus = $('#dashboardForm').validationEngine('validate');
					if(formStatus) {
						//console.log("-----GGGGG--1111------");
						var fromDate	=	document.getElementById('fromDate').value;
						var toDate		=	document.getElementById('toDate').value;
						count_refresh(fromDate,toDate);
						count_refresh13(fromDate,toDate);	
					}	
				});
			}); 
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#dashboardForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
					// for non ajax calls
			});
			
		</script>
	</head>	
	<body>
		
		<div id="content">            
            <div id="wrapper1">
				<form id="dashboardForm" name="dashboardForm" action="doctorWorkListAction.do" method="post"> 
					<div style="" id="titletxt">
					   <h3>CEO Dashboard</h3>    
					</div>
					<div>
						<table id="bed_status_info" width="100%" style="display: block;">
						<tbody>
							<tr>
								<td>From Date</td>
								<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker"/></td>
								<td>To Date</td>
								<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker"/></td>
								<td><input type="button" id="search" name="search" value="Search"/></td>
								<td><input type="button" id="print" name="print" value="Print" onclick="window.print();"/></td>
								<td   height="50%"><b style="color:blue;">Grand Total Collections:</b><label  id="grandTotal" ></label></td>
								<!--<td class="cash">
								<img src="images/cash.jpg" alt="cash" style="width:20px;height:20px;"></td>
								<td class=" ">Cash</td>
								<td class="ars"  >
								<img src="images/ARS.jpg" alt="cash" style="width:20px;height:20px;"></td>
								</td>							
								<td class=" " >ARS</td>
								<td class="ehs" width="100">
								<img src="images/EHS.jpg" alt="cash" style="width:20px;height:20px;"></td>
								</td>							
								<td class=" ">EHS</td>
								<td class="othercredits" width="100">
								<img src="images/OC.jpg" alt="cash" style="width:20px;height:20px;"></td>
								</td>							
								<td class=" " >OC</td>
								<td class="foriegnnational" width="100" >
								<img src="images/FN.jpg" alt="cash" style="width:20px;height:20px;"></td>
								</td>							
								<td class="" >FN</td>
								<td class="foriegnnational" width="100" >
								<img src="images/RF.jpg" alt="cash" style="width:20px;height:20px;"></td>
								</td>							
								<td class="" >RA</td>
                               <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>-->
							
							</tr>
						</tbody>
						</table>
					</div>
					<table border ="1" width="100%" >
						<tr width="100%" height="50%">
							<td width="50%"><div align="left" id="container19" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div><b style="color:blue";"text-align:center";>Total Count:</b><label id="totalLbl19"></label></td>
							<td width="25%"><div align="left" id="container1" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"> </div><b style="color:blue"; "text-align:center";>Total Count:</b><label  id="totalLbl1"  ></label></td>
							<td width="25%"><div align= "right"  id="container2" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div><b style="color:blue;">Total Count:</b><label id="totalLbl2"></label></td>
							<td width="25%"><div align= "right"  id="container4" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div><b style="color:blue;">Total Count:</b><label id="totalLbl4"></label></td>
					    </tr>
					    <tr width="100%" height="50%">
							<td width="25%"><div align="left" id="container5" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div><b style="color:blue;">Net Amount:</b><label id="totalLbl5"></label></td>
							<td width="25%"><div align= "right"  id="container6" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div><b style="color:blue;">Net Amount:</b><label id="totalLbl6"></label></td>
							<td width="25%"><div align="left" id="container7" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div><b style="color:blue;">Net Amount:</b><label id="totalLbl7"></label></td>
							<td width="25%"><div align= "right"  id="container8" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div><b style="color:blue;">Net Amount:</b><label id="totalLbl8"></label></td>	
						</tr>
						<tr width="100%" height="100%">
							<td width="25%">
								<!-- <div align="right" id="container14" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div> -->
								<fieldset><legend style="text-align:center"><b>Web Monitor</b></legend></fieldset><br><br>
								<table width="100%"><tr><td>
									<a target="_blank" href="https://cgslimited.com/">Google</a><br><br>
									<a target="_blank" href="https://cgslimited.com/">MouthShut</a><br><br><br><br><br><br>
								</td></tr></table>
							</td>
							<td width="25%"><div align= "right"  id="container10" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div></td>
							<td width="25%"><div align="left" id="container11" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div></td>
							<td width="25%"><div align= "right"  id="container12" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div></td>
						</tr>
						<tr width="200%" height="90%">
							  <!-- <td width="25%"><div align="left" id="container13" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div></td>-->
							   <td width="25%"><div align="left" id="container15" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div></td>
							  <td width="25%"><div align="left" id="container16" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div><b style="color:blue;">Net Amount:</b><label id="totalLbl16"></label></td>
							   <td width="25%"><div align="left" id="container17" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div></td>
							   <td width="25%"><div align="left" id="container18" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div></td>
						</tr>
						<tr width="300%" height="100%">
								
								<td width="25%"><div align="left" id="container3" style="min-width: 400px; height: 400px; padding-top:2px;margin: 0 auto"></div><b style="color:blue;">Total Count:</b><label id="totalLbl3"></label></td>
								<td width="35%"><div align="left" id="container20" style="min-width: 400px; height: 400px; padding-top:2px;margin: 0 auto"></div>
								<td width="35%"><div align="left" id="container21" style="min-width: 400px; height: 400px; padding-top:2px;margin: 0 auto"></div>
								<td width="35%"><div align="left" id="container22" style="min-width: 400px; height: 400px; padding-top:2px;margin: 0 auto"></div>
								
								<!--<label for="days">Days: </label><Input id="days" name="days" type="text"  />-->
								Expiring in <select name="days" id="days" class="input_field_mdropdown validate[optional]" onchange="myFunction()">
									<option value="0">0</option>
									<option value="5">5</option>
									<option value="10">10</option>
									<option value="15">15</option>
									<option value="20">20</option>
									<option value="25">25</option>
									<option value="30">30</option>
								</select>Days
						</tr>
						<tr width="300%" height="100%">
								<td width="25%"><div align= "right"  id="container23" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto"></div><b style="color:blue;">Net Amount:</b><label id="totalLbl23"></label></td>
								<td width="25%"><div align= "right"  id="container24" style="min-width: 200px; height: 200px; padding-top:2px;margin: 0 auto">
								
						</tr>
					</table>
				</form>
			</div>		
		</div>
	</body>
</html>