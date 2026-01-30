<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="org.apache.struts.Globals"%>
<%@ page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.DonorRegTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.DonorRegTbl" scope="page" />
<%	Utility util = Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat upSdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");%>
	<head>
		<style>
			#linkColor{
				color:#6A5ACD;
			}
			 .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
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
			   $('#occassion').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
			    $('#expiryDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'mm/yy',
					changeMonth: true,
					changeYear: true
				});
			});
			
			function getPhotoValue(phaotoId){
				
				document.getElementById('photVal').value=phaotoId;
			}
			
			function setGender(value){
				var genderList = document.getElementById("gender");
				var genderValue = document.getElementById("gender").value;
				if(genderValue!="Intermediate"){
					var title;
					if(value==1001 || value==1007)
						title =1001;
					else if(value=="" || value==1005)
						title ="";
					else if(value==1002 || value==1004 || value==1003 || value==1008)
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
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				   ageValidation();
				document.saveForm.dispatch.value=target;
			}
			function maritalStatusFun(value) {
				if(value == "Single" || value == "") {
					document.saveForm.spouseName.disabled				=	true;
					document.getElementById("spouseName").disabled		=	true;
				} else {
					document.getElementById("spouseName").disabled		=	false;
				}
			}
			
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			
			function setTitle(value){
				var titleList = document.getElementById("title");
				var titleValue = document.getElementById("title").value;
				if(titleValue!=1005 && titleValue!=1009 && titleValue!=1010 && titleValue!=1011 && titleValue!=1012 && titleValue!=1013 && titleValue!=1014 && titleValue!=1015 ){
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
			
			function showBlogImage(image, title,type){
				//console.log(image);
				$('#blog-image-modal').empty();
				image = 'data:image/jpg;base64,'+image;
				var $img = $("<img />").attr("src", image).attr("alt", title); // Create an image element and set it's src and alt attributes. This can be shortened with attr({src: im_url, alt: title}); instead of double .attr methods.
				$('#blog-image-modal').append($img);
				$('#blog-image-modal').dialog({modal: true, title: title, zIndex: 10000, autoOpen: true,width: '640px'});
			} 
		function checkQuote() {
			if(event.keyCode == 92) {//double quotes
				event.keyCode = 0;
				return false;
			}
			if(event.keyCode == 39) {//single quotes
				event.keyCode = 0;
				return false;
			}
		}

			$(function() {
				$('#dateOfBirth').bind('input', function(){
					var dobVal=$('#dateOfBirth').val();
					if(dobVal.length==2){
						dobVal=dobVal+"/";
						$('#dateOfBirth').val(dobVal);
					}
					if(dobVal.length==5){
						dobVal=dobVal+"/";
						$('#dateOfBirth').val(dobVal);
					}
				});
			});
			
			$(document).ready(function () {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Donor Registration', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>	
				loadValues()
			});
			
			function loadValues(){
			<% 	long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				String currentDate					=	sdf.format(resultdate);		
				if(request.getAttribute("bean")!=null && !request.getAttribute("bean").equals("")){
					form =(DonorRegTbl)request.getAttribute("bean"); %>	
					document.getElementById("donorId").value='<%=form.getDonorId()%>';
					document.getElementById("genDate").value		=	'<%=sdf1.format(form.getGeneratedDate())%>';
					document.getElementById("genTime").value		=	'<%=sdf.format(form.getGeneratedTime())%>';
			<%		if(form.getGeneratedBy()!=null && !form.getGeneratedBy().equals("")){ %>
						document.getElementById("genBy").value=	'<%=form.getGeneratedBy()%>';
			<%		}else{ %>
						document.getElementById("genBy").value='';
			<%		}if(form.getFirstName()!=null){ %>
						document.getElementById("firstName").value='<%=form.getFirstName()%>'
			<%		}else{%>
						document.getElementById("firstName").value='';
			<%		}if(form.getMiddleName()!=null){ %>
						document.getElementById("middleName").value='<%=form.getMiddleName()%>'
			<%		}else{%>
						document.getElementById("middleName").value='';
			<%		}if(form.getLastName()!=null){ %>
						document.getElementById("lastName").value='<%=form.getLastName()%>'
			<%		}else{%>
						document.getElementById("lastName").value='';
			<%		}if(form.getFatherName()!=null){ %>
						document.getElementById("fatherName").value='<%=form.getFatherName()%>'
			<%		}else{%>
						document.getElementById("fatherName").value='';
					<%}if(form.getFax()!=null){ %>
						document.getElementById("fax").value='<%=form.getFax()%>'
			<%		}else{%>
						document.getElementById("fax").value='';
			<%		}if(form.getPhoneNo()!=null){ %>
						document.getElementById("phoneNo").value='<%=form.getPhoneNo()%>'
			<%		}else{%>
						document.getElementById("phoneNo").value='';
			<%		}if(form.getEmail()!=null){%>
						document.getElementById("email").value='<%=form.getEmail()%>'
			<%		}else{%>
						document.getElementById("email").value='';
			<%		}if(form.getTelephoneNo()!=null){%>
						document.getElementById("telephoneNo").value='<%=form.getTelephoneNo()%>'
			<%		}else{%>
						document.getElementById("telephoneNo").value='';
			<%		}if(form.getOccupationDesc()!=null){%>
						document.getElementById("occupationDesc").value='<%=form.getOccupationDesc()%>'
			<%		}else{%>
						document.getElementById("occupationDesc").value='';
			<%		}if(form.getOrganizationDesc()!=null){%>
						document.getElementById("organizationDesc").value='<%=form.getOrganizationDesc()%>'
			<%		}else{%>
						document.getElementById("organizationDesc").value='';
			<%		}if(form.getPincode()!=null){%>
						document.getElementById("pincode").value='<%=form.getPincode()%>'
			<%		}else{%>
						document.getElementById("pincode").value='';
			<%		}if(form.getMasterNationalityTbl()!=null){%>
						$("select[name='nationality'] option[value='<%=form.getMasterNationalityTbl().getNationalityId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='nationality'] option[value='']").attr("selected", true);
			<%		}if(form.getMasterGenderTbl()!=null){%>
						$("select[name='gender'] option[value='<%=form.getMasterGenderTbl().getGenderId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='gender'] option[value='']").attr("selected", true);
			<%		}if(form.getMasterTitleTbl()!=null){%>
						$("select[name='title'] option[value='<%=form.getMasterTitleTbl().getTitleId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='title'] option[value='']").attr("selected", true);
			<%		}if(form.getMasterBloodGroupTbl()!=null){%>
						$("select[name='bloodGroup'] option[value='<%=form.getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='bloodGroup'] option[value='']").attr("selected", true);
			<%		}if(form.getMasterReligionTbl()!=null){%>
						$("select[name='religion'] option[value='<%=form.getMasterReligionTbl().getReligionId()%>']").attr("selected", true);
			<%		}else{%>
						$("select[name='religion'] option[value='']").attr("selected", true);
			<%		}if(form.getDonorImage() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(form.getDonorImage());%>
						document.getElementById('imagePath').style.display='block';
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			<%		}if(form.getDob()!=null && !form.getDob().equals("") ){
						Date db = form.getDob();
						String dob=util.convertDateFormat(db);%>
						findAgeFromDOBForUpdate('<%=dob%>','ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');
						document.getElementById("dateOfBirth").value='<%=dob%>';
			<%		}if(form.getIsNeedBlood()!=null && form.getIsNeedBlood().equals("1")){%>
						document.getElementById("isNeedBlood1").click();
			<%		}else{%>
						document.getElementById("isNeedBlood2").click();
			<%		}if(form.getIsDonatedPreviously()!=null && form.getIsDonatedPreviously().equals("1")){%>
						document.getElementById("isDonateprv1").click();
					<%	if(form.getNumOfOccations()!=null){%>
							document.getElementById("occassions").value='<%=form.getNumOfOccations()%>';
					<%	}if(form.getLastDonatedDate()!=null && !form.getLastDonatedDate().equals("")){
							Date db1 = form.getLastDonatedDate();
							String dob1=util.convertDateFormat(db1);%>
							document.getElementById("occassion").value='<%=dob1%>';
					<%	}
					}else{%>
						document.getElementById("isDonateprv2").click();
			<%		}if(form.getIsDiscomfortDonate()!=null && form.getIsDiscomfortDonate().equals("1")){%>
						document.getElementById("isDiscomfort1").click();
			<%		}else{%>
						document.getElementById("isDiscomfort2").click();
			<%		}String address1	=	"";
					if(form.getAddress1()!=null){ 
						address1=form.getAddress1().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");
					}  %>
					var saddress1 = "<%=address1%>";
					while(saddress1.indexOf('br/>')!=-1) {
						saddress1 = saddress1.replace('<br/>', '\n');
					}
					document.getElementById("address1").value = saddress1; 
			<%		String address2	=	"";
					if(form.getAddress2()!=null){ 
						address2=form.getAddress2().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");
					}  %>
					var saddress2 = "<%=address2%>";
					while(saddress2.indexOf('br/>')!=-1) {
						saddress2 = saddress2.replace('<br/>', '\n');
					}
					document.getElementById("address2").value = saddress2;
					<% if (form.getRemarks() != null) { %>
						document.getElementById("remrks").value = '<%= form.getRemarks() %>';
					<% } else { %>
						document.getElementById("remrks").value = '';
					<% } %>					
					
			<%	} %>
			}
					function ageValidation() {
							var ageYear = parseInt(document.getElementById("ageYear").value);
							var ageMonth = parseInt(document.getElementById("ageMonth").value);
							var ageDay = parseInt(document.getElementById("ageDays").value);
							if (ageYear >= 18 && ageYear <= 60) {
								if (ageYear === 60 && (ageMonth > 0 || ageDay > 0)) {
									jQuery.blockUI({
										theme: true,
										title: 'Donor Registration',
										message: 'Donor Age should be between 18-60 years.',
										timeout: 2000
									});
									setTimeout(function() {
										document.getElementById("dateOfBirth").value = "";
									}, 300);
									resetFields();
									return false;
								}
							} else {
								resetFields();
								jQuery.blockUI({
									theme: true,
									title: 'Donor Registration',
									message: 'Donor Age should be between 18-60 years.',
									timeout: 2000
								});
								setTimeout(function() {
										document.getElementById("dateOfBirth").value = "";
									}, 300);
								return false;
							}
							jQuery.unblockUI();
							return true;
						}
						function resetFields() {
							document.getElementById("ageYear").value = "";
							document.getElementById("ageMonth").value = "";
							document.getElementById("ageDays").value = "";
						}
						function findAgeFromDOB1(dob, ageYearId, ageMonthId, ageDaysId, dobFieldId, estimatedAgeId) {
							var dobDate = new Date(dob);
							var today = new Date();
							var ageInYears = today.getFullYear() - dobDate.getFullYear();
							var ageInMonths = today.getMonth() - dobDate.getMonth();
							var ageInDays = today.getDate() - dobDate.getDate();
							if (ageInMonths < 0) {
								ageInYears--;
								ageInMonths += 12;
							}
							if (ageInDays < 0) {
								ageInMonths--;
								var lastMonthDate = new Date(today.getFullYear(), today.getMonth(), 0);
								ageInDays += lastMonthDate.getDate();
							}
							document.getElementById(ageYearId).value = ageInYears;
							document.getElementById(ageMonthId).value = ageInMonths;
							document.getElementById(ageDaysId).value = ageInDays;
							return ageValidation();
					}	
			<% if(request.getAttribute("donorId")!=null){
				String id1 = request.getAttribute("donorId").toString(); %>
				printFile('<%=id1%>');
			<%}%>
			function printFile(donorId){
				var wind = window.open("Prints/PatientReport"+donorId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				// window.print("Prints/PatientReport"+patientId+".pdf");
				wind.window.focus();
			}
			
	/*	$(document).ready(function(){

		    $(".occasion1").hide();

		     $('input[type="radio"]').click(function(){
		        if ($(this).attr("value") == "yes"){ 
		            $(".occasion1").show();           
		        } else {
		            $(".occasion1").hide();           
		        }       
		    })

		});*/
			
			function checkPreviousBookedTime(){
				//var formStatus = $('#form').validationEngine('validate');
				//if(formStatus) {	
					//var time1		=   document.getElementById("timepicker1").value.split(" ");
					var time2		=	time1[0].split(":");
					var hour 		= 	document.getElementById("hour");
					var estHr		= 	hour.options[hour.selectedIndex].value;
					var min 		= 	document.getElementById("min");
					var estMin		= 	min.options[min.selectedIndex].value;
					var strtTime	=	"";
					var endTime		=	"";
					
					if(estHr==""){
						estHr	=	0;
					}
					if(estMin==""){
						estMin	=	0;
					}
					if(time1[1]=="pm"){
						if(parseInt(time2[0])!=12){
							time2[0]	=	parseInt(time2[0])+12;
						}else{
							if(parseInt(time2[0])<10){
								time2[0]	=	"0"+parseInt(time2[0]);
							}		
						}
					}
					
					if(time1[1]=="am"){
						if(parseInt(time2[0])==12){
							time2[0]	=	parseInt(time2[0])-12;
						}else{
							if(parseInt(time2[0])<10){
								time2[0]	=	"0"+parseInt(time2[0]);
							}		
						}
					}
					
					strtTime		=	time2[0]+":"+time2[1]+":00";//start time
					
					if((parseInt(time2[1])+parseInt(estMin))>=60){
						var extraHr	=	Math.floor((parseInt(time2[1])+parseInt(estMin))/60);
						if(extraHr>0){
							var addMin		=	(parseInt(time2[1])+parseInt(estMin))-(60*parseInt(extraHr));
							var hourTime	=	parseInt(time2[0])+parseInt(estHr)+parseInt(extraHr);
							if(parseInt(hourTime)<10){
								hourTime	=	"0"+hourTime;
							}
							if(parseInt(addMin)<10){
								endTime		=	hourTime+":"+"0"+(parseInt(addMin))+":00";
							}else{
								endTime		=	hourTime+":"+(parseInt(addMin))+":00";
							}
							
						}
					}else{
						var minTime		=	parseInt(time2[1])+parseInt(estMin);
						if(parseInt(minTime)<10){
							minTime		=	"0"+minTime;
						}
						var hourTime	=	parseInt(time2[0])+parseInt(estHr);
						if(parseInt(hourTime)<10){
							hourTime	=	"0"+hourTime;
						}
						endTime		=	hourTime+":"+minTime+":00";
					}
					//document.getElementById("endTime").value	=	endTime;//End Time
					
					var actAr 		= 	document.getElementById("activityArea");
					var actId		= 	actAr.options[actAr.selectedIndex].value;
					var procDate	=	document.getElementById("procedureDate").value;
					var patId		=	document.getElementById("patientId").value;
				<% 	if(request.getAttribute("requestVO") != null) {	%>
						getOTStatus(actId,procDate,strtTime,endTime,patId);
				<%	}else{	%>
						getOTStatus(actId,procDate,strtTime,endTime,"");
				<%	}	%>
					
				/*}else{//If some fields empty make this also empty
					$("select[name='hour'] option[value='']").attr("selected", true);
					$("select[name='min'] option[value='0']").attr("selected", true);
				}*/
			}
			
			function enable(val) {
				if(val == "yes") { 
					document.getElementById('occasion1').style.display	=	"table-row";
				} else {
					document.getElementById('occasion1').style.display	=	"none";
				}
			}
			function enbl(val) {
				if(val == "yes") { 
					document.getElementById('remarks').style.display	=	"table-row";
				} else {
					document.getElementById('remarks').style.display	=	"none";
				}
			}
			
		function validateMobileNumber() {
        var phoneNo = document.getElementById("phoneNo").value;
        var regex = /^(\d)\1{9}$/;
        if (phoneNo.includes('-')) {
            alert("Mobile number cannot contain special characters.");
            return false; 
        }
        if (regex.test(phoneNo)) {
            alert("Enter a valid Mobile No.");
            return false; 
        }
        return true; 
    }
    function checkQuote(event) {
        var key = event.keyCode || event.charCode;
        var keyStr = String.fromCharCode(key);
        if (!keyStr.match(/[0-9]/)) {
            event.preventDefault();
        }
    }
	
	 function validateFile() {
        var fileInput = document.getElementById("file");
        var file = fileInput.files[0];
        var formatErrorSpan = document.getElementById("formatError");
        var sizeErrorSpan = document.getElementById("sizeError");
        formatErrorSpan.style.display = "none";
        sizeErrorSpan.style.display = "none";

        if (file) {
            var fileName = file.name.toLowerCase();
            var fileSize = file.size;

            var isValidFormat = ['jpg', 'jpeg', 'png'].includes(fileName.split('.').pop());
            var isValidSize = fileSize <= 300 * 1024;
            if (!isValidFormat) {
                formatErrorSpan.style.display = "inline";
            }
            if (!isValidSize) {
                sizeErrorSpan.style.display = "inline";
            }
            if (!isValidFormat || !isValidSize) {
                fileInput.value = ""; 
            }
        }
    }
	function checkQuote() {
			if(event.keyCode ==13) {//enter key
				event.keyCode = 0;
				return false;
			}
		}
		function checkQuote1() {
			if(event.keyCode ==13) {//enter key
				event.keyCode = 0;
				return false;
			}
		}
		function checked(){
			$('#ageMonth').removeClass("validate[required]");
			$('#ageDays').removeClass("validate[required]");
		}
		function Resetvalues(){
            location.reload();
      	}
		</script>		
	</head>
	<body>	
	<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Donor Registration</h3>    
            </div>
         <!--    <form id="saveForm" name="saveForm" action="donorRegAction.do" method="post" enctype="multipart/form-data"> -->
		 <form id="saveForm" name="saveForm" action="donorRegAction.do" method="post" enctype="multipart/form-data" onsubmit="return validateMobileNumber();">
				<table width="100%" border="0">
					<tr>
						<td colspan="2"> 
							<table width="100%" border="0">
								<tr>
									<td  width="25%" align="right">First Name<span class="mandatory">*</span> </td>
									<td  width="25%" ><input type="text" id="firstName" name="firstName" style="text-transform:capitalize;" onkeypress="return checkQuote();" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" maxlength="40" onkeypress="return checkQuote();"/> </td>
									<td  width="25%" align="right">Middle Name</td>
									<td  width="25%" > <input type="text" id="middleName" name="middleName" style="text-transform:capitalize;" onkeypress="return checkQuote();" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" maxlength="40" onkeypress="return checkQuote();"/></td>
								</tr>
								<tr> 
									<td  width="25%" align="right">Last Name</td>
									<td  width="25%" >  <input type="text" id="lastName" name="lastName" style="text-transform:capitalize;" onkeypress="return checkQuote();" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" maxlength="40" onkeypress="return checkQuote();"/></td>
									<td  width="25%" align="right">Blood Group<span class="mandatory">*</span></td>
									<td  width="25%">
										<select name="bloodGroup" id="bloodGroup" class="input_field_mdropdown validate[required]">
										<option  value="">Select</option>
											<% try{
													Hashtable ht 		=   (Hashtable)application.getAttribute("bloodGroupList");
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													Integer id  = 0;
													String desc = "";
													for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString(); %>
														<option value="<%=id%>" > <%=desc%></option>
											 <%     }
												}catch(Exception ex){ex.printStackTrace();} %>
										</select>
									</td>
								</tr>
								<tr>
									<td width="25%" align="right">Gender <span class="mandatory">*</span></td>
									<td  width="25%">
										<select name="gender" id="gender" class="input_field_mdropdown validate[required]" onChange="setTitle(this.value)">	
											<option  value="">Select</option>
											<% try{
													Hashtable ht=  (Hashtable)application.getAttribute("genderList");
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													Integer id=0;
													String desc="";
													for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();%>
														<option value="<%=id%>" > <%=desc%></option>
												 <% }
												}catch(Exception ex){ex.printStackTrace();} %>
										</select>
									</td>
									<td width="25%" align="right" class="md">Title</td>
									<td width="25%">
										<select type="select" name="title" id="title" class="input_field_mdropdown validate[optional]" onChange="setGender(this.value)">
										<option  value="">Select</option>
									<% try{
											Hashtable ht=  (Hashtable) application.getAttribute("titleList");
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString(); %>
												   <option value="<%=id%>" > <%=desc%></option>
									 <% 	}
										}catch(Exception ex){ex.printStackTrace();} %>
										</select>	
									</td>
								</tr>
								<tr>
									<td width="25%" align="right">Date of Birth <span class="mandatory">*</span></td>
									<td width="25%" ><input placeholder="DD/MM/YYYY" class="term input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" type="text" id="dateOfBirth" onkeypress="return checkQuote1();" name="dateOfBirth" readOnly onblur="var formStatus = $('#dateOfBirth').validationEngine('validate');	if(!formStatus) {findAgeFromDOB1(this.value,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');return ageValidation();}" >
													<input type="hidden" id="estimatedAge" name="estimatedAge" value="" />
									</td>
									<td width="25%" align="right">Age [ Years - Months - Days] <span class="mandatory">*</span></td>
									<td width="25%" ><input type="text" id="ageYear" name="ageYear"  size="3" maxlength="3" onblur="var formStatus = $('#ageYear').validationEngine('validate');	if(!formStatus) {findDOBFromAge(this.value,document.saveForm.ageMonth.value,document.saveForm.ageDays.value,'dateOfBirth','ageYear','ageMonth','ageDays','estimatedAge');return ageValidation();}" onkeypress="return checkQuote();"
									class="input_field_color validate[required,custom[onlyNumbers],max[150]]"/> - 
									<input type="text"id="ageMonth" name="ageMonth"  size="2" maxlength="2" onblur="var formStatus = $('#ageMonth').validationEngine('validate');	if(!formStatus) {findDOBFromAge(document.saveForm.ageYear.value,this.value,document.saveForm.ageDays.value,'dateOfBirth','ageYear','ageMonth','ageDays','estimatedAge');return ageValidation();}" onkeypress="return checkQuote();" onChange="hello();"
									 class="input_field_color validate[custom[onlyNumbers],max[11]]"/>  - 
									<input type="text" id="ageDays" name="ageDays" size="2" maxlength="2" onblur="var formStatus = $('#ageDays').validationEngine('validate');	if(!formStatus) {findDOBFromAge(document.saveForm.ageYear.value,document.saveForm.ageMonth.value,this.value,'dateOfBirth','ageYear','ageMonth','ageDays','estimatedAge');return ageValidation();}"   onkeypress="return checkQuote();" onChange="hello();"
									 class="input_field_color validate[custom[onlyNumbers],max[31]]"/>	
									</td>
								</tr>
								<tr>
									<td width="25%" align="right">Father Name </td>
									<td width="25%" ><input type="text" id="fatherName" name="fatherName"  maxlength="40" style="text-transform:capitalize;" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" onkeypress="return checkQuote();"/>        </td>
									<td width="25%" align="right">Religion</td>
									<td width="25%" >
										<select name="religion" id="religion" class="input_field_mdropdown">
										<option  value="">Select</option>
										<% try{
												Hashtable ht=  (Hashtable) application.getAttribute("religionList");
												ArrayList listOfIds =(ArrayList) ht.get("Ids");
												Integer id=0; String desc="";
												for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc =  ht.get(id).toString(); %>
													<option value="<%=id%>"> <%=desc%></option>
											  <%}
											}catch(Exception ex){ex.printStackTrace();} %>								
										</select>
									</td>
								</tr>
								<tr>
									<td width="25%" align="right" class="md">Nationality</td>
									<td width="25%">
										<select id="nationality"  name="nationality" class="input_field_mdropdown">
										<option  value="">Select</option>
										<%  try {
												Hashtable ht=  (Hashtable)application.getAttribute("nationalityList");
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												int id=0; String desc="";Byte nFlag=0;
												for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();%>
													<option value="<%=id%>"> <%=desc%></option>
										   <% 	} 
										   }catch(Exception ex){ex.printStackTrace();} %>	
										</select>
									</td>
									<tr>
									<td width="25%" align="right">Fax</td>
									<td width="25%" ><input type="text" id="fax" name="fax"  maxlength="40" style="text-transform:capitalize;" class="input_field_medium validate[optional,custom[onlyNumbers]],maxSize[40]]" onkeypress="return checkQuote();"/> </td>
								</tr>
									<td width="25%" align="right" class="md">E-mail</td>
									<td width="25%" ><input type="text" id="email" name="email" class="input_field_medium validate[optional,custom[email]]" onkeypress="return checkQuote();"/>     </td>
								</tr>
								<tr>
									<td width="25%" align="right" class="md">Mobile No <span class="mandatory">*</span></td> 
									<td width="25%" ><input type="text" id="phoneNo" name="phoneNo" maxlength="10" class="input_field_mdropdown validate[required,custom[integer],minSize[10],maxSize[10]]" onkeypress="return checkQuote();"/>        </td>
									<td width="25%" align="right">Telephone No</td>
									<td width="25%" ><input type="text" id="telephoneNo" name="telephoneNo" maxlength="10" class="input_field_medium validate[optional,custom[integer],minSize[10],maxSize[10]]" onkeypress="return checkQuote();"/>     </td>
								</tr>
								<tr>
									<td width="25%" align="right" class="md">Occupation Details</td>
									<td width="25%" ><input type="text" id="occupationDesc" name="occupationDesc" style="text-transform:capitalize;" class="input_field_medium validate[optional,maxSize[256]]" onkeypress="return checkQuote();"/> </td>
									<td width="25%" align="right" class="md">Organization</td>
									<td width="25%" ><input type="text" id="organizationDesc" name="organizationDesc" style="text-transform:capitalize;" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[256]]" onkeypress="return checkQuote();"/></td>
							    </tr>
								<tr>
									<td width="25%" align="right" >Address1 <span class="mandatory">*</span></td>
									<td width="25%"><textarea id="address1" style="text-transform:capitalize;" name="address1" class="input_field_medium validate[required,custom[onlyAddress],maxSize[350]]"  maxlength="350"  onkeypress="return checkQuote();" ></textarea></td>
									<td width="25%" align="right">Address2</td>  
									<td width="25%"><textarea id="address2" style="text-transform:capitalize;" name="address2" class="input_field_medium validate[optional,custom[onlyAddress],maxSize[350]]" maxlength="350"  onkeypress="return checkQuote();" ></textarea></td>
								 </tr>
								<tr>
									<td width="50%" align="right" >Country <span class="mandatory">*</span></td>
									<td><select id="correspondenceCountry" name="correspondenceCountry" class="input_field_mdropdown validate[required]" onChange="getStates(this.value,'correspondenceState');">
										  <OPTION value="">Select</OPTION>
										<%
										int coId=0;	
										try{
										Hashtable ht=  (Hashtable)application.getAttribute("countryWithFlagList");
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";int countryId=0;
										if(form.getMasterCountryTbl() != null) {
											countryId		=	form.getMasterCountryTbl().getCountryId(); 
										} 
										for(int i=0;i<listOfIds.size();i++){
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											String[] couAr=desc.split("@");
											int countryFlag=0;
											if(couAr!=null && couAr[1]!=null && !couAr[1].equals("")){
												countryFlag=Integer.parseInt(couAr[1]);
												if(countryFlag==1){
													coId=id;
												}
											}
											if( countryId!=0 && id==countryId){ %>
											   <option selected="true" value="<%=id%>"> <%=couAr[0]%></option>
										  <%}else if(countryId==0 && countryFlag==1){  %>
											  <option  selected="true" value="<%=id%>"> <%=couAr[0]%></option>
										  <%}else{  %>
											  <option value="<%=id%>"> <%=couAr[0]%></option>
										  <%}		
									   
									 } }catch(Exception ex){ex.printStackTrace();} %>	
									  </select>
									</td>
									<td width="50%" align="right" >State <span class="mandatory">*</span></td>
									<td ><select id="correspondenceState" name="correspondenceState" class="input_field_mdropdown validate[required]">
										<option  value="">Select</option>
									   <% try{
										int lid				=	0;
										lid					=	coId;
										int sid = 0;
										if(form.getMasterCountryTbl() != null) {
											lid				=	form.getMasterCountryTbl().getCountryId();
										}
										Hashtable ht = util.getStatesListForPatReg(lid+"");
										ArrayList listOfIds = (ArrayList)ht.get("Ids");
										Integer id=0;
										String desc="";
										int stateId=0;
										if(form.getMasterStateTbl() != null) {
											stateId				=	form.getMasterStateTbl().getStateId();
										}
										for(int i=0; i<listOfIds.size();i++){
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											String[] couAr=desc.split("@");
											
											int stateFlag=0;
											if(couAr!=null && couAr[1]!=null && !couAr[1].equals("")){
												stateFlag=Integer.parseInt(couAr[1]);
												if(stateFlag==1){
													sid=id;
												}
											}																							
											if(id==stateId){ %>
											 <option selected="true" value="<%=id%>"> <%=couAr[0]%></option>
											 <% }else if(stateId==0 && stateFlag==1){  %>
											  <option  value="<%=id%>"> <%=couAr[0]%></option>
											<%}else {  %>
												  <option value="<%=id%>"> <%=couAr[0]%></option>
											 <%    }		
										
										} }catch(Exception ex){ex.printStackTrace();}%>
										</select>
									</td>
								</tr>
								<tr>
									<td align="right">Pincode </td>
									<td ><input type="text" id="pincode" name="pincode"  size="6" maxlength="6" class="input_field_medium validate[optional,custom[onlyNumbers, minSize[4],maxSize[6]]]" onkeypress="return checkQuote();"/>        </td>
									<td></td>
									<td></td>
								</tr>
								<tr>
									<td></td>
									<td></td>
									<td width="25%" align="right"><a id="linkColor" href="javascript:window.open('webcam.htm','111','scrollbars=yes;dialogWidth:750;dialogHeight:340;');  ">Capture Through WebCam </a>Photo</td>  
									<td width="25%"><input type="file" name="file" id="file" onchange="validateFile()" />
					<span id="formatError" style="color: red; display: none;">Only JPEG,JPG and PNG formats are allowed</span>
							<span id="sizeError" style="color: red; display: none;">Max file size: 300 KB.</span></td>
								</tr>
								<tr>
									<td width="25%" align="right"></td>
									<td width="25%" ><div style="display:none;" id="imagePath" align="center"><img id="photoCard"  width="104" height="127"></div></td>
									<td width="25%" align="right"></td>  
									<td width="25%"></td>
								</tr>
								<tr>
									<td align="right">Would  you like us to call you in need of Blood? </td>
									<td><input type="radio" name="isNeedBlood" onkeypress="return checkQuote();"
 id="isNeedBlood1" value="yes" >YES
										<input type="radio" name="isNeedBlood"  onkeypress="return checkQuote();"
 id="isNeedBlood2" checked value="no">NO
									</td>
								</tr>
								<tr>
									<td align="right">Have you donated previously? </td>
									<td><input type="radio" name="isDonateprv" id="isDonateprv1" value="yes" onkeypress="return checkQuote();"
 onchange="enable(this.value);">YES
										<input type="radio" name="isDonateprv"  id="isDonateprv2" checked value="no" onkeypress="return checkQuote();"
 onchange="enable(this.value);">NO
									</td>
								</tr>
								<tr id="occasion1" style="display:none;width:100%;">
									<td align="right">If yes.how many occasions?</td>
									<td><input type="text" id="occassions" name="occassions" maxlength="3" onkeypress="return checkQuote1();"
