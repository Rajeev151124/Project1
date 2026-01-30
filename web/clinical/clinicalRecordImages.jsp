<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="java.text.DateFormat"%>
<% Utility util = Utility.getInstance(); 
 UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   Integer 	departId			=	user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" /> 

<html>
	<head>
    <style>
	
	 .pointerEvents{
                pointer-events:none !important;
                }
	</style>
				<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Upload Images ::..</title>
		<script language ="javaScript" src="js/timepicker.js"></script>
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">	
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/wrapr.js"></script>
<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/helper.js"></script>
<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/system.js"></script>

		<script>
		//Upload images link start here
		window.linked = false;
			async function UploadlinkLab(target) {
		    if (window.linked) return false;
		    var validatonFlag = $("#imageUploadForm").validationEngine('validate');
		    var imgbutton = document.getElementById("imageUploadSave");
		    // Disable the button after first click
			if(validatonFlag){
			    window.linked = true;
				imgbutton.disabled = true;
				console.log("episode===" + document.getElementById("episodeId").value + "===" +
		        "patId===" + document.getElementById("patientId").value + "===" +
		        "patName===" + document.getElementById("patName").innerHTML + "===" +
		        "gender===" + document.getElementById("gender").innerHTML + "===" +
		        "FullYear===" + document.getElementById("FullYear").value + "===" +
		        "abhaAddress===" + window.opener.document.getElementById("abhaAddress").innerHTML + "===" +
		        "abhaNumber===" + window.opener.document.getElementById("abhaNumber").innerHTML);
		
				if (document.getElementById("adbmM2UploadImg").disabled == false &&
		        document.getElementById('BooleanFlag').value != "true" &&
		        (window.opener.document.getElementById("abhaAddress").innerHTML != '' ||
		            window.opener.document.getElementById("abhaNumber").innerHTML != '')) {
		
		        if (document.getElementById("adbmM2UploadImg").checked == true) {
		            const records = [{
		                id: "HD" + document.getElementById("episodeId").value,
		                title: "Health Document",
		            }];
		
		            const patient = {
		                id: document.getElementById("patientId").value,
		                name: document.getElementById("patName").innerHTML,
		                gender: document.getElementById("gender").innerHTML,
		                birthYear: document.getElementById("FullYear").value,
		                abhaAddress: window.opener.document.getElementById("abhaAddress").innerHTML,
		                abhaNumber: window.opener.document.getElementById("abhaNumber").innerHTML
		            };
		
		            const link = await wrapr.linkRecord('Records for ' + formatDate(new Date()), patient, records, 'HealthDocumentRecord');
		            console.log(link);
				    window.linked = false;

		            if (link.status === false) {
		                alert("Unable to link Record");
		                if (imgbutton.disabled) {
		                	imgbutton.disabled = false;
		                }
		            }
		
		        } else {
		            const deeplink = await wrapr.deeplinkRecord(document.getElementById("mobileAppend").value);
		            if (deeplink.status === false) {
		                alert("Unable to deep link Record");
		                if (imgbutton.disabled) {
		                	imgbutton.disabled = false;
		                }
		            }
		        }
				}
				set(target);
				$("#imageUploadForm").submit();
		    }
		}

			//Upload images link end here
			
			
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
			
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 6000);
					document.imageUploadForm.dispatch.value=target;	
					$("#imageUploadForm").submit();
			}
			
			
			function loadValues() {
//alert("abc");
			/* ----------------------------Patient Banner -----------------------------*/
			<%	//departId
				String deptArr1	= "1282,1278,1010,1011,1012";//for_Age bifurcation for dept neonates and paediatrics
				String patientId 		=	"";
				String age1				=	"";
				SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
				SimpleDateFormat sdfv 	= 	new SimpleDateFormat("dd / MM / yyyy");
				String patFullName = "";
				if(request.getAttribute("episodeBean") != null) {
					epForm 				=	(EpisodeDetailsTbl) request.getAttribute("episodeBean");	%>
			<%		if(epForm.getPatientDetailsTbl()!=null) {
						String imagePath=	epForm.getPatientDetailsTbl().getPatientImagePath();		%>
//alert('<%=epForm.getPatientDetailsTbl().getPatientId()%>');
						document.getElementById("patId").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
						document.getElementById("patientId").value				=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
			<%			if(epForm.getPatientDetailsTbl().getFirstName()!=null){
							patFullName = epForm.getPatientDetailsTbl().getFirstName();
						}
						if(epForm.getPatientDetailsTbl().getLastName()!=null){
							patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getLastName();
						}%>
						
						document.getElementById("patName").innerHTML		=	'<%=patFullName%>';
			<%			if(epForm.getPatientDetailsTbl().getDob() != null) { 
							if(deptArr1.contains(departId.toString())){%>
								document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdf.format(epForm.getPatientDetailsTbl().getDob()))%>';
			<%				}else{
								String str1 = util.convertDatetoAge(sdf.format(epForm.getPatientDetailsTbl().getDob()));
								String[] splited = str1.split("\\s+");//Split the string by Spaces
								if(splited.length>=2){
									age1	=	splited[0]+" "+splited[1];
								}else {
									age1	=	"0 Yrs";
								}	%>
								
								var dateSplit= "<%=epForm.getPatientDetailsTbl().getDob()%>";
								dateSplit = dateSplit.split('-');
					//alert(dateSplit[0]);
					document.getElementById("FullYear").value		=	dateSplit[0];
													document.getElementById("years").innerHTML		=	'<%=age1%>';
								<%				}	
											} %>
					//Rahiman added code here 
					 
					<% if(epForm.getImageLinked() != null && epForm.getImageLinked()  != "true" ) { %>

					document.getElementById('BooleanFlag').value='<%=epForm.getImageLinked()%>';
					document.getElementById('adbmM2UploadImg').disabled=true;
					document.getElementById('adbmM2UploadImg').checked=true;
					<%}else{%>
					document.getElementById('BooleanFlag').value='<%=epForm.getImageLinked()%>';
					document.getElementById('adbmM2UploadImg').disabled=false;
					<%}%>
					if(document.getElementById('BooleanFlag').value =='false'){
						document.getElementById('adbmM2UploadImg').checked=false;
						document.getElementById('adbmM2UploadImg').disabled=false;
					}
					//Rahiman added code end here


<%
if(epForm.getEmpDetailsTblAdmitingDoctor() != null) { %>
							document.getElementById("admittingDoctor").innerHTML		=	'<%=epForm.getEmpDetailsTblAdmitingDoctor().getFirstName()+" "+epForm.getEmpDetailsTblAdmitingDoctor().getLastName()%>';
			<%			}
						if(epForm.getGeneratedDate()!= null) { %>
							document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfv.format(epForm.getGeneratedDate())%>';
			<%			}	%>
						document.getElementById("gender").innerHTML			=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
			<%			
						if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
							document.getElementById("bloodGroup").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
			<%			}if(epForm.getPatientDetailsTbl().getPhotoIdCard() != null) {
							byte[] patIdCardImage;
							patIdCardImage=Base64.encodeBase64(epForm.getPatientDetailsTbl().getPhotoIdCard());%>
							//document.getElementById('imagePath').style.display='block';
							createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			<%			}else{
							if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
								//document.getElementById("pic").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
								photoCard.setAttribute("src", "images/femaleImage.jpeg");
			<%				} else {%>
								photoCard.setAttribute("src", "images/maleImage.jpeg");
			<%				}
						}
					}	%>
					document.getElementById("visit").innerHTML				=	'<%=epForm.getEpisodeId()%>';
					document.getElementById("episodeId").value					=	'<%=epForm.getEpisodeId()%>';
					document.getElementById("episodeType").value					=	'<%=epForm.getEpisodeType()%>';
					var epType=document.getElementById("episodeType").value;
				<%	if(epForm!=null && epForm.getEpisodeType()!=null){%>
						if(epType=='ipd' || epType=='emg' || epType=='dac' ){
							document.getElementById("bedNameView").innerHTML			=	'<%=epForm.getBedName()%>';
							document.getElementById("nursingStationView").innerHTML		=	'<%=epForm.getNursingStationName()%>';
						<%	if(epForm.getMedDischargeDate()!= null) { %>
								document.getElementById("dischargeDate").innerHTML	=	'<%=sdfv.format(epForm.getMedDischargeDate())%>';
						<%	}	%>
						}
				<%	}
					if(epForm.getEmpDetailsTbl()!=null){%>
						document.getElementById("doctor").innerHTML				=	'<%=epForm.getEmpDetailsTbl().getFirstName()+" "+epForm.getEmpDetailsTbl().getLastName()%>';
			<%		}if(epForm.getMasterDepartmentTbl()!=null){%>
						document.getElementById("speciality").innerHTML				=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';		
			<%		}
				}%>
			} 	
			
			$(document).ready(function(){
				$("#imageUploadForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Clinical Record Images', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
						setTimeout(function()
                                { 
                                       self.close()   =        true;
                                }, 1000);
				<%	}	%>
					
				loadValues();
				document.getElementById("mobileAppend").value	=window.opener.document.getElementById('phoneNo').value;
				
				if( window.opener.document.getElementById("abhaAddress").innerHTML =='' ||  window.opener.document.getElementById("abhaNumber").innerHTML =='' ){
						document.getElementById('adbmM2UploadImg').style.display="none";
						document.getElementById('linkAbha').style.display="none";
						
					}else{
						document.getElementById('adbmM2UploadImg').style.display="inline-block";
						document.getElementById('linkAbha').style.display="inline-block";
					} 
			});
							function addFileRows() {
							var tbl = document.getElementById('fileTable');
							var lastRow = tbl.rows.length;
							var iteration = lastRow;
							var numberIteration = iteration + 1;
							var row = tbl.insertRow(lastRow);

							var cell0 = row.insertCell(0);
							var userLabel = document.createElement('span');
							userLabel.innerHTML = "Speciality ";
							var mandatorySpan = document.createElement('span');
							mandatorySpan.className = 'mandatory';
							mandatorySpan.innerHTML = '*';
							mandatorySpan.style.color = 'red'; // Set color to red
							userLabel.appendChild(mandatorySpan);
							cell0.appendChild(userLabel);

							// Create and configure the select element
							var cell1 = row.insertCell(1);
							var el12 = document.createElement('select');
							el12.name = 'userId' + iteration;
							el12.id = 'userId' + iteration;
							
							el12.onchange = function(){ validate(this.value,iteration);}
							el12.style.width = '11em'; // Set the width to 10em
							el12.className = 'input_field_medium  validate[required]';

							var objOption 	= 	document.createElement('option') ;  
							objOption.text	=	"Select"; 
							objOption.value	=	"";
							el12.options.add(objOption)
									<% 		try {
							Hashtable ht = util.getDepartmentList();
							ArrayList listOfIds = (ArrayList) ht.get("Ids");
							HashSet<String> uniqueDescriptions = new HashSet<>();

							for (int i = 0; i < listOfIds.size(); i++) {
								int id = Integer.parseInt(listOfIds.get(i).toString());
								String desc = ht.get(id).toString();

								if ("DEPARTMENT OF LABORATORY".equals(desc) || "DEPARTMENT OF RADIOLOGY".equals(desc) || "DEPARTMENT OF CARDIOLOGY".equals(desc) || "OTHERS".equals(desc)  ) {
									// Check if the description is already added
									if (uniqueDescriptions.add(desc)) {
										%>
										var objOption1 = document.createElement('option');
										objOption1.text = "<%= desc %>";
										objOption1.value = "<%= id %>";
										el12.options.add(objOption1);
										<%
											}
										}
									}
									} catch (Exception e) {
										e.printStackTrace();
										}
									%>
									cell1.appendChild(el12);
									var cell2 = row.insertCell(2);
									var el1 = document.createElement('input');
									el1.type = 'file';
									 el1.accept = '.jpg,.jpeg,.png,.pdf'; // Set accept attribute for file types
									el1.name = 'uploads[' + iteration + ']';
									el1.id = 'file' + numberIteration;
									el1.onchange = function() {
									validateSize(this); 
									showFileName(this,el1.name); 
								};
									el1.className = 'input_field_medium  validate[required]';
									cell2.appendChild(el1);
												
								function showFileName(input,name) {
							var fileNameContainer = document.createElement('div');
							
									  var fileNameContainer = document.getElementById('fileNameContainer' + numberIteration);
							if (!fileNameContainer) {
								fileNameContainer = document.createElement('div');
								fileNameContainer.id = 'fileNameContainer' + numberIteration;
								cell2.appendChild(fileNameContainer);
							}
							if (input.files.length === 0 || input.files[0].name === "") { 
								fileNameContainer.innerHTML="";
							} else {
								var fileName = input.files[0].name;
								var displayFileName = fileName;
								if (fileName.length > 16) {
								fileNameContainer.innerHTML = "Uploaded file: <strong>" + fileName + "</strong>"; 
								}
								fileNameContainer.innerHTML = "Uploaded file: <b>" + displayFileName + "</b>";
							} 
							cell2.appendChild(fileNameContainer);
						}
						var cell3 = row.insertCell(3);
						var el8 = document.createElement('img');
						el8.name = 'alDel' + iteration;
						el8.id = 'alDel' + iteration;
						el8.src="images/delete.png";
						el8.onclick = function(){deleteRecordFromTable(iteration)};
						cell3.appendChild(el8);
						document.getElementById("fileTableLength").value = lastRow;														
					}
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			    function validateSize(file) {
				var fileExtension = ['pdf','jpeg','jpg','png'];
	                    if ($.inArray($(file).val().split('.').pop().toLowerCase(), fileExtension) == -1) { //Shouldn't allow other than .jpg,.pdf,.jpeg,.png files
							alert("Only JPG,JPEG,PNG and PDF  format is allowed.");
	                       document.getElementById(file.id).value=""; 
							document.getElementById(file.id).value="";// Clean field
							document.getElementById('fileNameContainer').value="";
						}else{   
							var sizeInKB = file.files[0].size / 1024;
							var sizeLimit = 5120; 

					if (sizeInKB >= sizeLimit) {
						alert("File size should not exceed more than 5 MB");
						document.getElementById(file.id).value = "";  
					}			  
						}
				}
				     // added by anil kumar for delete the image....
						function deleteRecordFromTable(iteration) {
						var tbl = document.getElementById('fileTable');
						var rowCount = tbl.rows.length;
						// Check if the iteration is within valid bounds
						if (iteration >= 0 && iteration < rowCount) {
							// Show confirmation dialog
							var confirmation = confirm("Are you sure you want to delete this record?");
							if (confirmation) {
								tbl.deleteRow(iteration);
								document.getElementById("fileTableLength").value = rowCount - 1;
								for (var i = iteration; i < rowCount - 1; i++) {
									var rowUpdate = tbl.rows[i];
									var userIdSelect = rowUpdate.cells[1].getElementsByTagName('select')[0];
									var fileInput = rowUpdate.cells[2].getElementsByTagName('input')[0];
									var deleteButton = rowUpdate.cells[3].getElementsByTagName('img')[0];
									userIdSelect.id = 'userId' + i;
									userIdSelect.name = 'userId' + i;
									fileInput.id = 'file' + (i + 1);
									fileInput.name = 'uploads[' + i + ']';
									deleteButton.id = 'alDel' + i;
									deleteButton.setAttribute('onclick', 'deleteRecordFromTable(' + i + ');');
									var fileNameContainer = document.getElementById('fileNameContainer' + (i + 1));
									if (fileNameContainer) {
										fileNameContainer.id = 'fileNameContainer' + i;
									}
								}
							}
						} else {
							alert("Invalid row index to delete.");
						}
					}
	    function validate(){
						var inp = document.getElementById('file1');
						if(inp.files.length === 0){
							alert("Attachment required for the first column.");
							inp.focus();
							document.getElementById("imageUploadSave").disabled = false;
							return false;
						}
       }
				
		function showFileName(input) {
		var fileNameContainer = document.getElementById('fileNameContainer');
		 if (input.files.length === 0) {
			fileNameContainer.innerHTML = ""; 
		} else {
			var fileName = input.files[0].name; 
			if (fileName.length > 16) {
				fileNameContainer.innerHTML = "Uploaded file: <strong>" + fileName + "</strong>"; 
			} else {
				fileNameContainer.innerHTML = "";
			}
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
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Multiple Image Upload</h3>    
				</div>
				<table width="100%" style="display:none;">
					<tr>
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
										<td width="10%">Patient Name</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%">:&nbsp;&nbsp;<a href="#" onclick="printPatientDetails()"><strong><label id="patId" value=""></label></strong></a></td>
										<td width="10%">Encounter ID</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
										<td rowspan="3"></td></div>
										<td width="20%" rowspan="3" align="right"><div ><img id="photoCard" width="60" height="60"></div></td>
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
										<td width="11%">Nursing Station/Bed</td>
										<td>:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong> / <strong><label id="bedNameView" value=""></label></strong></td>
										<td></td>
									</tr>
								</table>
							</div>
							<div id="patientbannerRight" class="patientbannerRight"></div>
						</td>
					</tr>
				</table>
				<form onsubmit="return validate()"   name="imageUploadForm" id="imageUploadForm" action="clinicalRecordImageAction.do" method="post" encType="multipart/form-data">
					<table cellpadding="0" cellspacing="0" border="0" width="100%">

						<tr><td align="center" style="color:#ff0202; font-weight:700;font-size: 13px;"><h5>* Only JPG,JPEG,PNG and PDF files are allowed to upload and Max per file size is 5MB.</h5></td></tr>
						<tr>
							<td colspan="2">
								<table id="fileTable" name="fileTable" width="100%" border="0">
									<tr>
											<td width="10%" align="left">Speciality <span class="mandatory">*</span></td>
											<td width="10%" align="left">
											<select class="input_field_mdropdown validate[required]" id="userId0" name="userId0">
											<option value="">Select</option>
											<% 				try {
										Hashtable ht		=	util.getDepartmentList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										int deptId			=	0;
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
                                                if(desc.equals("DEPARTMENT OF LABORATORY") ){%>
												<option value="<%=id%>"><%=desc%></option>
                                               <%}else if(desc.equals("DEPARTMENT OF RADIOLOGY")){%>
												<option value="<%=id%>"><%=desc%></option>
												<%} else if(desc.equals("DEPARTMENT OF CARDIOLOGY")){%>
                                                <option value="<%=id%>"><%=desc%></option>
												<%}else if(desc.equals("OTHERS")){%>
                                                <option value="<%=id%>"><%=desc%></option>
												<%}

%>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}  %>
											</select> </td>
										<td>
									<input id="file1" accept=".jpg, .jpeg, .png, .pdf"   type="file" name="uploads[0]" onchange="validateSize(this); showFileName(this)"  value=""/>
									<span style="margin-right: 60px;"></span> <!-- Adding space -->
									<input type="button" id="add" name="add" value="Add Files" onclick="addFileRows()"/>
									<div id="fileNameContainer"></div> 
									</td>
									</tr>
								</table>
								<input type="hidden" id="fileTableLength" name="fileTableLength" />
							</td>
						</tr>
						
						<tr>
							<td align="right" colspan="2"> 
								<!-- Abdm Check box start here -->
								<input type="checkbox" name="adbmM2UploadImg" id="adbmM2UploadImg" ><lable id="linkAbha">Link with ABHA</lable>
								<!-- Abdm Check box end here -->
								<input type="button" name="imageUploadSave" id="imageUploadSave"   class="addPointerEvents" value="Save" onclick="UploadlinkLab('multipleImageSave');"/>  								<input type="submit" name="restart" id="restart" value="Reset" onclick="restartPage()" />
								<input type="hidden" name="patientId" id="patientId"/>
								<input type="hidden" name="episodeId" id="episodeId"/>
								 <input type="hidden" id="mobileAppend" name="mobileAppend" value="">
								<input type="hidden" name="episodeType" id="episodeType"/>
								<input type="hidden" name="FullYear" id="FullYear"/>
								<input type="hidden" name="BooleanFlag" id="BooleanFlag"/>
								<input type="hidden" name="dispatch" id="dispatch"/>
							</td>
						</tr>
					</table>
				</form>
			</div>
	    </div>
	</body>
</html>

