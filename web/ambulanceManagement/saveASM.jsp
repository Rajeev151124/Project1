<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.AmbulanceServiceManagementTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>

<script type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<jsp:useBean id="form" class="com.cgsl.neura.bean.AmbulanceServiceManagementTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
	    <script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
		   
		    SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
            tp.saveToken(request);
            Utility util = Utility.getInstance();
			/* byte[] Signature=null;
			EmpDetailsTbl empObj =null; */
			UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			int locId=0;
			if(user != null && user.getMasterLocationTbl()!=null && user.getMasterLocationTbl().getLocationId()!=null) {
			locId 			=	user.getMasterLocationTbl().getLocationId();
		   
		}
			/* String empId = user.getEmpDetailsTbl().getEmployeeId().toString();
			 System.out.println(empId+"eeeeeeeeeeeee");
			String empTypeId			=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId().toString();
			System.out.println(empTypeId+"aaaaaaaaaa");
			if(empTypeId.equals("") || empTypeId.equals("1086") || empTypeId.equals("1106") || empTypeId.equals("1039")){	
			empObj=(EmpDetailsTbl) util.getObject("EmpDetailsTbl","employeeId",empId,0,0l);
				// System.out.println(empObj);
				if(empObj!=null && empObj.getDigitalSignature()!=null){
						Signature=Base64.encodeBase64(empObj.getDigitalSignature());
							// System.out.println(Signature+"sigssssss");
				}
			} */
		%>
		
		
			/* function openPrintPage() {
				var queryString 	= 	"";	 
				var csdId				= 	document.getElementById("csdId").value;	 
				queryString 		= 	queryString +"csdId="+csdId+"&";   
				MM_openBrWindow('csdreceipt.jsp?'+queryString,'123','scrollbars=yes,width=750,height=900');
			} */
			
			/* function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}
			} */
			function set(target) {
				
				document.saveForm.dispatch.value=target;
				
			}
			
			function loadValues() {
			<%	if(request.getAttribute("AmbulanceServiceManagementTblBean") != null) {
					form =(AmbulanceServiceManagementTbl)request.getAttribute("AmbulanceServiceManagementTblBean"); %>
				document.getElementById('asmId').value='<%=form.getAsmId()%>';
			
					<%	if(form.getVehicleNumber()!=null){%>
						document.getElementById('vehicleNumber').value='<%=form.getVehicleNumber()%>';
					<%	}	%>
					<%	if(form.getItemName()!=null){%>
						document.getElementById('itemName').value='<%=form.getItemName()%>';	
					<%	}	%>
					<%	if(form.getMasterLocationTbl().getLocationId()!=null){%>
						document.getElementById('location').value='<%=form.getMasterLocationTbl().getLocationId()%>';	
					<%	}	%>
					<%	if(form.getModel()!=null){%>
						document.getElementById('model').value='<%=form.getModel()%>';	
					<%	}	%>
					<%	if(form.getCompany()!=null){%>
						document.getElementById('company').value='<%=form.getCompany()%>';	
					<%	}	%>
					<%	if(form.getServiceProviderNo()!=null){%>
						document.getElementById('serviceProviderNo').value='<%=form.getServiceProviderNo()%>';	
					<%	}	%>
					<%	if(form.getInsuranceUpto()!=null){%>
						document.getElementById('insuranceUpto').value='<%=sdf.format(form.getInsuranceUpto())%>'; 
					<%	}	%>
					<%	if(form.getFcUpto()!=null){%>
						document.getElementById('fcUpto').value='<%=sdf.format(form.getFcUpto())%>'; 
					<%	}	%>
					<%	if(form.getServicedOn()!=null){%>
						document.getElementById('servicedOn').value='<%=sdf.format(form.getServicedOn())%>'; 
					<%	}	%>
					<%	if(form.getNextServiceDue()!=null){%>
						document.getElementById('nextServiceDue').value='<%=sdf.format(form.getNextServiceDue())%>'; 
					<%	}	%>
					<%	if(form.getRemarks()!=null){%>
						document.getElementById('remarks').value='<%=form.getRemarks().replaceAll("\\r\\n|\\r|\\n", " ")%>';	
					<%	}	%>		
			<%		}%>
							
		}	




		
			$(function(){
				
				//condition wise signOff button disabled code start here
		/* var empTypeId=<%=user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId().toString()%>
		console.log(empTypeId);
		
		if(empTypeId == 1086 || empTypeId == 1106 || empTypeId == 1039){
			//console.log("empTypeId=== "+empTypeId);
			$("#signOff").css("display","inline-block");
			
			}else{
				//console.log(""else --- empTypeId=== "+empTypeId);
				
			$("#signOff").css("display","none");
			} */
			
	//condition wise signOff button disabled code start here		
				
				$('#insuranceUpto').datepicker({ 
				
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			    $('#fcUpto').datepicker({ 
					
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			    $('#servicedOn').datepicker({ 
					
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			   $('#nextServiceDue').datepicker({ 
					
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			   	$("select[name='location'] option[value='<%=locId%>']").attr("selected", true);
				//$("select[name='location'] option[value!='<%=locId%>']").attr("disabled", true);
			  /*  $('#leaveFrom').datepicker({
                                     //minDate:0,
                                        dateFormat: 'dd/mm/yy',
                                        changeMonth: true,
                                        changeYear: true,
                                         onClose: function (selectedDate, instance) {
                                             if (selectedDate != '') {
                           $("#leaveTo").datepicker("option", "minDate", selectedDate);
                        var date = $.datepicker.parseDate(instance.settings.dateFormat, selectedDate, instance.settings);
                                             date.setMonth(date.getMonth() + 12);
                                                  console.log(selectedDate, date);
                                                 $("#leaveTo").datepicker("option", "maxDate", date);
                }
           }}); *//* 
                                        $('#leaveTo').datepicker({
											 minDate:0,
                                        maxDate:  new Date,
                                        dateFormat: 'dd/mm/yy',
                                        changeMonth: true,
                                        changeYear: true,
                                         onClose: function () {
                                         $("#leaveFrom").datepicker("option");
                                    }
                                }); */
			});

			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    ' Covid Screen Details', 
							message:  '<%=status%>', 
							timeout:   2000 
						});

			 <% } %>
				loadValues();
			});
			
			
		</script>
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Ambulance Service and Management</h3>  
				
					  
				</div>
				<form name="saveForm" id="saveForm" action="saveASMAction.do" method="post">
				
				
				<!-- header logo and banner start here -->
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%" style="display: none;">
									<tr>
										<td width="100%"><div align="left" id="innerOpdDiv">
										<img  align="left" src="images/pdf/MRPL-Header.jpg" style="margin:5px  5px 0; width:100%;"></div></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
				<!-- header logo and banner end here -->
				<br>
				
				<br>
			 	<table>

					<table width="100%" border="0" cellspacing="0" cellpadding="0" style="padding-left:30px" class="midTable">
						<tr>
							<td>Vehicle Number </td>
							<td>:</td>
							<td>
								<input type="text"  name="vehicleNumber"  id="vehicleNumber" class="input_field_medium validate[required]" style=" !important;margin-top:10px;" placeholder="" />
							</td>
						</tr>
						
						<tr>
							<td> Item Name </td>
							<td>:</td>
							<td>
							<input type="text"  name="itemName"  id="itemName" class="input_field_medium validate[required]" style=" !important;margin-top:10px;" placeholder="" />	
						</td>
					</tr>
						<tr> 
									<td>Location</td><td>:</td>
					         <td>
								<select name="location" id="location" style="width:150px;!important;margin-top:10px;" class=" input_field_ldropdown validate[required]" >
								<option value="">Select</option>
								<%	try {
										Hashtable ht		= 	util.getLocationList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										if(listOfIds != null && listOfIds.size()>0){
											int listOfIdsSize	=	listOfIds.size();
											for(int i=0;i<listOfIdsSize;i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
							<%				}
										}ht.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>	
								</select>
							</td>
								</tr>

				<tr><td>Model</td><td>:</td>
					<td>
					<input type="text"  name="model"  id="model" class="input_field_medium " maxlength="10" style="!important;margin-top:10px;"  />
				</td>
			
			</tr>
						<tr>
							<td>Company</td><td>:</td>
							
							<td><input type="text"  name="company"  id="company" class="input_field_medium" maxlength="12" style=" !important;margin-top:10px;"  /></td>
						</tr>
						
						<tr>
							<td>Service Provider No</td><td>:</td>
							
							<td><input type="text"  name="serviceProviderNo"  id="serviceProviderNo" class="input_field_medium" style="margin-top:10px;"  /></td>
						</tr>
						<tr>
							
							<td>Insurance Up To</td><td>:</td>
							
							<td><input type="text"  name="insuranceUpto"  id="insuranceUpto" class="input_field_medium" style="margin-top:10px;"  /></td>
						</tr>
						<tr>
							<td>F C Up To</td><td>:</td>
							<td><input type="text"  name="fcUpto"  id="fcUpto" class="input_field_medium" style="margin-top:10px;"  /></td>
						</tr>
                        <tr>
							<td>Serviced On</td><td>:</td>
							
							<td><input type="text"  name="servicedOn"  id="servicedOn" class="input_field_medium" style="margin-top:10px;"  /></td>
						</tr>
                        <tr>
							<td>Next Service Due</td><td>:</td>
							
							<td><input type="text"  name="nextServiceDue"  id="nextServiceDue" class="input_field_medium" style="margin-top:10px;"  /></td>
						</tr>
						
						<tr>
							<td>Remarks</td><td>:</td>
							
							<td><textarea name="remarks" id="remarks" cols="40" rows="4"  style="margin-top:10px;" ></textarea></td>
						</tr>
						
						<tr>
							<th class="tblFooters" align="right" colSpan="4">
							<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										
										<td><input name="update" type="submit" value="Update" id="update" onclick="set('saveAsm');"/>
										
										<!--<input type="submit"  id="signOff" name="signOff" value="SignOff" onclick="set('signOffUser');"/>
										<input type="button" class="disNone" id="preview" name="preview" value="Print"  onClick="openPrintPage()"/>-->
										</td>
		<%							}
								}else {   	%>
									<td><input name="save"  type="submit" id="save" value="Save" onclick="set('saveAsm');"/></td>
									
									<!--<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>-->
		<% 						}  %>
	
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="asmId" id="asmId"/> 
								
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
					</table>						
			    	</table>
				</form>
				
			</div>
		</div>
	</body>
</html>