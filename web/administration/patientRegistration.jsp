<%@ page import="org.apache.commons.codec.binary.Base64"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.PermanentAddressTbl"%>
<%@ page import="com.cgsl.neura.bean.TemporaryAddressTbl"%>
<%@ page import="com.cgsl.neura.bean.PatientDocumentUploadTbl"%>
<%@ page import="com.cgsl.neura.bean.RoleAssignmentItemsTbl"%>
<%@ page import="com.cgsl.neura.bean.KinAddressTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterPincodeTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="in.healthica.wrapr.ABDMSharedProfileDetailsTbl"%>
<%@ page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl"
	scope="page" />
<jsp:useBean id="form1" class="in.healthica.wrapr.ABDMSharedProfileDetailsTbl"
	scope="page" />
<jsp:useBean id="perForm"
	class="com.cgsl.neura.bean.PermanentAddressTbl" scope="page" />
<jsp:useBean id="tempForm"
	class="com.cgsl.neura.bean.TemporaryAddressTbl" scope="page" />
<jsp:useBean id="kinForm" class="com.cgsl.neura.bean.KinAddressTbl"
	scope="page" />
<%	Utility util = Utility.getInstance();
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
	Hashtable departmentByCondListHt = 	util.getDepartmentListByCondition();
	Hashtable employeeListHt		 = 	util.getEmployeeList();
	//ServletContext sc		=	application.getServletContext();
	String ipaddress	=	request.getServerName();//ownIP.getHostAddress();	
	int port			=	request.getLocalPort();
	%>
	
	
				
<head>
<style>
#linkColor {
	color: #6A5ACD;
}

