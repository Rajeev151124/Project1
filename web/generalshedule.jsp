<%@page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@ page import="com.cgsl.neura.bean.ShedulingDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.RosterDetailedTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Calendar"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%		Utility util 				=   Utility.getInstance();
		HttpSession slotSession		=	request.getSession(false);
		ArrayList timeList			=	new ArrayList();
		ArrayList breakTimeList		=	new ArrayList();
		ArrayList leaveTimeList		=	new ArrayList();
		if(request.getAttribute("slots1")!=null){
			timeList=(ArrayList)request.getAttribute("slots1");	
		} if(slotSession.getAttribute("slots1")!=null){
			timeList=(ArrayList)request.getAttribute("slots1");	
		}if(request.getAttribute("breakSlots")!=null){
			breakTimeList=(ArrayList)request.getAttribute("breakSlots");	
		}if(request.getAttribute("leaveSlots")!=null){
			leaveTimeList=(ArrayList)request.getAttribute("leaveSlots");	
		} String sdDate =  "";  
int tsize = (timeList != null) ? timeList.size() : 0;  
String bookSchedule = "";
		if(request.getAttribute("bookScheduled")!=null) {
			bookSchedule = (String)request.getAttribute("bookScheduled");
		} %>
		<jsp:useBean id="form1" class="com.cgsl.neura.bean.RosterDetailedTbl" scope="page" />
