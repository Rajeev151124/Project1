<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
<%@ page import="com.cgsl.neura.bean.BloodBankCrossMatchTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
<%@ page import="java.text.SimpleDateFormat" %>
<% Utility util = Utility.getInstance();
HttpSession session1				=	request.getSession(false);
UserProfilesTbl user			=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
int port			=	request.getLocalPort();
String ipaddress	=	request.getServerName();
SimpleDateFormat sdf3=new SimpleDateFormat("HH:mm");
SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
long serverTime 					=	System.currentTimeMillis(); // Get current server time.
java.util.Date resultdate 			=	new java.util.Date(serverTime);
String currentDate					=	sdf1.format(resultdate);
String currentTime					=	sdf3.format(serverTime);
String genBy = "";
Long loginEmpId = 0l;
if(user.getEmpDetailsTbl()!=null){
	genBy =	util.getDoctorFullName(user.getEmpDetailsTbl());
	loginEmpId = user.getEmpDetailsTbl().getEmployeeId();
	
}%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<jsp:useBean id="epSerForm" class="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" scope="page" />
<jsp:useBean id="crossMatchForm" class="com.cgsl.neura.bean.BloodBankCrossMatchTbl" scope="page" />
<html>
<style>
#wrapper1 {
    background-color: #FFFFFF;
    background-image: url("images/cgsl_logo_watermark.jpg");
    background-position: center center;
    background-repeat: no-repeat;
    border: 2px solid #FFFFFF;
    border-radius: 10px;
    box-shadow: 0 0 3px #AAAAAA;
    height: 100%;
    overflow: scroll;
    width: 100%;
	
}
.ui-dialog .ui-dialog-titlebar-close span {
    display: block !important;
    margin: 1px !important;
}
</style>
<head>
	<script language="javaScript" type="text/javaScript" src="js/episodeajax.js"></script>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<script src="js/jquery-1.js" type="text/javascript"></script>
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<script type="text/javascript" src="js/jquery-ui.min.js"></script>
	
	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<script src="js/jquery.ui.timepicker.js"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
