<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="com.cgsl.neura.bean.SickLeaveCertificateTbl"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@page import="com.cgsl.neura.bean.FitnessCertificateTbl"%>
<%@page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<% SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy"); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.FitnessCertificateTbl" scope="page" />
<%	TokenProcessor tp		=	TokenProcessor.getInstance();	
	tp.saveToken(request);
	HrUtility util = HrUtility.getInstance(); 
	Utility util1			= 	Utility.getInstance();
	SimpleDateFormat sdf1   =   new SimpleDateFormat("dd/MM/yyyy");
	//SimpleDateFormat sdf2	=	new SimpleDateFormat(util1.getDateFormat());
	SimpleDateFormat sdf3   =   new SimpleDateFormat("MMM/yyyy");
	Date date				=	new Date();
	ArrayList list	=	new ArrayList();

HttpSession session1				=	request.getSession(false);
UserProfilesTbl user			=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
String genBy					="";
String regNo					="";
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
				if(user.getEmpDetailsTbl().getEmpRegNum()!=null && user!=null){
					regNo=user.getEmpDetailsTbl().getEmpRegNum();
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
			}.inputFeild2 input{
			min-width:30px;
			border:0 !important;
			border-bottom:1px solid #000000 !important;
			padding-left:10px !important;
			margin-bottom:5px !important;
			box-shadow:unset !important;
			border-radius:0 !important;
		}.inputFeild  textarea{
			min-width:200px;
			border:0 !important;
			border-bottom:1px solid #000000 !important;
			padding-left:10px !important;
			margin-bottom:-9px !important;
			box-shadow:unset !important;
			border-radius:0 !important;
		}
