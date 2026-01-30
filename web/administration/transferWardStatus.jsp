<!DOCTYPE html>
<%@page import="com.google.gson.JsonArray"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="org.hibernate.*"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.SearchBedOutputVO" %>
<% Utility util = Utility.getInstance();%>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link type="text/css" rel="stylesheet" href="css/beds.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>
	
	<script src="js/jquery-1.js" type="text/javascript"></script>
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	
	<script type="text/javascript" src="js/jquery-ui.min.js"></script>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css"> 
	
	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Transfer Bed ::..</title>
		<LINK href="css/style.css" type=text/css rel=stylesheet>
		<script>
			var floor = '';
			function MM_openBrWindow(theURL,winName,features) {
				window.open(theURL,winName,features);
			}
			window.moveTo(0,0); 
			window.resizeTo(screen.availWidth ,screen.availHeight); 
			window.onload = function() {
			<%	if(request.getParameter("selectedBookingID")!=null &&!request.getParameter("selectedBookingID").equals("") ){%>
					document.getElementById("bookingId").value = '<%=request.getParameter("selectedBookingID")%>';
			<%	}
				if(request.getParameter("lineID")!=null &&!request.getParameter("lineID").equals("") ){%>
					document.getElementById("lineId").value = '<%=request.getParameter("lineID")%>';
			<%	}
				if(request.getParameter("reasonID")!=null &&!request.getParameter("reasonID").equals("") ){%>
					document.getElementById("reasonId").value = '<%=request.getParameter("reasonID")%>';
			<%	}
				if(request.getAttribute("status")!=null){
					String status=(String)request.getAttribute("status");
					if(status.equalsIgnoreCase("Bed Transfered Successfully")){%>
						$(function() {
							$( "#bed_dialog_message" ).dialog({
								modal: true,
								buttons: {
									Ok: function() {
										window.opener.document.getElementById('reset').click();
										$( this ).dialog( "close" );
										window.close();
									}
								}
							});
						});
			<%		}else if(status.equalsIgnoreCase("Bed is Not assigned to patient.")){ %>
						$(function() {
							$( "#bed_dialog_message1" ).dialog({
								modal: true,
								buttons: {
									Ok: function() {
										window.opener.document.getElementById('reset').click();
										$( this ).dialog( "close" );
										window.close();
									}
								}
							});
						});
			<%		}else{ %>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'TRANSFER BED', 
							message:  '<%=status%>', 
							timeout:   3000 
						});
			<%		}
				} %>
			}
			function set(target){
				$('#transferbed').prop('disabled', true);	
				setTimeout(function() {
					document.transferfrm.dispatch.value=target;
					$('#transferfrm').submit();					
				}, 300);								
			}
			function bookingvalidations(){
				var bedId = $('#bedID').val();
				var flag=true;	
				if(document.getElementById("checkUnAvailability").checked ) {
					var ratetype = document.getElementById('rateTypeId').value;
					var remarks =   document.getElementById('remarks').value;
					if(ratetype=='' || remarks=="")
					{ 
						flag=false;
					}
				}	
				if(bedId == 0 || bedId==""|| bedId=="null"){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'TRANSFER BED', 
						message:  'Please Select one Bed', 
						timeout:   3000 
					});
					$('#transferbed').prop('disabled', false);
					return false;
				}else if(!flag){
					$("#transferfrm").validationEngine('validate');
					$('#transferbed').prop('disabled', false);
				}else{
					set('transferbed');
				} 				
			}
			function enable() {
				if(document.getElementById("checkUnAvailability").checked ) {
					document.getElementById("check").style.display="table-row";
				}else {
					document.getElementById('rateTypeId').value='';
					document.getElementById("check").style.display="none";
				} 
			}
			var bedDetails = [];
			<%JsonArray array = (JsonArray)request.getAttribute("list");
			if(array!=null && array.size()>0){%>
				bedDetails = <%=array%>;
				$.each(bedDetails, function(k, v){
					nursingstation = '<div class="nursingStation"><span align="center" style="font-size:15px;">'+v["nuractivityDesc"]+'</span>';
					$.each(v["catArray"], function(ke, va){
							
							rumRow = '<div class="category"> <span align="center" style="font-size:12px;">'+va["catDesc"]+'</span><ul>';
							$.each(va["bedArray"], function(key,val){
								bed = '<li><span font size="16"  style="border: 0px solid; text-align:center; display: block; margin-top: 0px; position: relative; background-color: rgb(206, 206, 206);">'+val['bedName']+'</span><span>'+val['patName']+val['gender']+'</span><a catid="'+va['catId']+'" catCode="'+va['catCode']+'" bid="'+val['bedId']+'" class="'+val['bedStatus']+'" title="'+val['patId']+""+val['episodeId']+'"></a></li>';
								rumRow += bed;
							});
							rumRow += '</ul></div>';
							nursingstation += rumRow
					});
					floor += nursingstation+"</div>";
						
				});
			<%}%>
			$(document).ready(function(){
				$("#transferfrm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			});
			
		</script>
	</head>
	<body style="background:#ffffff!important;">
		<form name="transferfrm" id="transferfrm" action="transferingbed.do">
			
			<table width="100%"  border="0" cellpadding="1" cellspacing="1">
				<div id="floor" class="floor" ></div>
				<div id="bed_dialog_message" style="display:none" title="TRANSFER BED">
					<p>Bed Transfered Successfully...</p>
				</div>
			</table>
			<table width="100%"  border="0" cellpadding="1" cellspacing="1">
				<div id="floor" class="floor" ></div>
				<div id="bed_dialog_message1" style="display:none" title="TRANSFER BED">
					<p>Bed is Not assigned to patient..</p>
				</div>
			</table>
			<table id="priority_bookbed_table" style="display:none">
				<tr>
					<td class="availabledates" width="20"></td>							
					<td class="">Available</td>
					<td class="bookeddates" width="20"></td>							
					<td class="">Booked</td>
					<td class="occupieddates" width="20"></td>							
					<td class="">Occupied</td>
					<td class="medicalDischarge" width="20"></td>							
					<td class="">Medical Discharge</td>
					<td class="financialDischarge " width="20"></td>							
					<td class="">Financial Discharge</td>
					<!--<td class="maintenancedates" width="20"></td>							
					<td class="">Maintenance</td> -->
				</tr>
				
			</table>
			<table  width="100%" id="check_unavail_table" style="display:none" >
				<TR>
					<TD>Check UnAvailability
					<input type="checkbox"  id="checkUnAvailability" name="checkUnAvailability" onclick="enable();" /></TD>
				</TR>
				<TR  style="display:none" id="check" >
					<td>
						<table>
							<tr>
								<TD align="right">Rate Type<span class="mandatory">*</span></TD>
					<TD>
						<select id="rateTypeId" name="rateTypeId" class="input_field_ldropdown validate[required]">
						<option value="">Select</option>
			<% 			try {	    
							Hashtable ht		=	util.getRateTypeListForEncBedBook();			
							ArrayList listOfIds =	(ArrayList) ht.get("Ids");
							Integer id			=	0; 
							String desc			=	"";
							if(listOfIds!=null){
								for(int i=0;i<listOfIds.size();i++) {
									id 				= 	Integer.parseInt(listOfIds.get(i).toString());
									desc 			= 	ht.get(id).toString();%>
									<option value="<%=id%>" > <%=desc%></option>
				<% 								
								}
							}
						} catch (Exception e) {
							e.printStackTrace();
						} 	%>
						</select>
					</TD>
					<td>Remarks<span class="mandatory">*</span></td>
					<td><textarea id="remarks" name="remarks" rows="3" cols="25" class="validate[required]" ></textarea></td>
							</tr>
						</table>
					</td>
				</TR> 
				<TR id="transferButton" style="display:none">
					<TH class="tblFooters" align="right" colSpan="1">
						<input type="button"   name="transferbed" id="transferbed" value="Transfer Bed" onclick="bookingvalidations();"/>
						<input name="dispatch" id="dispatch" type="hidden">  
						<input name="bedID" id="bedID" type="hidden">
						<input type="hidden" name="catID" id="catID"/>
						<input type="hidden" name="catCode" id="catCode"/>
						<input type="hidden" name="bookingId" id="bookingId"/>
						<input type="hidden" name="reasonId" id="reasonId"/>
						<input type="hidden" name="lineId" id="lineId"/>
					&nbsp;</TH>
				</TR>
			</table>
		</form>
		<script>
			$('#floor').html(floor);
			$('.A').click(function(){
				$('.A').removeClass('S');
				$(this).addClass('A S');
				$('#bedID').val($(this).attr('bid'));
				$('#catID').val($(this).attr('catid'));
				$('#catCode').val($(this).attr('catCode'));
			});
			 $('.B').click(function(){
				$('.A').removeClass('S');
				$('#bedID').val('');
				$('#catID').val('');
				$('#catCode').val('');
				
			});
			if(floor != ""){
				$('#priority_bookbed_table').css('display','block');
				$('#check_unavail_table').css('display','block');
				$('#transferButton').show();
			}
		</script>	
	</body>
</html>