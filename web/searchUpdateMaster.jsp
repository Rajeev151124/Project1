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
<style>
.ui-autocomplete.ui-widget {
  font-family: Verdana,Arial,sans-serif;
  font-size: 12px;
}
</style>
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script src="https://code.jquery.com/jquery-1.11.0.min.js"></script>
		<script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>
		<link href="https://code.jquery.com/ui/1.11.0/themes/smoothness/jquery-ui.css" rel="Stylesheet"></link> 
		<script src="https://code.jquery.com/ui/1.11.0/jquery-ui.js" ></script>
		<script>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			}
			<%String insuranceVal=request.getParameter("insuranceVal");%>
			
			function loadValues(){
			<%Long equipmentId=0l;
			equipmentId=Long.parseLong(request.getParameter("equipmentId"));
			Long equipId=0l;
			String equipClass="";
			String equipDesc="";
			Integer deptId=0;
			String manufacturer="";
			String location="";
			String model="";
			String ceid="";
			String serial="";
			String statuss="";
			Double insuranceCost=0.0;
			String insuranceCompany="";
			String maintainBy="";
			 MasterComplaintTbl eps	= (MasterComplaintTbl)util.getObjectWithTwoConditions("MasterComplaintTbl", "equipmentId",equipmentId,"","");
                       if(eps!=null){
	                    equipId=eps.getEquipmentId();
						equipClass=eps.getEquipmentClass();
						equipDesc=eps.getEquipmentDesc();
						deptId=eps.getDeptId().getDeptId();
						manufacturer=eps.getManufacturer();
						location=eps.getLocationId();
						model=eps.getModel();
						ceid=eps.getCeId();
						serial=eps.getSerialNo();
						statuss=eps.getStatus();
						insuranceCost=eps.getInsuranceCost();
						insuranceCompany=eps.getInsuranceCompany();
						maintainBy=eps.getMaintainBy();
						
              }%>
			}
			$(document).ready(function() {
					check();
				$("select[name='deptId'] option[value='<%=deptId%>']").attr("selected", true);
				$("select[name='status'] option[value='<%=statuss%>']").attr("selected", true);
				$("select[name='maintainBy'] option[value='<%=maintainBy%>']").attr("selected", true);
			
				<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					alert("Master Equipment Details Updated Successfully");
			       self.close();
			<%	}  %>
			
				loadValues();
			});
			function check(){
				<%if(insuranceVal!=null && insuranceVal.equals("YES")){%>
							document.getElementById("yes").checked=true;
							document.getElementById("insuranceCompany").disabled=false;
			  document.getElementById("insuranceCost").disabled=false;
						<%}
						if(insuranceVal!=null && insuranceVal.equals("NO")){%>
							document.getElementById("no").checked=true;
							document.getElementById("insuranceCompany").disabled=true;
				document.getElementById("insuranceCost").disabled=true;
						<%}%>
			}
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
	function refresh(){
			location.reload(true);
	}
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#manufacturer" ).autocomplete({
			
					minLength: 4,
					source: "ajaxAction.do?dispatch=searchManufacturer",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 350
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
			function isNumber(evt) {
    evt = (evt) ? evt : window.event;
    var charCode = (evt.which) ? evt.which : evt.keyCode;
    if (charCode > 31 && (charCode < 48 || charCode > 57)) {
        return false;
    }
    return true;
}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3><h3>Search/Update Equipment Master</h3>    </h3>    
				</div>
				<form id="saveForm" name="saveForm" action="searchUpdateEquipmentMasterAction.do" method="post">	
					<table width="100%">
						<tr >
							<td>
								<tr>
									<td align="right" width="20%">Equipment Code<span class="mandatory">*</span>&nbsp;<input type="text" class="input_field_medium validate[required]" name="equipmentId" id="equipmentId" value="<%=equipId%>" readOnly="true" required /></td>				
									<td align="right">Equipment Description<span class="mandatory">*</span></td><td align="left"><input type="text" maxlength="100"  class="input_field_medium validate[required]" name="equipmentDesc" id="equipmentDesc" value="<%=equipDesc%>" required /></td><td align="left">Maintain By<span class="mandatory">*</span>
						   <select name="maintainBy" id="maintainBy" class="input_field_mdropdown validate[required]" required >
							<option value="">Select</option>
							<option value="BIO-MEDICAL(CSSD/UPS MAINTENANCE)">BIO-MEDICAL(CSSD/UPS MAINTENANCE)</option>
							<option value="INFORMATION TECHNOLOGY">INFORMATION TECHNOLOGY</option>
							</select></td>									
									   </tr>
								<tr>
									<td align="right" width="20%">&nbsp;Equipment Class<span class="mandatory">*</span><input type="text" maxlength="100"  class="input_field_medium validate[required]" name="equipmentClass" id="equipmentClass" value="<%=equipClass%>" required /></td>
									<td align="right" width="20%">Department<span class="mandatory">*</span></td>
									<td align="left">
										<select id="deptId" name="deptId" class="input_field_mdropdown validate[required]" required >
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
										</td>
									 </tr>
								<tr>
									<td align="right" width="20%">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Manufacturer<span class="mandatory">*</span><input type="text" maxlength="100" class="input_field_medium validate[required]" name="manufacturer" id="manufacturer" required value="<%=manufacturer%>"/></td>
										 <td align="right" width="20%">Location</td><td><input type="text" maxlength="50" class="input_field_medium" name="location" id="location" value="<%=location%>" /></td>				
										</tr>
										<tr>
										<td align="right" width="20%">Model<span class="mandatory">*</span><input type="text" maxlength="100" class="input_field_medium validate[required]" name="model" id="model" value="<%=model%>" required /></td>	
										<td align="right">CEID<span class="mandatory">*</span></td><td align="left"><input type="text" maxlength="30" class="input_field_medium validate[required]" name="ceid" id="ceid" value="<%=ceid%>" required /></td>		
										<tr>
										<td align="right" width="20%">Serial No<span class="mandatory">*</span><input type="text" maxlength="30" class="input_field_medium validate[required]" name="serialNo" id="serialNo" value="<%=serial%>" required /></td>				
                           <td align="right">Status<span class="mandatory">*</span></td>
					       <td align="left" >
						   <select name="status" id="status" class="input_field_mdropdown validate[required]" required >
							<option value="">Select</option>
							<option value="Active">Active</option>
							<option value="InActive">In Active</option>
							
							</select>									   
							</tr>
	                                    <tr><td></td></tr><br></br>
										<tr></tr><tr></tr>
							<tr>
								<td align="right" width="20%">Insurance<input type="checkbox" id="yes" name="yes" onchange="insurance1();"/>Yes<input type="checkbox" id="no" name="no" onchange="insurance();"/>No</td>
                                <td>Insurance Cost<input type="text" name="insuranceCost" disabled id="insuranceCost" value="<%=insuranceCost%>" onkeypress="return isNumber(event)"/></td>
                                <td>Insurance Company<input type="text" maxlength="100" name="insuranceCompany" disabled id="insuranceCompany" value="<%=insuranceCompany%>"/></td>
								</tr>
							<th class="tblFooters" align="center" colspan="3">
				
										<input type="submit" id="update" name="update" value="Update" onclick="set('updateMasterEquipmentDetails');" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="refresh();"/>
									
								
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