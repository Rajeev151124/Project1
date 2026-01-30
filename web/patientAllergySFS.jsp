<%@ page import="com.cgsl.neura.bean.AllergyDetailsTbl" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Calendar" %>
<%@ page import ="java.text.SimpleDateFormat" %>
<% Utility util = Utility.getInstance();
String ipaddress	=	request.getServerName();int port =	request.getLocalPort();


 %>
<%@ page import="java.net.InetAddress"%> 
<jsp:useBean id="PASearchBean" class="com.cgsl.neura.bean.AllergyDetailsTbl" scope="page" />
	<head>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>	
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<!-- calender -->
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">  
		<!-- calender -->
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="highcharts/highcharts.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/calendar.js"></script>
		<script src="js/aw.js" type="text/javascript"></script>
		<script language="javaScript" type="text/javascript" src="js/clinicalNoteFun.js"></script>
		<script language="javaScript" type="text/javascript" src="js/clinicalRecordDashboardScript.js"></script>
		

		<link href="css/aw.css" rel="stylesheet">
		<title>..:: Patient Allergy ::..</title>
		<script>
	function getMaterialIdFromMaterialSFS(value){
		document.getElementById('allergenID').value=value;
		if(document.getElementById('allergenID').value!=null && document.getElementById('allergenID').value!=''){
		$("select[name='allergenID'] option[value='"+value+"']").attr("selected", true);
		 }else{
			getAllergen(document.getElementById('allergyCategoryID').value,'allergenID',value);
		}
	}
			function getDate(){
				var date='';
				date=<%=util.getCurrentDate()%>;
				return true;
			}
			function checkQuote(it) {
				if(event.keyCode == 13) {//Enter
	                event.keyCode = 0;
	                return false;
                }
				if(event.keyCode == 34) {//double quotes
	                event.keyCode = 0;
	                return false;
                }
                if(event.keyCode == 39) {//single quotes
	                event.keyCode = 0;
	                return false;
                }
                if(event.keyCode === 92) {//back slash
                    event.keyCode = 0;
                    return false;
                }
                var remarksLen = document.getElementById("remarkss"+it).value.length;
                if(remarksLen >= 100){
                	event.keyCode = 0;
                    return false;
                }
            }
			function addRowToPTable(v){
				//alert("test");
				var flag=validations();
				var flag1= true;
				if(flag==true) {
					var a=document.getElementById('tablelength1').value;
					for(b=1;b <=parseInt(a);b++){			
						var allergy5=document.getElementById('allergyCategoryID').value;
						var abc = document.getElementById("allergyCategoryID");
						var cateValue = abc.options[abc.selectedIndex].value;
						
						var allergen51=document.getElementById("allergenID").value;
						var allergy= document.getElementById("allergenID");
						var cateValue1 = allergy.options[allergy.selectedIndex].value;
						
						var reaction5=document.getElementById("reactionID").value;
						var reaction= document.getElementById("reactionID");
						var cateValue2 = reaction.options[reaction.selectedIndex].value;
						 if((document.getElementById('allergycategoryId'+b).value) == (cateValue) && (document.getElementById('allergenId'+b).value) == (cateValue1) && (document.getElementById('reactionId'+b).value) == (cateValue2)){				
							alert('Record Already there, Update that Record');
							flag1=false;	
							break;			
						} 
					}
				  
					if(flag1){
						var mlastRow = document.getElementById('tablelength1').value ;
						var lastRow=0;
						lastRow =  parseInt(mlastRow) + 1 ;
						var tbl = document.getElementById('PatientTable');
						var iteration = lastRow;
						var row = tbl.insertRow(lastRow);
						
						//create cell0 for index------0
						var cell0 = row.insertCell(0);
			var textNode = document.createTextNode(iteration);
			var el0=document.createElement("div");
			el0.id="alSno"+iteration;
			el0.name="alSno"+iteration;
			var textNode = document.createTextNode(iteration);
			el0.appendChild(textNode);
						cell0.appendChild(el0);
						//create cell--------------------1 
						var cell1 = row.insertCell(1);
						var el1 = document.createElement('input');
						el1.type = 'checkbox';
						el1.name = 'nar' + iteration;
						el1.id = 'nar' + iteration; 
						cell1.style.textAlign = "center";
						el1.checked = true;
						cell1.appendChild(el1);
						
						var abc = document.getElementById("allergyCategoryID");
						var cateValue = abc.options[abc.selectedIndex].text;
						var cateId = abc.options[abc.selectedIndex].value;
						//create cell---------2
						var cell2 = row.insertCell(2);
						var el2 = document.createElement('input');
						el2.type = 'text';
						cell2.style.textAlign = "center";
						el2.name = 'allergycategory' + iteration;
						el2.id = 'allergycategory' + iteration;
						if(cateId=="others"){
							el2.value="";
							el2.className	=	"input_field_large validate[required]";
						}else{
							el2.readOnly=true;
							el2.value=cateValue;
						}
						cell2.appendChild(el2);
						var el21 = document.createElement('input');
						el21.type = 'hidden';
						el21.name = 'allergycategoryId' + iteration;
						el21.id = 'allergycategoryId' + iteration;
						el21.value=cateId;
						cell2.appendChild(el21);
						
						var allergy= document.getElementById("allergenID");
						var cateValue1 = allergy.options[allergy.selectedIndex].text;
						var allId = allergy.options[allergy.selectedIndex].value;
						//create cell---------3
						var cell3 = row.insertCell(3);
						var el3 = document.createElement('input');
						//el3.type = 'hidden';
						el3.type = 'text';
						el3.name = 'allergen' + iteration;
						el3.id = 'allergen' + iteration;
						cell3.style.textAlign = "center";
						if(allId=="others"){
							el3.className	=	"input_field_large validate[required]";
							el3.value="";
						}else{
							el3.readOnly=true;
							el3.value=cateValue1;
						}
						cell3.appendChild(el3);
						var el31 = document.createElement('input');
						el31.type = 'hidden';
						el31.name = 'allergenId' + iteration;
						el31.id = 'allergenId' + iteration;
						el31.value=allId;
						cell3.appendChild(el31);
						
						var reaction= document.getElementById("reactionID");
						var cateValue2 = reaction.options[reaction.selectedIndex].text;
						var reactionId = reaction.options[reaction.selectedIndex].value;
						//create cell---------4
						var cell4 = row.insertCell(4);
						var el4 = document.createElement('input');
						el4.type = 'text';
						el4.name = 'reaction' + iteration;
						el4.id = 'reaction' + iteration;
						cell4.style.textAlign = "center";
						if(reactionId == "others"){
							el4.className	=	"input_field_large validate[required]";
							el4.value="";
						}else{
							el4.readOnly=true;
							el4.value=cateValue2;
						}
						cell4.appendChild(el4);
						var el41 = document.createElement('input');
						el41.type = 'hidden';
						el41.name = 'reactionId' + iteration;
						el41.id = 'reactionId' + iteration;
						el41.value=reactionId;
						cell4.appendChild(el41);
						
						var cell9 = row.insertCell(5);
						var el9 = document.createElement('input');
						el9.type = 'text';
						el9.name = 'remarkss' + iteration;
						el9.id = 'remarkss' + iteration;
						cell9.style.textAlign = "center";
						el9.maxLength = 100;
						el9.onkeypress = function(){return checkQuote(iteration)};
						cell9.appendChild(el9);
						
						//create cell-------------------------5
						var cell5 = row.insertCell(6);
						var el5 = document.createElement('SELECT') ;
						el5.name = 'status' + iteration;
						el5.id = 'status' + iteration;
						cell5.style.textAlign = "center";
						var objOption = document.createElement('option') ;  
						var objOption1 = document.createElement('option') ; 
						var objOption2 = document.createElement('option') ; 
						objOption.text="Open"; 
						objOption.value="Open";
						objOption1.text="Close"; 
						objOption1.value="Close";
						objOption2.text="Reopen"; 
						objOption2.value="Reopen";
						el5.options.add(objOption) 
						el5.options.add(objOption1) 
						el5.options.add(objOption2) 
						cell5.appendChild(el5); 
						var date = new Date().getDate()+"/"+(new Date().getMonth()+1) +"/"+new Date().getFullYear();
						
						//create cell---------6
						var cell6 = row.insertCell(7);
						var el6 = document.createElement('input');
						el6.type = 'text';
						el6.readOnly=true;
						el6.name = 'datee' + iteration;
						el6.id = 'datee' + iteration;
						cell6.style.textAlign = "center";
						el6.value=document.getElementById("recordedDate").value=date;
						cell6.appendChild(el6);
						var time=new Date().getHours()+":"+ new Date().getMinutes()+":"+ new Date().getSeconds();
						
						//create cell---------7
						var cell7 = row.insertCell(8);
						var el7 = document.createElement('input');
						el7.type = 'text';
						el7.readOnly=true;
						el7.name = 'timee' + iteration;
						el7.id = 'timee' + iteration;
						cell7.style.textAlign = "center";
						el7.value=time;
						cell7.appendChild(el7);  
						
						var cell8 = row.insertCell(9);
						var el8 = document.createElement('img');
						el8.name = 'alDel' + iteration;
						el8.id = 'alDel' + iteration;
						el8.src="images/delete.png";
						cell8.style.textAlign = "center";
						el8.onclick = function(){deleteRecordFromAllergyTable(iteration)};
						cell8.appendChild(el8);
										
						document.saveForm.tablelength1.value=parseInt(lastRow); 
			<%			ArrayList all=new ArrayList();
						if(request.getAttribute("PatientAllergySearchList")!=null){
							all=(ArrayList)request.getAttribute("PatientAllergySearchList");
						}
						if(all.size()>0 && all!=null){%>
							document.getElementById("TblLength").value= lastRow;  
			<%			}%>
						$("#saveForm").validationEngine();
					}
				}
			}
			
			    function deleteRecordFromAllergyTable(index) {
					 //alert(index);
									document.getElementById('alDel' + index).onclick			=	"";
									$('<div></div>').appendTo('body')
										.html('<div><h6><br> Do you want to Delete?</h6></div>')
										.dialog({
											modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
											width: 'auto', resizable: false,
											buttons: {
												No: function () {
													$(this).dialog("close");
													document.getElementById('alDel' + index).onclick			=	function(){deleteRecordFromAllergyTable(index)};
												},
												Yes: function () {
													var length  	= 	document.getElementById('tablelength1').value;
													 //alert(length+"--length");
													document.getElementById("PatientTable").deleteRow(index);
													for(var i=index+1;i<=length;i++) {
														(function(i) {
															var j	=	i-1;
															document.getElementById('nar' + i).id					=	'nar' + j;
															document.getElementById('nar' + j).name				=	'nar' + j;
															document.getElementById('nar' + j).innerHTML			=	j;
															document.getElementById('alSno' + i).id					=	'alSno' + j;
								document.getElementById('alSno' + j).name				=	'alSno' + j;
								document.getElementById('alSno' + j).innerHTML			=	j;
															document.getElementById('allergycategoryId'+i).id		=	'allergycategoryId' + j;
															document.getElementById('allergycategoryId'+j).name	=	'allergycategoryId' + j;
															document.getElementById('allergenId'+i).id		=	'allergenId' + j;
															document.getElementById('allergenId'+j).name	=	'allergenId' + j;
															document.getElementById('reactionId'+i).id		=	'reactionId' + j;
															document.getElementById('reactionId'+j).name	=	'reactionId' + j;
															document.getElementById('allergycategory'+i).id		=	'allergycategory' + j;
															document.getElementById('allergycategory'+j).name		=	'allergycategory' + j;
															document.getElementById('allergen'+i).id		=	'allergen' + j;
															document.getElementById('allergen'+j).name	=	'allergen' + j;
															document.getElementById('reaction'+i).id		=	'reaction' + j;
															document.getElementById('reaction'+j).name		=	'reaction' + j;
															document.getElementById('status'+i).id			=	'status' + j;
															document.getElementById('status'+j).name			=	'status' + j;
															document.getElementById('datee' + i).id			=	'datee' + j;
															document.getElementById('datee' + j).name			=	'datee' + j;
															document.getElementById('timee' + i).id					=	'timee' + j;
															document.getElementById('timee' + j).name				=	'timee' + j;
															document.getElementById('remarkss' + i).id					=	'remarkss' + j;
															document.getElementById('remarkss' + j).name				=	'remarkss' + j;
															document.getElementById('alDel' + i).id			=	'alDel' + j;
															document.getElementById('alDel' + j).name		=	'alDel' + j;
															document.getElementById('alDel' + j).onclick		=	function(){deleteRecordFromAllergyTable(j)};
														}(i));	
													}
													document.getElementById('tablelength1').value			=	length-1;
													$(this).remove();
												}
											},
											close: function (event, ui) {
												$(this).remove();
												if(document.getElementById('tablelength1').value != 0){
													document.getElementById('alDel' + index).onclick			=	function(){deleteRecordFromAllergyTable(index)};
												}
											}
										});
								}
			
			function validations(){
				var pid=document.getElementById("patId").value;
				var acotagory=document.getElementById("allergyCategoryID").value;
				var allergennn=document.getElementById("allergenID").value;
				var reactionnn=document.getElementById("reactionID").value;
				if(pid==""){
					alert("Please Provide Patient ID");
					document.getElementById("patId").focus();
					return false;
				}else if(acotagory==""){
					alert("Please Select Allergy Category");
					document.getElementById("allergyCategoryID").focus();
					return false;
				}else if(allergennn==""){
					alert("Please Select Allergen");
					document.getElementById("allergenID").focus();
					return false;
				}else if(reactionnn==""){
					alert("Please Select Reaction");
					document.getElementById("reactionID").focus();
					return false;
				}
				return true;
			}
			
			
			function getSaveValidation(obj){
				var i=document.getElementById("tablelength1").value;
				var flag=false;
				if(i>0){
					for(var j=1;j<=i;j++){
						if(document.getElementById("nar"+j).checked){
							flag=true;
						}
					}
				}else{
					if(document.getElementById("noAllergy").checked){
						flag	=	true;
					}
				}
				if(flag==false){
					alert("Please Select Check Box of Required Record");
					return false;
				}else{
					return true;
				}
			}
			
			function viewHistory(){
				var value=document.getElementById('patId').value;
				window.open('changeHistory.jsp?name=Patient ID&id='+value+'&tableName=allergy_details_tbl','127','width=500,height=300')
			}
			function getValidationOnStaus(obj,obj1,value){
				if(obj1=="Open" && obj=="Reopen"){
					alert("Please Check The Status");
					document.getElementById('status'+value).value=obj1;
					return false;
				}
				if(obj1=="Close" && obj=="Open"){
					alert("Please Check The Status");
					document.getElementById('status'+value).value=obj1;
					return false;
				}
				if(obj1=="Reopen" && obj=="Open"){
					alert("Please Check The Status");
					document.getElementById('status'+value).value=obj1;
					return false;
				}
				return true;
			}
			
			function set(target){
				document.saveForm.dispatch.value=target;		
			}
			
			function loadValues(){
				//alert("Govind");
			<%	if(request.getParameter("patientID")!=null && !request.getParameter("patientID").equals("")){%>
					document.getElementById('patId').value='<%=request.getParameter("patientID")%>';
					document.getElementById('epdId').value='<%=request.getParameter("episodeId")%>';
					document.getElementById('fetch').click();
			<%	}%>
			}
			$(document).ready(function(){ 
				$("#saveForm").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
			<%	SimpleDateFormat sdf=new SimpleDateFormat(util.getDateFormat());
				SimpleDateFormat sdfDisp=new SimpleDateFormat("dd/MM/yyyy");
				//InetAddress ownIP		=	InetAddress.getLocalHost();
				//String ipaddress		=	ownIP.getHostAddress();	
				if(request.getAttribute("PatientAllergyStatus")!=null){
					String AllergyStatus1 =(String)request.getAttribute("PatientAllergyStatus");%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Nurse Vitals', 
						message:  '<%=AllergyStatus1%>', 
						timeout:   2000 
					});	
				/*	setTimeout(function() {
    window.close(); // Closes the current window
}, 1000);*/
			<%	}
				EpisodeDetailsTbl epd=null;
				if(request.getAttribute("patientAllergySearchBean")!=null){
					PASearchBean =(AllergyDetailsTbl)request.getAttribute("patientAllergySearchBean");%>
					document.getElementById("patId").value	=	'<%=PASearchBean.getPatientDetailsTbl().getPatientId()%>';
					var request1 = new XMLHttpRequest();var patientValue='<%=PASearchBean.getPatientDetailsTbl().getPatientId()%>';
	     request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg', true);
		   request1.send();request1.onload = function() { status = request1.status;if (request1.status == 200){  
		  document.getElementById('photoCard1').style.display='block';
		  document.getElementById("photoCard1").innerHTML                = '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg" alt="Photo" height="75" width="80">';				 } else {}}
			<%		epd=util.getEpisodeDetailsByPatientId(PASearchBean.getPatientDetailsTbl().getPatientId(),PASearchBean.getEpisodeDetailsTbl().getEpisodeId());
			if((epd != null && epd.getEpisodeId() != null && !epd.getEpisodeId().isEmpty())){
						String imagePath=	epd.getPatientDetailsTbl().getPatientImagePath();		%>
						document.getElementById("epdId").value	=	'<%=epd.getEpisodeId()%>';
						document.getElementById("patId1").innerHTML		=	'<%=epd.getPatientDetailsTbl().getPatientId()%>';
						document.getElementById("patName").innerHTML		=	'<%=epd.getPatientDetailsTbl().getFirstName()%>'+" "+'<%=epd.getPatientDetailsTbl().getLastName()%>';
			<%			if(epd.getPatientDetailsTbl().getDob() != null) { %>
							document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdf.format(epd.getPatientDetailsTbl().getDob()))%>';
			<%			}
						if(epd.getPatientDetailsTbl().getMasterBloodGroupTbl() != null) { %>
							document.getElementById("bloodGroup").innerHTML		=	'<%=epd.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
			<%			}	%>
						document.getElementById("gender").innerHTML			=	'<%=epd.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
			<%			if(epd.getPatientDetailsTbl().getPhotoIdCard() != null) {
							byte[] patIdCardImage;
							patIdCardImage=Base64.encodeBase64(epd.getPatientDetailsTbl().getPhotoIdCard());%>
							//document.getElementById('imagePath').style.display='block';
							createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			<%			}else{
							if(epd.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
								//document.getElementById("pic").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
								
								
								photoCard.setAttribute("src", "images/femaleImage.jpeg");
			<%				} else {%>
								photoCard.setAttribute("src", "images/maleImage.jpeg");
			<%				}
						}%>
							document.getElementById("visit").innerHTML				=	'<%=epd.getEpisodeId()%>';
			<%			if(epd.getEmpDetailsTbl()!=null){%>
							document.getElementById("doctor").innerHTML				=	'<%=epd.getEmpDetailsTbl().getFirstName()+" "+epd.getEmpDetailsTbl().getLastName()%>';		
			<%			}
						if(epd.getMasterDepartmentTbl()!=null){%>
							document.getElementById("speciality").innerHTML				=	'<%=epd.getMasterDepartmentTbl().getDepartmentDesc()%>';		
			<%			}
						if(epd.getGeneratedDate()!=null){%>
							document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfDisp.format(epd.getGeneratedDate())%>';		
			<%			}
					}
				}
				int kk = 1;
				ArrayList al2=new ArrayList();
				if(request.getAttribute("PatientAllergySearchList")!=null){
					al2=(ArrayList)request.getAttribute("PatientAllergySearchList");
					kk = al2.size();%>
					$('#patId').attr('readonly', true);
			<%	} %>
			
			<%	if(request.getAttribute("noAllergy")!=null && request.getAttribute("noAllergy").equals("")){	%>
					document.getElementById("noAllergy").disabled	=	true;
			<%	}else if(request.getAttribute("noAllergy")!=null && request.getAttribute("noAllergy").equals("yes")){	%>
					document.getElementById("noAllergy").checked	=	true;
					disableAllergyFields();
			<%	}	%>
				loadValues();
				
			});
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			
			function disableAllergyFields(){
				if(document.getElementById("noAllergy").checked){
					document.getElementById("allergyCategoryID").disabled	=	true;
					document.getElementById("allergenID").disabled	=	true;
					document.getElementById("reactionID").disabled	=	true;
				}else{
					document.getElementById("allergyCategoryID").disabled	=	false;
					document.getElementById("allergenID").disabled	=	false;
					document.getElementById("reactionID").disabled	=	false;
				}
			}
		function restartPage() {
        event.preventDefault();
		window.location.reload();
    }
		</script>
	</head>	
	<body>
		<div id="content">            
			<div id="wrapper1">
				<div style="" id="titletxt">
					<h3>Add Patient Allergy</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="addpatientallergy.do" method="post">
					<%	if(epd!=null && epd.getEpisodeType()!=null){
						if(epd.getEpisodeType().equalsIgnoreCase("opd") || epd.getEpisodeType().equalsIgnoreCase("hlck") || epd.getEpisodeType().equalsIgnoreCase("proc") || epd.getEpisodeType().equalsIgnoreCase("rtd") || epd.getEpisodeType().equalsIgnoreCase("tc")){%>
							<table width="100%">
								<tr>
									<td>
										<div id="patientBanner" class="patientBanner">
											<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
												<tr>
													<td width="10%">Patient Name</td>
													<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
													<td width="15%">Patient ID</td>
													<td width="20%">:&nbsp;&nbsp;<strong><label id="patId1" value=""></label></strong></td>
													<td width="10%">Encounter ID</td>
													<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
													<td width="20%" rowspan="3" align="right"><div id="photoCard1" ><img id="photoCard" width="80" height="80"></div></td>
												</tr>
												<tr>
													<td>Age</td>
													<td>:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
													<td>Gender </td>
													<td>:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
													<td>Blood Group</td>
													<td>:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
													<td></td>
												</tr>
												<tr>
													<td>Speciality</td>
													<td>:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
													<td>Consulting Doctor</td>
													<td>:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
													<td>Visit Date</td>
													<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
													<td></td>
												</tr>
												<tr>
													<td></td>
													<td></td>
													<td></td>
													<td></td>
													<td></td>
													<td></td>
													<td></td>
												</tr>
											</table>
										</div>
										<div id="patientbannerRight" class="patientbannerRight"></div>
									</td>
								</tr>
							</table>
			<%			}else{%>
							<table width="100%">
								<tr>
									<td>
										<div id="patientBanner" class="patientBanner">
											<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
												<tr>
													<td width="10%">Patient Name</td>
													<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
													<td width="10%">Patient ID</td>
													<td width="20%">:&nbsp;&nbsp;<strong><label id="patId1" value=""></label></strong></td>
													<td width="10%">Encounter ID</td>
													<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
													<td width="20%" rowspan="3" align="right"><div  id="photoCard1"><img id="photoCard" width="80" height="80"></div></td>
												</tr>
												<tr>
													<td>Age</td>
													<td>:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
													<td>Gender </td>
													<td>:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
													<td>Blood Group</td>
													<td>:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
													<td></td>
												</tr>
												<tr>
													<td>Speciality</td>
													<td>:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
													<td>Attending Doctor</td>
													<td>:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
													<td>Admitting Doctor</td>
													<td>:&nbsp;&nbsp;<strong><label id="admittingDoctor" value=""></label></strong></td>
													<td></td>
												</tr>
												<tr>
													<td>Date of Admission</td>
													<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
													<td>Discharge Date</td>
													<td>:&nbsp;&nbsp;<strong><label id="dischargeDate" value=""></label></strong></td>
													<td>Nursing Station/Bed</td>
													<td>:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong>/<strong><label id="bedNameView" value=""></label></strong></td>
													<td></td>
												</tr>
											</table>
										</div>
										<div id="patientbannerRight" class="patientbannerRight"></div>
									</td>
								</tr>
							</table>
			<%			}
					}%>
					<table width="100%" border="0">
						<input type="hidden" id="ptid" name="ptid" value="" />
						<input type="hidden" id="litem" name="litem" value="" />
						<tr>
							<td>
								<table width="100%" >
									<tbody>
										<tr style="display:none;">
											<td width="49%" align=right >Patient ID <span class="mandatory">*</span></td>
											<td width="51%"><input type="text" class="input_field_medium validate[required,custom[onlyLetterNumber]]"  id="patId" size="15" name="patId" />
													<input type="hidden" name="epdId" id="epdId"/>
													<INPUT name="fetch" type="submit" id="fetch"  value="Previous Allergies" style="height:30px;width:125px" onclick="set('search');"/>
											</td>
										</TR>
										<tr>
											<td width="49%" align=right>
												<input type="checkbox" id="noAllergy" name="noAllergy" onclick="disableAllergyFields()"/>
											</td>
											<td width="51%" >No Known Allergy</td>
										</tr>
										<tr>
											<td width="49%" align=right>Allergy Category <span class="mandatory">*</span></td>
											<td width="51%" >
												<select id="allergyCategoryID" name="allergyCategoryID" onchange="getAllergen(this.value,'allergenID')">
													<option value=""> </option>
											   <% 	try{
														Hashtable ht		= 	util.getAllergyCategoryList();
														ArrayList listOfIds =	(ArrayList) ht.get("Ids");
														Integer id			=	0;
														String desc			=	"";
														int deptId 			= 	0;											
														if(listOfIds != null) {
															for(int i=0;i<listOfIds.size();i++) {
																id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(id).toString();
																if(deptId == id) {  %>
																	<option value="<%=id%>" selected="selected"> <%=desc%></option>
											<%					} else {  %>
																	<option value="<%=id%>" > <%=desc%></option>
											<%					}
															} 
														}
													} catch (Exception e) {
														e.printStackTrace();
													}	%>
													<option value="others">Others</option>
												</select> 
											</td>	
										</tr>
									<!-- 	<tr>
										
										<td align="right">Generic  </td>
										<td align="left"><select id="molecule" name="molecule"  class="input_field_ldropdown validate[optional]" onChange="getDescFromId('moleculeDesc','molecule');getDrugsBasedOnGeneric(this.value,'allergenID')" disabled>
											<option value="">Select</option>
									<% try {
											Hashtable ht		= 	util.getMoleculeDetailList();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											int id				=	0;
											String desc			=	"";
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString(); %>
														<option value="<%=id%>"><%=desc%></option>
												<%	}
											}
									} catch (Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
								<input id="drugSfsId" type="button" value="..." onclick="getmaterialSfsDrugs(document.getElementById('allergyCategoryID').value)" disabled> <input type="hidden" id="moleculeDesc" name="moleculeDesc" />
								<input type="hidden" id="moleculeDesc" name="moleculeDesc" />
								</td>
										</tr>-->
										<tr >
													<td align="right">Allergen</td>
													<td align="left"><select style="width:200px;" id="allergenID" name="allergenID" class="validate[optional]" >
															<option value=""> </option>
															<option value="others">Others</option>
														</select> <!--  <input id="allergenSfsId" type="button" value="..." onclick="getmaterial(document.getElementById('molecule').value);" disabled />    -->   
													</td>
												</tr>     
										<tr >
											<td align=right>Reactions <span class="mandatory">*</span></td>
											<td>
												<select id="reactionID" name="reactionID">
													<option value=""> </option>
												<% 	try{
														Hashtable ht		= 	util.getReactionListWithoutAssignment();
														ArrayList listOfIds =	(ArrayList) ht.get("Ids");
														Integer id			=	0;
														String desc			=	"";
														int deptId 			= 	0;											
														if(listOfIds != null) {
															for(int i=0;i<listOfIds.size();i++) {
																id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																desc 		= 	ht.get(id).toString();
																if(deptId == id) {  %>
																	<option value="<%=id%>" selected="selected"> <%=desc%></option>
												<%				} else {  %>
																	<option value="<%=id%>" > <%=desc%></option>
												<%				}
															} 
														}
													} catch (Exception e) {
														e.printStackTrace();
													}	%>
													<option value="others">Others</option>	
												</select>
											</td>
										</tr>
										<tr >
											<input type="hidden" id="recordedDate" size="15" name="recordedDate1" value="<%=""%>"/>
											<input type="hidden" id="patientTime" name="patientTime" size="15" value="<%=""%>" />
											<input type="hidden" id="recordedBy" size="15" name="recordedBy" value="surya"/>      
										</tr>
										<tr>
											<th class=tblFooters align=right colspan=5>
												<input id="btnAdd" type="button" value="Add" onClick="addRowToPTable('<%=kk%>');" />
								               <input type="submit" name="restart" id="restart" value="Reset" onclick="restartPage()" />
											</th>
										</tr>
									</tbody>
								</table>
							</td>
						</tr>
						<!-- Second table-->
						<tr>
							<td valign="top">
								<table id="PatientTable" name="PatientTable" border="0" width="100%">
									<tr class="hder">
										<td></td>
										<td><b>Check</b></td>
										<td><b>Allergy Category</b></td>
										<td><b>Allergen</b></td>
										<td><b>Reactions</b></td>
										<td><b>Remarks</b></td>
										<td><b>Status</b></td>
										<td><b>Recorded Date</b></td>
										<td><b>Recorded Time</b></td>
									</tr>
								<%
									int p=0;
									SimpleDateFormat Dateformate 	= 	new SimpleDateFormat("dd/MM/yyyy");
									ArrayList al=new ArrayList();
									int tsize=0;
									int csize=al.size();
									try {
										if(request.getAttribute("PatientAllergySearchList")!=null){
											al=(ArrayList)request.getAttribute("PatientAllergySearchList");
										}
										if(al.size()>0 && al!=null){
											Iterator it = al.iterator();
											int k=1;
											while(it.hasNext()){
												AllergyDetailsTbl abc=(AllergyDetailsTbl)it.next();  
												String allergyCategorydesc="";
												String allergendesc="";
												String reactiondesc="";
												String allergyCategoryID="";
												String allergenID="";
												String reactionID="";
												if(abc.getMasterAllergyCategoryTbl()!=null){
													allergyCategorydesc	=	abc.getMasterAllergyCategoryTbl().getAllergyCategoryDesc();
													allergyCategoryID	=	abc.getMasterAllergyCategoryTbl().getAllergyCategoryId().toString();
												}else{
													if(abc.getAllergyCategoryRemarks()!=null){
														allergyCategorydesc	=	abc.getAllergyCategoryRemarks();
														allergyCategoryID	=	"others";
													}else{
														allergyCategorydesc	=	"";
													}
												}
												
												if(abc.getMasterAllergenTbl()!=null){
													allergendesc	=	abc.getMasterAllergenTbl().getAllergenDesc();
													allergenID		=	abc.getMasterAllergenTbl().getAllergenId().toString();
												}else{
													if(abc.getAllergenRemarks()!=null){
														allergendesc	=	abc.getAllergenRemarks();
														allergenID		=	"others";
													}else{
														allergendesc	=	"";
													}
												}
												
												if(abc.getMasterAllergyReactionsTbl()!=null){
													reactiondesc	=	abc.getMasterAllergyReactionsTbl().getReactionDesc();
													reactionID		=	abc.getMasterAllergyReactionsTbl().getReactionId().toString();
												}else{
													if(abc.getAllergyReactionRemarks()!=null){
														reactiondesc	=	abc.getAllergyReactionRemarks();
														reactionID		=	"others";
													}else{
														reactiondesc	=	"";
													}
												}
												String remarksInTbl = "";
												if(abc.getRemarks()!=null){
													remarksInTbl	=	abc.getRemarks();
												}
												
												String status=abc.getStatus();				
												String fDate= Dateformate.format(abc.getRecordedDate());   //util.convertDateFormat(abc.  getRecordedDate(),"yyyy-mm-dd","dd/mm/yyyy");
												tsize=al.size();%>	
									<tr>
										<td align=center><input type="hidden" id="itemID<%=k%>" name="itemID<%=k%>" value="<%=abc.getItemId()%>" readonly="readonly" size="2" /><%=k%></td>
										<td align=center><input type="checkbox" id="nar<%=k%>" name="nar<%=k%>" checked  value="<%=abc.getItemId()%>" />
										<input type="hidden" id="alSno<%=k%>" name="alSno<%=k%>"  value="<%=abc.getItemId()%>" /></td>
										<td align=center>
											<input type="text" id="allergycategory<%=k%>" name="allergycategory<%=k%>" readonly="readonly" value="<%=allergyCategorydesc%>" />
											<input type="hidden" id="allergycategoryId<%=k%>" name="allergycategoryId<%=k%>" readonly="readonly" value="<%=allergyCategoryID%>" />
										</td>
										<td align=center>
											<input type="text" id="allergen<%=k%>" name="allergen<%=k%>" readonly="readonly" value="<%=allergendesc%>" />
											<input type="hidden" id="allergenId<%=k%>" name="allergenId<%=k%>" readonly="readonly" value="<%=allergenID%>" />
										</td>
										<td align=center>
											<input type="text" id="reaction<%=k%>" name="reaction<%=k%>" readonly="readonly" value="<%=reactiondesc%>" />
											<input type="hidden" id="reactionId<%=k%>" name="reactionId<%=k%>" readonly="readonly" value="<%=reactionID%>" />
											<td align=center><input type="text" id="recordRemarks<%=k%>" name="recordRemarks<%=k%>" readonly="readonly" value="<%=remarksInTbl%>" /></td>
										</td>
								<%				if(status.equals("Open")){      	  %> 
										<td align=center><select name="status<%=k%>" id="status<%=k%>" value="<%=abc.getStatus()%>" onchange="return getValidationOnStaus(this.value,'<%=abc.getStatus()%>',<%=k%>)" >
												<option value="Open" selected="true">Open</option><option value="Close">Close</option><option value="Reopen">Reopen</option></select></TD>  
								<% 				} else if(status.equals("Close")) { %>
										<TD align=center><select name="status<%=k%>" id="status<%=k%>" value="<%=abc.getStatus()%>" onchange="return getValidationOnStaus(this.value,'<%=abc.getStatus()%>',<%=k%>)" >
												<option value="Open">Open</option><option value="Close" selected="true">Close</option><option value="Reopen">Reopen</option></select></TD>
								<%  			} else { %>
										<TD align=center><select name="status<%=k%>" id="status<%=k%>" value="<%=abc.getStatus()%>" onchange="return getValidationOnStaus(this.value,'<%=abc.getStatus()%>',<%=k%>)" >
												<option value="Open">Open</option><option value="Close">Close</option><option value="Reopen" selected="true">Reopen</option></select></TD>
								<% 				} %>
										<td align=center><input type="text" id="recorddate<%=k%>" name="recorddate<%=k%>" readonly="readonly" value="<%=fDate%>" /></td>
										<td align=center><input type="text" id="recordtime<%=k%>" name="recordtime<%=k%>" readonly="readonly" value="<%=abc.getRecordedTime()%>" /><input type="hidden" id="ptlength" name="ptlength" value="<%=k%>" /><input type="hidden" id="checking" name="checking" value="<%=abc.getStatus()%>" /></td>
									</tr>
								<%				k++;
												p=k;
											}%>	 
									<input type="hidden" id="tklength" name="tklength" value="<%=k%>" />
									<input type="hidden" id="TblLength" name="TblLength" value="<%=k%>" />
								<%		} 
									}catch(Exception e) {}%>
									<input type="hidden" id="displayLength" name="displayLength" value="<%=al.size()%>" />
									<input type="hidden" name="tablelength1"  id="tablelength1" value="<%=al.size()%>"/> 
								</table> 
								<table width="100%" id="pbtable" name="pbtable">
									<tr>
										<th class=tblFooters align=right colspan=5>
								<%    	String clinical ="";
										if(request.getParameter("purpose")!=null){
											clinical=request.getParameter("purpose");
										}if(request.getAttribute("purpose")!=null){
											clinical=(String)request.getAttribute("purpose");
										} %>	
									<input type="hidden" name="clinicalRecord" id="clinicalRecord" value="<%=clinical%>" />		
								<%	if(request.getAttribute("Display")!=null){	%>
											<input name="add" type="submit" id="add" value="Update" onclick="set('save');return getSaveValidation('<%=p%>');" />
											<input name="delete" type="submit" id="delete" value="Delete" style="display:none;" onclick="set('delete');return getSaveValidation('<%=p%>');" />
											<input type="button" value="View History" onClick="viewHistory()"/>
								<%	}else{%>		
											<input name="add" type="submit" id="add" value="Save" onclick="set('save');return getSaveValidation('<%=p%>');" />
								<% 	}  %>
											<input type="hidden" name="dispatch" id="dispatch"/>
										</th>
									</tr>
								</table>
							</td>	
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>