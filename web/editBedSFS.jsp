<%@page import="com.google.gson.JsonArray"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance();
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
Calendar cal 	= 	Calendar.getInstance();
cal.setTime(new Date(System.currentTimeMillis()));
cal.add(Calendar.DAY_OF_YEAR, 1);
String fromDate=sdf.format(new Date(System.currentTimeMillis()));
String toDate=sdf.format(cal.getTime()); %>
<head>
	<link type="text/css" rel="stylesheet" href="css/clinicalBeds.css"/>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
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
</head>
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
<script>
	window.moveTo(0,0); 
	window.resizeTo(screen.availWidth ,screen.availHeight); 
	$(document).ready(function() {
		$("#bookBedForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
	<% 	if(request.getAttribute("status")!=null){
			String status=(String)request.getAttribute("status");%>
			$('<div></div>').appendTo('body').html('<div><h5><%=status%></h5></div>').dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					Ok: function () {
						$(this).dialog("close");
						if(opener.document.getElementById('wardNumber').value != "" && opener.document.getElementById('bedNumber').value != ""){
							opener.document.getElementById('wardNumber').value="";
							opener.document.getElementById('bedNumber').value="";
							var table = opener.document.getElementById("serviceTbl");
							var tableLength = opener.document.getElementById("serviceTblLength").value;
							if(tableLength!="" && tableLength>0){
								for(var i = table.rows.length - 1; i > 0; i--){
									table.deleteRow(i);
								}
							}
							opener.document.getElementById("serviceTblLength").value="";
						}
						opener.document.getElementById('Search').click();
						window.close();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					window.close();
				}
			});
	<%	}%>
		$("#fromDate").val('<%=fromDate%>');
		$("#toDate").val('<%=toDate%>');
		document.getElementById("patientID").value=opener.document.getElementById("patientId").value;
		document.getElementById("consultingDoctor").value=opener.document.getElementById("consultingDoctor").value;
		document.getElementById("bookingId").value=opener.document.getElementById("bedBookingId").value;
		var skillsSelect = window.opener.document.getElementById("consultingDoctor");
		var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
		document.getElementById("consultingDoctorDesc").value=selectedText;
		getPayerAndCstmrGrp();
		bedViewSearch();
		$('#floorId').val('');//clear the floor Id
		$('#searchFloor').empty();//clear the Searchfloor View
		document.getElementById('priority_bookbed_table').style.display='none';
	});
	function set(target){
		document.bookBedForm.dispatch.value=target;
	}
	function bookingvalidations(){
		var bedId = $('#bedID').val();
		if(bedId == 0 || bedId==""|| bedId=="null"){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'BED SEARCH', 
				message:  'Please Select Bed', 
				timeout:   3000 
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
	function bedViewSearch(){
		$('#floor').empty();
		var floorView = '';
		var patientId=document.getElementById('patientID').value;
		//var episodeId = document.getElementById('episodeId').value;
		$.ajax({
				type: "GET",
				url: "bookBedAction.do?dispatch=searchBedView&patientId="+patientId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(k, v){
							nursingstation = '<div class="nursingStation"><span class="nursingTitle">'+v["nuractivityDesc"]+'</span>';
							$.each(v["catArray"], function(ke, va){
								rumRow = '<div class="category"><fieldset>'+va["catDesc"]+'<ul>';
								$.each(va["bedArray"], function(key,val){
									var patId= val['patId'];
									if(document.getElementById('patientID').value==patId.substring(0,10)){
										bed = '<li style="height:46px"><span font size="14"  style=" font-size:9px; border: 0px solid; text-align:center; display: block; padding: 7px 0; margin: 3px 0 2px;  position: relative; background-color: rgb(206, 206, 206);">'+val['bedName']+'</span><a catid="'+va['catId']+'" bid="'+val['bedId']+'" class="I" title="'+val['patName']+""+val['patId']+'"></a></li>';
									}else{
										bed = '<li style="height:46px"><span font size="14"  style=" font-size:9px; border: 0px solid; text-align:center; display: block; padding: 7px 0; margin: 3px 0 2px;  position: relative; background-color: rgb(206, 206, 206);">'+val['bedName']+'</span><a catid="'+va['catId']+'" bid="'+val['bedId']+'" class="'+val['bedStatus']+'" title="'+val['patName']+""+val['patId']+'"></a></li>';
									}
									
									rumRow += bed;
								});
								rumRow += '</ul></fieldset></div>';
								nursingstation += rumRow
							});
							floorView += nursingstation+"</div>";
						});
						$('#floor').html(floorView);
						if(floorView != ""){
							$('#bed_status_details').css('display','table-row');
						}
					}else{
						$('<div></div>').appendTo('body').html('<div><h5>Bed is not yet booked for this Patient</h5></div>').dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: 'auto', resizable: false,
							buttons: {
								Ok: function () {
									$(this).dialog("close");
									window.close();
								}
							},
							close: function (event, ui) {
								$(this).remove();
								window.close();
							}
						});
					}	
				}
		});
	}
	function searchValidations(){
		var floorID=document.getElementById('floorId').value;
		if(floorID==""){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'BED SEARCH', 
				message:  'Please Select any Floor', 
				timeout:   3000 
			});
			$('#floorId').focus();
			return false;	
		}
		var searchFloor='';
		var floorId=document.getElementById('floorId').value;
		$.ajax({
				type: "GET",
				url: "bookBedAction.do?dispatch=searchBedView&floorId="+floorId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(k, v){
							nursingstation = '<div class="nursingStation"><span class="nursingTitle">'+v["nuractivityDesc"]+'</span>';
							$.each(v["catArray"], function(ke, va){
								rumRow = '<div class="category"><fieldset>'+va["catDesc"]+'<ul>';
								$.each(va["bedArray"], function(key,val){
									bed = '<li style="height:46px"><span font size="16"  style=" font-size:9px; border: 0px solid; text-align:center; display: block; padding: 7px 0; margin: 3px 0 2px;  position: relative; background-color: rgb(206, 206, 206);">'+val['bedName']+'</span><a catid="'+va['catId']+'" bid="'+val['bedId']+'" class="'+val['bedStatus']+'" title="'+val['bedName']+"->"+val['bedCode']+'"></a></li>';
									rumRow += bed;
								});
								rumRow += '</ul></fieldset></div>';
								nursingstation += rumRow
							});
							searchFloor += nursingstation+"</div>";
						});
						$('#searchFloor').html(searchFloor);
						$('.A').click(function(){
							$('.A').removeClass('S');
							$(this).addClass('A S');
							$('#bedID').val($(this).attr('bid'));
							$('#catID').val($(this).attr('catid'));
							
						});
						 $('.B').click(function(){
							$('.A').removeClass('S');
							$('#bedID').val('');
							$('#catID').val('');
						});
						if(searchFloor != ""){
							$('#priority_bookbed_table').css('display','table-row');
						}
					}else{
						$('#searchFloor').empty();
						document.getElementById('priority_bookbed_table').style.display='none';
						jQuery.blockUI({ 
							theme:     true, 
							title:    'BED SEARCH', 
							message:  'No Records Found', 
							timeout:   3000 
						});
					}
				}
		});
		return true;
	}
	
	function enable(){
		if(document.getElementById("checkUnAvailability").checked ) {
			document.getElementById("checkUnAvailRow").style.display="table-row";
		}else{
			document.getElementById('rateTypeId').value='';
			document.getElementById("checkUnAvailRow").style.display="none";
		}
	
	}
	
