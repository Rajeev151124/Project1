<%@page import="com.google.gson.JsonArray"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.SearchBedInputVO" %>

<%Utility util = Utility.getInstance(); 
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
Calendar cal 	= 	Calendar.getInstance();
cal.setTime(new Date(System.currentTimeMillis()));
if(request.getParameter("noOfDays")!=null && !request.getParameter("noOfDays").equals("")){
	cal.add(Calendar.DAY_OF_YEAR, Integer.parseInt(request.getParameter("noOfDays")));
}else if(request.getAttribute("noOfDays")!=null){
	cal.add(Calendar.DAY_OF_YEAR, Integer.parseInt(request.getAttribute("noOfDays").toString()));
}
String fromDate=sdf.format(new Date(System.currentTimeMillis()));
String toDate=sdf.format(cal.getTime());
%>
<jsp:useBean id="searchVo" class="com.cgsl.neura.bean.SearchBedInputVO" scope="page" />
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
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script>
			var floor = '';
			function set(target){
				document.bookbed.dispatch.value=target;
			}
			/*function getPayerAndCstmrGrp(){
				var payerLen = opener.document.getElementById('payerTblLength').value;
				for(var i=1;i<=payerLen;i++){
					if(opener.document.getElementById('payerCheck'+i).checked){
						document.getElementById("payer").value	= opener.document.getElementById('payerPlan'+i).value;
						document.getElementById("payerTarrif").value	= opener.document.getElementById('payerTarrif'+i).value;
						document.getElementById("customerGrp").value = opener.document.getElementById('customerGroup'+i).value;
					}
				}
			}*/
			window.moveTo(0,0); 
			window.resizeTo(screen.availWidth ,screen.availHeight); 
			window.onload = function() {
				$("#fromDate").val('<%=fromDate%>');
				$("#toDate").val('<%=toDate%>');
				document.getElementById("patientID").value=opener.document.getElementById("patientId").value;
				document.getElementById("episodeId").value=opener.document.getElementById("episodeId").value;
				document.getElementById("doctorId").value=opener.document.getElementById("doctorId").value;
				document.getElementById("noOfDays").value=opener.document.getElementById("nods").value;
				
                // skillsSelect = window.opener.document.getElementById("consultingDoctorAttending");
				//var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				//document.getElementById("consultingDoctorDesc").value=selectedText;
				//getPayerAndCstmrGrp();
			<% 	if(request.getAttribute("status")!=null){
					String status=(String)request.getAttribute("status");
					String id = (String)request.getAttribute("bookingID");
					if(id!=null){%>
						/*jQuery.blockUI({ 
							theme:     true, 
							title:    'BED BOOKING', 
							message:  '<%=status%>', 
							timeout:   3000 
						});
						window.close();*/
						$('<div></div>').appendTo('body').html('<div><h5><%=status%></h5></div>').dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: 'auto', resizable: false,
							buttons: {
								Ok: function () {
									$(this).dialog("close");
									window.close();
									//window.opener.getBookingId('<%=id%>');
									//window.opener.checkPayerPlan();
									//window.opener.getTotalAmount();
								}
							},
							close: function (event, ui) {
								$(this).remove();
								window.close();
							}
						});
			<%		}else{%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'BED BOOKING', 
							message:  '<%=status%>', 
							timeout:   3000 
						});
			<%		}
				} 
				if(request.getAttribute("searchBean")!=null){
					searchVo=(SearchBedInputVO)request.getAttribute("searchBean");
				}
				if(request.getAttribute("buildingId")!=null){%>
                	document.getElementById("Id").value='<%=request.getAttribute("buildingId").toString()%>';
					getFloorforAtidhi('floorId',document.getElementById("Id").value);
			<%	}if(request.getAttribute("floorId")!=null){%>
					document.getElementById("floorId").value='<%=request.getAttribute("floorId").toString()%>';
			<%	}
                
				%>
			}
			function bookingvalidations(target){
				var bedId = $('#bedID').val();
				if(bedId == 0 || bedId==""|| bedId=="null"){
					$(function() {
						$( "#bed_dialog_message" ).dialog({
							modal: true,
							buttons: {
								Ok: function() {
									$( this ).dialog( "close" );
								}
							}
						});
					});
					return false;
				} 				
			}
			function resetValidations() {
				$('#bookbed')[0].submit();
			}
			/*function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}*/
								
			 var bedDetails = [];
			<%JsonArray array = (JsonArray)request.getAttribute("list");
			if(array!=null && array.size()>0){%>
				bedDetails = <%=array%>;
				$.each(bedDetails, function(k, v){
					nursingstation = '<div class="nursingStation"><span style="font-size:16px;">'+v["nuractivityDesc"]+'</span>';
					$.each(v["catArray"], function(ke, va){
						rumRow = '<div class="category"><span style="font-size:13px;">'+va["catDesc"]+'</span><ul>';
						$.each(va["bedArray"], function(key,val){
							bed = '<li><span font size="16"  style="border: 0px solid; text-align:center; display: block; margin-top: 0px; position: relative; background-color: rgb(206, 206, 206);">'+val['bedName']+'</span><span font size="16">'+val['patName']+val['gender']+'</span><a catid="'+va['catId']+'" bid="'+val['bedId']+'" class="'+val['bedStatus']+'" title="'+val['patId']+""+val['episodeId']+'"></a></li>';
							rumRow += bed;
						});
						rumRow += '</ul></div>';
						nursingstation += rumRow
					});
					floor += nursingstation+"</div>";
				});
			<%}%>
					
			function enable() {
				if(document.getElementById("checkUnAvailability").checked ) {
					$(function() {
						$( "#bed_rateType" ).dialog({
							modal: true,
							buttons: {
								Ok: function() {
									$( this ).dialog( "close" );
								}
							}
						});
					});
					document.getElementById("check").style.display="table-row";
				}else {
					document.getElementById('rateTypeId').value='';
					document.getElementById("check").style.display="none";
				} 
			}	
			$(document).ready(function(){
				$("#bookbed").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			});
			 function getFloorforAtidhi(fName,buildingId) {
			          fieldName 			= 	fName;
			          var dept			=	buildingId;
			          xmlHttp = 	GetXmlHttpObject();
			          if (xmlHttp == null) {
				          alert ("Your browser does not support AJAX!");
				          return;
			             } else {
				            var url        	=   "ajaxAction.do?dispatch=getAtidhiFloorList&id="+dept;
				            xmlHttp.onreadystatechange	=	stateChangedFloor;
				            xmlHttp.open("GET",url,true);
				            xmlHttp.send(null);
				            jQuery.blockUI({ css: { border: 'none',
										padding: '10px',
										backgroundColor: '#000',
										'-webkit-border-radius': '10px',
										'-moz-border-radius': '10px',
										opacity: .5,
										color: '#fff'
									} });
			}
		}

		function stateChangedFloor() { 
			if (xmlHttp.readyState == 4) { 
				var combo					=	document.getElementById(fieldName);
				combo.options.length		=	0;
				var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('','');
					while(i < count) {				
						var m 			= 	new Option(items[i+1],items[i]);
						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i+1]){
							combo.options[j].selected 	= 	true;
						}
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
					jQuery.unblockUI();
				}else{
					jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Episode', 
				            message:  'Floor are not Available', 
				            timeout:   3000 
				        });
				}
				//jQuery.unblockUI();
			}
			<% 	if(request.getAttribute("floorId")!=null){%>
					document.getElementById("floorId").value='<%=request.getAttribute("floorId").toString()%>';
			<%	}%>
		}
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper1">
				<div style="" id="titletxt">
				   <h3>Room Booking</h3>    
				</div>
		<FORM name="bookbed"  id="bookbed" method="post" action="atidhiBookingAction.do">
				<table width="100%" border="0">
					<tr>
						<td> 
							<TABLE width="100%">
								<TBODY>									 
									 <TR >
										<TD width="43%" align=right class="patId">Patient ID</TD>
										<%	String patientID = "";
											if(searchVo.getPatientID()!=null){
												patientID = searchVo.getPatientID();
											}%>
										<TD ><input type="text" class="input_field_medium" id="patientID" size="15" name="patientID" value="<%=patientID%>" maxlength="14" readonly="readonly" /></TD>
									</TR>  
									<TR ><%	java.text.SimpleDateFormat sdf1 = new java.text.SimpleDateFormat("dd/MM/yyyy");
										String date=sdf1.format(new Date());	%>
										<TD width="43%" align=right> Date [From - To]<span class="mandatory">*</span></TD>
										<TD ><input type="text" class="input_field_small validate[required] text-input datepicker" id="fromDate" name="fromDate" value="<%=searchVo.getFromDate()%>" maxlength="10" readOnly/>
											<input type="text" class="input_field_small validate[required] text-input datepicker" id="toDate" name="toDate" value="<%=searchVo.getToDate()%>" maxlength="10" readOnly/> &nbsp;
										</TD>
									</TR>
									<TR>
									
									<td align=right >Building Type</span></td>
									<td>
							                 <select id="Id" name="Id" onChange="getFloorforAtidhi('floorId',this.value);" />            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getBuildingList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int buildingId		=	0;
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();%>
											<option value="<%=id%>"> <%=desc%></option>				
					<% 									
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							</td>
									
									</TR> 
									<TR>
										<td align=right>Floor<span class="mandatory">*</span></td>
										<td>  
											<select id="floorId" name="floorId" class="input_field_mdropdown validate[required]">
												<option value="">Select</option>
							       			</select>
										</td>
									</TR>
									<TR>
										<TH  align=right colSpan=5>
											<input type="submit"  name="search" id="search" value="Search" onclick="set('search');"/>  	 
											<!--<input name="reset" type="Submit" value="Reset" id="reset" onclick="set('reset');resetValidations();"/>-->
											<input type="hidden" name="payer" id="payer"/>
											<input type="hidden" name="payerTarrif" id="payerTarrif"/>
											<input type="hidden" name="customerGrp" id="customerGrp"/>
											<input type="hidden" name="noOfDays" id="noOfDays"/>
										&nbsp;
										</TH>
									</TR>
								</TBODY>
							</TABLE>
					
						</td>
					</tr>
				</table>
				<input type="hidden" name="dispatch" id="dispatch"/>
			
			<div id="floor" class="floor" ></div>
			<table id="bed_status_info" style="display:none">
				<TR>
					<td class="availabledates" width="30"></td>							
					<td class="">Available</td>
					<td class="bookeddates" width="30" height="30"></td>							
					<td class="">Booked</td>
					<td class="occupieddates" width="30"></td>							
					<td class="">Occupied</td>
				</TR>
			</table>
			<!-- <div id="bookedbed_dialog_message" style="display:none" title="Bed Booking">
					<p>This Bed is Reserved, Please choose another one.</p>
			</div> -->
			<div id="bed_dialog_message" style="display:none" title="BED BOOKING">
					<p>Please select one Room.</p>
			</div>
			<div id="bed_rateType" style="display:none" title="BED BOOKING">
					<p>Please Cross Check the RateType before clicking RateType of CheckUn Availability.</p>
			</div>
			<table id="priority_bookbed_table" width="100%" style="display:none" >
				<TR style="display:none">
					<td>
						<table>
							<tr>
								<TD >Check Un Availability</TD>
								<TD ><input type="checkbox"  id="checkUnAvailability" name="checkUnAvailability" onclick="enable();" /></TD>
							</tr>
						</table>
					</td>
				</TR>
				<TR  style="display:none" id="check" >
					<TD>
					<TABLE>
						<TR>
							<TD align="right">Rate Type<span class="mandatory">*</span></TD>
							<TD>
								<select id="rateTypeId" name="rateTypeId" class="input_field_ldropdown validate[required]">
									<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		=	util.getRateTypeList();			
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int rateTypeId			=	0;
									if(searchVo.getRateTypeId() != null) {
										rateTypeId		=	searchVo.getRateTypeId(); 
									}
									if(listOfIds!=null){
										for(int i=0;i<listOfIds.size();i++) {
											id 				= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 			= 	ht.get(id).toString();
											if(rateTypeId	==	id) {	%>
												<option value="<%=id%>" selected> <%=desc%></option>
						<%					} else {	%>
												<option value="<%=id%>" > <%=desc%></option>
						<% 					}				
										}
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
								</select>
							</TD>
							<td>Remarks<span class="mandatory">*</span></td>
							<td><textarea id="remarks" name="remarks" rows="3" cols="25" class="validate[required]" ></textarea></td>
						</TR>
					</TABLE>
					</TD>
				</TR> 
				<TR>
					<td align="right">
						<input type="submit"   name="bookbed" id="bookbed" value="Book Room" onclick="set('bookRoom');return bookingvalidations();"/>
						<input type="hidden" name="bedID" id="bedID"/>
						<input type="hidden" name="catID" id="catID"/>
						<input type="hidden" name="episodeId" id="episodeId"/>
						<input type="hidden" name="doctorId" id="doctorId"/>
						<input type="hidden" name="patdispatch"/> 
					&nbsp;</td>
				</TR>
				
			</table>
		</FORM>					
		<script>
			$('#floor').html(floor);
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
				/*$(function() {
					$( "#bookedbed_dialog_message" ).dialog({
						modal: true,
						buttons: {
							Ok: function() {
								$( this ).dialog( "close" );
							}
						}
					});
				}); */
			});
			if(floor != ""){
				$('#priority_bookbed_table').css('display','block');
				$('#bed_status_info').css('display','block');
			}
		</script>								
	</body>