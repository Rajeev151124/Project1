<%@page import="com.cgsl.neura.bean.PreDonorDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.DonorRegTbl"%>
<%@page import="com.cgsl.neura.bean.DonationDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.DonationDetailsTbl" scope="page" />
<%	Utility util = Utility.getInstance();
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
	DonorRegTbl donorBean = null;	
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
			$(function() {
				/*$('#collectStartDate1').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
				$('#collectEndDate2').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});*/
				
				$("#startTime").timepicker();
				/* $("#endTime").timepicker({}).on('changeTime', function (ev) {
					console.log("dateText = "+dateText+"   inst : "+inst);
					console.log($(this).timepicker('getTime'));
					console.log($(ev.target).timepicker('getTime'));
				}); */
				$("#endTime").timepicker({
					onSelect: function(dateText,inst){
						console.log("dateText = "+dateText+"   inst : "+inst);
						var startTime = $('#startTime').val();
						calculateTime();
					}
				});
			});
			
			function calculateTime() {
			   var startTime = $('#startTime').val();
			   var endTime = $('#endTime').val();

			   var startTimeArray = startTime.split(":");
			   var startInputHrs = parseInt(startTimeArray[0]);
			   var startInputMins = parseInt(startTimeArray[1]);

			   var endTimeArray = endTime.split(":");
			   var endInputHrs = parseInt(endTimeArray[0]);
			   var endInputMins = parseInt(endTimeArray[1]);

			   var startMin = startInputHrs*60 + startInputMins;
			   var endMin = endInputHrs*60 + endInputMins;

			   var result;

			   if (endMin < startMin) {
				   var minutesPerDay = 24*60; 
				   result = minutesPerDay - startMin;  // Minutes till midnight
				   result += endMin; // Minutes in the next day
			   } else {
				  result = endMin - startMin;
			   }

			   var minutesElapsed = result % 60;
			   var hoursElapsed = (result - minutesElapsed) / 60;
			   var elapsedTime = hoursElapsed + ":" + (minutesElapsed < 10 ? '0'+minutesElapsed : minutesElapsed)
			  // alert ( "Elapsed Time : " + hoursElapsed + ":" + (minutesElapsed < 10 ?
				//		'0'+minutesElapsed : minutesElapsed) ) ;
				console.log(elapsedTime);
				if(elapsedTime === "0:00")
				{
					jQuery.blockUI({ 
						theme:     true, 
						message:  'Start and End time should not be same', 
						timeout:   2000 
					});
					$("#endTime").val("");
				} else if(minutesElapsed > 15)
				{
					jQuery.blockUI({ 
						theme:     true, 
						message:  'End Time should not be greater than 15 minutes', 
						timeout:   2000 
					});
					$("#endTime").val("");
				}
			}

			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}				
			function loadValues() {
			 <%		
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					String currentDate					=	sdf1.format(resultdate);
					if(request.getAttribute("donorBean") != null && !request.getAttribute("donorBean").equals("")) {
						donorBean = (DonorRegTbl)request.getAttribute("donorBean");
						String fName	=	"";
						String lName	=	"";
						String donorId	=	"";
						String predonorId	=	"";
						String dnrId = "";
						String age="";
						String gender="";
						String bloodGroup="";
						String first="";
						String first1="";
						String first2="";
						String last="";
						String last1="";
						String last2="";
						if(user!=null && user.getEmpDetailsTbl()!=null){ %>
							document.getElementById("collectedBy").value		=	'<%=util.getDoctorFullName(user.getEmpDetailsTbl())%>';
							document.getElementById("collectedById").value		=	'<%=user.getEmpDetailsTbl().getEmployeeId()%>';
					<%	}
					    if(donorBean!=null){
						    if(donorBean.getDonorId()!=null){ %>
								document.getElementById("dnrId").innerHTML		=	'<%=donorBean.getDonorId()%>';
								document.getElementById("donorId").value		=	'<%=donorBean.getDonorId()%>';
						<%  } if(donorBean.getFirstName()!=null&&!donorBean.getFirstName().equals("")){ 
								fName =donorBean.getFirstName();
								first=fName.substring(0,1).toUpperCase();
								first1=fName.substring(1);
								first2=first+first1;
							}if(donorBean.getLastName()!=null&&!donorBean.getLastName().equals("")){ 
								lName =donorBean.getLastName();
								last=lName.substring(0,1).toUpperCase();
								last1=lName.substring(1);
								last2=last+last1;
							}%>
							document.getElementById("dnrName").innerHTML		=	'<%=first2+"  "+last2%>';
						<% 	if(donorBean.getDob()!=null){
								SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	%>		
								document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdfDate2.format(donorBean.getDob()))%>';
						<%	}if(donorBean.getMasterGenderTbl()!=null){%>
								document.getElementById("gender").innerHTML		=	'<%=donorBean.getMasterGenderTbl().getGenderDesc()%>';
						<%  }if(donorBean.getMasterBloodGroupTbl()!=null){%>
								document.getElementById("bloodgroup").innerHTML		=	'<%=donorBean.getMasterBloodGroupTbl().getBloodGroupDesc()%>';
								$("select[name='bloodGrpType'] option[value='<%=donorBean.getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("selected", true);
						<%	}else{%>
								$("select[name='bloodGrpType'] option[value='']").attr("disabled", true);
						<%  }if(donorBean.getDonorImage()!= null) {
								byte[] patIdCardImage;
								patIdCardImage=Base64.encodeBase64(donorBean.getDonorImage());%>
								document.getElementById('imagePath').style.display='block';
								createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			<%				} else {
								if(donorBean.getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
									document.getElementById('imagePath').style.display='block';
									photoCard.setAttribute("src", "images/femaleImage.jpeg");
			<%					} else {%>
									document.getElementById('imagePath').style.display='block';
									photoCard.setAttribute("src", "images/maleImage.jpeg");
			<%					}		
							}
						}
				 	}if(request.getAttribute("preDonorId") != null && !request.getAttribute("preDonorId").equals("")) { %>
						document.getElementById('preDonID').innerHTML='<%=request.getAttribute("preDonorId").toString()%>';
						document.getElementById('preDonorId').value='<%=request.getAttribute("preDonorId").toString()%>';
			<%	 	}if(request.getAttribute("donorRegId") != null && !request.getAttribute("donorRegId").equals("")) { %>
						document.getElementById('donorRegId').value='<%=request.getAttribute("donorRegId").toString()%>';
						donorRegistrationAndLeave();
			<%	 	}if(request.getAttribute("donationBean") != null && !request.getAttribute("donationBean").equals("")) { %>
						form = (DonationDetailsTbl)request.getAttribute("donationBean");
			
			<%      } %>
			}
	
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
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
								window.opener.oTable.fnDraw();
								window.close();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							window.opener.oTable.fnDraw();
							window.close();
						}
					});
		<%		}%>		
				loadValues();
				$('.jqte-test').jqte();
			});

			function getRejectionValidate(val){
				if(val=="yes"){ 
					document.getElementById("rejectionID").style.display	=	"table-row";
				}else{
					document.getElementById("rejectionID").style.display	=	"none";
					document.getElementById("reactionNotes").value="";
				}
			}
			
			function donorRegistrationAndLeave() {
				var queryString 	= 	"";	
				var preDonorId		= 	document.getElementById("preDonorId").value;
				var donorRegId		= 	document.getElementById("donorRegId").value;	
				queryString 		= 	queryString +"preDonorId="+preDonorId+"&donorRegId="+donorRegId;   
				MM_openBrWindow('bloodDonorAndLeaveForm.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');	  
			}
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
		function checkQuote(event) {
			if (event.keyCode == 13) { 
				event.preventDefault(); 
				return false; 
			}
		}
		</script>		
	</head>
	<body>	
	<div id="content">            
            <div id="wrapper1">
            <form id="saveForm" name="saveForm" action="donationDetailsAction.do" method="post" onkeydown="checkQuote(event)">
				<table width="100%" border="1">
					<tr width="100%">
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
										<td width="15%">Donor Name</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="dnrName" name="dnrName" ></label></strong></td>
										<td width="15%">Donor ID</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="dnrId" name="dnrId"></label></strong></td>
										<td width="20%" rowspan="4" align="right"><div style="display:none;padding-top: 6px;" id="imagePath" ><img id="photoCard" width="60" height="60"></div></td>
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
											<h3>Donation Details</h3>    
										</div>
									</td>
								</tr>
							
									<tr>
										<td align="right" > Donor Registration No.<span class="mandatory">*</span></td>
										<td><input type="text" id="donorId" name="donorId" class="input_field_medium validate[required]" maxlength="40" readonly /></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td align="right" > Unit No.<span class="mandatory">*</span></td>
										<td><input type="text" id="preDonorId" name="preDonorId"  class="input_field_medium validate[required]" maxlength="40" readonly/></td>
										<td></td>
										<td></td>
									</tr>		
									<tr>
										<td  width="25%" align="right"> Blood Group/RH Type <span class="mandatory">*</span></td>
										<td  width="25%">
										<select name="bloodGrpType" id="bloodGrpType" class="input_field_mdropdown validate[required]">
											<option  value="">Select</option>
											<% try{
												Hashtable ht=  (Hashtable)application.getAttribute("bloodGroupList");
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
												 } 
												 }catch(Exception ex){ex.printStackTrace();} %>
										</select>
										</td>
										<td></td>
										<td></td>
										<td></td>
									</tr>									
									<tr>
										<td  width="25%" align="right"> Type Of Bag <span class="mandatory">*</span></td>
										<td  width="25%">
										<select name="bagTypeId" id="bagTypeId" class="input_field_mdropdown validate[required]">
										<option  value="">Select</option>
											<% try{
													Hashtable ht 		=   util.getTypeofBloodBagList();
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
										<td></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td  width="25%" align="right"> Volume <span class="mandatory">*</span></td>
										<td  width="25%"><select name="volTypeId" id="volTypeId" class="input_field_mdropdown validate[required]">
											<% try{
													Hashtable ht 		=   util.getTypeofBloodVolList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													Integer id  = 0;
													String desc = "";
													for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString(); %>
														<option value="<%=id%>" > <%=desc%></option>
											 <%     }
											}catch(Exception ex){ex.printStackTrace();} %>
										</td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td align="right" > Lot/Batch No. </td>
										<td><input type="text" id="lotBatchNo" name="lotBatchNo" style="text-transform:capitalize;" maxlength="40"/></td>
										<td></td>
										<td></td>
									</tr>
									
									<tr>
										<td align="right" > Tube No. </td>
										<td><input type="text" id="tubeNo" name="tubeNo" style="text-transform:capitalize;" maxlength="40"/></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td align="right" > Collection Start Date <span class="mandatory">*</span> </td>
										<td><input type="text" id="collectStartDate1" name="collectStartDate1" value="<%=currentDate%>" class="input_field_medium validate[required]" readOnly/></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td align="right" >Start Time </td>
										<td><input type="text" id="startTime" name="startTime" style="text-transform:capitalize;" readonly/></td>
										<td></td>
										<td></td>
									</tr>	
										<tr>
										<td align="right" > Collection End Date  </td>
										<td><input type="text" id="collectEndDate2" name="collectEndDate2" value="<%=currentDate%>" readOnly /></td>
										</td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td align="right" >End Time </td>
										<td><input type="text" id="endTime" name="endTime" style="text-transform:capitalize;" readonly /></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td  width="25%" align="right"> Collected by<span class="mandatory">*</span> </td>
										<td><input type="text" id="collectedBy"  name ="collectedBy" class="input_field_medium validate[required]"  readonly /></td>
										<td><input type="hidden" id="collectedById"  name ="collectedById" class="input_field_medium validate[required]"  readonly /></td>
										<td></td>
									</tr>
									<tr>
										<td align="center" > Any reaction during Donation?</td>
										<td>
											<input type="radio" name="isAnyReactionDurDon" id="isAnyReactionDurDon1" value="yes" onclick="getRejectionValidate(this.value);" >YES
											<input type="radio" name="isAnyReactionDurDon"  id="isAnyReactionDurDon2" value="no" checked onclick="getRejectionValidate(this.value);" >NO
										</td>
									</tr>
									<tr id="rejectionID" style="Display:none">
										<td  width="25%" align="right"> Reaction Notes<span class="mandatory">*</span> </td>
										<td  width="25%"><select name="reactionNotes" id="reactionNotes" class="input_field_mdropdown validate[required]">
											<option  value="">Select</option>
											<% try{
													Hashtable ht 		=   util.getReactionNoteList();
													ArrayList listOfIds =	(ArrayList)ht.get("Ids");
													Integer id  = 0;
													String desc = "";
													for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString(); %>
														<option value="<%=id%>" > <%=desc%></option>
											 <%     }
											}catch(Exception ex){ex.printStackTrace();} %>
										</td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td  width="25%" align="right">Remarks </td>
										<td><textarea cols="25" rows="7" name="remarks"></textarea> </td>
									</tr>
									<tr>
										<td></td>
										<td></td>
										<td align="right">
											<input type="submit" name="save" id="save" value="Save" onClick="set('save');">
											<input type="hidden" name="status" id="status" value="Unscreened">
											<input type="hidden" name="dispatch" id="dispatch">
											<input type="hidden" name="donorRegId" id="donorRegId">
										</td>
									</tr>
							</table>
						</td>
					</tr>
				</table>
			</form>
        </div>		
	</body>