</style>
		<style>
                .pointerEvents{
                pointer-events:none !important;
				background:#bcbcbc;
                }
				 .input-div {
            display: none; /* Initially hide the input divs */
            margin-top: 10px;
        }
	
		
		</style>

        <script type="text/javaScript" src="js/ajax.js"></script>
        <script type="text/javascript" src="js/validations.js"></script>    
		<script src="autocompleteManager/cgslJquery.js"></script> 		
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>		
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<script language ="JavaScript" SRC="js/timepicker.js"></script>
        <script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.cookie.js"></script>
		<script type="text/javascript" src="js/abhaJs.js"></script>

		<link rel="stylesheet" href="autocompleteManager/jquery-ui.css">	
		<link rel="stylesheet" href="autocompleteManager/styleCgsl8.css">

		<style>
			.ui-accordion .ui-accordion-header .ui-icon {
		  position: absolute;
		  right: 20px;
		  left: unset;
		  top: 50%;
		  margin-top: -8px;
	  }
	  
			</style>
     <script>
      
	   <%	String username			=	"";	
				String name				=	"";
				String designation		=	"";
				HttpSession userses		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
				if(user != null) {
					username 			=	user.getUserName();
					name 				=	user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName();
					designation 		=	user.getEmpDetailsTbl().getMasterRoleTbl().getRoleDesc();
				}	%>
				
		function getRoasterDocotrsList(ccName,deptId) {
        if(deptId==""){
          return false;
        }
		//alert("664"+deptId);
		fieldName 			= 	ccName;
		var dept			=	deptId;
		//var episodeType		=	document.getElementById("episodeType").value;
		xmlHttp				=	GetXmlHttpObject();
		if (xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			
				var url        	=   "ajaxAction.do?dispatch=getRoasterDocotrsList&id="+dept;
				//alert("678");
			}
			
			xmlHttp.onreadystatechange	=	stateChangedDoc;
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
	function stateChangedDoc() { 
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
				//alert('Rostering Not Done For Doctor');
				jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Episode', 
			            message:  'Rostering Not Done For Doctor', 
			            timeout:   3000 
			        });
			}
			//jQuery.unblockUI();
		}
	}
	//End here
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			var Example1 = new (function() {
				var $stopwatch, // Stopwatch element on the page
				incrementTime = 70, // Timer speed in milliseconds
				currentTime = 0, // Current time in hundredths of a second
				updateTimer = function() {
					$stopwatch.html(formatTime(currentTime));
					currentTime += incrementTime / 10;
				},
				init = function() {
					$stopwatch = $('#stopwatch');
					//Example1.Timer = jQuery.timer(updateTimer, incrementTime, true);
				};
				this.resetStopwatch = function() {
					currentTime = 0;
					this.Timer.stop().once();
				};
				$(init);
			});
			
			function myMethod(value,iteration){
				var dno=document.getElementById('documentNo'+iteration);
				var isd=document.getElementById('issueDate'+iteration);
				var expd=document.getElementById('expiryDate'+iteration);
				var dos=document.getElementById('durationOfStay'+iteration);
				//var uploadFile=document.getElementById('file' + iteration);
				if(value!=1005){
				     //dno.removeAttribute("class");
                     isd.removeAttribute("class"); 
                     expd.removeAttribute("class"); 
                     dos.removeAttribute("class"); 	
					//uploadFile.removeAttribute("class");		
				}else{
					dno.setAttribute('class','input_field_medium validate[required]');
					isd.setAttribute('class','input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker ');
					expd.setAttribute('class','input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker ');
					dos.setAttribute('class','input_field_medium validate[required]');
					//uploadFile.setAttribute('class','input_field_medium validate[required]');
				} 
			}
			// Common functions
			function pad(number, length) {
				var str = '' + number;
				while (str.length < length) {str = '0' + str;}
				return str;
			}
			function formatTime(time) {
				var min = parseInt(time / 6000),
					sec = parseInt(time / 100) - (min * 60),
					hundredths = pad(time - (sec * 100) - (min * 6000), 2);
				return (min > 0 ? pad(min, 2) : "00") + ":" + pad(sec, 2) + ":" + hundredths;
			}
			$(function() {
				var date = new Date();
				var currentMonth = date.getMonth();
				var currentDate = date.getDate();
				var currentYear = date.getFullYear();
			   $('#dateOfBirth').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0",
					onClose: function(dateText, inst) {
						$(this).focus();
					}
				});
				 
			    $('#expiryDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'mm/yy',
					changeMonth: true,
					changeYear: true
				});
				$('#chequeDate1').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
				$('#babyBirthTime').timepicker();
			});
			function getPhotoValue(phaotoId){
				document.getElementById('photVal').value=phaotoId;
			}
			function setGender(value){
				var genderList = document.getElementById("gender");
				var genderValue = document.getElementById("gender").value;
				if(genderValue!="Intermediate"){
					var title;
					if(value==1001 || value==1007 || value==1003)
						title =1001;
					else if(value=="" || value==1005)
						title ="";
					else if(value==1002 || value==1004  || value==1008)
						title =1002;
					else
						title="";
					for(var i=0;i<genderList.options.length;i++){
						//console.log(genderList.options[i].value+'----'+title);
						if(genderList.options[i].value==title){
							genderList.options[i].selected = true;
						}
					}
				}
			}
			
			function maritalStatusFun(value) {				
				var genderValue = document.getElementById("gender").value;
				if(document.getElementById("title").value!="1009" && document.getElementById("title").value!="1008"){
					if(value == "Single" || value == "") {
						document.saveForm.spouseName.disabled				=	true;
						document.getElementById("spouseName").disabled		=	true;
						if(genderValue==1002){
							document.getElementById("title").value=1004;
						}
					}else if(value=="Married"){
							if(genderValue==1002){
								document.getElementById("title").value=1002;
							}
							document.getElementById("spouseName").disabled		=	false;
					}	
					else {
						document.getElementById("spouseName").disabled		=	false;
						if(genderValue==1002){
							document.getElementById("title").value=1004;
						}
					}
				}	
			}
			function photoIdentity(patIdCardImage){
				if(patIdCardImage != null && patIdCardImage != ""){
					document.getElementById('imagePath').style.display='block';
					createThumbNailForPhoto(patIdCardImage);
				}
			}
			function fillAddressDetails(value,to,from){
				if(value==true){
					document.getElementById(to+"PinCode").value=document.getElementById("corrPincode").value;					
					document.getElementById(to+"HouseNo").value=document.getElementById("corrHsno").value;
					document.getElementById(to+"Street").value=document.getElementById("corrStreet").value;
					document.getElementById(to+"City").value=document.getElementById("corrCity").value;
					var caCountries = document.getElementById("correspondenceCountry");
					document.getElementById(to+"PhoneNum").value=document.getElementById("corrPhone").value;
					var value = caCountries.options[caCountries.selectedIndex].value;
					document.getElementById(to+"Country").options[caCountries.selectedIndex].selected = true;
					var caStates = document.getElementById("correspondenceState");
					var stateValue = caStates.options[caStates.selectedIndex].value;
					$('select[name='+to+'State] option[value='+stateValue+']').attr("selected", true);					
					var caDistrict = document.getElementById("correspondenceDistrict");
					var districtValue = caDistrict.options[caDistrict.selectedIndex].value;
					//console.log('districtText  '+districtValue);
					getDistrictsandSelect(stateValue,to+'District',districtValue);									
					//$('select[name='+to+'District] option[value='+districtValue+']').attr("selected", true);	
					
				}else {
				   document.getElementById(to+"HouseNo").value="";
				   document.getElementById(to+"Street").value="";
				   document.getElementById(to+"City").value="";
				   document.getElementById(to+"PinCode").value="";
				   document.getElementById(to+"PhoneNum").value="";
				   document.getElementById(to+"Country").options[0].selected = true;
				   document.getElementById(to+"State").options[0].selected = true;
				   document.getElementById(to+"District").options[0].selected = true;
				}
			}
			function fillAddressDetailsPT(value,to,from){
				if(value==true){
					document.getElementById(to+"HouseNo").value=document.getElementById(from+"HouseNo").value;
					document.getElementById(to+"Street").value=document.getElementById(from+"Street").value;
					document.getElementById(to+"City").value=document.getElementById(from+"City").value;
					var caCountries = document.getElementById(from+"Country");
					var value = caCountries.options[caCountries.selectedIndex].value;
					document.getElementById(to+"Country").options[caCountries.selectedIndex].selected = true;
					var caStates = document.getElementById(from+"State");
					var stateValue = caStates.options[caStates.selectedIndex].text;
					getStatesandSelect(value,to+'State',stateValue);
					document.getElementById(to+"PinCode").value=document.getElementById(from+"PinCode").value;
					document.getElementById(to+"PhoneNum").value=document.getElementById(from+"PhoneNum").value;
				}else {
					document.getElementById(to+"HouseNo").value="";
					document.getElementById(to+"Street").value="";
					document.getElementById(to+"City").value="";
					document.getElementById(to+"PinCode").value="";
					document.getElementById(to+"PhoneNum").value="";
					document.getElementById(to+"Country").options[0].selected = true;
					document.getElementById(to+"State").options[0].selected = true;
				}
			}
			function fillTemporaryAddressFromCA(flag){
				if(flag==true)
					document.getElementById("taCopyFromPA").checked = false;  
					fillAddressDetails(flag,'temporary','correspondence');
			} 
			function fillTemporaryAddressFromPA(flag){
				if(flag==true){
					document.getElementById("taCopyFromCA").checked = false;
				}
				fillAddressDetailsPT(flag,'temporary','permanent');
			} 
			function fillNextToKinAddressFromCA(flag){
				if(flag==true){
					document.getElementById("kaCopyFromPA").checked = false;
					document.getElementById("kaCopyFromTA").checked = false;
				}
				fillAddressDetails(flag,'nextToKeen','correspondence');
			}
			function fillNextToKinAddressFromPA(flag){
				if(flag==true){
					document.getElementById("kaCopyFromCA").checked = false;
					document.getElementById("kaCopyFromTA").checked = false;
				}
				fillAddressDetailsPT(flag,'nextToKeen','permanent');
			}
			function fillNextToKinAddressFromTA(flag){
				if(flag==true){
					document.getElementById("kaCopyFromPA").checked = false;
					document.getElementById("kaCopyFromCA").checked = false;
				}
				fillAddressDetailsPT(flag,'nextToKeen','temporary');
			}
			function set(target){
				var formStatus=$('#saveForm').validationEngine('validate');
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				if(target=='save'){
					var formStatus=$('#saveForm').validationEngine('validate');	
					if(formStatus) {
						handleButtonClick();
					}
				}
				back=false;
				if(formStatus && (document.getElementById('tempPatChk').checked || document.getElementById('extPatChk').checked)){
					$("#tempPatChk").attr("disabled", false);
					document.getElementById("title").disabled					=	false;
					document.getElementById("firstName").disabled				=	false;
					document.getElementById("gender").disabled					=	false;
					document.getElementById("dateOfBirth").disabled				=	false;
					document.getElementById("ageYear").disabled					=	false;
					document.getElementById("ageMonth").disabled				=	false;
					document.getElementById("ageDays").disabled					=	false;
					document.getElementById("mobile").disabled					=	false;
					document.getElementById("middleName").disabled				=	false;
					document.getElementById("lastName").disabled				=	false;
					document.getElementById("nationality").disabled				=	false;
					document.getElementById("category").disabled				=	false;
					document.getElementById("interPatientType").disabled		=	false;
					document.getElementById("patientSourceId").disabled			=	false;
					document.getElementById("corrPincode").disabled				=	false;
					document.getElementById("corrHsno").disabled				=	false;
					document.getElementById("corrStreet").disabled				=	false;
					document.getElementById("corrCity").disabled				=	false;
					document.getElementById("corrPhone").disabled				=	false;
					document.getElementById("correspondenceCountry").disabled	=	false;
					document.getElementById("correspondenceState").disabled		=	false;
					document.getElementById("correspondenceDistrict").disabled	=	false;
					document.getElementById("alias").disabled					=	false;
					document.getElementById("bloodGroup").disabled				=	false;
					document.getElementById("maritalStatus").disabled			=	false;
					document.getElementById("spouseName").disabled				=	false;
					document.getElementById("fatherName").disabled				=	false;
					document.getElementById("religion").disabled				=	false;
					document.getElementById("motherName").disabled				=	false;
					document.getElementById("language").disabled				=	false;
					document.getElementById("nationality").disabled				=	false;
					document.getElementById("patientCategoryDesc").disabled		=	false;
					document.getElementById("chosenFor").disabled				=	false;
					document.getElementById("secContactNo").disabled			=	false;
					document.getElementById("emgRelationShip").disabled			=	false;
					document.getElementById("cardId").disabled					=	false;
					document.getElementById("emergencyRelDesc").disabled		=	false;
					document.getElementById("occupationDesc").disabled			=	false;
					document.getElementById("email").disabled					=	false;
					document.getElementById("nextToKeenRelationship").disabled	=	false;
					document.getElementById("nextkinName").disabled				=	false;
					document.getElementById("patientSourceEmail").disabled		=	false;
					document.getElementById("patientSourceAddress").disabled	=	false;
					document.getElementById("patientSourceSontactno").disabled	=	false;
					document.getElementById("otherAmbulanceDesc").disabled		=	false;
					document.getElementById("Rtno").disabled					=	false;
					document.getElementById("permanentHouseNo").disabled		=	false;
					document.getElementById("permanentStreet").disabled			=	false;
					document.getElementById("permanentCity").disabled			=	false;
					document.getElementById("permanentCountry").disabled		=	false;
					document.getElementById("permanentState").disabled			=	false;
					document.getElementById("permanentDistrict").disabled		=	false;
					document.getElementById("permanentPinCode").disabled		=	false;
					document.getElementById("permanentPhoneNum").disabled		=	false;
					document.getElementById("emergencyNo").disabled				=	false;
					document.getElementById("patientStatus").disabled			=	false;
				}
				document.saveForm.dispatch.value=target;
				if(target =="reset")
				$("#saveForm").validationEngine("");
			if(formStatus) {
				document.saveForm.submit();
			}
			}
			var buttonClicked = false;
			function handleButtonClick() {
			  if (!buttonClicked) {
				buttonClicked = true; // Set flag to indicate button click
				// Perform your function or action here
				console.log('Button clicked!');
				// Reset the buttonClicked flag after a certain time (ex: 4 seconds)
				setTimeout(function() {
				  buttonClicked = false; // Reset flag after 4 seconds
				}, 4000);
			  }
			}
			
			/* function maritalStatusFun(value) {
				if(value == "Single" || value == "") {
					document.saveForm.spouseName.disabled				=	true;
					document.getElementById("spouseName").disabled		=	true;
				} else {
					document.getElementById("spouseName").disabled		=	false;
				}
			}*/			
			function ambulanceDetailsFun(value) {
				if(value == "chlAmbulance" || value == "") {
					document.saveForm.otherAmbulanceDesc.disabled				=	true;
					document.getElementById("otherAmbulanceDesc").disabled		=	true;
				} else {
					document.getElementById("otherAmbulanceDesc").disabled		=	false;
				}
			}
			
			function displayEmpInfo(value){
				if(value == 1001) {
					document.getElementById('empinfo').style.display	=	'table-row';
				} else {
					document.getElementById('empinfo').style.display	=	'none';
					document.getElementById('employeeId').value			=	"";
					document.getElementById('empployeeRelationship').value	=	"";
				}
				if(value == 1006){
					document.getElementById('authorizeinfo').style.display	=	'table-row';
				}else{
					document.getElementById('authorizeinfo').style.display	=	'none';
					document.getElementById('authEmployeeId').value			=	"";
				}
				if(value == 1003) {
					$('#alias').removeClass("validate[required]");
					$('#alias').addClass("validate[optional]");
					$('.pmd span').remove();		
					document.getElementById("alias").value				=	"";
					document.getElementById("alias").disabled 			= 	true;
				} else {
					$('#alias').addClass("validate[required]");
					$('#alias').removeClass("validate[optional]");
					$('.pmd span').remove();
					$('.pmd').append("<span class='mandatory'>*</span>");
					document.getElementById("alias").disabled 			= 	false;
				}
				if(value == 1009) {
					document.getElementById("authenticate").disabled 			= 	true;
				} else {					
				}
				
				/* if(value==1003) {
					var len	=	document.getElementById("fileTableLength").value;

					for(var i=1;parseInt(i)<=parseInt(len);i++){
						document.getElementById("fileTable").deleteRow(1);
					}
					document.getElementById("fileTableLength").value = 0;			
					$('#add').click();
					document.getElementById('tfile').style.display = 'table-row';	
					document.getElementById('afile').style.display = 'table-row';	
				}else{	
					var len	=	document.getElementById("fileTableLength").value;
					for(var i=0;parseInt(i)<=parseInt(len);i++){
						//document.getElementById("fileTable").deleteRow(0);
					}				
					//document.getElementById('tfile').style.display = "none";
				} */
                if(document.getElementById("category").value==1007||document.getElementById("category").value==1001||document.getElementById("category").value==1002||document.getElementById("category").value==1008||document.getElementById("category").value==1004||document.getElementById("category").value==1005) {
					//document.getElementById('tfile').style.display = 'none';	
					document.getElementById('afile').style.display = 'table-row';	
				}

				/*if(value=='1008'){
					//alert("hi");
					document.getElementById('whiteCardValues').style.display	=	"table-row";
				}else{
					document.getElementById('whiteCardValues').style.display	=	"none";
				}
				if(value=='1030'){
					//alert("hi");
					document.getElementById('employeeIdValues').style.display	=	"table-row";
				}else{
					document.getElementById('employeeIdValues').style.display	=	"none";
				}
				if(value=='1033'){
					$('.pmd').append("<span class='mandatory'>*</span>");
					$('#interPatientType').addClass("validate[required]");					
				}else{
					$('.pmd span').remove();					
					$('#interPatientType').toggleClass("validate[required]");

				}*/
			}
			function paymentDetails(value){
				if(value==1001){
					document.getElementById('chName').style.display='none';
					document.getElementById('cno').style.display='none';
					document.getElementById('appNo').style.display='none';
					document.getElementById('expDt').style.display='none';
					document.getElementById('chequeNeftRnoRow').style.display='none';
					document.getElementById('chequeDateRow').style.display='none';
					document.getElementById('tidRow').style.display='none';
					$('.ban span').remove();
					$('.tan span').remove();
					$('.inv span').remove();
				}else if(value==1004){
					document.getElementById('chequeNeftRnoRow').style.display='table-row';
					document.getElementById('chequeDateRow').style.display='table-row';
					document.getElementById('expDt').style.display='none';
					document.getElementById('appNo').style.display='none';
					document.getElementById('chName').style.display='none';
					document.getElementById('cno').style.display='table-row';
					document.getElementById('tidRow').style.display='none';
					$('.ban span').remove("");
					$('.ban').append("<span class='mandatory'>*</span>");
					$('.tan span').remove();
					$('.inv span').remove();
					//$('#cno').addClass("validate[required]");
					//$('.cno').append("<span class='mandatory'>*</span>");
					//document.getElementById('registrationFee').style.display='table-row';
				}else if(value==1002 || value==1003){
					document.getElementById('chName').style.display='table-row';
					$('.Card_No').css("display","");
					document.getElementById('cno').style.display='table-row';
					document.getElementById('appNo').style.display='table-row';
					document.getElementById('expDt').style.display='table-row';
					document.getElementById('chequeNeftRnoRow').style.display='none';
					document.getElementById('chequeDateRow').style.display='none';
					document.getElementById('tidRow').style.display='table-row';
					$('.ban span').remove();
					$('.ban').append("<span class='mandatory'>*</span>");
					$('.expDt').remove("");
					$('.expDt').append("<span class='mandatory'>*</span>");
					$('.tan span').remove("");
					$('.inv span').remove("");
					//$('.tan').append("<span class='mandatory'>*</span>");
					//$('.inv').append("<span class='mandatory'>*</span>");
				}else if(value==1006){
					document.getElementById('chequeNeftRnoRow').style.display='none';
					document.getElementById('chequeDateRow').style.display='none';
					document.getElementById('expDt').style.display='table-row';
					document.getElementById('appNo').style.display='none';
					document.getElementById('chName').style.display='none';
					document.getElementById('cno').style.display='table-row';
					document.getElementById('tidRow').style.display='table-row';
					$('.ban span').remove("");
					$('.ban').append("<span class='mandatory'>*</span>");
					$('.tan span').remove();
					$('.inv span').remove();
					//$('#cno').addClass("validate[required]");
					//$('.cno').append("<span class='mandatory'>*</span>");
					document.getElementById('registrationFee').style.display='table-row';
				}
				else if(value==1008){
				 document.getElementById('chName').style.display='table-row';
					document.getElementById('cno').style.display='none';
					document.getElementById('appNo').style.display='none';
					$('.Card_No').css("display","none");
					document.getElementById('expDt').style.display='table-row';
					document.getElementById('chequeNeftRnoRow').style.display='none';
					document.getElementById('chequeDateRow').style.display='none';
					document.getElementById('tidRow').style.display='none';
					$('.ban span').remove();
					$('.ban').append("<span class='mandatory'>*</span>");
					$('.expDt').remove("");
					$('.expDt').append("<span class='mandatory'>*</span>");
					$('.tan span').remove("");
					$('.inv span').remove("");
					//$('.tan').append("<span class='mandatory'>*</span>");
					//$('.inv').append("<span class='mandatory'>*</span>");
				}
				else if(value==1009){
				document.getElementById('chName').style.display='table-row';
					document.getElementById('cno').style.display='none';
					document.getElementById('appNo').style.display='none';
					$('.Card_No').css("display","none");
					document.getElementById('expDt').style.display='table-row';
					document.getElementById('chequeNeftRnoRow').style.display='none';
					document.getElementById('chequeDateRow').style.display='none';
					document.getElementById('tidRow').style.display='none';
					$('.ban span').remove();
					$('.ban').append("<span class='mandatory'>*</span>");
					$('.expDt').remove("");
					$('.expDt').append("<span class='mandatory'>*</span>");
					$('.tan span').remove("");
					$('.inv span').remove("");
					//$('.tan').append("<span class='mandatory'>*</span>");
					//$('.inv').append("<span class='mandatory'>*</span>");
				}
					
			}
			//start of venky for Discount
			function discountDetails(){
				if(document.getElementById("rgdiscount").checked){
					document.getElementById('disDetails').style.display='table-row';
					document.getElementById('perDetails').style.display='table-row';
					document.getElementById('netDetails').style.display='table-row';
					document.getElementById('disRemarks').style.display='table-row';
				}else{
					document.getElementById('disDetails').style.display='none';
					document.getElementById('perDetails').style.display='none';
					document.getElementById('netDetails').style.display='none';
					document.getElementById('disRemarks').style.display='none';
					document.getElementById('disAmount').value			=	"";
					document.getElementById('disPerc').value			=	"";
					document.getElementById('netAmount').value			=	"";
					document.getElementById('discountRemarks').value	=	"";
					document.getElementById("save").disabled 	= 	false;
				}
			}
			function getNetTotal(){
				
				var disAmount=	(parseFloat(document.getElementById('disAmount').value)*parseFloat(document.getElementById('disPerc').value))/100;
				if(!isNaN(disAmount) && disAmount != ''){
					document.getElementById('disAmount').value	=	(disAmount).toFixed(2);
					document.getElementById("disAmount").readOnly=true;
					document.getElementById("disPerc").readOnly=true;
					totalAmount();
				}else{
					document.getElementById('disAmount').value	='';
					totalAmount();
				}
			}
			function GetDiscPercentage() { //getting percentage from disc amount
			   var percentage='';
				var totAmount 		= 	document.getElementById('registrationFee').value;
				var discAmt 		= 	document.getElementById('disAmount').value;
				 if(parseFloat(discAmt)<=parseFloat(totAmount)){
					if(totAmount !="" && discAmt!="" ) {
                    percentage=((100)*(discAmt/totAmount)).toFixed(2); 
				    document.getElementById('disPerc').value=parseInt(percentage);  
				    var amt= totAmount-document.getElementById('disAmount').value;
				    document.getElementById('netAmount').value=Math.round(amt).toFixed(2);
				 }else{
					document.getElementById('netAmount').value=Math.round(totAmount).toFixed(2);
				 }
				 }
				 else{
					 document.getElementById('netAmount').value=totAmount;
					 document.getElementById('disPerc').value='';
					 document.getElementById('disAmount').value='';
					 if(discAmt !=""){
					 jQuery.blockUI( { 
							theme:     true, 
							title:    'Patient Registration', 
							message:  'Discount Amount should not be greater than Total Amount', 
							timeout:   3000 
						}); 
					 }
				 }
				
				}
				function validateEmail(value,name) {
					if(value!=""){
					  var validRegex = /\S+@\S+\.\S+/; 
					  if (!value.match(validRegex)) {
						alert("Invalid email address!");
						document.getElementById(name).value="";
					  }
					}
				}
				function GetDiscAmount() { //getting percentageAmount from percentage
					var percentageAmount='';
					var totAmount 		= 	document.getElementById('registrationFee').value;
					var discPerce 		= 	document.getElementById('disPerc').value; 
						if(discPerce <=100){
						if(totAmount !="" && discPerce!="" ) {
						percentageAmount=(((discPerce*totAmount))/100).toFixed(2); 
						document.getElementById('disAmount').value=percentageAmount;  
						var amt= totAmount-document.getElementById('disAmount').value;
						document.getElementById('netAmount').value=Math.round(amt).toFixed(2);
						}
						else{
							document.getElementById('netAmount').value=Math.round(totAmount).toFixed(2);
							}
						}
						else{
							document.getElementById('netAmount').value=totAmount;
							document.getElementById('disAmount').value='';
							document.getElementById('disPerc').value='';
							if(discPerce !=""){
							jQuery.blockUI( { 
							theme:     true, 
							title:    'Patient Registration', 
							message:  'Discount Percentage should not be greater than 100%', 
							timeout:   3000 
							});
							}
						}
				}
			function totalAmount(){
				var disAmount=document.getElementById('disAmount').value;
				var totAmount=document.getElementById('registrationFee').value;
				var totAmount2="";
				if(!isNaN(disAmount) && disAmount != ''){
					totAmount2=totAmount-disAmount;
					document.getElementById('netAmount').value=totAmount2;
				}
				else{
					document.getElementById('netAmount').value=totAmount;
				}
			}
			//end of venky
			function changeTempMand(value){
				var ptype = document.getElementById("patientType").value;
				$('.emd span').remove();
				$('.ms span').remove();
				if(value==1004 ){
				    if(ptype!=1001){
					  $('.amd').append("<span class='mandatory'>*</span>");
					}
					$('.mand').append("<span class='mandatory'>*</span>");
					$('.emd').append("<span class='mandatory'>*</span>");
					 $('.ms span').remove();
					 //$('.md span').remove();
					 
					//$('#maritalStatus').removeClass("validate[required]");
					//$('#maritalStatus').addClass("validate[optional]");
					
					$('#motherName').removeClass("validate[required,custom[onlyLetterSp],maxSize[40]]");
					$('#motherName').addClass("validate[optional,custom[onlyLetterSp],maxSize[40]]");
					
					$('#nationality').removeClass("validate[required]");
					$('#nationality').addClass("validate[optional]");
					
					//$('#occupationDesc').removeClass("validate[required]");
					//$('#occupationDesc').addClass("validate[optional]");
					
					$('#corrHsno').removeClass("validate[required,maxSize[100]]");
					$('#corrHsno').addClass("validate[optional,maxSize[100]]");
					$('#corrStreet').removeClass("validate[required,maxSize[100]]");
					$('#corrStreet').addClass("validate[optional,maxSize[100]]");
					$('#corrCity').removeClass("validate[required,custom[onlyLetterSp],maxSize[40]]");
					$('#corrCity').addClass("validate[optional,custom[onlyLetterSp],maxSize[40]]");
				}else{
					$('.mand span').remove();
					//$('.md span').remove();
					$('.ms').append("<span class='mandatory'>*</span>");
					//$('#maritalStatus').addClass("validate[required]");
					//$('#motherName').addClass("validate[required,custom[onlyLetterSp],maxSize[40]]");
					//  $('#nationality').addClass("validate[required]");
					//$('#occupationDesc').addClass("validate[required]");
				  	$('#corrHsno').addClass("validate[required,maxSize[100]]");
					$('#corrStreet').addClass("validate[required,maxSize[40]]");
					$('#corrCity').addClass("validate[required,custom[onlyLetterSp],maxSize[40]]");
					//$('.emd').append("<span class='mandatory'>*</span>");
			    }
				if(value!=1004){		
					$('#nationality').removeClass("validate[required]");
					$('#nationality').addClass("validate[optional]");						
					//$('#emergencyNo').removeClass("validate[required,custom[integer],minSize[10],maxSize[15]]");
				//	$('#emergencyNo').addClass("validate[optional,custom[integer],minSize[10],maxSize[15]]");
					$('#corrHsno').removeClass("validate[required,maxSize[100]]");
					$('#corrHsno').addClass("validate[optional,maxSize[100]]");
					$('#corrStreet').removeClass("validate[required,maxSize[100]]");
					$('#corrStreet').addClass("validate[optional,maxSize[100]]");
					$('#corrCity').removeClass("validate[required,custom[onlyLetterSp],maxSize[40]]");
					$('#corrCity').addClass("validate[optional,custom[onlyLetterSp],maxSize[40]]");
				}
			}
			          
			function changeMandatory(value){
				if(value==1002){
                     $('.amd span').remove();
					$('.emd span').remove();
					$('.ms span').remove();
					$('.md span').remove();
					$('.amd').append("<span class='mandatory'>*</span>");
					$('#ageYear').addClass("validate[required]");				
					//$('#title').toggleClass("validate[required]");
					//$('#firstName').removeClass("validate[required,custom[onlyLetterSp],maxSize[40]]");
					//$('#firstName').addClass("validate[optional,custom[onlyLetterSp],maxSize[40]]");
					//$('#lastName').removeClass("validate[required,custom[onlyLetterSp],maxSize[40]]");
					//$('#lastName').addClass("validate[optional,custom[onlyLetterSp],maxSize[40]]");
					//$('#dateOfBirth').toggleClass("validate[required,custom[custdate]]");
					//$('#dateOfBirth').removeClass("validate[required,custom[custdate],past[now]] text-input datepicker");
					//$('#dateOfBirth').addClass("validate[optional,custom[custdate],past[now]] text-input datepicker");
					//$('#language').toggleClass("validate[optional]");
					$('#language').removeClass("validate[optional]");
					$('#language').addClass("validate[optional]");
					$('#nationality').removeClass("validate[required]");
					$('#nationality').addClass("validate[optional]");
					//$('#nationality').toggleClass("validate[required]");
					$('#mobile').removeClass("validate[required,custom[integer],maxSize[15]]");
					$('#mobile').addClass("validate[optional,custom[integer],maxSize[15]]");
					$('#corrHsno').removeClass("validate[required,maxSize[100]]");
					$('#corrHsno').addClass("validate[optional,maxSize[100]]");
					$('#corrStreet').removeClass("validate[required,maxSize[100]]");
					$('#corrStreet').addClass("validate[optional,maxSize[100]]");
					$('#corrCity').removeClass("validate[required,custom[onlyLetterSp],maxSize[40]]");
					$('#corrCity').addClass("validate[optional,custom[onlyLetterSp],maxSize[40]]");
					//$('#corrCity').addClass("validate[optional,maxSize[40]]");
					//$('#correspondenceCountry').toggleClass("validate[required]");
					//$('#correspondenceState').toggleClass("validate[required]");
					//$('#correspondenceDistrict').toggleClass("validate[required]");
					$('#registrationFee').toggleClass("validate[required]");
					$('.emd').append("<span class='mandatory'>*</span>");
					//$('#emergencyNo').removeClass("validate[required,custom[integer],minSize[10],maxSize[15]]");
				//	$('#emergencyNo').addClass("validate[required,custom[integer],minSize[10],maxSize[15]]");
					//$('#occupationDesc').addClass("validate[optional]");
					//$('#occupationDesc').removeClass("validate[required]");
					//$('#insuranceCompanyId').toggleClass("validate[required]");
					//$('#patientSourceId').toggleClass("validate[required]");
					$('#bloodGroup').removeClass("validate[optional]");
					$('#bloodGroup').addClass("validate[optional]");
					//$('#corrPincode').removeClass("validate[required,custom[onlyNumbers, minSize[6],maxSize[6]]]");
					//$('#corrPincode').addClass("validate[optional,custom[onlyNumbers, minSize[6],maxSize[6]]]");
					$('#email').removeClass("validate[optional]");
					$('#email').addClass("validate[optional,custom[email]]");
					$('#chosenFor').removeClass("validate[optional]");
					$('#chosenFor').addClass("validate[optional]");
					//$('.mandatory').css({ color:red;font-size:14px;font-weight:700;font-family:Calibri;display:none; });
					//document.getElementById('patientId').disabled=true;
					//$('#maritalStatus').removeClass("validate[required]");
					//$('#maritalStatus').addClass("validate[optional]");
					//$('#motherName').removeClass("validate[optional,custom[onlyLetterSp],maxSize[40]]");
					//$('#motherName').addClass("validate[optional,custom[onlyLetterSp],maxSize[40]]");
				}else{
					$('.amd span').remove();
					$('.emd span').remove();
					$('#ageYear').toggleClass("validate[required]");
					$('.ms span').remove();
					  $('.md span').remove();
					$('.md').append("<span class='mandatory'>*</span>");
					$('.emd').append("<span class='mandatory'>*</span>");
					$('.ms').append("<span class='mandatory'>*</span>");
					$('#title').addClass("validate[required]");
					//$('#firstName').addClass("validate[required,custom[onlyLetterSp],maxSize[40]]");
					//$('#lastName').addClass("validate[required,custom[onlyLetterSp],maxSize[40]]");
					//$('dateOfBirth').addClass("validate[required,custom[custdate],past[now]] text-input datepicker");
					$('#motherName').addClass("validate[optional]");
					$('#language').addClass("validate[optional]");
					$('#nationality').removeClass("validate[optional]");
					$('#nationality').addClass("validate[required]");
					$('#mobile').addClass("validate[required,custom[integer],maxSize[15]]");
					$('#corrHsno').removeClass("validate[optional,maxSize[100]]");
					$('#corrHsno').addClass("validate[required,maxSize[100]]");
					$('#corrStreet').removeClass("validate[optional,maxSize[100]]");
					$('#corrStreet').addClass("validate[required,maxSize[100]]");
					$('#corrCity').removeClass("validate[optional,custom[onlyLetterSp],maxSize[40]]");
					$('#corrCity').addClass("validate[required,custom[onlyLetterSp],maxSize[40]]");
					//$('#correspondenceCountry').addClass("validate[required]");
					//$('#correspondenceState').addClass("validate[required]");
					//$('#correspondenceDistrict').addClass("validate[required]");
					$('#registrationFee').addClass("validate[required]");
					//$('#emergencyNo').addClass("validate[required,custom[integer],minSize[10],maxSize[15]]");
					//$('#emergencyNo').removeClass("validate[optional,custom[integer],minSize[10],maxSize[15]]");
					//$('#insuranceCompanyId').addClass("validate[required]");
					//$('#insuranceCompanyId').removeClass("validate[required]");
					//$('#patientSourceId').addClass("validate[required]");
					//$('#occupationDesc').addClass("validate[required]");
					//$('#occupationDesc').removeClass("validate[optional]");
					$('#bloodGroup').addClass("validate[optional]");
					$('#bloodGroup').removeClass("validate[optional]");
					//$('#corrPincode').removeClass("validate[required,custom[onlyNumbers, minSize[6],maxSize[6]]]");
					//$('#corrPincode').addClass("validate[optional,custom[onlyNumbers, minSize[6],maxSize[6]]]");
					$('#email').removeClass("validate[optional,custom[email]]");
					$('#email').addClass("validate[optional,custom[email]]");
					$('#chosenFor').removeClass("validate[optional]");
					$('#chosenFor').addClass("validate[optional]");
					//$('.mandatory').css({ color:red;font-size:14px;font-weight:700;font-family:Calibri;});
				}
			}
				
			function printPatient() {
				var patTyp=document.getElementById("printPatientId").value;
				var ptype=patTyp.substring(0,3);
				if(ptype!="EXT" && ptype!="TMP"){
					var queryString 	= 	"";	 
					var pid				= 	document.getElementById("printPatientId").value;	 
					queryString 		= 	queryString +"patientId="+pid+"&";   
					MM_openBrWindow('patientDetailsPrint.jsp?'+queryString,'','width=750,height=900');	
				}
			}
			
			function printPatientDetails() {
				var queryString 	= 	"";	 
				var pid				= 	document.getElementById("printPatientId").value;	 
				queryString 		= 	queryString +"patientId="+pid+"&";   
				MM_openBrWindow('patientInfoPrint.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
			}
			
			function receipt(receiptNo) {
				var queryString 	= 	"";	
				var pid				= 	document.getElementById("printPatientId").value;	 
				queryString 		= 	queryString +"patientId="+pid+"&receiptNo="+receiptNo;   
				MM_openBrWindow('receipt.jsp?'+queryString,'','width=750,height=900');	  
			}
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			
			function internationalPaientFunc(){
				document.getElementById('chName').style.display='none';
				document.getElementById('cno').style.display='none';
				document.getElementById('appNo').style.display='none';
				document.getElementById('expDt').style.display='none';
				document.getElementById('chequeNeftRnoRow').style.display='none';
				document.getElementById('chequeDateRow').style.display='none';
				document.getElementById('tidRow').style.display='none';
				$('.ban span').remove();
				$('.tan span').remove();
				$('.inv span').remove();
			}
						
			window.onload = function() {//alert("===window====");
				closeWin();
				//loadValues();

		<%		if(request.getAttribute("patientId")!=null){
				String patId=(String)request.getAttribute("patientId");%>
					document.getElementById("printPatientId").value='<%=patId%>';
		<%		}if(request.getAttribute("paymentDone") != null) {
					String receptNo=(String)request.getAttribute("paymentDone").toString();%>
					receipt('<%=receptNo%>');
		<%		}
				if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status"); 
					if(request.getAttribute("update")!=null){%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'PATIENT REGISTRATION', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}else{
						if(request.getAttribute("patientId")!=null){%>	
								$('<div></div>').appendTo('body')
									.html('<div><h5><%=status%> <br> Do you want to print details?</h5></div>')
									.dialog({
										modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
										width: 'auto', resizable: false,
										buttons: {
											Close: function () {
												$(this).dialog("close");
											},
											Encounter: function () {
												printPatient();
												//printPatientDetails();
												document.saveForm.dispatch.value	=	'episodeRedirect';
												$("#saveForm")[0].submit();
												$(this).dialog("close");
											},
											Print: function () {
												printPatient();
												//printPatientDetails();
												$(this).dialog("close");
											}
										},
										close: function (event, ui) {
											$(this).remove();
										}
									});
					<%	}else{%>
							jQuery.blockUI({ 
								theme:     true, 
								title:    'PATIENT REGISTRATION', 
								message:  '<%=status%>', 
								timeout:   2000 
							});
				 <% 	}
					}%>
				<%}  	%>
				
				  wrapr.init();
		  loadCreatePage();
		  loadVerifyPage();
				
			}
			
			function stickerr() {
				var queryString 	= 	"";	
				var pid				= 	document.getElementById("printPatientId").value;			
				queryString 		= 	queryString +"patientId="+pid;   
				MM_openBrWindow('patRegisterSticker.jsp?'+queryString,'','width=250,height=200');	  
			}
			function loadValues(){
				$("select[name='patientStatus'] option[value='Active']").attr("selected", true);
				//addFileRows();
				document.getElementById("alias").disabled 			= 	true;
				document.getElementById("spouseName").disabled		=	true;
				
 //debugger;

			<% 	long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				String currentDate					=	sdf.format(resultdate);
				Double netPay						=0.0;
				if(request.getAttribute("patbean")!=null){
					form =(PatientDetailsTbl)request.getAttribute("patbean");
					System.out.print("====="+form.getAbhaNumber());
					System.out.print("===="+form.getAbhaAddress());
					
					%>
					
					//document.getElementById("verifyAbhaBtn").style.display = 'none';
					//document.getElementById("createAbha").style.display = 'none';
				//	document.getElementById("patListBtn").style.display = 'none';
					<%				
					if(form.getMasterPatientcategoryTbl()!=null){%>
						displayEmpInfo('<%=form.getMasterPatientcategoryTbl().getPatientCategoryId()%>');
			<%		}
				if(form.getAbhaAddress()!=null){%>
						document.getElementById("abhaId").value='<%=form.getAbhaAddress()%>'
						document.getElementById("abhaId").readOnly=true;
					<%}else{%>
					document.getElementById("abhaId").value='';
					<%}if(form.getAbhaNumber()!=null){%>
						document.getElementById("abhaAddress1").value='<%=form.getAbhaNumber()%>'
						document.getElementById("abhaAddress1").readOnly=true;
						
						//Rahiman start Added code 
						$("#abhaId").addClass('pointerEvents');
						$("#abhaAddress1").addClass('pointerEvents');
						$("#firstName").addClass('pointerEvents');
						$("#middleName").addClass('pointerEvents');
						$("#lastName").addClass('pointerEvents'); $('#gender').addClass('pointerEvents');
						$('#title').addClass('pointerEvents');
						$("#email").addClass('pointerEvents');
						$("#mobile").addClass('pointerEvents');
						$("#dateOfBirth").addClass('pointerEvents');
						$("#ageYear").addClass('pointerEvents');
						$("#ageMonth").addClass('pointerEvents');
						$("#ageDays").addClass('pointerEvents');
						
						document.getElementById('ageYear').readOnly = true;
						document.getElementById('ageMonth').readOnly = true;
						document.getElementById('ageDays').readOnly = true;
						//Rahiman end Added code 
						
					<%}else{%>
					document.getElementById("abhaId").value='';
					
					<%}%>
					document.getElementById("printPatientId").value='<%=form.getPatientId()%>';
					document.getElementById("patientId").value='<%=form.getPatientId()%>';
				  var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+document.getElementById("patientId").value+'.jpg', true);
			     request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{  
			            document.getElementById('imagePath').style.display='block';
						document.getElementById("imagePath").innerHTML                =        '<img  id="photoCard"  src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+document.getElementById("patientId").value+'.jpg" alt="Photo" height="80" width="80">';
				 } else {
				 
				}
			  }
				 document.getElementById('statId').style.display             =   'table-row';
					document.getElementById('payd').style.display   			=	'none';
					document.getElementById('paym').style.display				=	'none';
					document.getElementById('radDis').style.display				=	'none';
					document.getElementById('ramt').style.display				=	'none';
			<%		if(form.getFirstName()!=null){%>
						document.getElementById("firstName").value='<%=form.getFirstName()%>';
						$('#deptIdAttending').removeClass("validate[required]");
						$('#consultingDoctorAttending').removeClass("validate[required]");
						$(".onloadRemove").css("display", "none")
							//document.getElementById("firstName").readOnly = true;
						
			<%		}else{%>
						document.getElementById("firstName").value='';
			<%		}if(form.getAadharCard()!=null){%>
						document.getElementById("aadharNumber").value='<%=form.getAadharCard()%>'
			<%		}else{%>
						document.getElementById("aadharNumber").value='';
			
			<%		}if(form.getMiddleName()!=null){%>
						document.getElementById("middleName").value='<%=form.getMiddleName()%>'
							//document.getElementById("middleName").readOnly = true;
			<%		}else{%>
						document.getElementById("middleName").value='';
			<%		}if(form.getLastName()!=null){%>
						document.getElementById("lastName").value='<%=form.getLastName()%>'
							//document.getElementById("lastName").readOnly = true;
			<%		}else{%>
						document.getElementById("lastName").value='';
			<%		}if(form.getAlias()!=null){%>
						document.getElementById("alias").value='<%=form.getAlias()%>'
			<%		}else{%>
						document.getElementById("alias").value='';
			<%		}if(form.getSpouseName()!=null){%>
						document.getElementById("spouseName").value='<%=form.getSpouseName()%>'
			<%		}else{%>
						document.getElementById("spouseName").value='';
			<%		}if(form.getFatherName()!=null){%>
						document.getElementById("fatherName").value='<%=form.getFatherName()%>'
			<%		}else{%>
						document.getElementById("fatherName").value='';
			<%		}if(form.getMotherName()!=null){%>
						document.getElementById("motherName").value='<%=form.getMotherName()%>'
			<%		}else{%>
						document.getElementById("motherName").value='';
			<%		}if(form.getMobile()!=null){%>
						document.getElementById("mobile").value='<%=form.getMobile()%>'
			<%		}else{%>
						document.getElementById("mobile").value='';
			<%		}if(form.getEmail()!=null){%>
						document.getElementById("email").value='<%=form.getEmail()%>'
			<%		}else{%>
						document.getElementById("email").value='';
			<%		}if(form.getCorrHsno()!=null){%>
						document.getElementById("corrHsno").value='<%=form.getCorrHsno()%>'
			<%		}else{%>
						document.getElementById("corrHsno").value='';
			<%		}if(form.getCorrStreet()!=null){%>
						document.getElementById("corrStreet").value='<%=form.getCorrStreet()%>'
			<%		}else{%>
						document.getElementById("corrStreet").value='';
			<%		}if(form.getCorrCity()!=null){%>
						document.getElementById("corrCity").value='<%=form.getCorrCity()%>'
			<%		}else{%>
						document.getElementById("corrCity").value='';
			<%		}if(form.getCorrPhone()!=null){%>
						document.getElementById("corrPhone").value='<%=form.getCorrPhone()%>'
			<%		}else{%>
						document.getElementById("corrPhone").value='';
			<%		}if(form.getCorrPincode()!=null){%>
						document.getElementById("corrPincode").value='<%=form.getCorrPincode()%>'
			<%		}else{%>
						document.getElementById("corrPincode").value='';
			<%		}if(form.getNextkinName()!=null){%>
						document.getElementById("nextkinName").value='<%=form.getNextkinName()%>';
			<%		}else{%>
						document.getElementById("nextkinName").value='';
			<%		}if(form.getEmployeeStatus()!=null){%>
						document.getElementById("employeeStatus").value='<%=form.getEmployeeStatus()%>';
			<%		}if(form.getRegistrationFee()!=null){%>
						document.getElementById("registrationFee").value='<%=form.getRegistrationFee()%>'
			<%		}else{%>
						document.getElementById("registrationFee").value='0';
			<%		}if(form.getCardHolderName()!=null){%>
						document.getElementById("cardHolderName").value='<%=form.getCardHolderName()%>';
			<%		}else{%>
						document.getElementById("cardHolderName").value=''
			<%		}if(form.getCradNo()!=null){%>
						document.getElementById("cradNo").value='<%=form.getCradNo()%>';
			<%		}else{%>
						document.getElementById("cradNo").value=''
			<%		}if(form.getApprovalNo()!=null){%>
						document.getElementById("approvalNo").value='<%=form.getApprovalNo()%>'
			<%		}else{%>
						document.getElementById("approvalNo").value=''
			<%		}if(form.getCardType()!=null){%>
						$("select[name='cardType'] option[value='<%=form.getCardType()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='cardType'] option[value='']").attr("selected", true);
			<%		}if(form.getBankName()!=null){%>
						$("select[name='bankName'] option[value='<%=form.getBankName()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='bankName'] option[value='']").attr("selected", true);
			<%		}if(form.getBatchNo()!=null){%>
						document.getElementById("batchNo").value='<%=form.getBatchNo()%>'
			<%		}else{%>
						document.getElementById("batchNo").value=''
			<%		}if(form.getExpiryDate()!=null){%>
						document.getElementById("expiryDate").value='<%=form.getExpiryDate()%>'
			<%		}else{%>
						document.getElementById("expiryDate").value=''
			<%		}if(form.getEmergencyNo()!=null){%>
						$('#emergencyNo').val('<%=form.getEmergencyNo()%>');
			<%		}else{%>
						$('#emergencyNo').val('');
			<%		}if(form.getEmergencyRelDesc() != null) { 	
			            String emergencyRelDesc=form.getEmergencyRelDesc().replaceAll("[\r]", "").replaceAll("[\n]", "").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
							%>
						var emergencyRelDescVar= '<%=emergencyRelDesc%>';
						var ss2="'";							
						while(emergencyRelDescVar.indexOf('>>111>>') != -1){
							emergencyRelDescVar = emergencyRelDescVar.replace('>>111>>',ss2 );
						}
						document.getElementById("emergencyRelDesc").value = emergencyRelDescVar;
			<%		}else{%>
						$('#emergencyRelDesc').val('');
			<%		}if(form.getSecContactNo()!=null){%>
						$('#secContactNo').val('<%=form.getSecContactNo()%>');
			<%		}else{%>
						$('#secContactNo').val('');
			<%		}if(form.getOccupationDesc()!=null){%>
						$('#occupationDesc').val('<%=form.getOccupationDesc()%>');
			<%		}else{%>
						$('#occupationDesc').val('');
			<%		}if(form.getPatientCategoryDesc() != null) { 	
			            String patientCategoryDesc=form.getPatientCategoryDesc().replaceAll("[\r]", "").replaceAll("[\n]", "").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
							%>
						var patientCategoryDescVar= '<%=patientCategoryDesc%>';
						var ss2="'";							
						while(patientCategoryDescVar.indexOf('>>111>>') != -1){
							patientCategoryDescVar = patientCategoryDescVar.replace('>>111>>',ss2 );
						}
						document.getElementById("patientCategoryDesc").value = patientCategoryDescVar;
			<%		}else{%>
						$('#patientCategoryDesc').val('');
			<%		}if(form.getPatientSourceName()!=null){%>
						$('#patientSourceName').val('<%=form.getPatientSourceName()%>');
			<%		}else{%>
						$('#patientSourceName').val('');
			<%		}if(form.getRtNo()!=null){%>
						document.getElementById("Rtno").value='<%=form.getRtNo()%>'
			<%		}else{%>
						document.getElementById("Rtno").value='';
			<%		}if(form.getPatientSourceEmail()!=null){
						String patientSourceEmail="";
						patientSourceEmail=form.getPatientSourceEmail().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var patientSourceEmail = "<%=patientSourceEmail%>";
						patientSourceEmail = patientSourceEmail.replace(/<br\/>/g, '\n');
						document.getElementById("patientSourceEmail").value = patientSourceEmail;
			<%		}else{%>
						$('#patientSourceEmail').val('');
			<%		}if(form.getPatientSourceAddress() != null) { 	
			            String patientSourceAddress=form.getPatientSourceAddress().replaceAll("[\r]", "").replaceAll("[\n]", "").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
							%>
						var patientSourceAddressVar= '<%=patientSourceAddress%>';
						var ss2="'";							
						while(patientSourceAddressVar.indexOf('>>111>>') != -1){
							patientSourceAddressVar = patientSourceAddressVar.replace('>>111>>',ss2 );
						}
						document.getElementById("patientSourceAddress").value = patientSourceAddressVar;	
			<%		}else{%>
						$('#patientSourceAddress').val('');
			<%		}if(form.getPatientSourceSontactno()!=null){%>
						$('#patientSourceSontactno').val('<%=form.getPatientSourceSontactno()%>');
			<%		}else{%>
						$('#patientSourceSontactno').val('');
			<%		}if(form.getDueFlag()!=null && form.getDueFlag()==1){
						if(form.getDiscAmount()!=null && form.getDiscAmount()>0){
						netPay=form.getRegistrationFee()-form.getDiscAmount();
					}else{
						netPay=form.getRegistrationFee();
					}%>
					$('<div></div>').appendTo('body')
						.html('<div><h6><br> Registration Amount is due Rs'+<%=netPay%>+'/-</h6></div>')
						.dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: 'auto', resizable: false,
							buttons: {
								ok: function () {
									$(this).dialog("close");
								}
							},
							close: function (event, ui) {
								$(this).remove();
							}
						});
					$('#dueFlag').val('true');
					document.getElementById('pay').style.display='table-row';
			<%		}if(form.getAuthenticatedBy()!=null){%>
						$('#authenticatedBy').val('<%=form.getAuthenticatedBy()%>');
			<%		}else{%>
						$('#authenticatedBy').val('');
			<%		}if(form.getDiscAmount()!=null && form.getDiscAmount()>0){%>
						$('#disAmountDue').val('<%=form.getDiscAmount()%>');
			<%		}else{%>
						$('#disAmountDue').val('');
			<%		}if(form.getOtherAmbulanceDesc()!=null){%>
						$('#otherAmbulanceDesc').val('<%=form.getOtherAmbulanceDesc()%>');
						document.getElementById("otherAmbulanceDesc").disabled=false;
			<%		}else{%>
						$('#otherAmbulanceDesc').val('');
			<%		}if(form.getMasterNationalityTbl()!=null){%>
						$("select[name='nationality'] option[value='<%=form.getMasterNationalityTbl().getNationalityId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='nationality'] option[value='']").attr("selected", true);
			<%		}
					if(form.getMasterPatientcategoryTbl()!=null ){%>
						$("select[name='category'] option[value='<%=form.getMasterPatientcategoryTbl().getPatientCategoryId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='category'] option[value='1003']").attr("selected", true);
			<%		}if(form.getMasterPatientcategoryTbl()!=null ){%>
						if(document.getElementById('category').value != 1009) {
							$("#category option[value='1009']").attr("disabled","disabled");
						} else {
							$("#category option[value='"+document.getElementById("category").value+"']").attr("selected","selected");
							$("#category option[value!='"+document.getElementById("category").value+"']").attr("disabled","disabled");
							$("#category option[value='1003']").attr("disabled","disabled");
						}
			<%		}
					if(form.getMasterPatientcategoryTbl().getPatientCategoryId()==1003){%>
						//$("#fileTable").remove();
						document.getElementById('ufile').style.display = 'none';
						document.getElementById('tfile').style.display = 'none';
						document.getElementById('afile').style.display = 'none';
						document.getElementById("fileTableLength").value = 0;
						//internationalPaientFunc();
					<%}
					if(form.getMasterGenderTbl()!=null){%>
						$("select[name='gender'] option[value='<%=form.getMasterGenderTbl().getGenderId()%>']").attr("selected", true);
			     <%}else{%>
						$("select[name='gender'] option[value='']").attr("selected", true);
			     <%} if(form.getMasterDepartmentTbl()!=null){%>
				        $("#deptIdAttending option[value='<%=form.getMasterDepartmentTbl().getDeptId()%>']").attr("selected",true);
			            <%} if(form.getEmpDetailsTbl()!=null){%>
				        $("#consultingDoctorAttending option[value='<%=form.getEmpDetailsTbl().getEmployeeId()%>']").attr("selected",true);
			            <%}
						if(form.getMasterTitleTbl()!=null){ 
			             if(form.getMasterTitleTbl().getTitleId()==1008 || form.getMasterTitleTbl().getTitleId()==1009){%>
						 $("#babyDOB").show(); 
						 <%if(form.getBabyBirthTime()!=null){%>
						 $('#babyBirthTime').val('<%=form.getBabyBirthTime()%>');
						 <%}if(form.getMotherId()!=null){%>
						  $('#motherId').val('<%=form.getMotherId()%>');
						 <%  }}	%>
			
						$("select[name='title'] option[value='<%=form.getMasterTitleTbl().getTitleId()%>']").attr("selected", true);
						
						 
						
			<%		}else{%>
						$("select[name='title'] option[value='']").attr("selected", true);
			<%		}if(form.getMasterBloodGroupTbl()!=null){%>
						$("select[name='bloodGroup'] option[value='<%=form.getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='bloodGroup'] option[value='']").attr("selected", true);
			<%		}if(form.getMaritalStatus()!=null){%>
						$("select[name='maritalStatus'] option[value='<%=form.getMaritalStatus()%>']").attr("selected", true);
			<%		}else {%>
						$("select[name='maritalStatus'] option[value='']").attr("selected", true);
			<%		}if(form.getMasterReligionTbl()!=null){%>
						$("select[name='religion'] option[value='<%=form.getMasterReligionTbl().getReligionId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='religion'] option[value='']").attr("selected", true);
			<%		}if(form.getMasterInsuranceCompanyTbl()!=null){%>
						$("select[name='insuranceCompanyId'] option[value='<%=form.getMasterInsuranceCompanyTbl().getInsuranceCompanyId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='insuranceCompanyId'] option[value='']").attr("selected", true);
			<%		}if(form.getMasterPatientSourceTbl()!=null){%>
						$("select[name='patientSourceId'] option[value='<%=form.getMasterPatientSourceTbl().getPatientSourceId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='patientSourceId'] option[value='1']").attr("selected", true);
			<%		}if(form.getMasterDistrictTbl()!=null){%>
						$("select[name='correspondenceDistrict'] option[value='<%=form.getMasterDistrictTbl().getDistrictId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='correspondenceDistrict'] option[value='']").attr("selected", true);
			<%		}if(form.getMasterCardTbl()!=null){%>
						$("select[name='cardId'] option[value='<%=form.getMasterCardTbl().getCardId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='cardId'] option[value='']").attr("selected", true);
			<%		}if(form.getMasterRelationTbl()!=null){%>
						$("select[name='emgRelationShip'] option[value='<%=form.getMasterRelationTbl().getRelationId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='emgRelationShip'] option[value='']").attr("selected", true);
			<%		}if(form.getMasterInterPatCategoryTbl()!=null){%>
						$("select[name='interPatientType'] option[value='<%=form.getMasterInterPatCategoryTbl().getInterPatCategoryId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='interPatientType'] option[value='']").attr("selected", true);
			<%		}if(form.getMaritalStatus()!=null){%>
						$("select[name='maritalStatus'] option[value='<%=form.getMaritalStatus()%>']").attr("selected", true);
						maritalStatusFun('<%=form.getMaritalStatus()%>');
			<%		}else{%>
						$("select[name='maritalStatus'] option[value='']").attr("selected", true);
			<%		}if(form.getOccupationDesc()!=null){%>
						$('#occupationDesc').val('<%=form.getOccupationDesc()%>');
			<%		}else{%>
						$('#occupationDesc').val('');
			<%		}if(form.getAmbulanceDetails()!=null){%>
						$("select[name='ambulanceDetails'] option[value='<%=form.getAmbulanceDetails()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='ambulanceDetails'] option[value='']").attr("selected", true);
					/* Newly Added */
			<%		}if(form.getPatientStatus()!=null){%>
						$("select[name='patientStatus'] option[value='<%=form.getPatientStatus()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='patientStatus'] option[value='']").attr("selected", true);
			<%		}if(form.getRemarks() != null) { 	
			            String remarks=form.getRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
							%>
						var remarksVar= '<%=remarks%>';
						var ss2="'";							
						while(remarksVar.indexOf('>>111>>') != -1){
							remarksVar = remarksVar.replace('>>111>>',ss2 );
						}
						document.getElementById("remarks").value = remarksVar;
			<%		}else{%>
						$('#remarks').val('');
			<%		}if(form.getChosenFor()!=null){%>
						$("select[name='chosenFor'] option[value='<%=form.getChosenFor()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='chosenFor'] option[value='']").attr("selected", true);
			<%		}if(form.getMasterPatientTypeTbl()!=null){
						if(form.getMasterPatientTypeTbl().getPatientTypeId()==1001){%>
								changeMandatory("1001");
			<%			}else{%>
							changeMandatory("1002");
			<%			}
					}
					if(form.getMasterPaymentModeTbl()!=null){
						String val=form.getMasterPaymentModeTbl().getPaymentModeDesc();%>
						if('<%=val%>'=='Cash'){
							//document.getElementById("cash").checked	=	true;
						}else if('<%=val%>'=='Debit Card'){
							//document.getElementById("debitCard").checked	=	true;
							document.getElementById('chName').style.display='table-row';
							document.getElementById('cno').style.display='table-row';
							document.getElementById('appNo').style.display='table-row';
							document.getElementById('expDt').style.display='table-row';
						}else if('<%=val%>'=='Credit Card'){
							//document.getElementById("creditCard").checked	=	true;
							document.getElementById('chName').style.display='table-row';
							document.getElementById('cno').style.display='table-row';
							document.getElementById('appNo').style.display='table-row';
							document.getElementById('expDt').style.display='table-row';
						}
						else if('<%=val%>'=='CHEQUE'){
							//document.getElementById("creditCard").checked	=	true;
							document.getElementById('chequeNeftRnoRow').style.display='table-row';
							document.getElementById('chequeDateRow').style.display='table-row';
							document.getElementById('expDt').style.display='table-row';
							document.getElementById('bankName').style.display='table-row';
							document.getElementById('registrationFee').style.display='table-row';
						}
			<%		} if(form.getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(form.getPhotoIdCard());%>
						document.getElementById('imagePath').style.display='block';
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			<%		}if(form.getMasterPatientcategoryTbl().getPatientCategoryId()==1001){%>
						displayEmpInfo(1001);
			<%		}if(form.getTemporaryPatientTbl()!=null){%>
						$('#temporaryPatient').val('<%=form.getTemporaryPatientTbl().getTempPatientId()%>');
			<%		}else{%>
						$('#temporaryPatient').val('');
			<%		}if(form.getExtPatientId()!=null && !form.getExtPatientId().equals("")){%>
						$('#externalPatient').val('<%=form.getExtPatientId()%>');
			<%		}else{%>
						$('#externalPatient').val('');
			<%		}
				}else{%> 
					paymentDetails(1001);
			<%	}
				Hashtable per		=	null;
				if(session.getAttribute("permission")!=null){
					per				=	(Hashtable)session.getAttribute("permission");
					if(per.containsKey(1001)){
						RoleAssignmentItemsTbl r	=	(RoleAssignmentItemsTbl)per.get(1001);
						if(r.getMasterPermission()==1){%>
							//document.getElementById("newCategory").disabled=false;
		<%				}
						if(request.getAttribute("buttonText") != null) {
							if(r.getUpdatePermission()==1){	%>
								document.getElementById("update").disabled=false;
		<%					}
						}else{
							if(r.getCreatePremission()==1){	%>
								document.getElementById("save").disabled=false;
		<%					}
						}
					}
				}
				if(request.getAttribute("patPerbean")!=null){
					perForm =(PermanentAddressTbl)request.getAttribute("patPerbean");
					if(perForm.getPerHsno()!=null){%>
						document.getElementById('permanentHouseNo').value='<%=perForm.getPerHsno()%>';
				<%	}if(perForm.getPerStreet()!=null){%>
						document.getElementById('permanentStreet').value='<%=perForm.getPerStreet()%>';
				<%	}if(perForm.getPerCity()!=null){%>
						document.getElementById('permanentCity').value='<%=perForm.getPerCity()%>';
				<%	}if(perForm.getPerPincode()!=null){%>
						document.getElementById('permanentPinCode').value='<%=perForm.getPerPincode()%>';
				<%	}if(perForm.getPerPhone()!=null){%>
						document.getElementById('permanentPhoneNum').value='<%=perForm.getPerPhone()%>';
				<%	}if(perForm.getPermanentAddressId()!=null){%>
						document.getElementById('permanentAddressId').value='<%=perForm.getPermanentAddressId()%>';
				<%	}
				}
				HttpSession sessionPatient=request.getSession(false);
				if(sessionPatient.getAttribute("patbean")!=null){
					sessionPatient.setAttribute("patbean",null);
				}
				if(sessionPatient.getAttribute("ListOfPatients")!=null){
					sessionPatient.setAttribute("ListOfPatients",null);
				}
				if(form.getDob()!=null && !form.getDob().equals("") ){
					Date db = form.getDob();
					String dob=util.convertDateFormat(db);%>
					findAgeFromDOBForUpdate('<%=dob%>','ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');
					document.getElementById("dateOfBirth").value='<%=dob%>';
		<%		}if(form.getEstimatedAge()!=null && form.getEstimatedAge()==1){%>
					document.getElementById("estimatedAge").value='estimated';
		<%		}
				if(form.getHeight()!=null){
					int centi = form.getHeight(); %>
					calculateFeetInchesFromCms('<%=centi%>');
		<%		}	
				if(form.getWeight()!=null){
					int kgs = form.getWeight(); %>
					calculatePounds('<%=kgs%>');
		<%		}	
				if(request.getAttribute("PrintPatientId")!=null){
					String id = request.getAttribute("PrintPatientId").toString(); %>
					printFile('<%=id%>');
		<%		}if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {	%>
							document.getElementById('tempPatChk').disabled=true;
							document.getElementById('authenticate').style.display='none';
							var patTyp=document.getElementById("patientId").value;
							var ptype=patTyp.substring(0,3);
							if(ptype=="EXT" || ptype=="TMP"){
								document.getElementById('imagePath').style.display='none';
								
							}
		<%				}
					}if(form.getIsMigreated()!=null){%> 
						document.getElementById("isMigreated").value='<%=form.getIsMigreated()%>';
						
				<%	}else{%>
					document.getElementById("isMigreated").value='0'
					
				<%}%>
			}
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			
			function viewHistory(){
				var value=document.getElementById('patientId').value;
				window.open('changeHistory.jsp?name=Patient ID&id='+value+'&tableName=patient_details_tbl','127','width=500,height=300')
			}
			var wind=""; 
			function printFile(patientId){
				wind = window.open("Prints/PatientReport"+patientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				// window.print("Prints/PatientReport"+patientId+".pdf");
				wind.window.focus();
			}
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			function setTitle(value){var titleList = document.getElementById("title");
				var titleValue = document.getElementById("title").value;
				if(titleValue!=1005 && titleValue!=1009 && titleValue!=1010 && titleValue!=1011 && titleValue!=1012 && titleValue!=1013 && titleValue!=1014 && titleValue!=1015 ){
					//modified by sagar
					 var title;
					if(value==1001)
						title =1001;
					else if(value=="")
						title ="";
					else
						title =1004;   
					for(var i=0;i<titleList.options.length;i++){
						if(titleList.options[i].value==title){
							titleList.options[i].selected = true;
						}
					}
				}
			}

function  notRegisteredPatient(){
//console.log("hii"+'<%=request.getAttribute("abdmbean")%>');
<%if(request.getAttribute("abdmbean")!=null){
form1 = (ABDMSharedProfileDetailsTbl)request.getAttribute("abdmbean");%>

<%if(form1.getAbhaAddress()!=null){%>
document.getElementById("abhaId").value='<%=form1.getAbhaAddress()%>'
document.getElementById("abhaId").readOnly=true;
<%}%>
<%if(form1.getAbhaNumber()!=null){%>
document.getElementById("abhaAddress1").value='<%=form1.getAbhaNumber()%>'
document.getElementById("abhaAddress1").readOnly=true;
						//Rahiman start Added code 
						$("#abhaId").addClass('pointerEvents');
						$("#abhaAddress1").addClass('pointerEvents');
						$("#firstName").addClass('pointerEvents');
						$("#middleName").addClass('pointerEvents');
						$("#lastName").addClass('pointerEvents'); $('#gender').addClass('pointerEvents');
						$('#title').addClass('pointerEvents');
						$("#email").addClass('pointerEvents');
						$("#mobile").addClass('pointerEvents');
						document.getElementById("dateOfBirth").style.pointerEvents = "none";
						$("#dateOfBirth").addClass('pointerEvents');
						$("#ageYear").addClass('pointerEvents');
						$("#ageMonth").addClass('pointerEvents');
						$("#ageDays").addClass('pointerEvents');
						
						document.getElementById('ageYear').readOnly = true;
						document.getElementById('ageMonth').readOnly = true;
						document.getElementById('ageDays').readOnly = true;
						//Rahiman end Added code 
<%}%>
<%if(form1.getName()!=null){%>
var nameSplit = '<%=form1.getName()%>'
var nameSplit1 = nameSplit.split(' ');
if(nameSplit1.length == 2){
document.getElementById("firstName").value=nameSplit1[0];
document.getElementById("lastName").value=nameSplit1[1];
}else if(nameSplit1.length == 3){
document.getElementById("firstName").value=nameSplit1[0];
document.getElementById("middleName").value=nameSplit1[1];
document.getElementById("lastName").value=nameSplit1[2];
}else{

}
//document.getElementById("firstName").value
<%}%>
<%if(form1.getGender()!=null){%>
if ('<%=form1.getGender()%>' == "Female") {
        $("#gender option[value='1002']").attr("selected", true);
        $("#title option[value='1004']").attr("selected", true);
        $('#gender').addClass('pointerEvents');
        $('#title').addClass('pointerEvents');
    } else if ('<%=form1.getGender()%>' == "Male") {
        $("#gender option[value='1001']").attr("selected", true);
        $("#title option[value='1001']").attr("selected", true);
        $('#gender').addClass('pointerEvents');
        $('#title').addClass('pointerEvents');
    } else {
    }
<%}%>
<%if(form1.getDob()!=null){%>
//var dateOfDay = profile.dayOfBirth;
var dateFull = '<%=form1.getDob()%>';
dateFull = dateFull.split("-").reverse().join("/");
 $("#dateOfBirth").val(dateFull);
if(document.getElementById('dateOfBirth').value != null){
findAgeFromDOBForUpdate(dateFull,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');
document.getElementById("dateOfBirth").style.pointerEvents = "none";
document.getElementById('ageYear').readOnly = true;
document.getElementById('ageMonth').readOnly = true;
document.getElementById('ageDays').readOnly = true;
};
<%}%>
<%if(form1.getMobile()!=null){%>
document.getElementById("mobile").value='<%=form1.getMobile()%>'
document.getElementById("mobile").readOnly=true;
<%}%>
<%if(form1.getPincode()!=null){%>
document.getElementById("corrPincode").value='<%=form1.getPincode()%>'
document.getElementById("permanentPinCode").value='<%=form1.getPincode()%>'
getCorrPincode()
getPermPincode();
<%}%>



<%}%>

}

			$(document).ready(function() {
				//alert("=============doc===========");
				loadValues();
notRegisteredPatient();
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				
				$('.emd').append("<span class='mandatory'>*</span>");
				$('#tmpChk').hide();
				$('#extChk').hide();
                $('#babyDOB').hide();	
				$('#language option[value=1003]').attr('selected','selected');
				$("#deptIdAttending option[value='1525']").hide();
			
            });				
					
			$('#pay').live('click', function (event) {
				var patId=$("#patientId").val();
				var payMode =$('[name=paymentMode]').val();
				var cardHolName = $("#cardHolderName").val();
				var cradNo = $("#cradNo").val();
				var regFee = $("#registrationFee").val();
				var disAmountDue = $("#disAmountDue").val();
				var patCatId =$('[name=category]').val();
				var jqxhr = $.post("ajaxAction.do?dispatch=savePaymentForRegistration", {type: "data", payMode:payMode,cardHolName:cardHolName,cradNo:cradNo,regFee:regFee,patCatId:patCatId,patId:patId,disAmountDue:disAmountDue,success: function (data){} })
							.done(function(responseText) { 
								if(responseText == "success") {
									jQuery.blockUI( {
										theme:     true,
										title:    'Patient Registration',
										message:  'Payment succesfully done',
										timeout:   2000
									});
									document.getElementById('dueFlag').value="";
									document.getElementById('pay').style.display='none';
								} else {
									jQuery.blockUI( {
										theme:     true,
										title:    'Patient Registration',
										message:  'Payment Failed',
										timeout:   2000
									});
								}
							})			
			});
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#tempPatientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchTemporaryPatients",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 500
						});					
						},		
					select: function( event, ui ) {
						$( "#tempPatientId" ).val( ui.item.id);
						$( "#temporaryPatient" ).val( ui.item.id);
						$( "#firstName" ).val( ui.item.name);
						$( "#dateOfBirth" ).val( ui.item.dob);
						document.getElementById("title").disabled		=	true;
						document.getElementById("firstName").disabled	=	true;
						document.getElementById("gender").disabled		=	true;
						document.getElementById("dateOfBirth").disabled	=	true;
						document.getElementById("ageYear").disabled		=	true;
						document.getElementById("ageMonth").disabled	=	true;
						document.getElementById("ageDays").disabled		=	true;
						document.getElementById("mobile").disabled		=	true;
						findAgeFromDOB(ui.item.dob,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');
						$( "#mobile" ).val( ui.item.mobile);
						$("select[name='gender'] option[value='"+ui.item.genderId+"']").attr("selected", true);
						setTitle(ui.item.genderId);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							$( "#temporaryPatient" ).val("");
							$( "#tempPatientId" ).val('');
							$( "#firstName" ).val('');
							$( "#dateOfBirth" ).val('');
							$( "#babyBirthTime" ).value('');
							$( "#mobile" ).val('');
							$( "#setViewBabyDOB").val('');
							$("select[name='gender'] option[value='']").attr("selected", true);
							return false;
						}else{
							document.getElementById("tempPatientId").readOnly=true;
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.dob + "-" + item.gender + "-" + item.mobile+" </a>" )
					.appendTo( ul );											
				};
				
				$('#patResetBtn').live('click', function (event) { 
					$( "#tempPatientId" ).val('');
					$( "#firstName" ).val('');
					$( "#dateOfBirth" ).val('');
					$( "#babyBirthTime" ).val('');
					$( "#mobile" ).val('');
					$("select[name='gender'] option[value='']").attr("selected", true);
					$("select[name='title'] option[value='']").attr("selected", true);
					$( "#ageYear" ).val('');
					$( "#ageMonth" ).val('');
					$( "#ageDays" ).val('');
					document.getElementById("tempPatientId").readOnly=false;
					document.getElementById("title").disabled		=	false;
					document.getElementById("firstName").disabled	=	false;
					document.getElementById("gender").disabled		=	false;
					document.getElementById("dateOfBirth").disabled	=	false;
					document.getElementById("ageYear").disabled		=	false;
					document.getElementById("ageMonth").disabled	=	false;
					document.getElementById("ageDays").disabled		=	false;
					document.getElementById("mobile").disabled		=	false;
				});
				$('#tempPatChk').live('click', function (event) { 
					if(document.getElementById('tempPatChk').checked){
						$('#tempPatientId').addClass("validate[required]");
						$("#saveForm").validationEngine();
						$('#tmpChk').show();
						//$('#tempPatChk').parent().addClass('md');
						//$('.md span').remove();
						//$('.md').append("<span class='mandatory'>*</span>");
						document.getElementById('tempPatientId').disabled=false;
						document.getElementById('patResetBtn').disabled=false;
						$("#extPatChk").attr("disabled", true);
					}
					else{
						$('#tmpChk').hide();
						$('#tempPatientId').removeClass("validate[required]");
						document.getElementById('tempPatientId').disabled=true;
						document.getElementById('patResetBtn').disabled=true;
						if(document.getElementById('tempPatientId') != null && document.getElementById('tempPatientId').value != ""){
						$( "#tempPatientId" ).val('');
						$( "#firstName" ).val('');
						$( "#lastName").val('');
						$( "#dateOfBirth" ).val('');
						$( "#babyBirthTime" ).val('');
						$( "#mobile" ).val('');
						$("select[name='gender'] option[value='']").attr("selected", true);
						$("select[name='title'] option[value='']").attr("selected", true);
						$( "#ageYear" ).val('');
						$( "#ageMonth" ).val('');
						$( "#ageDays" ).val('');
						}
						document.getElementById("tempPatientId").disabled=false;
						document.getElementById("title").disabled		=	false;
						document.getElementById("firstName").disabled	=	false;
						document.getElementById("gender").disabled		=	false;
						document.getElementById("dateOfBirth").disabled	=	false;
						document.getElementById("ageYear").disabled		=	false;
						document.getElementById("ageMonth").disabled	=	false;
						document.getElementById("ageDays").disabled		=	false;
						document.getElementById("mobile").disabled		=	false;
						document.getElementById("tempPatientId").disabled=false;
						$("#extPatChk").removeAttr("disabled");
					}
				});
			});
			
			//Temp/External to permanent
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#extPatientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchExtPatients",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 500
						});					
						},		
						select: function( event, ui ) {
						$( "#extPatientId" ).val(ui.item.id);
						$( "#externalPatient" ).val(ui.item.id);
						$( "#firstName" ).val(ui.item.fname);
						$( "#middleName" ).val(ui.item.midname);
						$( "#lastName" ).val(ui.item.lname);
						$( "#alias" ).val(ui.item.aliasName);
						$("select[name='gender'] option[value='"+ui.item.genderId+"']").attr("selected", true);
						setTitle(ui.item.genderId);
						$( "#bloodGroup" ).val( ui.item.bloodId);
						$( "#dateOfBirth" ).val( ui.item.dob);
						//findAgeFromDOB(ui.item.dob,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');
						$( "#maritalStatus" ).val(ui.item.matStatus);
						maritalStatusFun(ui.item.matStatus);
						$( "#spouseName" ).val( ui.item.spouseName);
						$( "#fatherName" ).val( ui.item.fatName);
						$( "#religion" ).val( ui.item.religious);
						$( "#motherName" ).val( ui.item.mthrName);
						$( "#language" ).val( ui.item.lang);
						$( "#nationality" ).val( ui.item.nationality);
						$( "#patientCategoryDesc" ).val( ui.item.patCatDesc);
						//$( "#category" ).val('');
						//$("select[name='category'] option[value='"+ui.item.patCatogory+"']").attr("selected", true);
						$("select[name='category'] option[value='1009']").attr("selected", false);
						$("select[name='category'] option[value='1003']").attr("selected", true);
						//	displayEmpInfo(ui.item.patCatogory);
						//$("select[name='category'] option[value='']").attr("selected", true);
						$( "#chosenFor").val(ui.item.chosenFor);
						$( "#interPatientType").val(ui.item.interPatientType);
						$( "#secContactNo" ).val( ui.item.secContactNo);
						$( "#mobile" ).val( ui.item.mobile);
						$( "#emgRelationShip").val(ui.item.emgRelationShip);
						$( "#emergencyNo" ).val( ui.item.emergencyNo);
						$( "#cardId" ).val( ui.item.cardId);
						$( "#emergencyRelDesc" ).val( ui.item.emergencyRelDesc);
						$( "#occupationDesc" ).val(ui.item.occupationDesc);
						$( "#email" ).val( ui.item.email);
						$( "#nextToKeenRelationship" ).val(ui.item.nextToKeenRelationship);
						$( "#nextkinName").val(ui.item.nextkinName);
						$( "#patientSourceName").val(ui.item.patientSourceName);
						$( "#patientSourceId").val(ui.item.patientSourceId);
						patSource(document.getElementById("patientSourceId").value);
						$( "#patientSourceEmail").val(ui.item.patientSourceEmail);
						$( "#patientSourceAddress").val(ui.item.patientSourceAddress);
						$( "#insuranceCompanyId").val('');
						$( "#patientSourceSontactno").val(ui.item.patientSourceContactno);
						$("select[name='ambulanceDetails'] option[value='"+ui.item.ambulanceDetails+"']").attr("selected", true);
							ambulanceDetailsFun(ui.item.ambulanceDetails);
						$( "#otherAmbulanceDesc").val(ui.item.othetAmbulanceDetails);	
						$( "#Rtno").val(ui.item.Rtno);		
						$( "#corrHsno" ).val(ui.item.corrHsno);
						$( "#corrStreet" ).val(ui.item.corrStreet);
						$( "#corrCity" ).val(ui.item.corrCity);
						$( "#corrPhone" ).val(ui.item.corrPhone);
						$( "#corrPincode" ).val(ui.item.corrPincode);
						$( "#correspondenceCountry" ).val(ui.item.correspondenceCountry);
						getStatesForExtPatientId(ui.item.correspondenceCountry,'correspondenceState');
						$( "#correspondenceState" ).val(ui.item.correspondenceState);
						$("select[name='correspondenceState'] option[value='"+ui.item.correspondenceState+"']").attr("selected", true);
						getDistrictsForExtPatientId(ui.item.correspondenceState,'correspondenceDistrict');
						$( "#correspondenceDistrict" ).val(ui.item.correspondenceDistrict);
						$( "#permanentHouseNo" ).val(ui.item.permanentHouseNo);
						$( "#permanentStreet" ).val(ui.item.permanentStreet);
						$( "#permanentCity" ).val(ui.item.permanentCity);
						$( "#permanentCountry" ).val(ui.item.permanentCountry);
						getStatesForExtPatientId(ui.item.permanentCountry,'permanentState');
						$( "#permanentState" ).val(ui.item.permanentState);
						$("select[name='permanentState'] option[value='"+ui.item.permanentState+"']").attr("selected", true);
						getDistrictsForExtPatientId(ui.item.permanentState,'permanentDistrict');
						$( "#permanentDistrict" ).val(ui.item.permanentDistrict);
						$( "#permanentPinCode" ).val(ui.item.permanentPinCode);
						$( "#permanentPhoneNum" ).val(ui.item.permanentPhoneNum);
						/* document.getElementById("title").disabled					=	true;
						document.getElementById("firstName").disabled				=	true;
						document.getElementById("gender").disabled					=	true;
						document.getElementById("dateOfBirth").disabled				=	true;
						document.getElementById("ageYear").disabled					=	true;
						document.getElementById("ageMonth").disabled				=	true;
						document.getElementById("ageDays").disabled					=	true;
						document.getElementById("mobile").disabled					=	true;
						document.getElementById("middleName").disabled				=	true;
						document.getElementById("lastName").disabled				=	true;
						document.getElementById("nationality").disabled				=	true;
						document.getElementById("category").disabled				=	true;
						document.getElementById("interPatientType").disabled		=	true;
						document.getElementById("patientSourceId").disabled			=	true;
						document.getElementById("corrPincode").disabled				=	true;
						document.getElementById("corrHsno").disabled				=	true;
						document.getElementById("corrStreet").disabled				=	true;
						document.getElementById("corrCity").disabled				=	true;
						document.getElementById("corrPhone").disabled				=	true;
						document.getElementById("correspondenceCountry").disabled	=	true;
						document.getElementById("correspondenceState").disabled		=	true;
						document.getElementById("correspondenceDistrict").disabled	=	true;
						document.getElementById("alias").disabled					=	true;
						document.getElementById("bloodGroup").disabled				=	true;
						document.getElementById("maritalStatus").disabled			=	true;
						document.getElementById("spouseName").disabled				=	true;
						document.getElementById("fatherName").disabled				=	true;
						document.getElementById("religion").disabled				=	true;
						document.getElementById("motherName").disabled				=	true;
						document.getElementById("language").disabled				=	true;
						document.getElementById("nationality").disabled				=	true;
						document.getElementById("patientCategoryDesc").disabled		=	true;
						document.getElementById("chosenFor").disabled				=	true;
						document.getElementById("secContactNo").disabled			=	true;
						document.getElementById("emgRelationShip").disabled			=	true;
						document.getElementById("cardId").disabled					=	true;
						document.getElementById("emergencyRelDesc").disabled		=	true;
						document.getElementById("occupationDesc").disabled			=	true;
						document.getElementById("email").disabled					=	true;
						document.getElementById("nextToKeenRelationship").disabled	=	true;
						document.getElementById("nextkinName").disabled				=	true;
						document.getElementById("patientSourceEmail").disabled		=	true;
						document.getElementById("patientSourceAddress").disabled	=	true;
						document.getElementById("patientSourceSontactno").disabled	=	true;
						document.getElementById("otherAmbulanceDesc").disabled		=	true;
						document.getElementById("Rtno").disabled					=	true;
						document.getElementById("permanentHouseNo").disabled		=	true;
						document.getElementById("permanentStreet").disabled			=	true;
						document.getElementById("permanentCity").disabled			=	true;
						document.getElementById("permanentCountry").disabled		=	true;
						document.getElementById("permanentState").disabled			=	true;
						document.getElementById("permanentDistrict").disabled		=	true;
						document.getElementById("permanentPinCode").disabled		=	true;
						document.getElementById("permanentPhoneNum").disabled		=	true;
						document.getElementById("emergencyNo").disabled				=	true;
						document.getElementById("patientStatus").disabled			=	true; */
						changeMandatory(ui.item.patientTypeId);
						photoIdentity(ui.item.patPhotoIdentity);
						findAgeFromDOB(ui.item.dob,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							$( "#extPatientId" ).val('');
							$( "#externalPatient" ).val('');
							$( "#firstName").val('');
							$( "#middleName").val('');
							$( "#lastName").val('');
							$( "#alias").val('');
							$("select[name='gender'] option[value='']").attr("selected", true);
							$("select[name='title'] option[value='']").attr("selected", true);
							$( "#bloodGroup").val('');
							$( "#dateOfBirth").val('');
							$( "#babyBirthTime").val('');
							$( "#ageYear" ).val('');
							$( "#ageMonth" ).val('');
							$( "#ageDays" ).val('');
							$( "#maritalStatus").val('');
							$( "#spouseName").val('');
							$( "#fatherName").val('');
							$( "#religion" ).val('');
							$( "#motherName" ).val('');
							$( "#language" ).val('');
							$( "#nationality" ).val('');
							$( "#patientCategoryDesc" ).val('');
							$("select[name='category'] option[value='']").attr("disabled", false);
							$( "#category" ).val('');
							$( "#chosenFor").val('');
							$( "#interPatientType").val('');
							$( "#secContactNo" ).val('');
							$( "#mobile" ).val('');
							$( "#emgRelationShip").val('');
							$( "#emergencyNo" ).val('');
							$( "#cardId" ).val('');
							$( "#emergencyRelDesc" ).val('');
							$( "#occupationDesc" ).val('');
							$( "#email" ).val('');
							$( "#nextToKeenRelationship" ).val('');
							$( "#nextkinName").val('');
							$( "#patientSourceName").val('');
							$( "#patientSourceId").val('');
							$( "#patientSourceEmail").val('');
							$( "#patientSourceAddress").val('');
							$( "#insuranceCompanyId").val('');
							$( "#patientSourceSontactno").val('');
							$("select[name='ambulanceDetails'] option[value='']").attr("selected", true);
							$( "#Rtno").val('');
							$( "#corrHsno" ).val('');
							$( "#corrStreet" ).val('');
							$( "#corrCity" ).val('');
							$( "#corrPhone" ).val('');
							$( "#corrPincode" ).val('');
							$( "#correspondenceCountry" ).val('');
							$( "#correspondenceState" ).val('');
							$( "#correspondenceDistrict" ).val('');
							$( "#permanentHouseNo" ).val('');
							$( "#permanentStreet" ).val('');
							$( "#permanentCity" ).val('');
							$( "#permanentCountry" ).val('');
							$( "#permanentState" ).val('');
							$("select[name='permanentState'] option[value='']").attr("selected", true);
							$( "#permanentDistrict" ).val('');
							$( "#permanentPinCode" ).val('');
							$( "#permanentPhoneNum" ).val('');
							return false;
						}else{
							document.getElementById("extPatientId").readOnly=true;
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
					.append( "<a>" + item.id + "-" + item.fname + "-" + item.dob + "-" + item.gender + "-" + item.mobile+" </a>" )
					.appendTo( ul );											
				};
				
				$('#extPatResetBtn').live('click', function (event) { 
					$( "#extPatientId" ).val('');
					$( "#externalPatient" ).val('');
					$( "#firstName").val('');
					$( "#middleName").val('');
					$( "#lastName").val('');
					$( "#alias").val('');
					$("select[name='category'] option[value='']").attr("disabled", false);
					$("select[name='gender'] option[value='']").attr("selected", true);
					$("select[name='title'] option[value='']").attr("selected", true);
					$( "#bloodGroup").val('');
					$( "#dateOfBirth").val('');
					$( "#babyBirthTime").val('');
					$( "#ageYear" ).val('');
					$( "#ageMonth" ).val('');
					$( "#ageDays" ).val('');
					$( "#maritalStatus").val('');
					$( "#spouseName").val('');
					$( "#fatherName").val('');
					$( "#religion" ).val('');
					$( "#motherName" ).val('');
					$( "#language" ).val('');
					$( "#nationality" ).val('');
					$( "#patientCategoryDesc" ).val('');	
					$( "#category" ).val('');
					$( "#chosenFor").val('');
					$( "#interPatientType").val('');
					$( "#secContactNo" ).val('');
					$( "#mobile" ).val('');
					$( "#emgRelationShip").val('');
					$( "#emergencyNo" ).val('');
					$( "#cardId" ).val('');
					$( "#emergencyRelDesc" ).val('');
					$( "#occupationDesc" ).val('');
					$( "#email" ).val('');
					$( "#nextToKeenRelationship" ).val('');
					$( "#nextkinName").val('');
					$( "#patientSourceName").val('');
					$( "#patientSourceId").val('');
					$( "#patientSourceEmail").val('');
					$( "#patientSourceAddress").val('');
					$( "#insuranceCompanyId").val('');
					$( "#patientSourceSontactno").val('');
					$("select[name='ambulanceDetails'] option[value='']").attr("selected", true);
					$( "#Rtno").val('');
					$( "#corrHsno" ).val('');
					$( "#corrStreet" ).val('');
					$( "#corrCity" ).val('');
					$( "#corrPhone" ).val('');
					$( "#corrPincode" ).val('');
					$( "#correspondenceCountry" ).val('');
					$( "#correspondenceState" ).val('');
					$( "#correspondenceDistrict" ).val('');
					$( "#permanentHouseNo" ).val('');
					$( "#permanentStreet" ).val('');
					$( "#permanentCity" ).val('');
					$( "#permanentCountry" ).val('');
					$( "#permanentState" ).val('');
					$("select[name='permanentState'] option[value='']").attr("selected", true);
					$( "#permanentDistrict" ).val('');
					$( "#permanentPinCode" ).val('');
					$( "#permanentPhoneNum" ).val('');
					document.getElementById("extPatientId").readOnly=false;
					document.getElementById("title").disabled					=	false;
					document.getElementById("firstName").disabled				=	false;
					document.getElementById("gender").disabled					=	false;
					document.getElementById("dateOfBirth").disabled				=	false;
					document.getElementById("ageYear").disabled					=	false;
					document.getElementById("ageMonth").disabled				=	false;
					document.getElementById("ageDays").disabled					=	false;
					document.getElementById("mobile").disabled					=	false;
					document.getElementById("middleName").disabled				=	false;
					document.getElementById("lastName").disabled				=	false;
					document.getElementById("nationality").disabled				=	false;
					document.getElementById("category").disabled				=	false;
					document.getElementById("interPatientType").disabled		=	false;
					document.getElementById("patientSourceId").disabled			=	false;
					document.getElementById("corrPincode").disabled				=	false;
					document.getElementById("corrHsno").disabled				=	false;
					document.getElementById("corrStreet").disabled				=	false;
					document.getElementById("corrCity").disabled				=	false;
					document.getElementById("corrPhone").disabled				=	false;
					document.getElementById("correspondenceCountry").disabled	=	false;
					document.getElementById("correspondenceState").disabled		=	false;
					document.getElementById("correspondenceDistrict").disabled	=	false;
					document.getElementById("alias").disabled					=	false;
					document.getElementById("bloodGroup").disabled				=	false;
					document.getElementById("maritalStatus").disabled			=	false;
					document.getElementById("spouseName").disabled				=	false;
					document.getElementById("fatherName").disabled				=	false;
					document.getElementById("religion").disabled				=	false;
					document.getElementById("motherName").disabled				=	false;
					document.getElementById("language").disabled				=	false;
					document.getElementById("nationality").disabled				=	false;
					document.getElementById("patientCategoryDesc").disabled		=	false;
					document.getElementById("chosenFor").disabled				=	false;
					document.getElementById("secContactNo").disabled			=	false;
					document.getElementById("emgRelationShip").disabled			=	false;
					document.getElementById("cardId").disabled					=	false;
					document.getElementById("emergencyRelDesc").disabled		=	false;
					document.getElementById("occupationDesc").disabled			=	false;
					document.getElementById("email").disabled					=	false;
					document.getElementById("nextToKeenRelationship").disabled	=	false;
					document.getElementById("nextkinName").disabled				=	false;
					document.getElementById("patientSourceEmail").disabled		=	false;
					document.getElementById("patientSourceAddress").disabled	=	false;
					document.getElementById("patientSourceSontactno").disabled	=	false;
					document.getElementById("otherAmbulanceDesc").disabled		=	false;
					document.getElementById("Rtno").disabled					=	false;
					document.getElementById("permanentHouseNo").disabled		=	false;
					document.getElementById("permanentStreet").disabled			=	false;
					document.getElementById("permanentCity").disabled			=	false;
					document.getElementById("permanentCountry").disabled		=	false;
					document.getElementById("permanentState").disabled			=	false;
					document.getElementById("permanentDistrict").disabled		=	false;
					document.getElementById("permanentPinCode").disabled		=	false;
					document.getElementById("permanentPhoneNum").disabled		=	false;
					document.getElementById("emergencyNo").disabled				=	false;
					document.getElementById("patientStatus").disabled			=	false;
				});
				$('#extPatChk').live('click', function (event) { 
					if(document.getElementById('extPatChk').checked){
						$('#extPatientId').addClass("validate[required]");
						$("#saveForm").validationEngine();
						$('#extChk').show();
						document.getElementById('extPatientId').disabled=false;
						document.getElementById('extPatResetBtn').disabled=false;
						$("#tempPatChk").attr("disabled", true);
						
					}else{
						$('#extChk').hide();
						$('#extPatientId').removeClass("validate[required]");
						document.getElementById('extPatientId').disabled=true;
						document.getElementById('extPatResetBtn').disabled=true;
						if(document.getElementById("extPatientId")!=null && document.getElementById("extPatientId").value!=""){
						$( "#extPatientId" ).val('');
						$( "#externalPatient" ).val('');
						$("select[name='category'] option[value='']").attr("disabled", false);
						$( "#category" ).val('');
						$( "#firstName").val('');
						$( "#middleName").val('');
						$( "#lastName").val('');
						$( "#alias").val('');
						$("select[name='gender'] option[value='']").attr("selected", true);
						$("select[name='title'] option[value='']").attr("selected", true);
						$( "#bloodGroup").val('');
						$( "#dateOfBirth").val('');
						$( "#babyBirthTime").val('');
						$( "#ageYear" ).val('');
						$( "#ageMonth" ).val('');
						$( "#ageDays" ).val('');
						$( "#maritalStatus").val('');
						$( "#spouseName").val('');
						$( "#fatherName").val('');
						$( "#religion" ).val('');
						$( "#motherName" ).val('');
						$( "#language" ).val('');
						$( "#nationality" ).val('');
						$( "#patientCategoryDesc" ).val('');
						$( "#chosenFor").val('');
						$( "#interPatientType").val('');
						$( "#secContactNo" ).val('');
						$( "#mobile" ).val('');
						$( "#emgRelationShip").val('');
						$( "#emergencyNo" ).val('');
						$( "#cardId" ).val('');
						$( "#emergencyRelDesc" ).val('');
						$( "#occupationDesc" ).val('');
						$( "#email" ).val('');
						$( "#nextToKeenRelationship" ).val('');
						$( "#nextkinName").val('');
						$( "#patientSourceName").val('');
						$( "#patientSourceId").val('');
						$( "#patientSourceEmail").val('');
						$( "#patientSourceAddress").val('');
						$( "#insuranceCompanyId").val('');
						$( "#patientSourceSontactno").val('');
						$("select[name='ambulanceDetails'] option[value='']").attr("selected", true);
						$( "#Rtno").val('');
						$( "#corrHsno" ).val('');
						$( "#corrStreet" ).val('');
						$( "#corrCity" ).val('');
						$( "#corrPhone" ).val('');
						$( "#corrPincode" ).val('');
						$( "#correspondenceCountry" ).val('');
						$( "#correspondenceState" ).val('');
						$( "#correspondenceDistrict" ).val('');
						$( "#permanentHouseNo" ).val('');
						$( "#permanentStreet" ).val('');
						$( "#permanentCity" ).val('');
						$( "#permanentCountry" ).val('');
						$( "#permanentState" ).val('');
						$("select[name='permanentState'] option[value='']").attr("selected", true);
						$( "#permanentDistrict" ).val('');
						$( "#permanentPinCode" ).val('');
						$( "#permanentPhoneNum" ).val('');
						}
						document.getElementById("extPatientId").readOnly=false;
						$("#tempPatChk").removeAttr("disabled");
						
						document.getElementById("title").disabled					=	false;
						document.getElementById("firstName").disabled				=	false;
						document.getElementById("gender").disabled					=	false;
						document.getElementById("dateOfBirth").disabled				=	false;
						document.getElementById("ageYear").disabled					=	false;
						document.getElementById("ageMonth").disabled				=	false;
						document.getElementById("ageDays").disabled					=	false;
						document.getElementById("mobile").disabled					=	false;
						document.getElementById("middleName").disabled				=	false;
						document.getElementById("lastName").disabled				=	false;
						document.getElementById("nationality").disabled				=	false;
						document.getElementById("category").disabled				=	false;
						document.getElementById("interPatientType").disabled		=	false;
						document.getElementById("patientSourceId").disabled			=	false;
						document.getElementById("corrPincode").disabled				=	false;
						document.getElementById("corrHsno").disabled				=	false;
						document.getElementById("corrStreet").disabled				=	false;
						document.getElementById("corrCity").disabled				=	false;
						document.getElementById("corrPhone").disabled				=	false;
						document.getElementById("correspondenceCountry").disabled	=	false;
						document.getElementById("correspondenceState").disabled		=	false;
						document.getElementById("correspondenceDistrict").disabled	=	false;
						document.getElementById("alias").disabled					=	false;
						document.getElementById("bloodGroup").disabled				=	false;
						document.getElementById("maritalStatus").disabled			=	false;
						document.getElementById("spouseName").disabled				=	false;
						document.getElementById("fatherName").disabled				=	false;
						document.getElementById("religion").disabled				=	false;
						document.getElementById("motherName").disabled				=	false;
						document.getElementById("language").disabled				=	false;
						document.getElementById("nationality").disabled				=	false;
						document.getElementById("patientCategoryDesc").disabled		=	false;
						document.getElementById("chosenFor").disabled				=	false;
						document.getElementById("secContactNo").disabled			=	false;
						document.getElementById("emgRelationShip").disabled			=	false;
						document.getElementById("cardId").disabled					=	false;
						document.getElementById("emergencyRelDesc").disabled		=	false;
						document.getElementById("occupationDesc").disabled			=	false;
						document.getElementById("email").disabled					=	false;
						document.getElementById("nextToKeenRelationship").disabled	=	false;
						document.getElementById("nextkinName").disabled				=	false;
						document.getElementById("patientSourceEmail").disabled		=	false;
						document.getElementById("patientSourceAddress").disabled	=	false;
						document.getElementById("patientSourceSontactno").disabled	=	false;
						document.getElementById("otherAmbulanceDesc").disabled		=	false;
						document.getElementById("Rtno").disabled					=	false;
						document.getElementById("permanentHouseNo").disabled		=	false;
						document.getElementById("permanentStreet").disabled			=	false;
						document.getElementById("permanentCity").disabled			=	false;
						document.getElementById("permanentCountry").disabled		=	false;
						document.getElementById("permanentState").disabled			=	false;
						document.getElementById("permanentDistrict").disabled		=	false;
						document.getElementById("permanentPinCode").disabled		=	false;
						document.getElementById("permanentPhoneNum").disabled		=	false;
						document.getElementById("emergencyNo").disabled				=	false;
						document.getElementById("patientStatus").disabled			=	false;
					}
				});
			});
			
			function addFileRows() {
				var mlastRow	=	document.getElementById('fileTable').rows.length;
				var tbl 		= 	document.getElementById('fileTable');
				var lastRow 	= 	tbl.rows.length;
				var iteration 	= 	lastRow-1;
				var row 		= 	tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder');
				if(mlastRow==0) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('S.No.');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Card Details');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Document Number');
					cell3.appendChild(textNode);
					var cell4 = row.insertCell(3);
					var textNode = document.createTextNode('Issue Date');
					cell4.appendChild(textNode);
					var cell5 = row.insertCell(4);
					var textNode = document.createTextNode('Expiry date');
					cell5.appendChild(textNode);
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Duration Of Stay');
					cell5.appendChild(textNode);
					var cell6 = row.insertCell(6);
					var textNode = document.createTextNode('Upload');
					cell6.appendChild(textNode);
					var cell7 = row.insertCell(7);
					var textNode = document.createTextNode('Delete');
					cell7.appendChild(textNode);
					var iteration = 0;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('fileTableLength').value=iteration+1;
				if(mlastRow>=0) {
					var cell0 = row.insertCell(0);
					var el0=document.createElement("div");
					el0.id="sno"+iteration;
					el0.name="sno"+iteration;
					var textNode = document.createTextNode(iteration+1);
					el0.appendChild(textNode);
					cell0.appendChild(el0);
					
					var cell1 = row.insertCell(1);
					var el1 = document.createElement('select');
					el1.name = 'documentDetail' + iteration;
					el1.id = 'documentDetail' + iteration;
					el1.onchange = function(){ myMethod(this.value,iteration);}
					el1.className	=	'input_field_mdropdown validate[required]';
					var objOption 	= 	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el1.options.add(objOption)
			<% 		try {
						Hashtable ht				= 	util.getIdCardList();
						ArrayList listOfIds 		=	(ArrayList)ht.get("Ids");
						int  id						=	0; 
						String desc					=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 						= 	Integer.parseInt(listOfIds.get(i).toString());
							desc					= 	ht.get(id).toString(); %>
							var objOption1 			= 	document.createElement('option') ;  
							objOption1.text			=	"<%=desc%>"; 
							objOption1.value		=	"<%=id%>";
							if((document.getElementById('category').value==1003 && iteration==0)){
								if(<%=id%>==1005){
									objOption1.selected = true;
								}
							}
							el1.options.add(objOption1)
							
			<% 			} 
					} catch(Exception ex) {
						ex.printStackTrace();
					} 	%>
	cell1.appendChild(el1);

			var cell2 = row.insertCell(2);
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'documentNo' + iteration;
			el2.id = 'documentNo' + iteration;
			el2.onblur = function(){ validateDocumentNumber(this.value, iteration);}
			
			el2.setAttribute('class', 'input_field_medium validate[required]');
			cell2.appendChild(el2);

			var cell3 = row.insertCell(3);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'issueDate' + iteration;
			el3.id = 'issueDate' + iteration;
			el3.setAttribute('class','input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker ');
			cell3.appendChild(el3);

			var cell4 = row.insertCell(4);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'expiryDate' + iteration;
			el4.id = 'expiryDate' + iteration;
			el4
					.setAttribute(
							'class',
							'input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker ');
			cell4.appendChild(el4);

			var cell41 = row.insertCell(5);
			var el41 = document.createElement('input');
			el41.type = 'text';
			el41.name = 'durationOfStay' + iteration;
			el41.id = 'durationOfStay' + iteration;
			el41.onblur = function(){ validateDurationOfStay(this.value,iteration);}
			//el41.setAttribute('class','input_field_medium');
			el41.setAttribute('class', 'input_field_medium validate[required]');
			//el41.setAttribute('class','input_field_medium validate[custom[custdate],future[now]] text-input datepicker ');
			cell41.appendChild(el41);

			var cell5 = row.insertCell(6);
			var el5 = document.createElement('input');
			el5.type = 'file';
			el5.name = 'uploads[' + iteration + ']';
			el5.id = 'file' + iteration;
			//el5.setAttribute('class','input_field_medium validate[required]');
			cell5.appendChild(el5);

			var cell6 = row.insertCell(7);
			var el6 = document.createElement('img');
			el6.name = 'del' + iteration;
			el6.id = 'del' + iteration;
			el6.src = "images/delete.png";
			el6.onclick = function() {
				deleteRecordFromTable(iteration + 1)
			};
			cell6.appendChild(el6);
		}
		dynCalendar(iteration);
		$("#saveForm").validationEngine();
	}
	
 function validateDocumentNumber(value, iteration) {
  const docNumElement = document.getElementById('documentDetail' + iteration);
  const docNumValue = docNumElement.value;

  if (value !== "" && docNumValue !== "") {
    let regexPattern = "";
	let docValue = "";
    switch (docNumValue) {
      case '1001': // Aadhaar Card
        regexPattern = /^\d{12}$/;
		docValue = "aadhaar card";
        break;
      case '1002': // Driving Licence
    	  regexPattern = /^[a-zA-Z0-9]{15,20}$/;
		docValue = "driving licence";
        break;
      case '1004': // PAN
        regexPattern = /^[A-Z]{5}[0-9]{4}[A-Z]$/;
		docValue = "PAN";
        break;
      case '1005': // Passport
    	regexPattern = /^[a-zA-Z0-9]{8,12}$/;
		docValue = "passport";
        break;
      case '1006': // Voter ID
        regexPattern = /^[a-zA-Z0-9]{10}$/;
		docValue = "voter id";
        break;
      case '1007': // White Card
        regexPattern = /^[a-zA-Z0-9]{10}$/;
		docValue = "white card";
        break;
      default:
        alert("Invalid document type selected");
        return;
    }

    const re = new RegExp(regexPattern);
	//alert(re+"====="+!re.test(value));
    if (!re.test(value)) {
      alert('Entered '+docValue+' format is invalid');
      document.getElementById('documentNo' + iteration).value = "";
    }
  } else {
    alert("Please provide document details");
  }
}
	
	function validateDurationOfStay(value,iteration){
		if(value!=""){
			const re = /^[0-9\s]+$/;
		  // Test the provided duration against the regular expression
		  if (!re.test(value)) {
			  alert("Duration of stay will allow only numbers");
			  document.getElementById('durationOfStay'+iteration).value="";
		  }
		}		
	}

	function deleteRecordFromTable(index) {
		var ind = parseInt(index) - 1;
		document.getElementById('del' + ind).onclick = "";
		$('<div></div>')
				.appendTo('body')
				.html('<div><h6><br> Do you want to Delete?</h6></div>')
				.dialog(
						{
							modal : true,
							title : 'Message',
							zIndex : 10000,
							autoOpen : true,
							width : 'auto',
							resizable : false,
							buttons : {
								No : function() {
									$(this).dialog("close");
									document.getElementById('del' + ind).onclick = function() {
										deleteRecordFromTable(index)
									};
								},
								Yes : function() {
									var length = document
											.getElementById('fileTableLength').value;
									document.getElementById("fileTable")
											.deleteRow(index);
									for (var i = index; i < length; i++) {
										(function(i) {
											var j = i - 1;
											document
													.getElementById('documentDetail'
															+ i).id = 'documentDetail'
													+ j;
											document
													.getElementById('documentDetail'
															+ j).name = 'documentDetail'
													+ j;
											document
													.getElementById('documentNo'
															+ i).id = 'documentNo'
													+ j;
											document
													.getElementById('documentNo'
															+ j).name = 'documentNo'
													+ j;
											document.getElementById('file' + i).id = 'file'
													+ j;
											document.getElementById('file' + j).name = 'uploads['
													+ j + ']';
											document
													.getElementById('expiryDate'
															+ i).id = 'expiryDate'
													+ j;
											document
													.getElementById('expiryDate'
															+ j).name = 'expiryDate'
													+ j;
											document
													.getElementById(
															'expiryDate' + j)
													.setAttribute('class',
															'input_field_medium validate[custom[custdate],past[now]] text-input datepicker');
											document.getElementById('issueDate'
													+ i).id = 'issueDate' + j;
											document.getElementById('issueDate'
													+ j).name = 'issueDate' + j;
											document
													.getElementById(
															'issueDate' + j)
													.setAttribute(
															'class',
															'input_field_medium validate[custom[custdate],future[#startDate'
																	+ j
																	+ '],past[now]] text-input datepicker ');
											document.getElementById('del' + i).id = 'del'
													+ j;
											document.getElementById('del' + j).name = 'del'
													+ j;
											document.getElementById('sno' + i).id = 'sno'
													+ j;
											document.getElementById('sno' + j).name = 'sno'
													+ j;
											document.getElementById('sno' + j).innerHTML = j + 1;
											document.getElementById('del' + j).onclick = function() {
												deleteRecordFromTable(j + 1)
											};
											reArangeId(j + 1);
											dynCalendar(j + 1);
										}(i));
									}
									document.getElementById('fileTableLength').value = length - 1;
									if (document
											.getElementById('fileTableLength').value == 0) {
										document.getElementById("fileTable")
												.deleteRow(0);
									}
									$(this).remove();
								}
							},
							close : function(event, ui) {
								$(this).remove();
								if (document.getElementById('fileTableLength').value != 0) {
									document.getElementById('del' + ind).onclick = function() {
										deleteRecordFromTable(index)
									};
								}
							}
						});
	}

	//Detaching calender from the row.
	function reArangeId(num) {
		$('#expiryDate' + num).datepicker("destroy");
		$('#issueDate' + num).datepicker("destroy");
	}

	function dynCalendar(num) {
		$('#expiryDate' + num).datepicker({
			minDate : new Date,
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			yearRange : "100:+20",
			onClose : function(dateText, inst) {
				$(this).focus();
			}
		});
		$('#issueDate' + num).datepicker({
			maxDate : new Date,
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			yearRange : "-100:+0",
			onClose : function(dateText, inst) {
				$(this).focus();
			}
		});
	}

	function showBlogImage(image, title, type) {
		$('#blog-image-modal').empty();
		image = 'data:image/jpg;base64,' + image;
		var $img = $("<img />").attr("src", image).attr("alt", title); // Create an image element and set it's src and alt attributes. This can be shortened with attr({src: im_url, alt: title}); instead of double .attr methods.
		$('#blog-image-modal').append($img);
		$('#blog-image-modal').dialog({
			modal : true,
			title : title,
			zIndex : 10000,
			autoOpen : true,
			width : '640px'
		});
	}

	function formatDOB(dob) {
	}

	function changeValue(value) {
		if (value == 1001) {
			document.getElementById('interPatientType').value = 1;
			$("select[name='interPatientType'] option[value='1']").attr(
					"disabled", false);
		} else {
			document.getElementById('interPatientType').value = '';
			$("select[name='interPatientType'] option[value='1']").attr(
					"disabled", "disabled");
		}
	}

	function disabletext(value) {
		if (value == "Active") {
			document.getElementById("remarks").disabled = true;
		} else {
			document.getElementById("remarks").disabled = false;
			document.getElementById("remarks").value = '';
		}
	}

	function changeRegAmt() {
		if (document.getElementById("insuranceCompanyId").value != "") {
			document.getElementById("registrationFee").value = 0.0;
		} else {
			document.getElementById("registrationFee").value = 100.00;
		}
	}
	$(function() {
		$('#dateOfBirth').bind('input', function() {
			var dobVal = $('#dateOfBirth').val();
			if (dobVal.length == 2) {
				dobVal = dobVal + "/";
				$('#dateOfBirth').val(dobVal);
			}
			if (dobVal.length == 5) {
				dobVal = dobVal + "/";
				$('#dateOfBirth').val(dobVal);
			}
		});
	});

	function getCorrPincode() {
		var pincode = document.getElementById("corrPincode").value;
		if (pincode.length != 0) {
			if (pincode.length == 6) {
				$.ajax({
					type : "POST",
					url : "ajaxAction.do?dispatch=getPincodeDetails&pincode="
							+ pincode,
					dataType : "json",
					success : function(data) {
						if (data.Messages.length) {
							$.each(data.Messages, function(i, data) {
								$("#corrStreet").val(data.city);
								$("#corrCity").val(data.location);
								$("#corrPincode").val(data.pincode);
								$(
										"select[name='correspondenceCountry'] option[value='"
												+ data.country + "']").attr(
										"selected", true);
								$(
										"select[name='correspondenceState'] option[value='"
												+ data.state + "']").attr(
										"selected", true);
								$("select[name='correspondenceDistrict'] option[value='"+data.district+"']").attr("selected", true);
										if(data.state!=null && data.state!=undefined){
											getDistricts(data.state,'correspondenceDistrict');
										}
							});
						} else {
							alert("no data is available with this pincode : "
									+ pincode);
							$("#corrPincode").val('');
							$("#corrStreet").val('');
							$("#corrCity").val('');
							$("#correspondenceCountry").val('');
							$("#correspondenceState").val('');
							$("#correspondenceDistrict").val('');
						}
					}
				});
			} else {
				alert("Enter a valid pincode with 6 characters");
				$("#corrPincode").val('');
				$("#corrStreet").val('');
				$("#corrCity").val('');
				$("#correspondenceCountry").val('');
				$("#correspondenceState").val('');
				$("#correspondenceDistrict").val('');
			}
		}
	}
	function getPermPincode() {
		var pincode = document.getElementById("permanentPinCode").value;
		if (pincode.length != 0) {
			if (pincode.length == 6) {
				$.ajax({
					type : "POST",
					url : "ajaxAction.do?dispatch=getPincodeDetails&pincode="
							+ pincode,
					dataType : "json",
					success : function(data) {
						if (data.Messages.length) {
							$.each(data.Messages, function(i, data) {
								$("#permanentStreet").val(data.location);
								$("#permanentCity").val(data.city);
								$("#permanentPinCode").val(data.pincode);
								$(
										"select[name='permanentCountry'] option[value='"
												+ data.country + "']").attr(
										"selected", true);
								$(
										"select[name='permanentState'] option[value='"
												+ data.state + "']").attr(
										"selected", true);
								$(
										"select[name='permanentDistrict'] option[value='"
												+ data.district + "']").attr(
										"selected", true);
							});
						} else {
							alert("no data is avilable with this pincode"
									+ pincode);
							$("#permanentStreet").val('');
							$("#permanentCity").val('');
							$("#permanentPinCode").val('');
							$("#permanentCountry").val('');
							$("#permanentState").val('');
							$("#permanentDistrict").val('');
						}
					}
				});
			} else {
				alert("Enter a valid pincode with 6 characters");
				$("#permanentStreet").val('');
				$("#permanentCity").val('');
				$("#permanentPinCode").val('');
				$("#permanentCountry").val('');
				$("#permanentState").val('');
				$("#permanentDistrict").val('');
			}
		}
	}
	//checking authentication  done or not while saving ,kapil
	function checkValidation() {
		if (document.getElementById("rgdiscount").checked) {
			if (document.getElementById("authenticatedBy").value == "") {
				jQuery.blockUI({
					theme : true,
					title : 'Authenticate',
					message : 'Please Enter Authenticate Credentials',
					timeout : 2000
				});
				document.getElementById('save').disabled = false;
				return false;
			} else if (parseInt(document.getElementById("netDetails").value) > 0) {
				jQuery.blockUI({
					theme : true,
					title : 'Authenticate',
					message : 'please specify percentage or percentage amount',
					timeout : 2000
				});
				document.getElementById('save').disabled = false;
				return false;
			}
		}
		return true;
	}
	function patSource(value) {
		if (value == 1) {//if patient source is 'WALK-IN' patient source name is not an mandatory
			$('.mand1 span').remove();
			$('#patientSourceName').removeClass("validate[required]");
			$('#patientSourceName').addClass("validate[optional]");
		} else {//if patient source name is other than 'WALK-IN' patient source name is mandatory
			$('.mand1 span').remove();
			$('.mand1').append("<span class='mandatory'>*</span>");
			$('#patientSourceName').removeClass("validate[optional]");
			$('#patientSourceName').addClass("validate[required]");
		}
	}

	function setTitleWithMaritalStatus(value) {
		if (value == 1002) {
			document.getElementById('maritalStatus').value = 'Married';
		} else {
			document.getElementById('maritalStatus').value = '';
		}
	}
	function setViewBabyDOB(value) {
		
		if (value == 1008) {
		
		$('#babyDOB').show();	
		} else if(value == 1009){
			
				$('#babyDOB').show();	
		}else{
		$('#babyDOB').hide();	
		}
			
	}
	//Added Aswini 
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#motherId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=getNewBornMothersList",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						
						$("#motherId").val( ui.item.mid );
						$("#motherId").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("motherId").value='';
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
					.append( "<a>" + item.mid + "-" + item.mname + "-" + item.mgender+ "-" + item.mmobile+"</a>"  )
					.appendTo( ul );
					
				};	
			});	
			//Added For  Adhar Number Validation by srikar 
		function adharValidation(adharNumber){
			//alert("====");
			//alert("====");
		var aadharNumber = document.getElementById('aadharNumber').value;
	//   alert("adharNumber : "+adharNumber+"aadharNumber : "+aadharNumber);
							if(aadharNumber.length !=0  && aadharNumber!='undefined'){
							$.ajax({
								type: "POST",
								url: "ajaxAction.do?dispatch=adharValidation&aadharNumber="+aadharNumber,
								success: function(str){
									if(str!=null && str!=""){
									alert(str);
									document.getElementById('aadharNumber').value='';
									}
									
								}
							});
						}
		
		}
		//End  Adhar Number Validation 
		
		
		
		// to restrict Signature image morethan 100 kb size by srikar
			function validateSize(file) {								
				var fileExtension = ['jpg'];
                    if ($.inArray($(file).val().split('.').pop().toLowerCase(), fileExtension) == -1) { //Shouldn't allow other than .jpg files
                        alert("Only .jpg format is allowed.");
                        document.getElementById("file").value=""; 
						document.getElementById("file1").value="";// Clean field
					}else{                       				
				var sizeInKB = file.files[0].size/1024; //Normally files are in bytes but for KB divide by 1024.
				//alert("======sizeInKB === "+sizeInKB);
				var sizeLimit= 300;  //Specify wanted Size in kb's
				if (sizeInKB >= sizeLimit) {
					alert("File size should not Exceeds more than 300 KB");
					document.getElementById("file").value="";
					document.getElementById("file1").value="";	// Clean field           
							} 			  
					}
			}

			function checkQuoteLastName(event) {
			    var key = event.key; // Get the pressed key
			    var allowedKeys = ['.', 'Backspace']; // Allowed keys: dot and backspace
			    if (allowedKeys.includes(key) || /^[a-zA-Z]+$/.test(key)) {
			        return true; // Allow dot, alphabetic characters, and backspace
			    }
			    event.preventDefault(); // Prevent the default behavior of the key press
			    return false;
			}
			

                function checkQuote() {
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
                }
				
				function checkQuoteforpatientSourceAddress() {
                    if (event.keyCode === 92  ) {
				    event.keyCode = 0;
					return false;
                    }
                }
			function displayEmpInfos() {
    var empt = document.getElementById("category").value;
	if (empt === "Select" || empt === "") {
        document.getElementById("registrationFee").value = "0.0";
    }
}

