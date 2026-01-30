<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@page import="org.apache.struts.util.TokenProcessor"%>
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
		.pointerEvents{
			pointer-events:none !important;
			}
</style>
<script src="https://code.jquery.com/ui/1.12.1/jquery-ui.js"></script>
<link type="text/css" rel="stylesheet" href="css/clinicalBeds.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
		<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script src="autocompleteManager/jquery-1.8.3.js"></script>    
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
		<script type="text/javascript" src="webcam_files/jquery.js"></script>
		<script type="text/javascript" src="webcam_files/prettify.js"></script>
		<script src="webcam_files/default.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
<script language ="JavaScript" SRC="js/timepicker.js"></script>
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
				$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
     $('.addPointerEvents').removeClass('pointerEvents');
		 	    }, 3000);
				document.lettersForm.dispatch.value=target;
				
			}
		
		function printFile1(recId){ 
		//alert("2");
			var wind1="";
			//wind1 = window.open("Prints/Payment"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind1 = window.open("Prints/mlcCertificate"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind1.window.focus();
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
						$(" #employeeId").val( ui.item.id );												
						document.getElementById("employeeId").readOnly=true;
						selectLetter1();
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
		function printFile(epdId){

			 window.open("Prints/"+"mlcCertificate"+epdId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			 window.focus();
		}
		
		//function printFilee(mlcId){
				//window.open('mlcCertificatePrint.jsp?mlcId='+mlcId,'width=700,height=500,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
				//}
		function printFilee(mlcId, itemId) {
			var width = 750;
			var height = 900;
			var left = 0; 
			var top = (window.innerHeight - height) / 2;  

			var features = "scrollbars=yes,width=" + width + ",height=" + height + ",left=" + left + ",top=" + top + ",status=no,directories=no,menubar=no,toolbar=no,location=no,resizable=yes,titlebar=no";

			window.open('mlcCertificatePrint.jsp?mlcId=' + mlcId + '&mlcItemId=' + itemId, '123', features);
		}
			function  selectLetter() {
				
				employeeId = document.getElementById("employeeId").value ;
				epidType = document.getElementById("epdType").value;
				document.getElementById('certifiType').value="MLC";
		if(employeeId){
			
		$.ajax({
			
									type: "POST",
									url: "ajaxAction.do?dispatch=getDeathCertificate&&patientId="+employeeId+"&episodeId="+document.getElementById('episodeId').value+"&patName="+document.getElementById('patName').value+"&date="+document.getElementById('date').value+"&localtion="+document.getElementById('localtion').value+"&ward="+document.getElementById('ward').value+"&fromDate="+document.getElementById('fromDate').value+"&fromDate2="+document.getElementById('fromDate2').value+"&fromDate3="+document.getElementById('fromDate3').value+"&at="+document.getElementById('at').value+"&certifiType="+"MLC",									
									success: function(str){
										//alert(str);
										if(str!=null && str.length>0){
											
											var splitDetai=str.split("@");
											var epId =splitDetai[0];
											//alert(epId);
											document.getElementById('employeeId').value= epId;
											
										var	patName =splitDetai[1];
										document.getElementById('patName').value=patName;
										
										
							
										}
											printFile(document.getElementById('employeeId').value);
										
									}
								});
			}
		else{
			alert("Patient is Not IP");
		}
			}

function  selectLetter1() {
				
				employeeId = document.getElementById("employeeId").value ;
				epidType = document.getElementById("epdType").value;
				document.getElementById('certifiType').value="MLC";
				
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
//document.getElementById('episodeId').value= epId;
											
										var	patName =splitDetai[1];
										document.getElementById('patName').value=patName;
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
			}else{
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
				$('#fromDate3').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
      changeYear: true
				});
			});
			
function resetServiceValues(){
	document.getElementById("employeeId").value="";
	document.getElementById("employeeId").readOnly=false;
}
$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#lettersForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' MLC Intimation Certificate', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
			 <%if(request.getAttribute("mlcId") != null) {
						String mlcId 	=	(String) request.getAttribute("mlcId");   	%>
						  setTimeout(function() {
            printFilee('<%= mlcId %>');
        }, 1500);
			 <% } %>
				
			});
			function loadValues(){
			}
			window.onresize = function() {document.location.reload(true);} 
