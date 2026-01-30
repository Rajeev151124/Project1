<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<% SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy"); %>

<%TokenProcessor tp		=	TokenProcessor.getInstance();	
tp.saveToken(request);
HrUtility util = HrUtility.getInstance(); 
	Utility util1			= 	Utility.getInstance();
	SimpleDateFormat sdf1   =   new SimpleDateFormat("dd/MM/yyyy");
	//SimpleDateFormat sdf2	=	new SimpleDateFormat(util1.getDateFormat());
	SimpleDateFormat sdf3   =   new SimpleDateFormat("MMM/yyyy");
	Date date				=	new Date();
	ArrayList list	=	new ArrayList();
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
</style>
		<script type="text/javascript">	
		
		$(document).ready(function(){
			//
			
			$("#lettersForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});			
			
			<%if(request.getAttribute("empId")!=null){
				
				String id = request.getAttribute("empId").toString(); %>
				
				printFile1('<%=id%>');
			<%		}  %>	
			
		});
		function set(target) {
				
				document.lettersForm.dispatch.value=target;
				
		}
		function resetServiceValues(){
			document.getElementById("patientId").value="";
			document.querySelector(".clearData").value='';
			document.querySelector(".clearData1").value='';
			document.querySelector("#patientName").value='';
			
			document.getElementById("patientId").readOnly=false;
		}	
		
		function printFile1(recId){ 
		
			var wind1="";
			//wind1 = window.open("Prints/Payment"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind1 = window.open("Prints/Letters"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind1.window.focus();
		}
	
	var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
		previousValue = "";
	
	$(document).ready(function() {
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForEncounter",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						$(" #employeeIdFetch").val( ui.item.id );
						
						document.getElementById("patientId").readOnly=true;
						$(" #patName ").val( ui.item.name );
					
						//document.getElementById("teja").value	=document.getElementById("patientId").value;
						
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("patientName").value='';
							document.getElementById("patientSourceName").value='';
							document.getElementById("interPatientCategory").value='';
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
					//.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"-"+item.isMigreated+"</a>" )
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
					
					resetServiceValues()
				//	 document.getElementById("patientId").value='';
					
				};	
				
			});
			
		/* 	$(function() {
				$( "input[name=search1]" ).on( "click", function() {
 // $( "#log" ).html( $( "input:checked" ).val() + " is checked!" );
 
 if(document.getElementById('search1').checked == true){
document.getElementById('DRelated').style.display='none';
				document.getElementById('DRelated1').style.display='none';
				
 }else{
	document.getElementById('DRelated').style.display='inline-block';
					document.getElementById('DRelated1').style.display='inline-block';
 }
});
					
				
				
				
			}); */
		function printFile(epdId){

			 window.open("Prints/"+"sickLeaveCertificate"+epdId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			 window.focus();
		}
			function  selectLetter() {
				
				patientId = document.getElementById("patientId").value ;
				
		if(patientId){
			
		$.ajax({
			
									type: "POST",
									url: "ajaxAction.do?dispatch=searchPatientForEncounter&&patientId="+document.getElementById('patientId').value+"&patientName="+document.getElementById('patName').value+"&date="+document.getElementById('date').value+"&generatedDate="+document.getElementById('generatedDate').value+"&toDate="+document.getElementById('toDate').value+"&fromDate2="+document.getElementById('fromDate2').value+"&disease="+document.getElementById('disease').value,									
									success: function(str){
										alert(str);
										if(str!=null && str.length>0){
											
											var splitDetai=str.split("@");
											var epId =splitDetai[0];
											//alert(epId);
											document.getElementById('patientId').value= id;
											
										var	patName =splitDetai[1];
										document.getElementById('patientName').value=name;
										
										
							
										}
										//	printFile(document.getElementById('patientId').value);
										
									}
								});
			}
			}
		
			window.onresize = function() {document.location.reload(true);} 
$(function() {
				$('#date').datepicker({ 
				 	maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('.referDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
      changeYear: true
				});
				$('.referDate1').datepicker({ 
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
				$('#resumeFrom').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
      changeYear: true
				});
			});
			$(document).ready(function() {
				
				$( "input[name=search1]" ).on( "click", function() {
 // $( "#log" ).html( $( "input:checked" ).val() + " is checked!" );
 
 if(document.getElementById('search1').checked == true){
document.getElementById('DRelated').style.display='none';
				document.getElementById('DRelated1').style.display='none';
 }else{
	document.getElementById('DRelated').style.display='inline-block';
					document.getElementById('DRelated1').style.display='inline-block';
 }
});
				
				
			
				$("#lettersForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' CISF Referral Letter', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				
			});
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
				<h3>Referral Letter</h3>
				</div>
				<form id="lettersForm" name="lettersForm" action="cisfReferralLetterAction.do" method="post">
					<div id="container">
						<div>
							<table style="clear:both;" >
								<tbody>
									<tr>
									<td>Patient Id</td>
									<td id="tab1" name="tab1"><input  type="text" name="patientId" id="patientId" /></td>
									<!-- <td id="tab2" name="tab2" style="display:none;"><input type="text" name="employeeIdOne" id="employeeIdOne" /></td> -->
										<td><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
										
									</tr>
									</tbody>
									</table>
									
								<table width="100%" id="normalRelated">
								<tbody>
								<tr width="100%">
								<td width="100%">	
									<table  width="100%" class="headerImg">
				<tr>
				
				</tr>
				<tr id="tr1"><td><h4 align = 'center'>
				<u>REFERRAL LETTER FOR TREATMENT <span id="DRelated" style="display:none; text-decoration: underline;">DEPENDENT</span></u></h4></td></tr>
				</table>
				<table width="100%" id="t1">
					<tr>
					
					<td align = 'right'>Date<input placeholder="DD/MM/YYYY" class="referDate term input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" type="text"  name="referDate"/></td>
					</tr>
					</table>
					<table width="100%" id="t2" >
					<tr>
						<td align = 'left'>To:
						<tr class="inputFeild">
						<td style="padding-left:20px;">Hospital</td>
						<td><input type="text" id="hospital" name="hospital" /></td>
						</tr>
						<tr class="inputFeild">
						<td style="padding-left:20px;">Department</td>
						<td><input type="text" id="department" name="department" /></td>
						</tr>
					</tr>
						<tr align="right" class="inputFeild">
							
							<td colspan="2"  style="padding-top:15px;" align="left">This is to certify that <span id="title1" name ="title1"> </span> <input type="text" class="clearData1" id="patName" name="patName" /><br><span id="DRelated1" style="display:none">Dependent of Employee<input type="text" id="depndEmployeeId" name ="depndEmployeeId"/></span>Patient Id<input type="text" class="clearData" id="employeeIdFetch" name ="employeeIdFetch"/>is referred to your Hospital for the treatment of 
							<br><input type="text" id ="referLetter" name ="referLetter"/>
							<br>It is requested that necessary treatment may please be given to him/her.
							
							<br>Details/Justification for referring to other hospital:
							<br>1.<input type="text" id ="details1" name ="details1"/>
							<br>2.<input type="text" id ="details2" name ="details2"/>
							</td>
							
							</tr>
							
							</div>
							
						<!--	<tr><td align ="left" style="padding-top:70px;">Hospital Seal</td><td align = "right" style="padding-top:70px;"><span style="border-top:1px solid #000000">Signature and name of examining doctor</span></td></tr>-->
						
						<tr>
							<td colspan="2" align="right" >
							
								<input name="save" type="submit" id="save" value="Save" onclick="set('cisfReferralLetterForEmp');"/>	
								
							</td>
						</tr>
					</table>
								</td></tr>
								</tbody>
							</table>
							
					
							
							
							
							
							
									
						</div>
						
					</div>						
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="empLetterId" id="empLetterId"/>
					<input type="hidden" name="empReferId" id="empReferId"/> 
					<input type="hidden" name="title" id="title"/> 
					
					
					<input type="hidden" name="epdType" id="epdType"/>
					<input type="hidden" name="deathType" id="deathType"/>
					
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />

					
				</form>
				
			</div>
		</div>
			
	</body>