<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.net.InetAddress"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.DonorDetailsTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="org.hibernate.*"%>
<%@ page import="java.sql.*" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="java.net.InetAddress"%>
<jsp:useBean id="dvo" class="com.cgsl.neura.bean.DonorDetailsTbl" scope="page" />
	<style>
			#linkColor{
				color:#6A5ACD;
			}
		</style>
	<script type="text/javaScript" src="js/ajax.js"></script>
	<script type="text/javascript" src="js/validations.js"></script>
	<script>
		    function set(target){
					document.saveForm.dispatch.value=target;
			}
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
				   //beforeShowDay: $.datepicker.noWeekends,
				  /* beforeShowDay: function(day) {
						var day = day.getDay();
						if (day == 2 || day == 1) {
							return [false, "somecssclass"]
						} else {
							return [true, "someothercssclass"]
						}
					},*/
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
			function getPhotoValue(phaotoId){
				document.getElementById('photVal').value=phaotoId;
			}
			function GetValueFromICD(idval,myVal,purpose) {
				if(purpose=="famHis"){
					document.getElementById("familyHistoryID").value=idval;
					document.getElementById("familyHistory").value=myVal;
				}
				if(purpose=="proDiag"){
					document.getElementById("pDiagnosisID").value=idval;
					document.getElementById("provisionalDiagnosis").value=myVal;
				}
				if(purpose=="finDiag"){
					document.getElementById("fDiagnosisID").value=idval;
					document.getElementById("finalDiagnosis").value=myVal;
				}
				if(purpose=="drugs"){
					document.getElementById("drugsID").value=idval;
					document.getElementById("drugs").value=myVal;
				}	
				document.getElementById('diseases').value=idval;
				document.getElementById('diseases1').value=myVal;
					
			}
			function Visibility(){
				var donorTypeId=document.getElementById('donorTypeId').value;
				var gendertype=document.getElementById('gender').value;
				var donardetails=document.getElementById('donarDetails').value;
			/*	if(donorTypeId=="1001"){
				  document.getElementById('myTable1').style.display="inline";
				}else{
					document.getElementById('myTable1').style.display="none";
				} if(gendertype=="Female"){
					document.getElementById('myTable2').style.display="inline";
				}else{
					document.getElementById('myTable2').style.display="none";
				}
				alert(donardetails); */
				if(donardetails=="IP Replacement" || donardetails=="Autologus"){
					document.getElementById('MyTable3').style.display="table";
				} else {
					document.getElementById('MyTable3').style.display="none";
				}
			/*	if(donortype=="1001" && donardetails=="IPReplacement" )  {
					if(gendertype=="Female"){
						document.getElementById('myTable1').style.display="inline";
						document.getElementById('myTable2').style.display="inline";
						document.getElementById('myTable3').style.display="inline";   
					 } else{
						document.getElementById('myTable1').style.display="inline";
						document.getElementById('myTable2').style.display="none";
						document.getElementById('myTable3').style.display="inline";
					 }
				} else{
					if(donortype=="1001" && gendertype=="Female") {
						document.getElementById('myTable1').style.display="inline";
						document.getElementById('myTable2').style.display="inline";
						document.getElementById('myTable3').style.display="none";
					} else {
						if(donortype!="1001" && donardetails=="IPReplacement"  && gendertype=="Female"){
							document.getElementById('myTable1').style.display="none";
							document.getElementById('myTable2').style.display="inline";
							document.getElementById('myTable3').style.display="inline";
						} else{
							if(donortype=="1001" && donardetails!="IPReplacement"  && gendertype!="Female"){
								document.getElementById('myTable1').style.display="inline";
								document.getElementById('myTable2').style.display="none";
								document.getElementById('myTable3').style.display="none";
							} else {
								if(donortype!="1001" && donardetails!="IPReplacement"  && gendertype!="Female"){
									document.getElementById('myTable1').style.display="none";
									document.getElementById('myTable2').style.display="none";
									document.getElementById('myTable3').style.display="none";
								}
						    }
						}
					}
				} if(donortype=="1002") {
					document.getElementById('organDonarId').style.display="inline";
					document.getElementById('organDonarlabel').style.display="inline";
				} else {
					document.getElementById('organDonarId').style.display="none";
					document.getElementById('organDonarlabel').style.display="none";
				}*/
			}
			
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			
			function GetValueFromChild(myVal,myVal1,myVal2,myVal3,myVal4,myVal5,myVal6,myVal7) {
				document.saveForm.patientId.value=myVal;
				document.saveForm.patientName.value=myVal1;
				document.saveForm.episodeId.value=myVal2;
				if(myVal7 != ""){
					$("select[name='bldGrp'] option[value='"+myVal7+"']").attr("selected", true);
					$("select[name='bldGrp'] option[value!='"+myVal7+"']").attr("disabled", true);
				}else{	
				    document.saveForm.bldGrp.value="";
					$("select[name='bldGrp'] option[value!='']").attr("disabled", false);
					
				}
			}
			
			/* function GetValueFromChild(myVal,myVal1,myVal2,myVal3,myVal4){
				if(myVal4 != "" ){
					document.saveForm.patientId.value=myVal;
					document.saveForm.patientName.value=myVal1;
					document.saveForm.bldGrp.value=myVal4;
				} else {
					alert("Patient Blood Group is required");
				}
			} */
			function GetValueFromDrugs(val,val1){
			  document.saveForm.drugsId.value=val;
			  document.saveForm.drugsdesc.value=val1;
			}
			
			var wind=""; 
			function printFile(donorId){
			 // patientReport is process related Name this name should be same as given in controller print method also
			 wind = window.open("Prints/DonorReport"+donorId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			 wind.window.focus();
			}
			function closeWin(){
			  if(wind && wind.open() && !wind.closed)wind.close();
			}

			function setSpouseORFatherName(){
				var marital=document.saveForm.maritalStatus.value;
				if(marital=="Single"){
					document.saveForm.spouseName.readOnly=true;
					document.saveForm.fatherName.readOnly=false;
					document.saveForm.spouseName.value="-";
				} else{
				  	document.saveForm.spouseName.readOnly=false;
					document.saveForm.fatherName.readOnly=true;
					document.saveForm.fatherName.value="-";
				}
			}
		
			function daterestriction(){
				var donationdate=document.getElementById('dateLastDonation').value;
				var cDate = new Date();
				var fDate = new Date();
				var dateArr = donationdate.split("/");
				fDate.setFullYear(dateArr[2],dateArr[1]-1,dateArr[0]);
				if(fDate.getTime() > cDate.getTime()){
					alert("From date should not be a past date");
					document.bookbed.fromDate.value = "";
					document.bookbed.fromDate.focus();
					return false;
				}
				return true;
			}

			function agelimit(){
				var age=document.getElementById('age_yrs').value;
				var gender = document.saveForm.gender.value;
				if(gender=="Male"){
					if(age>=18 && age<=55){
						//alert(" HAI ");
					}else{
						alert(" Donor should be in age between 18-55 ");
						return false;
					}
				}
				if(gender=="Female"){
					if(age>=18 && age<=60){			
						//alert(" HAI SSS ");
					}else{
						alert(" Donor should be in age between 18-60 ");
						return false;
					}
				}
			   return true;
			}

			function donateblood(){
				var donate = document.getElementById('donatedBloodBefore1').value;
				if(document.getElementById('donatedBloodBefore1').checked){
					document.saveForm.dateLastDonation.style.display="inline";
					document.saveForm.datepic.style.display="inline";
					document.getElementById('dod').style.display="inline";
				}
				if(document.getElementById('donatedBloodBefore2').checked) {
					document.saveForm.dateLastDonation.style.display="none";
					document.saveForm.datepic.style.display="none";
					document.getElementById('dod').style.display="none";
				}
			}
			function organType(){			
				if(document.getElementById('donorTypeId').value=="1002"){					
					document.getElementById('organTypeId').disabled=false;
				}else{
					document.getElementById('organTypeId').selectedIndex = 0;
					document.getElementById('organTypeId').disabled=true;
				}
				Visibility();
			}
			
			 function maritalStatusFun(value){
				if(value=="Single"){
					document.saveForm.spouseName.disabled=true;
				}else{
					document.saveForm.spouseName.disabled=false;
				}
			}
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
			function loadValues() {
			<%	String imagePath	=	"";
				InetAddress ownIP	=	InetAddress.getLocalHost();
				String ipaddress	=	request.getServerName();//ownIP.getHostAddress();	
				int port			=	request.getLocalPort();%>
			<%	
				if(request.getAttribute("tempDonarId")!=null){
					String tempId=(String)request.getAttribute("tempDonarId");%>
					document.getElementById('tempdonarId').value='<%=tempId%>';
			<%	}
				if(request.getAttribute("donorbean")!=null) {
					Utility ut= Utility.getInstance();
					dvo	=	(DonorDetailsTbl)request.getAttribute("donorbean"); %>
					document.getElementById('firstName').value='<%=dvo.getFirstName()%>';
					document.getElementById('middleName').value='<%=dvo.getMiddleName()%>';
					document.getElementById('lastName').value='<%=dvo.getLastName()%>';
					document.getElementById('maritalStatus').value='<%=dvo.getMaritalStatus()%>';
					document.getElementById('fatherName').value='<%=dvo.getFatherName()%>';
				<%	if(dvo.getMasterDonorTypeTbl()!=null ){%>
						document.getElementById('donorTypeId').value='<%=dvo.getMasterDonorTypeTbl().getDonorTypeId()%>';
						Visibility();
				<%		if(dvo.getPatientDetailsTbl() != null ) { %>
							document.getElementById('patientId').value		=	'<%=dvo.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById('patientName').value	=	'<%=dvo.getPatientDetailsTbl().getFirstName()%>';
				<%			if(dvo.getPatientDetailsTbl().getMasterBloodGroupTbl()!=null){ %>
								$("select[name='bldGrp'] option[value='<%=dvo.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("selected", true);
								$("select[name='bldGrp'] option[value!='<%=dvo.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("disabled", true);
				<%			}
					    }		
						if(dvo.getEpisodeDetailsTbl() != null ) { %>
							document.getElementById('episodeId').value		=	'<%=dvo.getEpisodeDetailsTbl().getEpisodeId()%>';
				<%		}	%>	
					
				<%	} if(dvo.getMasterOrganTypeTbl()!=null ){%>
						document.getElementById('organTypeId').value='<%=dvo.getMasterOrganTypeTbl().getOrganTypeId()%>';
				<%	} if(dvo.getDonarDetails()!=null ){%>
						document.getElementById('donarDetails').value='<%=dvo.getDonarDetails()%>';
				<%	} if(dvo.getMasterTitleTbl()!=null ){%>
						document.getElementById('title').value='<%=dvo.getMasterTitleTbl().getTitleId()%>';
				<%	} if(dvo.getMasterBloodGroupTbl()!=null ){%>
						document.getElementById('bloodGroup').value='<%=dvo.getMasterBloodGroupTbl().getBloodGroupId()%>';
				<%	} if(dvo.getMasterGenderTbl()!=null ){%>
						document.getElementById('gender').value='<%=dvo.getMasterGenderTbl().getGenderId()%>';
				<%	} if(dvo.getMasterReligionTbl()!=null ){%>
						document.getElementById('religion').value='<%=dvo.getMasterReligionTbl().getReligionId()%>';
				<%	} if(dvo.getMasterNationalityTbl()!=null ){%>
						document.getElementById('nationality').value='<%=dvo.getMasterNationalityTbl().getNationalityId()%>';
				<%	} if(dvo.getMasterLanguageTbl()!=null ){%>
						document.getElementById('language').value='<%=dvo.getMasterLanguageTbl().getLanguageId()%>';
				<%	} if(dvo.getMasterRelationTbl()!=null ){%>
						document.getElementById('relationId').value='<%=dvo.getMasterRelationTbl().getRelationId()%>';
				<%	} if(dvo.getMasterCountryTbl()!=null ){%>
						document.getElementById('correspondenceCountry').value='<%=dvo.getMasterCountryTbl().getCountryId()%>';
				<%	} if(dvo.getMasterStateTbl()!=null ){%>
						document.getElementById('correspondenceState').value='<%=dvo.getMasterStateTbl().getStateId()%>';
				<%	} if(dvo.getSpouseName()!=null ){%>
						document.getElementById('spouseName').value='<%=dvo.getSpouseName()%>';
				<%	}if(dvo.getEmail()!=null ){%>
						document.getElementById('email').value='<%=dvo.getEmail()%>';
				<%	} if(dvo.getPhone()!=null && dvo.getPhone()!=0){%>
						document.getElementById('phone').value='<%=dvo.getPhone()%>';
				<%	}	
					String donorHis="";
					if(dvo.getDonorHistory()!=null){
						donorHis=dvo.getDonorHistory().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");
					}%>
					var donorHistory = "<%=donorHis%>";
					while(donorHistory.contains('br/>')) {
						donorHistory = donorHistory.replace('<br/>', '\n');
					}
					document.getElementById("donorHistory").value = donorHistory;
				<%	if(dvo.getHsno()!=null){%>
						document.getElementById('hsno').value='<%=dvo.getHsno()%>';
				<%	}if(dvo.getStreet()!=null ){%>
						document.getElementById('street').value='<%=dvo.getStreet()%>';
				<%	}if(dvo.getCity()!=null){%>
						document.getElementById('city').value='<%=dvo.getCity()%>';
				<%	} if(dvo.getPincode()!=null && dvo.getPincode()!=0){%>
						document.getElementById('pincode').value='<%=dvo.getPincode()%>';
				<%	}	%>
					document.getElementById('donarId').value='<%=dvo.getDonarId()%>';
					document.getElementById('tempdonarId').value='<%=dvo.getDonarId()%>';
				<%	if(dvo.getDob()!=null && !dvo.getDob().equals("") ){
						Date db = dvo.getDob();
						Utility util = Utility.getInstance();
						String dob=util.convertDateFormat(db);%>
						findAgeFromDOB('<%=dob%>','ageYear','ageMonth','ageDays','dateOfBirth');
						document.getElementById("dateOfBirth").value='<%=dob%>';
				<%	}
					if(dvo.getDonorImagePath()!=null && !dvo.getDonorImagePath().equals("")) {	%>
						document.getElementById("imagePath").innerHTML			=	'<img src="http://<%=ipaddress%>:<%=port%>/Neura/<%=dvo.getDonarId()%>/<%=dvo.getDonorImagePath()%>" alt="Photo" height="80" width="80">';
			<%		}	
		     	}	
				  %>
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
			function printTable(){
				// document.getElementById('printTable').style.visibility="hidden";
				document.getElementById('refreshTable').style.visibility="hidden";
		  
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
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine(); // for non ajax calls
			<%	if(request.getAttribute("status")!=null) {
					String status =(String)request.getAttribute("status");   %>
					$('<div></div>').appendTo('body')
                    .html('<div><h6><%=status%> <br> Do you want to print?</h6></div>')
                    .dialog({
                        modal: true, title: 'Print message', zIndex: 10000, autoOpen: true,
                        width: 'auto', resizable: false,
                        buttons: {
                            No: function () {
                                $(this).dialog("close");
                            },
							Yes: function () {
								document.saveForm.dispatch.value	=	'print';
								$("#saveForm")[0].submit();
								$(this).dialog("close");
                            }
                        },
                        close: function (event, ui) {
                            $(this).remove();
                        }
                    });
					
			 <%	} 
			    if(request.getAttribute("PrintPatientId")!=null){
					String id = request.getAttribute("PrintPatientId").toString(); %>
					printFile('<%=id%>');
		    <%	}  %>
				loadValues();
			});
			function viewHistory(){
				var value=document.getElementById('donarId').value;
				window.open('changeHistory.jsp?name=Donor ID&id='+value,'127','width=500,height=300')
			}
		</script>
	</head>
	 
	<body >
	<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Donor Registration</h3>    
            </div>
	<FORM name="saveForm" id="saveForm" action="saveDonorReg.do" method="post" enctype="multipart/form-data" >
		<table width="100%" border="0" >
  <tr>
    <td width="20%" align="right">Donor Type <span class="mandatory">*</span></td>
    <td width="35%"><select name="donorTypeId" id="donorTypeId" class="input_field_mdropdown validate[required]" onchange="organType()" >
              <option  value="">Select</option>
              <% try{
										Utility ut= Utility.getInstance();
										Hashtable ht=  (Hashtable) application.getAttribute("donorTypeList");
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0;
										String desc="";
										int doTypeId=0;
										 if(dvo.getMasterDonorTypeTbl() != null) {
											doTypeId		=	dvo.getMasterDonorTypeTbl().getDonorTypeId(); 
										}
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(id==doTypeId){ %>
              <option selected="true" value="<%=id%>" > <%=desc%></option>
              <%  	}	else {  %>
              <option value="<%=id%>" > <%=desc%></option>
              <%     }	
										 } }catch(Exception ex){ex.printStackTrace();} %>
            </select></td>
    <td width="12%" align="right">Organ Type <span class="mandatory">*</span></td>
    <td width="33%"><select disabled id="organTypeId" name="organTypeId" class="input_field_mdropdown validate[required]" >
              <option value="">Select</option>
              <% try{
										Utility ut= Utility.getInstance();
										Hashtable ht=  (Hashtable) application.getAttribute("organTypeList");
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0;
										String desc="";
										int orgnTypeId=0;
										if(dvo.getMasterOrganTypeTbl() != null) {
											orgnTypeId		=	dvo.getMasterOrganTypeTbl().getOrganTypeId(); 
										}
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(id==orgnTypeId){ %>
              <option selected="true" value="<%=id%>" > <%=desc%></option>
              <%  	}else {  %>
              <option value="<%=id%>" > <%=desc%></option>
              <%     }	
										 }}catch(Exception e){
											e.printStackTrace();
										}%>
            </select></td>
  </tr>
  <tr>
    <td align="right">Donor Details <span class="mandatory">*</span></td>
    <td><SELECT id="donarDetails" name="donarDetails" onchange="Visibility()" class="input_field_mdropdown validate[required]">
              <option value="" selected="selected">Select</option>
              <% if( dvo.getDonarDetails()!=null && dvo.getDonarDetails().equals("Voluntary")){%>
              <option value="Voluntary" selected="true">Voluntary</option>
              <option value="IP Replacement" >IP Replacement</option>
              <option value="OP Replacement" >OP Replacement</option>
              <option value="Autologus" >Autologus</option>
              <%}else if( dvo.getDonarDetails()!=null && dvo.getDonarDetails().equals("IP Replacement")){%>
              <option value="Voluntary" >Voluntary</option>
              <option value="IP Replacement" selected="true">IP Replacement</option>
              <option value="OP Replacement">OP Replacement</option>
              <option value="Autologus" >Autologus</option>
              <%}else if( dvo.getDonarDetails()!=null && dvo.getDonarDetails().equals("OP Replacement")){%>
              <option value="Voluntary" >Voluntary</option>
              <option value="IP Replacement" >IP Replacement</option>
              <option value="OP Replacement" selected="true">OP Replacement</option>
              <option value="Autologus" >Autologus</option>
              <%}else if( dvo.getDonarDetails()!=null && dvo.getDonarDetails().equals("Autologus")){%>
              <option value="Voluntary">Voluntary</option>
              <option value="IP Replacement" >IP Replacement</option>
              <option value="OP Replacement" >OP Replacement</option>
              <option value="Autologus" selected="true">Autologus</option>
              <%}else{%>
              <option value="Autologus">Autologus</option>
              <option value="IP Replacement" >IP Replacement</option>
              <option value="OP Replacement" >OP Replacement</option>
              <option value="Voluntary">Voluntary</option>
              <%}%>
            </SELECT></td>
    <td align="right">Title <span class="mandatory">*</span></td>
    <td><select name="title" id="title" onchange="setGender(this.value)"  class="input_field_mdropdown validate[required]">
              <option  value="">Select</option>
              <%   try{
									Utility ut= Utility.getInstance();
									Hashtable ht=  (Hashtable) application.getAttribute("titleList");
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									Integer id=0;
									String desc="";
									int titleId=0;
									 if(dvo.getMasterTitleTbl() != null) {
										titleId		=	dvo.getMasterTitleTbl().getTitleId(); 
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
            </select></td>
  </tr>
  <tr>
    <td align="right">Name [First <span class="mandatory">*</span> - Middle - Last <span class="mandatory">*</span>]</td>
    <td><input type="text" id="firstName" name="firstName"  size="8" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" maxlength="40" />
            - <INPUT type="text" id="middleName"  size="8" maxlength="40" name="middleName" class="input_field_medium validate[custom[onlyLetterSp],maxSize[40]]"/>
            - <input name="lastName"  size="8" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" maxlength="40" type="text" id="lastName" /></td>
    <td align="right">Blood Group<span class="mandatory">*</span></td>
    <td><select name="bloodGroup" id="bloodGroup" class="input_field_mdropdown validate[required]">
              <option  value="">Select</option>
              <% try{
									   Utility ut= Utility.getInstance();
										Hashtable ht=  (Hashtable) application.getAttribute("bloodGroupList");
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0;
										String desc="";
										int bloodGroupId=0;
										 if(dvo.getMasterBloodGroupTbl() != null) {
											bloodGroupId		=	dvo.getMasterBloodGroupTbl().getBloodGroupId(); 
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
            </select></td>
  </tr>
  <tr>
    <td align="right">Date of Birth <span class="mandatory">*</span></td>
    <td><input  type="text" id="dateOfBirth" name="dateOfBirth" onBlur="findAgeFromDOB(this.value,'ageYear','ageMonth','ageDays','dateOfBirth');"  class="input_field_medium validate[required, dateFormat[dd/mm/yyyy],maxSize[10]] text-input datepicker" maxlength="10" >
            [DD/MM/YYYY] </td>
    <td align="right">Gender <span class="mandatory">*</span></td>
    <td><select name="gender" id="gender"  class="input_field_mdropdown validate[required]" onchange="setTitle(this.value);">
              <option  value="">Select</option>
              <% try{
										Utility ut= Utility.getInstance();
										Hashtable ht=  (Hashtable) application.getAttribute("genderList");
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0;
										String desc="";
										int genderId=0;
										if(dvo.getMasterGenderTbl() != null) {
											genderId		=	dvo.getMasterGenderTbl().getGenderId(); 
										}
										for(int i=0;i<listOfIds.size();i++){
										   id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(id==genderId){ %>
              <option selected="true" value="<%=id%>" > <%=desc%></option>
              <%}	else {  %>
              <option value="<%=id%>" > <%=desc%></option>
              <% }}	
									 }catch(Exception ex){ex.printStackTrace();} %>
            </select></td>
  </tr>
  <tr>
    <td align="right">Age [ Years - Months - Days]</td>
    <td>
		<input type="text" id="ageYear" name="ageYear"  size="3" maxlength="3" onblur="findDOBFromAge(this.value,document.saveForm.ageMonth.value,document.saveForm.ageDays.value,'dateOfBirth','ageYear','ageMonth','ageDays')" class="input_field_color validate[custom[onlyNumbers],max[150]]"/> - 
		<input type="text"id="ageMonth" name="ageMonth"  size="2" maxlength="2" onBlur="findDOBFromAge(document.saveForm.ageYear.value,this.value,document.saveForm.ageDays.value,'dateOfBirth','ageYear','ageMonth','ageDays')" class="input_field_color validate[custom[onlyNumbers],max[11]]"/>  - 
		<input type="text" id="ageDays" name="ageDays" size="2" maxlength="2" onBlur="findDOBFromAge(document.saveForm.ageYear.value,document.saveForm.ageMonth.value,this.value,'dateOfBirth','ageYear','ageMonth','ageDays')"  class="input_field_color validate[custom[onlyNumbers],max[31]]"/>
	</td>
    <td align="right">Marital Status</td>
    <td><select name="maritalStatus" id="maritalStatus" onChange="maritalStatusFun(this.value)" class="input_field_mdropdown">
            <option  value="">Select</option>
            <option value="Single">Single</option>
            <option value="Married">Married</option>
            <option value="Divorced">Divorced</option>
          </select></td>
  </tr>
  <tr>
    <td align="right">Father's Name</td>
    <td><INPUT  type="text" id="fatherName"  size="20" maxlength="40" name="fatherName" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]"></td>
    <td align="right">Religion</td>
    <td><select name="religion" id="religion" class="input_field_mdropdown">
            <option  value="">Select</option>
            <% try{
									 Utility ut= Utility.getInstance();
									 Hashtable ht=  (Hashtable) application.getAttribute("religionList");
									 ArrayList listOfIds =(ArrayList) ht.get("Ids");
									 Integer id=0; String desc="";
									 int religionId=0;
									 if(dvo.getMasterReligionTbl() != null) {
										religionId		=	dvo.getMasterReligionTbl().getReligionId(); 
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
          </select></td>
  </tr>
  <tr>
    <td align="right">Spouse Name</td>
    <td><INPUT type="text" id="spouseName"  size="20" maxlength="40" name="spouseName" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]"></td>
    <td align="right">Nationality</td>
    <td><SELECT id="nationality"   name="nationality" class="input_field_mdropdown">
            <option  value="">Select</option>
            <% try{
									 Utility ut= Utility.getInstance();
									 Hashtable ht=  (Hashtable) application.getAttribute("nationalityList");
									 ArrayList listOfIds =(ArrayList)ht.get("Ids");
									 int id=0; String desc="";Byte nFlag=0;
									 int nationalityId=0;
									 if(dvo.getMasterNationalityTbl() != null) {
										nationalityId		=	dvo.getMasterNationalityTbl().getNationalityId(); 
									}
									 for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										/*if(nationalityId==0){
											nFlag = ut.getNationalityFlag(id);
										}*/									
									 if( id== nationalityId||nFlag==1){ %>
            <option selected="true" value="<%=id%>"> <%=desc%></option>
            <%  	}	else {  %>
            <option value="<%=id%>"> <%=desc%></option>
            <%     }	
									} }catch(Exception ex){ex.printStackTrace();} %>
          </SELECT></td>
  </tr>
  <tr>
    <td align="right">E-mail</td>
    <td><INPUT type="text" id="email" maxlength="30" size="20" name="email" class="input_field_medium validate[custom[email]]"></td>
    <td align="right">Language</td>
    <td><SELECT id="language" name="language" class="input_field_mdropdown">
            <option  value="">Select</option>
            <% try{
									 Utility ut= Utility.getInstance();
									 Hashtable ht=  (Hashtable) application.getAttribute("languageList");
									 ArrayList listOfIds =(ArrayList)ht.get("Ids");
									 Integer id=0; String desc="";Byte lFlag = 0;
									 int laguageId=0;
									 if(dvo.getMasterLanguageTbl() != null) {
										laguageId		=	dvo.getMasterLanguageTbl().getLanguageId(); 
									}
									 for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										/*if(laguageId==0){
											lFlag = ut.getLanguageFlag(id);
										}*/										
										if(id==laguageId || lFlag==1){ %>
            <option selected="true" value="<%=id%>"> <%=desc%></option>
            <%  	}	else {  %>
            <option value="<%=id%>"> <%=desc%></option>
            <%     }	
								  } }catch(Exception ex){ex.printStackTrace();} %>
          </SELECT></td>
  </tr>
  <tr>
	<td align="right">Mobile <span class="mandatory">*</span></td>
    <td><INPUT type="text" id="phone" name="phone" class="input_field_medium validate[required,custom[onlyNumbers], maxSize[10]]" /></td>
    <td align="right"><a id="linkColor" href="javascript:PopupCenter('webcam.htm','111',380,600); ">Capture Through WebCam </a>Photo</td>
    <td><input type="file" name="file" id="file" class="input_field_medium"/></td>
	<td ><div id="imagePath" align="center"></div></td>
  </tr>
  <tr>
    <td align="right">Donor Health History</td>
	<td colspan="3"><textarea name="donorHistory" cols="70" rows="4" id="donorHistory" maxlength="1000" style="overflow:auto"class="input_field_color validate[maxSize[10000]]"></textarea></td>
  </tr>
  <tr>
    <td colspan="4"><fieldset class="step">
										<legend>Address Details</legend>
										</fieldset></td>
  </tr>
  <tr>
    <td align="right">House No <span class="mandatory">*</span></td>
    <td><INPUT type="text" id="hsno" size="20"  maxlength="40" name="hsno" class="input_field_medium validate[required,custom[onlyAddress],maxSize[40]]"></td>
    <td align="right">Location <span class="mandatory">*</span></td>
    <td><INPUT type="text" id="street" size="20" maxlength="40" name="street" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]"></td>
  </tr>
  <tr>
    <td align="right">City <span class="mandatory">*</span></td>
    <td><INPUT type="text" id="city" size="20" maxlength="40" name="city" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]"></td>
    <td align="right">Country <span class="mandatory">*</span></td>
    <td><SELECT id="correspondenceCountry" name="correspondenceCountry" onChange="getStates(this.value,'correspondenceState')" class="input_field_mdropdown validate[required]">
                <OPTION value="">Select</OPTION>
                <% try{
											Utility ut= Utility.getInstance();
											 Hashtable ht=  (Hashtable) application.getAttribute("countryList");
											 ArrayList listOfIds =(ArrayList)ht.get("Ids");
											 Integer id=0; String desc="";int countryId=0;
											 if(dvo.getMasterCountryTbl() != null) {
												countryId		=	dvo.getMasterCountryTbl().getCountryId(); 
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
              </SELECT></td>
  </tr>
  <tr>
    <td align="right">State <span class="mandatory">*</span></td>
    <td><SELECT id="correspondenceState" name="correspondenceState" class="input_field_mdropdown validate[required]">
                <option  value="">Select</option>
                <% try{
								   Utility ut= Utility.getInstance();
									int lid				=	0;											
									if(dvo.getMasterCountryTbl() != null) {
										lid				=	dvo.getMasterCountryTbl().getCountryId();
									}
									Hashtable ht= ut.getStatesListByCountry(lid);
									ArrayList listOfIds = (ArrayList)ht.get("Ids");
									Integer id=0;
									String desc="";
									int stateId=0;
									if(dvo.getMasterStateTbl() != null) {
										stateId				=	dvo.getMasterStateTbl().getStateId();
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
              </SELECT></td>
    <td align="right">Pincode </td>
    <td><INPUT type="text" id="pincode" size=6 maxlength="6" class="input_field_medium validate[custom[onlyNumbers, minSize[6],maxSize[6]]]" name="pincode" /></td>
  </tr>
  <tr>
    <td colspan="4"><TABLE id="myTable1" width="100%" style="display:none">
        <TBODY>
          <TR align="left">
            <TH colspan="2" align="left">Blood Donor</TH>
          </TR>
          <TR >
            <TD align=right>Suffered from Diseases </TD>
            <TD ><label>
              <input class="textfield" name="diseases1" id="diseases1">
              <input name="" type="button" onclick="MM_openBrWindow('searchicdcode.jsp?purpose=0','123','scrollbars=yes,width=600,height=400')"  value="..." />
              <input type="hidden" name="diseases" id="diseases" >
              </label></TD>
          </TR>
          <TR >          
          <TD align=right>Drugs  taken from past 72 hours</TD>        
          <TD>
          <input class="textfield" name="drugsId" id="drugsId" value="<%=dvo.getDrugsId()%>">
          <input name="" type="button" onclick="MM_openBrWindow('servicesearch.jsp','123','scrollbars=yes,width=600,height=400')"  value="..." />
          <input type="hidden" name="drugsId" id="drugsId" value="<%=dvo.getDrugsId()%>"></TD>
          </TR>
          <TR >
            <TD align=right><p>Is there any History of Surgery/Blood Transfusion</p></TD>
            <TD ><%if(dvo.getPastSurgery()!=null){
							if(dvo.getPastSurgery().equals("major")){%>
              <input name="pastSurgery" type="radio" value="major" checked="true" tabIndex=0/>
              Major
              <input name="pastSurgery" type="radio" value="minor" tabIndex=1 />
              Minor
              <input name="pastSurgery" type="radio" value="bloodtransfusion" tabIndex=2 />
              BloodTransfusion
              <input name="pastSurgery" type="radio" value="na"  />
              NA
              <%}else if(dvo.getPastSurgery().equals("minor")){ %>
              <input name="pastSurgery" type="radio" value="major" tabIndex=0 />
              Major
              <input name="pastSurgery" type="radio" value="minor" checked="true"  tabIndex=1/>
              Minor
              <input name="pastSurgery" type="radio" value="bloodtransfusion" tabIndex=2  />
              BloodTransfusion
              <input name="pastSurgery" type="radio" value="na"  />
              NA
              <%}else if(dvo.getPastSurgery().equals("bloodtransfusion")){ %>
              <input name="pastSurgery" type="radio" value="major" tabIndex=0 />
              Major
              <input name="pastSurgery" type="radio" value="minor" tabIndex=1 />
              Minor
              <input name="pastSurgery" type="radio" value="bloodtransfusion" checked="true" tabIndex=2 />
              BloodTransfusion
              <input name="pastSurgery" type="radio" value="na"  />
              NA
              <%}else if(dvo.getPastSurgery().equals("na")){ %>
              <input name="pastSurgery" type="radio" value="major" tabIndex=0/>
              Major
              <input name="pastSurgery" type="radio" value="minor" tabIndex=1  />
              Minor
              <input name="pastSurgery" type="radio" value="bloodtransfusion" tabIndex=2  />
              BloodTransfusion
              <input name="pastSurgery" type="radio" value="na" checked="true"  />
              NA
              <%}else{%>
              <input name="pastSurgery" type="radio" value="major" tabIndex=0/>
              Major
              <input name="pastSurgery" type="radio" value="minor" tabIndex=1 />
              Minor
              <input name="pastSurgery" type="radio" value="bloodtransfusion" tabIndex=2 />
              BloodTransfusion
              <input name="pastSurgery" type="radio" value="na" tabIndex=3 />
              NA
              <%}}%>            </TD>
          </TR>
          <TR >
            <TD width="50%" align=right>Donated Blood Before</TD>
            <TD width="50%" ><% 	if(dvo.getDonatedBloodBefore()!=null){       
						 if(dvo.getDonatedBloodBefore().equals("1")){%>
              <input id="donatedBloodBefore1" name="donatedBloodBefore" type="radio" checked="true" value="1" onclick="donateblood()">
              Yes&nbsp;&nbsp;
              <input id="donatedBloodBefore2" name="donatedBloodBefore" type="radio" value="0" onclick="donateblood()">
              No&nbsp;
              <%}else if(dvo.getDonatedBloodBefore().equals("0")){%>
              <input  id="donatedBloodBefore1" name="donatedBloodBefore" type="radio" value="1" onclick="donateblood()">
              Yes&nbsp;&nbsp;
              <input  id="donatedBloodBefore2" name="donatedBloodBefore" type="radio" checked="true" value="0" onclick="donateblood()" >
              No&nbsp;
              <%}else{%>
              <input id="donatedBloodBefore1" name="donatedBloodBefore" type="radio" value="1" onclick="donateblood()">
              Yes&nbsp;&nbsp;
              <input id="donatedBloodBefore2" name="donatedBloodBefore" type="radio" value="0" onclick="donateblood()">
              No&nbsp;
              <%}}%>            </TD>
          </TR>
          <TR id="dod" >
            <TD align=right>Date of Donation</TD>
            <TD ><INPUT class="textfield" id="dateLastDonation"  size="11" name="dateLastDonation3333" value="" onblur="return daterestriction()">
              <a href="javascript:ShowCalendar('document.saveForm.dateLastDonation',1900,2030,'dd/mm/yyyy');"><img border="0" name="datepic" src="images/calender.jpg"></a> </TD>
          </TR>
          <TR >
            <TD width="50%" align=right>Willing  to donate blood if anybody else requires Blood ?</TD>
            <TD width="50%" ><input name="willingToDonateBlood" type="radio" value="1">
              Yes&nbsp;&nbsp;
              <input name="willingToDonateBlood" type="radio" value="0">
              No&nbsp; </TD>
          </TR>
        </TBODY>
      </TABLE></td>
  </tr>
  <tr>
    <td colspan="4"><TABLE id="myTable2" width="100%" style="display:none" >
        <TBODY>
          <TR align="left">
            <TH colspan="2" align="left">Women Donor</TH>
          </TR>
          <TR >
            <TD align=right><p>Are You Pregnant<span class="mandatory"></span></p></TD>
            <TD ><% if(dvo.getIsShePregnant()!=null){
				 if(dvo.getIsShePregnant().equals("yes")){ %>
              <input name="isShePregnant" type="radio" checked="true" value="yes" />
              Yes
              <input name="isShePregnant" type="radio" value="no" />
              No
              <input name="isShePregnant" type="radio" value="na" />
              NA
              <%}else if(dvo.getIsShePregnant().equals("no")){%>
              <input name="isShePregnant" type="radio" value="yes" />
              Yes
              <input name="isShePregnant" type="radio" checked="true" value="no" />
              No
              <input name="isShePregnant" type="radio" value="na" />
              NA
              <%}else if(dvo.getIsShePregnant().equals("na")){%>
              <input name="isShePregnant" type="radio" value="yes" />
              Yes
              <input name="isShePregnant" type="radio" value="no" />
              No
              <input name="isShePregnant" type="radio" checked="true" value="na" />
              NA
              <%}else{%>
              <input name="isShePregnant" type="radio" value="yes" />
              Yes
              <input name="isShePregnant" type="radio" value="no" />
              No
              <input name="isShePregnant" type="radio" value="na" />
              NA
              <%}}%>
            </TD>
          </TR>
          <TR >
            <TD align=right>Have you had an abortion in last three months?</TD>
            <TD ><%if(dvo.getAbortion()!=null){
				 if(dvo.getAbortion().equals("yes")){ %>
              <input name="abortion" type="radio" checked="true" value="yes" />
              Yes
              <input name="abortion" type="radio" value="no" />
              No
              <input name="abortion" type="radio" value="na" />
              NA
              <%}else if(dvo.getAbortion().equals("no")){ %>
              <input name="abortion" type="radio" value="yes" />
              Yes
              <input name="abortion" type="radio" checked="true" value="no" />
              No
              <input name="abortion" type="radio" value="na" />
              NA
              <%}else if(dvo.getAbortion().equals("na")){ %>
              <input name="abortion" type="radio" value="yes" />
              Yes
              <input name="abortion" type="radio" value="no" />
              No
              <input name="abortion" type="radio" checked="true" value="na" />
              NA
              <%}else{%>
              <input name="abortion" type="radio" value="yes" />
              Yes
              <input name="abortion" type="radio" value="no" />
              No
              <input name="abortion" type="radio" value="na" />
              NA
              <%}}%>
            </TD>
          </TR>
          <TR >
            <TD width="50%" align=right>Do you have child less than one year old?</TD>
            <TD width="50%" ><%if(dvo.getSmallChild()!=null){
			   if(dvo.getSmallChild().equals("yes")){ %>
              <input name="smallChild" type="radio" checked="true" value="yes" />
              Yes
              <input name="smallChild" type="radio" value="no" />
              No
              <input name="smallChild" type="radio" value="na" />
              NA
              <% }else if(dvo.getSmallChild().equals("no")){ %>
              <input name="smallChild" type="radio" value="yes" />
              Yes
              <input name="smallChild" type="radio" checked="true" value="no" />
              No
              <input name="smallChild" type="radio" value="na" />
              NA
              <%}else if(dvo.getSmallChild().equals("na")){ %>
              <input name="smallChild" type="radio" value="yes" />
              Yes
              <input name="smallChild" type="radio" value="no" />
              No
              <input name="smallChild" type="radio" checked="true" value="na" />
              NA
              <%}else{%>
              <input name="smallChild" type="radio" value="yes" />
              Yes
              <input name="smallChild" type="radio" value="no" />
              No
              <input name="smallChild" type="radio" value="na" />
              NA
              <%}}%>
            </TD>
          </TR>
    </table></td>
  </tr>
  <tr>
  <td colspan="4" width="100%"><TABLE id="MyTable3" width="100%" style="display:none">
			     <TBODY>
					  <TR align="left">
						<TD colspan="2" align="left"><fieldset class="step">
										<legend>IP Replacement/Autologus Donor </legend>
										</fieldset></TD>
						</TR>
						<TR >
						<TD width="20%" align=right>Patient ID<span class="mandatory">*</span></TD>
						<TD ><label>
						  <input type="text" id="patientId" name="patientId" class="input_field_medium"  readonly />
							<a href="javascript:PopupCenter('patientIPDBGSFS.jsp','111',835,650,'search'); ">
								<img border="0" src="images/icon_sfs.gif" class="icon">
							</a>
						</label></TD>
						</TR>  
				
						<TR >
						<TD align=right>Patient Name </TD>
						<TD ><input type="text" id="patientName"   name="patientName" class="input_field_medium" readOnly  /></TD>
						</TR>  
					    <TR>
						<TD align=right>Episode ID</TD>
						<TD ><input type="text"  id="episodeId"  name="episodeId" size="15" name="episodeId" readonly /></TD>
						</TR>  
				<!--	<TR >
						<TD align=right>Ward No - Bed No</TD>
						<TD ><input class="textfield" id="wdNo" disabled="disabled" size="11" name="wdNo" /> - <input class="textfield" disabled="disabled"  id="bdNo"  size="11" name="bdNo" ></TD>
						</TR>  -->

					<TR>
					   <TD align="right">Blood Group<span class="mandatory">*</span></TD>
					  <!-- <TD><input type="text" id="bldGrp"  name="bldGrp" class="input_field_medium" readOnly /></TD>-->
					    <td><select name="bldGrp" id="bldGrp" class="input_field_mdropdown validate[required]">
							  <option  value="">Select</option>
							  <% try{
									Utility ut= Utility.getInstance();
									Hashtable ht=  (Hashtable) application.getAttribute("bloodGroupList");
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									Integer id=0;
									String desc="";
									int bloodGroupId=0;
									if(dvo.getPatientDetailsTbl() != null && dvo.getPatientDetailsTbl().getMasterBloodGroupTbl()!=null) {
										bloodGroupId		=	dvo.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId(); 
									}
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==bloodGroupId){ %>
											<option selected="true" disabled="disabled" value="<%=id%>" > <%=desc%></option>
							  <%  	    }else {  %>
							                  <option value="<%=id%>" > <%=desc%></option>
							  <%        }	
									} }catch(Exception ex){ex.printStackTrace();} %>
							</select>
						</td>
					</TR>
					<TR >
						<TD align=right>Relation Ship With Patient</TD>
						<td><SELECT id="relationId" name="relationId" class="input_field_mdropdown">
								 <OPTION value="">Select</OPTION>
								<% try{
									 Utility ut= Utility.getInstance();
									 Hashtable ht=  (Hashtable) application.getAttribute("relationList");
									 ArrayList listOfIds =(ArrayList)ht.get("Ids");
									 Integer id=0; String desc="";int relationId=0;
									 if(dvo.getMasterRelationTbl() != null) {
										relationId		=	dvo.getMasterRelationTbl().getRelationId(); 
									 } 
									 for(int i=0;i<listOfIds.size();i++){
										id 			= 	Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==relationId){ %>
										   <option selected="true" value="<%=id%>"> <%=desc%></option>
										  <% }else {  %>
											  <option value="<%=id%>"> <%=desc%></option>
										  <%    }	
								   
								 } }catch(Exception ex){ex.printStackTrace();} %>	
							 </SELECT>
						</td>
					</TR>  
				</TBODY>
			</TABLE></td>
  </tr>
  <tr>
    <td colspan="4" align="right"><input type="hidden" name="donarId" id="donarId"/>
            <input type="hidden" name="tempdonarId" id="tempdonarId"/>
            <input type="hidden" name="genDate" value ="<%=dvo.getGeneratedDate()%>"/>
            <input type="hidden" name="genTime" value ="<%=dvo.getGeneratedTime()%>"/>
			<INPUT name="Print" type="submit" id="Print" value="Print" onclick="set('print')"/>
            <% String display="";
			if(request.getAttribute("buttonText")!=null){
				display=request.getAttribute("buttonText").toString();
				if(display.equals("update")){ %>
					<input name="update" type="submit" id="update" value="Update" onclick="set('donarUpdate') ;">
					<input name="reset" type="button" value="Reset" id="reset" onclick="loadValues();"/>
					<input type="button" value="View History" onClick="viewHistory()" >
			<%  } 
			}else{%>
				<INPUT name="save" type="submit" id="save" value="Save" onclick="set('donarSave');">
				<input name="reset" type="reset" value="Reset" id="reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
         <% }%>
            
            <input name="dispatch" type="hidden" id="dispatch"/>
            <input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
			<input type="hidden" id="photVal" name="photVal"/>
    &nbsp;
	</td>
  </tr>
</table>
		</FORM>
		</div>
		</div>
	</body>