</script>
</head>
<body>
	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Patient Registration</h3>
			</div>
			
			<!-- healthica abdm start here -->
	<div class="" style="background-color: #68AACF;padding: 5px;">
<!--<h3>Select an Option:</h3>-->
<label><input type="radio" name="options" value="option1" onclick="showInput('createDiv')">ABHA Creation</label>
<label><input type="radio" name="options" value="option2" onclick="showInput('verifyDiv')">ABHA Verification</label>
</div>
<Script>
function showInput(divId) {
        document.getElementById('createDiv').style.display = 'none';
        document.getElementById('verifyDiv').style.display = 'none';
        document.getElementById(divId).style.display = 'block';
    }
</script>		
			
<!-- Creation start here-->

<div id="createDiv" class="input-div">
	<div id="page-init" class="mpage mpage-create flex justify-center ">
      <form id="form-init" class="form-signin verify-card" method="POST">
          <h3 class="text-center line-h-1">Creation</h3>
          <p class="text-center">Create ABHA account</p>
  
          <div class="">
              <label class="radimg" mode="aadhaar">
                  <input class="auth-mode" type="radio" id="mode-0" name="loginMode" value="0" checked="true">
				 
                  <img class="radimg-img" src="healthica-ABDM/icon/aadhaar.png" style="display: unset !important;">
                  <div>Aadhaar</div>
              </label>
          </div>
  
          <input id="loginId" autocomplete="off" type="text" class="input-block-level verify-input" placeholder="Enter Aadhaar Number" maxlength="18">
			<p><input type="checkbox" id="agreeChk"/> &nbsp <label for="agreeChk">I agree with <a href="javascript:void(0);" onclick="popUpTerms()">Terms and Conditions</a></label></p>        
		<select id="subMode" class="input-block-level hidden">
              <option value="MOBILE_OTP" selected="">Mobile OTP</option>
              <option value="AADHAAR_OTP">Aadhaar OTP</option>
          </select>
  
          <div class="form-log-msg">
              <span id="init-log" class="text-red"></span>
          </div>
          <div class="text-right">
              <button id="init-button" class="btn btn-primary" data-loading-text="Sending" type="submit">Verify</button>
          </div>
      </form>
  </div>
  
  <div id="page-verify" class="mpage mpage-create flex justify-center  hidden">
      <form id="form-verify" class="form-signin verify-card" method="POST">
          <p style="float: left" id="back-create">&larr; Back</p>
          <h3 class="text-center line-h-1">Creation</h3>
          <p class="text-center">Verify Security Code</p>
  
          <div class="flex justify-center">
              <img id="verify-icon" class="verify-img" src="healthica-ABDM/img/aadhaar.png">
          </div>
          <div>
              <p id="verify-msg"></p>
          </div>
          <p class="mt-2 boldClass">Security Code<span class="text-red">*</span></p>
          <input id="seqCode"  autocomplete="off" maxlength="6" minlength="6" type="text" required="true" class="input-block-level verify-input allowOnlyInt"  placeholder="Enter Security Code">
          <p class="mt-2 boldClass">Phone Number to link with ABHA Number<span class="text-red">*</span></p>
          <input id="mobileLinkNo"  autocomplete="off" maxlength="10" minlength="10" required="true" type="text" class="input-block-level verify-input allowOnlyInt"  placeholder="Phone">
          <div class="form-log-msg">
              <p id="verify-log" class="text-red"></p>
          </div>
          <div class="flex justify-between">
              <button id="resend-button" class="btn btn-warning" type="button" data-loading-text="Resending">Resend</button>
              <button id="verify-button" class="btn btn-primary" type="submit" data-loading-text="Verifing">Verify</button>
          </div>
      </form>
  </div>
  
  <div id="page-link" class="mpage mpage-create flex justify-center  hidden">
      <form id="form-link" class="form-signin verify-card" method="POST">
          <h3 class="text-center line-h-1">Creation</h3>
          <p class="text-center">Link Mobile Number</p>
          <div class="flex justify-center">
              <img id="verify-icon" class="verify-img" src="healthica-ABDM/icon/mobile.png">
          </div>
          <p class="mt-2 center boldClass">Enter Mobile Number to link</p>
          <div class="d-inline-flex w-100 h-30px" style="width: 100%;display: block;">
              <input  required="true"  autocomplete="off" class="input-block-level allowOnlyInt" maxlength="10" minlength="10" id="linkPhone" style="margin-left: 61px;" type="text" placeholder="Phone">
              <button id="sendLinkOTP" class="btn btn-primary ml-2" type="button" data-loading-text="Sending">Send</button>
          </div>
          <p class="mt-2 center" id="linkMobileLog"></p>
          <input id="linkOTP"  required="true"  autocomplete="off" maxlength="6" minlength="6" type="text" class="mt-1 input-block-level verify-input allowOnlyInt" placeholder="Security Code">
  
          <div class="form-log-msg">
              <span id="link-log" class="text-red"></span>
          </div>
          <div class="flex justify-between">
              <button id="skipLink-button" class="btn btn-warning" type="button">Skip</button>
              <button id="verifyLink-button" class="btn btn-primary" type="submit" data-loading-text="Verifing">Continue</button>
          </div>
      </form>
  </div>
  
  
  <div id="page-create" class="mpage  mpage-create flex justify-center  hidden">
      <form id="form-create" class="form-signin verify-card" method="POST">
          <h3 class="text-center line-h-1">Creation</h3>
          <p class="text-center">Create ABHA Address</p>
         <!-- <div class="mt-4"></div>-->
          <label class="radio">
              <input type="radio" name="createOPT" class="createOPT" value="use" checked="">
              Use <span id="oldAddress">unkown@abdm</span>
          </label>
          <label class="radio">
              <input type="radio" name="createOPT" class="createOPT" id="new-opt" value="new">
              Create New
          </label>
  
          <div id="create-cont" style="height:auto !important;">
              <div id="create-box" class="hidden">
                  <div class="input-append input-append-custom w-100" style="width: 100%;display: block !important;">
                      <input maxlength="18" class="input-block-level"  autocomplete="off" id="newAddress" type="text">
                      <span class="add-on atrate">@sbx</span>
                  </div>
                  <div id="suggestions"></div>
              </div>
          </div>
  
          <div class="form-log-msg">
              <span id="new-log" class="text-red"></span>
          </div>
  
          <div class="flex justify-right mt-4">
              <button id="newAddr-button" class="btn btn-primary" type="submit" data-loading-text="Continue" data-creating-text="Creating">Continue</button>
          </div>
      </form>
  </div>
  </div>