class="input_field_medium validate[optional,custom[onlyNumbers]]" value="" onkeypress="return checkQuote();"/></td>
									<td align="right">Last Donated Date<span class="mandatory">*</span></td>
									<td> <input type="text" placeholder="DD/MM/YYYY" id="occassion" name="occassion" onkeypress="return checkQuote1();" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
								</tr>
							<!--	<tr>
									<td align="right">
										<div class="occasion1">
												<span>If yes.how many occasions?</span><input type="text" name="occassions" id="occassions" class="input_field_medium validate[optional,custom[onlyNumbers],maxSize[3]]" value=""/> 
										</div>
								   </td>
								      <td align="left">
										<div class="occasion1">
												<span>Last Donated Date</span><td width="25%" ><input type="text" placeholder="DD/MM/YYYY"  name="occassion" id="occassion" class="occasion1 input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" >
													
										</div>
								    </td>
								</tr>-->
								<tr>
									<td align="right">Did you  have any discomfort during/after donation? </td>
									<td><input type="radio" name="isDiscomfort" id="isDiscomfort1" value="yes" onkeypress="return checkQuote();"
  onchange="enbl(this.value);">YES
										<input type="radio" name="isDiscomfort"  id="isDiscomfort2" checked value="no" onkeypress="return checkQuote();"
  onchange="enbl(this.value);">NO
									</td>
								</tr>
								<tr id="remarks" style="display:none;width:100%;">
									<td align="right">Remarks</td>
									<td><input type="text" id="remrks" name="remrks" class="input_field_medium validate[optional]" onkeypress="return checkQuote();"/></td>
							    </tr>
									<td></td>
									<td></td>
                                </tr>								
							</table>
					  </td>
					</tr>
					<tr>
						<td colspan="2"> 
							<table width="100%" border="0">
								<tbody>
									<tr>
										<th class="tblFooters" align="right" colSpan="5">
											&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
											<%	if(request.getAttribute("buttonText") != null) {	
													if(request.getAttribute("buttonText").equals("update")) {	%>	
														<input type="submit" class="addPointerEvents" name="update" id="update" value="Update" onClick="set('update');checked();"> 
														<input type="button" name="reset" id="reset" value="Reset" onClick="Resetvalues();">
											<%		}
												} else {%>
													<input type="submit" class="addPointerEvents" name="save" id="save" value="Save" onClick="set('save');checked();">
													<input type="Reset" name="reset" id="reset" value="Reset">
											<%	}%>										
											<input type="hidden" id="dispatch" name="dispatch" value=""/>
											<input type="hidden" id="donorId"  name="donorId" value=""/>
											<input type="hidden" id="genDate"  name="genDate" value=""/>
											<input type="hidden" id="genTime"  name="genTime" value=""/>
											<input type="hidden" id="genBy"  name="genBy" value=""/>
											<input type="hidden" id="photVal" name="photVal"/>
											<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
										</th>
									</tr>
								</tbody>
							</table>
						</td>
					</tr>
				</table>
			</form>
			<div id="patientCategory-content"></div>
			<div id="blog-image-modal" ></div>
            </div>
        </div>		
	</body>