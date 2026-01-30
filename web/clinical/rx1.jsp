<%@page import="org.apache.struts.Globals"%>
<%@page import="java.util.StringTokenizer"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="com.cgsl.neura.login.ExpiryDateCheck"%>
<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.PatientPersonalHistoryTbl" %> 
<%@ page import="com.cgsl.neura.bean.AllergyDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientMedicationVO" %>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
<%@ page import="com.cgsl.neura.bean.ClinicalMenusUserAssgnTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsClobBlobTbl"%>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
<% Utility util = Utility.getInstance(); 
   UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   Integer 	departId			=	user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
   Integer empTypeId			=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
   Date disDate=null;%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<!DOCTYPE html>
<html>
<head>
	<link type="text/css" rel="stylesheet" href="css/clinicalBeds.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
	<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
	
	<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
    <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery.sidr.light.css">
	<link rel="stylesheet" type="text/css" href="css/uploadImageZoom.css">
	<script src="autocompleteManager/jquery-1.8.3.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
	<script src="js/jquery.ui.timepicker.js"></script>
	<script language="javaScript" type="text/javascript" src="js/generic.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
    <script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
	<script type="text/javascript" src="webcam_files/jquery.js"></script>
	<script type="text/javascript" src="webcam_files/prettify.js"></script>
	<script src="webcam_files/default.js"></script>
	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<script type="text/javascript" src="js/jquery.session.js"></script>
	<script type="text/javascript" src="js/jquery.sidr.min.js"></script>
	<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
	<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
	<script language="javaScript" type="text/javascript" src="js/patientorgans.js"></script>		
	<script src="js/descOTajax.js"></script>
	<script language="javaScript" type="text/javascript" src="js/generic.js"></script>
	<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
<script language="javaScript" type="text/javascript" src="js/clinicalRecordDashboardScript.js"></script>
	<script language="javaScript" type="text/javascript" src="js/dynamicNote1.js"></script>
	<script language="javaScript" type="text/javascript" src="js/bloodBankScript.js"></script>
	<script language="javaScript" type="text/javascript" src="js/clinicalRecordLoadScript.js"></script>
	<script language="javaScript" type="text/javascript" src="js/uploadImageZoom.js"></script>
	
<style>
	html, body {
	height: 100%;
}
body {
	margin: 0;
	padding: 0;
	border: 0;
	/*background-color: #EFECE6;*/
	height:100%;
}

h3{
	padding:0px;
	margin:0px;
}
		div#ccStyle, div#hisIllnessStyle{	
			padding:4px 4px;
		}
		div#icdTableStyle{
			border:1px solid #B2B2B2;
			width:100%;
			height:794px;
			overflow-y: auto;
			overflow-x: auto;
			border-radius: 4px;
			box-shadow: 0 0 2px 1px rgba(0, 0, 0, 0.1) inset;
		}
		tr.withHoldCss{
			background-color:#FF0000;
		} 
		tr.deactivateCss{
			background-color:#C0C0C0;
		}
		tr.narcoticCss{
			background-color:#00CC33;
		}
		tr.highRisk{
			background-color:#FF3333;
		}
		tr.spaceUnderHdr td {
			padding-top: 8px;
		}
		
		.borderhighlight2 {
			BORDER-BOTTOM: #a29c42 1px solid;
			TEXT-ALIGN: left;
			BORDER-LEFT: #a29c42 1px solid;
			MARGIN: 0px;
			BORDER-COLLAPSE: collapse;
			BACKGROUND-REPEAT: repeat-x;
			FONT-FAMILY: Verdana, Arial, Helvetica, sans-serif;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: top;
			BORDER-TOP: #a29c42 1px solid;
			FONT-WEIGHT: normal;
			BORDER-RIGHT: #a29c42 1px solid	
		}
		
		.gridData{
		background-color: #DADADA;
		height:18px;
		font-family: Verdana, Arial, Helvetica, sans-serif;
		font-size: 8pt;
		color: #000000;
		font-weight:normal;
		text-align:left;
		padding-left:10px;
		padding-right:10px;
		vertical-align:middle;
		border-bottom:1px;
		border-top:0px;
		border-left:0px;
		border-right:0px;
		border-style:solid;
		border-color:#EEEEEE;
		}
	legend {
    background-color: #f0f0f0;
    border-bottom: 1px solid #ffffff;
    border-top: 1px solid #d9d9d9;
    color: #000000;
    font-size: 12px;
    font-weight: bold;
    opacity: 0.5;
    padding: 2px 0 5px 5px;
    text-align: left;
    text-shadow: 1px 1px 1px #ffffff;
    width: 101.3%;
}
		</style>
	<style type="text/css">
			.ui-autocomplete-loading {
				background: white url('images/waitloader.gif') right center no-repeat;
			}
			
			#webcam {
				width: 320px;
				border:20px solid #333;
				background:#eee;
				-webkit-border-radius: 20px;
				-moz-border-radius: 20px;
				border-radius: 20px;
			}
			
			#canvas {
				width: 500px;
				border:20px solid #333;
				background:#eee;
				-webkit-border-radius: 20px;
				-moz-border-radius: 20px;
				border-radius: 20px;
			}
			
			#webcam {
				position:relative;
				margin-top:50px;
				margin-bottom:50px;
			}

			#webcam > span {
				z-index:2;
				position:absolute;
				color:#eee;
				font-size:10px;
				bottom: -16px;
				left:152px;
			}

			#webcam > img {
				z-index:1;
				position:absolute;
				border:0px none;
				padding:0px;
				bottom:-40px;
				left:89px;
			}

			#webcam > div {
				border:5px solid #333;
				position:absolute;
				right:-90px;
				padding:5px;
				-webkit-border-radius: 8px;
				-moz-border-radius: 8px;
				border-radius: 8px;
				cursor:pointer;
			}

			#webcam a {
				background:#fff;
				font-weight:bold;
			}

			#webcam a > img {
				border:0px none;
			}

			#canvas {
				border:20px solid #ccc;
				background:#eee;
			}

			#flash {
				position:absolute;
				top:0px;
				left:0px;
				z-index:5000;
				width:100%;
				height:500px;
				background-color:#c00;
				display:none;
			}
			
			object {
				display:block; /* HTML5 fix */
				position:relative;
				z-index:1000;
			}
			
			.drugsClass {
				font-size: 59%;
			}
	
			.drugsDoseClass {
				font-size: 59%;
			}
			
			.drugsDurationClass {
				font-size: 59%;
			}
			
			.drugsDateClass {
				font-size: 59%;
			}
			#rad123{
				position: absolute;
				box-shadow: 0 1px 2px #DADADA;
				border-radius: 8px 8px 8px 8px;
				margin:10px auto;
				width:250px;
				padding:10px;
				background: #7463AA;
			   
			}
			.ttip {
				position: absolute;
				width: 350px;
				color: #fff;
				padding: 20px;
				-webkit-box-shadow: 0 1px 2px #303030;
				-moz-box-shadow: 0 1px 2px #303030;
				box-shadow: 0 1px 2px #303030;
				border-radius: 8px 8px 8px 8px;
				-moz-border-radius: 8px 8px 8px 8px;
				-webkit-border-radius: 8px 8px 8px 8px;
				-o-border-radius: 8px 8px 8px 8px;
				
				background-color:#a7cfe8;
				display: none
			}
			.large {
				display: none;
				position: absolute;
				background: #FFFFFF;
				padding: 0px;
				z-index: 10;
				min-height: 0px;
				min-width: 0px;
				color: #336699;
			}
			.grid{			
			}