<!-- Creation end here-->

<!-- Vrification start here-->
<div id="verifyDiv" class="input-div">
<div id="verify-init" class="mpage mpage-verify flex justify-center ">
      <form id="form-init-verify" class="form-signin verify-card" method="POST">
          <h3 class="text-center line-h-1">Verification</h3>
          <p class="text-center">Verify ABHA account</p>
  
          <div class="flex flex-row mt-8 mb-2 justify-center">
              <label class="radimg" mode="mobile">
                  <input class="auth-mode-verify" type="radio" id="mode-0-verify" name="loginMode-verify" value="0" checked="true">
                  <img class="radimg-img" src="healthica-ABDM/icon/mobile.png">
                  <div>Mobile</div>
              </label><label class="radimg" mode="aadhaar">
                  <input class="auth-mode-verify" type="radio" id="mode-1-verify" name="loginMode-verify" value="1">
                  <img class="radimg-img" src="healthica-ABDM/icon/aadhaar.png">
                  <div>Aadhaar</div>
              </label><label class="radimg" mode="abha">
                  <input class="auth-mode-verify" type="radio" id="mode-2-verify" name="loginMode-verify" value="2">
                  <img class="radimg-img" src="healthica-ABDM/icon/abha.png">
                  <div>ABHA</div>
              </label>
          </div>
  
          <input id="loginId-verify" autocomplete="off" type="text" class="input-block-level verify-input" placeholder="Enter Mobile" maxlength="10">
          <select id="subMode-verify" class="input-block-level hidden">
              <option value="MOBILE_OTP" selected="">Mobile OTP</option>
              <option value="AADHAAR_OTP">Aadhaar OTP</option>
          </select>
  
          <div class="form-log-msg">
              <span id="init-log-verify" class="text-red"></span>
          </div>
          <div class="text-right">
              <button id="init-button-verify" class="btn btn-primary" data-loading-text="Sending" type="submit">Verify</button>
          </div>
      </form>
  </div>
  
  <div id="verify-verify" class="mpage mpage-verify flex justify-center mt-10 hidden">
      <form id="form-verify-verify" class="form-signin verify-card" method="POST">
          <p style="float: left" id="back-verify">&larr; Back</p>
          <h3 class="text-center line-h-1">Verification</h3>
          <p class="text-center">Verify Security Code</p>
  
          <div class="flex justify-center">
              <img id="verify-icon-verify" class="verify-img" src="healthica-ABDM/img/aadhaar.png">
          </div>
          <div>
              <p id="verify-msg-verify"></p>
          </div>
          <input id="seqCode-verify"  autocomplete="off" maxlength="6" minlength="6" type="text" class="input-block-level verify-input allowOnlyInt" placeholder="Enter Security Code">
          <div class="form-log-msg">
              <p id="verify-log-verify" class="text-red"></p>
          </div>
          <div class="flex justify-between">
              <button id="resend-button-verify" class="btn btn-warning" type="button" data-loading-text="Resending">Resend</button>
              <button id="verify-button-verify" class="btn btn-primary" type="submit" data-loading-text="Verifing">Verify</button>
          </div>
      </form>
  </div>
  
  <div id="verify-select" class="mpage  mpage-verify flex justify-center mt-10 hidden">
      <form id="form-select-verify" class="form-signin verify-card" method="POST">
          <h3 class="text-center line-h-1">Verification</h3>
          <p class="text-center">Select ABHA Account</p>
  
          <div id="accounts">
          </div>  
  
          <div class="form-log-msg">
              <span id="select-log-verify" class="text-red"></span>
          </div>
          <div class="text-right">
              <button id="select-button-verify" class="btn btn-primary" data-loading-text="Selecting" type="submit">Continue</button>
          </div>
      </form>
  </div>
