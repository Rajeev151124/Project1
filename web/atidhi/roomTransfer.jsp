<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
<%@ page import="java.text.SimpleDateFormat" %>
<% Utility util = Utility.getInstance();
HttpSession session1				=	request.getSession(false);
UserProfilesTbl user			=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
String genBy = "";
Long loginEmpId = 0l;
if(user.getEmpDetailsTbl()!=null){
	genBy =	util.getDoctorFullName(user.getEmpDetailsTbl());
	loginEmpId = user.getEmpDetailsTbl().getEmployeeId();
	
}
String currentDate = new SimpleDateFormat("yyyy,MM,dd").format(new java.util.Date(System.currentTimeMillis()));%>
<html>
<style>

.floor {
    border: 1px solid #000000;
    display: inline-block;
    padding: 0 4px;
    width: 99%;
}
.nursingStation {
    border: 1px solid #808080;
    display: inline-block;
    float: left;
    margin: 2px 5px;
    width: 48%;
}
.category {
    border: 1px solid #C7C7C7;
    margin: 9px;
}
.category ul {
    display: inline;
    margin: 0;
    padding: 0;
	line-height: 9px;
}
.category ul li {
    background-repeat: no-repeat;
    border: 1px solid #CECECE;
    cursor: pointer;
    display: -moz-groupbox;
    height: 62px;
    margin: 2px;
    width: 83px;
	text-align: center;
}
.category ul li a {
    background-repeat: no-repeat;
    background-size: 75px 38px;
    display: inline-block;
    height: 38px;
    margin-top: 14px;
    width: 80px;
}
.B {
    background-image: url("./images/full.png");
}
.A {
    background-image: url("./images/empty.png");
}
.M{
    background-image: url("./images/maintanence.png");
}
.A.S {
    background-image: url("./images/selected.png");
}