<html>
	<head>
		<!--Auto Complete Manager-->
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<link href="css/his.css.css" type="text/css" rel="stylesheet"/>
		<LINK href="css/style.css" type="text/css" rel="stylesheet"/>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css"/>
		<script  src="js/ajax.js"></script>
		<script  src="js/episodeajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script src="autocompleteManager/cgslJquery.js"></script>
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<style>
				.ui-autocomplete-loading {
					background: white url('images/waitloader.gif') right center no-repeat;
				}
				a.cancelSch{text-decoration:underline;color:#00FF00;}
				a.cancelSchedule{pointer-events: none;color:#A9A9A9;}
				a.cancelSch:hover{text-decoration:underline;color:#FF0000;}
		</style>	
		<script>
		// Added by Anil Kumar to  restrict page  refresh.
		  document.addEventListener("keydown", function (event) {
          if (event.key === "F5" ||  (event.ctrlKey && event.key === "r") ||   (event.ctrlKey && event.shiftKey && event.key === "R")) {
                event.preventDefault();
            }
        });
		document.addEventListener("contextmenu", function (event) {
            event.preventDefault();
        });
		// END 
		 <%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
						window.moveTo(0,0); 
						window.resizeTo(screen.availWidth ,screen.availHeight);
						function set(target){
							$('.addPointerEvents').addClass('pointerEvents');
											   setTimeout(function () {
								$('.addPointerEvents').removeClass('pointerEvents');
											}, 3000)
							document.saveForm.dispatch.value=target;
						}
						function setForCancel(target){
							console.log(target);
							document.saveForm.dispatch.value=target;
							document.getElementById('saveForm').action = "generalSlot.do";
							$('#saveForm').trigger('submit');
						}
						function validateFetch(){
							if(document.getElementById("patientRegistration1").checked){
								var p=document.getElementById("patientId").value;
								if(p=="null" || p=="") {
									alert("Plz Enter Patient ID");
									document.getElementById("patientId").focus();
									return false;
								}	
							}
							if(document.getElementById("patientRegistration2").checked){
								var tn=document.getElementById("tempName").value;
								var tm=document.getElementById("tempMobileNo").value;
								var tdob=document.getElementById("dateOfBirth").value;
								var tg=document.getElementById("tempGender").value;
								if(tn ==	"" && tm == "" && tn == "" && tdob == "" && tg == "") {
									alert("Plz Enter Temporary Details");
									document.getElementById("tempName").focus();
									return false;
								}
							}
							 var listSize = parseInt(document.getElementById("kvalue").value);
								var counter = 0;
								for (var i = 0; i < listSize; i++) {
									var checkBox = document.getElementById("cb" + i);
									if (checkBox && checkBox.checked) {
										selectedCount++;
									}
								}				
							if (selectedCount === 0) {
								alert("At least one slot should be selected");
								return false;
							}
							if(counter>1){
								alert("Multiple slots should not be select");
								return false;
							}
							var flag = $("#saveForm").validationEngine('validate');								
							if(flag){
								document.saveForm.book.disabled=false;
							}
							return true;
						}	
			function validateFetch() {
						if (document.getElementById("patientRegistration1").checked) {
							var patientId = document.getElementById("patientId").value;
							if (patientId === "null" || patientId.trim() === "") {
								alert("Please Enter Patient ID");
								document.getElementById("patientId").focus();
								return false;
							}
						}
						if (document.getElementById("patientRegistration2").checked) {
							var tempName = document.getElementById("tempName").value.trim();
							var tempMobileNo = document.getElementById("tempMobileNo").value.trim();
							var dateOfBirth = document.getElementById("dateOfBirth").value.trim();
							var tempGender = document.getElementById("tempGender").value.trim();
							if (tempName === "" && tempMobileNo === "" && dateOfBirth === "" && tempGender === "") {
								alert("Please Enter Temporary Details");
								document.getElementById("tempName").focus();
								return false;
							}
						}
						var listSize = parseInt(document.getElementById("kvalue").value);
						var selectedCount = 0;
						for (var i = 0; i < listSize; i++) {
							var checkBox = document.getElementById("cb" + i);
							if (checkBox && checkBox.checked) {
								selectedCount++;
							}
						}if (selectedCount === 0) {
							alert("At least one slot should be selected");
							return false;
						}if (selectedCount > 1) {
							alert("Multiple slots should not be selected");
							return false;
						}
						// Validate the form using validation engine
						var isFormValid = $("#saveForm").validationEngine('validate');
						if (isFormValid) {
							document.saveForm.book.disabled = false;
						}
						return isFormValid;
					}
			function MM_openBrWindow1(theURL,winName,features) {
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				$('#mobile').addClass("validate[required]"); 
			 <% if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Schedule and Appointment', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
						document.saveForm.book.disabled=false;
			 <% }
				String prevDate	=	"";
				if(request.getParameter("previousDate")!=null && !request.getParameter("previousDate").equals("")){
					prevDate	=	request.getParameter("previousDate"); %>
					document.getElementById("oldDate").value	=	"<%=request.getParameter("previousDate")%>";
					document.getElementById("book").style.display	=	"none";
			<%	}
				String patId="";
				String patName="";
				String patgender="";
				String patdob="";
				String patage="";
				SimpleDateFormat sdfDate1 		= 	new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat sdfDate2 		= 	new SimpleDateFormat(util.getDateFormat());
				SimpleDateFormat sdfDate3 		= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				if(request.getParameter("patId")!=null) {
					patId=request.getParameter("patId");
					if(patId.startsWith("TP")){	%>
						document.getElementById("patientRegistration2").checked	=	true;
						document.getElementById("tempPatientId").value=	'<%=patId%>';
				<%	}else{	%>
						document.getElementById("patientId").value=	'<%=patId%>';
				<%	}	%>
					document.getElementById("normalRegId").style.display="none";
					document.getElementById("patTypeRow").style.display="none";
		<%		}if(request.getParameter("patName")!=null) {%>
					document.getElementById("patientname").value=	'<%=patName%>';
		<%		}if(request.getParameter("gender")!=null) {%>
					document.getElementById("gender").value=	'<%=patgender%>';
		<%		}if(request.getParameter("dob")!=null) {%>
					document.getElementById("age").value=	'<%=patage%>';
		<%		}
				String activityAreas="";
				if(request.getAttribute("activityArea1")!=null){
					form1=(RosterDetailedTbl)request.getAttribute("activityArea1");
					slotSession.setAttribute("activityArea1",form1);
				}
				if(slotSession.getAttribute("activityArea1")!=null){
					form1=(RosterDetailedTbl)slotSession.getAttribute("activityArea1");
					slotSession.setAttribute("activityArea1",form1);
				} %>
			});
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			} 
			function validateSave() {
				var v=document.getElementById("kvalue").value;
				var flag=false;
				for(var i=0;i<v;i++){
					if(document.getElementById("checkedValues"+i).checked){
						flag=true;
						return false;
					}
				}
			}
			function GetValueFromChild(val1,val2,val3,val4,val5,val6,val7){
				document.getElementById('patientId').value=val1;
				document.getElementById('patientname').value=val2;
				document.getElementById('age').value=val4;
				document.getElementById('gender').value=val5;
				document.getElementById('patientId').focus(); 
			}
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL		=	""+pageURL+"?criteria="+criteria;
				var left 		= 	(screen.width/2)-(w/2)+85;
				var top 		= 	(screen.height/2)-(h/2)-32;
				var targetWin 	= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			function normalTemp(val) {
				if(val == 'normal') {
					document.getElementById('normalRegId').style.display	=	"table";
					document.getElementById('tempRegId').style.display		=	"none";
					document.getElementById('tempPatientId').value 			= 	"";
					document.getElementById('tempName').value 			= 	"";
					document.getElementById('dateOfBirth').value 			= 	"";
					document.getElementById('tempGender').value 			= 	"";
					document.getElementById('tempMobileNo').value 			= 	"";
					document.getElementById('ageYear').value 			= 	"";
					document.getElementById('ageMonth').value 			= 	"";
					document.getElementById('ageDays').value 			= 	"";
					if(document.getElementById("reschCheckbox").checked){
						document.getElementById("reschCheckbox").checked	=	false;
						document.getElementById("reschDate").style.display	=	"none";
					}
					document.getElementById("reschDate").value			=	"";
				}else if(val == 'temporary') {
					document.getElementById('normalRegId').style.display	=	"none";
					document.getElementById('tempRegId').style.display		=	"table";
					document.getElementById('patientname').value 			= 	"";
					document.getElementById('patientId').value 	= 	"";
					document.getElementById('age').value = "";
					document.getElementById('gender').value = "";
					if(document.getElementById("reschTempCheckbox").checked){
						document.getElementById("reschTempCheckbox").checked	=	false;
						document.getElementById("reschTempDate").style.display	=	"none";
					}
					document.getElementById("reschTempDate").value			=	"";
				}
				document.getElementById("rescheduleSpeicalityID").style.display		=	"none";
				document.getElementById("rescheduleSpeicalityDocID").style.display	=	"none";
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
			});
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#tempPatientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchTempPatient",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 500
						});					
						},		
					select: function( event, ui ) {
						$( "#tempPatientId" ).val( ui.item.id );
						document.getElementById("tempPatientId").readOnly=true;
						$( "#tempName" ).val( ui.item.name );
						$( "#dateOfBirth" ).val( ui.item.dob );
						findAgeFromDOB(ui.item.dob,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge'); 
						$( "#tempGender" ).val( ui.item.genderId );
						$( "#tempMobileNo" ).val( ui.item.mobile );
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("tempPatientId").value='';
							document.getElementById("tempName").value='';
							document.getElementById("dateOfBirth").value='';
							document.getElementById("tempGender").value='';
							document.getElementById("tempMobileNo").value='';
							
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.dob + "-" + item.gender + "-" + item.mobile+" </a>" )
					.appendTo( ul );
				};	
			});
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientFromRegisteration",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$( "#patientId" ).val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
						$( "#patientname" ).val( ui.item.name );
						$( "#age" ).val( ui.item.age);
						$( "#gender" ).val( ui.item.gender );
						$( "#mobile" ).val( ui.item.mobile );
						
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("patientname").value='';
							document.getElementById("age").value='';
							document.getElementById("gender").value='';
							document.getElementById("mobile").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
					
				};	
			});
			function resetServiceValue(){
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("patientname").value='';
				document.getElementById("mobile").value='';
				document.getElementById("age").value='';
				document.getElementById("gender").value='';
			}
			function resetServiceValueForTemporary(){
				if(document.getElementById("tempPatientId").value)
				document.getElementById("tempPatientId").value='';
				document.getElementById("tempPatientId").readOnly=false;
				document.getElementById("tempName").value='';
				document.getElementById("dateOfBirth").value='';
				document.getElementById("ageYear").value='';
				document.getElementById("ageMonth").value='';
				document.getElementById("ageDays").value='';
				document.getElementById("tempGender").value='';
				document.getElementById("tempMobileNo").value='';
				document.getElementById("tempContactNo").value='';
			}
			 // added by Anil kumar
			function reasonForCanc(scheduleId){
				$('#mobile').removeClass("validate[required]"); 
				//$('#tempMobileNo').removeClass("required,custom[integer],maxSize[10],minSize[10]"); 
				//$('#tempName').removeClass("required,custom[onlyLetterSp],maxSize[40"); 
				//$('#tempGender').removeClass("validate[required]"); 
				$('#dialog-form').empty();
				var hElement = document.createElement("h3");
					hElement.innerHTML ="Reason For Cancellation";
				var divTag1 = document.createElement("div");
					divTag1.className = 'formContainer';
				var ccLabel = document.createElement("div");
					ccLabel.className = 'label';
					ccLabel.setAttribute("style","margin-top:30px");
					ccLabel.innerHTML = "Reason";
				var divTag2 = document.createElement("div");
					divTag2.className = 'formContainer';
				var ccElement = document.createElement("input");
					ccElement.setAttribute("type", "text");
					ccElement.setAttribute("name", "reason");
					ccElement.setAttribute("id", "reason");
					ccElement.setAttribute("class", "validate[required,custom[onlyLetterSp]]");
				var ccHidElement = document.createElement("input");
					ccHidElement.setAttribute("type", "hidden");
					ccHidElement.setAttribute("name", "schdID");
					ccHidElement.setAttribute("id", "schdID");
					ccHidElement.setAttribute("value", scheduleId);	
					var formEl = document.createElement("form");
					formEl.setAttribute("name","dialForm");
					formEl.setAttribute("id","dialForm");
				ccLabel.appendChild(ccElement);
				ccLabel.appendChild(ccHidElement);
				divTag1.appendChild(ccLabel);
				formEl.appendChild(divTag1);
				//formEl.appendChild(divTag2);
				$('#dialog-form').append(formEl);
				$("#dialForm").validationEngine();
				//$("select[name='ccName'] option[value='"+empId+"']").attr("disabled", true);
				$( "#dialog-form" ).dialog( "open" );
			}
	function reasonForBulkCanc() {
    var flag = true;
    if (!document.getElementById("checkAll").checked) {
        alert("Please check Cancel All");
        flag = false;
    }else{
		$('#mobile').removeClass('validate[required,custom[integer],minSize[10]]'); 
		$('#tempGender').removeClass('validate[required]');
		$('#tempName').removeClass('validate[required,custom[onlyLetterSp],maxSize[40]]');
		$('#dateOfBirth').removeClass('validate[required,custom[custdate],past[now]] text-input datepicker'); 
		$('#tempMobileNo').removeClass('validate[required,custom[integer],maxSize[10],minSize[10]]');
		
	}
    var table = document.getElementById("tblslots");
    var tbody = table.tBodies[0];
    var rows = tbody.rows;
    var cancellationIds = []; 
    for (let i = 0; i < rows.length; i++) {
        var row = rows[i];
        if (row.offsetParent !== null) { // Check if the row is visible
            var scheduleStatusElement = row.querySelector("[id^='scheduleStatus']");
            var checkboxElement = row.querySelector("[id^='cb']");
            var scheduleIdElement = row.querySelector("[id^='scheduleId']");
            
            if (scheduleStatusElement 
                && (scheduleStatusElement.textContent === "Booked" || scheduleStatusElement.textContent === "Re-Scheduled") 
                && checkboxElement && checkboxElement.checked 
                && scheduleIdElement) {
                cancellationIds.push(scheduleIdElement.textContent);
            }
        }
    }
    if (flag && cancellationIds.length === 0) {
        alert("At least one Booked/Re-Scheduled slot should be there to cancel");
    }
    if (flag && cancellationIds.length >= 1) {
        $('#dialog-form').empty();
        var hElement = document.createElement("h3");
        hElement.innerHTML = "Reason For Bulk Cancellation";
        var divTag1 = document.createElement("div");
        divTag1.className = 'formContainer';
        var ccLabel = document.createElement("div");
        ccLabel.className = 'label';
        ccLabel.setAttribute("style", "margin-top:30px");
        ccLabel.innerHTML = "Reason";
        var divTag2 = document.createElement("div");
        divTag2.className = 'formContainer';
        var ccElement = document.createElement("input");
        ccElement.setAttribute("type", "text");
        ccElement.setAttribute("name", "reason1");
        ccElement.setAttribute("id", "reason1");
        ccElement.setAttribute("class", "validate[require]");
        var formEl = document.createElement("form");
        formEl.setAttribute("name", "dialForm1");
        formEl.setAttribute("id", "dialForm");
        ccLabel.appendChild(ccElement);
        divTag1.appendChild(ccLabel);
        formEl.appendChild(divTag1);
        $('#dialog-form').append(formEl);
        $("#dialForm").validationEngine();
        $("#dialog-form").dialog("open");
        $(function() {
            $("#dialog-form").dialog({
                autoOpen: false,
                height: 180,
                width: 375,
                modal: true,
                buttons: {
                    "Cancel Appointment": function() {
                        var flag1 = $("#dialForm").validationEngine('validate');                                
                        if (flag1) {
                            document.getElementById("reasonForCancellation").value = document.getElementById("reason1").value;
                            document.getElementById("bulckcancellids").value = cancellationIds.toString();
                            if (document.getElementById("reasonForCancellation").value == "") {
                                alert('Please Enter Reason For Cancellation');
                            } else {
                            	$('#mobile').removeClass("validate[required]");
                                setForCancel('cancelBulkSlots');
									jQuery.blockUI({ 
					                  theme:     true, 
					                  title:    'Schedule', 
					                  message:  'Schedule is Cancelled', 
					                  timeout:   5000 
					                });
                                $(this).dialog("close");
                            }
                        }
                    }
                },
                close: function() {
                    
                }
            });
        });
    }
}
$(function() {
				$( "#dialog-form" ).dialog({
					autoOpen: false,
					height: 180,
					width: 375,
					modal: true,
					buttons: {
						Cancel: function() {
							$( this ).dialog( "close" );
						},
						"OK": function() {
							var flag = $("#dialForm").validationEngine('validate');								
							if(flag){
								document.getElementById("reasonForCancellation").value=document.getElementById("reason").value;
								document.getElementById("cancellationId").value=document.getElementById("schdID").value;
								if(document.getElementById("reasonForCancellation").value==""){
									alert('Please Enter Reason For Cancellation');
								}else{
									$('#mobile').removeClass("validate[required]"); 
									setForCancel('cancelSlot');
					                  jQuery.blockUI({ 
					                  theme:     true, 
					                  title:    'Schedule', 
					                  message:  'Schedule is Cancelled', 
					                  timeout:   3000 
					                });
									$( this ).dialog( "close" );
								}
							}	
						}
					},
					close: function() {
					}
				});
			});
			