</div>
<!-- Vrification end here-->


  
<!-- healthica abdm end here -->
			
			
			<!-- healthica abdm start here -->

<Script>
function showInput(divId) {
        document.getElementById('createDiv').style.display = 'none';
        document.getElementById('verifyDiv').style.display = 'none';
        document.getElementById(divId).style.display = 'block';
    }
</script>		
			
<!-- Creation start here-->

<div id="createDiv" class="input-div">
	<div id="page-init" class="mpage mpage-create flex justify-center ">
      <form id="form-init" class="form-signin verify-card" method="POST">
          <h3 class="text-center line-h-1">Creation</h3>
          <p class="text-center">Create ABHA account</p>
  
          <div class="">
              <label class="radimg" mode="aadhaar">
                  <input class="auth-mode" type="radio" id="mode-0" name="loginMode" value="0" checked="true">
				 
                  <img class="radimg-img" src="healthica-ABDM/icon/aadhaar.png" style="display: unset !important;">
                  <div>Aadhaar</div>
              </label>
          </div>
  
          <input id="loginId" type="text" class="input-block-level verify-input" placeholder="Enter Aadhaar Number" maxlength="18">
			<p><input type="checkbox" id="agreeChk"/> &nbsp <label for="agreeChk">I agree with <a href="javascript:void(0);" onclick="popUpTerms()">Terms and Conditions</label></a></p>        
		<select id="subMode" class="input-block-level hidden">
              <option value="MOBILE_OTP" selected="">Mobile OTP</option>
              <option value="AADHAAR_OTP">Aadhaar OTP</option>
          </select>
  
          <div class="form-log-msg">
              <span id="init-log" class="text-red"></span>
          </div>
          <div class="text-right">
              <button id="init-button" class="btn btn-primary" data-loading-text="Sending" type="submit">Verify</button>
          </div>
      </form>
  </div>
  
  <div id="page-verify" class="mpage mpage-create flex justify-center  hidden">
      <form id="form-verify" class="form-signin verify-card" method="POST">
          <h3 class="text-center line-h-1">Creation</h3>
          <p class="text-center">Verify Security Code</p>
  
          <div class="flex justify-center">
              <img id="verify-icon" class="verify-img" src="healthica-ABDM/img/aadhaar.png">
          </div>
          <div>
              <p id="verify-msg"></p>
          </div>
		  <p class="mt-2 boldClass">Security Code<span class="text-red">5</span></p>
          <input id="seqCode" maxlength="6" minlength="6" type="text" required="" class="input-block-level verify-input" placeholder="Enter Security Code">
          <p class="mt-2 boldClass">Phone Number to link with ABHA Number<span class="text-red">*</span></p>
          <input id="mobileLinkNo" maxlength="10" minlength="10" required="" type="text" class="input-block-level verify-input" placeholder="Phone">
          <div class="form-log-msg">
              <p id="verify-log" class="text-red"></p>
          </div>
          <div class="flex justify-between">
              <button id="resend-button" class="btn btn-warning" type="button" data-loading-text="Resending">Resend</button>
              <button id="verify-button" class="btn btn-primary" type="submit" data-loading-text="Verifing">Verify</button>
          </div>
      </form>
  </div>
  
  <div id="page-link" class="mpage mpage-create flex justify-center  hidden">
      <form id="form-link" class="form-signin verify-card" method="POST">
          <h3 class="text-center line-h-1">Creation</h3>
          <p class="text-center">Link Mobile Number</p>
          <div class="flex justify-center">
              <img id="verify-icon" class="verify-img" src="healthica-ABDM/icon/mobile.png">
          </div>
          <div class="d-inline-flex w-100 h-30px" style="width: 100%;display: block;">
		<!--  <p class="mt-2 center boldClass" id="linkMobileLog ">Enter Mobile Number to link</p> -->
              <input class="input-block-level" maxlength="10" minlength="10" id="linkPhone" style="margin-left: 64px;" type="text" placeholder="Phone">
              <button id="sendLinkOTP" class="btn btn-primary ml-2" type="button" data-loading-text="Sending">Send</button>
          </div>
          <p class="mt-2 center" id="linkMobileLog">Please Enter OTP</p>
          <input id="linkOTP" maxlength="6" minlength="6" type="text" class="input-block-level verify-input" placeholder="Security Code">
  
          <div class="form-log-msg">
              <span id="link-log" class="text-red"></span>
          </div>
          <div class="flex justify-between">
              <button id="skipLink-button" class="btn btn-warning" type="button">Skip</button>
              <button id="verifyLink-button" class="btn btn-primary" type="submit" data-loading-text="Verifing">Continue</button>
          </div>
      </form>
  </div>
  
  
  <div id="page-create" class="mpage  mpage-create flex justify-center  hidden">
      <form id="form-create" class="form-signin verify-card" method="POST">
          <h3 class="text-center line-h-1">Creation</h3>
          <p class="text-center">Create ABHA Address</p>
         <!-- <div class="mt-4"></div>-->
          <label class="radio">
              <input type="radio" name="createOPT" class="createOPT" value="use" checked="">
              Use <span id="oldAddress">unkown@abdm</span>
          </label>
          <label class="radio">
              <input type="radio" name="createOPT" class="createOPT" id="new-opt" value="new">
              Create New
          </label>
  
          <div id="create-cont" style="height:auto !important;">
              <div id="create-box" class="hidden">
                  <div class="input-append input-append-custom w-100" style="width: 100%;display: block !important;">
                      <input maxlength="18" class="input-block-level" id="newAddress" type="text">
                      <span class="add-on atrate">@sbx</span>
                  </div>
                  <div id="suggestions"></div>
              </div>
          </div>
  
          <div class="form-log-msg">
              <span id="new-log" class="text-red"></span>
          </div>
  
          <div class="flex justify-right mt-4">
              <button id="newAddr-button" class="btn btn-primary" type="submit" data-loading-text="Continue" data-creating-text="Creating">Continue</button>
          </div>
      </form>
  </div>
  </div>
