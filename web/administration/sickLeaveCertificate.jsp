<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="com.cgsl.neura.bean.SickLeaveCertificateTbl"%>
<%@page import="com.cgsl.neura.bean.SickLeaveCertificateItemTbl"%>
<%@page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl" %>
<% SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy"); %>
<jsp:useBean id="form2" class="com.cgsl.neura.bean.SickLeaveCertificateTbl" scope="page" />
<jsp:useBean id="form" class="com.cgsl.neura.bean.SickLeaveCertificateItemTbl" scope="page" />

<%	TokenProcessor tp		=	TokenProcessor.getInstance();	
	tp.saveToken(request);
	HrUtility util = HrUtility.getInstance(); 
	Utility util1			= 	Utility.getInstance();
	SimpleDateFormat sdf1   =   new SimpleDateFormat("dd/MM/yyyy");
	//SimpleDateFormat sdf2	=	new SimpleDateFormat(util1.getDateFormat());
	SimpleDateFormat sdf3   =   new SimpleDateFormat("MMM/yyyy");
	Date date				=	new Date();
	int selectedLoc=0;
	String desgination ="";
	ArrayList list	=	new ArrayList();
	HttpSession session1				=	request.getSession(false);
UserProfilesTbl user			=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
String genBy					="";
if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
					//genBy						=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
				}
				if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
					genBy						=	genBy+" "+user.getEmpDetailsTbl().getLastName();
				}
				if(user.getEmpDetailsTbl()!=null && user!=null && user.getEmpDetailsTbl().getDesigation()!=null){
					desgination=user.getEmpDetailsTbl().getDesigation().trim();
				}
				 if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											
											 
										  }
				
%>



	<head>
	<style>
		.headerImg{
			width:100%;
		}
		.headerImg td img{
			width:100%;
			height:150px;
		}
		.inputFeild input{
			min-width:150px;
			border:0 !important;
			border-bottom:1px solid #000000 !important;
			padding-left:10px !important;
			margin-bottom:5px !important;
			box-shadow:unset !important;
			border-radius:0 !important;
		}
		.pointerEvents{
                pointer-events:none !important;
                }
</style>
<script src="autocompleteManager/jquery-ui.js"></script>
<script src="autocompleteManager/momentCGSLm2.js"></script>
  <link rel="stylesheet" href="autocompleteManager/jquery-ui.css">
		<script type="text/javascript">	
		
		function set(target) {
			var status=	$('#lettersForm').validationEngine('validate');
			if(status){
				$('.addPointerEvents').addClass('pointerEvents');
				
				document.lettersForm.dispatch.value=target;
				
				 setTimeout(function () {
					$('.addPointerEvents').removeClass('pointerEvents');
				}, 3000);
				
			}
		}
		console.log('<%=genBy%>');
		function resetServiceValues(){
			document.getElementById("employeeId").value="";
			document.getElementById("patName").value="";
			document.getElementById("episodeId").value="";
			document.getElementById("employeeId").readOnly=false;
			location.reload();
		}	
		var catValueDesc='sickLeaveCertificate';
		function validateSericeAssign(patientCatId,patId){
				var patientEntCatId="";
				patientEntCatId = patientCatId;
				//alert(patientEntCatId);
				//alert(patientEntCatId.value!="null" && patientEntCatId.value!="" );
				if(patientEntCatId.value!="null" && patientEntCatId.value!=""){
						$.ajax({
								type: "POST",
								url: "ajaxAction.do?dispatch=checkWeatherPatientIsEligibleTheTransaction&patientEntCatId="+patientEntCatId+"&entScreenMapCode="+catValueDesc+"&patId="+patId,
								dataType:"json",
								success: function(data){
									if(data.Messages.length){
										$.each(data.Messages, function(i,data){
											transApproved=data.transApproved;
											if(transApproved=="transApproved" ){
											//Sucuess
											selectLetter1();
											document.getElementById('tr1').style.display='table-row';
											}else{
												alert('Employee is not eligible for this service');
												document.getElementById('employeeId').value="";
												document.getElementById('episodeId').value="";
												document.getElementById('patName').value="";
												resetServiceValues();
												return false;
											}
										});
									}else{
										alert('Employee is not eligible for this service');
										document.getElementById('tr1').style.display='';
										document.getElementById('t1').style.display='';
										document.getElementById('t2').style.display='';
										document.getElementById('employeeId').value="";
										document.getElementById('episodeId').value="";
										document.getElementById('patName').value="";
										resetServiceValues();
										return false;
									}
								}
									});
							
			}else{
				alert("Category Not Mapped")
			}
		}
	function getMaterialIdFromMaterialSFS(id,name,gender,age,catId){
		//validateSericeAssign(catId,id);
			//alert("good======"+id);
			if(id!=null){
				$(" #employeeId").val(id);
				$(" #patName").val(name );
				$(" #age").val( age+" / "+gender );
				$(" #sickLeaveFrom").val('');
			}
		}
		var dateString='';
