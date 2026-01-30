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
<%@ page import="com.cgsl.neura.complaintTrackingSystem.ComplaintTrackingDAO"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.ComplaintRecordingTbl"%>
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
			<%
			    Long complaintNo=0l;
			    complaintNo=Long.parseLong(request.getParameter("complaintNo"));
				String fromDept="";%>
		function loadValues(){
			<% long serverTime 					=	System.currentTimeMillis(); 
	           java.util.Date resultdate 			=	new java.util.Date(serverTime);
	           String currentDate					=	sdf.format(resultdate);		%>
			<%	Integer usernamee			=	0;	
	           	HttpSession userses1		=	request.getSession(false);
		        UserProfilesTbl userr	=	(UserProfilesTbl)userses1.getAttribute("LoginDetails");
		        if(userr != null) {
			    usernamee 			=	userr.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
		        }if(usernamee!= null) { %>	
			    $("#toDept option[value='<%=usernamee%>']").attr("disabled","disabled");
			  
             <%}%>
			  <%Integer toDept=0;
			     String equipmentName="";
			     ComplaintRecordingTbl eps	= (ComplaintRecordingTbl)util.getObjectWithTwoConditions("ComplaintRecordingTbl", "complaintNo",complaintNo,"","");
                       if(eps!=null){
					   fromDept=eps.getFromDeptId().getDepartmentDesc();
					   toDept=eps.getToDeptId().getDeptId();
					   equipmentName=eps.getEquipmentName();
					   
					   }%>
			}
			
	$(document).ready(function() {
				
				<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					alert("Complaint Transferred To Other Dept succesfully");
			       self.close();
			<%	}  %>
			loadValues();
			bioMedicalDept();
			});
	$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","(",")","_","=","'",'"',"/",":",";",".","?"]
				previousValue = "";
				$( "#equipmentName" ).autocomplete({
					minLength: 4,
					source: "ajaxAction.do?dispatch=searchEquipmentName",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #equipmentId   ").val( ui.item.equipmentId );
						$(" #equipmentName ").val( ui.item.equipmentDesc );
						$(" #ceid ").val( ui.item.ceId );
						$(" #serialNo ").val( ui.item.serialNo );
						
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
					.append( "<a>" + item.equipmentId + "-" + item.equipmentDesc + "-" + item.ceId + "-" + item.serialNo+"</a>" )
					.appendTo( ul );
				};
			});
	function resetServiceValue(){
				document.getElementById("equipmentName").value='';
				document.getElementById("equipmentName").readOnly=false;
			}
	function refresh(){
			location.reload(true);
	}
	function bioMedicalDept(){
				if(document.getElementById('toDept').value=='1208'){
					document.getElementById('equipmentName').disabled=false;
				}else if(toDept!='1208'){
					document.getElementById('equipmentName').disabled=true;
				}
			}
	</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3><h3>Transfer Complaint To Other Department</h3>    </h3>    
				</div>
				<form id="saveForm" name="saveForm" action="searchUpdateComplaintAction.do" method="post">	
					<table width="100%">
						<tr >
							<td>
								
									<tr>
										<td align="right" width="29%">To Department<span class="mandatory">*</span></td>
										<td align="left" width="50%">
										<select id="toDept" name="toDept" required onclick="bioMedicalDept();">
										<option value="">Select</option>
								<% try{
												 Hashtable ht= util.getFromComplaintDepartmentList();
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
										</td></tr>
					   <tr>
						<td align="right">Equipment Name<span class="mandatory">*</span></td>
						<td align="left"><input type="text" style="width:355px;" required name="equipmentName" id="equipmentName" onclick="bioMedicalDept();"/><input type="button" name="serviceClear" id="serviceClear" value="clear" onclick="resetServiceValue();"/></td></tr>
					<tr>
					<tr><td align="right">Transfer By</td>
					   <%	String username			=	"";	
				            String name				=	"";
				            String designation		=	"";
				            HttpSession userses		=	request.getSession(false);
				            UserProfilesTbl user	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
				            if(user != null) {
					               username 			=	user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName();
				        }%>
					   <td align="left">
					   <input type="text" id="username" name="username" value="<%=username%>" class="input_field_medium" readonly="true"/>
					   </td>
					   </tr>
					    <td align="right" >Transfer Date & Time</td><td align="left"><input type="text" class="input_field_medium" name="dateTime" id="dateTime" readOnly="true" value="<%=currentDate%>" /></td></tr>
						<tr>
						<td align="right">Remarks</td><td align="left"><textarea maxlength="100" name="transferRemarks" id="transferRemarks" cols="17" rows="3" ></textarea></td></tr>
						<tr><td><input type="hidden" id="ceid" name="ceid"/></td></tr>
						 <tr><td><input type="hidden" id="serialNo" name="serialNo"/></td></tr>
							<th class="tblFooters" align="center" colspan="3">
				
										<input type="submit" id="update" name="update" value="Transfer" onclick="set('transferToOtherDept');" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="refresh();"/>
									
								<input type="hidden" id="complaintNo" name="complaintNo" value="<%=complaintNo%>"/>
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