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
<script>
		var rumRow='';
		var bedDetails = [];
		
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
		
		window.onload=function(){
			document.getElementById("bookingId").value = opener.document.getElementById("bookingId").value;
			document.getElementById("treatmentId").value = opener.document.getElementById("treatmentId").value;
		<% 	if(request.getAttribute("status")!=null){
				String status=(String)request.getAttribute("status");%>
				jQuery.blockUI({ 
					theme:     true, 
					title:    'BED BOOKING', 
					message:  '<%=status%>', 
					timeout:   3000 
				});
				//window.close();
		<%	}  %>
			console.log("booking id"+document.getElementById("bookingId").value);
			console.log("treatment id"+document.getElementById("treatmentId").value);
			$('#category').html(rumRow);
			$('.A').click(function(){
				$('.A').removeClass('S');
				$(this).addClass('A S');
				$('#bedID').val($(this).attr('bid'));
				//alert("bed id : "+$('#bedID').val());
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
				//bed = '<li><a bid="'+val['bedId']+'" class="'+val['bedStatus']+'" title="'+val['bedName']+"->"+val['bedCode']+'"></a></li>';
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
				<h3>Bed View</h3>    
			</div>
			<form name="emergencybookbed"  id="emergencybookbed" method="post" action="bookBedSFSAction.do">
				<div id="category" class="category"></div>
				<table id="priority_bookbed_table" >
					<TR> 
						<td class="bookeddates" width="20"></td>							
						<td class="">Booked</td>
						<td class="maintenancedates" width="20"></td>							
						<td class="">Maintenance</td>
						<td class="availabledates" width="20"></td>							
						<td class="">Available</td>
						<td class="occupieddates" width="20"></td>							
						<td class="">Occupied</td>
					</TR>
					<TR>
						<td align="left" colSpan=4>
							<input type="submit"   name="bookbed" id="bookbed" value="Book Bed" onclick="set('updateBedInScndryTriage'); return bookingvalidations()"/>
							<input type="hidden" id="dispatch" name="dispatch" />
							<input type="hidden" name="bedID" id="bedID"/>
							<input type="hidden" id="bookingId" name="bookingId" value="" />
							<input type="hidden" id="treatmentId" name="treatmentId" value= "" />	
						</td>
					</TR>
				</table>
			</form>
		</div>
	</div>
</body>
</html>