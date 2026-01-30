<%@page import="com.cgsl.neura.bean.EmpDetailsTbl"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>

<% Utility util = Utility.getInstance();
String ipaddress	=	request.getServerName();//ownIP.getHostAddress();	
	int port			=	request.getLocalPort();
	%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EmpDetailsTbl" scope="page" />
	<head>
		<style>
			#linkColor{
				color:#6A5ACD;
			}
		</style>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
			</style>
		<script type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script>
		<%	TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);	%>
		
			$(function() {
				var date = new Date();
				var currentMonth = date.getMonth();
				var currentDate = date.getDate();
				var currentYear = date.getFullYear();
			  
			   /*$('#dateOfBirth').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
			   });*/
			   $('#dateOfBirth').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0",
					onClose: function(dateText, inst) {
						$(this).focus();
						validateAge();
					}
			   });
			});
			$(function() {
				var date = new Date();
				var currentMonth = date.getMonth();
				var currentDate = date.getDate();
				var currentYear = date.getFullYear();
			  $('#dateOfLeave').datepicker({ 
                dateFormat: 'dd/mm/yy',
                changeMonth: true,
                changeYear: true,
              //yearRange: "-100:+0",
                onClose: function(dateText, inst) {
                $(this).focus();
            }
});
			});
			
			$(function() {
				var date = new Date();
				var currentMonth = date.getMonth();
				var currentDate = date.getDate();
				var currentYear = date.getFullYear();
			   /*$('#dateOfJion').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
			   });*/
			   $('#dateOfJion').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0",
					onClose: function(dateText, inst) {
						$(this).focus();
					}
			   });
			   $('#dateOfJion').on('change', function () {
    var inputDate = $(this).val();
    var parts = inputDate.split('/');
    if (parts.length === 3) {
        var enteredDate = new Date(parts[2], parts[1] - 1, parts[0]); // yyyy, mm-1, dd
        var today = new Date();
        today.setHours(0,0,0,0); // Reset time to compare date only

        if (enteredDate > today) {
            alert("Date of Joining cannot be a future date.");
            $(this).val('');
            $(this).focus();
        }
    }
});
			});
			
			function setGender(value){
				var genderList = document.getElementById("gender");
				var genderValue = document.getElementById("gender").value;
				if(genderValue!="Intermediate"){
					var title;
					if(value==1001 || value==1003)
						title =1001;
					if(value=="" || value==1005)
						title ="";
					if(value==1002 || value==1004)
						title =1002;  
					for(var i=0;i<genderList.options.length;i++){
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
				document.saveForm.dispatch.value=target;
				if(target =="reset")
				$("#saveForm").validationEngine("hide");
			}
			
			function maritalStatusFun(value) {
				if(value == "Single" || value == "" || value == "Divorced") {
					document.saveForm.spouseName.disabled				=	true;
					document.getElementById("spouseName").disabled		=	true;
				} else {
					document.getElementById("spouseName").disabled		=	false;
				}
			} 
			// to restrict Signature image more than 100 kb size by Bimal
			function validateSize(file, fileType) {								
				var fileExtension = ['jpeg','jpg','png'];
				if($(file).val() != null && $(file).val()!=""){
                    if ($.inArray($(file).val().split('.').pop().toLowerCase(), fileExtension) == -1) { //Shouldn't allow other than .jpg,.pdf,.jpeg,.png files
                        alert("Only JPEG , JPG , PNG format is allowed.");
                    	if(fileType == 'file')
                        document.getElementById("file").value=""; 
                    	if(fileType == 'file1')
						document.getElementById("file1").value="";// Clean field
					}else{                       				
				var sizeInKB = file.files[0].size/1024; 
				//alert("======sizeInKB === "+sizeInKB);
				var sizeLimit= 100;  //Specify wanted Size in kb's
				if (sizeInKB >= sizeLimit) {
					alert("File size should not Exceeds more than 100 KB");
					document.getElementById("file").value="";
					document.getElementById("file1").value="";					// Clean field           
							} 			  
					}
			}
			}
            
        //Added by Srikar for Checking Duplicate Employee Code
            function checkempcode(){
            var empCode = document.getElementById('empCode').value;
					if(empCode.length !=0  && empCode!='undefined'){
							$.ajax({
								type: "POST",
								url: "ajaxAction.do?dispatch=checkduplicateempcode&empCode="+empCode,
								dataType:"json",
								success: function(data){
									if(data.Messages.length){
										$.each(data.Messages, function(i,data){
											alert("Employee Code Already Exists!");
											document.getElementById('empCode').value='';
										});
									}
								}
							});
						}else{
							alert("Please Enter Employee Code");
						}
            }
            //End here
			
			//Added by Srikar To Check Inactive Status For Appointment Booked Employee
            function checkInactiveforEmployee(empstatus){
              //alert(empstatus);
            var empstatus = document.getElementById('employementStatus').value;
            var empId = document.getElementById("employeeID").value;
			var dates=[];
					if(empstatus.length !=0  && empstatus!='undefined'){
							$.ajax({
								type: "POST",
								url: "ajaxAction.do?dispatch=checkInactivestatusforappointmentemployee&empstatus="+empstatus+"&employeeID="+empId,
 							    dataType:"json",
								success: function(data){
									console.log(data);
									if(data.Messages && data.Messages.length){
										for(var i=0;i<data.Messages.length;i++){
											if(data.Messages[i].ShedulingDate)
											dates.push(data.Messages[i].ShedulingDate);
										}
										if(dates.length>0){
										alert("Appointment Is Already Booked For Following Dates-  "+dates.join(','));
										document.getElementById('employementStatus').value='active';
										return false;
										}
									}
								}
							});
						}
            }
            //End here
			$(document).ready(function(){
				$("#department option[value='1525']").hide();
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");  %>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Employee Registration', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			<%	}%>
				loadValues()
			});
			function validateAge() {
             var dobInput = document.getElementById("dateOfBirth").value;
                if (!dobInput) return; 
                var parts = dobInput.split('/');
                if (parts.length !== 3 || isNaN(parts[0]) || isNaN(parts[1]) || isNaN(parts[2])) {
                   return; 
                   }
    
                   var dob = new Date(parts[2], parts[1] - 1, parts[0]);

                     var today = new Date();
                       var age = today.getFullYear() - dob.getFullYear();
                        var m = today.getMonth() - dob.getMonth();
                       if (m < 0 || (m === 0 && today.getDate() < dob.getDate())) {
                        age--;
                         }
    
                      if (age < 18) {
                      showAgeError("Employee must be at least 18 years old");
					  return false;
                     }
					 return true;
                }
				function showAgeError(message) {
					document.getElementById("dateOfBirth").value = "";
					document.getElementById("dateOfBirth").focus();
					
					jQuery.blockUI({
						theme: true,
						title: 'Employee Registration',
						message: message,
						timeout: 2000
						});
						}
			function loadValues(){
				document.getElementById("spouseName").disabled				=	false;
			<% 	if(request.getAttribute("employeelist")!=null){
					form =(EmpDetailsTbl)request.getAttribute("employeelist");%>
						document.getElementById("employeeID").value='<%=form.getEmployeeId()%>';
			<%		if(form.getEmpCode()!=null){%>
						document.getElementById("empCode").value='<%=form.getEmpCode()%>'
			<%		}if(form.getFirstName()!=null){%>
						document.getElementById("firstName").value='<%=form.getFirstName()%>'
			<%		}if(form.getMiddleName()!=null){%>
						document.getElementById("middleName").value='<%=form.getMiddleName()%>'
			<%		}if(form.getLastName()!=null){%>
						document.getElementById("lastName").value='<%=form.getLastName()%>'
			<%		}if(form.getSpouseName()!=null){%>
						document.getElementById("spouseName").value='<%=form.getSpouseName()%>'
			<%		}if(form.getFatherName()!=null){%>
						document.getElementById("fatherName").value='<%=form.getFatherName()%>'
			<%		}if(form.getEmployementStatus()!=null){%>
						document.getElementById("employementStatus").value='<%=form.getEmployementStatus()%>'
			<%		}if(form.getEmergencyNo()!=null && form.getEmergencyNo() != "0" ){%>
						document.getElementById("emergencyNo").value='<%=form.getEmergencyNo()%>'
			<%		}if(form.getEmail()!=null){%>
						document.getElementById("email").value='<%=form.getEmail()%>'
			<%		}if(form.getRelHsno()!=null){%>
						document.getElementById("relHsno").value='<%=form.getRelHsno()%>'
			<%		}if(form.getRelCity()!=null){%>
						document.getElementById("relCity").value='<%=form.getRelCity()%>'
			<%		}if(form.getRelPincode()!=null){%>
						document.getElementById("relPincode").value='<%=form.getRelPincode()%>'
			<%		}if(form.getRelPhone()!=null && form.getRelPhone() !="0"){%>
						document.getElementById("relPhone").value='<%=form.getRelPhone()%>'
			<%		}if(form.getPerHsno()!=null){%>
						document.getElementById("perHsno").value='<%=form.getPerHsno()%>'
			<%	    }if(form.getPerCity()!=null){%>
						document.getElementById("perCity").value='<%=form.getPerCity()%>'
			<%	    }if(form.getPerPincode()!=null){%>
						document.getElementById("perPincode").value='<%=form.getPerPincode()%>'
			<%	    }if(form.getYearexp()!=null){%>
						document.getElementById("yearexp").value='<%=form.getYearexp()%>'
			<%		}if(form.getEmpRegNum()!=null){System.out.println("============================================="+form.getEmpRegNum()); %>
		                document.getElementById("empRegNum").value = '<%=form.getEmpRegNum()%>'
	        <%      }if(form.getPanNumber()!=null){%>
						document.getElementById("panNumber").value='<%=form.getPanNumber()%>'
			<%		}if(form.getMothersMaidenName()!=null){%>
						document.getElementById("mothersMaidenName").value='<%=form.getMothersMaidenName()%>'
			<%		}if(form.getQualification()!=null){%>
						document.getElementById("qualification").value='<%=form.getQualification()%>'
			<%		}if(form.getEmpRegNum()!=null){%>
						document.getElementById("empRegNum").value='<%=form.getEmpRegNum()%>'
			<%		}if(form.getDoctordetails()!=null){%>
						document.getElementById("doctordetails").value='<%=form.getDoctordetails().replaceAll("\\r\\n|\\r|\\n", " ").replace("'", "\\'")%>'
			<%		}	if(form.getDesigation()!=null){
						String desigation	=	form.getDesigation().toString().replaceAll("\"", "").replaceAll("\'", "");								%>
						document.getElementById("desigation").value='<%=desigation%>'
			<%		}if(form.getEmployeeProfDetailsTbl()!=null){%>
						document.getElementById("hrEmpId").value='<%=form.getEmployeeProfDetailsTbl().getEmployeeId()%>'
			<%		}
			if(form.getDesigation()!=null){%>
						document.getElementById("desigation").value='<%=form.getDesigation().trim()%>'
			<%		}if(form.getMaritalStatus()!=null){%>
						var length 												=	document.getElementById("maritalStatus").options.length;
						for(i=0;i<length;i++) {
							if(document.getElementById("maritalStatus").options[i].value	==	'<%=form.getMaritalStatus()%>') {
								document.getElementById("maritalStatus").options[i].selected	=	true;
							}
						}
			<%		}if(form.getDob()!=null){
						Date db = form.getDob();
						String dob=util.convertDateFormat(db); %>
						document.getElementById("dateOfBirth").value='<%=dob%>'
			<%		}if(form.getDoj()!=null){
						Date db = form.getDoj();
						String dob=util.convertDateFormat(db); %>
						document.getElementById("dateOfJion").value='<%=dob%>'
			<%		}if(form.getDateOfLeaving()!=null){
						Date db = form.getDateOfLeaving();
						String dob=util.convertDateFormat(db); %>
						document.getElementById("dateOfLeave").value='<%=dob%>'
			<%		}%>
					var request1 = new XMLHttpRequest();
					var empCode = document.getElementById("empCode").value;
				  	
				  	var isImageExist = false;
			          isImageExist = doesFileExist('https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.jpg');
			          request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.jpg', true);
			          if(isImageExist != true){
			        	  isImageExist = doesFileExist('https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.png');
			        	  request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.png', true);
			          }
			          if(isImageExist != true){
			        	  isImageExist = doesFileExist('https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.jpeg');
			        	  request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.jpeg', true);
			          }
			     	request1.send();
			     	request1.onload = function() {
						if (request1.status == 200) 
						{  
					          document.getElementById('imagePath').style.display='block';
					          var isImageExist1 = false;
					          isImageExist1 = doesFileExist('https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.jpg');
					          document.getElementById("imagePath").innerHTML = '<img src="https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.jpg" alt="Photo" height="80" width="80">';
					          if(isImageExist1 != true){
					        	  isImageExist1 = doesFileExist('https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.png');
						          document.getElementById("imagePath").innerHTML = '<img src="https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.png" alt="Photo" height="80" width="80">';
					          }
					          if(isImageExist1 != true){
					        	  isImageExist1 = doesFileExist('https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.jpeg');
						          document.getElementById("imagePath").innerHTML = '<img src="https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.jpeg" alt="Photo" height="80" width="80">';
					          }
						}
					}
					
					var request2 = new XMLHttpRequest();
				  	var isImageExist2 = false;
			          isImageExist2 = doesFileExist('https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.jpg');
			          request2.open("GET", 'https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.jpg', true);
			          if(isImageExist2 != true){
			        	  isImageExist2 = doesFileExist('https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.png');
			        	  request2.open("GET", 'https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.png', true);
			          }
			          if(isImageExist2 != true){
			        	  isImageExist2 = doesFileExist('https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.jpeg');
			        	  request2.open("GET", 'https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpSignature_'+empCode+'.jpeg', true);
			          }
			     	request2.send();
			     	request2.onload = function() {
						if (request2.status == 200) 
						{  
					          document.getElementById('imagePath1').style.display='block';
					          var isImageExist3 = false;
					          isImageExist3 = doesFileExist('https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpImages_'+empCode+'.jpg');
					          document.getElementById("imagePath1").innerHTML = '<img src="https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpImages_'+empCode+'.jpg" alt="Photo" height="80" width="80">';
					          if(isImageExist3 != true){
					        	  isImageExist3 = doesFileExist('https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpImages_'+empCode+'.png');
						          document.getElementById("imagePath1").innerHTML = '<img src="https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpImages_'+empCode+'.png" alt="Photo" height="80" width="80">';
					          }
					          if(isImageExist3 != true){
					        	  isImageExist3 = doesFileExist('https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpImages_'+empCode+'.jpeg');
						          document.getElementById("imagePath1").innerHTML = '<img src="https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpImages_'+empCode+'.jpeg" alt="Photo" height="80" width="80">';
					          }
						}
					}
	     	<%		if(form.getEmployementStatus()!=null){%>
						$("select[name='employementStatus'] option[value='<%=form.getEmployementStatus()%>']").attr("selected", true);
			<%		}if(form.getTokenPrefix()!=null){ %>
				       document.getElementById("tokenPrefix").value = '<%=form.getTokenPrefix().trim()%>'
			<%   	}if(form.getRoomNumber()!=null){ %>
			       		document.getElementById("empRoomNo").value = '<%=form.getRoomNumber()%>'
		  	<%   	}if(form.getIsAdmin()!=null && form.getIsAdmin()==1){%>
						document.getElementById("isAdmin").checked=true;
			<%		}%>
		  	<%-- if(form.getIsGPReferal()!=null && form.getIsGPReferal()==0){%>			
			           document.getElementById("gpReferalNo").click();
		    <%		}else{ %>
					  document.getElementById("gpReferalYes").click();
			<%
			        } --%><% }  %>
			}
			function getEmpDetails()
			{
				var url="employeeSFS.jsp?screen=empCreation";
				window.open(url,'123','width=850,height=650');
			}
			function getEmployeeSearchSFS(employeeId){
			if(employeeId[0]!=null){
					document.getElementById("hrEmpId").value=employeeId[0];
					document.getElementById("hrEmpId").disabled = false;
					document.getElementById("hrEmpId").readOnly = true;
				}
			}
			function clear1(){
				document.getElementById("hrEmpId").value="";
			}
			function doesFileExist(urlToFile)
			{
				var xhr = new XMLHttpRequest();
			    xhr.open('HEAD', urlToFile, false);
			    xhr.send();

			    if (xhr.status == "404") {
			        console.log("File doesn't exist");
			        return false;
			    } else {
			        console.log("File exists");
			        return true;
			    }
			    <%-- var image = new Image();
			    var url_image = 'https://<%=ipaddress%>:<%=port%>/Employeeimages/EmpImages_'+empCode+'.png';
			    image.src = url_image;
			    if (image.width == 0) {
			       return false;
			    } else {
			       return true;
			    } --%>
			}
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			function createThumbNailForPhoto1(imag1){
				imag1 = 'data:image/png;base64,'+imag1;
				photoCard1.setAttribute("src", imag1);
			}
			function setTitle(value){
				var titleList = document.getElementById("title");
				var titleValue = document.getElementById("title").value;
				if(titleValue!=1005){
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
			
			function fillAddressDetails(value,to,from){
				if(value==true){
					document.getElementById(to+"Hsno").value=document.getElementById("relHsno").value;
					document.getElementById(to+"City").value=document.getElementById("relCity").value;
					var caCountries = document.getElementById("relCountry");
					var value = caCountries.options[caCountries.selectedIndex].value;
					document.getElementById(to+"Country").options[caCountries.selectedIndex].selected = true;
					var caStates = document.getElementById("relState");
					var stateValue = caStates.options[caStates.selectedIndex].value;
					getStatesandSelect(value,to+'State',stateValue);
					document.getElementById(to+"Pincode").value=document.getElementById("relPincode").value;
				}else {
				   document.getElementById(to+"Hsno").value="";
				   document.getElementById(to+"City").value="";
				    document.getElementById(to+"Country").options[0].selected = true;
				   document.getElementById(to+"State").options[0].selected = true;
				   document.getElementById(to+"Pincode").value="";				  
				}
			}
			function enablePrefix(){
				
				if(document.getElementById("empType").value	==	1086 || document.getElementById("empType").value	==	1106 ){
					$('.prefix span').remove();
					//$('.prefix').append("<span class='mandatory'>*</span>");
					$('#tokenPrefix').addClass("validate[optional]");
				}else{
					$('.prefix span').remove();
					$('#tokenPrefix').removeClass("validate[optional,custom[onlyLetterSp],maxSize[3]]");
				}
				
				if(document.getElementById("empType").value	==	1107){
				$('#empRegNum').addClass("validate[required,maxSize[20]]");
				$('#empRegNum').removeClass("validate[optional,maxSize[20]]");
				$('.regNoClass').append("<span class='mandatory'>*</span>");
				
				}else{
					$('#empRegNum').removeClass("validate[required,maxSize[20]]");
					$('#empRegNum').addClass("validate[optional,maxSize[20]]");
				}
			}
			function enableMedicalDiscipline(){
			if(document.getElementById("empType").value	==	1086 || document.getElementById("empType").value	==	1087 ){
										
										$('.mdss span').remove();
                                        $('.mdss').append("<span class='mandatory'>*</span>");
                                        $('#medicalDiscipline').addClass("validate[required]");
                                        $('#medicalDiscipline').removeClass("validate[optional]");

			}else{
					$('.mdss span').remove();
                                        $('#medicalDiscipline').addClass("validate[optional]");
                                        $('#medicalDiscipline').removeClass("validate[required]");

			}
			}
			function enableRoleid(){
			
			 if(document.getElementById("roleid").value	==	1157){
							$('#empRegNum').addClass("validate[required,maxSize[20]]");
							$('#empRegNum').removeClass("validate[optional,maxSize[20]]");
							$('.regNoClass').append("<span class='mandatory'>*</span>");
							}else{
								$('#empRegNum').removeClass("validate[required,maxSize[20]]");
								$('#empRegNum').addClass("validate[optional,maxSize[20]]");
							}
			}
			function Validate(event) {
                                var regex = new RegExp("[a-z A-Z 0-9-_+/%$.,()@#&=:;]");
                                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                                if (!regex.test(key)) {
                                        event.preventDefault();
                                        return false;
                                }
                        }
						
						function Validate1(event) {
                                var regex = new RegExp("[a-z A-Z 0-9-: ]");
                                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                                if (!regex.test(key)) {
                                        event.preventDefault();
                                        return false;
                                }
                        }
						function Validate2(event) {
                                var regex = new RegExp("[a-z A-Z 0-9 . ]");
                                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                                if (!regex.test(key)) {
                                        event.preventDefault();
                                        return false;
                                }
                        }
	
					function Resetvalues(){
						location.reload();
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
					 if(event.keyCode === 60 || event.keyCode === 62 || event.keyCode === 36) {//> and <,$
                        event.keyCode = 0;
                        return false;
                     }
					 if(event.keyCode === 64 || event.keyCode === 94 || event.keyCode === 33|| event.keyCode === 43|| event.keyCode === 61) {//^@!
                        event.keyCode = 0;
                        return false;
                     }
					 if(event.keyCode == 13) {//enter
				event.keyCode = 0;
				return false;
			}
                }
				function verifyEmergencyNo(emergencyNo){
					var flag = true;
					if(emergencyNo.length == 10){
						for(var i=0; i<emergencyNo.length; i++){
							if(emergencyNo.charAt(0) == emergencyNo.charAt(i)){
								flag	=	false;
							}
							else 
								return true;
						}
						if(flag == false){
							document.getElementById("emergencyNo").value = "";
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Employee Registration', 
								message:  'All digits of the mobile number should not be the same.', 
								timeout:   2000 
							});
						}
					}
					return flag;
				}
		</script>
	</head>
	<body>	
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Employee Registration</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="employeeAction.do" method="post" enctype="multipart/form-data">
					<table width="100%">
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
									<tr><input type="hidden" id="employeeID" name="employeeID" />
										<td  width="25%" align="right" class="md">Employee Code<span class="mandatory">*</span></td> 
										<td  width="25%" ><input type="text" id="empCode" name="empCode"  class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[10]]" maxlength="10" onblur="checkempcode()"/> <!--<input type="text" style="width: 80;" id="hrEmpId" maxlength='10' name="hrEmpId" readonly onchange="verifyHrId(this.value);" class="input_field_medium validate[optional]" placeholder="HR EMP ID" </td><input style="display: table-row;" type="button" id="substitute" name="substitute" value="..." onclick="getEmpDetails();" ><input style="display: table-row;" type="button" id="substitute1" name="substitute1" value="clear" onclick="clear1();" > -->
										<td width="25%" align="right">Employee Type <span class="mandatory">*</span></td>
										<td width="25%" >
										<select type="select" name="empType" id="empType" style="text-transform: uppercase;" class="input_field_mdropdown validate[required]" onChange="enablePrefix();enableMedicalDiscipline();">
										<option  value="">Select</option>
										 <% try{
												 Hashtable ht= util.getEmpTypeList();
												 ArrayList listOfIds =(ArrayList)ht.get("Ids");
												 Integer id=0;
												 String desc="";
												 int patientTypeId 		= 	0;
												 if(form.getMasterEmpTypeTbl() != null) {
													patientTypeId		=	form.getMasterEmpTypeTbl().getEmpTypeId(); 
												} 
												for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(id==patientTypeId){ %>
														<option selected="true" value="<%=id%>" > <%=desc%></option>
												<% 	}	else {  %>
													   <option value="<%=id%>" > <%=desc%></option>
												 <% }
													  
												  }}catch(Exception ex){} %>
										</select>
										</td>
									</tr>
									<tr>
										<td align="right" class="md">Title<span class="mandatory">*</span></td>
										<td>
										<select type="select" name="title" id="title" class="input_field_mdropdown validate[required]" onchange="setGender(this.value)">
											<option  value="">Select</option>
										<% try{
											Hashtable ht=  (Hashtable) application.getAttribute("titleList");
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int titleId=0;
											 if(form.getMasterTitleTbl() != null) {
												titleId		=	form.getMasterTitleTbl().getTitleId(); 
											}
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(id==titleId){ %>
												<option selected="true" value="<%=id%>" > <%=desc%></option>
											<%  	}	else {  %>
												   <option value="<%=id%>" > <%=desc%></option>
											 <%     }	
											 } }catch(Exception ex){ex.printStackTrace();} %>
											</select>
										</td>
										<td align="right">Gender <span class="mandatory">*</span></td>
										<td>
											<select name="gender" id="gender" class="input_field_mdropdown validate[required]" onchange="setTitle(this.value)">	
												<option  value="">Select</option>
												<% try{
													Hashtable ht=  (Hashtable) application.getAttribute("genderList");
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													Integer id=0;
													String desc="";
													int genderId=0;
													 if(form.getMasterGenderTbl() != null) {
														genderId		=	form.getMasterGenderTbl().getGenderId(); 
													}
													for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if(id==genderId){ %>
														<option selected="true" value="<%=id%>" > <%=desc%></option>
													<%  	}	else {  %>
														   <option value="<%=id%>" > <%=desc%></option>
													 <%     }	
													 } }catch(Exception ex){ex.printStackTrace();} %>
											</select>
										</td>
									</tr>  
									<tr>
										<td align="right" class="md">First Name <span class="mandatory">*</span></td>
										<td><input type="text" id="firstName" name="firstName"  style="text-transform:uppercase" onkeypress="return Validate(event)" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" maxlength="40" /> </td>
										<td align=right>Middle Name  </td>
										<td> <input type="text" id="middleName" name="middleName" style="text-transform:uppercase" onkeypress="return Validate(event)" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" maxlength="40"/> </td>
									</tr>
									<tr > 
										<td align="right" class="md">Last Name <span class="mandatory">*</span></td>
										<td> <input type="text" id="lastName" name="lastName" style="text-transform:uppercase" onkeypress="return Validate(event)" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" maxlength="40"/></td>
										<td align=right>Blood Group </td>
										<td><select name="bloodGroup" id="bloodGroup" class="input_field_mdropdown validate[optional]">
											<option  value="">Select</option>
												<% try{
													Hashtable ht=  (Hashtable) application.getAttribute("bloodGroupList");
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													Integer id=0;
													String desc="";
													int bloodGroupId=0;
													 if(form.getMasterBloodGroupTbl() != null) {
														bloodGroupId		=	form.getMasterBloodGroupTbl().getBloodGroupId(); 
													}
													for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if(id==bloodGroupId){ %>
														<option selected="true" value="<%=id%>" > <%=desc%></option>
													<%  	}	else {  %>
														   <option value="<%=id%>" > <%=desc%></option>
													 <%     }	
													 } }catch(Exception ex){ex.printStackTrace();} %>
											</select>
										</td>
									</tr>
									<tr>
										<td align="right" class="md">Date of Birth<span class="mandatory">*</span> </td>
										<td>
											<input class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" type="text" id="dateOfBirth" name="dateOfBirth" onchange="validateAge()"/>  
											[DD/MM/YYYY]
										</td>
										<td align="right" class="md">Date of Joining <span class="mandatory">*</span>
										</td>
										<td>
											<input  class="input_field_medium validate[required,custom[custdate],future[#dateOfBirth]] text-input datepicker" type="text" id="dateOfJion"  name="dateOfJion" />  
											[DD/MM/YYYY]
										</td>
									</tr>
									<tr>
										<td align=right>Marital Status</td>
										<td>
											<select name="maritalStatus" id="maritalStatus" onChange="maritalStatusFun(this.value)" class="input_field_mdropdown">
												<option  value="">Select</option>
												<option value="Single">Divorced</option>
												<option value="Married">Married</option>
												<option value="Divorced">Single</option>	
											</select>	
										</td>
										<td align=right>Spouse Name</td>
										<td><input type="text" id="spouseName" name="spouseName"  maxlength="40" onkeypress="return Validate(event)" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" />        </td>
									</tr>
									<tr >
										<td align=right>Father Name</td>
										<td><input type="text" id="fatherName" name="fatherName"  maxlength="40" onkeypress="return Validate(event)" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]"/>        </td>
										<td align=right>Religion</td>
										<td><select name="religion" id="religion" class="input_field_mdropdown">
											<option  value="">Select</option>
											<%  try{
													Hashtable ht=  (Hashtable) application.getAttribute("religionList");
													ArrayList listOfIds =(ArrayList) ht.get("Ids");
													Integer id=0; String desc="";
													int religionId=0;
													if(form.getMasterReligionTbl() != null) {
														religionId		=	form.getMasterReligionTbl().getReligionId(); 
													}
													for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc =  ht.get(id).toString();
														if(id==religionId){ %>
															<option selected="true" value="<%=id%>"> <%=desc%></option>
													<% 	}else {  %>
														   <option value="<%=id%>"> <%=desc%></option>
											   <%     }	
												 
													} }catch(Exception ex){ex.printStackTrace();} %>								
													</select>
										</td>
									</tr>
									<tr>
										<td align=right>Mothers Maiden Name  </td>
										<td> <input type="text" id="mothersMaidenName" name="mothersMaidenName" onkeypress="return Validate(event)" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" maxlength="40"/> </td>
										<td align="right" class="md">Language<span class="mandatory">*</span></td>
										<td><SELECT id="language" name="language" class="input_field_mdropdown validate[required]">
											<option  value="">Select</option>
											<% try{
												 Hashtable ht=  (Hashtable) application.getAttribute("languageList");
												 ArrayList listOfIds =(ArrayList)ht.get("Ids");
												 Integer id=0; String desc="";Byte lFlag = 0;
												 int laguageId=0;
												 if(form.getMasterLanguageTbl() != null) {
													laguageId		=	form.getMasterLanguageTbl().getLanguageId(); 
												}
												 for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(laguageId==0){
														lFlag = util.getLanguageFlag(id);
													}
													if(id==laguageId ){%>
														   <option selected="true" value="<%=id%>"> <%=desc%></option>
													   <%  	}	else {  %>
															  <option value="<%=id%>"> <%=desc%></option>
												  <%     }	
											  } }catch(Exception ex){ex.printStackTrace();} %>	
											</SELECT>
										</td>
										
									</tr>
									<tr >
										<td align="right" class="md">Mobile<span class="mandatory">*</span></td>
										<td><input type="text" id="emergencyNo" name="emergencyNo" minlength="0" maxlength="10" class="input_field_medium validate[[required] custom[integer],minSize[10]]" onchange="verifyEmergencyNo(this.value);" />        </td>
										<td align=right>Email</td>
										<td><input type="text" id="email" name="email" class="input_field_medium validate[custom[email]]"/>     </td>
									</tr>
									<tr>
										<td align="right" class="md">Qualification</td>
										<td><input type="text" id="qualification" name="qualification"  onkeypress="return Validate(event)" class="input_field_medium validate[optional,maxSize[40]]" maxlength="40" /> </td>
										<td align=right>Designation </td>
										<td> <input type="text" id="desigation" name="desigation" onkeypress="return checkQuote();" maxlength="40"/> </td>
									</tr>
									<tr>
										<td align="right" class="md">Speciality<span class="mandatory">*</span></td>
										<td><SELECT id="department" name="department"	class="input_field_mdropdown validate[required]">
											<option  value="">Select</option>
											<% try{
												 Hashtable ht= util.getDepartmentList();
												 ArrayList listOfIds =(ArrayList)ht.get("Ids");
												 Integer id=0; String desc="";
												 int deptid=0;
												 if(form.getMasterDepartmentTblByDeptId()!= null) {
													 deptid		=	form.getMasterDepartmentTblByDeptId().getDeptId(); 
												}
												 for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(id==deptid ){%>
														   <option selected="true" value="<%=id%>"> <%=desc%></option>
												 <% }else{ %>
															  <option value="<%=id%>"> <%=desc%></option>
												  <% }	
											  } }catch(Exception ex){ex.printStackTrace();} %>	
											</SELECT>
										</td>
										<td align="right" class="md">Role<span class="mandatory">*</span></td>
										<td><SELECT id="roleid" name="roleid"  style="text-transform: uppercase;" class="input_field_mdropdown validate[required]" onChange="enableRoleid()">
											<option  value="">Select</option>
											<% try{
												 Hashtable ht= util.getRolesList();
												 ArrayList listOfIds =(ArrayList)ht.get("Ids");
												 Integer id=0; String desc="";
												 int roleID=0;
												 if(form.getMasterRoleTbl()!= null) {
													roleID		=	form.getMasterRoleTbl().getRoleId(); 
												}
												 for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(id==roleID ){%>
														   <option selected="true" value="<%=id%>"> <%=desc%></option>
												 <% }else {  %>
															  <option value="<%=id%>"> <%=desc%></option>
												  <% }	
											  } }catch(Exception ex){ex.printStackTrace();} %>	
											</SELECT>
										</td>
									</tr>
									<tr>
										<td align="right">Years of exp.</td>
										<td><input type="text" id="yearexp"  maxlength="40" name="yearexp" onkeypress="return Validate2(event)" class="input_field_medium validate[optional,maxSize[40]]"/></td>
										<td align="right">PAN Number</td>  
										<td><input type="text" name="panNumber"	id="panNumber" minlength="0" maxlength="10" class="input_field_medium validate[optional,custom[onlyLetterNumber]]" onkeypress="return checkQuote();"/></td>
									</tr>
									<tr>
										<td align=right>Employee Status<span class="mandatory">*</span></td>  
										<td><SELECT id="employementStatus" name="employementStatus" class="input_field_mdropdown validate[required]" onChange ="checkInactiveforEmployee(this.value);">
											<!-- <option  value="">Select</option> -->
											<option value="active"> Active</option>
											<option value="inactive"> In Active</option>
											</SELECT>
										<td align="right">Date of Leaving</td>  
										<td><input  class="input_field_medium validate[custom[custdate]] text-input datepicker" type="text" id="dateOfLeave" name="dateOfLeave" onkeypress="return checkQuote();" />  
											[DD/MM/YYYY]</td>
									</tr>
									<tr>
									    <td align="right" class="prefix">Employee Prefix</td>
										<td><input type="text" id="tokenPrefix" name="tokenPrefix"  maxlength="3" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[3]]" onkeypress="return checkQuote();"/> </td>
										<td align="right">Room No.</td>
										<td><input type="text" id="empRoomNo" name="empRoomNo" minlength="0" maxlength="20" onkeypress="return Validate1(event)";]" /></td>
									</tr>
									<tr>
									  <!--  <td align=right>Is GP Referral</td>
										<td> <input type="radio" id="gpReferalYes" name="gpReferal" value="Yes"/>Yes
										     <input type="radio" id="gpReferalNo" checked="checked" name="gpReferal" value="No"/>No</td> -->
										<td align="right" class="md">Regn. No.</td>
										<td><input type="text" id="empRegNum" name="empRegNum" onkeypress="return Validate(event)" maxlength="20" class="input_field_medium validate[optional,maxSize[20]]" /></td>
										<!--<td align="right">Is Super Admin</td>
										<td><input type="checkbox" id="isAdmin" name="isAdmin"></td> -->
										<td align="right" class="mdss" >Medical Discipline </td>
										<td>
											<select id="medicalDiscipline" name="medicalDiscipline" class="input_field_mdropdown">
												<option value="">Select</option>
							<% 					try {
													Hashtable ht		= 	util.getMedicalDisiciplineList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													int id				=	0; 
													String desc			=	"";
													int medDispId		=	0;
													if(form.getMasterMedicalDisciplineTbl()!= null) {
														medDispId		=	form.getMasterMedicalDisciplineTbl().getMedicalDisciplineId(); 
													}													
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(id).toString();
															if(id == medDispId ) { %>
																<option selected value="<%=id%>"> <%=desc%></option>
							<% 								} else {  %>
																<option value="<%=id%>"> <%=desc%></option>
							<% 								}
														}
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												} 	%>
											</select>
										</td>
									</tr>
                                    
									<tr>
										
										<td align="right" class="md">Doctor Additional Details</td>
										<td><textarea  id="doctordetails" name="doctordetails"  class="input_field_medium validate[optional,maxSize[200]]" maxlength="200" onkeypress="return checkQuote();"  /></textarea></td>
										<td align=right>
											
										</td>  
										<td></td>
									</tr>
									<tr>
										<td align="right">
											Signature
										</td>  
										<td><input type="file" name="file" id="file" onchange="validateSize(this, 'file')" value=""/></td>
										<td align="right">
											Employee Image
										</td>  
										<td><input type="file" name="file1" id="file1" onchange="validateSize(this, 'file1')" value=""/></td>
									</tr>
									<tr>
										<td align="right"></td>
										<td><div style="display:none;" id="imagePath" align="center"><img id="photoCard" width="104" height="127"></div></td>
										<td align="right"></td>  
										<td><div style="display:none;" id="imagePath1" align="center"><img id="photoCard1" width="104" height="127"></div></td>
									</tr>
									<tr>
									<td></td>
									<td align="left" style="color:#ff0202; font-weight:700;font-size: 13px;"><h5>Only JPEG,JPG and PNG format is allowed and Max per file size is 100Kb.</h5></td>
									<td></td>
									<td align="left" style="color:#ff0202; font-weight:700;font-size: 13px;"><h5>Only JPEG,JPG and PNG format is allowed and Max per file size is 100Kb.</h5></td>
									<td></td>
									</tr>
									
								</table>
							</td>
						</tr>
						<tr>
							<td width="50%" align="left">
								<table width="100%">
									<tbody>
										<tr>
											<td colspan="2" align="left">
												<fieldset class="step">
													<legend>Correspondence Address </legend>
												</fieldset>
											</td>
										</tr>
										<tr>
											<td width="35%" align="right" class="md">House No. / Street<span class="mandatory">*</span></td>
											<td ><input type="text" id="relHsno" name="relHsno"  onkeypress="return Validate(event)"; class="input_field_medium validate[required,maxSize[100]]" maxlength="100"/ ></td>
										</tr>
									<!--	<tr>
											<td width="50%" align="right" class="md">Location </td>
											<td ><input type="text" id="relStreet" name="relStreet" class="input_field_medium validate[required,maxSize[40]]" maxlength="40" />        </td>
										</tr>-->
										<tr >
											<td width="50%" align="right" class="md">City <span class="mandatory">*</span></td>
											<td ><input type="text" id="relCity" name="relCity" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[100]]" maxlength="100" /></td>
										</tr>
										<tr>
											<td width="50%" align="right" class="md">Country <span class="mandatory">*</span></td>
											<td><SELECT id="relCountry" name="relCountry" class="input_field_mdropdown validate[required]" onChange="getStates(this.value,'relState')">
												  <OPTION value="">Select</OPTION>
												<% try{
													   Hashtable ht=  (Hashtable) application.getAttribute("countryList");
													   ArrayList listOfIds =(ArrayList)ht.get("Ids");
													   Integer id=0; String desc="";int countryId=0;
													   if(form.getMasterCountryTblByRelCountryId() != null) {
															 countryId		=	form.getMasterCountryTblByRelCountryId().getCountryId(); 
													   } 
														for(int i=0;i<listOfIds.size();i++){
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();
															if(id==countryId){ %>
															   <option selected="true" value="<%=id%>"> <%=desc%></option>
															  <% }else {  %>
																  <option value="<%=id%>"> <%=desc%></option>
															  <%    }	
														}
														}catch(Exception ex){ex.printStackTrace();} %>	
											  </SELECT>
											</td>
										</tr>
										<tr >
											<td width="50%" align="right" class="md">State <span class="mandatory">*</span></td>
											<td ><SELECT id="relState" name="relState" class="input_field_mdropdown validate[required]">
												<option  value="">Select</option>
											   <% try{
												int lid				=	0;											
												if(form.getMasterCountryTblByRelCountryId() != null) {
													lid				=	form.getMasterCountryTblByRelCountryId().getCountryId();
												}
												Hashtable ht= util.getStatesListByCountry(lid);
												ArrayList listOfIds = (ArrayList)ht.get("Ids");
												Integer id=0;
												String desc="";
												int stateId=0;
												if(form.getMasterStateTblByRelStateId() != null) {
													stateId				=	form.getMasterStateTblByRelStateId().getStateId();
												}
												for(int i=0; i<listOfIds.size();i++){
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(id==stateId){ %>
													 <option selected="true" value="<%=id%>"> <%=desc%></option>
													  <% }else {  %>
														  <option value="<%=id%>"> <%=desc%></option>
													  <%    }		
												
												} }catch(Exception ex){ex.printStackTrace();}%>
												</SELECT>
											</td>
										</tr> 
										<tr >
											<td align=right>Pincode </td>
											<td ><input type="text" id="relPincode" name="relPincode"  maxlength="6" class="input_field_medium validate[custom[onlyNumbers, minSize[6],maxSize[6]]]" />        </td>
										</tr>
										<tr>
											<td align=right>Phone </td>
											<td ><input type="text" id="relPhone" name="relPhone" minlength="0" maxlength="10" class="input_field_medium validate[custom[integer],minSize[10]]"" />        </td>
										</tr>
									</tbody>
								</table>
							</td>
							<td width="50%" align="right" valign="top">
								<table width="100%">
									<tbody>
										<tr align="left">
											<td width="50%" align="left"><fieldset class="step"><legend>Permanent Address</legend></fieldset> </td>
											<Td align="center" bgcolor="#D3DCE3">Copy from - 
												<input type="checkbox" id="paCopyFromCA" name="paCopyFromCA" onclick="fillAddressDetails(this.checked,'per','rel')"/>
												Corresp
											</td>
										</tr>
										<tr >
											<input type="hidden" id="permanentAddressId" name="permanentAddressId" />
											<td width="40%"  align=right>House No. / Street </td>
											<td ><input type="text" id="perHsno" name="perHsno"  maxlength="100"  class="input_field_medium"/>        </td>
										</tr>
										<tr >
											<td align=right>City</td>
											<td ><input type="text" id="perCity" name="perCity"  maxlength="100"  class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[100]]" /></td>
										</tr>
										<tr >
											<td align=right>Country</td>
											<td><SELECT id="perCountry" name="perCountry" onChange="getStates(this.value,'perState')" class="input_field_mdropdown">
												 <OPTION value="">Select</OPTION>
											<% try{
													 Hashtable ht=  (Hashtable) application.getAttribute("countryList");
													 ArrayList listOfIds =(ArrayList)ht.get("Ids");
													 int id=0; String desc="";int countryId=0;
													 if(form.getMasterCountryTblByPerCountryId()!= null) {
														countryId		=	form.getMasterCountryTblByPerCountryId().getCountryId();
													} 
													 for(int i=0;i<listOfIds.size();i++){
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if(id==countryId){ %>
														   <option selected="true" value="<%=id%>"> <%=desc%></option>
														  <% }else {  %>
															  <option value="<%=id%>"> <%=desc%></option>
														  <%    }	
												   
												 } }catch(Exception ex){ex.printStackTrace();} %>									  
												</SELECT>
											</td>
										</tr>
										<tr >
											<td  align=right>State</td>
											<td ><SELECT id="perState" name="perState" class="input_field_mdropdown">
												<OPTION value="">Select</OPTION>
											   <% try{
													int plid				=	0;											
													if(form.getMasterCountryTblByPerCountryId() != null) {
														plid				=	form.getMasterCountryTblByPerCountryId().getCountryId();
													}
													Hashtable ht= util.getStatesListByCountry(plid);
													ArrayList listOfIds = (ArrayList)ht.get("Ids");
													Integer id=0;
													String desc="";
													int stateId=0;
													if(form.getMasterStateTblByPerStateId() != null) {
														stateId				=	form.getMasterStateTblByPerStateId().getStateId();
													}
													for(int i=0; i<listOfIds.size();i++){
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if(id==stateId){ %>
														 <option selected="true" value="<%=id%>"> <%=desc%></option>
														  <% }else {  %>
															  <option value="<%=id%>"> <%=desc%></option>
														  <%    }											
													} }catch(Exception ex){ex.printStackTrace();}%>
												</SELECT>
											</td>
										</tr>
										<tr >
											<td align=right>Pincode </td>
											<td ><input type="text" id="perPincode" name="perPincode"  maxlength="6" class="input_field_medium validate[custom[onlyNumbers,minSize[6], maxSize[6]]]"/>        </td>
										</tr>
									<!--<tr>
											<td align=right>Phone </td>
											<td ><input type="text" id="permanentPhoneNum" name="permanentPhoneNum"  maxlength="14" class="input_field_medium validate[optional,custom[integer],minSize[10],maxSize[10]]"/>        </td>
										</tr>-->
									</tbody>
								</table>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="5">
								<%if(request.getAttribute("update")!=null){%>
									<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onClick="set('updateEmployee');"/> 
									<input type="button" name="reset" id="reset" value="Reset" onClick="Resetvalues();">
							   <%}else{%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onClick="set('saveEmployee');"/> 
									<input type="button" name="reset" id="reset" value="Reset" onClick="Resetvalues();">
							  <%}%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
            </div>
        </div>		
	</body>