<!-- Creation end here-->

<!-- Vrification start here-->
<div id="verifyDiv" class="input-div">
<div id="verify-init" class="mpage mpage-verify flex justify-center ">
      <form id="form-init-verify" class="form-signin verify-card" method="POST">
          <h3 class="text-center line-h-1">Verification</h3>
          <p class="text-center">Verify ABHA account</p>
  
          <div class="flex flex-row mt-8 mb-2 justify-center">
              <label class="radimg" mode="mobile">
                  <input class="auth-mode-verify" type="radio" id="mode-0-verify" name="loginMode-verify" value="0" checked="true">
                  <img class="radimg-img" src="healthica-ABDM/icon/mobile.png">
                  <div>Mobile</div>
              </label><label class="radimg" mode="aadhaar">
                  <input class="auth-mode-verify" type="radio" id="mode-1-verify" name="loginMode-verify" value="1">
                  <img class="radimg-img" src="healthica-ABDM/icon/aadhaar.png">
                  <div>Aadhaar</div>
              </label><label class="radimg" mode="abha">
                  <input class="auth-mode-verify" type="radio" id="mode-2-verify" name="loginMode-verify" value="2">
                  <img class="radimg-img" src="healthica-ABDM/icon/abha.png">
                  <div>ABHA</div>
              </label>
          </div>
  
          <input id="loginId-verify" type="text" class="input-block-level verify-input" placeholder="Enter Mobile" maxlength="10">
          <select id="subMode-verify" class="input-block-level hidden">
              <option value="MOBILE_OTP" selected="">Mobile OTP</option>
              <option value="AADHAAR_OTP">Aadhaar OTP</option>
          </select>
  
          <div class="form-log-msg">
              <span id="init-log-verify" class="text-red"></span>
          </div>
          <div class="text-right">
              <button id="init-button-verify" class="btn btn-primary" data-loading-text="Sending" type="submit">Verify</button>
          </div>
      </form>
  </div>
  
  <div id="verify-verify" class="mpage mpage-verify flex justify-center mt-10 hidden">
      <form id="form-verify-verify" class="form-signin verify-card" method="POST">
          <h3 class="text-center line-h-1">Verification</h3>
          <p class="text-center">Verify Security Code</p>
  
          <div class="flex justify-center">
              <img id="verify-icon-verify" class="verify-img" src="healthica-ABDM/img/aadhaar.png">
          </div>
          <div>
              <p id="verify-msg-verify"></p>
          </div>
          <input id="seqCode-verify" maxlength="6" minlength="6" type="text" class="input-block-level verify-input" placeholder="Enter Security Code">
          <div class="form-log-msg">
              <p id="verify-log-verify" class="text-red"></p>
          </div>
          <div class="flex justify-between">
              <button id="resend-button-verify" class="btn btn-warning" type="button" data-loading-text="Resending">Resend</button>
              <button id="verify-button-verify" class="btn btn-primary" type="submit" data-loading-text="Verifing">Verify</button>
          </div>
      </form>
  </div>
  
  <div id="verify-select" class="mpage  mpage-verify flex justify-center mt-10 hidden">
      <form id="form-select-verify" class="form-signin verify-card" method="POST">
          <h3 class="text-center line-h-1">Verification</h3>
          <p class="text-center">Select ABHA Account</p>
  
          <div id="accounts">
          </div>  
  
          <div class="form-log-msg">
              <span id="select-log-verify" class="text-red"></span>
          </div>
          <div class="text-right">
              <button id="select-button-verify" class="btn btn-primary" data-loading-text="Selecting" type="submit">Continue</button>
          </div>
      </form>
  </div>
</div>
<!-- Vrification end here-->


  
<!-- healthica abdm end here -->
			
			
			
			
			<form id="saveForm" name="saveForm"
				action="patientRegistrationAction.do" method="post"
				enctype="multipart/form-data">
				<table width="100%" border="0">
					<tr>
						<td colspan="2">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Personal Details</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							
							<table width="100%">
								<tr>
									<td width="33%" align="right">Patient Type <span
										class="mandatory">*</span>
									</td>
									<td width="66%">
										<%
											try {
												Hashtable ht = (Hashtable) application
														.getAttribute("patientTypeList");
												ArrayList listOfIds = (ArrayList) ht.get("Ids");
												Integer id = 0;
												String desc = "";
												int patientTypeId = 0;
												if (form.getMasterPatientTypeTbl() != null) {
													patientTypeId = form.getMasterPatientTypeTbl()
															.getPatientTypeId();
												}
												for (int i = 0; i < listOfIds.size(); i++) {
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if (id != 1003) { //to remove temporary registration from display
														if (id == patientTypeId || i == 0) {
										%> <input type="radio" id="patientType" name="patientType"
										checked value="<%=id%>" onClick="changeMandatory(this.value)"><%=desc%>
										<%
											} else {
										%> <input type="radio" id="patientType"
										name="patientType"   value="<%=id%>"onClick="changeMandatory(this.value)"><%=desc%> <%
 	}
 			}
 		}
 	} catch (Exception ex) {
 	}
 	
 %>
 <!-- time start here -->
 <%
										if (request.getAttribute("buttonText") == null) {
									%>
									<b >Start Time </b><%=currentDate%>
									<input type="hidden"
										id="time" name="time" value="<%=currentDate%>" readOnly />
										<input type="button" value="View Card" id="viewCard" disabled onclick="loadABHACard()" />
										<%
										} else {%>
											<input type="button" value="View Card" id="viewCard" disabled onclick="loadABHACard()" />
										<%}
									%>
 <!-- time end here -->

									</td>

									<!-- <td width="33%">
									<input type="button" value="View Card" id="viewCard" disabled onclick="loadABHACard()" />
									</td> -->								
									<!-- png card popup start here -->
<div class="popUpMainDiv" id="popABDMCard" style="display:none">
  <div class="popUpChildDiv" id="popUpChildDiv" >

	  <img id="abdmCard" width="100%"/>
	  <div id="ClosePopUpDiv">
		  <div class="downloadOption" style="margin-left:30px;float:left;display: inline-block;" onclick="downloadOption();"><img src="images/download-Abha.png" alt="Download Card" width="30px" height="30px"></div>
	  
		  <div name="ClosePopUp" id="ClosePopUpImg" onclick="closeCard()" style="float:left;display: inline-block; ">
		  <img src="images/x.png"></div>
	  </div>
  </div>
</div>
<style>
.popUpMainDiv{
	
    height: 100%;
    width: 100%;
    position: fixed;
    left: 0px;
    top: 0px;
    z-index: 1;
	background: rgba(0, 0, 0, 0.52) !important;
	clear:both;
	}
	
	.popUpChildDiv{
		position: fixed;
		opacity: 2;
    z-index: 2;
    width:  50%;
    left: 24%;
	top: 5%;
	background: #ffffff;
    border: 4px solid #444;
    padding: 12px
	}
	#ClosePopUpDiv{
			text-align:right;
			position: absolute;
			right: 10px;
			top: 10px;
		}
		.boldClass{
			font-weight: bold;
		}