function getMaterialIdFromMaterialSFS2(date){
	document.getElementById("disease").value="";
	document.getElementById("remarks").value="";
			if(date!=null && date!=""){	    
			$("#sickLeaveFrom").datepicker("disable");			
            $("#sickLeaveFrom").val(date);
            $("#sickLeaveFromHid").val(date);
			$("#sickLeaveFrom").css("color", "Black"); 
			var date2= $("#sickLeaveFrom").datepicker("getDate");				
			date2.setDate(date2.getDate()+1);
			 dateString = moment(date2).format('DD/MM/YYYY');
			$("#sickLeaveFrom").val(dateString);
			$("#sickLeaveFromHid").val(dateString);
			}
		
			document.getElementById("sickLeaveFrom1").value=dateString;
				
		}
	
		
	$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#employeeId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForCertificates",
					open: function(event, ui) {
						
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
					//	alert("hehskjfh"+ui.item.name);
						
						$(" #employeeId").val( ui.item.id );												
						document.getElementById("employeeId").readOnly=true;
						$(" #patName").val( ui.item.name );
						$(" #age").val( ui.item.genderAgeDesc );
						//validateSericeAssign(ui.item.patientEntCatIdVal);
						
						document.getElementById('t1').style.display="table";
						document.getElementById('t2').style.display="table";
						document.getElementById('tr1').style.display="table-row";
					//call();
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("employeeId").value='';													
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
					.append( "<a>" + item.id + "-" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
				
	});
		function loadValues() {
		
			<% 	if(request.getAttribute("employeelist")!=null){
			form =(SickLeaveCertificateItemTbl)request.getAttribute("employeelist");
			//System.out.println("651352464"+form.getSickLeaveCertificateTbl().getPatName());
			System.out.println("651352464"+form.getRestFor());
			if(form.getSickLeaveCertificateTbl().getSlcId()!=null&&form!=null){%>
			document.getElementById("slcId").value='<%=form.getSickLeaveCertificateTbl().getSlcId()%>';	
			document.getElementById("slcItemId").value='<%=form.getSlcItemId()%>';	
			<%}else{%>
			document.getElementById("slcId").value=''
			<%}
			if(form.getSickLeaveCertificateTbl().getPatName()!=null&&form!=null){
				String ss=form.getSickLeaveCertificateTbl().getPatName().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
							%>
							var notes= '<%=ss%>';
							var ss2="'";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
						 while(notes.indexOf('<br/>') != -1){
							 notes = notes.replace('<br/>','\n' );
						   
						 }
			document.getElementById("patName").value=notes;		
			<%}else{%>
			document.getElementById("patName").value=''
			<%}if(form.getSickLeaveCertificateTbl().getEmployeeId()!=null&&form!=null){%>
			document.getElementById("employeeId").value='<%=form.getSickLeaveCertificateTbl().getEmployeeId()%>';		
			<%}else{%>
			document.getElementById("employeeId").value=''
			<%}if(form.getRemarks()!=null&&form!=null){
					String ss=form.getRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
							%>
							var notes= '<%=ss%>';
							var ss2="'";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
						 while(notes.indexOf('<br/>') != -1){
							 notes = notes.replace('<br/>','\n' );
						   
						 }
			document.getElementById("remarks").value=notes;						
			<%}else{%>
			document.getElementById("remarks").value=''
			<%}if(form.getDate()!=null&&form!=null){%>
			document.getElementById("date").value='<%=sdf1.format(form.getDate())%>';		
			<%}else{%>
			document.getElementById("date").value=''
			<%}if(form.getDisease()!=null&&form!=null){
				String ss=form.getDisease().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
							%>
							var notes= '<%=ss%>';
							var ss2="'";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
						 while(notes.indexOf('<br/>') != -1){
							 notes = notes.replace('<br/>','\n' );
						   
						 }
			document.getElementById("disease").value=notes;		
			<%}else{%>
			document.getElementById("disease").value=''
			<%}if(form.getSickLeaveCertificateTbl().getAge()!=null&&form!=null){%>
			document.getElementById("age").value='<%=form.getSickLeaveCertificateTbl().getAge()%>';		
			<%}else{%>
			document.getElementById("age").value=''
			<%}if(form.getSickLeaveFrom()!=null&&form!=null){%>
			document.getElementById("sickLeaveFrom").value='<%=sdf1.format(form.getSickLeaveFrom())%>';		
			<%}else{%>
			document.getElementById("sickLeaveFrom").value=''
			<%}if(form.getSickLeaveTo()!=null&&form!=null){%>
			document.getElementById("sickLeaveTo").value='<%=sdf1.format(form.getSickLeaveTo())%>';		
			<%}else{%>
			document.getElementById("sickLeaveTo").value=''
			<%}if(form.getDoctorName()!=null&&form!=null){
				String ss=form.getDoctorName().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
							%>
							var notes= '<%=ss%>';
							var ss2="'";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
						 while(notes.indexOf('<br/>') != -1){
							 notes = notes.replace('<br/>','\n' );
						   
						 }
			document.getElementById("doctorName").value=notes;		
			<%}else{%>
			document.getElementById("doctorName").value=''
			<%}if(form.getRestFor()!=null&&form!=null){%>
			document.getElementById("days").value='<%=form.getRestFor()%>';		
			<%}else{%>
			document.getElementById("days").value=''
			<%}if(form.getDesignation()!=null&&form!=null){
				String ss=form.getDesignation().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
							%>
							var notes= '<%=ss%>';
							var ss2="'";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
						 while(notes.indexOf('<br/>') != -1){
							 notes = notes.replace('<br/>','\n' );
						   
						 }
			document.getElementById("designation").value=notes;		
			<%}else{%>
			document.getElementById("designation").value=''
			<%}}%>
			
			}
		function printFile(id,itemId){
			window.open('sickLeaveCertificatePrint.jsp?slcId='+id+'&slcItemId='+itemId,'123','scrollbars=yes,width=750,height=900');
					
		}
		function MM_openBrWindow1(theURL,winName,features) {                                 
                                 window.open(theURL,winName,features);                                         
                    }
				function openPrintPage(){	
						window.open('CertificateSFS.jsp','check1','width=600,height=500,left=600,top=50,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
	}
		function  selectLetter1() {
				employeeId = document.getElementById("employeeId").value ;
				if(employeeId){
					//alert("149");
					$.ajax({
									type: "POST",
									url: "ajaxAction.do?dispatch=getEncounterDetails&patientId="+employeeId,									
									success: function(str){
										//alert(str);
										if(str!=null && str.length>0){
											
											var splitDetai=str.split("@");
											var epId =splitDetai[0];
											//alert(epId);
											document.getElementById('episodeId').value= epId;
											
											var	patName =splitDetai[1];
										//	document.getElementById('patName').value=patName;
										
											var generatedDate=splitDetai[2];
											//document.getElementById('generatedDate').value=generatedDate;
										
										}
									}
							});
				}else{
					//alert("181");
					$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getEncounterDetailsWithType&patientId="+employeeId,									
					success: function(str){
						//alert(str);
						if(str!=null && str.length>0){
							
							var splitDetai=str.split("@");
							var epId =splitDetai[0];
							document.lettersForm.episodeId.value= epId;
							
							var	patName =splitDetai[1];
							//document.getElementById('patName').value=patName;
							var	epty =splitDetai[2];
							document.getElementById('epdType').value=epty;
						}
					}
				});
				
				/* $.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getMedDischargeDetails&patientId="+employeeId,									
					success: function(str){
						//alert(str);
						if(str!=null && str.length>0){
							
						//	var splitDetai=str.split("@");
							
						document.getElementById('deathType').value=str;
						}else{
							
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Previous Encounter Details', 
								message:  'No Previous Encounter For This Patient', 
								timeout:   2000 
							});
						
						}
					}
				}); */
				}
				var d11 ="";
					$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getPatientDiagnosis&patientId="+employeeId,dataType:"json",							success: function(data){
							//alert("602"+JSON.stringify(data));
							if(data.Messages.length){
								$.each(data.Messages, function(i,data){
									if(data!=""){
										if(data.description!=""){
											if(d11==""){
												d11	=	data.description;
												//alert(d11);
											}else{
												d11	=	d11+","+data.description;
											}
										}
									}
								});
								if(d11!=""){
									//document.getElementById("disease").value	=	d11;
								}else{
									//document.getElementById("disease").value	=	"NKA";
								}
							}
						}
					}); //end of ajax method
			}	//end of selectLetter1 function
			
			window.onresize = function() {document.location.reload(true);} 
		$(function() {
					$('#date3').datepicker({ 
						maxDate: new Date,
						dateFormat: 'dd/mm/yy',
					});
					$('#sickLeaveFrom').datepicker({ 
						maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						changeMonth: true,
						changeYear: true,
						onSelect: function () {
              myfunc();
      			}
					});
					$('#sickLeaveTo').datepicker({ 
						//maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						changeMonth: true,
						changeYear: true,
						onSelect: function () {
              myfunc();
      			}
					});
					$('#resumeFrom').datepicker({ 
						
						dateFormat: 'dd/mm/yy',
						changeMonth: true,
						changeYear: true
					});
		});
		function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			$(document).ready(function() {
				$("#date").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#lettersForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
					<%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' SICK LEAVE CERTIFICATE', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
					<%}%>
					<%if(request.getAttribute("slct") != null && request.getAttribute("slcItemId")!= null){
					String slcId = (String)request.getAttribute("slct");
					String slcItemId = (String)request.getAttribute("slcItemId");
					%>
				printFile('<%=slcId%>','<%=slcItemId%>')
				<%}%>
				loadValues()
			});
			
				   
      var id="";
       function myfunc(){
       var start= $("#sickLeaveFrom").datepicker("getDate");
    	var end= $("#sickLeaveTo").datepicker("getDate");
		if(start!=null && end!=null){
   		days = (end- start) / (1000 * 60 * 60 * 24);     
		$(" #days").val(Math.round(days+1));}
	   //alert(start+"------"+end);
	    var employeeId2 = document.getElementById("employeeId").value ;
		var fromdate = document.getElementById("sickLeaveFrom").value ;
		var todate = document.getElementById("sickLeaveTo").value ;
		//alert(todate);
		
	   $.ajax({
					type: "GET",
					url: "clinicalRecordAjaxAction.do?dispatch=getPreviousDates&patId="+employeeId2+"&start="+fromdate+"&end="+todate,
					dataType:"json",
					success: function(data){	            				
						if(data.userDetails.length){
							
							$.each(data.userDetails, function(i,data){								
									//alert("65454654");
										id=data.slcId;
										
										jQuery.blockUI({ 
							theme:     true, 
							title:    ' SICK LEAVE CERTIFICATE', 
							message:  'Sickness Already Done For These Patient In These Dates', 
							timeout:   2000 
						});
									
										document.getElementById("sickLeaveFrom").value ='';
										document.getElementById("sickLeaveTo").value ='';	 
										if(document.getElementById("sickLeaveFrom1").value!=""){
											document.getElementById("sickLeaveFrom").value=document.getElementById("sickLeaveFrom1").value;
										}
							});
							
						}
						
					}
					
				});
		
	   
       }
	  function blockSpecialChars(event) {
    if (event.key === '<' || event.key === '>') {
        event.preventDefault();
    }
}
document.addEventListener('keydown', blockSpecialChars);

