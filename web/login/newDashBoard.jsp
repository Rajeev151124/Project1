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
	$(function() {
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

	function count_refresh5(data) {	
		var colors = Highcharts.getOptions().colors;
		chart1 = new Highcharts.Chart({
		chart: {
			type: 'pie',
			renderTo : 'container5',
			options3d: {
					enabled: true,
					alpha: 45
				}
		},		
		title: {
				text: 'Total Revenue'
			},
			tooltip: {
           formatter: function() {
               return '<b>' + this.point.name + '</b> = ' + this.y;
           }
             },
			plotOptions: {
				pie: {
					allowPointSelect: true,
					cursor: 'pointer',
					dataLabels: {
						style: { fontFamily: '\'Lato\', sans-serif', lineHeight: '18px', fontSize: '10px' },
						formatter :function() {
						return '<b>' +this.point.name +': '+this.y ;'</b>'
						},
						enabled: true
					},
					showInLegend: true
				}
			}, 
		 series: [{
			name: 'Brands',
                colorByPoint: true,
                data: [{
					name : 'Registration Amount',
                     y: data.registrationAmt
                },{
					name : 'OP Pharmacy Amount',
                     y: data.opPharmacyAmt 
                },
				{
					name : 'OP Amount',
                    y: data.opAmt
                },{
					name : 'IP Amount',
                     y: data.ipAmt
                }
				
				]
		}],
		exporting: {
						enabled: true // for print and download 
					}
				
			});
			
		var ipAmt = data.ipAmt ; 
		var opAmt = data.opAmt;
		var diagnosticAmt = data.diagnosticsAmt;
		var opPharmacy = data.opPharmacyAmt;
		var registration = data.registrationAmt;
		document.getElementById('IPDept').value = ipAmt;
		document.getElementById('OPDept').value = opAmt;
		document.getElementById('diagnosticsDept').value = diagnosticAmt;
		document.getElementById('OPPharmacyDept').value = opPharmacy;
		document.getElementById('registrationDept').value = registration;
		
		
	}



	function count_refresh6(data) {	
		var colors = Highcharts.getOptions().colors;
		chart1 = new Highcharts.Chart({
		chart: {
			type: 'pie',
			renderTo : 'container6',
			options3d: {
					enabled: true,
					alpha: 45
				}
		},					
		title: {
				text: 'Outstanding and Refund'
			},
			tooltip: {
           formatter: function() {
               return '<b>' + this.point.name + '</b> = ' + this.y;
           }
             },
			plotOptions: {
				pie: {
					allowPointSelect: true,
					cursor: 'pointer',
					dataLabels: {
						style: { fontFamily: '\'Lato\', sans-serif', lineHeight: '18px', fontSize: '10px' },
						formatter :function() {
						return '<b>' +this.point.name +': '+this.y;'</b>'
						},
						enabled: true
					},
					events: {
                     click: function () {
                        tableFilter(this.series.name,this.y,this.name);
                     }
					},
					showInLegend: true
				}
			}, 
		 series: [{
			name: 'Brands',
                colorByPoint: true,
                data: [
				{
					name : 'Refund Amount',
                    y: data.refundAmt
                },
				{
					name : 'Outstanding Amount',
                   y: data.grossAmt
                }
				]
		}],		
		exporting: {
						enabled: true // for print and download 
					}					
			});			
			var refundAmt = data.refundAmt; 
		var grossAmt = data.grossAmt;
				
		document.getElementById('refundAmt').value = refundAmt;
			document.getElementById('grossAmt').value = grossAmt;
	}
	


	function count_refresh7(data) {
		var colors = Highcharts.getOptions().colors;
		chart1 = new Highcharts.Chart({
		chart: {
			type: 'pie',
			renderTo : 'container7',
			options3d: {
					enabled: true,
					alpha: 45
				}
		},		
		title: {
				text: 'TOTAL Collections'
			},
			tooltip: {
           formatter: function() {
               return '<b>' + this.point.name + '</b> = ' + this.y;
           }
             },
			plotOptions: {
				pie: {
					allowPointSelect: true,
					cursor: 'pointer',
					dataLabels: {
						style: { fontFamily: '\'Lato\', sans-serif', lineHeight: '18px', fontSize: '10px' },
						formatter :function() {
						return '<b>' +this.point.name +': '+this.y ;'</b>'
						},
						enabled: true
					},
					showInLegend: true
				}
			}, 
		 series: [{
			name: 'Brands',
                colorByPoint: true,
                data: [
				{
                    name : 'Registration Amount',
                     y: data.cashAmt
                   
                },
				{
					name : 'OP Collection ',
                    y: data.creditAmt
                },
				{
					name : 'IP Collection ',
                    y: data.insuranceAmt
                },{
					name : 'Deposit',
                    y: data.deposite
                },
				]
		}],		
		exporting: {
						enabled: true // for print and download 
					}				
			});		
			
		var authorize = data.authorizeAmt ; 
		var discount =data.discountAmt;
		var cancellationAmount = data.cancellationAmt;
		var cashAmt = data.cashAmt;
		var creditAmt = data.creditAmt;
		var insuranceAmt = data.insuranceAmt;
		var deposite = data.deposite;
		
		document.getElementById('authorizeAmount').value = authorize;
		document.getElementById('disAmt').value = discount;
		document.getElementById('cancellationAmount').value = cancellationAmount;
		document.getElementById('cashAmt').value = cashAmt;
		document.getElementById('creditAmt').value = creditAmt;
		document.getElementById('insuranceAmt').value = insuranceAmt;
		document.getElementById('deposite').value = deposite;
	}
	
	
	function count_refresh8(data) {
		var colors = Highcharts.getOptions().colors;
		chart1 = new Highcharts.Chart({
		chart: {
			type: 'pie',
			renderTo : 'container8',
			options3d: {
					enabled: true,
					alpha: 45
				}
		},
		title: {
				text: 'Total Patient Count'
			},
			tooltip: {
           formatter: function() {
               return '<b>' + this.point.name + '</b> = ' + this.y;
           }
             },
			plotOptions: {
				pie: {
					allowPointSelect: true,
					cursor: 'pointer',
					dataLabels: {
						style: { fontFamily: '\'Lato\', sans-serif', lineHeight: '18px', fontSize: '9.5px',align : 'left' },
						formatter :function() {
						return '<b>' +this.point.name +': '+this.y;'</b>'
						},
						enabled: true
					},
					showInLegend: true
				}
			}, 
		 series: [{
			name: 'Brands',
                colorByPoint: true,
                data: [
				{
					name : 'OP Patient',
                    y: data.cashPatient
                },
				{
					name : 'IP Patient',
                    y: data.creditPatient
                },
				{
					name : 'Day Care Patient',
                    y: data.insurancePatient
                },
				{
					name : 'Diagnostic Patient',
                	    y: data.diagpatcount
                },
				{
					name : 'Health Check Patient',
                   y: data.healthCheckct
                },
				{
					name : 'Emergency Patient',
                    y: data.emgpatcount
                },
				{
					name : 'Procedure Patient',
                  y: data.procpatcount
                },
				{
					name : 'Radiotheraphy Patient',
                  y: data.radthpatcount
                }
				
				]
		}],
		exporting: {
						enabled: true // for print and download 
					}
			});			
		var cashPat = data.cashPatient ; 
		var creditPat = data.creditPatient;
		var insurancePat = data.insurancePatient;	
        var diagpatcount = data.diagpatcount;
        var healthCheckct = data.healthCheckct;
        var emgpatcount = data.emgpatcount;
        var procpatcount = data.procpatcount;
        var radthpatcount = data.radthpatcount;		
        var procpatcount = data.procpatcount;
		
		document.getElementById('cashPatient').value = cashPat;
		document.getElementById('creditPatient').value = creditPat;
		document.getElementById('insurancePatient').value = insurancePat;
		document.getElementById('diagpatcount').value = diagpatcount;
		document.getElementById('healthCheckct').value = healthCheckct;
		document.getElementById('emgpatcount').value = emgpatcount;
		document.getElementById('procpatcount').value = procpatcount;
		document.getElementById('radthpatcount').value = radthpatcount;
		
	}
	
	$(document).ready(function() {
		$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
		$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
		$("#dashboardForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		searchAllDashBoardValues();
	});
	
	
	function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
	function searchAllDashBoardValues() {
	var fromDate	=	document.getElementById('fromDate').value;
	var toDate		=	document.getElementById('toDate').value;
	if(document.getElementById('toDate').value==""){
					alert("Enter to date");
					window.focus();	
					return false;
				}else{
					var fdate = new Date();
					var frmArr = document.getElementById('fromDate').value.split("/");
					fdate.setFullYear(frmArr[2],frmArr[1]-1,frmArr[0]);
					var tDate = new Date();
					var toArr = document.getElementById('toDate').value.split("/");
					tDate.setFullYear(toArr[2],toArr[1]-1,toArr[0]);
					if(tDate.getTime() < fdate.getTime()){
						return false;
					}else{
						$.ajax({
			type: "GET",
			url: "ManagmentDashboardNewAction.do?dispatch=searchAllDashBoardValues&fromDate="+fromDate+"&toDate="+toDate+"",
			dataType:"json",
			success: function(data){
				if(data.Dashboard.length){
					$.each(data.Dashboard, function(i,data){
					
						count_refresh5(data);
						count_refresh6(data);
						count_refresh7(data);
						count_refresh8(data);
					});
				}
			}
		});
					}
					}
			
    }		
	function callPrint() {
		var fromDt =  document.getElementById("fromDate").value;
		var toDt =  document.getElementById("toDate").value; 
	
		var cash = document.getElementById("cash").value;
		var credit = document.getElementById("credit").value;
		var insurance = document.getElementById("insurance").value;
		var grossAmt = document.getElementById("grossAmt").value;
		var refundAmt = document.getElementById("refundAmt").value;
		
		var ipAmt = document.getElementById('IPDept').value ;
		var opAmt = document.getElementById('OPDept').value;
		var diagnosticAmt = document.getElementById('diagnosticsDept').value ;
		var opPharmacy = document.getElementById('OPPharmacyDept').value ;
		var registration = document.getElementById('registrationDept').value ;
		
		var authorize = document.getElementById('authorizeAmount').value ;
		var discount = document.getElementById('disAmt').value  ; 
		var cancellationAmount = document.getElementById('cancellationAmount').value  ;
		var cashAmt = document.getElementById('cashAmt').value;
		var creditAmt = document.getElementById('creditAmt').value;
		var insuranceAmt = document.getElementById('insuranceAmt').value;
		var deposite = document.getElementById('deposite').value;
		
		var cashPatient = document.getElementById("cashPatient").value;
		var creditPatient = document.getElementById("creditPatient").value;
		var insurancePatient = document.getElementById("insurancePatient").value;
		var diagpatcount = document.getElementById("diagpatcount").value;	
		var healthCheckct = document.getElementById("healthCheckct").value;
		var emgpatcount = document.getElementById("emgpatcount").value;
		var procpatcount = document.getElementById("procpatcount").value;
		var radthpatcount = document.getElementById("radthpatcount").value;
		
		var queryString 	= 	"";				
		queryString 		= 	queryString +"&fromDt="+fromDt+"&toDt="+toDt+"&cash="+cash+"&credit="+credit+"&ipAmt="+ipAmt+"&opAmt="+opAmt+"&diagnosticAmt="+diagnosticAmt+"&opPharmacy="+opPharmacy+"&registration="+registration+"&authorize="+authorize+"&discount="+discount+"&insurancePatient="+insurancePatient+"&creditPatient="+creditPatient+"&cashPatient="+cashPatient+"&insurance="+insurance+"&cancellationAmount="+cancellationAmount+"&diagpatcount="+diagpatcount+"&healthCheckct="+healthCheckct+"&emgpatcount="+emgpatcount+"&procpatcount="+procpatcount+"&cashAmt="+cashAmt+"&creditAmt="+creditAmt+"&insuranceAmt="+insuranceAmt+"&refundAmt="+refundAmt+"&grossAmt="+grossAmt+"&deposite="+deposite+"&radthpatcount="+radthpatcount;  

				if(toDt==""){
					alert("Enter to date");
					window.focus();	
					return false;
				}else{
					var fdate = new Date();
					var frmArr = fromDt.split("/");
					fdate.setFullYear(frmArr[2],frmArr[1]-1,frmArr[0]);
					var tDate = new Date();
					var toArr = toDt.split("/");
					tDate.setFullYear(toArr[2],toArr[1]-1,toArr[0]);
					if(tDate.getTime() < fdate.getTime()){
						alert("Date past "+fromDt);
						window.focus();	
						return false;
					}else{
						window.open('login/tabularDASHBOARD.jsp?'+queryString,'','width=750,height=900');	
						window.focus();	
					}
					}
		
		
		window.focus();	
	}
 //	  window.setTimeout(function(){ document.location.reload(true); }, 60000);//reloaded for every 1 Minute
</script>
	</head>	
	<body>
		<div id="content">            
            <div id="wrapper1">
				<form id="dashboardForm" name="dashboardForm" action="ManagmentDashboardNewAction.do" method="post"> 
					<div style="" id="titletxt">
					   <h3>CEO Dashboard</h3>    
					</div>
					<div>
						<table id="bed_status_info" width="100%" style="display: block;">
						<tbody>
							<tr>
								<td>From Date</td>
								<td><input type="text" id="fromDate" name="fromDate" readonly class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
								<td>To Date</td>
								<td><input type="text" id="toDate" name="toDate" readonly class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
								<td><input type="button" id="search" name="search" value="Search" onclick= "searchAllDashBoardValues()";/></td>
								<td><input type="button" id="print" name="print" value="Print" onclick="callPrint()"/></td>
							</tr>
						</tbody>
						</table>
					</div>
					
					<table border ="1" width="100%" >
						<tr width="100%" height="40%">
							<td width="25%"><div align="left" id="container5" style="min-width:300px; height: 320px; padding-top:2px;margin: 0 auto"></div></td>
							<td width="25%"><div align="left" id="container6" style="min-width: 300px; height: 320px; padding-top:2px;margin: 0 auto"></div></td>							
						</tr>	
						<tr width="100%" height="50%">
						<td width="25%"><div align="left" id="container7" style="min-width: 300px; height: 320px; padding-top:2px;margin: 0 auto"></div></td>	
							<td width="25%"><div align="left" id="container8" style="min-width: 420px; height: 390px; padding-top:2px;margin: 0 auto"></div></td>	
						</tr>
					</table>
					<!-- Hidden  variables stores a value and passes to tabularDASHBOARD jsp  	-->
					
					<td ><input type="hidden" id="cash" name="cash"/></td>		
					<td> <input type="hidden" id="credit" name="credit"/></td>	
					<td> <input type="hidden" id="insurance" name="insurance"/></td>						
					
					<td><input type="hidden" id="disAmt" name="disAmt"/></td>		
					<td><input type="hidden" id="grossAmount" name="grossAmount"/></td>		
					<td><input type="hidden" id="refundAmount" name="refundAmount"/></td>		
					<td><input type="hidden" id="cancellationAmount" name="cancellationAmount"/></td>		
					<td><input type="hidden" id="authorizeAmount" name="authorizeAmount"/></td>	
					
					<td><input type="hidden" id="IPDept" name="IPDept"/></td>		
					<td><input type="hidden" id="OPDept" name="OPDept"/></td>		
					<td><input type="hidden" id="diagnosticsDept" name="diagnosticsDept"/></td>		
					<td><input type="hidden" id="OPPharmacyDept" name="OPPharmacyDept"/></td>		
					<td><input type="hidden" id="registrationDept" name="registrationDept"/></td>
						
					<td ><input type="hidden" id="insurancePatient" name="insurancePatient"/></td>		
					<td> <input type="hidden" id="cashPatient" name="cashPatient"/></td>
					<td> <input type="hidden" id="creditPatient" name="creditPatient"/></td>
                    <td> <input type="hidden" id="diagpatcount" name="diagpatcount"/></td>	
                    <td> <input type="hidden" id="healthCheckct" name="healthCheckct"/></td>	
                    <td> <input type="hidden" id="emgpatcount" name="emgpatcount"/></td>	
                    <td> <input type="hidden" id="procpatcount" name="procpatcount"/></td>
					<td> <input type="hidden" id="Radiotherapy" name="Radiotherapy"/></td>
                    <td> <input type="hidden" id="cashAmt" name="cashAmt"/></td>
                    <td> <input type="hidden" id="creditAmt" name="creditAmt"/></td>	
                    <td> <input type="hidden" id="insuranceAmt" name="insuranceAmt"/></td>	
                    <td> <input type="hidden" id="grossAmt" name="grossAmt"/></td>
                    <td> <input type="hidden" id="refundAmt" name="refundAmt"/></td>
                    <td> <input type="hidden" id="deposite" name="deposite"/></td>		
                    <td> <input type="hidden" id="radthpatcount" name="radthpatcount"/></td>						
				</form>
			</div>	
			
		</div>
	</body>
</html>