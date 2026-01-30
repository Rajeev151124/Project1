<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.PharmacyStockIssueItemTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.ArrayList"%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<% Utility util = Utility.getInstance(); 
   UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   Integer 	departId			=	user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
   String ipaddress	=	request.getServerName();int port =	request.getLocalPort();%>
   <style>
   .openslot1{
	background-color:#CCEEFF;
	line-height: 17px;
	color:#fff;
}1
	.openslot1 a { color:#fff; text-decoration:none;}
	.openslot a:hover { color:#0000FF;}
.patientBanner1 { 
    
    background-color: #e33d1a6b; /* Replace with your desired color */
    width: 97.5%; 
    height: 89px; 
    float: left; 
    padding: 1px 8px 25px 10px;
}  </style>
   
<script>
	$(function() {
		var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
		previousValue = "";
		$( "#patientId" ).autocomplete({
			minLength: 3,
			source: "ajaxAction.do?dispatch=searchOpenEpisodeForIPPharReturn",
			open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 600
				});					
			},		
			select: function( event, ui ) {
				$(" #patientId ").val( ui.item.id );
				document.getElementById("patientId").readOnly=true;
				$(" #episodeId ").val( ui.item.episode );
				document.getElementById("episodeId").readOnly=true;
				return false;
			},
			change: function( event, ui ) {
				if(ui.item==null){
					document.getElementById("patientId").value='';
					document.getElementById("episodeId").value='';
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
			.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"-"+item.episode+"</a>" )
			.appendTo( ul );
			
		};	
	});
	
	function set(target){
		document.saveForm.dispatch.value=target;
	}
	function printBill(printPatientId){
		 wind = window.open("Prints/PharmacyReturnRequest"+printPatientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		 wind.window.focus();
	}
	$(document).ready(function() {
	<%	ArrayList<PharmacyStockIssueItemTbl> drugList		=	new ArrayList<PharmacyStockIssueItemTbl>();
		if(request.getAttribute("drugsList")!=null){
			drugList			=	(ArrayList<PharmacyStockIssueItemTbl>)request.getAttribute("drugsList");%>
			document.getElementById('patientDetail').style.display='none';	
	<%	}
		if(request.getAttribute("pdfId") != null){
			String id = request.getAttribute("pdfId").toString(); %>
			printBill('<%=id%>');
	<%	}	
		String deptArr1	= "1282,1278,1010,1011,1012";//for_Age bifurcation for dept neonates and paediatrics
		String patientId 		=	"";
		String age1				=	"";
		SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
		SimpleDateFormat sdfv 	= 	new SimpleDateFormat("dd / MM / yyyy");
		String patFullName = "";
		if(request.getAttribute("status")!=null){
			String msg=(String)request.getAttribute("status");%>
			jQuery.blockUI({ 
				theme:     true, 
				title:    'PHARMACY STOCK RETURN', 
				message:  '<%=msg%>', 
				timeout:   2000 
			});
	<%	}
		if(request.getAttribute("episodeBean") != null) {
			epForm 				=	(EpisodeDetailsTbl) request.getAttribute("episodeBean");	%>
			document.getElementById('dashboard').style.display='table';
	<%		if(epForm.getPatientDetailsTbl()!=null) {
				String imagePath=	epForm.getPatientDetailsTbl().getPatientImagePath();		%>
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
						document.getElementById("years").innerHTML		=	'<%=age1%>';
	<%				}	
				}if(epForm.getEmpDetailsTblAdmitingDoctor() != null) { %>
					document.getElementById("admittingDoctor").innerHTML		=	'<%=epForm.getEmpDetailsTblAdmitingDoctor().getFirstName()+" "+epForm.getEmpDetailsTblAdmitingDoctor().getLastName()%>';
	<%			}
				if(epForm.getGeneratedDate()!= null) { %>
					document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfv.format(epForm.getGeneratedDate())%>';
	<%			}	%>
				document.getElementById("gender").innerHTML			=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
	<%			
				if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
					document.getElementById("bloodGroup").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
	<%			}%>
			 var request1 = new XMLHttpRequest();
			 var patientValue='<%=epForm.getPatientDetailsTbl().getPatientId()%>';
		     request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg', true);
			 request1.send();request1.onload = function() { status = request1.status;
			 if (request1.status == 200){  
			 document.getElementById("photoCard").innerHTML                = '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg" alt="Photo" height="75" width="80">';				
			 } else {}}
			
		<%	}	%>
			document.getElementById("visit").innerHTML				=	'<%=epForm.getEpisodeId()%>';
			document.getElementById("episodeId").value					=	'<%=epForm.getEpisodeId()%>';
	<%		if(epForm!=null && epForm.getEpisodeType()!=null){%>
				document.getElementById("bedNameView").innerHTML			=	'<%=epForm.getBedName()%>';
				document.getElementById("nursingStationView").innerHTML		=	'<%=epForm.getNursingStationName()%>';
	<%	}
			if(epForm.getEmpDetailsTbl()!=null){%>
				document.getElementById("doctor").innerHTML				=	'<%=epForm.getEmpDetailsTbl().getFirstName()+" "+epForm.getEmpDetailsTbl().getLastName()%>';
	<%		}if(epForm.getMasterDepartmentTbl()!=null){%>
				document.getElementById("speciality").innerHTML				=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';		
	<%		}
		}%>
		$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
	});
	
	function checkQty(it){
		var returnQty=document.getElementById("returnQty"+it).value;
		var confirmQty=document.getElementById("confirmQty"+it).value;
		if(parseInt(returnQty)>parseInt(confirmQty)){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'PHARMACY STOCK RETURN', 
				message:  'Returning Quantity should be less than quantity', 
				timeout:   2000 
			});
			document.getElementById("returnQty"+it).value='';	
		}
	}
	
	function checkReturnQty(it){
		var returnQty=document.getElementById("returnQty"+it).value;
		if(returnQty==''){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'PHARMACY STOCK RETURN', 
				message:  'Please enter return quantity', 
				timeout:   2000 
			});
			document.getElementById("drugCheck"+it).checked=false;	
		}
	}
	 function checkPrintCheckBox(){
		
				var a	=	document.getElementById('drugTblLength').value;
				// alert("hi"+a);
				var b;
				for(b=1;b<=a;b++){
					if(document.getElementById('drugCheck'+b).checked) {
						return true;
					}
				}
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Update MRP', 
					message:  'Please Check At Least One CheckBox', 
					timeout:   3000 
				});
			return false;
	}
	   function restartPage() {
		 event.preventDefault();
		window.location.reload();
		}
	   function createThumbNailForPhoto(imag){
			imag = 'data:image/png;base64,'+imag;
			photoCard.setAttribute("src", imag);
		}
