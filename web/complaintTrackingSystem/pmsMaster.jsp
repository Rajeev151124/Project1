<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.complaintTrackingSystem.PMSDetailsDAO"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.PmsDetailsTbl"%>
<% Utility util = Utility.getInstance(); 
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EmpDetailsTbl" scope="page" />
<jsp:useBean id="bean" class="com.cgsl.neura.bean.PmsDetailsTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#installedDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				
			});
			
	$(document).ready(function() {
				
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'PMS Details', 
			            message:  '<%=status%>', 
			            timeout:   4000 
			        });
			<%	}  %>
				
				<%	Integer usernamee			=	0;	
		HttpSession userses1		=	request.getSession(false);
		UserProfilesTbl userr	=	(UserProfilesTbl)userses1.getAttribute("LoginDetails");
		if(userr != null) {
			usernamee 			=	userr.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
		}%>
			});
			
			
	$(function() {
		var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
		previousValue = "";
		$( "#equipmentId" ).autocomplete({
			
			minLength: 4,
			source: "ajaxAction.do?dispatch=searchEquipmentCode",
			open: function(event, ui) {
			$(this).autocomplete("widget").css({
				"width": 600
			});					
			},
			select: function( event, ui ) {
				$(" #equipmentId ").val( ui.item.equipmentId );
				$(" #manufacturer ").val( ui.item.manufacturer );
				$(" #model ").val( ui.item.model );
				$(" #serialNo ").val( ui.item.serialNo );
				$(" #equipmentDesc ").val( ui.item.equipmentDesc );
				$(" #maintainBy ").val( ui.item.maintainBy );
				$(" #userDept ").val( ui.item.userDept );
				document.getElementById("manufacturer").readOnly=true;
				document.getElementById("model").readOnly=true;
				document.getElementById("serialNo").readOnly=true;
				document.getElementById("equipmentDesc").readOnly=true;
				document.getElementById("maintainBy").readOnly=true;
				document.getElementById("userDept").readOnly=true;
				return false;
			},
			change: function( event, ui ) {
				if(ui.item==null){
					document.getElementById("manufacturer").value='';
					document.getElementById("model").value='';
					document.getElementById("serialNo").value='';
					document.getElementById("equipmentDesc").value='';
					document.getElementById("maintainBy").value='';
					return false;
				}
			}
		}).keyup(function() {
			var isValid = false;
			for (i in validOptions) {
				if (this.value.includes(validOptions[i])) {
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
			.append( "<a>" + item.equipmentId + "-" + item.equipmentDesc + "-" + item.model+ "-" + item.serialNo+"</a>" )
			.appendTo( ul );
		};
	});
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>PMS Master</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="pMSMasterAction.do" method="post">			
					<input type="hidden" name="pmsMasterId" id="pmsMasterId"/>
					<table width="100%">
						<tr >
							<td>
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>										
										<fieldset class="step">
										<legend>Equipment Details</legend>
										</fieldset>
										</td>
									</tr>
								</tbody>
							</table> 
						<tr>
									<td>&nbsp;&nbsp;&nbsp;&nbsp;Equipment Code<span class="mandatory">*</span><input type="text" class="input_field_mdropdown validate[required]" name="equipmentId" id="equipmentId" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Equipment Desc<input type="text" class="input_field_medium" name="equipmentDesc" id="equipmentDesc" readOnly="true" /></td>

						            
							</td>
						</tr>
								<tr>
									 <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Manufacturer<input type="text" class="input_field_medium" name="manufacturer" id="manufacturer" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Model<input type="text" class="input_field_medium" name="model" id="model" readOnly="true" />Serial No<input type="text" class="input_field_medium" name="serialNo" id="serialNo" readOnly="true" /></td>
							   </tr>
										<tr>
									   <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Equipment Cost<input type="text" maxlength="17" class="input_field_medium validate[optional,custom[integer]]" name="equipmentCost" id="equipmentCost" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Installed Date<span class="mandatory">*</span><input type="text" name="installedDate" id="installedDate" readOnly class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td></tr>
										<tr>
									   <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Equipment Life<input type="text" maxlength="40" class="input_field_medium" name="equipmentLife" id="equipmentLife" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Dealer<input type="text" id="dealer" style="width:200px;" name="dealer" class="input_field_mdropdown validate[optional]" />
										
											
										</td></tr><tr><td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Department<span class="mandatory">*</span><input type="text" id="userDept" style="width:250px;" name="userDept" class="input_field_mdropdown validate[required]" readOnly />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Maintain By<input type="text" id="maintainBy" style="width:250px;" name="maintainBy" class="input_field_mdropdown validate[required]" readOnly /></td></tr>
									   <table width="100%">
								<tbody>
									<tr align="left">
										<td>										
										<fieldset class="step">
										<legend>Contract Details</legend>
										</fieldset>
										</td>
									</tr>
							
									   <tr>
									   <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Contract<input type="text" maxlength="100" class="input_field_medium" name="contract" id="contract" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;From Date<span class="mandatory">*</span><input type="text" id="fromDate" readOnly  name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" />&nbsp;&nbsp;To Date<span class="mandatory">*</span><input type="text" id="toDate" readOnly  name="toDate" class="input_field_medium validate[required,custom[custdate],future1[#fromDate],past[now]] text-input datepicker" /></td></tr>
									   <tr>
									   <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Contract Cost<input type="text" maxlength="17" class="input_field_medium validate[optional,custom[integer]]" name="contractCost" id="contractCost" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Serviced By<input type="text" maxlength="40" class="input_field_medium" name="servicedBy" id="servicedBy" /></td></tr>
									   <tr>
									   <td>&nbsp;Servicing Company<input type="text" maxlength="30" class="input_field_medium" name="servicingCompany" id="servicingCompany" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Ph No<input type="text" maxlength="10" class="input_field_medium validate[optional,custom[integer],minSize[10],maxSize[10]]" name="phNo" name="phNo" id="phNo" /></td></tr>
									   <tr>
									   <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Service Engineer<input type="text" maxlength="40" class="input_field_medium" name="serviceEngineer" id="serviceEngineer" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Mobile No  <input type="text" maxlength="10" class="input_field_medium validate[optional,custom[integer],minSize[10],maxSize[10]]" name="mobileNo" id="mobileNo"  /></td></tr>
									   <tr>
                           <td align="left">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;PMS Schedule<span class="mandatory">*</span>
						   <select name="pmsSchedule" id="pmsSchedule" class="input_field_mdropdown validate[required]">
							<option value="">Select</option>
							<option value="Daily">Daily</option>
							<option value="Weekly">Weekly</option>
							<option value="15 Days">15 Days</option>
							<option value="Monthly">Monthly</option>
							<option value="Quarterly">Quarterly</option>
							<option value="Half Yearly">Half Yearly</option>
							<option value="Yearly">Yearly</option>
							</select>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Service to be done<input type="text" maxlength="100" class="input_field_medium" name="serviceToBeDone" id="serviceToBeDone" /></td></tr>
									   
									   
	                                    <tr><td></td></tr><br></br>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('updatePmsDetails');" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="resetDesc();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('save'); " />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							    </th>
									</tbody>
									</table> 
						     </td>
					     </tr>
					</table>
				</form>
			</div>
		</div>
	</body>