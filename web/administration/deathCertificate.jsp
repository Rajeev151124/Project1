<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<% SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy"); %>

<% TokenProcessor tp		=	TokenProcessor.getInstance();	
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
<script src="https://code.jquery.com/ui/1.12.1/jquery-ui.js"></script>
  <link rel="stylesheet" href="//code.jquery.com/ui/1.12.1/themes/base/jquery-ui.css">
		<script type="text/javascript">	
		
		$(document).ready(function(){
			$("#lettersForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});			
			
			<%if(request.getAttribute("empId")!=null){
				
				String id = request.getAttribute("empId").toString(); %>
				
				printFile1('<%=id%>');
	<%		}  %>	
			
		});
		
		function set(target) {
				
				document.lettersForm.dispatch.value=target;
				
			}	
		
		function printFile1(recId){ 
		alert("2");
			var wind1="";
			//wind1 = window.open("Prints/Payment"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind1 = window.open("Prints/Letters"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind1.window.focus();
	}
		function resetServiceValues(){
			document.getElementById("employeeId").value="";
			document.getElementById("employeeId").readOnly=false;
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
						$(" #employeeId").val( ui.item.id );												
						document.getElementById("employeeId").readOnly=true;
						
						selectLetter1();
						 $(" #patName").val( ui.item.name );	
						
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
		function printFile(epdId){
alert("1");
			 window.open("Prints/"+"deathCertificate"+epdId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			 window.focus();
		}
			function  selectLetter() {
				
				employeeId = document.getElementById("employeeId").value ;
				epidType = document.getElementById("epdType").value
		if(employeeId){
			
		$.ajax({
			
									type: "POST",
									url: "ajaxAction.do?dispatch=getDeathCertificate&&patientId="+employeeId+"&episodeId="+document.getElementById('episodeId').value+"&patName="+document.getElementById('patName').value+"&date="+document.getElementById('date').value+"&localtion="+document.getElementById('localtion').value+"&ward="+document.getElementById('ward').value+"&fromDate="+document.getElementById('fromDate').value+"&fromDate2="+document.getElementById('fromDate2').value+"&fromDate3="+document.getElementById('fromDate3').value+"&at="+' '+document.getElementById('at').value,									
									success: function(str){
										//alert(str);
										if(str!=null && str.length>0){
											
											var splitDetai=str.split("@");
											var epId =splitDetai[0];
											//alert(epId);
											document.getElementById('episodeId').value= epId;
											
										var	patName =splitDetai[1];
										document.getElementById('patName').value=patName;
										
										
							
										}
											printFile(employeeId);
										
									}
								});
			}
		else{
			alert("Patient is Not IP");
		}
			}

function  selectLetter1() {
				
				employeeId = document.getElementById("employeeId").value ;
				
		if(employeeId){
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
										//document.getElementById('patName').value=patName;
										}else{
											
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Previous Encounter Details', 
												message:  'No Previous Encounter For This Patient', 
												timeout:   2000 
											});
										
										}
									}
								});
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getMedDischargeDetails&patientId="+employeeId,									
					success: function(str){
					
						if(str!=null && str.length>0){
						
							var splitDetai=str.split("@");
							var epId =splitDetai[0];
							//alert(epId);
							document.getElementById('deathType').value=epId;
							
							var	fromDate3 =splitDetai[1];
							document.getElementById('fromDate3').value=fromDate3;
						
							if(epId!="Death"){
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Encounter Details', 
									message:  'No Record Found', 
									timeout:   1000 
								});
								return false;
								}
							document.getElementById('t1').style.display="table";
							document.getElementById('t2').style.display="table";
							document.getElementById('tr1').style.display="table-row";
						}else{
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Encounter Details', 
								message:  'No Record Found', 
								timeout:   1000 
							});
							return false;
						}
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
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
      changeYear: true
				});
				$('#expiredDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
      changeYear: true
				});
				$('#fromDate3').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
      changeYear: true
				});
			});
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#lettersForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' Death Certificate', 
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
				<h3>Death Certificates</h3>
				</div>
				<form id="lettersForm" name="lettersForm" action="deathCertificateAction.do" method="post">
					<div id="container">
						<div>
							<table >
								<tbody>
									<tr>
									<td>Patient Id</td>
									<td><input type="text" name="employeeId" id="employeeId" /></td>
									<td><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/></td>
										
										
									</tr>
									<table  width="100%" class="headerImg">
				<tr>
				
				</tr>
				<tr id="tr1" style="display:none;"><td><h4 align = 'center'><u>DEATH CERTIFICATE</u></h4></td></tr>
				</table>
				<table width="100%" id="t1" style="display:none;">
					<tr>
					<td align = 'left'>IP No.<input type="text" id="episodeId" name="episodeId"  /></td>
					<td align = 'right'>Date<input placeholder="DD/MM/YYYY" class="term input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" type="text" id="date" name="date"/></td>
					</tr>
					</table>
					<table width="100%" id="t2" style="display:none;">
					
						<tr align="right" class="inputFeild">
							
							<td colspan="2"  style="padding-top:15px;" align="left">This is to certify that Mr./Mrs./Miss<input type="text" id="patName" name="patName"  />was admitted to the CGSL Hospital at<input type="text" id="location" name ="location"/>on
							<input type="text" id ="fromDate" placeholder="From Date"  name ="fromDate"/>to the<input type="text" id ="ward" name ="ward"/>ward. He/She was diagnosed to be suffering from
							<input type="text" id ="sufferingFrom" name ="sufferingFrom"/>He/She expired at<input type="text" id ="expiredAt" name="expiredAt">on<input placeholder="DD/MM/YYYY" class="term input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" type="text" id="expiredDate" name="expiredDate"/>
							</td>
							</tr>
							<tr><td align ="left" style="padding-top:70px;">Hospital Seal</td><td align = "right" style="padding-top:70px;"><span style="border-top:1px solid #000000">Signature and name of examining doctor</span></td></tr>
						
						<tr>
							<td colspan="2" align="right" >
							
								<input name="save" type="submit" id="save" value="Save" onclick="set('deathCertificate');"/>
							</td>
						</tr>
					</table>
								</tbody>
							</table>
									
						</div>
						
					</div>						
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="dcId" id="dcId"/>
					<input type="hidden" name="empLetterId" id="empLetterId"/>
					<input type="hidden" name="fromDate3" id="fromDate3"/>
					
					<input type="hidden" name="epdType" id="epdType"/>
					<input type="hidden" name="deathType" id="deathType"/>
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />

					
				</form>
			</div>
		</div>
			
	</body>