document.addEventListener('paste', function(event) {
    var pastedText = event.clipboardData.getData('text');
    
    if (pastedText.includes('<') || pastedText.includes('>')) {
        event.preventDefault();
        //alert("Pasting < and > is not allowed!");
    }
});
document.addEventListener('keydown', checkQuote);

		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
				<h3>Sick Leave Certificates</h3>
				</div>
				<form id="lettersForm" name="lettersForm" action="sickLeaveCertificateAction.do" method="post">
					<div id="container">
						<div>
							<table >
								<tbody>
									<tr>
									<td>Patient Id</td>
									<td><input type="text" class="validate[required]" name="employeeId" id="employeeId" readonly /></td>
									<%if(request.getAttribute("employeelist")==null){%>
									<td><input type="button" id="substitute" name="substitute" value="..."  onClick="openPrintPage();"/></td><%} %>
										<td><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/></td>
										
									</tr>
									<table  width="100%" class="headerImg">
				<tr>
				
				</tr>
				<tr id="tr1" style="display"><td><h4 align = 'center'><u>MEDICAL CERTIFICATE</u></h4></td></tr>
				</table>
				<table width="100%" id="t1" >
					<tr>
					<td align = 'left'><input type="text" id="episodeId" name="episodeId" style="display:none" /></td>
					<td align = 'right' class="inputFeild">Date:-    <input placeholder="DD/MM/YYYY" class="term input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" type="text" readOnly id="date" name="date" /></td></tr>
					</tr>
					</table>
					<table width="100%" id="t2" style="display">
					
						<tr align="right" class="inputFeild">
							
							<td colspan="2"  style="padding-top:15px;" align="left">THIS IS CERTIFIED THAT MR./MRS./MS./MASTER<input type="text" id="patName" style="width: 350px;" readOnly name="patName" class="term input_field_medium validate[required]" />AGE/SEX<input type="text" id="age" name="age" readOnly class="term input_field_medium validate[required]" /><br>IS / WAS SUFFERING FROM<input type="text" id="disease" style="width: 650px;" onkeypress="return checkQuote();" maxlength='500'; name ="disease" class="term input_field_medium validate[required]"/>.<br>HE/SHE IS /WAS UNABLE TO ATTEND DUTY FROM 
							<input type="text" id ="sickLeaveFrom" name="sickLeaveFrom" readonly class="term input_field_medium validate[required,custom[custdate]] text-input datepicker" onchange="place();" placeholder="From Date"/>TO<input type="text"  readonly id ="sickLeaveTo" name ="sickLeaveTo" class="term input_field_medium validate[required,custom[custdate],future[#sickLeaveFrom]] text-input datepicker" onchange="place();" placeholder="To Date" />.<br>HE/SHE IS ADVISED (COMPLETE) REST FOR<input type="text" id="days"  readonly name="days" style="width: 30px;" class="input_field_medium validate[custom[integer],maxSize[3]]"/>DAYS.</td>
							</tr>
							
							<tr>
							<tr><td></td></tr>
							<tr><td></td></tr>
							<tr><td></td></tr>
							<tr><td></td></tr>
							<tr><td></td></tr>
							<tr><td></td></tr>
							<tr><td></td></tr>
							<tr><td></td></tr>
							<td align = 'left' class="inputFeild">Remarks <input  type="text" id="remarks" name="remarks" onkeypress="return checkQuote();" /></td></tr>
						<tr><tr>
									<tr align="left" class="inputFeild" style="display:none"><td align ="left" style="padding-top:70px;">Dated:</td><td align = "center" width="40%" style="padding-top:70px;"><b>YOUR'S SINCERELY</b></td></tr>
								</tr></tr>
								</table>
								
								<div align="left">
								<table>
								
								<tr><tr align="left" class="inputFeild"><td align = "left" width="40%" style="padding-top:40px;">NAME DR.<input type="text" id="doctorName"  style="width: 350px;" value="<%=genBy%>"name ="doctorName" class="term input_field_medium validate[required]" /></td></tr>
									<tr align="left" class="inputFeild"><td align = "left" width="40%">DESIGNATION<input type="text" id="designation"  style="width: 350px;" value="<%=desgination%>" name ="designation" onkeypress="return checkQuote();"/></td></tr>
									
									<% if(selectedLoc==1001121){%>
										<tr align="left" class="inputFeild"><td align = "left" width="40%" style="padding-top:20px;"><b><%=util1.getHospitalFullName()%></b></td></tr>
										<% }else if(selectedLoc==10043434 || selectedLoc==1045405){%>
										<tr align="left" class="inputFeild"><td align = "left" width="40%" style="padding-top:20px;"><b><%=util1.getHospitalFullName()%></b></td></tr>
										<%}%>
									</table></div>
									<table>
									<tr align="left" class="inputFeild"><td></td><td align = "center" width="40%" ><b></b></td></tr>
								</tr>
						<tr>
							<td  align="left">
							<td></td>
									
								<%if(request.getAttribute("employeelist")==null){%>
								<input name="save" type="submit" id="save" style="background: #51fd26d4;" value="Save" class="addPointerEvents" onclick="set('sickLeaveCertificate');"/> 
							<%}else{%>
							<input name="save" type="submit" id="save" value="Approve" style="background: #51fd26d4;" class="addPointerEvents"onclick="set('sickLeaveCertificateForItem');"/>
							<script>
						var id2   ="";
						var count =0;
						document.getElementById("patClear").style="display:none";
							var ss4 = '<%=form.getSlcItemId()%>';
							var slcIds ='<%=form.getSickLeaveCertificateTbl().getSlcId()%>';
								//alert(slcIds);
								$.ajax({
					type: "GET",
					url: "clinicalRecordAjaxAction.do?dispatch=getSickIdsForApprovel&sickItemId="+ss4+"&slcId="+slcIds,
					dataType:"json",
					success: function(data){	            				
						if(data.userDetails.length){
							
							$.each(data.userDetails, function(i,data){								
									startDate=data.sickLeaveFrom;		
									 EndDate=data.sickLeaveTo;
										id2=data.slcId;
										count=data.count;
										
									 
							});
							
							if(parseInt(count)>1){
							if(parseInt(id2)!=parseInt(ss4)){
							//	alert(id2+"!="+ss4);
						document.getElementById("employeeId").readOnly=true;
						$("#date").datepicker("destroy");
						$("#sickLeaveFrom").css("color", "Black");
						$("#date").attr('readonly', 'readonly');
						document.getElementById("disease").readOnly=true;
						document.getElementById("patName").readOnly=true;
						document.getElementById("age").readOnly=true;
						$("#sickLeaveFrom").datepicker("disable");
						$("#sickLeaveFrom").attr('readonly', 'readonly');
						$("#sickLeaveTo").datepicker("destroy");
						$("#sickLeaveTo").attr('readonly', 'readonly');
						document.getElementById("days").readOnly=true;
                       document.getElementById("remarks").readOnly=true;
                       					

							}else{
								$("#sickLeaveFrom").datepicker("disable");
							    $("#sickLeaveFrom").css("color", "Black");
						        $("#sickLeaveFrom").attr('readonly', 'readonly');
								// document.getElementById("remarks").readOnly=true;
								
								 document.getElementById("employeeId").readOnly=true;
								 $("#date").datepicker("destroy");
						       $("#date").attr('readonly', 'readonly');
							   document.getElementById("patName").readOnly=true;
					         	document.getElementById("age").readOnly=true;
								
							}}else{
								$("#sickLeaveFrom").datepicker("disable");
								$("#sickLeaveFrom").css("color", "Black");
						        $("#sickLeaveFrom").attr('readonly', 'readonly');
								// document.getElementById("remarks").readOnly=true;
								
								 document.getElementById("employeeId").readOnly=true;
								 $("#date").datepicker("destroy");
						       $("#date").attr('readonly', 'readonly');
							   document.getElementById("patName").readOnly=true;
					         	document.getElementById("age").readOnly=true;
								
							}
						}
						
					}
					
				});
							
							
							</script>
							<%}%>
							</td>
						</tr>
					</table>
								</tbody>
							</table>
									
						</div>
						
					</div>						
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="empLetterId" id="empLetterId"/>
					<input type="hidden" name="slcId" id="slcId"/> 
					<input type="hidden" name="slcItemId" id="slcItemId"/> 
					<input type="hidden" name="sickLeaveFrom1" id="sickLeaveFrom1"/> 
					<input type="hidden" name="sickLeaveFromHid" id="sickLeaveFromHid"/> 
					
					<input type="hidden" name="epdType" id="epdType"/>
					<input type="hidden" name="deathType" id="deathType"/>
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />

					
				</form>
			</div>
		</div>
			
	</body>