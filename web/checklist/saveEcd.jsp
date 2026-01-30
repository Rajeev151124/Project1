
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.EmergencyCallDetailsTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterLocationTbl"%>

	<script src="autocompleteManager/jquery-1.8.3.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
	<script src="js/jquery.ui.timepicker.js"></script>
<script type="text/javascript" src="js/jquery.session.js"></script>
	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
	<script language ="JavaScript" SRC="js/timepicker.js"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EmergencyCallDetailsTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
	    <script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
		   
		    SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy" );
		    SimpleDateFormat sdf1	=	new SimpleDateFormat("HH:mm" );
            tp.saveToken(request);
            Utility util = Utility.getInstance();
			
			int locaId=0;
										   int selectedLoc=0;
										   String loc="";
										   String loc1="";
										   String locoh="";
										    
										  UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }
										  if(selectedLoc==1004){
											locaId=1005;
											loc1=util.getLocationNameFromLocationId(locaId);
											locoh = loc1+"(3444)";
											
										  }else if(selectedLoc==1005){
											  locaId=1004;
											  loc1=util.getLocationNameFromLocationId(locaId);
											  locoh=loc1+"(2666)";
										  }

		%>
			function openPrintPage() {
				var queryString 	= 	"";	 
				var ecdId				= 	document.getElementById("ecdId").value;	 
				queryString 		= 	queryString +"ecdId="+ecdId+"&";   
				MM_openBrWindow('ecdreceipt.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
			}
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}
			}
			function set(target) {
				
				document.saveForm.dispatch.value=target;
				
			}
			
			function loadValues() {
			<%	if(request.getAttribute("EmergencyCallDetailsBean") != null) {
					form =(EmergencyCallDetailsTbl)request.getAttribute("EmergencyCallDetailsBean"); %>
		
			
			document.getElementById('ecdId').value='<%=form.getEcdId()%>';
			
			<%	if(form.getCallRecvDate()!=null) { %>
						document.getElementById('crDate').value='<%=sdf.format(form.getCallRecvDate()) %>'; 
					<%	}
				if(form.getCallRecvTime()!=null) { %>
						document.getElementById('crTime').value='<%=sdf1.format(form.getCallRecvTime()) %>';
					<%	}

				if (form.getLocation()!=null) { %>
						document.getElementById('location').value='<%=form.getLocation()%>';		
					<%	}
					if (form.getPatId()!=null) { %>
						document.getElementById('patientId').value='<%=form.getPatId()%>';	
					<%	}
				if (form.getPatName()!=null) { %>
						document.getElementById('patientName').value='<%=form.getPatName()%>';	
					<%	}			
				if (form.getMobileNo()!=null){%>
						document.getElementById('mobileNo').value='<%=form.getMobileNo()%>';
					<%	}	
				if (form.getEmrgncyType()!=null){%>
						document.getElementById('emrgncyType').value='<%=form.getEmrgncyType()%>';	
					<%	}
						
				if (form.getNumbCslties()!=null){%>
						document.getElementById('numbCslties').value='<%=form.getNumbCslties()%>';	
					<%	}
						
				if (form.getNatInjury()!=null){%>
						document.getElementById('natInjury').value='<%=form.getNatInjury()%>';	
					<%	}
				if (form.getLocSite()!=null){%>
						document.getElementById('locSite').value='<%=form.getLocSite()%>';	
					<%	}
				if(form.getDnStaff()!=null) { %>
						document.getElementById('dnStaff').value='<%=sdf1.format(form.getDnStaff()) %>';
					<%	}
				if(form.getAmbDeprt()!=null) { %>
						document.getElementById('ambDeprt').value='<%=sdf1.format(form.getAmbDeprt()) %>';
					<%	}
				if(form.getInfoMrpl()!=null) { %>
						document.getElementById('infoMrpl').value='<%=sdf1.format(form.getInfoMrpl()) %>';
					<%	}
				if(form.getAmbreachSite()!=null) { %>
						document.getElementById('ambreachSite').value='<%=sdf1.format(form.getAmbreachSite()) %>';
					<%	}
				if (form.getInfo()!=null){%>
						document.getElementById('info').value='<%=sdf1.format(form.getInfo())%>';	
					<%	}
				if(form.getAmbreachOhc()!=null) { %>
						document.getElementById('ambreachOhc').value='<%=sdf1.format(form.getAmbreachOhc()) %>';
					<%	}
				if (form.getInfoFire()!=null){%>
						document.getElementById('infoFire').value='<%=sdf1.format(form.getInfoFire())%>';	
					<%	}
				if(form.getSafeDept()!=null) { %>
						document.getElementById('safeDept').value='<%=sdf1.format(form.getSafeDept()) %>';
					<%	}
				
				if (form.getInfoHosDoc()!=null){%>
						document.getElementById('infoHosDoc').value='<%=form.getInfoHosDoc()%>';	
					<%	}
				if (form.getStableInfo()!=null){%>
						document.getElementById('stableInfo').value='<%=form.getStableInfo()%>';	
					<%	}%>
			<%		}%>
							
		}	 
			$(function(){
					 $(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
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
						document.getElementById("patientId").readOnly=false;
						$(" #patientName ").val( ui.item.name );
						document.getElementById("patientName").readOnly=false;
						$(" #mobileNo ").val( ui.item.mobile );
						document.getElementById("mobileNo").readOnly=false;
						return false;
					},
					
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("patientName").value='';
							return true;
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.mobile+"</a>" )
					.appendTo( ul );
				};	
			});
				
			   
			});

			$(document).ready(function() {
				
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' Emergency Call Details', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});
			
			$('#crDate').datepicker({ 
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				constrainInput: true,
				changeMonth: true,
				changeYear: true
		   });
		   $("#crTime,#dnStaff,#infoMrpl,#info,#ambDeprt,#ambreachSite,#ambreachOhc,#infoFire,#safeDept").timepicker();
			
			
		</script>
	</head>
	
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Emergency Call Details</h3>    
				</div>
			<form name="saveForm" id="saveForm" action="saveECDAction.do" method="post">
				
				
				<!-- header logo and banner start here -->
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%" style="display: none;">
									<tr>
										
								<td width="100%"><div align="left">
						        <img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></div></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
				<!-- header logo and banner end here -->
			
				<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding-left:10px" class="midTable">
					<tr width="100%">
						<td width="21%"> Call Recieved </td>
						<td width="3%">:</td>
							<% 	Date d= new Date();
								String currDate=sdf.format(d);%>
						<td width="8%">
							<input type="text"  name="crDate"  id="crDate"  class="input_field_small validate[custom[custdate]] text-input datepicker" value="<%=currDate%>"/>
							</td>
							<%Date d1= new Date();
							String currTime=sdf1.format(d1);
							%>
							<td width="12%"><input type="text" id="crTime" name="crTime" value="<%=currTime%>" class="textbox"  placeholder="HH:MM" style="width:61px"/></td>
						<td width="13%">Location</td>
						<td width="3%">:</td>
						<td><input type="text" name="location" id="location" value="<%=loc%>"class="textBox" style="width: 150px !important;margin-top:10px;" readOnly/></td>
					</tr>
					
				</table>
					
				
				<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding-left:10px" class="midTable">
					<tr width="100%">
						<td width="21%">Patient Id</td>
						<td width="3%">:</td>	
						<td width="20%">
							<input type="text"  name="patientId"  id="patientId" class="textBox" style="width: 150px !important;margin-top:10px;"/>
						</td>
						<td width="13%"> Patient Name </td>
						<td width="3%">:</td>	
						<td>
							<input type="text"  name="patientName" id="patientName" class="textBox" style="width: 150px !important;margin-top:10px;"required/>
						</td>
					</tr>
						
					<tr>
						<td>Mobile No </td>
						<td>:</td>
						<td>
						<input type="text"  name="mobileNo"  id="mobileNo" class="textBox" maxlength="10" style="width: 150px !important;margin-top:10px;"  />
						</td>
						<td>Type Of Emergency</td>
						<td>:</td>	
						<td><input type="text"  name="emrgncyType"  id="emrgncyType" class="textBox" maxlength="12" style="width: 150px !important;margin-top:10px;"  /></td>
					</tr>
					
					<tr>
						<td> Number Of Casualties </td>
						<td>:</td>	
						<td>
							<select id="numbCslties" name="numbCslties">
							<option value="">select</option>
							<option value="1">1</option>
							<option value="2">2</option>
							<option value="3">3</option>
							<option value="4">4</option>
							<option value="5">5</option>
							<option value="6">6</option>
							<option value="7">7</option>
							<option value="8">8</option>
							<option value="9">9</option>
							<option value="10">10</option>
							<option value="11">11</option>
							<option value="12">12</option>
							<option value="13">13</option>
							<option value="14">14</option>
							<option value="15">15</option>
							</select>
						 </td>
						<td>Nature Of Injury</td><td>:</td>
							
						<td><textarea name="natInjury"  id="natInjury" cols="3" rows="3"class="textBox" style="margin-top:10px;width:150px"  /></textarea></td>
					</tr>
					
					<tr>	
						<td>Location/Site <br>Where Ambulance Has To Be Sent</td><td>:</td>
						<td><input type="text"  name="locSite"  id="locSite" class="textBox" style="margin-top:10px;width:150px"  /></td>
					</tr>
				</table>
				
			<h3 align="left" style="padding-left:10px">Time To Be Noted </h3>
						
				<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding-left:10px" class="midTable">
						<tr width="100%">
							<td width="21%">Inform The Doctor/Nursing Staff at <%=loc1%></td>
							<td width="3%">:</td>
							<td width="20%"><input type="text"  name="dnStaff"  id="dnStaff" class="input_field_small" maxlength="10" style="margin-top:10px;"  /></td>
							<td width="13%">Time Of Ambulance <br>Departure</td>
							<td width="3%">:</td>
							<td width="25%"><input type="text"  name="ambDeprt"  id="ambDeprt" class="input_field_small" style="margin-top:10px;"  /></td>
						</tr>
						<tr>
							<td>Inform CGSL Hospital (4444)</td>
							<td>:</td>
							<td><input type="text"  name="infoMrpl"  id="infoMrpl" class="input_field_small" style="margin-top:10px;"  /></td>
							<td> Time Of Ambulance <br>Reaching To The Site</td>
							<td>:</td>
							<td><input type="text"  name="ambreachSite"  id="ambreachSite" class="input_field_small" style="margin-top:10px;"  /></td>
						</tr>
					
						 <tr>
							<td>Inform <%=locoh%></td>
							<td>:</td>
							<td><input type="text"  name="info"  id="info" class="input_field_small" style="margin-top:10px;"  /></td>
							<td> Time of Ambulance <br>Reaching <%=loc1%></td>
							<td>:</td>
							<td><input type="text"  name="ambreachOhc"  id="ambreachOhc" class="input_field_small" style="margin-top:10px;"  /></td>
						 </tr>
						
                        <tr>
							<td>Inform Fire (2883) </td>
							<td>:</td>
							<td><input type="text"  name="infoFire"  id="infoFire" class="input_field_small" style="margin-top:10px;"  /></td>
							<td>Safety Dept (2333) </td>
							<td>:</td>
							<td><input type="text"  name="safeDept"  id="safeDept" class="input_field_small" style="margin-top:10px;"  /></td>
						</tr>
						
					
						<tr>
							<td> If Necessary Inform Nearby Hospitals<br>If Directed By Doctor</td>
							<td>:</td>
							<td><textarea name="infoHosDoc" cols="3" rows="3" id="infoHosDoc" class="textBox" style="margin-top:10px;width:150px"  /></textarea></td>
						</tr>
						<tr>
							<td> After Casualty Is Stable Inform<br>CGSL Hospital/<%=loc1%> , F&S</td>
							<td>:</td>
							<td><textarea   name="stableInfo" cols="3" rows="3" id="stableInfo" class="textBox" style="margin-top:10px;width:150px"  /></textarea></td>
						</tr>
						
						<tr>
							<th class="tblFooters" align="right" colSpan="6">
							<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
										<td><input name="update" type="submit" value="Update" id="update" onclick="set('saveEcd');"/></td>
										
										<!--<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>-->
										<td><input type="button" id="preview" name="preview" value="Print"  onClick="openPrintPage()"/></td>
		<%							}
								}else {   	%>
									<td><input name="save" type="submit" id="save" value="Save" onclick="set('saveEcd');"/>
									
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
									</td>
		<% 						}  %>
	
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="ecdId" id="ecdId"/> 
								
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
				</table>						
			    	
			</form>
				
			</div>
		</div>
	</body>
</html>