</head>
<script>
	$(document).ready(function() {
		document.getElementById("checkTblLength").value=0;
		document.getElementById("crossMatchTblLength").value=0;
			var bloodGroupValue="";
			var matrixId="";
			window.moveTo(0,0); 
			window.resizeTo(screen.availWidth ,screen.availHeight); 
			document.getElementById('loginUserId').value = '<%=loginEmpId%>';
			document.getElementById('loginUserName').value = '<%=genBy%>';
			document.getElementById('currentDate').value = '<%=currentDate%>';
			document.getElementById('currentTime').value = '<%=currentTime%>';
	<%		
			
			String patientId 		=	"";
			String age1				=	"";
			SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdfv 	= 	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdfv1 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat sdfvt 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat timeFormatter1 =	new SimpleDateFormat("HH:mm");
			String patFullName = "";
			if(request.getAttribute("episodeBean") != null) {
				epForm 				=	(EpisodeDetailsTbl) request.getAttribute("episodeBean");	
				if(epForm.getPatientDetailsTbl()!=null) {
					String imagePath=	epForm.getPatientDetailsTbl().getPatientImagePath();		%>
					document.getElementById("patId").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("patientId").value				=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
		<%			if(epForm.getPatientDetailsTbl()!=null){
						patFullName = util.getPatientFullName(epForm.getPatientDetailsTbl());
					}%>
					document.getElementById("patName").innerHTML		=	'<%=patFullName%>';
		<%			if(epForm.getPatientDetailsTbl().getDob() != null) {
						String str1 = util.convertDatetoAge(sdf.format(epForm.getPatientDetailsTbl().getDob()));
						String[] splited = str1.split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
							age1	=	splited[0]+" "+splited[1];
						}else {
							age1	=	"0 Yrs";
						}	%>
						document.getElementById("years").innerHTML		=	'<%=age1%>';
		<%			}
					if(epForm.getEmpDetailsTblAdmitingDoctor() != null) { 
						String admtngDocName = "";
						if(epForm.getEmpDetailsTblAdmitingDoctor()!=null ){
							admtngDocName = util.getDoctorFullName(epForm.getEmpDetailsTblAdmitingDoctor());
						}%>
						document.getElementById("admittingDoctor").innerHTML		=	'<%=admtngDocName%>';
		<%			}
					if(epForm.getGeneratedTime()!= null) { %>
						document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfv1.format(epForm.getGeneratedTime())%>';
						document.getElementById("admDate").innerHTML				=	'<%=sdfv.format(epForm.getGeneratedTime())%>';
		<%			}	%>
					document.getElementById("gender").innerHTML			=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
		<%			if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")){%>
						document.getElementById("femalePatientForBBRow1").style.display="table-row";
						document.getElementById("femalePatientForBBRow2").style.display="table-row";
		<%			}
					if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
						document.getElementById("bloodGroupLbl").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
						bloodGroupValue=document.getElementById("bloodGroupLbl").innerHTML;
						//alert(bloodGroupValue);
						document.getElementById("bloodGroup").value		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
					<%}if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null && epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId()!= null ){%>
						matrixId=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId()%>';
						//alert(matrixId);
		<%			}if(epForm.getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(epForm.getPatientDetailsTbl().getPhotoIdCard());%>
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
		<%			}else{
						if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							//photoCard.setAttribute("src", "images/femaleImage.jpeg");
		<%				} else {%>
							//photoCard.setAttribute("src", "images/maleImage.jpeg");
		<%				}
					}
				}	%>
				document.getElementById("visit").innerHTML				=	'<%=epForm.getEpisodeId()%>';
				document.getElementById("episodeId").value				=	'<%=epForm.getEpisodeId()%>';
				document.getElementById("episodeType").value			=	'<%=epForm.getEpisodeType()%>';
				var epType=document.getElementById("episodeType").value;
			<%	if(epForm!=null && epForm.getEpisodeType()!=null){%>
					if(epType=='ipd' || epType=='emg' || epType=='dac' ){
						document.getElementById("bedNameView").innerHTML			=	'<%=epForm.getBedName()%>';
						document.getElementById("nursingStationView").innerHTML		=	'<%=epForm.getNursingStationName()%>';
					<%	if(epForm.getFinanceDischargeDate()!= null) {%>
							document.getElementById("dischargeDate").innerHTML	=	'<%=sdfv1.format(epForm.getFinanceDischargeDate())%>';
					<%	}if(epForm.getMedDischargeDate()!= null) { %>
							document.getElementById("medDischargeDate").innerHTML	=	'<%=sdfv1.format(epForm.getMedDischargeDate())%>';
					<%	}	%>
					}
			<%	}
				if(epForm.getEmpDetailsTbl()!=null){
					String doctorName = "";
					if(epForm.getEmpDetailsTbl()!=null){
						doctorName = util.getDoctorFullName(epForm.getEmpDetailsTbl());
					}%>
					document.getElementById("doctor").innerHTML				=	'<%=doctorName%>';
		<%		}if(epForm.getMasterDepartmentTbl()!=null){%>
					document.getElementById("speciality").innerHTML			=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';		
		<%		}%>
				
		<%	}
			if(request.getAttribute("episodeServBean") != null) {
				epSerForm = (EpisodeServiceRenderedTbl) request.getAttribute("episodeServBean");%>
				document.getElementById("serviceRenderedId").value = '<%=epSerForm.getServiceRenderedId()%>';
				//alert(document.getElementById("serviceRenderedId").value );
		<%		if(epSerForm.getServiceAlias()!= null) {%>
					document.getElementById("patBloodComponent").value = '<%=epSerForm.getServiceAlias()%>';
					//alert(document.getElementById("patBloodComponent").value);
		<%		}if(epSerForm.getMsMatServiceHeaderSpTbl()!= null) {%>
					document.getElementById("patBloodComponentId").value = '<%=epSerForm.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
					//alert(document.getElementById("patBloodComponentId").value);
		<%		}if(epSerForm.getQuantity()!= null) {%>
					document.getElementById("patReqUnit").value = '<%=epSerForm.getQuantity()%>';
		<%		}if(epSerForm.getQuantity()!= null) {%>
					document.getElementById("patPendingUnit").value = '<%=epSerForm.getQuantity()-epSerForm.getConfirmedQty()%>';
		<%		}if(epSerForm.getIndication()!= null) {%>
					document.getElementById("indication").value = '<%=epSerForm.getIndication()%>';
					if(document.getElementById("indication").value!="therapeutic"){
						document.getElementById('indicationRow').style.display='table-row';
					}else{
						document.getElementById('indicationRow').style.display='none';
					}
		<%		}if(epSerForm.getPreviousTransfusion()!= null) {%>
					$("#previousTranfusion option[value='<%=epSerForm.getPreviousTransfusion()%>']").attr("selected",true);
					$("#previousTranfusion option[value!='<%=epSerForm.getPreviousTransfusion()%>']").attr("disabled","disabled");
		<%		}
				if(epSerForm.getTransfusionReaction()!= null) {%>
					$("#tranfusionReaction option[value='<%=epSerForm.getTransfusionReaction()%>']").attr("selected",true);
					$("#tranfusionReaction option[value!='<%=epSerForm.getTransfusionReaction()%>']").attr("disabled","disabled");
		<%		}if(epSerForm.getPregnant()!= null) {%>
					$("#pregnant option[value='<%=epSerForm.getPregnant()%>']").attr("selected",true);
					$("#pregnant option[value!='<%=epSerForm.getPregnant()%>']").attr("disabled","disabled");
		<%		}
				if(epSerForm.getMiscarriage()!= null) {%>
					$("#miscarriage option[value='<%=epSerForm.getMiscarriage()%>']").attr("selected",true);
					$("#miscarriage option[value!='<%=epSerForm.getMiscarriage()%>']").attr("disabled","disabled");
		<%		}if(epSerForm.getStillBirth()!= null) {%>
					$("#stillbirth option[value='<%=epSerForm.getStillBirth()%>']").attr("selected",true);
					$("#stillbirth option[value!='<%=epSerForm.getStillBirth()%>']").attr("disabled","disabled");
		<%		}
				if(epSerForm.getErythroblastosis()!= null) {%>
					$("#erythroblastosis option[value='<%=epSerForm.getErythroblastosis()%>']").attr("selected",true);
					$("#erythroblastosis option[value!='<%=epSerForm.getErythroblastosis()%>']").attr("disabled","disabled");
		<%		}
			}if(request.getAttribute("status") != null) {
					String status1 	=	(String) request.getAttribute("status");   	%>
					$('<div></div>').appendTo('body').html('<div><h5><%=status1%></h5></div>').dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							Ok: function () {
								$(this).dialog("close");
								window.opener.bbwlTable.fnDraw();
								window.opener.bbwlTablee.fnDraw();
								window.close();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							window.opener.bbwlTable.fnDraw();
							window.opener.bbwlTablee.fnDraw();
							window.close();
						}
					});
		<%		}%>	
		getDiagnosisForPP();//For Diagnosis
	});
	
	var patientIdValue ='<%=epForm.getPatientDetailsTbl().getPatientId()%>';
		var gender1='<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
		
			var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg', true);
			     request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{  
			            document.getElementById('pic').style.display='block';
						document.getElementById('pic').innerHTML ='<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg" alt="Photo" height="75" width="80">';
				 } else {
					if(gender1=='Female'){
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
	
	function set(target) {
		document.crossMatchForm.dispatch.value	=	target;	
	}
	function getDiagnosisForPP(){
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getDiagnosisForPP&episodeId="+document.getElementById("episodeId").value+"&episodeType="+document.getElementById("episodeType").value,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					var diagDesc = '';
					var desc = '';
					$.each(data.Messages, function(i,data){
						if(data.diagType=='Final'){
							diagDesc = data.icdId+"-"+data.diagDesc;
							if(desc==''){
								desc = diagDesc;
							}else{
								desc = desc+"\r\n"+diagDesc;
							}
						}
					});
					$('#diagnosis').val(desc);
				}
			}
		});
	}
	var rowValue=0;
	/*$('#add').live('click', function (event) {
		var bloodGrpId = $('#bloodGroupId').val();
		var reqComponent = $('#patReqUnit').val();
		var tableLength = document.getElementById('crossMatchTblLength').value;
		if(bloodGrpId == 0 || bloodGrpId==""|| bloodGrpId=="null"){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'Cross Match', 
				message:  'Please Select Blood Group', 
				timeout:   2000 
			});
			return false;
		}
		if((parseInt(tableLength)+1)>reqComponent){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'Cross Match', 
				message:  'Cannot Order more than ordered Quantity.', 
				timeout:   3000 
			});
			return false;
		}
		addRowToCrossMatchTbl();
	});*/
	function dynamicCal(iteration) {
		/*$('#crossMarchDate'+iteration).datepicker({
			minDate: new Date,
			dateFormat: 'dd/mm/yy',
		});*/
		//$('#crossMarchTime'+iteration).timepicker();
	}
	function deleteRecordFromCrossMatchTable(index) {
		$('<div></div>').appendTo('body').html('<div><h6><br> Do you want to Delete?</h6></div>').dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
					},
					Yes: function () {
						var length  	= 	document.getElementById('crossMatchTblLength').value;
					//	alert("length:"+length);
						document.getElementById("crossMatchTbl").deleteRow(index);
						for(var i=parseInt(index)+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('crossMatchId'+i).id			=	'crossMatchId' + j;
								document.getElementById('crossMatchId'+j).name			=	'crossMatchId' + j;
								document.getElementById('unitNumber'+i).id				=	'unitNumber'+ j;
								document.getElementById('unitNumber'+j).name			=	'unitNumber'+ j;
								document.getElementById('bloodGrpId'+i).id				=	'bloodGrpId' + j;
								document.getElementById('bloodGrpId'+j).name			=	'bloodGrpId' + j;
								document.getElementById('bloodComponent' + i).id 		=	'bloodComponent' + j;
								document.getElementById('bloodComponent' + j).name 		=	'bloodComponent' + j;
								document.getElementById('crossMatchResult' + i).id 		=	'crossMatchResult' + j;
								document.getElementById('crossMatchResult' + j).name	=	'crossMatchResult' + j;
								document.getElementById('crossMatchedBy' + i).id		=	'crossMatchedBy' + j;
								document.getElementById('crossMatchedBy' + j).name		=	'crossMatchedBy' + j;
								document.getElementById('crossMatchedById' + i).id		=	'crossMatchedById' + j;
								document.getElementById('crossMatchedById' + j).name	=	'crossMatchedById' + j;
								document.getElementById('crossMarchDate' + i).id		=	'crossMarchDate' + j;
								document.getElementById('crossMarchDate' + j).name		=	'crossMarchDate' + j;
								document.getElementById('crossMarchTime' + i).id		=	'crossMarchTime' + j;
								document.getElementById('crossMarchTime' + j).name		=	'crossMarchTime' + j;
								document.getElementById('cmSno' + i).id					=	'cmSno' + j;
								document.getElementById('cmSno' + j).name				=	'cmSno' + j;
								document.getElementById('cmSno' + j).innerHTML 			=	j;
								document.getElementById(i).id							=	j;
								document.getElementById(j).name		=	'crossMatchDel' + j;
								document.getElementById(j).onclick	=	function(event){
									deleteRecordFromCrossMatchTable(event.target.id)};
							}(i));
								
						}
						document.getElementById('crossMatchTblLength').value			=	length-1;
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('crossMatchTblLength').value != 0){
						document.getElementById(index).onclick			=	function(event){
							deleteRecordFromCrossMatchTable(event.target.id)};
					}
				}
			});
	}
	$('#save').live('click', function (event) {
		var length = document.getElementById('crossMatchTblLength').value;
		if(length == 0 || length==""|| length=="null"){
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Cross Match', 
				message:  'Please Add atleast one Component', 
				timeout:   3000 
			});	
		}else{
			var flag = $("#crossMatchForm").validationEngine('validate');								
			if(flag){
				var jqxhr = $.post("bloodBankCrossMatchAction.do?dispatch=saveCrossMatch",$("#crossMatchForm" ).serialize(),{type: "data",success: function (data){} })
				.done(function(responseText) { 
					$('<div></div>').appendTo('body').html('<div><h5>'+responseText+'</h5></div>').dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						Ok: function () {
							$(this).dialog("close");
							window.opener.bbwlTable.fnDraw();
							window.opener.bbwlTablee.fnDraw();
							window.close();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						window.opener.bbwlTable.fnDraw();
						window.opener.bbwlTablee.fnDraw();
						window.close();
					}
				});	
					$('#crossMatchTbl').empty();
					$("#crossMatchTblLength").val("");
					$('#crossMatchForm')[0].reset();
				})
			}
		}
		
	});	
	
	$('#issue').live('click', function (event) {
		var length = document.getElementById('checkTblLength').value;
		var flagVenky=false;
		/* if(length == 0 || length==""|| length=="null"){
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Issue', 
				message:  'Please Check atleast one Row', 
				timeout:   3000 
			});	
		} */
		if(length != 0 || length!=""|| length!="null"){
		//alert("Venky checkUnits");
		var len	=	document.getElementById('checkTblLength').value;
		var quant = 0;
		var checkVal	=	0;
		
		var reqComponent=document.getElementById('patPendingUnit').value;
		//alert(reqComponent);
		for(var i=1;i<=parseInt(len);i++){
			if(document.getElementById("issueCheck"+i).checked==true){
				 quant	=	quant + parseInt(document.getElementById("quantity"+i).value);
				 checkVal	=	checkVal+1;
			}
		}
		if(checkVal==0){
			//alert("venky22");
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Issue', 
				message:  'Please Check atleast one Row', 
				timeout:   3000 
			});	
		}
		else if(quant>reqComponent){
			//alert("venky55");
			jQuery.blockUI( { 
					theme:     true, 
					title:    'Issue Blood', 
					message:  'Required Quantity should be less than Total Selected Quantity ', 
					timeout:   2000 
				});
				document.getElementById("reqdQuant"+i).value="";
				return false;
		}
		else{
			flagVenky=true;
		}
		}
		if(flagVenky){
			//alert("Venky issue");
			var flag = $("#crossMatchForm").validationEngine('validate');								
			if(flag){
				var jqxhr = $.post("bloodBankCrossMatchAction.do?dispatch=issueDirect",$("#crossMatchForm" ).serialize(),{type: "data",success: function (data){} })
				.done(function(responseText) { 
					$('<div></div>').appendTo('body').html('<div><h5>'+responseText+'</h5></div>').dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						Ok: function () {
							$(this).dialog("close");
							window.opener.bbwlTable.fnDraw();
							window.opener.bbwlTablee.fnDraw();
							window.close();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						window.opener.bbwlTable.fnDraw();
						window.opener.bbwlTablee.fnDraw();
						window.close();
					}
				});	
					$('#checkTbl').empty();
					$("#checkTblLength").val("");
					$('#crossMatchForm')[0].reset();
				})
			}
		}
		
	});
	$('#check').live('click', function (event) {
		if(document.getElementById("checkTblLength").value>0){
			var len	=	document.getElementById("checkTblLength").value;
			for(var i=1;parseInt(i)<=parseInt(len);i++){
				document.getElementById("checkTbl").deleteRow(1);
			}
			document.getElementById("checkTblLength").value=0;
		}
		if(document.getElementById('bloodGroupIds').value == ""){
			//alert("bloodGroupIds");
			jQuery.blockUI({ 
				theme:     true, 
				title:    'Cross Match', 
				message:  'Please Select Blood Group', 
				timeout:   2000 
			});
			return false;
		}else{
			 var formdata = $('#crossMatchForm').serialize();
			$.ajax({
					type: "POST",
					url: "bloodBankCrossMatchAction.do?dispatch=checkAvailable&patBloodComponentId="+document.getElementById("patBloodComponent").value,
					dataType:"json",
					data:formdata,
					success: function(data){
						if(data.Messages.length){
							//document.getElementById('displayReturnBtn').style.display='table-row';
							document.getElementById("checkTblLength").value=0;
							$.each(data.Messages, function(i,data){
									addRowToCheckTable(data);
								
							});
						}else{
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Cross Match', 
								message:  'Stock Is Not Available', 
								timeout:   2000 
							});
						}
					}
				});
		}
	});
	
	function addRowToCheckTable(data) {
		var mlastRow=document.getElementById('checkTbl').rows.length-1;
		var tbl = document.getElementById('checkTbl');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
		$(row).addClass('hder'); 
		
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Check');
			cell0.appendChild(textNode);
			
			var cell1 = row.insertCell(1);
			var textNode = document.createTextNode('Unit No');
			cell1.appendChild(textNode);
			cell1.readOnly=true;
			
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode('Blood Group');
			cell2.appendChild(textNode);
			
			var cell3 = row.insertCell(3);
			var textNode = document.createTextNode('Collection StartDate');
			cell3.appendChild(textNode);
			
			var cell4 = row.insertCell(4);
			var textNode = document.createTextNode('Expiry Date');
			cell4.appendChild(textNode);
			
			//batch no
			var cell14 = row.insertCell(5);
			var textNode = document.createTextNode('Lot Batch No');
			cell14.appendChild(textNode);
			
			
			var cell5 = row.insertCell(6);
			var textNode = document.createTextNode('Quantity');
			cell5.appendChild(textNode);
			
			var cell6 = row.insertCell(7);
			var textNode = document.createTextNode('Volume');
			cell6.appendChild(textNode);
			//added by venky
			var cell7 = row.insertCell(8);
			var textNode = document.createTextNode('Blood Component');
			cell7.appendChild(textNode);
			
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('checkTblLength').value=iteration;
		//alert(document.getElementById('checkTblLength').value);
		if(mlastRow>=0){
			// if there's no header row in the table, then iteration = lastRow + 1 
			// create a new cell  --0 or Index
			var cell0 = row.insertCell(0);
			var el2=document.createElement("input");
			el2.type = 'checkbox';
			el2.id="issueCheck"+iteration;
			el2.name="issueCheck"+iteration;
			el2.checked =false;
			//el2.onblur = function(){checkQty(iteration)};
			
			//hidden
			var el2h=document.createElement("input");
			el2h.type = 'hidden';
			el2h.id="componentSplitId"+iteration;
			el2h.name="componentSplitId"+iteration;
			el2h.value=data.componentSplitId;
			cell0.appendChild(el2h);
			cell0.appendChild(el2);
			
			var cell1 = row.insertCell(1);
			var textNode = document.createTextNode(data.unitNo);
			cell1.appendChild(textNode);
			
			
			//hidden
			var el1h = document.createElement('input');
			el1h.type="hidden";
			el1h.id="unitNo"+ iteration;
			el1h.name="unitNo"+ iteration;
			el1h.value=data.unitNo;
			cell1.appendChild(el1h);
			
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode(data.bloodGroup);
			cell2.appendChild(textNode);
			cell2.readOnly=true;
			//hidden
			var el2h = document.createElement('input');
			el2h.type="hidden";
			el2h.id="bloodGroup"+ iteration;
			el2h.name="bloodGroup"+ iteration;
			el2h.value=data.bloodGroup;
			
			//hidden
			var el22h = document.createElement('input');
			el22h.type="hidden";
			el22h.id="bloodGroupId"+ iteration;
			el22h.name="bloodGroupId"+ iteration;
			el22h.value=data.bloodGroupId;
			cell2.appendChild(el2h);
			cell2.appendChild(el22h);
			
			var cell3 = row.insertCell(3);
			var textNode = document.createTextNode(data.collectionStartDate);
			cell3.appendChild(textNode);
			
			//hidden
			var el3h = document.createElement('input');
			el3h.type="hidden";
			el3h.id="collectionStartDate"+ iteration;
			el3h.name="collectionStartDate"+ iteration;
			el3h.value=data.collectionStartDate;
			cell3.appendChild(el3h);
			
			var cell4 = row.insertCell(4);
			var textNode = document.createTextNode(data.expDate);
			cell4.appendChild(textNode);
			
			//hidden
			var el4h = document.createElement('input');
			el4h.type="hidden";
			el4h.id="expDate"+ iteration;
			el4h.name="expDate"+ iteration;
			el4h.value=data.expDate;
			cell4.appendChild(el4h);
			
			//batch No
			
			var cel1l4 = row.insertCell(5);
			var textNode = document.createTextNode(data.lotBatchNo);
			cel1l4.appendChild(textNode);
			
			//hidden
			var el14h = document.createElement('input');
			el14h.type="hidden";
			el14h.id="lotBatchNo"+ iteration;
			el14h.name="lotBatchNo"+ iteration;
			el14h.value=data.lotBatchNo;
			cel1l4.appendChild(el14h);
			
			
			
			var cell5 = row.insertCell(6);
			var textNode = document.createTextNode(data.quantity);
			cell5.appendChild(textNode);
			
			//hidden
			var el5h = document.createElement('input');
			el5h.type="hidden";
			el5h.id="quantity"+ iteration;
			el5h.name="quantity"+ iteration;
			el5h.value=data.quantity;
			cell5.appendChild(el5h);
			var el5hh = document.createElement('input');
			el5hh.type = 'hidden';
			el5hh.name = 'issuedById' + iteration;
			el5hh.id = 'issuedById' + iteration;
			el5hh.value = document.getElementById('loginUserId').value;
			cell5.appendChild(el5hh);
			
			var cell6 = row.insertCell(7);
			var textNode = document.createTextNode(data.volume);
			cell6.appendChild(textNode);
			//added by venky
			var cell7 = row.insertCell(8);
			var textNode = document.createTextNode(data.bloodComponent);
			cell7.appendChild(textNode);
			
			//hidden
			var el6h = document.createElement('input');
			el6h.type="hidden";
			el6h.id="volume"+ iteration;
			el6h.name="volume"+ iteration;
			el6h.value=data.volume;
			cell6.appendChild(el6h);
			
		}
	}
	var rowValue=0;
	$('#crossCheck').live('click', function (event) {
		if(document.getElementById("crossMatchTblLength").value>0){
			var len	=	document.getElementById("crossMatchTblLength").value;
			for(var i=1;parseInt(i)<=parseInt(len);i++){
				document.getElementById("crossMatchTbl").deleteRow(1);
			}
			document.getElementById("crossMatchTblLength").value=0;
		}
		var len	=	document.getElementById('checkTblLength').value;
		var quant = 0;
		var checkVal	=	0;
		var reqComponent = $('#patPendingUnit').val();
		let arr=[];
		//alert(reqComponent);
		for(var i=1;i<=parseInt(len);i++){
			if(document.getElementById("issueCheck"+i).checked==true){
				 quant	=	quant + parseInt(document.getElementById("quantity"+i).value);
				 checkVal	=	i;
				 arr.push(i);
			}
		}
		
		
		
		if(quant>reqComponent){
			//alert("venky");
			jQuery.blockUI( { 
					theme:     true, 
					title:    'Issue Blood', 
					message:  'Required Quantity should be less than Total Selected Quantity ', 
					timeout:   2000 
				});
				document.getElementById("reqdQuant"+i).value="";
				return false;
		}else{
			for(var i=0;i<parseInt(arr.length);i++){
				//addRowToCrossMatchTbl();
				var mlastRow=document.getElementById('crossMatchTbl').rows.length-1;
				var tbl = document.getElementById('crossMatchTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder');
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No.');
					cell0.appendChild(textNode);
					
					var cell2 = row.insertCell(1);
					var sp2 = document.createElement("span");
					sp2.className="mandatory";
					var sptxt2 = document.createTextNode("*");
					sp2.appendChild(sptxt2);
					var textNode = document.createTextNode('Unit No.');
					cell2.className	=	"hder";
					cell2.appendChild(textNode);
					cell2.appendChild(sp2);
				  
					var cell3 = row.insertCell(2);
					var sp3 = document.createElement("span");
					sp3.className="mandatory";
					var sptxt3 = document.createTextNode("*");
					sp3.appendChild(sptxt3);
					var textNode = document.createTextNode('ABO/RH');
					cell3.className	=	"hder";
					cell3.appendChild(textNode);
					cell3.appendChild(sp3);
				  
					var cell4 = row.insertCell(3);
					var sp4 = document.createElement("span");
					sp4.className="mandatory";
					var sptxt4 = document.createTextNode("*");
					sp4.appendChild(sptxt4);
					var textNode = document.createTextNode('Component');
					cell4.className	=	"hder";
					cell4.appendChild(textNode);
					cell4.appendChild(sp4);
				  
					var cell5 = row.insertCell(4);
					var sp5 = document.createElement("span");
					sp5.className="mandatory";
					var sptxt5 = document.createTextNode("*");
					sp5.appendChild(sptxt5);
					var textNode = document.createTextNode('Compatible');
					cell5.className	=	"hder";
					cell5.appendChild(textNode);
					cell5.appendChild(sp5);
				  
					var cell6 = row.insertCell(5);
					var sp6 = document.createElement("span");
					sp6.className="mandatory";
					var sptxt6 = document.createTextNode("*");
					sp6.appendChild(sptxt6);
					var textNode = document.createTextNode('Cross Matched By');
					cell6.className	=	"hder";
					cell6.appendChild(textNode);
					cell6.appendChild(sp6);
				  
					var cell7 = row.insertCell(6);
					var sp7 = document.createElement("span");
					sp7.className="mandatory";
					var sptxt7 = document.createTextNode("*");
					sp7.appendChild(sptxt7);
					var textNode = document.createTextNode('Cross Matched Date');
					cell7.className	=	"hder";
					cell7.appendChild(textNode);
					cell7.appendChild(sp7);
					
					var cell8 = row.insertCell(7);
					var sp8 = document.createElement("span");
					sp8.className="mandatory";
					var sptxt8 = document.createTextNode("*");
					sp8.appendChild(sptxt8);
					var textNode = document.createTextNode('Cross Matched Time');
					cell8.className	=	"hder";
					cell8.appendChild(textNode);
					cell8.appendChild(sp8);
					
					var cell9 = row.insertCell(8);
					var textNode = document.createTextNode('Delete');
					cell9.appendChild(textNode);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('crossMatchTblLength').value=iteration;
				if(mlastRow>=0) {
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell0 = row.insertCell(0);
					var el0=document.createElement("div");
					el0.id="cmSno"+iteration;
					el0.name="cmSno"+iteration;
					var textNode = document.createTextNode(iteration);
					el0.appendChild(textNode);
					var el0h = document.createElement('input');
					el0h.type = 'hidden';
					el0h.name = 'crossMatchId' + iteration;
					el0h.id = 'crossMatchId' + iteration;
					cell0.appendChild(el0);
					cell0.appendChild(el0h);
					
					// create a new cell  --2
					var cell2 = row.insertCell(1);
					var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'unitNumber' + iteration;
					el2.id = 'unitNumber' + iteration;
					el2.setAttribute("value",document.getElementById('unitNo'+arr[i]).value);
					//el2.setAttribute(document.getElementById('unitNo'+i).readOnly,true);
					el2.setAttribute("readOnly",true);
					
					/* var cell2 = row.insertCell(1);
					var unitNo = document.getElementById('unitNo'+i).value;
					var el2 = document.createTextNode(unitNo);
					var el4h = document.createElement('input');
					el4h.type = 'hidden';
					el4h.name = 'bloodGroup'+iteration;
					el4h.id = 'bloodGroup'+iteration;
					cell2.appendChild(el2);
					cell2.appendChild(el4h); */
					
					//hidden
					var el2h = document.createElement('input');
					el2h.type = 'hidden';
					el2h.name = 'componentSplitId'+iteration;
					el2h.id = 'componentSplitId'+iteration;
					el2h.setAttribute("value",document.getElementById('componentSplitId'+arr[i]).value);					
					cell2.appendChild(el2); 
					cell2.appendChild(el2h); 
					
					// create a new cell   --3
					/*var obj 		= 	document.getElementById('bloodGroupId');
					for(var i=0;i< obj.options.length;i++) {
						if(obj.options[i].selected) {
							var bloodGroupId 	= 	obj.options[i].text;
						}
					}*/
					
					
					
					// create a new cell   --3
					var cell3 = row.insertCell(2);
					var el3 = document.createElement('input');
					el3.type = 'text';
					el3.name = 'bloodGroup' + iteration;
					el3.id = 'bloodGroup' + iteration;
					el3.setAttribute("value",document.getElementById('bloodGroup'+arr[i]).value);
					el3.setAttribute("readOnly",true);
					
					/* var cell3 = row.insertCell(2);
					var bgGroup = document.getElementById('bloodGroup'+i).value;
					var el3 = document.createTextNode(bgGroup);
					var el4h = document.createElement('input');
					el4h.type = 'hidden';
					el4h.name = 'bloodGroup'+iteration;
					el4h.id = 'bloodGroup'+iteration;
					cell3.appendChild(el3);
					cell3.appendChild(el4h); */
					//hidden
					var el3h = document.createElement('input');
					el3h.type = 'hidden';
					el3h.name = 'bloodGrpId' + iteration;
					el3h.id = 'bloodGrpId' + iteration;
					el3h.setAttribute("value",document.getElementById('bloodGroupId'+arr[i]).value);
					cell3.appendChild(el3); 
					cell3.appendChild(el3h); 
					
					// create a new cell   --4
					var cell4 = row.insertCell(3);
					var patBloodCmpnt = document.getElementById('patBloodComponent').value;
					var el4 = document.createTextNode(patBloodCmpnt);
					var el4h = document.createElement('input');
					el4h.type = 'hidden';
					el4h.name = 'bloodComponent'+iteration;
					el4h.id = 'bloodComponent'+iteration;
					cell4.appendChild(el4);
					cell4.appendChild(el4h);
					
					
					// create a new cell   --5
					var cell5 = row.insertCell(4);
					var el5=document.createElement('SELECT');
					el5.name = 'crossMatchResult' + iteration;
					el5.id = 'crossMatchResult' + iteration;
					var objOption = document.createElement('option') ;  
					objOption.text="Select"; 
					objOption.value="";
					el5.options.add(objOption)
					var objOption1 = document.createElement('option') ;  
					objOption1.text="Compatible"; 
					objOption1.value="compatible";
					el5.options.add(objOption1); 
					var objOption2 = document.createElement('option') ;  
					objOption2.text="In - Compatible"; 
					objOption2.value="inCompatible";
					el5.options.add(objOption2) 
					var objOption3 = document.createElement('option') ;  
					objOption3.text="Least Compatible"; 
					objOption3.value="leastCompatible";
					el5.options.add(objOption3) 
					el5.setAttribute('class','validate[required]');
					cell5.appendChild(el5); 
					
					// create a new cell   --6
					var cell6 = row.insertCell(5);
					var el6 = document.createElement('input');
					el6.type = 'text';
					el6.name = 'crossMatchedBy' + iteration;
					el6.id = 'crossMatchedBy' + iteration;
					el6.setAttribute("value",document.getElementById('loginUserName').value);
					el6.setAttribute('class','validate[required]');
					el6.readOnly = true;
					cell6.appendChild(el6);
					var el6h = document.createElement('input');
					el6h.type = 'hidden';
					el6h.name = 'crossMatchedById' + iteration;
					el6h.id = 'crossMatchedById' + iteration;
					el6h.value = document.getElementById('loginUserId').value;
					cell6.appendChild(el6h);
					
					// create a new cell   --7
					var cell7 = row.insertCell(6);
					var el7 = document.createElement('input');
					el7.type = 'text';
					el7.name = 'crossMarchDate' + iteration;
					el7.id = 'crossMarchDate' + iteration;
					el7.setAttribute("value",document.getElementById('currentDate').value);
					el7.setAttribute('class','validate[required]');
					el7.readOnly = true;
					cell7.appendChild(el7);
					
					// create a new cell  --8
					var cell8 = row.insertCell(7);
					var el8 = document.createElement('input');
					el8.type = 'text';
					el8.name = 'crossMarchTime' + iteration;
					el8.id = 'crossMarchTime' + iteration;
					el8.setAttribute("value",document.getElementById('currentTime').value);
					el8.setAttribute('class','validate[required]');
					el8.readOnly = true;
					cell8.appendChild(el8);
					
					//create new cell for delete
					var cell9 = row.insertCell(8);
					var el10 = document.createElement('img');
					el10.name = 'crossMatchDel' + iteration;
					el10.id = iteration;
					el10.src="images/delete.png";
					el10.onclick = function(event){
						deleteRecordFromCrossMatchTable(event.target.id)
					};
					cell9.appendChild(el10);
					$("select[name='bloodGroupId'] option[value='']").attr("selected", true);
					dynamicCal(iteration);	
					$("#crossMatchForm").validationEngine();
					//document.getElementById('crossMatchTblLength').value=iteration;
				}
				
			}
			return false;
		}
	});
	function hidePatient(val){
		if(val=='Yes'){
			document.getElementById("crossMatchTblLength").value=0;	
			document.getElementById("crossMatchTbl").style			=	"table-row";			
			document.getElementById("issueRow").style				=	"display:none";	
			document.getElementById("crossCheck").style				=	"table-row";
			document.getElementById("crossMatchRow").style			=	"table-row";						
		}else{
			document.getElementById("crossMatchTbl").style			=	"display:none";
			document.getElementById("crossMatchTblLength").value=0;
			document.getElementById("issueRow").style				=	"table-row";
			document.getElementById("crossCheck").style				=	"display:none";
			document.getElementById("crossMatchRow").style			=	"display:none";							
		}
	}
	
	//added by venky for check units
	
	function checkUnits(){
		//alert("Venky checkUnits");
		var len	=	document.getElementById('checkTblLength').value;
		var quant = 0;
		var checkVal	=	0;
		
		var reqComponent=document.getElementById('patPendingUnit').value;
		//alert(reqComponent);
		for(var i=1;i<=parseInt(len);i++){
			if(document.getElementById("issueCheck"+i).checked==true){
				 quant	=	quant + parseInt(document.getElementById("quantity"+i).value);
				 checkVal	=	checkVal+1;
			}
		}	
		if(quant>reqComponent){
			//alert("venky");
			jQuery.blockUI( { 
					theme:     true, 
					title:    'Issue Blood', 
					message:  'Required Quantity should be less than Total Selected Quantity ', 
					timeout:   2000 
				});
				document.getElementById("reqdQuant"+i).value="";
				return false;
		}
	}
	
	function closeWindow(){
		window.close();
	}
