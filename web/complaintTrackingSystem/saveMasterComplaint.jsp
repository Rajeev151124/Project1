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
<%@ page import="com.cgsl.neura.complaintTrackingSystem.MasterComplaintDAO"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.MasterComplaintTbl"%>
<% Utility util = Utility.getInstance(); 
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EmpDetailsTbl" scope="page" />
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterComplaintTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<style>
	       .pointerEvents{
                pointer-events:none !important;
				background:#bcbcbc;
                }	
		</style>
		<script>
			function set(target) {
				 var formStatus=$('#saveForm').validationEngine('validate');
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
			<% 
	   MasterComplaintDAO dao=new MasterComplaintDAO();
		  Long mct=dao.fetch();
	      Long equipId=0l;
		   equipId=mct+1;  
		   %>
			$(document).ready(function() {
				
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Master Equipment Details', 
			            message:  '<%=status%>', 
			            timeout:   4000 
			        });
			<%	}  %>
			
			});
			
						$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#manufacturer" ).autocomplete({
					minLength: 4,
					source: "ajaxAction.do?dispatch=searchManufacturer",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #manufacturer ").val( ui.item.manufacturer );
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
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
					.append( "<a>" + item.manufacturer +"</a>" )
					.appendTo( ul );
				};
			});
			function insurance(){
			    document.getElementById("no").checked=true;
				document.getElementById("yes").checked=false;
				document.getElementById("insuranceCompany").disabled=true;
				document.getElementById("insuranceCost").disabled=true;
		}
		function insurance1(){
			  document.getElementById("yes").checked=true;
			  document.getElementById("no").checked=false;
			  document.getElementById("insuranceCompany").disabled=false;
			  document.getElementById("insuranceCost").disabled=false;
		}
	
		/* 	function loadValues() {
		
	<% long serverTime 					=	System.currentTimeMillis();
	java.util.Date resultdate 			=	new java.util.Date(serverTime);
	String currentDate					=	sdf.format(resultdate);		%>
		<% 		if(request.getAttribute("groupbean") != null && request.getAttribute("groupbean") != "") {
					bean 	=	(MasterComplaintTbl)request.getAttribute("groupbean");  %>
					$("#equipmentId").val('<%=bean.getEquipmentId()%>') ;				
					$("select[name='deptId'] option[value='<%=bean.getDeptId()%>']").attr("selected", true);
					$("#equipmentClass").val('<%=bean.getEquipmentClass()%>');
					$("select[name='status'] option[value='<%=bean.getStatus()%>']").attr("selected", true);
					$("#manufacturer").val('<%=bean.getManufacturer()%>');
					$("#location").val('<%=bean.getLocationId()%>');		
					$("#model").val('<%=bean.getModel()%>');	
					$("#ceid").val('<%=bean.getCeId()%>');	
					$("#serialNo").val('<%=bean.getSerialNo()%>');
                    $("#equipmentDesc").val('<%=bean.getEquipmentDesc()%>');				
					
		<%  	} if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {   	%> 
						document.getElementById("equipmentId").readOnly	= 	true;
						$('#equipmentId').removeClass('validate[required,custom[onlyLetterNumber],ajax[ajaxCodeCheckingCall],minSize[4],maxSize[4]]');
		<%   	  	}
				}	%>
			}  */
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Equipment Master</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="equipmentMasterAction.do" method="post">			
					<input type="hidden" name="masterEquipmentId" id="masterEquipmentId"/>
					<table width="100%">
						<tr >
							<td>
								<tr>
									  <td align="right" >
										Equipment Code<span class="mandatory">*</span>
									  </td>
									  <td align="left" >
										 <input type="text" class="input_field_medium validate[required]" name="equipmentId" id="equipmentId" value="<%=equipId%>" readOnly="true"/>
									   </td>	
										
									  <td align="right">
										Equipment Description<span class="mandatory">*</span>
									  </td>
									  <td align="left">
										<input type="text" maxlength="100" class="input_field_medium validate[required]" name="equipmentDesc" id="equipmentDesc" />
									  </td>
									  
									  <td align="left" width="45%">
										&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Maintain By<span class="mandatory">*</span>
										<select name="maintainBy" id="maintainBy" class="input_field_mdropdown validate[required]">
										  <option value="">Select</option>
										  <option value="BIO-MEDICAL(CSSD/UPS MAINTENANCE)">BIO-MEDICAL(CSSD/UPS MAINTENANCE)</option>
										  <option value="INFORMATION TECHNOLOGY">INFORMATION TECHNOLOGY</option>
										</select>
									  </td>
								</tr>
								
								<tr><td colspan="5" style="height: 20px;"></td></tr>
								
								<tr>
									<td align="right" width="20%">
									Equipment Class<span class="mandatory">*</span>
									</td>
									<td align="left" width="20%">
									<input type="text" maxlength="100" class="input_field_medium validate[required]" name="equipmentClass" id="equipmentClass" />
									</td>
									<td align="right" width="20%">Department<span class="mandatory">*</span></td>
									<td align="left">
										<select id="deptId" name="deptId" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
								<% try{
												 Hashtable ht= util.getDepartmentList();
												 ArrayList listOfIds =(ArrayList)ht.get("Ids");
												 Integer id=0; String desc="";
												 int deptid=0;
												 if(form.getMasterDepartmentTblByDeptId()!= null) {
													 deptid		=	form.getMasterDepartmentTblByDeptId().getDeptId(); 
												}
												 for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(id==deptid ){%>
														   <option selected="true" value="<%=id%>"> <%=desc%></option>
												 <% }else{ %>
														   <option value="<%=id%>"> <%=desc%></option>
												  <% }	
											  } }catch(Exception ex){ex.printStackTrace();} %>	
									    </select>
										
									 </tr>
									 <tr><td colspan="5" style="height: 20px;"></td></tr>
								<tr>
									<td align="right" width="20%">
									Manufacturer<span class="mandatory">*</span>
									</td>
									<td align="left" width="20%">
									<input type="text" maxlength="100" class="input_field_medium validate[required]" name="manufacturer" id="manufacturer"/>
									</td>
										 <td align="right">Location</td><td><input type="text" maxlength="50" class="input_field_medium" name="location" id="location" /></td>				
										</tr>
										<tr><td colspan="5" style="height: 20px;"></td></tr>
										<tr>
										<td align="right" width="20%">
										Model<span class="mandatory">*</span>
										</td>
										<td align="left" width="20%">
										<input type="text" maxlength="100" class="input_field_medium validate[required]" name="model" id="model" /></td>	
										<td align="right">CEID<span class="mandatory">*</span></td><td align="left"><input type="text" maxlength="30" class="input_field_medium validate[required]" name="ceid" id="ceid" /></td>	
										<tr><td colspan="5" style="height: 20px;"></td></tr>
										<tr>
										<td align="right" width="20%">
										Serial No<span class="mandatory">*</span>
										</td>
										<td align="left" width="20%">
										<input type="text" maxlength="30" class="input_field_medium validate[required]" name="serialNo" id="serialNo" /></td>				
                           <td align="right">Status<span class="mandatory">*</span></td>
					       <td align="left" >
						   <select name="status" id="status" class="input_field_mdropdown validate[required]">
							<option value="Active" selected="true">Active</option>
							<option value="InActive">In Active</option>
							</select>									   
							</tr>
							<tr><td colspan="5" style="height: 20px;"></td></tr>
								<tr></tr><tr></tr>
							<tr>
								<td align="right" width="20%">Insurance<input type="checkbox" id="yes" name="yes"  value="YES" onchange="insurance1();"/>Yes<input type="checkbox" checked="checked" id="no" name="no" value="NO" onchange="insurance();"/>No</td>
                                <td>Insurance Cost<input type="text" name="insuranceCost" class="input_field_medium validate[optional,custom[integer]]" disabled id="insuranceCost"/></td>
								<td align="right"></td>
                                <td>Insurance Company<input type="text" maxlength="100" name="insuranceCompany" disabled id="insuranceCompany"/></td>
								 </tr>
							<tr><td colspan="5" style="height: 20px;"></td></tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('updateMasterEquipmentDetails');" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
								<br></br>
									<td><input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('save'); " />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/></td>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							    </th>
						     </tr>
					     </td>
					</table>
				</form>
			</div>
		</div>
	</body>