</style>
<!-- png card popup end here -->
								</tr>
							</table>
							<table width="100%" border="0" class="tabFileds">
								<tr>
									<td  align="right">Temp. Patient ID</td>
									<td  align="left"><input type="checkbox"
										name="tempPatChk" id="tempPatChk" /><span id="tmpChk"
										class="mandatory">*</span> <input type="text" disabled
										id="tempPatientId" name="tempPatientId" style="width:120px;"/> <input
										type="hidden" id="temporaryPatient" name="temporaryPatient" />
										<input type="button" disabled id="patResetBtn"
										name="patResetBtn" value="Clear" /> <input type="hidden"
										id="patientId" name="patientId" /></td>
										<td  align="right"  >Ext Patient ID</td>
									<td align="left"  ><input type="checkbox"
										name="extPatChk" id="extPatChk" /><span id="extChk"
										class="mandatory">*</span> <input type="text" disabled
										id="extPatientId" name="extPatientId"  style="width:120px;"/> <input type="hidden"
										id="externalPatient" name="externalPatient" /> <input
										type="button" disabled id="extPatResetBtn"
										name="extPatResetBtn" value="Clear" /> <input type="hidden"
										id="patientId" name="patientId" /></td>
									<td align="right">Aadhaar Number</td>
								<td  ><input type="text" id="aadharNumber" name="aadharNumber" minlength="12" maxlength="12"
										class="input_field_medium validate[optional,custom[integer],minSize[12]]" onChange="adharValidation(this.value)" onkeyup="this.value = this.value.replace(/[^0-9]/, '')" /></td>
								</tr>
								<tr>
									
									<td  align="right">Title<span id="titlespan"
										class="mandatory">*</span></td>
									<td ><select type="select" name="title"
										id="title" class="input_field_mdropdown validate[required]"
										onChange="setGender(this.value),setTitleWithMaritalStatus(this.value),setViewBabyDOB(this.value)">
											<option value="">Select</option>
											<%
												try {
													Hashtable ht = (Hashtable) application
															.getAttribute("titleList");
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													Integer id = 0;
													String desc = "";
													int titleId = 0;
													if (form.getMasterTitleTbl() != null) {
														titleId = form.getMasterTitleTbl().getTitleId();
													}
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if (id == titleId) {
											%>
											<option selected="true" value="<%=id%>">
												<%=desc%></option>
											<%
												} else {
											%>
											<option value="<%=id%>">
												<%=desc%></option>
											<%
												}
													}
												} catch (Exception ex) {
													ex.printStackTrace();
												}
											%>
									</select></td>
									
									<td colSpan="4" >
									<table id="babyDOB" width="104%" border="0">
									<tr>
								<td align="right">Mother Id</td>
								<td  ><input type="text" id="motherId" name="motherId" class="input_field_medium" /></td>
								<td  align="right">Birth Time :</td>
								<td ><input placeholder="hh:mm" type="text" id="babyBirthTime" name="babyBirthTime" class="input_field_small" maxlength="5"/></td>
								</tr>
								</table>
								</td>
								</tr>
								<tr style="display:">
									<td width="25%" align="right">ABHA Address <!--<span
										class="mandatory">*</span>-->
									</td>
									<td width="25%" ><input type="text" id="abhaId" name="abhaId" class="input_field_medium" readonly /></td>
									<td width="25%" align="right">ABHA Number <!--<span
										class="mandatory">*</span>-->
									</td>
									<td width="25%"><input type="text" id="abhaAddress1" name="abhaAddress1" class="input_field_medium" readonly/></td>
									<td align="">
										<!--	<input name="getAbha" id="getAbha" value="Get" type="button"  >
											 <input name="createAbha" id="createAbha" value="Create ABHA" type="button" > -->
										</td>
										<td>&nbsp;</td>
								</tr>
									<tr>
								<td  align="right">First Name<span
										class="mandatory">*</span>
									</td>
									<td ><input type="text" id="firstName"
										name="firstName" style="text-transform: uppercase;"
										class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]"
										onkeypress="return checkQuote();" maxlength="40" /></td>
									<td  align=right>Middle Name</td>
									<td ><input type="text" id="middleName"
										name="middleName" style="text-transform: uppercase;"
										class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]"
										onkeypress="return checkQuote();" maxlength="40" /></td>
										<td  align="right">Last Name<span
										class="mandatory">*</span></td>
									<td ><input type="text" id="lastName"
										name="lastName" style="text-transform: uppercase;"
										class="input_field_medium validate[required,maxSize[40]]"
										onkeypress="return checkQuoteLastName(event);" maxlength="40"  /></td>
								</tr>
								
								<tr>
									<td  align="right">Gender <span
										class="mandatory">*</span></td>
									<td ><select name="gender" id="gender"
										class="input_field_mdropdown validate[required]"
										onChange="setTitle(this.value)"  readonly>
											<option value="">Select</option>
											<%
												try {
													Hashtable ht = (Hashtable) application
															.getAttribute("genderList");
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													Integer id = 0;
													String desc = "";
													int genderId = 0;
													if (form.getMasterGenderTbl() != null) {
														genderId = form.getMasterGenderTbl().getGenderId();
													}
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if (id == genderId) {
											%>
											<option selected="true" value="<%=id%>">
												<%=desc%></option>
											<%
												} else {
											%>
											<option value="<%=id%>">
												<%=desc%></option>
											<%
												}
													}
												} catch (Exception ex) {
													ex.printStackTrace();
												}
											%>
									</select></td>
									<td align="right">Date of Birth <span
										class="mandatory">*</span></td>
									<input type="hidden" id="estimatedAge" name="estimatedAge"
										value="" />
									<td><input placeholder="DD/MM/YYYY"
										class="term input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"
										type="text" id="dateOfBirth" name="dateOfBirth"
										onBlur="var formStatus = $('#dateOfBirth').validationEngine('validate');	if(!formStatus) {findAgeFromDOB(this.value,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');}"  readonly>
									</td>
									<td  align=right class="amd">Age [ Years -
										Months - Days]</td>
									<td ><input type="text" id="ageYear"
										name="ageYear" size="3" maxlength="3"
										onBlur="var formStatus = $('#ageYear').validationEngine('validate');	if(!formStatus) {findDOBFromAge(this.value,document.saveForm.ageMonth.value,document.saveForm.ageDays.value,'dateOfBirth','ageYear','ageMonth','ageDays','estimatedAge');}  "
										class="input_field_color validate[custom[onlyNumbers],max[150]]" />
										- <input type="text" id="ageMonth" name="ageMonth" size="2"
										maxlength="2"
										onBlur="var formStatus = $('#ageMonth').validationEngine('validate');	if(!formStatus) {findDOBFromAge(document.saveForm.ageYear.value,this.value,document.saveForm.ageDays.value,'dateOfBirth','ageYear','ageMonth','ageDays','estimatedAge');}"
										class="input_field_color validate[custom[onlyNumbers],max[11]]" />
										- <input type="text" id="ageDays" name="ageDays" size="2"
										maxlength="2"
										onBlur="var formStatus = $('#ageDays').validationEngine('validate');	if(!formStatus) {findDOBFromAge(document.saveForm.ageYear.value,document.saveForm.ageMonth.value,this.value,'dateOfBirth','ageYear','ageMonth','ageDays','estimatedAge');}"
										class="input_field_color validate[custom[onlyNumbers],max[31]]" />
									</td>
								</tr>
								
								<tr>
								<td  align=right>Blood Group</td>
									<td ><select name="bloodGroup" id="bloodGroup"
										class="input_field_mdropdown">
											<option value="">Select</option>
											<%
												try {
													Hashtable ht = (Hashtable) application
															.getAttribute("bloodGroupList");
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													Integer id = 0;
													String desc = "";
													int bloodGroupId = 0;
													if (form.getMasterBloodGroupTbl() != null) {
														bloodGroupId = form.getMasterBloodGroupTbl()
																.getBloodGroupId();
													}
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if (id == bloodGroupId) {
											%>
											<option selected="true" value="<%=id%>">
												<%=desc%></option>
											<%
												} else {
											%>
											<option value="<%=id%>">
												<%=desc%></option>
											<%
												}
													}
												} catch (Exception ex) {
													ex.printStackTrace();
												}
											%>
									</select></td>
									<td align="right" class="md">Nationality<span
										class="mandatory">*</span></td>
									<td ><select id="nationality"
										name="nationality"
										class="input_field_mdropdown validate[required]">
											<option value="">Select</option>
											<%
												int nId = 0;
												try {
													Hashtable ht = (Hashtable) application
															.getAttribute("nationalityList");
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													int id = 0;
													String desc = "";
													Byte nFlag = 0;
													Integer nationalityId = 0;
													if (form.getMasterNationalityTbl() != null) {
														nationalityId = form.getMasterNationalityTbl()
																.getNationalityId();
													}
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if (id == 1001) {
											%>
											<option value="<%=id%>" selected="true">
												<%=desc%></option>
											<%
												} else {
											%>
											<option value="<%=id%>">
												<%=desc%></option>
											<%
												}
													}
												} catch (Exception ex) {
													ex.printStackTrace();
												}
											%>
									</select></td>
									<td align="right">Patient Category <span
										class="mandatory">*</span></td>
									<td align="left"><select name="category" id="category"
										class="input_field_mdropdown validate[required]"
										onChange="getRegistrationAmount(this.value,'registrationFee','insuranceCompanyId');displayEmpInfo(this.value);displayEmpInfos();">
											<option value="Select">Select</option>
											<%
												try {
                                                    Hashtable ht = util.getPatientCategoryList();
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													Integer id = 0;
													String desc = "";
													int patientCategoryId = 0;
													if (form.getMasterPatientcategoryTbl() != null) {
														patientCategoryId = form.getMasterPatientcategoryTbl()
																.getPatientCategoryId();
													}
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														
														if (id != 0 ) {
															if (id == patientCategoryId) {
											%>
											<option selected="true" value="<%=id%>">
												<%=desc.toUpperCase()%></option>
											<%
												} else {
																if (id == 1001) {
											%>
											<option value="<%=id%>" selected>
												<%=desc.toUpperCase()%></option>
											<%
												} else {
											%>
											<option value="<%=id%>">
												<%=desc.toUpperCase()%></option>
											<%
												}
															}
														}
													}
												} catch (Exception ex) {
													ex.printStackTrace();
												}
											%>
											<%
												double amount = 00.00;
												try {
													int patientCatId = 1001;
													amount = util.getRegistrationAmount(patientCatId);

												} catch (Exception e) {
												}
											%>
									</select></td>
									
								</tr>
								<tr>
								<td  align="right" class="pmd">Patient Type<span
										class="mandatory">*</span>
									</td>
									<td ><select id="interPatientType"
										name="interPatientType"
										class="input_field_mdropdown validate[required]">
											<option value="">Select</option>
											<%
												try {
													Hashtable ht = util.getPatientInterCategoryType();
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													int id = 0;
													String desc = "";
													Integer patCategoryId = 0;
													if (form.getMasterInterPatCategoryTbl() != null) {
														patCategoryId = form.getMasterInterPatCategoryTbl()
																.getInterPatCategoryId();
													}
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if (id == 1) {
											%>
											<option value="<%=id%>" selected="true">
												<%=desc%></option>
											<%
												} else {
											%>
											<option value="<%=id%>" >
												<%=desc%></option>
											<%
												}
													}
												} catch (Exception ex) {
													ex.printStackTrace();
												}
											%>
									</select></td>
									<td align="right">Primary Contact Number<span
										class="mandatory">*</span></td>
									<td ><input type="text" id="mobile"
										name="mobile" minlength="10" maxlength="10"
										class="input_field_medium validate[required,custom[integer],minSize[10]]" onkeyup="this.value = this.value.replace(/[^0-9]/, '')" />
									</td>
									<!-- <td align="right">Email</td>
									<td ><input type="text" id="email" 
										name="email" onBlur="validateEmail(this.value, this.name)" placeholder="abc@xyz.com" /></td> -->
										<td align=right class="pmd">Alias</td>
									<td ><input type="text" id="alias"
										name="alias" style="text-transform: capitalize;"
										class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]"
										onkeypress="return checkQuote();" maxlength="40" /></td>
									
								</tr>
								
								<tr>
								<td align="right" class="">Emergency Contact
										Name</td>
									<td><input type="text" id="emergencyRelDesc"
										name="emergencyRelDesc" style="text-transform: capitalize;"
										class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[256]]"onkeypress="return checkQuote();" />
									</td>
									<td  align="right" class="">Emergency Contact Number</td>
									<td ><input type="text" id="emergencyNo"
										name="emergencyNo" minlength="10" maxlength="10"
										class="input_field_medium validate[optional,custom[integer],minSize[10]]" onkeyup="this.value = this.value.replace(/[^0-9]/, '')"/>
									</td>
										<td align="right">Status</td>
									<td><select id="patientStatus" name="patientStatus"
										class="input_field_mdropdown validate[optional]"
										onChange="disabletext(this.value)">
											<option value="">Select</option>
											<option value="Active">Active</option>
											<option value="Inactive">Inactive</option>

									</select></td>
								</tr>
								
								<tr>
								<td align="right" class="mand">Patient source <span
										class="mandatory">*</span></td>
									<td><select id="patientSourceId" name="patientSourceId"
										class="input_field_mdropdown validate[required]"
										onchange="patSource(this.value)">
											<option value="">Select</option>
											<%
												try {
													Hashtable ht = util.getPatientSourceList();
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													Integer id = 0;
													String desc = "";
													int laguageId = 0;
													if (form.getMasterLanguageTbl() != null) {
														laguageId = form.getMasterLanguageTbl().getLanguageId();
													}
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if (id == laguageId) {
											%>
											<option selected="true" value="<%=id%>">
												<%=desc.toUpperCase()%></option>
											<%
												} else {
											%>
											<option value="<%=id%>">
												<%=desc.toUpperCase()%></option>
											<%
												}
													}
												} catch (Exception ex) {
													ex.printStackTrace();
												}
											%>
									</select></td>
									<!-- sohaib -->
									<td align=right class="mand1">Patient Source Name </td>
									<td><input type="text" id="patientSourceName"
										style="text-transform: capitalize;" name="patientSourceName" onkeypress="return checkQuote();"
										class="input_field_medium validate[custom[onlyLetterSp],maxSize[1000]]" class=" input_field_medium validate[required]" /></td>
									<td align="right">Patient Source Address</td>
									<td ><textarea id="patientSourceAddress"
											style="text-transform: capitalize;"
											name="patientSourceAddress" onkeypress="return checkQuoteforpatientSourceAddress();"
											class="input_field_medium validate[optional,maxSize[4000]]"></textarea></td>
								</tr>
								
								<tr id="statId">
								
								<td align="right">Remarks</td>
									<td><textarea id="remarks" name="remarks"
											style="text-transform: capitalize;"
											class="input_field_medium validate[optional,maxSize[4000]]" onkeypress="return checkQuote();"></textarea></td>
									
							
					
							<td align="right" style="display:none"><label id="speDeptChange" >Speciality</label><span class="mandatory onloadRemove">*</span></td>
					 		<td style="display:none">
								<select id="deptIdAttending" name="deptIdAttending" class="input_field_mdropdown validate[required]" onchange="getRoasterDocotrsList('consultingDoctorAttending',this.value)">
									<option value="">Select</option>
				<% 					try {
										//Hashtable ht		= 	util.getDepartmentListByCondition();
										//ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										ArrayList listOfIds =	(ArrayList)departmentByCondListHt.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	departmentByCondListHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										} 
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td align="right" style="display:none"><label id="speDocChange" >Practitioner</label><span class="mandatory onloadRemove">*</span></td>
							<td style="display:none">
								<select id="consultingDoctorAttending" name="consultingDoctorAttending" class="input_field_mdropdown validate[required]" onchange="getDoctorServicePrice(this.value)">
									<option value="">Select</option>
							<%		try {
										//Hashtable ht		= 	util.getEmployeeList();
										//ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										ArrayList listOfIds =	(ArrayList)employeeListHt.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	employeeListHt.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
						<tr>
						<td align="right">Email</td>
									<td ><input type="text" id="email" 
										name="email" onBlur="validateEmail(this.value, this.name)" placeholder="abc@xyz.com" /></td>
						</tr>
								</tr>
								</table>
								<table>
								<td  align=right><a href="javascript:void(0)" id="linkColor" onclick="javascript:window.open('webcam.htm','111','scrollbars=yes;dialogWidth:750;dialogHeight:340;');  ">Capture
											Through WebCam </a>Photo</td>
									<td ><input type="file" name="file" id="file" onchange="validateSize(this)"
										value="" /></td>
										<td align=right></td>
									<td><div style="display: none;"
											id="imagePath" align="center">
											<img id="photoCard" width="104" height="127">
										</div></td>
								</table>
								
								<input type="button" value="Additional Details" id="addDetails">
								
								<!-- addd button field start here-->
								<table width="100%" border="0" id="addDetailsTab" style="display:none">
								<tr>
									<!-- <td align=right>Alias</td>
									<td ><input type="text" id="alias"
										name="alias" style="text-transform: capitalize;"
										class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]"
										onkeypress="return checkQuote();" maxlength="40" /></td> -->
										
										<td  align=right>Marital Status </td>
									<td ><select name="maritalStatus"
										id="maritalStatus" onChange="maritalStatusFun(this.value)"
										class="input_field_mdropdown validate[optional]">
											<option value="">Select</option>
											<option value="Single">Single</option>
											<option value="Married">Married</option>
											<option value="Divorced">Divorced</option>
									</select></td>
									<td  align=right>Spouse Name</td>
									<td ><input type="text" id="spouseName"
										name="spouseName" maxlength="40"
										style="text-transform: capitalize;"
										onkeypress="return checkQuote();" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" /></td>
									<td></td><td></td>
										
								</tr>
								
								<tr>
									<td align=right>Father Name</td>
									<td ><input type="text" id="fatherName"
										name="fatherName" maxlength="40"
										style="text-transform: capitalize;"
										onkeypress="return checkQuote();" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" /></td>
										<td  align="right">Mother Name</td>
									<td ><input type="text" id="motherName"
										name="motherName" maxlength="40"
										style="text-transform: capitalize;"
										onkeypress="return checkQuote();" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" />
									</td>
									<td  align=right>Religion</td>
									<td ><select name="religion" id="religion"
										class="input_field_mdropdown validate[optional]">
											<option value="">Select</option>
											<%
												try {
													Hashtable ht = (Hashtable) application
															.getAttribute("religionList");
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													Integer id = 0;
													String desc = "";
													int religionId = 0;
													if (form.getMasterReligionTbl() != null) {
														religionId = form.getMasterReligionTbl().getReligionId();
													}
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if (id == religionId) {
											%>
											<option selected="true" value="<%=id%>">
												<%=desc%></option>
											<%
												} else {
											%>
											<option value="<%=id%>">
												<%=desc%></option>
											<%
												}

													}
												} catch (Exception ex) {
													ex.printStackTrace();
												}
											%>
									</select></td>
								</tr>
								
								<tr>									
									<td align="right">Language</td>
									<td ><select id="language" name="language"
										class="input_field_mdropdown">
											<option value="">Select</option>
											<%
												try {
													Hashtable ht = (Hashtable) application
															.getAttribute("languageList");
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													Integer id = 0;
													String desc = "";
													int laguageId = 0;
													if (form.getMasterLanguageTbl() != null) {
														laguageId = form.getMasterLanguageTbl().getLanguageId();
													}
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if (laguageId != 0 && id == laguageId) {
											%>
											<option selected="true" value="<%=id%>">
												<%=desc%></option>
											<%
												} else if (id == 1053) {
											%>
											<option selected="true" value="<%=id%>"><%=desc%></option>
											<%
												} else {
											%>
											<option value="<%=id%>">
												<%=desc%></option>
											<%
												}
													}
												} catch (Exception ex) {
													ex.printStackTrace();
												}
											%>
									</select></td>
									<td align="right">Details</td>
									<td><input type="text" id="patientCategoryDesc"
										style="text-transform: capitalize;" name="patientCategoryDesc" onkeypress="return checkQuote();"/></td>
										<td align="right">Chosen For</td>
									<td><select id="chosenFor" name="chosenFor"
										class="input_field_mdropdown">
											<option value="">Select</option>
											<option value="hospital">Hospital</option>
											<option value="doctor/Practitioner">Doctor/Practitioner</option>
									</select></td>
								</tr>
								
								<tr>
								<td align="right">Secondary Contact Number</td>
									<td><input type="text" id="secContactNo"
										name="secContactNo"  minlength="10" maxlength="10"
										class="input_field_medium validate[optional,custom[integer],minSize[10]]" onkeyup="this.value = this.value.replace(/[^0-9]/, '')"/>
									</td>
									<td align="right" class="">Relationship</td>
									<td ><select name="emgRelationShip"
										id="emgRelationShip" class="input_field_mdropdown">
											<option value="">Select</option>
											<%
												try {
													Hashtable ht = (Hashtable) application
															.getAttribute("relationList");
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													Integer id = 0;
													String desc = "";
													int relationId = 0;
													if (form.getMasterRelationTblByNextkinRelationId() != null) {
														relationId = form.getMasterRelationTblByNextkinRelationId()
																.getRelationId();
													}
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if (id == relationId) {
											%>
											<option selected="true" value="<%=id%>">
												<%=desc%></option>
											<%
												} else {
											%>
											<option value="<%=id%>">
												<%=desc%></option>
											<%
												}

													}
												} catch (Exception ex) {
													ex.printStackTrace();
												}
											%>
									</select></td>
									<td  align="right">Patient Card</td>
									<td ><select id="cardId" name="cardId"
										class="input_field_mdropdown validate[optional]">
											<option value="">Select</option>
											<%
												try {
													Hashtable ht = util.getCardList();
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													int id = 0;
													String desc = "";
													Integer cardId = 0;
													if (form.getMasterCardTbl() != null) {
														cardId = form.getMasterCardTbl().getCardId();
													}
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
											%>
											<option value="<%=id%>">
												<%=desc%></option>
											<%
												}
												} catch (Exception ex) {
													ex.printStackTrace();
												}
											%>
									</select></td>
									
								</tr>
								<tr>
									<td align="right">Occupation
										Details 
									</td>
									<td ><select name="occupationDesc"
										id="occupationDesc"
										class="input_field_mdropdown validate[optional]">
											<option value="">Select</option>
											<option value="Agriculture">Agriculture</option>
											<option value="Bussiness">Bussiness</option>
											<option value="Employee">Employee</option>
											<option value="Housewife">Housewife</option>
											<option value="Labour">Labour</option>
											<option value="other">Other</option>
											<option value="Retired">Retired</option>
											<option value="Service">Service</option>
											<option value="Student">Student</option>
											<!-- <input type="text" id="occupationDesc" name="occupationDesc" style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[256]]" />  -->    
											</select>											
											</td> 
											
											<td  align=right>Next of Kin Relationship</td>
									<td ><select name="nextToKeenRelationship"
										id="nextToKeenRelationship" class="input_field_mdropdown">
											<option value="">Select</option>
											<%
												try {
													Hashtable ht = (Hashtable) application
															.getAttribute("relationList");
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													Integer id = 0;
													String desc = "";
													int relationId = 0;
													if (form.getMasterRelationTblByNextkinRelationId() != null) {
														relationId = form.getMasterRelationTblByNextkinRelationId()
																.getRelationId();
													}
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if (id == relationId) {
											%>
											<option selected="true" value="<%=id%>">
												<%=desc%></option>
											<%
												} else {
											%>
											<option value="<%=id%>">
												<%=desc%></option>
											<%
												}

													}
												} catch (Exception ex) {
													ex.printStackTrace();
												}
											%>
									</select></td>
									<td  align=right>Next of Kin Name</td>
									<td ><input type="text" id="nextkinName"
										maxlength="40" name="nextkinName"
										style="text-transform: capitalize;"
										onkeypress="return checkQuote();" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" />
									</td>
									
								</tr>
								<tr>
								<td  align=right>Patient Source Email</td>
									<td><input type="text" id="patientSourceEmail"
										name="patientSourceEmail" onBlur="validateEmail(this.value, this.name)" /></td>
								<td align=right>Company Details</td>
									<td ><select id="insuranceCompanyId"
										name="insuranceCompanyId" class="input_field_mdropdown "
										onChange="changeRegAmt();">
											<option value="">Select</option>
											<%
												try {
													Hashtable ht = util.getInsuranceDetailsList();
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													int id = 0;
													String desc = "";
													Integer insuranceId = 0;
													if (form.getMasterNationalityTbl() != null) {
														insuranceId = form.getMasterNationalityTbl()
																.getNationalityId();
													}
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
											%>
											<option value="<%=id%>">
												<%=desc%></option>
											<%
												}
												} catch (Exception ex) {
													ex.printStackTrace();
												}
											%>
									</select></td>
									<td  align="right">Patient Source Contact no.</td>
									<td ><input type="text"
										id="patientSourceSontactno" name="patientSourceSontactno"
										maxlength="15"
										class="input_field_medium validate[optional,custom[integer],minSize[10]]" onkeyup="this.value = this.value.replace(/[^0-9]/, '')" /></td>
										</tr>
										<tr>
									<td align=right>Details</td>
									<td><input type="text" disabled id="otherAmbulanceDesc"
										style="text-transform: capitalize;" name="otherAmbulanceDesc"
										onkeypress="return checkQuote();" class="input_field_medium validate[optional,maxSize[256]]" /></td>
										<td align="right">Ambulance</td>
									<td><select id="ambulanceDetails" name="ambulanceDetails"
										class="input_field_mdropdown validate[optional]"
										onChange="ambulanceDetailsFun(this.value);">
											<option value="">Select</option>
											<option value="IAAmbulance">IA Ambulance</option>
											<option value="otherAmbulance">Other Ambulance</option>
									</select></td>
									
								</tr>
							</table>
								
								<!-- addd button field end here-->
								
								
								
								<table width="100%" border="0">
								<!-- extra fileds start here-->
								<tr id="whiteCardValues" style="display: none; width: 100%;">
									<td width="25%" align="right">WhiteCard Number<span
										class="mandatory">*</span>
									</td>
									<td width="25%"><input type="text" id="whiteCardNumber"
										name="whiteCardNumber" style="text-transform: capitalize;"
										class="input_field_medium validate[required,custom[onlyLetterNumber],maxSize[50]]"
										maxlength="50" /></td>
								</tr>
								<tr id="employeeIdValues" style="display: none; width: 100%;">
									<td width="25%" align="right">Employee ID<span
										class="mandatory">*</span>
									</td>
									<td width="25%"><input type="text" id="ehsEmployeeId"
										name="ehsEmployeeId" style="text-transform: capitalize;"
										class="input_field_medium validate[required,custom[onlyLetterNumber],maxSize[50]]"
										maxlength="50" /></td>
								</tr>
								<tr>
								<!--<td width="25%" align="right">Occupation Details</td>
									<td width="25%" ><input type="text" id="occupationDesc" name="occupationDesc" style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[256]]" />        </td> -->	
								</tr>
								<!-- extra fileds end here-->
								
								<!--<tr style="display: none;" id="statId">
									
									
								</tr>-->
								<td style="display:none" width="25%" align="right">Rt no</td>
								<td  style="display:none" width="25%"><input type="text" id="Rtno" name="Rtno"
									Readonly="true" /></td>
							</table>
						</td>
					</tr>
					<tr>
						<td width="50%" align="left">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td colspan="2" align="left">
											<fieldset class="step">
												<legend>Mailing Address </legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td width="50%" align=right>Pincode  </td>
										<td width="50%"><input type="text" id="corrPincode"
											name="corrPincode" size=6 maxlength="6"
											class="input_field_medium validate[optional]"
											onBlur="getCorrPincode()" onkeyup="this.value = this.value.replace(/[^0-9]/, '')" /></td>
									</tr>
									<tr>
										<td width="35%" align="right" class="md">House No. /
											Street<span
										class="mandatory">*</span></td>
										<td><input type="text" id="corrHsno" name="corrHsno" 
											style="text-transform: uppercase;"onkeypress="return checkQuote();"
											class="input_field_medium validate[required,maxSize[100]]"
											maxlength="100"/ ></td>
									</tr>
									<tr>
										<td width="50%" align="right" class="md">Location<span
										class="mandatory">*</span></td>
										<td><input type="text" id="corrStreet" name="corrStreet"
											style="text-transform: uppercase;" onkeypress="return checkQuote();" 
											class="input_field_medium validate[required,maxSize[100]]"
											maxlength="100" /></td>
									</tr>
									<tr>
										<td width="50%" align="right" class="md">City<span
										class="mandatory">*</span></td>
										<td><input type="text" id="corrCity" name="corrCity" 
											style="text-transform: uppercase;" onkeypress="return checkQuote();" 
											class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]"
											maxlength="40" /></td>
									</tr>

									<tr>
										<td width="50%" align="right">Country <span
											class="mandatory">*</span></td>
										<td><select id="correspondenceCountry"
											name="correspondenceCountry"
											class="input_field_mdropdown validate[required]"
											onChange="getStates(this.value,'correspondenceState');">
												<OPTION value="">Select</OPTION>
												<%
													int coId = 0;
													try {
														Hashtable ht = (Hashtable) application
																.getAttribute("countryWithFlagList");
														ArrayList listOfIds = (ArrayList) ht.get("Ids");
														Integer id = 0;
														String desc = "";
														int countryId = 0;
														if (form.getMasterCountryTbl() != null) {
															countryId = form.getMasterCountryTbl().getCountryId();
														}
														for (int i = 0; i < listOfIds.size(); i++) {
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();
															String[] couAr = desc.split("@");
															int countryFlag = 0;
															if (couAr != null && couAr[1] != null
																	&& !couAr[1].equals("")) {
																countryFlag = Integer.parseInt(couAr[1]);
																if (countryFlag == 1) {
																	coId = id;
																}
															}
															if (countryId != 0 && id == countryId) {
												%>
												<option selected="true" value="<%=id%>">
													<%=couAr[0]%></option>
												<%
													} else if (countryId == 0 && countryFlag == 1) {
												%>
												<option selected="true" value="<%=id%>">
													<%=couAr[0]%></option>
												<%
													} else {
												%>
												<option value="<%=id%>">
													<%=couAr[0]%></option>
												<%
													}

														}
													} catch (Exception ex) {
														ex.printStackTrace();
													}
												%>
										</select></td>
									</tr>
									<tr>
										<td width="50%" align="right">State</td>
										<td><select id="correspondenceState"
											name="correspondenceState"
											class="input_field_mdropdown validate[optional]"
											onChange="getDistricts(this.value,'correspondenceDistrict')">
												<option value="">Select</option>
												<%
													int lid = 0;
													int ssid = 0;
													try {
														lid = coId;
														if (form.getMasterCountryTbl() != null) {
															lid = form.getMasterCountryTbl().getCountryId();
														}
														//Hashtable ht= util.getStatesListByCountry(lid);
														Hashtable ht = util.getStatesListForPatReg(lid + "");
														ArrayList listOfIds = (ArrayList) ht.get("Ids");
														Integer id = 0;
														String desc = "";
														int stateId = 1094;
														if (form.getMasterStateTbl() != null) {
															stateId = form.getMasterStateTbl().getStateId();
														}
														for (int i = 0; i < listOfIds.size(); i++) {
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();
															String[] couAr = desc.split("@");

															int stateFlag = 0;
															if (couAr != null && couAr[1] != null
																	&& !couAr[1].equals("")) {
																stateFlag = Integer.parseInt(couAr[1]);
																if (stateFlag == 1) {
																	ssid = id;
																}
															}
															if (stateId != 0 && id == stateId) {
												%>
                                               
												<option selected="true" value="<%=id%>">
													<%=couAr[0]%></option>
												<%
													} else if (stateId == 0 && stateFlag == 1) {
												%>
												<option selected="true" value="<%=id%>">
													<%=couAr[0]%></option>
												<%
													} else {
												%>
												<option value="<%=id%>">
													<%=couAr[0]%></option>
												<%
													}

														}
													} catch (Exception ex) {
														ex.printStackTrace();
													}
												%>
										</select></td>
									</tr>
									<tr>
										<td width="50%" align="right">District</td>
										<td><select id="correspondenceDistrict"
											name="correspondenceDistrict"
											class="input_field_mdropdown validate[optional]">
												<option value="">Select</option>
												<%
													try {
														int stateId = 1094;
														if (form.getMasterStateTbl() != null) {
															stateId = form.getMasterStateTbl().getStateId();
														}
														Hashtable ht = util.getDistrictListByState(stateId);
														ArrayList listOfIds = (ArrayList) ht.get("Ids");
														Integer id = 0;
														String desc = "";
														int districtId = 0;
														if (form.getMasterDistrictTbl() != null) {
															districtId = form.getMasterDistrictTbl().getDistrictId();
														}
														for (int i = 0; i < listOfIds.size(); i++) {
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();
															if (id == districtId) {
												%>
												<option selected="true" value="<%=id%>">
													<%=desc%></option>
												<%
													} else {
												%>
												<option value="<%=id%>">
													<%=desc%></option>
												<%
													}

														}
													} catch (Exception ex) {
														ex.printStackTrace();
													}
												%>
										</select></td>
									</tr>
									<!--<tr >
										<td align=right >Pincode </td>
										<td ><input type="text" id="corrPincode" name="corrPincode"  size=6 maxlength="6" class="input_field_medium validate[optional,custom[onlyNumbers, minSize[4],maxSize[6]]]" />        </td>
									</tr>-->
									<tr>
										<td align=right>Phone</td>
										<td><input type="text" id="corrPhone" name="corrPhone" minlength="10" maxlength="10"
											class="input_field_medium validate[optional,custom[integer],minSize[10],maxSize[10]]" onkeyup="this.value = this.value.replace(/[^0-9]/, '')" />
										</td>
									</tr>
								</tbody>
							</table>
						</td>
						<td width="50%" align="right"><table width="100%">
								<tbody>
									<%
										if (request.getAttribute("PerBean") != null) {
											perForm = (PermanentAddressTbl) request.getAttribute("PerBean");
										}
									%>
									<tr align="left">
										<td width="50%" align="left"><fieldset class="step">
												<legend>Permanent Address</legend>
											</fieldset></td>
										<Td align="center" bgcolor="#D3DCE3">Copy from - <input
											type="checkbox" id="paCopyFromCA" name="paCopyFromCA"
											onClick="fillAddressDetails(this.checked,'permanent','correspondence')" />
											Mailing
										</td>
									</tr>
									<tr>
										<td width="50%" align=right>Pincode</td>
										<td width="50%"><input type="text" id="permanentPinCode"
											name="permanentPinCode" size="6" maxlength="6"
											class="input_field_medium validate[custom[onlyNumbers,minSize[6], maxSize[6]]]"
											onBlur="getPermPincode();" onkeyup="this.value = this.value.replace(/[^0-9]/, '')" /></td>
									</tr>
									<tr>
										<input type="hidden" id="permanentAddressId"
											name="permanentAddressId" />
										<td width="40%" align=right>House No. / Street</td>
										<td><input type="text" id="permanentHouseNo"
											name="permanentHouseNo" style="text-transform: uppercase;"
											maxlength="100" class="input_field_medium" onkeypress="return checkQuote();"/></td>
									</tr>
									<tr>
										<td align=right>Location</td>
										<td><input type="text" id="permanentStreet" onkeypress="return checkQuote();" 
											name="permanentStreet" style="text-transform: uppercase;"
											maxlength="100" class="input_field_medium validate[maxSize[100]]" /></td>
									</tr>
									<tr>
										<td align=right>City</td>
										<td><input type="text" id="permanentCity" onkeypress="return checkQuote();" 
											name="permanentCity" style="text-transform: uppercase;"
											maxlength="40"
											class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" /></td>
									</tr>

									<tr>
										<td align=right>Country</td>
										<td><select id="permanentCountry" name="permanentCountry"
											onChange="getStates(this.value,'permanentState')"
											class="input_field_mdropdown">
												<OPTION value="">Select</OPTION>
												<%
													int cId = 0;
													try {
														Hashtable ht = (Hashtable) application
																.getAttribute("countryWithFlagList");
														ArrayList listOfIds = (ArrayList) ht.get("Ids");
														int id = 0;
														String desc = "";
														int countryId = 0;
														if (perForm.getMasterCountryTbl() != null) {
															countryId = perForm.getMasterCountryTbl().getCountryId();
														}
														for (int i = 0; i < listOfIds.size(); i++) {
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();
															String[] couAr = desc.split("@");
															int countryFlag = 0;
															if (couAr != null && couAr[1] != null
																	&& !couAr[1].equals("")) {
																countryFlag = Integer.parseInt(couAr[1]);
																if (countryFlag == 1) {
																	cId = id;
																}
															}
															if (id == countryId || countryFlag == 1) {
												%>
												<option selected="true" value="<%=id%>">
													<%=couAr[0]%></option>
												<%
													} else {
												%>
												<option value="<%=id%>">
													<%=couAr[0]%></option>
												<%
													}

														}
													} catch (Exception ex) {
														ex.printStackTrace();
													}
												%>
										</select></td>
									</tr>
									<tr>
										<td align=right>State</td>
										<td><select id="permanentState" name="permanentState"
											class="input_field_mdropdown"
											onChange="getDistricts(this.value,'permanentDistrict')">
												<OPTION value="">Select</OPTION>
												<%
													int plid = 0;
													int sssid = 0;
													try {
														plid = cId;
														if (perForm.getMasterCountryTbl() != null) {
															plid = perForm.getMasterCountryTbl().getCountryId();
														}
														Hashtable ht = util.getStatesListForPatReg(plid + "");
														ArrayList listOfIds = (ArrayList) ht.get("Ids");
														Integer id = 0;
														String desc = "";
														int stateId = 1094;
														if (perForm.getMasterStateTbl() != null) {
															stateId = perForm.getMasterStateTbl().getStateId();
														}
														for (int i = 0; i < listOfIds.size(); i++) {
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();
															String[] couAr = desc.split("@");

															int stateFlag = 0;
															if (couAr != null && couAr[1] != null
																	&& !couAr[1].equals("")) {
																stateFlag = Integer.parseInt(couAr[1]);
																if (stateFlag == 1) {
																	sssid = id;
																}
															}
															if (stateId != 0 && id == stateId) {
												%>
												<option selected="true" value="<%=id%>">
													<%=couAr[0]%></option>
												<%
													} else if (stateId == 0 && stateFlag == 1) {
												%>
												<option selected="true" value="<%=id%>">
													<%=couAr[0]%></option>
												<%
													} else {
												%>
												<option value="<%=id%>">
													<%=couAr[0]%></option>
												<%
													}
														}
													} catch (Exception ex) {
														ex.printStackTrace();
													}
												%>
										</select></td>
									</tr>
									<tr>
										<td width="50%" align="right">District</td>
										<td><select id="permanentDistrict"
											name="permanentDistrict"
											class="input_field_mdropdown validate[optional]">
												<option value="">Select</option>
												<%
													try {
														int stateId = 1094;
														if (form.getMasterStateTbl() != null) {
															stateId = form.getMasterStateTbl().getStateId();
														}
														Hashtable ht = util.getDistrictListByState(stateId);
														ArrayList listOfIds = (ArrayList) ht.get("Ids");
														Integer id = 0;
														String desc = "";
														int districtId = 0;
														if (form.getMasterDistrictTbl() != null) {
															districtId = form.getMasterDistrictTbl().getDistrictId();
														}
														for (int i = 0; i < listOfIds.size(); i++) {
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();
															if (id == districtId) {
												%>
												<option selected="true" value="<%=id%>">
													<%=desc%></option>
												<%
													} else {
												%>
												<option value="<%=id%>">
													<%=desc%></option>
												<%
													}
														}
													} catch (Exception ex) {
														ex.printStackTrace();
													}
												%>
										</select></td>
									</tr>
									<!--<tr >
									<td align=right>Pincode </td>
									<td ><input type="text" id="permanentPinCode" name="permanentPinCode" size="6"  maxlength="6" class="input_field_medium validate[custom[onlyNumbers,minSize[6], maxSize[6]]]"/>        </td>
								</tr>-->
									<tr>
										<td align=right>Phone</td>
										<td><input type="text" id="permanentPhoneNum" name="permanentPhoneNum"  minlength="10" maxlength="10"
											class="input_field_medium validate[optional,custom[integer],minSize[10],maxSize[10]]" onkeyup="this.value = this.value.replace(/[^0-9]/, '')" />
										</td>
									</tr>
								</tbody>
							</table></td>
					</tr>
					<%
						int patCatId = 0;
						if (form.getMasterPatientcategoryTbl() != null) {
							patCatId = form.getMasterPatientcategoryTbl()
									.getPatientCategoryId();
						}
					%>
					<tr id="empinfo" style="display: none;">
						<td colspan="2">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td colspan="2" align="left"><fieldset class="step">
												<legend>Hospital Employee </legend>
											</fieldset></td>
									</tr>
									<tr>
										<td width="50%" align=right>Employee Name <span
											class="mandatory">*</span></td>
										<!--<td width="50%"  ><input type="text" id="employeeId" name="employeeId"  class="input_field_medium validate[required,custom[onlyLetterNumber],maxSize[14]]"  /></td>-->
										<td width="50%"><select name="employeeId"
											id="employeeId"
											class="input_field_mdropdown validate[required]">
												<option value="">Select</option>
												<%
													try {
														Hashtable ht = util.getEmployeeListActive();
														ArrayList listOfIds = (ArrayList) ht.get("Ids");
														Long hodId = 0L;
														if (form.getEmpDetailsTbl() != null) {
															hodId = form.getEmpDetailsTbl().getEmployeeId();
														}
														int id = 0;
														String desc = "";
														if (listOfIds != null) {
															for (int i = 0; i < listOfIds.size(); i++) {
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if (hodId == id) {
												%>
												<option selected value="<%=id%>"><%=desc%>
												</option>
												<%
													} else {
												%>
												<option value="<%=id%>">
													<%=desc%></option>
												<%
													}
															}
														}
													} catch (Exception ex) {
														ex.printStackTrace();
													}
												%>
										</select></td>
									</tr>
									<tr>
										<td align=right>Relationship with Patient <span
											class="mandatory">*</span>
										</td>
										<td><select name="empployeeRelationship"
											id="empployeeRelationship"
											class="input_field_mdropdown validate[required]">
												<option value="">Select</option>
												<%
													try {
														Hashtable ht = util.getRelationList();
														ArrayList listOfIds = (ArrayList) ht.get("Ids");
														Integer id = 0;
														String desc = "";
														int relationId = 0;
														if (form.getMasterRelationTblByEmployeeRelationId() != null) {
															relationId = form
																	.getMasterRelationTblByEmployeeRelationId()
																	.getRelationId();
														}
														for (int i = 0; i < listOfIds.size(); i++) {
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();
															if (id == relationId) {
												%>
												<option selected="true" value="<%=id%>">
													<%=desc%></option>
												<%
													} else {
												%>
												<option value="<%=id%>">
													<%=desc%></option>
												<%
													}
														}
													} catch (Exception ex) {
														ex.printStackTrace();
													}
												%>
										</select></td>
									</tr>
								</tbody>
							</table>
						</td>
					</tr>
					<tr id="authorizeinfo" style="display:none;">
					<td colspan="2"> 
						<table width="100%">
							<tbody>
								<tr align="left">
									<td colspan="2" align="left"><fieldset class="step">
										<legend>Reference Employee  </legend>
										</fieldset></td>
									
								</tr>
								<tr >
									<td width="50%" align=right>Employee Name <span class="mandatory">*</span></td>
									<td  width="50%" >
										<select name="authEmployeeId" id="authEmployeeId" class="input_field_mdropdown validate[required]">	
										<option value="">Select</option>
									<%	 try{
											Hashtable ht= util.getEmployeeListActive();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Long	hodId=0L;
											if(form.getEmpDetailsTbl()!=null){
												hodId	=	form.getEmpDetailsTbl().getEmployeeId();
											}
											int id=0; String desc="";
											if(listOfIds!=null){
												for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString(); 
													if(hodId==id){%>
														<option selected value="<%=id%>" ><%=desc%> </option>
									<%				}else{%>
														<option value="<%=id%>" > <%=desc%></option>
									<%				}
												} 
											}
										} catch(Exception ex){
											ex.printStackTrace();
										} 	%>  
										</select>
									</td>
								</tr>
							</tbody>
						</table>
					</td>
				</tr>
					<tr align="left" id="ufile">
						<td colspan="2" align="left"><fieldset class="step">
								<legend>Upload Files </legend>
							</fieldset></td>
					</tr>
					<tr id="tfile">
						<td colspan="2">
							<table id="fileTable" name="fileTable" width="100%" border="0">
							</table> <input type="hidden" id="fileTableLength" name="fileTableLength"
							value="0" />
						</td>
					</tr>
					<tr id="afile">
						<td colspan="2" align="right"><input type="button" id="add"
							name="add" value="Add Files" onClick="addFileRows()" /></td>
					</tr>
					<%
						if (request.getAttribute("patImageList") != null) {
							ArrayList imgList = (ArrayList) request
									.getAttribute("patImageList");
							if (imgList != null && imgList.size() > 0) {
					%>
					<tr align="left">
						<td colspan="2">
							<table border="0" width="100%">
								<tr>
									<td colspan="6" align="left"><fieldset class="step">
											<legend>Uploaded Files </legend>
										</fieldset></td>
								</tr>
								<tr class="hder">
									<td>S No</td>
									<td>Card Details</td>
									<td>Document Number</td>
									<td>Expiry Date</td>
									<td>Issue Date</td>
									<td>Duration Of stay</td>
									<td>Image</td>
								</tr>
								<%
									int h = 1;
											Iterator imgIt = imgList.iterator();
											while (imgIt.hasNext()) {
												PatientDocumentUploadTbl doc = (PatientDocumentUploadTbl) imgIt
														.next();
												String docType = "";
												String docNo = "";
												String expDate = "";
												String issueDate = "";
												int durationOfStay = 0;
												byte[] image = null;
												if (doc.getMasterIdCardTbl() != null) {
													docType = doc.getMasterIdCardTbl().getIdCardDesc();
												}
												if (doc.getDocumentNumber() != null) {
													docNo = doc.getDocumentNumber();
												}
												if (doc.getExpiryDate() != null) {
													expDate = upSdf.format(doc.getExpiryDate());
												}
												if (doc.getIssueDate() != null) {
													issueDate = upSdf.format(doc.getIssueDate());
												}
												if (doc.getDurationOfStay() != null) {
													durationOfStay = doc.getDurationOfStay();
												}
												if (doc.getImage() != null) {
													image = Base64.encodeBase64(doc.getImage());
												}
												if (docType.equalsIgnoreCase("Passport")) {
													if (docNo == null && docNo.equals(" ")) {
								%>
								<script>
									alert("Passport Details To Be Filled");
								</script>
								<%
									}
												}
								%>
								<tr>
									<td><%=h%></td>
									<td><%=docType%></td>
									<td><%=docNo%></td>
									<td><%=expDate%></td>
									<td><%=issueDate%></td>
									<td><%=durationOfStay%></td>
									<%
										if (doc.getImage() != null) {
														image = Base64.encodeBase64(doc.getImage());
									%>
									<td class="Imglnk"><a
										href="javascript:showBlogImage('<%=new String(image)%>','<%=docType%>'); "><%=docType%></a></td>
									<%
										} else {
									%>
									<td>No Image</td>
									<%
										}
									%>
								</tr>
								<%
									h++;
											}
								%>
							</table>
						</td>
					</tr>
					<%
						}
						}
					%>
					<tr>
						<td colspan="2">
							<table width="100%" border="0">
								<tbody>
									<tr id="payd" align="left">
										<td colspan="4" align="left"><fieldset class="step">
												<legend>Payment Details </legend>
											</fieldset></td>
									</tr>
									<tr id="paym">
										<td width="50%" align=right>Payment Mode <span
											class="mandatory">*</span></td>
										<td width="53%" colspan="3">
											<%
												try {
													Hashtable ht = (Hashtable) application
															.getAttribute("paymentModeList");
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													Integer id = 0;
													String desc = "";
													int patientModeId = 0;
													if (form.getMasterPaymentModeTbl() != null) {
														patientModeId = form.getMasterPaymentModeTbl()
																.getPaymentModeId();
													}
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if (patientModeId > 0 && patientModeId == id) {
											%> <input
											type="radio" name="paymentMode" checked value="<%=id%>"
											onClick="paymentDetails(this.value)"><%=desc%> <%
 	break;
 			} else if (id == 1001 || id == 1002 || id == 1003
 					|| id == 1004 || id==1006 || id==1008  || id==1009 ) {
 				if (id == 1001 || i == 0) {
 %> <input type="radio"
											name="paymentMode" checked value="<%=id%>"
											onClick="paymentDetails(this.value)"><%=desc%> <%
 	} else {
 %>
											<input type="radio" name="paymentMode" value="<%=id%>"
											onClick="paymentDetails(this.value)"><%=desc%> <%
 	}
 			}
 		}
 	} catch (Exception ex) {
 	}
 %> <!--<input type="radio" name="paymentMode" value="Cash" id="cash" checked onclick="paymentDetails(this.value)">Cash
										<input type="radio" name="paymentMode" value="Debit Card" id="debitCard"  onclick="paymentDetails(this.value)">Debit Card
										<input type="radio" name="paymentMode" value="Credit Card" id="creditCard"  onclick="paymentDetails(this.value)">Credit Card -->
										</td>
									</tr>
									<tr id="chName" style="display: none;">
										<td align="right" style='display:none'>Card Holder Name <span
											class="mandatory">*</span></td>
										<td   style='display:none'  ><input type="text" id="cardHolderName"
											style="text-transform: capitalize;" name="cardHolderName"
											class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" /></td>
										<td class="Card_No" align=right>Card No. <span class="mandatory">*</span></td>
										<td class="Card_No"><input type="text" id="cradNo" name="cradNo"
											maxlength="16"
											class="input_field_medium validate[required,custom[onlyNumbers],minSize[4],maxSize[16]]" /></td>
									</tr>
									<tr id="chequeNeftRnoRow" style="display: none;">
										<td align="right">Cheque/NEFT R.No<span class="mandatory">*</span></td>
										<td><input type="text" id="chequeNeftRno"
											name="chequeNeftRno"
											class="input_field_medium validate[required]" /></td>
									</tr>
									<tr id="tidRow" style="display: none;">
										<td align="right" class="tan">Tid No</td>
										<td><input type="text" id="tidNo" name="tidNo"
											class="input_field_medium validate[optional]" /></td>
									</tr>
									<tr id="chequeDateRow" style="display: none;">
										<td align="right">Cheque Date<span class="mandatory">*</span></td>
										<td><input type="text" name="chequeDate1"
											id="chequeDate1"
											class="input_field_medium validate[required]" /></td>
									</tr>
									<tr id="cno" style="display: none;">
										<td align="right" class="inv">Invoice No.</td>
										<td><input type="text" id="approvalNo" name="approvalNo"
											maxlength="16"
											class="input_field_medium validate[optional,custom[onlyNumbers],maxSize[16]]" /></td>
										<td align="right" class="ban">Bank Name</td>
										<td>
											<!-- <input type="text" id="bankName" style="text-transform:capitalize;" name="bankName" maxlength="16" class="input_field_medium validate[optional,custom[onlyLetterSp]]" /> -->
											<select id="bankName" name="bankName"
											class="input_field_mdropdown validate[required]">
												<option value="">Select</option>
												<%
													try {
														Hashtable ht = util.getBankList();
														ArrayList listOfIds = (ArrayList) ht.get("Ids");
														int id = 0;
														String desc = "";
														for (int i = 0; i < listOfIds.size(); i++) {
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();
												%>
												<option value="<%=id%>"><%=desc%></option>
												<%
													}
													} catch (Exception ex) {
														ex.printStackTrace();
													}
												%>
										</select>
										</td>

									</tr>
									<tr id="appNo" style="display: none;">
										<td align=right>Batch No.</td>
										<td><input type="text" id="batchNo" name="batchNo"
											maxlength="16"
											class="input_field_medium validate[optional,custom[onlyNumbers]]" /></td>
										<td align=right>Card Type</td>
										<td><select name="cardType" id="cardType">
												<option value="">select</option>
												<option value="VISA">VISA</option>
												<option value="MASTER">MASTER</option>
												<option value="MASTERO">MASTERO</option>
												<option value="AMEX">AMEX</option>
										</select></td>
									</tr>
									<tr id="expDt" style="display: none">
										<td align="right"  style="display:none" >Valid Date/Exp Date/Issue Date<span
											class="mandatory">*</span></td>
										<td colspan="3"  style="display:none" ><input type="text" name="expiryDate"
											id="expiryDate" placeholder="MM/YYYY" size="7"
											class="input_field_medium validate[required, text-input datepicker]"
											readOnly></td>
									</tr>
									<tr id="ramt">
										<td width="50%" align="right">Registration Amount <span
											class="mandatory">*</span>
										</td>
										<td width="53%" colspan="3"><input type="text"
											id="registrationFee" size="5" name="registrationFee"
											value="<%=amount%>"
											class="input_field_medium validate[required]" readonly /> <input
											type="hidden" id="glAcc" name="glAcc" readonly /></td>
									</tr>
									<tr id="radDis" >
										<td width="50%" align="right">Discount
										<td width="53%" colspan="3"><input type="checkbox"
											id="rgdiscount" name="rgdiscount" onclick="discountDetails()"></input></td>
									</tr>
									<tr id="disDetails" style="display: none;">
										<td align="right">Discount Amount <span class="mandatory">*</span></td>
										<td><input type="text" id="disAmount"
											style="text-transform: capitalize;" name="disAmount"
											class="input_field_medium validate[required,custom[amount]]"
											onBlur="GetDiscPercentage()" /></td>

									</tr>
									<tr id="perDetails" style="display: none;">
										<td align=right>Discount Percentage ( % ) <span
											class="mandatory">*</span></td>
										<td><input type="text" id="disPerc" name="disPerc"
											maxlength="4" onBlur="GetDiscAmount()"
											class="input_field_medium validate[required]" /></td>
									</tr>
									<tr id="netDetails" style="display: none;">
										<td align=right>Net Amount<span class="mandatory">*</span></td>
										<td><input type="text" id="netAmount" name="netAmount"
											maxlength="4" readOnly
											class="input_field_medium validate[required]" /></td>
									</tr>
									<tr id="disRemarks" style="display: none;">
										<td align=right>Remarks<span class="mandatory">*</span></td>
										<td><textarea id="discountRemarks" name="discountRemarks"
												class="input_field_medium validate[required]"></textarea></td>
									</tr>
									<tr>
										<input type="hidden" id="printPatientId" name="printPatientId" />
										
										
										<th class=tblFooters align=right colSpan=5>
											&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp; <input type="button"
											name="authenticate" id="authenticate" value="Authenticate" />
											<%
												if (request.getAttribute("buttonText") != null) {
													if (request.getAttribute("buttonText").equals("update")) {
											%>
											<input type="button" name="pay" id="pay" value="Pay"
											style="display: none;"> <input type="button"
											name="sticker" id="sticker" value="Pat Sticker"
											onClick="stickerr();"> <input type="button"
											name="printIdCard" id="printIdCard" value="ID Card Print"
											onClick="printPatient();"> <input type="button"
											name="print" id="print" value="Form Print"
											onClick="printPatientDetails();"> <input
											type="button" name="update" id="update" value="Update"
											class="addPointerEvents" onClick="set('update');"> <input type="button"
											name="reset" id="reset" value="Reset" onClick="loadValues();">
											<input type="button" value="View History"
											onClick="viewHistory()"> <%
											}
 	                                        } else {
                                            %> <input type="button" name="save" id="save"
											value="Save" class="addPointerEvents" onClick="set('save'); return checkValidation()">
											<input type="Reset" name="reset" id="reset" value="Reset">
											<%
												}
											%> <input type="hidden" id="dispatch" name="dispatch" /> <input
											type="hidden"
											name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY%>"
											value='<%=session.getAttribute("org.apache.struts.action.TOKEN")%>' />
											
											<input type="hidden" id="photVal" name="photVal" />
												<input type="hidden" id="imageFromAadhaar" name="imageFromAadhaar" />
									
											 <input	type="hidden" id="dueFlag" name="dueFlag" value="" /> <input
											type="hidden" id="convertedFlag" name="convertedFlag"
											value="" /> <input type="hidden" id="convertedflag"
											name="convertedflag" value="" /> <input type="hidden"
											id="authenticatedBy" name="authenticatedBy" value="" /> <input
											type="hidden" id="transactionId" name="transactionId"
											value="1001" /> <input type="hidden" id="disAmountDue"
											name="disAmountDue" value="" /> <input type="hidden"
											id="pinId" name="pinId" />
											<input type="hidden" id="isMigreated" name="isMigreated" />
										</th>
									</tr>
								</tbody>
							</table>
						</td>
				</table>
			</form>
			<div id="patientCategory-content"></div>
			<div id="blog-image-modal"></div>
		</div>
	</div>
	<script>
	$(document).ready(function(){
  $("#addDetails").click(function(){
    $("#addDetailsTab").toggle();
  });
  	<%if (request.getAttribute("buttonText") == null || !request.getAttribute("buttonText").equals("update")) {%>
  		$("select[name='category'] option[value='1001']").attr("selected", false);
	  	$("select[name='category'] option[value='1003']").attr("selected", true);
	    $("select[name='patientSourceId'] option[value='1']").attr("selected", true);
	<%}%>
});
	</script>
