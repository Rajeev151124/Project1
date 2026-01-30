<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.net.InetAddress"%> 
<%@page import="com.cgsl.neura.bean.DieticianWorklistTbl"%>
<%@page import="com.cgsl.neura.bean.FoodBeveragesTbl"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.Date"%>
<%@page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); 
String ipaddress	=	request.getServerName();
int port			=	request.getLocalPort();
%>
<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	
%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.FoodBeveragesTbl" scope="page" />
<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/validations.js"></script>  
		<script src="autocompleteManager/jquery-ui.js"> </script>
		<style>
             .pointerEvents{
                pointer-events:none !important;
              }
		</style>
		<script>		
		function set(target){
			$('.addPointerEvents').addClass('pointerEvents');
			setTimeout(function () {$('.addPointerEvents').removeClass('pointerEvents');}, 3000)
			document.insertForm.dispatch.value=target;
		}
		/* function viewHistory(){
			var value=document.getElementById('dietPlanID').value;
			window.open('changeHistory.jsp?name=Diet Plan ID&id='+value,'127','width=500,height=300')
		}  */
		
		function PopupCenter(pageURL, title,w,h,criteria) {
			var pageURL				=	""+pageURL+"?criteria="+criteria;
			var left 				= 	(screen.width/2)-(w/2)+85;
			var top 				= 	(screen.height/2)-(h/2)-32;
			var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
			targetWin.focus();
		}
		
		function loadValues(){
			/*-------------------------For Patient Dashborad-----------------------*/
		<%	String patientId 		=	"";
			//InetAddress ownIP		=	InetAddress.getLocalHost();
			//String ipaddress		=	ownIP.getHostAddress();
			SimpleDateFormat sdf 	= 	new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdf1 	= 	new SimpleDateFormat(util.getDateFormat());
			if(request.getAttribute("formBean") != null) {
				epForm 				=	(FoodBeveragesTbl) request.getAttribute("formBean");%>
				document.getElementById("foodBeveragesId").value		=	"<%=epForm.getFoodBeveragesId()%>";
		<%		if(epForm.getDieticianWorklistTbl()!=null && epForm.getDieticianWorklistTbl().getPatientDetailsTbl()!=null) {
					String imagePath=	epForm.getDieticianWorklistTbl().getPatientDetailsTbl().getPatientImagePath();		%>
					document.getElementById("patientId").innerHTML		=	'<%=epForm.getDieticianWorklistTbl().getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("hpatientId").value			=	'<%=epForm.getDieticianWorklistTbl().getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("patName").innerHTML		=	'<%=epForm.getDieticianWorklistTbl().getPatientDetailsTbl().getFirstName()%>'+" "+'<%=epForm.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName()%>';
		<%			if(epForm.getDieticianWorklistTbl().getPatientDetailsTbl().getDob() != null) { %>
						document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdf1.format(epForm.getDieticianWorklistTbl().getPatientDetailsTbl().getDob()))%>';
		<%			}	%>
					document.getElementById("gender").innerHTML			=	'<%=epForm.getDieticianWorklistTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
		<%			if(epForm.getDieticianWorklistTbl().getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(epForm.getDieticianWorklistTbl().getPatientDetailsTbl().getPhotoIdCard());%>
						document.getElementById('photoCard').style.display='block';
						//createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
		<%			}else{
						if(epForm.getDieticianWorklistTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							//photoCard.setAttribute("src", "images/femaleImage.jpeg");
		<%				} else {%>
							//photoCard.setAttribute("src", "images/maleImage.jpeg");
		<%				}
					}
				}	%>
				document.getElementById("visit").innerHTML				=	'<%=epForm.getDieticianWorklistTbl().getEpisodeDetailsTbl().getEpisodeId()%>';
				document.getElementById("hvisit").value					=	'<%=epForm.getDieticianWorklistTbl().getEpisodeDetailsTbl().getEpisodeId()%>';
				
		<%		String bedDetails	=	util.getBedDetailsForDietitianWL(epForm.getDieticianWorklistTbl().getPatientDetailsTbl().getPatientId(), epForm.getDieticianWorklistTbl().getEpisodeDetailsTbl().getEpisodeId());	
				if(bedDetails!=null && !bedDetails.equals("")){	%>
					var bed				=	'<%=bedDetails%>';
					var temp			=	bed.split(",");
					document.getElementById("bedNo").innerHTML			=	temp[0];
					document.getElementById("nurStation").innerHTML		=	temp[1];
		<%		}	%>	
				
			/*	-----------------------------End Of Patient Banner	-----------------------------*/	
			<%	if(epForm.getDieticianWorklistTbl().getMasterDietTypeTbl()!=null && epForm.getDieticianWorklistTbl().getMasterDietTypeTbl().getDietTypeDesc()!=null){		%>
					document.getElementById("dietType").value			=	'<%=epForm.getDieticianWorklistTbl().getMasterDietTypeTbl().getDietTypeDesc()%>';
					document.getElementById("hDietType").value			=	'<%=epForm.getDieticianWorklistTbl().getMasterDietTypeTbl().getDietTypeId()%>';
					document.getElementById("dietItems").value			=	'<%=epForm.getDieticianWorklistTbl().getMasterDietTypeTbl().getDietTypeCode()%>';
			<%	}
				if(epForm.getDieticianWorklistTbl()!=null && epForm.getDieticianWorklistTbl().getSelectedItems()!=null){		%>
					document.getElementById("dietItems").value			=	'<%=epForm.getDieticianWorklistTbl().getSelectedItems()%>';
			<%	}
				if(epForm.getDieticianWorklistTbl().getMasterDietModifierTbl()!=null && epForm.getDieticianWorklistTbl().getMasterDietModifierTbl().getDietModifierDesc()!=null){		%>
					document.getElementById("dietSpec").value			=	'<%=epForm.getDieticianWorklistTbl().getMasterDietModifierTbl().getDietModifierDesc()%>';
			<%	}
				if(epForm.getDieticianWorklistTbl()!=null && epForm.getDieticianWorklistTbl().getExtraOrder()!=null){		%>
					document.getElementById("extraPatItems").value		=	'<%=epForm.getDieticianWorklistTbl().getExtraOrder()%>';
			<%	}
				if(epForm.getDieticianWorklistTbl()!=null && epForm.getDieticianWorklistTbl().getDietIntakeTime()!=null){%>
					document.getElementById("solidItems").style="display:none";	
					var tym		=	'<%=epForm.getDieticianWorklistTbl().getDietIntakeTime()%>';
					tym			=	tym.split(',');
					var item	=	'<%=epForm.getDieticianWorklistTbl().getSelectedItems()%>';
					item		=	item.split(',');
					for(var l=0;l<item.length;l++){
						addRowToLiquidTable();
						var k=l+1;
						document.getElementById("liqItem"+k).value=item[l];
						document.getElementById("liqTime"+k).value=tym[l];
					}
			<%	}	%>
			<%	if(epForm.getDieticianWorklistTbl()!=null && epForm.getDieticianWorklistTbl().getFeedFlag()!=null){		
					if(!epForm.getDieticianWorklistTbl().getFeedFlag().equalsIgnoreCase("c")){	%>
						document.getElementById("feeds").style="table-row";	
						<%if(epForm.getDieticianWorklistTbl().getRemarks()!=null){%>
							document.getElementById("feed").value			=	'<%=epForm.getDieticianWorklistTbl().getRemarks()%>';
						<%}%>
				<%	}%>
			<%	}%>	
			// Setting of Hidden Fields for Patient banner
			<%	if(epForm.getDieticianWorklistTbl()!=null && epForm.getDieticianWorklistTbl().getDieticianWorklistId()!=null){		%>
					document.getElementById("dietitianId").value		=	'<%=epForm.getDieticianWorklistTbl().getDieticianWorklistId()%>';
			<%	}%>
			<%	if(epForm.getDieticianWorklistTbl().getClinicalId()!=null){		%>
					document.getElementById("clinicalId").value			=	'<%=epForm.getDieticianWorklistTbl().getClinicalId()%>';
			<%	}%>	
			<%	if(epForm.getDieticianWorklistTbl().getWardId()!=null){		%>
					document.getElementById("wardNo").value				=	'<%=epForm.getDieticianWorklistTbl().getWardId()%>';
			<%	}%>	
			<%	if(epForm.getDieticianWorklistTbl().getRoomNo()!=null){		%>
					document.getElementById("roomNo").value				=	'<%=epForm.getDieticianWorklistTbl().getRoomNo()%>';
			<%	}%>	
			<%	if(epForm.getDieticianWorklistTbl().getBedNo()!=null){		%>
					document.getElementById("bedNo").value				=	'<%=epForm.getDieticianWorklistTbl().getBedNo()%>';
			<%	}%>				
			<%	if(epForm.getDieticianWorklistTbl().getMealType()!=null){		%>
					document.getElementById("timing").value			    =	'<%=epForm.getDieticianWorklistTbl().getMealType()%>';
			<%	}%>
			<%	if(epForm.getDieticianWorklistTbl().getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){		%>
					document.getElementById("doctor").innerHTML			=	'<%=epForm.getDieticianWorklistTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+epForm.getDieticianWorklistTbl().getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()%>';
			<%	}%>	
				
		<%	} 	%>
		}
		
		
		var patientIdValue ='<%=epForm.getDieticianWorklistTbl().getPatientDetailsTbl().getPatientId()%>';
		var gen='<%=epForm.getDieticianWorklistTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
			var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg', true);
			     request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{  
			            document.getElementById('pic').style.display='block';
						document.getElementById("pic").innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg" alt="Photo" height="75" width="80">';
				 } else {
						if(gen=="Female"){
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
						}else{
							photoCard.setAttribute("src", "images/maleImage.jpeg");
						}
				}
			  }
		
		function createThumbNailForPhoto(imag){
			imag = 'data:image/png;base64,'+imag;
			photoCard.setAttribute("src", imag);
		}
		
		$(document).ready(function() {
			$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%	if(request.getAttribute("status") != null) {
				String status 	=	(String) request.getAttribute("status");   	%>
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Diet Order', 
					message:  '<%=status%>', 
					timeout:   2000 
				});
		<%	}	%>	
			loadValues();
		});
		
		function removeValidations() {
			$('#reasonForChange').removeClass('validate[required]');
		}
		
		function addRowToLiquidTable(){
			var mlastRow=document.getElementById('liqTable').rows.length-1;
			var tbl = document.getElementById('liqTable');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
			$(row).addClass('hder'); 
			var flag="false";
			if(mlastRow==-1) {
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode('Diet Items');
				cell0.appendChild(textNode);
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode('Time of Delivery');
				cell2.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			document.getElementById('liqTablelength').value=iteration;
			if(mlastRow>=0){
				// if there's no header row in the table, then iteration = lastRow + 1 
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var el0=document.createElement("input");
				el0.type="text";
				el0.id="liqItem"+iteration;
				el0.name="liqItem"+iteration;
				el0.readOnly=true;
				el0.setAttribute('class','input_field_medium');
				cell0.appendChild(el0);
				// create a new cell  --2
				var cell1 = row.insertCell(1);
				var el1=document.createElement("input");
				el1.type="text";
				el1.id="liqTime"+iteration;
				el1.name="liqTime"+iteration;
				el1.readOnly=true;
				el1.setAttribute('class','input_field_medium');
				cell1.appendChild(el1);
			}
			$("#insertForm").validationEngine();
		}
		
		function addExtraItems(){
			if(document.getElementById("extraItem").checked==true){
				document.getElementById("extraDietGrp").style="table-row";
				document.getElementById("extraDietItem").style="table-row";
			}else{
				document.getElementById("extraDietGrp").style="display:none";
				document.getElementById("extraDietItem").style="display:none";
			}	
		}
		function addRowToExtraTable(){
			
			if(document.getElementById('dietGroup').value =='' || document.getElementById('dietItem').value ==''){
				jQuery.blockUI( { 
							theme:     true, 
							title:    'Diet Order', 
							message:  'Please select Diet Group and Diet Items', 
							timeout:   2000 
						});
			}else if(document.getElementById('dietItem').value =='Select'){
				jQuery.blockUI( { 
							theme:     true, 
							title:    'Diet Order', 
							message:  'Please select Diet Items', 
							timeout:   2000 
						});
			}else{
				var tbl 		= document.getElementById('extraTable');
			var iteration	= tbl.rows.length;	
			
			var row = tbl.insertRow(iteration);
			
			var e = document.getElementById("dietItem");
			var str = e.options[e.selectedIndex].text;
					
			var cell0 = row.insertCell(0);
			var el0=document.createElement("div");
			el0.id="sno"+iteration;
			el0.name="sno"+iteration;
			el0.size=2;
			var textNode = document.createTextNode(iteration);
			el0.appendChild(textNode);
			cell0.appendChild(el0);
			
			var cell1 = row.insertCell(1);
			var el1 = document.createElement('input');
			el1.type = 'text';
			el1.name = 'extraDietItemName' + iteration;
			el1.id 	= 'extraDietItemName' + iteration;
			el1.value	=	str;
			el1.size=15;
			el1.readOnly=true;
			cell1.appendChild(el1);
			
			var cell3 = row.insertCell(2);
			var el3 = document.createElement('img');
			el3.id = iteration;
			el3.name = 'del'+iteration;
			el3.src="images/delete.png";
			el3.onclick = function(event){deleteRecordFromDietTable(event.target.id)};
			cell3.appendChild(el3);
			
			document.getElementById("extraTableLength").value=iteration;	
		}
		}
		function deleteRecordFromDietTable(event) {
			var index= event;
			//alert(index);
			$('<div></div>').appendTo('body')
				.html('<div><h6><br> Do you want to Delete?</h6></div>')
				.dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
						},
						Yes: function () {
							var tbl 		= 	document.getElementById('extraTable');
							var length  	= 	tbl.rows.length;
							//if(length>2){
								document.getElementById("extraTable").deleteRow(index);
								for(var i=parseInt(index)+1;i<length;i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('sno' + i).id						=	'sno' + j;
										document.getElementById('sno' + j).name						=	'sno' + j;
										document.getElementById('sno' + j).innerHTML 				=	j;
										document.getElementById('extraDietItemName'+i).id				=	'extraDietItemName' + j;
										document.getElementById('extraDietItemName'+j).name				=	'extraDietItemName' + j;
										document.getElementById(i).id								=	j;
										document.getElementById(j).name								=	'del' + j;
										document.getElementById(j).onclick							=	function(event){deleteRecordFromDietTable(event.target.id)};
									}(i));
								}
								document.getElementById('extraTableLength').value					=	length-2;
							//}
							$(this).remove();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						if(document.getElementById('extraTableLength').value != 0){
							document.getElementById(index).onclick			=	function(event){deleteRecordFromDietTable(event.target.id)};
						}
					},
					 create: function() {
						var dialogElement = $(this);
						var windowWidth = $(window).width();
						var windowHeight = $(window).height();
						var dialogWidth = dialogElement.width();
						var dialogHeight = dialogElement.height();

						// Calculate the top and left positions to center the dialog
						var top = (windowHeight - dialogHeight) / 5;
						var left = (windowWidth - dialogWidth) / 2;
						// Set the dialog's position manually
						dialogElement.dialog("option", "position", [left, top]);
					}
				});
		}
		
		function checkDuplicate(){
			var dietItem=$('#insertForm').validationEngine('validate');	
			if(dietItem){
				var tl = document.getElementById('extraTableLength').value;
				if(tl != 0){
				for(var i=1; i<=tl; i++){
					extraDietItemName = document.getElementById('extraDietItemName'+i).value;
					dietItem = $( "#dietItem option:selected" ).text();
					if(extraDietItemName == dietItem){
						alert(" Duplicate Transaction is at line"+i);
						return false;
					}
				}
				addRowToExtraTable();
					
				}else{
								addRowToExtraTable()
							}  
				return true;
			}
		}
		function checkValidate() {
				// Get the values of dietGroup and dietItem
			if(document.getElementById("extraItem").checked==true){
				var dietGroup = document.getElementById('dietGroup').value;
				var dietItem = document.getElementById('dietItem').value;
				if(!dietGroup&&!dietItem)
				{
					jQuery.blockUI( { 
							theme:     true, 
							title:    'Diet Order', 
							message:  'Please select both Diet Group and Diet Items', 
							timeout:   2000 
						});
						return false;
				}
				else if(dietGroup && dietItem=='Select')
				{
					jQuery.blockUI( { 
							theme:     true, 
							title:    'Diet Order', 
							message:  'Please select  Diet Items', 
							timeout:   2000 
						});
					return false;	
				}
				
				// Continue form submission if both are selected
				return true;
			}	
		}
		
		function putRemarks(val){
			document.getElementById("remarks").value=val+" Feed";
		}
		//Added for restriction of ",',<,> symbolas
		function checkQuote() {
                    if(event.keyCode == 34) {//double quotes
                    event.keyCode = 0;
                    return false;
                    }
                    if(event.keyCode == 39) {//single quotes
                    event.keyCode = 0;
                    return false;
                    }
					if (event.keyCode === 60 || event.keyCode === 62) {//<,> symbols
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 92 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 96 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 124 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 126  ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 47  ) {
				    event.keyCode = 0;
					return false;
                    }
		}	
		//end here
		</script>
	</head>
	<body>	   
	   <div id="content">            
            <div id="wrapper">
				<form name="insertForm" id="insertForm" action="foodAndBeverageWorkListAction.do" method="post">
					<table width="100%">
						<tr>
							<td>
								<div id="patientBanner" class="patientBanner">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
										<tr>
											<td width="15%">Patient Name</td>
											<td width="25%">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
											<td width="15%">Patient ID</td>
											<td width="20%">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
											<td width="20%" rowspan="4" align="right"><div id="pic"><img id="photoCard" width="60" height="60"></div></td>
										</tr>
										<tr>
											<td>Age</td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
											<td>Visit ID</td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="visit" name="visit" value=""></label></strong></td>
										</tr>
										<tr>
											<td>Gender </td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
											<td>Consulting Doctor</td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="doctor" name="doctor" value=""></label></strong></td>
										</tr>
										<tr>
											<td>Nursing Station </td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="nurStation" name="nurStation" value=""></label></strong></td>
											<td>Bed Number</td>
											<td>:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="bedNo" name="bedNo" value=""></label></strong></td>
										</tr>
									</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table>
					<div style="" id="titletxt">
					   <h3>Diet Plan</h3>    
					</div> 
				
					<table width="100%">								
						<tr>
							<td align="right" width="50%">Diet Type:</td>
							<td align="left" width="50%">
								<input type="text" name="dietType" id="dietType" class="input_field_medium" readOnly/>
								<input type="hidden" id="hDietType" name="hDietType"/>
							</td>
						</tr>
						<tr id="solidItems">
							<td align="right" width="50%">Diet Items:</td>
							<td align="left" width="50%">
								<textarea name="dietItems" id="dietItems" style="overflow:auto" maxlength="1000" rows="3" cols="30" readOnly></textarea>
							</td>
						</tr>
						<tr >
							<td colspan="2">
								<table id="liqTable" border="0" width="100%">
									<input type="hidden" name="liqTablelength" id="liqTablelength" />
								</table>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Diet Specification:</td>
							<td align="left" width="50%">
								<input type="text" name="dietSpec" id="dietSpec" class="input_field_medium" style="overflow:auto" maxlength="1000" rows="4" cols="30" readOnly></textarea>
							</td>
						</tr>
						<tr id="feeds" style="display:none">
							<td align="right" width="50%">Feeds:</td>
							<td align="left" width="50%">
								<textarea name="feed" id="feed"  style="overflow:auto" maxlength="1000" rows="4" cols="30" readOnly></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Extra Items For Patient:</td>
							<td align="left" width="50%">
								<textarea name="extraPatItems" id="extraPatItems" style="overflow:auto" maxlength="1000" rows="2" cols="30" readOnly></textarea>
							</td>
						</tr>
					</table>
					
					<table width="100%">
						<tr align="left">
							<td colspan="2">										
								<fieldset class="step">
									<legend>Order Extra Items</legend>
								</fieldset>
							</td>
						</tr>					
						<tr>
							<td align="center" colspan="2">Add Extra Items
							<input type="checkbox" id="extraItem" name="extraItem" onclick="addExtraItems()"></td>
								
						</tr>
						<tr id ="extraDietGrp" style="display:none">
							<td align="right" width="50%">Diet Group<span class="mandatory">*</span></td>
							<td align="left">
								<select name="dietGroup" id="dietGroup" class="input_field_mdropdown validate[]" onchange="getDietItems(document.getElementById('dietGroup').value,'dietItem')">	
									<option  value="">Select</option>
									<% try{
											Hashtable ht	=	util.getFoodGroup();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int foodId=0;
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(id==foodId){ %>
												<option selected="true" value="<%=id%>" > <%=desc%></option>
											<%  	}	else {  %>
												   <option value="<%=id%>" > <%=desc.toUpperCase()%></option> 
											 <%     }	
											} 
										}catch(Exception ex){ex.printStackTrace();} %>
								</select>
							</td>
						</tr>
						<tr id ="extraDietItem" style="display:none">
							<td align="right" width="50%">Diet Items<span class="mandatory">*</span></td>
							<td align="left">
								<select name="dietItem" id="dietItem" class="input_field_mdropdown validate[]">	
									<option  value="">Select</option>
								</select>
								<input type="button" id="addExtra" name="addExtra" value="Add Extra Items" onclick="checkDuplicate()"/>
							</td>
						</tr>
					</table>
					<table id ="extraTable" width="100%">
						<thead>
							<tr class="hder" >
								<th>S.No</th>
								<th>Diet Item</th>
								<th>Delete</th>
							</tr>
						</thead>
						<input name="extraTableLength" id="extraTableLength" type="hidden" value="0" />	
					</table>
					<table width ="100%">
						<tr>
							<td width="50%" align="right">Remarks</td>
							<td align="left" width="50%">
								<textarea name="remarks" id="remarks"  style="overflow:auto" onkeypress="return checkQuote();" onkeyup="this.value = this.value.replace(/[^0-9,a-z, ,!,@,#,$,%,^,&,*,(,),],?,_,-,+,,,.,:,;,{,},[,]/, '')" maxlength="1000" rows="4" cols="30"></textarea>
							</td>
						</tr>
					</table>
					<table width ="100%">
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="save" name="save" value="Confirm Order" class="addPointerEvents" onclick="set('confirmOrder'); return checkValidate();" />
								<input type="submit" id="reset" name="reset" value="Reset" onclick="$('#insertForm').validationEngine('hideAll');set('display')"/>
					
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="dietTypeId" name="dietTypeId" />
								<input type="hidden" id="foodBeveragesId" name="foodBeveragesId" />
								<input type="hidden" id="hstatus" name="hstatus"/>
								<input type="hidden" id="dietitianId" name="dietitianId"/>	
								<input type="hidden" id="admsnDate" name="admsnDate" />
								<input type="hidden" id="timing" name="timing" />
								<input type="hidden" id="hpatientId" name="hpatientId" />
								<input type="hidden" id="hvisit" name="hvisit" />
								<input type="hidden" id="clinicalId" name="clinicalId" />
								<input type="hidden" id="wardNo" name="wardNo" />
								<input type="hidden" id="roomNo" name="roomNo" />
								<input type="hidden" id="bedNo" name="bedNo	" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>