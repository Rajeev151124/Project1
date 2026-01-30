<%@page import="com.google.gson.JsonArray"%>
<html>
<head>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css"> 
		<script src="js/jquery-1.js" type="text/javascript"></script>
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>
		
<style>
.floor {
    border: 1px solid #FF0000;
    display: inline-block;
    padding: 0 4px;
    width: 99%;
}
.nursingStation {
    border: 1px solid #808080;
    display: inline-block;
    float: left;
    margin: 10px 5px;
    width: 48%;
}
.category {
    border: 1px solid #EEEEEE;
    margin: 9px;
}

.category > span {
    line-height: 31px;
    margin-left: 12px;
}
.icons {
    display: inline-flex;
    list-style: none outside none;
    margin: 0px;
    padding: 0;
}
.category > ul {
    display: block;
    margin: 0;
    padding: 0;
	line-height: 10px;
}
.category > ul > li {
    border: 1px solid #CECECE;
    display: inline-block;
    height: 130px;
    list-style: none outside none;
    margin: 3px;
    width: 158px;
}
.category > ul > li > a {
    background-repeat: no-repeat;
    background-size: 90px 40px;
	display: inline-block;
    height: 40px;
	margin: 22px;
    width: 90px;
	
}
.B {
    background-image: url("images/full.png");
}
.A {
    background-image: url("images/empty.png");
}
.M{
    background-image: url("images/maintanence.png");
}
.O{
    background-image: url("images/Occupied.png");
}
.MD{
    background-image: url("images/Medical_Discharge.png");
}
.FD{
    background-image: url("images/Finance_Discharge.png");
}
.RC{
    background-image: url("images/Room_Cleaning.png");
}
/*Lab Information*/
.collected{
	background-image: url("images/blood_ac.png");
	height: 22px;
	width: 22px;
	background-size: 26px 22px;
	padding: 0px 3px;
	display: inline-block;
	margin-left: 5px;
}
.pending{
	background-image: url("images/blood_ic.png");
	height: 22px;
	width: 22px;
	background-size: 26px 22px;
	padding: 0px 3px;
	display: inline-block;
	margin-left: 5px;
}
/*Finance Information*/
.active{
	background-image: url("images/finance_ac.png");
	background-size: 26px 22px;
    display: inline-block;
    height: 22px;
    margin-right: 3px;
    padding: 0 3px;
    width: 20px;
}
.inActive{
	background-image: url("images/finance_ic.png");
	background-size: 26px 22px;
    display: inline-block;
    height: 22px;
    margin-right: 3px;
    padding: 0 3px;
    width: 20px;
}
/*Allergies*/
.open{
	background-image: url("images/allergy_ac.png");
	height: 24px;
	margin-right: 3px;
    padding: 0 3px;
    width: 16px;
	display: inline-block;
}
.close{
	background-image: url("images/allergy_ic.png");
	height: 24px;
	margin-right: 3px;
    padding: 0 3px;
    width: 16px;
	display: inline-block;
}
/*Medication*/
.yes{
	background-image: url("images/MI_MAR.gif");
	height: 22px;
	width: 22px;
	background-size: 26px 22px;
	padding: 0px 3px;
	display: inline-block;
}
.no{
	background-image: url("images/MI_MAR_INACTIVE.gif");
	height: 22px;
	width: 22px;
	background-size: 26px 22px;
	padding: 0px 3px;
	display: inline-block;
}
/*Pending Services*/
.notConfirmed{
	background-image: url("images/Hourglass_icon.gif");
	height: 20px;
	width: 22px;
	background-size: 27px 22px;
	padding: 0px 3px;
	display: inline-block;
}
.confirmed{
	background-image: url("");
	height: 20px;
	width: 22px;
	background-size: 27px 22px;
	padding: 0px 3px;
	display: inline-block;
}
#wrapper1 {
    background-color: #FFFFFF;
    background-image: url("images/cgsl_logo_watermark.jpg");
    background-position: center center;
    background-repeat: no-repeat;
    border: 2px solid #FFFFFF;
    border-radius: 10px;
    box-shadow: 0 0 3px #AAAAAA;
    /*  height: 100%;
  overflow: scroll; */
    width: 100%;
}
.ttip {
    position: absolute;
    width: 350px;
	color: #fff;
    padding: 20px;
    -webkit-box-shadow: 0 1px 2px #303030;
    -moz-box-shadow: 0 1px 2px #303030;
    box-shadow: 0 1px 2px #303030;
    border-radius: 8px 8px 8px 8px;
    -moz-border-radius: 8px 8px 8px 8px;
    -webkit-border-radius: 8px 8px 8px 8px;
    -o-border-radius: 8px 8px 8px 8px;
    background-image:-moz-linear-gradient(top, #FFFFFF, #7463AA);
    background-image: -webkit-gradient(linear, left top, left bottom, from(#F45000), to(#FF8000));
	filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#F45000', endColorstr='#FF8000', GradientType=0);
    background-color:#000;
    display: none
}
.large {
    display: none;
    position: absolute;
    background: #FFF;
    padding: 0px;
    z-index: 10;
    min-height: 0px;
    min-width: 0px;
    color: #336699;
}
</style>
	<script>
		window.moveTo(0,0); 
		window.resizeTo(screen.availWidth ,screen.availHeight); 
		window.setTimeout(function(){ document.location.reload(true); }, 500000);//reloaded for every 8 Minutes
		var floor = '';
		var floor123 = '';
		<% String floorvar="";%>
		var bedDetails = [];
		<%JsonArray array = (JsonArray)request.getAttribute("list");
		if(array!=null && array.size()>0){%>
			bedDetails = <%=array%>;
			$.each(bedDetails, function(k, v){
				nursingstation = '<div class="nursingStation"><span style="font-size:14px;">'+v["nuractivityDesc"]+'</span>';
				$.each(v["catArray"], function(ke, va){
						rumRow = '<div class="category"><span><b>'+va["catDesc"]+'</b></span><ul>';
						floor123 = va["floorDesc"];
						<% floorvar="<script>document.writeln(floor123);</script>"; %>
						$.each(va["bedArray"], function(key,val){
							bed = '<li><span font size="16"  style="border: 0px solid; text-align:center; display: block; margin-top: 0px; position: relative; background-color: rgb(206, 206, 206);">'+val['bedName']+'</span><span>'+val['patName']+val['gender']+'</span>'+
							'<a class="'+val['bedStatus']+'" title="'+val['patId']+'->'+val['episodeId']+ '->' +val['bedName']+'"></a>'+
							'<ul class="icons">'+
							'<li><a bid="'+val['bedId']+'" episodeId="'+val['episodeId']+'"  class="'+val['lab']+'" title="Lab Info"></a><div id="'+val['bedId']+'"  class="large"><div id="'+val['bedId']+'1" class="ttip"></div></div></li>'+
							'<li><a bid="'+val['bedId']+'" episodeId="'+val['episodeId']+'" class="'+val['medicalDischarge']+'" title="Finance Info"></a><div id="'+val['bedId']+'2" class="large"><div id="'+val['bedId']+'3" class="ttip"></div></div></li>'+
							'<li><a bid="'+val['bedId']+'" episodeId="'+val['episodeId']+'" class="'+val['allergies']+'" title="Allergies Info"></a><div id="'+val['bedId']+'4" class="large"><div id="'+val['bedId']+'5" class="ttip"></div></div></li>'+
							'<li><a bid="'+val['bedId']+'" episodeId="'+val['episodeId']+'" class="'+val['medication']+'" title="Medication Info"></a><div id="'+val['bedId']+'6" class="large"><div id="'+val['bedId']+'7" class="ttip"></div></div></li>'+
							'<li><a bid="'+val['bedId']+'" episodeId="'+val['episodeId']+'" class="'+val['pendingServices']+'" title="Pending Services Info"></a><div id="'+val['bedId']+'8" class="large"><div id="'+val['bedId']+'9" class="ttip"></div></div></li>'+
							'</ul></li>';
							rumRow += bed;
						});
						rumRow += '</ul></div>';
						nursingstation += rumRow
				});
				floor += nursingstation+"</div>";
			});
		<%}%>
		window.onload=function(){
			$('#floor').html(floor);
			if(floor != ""){
				$('#priority_bookbed_table').css('display','table');
			}
			//Allergies
			$('.open').click(function(){
				$(".ttip").fadeOut("fast");
				$(".large").fadeOut("fast");
				var $this = $(this);
				$('#episodeId').val($(this).attr('episodeId'));
				$('#bedId').val($(this).attr('bid'));
				var bed = $('#bedId').val();
				$.ajax({
					type: "POST",
					url: "bookBedSFSAction.do?dispatch=getAllergies&episodeId="+document.getElementById('episodeId').value,
					dataType:"json",
					success: function(data){
						if(data.allergies.length){
							var allergiesList = "<table><tr><th>Allergy</th><th>Allergen</th><th>Reaction</th><th>Status</th></tr><tr>"
							$.each(data.allergies, function(key,val){
								allergiesList += '<td>'+val.allergy+'</td><td>'+val.allergen+'</td><td>'+val.reaction+'</td><td>'+val.status+'</td></tr>';
							});
							allergiesList += "</table>";
							$this.parent().children('#'+bed+'4').html(function() {
								$('#'+bed+'5').css({
									left: $this.position() + '20px',
									top: $this.position() + '50px'
								}).show(50).html(allergiesList);
							}).fadeIn("fast");
						}
					}
				});
			});
			//Finance Information
			$('.active').click(function(){ 
				$(".ttip").fadeOut("fast");
				$(".large").fadeOut("fast");
				var $this = $(this);
				$('#episodeId').val($(this).attr('episodeId'));
				$('#bedId').val($(this).attr('bid'));
				var bed = $('#bedId').val();
				var financeList = "<table><tr><td><b>Finance Settlement is Pending.</b></td></tr></table>";
				$this.parent().children('#'+bed+'2').html(function() {
					$('#'+bed+'3').css({
						left: $this.position() + '20px',
						top: $this.position() + '50px'
					}).show(50).html(financeList);
				}).fadeIn("fast");
				/*$.ajax({
					type: "POST",
					url: "bookBedSFSAction.do?dispatch=getFinanceDetails&episodeId="+document.getElementById('episodeId').value,
					dataType:"json",
					success: function(data){
						if(data.finance.length){
							var financeList = "<table><tr><th>Advance</th><th>Total Amount</th><th>Pending</th></tr><tr>"
							$.each(data.finance, function(key,val){
								financeList += '<td>'+val.advAmt+'</td><td>'+val.totalAmt+'</td><td>'+val.pendingAmt+'</td></tr>';
							});
							financeList += "</table>";
							$this.parent().children('#'+bed+'2').html(function() {
								$('#'+bed+'3').css({
									left: $this.position() + '20px',
									top: $this.position() + '50px'
								}).show(500).html(financeList);
							}).fadeIn("slow");
						}
					}
				});*/
			});
			//Lab Details
			$('.collected').click(function() {
				$(".ttip").fadeOut("fast");
				$(".large").fadeOut("fast");
				var $this = $(this);
				
				$('#episodeId').val($(this).attr('episodeId'));
				$('#bedId').val($(this).attr('bid'));
				var bed = $('#bedId').val();
				$.ajax({
					type: "POST",
					url: "bookBedSFSAction.do?dispatch=getLabDetails&episodeId="+document.getElementById('episodeId').value,
					dataType:"json",
					success: function(data){
						if(data.lab.length){
							var list = "<table><tr><th>Test Name</th><th>Result</th><th>Status</th></tr><tr>"
							$.each(data.lab, function(key,val){
								list += '<td>'+val['testDesc']+'</td><td>'+val['result']+'</td><td>'+val['status']+'</td></tr>';
							});
							list += "</table>";
							$this.parent().children('#'+bed).html(function() {
								$('#'+bed+'1').css({
									left: $this.position() + '20px',
									top: $this.position() + '50px'
								}).show(50).html(list);
							}).fadeIn("fast");
						}
					}
				});
			});
			//Medication
			$('.yes').click(function(){
				$(".ttip").fadeOut("fast");
				$(".large").fadeOut("fast");
				var $this = $(this);
				$('#episodeId').val($(this).attr('episodeId'));
				$('#bedId').val($(this).attr('bid'));
				var bed = $('#bedId').val();
				$.ajax({
					type: "POST",
					url: "bookBedSFSAction.do?dispatch=getMedicationOrders&episodeId="+document.getElementById('episodeId').value,
					dataType:"json",
					success: function(data){
						if(data.medication.length){
							var drugList = "<table><tr><td width=25%><b>Drug Name</b></td><td><b>Status</b></td></tr><tr>"
							$.each(data.medication, function(key,val){
								drugList += '<td width=80%>'+val.drugName+'</td><td>'+val.status+'</td></tr>';
							});
							drugList += "</table>";
							$this.parent().children('#'+bed+'6').html(function() {
								$('#'+bed+'7').css({
									left: $this.position() + '20px',
									top: $this.position() + '50px'
								}).show(50).html(drugList);
							}).fadeIn("fast");
						}
					}
				});
			});
			//Pending services
			$('.notConfirmed').click(function(){
				$(".ttip").fadeOut("fast");
				$(".large").fadeOut("fast");
				var $this = $(this);
				$('#episodeId').val($(this).attr('episodeId'));
				$('#bedId').val($(this).attr('bid'));
				var bed = $('#bedId').val();
				$.ajax({
					type: "POST",
					url: "bookBedSFSAction.do?dispatch=getPendingServices&episodeId="+document.getElementById('episodeId').value,
					dataType:"json",
					success: function(data){
						if(data.pendingServices.length){
							var pendingOrders = "<table>";
							$.each(data.pendingServices, function(key,val){
								pendingOrders = pendingOrders+"<tr><td colspan=2><b>"+val.servGroupName+"</b></td></tr>";
								$.each(val["servArray"], function(ke, va){
									pendingOrders = pendingOrders+"<tr><td width=50%>"+va.serviceName+"</td><td>"+va.orderDate+"</td></tr>";
								});
							});
							pendingOrders = pendingOrders+"</table>";
							$this.parent().children('#'+bed+'8').html(function() {
								$('#'+bed+'9').css({
									left: $this.position() + '20px',
									top: $this.position() + '50px'
								}).show(50).html(pendingOrders);
							}).fadeIn("fast");
						}
					}
				});
			});
			$('.ttip').mouseleave(function() {
				$(this).hide(50);
				$(".large").fadeOut("fast");
			});
		}
		
	</script>
</head>
<body>
	<div id="content">
		<div id="wrapper1">
			<div style="" id="titletxt">
				<h3><%=floorvar%></h3> 
			</div>
			<div id="floor" class="floor" ></div>
			<table id="priority_bookbed_table" >
				<TR>
					<td class="availabledates" width="30"></td>							
					<td class="">Available</td>
					<td class="bookeddates" width="30" height="30"></td>							
					<td class="">Booked</td>
					<td class="occupieddates" width="30"></td>							
					<td class="">Occupied</td>
					<td class="medicalDischarge" width="30"></td>							
					<td class="">Medical Discharge</td>
					<td class="financialDischarge " width="30"></td>							
					<td class="">Financial Discharge</td>
					<!--<td class="maintenancedates" width="30"></td>							
					<td class="">Maintenance</td> -->
					<td class="roomCleaning" width="30"></td>
					<td class="">RoomCleaning/Bed Transfer</td>
				</TR>
				<input type="hidden" id="patientId" name="patientId"/>
				<input type="hidden" id="episodeId" name="episodeId"/>
				<input type="hidden" id="bedId" name="bedId"/>
			</table>
		</div>
	</div>
</body>
</html>