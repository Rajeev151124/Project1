
<html>
<head>
	<style>
	
	table td  {
		border:1px solid #ccc;
	}
</style>
	
	<link href="css/mainstyle.css " type="text/css" rel="stylesheet">
	<link href="css/style.css " type="text/css" rel="stylesheet">	
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<script src="autocompleteManager/cgslJquery.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>	
	
	<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>	
	<script>
		var title = "";
		$(document).ready(function () {
			document.getElementById('InvestTbl').innerHTML = window.opener.document.getElementById('InvestTbl').innerHTML;
			document.getElementById('RevenueTbl').innerHTML = window.opener.document.getElementById('RevenueTbl').innerHTML;
			document.getElementById('SummaryTbl').innerHTML = window.opener.document.getElementById('SummaryTbl').innerHTML;
			document.getElementById('OpdTbl').innerHTML = window.opener.document.getElementById('OpdTbl').innerHTML;
			document.getElementById('IndoorTbl').innerHTML = window.opener.document.getElementById('IndoorTbl').innerHTML;
			document.getElementById('OutdoorTbl').innerHTML = window.opener.document.getElementById('OutdoorTbl').innerHTML;
			document.getElementById('BedusageTbl').innerHTML = window.opener.document.getElementById('BedusageTbl').innerHTML;
			document.getElementById('IpdTbl').innerHTML = window.opener.document.getElementById('IpdTbl').innerHTML;
			document.getElementById('DischargeAnalysisTbl').innerHTML = window.opener.document.getElementById('DischargeAnalysisTbl').innerHTML;
			document.getElementById('DischargeTbl').innerHTML = window.opener.document.getElementById('DischargeTbl').innerHTML;
			document.getElementById('Date').innerHTML = window.opener.document.getElementById('fromDate').value;
		
		
		
		
		
				
				title = '<%=request.getParameter("boxtype")%>';
				
			
			  document.getElementById('titletxt1').innerHTML = title;
			 
			if(title == "INVESTIGATION / PROCEDURE (For All Encounter)"){
				document.getElementById('InvestTbl').style.display = 'table';
			}
			if(title == "TOTAL REVENUE BREAKUP(YTD)"){
				document.getElementById('RevenueTbl').style.display = 'table';
			}
			if(title == "DEPARTMENT WISE BUSINESS FOR OPD"){
				document.getElementById('OpdTbl').style.display = 'table';
			}
			if(title == "BED USAGE"){
				document.getElementById('BedusageTbl').style.display = 'table';
			}if(title == "OUT DOOR"){
				document.getElementById('OutdoorTbl').style.display = 'table';
			}
			if(title == "IN DOOR"){
				document.getElementById('IndoorTbl').style.display = 'table';
			}
			if(title == "DEPARTMENT WISE BUSINESS FOR IPD"){
				document.getElementById('IpdTbl').style.display = 'table';
			}
			if(title == "DISCHARGE ANALYSIS"){
				document.getElementById('DischargeAnalysisTbl').style.display = 'table';
			}
			if(title == "PATIENT LEVEL ANALYSIS"){
				document.getElementById('DischargeTbl').style.display = 'table';
			}
			if(title == "COLLECTION SUMMARY REPORT"){
				document.getElementById('SummaryTbl').style.display = 'table';
			}
				
					
			});	
		
		
			
	</script>
	</head>
<body>
         
	           
		<div id="wrapper_report1">
			<div style="height:auto" id="titletxt">
				<h3><b><span id="titletxt1"></span> ON <span id="Date"></span></b></h3>
			</div>
			

			
			<form name="fullView" method="post" id="fullView">
			<table id="InvestTbl" name="InvestTbl" style="display:none"  class="display">
			</table>
			<table id="RevenueTbl" name="RevenueTbl" style="display:none;" class="display">

			</table>
			<table id="IndoorTbl" name="IndoorTbl" style="display:none;" class="display">

			</table>
			<table id="OutdoorTbl" name="OutdoorTbl" style="display:none;" class="display">

			</table>
			<table id="BedusageTbl" name="BedusageTbl" style="display:none;" class="display">

			</table>
			<table id="OpdTbl" name="OpdTbl" style="display:none;" class="display">

			</table>
		    <table id="IpdTbl" name="IpdTbl" style="display:none;" class="display">

			</table>
			<table id="DischargeTbl" name="DischargeTbl" style="display:none;" class="display">

			</table>
		    <table id="DischargeAnalysisTbl" name="DischargeAnalysisTbl" style="display:none;" class="display">

			</table>
			<table id="SummaryTbl" name="SummaryTbl" style="display:none;" class="display">

			</table>
				
				
					
			</form>
		</div>
	
  </body>
 
</html>