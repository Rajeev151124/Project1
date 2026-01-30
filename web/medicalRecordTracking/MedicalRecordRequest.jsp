<%@ page import="java.util.*"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page language="java" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.text.DateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<% Utility util = Utility.getInstance(); %>
<% DecimalFormat df = new DecimalFormat("#0.00"); %>
		<% 
HttpSession session1	=	request.getSession(false);
UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
Hashtable dList		= 	util.getDepartmentListByCondition();
Hashtable empList		= 	util.getEmployeeList();
	
 %>
	<head>
	
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script language="javaScript" type="text/javascript" src="js/serviceajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
	<script>
	
	<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
	%>
		function set(target) {
			$('#saveForm').validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
				document.saveForm.dispatch.value=target;
				$('#saveForm').submit();
		}							
		function MM_openBrWindow(theURL,winName,features) { //v2.0
			targetWin = window.open(theURL,winName,features);
			targetWin.focus();
		}	
   	
		
		
		
		$(document).ready(function(){
				var oTable;
				<%	
					if(request.getAttribute("status")!=null){
						String status =(String)request.getAttribute("status"); %>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'File Request', 
							message:  '<%=status%>', 
							timeout:   3000 
						});
					<%}
				
				String username			=	"";	
				String name				=	"";
				String userId				=	"";
				
				if(user != null) {
					username 			=	user.getUserName();%>
					document.getElementById("requestedByName").value='<%=username%>';
					
				 <%
					if(user.getEmpDetailsTbl()!=null && !user.getEmpDetailsTbl().equals("")){
						name 				=	user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName();
					}
				}	%>
			   
			$('#saveForm').validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
		});

		
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 4,
				autoFocus: true,
				source: "ajaxAction.do?dispatch=searchPatientForFileTracking",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
				select: function( event, ui ) {
					if(document.getElementById("requestedByLocation").value ==  ui.item.fileLocationId ){
						alert("File already there in your Location");
					}else{
					$(" #patientId ").val( ui.item.id );
					document.getElementById("patientId").readOnly=true;
					$(" #patientName ").val( ui.item.name );
					document.getElementById("patientName").readOnly=true;
					$(" #patientCategory").val( ui.item.category );
					document.getElementById("patientCategory").readOnly=true;
					$(" #fileAvailableLoc").val( ui.item.fileLocation );
					document.getElementById("fileAvailableLoc").readOnly=true;
					$(" #fileAvailableLocId").val( ui.item.fileLocationId );
					
					}
						return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("patientId").value='';
						return false;
					}
				}
			}).focus(function(){
			  $(this).autocomplete('search');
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
				.append( "<a>" + item.id + "-" + item.name +  "</a>" )
				.appendTo( ul );
				
			};	
			
		});
		
		
		function resetServiceValue(){
			$('#blockedId').html(" ");
			document.getElementById("barcodeId").value='';
			document.getElementById("barcodeId").readOnly=false;
			document.getElementById("patientId").value='';
			document.getElementById("patientId").readOnly=false;
			document.getElementById("patientName").value='';
			document.getElementById("patientCategory").value='';
			document.getElementById("fileAvailableLoc").value='';
		}
		$(document).keypress(
				function(event){
				 if (event.which == '13') {
					 if(document.getElementById("barcodeId").value!=null && document.getElementById("barcodeId").value!=""){
						 barcodeDetails();
					 }
					event.preventDefault();
				  }


		});
		
		function barcodeDetails(){
			var jqxhr = $.post("ajaxAction.do?dispatch=searchPatientForFileTrackingBarcode", {type: "data", barcodeId:document.getElementById("barcodeId").value,success: function (data) {	}	})
															.done(function(responseText) {
															
															if(responseText!=null && responseText!=""){
															var jsonResponse = JSON.parse(responseText);
															if(document.getElementById("requestedByLocation").value ==  jsonResponse.fileLocationId ){
																alert("File already there in your Location");
																document.getElementById("barcodeId").value='';
															}else{
															$(" #barcodeId ").val( jsonResponse.id );
															document.getElementById("barcodeId").readOnly=true;	
															$(" #patientId ").val( jsonResponse.id );
															document.getElementById("patientId").readOnly=true;
															$(" #patientName ").val( jsonResponse.name );
															document.getElementById("patientName").readOnly=true;
															$(" #patientCategory").val( jsonResponse.category );
															document.getElementById("patientCategory").readOnly=true;
															$(" #fileAvailableLoc").val( jsonResponse.fileLocation );
															document.getElementById("fileAvailableLoc").readOnly=true;
															$(" #fileAvailableLocId").val( jsonResponse.fileLocationId );
															}
															}else{
																alert("no records");
																document.getElementById("barcodeId").value='';
															}
															})
		}
			function getRoasterDocotrsList(ccName,deptId) {
			    if(deptId==""){ //Added condition for select option in Speciality dropdown
				return false;
				}
			//alert("664"+deptId);
			fieldName 			= 	ccName;
			var dept			=	deptId;
			//var episodeType		=	document.getElementById("episodeType").value;
			xmlHttp				=	GetXmlHttpObject();
			if (xmlHttp == null) {
				alert ("Your browser does not support AJAX!");
				return;
			} else {
				
					var url        	=   "ajaxAction.do?dispatch=getDoctorListForDeptIpd&id="+dept;
					//alert("678");
				}
				
				xmlHttp.onreadystatechange	=	stateChangedDoc;
				xmlHttp.open("GET",url,true);
				xmlHttp.send(null);
				jQuery.blockUI({ css: { border: 'none',
										padding: '10px',
										backgroundColor: '#000',
										'-webkit-border-radius': '10px',
										'-moz-border-radius': '10px',
										opacity: .5,
										color: '#fff'
									} });
			}
		function stateChangedDoc() { 
			if (xmlHttp.readyState == 4) { 
				var combo					=	document.getElementById(fieldName);
				combo.options.length		=	0;
				var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split(",");
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('Select','Select');
					while(i < count) {				
						var m 			= 	new Option(items[i+1],items[i]);
						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i+1]){
							combo.options[j].selected 	= 	true;
						}
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
					jQuery.unblockUI();
				}else{
					//alert('Rostering Not Done For Doctor');
					jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Episode', 
				            message:  'No doctors are assigned to this department', 
				            timeout:   3000 
				        });
				}
				//jQuery.unblockUI();
			}
		}
	</script>
	</head>
	<body >
	<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>File Request</h3>    
			</div>
		<form name="saveForm"  id="saveForm" action="fileRequestAction.do" method="post">
		<table width="100%" border="0" id="fileRequestTbl">
			<table width="100%" border="0" id="fileRequestbannerTbl">
					<tr>
						<td colspan="2">
							<table width="100%">
							<tbody>	
								<tr >
								    <td width="15%"></td>
									<td width="15%" align=right><b>Barcode ID</b></td>						
									<td width="30%">
										<input type="text" class="input_field_medium " id="barcodeId" size="15" name="barcodeId" autofocus="autofocus" maxlength="14" value="" /> 																		
									</td>
									<td  width="30%"></td>
								</tr>								
								<tr >
									<td width="15%" align=right>Patient ID<span class="mandatory">*</span></td>						
									<td width="30%">
										<input type="text" class="input_field_medium validate[required]" id="patientId" size="15" name="patientId" autofocus="autofocus" maxlength="14" value="" /> 
								
									<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/>								
										<!-- <span class="tblFooters">
										<input name="fetch" type="submit" value="Search" id="fetch" onclick="set('search');mandatorycheck();"/>	
										</span>	 -->							
									</td>
									<td width="14%" align=right>Patient Name</td>
									<td width="30%">        
										<input type="text" class="input_field_medium" id="patientName" readonly="readonly" size="25" name="patientName" value=""/>          
									</td>
								</tr>
								<tr>
									<td align=right width="12%">Patient Category </td>
									<td width="30%">        
										<input type="text" class="input_field_medium" id="patientCategory" readonly="readonly" size="25" name="patientCategory" value=""/>          
									</td>
									<td align=right width="9%" ><b>File Current location</b></td>					  
									<td width="20%"><input type="text" class="input_field_medium" id="fileAvailableLoc" readonly="readonly" size="11" name="fileAvailableLoc" value=""/></td>

								</tr>
								<tr id="consultDocDeptIdAttending" style="width:100%;">
									<td align="right"><label id="speDeptChange" >Speciality</label></td>
									<td>
										<select id="deptId" name="deptId"  onchange="getRoasterDocotrsList('consultingDoctor',this.value)">
											<option value="">Select</option>
						<% 					try {
												Hashtable ht		= 	util.getDepartmentListByCondition();
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												int id				=	0; 
												String desc			=	"";
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id%>"> <%=desc%></option>					 
						<%							}
												} 
											} catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select>
									</td>
									<td align="right"><label id="speDocChange" >Practitioner</label></td>
									<td>
										<select id="consultingDoctor" name="consultingDoctor" class="input_field_mdropdown validate[optional]">
											<option value="">Select</option>
										</select>
									</td>
								</tr>
								<tr id="requestedBy" style="width:100%;">
									<td align="right"><label id="speDeptChange" >Requested By Location</label><span class="mandatory">*</span></td>
									<td>
										<select id="requestedByLocation" name="requestedByLocation" class="input_field_mdropdown validate[required]" >
											<!-- <option value="">Select</option>  -->
												<% try {       
												            String locationId="0"	;
												              if(user.getMasterFileLocationTbl()!=null && user.getMasterFileLocationTbl().getFileLocationId()!=null){
													                 locationId		= 	user.getMasterFileLocationTbl().getFileLocationId().toString();
												                 }
																
																//System.out.println(locationId);
																Hashtable ht		= 	util.getFromFileLocation(locationId);
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																String  id			=   "";
																String desc			=	"";
																for(int i=0;i<listOfIds.size();i++) {
																	id 				= listOfIds.get(i).toString();
																	desc 			= 	ht.get(id).toString();%>
																	<option select value="<%=id%>" > <%=desc%></option>
												<%				}
															} catch (Exception e) {
																e.printStackTrace();
															} 	%>
										</select>
									</td>
									<td align=right width="9%">Requested By</td>					  
									<td width="20%"><input type="text" class="input_field_medium" id="requestedByName" readonly="readonly" size="11" name="requestedByName" value=""/></td>

									
								</tr>
								<tr >
									<td align=right>Purpose</td>
									<td width="30%" rowspan="2">
										<textarea name="purpose" id="purpose" cols="20" rows="3" value="" class="input_field_color"></textarea>
									</td>
									<td align=right width="9%">Requested Date - Time</td>	
										<% 	Date d= new Date();
										SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
										SimpleDateFormat sdf2	=	new SimpleDateFormat("HH:mm:ss");
										String currDate=sdf1.format(d);
										String currTime=sdf2.format(d);	%>									
									<td width="20%"><input type="text" class="input_field_medium" id="requestedDate" readonly="readonly" size="11" name="requestedDate"  value="<%=currDate%>"/>-
									<input type="text" id="requestedtime" size="11" name="requestedtime" value="<%=currTime%>" class="input_field_small" readonly="true"/></td>

								</tr>
								
							</tbody>
							</table> 
						</td>
					</tr>
			</table>
			
			
	
				
				<table width="100%" >	
				<tr>
					<td class=tblFooters align=center colspan=7> 
						<input type="submit" id="save" name="save" value="Save" onclick="set('saveFileRequest');">
						<input type="hidden" id="dispatch" name="dispatch">
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					</td>
				</tr>
				</table>
				</table>
				<input type="hidden" id="fileAvailableLocId" name="fileAvailableLocId"/>
				<input type="hidden" id="fileAvailableLoc" name="fileAvailableLoc"/>
				
			</form>
		</div>
	</div>
	</body>