</script>
<body>
<div id="content">            
	<div id="wrapper1">
		<div style="" id="titletxt">
			<h3>Cross Match</h3>    
		</div>
		<form name="crossMatchForm"  id="crossMatchForm" method="post" action="bloodBankCrossMatchAction.do">
	<%	if(epForm!=null && epForm.getEpisodeType()!=null){
				if(epForm.getEpisodeType().equalsIgnoreCase("opd") || epForm.getEpisodeType().equalsIgnoreCase("hlck") || epForm.getEpisodeType().equalsIgnoreCase("proc")){%>
					<table width="100%">
						<tr>
							<td>
								<div id="patientBanner" class="patientBanner">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
										<tr>
											<td width="10%" align="left">Patient Name</td>
											<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
											<td width="10%" align="left">Patient ID</td>
											<td width="20%" align="left">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
											<td width="10%" align="left">Encounter ID</td>
											<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
											<td width="20%" rowspan="30" align="right"><div id="pic"><img id="photoCard" width="80" height="80"></div></td>
										</tr>
										<tr>
											<td align="left">Age</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
											<td align="left">Gender </td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
											<td align="left">Blood Group</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroupLbl" value=""></label></strong></td>
											<td align="left"></td>
										</tr>
										<tr>
											<td align="left">Speciality</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
											<td align="left">Consulting Doctor</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
											<td align="left">Visit Date</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
											<td align="left"></td>
										</tr>
										<tr>
											<td><label id="medDischargeDate" value="" style="display:none" ></label></td>
											<td><label id="admDate" value="" style="display:none" ></label><label id="admittingDoctor" value="" style="display:none"></td>
											<td><label id="dischargeDate" value="" style="display:none"></label></td>
											<td><label id="nursingStationView" value="" style="display:none"></label><label id="bedNameView" value="" style="display:none"></label></td>
											<td></td>
											<td></td>
											<td></td>
										</tr>
									</table>
								</div>
							<div id="patientbannerRight" class="patientbannerRight"></div>							<!--	<div id="patientbannerRight" class="patientbannerRight"></div> -->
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
											<td width="10%" align="left">Patient Name</td>
											<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
											<td width="10%" align="left">Patient ID</td>
											<td width="20%" align="left">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
											<td width="10%" align="left">Encounter ID</td>
											<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
											<td width="20%" rowspan="30" align="right"><div id="pic"><img id="photoCard" width="80" height="80"></div></td>
										</tr>
										<tr>
											<td align="left">Age</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
											<td align="left">Gender </td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
											<td align="left">Blood Group</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroupLbl" value=""></label></strong></td>
											<td align="left"></td>
										</tr>
										<tr>
											<td align="left">Speciality</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
											<td align="left">Attending Doctor</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
											<td align="left">Admitting Doctor</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="admittingDoctor" value=""></label></strong></td>
											<td align="left"></td>
										</tr>
										<tr>
											<td align="left">Date of Admission</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
											<td align="left">Discharge Date</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="dischargeDate" value=""></label></strong></td>
											<td align="left" width="11%">Nursing Station/Bed</td>
											<td align="left">:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong> / <strong><label id="bedNameView" value=""></label></strong></td>
											<td align="left"></td>
										</tr>
										<tr>
											<td><label id="medDischargeDate" value="" style="display:none" ></label></td>
											<td><label id="admDate" value="" style="display:none" ></label></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
										</tr>
									</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>							<!--	<div id="patientbannerRight" class="patientbannerRight"></div> -->
							</td>
						</tr>
					</table>
	<%			}
			}%>
			<table width="100%" border="0" style="display:table">
				<tr align="center">
					<td colspan="4" align="left"><fieldset class="step"><legend>Patient Details</legend></fieldset></td>
				</tr>
				<tr>
					<td align="right"><label>Blood component</label></td>
					<td align="left">
						<input  type="text" id="patBloodComponent" name="patBloodComponent" class="input_field_medium" readOnly />
						<input  type="hidden" id="patBloodComponentId" name="patBloodComponentId" class="input_field_medium" />
					</td>
					<td  align="right"><label>Unit Required</label></td>
					<td align="left"><input  type="text" id="patReqUnit" name="patReqUnit" class="input_field_medium" readOnly /></td>
				</tr>
				<tr>
					<td></td>
					<td></td>
					<td  align="right"><label>Pending Quantity</label></td>
					<td align="left"><input  type="text" id="patPendingUnit" name="patPendingUnit" class="input_field_medium" readOnly /></td>
				</tr>
				<tr>
					<td align="right"><label>Diagnosis</label></td>
					<td align="left"><textarea id="diagnosis" name="diagnosis" rows="3" cols="50" readOnly ></textarea></td>
					<td  align="right"><label>Indication</label></td>
					<td align="left"><input  type="text" id="indication" name="indication" style="text-transform:capitalize;" readOnly /></td>
				</tr>
				<tr id="indicationRow" >
					<td style="white-space: nowrap" align="right">Previous Tranfusion</td>
					<td align="left" ><select name="previousTranfusion" id="previousTranfusion" class=" input_field_mdropdown validate[optional]">
						<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
					</td>
					<td style="white-space: nowrap" align="right">Any Tranfusion Reaction</td>
					<td align="left" colSpan="5"><select name="tranfusionReaction" id="tranfusionReaction" class=" input_field_mdropdown validate[optional]">
						<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
					</td>
				</tr>
				<tr id="femalePatientForBBRow1" style="display:none">
					<td align="right">Pregnant</td>
					<td align="left"><select name="pregnant" id="pregnant" class=" input_field_mdropdown validate[required]">
						<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
					</td>
					<td align="right">H/O Miscarriage</td>
					<td align="left"><select name="miscarriage" id="miscarriage" class=" input_field_mdropdown validate[required]">
						<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
					</td>
				</tr>
				<tr id="femalePatientForBBRow2" style="display:none">
					<td align="right">Stillbirth</td>
					<td align="left"><select name="stillbirth" id="stillbirth" class=" input_field_mdropdown validate[required]">
						<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
					</td>
					<td align="right">Erythroblastosis</td>
					<td align="left"><select name="erythroblastosis" id="erythroblastosis" class=" input_field_mdropdown validate[required]">
						<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
					</td>
				</tr>
				<!--Cross Match Details-->
				<tr align="center">
					<td colspan="4" align="left"><fieldset class="step"><legend>Cross Match Detail</legend></fieldset></td>
				</tr>
				<tr>
					<td align="center" colspan="4">Available Blood Group Matrix
						<select name="bloodGroupIds" id="bloodGroupIds" multiple="multiple" class="input_field_mdropdown">
							<option  value="">Select</option>
								<% try{
									String matrixId="";			
									String componentName="";
									ArrayList listOfIds=null;
										//Hashtable ht=  (Hashtable)application.getAttribute("bloodGroupList");
										//Hashtable ht1=new Hashtable();
										//ArrayList listOfIds =(ArrayList)ht.get("Ids");
										if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null && epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId()!= null ){
						                  matrixId=	epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId().toString();
						                      }
										if(epSerForm.getServiceAlias()!= null) {
											componentName=epSerForm.getServiceAlias();
											}
											System.out.println(componentName);
										if(componentName.toLowerCase().contains(("RDP").toLowerCase()) || componentName.toLowerCase().contains(("PPWOS").toLowerCase()) || componentName.toLowerCase().contains(("CRY").toLowerCase()) ){
                                                                                        
                                              Hashtable ht=  (Hashtable)application.getAttribute("bloodGroupList");
                                              listOfIds =(ArrayList)ht.get("Ids");
                                             Integer id=0;
                                              String desc="";
                                              String desc1="";
                                               for(int i=0;i<listOfIds.size();i++){
                                               id = Integer.parseInt(listOfIds.get(i).toString());
                                                desc = ht.get(id).toString();
                                                if(!desc.equals("unknown")){
                                                desc1=desc;
                                                 }
                                                                                                                
                                               %>
                                            <option value="<%=id%>" > <%=desc1%></option>
                                            <% }
                                                                        
                                             }
									
																			
										else if(componentName.toLowerCase().contains(("FFP").toLowerCase())){
											Hashtable ht=util.getAvailableMatrix(matrixId,componentName);
												String str1 =(String)ht.get("Ids");
												System.out.println("========str1========="+str1);
												String id="";
												String desc="";
												String desc1="";
													id = str1;
													desc =ht.get(id).toString();
														if(!desc.equals("unknown")){
                                                                 desc1=desc;
                                                            }%>
												   <option value="<%=id%>" > <%=desc1%></option>
									<%	}
										else
										{
										Hashtable ht=util.getAvailableMatrix(matrixId,componentName);
										System.out.println("========ht=========="+ht);
										listOfIds =(ArrayList)ht.get("Ids");
										System.out.println("========listOfIds=========="+listOfIds);
										String id="";
										String desc="";
										String desc1="";
										for(int i=0;i<listOfIds.size();i++){
											id = listOfIds.get(i).toString();
											desc = ht.get(id).toString();
												if(!desc.equals("unknown")){
                                                      desc1=desc;
                                                 }%>
											<option value="<%=id%>" > <%=desc1%></option>
							<%     		}
										}
									}catch(Exception ex){ex.printStackTrace();} %>
						</select>
						<!--<input type="button"  name="add" id="add" value="Add" />-->
						<input type="button"  name="check" id="check" value="Check For Stock" />
					</td>
				</tr>
				<tr>
					<td width="100%" colspan="2">
						<table id="checkTbl" width="100%">							
						</table>
						<input name="checkTblLength" id="checkTblLength" type="hidden" value="0" />
					</td>
				</tr>
				<tr align="center">
					<td align="center" colspan="4">Do you Want To CrossMatch? 
							<input name="condition" type="radio" id="yes" value="Yes" onchange="hidePatient(this.value)"/>Yes						
							<input name="condition" type="radio" id="no" value="No" onchange="hidePatient(this.value)" checked="true"/>No					
					</td>
				</tr>
				<tr align="right" id="crossCheck" style="display:none">
					<td ></td><td></td><td></td>
					<td><input type="button"  name="crossCheck" id="crossCheck" value="CrossCheck"/></td>
				</tr>
				
			</table>
			<table  id="crossMatchTbl" border="0" width="100%"></table>
			<input type="hidden" name="crossMatchTblLength" id="crossMatchTblLength" />
			<table width="100%">
				<tr align="right" id="crossMatchRow" style="display:none">
					<td ><input type="button"  name="save" id="save" value="CrossMatch" onClick="checkTableLength()"/></td>
				</tr>
				<tr align="right" id="issueRow">
					<td ><input type="button"  name="issue" id="issue" value="Issue" onClick="checkTableLength()"/></td>
				</tr>
				<!--<tr align="right" id="saveRow">
					<td ><input type="button"  name="save" id="save" value="Issue" onClick="checkTableLength()"/></td>
				</tr>-->				
				<tr align="right" id="updateRow" style="display:none">
					<td ><input type="button"  name="save" id="save" value="Update" /></td>
				</tr>
				<tr align="right" id="closeRow" style="display:none">
					<td ><input type="button"  name="close" id="close" value="Close" onclick="closeWindow()" /></td>
				</tr>
			</table>
			<input type="hidden" id="previouscfgQty" name="previouscfgQty" />
			<input type="hidden" id="patientId" name="patientId"/> 
			<input type="hidden" id="episodeId" name="episodeId" />
			<input type="hidden" id="serviceRenderedId" name="serviceRenderedId"/> 
			<input type="hidden" id="bloodGroup" name="bloodGroup" />
			<input type="hidden" id="episodeType" name="episodeType"/>
			<input type="hidden" id="loginUserId" name="loginUserId" />
			<input type="hidden" id="loginUserName" name="loginUserName"/>
			<input type="hidden" id="currentDate" name="currentDate"/>
			<input type="hidden" id="currentTime" name="currentTime"/>
			<input type="hidden" name="dispatch" id="dispatch"/>
		</form>	
	</div>
</div>