</script>	
<body>
	<div id="content">            
        <div id="wrapper1">
			<div style="" id="titletxt">
			   <h3>Edit Bed</h3>    
			</div>
			<FORM name="bookBedForm"  id="bookBedForm" method="post" action="bookBedSFSAction.do">
				<TABLE width="100%">
					<TBODY>									 
						<TR >
							<TD width="43%" align=right class="patId">Patient ID</TD>
							<TD ><input type="text" class="input_field_medium" id="patientID" size="15" name="patientID"  maxlength="14" readonly="readonly" /></TD>
						</TR>  
						<TR ><%	java.text.SimpleDateFormat sdf1 = new java.text.SimpleDateFormat("dd/MM/yyyy");
							String date=sdf1.format(new Date());	%>
							<TD width="43%" align="right"> Date [From - To]<span class="mandatory">*</span></TD>
							<TD ><input type="text" class="input_field_small validate[required] text-input datepicker" id="fromDate" name="fromDate"  maxlength="10" readOnly/>
								<input type="text" class="input_field_small validate[required] text-input datepicker" id="toDate" name="toDate" maxlength="10" readOnly/> &nbsp;
							</TD>
						</TR>
						<TR >
							<TD align="right">Doctor <span class="mandatory">*</span></TD>
							<TD ><input type="hidden" class="input_field_medium" id="consultingDoctor" size="15" name="consultingDoctor"  maxlength="14" readonly="readonly" />
							<input type="text" class="input_field_medium" id="consultingDoctorDesc" size="15" name="consultingDoctorDesc"  maxlength="14" readonly="readonly" /></TD>
						</TR> 
						<TR>
							<td align="right">Floor<span class="mandatory">*</span></td>
							<td>
								<select id="floorId" name="floorId" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
						<% 			try {	    
										Hashtable ht		= 	util.getFloorList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										int floorId			=	0;
										if(listOfIds!=null){
											for(int i=0;i<listOfIds.size();i++) {
												id 				= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 			= 	ht.get(id).toString();%>
												<option value="<%=id%>" > <%=desc%></option>
							<% 				}				
										}
									} catch (Exception e) {
										e.printStackTrace();
									} 	%>
								</select>
								&nbsp;
								<input type="button" id="search" name="search" value="Search" onclick="return searchValidations()" />
							</td>
						</TR>
					</TBODY>
				</TABLE>
				<table border="0" align="center" width="100%">
					<tr>
						<td width="50%" valign="top">
							<table width="100%">
								<tr>
									<div id="floor" class="floor" style="pointer-events: none;"></div>
								</tr>
								<tr id="bed_status_details" style="display:none">
									<td>
										<table>
											<tr>
												<td class="availabledates" width="20"></td>							
												<td class="">Available</td>
												<td class="bookeddates" width="20"></td>							
												<td class="">Booked</td>
												<td class="occupieddates" width="20"></td>							
												<td class="">Occupied</td>
												<td class="medicalDischarge" width="20"></td>							
												<td class="">Medical Discharge</td>
												<td class="financialDischarge" width="20"></td>							
												<td class="">Financial Discharge</td>
												<!--<td class="maintenancedates" width="20"></td>							
												<td class="">Maintenance</td> -->
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
						<td width="50%" valign="top">
							<table width="100%">
								<tr>
									<div id="searchFloor" class="searchFloor" ></div>
								</tr>
								<tr id="priority_bookbed_table">
									<td align="left">
										<table width="100%">
											<TR>
												<td style="white-space: nowrap" align="">Reasons For Change<span class="mandatory">*</span></td>
												<td ><select id="reasonForTransfer" name="reasonForTransfer" class="validate[required]">
														<option value=""> Select </option>
											<% 			try{
															Hashtable ht= util.getReasonForTransferList();
															ArrayList listOfIds =(ArrayList)ht.get("Ids");
															int id=0; String desc="";
															if(listOfIds!=null){
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString(); %>
																		<option value="<%=id%>"> <%=desc%> </option>
											<%        			} 
															}
														}catch(Exception ex){ex.printStackTrace();}%>
													</select>
												</td>
												<td style="white-space: nowrap">Check Unavailability</td>
												<td ><input type="checkbox" id="checkUnAvailability" name="checkUnAvailability" onClick="enable();"  /></td>
											</TR>
											<tr  id="checkUnAvailRow" style="display:none">
												<td colspan="2" style="white-space: nowrap" >Rate Type<span class="mandatory">*</span>
													<select id="rateTypeId" name="rateTypeId" class="validate[required]">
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
												<%			}
														}
													}catch(Exception e) {
														e.printStackTrace();
													} 	%>
													</select>
												</td>
												<td colspan="2" style="white-space: normal">Other Reasons<span class="mandatory">*</span>
												<textarea id="remarks" name="remarks" rows="3" cols="25" class="validate[required]" ></textarea></td>
											</tr> 
											<tr>
												<td colSpan="3"></td>
												<td align="right" >
													<input type="submit"   name="updateBed" id="updateBed" value="Update Bed" onclick="set('updateBedInEncounter');return bookingvalidations();"/>
													<input type="hidden" name="bedID" id="bedID" >
													<input type="hidden" name="catID" id="catID"/>
													<input type="hidden" name="bookingId" id="bookingId"/>
													<input type="hidden" name="payer" id="payer"/>
													<input type="hidden" name="payerTarrif" id="payerTarrif"/>
													<input type="hidden" name="customerGrp" id="customerGrp"/>
													<input type="hidden" name="dispatch" id="dispatch"/>
												</td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
			</form>					
		</div>								
	</div>
</body>