</style>
<script src="https://code.jquery.com/ui/1.12.1/jquery-ui.js"></script>
  <link rel="stylesheet" href="//code.jquery.com/ui/1.12.1/themes/base/jquery-ui.css">
		<script type="text/javascript">	
		
		function set(target) {
			document.getElementById("save").style.pointerEvents = "none";	
				document.lettersForm.dispatch.value=target;
				document.getElementById("save").style.pointerEvents = "auto";
		}
		
		function resetServiceValues(){
			document.getElementById("employeeId").value="";
			document.getElementById("patName").value="";
			document.getElementById("episodeId").value="";
			document.getElementById("employeeId").readOnly=false;
		}	
		
		var catValueDesc='sickLeaveCertificate';
		function validateSericeAssign(patientCatId){
				var patientEntCatId="";
				patientEntCatId = patientCatId;
				//alert(patientEntCatId);
				//alert(patientEntCatId.value!="null" && patientEntCatId.value!="" );
				if(patientEntCatId.value!="null" && patientEntCatId.value!="" && patientCatId!="null" && patientCatId!=""){
						$.ajax({
								type: "POST",
								url: "ajaxAction.do?dispatch=checkWeatherPatientIsEligibleTheTransaction&patientEntCatId="+patientEntCatId+"&entScreenMapCode="+catValueDesc,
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
							
			}
		}
			function loadValues() {
			<% 	if(request.getAttribute("employeelist")!=null){
			form =(FitnessCertificateTbl)request.getAttribute("employeelist");
			
			if(form.getFitnessId()!=null&&form!=null){%>
			document.getElementById("fitnessId").value='<%=form.getFitnessId()%>';
            document.getElementById("sickid").value='<%=form.getSicknessId()%>';			
			<%}else{%>
			document.getElementById("fitnessId").value=''
			<%}
			if(form.getPatName()!=null&&form!=null){%>
			document.getElementById("patName").value='<%=form.getPatName()%>';		
			<%}else{%>
			document.getElementById("patName").value=''
			<%}if(form.getEmployeeId()!=null&&form!=null){%>
			document.getElementById("employeeId").value='<%=form.getEmployeeId()%>';		
			<%}else{%>
			document.getElementById("employeeId").value=''
			<%}if(form.getDate()!=null&&form!=null){%>
			document.getElementById("date").value='<%=sdf1.format(form.getDate())%>';		
			<%}else{%>
			document.getElementById("date").value=''
			<%}if(form.getFatherName()!=null&&form!=null){%>
			document.getElementById("fatherName").value='<%=form.getFatherName()%>';		
			<%}else{%>
			//document.getElementById("fatherName").value=''
			<%}if(form.getAge()!=null&&form!=null){%>
			document.getElementById("age").value='<%=form.getAge()%>';		
			<%}else{%>
			document.getElementById("age").value=''
			<%}if(form.getPurposeOf()!=null&&form!=null){
				String ss=form.getPurposeOf().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
							%>
							var notes= '<%=ss%>';
							var ss2="'";							
						 while(notes.indexOf('>>111>>') != -1){
							 notes = notes.replace('>>111>>',ss2 );
						   
						 }
						 while(notes.indexOf('<br/>') != -1){
							 notes = notes.replace('<br/>','\n' );
						   
						 }
			document.getElementById("purposeOf").value=notes;		
			<%}else{%>
			document.getElementById("purposeOf").value=''
			<%}if(form.getMedOfficer()!=null&&form!=null){%>
			document.getElementById("medOfficer").value='<%=form.getMedOfficer()%>';		
			<%}else{%>
			document.getElementById("medOfficer").value=''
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
			<%}if(form.getRegNo()!=null&&form!=null){%>
			document.getElementById("regNo").value='<%=form.getRegNo()%>';		
			<%}else{%>
			document.getElementById("regNo").value=''
			<%}
			
			
			SickLeaveCertificateTbl sct=(SickLeaveCertificateTbl)util1.getObject("SickLeaveCertificateTbl", "slcId", form.getSicknessId().toString(), 0, 0l);
			
			if(sct!=null){
				if(sct.getSickLeaveFrom()!=null && !sct.getSickLeaveFrom().equals("")){%>
						document.getElementById("FromDate").value='<%=sdf1.format(sct.getSickLeaveFrom())%>';
			<%}else{%>
			document.getElementById("FromDate").value='';
			<%}if(sct.getSickLeaveTo()!=null && !sct.getSickLeaveTo().equals("")){%>
			document.getElementById("toDate").value='<%=sdf1.format(sct.getSickLeaveTo())%>';		
			<%}else{%>
			document.getElementById("toDate").value='';
			<%}if(sct.getRestFor()!=null && !sct.getRestFor().equals("")){%>
			//document.getElementById("days").value='<%=sct.getRestFor()%>';		
			<%}else{%>
			//document.getElementById("days").value='';
			<%}if(sct.getResumeFrom()!=null && !sct.getResumeFrom().equals("")){%>
			document.getElementById("resumeDate").value='<%=sdf1.format(sct.getResumeFrom())%>';		
			<%}else{%>
			document.getElementById("resumeDate").value='';
			<%}
			
			
			}	}
			%>
			datescomparison();
			}
			
	$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#employeeId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForEncounter",
					open: function(event, ui) {
						
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						validateSericeAssign(ui.item.patientEntCatIdVal);
						$(" #employeeId").val( ui.item.id );												
						document.getElementById("employeeId").readOnly=true;
						$(" #patName").val( ui.item.name );
						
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
		function printFile(id){
			window.open('fitnessCertificatePrint.jsp?slcId='+id,'width=700,height=500,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
					
		}

function datescomparison(){

							var expdisp = $("#toDate").attr("value");
							var exFromDate = $("#FromDate").attr("value");
								
						if(expdisp!=null && expdisp!=""){
									$.ajax({
													type: "POST",
													url: "ajaxAction.do?dispatch=dataForDynCal&toDate="+expdisp,									
													success: function(finalDate){
													$('#resumeDate').datepicker('destroy');	 
													document.getElementById('resumeDate').value=finalDate;	 
													 $('#resumeDate').datepicker({ 
																	minDate: finalDate,
																	dateFormat: 'dd/mm/yy',
																	changeMonth: true,
																	changeYear: true
																});
													}
											});}
								 var expdisp=expdisp.split('/');
         var exFromDate=exFromDate.split('/');
const secondDate = new Date(expdisp[2], parseInt(expdisp[1])-1, expdisp[0]);

const   firstDate= new Date(exFromDate[2], parseInt(exFromDate[1])-1, exFromDate[0]);
console.log(secondDate);
const differenceInMilliseconds = secondDate.getTime() - firstDate.getTime();
const differenceInDays = differenceInMilliseconds / 86400000;

$(" #days").val(differenceInDays+1);	 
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
											document.getElementById('patName').value=patName;
										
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
							document.getElementById('patName').value=patName;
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
					$('#date2').datepicker({ 
						maxDate: new Date,
						dateFormat: 'dd/mm/yy',
					});
					$('#sickLeaveFrom').datepicker({ 
						maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						changeMonth: true,
						changeYear: true
					});
					$('#sickLeaveTo').datepicker({ 
						maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						changeMonth: true,
						changeYear: true
					});
					
		});
			$(document).ready(function() {
				
				$("#lettersForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
					<%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' FITNESS CERTIFICATE', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
					<%}%>
					<%if(request.getAttribute("fitnessId") != null){
					String slcId = (String)request.getAttribute("slct");%>
				printFile('<%=slcId%>')
				<%}%>
				loadValues();
datescomparison();
			});
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
				<h3>Certificates</h3>
				</div>
				<form id="lettersForm" name="lettersForm" action="searchUpdatefitnessCertificateAction.do" method="post">
					<div id="container">
						<div>
							<table >
								<tbody>
									<tr>
									<td>Patient Id</td>
									<td><input type="text" name="employeeId" id="employeeId" /></td>
										
										
									</tr>
									<table  width="100%" class="headerImg">
				<tr>
				
				</tr>
				<tr id="tr1" style="display"><td><h4 align = 'center'><u>MEDICAL CERTIFICATE OF FITNESS</u></h4></td></tr>
				</table>
				<table width="100%" id="t1" style="display">
					<tr>
					
					<td align = 'right'>Date<input placeholder="DD/MM/YYYY" class="term input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" type="text" id="date" name="date"/></td>
					</tr>
					</table>
					<table width="100%" id="t2" style="display">
					
						<tr align="right" class="inputFeild">
							
							<td colspan="2"  style="padding-top:15px;" align="left">THIS IS CERTIFIED THAT MR./MRS./MS./MASTER<input type="text" id="patName" readOnly style="width: 400px;" name="patName" />AGE/SEX
							<input type="text" id ="age" readonly name="age" /><br>WAS SUFFERING FROM <input type="text" id="purposeOf" style="width: 450px;" maxlength='500'; name ="purposeOf"   class="term input_field_medium validate[required]"/><br>HE/SHE WAS UNABLE TO ATTAEND DUTY FROM<input type="text" id ="FromDate" name="FromDate" readonly class="term input_field_medium validate[required,custom[custdate]] text-input datepicker" onchange="place();" placeholder="From Date"/>TO<input type="text"  readonly id ="toDate" name ="toDate" class="term input_field_medium validate[required,custom[custdate],future[#FromDate]] text-input datepicker" onchange="place();" placeholder="To Date" />.HE/SHE IS ADVISED (COMPLETE) REST FOR<input type="text" id="days"  readonly name="days" style="width: 30px;" class="input_field_medium validate[custom[integer],maxSize[3]]"/>DAYS.</td></tr>
           
								
							
					
					<tr><td align="left" class="inputFeild" style="padding-top:30px;" ><b>Fit to resume duty on   :  <input Style="min-width:150px;"  type="text" id ="resumeDate"  name="resumeDate" class="term input_field_medium validate[required]" /></b></td></tr>
							<tr><td align = 'left' class="inputFeild" style="padding-top:25px;">Remarks <textarea  type="text" id="remarks" name="remarks" ></textarea></td></tr>
							<tr align="left" class="inputFeild"><td></td><td align ="left" style="padding-top:70px;">Signature of Candidate</td></tr>
							<tr align="left" class="inputFeild"><td>Name of Medical Officer: Dr.<input type="text" id="medOfficer" name ="medOfficer" readOnly style="width: 300px;" value="<%=genBy%>" class="term input_field_medium validate[required]"/></td></tr>
							<tr align="left" class="inputFeild"><td  >Registration No.<input type="text" id="regNo" readOnly value="<%=regNo%>" name ="regNo"/></td></tr>
						<tr>
								<tr>
									<tr align="right" class="inputFeild"><td align ="left" style="padding-top:70px;">Dated:</td><td align = "center" width="20%" style="padding-top:70px;">Seal</td></tr>
								</tr>
							<td align="center" >
							<%if(request.getAttribute("employeelist")==null){
								form =(FitnessCertificateTbl)request.getAttribute("employeelist");%>
								<input name="save" type="submit" id="save"  style="background: #51fd26d4;" value="save" onclick="set('updateFitnessCertificate');"/>	
							<%}else{
								form =(FitnessCertificateTbl)request.getAttribute("employeelist");
								if(form.getApproveFlag()==0){%>
							<input name="save" type="submit" id="save" style="background: #51fd26d4;" value="Update" onclick="set('updateFitnessCertificate');"/>
								<%}else{%>
									
							<%	}}%>
							</td>
							<tr></tr>
							<tr></tr>
							<tr></tr>
							<tr></tr>
							<tr></tr>
						</tr>
						<tr>
						<td align="left" ><b>Note:</b> Medical certificate granted by a qualified medical practitioner holding at least M.B.B.S.<br>  Degree and 
				registered with Medical Council of India,shall only be valid.<br>  The date of issue of the medical 
					certificate should be within <b>one year</b> from the date of application</td>
						</tr>
					</table>
					<tr>
					
					
                                           
					   </tr>
								</tbody>
							</table>
									
						</div>
						
					</div>						
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="empLetterId" id="empLetterId"/>
					<input type="hidden" name="fitnessId" id="fitnessId"/> 
					<input type="hidden" name="sickid" id="sickid"/> 
					
					
					<input type="hidden" name="epdType" id="epdType"/>
					<input type="hidden" name="deathType" id="deathType"/>
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />

					
				</form>
			</div>
		</div>
			
	</body>