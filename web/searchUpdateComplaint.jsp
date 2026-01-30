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
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EmpDetailsTbl" scope="page" />

	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script src="https://code.jquery.com/jquery-1.11.0.min.js"></script>
		<script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>
		<script>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			}
			
			<%String complaintType="";%>
	                 <%Long complaintNumber=0l;
		               complaintNumber=Long.parseLong(request.getParameter("complaintNumber"));
					   String suggestions="";
					   String complaintDesc="";
					   Date dateTime=null;
					   Integer fromDept=0;
					   Integer toDept=0;
					   String equipName="";
					   String remarks="";
					   String complaintBy="";
					   String complaintReported="";
					   ComplaintRecordingTbl bean	= (ComplaintRecordingTbl)util.getObjectWithTwoConditions("ComplaintRecordingTbl", "complaintNo",complaintNumber,"","");
                          if(bean!=null){
						   remarks=bean.getRemarks();
						   suggestions=bean.getSuggestionsOfVendor();
						   complaintDesc=bean.getComplaintDesc();
						   dateTime=bean.getComplaintDateTime();
						   equipName=bean.getEquipmentName();
						   complaintBy=bean.getComplaintGivenBy();
						   complaintReported=bean.getComplaintReportedToTechnician();
						   fromDept=bean.getFromDeptId().getDeptId();
						   toDept=bean.getToDeptId().getDeptId();
						complaintType=bean.getComplaintType();
					  }%>
			
			$(document).ready(function() {
			        $("select[name='fromDept'] option[value='<%=fromDept%>']").attr("selected", true);
			        $("select[name='toDept'] option[value='<%=toDept%>']").attr("selected", true);
			
				<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					alert("Complaint Details Updated Successfully");
			       self.close();
			   <%	   }  %>
			   
			   check();
		});
	$(document).on('change','textarea', function () {
		if (this.value.match(/[^a-zA-Z0-9,.() ]/g)) {
			alert("Special Characters are not allowed");
			  this.value = this.value.replace(/[^a-zA-Z0-9,.() ]/g, '');
		}
	});
	function check(){}
	function refresh(){
		location.reload(true);
	}
	 
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h4>Search/Update Complaint</h4>     
				</div>
				<form id="saveForm" name="saveForm" action="searchUpdateComplaintAction.do" method="post">		
					<table width="100%">
						<tr >
							<td>
								<tr>
									<td>Complaint No<input type="text" class="input_field_medium" name="complaintNo" id="complaintNo" value="<%=complaintNumber%>" readOnly="true"/> <td align="left" width="80%"><b>Complaint Type</b><span class="mandatory">*</span><input type="checkbox" id="yes" name="yes" value="MachineType" checked disabled />Equipment<input type="checkbox" id="no" name="no" disabled value="ServiceType"/>Service</td></td></tr>
									<tr>
										<td align="right" width="20%">From Department<span class="mandatory">*</span></td>
										<td align="left" width="20%">
											<select id="fromDept" name="fromDept" disabled class="input_field_mdropdown validate[required]" >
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
										<td align="right" width="29%">To Department<span class="mandatory">*</span></td>
										<td align="left" width="50%">
										<select id="toDept" name="toDept" class="input_field_mdropdown validate[required]" disabled style="width:400px;"  multiple="multiple" size="13" onclick="bioMedicalDept();">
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
						<td align="left"><input type="text" required disabled name="equipmentName" id="equipmentName" value="<%=equipName%>"/><input type="button" name="serviceClear" id="serviceClear" value="clear" onclick="resetServiceValue();"/></td></tr>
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
					   <input type="text" id="username" name="username" value="<%=complaintBy%>" class="input_field_medium" readonly="true"/>
					   </td></tr><tr>
					   <td align="right" >Date & Time</td><td align="left"><input type="text" class="input_field_medium" name="dateTime" id="dateTime" readOnly="true" value="<%=dateTime%>" /></td></tr>
						<tr>
						<td align="right">Remarks About The Complaint</td><td align="left"><textarea name="remarks" id="remarks" cols="17" rows="3"  maxlength="100" ><%=remarks%></textarea></td></tr>
						<tr>
							<td align="right">Complaint Reported To Technician</td>
							<td align="left"><input type="text" class="input_field_medium" name="complaintReportedTech" id="complaintReportedTech" maxlength="100" value="<%=complaintReported%>"/></td></tr><tr>
							<td align="right">Any Suggestions Of Vendor</td><td align="left"><textarea maxlength="250" name="suggestions" id="suggestions" cols="20" rows="3" ><%=suggestions%></textarea></td>
						</tr>			
						<tr>
					     <td align="right">Complaint Description<span class="mandatory">*</span></td><td align="left"><textarea maxlength="5000" name="complaintDesc" id="complaintDesc" required cols="60" rows="6" required ><%=complaintDesc%></textarea></td>
						</tr>        <tr><td></td></tr><br></br>
							<th class="tblFooters" align="right" colspan="2">

										<input type="submit" id="update" name="update" value="Update" onclick="set('updateComplaintDetails');" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="refresh();"/>
								<input type="hidden" name="complaintNumber" id="complaintNumber" value="<%=complaintNumber%>"/>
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