</style>
<script>
	<%
	Integer departIdOfEncounter=0;
	PatientDetailsClobBlobTbl beanBlob= null;%>
	$(document).ready(function() {
	<%		if(request.getAttribute("epsBean") != null) {
				String category         =   "";	
				SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat sdfv1 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm");
				SimpleDateFormat sdfvt 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				epForm 				=	(EpisodeDetailsTbl) request.getAttribute("epsBean");
			if(request.getAttribute("patientCategory")!= null && !request.getAttribute("patientCategory").equals("")){
					category = request.getAttribute("patientCategory").toString();%>
					document.getElementById("payrCategory").innerHTML       =   '<%=category%>';
			<%	}				
				if(epForm!=null && epForm.getPatientDetailsTbl()!=null && epForm.getPatientDetailsTbl().getPatientId()!=null){	
					beanBlob			=	(PatientDetailsClobBlobTbl)util.getObject("PatientDetailsClobBlobTbl", "patientId", epForm.getPatientDetailsTbl().getPatientId(), 0, 0l);%>
					document.getElementById("patientId").value	=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("patId").innerHTML	=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
					
			<%	}
				if(epForm!=null && epForm.getPatientDetailsTbl()!=null ){%>	
					document.getElementById("patName").innerHTML		=	'<%=util.getPatientFullName(epForm.getPatientDetailsTbl())%>';
					//document.getElementById("patientName").value		=	'<%=util.getPatientFullName(epForm.getPatientDetailsTbl())%>';
			<%	}
				if(epForm!=null && epForm.getEpisodeId()!=null){%>
					document.getElementById('visit').innerHTML	=	'<%=epForm.getEpisodeId()%>';
					document.getElementById("episodeId").value		=	'<%=epForm.getEpisodeId()%>';
					
			<%	}
				if(epForm!=null && epForm.getPatientDetailsTbl()!=null && epForm.getPatientDetailsTbl().getDob()!=null){
					SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());
					String completeAge = util.convertDatetoAge(sdfDate2.format(epForm.getPatientDetailsTbl().getDob()));
					String yearsAge = "";
					String[] splited = completeAge.split("\\s+");
					if(splited.length>=2){
						yearsAge = splited[0]+" "+splited[1];
					}else {
						yearsAge = "0 Years";
					}%>		
					document.getElementById("years").innerHTML		=	'<%=yearsAge%>';
			<%	}	
				if(epForm!=null && epForm.getPatientDetailsTbl()!=null && epForm.getPatientDetailsTbl().getMasterGenderTbl()!=null && epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){
					String gender	=	epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					%>						
					document.getElementById("gender").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
					<%			if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")){%>
						document.getElementById("femalePatientForBBRow").style.display="table-row";
				<%}%>
			<%	}if(epForm!=null && epForm.getPatientDetailsTbl()!=null && epForm.getPatientDetailsTbl().getMaritalStatus()!=null){%>
					//document.getElementById("maritalStatus").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMaritalStatus()%>';
			<%			}if(beanBlob != null && beanBlob.getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(beanBlob.getPhotoIdCard());%>
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
		<%			}else{
						if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
		<%				} else {%>
							photoCard.setAttribute("src", "images/maleImage.jpeg");
		<%				}
					}%>	
				<% if(epForm.getMasterDepartmentTbl()!=null){%>
					document.getElementById("speciality").innerHTML			=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';		
		<%		}%>	
		<%	if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
						document.getElementById("bloodGroup").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
						$("select[name='bloodGroupType'] option[value='<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("selected", true);
		<%			}else{  %>
						$("select[name='bloodGroupType'] option[value='']").attr("disabled", false);
		<%			}	%>	
		 <% if(epForm.getGeneratedTime()!= null) { %>
						document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfv1.format(epForm.getGeneratedTime())%>';
						document.getElementById("admDate").innerHTML				=	'<%=upSdf.format(epForm.getGeneratedTime())%>';
						document.getElementById("admissionDateTime").value		=	'<%=sdfvt.format(epForm.getGeneratedTime())%>';
			<%			}	%>	
				<% if(epForm.getEmpDetailsTbl()!=null){
					String doctorName = "";
					if(epForm.getEmpDetailsTbl().getMasterTitleTbl()!=null && epForm.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
						doctorName = epForm.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}
					if(epForm.getEmpDetailsTbl().getFirstName()!=null){
						doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getFirstName();
					}
					if(epForm.getEmpDetailsTbl().getMiddleName()!=null){
						doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getMiddleName();
					}
					if(epForm.getEmpDetailsTbl().getLastName()!=null){
						doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getLastName();
					 }%>
					document.getElementById("orderById").value				=	'<%=epForm.getEmpDetailsTbl().getEmployeeId()%>';
					document.getElementById("orderByName").value			=	'<%=doctorName%>';
					document.getElementById("orderByName").readOnly			=	true;
					document.getElementById("consFeeDocId").value			=	'<%=epForm.getEmpDetailsTbl().getEmployeeId()%>';
					document.getElementById("consFeeDocName").value			=	'<%=doctorName%>';
					document.getElementById("consFeeDocName").readOnly		=	true;					 
				document.getElementById("doctor").innerHTML				=	'<%=doctorName%>';
				<%}%>
				document.getElementById("episodeType").value					=	'<%=epForm.getEpisodeType()%>';
				var epType=document.getElementById("episodeType").value;
				<%	if(epForm!=null && epForm.getEpisodeType()!=null){%>
					if(epType=='ipd' || epType=='emg' || epType=='dac' ){
						getPreviousDayOrders();
						getPatPaymentInfo();
					<%	if(epForm.getFinanceDischargeDate()!= null) {
							disDate = epForm.getFinanceDischargeDate();%>
					<%	}if(epForm.getMedDischargeDate()!= null) { %>
							document.getElementById("medDischargeDate").innerHTML	=	'<%=sdfv1.format(epForm.getMedDischargeDate())%>';
							document.getElementById("medDischargeDateTime").value	=	'<%=sdfvt.format(epForm.getMedDischargeDate())%>';
							document.getElementById("dischargeDate").innerHTML	=	'<%=sdfv1.format(epForm.getMedDischargeDate())%>';
							document.getElementById("dischargeDateTime").value	=	'<%=sdfvt.format(epForm.getMedDischargeDate())%>';
					<%	}	%>
					} 
				<%	}%>
				<%	if(epForm!=null && epForm.getEpisodeType()!=null){%>
					if(epType=='rtd'){
					getPreviousDayOrders();
					getPatPaymentInfo();
				}
				<%	}%>
			<% String bedDetails	=	util.getBedDetailsForDietitianWL(epForm.getPatientDetailsTbl().getPatientId(), epForm.getEpisodeId());	
									if(bedDetails!=null && !bedDetails.equals("")){%>
										var bed				=	'<%=bedDetails%>';
										var temp			=	bed.split(",");
										document.getElementById("bedNameView").innerHTML			=	temp[0];
										document.getElementById("nursingStationView").innerHTML	=	temp[1];
								<%	}%>
				document.getElementById("episodeType").value	=	'<%=epForm.getEpisodeType()%>';
		
			<%	if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl()!=null){
				String empTypeId1	=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId().toString();
				if(empTypeId1.equals("1086") || empTypeId1.equals("1106") || empTypeId1.equals("1001")){
					String loginDocName = 	"";
					if(user.getEmpDetailsTbl().getMasterTitleTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
						loginDocName 	= 	user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}if(user.getEmpDetailsTbl().getFirstName()!=null){
						loginDocName 	= 	loginDocName+" "+user.getEmpDetailsTbl().getFirstName();
					}if(user.getEmpDetailsTbl().getMiddleName()!=null){
						loginDocName 	= 	loginDocName+" "+user.getEmpDetailsTbl().getMiddleName();
					}if(user.getEmpDetailsTbl().getLastName()!=null){
						loginDocName 	= 	loginDocName+" "+user.getEmpDetailsTbl().getLastName();
						
					}	%>
					document.getElementById("orderById").value				=	'<%=user.getEmpDetailsTbl().getEmployeeId()%>'
					document.getElementById("orderByName").value			=	'<%=loginDocName%>';
					document.getElementById("orderByName").readOnly			=	true;
			<%	}	%>
			<%  }%>
			<%}%>
	
	});
		
	
	$('#orderByResetBtn').live('click', function (event) {
			document.getElementById('orderById').value="";
			document.getElementById('orderByName').value="";
			document.getElementById('orderByName').readOnly=false;
		});
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#orderByName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchDoctorsForOrderingInClinicalRecord",
				select: function( event, ui ) {
					$( "#orderByName" ).val( ui.item.name);
					$( "#orderById" ).val( ui.item.id);
					document.getElementById("orderByName").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("orderByName").value='';
						document.getElementById("orderById").value='';
						return false;
					}else{
						document.getElementById("orderByName").readOnly=true;
					}
				}
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (this.value.includes(validOptions[i])) {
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
				.append( "<a>" + item.name +"</a>" )
				.appendTo( ul );
				
			};	
		});
		function resetServiceValue(){
			document.getElementById('serviceId').value="";
			document.getElementById('serviceName').value="";
			document.getElementById('serviceName').readOnly=false;
			$('#outsource').val('Select');
		}
		function bloodBankClear(){
			document.getElementById('bloodBankServiceId').value="";
			document.getElementById('bloodBankServiceName').value="";
			document.getElementById('bloodBankServiceName').readOnly=false;
		}	
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#serviceName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchServicesForClinicalRecord",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#serviceName" ).val( ui.item.matName);
					$( "#serviceId" ).val( ui.item.matId);
					document.getElementById("serviceName").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("serviceName").value='';
						document.getElementById("serviceId").value='';
						return false;
					}else{
						document.getElementById("serviceName").readOnly=true;
					}
				}
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (this.value.includes(validOptions[i])) {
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
				.append( "<a>" + item.matName +"=>"+item.matGrpName+"=>"+item.matDeptName+"<b>"+"("+item.matId+")"+"</b>"+"</a>" )
				.appendTo( ul );
				
			};	
		});	
		function getServicePriceandUOM() {
			$('.emd span').remove();
			$('#bloodGroupType').removeClass("input_field_mdropdown validate[required]");
			if(document.getElementById("patientId").value==""){
				alert("select Patient ID");
				resetServiceValue();
				return false;
			} 
			var str			=	document.getElementById('serviceId').value;
			var serviceName	=	document.getElementById('serviceName').value;
			var id			=	$( "#outsource option:selected" ).val();
			if(str==""){
			str=	id;
			}				
			if( serviceName=="" && str == "" ) {
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Clinical Record', 
					message:  'Select Service', 
					timeout:   2000 
				});
				return false;
			}
			var epType=document.getElementById("episodeType").value;
			if(str=='CHHC0000059' && (epType=='ipd' || epType=='emg' || epType=='dac')){
				getHelthCheckPriceForClinical(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
			}else {
				if(str=='CHHC0000059'){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Clinical Record', 
						message:  'This Service Cannot be Added For this Episode Type', 
						timeout:   2000 
					});
					return false;
				}else{
					getServicePrice(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
				}
			}
		}
		function getRadioServicePriceandUOM() {
			if(document.getElementById("patientId").value==""){
				alert("select Patient ID");
				resetRadioTheraphyServiceValue();
				return false;
			} 
			var str			=	document.getElementById('radioTheraphyserviceId').value;
			if(str == "") {
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Clinical Record', 
					message:  'Select Service', 
					timeout:   2000 
				});
				return false;
			}
			var epType=document.getElementById("episodeType").value;
			if(str=='CHHC0000059' && (epType=='ipd' || epType=='emg' || epType=='dac')){
				getHelthCheckPriceForClinical(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
			}else {
				if(str=='CHHC0000059'){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Clinical Record', 
						message:  'This Service Cannot be Added For this Episode Type', 
						timeout:   2000 
					});
					return false;
				}else{
					getRadioServicePrice(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
				}
			}
		}
		function getServicePriceForBloodBank() {
			
			var str = document.getElementById('bloodBankServiceId').value;
			if(str == "") {
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Clinical Record', 
					message:  'Select Service', 
					timeout:   2000 
				});
				return false;
			}
			addRowForBloodBank(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
			$('.emd span').remove();
			$('.emd').append("<span class='mandatory'>*</span>");
			$('#bloodGroupType').addClass("input_field_mdropdown validate[required]");
		}
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#drugs" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchDrugs&payerCat="+document.getElementById('payrCategory').innerHTML,
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#drugs" ).val( ui.item.name);
					$( "#drugsID" ).val( ui.item.id);
					checkDrugForOrder(ui.item);
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("drugs").value='';
						return false;
					}else{
						document.getElementById("drugs").readOnly=true;
					}
				}
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (this.value.includes(validOptions[i])) {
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
				.append( "<a>" + item.name +"</a>" )
				.appendTo( ul );											
			};
			$('.emd span').remove();
			$('#bloodGroupType').removeClass("input_field_mdropdown validate[required]");
		});	
		
		function resetRadioTheraphyServiceValue(){
			document.getElementById('radioTheraphyserviceId').value="";
			document.getElementById('radioTheraphyserviceName').value="";
			document.getElementById('radioTheraphyserviceName').readOnly=false;
		}
		
		function resetDrugValue(){
			document.getElementById('drugsID').value="";
			document.getElementById('drugs').value="";
			document.getElementById('drugs').readOnly=false;
			document.getElementById('outsource').value ="Select";
			$("#outsource").selectmenu('refresh');
		}
	
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#bloodBankServiceName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchServicesForBloodBank",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#bloodBankServiceName" ).val( ui.item.matName);
					$( "#bloodBankServiceId" ).val( ui.item.matId);
					document.getElementById("bloodBankServiceName").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("bloodBankServiceName").value='';
						document.getElementById("bloodBankServiceId").value='';
						return false;
					}else{
						document.getElementById("bloodBankServiceName").readOnly=true;
					}
				}
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (this.value.includes(validOptions[i])) {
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
				.append( "<a>" + item.matName+"</a>" )
				.appendTo( ul );
				
			};	
		});

		function removeTimeValidation(it){
			if(document.getElementById('buildMar'+it).checked){
				$('#startTime'+it).addClass("validate[required]");
				document.getElementById('startTime'+it).disabled=false;
			}else{
				$('#startTime'+it).removeClass("validate[required]");
				$("#orderForm").validationEngine("hide");
				document.getElementById('startTime'+it).value="";
				document.getElementById('startTime'+it).disabled=true;
			}
		}
		
		function removeRadioTimeValidation(it){
			if(document.getElementById('buildMar'+it).checked){
				$('#startTime'+it).addClass("validate[required]");
				document.getElementById('startTime'+it).disabled=false;
			}else{
				$('#startTime'+it).removeClass("validate[required]");
				$("#radioTheraphyForm").validationEngine("hide");
				document.getElementById('startTime'+it).value="";
				document.getElementById('startTime'+it).disabled=true;
			}
		}
		
		function dynamicTimeForDrug(num){
			$('#startTime'+num).timepicker();
		}
		
		function changeAutoCompleteSource(val) {
			if(val) {
				$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchFavDrugs" );
				document.getElementById("favImage").value	=	"1";
			} else {
				$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchDrugs" );
				document.getElementById("favImage").value	=	"0";
			}
		}
		
		
		function checkDosage(val,i) {
			var dUom	=	'durationUom'+i;
			var uom 	= 	'duration'+i;
			var dosageQty = 'dosageQty'+i;
			var duration = 'duration'+i;
			if(val == "SOS"|| val == "STAT") {
				$("select[name='"+dUom+"'] option[value='Day(s)']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", true);
				if(val == "STAT") {
					$("select[name='"+uom+"'] option[value='1']").attr("selected", true);
					$("select[name='"+uom+"'] option[value!='1']").attr("disabled", true);
				} else {
					$("select[name='"+uom+"'] option[value!='1']").attr("disabled", false);
					$("select[name='"+uom+"'] option[value='0']").attr("selected", true);
				}
			} else if(val == "HS") {
				$("select[name='"+uom+"'] option[value='1']").attr("selected", true);
				$("select[name='"+uom+"'] option[value!='1']").attr("disabled", true);
				$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", false);
			} else if(val == "ADVBYDOC"){
				$("select[name='"+dosageQty+"'] option[value='1']").attr("selected", true);
				$("select[name='"+dosageQty+"'] option[value!='1']").attr("disabled", true);
				$("select[name='"+duration+"'] option[value='1']").attr("selected", true);
				$("select[name='"+duration+"'] option[value!='1']").attr("disabled", true);
				$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", true);
				document.getElementById("startTime"+i).disabled = true;
				$('#predescription'+i).addClass("validate[required]");
			} else {
				$("select[name='"+dosageQty+"'] option[value='1']").attr("selected", true);
				$("select[name='"+dosageQty+"'] option[value!='1']").attr("disabled", false);
				$("select[name='"+duration+"'] option[value='1']").attr("selected", true);
				$("select[name='"+duration+"'] option[value!='1']").attr("disabled", false);
				$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", false);
			}
			calQuantity(val,i);
		}
		
		function calQuantity(val,i) {
			var dUom		=	document.getElementById('durationUom'+i).value;
			console.log("dUom------"+dUom)
			var uom 		= 	document.getElementById('duration'+i).value;
			var dosage 		=	document.getElementById('dosages'+i).value;
			var calDosage 	= 	0;
			var calDUom		=	0;
			if(dosage != "") {  
				if(dosage == "OD") {
					calDosage 	= 	1;
				} else if(dosage == "BD") {
					calDosage 	= 	2;
				} else if(dosage == "TD") {
					calDosage 	= 	3;
				} else if(dosage == "QD") {
					calDosage 	= 	4;
				} else if(dosage == "HS") {
					calDosage 	= 	1;
				} else if(dosage == "SOS") {
					calDosage 	= 	1;
				} else if(dosage == "STAT") {
					calDosage 	= 	1;
				} else if(dosage == "ADVBYDOC") {
					calDosage 	= 	1;
				}
				if(dUom != "") {
					if(dUom == "Day(s)") {
						calDUom = 	1;
					} else if(dUom == "Week(s)") {
						calDUom = 	7;
					} else if(dUom == "Month(s)") {
						calDUom = 	30;
					} else if(dUom == "Year(s)") {
						calDUom = 	365;
					}
					console.log("uom-----"+uom);
					console.log("calDosage-----"+calDosage);
					console.log("calDUom-----"+calDUom);
					if(uom != 0) {
						document.getElementById('hQuantity'+i).value= Number(calDosage) * Number(calDUom) * Number(uom);
					}
					console.log("hquty-----"+document.getElementById('hQuantity'+i).value)
				}
			}									
		}

	
	$('#orderSave').live('click', function (event) {
		var flag=$("#orderForm").validationEngine('validate');
		if(flag){
			document.getElementById('orderSave').disabled	=	true;
			var patId=document.getElementById('patientId').value;
			var epdId=document.getElementById('episodeId').value;
			var epdType=document.getElementById('episodeType').value;
			var tatId=document.getElementById('tatId').value;
			var bloodGrpId=document.getElementById('bloodGroupType').value;
			var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveOrdersData&patientId="+patId+"&episodeId="+epdId+"&epdType="+epdType+"&tatId="+tatId+"&bloodGrpId="+bloodGrpId,$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
								.done(function(responseText) { 
									$('#serviceTbl').empty();
									$('#tblDrugs').empty();
									$('#bloodBankServiceTbl').empty();
									$('#indicationTbl').empty();
									$("#serviceTblLength").val("");
									$("#drugstablelength").val("");
									$("#bloodBankServiceTblLength").val("");
									$('#orderForm')[0].reset();
									jQuery.blockUI( { 
										theme:     true, 
										title:    'Order Save', 
										message:  responseText, 
										timeout:   2000 
									});
									var b=responseText.substring(18);
									printFile(b);
									document.getElementById('orderSave').disabled	=	false;
									resetDoctor();
									getPreviousDayOrders();
								}) 
		}
	});
	var wind="";
	function printFile(b){
		wind = window.open("Prints/Pharmacy"+b+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		wind.window.focus();
	}
							
	$('#radioSave').live('click', function (event) {
		var flag=$("#radioTheraphyForm").validationEngine('validate');
		if(flag){
			document.getElementById('radioSave').disabled	=	true;
			var patId=document.getElementById('patientId').value;
			var epdId=document.getElementById('episodeId').value;
			var epdType=document.getElementById('episodeType').value;
			var tatId=document.getElementById('tatId').value;	
			var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveRadiotheraphyData&patientId="+patId+"&episodeId="+epdId+"&epdType="+epdType+"&tatId="+tatId,$( "#radioTheraphyForm" ).serialize(), {type: "data",success: function (data) {	}	})
								.done(function(responseText) { 
								var resSplitRad = responseText.split("@"); 
								console.log("----"+responseText);
									$('#radioTheraphyserviceTbl').empty();
									$("#radioTheraphyserviceTblLength").val("");
									$('#radioTheraphyForm')[0].reset();
									jQuery.blockUI( { 
										theme:     true, 
										title:    'Radiotherpahy Save', 
										message:  resSplitRad[0], 
										timeout:   2000 
									});
									document.getElementById('radioSave').disabled	=	false;
									getRadioPreviousDayOrders();
									if(resSplitRad[1]!=""){
										printPatient(resSplitRad[1]);
									}

								}) 
		}
	});
	function resetDoctor(){
		document.getElementById('orderById').value=document.getElementById('consDoctorId').value;
		document.getElementById('orderByName').value=document.getElementById('consDoctorName').value;
		document.getElementById("orderByName").readOnly			=	true;
	}
	
	
	function getPreviousDayOrders(){
		var patId=document.getElementById('patientId').value;
		var epdId=document.getElementById('episodeId').value;
		var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPreiousDayOrder&patientId="+patId+"&episodeId="+epdId,$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
								.done(function(responseText) { 
									document.getElementById('previousOrders').value=responseText;
								}) 
	}
	function getPatPaymentInfo(){
		var patId=document.getElementById('patientId').value;
		var epdId=document.getElementById('episodeId').value;
		var epdType=document.getElementById('episodeType').value;
		if(epdType!='opd' && epdType!='hlck' && epdType!='proc' && epdType!='diag'){
		var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPatPaymentInfo&patientId="+patId+"&episodeId="+epdId,$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
					.done(function(responseText) {
						var rtext = responseText;
						var res = rtext.split("@");
						$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
						document.getElementById("marque").textContent = "Patient Total Amount:"+res[0]+" , Patient Due Amount:"+res[1]+" and Patient Paid Amount:"+res[2];
						$('#remarksId').html("<marquee width='100%' id='marqueRemarks'></marquee>");
						document.getElementById("marqueRemarks").textContent = "Patient Remarks : "+res[3];
					}) 
					
		}else if(epdType=='opd'){
			var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPatPaymentInfo&patientId="+patId+"&episodeId="+epdId,$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
					.done(function(responseText) {
						var rtext = responseText;
						var res = rtext.split("@");
						$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
						document.getElementById("marque").textContent = "Patient Due Amount : "+res[1];
						$('#remarksId').html("<marquee width='100%' id='marqueRemarks'></marquee>");
						document.getElementById("marqueRemarks").textContent = "Patient Remarks : "+res[3];
			})
		}
		else if(epdType=='rtd'){
			var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPatPaymentInfo&patientId="+patId+"&episodeId="+epdId,$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
					.done(function(responseText) {
						var rtext = responseText;
						var res = rtext.split("@");
						$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
						document.getElementById("marque").textContent = "Patient Total Amount:"+res[0]+" , Patient Due Amount:"+res[1]+" and Patient Paid Amount:"+res[2];
						$('#remarksId').html("<marquee width='100%' id='marqueRemarks'></marquee>");
						document.getElementById("marqueRemarks").textContent = "Patient Remarks : "+res[3];
					})
		}
	}
	
	
	
	$('#radiotheraphyId').live('click', function (event) {
		var epdType=document.getElementById('episodeType').value;
		if(epdType!='opd'){
			document.getElementById('ipdHead').style.display='table-row';
			document.getElementById('ipdDiet').style.display='table-row';
		}
		getRadioPreviousDayOrders();
		getPatPaymentInfo();
	});
	function getRadioPreviousDayOrders(){
		var patId=document.getElementById('patientId').value;
		var epdId=document.getElementById('episodeId').value;
		var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPreiousDayOrder&patientId="+patId+"&episodeId="+epdId,$( "#radioTheraphyForm" ).serialize(), {type: "data",success: function (data) {	}	})
								.done(function(responseText) { 
									document.getElementById('previousOrdersr').value=responseText;
								}) 
							}
							function displayOrderTabe(){
								$('#patServicesDetails').parents('div.dataTables_wrapper').first().hide();
								$('#patOpdDrugsDetails').parents('div.dataTables_wrapper').first().hide();
								$('#patIpdDrugsDetails').parents('div.dataTables_wrapper').first().hide();
								$('#patDietDetails').parents('div.dataTables_wrapper').first().hide();
								$('#patPhysicianAdviceTbl').parents('div.dataTables_wrapper').first().hide();
								$('#patBloodBankServicesTbl').parents('div.dataTables_wrapper').first().hide();
								$('#patOtDrugsDetails').parents('div.dataTables_wrapper').first().hide();
								document.getElementById('patServicesDetails').style.display='none';
								document.getElementById('patOpdDrugsDetails').style.display='none';
								document.getElementById('patIpdDrugsDetails').style.display='none';
								document.getElementById('patDietDetails').style.display='none';
								document.getElementById('patPhysicianAdviceTbl').style.display='none';
								document.getElementById('patBloodBankServicesTbl').style.display='none';
								document.getElementById('patOtDrugsDetails').style.display='none';
							}
						$(function() {
								displayOrderTabe();
								$('#searchOrder').change(function() {
									displayOrderTabe();
									var hisVal=$('#searchOrder').val();
									if(hisVal=="serviceOrder"){
										document.getElementById('patServicesDetails').style.display='table';
										patServicesSearch();
									}else if(hisVal=="drugOrder"){
										var epdTpe=document.getElementById('episodeType').value;
										if(epdTpe=='opd' || epdTpe=='tc'){
											document.getElementById('patOpdDrugsDetails').style.display='table';
											patOPDDrugsSearch();
										}else if(epdTpe=='ipd' || epdTpe=='emg' || epdTpe=='dac' ){
											document.getElementById('patIpdDrugsDetails').style.display='table';
											patIPDDrugsSearch();
										}
									}else if(hisVal=="OtOrder"){
										var epdTpe=document.getElementById('episodeType').value;
										if(epdTpe=='ipd' || epdTpe=='emg' || epdTpe=='dac' ){
											document.getElementById('patOtDrugsDetails').style.display='table';
											patOTDrugsSearch();
										}
									}else if(hisVal=="dietOrder"){
										document.getElementById('patDietDetails').style.display='table';
										patDietSearch();
									}else if(hisVal=="physicianAdvice"){
										document.getElementById('patPhysicianAdviceTbl').style.display='table';
										patPhysicianAdvice();
									}else if(hisVal=="bloodBank"){
										document.getElementById('patBloodBankServicesTbl').style.display='table';
										patBloodBankServicesSearch();
									}
								});	
							});
	var patServicesTable;
	function patServicesSearch(){
		var patId=document.getElementById('patientId').value;
		var patServicesTable1 = $("#patServicesDetails").dataTable();
		patServicesTable1.fnDestroy();
		patServicesTable	=	$("#patServicesDetails").dataTable( {
			"bServerSide": true,
			"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatServices&patientId="+patId,
			"bProcessing": true,
			"sPaginationType": "full_numbers",
		    "bJQueryUI": true,
			"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
			"iDisplayLength": 5,
			aoColumnDefs  : [
			{
				"bUseRendered": false,
				"fnRender" : function ( oObj ) {
					return '<input type="checkbox" value='+ oObj.aData +'> ';
				},
				sClass: 'center', 
				"aTargets": [ 0 ],
				bVisible:false
				
			}],
			"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patServicesTable.fnGetNodes()).attr('checked',this.checked);});}
		});
		patServicesTable.fnSetColumnVis( 9, false );
		patServicesTable.fnSetColumnVis( 8, false );
		patServicesTable.fnSetColumnVis( 10, false );
		patServicesTable.fnSetColumnVis( 0, false );
	}
	
	var patIpdDrugsTable;
	function patIPDDrugsSearch(){
		var patId=document.getElementById('patientId').value;
		var patIpdDrugsTable1 = $("#patIpdDrugsDetails").dataTable();
		patIpdDrugsTable1.fnDestroy();
		patIpdDrugsTable	=	$("#patIpdDrugsDetails").dataTable( {
			"bServerSide": true,
			"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatIpdDrugs&patientId="+patId,
			"bProcessing": true,
			"sPaginationType": "full_numbers",
			"bJQueryUI": true,
			"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
			"iDisplayLength": 5,
			aoColumnDefs  : [
			{
				"bUseRendered": false,
				"fnRender" : function ( oObj ) {
					return '<input type="checkbox" value='+ oObj.aData +'> ';
				},
				sClass: 'center', 
				"aTargets": [ 0 ],
				bVisible:false
			}],
			"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patIpdDrugsTable.fnGetNodes()).attr('checked',this.checked);});}
		});
		patIpdDrugsTable.fnSetColumnVis( 6, false );
		patIpdDrugsTable.fnSetColumnVis( 7, false );
		patIpdDrugsTable.fnSetColumnVis( 0, false );
	}
	var patOpdDrugsTable;
	function patOPDDrugsSearch(){
		var patId=document.getElementById('patientId').value;
		var patOpdDrugsTable1 = $("#patOpdDrugsDetails").dataTable();
		patOpdDrugsTable1.fnDestroy();
		patOpdDrugsTable	=	$("#patOpdDrugsDetails").dataTable( {
			"bServerSide": true,
			"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatOpdDrugs&patientId="+patId,
			"bProcessing": true,
			"sPaginationType": "full_numbers",
			"bJQueryUI": true,
			"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
			"iDisplayLength": 5,
			aoColumnDefs  : [
			{
				"bUseRendered": false,
				"fnRender" : function ( oObj ) {
					return '<input type="checkbox" value='+ oObj.aData +'> ';
				},
				sClass: 'center', 
				"aTargets": [ 0 ],
				bVisible:false
				
			}],
			"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patOpdDrugsTable.fnGetNodes()).attr('checked',this.checked);});}
		});
		patOpdDrugsTable.fnSetColumnVis( 6, false );
		patOpdDrugsTable.fnSetColumnVis( 7, false );
		patOpdDrugsTable.fnSetColumnVis( 0, false );
	}
	
	var patPhysicianAdviceTable;
	function patPhysicianAdvice(){
		var patId=document.getElementById('patientId').value;
		var patPhysicianAdviceTable1 = $("#patPhysicianAdviceTbl").dataTable();
		patPhysicianAdviceTable1.fnDestroy();
		patPhysicianAdviceTable	=	$("#patPhysicianAdviceTbl").dataTable( {
			"bServerSide": true,
			"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatPhysicianAdv&patientId="+patId,
			"bProcessing": true,
			"sPaginationType": "full_numbers",
			"bJQueryUI": true,
			"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
			"iDisplayLength": 5,
			aoColumnDefs  : [
			{
				"bUseRendered": false,
				"fnRender" : function ( oObj ) {
					return '<input type="checkbox" value='+ oObj.aData +'> ';
				},
				sClass: 'center', 
				"aTargets": [ 0 ],
				bVisible:false
				
			}],
			"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patPhysicianAdviceTable.fnGetNodes()).attr('checked',this.checked);});}
		});
	}
	
	var patDietTable;
	function patDietSearch(){
		var patId=document.getElementById('patientId').value;
		var patDietTable1 = $("#patDietDetails").dataTable();
		patDietTable1.fnDestroy();
		patDietTable	=	$("#patDietDetails").dataTable( {
			"bServerSide": true,
			"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatDiet&patientId="+patId,
			"bProcessing": true,
			"sPaginationType": "full_numbers",
			"bJQueryUI": true,
			"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
			"iDisplayLength": 5,
			aoColumnDefs  : [
			{
				"bUseRendered": false,
				"fnRender" : function ( oObj ) {
					return '<input type="checkbox" value='+ oObj.aData +'> ';
				},
				sClass: 'center', 
				"aTargets": [ 0 ],
				bVisible:false
				
			}],
			"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patDietTable.fnGetNodes()).attr('checked',this.checked);});}
		});
	}
	var patBloodBankServicesTable;
	function patBloodBankServicesSearch(){
		var patId=document.getElementById('patientId').value;
		var patBloodBankServicesTable1 = $("#patBloodBankServicesTbl").dataTable();
		patBloodBankServicesTable1.fnDestroy();
		patBloodBankServicesTable	=	$("#patBloodBankServicesTbl").dataTable( {
			"bServerSide": true,
			"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatServicesForBloodBank&patientId="+patId,
			"bProcessing": true,
			"sPaginationType": "full_numbers",
			"bJQueryUI": true,
			"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
			"iDisplayLength": 5,
			aoColumnDefs  : [
			{
				"bUseRendered": false,
				"fnRender" : function ( oObj ) {
					return '<input type="checkbox" value='+ oObj.aData +'> ';
				},
				sClass: 'center', 
				"aTargets": [ 0 ],
				bVisible:false
				
			}],
			"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patBloodBankServicesTable.fnGetNodes()).attr('checked',this.checked);});}
		});
		patBloodBankServicesTable.fnSetColumnVis( 0, false );
	}
	var patOtDrugsTable;
	    function patOTDrugsSearch(){
		    var patId=document.getElementById('patientId').value;
			var patOtDrugsTable1 = $("#patOtDrugsDetails").dataTable();
			patOtDrugsTable1.fnDestroy();
			patOtDrugsTable	=	$("#patOtDrugsDetails").dataTable( {
			"bServerSide": true,
			"sAjaxSource": "clinicalSearchAction.do?dispatch=searchOtDrugs&patientId="+patId,
			"bProcessing": true,
			"sPaginationType": "full_numbers",
			"bJQueryUI": true,
			"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
			"iDisplayLength": 5,
			aoColumnDefs  : [
			{
				"bUseRendered": false,
				"fnRender" : function ( oObj ) {
				return '<input type="checkbox" value='+ oObj.aData +'> ';
				},
			    sClass: 'center', 
			    "aTargets": [ 0 ],
				bVisible:false
			}],
				"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patOtDrugsTable.fnGetNodes()).attr('checked',this.checked);});}
			});
			patOtDrugsTable.fnSetColumnVis( 6, false );
			patOtDrugsTable.fnSetColumnVis( 7, false );
			patOtDrugsTable.fnSetColumnVis( 0, false );
		}
	function openGridForServices(id){
		var url='orderGridSFS.jsp?serviceCat='+id+'&patientID='+$('#patientId').val()+'&episodeID='+$('#episodeId').val();
		var targetWin = showModalDialog(url,'123','overflow:auto;scrollbars=yes;dialogWidth:500; dialogHeight:500;');
	}
	
	function changeIcon(){
		if(document.getElementById('imgVal').value=="1"){
			document.getElementById('toggleMenu').src="images/rewind.png";
			document.getElementById('imgVal').value="0";
		}	
		else{
			document.getElementById('toggleMenu').src="images/fastforward.png";
			document.getElementById('imgVal').value="1";
		}	
	}
	function createThumbNailForPhoto(imag){
			imag = 'data:image/png;base64,'+imag;
			photoCard.setAttribute("src", imag);
		}
	
	function changeAutoCompleteSourceForChemoDrug(val) {
								if(val) {
									$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchDrugsForChemo&payerCat="+document.getElementById('payrCategory').innerHTML );
								} else {
									$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchDrugs&payerCat="+document.getElementById('payrCategory').innerHTML );
								}
							}
	function outSourcefun(){
		var recieveData	= $("#outsource option:selected").text();
		$("#serviceName").val(recieveData);
	}
</script>
</head>
<body>
	<div id="order">
		<div class="webfx-main-body">
		<!-- begin tab pane -->
			<div>
				<table width="100%">
					<tr>
						<td height="10%" valign="top">
						<input type="hidden" name="patientId" id="patientId"/>
						<input type="hidden" id="episodeId" name="episodeId"/>
						<input type="hidden" id="tatId" name="tatId"/>
						<input type="hidden" name="encounterStatus" id="encounterStatus" value=""/>
						<input type="hidden" name="encounterDeptId" id="encounterDeptId" value=""/>
						<input type="hidden" id="episodeType" name="episodeType"/>
						<input type="hidden" id="consDoctorId" name="consDoctorId"/>
						<input type="hidden" id="consDoctorName" name="consDoctorName"/>
						<input type="hidden" id="dischargeDateTime" name="dischargeDateTime" value=""/>
						<input type="hidden" id="medDischargeDateTime" name="medDischargeDateTime" value=""/>
						<input type="hidden" id="admissionDateTime" name="admissionDateTime" value=""/>
						<input type="hidden" id="signOfUser" name="signOfUser" value=""/>
						<input type="hidden" id="signOftime" name="signOftime" value=""/>
						<input type="hidden" id="dispatch" name="dispatch">
						<input type="hidden" id="openingFrom" name="openingFrom" value="Clinical Record">
						<div id="blockedId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(255, 255, 255); font-weight: 700; font-size: small;"></div>
						<div id="remarksId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(0, 255, 255); font-weight: 700; font-size: small;"></div>
						<%	if(epForm!=null && epForm.getEpisodeType()!=null){
						if(epForm.getEpisodeType().equalsIgnoreCase("opd") || epForm.getEpisodeType().equalsIgnoreCase("hlck") || epForm.getEpisodeType().equalsIgnoreCase("proc") || epForm.getEpisodeType().equalsIgnoreCase("rtd")){%>
							<table width="100%">
								<tr>
									<td>
										<div id="patientBanner" class="patientBanner">
											<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
												<tr>
													<td width="10%" align="left">Patient Name</td><td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
													<td width="10%" align="left">Patient ID</td><td width="20%" align="left">:&nbsp;&nbsp;<a href="#" onclick="printPatientDetails()"><strong><label id="patId" value=""></label></strong></a></td>
													<td width="10%" align="left">Visit ID</td><td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
													<td width="20%" rowspan="3" align="right"><div ><img id="photoCard" width="60" height="60"></div></td>
												</tr>
												<tr>
													<td align="left">Age</td><td align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
													<td align="left">Gender </td><td align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
													<td align="left">Blood Group</td><td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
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
												<td align="left">Category</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="payrCategory" value=""></label></strong></td>
												</tr>
												<tr>
													<td><label id="medDischargeDate" value="" style="display:none" ></label></td>
													<td><label id="admDate" value="" style="display:none" ></label><label id="admittingDoctor" value="" style="display:none"></td>
													<td><label id="dischargeDate" value="" style="display:none"></label></td>
													<td><label id="nursingStationView" value="" style="display:none"></label><label id="bedNameView" value="" style="display:none"></label></td>
													<td></td><td></td><td></td>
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
													<td width="10%" align="left">Patient Name</td>
													<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
													<td width="10%" align="left">Patient ID</td>
													<td width="20%" align="left">:&nbsp;&nbsp;<a href="#" onclick="printPatientDetails()"><strong><label id="patId" value=""></label></strong></a></td>
													<td width="10%" align="left">Visit ID</td>
													<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
													<td width="20%" rowspan="3" align="right"><div ><img id="photoCard" width="60" height="60"></div></td>
												</tr>
												<tr>
													<td align="left">Age</td><td align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
													<td align="left">Gender </td><td align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
													<td align="left">Blood Group</td><td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
													<td align="left"></td>
												</tr>
												<tr>
													<td align="left">Speciality</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
													<td align="left">Attending Doctor</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
													<td align="left">Category</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="payrCategory" value=""></label></strong></td>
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
													<td></td><td></td><td></td><td></td><td></td>
												</tr>
											</table>
										</div>
										<div id="patientbannerRight" class="patientbannerRight"></div>
									</td>
								</tr>
							</table>
			<%			}
					}%>
			<div class="tab-pane" id="article-tab1">
				<script type="text/javascript">
					tabPane = new WebFXTabPane( document.getElementById( "article-tab1" ), true );
				</script>
				<!--  BEGIN OF Order  -->
				<div class="tab-page" id="create-page1" >
					<h2 id="tab11" class="tab">Create Order</h2>
					<form id="orderForm" name="orderForm" method="POST">
						<table width="100%" border="0">
							<tr>
								<td>
									<table width="100%" border="0">
										<tr>
																<td>
																	<table width="100%" bgcolor="#bad99f" align=center>
																		<tr>
																<td ><legend>Orders</legend></td>
															</tr>
															<tr>
																<td width="100%">
																	<table width="100%">
																		<tr>
																			<td width="22%" align="right">Ordering Practitioner</td>
																			<td align="left" width="80%" >
																				<input type="text" size="25" class="input_field_medium" name="orderByName" id="orderByName">
																				<input type="hidden" name="orderById"  id="orderById">
																				<input type="button" id="orderByResetBtn" name="orderByResetBtn" value="Clear"/>
																			</td>
																		</tr>
																	</table>
																</td>
															</tr>
																	</table>
																</td>
										</tr>
										<tr>
											<td>
												<table width="100%" align="center" bgcolor="#a7cfe8">
													<tr>
														<td ><legend>Service Order  </legend></td>
													</tr>
													<tr>
														<td width="100%">
															<table width="100%">
																<tr>
																	<td width="22%" align="right">Services</td>
																	<td align="left" width="80%" >
																		<input type="text" size="25" class="input_field_medium" name="serviceName" id="serviceName">
																		<input type="hidden" name="serviceId"  id="serviceId">
																		<input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue()"/>
																		<%if(epForm.getMedDischargeDate()!=null && !epForm.getMedDischargeDate().equals("")){%>
																			<input type="button" value="Add" disabled="true" />
																		<%}else{%>
																			<input type="button" value="Add" onclick="getServicePriceandUOM();"/>
																		<%}
																		if(epForm.getEpisodeType()!=null && epForm.getEpisodeType().equalsIgnoreCase("ipd")  && epForm.getMedDischargeDate()==null){%>
																			<a href="#" id="IPD1">IPD Package Details</a><div id="large0" class="large"><div id="tip0" class="ttip"></div></div>
																		<%}%>
																	</td>
																	<td width="22%" align="right">OutSourceServices</td>
																						<td><select  align="left" id="outsource"  name="outsource" onchange="outSourcefun();">	
																						<option value="" selected>Select</option>
																				<%		try {
																							Hashtable ht		= 	util.searchOutSourceServices();
																							ArrayList listOfIds =	(ArrayList)ht.get("Ids");
																							String id			=	""; 
																							String desc			=	"";
																							if(listOfIds != null) {
																								for(int i=0;i<listOfIds.size();i++) {
																									id 			= 	listOfIds.get(i).toString();
																									desc 		= 	ht.get(id).toString();	%>
																									<option value="<%=id.trim()%>"> <%=desc%></option>					 
																				<%				}
																							}
																						}catch(Exception ex) {
																							ex.printStackTrace();
																						} 	%>
																					</select>
																				</td>
																</tr>
															</table>
														</td>
													</tr>
													<tr>
											<td>
												<table width="100%" border="0" id="serviceTbl" name="serviceTbl" style="display:none;">
													<tr class="hder">
														<td>S.No</td><td>Service Group</td><td>Department</td><td>Service</td>
														<%if(departIdOfEncounter.toString().equals("1074")){%>
															<td>Price</td>
														<%}else{%>
															<td style="display:none">Price</td>
														<%}%>	
														<td style="display:display">Quantity</td><td style="display:none">UOM</td><td style="display:none">Duration</td>
														<td>Reason For Procedure</td><td>Remarks</td><td>Priority</td><td>Calc</td><td>Delete</td>
													</tr>
												</table>
												<input type="hidden" name="serviceTblLength" id="serviceTblLength" value="0"/>
											</td>
										</tr>
												</table>
												
											
											</td>
										</tr>
						
										<tr>
											<td>
													<table width="100%" align="center" bgcolor="#fbabaa">
																		<tr>
																			<td ><legend>Medication Order</legend></td>
																		</tr>
																<tr>
																<td width="100%">
																	<table width="100%">
																		<tr id="drugsRow">
																			<td width="22%" align="right">Medication</td>
																			<td width="80%" align="left">
																				<%if(epForm.getMedDischargeDate()!=null && !epForm.getMedDischargeDate().equals("")){%>
																					<input type="text" name="drugs" id="drugs" size="25" class="input_field_medium" disabled="true" />
																				<%}else{%>
																					<input type="text" name="drugs" id="drugs" size="25" class="input_field_medium"/>
																				<%}%>
																				<input type="hidden" id="drugsID" name="drugsID"/>
																				<input type="hidden" id="favUser" name="favUser" value="">
																				<input type="hidden" id="favImage" name="favImage" value="">
																				<input type="hidden" id="strength" name="strength"/>
																			
																				<input type="button" id="drugResetBtn" name="drugResetBtn" value="Clear" onclick="resetDrugValue()"/>
																			
																				<input type="checkbox" id="favCheck" name="favCheck" onclick="changeAutoCompleteSource(this.checked)" disabled /> From Favourites
																				<input type="checkbox" id="chemoCheck" name="chemoCheck" onclick="changeAutoCompleteSourceForChemoDrug(this.checked)"/> Chemo Drug
																			</td>
																		</tr>
																	</table>
																</td>
															</tr>
															<tr>
																<td> 
																	<table class="odd" id="tblDrugs" border="0" width="100%">
																		  
																	</table>
																	<input type="hidden" name="drugstablelength" id="drugstablelength" />
																</td>
															</tr>
																	
														</table>
											</td>
										</tr>
										<tr>
											<td>
													<tr>
														<td><legend>Physician's Advice</legend></td>
													</tr>
													<tr>
														<td width="100%">
															<table width="100%">
																<tr>
																	<td align="right">Recommendation</td>
																	<td align="left"><textarea id="physianAdvice" name="physianAdvice" rows="3" cols="125"></textarea></td>
																</tr>
																<tr id="adviceAdmissionRow" style="display:none">
																	<td align="right"><input type="checkbox" name="adviceAdmissionCheck" id="adviceAdmissionCheck" onClick="enableAdvAdmission();"/>Advice Admission</td>
																	<td align="left" id="adviceAdmissionTD" style="display:none"><textarea id="adviceAdmission" class="validate[required]" name="adviceAdmission" rows="3" cols="125"></textarea></td>								
																</tr>
															</table>
														</td>
													</tr>
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%" bgcolor="#fcc89b" align="center">
													<tr id="ipdHead" style="display:none;">
											<td ><legend>Diet Order</legend></td>
										</tr>
										<tr id="ipdDiet" style="display:none;">
											<td>
												<table width="100%" border="0">
													<tr class="hder">
														<td>Meal Type</td><td>Diet type</td>
													</tr>
													<tr >
														<td>Break Fast<input type="hidden" id="mealType1" name="mealType1" value="Breakfast"/></td>
														<%if(epForm.getMedDischargeDate()!=null && !epForm.getMedDischargeDate().equals("")){%>
															<td><select name="dietType1" id="dietType1" class="input_field_mdropdown">
																<option  value="">Select</option></select>
														</td>
														<%}else{%>
															<td>
																<select name="dietType1" id="dietType1" class="input_field_mdropdown">
																	<option  value="">Select</option>
																<% try{
																		Hashtable ht=  util.getDietTypeByFlag("1");
																		ArrayList listOfIds =(ArrayList)ht.get("Ids");
																		Integer id=0;
																		String desc="";
																		int bloodGroupId=0;
																		for(int i=0;i<listOfIds.size();i++){
																			id = Integer.parseInt(listOfIds.get(i).toString());
																			desc = ht.get(id).toString();%>
																			   <option value="<%=id%>" > <%=desc%> </option>
																		 <%     	
																		 } }catch(Exception ex){ex.printStackTrace();} %>
																</select>
															</td>
														
														<%}%>
														
													</tr>
													<tr >
														<td>Lunch<input type="hidden" id="mealType2" name="mealType2" value="Lunch"/></td>
													<%	if(epForm.getMedDischargeDate()!=null && !epForm.getMedDischargeDate().equals("")){%>
															<td><select name="dietType2" id="dietType2" class="input_field_mdropdown">
																<option  value="">Select</option></select>
															</td>
													<%	}else{%>
															<td>
																<select name="dietType2" id="dietType2" class="input_field_mdropdown">
																	<option  value="">Select</option>
																<% try{
																		Hashtable ht=  util.getDietTypeByFlag("0");
																		ArrayList listOfIds =(ArrayList)ht.get("Ids");
																		Integer id=0;
																		String desc="";
																		int bloodGroupId=0;
																		for(int i=0;i<listOfIds.size();i++){
																			id = Integer.parseInt(listOfIds.get(i).toString());
																			desc = ht.get(id).toString();%>
																			   <option value="<%=id%>" > <%=desc%></option>
																		 <%     	
																		 } }catch(Exception ex){ex.printStackTrace();} %>
																</select>
															</td>
													<%	}%>
													</tr>
													<tr>
														<td>Dinner<input type="hidden" id="mealType3" name="mealType3" value="Dinner"/></td>
													<%	if(epForm.getMedDischargeDate()!=null && !epForm.getMedDischargeDate().equals("")){%>
															<td><select name="dietType3" id="dietType3" class="input_field_mdropdown">
																<option  value="">Select</option></select>
															</td>
													<%	}else{%>
															<td>
																<select name="dietType3" id="dietType3" class="input_field_mdropdown">
																	<option  value="">Select</option>
																<% try{
																		Hashtable ht=  util.getDietTypeByFlag("0");
																		ArrayList listOfIds =(ArrayList)ht.get("Ids");
																		Integer id=0;
																		String desc="";
																		int bloodGroupId=0;
																		for(int i=0;i<listOfIds.size();i++){
																			id = Integer.parseInt(listOfIds.get(i).toString());
																			desc = ht.get(id).toString();%>
																			   <option value="<%=id%>" > <%=desc%></option>
																		 <%     	
																		 } }catch(Exception ex){ex.printStackTrace();} %>
																</select>
															</td>
													<%	}%>
													</tr>
												</table>
												<input type="hidden" name="dietTblLength" id="dietTblLength" value="3"/>
											</td>
										</tr>
										</table>
											</td>	
										</tr>
										<tr>
											<td>
												<table width="100%" align="center" bgcolor="#9999FF">
																		<tr>
																			<td ><legend>BloodBank Order </legend></td>
																		</tr>
																		<tr>
																			<td width="100%">
																				<table width="100%">
																					<tr>
																						<td width="22%" align="right">BloodBank</td>
																						<td align="left" width="80%" >
																							<input type="text" size="25" class="input_field_medium" name="bloodBankServiceName" id="bloodBankServiceName">
																							<input type="hidden" name="bloodBankServiceId"  id="bloodBankServiceId">
																							<input type="button" id="bloodBankServiceResetBtn" name="bloodBankServiceResetBtn" value="Clear" onclick="bloodBankClear()"/>
																							<%if(epForm.getMedDischargeDate()!=null && !epForm.getMedDischargeDate().equals("")){%>
																								<input type="button" value="Add" disabled="true" />
																							<%}else{%>
																								<input type="button" value="Add" onclick="getServicePriceForBloodBank();"/>
																							<%}%>
																						</td>
																					</tr>
																				</table>
																			</td>
																		</tr>
																		<tr>
																	<td>
																		<table width="100%" border="0" id="bloodBankServiceTbl" name="bloodBankServiceTbl" style="display:none;">
																			<tr class="hder">
																				<td>S.No</td><td>Service Group</td><td>Req.Component</td><td>Req.Quantity(Units)<span class="mandatory">*</span></td>
																				<td>Req.Date<span class="mandatory">*</span></td><td>Req.Time</td><td>Remarks</td><td>Delete</td>
																			</tr>
																		</table>
																		<table id="indicationTbl" style="display:none">
																			<tr>
																				<td>Indication</td>
																				<td colspan="7" align="left"><select name="indication" id="indication" class=" input_field_mdropdown validate[optional]" onchange="enableIndication()">
																					<option value="">Select</option><option value="surgery">Surgery</option><option value="therapeutic">Therapeutic</option>
																					</select>
																				</td>
																			</tr>
																			<tr id="surgeryIndicationRow" style="display:none">
																				<td style="white-space: nowrap" align="right">Previous Tranfusion<span class="mandatory">*</span></td>
																				<td align="left" ><select name="previousTranfusion" id="previousTranfusion" class=" input_field_mdropdown validate[required]">
																					<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
																				</td>
																				<td style="white-space: nowrap" align="right">Any Tranfusion Reaction<span class="mandatory">*</span></td>
																				<td align="left" colSpan="5"><select name="tranfusionReaction" id="tranfusionReaction" class=" input_field_mdropdown validate[required]">
																					<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
																				</td>
																			</tr>
																			<tr id="femalePatientForBBRow" style="display:none">
																				<td align="right">Pregnant</td>
																				<td align="left"><select name="pregnant" id="pregnant" class=" input_field_mdropdown validate[optional]">
																					<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
																				</td>
																				<td align="right">H/O Miscarriage</td>
																				<td align="left"><select name="miscarriage" id="miscarriage" class=" input_field_mdropdown validate[optional]">
																					<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
																				</td>
																				<td align="right">Stillbirth</td>
																				<td align="left"><select name="stillbirth" id="stillbirth" class=" input_field_mdropdown validate[optional]">
																					<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
																				</td>
																				<td align="right">Erythroblastosis</td>
																				<td align="left"><select name="erythroblastosis" id="erythroblastosis" class=" input_field_mdropdown validate[optional]">
																					<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
																				</td>
																			</tr>
																		</table>
																		<input type="hidden" name="bloodBankServiceTblLength" id="bloodBankServiceTblLength" value="0"/>
																	</td>
															</tr>
															<tr>
																<td>
																	<table width="100%" align="center" bgcolor="#fbabaa">
																		<td width="22%" align="right" class="emd">BloodGroup</td>
																		<td align="left" width="80%" >
																			<select name="bloodGroupType" id="bloodGroupType" >
																				<option  value="">Select</option>
																					<% try{
																							Hashtable ht=  (Hashtable)application.getAttribute("bloodGroupList");
																							ArrayList listOfIds =(ArrayList)ht.get("Ids");
																							Integer id=0;
																							String desc="";
																							for(int i=0;i<listOfIds.size();i++){
																								id = Integer.parseInt(listOfIds.get(i).toString());
																								desc = ht.get(id).toString(); %>
																								<option value="<%=id%>" > <%=desc%></option>
																				<%     		}	
																						}catch(Exception ex){ex.printStackTrace();} %>
																			</select>
																		<!--	<input type="button" name="update"  id="update" value="Update" />-->
																		</td>
																	</table>
																</td>
															</tr>
																	</table>
											</td>
										</tr>
										<tr id='orderRowID'>
											<td align="right"> 
												<input type="hidden" name="previousOrders" id="previousOrders">
												<input type="button" name="orderSave" id="orderSave" value="Save" />  
											</td>
										</tr>	
									</table>
								</td>
							</tr>
						</table>
					</form>
				</div>
				<script>
					$('#IPD1').click(function() {
						$(".ttip").fadeOut("fast");
						$(".large").fadeOut("fast");
						var $this = $(this);
						var patientId = document.getElementById("patientId").value;
						var episodeId = document.getElementById("episodeId").value;
						$.ajax({
							type: "POST",
							url: "clinicalRecordAjaxAction.do?dispatch=getIPDPackDetails&episodeId="+episodeId+"&patientId="+patientId,
							dataType:"json",
							success: function(data){
								if(data.services.length){
									var servicesList = "<table><tr><th>Services</th></tr>";
									$.each(data.services, function(key,val){
										$.each(val.servArray, function(ke,va){
											servicesList += '<tr><td><a href=javascript:serviceOrder("'+va.serviceId+'")>'+va.serviceDesc+'</a></td></tr>';
										});
									});
									servicesList += "</table>";
									$this.parent().children('#large0').html(function() {
										$('#tip0').css({
											left: $this.position() + '20px',
											top: $this.position() + '50px'
										}).show().html(servicesList);
									}).fadeIn("fast");
								}else{
									jQuery.blockUI( { 
										theme:     true, 
										title:    'IPD Package', 
										message:  'Package is not assigned to patient', 
										timeout:   2000 
									});
								}
							}
						});
					});
					$('.ttip').mouseleave(function() {
						$(this).hide();
						$(".large").fadeOut("fast");
					});
					
					function serviceOrder(id){
						getServicePrice(id,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
					}
					function enableAdvAdmission(){
						$("#orderForm").validationEngine();
						if(document.getElementById("adviceAdmissionCheck").checked) {
							document.getElementById("adviceAdmissionTD").style.display="table-cell";
						}else{
							document.getElementById("adviceAdmissionTD").style.display="none";
						}
					}
				</script>
				<div class="tab-page" id="search-page1" >
					<h2 id="tab22" class="tab">Search Order</h2>
					<!--<form>-->
					<table width="100%" border="0">
						<tr>
							<td>Order Search</td>
						</tr>
						<tr>
							<td>
								<table>
									<tr>
										<td width="19%" align="right">Search Criteria</td>
										<td width="67%" align="left">
											<select name="searchOrder" id="searchOrder" class="input_field_color" >
												<option value=""></option>
												<option value="serviceOrder">Services</option><option value="drugOrder">Drugs</option><option value="OtOrder">OT Drugs</option>
												<option value="bloodBank">Blood Bank</option><option value="physicianAdvice">Physician Advice</option>
											</select>
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>	
					<div id="container">
						<div id="demo_jui">
							<table id="patServicesDetails" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
										<th>Visit ID</th><th>Service Group</th><th>Service Name</th><th>Department</th><th>Reason</th><th>Comments</th><th>Status</th><th>Service Group ID</th><th>Service ID</th><th>Department ID</th><th>Recorded By</th><th>Recorded Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							
							<table id="patOpdDrugsDetails" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
										<th>Visit ID</th><th>Prescribed/Dispensed Drug</th><th>Laboratory</th><th>Generic</th><th>Comments</th><th>Drug Id</th><th>Drug ID</th><th>Recorded By</th><th>Recorded Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							
							<table id="patIpdDrugsDetails" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
										<th>Visit ID</th><th>Prescribed/Dispensed Drug</th><th>Laboratory</th><th>Generic</th><th>Comments</th><th>Drug Id</th><th>Laboratory Id</th><th>Recorded By</th><th>Recorded Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							
							<table id="patPhysicianAdviceTbl" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
										<th>Patient ID</th><th>Visit ID</th><th>Physician Advice</th><th>Recorded By</th><th>Recorded Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							
							<table id="patDietDetails" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
										<th>Visit ID</th><th>Meal Type</th><th>Diet Type</th><th>Recorded By</th><th>Recorded Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<table id="patBloodBankServicesTbl" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
										<th>Visit ID</th><th>Service Group</th><th>Component</th><th>Quantity</th><th>Req.Date</th><th>Req.Time</th><th>Remarks</th><th>Recorded By</th><th>Recorded Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>	
							<table id="patOtDrugsDetails" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
										<th>Visit Id</th><th>Prescribed/Dispensed Drug</th><th>Laboratory</th><th>Generic</th><th>Comments</th><th>Drug Id</th><th>Laboratory Id</th><th>Recorded By</th><th>Recorded Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>							
						</div>
					</div>
				</div>
			</div>
		</div>
		<div>
			<table>
				<tr>
					<td>
						
					</td>
				</tr>
			</table>
		</div>
		<input type="hidden" name="consFeeDocId"  id="consFeeDocId">
		<input type="hidden" name="consFeeDocName"  id="consFeeDocName">
		<input type="hidden" name="episodeType"  id="episodeType">
		<input type="hidden" name="dateOfAdmission"  id="dateOfAdmission">
		
	</div>
</body>
</html>