<!--- terms and condition start here -->

<div class="popUpTermsDiv" id="popUpTermsDiv" style="display:none">
  <div class="popUpTermsChildDiv" id="popUpTermsChildDiv" >
	  <p>I am voluntarily sharing my Aadhaar Number / Virtual ID issued by the Unique Identification Authority of India (&quot;UIDAI&quot;), and my demographic information for the purpose of creating an Ayushman Bharat Health Account number (&quot;ABHA number&quot;) and Ayushman Bharat Health Account address (&quot;ABHA Address&quot;). I authorize NHA to use my Aadhaar number / Virtual ID for performing Aadhaar based authentication with UIDAI as per the provisions of the Aadhaar (Targeted Delivery of Financial and other Subsidies, Benefits and Services) Act, 2016 for the aforesaid purpose. I understand that UIDAI will share my e-KYC details, or response of &quot;Yes&quot; with NHA upon successful authentication.</p>
	  <p>I consent to usage of my ABHA address and ABHA number for linking of my legacy (past) health records and those which will be generated during this encounter.</p>
	  <p>I authorize the sharing of all my health records with healthcare provider(s) for the purpose of providing healthcare services to me during this encounter.</p>
	  <p>I consent to the anonymization and subsequent use of my health records for public health purposes.</p>
	  <p>I confirm that I have duly informed and explained the beneficiary of the contents of consent for aforementioned purposes.</p>
	  
	  <div id="ClosePopUpDiv">
		  <div name="ClosePopUp" id="ClosePopUpImg" onclick="closeTerms()" style="float:left;display: inline-block; ">
		  <img src="images/x.png"></div>
	  </div>
  </div>
</div>

<style>
.popUpTermsDiv{	
    height: 100%;
    width: 100%;
    position: fixed;
    left: 0px;
    top: 0px;
    z-index: 1;
	background: rgba(0, 0, 0, 0.52) !important;
	clear:both;
	}
	
	.popUpTermsChildDiv{
		position: fixed;
		opacity: 2;
    z-index: 2;
    width:  50%;
    left: 24%;
	top: 5%;
	background: #ffffff;
    border: 4px solid #444;
    padding: 30px
	}
	.popUpTermsChildDiv p{
		font: 13px Lucida Grande, Lucida Sans, Arial, sans-serif;
		margin-bottom:10px;
	}
	.text-red{ 
	font-weight:bold;
	font-size: 20px;
	}
</style>
<!--- terms and condition end here -->	
	
		</div>
	</div>
	<!-- healthica Abdm  start here -->
		<link rel="stylesheet" href="healthica-ABDM/css/colors.css">	
		<link rel="stylesheet" href="healthica-ABDM/css/style.css">	
		<script type="text/javascript" src="healthica-ABDM/js/helper.js"></script>
		<script type="text/javascript" src="healthica-ABDM/js/wrapr.js"></script>
		<script type="text/javascript" src="healthica-ABDM/js/main.js"></script>
		<script type="text/javascript" src="healthica-ABDM/js/system.js"></script>
		<script type="text/javascript" src="healthica-ABDM/js/milestone1.js"></script>		
		
	<script>
      /* window.onload = () => {
		  wrapr.init();
		  loadCreatePage();
		  loadVerifyPage();
	  }; */
  </script>
	<!-- healthica Abdm start here -->	
	
	
</body>