function test(time1, time2, datenew, empCode, id) {
   /*  // Parse the datenew parameter into a Date object
    var partsDate = datenew.split('/');
    var day = parseInt(partsDate[0], 10);
    var month = parseInt(partsDate[1], 10) - 1; // Months are zero-indexed in JavaScript Date
    var year = parseInt(partsDate[2], 10);
    
    var currentDate = new Date(); // Current date

    var parts1 = time1.split(/[:\s]/);
    var parts2 = time2.split(/[:\s]/);

    var hour1 = parseInt(parts1[0]);
    var minute1 = parseInt(parts1[1]);
    var period1 = parts1[2].toUpperCase();

    var hour2 = parseInt(parts2[0]);
    var minute2 = parseInt(parts2[1]);
    var period2 = parts2[2].toUpperCase();

    if (period1 === "PM" && hour1 !== 12) hour1 += 12;
    if (period1 === "AM" && hour1 === 12) hour1 = 0;

    if (period2 === "PM" && hour2 !== 12) hour2 += 12;
    if (period2 === "AM" && hour2 === 12) hour2 = 0;

    // Check if datenew is today's date
    if (year !== currentDate.getFullYear() || month !== currentDate.getMonth() || day !== currentDate.getDate()) {
        alert('You are not allowed to do this transaction for future dates.');
        document.getElementById(id).checked = false;
        return false;
    }

    var currentHour = currentDate.getHours();
    var currentMinute = currentDate.getMinutes();

    var currentTime = new Date(currentDate.getFullYear(), currentDate.getMonth(), currentDate.getDate(), currentHour, currentMinute);
    var time1Date = new Date(currentDate.getFullYear(), currentDate.getMonth(), currentDate.getDate(), hour1, minute1);
    var time2Date = new Date(currentDate.getFullYear(), currentDate.getMonth(), currentDate.getDate(), hour2, minute2);

    // Compare against currentTime (based on currentDate) instead of now
    if (time2Date <= currentTime) {
        alert('You are not allowed to do this transaction as the time exceeds the current time.');
        document.getElementById(id).checked = false;
        return false;
    }

    console.log('Time is valid. Continue processing...');
    return true;  */
}


				function cleared(){
					document.getElementById("reschedule").disabled = false;
				}
		// check all booked slotes 
	function checkAllBookedSlots(value) {
    console.log("Total size passed: " + value); // For debugging
   var table = document.getElementById("tblslots");
    var tbody = table.tBodies[0];
    var rows = tbody.rows; 
    var rowCount = rows.length;
	for (var i = 0; i < rowCount; i++) {
        var row = rows[i];
	if (row.offsetParent !== null) { 
            var statusCell = row.querySelector("[id^='scheduleStatus']");
            var checkBox = row.querySelector("[id^='cb']");
            if (statusCell) {
                var statusText = statusCell.textContent.trim();
                if (statusText === "Booked" || statusText === "Re-Scheduled" || statusText === "Scheduled") {
                    console.log("Row ID: " + row.id + ", Status: " + statusText);
                    if (checkBox) {
						if(!row.querySelector("[id^='cb']").disabled){
							checkBox.checked = !checkBox.checked; // Toggle the checkbox state
						}         
                    }
                }
            }
        }
    }
}

				
		</script>
	</head>
	<body>
		<div id="content" height="100%" >            
			<div id="wrapper" style="overflow:scroll">
				<div style="" id="titletxt">
					<h3>Scheduling</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="bookschedul.do" method="post" >
					<input type="hidden" name="reasonForCancellation" id="reasonForCancellation" value=""/>
					<input type="hidden" name="cancellationId" id="cancellationId" value=""/>
					<input type="hidden" name="bulckcancellids" id="bulckcancellids" value=""/>

					<table width="100%">
                      
						<tbody>
							<tr >
								<td width=23% align=right>Resource Type</td>
								<td width="20%" ><input type="text" id="resourcety" readonly name="resourcety" value="<%=form1.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpDesc()%>"  /></td>
								<td width=23% align=right>Resource Name</td>
								<td width="20%" ><input type="text" id="resourcena" readonly name="resourcena" value="<%=util.getDoctorFullName(form1.getRosterHeaderTbl().getEmpDetailsTbl())%>"  /></td>
							</tr>
							<input type="hidden" id="resorceid" name="resorceid" value="<%=form1.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId()%>"  /></td>
							<input type="hidden" id="resorceCode" name="resorceCode" value="<%=form1.getRosterHeaderTbl().getEmpDetailsTbl().getEmpCode()%>"  /></td>
							
						<%	if(form1.getRosterHeaderTbl()!=null && form1.getRosterHeaderTbl().getMasterActivityAreaTbl()!=null){	%>
								<input type="hidden" id="actiid" name="actiid" value="<%=form1.getRosterHeaderTbl().getMasterActivityAreaTbl().getActivityAreaId()%>"  />
						<%	}else{	%>
								<input type="hidden" id="actiid" name="actiid" value=""  />
						<%	}	%>
							</td>
							<tr >
								<td width=23% align=right>Department</td>
								<td width="20%" >
								<%	if(form1.getRosterHeaderTbl()!=null && form1.getRosterHeaderTbl().getEmpDetailsTbl()!=null && form1.getRosterHeaderTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId()!=null ){	%>
										<input type="text" id="deptDesc" readonly name="deptDesc" value="<%=form1.getRosterHeaderTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDepartmentDesc()%>"  />
										<input type="hidden" id="dept" name="dept" readonly  value="<%=form1.getRosterHeaderTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId()%>"  />
								<%	}else{	%>
										<input type="text" id="deptDesc" readonly name="deptDesc" value=""  />
										<input type="hidden" id="dept" name="dept" readonly  value=""  />
								<%	}	%>
								</td>
								<td width=23% align=right>Activity Area</td>
								<td width="20%" >
									<%	if(form1.getRosterHeaderTbl()!=null && form1.getRosterHeaderTbl().getMasterActivityAreaTbl()!=null){	%>
											<input type="text" id="actarea" name="actarea" readonly value="<%=form1.getRosterHeaderTbl().getMasterActivityAreaTbl().getActivityAreaDesc()%>"  />
									<%	}else{	%>
											<input type="text" id="actarea" name="actarea" readonly value=""  />
									<%	}	%>
								</td>
							</tr>
							<tr id="reasonRow">
								<td align="right">Reason for Booking</td>
								<td>
									<select id="bookReason" name="bookReason" class="input_field_mdropdown">
										<option value="">Select</option>
							<% 			try{
											Hashtable ht		= 	util.getReasonForBookingSlotsList();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											Integer id			=	0;
											String desc			=	"";
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(id).toString();  %>
													<option value="<%=id%>" > <%=desc%></option>
								<%				} 
											}
										} catch (Exception e) {
											e.printStackTrace();
										}	%>
									</select>
								</td>
								<td align="right" class="pmd">Reason for Re-scheduling</td>
								<td >
									<select id="reSchReason" name="reSchReason" class="input_field_mdropdown">
										<option value="">Select</option>
							<% 			try{
											Hashtable ht		= 	util.getReasonForReschedulingSlotList();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											Integer id			=	0;
											String desc			=	"";
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(id).toString();  %>
													<option value="<%=id%>" > <%=desc%></option>
								<%				} 
											}
										} catch (Exception e) {
											e.printStackTrace();
										}	%>
									</select>
								</td>
							</tr>
							<tr >
								<td width=23% align=right>Visit Type</td>
								<td width="20%" >
									<select id="visitId" name="visitId" class="input_field_mdropdown" >
										<option value="">Select</option>
					<% 					try {
											Hashtable ht		= 	util.getVisitTypeList();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											int id				=	0; 
											String desc			=	"";
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(id).toString();	%>
													<option value="<%=id%>"> <%=desc%></option>					 
					<%							}
											}
										} catch(Exception ex) {
											ex.printStackTrace();
										} 	%>
									</select>
								</td>
							</tr>
						</tbody>
					</table>
					<table class="css" width="70%" align="center" border="1" cellpadding="1" cellspacing="1" >
						<script>
							function openPreviousEncounters(){
								if(document.getElementById("patientId").value!=""){
									//var url	=	
									MM_openBrWindow('previousEncounterSFS.jsp?patID='+document.getElementById("patientId").value,'123','scrollbars=yes,width=500,height=650');
								}else{
									jQuery.blockUI( {
										theme:     true,
										title:    'Schedule and Appointment',
										message:  "Please Enter Patient ID First",
										timeout:   2000
									});
								}
								
							}
							
							function showRescheduleDate(){
								var rescheduleFlag = true;
									if(document.getElementById("patientRegistration1").checked){
										var p=document.getElementById("patientId").value;
										var m=document.getElementById("mobile").value;
										if(p=="null" || p=="") {
											rescheduleFlag = false;
											alert("Plz Enter Patient ID");
											document.getElementById("patientId").focus();
											document.getElementById("reschCheckbox").checked=false;
											return false;
										}
											geTodayAppointment(p);
									}
									if(document.getElementById("reschCheckbox").checked){
										
										document.getElementById("reschDate").style.display					=	"table-row";
										document.getElementById("rescheduleSpeicalityID").style.display		=	"table-row";
										document.getElementById("rescheduleSpeicalityDocID").style.display	=	"table-row";
										document.getElementById("reschDate").focus();
										
									}else{
										document.getElementById("fromHour").style.display					=	"none";
										document.getElementById("reschDate").style.display					=	"none";
										document.getElementById("rescheduleSpeicalityID").style.display		=	"none";
										document.getElementById("rescheduleSpeicalityDocID").style.display	=	"none";
										document.getElementById("reschDate").value			=	"";
									}
									
							}
							
							function showTempRescheduleDate(){
								if(document.getElementById("patientRegistration2").checked){
										var tn=document.getElementById("tempPatientId").value;
										if(tn ==	"") {
											rescheduleFlag = false;
											alert("Plz Enter TemporaryID");
											document.getElementById("tempPatientId").focus();
											document.getElementById("reschTempCheckbox").checked=false;
											return false;
										}
										geTodayAppointment(tn);
									}
								if(document.getElementById("reschTempCheckbox").checked){
									document.getElementById("reschTempDate").style.display				=	"table-row";
									document.getElementById("rescheduleSpeicalityID").style.display		=	"table-row";
									document.getElementById("rescheduleSpeicalityDocID").style.display	=	"table-row";
									document.getElementById("reschTempDate").focus();
								}else{
									document.getElementById("reschTempDate").style.display				=	"none";
									document.getElementById("rescheduleSpeicalityID").style.display		=	"none";
									document.getElementById("rescheduleSpeicalityDocID").style.display	=	"none";
									document.getElementById("reschTempDate").value			=	"";
								}
							}
							function geTodayAppointment(patId){
								var doctorId	=  document.getElementById("resourcena").value;
								var patId;		
								/*if(document.getElementById("patientId").value!=null){
									patId =  document.getElementById("patientId").value;
								}else if(document.getElementById("tempPatientId").value!=null ){
									patId = document.getElementById("tempPatientId").value;
								}*/
								var prevDate	=	document.getElementById("slotDate").value;
								//var tempPatId    = document.getElementById("tempPatientId").value;
								$.ajax({
										type: "POST",
										url: "clinicalRecordAjaxAction.do?dispatch=getSchedulingDetails&doctorIdRTr="+doctorId+"&rosDate="+prevDate+"&patId="+patId,
										dataType:"json", 
										success: function(data){ 
											if(data.Messages.length){  
												$.each(data.Messages, function(i,data){
												
												});
											}else{
										document.getElementById("reschDate").style.display					=	"none";
										if(document.getElementById("reschDate").style.display=="table-row"){
										}else{
											document.getElementById("ui-datepicker-div").style.display	=	"none";
											document.getElementById("reschCheckbox").checked	=	false;
											
										}
										document.getElementById("reschDate").disabled = false;
										document.getElementById("reschCheckbox").disabled = false;	
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Appointment Re-Scheduling', 
													message:  'No slots Booked for this patient', 
													timeout:   1000 
												});		
											}
										}
									});
								
							}
							function geTodayAppointments(patId){
								var doctorId	=  document.getElementById("resourcena").value;
								var patId;	
								var prevDate	=	document.getElementById("slotDate").value;
								//var tempPatId    = document.getElementById("tempPatientId").value;
								$.ajax({
										type: "POST",
										url: "clinicalRecordAjaxAction.do?dispatch=getSchedulingDetails&doctorIdRTr="+doctorId+"&rosDate="+prevDate+"&patId="+patId,
										dataType:"json",
										success: function(data){
											if(data.Messages.length){
												$.each(data.Messages, function(i,data){
												
												});
											}else{
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Appointment Re-Scheduling', 
													message:  'No slots Booked for this patient', 
													timeout:   2000 
												});	
												document.getElementById("reschedule").disabled = true;												
												return false;
											}
										}
									});
								
							}
							function CheckValid(){
								var rescheduleFlag = true;
									if(document.getElementById("patientRegistration1").checked){
										var p=document.getElementById("patientId").value;
										var m=document.getElementById("mobile").value;
										if(p=="null" || p=="") {
											rescheduleFlag = false;
											document.getElementById("patientId").focus();
											document.getElementById("reschCheckbox").checked=false;
											return false;
										}
											geTodayAppointments(p);
									}
									if(document.getElementById("reschCheckbox").checked){
										document.getElementById("reschDate").style.display					=	"table-row";
										document.getElementById("rescheduleSpeicalityID").style.display		=	"table-row";
										document.getElementById("rescheduleSpeicalityDocID").style.display	=	"table-row";
										document.getElementById("reschDate").focus();
									}else{
										document.getElementById("reschDate").style.display					=	"none";
										document.getElementById("rescheduleSpeicalityID").style.display		=	"none";
										document.getElementById("rescheduleSpeicalityDocID").style.display	=	"none";
										document.getElementById("reschDate").value			=	"";
									}
									
							}
								 function validateReschedule() {
								if (document.getElementById("patientRegistration1").checked) {
									var patientId = document.getElementById("patientId").value.trim();
									if (patientId === "" || patientId === "null") {
										alert("Please Enter Patient ID");
										document.getElementById("patientId").focus();
										return false;
									}
								}

								if (document.getElementById("patientRegistration2").checked) {
									var tempPatientId = document.getElementById("tempPatientId").value.trim();
									if (tempPatientId === "") {
										alert("Please Enter Temporary ID");
										document.getElementById("tempPatientId").focus();
										return false;
									}
								}
								var listSize = parseInt(document.getElementById("kvalue").value);
								var selectedCount = 0;

								for (var i = 0; i < listSize; i++) {
									var checkBox = document.getElementById("cb" + i);
									if (checkBox && checkBox.checked) {
										selectedCount++;
									}
								}

								if (selectedCount === 0) {
									alert("At least one slot should be selected");
									return false;
								}

								if (selectedCount > 1) {
									alert("Multiple slots should not be selected");
									return false;
								}

								var rescheduleReason = document.getElementById("reSchReason").value.trim();
								if (rescheduleReason === "") {
									$('.pmd').append("<span class='mandatory'>*</span>");
									jQuery.blockUI({ 
										theme: true, 
										title: 'Schedule and Appointment', 
										message: 'Please Enter Reason For Rescheduling', 
										timeout: 2000 
									});
									$("#reSchReason").focus();
									return false;
								}
								var isFormValid = $("#saveForm").validationEngine('validate');
								if (isFormValid) {
									document.saveForm.reschedule.disabled = false;
								}

								return isFormValid;
							}
								$(function(){
								$('#reschTempDate').datepicker({
									minDate: new Date,
									dateFormat: 'dd/mm/yy',
									changeMonth: true,
									changeYear: true,
									yearRange: "-0:+100",
									onSelect: function(dateText, inst) {
										getBooKAppointmentForTemp($(this).val());
									}
								});
							});
									
							$(function(){
								$('#reschDate').datepicker({
									minDate: new Date,
									dateFormat: 'dd/mm/yy',
									changeMonth: true,
									changeYear: true,
									yearRange: "-0:+100",
									onSelect: function(dateText, inst) {
										getBooKAppointment($(this).val());
									}
								});
							});
							
							function MM_openBrWindowBook(theURL,winName,features) { 				
								window.open(theURL,winName,features);				 	
							}
							
							function getBooKAppointment(rosDate) { 
							
								var doctorIdRTr	=	document.getElementById("reSchedulDoctorId").value;
								var patId		=	document.getElementById("patientId").value;
								var prevDate	=	document.getElementById("slotDate").value;
								var slotFrmTime	=	document.getElementById("slotFmTime").value;
								var slotToTime	=	document.getElementById("slotToTime").value;
								document.getElementById("rescheduleDate").value = rosDate;
								document.getElementById("fromHour").style.display =	"table-row";
								var frmhour = document.getElementById("fromHour");
								frmhour.innerHTML='<option value="">Select</option>';
								
								if(prevDate==""){
									prevDate	=	document.getElementById("slotDate").value;
								}
							
								if(doctorIdRTr!=""){
								if(prevDate!="null" || prevDate!="") {
									$.ajax({
												type: "POST",
												url: "clinicalRecordAjaxAction.do?dispatch=getRosteredDoctorTimeSlots&fromDate="+rosDate+"&toDate="+rosDate+"&empId="+doctorIdRTr,
												dataType:"json", 
												success: function(data){ 
													if(data.Messages.length){  
														$.each(data.Messages, function(i,data){
														  var  fromTime = document.getElementById('fromHour');
														  var csv = data.scheDetailID;
														  var schedData=csv.split(',');
														  schedData.forEach(function(value){
															  const option = document.createElement('option');
															  option.text = value.trim();
															  option.value = value.trim();
															  fromTime.add(option);
														  });
														});
													}else{
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Book Schedule', 
															message:  'Roster is Not Created For This Employee', 
															timeout:   3000 
														});		
													}
												}
											});
								}
								}else{
									jQuery.blockUI( { 
											theme:     true, 
											title:    'Book Schedule', 
											message:  'Please Select Rescheduling Doctor', 
											timeout:   2000 
										});
										return false;
								}
							}
							function getBooKAppointmentWithSlots(time){
								var doctorIdRTr	=	document.getElementById("reSchedulDoctorId").value;
								var prevDate	=	document.getElementById("slotDate").value;
								var patId		=	document.getElementById("patientId").value;
								var rosDate   = document.getElementById("rescheduleDate").value;
								var bookSche   = document.getElementById("bookScheduleVar").value;
								var slotTime = time.split("-");
								var slotFrmTime	=	slotTime[0];
								var slotToTime	=	slotTime[1];
								if(patId!=""){
									if(doctorIdRTr!=""){
										if(rosDate!=""){
											jQuery.blockUI({ css: { border: 'none', 
												padding: '10px', 
												backgroundColor: '#000', 
												'-webkit-border-radius': '10px', 
												'-moz-border-radius': '10px', 
												opacity: .5, 
												color: '#fff'
											} });
											$.ajax({
												type: "POST",
												url: "clinicalRecordAjaxAction.do?dispatch=getRoasterDetailsOfDoctor&doctorIdRTr="+doctorIdRTr+"&rosDate="+rosDate+"&slotFromTime="+slotFrmTime+"&slotToTime="+slotToTime,
												dataType:"json",
												success: function(data){
													if(data.Messages.length){
														$.each(data.Messages, function(i,data){
															//alert(""+bookSche);
															if(bookSche!=null && bookSche!=""){
																window.parent.close();
															}
															MM_openBrWindowBook('showcalend.do?dispatch=displayDate&rosName='+data.rosDetailID+'&patId='+patId+'&previousDate='+prevDate+'&slotDate='+rosDate+'&slotFrmTime1='+slotFrmTime+'&slotToTime1='+slotToTime,'124','width=1100,height=600,scrollbars=1,toolbar=no,location=no');
														});
													}else{
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Book Schedule', 
															message:  'Roster Not Created', 
															timeout:   2000 
														});		
													}
												}
											});
											jQuery.unblockUI();
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Book Schedule', 
												message:  'Please Select Date', 
												timeout:   2000 
											});
											return false;
										}
									}else{
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Book Schedule', 
											message:  'Please Select Rescheduling Doctor', 
											timeout:   2000 
										});
										return false;
									}
								}else{
									jQuery.blockUI( { 
										theme:     true, 
										title:    'Book Schedule', 
										message:  'Please Enter Patient ID', 
										timeout:   2000 
									});
									document.getElementById("reschDate").value = "";
									return false;
								}
							}
							function getBooKAppointmentForTemp(rosDate) { 
								var doctorIdRTr	=	document.getElementById("reSchedulDoctorId").value;
								var patId		=	document.getElementById("tempPatientId").value;
								var prevDate	=	document.getElementById("slotDate").value;
								if(prevDate==""){
									prevDate	=	document.getElementById("slotDate").value;
								}
								document.getElementById("rescheduleDate").value = rosDate;
								document.getElementById("fromHourTemp").style.display =	"table-row";
								if(prevDate!="null" || prevDate!="") {
									$.ajax({
												type: "POST",
												url: "clinicalRecordAjaxAction.do?dispatch=getRosteredDoctorTimeSlots&fromDate="+rosDate+"&toDate="+rosDate+"&empId="+doctorIdRTr,
												dataType:"json", 
												success: function(data){ 
													if(data.Messages.length){  
														$.each(data.Messages, function(i,data){
														  var  fromTime = document.getElementById('fromHourTemp');
														  var csv = data.scheDetailID;
														  var schedData=csv.split(',');
														  schedData.forEach(function(value){
															  const option = document.createElement('option');
															  option.text = value.trim();
															  option.value = value.trim();
															  fromTime.add(option);
														  });
														});
													}else{
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Book Schedule ', 
															message:  'Roster Not Created', 
															timeout:   1000 
														});		
													}
												}
											});
								}
								/*if(patId!=""){
									if(doctorIdRTr !="" && rosDate!=""){
										  jQuery.blockUI({ css: { border: 'none', 
											padding: '10px', 
											backgroundColor: '#000', 
											'-webkit-border-radius': '10px', 
											'-moz-border-radius': '10px', 
											opacity: .5, 
											color: '#fff'
										} });
										$.ajax({
											type: "POST",
											url: "clinicalRecordAjaxAction.do?dispatch=getRoasterDetailsOfDoctor&doctorIdRTr="+doctorIdRTr+"&rosDate="+rosDate,
											dataType:"json",
											success: function(data){
												if(data.Messages.length){
													$.each(data.Messages, function(i,data){
														MM_openBrWindowBook('showcalend.do?dispatch=displayDate&rosName='+data.rosDetailID+'&patId='+patId+'&previousDate='+prevDate+'&slotDate='+rosDate,'124','width=1100,height=600,scrollbars=1,toolbar=no,location=no');
													});
												}else{
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Episode', 
														message:  'Roster Not Created', 
														timeout:   2000 
													});		
												}
											}
										});
										jQuery.unblockUI();
									}else{
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Cinical Note', 
											message:  'Please Select Date', 
											timeout:   2000 
										});
										return false;
									}
								}else{
									jQuery.blockUI( { 
										theme:     true, 
										title:    'Cinical Note', 
										message:  'Please Enter Patient ID', 
										timeout:   2000 
									});
									document.getElementById("reschTempDate").value = "";
									return false;
								}*/
							}
							function getBooKAppointmentWithSlotsForTemp(time){
								var prevDate	=	document.getElementById("slotDate").value;
								var doctorIdRTr	=	document.getElementById("reSchedulDoctorId").value;
								var patId		=	document.getElementById("tempPatientId").value;
								var rosDate   = document.getElementById("rescheduleDate").value;
								var bookSche   = document.getElementById("bookScheduleVar").value;
								//alert("**"+bookSche);
								var slotTime = time.split("-");
								var slotFrmTime	=	slotTime[0];
								var slotToTime	=	slotTime[1];
								if(patId!=""){
									if(doctorIdRTr!=""){
										if(rosDate!=""){
											jQuery.blockUI({ css: { border: 'none', 
												padding: '10px', 
												backgroundColor: '#000', 
												'-webkit-border-radius': '10px', 
												'-moz-border-radius': '10px', 
												opacity: .5, 
												color: '#fff'
											} });
											$.ajax({
												type: "POST",
												url: "clinicalRecordAjaxAction.do?dispatch=getRoasterDetailsOfDoctor&doctorIdRTr="+doctorIdRTr+"&rosDate="+rosDate+"&slotFromTime="+slotFrmTime+"&slotToTime="+slotToTime,
												dataType:"json",
												success: function(data){
													if(data.Messages.length){
														$.each(data.Messages, function(i,data){
															if(bookSche!=null && bookSche!=""){
																window.parent.close();
															}
															MM_openBrWindowBook('showcalend.do?dispatch=displayDate&rosName='+data.rosDetailID+'&patId='+patId+'&previousDate='+prevDate+'&slotDate='+rosDate+'&slotFrmTime1='+slotFrmTime+'&slotToTime1='+slotToTime,'124','width=1100,height=600,scrollbars=1,toolbar=no,location=no');
														});
													}else{
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Episode', 
															message:  'Roster Not Created', 
															timeout:   2000 
														});		
													}
												}
											});
											jQuery.unblockUI();
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Cinical Note', 
												message:  'Please Select Date', 
												timeout:   2000 
											});
											return false;
										}
									}else{
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Cinical Note', 
											message:  'Please Select Rescheduling Doctor', 
											timeout:   2000 
										});
										return false;
									}
								}else{
									jQuery.blockUI( { 
										theme:     true, 
										title:    'Cinical Note', 
										message:  'Please Enter Patient ID', 
										timeout:   2000 
									});
									document.getElementById("reschDate").value = "";
									return false;
								}
							}
							
		//getRoasteringDoctorListByDept
	function getRoasteringDoctorListByDept(deptID,doctorfield){ 
		
		var deptID 		=	deptID;
		fieldName 		=	doctorfield;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null){
				alert ("Your browser does not support AJAX!");
				return;
		}else{
			var url        =   "ajaxAction.do?dispatch=getRoasteringDoctorListByDept&deptID="+deptID;
			xmlHttp.onreadystatechange=stateChanged;
				xmlHttp.open("GET",url,true);
				xmlHttp.send(null);
				jQuery.blockUI({ css: { 
			border: 'none', 
			padding: '10px', 
			backgroundColor: '#000', 
			'-webkit-border-radius': '10px', 
			'-moz-border-radius': '10px', 
			opacity: .5, 
			color: '#fff'
			} });
		
			if(document.getElementById("patientRegistration2").checked){
			 document.getElementById("reschTempDate").value			=	"";
			}
			if(document.getElementById("patientRegistration1").checked){
				document.getElementById("reschDate").value			=	"";
				var frmhour = document.getElementById("fromHour");
				frmhour.innerHTML='<option value="">Select</option>';
				document.getElementById("fromHour").style.display =	"none";
			}
		}
	}
						</script>
						<table width="100%" align="center">
							<tr class="tblFooters">
								<td width="11%"></td>
								<td align="right" colspan="2">
									<input type="submit" value="Book" id="book" style=" background-color: #E8ADAA;" class="addPointerEvents" onClick="set('bookGeneralScheduling');return validateFetch();"/> 
									<input type="submit" value="Re-Schedule" style=" background-color: #E6A9E5;" id="reschedule" name ="reschedule" class="addPointerEvents" onClick="set('bookGeneralREScheduling'); CheckValid(); return validateReschedule();"/> 
									<input type="button" value="Bulk Cancel" id="bulkCancel" name="bulkCancel" style=" background-color: #ADD8E6;" onClick="reasonForBulkCanc();"/> 
									<input type="hidden" name="oldDate" id="oldDate" value=""/>
									<input type="hidden" name="dispatch" id="dispatch"/>
									<input type="hidden" name="hstatus" id="hstatus"/>
								</td>	
							</tr>
							<tr>
								<td align="left">Schedule Date</td>
								<td align="left">
								<% 	String dt = ""; String slotFromTime=""; String slotToTime="";
									if(request.getAttribute("sloDate123")!=null) {
										dt = (String)request.getAttribute("sloDate123");
									}	String rosNameGo = "";
									if(request.getAttribute("rosName")!=null) {
										rosNameGo = (String)request.getAttribute("rosName");
									}if(request.getAttribute("bookScheduled")!=null) {
										bookSchedule = (String)request.getAttribute("bookScheduled");
									}if(request.getAttribute("slotFromTime")!=null) {
										slotFromTime = (String)request.getAttribute("slotFromTime");
									}if(request.getAttribute("slotToTime")!=null) {
										slotToTime = (String)request.getAttribute("slotToTime");
 									}	%>
										<input type="text" id="slotDate" name="slotDate" value="<%=dt%>" readonly="readonly">
										<input type="hidden" id="rosNameGovi" name="rosNameGovi" value="<%=rosNameGo%>" readonly="readonly">
								        <input type="hidden" id="slotFmTime" name="slotFmTime" value="<%=slotFromTime%>" >
										<input type="hidden" id="slotToTime" name="slotToTime" value="<%=slotToTime%>" >
										<input type="hidden" id="bookScheduleVar" name="bookScheduleVar" value="<%=bookSchedule%>" >
								</td>
								<td align="right" id='rescheduleSpeicalityID' style='display:none;'>Rescheduling Speciality
									<select id="reSchedulDeptId" name="reSchedulDeptId" class="input_field_medium" onChange="getRoasteringDoctorListByDept(this.value,'reSchedulDoctorId')">
										<option value="">Select</option>
									<% 	try {
											Hashtable ht		= 	util.getDepartmentListByCondition();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											int id				=	0; 
											String desc			=	"";
											Integer deptId		=	0;
											if(form1.getRosterHeaderTbl()!=null && form1.getRosterHeaderTbl().getEmpDetailsTbl()!=null && form1.getRosterHeaderTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId()!= null) {
												deptId	=	form1.getRosterHeaderTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId(); 
											}
											if(listOfIds != null) {
												for(int k=0;k<listOfIds.size();k++) {
													id 			= 	Integer.parseInt(listOfIds.get(k).toString());
													desc 		= 	ht.get(id).toString();	
													if(id == deptId) {%> 
														<option value="<%=id%>" selected> <%=desc%></option>	
												<%	}else{	%>
														<option value="<%=id%>"> <%=desc%></option>	
												<%	}	
												}
											}
										} catch(Exception ex) {
											ex.printStackTrace();
										} 	%>
									</select>
								</td>
								
							</tr>
							
							<tr id="patTypeRow">
								<td align="left">Patient Registration</td>
								<td align="left">
									<input type="radio" name="patientRegistration"  id="patientRegistration1" value="normal" checked  onclick="normalTemp(this.value)" />Normal
									<input type="radio" name="patientRegistration"  id="patientRegistration2" value="temporary" onclick="normalTemp(this.value)" />Temporary
								</td>
								<td align="right" id='rescheduleSpeicalityDocID' style='display:none;'>Rescheduling Doctor
									<select id="reSchedulDoctorId" name="reSchedulDoctorId" class="input_field_mdropdown" onFocus="getRoasteringDoctorListByDept(document.getElementById('reSchedulDeptId').value,'reSchedulDoctorId')">
										<option value="">Select</option>
									<% 	try {
											Hashtable ht		= 	util.getEmployeeList();
											ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
											int id			=	0; 
											String desc			=	"";
											int doctorId	=	0;
											if(form1.getRosterHeaderTbl().getEmpDetailsTbl()!= null) {
												doctorId	=	form1.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId().intValue(); 
											}
											if(listOfIds != null) {
												for(int j=0;j<listOfIds.size();j++) {
													id 			= 	Integer.parseInt(listOfIds.get(j).toString());
													desc 		= 	ht.get(id).toString();
													if(id == doctorId) { %>
														<option value="<%=id%>" selected><%=desc%></option>
												<%	} else {   			%>
														<option value="<%=id%>"><%=desc%></option>
												<%	}
												}
											}
										} catch(Exception ex) {
											ex.printStackTrace();
										}	%>
									</select>
								</td>
							</tr>
						</table>
							
						<table align="center" width="100%" id="normalRegId">
								<tr  class="hder"><td colspan="4" align="left">Normal Registration</td>	</tr>
								<tr>
									<td align="right">Patient Id <span class="mandatory">*</span></td>
									<td align="left"><input type="text" name="patientId" id="patientId" value="" maxlength="15"><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue(); cleared();"/><input type="button" id="prevEncounter" name="prevEncounter" value="Previous Encounters" onclick="openPreviousEncounters()"/></td>
									<td align="right"> Name</td>
									<td align="left"><input type="text" name="patientname" id="patientname" value="" readonly="readonly"></td>
								</tr>
								<tr>
									<td align="right">	Age</td>
									<td align="left"><input type="text" name="age" id="age" value="" readonly="readonly"></td>
									<td align="right">Gender</td>
									<td align="left"><input type="text" name="gender" id="gender" value="" readonly="readonly"></td>
								</tr>
								<tr>
									<td align="right">Mobile No. <span class="mandatory">*</span></td>
									<td align="left"><input type="text" name="mobile" id="mobile" 
									class="input_field_medium validate[custom[integer],minSize[10]]" onkeyup="this.value = this.value.replace(/[^0-9]/, '')" readOnly></td>
									<td align="right">Re-schedule</td>
									<td align="left">
										<input type="checkbox" name="reschCheckbox" id="reschCheckbox" readonly="readonly" onclick="showRescheduleDate()"/>
										<input type="text" name="reschDate" id="reschDate" readonly="readonly" style="display:none" class=" input_field_medium  validate[optional,custom[custdate]] text-input datepicker"/>
									     &nbsp;&nbsp;&nbsp;<select style="width:23%;display:none" id="fromHour" name="fromHour" class="input_field_color validate[required]" onChange="getBooKAppointmentWithSlots(this.value)">
										  <option value="">Select</option>
										</select>
									</td>
								</tr>
						</table>
							
						<table width="100%" align="center" id="tempRegId" style="display:none;width:100%;">
								<tr  class="hder"><td colspan="4" align="left">Temporary Registration</td>	</tr>
								<tr colspan="4">
									<td align="right">Temporary Patient Id(For Existing Temporary Patient)</td>
									<td align="left"><input type="text" name="tempPatientId" id="tempPatientId" value="" ><input type="button" id="tempPatClear" name="tempPatClear" value="Clear" onclick="resetServiceValueForTemporary()"/></td>
									<td align="right">Reschedule</td>
									<td align="left">
										<input type="checkbox" name="reschTempCheckbox" id="reschTempCheckbox" readonly="readonly" onclick="showTempRescheduleDate()"/>
										<input type="text" name="reschTempDate" id="reschTempDate" readonly="readonly" style="display:none" class=" input_field_medium  validate[optional,custom[custdate]] text-input datepicker"/>
									      &nbsp;&nbsp;&nbsp;<select style="width:32%;display:none" id="fromHourTemp" name="fromHourTemp" class="input_field_color validate[required]" onChange="getBooKAppointmentWithSlotsForTemp(this.value)">
										  <option value="">Select</option>
									</td>
								</tr>
								<tr>
									<td align="right"> Name <span class="mandatory">*</span></td>
									<td align="left"><input type="text" name="tempName" id="tempName"  style="text-transform: capitalize;"class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" maxlength="40"></td>
									<td align="right">Mobile No. <span class="mandatory">*</span></td>
									<td align="left"><input type="text" name="tempMobileNo" id="tempMobileNo"  maxlength="10" class="input_field_medium validate[required,custom[integer],maxSize[10],minSize[10]]" onkeyup="this.value = this.value.replace(/[^0-9]/, ''); if(this.value.length > 0 && this.value[0] === '0') { alert('The first digit cannot be 0.'); this.value = ''; }" ></td>
								</tr>
								<tr>
									<td width="25%" align="right" class="md">Date of Birth <span class="mandatory">*</span></td>
									<input type="hidden" id="estimatedAge" name="estimatedAge" value="" />
									<td width="25%" >
										<input  class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" type="text" id="dateOfBirth" name="dateOfBirth" onBlur="findAgeFromDOB(this.value,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge'); " >  
										[DD/MM/YYYY]
									</td>
									<td width="25%" align="right">Age [ Years - Month - Days] </td>
									<td width="25%" ><input type="text" id="ageYear" name="ageYear"  size="3" maxlength="3" onBlur="var formStatus = $('#ageYear').validationEngine('validate');	if(!formStatus) {findDOBFromAge(this.value,document.saveForm.ageMonth.value,document.saveForm.ageDays.value,'dateOfBirth','ageYear','ageMonth','ageDays','estimatedAge');}  " class="input_field_color validate[custom[onlyNumbers],max[150]]"/> - 
										<input type="text"id="ageMonth" name="ageMonth"  size="2" maxlength="2" onBlur="var formStatus = $('#ageMonth').validationEngine('validate');	if(!formStatus) {findDOBFromAge(document.saveForm.ageYear.value,this.value,document.saveForm.ageDays.value,'dateOfBirth','ageYear','ageMonth','ageDays','estimatedAge');}" class="input_field_color validate[custom[onlyNumbers],max[11]]"/>  - 
										<input type="text" id="ageDays" name="ageDays" size="2" maxlength="2" onBlur="var formStatus = $('#ageDays').validationEngine('validate');	if(!formStatus) {findDOBFromAge(document.saveForm.ageYear.value,document.saveForm.ageMonth.value,this.value,'dateOfBirth','ageYear','ageMonth','ageDays','estimatedAge');}"   class="input_field_color validate[custom[onlyNumbers],max[31]]"/>
									</td>
								</tr>
								<tr>
									<td align="right">Contact No.</td>
						<td align="left">
						<input type="text" name="tempContactNo" id="tempContactNo" maxlength="10" class="input_field_medium validate[custom[integer],maxSize[10],minSize[10]]" 
						onkeyup="this.value = this.value.replace(/[^0-9]/g, ''); if(this.value.length > 0 && this.value[0] === '0') { alert('The first digit cannot be 0.'); this.value = ''; }" >
						</td>			<td align="right">Gender <span class="mandatory">*</span></td>
									<td align="left">
										<select name="tempGender" id="tempGender" class="input_field_mdropdown validate[required]">	
											<option  value="">Select</option>
											<% try{
												Hashtable ht=  (Hashtable)application.getAttribute("genderList");
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												Integer id=0;
												String desc="";
												for(int j=0;j<listOfIds.size();j++){
													id = Integer.parseInt(listOfIds.get(j).toString());
													desc = ht.get(id).toString(); %>
													<option value="<%=id%>" > <%=desc%></option>
										<%      }	
												}catch(Exception ex){ex.printStackTrace();} %>
										</select>
									</td>
								</tr>
						</table>
						<div id="dialog-form" title="Reason For Cancellation">
							
						</div>
						<table class="css" width="100%" align="center" border="0" cellpadding="1" cellspacing="2" id="tblslots" >
							<thead>
								<tr>
								<th id="th1" >Cancel All<input type="checkbox" name='checkAll' id='checkAll' onClick="checkAllBookedSlots(<%= tsize %>);"/> </th>
									<th id="th2">Time</th><th id="th5">Status</th><th id="th5">Patient Id</th><th id="th2">Patient Name</th><th id="th5">Age/Gender</th><th id="th5">Mobile</th><th id="th6">Cancel</th><th id="th6">Scheduled Id</th><th id="th6">Scheduled By</th><th id="th6">Date & Time </th>
								</tr>
							</thead>
							<tbody>
			<%					String status="Available";
								String pat="";
								String patID="";
								String age="";
								String gender="";
								String name="";
								String mobi="";
								String dob="";
								EpisodeDetailsTbl epiTbl =null;
								EpisodeServiceRenderedTbl esTbl =null;
								try{
									if(timeList!=null){
										tsize = timeList.size();
										String govndSCh="";
										String secSchId	=	"";
										HttpSession checkSession1=request.getSession(false);
										ArrayList scheduleList = null;
										int statusCount=0;
										for(int ki=0;ki<tsize-1;ki++){
											status="Available";
											String finalFrom	=	"";
											String finalTo		=	"";
											scheduleList		=	new ArrayList();
											String fromTime="",toTime="";
											String status1="",fTime[],scheduleId="",scheduledBy = "",createdDateByUser="";
											String testFrom	=	"";
											String testTo	=	"";
											if(checkSession1.getAttribute("checkTimeList1")!=null){
												scheduleList=(ArrayList)checkSession1.getAttribute("checkTimeList1");
											}
											Iterator statusList=scheduleList.iterator();
											Iterator statusList1=scheduleList.iterator();
											int tee	=	0;
											int tww=	0;
											while(statusList1.hasNext()){
												ShedulingDetailsTbl timett=(ShedulingDetailsTbl)statusList1.next();
												String fArrfrom[]=timett.getAmpm().split(":");
												String ftrr[] = fArrfrom[1].split(" ");
												int ftampm = Integer.parseInt(ftrr[0]);
												String timeSchd = ftrr[1];
												String fArr[]=timett.getFromTime().split(":");
												int ft = Integer.parseInt(fArr[0]);
												String a=fArr[0]+":"+fArr[1];
												if(ft==0){
													ft=12;
												}
												if(ft>12){
													testFrom = "0"+(ft-12)+":"+fArr[1]+" pm";
												}else if(ft==12 && "AM".equals(timeSchd)){
													testFrom = ""+ft+":"+fArr[1]+" am";
												}else if(ft==12 && "PM".equals(timeSchd)){
													testFrom = ""+ft+":"+fArr[1]+" pm";
												} else{
													testFrom = ""+a+" am";	
												}
												String testFromArr[] = testFrom.split(":");
												int testFormNumber = Integer.parseInt(testFromArr[0]);
												if(testFormNumber >= 10){
													testFrom = testFrom.replaceFirst("^0+(?!$)", "");
												}
												if((timeList.get(ki).toString()).equalsIgnoreCase(testFrom)){
													tee=tee+1;
													if(tee==2){
														finalFrom	=	testFrom;
														secSchId	=	timett.getShedulingId();
													}
												}
												String fArrTo[]=timett.getToampm().split(":");
												String torr[] = fArrTo[1].split(" ");
												int toampm = Integer.parseInt(torr[0]);
												String toTimeSchd = torr[1];
												String tArr[]=timett.getToTime().split(":");
												int tt = Integer.parseInt(tArr[0]);
												String b=tArr[0]+":"+tArr[1];
												if(tt==0){
													tt=12;
												}
												if(tt>12){
													testTo = "0"+(tt-12)+":"+tArr[1]+" pm";
												}else if(tt==12 && "AM".equals(toTimeSchd)){
													testTo = ""+tt+":"+tArr[1]+" am";
												}else if(tt==12 && "PM".equals(toTimeSchd)){
													testTo = ""+tt+":"+tArr[1]+" pm";
												}else{
													testTo = ""+b+" am";
												}
												if((timeList.get(ki+1).toString()).equalsIgnoreCase(testTo)){
													tww=tww+1;
													if(tww==2){
														finalTo	=	testTo;
													}
												}
											}
											while(statusList.hasNext()){
												ShedulingDetailsTbl time	=	(ShedulingDetailsTbl)statusList.next();
												status1		=	time.getShedulingStatus();
												//pat			=	time.getPatientDetailsTbl().getPatientId();
												if(time.getPatientDetailsTbl()!=null && time.getPatientDetailsTbl().getPatientId()!=null){
													if(time.getPatientDetailsTbl().getPatientId()!=null){
														patID		=	time.getPatientDetailsTbl().getPatientId();
													}else{
														patID		=	"";
													}if(time.getPatientDetailsTbl().getFirstName()!=null){
														name		=	time.getPatientDetailsTbl().getFirstName()+" "+ time.getPatientDetailsTbl().getMiddleName()+" "+time.getPatientDetailsTbl().getLastName();
													}else{
														name		=	"";
													}if(time.getPatientDetailsTbl()!=null && time.getPatientDetailsTbl().getMasterGenderTbl()!=null && time.getPatientDetailsTbl().getMasterGenderTbl().getGenderId()!=null){
														gender		=	time.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
													}else{
														gender		=	"";
													}if(time.getPatientDetailsTbl().getMobile()!=null){
														mobi		=	time.getPatientDetailsTbl().getMobile();
													}else{
														mobi		=	"";
													}if(time.getPatientDetailsTbl().getDob()!=null){
														age=util.convertDatetoAge(sdfDate2.format(time.getPatientDetailsTbl().getDob()));
													}else{
														age		=	"";
													}
												}else if(time.getTemporaryPatientTbl()!=null && time.getTemporaryPatientTbl().getTempPatientId()!=null){
													if(time.getTemporaryPatientTbl().getTempPatientId()!=null){
														patID		=	time.getTemporaryPatientTbl().getTempPatientId();
													}else{
														patID		=	"";
													}if(time.getTemporaryPatientTbl().getTempPatientName()!=null){
														name		=	time.getTemporaryPatientTbl().getTempPatientName();
													}else{
														name		=	"";
													}if(time.getTemporaryPatientTbl().getMasterGenderTbl()!=null && time.getTemporaryPatientTbl().getMasterGenderTbl().getGenderId()!=null){
														gender		=	time.getTemporaryPatientTbl().getMasterGenderTbl().getGenderDesc();
													}else{
														gender		=	"";
													}if(time.getTemporaryPatientTbl().getTempMobileNo()!=null){
														mobi		=	time.getTemporaryPatientTbl().getTempMobileNo();
													}else{
														mobi		=	"";
													}if(time.getTemporaryPatientTbl().getTempDob()!=null){
															age=util.convertDatetoAge(sdfDate2.format(time.getTemporaryPatientTbl().getTempDob()));
													}else{
														age		=	"";
													}
												}
											   String fArrfrom[]=time.getAmpm().split(":");
												String ftrr[] = fArrfrom[1].split(" ");
												int ftampm = Integer.parseInt(ftrr[0]);
												String timeSchd = ftrr[1];
												
												String fArr[]=	time.getFromTime().split(":");
												int ft 		= 	Integer.parseInt(fArr[0]);
												String a	=	fArr[0]+":"+fArr[1];
												if(ft==0){
													ft=12;
												}
												if(ft>12){
													fromTime = "0"+(ft-12)+":"+fArr[1]+" pm";
												}else if(ft==12 && "AM".equals(timeSchd) ){
													  fromTime = ""+ft+":"+fArr[1]+" am";
												}else if(ft==12 && "PM".equals(timeSchd) ){
													  fromTime = ""+ft+":"+fArr[1]+" pm";
												}else{
													  fromTime = ""+a+" am";	
												}
										        String fArrTo[]=time.getToampm().split(":");
												String torr[] = fArrTo[1].split(" ");
												int toampm = Integer.parseInt(torr[0]);
												String toTimeSchd = torr[1];
												
												String tArr[]	=	time.getToTime().split(":");
												int tt 			= 	Integer.parseInt(tArr[0]);
												String b		=	tArr[0]+":"+tArr[1];
												if(tt==0){
													tt=12;
												}
												if(tt>12){
													toTime 		= "0"+(tt-12)+":"+tArr[1]+" pm";
												}else if(tt==12  && "AM".equals(timeSchd)){
													toTime 		= ""+(tt)+":"+tArr[1]+"am";
												}else if(tt==12  && "PM".equals(timeSchd)){
													toTime 		= ""+(tt)+":"+tArr[1]+" pm";
												}else{
													toTime 		= ""+b+" am";
												}
												
												String fromTimeArr[] = fromTime.split(":");
												int fromTimeHours = Integer.parseInt(fromTimeArr[0]);
												if(fromTimeHours >= 10){
													fromTime = fromTime.replaceFirst("^0+(?!$)", "");
													toTime = toTime.replaceFirst("^0+(?!$)", "");
												}
												if(((timeList.get(ki).toString()).equalsIgnoreCase(fromTime))||((timeList.get(ki+1).toString()).equalsIgnoreCase(toTime))){
													if(status1.equalsIgnoreCase("cancel")) {
														status="Available";
													} else {
														status=status1;
													}
													scheduleId			=	time.getShedulingId();
													scheduledBy			=	time.getGeneratedBy().toUpperCase();
													createdDateByUser	=	sdfDate3.format(time.getGeneratedTime());
													if(!govndSCh.equals("") && govndSCh.equalsIgnoreCase(time.getShedulingId())){
																		
													} else { 
														break;
													}
												} else {
													status="Available";
												}
											}
											String isForceBookAllowed=	"";
											if(request.getAttribute("forceBookAllowed")!=null){
												isForceBookAllowed=(String)request.getAttribute("forceBookAllowed");%>	
												<input type="hidden" name="isForceBookAllowed" id="isForceBookAllowed" value="<%=isForceBookAllowed%>"/>
											<% }
											String checked="",disabled="",myClass="";
											if(!status.equalsIgnoreCase("Available") && !status.equalsIgnoreCase("Not Available") ){
												if(isForceBookAllowed.equalsIgnoreCase("") || isForceBookAllowed.equalsIgnoreCase("0")){
													disabled = "disabled";// Means Force Booking Is Not Allowed
													myClass = "schedulebookeddates";
												}else {
													if(!finalFrom.equals("")){
														disabled = "disabled";
														myClass = "scheduleforcebookeddates";
													}else{	
														disabled = "";
														myClass = "schedulebookeddates";
													}	
												}
											}else{
											myClass = "scheduleavailabledates";
											}
											// Time checking
											Calendar cal1 				= 	Calendar.getInstance();
											SimpleDateFormat sdf 		= 	new SimpleDateFormat("hh:mm a");
											SimpleDateFormat sdf1 		= 	new SimpleDateFormat("dd/MM/yyyy");
											String curDate				=	sdf1.format(cal1.getTime());
											String curTime 				= 	sdf.format(cal1.getTime());
											// Current Hour and Min
											//System.out.println("-------curTime--------"+curTime);
											String[] curTimes 			= 	curTime.split(":");
											String curHr				=	curTimes[0];
											String[] curPeriod			=	curTimes[1].split(" ");
											String curMin				=	curPeriod[0];
											// To Hour and Min
											String[] toTimes 			= 	timeList.get(ki+1).toString().split(":");
											String toHour 				= 	toTimes[0];
											String[] toPeriod			=	toTimes[1].split(" ");
											String toMin				=	toPeriod[0];
											// Convert current time to 24-hour format
											int curHrInt = Integer.parseInt(curHr);
											if (curPeriod[1].equalsIgnoreCase("PM") && curHrInt != 12) {
												curHrInt += 12; // Convert PM hours to 24-hour format
											} else if (curPeriod[1].equalsIgnoreCase("AM") && curHrInt == 12) {
												curHrInt = 0; // Convert 12 AM to 0 hours (midnight)
											}
											int curTimeInMinutes = curHrInt * 60 + Integer.parseInt(curMin);
											// Convert target time to 24-hour format
											int toHrInt = Integer.parseInt(toHour);
											if (toPeriod[1].equalsIgnoreCase("PM") && toHrInt != 12) {
												toHrInt += 12; // Convert PM hours to 24-hour format
											} else if (toPeriod[1].equalsIgnoreCase("AM") && toHrInt == 12) {
												toHrInt = 0; // Convert 12 AM to 0 hours (midnight)
											}
											int toTimeInMinutes = toHrInt * 60 + Integer.parseInt(toMin);
											//System.out.print("************toTimeInMinutes*********"+toTimeInMinutes);
											//System.out.print("************curTimeInMinutes*********"+curTimeInMinutes);
											if(dt.equals(curDate)) {
												if (toTimeInMinutes > curTimeInMinutes) {
													//System.out.print("************if*********");
													// Target time is after the current time
													if (!status.equals("Booked") && !status.equals("Re-Scheduled")) {
														status = "Available";
														disabled = "";
														myClass = "scheduleavailabledates";
													}
												} else {
													// Target time has already passed
													if (!status.equals("Booked") && !status.equals("Re-Scheduled")) {
														status = "Not Available";
														disabled = "disabled";
														myClass = "scheduleexpireddates";
													}
												}
											}
											if(breakTimeList!=null){
												int btsize = breakTimeList.size();
												for(int bi=0;bi<btsize-1;bi++){
													if( timeList.get(ki).toString().equalsIgnoreCase(breakTimeList.get(bi).toString()) && timeList.get(ki+1).toString().equalsIgnoreCase(breakTimeList.get(bi+1).toString()) ){
														if(!status.equals("Booked") && !status.equals("Re-Scheduled")) {
															status				=	"Break Time";
															disabled 			= 	"disabled";
															myClass				= 	"schedulebreakdates";
															break;
														}
													}
												}
											}
											if(leaveTimeList!=null){
												int ltsize = leaveTimeList.size();
												for(int bi=0;bi<ltsize-1;bi++){
													if( timeList.get(ki).toString().equalsIgnoreCase(leaveTimeList.get(bi).toString()) && timeList.get(ki+1).toString().equalsIgnoreCase(leaveTimeList.get(bi+1).toString()) ){
														if(!status.equals("Booked") && !status.equals("Re-Scheduled")) {
															status				=	"Blocked";
															disabled 			= 	"disabled";
															myClass				= 	"scheduleexpireddates";
															break;
														}
													}
												}
											}	 if (!myClass.equalsIgnoreCase("scheduleexpireddates")) {
													if(scheduleId!=null && !scheduleId.equalsIgnoreCase("")){ 
													  epiTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "shedulingDetailsTbl.shedulingId", scheduleId, "status", "open");
													}
													if(epiTbl!=null){
														esTbl= (EpisodeServiceRenderedTbl)util.getObjectWithFourConditions("EpisodeServiceRenderedTbl","episodeDetailsTbl.episodeId", epiTbl.getEpisodeId(), "msMatServiceHeaderSpTbl.materialServiceSpId", "DROP000021","deleteFlag", "1", "", "");
													}
														%>
													<tr  class="<%= myClass %>">
														<td align="center">
															<% if (myClass.equalsIgnoreCase("schedulebreakdates")) { %>
                                                               <input type="checkbox" <%=disabled%> name='<%="cb"+ki%>' id='<%="cb"+ki%>' value="<%=timeList.get(ki).toString()%>to<%=timeList.get(ki+1).toString()%>" onClick="test('<%=timeList.get(ki).toString()%>','<%=timeList.get(ki+1).toString()%>',$('#slotDate').val(),$('#resorceCode').val(),'<%="cb"+ki%>')";)/>
															<% } else { 
															if(esTbl!=null && esTbl.getEpisodeDetailsTbl()!=null && esTbl.getEpisodeDetailsTbl().getEpisodeId()!=null
															 && patID.equalsIgnoreCase(esTbl.getPatientDetailsTbl().getPatientId()))
															{%>
														<input type="checkbox" disabled name="<%= "cb"+ki %>" id="<%= "cb"+ki %>" value="<%= timeList.get(ki).toString() %>to<%= timeList.get(ki+1).toString() %>" onClick="test('<%= timeList.get(ki).toString() %>', '<%= timeList.get(ki+1).toString() %>', $('#slotDate'), $('#resorceCode').val(), '<%= "cb"+ki %>');" />
															<%}else{%>
														<input type="checkbox" name="<%= "cb"+ki %>" id="<%= "cb"+ki %>" value="<%= timeList.get(ki).toString() %>to<%= timeList.get(ki+1).toString() %>" onClick="test('<%= timeList.get(ki).toString() %>', '<%= timeList.get(ki+1).toString() %>', $('#slotDate'), $('#resorceCode').val(), '<%= "cb"+ki %>');" />
															<%} } %>
														</td>
														<td align="center"><%= timeList.get(ki).toString() %> to <%= timeList.get(ki + 1).toString() %></td>
														<td id='<%= "scheduleStatus" + ki %>' value='<%= ki %>'><%= status %></td>
														<% if (status.equalsIgnoreCase("Booked") || status.equalsIgnoreCase("Re-Scheduled") || status.equalsIgnoreCase("Available") || status.equalsIgnoreCase("Break Time")  ) {
																statusCount++;
																}
													    if (status.equalsIgnoreCase("Booked") || status.equalsIgnoreCase("Re-Scheduled")) { %>
															<td><%= patID %></td>
															<td><%= name %></td>
															<td><%= age %>/<%= gender %></td>
															<td><%= mobi %></td>
														<% } %>
														<% if (!status.equalsIgnoreCase("Available") && !status.equalsIgnoreCase("Not Available") && !status.equalsIgnoreCase("Break Time") && !status.equalsIgnoreCase("Blocked")) { 
														if(esTbl!=null && esTbl.getEpisodeDetailsTbl()!=null && esTbl.getEpisodeDetailsTbl().getEpisodeId()!=null
														  && patID.equalsIgnoreCase(esTbl.getPatientDetailsTbl().getPatientId())){
														%>
															<td align="middle" >
																<a onclick="reasonForCanc('<%= scheduleId %>')" class="cancelSchedule">Cancel The Schedule</a>
															</td>
															<td id='<%="scheduleId"+ki%>'><%=scheduleId%></td>
															<td><%= scheduledBy %></td>
															<td><%= createdDateByUser %></td>
														<% }else{%>
															<td align="middle">
																<a onclick="reasonForCanc('<%= scheduleId %>')" class="cancelSch">Cancel the schedule</a>
															</td>
															<td id='<%="scheduleId"+ki%>'><%=scheduleId%></td>
															<td><%= scheduledBy %></td>
															<td><%= createdDateByUser %></td>
														<%}
														}%>
													</tr>
												<% }
esTbl=null;
epiTbl=null;												%>
                                                <input type="hidden" id="kvalue" name="kvalue" value="<%= tsize %>">
						<%					if(((timeList.get(ki).toString()).equalsIgnoreCase(fromTime))||((timeList.get(ki+1).toString()).equalsIgnoreCase(toTime))){
												if(((timeList.get(ki).toString()).equalsIgnoreCase(finalFrom) && govndSCh.equals("")) || ((timeList.get(ki+1).toString()).equalsIgnoreCase(finalTo) && govndSCh.equals("") ) ){
													govndSCh=scheduleId;
													ki--; 
												}else if(((timeList.get(ki).toString()).equalsIgnoreCase(finalFrom) && !govndSCh.equals("")) || ((timeList.get(ki+1).toString()).equalsIgnoreCase(finalTo) && !govndSCh.equals("") ) ){
													govndSCh	=	"";
												}
											}
										}
										if(statusCount==0){%>
										<script type="text/javascript">
														window.onload = function() {
															alert("No slots are available for the doctor at this roster time.");
															window.close();
															
															
														};
														
														
													</script>
									<%}
									}
								}catch(Exception e){e.printStackTrace(); }%>
								<tr >
									<td colspan="3" align="right">
										<input type="hidden" name="sfromTime" id="sfromTime"/>
										<input type="hidden" name="stoTime" id="stoTime"/>
										<input type="hidden" name="rescheduleDate" id="rescheduleDate"/>
                                        <input type="hidden"
											name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY%>"
											value='<%=session.getAttribute("org.apache.struts.action.TOKEN")%>' />
									</td>
								</tr>
							</tbody>
						</table>
						<table width="100%">
							<tr class="tblFooters">
								<td class="tblFooters" align="left"></td>&nbsp;&nbsp;&nbsp;&nbsp;
								<td align="right"class="schedulebookeddates">&nbsp;</td>
								<td align="left">Booked</td>
								<td  class="scheduleforcebookeddates">&nbsp;</td>
								<td align="left">Force Booked</td>
								<td  class="scheduleavailabledates">&nbsp;</td>
								<td align="left">Available</td>
								<!--<td  class="scheduledisabled">&nbsp;</td>
								<td align="left">Roster Not Created</td> -->
								<!--<td  class="schedulebookeddates1">&nbsp;</td>
								<td align="left">Not Available</td>  
								<td  class="schedulebreakdates">&nbsp;</td>
								<td align="left">Break Time</td>-->
							</tr>
						</table>
					</table>
				</form>
			</div>
		</div>
	</body>
</html>