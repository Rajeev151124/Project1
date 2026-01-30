<%@page import="com.cgsl.neura.bean.PreDonorDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.DonorRegTbl"%>
<%@page import="com.cgsl.neura.bean.DonationDetailsTbl"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.ScreeningDetailsTbl" scope="page" />
<%	Utility util = Utility.getInstance();
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
	DonationDetailsTbl donationBean = null;	
	String genBy = "";
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");	%>
	<head>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">		
		<script src="autocompleteManager/cgslJquery.js"></script>
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
		
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				var iteration=document.getElementById("compTblLength").value;
				if(iteration!=null&&iteration>0){
					var volumee1	=	document.getElementById("volume").value;
					var values	=	volumee1.split("ML");
					var volume	=	0;
					for(var i=1;i<=iteration;i++){
						var volume2	=	document.getElementById('volume'+i).value;
						volume	=	volume + parseInt(volume2);
					}
					if(volume>parseInt(volumee1)){
						jQuery.blockUI({ 
								theme:     true, 
								title:    'Issue Blood', 
								message:  'Required volume should be less than Selected Volume ', 
								timeout:   1000 
							});
							for(var i=1;i<=iteration;i++){
								document.getElementById('volume'+i).value="";
							}
							return false;
					}else{
						document.saveForm.dispatch.value	=	target;	
						 $('#saveForm').trigger('submit');
					}
				}else{
					jQuery.blockUI({ 
								theme:     true, 
								title:    'Component Splitting', 
								message:  'Required Atleast One Component Type', 
								timeout:   1000 
							});
				}
			}				
			function loadValues() {
			 <%		if(request.getAttribute("donationBean") != null && !request.getAttribute("donationBean").equals("")) {
				 		donationBean = (DonationDetailsTbl)request.getAttribute("donationBean");
						String fName	=	"";
						String fName1	=	"";
						String lName	=	"";
						String lName1	=	"";
						String donorId	=	"";
						String predonorId	=	"";
						String dnrId = "";
						String age="";
						String gender="";
						String bloodGroup="";
						String bagType	=	"";
						String donationId	=	"";
						String blood		=	"";%>
					<%	if(donationBean!=null){
							if(donationBean.getDonorRegTbl()!=null){%>
								document.getElementById("dnrId").innerHTML		=	'<%=donationBean.getDonorRegTbl().getDonorId()%>';
								
						<%  } if(donationBean.getDonorRegTbl()!=null&&!donationBean.getDonorRegTbl().getFirstName().equals("")){ 
								fName =donationBean.getDonorRegTbl().getFirstName();
								fName1=fName.substring(0,1).toUpperCase()+fName.substring(1);
							}if(donationBean.getDonorRegTbl()!=null&&!donationBean.getDonorRegTbl().getLastName().equals("")){ 
								lName =donationBean.getDonorRegTbl().getLastName();
								lName1=lName.substring(0,1).toUpperCase()+lName.substring(1);
							}%>
							document.getElementById("dnrName1").innerHTML		=	'<%=fName1+"  "+lName1%>';
						<% 	if(donationBean.getDonorRegTbl()!=null){
								SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	%>		
								document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdfDate2.format(donationBean.getDonorRegTbl().getDob()))%>';
						<%	}if(donationBean.getDonorRegTbl().getMasterGenderTbl()!=null){%>
								document.getElementById("gender").innerHTML		=	'<%=donationBean.getDonorRegTbl().getMasterGenderTbl().getGenderDesc()%>';
						<%	}if(donationBean.getDonorRegTbl().getMasterBloodGroupTbl()!=null){%>
								document.getElementById("bloodgroup").innerHTML		=	'<%=donationBean.getDonorRegTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
								document.getElementById("bloodGroup").value		=	'<%=donationBean.getDonorRegTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
								document.getElementById("blood").value		=	'<%=donationBean.getDonorRegTbl().getMasterBloodGroupTbl().getBloodGroupId()%>';
						<%  }if(donationBean.getMasterBloodbagTypeTbl()!=null){%>
								document.getElementById("bagType").value		=	'<%=donationBean.getMasterBloodbagTypeTbl().getBagTypeDesc()%>';
								
						<%  }if(donationBean.getMasterBloodVolTypeTbl()!=null){%>
								document.getElementById("volume").value		=	'<%=donationBean.getMasterBloodVolTypeTbl().getVolTypeDesc()%>';
								
						<%  }if(donationBean.getPreDonorDetailsTbl()!=null){%>
								document.getElementById("preDonID").innerHTML		=	'<%=donationBean.getPreDonorDetailsTbl().getPreDonorId()%>';
								document.getElementById("preDonorId").value		=	'<%=donationBean.getPreDonorDetailsTbl().getPreDonorId()%>';
								
						<%  }if(donationBean.getCollectStartDate()!=null){%>
								document.getElementById("dateOfColletion").value		=	'<%=sdf1.format(donationBean.getCollectStartDate())%>';
								
						<%  }if(donationBean.getDonationId()!=null){%>
								document.getElementById("donationId").value		=	'<%=donationBean.getDonationId()%>';	
						<%  }if(donationBean.getStatus()!=null){%>
								document.getElementById("status").value		=	'<%=donationBean.getStatus()%>';	
						<%  }if(donationBean.getDonorRegTbl().getDonorImage()!= null) {
								byte[] patIdCardImage;
								patIdCardImage=Base64.encodeBase64(donationBean.getDonorRegTbl().getDonorImage());%>
								document.getElementById('imagePath').style.display='block';
								createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			<%				} else {
								if(donationBean.getDonorRegTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
									document.getElementById('imagePath').style.display='block';
									photoCard.setAttribute("src", "images/femaleImage.jpeg");
			<%					} else {%>
									document.getElementById('imagePath').style.display='block';
									photoCard.setAttribute("src", "images/maleImage.jpeg");
			<%					}		
							}
						}
				 	} %>
			}
	
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			} 
			
			
			//Blood Bank
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
			$( "#componentType" ).focus(function() {
				$( "#componentType" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchServicesForBloodBankForComponents&bloodGroup="+$( "#blood" ).val()+"",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #componentId ").val( ui.item.matId );
						$(" #componentType ").val( ui.item.matName );
						//document.getElementById("componentType").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("componentId").value='';
							document.getElementById("componentType").value='';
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
					.append( "<a>" + item.matId + "-" + item.matName +"</a>" )
					.appendTo( ul );
					
				};
			});
				
			});
			$('#add').live('click', function (event){
				if(document.getElementById("compTblLength").value>0){
					var len	=	document.getElementById("compTblLength").value;
					/*for(var i=1;parseInt(i)<=parseInt(len);i++){
						document.getElementById("compTblLength").deleteRow(1);
					}
					document.getElementById("compTblLength").value=0;*/
				}
				if(document.getElementById("componentType").value==''){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Component Splitting', 
						message:  'Please Select componentType', 
						timeout:   2000 
					});
				}else{
					addRowToComponentTable();
					/*$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=searchComponent&componentType="+document.getElementById("componentType").value,
						dataType:"json",
						success: function(data){
							alert('---');
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									addRowToComponentTable(data);
								});
							}else{
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Component Splitting', 
									message:  'Component is Not Existing', 
									timeout:   2000 
								});
							}
						}
					});*/
				}
				document.getElementById("componentType").value ='';
			});
			function validateInput(input) {
				input.value = input.value.replace(/[^0-9]/g, ''); 
				if (input.value.length > 5) {
					input.value = input.value.substring(0, 5); 
				}
			}
			function addRowToComponentTable(){
				var tbl 		= document.getElementById('componentTbl');
				var iteration	= tbl.rows.length;
				var row = tbl.insertRow(iteration);
				
				var cell0 = row.insertCell(0);
				var el0=document.createElement("div");
				el0.id="componentTypeDiv"+iteration;
				el0.name="componentTypeDiv"+iteration;
				var textNode = document.createTextNode(document.getElementById("componentType").value);
				el0.appendChild(textNode);
				var el0h = document.createElement('input');
				el0h.type="hidden";
				el0h.id="componentId"+ iteration;
				el0h.name="componentId"+ iteration;
				el0h.value=document.getElementById("componentId").value;
				cell0.appendChild(el0);
				cell0.appendChild(el0h);
				
				var cell1 = row.insertCell(1);
				var el1=document.createElement("input");
				el1.type = 'text';
				el1.id="quantity"+iteration;
				el1.name="quantity"+iteration;
				el1.setAttribute('class','input_field_medium validate[required]');
				el1.value="1";
				el1.readOnly = true;
				cell1.appendChild(el1);
				
				var cell2 = row.insertCell(2);
				var el2 = document.createElement("input");
				el2.type = 'text';
				el2.id = "volume" + iteration;
				el2.name = "volume" + iteration;
				el2.setAttribute('class', 'input_field_medium validate[required]');
				el2.value = "";
				el2.setAttribute('maxlength', '5'); // Restricting input length to 5 digits
				el2.setAttribute('oninput', 'validateInput(this)'); // Add input validation function
				cell2.appendChild(el2);

			
				
				var cell3 = row.insertCell(3);
				var el3 = document.createElement("input");
				el3.type = 'text';
				el3.id = "shelfLife" + iteration;
				el3.name = "shelfLife" + iteration;
				el3.setAttribute('class', 'input_field_medium validate[required]');
				el3.value = "";
				el3.setAttribute('maxlength', '5'); // Restricting input length to 5 digits
				el3.setAttribute('oninput', 'validateInput(this)'); // Add input validation function
				el3.onblur = function() { calculateExpiryDate(); }; // Call expiry calculation on blur
				cell3.appendChild(el3);
				
				var cell4 = row.insertCell(4);
				var el4=document.createElement("div");
				el4.id="dateOfCollectionDiv"+iteration;
				el4.name="dateOfCollectionDiv"+iteration;
				var textNode = document.createTextNode(document.getElementById("dateOfColletion").value);
				el4.appendChild(textNode);
				var el4h = document.createElement('input');
				el4h.type="hidden";
				el4h.id="dateOfCollection"+ iteration;
				el4h.name="dateOfCollection"+ iteration;
				el4h.value=document.getElementById("dateOfColletion").value;
				//var textNode = document.createTextNode(document.getElementById("dateOfColletion").value);
				//el2h.appendChild(textNode);
				
				cell4.appendChild(el4);
				cell4.appendChild(el4h);
							
				var cell5 = row.insertCell(5);
				var el5=document.createElement("input");
				el5.id="dateOfExpiry"+iteration;
				el5.name="dateOfExpiry"+iteration;
				el5.setAttribute('class','input_field_medium validate[required]');
				el5.value="";
				el5.readOnly = true;
				cell5.appendChild(el5);
				
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('SELECT');
				el6.name = 'refrigerator' + iteration;
				el6.id 	= 'refrigerator' + iteration;
				el6.className =	"input_field_mdropdown validate[optional]";	
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el6.options.add(objOption) 
	<% 			try {
					Hashtable ht			=	util.getRefrigeratorList();
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					int id					=	0; 
					String desc				=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 					= 	Integer.parseInt(listOfIds.get(i).toString());
						desc 				= 	ht.get(id).toString();	 %>
						var objOption1 		= 	document.createElement('option') ;  
						objOption1.text		=	"<%=desc%>"; 
						objOption1.value	=	"<%=id%>";
						el6.options.add(objOption1)
	<% 				}
				} catch (Exception ex) {
					ex.printStackTrace();
				}	%>
				cell6.appendChild(el6);
				
				
				var cell7 = row.insertCell(7);
				var el7=document.createElement("SELECT");
				el7.id="rack"+iteration;
				el7.name="rack"+iteration;
				el7.className =	"input_field_mdropdown validate[optional]";	
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el7.options.add(objOption) 
	<% 			try {
					Hashtable ht			=	util.getShelfList();
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					int id					=	0; 
					String desc				=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 					= 	Integer.parseInt(listOfIds.get(i).toString());
						desc 				= 	ht.get(id).toString();	 %>
						var objOption1 		= 	document.createElement('option') ;  
						objOption1.text		=	"<%=desc%>"; 
						objOption1.value	=	"<%=id%>";
						el7.options.add(objOption1)
	<% 				}
				} catch (Exception ex) {
					ex.printStackTrace();
				}	%>
				cell7.appendChild(el7);
				
				var cell8 = row.insertCell(8);
				var el8 = document.createElement('img');
				el8.id = iteration;
				el8.name = 'del'+iteration;
				el8.src="images/delete.png";
				el8.onclick = function(event){deleteRecordFromComponentTable(event.target.id)};
				cell8.appendChild(el8);
				document.getElementById("compTblLength").value=iteration;
			}
			
			function calculateExpiryDate(){
				var tblLength 		= document.getElementById('compTblLength').value;
				for(var i=1;i<=parseInt(tblLength);i++){
					var doc	=	document.getElementById("dateOfCollection"+i).value;
					var numberOfDaysToAdd=	document.getElementById("shelfLife"+i).value;
					var val 		= doc.split("/");
					var finalVal	=	val[1]+'/'+val[0]+'/'+val[2];
					var someDate 	= new Date(finalVal);
					someDate.setDate(someDate.getDate() + parseInt(numberOfDaysToAdd)); 
					var dd1 = someDate.getDate();
					var mm1 = someDate.getMonth() + 1;
					var y1 = someDate.getFullYear();
					var collector = dd1 + '/'+ mm1 + '/'+ y1;
					collector = collector.split("/");
					if (collector[0].length != 2) {
						if (collector[0].length == 1) {
							collector[0] = "0" + collector[0];
						}
					}
					if(collector[1].length != 2){
						if (collector[1].length == 1) {
							collector[1] = "0" + collector[1];
						}
					}
					var test1	=	collector.join('/');
					if(document.getElementById("shelfLife"+i).value == ""){
						document.getElementById("dateOfExpiry"+i).value	= "";
					}else{
						document.getElementById("dateOfExpiry"+i).value	=	test1;
					}
				}
			}
			function deleteRecordFromComponentTable(event) {
				var index= event;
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
								var tbl 		= 	document.getElementById('componentTbl');
								var length  	= 	tbl.rows.length;
								if(length>1){
									document.getElementById("componentTbl").deleteRow(index);
									for(var i=parseInt(index)+1;i<length;i++) {
										(function(i) {
											var j	=	i-1;
											document.getElementById('componentTypeDiv' + i).id			=	'componentTypeDiv' + j;
											document.getElementById('componentTypeDiv' + j).name		=	'componentTypeDiv' + j;
											
											document.getElementById('componentId' + i).id				=	'componentId' + j;
											document.getElementById('componentId' + j).name			    =	'componentId' + j;
											
											document.getElementById('quantity' + i).id					=	'quantity' + j;
											document.getElementById('quantity' + j).name				=	'quantity' + j;
											
											document.getElementById('volume' + i).id					=	'volume' + j;
											document.getElementById('volume' + j).name					=	'volume' + j;
											
											document.getElementById('shelfLife' + i).id					=	'shelfLife' + j;
											document.getElementById('shelfLife' + j).name				=	'shelfLife' + j;
											
											document.getElementById('dateOfCollectionDiv' + i).id		=	'dateOfCollectionDiv' + j;
											document.getElementById('dateOfCollectionDiv' + j).name	    =	'dateOfCollectionDiv' + j;
											document.getElementById('dateOfCollection' + i).id			=	'dateOfCollection' + j;
											document.getElementById('dateOfCollection' + j).name		=	'dateOfCollection' + j;
											
											document.getElementById('dateOfExpiry' + i).id				=	'dateOfExpiry' + j;
											document.getElementById('dateOfExpiry' + j).name			=	'dateOfExpiry' + j;
											
											document.getElementById('refrigerator' + i).id				=	'refrigerator' + j;
											document.getElementById('refrigerator' + j).name			=	'refrigerator' + j;
											
											document.getElementById('rack' + i).id						=	'rack' + j;
											document.getElementById('rack' + j).name					=	'rack' + j;
											
											document.getElementById(i).id								=	j;
											document.getElementById(j).name								=	'del' + j;
											document.getElementById(j).onclick							=	function(event){deleteRecordFromComponentTable(event.target.id)};
										}(i));
									}
									document.getElementById('compTblLength').value						=	length-2;
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('compTblLength').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromComponentTable(event.target.id)};
							}
						}
					});
			}
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status1 	=	(String) request.getAttribute("status");   	%>
					$('<div></div>').appendTo('body').html('<div><h5><%=status1%></h5></div>').dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							Ok: function () {
								$(this).dialog("close");
								window.opener.oTable3.fnDraw();
								window.close();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							window.opener.oTable3.fnDraw();
							window.close();
						}
					});
		<%		}%>		
				loadValues();
				document.getElementById('compTblLength').value	=	"";
				$('.jqte-test').jqte();
			});
	
	function resetServiceValues(){
		document.getElementById("componentId").value='';
		document.getElementById("componentId").readOnly=false;
		document.getElementById("componentType").value='';
		document.getElementById("componentType").readOnly=false;
	}
	
		
		</script>		
	</head>
	<body>	                 
            <form id="saveForm" name="saveForm" action="bloodComponentAction.do" method="post">
				<table width="100%" border="1">
					<tr width="100%">
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
										<td width="15%">Donor Name</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="dnrName1" name="dnrName1" ></label></strong></td>
										<td width="15%">Donor ID</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="dnrId" name="dnrId"></label></strong></td>
										<td width="20%" rowspan="4" align="right"><div style="display:none;padding-top: 6px;" id="imagePath" ><img id="photoCard" width="80" height="80"></div></td>
									</tr>
									<tr>
										<td>Age</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years"></label></strong></td>
										<td>PreDonation ID</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="preDonID" name="preDonID"></label></strong></td>
										<td></td>
									</tr>
									<tr>
										<td>Gender </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender"></label></strong></td>
										<td>Blood Group</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="bloodgroup" name="bloodgroup"></label></strong></td>
										<td></td>
									</tr>
								</table>
							</div>
						</td>
					</tr>
					<tr width="100%">
						<td>
							<table>
								<tr>
									<td>
										<div style="" id="titletxt">
											<h3>Component Preparation</h3>    
										</div>
									</td>
								</tr>
							
									<tr>
										<td align="right" > Blood Unit<span class="mandatory">*</span></td>
										<td><input type="text" id="preDonorId" name="preDonorId" class="input_field_medium validate[required]" maxlength="40" readonly /></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td align="right" > Blood Group<span class="mandatory">*</span></td>
										<td><input type="text" id="bloodGroup" name="bloodGroup"  class="input_field_medium validate[required]" maxlength="40" readonly /></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td align="right" > Bag Type<span class="mandatory">*</span></td>
										<td><input type="text" id="bagType" name="bagType"  class="input_field_medium validate[required]" maxlength="40" readonly /></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td align="right" > Volume<span class="mandatory">*</span></td>
										<td><input type="text" id="volume" name="volume"  class="input_field_medium validate[required]" maxlength="40" readonly /></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td align="right" > Component Type<span class="mandatory">*</span></td>
										<td>
											<input type="text" id="componentType" name="componentType"   />
											<input type="hidden" id="componentId" name="componentId"  />
											<input type="button" id="componentClear" name="componentClear" value="Clear" onclick="resetServiceValues()"/>
											<input type="button" id="add" name="add" value="Add" />
										</td>
									</tr>
							</table>
						</td>
					</tr>
				</table>
				</div>	
				<div id="demo_jui">
					<table id="componentTbl" class="display" width="100%">
						<thead>
							<tr class="hder" >
								<th>Component Type</th>
								<th>Quantity in No's</th>
								<th>Volume in ml</th>
								<th>Shelf Life(Days)</th>
								<th>Date Of Collection</th>
								<th>Date Of Expiry</th>
								<th>Refrigerator</th>
								<th>Shelf(Rack)</th>
								<th>Delete</th>
							</tr>
						</thead>
						<input name="compTblLength" id="compTblLength" type="hidden" value="0" />
					</table>
					<table>
						<tr>
							<td align="right" width="5%">
								<input type="button" name="save" id="save" value="Save" onClick="set('componentDetailsSave');">
							</td>
						</tr>
					</table>
					<input type="hidden" name="dispatch" id="dispatch">
					<input type="hidden" name="donationId" id="donationId"/>	
					<input type="hidden" name="blood" id="blood"/>	
					<input type="hidden" name="status" id="status"/>				
					<input type="hidden" name="dateOfColletion" id="dateOfColletion"/>
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
			</form>
	</body>