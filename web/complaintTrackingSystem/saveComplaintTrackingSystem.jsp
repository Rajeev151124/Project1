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
<jsp:useBean id="bean" class="com.cgsl.neura.bean.ComplaintRecordingTbl" scope="page" />
	<head>
		 <style>
        
         .pointerEvents{
                pointer-events:none !important;
                }
                 html, body {
                overflow-y: auto;
                }
                

       </style>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
				setTimeout(function () {$('.addPointerEvents').removeClass('pointerEvents');}, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
			<% 
	   ComplaintTrackingDAO dao=new ComplaintTrackingDAO();
	      Long cst=dao.fetch();
		   Long cno=0l;
	       cno=cst+1;  
		   %>
			$(document).ready(function() {
				
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Complaint Details', 
			            message:  '<%=status%>', 
			            timeout:   4000 
			        });
			<%	}  %>
				loadValues();
			});
	$(document).on('change','textarea', function () {
		if (this.value.match(/[^a-zA-Z0-9,.() ]/g)) {
			alert("Special Characters are not allowed");
			  this.value = this.value.replace(/[^a-zA-Z0-9,.() ]/g, '');
		}
	});
			$(function() {
				var date = new Date();
				var currentDate = date.getDate();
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
			function bioMedicalDept(){
				if(document.getElementById('toDept').value=='1208'){
					document.getElementById('equipmentName').disabled=false;
				}else if(toDept!='1208'){
					document.getElementById('equipmentName').disabled=true;
				}
			}
			function disableMenuItems1(){
				if(document.getElementById("fromDept").value!=''){
					$("#fromDept option[value='"+document.getElementById("fromDept").value+"']").attr("selected","selected");
					$("#fromDept option[value!='"+document.getElementById("fromDept").value+"']").attr("disabled","disabled");
					
				}else if(document.getElementById("toDept").value!=''){
					$("#toDept option[value='"+document.getElementById("toDept").value+"']").attr("selected","selected");
					$("#toDept option[value='"+document.getElementById("toDept").value+"']").attr("disabled","disabled");
				}
			}
				function insurance(){
			    document.getElementById("no").checked=true;
				document.getElementById("yes").checked=false;
		}
		function insurance1(){
			  document.getElementById("yes").checked=true;
			  document.getElementById("no").checked=false;
		}
			function setTostore(value){
				var fromDept = document.getElementById("fromDept").value;
				
				if(fromDept!=""){
					$("#toDept option[value='"+fromDept+"']").attr("disabled","disabled");
						$("#toDept option[value!='"+fromDept+"']").attr("disabled",false);
					
				}
			}
			
			function loadValues() {
		<%	Integer usernamee			=	0;	
		HttpSession userses1		=	request.getSession(false);
		UserProfilesTbl userr	=	(UserProfilesTbl)userses1.getAttribute("LoginDetails");
		if(userr != null) {
			usernamee 			=	userr.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
		}if(usernamee!= null && usernamee!=1040) { %>	
			$("#fromDept").val('<%=usernamee%>');
			$("#toDept option[value='<%=usernamee%>']").attr("disabled","disabled");
			disableMenuItems1();
    <%	}%>
	<% long serverTime 					=	System.currentTimeMillis(); 
	java.util.Date resultdate 			=	new java.util.Date(serverTime);
	String currentDate					=	sdf.format(resultdate);		%>
		/* <% 		if(request.getAttribute("groupbean") != null && request.getAttribute("groupbean") != "") {
					bean 	=	(ComplaintRecordingTbl)request.getAttribute("groupbean");  %>
					$("#complaintNo").val('<%=bean.getComplaintNo()%>') ;				
					$("select[name='fromDept'] option[value='<%=bean.getFromDeptId().getDeptId()%>']").attr("selected", true);
					$("#dateTime").val('<%=bean.getComplaintDateTime()%>');
					$("select[name='toDept'] option[value='<%=bean.getToDeptId().getDeptId()%>']").attr("selected", true);
					$("#username").val('<%=bean.getComplaintGivenBy()%>');
					$("#equipmentName").val('<%=bean.getEquipmentName()%>');		
					$("#remarks").val('<%=bean.getRemarks()%>');	
					$("#complaintReportedTech").val('<%=bean.getComplaintReportedToTechnician()%>');	
					$("#suggestions").val('<%=bean.getSuggestionsOfVendor()%>');	
					$("#complaintDesc").val('<%=bean.getComplaintDesc()%>');	
		<%  	} if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {   	%> 
						document.getElementById("complaintNo").readOnly	= 	true;
						document.getElementById("dateTime").readOnly	= 	true;
					document.getElementById("toDept").disabled=true;
					document.getElementById("serviceClear").disabled=true;
						document.getElementById("equipmentName").disabled	= 	true;
						$('#complaintNo').removeClass('validate[required,custom[onlyLetterNumber],ajax[ajaxCodeCheckingCall],minSize[4],maxSize[4]]');
		<%   	  	}
				}	%> */
			}
		</script>
		
	</head>
	<body>
	<script type="text/javascript">
$(document).ready(function () {
    $('#save').click(function() {
      checked = $("input[type=checkbox]:checked").length;

      if(!checked) {
        alert("Check atleast one complaint type.");
        return false;
      }

    });
});

</script>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Complaint Recording Screen</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveComplaintScreenAction.do" method="post">			
					<input type="hidden" name="complaintRecordingId" id="complaintRecordingId"/>
					<table width="100%">
						<tr >
							<td>
								<tr>
									<td>Complaint No<input type="text" class="input_field_medium" name="complaintNo" id="complaintNo" value="<%=cno%>" readOnly="true"/> <td align="left" width="80%"><b>Complaint Type</b><span class="mandatory">*</span><input type="checkbox" id="yes" name="yes" checked value="MachineType" onchange="insurance1();"/>Equipment<input type="checkbox" id="no" name="no" value="ServiceType" onchange="insurance();"/>Service</td></td></tr>
									<tr>
										<td align="right" width="20%">From Department<span class="mandatory">*</span></td>
										<td align="left" width="20%">
											<select id="fromDept" name="fromDept" class="input_field_mdropdown validate[required]" onChange="setTostore(this.value)" >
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
										</td></tr>
									<tr>
										<td align="right" width="29%">To Department<span class="mandatory">*</span></td>
										<td align="left" width="50%">
										<select id="toDept" name="toDept" class="input_field_mdropdown validate[required]" style="width:400px;"  multiple="multiple" size="13" onclick="bioMedicalDept();">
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
									    </select>[use Ctrl to select multiple Options]
										</td></tr>
					   <tr>
						<td align="right">Equipment Name(If Bio-Medical Dept)<span class="mandatory">*</span></td>
						<td align="left"><input type="text" maxlength="100" class="input_field_medium validate[required]" disabled="disabled" name="equipmentName" id="equipmentName"/><input type="button" name="serviceClear" id="serviceClear" value="clear" onclick="resetServiceValue();"/></td></tr>
						<tr><td align="right">Complaint Given By</td>
					    <%	String username			=	"";	
				            String name				=	"";
				            String designation		=	"";
				            HttpSession userses		=	request.getSession(false);
				            UserProfilesTbl user	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
				            if(user != null) {
					               username 			=	user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName();
				        }%>
					   <td align="left">
					   <input type="text" id="username" size="10" name="username" value="<%=username%>" class="input_field_medium" readonly="true"/>
					   </td>
					   </tr>
					   <td align="right" >Date & Time</td><td align="left"><input type="text" class="input_field_medium" name="dateTime" id="dateTime" readOnly="true" value="<%=currentDate%>" /></td></tr>
						<tr>
						<td align="right">Remarks About The Complaint</td><td align="left"><textarea maxlength="100" name="remarks" id="remarks" cols="17" rows="3" ></textarea></td></tr>
						<tr>
							<td align="right">Complaint Reported To Technician</td>
							<td align="left"><input type="text" maxlength="100" class="input_field_medium" name="complaintReportedTech" id="complaintReportedTech" class="input_field_medium validate[optional]"/></td></tr><tr>
							<td align="right">Any Suggestions Of Vendor</td><td align="left"><textarea maxlength="250" name="suggestions" id="suggestions" cols="20" rows="3" class="input_field_medium validate[optional]"></textarea></td>
						</tr>			
						<tr>
					     <td align="right">Complaint Description<span class="mandatory">*</span></td><td align="left"><textarea maxlength="5000" name="complaintDesc" id="complaintDesc" cols="60" rows="6" required ></textarea></td>
						 <tr><td><input type="hidden" id="ceid" name="ceid"/></td></tr>
						 <tr><td><input type="hidden" id="serialNo" name="serialNo"/></td></tr>
						</tr>        <tr><td></td></tr><br></br>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('updateComplaintDetails');" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('save'); " />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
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