</script>
<body>
	<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
					<h3>IP Pharmacy Return</h3>
			</div>
			<form name="saveForm" id="saveForm" action="ipPharmacyStockReturn.do" method="post">
				<table width="100%" id="dashboard" name="dashboard" style="display:none;">
					<tr>
						<td>
							<div id="patientBanner1" class="patientBanner1">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
										<td width="15%">Patient Name</td>
										<td width="20%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
										<td width="15%">Encounter ID</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
										<td rowspan="3"></td>
										<td width="20%" rowspan="3" align="right"><div id="photoCard" align="center" ><img id="photoCard" width="80" height="80"></div></td>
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
										<td width="11%">Nursing Station/Bed</td>
										<td>:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong> / <strong><label id="bedNameView" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr>
										<td>Date of Admission</td>
										<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
										<td>Discharge Date</td>
										<td>:&nbsp;&nbsp;<strong><label id="dischargeDate" value=""></label></strong></td>
										<td style="display:none;">Admitting Doctor</td>
										<td style="display:none;">:&nbsp;&nbsp;<strong><label id="admittingDoctor" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
									</tr>
								</table>
							</div>
							<!--<div id="patientbannerRight" class="patientbannerRight"></div> -->
						</td>
					</tr>
				</table>
				<table id="patientDetail">	
					<tr>
						<td>Patient Id</td>
						<td>
							<input type="text" name="patientId" id="patientId" class="input_field_medium validate[required]"/>
							<input type="hidden" name="episodeId" id="episodeId"/>
						</td>
						<td>
							<input type="submit" name="searchDrugs" id="searchDrugs" value="Search" onclick="set('searchDrugs');"/>
						</td>
					</tr>
				</table>
			<%	if(drugList.size()>0){%>
				<table id="drugTbl" width="70%">
					<tr class="hder">
						<td width="10%"></td>
						<td width="10%">S No</td>
						<td width="40%">Drug Name</td>
						<td width="40%">Batch No</td>
						<td width="20%">Quantity</td>
						<td width="20%">Returning Quantity</td>
					</tr>
			<%	int i=1;
				for(PharmacyStockIssueItemTbl ep:drugList){
					int serviceRenderedId=0;
					if(ep.getEpisodeServiceRenderedTbl()!=null){
						serviceRenderedId=ep.getEpisodeServiceRenderedTbl().getServiceRenderedId();
					}%>
					<tr>
						<td width="10%">
							<input type="checkbox" name="drugCheck<%=i%>" id="drugCheck<%=i%>" onclick="checkReturnQty('<%=i%>')"/>
							<input type="hidden" name="serviceRenderedId<%=i%>" id="serviceRenderedId<%=i%>" value="<%=serviceRenderedId%>"/>
							<input type="hidden" name="stockIssueId<%=i%>" id="stockIssueId<%=i%>" value="<%=ep.getPharStockIssueHeaderTbl().getStockIssueId()%>"/>
							<input type="hidden" name="lineItemId<%=i%>" id="lineItemId<%=i%>" value="<%=ep.getLineItemNo()%>"/>
						</td>
						<td width="10%"><%=i%></td>
						<td width="40%"><%=ep.getMsMatServiceHeaderSpTbl().getMaterialDesc()%></td>
							<td width="40%" align="center"><%=ep.getBatchNo()%></td>
						<td width="20%"><%=ep.getRemainingQuantity()%>
							<input type="hidden" name="confirmQty<%=i%>" id="confirmQty<%=i%>" value="<%=ep.getRemainingQuantity()%>"/>
						</td>
						<td width="20%">
							<input type="text" name="returnQty<%=i%>" id="returnQty<%=i%>"  class="input_field_medium validate[optional, custom[onlyNumbers]]" onkeyup="this.value = this.value.replace(/[^0-9]/, '')" onBlur="checkQty('<%=i%>')"/>
						</td>
					</tr>
			<%		i++;
				}	%>		
					<input type="hidden" name="drugTblLength" id="drugTblLength" value="<%=drugList.size()%>"/>
				</table>
				<table id="submitDetails" align="right">	
					<tr >
						<td><input type="submit" name="returnDrugs" id="returnDrugs" value="Return Drug(s)" onclick="set('returnDrugs');return checkPrintCheckBox();"/></td>
						<td ><input type="submit" name="resetDrugs" id="resetDrugs" value="Reset" onclick="restartPage()"/></td>
					</tr>
				</table>
				
			<%	}%>
				
				<input type="hidden" name="dispatch" id="dispatch"/>
			</form>
		</div>
	</div>
</body>	