$(function() {
				$('#date').datepicker({ 
				 	maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#deathTime').timepicker();
				$('#fromDate').datepicker({ 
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
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
				<h3>MLC Intimation Certificates</h3>
				</div>
				<form id="lettersForm" name="lettersForm" action="mLCIntimationCertificateAction.do" method="post">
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
				<tr id="tr1" style="display:none;"><td><h4 align = 'center'><u>M.L.C REGISTRATION</u></h4></td></tr>
				</table>
				<table width="100%" id="t1" style="display:none;    padding-left: 30px;">
					<tr>
					<td align = 'left'>To</td><tr><td>The Police Inspector</td></tr>
					<tr><td class="inputFeild"><input type="text" id="policeStation" name="policeStation"/>Police Station</td></tr>
					<tr><td class="inputFeild"><input type="text" id="srNo" name="srNo"/>Sr.No</td></tr>
					<td style="display:none" align = 'right'>Date<input placeholder="DD/MM/YYYY" class="term input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" type="text" id="date" name="date"/></td>
					<tr style="display:none"><td align = 'right'>Time<input placeholder="MM:SS" class="term input_field_medium validate[required]" type="text" id="deathTime" name="deathTime"/></td></tr>
					</tr>
					</table>
					<table width="100%" id="t2" style="display:none;  padding-left: 30px;">
					
						<tr class="inputFeild" width="100%">
							<tr style="display:none">
							<td>Sir,</td>
							</tr>
							<tr>
							<td>This is to inform you that <span class="inputFeild"><input type="text" id="patName" name="patName"/></span></td>
							<!--<td class="inputFeild"><input type="text" id="patName" name="patName"/></td> -->
							</tr>
							<tr>
							<td>Has been brought to our Hospital by<span class="inputFeild"><input type="text" id="hospBy" name ="hospBy"/></span></td>
							<!--<td class="inputFeild"><input type="text" id="hospBy" name ="hospBy"/><td>--></tr>
							<tr>
							<td class="inputFeild">
							at<input type="text" id="at" name ="at"/>hours on <input type="text" id="hoursOn" name ="hoursOn"/>in a conscious/semi conscious/collapsed/bad state
							</td>
							</tr>
							<tr>
							<td class="inputFeild">The patient is admitted in CGSL Hospital in
							<input type="text" id="patAdmit" name ="patAdmit"/> ward with the alleged history of
							</td>
							</tr>
							<tr>
							<td>Brief History :</td>
							</tr>
							<tr>
							<td><textarea id="briefHistory" name="briefHistory" cols="100%" rows="4" ></textarea></td>
							</tr>
							<tr>
							<td>Examination Findings/wound description :</td>
							</tr>
							<tr>
							<td><textarea id="woundDesc" name="woundDesc" cols="100%" rows="4"></textarea></td>
							</tr>
							
							
						
						<tr>
							<td colspan="" align="left" >
							<span style="float:left; margin-left:500px;"></span>
								<input name="save" type="submit" id="save" value="Save" style=" margin-left:600px; margin-top:10px" class="addPointerEvents" onclick="set('MlcIntimationCertificate');"/>
								<input type="button" id="search" name="search" value="PRINT" style=" margin-left:10px; margin-top:10px" onclick="selectLetter()"/></td>
							
						</tr>
					</table>
								</tbody>
							</table>
									
						</div>
						
					</div>						
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="empLetterId" id="empLetterId"/>
					<input type="hidden" name="mlcId" id="mlcId"/>
					<input type="hidden" name="epdType" id="epdType"/>
					<input type="hidden" name="deathType" id="deathType"/>
					<input type="hidden" name="fromDate" id="fromDate"/>
					<input type="hidden" name="ward" id="ward"/>
					<input type="hidden" name="localtion" id="localtion"/>
					<input type="hidden" name="certifiType" id="certifiType" value="MLC"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
				</form>
			</div>
		</div>
			
	</body>