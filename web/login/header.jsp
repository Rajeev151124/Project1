<%@ page import="java.util.Arrays " %>
	<%@ page import="java.util.ArrayList" %>
		<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
			<%@ page import="java.util.Enumeration" %>
				<%@ page import="com.cgsl.neura.utility.Utility" %>
					<% Utility util=Utility.getInstance();%>
						<html>

						<head>
							<title>Neura : Header Page</title>
							<meta http-equiv="x-ua-compatible" content="IE=9">
							<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
							<link href="css/style.css" rel="stylesheet" type="text/css" />
							<script src="autocompleteManager/cgslJquery.js"></script>
							<link type='text/css' href='css/basic.css' rel='stylesheet' media='screen' />
							<!--excel related dynamic code start here -->
							<script src="js/jqueryCGSL2.js"></script>
							<script language="javaScript" type="text/javascript"
								src="js/jquery.table2excel.js"></script>

							<script>

								var $j = jQuery.noConflict();
							</script>
							<!--excel related dynamic code end here -->
							<style type='text/css'>
								#popup_window {
									padding: 10px;
									background: #267E8A;
									cursor: pointer;
									color: #FCFCFC;
									margin: 20px 0px 0px 20px;
								}

								.popup-overlay {
									width: 100%;
									height: 100%;
									position: fixed;
									background: rgba(196, 196, 196, .85);
									top: 0;
									left: 100%;
									opacity: 0;
									-ms-filter: "progid:DXImageTransform.Microsoft.Alpha(Opacity=0)";
									-webkit-transition: opacity .2s ease-out;
									-moz-transition: opacity .2s ease-out;
									-ms-transition: opacity .2s ease-out;
									-o-transition: opacity .2s ease-out;
									transition: opacity .2s ease-out;
								}

								.overlay .popup-overlay {
									opacity: 1;
									left: 0
								}

								.popup {
									position: fixed;
									top: 15%;
									left: 30%;
									z-index: -9999;
								}

								.popup .popup-body {
									background: #ffffff;
									background: -moz-linear-gradient(top, #ffffff 0%, #f7f7f7 100%);
									background: -webkit-gradient(linear, left top, left bottom, color-stop(0%, #ffffff), color-stop(100%, #f7f7f7));
									background: -webkit-linear-gradient(top, #ffffff 0%, #f7f7f7 100%);
									background: -o-linear-gradient(top, #ffffff 0%, #f7f7f7 100%);
									background: -ms-linear-gradient(top, #ffffff 0%, #f7f7f7 100%);
									background: linear-gradient(to bottom, #ffffff 0%, #f7f7f7 100%);
									filter: progid:DXImageTransform.Microsoft.gradient(startColorstr='#ffffff', endColorstr='#f7f7f7', GradientType=0);
									opacity: 0;
									height: 350px;
									width: 1000px;
									margin-left: -200px;
									padding: 15px;
									-ms-filter: "progid:DXImageTransform.Microsoft.Alpha(Opacity=0)";
									-webkit-transition: opacity .2s ease-out;
									-moz-transition: opacity .2s ease-out;
									-ms-transition: opacity .2s ease-out;
									-o-transition: opacity .2s ease-out;
									transition: opacity .2s ease-out;
									position: relative;
									-moz-box-shadow: 1px 2px 3px 1px rgb(185, 185, 185);
									-webkit-box-shadow: 1px 2px 3px 1px rgb(185, 185, 185);
									box-shadow: 1px 2px 3px 1px rgb(185, 185, 185);
									text-align: center;
									border: 1px solid #e9e9e9;
								}

								.popup.visible,
								.popup.transitioning {
									z-index: 9999;
								}

								.popup.visible .popup-body {
									opacity: 1;
									-ms-filter: "progid:DXImageTransform.Microsoft.Alpha(Opacity=100)";
								}

								.popup .popup-exit {
									cursor: pointer;
									display: block;
									width: 24px;
									height: 24px;
									position: absolute;
									top: 350px;
									left: 50%;
									background: url("images/quit.png") no-repeat;

								}

								.popup .popup-content {
									overflow-y: auto;
								}

								.popup-content .popup-title {
									font-size: 24px;
									border-bottom: 1px solid #e9e9e9;
									padding-bottom: 10px;
								}

								.popup-content p {
									font-size: 13px;
									text-align: justify;
								}
							</style>
							<script>

								function checked(msgId) {
									//console.log("Message ID:"+msgId);
									var jqxhr = $.post("ajaxAction.do?dispatch=updateReadMessageID", { type: "data", id: msgId, success: function (data) { } })
										.done(function (responseText) {
											if (responseText == "success") {
												getMessages();
											}
										})
								}

								function getMessages() {
									$.ajax({
										type: "GET",
										url: "ajaxAction.do?dispatch=searchMessages",
										dataType: "json",
										success: function (data) {
											if (data.Messages.length) {
												$("#my_table").empty();
												var count = 0;
												$.each(data.Messages, function (i, data) {
													//console.log("Message ID---------:"+i);
													var txtStyle;
													if (data.status == 0) {
														count = count + 1;
														$("#my_table").append("<tr class='unread'><td>" + data.message + "</td><td>" + data.fromUser + "</td><td><a onClick=checked('" + data.id + "');$(this).toggleClass('read'); href='#'>" + data.date + "</a></td></tr>");
													} else {
														$("#my_table").append("<tr class='read'><td>" + data.message + "</td><td>" + data.fromUser + "</td><td>" + data.date + "</td></tr>");
													}
												});
												if (count > 0) {
													$('#msgCount').addClass("msg")
													$('#msgCount').html(count);
												}
											}
										}
									});
								}

								function set2(target) {
									document.Loginheader.dispatch.value = target;
									document.Loginheader.submit();
								}
								function set1(target) {
									document.changeForm.dispatch.value = target;
								}
								function matchPassword() {
									if (document.changeForm.passwordold.value == "") {
										jQuery.blockUI({
											theme: true,
											title: 'CHANGE PASSWORD',
											message: 'Enter Old password',
											timeout: 2000
										});
										document.changeForm.passwordold.focus();
										return false;
									}
									/*if(!(document.changeForm.passwordold.value==document.changeForm.password.value)) {
										alert("Enter Correct Old Password");
										document.changeForm.passwordold.focus();
										return false;
									}*/
									if (document.changeForm.intialPassword.value == "") {
										jQuery.blockUI({
											theme: true,
											title: 'CHANGE PASSWORD',
											message: 'Enter New password',
											timeout: 2000
										});
										document.changeForm.intialPassword.focus();
										return false;
									}
									if (document.changeForm.repeatPassword.value == "") {
										jQuery.blockUI({
											theme: true,
											title: 'CHANGE PASSWORD',
											message: 'Enter Retype password',
											timeout: 2000
										});
										document.changeForm.repeatPassword.focus();
										return false;
									}
									if (!(document.changeForm.repeatPassword.value == document.changeForm.intialPassword.value)) {
										jQuery.blockUI({
											theme: true,
											title: 'CHANGE PASSWORD',
											message: 'Repeat password is not matching with New Password',
											timeout: 2000
										});
										document.changeForm.repeatPassword.focus();
										return false;
									}
									/*else if(document.changeForm.repeatPassword.value==document.changeForm.intialPassword.value){
										alert("Sucessfully Changed Password");
									}*/
									return true;
								}

								function test2() {
									window.open('pharmacyExp.jsp', 'check', 'width=458,height=444,left=850,top=100,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
								}
								function MM_openBrWindow1(theURL, winName, features) {
									window.open(theURL, winName, features);
								}
								function test3() {
									window.open('pharmacyMinStock.jsp', 'check1', 'width=458,height=444,left=850,top=100,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
								}
								function test() {
									var st = confirm("Are you sure you want to log out");
									if (st) {
										set2('logout');
									} else {
										return false;
									}
								}
								function refresh() {
									//parent.frames["dynamic"].window.frames["dynamic2"].location.reload();
									window.location.reload();
									return true;
								}
								function startclock() {
									var thetime = new Date();
									var nhours = thetime.getHours();
									var nmins = thetime.getMinutes();
									var nsecn = thetime.getSeconds();
									var nday = thetime.getDay();
									var nmonth = thetime.getMonth();
									var ntoday = thetime.getDate();
									var nyear = thetime.getYear();
									var AorP = " ";
									if (nhours >= 12)
										AorP = "P.M.";
									else
										AorP = "A.M.";
									if (nhours >= 13)
										nhours -= 12;
									if (nhours == 0)
										nhours = 12;
									if (nsecn < 10)
										nsecn = "0" + nsecn;
									if (nmins < 10)
										nmins = "0" + nmins;
									if (nday == 0)
										nday = "Sunday";
									if (nday == 1)
										nday = "Monday";
									if (nday == 2)
										nday = "Tuesday";
									if (nday == 3)
										nday = "Wednesday";
									if (nday == 4)
										nday = "Thursday";
									if (nday == 5)
										nday = "Friday";
									if (nday == 6)
										nday = "Saturday";
									nmonth += 1;
									if (nmonth == 1)
										nmonth = "Jan";
									if (nmonth == 2)
										nmonth = "Feb";
									if (nmonth == 3)
										nmonth = "Mar";
									if (nmonth == 4)
										nmonth = "Apr";
									if (nmonth == 5)
										nmonth = "May";
									if (nmonth == 6)
										nmonth = "Jun";
									if (nmonth == 7)
										nmonth = "Jul";
									if (nmonth == 8)
										nmonth = "Aug";
									if (nmonth == 9)
										nmonth = "Sept";
									if (nmonth == 10)
										nmonth = "Oct";
									if (nmonth == 11)
										nmonth = "Nov";
									if (nmonth == 12)
										nmonth = "Dec";
									if (nyear <= 99)
										nyear = "19" + nyear;
									if ((nyear > 99) && (nyear < 2000))
										nyear += 1900;
									var tt = nday + ", " + ntoday + " " + nmonth + " " + nyear + ", " + nhours + ":" + nmins + ":" + nsecn + " " + AorP;
									document.getElementById("clock").innerHTML = "<font sixe='14' color='#87CEFA' class='toplinks'>" + tt + "</font>";
									setTimeout('startclock()', 1000);
								} 
			<% Integer userId = 0;%>
									$(document).ready(function () {
													$('form, form input, form textarea').each(function() {
                                $(this).attr('autocomplete', 'off');

                        });
										getExpiryCount();
										getMinStockCount();
				
			<% String username = "";	
				String name = "";
				String designation = "";
				String empTypeID = "";
				HttpSession userses = request.getSession(false);
				UserProfilesTbl user = (UserProfilesTbl)userses.getAttribute("LoginDetails");
										if (user != null) {
											userId = user.getUserId();
											username = user.getUserName();
											name = user.getEmpDetailsTbl().getFirstName() + " " + user.getEmpDetailsTbl().getLastName();
											empTypeID = user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId().toString();
											designation = user.getEmpDetailsTbl().getMasterRoleTbl().getRoleDesc();
										}	%>
				//added by mahes
				<%if (request.getAttribute("sessionHandling") != null) {															
				String statusRedrct = (String)request.getAttribute("sessionHandling");%>
												jQuery.blockUI({
													theme: true,
													title: 'Login',
													message: '<%=statusRedrct%>',
													timeout: 3000
												});
				<%}%>
											//end of mahes
											getMessages();
										getTeleCOnsultationList();
										nofification1();
									});

								//Anusha
								function getTeleCOnsultationList() {
									$.ajax({
										type: "POST",
										url: "ajaxAction.do?dispatch=searchTeleDetails&userId=" +<%=userId%>,
										dataType: "json",
										success: function (data) {
											document.getElementById('popupCount').innerText = data.length;
										}
							});
			}
							let allNotifications = [];
								function openNotificationPopup() {
								document.getElementById("notificationPopupModal").style.display = "block";
								console.log("Opening popup. Notifications:", allNotifications);
								populateNotificationList(allNotifications); 
								}

								// Close the modal
								function closeNotificationModal() {
								document.getElementById("notificationPopupModal").style.display = "none";
								}

								function populateNotificationList(dataArray) {
									const list = document.getElementById("notificationList");
									list.innerHTML = '';

									if (!dataArray || dataArray.length === 0) {
										list.innerHTML = '<p>No consultations available.</p>';
										return;
									}

									dataArray.forEach(function (data, index) {
										const item = document.createElement("div");
										item.className = "notification-item";
										item.style.border = "1px solid #ccc";
										item.style.marginBottom = "10px";
										item.style.padding = "10px";
										item.style.borderRadius = "8px";
										const videoLink = 'video.html#' + data.patientId + '/' + data.episodeId + '/' + data.docId;
										console.log("videoLink............"+videoLink);
										item.innerHTML = `
										<p><strong>Patient ID: </strong>`+data.patientId+`</p>
										<p><strong>Patient Name: </strong>`+data.patName+`</p>
										<p><strong>Episode ID: </strong> `+data.episodeId+`</p>
										<p><strong>Doctor: </strong> `+data.doName+`</p>
										<p><strong>Status: </strong> <span style="color:red">`+data.status+`</p>
										<p><strong>Date & Time: </strong> `+data.dateTime+`</p>
										<p><strong>Video Call Link:</strong> <span style="color:blue">`+videoLink+`</span></p>
										`;

										list.appendChild(item);
									});
									}

								function getTeleCOnsultationListForPOP() {
									$.ajax({
										type: "POST",
										url: "ajaxAction.do?dispatch=searchTeleDetails&userId=" +<%=userId%>,
										dataType: "json",
										success: function (data) {
											console.log("Fetched data:", data);
											allNotifications = data;
											// console.log(JSON.stringify(data));
											document.getElementById('popupCount').innerText = data.length;
											var notiFydata = data[0];
											//alert(JSON.stringify(data));
											//alert(data.length);
											if (data.length) {
												openmodal(data[0]); // Open first one
											
											}
										}
							});
			}
						
								function PopupCenter(pageURL, title, w, h) {
									var targetWin = window.open(pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=' + w + ', height=' + h + ', top=0, left=0');
								}
								function profileSetting() {
									/*var maindivTag = document.createElement("div");
									maindivTag.setAttribute("id", "divContainer");
									jQuery('#divContainer').addClass("profileContainer");
									document.getElementById("#basic-modal-content").appendChild(maindivTag);*/
									jQuery('#basic-modal-content').modal();
									return false;
								}
								function help1() {
									window.open("userManual/User Manual.pdf");
								}

								$(document).ready(function ($) {
									$('#popcontent').load('userManual/neura_update.htm');

									$('[data-popup-target]').click(function () {
										$('html').addClass('overlay');
										var activePopup = $(this).attr('data-popup-target');
										$(activePopup).addClass('visible');

									});

									$(document).keyup(function (e) {
										if (e.keyCode == 27 && $('html').hasClass('overlay')) {
											clearPopup();
										}
									});

									$('.popup-exit').click(function () {
										clearPopup();

									});

									$('.popup-overlay').click(function () {
										clearPopup();
									});

									function clearPopup() {
										$('.popup.visible').addClass('transitioning').removeClass('visible');
										$('html').removeClass('overlay');

										setTimeout(function () {
											$('.popup').removeClass('transitioning');

										}, 200);
									}
								//	setInterval(function() {getTeleCOnsultationList();}, 1000);
									
								});
								function triggerClick() {
									$("#example-popup").css("display", "block");
									$(document).ready(function ($) {
										$('[data-popup-target]').trigger("click");
									});
								}

								window.onload = function () {
									var inputs = document.querySelectorAll('input');
									inputs.forEach(function (input) {
										input.setAttribute('autocomplete', 'off');
									});
									getTeleCOnsultationList();
								}
								function getMinStockCount() {
									$.ajax({
										type: "GET",
										url: "ajaxAction.do?dispatch=searchMinQty",
										dataType: "json",
										success: function (data) {
											var count;
											$.each(data.Messages, function (i, data) {
												count = data.id;
											});
											if (count > 0) {

												$('#msgCount3').addClass("msg1")
												$('#msgCount3').html(count);
											}

										}
									});
								}
								function getExpiryCount() {
									$.ajax({
										type: "GET",
										url: "ajaxAction.do?dispatch=searchExpiry",
										dataType: "json",
										success: function (data) {
											var count;
											$.each(data.Messages, function (i, data) {
												count = data.id;
											});
											if (count > 0) {

												$('#msgCount2').addClass("msg1")
												$('#msgCount2').html(count);
											}

										}
									});
								}
							</script>
						</head>

						<body>
							<div id="basic-modal-content"></div>
							<button id="popup_window" data-popup-target="#example-popup" style="display: none;">Show
								POPUP</button>
							<div id="example-popup" class="popup" style="display: none;">
								<div class="popup-body"><span class="popup-exit"></span>
									<div class="popup-content">
										<h2 class="popup-title">Updates Available</h2>
										<div id="popcontent" align="center"
											style="width: 100%;height:250px;overflow: auto;">
										</div>
									</div>
								</div>
							</div>
							<div class="popup-overlay"></div>
							<form name="Loginheader" action="headerAction.do" method="post" autocomplete="off">
								<% ArrayList masterlist=new ArrayList(); ArrayList masterlist1=new ArrayList();
									if(userses.getAttribute("roleform")!=null) {
									masterlist=(ArrayList)userses.getAttribute("roleform"); }
									if(userses.getAttribute("roleform1")!=null) {
									masterlist1=(ArrayList)userses.getAttribute("roleform1"); } %>
									<table width="100%" border="0" cellspacing="0" cellpadding="0">
										<tr>
											<td>
												<table width="100%" border="0" cellspacing="0" cellpadding="0"
													class="hbg">
													<tr>
														<td width="303" style="padding:0 0 0 2px;"><img
																src="images/neura_logo.png" alt="Nirvana Logo" /></td>
														<td align="right" valign="top" style="padding-right:5px;">
															<%if(userses.getAttribute("LoginUser")!=null){%>
																<table border="0" cellspacing="2" cellpadding="0">
																	<tr>
																		<td>&nbsp;</td>
																		<td width="220" height="40" align="left"><span
																				class="user">Welcome! <b>
																					<%=name%>
																				</b><br />
																				<% if (designation !=null &&
																					!designation.trim().equals("")) {%>
																					Role : <b>
																						<%= designation %>
																					</b><br />
																					<% } %>
																						<div id="clock"></div>
																						<SCRIPT
																							language="JavaScript">startclock();</SCRIPT>
																			</span></td>

																		<% int statusVal=0;
																			if(application.getAttribute(username)!=null){
																			statusVal=(Integer)application.getAttribute(username);
																			application.removeAttribute(username); }
																			if(statusVal==1){ %>
																			<script>
																				//triggerClick();
																			</script>
																			<!-- <td width="24" valign="top" align="center" id="newupdate" ><a href="#"><img src="images/new_update.gif" alt="New Update Available" name="newUpdateAvl" width="22" height="22" title="New Updates Available" onclick="triggerClick()"></a></td>	-->
																			<%}else{%>
																				<!-- <td width="24" valign="top" align="center" id="newupdate" ><a href="#"><img src="images/update_icon.jpg" alt="New Update Available" name="newUpdateAvl" width="22" height="22" title="New Updates Available"  onclick="triggerClick()"></a></td>	-->
																				<%}%>
																				<td width="24" align="center" valign="top">
																					<span onclick="getTeleCOnsultationListForPOP()" style="position:relative;"
																						id="notifications" style="display: none;">
																		<img src="images/video.png" title="Tele-Consultation" alt="Tele-Consultation" width="22"height="22" />
																																					
																			<div id="popupCount"
																	style="position:absolute; top:0px; right:0px; background:red; color:white; font-size:10px; border-radius:50%; width:16px; height:16px; text-align:center;">0</div>
									
																			</span>

																			</td>
																					<td width="24" align="center"
																						valign="top"><a id="minStock"
																							target="_parent"
																							class="toplinks"
																							style="cursor:pointer"
																							onclick="test3()"><img
																								src="images/lowstock1.png"
																								title="Min Stock Quantity"
																								alt="Min Stock"
																								width="22"
																								height="22" /></a>
																						<div id="msgCount3"></div>
																					</td>
																					<td width="24" align="center"
																						valign="top"><a id="Expiry"
																							target="_parent"
																							class="toplinks"
																							style="cursor:pointer"
																							onclick="test2()"><img
																								src="images/expired-22.png"
																								title="Near Expiry"
																								alt="Near Expiry"
																								width="22"
																								height="22" /></a>
																						<div id="msgCount2"></div>
																					</td>
																					<td width="24" valign="top"
																						align="center" id="help"
																						style="display:none;"><a
																							href="#"
																							onclick="help1()"><img
																								src="images/user_manual.png"
																								alt="User Manual"
																								name="UserManual"
																								width="22" height="22"
																								title="User Manual"></a>
																					</td>
																					<td width="24" valign="top"
																						align="center"
																						id="pushMsgSetting"
																						style="display:none;"><a
																							href="#"><img
																								src="images/notifications.png"
																								alt="Push Message"
																								name="PushMessage"
																								width="22" height="22"
																								id="PushMessage"
																								title="Push Message" /></a>
																						<div id="msgCount"></div>
																					</td>
																					<td width="24" valign="top"
																						align="center"
																						id="profileSetting"
																						style="display:none;"><a
																							href="#"><img
																								src="images/setting_icon.png"
																								alt="Edit Profile"
																								name="EditProfile"
																								width="22" height="22"
																								id="EditProfile"
																								title="Edit Profile" /></a>
																					</td>
																					<td width="24" align="center"
																						valign="top"><img
																							src="images/button_refresh.png"
																							class="hand" title="Refresh"
																							alt="Refresh" width="22"
																							height="22"
																							onclick="return refresh()" />
																					</td>
																					<td width="24" align="center"
																						valign="top"><a id="logout"
																							target="_parent"
																							class="toplinks"
																							style="cursor:pointer"
																							onclick="test()"><img
																								src="images/exit.png"
																								title="Logout"
																								alt="Logout" width="22"
																								height="22" /></a></td>

																	</tr>
																	<tr>
																		<td colspan="5" align="right" valign="top">
																		</td>
																	</tr>
																</table>
																<%}%>
														</td>
													</tr>
						
												</table>

											</td>
										</tr>
									</table>
									<table width="100%" border="0" cellpadding="0" cellspacing="0"
										style="display:none;">
										<tr>
											<td> </td>
											<input type="hidden" name="dispatch" id="dispatch" />
											<input type="hidden" name="teleId" id="teleId" value="" />
											<input type="hidden" name="patientIdd" id="patientIdd" value="" />
										</tr>
									</table>
							</form>
							<div id="statusAlert" style="display:none;background:white;">
								<table id="my_table">
								</table>
							</div>
							<!-- Load jQuery, SimpleModal and Basic JS files -->
							<script type='text/javascript' src='js/cgslJquery.js'></script>
							<script type='text/javascript' src='js/jquery.simplemodal.js'></script>
							<script type='text/javascript' src='js/basic.js'></script>
							<!-- <div id="videoCallModal" class="modal"
								style="display:none; position:fixed; top:20%; left:30%; width:40%; background:white; border:1px solid #ccc; padding:20px; z-index:9999;">
								<div class="modal-content">
									<button class="button" style="margin-left: 480px;"><a href="#"
											class="modal-close btn" onclick="closeModal();"
											style="text-decoration: none;color: black;">X</a></button>
									<h4>Video Consultation Details</h4>
									<p><strong>Doctor:</strong> <span id="doctorNameDisplay"></span></p>
									<p><strong>Patient ID:</strong> <span id="patientIdDisplay"></span></p>
									<p><strong>Patient Name:</strong> <span id="patientNameDisplay"></span></p>
									<p><strong>Episode ID:</strong> <span id="episodeIdDisplay"></span></p>
									<p><strong>Do you want to start the consultation?</strong></p>
									<p><strong>Video Call Link:</strong> <a id="videoCallLink"
											href="javascript:void(0)">Not generated yet</a></p>

								</div>
							</div> -->
							<!-- <div id="videoCallModal" class="modal">
								<div class="modal-content">
									<button class="modal-close-btn" onclick="closeModal()">X</button>
									<h2>Video Consultation Details</h2>
									<p><strong>Doctor:</strong> <span id="doctorNameDisplay"></span></p>
									<p><strong>Patient ID:</strong> <span id="patientIdDisplay"></span></p>
									<p><strong>Patient Name:</strong> <span id="patientNameDisplay"></span></p>
									<p><strong>Episode ID:</strong> <span id="episodeIdDisplay"></span></p>
									<p><strong>Status:</strong> <span id="status"></span></p>
									<p><strong>Date & Time:</strong> <span id="dateTime"></span></p>
									<p><strong>Do you want to start the consultation?</strong></p>
									<p><strong>Video Call Link:</strong> 
									<a id="videoCallLink" href="javascript:void(0)">Not generated yet</a>
									</p>
								</div>
							</div> -->
							<div id="videoCallModal" class="modal">
							<div class="modal-wrapper">
								<!-- Main modal content -->
								<div class="modal-content">
								<button class="modal-close-btn" onclick="closeModal()">X</button>
								<h2>Video Consultation Details</h2>
								<p><strong>Patient ID: </strong> <span id="patientIdDisplay"></span></p>
								<p><strong>Patient Name: </strong> <span id="patientNameDisplay"></span></p>
								<p><strong>Episode ID: </strong> <span id="episodeIdDisplay"></span></p>
								<p><strong>Doctor: </strong> <span id="doctorNameDisplay"></span></p>
								<p><strong>Status: </strong> <span id="status"></span></p>
								<p><strong>Date & Time: </strong> <span id="dateTime"></span></p>
								<p><strong>Do you want to start the consultation?</strong></p>
								<p><strong>Video Call Link: </strong><a id="videoCallLink" href="javascript:void(0)">Not generated yet</a></p>
								<div style="display: flex; justify-content: flex-end; align-items: center; margin-top: 10px;">
								<a href="javascript:void(0)" onclick="openNotificationPopup()" title="View all notifications" style="display: flex; align-items: center; color: blue; font-size: 10px;">
									<span style="margin-right: 5px;">Show all notifications</span>
									<img
									src="https://images.kkeu.de/is/image/BEG/Presentation_And_Display/Whiteboard_accessories/Magnetic_ARROW_symbol_pdplarge-mrd--554675_AFS_00_00_00_6719028.jpg"
									alt="Expand"
									style="width: 24px; height: 20px; cursor: pointer;"
									/>
								</a>
								</div>

							</div>

							</div>
							</div>
							<div id="notificationPopupModal" class="modal">
							<div class="modal-content">
								<button class="modal-close-btn" onclick="closeNotificationModal()">X</button>
								<h2>All Video Consultations</h2>
								<div id="notificationList" class="notification-list">
								
								</div>
							</div>
							</div>



							<script>
								let videoPopupWindow = null;

								function openmodal(data) {
									console.log(data);
									document.getElementById('patientIdDisplay').innerText = data.patientId;
									document.getElementById('patientIdd').value = data.patientId;
									document.getElementById('patientNameDisplay').innerText = data.patName;
									document.getElementById('episodeIdDisplay').innerText = data.episodeId;
									document.getElementById('doctorNameDisplay').innerText = data.doName;
									document.getElementById('status').innerText = data.status;
									document.getElementById('dateTime').innerText = data.dateTime;
									document.getElementById('teleId').value = data.teleConsultationId;
									document.getElementById("videoCallModal").style.display = "block";

									const videoLink = 'video.html#' + data.patientId + '/' + data.episodeId + '/' + data.docId;
									const videoCallLink = document.getElementById('videoCallLink');
									videoCallLink.title = videoLink;
									videoCallLink.innerText = videoLink;

									videoCallLink.onclick = function () {
										if (videoPopupWindow && !videoPopupWindow.closed) {
											alert("The video call window is already open.");
										} else {
											// Try to open in a new window (not tab)
											videoPopupWindow = window.open(
												videoLink,
												"VideoCallWindow_" + data.teleConsultationId,
												"width=1500,height=800,left=100,top=100,toolbar=no,location=no,status=no,menubar=no,scrollbars=yes,resizable=yes"
											);

											// Optional: bring focus to the popup
											if (videoPopupWindow) {
												videoPopupWindow.focus();
											}
										}
									};
								}

								function popLInkVideo(videoLink) {
									window.open(videoLink);
								}

								function closeModal() {
									document.getElementById("videoCallModal").style.display = "none";
								}

								function startConsultation() {
									// Create a new popup data object
									const popupData = {
										doctorName: doctorname,
										patientId: patientId,
										patientName: patientName,
										episodeId: episodeId,
										timestamp: new Date().toLocaleString()
									};

									// Prevent duplicates (by patientId)
									if (!popupDataList.some(item => item.patientId === popupData.patientId)) {
										popupDataList.push(popupData);
										popupCount = popupDataList.length;
										updatePopupCounterUI(popupCount);
									}

									closeModal();
								}

								function updatePopupCounterUI(popupCount) {
									//alert("Popup count updated to: " + popupCount);
									document.getElementById("popupCount").innerText = popupCount;
								}
								function nofification1() {
									if ('<%=empTypeID%>' == 1086 || '<%=empTypeID%>' == 1087) {
										document.getElementById('notifications').style.display = 'none';
									}
									else {
										document.getElementById('notifications').style.display = 'block';
									}
								}

								// document.addEventListener('DOMContentLoaded', () => {
								//   updatePopupCounterUI();
								// });
							</script>		
					<style>
						.modal{display:none;position:fixed;top:50%;left:50%;width:90%;max-width:450px;background:#fff;border:1px solid #ccc;padding:20px;transform:translate(-50%,-50%);z-index:9999;border-radius:8px;font:11px Arial,sans-serif;box-shadow:0 4px 10px rgba(0,0,0,0.2);}
						.modal-content{position:relative;padding: 10px; max-height: 80vh;overflow-y: auto; font-size: 12px;margin-top: 12px;}
						.modal h2{font-size:13px;margin:0 0 15px;color:#333;}
						.modal p{margin:6px 0;color:#444;}
						.modal a{color:#07f;word-break:break-word;}
						.modal-close-btn{position:fixed;top:10px;right:8px;background:#e9e9e9;border:2px solid gray;font-size:13px;color:#555;cursor:pointer;border-radius: 6px;}
						.modal-close-btn:hover{color:red;}
						.notification-list {max-height: 300px;border-top: 1px solid #ccc; margin-top: 10px;}
						.notification-list div { padding: 8px;border-bottom: 1px solid #eee;cursor: pointer;}
						.notification-list div:hover {background: #f0f0f0;}
						.expand-arrow {margin-left: 8px;font-size: 14px;color: #07f;cursor: pointer;display: inline-block;transition: transform 0.3s ease;}
						.expand-arrow:hover {color: black;transform: scale(1.2);}
						.notification-item {margin-bottom: 15px;padding: 10px;background: #f8f8f8;border: 1px solid #ddd;border-radius: 5px;}
					</style>
							<!-- Button with popup counter -->
							<!-- Min Stock Button with Popup Counter -->

						</body>

						</html>