</style>
<head>
<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
<script>
	$(function() {
		var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
		previousValue = "";
		$( "#patientId" ).autocomplete({
			minLength: 3,
			source: "ajaxAction.do?dispatch=searchPatientForAtidhiTransfer",
			
			open: function(event, ui) {
			$(this).autocomplete("widget").css({
				"width": 500
			});					
			},
			select: function( event, ui ) {
				$(" #patientId").val( ui.item.id );
				$(" #episodeId").val( ui.item.episodeId );
				$( "#bookingId" ).val( ui.item.bookingId );
				$( "#patName" ).val( ui.item.patName );
				$( "#ageAndSex" ).val( ui.item.genderAndAge );
				$( "#phoneNo" ).val( ui.item.phone );
				$( "#attendantName" ).val( ui.item.attendantName );
				$( "#roomAndBed" ).val( ui.item.roomAndBed );
				$( "#doctorName" ).val( ui.item.doctorName );
				$( "#noOfDays" ).val( ui.item.noOfDays );
				$( "#roomCharge" ).val( ui.item.roomCharge );
				$( "#bookingTime" ).val( ui.item.generatedTime );
				$( "#atidhiDetailsId" ).val( ui.item.atidhiDetailsId );
				
				//document.getElementById("patientId").readOnly=true;
				document.getElementById("episodeId").readOnly=true;
				document.getElementById("bookingId").readOnly=true;
				document.getElementById("patName").readOnly=true;
				document.getElementById("ageAndSex").readOnly=true;
				document.getElementById("phoneNo").readOnly=true;
				document.getElementById("attendantName").readOnly=true;
				document.getElementById("roomAndBed").readOnly=true;
				document.getElementById("doctorName").readOnly=true;
				document.getElementById("noOfDays").readOnly=true;
				document.getElementById("roomCharge").readOnly=true;
				document.getElementById("bookingTime").readOnly=true;
				document.getElementById("roomDetailsTbl").style.display="table";
				return false;
			},
			change: function( event, ui ) {
				if(ui.item==null){
					document.getElementById("patientId").value='';
					//document.getElementById("patName").value='';
					return false;
				}
			}
		}).keyup(function() {
			var isValid = false;
			for (i in validOptions) {
				if (validOptions[i]==(this.value.slice(-1))) {
					isValid = true;
				}
			}
			if (isValid) {
				this.value = previousValue
			} else {
				previousValue = this.value;
			}
		}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
			return $( "<li>" )
			.append( "<a>" + item.id + "-" + item.patName+"-"+item.attendantName+"</a>" )
			.appendTo( ul );
			
		};	
		$('#rst2').click(function(){
						document.getElementById('patientId').readOnly=false;
						$('#atidhiTransfer')[0].reset();
					});
						
			
		
	});
	$(document).ready(function () {
		$("#atidhiTransfer").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%	if(request.getAttribute("status") != null) {
				String status 			=	(String) request.getAttribute("status");   	%>
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Atidhi Transfer', 
					message:  '<%=status%>', 
					timeout:   2000 
				});
		<%	} 	%>	
		<%	if(request.getAttribute("pdfAtidhiReturnedId") != null){	
				String id = request.getAttribute("pdfAtidhiReturnedId").toString(); %>
				printBill('<%=id%>');
	<%		}	
			if(request.getAttribute("pdfId")!=null && !request.getAttribute("pdfId").equals("")){
				String pdfId	=	request.getAttribute("pdfId").toString();%>
				printFile('<%=pdfId%>');
		<%	}%>	
	});
	/*function checkPatient() {
		var patientId			=	document.getElementById("patientId").value;
		if(patientId == "") {
			//alert("Please Select Patient");
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Episode', 
				message:  'Please Select Patient', 
				timeout:   2000 
			});
		}else {
			PopupCenter('viewtransfer.jsp','111',835,650,'search');
		}
	}
	function checkPayerPlan(){
		getTransferRoomDetails();
		
	}	
	function addServiceRows(result) {
		var items		=	result.split("#");
		var flag=true;
		for(var i=1;i<=parseInt(1);i++){	
			document.getElementById('roomCharge').value=items[7];	
		}       
	}*/
	function set(target){
		var formStatus=$('#atidhiTransfer').validationEngine('validate');	
		if(formStatus){
		   document.atidhiTransfer.dispatch.value=target;
		}
	}
	function getFloorsList(fName,buildingId) {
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
						title:    'Floors', 
						message:  'Floor are not Available', 
						timeout:   3000 
					});
			}
			//jQuery.unblockUI();
		}
	}
	function searchValidations(){
		var patientId=document.getElementById('patientId').value;
		var floorId=document.getElementById('floorId').value;
		var reasonForTransfer=document.getElementById('reasonForTransfer').value;
		if(patientId==""){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'BED SEARCH', 
				message:  'Please enter PatientId', 
				timeout:   2000 
			});
			$('#patientId').focus();
			return false;	
		}else if(floorId==""){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'BED SEARCH', 
				message:  'Please Select Floor', 
				timeout:   2000 
			});
			$('#floorId').focus();
			return false;	
		}else if(reasonForTransfer==""){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'BED SEARCH', 
				message:  'Please Select Reason', 
				timeout:   3000 
			});
			$('#reasonForTransfer').focus();
			return false;	
		}else{
			var searchFloor='';
			$.ajax({
					type: "GET",
					url: "clinicalSearchAction.do?dispatch=searchBedView&floorId="+floorId,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(k, v){
								nursingstation = '<div class="nursingStation"><span style="font-size:12px;">'+v["nuractivityDesc"]+'</span>';
								$.each(v["catArray"], function(ke, va){
									rumRow = '<div class="category"><span style="font-size:9px;">'+va["catDesc"]+'</span><ul>';
									$.each(va["bedArray"], function(key,val){
										bed = '<li><span font size="16"  style="border: 0px solid; text-align:center; display: block; margin-top: 0px; position: relative; background-color: rgb(206, 206, 206);">'+val['bedName']+'</span><a catid="'+va['catId']+'" bid="'+val['bedId']+'" class="'+val['bedStatus']+'" title="'+val['bedName']+"->"+val['bedCode']+'"></a></li>';
										rumRow += bed;
									});
									rumRow += '</ul></div>';
									nursingstation += rumRow
								});
								searchFloor += nursingstation+"</div>";
							});
							$('#floor').css('display','inline-block');
							document.getElementById('getRoomChargeBtnTbl').style.display='table';
							$('#floor').html(searchFloor);
							$('.A').click(function(){
								$('.A').removeClass('S');
								$(this).addClass('A S');
								$('#bedID').val($(this).attr('bid'));
								$('#catID').val($(this).attr('catid'));
								document.getElementById('paymentInfoTbl').style.display='none';
								document.getElementById('transferRoomBtnTbl').style.display='none';
								document.getElementById("amt2").value ="";
							});
							$('.B').click(function(){
								$('.A').removeClass('S');
								$('#bedID').val('');
								$('#catID').val('');
								document.getElementById('paymentInfoTbl').style.display='none';
								document.getElementById('transferRoomBtnTbl').style.display='none';
								document.getElementById("amt2").value ="";
							});
							/*if(searchFloor != ""){
								$('#priority_bookbed_table').css('display','table-row');
							}*/
						}else{
							$('#floor').empty();
							//document.getElementById('priority_bookbed_table').style.display='none';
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
	}
	function getRoomChargeByRateTypeId(){
		var rateTypeId = $('#catID').val();
		var currentRoomCharge = 0;
		if(rateTypeId!=""){
			var jqxhr = $.post("atidhiBookingAction.do?dispatch=getRoomChargeByRateTypeId", {type: "data", rateTypeId:rateTypeId,success: function (data){} })
			.done(function(responseText) { 
				if(responseText != "") {
					var items = responseText.split(",");
					var items1		=	items[1].split("@");
					var count		=	items1.length;
					var i			=	0;
					while(i<count) {
						var items2	=	items1[i].split("#");
						if(items2[7]==undefined){
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Service Price', 
								message:  'Price Not Define This Room', 
								timeout:   3000 
							});
						}
						document.getElementById('currentRoomCharge').value = items2[7];
						//currentRoomCharge = items2[7];
						i++;
					}
					var oldRoomCharge = document.getElementById('roomCharge').value;
					var diffInRoomCharge = parseInt(document.getElementById('currentRoomCharge').value)-parseInt(oldRoomCharge);
					var noOfDays = document.getElementById('noOfDays').value
					var generatetime = document.getElementById("bookingTime").value;
					var gen = generatetime.split(" ");
					var gen1 = gen[0].split("/");
					var gen2 = gen1[2]+","+gen1[1]+","+gen1[0];
					var date1 = new Date(gen2);
					var currentTime =document.getElementById("currentTime").value;
					var date2 = new Date(currentTime);
					var timeDiff = Math.abs(date2.getTime() - date1.getTime());
					var diffDays = Math.ceil(timeDiff / (1000 * 3600 * 24)); 
					if(parseInt(diffDays)==0 || parseInt(noOfDays)>parseInt(diffDays)){
						//alert(noOfDays+"---------------diff----"+diffInRoomCharge);
						var remainingDays = parseInt(noOfDays)-parseInt(diffDays);
						//alert(remainingDays*diffInRoomCharge);
						document.getElementById("paymentInfoTbl").style.display="table";
						document.getElementById("amt2").value = remainingDays*diffInRoomCharge;
						document.getElementById("amt2").readOnly = true;
						document.getElementById("totalAmount").value = document.getElementById("amt2").value;
						document.getElementById("transferRoomBtnTbl").style.display="table";
						if(document.getElementById("amt2").value<0){
							document.getElementById('paymentLabel').innerHTML = 'Refund Details';
							
						}
					}
				} 
			})
			
			
			
		}else{
			jQuery.blockUI({ 
				theme:     true, 
				title:    'TRANSFER ROOM', 
				message:  'Please Select Bed', 
				timeout:   2000 
			});
		}
		
	}
	function printBill(printAtidhiId){
		wind = window.open("Prints/AtidhiRefundBill"+printAtidhiId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		wind.window.focus();
	}
	function printFile(receiptId){
		wind = window.open("Prints/AtidhiPaymentBill"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		wind.window.focus();
	}
	
</script>
</head>
<body>
<div id="content">            
	<div id="wrapper">
		<div style="" id="titletxt">
			<h3>Room Transfer</h3>    
		</div>
		<form name="atidhiTransfer"  id="atidhiTransfer" method="post" action="atidhiTransferRoomAction.do">
			<table width="100%">
				<tr>
					<td>
						<div id="abc" class="abc">
							<table width="100%">
								<tr>
									<td width="10%" align="right">Patient File No.</td>
									<td width="25%" align="left"><input  type="text" id="patientId" name="patientId" /></td>
									<td width="10%" align="right">Episode Id</td>
									<td width="25%" align="left"><input  type="text" id="episodeId" name="episodeId" /></td>
									<td width="10%" align="right">Booking Id</td>
									<td width="25%" align="left"><input  type="text" id="bookingId" name="bookingId"  /></td>
								</tr>
								<tr>
									<td align="right">Patient Name</td>
									<td align="left"><input  type="text" id="patName" name="patName" /></td>
									<td align="right">Age/Sex </td>
									<td align="left"><input  type="text" id="ageAndSex" name="ageAndSex" /></td>
									<td align="right">Phone No.</td>
									<td align="left"><input  type="text" id="phoneNo" name="phoneNo"  /></td>
								</tr>
								<tr>
									<td align="right">Attendant Name</td>
									<td align="left"><input  type="text" id="attendantName" name="attendantName" /></td>
									<td align="right">Ward/Room</td>
									<td align="left"><input  type="text" id="roomAndBed" name="roomAndBed"  /></td>
									<td align="right">Doctor Name</td>
									<td align="left"><input  type="text" id="doctorName" name="doctorName" /></td>
									<!-- <td align="left">Remarks</td>
									<td align="left"><textarea id="remarks" name="remarks" rows="3" cols="25" class="validate[required]"></textarea> </td>-->
								</tr>
								<tr>
									<td align="right">No. of Days</td>
									<td align="left"><input  type="text" id="noOfDays" name="noOfDays" /></td>
									<td align="right">Room Charges in Rs.</td>
									<td align="left"><input  type="text" id="roomCharge" name="roomCharge"  /></td>
									<td align="right">Booking Date</td>
									<td align="left"><input  type="text" id="bookingTime" name="bookingTime"  /></td>
								</tr>
							</table>
						</div>
					</td>
				</tr>
			</table>
			<table width="100%" border="0" id="roomDetailsTbl" style="display:none">
				<tr align="center">
					<td  colspan="4" align="left"><fieldset class="step"><legend>New Room Details</legend></fieldset></td>
				</tr>
				<tr>
					<tr>
						<td colspan="2" width="50%" align="right">
							<input name="condition" type="radio" id="condition1" value="1006" onClick="getFloorsList('floorId',this.value);" />Athidi
						</td>
						<td colspan="2" width="50%" align="left">
							<input name="condition" type="radio" id="condition2" value="1007" onClick="getFloorsList('floorId',this.value);" />Dormetory
						</td>
					</tr>
				</tr>
				<tr>
					<td width="30%" align="right">Floor<span class="mandatory">*</span></td>
					<td align="left"><select id="floorId" name="floorId" class="input_field_mdropdown validate[required]">
							<option value="">Select</option>
						</select>
					</td>
					<td align="right"><label>Reason For Transfer<span class="mandatory">*</span></label></td>
					<td align="left" ><select  id="reasonForTransfer" name="reasonForTransfer" class="input_field_mdropdown validate[required]">
							<option value=""> Select </option>
							<%	try{
									Hashtable ht= util.getReasonForTransferList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";
									if(listOfIds!=null){
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString(); %>
												<option value="<%=id%>"> <%=desc%> </option>
							<%			} 
									}
								}catch(Exception ex){ex.printStackTrace();}%>
						</select>
						<input type="button" id="search" name="search" value="Search" onclick="searchValidations()" />
						<input type="button" name="rst2" id="rst2" value="Reset"/>
					</td>  
				</tr>
			</table>
			<div id="floor" class="floor" style="display:none"></div>
			<table width="100%" id="getRoomChargeBtnTbl" style="display:none" >
				<tr>
					<td align="right"> <input type="button" id="getDetails" name="getDetails" value="Get Charge" onclick="getRoomChargeByRateTypeId()" /> </td>
					<input type="hidden" name="catID" id="catID"/>
					<input type="hidden" name="bedID" id="bedID"/>
					<input type="hidden" id="currentTime" name="currentTime" value="<%=currentDate%>" >
				</tr>
			</table>
			<table width="100%" id="paymentInfoTbl"  style="display:none" >
				<tr align="center">
					<td colspan="13" align="left"><fieldset class="step"><legend id="paymentLabel" >Payment Details</legend></fieldset></td>
				</tr>
				<tr class="hder">
					<td width="12%">Payment Mode<span class="mandatory">*</span></td>
					<td width="5%">Amount<span class="mandatory">*</span></td>
					<td width="12%">Card Holder Name</td>
					<td width="12%">Card Number<span class="mandatory">*</span></td>
					<td width="8%">Bank<span class="mandatory">*</span></td>
					<td width="8%">Card Type<span class="mandatory" >*</span></td>
					<td width="8%">Batch Number</td>
					<td width="8%">Approval No</td>
					<td width="8%" class="invoice">Invoice No/TID<span class="mandatory">*</span></td>
					<td width="8%" >Date</td>
					<td width="8%">Cheque/NEFT R.No<span class="mandatory">*</span></td>
					<td width="8%"class="amd">Remarks</td>
					<td width="8%">Delete</td>
				</tr>
				<tr>
					<td align="center">
						<select name="paymentMode2" id="paymentMode2" onChange="paymentModeSelectInitial();changeMandotory(this.value);" class="input_field_mdropdown validate[required]">
							<option  value="" >Select</option>
							<% try{
									 Hashtable ht			=	util.getPaymentModeList() ;
									 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
									 Integer id				=	0;
									 String desc			=	"";
									 for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(desc.equalsIgnoreCase("cash")){%>
											<option value="<%=id%>"  selected="selected"> <%=desc%></option>
										<%}//if(desc.equalsIgnoreCase("credit card") || desc.equalsIgnoreCase("debit card")){
										else{%>
											<option value="<%=id%>" > <%=desc%></option>
										<%}
										%>
											
								  <% }	
								}catch(Exception ex){
									ex.printStackTrace();
								} %>		
						</select>
					</td>
					<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" style="direction:RTL;" class="input_field_small validate[required]" value="" style="display:table"/></td>
					<td align="center"><input type="text" maxlength="10" name="holderName2" id="holderName2"  style="display:none"/></td>
					<td align="center"><input type="text" name="cardNumber2" id="cardNumber2" class="input_field_medium validate[required, custom[onlyNumbers,maxSize[16]]]" style="display:none"/></td>
					<td align="center"><select id="bank2" name="bank2" class="input_field_mdropdown validate[required]" style="display:none">
							<option value="" >Select</option>
							<%
							try {
								Hashtable ht = util.getBankList();
								ArrayList listOfIds = (ArrayList) ht.get("Ids");
								int id = 0;
								String desc = "";
								for (int i = 0; i < listOfIds.size(); i++) {
									id = Integer.parseInt(listOfIds.get(i).toString());
									desc = ht.get(id).toString();%>
								<option  value="<%=id%>"><%=desc%></option>
					<%			}
							} catch (Exception ex) {
								ex.printStackTrace();
							}%>
						</select>
					</td>
					<td align="center"><select id="cardType2" name="cardType2" class="input_field_mdropdown validate[required]" style="display:none">
							<option value="" >Select</option>
							<option value="VISA" >VISA</option>
							<option value="GoldCard" >Gold Card</option>
							<option value="Mastercard" >Master card</option>
						</select>
					</td>
					<td align="center"><input type="text" name="batchNo2" id="batchNo2"  style="display:none"/></td>
					<td align="center"><input type="text" name="approvalNo2" id="approvalNo2" style="display:none"/></td>
					<td align="center"><input type="text" name="tid2" id="tid2" class="input_field_medium validate[required, custom[onlyNumbers,minSize[2]]]" style="display:none"/></td>
					<td align="center"><input type="text" name="chequeDate" id="chequeDate" placeholder="DD/MM/YYYY" size="7" class="input_field_medium validate[optional, text-input datepicker]" readOnly> </td>												<td align="center"><input type="text" name="chequeNeftRno2" id="chequeNeftRno2" class="input_field_medium validate[required]" type="String" style="display:none"/></td>
					<td align="center"><input type="text" name="remarks2" id="remarks2" class="input_field_medium validate[required]" style="display:none"/></td>
					<td align="center"></td>
				</tr>
				<tr>
					<td>
						<input type="hidden" id="paymentTblLength" name="paymentTblLength" value="2">
						<input type="hidden" id="totalAmount" name="totalAmount"/>
						<input type="hidden" name="atidhiDetailsId" id="atidhiDetailsId"/>
						<input type="hidden" name="currentRoomCharge" id="currentRoomCharge"/>
						<input type="hidden" name="dispatch" id="dispatch"/>
					</td>
				</tr>		
			</table>
			<table width="100%" id="transferRoomBtnTbl" style="display:none" >
				<tr>
					<td align="right"> <input type="submit" id="transferRoom" name="transferRoom" value="Transfer Room" onclick="set('transferRoom')" /> </td>
				</tr>
			</table>
				<!-- <tr>
					<td align="left"><label>Room No</label>
					    <input type="text" id="roomTransfer" name="roomTransfer" class="input_field_medium validate[required]">
						<input type="button" id="bookBed" name="bookBed" value=" Room Transfer" onClick="checkPatient()"/>
						<input type="button" id="Search" name="Search" value="Get Room Details" onClick="checkPayerPlan();"/>		
					</td>
				</tr>
				<tr>
					<td align="left"><label>Transfered By<span class="mandatory">*</span></label>
						<input type="text" id="transferBy" name="transferBy" class="input_field_medium validate[required]">
					</td>
				</tr>
			</table>
			<table width="100%" style="dispaly:none">
				<tr>
					<th class="tblFooters" align="center"  colSpan="5">
						<input type="submit" name="save" id="save" value="OK" onclick="set('transferRoom');"/>
						<input type="submit" name="save" id="save" value="Clear" />
						<input type="submit" name="save" id="save" value="Close" />
					</th>
				</tr>
			</table>
			<input type="hidden" name="dispatch" id="dispatch"/>
			<input type="hidden" name="roomCharge" id="roomCharge"/>
			<input type="hidden" name="roomChargeBeforeTrans" id="roomChargeBeforeTrans"/>-->
			
		</form>	
	</div>
</div>
</body>