<%@page import="java.util.Calendar"%>
<%@ page import="java.util.Date" %>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.google.gson.JsonArray"%>
<html>
<head>
	<link type="text/css" rel="stylesheet" href="css/beds.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>
	<script src="js/jquery-1.js" type="text/javascript"></script>
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<script type="text/javascript" src="js/jquery-ui.min.js"></script>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css"> 
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<style>
		#wrapper{
			height: auto !important;
		}
	</style>
<script>
		var rumRow='';
		var bedDetails = [];
		$(document).ready(function () {
		    $("#emergencybookbed").submit(function () {
		        $(".submitBtn").attr("disabled", true);
		        return true;
		    });
		});
		function set(target){
			document.emergencybookbed.dispatch.value=target;
		}
		
		function bookingvalidations(target){
			var bedId = $('#bedID').val();
			if(bedId == 0 || bedId==""|| bedId=="null"){
				jQuery.blockUI( { 
							theme:     true, 
							title:    'BED BOOKING', 
							message:  'Please Choose One Bed', 
							timeout:   2000 
						});
				return false;
			} 				
		}
		function getPayerAndCstmrGrp(){
			var payerLen = opener.document.getElementById('payerTblLength').value;
			for(var i=1;i<=payerLen;i++){
				if(opener.document.getElementById('payerCheck'+i).checked){
					document.getElementById("payer").value	= opener.document.getElementById('payerPlan'+i).value;
					document.getElementById("payerTarrif").value	= opener.document.getElementById('payerTarrif'+i).value;
					document.getElementById("customerGrp").value = opener.document.getElementById('customerGroup'+i).value;
				}
			}
		}
		<%SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Calendar cal 	= 	Calendar.getInstance();
		cal.setTime(new Date(System.currentTimeMillis()));
		cal.add(Calendar.HOUR_OF_DAY, 1);
		String fromDate = sdf.format(new Date(System.currentTimeMillis()));
		String toDate = sdf.format(cal.getTime());
		%>
		
		window.onload=function(){
			document.getElementById("patientID").value	=	opener.document.getElementById("patientId").value;
			document.getElementById("treatmentId").value=	opener.document.getElementById("treatmentId").value;
			document.getElementById("consultingDoctor").value=	opener.document.getElementById("consultingDoctor").value;
			getPayerAndCstmrGrp();
		<% 	if(request.getAttribute("status")!=null){
					String status=(String)request.getAttribute("status");%>
					/*jQuery.blockUI({ 
						theme:     true, 
						title:    'BED BOOKING', 
						message:  '<%=status%>', 
						timeout:   3000 
					});*/
					$('<div></div>').appendTo('body').html('<div><h5><%=status%></h5></div>').dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							Ok: function () {
								window.opener.getEmgBedDetailsInUpdating();
								$(this).dialog("close");
								window.close();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							window.close();
						}
					});
				
		<%	}  %>
			$('#category').html(rumRow);
			$('.A').click(function(){
				$('.A').removeClass('S');
				$(this).addClass('A S');
				$('#bedID').val($(this).attr('bid'));
			});
			$('.B').click(function(){
				$('.A').removeClass('S');
				$('#bedID').val('');
				
			});
			if(rumRow != ""){
				$('#priority_bookbed_table').css('display','block');
			}
		}
		<%JsonArray array = (JsonArray)request.getAttribute("list");
		if(array!=null && array.size()>0){%>
			bedDetails = <%=array%>;
			rumRow = '<ul>';
			$.each(bedDetails, function(key,val){
				bed = '<li><span font-size="12"  style="border: 0px solid; text-align:center; display: block; margin-top: 0px; position: relative; background-color: rgb(206, 206, 206);line-height:13px;">'+val['bedName']+'</span><a bid="'+val['bedId']+'" class="'+val['bedStatus']+'" title="'+val['bedName']+'"></a></li>';
				rumRow+=bed;
			});
		<%}%>
	</script>
</head>
<body>
	<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Emergency Bed View</h3>    
			</div>
			<form name="emergencybookbed"  id="emergencybookbed" method="post" action="bookBedSFSAction.do">
				
				<div id="category" class="category"></div>
				<table id="priority_bookbed_table" >
					<TR>
						<td class="bookeddates" width="20"></td>							
						<td class="">Booked</td>
						<!--<td class="maintenancedates" width="20"></td>							
						<td class="">Maintenance</td> -->
						<td class="availabledates" width="20"></td>							
						<td class="">Available</td>
						<td class="occupieddates" width="20"></td>							
						<td class="">Occupied</td>
					</TR>
					<TR>
						<td align="left" colSpan=4>
							<input type="submit"   name="bookbed" id="bookbed" value="Book Bed" class="submitBtn" onclick="set('bookbedInEpisode'); return bookingvalidations()"/>
							<input type="hidden" name="bedID" id="bedID"/>
							<input type="hidden" name="patientID" id="patientID"/>
							<input type="hidden" name="treatmentId" id="treatmentId"/>
							<input type="hidden" name="consultingDoctor" id="consultingDoctor"/>
							<input type="hidden"  id="fromDate" name="fromDate" value="<%=fromDate%>" /> 
						    <input type="hidden"  id="toDate" name="toDate" value="<%=toDate%>" />
							<input type="hidden" id="dispatch" name="dispatch" />	
							<input type="hidden" id="bookEmg" name="bookEmg"  value="Emergency"/>	
							<input type="hidden" name="payer" id="payer"/>
							<input type="hidden" name="payerTarrif" id="payerTarrif"/>
							<input type="hidden" name="customerGrp" id="customerGrp"/>
						</td>
					</TR>
					
				</table>
			</form>
		</div>
	</div>
</body>
</html>